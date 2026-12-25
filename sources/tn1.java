// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tn1(Object obj, byte b) {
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
                un1 un1Var = (un1) obj;
                un1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                un1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((rn7) obj);
                break;
            case 2:
                ((wx1) obj).fd();
                break;
            case 3:
                l00 l00Var = ((y42) obj).b;
                if (l00Var != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        l00Var.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                e85 e85Var = (e85) obj;
                if (i4 - i2 != i8 - i6) {
                    cn.g3(new t75(e85Var, (byte) 2));
                    break;
                }
                break;
            case 5:
                ia3 ia3Var = (ia3) obj;
                if (i4 - i2 != i8 - i6) {
                    ia3Var.post(new w85(ia3Var, (byte) 26));
                    break;
                }
                break;
            case 6:
                d76 d76Var = (d76) obj;
                if (d76Var.G()) {
                    d76Var.R();
                    break;
                }
                break;
            case 7:
                ((pa6) obj).d();
                break;
            case 8:
                ((ig9) obj).run();
                break;
            case 9:
                ((c4a) obj).f0();
                break;
            case 10:
                ((rta) obj).x0();
                break;
            case 11:
                a1b a1bVar = (a1b) obj;
                if (i4 - i2 != i8 - i6 && a1bVar.D1 != 0) {
                    view.post(new gxa(a1bVar, b2));
                    break;
                }
                break;
            case 12:
                mmb mmbVar = (mmb) obj;
                wh9 wh9Var = mmbVar.h;
                if (wh9Var != null && wh9Var.getLayout() != null) {
                    mmbVar.J = wh9Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                ewc ewcVar = (ewc) obj;
                if (i4 - i2 != i8 - i6) {
                    cn.g3(new wvc(ewcVar, b2));
                    break;
                }
                break;
            case 14:
                dfd dfdVar = (dfd) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = dfdVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((cfd) it.next()).K = false;
                    }
                    dfdVar.h0();
                    break;
                }
                break;
            default:
                hfd hfdVar = (hfd) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = hfdVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        nhd nhdVar = (nhd) obj2;
                        if (nhdVar.hasFocus()) {
                            nhdVar.requestRectangleOnScreen(new Rect(0, 0, nhdVar.getWidth(), nhdVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
