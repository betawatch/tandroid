// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class by1 implements qk, te {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ by1(ey1 ey1Var, View view, Object obj, String str, Object obj2, vp6 vp6Var, boolean z) {
        this.c = ey1Var;
        this.d = view;
        this.e = obj;
        this.a = str;
        this.f = obj2;
        this.h = vp6Var;
        this.b = z;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        nf2 nf2Var = (nf2) this.c;
        w8d w8dVar = (w8d) this.d;
        TLObject tLObject = (TLObject) this.e;
        klb klbVar = (klb) this.f;
        mlb mlbVar = (mlb) this.h;
        nf2Var.getClass();
        nf2Var.F0(w8dVar.id, tLObject, klbVar, mlbVar, this.a, this.b, nf2Var.h1 == 1 ? 0 : 1, false);
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        ((ey1) this.c).c((View) this.d, this.e, this.a, this.f, z, i, i2, (vp6) this.h, this.b);
    }

    public /* synthetic */ by1(nf2 nf2Var, w8d w8dVar, TLObject tLObject, klb klbVar, mlb mlbVar, String str, boolean z) {
        this.c = nf2Var;
        this.d = w8dVar;
        this.e = tLObject;
        this.f = klbVar;
        this.h = mlbVar;
        this.a = str;
        this.b = z;
    }
}
