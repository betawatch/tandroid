// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh3 implements ag7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk3 b;

    public /* synthetic */ hh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override // ag7
    public final void a(int i) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.Z1 = i != 0;
                rd7.h1().edit().putBoolean("askAboutContacts", dk3Var.Z1).apply();
                dk3Var.J2(false);
                break;
            default:
                dk3Var.Z1 = i != 0;
                rd7.h1().edit().putBoolean("askAboutContacts", dk3Var.Z1).commit();
                dk3Var.J2(false);
                break;
        }
    }
}
