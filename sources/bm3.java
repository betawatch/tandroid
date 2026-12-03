// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bm3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ cm3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm3(cm3 cm3Var, Context context) {
        super(context);
        this.b = cm3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        cm3 cm3Var = this.b;
        int size = cm3Var.N.size();
        int i5 = cm3Var.r;
        boolean z = i5 == 0 && cm3Var.h == 0 && yg7.s1(cm3Var.G).R.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof pm0 ? ((pm0) view).f3 : 0;
        boolean z2 = cm3Var.K;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((am3) cm3Var.N.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (ol.q.y - a.getCurrentActionBarHeight()) - ol.m;
            }
            if (cm3Var.S.L) {
                i3 += ol.M(81.0f);
            }
        } else {
            if (size != 0 && (i7 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (ol.q.y - a.getCurrentActionBarHeight()) - ol.m;
                }
                int i8 = size2 - i6;
                int M = ol.M(lka.k1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((am3) cm3Var.N.get(i10)).a;
                    ArrayList arrayList = cm3Var.N;
                    if (i11 == 0) {
                        if (((am3) arrayList.get(i10)).f && !z2) {
                            i9 += ol.M(lka.k1 ? 86.0f : 91.0f);
                        }
                        i9 += M;
                    } else {
                        if (((am3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += M;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = cm3Var.d;
                if (arrayList2 != null) {
                    i12 = cn9.w(52.0f, (cm3Var.d.size() - 1) + (ol.M(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? M + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= ol.m;
                        if (!z2) {
                            if (!cm3Var.T) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof nl3) {
                                    i4 = ((nl3) getParent()).A3;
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
                            i3 -= ol.m;
                            if (!z2) {
                                if (!cm3Var.T) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof nl3) {
                                        i4 = ((nl3) getParent()).A3;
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
        if (cm3Var.T) {
            i15 += ol.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
