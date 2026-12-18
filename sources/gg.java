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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gg implements wd, yj6, uy5, jb7, mb7, qr7, kx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gg(int i, long j, ug7 ug7Var) {
        this.a = (byte) 8;
        this.c = i;
        this.d = ug7Var;
        this.b = j;
    }

    @Override // qr7
    public final void a(String str) {
        ((m0b) this.d).K0(this.c, str, this.b);
    }

    @Override // kx2
    public final void accept(Object obj) {
        zwb zwbVar = (zwb) this.d;
        n83 n83Var = (n83) obj;
        zwbVar.h.getClass();
        byte[] s = en2.s(n83Var.a, n83Var.c);
        jd8 jd8Var = zwbVar.c;
        jd8Var.L(s.length, s);
        zwbVar.a.e(s.length, jd8Var);
        long j = n83Var.b;
        ew4 ew4Var = zwbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            nif.q(ew4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = ew4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        zwbVar.a.a(j2, this.c | 1, s.length, 0, null);
    }

    public final void b(String str) {
        ug7 ug7Var = (ug7) this.d;
        long j = this.b;
        if (d0d.a(ug7Var, j)) {
            String str2 = j + "|" + ep7.e1().getInt("videoCaptionsEpoch", 0) + "|" + str;
            if (str2.equals(ug7Var.k.videoSpeechLanguage)) {
                return;
            }
            ug7Var.k.videoSpeechLanguage = str2;
            sr7.a0(this.c).c2(ug7.B0(ug7Var.k), ug7Var.k);
        }
    }

    @Override // jb7
    public final void g(cw8 cw8Var, v87 v87Var) {
        pb7 pb7Var = (pb7) this.d;
        cw8Var.p(pb7Var.f(v87Var, cw8Var, this.c), this.b);
    }

    @Override // mb7
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        long j;
        try {
            uz5 a = f51.a((IBinder) this.d);
            sz5 p = uz5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(g57.a(v87Var.c, bundle));
            }
            hp9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                w97Var.t();
                i3 = w97Var.t.l0();
                w97Var.t();
                j = w97Var.t.k();
            } else {
                j = this.b;
            }
            return w97Var.o(v87Var, g, i3, j);
        } catch (RuntimeException e) {
            v0e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return l9f.b(e);
        }
    }

    @Override // yj6
    public final void invoke(Object obj) {
        ((qk) obj).m((pk) this.d, this.c, this.b);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = ep7.s1(i2).Y1(ztc.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            cm.w1(editText);
                            eeVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            v18.f(i2).k(70, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    v18.e().k(v18.U4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new hi2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = ep7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            cm.w1(editText);
                            eeVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            v18 f = v18.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                    v18.e().k(v18.U4, 2, Long.valueOf(j));
                    ep7 s1 = ep7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new sh5(s1, N0, obj2, (byte) 23), 64);
                }
                eeVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = ep7.s1(ztc.w0).c4.edit();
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
    @Override // uy5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        yvc yvcVar = (yvc) this.d;
        int i = this.c;
        long j = this.b;
        sy5 o = imageReceiver.o();
        sy5 t = imageReceiver.t();
        if (!z || o == null) {
            return;
        }
        if (t != null) {
            Drawable drawable = t.d;
            if (drawable instanceof rgd) {
                list = ((rgd) drawable).a;
                bitmap = o.c;
                if (bitmap == null) {
                    Drawable drawable2 = o.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                yvcVar.a(new jgd(bitmap, 0, list));
                ki2.e(i);
                ki2.s.b(new gi2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = o.c;
        if (bitmap == null) {
        }
        yvcVar.a(new jgd(bitmap, 0, list));
        ki2.e(i);
        ki2.s.b(new gi2(j, bitmap, (byte) 0));
    }

    public /* synthetic */ gg(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ gg(pk pkVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = pkVar;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ gg(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ gg(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }
}
