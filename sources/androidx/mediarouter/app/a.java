package androidx.mediarouter.app;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a extends q37 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // q37
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // q37
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // q37
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // q37
    public final void d(v37 v37Var) {
        this.a.refreshRoute();
    }

    @Override // q37
    public final void e(v37 v37Var) {
        this.a.refreshRoute();
    }

    @Override // q37
    public final void f(v37 v37Var) {
        this.a.refreshRoute();
    }

    @Override // q37
    public final void g(v37 v37Var) {
        this.a.refreshRoute();
    }

    @Override // q37
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // q37
    public final void l(z37 z37Var) {
        boolean z = z37Var != null ? z37Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
