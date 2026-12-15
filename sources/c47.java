// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class c47 implements xw4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ d37 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ g47 d;

    public c47(g47 g47Var, d37 d37Var, boolean z) {
        this.d = g47Var;
        this.b = d37Var;
        this.c = z;
    }

    @Override // xw4
    public final void l(Throwable th) {
        switch (this.a) {
            case 0:
                nqd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    nqd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    nqd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                g47 g47Var = this.d;
                smc.L(g47Var.t);
                if (this.c) {
                    g47Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // xw4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        g47 g47Var = this.d;
        boolean z = this.c;
        d37 d37Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = g47Var.t.m0(16) && g47Var.t.u() != null;
                    boolean z3 = g47Var.t.m0(31) || g47Var.t.m0(20);
                    d37 q = g47Var.q(d37Var);
                    vo8 vo8Var = new vo8();
                    vo8Var.a.b(1);
                    wo8 b2 = vo8Var.b();
                    if (!z2) {
                        if (z3) {
                            g47Var.e.getClass();
                            ou5 b3 = rye.b(new UnsupportedOperationException());
                            b3.b(new yw4(b3, new c47(g47Var, q, z, b2), (byte) 0), new wg2(g47Var, (byte) 3));
                            break;
                        } else {
                            nqd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    smc.L(g47Var.t);
                    if (z) {
                        g47Var.n(q);
                        break;
                    }
                }
                break;
            default:
                a5f.b(g47Var.t, (e37) obj);
                smc.L(g47Var.t);
                if (z) {
                    g47Var.n(d37Var);
                    break;
                }
                break;
        }
    }

    public c47(g47 g47Var, d37 d37Var, boolean z, wo8 wo8Var) {
        this.d = g47Var;
        this.b = d37Var;
        this.c = z;
    }
}
