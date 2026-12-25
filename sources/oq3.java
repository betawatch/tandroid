// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oq3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ pq3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq3(pq3 pq3Var, Context context) {
        super(context);
        this.b = pq3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        pq3 pq3Var = this.b;
        int size = pq3Var.Q.size();
        int i5 = pq3Var.r;
        boolean z = i5 == 0 && pq3Var.h == 0 && cq7.w1(pq3Var.J).W.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof ro0 ? ((ro0) view).i3 : 0;
        boolean z2 = pq3Var.N;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((nq3) pq3Var.Q.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (cn.q.y - a.getCurrentActionBarHeight()) - cn.m;
            }
            if (pq3Var.V.O) {
                i3 += cn.M(81.0f);
            }
        } else {
            if (size != 0 && (i7 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (cn.q.y - a.getCurrentActionBarHeight()) - cn.m;
                }
                int i8 = size2 - i6;
                int M = cn.M(xwa.l1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((nq3) pq3Var.Q.get(i10)).a;
                    ArrayList arrayList = pq3Var.Q;
                    if (i11 == 0) {
                        if (((nq3) arrayList.get(i10)).f && !z2) {
                            i9 += cn.M(xwa.l1 ? 86.0f : 91.0f);
                        }
                        i9 += M;
                    } else {
                        if (((nq3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += M;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = pq3Var.d;
                if (arrayList2 != null) {
                    i12 = hd9.v(52.0f, (pq3Var.d.size() - 1) + (cn.M(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? M + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= cn.m;
                        if (!z2) {
                            if (!pq3Var.W) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof aq3) {
                                    i4 = ((aq3) getParent()).D3;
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
                            i3 -= cn.m;
                            if (!z2) {
                                if (!pq3Var.W) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof aq3) {
                                        i4 = ((aq3) getParent()).D3;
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
        if (pq3Var.W) {
            i15 += cn.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
