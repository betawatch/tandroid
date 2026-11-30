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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class jjc implements lj8, bjc, vj, hq7 {
    public static int k0;
    public static final HashSet l0 = new HashSet();
    public static HashMap m0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public hjc K;
    public djc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public gjc P;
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
    public sz8 a0;
    public hp3 b;
    public final Handler b0;
    public boolean c;
    public final boolean c0;
    public d74 d;
    public boolean d0;
    public d74 e;
    public int e0;
    public final xd3 f;
    public boolean f0;
    public long g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public fd8 i0;
    public final ArrayList j0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public jjc(boolean z, boolean z2) {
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
        xd3 xd3Var = new xd3(a.b, new uef((byte) 13));
        this.f = xd3Var;
        if (z2) {
            sd3 sd3Var = xd3Var.f;
            sd3Var.getClass();
            rd3 rd3Var = new rd3(sd3Var);
            rd3Var.I.add(1);
            xd3Var.m(new sd3(rd3Var));
        }
        this.M = 1;
        this.X = z;
        if (z) {
            lq7.e().a(this, lq7.K4);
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
                        ed4.g(e, true);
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
            if (!ef7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && dp6.i(codecInfoAt, concat)) {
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

    public static ijc O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((gjc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ijc ijcVar = (ijc) obj2;
                if (ijcVar.b()) {
                    return ijcVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        gjc gjcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!ef7.s1(i).l4.b3.f && arrayList != null) {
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
                    ed4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    ijc d = ijc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            ijc ijcVar = (ijc) arrayList3.get(i5);
            String str2 = ijcVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(ijcVar.m) && !"hevc".equals(ijcVar.m) && !"h265".equals(ijcVar.m) && !"vp9".equals(ijcVar.m)) || C0(ijcVar.m))) {
                arrayList4.add(ijcVar);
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
            ijc ijcVar2 = (ijc) obj;
            if (ijcVar2.b) {
                arrayList6.add(new gjc(ijcVar2));
            } else {
                int size2 = arrayList6.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        gjcVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i7);
                    i7++;
                    gjcVar = (gjc) obj2;
                    if (!gjcVar.a && gjcVar.b == ijcVar2.i && gjcVar.c == ijcVar2.j) {
                        break;
                    }
                }
                if (gjcVar == null || qia.N0) {
                    arrayList6.add(new gjc(ijcVar2));
                } else {
                    gjcVar.d.add(ijcVar2);
                }
            }
        }
        return arrayList6;
    }

    public static ijc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((gjc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                ijc ijcVar = (ijc) obj2;
                if (ijcVar.b && ijcVar.b()) {
                    return ijcVar;
                }
            }
        }
        int size3 = arrayList.size();
        ijc ijcVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((gjc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                ijc ijcVar3 = (ijc) obj4;
                if (!ijcVar3.b && C0(ijcVar3.m) && (ijcVar2 == null || (i = ijcVar3.i * ijcVar3.j) > (i2 = ijcVar2.i * ijcVar2.j) || (i == i2 && ijcVar3.l < ijcVar2.l))) {
                    ijcVar2 = ijcVar3;
                }
            }
        }
        if (ijcVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((gjc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    ijc ijcVar4 = (ijc) obj6;
                    if (ijcVar2 == null || ijcVar2.i * ijcVar2.j > ijcVar4.i * ijcVar4.j || ijcVar4.l < ijcVar2.l) {
                        ijcVar2 = ijcVar4;
                    }
                }
            }
        }
        return ijcVar2;
    }

    public static ijc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((gjc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ijc ijcVar = (ijc) obj2;
                if (ijcVar.b()) {
                    return ijcVar;
                }
            }
        }
        int size3 = arrayList.size();
        ijc ijcVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((gjc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                ijc ijcVar3 = (ijc) obj4;
                if (!ijcVar3.b && (ijcVar2 == null || ijcVar2.i * ijcVar2.j > ijcVar3.i * ijcVar3.j || ijcVar3.l < ijcVar2.l)) {
                    if (ijcVar3.i <= 900 && ijcVar3.j <= 900) {
                        ijcVar2 = ijcVar3;
                    }
                }
            }
        }
        if (ijcVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((gjc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    ijc ijcVar4 = (ijc) obj6;
                    if (ijcVar2 == null || ijcVar2.i * ijcVar2.j > ijcVar4.i * ijcVar4.j || ijcVar4.l < ijcVar2.l) {
                        ijcVar2 = ijcVar4;
                    }
                }
            }
        }
        return ijcVar2;
    }

    public static void m0(a77 a77Var, boolean z) {
        if (a77Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(a77.B0(a77Var.k) + "_" + a77Var.e1() + "loop", z).apply();
    }

    public static void n0(gjc gjcVar, a77 a77Var) {
        if (a77Var == null) {
            return;
        }
        long B0 = a77.B0(a77Var.k);
        int e1 = a77Var.e1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (gjcVar == null) {
            edit.remove(B0 + "_" + e1 + "q2");
        } else {
            String str = B0 + "_" + e1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(gjcVar.b);
            sb.append("x");
            sb.append(gjcVar.c);
            sb.append(gjcVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    public final void A0(float f) {
        d74 d74Var = this.d;
        if (d74Var != null) {
            d74Var.R(f);
        }
        d74 d74Var2 = this.e;
        if (d74Var2 != null) {
            d74Var2.R(f);
        }
    }

    public final void B0(hp3 hp3Var) {
        this.b = hp3Var;
        d74 d74Var = this.d;
        if (hp3Var != null) {
            d74Var.s0 = new ze2(hp3Var, (byte) 7);
        } else {
            d74Var.s0 = null;
        }
    }

    @Override // lj8
    public final void F(p64 p64Var) {
        hl.d3(new sac(this, p64Var, (byte) 18));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // lj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, boolean z) {
        d74 d74Var = this.d;
        if (d74Var != null) {
            boolean s = d74Var.s();
            int h = this.d.h();
            if (this.N != s || this.M != h) {
                this.K.onStateChanged(s, h);
                this.N = s;
                this.M = h;
            }
        }
        if (z && i == 3) {
            d74 d74Var2 = this.d;
            if (d74Var2 != null) {
                d74Var2.y1();
            }
            if (this.X) {
                lq7.e().k(lq7.K4, this);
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
            djc djcVar = this.L;
            if (djcVar != null) {
                djcVar.y(false, null);
            }
        }
    }

    public final void I() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(sj8.c.a, 144179200);
        cf0 cf0Var = new cf0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        qc3.a(i2, 0, "bufferForPlaybackMs", "0");
        qc3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        qc3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        qc3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        qc3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        qc3.a(0, 0, "backBufferDurationMs", "0");
        qc3 qc3Var = new qc3(cf0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 2;
        if (this.d == null) {
            ad3 ejcVar = this.L != null ? new ejc(this, a.b) : new ad3(a.b);
            ejcVar.c = true;
            q64 q64Var = new q64(a.b);
            u0f.p(!q64Var.A);
            q64Var.c = new tc3(ejcVar, (byte) 3);
            xd3 xd3Var = this.f;
            u0f.p(!q64Var.A);
            xd3Var.getClass();
            q64Var.e = new tc3(xd3Var, b);
            q64Var.b(qc3Var);
            d74 a = q64Var.a();
            this.d = a;
            a.i0(new nz(3, 0, 1, 1, false, 0, true), false);
            qa3 qa3Var = this.d.s;
            qa3Var.getClass();
            qa3Var.f.a(this);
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
                        d74 d74Var = this.d;
                        d74Var.y1();
                        d74Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.W ? 2 : 0);
        }
        if (this.y && this.e == null) {
            q64 q64Var2 = new q64(a.b);
            xd3 xd3Var2 = this.f;
            u0f.p(!q64Var2.A);
            xd3Var2.getClass();
            q64Var2.e = new tc3(xd3Var2, b);
            q64Var2.b(qc3Var);
            d74 a2 = q64Var2.a();
            this.e = a2;
            a2.i0(new nz(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new b30(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        d74 d74Var = this.d;
        if (d74Var != null) {
            return this.w ? d74Var.b0() : d74Var.getDuration();
        }
        return 0L;
    }

    public final zh2 Q(String str, String str2, String str3) {
        if (this.O == null) {
            if (this.R == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.R.getQueryParameter("mime");
            xh2 xh2Var = new xh2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.R, concat);
            xh2Var.e = str2;
            xh2Var.f = str3;
            return new zh2(new yh2(xh2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((gjc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                ijc ijcVar = (ijc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(ijcVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = ijcVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                xh2 xh2Var2 = new xh2(str4, ijcVar.d, sb2);
                xh2Var2.e = str2;
                xh2Var2.f = str3;
                int i4 = ijcVar.i;
                int i5 = ijcVar.j;
                xh2Var2.a = i4;
                xh2Var2.b = i5;
                arrayList.add(new yh2(xh2Var2));
                size = i3;
            }
        }
        return new zh2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        d74 d74Var = this.d;
        if (d74Var == null) {
            return null;
        }
        d74Var.y1();
        np4 np4Var = d74Var.S;
        if (np4Var == null || np4Var.p == 0 || (arrayList = this.O) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((gjc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ijc ijcVar = (ijc) obj2;
                if (ijcVar.c == np4Var.p) {
                    return ijcVar.g;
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
        d74 d74Var = this.d;
        if (d74Var != null) {
            return d74Var.k();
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
                d74 d74Var = this.d;
                if (d74Var != null) {
                    d74Var.y1();
                    np4 np4Var = d74Var.S;
                    if (np4Var != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            gjc Z = Z(i2);
                            if (!Z.a && np4Var.A == Z.b && np4Var.B == Z.c && np4Var.k == ((int) Math.floor(((ijc) Z.d.get(0)).l * 8.0d))) {
                                return i2;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                ed4.g(e, true);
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
        d74 d74Var = this.d;
        if (d74Var != null) {
            return d74Var.getDuration();
        }
        return 0L;
    }

    public final ybb V(ybb ybbVar) {
        if (ybbVar == null) {
            ybbVar = new ybb();
        }
        try {
            d74 d74Var = this.d;
            d74Var.y1();
            MediaFormat mediaFormat = ((xo6) d74Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    ybbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    ybbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return ybbVar;
    }

    public final gjc W(Boolean bool) {
        gjc gjcVar = null;
        for (int i = 0; i < Y(); i++) {
            gjc Z = Z(i);
            if (Z.a == bool.booleanValue() && (gjcVar == null || gjcVar.b * gjcVar.c < Z.b * Z.c)) {
                gjcVar = Z;
            }
        }
        return gjcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final gjc Z(int i) {
        ArrayList arrayList = this.O;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (gjc) this.O.get(i);
    }

    @Override // lj8
    public final void a(fkc fkcVar) {
        if (Objects.equals(fkcVar, fkc.d)) {
            return;
        }
        this.K.onVideoSizeChanged(fkcVar.a, fkcVar.b, 0, fkcVar.c);
    }

    public final boolean c0() {
        if (this.y && this.J) {
            return true;
        }
        d74 d74Var = this.d;
        return d74Var != null && d74Var.s();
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
            ArrayList arrayList3 = ((gjc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                ijc ijcVar = (ijc) obj2;
                long j = ijcVar.c;
                Uri uri = ijcVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(ijcVar.e, ijcVar.f);
                if (ijcVar.f != null) {
                    this.Q.add(ijcVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(ijcVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(ijcVar.i);
                    sb2.append("x");
                    sb2.append(ijcVar.j);
                    String str2 = ijcVar.m;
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
                        tn8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (ijcVar.b() && ijcVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(ijcVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(ijcVar.a);
                    sb2.append("\"\n");
                    if (ijcVar.c()) {
                        sb2.append(ijcVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(ijcVar.e);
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

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != lq7.K4 || ((jjc) objArr[0]) == this || !c0() || this.E) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final rg0 e0(long j, Uri uri, String str) {
        ev6 ev6Var;
        gv6 gv6Var;
        cs3 y;
        cs3 cs3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        zu6 zu6Var = new zu6();
        cv6 cv6Var = new cv6();
        List list = Collections.EMPTY_LIST;
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        ev6 ev6Var2 = new ev6();
        hv6 hv6Var = hv6.d;
        u0f.p(cv6Var.b == null || cv6Var.a != null);
        if (uri != null) {
            dv6 dv6Var = cv6Var.a != null ? new dv6(cv6Var) : null;
            ev6Var = ev6Var2;
            gv6Var = new gv6(uri, null, dv6Var, null, list, null, yc9Var, -9223372036854775807L);
        } else {
            ev6Var = ev6Var2;
            gv6Var = null;
        }
        lv6 lv6Var = new lv6("", new bv6(zu6Var), gv6Var, new fv6(ev6Var), tv6.M, hv6Var);
        if (j != 0) {
            l02 l02Var = new l02((Object) this, j, (byte) 14);
            o28 o28Var = new o28((Object) new pb3(), (byte) 21);
            Object obj = new Object();
            obf obfVar = new obf((byte) 17);
            lv6Var.b.getClass();
            lv6Var.b.getClass();
            dv6 dv6Var2 = lv6Var.b.c;
            if (dv6Var2 == null) {
                cs3Var = cs3.u;
            } else {
                synchronized (obj) {
                    y = !dv6Var2.equals(null) ? wz6.y(dv6Var2) : null;
                    y.getClass();
                }
                cs3Var = y;
            }
            return new tz8(lv6Var, l02Var, o28Var, cs3Var, obfVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.Z;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new z17(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final pdd a;
                    public ub3 b;
                    public jnf c;
                    public final o8f f;
                    public final obf j;
                    public final wz6 i = new wz6();
                    public final pa3 g = yb3.N;
                    public final cj7 h = new cj7((byte) 17);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new pdd((Object) extendedDefaultDataSourceFactory, (byte) 26);
                        byte b = 17;
                        this.f = new o8f(b);
                        this.j = new obf(b);
                    }

                    @Override // z17
                    public final z17 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // z17
                    public final z17 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // z17
                    public final z17 c(jnf jnfVar) {
                        this.c = jnfVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [vz6] */
                    @Override // z17
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final jj5 d(lv6 lv6Var2) {
                        lv6Var2.b.getClass();
                        ub3 ub3Var = this.b;
                        if (ub3Var == null) {
                            ub3Var = new ub3();
                            ub3Var.c = new jnf((byte) 17);
                            ub3Var.b = (byte) 3;
                            this.b = ub3Var;
                        }
                        ub3 ub3Var2 = ub3Var;
                        jnf jnfVar = this.c;
                        if (jnfVar != null) {
                            ub3Var2.c = jnfVar;
                        }
                        ub3Var2.a = this.d;
                        ub3Var2.b = this.e;
                        List list2 = lv6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        o8f o8fVar = this.f;
                        if (!isEmpty) {
                            o8fVar = new vz6(o8fVar, list2, false, (byte) 27);
                        }
                        cs3 F = this.i.F(lv6Var2);
                        this.g.getClass();
                        pdd pddVar = this.a;
                        obf obfVar2 = this.j;
                        return new jj5(lv6Var2, pddVar, ub3Var2, this.h, F, obfVar2, new yb3(pddVar, obfVar2, o8fVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.Z = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(lv6Var);
        }
        if (!str.equals("dash")) {
            sz8 sz8Var = this.a0;
            if (sz8Var == null) {
                sz8Var = new sz8(extendedDefaultDataSourceFactory, new pb3());
                this.a0 = sz8Var;
            }
            return sz8Var.d(lv6Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.Y;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new z17(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final vz6 a;
                public final r73 b;
                public final wz6 c;
                public final cj7 d;
                public final obf e;
                public final short f;
                public final int g;

                {
                    vz6 vz6Var = new vz6(extendedDefaultDataSourceFactory);
                    this.a = vz6Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new wz6();
                    this.e = new obf((byte) 17);
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new cj7((byte) 17);
                    ((o31) vz6Var.c).b = true;
                }

                @Override // z17
                public final z17 a() {
                    ((o31) this.a.c).b = true;
                    return this;
                }

                @Override // z17
                public final z17 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // z17
                public final z17 c(jnf jnfVar) {
                    ((o31) this.a.c).c = jnfVar;
                    return this;
                }

                @Override // z17
                public final rg0 d(lv6 lv6Var2) {
                    lv6Var2.b.getClass();
                    m18 n63Var = new n63();
                    List list2 = lv6Var2.b.e;
                    return new u63(lv6Var2, this.b, !list2.isEmpty() ? new uh2(n63Var, list2, (byte) 28) : n63Var, this.a, this.d, this.c.F(lv6Var2), this.e, this.f, this.g);
                }
            };
            this.Y = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(lv6Var);
    }

    public void f0() {
        this.J = false;
        d74 d74Var = this.d;
        if (d74Var != null) {
            d74Var.V(false);
        }
        d74 d74Var2 = this.e;
        if (d74Var2 != null) {
            d74Var2.V(false);
        }
        if (this.L != null) {
            this.b0.removeCallbacksAndMessages(null);
            this.L.y(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (!this.y || (this.I && this.H)) {
            d74 d74Var = this.d;
            if (d74Var != null) {
                d74Var.V(true);
            }
            d74 d74Var2 = this.e;
            if (d74Var2 != null) {
                d74Var2.V(true);
                return;
            }
            return;
        }
        d74 d74Var3 = this.d;
        if (d74Var3 != null) {
            d74Var3.V(false);
        }
        d74 d74Var4 = this.e;
        if (d74Var4 != null) {
            d74Var4.V(false);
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

    public final void j0(ArrayList arrayList, gjc gjcVar) {
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = gjcVar;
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
        this.e0 = (gjcVar == null || (arrayList2 = this.O) == null) ? -1 : arrayList2.indexOf(gjcVar);
        v0(true, gjcVar);
        if (this.d0) {
            this.e0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        mk6 mk6Var = null;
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
        mk6 mk6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            mk6 mk6Var3 = new mk6(e0(0L, uri3, str3));
            if (i == 0) {
                mk6Var = mk6Var3;
            } else {
                mk6Var2 = mk6Var3;
            }
        }
        this.d.n1(mk6Var, true);
        this.d.a();
        this.e.n1(mk6Var2, true);
        this.e.a();
        l0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        l0.remove(Integer.valueOf(this.a));
        d74 d74Var = this.d;
        if (d74Var != null) {
            d74Var.g1();
            this.d = null;
        }
        d74 d74Var2 = this.e;
        if (d74Var2 != null) {
            d74Var2.g1();
            this.e = null;
        }
        if (this.X) {
            lq7.e().n(this, lq7.K4);
        }
    }

    @Override // lj8
    public final void m(a6c a6cVar) {
        fd8 fd8Var = this.i0;
        if (fd8Var != null) {
            hl.d3(fd8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // vj
    public final void onRenderedFirstFrame(uj ujVar) {
        this.h0 = -9223372036854775807L;
        this.g0 = -9223372036854775807L;
        hjc hjcVar = this.K;
        if (hjcVar != null) {
            hjcVar.onRenderedFirstFrame(ujVar);
        }
    }

    @Override // vj
    public final void onSeekStarted(uj ujVar) {
        hjc hjcVar = this.K;
        if (hjcVar != null) {
            hjcVar.onSeekStarted(ujVar);
        }
    }

    public final void p0(long j, boolean z) {
        d74 d74Var = this.d;
        if (d74Var != null) {
            d74Var.p1(z ? s2a.d : s2a.c);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.j0.add(runnable);
            }
            this.d.p1(z ? s2a.d : s2a.c);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.W != z) {
            this.W = z;
            d74 d74Var = this.d;
            if (d74Var != null) {
                d74Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        d74 d74Var = this.d;
        if (d74Var != null) {
            d74Var.R(z ? 0.0f : 1.0f);
        }
        d74 d74Var2 = this.e;
        if (d74Var2 != null) {
            d74Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            d74 d74Var = this.d;
            if (d74Var != null) {
                d74Var.V(false);
            }
            d74 d74Var2 = this.e;
            if (d74Var2 != null) {
                d74Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        d74 d74Var3 = this.d;
        if (d74Var3 != null) {
            d74Var3.V(z);
        }
        d74 d74Var4 = this.e;
        if (d74Var4 != null) {
            d74Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            d74 d74Var = this.d;
            if (d74Var != null) {
                d74Var.c(new yi8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, gjc gjcVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        x5c x5cVar;
        int i4;
        gjc gjcVar2;
        d74 d74Var = this.d;
        if (d74Var != null) {
            boolean i5 = d74Var.i();
            long k = this.d.k();
            if (!z) {
                this.h0 = k;
                this.g0 = this.d.getDuration();
            }
            this.P = gjcVar;
            xd3 xd3Var = this.f;
            int i6 = 0;
            if (gjcVar == null) {
                Uri d0 = d0(this.O);
                int i7 = 0;
                while (true) {
                    if (i7 >= Y()) {
                        gjcVar2 = null;
                        break;
                    }
                    gjc Z = Z(i7);
                    if (Z.a) {
                        gjcVar2 = Z;
                        break;
                    }
                    i7++;
                }
                if (gjcVar2 != null) {
                    ArrayList arrayList = gjcVar2.d;
                    if (arrayList.size() == 1 && ((ijc) arrayList.get(0)).b()) {
                        this.f0 = false;
                        this.d0 = true;
                        this.P = gjcVar2;
                        this.d.n1(e0(0L, gjcVar2.a().d, "other"), false);
                        i6 = 1;
                        z2 = i5;
                    }
                }
                if (d0 != null) {
                    this.d0 = false;
                    sd3 sd3Var = xd3Var.f;
                    sd3Var.getClass();
                    rd3 rd3Var = new rd3(sd3Var);
                    rd3Var.c();
                    xd3Var.m(new sd3(rd3Var));
                    if (!this.f0) {
                        this.f0 = true;
                        this.d.n1(e0(0L, d0, "hls"), false);
                    }
                    z2 = i5;
                } else {
                    gjc W = W(Boolean.TRUE);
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
                ArrayList arrayList2 = gjcVar.d;
                this.d0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.O) : null;
                if (d02 == null || arrayList2.size() == 1 || xd3Var.c == null) {
                    z2 = i5;
                    this.f0 = false;
                    this.d.n1(e0(0L, gjcVar.a().d, "other"), false);
                    i6 = 1;
                } else {
                    if (this.f0) {
                        i = 0;
                    } else {
                        this.f0 = true;
                        this.d.n1(e0(0L, d02, "hls"), false);
                        i = 1;
                    }
                    sd3 sd3Var2 = xd3Var.f;
                    sd3Var2.getClass();
                    rd3 rd3Var2 = new rd3(sd3Var2);
                    rd3Var2.c();
                    int size = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size) {
                        int i9 = i8 + 1;
                        ijc ijcVar = (ijc) arrayList2.get(i8);
                        try {
                            int indexOf = this.Q.indexOf(ijcVar);
                            sv4 sv4Var = xd3Var.c;
                            int i10 = i6;
                            while (i10 < sv4Var.a) {
                                s5c s5cVar = ((s5c[]) sv4Var.c)[i10];
                                z3 = i5;
                                int i11 = 0;
                                while (i11 < s5cVar.a) {
                                    try {
                                        r5c a = s5cVar.a(i11);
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
                                                    x5cVar = new x5c(a, i12);
                                                    break;
                                                }
                                                int i14 = indexOf;
                                                if (np4Var.A == ijcVar.i && np4Var.B == ijcVar.j) {
                                                    x5cVar = new x5c(a, i12);
                                                    break;
                                                } else {
                                                    i12++;
                                                    i10 = i13;
                                                    indexOf = i14;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                ed4.g(e, true);
                                                x5cVar = null;
                                                if (x5cVar != null) {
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
                                        ed4.g(e, true);
                                        x5cVar = null;
                                        if (x5cVar != null) {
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
                        x5cVar = null;
                        if (x5cVar != null) {
                            rd3Var2.H.put(x5cVar.a, x5cVar);
                        }
                        i = i2;
                        i8 = i9;
                        i5 = z3;
                        size = i3;
                        i6 = 0;
                    }
                    z2 = i5;
                    xd3Var.m(new sd3(rd3Var2));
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
                fd8 fd8Var = this.i0;
                if (fd8Var != null) {
                    hl.d3(fd8Var);
                }
                l0.add(Integer.valueOf(this.a));
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        d74 d74Var = this.d;
        if (d74Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            d74Var.i0(new nz(i5, 0, i4, 1, false, 0, true), false);
        }
        d74 d74Var2 = this.e;
        if (d74Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            d74Var2.i0(new nz(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            d74 d74Var = this.d;
            if (d74Var == null) {
                return;
            }
            d74Var.r1(surface);
        }
    }

    @Override // vj
    public final void y(uj ujVar, int i) {
        if (i == 1) {
            hjc hjcVar = this.K;
            if (hjcVar != null) {
                hjcVar.onSeekFinished(ujVar);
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

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            d74 d74Var = this.d;
            if (d74Var == null) {
                return;
            }
            d74Var.y1();
            d74Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // lj8
    public final void z(d6c d6cVar) {
        fd8 fd8Var = this.i0;
        if (fd8Var != null) {
            hl.d3(fd8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            d74 d74Var = this.d;
            if (d74Var == null) {
                return;
            }
            d74Var.s1(textureView);
        }
    }

    @Override // lj8
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override // lj8
    public final void B(tv6 tv6Var) {
    }

    @Override // lj8
    public final void C(tv6 tv6Var) {
    }

    @Override // lj8
    public final void E(p64 p64Var) {
    }

    @Override // lj8
    public final void G(yc9 yc9Var) {
    }

    @Override // lj8
    public final void J(yi8 yi8Var) {
    }

    @Override // lj8
    public final void K(jj8 jj8Var) {
    }

    @Override // lj8
    public final void L(fi7 fi7Var) {
    }

    @Override // lj8
    public final void P(boolean z) {
    }

    @Override // lj8
    public final void b(int i) {
    }

    @Override // lj8
    public final void c(kj8 kj8Var) {
    }

    @Override // lj8
    public final void d(int i) {
    }

    @Override // lj8
    public final void e(boolean z) {
    }

    @Override // lj8
    public final void f(int i) {
    }

    @Override // lj8
    public final void g(int i) {
    }

    @Override // lj8
    public final void h(boolean z) {
    }

    @Override // vj
    public final void i(pv6 pv6Var) {
    }

    @Override // vj
    public final void j(ba3 ba3Var) {
    }

    @Override // lj8
    public final void l(nz nzVar) {
    }

    @Override // lj8
    public final void o(boolean z) {
    }

    @Override // lj8
    public final void q(float f) {
    }

    @Override // vj
    public final void s(fkc fkcVar) {
    }

    @Override // lj8
    public final void t(int i) {
    }

    @Override // vj
    public final void u(p64 p64Var) {
    }

    @Override // lj8
    public final void v(boolean z) {
    }

    @Override // lj8
    public final void x(y43 y43Var) {
    }

    @Override // lj8
    public final void D(xvb xvbVar, int i) {
    }

    @Override // lj8
    public final void M(int i, int i2) {
    }

    @Override // vj
    public final void k(d74 d74Var, vz6 vz6Var) {
    }

    @Override // lj8
    public final void p(int i, boolean z) {
    }

    @Override // lj8
    public final void r(int i, lv6 lv6Var) {
    }

    @Override // vj
    public final void w(uj ujVar, pv6 pv6Var) {
    }

    @Override // lj8
    public final void A(int i, mj8 mj8Var, mj8 mj8Var2) {
    }

    @Override // vj
    public final void n(uj ujVar, int i, long j) {
    }

    public jjc() {
        this(true, false);
    }
}
