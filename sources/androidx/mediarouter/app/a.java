package androidx.mediarouter.app;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a extends s87 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // s87
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // s87
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // s87
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // s87
    public final void d(x87 x87Var) {
        this.a.refreshRoute();
    }

    @Override // s87
    public final void e(x87 x87Var) {
        this.a.refreshRoute();
    }

    @Override // s87
    public final void f(x87 x87Var) {
        this.a.refreshRoute();
    }

    @Override // s87
    public final void g(x87 x87Var) {
        this.a.refreshRoute();
    }

    @Override // s87
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // s87
    public final void l(b97 b97Var) {
        boolean z = b97Var != null ? b97Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
