// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class la2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky9 b;

    public /* synthetic */ la2(ky9 ky9Var, byte b) {
        this.a = b;
        this.b = ky9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (g2a.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                ky9Var.F2();
                break;
            case 1:
                ky9Var.w3();
                break;
            case 2:
                if (ky9Var.J3 != null && !ky9Var.z3.w()) {
                    if (ky9Var.d5(ky9Var.J3, ky9Var.H3, ky9Var.I3)) {
                        ky9Var.M3 = true;
                        break;
                    } else {
                        int left = (int) ((ky9Var.H3 - ky9Var.J3.getLeft()) - ky9Var.getLeft());
                        int top = (int) ((ky9Var.I3 - ky9Var.J3.getTop()) - ky9Var.getTop());
                        View view = ky9Var.J3;
                        if (view instanceof av9) {
                            av9 av9Var = (av9) view;
                            av9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!av9.g(av9Var.x, f, f2) && !av9.g(av9Var.y, f, f2)) {
                                ArrayList arrayList = av9Var.H;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (av9.g((xu9) obj, f, f2)) {
                                    }
                                }
                            }
                            ky9Var.M3 = true;
                            break;
                        }
                        View view2 = ky9Var.J3;
                        if (view2 instanceof t1a) {
                            t1a t1aVar = (t1a) view2;
                            if (ky9Var.m3(t1aVar, left, top)) {
                                try {
                                    t1aVar.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                ky9Var.M3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = t1aVar.o(left, top);
                                if (o != null) {
                                    y56 y56Var = ky9Var.v4;
                                    if (y56Var != null) {
                                        ky9Var.v4 = null;
                                        y56Var.v();
                                    }
                                    ky9Var.i2(t1aVar);
                                    ky9Var.I0();
                                    ky9Var.requestDisallowInterceptTouchEvent(true);
                                    ky9Var.N3 = true;
                                    ky9Var.P3 = o;
                                    ky9Var.Q3 = o;
                                    t1aVar.y(o, o);
                                    try {
                                        t1aVar.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    ky9Var.M3 = true;
                                    break;
                                } else {
                                    ky9Var.T4(ky9Var.J3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof g2a) {
                            g2a g2aVar = (g2a) view2;
                            yv9 yv9Var = g2aVar.h;
                            yv9 yv9Var2 = g2aVar.f;
                            LinearLayout linearLayout = g2aVar.b;
                            if (!g2a.k(yv9Var2, yv9Var2.getLeft() + linearLayout.getLeft(), yv9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (yv9Var.getVisibility() == 0) {
                                    break;
                                }
                                ky9Var.T4(ky9Var.J3);
                                break;
                            }
                            ky9Var.M3 = true;
                            break;
                        } else {
                            if (view2 instanceof lv9) {
                                yv9 yv9Var3 = ((lv9) view2).d;
                                if (yv9Var3.length() == 0 && left >= yv9Var3.getLeft()) {
                                    if (left <= yv9Var3.getWidth() + yv9Var3.getLeft() && top >= yv9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            ky9Var.T4(ky9Var.J3);
                        }
                    }
                }
                break;
            case 3:
                xx9 xx9Var = ky9Var.z3;
                if (xx9Var != null && xx9Var.w()) {
                    for (int i2 = 0; i2 < ky9Var.getChildCount(); i2++) {
                        View childAt = ky9Var.getChildAt(i2);
                        if ((childAt instanceof g2a) || (childAt instanceof t1a) || (childAt instanceof ev9) || (childAt instanceof lv9)) {
                            childAt.invalidate();
                        }
                    }
                    xx9Var.v();
                    break;
                }
                break;
            case 4:
                ky9Var.r3(true);
                break;
            default:
                ky9Var.d3();
                break;
        }
    }
}
