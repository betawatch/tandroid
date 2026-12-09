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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg implements vd, ud6, bt5, e57, h57, kl7, uv2 {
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

    @Override // kl7
    public final void a(String str) {
        ((kra) this.d).J0(this.c, str, this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // bt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        glc glcVar = (glc) this.d;
        int i = this.c;
        long j = this.b;
        zs5 p = imageReceiver.p();
        zs5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof m4d) {
                list = ((m4d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                glcVar.a(new e4d(bitmap, 0, list));
                zg2.e(i);
                zg2.s.b(new vg2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        glcVar.a(new e4d(bitmap, 0, list));
        zg2.e(i);
        zg2.s.b(new vg2(j, bitmap, (byte) 0));
    }

    @Override // uv2
    public final void accept(Object obj) {
        gnb gnbVar = (gnb) this.d;
        y63 y63Var = (y63) obj;
        gnbVar.h.getClass();
        byte[] k3 = egf.k3(y63Var.a, y63Var.c);
        z58 z58Var = gnbVar.c;
        z58Var.L(k3.length, k3);
        gnbVar.a.e(k3.length, z58Var);
        long j = y63Var.b;
        ur4 ur4Var = gnbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            p5f.p(ur4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = ur4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        gnbVar.a.a(j2, this.c | 1, k3.length, 0, null);
    }

    @Override // e57
    public final void f(po8 po8Var, p27 p27Var) {
        k57 k57Var = (k57) this.d;
        po8Var.p(k57Var.f(p27Var, po8Var, this.c), this.b);
    }

    @Override // ud6
    public final void invoke(Object obj) {
        ((pk) obj).n((ok) this.d, this.c, this.b);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = xi7.s1(i2).Y1(njc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            dv7.f(i2).k(70, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    dv7.e().k(dv7.U4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new wg2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = xi7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            bm.w1(editText);
                            deVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            dv7 f = dv7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                    dv7.e().k(dv7.U4, 2, Long.valueOf(j));
                    xi7 s1 = xi7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new zb5(s1, N0, obj2, (byte) 20), 64);
                }
                deVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = xi7.s1(njc.t0).Z3.edit();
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

    @Override // h57
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        long j;
        try {
            cu5 a = o41.a((IBinder) this.d);
            zt5 p = cu5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(yy6.a(p27Var.c, bundle));
            }
            mh9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                q37Var.t();
                i3 = q37Var.t.l0();
                q37Var.t();
                j = q37Var.t.k();
            } else {
                j = this.b;
            }
            return q37Var.o(p27Var, f, i3, j);
        } catch (RuntimeException e) {
            ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return rwe.b(e);
        }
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

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }
}
