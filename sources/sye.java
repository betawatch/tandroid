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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sye implements ir9, nn8, xnc, z13, b60, vf4, IMapsProvider, guc, xf2, u4d, i60 {
    public static final sye a = new sye();
    public static final sye b = new sye();
    public static final sye c = new sye();
    public static final /* synthetic */ sye d = new sye();
    public static final /* synthetic */ sye e = new sye();
    public static final sye f = new sye();
    public static final sye h = new sye();
    public static final sye n = new sye();
    public static final sye r = new sye();
    public static final sye s = new sye();
    public static final sye w = new sye();
    public static final sye x = new sye();
    public static final /* synthetic */ sye y = new sye();

    public static pn6 d(on6 on6Var, re reVar) {
        IOException iOException = (IOException) reVar.c;
        if (!(iOException instanceof yu5)) {
            return null;
        }
        int i = ((yu5) iOException).c;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (on6Var.e) {
            if (on6Var.a(2)) {
                return new pn6(2, 60000L);
            }
            if (on6Var.a(1)) {
                return new pn6(1, 300000L);
            }
            return null;
        }
        if (on6Var.a(1)) {
            return new pn6(1, 300000L);
        }
        if (on6Var.a(2)) {
            return new pn6(2, 60000L);
        }
        return null;
    }

    public static long i(re reVar) {
        for (Throwable th = (IOException) reVar.c; th != null; th = th.getCause()) {
            if ((th instanceof bf8) || (th instanceof FileNotFoundException) || (th instanceof vu5) || (th instanceof yn6)) {
                return -9223372036854775807L;
            }
            if ((th instanceof pc3) && ((pc3) th).a == 2008) {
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

    @Override // xf2
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // vf4
    public final void A1(iha ihaVar) {
        throw new UnsupportedOperationException();
    }

    @Override // xf2
    public final boolean G() {
        return false;
    }

    @Override // xf2
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // xf2
    public final cv8 H1() {
        return null;
    }

    @Override // xf2
    public final boolean I() {
        return false;
    }

    @Override // xf2
    public final boolean J1(long j) {
        return false;
    }

    @Override // i60
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            wo6.j("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            wo6.j(dg9.m(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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

    @Override // xf2
    public final int N() {
        return 0;
    }

    @Override // xf2
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override // xf2
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override // xf2
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // xf2
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override // xf2
    public final iy1 R() {
        return null;
    }

    @Override // xf2
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override // xf2
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override // xf2
    public final boolean X() {
        return false;
    }

    @Override // xf2
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override // nn8
    public final Object a(vv9 vv9Var) {
        return Integer.valueOf(((cve) vv9Var).b);
    }

    @Override // vf4
    public final void a0() {
        throw new UnsupportedOperationException();
    }

    @Override // ir9
    public final void accept(Object obj, Object obj2) {
        sr6 sr6Var = r7e.H;
        ((szd) ((x9g) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // xnc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // xf2
    public final boolean b() {
        return false;
    }

    @Override // xf2
    public final boolean b0() {
        return false;
    }

    public final void c(oa4 oa4Var) {
        oa4Var.c(dmf.class, s0f.a);
        oa4Var.c(rtf.class, wbf.a);
        oa4Var.c(gmf.class, x0f.a);
        oa4Var.c(umf.class, h1f.a);
        oa4Var.c(lmf.class, d1f.a);
        oa4Var.c(qmf.class, m1f.a);
        oa4Var.c(lhf.class, nwe.a);
        oa4Var.c(ghf.class, hwe.a);
        oa4Var.c(zjf.class, gze.a);
        oa4Var.c(ftf.class, z9f.a);
        oa4Var.c(dhf.class, bwe.a);
        oa4Var.c(xgf.class, vve.a);
        oa4Var.c(fof.class, b4f.a);
        oa4Var.c(pvf.class, uxe.a);
        oa4Var.c(hjf.class, hye.a);
        oa4Var.c(qif.class, oxe.a);
        oa4Var.c(w2c.class, g4f.a);
        oa4Var.c(usf.class, l9f.a);
        oa4Var.c(ysf.class, r9f.a);
        oa4Var.c(isf.class, f9f.a);
        oa4Var.c(knf.class, v2f.a);
        oa4Var.c(nvf.class, wqe.a);
        oa4Var.c(qnf.class, b3f.a);
        oa4Var.c(oof.class, m4f.a);
        oa4Var.c(xpf.class, q5f.a);
        oa4Var.c(opf.class, k5f.a);
        oa4Var.c(dpf.class, d5f.a);
        oa4Var.c(pqf.class, o6f.a);
        oa4Var.c(sqf.class, u6f.a);
        oa4Var.c(zqf.class, g7f.a);
        oa4Var.c(vqf.class, a7f.a);
        oa4Var.c(gnf.class, q2f.a);
        oa4Var.c(crf.class, l7f.a);
        oa4Var.c(erf.class, p7f.a);
        oa4Var.c(hrf.class, t7f.a);
        oa4Var.c(mrf.class, z7f.a);
        oa4Var.c(esf.class, x8f.a);
        oa4Var.c(bsf.class, c9f.a);
        oa4Var.c(lqf.class, u5f.a);
        oa4Var.c(alf.class, k0f.a);
        oa4Var.c(eqf.class, c6f.a);
        oa4Var.c(aqf.class, y5f.a);
        oa4Var.c(iqf.class, h6f.a);
        oa4Var.c(atf.class, v9f.a);
        oa4Var.c(auf.class, pcf.a);
        oa4Var.c(jef.class, nse.a);
        oa4Var.c(bef.class, yre.a);
        oa4Var.c(xdf.class, rre.a);
        oa4Var.c(fef.class, ese.a);
        oa4Var.c(qef.class, yse.a);
        oa4Var.c(oef.class, sse.a);
        oa4Var.c(uef.class, ete.a);
        oa4Var.c(xef.class, jte.a);
        oa4Var.c(rff.class, que.a);
        oa4Var.c(zff.class, vue.a);
        oa4Var.c(cgf.class, zue.a);
        oa4Var.c(rke.class, bqe.a);
        oa4Var.c(yke.class, mqe.a);
        oa4Var.c(uke.class, gqe.a);
        oa4Var.c(jkf.class, yze.a);
        oa4Var.c(rhf.class, uwe.a);
        oa4Var.c(y9.class, ile.a);
        oa4Var.c(qee.class, ple.a);
        oa4Var.c(hif.class, exe.a);
        oa4Var.c(n46.class, hme.a);
        oa4Var.c(zee.class, nme.a);
        oa4Var.c(dhe.class, nne.a);
        oa4Var.c(vge.class, tne.a);
        oa4Var.c(ofe.class, tme.a);
        oa4Var.c(jfe.class, zme.a);
        oa4Var.c(eie.class, yne.a);
        oa4Var.c(she.class, coe.a);
        oa4Var.c(rie.class, hoe.a);
        oa4Var.c(lie.class, loe.a);
        oa4Var.c(mke.class, upe.a);
        oa4Var.c(gke.class, ype.a);
        oa4Var.c(bje.class, qoe.a);
        oa4Var.c(xie.class, voe.a);
        oa4Var.c(mje.class, ape.a);
        oa4Var.c(ije.class, epe.a);
        oa4Var.c(tuf.class, yaf.a);
        oa4Var.c(cuf.class, zwe.a);
        oa4Var.c(luf.class, i2f.a);
        oa4Var.c(juf.class, d2f.a);
        oa4Var.c(euf.class, cye.a);
        oa4Var.c(quf.class, raf.a);
        oa4Var.c(ouf.class, oaf.a);
        oa4Var.c(xuf.class, ebf.a);
        oa4Var.c(huf.class, mze.a);
        oa4Var.c(evf.class, ycf.a);
        oa4Var.c(cvf.class, ddf.a);
        oa4Var.c(zuf.class, vcf.a);
        oa4Var.c(gtf.class, ibf.a);
        oa4Var.c(dkf.class, sze.a);
        oa4Var.c(flf.class, o0f.a);
        oa4Var.c(rdf.class, cre.a);
        oa4Var.c(ljf.class, zye.a);
        oa4Var.c(wkf.class, d0f.a);
        oa4Var.c(lif.class, jxe.a);
        oa4Var.c(dra.class, x1f.a);
        oa4Var.c(ymf.class, s1f.a);
        oa4Var.c(kee.class, ele.a);
        oa4Var.c(utf.class, ccf.a);
        oa4Var.c(ytf.class, lcf.a);
        oa4Var.c(vtf.class, hcf.a);
        oa4Var.c(mdf.class, pqe.a);
        oa4Var.c(rgf.class, ove.a);
        oa4Var.c(ngf.class, kve.a);
        oa4Var.c(hgf.class, gve.a);
        oa4Var.c(tnf.class, h3f.a);
        oa4Var.c(bof.class, x3f.a);
        oa4Var.c(exb.class, n3f.a);
        oa4Var.c(rge.class, ene.a);
        oa4Var.c(lge.class, ine.a);
        oa4Var.c(prf.class, e8f.a);
        oa4Var.c(asf.class, t8f.a);
        oa4Var.c(trf.class, j8f.a);
        oa4Var.c(xrf.class, o8f.a);
        oa4Var.c(zje.class, jpe.a);
        oa4Var.c(tje.class, npe.a);
        oa4Var.c(ltf.class, rbf.a);
        oa4Var.c(itf.class, mbf.a);
    }

    public final int e(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // xf2
    public final boolean e1() {
        return false;
    }

    @Override // xf2
    public final boolean e2(int i) {
        return false;
    }

    @Override // xf2
    public final boolean f() {
        return true;
    }

    @Override // xf2
    public final /* synthetic */ boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override // xf2
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        return false;
    }

    @Override // xf2
    public final boolean g1(eg2 eg2Var, int i) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748835;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // u4d
    public final r4d h(Class cls, f73 f73Var) {
        f73Var.getClass();
        return new uba();
    }

    @Override // xf2
    public final n6c h2() {
        return null;
    }

    @Override // xf2
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (ty6.class) {
            ty6.f(context);
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final hw5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        vdf.a(openRawResource);
                        vdf.a(byteArrayOutputStream);
                        ky6 ky6Var = new ky6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        tc5 tc5Var = new tc5();
                        tc5Var.a = ky6Var;
                        return tc5Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    vdf.a(openRawResource);
                    vdf.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
    }

    @Override // b60
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(l(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override // xf2
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // b60
    public final int n(int i, int i2, int i3) {
        return i / 2;
    }

    @Override // vf4
    public final vmc n1(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final dw5 newCameraUpdateLatLng(lw5 lw5Var) {
        LatLng latLng = new LatLng(lw5Var.a, lw5Var.b);
        try {
            b4e b4eVar = nje.a;
            zkf.i(b4eVar, "CameraUpdateFactory is not initialized");
            Parcel R = b4eVar.R();
            j9e.b(R, latLng);
            Parcel Q = b4eVar.Q(R, 8);
            lx5 T = a78.T(Q.readStrongBinder());
            Q.recycle();
            return new pc5(new pm0(T, (byte) 1));
        } catch (RemoteException e2) {
            uod.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final dw5 newCameraUpdateLatLngBounds(fw5 fw5Var, int i) {
        LatLngBounds latLngBounds = ((qc5) fw5Var).a;
        try {
            b4e b4eVar = nje.a;
            zkf.i(b4eVar, "CameraUpdateFactory is not initialized");
            Parcel R = b4eVar.R();
            j9e.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = b4eVar.Q(R, 10);
            lx5 T = a78.T(Q.readStrongBinder());
            Q.recycle();
            return new pc5(new pm0(T, (byte) 1));
        } catch (RemoteException e2) {
            uod.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final dw5 newCameraUpdateLatLngZoom(lw5 lw5Var, float f2) {
        LatLng latLng = new LatLng(lw5Var.a, lw5Var.b);
        try {
            b4e b4eVar = nje.a;
            zkf.i(b4eVar, "CameraUpdateFactory is not initialized");
            Parcel R = b4eVar.R();
            j9e.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = b4eVar.Q(R, 9);
            lx5 T = a78.T(Q.readStrongBinder());
            Q.recycle();
            return new pc5(new pm0(T, (byte) 1));
        } catch (RemoteException e2) {
            uod.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ew5 onCreateCircleOptions() {
        ei3 ei3Var = new ei3();
        pm2 pm2Var = new pm2();
        pm2Var.a = null;
        pm2Var.b = 0.0d;
        pm2Var.c = 10.0f;
        pm2Var.d = -16777216;
        pm2Var.e = 0;
        pm2Var.f = 0.0f;
        pm2Var.h = true;
        pm2Var.n = false;
        pm2Var.r = null;
        ei3Var.a = pm2Var;
        return ei3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final gw5 onCreateLatLngBoundsBuilder() {
        up4 up4Var = new up4((byte) 7, false);
        tc6 tc6Var = new tc6((byte) 0);
        tc6Var.b = Double.POSITIVE_INFINITY;
        tc6Var.c = Double.NEGATIVE_INFINITY;
        tc6Var.d = Double.NaN;
        tc6Var.e = Double.NaN;
        up4Var.b = tc6Var;
        return up4Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final iw5 onCreateMapView(Context context) {
        rq2 rq2Var = new rq2((byte) 8, false);
        rq2Var.b = new wga(rq2Var, context);
        return rq2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final jw5 onCreateMarkerOptions() {
        oo4 oo4Var = new oo4((byte) 7, false);
        dz6 dz6Var = new dz6();
        dz6Var.e = 0.5f;
        dz6Var.f = 1.0f;
        dz6Var.n = true;
        dz6Var.r = false;
        dz6Var.s = 0.0f;
        dz6Var.w = 0.5f;
        dz6Var.x = 0.0f;
        dz6Var.y = 1.0f;
        oo4Var.b = dz6Var;
        return oo4Var;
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
    public final Object p(List list, wc3 wc3Var, y13 y13Var) {
        bc3 bc3Var;
        int i;
        List list2;
        Iterator it;
        fq9 fq9Var;
        Throwable th;
        if (y13Var instanceof bc3) {
            bc3Var = (bc3) y13Var;
            int i2 = bc3Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bc3Var.e = i2 - TLObject.FLAG_31;
                Object obj = bc3Var.c;
                i = bc3Var.e;
                Object obj2 = t23.a;
                if (i != 0) {
                    jmf.b(obj);
                    ArrayList arrayList = new ArrayList();
                    dc3 dc3Var = new dc3(list, arrayList, null);
                    bc3Var.a = arrayList;
                    bc3Var.e = 1;
                    if (wc3Var.a(dc3Var, bc3Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = bc3Var.b;
                    fq9Var = (fq9) bc3Var.a;
                    try {
                        jmf.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = fq9Var.a;
                        if (obj3 == null) {
                            fq9Var.a = th2;
                        } else {
                            i9f.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        c15 c15Var = (c15) it.next();
                        bc3Var.a = fq9Var;
                        bc3Var.b = it;
                        bc3Var.e = 2;
                        if (c15Var.invoke(bc3Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) fq9Var.a;
                    if (th == null) {
                        return nuc.a;
                    }
                    throw th;
                }
                list2 = (List) bc3Var.a;
                jmf.b(obj);
                fq9 fq9Var2 = new fq9();
                it = list2.iterator();
                fq9Var = fq9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) fq9Var.a;
                if (th == null) {
                }
            }
        }
        bc3Var = new bc3(this, y13Var);
        Object obj4 = bc3Var.c;
        i = bc3Var.e;
        Object obj22 = t23.a;
        if (i != 0) {
        }
        fq9 fq9Var22 = new fq9();
        it = list2.iterator();
        fq9Var = fq9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) fq9Var.a;
        if (th == null) {
        }
    }

    @Override // xf2
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // xf2
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override // xf2
    public final String s(long j) {
        return null;
    }

    @Override // xf2
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override // u4d
    public final /* synthetic */ r4d t(an2 an2Var, f73 f73Var) {
        return xyb.a(this, an2Var, f73Var);
    }

    @Override // xf2
    public final int t0() {
        return 0;
    }

    @Override // xf2
    public final boolean t1() {
        return false;
    }

    @Override // xf2
    public final boolean x0(long j) {
        return false;
    }

    @Override // xf2
    public final boolean y1(co coVar) {
        return false;
    }

    @Override // xf2
    public final void R0() {
    }

    @Override // xf2
    public final void a2() {
    }

    @Override // guc
    public final void g() {
    }

    @Override // xf2
    public final void g2() {
    }

    @Override // xf2
    public final void j() {
    }

    @Override // xf2
    public final void o0() {
    }

    @Override // xf2
    public final void q() {
    }

    @Override // xf2
    public final void x1() {
    }

    @Override // xf2
    public final void C0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void E(eg2 eg2Var) {
    }

    @Override // xf2
    public final void E1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void G1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void L0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void M1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void O(eg2 eg2Var) {
    }

    @Override // xf2
    public final void P0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void Q(eg2 eg2Var) {
    }

    @Override // xf2
    public final void S(fi7 fi7Var) {
    }

    @Override // xf2
    public final void S0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void V0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void W(int i) {
    }

    @Override // xf2
    public final void X0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void b2(eg2 eg2Var) {
    }

    @Override // xf2
    public final void c0(fi7 fi7Var) {
    }

    @Override // xf2
    public final void d0(String str) {
    }

    @Override // xf2
    public final void d1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void g0(eg2 eg2Var) {
    }

    @Override // xf2
    public final void i2(eg2 eg2Var) {
    }

    @Override // xf2
    public final void j1(ci7 ci7Var) {
    }

    @Override // xf2
    public final void k(eg2 eg2Var) {
    }

    @Override // xf2
    public final void s1(eg2 eg2Var) {
    }

    @Override // xf2
    public final void z(eg2 eg2Var) {
    }

    @Override // xf2
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override // xf2
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // xf2
    public final void I1(String str, String str2) {
    }

    @Override // xf2
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // xf2
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // xf2
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override // xf2
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override // xf2
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override // xf2
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // xf2
    public final void o1(eg2 eg2Var, int i) {
    }

    @Override // xf2
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override // xf2
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    @Override // xf2
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override // xf2
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // xf2
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // xf2
    public final void M0(eg2 eg2Var, float f2, float f3) {
    }

    @Override // xf2
    public final void Z1(eg2 eg2Var, float f2, float f3) {
    }

    @Override // xf2
    public final void c1(eg2 eg2Var, float f2, float f3) {
    }

    @Override // xf2
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override // xf2
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override // xf2
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override // xf2
    public final void v(eg2 eg2Var, float f2, float f3) {
    }

    @Override // xf2
    public final void V(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // xf2
    public final void n0(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    @Override // xf2
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // xf2
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // xf2
    public final void F(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // xf2
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // xf2
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // xf2
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // xf2
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
