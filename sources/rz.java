// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rz(Object obj, byte b) {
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
                ((yz) obj).onBackPressed();
                break;
            case 1:
                wj4 wj4Var = (wj4) obj;
                ((Context) wj4Var.b).unregisterReceiver((b00) wj4Var.c);
                break;
            case 2:
                b00 b00Var = (b00) obj;
                if (b00Var.c.a) {
                    b00Var.a.a.v1(3, false);
                    break;
                }
                break;
            case 3:
                ((g00) obj).o();
                break;
            case 4:
                ((r20) obj).n.n1.setVisibility(8);
                break;
            case 5:
                ib6 ib6Var = (ib6) obj;
                ib6Var.getClass();
                if (Thread.currentThread() == ib6Var.a) {
                    ib6Var.e(-1, new i00(b2));
                    break;
                }
                break;
            case 6:
                ((j70) ((k70) obj).d).G();
                break;
            case 7:
                nc0 nc0Var = (nc0) obj;
                if (!nc0Var.x) {
                    nc0Var.x = true;
                    gz9.d(new c(nc0Var, (byte) 13));
                    break;
                }
                break;
            case 8:
                nd0 nd0Var = (nd0) obj;
                nd0Var.b.g3.O(true);
                nd0Var.Z(true);
                break;
            case 9:
                se0 se0Var = (se0) obj;
                new d4b(se0Var.getContext(), se0Var.b).show();
                break;
            case 10:
                try {
                    ((Bitmap) obj).recycle();
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 11:
                hl0 hl0Var = (hl0) obj;
                hl0Var.o = true;
                hl0Var.d.invalidate();
                break;
            case 12:
                gl0 gl0Var = (gl0) obj;
                if (!gl0Var.a) {
                    hl0 hl0Var2 = gl0Var.d;
                    Bitmap[] bitmapArr = hl0Var2.g;
                    Canvas[] canvasArr = hl0Var2.h;
                    hl0Var2.g = hl0Var2.f;
                    hl0Var2.h = hl0Var2.i;
                    hl0Var2.f = bitmapArr;
                    hl0Var2.i = canvasArr;
                    hl0Var2.k = false;
                    m81 m81Var = hl0Var2.d;
                    if (m81Var != null) {
                        m81Var.invalidate();
                        break;
                    }
                }
                break;
            case 13:
                em0 em0Var = ((jm0) obj).t;
                if (em0Var != null) {
                    em0Var.d();
                    break;
                }
                break;
            case 14:
                em0 em0Var2 = (em0) obj;
                em0Var2.o = (Bitmap) em0Var2.n.c;
                em0Var2.d();
                break;
            case 15:
                om0 om0Var = (om0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < om0Var.a.getChildCount()) {
                        View childAt = om0Var.a.getChildAt(i3);
                        om0Var.a.getClass();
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
                om0Var.a.g3.O(true);
                va vaVar = om0Var.a;
                if (i2 < 0) {
                    vaVar.f3.g1(0, 0);
                    break;
                } else {
                    vaVar.f3.g1(i2, i);
                    break;
                }
            case 16:
                cb cbVar = ((om0) ((nm0) obj).c).f;
                if (cbVar != null) {
                    cbVar.d();
                    break;
                }
                break;
            case 17:
                ((eo0) obj).a(null);
                break;
            case 18:
                ((ho0) obj).a(null);
                break;
            case 19:
                ((z55) obj).a(Collections.EMPTY_LIST);
                break;
            case 20:
                ((tp0) obj).invalidateSelf();
                break;
            case 21:
                ((up0) obj).invalidateSelf();
                break;
            case 22:
                ((wp0) obj).d();
                break;
            case 23:
                jq0 jq0Var = (jq0) obj;
                gl.r(jq0Var.b0);
                jq0Var.N = false;
                jq0Var.invalidate();
                break;
            case 24:
                ((iq0) obj).invalidateSelf();
                break;
            case 25:
                rr0 rr0Var = (rr0) obj;
                bla blaVar = rr0Var.a0;
                rab rabVar = rr0Var.a;
                blaVar.a(rabVar == null ? "" : rabVar.E);
                break;
            case 26:
                ((ds0) obj).f();
                break;
            case 27:
            case 28:
                ((es0) obj).c();
                break;
            default:
                ((fs0) obj).a();
                break;
        }
    }
}
