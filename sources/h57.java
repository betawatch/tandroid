// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h57 implements zx4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ j47 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ l57 d;

    public h57(l57 l57Var, j47 j47Var, boolean z) {
        this.d = l57Var;
        this.b = j47Var;
        this.c = z;
    }

    @Override // zx4
    public final void h(Throwable th) {
        switch (this.a) {
            case 0:
                tgg.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    tgg.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    tgg.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                l57 l57Var = this.d;
                lbf.N(l57Var.t);
                if (this.c) {
                    l57Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // zx4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        l57 l57Var = this.d;
        boolean z = this.c;
        j47 j47Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = l57Var.t.m0(16) && l57Var.t.u() != null;
                    boolean z3 = l57Var.t.m0(31) || l57Var.t.m0(20);
                    j47 q = l57Var.q(j47Var);
                    cq8 cq8Var = new cq8();
                    cq8Var.a.c(1);
                    dq8 b2 = cq8Var.b();
                    if (!z2) {
                        if (z3) {
                            l57Var.e.getClass();
                            tu5 b3 = uph.b(new UnsupportedOperationException());
                            b3.b(new ay4(b3, new h57(l57Var, q, z, b2), (byte) 0), new jg2(l57Var, (byte) 2));
                            break;
                        } else {
                            tgg.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    lbf.N(l57Var.t);
                    if (z) {
                        l57Var.n(q);
                        break;
                    }
                }
                break;
            default:
                wvh.b(l57Var.t, (k47) obj);
                lbf.N(l57Var.t);
                if (z) {
                    l57Var.n(j47Var);
                    break;
                }
                break;
        }
    }

    public h57(l57 l57Var, j47 j47Var, boolean z, dq8 dq8Var) {
        this.d = l57Var;
        this.b = j47Var;
        this.c = z;
    }
}
