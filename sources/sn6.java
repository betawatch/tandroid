// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class sn6 extends ime {
    public static final yn2 d = new yn2((byte) 22);
    public final p6b b = new p6b();
    public boolean c = false;

    @Override // ime
    public final void b() {
        p6b p6bVar = this.b;
        int i = p6bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            rn6 rn6Var = (rn6) p6bVar.b[i2];
            kef kefVar = rn6Var.l;
            kefVar.b();
            kefVar.c = true;
            g61 g61Var = rn6Var.n;
            if (g61Var != null) {
                rn6Var.h(g61Var);
            }
            rn6 rn6Var2 = kefVar.a;
            if (rn6Var2 == null) {
                ujd.b("No listener register");
                return;
            }
            if (rn6Var2 != rn6Var) {
                no6.j("Attempting to unregister the wrong listener");
                return;
            }
            kefVar.a = null;
            kefVar.d = true;
            kefVar.b = false;
            kefVar.c = false;
            kefVar.e = false;
        }
        int i3 = p6bVar.c;
        Object[] objArr = p6bVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        p6bVar.c = 0;
    }
}
