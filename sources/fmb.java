// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class fmb implements a31 {
    public final float[] a = new float[2];
    public final /* synthetic */ gmb b;

    public fmb(gmb gmbVar) {
        this.b = gmbVar;
    }

    @Override // a31
    public final boolean a() {
        return true;
    }

    @Override // a31
    public final boolean d() {
        return true;
    }

    @Override // a31
    public final int e(int i) {
        smb smbVar = this.b.j0;
        hf8 w = smbVar.w();
        if (w == null) {
            return 0;
        }
        ne8 ne8Var = w.D0;
        gmb gmbVar = smbVar.s;
        float[] fArr = this.a;
        bm.s1(ne8Var, gmbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + ne8Var.getMeasuredHeight()));
    }

    @Override // a31
    public final boolean f(int i) {
        return false;
    }

    @Override // a31
    public final int h(int i) {
        return 0;
    }

    @Override // a31
    public final void b(float f) {
    }

    @Override // a31
    public final void c(e41 e41Var) {
    }

    @Override // a31
    public final void g(e41 e41Var) {
    }
}
