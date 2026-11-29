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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class mic implements mi8, eic, vk, kp7 {
    public static int k0;
    public static final HashSet l0 = new HashSet();
    public static HashMap m0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public kic K;
    public gic L;
    public int M;
    public boolean N;
    public ArrayList O;
    public jic P;
    public ArrayList Q;
    public Uri R;
    public Uri S;
    public String T;
    public String U;
    public boolean V;
    public boolean W;
    public final boolean X;
    public DashMediaSource$Factory Y;
    public HlsMediaSource$Factory Z;
    public final int a;
    public sy8 a0;
    public bq3 b;
    public final Handler b0;
    public boolean c;
    public final boolean c0;
    public v74 d;
    public boolean d0;
    public v74 e;
    public int e0;
    public final ue3 f;
    public boolean f0;
    public long g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public hc8 i0;
    public final ArrayList j0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public mic(boolean z, boolean z2) {
        int i = k0;
        k0 = i + 1;
        this.a = i;
        this.b0 = new Handler(Looper.getMainLooper());
        this.d0 = false;
        this.e0 = -1;
        this.g0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.j0 = new ArrayList();
        this.c0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        ue3 ue3Var = new ue3(a.b, new odf((byte) 13));
        this.f = ue3Var;
        if (z2) {
            pe3 pe3Var = ue3Var.f;
            pe3Var.getClass();
            oe3 oe3Var = new oe3(pe3Var);
            oe3Var.I.add(1);
            ue3Var.m(new pe3(oe3Var));
        }
        this.M = 1;
        this.X = z;
        if (z) {
            op7.e().a(this, op7.K4);
        }
    }

    public static boolean C0(String str) {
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
                        fd4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = m0;
            if (hashMap == null) {
                hashMap = new HashMap();
                m0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!ye7.f1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && vo6.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                m0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                    }
                }
                m0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static lic O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((jic) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                lic licVar = (lic) obj2;
                if (licVar.b()) {
                    return licVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        jic jicVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!ye7.t1(i).m4.a3.f && arrayList != null) {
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
                    fd4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    lic d = lic.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            lic licVar = (lic) arrayList3.get(i5);
            String str2 = licVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(licVar.m) && !"hevc".equals(licVar.m) && !"h265".equals(licVar.m) && !"vp9".equals(licVar.m)) || C0(licVar.m))) {
                arrayList4.add(licVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList5.get(i6);
            i6++;
            lic licVar2 = (lic) obj;
            if (licVar2.b) {
                arrayList6.add(new jic(licVar2));
            } else {
                int size2 = arrayList6.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        jicVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i7);
                    i7++;
                    jicVar = (jic) obj2;
                    if (!jicVar.a && jicVar.b == licVar2.i && jicVar.c == licVar2.j) {
                        break;
                    }
                }
                if (jicVar == null || rha.N0) {
                    arrayList6.add(new jic(licVar2));
                } else {
                    jicVar.d.add(licVar2);
                }
            }
        }
        return arrayList6;
    }

    public static lic a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((jic) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                lic licVar = (lic) obj2;
                if (licVar.b && licVar.b()) {
                    return licVar;
                }
            }
        }
        int size3 = arrayList.size();
        lic licVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((jic) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                lic licVar3 = (lic) obj4;
                if (!licVar3.b && C0(licVar3.m) && (licVar2 == null || (i = licVar3.i * licVar3.j) > (i2 = licVar2.i * licVar2.j) || (i == i2 && licVar3.l < licVar2.l))) {
                    licVar2 = licVar3;
                }
            }
        }
        if (licVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((jic) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    lic licVar4 = (lic) obj6;
                    if (licVar2 == null || licVar2.i * licVar2.j > licVar4.i * licVar4.j || licVar4.l < licVar2.l) {
                        licVar2 = licVar4;
                    }
                }
            }
        }
        return licVar2;
    }

    public static lic b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((jic) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                lic licVar = (lic) obj2;
                if (licVar.b()) {
                    return licVar;
                }
            }
        }
        int size3 = arrayList.size();
        lic licVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((jic) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                lic licVar3 = (lic) obj4;
                if (!licVar3.b && (licVar2 == null || licVar2.i * licVar2.j > licVar3.i * licVar3.j || licVar3.l < licVar2.l)) {
                    if (licVar3.i <= 900 && licVar3.j <= 900) {
                        licVar2 = licVar3;
                    }
                }
            }
        }
        if (licVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((jic) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    lic licVar4 = (lic) obj6;
                    if (licVar2 == null || licVar2.i * licVar2.j > licVar4.i * licVar4.j || licVar4.l < licVar2.l) {
                        licVar2 = licVar4;
                    }
                }
            }
        }
        return licVar2;
    }

    public static void m0(s67 s67Var, boolean z) {
        if (s67Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(s67.B0(s67Var.k) + "_" + s67Var.e1() + "loop", z).apply();
    }

    public static void n0(jic jicVar, s67 s67Var) {
        if (s67Var == null) {
            return;
        }
        long B0 = s67.B0(s67Var.k);
        int e1 = s67Var.e1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (jicVar == null) {
            edit.remove(B0 + "_" + e1 + "q2");
        } else {
            String str = B0 + "_" + e1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(jicVar.b);
            sb.append("x");
            sb.append(jicVar.c);
            sb.append(jicVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    public final void A0(float f) {
        v74 v74Var = this.d;
        if (v74Var != null) {
            v74Var.R(f);
        }
        v74 v74Var2 = this.e;
        if (v74Var2 != null) {
            v74Var2.R(f);
        }
    }

    public final void B0(bq3 bq3Var) {
        this.b = bq3Var;
        v74 v74Var = this.d;
        if (bq3Var != null) {
            v74Var.s0 = new vf2(bq3Var, (byte) 7);
        } else {
            v74Var.s0 = null;
        }
    }

    @Override // mi8
    public final void F(i74 i74Var) {
        hm.c3(new mac(this, i74Var, (byte) 15));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // mi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, boolean z) {
        v74 v74Var = this.d;
        if (v74Var != null) {
            boolean s = v74Var.s();
            int h = this.d.h();
            if (this.N != s || this.M != h) {
                this.K.onStateChanged(s, h);
                this.N = s;
                this.M = h;
            }
        }
        if (z && i == 3) {
            v74 v74Var2 = this.d;
            if (v74Var2 != null) {
                v74Var2.y1();
            }
            if (this.X) {
                op7.e().k(op7.K4, this);
            }
        }
        if (!this.H && i == 3) {
            this.H = true;
            if (this.I && this.J) {
                g0();
            }
        }
        if (i != 3) {
            this.b0.removeCallbacksAndMessages(null);
            gic gicVar = this.L;
            if (gicVar != null) {
                gicVar.s(false, null);
            }
        }
    }

    public final void I() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(ti8.c.a, 144179200);
        cg0 cg0Var = new cg0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        md3.a(i2, 0, "bufferForPlaybackMs", "0");
        md3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        md3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        md3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        md3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        md3.a(0, 0, "backBufferDurationMs", "0");
        md3 md3Var = new md3(cg0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 2;
        if (this.d == null) {
            wd3 hicVar = this.L != null ? new hic(this, a.b) : new wd3(a.b);
            hicVar.c = true;
            j74 j74Var = new j74(a.b);
            kze.p(!j74Var.A);
            j74Var.c = new pd3(hicVar, (byte) 3);
            ue3 ue3Var = this.f;
            kze.p(!j74Var.A);
            ue3Var.getClass();
            j74Var.e = new pd3(ue3Var, b);
            j74Var.b(md3Var);
            v74 a = j74Var.a();
            this.d = a;
            a.i0(new o00(3, 0, 1, 1, false, 0, true), false);
            mb3 mb3Var = this.d.s;
            mb3Var.getClass();
            mb3Var.f.a(this);
            this.d.m.a(this);
            this.d.t0.add(this);
            TextureView textureView = this.n;
            if (textureView != null) {
                this.d.s1(textureView);
            } else {
                Surface surface = this.s;
                if (surface != null) {
                    this.d.r1(surface);
                } else {
                    SurfaceView surfaceView = this.r;
                    if (surfaceView != null) {
                        v74 v74Var = this.d;
                        v74Var.y1();
                        v74Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.W ? 2 : 0);
        }
        if (this.y && this.e == null) {
            j74 j74Var2 = new j74(a.b);
            ue3 ue3Var2 = this.f;
            kze.p(!j74Var2.A);
            ue3Var2.getClass();
            j74Var2.e = new pd3(ue3Var2, b);
            j74Var2.b(md3Var);
            v74 a2 = j74Var2.a();
            this.e = a2;
            a2.i0(new o00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new b40(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        v74 v74Var = this.d;
        if (v74Var != null) {
            return this.w ? v74Var.b0() : v74Var.getDuration();
        }
        return 0L;
    }

    public final xi2 Q(String str, String str2, String str3) {
        if (this.O == null) {
            if (this.R == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.R.getQueryParameter("mime");
            vi2 vi2Var = new vi2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.R, concat);
            vi2Var.e = str2;
            vi2Var.f = str3;
            return new xi2(new wi2(vi2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((jic) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                lic licVar = (lic) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(licVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = licVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                vi2 vi2Var2 = new vi2(str4, licVar.d, sb2);
                vi2Var2.e = str2;
                vi2Var2.f = str3;
                int i4 = licVar.i;
                int i5 = licVar.j;
                vi2Var2.a = i4;
                vi2Var2.b = i5;
                arrayList.add(new wi2(vi2Var2));
                size = i3;
            }
        }
        return new xi2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        v74 v74Var = this.d;
        if (v74Var == null) {
            return null;
        }
        v74Var.y1();
        np4 np4Var = v74Var.S;
        if (np4Var == null || np4Var.p == 0 || (arrayList = this.O) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((jic) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                lic licVar = (lic) obj2;
                if (licVar.c == np4Var.p) {
                    return licVar.g;
                }
            }
        }
        return null;
    }

    public final long S() {
        long j = this.h0;
        if (j != -9223372036854775807L) {
            return j;
        }
        v74 v74Var = this.d;
        if (v74Var != null) {
            return v74Var.k();
        }
        return 0L;
    }

    public final int T() {
        if (this.e0 == -1) {
            try {
                if (this.d0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                v74 v74Var = this.d;
                if (v74Var != null) {
                    v74Var.y1();
                    np4 np4Var = v74Var.S;
                    if (np4Var != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            jic Z = Z(i2);
                            if (!Z.a && np4Var.A == Z.b && np4Var.B == Z.c && np4Var.k == ((int) Math.floor(((lic) Z.d.get(0)).l * 8.0d))) {
                                return i2;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                fd4.g(e, true);
                return -1;
            }
        }
        return this.e0;
    }

    public final long U() {
        long j = this.g0;
        if (j != -9223372036854775807L) {
            return j;
        }
        v74 v74Var = this.d;
        if (v74Var != null) {
            return v74Var.getDuration();
        }
        return 0L;
    }

    public final yab V(yab yabVar) {
        if (yabVar == null) {
            yabVar = new yab();
        }
        try {
            v74 v74Var = this.d;
            v74Var.y1();
            MediaFormat mediaFormat = ((po6) v74Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    yabVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    yabVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return yabVar;
    }

    public final jic W(Boolean bool) {
        jic jicVar = null;
        for (int i = 0; i < Y(); i++) {
            jic Z = Z(i);
            if (Z.a == bool.booleanValue() && (jicVar == null || jicVar.b * jicVar.c < Z.b * Z.c)) {
                jicVar = Z;
            }
        }
        return jicVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final jic Z(int i) {
        ArrayList arrayList = this.O;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (jic) this.O.get(i);
    }

    @Override // mi8
    public final void a(ijc ijcVar) {
        if (Objects.equals(ijcVar, ijc.d)) {
            return;
        }
        this.K.onVideoSizeChanged(ijcVar.a, ijcVar.b, 0, ijcVar.c);
    }

    public final boolean c0() {
        if (this.y && this.J) {
            return true;
        }
        v74 v74Var = this.d;
        return v74Var != null && v74Var.s();
    }

    public final Uri d0(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("#EXTM3U\n#EXT-X-VERSION:6\n#EXT-X-INDEPENDENT-SEGMENTS\n\n");
        this.Q = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList3 = ((jic) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                lic licVar = (lic) obj2;
                long j = licVar.c;
                Uri uri = licVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(licVar.e, licVar.f);
                if (licVar.f != null) {
                    this.Q.add(licVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(licVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(licVar.i);
                    sb2.append("x");
                    sb2.append(licVar.j);
                    String str2 = licVar.m;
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
                        um8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (licVar.b() && licVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(licVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(licVar.a);
                    sb2.append("\"\n");
                    if (licVar.c()) {
                        sb2.append(licVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(licVar.e);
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

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != op7.K4 || ((mic) objArr[0]) == this || !c0() || this.E) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final sh0 e0(long j, Uri uri, String str) {
        wu6 wu6Var;
        yu6 yu6Var;
        xs3 y;
        xs3 xs3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        ru6 ru6Var = new ru6();
        uu6 uu6Var = new uu6();
        List list = Collections.EMPTY_LIST;
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        wu6 wu6Var2 = new wu6();
        zu6 zu6Var = zu6.d;
        kze.p(uu6Var.b == null || uu6Var.a != null);
        if (uri != null) {
            vu6 vu6Var = uu6Var.a != null ? new vu6(uu6Var) : null;
            wu6Var = wu6Var2;
            yu6Var = new yu6(uri, null, vu6Var, null, list, null, bc9Var, -9223372036854775807L);
        } else {
            wu6Var = wu6Var2;
            yu6Var = null;
        }
        dv6 dv6Var = new dv6("", new tu6(ru6Var), yu6Var, new xu6(wu6Var), lv6.M, zu6Var);
        if (j != 0) {
            h12 h12Var = new h12((Object) this, j, (byte) 14);
            ez7 ez7Var = new ez7(new lc3(), (byte) 24);
            Object obj = new Object();
            iaf iafVar = new iaf((byte) 17);
            dv6Var.b.getClass();
            dv6Var.b.getClass();
            vu6 vu6Var2 = dv6Var.b.c;
            if (vu6Var2 == null) {
                xs3Var = xs3.u;
            } else {
                synchronized (obj) {
                    y = !vu6Var2.equals(null) ? oz6.y(vu6Var2) : null;
                    y.getClass();
                }
                xs3Var = y;
            }
            return new ty8(dv6Var, h12Var, ez7Var, xs3Var, iafVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.Z;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new r17(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final jcd a;
                    public qc3 b;
                    public dmf c;
                    public final i7f f;
                    public final iaf j;
                    public final oz6 i = new oz6();
                    public final lb3 g = uc3.N;
                    public final vi7 h = new vi7((byte) 17);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new jcd((Object) extendedDefaultDataSourceFactory, (byte) 26);
                        byte b = 17;
                        this.f = new i7f(b);
                        this.j = new iaf(b);
                    }

                    @Override // r17
                    public final r17 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // r17
                    public final r17 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // r17
                    public final r17 c(dmf dmfVar) {
                        this.c = dmfVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [si2] */
                    @Override // r17
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final aj5 d(dv6 dv6Var2) {
                        dv6Var2.b.getClass();
                        qc3 qc3Var = this.b;
                        if (qc3Var == null) {
                            qc3Var = new qc3();
                            qc3Var.c = new dmf((byte) 17);
                            qc3Var.b = (byte) 3;
                            this.b = qc3Var;
                        }
                        qc3 qc3Var2 = qc3Var;
                        dmf dmfVar = this.c;
                        if (dmfVar != null) {
                            qc3Var2.c = dmfVar;
                        }
                        qc3Var2.a = this.d;
                        qc3Var2.b = this.e;
                        List list2 = dv6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        i7f i7fVar = this.f;
                        if (!isEmpty) {
                            i7fVar = new si2((Object) i7fVar, (Object) list2, (byte) 29);
                        }
                        xs3 F = this.i.F(dv6Var2);
                        this.g.getClass();
                        jcd jcdVar = this.a;
                        iaf iafVar2 = this.j;
                        return new aj5(dv6Var2, jcdVar, qc3Var2, this.h, F, iafVar2, new uc3(jcdVar, iafVar2, i7fVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.Z = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(dv6Var);
        }
        if (!str.equals("dash")) {
            sy8 sy8Var = this.a0;
            if (sy8Var == null) {
                sy8Var = new sy8(extendedDefaultDataSourceFactory, new lc3());
                this.a0 = sy8Var;
            }
            return sy8Var.d(dv6Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.Y;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new r17(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final si2 a;
                public final n83 b;
                public final oz6 c;
                public final vi7 d;
                public final iaf e;
                public final short f;
                public final int g;

                {
                    si2 si2Var = new si2(extendedDefaultDataSourceFactory);
                    this.a = si2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new oz6();
                    this.e = new iaf((byte) 17);
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new vi7((byte) 17);
                    ((n41) si2Var.c).b = true;
                }

                @Override // r17
                public final r17 a() {
                    ((n41) this.a.c).b = true;
                    return this;
                }

                @Override // r17
                public final r17 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // r17
                public final r17 c(dmf dmfVar) {
                    ((n41) this.a.c).c = dmfVar;
                    return this;
                }

                @Override // r17
                public final sh0 d(dv6 dv6Var2) {
                    dv6Var2.b.getClass();
                    r08 j73Var = new j73();
                    List list2 = dv6Var2.b.e;
                    return new q73(dv6Var2, this.b, !list2.isEmpty() ? new nz6(j73Var, list2, (byte) 27) : j73Var, this.a, this.d, this.c.F(dv6Var2), this.e, this.f, this.g);
                }
            };
            this.Y = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(dv6Var);
    }

    public void f0() {
        this.J = false;
        v74 v74Var = this.d;
        if (v74Var != null) {
            v74Var.V(false);
        }
        v74 v74Var2 = this.e;
        if (v74Var2 != null) {
            v74Var2.V(false);
        }
        if (this.L != null) {
            this.b0.removeCallbacksAndMessages(null);
            this.L.s(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (!this.y || (this.I && this.H)) {
            v74 v74Var = this.d;
            if (v74Var != null) {
                v74Var.V(true);
            }
            v74 v74Var2 = this.e;
            if (v74Var2 != null) {
                v74Var2.V(true);
                return;
            }
            return;
        }
        v74 v74Var3 = this.d;
        if (v74Var3 != null) {
            v74Var3.V(false);
        }
        v74 v74Var4 = this.e;
        if (v74Var4 != null) {
            v74Var4.V(false);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        this.O = null;
        this.P = null;
        this.R = uri;
        this.T = str;
        this.S = null;
        this.U = null;
        boolean z = false;
        this.V = false;
        this.d0 = false;
        this.f0 = false;
        this.H = false;
        this.y = false;
        this.G = uri;
        String scheme = uri != null ? uri.getScheme() : null;
        if (scheme != null && !scheme.startsWith("file")) {
            z = true;
        }
        this.w = z;
        I();
        this.d.n1(e0(j, uri, str), true);
        this.d.a();
    }

    public final void i0(Uri uri, String str) {
        h0(0L, uri, str);
    }

    public final void j0(ArrayList arrayList, jic jicVar) {
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = jicVar;
        this.R = null;
        this.T = "hls";
        this.S = null;
        this.U = null;
        this.V = false;
        this.d0 = false;
        this.H = false;
        this.y = false;
        this.G = null;
        this.w = true;
        I();
        this.f0 = false;
        this.e0 = (jicVar == null || (arrayList2 = this.O) == null) ? -1 : arrayList2.indexOf(jicVar);
        v0(true, jicVar);
        if (this.d0) {
            this.e0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        dk6 dk6Var = null;
        this.O = null;
        this.P = null;
        this.R = uri;
        this.S = uri2;
        this.T = str;
        this.U = str2;
        this.V = true;
        this.f0 = false;
        this.y = true;
        this.I = false;
        this.H = false;
        I();
        dk6 dk6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            dk6 dk6Var3 = new dk6(e0(0L, uri3, str3));
            if (i == 0) {
                dk6Var = dk6Var3;
            } else {
                dk6Var2 = dk6Var3;
            }
        }
        this.d.n1(dk6Var, true);
        this.d.a();
        this.e.n1(dk6Var2, true);
        this.e.a();
        l0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        l0.remove(Integer.valueOf(this.a));
        v74 v74Var = this.d;
        if (v74Var != null) {
            v74Var.g1();
            this.d = null;
        }
        v74 v74Var2 = this.e;
        if (v74Var2 != null) {
            v74Var2.g1();
            this.e = null;
        }
        if (this.X) {
            op7.e().n(this, op7.K4);
        }
    }

    @Override // mi8
    public final void m(d5c d5cVar) {
        hc8 hc8Var = this.i0;
        if (hc8Var != null) {
            hm.c3(hc8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // vk
    public final void onRenderedFirstFrame(uk ukVar) {
        this.h0 = -9223372036854775807L;
        this.g0 = -9223372036854775807L;
        kic kicVar = this.K;
        if (kicVar != null) {
            kicVar.onRenderedFirstFrame(ukVar);
        }
    }

    @Override // vk
    public final void onSeekStarted(uk ukVar) {
        kic kicVar = this.K;
        if (kicVar != null) {
            kicVar.onSeekStarted(ukVar);
        }
    }

    public final void p0(long j, boolean z) {
        v74 v74Var = this.d;
        if (v74Var != null) {
            v74Var.p1(z ? t1a.d : t1a.c);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.j0.add(runnable);
            }
            this.d.p1(z ? t1a.d : t1a.c);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.W != z) {
            this.W = z;
            v74 v74Var = this.d;
            if (v74Var != null) {
                v74Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        v74 v74Var = this.d;
        if (v74Var != null) {
            v74Var.R(z ? 0.0f : 1.0f);
        }
        v74 v74Var2 = this.e;
        if (v74Var2 != null) {
            v74Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            v74 v74Var = this.d;
            if (v74Var != null) {
                v74Var.V(false);
            }
            v74 v74Var2 = this.e;
            if (v74Var2 != null) {
                v74Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        v74 v74Var3 = this.d;
        if (v74Var3 != null) {
            v74Var3.V(z);
        }
        v74 v74Var4 = this.e;
        if (v74Var4 != null) {
            v74Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            v74 v74Var = this.d;
            if (v74Var != null) {
                v74Var.c(new zh8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, jic jicVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        a5c a5cVar;
        int i4;
        jic jicVar2;
        v74 v74Var = this.d;
        if (v74Var != null) {
            boolean i5 = v74Var.i();
            long k = this.d.k();
            if (!z) {
                this.h0 = k;
                this.g0 = this.d.getDuration();
            }
            this.P = jicVar;
            ue3 ue3Var = this.f;
            int i6 = 0;
            if (jicVar == null) {
                Uri d0 = d0(this.O);
                int i7 = 0;
                while (true) {
                    if (i7 >= Y()) {
                        jicVar2 = null;
                        break;
                    }
                    jic Z = Z(i7);
                    if (Z.a) {
                        jicVar2 = Z;
                        break;
                    }
                    i7++;
                }
                if (jicVar2 != null) {
                    ArrayList arrayList = jicVar2.d;
                    if (arrayList.size() == 1 && ((lic) arrayList.get(0)).b()) {
                        this.f0 = false;
                        this.d0 = true;
                        this.P = jicVar2;
                        this.d.n1(e0(0L, jicVar2.a().d, "other"), false);
                        i6 = 1;
                        z2 = i5;
                    }
                }
                if (d0 != null) {
                    this.d0 = false;
                    pe3 pe3Var = ue3Var.f;
                    pe3Var.getClass();
                    oe3 oe3Var = new oe3(pe3Var);
                    oe3Var.c();
                    ue3Var.m(new pe3(oe3Var));
                    if (!this.f0) {
                        this.f0 = true;
                        this.d.n1(e0(0L, d0, "hls"), false);
                    }
                    z2 = i5;
                } else {
                    jic W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.f0 = false;
                    this.P = W;
                    this.d0 = W.a;
                    this.d.n1(e0(0L, W.a().d, "other"), false);
                }
                i6 = 1;
                z2 = i5;
            } else {
                ArrayList arrayList2 = jicVar.d;
                this.d0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.O) : null;
                if (d02 == null || arrayList2.size() == 1 || ue3Var.c == null) {
                    z2 = i5;
                    this.f0 = false;
                    this.d.n1(e0(0L, jicVar.a().d, "other"), false);
                    i6 = 1;
                } else {
                    if (this.f0) {
                        i = 0;
                    } else {
                        this.f0 = true;
                        this.d.n1(e0(0L, d02, "hls"), false);
                        i = 1;
                    }
                    pe3 pe3Var2 = ue3Var.f;
                    pe3Var2.getClass();
                    oe3 oe3Var2 = new oe3(pe3Var2);
                    oe3Var2.c();
                    int size = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size) {
                        int i9 = i8 + 1;
                        lic licVar = (lic) arrayList2.get(i8);
                        try {
                            int indexOf = this.Q.indexOf(licVar);
                            sv4 sv4Var = ue3Var.c;
                            int i10 = i6;
                            while (i10 < sv4Var.a) {
                                v4c v4cVar = ((v4c[]) sv4Var.c)[i10];
                                z3 = i5;
                                int i11 = 0;
                                while (i11 < v4cVar.a) {
                                    try {
                                        u4c a = v4cVar.a(i11);
                                        i2 = i;
                                        i3 = size;
                                        int i12 = 0;
                                        while (i12 < a.a) {
                                            try {
                                                np4 np4Var = a.d[i12];
                                                int i13 = i10;
                                                try {
                                                    i4 = Integer.parseInt(np4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    a5cVar = new a5c(a, i12);
                                                    break;
                                                }
                                                int i14 = indexOf;
                                                if (np4Var.A == licVar.i && np4Var.B == licVar.j) {
                                                    a5cVar = new a5c(a, i12);
                                                    break;
                                                } else {
                                                    i12++;
                                                    i10 = i13;
                                                    indexOf = i14;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                fd4.g(e, true);
                                                a5cVar = null;
                                                if (a5cVar != null) {
                                                }
                                                i = i2;
                                                i8 = i9;
                                                i5 = z3;
                                                size = i3;
                                                i6 = 0;
                                            }
                                        }
                                        i11++;
                                        i = i2;
                                        size = i3;
                                    } catch (Exception e2) {
                                        e = e2;
                                        i2 = i;
                                        i3 = size;
                                        fd4.g(e, true);
                                        a5cVar = null;
                                        if (a5cVar != null) {
                                        }
                                        i = i2;
                                        i8 = i9;
                                        i5 = z3;
                                        size = i3;
                                        i6 = 0;
                                    }
                                }
                                i10++;
                                i5 = z3;
                            }
                            z3 = i5;
                            i2 = i;
                            i3 = size;
                        } catch (Exception e3) {
                            e = e3;
                            z3 = i5;
                        }
                        a5cVar = null;
                        if (a5cVar != null) {
                            oe3Var2.H.put(a5cVar.a, a5cVar);
                        }
                        i = i2;
                        i8 = i9;
                        i5 = z3;
                        size = i3;
                        i6 = 0;
                    }
                    z2 = i5;
                    ue3Var.m(new pe3(oe3Var2));
                    i6 = i;
                }
            }
            if (i6 != 0) {
                this.d.a();
                if (!z) {
                    this.d.k1(k);
                    if (z2) {
                        this.d.V(true);
                    }
                }
                hc8 hc8Var = this.i0;
                if (hc8Var != null) {
                    hm.c3(hc8Var);
                }
                l0.add(Integer.valueOf(this.a));
            }
        }
    }

    @Override // vk
    public final void w(uk ukVar, int i) {
        if (i == 1) {
            kic kicVar = this.K;
            if (kicVar != null) {
                kicVar.onSeekFinished(ukVar);
            }
            ArrayList arrayList = this.j0;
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

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        v74 v74Var = this.d;
        if (v74Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            v74Var.i0(new o00(i5, 0, i4, 1, false, 0, true), false);
        }
        v74 v74Var2 = this.e;
        if (v74Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            v74Var2.i0(new o00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            v74 v74Var = this.d;
            if (v74Var == null) {
                return;
            }
            v74Var.r1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            v74 v74Var = this.d;
            if (v74Var == null) {
                return;
            }
            v74Var.y1();
            v74Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // mi8
    public final void z(g5c g5cVar) {
        hc8 hc8Var = this.i0;
        if (hc8Var != null) {
            hm.c3(hc8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            v74 v74Var = this.d;
            if (v74Var == null) {
                return;
            }
            v74Var.s1(textureView);
        }
    }

    @Override // mi8
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override // mi8
    public final void B(lv6 lv6Var) {
    }

    @Override // mi8
    public final void C(lv6 lv6Var) {
    }

    @Override // mi8
    public final void E(i74 i74Var) {
    }

    @Override // mi8
    public final void G(bc9 bc9Var) {
    }

    @Override // mi8
    public final void J(zh8 zh8Var) {
    }

    @Override // mi8
    public final void K(ki8 ki8Var) {
    }

    @Override // mi8
    public final void L(yh7 yh7Var) {
    }

    @Override // mi8
    public final void P(boolean z) {
    }

    @Override // mi8
    public final void b(int i) {
    }

    @Override // mi8
    public final void c(li8 li8Var) {
    }

    @Override // mi8
    public final void d(int i) {
    }

    @Override // mi8
    public final void e(boolean z) {
    }

    @Override // mi8
    public final void f(int i) {
    }

    @Override // mi8
    public final void g(int i) {
    }

    @Override // mi8
    public final void h(boolean z) {
    }

    @Override // vk
    public final void i(hv6 hv6Var) {
    }

    @Override // vk
    public final void j(xa3 xa3Var) {
    }

    @Override // mi8
    public final void l(o00 o00Var) {
    }

    @Override // vk
    public final void n(ijc ijcVar) {
    }

    @Override // mi8
    public final void o(boolean z) {
    }

    @Override // mi8
    public final void q(float f) {
    }

    @Override // vk
    public final void s(i74 i74Var) {
    }

    @Override // mi8
    public final void t(int i) {
    }

    @Override // mi8
    public final void v(boolean z) {
    }

    @Override // mi8
    public final void x(u53 u53Var) {
    }

    @Override // mi8
    public final void D(cvb cvbVar, int i) {
    }

    @Override // mi8
    public final void M(int i, int i2) {
    }

    @Override // mi8
    public final void p(int i, boolean z) {
    }

    @Override // mi8
    public final void r(int i, dv6 dv6Var) {
    }

    @Override // vk
    public final void u(uk ukVar, hv6 hv6Var) {
    }

    @Override // vk
    public final void y(v74 v74Var, si2 si2Var) {
    }

    @Override // mi8
    public final void A(int i, ni8 ni8Var, ni8 ni8Var2) {
    }

    @Override // vk
    public final void k(uk ukVar, int i, long j) {
    }

    public mic() {
        this(true, false);
    }
}
