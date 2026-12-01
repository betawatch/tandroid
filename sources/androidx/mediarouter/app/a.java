package androidx.mediarouter.app;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class a extends iz6 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // iz6
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // iz6
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // iz6
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // iz6
    public final void d(nz6 nz6Var) {
        this.a.refreshRoute();
    }

    @Override // iz6
    public final void e(nz6 nz6Var) {
        this.a.refreshRoute();
    }

    @Override // iz6
    public final void f(nz6 nz6Var) {
        this.a.refreshRoute();
    }

    @Override // iz6
    public final void g(nz6 nz6Var) {
        this.a.refreshRoute();
    }

    @Override // iz6
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // iz6
    public final void l(rz6 rz6Var) {
        boolean z = rz6Var != null ? rz6Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
