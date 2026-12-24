package androidx.mediarouter.app;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class a extends o97 {
    public final /* synthetic */ MediaRouteButton a;

    public a(MediaRouteButton mediaRouteButton) {
        this.a = mediaRouteButton;
    }

    @Override // o97
    public final void a() {
        this.a.refreshRoute();
    }

    @Override // o97
    public final void b() {
        this.a.refreshRoute();
    }

    @Override // o97
    public final void c() {
        this.a.refreshRoute();
    }

    @Override // o97
    public final void d(t97 t97Var) {
        this.a.refreshRoute();
    }

    @Override // o97
    public final void e(t97 t97Var) {
        this.a.refreshRoute();
    }

    @Override // o97
    public final void f(t97 t97Var) {
        this.a.refreshRoute();
    }

    @Override // o97
    public final void g(t97 t97Var) {
        this.a.refreshRoute();
    }

    @Override // o97
    public final void i() {
        this.a.refreshRoute();
    }

    @Override // o97
    public final void l(x97 x97Var) {
        boolean z = x97Var != null ? x97Var.e.getBoolean("androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON") : false;
        MediaRouteButton mediaRouteButton = this.a;
        if (mediaRouteButton.mIsFixedIcon != z) {
            mediaRouteButton.mIsFixedIcon = z;
            mediaRouteButton.refreshDrawableState();
        }
    }
}
