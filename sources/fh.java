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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fh implements ve, bl6, tz5, oc7, rc7, ys7, fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fh(nl nlVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = nlVar;
        this.c = i;
        this.b = j;
    }

    @Override // ys7
    public final void a(String str) {
        ((s1b) this.d).L0(this.c, str, this.b);
    }

    @Override // fy2
    public final void accept(Object obj) {
        vyb vybVar = (vyb) this.d;
        i93 i93Var = (i93) obj;
        vybVar.h.getClass();
        byte[] t = zn2.t(i93Var.a, i93Var.c);
        te8 te8Var = vybVar.c;
        te8Var.L(t.length, t);
        vybVar.a.e(t.length, te8Var);
        long j = i93Var.b;
        cx4 cx4Var = vybVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            i4h.q(cx4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = cx4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        vybVar.a.a(j2, this.c | 1, t.length, 0, null);
    }

    @Override // oc7
    public final void g(kx8 kx8Var, z97 z97Var) {
        uc7 uc7Var = (uc7) this.d;
        kx8Var.p(uc7Var.f(z97Var, kx8Var, this.c), this.b);
    }

    @Override // bl6
    public final void invoke(Object obj) {
        ((ol) obj).j((nl) this.d, this.c, this.b);
    }

    @Override // rc7
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        long j;
        try {
            t06 a = z51.a((IBinder) this.d);
            r06 p = t06.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(l67.a(z97Var.c, bundle));
            }
            tq9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                ab7Var.t();
                i3 = ab7Var.t.l0();
                ab7Var.t();
                j = ab7Var.t.j();
            } else {
                j = this.b;
            }
            return ab7Var.o(z97Var, g, i3, j);
        } catch (RuntimeException e) {
            rmf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return kvg.b(e);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull c2 = kq7.w1(i2).c2(mfe.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str = c2.about;
                        if ((str != null ? str : "").equals(trim)) {
                            an.x1(editText);
                            dfVar.dismiss();
                            break;
                        } else {
                            c2.about = trim;
                            e38.f(i2).k(70, Long.valueOf(j), c2);
                        }
                    }
                    fvc fvcVar = new fvc();
                    fvcVar.about = trim;
                    e38.e().k(e38.Y4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(fvcVar, new cj2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull P0 = kq7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str2 = P0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            an.x1(editText);
                            dfVar.dismiss();
                            break;
                        } else {
                            P0.about = obj2;
                            e38 f = e38.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, P0, 0, bool, bool);
                        }
                    }
                    e38.e().k(e38.Y4, 2, Long.valueOf(j));
                    kq7 w1 = kq7.w1(i2);
                    r4d r4dVar = new r4d();
                    r4dVar.peer = w1.n1(-j2);
                    r4dVar.about = obj2;
                    w1.getConnectionsManager().sendRequest(r4dVar, new qi5(w1, P0, obj2, (byte) 23), 64);
                }
                dfVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = kq7.w1(mfe.w0).c4.edit();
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
    @Override // tz5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        qhe qheVar = (qhe) this.d;
        int i = this.c;
        long j = this.b;
        qz5 o = imageReceiver.o();
        qz5 t = imageReceiver.t();
        if (!z || o == null) {
            return;
        }
        if (t != null) {
            Drawable drawable = t.d;
            if (drawable instanceof n2f) {
                list = ((n2f) drawable).a;
                bitmap = o.c;
                if (bitmap == null) {
                    Drawable drawable2 = o.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                qheVar.a(new f2f(bitmap, 0, list));
                fj2.e(i);
                fj2.s.b(new bj2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = o.c;
        if (bitmap == null) {
        }
        qheVar.a(new f2f(bitmap, 0, list));
        fj2.e(i);
        fj2.s.b(new bj2(j, bitmap, (byte) 0));
    }

    public /* synthetic */ fh(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ fh(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ fh(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }
}
