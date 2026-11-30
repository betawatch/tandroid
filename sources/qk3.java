// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qk3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ rk3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk3(rk3 rk3Var, Context context) {
        super(context);
        this.b = rk3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        rk3 rk3Var = this.b;
        int size = rk3Var.N.size();
        int i5 = rk3Var.r;
        boolean z = i5 == 0 && rk3Var.h == 0 && ef7.s1(rk3Var.G).R.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof sl0 ? ((sl0) view).f3 : 0;
        boolean z2 = rk3Var.K;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((pk3) rk3Var.N.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (hl.q.y - a.getCurrentActionBarHeight()) - hl.m;
            }
            if (rk3Var.S.L) {
                i3 += hl.M(81.0f);
            }
        } else {
            if (size != 0 && (i7 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (hl.q.y - a.getCurrentActionBarHeight()) - hl.m;
                }
                int i8 = size2 - i6;
                int M = hl.M(qia.l1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((pk3) rk3Var.N.get(i10)).a;
                    ArrayList arrayList = rk3Var.N;
                    if (i11 == 0) {
                        if (((pk3) arrayList.get(i10)).f && !z2) {
                            i9 += hl.M(qia.l1 ? 86.0f : 91.0f);
                        }
                        i9 += M;
                    } else {
                        if (((pk3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += M;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = rk3Var.d;
                if (arrayList2 != null) {
                    i12 = jl9.v(52.0f, (rk3Var.d.size() - 1) + (hl.M(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? M + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= hl.m;
                        if (!z2) {
                            if (!rk3Var.T) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof ck3) {
                                    i4 = ((ck3) getParent()).A3;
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
                            i3 -= hl.m;
                            if (!z2) {
                                if (!rk3Var.T) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof ck3) {
                                        i4 = ((ck3) getParent()).A3;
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
        if (rk3Var.T) {
            i15 += hl.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
