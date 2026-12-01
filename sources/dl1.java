// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                qz4 qz4Var = (qz4) obj;
                if (i4 - i2 != i8 - i6) {
                    gl.d3(new fz4(qz4Var, (byte) 2));
                    break;
                }
                break;
            case 4:
                ix5 ix5Var = (ix5) obj;
                if (ix5Var.G()) {
                    ix5Var.R();
                    break;
                }
                break;
            case 5:
                ((t06) obj).d();
                break;
            case 6:
                ((pa8) obj).run();
                break;
            case 7:
                ((is9) obj).a0();
                break;
            case 8:
                ((qga) obj).o0();
                break;
            case 9:
                v8b v8bVar = (v8b) obj;
                s59 s59Var = v8bVar.h;
                if (s59Var != null && s59Var.getLayout() != null) {
                    v8bVar.G = s59Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 10:
                hyc hycVar = (hyc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = hycVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((gyc) it.next()).K = false;
                    }
                    hycVar.h0();
                    break;
                }
                break;
            default:
                lyc lycVar = (lyc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = lycVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        p0d p0dVar = (p0d) obj2;
                        if (p0dVar.hasFocus()) {
                            p0dVar.requestRectangleOnScreen(new Rect(0, 0, p0dVar.getWidth(), p0dVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
