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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ch implements re, af6, fu5, z67, c77, an7, ov2 {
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
    @Override // fu5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        ubf ubfVar = (ubf) this.d;
        int i = this.c;
        long j = this.b;
        cu5 o = imageReceiver.o();
        cu5 t = imageReceiver.t();
        if (!z || o == null) {
            return;
        }
        if (t != null) {
            Drawable drawable = t.d;
            if (drawable instanceof swf) {
                list = ((swf) drawable).a;
                bitmap = o.c;
                if (bitmap == null) {
                    Drawable drawable2 = o.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                ubfVar.a(new kwf(bitmap, 0, list));
                tg2.e(i);
                tg2.s.b(new qg2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = o.c;
        if (bitmap == null) {
        }
        ubfVar.a(new kwf(bitmap, 0, list));
        tg2.e(i);
        tg2.s.b(new qg2(j, bitmap, (byte) 0));
    }

    @Override // an7
    public final void a(String str) {
        ((nsa) this.d).M0(this.c, str, this.b);
    }

    @Override // ov2
    public final void accept(Object obj) {
        gpb gpbVar = (gpb) this.d;
        n63 n63Var = (n63) obj;
        gpbVar.h.getClass();
        byte[] g = lo7.g(n63Var.a, n63Var.c);
        r88 r88Var = gpbVar.c;
        r88Var.L(g.length, g);
        gpbVar.a.e(g.length, r88Var);
        long j = n63Var.b;
        et4 et4Var = gpbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            wyh.q(et4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = et4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        gpbVar.a.a(j2, this.c | 1, g.length, 0, null);
    }

    @Override // z67
    public final void d(sq8 sq8Var, j47 j47Var) {
        f77 f77Var = (f77) this.d;
        sq8Var.p(f77Var.f(j47Var, sq8Var, this.c), this.b);
    }

    @Override // af6
    public final void invoke(Object obj) {
        ((bl) obj).d((al) this.d, this.c, this.b);
    }

    @Override // c77
    public final Object o(l57 l57Var, j47 j47Var, int i) {
        long j;
        try {
            fv5 a = x41.a((IBinder) this.d);
            dv5 p = fv5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(u07.a(j47Var.c, bundle));
            }
            gj9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                l57Var.t();
                i3 = l57Var.t.l0();
                l57Var.t();
                j = l57Var.t.k();
            } else {
                j = this.b;
            }
            return l57Var.o(j47Var, g, i3, j);
        } catch (RuntimeException e) {
            tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return uph.b(e);
        }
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
                    l2d c2 = mk7.w1(i2).c2(t9f.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str = c2.about;
                        if ((str != null ? str : "").equals(trim)) {
                            nm.x1(editText);
                            zeVar.dismiss();
                            break;
                        } else {
                            c2.about = trim;
                            ex7.f(i2).k(70, Long.valueOf(j), c2);
                        }
                    }
                    fqd fqdVar = new fqd();
                    fqdVar.about = trim;
                    ex7.e().k(ex7.Y4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(fqdVar, new bg1(b2), 2);
                } else {
                    long j2 = -j;
                    dxb P0 = mk7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str2 = P0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            nm.x1(editText);
                            zeVar.dismiss();
                            break;
                        } else {
                            P0.about = obj2;
                            ex7 f = ex7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, P0, 0, bool, bool);
                        }
                    }
                    ex7.e().k(ex7.Y4, 2, Long.valueOf(j));
                    mk7 w1 = mk7.w1(i2);
                    ozd ozdVar = new ozd();
                    ozdVar.peer = w1.n1(-j2);
                    ozdVar.about = obj2;
                    w1.getConnectionsManager().sendRequest(ozdVar, new oe5(w1, P0, obj2, (byte) 23), 64);
                }
                zeVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = mk7.w1(t9f.w0).c4.edit();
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

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }
}
