// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr9 b;

    public /* synthetic */ i92(gr9 gr9Var, byte b) {
        this.a = b;
        this.b = gr9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (cv9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                gr9Var.F2();
                break;
            case 1:
                gr9Var.w3();
                break;
            case 2:
                if (gr9Var.G3 != null && !gr9Var.w3.w()) {
                    if (gr9Var.d5(gr9Var.G3, gr9Var.E3, gr9Var.F3)) {
                        gr9Var.J3 = true;
                        break;
                    } else {
                        int left = (int) ((gr9Var.E3 - gr9Var.G3.getLeft()) - gr9Var.getLeft());
                        int top = (int) ((gr9Var.F3 - gr9Var.G3.getTop()) - gr9Var.getTop());
                        View view = gr9Var.G3;
                        if (view instanceof xn9) {
                            xn9 xn9Var = (xn9) view;
                            xn9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!xn9.g(xn9Var.x, f, f2) && !xn9.g(xn9Var.y, f, f2)) {
                                ArrayList arrayList = xn9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (xn9.g((un9) obj, f, f2)) {
                                    }
                                }
                            }
                            gr9Var.J3 = true;
                            break;
                        }
                        View view2 = gr9Var.G3;
                        if (view2 instanceof pu9) {
                            pu9 pu9Var = (pu9) view2;
                            if (gr9Var.m3(pu9Var, left, top)) {
                                try {
                                    pu9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                gr9Var.J3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = pu9Var.o(left, top);
                                if (o != null) {
                                    q06 q06Var = gr9Var.s4;
                                    if (q06Var != null) {
                                        gr9Var.s4 = null;
                                        q06Var.v();
                                    }
                                    gr9Var.i2(pu9Var);
                                    gr9Var.H0();
                                    gr9Var.requestDisallowInterceptTouchEvent(true);
                                    gr9Var.K3 = true;
                                    gr9Var.M3 = o;
                                    gr9Var.N3 = o;
                                    pu9Var.y(o, o);
                                    try {
                                        pu9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    gr9Var.J3 = true;
                                    break;
                                } else {
                                    gr9Var.T4(gr9Var.G3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof cv9) {
                            cv9 cv9Var = (cv9) view2;
                            vo9 vo9Var = cv9Var.h;
                            vo9 vo9Var2 = cv9Var.f;
                            LinearLayout linearLayout = cv9Var.b;
                            if (!cv9.k(vo9Var2, vo9Var2.getLeft() + linearLayout.getLeft(), vo9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (vo9Var.getVisibility() == 0) {
                                    break;
                                }
                                gr9Var.T4(gr9Var.G3);
                                break;
                            }
                            gr9Var.J3 = true;
                            break;
                        } else {
                            if (view2 instanceof io9) {
                                vo9 vo9Var3 = ((io9) view2).d;
                                if (vo9Var3.length() == 0 && left >= vo9Var3.getLeft()) {
                                    if (left <= vo9Var3.getWidth() + vo9Var3.getLeft() && top >= vo9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            gr9Var.T4(gr9Var.G3);
                        }
                    }
                }
                break;
            case 3:
                uq9 uq9Var = gr9Var.w3;
                if (uq9Var != null && uq9Var.w()) {
                    for (int i2 = 0; i2 < gr9Var.getChildCount(); i2++) {
                        View childAt = gr9Var.getChildAt(i2);
                        if ((childAt instanceof cv9) || (childAt instanceof pu9) || (childAt instanceof bo9) || (childAt instanceof io9)) {
                            childAt.invalidate();
                        }
                    }
                    uq9Var.v();
                    break;
                }
                break;
            case 4:
                gr9Var.r3(true);
                break;
            default:
                gr9Var.d3();
                break;
        }
    }
}
