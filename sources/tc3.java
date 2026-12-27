// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tc3 extends uyb implements l15 {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc3(kd3 kd3Var, o13 o13Var) {
        super(3, o13Var);
        this.c = kd3Var;
    }

    @Override // l15
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fce fceVar = fce.a;
        switch (b) {
            case 0:
                return new tc3((kd3) this.c, (o13) obj3).invokeSuspend(fceVar);
            default:
                ((Boolean) obj2).getClass();
                tc3 tc3Var = new tc3(3, (o13) obj3);
                tc3Var.c = (wk4) obj;
                return tc3Var.invokeSuspend(fceVar);
        }
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        k23 k23Var = k23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    c4h.b(obj);
                    kd3 kd3Var = (kd3) this.c;
                    this.b = true;
                    if (kd3Var.b(this) == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (!z) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                return fce.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        c4h.b(obj);
                        return obj;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c4h.b(obj);
                wk4 wk4Var = (wk4) this.c;
                this.b = true;
                wk4Var.getClass();
                Object a = wk4.a(wk4Var, this);
                return a == k23Var ? k23Var : a;
        }
    }

    public /* synthetic */ tc3(int i, o13 o13Var) {
        super(i, o13Var);
    }
}
