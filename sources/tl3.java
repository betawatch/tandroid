// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tl3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ ul3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl3(ul3 ul3Var, Context context) {
        super(context);
        this.b = ul3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ul3 ul3Var = this.b;
        int size = ul3Var.Q.size();
        int i5 = ul3Var.r;
        boolean z = i5 == 0 && ul3Var.h == 0 && gg7.w1(ul3Var.J).W.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof mn0 ? ((mn0) view).i3 : 0;
        boolean z2 = ul3Var.N;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((sl3) ul3Var.Q.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (pm.q.y - a.getCurrentActionBarHeight()) - pm.m;
            }
            if (ul3Var.V.O) {
                i3 += pm.M(81.0f);
            }
        } else {
            if (size != 0 && (i7 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (pm.q.y - a.getCurrentActionBarHeight()) - pm.m;
                }
                int i8 = size2 - i6;
                int M = pm.M(oia.l1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((sl3) ul3Var.Q.get(i10)).a;
                    ArrayList arrayList = ul3Var.Q;
                    if (i11 == 0) {
                        if (((sl3) arrayList.get(i10)).f && !z2) {
                            i9 += pm.M(oia.l1 ? 86.0f : 91.0f);
                        }
                        i9 += M;
                    } else {
                        if (((sl3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += M;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = ul3Var.d;
                if (arrayList2 != null) {
                    i12 = dd8.v(52.0f, (ul3Var.d.size() - 1) + (pm.M(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? M + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= pm.m;
                        if (!z2) {
                            if (!ul3Var.W) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof fl3) {
                                    i4 = ((fl3) getParent()).D3;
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
                            i3 -= pm.m;
                            if (!z2) {
                                if (!ul3Var.W) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof fl3) {
                                        i4 = ((fl3) getParent()).D3;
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
        if (ul3Var.W) {
            i15 += pm.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
