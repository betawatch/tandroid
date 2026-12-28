package androidx.mediarouter.app;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a extends j27 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // j27
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // j27
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // j27
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // j27
    public final void d(o27 o27Var) {
        this.a.refreshRoute();
    }

    @Override // j27
    public final void e(o27 o27Var) {
        this.a.refreshRoute();
    }

    @Override // j27
    public final void f(o27 o27Var) {
        this.a.refreshRoute();
    }

    @Override // j27
    public final void g(o27 o27Var) {
        this.a.refreshRoute();
    }

    @Override // j27
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // j27
    public final void l(s27 s27Var) {
        boolean z = s27Var != null ? s27Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
