// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rz6 implements yt4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ uy6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ vz6 d;

    public rz6(vz6 vz6Var, uy6 uy6Var, boolean z) {
        this.d = vz6Var;
        this.b = uy6Var;
        this.c = z;
    }

    @Override // yt4
    public final void j(Throwable th) {
        switch (this.a) {
            case 0:
                rid.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    rid.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    rid.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                vz6 vz6Var = this.d;
                ifc.L(vz6Var.t);
                if (this.c) {
                    vz6Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // yt4
    public final void onSuccess(Object obj) {
        byte b = this.a;
        vz6 vz6Var = this.d;
        boolean z = this.c;
        uy6 uy6Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = vz6Var.t.m0(16) && vz6Var.t.u() != null;
                    boolean z3 = vz6Var.t.m0(31) || vz6Var.t.m0(20);
                    uy6 q = vz6Var.q(uy6Var);
                    ji8 ji8Var = new ji8();
                    ji8Var.a.b(1);
                    ki8 b2 = ji8Var.b();
                    if (!z2) {
                        if (z3) {
                            vz6Var.e.getClass();
                            xp5 b3 = pqe.b(new UnsupportedOperationException());
                            b3.b(new zt4(b3, new rz6(vz6Var, q, z, b2), (byte) 0), new vf2(vz6Var, (byte) 3));
                            break;
                        } else {
                            rid.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    ifc.L(vz6Var.t);
                    if (z) {
                        vz6Var.n(q);
                        break;
                    }
                }
                break;
            default:
                axe.b(vz6Var.t, (vy6) obj);
                ifc.L(vz6Var.t);
                if (z) {
                    vz6Var.n(uy6Var);
                    break;
                }
                break;
        }
    }

    public rz6(vz6 vz6Var, uy6 uy6Var, boolean z, ki8 ki8Var) {
        this.d = vz6Var;
        this.b = uy6Var;
        this.c = z;
    }
}
