// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class s17 implements pv4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ u07 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ w17 d;

    public s17(w17 w17Var, u07 u07Var, boolean z) {
        this.d = w17Var;
        this.b = u07Var;
        this.c = z;
    }

    @Override // pv4
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                amd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    amd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    amd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                w17 w17Var = this.d;
                hic.L(w17Var.t);
                if (this.c) {
                    w17Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // pv4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        w17 w17Var = this.d;
        boolean z = this.c;
        u07 u07Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = w17Var.t.m0(16) && w17Var.t.u() != null;
                    boolean z3 = w17Var.t.m0(31) || w17Var.t.m0(20);
                    u07 q = w17Var.q(u07Var);
                    el8 el8Var = new el8();
                    el8Var.a.b(1);
                    fl8 b2 = el8Var.b();
                    if (!z2) {
                        if (z3) {
                            w17Var.e.getClass();
                            xr5 b3 = due.b(new UnsupportedOperationException());
                            b3.b(new qv4(b3, new s17(w17Var, q, z, b2), (byte) 0), new gg2(w17Var, (byte) 3));
                            break;
                        } else {
                            amd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    hic.L(w17Var.t);
                    if (z) {
                        w17Var.n(q);
                        break;
                    }
                }
                break;
            default:
                j0f.b(w17Var.t, (v07) obj);
                hic.L(w17Var.t);
                if (z) {
                    w17Var.n(u07Var);
                    break;
                }
                break;
        }
    }

    public s17(w17 w17Var, u07 u07Var, boolean z, fl8 fl8Var) {
        this.d = w17Var;
        this.b = u07Var;
        this.c = z;
    }
}
