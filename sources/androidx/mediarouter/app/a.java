package androidx.mediarouter.app;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class a extends s07 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // s07
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // s07
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // s07
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // s07
    public final void d(x07 x07Var) {
        this.a.refreshRoute();
    }

    @Override // s07
    public final void e(x07 x07Var) {
        this.a.refreshRoute();
    }

    @Override // s07
    public final void f(x07 x07Var) {
        this.a.refreshRoute();
    }

    @Override // s07
    public final void g(x07 x07Var) {
        this.a.refreshRoute();
    }

    @Override // s07
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // s07
    public final void l(b17 b17Var) {
        boolean z = b17Var != null ? b17Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
