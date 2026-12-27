// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rvb implements vk3 {
    @Override // vk3
    public final void a(wmd wmdVar, wmd wmdVar2, int i) {
        qvb qvbVar = new qvb();
        cw6 cw6Var = (cw6) wmdVar.f;
        while (cw6Var != null && cw6Var != wmdVar2) {
            cw6 cw6Var2 = (cw6) cw6Var.f;
            qvbVar.b(cw6Var);
            cw6Var = cw6Var2;
        }
        qvbVar.g();
        cw6 cw6Var3 = (cw6) wmdVar.f;
        qvbVar.f = cw6Var3;
        if (cw6Var3 != null) {
            cw6Var3.e = qvbVar;
        }
        qvbVar.e = wmdVar;
        wmdVar.f = qvbVar;
        cw6 cw6Var4 = (cw6) wmdVar.b;
        qvbVar.b = cw6Var4;
        if (((cw6) qvbVar.f) == null) {
            cw6Var4.d = qvbVar;
        }
    }

    @Override // vk3
    public final char b() {
        return '~';
    }

    @Override // vk3
    public final int c() {
        return 2;
    }

    @Override // vk3
    public final int d(uk3 uk3Var, uk3 uk3Var2) {
        return (uk3Var.g < 2 || uk3Var2.g < 2) ? 0 : 2;
    }

    @Override // vk3
    public final char e() {
        return '~';
    }
}
