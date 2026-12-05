package androidx.mediarouter.app;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class a extends m07 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // m07
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // m07
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // m07
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // m07
    public final void d(r07 r07Var) {
        this.a.refreshRoute();
    }

    @Override // m07
    public final void e(r07 r07Var) {
        this.a.refreshRoute();
    }

    @Override // m07
    public final void f(r07 r07Var) {
        this.a.refreshRoute();
    }

    @Override // m07
    public final void g(r07 r07Var) {
        this.a.refreshRoute();
    }

    @Override // m07
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // m07
    public final void l(v07 v07Var) {
        boolean z = v07Var != null ? v07Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
