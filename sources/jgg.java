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
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jgg implements dq9, jm8, p5e, q13, z50, nf4, IMapsProvider, ybe, of2, lme, g60 {
    public static final jgg a = new jgg();
    public static final jgg b = new jgg();
    public static final jgg c = new jgg();
    public static final /* synthetic */ jgg d = new jgg();
    public static final /* synthetic */ jgg e = new jgg();
    public static final jgg f = new jgg();
    public static final jgg h = new jgg();
    public static final jgg n = new jgg();
    public static final jgg r = new jgg();
    public static final jgg s = new jgg();
    public static final jgg w = new jgg();
    public static final jgg x = new jgg();
    public static final /* synthetic */ jgg y = new jgg();

    public static gn6 d(fn6 fn6Var, re reVar) {
        IOException iOException = (IOException) reVar.c;
        if (!(iOException instanceof nu5)) {
            return null;
        }
        int i = ((nu5) iOException).c;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (fn6Var.e) {
            if (fn6Var.a(2)) {
                return new gn6(2, 60000L);
            }
            if (fn6Var.a(1)) {
                return new gn6(1, 300000L);
            }
            return null;
        }
        if (fn6Var.a(1)) {
            return new gn6(1, 300000L);
        }
        if (fn6Var.a(2)) {
            return new gn6(2, 60000L);
        }
        return null;
    }

    public static long g(re reVar) {
        for (Throwable th = (IOException) reVar.c; th != null; th = th.getCause()) {
            if ((th instanceof wd8) || (th instanceof FileNotFoundException) || (th instanceof ku5) || (th instanceof pn6)) {
                return -9223372036854775807L;
            }
            if ((th instanceof gc3) && ((gc3) th).a == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((reVar.b - 1) * 1000, 5000);
    }

    public static short l(short s2, short s3) {
        int i = s2 + 32768;
        int i2 = s3 + 32768;
        int i3 = (i < 32768 || i2 < 32768) ? (i * i2) / 32768 : (((i + i2) << 1) - ((i * i2) / 32768)) - 65535;
        return (short) ((i3 != 65536 ? i3 : 65535) - 32768);
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        return false;
    }

    @Override // nf4
    public final m4e D0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // nf4
    public final void E0(bga bgaVar) {
        throw new UnsupportedOperationException();
    }

    @Override // g60
    public final void G(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            no6.j("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            no6.j(uwb.i(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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

    @Override // of2
    public final boolean J() {
        return false;
    }

    @Override // of2
    public final yt8 J1() {
        return null;
    }

    @Override // of2
    public final boolean L() {
        return false;
    }

    @Override // of2
    public final boolean L1(long j) {
        return false;
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        return false;
    }

    @Override // of2
    public final int O() {
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        return null;
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // nf4
    public final void S() {
        throw new UnsupportedOperationException();
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        return true;
    }

    @Override // of2
    public final ay1 T() {
        return null;
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        return false;
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final boolean Z() {
        return false;
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        return null;
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        jr6 jr6Var = jpf.H;
        ((khf) ((prh) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // p5e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // of2
    public final boolean b() {
        return false;
    }

    public final void c(ha4 ha4Var) {
        ha4Var.c(u3h.class, jig.a);
        ha4Var.c(ibh.class, ntg.a);
        ha4Var.c(x3h.class, oig.a);
        ha4Var.c(l4h.class, yig.a);
        ha4Var.c(c4h.class, uig.a);
        ha4Var.c(h4h.class, djg.a);
        ha4Var.c(dzg.class, eeg.a);
        ha4Var.c(xyg.class, ydg.a);
        ha4Var.c(q1h.class, xgg.a);
        ha4Var.c(wah.class, qrg.a);
        ha4Var.c(uyg.class, sdg.a);
        ha4Var.c(oyg.class, mdg.a);
        ha4Var.c(w5h.class, slg.a);
        ha4Var.c(hdh.class, lfg.a);
        ha4Var.c(y0h.class, yfg.a);
        ha4Var.c(h0h.class, ffg.a);
        ha4Var.c(b6h.class, xlg.a);
        ha4Var.c(lah.class, crg.a);
        ha4Var.c(pah.class, irg.a);
        ha4Var.c(z9h.class, wqg.a);
        ha4Var.c(wpa.class, mkg.a);
        ha4Var.c(fdh.class, o8g.a);
        ha4Var.c(h5h.class, skg.a);
        ha4Var.c(g6h.class, dmg.a);
        ha4Var.c(o7h.class, hng.a);
        ha4Var.c(f7h.class, bng.a);
        ha4Var.c(v6h.class, umg.a);
        ha4Var.c(g8h.class, fog.a);
        ha4Var.c(j8h.class, log.a);
        ha4Var.c(q8h.class, xog.a);
        ha4Var.c(m8h.class, rog.a);
        ha4Var.c(y4h.class, hkg.a);
        ha4Var.c(t8h.class, cpg.a);
        ha4Var.c(w8h.class, gpg.a);
        ha4Var.c(z8h.class, kpg.a);
        ha4Var.c(rfe.class, qpg.a);
        ha4Var.c(v9h.class, oqg.a);
        ha4Var.c(s9h.class, tqg.a);
        ha4Var.c(c8h.class, lng.a);
        ha4Var.c(r2h.class, big.a);
        ha4Var.c(v7h.class, tng.a);
        ha4Var.c(r7h.class, png.a);
        ha4Var.c(z7h.class, yng.a);
        ha4Var.c(rah.class, mrg.a);
        ha4Var.c(ykf.class, gug.a);
        ha4Var.c(awg.class, eag.a);
        ha4Var.c(svg.class, q9g.a);
        ha4Var.c(ovg.class, j9g.a);
        ha4Var.c(wvg.class, w9g.a);
        ha4Var.c(hwg.class, pag.a);
        ha4Var.c(fwg.class, jag.a);
        ha4Var.c(lwg.class, vag.a);
        ha4Var.c(owg.class, abg.a);
        ha4Var.c(ixg.class, hcg.a);
        ha4Var.c(qxg.class, mcg.a);
        ha4Var.c(txg.class, qcg.a);
        ha4Var.c(i2g.class, t7g.a);
        ha4Var.c(p2g.class, e8g.a);
        ha4Var.c(l2g.class, y7g.a);
        ha4Var.c(a2h.class, phg.a);
        ha4Var.c(izg.class, leg.a);
        ha4Var.c(mwf.class, z2g.a);
        ha4Var.c(hwf.class, g3g.a);
        ha4Var.c(yzg.class, veg.a);
        ha4Var.c(vwf.class, y3g.a);
        ha4Var.c(y9.class, e4g.a);
        ha4Var.c(uyf.class, f5g.a);
        ha4Var.c(myf.class, l5g.a);
        ha4Var.c(fxf.class, k4g.a);
        ha4Var.c(d46.class, r4g.a);
        ha4Var.c(vzf.class, q5g.a);
        ha4Var.c(jzf.class, u5g.a);
        ha4Var.c(i0g.class, z5g.a);
        ha4Var.c(c0g.class, d6g.a);
        ha4Var.c(d2g.class, m7g.a);
        ha4Var.c(x1g.class, q7g.a);
        ha4Var.c(s0g.class, i6g.a);
        ha4Var.c(o0g.class, n6g.a);
        ha4Var.c(d1g.class, s6g.a);
        ha4Var.c(z0g.class, w6g.a);
        ha4Var.c(kch.class, psg.a);
        ha4Var.c(tbh.class, qeg.a);
        ha4Var.c(cch.class, zjg.a);
        ha4Var.c(ach.class, ujg.a);
        ha4Var.c(vbh.class, tfg.a);
        ha4Var.c(hch.class, isg.a);
        ha4Var.c(fch.class, fsg.a);
        ha4Var.c(och.class, vsg.a);
        ha4Var.c(ybh.class, dhg.a);
        ha4Var.c(wch.class, pug.a);
        ha4Var.c(tch.class, uug.a);
        ha4Var.c(qch.class, mug.a);
        ha4Var.c(xah.class, zsg.a);
        ha4Var.c(u1h.class, jhg.a);
        ha4Var.c(w2h.class, fig.a);
        ha4Var.c(ivg.class, u8g.a);
        ha4Var.c(c1h.class, qgg.a);
        ha4Var.c(n2h.class, uhg.a);
        ha4Var.c(c0h.class, afg.a);
        ha4Var.c(u4h.class, ojg.a);
        ha4Var.c(p4h.class, jjg.a);
        ha4Var.c(bwf.class, v2g.a);
        ha4Var.c(lbh.class, ttg.a);
        ha4Var.c(qbh.class, cug.a);
        ha4Var.c(nbh.class, ytg.a);
        ha4Var.c(dvg.class, h8g.a);
        ha4Var.c(iyg.class, fdg.a);
        ha4Var.c(eyg.class, bdg.a);
        ha4Var.c(yxg.class, xcg.a);
        ha4Var.c(k5h.class, ykg.a);
        ha4Var.c(t5h.class, olg.a);
        ha4Var.c(o5h.class, elg.a);
        ha4Var.c(iyf.class, w4g.a);
        ha4Var.c(cyf.class, a5g.a);
        ha4Var.c(g9h.class, vpg.a);
        ha4Var.c(r9h.class, kqg.a);
        ha4Var.c(k9h.class, aqg.a);
        ha4Var.c(o9h.class, fqg.a);
        ha4Var.c(q1g.class, b7g.a);
        ha4Var.c(k1g.class, f7g.a);
        ha4Var.c(cbh.class, itg.a);
        ha4Var.c(zah.class, dtg.a);
    }

    @Override // of2
    public final boolean c0() {
        return false;
    }

    @Override // jm8
    public final Object e(ru9 ru9Var) {
        return Integer.valueOf(((tcg) ru9Var).b);
    }

    public final int f(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748838;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // z50
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(l(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override // of2
    public final boolean h1() {
        return false;
    }

    @Override // of2
    public final boolean i() {
        return true;
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (yx6.class) {
            yx6.a(context);
        }
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        return false;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        return false;
    }

    @Override // z50
    public final int k(int i, int i2, int i3) {
        return i / 2;
    }

    @Override // of2
    public final iod l2() {
        return null;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final wv5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        ovg.a(openRawResource);
                        ovg.a(byteArrayOutputStream);
                        px6 px6Var = new px6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        mc5 mc5Var = new mc5();
                        mc5Var.a = px6Var;
                        return mc5Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    ovg.a(openRawResource);
                    ovg.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0081 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0084 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(List list, nc3 nc3Var, p13 p13Var) {
        sb3 sb3Var;
        int i;
        List list2;
        Iterator it;
        ap9 ap9Var;
        Throwable th;
        if (p13Var instanceof sb3) {
            sb3Var = (sb3) p13Var;
            int i2 = sb3Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sb3Var.e = i2 - TLObject.FLAG_31;
                Object obj = sb3Var.c;
                i = sb3Var.e;
                Object obj2 = k23.a;
                if (i != 0) {
                    c4h.b(obj);
                    ArrayList arrayList = new ArrayList();
                    ub3 ub3Var = new ub3(list, arrayList, null);
                    sb3Var.a = arrayList;
                    sb3Var.e = 1;
                    if (nc3Var.a(ub3Var, sb3Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = sb3Var.b;
                    ap9Var = (ap9) sb3Var.a;
                    try {
                        c4h.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = ap9Var.a;
                        if (obj3 == null) {
                            ap9Var.a = th2;
                        } else {
                            hrg.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        v05 v05Var = (v05) it.next();
                        sb3Var.a = ap9Var;
                        sb3Var.b = it;
                        sb3Var.e = 2;
                        if (v05Var.invoke(sb3Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) ap9Var.a;
                    if (th == null) {
                        return fce.a;
                    }
                    throw th;
                }
                list2 = (List) sb3Var.a;
                c4h.b(obj);
                ap9 ap9Var2 = new ap9();
                it = list2.iterator();
                ap9Var = ap9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) ap9Var.a;
                if (th == null) {
                }
            }
        }
        sb3Var = new sb3(this, p13Var);
        Object obj4 = sb3Var.c;
        i = sb3Var.e;
        Object obj22 = k23.a;
        if (i != 0) {
        }
        ap9 ap9Var22 = new ap9();
        it = list2.iterator();
        ap9Var = ap9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) ap9Var.a;
        if (th == null) {
        }
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final sv5 newCameraUpdateLatLng(aw5 aw5Var) {
        LatLng latLng = new LatLng(aw5Var.a, aw5Var.b);
        try {
            tlf tlfVar = l1g.a;
            t2h.i(tlfVar, "CameraUpdateFactory is not initialized");
            Parcel R = tlfVar.R();
            brf.b(R, latLng);
            Parcel Q = tlfVar.Q(R, 8);
            ax5 T = h68.T(Q.readStrongBinder());
            Q.recycle();
            return new hc5(new mm0(T, (byte) 1));
        } catch (RemoteException e2) {
            j9f.j(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final sv5 newCameraUpdateLatLngBounds(uv5 uv5Var, int i) {
        LatLngBounds latLngBounds = ((ic5) uv5Var).a;
        try {
            tlf tlfVar = l1g.a;
            t2h.i(tlfVar, "CameraUpdateFactory is not initialized");
            Parcel R = tlfVar.R();
            brf.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = tlfVar.Q(R, 10);
            ax5 T = h68.T(Q.readStrongBinder());
            Q.recycle();
            return new hc5(new mm0(T, (byte) 1));
        } catch (RemoteException e2) {
            j9f.j(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final sv5 newCameraUpdateLatLngZoom(aw5 aw5Var, float f2) {
        LatLng latLng = new LatLng(aw5Var.a, aw5Var.b);
        try {
            tlf tlfVar = l1g.a;
            t2h.i(tlfVar, "CameraUpdateFactory is not initialized");
            Parcel R = tlfVar.R();
            brf.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = tlfVar.Q(R, 9);
            ax5 T = h68.T(Q.readStrongBinder());
            Q.recycle();
            return new hc5(new mm0(T, (byte) 1));
        } catch (RemoteException e2) {
            j9f.j(e2);
            return null;
        }
    }

    @Override // lme
    public final ime o(Class cls, w63 w63Var) {
        w63Var.getClass();
        return new naa();
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final tv5 onCreateCircleOptions() {
        al3 al3Var = new al3((byte) 9, false);
        gm2 gm2Var = new gm2();
        gm2Var.a = null;
        gm2Var.b = 0.0d;
        gm2Var.c = 10.0f;
        gm2Var.d = -16777216;
        gm2Var.e = 0;
        gm2Var.f = 0.0f;
        gm2Var.h = true;
        gm2Var.n = false;
        gm2Var.r = null;
        al3Var.b = gm2Var;
        return al3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final vv5 onCreateLatLngBoundsBuilder() {
        yo4 yo4Var = new yo4((byte) 6, false);
        jc6 jc6Var = new jc6((byte) 0);
        jc6Var.b = Double.POSITIVE_INFINITY;
        jc6Var.c = Double.NEGATIVE_INFINITY;
        jc6Var.d = Double.NaN;
        jc6Var.e = Double.NaN;
        yo4Var.b = jc6Var;
        return yo4Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final xv5 onCreateMapView(Context context) {
        iq2 iq2Var = new iq2((byte) 8, false);
        iq2Var.b = new qfa(iq2Var, context);
        return iq2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final yv5 onCreateMarkerOptions() {
        gk3 gk3Var = new gk3((byte) 13, false);
        iy6 iy6Var = new iy6();
        iy6Var.e = 0.5f;
        iy6Var.f = 1.0f;
        iy6Var.n = true;
        iy6Var.r = false;
        iy6Var.s = 0.0f;
        iy6Var.w = 0.5f;
        iy6Var.x = 0.0f;
        iy6Var.y = 1.0f;
        gk3Var.b = iy6Var;
        return gk3Var;
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // lme
    public final /* synthetic */ ime s(rm2 rm2Var, w63 w63Var) {
        return uwb.a(this, rm2Var, w63Var);
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final String u(long j) {
        return null;
    }

    @Override // of2
    public final int u0() {
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        f31.u(vf2Var.getContext(), str);
    }

    @Override // of2
    public final boolean w1() {
        return false;
    }

    @Override // of2
    public final boolean x0(long j) {
        return false;
    }

    @Override // of2
    public final void R0() {
    }

    @Override // ybe
    public final void a() {
    }

    @Override // of2
    public final void d2() {
    }

    @Override // of2
    public final void j() {
    }

    @Override // of2
    public final void k2() {
    }

    @Override // of2
    public final void p0() {
    }

    @Override // of2
    public final void r() {
    }

    @Override // of2
    public final void z1() {
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
    }

    @Override // of2
    public final void Y(int i) {
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
    }

    @Override // of2
    public final void e0(String str) {
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void K1(String str, String str2) {
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f2, float f3) {
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // of2
    public final void o0(vf2 vf2Var, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
