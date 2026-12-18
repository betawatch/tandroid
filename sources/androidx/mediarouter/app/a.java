package androidx.mediarouter.app;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a extends c87 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // c87
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // c87
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // c87
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // c87
    public final void d(h87 h87Var) {
        this.a.refreshRoute();
    }

    @Override // c87
    public final void e(h87 h87Var) {
        this.a.refreshRoute();
    }

    @Override // c87
    public final void f(h87 h87Var) {
        this.a.refreshRoute();
    }

    @Override // c87
    public final void g(h87 h87Var) {
        this.a.refreshRoute();
    }

    @Override // c87
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // c87
    public final void l(l87 l87Var) {
        boolean z = l87Var != null ? l87Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
