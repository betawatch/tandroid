// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ql1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rl1 rl1Var = (rl1) obj;
                rl1Var.c.setPivotX(r3.getMeasuredWidth() * 0.7f);
                rl1Var.b.setPivotX(r2.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((pe7) obj);
                break;
            case 2:
                ty tyVar = ((w22) obj).b;
                if (tyVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        tyVar.requestLayout();
                        break;
                    }
                }
                break;
            case 3:
                k05 k05Var = (k05) obj;
                if (i4 - i2 != i8 - i6) {
                    ol.d3(new zz4(k05Var, (byte) 2));
                    break;
                }
                break;
            case 4:
                cy5 cy5Var = (cy5) obj;
                if (cy5Var.G()) {
                    cy5Var.R();
                    break;
                }
                break;
            case 5:
                ((n16) obj).d();
                break;
            case 6:
                ((bb8) obj).run();
                break;
            case 7:
                ((at9) obj).a0();
                break;
            case 8:
                ((gha) obj).p0();
                break;
            case 9:
                p9b p9bVar = (p9b) obj;
                m69 m69Var = p9bVar.h;
                if (m69Var != null && m69Var.getLayout() != null) {
                    p9bVar.G = m69Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 10:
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
