package androidx.mediarouter.app;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a extends jy6 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // jy6
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // jy6
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // jy6
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // jy6
    public final void d(oy6 oy6Var) {
        this.a.refreshRoute();
    }

    @Override // jy6
    public final void e(oy6 oy6Var) {
        this.a.refreshRoute();
    }

    @Override // jy6
    public final void f(oy6 oy6Var) {
        this.a.refreshRoute();
    }

    @Override // jy6
    public final void g(oy6 oy6Var) {
        this.a.refreshRoute();
    }

    @Override // jy6
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // jy6
    public final void l(sy6 sy6Var) {
        boolean z = sy6Var != null ? sy6Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
