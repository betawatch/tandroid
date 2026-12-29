// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk3 implements vm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;

    public /* synthetic */ bk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override // vm7
    public final void a(int i) {
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3Var.Z1 = i != 0;
                mk7.h1().edit().putBoolean("askAboutContacts", an3Var.Z1).apply();
                an3Var.J2(false);
                break;
            default:
                an3Var.Z1 = i != 0;
                mk7.h1().edit().putBoolean("askAboutContacts", an3Var.Z1).commit();
                an3Var.J2(false);
                break;
        }
    }
}
