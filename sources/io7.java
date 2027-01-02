// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class io7 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new io7());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        int i;
        il6 il6Var = (il6) view;
        long j = zefVar.y;
        il6Var.setDelegate(new tz1((qjf) zefVar.H, j, (byte) 11));
        jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(j));
        il6Var.c(O0, O0 != null ? O0.title : "", (O0 == null || (i = O0.participants_count) <= 0) ? md6.M0(2131752247, null) : md6.H(',', "Subscribers", i), z);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.y == zefVar2.y;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        il6 il6Var = new il6(6, 2, aveVar, context, true);
        for (int i2 = 0; i2 < il6Var.getChildCount(); i2++) {
            View childAt = il6Var.getChildAt(i2);
            if ((childAt instanceof ImageView) && md6.M0(2131754735, null).contentEquals(String.valueOf(childAt.getContentDescription()))) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = pm.M(50.0f);
                childAt.setLayoutParams(layoutParams);
                childAt.setTranslationX(md6.a0 ? pm.M(2.7f) : -pm.M(2.7f));
                childAt.setBackground(eve.d0(eve.u0(eve.c6, aveVar), 1, -1));
            }
        }
        return il6Var;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.y == zefVar2.y;
    }

    @Override // yef
    public final boolean f() {
        return true;
    }
}
