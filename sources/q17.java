// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class q17 implements nv4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ t07 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ u17 d;

    public q17(u17 u17Var, t07 t07Var, boolean z) {
        this.d = u17Var;
        this.b = t07Var;
        this.c = z;
    }

    @Override // nv4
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
                u17 u17Var = this.d;
                gic.L(u17Var.t);
                if (this.c) {
                    u17Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // nv4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        u17 u17Var = this.d;
        boolean z = this.c;
        t07 t07Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = u17Var.t.m0(16) && u17Var.t.u() != null;
                    boolean z3 = u17Var.t.m0(31) || u17Var.t.m0(20);
                    t07 q = u17Var.q(t07Var);
                    dl8 dl8Var = new dl8();
                    dl8Var.a.b(1);
                    el8 b2 = dl8Var.b();
                    if (!z2) {
                        if (z3) {
                            u17Var.e.getClass();
                            vr5 b3 = due.b(new UnsupportedOperationException());
                            b3.b(new ov4(b3, new q17(u17Var, q, z, b2), (byte) 0), new fg2(u17Var, (byte) 3));
                            break;
                        } else {
                            amd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    gic.L(u17Var.t);
                    if (z) {
                        u17Var.n(q);
                        break;
                    }
                }
                break;
            default:
                j0f.b(u17Var.t, (u07) obj);
                gic.L(u17Var.t);
                if (z) {
                    u17Var.n(t07Var);
                    break;
                }
                break;
        }
    }

    public q17(u17 u17Var, t07 t07Var, boolean z, el8 el8Var) {
        this.d = u17Var;
        this.b = t07Var;
        this.c = z;
    }
}
