// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c27 implements xv4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ f17 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ g27 d;

    public c27(g27 g27Var, f17 f17Var, boolean z) {
        this.d = g27Var;
        this.b = f17Var;
        this.c = z;
    }

    @Override // xv4
    public final void j(Throwable th) {
        switch (this.a) {
            case 0:
                qnd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    qnd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    qnd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                g27 g27Var = this.d;
                wjc.L(g27Var.t);
                if (this.c) {
                    g27Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // xv4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        g27 g27Var = this.d;
        boolean z = this.c;
        f17 f17Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = g27Var.t.m0(16) && g27Var.t.u() != null;
                    boolean z3 = g27Var.t.m0(31) || g27Var.t.m0(20);
                    f17 q = g27Var.q(f17Var);
                    lm8 lm8Var = new lm8();
                    lm8Var.a.b(1);
                    mm8 b2 = lm8Var.b();
                    if (!z2) {
                        if (z3) {
                            g27Var.e.getClass();
                            es5 b3 = tve.b(new UnsupportedOperationException());
                            b3.b(new yv4(b3, new c27(g27Var, q, z, b2), (byte) 0), new fg2(g27Var, (byte) 3));
                            break;
                        } else {
                            qnd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    wjc.L(g27Var.t);
                    if (z) {
                        g27Var.n(q);
                        break;
                    }
                }
                break;
            default:
                a2f.b(g27Var.t, (g17) obj);
                wjc.L(g27Var.t);
                if (z) {
                    g27Var.n(f17Var);
                    break;
                }
                break;
        }
    }

    public c27(g27 g27Var, f17 f17Var, boolean z, mm8 mm8Var) {
        this.d = g27Var;
        this.b = f17Var;
        this.c = z;
    }
}
