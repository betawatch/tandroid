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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class eh implements te, mb6, xq5, c37, f37, ui7, zt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eh(cl clVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = clVar;
        this.c = i;
        this.b = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // xq5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        yjf yjfVar = (yjf) this.d;
        int i = this.c;
        long j = this.b;
        vq5 o = imageReceiver.o();
        vq5 t = imageReceiver.t();
        if (!z || o == null) {
            return;
        }
        if (t != null) {
            Drawable drawable = t.d;
            if (drawable instanceof m4g) {
                list = ((m4g) drawable).a;
                bitmap = o.c;
                if (bitmap == null) {
                    Drawable drawable2 = o.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                yjfVar.a(new e4g(bitmap, 0, list));
                gf2.e(i);
                gf2.s.b(new df2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = o.c;
        if (bitmap == null) {
        }
        yjfVar.a(new e4g(bitmap, 0, list));
        gf2.e(i);
        gf2.s.b(new df2(j, bitmap, (byte) 0));
    }

    @Override // ui7
    public final void a(String str) {
        ((tla) this.d).M0(this.c, str, this.b);
    }

    @Override // zt2
    public final void accept(Object obj) {
        vhb vhbVar = (vhb) this.d;
        y43 y43Var = (y43) obj;
        vhbVar.h.getClass();
        byte[] T = fk7.T(y43Var.a, y43Var.c);
        h48 h48Var = vhbVar.c;
        h48Var.L(T.length, T);
        vhbVar.a.e(T.length, h48Var);
        long j = y43Var.b;
        qq4 qq4Var = vhbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            a7i.q(qq4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = qq4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        vhbVar.a.a(j2, this.c | 1, T.length, 0, null);
    }

    @Override // c37
    public final void g(yl8 yl8Var, l07 l07Var) {
        i37 i37Var = (i37) this.d;
        yl8Var.p(i37Var.f(l07Var, yl8Var, this.c), this.b);
    }

    @Override // mb6
    public final void invoke(Object obj) {
        ((dl) obj).c((cl) this.d, this.c, this.b);
    }

    @Override // f37
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        long j;
        try {
            vr5 a = l41.a((IBinder) this.d);
            tr5 p = vr5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(ww6.a(l07Var.c, bundle));
            }
            wd9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                n17Var.t();
                i3 = n17Var.t.l0();
                n17Var.t();
                j = n17Var.t.k();
            } else {
                j = this.b;
            }
            return n17Var.o(l07Var, g, i3, j);
        } catch (RuntimeException e) {
            log.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return hyh.b(e);
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                byte b2 = 2;
                if (j > 0) {
                    t8d c2 = gg7.w1(i2).c2(zhf.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str = c2.about;
                        if ((str != null ? str : "").equals(trim)) {
                            pm.x1(editText);
                            bfVar.dismiss();
                            break;
                        } else {
                            c2.about = trim;
                            ws7.f(i2).k(70, Long.valueOf(j), c2);
                        }
                    }
                    hzd hzdVar = new hzd();
                    hzdVar.about = trim;
                    ws7.e().k(ws7.Y4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(hzdVar, new mf1(b2), 2);
                } else {
                    long j2 = -j;
                    lqb P0 = gg7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str2 = P0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            pm.x1(editText);
                            bfVar.dismiss();
                            break;
                        } else {
                            P0.about = obj2;
                            ws7 f = ws7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, P0, 0, bool, bool);
                        }
                    }
                    ws7.e().k(ws7.Y4, 2, Long.valueOf(j));
                    gg7 w1 = gg7.w1(i2);
                    p8e p8eVar = new p8e();
                    p8eVar.peer = w1.n1(-j2);
                    p8eVar.about = obj2;
                    w1.getConnectionsManager().sendRequest(p8eVar, new ub5(w1, P0, obj2, (byte) 23), 64);
                }
                bfVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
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

    public /* synthetic */ eh(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ eh(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ eh(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }
}
