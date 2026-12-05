// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fcf implements ks2, a43, hg9, kac, pce, ql5, l39, IMapsProvider, pgc, fd2, hpc, n40 {
    public static fcf G;
    public static fcf b;
    public final /* synthetic */ byte a;
    public static final fcf c = new fcf(1);
    public static final fcf d = new fcf(2);
    public static final fcf e = new fcf(3);
    public static final /* synthetic */ fcf f = new fcf(4);
    public static final fcf h = new fcf(5);
    public static final fcf n = new fcf(6);
    public static final /* synthetic */ fcf r = new fcf(7);
    public static final fcf s = new fcf(8);
    public static final fcf w = new fcf(9);
    public static final fcf x = new fcf(10);
    public static final /* synthetic */ fcf y = new fcf(11);
    public static final fcf E = new fcf(12);
    public static final /* synthetic */ fcf F = new fcf(13);

    public /* synthetic */ fcf(byte b2) {
        this.a = b2;
    }

    public static void j(z8d z8dVar, boolean z) {
        qs0 qs0Var;
        ct9 ct9Var;
        q8d g = t8d.g(z8dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(z8dVar.a);
        sb.append(": engine process died");
        io9.r(z ? ", restarting" : "", sb);
        if (z && g != null && (ct9Var = g.y) != null) {
            if (!ct9Var.h0 || ct9Var.a0 == null) {
                return;
            }
            ct9Var.t0();
            ct9Var.s0();
            return;
        }
        if (!z || g == null || (qs0Var = g.p) == null || !qs0Var.G) {
            return;
        }
        qs0Var.g();
        qs0Var.f();
    }

    public static synchronized void n() {
        synchronized (fcf.class) {
            if (b == null) {
                b = new fcf((byte) 0);
            }
        }
    }

    @Override // fd2
    public final boolean B1(pm pmVar) {
        return false;
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // fd2
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // fd2
    public final qk8 K1() {
        return null;
    }

    @Override // fd2
    public final boolean M1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean N() {
        return false;
    }

    @Override // fd2
    public final String N0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int O() {
        return 0;
    }

    @Override // fd2
    public final int Q(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // fd2
    public final boolean S1(e97 e97Var) {
        return true;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // ks2
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 1:
                Object f2 = rn2Var.f(new c79(me0.class, Executor.class));
                f2.getClass();
                return new q74((Executor) f2);
            default:
                return new i6e((al7) rn2Var.a(al7.class));
        }
    }

    @Override // fd2
    public final boolean X1(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    public final void a(q54 q54Var) {
        q54Var.a(eve.class, k7e.a);
        q54Var.a(z5f.class, yje.a);
        q54Var.a(fve.class, o7e.a);
        q54Var.a(xve.class, z7e.a);
        q54Var.a(lve.class, y7e.a);
        q54Var.a(tve.class, i8e.a);
        q54Var.a(jqe.class, h3e.a);
        q54Var.a(gqe.class, d3e.a);
        q54Var.a(gse.class, j5e.a);
        q54Var.a(q4f.class, phe.a);
        q54Var.a(fqe.class, x2e.a);
        q54Var.a(xpe.class, r2e.a);
        q54Var.a(qxe.class, eae.a);
        q54Var.a(w8f.class, s4e.a);
        q54Var.a(nre.class, d5e.a);
        q54Var.a(hre.class, m4e.a);
        q54Var.a(rxe.class, mae.a);
        q54Var.a(d4f.class, ahe.a);
        q54Var.a(e4f.class, fhe.a);
        q54Var.a(y3f.class, tge.a);
        q54Var.a(pwe.class, k9e.a);
        q54Var.a(r8f.class, uyd.a);
        q54Var.a(xwe.class, p9e.a);
        q54Var.a(zxe.class, rae.a);
        q54Var.a(nye.class, cbe.a);
        q54Var.a(fye.class, abe.a);
        q54Var.a(eye.class, sae.a);
        q54Var.a(k1f.class, tce.a);
        q54Var.a(fp6.class, yce.a);
        q54Var.a(y1f.class, kde.a);
        q54Var.a(t1f.class, ede.a);
        q54Var.a(owe.class, g9e.a);
        q54Var.a(z1f.class, pde.a);
        q54Var.a(j2f.class, wee.a);
        q54Var.a(o2f.class, bfe.a);
        q54Var.a(p2f.class, lfe.a);
        q54Var.a(p3f.class, hge.a);
        q54Var.a(o3f.class, nge.a);
        q54Var.a(f1f.class, ibe.a);
        q54Var.a(jte.class, y6e.a);
        q54Var.a(f0f.class, ece.a);
        q54Var.a(cze.class, xbe.a);
        q54Var.a(v0f.class, kce.a);
        q54Var.a(l4f.class, khe.a);
        q54Var.a(l6f.class, uke.a);
        q54Var.a(wme.class, tzd.a);
        q54Var.a(jme.class, izd.a);
        q54Var.a(dme.class, ezd.a);
        q54Var.a(ome.class, ozd.a);
        q54Var.a(hne.class, x0e.a);
        q54Var.a(bne.class, r0e.a);
        q54Var.a(nne.class, b1e.a);
        q54Var.a(yne.class, j1e.a);
        q54Var.a(doe.class, o1e.a);
        q54Var.a(hoe.class, s1e.a);
        q54Var.a(roe.class, y1e.a);
        q54Var.a(krd.class, cyd.a);
        q54Var.a(wrd.class, kyd.a);
        q54Var.a(prd.class, iyd.a);
        q54Var.a(qse.class, m6e.a);
        q54Var.a(oqe.class, o3e.a);
        q54Var.a(fnd.class, fsd.a);
        q54Var.a(xmd.class, ksd.a);
        q54Var.a(vqe.class, z3e.a);
        q54Var.a(qnd.class, osd.a);
        q54Var.a(lnd.class, tsd.a);
        q54Var.a(jpd.class, xud.a);
        q54Var.a(bpd.class, dvd.a);
        q54Var.a(znd.class, xsd.a);
        q54Var.a(und.class, dtd.a);
        q54Var.a(tpd.class, hvd.a);
        q54Var.a(mpd.class, mvd.a);
        q54Var.a(aqd.class, vvd.a);
        q54Var.a(ypd.class, zvd.a);
        q54Var.a(hrd.class, qxd.a);
        q54Var.a(erd.class, wxd.a);
        q54Var.a(lqd.class, fwd.a);
        q54Var.a(fqd.class, nwd.a);
        q54Var.a(sqd.class, vwd.a);
        q54Var.a(pqd.class, bxd.a);
        q54Var.a(w7f.class, iie.a);
        q54Var.a(t6f.class, s3e.a);
        q54Var.a(j7f.class, b9e.a);
        q54Var.a(f7f.class, w8e.a);
        q54Var.a(x6f.class, x4e.a);
        q54Var.a(s7f.class, aie.a);
        q54Var.a(k7f.class, uhe.a);
        q54Var.a(x7f.class, nie.a);
        q54Var.a(y6f.class, n5e.a);
        q54Var.a(i8f.class, dle.a);
        q54Var.a(h8f.class, jle.a);
        q54Var.a(e8f.class, cle.a);
        q54Var.a(r4f.class, fje.a);
        q54Var.a(lse.class, u5e.a);
        q54Var.a(rte.class, f7e.a);
        q54Var.a(yle.class, yyd.a);
        q54Var.a(sre.class, i5e.a);
        q54Var.a(vse.class, s6e.a);
        q54Var.a(bre.class, f4e.a);
        q54Var.a(hwe.class, r8e.a);
        q54Var.a(yve.class, n8e.a);
        q54Var.a(rmd.class, csd.a);
        q54Var.a(a6f.class, eke.a);
        q54Var.a(k6f.class, qke.a);
        q54Var.a(h6f.class, jke.a);
        q54Var.a(sle.class, oyd.a);
        q54Var.a(rpe.class, k2e.a);
        q54Var.a(kpe.class, e2e.a);
        q54Var.a(soe.class, d2e.a);
        q54Var.a(cxe.class, t9e.a);
        q54Var.a(lxe.class, aae.a);
        q54Var.a(dxe.class, z9e.a);
        q54Var.a(xod.class, kud.a);
        q54Var.a(sod.class, qud.a);
        q54Var.a(y2f.class, mfe.a);
        q54Var.a(j3f.class, bge.a);
        q54Var.a(c3f.class, qfe.a);
        q54Var.a(d3f.class, age.a);
        q54Var.a(ard.class, hxd.a);
        q54Var.a(vqd.class, nxd.a);
        q54Var.a(m5f.class, sje.a);
        q54Var.a(i5f.class, mje.a);
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        ui6 ui6Var = asd.H;
        wjd wjdVar = (wjd) ((iuf) obj).k();
        wjdVar.W(wjdVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // kac
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // fd2
    public final boolean b() {
        return false;
    }

    @Override // hpc
    public final epc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        return new i0a();
    }

    @Override // fd2
    public final boolean c0() {
        return false;
    }

    public final l7f e(mr4 mr4Var) {
        byte b2;
        byte b3;
        String str = mr4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new ds(b3);
                case "application/x-icy":
                    return new tp5();
                case "application/id3":
                    return new yp5(null);
                case "application/x-emsg":
                    return new ds(b2);
                case "application/x-scte35":
                    return new iwa();
            }
        }
        zf6.i(a10.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // hpc
    public final /* synthetic */ epc f(zj2 zj2Var, b43 b43Var) {
        return wub.a(this, zj2Var, b43Var);
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // l39
    public final Object get() {
        return new qi5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748942;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // ql5
    public final p48 i(ml5 ml5Var, il5 il5Var) {
        return new pl5(ml5Var, il5Var);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (ep6.class) {
            ep6.a(context);
        }
    }

    @Override // fd2
    public final boolean j1() {
        return false;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final /* synthetic */ boolean k1(e97 e97Var) {
        return cq1.a(e97Var);
    }

    @Override // fd2
    public final boolean k2(int i) {
        return false;
    }

    @Override // fd2
    public final boolean l1(ld2 ld2Var, int i) {
        return false;
    }

    @Override // fd2
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final zn5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        rxe.a(openRawResource);
                        rxe.a(byteArrayOutputStream);
                        vo6 vo6Var = new vo6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        r45 r45Var = new r45();
                        r45Var.a = vo6Var;
                        return r45Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    rxe.a(openRawResource);
                    rxe.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
    }

    public final boolean m(mr4 mr4Var) {
        String str = mr4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // fd2
    public final ntb n2() {
        return null;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final vn5 newCameraUpdateLatLng(do5 do5Var) {
        LatLng latLng = new LatLng(do5Var.a, do5Var.b);
        try {
            iod iodVar = k3e.a;
            n4f.i(iodVar, "CameraUpdateFactory is not initialized");
            Parcel R = iodVar.R();
            rtd.b(R, latLng);
            Parcel Q = iodVar.Q(R, 8);
            dp5 T = ix7.T(Q.readStrongBinder());
            Q.recycle();
            return new n45(new p35(T));
        } catch (RemoteException e2) {
            b8d.j(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final vn5 newCameraUpdateLatLngBounds(xn5 xn5Var, int i) {
        LatLngBounds latLngBounds = ((o45) xn5Var).a;
        try {
            iod iodVar = k3e.a;
            n4f.i(iodVar, "CameraUpdateFactory is not initialized");
            Parcel R = iodVar.R();
            rtd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = iodVar.Q(R, 10);
            dp5 T = ix7.T(Q.readStrongBinder());
            Q.recycle();
            return new n45(new p35(T));
        } catch (RemoteException e2) {
            b8d.j(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final vn5 newCameraUpdateLatLngZoom(do5 do5Var, float f2) {
        LatLng latLng = new LatLng(do5Var.a, do5Var.b);
        try {
            iod iodVar = k3e.a;
            n4f.i(iodVar, "CameraUpdateFactory is not initialized");
            Parcel R = iodVar.R();
            rtd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = iodVar.Q(R, 9);
            dp5 T = ix7.T(Q.readStrongBinder());
            Q.recycle();
            return new n45(new p35(T));
        } catch (RemoteException e2) {
            b8d.j(e2);
            return null;
        }
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final wn5 onCreateCircleOptions() {
        ap3 ap3Var = new ap3();
        oj2 oj2Var = new oj2();
        oj2Var.a = null;
        oj2Var.b = 0.0d;
        oj2Var.c = 10.0f;
        oj2Var.d = -16777216;
        oj2Var.e = 0;
        oj2Var.f = 0.0f;
        oj2Var.h = true;
        oj2Var.n = false;
        oj2Var.r = null;
        ap3Var.a = oj2Var;
        return ap3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final yn5 onCreateLatLngBoundsBuilder() {
        or3 or3Var = new or3();
        w36 w36Var = new w36((byte) 0);
        w36Var.b = Double.POSITIVE_INFINITY;
        w36Var.c = Double.NEGATIVE_INFINITY;
        w36Var.d = Double.NaN;
        w36Var.e = Double.NaN;
        or3Var.a = w36Var;
        return or3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ao5 onCreateMapView(Context context) {
        rn2 rn2Var = new rn2((byte) 6, false);
        rn2Var.b = new fu(rn2Var, context);
        return rn2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final bo5 onCreateMarkerOptions() {
        qj4 qj4Var = new qj4((byte) 6, false);
        op6 op6Var = new op6();
        op6Var.e = 0.5f;
        op6Var.f = 1.0f;
        op6Var.n = true;
        op6Var.r = false;
        op6Var.s = 0.0f;
        op6Var.w = 0.5f;
        op6Var.x = 0.0f;
        op6Var.y = 1.0f;
        qj4Var.b = op6Var;
        return qj4Var;
    }

    @Override // ql5
    public final p48 q() {
        return new pl5(ml5.o, null);
    }

    @Override // n40
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            zf6.i("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            zf6.i(io9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
            return;
        }
        int remaining = shortBuffer.remaining() / i3;
        int ceil = ((int) Math.ceil((i2 / i) * remaining)) - remaining;
        float f2 = remaining;
        float f3 = f2 / f2;
        float f4 = ceil;
        float f5 = f4 / f4;
        while (remaining > 0 && ceil > 0) {
            if (f3 >= f5) {
                shortBuffer2.put(shortBuffer.get());
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer.get());
                }
                remaining--;
                f3 = remaining / f2;
            } else {
                shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                }
                ceil--;
                f5 = ceil / f4;
            }
        }
    }

    @Override // fd2
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // fd2
    public final String t(long j) {
        return null;
    }

    @Override // fd2
    public final boolean v0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(ld2Var.getContext(), str);
    }

    @Override // fd2
    public final boolean x1() {
        return false;
    }

    @Override // fd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // pce
    public final Object zza() {
        ui6 ui6Var = juf.n;
        ui6 ui6Var2 = je1.l;
        n4f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        n4f.h(je1Var);
        n4f.e("Must be called from the main thread.");
        return je1Var.e.a;
    }

    @Override // fd2
    public final void A1() {
    }

    @Override // fd2
    public final void R0() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void e2() {
    }

    @Override // fd2
    public final void h() {
    }

    @Override // pgc
    public final void k() {
    }

    @Override // fd2
    public final void m2() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void D0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void H1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void J1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void P(ld2 ld2Var) {
    }

    @Override // fd2
    public final void R(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(e97 e97Var) {
    }

    @Override // fd2
    public final void T0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void X0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Y(int i) {
    }

    @Override // fd2
    public final void Z0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void d0(e97 e97Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void g2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void i1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // fd2
    public final void o1(b97 b97Var) {
    }

    @Override // fd2
    public final void o2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void w1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void B0(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void L1(String str, String str2) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var, z98 z98Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void m1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void t0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void L0(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void b2(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void g1(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void u(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // fd2
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // fd2
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // fd2
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // fd2
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
