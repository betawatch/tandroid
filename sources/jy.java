// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jy implements kh3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jy(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // kh3
    public final void a(wub wubVar, wub wubVar2, int i) {
        String.valueOf(this.a);
        q54 q54Var = i == 1 ? new q54((byte) 0) : new q54((byte) 3);
        sp6 sp6Var = (sp6) wubVar.f;
        while (sp6Var != null && sp6Var != wubVar2) {
            sp6 sp6Var2 = (sp6) sp6Var.f;
            q54Var.b(sp6Var);
            sp6Var = sp6Var2;
        }
        q54Var.g();
        sp6 sp6Var3 = (sp6) wubVar.f;
        q54Var.f = sp6Var3;
        if (sp6Var3 != null) {
            sp6Var3.e = q54Var;
        }
        q54Var.e = wubVar;
        wubVar.f = q54Var;
        sp6 sp6Var4 = (sp6) wubVar.b;
        q54Var.b = sp6Var4;
        if (((sp6) q54Var.f) == null) {
            sp6Var4.d = q54Var;
        }
    }

    @Override // kh3
    public final char b() {
        return this.a;
    }

    @Override // kh3
    public final int c() {
        return 1;
    }

    @Override // kh3
    public final int d(jh3 jh3Var, jh3 jh3Var2) {
        if (jh3Var.d || jh3Var2.c) {
            int i = jh3Var2.h;
            if (i % 3 != 0 && (jh3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (jh3Var.g < 2 || jh3Var2.g < 2) ? 1 : 2;
    }

    @Override // kh3
    public final char e() {
        return this.a;
    }

    public jy(char c) {
        this.a = c;
    }
}
