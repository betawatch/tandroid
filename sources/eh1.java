// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class eh1 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new eh1());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        fh1 fh1Var = (fh1) view;
        CharSequence charSequence = zefVar.m;
        CharSequence charSequence2 = zefVar.n;
        fh1Var.setText(charSequence);
        fh1Var.r.setText(charSequence2);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new fh1(context, aveVar);
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
