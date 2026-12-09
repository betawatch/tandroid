// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq9 b;

    public /* synthetic */ k92(jq9 jq9Var, byte b) {
        this.a = b;
        this.b = jq9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (fu9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                jq9Var.F2();
                break;
            case 1:
                jq9Var.w3();
                break;
            case 2:
                if (jq9Var.G3 != null && !jq9Var.w3.w()) {
                    if (jq9Var.d5(jq9Var.G3, jq9Var.E3, jq9Var.F3)) {
                        jq9Var.J3 = true;
                        break;
                    } else {
                        int left = (int) ((jq9Var.E3 - jq9Var.G3.getLeft()) - jq9Var.getLeft());
                        int top = (int) ((jq9Var.F3 - jq9Var.G3.getTop()) - jq9Var.getTop());
                        View view = jq9Var.G3;
                        if (view instanceof bn9) {
                            bn9 bn9Var = (bn9) view;
                            bn9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!bn9.g(bn9Var.x, f, f2) && !bn9.g(bn9Var.y, f, f2)) {
                                ArrayList arrayList = bn9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (bn9.g((ym9) obj, f, f2)) {
                                    }
                                }
                            }
                            jq9Var.J3 = true;
                            break;
                        }
                        View view2 = jq9Var.G3;
                        if (view2 instanceof rt9) {
                            rt9 rt9Var = (rt9) view2;
                            if (jq9Var.m3(rt9Var, left, top)) {
                                try {
                                    rt9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                jq9Var.J3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = rt9Var.o(left, top);
                                if (o != null) {
                                    wz5 wz5Var = jq9Var.s4;
                                    if (wz5Var != null) {
                                        jq9Var.s4 = null;
                                        wz5Var.v();
                                    }
                                    jq9Var.i2(rt9Var);
                                    jq9Var.G0();
                                    jq9Var.requestDisallowInterceptTouchEvent(true);
                                    jq9Var.K3 = true;
                                    jq9Var.M3 = o;
                                    jq9Var.N3 = o;
                                    rt9Var.y(o, o);
                                    try {
                                        rt9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    jq9Var.J3 = true;
                                    break;
                                } else {
                                    jq9Var.T4(jq9Var.G3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof fu9) {
                            fu9 fu9Var = (fu9) view2;
                            yn9 yn9Var = fu9Var.h;
                            yn9 yn9Var2 = fu9Var.f;
                            LinearLayout linearLayout = fu9Var.b;
                            if (!fu9.k(yn9Var2, yn9Var2.getLeft() + linearLayout.getLeft(), yn9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (yn9Var.getVisibility() == 0) {
                                    break;
                                }
                                jq9Var.T4(jq9Var.G3);
                                break;
                            }
                            jq9Var.J3 = true;
                            break;
                        } else {
                            if (view2 instanceof mn9) {
                                yn9 yn9Var3 = ((mn9) view2).d;
                                if (yn9Var3.length() == 0 && left >= yn9Var3.getLeft()) {
                                    if (left <= yn9Var3.getWidth() + yn9Var3.getLeft() && top >= yn9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            jq9Var.T4(jq9Var.G3);
                        }
                    }
                }
                break;
            case 3:
                xp9 xp9Var = jq9Var.w3;
                if (xp9Var != null && xp9Var.w()) {
                    for (int i2 = 0; i2 < jq9Var.getChildCount(); i2++) {
                        View childAt = jq9Var.getChildAt(i2);
                        if ((childAt instanceof fu9) || (childAt instanceof rt9) || (childAt instanceof fn9) || (childAt instanceof mn9)) {
                            childAt.invalidate();
                        }
                    }
                    xp9Var.v();
                    break;
                }
                break;
            case 4:
                jq9Var.r3(true);
                break;
            default:
                jq9Var.d3();
                break;
        }
    }
}
