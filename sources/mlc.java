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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class mlc implements hl8, elc, ck, as7 {
    public static int l0;
    public static final HashSet m0 = new HashSet();
    public static HashMap n0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public klc K;
    public glc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public jlc P;
    public llc Q;
    public ArrayList R;
    public Uri S;
    public Uri T;
    public String U;
    public String V;
    public boolean W;
    public boolean X;
    public final boolean Y;
    public DashMediaSource$Factory Z;
    public final int a;
    public HlsMediaSource$Factory a0;
    public vq3 b;
    public n19 b0;
    public boolean c;
    public final Handler c0;
    public t84 d;
    public final boolean d0;
    public t84 e;
    public boolean e0;
    public final lf3 f;
    public int f0;
    public boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public long i0;
    public ze8 j0;
    public final ArrayList k0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public mlc(boolean z, boolean z2) {
        int i = l0;
        l0 = i + 1;
        this.a = i;
        this.c0 = new Handler(Looper.getMainLooper());
        this.e0 = false;
        this.f0 = -1;
        this.h0 = -9223372036854775807L;
        this.i0 = -9223372036854775807L;
        this.k0 = new ArrayList();
        this.d0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        lf3 lf3Var = new lf3(a.b, new xgf((byte) 13));
        this.f = lf3Var;
        if (z2) {
            gf3 gf3Var = lf3Var.f;
            gf3Var.getClass();
            ff3 ff3Var = new ff3(gf3Var);
            ff3Var.I.add(1);
            lf3Var.m(new gf3(ff3Var));
        }
        this.M = 1;
        this.Y = z;
        if (z) {
            es7.e().a(this, es7.K4);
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
                        ve4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = n0;
            if (hashMap == null) {
                hashMap = new HashMap();
                n0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!zg7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && vq6.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                n0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                    }
                }
                n0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static llc O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((jlc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                llc llcVar = (llc) obj2;
                if (llcVar.b()) {
                    return llcVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        jlc jlcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!zg7.s1(i).l4.b3.f && arrayList != null) {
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
                    ve4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    llc d = llc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            llc llcVar = (llc) arrayList3.get(i5);
            String str2 = llcVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(llcVar.m) && !"hevc".equals(llcVar.m) && !"h265".equals(llcVar.m) && !"vp9".equals(llcVar.m)) || C0(llcVar.m))) {
                arrayList4.add(llcVar);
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
            llc llcVar2 = (llc) obj;
            if (llcVar2.b) {
                arrayList6.add(new jlc(llcVar2));
            } else {
                int size2 = arrayList6.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        jlcVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i7);
                    i7++;
                    jlcVar = (jlc) obj2;
                    if (!jlcVar.a && jlcVar.b == llcVar2.i && jlcVar.c == llcVar2.j) {
                        break;
                    }
                }
                if (jlcVar == null || mka.M0) {
                    arrayList6.add(new jlc(llcVar2));
                } else {
                    jlcVar.d.add(llcVar2);
                }
            }
        }
        return arrayList6;
    }

    public static llc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((jlc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                llc llcVar = (llc) obj2;
                if (llcVar.b && llcVar.b()) {
                    return llcVar;
                }
            }
        }
        int size3 = arrayList.size();
        llc llcVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((jlc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                llc llcVar3 = (llc) obj4;
                if (!llcVar3.b && C0(llcVar3.m) && (llcVar2 == null || (i = llcVar3.i * llcVar3.j) > (i2 = llcVar2.i * llcVar2.j) || (i == i2 && llcVar3.l < llcVar2.l))) {
                    llcVar2 = llcVar3;
                }
            }
        }
        if (llcVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((jlc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    llc llcVar4 = (llc) obj6;
                    if (llcVar2 == null || llcVar2.i * llcVar2.j > llcVar4.i * llcVar4.j || llcVar4.l < llcVar2.l) {
                        llcVar2 = llcVar4;
                    }
                }
            }
        }
        return llcVar2;
    }

    public static llc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((jlc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                llc llcVar = (llc) obj2;
                if (llcVar.b()) {
                    return llcVar;
                }
            }
        }
        int size3 = arrayList.size();
        llc llcVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((jlc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                llc llcVar3 = (llc) obj4;
                if (!llcVar3.b && (llcVar2 == null || llcVar2.i * llcVar2.j > llcVar3.i * llcVar3.j || llcVar3.l < llcVar2.l)) {
                    if (llcVar3.i <= 900 && llcVar3.j <= 900) {
                        llcVar2 = llcVar3;
                    }
                }
            }
        }
        if (llcVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((jlc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    llc llcVar4 = (llc) obj6;
                    if (llcVar2 == null || llcVar2.i * llcVar2.j > llcVar4.i * llcVar4.j || llcVar4.l < llcVar2.l) {
                        llcVar2 = llcVar4;
                    }
                }
            }
        }
        return llcVar2;
    }

    public static void m0(t87 t87Var, boolean z) {
        if (t87Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(t87.B0(t87Var.k) + "_" + t87Var.e1() + "loop", z).apply();
    }

    public static void n0(jlc jlcVar, t87 t87Var) {
        if (t87Var == null) {
            return;
        }
        long B0 = t87.B0(t87Var.k);
        int e1 = t87Var.e1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (jlcVar == null) {
            edit.remove(B0 + "_" + e1 + "q2");
        } else {
            String str = B0 + "_" + e1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(jlcVar.b);
            sb.append("x");
            sb.append(jlcVar.c);
            sb.append(jlcVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    public final void A0(float f) {
        t84 t84Var = this.d;
        if (t84Var != null) {
            t84Var.R(f);
        }
        t84 t84Var2 = this.e;
        if (t84Var2 != null) {
            t84Var2.R(f);
        }
    }

    public final void B0(vq3 vq3Var) {
        this.b = vq3Var;
        t84 t84Var = this.d;
        if (vq3Var != null) {
            t84Var.s0 = new fg2(vq3Var, (byte) 7);
        } else {
            t84Var.s0 = null;
        }
    }

    @Override // hl8
    public final void F(f84 f84Var) {
        ol.d3(new cac(this, f84Var, (byte) 19));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // hl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, boolean z) {
        t84 t84Var = this.d;
        if (t84Var != null) {
            boolean s = t84Var.s();
            int h = this.d.h();
            if (this.N != s || this.M != h) {
                this.K.onStateChanged(s, h);
                this.N = s;
                this.M = h;
            }
        }
        if (z && i == 3) {
            t84 t84Var2 = this.d;
            if (t84Var2 != null) {
                t84Var2.y1();
            }
            if (this.Y) {
                es7.e().k(es7.K4, this);
            }
        }
        if (!this.H && i == 3) {
            this.H = true;
            if (this.I && this.J) {
                g0();
            }
        }
        if (i != 3) {
            this.c0.removeCallbacksAndMessages(null);
            glc glcVar = this.L;
            if (glcVar != null) {
                glcVar.t(false, null);
            }
        }
    }

    public final void I() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(ol8.c.a, 144179200);
        zf0 zf0Var = new zf0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        de3.a(i2, 0, "bufferForPlaybackMs", "0");
        de3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        de3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        de3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        de3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        de3.a(0, 0, "backBufferDurationMs", "0");
        de3 de3Var = new de3(zf0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 2;
        if (this.d == null) {
            ne3 hlcVar = this.L != null ? new hlc(this, a.b) : new ne3(a.b);
            hlcVar.c = true;
            g84 g84Var = new g84(a.b);
            w2f.p(!g84Var.A);
            g84Var.c = new ge3(hlcVar, (byte) 3);
            lf3 lf3Var = this.f;
            w2f.p(!g84Var.A);
            lf3Var.getClass();
            g84Var.e = new ge3(lf3Var, b);
            g84Var.b(de3Var);
            w2f.p(!g84Var.A);
            g84Var.C = false;
            t84 a = g84Var.a();
            this.d = a;
            a.i0(new n00(3, 0, 1, 1, false, 0, true), false);
            dc3 dc3Var = this.d.s;
            dc3Var.getClass();
            dc3Var.f.a(this);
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
                        t84 t84Var = this.d;
                        t84Var.y1();
                        t84Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.X ? 2 : 0);
        }
        if (this.y && this.e == null) {
            g84 g84Var2 = new g84(a.b);
            lf3 lf3Var2 = this.f;
            w2f.p(!g84Var2.A);
            lf3Var2.getClass();
            g84Var2.e = new ge3(lf3Var2, b);
            g84Var2.b(de3Var);
            w2f.p(!g84Var2.A);
            g84Var2.C = false;
            t84 a2 = g84Var2.a();
            this.e = a2;
            a2.i0(new n00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new y30(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        t84 t84Var = this.d;
        if (t84Var != null) {
            return this.w ? t84Var.b0() : t84Var.getDuration();
        }
        return 0L;
    }

    public final fj2 Q(String str, String str2, String str3) {
        if (this.O == null) {
            if (this.S == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.S.getQueryParameter("mime");
            dj2 dj2Var = new dj2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.S, concat);
            dj2Var.e = str2;
            dj2Var.f = str3;
            return new fj2(new ej2(dj2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((jlc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                llc llcVar = (llc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(llcVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = llcVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                dj2 dj2Var2 = new dj2(str4, llcVar.d, sb2);
                dj2Var2.e = str2;
                dj2Var2.f = str3;
                int i4 = llcVar.i;
                int i5 = llcVar.j;
                dj2Var2.a = i4;
                dj2Var2.b = i5;
                arrayList.add(new ej2(dj2Var2));
                size = i3;
            }
        }
        return new fj2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        llc llcVar;
        TLRPC.Document document;
        t84 t84Var = this.d;
        if (t84Var == null) {
            return null;
        }
        if (!this.g0 && (llcVar = this.Q) != null && (document = llcVar.g) != null) {
            return document;
        }
        t84Var.y1();
        dr4 dr4Var = t84Var.S;
        if (dr4Var == null || dr4Var.p == 0 || (arrayList = this.O) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((jlc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                llc llcVar2 = (llc) obj2;
                if (llcVar2.c == dr4Var.p) {
                    return llcVar2.g;
                }
            }
        }
        return null;
    }

    public final long S() {
        long j = this.i0;
        if (j != -9223372036854775807L) {
            return j;
        }
        t84 t84Var = this.d;
        if (t84Var != null) {
            return t84Var.k();
        }
        return 0L;
    }

    public final int T() {
        if (this.f0 == -1) {
            try {
                if (this.e0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                t84 t84Var = this.d;
                if (t84Var != null) {
                    t84Var.y1();
                    dr4 dr4Var = t84Var.S;
                    if (dr4Var != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            jlc Z = Z(i2);
                            if (!Z.a && dr4Var.A == Z.b && dr4Var.B == Z.c && dr4Var.k == ((int) Math.floor(((llc) Z.d.get(0)).l * 8.0d))) {
                                return i2;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                ve4.g(e, true);
                return -1;
            }
        }
        return this.f0;
    }

    public final long U() {
        long j = this.h0;
        if (j != -9223372036854775807L) {
            return j;
        }
        t84 t84Var = this.d;
        if (t84Var != null) {
            return t84Var.getDuration();
        }
        return 0L;
    }

    public final vdb V(vdb vdbVar) {
        if (vdbVar == null) {
            vdbVar = new vdb();
        }
        try {
            t84 t84Var = this.d;
            t84Var.y1();
            MediaFormat mediaFormat = ((pq6) t84Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    vdbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    vdbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return vdbVar;
    }

    public final jlc W(Boolean bool) {
        jlc jlcVar = null;
        for (int i = 0; i < Y(); i++) {
            jlc Z = Z(i);
            if (Z.a == bool.booleanValue() && (jlcVar == null || jlcVar.b * jlcVar.c < Z.b * Z.c)) {
                jlcVar = Z;
            }
        }
        return jlcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final jlc Z(int i) {
        ArrayList arrayList = this.O;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (jlc) this.O.get(i);
    }

    @Override // hl8
    public final void a(imc imcVar) {
        if (Objects.equals(imcVar, imc.d)) {
            return;
        }
        this.K.onVideoSizeChanged(imcVar.a, imcVar.b, 0, imcVar.c);
    }

    public final boolean c0() {
        if (this.y && this.J) {
            return true;
        }
        t84 t84Var = this.d;
        return t84Var != null && t84Var.s();
    }

    public final Uri d0(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("#EXTM3U\n#EXT-X-VERSION:6\n#EXT-X-INDEPENDENT-SEGMENTS\n\n");
        this.R = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList3 = ((jlc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                llc llcVar = (llc) obj2;
                long j = llcVar.c;
                Uri uri = llcVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(llcVar.e, llcVar.f);
                if (llcVar.f != null) {
                    this.R.add(llcVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(llcVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(llcVar.i);
                    sb2.append("x");
                    sb2.append(llcVar.j);
                    String str2 = llcVar.m;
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
                        op8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (llcVar.b() && llcVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(llcVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(llcVar.a);
                    sb2.append("\"\n");
                    if (llcVar.c()) {
                        sb2.append(llcVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(llcVar.e);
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

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.K4 || ((mlc) objArr[0]) == this || !c0() || this.E) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final ph0 e0(long j, Uri uri, String str) {
        vw6 vw6Var;
        xw6 xw6Var;
        qt3 A;
        qt3 qt3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        qw6 qw6Var = new qw6();
        tw6 tw6Var = new tw6();
        List list = Collections.EMPTY_LIST;
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        vw6 vw6Var2 = new vw6();
        yw6 yw6Var = yw6.d;
        w2f.p(tw6Var.b == null || tw6Var.a != null);
        if (uri != null) {
            uw6 uw6Var = tw6Var.a != null ? new uw6(tw6Var) : null;
            vw6Var = vw6Var2;
            xw6Var = new xw6(uri, null, uw6Var, null, list, null, te9Var, -9223372036854775807L);
        } else {
            vw6Var = vw6Var2;
            xw6Var = null;
        }
        cx6 cx6Var = new cx6("", new sw6(qw6Var), xw6Var, new ww6(vw6Var), kx6.M, yw6Var);
        if (j != 0) {
            h12 h12Var = new h12((Object) this, j, (byte) 14);
            i48 i48Var = new i48((Object) new cd3(), (byte) 21);
            Object obj = new Object();
            rdf rdfVar = new rdf((byte) 17);
            cx6Var.b.getClass();
            cx6Var.b.getClass();
            uw6 uw6Var2 = cx6Var.b.c;
            if (uw6Var2 == null) {
                qt3Var = qt3.u;
            } else {
                synchronized (obj) {
                    A = !uw6Var2.equals(null) ? o17.A(uw6Var2) : null;
                    A.getClass();
                }
                qt3Var = A;
            }
            return new o19(cx6Var, h12Var, i48Var, qt3Var, rdfVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new r37(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final uu2 a;
                    public hd3 b;
                    public mpf c;
                    public final raf f;
                    public final rdf j;
                    public final o17 i = new o17();
                    public final cc3 g = ld3.N;
                    public final xk7 h = new xk7((byte) 17);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new uu2(extendedDefaultDataSourceFactory);
                        byte b = 17;
                        this.f = new raf(b);
                        this.j = new rdf(b);
                    }

                    @Override // r37
                    public final r37 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // r37
                    public final r37 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // r37
                    public final r37 c(mpf mpfVar) {
                        this.c = mpfVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [aj2] */
                    @Override // r37
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final bl5 d(cx6 cx6Var2) {
                        cx6Var2.b.getClass();
                        hd3 hd3Var = this.b;
                        if (hd3Var == null) {
                            hd3Var = new hd3();
                            hd3Var.c = new mpf((byte) 17);
                            hd3Var.b = (byte) 3;
                            this.b = hd3Var;
                        }
                        hd3 hd3Var2 = hd3Var;
                        mpf mpfVar = this.c;
                        if (mpfVar != null) {
                            hd3Var2.c = mpfVar;
                        }
                        hd3Var2.a = this.d;
                        hd3Var2.b = this.e;
                        List list2 = cx6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        raf rafVar = this.f;
                        if (!isEmpty) {
                            rafVar = new aj2((Object) rafVar, (Object) list2, (byte) 29);
                        }
                        qt3 H = this.i.H(cx6Var2);
                        this.g.getClass();
                        uu2 uu2Var = this.a;
                        rdf rdfVar2 = this.j;
                        return new bl5(cx6Var2, uu2Var, hd3Var2, this.h, H, rdfVar2, new ld3(uu2Var, rdfVar2, rafVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.a0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(cx6Var);
        }
        if (!str.equals("dash")) {
            n19 n19Var = this.b0;
            if (n19Var == null) {
                n19Var = new n19(extendedDefaultDataSourceFactory, new cd3());
                this.b0 = n19Var;
            }
            return n19Var.d(cx6Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.Z;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new r37(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final aj2 a;
                public final e93 b;
                public final o17 c;
                public final xk7 d;
                public final rdf e;
                public final short f;
                public final int g;

                {
                    aj2 aj2Var = new aj2(extendedDefaultDataSourceFactory);
                    this.a = aj2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new o17();
                    this.e = new rdf((byte) 17);
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new xk7((byte) 17);
                    ((l41) aj2Var.c).b = true;
                }

                @Override // r37
                public final r37 a() {
                    ((l41) this.a.c).b = true;
                    return this;
                }

                @Override // r37
                public final r37 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // r37
                public final r37 c(mpf mpfVar) {
                    ((l41) this.a.c).c = mpfVar;
                    return this;
                }

                @Override // r37
                public final ph0 d(cx6 cx6Var2) {
                    h38 h38Var;
                    cx6Var2.b.getClass();
                    h38 a83Var = new a83();
                    List list2 = cx6Var2.b.e;
                    if (list2.isEmpty()) {
                        h38Var = a83Var;
                    } else {
                        h38Var = new n17(a83Var, list2, false, (byte) 27);
                    }
                    return new h83(cx6Var2, this.b, h38Var, this.a, this.d, this.c.H(cx6Var2), this.e, this.f, this.g);
                }
            };
            this.Z = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(cx6Var);
    }

    public void f0() {
        this.J = false;
        t84 t84Var = this.d;
        if (t84Var != null) {
            t84Var.V(false);
        }
        t84 t84Var2 = this.e;
        if (t84Var2 != null) {
            t84Var2.V(false);
        }
        if (this.L != null) {
            this.c0.removeCallbacksAndMessages(null);
            this.L.t(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (!this.y || (this.I && this.H)) {
            t84 t84Var = this.d;
            if (t84Var != null) {
                t84Var.V(true);
            }
            t84 t84Var2 = this.e;
            if (t84Var2 != null) {
                t84Var2.V(true);
                return;
            }
            return;
        }
        t84 t84Var3 = this.d;
        if (t84Var3 != null) {
            t84Var3.V(false);
        }
        t84 t84Var4 = this.e;
        if (t84Var4 != null) {
            t84Var4.V(false);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        this.O = null;
        this.P = null;
        this.Q = null;
        this.S = uri;
        this.U = str;
        this.T = null;
        this.V = null;
        boolean z = false;
        this.W = false;
        this.e0 = false;
        this.g0 = false;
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

    public final void j0(ArrayList arrayList, jlc jlcVar) {
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = jlcVar;
        this.Q = null;
        this.S = null;
        this.U = "hls";
        this.T = null;
        this.V = null;
        this.W = false;
        this.e0 = false;
        this.H = false;
        this.y = false;
        this.G = null;
        this.w = true;
        I();
        this.g0 = false;
        this.f0 = (jlcVar == null || (arrayList2 = this.O) == null) ? -1 : arrayList2.indexOf(jlcVar);
        v0(true, jlcVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        em6 em6Var = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.S = uri;
        this.T = uri2;
        this.U = str;
        this.V = str2;
        this.W = true;
        this.g0 = false;
        this.y = true;
        this.I = false;
        this.H = false;
        I();
        em6 em6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            em6 em6Var3 = new em6(e0(0L, uri3, str3));
            if (i == 0) {
                em6Var = em6Var3;
            } else {
                em6Var2 = em6Var3;
            }
        }
        this.d.n1(em6Var, true);
        this.d.a();
        this.e.n1(em6Var2, true);
        this.e.a();
        m0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        m0.remove(Integer.valueOf(this.a));
        t84 t84Var = this.d;
        if (t84Var != null) {
            t84Var.g1();
            this.d = null;
        }
        t84 t84Var2 = this.e;
        if (t84Var2 != null) {
            t84Var2.g1();
            this.e = null;
        }
        if (this.Y) {
            es7.e().n(this, es7.K4);
        }
    }

    @Override // hl8
    public final void m(a8c a8cVar) {
        ze8 ze8Var = this.j0;
        if (ze8Var != null) {
            ol.d3(ze8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // ck
    public final void onRenderedFirstFrame(bk bkVar) {
        this.i0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        klc klcVar = this.K;
        if (klcVar != null) {
            klcVar.onRenderedFirstFrame(bkVar);
        }
    }

    @Override // ck
    public final void onSeekStarted(bk bkVar) {
        klc klcVar = this.K;
        if (klcVar != null) {
            klcVar.onSeekStarted(bkVar);
        }
    }

    public final void p0(long j, boolean z) {
        t84 t84Var = this.d;
        if (t84Var != null) {
            t84Var.p1(z ? l4a.d : l4a.c);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.k0.add(runnable);
            }
            this.d.p1(z ? l4a.d : l4a.c);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.X != z) {
            this.X = z;
            t84 t84Var = this.d;
            if (t84Var != null) {
                t84Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        t84 t84Var = this.d;
        if (t84Var != null) {
            t84Var.R(z ? 0.0f : 1.0f);
        }
        t84 t84Var2 = this.e;
        if (t84Var2 != null) {
            t84Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            t84 t84Var = this.d;
            if (t84Var != null) {
                t84Var.V(false);
            }
            t84 t84Var2 = this.e;
            if (t84Var2 != null) {
                t84Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        t84 t84Var3 = this.d;
        if (t84Var3 != null) {
            t84Var3.V(z);
        }
        t84 t84Var4 = this.e;
        if (t84Var4 != null) {
            t84Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            t84 t84Var = this.d;
            if (t84Var != null) {
                t84Var.c(new uk8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ac A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, jlc jlcVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        x7c x7cVar;
        int i4;
        jlc jlcVar2;
        t84 t84Var = this.d;
        if (t84Var != null) {
            boolean g = t84Var.g();
            long k = this.d.k();
            if (!z) {
                this.i0 = k;
                this.h0 = this.d.getDuration();
            }
            this.P = jlcVar;
            lf3 lf3Var = this.f;
            int i5 = 0;
            if (jlcVar == null) {
                Uri d0 = d0(this.O);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        jlcVar2 = null;
                        break;
                    }
                    jlcVar2 = Z(i6);
                    if (jlcVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (jlcVar2 != null) {
                    ArrayList arrayList = jlcVar2.d;
                    if (arrayList.size() == 1 && ((llc) arrayList.get(0)).b()) {
                        this.g0 = false;
                        this.e0 = true;
                        this.P = jlcVar2;
                        t84 t84Var2 = this.d;
                        llc a = jlcVar2.a();
                        this.Q = a;
                        t84Var2.n1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = g;
                    }
                }
                if (d0 != null) {
                    this.e0 = false;
                    gf3 gf3Var = lf3Var.f;
                    gf3Var.getClass();
                    ff3 ff3Var = new ff3(gf3Var);
                    ff3Var.c();
                    lf3Var.m(new gf3(ff3Var));
                    if (!this.g0) {
                        this.g0 = true;
                        this.Q = null;
                        this.d.n1(e0(0L, d0, "hls"), false);
                    }
                    z2 = g;
                } else {
                    jlc W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.g0 = false;
                    this.P = W;
                    this.e0 = W.a;
                    t84 t84Var3 = this.d;
                    llc a2 = W.a();
                    this.Q = a2;
                    t84Var3.n1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = g;
            } else {
                ArrayList arrayList2 = jlcVar.d;
                this.e0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.O) : null;
                if (d02 == null || arrayList2.size() == 1 || lf3Var.c == null) {
                    z2 = g;
                    this.g0 = false;
                    t84 t84Var4 = this.d;
                    llc a3 = jlcVar.a();
                    this.Q = a3;
                    t84Var4.n1(e0(0L, a3.d, "other"), false);
                    i5 = 1;
                } else {
                    if (this.g0) {
                        i = 0;
                    } else {
                        this.g0 = true;
                        this.Q = null;
                        this.d.n1(e0(0L, d02, "hls"), false);
                        i = 1;
                    }
                    gf3 gf3Var2 = lf3Var.f;
                    gf3Var2.getClass();
                    ff3 ff3Var2 = new ff3(gf3Var2);
                    ff3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        llc llcVar = (llc) arrayList2.get(i7);
                        try {
                            int indexOf = this.R.indexOf(llcVar);
                            jx4 jx4Var = lf3Var.c;
                            int i9 = i5;
                            while (i9 < jx4Var.a) {
                                s7c s7cVar = ((s7c[]) jx4Var.c)[i9];
                                z3 = g;
                                int i10 = 0;
                                while (i10 < s7cVar.a) {
                                    try {
                                        r7c a4 = s7cVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                dr4 dr4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(dr4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    x7cVar = new x7c(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (dr4Var.A == llcVar.i && dr4Var.B == llcVar.j) {
                                                    x7cVar = new x7c(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                ve4.g(e, true);
                                                x7cVar = null;
                                                if (x7cVar != null) {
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
                                        ve4.g(e, true);
                                        x7cVar = null;
                                        if (x7cVar != null) {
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
                        x7cVar = null;
                        if (x7cVar != null) {
                            ff3Var2.H.put(x7cVar.a, x7cVar);
                        }
                        i = i2;
                        i7 = i8;
                        g = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = g;
                    lf3Var.m(new gf3(ff3Var2));
                    i5 = i;
                }
            }
            if (i5 != 0) {
                this.d.a();
                if (!z) {
                    this.d.k1(k);
                    if (z2) {
                        this.d.V(true);
                    }
                }
                ze8 ze8Var = this.j0;
                if (ze8Var != null) {
                    ol.d3(ze8Var);
                }
                m0.add(Integer.valueOf(this.a));
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        t84 t84Var = this.d;
        if (t84Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            t84Var.i0(new n00(i5, 0, i4, 1, false, 0, true), false);
        }
        t84 t84Var2 = this.e;
        if (t84Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            t84Var2.i0(new n00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            t84 t84Var = this.d;
            if (t84Var == null) {
                return;
            }
            t84Var.r1(surface);
        }
    }

    @Override // ck
    public final void y(bk bkVar, int i) {
        if (i == 1) {
            klc klcVar = this.K;
            if (klcVar != null) {
                klcVar.onSeekFinished(bkVar);
            }
            ArrayList arrayList = this.k0;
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
            t84 t84Var = this.d;
            if (t84Var == null) {
                return;
            }
            t84Var.y1();
            t84Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // hl8
    public final void z(d8c d8cVar) {
        ze8 ze8Var = this.j0;
        if (ze8Var != null) {
            ol.d3(ze8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            t84 t84Var = this.d;
            if (t84Var == null) {
                return;
            }
            t84Var.s1(textureView);
        }
    }

    @Override // hl8
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override // hl8
    public final void B(kx6 kx6Var) {
    }

    @Override // hl8
    public final void C(kx6 kx6Var) {
    }

    @Override // hl8
    public final void E(f84 f84Var) {
    }

    @Override // hl8
    public final void G(te9 te9Var) {
    }

    @Override // hl8
    public final void J(uk8 uk8Var) {
    }

    @Override // hl8
    public final void K(fl8 fl8Var) {
    }

    @Override // hl8
    public final void L(ak7 ak7Var) {
    }

    @Override // hl8
    public final void P(boolean z) {
    }

    @Override // hl8
    public final void b(int i) {
    }

    @Override // hl8
    public final void c(gl8 gl8Var) {
    }

    @Override // hl8
    public final void d(boolean z) {
    }

    @Override // hl8
    public final void e(int i) {
    }

    @Override // hl8
    public final void f(int i) {
    }

    @Override // hl8
    public final void g(int i) {
    }

    @Override // ck
    public final void h(gx6 gx6Var) {
    }

    @Override // hl8
    public final void i(boolean z) {
    }

    @Override // ck
    public final void j(ob3 ob3Var) {
    }

    @Override // hl8
    public final void l(n00 n00Var) {
    }

    @Override // hl8
    public final void o(boolean z) {
    }

    @Override // hl8
    public final void q(float f) {
    }

    @Override // ck
    public final void s(imc imcVar) {
    }

    @Override // hl8
    public final void t(int i) {
    }

    @Override // ck
    public final void u(f84 f84Var) {
    }

    @Override // hl8
    public final void v(boolean z) {
    }

    @Override // hl8
    public final void x(m63 m63Var) {
    }

    @Override // hl8
    public final void D(xxb xxbVar, int i) {
    }

    @Override // hl8
    public final void M(int i, int i2) {
    }

    @Override // ck
    public final void k(t84 t84Var, n17 n17Var) {
    }

    @Override // hl8
    public final void p(int i, boolean z) {
    }

    @Override // hl8
    public final void r(int i, cx6 cx6Var) {
    }

    @Override // ck
    public final void w(bk bkVar, gx6 gx6Var) {
    }

    @Override // hl8
    public final void A(int i, il8 il8Var, il8 il8Var2) {
    }

    @Override // ck
    public final void n(bk bkVar, int i, long j) {
    }

    public mlc() {
        this(true, false);
    }
}
