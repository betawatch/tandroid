// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;

    public /* synthetic */ c92(xn9 xn9Var, byte b) {
        this.a = b;
        this.b = xn9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (ur9.j(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.F2();
                break;
            case 1:
                xn9Var.w3();
                break;
            case 2:
                if (xn9Var.F3 != null && !xn9Var.v3.w()) {
                    if (xn9Var.d5(xn9Var.F3, xn9Var.D3, xn9Var.E3)) {
                        xn9Var.I3 = true;
                        break;
                    } else {
                        int left = (int) ((xn9Var.D3 - xn9Var.F3.getLeft()) - xn9Var.getLeft());
                        int top = (int) ((xn9Var.E3 - xn9Var.F3.getTop()) - xn9Var.getTop());
                        View view = xn9Var.F3;
                        if (view instanceof qk9) {
                            qk9 qk9Var = (qk9) view;
                            qk9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!qk9.g(qk9Var.x, f, f2) && !qk9.g(qk9Var.y, f, f2)) {
                                ArrayList arrayList = qk9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (qk9.g((nk9) obj, f, f2)) {
                                    }
                                }
                            }
                            xn9Var.I3 = true;
                            break;
                        }
                        View view2 = xn9Var.F3;
                        if (view2 instanceof hr9) {
                            hr9 hr9Var = (hr9) view2;
                            if (xn9Var.m3(hr9Var, left, top)) {
                                try {
                                    hr9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                xn9Var.I3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = hr9Var.o(left, top);
                                if (o != null) {
                                    dy5 dy5Var = xn9Var.r4;
                                    if (dy5Var != null) {
                                        xn9Var.r4 = null;
                                        dy5Var.v();
                                    }
                                    xn9Var.i2(hr9Var);
                                    xn9Var.G0();
                                    xn9Var.requestDisallowInterceptTouchEvent(true);
                                    xn9Var.J3 = true;
                                    xn9Var.L3 = o;
                                    xn9Var.M3 = o;
                                    hr9Var.y(o, o);
                                    try {
                                        hr9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    xn9Var.I3 = true;
                                    break;
                                } else {
                                    xn9Var.T4(xn9Var.F3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof ur9) {
                            ur9 ur9Var = (ur9) view2;
                            nl9 nl9Var = ur9Var.h;
                            nl9 nl9Var2 = ur9Var.f;
                            LinearLayout linearLayout = ur9Var.b;
                            if (!ur9.j(nl9Var2, nl9Var2.getLeft() + linearLayout.getLeft(), nl9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (nl9Var.getVisibility() == 0) {
                                    break;
                                }
                                xn9Var.T4(xn9Var.F3);
                                break;
                            }
                            xn9Var.I3 = true;
                            break;
                        } else {
                            if (view2 instanceof bl9) {
                                nl9 nl9Var3 = ((bl9) view2).d;
                                if (nl9Var3.length() == 0 && left >= nl9Var3.getLeft()) {
                                    if (left <= nl9Var3.getWidth() + nl9Var3.getLeft() && top >= nl9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            xn9Var.T4(xn9Var.F3);
                        }
                    }
                }
                break;
            case 3:
                ln9 ln9Var = xn9Var.v3;
                if (ln9Var != null && ln9Var.w()) {
                    for (int i2 = 0; i2 < xn9Var.getChildCount(); i2++) {
                        View childAt = xn9Var.getChildAt(i2);
                        if ((childAt instanceof ur9) || (childAt instanceof hr9) || (childAt instanceof uk9) || (childAt instanceof bl9)) {
                            childAt.invalidate();
                        }
                    }
                    ln9Var.v();
                    break;
                }
                break;
            case 4:
                xn9Var.r3(true);
                break;
            default:
                xn9Var.d3();
                break;
        }
    }
}
