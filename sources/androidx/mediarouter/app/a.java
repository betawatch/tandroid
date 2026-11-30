package androidx.mediarouter.app;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a extends ix6 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // ix6
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // ix6
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // ix6
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // ix6
    public final void d(nx6 nx6Var) {
        this.a.refreshRoute();
    }

    @Override // ix6
    public final void e(nx6 nx6Var) {
        this.a.refreshRoute();
    }

    @Override // ix6
    public final void f(nx6 nx6Var) {
        this.a.refreshRoute();
    }

    @Override // ix6
    public final void g(nx6 nx6Var) {
        this.a.refreshRoute();
    }

    @Override // ix6
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // ix6
    public final void l(rx6 rx6Var) {
        boolean z = rx6Var != null ? rx6Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
