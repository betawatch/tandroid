// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class m32 implements fw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // fw3
    public final void a(sza szaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                p32 p32Var = (p32) obj;
                p32Var.w = null;
                if (!z) {
                    p32Var.f = f3;
                    p32Var.c();
                    break;
                } else {
                    p32Var.h = f3;
                    break;
                }
            case 1:
                c1a c1aVar = (c1a) obj;
                d1a d1aVar = c1aVar.S;
                if (d1aVar.o0 == szaVar) {
                    d1aVar.o0 = null;
                    if (!z) {
                        c1aVar.k(f3);
                        break;
                    }
                }
                break;
            default:
                rlb rlbVar = (rlb) obj;
                if (!z) {
                    rlbVar.Q0.setTranslationY(f3);
                    rlbVar.Q0.O = false;
                    rlbVar.s2 = null;
                    rlbVar.t2 = null;
                    break;
                }
                break;
        }
    }
}
