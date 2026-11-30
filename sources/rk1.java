// default package

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rk1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sk1 sk1Var = (sk1) obj;
                sk1Var.c.setPivotX(r3.getMeasuredWidth() * 0.7f);
                sk1Var.b.setPivotX(r2.getMeasuredWidth() * 0.7f);
                break;
            case 1:
                view.post((vc7) obj);
                break;
            case 2:
                ty4 ty4Var = (ty4) obj;
                if (i4 - i2 != i8 - i6) {
                    hl.d3(new iy4(ty4Var, (byte) 2));
                    break;
                }
                break;
            case 3:
                jw5 jw5Var = (jw5) obj;
                if (jw5Var.G()) {
                    jw5Var.R();
                    break;
                }
                break;
            case 4:
                ((vz5) obj).d();
                break;
            case 5:
                ((h98) obj).run();
                break;
            case 6:
                ((gr9) obj).a0();
                break;
            case 7:
                ((mfa) obj).o0();
                break;
            case 8:
                q7b q7bVar = (q7b) obj;
                q49 q49Var = q7bVar.h;
                if (q49Var != null && q49Var.getLayout() != null) {
                    q7bVar.G = q49Var.getLayout().getLineWidth(0);
                    break;
                }
                break;
            case 9:
                dxc dxcVar = (dxc) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    Iterator it = dxcVar.f.values().iterator();
                    while (it.hasNext()) {
                        ((cxc) it.next()).K = false;
                    }
                    dxcVar.h0();
                    break;
                }
                break;
            default:
                hxc hxcVar = (hxc) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = hxcVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        mzc mzcVar = (mzc) obj2;
                        if (mzcVar.hasFocus()) {
                            mzcVar.requestRectangleOnScreen(new Rect(0, 0, mzcVar.getWidth(), mzcVar.getHeight()), true);
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
