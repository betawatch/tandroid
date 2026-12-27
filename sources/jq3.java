// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jq3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ kq3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq3(kq3 kq3Var, Context context) {
        super(context);
        this.b = kq3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        kq3 kq3Var = this.b;
        int size = kq3Var.Q.size();
        int i5 = kq3Var.r;
        boolean z = i5 == 0 && kq3Var.h == 0 && kq7.w1(kq3Var.J).W.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof oo0 ? ((oo0) view).i3 : 0;
        boolean z2 = kq3Var.N;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((iq3) kq3Var.Q.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (an.q.y - a.getCurrentActionBarHeight()) - an.m;
            }
            if (kq3Var.V.O) {
                i3 += an.M(81.0f);
            }
        } else {
            if (size != 0 && (i7 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (an.q.y - a.getCurrentActionBarHeight()) - an.m;
                }
                int i8 = size2 - i6;
                int M = an.M(pxa.l1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((iq3) kq3Var.Q.get(i10)).a;
                    ArrayList arrayList = kq3Var.Q;
                    if (i11 == 0) {
                        if (((iq3) arrayList.get(i10)).f && !z2) {
                            i9 += an.M(pxa.l1 ? 86.0f : 91.0f);
                        }
                        i9 += M;
                    } else {
                        if (((iq3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += M;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = kq3Var.d;
                if (arrayList2 != null) {
                    i12 = de9.v(52.0f, (kq3Var.d.size() - 1) + (an.M(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? M + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= an.m;
                        if (!z2) {
                            if (!kq3Var.W) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof vp3) {
                                    i4 = ((vp3) getParent()).D3;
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
                            i3 -= an.m;
                            if (!z2) {
                                if (!kq3Var.W) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof vp3) {
                                        i4 = ((vp3) getParent()).D3;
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
        if (kq3Var.W) {
            i15 += an.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
