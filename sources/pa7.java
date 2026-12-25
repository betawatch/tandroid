// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pa7 implements c25 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ s97 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ta7 d;

    public pa7(ta7 ta7Var, s97 s97Var, boolean z) {
        this.d = ta7Var;
        this.b = s97Var;
        this.c = z;
    }

    @Override // c25
    public final void g(Throwable th) {
        switch (this.a) {
            case 0:
                b2e.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    b2e.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    b2e.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                ta7 ta7Var = this.d;
                swc.N(ta7Var.t);
                if (this.c) {
                    ta7Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // c25
    public final void onSuccess(Object obj) {
        byte b = this.a;
        ta7 ta7Var = this.d;
        boolean z = this.c;
        s97 s97Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = ta7Var.t.m0(16) && ta7Var.t.u() != null;
                    boolean z3 = ta7Var.t.m0(31) || ta7Var.t.m0(20);
                    s97 q = ta7Var.q(s97Var);
                    zv8 zv8Var = new zv8();
                    zv8Var.a.b(1);
                    aw8 b2 = zv8Var.b();
                    if (!z2) {
                        if (z3) {
                            ta7Var.e.getClass();
                            l06 b3 = vaf.b(new UnsupportedOperationException());
                            b3.b(new d25(b3, new pa7(ta7Var, q, z, b2), (byte) 0), new bj2(ta7Var, (byte) 2));
                            break;
                        } else {
                            b2e.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    swc.N(ta7Var.t);
                    if (z) {
                        ta7Var.n(q);
                        break;
                    }
                }
                break;
            default:
                wgf.b(ta7Var.t, (t97) obj);
                swc.N(ta7Var.t);
                if (z) {
                    ta7Var.n(s97Var);
                    break;
                }
                break;
        }
    }

    public pa7(ta7 ta7Var, s97 s97Var, boolean z, aw8 aw8Var) {
        this.d = ta7Var;
        this.b = s97Var;
        this.c = z;
    }
}
