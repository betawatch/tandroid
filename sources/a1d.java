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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class a1d implements cw8, e0d, ql, r28 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public y0d N;
    public u0d O;
    public lb9 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public x0d T;
    public z0d U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public ov3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public yd4 d;
    public DashMediaSource$Factory d0;
    public yd4 e;
    public HlsMediaSource$Factory e0;
    public final ij3 f;
    public vc9 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public j2b j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public vp8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public a1d(boolean z, boolean z2) {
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
        ij3 ij3Var = new ij3(a.b, new f6g((byte) 13));
        this.f = ij3Var;
        if (z2) {
            dj3 dj3Var = ij3Var.f;
            dj3Var.getClass();
            cj3 cj3Var = new cj3(dj3Var);
            cj3Var.I.add(1);
            ij3Var.m(new dj3(cj3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            v28.e().a(this, v28.Q4);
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
                        rk4.g(e, true);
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
            if (!cq7.g1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && i07.i(codecInfoAt, concat)) {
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

    public static z0d O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((x0d) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                z0d z0dVar = (z0d) obj2;
                if (z0dVar.b()) {
                    return z0dVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        x0d x0dVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!cq7.w1(i).r4.h3.f && arrayList != null) {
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
                    rk4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    z0d d = z0d.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            z0d z0dVar = (z0d) arrayList3.get(i5);
            String str2 = z0dVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(z0dVar.m) && !"hevc".equals(z0dVar.m) && !"h265".equals(z0dVar.m) && !"vp9".equals(z0dVar.m)) || D0(z0dVar.m))) {
                arrayList4.add(z0dVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((z0d) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            z0d z0dVar2 = (z0d) obj;
            if (z0dVar2.b) {
                arrayList6.add(new x0d(z0dVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        x0dVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    x0dVar = (x0d) obj2;
                    if (!x0dVar.a && x0dVar.b == z0dVar2.i && x0dVar.c == z0dVar2.j) {
                        break;
                    }
                }
                if (x0dVar == null || xwa.N0) {
                    arrayList6.add(new x0d(z0dVar2));
                } else {
                    x0dVar.d.add(z0dVar2);
                }
            }
        }
        return arrayList6;
    }

    public static z0d a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((x0d) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                z0d z0dVar = (z0d) obj2;
                if (z0dVar.b && z0dVar.b()) {
                    return z0dVar;
                }
            }
        }
        int size3 = arrayList.size();
        z0d z0dVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((x0d) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                z0d z0dVar3 = (z0d) obj4;
                if (!z0dVar3.b && D0(z0dVar3.m) && (z0dVar2 == null || (i = z0dVar3.i * z0dVar3.j) > (i2 = z0dVar2.i * z0dVar2.j) || (i == i2 && z0dVar3.l < z0dVar2.l))) {
                    z0dVar2 = z0dVar3;
                }
            }
        }
        if (z0dVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((x0d) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    z0d z0dVar4 = (z0d) obj6;
                    if (z0dVar2 == null || z0dVar2.i * z0dVar2.j > z0dVar4.i * z0dVar4.j || z0dVar4.l < z0dVar2.l) {
                        z0dVar2 = z0dVar4;
                    }
                }
            }
        }
        return z0dVar2;
    }

    public static z0d b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((x0d) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                z0d z0dVar = (z0d) obj2;
                if (z0dVar.b()) {
                    return z0dVar;
                }
            }
        }
        int size3 = arrayList.size();
        z0d z0dVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((x0d) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                z0d z0dVar3 = (z0d) obj4;
                if (!z0dVar3.b && (z0dVar2 == null || z0dVar2.i * z0dVar2.j > z0dVar3.i * z0dVar3.j || z0dVar3.l < z0dVar2.l)) {
                    if (z0dVar3.i <= 900 && z0dVar3.j <= 900) {
                        z0dVar2 = z0dVar3;
                    }
                }
            }
        }
        if (z0dVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((x0d) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    z0d z0dVar4 = (z0d) obj6;
                    if (z0dVar2 == null || z0dVar2.i * z0dVar2.j > z0dVar4.i * z0dVar4.j || z0dVar4.l < z0dVar2.l) {
                        z0dVar2 = z0dVar4;
                    }
                }
            }
        }
        return z0dVar2;
    }

    public static void m0(qh7 qh7Var, boolean z) {
        if (qh7Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(qh7.E0(qh7Var.k) + "_" + qh7Var.i1() + "loop", z).apply();
    }

    public static void n0(x0d x0dVar, qh7 qh7Var) {
        if (qh7Var == null) {
            return;
        }
        long E0 = qh7.E0(qh7Var.k);
        int i1 = qh7Var.i1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (x0dVar == null) {
            edit.remove(E0 + "_" + i1 + "q2");
        } else {
            String str = E0 + "_" + i1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(x0dVar.b);
            sb.append("x");
            sb.append(x0dVar.c);
            sb.append(x0dVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    @Override // cw8
    public final void A(tlc tlcVar) {
        vp8 vp8Var = this.q0;
        if (vp8Var != null) {
            cn.g3(vp8Var);
        }
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new j2b();
        }
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            yd4Var.r1(list);
            j2b j2bVar = this.j0;
            if (j2bVar != null) {
                this.d.s1(j2bVar);
            }
        }
    }

    public final void B0(float f) {
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            yd4Var.R(f);
        }
        yd4 yd4Var2 = this.e;
        if (yd4Var2 != null) {
            yd4Var2.R(f);
        }
    }

    public final void C0(ov3 ov3Var) {
        this.b = ov3Var;
        yd4 yd4Var = this.d;
        if (ov3Var != null) {
            yd4Var.s0 = new bj2(ov3Var, (byte) 6);
        } else {
            yd4Var.s0 = null;
        }
    }

    @Override // cw8
    public final void G(hd4 hd4Var) {
        cn.g3(new yvc(this, hd4Var, (byte) 11));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // cw8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(int i, boolean z) {
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            boolean s = yd4Var.s();
            int h = this.d.h();
            if (this.R != s || this.Q != h) {
                this.N.onStateChanged(s, h);
                this.R = s;
                this.Q = h;
            }
        }
        if (z && i == 3) {
            yd4 yd4Var2 = this.d;
            if (yd4Var2 != null) {
                yd4Var2.B1();
            }
            if (this.c0) {
                v28.e().k(v28.Q4, this);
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
            u0d u0dVar = this.O;
            if (u0dVar != null) {
                u0dVar.M(false, null);
            }
        }
    }

    public final long J() {
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            return this.w ? yd4Var.b0() : yd4Var.getDuration();
        }
        return 0L;
    }

    public final em2 Q(String str, String str2, String str3) {
        if (this.S == null) {
            if (this.W == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.W.getQueryParameter("mime");
            cm2 cm2Var = new cm2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.W, concat);
            cm2Var.e = str2;
            cm2Var.f = str3;
            return new em2(new dm2(cm2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((x0d) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                z0d z0dVar = (z0d) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(z0dVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = z0dVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                cm2 cm2Var2 = new cm2(str4, z0dVar.d, sb2);
                cm2Var2.e = str2;
                cm2Var2.f = str3;
                int i4 = z0dVar.i;
                int i5 = z0dVar.j;
                cm2Var2.a = i4;
                cm2Var2.b = i5;
                arrayList.add(new dm2(cm2Var2));
                size = i3;
            }
        }
        return new em2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        z0d z0dVar;
        TLRPC.Document document;
        yd4 yd4Var = this.d;
        if (yd4Var == null) {
            return null;
        }
        if (!this.m0 && (z0dVar = this.U) != null && (document = z0dVar.g) != null) {
            return document;
        }
        yd4Var.B1();
        gx4 gx4Var = yd4Var.S;
        long j = gx4Var == null ? 0L : gx4Var.p;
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
            ArrayList arrayList2 = ((x0d) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                z0d z0dVar2 = (z0d) obj2;
                if (z0dVar2.c == j) {
                    return z0dVar2.g;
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
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            return yd4Var.k();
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
                                if (((z0d) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    yd4 yd4Var = this.d;
                    yd4Var.B1();
                    gx4 gx4Var = yd4Var.S;
                    if (gx4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            x0d Z = Z(i4);
                            if (!Z.a && gx4Var.A == Z.b && gx4Var.B == Z.c && gx4Var.k == ((int) Math.floor(((z0d) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                rk4.g(e, true);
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
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            return yd4Var.getDuration();
        }
        return 0L;
    }

    public final brb V(brb brbVar) {
        if (brbVar == null) {
            brbVar = new brb();
        }
        try {
            yd4 yd4Var = this.d;
            yd4Var.B1();
            MediaFormat mediaFormat = ((c07) yd4Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    brbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    brbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return brbVar;
    }

    public final x0d W(Boolean bool) {
        x0d x0dVar = null;
        for (int i = 0; i < Y(); i++) {
            x0d Z = Z(i);
            if (Z.a == bool.booleanValue() && (x0dVar == null || x0dVar.b * x0dVar.c < Z.b * Z.c)) {
                x0dVar = Z;
            }
        }
        return x0dVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final x0d Z(int i) {
        ArrayList arrayList = this.S;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (x0d) this.S.get(i);
    }

    @Override // cw8
    public final void b(a2d a2dVar) {
        if (Objects.equals(a2dVar, a2d.d)) {
            return;
        }
        this.N.onVideoSizeChanged(a2dVar.a, a2dVar.b, 0, a2dVar.c);
    }

    public final boolean c0() {
        if (this.y && this.M) {
            return true;
        }
        yd4 yd4Var = this.d;
        return yd4Var != null && yd4Var.s();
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
            ArrayList arrayList3 = ((x0d) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                z0d z0dVar = (z0d) obj2;
                long j = z0dVar.c;
                Uri uri = z0dVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(z0dVar.e, z0dVar.f);
                if (z0dVar.f != null) {
                    this.V.add(z0dVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(z0dVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(z0dVar.i);
                    sb2.append("x");
                    sb2.append(z0dVar.j);
                    String str2 = z0dVar.m;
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
                        k09.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (z0dVar.b() && z0dVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(z0dVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(z0dVar.a);
                    sb2.append("\"\n");
                    if (z0dVar.c()) {
                        sb2.append(z0dVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(z0dVar.e);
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v28.Q4 || ((a1d) objArr[0]) == this || !c0() || this.H) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final nj0 e0(long j, Uri uri, String str) {
        w57 w57Var;
        y57 y57Var;
        jy3 j2;
        jy3 jy3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        r57 r57Var = new r57();
        u57 u57Var = new u57();
        List list = Collections.EMPTY_LIST;
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        w57 w57Var2 = new w57();
        z57 z57Var = z57.d;
        tjf.q(u57Var.b == null || u57Var.a != null);
        if (uri != null) {
            v57 v57Var = u57Var.a != null ? new v57(u57Var) : null;
            w57Var = w57Var2;
            y57Var = new y57(uri, null, v57Var, null, list, null, zp9Var, -9223372036854775807L);
        } else {
            w57Var = w57Var2;
            y57Var = null;
        }
        d67 d67Var = new d67("", new t57(r57Var), y57Var, new x57(w57Var), l67.M, z57Var);
        if (j != 0) {
            j32 j32Var = new j32((Object) this, j, (byte) 16);
            dc8 dc8Var = new dc8(new wg3(), (byte) 25);
            Object obj = new Object();
            jxe jxeVar = new jxe();
            d67Var.b.getClass();
            d67Var.b.getClass();
            v57 v57Var2 = d67Var.b.c;
            if (v57Var2 == null) {
                jy3Var = jy3.u;
            } else {
                synchronized (obj) {
                    j2 = !v57Var2.equals(null) ? z63.j(v57Var2) : null;
                    j2.getClass();
                }
                jy3Var = j2;
            }
            return new wc9(d67Var, j32Var, dc8Var, jy3Var, jxeVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new pc7(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final ob5 a;
                    public bh3 b;
                    public ntf c;
                    public final z63 i = new z63((byte) 3);
                    public final zt7 f = new zt7();
                    public final kf3 g = fh3.Q;
                    public final jxe j = new jxe();
                    public final fo2 h = new fo2((byte) 18);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new ob5(extendedDefaultDataSourceFactory);
                    }

                    @Override // pc7
                    public final pc7 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // pc7
                    public final pc7 b(ntf ntfVar) {
                        this.c = ntfVar;
                        return this;
                    }

                    @Override // pc7
                    public final pc7 c() {
                        this.e = (byte) 3;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [yi4] */
                    @Override // pc7
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final nt5 d(d67 d67Var2) {
                        d67Var2.b.getClass();
                        bh3 bh3Var = this.b;
                        if (bh3Var == null) {
                            bh3Var = new bh3();
                            bh3Var.c = new ntf((byte) 18);
                            bh3Var.b = (byte) 3;
                            this.b = bh3Var;
                        }
                        bh3 bh3Var2 = bh3Var;
                        ntf ntfVar = this.c;
                        if (ntfVar != null) {
                            bh3Var2.c = ntfVar;
                        }
                        bh3Var2.a = this.d;
                        bh3Var2.b = this.e;
                        List list2 = d67Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        zt7 zt7Var = this.f;
                        if (!isEmpty) {
                            zt7Var = new yi4(zt7Var, list2, (byte) 1);
                        }
                        jy3 q = this.i.q(d67Var2);
                        this.g.getClass();
                        ob5 ob5Var = this.a;
                        jxe jxeVar2 = this.j;
                        return new nt5(d67Var2, ob5Var, bh3Var2, this.h, q, jxeVar2, new fh3(ob5Var, jxeVar2, zt7Var), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.e0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(d67Var);
        }
        if (!str.equals("dash")) {
            vc9 vc9Var = this.f0;
            if (vc9Var == null) {
                vc9Var = new vc9(extendedDefaultDataSourceFactory, new wg3());
                this.f0 = vc9Var;
            }
            return vc9Var.d(d67Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.d0;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new pc7(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final zl2 a;
                public final ic3 b;
                public final z63 c;
                public final fo2 d;
                public final jxe e;
                public final short f;
                public final int g;

                {
                    zl2 zl2Var = new zl2(extendedDefaultDataSourceFactory);
                    this.a = zl2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new z63((byte) 3);
                    this.e = new jxe();
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new fo2((byte) 18);
                    ((l61) zl2Var.c).b = true;
                }

                @Override // pc7
                public final pc7 a() {
                    ((l61) this.a.c).b = true;
                    return this;
                }

                @Override // pc7
                public final pc7 b(ntf ntfVar) {
                    ((l61) this.a.c).c = ntfVar;
                    return this;
                }

                @Override // pc7
                public final pc7 c() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // pc7
                public final nj0 d(d67 d67Var2) {
                    ce8 ce8Var;
                    d67Var2.b.getClass();
                    ce8 eb3Var = new eb3();
                    List list2 = d67Var2.b.e;
                    if (list2.isEmpty()) {
                        ce8Var = eb3Var;
                    } else {
                        ce8Var = new zl2(eb3Var, list2, false, (byte) 29);
                    }
                    return new lb3(d67Var2, this.b, ce8Var, this.a, this.d, this.c.q(d67Var2), this.e, this.f, this.g);
                }
            };
            this.d0 = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(d67Var);
    }

    public void f0() {
        this.M = false;
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            yd4Var.V(false);
        }
        yd4 yd4Var2 = this.e;
        if (yd4Var2 != null) {
            yd4Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.M(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (!this.y || (this.L && this.K)) {
            yd4 yd4Var = this.d;
            if (yd4Var != null) {
                yd4Var.V(true);
            }
            yd4 yd4Var2 = this.e;
            if (yd4Var2 != null) {
                yd4Var2.V(true);
                return;
            }
            return;
        }
        yd4 yd4Var3 = this.d;
        if (yd4Var3 != null) {
            yd4Var3.V(false);
        }
        yd4 yd4Var4 = this.e;
        if (yd4Var4 != null) {
            yd4Var4.V(false);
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

    public final void j0(ArrayList arrayList, x0d x0dVar) {
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = x0dVar;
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
        this.l0 = (x0dVar == null || (arrayList2 = this.S) == null) ? -1 : arrayList2.indexOf(x0dVar);
        v0(true, x0dVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        nv6 nv6Var = null;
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
        nv6 nv6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            nv6 nv6Var3 = new nv6(e0(0L, uri3, str3));
            if (i == 0) {
                nv6Var = nv6Var3;
            } else {
                nv6Var2 = nv6Var3;
            }
        }
        this.d.o1(nv6Var, true);
        this.d.d();
        this.e.o1(nv6Var2, true);
        this.e.d();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            yd4Var.h1();
            this.d = null;
        }
        yd4 yd4Var2 = this.e;
        if (yd4Var2 != null) {
            yd4Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            v28.e().n(this, v28.Q4);
        }
    }

    @Override // cw8
    public final void n(qlc qlcVar) {
        vp8 vp8Var = this.q0;
        if (vp8Var != null) {
            cn.g3(vp8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // ql
    public final void onRenderedFirstFrame(pl plVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        y0d y0dVar = this.N;
        if (y0dVar != null) {
            y0dVar.onRenderedFirstFrame(plVar);
        }
    }

    @Override // ql
    public final void onSeekStarted(pl plVar) {
        y0d y0dVar = this.N;
        if (y0dVar != null) {
            y0dVar.onSeekStarted(plVar);
        }
    }

    public final void p0(long j, boolean z) {
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            yd4Var.q1(z ? jga.d : jga.c);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            this.d.q1(z ? jga.d : jga.c);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            yd4 yd4Var = this.d;
            if (yd4Var != null) {
                yd4Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            yd4Var.R(z ? 0.0f : 1.0f);
        }
        yd4 yd4Var2 = this.e;
        if (yd4Var2 != null) {
            yd4Var2.R(z ? 0.0f : 1.0f);
        }
    }

    @Override // ql
    public final void t(pl plVar, h67 h67Var) {
        gx4 gx4Var;
        int i = h67Var.b;
        if ((i == 0 || i == 2) && (gx4Var = h67Var.c) != null) {
            long j = gx4Var.p;
            if (j == 0 || j == this.n0) {
                return;
            }
            this.n0 = j;
            vp8 vp8Var = this.q0;
            if (vp8Var != null) {
                cn.g3(vp8Var);
            }
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            yd4 yd4Var = this.d;
            if (yd4Var != null) {
                yd4Var.V(false);
            }
            yd4 yd4Var2 = this.e;
            if (yd4Var2 != null) {
                yd4Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        yd4 yd4Var3 = this.d;
        if (yd4Var3 != null) {
            yd4Var3.V(z);
        }
        yd4 yd4Var4 = this.e;
        if (yd4Var4 != null) {
            yd4Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            yd4 yd4Var = this.d;
            if (yd4Var != null) {
                yd4Var.b(new ov8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    @Override // ql
    public final void v(pl plVar, int i) {
        if (i == 1) {
            y0d y0dVar = this.N;
            if (y0dVar != null) {
                y0dVar.onSeekFinished(plVar);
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
    public final void v0(boolean z, x0d x0dVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        nlc nlcVar;
        int i4;
        x0d x0dVar2;
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            boolean g = yd4Var.g();
            long k = this.d.k();
            if (!z) {
                this.p0 = k;
                this.o0 = this.d.getDuration();
            }
            this.T = x0dVar;
            ij3 ij3Var = this.f;
            int i5 = 0;
            if (x0dVar == null) {
                Uri d0 = d0(this.S);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        x0dVar2 = null;
                        break;
                    }
                    x0dVar2 = Z(i6);
                    if (x0dVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (x0dVar2 != null) {
                    ArrayList arrayList = x0dVar2.d;
                    if (arrayList.size() == 1 && ((z0d) arrayList.get(0)).b()) {
                        this.m0 = false;
                        this.k0 = true;
                        this.T = x0dVar2;
                        yd4 yd4Var2 = this.d;
                        z0d a = x0dVar2.a();
                        this.U = a;
                        yd4Var2.o1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = g;
                    }
                }
                if (d0 != null) {
                    this.k0 = false;
                    dj3 dj3Var = ij3Var.f;
                    dj3Var.getClass();
                    cj3 cj3Var = new cj3(dj3Var);
                    cj3Var.c();
                    ij3Var.m(new dj3(cj3Var));
                    if (!this.m0) {
                        this.m0 = true;
                        this.U = null;
                        this.n0 = 0L;
                        this.d.o1(e0(0L, d0, "hls"), false);
                    }
                    z2 = g;
                } else {
                    x0d W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.m0 = false;
                    this.T = W;
                    this.k0 = W.a;
                    yd4 yd4Var3 = this.d;
                    z0d a2 = W.a();
                    this.U = a2;
                    yd4Var3.o1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = g;
            } else {
                ArrayList arrayList2 = x0dVar.d;
                this.k0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.S) : null;
                if (d02 == null || arrayList2.size() == 1 || ij3Var.c == null) {
                    z2 = g;
                    this.m0 = false;
                    yd4 yd4Var4 = this.d;
                    z0d a3 = x0dVar.a();
                    this.U = a3;
                    yd4Var4.o1(e0(0L, a3.d, "other"), false);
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
                    dj3 dj3Var2 = ij3Var.f;
                    dj3Var2.getClass();
                    cj3 cj3Var2 = new cj3(dj3Var2);
                    cj3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        z0d z0dVar = (z0d) arrayList2.get(i7);
                        try {
                            int indexOf = this.V.indexOf(z0dVar);
                            w35 w35Var = ij3Var.c;
                            int i9 = i5;
                            while (i9 < w35Var.a) {
                                ilc ilcVar = ((ilc[]) w35Var.c)[i9];
                                z3 = g;
                                int i10 = 0;
                                while (i10 < ilcVar.a) {
                                    try {
                                        hlc a4 = ilcVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                gx4 gx4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(gx4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    nlcVar = new nlc(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (gx4Var.A == z0dVar.i && gx4Var.B == z0dVar.j) {
                                                    nlcVar = new nlc(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                rk4.g(e, true);
                                                nlcVar = null;
                                                if (nlcVar != null) {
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
                                        rk4.g(e, true);
                                        nlcVar = null;
                                        if (nlcVar != null) {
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
                        nlcVar = null;
                        if (nlcVar != null) {
                            cj3Var2.H.put(nlcVar.a, nlcVar);
                        }
                        i = i2;
                        i7 = i8;
                        g = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = g;
                    ij3Var.m(new dj3(cj3Var2));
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
                vp8 vp8Var = this.q0;
                if (vp8Var != null) {
                    cn.g3(vp8Var);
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
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            yd4Var.i0(new e20(i5, 0, i4, 1, false, 0, true), false);
        }
        yd4 yd4Var2 = this.e;
        if (yd4Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            yd4Var2.i0(new e20(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            yd4 yd4Var = this.d;
            if (yd4Var == null) {
                return;
            }
            yd4Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            yd4 yd4Var = this.d;
            if (yd4Var == null) {
                return;
            }
            yd4Var.B1();
            yd4Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    public final void z() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(jw8.c.a, 144179200);
        xh0 xh0Var = new xh0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        wh3.a(i2, 0, "bufferForPlaybackMs", "0");
        wh3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        wh3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        wh3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        wh3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        wh3.a(0, 0, "backBufferDurationMs", "0");
        wh3 wh3Var = new wh3(xh0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 4;
        if (this.d == null) {
            ii3 v0dVar = this.O != null ? new v0d(this, a.b) : new ii3(a.b);
            v0dVar.c = true;
            id4 id4Var = new id4(a.b);
            tjf.q(!id4Var.A);
            id4Var.c = new zh3(v0dVar, b);
            id4Var.d(this.f);
            id4Var.c(wh3Var);
            id4Var.b();
            yd4 a = id4Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            j2b j2bVar = this.j0;
            if (j2bVar != null) {
                this.d.s1(j2bVar);
            }
            this.d.i0(new e20(3, 0, 1, 1, false, 0, true), false);
            lf3 lf3Var = this.d.s;
            lf3Var.getClass();
            lf3Var.f.a(this);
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
                        yd4 yd4Var = this.d;
                        yd4Var.B1();
                        yd4Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.b0 ? 2 : 0);
        }
        if (this.y && this.e == null) {
            id4 id4Var2 = new id4(a.b);
            id4Var2.d(this.f);
            id4Var2.c(wh3Var);
            id4Var2.b();
            yd4 a2 = id4Var2.a();
            this.e = a2;
            a2.i0(new e20(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new t50(this, b));
            this.e.V(this.x);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            yd4 yd4Var = this.d;
            if (yd4Var == null) {
                return;
            }
            yd4Var.v1(textureView);
        }
    }

    @Override // cw8
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override // cw8
    public final void C(l67 l67Var) {
    }

    @Override // cw8
    public final void D(l67 l67Var) {
    }

    @Override // cw8
    public final void F(hd4 hd4Var) {
    }

    @Override // cw8
    public final void H(zp9 zp9Var) {
    }

    @Override // cw8
    public final void K(ov8 ov8Var) {
    }

    @Override // cw8
    public final void L(aw8 aw8Var) {
    }

    @Override // cw8
    public final void M(ct7 ct7Var) {
    }

    @Override // cw8
    public final void P(boolean z) {
    }

    @Override // ql
    public final void a(h67 h67Var) {
    }

    @Override // cw8
    public final void c(int i) {
    }

    @Override // cw8
    public final void d(bw8 bw8Var) {
    }

    @Override // cw8
    public final void e(boolean z) {
    }

    @Override // cw8
    public final void f(int i) {
    }

    @Override // cw8
    public final void g(int i) {
    }

    @Override // cw8
    public final void h(int i) {
    }

    @Override // ql
    public final void i(we3 we3Var) {
    }

    @Override // cw8
    public final void j(boolean z) {
    }

    @Override // cw8
    public final void l(e20 e20Var) {
    }

    @Override // ql
    public final void m(a2d a2dVar) {
    }

    @Override // ql
    public final void o(hd4 hd4Var) {
    }

    @Override // cw8
    public final void p(boolean z) {
    }

    @Override // cw8
    public final void r(float f) {
    }

    @Override // cw8
    public final void u(int i) {
    }

    @Override // cw8
    public final void w(boolean z) {
    }

    @Override // cw8
    public final void y(n93 n93Var) {
    }

    @Override // cw8
    public final void E(lbc lbcVar, int i) {
    }

    @Override // cw8
    public final void N(int i, int i2) {
    }

    @Override // cw8
    public final void q(int i, boolean z) {
    }

    @Override // cw8
    public final void s(int i, d67 d67Var) {
    }

    @Override // ql
    public final void x(yd4 yd4Var, zl2 zl2Var) {
    }

    @Override // cw8
    public final void B(int i, dw8 dw8Var, dw8 dw8Var2) {
    }

    @Override // ql
    public final void k(pl plVar, int i, long j) {
    }

    public a1d() {
        this(true, false);
    }
}
