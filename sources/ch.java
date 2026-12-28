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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ch implements re, we6, du5, r57, u57, vl7, nv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ch(al alVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = alVar;
        this.c = i;
        this.b = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // du5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        d8f d8fVar = (d8f) this.d;
        int i = this.c;
        long j = this.b;
        au5 o = imageReceiver.o();
        au5 t = imageReceiver.t();
        if (!z || o == null) {
            return;
        }
        if (t != null) {
            Drawable drawable = t.d;
            if (drawable instanceof ysf) {
                list = ((ysf) drawable).a;
                bitmap = o.c;
                if (bitmap == null) {
                    Drawable drawable2 = o.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                d8fVar.a(new qsf(bitmap, 0, list));
                sg2.e(i);
                sg2.s.b(new pg2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = o.c;
        if (bitmap == null) {
        }
        d8fVar.a(new qsf(bitmap, 0, list));
        sg2.e(i);
        sg2.s.b(new pg2(j, bitmap, (byte) 0));
    }

    @Override // vl7
    public final void a(String str) {
        ((uqa) this.d).M0(this.c, str, this.b);
    }

    @Override // nv2
    public final void accept(Object obj) {
        ymb ymbVar = (ymb) this.d;
        m63 m63Var = (m63) obj;
        ymbVar.h.getClass();
        byte[] g = gn7.g(m63Var.a, m63Var.c);
        z68 z68Var = ymbVar.c;
        z68Var.L(g.length, g);
        ymbVar.a.e(g.length, z68Var);
        long j = m63Var.b;
        dt4 dt4Var = ymbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            evh.q(dt4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = dt4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        ymbVar.a.a(j2, this.c | 1, g.length, 0, null);
    }

    @Override // r57
    public final void d(ap8 ap8Var, c37 c37Var) {
        x57 x57Var = (x57) this.d;
        ap8Var.p(x57Var.f(c37Var, ap8Var, this.c), this.b);
    }

    @Override // u57
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        long j;
        try {
            dv5 a = w41.a((IBinder) this.d);
            bv5 p = dv5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(nz6.a(c37Var.c, bundle));
            }
            oh9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                d47Var.t();
                i3 = d47Var.t.l0();
                d47Var.t();
                j = d47Var.t.k();
            } else {
                j = this.b;
            }
            return d47Var.o(c37Var, g, i3, j);
        } catch (RuntimeException e) {
            cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return bmh.b(e);
        }
    }

    @Override // we6
    public final void invoke(Object obj) {
        ((bl) obj).d((al) this.d, this.c, this.b);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                byte b2 = 2;
                if (j > 0) {
                    rzc c2 = gj7.w1(i2).c2(b6f.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str = c2.about;
                        if ((str != null ? str : "").equals(trim)) {
                            nm.x1(editText);
                            zeVar.dismiss();
                            break;
                        } else {
                            c2.about = trim;
                            yv7.f(i2).k(70, Long.valueOf(j), c2);
                        }
                    }
                    knd kndVar = new knd();
                    kndVar.about = trim;
                    yv7.e().k(yv7.Y4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(kndVar, new ag1(b2), 2);
                } else {
                    long j2 = -j;
                    vub P0 = gj7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str2 = P0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            nm.x1(editText);
                            zeVar.dismiss();
                            break;
                        } else {
                            P0.about = obj2;
                            yv7 f = yv7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, P0, 0, bool, bool);
                        }
                    }
                    yv7.e().k(yv7.Y4, 2, Long.valueOf(j));
                    gj7 w1 = gj7.w1(i2);
                    twd twdVar = new twd();
                    twdVar.peer = w1.n1(-j2);
                    twdVar.about = obj2;
                    w1.getConnectionsManager().sendRequest(twdVar, new me5(w1, P0, obj2, (byte) 20), 64);
                }
                zeVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = gj7.w1(b6f.w0).c4.edit();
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

    public /* synthetic */ ch(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ ch(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ ch(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }
}
