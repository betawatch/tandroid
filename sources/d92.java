// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht9 b;

    public /* synthetic */ d92(ht9 ht9Var, byte b) {
        this.a = b;
        this.b = ht9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (dx9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                ht9Var.G2();
                break;
            case 1:
                ht9Var.x3();
                break;
            case 2:
                if (ht9Var.F3 != null && !ht9Var.v3.w()) {
                    if (ht9Var.e5(ht9Var.F3, ht9Var.D3, ht9Var.E3)) {
                        ht9Var.I3 = true;
                        break;
                    } else {
                        int left = (int) ((ht9Var.D3 - ht9Var.F3.getLeft()) - ht9Var.getLeft());
                        int top = (int) ((ht9Var.E3 - ht9Var.F3.getTop()) - ht9Var.getTop());
                        View view = ht9Var.F3;
                        if (view instanceof yp9) {
                            yp9 yp9Var = (yp9) view;
                            yp9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!yp9.g(yp9Var.x, f, f2) && !yp9.g(yp9Var.y, f, f2)) {
                                ArrayList arrayList = yp9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (yp9.g((vp9) obj, f, f2)) {
                                    }
                                }
                            }
                            ht9Var.I3 = true;
                            break;
                        }
                        View view2 = ht9Var.F3;
                        if (view2 instanceof qw9) {
                            qw9 qw9Var = (qw9) view2;
                            if (ht9Var.n3(qw9Var, left, top)) {
                                try {
                                    qw9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                ht9Var.I3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = qw9Var.o(left, top);
                                if (o != null) {
                                    g16 g16Var = ht9Var.r4;
                                    if (g16Var != null) {
                                        ht9Var.r4 = null;
                                        g16Var.v();
                                    }
                                    ht9Var.j2(qw9Var);
                                    ht9Var.I0();
                                    ht9Var.requestDisallowInterceptTouchEvent(true);
                                    ht9Var.J3 = true;
                                    ht9Var.L3 = o;
                                    ht9Var.M3 = o;
                                    qw9Var.y(o, o);
                                    try {
                                        qw9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    ht9Var.I3 = true;
                                    break;
                                } else {
                                    ht9Var.U4(ht9Var.F3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof dx9) {
                            dx9 dx9Var = (dx9) view2;
                            wq9 wq9Var = dx9Var.h;
                            wq9 wq9Var2 = dx9Var.f;
                            LinearLayout linearLayout = dx9Var.b;
                            if (!dx9.k(wq9Var2, wq9Var2.getLeft() + linearLayout.getLeft(), wq9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (wq9Var.getVisibility() == 0) {
                                    break;
                                }
                                ht9Var.U4(ht9Var.F3);
                                break;
                            }
                            ht9Var.I3 = true;
                            break;
                        } else {
                            if (view2 instanceof jq9) {
                                wq9 wq9Var3 = ((jq9) view2).d;
                                if (wq9Var3.length() == 0 && left >= wq9Var3.getLeft()) {
                                    if (left <= wq9Var3.getWidth() + wq9Var3.getLeft() && top >= wq9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            ht9Var.U4(ht9Var.F3);
                        }
                    }
                }
                break;
            case 3:
                vs9 vs9Var = ht9Var.v3;
                if (vs9Var != null && vs9Var.w()) {
                    for (int i2 = 0; i2 < ht9Var.getChildCount(); i2++) {
                        View childAt = ht9Var.getChildAt(i2);
                        if ((childAt instanceof dx9) || (childAt instanceof qw9) || (childAt instanceof cq9) || (childAt instanceof jq9)) {
                            childAt.invalidate();
                        }
                    }
                    vs9Var.v();
                    break;
                }
                break;
            case 4:
                ht9Var.s3(true);
                break;
            default:
                ht9Var.e3();
                break;
        }
    }
}
