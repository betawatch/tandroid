package androidx.mediarouter.app;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a extends w17 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // w17
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // w17
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // w17
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // w17
    public final void d(b27 b27Var) {
        this.a.refreshRoute();
    }

    @Override // w17
    public final void e(b27 b27Var) {
        this.a.refreshRoute();
    }

    @Override // w17
    public final void f(b27 b27Var) {
        this.a.refreshRoute();
    }

    @Override // w17
    public final void g(b27 b27Var) {
        this.a.refreshRoute();
    }

    @Override // w17
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // w17
    public final void l(f27 f27Var) {
        boolean z = f27Var != null ? f27Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
