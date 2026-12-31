package androidx.mediarouter.app;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a extends sz6 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // sz6
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // sz6
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // sz6
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // sz6
    public final void d(xz6 xz6Var) {
        this.a.refreshRoute();
    }

    @Override // sz6
    public final void e(xz6 xz6Var) {
        this.a.refreshRoute();
    }

    @Override // sz6
    public final void f(xz6 xz6Var) {
        this.a.refreshRoute();
    }

    @Override // sz6
    public final void g(xz6 xz6Var) {
        this.a.refreshRoute();
    }

    @Override // sz6
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // sz6
    public final void l(b07 b07Var) {
        boolean z = b07Var != null ? b07Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
