package androidx.mediarouter.app;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class a extends by6 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // by6
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // by6
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // by6
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // by6
    public final void d(gy6 gy6Var) {
        this.a.refreshRoute();
    }

    @Override // by6
    public final void e(gy6 gy6Var) {
        this.a.refreshRoute();
    }

    @Override // by6
    public final void f(gy6 gy6Var) {
        this.a.refreshRoute();
    }

    @Override // by6
    public final void g(gy6 gy6Var) {
        this.a.refreshRoute();
    }

    @Override // by6
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // by6
    public final void l(ky6 ky6Var) {
        boolean z = ky6Var != null ? ky6Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
