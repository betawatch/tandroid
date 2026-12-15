// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                view.post((yg7) obj);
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
                w25 w25Var = (w25) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.f3(new l25(w25Var, b2));
                    break;
                }
                break;
            case 5:
                d83 d83Var = (d83) obj;
                if (i4 - i2 != i8 - i6) {
                    d83Var.post(new ra5(d83Var, (byte) 18));
                    break;
                }
                break;
            case 6:
                v06 v06Var = (v06) obj;
                if (v06Var.G()) {
                    v06Var.R();
                    break;
                }
                break;
            case 7:
                ((g46) obj).d();
                break;
            case 8:
                ((xa8) obj).run();
                break;
            case 9:
                ((pw9) obj).c0();
                break;
            case 10:
                ((cla) obj).q0();
                break;
            case 11:
                tsa tsaVar = (tsa) obj;
                if (i4 - i2 != i8 - i6 && tsaVar.S1 != 0) {
                    view.post(new roa(tsaVar, b2));
                    break;
                }
                break;
            case 12:
                vdb vdbVar = (vdb) obj;
                ha9 ha9Var = vdbVar.h;
                if (ha9Var != null && ha9Var.getLayout() != null) {
                    vdbVar.G = ha9Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                r3d r3dVar = (r3d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = r3dVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((q3d) it.next()).K = false;
                    }
                    r3dVar.h0();
                    break;
                }
                break;
            default:
                v3d v3dVar = (v3d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = v3dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        a6d a6dVar = (a6d) obj2;
                        if (a6dVar.hasFocus()) {
                            a6dVar.requestRectangleOnScreen(new Rect(0, 0, a6dVar.getWidth(), a6dVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
