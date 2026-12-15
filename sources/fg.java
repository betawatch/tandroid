// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg implements vd, re6, xt5, q57, t57, xl7, ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fg(int i, long j, ab7 ab7Var) {
        this.a = (byte) 8;
        this.c = i;
        this.d = ab7Var;
        this.b = j;
    }

    @Override // xl7
    public final void a(String str) {
        ((qsa) this.d).J0(this.c, str, this.b);
    }

    @Override // ew2
    public final void accept(Object obj) {
        uob uobVar = (uob) this.d;
        k73 k73Var = (k73) obj;
        uobVar.h.getClass();
        byte[] l3 = yhf.l3(k73Var.a, k73Var.c);
        s68 s68Var = uobVar.c;
        s68Var.L(l3.length, l3);
        uobVar.a.e(l3.length, s68Var);
        long j = k73Var.b;
        hs4 hs4Var = uobVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            k7f.p(hs4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = hs4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        uobVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    public final void b(String str) {
        ab7 ab7Var = (ab7) this.d;
        long j = this.b;
        if (vpc.a(ab7Var, j)) {
            String str2 = j + "|" + lj7.e1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(ab7Var.k.videoSpeechLanguage)) {
                return;
            }
            ab7Var.k.videoSpeechLanguage = str2;
            zl7.a0(this.c).c2(ab7.B0(ab7Var.k), ab7Var.k);
        }
    }

    @Override // q57
    public final void f(ip8 ip8Var, a37 a37Var) {
        w57 w57Var = (w57) this.d;
        ip8Var.p(w57Var.f(a37Var, ip8Var, this.c), this.b);
    }

    @Override // re6
    public final void invoke(Object obj) {
        ((pk) obj).n((ok) this.d, this.c, this.b);
    }

    @Override // t57
    public final Object k(d47 d47Var, a37 a37Var, int i) {
        long j;
        try {
            yu5 a = o41.a((IBinder) this.d);
            vu5 p = yu5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(kz6.a(a37Var.c, bundle));
            }
            ii9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                d47Var.t();
                i3 = d47Var.t.l0();
                d47Var.t();
                j = d47Var.t.n();
            } else {
                j = this.b;
            }
            return d47Var.o(a37Var, f, i3, j);
        } catch (RuntimeException e) {
            jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return nye.b(e);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = lj7.s1(i2).Y1(dlc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            rv7.f(i2).k(70, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    rv7.e().k(rv7.U4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new eh2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = lj7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            rv7 f = rv7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                    rv7.e().k(rv7.U4, 2, Long.valueOf(j));
                    lj7 s1 = lj7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new wc5(s1, N0, obj2, (byte) 20), 64);
                }
                deVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = lj7.s1(dlc.t0).Z3.edit();
                if (j != 0) {
                    edit.putInt("color_" + j, 0);
                } else if (i2 == 1) {
                    edit.putInt("MessagesLed", 0);
                } else if (i2 == 0) {
                    edit.putInt("GroupLed", 0);
                } else if (i2 == 3) {
                    edit.putInt("StoriesLed", 0);
                } else if (i2 == 5 || i2 == 4) {
                    edit.putInt("ReactionsLed", 0);
                } else {
                    edit.putInt("ChannelLed", 0);
                }
                edit.commit();
                runnable.run();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // xt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        xmc xmcVar = (xmc) this.d;
        int i = this.c;
        long j = this.b;
        vt5 p = imageReceiver.p();
        vt5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof f6d) {
                list = ((f6d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                xmcVar.a(new x5d(bitmap, 0, list));
                hh2.e(i);
                hh2.s.b(new dh2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        xmcVar.a(new x5d(bitmap, 0, list));
        hh2.e(i);
        hh2.s.b(new dh2(j, bitmap, (byte) 0));
    }

    public /* synthetic */ fg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ fg(ok okVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = okVar;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ fg(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ fg(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
    }
}
