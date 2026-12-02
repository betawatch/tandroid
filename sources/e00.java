// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        byte b2 = 3;
        int i2 = -1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((l00) obj).onBackPressed();
                break;
            case 1:
                qk4 qk4Var = (qk4) obj;
                ((Context) qk4Var.b).unregisterReceiver((o00) qk4Var.c);
                break;
            case 2:
                o00 o00Var = (o00) obj;
                if (o00Var.c.a) {
                    o00Var.a.a.v1(3, false);
                    break;
                }
                break;
            case 3:
                ((t00) obj).o();
                break;
            case 4:
                ((e30) obj).n.n1.setVisibility(8);
                break;
            case 5:
                cc6 cc6Var = (cc6) obj;
                cc6Var.getClass();
                if (Thread.currentThread() == cc6Var.a) {
                    cc6Var.e(-1, new v00(b2));
                    break;
                }
                break;
            case 6:
                ((w70) ((x70) obj).d).Q();
                break;
            case 7:
                ad0 ad0Var = (ad0) obj;
                if (!ad0Var.x) {
                    ad0Var.x = true;
                    wz9.d(new c(ad0Var, (byte) 13));
                    break;
                }
                break;
            case 8:
                ae0 ae0Var = (ae0) obj;
                ae0Var.b.g3.O(true);
                ae0Var.Z(true);
                break;
            case 9:
                ff0 ff0Var = (ff0) obj;
                new w4b(ff0Var.getContext(), ff0Var.b).show();
                break;
            case 10:
                try {
                    ((Bitmap) obj).recycle();
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 11:
                tl0 tl0Var = (tl0) obj;
                tl0Var.o = true;
                tl0Var.d.invalidate();
                break;
            case 12:
                sl0 sl0Var = (sl0) obj;
                if (!sl0Var.a) {
                    tl0 tl0Var2 = sl0Var.d;
                    Bitmap[] bitmapArr = tl0Var2.g;
                    Canvas[] canvasArr = tl0Var2.h;
                    tl0Var2.g = tl0Var2.f;
                    tl0Var2.h = tl0Var2.i;
                    tl0Var2.f = bitmapArr;
                    tl0Var2.i = canvasArr;
                    tl0Var2.k = false;
                    y81 y81Var = tl0Var2.d;
                    if (y81Var != null) {
                        y81Var.invalidate();
                        break;
                    }
                }
                break;
            case 13:
                qm0 qm0Var = ((vm0) obj).t;
                if (qm0Var != null) {
                    qm0Var.d();
                    break;
                }
                break;
            case 14:
                qm0 qm0Var2 = (qm0) obj;
                qm0Var2.o = (Bitmap) qm0Var2.n.c;
                qm0Var2.d();
                break;
            case 15:
                an0 an0Var = (an0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < an0Var.a.getChildCount()) {
                        View childAt = an0Var.a.getChildAt(i3);
                        an0Var.a.getClass();
                        i2 = RecyclerView.S(childAt);
                        if (i2 < 0) {
                            i3++;
                        } else {
                            i = childAt.getTop();
                        }
                    } else {
                        i = 0;
                    }
                }
                an0Var.a.g3.O(true);
                wa waVar = an0Var.a;
                if (i2 < 0) {
                    waVar.f3.g1(0, 0);
                    break;
                } else {
                    waVar.f3.g1(i2, i);
                    break;
                }
            case 16:
                db dbVar = ((an0) ((zm0) obj).c).f;
                if (dbVar != null) {
                    dbVar.d();
                    break;
                }
                break;
            case 17:
                ((qo0) obj).a(null);
                break;
            case 18:
                ((to0) obj).a(null);
                break;
            case 19:
                ((u65) obj).a(Collections.EMPTY_LIST);
                break;
            case 20:
                ((fq0) obj).invalidateSelf();
                break;
            case 21:
                ((gq0) obj).invalidateSelf();
                break;
            case 22:
                ((iq0) obj).d();
                break;
            case 23:
                vq0 vq0Var = (vq0) obj;
                ol.r(vq0Var.b0);
                vq0Var.N = false;
                vq0Var.invalidate();
                break;
            case 24:
                ((uq0) obj).invalidateSelf();
                break;
            case 25:
                ds0 ds0Var = (ds0) obj;
                qla qlaVar = ds0Var.a0;
                kbb kbbVar = ds0Var.a;
                qlaVar.a(kbbVar == null ? "" : kbbVar.E);
                break;
            case 26:
                ((ps0) obj).f();
                break;
            case 27:
            case 28:
                ((qs0) obj).c();
                break;
            default:
                ((rs0) obj).a();
                break;
        }
    }
}
