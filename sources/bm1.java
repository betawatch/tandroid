// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bm1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                cm1 cm1Var = (cm1) obj;
                cm1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                cm1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((wg7) obj);
                break;
            case 2:
                ((gw1) obj).Rc();
                break;
            case 3:
                ez ezVar = ((b32) obj).b;
                if (ezVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        ezVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                u25 u25Var = (u25) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.f3(new j25(u25Var, b2));
                    break;
                }
                break;
            case 5:
                d83 d83Var = (d83) obj;
                if (i4 - i2 != i8 - i6) {
                    d83Var.post(new xb5(d83Var, (byte) 17));
                    break;
                }
                break;
            case 6:
                t06 t06Var = (t06) obj;
                if (t06Var.G()) {
                    t06Var.R();
                    break;
                }
                break;
            case 7:
                ((e46) obj).d();
                break;
            case 8:
                ((va8) obj).run();
                break;
            case 9:
                ((nw9) obj).c0();
                break;
            case 10:
                ((ala) obj).q0();
                break;
            case 11:
                rsa rsaVar = (rsa) obj;
                if (i4 - i2 != i8 - i6 && rsaVar.S1 != 0) {
                    view.post(new poa(rsaVar, b2));
                    break;
                }
                break;
            case 12:
                tdb tdbVar = (tdb) obj;
                fa9 fa9Var = tdbVar.h;
                if (fa9Var != null && fa9Var.getLayout() != null) {
                    tdbVar.G = fa9Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                p3d p3dVar = (p3d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = p3dVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((o3d) it.next()).K = false;
                    }
                    p3dVar.h0();
                    break;
                }
                break;
            default:
                t3d t3dVar = (t3d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = t3dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        y5d y5dVar = (y5d) obj2;
                        if (y5dVar.hasFocus()) {
                            y5dVar.requestRectangleOnScreen(new Rect(0, 0, y5dVar.getWidth(), y5dVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
