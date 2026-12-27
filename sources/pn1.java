// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pn1(Object obj, byte b) {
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
                qn1 qn1Var = (qn1) obj;
                qn1Var.c.setPivotX(r4.getMeasuredWidth() * 0.7f);
                qn1Var.b.setPivotX(r3.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((yn7) obj);
                break;
            case 2:
                ((rx1) obj).jd();
                break;
            case 3:
                j00 j00Var = ((t42) obj).b;
                if (j00Var != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        j00Var.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                b85 b85Var = (b85) obj;
                if (i4 - i2 != i8 - i6) {
                    an.h3(new q75(b85Var, (byte) 2));
                    break;
                }
                break;
            case 5:
                ba3 ba3Var = (ba3) obj;
                if (i4 - i2 != i8 - i6) {
                    ba3Var.post(new lb5(ba3Var, (byte) 24));
                    break;
                }
                break;
            case 6:
                y66 y66Var = (y66) obj;
                if (y66Var.G()) {
                    y66Var.R();
                    break;
                }
                break;
            case 7:
                ((ka6) obj).d();
                break;
            case 8:
                ((zc9) obj).run();
                break;
            case 9:
                ((w4a) obj).f0();
                break;
            case 10:
                ((jua) obj).x0();
                break;
            case 11:
                s1b s1bVar = (s1b) obj;
                if (i4 - i2 != i8 - i6 && s1bVar.D1 != 0) {
                    view.post(new yxa(s1bVar, b2));
                    break;
                }
                break;
            case 12:
                enb enbVar = (enb) obj;
                qi9 qi9Var = enbVar.h;
                if (qi9Var != null && qi9Var.getLayout() != null) {
                    enbVar.J = qi9Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 13:
                sge sgeVar = (sge) obj;
                if (i4 - i2 != i8 - i6) {
                    an.h3(new kge(sgeVar, b2));
                    break;
                }
                break;
            case 14:
                uze uzeVar = (uze) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = uzeVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((tze) it.next()).K = false;
                    }
                    uzeVar.h0();
                    break;
                }
                break;
            default:
                yze yzeVar = (yze) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = yzeVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        e2f e2fVar = (e2f) obj2;
                        if (e2fVar.hasFocus()) {
                            e2fVar.requestRectangleOnScreen(new Rect(0, 0, e2fVar.getWidth(), e2fVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
