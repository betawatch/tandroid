package androidx.mediarouter.app;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class a extends g97 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // g97
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // g97
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // g97
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // g97
    public final void d(l97 l97Var) {
        this.a.refreshRoute();
    }

    @Override // g97
    public final void e(l97 l97Var) {
        this.a.refreshRoute();
    }

    @Override // g97
    public final void f(l97 l97Var) {
        this.a.refreshRoute();
    }

    @Override // g97
    public final void g(l97 l97Var) {
        this.a.refreshRoute();
    }

    @Override // g97
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // g97
    public final void l(p97 p97Var) {
        boolean z = p97Var != null ? p97Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
