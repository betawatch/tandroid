// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ em1(Object obj, byte b) {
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
                fm1 fm1Var = (fm1) obj;
                fm1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                fm1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((sg7) obj);
                break;
            case 2:
                ((yv1) obj).jd();
                break;
            case 3:
                uz uzVar = ((v22) obj).b;
                if (uzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        uzVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                z35 z35Var = (z35) obj;
                if (i4 - i2 != i8 - i6) {
                    nm.h3(new p35(z35Var, (byte) 3));
                    break;
                }
                break;
            case 5:
                f73 f73Var = (f73) obj;
                if (i4 - i2 != i8 - i6) {
                    f73Var.post(new r45(f73Var, (byte) 26));
                    break;
                }
                break;
            case 6:
                g16 g16Var = (g16) obj;
                if (g16Var.G()) {
                    g16Var.R();
                    break;
                }
                break;
            case 7:
                ((n46) obj).d();
                break;
            case 8:
                ((d89) obj).run();
                break;
            case 9:
                ((ov9) obj).f0();
                break;
            case 10:
                ((zja) obj).x0();
                break;
            case 11:
                uqa uqaVar = (uqa) obj;
                if (i4 - i2 != i8 - i6 && uqaVar.D1 != 0) {
                    view.post(new ona(uqaVar, b2));
                    break;
                }
                break;
            case 12:
                wbb wbbVar = (wbb) obj;
                l77 l77Var = wbbVar.h;
                if (l77Var != null && l77Var.getLayout() != null) {
                    wbbVar.J = l77Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                e7f e7fVar = (e7f) obj;
                if (i4 - i2 != i8 - i6) {
                    nm.h3(new y6f(e7fVar, b2));
                    break;
                }
                break;
            case 14:
                hqf hqfVar = (hqf) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = hqfVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((gqf) it.next()).K = false;
                    }
                    hqfVar.h0();
                    break;
                }
                break;
            default:
                lqf lqfVar = (lqf) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = lqfVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        psf psfVar = (psf) obj2;
                        if (psfVar.hasFocus()) {
                            psfVar.requestRectangleOnScreen(new Rect(0, 0, psfVar.getWidth(), psfVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
