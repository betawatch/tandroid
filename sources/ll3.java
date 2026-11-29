// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ll3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ ml3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll3(ml3 ml3Var, Context context) {
        super(context);
        this.b = ml3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ml3 ml3Var = this.b;
        int size = ml3Var.N.size();
        int i5 = ml3Var.r;
        boolean z = i5 == 0 && ml3Var.h == 0 && ye7.t1(ml3Var.G).R.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof sm0 ? ((sm0) view).f3 : 0;
        boolean z2 = ml3Var.K;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((kl3) ml3Var.N.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (hm.q.y - a.getCurrentActionBarHeight()) - hm.m;
            }
            if (ml3Var.S.L) {
                i3 += hm.L(81.0f);
            }
        } else {
            if (size != 0 && (i7 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (hm.q.y - a.getCurrentActionBarHeight()) - hm.m;
                }
                int i8 = size2 - i6;
                int L = hm.L(rha.l1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((kl3) ml3Var.N.get(i10)).a;
                    ArrayList arrayList = ml3Var.N;
                    if (i11 == 0) {
                        if (((kl3) arrayList.get(i10)).f && !z2) {
                            i9 += hm.L(rha.l1 ? 86.0f : 91.0f);
                        }
                        i9 += L;
                    } else {
                        if (((kl3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += L;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = ml3Var.d;
                if (arrayList2 != null) {
                    i12 = mk9.w(52.0f, (ml3Var.d.size() - 1) + (hm.L(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? L + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= hm.m;
                        if (!z2) {
                            if (!ml3Var.T) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof xk3) {
                                    i4 = ((xk3) getParent()).A3;
                                    i3 -= i4;
                                }
                            }
                        }
                        i3 -= i7;
                    }
                } else {
                    int i14 = i12 - i8;
                    if (i14 < i13) {
                        i3 = (i13 - i14) - paddingBottom;
                        if (i7 != 0) {
                            i3 -= hm.m;
                            if (!z2) {
                                if (!ml3Var.T) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof xk3) {
                                        i4 = ((xk3) getParent()).A3;
                                        i3 -= i4;
                                    }
                                }
                            }
                            i3 -= i7;
                        }
                    }
                }
            }
            i3 = 0;
        }
        int i15 = i3 >= 0 ? i3 : 0;
        if (ml3Var.T) {
            i15 += hm.L(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
