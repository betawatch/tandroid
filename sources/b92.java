// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;

    public /* synthetic */ b92(xn9 xn9Var, byte b) {
        this.a = b;
        this.b = xn9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (tr9.j(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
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
                        if (view instanceof pk9) {
                            pk9 pk9Var = (pk9) view;
                            pk9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!pk9.g(pk9Var.x, f, f2) && !pk9.g(pk9Var.y, f, f2)) {
                                ArrayList arrayList = pk9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (pk9.g((mk9) obj, f, f2)) {
                                    }
                                }
                            }
                            xn9Var.I3 = true;
                            break;
                        }
                        View view2 = xn9Var.F3;
                        if (view2 instanceof gr9) {
                            gr9 gr9Var = (gr9) view2;
                            if (xn9Var.m3(gr9Var, left, top)) {
                                try {
                                    gr9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                xn9Var.I3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = gr9Var.o(left, top);
                                if (o != null) {
                                    by5 by5Var = xn9Var.r4;
                                    if (by5Var != null) {
                                        xn9Var.r4 = null;
                                        by5Var.v();
                                    }
                                    xn9Var.i2(gr9Var);
                                    xn9Var.G0();
                                    xn9Var.requestDisallowInterceptTouchEvent(true);
                                    xn9Var.J3 = true;
                                    xn9Var.L3 = o;
                                    xn9Var.M3 = o;
                                    gr9Var.y(o, o);
                                    try {
                                        gr9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    xn9Var.I3 = true;
                                    break;
                                } else {
                                    xn9Var.T4(xn9Var.F3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof tr9) {
                            tr9 tr9Var = (tr9) view2;
                            ml9 ml9Var = tr9Var.h;
                            ml9 ml9Var2 = tr9Var.f;
                            LinearLayout linearLayout = tr9Var.b;
                            if (!tr9.j(ml9Var2, ml9Var2.getLeft() + linearLayout.getLeft(), ml9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (ml9Var.getVisibility() == 0) {
                                    break;
                                }
                                xn9Var.T4(xn9Var.F3);
                                break;
                            }
                            xn9Var.I3 = true;
                            break;
                        } else {
                            if (view2 instanceof al9) {
                                ml9 ml9Var3 = ((al9) view2).d;
                                if (ml9Var3.length() == 0 && left >= ml9Var3.getLeft()) {
                                    if (left <= ml9Var3.getWidth() + ml9Var3.getLeft() && top >= ml9Var3.getTop()) {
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
                        if ((childAt instanceof tr9) || (childAt instanceof gr9) || (childAt instanceof tk9) || (childAt instanceof al9)) {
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
