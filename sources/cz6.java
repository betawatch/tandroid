// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cz6 implements pt4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ey6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ gz6 d;

    public cz6(gz6 gz6Var, ey6 ey6Var, boolean z) {
        this.d = gz6Var;
        this.b = ey6Var;
        this.c = z;
    }

    @Override // pt4
    public final void m0(Throwable th) {
        switch (this.a) {
            case 0:
                dog.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    dog.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    dog.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                gz6 gz6Var = this.d;
                ojf.N(gz6Var.t);
                if (this.c) {
                    gz6Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // pt4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        gz6 gz6Var = this.d;
        boolean z = this.c;
        ey6 ey6Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = gz6Var.t.m0(16) && gz6Var.t.u() != null;
                    boolean z3 = gz6Var.t.m0(31) || gz6Var.t.m0(20);
                    ey6 q = gz6Var.q(ey6Var);
                    oi8 oi8Var = new oi8();
                    oi8Var.a.c(1);
                    pi8 b2 = oi8Var.b();
                    if (!z2) {
                        if (z3) {
                            gz6Var.e.getClass();
                            mp5 b3 = fyh.b(new UnsupportedOperationException());
                            b3.b(new qt4(b3, new cz6(gz6Var, q, z, b2), (byte) 0), new ce2(gz6Var, (byte) 2));
                            break;
                        } else {
                            dog.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    ojf.N(gz6Var.t);
                    if (z) {
                        gz6Var.n(q);
                        break;
                    }
                }
                break;
            default:
                c4i.b(gz6Var.t, (fy6) obj);
                ojf.N(gz6Var.t);
                if (z) {
                    gz6Var.n(ey6Var);
                    break;
                }
                break;
        }
    }

    public cz6(gz6 gz6Var, ey6 ey6Var, boolean z, pi8 pi8Var) {
        this.d = gz6Var;
        this.b = ey6Var;
        this.c = z;
    }
}
