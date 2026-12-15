package androidx.mediarouter.app;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a extends k27 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // k27
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // k27
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // k27
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // k27
    public final void d(p27 p27Var) {
        this.a.refreshRoute();
    }

    @Override // k27
    public final void e(p27 p27Var) {
        this.a.refreshRoute();
    }

    @Override // k27
    public final void f(p27 p27Var) {
        this.a.refreshRoute();
    }

    @Override // k27
    public final void g(p27 p27Var) {
        this.a.refreshRoute();
    }

    @Override // k27
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // k27
    public final void l(t27 t27Var) {
        boolean z = t27Var != null ? t27Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
