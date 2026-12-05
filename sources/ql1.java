// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                view.post((ze7) obj);
                break;
            case 2:
                ((bw1) obj).Sc();
                break;
            case 3:
                uy uyVar = ((w22) obj).b;
                if (uyVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        uyVar.requestLayout();
                        break;
                    }
                }
                break;
            case 4:
                t05 t05Var = (t05) obj;
                if (i4 - i2 != i8 - i6) {
                    pl.e3(new i05(t05Var, (byte) 2));
                    break;
                }
                break;
            case 5:
                ny5 ny5Var = (ny5) obj;
                if (ny5Var.G()) {
                    ny5Var.R();
                    break;
                }
                break;
            case 6:
                ((x16) obj).d();
                break;
            case 7:
                ((bc8) obj).run();
                break;
            case 8:
                ((fu9) obj).c0();
                break;
            case 9:
                ((nia) obj).p0();
                break;
            case 10:
                cbb cbbVar = (cbb) obj;
                v79 v79Var = cbbVar.h;
                if (v79Var != null && v79Var.getLayout() != null) {
                    cbbVar.G = v79Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 11:
                t0d t0dVar = (t0d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = t0dVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((s0d) it.next()).K = false;
                    }
                    t0dVar.h0();
                    break;
                }
                break;
            default:
                w0d w0dVar = (w0d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = w0dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        b3d b3dVar = (b3d) obj2;
                        if (b3dVar.hasFocus()) {
                            b3dVar.requestRectangleOnScreen(new Rect(0, 0, b3dVar.getWidth(), b3dVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
