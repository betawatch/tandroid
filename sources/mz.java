// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mz implements vk3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mz(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // vk3
    public final void a(wmd wmdVar, wmd wmdVar2, int i) {
        String.valueOf(this.a);
        j94 j94Var = i == 1 ? new j94((byte) 0) : new j94((byte) 3);
        cw6 cw6Var = (cw6) wmdVar.f;
        while (cw6Var != null && cw6Var != wmdVar2) {
            cw6 cw6Var2 = (cw6) cw6Var.f;
            j94Var.b(cw6Var);
            cw6Var = cw6Var2;
        }
        j94Var.g();
        cw6 cw6Var3 = (cw6) wmdVar.f;
        j94Var.f = cw6Var3;
        if (cw6Var3 != null) {
            cw6Var3.e = j94Var;
        }
        j94Var.e = wmdVar;
        wmdVar.f = j94Var;
        cw6 cw6Var4 = (cw6) wmdVar.b;
        j94Var.b = cw6Var4;
        if (((cw6) j94Var.f) == null) {
            cw6Var4.d = j94Var;
        }
    }

    @Override // vk3
    public final char b() {
        return this.a;
    }

    @Override // vk3
    public final int c() {
        return 1;
    }

    @Override // vk3
    public final int d(uk3 uk3Var, uk3 uk3Var2) {
        if (uk3Var.d || uk3Var2.c) {
            int i = uk3Var2.h;
            if (i % 3 != 0 && (uk3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (uk3Var.g < 2 || uk3Var2.g < 2) ? 1 : 2;
    }

    @Override // vk3
    public final char e() {
        return this.a;
    }

    public mz(char c) {
        this.a = c;
    }
}
