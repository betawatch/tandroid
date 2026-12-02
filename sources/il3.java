// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class il3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ jl3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il3(jl3 jl3Var, Context context) {
        super(context);
        this.b = jl3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        jl3 jl3Var = this.b;
        int size = jl3Var.N.size();
        int i5 = jl3Var.r;
        boolean z = i5 == 0 && jl3Var.h == 0 && fg7.s1(jl3Var.G).R.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof dm0 ? ((dm0) view).f3 : 0;
        boolean z2 = jl3Var.K;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((hl3) jl3Var.N.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (gl.q.y - a.getCurrentActionBarHeight()) - gl.m;
            }
            if (jl3Var.S.L) {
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
                int M = gl.M(wja.l1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((hl3) jl3Var.N.get(i10)).a;
                    ArrayList arrayList = jl3Var.N;
                    if (i11 == 0) {
                        if (((hl3) arrayList.get(i10)).f && !z2) {
                            i9 += gl.M(wja.l1 ? 86.0f : 91.0f);
                        }
                        i9 += M;
                    } else {
                        if (((hl3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += M;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = jl3Var.d;
                if (arrayList2 != null) {
                    i12 = nm9.v(52.0f, (jl3Var.d.size() - 1) + (gl.M(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? M + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= gl.m;
                        if (!z2) {
                            if (!jl3Var.T) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof uk3) {
                                    i4 = ((uk3) getParent()).A3;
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
                                if (!jl3Var.T) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof uk3) {
                                        i4 = ((uk3) getParent()).A3;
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
        if (jl3Var.T) {
            i15 += gl.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
