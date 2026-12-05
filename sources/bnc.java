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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class bnc implements om8, smc, dk, nt7 {
    public static int l0;
    public static final HashSet m0 = new HashSet();
    public static HashMap n0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public zmc K;
    public vmc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public ymc P;
    public anc Q;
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
    public wq3 b;
    public u29 b0;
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
    public hg8 j0;
    public final ArrayList k0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public bnc(boolean z, boolean z2) {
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
        lf3 lf3Var = new lf3(a.b, new lif((byte) 13));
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
            rt7.e().a(this, rt7.M4);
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
                        ef4.g(e, true);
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
            if (!kh7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && hr6.i(codecInfoAt, concat)) {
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

    public static anc O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ymc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                anc ancVar = (anc) obj2;
                if (ancVar.b()) {
                    return ancVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        ymc ymcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!kh7.s1(i).n4.d3.f && arrayList != null) {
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
                    ef4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    anc d = anc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            anc ancVar = (anc) arrayList3.get(i5);
            String str2 = ancVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(ancVar.m) && !"hevc".equals(ancVar.m) && !"h265".equals(ancVar.m) && !"vp9".equals(ancVar.m)) || C0(ancVar.m))) {
                arrayList4.add(ancVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((anc) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            anc ancVar2 = (anc) obj;
            if (ancVar2.b) {
                arrayList6.add(new ymc(ancVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        ymcVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    ymcVar = (ymc) obj2;
                    if (!ymcVar.a && ymcVar.b == ancVar2.i && ymcVar.c == ancVar2.j) {
                        break;
                    }
                }
                if (ymcVar == null || tla.M0) {
                    arrayList6.add(new ymc(ancVar2));
                } else {
                    ymcVar.d.add(ancVar2);
                }
            }
        }
        return arrayList6;
    }

    public static anc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((ymc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                anc ancVar = (anc) obj2;
                if (ancVar.b && ancVar.b()) {
                    return ancVar;
                }
            }
        }
        int size3 = arrayList.size();
        anc ancVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((ymc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                anc ancVar3 = (anc) obj4;
                if (!ancVar3.b && C0(ancVar3.m) && (ancVar2 == null || (i = ancVar3.i * ancVar3.j) > (i2 = ancVar2.i * ancVar2.j) || (i == i2 && ancVar3.l < ancVar2.l))) {
                    ancVar2 = ancVar3;
                }
            }
        }
        if (ancVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((ymc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    anc ancVar4 = (anc) obj6;
                    if (ancVar2 == null || ancVar2.i * ancVar2.j > ancVar4.i * ancVar4.j || ancVar4.l < ancVar2.l) {
                        ancVar2 = ancVar4;
                    }
                }
            }
        }
        return ancVar2;
    }

    public static anc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ymc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                anc ancVar = (anc) obj2;
                if (ancVar.b()) {
                    return ancVar;
                }
            }
        }
        int size3 = arrayList.size();
        anc ancVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((ymc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                anc ancVar3 = (anc) obj4;
                if (!ancVar3.b && (ancVar2 == null || ancVar2.i * ancVar2.j > ancVar3.i * ancVar3.j || ancVar3.l < ancVar2.l)) {
                    if (ancVar3.i <= 900 && ancVar3.j <= 900) {
                        ancVar2 = ancVar3;
                    }
                }
            }
        }
        if (ancVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((ymc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    anc ancVar4 = (anc) obj6;
                    if (ancVar2 == null || ancVar2.i * ancVar2.j > ancVar4.i * ancVar4.j || ancVar4.l < ancVar2.l) {
                        ancVar2 = ancVar4;
                    }
                }
            }
        }
        return ancVar2;
    }

    public static void m0(e97 e97Var, boolean z) {
        if (e97Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(e97.B0(e97Var.k) + "_" + e97Var.f1() + "loop", z).apply();
    }

    public static void n0(ymc ymcVar, e97 e97Var) {
        if (e97Var == null) {
            return;
        }
        long B0 = e97.B0(e97Var.k);
        int f1 = e97Var.f1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (ymcVar == null) {
            edit.remove(B0 + "_" + f1 + "q2");
        } else {
            String str = B0 + "_" + f1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(ymcVar.b);
            sb.append("x");
            sb.append(ymcVar.c);
            sb.append(ymcVar.a ? "s" : "");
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

    public final void B0(wq3 wq3Var) {
        this.b = wq3Var;
        t84 t84Var = this.d;
        if (wq3Var != null) {
            t84Var.s0 = new fg2(wq3Var, (byte) 7);
        } else {
            t84Var.s0 = null;
        }
    }

    @Override // om8
    public final void F(f84 f84Var) {
        pl.e3(new umc(this, f84Var, (byte) 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // om8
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
                rt7.e().k(rt7.M4, this);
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
            vmc vmcVar = this.L;
            if (vmcVar != null) {
                vmcVar.v(false, null);
            }
        }
    }

    public final void I() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(vm8.c.a, 144179200);
        ag0 ag0Var = new ag0();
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
        de3 de3Var = new de3(ag0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 2;
        if (this.d == null) {
            ne3 wmcVar = this.L != null ? new wmc(this, a.b) : new ne3(a.b);
            wmcVar.c = true;
            g84 g84Var = new g84(a.b);
            q4f.p(!g84Var.A);
            g84Var.c = new ge3(wmcVar, (byte) 3);
            lf3 lf3Var = this.f;
            q4f.p(!g84Var.A);
            lf3Var.getClass();
            g84Var.e = new ge3(lf3Var, b);
            g84Var.b(de3Var);
            q4f.p(!g84Var.A);
            g84Var.C = false;
            t84 a = g84Var.a();
            this.d = a;
            a.i0(new o00(3, 0, 1, 1, false, 0, true), false);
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
            q4f.p(!g84Var2.A);
            lf3Var2.getClass();
            g84Var2.e = new ge3(lf3Var2, b);
            g84Var2.b(de3Var);
            q4f.p(!g84Var2.A);
            g84Var2.C = false;
            t84 a2 = g84Var2.a();
            this.e = a2;
            a2.i0(new o00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new z30(this, (byte) 4));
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
            ArrayList arrayList3 = ((ymc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                anc ancVar = (anc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(ancVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = ancVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                dj2 dj2Var2 = new dj2(str4, ancVar.d, sb2);
                dj2Var2.e = str2;
                dj2Var2.f = str3;
                int i4 = ancVar.i;
                int i5 = ancVar.j;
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
        anc ancVar;
        TLRPC.Document document;
        t84 t84Var = this.d;
        if (t84Var == null) {
            return null;
        }
        if (!this.g0 && (ancVar = this.Q) != null && (document = ancVar.g) != null) {
            return document;
        }
        t84Var.y1();
        mr4 mr4Var = t84Var.S;
        if (mr4Var == null || mr4Var.p == 0 || (arrayList = this.O) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ymc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                anc ancVar2 = (anc) obj2;
                if (ancVar2.c == mr4Var.p) {
                    return ancVar2.g;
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
                    mr4 mr4Var = t84Var.S;
                    if (mr4Var != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            ymc Z = Z(i2);
                            if (!Z.a && mr4Var.A == Z.b && mr4Var.B == Z.c && mr4Var.k == ((int) Math.floor(((anc) Z.d.get(0)).l * 8.0d))) {
                                return i2;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                ef4.g(e, true);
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

    public final kfb V(kfb kfbVar) {
        if (kfbVar == null) {
            kfbVar = new kfb();
        }
        try {
            t84 t84Var = this.d;
            t84Var.y1();
            MediaFormat mediaFormat = ((br6) t84Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    kfbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    kfbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return kfbVar;
    }

    public final ymc W(Boolean bool) {
        ymc ymcVar = null;
        for (int i = 0; i < Y(); i++) {
            ymc Z = Z(i);
            if (Z.a == bool.booleanValue() && (ymcVar == null || ymcVar.b * ymcVar.c < Z.b * Z.c)) {
                ymcVar = Z;
            }
        }
        return ymcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final ymc Z(int i) {
        ArrayList arrayList = this.O;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (ymc) this.O.get(i);
    }

    @Override // om8
    public final void b(ync yncVar) {
        if (Objects.equals(yncVar, ync.d)) {
            return;
        }
        this.K.onVideoSizeChanged(yncVar.a, yncVar.b, 0, yncVar.c);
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
            ArrayList arrayList3 = ((ymc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                anc ancVar = (anc) obj2;
                long j = ancVar.c;
                Uri uri = ancVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(ancVar.e, ancVar.f);
                if (ancVar.f != null) {
                    this.R.add(ancVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(ancVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(ancVar.i);
                    sb2.append("x");
                    sb2.append(ancVar.j);
                    String str2 = ancVar.m;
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
                        xq8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (ancVar.b() && ancVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(ancVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(ancVar.a);
                    sb2.append("\"\n");
                    if (ancVar.c()) {
                        sb2.append(ancVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(ancVar.e);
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rt7.M4 || ((bnc) objArr[0]) == this || !c0() || this.E) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final qh0 e0(long j, Uri uri, String str) {
        gx6 gx6Var;
        ix6 ix6Var;
        st3 A;
        st3 st3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        bx6 bx6Var = new bx6();
        ex6 ex6Var = new ex6();
        List list = Collections.EMPTY_LIST;
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        gx6 gx6Var2 = new gx6();
        jx6 jx6Var = jx6.d;
        q4f.p(ex6Var.b == null || ex6Var.a != null);
        if (uri != null) {
            fx6 fx6Var = ex6Var.a != null ? new fx6(ex6Var) : null;
            gx6Var = gx6Var2;
            ix6Var = new ix6(uri, null, fx6Var, null, list, null, yf9Var, -9223372036854775807L);
        } else {
            gx6Var = gx6Var2;
            ix6Var = null;
        }
        nx6 nx6Var = new nx6("", new dx6(bx6Var), ix6Var, new hx6(gx6Var), vx6.M, jx6Var);
        if (j != 0) {
            h12 h12Var = new h12((Object) this, j, (byte) 15);
            r58 r58Var = new r58((Object) new cd3(), (byte) 21);
            Object obj = new Object();
            fff fffVar = new fff((byte) 17);
            nx6Var.b.getClass();
            nx6Var.b.getClass();
            fx6 fx6Var2 = nx6Var.b.c;
            if (fx6Var2 == null) {
                st3Var = st3.u;
            } else {
                synchronized (obj) {
                    A = !fx6Var2.equals(null) ? z17.A(fx6Var2) : null;
                    A.getClass();
                }
                st3Var = A;
            }
            return new v29(nx6Var, h12Var, r58Var, st3Var, fffVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new c47(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final p35 a;
                    public hd3 b;
                    public arf c;
                    public final fcf f;
                    public final fff j;
                    public final z17 i = new z17();
                    public final cc3 g = ld3.N;
                    public final il7 h = new il7((byte) 17);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new p35(extendedDefaultDataSourceFactory);
                        byte b = 17;
                        this.f = new fcf(b);
                        this.j = new fff(b);
                    }

                    @Override // c47
                    public final c47 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // c47
                    public final c47 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // c47
                    public final c47 c(arf arfVar) {
                        this.c = arfVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [aj2] */
                    @Override // c47
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final jl5 d(nx6 nx6Var2) {
                        nx6Var2.b.getClass();
                        hd3 hd3Var = this.b;
                        if (hd3Var == null) {
                            hd3Var = new hd3();
                            hd3Var.c = new arf((byte) 17);
                            hd3Var.b = (byte) 3;
                            this.b = hd3Var;
                        }
                        hd3 hd3Var2 = hd3Var;
                        arf arfVar = this.c;
                        if (arfVar != null) {
                            hd3Var2.c = arfVar;
                        }
                        hd3Var2.a = this.d;
                        hd3Var2.b = this.e;
                        List list2 = nx6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        fcf fcfVar = this.f;
                        if (!isEmpty) {
                            fcfVar = new aj2((Object) fcfVar, (Object) list2, (byte) 29);
                        }
                        st3 H = this.i.H(nx6Var2);
                        this.g.getClass();
                        p35 p35Var = this.a;
                        fff fffVar2 = this.j;
                        return new jl5(nx6Var2, p35Var, hd3Var2, this.h, H, fffVar2, new ld3(p35Var, fffVar2, fcfVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.a0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(nx6Var);
        }
        if (!str.equals("dash")) {
            u29 u29Var = this.b0;
            if (u29Var == null) {
                u29Var = new u29(extendedDefaultDataSourceFactory, new cd3());
                this.b0 = u29Var;
            }
            return u29Var.d(nx6Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.Z;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new c47(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final aj2 a;
                public final e93 b;
                public final z17 c;
                public final il7 d;
                public final fff e;
                public final short f;
                public final int g;

                {
                    aj2 aj2Var = new aj2(extendedDefaultDataSourceFactory);
                    this.a = aj2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new z17();
                    this.e = new fff((byte) 17);
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new il7((byte) 17);
                    ((m41) aj2Var.c).b = true;
                }

                @Override // c47
                public final c47 a() {
                    ((m41) this.a.c).b = true;
                    return this;
                }

                @Override // c47
                public final c47 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // c47
                public final c47 c(arf arfVar) {
                    ((m41) this.a.c).c = arfVar;
                    return this;
                }

                @Override // c47
                public final qh0 d(nx6 nx6Var2) {
                    p48 p48Var;
                    nx6Var2.b.getClass();
                    p48 a83Var = new a83();
                    List list2 = nx6Var2.b.e;
                    if (list2.isEmpty()) {
                        p48Var = a83Var;
                    } else {
                        p48Var = new y17(a83Var, list2, false, (byte) 27);
                    }
                    return new h83(nx6Var2, this.b, p48Var, this.a, this.d, this.c.H(nx6Var2), this.e, this.f, this.g);
                }
            };
            this.Z = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(nx6Var);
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
            this.L.v(false, null);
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

    public final void j0(ArrayList arrayList, ymc ymcVar) {
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = ymcVar;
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
        this.f0 = (ymcVar == null || (arrayList2 = this.O) == null) ? -1 : arrayList2.indexOf(ymcVar);
        v0(true, ymcVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        pm6 pm6Var = null;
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
        pm6 pm6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            pm6 pm6Var3 = new pm6(e0(0L, uri3, str3));
            if (i == 0) {
                pm6Var = pm6Var3;
            } else {
                pm6Var2 = pm6Var3;
            }
        }
        this.d.n1(pm6Var, true);
        this.d.a();
        this.e.n1(pm6Var2, true);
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
            rt7.e().n(this, rt7.M4);
        }
    }

    @Override // om8
    public final void m(o9c o9cVar) {
        hg8 hg8Var = this.j0;
        if (hg8Var != null) {
            pl.e3(hg8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // dk
    public final void onRenderedFirstFrame(ck ckVar) {
        this.i0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        zmc zmcVar = this.K;
        if (zmcVar != null) {
            zmcVar.onRenderedFirstFrame(ckVar);
        }
    }

    @Override // dk
    public final void onSeekStarted(ck ckVar) {
        zmc zmcVar = this.K;
        if (zmcVar != null) {
            zmcVar.onSeekStarted(ckVar);
        }
    }

    public final void p0(long j, boolean z) {
        t84 t84Var = this.d;
        if (t84Var != null) {
            t84Var.p1(z ? t5a.d : t5a.c);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.k0.add(runnable);
            }
            this.d.p1(z ? t5a.d : t5a.c);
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
                t84Var.c(new bm8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ac A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, ymc ymcVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        l9c l9cVar;
        int i4;
        ymc ymcVar2;
        t84 t84Var = this.d;
        if (t84Var != null) {
            boolean g = t84Var.g();
            long k = this.d.k();
            if (!z) {
                this.i0 = k;
                this.h0 = this.d.getDuration();
            }
            this.P = ymcVar;
            lf3 lf3Var = this.f;
            int i5 = 0;
            if (ymcVar == null) {
                Uri d0 = d0(this.O);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        ymcVar2 = null;
                        break;
                    }
                    ymcVar2 = Z(i6);
                    if (ymcVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (ymcVar2 != null) {
                    ArrayList arrayList = ymcVar2.d;
                    if (arrayList.size() == 1 && ((anc) arrayList.get(0)).b()) {
                        this.g0 = false;
                        this.e0 = true;
                        this.P = ymcVar2;
                        t84 t84Var2 = this.d;
                        anc a = ymcVar2.a();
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
                    ymc W = W(Boolean.TRUE);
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
                    anc a2 = W.a();
                    this.Q = a2;
                    t84Var3.n1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = g;
            } else {
                ArrayList arrayList2 = ymcVar.d;
                this.e0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.O) : null;
                if (d02 == null || arrayList2.size() == 1 || lf3Var.c == null) {
                    z2 = g;
                    this.g0 = false;
                    t84 t84Var4 = this.d;
                    anc a3 = ymcVar.a();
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
                        anc ancVar = (anc) arrayList2.get(i7);
                        try {
                            int indexOf = this.R.indexOf(ancVar);
                            sx4 sx4Var = lf3Var.c;
                            int i9 = i5;
                            while (i9 < sx4Var.a) {
                                g9c g9cVar = ((g9c[]) sx4Var.c)[i9];
                                z3 = g;
                                int i10 = 0;
                                while (i10 < g9cVar.a) {
                                    try {
                                        f9c a4 = g9cVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                mr4 mr4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(mr4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    l9cVar = new l9c(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (mr4Var.A == ancVar.i && mr4Var.B == ancVar.j) {
                                                    l9cVar = new l9c(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                ef4.g(e, true);
                                                l9cVar = null;
                                                if (l9cVar != null) {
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
                                        ef4.g(e, true);
                                        l9cVar = null;
                                        if (l9cVar != null) {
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
                        l9cVar = null;
                        if (l9cVar != null) {
                            ff3Var2.H.put(l9cVar.a, l9cVar);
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
                hg8 hg8Var = this.j0;
                if (hg8Var != null) {
                    pl.e3(hg8Var);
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
            t84Var.i0(new o00(i5, 0, i4, 1, false, 0, true), false);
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
            t84Var2.i0(new o00(i2, 0, i3, 1, false, 0, true), true);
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

    @Override // dk
    public final void y(ck ckVar, int i) {
        if (i == 1) {
            zmc zmcVar = this.K;
            if (zmcVar != null) {
                zmcVar.onSeekFinished(ckVar);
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

    @Override // om8
    public final void z(r9c r9cVar) {
        hg8 hg8Var = this.j0;
        if (hg8Var != null) {
            pl.e3(hg8Var);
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

    @Override // om8
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override // om8
    public final void B(vx6 vx6Var) {
    }

    @Override // om8
    public final void C(vx6 vx6Var) {
    }

    @Override // om8
    public final void E(f84 f84Var) {
    }

    @Override // om8
    public final void G(yf9 yf9Var) {
    }

    @Override // om8
    public final void J(bm8 bm8Var) {
    }

    @Override // om8
    public final void K(mm8 mm8Var) {
    }

    @Override // om8
    public final void L(lk7 lk7Var) {
    }

    @Override // om8
    public final void P(boolean z) {
    }

    @Override // dk
    public final void a(rx6 rx6Var) {
    }

    @Override // om8
    public final void c(int i) {
    }

    @Override // om8
    public final void d(nm8 nm8Var) {
    }

    @Override // om8
    public final void e(int i) {
    }

    @Override // om8
    public final void f(boolean z) {
    }

    @Override // om8
    public final void g(int i) {
    }

    @Override // om8
    public final void h(int i) {
    }

    @Override // om8
    public final void i(boolean z) {
    }

    @Override // dk
    public final void j(ob3 ob3Var) {
    }

    @Override // om8
    public final void l(o00 o00Var) {
    }

    @Override // om8
    public final void o(boolean z) {
    }

    @Override // om8
    public final void q(float f) {
    }

    @Override // dk
    public final void s(ync yncVar) {
    }

    @Override // om8
    public final void t(int i) {
    }

    @Override // dk
    public final void u(f84 f84Var) {
    }

    @Override // om8
    public final void v(boolean z) {
    }

    @Override // om8
    public final void x(m63 m63Var) {
    }

    @Override // om8
    public final void D(nzb nzbVar, int i) {
    }

    @Override // om8
    public final void M(int i, int i2) {
    }

    @Override // dk
    public final void k(t84 t84Var, y17 y17Var) {
    }

    @Override // om8
    public final void p(int i, boolean z) {
    }

    @Override // om8
    public final void r(int i, nx6 nx6Var) {
    }

    @Override // dk
    public final void w(ck ckVar, rx6 rx6Var) {
    }

    @Override // om8
    public final void A(int i, pm8 pm8Var, pm8 pm8Var2) {
    }

    @Override // dk
    public final void n(ck ckVar, int i, long j) {
    }

    public bnc() {
        this(true, false);
    }
}
