// default package

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr9 b;

    public /* synthetic */ i92(mr9 mr9Var, byte b) {
        this.a = b;
        this.b = mr9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x016c, code lost:
    
        if (r3 <= (r1.getHeight() + r1.getTop())) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        if (jv9.k(r1, r1.getLeft(), r1.getTop(), r0, r3) == false) goto L81;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        mr9 mr9Var = this.b;
        switch (b) {
            case 0:
                mr9Var.F2();
                break;
            case 1:
                mr9Var.w3();
                break;
            case 2:
                if (mr9Var.G3 != null && !mr9Var.w3.w()) {
                    if (mr9Var.d5(mr9Var.G3, mr9Var.E3, mr9Var.F3)) {
                        mr9Var.J3 = true;
                        break;
                    } else {
                        int left = (int) ((mr9Var.E3 - mr9Var.G3.getLeft()) - mr9Var.getLeft());
                        int top = (int) ((mr9Var.F3 - mr9Var.G3.getTop()) - mr9Var.getTop());
                        View view = mr9Var.G3;
                        if (view instanceof do9) {
                            do9 do9Var = (do9) view;
                            do9Var.getLocationOnScreen(new int[2]);
                            float f = r7[0] + left;
                            float f2 = r7[1] + top;
                            if (!do9.g(do9Var.x, f, f2) && !do9.g(do9Var.y, f, f2)) {
                                ArrayList arrayList = do9Var.E;
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (do9.g((ao9) obj, f, f2)) {
                                    }
                                }
                            }
                            mr9Var.J3 = true;
                            break;
                        }
                        View view2 = mr9Var.G3;
                        if (view2 instanceof wu9) {
                            wu9 wu9Var = (wu9) view2;
                            if (mr9Var.m3(wu9Var, left, top)) {
                                try {
                                    wu9Var.performHapticFeedback(0);
                                } catch (Exception unused) {
                                }
                                mr9Var.J3 = true;
                                break;
                            } else {
                                TL_iv.pageTableCell o = wu9Var.o(left, top);
                                if (o != null) {
                                    v06 v06Var = mr9Var.s4;
                                    if (v06Var != null) {
                                        mr9Var.s4 = null;
                                        v06Var.v();
                                    }
                                    mr9Var.i2(wu9Var);
                                    mr9Var.H0();
                                    mr9Var.requestDisallowInterceptTouchEvent(true);
                                    mr9Var.K3 = true;
                                    mr9Var.M3 = o;
                                    mr9Var.N3 = o;
                                    wu9Var.y(o, o);
                                    try {
                                        wu9Var.performHapticFeedback(0);
                                    } catch (Exception unused2) {
                                    }
                                    mr9Var.J3 = true;
                                    break;
                                } else {
                                    mr9Var.T4(mr9Var.G3);
                                    break;
                                }
                            }
                        } else if (view2 instanceof jv9) {
                            jv9 jv9Var = (jv9) view2;
                            bp9 bp9Var = jv9Var.h;
                            bp9 bp9Var2 = jv9Var.f;
                            LinearLayout linearLayout = jv9Var.b;
                            if (!jv9.k(bp9Var2, bp9Var2.getLeft() + linearLayout.getLeft(), bp9Var2.getTop() + linearLayout.getTop(), left, top)) {
                                if (bp9Var.getVisibility() == 0) {
                                    break;
                                }
                                mr9Var.T4(mr9Var.G3);
                                break;
                            }
                            mr9Var.J3 = true;
                            break;
                        } else {
                            if (view2 instanceof oo9) {
                                bp9 bp9Var3 = ((oo9) view2).d;
                                if (bp9Var3.length() == 0 && left >= bp9Var3.getLeft()) {
                                    if (left <= bp9Var3.getWidth() + bp9Var3.getLeft() && top >= bp9Var3.getTop()) {
                                        break;
                                    }
                                }
                            }
                            mr9Var.T4(mr9Var.G3);
                        }
                    }
                }
                break;
            case 3:
                ar9 ar9Var = mr9Var.w3;
                if (ar9Var != null && ar9Var.w()) {
                    for (int i2 = 0; i2 < mr9Var.getChildCount(); i2++) {
                        View childAt = mr9Var.getChildAt(i2);
                        if ((childAt instanceof jv9) || (childAt instanceof wu9) || (childAt instanceof ho9) || (childAt instanceof oo9)) {
                            childAt.invalidate();
                        }
                    }
                    ar9Var.v();
                    break;
                }
                break;
            case 4:
                mr9Var.r3(true);
                break;
            default:
                mr9Var.d3();
                break;
        }
    }
}
