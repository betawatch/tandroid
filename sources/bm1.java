// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                view.post((ig7) obj);
                break;
            case 2:
                ((kw1) obj).Tc();
                break;
            case 3:
                fz fzVar = ((f32) obj).b;
                if (fzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        fzVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                d25 d25Var = (d25) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.f3(new s15(d25Var, b2));
                    break;
                }
                break;
            case 5:
                wz5 wz5Var = (wz5) obj;
                if (wz5Var.G()) {
                    wz5Var.R();
                    break;
                }
                break;
            case 6:
                ((h36) obj).d();
                break;
            case 7:
                ((jl9) obj).h0(i, i3, i5, i7);
                break;
            case 8:
                ((wd8) obj).run();
                break;
            case 9:
                ((mv9) obj).c0();
                break;
            case 10:
                ((tja) obj).p0();
                break;
            case 11:
                kra kraVar = (kra) obj;
                if (i4 - i2 != i8 - i6 && kraVar.S1 != 0) {
                    view.post(new jna(kraVar, b2));
                    break;
                }
                break;
            case 12:
                gcb gcbVar = (gcb) obj;
                j99 j99Var = gcbVar.h;
                if (j99Var != null && j99Var.getLayout() != null) {
                    gcbVar.G = j99Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                t1d t1dVar = (t1d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = t1dVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((s1d) it.next()).K = false;
                    }
                    t1dVar.h0();
                    break;
                }
                break;
            default:
                w1d w1dVar = (w1d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = w1dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        d4d d4dVar = (d4d) obj2;
                        if (d4dVar.hasFocus()) {
                            d4dVar.requestRectangleOnScreen(new Rect(0, 0, d4dVar.getWidth(), d4dVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
