// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class on5 extends wk6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ on5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // wk6
    public final void a(fzg fzgVar) {
        switch (this.g) {
            case 0:
                fzgVar.i(this);
                break;
            default:
                fzgVar.s(this);
                break;
        }
    }

    @Override // wk6
    public final String f() {
        byte b = this.g;
        String str = this.i;
        String str2 = this.h;
        switch (b) {
            case 0:
                return "destination=" + str2 + ", title=" + str;
            default:
                return "destination=" + str2 + ", title=" + str;
        }
    }
}
