package androidx.mediarouter.app;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class a extends a07 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // a07
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // a07
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // a07
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // a07
    public final void d(f07 f07Var) {
        this.a.refreshRoute();
    }

    @Override // a07
    public final void e(f07 f07Var) {
        this.a.refreshRoute();
    }

    @Override // a07
    public final void f(f07 f07Var) {
        this.a.refreshRoute();
    }

    @Override // a07
    public final void g(f07 f07Var) {
        this.a.refreshRoute();
    }

    @Override // a07
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // a07
    public final void l(j07 j07Var) {
        boolean z = j07Var != null ? j07Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
