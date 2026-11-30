// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em9 b;

    public /* synthetic */ t72(em9 em9Var, byte b) {
        this.a = b;
        this.b = em9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (aq9.j(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                em9Var.B2();
                break;
            case 1:
                em9Var.s3();
                break;
            case 2:
                if (em9Var.F3 != null && !em9Var.v3.w()) {
                    if (em9Var.Z4(em9Var.F3, em9Var.D3, em9Var.E3)) {
                        em9Var.I3 = true;
                        break;
                    } else {
                        int left = (int) ((em9Var.D3 - em9Var.F3.getLeft()) - em9Var.getLeft());
                        int top = (int) ((em9Var.E3 - em9Var.F3.getTop()) - em9Var.getTop());
                        View view = em9Var.F3;
                        if (view instanceof wi9) {
                            wi9 wi9Var = (wi9) view;
                            wi9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!wi9.g(wi9Var.x, f, f2) && !wi9.g(wi9Var.y, f, f2)) {
                                ArrayList arrayList = wi9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (wi9.g((ti9) obj, f, f2)) {
                                    }
                                }
                            }
                            em9Var.I3 = true;
                            break;
                        }
                        View view2 = em9Var.F3;
                        if (view2 instanceof np9) {
                            np9 np9Var = (np9) view2;
                            if (em9Var.i3(np9Var, left, top)) {
                                try {
                                    np9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                em9Var.I3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = np9Var.o(left, top);
                                if (o != null) {
                                    jw5 jw5Var = em9Var.r4;
                                    if (jw5Var != null) {
                                        em9Var.r4 = null;
                                        jw5Var.v();
                                    }
                                    em9Var.e2(np9Var);
                                    em9Var.F0();
                                    em9Var.requestDisallowInterceptTouchEvent(true);
                                    em9Var.J3 = true;
                                    em9Var.L3 = o;
                                    em9Var.M3 = o;
                                    np9Var.y(o, o);
                                    try {
                                        np9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    em9Var.I3 = true;
                                    break;
                                } else {
                                    em9Var.P4(em9Var.F3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof aq9) {
                            aq9 aq9Var = (aq9) view2;
                            tj9 tj9Var = aq9Var.h;
                            tj9 tj9Var2 = aq9Var.f;
                            LinearLayout linearLayout = aq9Var.b;
                            if (!aq9.j(tj9Var2, tj9Var2.getLeft() + linearLayout.getLeft(), tj9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (tj9Var.getVisibility() == 0) {
                                    break;
                                }
                                em9Var.P4(em9Var.F3);
                                break;
                            }
                            em9Var.I3 = true;
                            break;
                        } else {
                            if (view2 instanceof hj9) {
                                tj9 tj9Var3 = ((hj9) view2).d;
                                if (tj9Var3.length() == 0 && left >= tj9Var3.getLeft()) {
                                    if (left <= tj9Var3.getWidth() + tj9Var3.getLeft() && top >= tj9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            em9Var.P4(em9Var.F3);
                        }
                    }
                }
                break;
            case 3:
                sl9 sl9Var = em9Var.v3;
                if (sl9Var != null && sl9Var.w()) {
                    for (int i2 = 0; i2 < em9Var.getChildCount(); i2++) {
                        View childAt = em9Var.getChildAt(i2);
                        if ((childAt instanceof aq9) || (childAt instanceof np9) || (childAt instanceof aj9) || (childAt instanceof hj9)) {
                            childAt.invalidate();
                        }
                    }
                    sl9Var.v();
                    break;
                }
                break;
            case 4:
                em9Var.n3(true);
                break;
            default:
                em9Var.Z2();
                break;
        }
    }
}
