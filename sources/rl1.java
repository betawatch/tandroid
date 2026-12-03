// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rl1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sl1 sl1Var = (sl1) obj;
                sl1Var.c.setPivotX(r3.getMeasuredWidth() * 0.7f);
                sl1Var.b.setPivotX(r2.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((pe7) obj);
                break;
            case 2:
                ((cw1) obj).Rc();
                break;
            case 3:
                uy uyVar = ((x22) obj).b;
                if (uyVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        uyVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                l05 l05Var = (l05) obj;
                if (i4 - i2 != i8 - i6) {
                    pl.e3(new a05(l05Var, (byte) 2));
                    break;
                }
                break;
            case 5:
                dy5 dy5Var = (dy5) obj;
                if (dy5Var.G()) {
                    dy5Var.R();
                    break;
                }
                break;
            case 6:
                ((o16) obj).d();
                break;
            case 7:
                ((bb8) obj).run();
                break;
            case 8:
                ((at9) obj).a0();
                break;
            case 9:
                ((gha) obj).p0();
                break;
            case 10:
                p9b p9bVar = (p9b) obj;
                m69 m69Var = p9bVar.h;
                if (m69Var != null && m69Var.getLayout() != null) {
                    p9bVar.G = m69Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 11:
                ezc ezcVar = (ezc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = ezcVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((dzc) it.next()).K = false;
                    }
                    ezcVar.h0();
                    break;
                }
                break;
            default:
                hzc hzcVar = (hzc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = hzcVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        l1d l1dVar = (l1d) obj2;
                        if (l1dVar.hasFocus()) {
                            l1dVar.requestRectangleOnScreen(new Rect(0, 0, l1dVar.getWidth(), l1dVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
