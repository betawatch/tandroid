// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cv7 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new cv7());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        int i;
        fr6 fr6Var = (fr6) view;
        long j = v6fVar.y;
        fr6Var.setDelegate(new k12((nbf) v6fVar.H, j, (byte) 11));
        bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(j));
        fr6Var.c(O0, O0 != null ? O0.title : "", (O0 == null || (i = O0.participants_count) <= 0) ? fj6.M0(2131752247, null) : fj6.H(',', "Subscribers", i), z);
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.y == v6fVar2.y;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        fr6 fr6Var = new fr6(6, 2, uleVar, context, true);
        for (int i2 = 0; i2 < fr6Var.getChildCount(); i2++) {
            View childAt = fr6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && fj6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = nm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(fj6.a0 ? nm.M(2.7f) : -nm.M(2.7f));
                childAt.setBackground(yle.d0(yle.u0(yle.c6, uleVar), 1, -1));
            }
        }
        return fr6Var;
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.y == v6fVar2.y;
    }

    @Override // u6f
    public final boolean f() {
        return true;
    }
}
