// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ia7 implements x15 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ l97 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ma7 d;

    public ia7(ma7 ma7Var, l97 l97Var, boolean z) {
        this.d = ma7Var;
        this.b = l97Var;
        this.c = z;
    }

    @Override // x15
    public final void g(Throwable th) {
        switch (this.a) {
            case 0:
                flf.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                break;
            default:
                if (th instanceof UnsupportedOperationException) {
                    flf.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    flf.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                ma7 ma7Var = this.d;
                ufe.N(ma7Var.t);
                if (this.c) {
                    ma7Var.n(this.b);
                    break;
                }
                break;
        }
    }

    @Override // x15
    public final void onSuccess(Object obj) {
        byte b = this.a;
        ma7 ma7Var = this.d;
        boolean z = this.c;
        l97 l97Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    boolean z2 = ma7Var.t.m0(16) && ma7Var.t.u() != null;
                    boolean z3 = ma7Var.t.m0(31) || ma7Var.t.m0(20);
                    l97 q = ma7Var.q(l97Var);
                    uv8 uv8Var = new uv8();
                    uv8Var.a.b(1);
                    vv8 b2 = uv8Var.b();
                    if (!z2) {
                        if (z3) {
                            ma7Var.e.getClass();
                            f06 b3 = wtg.b(new UnsupportedOperationException());
                            b3.b(new y15(b3, new ia7(ma7Var, q, z, b2), (byte) 0), new ti2(ma7Var, (byte) 2));
                            break;
                        } else {
                            flf.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        }
                    }
                    ufe.N(ma7Var.t);
                    if (z) {
                        ma7Var.n(q);
                        break;
                    }
                }
                break;
            default:
                xzg.b(ma7Var.t, (m97) obj);
                ufe.N(ma7Var.t);
                if (z) {
                    ma7Var.n(l97Var);
                    break;
                }
                break;
        }
    }

    public ia7(ma7 ma7Var, l97 l97Var, boolean z, vv8 vv8Var) {
        this.d = ma7Var;
        this.b = l97Var;
        this.c = z;
    }
}
