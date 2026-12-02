// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class dp5 extends em6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ dp5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // em6
    public final void a(cwd cwdVar) {
        switch (this.g) {
            case 0:
                cwdVar.i(this);
                break;
            default:
                cwdVar.s(this);
                break;
        }
    }

    @Override // em6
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
