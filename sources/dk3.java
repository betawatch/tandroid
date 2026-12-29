// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk3 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;

    public /* synthetic */ dk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.T1 = (Long) obj;
                an3Var.y5();
                break;
            default:
                an3Var.y4((osb) obj);
                break;
        }
    }
}
