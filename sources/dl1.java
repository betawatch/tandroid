// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dl1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                el1 el1Var = (el1) obj;
                el1Var.c.setPivotX(r3.getMeasuredWidth() * 0.7f);
                el1Var.b.setPivotX(r2.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((wd7) obj);
                break;
            case 2:
                gy gyVar = ((j22) obj).b;
                if (gyVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        gyVar.requestLayout();
                        break;
                    }
                }
                break;
            case 3:
                pz4 pz4Var = (pz4) obj;
                if (i4 - i2 != i8 - i6) {
                    gl.d3(new ez4(pz4Var, (byte) 2));
                    break;
                }
                break;
            case 4:
                hx5 hx5Var = (hx5) obj;
                if (hx5Var.G()) {
                    hx5Var.R();
                    break;
                }
                break;
            case 5:
                ((s06) obj).d();
                break;
            case 6:
                ((la8) obj).run();
                break;
            case 7:
                ((ks9) obj).a0();
                break;
            case 8:
                ((rga) obj).p0();
                break;
            case 9:
                w8b w8bVar = (w8b) obj;
                u59 u59Var = w8bVar.h;
                if (u59Var != null && u59Var.getLayout() != null) {
                    w8bVar.G = u59Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 10:
                iyc iycVar = (iyc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = iycVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((hyc) it.next()).K = false;
                    }
                    iycVar.h0();
                    break;
                }
                break;
            default:
                myc mycVar = (myc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = mycVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        q0d q0dVar = (q0d) obj2;
                        if (q0dVar.hasFocus()) {
                            q0dVar.requestRectangleOnScreen(new Rect(0, 0, q0dVar.getWidth(), q0dVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
