// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ab2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;

    public /* synthetic */ ab2(uy9 uy9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (q2a.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.H2();
                break;
            case 1:
                uy9Var.y3();
                break;
            case 2:
                if (uy9Var.I3 != null && !uy9Var.y3.w()) {
                    if (uy9Var.f5(uy9Var.I3, uy9Var.G3, uy9Var.H3)) {
                        uy9Var.L3 = true;
                        break;
                    } else {
                        int left = (int) ((uy9Var.G3 - uy9Var.I3.getLeft()) - uy9Var.getLeft());
                        int top = (int) ((uy9Var.H3 - uy9Var.I3.getTop()) - uy9Var.getTop());
                        View view = uy9Var.I3;
                        if (view instanceof mv9) {
                            mv9 mv9Var = (mv9) view;
                            mv9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!mv9.h(mv9Var.x, f, f2) && !mv9.h(mv9Var.y, f, f2)) {
                                ArrayList arrayList = mv9Var.H;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (mv9.h((jv9) obj, f, f2)) {
                                    }
                                }
                            }
                            uy9Var.L3 = true;
                            break;
                        }
                        View view2 = uy9Var.I3;
                        if (view2 instanceof d2a) {
                            d2a d2aVar = (d2a) view2;
                            if (uy9Var.o3(d2aVar, left, top)) {
                                try {
                                    d2aVar.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                uy9Var.L3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = d2aVar.o(left, top);
                                if (o != null) {
                                    w66 w66Var = uy9Var.u4;
                                    if (w66Var != null) {
                                        uy9Var.u4 = null;
                                        w66Var.v();
                                    }
                                    uy9Var.k2(d2aVar);
                                    uy9Var.I0();
                                    uy9Var.requestDisallowInterceptTouchEvent(true);
                                    uy9Var.M3 = true;
                                    uy9Var.O3 = o;
                                    uy9Var.P3 = o;
                                    d2aVar.y(o, o);
                                    try {
                                        d2aVar.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    uy9Var.L3 = true;
                                    break;
                                } else {
                                    uy9Var.V4(uy9Var.I3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof q2a) {
                            q2a q2aVar = (q2a) view2;
                            jw9 jw9Var = q2aVar.h;
                            jw9 jw9Var2 = q2aVar.f;
                            LinearLayout linearLayout = q2aVar.b;
                            if (!q2a.k(jw9Var2, jw9Var2.getLeft() + linearLayout.getLeft(), jw9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (jw9Var.getVisibility() == 0) {
                                    break;
                                }
                                uy9Var.V4(uy9Var.I3);
                                break;
                            }
                            uy9Var.L3 = true;
                            break;
                        } else {
                            if (view2 instanceof xv9) {
                                jw9 jw9Var3 = ((xv9) view2).d;
                                if (jw9Var3.length() == 0 && left >= jw9Var3.getLeft()) {
                                    if (left <= jw9Var3.getWidth() + jw9Var3.getLeft() && top >= jw9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            uy9Var.V4(uy9Var.I3);
                        }
                    }
                }
                break;
            case 3:
                iy9 iy9Var = uy9Var.y3;
                if (iy9Var != null && iy9Var.w()) {
                    for (int i2 = 0; i2 < uy9Var.getChildCount(); i2++) {
                        View childAt = uy9Var.getChildAt(i2);
                        if ((childAt instanceof q2a) || (childAt instanceof d2a) || (childAt instanceof qv9) || (childAt instanceof xv9)) {
                            childAt.invalidate();
                        }
                    }
                    iy9Var.v();
                    break;
                }
                break;
            case 4:
                uy9Var.t3(true);
                break;
            default:
                uy9Var.f3();
                break;
        }
    }
}
