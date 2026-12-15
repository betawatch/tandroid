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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg implements vd, se6, yt5, r57, u57, yl7, ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fg(int i, long j, bb7 bb7Var) {
        this.a = (byte) 8;
        this.c = i;
        this.d = bb7Var;
        this.b = j;
    }

    @Override // yl7
    public final void a(String str) {
        ((rsa) this.d).J0(this.c, str, this.b);
    }

    @Override // ew2
    public final void accept(Object obj) {
        xob xobVar = (xob) this.d;
        k73 k73Var = (k73) obj;
        xobVar.h.getClass();
        byte[] l3 = aif.l3(k73Var.a, k73Var.c);
        t68 t68Var = xobVar.c;
        t68Var.L(l3.length, l3);
        xobVar.a.e(l3.length, t68Var);
        long j = k73Var.b;
        is4 is4Var = xobVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            m7f.p(is4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = is4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        xobVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    public final void b(String str) {
        bb7 bb7Var = (bb7) this.d;
        long j = this.b;
        if (xpc.a(bb7Var, j)) {
            String str2 = j + "|" + mj7.e1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(bb7Var.k.videoSpeechLanguage)) {
                return;
            }
            bb7Var.k.videoSpeechLanguage = str2;
            am7.a0(this.c).c2(bb7.B0(bb7Var.k), bb7Var.k);
        }
    }

    @Override // r57
    public final void f(jp8 jp8Var, b37 b37Var) {
        x57 x57Var = (x57) this.d;
        jp8Var.p(x57Var.f(b37Var, jp8Var, this.c), this.b);
    }

    @Override // se6
    public final void invoke(Object obj) {
        ((pk) obj).n((ok) this.d, this.c, this.b);
    }

    @Override // u57
    public final Object k(e47 e47Var, b37 b37Var, int i) {
        long j;
        try {
            zu5 a = o41.a((IBinder) this.d);
            wu5 p = zu5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(lz6.a(b37Var.c, bundle));
            }
            ji9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                e47Var.t();
                i3 = e47Var.t.l0();
                e47Var.t();
                j = e47Var.t.n();
            } else {
                j = this.b;
            }
            return e47Var.o(b37Var, f, i3, j);
        } catch (RuntimeException e) {
            lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return pye.b(e);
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
                    TLRPC.UserFull Y1 = mj7.s1(i2).Y1(glc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            sv7.f(i2).k(70, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    sv7.e().k(sv7.U4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new eh2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = mj7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            sv7 f = sv7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                    sv7.e().k(sv7.U4, 2, Long.valueOf(j));
                    mj7 s1 = mj7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new xc5(s1, N0, obj2, (byte) 20), 64);
                }
                deVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = mj7.s1(glc.t0).Z3.edit();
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
    @Override // yt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        zmc zmcVar = (zmc) this.d;
        int i = this.c;
        long j = this.b;
        wt5 p = imageReceiver.p();
        wt5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof h6d) {
                list = ((h6d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                zmcVar.a(new z5d(bitmap, 0, list));
                hh2.e(i);
                hh2.s.b(new dh2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        zmcVar.a(new z5d(bitmap, 0, list));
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

    @Override // yt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // yt5
    public final void x(int i, Drawable drawable) {
    }
}
