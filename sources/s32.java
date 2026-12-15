// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s32 implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s32(Object obj, float f, byte b) {
        this.a = b;
        this.c = obj;
        this.b = f;
    }

    @Override // qv3
    public final void a(nza nzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        float f3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                v32 v32Var = (v32) obj;
                v32Var.w = null;
                if (!z) {
                    v32Var.f = f3;
                    v32Var.c();
                    break;
                } else {
                    v32Var.h = f3;
                    break;
                }
            case 1:
                c0a c0aVar = (c0a) obj;
                d0a d0aVar = c0aVar.P;
                if (d0aVar.l0 == nzaVar) {
                    d0aVar.l0 = null;
                    if (!z) {
                        c0aVar.k(f3);
                        break;
                    }
                }
                break;
            default:
                xlb xlbVar = (xlb) obj;
                if (!z) {
                    xlbVar.N0.setTranslationY(f3);
                    xlbVar.N0.L = false;
                    xlbVar.p2 = null;
                    xlbVar.q2 = null;
                    break;
                }
                break;
        }
    }
}
