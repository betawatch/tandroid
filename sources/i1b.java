// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i1b extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new i1b());
    }

    @Override // yef
    public final void a(a89 a89Var, View view, zef zefVar) {
        j1b j1bVar = (j1b) view;
        boolean z = false;
        j1bVar.b(zefVar != null && zefVar.e, true);
        if ((a89Var instanceof ogf) && ((ogf) a89Var).n3) {
            z = true;
        }
        j1bVar.c(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // yef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        int i = jgfVar.f;
        j1b j1bVar = (j1b) view;
        jpd jpdVar = (jpd) zefVar.H;
        boolean z2 = false;
        j1bVar.d(jpdVar, z, false);
        j1bVar.b(zefVar.e, false);
        j1bVar.c(ogfVar.n3);
        j1bVar.setOnOptionsClick(zefVar.E);
        j1bVar.H.setOnClickListener(zefVar.F);
        j1bVar.I.setOnClickListener(zefVar.F);
        j1bVar.J.setOnClickListener(zefVar.F);
        uzc uzcVar = jpdVar.set;
        if (uzcVar == null || !uzcVar.emojis) {
            return;
        }
        int i2 = 1;
        boolean E0 = ut6.e0(i).E0(jpdVar.set.id, true);
        boolean p = yhf.h(i).p();
        boolean z3 = !p;
        if (!p) {
            for (int i3 = 0; i3 < jpdVar.documents.size(); i3++) {
                if (n57.A3(jpdVar.documents.get(i3))) {
                }
            }
            if (z2) {
                i2 = E0 ? 4 : 3;
            } else if (E0 && !jpdVar.set.official) {
                i2 = 2;
            }
            j1bVar.e(i2);
        }
        z2 = z3;
        if (z2) {
        }
        j1bVar.e(i2);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        j1b j1bVar = new j1b(context, 1);
        if (a89Var instanceof ogf) {
            j1bVar.setOnReorderButtonTouchListener(new h8((ogf) a89Var, j1bVar, (byte) 7));
        }
        return j1bVar;
    }
}
