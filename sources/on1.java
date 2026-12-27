// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ on1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                pn1 pn1Var = (pn1) obj;
                pn1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                pn1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((jn7) obj);
                break;
            case 2:
                ((qx1) obj).jd();
                break;
            case 3:
                j00 j00Var = ((s42) obj).b;
                if (j00Var != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        j00Var.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                a85 a85Var = (a85) obj;
                if (i4 - i2 != i8 - i6) {
                    an.h3(new p75(a85Var, (byte) 2));
                    break;
                }
                break;
            case 5:
                aa3 aa3Var = (aa3) obj;
                if (i4 - i2 != i8 - i6) {
                    aa3Var.post(new kb5(aa3Var, (byte) 24));
                    break;
                }
                break;
            case 6:
                w66 w66Var = (w66) obj;
                if (w66Var.G()) {
                    w66Var.R();
                    break;
                }
                break;
            case 7:
                ((ia6) obj).d();
                break;
            case 8:
                ((dg9) obj).run();
                break;
            case 9:
                ((x3a) obj).f0();
                break;
            case 10:
                ((jta) obj).x0();
                break;
            case 11:
                t0b t0bVar = (t0b) obj;
                if (i4 - i2 != i8 - i6 && t0bVar.D1 != 0) {
                    view.post(new ywa(t0bVar, b2));
                    break;
                }
                break;
            case 12:
                fmb fmbVar = (fmb) obj;
                rh9 rh9Var = fmbVar.h;
                if (rh9Var != null && rh9Var.getLayout() != null) {
                    fmbVar.J = rh9Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                ffe ffeVar = (ffe) obj;
                if (i4 - i2 != i8 - i6) {
                    an.h3(new yee(ffeVar, b2));
                    break;
                }
                break;
            case 14:
                gye gyeVar = (gye) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = gyeVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((fye) it.next()).K = false;
                    }
                    gyeVar.h0();
                    break;
                }
                break;
            default:
                kye kyeVar = (kye) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = kyeVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        p0f p0fVar = (p0f) obj2;
                        if (p0fVar.hasFocus()) {
                            p0fVar.requestRectangleOnScreen(new Rect(0, 0, p0fVar.getWidth(), p0fVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
