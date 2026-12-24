// default package

import android.content.SharedPreferences;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSourceFactory;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class m2d implements cx8, q1d, ql, f38 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public k2d N;
    public g2d O;
    public kc9 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public j2d T;
    public l2d U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public qv3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public ae4 d;
    public DashMediaSource$Factory d0;
    public ae4 e;
    public HlsMediaSource$Factory e0;
    public final kj3 f;
    public vd9 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public j3b j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public vq8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public m2d(boolean z, boolean z2) {
        int i = s0;
        s0 = i + 1;
        this.a = i;
        this.g0 = new Handler(Looper.getMainLooper());
        this.k0 = false;
        this.l0 = -1;
        this.o0 = -9223372036854775807L;
        this.p0 = -9223372036854775807L;
        this.r0 = new ArrayList();
        this.h0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        kj3 kj3Var = new kj3(a.b, new o7g((byte) 13));
        this.f = kj3Var;
        if (z2) {
            fj3 fj3Var = kj3Var.f;
            fj3Var.getClass();
            ej3 ej3Var = new ej3(fj3Var);
            ej3Var.I.add(1);
            kj3Var.m(new fj3(ej3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            j38.e().a(this, j38.Q4);
        }
    }

    public static boolean D0(String str) {
        String concat;
        if (str == null) {
            concat = null;
        } else {
            switch (str) {
                case "av1":
                case "av01":
                    concat = "video/av01";
                    break;
                case "avc":
                case "h264":
                    concat = "video/avc";
                    break;
                case "vp8":
                    concat = "video/x-vnd.on2.vp8";
                    break;
                case "vp9":
                    concat = "video/x-vnd.on2.vp9";
                    break;
                case "h265":
                case "hevc":
                    concat = "video/hevc";
                    break;
                default:
                    try {
                        concat = "video/".concat(str);
                        break;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = u0;
            if (hashMap == null) {
                hashMap = new HashMap();
                u0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!pq7.f1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && x07.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                u0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                    }
                }
                u0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static l2d O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((j2d) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                l2d l2dVar = (l2d) obj2;
                if (l2dVar.b()) {
                    return l2dVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        j2d j2dVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!pq7.v1(i).r4.h3.f && arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        LongSparseArray longSparseArray = new LongSparseArray();
        int i3 = 0;
        while (i3 < arrayList2.size()) {
            TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
            if ("application/x-mpegurl".equalsIgnoreCase(document2.mime_type) && (str = document2.file_name_fixed) != null && str.startsWith("mtproto")) {
                try {
                    longSparseArray.put(Long.parseLong(document2.file_name_fixed.substring(7)), document2);
                    arrayList2.remove(i3);
                    i3--;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    l2d d = l2d.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            l2d l2dVar = (l2d) arrayList3.get(i5);
            String str2 = l2dVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(l2dVar.m) && !"hevc".equals(l2dVar.m) && !"h265".equals(l2dVar.m) && !"vp9".equals(l2dVar.m)) || D0(l2dVar.m))) {
                arrayList4.add(l2dVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((l2d) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            l2d l2dVar2 = (l2d) obj;
            if (l2dVar2.b) {
                arrayList6.add(new j2d(l2dVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        j2dVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    j2dVar = (j2d) obj2;
                    if (!j2dVar.a && j2dVar.b == l2dVar2.i && j2dVar.c == l2dVar2.j) {
                        break;
                    }
                }
                if (j2dVar == null || yxa.N0) {
                    arrayList6.add(new j2d(l2dVar2));
                } else {
                    j2dVar.d.add(l2dVar2);
                }
            }
        }
        return arrayList6;
    }

    public static l2d a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((j2d) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                l2d l2dVar = (l2d) obj2;
                if (l2dVar.b && l2dVar.b()) {
                    return l2dVar;
                }
            }
        }
        int size3 = arrayList.size();
        l2d l2dVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((j2d) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                l2d l2dVar3 = (l2d) obj4;
                if (!l2dVar3.b && D0(l2dVar3.m) && (l2dVar2 == null || (i = l2dVar3.i * l2dVar3.j) > (i2 = l2dVar2.i * l2dVar2.j) || (i == i2 && l2dVar3.l < l2dVar2.l))) {
                    l2dVar2 = l2dVar3;
                }
            }
        }
        if (l2dVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((j2d) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    l2d l2dVar4 = (l2d) obj6;
                    if (l2dVar2 == null || l2dVar2.i * l2dVar2.j > l2dVar4.i * l2dVar4.j || l2dVar4.l < l2dVar2.l) {
                        l2dVar2 = l2dVar4;
                    }
                }
            }
        }
        return l2dVar2;
    }

    public static l2d b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((j2d) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                l2d l2dVar = (l2d) obj2;
                if (l2dVar.b()) {
                    return l2dVar;
                }
            }
        }
        int size3 = arrayList.size();
        l2d l2dVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((j2d) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                l2d l2dVar3 = (l2d) obj4;
                if (!l2dVar3.b && (l2dVar2 == null || l2dVar2.i * l2dVar2.j > l2dVar3.i * l2dVar3.j || l2dVar3.l < l2dVar2.l)) {
                    if (l2dVar3.i <= 900 && l2dVar3.j <= 900) {
                        l2dVar2 = l2dVar3;
                    }
                }
            }
        }
        if (l2dVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((j2d) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    l2d l2dVar4 = (l2d) obj6;
                    if (l2dVar2 == null || l2dVar2.i * l2dVar2.j > l2dVar4.i * l2dVar4.j || l2dVar4.l < l2dVar2.l) {
                        l2dVar2 = l2dVar4;
                    }
                }
            }
        }
        return l2dVar2;
    }

    public static void m0(fi7 fi7Var, boolean z) {
        if (fi7Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(fi7.E0(fi7Var.k) + "_" + fi7Var.i1() + "loop", z).apply();
    }

    public static void n0(j2d j2dVar, fi7 fi7Var) {
        if (fi7Var == null) {
            return;
        }
        long E0 = fi7.E0(fi7Var.k);
        int i1 = fi7Var.i1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (j2dVar == null) {
            edit.remove(E0 + "_" + i1 + "q2");
        } else {
            String str = E0 + "_" + i1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(j2dVar.b);
            sb.append("x");
            sb.append(j2dVar.c);
            sb.append(j2dVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    @Override // cx8
    public final void A(cnc cncVar) {
        vq8 vq8Var = this.q0;
        if (vq8Var != null) {
            cn.g3(vq8Var);
        }
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new j3b();
        }
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            ae4Var.r1(list);
            j3b j3bVar = this.j0;
            if (j3bVar != null) {
                this.d.s1(j3bVar);
            }
        }
    }

    public final void B0(float f) {
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            ae4Var.R(f);
        }
        ae4 ae4Var2 = this.e;
        if (ae4Var2 != null) {
            ae4Var2.R(f);
        }
    }

    public final void C0(qv3 qv3Var) {
        this.b = qv3Var;
        ae4 ae4Var = this.d;
        if (qv3Var != null) {
            ae4Var.s0 = new dj2(qv3Var, (byte) 6);
        } else {
            ae4Var.s0 = null;
        }
    }

    @Override // cx8
    public final void G(jd4 jd4Var) {
        cn.g3(new fxc(this, jd4Var, (byte) 14));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // cx8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(int i, boolean z) {
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            boolean s = ae4Var.s();
            int h = this.d.h();
            if (this.R != s || this.Q != h) {
                this.N.onStateChanged(s, h);
                this.R = s;
                this.Q = h;
            }
        }
        if (z && i == 3) {
            ae4 ae4Var2 = this.d;
            if (ae4Var2 != null) {
                ae4Var2.B1();
            }
            if (this.c0) {
                j38.e().k(j38.Q4, this);
            }
        }
        if (!this.K && i == 3) {
            this.K = true;
            if (this.L && this.M) {
                g0();
            }
        }
        if (i != 3) {
            this.g0.removeCallbacksAndMessages(null);
            g2d g2dVar = this.O;
            if (g2dVar != null) {
                g2dVar.M(false, null);
            }
        }
    }

    public final long J() {
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            return this.w ? ae4Var.b0() : ae4Var.getDuration();
        }
        return 0L;
    }

    public final gm2 Q(String str, String str2, String str3) {
        if (this.S == null) {
            if (this.W == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.W.getQueryParameter("mime");
            em2 em2Var = new em2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.W, concat);
            em2Var.e = str2;
            em2Var.f = str3;
            return new gm2(new fm2(em2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((j2d) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                l2d l2dVar = (l2d) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(l2dVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = l2dVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                em2 em2Var2 = new em2(str4, l2dVar.d, sb2);
                em2Var2.e = str2;
                em2Var2.f = str3;
                int i4 = l2dVar.i;
                int i5 = l2dVar.j;
                em2Var2.a = i4;
                em2Var2.b = i5;
                arrayList.add(new fm2(em2Var2));
                size = i3;
            }
        }
        return new gm2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        l2d l2dVar;
        TLRPC.Document document;
        ae4 ae4Var = this.d;
        if (ae4Var == null) {
            return null;
        }
        if (!this.m0 && (l2dVar = this.U) != null && (document = l2dVar.g) != null) {
            return document;
        }
        ae4Var.B1();
        ix4 ix4Var = ae4Var.S;
        long j = ix4Var == null ? 0L : ix4Var.p;
        if (j == 0 && this.m0) {
            j = this.n0;
        }
        if (j == 0 || (arrayList = this.S) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((j2d) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                l2d l2dVar2 = (l2d) obj2;
                if (l2dVar2.c == j) {
                    return l2dVar2.g;
                }
            }
        }
        return null;
    }

    public final long S() {
        long j = this.p0;
        if (j != -9223372036854775807L) {
            return j;
        }
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            return ae4Var.k();
        }
        return 0L;
    }

    public final int T() {
        if (this.l0 == -1) {
            try {
                if (this.k0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                if (this.d != null) {
                    TLRPC.Document R = this.m0 ? R() : null;
                    if (R != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            ArrayList arrayList = Z(i2).d;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((l2d) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    ae4 ae4Var = this.d;
                    ae4Var.B1();
                    ix4 ix4Var = ae4Var.S;
                    if (ix4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            j2d Z = Z(i4);
                            if (!Z.a && ix4Var.A == Z.b && ix4Var.B == Z.c && ix4Var.k == ((int) Math.floor(((l2d) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                tk4.g(e, true);
                return -1;
            }
        }
        return this.l0;
    }

    public final long U() {
        long j = this.o0;
        if (j != -9223372036854775807L) {
            return j;
        }
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            return ae4Var.getDuration();
        }
        return 0L;
    }

    public final asb V(asb asbVar) {
        if (asbVar == null) {
            asbVar = new asb();
        }
        try {
            ae4 ae4Var = this.d;
            ae4Var.B1();
            MediaFormat mediaFormat = ((r07) ae4Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    asbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    asbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return asbVar;
    }

    public final j2d W(Boolean bool) {
        j2d j2dVar = null;
        for (int i = 0; i < Y(); i++) {
            j2d Z = Z(i);
            if (Z.a == bool.booleanValue() && (j2dVar == null || j2dVar.b * j2dVar.c < Z.b * Z.c)) {
                j2dVar = Z;
            }
        }
        return j2dVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final j2d Z(int i) {
        ArrayList arrayList = this.S;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (j2d) this.S.get(i);
    }

    @Override // cx8
    public final void b(l3d l3dVar) {
        if (Objects.equals(l3dVar, l3d.d)) {
            return;
        }
        this.N.onVideoSizeChanged(l3dVar.a, l3dVar.b, 0, l3dVar.c);
    }

    public final boolean c0() {
        if (this.y && this.M) {
            return true;
        }
        ae4 ae4Var = this.d;
        return ae4Var != null && ae4Var.s();
    }

    public final Uri d0(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("#EXTM3U\n#EXT-X-VERSION:6\n#EXT-X-INDEPENDENT-SEGMENTS\n\n");
        this.V = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList3 = ((j2d) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                l2d l2dVar = (l2d) obj2;
                long j = l2dVar.c;
                Uri uri = l2dVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(l2dVar.e, l2dVar.f);
                if (l2dVar.f != null) {
                    this.V.add(l2dVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(l2dVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(l2dVar.i);
                    sb2.append("x");
                    sb2.append(l2dVar.j);
                    String str2 = l2dVar.m;
                    if (str2 != null) {
                        switch (str2) {
                            case "av1":
                            case "av01":
                                str = "video/av01";
                                break;
                            case "avc":
                            case "h264":
                                str = "video/avc";
                                break;
                            case "vp8":
                                str = "video/x-vnd.on2.vp8";
                                break;
                            case "vp9":
                                str = "video/x-vnd.on2.vp9";
                                break;
                            case "h265":
                            case "hevc":
                                str = "video/hevc";
                                break;
                            default:
                                str = "video/".concat(str2);
                                break;
                        }
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        j19.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (l2dVar.b() && l2dVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(l2dVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(l2dVar.a);
                    sb2.append("\"\n");
                    if (l2dVar.c()) {
                        sb2.append(l2dVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(l2dVar.e);
                        sb2.append("\n\n");
                    }
                    arrayList2.add(sb2.toString());
                    z = true;
                }
            }
        }
        if (!z) {
            return null;
        }
        Collections.reverse(arrayList2);
        sb.append(TextUtils.join("", arrayList2));
        return Uri.parse("data:application/x-mpegurl;base64," + Base64.encodeToString(sb.toString().getBytes(), 2));
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != j38.Q4 || ((m2d) objArr[0]) == this || !c0() || this.H) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final nj0 e0(long j, Uri uri, String str) {
        l67 l67Var;
        n67 n67Var;
        ly3 j2;
        ly3 ly3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        g67 g67Var = new g67();
        j67 j67Var = new j67();
        List list = Collections.EMPTY_LIST;
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        l67 l67Var2 = new l67();
        o67 o67Var = o67.d;
        alf.q(j67Var.b == null || j67Var.a != null);
        if (uri != null) {
            k67 k67Var = j67Var.a != null ? new k67(j67Var) : null;
            l67Var = l67Var2;
            n67Var = new n67(uri, null, k67Var, null, list, null, zq9Var, -9223372036854775807L);
        } else {
            l67Var = l67Var2;
            n67Var = null;
        }
        s67 s67Var = new s67("", new i67(g67Var), n67Var, new m67(l67Var), a77.M, o67Var);
        if (j != 0) {
            l32 l32Var = new l32((Object) this, j, (byte) 17);
            xc8 xc8Var = new xc8(new yg3(), (byte) 26);
            Object obj = new Object();
            sye syeVar = new sye();
            s67Var.b.getClass();
            s67Var.b.getClass();
            k67 k67Var2 = s67Var.b.c;
            if (k67Var2 == null) {
                ly3Var = ly3.u;
            } else {
                synchronized (obj) {
                    j2 = !k67Var2.equals(null) ? b73.j(k67Var2) : null;
                    j2.getClass();
                }
                ly3Var = j2;
            }
            return new wd9(s67Var, l32Var, xc8Var, ly3Var, syeVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new ed7(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final qb5 a;
                    public dh3 b;
                    public wuf c;
                    public final b73 i = new b73((byte) 3);
                    public final nu7 f = new nu7();
                    public final mf3 g = hh3.Q;
                    public final sye j = new sye();
                    public final ho2 h = new ho2((byte) 18);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new qb5(extendedDefaultDataSourceFactory);
                    }

                    @Override // ed7
                    public final ed7 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // ed7
                    public final ed7 b(wuf wufVar) {
                        this.c = wufVar;
                        return this;
                    }

                    @Override // ed7
                    public final ed7 c() {
                        this.e = (byte) 3;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [aj4] */
                    @Override // ed7
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final rt5 d(s67 s67Var2) {
                        s67Var2.b.getClass();
                        dh3 dh3Var = this.b;
                        if (dh3Var == null) {
                            dh3Var = new dh3();
                            dh3Var.c = new wuf((byte) 18);
                            dh3Var.b = (byte) 3;
                            this.b = dh3Var;
                        }
                        dh3 dh3Var2 = dh3Var;
                        wuf wufVar = this.c;
                        if (wufVar != null) {
                            dh3Var2.c = wufVar;
                        }
                        dh3Var2.a = this.d;
                        dh3Var2.b = this.e;
                        List list2 = s67Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        nu7 nu7Var = this.f;
                        if (!isEmpty) {
                            nu7Var = new aj4(nu7Var, list2, (byte) 1);
                        }
                        ly3 q = this.i.q(s67Var2);
                        this.g.getClass();
                        qb5 qb5Var = this.a;
                        sye syeVar2 = this.j;
                        return new rt5(s67Var2, qb5Var, dh3Var2, this.h, q, syeVar2, new hh3(qb5Var, syeVar2, nu7Var), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.e0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(s67Var);
        }
        if (!str.equals("dash")) {
            vd9 vd9Var = this.f0;
            if (vd9Var == null) {
                vd9Var = new vd9(extendedDefaultDataSourceFactory, new yg3());
                this.f0 = vd9Var;
            }
            return vd9Var.d(s67Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.d0;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new ed7(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final bm2 a;
                public final kc3 b;
                public final b73 c;
                public final ho2 d;
                public final sye e;
                public final short f;
                public final int g;

                {
                    bm2 bm2Var = new bm2(extendedDefaultDataSourceFactory);
                    this.a = bm2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new b73((byte) 3);
                    this.e = new sye();
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new ho2((byte) 18);
                    ((n61) bm2Var.c).b = true;
                }

                @Override // ed7
                public final ed7 a() {
                    ((n61) this.a.c).b = true;
                    return this;
                }

                @Override // ed7
                public final ed7 b(wuf wufVar) {
                    ((n61) this.a.c).c = wufVar;
                    return this;
                }

                @Override // ed7
                public final ed7 c() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // ed7
                public final nj0 d(s67 s67Var2) {
                    cf8 cf8Var;
                    s67Var2.b.getClass();
                    cf8 gb3Var = new gb3();
                    List list2 = s67Var2.b.e;
                    if (list2.isEmpty()) {
                        cf8Var = gb3Var;
                    } else {
                        cf8Var = new bm2(gb3Var, list2, false, (byte) 29);
                    }
                    return new nb3(s67Var2, this.b, cf8Var, this.a, this.d, this.c.q(s67Var2), this.e, this.f, this.g);
                }
            };
            this.d0 = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(s67Var);
    }

    public void f0() {
        this.M = false;
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            ae4Var.V(false);
        }
        ae4 ae4Var2 = this.e;
        if (ae4Var2 != null) {
            ae4Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.M(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (!this.y || (this.L && this.K)) {
            ae4 ae4Var = this.d;
            if (ae4Var != null) {
                ae4Var.V(true);
            }
            ae4 ae4Var2 = this.e;
            if (ae4Var2 != null) {
                ae4Var2.V(true);
                return;
            }
            return;
        }
        ae4 ae4Var3 = this.d;
        if (ae4Var3 != null) {
            ae4Var3.V(false);
        }
        ae4 ae4Var4 = this.e;
        if (ae4Var4 != null) {
            ae4Var4.V(false);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        this.S = null;
        this.T = null;
        this.U = null;
        this.n0 = 0L;
        this.W = uri;
        this.Y = str;
        this.X = null;
        this.Z = null;
        boolean z = false;
        this.a0 = false;
        this.k0 = false;
        this.m0 = false;
        this.K = false;
        this.y = false;
        this.J = uri;
        String scheme = uri != null ? uri.getScheme() : null;
        if (scheme != null && !scheme.startsWith("file")) {
            z = true;
        }
        this.w = z;
        z();
        this.d.o1(e0(j, uri, str), true);
        this.d.d();
    }

    public final void i0(Uri uri, String str) {
        h0(0L, uri, str);
    }

    public final void j0(ArrayList arrayList, j2d j2dVar) {
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = j2dVar;
        this.U = null;
        this.n0 = 0L;
        this.W = null;
        this.Y = "hls";
        this.X = null;
        this.Z = null;
        this.a0 = false;
        this.k0 = false;
        this.K = false;
        this.y = false;
        this.J = null;
        this.w = true;
        z();
        this.m0 = false;
        this.l0 = (j2dVar == null || (arrayList2 = this.S) == null) ? -1 : arrayList2.indexOf(j2dVar);
        v0(true, j2dVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        qv6 qv6Var = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.n0 = 0L;
        this.W = uri;
        this.X = uri2;
        this.Y = str;
        this.Z = str2;
        this.a0 = true;
        this.m0 = false;
        this.y = true;
        this.L = false;
        this.K = false;
        z();
        qv6 qv6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            qv6 qv6Var3 = new qv6(e0(0L, uri3, str3));
            if (i == 0) {
                qv6Var = qv6Var3;
            } else {
                qv6Var2 = qv6Var3;
            }
        }
        this.d.o1(qv6Var, true);
        this.d.d();
        this.e.o1(qv6Var2, true);
        this.e.d();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            ae4Var.h1();
            this.d = null;
        }
        ae4 ae4Var2 = this.e;
        if (ae4Var2 != null) {
            ae4Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            j38.e().n(this, j38.Q4);
        }
    }

    @Override // cx8
    public final void n(anc ancVar) {
        vq8 vq8Var = this.q0;
        if (vq8Var != null) {
            cn.g3(vq8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // ql
    public final void onRenderedFirstFrame(pl plVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        k2d k2dVar = this.N;
        if (k2dVar != null) {
            k2dVar.onRenderedFirstFrame(plVar);
        }
    }

    @Override // ql
    public final void onSeekStarted(pl plVar) {
        k2d k2dVar = this.N;
        if (k2dVar != null) {
            k2dVar.onSeekStarted(plVar);
        }
    }

    public final void p0(long j, boolean z) {
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            ae4Var.q1(z ? jha.d : jha.c);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            this.d.q1(z ? jha.d : jha.c);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            ae4 ae4Var = this.d;
            if (ae4Var != null) {
                ae4Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            ae4Var.R(z ? 0.0f : 1.0f);
        }
        ae4 ae4Var2 = this.e;
        if (ae4Var2 != null) {
            ae4Var2.R(z ? 0.0f : 1.0f);
        }
    }

    @Override // ql
    public final void t(pl plVar, w67 w67Var) {
        ix4 ix4Var;
        int i = w67Var.b;
        if ((i == 0 || i == 2) && (ix4Var = w67Var.c) != null) {
            long j = ix4Var.p;
            if (j == 0 || j == this.n0) {
                return;
            }
            this.n0 = j;
            vq8 vq8Var = this.q0;
            if (vq8Var != null) {
                cn.g3(vq8Var);
            }
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            ae4 ae4Var = this.d;
            if (ae4Var != null) {
                ae4Var.V(false);
            }
            ae4 ae4Var2 = this.e;
            if (ae4Var2 != null) {
                ae4Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        ae4 ae4Var3 = this.d;
        if (ae4Var3 != null) {
            ae4Var3.V(z);
        }
        ae4 ae4Var4 = this.e;
        if (ae4Var4 != null) {
            ae4Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            ae4 ae4Var = this.d;
            if (ae4Var != null) {
                ae4Var.b(new ow8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    @Override // ql
    public final void v(pl plVar, int i) {
        if (i == 1) {
            k2d k2dVar = this.N;
            if (k2dVar != null) {
                k2dVar.onSeekFinished(plVar);
            }
            ArrayList arrayList = this.r0;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((Runnable) obj).run();
            }
            arrayList.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, j2d j2dVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        xmc xmcVar;
        int i4;
        j2d j2dVar2;
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            boolean g = ae4Var.g();
            long k = this.d.k();
            if (!z) {
                this.p0 = k;
                this.o0 = this.d.getDuration();
            }
            this.T = j2dVar;
            kj3 kj3Var = this.f;
            int i5 = 0;
            if (j2dVar == null) {
                Uri d0 = d0(this.S);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        j2dVar2 = null;
                        break;
                    }
                    j2dVar2 = Z(i6);
                    if (j2dVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (j2dVar2 != null) {
                    ArrayList arrayList = j2dVar2.d;
                    if (arrayList.size() == 1 && ((l2d) arrayList.get(0)).b()) {
                        this.m0 = false;
                        this.k0 = true;
                        this.T = j2dVar2;
                        ae4 ae4Var2 = this.d;
                        l2d a = j2dVar2.a();
                        this.U = a;
                        ae4Var2.o1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = g;
                    }
                }
                if (d0 != null) {
                    this.k0 = false;
                    fj3 fj3Var = kj3Var.f;
                    fj3Var.getClass();
                    ej3 ej3Var = new ej3(fj3Var);
                    ej3Var.c();
                    kj3Var.m(new fj3(ej3Var));
                    if (!this.m0) {
                        this.m0 = true;
                        this.U = null;
                        this.n0 = 0L;
                        this.d.o1(e0(0L, d0, "hls"), false);
                    }
                    z2 = g;
                } else {
                    j2d W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.m0 = false;
                    this.T = W;
                    this.k0 = W.a;
                    ae4 ae4Var3 = this.d;
                    l2d a2 = W.a();
                    this.U = a2;
                    ae4Var3.o1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = g;
            } else {
                ArrayList arrayList2 = j2dVar.d;
                this.k0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.S) : null;
                if (d02 == null || arrayList2.size() == 1 || kj3Var.c == null) {
                    z2 = g;
                    this.m0 = false;
                    ae4 ae4Var4 = this.d;
                    l2d a3 = j2dVar.a();
                    this.U = a3;
                    ae4Var4.o1(e0(0L, a3.d, "other"), false);
                    i5 = 1;
                } else {
                    if (this.m0) {
                        i = 0;
                    } else {
                        this.m0 = true;
                        this.U = null;
                        this.n0 = 0L;
                        this.d.o1(e0(0L, d02, "hls"), false);
                        i = 1;
                    }
                    fj3 fj3Var2 = kj3Var.f;
                    fj3Var2.getClass();
                    ej3 ej3Var2 = new ej3(fj3Var2);
                    ej3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        l2d l2dVar = (l2d) arrayList2.get(i7);
                        try {
                            int indexOf = this.V.indexOf(l2dVar);
                            y35 y35Var = kj3Var.c;
                            int i9 = i5;
                            while (i9 < y35Var.a) {
                                smc smcVar = ((smc[]) y35Var.c)[i9];
                                z3 = g;
                                int i10 = 0;
                                while (i10 < smcVar.a) {
                                    try {
                                        rmc a4 = smcVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                ix4 ix4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(ix4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    xmcVar = new xmc(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (ix4Var.A == l2dVar.i && ix4Var.B == l2dVar.j) {
                                                    xmcVar = new xmc(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                tk4.g(e, true);
                                                xmcVar = null;
                                                if (xmcVar != null) {
                                                }
                                                i = i2;
                                                i7 = i8;
                                                g = z3;
                                                size = i3;
                                                i5 = 0;
                                            }
                                        }
                                        i10++;
                                        i = i2;
                                        size = i3;
                                    } catch (Exception e2) {
                                        e = e2;
                                        i2 = i;
                                        i3 = size;
                                        tk4.g(e, true);
                                        xmcVar = null;
                                        if (xmcVar != null) {
                                        }
                                        i = i2;
                                        i7 = i8;
                                        g = z3;
                                        size = i3;
                                        i5 = 0;
                                    }
                                }
                                i9++;
                                g = z3;
                            }
                            z3 = g;
                            i2 = i;
                            i3 = size;
                        } catch (Exception e3) {
                            e = e3;
                            z3 = g;
                        }
                        xmcVar = null;
                        if (xmcVar != null) {
                            ej3Var2.H.put(xmcVar.a, xmcVar);
                        }
                        i = i2;
                        i7 = i8;
                        g = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = g;
                    kj3Var.m(new fj3(ej3Var2));
                    i5 = i;
                }
            }
            if (i5 != 0) {
                this.d.d();
                if (!z) {
                    this.d.l1(k);
                    if (z2) {
                        this.d.V(true);
                    }
                }
                vq8 vq8Var = this.q0;
                if (vq8Var != null) {
                    cn.g3(vq8Var);
                }
                t0.add(Integer.valueOf(this.a));
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            ae4Var.i0(new e20(i5, 0, i4, 1, false, 0, true), false);
        }
        ae4 ae4Var2 = this.e;
        if (ae4Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            ae4Var2.i0(new e20(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            ae4 ae4Var = this.d;
            if (ae4Var == null) {
                return;
            }
            ae4Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            ae4 ae4Var = this.d;
            if (ae4Var == null) {
                return;
            }
            ae4Var.B1();
            ae4Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    public final void z() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(jx8.c.a, 144179200);
        xh0 xh0Var = new xh0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        yh3.a(i2, 0, "bufferForPlaybackMs", "0");
        yh3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        yh3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        yh3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        yh3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        yh3.a(0, 0, "backBufferDurationMs", "0");
        yh3 yh3Var = new yh3(xh0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 4;
        if (this.d == null) {
            ki3 h2dVar = this.O != null ? new h2d(this, a.b) : new ki3(a.b);
            h2dVar.c = true;
            kd4 kd4Var = new kd4(a.b);
            alf.q(!kd4Var.A);
            kd4Var.c = new bi3(h2dVar, b);
            kd4Var.d(this.f);
            kd4Var.c(yh3Var);
            kd4Var.b();
            ae4 a = kd4Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            j3b j3bVar = this.j0;
            if (j3bVar != null) {
                this.d.s1(j3bVar);
            }
            this.d.i0(new e20(3, 0, 1, 1, false, 0, true), false);
            nf3 nf3Var = this.d.s;
            nf3Var.getClass();
            nf3Var.f.a(this);
            this.d.m.a(this);
            this.d.t0.add(this);
            TextureView textureView = this.n;
            if (textureView != null) {
                this.d.v1(textureView);
            } else {
                Surface surface = this.s;
                if (surface != null) {
                    this.d.u1(surface);
                } else {
                    SurfaceView surfaceView = this.r;
                    if (surfaceView != null) {
                        ae4 ae4Var = this.d;
                        ae4Var.B1();
                        ae4Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.b0 ? 2 : 0);
        }
        if (this.y && this.e == null) {
            kd4 kd4Var2 = new kd4(a.b);
            kd4Var2.d(this.f);
            kd4Var2.c(yh3Var);
            kd4Var2.b();
            ae4 a2 = kd4Var2.a();
            this.e = a2;
            a2.i0(new e20(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new t50(this, b));
            this.e.V(this.x);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            ae4 ae4Var = this.d;
            if (ae4Var == null) {
                return;
            }
            ae4Var.v1(textureView);
        }
    }

    @Override // cx8
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override // cx8
    public final void C(a77 a77Var) {
    }

    @Override // cx8
    public final void D(a77 a77Var) {
    }

    @Override // cx8
    public final void F(jd4 jd4Var) {
    }

    @Override // cx8
    public final void H(zq9 zq9Var) {
    }

    @Override // cx8
    public final void K(ow8 ow8Var) {
    }

    @Override // cx8
    public final void L(ax8 ax8Var) {
    }

    @Override // cx8
    public final void M(qt7 qt7Var) {
    }

    @Override // cx8
    public final void P(boolean z) {
    }

    @Override // ql
    public final void a(w67 w67Var) {
    }

    @Override // cx8
    public final void c(int i) {
    }

    @Override // cx8
    public final void d(bx8 bx8Var) {
    }

    @Override // cx8
    public final void e(boolean z) {
    }

    @Override // cx8
    public final void f(int i) {
    }

    @Override // cx8
    public final void g(int i) {
    }

    @Override // cx8
    public final void h(int i) {
    }

    @Override // ql
    public final void i(ye3 ye3Var) {
    }

    @Override // cx8
    public final void j(boolean z) {
    }

    @Override // cx8
    public final void l(e20 e20Var) {
    }

    @Override // ql
    public final void m(l3d l3dVar) {
    }

    @Override // ql
    public final void o(jd4 jd4Var) {
    }

    @Override // cx8
    public final void p(boolean z) {
    }

    @Override // cx8
    public final void r(float f) {
    }

    @Override // cx8
    public final void u(int i) {
    }

    @Override // cx8
    public final void w(boolean z) {
    }

    @Override // cx8
    public final void y(p93 p93Var) {
    }

    @Override // cx8
    public final void E(wcc wccVar, int i) {
    }

    @Override // cx8
    public final void N(int i, int i2) {
    }

    @Override // cx8
    public final void q(int i, boolean z) {
    }

    @Override // cx8
    public final void s(int i, s67 s67Var) {
    }

    @Override // ql
    public final void x(ae4 ae4Var, bm2 bm2Var) {
    }

    @Override // cx8
    public final void B(int i, dx8 dx8Var, dx8 dx8Var2) {
    }

    @Override // ql
    public final void k(pl plVar, int i, long j) {
    }

    public m2d() {
        this(true, false);
    }
}
