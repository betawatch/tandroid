// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eb7 implements e25 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ha7 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ib7 d;

    public eb7(ib7 ib7Var, ha7 ha7Var, boolean z) {
        this.d = ib7Var;
        this.b = ha7Var;
        this.c = z;
    }

    @Override // e25
    public final void g(Throwable th) {
        switch (this.a) {
            case 0:
                j3e.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    j3e.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    j3e.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                ib7 ib7Var = this.d;
                ayc.N(ib7Var.t);
                if (this.c) {
                    ib7Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // e25
    public final void onSuccess(Object obj) {
        byte b = this.a;
        ib7 ib7Var = this.d;
        boolean z = this.c;
        ha7 ha7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = ib7Var.t.m0(16) && ib7Var.t.u() != null;
                    boolean z3 = ib7Var.t.m0(31) || ib7Var.t.m0(20);
                    ha7 q = ib7Var.q(ha7Var);
                    zw8 zw8Var = new zw8();
                    zw8Var.a.b(1);
                    ax8 b2 = zw8Var.b();
                    if (!z2) {
                        if (z3) {
                            ib7Var.e.getClass();
                            p06 b3 = ybf.b(new UnsupportedOperationException());
                            b3.b(new f25(b3, new eb7(ib7Var, q, z, b2), (byte) 0), new dj2(ib7Var, (byte) 2));
                            break;
                        } else {
                            j3e.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    ayc.N(ib7Var.t);
                    if (z) {
                        ib7Var.n(q);
                        break;
                    }
                }
                break;
            default:
                eif.b(ib7Var.t, (ia7) obj);
                ayc.N(ib7Var.t);
                if (z) {
                    ib7Var.n(ha7Var);
                    break;
                }
                break;
        }
    }

    public eb7(ib7 ib7Var, ha7 ha7Var, boolean z, ax8 ax8Var) {
        this.d = ib7Var;
        this.b = ha7Var;
        this.c = z;
    }
}
