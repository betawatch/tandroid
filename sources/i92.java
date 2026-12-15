// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr9 b;

    public /* synthetic */ i92(jr9 jr9Var, byte b) {
        this.a = b;
        this.b = jr9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (fv9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                jr9Var.F2();
                break;
            case 1:
                jr9Var.w3();
                break;
            case 2:
                if (jr9Var.G3 != null && !jr9Var.w3.w()) {
                    if (jr9Var.d5(jr9Var.G3, jr9Var.E3, jr9Var.F3)) {
                        jr9Var.J3 = true;
                        break;
                    } else {
                        int left = (int) ((jr9Var.E3 - jr9Var.G3.getLeft()) - jr9Var.getLeft());
                        int top = (int) ((jr9Var.F3 - jr9Var.G3.getTop()) - jr9Var.getTop());
                        View view = jr9Var.G3;
                        if (view instanceof ao9) {
                            ao9 ao9Var = (ao9) view;
                            ao9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!ao9.g(ao9Var.x, f, f2) && !ao9.g(ao9Var.y, f, f2)) {
                                ArrayList arrayList = ao9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (ao9.g((xn9) obj, f, f2)) {
                                    }
                                }
                            }
                            jr9Var.J3 = true;
                            break;
                        }
                        View view2 = jr9Var.G3;
                        if (view2 instanceof su9) {
                            su9 su9Var = (su9) view2;
                            if (jr9Var.m3(su9Var, left, top)) {
                                try {
                                    su9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                jr9Var.J3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = su9Var.o(left, top);
                                if (o != null) {
                                    s06 s06Var = jr9Var.s4;
                                    if (s06Var != null) {
                                        jr9Var.s4 = null;
                                        s06Var.v();
                                    }
                                    jr9Var.i2(su9Var);
                                    jr9Var.H0();
                                    jr9Var.requestDisallowInterceptTouchEvent(true);
                                    jr9Var.K3 = true;
                                    jr9Var.M3 = o;
                                    jr9Var.N3 = o;
                                    su9Var.y(o, o);
                                    try {
                                        su9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    jr9Var.J3 = true;
                                    break;
                                } else {
                                    jr9Var.T4(jr9Var.G3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof fv9) {
                            fv9 fv9Var = (fv9) view2;
                            yo9 yo9Var = fv9Var.h;
                            yo9 yo9Var2 = fv9Var.f;
                            LinearLayout linearLayout = fv9Var.b;
                            if (!fv9.k(yo9Var2, yo9Var2.getLeft() + linearLayout.getLeft(), yo9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (yo9Var.getVisibility() == 0) {
                                    break;
                                }
                                jr9Var.T4(jr9Var.G3);
                                break;
                            }
                            jr9Var.J3 = true;
                            break;
                        } else {
                            if (view2 instanceof lo9) {
                                yo9 yo9Var3 = ((lo9) view2).d;
                                if (yo9Var3.length() == 0 && left >= yo9Var3.getLeft()) {
                                    if (left <= yo9Var3.getWidth() + yo9Var3.getLeft() && top >= yo9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            jr9Var.T4(jr9Var.G3);
                        }
                    }
                }
                break;
            case 3:
                xq9 xq9Var = jr9Var.w3;
                if (xq9Var != null && xq9Var.w()) {
                    for (int i2 = 0; i2 < jr9Var.getChildCount(); i2++) {
                        View childAt = jr9Var.getChildAt(i2);
                        if ((childAt instanceof fv9) || (childAt instanceof su9) || (childAt instanceof eo9) || (childAt instanceof lo9)) {
                            childAt.invalidate();
                        }
                    }
                    xq9Var.v();
                    break;
                }
                break;
            case 4:
                jr9Var.r3(true);
                break;
            default:
                jr9Var.d3();
                break;
        }
    }
}
