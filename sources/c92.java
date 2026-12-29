// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class c92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs9 b;

    public /* synthetic */ c92(fs9 fs9Var, byte b) {
        this.a = b;
        this.b = fs9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (bw9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                fs9Var.H2();
                break;
            case 1:
                fs9Var.y3();
                break;
            case 2:
                if (fs9Var.I3 != null && !fs9Var.y3.w()) {
                    if (fs9Var.f5(fs9Var.I3, fs9Var.G3, fs9Var.H3)) {
                        fs9Var.L3 = true;
                        break;
                    } else {
                        int left = (int) ((fs9Var.G3 - fs9Var.I3.getLeft()) - fs9Var.getLeft());
                        int top = (int) ((fs9Var.H3 - fs9Var.I3.getTop()) - fs9Var.getTop());
                        View view = fs9Var.I3;
                        if (view instanceof zo9) {
                            zo9 zo9Var = (zo9) view;
                            zo9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!zo9.g(zo9Var.x, f, f2) && !zo9.g(zo9Var.y, f, f2)) {
                                ArrayList arrayList = zo9Var.H;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (zo9.g((wo9) obj, f, f2)) {
                                    }
                                }
                            }
                            fs9Var.L3 = true;
                            break;
                        }
                        View view2 = fs9Var.I3;
                        if (view2 instanceof ov9) {
                            ov9 ov9Var = (ov9) view2;
                            if (fs9Var.o3(ov9Var, left, top)) {
                                try {
                                    ov9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                fs9Var.L3 = true;
                                break;
                            } else {
                                ikc o = ov9Var.o(left, top);
                                if (o != null) {
                                    h16 h16Var = fs9Var.u4;
                                    if (h16Var != null) {
                                        fs9Var.u4 = null;
                                        h16Var.v();
                                    }
                                    fs9Var.k2(ov9Var);
                                    fs9Var.I0();
                                    fs9Var.requestDisallowInterceptTouchEvent(true);
                                    fs9Var.M3 = true;
                                    fs9Var.O3 = o;
                                    fs9Var.P3 = o;
                                    ov9Var.y(o, o);
                                    try {
                                        ov9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    fs9Var.L3 = true;
                                    break;
                                } else {
                                    fs9Var.V4(fs9Var.I3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof bw9) {
                            bw9 bw9Var = (bw9) view2;
                            wp9 wp9Var = bw9Var.h;
                            wp9 wp9Var2 = bw9Var.f;
                            LinearLayout linearLayout = bw9Var.b;
                            if (!bw9.k(wp9Var2, wp9Var2.getLeft() + linearLayout.getLeft(), wp9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (wp9Var.getVisibility() == 0) {
                                    break;
                                }
                                fs9Var.V4(fs9Var.I3);
                                break;
                            }
                            fs9Var.L3 = true;
                            break;
                        } else {
                            if (view2 instanceof kp9) {
                                wp9 wp9Var3 = ((kp9) view2).d;
                                if (wp9Var3.length() == 0 && left >= wp9Var3.getLeft()) {
                                    if (left <= wp9Var3.getWidth() + wp9Var3.getLeft() && top >= wp9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            fs9Var.V4(fs9Var.I3);
                        }
                    }
                }
                break;
            case 3:
                tr9 tr9Var = fs9Var.y3;
                if (tr9Var != null && tr9Var.w()) {
                    for (int i2 = 0; i2 < fs9Var.getChildCount(); i2++) {
                        View childAt = fs9Var.getChildAt(i2);
                        if ((childAt instanceof bw9) || (childAt instanceof ov9) || (childAt instanceof dp9) || (childAt instanceof kp9)) {
                            childAt.invalidate();
                        }
                    }
                    tr9Var.v();
                    break;
                }
                break;
            case 4:
                fs9Var.t3(true);
                break;
            default:
                fs9Var.f3();
                break;
        }
    }
}
