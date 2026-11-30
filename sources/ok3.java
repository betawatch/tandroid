// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ok3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ pk3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok3(pk3 pk3Var, Context context) {
        super(context);
        this.b = pk3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        pk3 pk3Var = this.b;
        int size = pk3Var.N.size();
        int i5 = pk3Var.r;
        boolean z = i5 == 0 && pk3Var.h == 0 && ce7.s1(pk3Var.G).R.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof sl0 ? ((sl0) view).f3 : 0;
        boolean z2 = pk3Var.K;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((nk3) pk3Var.N.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (gl.q.y - a.getCurrentActionBarHeight()) - gl.m;
            }
            if (pk3Var.S.L) {
                i3 += gl.M(81.0f);
            }
        } else {
            if (size != 0 && (i7 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (gl.q.y - a.getCurrentActionBarHeight()) - gl.m;
                }
                int i8 = size2 - i6;
                int M = gl.M(kha.l1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((nk3) pk3Var.N.get(i10)).a;
                    ArrayList arrayList = pk3Var.N;
                    if (i11 == 0) {
                        if (((nk3) arrayList.get(i10)).f && !z2) {
                            i9 += gl.M(kha.l1 ? 86.0f : 91.0f);
                        }
                        i9 += M;
                    } else {
                        if (((nk3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += M;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = pk3Var.d;
                if (arrayList2 != null) {
                    i12 = ck9.w(52.0f, (pk3Var.d.size() - 1) + (gl.M(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? M + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= gl.m;
                        if (!z2) {
                            if (!pk3Var.T) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof zj3) {
                                    i4 = ((zj3) getParent()).A3;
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
                            i3 -= gl.m;
                            if (!z2) {
                                if (!pk3Var.T) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof zj3) {
                                        i4 = ((zj3) getParent()).A3;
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
        if (pk3Var.T) {
            i15 += gl.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
