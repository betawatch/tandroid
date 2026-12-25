// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class gb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az9 b;

    public /* synthetic */ gb2(az9 az9Var, byte b) {
        this.a = b;
        this.b = az9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (v2a.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        az9 az9Var = this.b;
        switch (b) {
            case 0:
                az9Var.H2();
                break;
            case 1:
                az9Var.y3();
                break;
            case 2:
                if (az9Var.I3 != null && !az9Var.y3.w()) {
                    if (az9Var.f5(az9Var.I3, az9Var.G3, az9Var.H3)) {
                        az9Var.L3 = true;
                        break;
                    } else {
                        int left = (int) ((az9Var.G3 - az9Var.I3.getLeft()) - az9Var.getLeft());
                        int top = (int) ((az9Var.H3 - az9Var.I3.getTop()) - az9Var.getTop());
                        View view = az9Var.I3;
                        if (view instanceof sv9) {
                            sv9 sv9Var = (sv9) view;
                            sv9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!sv9.h(sv9Var.x, f, f2) && !sv9.h(sv9Var.y, f, f2)) {
                                ArrayList arrayList = sv9Var.H;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (sv9.h((pv9) obj, f, f2)) {
                                    }
                                }
                            }
                            az9Var.L3 = true;
                            break;
                        }
                        View view2 = az9Var.I3;
                        if (view2 instanceof i2a) {
                            i2a i2aVar = (i2a) view2;
                            if (az9Var.o3(i2aVar, left, top)) {
                                try {
                                    i2aVar.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                az9Var.L3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = i2aVar.o(left, top);
                                if (o != null) {
                                    d76 d76Var = az9Var.u4;
                                    if (d76Var != null) {
                                        az9Var.u4 = null;
                                        d76Var.v();
                                    }
                                    az9Var.k2(i2aVar);
                                    az9Var.I0();
                                    az9Var.requestDisallowInterceptTouchEvent(true);
                                    az9Var.M3 = true;
                                    az9Var.O3 = o;
                                    az9Var.P3 = o;
                                    i2aVar.y(o, o);
                                    try {
                                        i2aVar.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    az9Var.L3 = true;
                                    break;
                                } else {
                                    az9Var.V4(az9Var.I3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof v2a) {
                            v2a v2aVar = (v2a) view2;
                            pw9 pw9Var = v2aVar.h;
                            pw9 pw9Var2 = v2aVar.f;
                            LinearLayout linearLayout = v2aVar.b;
                            if (!v2a.k(pw9Var2, pw9Var2.getLeft() + linearLayout.getLeft(), pw9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (pw9Var.getVisibility() == 0) {
                                    break;
                                }
                                az9Var.V4(az9Var.I3);
                                break;
                            }
                            az9Var.L3 = true;
                            break;
                        } else {
                            if (view2 instanceof dw9) {
                                pw9 pw9Var3 = ((dw9) view2).d;
                                if (pw9Var3.length() == 0 && left >= pw9Var3.getLeft()) {
                                    if (left <= pw9Var3.getWidth() + pw9Var3.getLeft() && top >= pw9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            az9Var.V4(az9Var.I3);
                        }
                    }
                }
                break;
            case 3:
                ny9 ny9Var = az9Var.y3;
                if (ny9Var != null && ny9Var.w()) {
                    for (int i2 = 0; i2 < az9Var.getChildCount(); i2++) {
                        View childAt = az9Var.getChildAt(i2);
                        if ((childAt instanceof v2a) || (childAt instanceof i2a) || (childAt instanceof wv9) || (childAt instanceof dw9)) {
                            childAt.invalidate();
                        }
                    }
                    ny9Var.v();
                    break;
                }
                break;
            case 4:
                az9Var.t3(true);
                break;
            default:
                az9Var.f3();
                break;
        }
    }
}
