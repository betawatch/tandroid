package androidx.mediarouter.app;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a extends e27 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // e27
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // e27
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // e27
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // e27
    public final void d(j27 j27Var) {
        this.a.refreshRoute();
    }

    @Override // e27
    public final void e(j27 j27Var) {
        this.a.refreshRoute();
    }

    @Override // e27
    public final void f(j27 j27Var) {
        this.a.refreshRoute();
    }

    @Override // e27
    public final void g(j27 j27Var) {
        this.a.refreshRoute();
    }

    @Override // e27
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // e27
    public final void l(n27 n27Var) {
        boolean z = n27Var != null ? n27Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
