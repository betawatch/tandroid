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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class aff implements et2, w43, si9, gdc, kfe, xn5, a69, IMapsProvider, hjc, sd2, bsc, y40 {
    public static aff G;
    public static aff b;
    public final /* synthetic */ byte a;
    public static final aff c = new aff(1);
    public static final aff d = new aff(2);
    public static final aff e = new aff(3);
    public static final /* synthetic */ aff f = new aff(4);
    public static final aff h = new aff(5);
    public static final aff n = new aff(6);
    public static final /* synthetic */ aff r = new aff(7);
    public static final aff s = new aff(8);
    public static final aff w = new aff(9);
    public static final aff x = new aff(10);
    public static final /* synthetic */ aff y = new aff(11);
    public static final aff E = new aff(12);
    public static final /* synthetic */ aff F = new aff(13);

    public /* synthetic */ aff(byte b2) {
        this.a = b2;
    }

    public static void j(vbd vbdVar, boolean z) {
        at0 at0Var;
        kv9 kv9Var;
        mbd g = pbd.g(vbdVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(vbdVar.a);
        sb.append(": engine process died");
        qs9.r(z ? ", restarting" : "", sb);
        if (z && g != null && (kv9Var = g.y) != null) {
            if (!kv9Var.h0 || kv9Var.a0 == null) {
                return;
            }
            kv9Var.t0();
            kv9Var.s0();
            return;
        }
        if (!z || g == null || (at0Var = g.p) == null || !at0Var.G) {
            return;
        }
        at0Var.g();
        at0Var.f();
    }

    public static synchronized void l() {
        synchronized (aff.class) {
            if (b == null) {
                b = new aff((byte) 0);
            }
        }
    }

    @Override // sd2
    public final /* synthetic */ boolean A1(bb7 bb7Var) {
        return ds1.a(bb7Var);
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override // sd2
    public final iwb B2() {
        return null;
    }

    @Override // sd2
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // sd2
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object l = mo2Var.l(new n99(xe0.class, Executor.class));
                l.getClass();
                return new o84((Executor) l);
            default:
                return new d9e((an7) mo2Var.a(an7.class));
        }
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override // sd2
    public final int I0() {
        return 0;
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override // sd2
    public final boolean M1() {
        return false;
    }

    @Override // sd2
    public final boolean N0(long j) {
        return false;
    }

    @Override // sd2
    public final boolean P() {
        return false;
    }

    @Override // sd2
    public final boolean R() {
        return false;
    }

    @Override // sd2
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override // sd2
    public final int W() {
        return 0;
    }

    @Override // sd2
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sd2
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override // sd2
    public final ym8 Y1() {
        return null;
    }

    @Override // xn5
    public final x68 a(tn5 tn5Var, pn5 pn5Var) {
        return new wn5(tn5Var, pn5Var);
    }

    @Override // sd2
    public final qw1 a0() {
        return null;
    }

    @Override // si9
    public final void accept(Object obj, Object obj2) {
        cl6 cl6Var = uud.H;
        smd smdVar = (smd) ((dxf) obj).k();
        smdVar.W(smdVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // gdc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // sd2
    public final boolean b() {
        return false;
    }

    @Override // sd2
    public final boolean b2(long j) {
        return false;
    }

    @Override // xn5
    public final x68 c() {
        return new wn5(tn5.o, null);
    }

    public final void d(n64 n64Var) {
        n64Var.a(zxe.class, fae.a);
        n64Var.a(t8f.class, ume.a);
        n64Var.a(aye.class, jae.a);
        n64Var.a(sye.class, uae.a);
        n64Var.a(gye.class, tae.a);
        n64Var.a(oye.class, dbe.a);
        n64Var.a(ete.class, c6e.a);
        n64Var.a(bte.class, y5e.a);
        n64Var.a(bve.class, e8e.a);
        n64Var.a(k7f.class, kke.a);
        n64Var.a(ate.class, s5e.a);
        n64Var.a(sse.class, m5e.a);
        n64Var.a(k0f.class, zce.a);
        n64Var.a(rbf.class, n7e.a);
        n64Var.a(iue.class, z7e.a);
        n64Var.a(cue.class, h7e.a);
        n64Var.a(l0f.class, hde.a);
        n64Var.a(x6f.class, vje.a);
        n64Var.a(y6f.class, ake.a);
        n64Var.a(s6f.class, oje.a);
        n64Var.a(jze.class, fce.a);
        n64Var.a(mbf.class, q1e.a);
        n64Var.a(rze.class, kce.a);
        n64Var.a(t0f.class, mde.a);
        n64Var.a(h1f.class, xde.a);
        n64Var.a(z0f.class, vde.a);
        n64Var.a(y0f.class, nde.a);
        n64Var.a(e4f.class, ofe.a);
        n64Var.a(f4f.class, tfe.a);
        n64Var.a(s4f.class, fge.a);
        n64Var.a(n4f.class, zfe.a);
        n64Var.a(ize.class, bce.a);
        n64Var.a(t4f.class, kge.a);
        n64Var.a(d5f.class, rhe.a);
        n64Var.a(i5f.class, whe.a);
        n64Var.a(j5f.class, gie.a);
        n64Var.a(j6f.class, cje.a);
        n64Var.a(i6f.class, ije.a);
        n64Var.a(z3f.class, dee.a);
        n64Var.a(ewe.class, t9e.a);
        n64Var.a(z2f.class, zee.a);
        n64Var.a(w1f.class, see.a);
        n64Var.a(p3f.class, ffe.a);
        n64Var.a(f7f.class, fke.a);
        n64Var.a(f9f.class, qne.a);
        n64Var.a(spe.class, o2e.a);
        n64Var.a(fpe.class, d2e.a);
        n64Var.a(zoe.class, z1e.a);
        n64Var.a(kpe.class, j2e.a);
        n64Var.a(dqe.class, r3e.a);
        n64Var.a(xpe.class, l3e.a);
        n64Var.a(jqe.class, w3e.a);
        n64Var.a(uqe.class, e4e.a);
        n64Var.a(zqe.class, j4e.a);
        n64Var.a(dre.class, n4e.a);
        n64Var.a(nre.class, t4e.a);
        n64Var.a(eud.class, x0e.a);
        n64Var.a(qud.class, f1e.a);
        n64Var.a(jud.class, d1e.a);
        n64Var.a(lve.class, h9e.a);
        n64Var.a(jte.class, j6e.a);
        n64Var.a(aqd.class, zud.a);
        n64Var.a(spd.class, evd.a);
        n64Var.a(qte.class, u6e.a);
        n64Var.a(lqd.class, ivd.a);
        n64Var.a(gqd.class, nvd.a);
        n64Var.a(esd.class, rxd.a);
        n64Var.a(wrd.class, xxd.a);
        n64Var.a(uqd.class, rvd.a);
        n64Var.a(pqd.class, xvd.a);
        n64Var.a(nsd.class, cyd.a);
        n64Var.a(hsd.class, hyd.a);
        n64Var.a(usd.class, qyd.a);
        n64Var.a(ssd.class, uyd.a);
        n64Var.a(bud.class, l0e.a);
        n64Var.a(ytd.class, r0e.a);
        n64Var.a(ftd.class, azd.a);
        n64Var.a(zsd.class, izd.a);
        n64Var.a(mtd.class, qzd.a);
        n64Var.a(jtd.class, wzd.a);
        n64Var.a(saf.class, dle.a);
        n64Var.a(n9f.class, n6e.a);
        n64Var.a(daf.class, wbe.a);
        n64Var.a(z9f.class, rbe.a);
        n64Var.a(r9f.class, s7e.a);
        n64Var.a(naf.class, vke.a);
        n64Var.a(faf.class, pke.a);
        n64Var.a(jnb.class, ile.a);
        n64Var.a(s9f.class, i8e.a);
        n64Var.a(rsb.class, zne.a);
        n64Var.a(dbf.class, foe.a);
        n64Var.a(zaf.class, yne.a);
        n64Var.a(l7f.class, bme.a);
        n64Var.a(gve.class, p8e.a);
        n64Var.a(mwe.class, aae.a);
        n64Var.a(uoe.class, t1e.a);
        n64Var.a(nue.class, d8e.a);
        n64Var.a(qve.class, n9e.a);
        n64Var.a(wte.class, a7e.a);
        n64Var.a(cze.class, mbe.a);
        n64Var.a(tye.class, ibe.a);
        n64Var.a(mpd.class, wud.a);
        n64Var.a(u8f.class, ane.a);
        n64Var.a(e9f.class, mne.a);
        n64Var.a(b9f.class, fne.a);
        n64Var.a(ooe.class, j1e.a);
        n64Var.a(mse.class, f5e.a);
        n64Var.a(fse.class, z4e.a);
        n64Var.a(ore.class, y4e.a);
        n64Var.a(wze.class, oce.a);
        n64Var.a(f0f.class, vce.a);
        n64Var.a(xze.class, uce.a);
        n64Var.a(srd.class, exd.a);
        n64Var.a(nrd.class, kxd.a);
        n64Var.a(s5f.class, hie.a);
        n64Var.a(d6f.class, wie.a);
        n64Var.a(w5f.class, lie.a);
        n64Var.a(x5f.class, vie.a);
        n64Var.a(utd.class, c0e.a);
        n64Var.a(ptd.class, i0e.a);
        n64Var.a(g8f.class, ome.a);
        n64Var.a(c8f.class, ime.a);
    }

    @Override // bsc
    public final yrc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        return new p2a();
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override // bsc
    public final /* synthetic */ yrc f(uk2 uk2Var, x43 x43Var) {
        return l4c.a(this, uk2Var, x43Var);
    }

    @Override // sd2
    public final boolean f0() {
        return false;
    }

    @Override // sd2
    public final boolean f2(bb7 bb7Var) {
        return true;
    }

    public final kaf g(is4 is4Var) {
        byte b2;
        byte b3;
        String str = is4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new qs(b3);
                case "application/x-icy":
                    return new bs5();
                case "application/id3":
                    return new gs5(null);
                case "application/x-emsg":
                    return new qs(b2);
                case "application/x-scte35":
                    return new tya();
            }
        }
        hi6.j(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override // a69
    public final Object get() {
        return new xk5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748917;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // y40
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            hi6.j("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            hi6.j(qs9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (nr6.class) {
            nr6.a(context);
        }
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sd2
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    public final boolean k(is4 is4Var) {
        String str = is4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // sd2
    public final boolean k0() {
        return false;
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final gq5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        t0f.a(openRawResource);
                        t0f.a(byteArrayOutputStream);
                        er6 er6Var = new er6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        u65 u65Var = new u65();
                        u65Var.a = er6Var;
                        return u65Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    t0f.a(openRawResource);
                    t0f.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
    }

    @Override // sd2
    public final boolean m() {
        return true;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final cq5 newCameraUpdateLatLng(kq5 kq5Var) {
        LatLng latLng = new LatLng(kq5Var.a, kq5Var.b);
        try {
            drd drdVar = f6e.a;
            l7f.i(drdVar, "CameraUpdateFactory is not initialized");
            Parcel R = drdVar.R();
            lwd.b(R, latLng);
            Parcel Q = drdVar.Q(R, 8);
            kr5 T = iz7.T(Q.readStrongBinder());
            Q.recycle();
            return new q65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            zad.g(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final cq5 newCameraUpdateLatLngBounds(eq5 eq5Var, int i) {
        LatLngBounds latLngBounds = ((r65) eq5Var).a;
        try {
            drd drdVar = f6e.a;
            l7f.i(drdVar, "CameraUpdateFactory is not initialized");
            Parcel R = drdVar.R();
            lwd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = drdVar.Q(R, 10);
            kr5 T = iz7.T(Q.readStrongBinder());
            Q.recycle();
            return new q65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            zad.g(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final cq5 newCameraUpdateLatLngZoom(kq5 kq5Var, float f2) {
        LatLng latLng = new LatLng(kq5Var.a, kq5Var.b);
        try {
            drd drdVar = f6e.a;
            l7f.i(drdVar, "CameraUpdateFactory is not initialized");
            Parcel R = drdVar.R();
            lwd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = drdVar.Q(R, 9);
            kr5 T = iz7.T(Q.readStrongBinder());
            Q.recycle();
            return new q65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            zad.g(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final dq5 onCreateCircleOptions() {
        w64 w64Var = new w64();
        jk2 jk2Var = new jk2();
        jk2Var.a = null;
        jk2Var.b = 0.0d;
        jk2Var.c = 10.0f;
        jk2Var.d = -16777216;
        jk2Var.e = 0;
        jk2Var.f = 0.0f;
        jk2Var.h = true;
        jk2Var.n = false;
        jk2Var.r = null;
        w64Var.a = jk2Var;
        return w64Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final fq5 onCreateLatLngBoundsBuilder() {
        pd3 pd3Var = new pd3((byte) 12);
        d66 d66Var = new d66((byte) 0);
        d66Var.b = Double.POSITIVE_INFINITY;
        d66Var.c = Double.NEGATIVE_INFINITY;
        d66Var.d = Double.NaN;
        d66Var.e = Double.NaN;
        pd3Var.b = d66Var;
        return pd3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final hq5 onCreateMapView(Context context) {
        mo2 mo2Var = new mo2((byte) 6, false);
        mo2Var.b = new n7a(mo2Var, context);
        return mo2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final iq5 onCreateMarkerOptions() {
        yl4 yl4Var = new yl4((byte) 7, false);
        xr6 xr6Var = new xr6();
        xr6Var.e = 0.5f;
        xr6Var.f = 1.0f;
        xr6Var.n = true;
        xr6Var.r = false;
        xr6Var.s = 0.0f;
        xr6Var.w = 0.5f;
        xr6Var.x = 0.0f;
        xr6Var.y = 1.0f;
        yl4Var.b = xr6Var;
        return yl4Var;
    }

    @Override // sd2
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // sd2
    public final boolean w2(int i) {
        return false;
    }

    @Override // sd2
    public final String x(long j) {
        return null;
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, bb7 bb7Var) {
        return false;
    }

    @Override // sd2
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sd2
    public final boolean z1() {
        return false;
    }

    @Override // kfe
    public final Object zza() {
        cl6 cl6Var = exf.n;
        cl6 cl6Var2 = we1.l;
        l7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        l7f.h(we1Var);
        l7f.e("Must be called from the main thread.");
        return we1Var.e.a;
    }

    @Override // sd2
    public final void D0() {
    }

    @Override // sd2
    public final void Q1() {
    }

    @Override // hjc
    public final void i() {
    }

    @Override // sd2
    public final void k1() {
    }

    @Override // sd2
    public final void q() {
    }

    @Override // sd2
    public final void s2() {
    }

    @Override // sd2
    public final void u() {
    }

    @Override // sd2
    public final void z2() {
    }

    @Override // sd2
    public final void E(yd2 yd2Var) {
    }

    @Override // sd2
    public final void E1(ya7 ya7Var) {
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void R0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void W1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void Z(yd2 yd2Var) {
    }

    @Override // sd2
    public final void a1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void b0(bb7 bb7Var) {
    }

    @Override // sd2
    public final void d2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void e0(int i) {
    }

    @Override // sd2
    public final void f1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void l0(bb7 bb7Var) {
    }

    @Override // sd2
    public final void n0(String str) {
    }

    @Override // sd2
    public final void n1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void p1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void r(yd2 yd2Var) {
    }

    @Override // sd2
    public final void s1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void y1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override // sd2
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sd2
    public final void a2(String str, String str2) {
    }

    @Override // sd2
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sd2
    public final void c2(yd2 yd2Var, ic8 ic8Var) {
    }

    @Override // sd2
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sd2
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sd2
    public final void B(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sd2
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sd2
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // sd2
    public final void b1(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void q2(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void w1(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    @Override // sd2
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    @Override // sd2
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sd2
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // sd2
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sd2
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // sd2
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // sd2
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // sd2
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // sd2
    public final void I1(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
