// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.Trace;
import android.text.Editable;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.nio.channels.FileLock;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qii implements eq2, h13, ma9, r9f, wch, v05, iy1, u05, cba, l50, g84, IMapsProvider, yc4, ho6 {
    public static qii b;
    public final /* synthetic */ byte a;
    public static final qii c = new qii(1);
    public static final qii d = new qii(2);
    public static final qii e = new qii(3);
    public static final /* synthetic */ qii f = new qii(4);
    public static final qii h = new qii(5);
    public static final qii n = new qii(6);
    public static final /* synthetic */ qii r = new qii(7);
    public static final qii s = new qii(8);
    public static final qii w = new qii(9);
    public static final qii x = new qii(10);
    public static final /* synthetic */ qii y = new qii(11);
    public static final qii H = new qii(12);
    public static final /* synthetic */ qii I = new qii(13);

    public qii() {
        this.a = (byte) 25;
        new TreeMap(String.CASE_INSENSITIVE_ORDER).clear();
    }

    public static MediaCodec h(sq sqVar) {
        String str = ((mo6) sqVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    public static laa i(asi asiVar) {
        return new laa(System.currentTimeMillis() + 3600000, new c50(8), new f20(true, false, false), 10.0d, 1.2d, 60);
    }

    public static pw2 m(Editable editable, int i) {
        pw2[] pw2VarArr = (pw2[]) editable.getSpans(0, editable.length(), pw2.class);
        if (pw2VarArr.length == 0) {
            return null;
        }
        for (int length = pw2VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(pw2VarArr[i2]) == 17) {
                pw2 pw2Var = pw2VarArr[i2];
                if (pw2Var.a == i) {
                    return pw2Var;
                }
            }
        }
        return null;
    }

    public static boolean n(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = ow2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new pn(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), pn.class);
                if (spans.length != 0) {
                    int length = spans.length;
                    while (true) {
                        if (length <= 0) {
                            break;
                        }
                        int i = length - 1;
                        if (editable.getSpanFlags(spans[i]) == 17) {
                            obj = spans[i];
                            break;
                        }
                        length--;
                    }
                }
                Object obj2 = (pn) obj;
                if (obj2 != null) {
                    int spanStart = editable.getSpanStart(obj2);
                    editable.removeSpan(obj2);
                    if (spanStart != editable.length()) {
                        editable.setSpan(obj2, spanStart, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
            }
            return false;
        }
        if (str.equals("spoiler")) {
            if (z) {
                editable.setSpan(new pw2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object m = m(editable, 0);
            if (m != null) {
                int spanStart2 = editable.getSpanStart(m);
                editable.removeSpan(m);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(m, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (str.equals("pre")) {
            if (z) {
                String a2 = ow2.a("language", attributes);
                if (a2 == null) {
                    a2 = ow2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = ow2.a("lng", attributes);
                }
                editable.setSpan(new pw2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object m2 = m(editable, 1);
            if (m2 != null) {
                int spanStart3 = editable.getSpanStart(m2);
                editable.removeSpan(m2);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(m2, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (!str.equals("blockquote")) {
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new pw2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object m3 = m(editable, 3);
                if (m3 != null) {
                    int spanStart4 = editable.getSpanStart(m3);
                    editable.removeSpan(m3);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(m3, spanStart4, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
        if (z) {
            String a3 = ow2.a("class", attributes);
            if (ow2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new pw2(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        pw2[] pw2VarArr = (pw2[]) editable.getSpans(0, editable.length(), pw2.class);
        for (int length2 = pw2VarArr.length - 1; length2 >= 0; length2--) {
            pw2 pw2Var = pw2VarArr[length2];
            if (editable.getSpanFlags(pw2Var) == 17 && ((b2 = pw2Var.a) == 2 || b2 == 3)) {
                obj = pw2Var;
                break;
            }
        }
        if (obj != null) {
            int spanStart5 = editable.getSpanStart(obj);
            editable.removeSpan(obj);
            if (spanStart5 != editable.length()) {
                editable.setSpan(obj, spanStart5, editable.length(), 33);
                return true;
            }
            return true;
        }
        return false;
    }

    public static synchronized void o() {
        synchronized (qii.class) {
            if (b == null) {
                b = new qii((byte) 0);
            }
        }
    }

    @Override // iy1
    public final boolean A0(long j) {
        return false;
    }

    @Override // iy1
    public final boolean C0() {
        return false;
    }

    @Override // g84
    public final p8f D1(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        switch (this.a) {
            case 1:
                Object h2 = ll2Var.h(new y19(v46.class, Executor.class));
                h2.getClass();
                return new d54((Executor) h2);
            default:
                return new p6h((ih7) ll2Var.b(ih7.class));
        }
    }

    @Override // iy1
    public final boolean G0() {
        return false;
    }

    @Override // g84
    public final void I1(qy9 qy9Var) {
        throw new UnsupportedOperationException();
    }

    @Override // g84
    public final void J0() {
        throw new UnsupportedOperationException();
    }

    @Override // iy1
    public final ohd S() {
        return null;
    }

    @Override // iy1
    public final boolean T0() {
        return false;
    }

    @Override // ho6
    public final io6 a(sq sqVar) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = h(sqVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) sqVar.d;
            mediaCodec.configure((MediaFormat) sqVar.b, surface, (MediaCrypto) sqVar.e, (surface == null && ((mo6) sqVar.a).h && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new oeb(mediaCodec, (dk6) sqVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        dg6 dg6Var = isg.H;
        jkg jkgVar = (jkg) ((jui) obj).k();
        jkgVar.W(jkgVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // r9f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // yc4
    public final String c() {
        return null;
    }

    @Override // cba
    public final laa d(asi asiVar, JSONObject jSONObject) {
        return i(asiVar);
    }

    public final void e(d34 d34Var) {
        d34Var.a(jvh.class, r7h.a);
        d34Var.a(c6i.class, fkh.a);
        d34Var.a(kvh.class, v7h.a);
        d34Var.a(cwh.class, g8h.a);
        d34Var.a(qvh.class, f8h.a);
        d34Var.a(yvh.class, p8h.a);
        d34Var.a(oqh.class, o3h.a);
        d34Var.a(lqh.class, k3h.a);
        d34Var.a(lsh.class, r5h.a);
        d34Var.a(u4i.class, whh.a);
        d34Var.a(kqh.class, e3h.a);
        d34Var.a(cqh.class, y2h.a);
        d34Var.a(uxh.class, lah.a);
        d34Var.a(c9i.class, z4h.a);
        d34Var.a(srh.class, l5h.a);
        d34Var.a(mrh.class, t4h.a);
        d34Var.a(vxh.class, tah.a);
        d34Var.a(h4i.class, hhh.a);
        d34Var.a(i4i.class, mhh.a);
        d34Var.a(c4i.class, ahh.a);
        d34Var.a(twh.class, r9h.a);
        d34Var.a(x8i.class, czg.a);
        d34Var.a(bxh.class, w9h.a);
        d34Var.a(dyh.class, yah.a);
        d34Var.a(ryh.class, jbh.a);
        d34Var.a(jyh.class, hbh.a);
        d34Var.a(iyh.class, zah.a);
        d34Var.a(o1i.class, adh.a);
        d34Var.a(p1i.class, fdh.a);
        d34Var.a(d2i.class, rdh.a);
        d34Var.a(y1i.class, ldh.a);
        d34Var.a(swh.class, n9h.a);
        d34Var.a(e2i.class, wdh.a);
        d34Var.a(o2i.class, dfh.a);
        d34Var.a(t2i.class, ifh.a);
        d34Var.a(u2i.class, sfh.a);
        d34Var.a(t3i.class, ogh.a);
        d34Var.a(s3i.class, ugh.a);
        d34Var.a(j1i.class, pbh.a);
        d34Var.a(oth.class, f7h.a);
        d34Var.a(j0i.class, lch.a);
        d34Var.a(gzh.class, ech.a);
        d34Var.a(z0i.class, rch.a);
        d34Var.a(p4i.class, rhh.a);
        d34Var.a(o6i.class, blh.a);
        d34Var.a(dnh.class, a0h.a);
        d34Var.a(qmh.class, qzg.a);
        d34Var.a(kmh.class, nzg.a);
        d34Var.a(vmh.class, wzg.a);
        d34Var.a(onh.class, e1h.a);
        d34Var.a(inh.class, y0h.a);
        d34Var.a(el2.class, i1h.a);
        d34Var.a(eoh.class, q1h.a);
        d34Var.a(joh.class, v1h.a);
        d34Var.a(noh.class, z1h.a);
        d34Var.a(xoh.class, f2h.a);
        d34Var.a(srg.class, kyg.a);
        d34Var.a(esg.class, syg.a);
        d34Var.a(xrg.class, qyg.a);
        d34Var.a(vsh.class, t6h.a);
        d34Var.a(tqh.class, v3h.a);
        d34Var.a(rng.class, nsg.a);
        d34Var.a(jng.class, ssg.a);
        d34Var.a(arh.class, g4h.a);
        d34Var.a(cog.class, xsg.a);
        d34Var.a(xng.class, ctg.a);
        d34Var.a(spg.class, gvg.a);
        d34Var.a(mpg.class, mvg.a);
        d34Var.a(log.class, gtg.a);
        d34Var.a(gog.class, mtg.a);
        d34Var.a(bqg.class, qvg.a);
        d34Var.a(vpg.class, vvg.a);
        d34Var.a(iqg.class, ewg.a);
        d34Var.a(gqg.class, iwg.a);
        d34Var.a(prg.class, yxg.a);
        d34Var.a(mrg.class, eyg.a);
        d34Var.a(tqg.class, owg.a);
        d34Var.a(nqg.class, vwg.a);
        d34Var.a(arg.class, dxg.a);
        d34Var.a(xqg.class, jxg.a);
        d34Var.a(b8i.class, pih.a);
        d34Var.a(w6i.class, z3h.a);
        d34Var.a(n7i.class, i9h.a);
        d34Var.a(j7i.class, d9h.a);
        d34Var.a(a7i.class, e5h.a);
        d34Var.a(w7i.class, hih.a);
        d34Var.a(o7i.class, bih.a);
        d34Var.a(c8i.class, uih.a);
        d34Var.a(b7i.class, v5h.a);
        d34Var.a(o8i.class, klh.a);
        d34Var.a(n8i.class, qlh.a);
        d34Var.a(j8i.class, jlh.a);
        d34Var.a(v4i.class, mjh.a);
        d34Var.a(qsh.class, c6h.a);
        d34Var.a(wth.class, m7h.a);
        d34Var.a(fmh.class, hzg.a);
        d34Var.a(xrh.class, q5h.a);
        d34Var.a(ath.class, z6h.a);
        d34Var.a(grh.class, m4h.a);
        d34Var.a(mwh.class, y8h.a);
        d34Var.a(dwh.class, u8h.a);
        d34Var.a(dng.class, ksg.a);
        d34Var.a(d6i.class, lkh.a);
        d34Var.a(n6i.class, xkh.a);
        d34Var.a(k6i.class, qkh.a);
        d34Var.a(zlh.class, wyg.a);
        d34Var.a(wph.class, r2h.a);
        d34Var.a(pph.class, l2h.a);
        d34Var.a(yoh.class, k2h.a);
        d34Var.a(gxh.class, aah.a);
        d34Var.a(pxh.class, hah.a);
        d34Var.a(hxh.class, gah.a);
        d34Var.a(ipg.class, tug.a);
        d34Var.a(dpg.class, zug.a);
        d34Var.a(d3i.class, tfh.a);
        d34Var.a(n3i.class, igh.a);
        d34Var.a(h3i.class, xfh.a);
        d34Var.a(i3i.class, hgh.a);
        d34Var.a(irg.class, pxg.a);
        d34Var.a(drg.class, vxg.a);
        d34Var.a(q5i.class, zjh.a);
        d34Var.a(m5i.class, tjh.a);
    }

    @Override // l50
    public final void g(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            ld6.l("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            ld6.l(dja.j(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
            return;
        }
        int remaining = shortBuffer.remaining() / i3;
        int ceil = (int) Math.ceil((i2 / i) * remaining);
        int i4 = remaining - ceil;
        float f2 = ceil;
        float f3 = f2 / f2;
        float f4 = i4;
        float f5 = f4 / f4;
        while (ceil > 0 && i4 > 0) {
            if (f3 >= f5) {
                shortBuffer2.put(shortBuffer.get());
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer.get());
                }
                ceil--;
                f3 = ceil / f2;
            } else {
                shortBuffer.position(shortBuffer.position() + i3);
                i4--;
                f5 = i4 / f4;
            }
        }
    }

    @Override // iy1
    public final bu1 g0() {
        return null;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748838;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (um6.class) {
            um6.f(context);
        }
    }

    @Override // iy1
    public final boolean j0() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:10:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(FileOutputStream fileOutputStream, iw2 iw2Var) {
        sj7 sj7Var;
        int i;
        FileOutputStream fileOutputStream2;
        long j;
        sj7 sj7Var2;
        if (iw2Var instanceof sj7) {
            sj7Var = (sj7) iw2Var;
            int i2 = sj7Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sj7Var.e = i2 - TLObject.FLAG_31;
                Object obj = sj7Var.c;
                i = sj7Var.e;
                if (i == 0) {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = sj7Var.b;
                    FileOutputStream fileOutputStream3 = sj7Var.a;
                    d8i.b(obj);
                    fileOutputStream2 = fileOutputStream3;
                    sj7Var2 = sj7Var;
                    j <<= 1;
                    if (j <= 60000) {
                        FileLock lock = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                        lock.getClass();
                        return lock;
                    }
                    try {
                    } catch (IOException e2) {
                        String message = e2.getMessage();
                        if (message == null || qab.f(0, 2, message, "Resource deadlock would occur") < 0) {
                            throw e2;
                        }
                        sj7Var2.a = fileOutputStream2;
                        sj7Var2.b = j;
                        sj7Var2.e = 1;
                        Object a = ath.a(j, sj7Var2);
                        dx2 dx2Var = dx2.a;
                        if (a == dx2Var) {
                            return dx2Var;
                        }
                    }
                    FileLock lock2 = fileOutputStream2.getChannel().lock(0L, Long.MAX_VALUE, false);
                    lock2.getClass();
                    return lock2;
                }
                d8i.b(obj);
                fileOutputStream2 = fileOutputStream;
                j = 10;
                sj7Var2 = sj7Var;
                if (j <= 60000) {
                }
            }
        }
        sj7Var = new sj7(this, iw2Var);
        Object obj2 = sj7Var.c;
        i = sj7Var.e;
        if (i == 0) {
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final hl5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        n0i.a(openRawResource);
                        n0i.a(byteArrayOutputStream);
                        nm6 nm6Var = new nm6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        u35 u35Var = new u35();
                        u35Var.a = nm6Var;
                        return u35Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    n0i.a(openRawResource);
                    n0i.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final dl5 newCameraUpdateLatLng(ll5 ll5Var) {
        LatLng latLng = new LatLng(ll5Var.a, ll5Var.b);
        try {
            uog uogVar = f6h.a;
            c7i.i(uogVar, "CameraUpdateFactory is not initialized");
            Parcel R = uogVar.R();
            aug.b(R, latLng);
            Parcel Q = uogVar.Q(R, 8);
            lm5 T = xt7.T(Q.readStrongBinder());
            Q.recycle();
            return new q35(new mm9(T));
        } catch (RemoteException e2) {
            tag.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final dl5 newCameraUpdateLatLngBounds(fl5 fl5Var, int i) {
        LatLngBounds latLngBounds = ((r35) fl5Var).a;
        try {
            uog uogVar = f6h.a;
            c7i.i(uogVar, "CameraUpdateFactory is not initialized");
            Parcel R = uogVar.R();
            aug.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = uogVar.Q(R, 10);
            lm5 T = xt7.T(Q.readStrongBinder());
            Q.recycle();
            return new q35(new mm9(T));
        } catch (RemoteException e2) {
            tag.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final dl5 newCameraUpdateLatLngZoom(ll5 ll5Var, float f2) {
        LatLng latLng = new LatLng(ll5Var.a, ll5Var.b);
        try {
            uog uogVar = f6h.a;
            c7i.i(uogVar, "CameraUpdateFactory is not initialized");
            Parcel R = uogVar.R();
            aug.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = uogVar.Q(R, 9);
            lm5 T = xt7.T(Q.readStrongBinder());
            Q.recycle();
            return new q35(new mm9(T));
        } catch (RemoteException e2) {
            tag.k(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final el5 onCreateCircleOptions() {
        o53 o53Var = new o53((byte) 15, false);
        mh2 mh2Var = new mh2();
        mh2Var.a = null;
        mh2Var.b = 0.0d;
        mh2Var.c = 10.0f;
        mh2Var.d = -16777216;
        mh2Var.e = 0;
        mh2Var.f = 0.0f;
        mh2Var.h = true;
        mh2Var.n = false;
        mh2Var.r = null;
        o53Var.b = mh2Var;
        return o53Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final gl5 onCreateLatLngBoundsBuilder() {
        se3 se3Var = new se3((byte) 12);
        b16 b16Var = new b16((byte) 0);
        b16Var.b = Double.POSITIVE_INFINITY;
        b16Var.c = Double.NEGATIVE_INFINITY;
        b16Var.d = Double.NaN;
        b16Var.e = Double.NaN;
        se3Var.b = b16Var;
        return se3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final il5 onCreateMapView(Context context) {
        ll2 ll2Var = new ll2((byte) 9, false);
        ll2Var.b = new ey9(ll2Var, context);
        return ll2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final jl5 onCreateMarkerOptions() {
        ya3 ya3Var = new ya3((byte) 13, false);
        en6 en6Var = new en6();
        en6Var.e = 0.5f;
        en6Var.f = 1.0f;
        en6Var.n = true;
        en6Var.r = false;
        en6Var.s = 0.0f;
        en6Var.w = 0.5f;
        en6Var.x = 0.0f;
        en6Var.y = 1.0f;
        ya3Var.b = en6Var;
        return ya3Var;
    }

    @Override // iy1
    public final boolean s() {
        return false;
    }

    @Override // iy1
    public final int v0() {
        return 0;
    }

    @Override // iy1
    public final int w() {
        return 0;
    }

    @Override // iy1
    public final i0d w0() {
        return null;
    }

    @Override // iy1
    public final ylc z() {
        return null;
    }

    @Override // wch
    public final Object zza() {
        dg6 dg6Var = kui.n;
        dg6 dg6Var2 = ee1.l;
        c7i.e("Must be called from the main thread.");
        ee1 ee1Var = ee1.n;
        c7i.h(ee1Var);
        c7i.e("Must be called from the main thread.");
        return ee1Var.e.a;
    }

    public /* synthetic */ qii(byte b2) {
        this.a = b2;
    }

    @Override // iy1
    public final void A() {
    }

    @Override // iy1
    public final void F0() {
    }

    @Override // iy1
    public final void H() {
    }

    @Override // iy1
    public final void H0() {
    }

    @Override // iy1
    public final void I0() {
    }

    @Override // iy1
    public final void L0() {
    }

    @Override // iy1
    public final void M() {
    }

    @Override // u05
    public final void N() {
    }

    @Override // iy1
    public final void X0() {
    }

    @Override // iy1
    public final void Z0() {
    }

    @Override // yc4
    public final void b() {
    }

    @Override // iy1
    public final void c0() {
    }

    @Override // iy1
    public final void e0() {
    }

    @Override // v05
    public final void f() {
    }

    @Override // iy1
    public final void h1() {
    }

    @Override // iy1
    public final void i0() {
    }

    @Override // u05
    public final void j() {
    }

    @Override // iy1
    public final void k0() {
    }

    @Override // iy1
    public final void l() {
    }

    @Override // iy1
    public final void n0() {
    }

    @Override // iy1
    public final void p() {
    }

    @Override // iy1
    public final void p0() {
    }

    @Override // iy1
    public final void p1() {
    }

    @Override // iy1
    public final void s1() {
    }

    @Override // iy1
    public final void v1() {
    }

    @Override // iy1
    public final void y1() {
    }

    @Override // iy1
    public final void B(float f2) {
    }

    @Override // iy1
    public final void D(boolean z) {
    }

    @Override // iy1
    public final void S0(CharSequence charSequence) {
    }

    @Override // iy1
    public final void d0(boolean z) {
    }

    @Override // iy1
    public final void j1(int i) {
    }

    @Override // iy1
    public final void q1(boolean z) {
    }

    @Override // iy1
    public final void r0(int i) {
    }

    @Override // u05
    public final void y(x05 x05Var) {
    }

    @Override // iy1
    public final void Z(float f2, int i) {
    }

    @Override // v05
    public final void x(x05 x05Var, long j) {
    }

    @Override // iy1
    public final void E0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // iy1
    public final void R0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // iy1
    public final void P(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override // iy1
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
