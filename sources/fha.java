// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fha extends yo {
    public final /* synthetic */ byte c;
    public final /* synthetic */ dia d;

    public /* synthetic */ fha(dia diaVar, byte b) {
        this.c = b;
        this.d = diaVar;
    }

    @Override // yo
    public final int i(int i) {
        byte b = this.c;
        dia diaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return diaVar.C1.J;
                }
                return 1;
            case 1:
                aia aiaVar = diaVar.H1;
                return (i == aiaVar.x || i == aiaVar.y || i == aiaVar.E || i == aiaVar.G || aiaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return diaVar.D1.J;
                }
                return 1;
        }
    }
}
