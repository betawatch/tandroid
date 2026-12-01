// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in9 b;

    public /* synthetic */ o82(in9 in9Var, byte b) {
        this.a = b;
        this.b = in9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (er9.j(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                in9Var.E2();
                break;
            case 1:
                in9Var.v3();
                break;
            case 2:
                if (in9Var.F3 != null && !in9Var.v3.w()) {
                    if (in9Var.c5(in9Var.F3, in9Var.D3, in9Var.E3)) {
                        in9Var.I3 = true;
                        break;
                    } else {
                        int left = (int) ((in9Var.D3 - in9Var.F3.getLeft()) - in9Var.getLeft());
                        int top = (int) ((in9Var.E3 - in9Var.F3.getTop()) - in9Var.getTop());
                        View view = in9Var.F3;
                        if (view instanceof ak9) {
                            ak9 ak9Var = (ak9) view;
                            ak9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!ak9.g(ak9Var.x, f, f2) && !ak9.g(ak9Var.y, f, f2)) {
                                ArrayList arrayList = ak9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (ak9.g((xj9) obj, f, f2)) {
                                    }
                                }
                            }
                            in9Var.I3 = true;
                            break;
                        }
                        View view2 = in9Var.F3;
                        if (view2 instanceof rq9) {
                            rq9 rq9Var = (rq9) view2;
                            if (in9Var.l3(rq9Var, left, top)) {
                                try {
                                    rq9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                in9Var.I3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = rq9Var.o(left, top);
                                if (o != null) {
                                    hx5 hx5Var = in9Var.r4;
                                    if (hx5Var != null) {
                                        in9Var.r4 = null;
                                        hx5Var.v();
                                    }
                                    in9Var.h2(rq9Var);
                                    in9Var.G0();
                                    in9Var.requestDisallowInterceptTouchEvent(true);
                                    in9Var.J3 = true;
                                    in9Var.L3 = o;
                                    in9Var.M3 = o;
                                    rq9Var.y(o, o);
                                    try {
                                        rq9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    in9Var.I3 = true;
                                    break;
                                } else {
                                    in9Var.S4(in9Var.F3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof er9) {
                            er9 er9Var = (er9) view2;
                            xk9 xk9Var = er9Var.h;
                            xk9 xk9Var2 = er9Var.f;
                            LinearLayout linearLayout = er9Var.b;
                            if (!er9.j(xk9Var2, xk9Var2.getLeft() + linearLayout.getLeft(), xk9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (xk9Var.getVisibility() == 0) {
                                    break;
                                }
                                in9Var.S4(in9Var.F3);
                                break;
                            }
                            in9Var.I3 = true;
                            break;
                        } else {
                            if (view2 instanceof lk9) {
                                xk9 xk9Var3 = ((lk9) view2).d;
                                if (xk9Var3.length() == 0 && left >= xk9Var3.getLeft()) {
                                    if (left <= xk9Var3.getWidth() + xk9Var3.getLeft() && top >= xk9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            in9Var.S4(in9Var.F3);
                        }
                    }
                }
                break;
            case 3:
                wm9 wm9Var = in9Var.v3;
                if (wm9Var != null && wm9Var.w()) {
                    for (int i2 = 0; i2 < in9Var.getChildCount(); i2++) {
                        View childAt = in9Var.getChildAt(i2);
                        if ((childAt instanceof er9) || (childAt instanceof rq9) || (childAt instanceof ek9) || (childAt instanceof lk9)) {
                            childAt.invalidate();
                        }
                    }
                    wm9Var.v();
                    break;
                }
                break;
            case 4:
                in9Var.q3(true);
                break;
            default:
                in9Var.c3();
                break;
        }
    }
}
