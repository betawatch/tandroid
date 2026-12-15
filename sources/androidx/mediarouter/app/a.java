package androidx.mediarouter.app;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a extends h27 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // h27
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // h27
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // h27
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // h27
    public final void d(m27 m27Var) {
        this.a.refreshRoute();
    }

    @Override // h27
    public final void e(m27 m27Var) {
        this.a.refreshRoute();
    }

    @Override // h27
    public final void f(m27 m27Var) {
        this.a.refreshRoute();
    }

    @Override // h27
    public final void g(m27 m27Var) {
        this.a.refreshRoute();
    }

    @Override // h27
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // h27
    public final void l(q27 q27Var) {
        boolean z = q27Var != null ? q27Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
