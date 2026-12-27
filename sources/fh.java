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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class fh implements ve, zk6, rz5, ac7, dc7, ks7, ey2 {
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

    @Override // ks7
    public final void a(String str) {
        ((t0b) this.d).L0(this.c, str, this.b);
    }

    @Override // ey2
    public final void accept(Object obj) {
        oxb oxbVar = (oxb) this.d;
        h93 h93Var = (h93) obj;
        oxbVar.h.getClass();
        byte[] t = yn2.t(h93Var.a, h93Var.c);
        td8 td8Var = oxbVar.c;
        td8Var.L(t.length, t);
        oxbVar.a.e(t.length, td8Var);
        long j = h93Var.b;
        bx4 bx4Var = oxbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            v2h.q(bx4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = bx4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        oxbVar.a.a(j2, this.c | 1, t.length, 0, null);
    }

    @Override // ac7
    public final void f(kw8 kw8Var, l97 l97Var) {
        gc7 gc7Var = (gc7) this.d;
        kw8Var.p(gc7Var.f(l97Var, kw8Var, this.c), this.b);
    }

    @Override // zk6
    public final void invoke(Object obj) {
        ((ol) obj).j((nl) this.d, this.c, this.b);
    }

    @Override // dc7
    public final Object m(ma7 ma7Var, l97 l97Var, int i) {
        long j;
        try {
            r06 a = y51.a((IBinder) this.d);
            p06 p = r06.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(x57.a(l97Var.c, bundle));
            }
            up9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                ma7Var.t();
                i3 = ma7Var.t.l0();
                ma7Var.t();
                j = ma7Var.t.j();
            } else {
                j = this.b;
            }
            return ma7Var.o(l97Var, g, i3, j);
        } catch (RuntimeException e) {
            flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return wtg.b(e);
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
                    TLRPC.UserFull c2 = wp7.w1(i2).c2(aee.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str = c2.about;
                        if ((str != null ? str : "").equals(trim)) {
                            an.x1(editText);
                            dfVar.dismiss();
                            break;
                        } else {
                            c2.about = trim;
                            q28.f(i2).k(70, Long.valueOf(j), c2);
                        }
                    }
                    xtc xtcVar = new xtc();
                    xtcVar.about = trim;
                    q28.e().k(q28.Y4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(xtcVar, new bj2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull P0 = wp7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str2 = P0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            an.x1(editText);
                            dfVar.dismiss();
                            break;
                        } else {
                            P0.about = obj2;
                            q28 f = q28.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, P0, 0, bool, bool);
                        }
                    }
                    q28.e().k(q28.Y4, 2, Long.valueOf(j));
                    wp7 w1 = wp7.w1(i2);
                    j3d j3dVar = new j3d();
                    j3dVar.peer = w1.n1(-j2);
                    j3dVar.about = obj2;
                    w1.getConnectionsManager().sendRequest(j3dVar, new oi5(w1, P0, obj2, (byte) 20), 64);
                }
                dfVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = wp7.w1(aee.w0).c4.edit();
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
    @Override // rz5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        ege egeVar = (ege) this.d;
        int i = this.c;
        long j = this.b;
        oz5 o = imageReceiver.o();
        oz5 t = imageReceiver.t();
        if (!z || o == null) {
            return;
        }
        if (t != null) {
            Drawable drawable = t.d;
            if (drawable instanceof y0f) {
                list = ((y0f) drawable).a;
                bitmap = o.c;
                if (bitmap == null) {
                    Drawable drawable2 = o.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                egeVar.a(new q0f(bitmap, 0, list));
                ej2.e(i);
                ej2.s.b(new aj2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = o.c;
        if (bitmap == null) {
        }
        egeVar.a(new q0f(bitmap, 0, list));
        ej2.e(i);
        ej2.s.b(new aj2(j, bitmap, (byte) 0));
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

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }
}
