// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k5b extends yef {
    public static final /* synthetic */ int c = 0;
    public iq2 b;

    static {
        yef.h(new k5b());
    }

    @Override // yef
    public final void a(a89 a89Var, View view, zef zefVar) {
        ((bha) view).l(zefVar != null && zefVar.h, false);
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        bha bhaVar = (bha) view;
        bhaVar.k(zefVar.w, (n57) zefVar.H, false);
        bhaVar.j(zefVar.e, false);
        bhaVar.l(zefVar.h, false);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        if (this.b == null) {
            this.b = new iq2(context, aveVar);
        }
        bha bhaVar = new bha(context, this.b, i);
        bhaVar.A0 = true;
        bhaVar.h0 = true;
        return bhaVar;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.r == zefVar2.r && zefVar.e == zefVar2.e && zefVar.C == zefVar2.C;
    }
}
