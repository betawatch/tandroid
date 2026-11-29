// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl9 b;

    public /* synthetic */ p82(hl9 hl9Var, byte b) {
        this.a = b;
        this.b = hl9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (cp9.j(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                hl9Var.A2();
                break;
            case 1:
                hl9Var.r3();
                break;
            case 2:
                if (hl9Var.F3 != null && !hl9Var.v3.w()) {
                    if (hl9Var.Y4(hl9Var.F3, hl9Var.D3, hl9Var.E3)) {
                        hl9Var.I3 = true;
                        break;
                    } else {
                        int left = (int) ((hl9Var.D3 - hl9Var.F3.getLeft()) - hl9Var.getLeft());
                        int top = (int) ((hl9Var.E3 - hl9Var.F3.getTop()) - hl9Var.getTop());
                        View view = hl9Var.F3;
                        if (view instanceof xh9) {
                            xh9 xh9Var = (xh9) view;
                            xh9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!xh9.g(xh9Var.x, f, f2) && !xh9.g(xh9Var.y, f, f2)) {
                                ArrayList arrayList = xh9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (xh9.g((uh9) obj, f, f2)) {
                                    }
                                }
                            }
                            hl9Var.I3 = true;
                            break;
                        }
                        View view2 = hl9Var.F3;
                        if (view2 instanceof po9) {
                            po9 po9Var = (po9) view2;
                            if (hl9Var.h3(po9Var, left, top)) {
                                try {
                                    po9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                hl9Var.I3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = po9Var.o(left, top);
                                if (o != null) {
                                    bw5 bw5Var = hl9Var.r4;
                                    if (bw5Var != null) {
                                        hl9Var.r4 = null;
                                        bw5Var.u();
                                    }
                                    hl9Var.d2(po9Var);
                                    hl9Var.E0();
                                    hl9Var.requestDisallowInterceptTouchEvent(true);
                                    hl9Var.J3 = true;
                                    hl9Var.L3 = o;
                                    hl9Var.M3 = o;
                                    po9Var.y(o, o);
                                    try {
                                        po9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    hl9Var.I3 = true;
                                    break;
                                } else {
                                    hl9Var.O4(hl9Var.F3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof cp9) {
                            cp9 cp9Var = (cp9) view2;
                            vi9 vi9Var = cp9Var.h;
                            vi9 vi9Var2 = cp9Var.f;
                            LinearLayout linearLayout = cp9Var.b;
                            if (!cp9.j(vi9Var2, vi9Var2.getLeft() + linearLayout.getLeft(), vi9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (vi9Var.getVisibility() == 0) {
                                    break;
                                }
                                hl9Var.O4(hl9Var.F3);
                                break;
                            }
                            hl9Var.I3 = true;
                            break;
                        } else {
                            if (view2 instanceof ji9) {
                                vi9 vi9Var3 = ((ji9) view2).d;
                                if (vi9Var3.length() == 0 && left >= vi9Var3.getLeft()) {
                                    if (left <= vi9Var3.getWidth() + vi9Var3.getLeft() && top >= vi9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            hl9Var.O4(hl9Var.F3);
                        }
                    }
                }
                break;
            case 3:
                vk9 vk9Var = hl9Var.v3;
                if (vk9Var != null && vk9Var.w()) {
                    for (int i2 = 0; i2 < hl9Var.getChildCount(); i2++) {
                        View childAt = hl9Var.getChildAt(i2);
                        if ((childAt instanceof cp9) || (childAt instanceof po9) || (childAt instanceof bi9) || (childAt instanceof ji9)) {
                            childAt.invalidate();
                        }
                    }
                    vk9Var.v();
                    break;
                }
                break;
            case 4:
                hl9Var.m3(true);
                break;
            default:
                hl9Var.Y2();
                break;
        }
    }
}
