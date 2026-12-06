// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hm3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ im3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm3(im3 im3Var, Context context) {
        super(context);
        this.b = im3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        im3 im3Var = this.b;
        int size = im3Var.N.size();
        int i5 = im3Var.r;
        boolean z = i5 == 0 && im3Var.h == 0 && qh7.s1(im3Var.G).T.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof vm0 ? ((vm0) view).g3 : 0;
        boolean z2 = im3Var.K;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((gm3) im3Var.N.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (ul.q.y - a.getCurrentActionBarHeight()) - ul.m;
            }
            if (im3Var.S.L) {
                i3 += ul.M(81.0f);
            }
        } else {
            if (size != 0 && (i7 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (ul.q.y - a.getCurrentActionBarHeight()) - ul.m;
                }
                int i8 = size2 - i6;
                int M = ul.M(fma.k1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((gm3) im3Var.N.get(i10)).a;
                    ArrayList arrayList = im3Var.N;
                    if (i11 == 0) {
                        if (((gm3) arrayList.get(i10)).f && !z2) {
                            i9 += ul.M(fma.k1 ? 86.0f : 91.0f);
                        }
                        i9 += M;
                    } else {
                        if (((gm3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += M;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = im3Var.d;
                if (arrayList2 != null) {
                    i12 = to9.w(52.0f, (im3Var.d.size() - 1) + (ul.M(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? M + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= ul.m;
                        if (!z2) {
                            if (!im3Var.T) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof tl3) {
                                    i4 = ((tl3) getParent()).B3;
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
                            i3 -= ul.m;
                            if (!z2) {
                                if (!im3Var.T) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof tl3) {
                                        i4 = ((tl3) getParent()).B3;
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
        if (im3Var.T) {
            i15 += ul.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
