package androidx.mediarouter.app;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a extends lx6 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // lx6
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // lx6
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // lx6
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // lx6
    public final void d(qx6 qx6Var) {
        this.a.refreshRoute();
    }

    @Override // lx6
    public final void e(qx6 qx6Var) {
        this.a.refreshRoute();
    }

    @Override // lx6
    public final void f(qx6 qx6Var) {
        this.a.refreshRoute();
    }

    @Override // lx6
    public final void g(qx6 qx6Var) {
        this.a.refreshRoute();
    }

    @Override // lx6
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // lx6
    public final void l(ux6 ux6Var) {
        boolean z = ux6Var != null ? ux6Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
