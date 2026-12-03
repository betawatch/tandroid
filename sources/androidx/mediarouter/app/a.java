package androidx.mediarouter.app;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class a extends b07 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // b07
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void d(g07 g07Var) {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void e(g07 g07Var) {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void f(g07 g07Var) {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void g(g07 g07Var) {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void l(k07 k07Var) {
        boolean z = k07Var != null ? k07Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
