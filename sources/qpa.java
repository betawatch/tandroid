// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qpa extends ajb implements vu4 {
    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new qpa(2, hx2Var);
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        qpa qpaVar = (qpa) create((uo4) obj, (hx2) obj2);
        fgf fgfVar = fgf.a;
        qpaVar.invokeSuspend(fgfVar);
        return fgfVar;
    }
}
