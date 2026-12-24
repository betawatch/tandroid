// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class e57 implements cx4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ g47 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ i57 d;

    public e57(i57 i57Var, g47 g47Var, boolean z) {
        this.d = i57Var;
        this.b = g47Var;
        this.c = z;
    }

    @Override // cx4
    public final void m(Throwable th) {
        switch (this.a) {
            case 0:
                rtd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    rtd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    rtd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                i57 i57Var = this.d;
                spc.L(i57Var.t);
                if (this.c) {
                    i57Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // cx4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        i57 i57Var = this.d;
        boolean z = this.c;
        g47 g47Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = i57Var.t.m0(16) && i57Var.t.u() != null;
                    boolean z3 = i57Var.t.m0(31) || i57Var.t.m0(20);
                    g47 q = i57Var.q(g47Var);
                    lq8 lq8Var = new lq8();
                    lq8Var.a.b(1);
                    mq8 b2 = lq8Var.b();
                    if (!z2) {
                        if (z3) {
                            i57Var.e.getClass();
                            yu5 b3 = v1f.b(new UnsupportedOperationException());
                            b3.b(new dx4(b3, new e57(i57Var, q, z, b2), (byte) 0), new wg2(i57Var, (byte) 3));
                            break;
                        } else {
                            rtd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    spc.L(i57Var.t);
                    if (z) {
                        i57Var.n(q);
                        break;
                    }
                }
                break;
            default:
                f8f.b(i57Var.t, (h47) obj);
                spc.L(i57Var.t);
                if (z) {
                    i57Var.n(g47Var);
                    break;
                }
                break;
        }
    }

    public e57(i57 i57Var, g47 g47Var, boolean z, mq8 mq8Var) {
        this.d = i57Var;
        this.b = g47Var;
        this.c = z;
    }
}
