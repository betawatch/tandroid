package androidx.mediarouter.app;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class a extends n37 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // n37
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // n37
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // n37
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // n37
    public final void d(s37 s37Var) {
        this.a.refreshRoute();
    }

    @Override // n37
    public final void e(s37 s37Var) {
        this.a.refreshRoute();
    }

    @Override // n37
    public final void f(s37 s37Var) {
        this.a.refreshRoute();
    }

    @Override // n37
    public final void g(s37 s37Var) {
        this.a.refreshRoute();
    }

    @Override // n37
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // n37
    public final void l(w37 w37Var) {
        boolean z = w37Var != null ? w37Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
