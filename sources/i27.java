// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class i27 implements cw4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ l17 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ m27 d;

    public i27(m27 m27Var, l17 l17Var, boolean z) {
        this.d = m27Var;
        this.b = l17Var;
        this.c = z;
    }

    @Override // cw4
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                vnd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    vnd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    vnd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                m27 m27Var = this.d;
                dkc.L(m27Var.t);
                if (this.c) {
                    m27Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // cw4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        m27 m27Var = this.d;
        boolean z = this.c;
        l17 l17Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = m27Var.t.m0(16) && m27Var.t.u() != null;
                    boolean z3 = m27Var.t.m0(31) || m27Var.t.m0(20);
                    l17 q = m27Var.q(l17Var);
                    sm8 sm8Var = new sm8();
                    sm8Var.a.b(1);
                    tm8 b2 = sm8Var.b();
                    if (!z2) {
                        if (z3) {
                            m27Var.e.getClass();
                            ls5 b3 = yve.b(new UnsupportedOperationException());
                            b3.b(new dw4(b3, new i27(m27Var, q, z, b2), (byte) 0), new kg2(m27Var, (byte) 3));
                            break;
                        } else {
                            vnd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    dkc.L(m27Var.t);
                    if (z) {
                        m27Var.n(q);
                        break;
                    }
                }
                break;
            default:
                e2f.b(m27Var.t, (m17) obj);
                dkc.L(m27Var.t);
                if (z) {
                    m27Var.n(l17Var);
                    break;
                }
                break;
        }
    }

    public i27(m27 m27Var, l17 l17Var, boolean z, tm8 tm8Var) {
        this.d = m27Var;
        this.b = l17Var;
        this.c = z;
    }
}
