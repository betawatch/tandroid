package androidx.mediarouter.app;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class a extends b07 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // b07
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void d(g07 g07Var) {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void e(g07 g07Var) {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void f(g07 g07Var) {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void g(g07 g07Var) {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // b07
    public final void l(k07 k07Var) {
        boolean z = k07Var != null ? k07Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
