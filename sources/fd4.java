// default package

import android.content.Context;
import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fd4 implements xv8 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public fd4(ma7 ma7Var, kw8 kw8Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(ma7Var);
        this.c = new WeakReference(kw8Var);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    @Override // xv8
    public final void A(u4e u4eVar) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                kb0 kb0Var = (kb0) obj;
                kz kzVar = (kz) this.b;
                try {
                    ?? a = u4eVar.a(1);
                    int i = a;
                    if (u4eVar.a(2)) {
                        i = a + 1;
                    }
                    for (int i2 = 0; i2 < u4eVar.a.size(); i2++) {
                        int i3 = ((t4e) u4eVar.a.get(i2)).b.c;
                        if (i3 != 1 && i3 != 2) {
                            g09.q(i3, "Unsupported track type: ", "ExoPlayerAssetLoader");
                        }
                    }
                    if (i > 0) {
                        kzVar.c(i);
                        ((sd4) kb0Var.f).V(true);
                        break;
                    } else {
                        String a2 = j8h.a((Context) kb0Var.c, ((k14) kb0Var.d).a);
                        if (a2 != null && ht7.k(a2)) {
                            z = true;
                        }
                        kzVar.a(pe4.a(1001, new IllegalStateException(z ? "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems." : "The asset loader has no audio or video track to output.")));
                        break;
                    }
                } catch (RuntimeException e) {
                    kzVar.a(pe4.a(1000, e));
                    return;
                }
                break;
            case 1:
                break;
            default:
                ma7 a3 = a();
                if (a3 != null) {
                    a3.t();
                    if (((kw8) ((WeakReference) obj).get()) != null) {
                        a3.s = a3.s.a(u4eVar);
                        a3.c.a(true, false);
                        a3.d(new no6(u4eVar, (byte) 19));
                        break;
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void B(int i, yv8 yv8Var, yv8 yv8Var2) {
        r4e r4eVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                c17 c17Var = (c17) obj;
                if (i == 1) {
                    long j = c17Var.c;
                    if (j != -9223372036854775807L) {
                        c17Var.c(j, yv8Var.f);
                    }
                    c17Var.c = ((sd4) this.b).g() ? yv8Var2.f : -9223372036854775807L;
                    an.r(c17Var.e);
                    break;
                }
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) obj).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        int i2 = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        jv8 jv8Var = gw8Var.g;
                        int i3 = gw8Var.h;
                        boolean z2 = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i4 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i5 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z3 = gw8Var.u;
                        boolean z4 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z5 = gw8Var.x;
                        boolean z6 = gw8Var.y;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j2 = gw8Var.C;
                        long j3 = gw8Var.D;
                        long j4 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar2 = gw8Var.G;
                        try {
                            if (!nudVar.p()) {
                                r4eVar = r4eVar2;
                                if (sraVar.a.b >= nudVar.o()) {
                                    z = false;
                                    v2h.q(z);
                                    a.s = new gw8(bd4Var, i2, sraVar, yv8Var, yv8Var2, i, jv8Var, i3, z2, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z3, z4, i7, i8, i9, z5, z6, f67Var2, j2, j3, j4, u4eVar, r4eVar);
                                    a.c.a(true, true);
                                    eb7 eb7Var = (eb7) a.h.l.e;
                                    ma7 ma7Var = eb7Var.j;
                                    ma7Var.t();
                                    eb7Var.q0(ma7Var.t);
                                    break;
                                }
                            } else {
                                r4eVar = r4eVar2;
                            }
                            eb7 eb7Var2 = (eb7) a.h.l.e;
                            ma7 ma7Var2 = eb7Var2.j;
                            ma7Var2.t();
                            eb7Var2.q0(ma7Var2.t);
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        z = true;
                        v2h.q(z);
                        a.s = new gw8(bd4Var, i2, sraVar, yv8Var, yv8Var2, i, jv8Var, i3, z2, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z3, z4, i7, i8, i9, z5, z6, f67Var2, j2, j3, j4, u4eVar, r4eVar);
                        a.c.a(true, true);
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void C(f67 f67Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        int i = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i2 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        int i3 = gw8Var.h;
                        boolean z = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i4 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var2 = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i5 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z2 = gw8Var.u;
                        boolean z3 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z4 = gw8Var.x;
                        boolean z5 = gw8Var.y;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z, cleVar, nudVar, i4, f67Var2, f, f2, c20Var, i5, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            break;
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void D(f67 f67Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    gw8 gw8Var = a.s;
                    bd4 bd4Var = gw8Var.a;
                    int i = gw8Var.b;
                    sra sraVar = gw8Var.c;
                    yv8 yv8Var = gw8Var.d;
                    yv8 yv8Var2 = gw8Var.e;
                    int i2 = gw8Var.f;
                    jv8 jv8Var = gw8Var.g;
                    int i3 = gw8Var.h;
                    boolean z = gw8Var.i;
                    nud nudVar = gw8Var.j;
                    int i4 = gw8Var.k;
                    cle cleVar = gw8Var.l;
                    float f = gw8Var.n;
                    float f2 = gw8Var.o;
                    int i5 = gw8Var.p;
                    c20 c20Var = gw8Var.q;
                    f93 f93Var = gw8Var.r;
                    dl3 dl3Var = gw8Var.s;
                    int i6 = gw8Var.t;
                    boolean z2 = gw8Var.u;
                    boolean z3 = gw8Var.v;
                    int i7 = gw8Var.w;
                    boolean z4 = gw8Var.x;
                    boolean z5 = gw8Var.y;
                    int i8 = gw8Var.z;
                    int i9 = gw8Var.A;
                    f67 f67Var2 = gw8Var.B;
                    long j = gw8Var.C;
                    long j2 = gw8Var.D;
                    long j3 = gw8Var.E;
                    u4e u4eVar = gw8Var.F;
                    r4e r4eVar = gw8Var.G;
                    v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                    a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var2, j, j2, j3, u4eVar, r4eVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(f67Var);
                        break;
                    } catch (RemoteException e) {
                        flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void E(nud nudVar, int i) {
        yv8 yv8Var;
        u4e u4eVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                kz kzVar = (kz) this.b;
                kb0 kb0Var = (kb0) obj;
                try {
                    mud mudVar = new mud();
                    nudVar.n(0, mudVar);
                    if (!mudVar.j) {
                        if (kb0Var.a == 1) {
                            long j = mudVar.l;
                            kb0Var.b = j;
                            kb0Var.a = (j <= 0 || j == -9223372036854775807L) ? (byte) 3 : (byte) 2;
                            kzVar.f(j);
                        } else {
                            long j2 = kb0Var.b;
                            if (j2 != -9223372036854775807L) {
                                v2h.r(Math.abs(j2 - mudVar.l) <= 20000, "Unexpected duration change: old=%s, new=%s", kb0Var.b, mudVar.l);
                            }
                        }
                    }
                    break;
                } catch (RuntimeException e) {
                    kzVar.a(pe4.a(1000, e));
                    return;
                }
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    kw8 kw8Var = (kw8) ((WeakReference) obj).get();
                    if (kw8Var != null) {
                        sra R0 = kw8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            gw8 gw8Var = a.s;
                            bd4 bd4Var = gw8Var.a;
                            int i2 = gw8Var.b;
                            sra sraVar = gw8Var.c;
                            int i3 = gw8Var.f;
                            jv8 jv8Var = gw8Var.g;
                            int i4 = gw8Var.h;
                            boolean z2 = gw8Var.i;
                            nud nudVar2 = gw8Var.j;
                            int i5 = gw8Var.k;
                            cle cleVar = gw8Var.l;
                            f67 f67Var = gw8Var.m;
                            float f = gw8Var.n;
                            float f2 = gw8Var.o;
                            int i6 = gw8Var.p;
                            c20 c20Var = gw8Var.q;
                            f93 f93Var = gw8Var.r;
                            dl3 dl3Var = gw8Var.s;
                            int i7 = gw8Var.t;
                            boolean z3 = gw8Var.u;
                            boolean z4 = gw8Var.v;
                            int i8 = gw8Var.w;
                            boolean z5 = gw8Var.x;
                            boolean z6 = gw8Var.y;
                            int i9 = gw8Var.z;
                            int i10 = gw8Var.A;
                            f67 f67Var2 = gw8Var.B;
                            long j3 = gw8Var.C;
                            long j4 = gw8Var.D;
                            long j5 = gw8Var.E;
                            u4e u4eVar2 = gw8Var.F;
                            r4e r4eVar = gw8Var.G;
                            yv8 yv8Var2 = gw8Var.e;
                            yv8 yv8Var3 = R0.a;
                            if (nudVar2.p()) {
                                yv8Var = yv8Var2;
                                u4eVar = u4eVar2;
                            } else {
                                yv8Var = yv8Var2;
                                u4eVar = u4eVar2;
                                if (sraVar.a.b >= nudVar2.o()) {
                                    z = false;
                                    v2h.q(z);
                                    a.s = new gw8(bd4Var, i2, sraVar, yv8Var, yv8Var3, i3, jv8Var, i4, z2, cleVar, nudVar2, i5, f67Var, f, f2, c20Var, i6, f93Var, dl3Var, i7, z3, z4, i8, i9, i10, z5, z6, f67Var2, j3, j4, j5, u4eVar, r4eVar);
                                }
                            }
                            z = true;
                            v2h.q(z);
                            a.s = new gw8(bd4Var, i2, sraVar, yv8Var, yv8Var3, i3, jv8Var, i4, z2, cleVar, nudVar2, i5, f67Var, f, f2, c20Var, i6, f93Var, dl3Var, i7, z3, z4, i8, i9, i10, z5, z6, f67Var2, j3, j4, j5, u4eVar, r4eVar);
                        }
                        a.s = a.s.c(nudVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(nudVar);
                            break;
                        } catch (RemoteException e2) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e2);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void F(bd4 bd4Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void G(bd4 bd4Var) {
        String str;
        r4e r4eVar;
        boolean z;
        switch (this.a) {
            case 0:
                Throwable cause = bd4Var.getCause();
                if (!(cause instanceof de4) || ((de4) cause).a != 1) {
                    tp9 tp9Var = pe4.b;
                    int i = bd4Var.a;
                    if (i == -100) {
                        str = "ERROR_CODE_DISCONNECTED";
                    } else if (i == -6) {
                        str = "ERROR_CODE_NOT_SUPPORTED";
                    } else if (i == -4) {
                        str = "ERROR_CODE_PERMISSION_DENIED";
                    } else if (i == -3) {
                        str = "ERROR_CODE_BAD_VALUE";
                    } else if (i == -2) {
                        str = "ERROR_CODE_INVALID_STATE";
                    } else if (i == 7000) {
                        str = "ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED";
                    } else if (i != 7001) {
                        switch (i) {
                            case -110:
                                str = "ERROR_CODE_CONTENT_ALREADY_PLAYING";
                                break;
                            case -109:
                                str = "ERROR_CODE_END_OF_PLAYLIST";
                                break;
                            case -108:
                                str = "ERROR_CODE_SETUP_REQUIRED";
                                break;
                            case -107:
                                str = "ERROR_CODE_SKIP_LIMIT_REACHED";
                                break;
                            case -106:
                                str = "ERROR_CODE_NOT_AVAILABLE_IN_REGION";
                                break;
                            case -105:
                                str = "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED";
                                break;
                            case -104:
                                str = "ERROR_CODE_CONCURRENT_STREAM_LIMIT";
                                break;
                            case -103:
                                str = "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED";
                                break;
                            case -102:
                                str = "ERROR_CODE_AUTHENTICATION_EXPIRED";
                                break;
                            default:
                                switch (i) {
                                    case 1000:
                                        str = "ERROR_CODE_UNSPECIFIED";
                                        break;
                                    case 1001:
                                        str = "ERROR_CODE_REMOTE_ERROR";
                                        break;
                                    case 1002:
                                        str = "ERROR_CODE_BEHIND_LIVE_WINDOW";
                                        break;
                                    case 1003:
                                        str = "ERROR_CODE_TIMEOUT";
                                        break;
                                    case 1004:
                                        str = "ERROR_CODE_FAILED_RUNTIME_CHECK";
                                        break;
                                    default:
                                        switch (i) {
                                            case 2000:
                                                str = "ERROR_CODE_IO_UNSPECIFIED";
                                                break;
                                            case 2001:
                                                str = "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
                                                break;
                                            case 2002:
                                                str = "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
                                                break;
                                            case 2003:
                                                str = "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
                                                break;
                                            case 2004:
                                                str = "ERROR_CODE_IO_BAD_HTTP_STATUS";
                                                break;
                                            case 2005:
                                                str = "ERROR_CODE_IO_FILE_NOT_FOUND";
                                                break;
                                            case 2006:
                                                str = "ERROR_CODE_IO_NO_PERMISSION";
                                                break;
                                            case 2007:
                                                str = "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
                                                break;
                                            case 2008:
                                                str = "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
                                                break;
                                            default:
                                                switch (i) {
                                                    case 3001:
                                                        str = "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
                                                        break;
                                                    case 3002:
                                                        str = "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
                                                        break;
                                                    case 3003:
                                                        str = "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
                                                        break;
                                                    case 3004:
                                                        str = "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case 4001:
                                                                str = "ERROR_CODE_DECODER_INIT_FAILED";
                                                                break;
                                                            case 4002:
                                                                str = "ERROR_CODE_DECODER_QUERY_FAILED";
                                                                break;
                                                            case 4003:
                                                                str = "ERROR_CODE_DECODING_FAILED";
                                                                break;
                                                            case 4004:
                                                                str = "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
                                                                break;
                                                            case 4005:
                                                                str = "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
                                                                break;
                                                            case 4006:
                                                                str = "ERROR_CODE_DECODING_RESOURCES_RECLAIMED";
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case 5001:
                                                                        str = "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
                                                                        break;
                                                                    case 5002:
                                                                        str = "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
                                                                        break;
                                                                    case 5003:
                                                                        str = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED";
                                                                        break;
                                                                    case 5004:
                                                                        str = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED";
                                                                        break;
                                                                    default:
                                                                        switch (i) {
                                                                            case 6000:
                                                                                str = "ERROR_CODE_DRM_UNSPECIFIED";
                                                                                break;
                                                                            case 6001:
                                                                                str = "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
                                                                                break;
                                                                            case 6002:
                                                                                str = "ERROR_CODE_DRM_PROVISIONING_FAILED";
                                                                                break;
                                                                            case 6003:
                                                                                str = "ERROR_CODE_DRM_CONTENT_ERROR";
                                                                                break;
                                                                            case 6004:
                                                                                str = "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
                                                                                break;
                                                                            case 6005:
                                                                                str = "ERROR_CODE_DRM_DISALLOWED_OPERATION";
                                                                                break;
                                                                            case 6006:
                                                                                str = "ERROR_CODE_DRM_SYSTEM_ERROR";
                                                                                break;
                                                                            case 6007:
                                                                                str = "ERROR_CODE_DRM_DEVICE_REVOKED";
                                                                                break;
                                                                            case 6008:
                                                                                str = "ERROR_CODE_DRM_LICENSE_EXPIRED";
                                                                                break;
                                                                            default:
                                                                                if (i < 1000000) {
                                                                                    str = "invalid error code";
                                                                                    break;
                                                                                } else {
                                                                                    str = "custom error code";
                                                                                    break;
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                    } else {
                        str = "ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED";
                    }
                    Object obj = tp9Var.get(str);
                    ((kz) this.b).a(pe4.a(((Integer) (obj != null ? obj : 1000)).intValue(), bd4Var));
                    break;
                } else {
                    flf.e("ExoPlayerAssetLoader", "Releasing the player timed out.", bd4Var);
                    break;
                }
                break;
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        int i2 = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i3 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        int i4 = gw8Var.h;
                        boolean z2 = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i5 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i6 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i7 = gw8Var.t;
                        boolean z3 = gw8Var.u;
                        boolean z4 = gw8Var.v;
                        int i8 = gw8Var.w;
                        boolean z5 = gw8Var.x;
                        boolean z6 = gw8Var.y;
                        int i9 = gw8Var.z;
                        int i10 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar2 = gw8Var.G;
                        try {
                            if (!nudVar.p()) {
                                r4eVar = r4eVar2;
                                if (sraVar.a.b >= nudVar.o()) {
                                    z = false;
                                    v2h.q(z);
                                    a.s = new gw8(bd4Var, i2, sraVar, yv8Var, yv8Var2, i3, jv8Var, i4, z2, cleVar, nudVar, i5, f67Var, f, f2, c20Var, i6, f93Var, dl3Var, i7, z3, z4, i8, i9, i10, z5, z6, f67Var2, j, j2, j3, u4eVar, r4eVar);
                                    a.c.a(true, true);
                                    eb7 eb7Var = (eb7) a.h.l.e;
                                    ma7 ma7Var = eb7Var.j;
                                    ma7Var.t();
                                    eb7Var.q0(ma7Var.t);
                                    break;
                                }
                            } else {
                                r4eVar = r4eVar2;
                            }
                            eb7 eb7Var2 = (eb7) a.h.l.e;
                            ma7 ma7Var2 = eb7Var2.j;
                            ma7Var2.t();
                            eb7Var2.q0(ma7Var2.t);
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        z = true;
                        v2h.q(z);
                        a.s = new gw8(bd4Var, i2, sraVar, yv8Var, yv8Var2, i3, jv8Var, i4, z2, cleVar, nudVar, i5, f67Var, f, f2, c20Var, i6, f93Var, dl3Var, i7, z3, z4, i8, i9, i10, z5, z6, f67Var2, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void H(up9 up9Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void I(int i, boolean z) {
        byte b = this.a;
    }

    @Override // xv8
    public final void K(jv8 jv8Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        int i = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i2 = gw8Var.f;
                        int i3 = gw8Var.h;
                        boolean z = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i4 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i5 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z2 = gw8Var.u;
                        boolean z3 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z4 = gw8Var.x;
                        boolean z5 = gw8Var.y;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var2, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                        try {
                            eb7 eb7Var = (eb7) a.h.l.e;
                            ma7 ma7Var = eb7Var.j;
                            ma7Var.t();
                            eb7Var.q0(ma7Var.t);
                            break;
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void L(vv8 vv8Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        a.f(vv8Var);
                        break;
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void M(ys7 ys7Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void N(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        a.d(new ho0(i, i2, (byte) 3));
                        break;
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                sd4 sd4Var = (sd4) this.b;
                c17 c17Var = (c17) obj;
                k46 k46Var = c17Var.e;
                if (z) {
                    c17Var.c = sd4Var.j();
                } else {
                    long j = sd4Var.j();
                    long j2 = c17Var.c;
                    if (j2 != -9223372036854775807L && j > j2) {
                        c17Var.c(j2, j);
                    }
                    c17Var.c = -9223372036854775807L;
                }
                an.r(k46Var);
                if (!z) {
                    an.i3(k46Var, 60000L);
                    break;
                }
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) obj).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        int i = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i2 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        int i3 = gw8Var.h;
                        boolean z2 = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i4 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i5 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z3 = gw8Var.u;
                        boolean z4 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z5 = gw8Var.y;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j3 = gw8Var.C;
                        long j4 = gw8Var.D;
                        long j5 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z2, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z3, z4, i7, i8, i9, z, z5, f67Var2, j3, j4, j5, u4eVar, r4eVar);
                        a.c.a(true, true);
                        try {
                            eb7 eb7Var = (eb7) a.h.l.e;
                            ma7 ma7Var = eb7Var.j;
                            ma7Var.t();
                            eb7Var.q0(ma7Var.t);
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    public final ma7 a() {
        return (ma7) ((WeakReference) this.b).get();
    }

    @Override // xv8
    public final void b(cle cleVar) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    gw8 gw8Var = a.s;
                    bd4 bd4Var = gw8Var.a;
                    int i = gw8Var.b;
                    sra sraVar = gw8Var.c;
                    yv8 yv8Var = gw8Var.d;
                    yv8 yv8Var2 = gw8Var.e;
                    int i2 = gw8Var.f;
                    jv8 jv8Var = gw8Var.g;
                    int i3 = gw8Var.h;
                    boolean z = gw8Var.i;
                    nud nudVar = gw8Var.j;
                    int i4 = gw8Var.k;
                    f67 f67Var = gw8Var.m;
                    float f = gw8Var.n;
                    float f2 = gw8Var.o;
                    int i5 = gw8Var.p;
                    c20 c20Var = gw8Var.q;
                    f93 f93Var = gw8Var.r;
                    dl3 dl3Var = gw8Var.s;
                    int i6 = gw8Var.t;
                    boolean z2 = gw8Var.u;
                    boolean z3 = gw8Var.v;
                    int i7 = gw8Var.w;
                    boolean z4 = gw8Var.x;
                    boolean z5 = gw8Var.y;
                    int i8 = gw8Var.z;
                    int i9 = gw8Var.A;
                    f67 f67Var2 = gw8Var.B;
                    long j = gw8Var.C;
                    long j2 = gw8Var.D;
                    long j3 = gw8Var.E;
                    u4e u4eVar = gw8Var.F;
                    r4e r4eVar = gw8Var.G;
                    v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                    a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var2, j, j2, j3, u4eVar, r4eVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void c(int i) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        a.s = gw8Var.b(gw8Var.w, i, gw8Var.v);
                        a.c.a(true, true);
                        try {
                            eb7 eb7Var = (eb7) a.h.l.e;
                            ma7 ma7Var = eb7Var.j;
                            ma7Var.t();
                            eb7Var.q0(ma7Var.t);
                            break;
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void d(wv8 wv8Var) {
        byte b = this.a;
    }

    @Override // xv8
    public final void e(boolean z) {
        byte b = this.a;
    }

    @Override // xv8
    public final void f(int i) {
        byte b = this.a;
    }

    @Override // xv8
    public final void g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        int i2 = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i3 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        boolean z = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i4 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i5 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z2 = gw8Var.u;
                        boolean z3 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z4 = gw8Var.x;
                        boolean z5 = gw8Var.y;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(bd4Var, i2, sraVar, yv8Var, yv8Var2, i3, jv8Var, i, z, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var2, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            break;
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void h(int i) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        int i2 = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i3 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        int i4 = gw8Var.h;
                        boolean z = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i5 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z2 = gw8Var.u;
                        boolean z3 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z4 = gw8Var.x;
                        boolean z5 = gw8Var.y;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(bd4Var, i2, sraVar, yv8Var, yv8Var2, i3, jv8Var, i4, z, cleVar, nudVar, i5, f67Var, f, f2, c20Var, i, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var2, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            break;
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void k(boolean z) {
        byte b = this.a;
    }

    @Override // xv8
    public final void l(c20 c20Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        int i = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i2 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        int i3 = gw8Var.h;
                        boolean z = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i4 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i5 = gw8Var.p;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z2 = gw8Var.u;
                        boolean z3 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z4 = gw8Var.x;
                        boolean z5 = gw8Var.y;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var2, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                        try {
                            eb7 eb7Var = (eb7) a.h.l.e;
                            ma7 ma7Var = eb7Var.j;
                            ma7Var.t();
                            ma7Var.t.H().getClass();
                            ((u97) eb7Var.p.b).a.setPlaybackToLocal(c20Var.b());
                            break;
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void n(r4e r4eVar) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(r4eVar);
                        a.c.a(true, true);
                        a.d(new no6(r4eVar, (byte) 21));
                        break;
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    fa7 fa7Var = a.g.b;
                    r06 K = fa7Var.K();
                    for (int i = 0; i < K.size(); i++) {
                        l97 l97Var = (l97) K.get(i);
                        fa7Var.L0();
                        a.c(l97Var, new no6((byte) 20));
                    }
                    break;
                }
                break;
        }
    }

    @Override // xv8
    public final void p(boolean z) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        int i = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i2 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        int i3 = gw8Var.h;
                        boolean z2 = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i4 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i5 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z3 = gw8Var.u;
                        boolean z4 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z5 = gw8Var.x;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z2, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z3, z4, i7, i8, i9, z5, z, f67Var2, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void q(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        a.s = gw8Var.b(i, gw8Var.z, z);
                        a.c.a(true, true);
                        try {
                            eb7 eb7Var = (eb7) a.h.l.e;
                            ma7 ma7Var = eb7Var.j;
                            ma7Var.t();
                            eb7Var.q0(ma7Var.t);
                            break;
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void r(float f) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    gw8 gw8Var = a.s;
                    bd4 bd4Var = gw8Var.a;
                    int i = gw8Var.b;
                    sra sraVar = gw8Var.c;
                    yv8 yv8Var = gw8Var.d;
                    yv8 yv8Var2 = gw8Var.e;
                    int i2 = gw8Var.f;
                    jv8 jv8Var = gw8Var.g;
                    int i3 = gw8Var.h;
                    boolean z = gw8Var.i;
                    nud nudVar = gw8Var.j;
                    int i4 = gw8Var.k;
                    cle cleVar = gw8Var.l;
                    f67 f67Var = gw8Var.m;
                    float f2 = gw8Var.n;
                    int i5 = gw8Var.p;
                    c20 c20Var = gw8Var.q;
                    f93 f93Var = gw8Var.r;
                    dl3 dl3Var = gw8Var.s;
                    int i6 = gw8Var.t;
                    boolean z2 = gw8Var.u;
                    boolean z3 = gw8Var.v;
                    int i7 = gw8Var.w;
                    boolean z4 = gw8Var.x;
                    boolean z5 = gw8Var.y;
                    int i8 = gw8Var.z;
                    int i9 = gw8Var.A;
                    f67 f67Var2 = gw8Var.B;
                    long j = gw8Var.C;
                    long j2 = gw8Var.D;
                    long j3 = gw8Var.E;
                    u4e u4eVar = gw8Var.F;
                    r4e r4eVar = gw8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                    a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var2, j, j2, j3, u4eVar, r4eVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void s(int i, x57 x57Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i2 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        int i3 = gw8Var.h;
                        boolean z = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i4 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i5 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z2 = gw8Var.u;
                        boolean z3 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z4 = gw8Var.x;
                        boolean z5 = gw8Var.y;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var2, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(x57Var);
                            break;
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void u(int i) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    kw8 kw8Var = (kw8) ((WeakReference) this.c).get();
                    if (kw8Var != null) {
                        gw8 gw8Var = a.s;
                        bd4 U = kw8Var.U();
                        int i2 = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i3 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        int i4 = gw8Var.h;
                        boolean z = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i5 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i6 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i7 = gw8Var.t;
                        boolean z2 = gw8Var.u;
                        boolean z3 = gw8Var.v;
                        int i8 = gw8Var.w;
                        boolean z4 = gw8Var.y;
                        int i9 = gw8Var.z;
                        f67 f67Var2 = gw8Var.B;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        boolean z5 = false;
                        if (i == 3 && z3 && i9 == 0) {
                            z5 = true;
                        }
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(U, i2, sraVar, yv8Var, yv8Var2, i3, jv8Var, i4, z, cleVar, nudVar, i5, f67Var, f, f2, c20Var, i6, f93Var, dl3Var, i7, z2, z3, i8, i9, i, z5, z4, f67Var2, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                        try {
                            s90 s90Var = a.h.l;
                            kw8Var.U();
                            eb7 eb7Var = (eb7) s90Var.e;
                            ma7 ma7Var = eb7Var.j;
                            ma7Var.t();
                            eb7Var.q0(ma7Var.t);
                            break;
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void w(boolean z) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        int i = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i2 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        int i3 = gw8Var.h;
                        nud nudVar = gw8Var.j;
                        int i4 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i5 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        f93 f93Var = gw8Var.r;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z2 = gw8Var.u;
                        boolean z3 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z4 = gw8Var.x;
                        boolean z5 = gw8Var.y;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var2, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            break;
                        } catch (RemoteException e) {
                            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // xv8
    public final void y(f93 f93Var) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                ma7 a = a();
                if (a != null) {
                    a.t();
                    if (((kw8) ((WeakReference) this.c).get()) != null) {
                        gw8 gw8Var = a.s;
                        bd4 bd4Var = gw8Var.a;
                        int i = gw8Var.b;
                        sra sraVar = gw8Var.c;
                        yv8 yv8Var = gw8Var.d;
                        yv8 yv8Var2 = gw8Var.e;
                        int i2 = gw8Var.f;
                        jv8 jv8Var = gw8Var.g;
                        int i3 = gw8Var.h;
                        boolean z = gw8Var.i;
                        nud nudVar = gw8Var.j;
                        int i4 = gw8Var.k;
                        cle cleVar = gw8Var.l;
                        f67 f67Var = gw8Var.m;
                        float f = gw8Var.n;
                        float f2 = gw8Var.o;
                        int i5 = gw8Var.p;
                        c20 c20Var = gw8Var.q;
                        dl3 dl3Var = gw8Var.s;
                        int i6 = gw8Var.t;
                        boolean z2 = gw8Var.u;
                        boolean z3 = gw8Var.v;
                        int i7 = gw8Var.w;
                        boolean z4 = gw8Var.x;
                        boolean z5 = gw8Var.y;
                        int i8 = gw8Var.z;
                        int i9 = gw8Var.A;
                        f67 f67Var2 = gw8Var.B;
                        long j = gw8Var.C;
                        long j2 = gw8Var.D;
                        long j3 = gw8Var.E;
                        u4e u4eVar = gw8Var.F;
                        r4e r4eVar = gw8Var.G;
                        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
                        a.s = new gw8(bd4Var, i, sraVar, yv8Var, yv8Var2, i2, jv8Var, i3, z, cleVar, nudVar, i4, f67Var, f, f2, c20Var, i5, f93Var, dl3Var, i6, z2, z3, i7, i8, i9, z4, z5, f67Var2, j, j2, j3, u4eVar, r4eVar);
                        a.c.a(true, true);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fd4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void C0() {
    }

    private final void D0() {
    }

    private final void A0(int i) {
    }

    private final void B0(int i) {
    }

    private final void E0(int i) {
    }

    private final void F0(int i) {
    }

    private final void G0(boolean z) {
    }

    private final void H0(boolean z) {
    }

    private final void I0(boolean z) {
    }

    private final void J(f93 f93Var) {
    }

    private final void J0(boolean z) {
    }

    private final void K0(boolean z) {
    }

    private final void O(up9 up9Var) {
    }

    private final void O0(r4e r4eVar) {
    }

    private final void P0(r4e r4eVar) {
    }

    private final void Q(up9 up9Var) {
    }

    private final void Q0(u4e u4eVar) {
    }

    private final void R(wv8 wv8Var) {
    }

    private final void R0(cle cleVar) {
    }

    private final void S(wv8 wv8Var) {
    }

    private final void S0(cle cleVar) {
    }

    private final void T(wv8 wv8Var) {
    }

    private final void T0(float f) {
    }

    private final void U(boolean z) {
    }

    private final void U0(float f) {
    }

    private final void V(boolean z) {
    }

    private final void W(boolean z) {
    }

    private final void X(boolean z) {
    }

    private final void Y(boolean z) {
    }

    private final void Z(boolean z) {
    }

    private final void c0(f67 f67Var) {
    }

    private final void d0(f67 f67Var) {
    }

    private final void e0(ys7 ys7Var) {
    }

    private final void f0(ys7 ys7Var) {
    }

    private final void g0(ys7 ys7Var) {
    }

    private final void i(c20 c20Var) {
    }

    private final void j(c20 c20Var) {
    }

    private final void j0(jv8 jv8Var) {
    }

    private final void k0(jv8 jv8Var) {
    }

    private final void l0(int i) {
    }

    private final void m(int i) {
    }

    private final void m0(int i) {
    }

    private final void n0(int i) {
    }

    private final void o(int i) {
    }

    private final void o0(int i) {
    }

    private final void p0(bd4 bd4Var) {
    }

    private final void q0(bd4 bd4Var) {
    }

    private final void r0(bd4 bd4Var) {
    }

    private final void s0(bd4 bd4Var) {
    }

    private final void t(vv8 vv8Var) {
    }

    private final void v(vv8 vv8Var) {
    }

    private final void w0(f67 f67Var) {
    }

    private final void x(f93 f93Var) {
    }

    private final void x0(f67 f67Var) {
    }

    private final void y0(int i) {
    }

    private final void z(up9 up9Var) {
    }

    private final void L0(int i, int i2) {
    }

    private final void M0(int i, int i2) {
    }

    private final void N0(nud nudVar, int i) {
    }

    private final void a0(int i, x57 x57Var) {
    }

    private final void b0(int i, x57 x57Var) {
    }

    private final void h0(int i, boolean z) {
    }

    private final void i0(int i, boolean z) {
    }

    private final void t0(int i, boolean z) {
    }

    private final void u0(int i, boolean z) {
    }

    private final void v0(int i, boolean z) {
    }

    private final void z0(int i, yv8 yv8Var, yv8 yv8Var2) {
    }
}
