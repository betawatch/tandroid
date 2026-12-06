// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class g92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op9 b;

    public /* synthetic */ g92(op9 op9Var, byte b) {
        this.a = b;
        this.b = op9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (kt9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        op9 op9Var = this.b;
        switch (b) {
            case 0:
                op9Var.F2();
                break;
            case 1:
                op9Var.w3();
                break;
            case 2:
                if (op9Var.G3 != null && !op9Var.w3.w()) {
                    if (op9Var.d5(op9Var.G3, op9Var.E3, op9Var.F3)) {
                        op9Var.J3 = true;
                        break;
                    } else {
                        int left = (int) ((op9Var.E3 - op9Var.G3.getLeft()) - op9Var.getLeft());
                        int top = (int) ((op9Var.F3 - op9Var.G3.getTop()) - op9Var.getTop());
                        View view = op9Var.G3;
                        if (view instanceof hm9) {
                            hm9 hm9Var = (hm9) view;
                            hm9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!hm9.g(hm9Var.x, f, f2) && !hm9.g(hm9Var.y, f, f2)) {
                                ArrayList arrayList = hm9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (hm9.g((em9) obj, f, f2)) {
                                    }
                                }
                            }
                            op9Var.J3 = true;
                            break;
                        }
                        View view2 = op9Var.G3;
                        if (view2 instanceof ws9) {
                            ws9 ws9Var = (ws9) view2;
                            if (op9Var.m3(ws9Var, left, top)) {
                                try {
                                    ws9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                op9Var.J3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = ws9Var.o(left, top);
                                if (o != null) {
                                    sy5 sy5Var = op9Var.s4;
                                    if (sy5Var != null) {
                                        op9Var.s4 = null;
                                        sy5Var.v();
                                    }
                                    op9Var.i2(ws9Var);
                                    op9Var.G0();
                                    op9Var.requestDisallowInterceptTouchEvent(true);
                                    op9Var.K3 = true;
                                    op9Var.M3 = o;
                                    op9Var.N3 = o;
                                    ws9Var.y(o, o);
                                    try {
                                        ws9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    op9Var.J3 = true;
                                    break;
                                } else {
                                    op9Var.T4(op9Var.G3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof kt9) {
                            kt9 kt9Var = (kt9) view2;
                            en9 en9Var = kt9Var.h;
                            en9 en9Var2 = kt9Var.f;
                            LinearLayout linearLayout = kt9Var.b;
                            if (!kt9.k(en9Var2, en9Var2.getLeft() + linearLayout.getLeft(), en9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (en9Var.getVisibility() == 0) {
                                    break;
                                }
                                op9Var.T4(op9Var.G3);
                                break;
                            }
                            op9Var.J3 = true;
                            break;
                        } else {
                            if (view2 instanceof sm9) {
                                en9 en9Var3 = ((sm9) view2).d;
                                if (en9Var3.length() == 0 && left >= en9Var3.getLeft()) {
                                    if (left <= en9Var3.getWidth() + en9Var3.getLeft() && top >= en9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            op9Var.T4(op9Var.G3);
                        }
                    }
                }
                break;
            case 3:
                cp9 cp9Var = op9Var.w3;
                if (cp9Var != null && cp9Var.w()) {
                    for (int i2 = 0; i2 < op9Var.getChildCount(); i2++) {
                        View childAt = op9Var.getChildAt(i2);
                        if ((childAt instanceof kt9) || (childAt instanceof ws9) || (childAt instanceof lm9) || (childAt instanceof sm9)) {
                            childAt.invalidate();
                        }
                    }
                    cp9Var.v();
                    break;
                }
                break;
            case 4:
                op9Var.r3(true);
                break;
            default:
                op9Var.d3();
                break;
        }
    }
}
