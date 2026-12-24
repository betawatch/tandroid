// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class jqb extends mqb {
    public final mqb c;
    public final Object[][] d;
    public final mqb[] e;
    public final mqb f;

    public jqb(mqb mqbVar, Object[][] objArr, mqb[] mqbVarArr, mqb mqbVar2) {
        this.c = mqbVar;
        this.d = objArr;
        this.e = mqbVarArr;
        this.f = mqbVar2;
    }

    @Override // mqb
    public final Object c(r15 r15Var) {
        Object c = this.c.c(r15Var);
        if (c != null) {
            int i = 0;
            while (true) {
                Object[][] objArr = this.d;
                if (i >= objArr.length) {
                    break;
                }
                for (Object obj : objArr[i]) {
                    if (mqb.b(c, obj)) {
                        return this.e[i].c(r15Var);
                    }
                }
                i++;
            }
        }
        return this.f.c(r15Var);
    }
}
