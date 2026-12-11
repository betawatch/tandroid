// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class i92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq9 b;

    public /* synthetic */ i92(cq9 cq9Var, byte b) {
        this.a = b;
        this.b = cq9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (xt9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        cq9 cq9Var = this.b;
        switch (b) {
            case 0:
                cq9Var.F2();
                break;
            case 1:
                cq9Var.w3();
                break;
            case 2:
                if (cq9Var.G3 != null && !cq9Var.w3.w()) {
                    if (cq9Var.d5(cq9Var.G3, cq9Var.E3, cq9Var.F3)) {
                        cq9Var.J3 = true;
                        break;
                    } else {
                        int left = (int) ((cq9Var.E3 - cq9Var.G3.getLeft()) - cq9Var.getLeft());
                        int top = (int) ((cq9Var.F3 - cq9Var.G3.getTop()) - cq9Var.getTop());
                        View view = cq9Var.G3;
                        if (view instanceof sm9) {
                            sm9 sm9Var = (sm9) view;
                            sm9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!sm9.g(sm9Var.x, f, f2) && !sm9.g(sm9Var.y, f, f2)) {
                                ArrayList arrayList = sm9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (sm9.g((pm9) obj, f, f2)) {
                                    }
                                }
                            }
                            cq9Var.J3 = true;
                            break;
                        }
                        View view2 = cq9Var.G3;
                        if (view2 instanceof kt9) {
                            kt9 kt9Var = (kt9) view2;
                            if (cq9Var.m3(kt9Var, left, top)) {
                                try {
                                    kt9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                cq9Var.J3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = kt9Var.o(left, top);
                                if (o != null) {
                                    uz5 uz5Var = cq9Var.s4;
                                    if (uz5Var != null) {
                                        cq9Var.s4 = null;
                                        uz5Var.v();
                                    }
                                    cq9Var.i2(kt9Var);
                                    cq9Var.G0();
                                    cq9Var.requestDisallowInterceptTouchEvent(true);
                                    cq9Var.K3 = true;
                                    cq9Var.M3 = o;
                                    cq9Var.N3 = o;
                                    kt9Var.y(o, o);
                                    try {
                                        kt9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    cq9Var.J3 = true;
                                    break;
                                } else {
                                    cq9Var.T4(cq9Var.G3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof xt9) {
                            xt9 xt9Var = (xt9) view2;
                            pn9 pn9Var = xt9Var.h;
                            pn9 pn9Var2 = xt9Var.f;
                            LinearLayout linearLayout = xt9Var.b;
                            if (!xt9.k(pn9Var2, pn9Var2.getLeft() + linearLayout.getLeft(), pn9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (pn9Var.getVisibility() == 0) {
                                    break;
                                }
                                cq9Var.T4(cq9Var.G3);
                                break;
                            }
                            cq9Var.J3 = true;
                            break;
                        } else {
                            if (view2 instanceof dn9) {
                                pn9 pn9Var3 = ((dn9) view2).d;
                                if (pn9Var3.length() == 0 && left >= pn9Var3.getLeft()) {
                                    if (left <= pn9Var3.getWidth() + pn9Var3.getLeft() && top >= pn9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            cq9Var.T4(cq9Var.G3);
                        }
                    }
                }
                break;
            case 3:
                qp9 qp9Var = cq9Var.w3;
                if (qp9Var != null && qp9Var.w()) {
                    for (int i2 = 0; i2 < cq9Var.getChildCount(); i2++) {
                        View childAt = cq9Var.getChildAt(i2);
                        if ((childAt instanceof xt9) || (childAt instanceof kt9) || (childAt instanceof wm9) || (childAt instanceof dn9)) {
                            childAt.invalidate();
                        }
                    }
                    qp9Var.v();
                    break;
                }
                break;
            case 4:
                cq9Var.r3(true);
                break;
            default:
                cq9Var.d3();
                break;
        }
    }
}
