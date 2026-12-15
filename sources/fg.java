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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg implements vd, pe6, vt5, n57, q57, ul7, ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fg(ok okVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = okVar;
        this.c = i;
        this.b = j;
    }

    @Override // ul7
    public final void a(String str) {
        ((nsa) this.d).J0(this.c, str, this.b);
    }

    @Override // ew2
    public final void accept(Object obj) {
        nob nobVar = (nob) this.d;
        k73 k73Var = (k73) obj;
        nobVar.h.getClass();
        byte[] l3 = ohf.l3(k73Var.a, k73Var.c);
        p68 p68Var = nobVar.c;
        p68Var.L(l3.length, l3);
        nobVar.a.e(l3.length, p68Var);
        long j = k73Var.b;
        fs4 fs4Var = nobVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            a7f.p(fs4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = fs4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        nobVar.a.a(j2, this.c | 1, l3.length, 0, null);
    }

    @Override // n57
    public final void f(fp8 fp8Var, x27 x27Var) {
        t57 t57Var = (t57) this.d;
        fp8Var.p(t57Var.f(x27Var, fp8Var, this.c), this.b);
    }

    @Override // pe6
    public final void invoke(Object obj) {
        ((pk) obj).n((ok) this.d, this.c, this.b);
    }

    @Override // q57
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        long j;
        try {
            wu5 a = o41.a((IBinder) this.d);
            tu5 p = wu5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(hz6.a(x27Var.c, bundle));
            }
            fi9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                a47Var.t();
                i3 = a47Var.t.l0();
                a47Var.t();
                j = a47Var.t.n();
            } else {
                j = this.b;
            }
            return a47Var.o(x27Var, f, i3, j);
        } catch (RuntimeException e) {
            zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return dye.b(e);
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
                    TLRPC.UserFull Y1 = ij7.s1(i2).Y1(wkc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            ov7.f(i2).k(70, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    ov7.e().k(ov7.U4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new eh2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = ij7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            ov7 f = ov7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                    ov7.e().k(ov7.U4, 2, Long.valueOf(j));
                    ij7 s1 = ij7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new uc5(s1, N0, obj2, (byte) 20), 64);
                }
                deVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = ij7.s1(wkc.t0).Z3.edit();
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
    @Override // vt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        qmc qmcVar = (qmc) this.d;
        int i = this.c;
        long j = this.b;
        tt5 p = imageReceiver.p();
        tt5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof v5d) {
                list = ((v5d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                qmcVar.a(new n5d(bitmap, 0, list));
                hh2.e(i);
                hh2.s.b(new dh2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        qmcVar.a(new n5d(bitmap, 0, list));
        hh2.e(i);
        hh2.s.b(new dh2(j, bitmap, (byte) 0));
    }

    public /* synthetic */ fg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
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

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // vt5
    public final void x(int i, Drawable drawable) {
    }
}
