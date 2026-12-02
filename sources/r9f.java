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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class r9f implements wr2, h33, me9, d8c, bae, nk5, n19, IMapsProvider, fec, sc2, xmc, z30 {
    public static r9f G;
    public static r9f b;
    public final /* synthetic */ byte a;
    public static final r9f c = new r9f(1);
    public static final r9f d = new r9f(2);
    public static final r9f e = new r9f(3);
    public static final /* synthetic */ r9f f = new r9f(4);
    public static final r9f h = new r9f(5);
    public static final r9f n = new r9f(6);
    public static final /* synthetic */ r9f r = new r9f(7);
    public static final r9f s = new r9f(8);
    public static final r9f w = new r9f(9);
    public static final r9f x = new r9f(10);
    public static final /* synthetic */ r9f y = new r9f(11);
    public static final r9f E = new r9f(12);
    public static final /* synthetic */ r9f F = new r9f(13);

    public /* synthetic */ r9f(byte b2) {
        this.a = b2;
    }

    public static void n(k6d k6dVar, boolean z) {
        ds0 ds0Var;
        hr9 hr9Var;
        b6d g = e6d.g(k6dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(k6dVar.a);
        sb.append(": engine process died");
        nm9.r(z ? ", restarting" : "", sb);
        if (z && g != null && (hr9Var = g.y) != null) {
            if (!hr9Var.h0 || hr9Var.a0 == null) {
                return;
            }
            hr9Var.t0();
            hr9Var.s0();
            return;
        }
        if (!z || g == null || (ds0Var = g.p) == null || !ds0Var.G) {
            return;
        }
        ds0Var.g();
        ds0Var.f();
    }

    public static synchronized void p() {
        synchronized (r9f.class) {
            if (b == null) {
                b = new r9f((byte) 0);
            }
        }
    }

    @Override // sc2
    public final boolean A0(long j) {
        return false;
    }

    @Override // sc2
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override // sc2
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // sc2
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean K() {
        return false;
    }

    @Override // sc2
    public final si8 M1() {
        return null;
    }

    @Override // sc2
    public final boolean N() {
        return false;
    }

    @Override // sc2
    public final int O() {
        return 0;
    }

    @Override // sc2
    public final boolean O1(long j) {
        return false;
    }

    @Override // sc2
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override // sc2
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override // sc2
    public final xv1 S() {
        return null;
    }

    @Override // sc2
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sc2
    public final boolean U1(z77 z77Var) {
        return true;
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 1:
                Object f2 = dn2Var.f(new c59(yd0.class, Executor.class));
                f2.getClass();
                return new v64((Executor) f2);
            default:
                return new t3e((vj7) dn2Var.a(vj7.class));
        }
    }

    @Override // sc2
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override // sc2
    public final boolean Z() {
        return false;
    }

    @Override // sc2
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override // nk5
    public final r28 a(jk5 jk5Var, fk5 fk5Var) {
        return new mk5(jk5Var, fk5Var);
    }

    @Override // sc2
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override // me9
    public final void accept(Object obj, Object obj2) {
        oh6 oh6Var = lpd.H;
        jhd jhdVar = (jhd) ((trf) obj).k();
        jhdVar.W(jhdVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // d8c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // sc2
    public final boolean b() {
        return false;
    }

    @Override // xmc
    public final umc c(Class cls, i33 i33Var) {
        i33Var.getClass();
        return new ly9();
    }

    @Override // sc2
    public final boolean d0() {
        return false;
    }

    public final void e(u44 u44Var) {
        u44Var.a(qse.class, w4e.a);
        u44Var.a(l3f.class, lhe.a);
        u44Var.a(rse.class, a5e.a);
        u44Var.a(jte.class, l5e.a);
        u44Var.a(xse.class, k5e.a);
        u44Var.a(fte.class, u5e.a);
        u44Var.a(vne.class, s0e.a);
        u44Var.a(sne.class, o0e.a);
        u44Var.a(spe.class, u2e.a);
        u44Var.a(c2f.class, bfe.a);
        u44Var.a(rne.class, i0e.a);
        u44Var.a(jne.class, c0e.a);
        u44Var.a(cve.class, q7e.a);
        u44Var.a(i6f.class, d2e.a);
        u44Var.a(zoe.class, o2e.a);
        u44Var.a(toe.class, x1e.a);
        u44Var.a(dve.class, y7e.a);
        u44Var.a(p1f.class, mee.a);
        u44Var.a(q1f.class, ree.a);
        u44Var.a(k1f.class, fee.a);
        u44Var.a(bue.class, w6e.a);
        u44Var.a(d6f.class, gwd.a);
        u44Var.a(jue.class, b7e.a);
        u44Var.a(lve.class, d8e.a);
        u44Var.a(zve.class, o8e.a);
        u44Var.a(rve.class, m8e.a);
        u44Var.a(qve.class, e8e.a);
        u44Var.a(wye.class, fae.a);
        u44Var.a(ao6.class, kae.a);
        u44Var.a(kze.class, wae.a);
        u44Var.a(fze.class, qae.a);
        u44Var.a(aue.class, s6e.a);
        u44Var.a(lze.class, bbe.a);
        u44Var.a(vze.class, ice.a);
        u44Var.a(a0f.class, nce.a);
        u44Var.a(b0f.class, xce.a);
        u44Var.a(b1f.class, tde.a);
        u44Var.a(a1f.class, zde.a);
        u44Var.a(rye.class, u8e.a);
        u44Var.a(vqe.class, k4e.a);
        u44Var.a(rxe.class, q9e.a);
        u44Var.a(owe.class, j9e.a);
        u44Var.a(hye.class, w9e.a);
        u44Var.a(x1f.class, wee.a);
        u44Var.a(x3f.class, hie.a);
        u44Var.a(jke.class, exd.a);
        u44Var.a(wje.class, twd.a);
        u44Var.a(qje.class, pwd.a);
        u44Var.a(bke.class, zwd.a);
        u44Var.a(uke.class, iyd.a);
        u44Var.a(oke.class, cyd.a);
        u44Var.a(ale.class, myd.a);
        u44Var.a(lle.class, uyd.a);
        u44Var.a(qle.class, zyd.a);
        u44Var.a(ule.class, dzd.a);
        u44Var.a(eme.class, jzd.a);
        u44Var.a(vod.class, ovd.a);
        u44Var.a(hpd.class, wvd.a);
        u44Var.a(apd.class, uvd.a);
        u44Var.a(cqe.class, y3e.a);
        u44Var.a(aoe.class, z0e.a);
        u44Var.a(qkd.class, qpd.a);
        u44Var.a(ikd.class, vpd.a);
        u44Var.a(hoe.class, k1e.a);
        u44Var.a(bld.class, zpd.a);
        u44Var.a(wkd.class, eqd.a);
        u44Var.a(umd.class, isd.a);
        u44Var.a(mmd.class, psd.a);
        u44Var.a(kld.class, iqd.a);
        u44Var.a(fld.class, oqd.a);
        u44Var.a(end.class, tsd.a);
        u44Var.a(xmd.class, ysd.a);
        u44Var.a(lnd.class, htd.a);
        u44Var.a(jnd.class, ltd.a);
        u44Var.a(sod.class, cvd.a);
        u44Var.a(pod.class, ivd.a);
        u44Var.a(wnd.class, rtd.a);
        u44Var.a(qnd.class, ztd.a);
        u44Var.a(dod.class, hud.a);
        u44Var.a(aod.class, nud.a);
        u44Var.a(i5f.class, ufe.a);
        u44Var.a(f4f.class, d1e.a);
        u44Var.a(v4f.class, n6e.a);
        u44Var.a(r4f.class, i6e.a);
        u44Var.a(j4f.class, i2e.a);
        u44Var.a(iib.class, mfe.a);
        u44Var.a(w4f.class, gfe.a);
        u44Var.a(j5f.class, zfe.a);
        u44Var.a(kda.class, y2e.a);
        u44Var.a(u5f.class, qie.a);
        u44Var.a(t5f.class, wie.a);
        u44Var.a(pnb.class, pie.a);
        u44Var.a(d2f.class, sge.a);
        u44Var.a(xpe.class, f3e.a);
        u44Var.a(dre.class, r4e.a);
        u44Var.a(lje.class, jwd.a);
        u44Var.a(epe.class, t2e.a);
        u44Var.a(hqe.class, e4e.a);
        u44Var.a(noe.class, q1e.a);
        u44Var.a(tte.class, d6e.a);
        u44Var.a(kte.class, z5e.a);
        u44Var.a(ckd.class, npd.a);
        u44Var.a(m3f.class, rhe.a);
        u44Var.a(w3f.class, die.a);
        u44Var.a(t3f.class, whe.a);
        u44Var.a(fje.class, awd.a);
        u44Var.a(dne.class, vzd.a);
        u44Var.a(wme.class, pzd.a);
        u44Var.a(fme.class, ozd.a);
        u44Var.a(oue.class, f7e.a);
        u44Var.a(xue.class, m7e.a);
        u44Var.a(pue.class, l7e.a);
        u44Var.a(imd.class, vrd.a);
        u44Var.a(dmd.class, bsd.a);
        u44Var.a(k0f.class, yce.a);
        u44Var.a(v0f.class, nde.a);
        u44Var.a(o0f.class, cde.a);
        u44Var.a(p0f.class, mde.a);
        u44Var.a(lod.class, tud.a);
        u44Var.a(god.class, zud.a);
        u44Var.a(y2f.class, fhe.a);
        u44Var.a(u2f.class, zge.a);
    }

    @Override // nk5
    public final r28 f() {
        return new mk5(jk5.o, null);
    }

    @Override // sc2
    public final boolean g() {
        return true;
    }

    @Override // n19
    public final Object get() {
        return new mh5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748942;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (zn6.class) {
            zn6.a(context);
        }
    }

    @Override // xmc
    public final /* synthetic */ umc j(mj2 mj2Var, i33 i33Var) {
        return psb.a(this, mj2Var, i33Var);
    }

    public final v4f k(jq4 jq4Var) {
        byte b2;
        byte b3;
        String str = jq4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new pr(b3);
                case "application/x-icy":
                    return new qo5();
                case "application/id3":
                    return new vo5(null);
                case "application/x-emsg":
                    return new pr(b2);
                case "application/x-scte35":
                    return new cua();
            }
        }
        te6.i(m00.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // sc2
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override // sc2
    public final boolean l1() {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final wm5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        dve.a(openRawResource);
                        dve.a(byteArrayOutputStream);
                        qn6 qn6Var = new qn6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        n35 n35Var = new n35();
                        n35Var.a = qn6Var;
                        return n35Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    dve.a(openRawResource);
                    dve.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
    }

    @Override // sc2
    public final /* synthetic */ boolean m1(z77 z77Var) {
        return pp1.a(z77Var);
    }

    @Override // sc2
    public final boolean m2(int i) {
        return false;
    }

    @Override // sc2
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override // sc2
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final sm5 newCameraUpdateLatLng(an5 an5Var) {
        LatLng latLng = new LatLng(an5Var.a, an5Var.b);
        try {
            tld tldVar = v0e.a;
            x1f.i(tldVar, "CameraUpdateFactory is not initialized");
            Parcel R = tldVar.R();
            crd.b(R, latLng);
            Parcel Q = tldVar.Q(R, 8);
            ao5 T = jv7.T(Q.readStrongBinder());
            Q.recycle();
            return new j35(new l25(T));
        } catch (RemoteException e2) {
            u5d.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final sm5 newCameraUpdateLatLngBounds(um5 um5Var, int i) {
        LatLngBounds latLngBounds = ((k35) um5Var).a;
        try {
            tld tldVar = v0e.a;
            x1f.i(tldVar, "CameraUpdateFactory is not initialized");
            Parcel R = tldVar.R();
            crd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = tldVar.Q(R, 10);
            ao5 T = jv7.T(Q.readStrongBinder());
            Q.recycle();
            return new j35(new l25(T));
        } catch (RemoteException e2) {
            u5d.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final sm5 newCameraUpdateLatLngZoom(an5 an5Var, float f2) {
        LatLng latLng = new LatLng(an5Var.a, an5Var.b);
        try {
            tld tldVar = v0e.a;
            x1f.i(tldVar, "CameraUpdateFactory is not initialized");
            Parcel R = tldVar.R();
            crd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = tldVar.Q(R, 9);
            ao5 T = jv7.T(Q.readStrongBinder());
            Q.recycle();
            return new j35(new l25(T));
        } catch (RemoteException e2) {
            u5d.k(e2);
            return null;
        }
    }

    public final boolean o(jq4 jq4Var) {
        String str = jq4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final tm5 onCreateCircleOptions() {
        eo3 eo3Var = new eo3((byte) 8, false);
        bj2 bj2Var = new bj2();
        bj2Var.a = null;
        bj2Var.b = 0.0d;
        bj2Var.c = 10.0f;
        bj2Var.d = -16777216;
        bj2Var.e = 0;
        bj2Var.f = 0.0f;
        bj2Var.h = true;
        bj2Var.n = false;
        bj2Var.r = null;
        eo3Var.b = bj2Var;
        return eo3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final vm5 onCreateLatLngBoundsBuilder() {
        sq3 sq3Var = new sq3();
        r26 r26Var = new r26((byte) 0);
        r26Var.b = Double.POSITIVE_INFINITY;
        r26Var.c = Double.NEGATIVE_INFINITY;
        r26Var.d = Double.NaN;
        r26Var.e = Double.NaN;
        sq3Var.a = r26Var;
        return sq3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final xm5 onCreateMapView(Context context) {
        dn2 dn2Var = new dn2((byte) 6, false);
        dn2Var.b = new rt(dn2Var, context);
        return dn2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ym5 onCreateMarkerOptions() {
        li4 li4Var = new li4((byte) 6, false);
        jo6 jo6Var = new jo6();
        jo6Var.e = 0.5f;
        jo6Var.f = 1.0f;
        jo6Var.n = true;
        jo6Var.r = false;
        jo6Var.s = 0.0f;
        jo6Var.w = 0.5f;
        jo6Var.x = 0.0f;
        jo6Var.y = 1.0f;
        li4Var.b = jo6Var;
        return li4Var;
    }

    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sc2
    public final hrb p2() {
        return null;
    }

    @Override // z30
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            te6.i("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            te6.i(nm9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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

    @Override // sc2
    public final String t(long j) {
        return null;
    }

    @Override // sc2
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // sc2
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override // sc2
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    @Override // sc2
    public final boolean z1() {
        return false;
    }

    @Override // bae
    public final Object zza() {
        oh6 oh6Var = urf.n;
        oh6 oh6Var2 = wd1.l;
        x1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        x1f.h(wd1Var);
        x1f.e("Must be called from the main thread.");
        return wd1Var.e.a;
    }

    @Override // sc2
    public final void C1() {
    }

    @Override // sc2
    public final void T0() {
    }

    @Override // sc2
    public final void d() {
    }

    @Override // sc2
    public final void g2() {
    }

    @Override // sc2
    public final void h() {
    }

    @Override // fec
    public final void i() {
    }

    @Override // sc2
    public final void o2() {
    }

    @Override // sc2
    public final void q() {
    }

    @Override // sc2
    public final void s0() {
    }

    @Override // sc2
    public final void A(yc2 yc2Var) {
    }

    @Override // sc2
    public final void F0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void G(yc2 yc2Var) {
    }

    @Override // sc2
    public final void J1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void L1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void M0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void P(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Q1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void R(yc2 yc2Var) {
    }

    @Override // sc2
    public final void T(z77 z77Var) {
    }

    @Override // sc2
    public final void U0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void X0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void Y(int i) {
    }

    @Override // sc2
    public final void Z0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void e0(z77 z77Var) {
    }

    @Override // sc2
    public final void h0(String str) {
    }

    @Override // sc2
    public final void i2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k0(yc2 yc2Var) {
    }

    @Override // sc2
    public final void k1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void l(yc2 yc2Var) {
    }

    @Override // sc2
    public final void q1(w77 w77Var) {
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
    }

    @Override // sc2
    public final void y1(yc2 yc2Var) {
    }

    @Override // sc2
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override // sc2
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void N1(String str, String str2) {
    }

    @Override // sc2
    public final void P1(yc2 yc2Var, b88 b88Var) {
    }

    @Override // sc2
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sc2
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sc2
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sc2
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override // sc2
    public final void t1(yc2 yc2Var, int i) {
    }

    @Override // sc2
    public final void v0(yc2 yc2Var, long j) {
    }

    @Override // sc2
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sc2
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override // sc2
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sc2
    public final void N0(yc2 yc2Var, float f2, float f3) {
    }

    @Override // sc2
    public final void d2(yc2 yc2Var, float f2, float f3) {
    }

    @Override // sc2
    public final void i1(yc2 yc2Var, float f2, float f3) {
    }

    @Override // sc2
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override // sc2
    public final void u(yc2 yc2Var, float f2, float f3) {
    }

    @Override // sc2
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override // sc2
    public final void W(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // sc2
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sc2
    public final void r0(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    @Override // sc2
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sc2
    public final void H(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // sc2
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // sc2
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // sc2
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // sc2
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
