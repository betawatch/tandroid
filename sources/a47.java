// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a47 implements vw4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ b37 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ e47 d;

    public a47(e47 e47Var, b37 b37Var, boolean z) {
        this.d = e47Var;
        this.b = b37Var;
        this.c = z;
    }

    @Override // vw4
    public final void l(Throwable th) {
        switch (this.a) {
            case 0:
                lqd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    lqd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    lqd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                e47 e47Var = this.d;
                pmc.L(e47Var.t);
                if (this.c) {
                    e47Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // vw4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        e47 e47Var = this.d;
        boolean z = this.c;
        b37 b37Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = e47Var.t.m0(16) && e47Var.t.u() != null;
                    boolean z3 = e47Var.t.m0(31) || e47Var.t.m0(20);
                    b37 q = e47Var.q(b37Var);
                    to8 to8Var = new to8();
                    to8Var.a.b(1);
                    uo8 b2 = to8Var.b();
                    if (!z2) {
                        if (z3) {
                            e47Var.e.getClass();
                            mu5 b3 = pye.b(new UnsupportedOperationException());
                            b3.b(new ww4(b3, new a47(e47Var, q, z, b2), (byte) 0), new wg2(e47Var, (byte) 3));
                            break;
                        } else {
                            lqd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    pmc.L(e47Var.t);
                    if (z) {
                        e47Var.n(q);
                        break;
                    }
                }
                break;
            default:
                y4f.b(e47Var.t, (c37) obj);
                pmc.L(e47Var.t);
                if (z) {
                    e47Var.n(b37Var);
                    break;
                }
                break;
        }
    }

    public a47(e47 e47Var, b37 b37Var, boolean z, uo8 uo8Var) {
        this.d = e47Var;
        this.b = b37Var;
        this.c = z;
    }
}
