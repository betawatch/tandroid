// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nua extends dob implements kx4 {
    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new nua(2, uy2Var);
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        nua nuaVar = (nua) create((fr4) obj, (uy2) obj2);
        j4f j4fVar = j4f.a;
        nuaVar.invokeSuspend(j4fVar);
        return j4fVar;
    }
}
