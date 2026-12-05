// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hka extends lp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ fla d;

    public /* synthetic */ hka(fla flaVar, byte b) {
        this.c = b;
        this.d = flaVar;
    }

    @Override // lp
    public final int i(int i) {
        byte b = this.c;
        fla flaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return flaVar.y1.J;
                }
                return 1;
            case 1:
                cla claVar = flaVar.D1;
                return (i == claVar.x || i == claVar.y || i == claVar.E || i == claVar.G || claVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return flaVar.z1.J;
                }
                return 1;
        }
    }
}
