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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i7f implements zr2, j33, kc9, z5c, s7e, hj5, jz8, IMapsProvider, ccc, vc2, tkc, p40 {
    public static i7f G;
    public static i7f b;
    public final /* synthetic */ byte a;
    public static final i7f c = new i7f(1);
    public static final i7f d = new i7f(2);
    public static final i7f e = new i7f(3);
    public static final /* synthetic */ i7f f = new i7f(4);
    public static final i7f h = new i7f(5);
    public static final i7f n = new i7f(6);
    public static final /* synthetic */ i7f r = new i7f(7);
    public static final i7f s = new i7f(8);
    public static final i7f w = new i7f(9);
    public static final i7f x = new i7f(10);
    public static final /* synthetic */ i7f y = new i7f(11);
    public static final i7f E = new i7f(12);
    public static final /* synthetic */ i7f F = new i7f(13);

    public /* synthetic */ i7f(byte b2) {
        this.a = b2;
    }

    public static void l(y3d y3dVar, boolean z) {
        ss0 ss0Var;
        fp9 fp9Var;
        o3d g = r3d.g(y3dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(y3dVar.a);
        sb.append(": engine process died");
        mk9.s(z ? ", restarting" : "", sb);
        if (z && g != null && (fp9Var = g.y) != null) {
            if (!fp9Var.f0 || fp9Var.Y == null) {
                return;
            }
            fp9Var.r0();
            fp9Var.q0();
            return;
        }
        if (!z || g == null || (ss0Var = g.p) == null || !ss0Var.G) {
            return;
        }
        ss0Var.h();
        ss0Var.e();
    }

    public static synchronized void o() {
        synchronized (i7f.class) {
            if (b == null) {
                b = new i7f((byte) 0);
            }
        }
    }

    @Override // vc2
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override // vc2
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // vc2
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // vc2
    public final og8 J1() {
        return null;
    }

    @Override // vc2
    public final boolean K() {
        return false;
    }

    @Override // vc2
    public final boolean L1(long j) {
        return false;
    }

    @Override // vc2
    public final boolean M() {
        return false;
    }

    @Override // vc2
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override // vc2
    public final int N() {
        return 0;
    }

    @Override // vc2
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override // vc2
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // vc2
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override // vc2
    public final iw1 S() {
        return null;
    }

    @Override // vc2
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override // vc2
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean Z() {
        return false;
    }

    @Override // vc2
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override // kc9
    public final void accept(Object obj, Object obj2) {
        hg6 hg6Var = and.H;
        zed zedVar = (zed) ((kpf) obj).k();
        zedVar.W(zedVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // z5c
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // vc2
    public final boolean b() {
        return false;
    }

    @Override // zr2
    public final Object b0(hn2 hn2Var) {
        switch (this.a) {
            case 1:
                Object g = hn2Var.g(new z29(oe0.class, Executor.class));
                g.getClass();
                return new t64((Executor) g);
            default:
                return new k1e((ni7) hn2Var.a(ni7.class));
        }
    }

    @Override // hj5
    public final r08 c(dj5 dj5Var, zi5 zi5Var) {
        return new gj5(dj5Var, zi5Var);
    }

    @Override // vc2
    public final boolean c0() {
        return false;
    }

    public final void e(r44 r44Var) {
        r44Var.a(hqe.class, m2e.a);
        r44Var.a(b1f.class, cfe.a);
        r44Var.a(iqe.class, q2e.a);
        r44Var.a(are.class, b3e.a);
        r44Var.a(oqe.class, a3e.a);
        r44Var.a(wqe.class, k3e.a);
        r44Var.a(mle.class, jyd.a);
        r44Var.a(jle.class, fyd.a);
        r44Var.a(jne.class, l0e.a);
        r44Var.a(sze.class, sce.a);
        r44Var.a(ile.class, zxd.a);
        r44Var.a(ale.class, txd.a);
        r44Var.a(sse.class, g5e.a);
        r44Var.a(z3f.class, uzd.a);
        r44Var.a(qme.class, f0e.a);
        r44Var.a(kme.class, ozd.a);
        r44Var.a(tse.class, o5e.a);
        r44Var.a(fze.class, dce.a);
        r44Var.a(gze.class, ice.a);
        r44Var.a(aze.class, wbe.a);
        r44Var.a(rre.class, m4e.a);
        r44Var.a(u3f.class, vtd.a);
        r44Var.a(zre.class, r4e.a);
        r44Var.a(bte.class, t5e.a);
        r44Var.a(pte.class, e6e.a);
        r44Var.a(hte.class, c6e.a);
        r44Var.a(gte.class, u5e.a);
        r44Var.a(lwe.class, w7e.a);
        r44Var.a(mwe.class, b8e.a);
        r44Var.a(axe.class, n8e.a);
        r44Var.a(vwe.class, h8e.a);
        r44Var.a(qre.class, i4e.a);
        r44Var.a(bxe.class, s8e.a);
        r44Var.a(lxe.class, z9e.a);
        r44Var.a(qxe.class, eae.a);
        r44Var.a(rxe.class, oae.a);
        r44Var.a(rye.class, kbe.a);
        r44Var.a(qye.class, qbe.a);
        r44Var.a(hwe.class, k6e.a);
        r44Var.a(moe.class, a2e.a);
        r44Var.a(hve.class, h7e.a);
        r44Var.a(eue.class, a7e.a);
        r44Var.a(xve.class, n7e.a);
        r44Var.a(nze.class, nce.a);
        r44Var.a(n1f.class, yfe.a);
        r44Var.a(aie.class, uud.a);
        r44Var.a(nhe.class, jud.a);
        r44Var.a(hhe.class, eud.a);
        r44Var.a(she.class, pud.a);
        r44Var.a(lie.class, yvd.a);
        r44Var.a(fie.class, svd.a);
        r44Var.a(rie.class, dwd.a);
        r44Var.a(cje.class, lwd.a);
        r44Var.a(hje.class, qwd.a);
        r44Var.a(lje.class, uwd.a);
        r44Var.a(vje.class, axd.a);
        r44Var.a(kmd.class, dtd.a);
        r44Var.a(wmd.class, ltd.a);
        r44Var.a(pmd.class, jtd.a);
        r44Var.a(tne.class, o1e.a);
        r44Var.a(rle.class, qyd.a);
        r44Var.a(gid.class, fnd.a);
        r44Var.a(yhd.class, knd.a);
        r44Var.a(yle.class, bzd.a);
        r44Var.a(rid.class, pnd.a);
        r44Var.a(mid.class, und.a);
        r44Var.a(kkd.class, ypd.a);
        r44Var.a(ckd.class, eqd.a);
        r44Var.a(ajd.class, ynd.a);
        r44Var.a(vid.class, eod.a);
        r44Var.a(tkd.class, iqd.a);
        r44Var.a(nkd.class, nqd.a);
        r44Var.a(ald.class, wqd.a);
        r44Var.a(ykd.class, ard.a);
        r44Var.a(hmd.class, rsd.a);
        r44Var.a(emd.class, xsd.a);
        r44Var.a(lld.class, grd.a);
        r44Var.a(fld.class, ord.a);
        r44Var.a(sld.class, wrd.a);
        r44Var.a(pld.class, csd.a);
        r44Var.a(z2f.class, lde.a);
        r44Var.a(v1f.class, uyd.a);
        r44Var.a(l2f.class, d4e.a);
        r44Var.a(h2f.class, y3e.a);
        r44Var.a(y1f.class, yzd.a);
        r44Var.a(u2f.class, dde.a);
        r44Var.a(n2f.class, xce.a);
        r44Var.a(a3f.class, qde.a);
        r44Var.a(z1f.class, p0e.a);
        r44Var.a(l3f.class, hge.a);
        r44Var.a(k3f.class, nge.a);
        r44Var.a(g3f.class, gge.a);
        r44Var.a(tze.class, iee.a);
        r44Var.a(one.class, w0e.a);
        r44Var.a(uoe.class, h2e.a);
        r44Var.a(che.class, ztd.a);
        r44Var.a(vme.class, k0e.a);
        r44Var.a(yne.class, u1e.a);
        r44Var.a(eme.class, hzd.a);
        r44Var.a(kre.class, t3e.a);
        r44Var.a(bre.class, p3e.a);
        r44Var.a(shd.class, cnd.a);
        r44Var.a(c1f.class, ife.a);
        r44Var.a(m1f.class, ufe.a);
        r44Var.a(j1f.class, nfe.a);
        r44Var.a(wge.class, qtd.a);
        r44Var.a(uke.class, mxd.a);
        r44Var.a(nke.class, gxd.a);
        r44Var.a(wje.class, fxd.a);
        r44Var.a(ese.class, v4e.a);
        r44Var.a(nse.class, c5e.a);
        r44Var.a(fse.class, b5e.a);
        r44Var.a(yjd.class, lpd.a);
        r44Var.a(tjd.class, rpd.a);
        r44Var.a(aye.class, pae.a);
        r44Var.a(lye.class, ebe.a);
        r44Var.a(eye.class, tae.a);
        r44Var.a(fye.class, dbe.a);
        r44Var.a(amd.class, isd.a);
        r44Var.a(vld.class, osd.a);
        r44Var.a(o0f.class, vee.a);
        r44Var.a(k0f.class, pee.a);
    }

    @Override // tkc
    public final qkc f(Class cls, k33 k33Var) {
        k33Var.getClass();
        return new kw9();
    }

    @Override // tkc
    public final /* synthetic */ qkc g(rj2 rj2Var, k33 k33Var) {
        return yqb.a(this, rj2Var, k33Var);
    }

    @Override // jz8
    public final Object get() {
        return new gg5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748918;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // vc2
    public final boolean h() {
        return true;
    }

    @Override // vc2
    public final boolean i1() {
        return false;
    }

    @Override // vc2
    public final boolean i2(int i) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (tm6.class) {
            tm6.a(context);
        }
    }

    public final i2f j(np4 np4Var) {
        byte b2;
        byte b3;
        String str = np4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new qs(b3);
                case "application/x-icy":
                    return new kn5();
                case "application/id3":
                    return new pn5(null);
                case "application/x-emsg":
                    return new qs(b2);
                case "application/x-scte35":
                    return new yra();
            }
        }
        no5.i(b10.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // vc2
    public final /* synthetic */ boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override // vc2
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        return false;
    }

    @Override // vc2
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override // vc2
    public final boolean k1(bd2 bd2Var, int i) {
        return false;
    }

    @Override // vc2
    public final dpb l2() {
        return null;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ql5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        nse.a(openRawResource);
                        nse.a(byteArrayOutputStream);
                        km6 km6Var = new km6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        q25 q25Var = new q25();
                        q25Var.a = km6Var;
                        return q25Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    nse.a(openRawResource);
                    nse.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
    }

    public final boolean n(np4 np4Var) {
        String str = np4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ml5 newCameraUpdateLatLng(ul5 ul5Var) {
        LatLng latLng = new LatLng(ul5Var.a, ul5Var.b);
        try {
            jjd jjdVar = iyd.a;
            hze.i(jjdVar, "CameraUpdateFactory is not initialized");
            Parcel R = jjdVar.R();
            sod.b(R, latLng);
            Parcel Q = jjdVar.Q(R, 8);
            um5 T = gt7.T(Q.readStrongBinder());
            Q.recycle();
            return new m25(new p15(T));
        } catch (RemoteException e2) {
            w3d.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ml5 newCameraUpdateLatLngBounds(ol5 ol5Var, int i) {
        LatLngBounds latLngBounds = ((n25) ol5Var).a;
        try {
            jjd jjdVar = iyd.a;
            hze.i(jjdVar, "CameraUpdateFactory is not initialized");
            Parcel R = jjdVar.R();
            sod.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = jjdVar.Q(R, 10);
            um5 T = gt7.T(Q.readStrongBinder());
            Q.recycle();
            return new m25(new p15(T));
        } catch (RemoteException e2) {
            w3d.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ml5 newCameraUpdateLatLngZoom(ul5 ul5Var, float f2) {
        LatLng latLng = new LatLng(ul5Var.a, ul5Var.b);
        try {
            jjd jjdVar = iyd.a;
            hze.i(jjdVar, "CameraUpdateFactory is not initialized");
            Parcel R = jjdVar.R();
            sod.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = jjdVar.Q(R, 9);
            um5 T = gt7.T(Q.readStrongBinder());
            Q.recycle();
            return new m25(new p15(T));
        } catch (RemoteException e2) {
            w3d.k(e2);
            return null;
        }
    }

    @Override // vc2
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final nl5 onCreateCircleOptions() {
        ci4 ci4Var = new ci4((byte) 6);
        gj2 gj2Var = new gj2();
        gj2Var.a = null;
        gj2Var.b = 0.0d;
        gj2Var.c = 10.0f;
        gj2Var.d = -16777216;
        gj2Var.e = 0;
        gj2Var.f = 0.0f;
        gj2Var.h = true;
        gj2Var.n = false;
        gj2Var.r = null;
        ci4Var.b = gj2Var;
        return ci4Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final pl5 onCreateLatLngBoundsBuilder() {
        dj4 dj4Var = new dj4((byte) 5);
        m16 m16Var = new m16((byte) 0);
        m16Var.b = Double.POSITIVE_INFINITY;
        m16Var.c = Double.NEGATIVE_INFINITY;
        m16Var.d = Double.NaN;
        m16Var.e = Double.NaN;
        dj4Var.b = m16Var;
        return dj4Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final rl5 onCreateMapView(Context context) {
        hn2 hn2Var = new hn2((byte) 7, false);
        hn2Var.b = new su(hn2Var, context);
        return hn2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final sl5 onCreateMarkerOptions() {
        tk3 tk3Var = new tk3((byte) 9, false);
        dn6 dn6Var = new dn6();
        dn6Var.e = 0.5f;
        dn6Var.f = 1.0f;
        dn6Var.n = true;
        dn6Var.r = false;
        dn6Var.s = 0.0f;
        dn6Var.w = 0.5f;
        dn6Var.x = 0.0f;
        dn6Var.y = 1.0f;
        tk3Var.b = dn6Var;
        return tk3Var;
    }

    @Override // p40
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            no5.i("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            no5.i(mk9.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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

    @Override // vc2
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // vc2
    public final String t(long j) {
        return null;
    }

    @Override // vc2
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    @Override // hj5
    public final r08 v() {
        return new gj5(dj5.o, null);
    }

    @Override // vc2
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override // vc2
    public final boolean w1() {
        return false;
    }

    @Override // vc2
    public final boolean y0(long j) {
        return false;
    }

    @Override // s7e
    public final Object zza() {
        hg6 hg6Var = lpf.n;
        hg6 hg6Var2 = je1.l;
        hze.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        hze.h(je1Var);
        hze.e("Must be called from the main thread.");
        return je1Var.e.a;
    }

    @Override // vc2
    public final void Q0() {
    }

    @Override // ccc
    public final void a() {
    }

    @Override // vc2
    public final void d() {
    }

    @Override // vc2
    public final void d2() {
    }

    @Override // vc2
    public final void i() {
    }

    @Override // vc2
    public final void k2() {
    }

    @Override // vc2
    public final void q() {
    }

    @Override // vc2
    public final void r0() {
    }

    @Override // vc2
    public final void z1() {
    }

    @Override // vc2
    public final void A(bd2 bd2Var) {
    }

    @Override // vc2
    public final void C0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G(bd2 bd2Var) {
    }

    @Override // vc2
    public final void G1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void I1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void J0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void N1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void O(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Q(bd2 bd2Var) {
    }

    @Override // vc2
    public final void T(s67 s67Var) {
    }

    @Override // vc2
    public final void T0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void X0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void Y(int i) {
    }

    @Override // vc2
    public final void Z0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void d0(s67 s67Var) {
    }

    @Override // vc2
    public final void e2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void g0(String str) {
    }

    @Override // vc2
    public final void h1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void j0(bd2 bd2Var) {
    }

    @Override // vc2
    public final void k(bd2 bd2Var) {
    }

    @Override // vc2
    public final void m2(bd2 bd2Var) {
    }

    @Override // vc2
    public final void n1(p67 p67Var) {
    }

    @Override // vc2
    public final void v1(bd2 bd2Var) {
    }

    @Override // vc2
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void K1(String str, String str2) {
    }

    @Override // vc2
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override // vc2
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // vc2
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // vc2
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // vc2
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override // vc2
    public final void q1(bd2 bd2Var, int i) {
    }

    @Override // vc2
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override // vc2
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    @Override // vc2
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // vc2
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override // vc2
    public final void K0(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // vc2
    public final void a2(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void f1(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override // vc2
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override // vc2
    public final void u(bd2 bd2Var, float f2, float f3) {
    }

    @Override // vc2
    public final void W(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // vc2
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // vc2
    public final void q0(bd2 bd2Var, float f2, float f3, boolean z) {
    }

    @Override // vc2
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // vc2
    public final void H(bd2 bd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // vc2
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // vc2
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // vc2
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // vc2
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
