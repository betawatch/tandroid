package androidx.mediarouter.app;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a extends k17 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // k17
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // k17
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // k17
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // k17
    public final void d(p17 p17Var) {
        this.a.refreshRoute();
    }

    @Override // k17
    public final void e(p17 p17Var) {
        this.a.refreshRoute();
    }

    @Override // k17
    public final void f(p17 p17Var) {
        this.a.refreshRoute();
    }

    @Override // k17
    public final void g(p17 p17Var) {
        this.a.refreshRoute();
    }

    @Override // k17
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // k17
    public final void l(t17 t17Var) {
        boolean z = t17Var != null ? t17Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
