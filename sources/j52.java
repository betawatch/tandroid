// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j52 implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j52(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // fz3
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                m52 m52Var = (m52) obj;
                m52Var.w = null;
                if (!z) {
                    m52Var.f = f3;
                    m52Var.c();
                    break;
                } else {
                    m52Var.h = f3;
                    break;
                }
            case 1:
                x8a x8aVar = (x8a) obj;
                y8a y8aVar = x8aVar.S;
                if (y8aVar.o0 == z8bVar) {
                    y8aVar.o0 = null;
                    if (!z) {
                        x8aVar.k(f3);
                        break;
                    }
                }
                break;
            default:
                lvb lvbVar = (lvb) obj;
                if (!z) {
                    lvbVar.Q0.setTranslationY(f3);
                    lvbVar.Q0.O = false;
                    lvbVar.s2 = null;
                    lvbVar.t2 = null;
                    break;
                }
                break;
        }
    }
}
