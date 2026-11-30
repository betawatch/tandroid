// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk9 b;

    public /* synthetic */ s72(xk9 xk9Var, byte b) {
        this.a = b;
        this.b = xk9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (so9.j(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                xk9Var.B2();
                break;
            case 1:
                xk9Var.s3();
                break;
            case 2:
                if (xk9Var.F3 != null && !xk9Var.v3.w()) {
                    if (xk9Var.Z4(xk9Var.F3, xk9Var.D3, xk9Var.E3)) {
                        xk9Var.I3 = true;
                        break;
                    } else {
                        int left = (int) ((xk9Var.D3 - xk9Var.F3.getLeft()) - xk9Var.getLeft());
                        int top = (int) ((xk9Var.E3 - xk9Var.F3.getTop()) - xk9Var.getTop());
                        View view = xk9Var.F3;
                        if (view instanceof ph9) {
                            ph9 ph9Var = (ph9) view;
                            ph9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!ph9.g(ph9Var.x, f, f2) && !ph9.g(ph9Var.y, f, f2)) {
                                ArrayList arrayList = ph9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (ph9.g((mh9) obj, f, f2)) {
                                    }
                                }
                            }
                            xk9Var.I3 = true;
                            break;
                        }
                        View view2 = xk9Var.F3;
                        if (view2 instanceof fo9) {
                            fo9 fo9Var = (fo9) view2;
                            if (xk9Var.i3(fo9Var, left, top)) {
                                try {
                                    fo9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                xk9Var.I3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = fo9Var.o(left, top);
                                if (o != null) {
                                    gv5 gv5Var = xk9Var.r4;
                                    if (gv5Var != null) {
                                        xk9Var.r4 = null;
                                        gv5Var.v();
                                    }
                                    xk9Var.e2(fo9Var);
                                    xk9Var.F0();
                                    xk9Var.requestDisallowInterceptTouchEvent(true);
                                    xk9Var.J3 = true;
                                    xk9Var.L3 = o;
                                    xk9Var.M3 = o;
                                    fo9Var.y(o, o);
                                    try {
                                        fo9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    xk9Var.I3 = true;
                                    break;
                                } else {
                                    xk9Var.P4(xk9Var.F3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof so9) {
                            so9 so9Var = (so9) view2;
                            mi9 mi9Var = so9Var.h;
                            mi9 mi9Var2 = so9Var.f;
                            LinearLayout linearLayout = so9Var.b;
                            if (!so9.j(mi9Var2, mi9Var2.getLeft() + linearLayout.getLeft(), mi9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (mi9Var.getVisibility() == 0) {
                                    break;
                                }
                                xk9Var.P4(xk9Var.F3);
                                break;
                            }
                            xk9Var.I3 = true;
                            break;
                        } else {
                            if (view2 instanceof ai9) {
                                mi9 mi9Var3 = ((ai9) view2).d;
                                if (mi9Var3.length() == 0 && left >= mi9Var3.getLeft()) {
                                    if (left <= mi9Var3.getWidth() + mi9Var3.getLeft() && top >= mi9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            xk9Var.P4(xk9Var.F3);
                        }
                    }
                }
                break;
            case 3:
                lk9 lk9Var = xk9Var.v3;
                if (lk9Var != null && lk9Var.w()) {
                    for (int i2 = 0; i2 < xk9Var.getChildCount(); i2++) {
                        View childAt = xk9Var.getChildAt(i2);
                        if ((childAt instanceof so9) || (childAt instanceof fo9) || (childAt instanceof th9) || (childAt instanceof ai9)) {
                            childAt.invalidate();
                        }
                    }
                    lk9Var.v();
                    break;
                }
                break;
            case 4:
                xk9Var.n3(true);
                break;
            default:
                xk9Var.Z2();
                break;
        }
    }
}
