package androidx.mediarouter.app;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class a extends z87 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // z87
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // z87
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // z87
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // z87
    public final void d(e97 e97Var) {
        this.a.refreshRoute();
    }

    @Override // z87
    public final void e(e97 e97Var) {
        this.a.refreshRoute();
    }

    @Override // z87
    public final void f(e97 e97Var) {
        this.a.refreshRoute();
    }

    @Override // z87
    public final void g(e97 e97Var) {
        this.a.refreshRoute();
    }

    @Override // z87
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // z87
    public final void l(i97 i97Var) {
        boolean z = i97Var != null ? i97Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
