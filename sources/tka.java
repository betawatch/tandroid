// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tka extends sdb implements bt4 {
    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new tka(2, iw2Var);
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        tka tkaVar = (tka) create((an4) obj, (iw2) obj2);
        egf egfVar = egf.a;
        tkaVar.invokeSuspend(egfVar);
        return egfVar;
    }
}
