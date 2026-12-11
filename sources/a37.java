// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class a37 implements fw4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ d27 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ e37 d;

    public a37(e37 e37Var, d27 d27Var, boolean z) {
        this.d = e37Var;
        this.b = d27Var;
        this.c = z;
    }

    @Override // fw4
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                hod.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    hod.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    hod.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                e37 e37Var = this.d;
                nkc.L(e37Var.t);
                if (this.c) {
                    e37Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // fw4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        e37 e37Var = this.d;
        boolean z = this.c;
        d27 d27Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = e37Var.t.m0(16) && e37Var.t.u() != null;
                    boolean z3 = e37Var.t.m0(31) || e37Var.t.m0(20);
                    d27 q = e37Var.q(d27Var);
                    pn8 pn8Var = new pn8();
                    pn8Var.a.b(1);
                    qn8 b2 = pn8Var.b();
                    if (!z2) {
                        if (z3) {
                            e37Var.e.getClass();
                            ot5 b3 = jwe.b(new UnsupportedOperationException());
                            b3.b(new gw4(b3, new a37(e37Var, q, z, b2), (byte) 0), new ng2(e37Var, (byte) 3));
                            break;
                        } else {
                            hod.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    nkc.L(e37Var.t);
                    if (z) {
                        e37Var.n(q);
                        break;
                    }
                }
                break;
            default:
                q2f.b(e37Var.t, (e27) obj);
                nkc.L(e37Var.t);
                if (z) {
                    e37Var.n(d27Var);
                    break;
                }
                break;
        }
    }

    public a37(e37 e37Var, d27 d27Var, boolean z, qn8 qn8Var) {
        this.d = e37Var;
        this.b = d27Var;
        this.c = z;
    }
}
