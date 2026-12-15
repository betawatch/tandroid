// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr9 b;

    public /* synthetic */ i92(kr9 kr9Var, byte b) {
        this.a = b;
        this.b = kr9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (gv9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                kr9Var.F2();
                break;
            case 1:
                kr9Var.w3();
                break;
            case 2:
                if (kr9Var.G3 != null && !kr9Var.w3.w()) {
                    if (kr9Var.d5(kr9Var.G3, kr9Var.E3, kr9Var.F3)) {
                        kr9Var.J3 = true;
                        break;
                    } else {
                        int left = (int) ((kr9Var.E3 - kr9Var.G3.getLeft()) - kr9Var.getLeft());
                        int top = (int) ((kr9Var.F3 - kr9Var.G3.getTop()) - kr9Var.getTop());
                        View view = kr9Var.G3;
                        if (view instanceof bo9) {
                            bo9 bo9Var = (bo9) view;
                            bo9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!bo9.g(bo9Var.x, f, f2) && !bo9.g(bo9Var.y, f, f2)) {
                                ArrayList arrayList = bo9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (bo9.g((yn9) obj, f, f2)) {
                                    }
                                }
                            }
                            kr9Var.J3 = true;
                            break;
                        }
                        View view2 = kr9Var.G3;
                        if (view2 instanceof tu9) {
                            tu9 tu9Var = (tu9) view2;
                            if (kr9Var.m3(tu9Var, left, top)) {
                                try {
                                    tu9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                kr9Var.J3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = tu9Var.o(left, top);
                                if (o != null) {
                                    t06 t06Var = kr9Var.s4;
                                    if (t06Var != null) {
                                        kr9Var.s4 = null;
                                        t06Var.v();
                                    }
                                    kr9Var.i2(tu9Var);
                                    kr9Var.H0();
                                    kr9Var.requestDisallowInterceptTouchEvent(true);
                                    kr9Var.K3 = true;
                                    kr9Var.M3 = o;
                                    kr9Var.N3 = o;
                                    tu9Var.y(o, o);
                                    try {
                                        tu9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    kr9Var.J3 = true;
                                    break;
                                } else {
                                    kr9Var.T4(kr9Var.G3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof gv9) {
                            gv9 gv9Var = (gv9) view2;
                            zo9 zo9Var = gv9Var.h;
                            zo9 zo9Var2 = gv9Var.f;
                            LinearLayout linearLayout = gv9Var.b;
                            if (!gv9.k(zo9Var2, zo9Var2.getLeft() + linearLayout.getLeft(), zo9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (zo9Var.getVisibility() == 0) {
                                    break;
                                }
                                kr9Var.T4(kr9Var.G3);
                                break;
                            }
                            kr9Var.J3 = true;
                            break;
                        } else {
                            if (view2 instanceof mo9) {
                                zo9 zo9Var3 = ((mo9) view2).d;
                                if (zo9Var3.length() == 0 && left >= zo9Var3.getLeft()) {
                                    if (left <= zo9Var3.getWidth() + zo9Var3.getLeft() && top >= zo9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            kr9Var.T4(kr9Var.G3);
                        }
                    }
                }
                break;
            case 3:
                yq9 yq9Var = kr9Var.w3;
                if (yq9Var != null && yq9Var.w()) {
                    for (int i2 = 0; i2 < kr9Var.getChildCount(); i2++) {
                        View childAt = kr9Var.getChildAt(i2);
                        if ((childAt instanceof gv9) || (childAt instanceof tu9) || (childAt instanceof fo9) || (childAt instanceof mo9)) {
                            childAt.invalidate();
                        }
                    }
                    yq9Var.v();
                    break;
                }
                break;
            case 4:
                kr9Var.r3(true);
                break;
            default:
                kr9Var.d3();
                break;
        }
    }
}
