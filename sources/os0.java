// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class os0 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new os0());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ps0 ps0Var = (ps0) view;
        ybf ybfVar = (ybf) zefVar.H;
        ps0Var.a.setText(ybfVar.b);
        ps0Var.b.setText(ybfVar.c);
        if (ps0Var.c != z) {
            ps0Var.invalidate();
        }
        ps0Var.c = z;
        ps0Var.setWillNotDraw(!z);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new ps0(context);
    }
}
