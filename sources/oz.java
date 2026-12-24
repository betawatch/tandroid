// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class oz implements el3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oz(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // el3
    public final void a(a5c a5cVar, a5c a5cVar2, int i) {
        String.valueOf(this.a);
        q94 q94Var = i == 1 ? new q94((byte) 0) : new q94((byte) 3);
        lw6 lw6Var = (lw6) a5cVar.f;
        while (lw6Var != null && lw6Var != a5cVar2) {
            lw6 lw6Var2 = (lw6) lw6Var.f;
            q94Var.b(lw6Var);
            lw6Var = lw6Var2;
        }
        q94Var.g();
        lw6 lw6Var3 = (lw6) a5cVar.f;
        q94Var.f = lw6Var3;
        if (lw6Var3 != null) {
            lw6Var3.e = q94Var;
        }
        q94Var.e = a5cVar;
        a5cVar.f = q94Var;
        lw6 lw6Var4 = (lw6) a5cVar.b;
        q94Var.b = lw6Var4;
        if (((lw6) q94Var.f) == null) {
            lw6Var4.d = q94Var;
        }
    }

    @Override // el3
    public final char b() {
        return this.a;
    }

    @Override // el3
    public final int c() {
        return 1;
    }

    @Override // el3
    public final int d(dl3 dl3Var, dl3 dl3Var2) {
        if (dl3Var.d || dl3Var2.c) {
            int i = dl3Var2.h;
            if (i % 3 != 0 && (dl3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (dl3Var.g < 2 || dl3Var2.g < 2) ? 1 : 2;
    }

    @Override // el3
    public final char e() {
        return this.a;
    }

    public oz(char c) {
        this.a = c;
    }
}
