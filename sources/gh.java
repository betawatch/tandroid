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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh implements te, j96, zo5, u07, x07, fg7, ct2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gh(cl clVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = clVar;
        this.c = i;
        this.b = j;
    }

    @Override // fg7
    public final void a(String str) {
        ((yga) this.d).M0(this.c, str, this.b);
    }

    @Override // ct2
    public final void accept(Object obj) {
        ncb ncbVar = (ncb) this.d;
        v33 v33Var = (v33) obj;
        ncbVar.h.getClass();
        byte[] y = qh7.y(v33Var.a, v33Var.c);
        r18 r18Var = ncbVar.c;
        r18Var.L(y.length, y);
        ncbVar.a.e(y.length, r18Var);
        long j = v33Var.b;
        wo4 wo4Var = ncbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            d7i.q(wo4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = wo4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        ncbVar.a.a(j2, this.c | 1, y.length, 0, null);
    }

    @Override // u07
    public final void d(ej8 ej8Var, ey6 ey6Var) {
        a17 a17Var = (a17) this.d;
        ej8Var.p(a17Var.f(ey6Var, ej8Var, this.c), this.b);
    }

    @Override // j96
    public final void invoke(Object obj) {
        ((dl) obj).c((cl) this.d, this.c, this.b);
    }

    @Override // x07
    public final Object k(gz6 gz6Var, ey6 ey6Var, int i) {
        long j;
        try {
            xp5 a = f41.a((IBinder) this.d);
            vp5 p = xp5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(pu6.a(ey6Var.c, bundle));
            }
            da9 g = p.g();
            int i3 = this.c;
            if (i3 == -1) {
                gz6Var.t();
                i3 = gz6Var.t.l0();
                gz6Var.t();
                j = gz6Var.t.l();
            } else {
                j = this.b;
            }
            return gz6Var.o(ey6Var, g, i3, j);
        } catch (RuntimeException e) {
            dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return fyh.b(e);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                byte b2 = 2;
                if (j > 0) {
                    x8d c2 = rd7.w1(i2).c2(yhf.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (c2 != null) {
                        String str = c2.about;
                        if ((str != null ? str : "").equals(trim)) {
                            pm.x1(editText);
                            bfVar.dismiss();
                            break;
                        } else {
                            c2.about = trim;
                            jq7.f(i2).k(70, Long.valueOf(j), c2);
                        }
                    }
                    mzd mzdVar = new mzd();
                    mzdVar.about = trim;
                    jq7.e().k(jq7.Y4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(mzdVar, new gf1(b2), 2);
                } else {
                    long j2 = -j;
                    nlb P0 = rd7.w1(i2).P0(j2);
                    String obj2 = editText.getText().toString();
                    if (P0 != null) {
                        String str2 = P0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            pm.x1(editText);
                            bfVar.dismiss();
                            break;
                        } else {
                            P0.about = obj2;
                            jq7 f = jq7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, P0, 0, bool, bool);
                        }
                    }
                    jq7.e().k(jq7.Y4, 2, Long.valueOf(j));
                    rd7 w1 = rd7.w1(i2);
                    u8e u8eVar = new u8e();
                    u8eVar.peer = w1.n1(-j2);
                    u8eVar.about = obj2;
                    w1.getConnectionsManager().sendRequest(u8eVar, new y95(w1, P0, obj2, (byte) 23), 64);
                }
                bfVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = rd7.w1(yhf.w0).c4.edit();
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
    @Override // zo5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        xjf xjfVar = (xjf) this.d;
        int i = this.c;
        long j = this.b;
        xo5 o = imageReceiver.o();
        xo5 t = imageReceiver.t();
        if (!z || o == null) {
            return;
        }
        if (t != null) {
            Drawable drawable = t.d;
            if (drawable instanceof j4g) {
                list = ((j4g) drawable).a;
                bitmap = o.c;
                if (bitmap == null) {
                    Drawable drawable2 = o.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                xjfVar.a(new b4g(bitmap, 0, list));
                le2.e(i);
                le2.s.b(new ie2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = o.c;
        if (bitmap == null) {
        }
        xjfVar.a(new b4g(bitmap, 0, list));
        le2.e(i);
        le2.s.b(new ie2(j, bitmap, (byte) 0));
    }

    public /* synthetic */ gh(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ gh(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ gh(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }
}
