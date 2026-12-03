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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class raf implements js2, a43, cf9, w8c, abe, il5, e29, IMapsProvider, afc, fd2, snc, m40 {
    public static raf G;
    public static raf b;
    public final /* synthetic */ byte a;
    public static final raf c = new raf(1);
    public static final raf d = new raf(2);
    public static final raf e = new raf(3);
    public static final /* synthetic */ raf f = new raf(4);
    public static final raf h = new raf(5);
    public static final raf n = new raf(6);
    public static final /* synthetic */ raf r = new raf(7);
    public static final raf s = new raf(8);
    public static final raf w = new raf(9);
    public static final raf x = new raf(10);
    public static final /* synthetic */ raf y = new raf(11);
    public static final raf E = new raf(12);
    public static final /* synthetic */ raf F = new raf(13);

    public /* synthetic */ raf(byte b2) {
        this.a = b2;
    }

    public static void k(j7d j7dVar, boolean z) {
        ps0 ps0Var;
        xr9 xr9Var;
        y6d g = c7d.g(j7dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(j7dVar.a);
        sb.append(": engine process died");
        dn9.s(z ? ", restarting" : "", sb);
        if (z && g != null && (xr9Var = g.y) != null) {
            if (!xr9Var.h0 || xr9Var.a0 == null) {
                return;
            }
            xr9Var.t0();
            xr9Var.s0();
            return;
        }
        if (!z || g == null || (ps0Var = g.p) == null || !ps0Var.G) {
            return;
        }
        ps0Var.g();
        ps0Var.f();
    }

    public static synchronized void n() {
        synchronized (raf.class) {
            if (b == null) {
                b = new raf((byte) 0);
            }
        }
    }

    @Override // fd2
    public final boolean A1(om omVar) {
        return false;
    }

    @Override // fd2
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // fd2
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // fd2
    public final ij8 J1() {
        return null;
    }

    @Override // fd2
    public final boolean K() {
        return false;
    }

    @Override // fd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // fd2
    public final boolean M() {
        return false;
    }

    @Override // fd2
    public final String M0(ld2 ld2Var) {
        return null;
    }

    @Override // fd2
    public final int N() {
        return 0;
    }

    @Override // fd2
    public final int P(ld2 ld2Var) {
        return 0;
    }

    @Override // fd2
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // fd2
    public final boolean R1(t87 t87Var) {
        return true;
    }

    @Override // fd2
    public final kw1 S() {
        return null;
    }

    @Override // fd2
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override // fd2
    public final boolean W1(ld2 ld2Var) {
        return false;
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 1:
                Object j = rn2Var.j(new t59(le0.class, Executor.class));
                j.getClass();
                return new q74((Executor) j);
            default:
                return new t4e((pk7) rn2Var.b(pk7.class));
        }
    }

    @Override // fd2
    public final boolean Z() {
        return false;
    }

    public final void a(p54 p54Var) {
        p54Var.a(pte.class, v5e.a);
        p54Var.a(j4f.class, kie.a);
        p54Var.a(qte.class, z5e.a);
        p54Var.a(iue.class, k6e.a);
        p54Var.a(wte.class, j6e.a);
        p54Var.a(eue.class, t6e.a);
        p54Var.a(uoe.class, s1e.a);
        p54Var.a(roe.class, o1e.a);
        p54Var.a(rqe.class, u3e.a);
        p54Var.a(a3f.class, age.a);
        p54Var.a(qoe.class, i1e.a);
        p54Var.a(ioe.class, c1e.a);
        p54Var.a(awe.class, p8e.a);
        p54Var.a(h7f.class, d3e.a);
        p54Var.a(ype.class, o3e.a);
        p54Var.a(spe.class, x2e.a);
        p54Var.a(bwe.class, x8e.a);
        p54Var.a(n2f.class, lfe.a);
        p54Var.a(o2f.class, qfe.a);
        p54Var.a(i2f.class, efe.a);
        p54Var.a(zue.class, v7e.a);
        p54Var.a(c7f.class, fxd.a);
        p54Var.a(hve.class, a8e.a);
        p54Var.a(jwe.class, c9e.a);
        p54Var.a(xwe.class, n9e.a);
        p54Var.a(pwe.class, l9e.a);
        p54Var.a(owe.class, d9e.a);
        p54Var.a(uze.class, ebe.a);
        p54Var.a(uo6.class, jbe.a);
        p54Var.a(i0f.class, vbe.a);
        p54Var.a(d0f.class, pbe.a);
        p54Var.a(yue.class, r7e.a);
        p54Var.a(j0f.class, ace.a);
        p54Var.a(t0f.class, hde.a);
        p54Var.a(y0f.class, mde.a);
        p54Var.a(z0f.class, wde.a);
        p54Var.a(z1f.class, see.a);
        p54Var.a(y1f.class, yee.a);
        p54Var.a(pze.class, t9e.a);
        p54Var.a(ure.class, j5e.a);
        p54Var.a(pye.class, pae.a);
        p54Var.a(mxe.class, iae.a);
        p54Var.a(fze.class, vae.a);
        p54Var.a(v2f.class, vfe.a);
        p54Var.a(v4f.class, gje.a);
        p54Var.a(ile.class, eyd.a);
        p54Var.a(vke.class, txd.a);
        p54Var.a(pke.class, pxd.a);
        p54Var.a(ale.class, zxd.a);
        p54Var.a(tle.class, izd.a);
        p54Var.a(nle.class, czd.a);
        p54Var.a(zle.class, mzd.a);
        p54Var.a(kme.class, uzd.a);
        p54Var.a(pme.class, zzd.a);
        p54Var.a(tme.class, d0e.a);
        p54Var.a(dne.class, j0e.a);
        p54Var.a(vpd.class, nwd.a);
        p54Var.a(hqd.class, vwd.a);
        p54Var.a(aqd.class, twd.a);
        p54Var.a(bre.class, x4e.a);
        p54Var.a(zoe.class, z1e.a);
        p54Var.a(qld.class, qqd.a);
        p54Var.a(ild.class, vqd.a);
        p54Var.a(gpe.class, k2e.a);
        p54Var.a(bmd.class, zqd.a);
        p54Var.a(wld.class, erd.a);
        p54Var.a(und.class, itd.a);
        p54Var.a(mnd.class, otd.a);
        p54Var.a(kmd.class, ird.a);
        p54Var.a(fmd.class, ord.a);
        p54Var.a(eod.class, std.a);
        p54Var.a(xnd.class, xtd.a);
        p54Var.a(lod.class, gud.a);
        p54Var.a(jod.class, kud.a);
        p54Var.a(spd.class, bwd.a);
        p54Var.a(ppd.class, hwd.a);
        p54Var.a(wod.class, qud.a);
        p54Var.a(qod.class, yud.a);
        p54Var.a(dpd.class, gvd.a);
        p54Var.a(apd.class, mvd.a);
        p54Var.a(h6f.class, tge.a);
        p54Var.a(d5f.class, d2e.a);
        p54Var.a(t5f.class, m7e.a);
        p54Var.a(p5f.class, h7e.a);
        p54Var.a(h5f.class, i3e.a);
        p54Var.a(bjb.class, lge.a);
        p54Var.a(v5f.class, fge.a);
        p54Var.a(i6f.class, yge.a);
        p54Var.a(zda.class, y3e.a);
        p54Var.a(t6f.class, pje.a);
        p54Var.a(s6f.class, vje.a);
        p54Var.a(iob.class, oje.a);
        p54Var.a(b3f.class, rhe.a);
        p54Var.a(wqe.class, f4e.a);
        p54Var.a(cse.class, q5e.a);
        p54Var.a(kke.class, jxd.a);
        p54Var.a(dqe.class, t3e.a);
        p54Var.a(gre.class, d5e.a);
        p54Var.a(mpe.class, q2e.a);
        p54Var.a(sue.class, c7e.a);
        p54Var.a(jue.class, y6e.a);
        p54Var.a(cld.class, nqd.a);
        p54Var.a(k4f.class, qie.a);
        p54Var.a(u4f.class, cje.a);
        p54Var.a(r4f.class, vie.a);
        p54Var.a(eke.class, zwd.a);
        p54Var.a(coe.class, v0e.a);
        p54Var.a(vne.class, p0e.a);
        p54Var.a(ene.class, o0e.a);
        p54Var.a(mve.class, e8e.a);
        p54Var.a(vve.class, l8e.a);
        p54Var.a(nve.class, k8e.a);
        p54Var.a(ind.class, vsd.a);
        p54Var.a(dnd.class, btd.a);
        p54Var.a(i1f.class, xde.a);
        p54Var.a(t1f.class, mee.a);
        p54Var.a(m1f.class, bee.a);
        p54Var.a(n1f.class, lee.a);
        p54Var.a(lpd.class, svd.a);
        p54Var.a(gpd.class, yvd.a);
        p54Var.a(w3f.class, eie.a);
        p54Var.a(s3f.class, yhe.a);
    }

    @Override // fd2
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        ji6 ji6Var = lqd.H;
        iid iidVar = (iid) ((tsf) obj).k();
        iidVar.W(iidVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // w8c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // fd2
    public final boolean b() {
        return false;
    }

    @Override // snc
    public final pnc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        return new bz9();
    }

    @Override // fd2
    public final boolean c0() {
        return false;
    }

    @Override // il5
    public final h38 e(el5 el5Var, al5 al5Var) {
        return new hl5(el5Var, al5Var);
    }

    @Override // snc
    public final /* synthetic */ pnc f(zj2 zj2Var, b43 b43Var) {
        return utb.a(this, zj2Var, b43Var);
    }

    @Override // fd2
    public final boolean g() {
        return true;
    }

    @Override // e29
    public final Object get() {
        return new hi5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748942;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // fd2
    public final boolean i1() {
        return false;
    }

    @Override // fd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (to6.class) {
            to6.a(context);
        }
    }

    public final t5f j(dr4 dr4Var) {
        byte b2;
        byte b3;
        String str = dr4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new cs(b3);
                case "application/x-icy":
                    return new lp5();
                case "application/id3":
                    return new qp5(null);
                case "application/x-emsg":
                    return new cs(b2);
                case "application/x-scte35":
                    return new vua();
            }
        }
        of6.i(z00.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // fd2
    public final /* synthetic */ boolean j1(t87 t87Var) {
        return cq1.a(t87Var);
    }

    @Override // fd2
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
        return false;
    }

    @Override // fd2
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override // fd2
    public final boolean k1(ld2 ld2Var, int i) {
        return false;
    }

    @Override // fd2
    public final asb l2() {
        return null;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final rn5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        bwe.a(openRawResource);
                        bwe.a(byteArrayOutputStream);
                        ko6 ko6Var = new ko6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        i45 i45Var = new i45();
                        i45Var.a = ko6Var;
                        return i45Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    bwe.a(openRawResource);
                    bwe.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
    }

    public final boolean m(dr4 dr4Var) {
        String str = dr4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final nn5 newCameraUpdateLatLng(vn5 vn5Var) {
        LatLng latLng = new LatLng(vn5Var.a, vn5Var.b);
        try {
            tmd tmdVar = v1e.a;
            v2f.i(tmdVar, "CameraUpdateFactory is not initialized");
            Parcel R = tmdVar.R();
            csd.b(R, latLng);
            Parcel Q = tmdVar.Q(R, 8);
            vo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new e45(new uu2(T));
        } catch (RemoteException e2) {
            h7d.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final nn5 newCameraUpdateLatLngBounds(pn5 pn5Var, int i) {
        LatLngBounds latLngBounds = ((f45) pn5Var).a;
        try {
            tmd tmdVar = v1e.a;
            v2f.i(tmdVar, "CameraUpdateFactory is not initialized");
            Parcel R = tmdVar.R();
            csd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = tmdVar.Q(R, 10);
            vo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new e45(new uu2(T));
        } catch (RemoteException e2) {
            h7d.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final nn5 newCameraUpdateLatLngZoom(vn5 vn5Var, float f2) {
        LatLng latLng = new LatLng(vn5Var.a, vn5Var.b);
        try {
            tmd tmdVar = v1e.a;
            v2f.i(tmdVar, "CameraUpdateFactory is not initialized");
            Parcel R = tmdVar.R();
            csd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = tmdVar.Q(R, 9);
            vo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new e45(new uu2(T));
        } catch (RemoteException e2) {
            h7d.k(e2);
            return null;
        }
    }

    @Override // fd2
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final on5 onCreateCircleOptions() {
        zo3 zo3Var = new zo3((byte) 7, false);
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
        zo3Var.b = oj2Var;
        return zo3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final qn5 onCreateLatLngBoundsBuilder() {
        nz3 nz3Var = new nz3((byte) 9);
        m36 m36Var = new m36((byte) 0);
        m36Var.b = Double.POSITIVE_INFINITY;
        m36Var.c = Double.NEGATIVE_INFINITY;
        m36Var.d = Double.NaN;
        m36Var.e = Double.NaN;
        nz3Var.b = m36Var;
        return nz3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final sn5 onCreateMapView(Context context) {
        rn2 rn2Var = new rn2((byte) 6, false);
        rn2Var.b = new eu(rn2Var, context);
        return rn2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final tn5 onCreateMarkerOptions() {
        gj4 gj4Var = new gj4((byte) 6, false);
        dp6 dp6Var = new dp6();
        dp6Var.e = 0.5f;
        dp6Var.f = 1.0f;
        dp6Var.n = true;
        dp6Var.r = false;
        dp6Var.s = 0.0f;
        dp6Var.w = 0.5f;
        dp6Var.x = 0.0f;
        dp6Var.y = 1.0f;
        gj4Var.b = dp6Var;
        return gj4Var;
    }

    @Override // il5
    public final h38 q() {
        return new hl5(el5.o, null);
    }

    @Override // m40
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            of6.i("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            of6.i(dn9.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
    public final String u(long j) {
        return null;
    }

    @Override // fd2
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k11.u(ld2Var.getContext(), str);
    }

    @Override // fd2
    public final boolean w0(ld2 ld2Var) {
        return false;
    }

    @Override // fd2
    public final boolean w1() {
        return false;
    }

    @Override // fd2
    public final boolean y0(long j) {
        return false;
    }

    @Override // abe
    public final Object zza() {
        ji6 ji6Var = usf.n;
        ji6 ji6Var2 = ie1.l;
        v2f.e("Must be called from the main thread.");
        ie1 ie1Var = ie1.n;
        v2f.h(ie1Var);
        v2f.e("Must be called from the main thread.");
        return ie1Var.e.a;
    }

    @Override // fd2
    public final void Q0() {
    }

    @Override // fd2
    public final void d() {
    }

    @Override // fd2
    public final void d2() {
    }

    @Override // fd2
    public final void h() {
    }

    @Override // afc
    public final void i() {
    }

    @Override // fd2
    public final void k2() {
    }

    @Override // fd2
    public final void r() {
    }

    @Override // fd2
    public final void r0() {
    }

    @Override // fd2
    public final void z1() {
    }

    @Override // fd2
    public final void A(ld2 ld2Var) {
    }

    @Override // fd2
    public final void C0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G(ld2 ld2Var) {
    }

    @Override // fd2
    public final void G1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void I1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void J0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void N1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void O(ld2 ld2Var) {
    }

    @Override // fd2
    public final void Q(ld2 ld2Var) {
    }

    @Override // fd2
    public final void T(t87 t87Var) {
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
    public final void d0(t87 t87Var) {
    }

    @Override // fd2
    public final void e2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void g0(String str) {
    }

    @Override // fd2
    public final void h1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void j0(ld2 ld2Var) {
    }

    @Override // fd2
    public final void l(ld2 ld2Var) {
    }

    @Override // fd2
    public final void m2(ld2 ld2Var) {
    }

    @Override // fd2
    public final void n1(q87 q87Var) {
    }

    @Override // fd2
    public final void v1(ld2 ld2Var) {
    }

    @Override // fd2
    public final void A0(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void K1(String str, String str2) {
    }

    @Override // fd2
    public final void M1(ld2 ld2Var, r88 r88Var) {
    }

    @Override // fd2
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // fd2
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // fd2
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // fd2
    public final void l1(ld2 ld2Var, boolean z) {
    }

    @Override // fd2
    public final void q1(ld2 ld2Var, int i) {
    }

    @Override // fd2
    public final void u0(ld2 ld2Var, long j) {
    }

    @Override // fd2
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
    }

    @Override // fd2
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // fd2
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override // fd2
    public final void K0(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // fd2
    public final void a2(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void f1(ld2 ld2Var, float f2, float f3) {
    }

    @Override // fd2
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override // fd2
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override // fd2
    public final void v(ld2 ld2Var, float f2, float f3) {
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
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // fd2
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
