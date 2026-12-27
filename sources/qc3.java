// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qc3 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qc3(Object obj, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.c = obj;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new qc3((kd3) obj2, o13Var, (byte) 0);
            default:
                return new qc3((t76) obj2, o13Var, (byte) 1);
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        switch (b) {
            case 0:
                return ((qc3) create((cv4) obj, (o13) obj2)).invokeSuspend(fceVar);
            default:
                return ((qc3) create((j23) obj, (o13) obj2)).invokeSuspend(fceVar);
        }
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        k23 k23Var = k23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (!z) {
                    c4h.b(obj);
                    this.b = true;
                    if (((kd3) obj2).e(this) == k23Var) {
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
                if (!z2) {
                    c4h.b(obj);
                    bv4 data = ((t76) obj2).c.a.getData();
                    this.b = true;
                    obj = htg.b(data, this);
                    if (obj == k23Var) {
                        return k23Var;
                    }
                } else {
                    if (!z2) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                yw7 yw7Var = (yw7) obj;
                return yw7Var != null ? yw7Var.a() : s94.a;
        }
    }
}
