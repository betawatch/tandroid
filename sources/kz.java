// default package

import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kz extends jag {
    public final /* synthetic */ sz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz(sz szVar, pz pzVar) {
        super(pzVar);
        this.g = szVar;
    }

    @Override // jag
    public final void b(xag xagVar) {
        if ((xagVar.a.c() & 8) != 0) {
            sz szVar = this.g;
            szVar.X = false;
            szVar.b.removeCallbacks(szVar.Y);
        }
        super.b(xagVar);
    }

    @Override // jag
    public final void c(xag xagVar) {
        sz szVar = this.g;
        iz izVar = szVar.Y;
        pz pzVar = szVar.b;
        if (Build.VERSION.SDK_INT < 30 || (xagVar.a.c() & 8) == 0) {
            return;
        }
        szVar.X = true;
        pzVar.removeCallbacks(izVar);
        pzVar.postDelayed(izVar, 150L);
    }

    @Override // jag
    public final lq8 e(xag xagVar, lq8 lq8Var) {
        if ((xagVar.a.c() & 8) != 0) {
            sz szVar = this.g;
            szVar.X = false;
            szVar.b.removeCallbacks(szVar.Y);
        }
        super.e(xagVar, lq8Var);
        return lq8Var;
    }
}
