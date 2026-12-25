// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mpd extends lpd {
    @Override // lpd, tqf
    public final boolean b() {
        return (this.a.getSystemBarsAppearance() & 16) != 0;
    }

    @Override // lpd, tqf
    public final boolean c() {
        return (this.a.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // lpd, tqf
    public final void f() {
        this.a.setSystemBarsBehavior(2);
    }
}
