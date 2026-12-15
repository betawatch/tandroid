package androidx.mediarouter.app;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a extends i27 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // i27
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // i27
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // i27
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // i27
    public final void d(n27 n27Var) {
        this.a.refreshRoute();
    }

    @Override // i27
    public final void e(n27 n27Var) {
        this.a.refreshRoute();
    }

    @Override // i27
    public final void f(n27 n27Var) {
        this.a.refreshRoute();
    }

    @Override // i27
    public final void g(n27 n27Var) {
        this.a.refreshRoute();
    }

    @Override // i27
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // i27
    public final void l(r27 r27Var) {
        boolean z = r27Var != null ? r27Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
