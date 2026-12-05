// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp9 b;

    public /* synthetic */ b92(dp9 dp9Var, byte b) {
        this.a = b;
        this.b = dp9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (zs9.j(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        dp9 dp9Var = this.b;
        switch (b) {
            case 0:
                dp9Var.E2();
                break;
            case 1:
                dp9Var.v3();
                break;
            case 2:
                if (dp9Var.F3 != null && !dp9Var.v3.w()) {
                    if (dp9Var.c5(dp9Var.F3, dp9Var.D3, dp9Var.E3)) {
                        dp9Var.I3 = true;
                        break;
                    } else {
                        int left = (int) ((dp9Var.D3 - dp9Var.F3.getLeft()) - dp9Var.getLeft());
                        int top = (int) ((dp9Var.E3 - dp9Var.F3.getTop()) - dp9Var.getTop());
                        View view = dp9Var.F3;
                        if (view instanceof wl9) {
                            wl9 wl9Var = (wl9) view;
                            wl9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!wl9.g(wl9Var.x, f, f2) && !wl9.g(wl9Var.y, f, f2)) {
                                ArrayList arrayList = wl9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (wl9.g((tl9) obj, f, f2)) {
                                    }
                                }
                            }
                            dp9Var.I3 = true;
                            break;
                        }
                        View view2 = dp9Var.F3;
                        if (view2 instanceof ls9) {
                            ls9 ls9Var = (ls9) view2;
                            if (dp9Var.l3(ls9Var, left, top)) {
                                try {
                                    ls9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                dp9Var.I3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = ls9Var.o(left, top);
                                if (o != null) {
                                    ny5 ny5Var = dp9Var.r4;
                                    if (ny5Var != null) {
                                        dp9Var.r4 = null;
                                        ny5Var.v();
                                    }
                                    dp9Var.h2(ls9Var);
                                    dp9Var.G0();
                                    dp9Var.requestDisallowInterceptTouchEvent(true);
                                    dp9Var.J3 = true;
                                    dp9Var.L3 = o;
                                    dp9Var.M3 = o;
                                    ls9Var.y(o, o);
                                    try {
                                        ls9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    dp9Var.I3 = true;
                                    break;
                                } else {
                                    dp9Var.S4(dp9Var.F3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof zs9) {
                            zs9 zs9Var = (zs9) view2;
                            tm9 tm9Var = zs9Var.h;
                            tm9 tm9Var2 = zs9Var.f;
                            LinearLayout linearLayout = zs9Var.b;
                            if (!zs9.j(tm9Var2, tm9Var2.getLeft() + linearLayout.getLeft(), tm9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (tm9Var.getVisibility() == 0) {
                                    break;
                                }
                                dp9Var.S4(dp9Var.F3);
                                break;
                            }
                            dp9Var.I3 = true;
                            break;
                        } else {
                            if (view2 instanceof hm9) {
                                tm9 tm9Var3 = ((hm9) view2).d;
                                if (tm9Var3.length() == 0 && left >= tm9Var3.getLeft()) {
                                    if (left <= tm9Var3.getWidth() + tm9Var3.getLeft() && top >= tm9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            dp9Var.S4(dp9Var.F3);
                        }
                    }
                }
                break;
            case 3:
                ro9 ro9Var = dp9Var.v3;
                if (ro9Var != null && ro9Var.w()) {
                    for (int i2 = 0; i2 < dp9Var.getChildCount(); i2++) {
                        View childAt = dp9Var.getChildAt(i2);
                        if ((childAt instanceof zs9) || (childAt instanceof ls9) || (childAt instanceof am9) || (childAt instanceof hm9)) {
                            childAt.invalidate();
                        }
                    }
                    ro9Var.v();
                    break;
                }
                break;
            case 4:
                dp9Var.q3(true);
                break;
            default:
                dp9Var.c3();
                break;
        }
    }
}
