package androidx.mediarouter.app;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class a extends hz6 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // hz6
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // hz6
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // hz6
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // hz6
    public final void d(mz6 mz6Var) {
        this.a.refreshRoute();
    }

    @Override // hz6
    public final void e(mz6 mz6Var) {
        this.a.refreshRoute();
    }

    @Override // hz6
    public final void f(mz6 mz6Var) {
        this.a.refreshRoute();
    }

    @Override // hz6
    public final void g(mz6 mz6Var) {
        this.a.refreshRoute();
    }

    @Override // hz6
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // hz6
    public final void l(qz6 qz6Var) {
        boolean z = qz6Var != null ? qz6Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
