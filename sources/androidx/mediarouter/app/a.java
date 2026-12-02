package androidx.mediarouter.app;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
