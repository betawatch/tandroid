// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lp3 extends FrameLayout {
    public boolean a;
    public final /* synthetic */ mp3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp3(mp3 mp3Var, Context context) {
        super(context);
        this.b = mp3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        mp3 mp3Var = this.b;
        int size = mp3Var.Q.size();
        int i5 = mp3Var.r;
        boolean z = i5 == 0 && mp3Var.h == 0 && ep7.s1(mp3Var.J).W.f(2305843009213693953L) != null;
        View view = (View) getParent();
        int i6 = view instanceof sn0 ? ((sn0) view).j3 : 0;
        boolean z2 = mp3Var.N;
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        int i7 = paddingTop - i6;
        if (i5 == 1 && size == 1 && ((kp3) mp3Var.Q.get(0)).a == 19) {
            i3 = View.MeasureSpec.getSize(i2);
            if (i3 == 0) {
                i3 = view.getMeasuredHeight();
            }
            if (i3 == 0) {
                i3 = (cm.q.y - a.getCurrentActionBarHeight()) - cm.m;
            }
            if (mp3Var.V.O) {
                i3 += cm.M(81.0f);
            }
        } else {
            if (size != 0 && (i7 != 0 || z)) {
                int size2 = View.MeasureSpec.getSize(i2);
                if (size2 == 0) {
                    size2 = view.getMeasuredHeight();
                }
                if (size2 == 0) {
                    size2 = (cm.q.y - a.getCurrentActionBarHeight()) - cm.m;
                }
                int i8 = size2 - i6;
                int M = cm.M(hwa.l1 ? 76.0f : 70.0f);
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    int i11 = ((kp3) mp3Var.Q.get(i10)).a;
                    ArrayList arrayList = mp3Var.Q;
                    if (i11 == 0) {
                        if (((kp3) arrayList.get(i10)).f && !z2) {
                            i9 += cm.M(hwa.l1 ? 86.0f : 91.0f);
                        }
                        i9 += M;
                    } else {
                        if (((kp3) arrayList.get(i10)).a != 1) {
                        }
                        i9 += M;
                    }
                }
                int i12 = (size - 1) + i9;
                ArrayList arrayList2 = mp3Var.d;
                if (arrayList2 != null) {
                    i12 = le9.w(52.0f, (mp3Var.d.size() - 1) + (cm.M(58.0f) * arrayList2.size()), i12);
                }
                int i13 = z ? M + 1 : 0;
                if (i12 < i8) {
                    i3 = ((i8 - i12) + i13) - paddingBottom;
                    if (i7 != 0) {
                        i3 -= cm.m;
                        if (!z2) {
                            if (!mp3Var.W) {
                                i3 -= a.getCurrentActionBarHeight();
                                if (getParent() instanceof xo3) {
                                    i4 = ((xo3) getParent()).E3;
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
                            i3 -= cm.m;
                            if (!z2) {
                                if (!mp3Var.W) {
                                    i3 -= a.getCurrentActionBarHeight();
                                    if (getParent() instanceof xo3) {
                                        i4 = ((xo3) getParent()).E3;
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
        if (mp3Var.W) {
            i15 += cm.M(1000.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i15, TLObject.FLAG_30));
    }
}
