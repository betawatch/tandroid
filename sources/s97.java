// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class s97 implements z05 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ v87 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ w97 d;

    public s97(w97 w97Var, v87 v87Var, boolean z) {
        this.d = w97Var;
        this.b = v87Var;
        this.c = z;
    }

    @Override // z05
    public final void g(Throwable th) {
        switch (this.a) {
            case 0:
                v0e.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    v0e.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    v0e.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                w97 w97Var = this.d;
                ovc.N(w97Var.t);
                if (this.c) {
                    w97Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // z05
    public final void onSuccess(Object obj) {
        byte b = this.a;
        w97 w97Var = this.d;
        boolean z = this.c;
        v87 v87Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = w97Var.t.m0(16) && w97Var.t.u() != null;
                    boolean z3 = w97Var.t.m0(31) || w97Var.t.m0(20);
                    v87 q = w97Var.q(v87Var);
                    mv8 mv8Var = new mv8();
                    mv8Var.a.b(1);
                    nv8 b2 = mv8Var.b();
                    if (!z2) {
                        if (z3) {
                            w97Var.e.getClass();
                            iz5 b3 = l9f.b(new UnsupportedOperationException());
                            b3.b(new a15(b3, new s97(w97Var, q, z, b2), (byte) 0), new zh2(w97Var, (byte) 2));
                            break;
                        } else {
                            v0e.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    ovc.N(w97Var.t);
                    if (z) {
                        w97Var.n(q);
                        break;
                    }
                }
                break;
            default:
                rff.b(w97Var.t, (w87) obj);
                ovc.N(w97Var.t);
                if (z) {
                    w97Var.n(v87Var);
                    break;
                }
                break;
        }
    }

    public s97(w97 w97Var, v87 v87Var, boolean z, nv8 nv8Var) {
        this.d = w97Var;
        this.b = v87Var;
        this.c = z;
    }
}
