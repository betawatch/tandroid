// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hn9 b;

    public /* synthetic */ o82(hn9 hn9Var, byte b) {
        this.a = b;
        this.b = hn9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (dr9.j(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                hn9Var.E2();
                break;
            case 1:
                hn9Var.v3();
                break;
            case 2:
                if (hn9Var.F3 != null && !hn9Var.v3.w()) {
                    if (hn9Var.c5(hn9Var.F3, hn9Var.D3, hn9Var.E3)) {
                        hn9Var.I3 = true;
                        break;
                    } else {
                        int left = (int) ((hn9Var.D3 - hn9Var.F3.getLeft()) - hn9Var.getLeft());
                        int top = (int) ((hn9Var.E3 - hn9Var.F3.getTop()) - hn9Var.getTop());
                        View view = hn9Var.F3;
                        if (view instanceof zj9) {
                            zj9 zj9Var = (zj9) view;
                            zj9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!zj9.g(zj9Var.x, f, f2) && !zj9.g(zj9Var.y, f, f2)) {
                                ArrayList arrayList = zj9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (zj9.g((wj9) obj, f, f2)) {
                                    }
                                }
                            }
                            hn9Var.I3 = true;
                            break;
                        }
                        View view2 = hn9Var.F3;
                        if (view2 instanceof qq9) {
                            qq9 qq9Var = (qq9) view2;
                            if (hn9Var.l3(qq9Var, left, top)) {
                                try {
                                    qq9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                hn9Var.I3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = qq9Var.o(left, top);
                                if (o != null) {
                                    ix5 ix5Var = hn9Var.r4;
                                    if (ix5Var != null) {
                                        hn9Var.r4 = null;
                                        ix5Var.v();
                                    }
                                    hn9Var.h2(qq9Var);
                                    hn9Var.G0();
                                    hn9Var.requestDisallowInterceptTouchEvent(true);
                                    hn9Var.J3 = true;
                                    hn9Var.L3 = o;
                                    hn9Var.M3 = o;
                                    qq9Var.y(o, o);
                                    try {
                                        qq9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    hn9Var.I3 = true;
                                    break;
                                } else {
                                    hn9Var.S4(hn9Var.F3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof dr9) {
                            dr9 dr9Var = (dr9) view2;
                            wk9 wk9Var = dr9Var.h;
                            wk9 wk9Var2 = dr9Var.f;
                            LinearLayout linearLayout = dr9Var.b;
                            if (!dr9.j(wk9Var2, wk9Var2.getLeft() + linearLayout.getLeft(), wk9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (wk9Var.getVisibility() == 0) {
                                    break;
                                }
                                hn9Var.S4(hn9Var.F3);
                                break;
                            }
                            hn9Var.I3 = true;
                            break;
                        } else {
                            if (view2 instanceof kk9) {
                                wk9 wk9Var3 = ((kk9) view2).d;
                                if (wk9Var3.length() == 0 && left >= wk9Var3.getLeft()) {
                                    if (left <= wk9Var3.getWidth() + wk9Var3.getLeft() && top >= wk9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            hn9Var.S4(hn9Var.F3);
                        }
                    }
                }
                break;
            case 3:
                vm9 vm9Var = hn9Var.v3;
                if (vm9Var != null && vm9Var.w()) {
                    for (int i2 = 0; i2 < hn9Var.getChildCount(); i2++) {
                        View childAt = hn9Var.getChildAt(i2);
                        if ((childAt instanceof dr9) || (childAt instanceof qq9) || (childAt instanceof dk9) || (childAt instanceof kk9)) {
                            childAt.invalidate();
                        }
                    }
                    vm9Var.v();
                    break;
                }
                break;
            case 4:
                hn9Var.q3(true);
                break;
            default:
                hn9Var.c3();
                break;
        }
    }
}
