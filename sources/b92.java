// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;

    public /* synthetic */ b92(yn9 yn9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (ur9.j(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.F2();
                break;
            case 1:
                yn9Var.w3();
                break;
            case 2:
                if (yn9Var.F3 != null && !yn9Var.v3.w()) {
                    if (yn9Var.d5(yn9Var.F3, yn9Var.D3, yn9Var.E3)) {
                        yn9Var.I3 = true;
                        break;
                    } else {
                        int left = (int) ((yn9Var.D3 - yn9Var.F3.getLeft()) - yn9Var.getLeft());
                        int top = (int) ((yn9Var.E3 - yn9Var.F3.getTop()) - yn9Var.getTop());
                        View view = yn9Var.F3;
                        if (view instanceof qk9) {
                            qk9 qk9Var = (qk9) view;
                            qk9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!qk9.g(qk9Var.x, f, f2) && !qk9.g(qk9Var.y, f, f2)) {
                                ArrayList arrayList = qk9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (qk9.g((nk9) obj, f, f2)) {
                                    }
                                }
                            }
                            yn9Var.I3 = true;
                            break;
                        }
                        View view2 = yn9Var.F3;
                        if (view2 instanceof hr9) {
                            hr9 hr9Var = (hr9) view2;
                            if (yn9Var.m3(hr9Var, left, top)) {
                                try {
                                    hr9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                yn9Var.I3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = hr9Var.o(left, top);
                                if (o != null) {
                                    cy5 cy5Var = yn9Var.r4;
                                    if (cy5Var != null) {
                                        yn9Var.r4 = null;
                                        cy5Var.v();
                                    }
                                    yn9Var.i2(hr9Var);
                                    yn9Var.G0();
                                    yn9Var.requestDisallowInterceptTouchEvent(true);
                                    yn9Var.J3 = true;
                                    yn9Var.L3 = o;
                                    yn9Var.M3 = o;
                                    hr9Var.y(o, o);
                                    try {
                                        hr9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    yn9Var.I3 = true;
                                    break;
                                } else {
                                    yn9Var.T4(yn9Var.F3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof ur9) {
                            ur9 ur9Var = (ur9) view2;
                            nl9 nl9Var = ur9Var.h;
                            nl9 nl9Var2 = ur9Var.f;
                            LinearLayout linearLayout = ur9Var.b;
                            if (!ur9.j(nl9Var2, nl9Var2.getLeft() + linearLayout.getLeft(), nl9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (nl9Var.getVisibility() == 0) {
                                    break;
                                }
                                yn9Var.T4(yn9Var.F3);
                                break;
                            }
                            yn9Var.I3 = true;
                            break;
                        } else {
                            if (view2 instanceof bl9) {
                                nl9 nl9Var3 = ((bl9) view2).d;
                                if (nl9Var3.length() == 0 && left >= nl9Var3.getLeft()) {
                                    if (left <= nl9Var3.getWidth() + nl9Var3.getLeft() && top >= nl9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            yn9Var.T4(yn9Var.F3);
                        }
                    }
                }
                break;
            case 3:
                mn9 mn9Var = yn9Var.v3;
                if (mn9Var != null && mn9Var.w()) {
                    for (int i2 = 0; i2 < yn9Var.getChildCount(); i2++) {
                        View childAt = yn9Var.getChildAt(i2);
                        if ((childAt instanceof ur9) || (childAt instanceof hr9) || (childAt instanceof uk9) || (childAt instanceof bl9)) {
                            childAt.invalidate();
                        }
                    }
                    mn9Var.v();
                    break;
                }
                break;
            case 4:
                yn9Var.r3(true);
                break;
            default:
                yn9Var.d3();
                break;
        }
    }
}
