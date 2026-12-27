// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz9 b;

    public /* synthetic */ bb2(uz9 uz9Var, byte b) {
        this.a = b;
        this.b = uz9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (p3a.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        uz9 uz9Var = this.b;
        switch (b) {
            case 0:
                uz9Var.H2();
                break;
            case 1:
                uz9Var.y3();
                break;
            case 2:
                if (uz9Var.I3 != null && !uz9Var.y3.w()) {
                    if (uz9Var.f5(uz9Var.I3, uz9Var.G3, uz9Var.H3)) {
                        uz9Var.L3 = true;
                        break;
                    } else {
                        int left = (int) ((uz9Var.G3 - uz9Var.I3.getLeft()) - uz9Var.getLeft());
                        int top = (int) ((uz9Var.H3 - uz9Var.I3.getTop()) - uz9Var.getTop());
                        View view = uz9Var.I3;
                        if (view instanceof lw9) {
                            lw9 lw9Var = (lw9) view;
                            lw9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!lw9.h(lw9Var.x, f, f2) && !lw9.h(lw9Var.y, f, f2)) {
                                ArrayList arrayList = lw9Var.H;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (lw9.h((iw9) obj, f, f2)) {
                                    }
                                }
                            }
                            uz9Var.L3 = true;
                            break;
                        }
                        View view2 = uz9Var.I3;
                        if (view2 instanceof c3a) {
                            c3a c3aVar = (c3a) view2;
                            if (uz9Var.o3(c3aVar, left, top)) {
                                try {
                                    c3aVar.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                uz9Var.L3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = c3aVar.o(left, top);
                                if (o != null) {
                                    y66 y66Var = uz9Var.u4;
                                    if (y66Var != null) {
                                        uz9Var.u4 = null;
                                        y66Var.v();
                                    }
                                    uz9Var.k2(c3aVar);
                                    uz9Var.I0();
                                    uz9Var.requestDisallowInterceptTouchEvent(true);
                                    uz9Var.M3 = true;
                                    uz9Var.O3 = o;
                                    uz9Var.P3 = o;
                                    c3aVar.y(o, o);
                                    try {
                                        c3aVar.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    uz9Var.L3 = true;
                                    break;
                                } else {
                                    uz9Var.V4(uz9Var.I3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof p3a) {
                            p3a p3aVar = (p3a) view2;
                            ix9 ix9Var = p3aVar.h;
                            ix9 ix9Var2 = p3aVar.f;
                            LinearLayout linearLayout = p3aVar.b;
                            if (!p3a.k(ix9Var2, ix9Var2.getLeft() + linearLayout.getLeft(), ix9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (ix9Var.getVisibility() == 0) {
                                    break;
                                }
                                uz9Var.V4(uz9Var.I3);
                                break;
                            }
                            uz9Var.L3 = true;
                            break;
                        } else {
                            if (view2 instanceof ww9) {
                                ix9 ix9Var3 = ((ww9) view2).d;
                                if (ix9Var3.length() == 0 && left >= ix9Var3.getLeft()) {
                                    if (left <= ix9Var3.getWidth() + ix9Var3.getLeft() && top >= ix9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            uz9Var.V4(uz9Var.I3);
                        }
                    }
                }
                break;
            case 3:
                iz9 iz9Var = uz9Var.y3;
                if (iz9Var != null && iz9Var.w()) {
                    for (int i2 = 0; i2 < uz9Var.getChildCount(); i2++) {
                        View childAt = uz9Var.getChildAt(i2);
                        if ((childAt instanceof p3a) || (childAt instanceof c3a) || (childAt instanceof pw9) || (childAt instanceof ww9)) {
                            childAt.invalidate();
                        }
                    }
                    iz9Var.v();
                    break;
                }
                break;
            case 4:
                uz9Var.t3(true);
                break;
            default:
                uz9Var.f3();
                break;
        }
    }
}
