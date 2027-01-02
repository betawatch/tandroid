// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class f72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni9 b;

    public /* synthetic */ f72(ni9 ni9Var, byte b) {
        this.a = b;
        this.b = ni9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (wl9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        ni9 ni9Var = this.b;
        switch (b) {
            case 0:
                ni9Var.H2();
                break;
            case 1:
                ni9Var.y3();
                break;
            case 2:
                if (ni9Var.I3 != null && !ni9Var.y3.w()) {
                    if (ni9Var.f5(ni9Var.I3, ni9Var.G3, ni9Var.H3)) {
                        ni9Var.L3 = true;
                        break;
                    } else {
                        int left = (int) ((ni9Var.G3 - ni9Var.I3.getLeft()) - ni9Var.getLeft());
                        int top = (int) ((ni9Var.H3 - ni9Var.I3.getTop()) - ni9Var.getTop());
                        View view = ni9Var.I3;
                        if (view instanceof qf9) {
                            qf9 qf9Var = (qf9) view;
                            qf9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!qf9.h(qf9Var.x, f, f2) && !qf9.h(qf9Var.y, f, f2)) {
                                ArrayList arrayList = qf9Var.H;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (qf9.h((of9) obj, f, f2)) {
                                    }
                                }
                            }
                            ni9Var.L3 = true;
                            break;
                        }
                        View view2 = ni9Var.I3;
                        if (view2 instanceof nl9) {
                            nl9 nl9Var = (nl9) view2;
                            if (ni9Var.o3(nl9Var, left, top)) {
                                try {
                                    nl9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                ni9Var.L3 = true;
                                break;
                            } else {
                                dlc n = nl9Var.n(left, top);
                                if (n != null) {
                                    uv5 uv5Var = ni9Var.u4;
                                    if (uv5Var != null) {
                                        ni9Var.u4 = null;
                                        uv5Var.v();
                                    }
                                    ni9Var.k2(nl9Var);
                                    ni9Var.I0();
                                    ni9Var.requestDisallowInterceptTouchEvent(true);
                                    ni9Var.M3 = true;
                                    ni9Var.O3 = n;
                                    ni9Var.P3 = n;
                                    nl9Var.y(n, n);
                                    try {
                                        nl9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    ni9Var.L3 = true;
                                    break;
                                } else {
                                    ni9Var.V4(ni9Var.I3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof wl9) {
                            wl9 wl9Var = (wl9) view2;
                            kg9 kg9Var = wl9Var.h;
                            kg9 kg9Var2 = wl9Var.f;
                            LinearLayout linearLayout = wl9Var.b;
                            if (!wl9.k(kg9Var2, kg9Var2.getLeft() + linearLayout.getLeft(), kg9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (kg9Var.getVisibility() == 0) {
                                    break;
                                }
                                ni9Var.V4(ni9Var.I3);
                                break;
                            }
                            ni9Var.L3 = true;
                            break;
                        } else {
                            if (view2 instanceof zf9) {
                                kg9 kg9Var3 = ((zf9) view2).d;
                                if (kg9Var3.length() == 0 && left >= kg9Var3.getLeft()) {
                                    if (left <= kg9Var3.getWidth() + kg9Var3.getLeft() && top >= kg9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            ni9Var.V4(ni9Var.I3);
                        }
                    }
                }
                break;
            case 3:
                di9 di9Var = ni9Var.y3;
                if (di9Var != null && di9Var.w()) {
                    for (int i2 = 0; i2 < ni9Var.getChildCount(); i2++) {
                        View childAt = ni9Var.getChildAt(i2);
                        if ((childAt instanceof wl9) || (childAt instanceof nl9) || (childAt instanceof tf9) || (childAt instanceof zf9)) {
                            childAt.invalidate();
                        }
                    }
                    di9Var.v();
                    break;
                }
                break;
            case 4:
                ni9Var.t3(true);
                break;
            default:
                ni9Var.f3();
                break;
        }
    }
}
