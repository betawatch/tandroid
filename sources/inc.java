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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class inc implements vm8, zmc, jk, ut7 {
    public static int l0;
    public static final HashSet m0 = new HashSet();
    public static HashMap n0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public gnc K;
    public cnc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public fnc P;
    public hnc Q;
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
    public br3 b;
    public d39 b0;
    public boolean c;
    public final Handler c0;
    public x84 d;
    public final boolean d0;
    public x84 e;
    public boolean e0;
    public final rf3 f;
    public int f0;
    public boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public long i0;
    public og8 j0;
    public final ArrayList k0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public inc(boolean z, boolean z2) {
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
        rf3 rf3Var = new rf3(a.b, new rif((byte) 13));
        this.f = rf3Var;
        if (z2) {
            mf3 mf3Var = rf3Var.f;
            mf3Var.getClass();
            lf3 lf3Var = new lf3(mf3Var);
            lf3Var.I.add(1);
            rf3Var.m(new mf3(lf3Var));
        }
        this.M = 1;
        this.Y = z;
        if (z) {
            yt7.e().a(this, yt7.M4);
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
                        if4.g(e, true);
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
            if (!qh7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && nr6.i(codecInfoAt, concat)) {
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

    public static hnc O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((fnc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                hnc hncVar = (hnc) obj2;
                if (hncVar.b()) {
                    return hncVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        fnc fncVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!qh7.s1(i).n4.d3.f && arrayList != null) {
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
                    if4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    hnc d = hnc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                if4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            hnc hncVar = (hnc) arrayList3.get(i5);
            String str2 = hncVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(hncVar.m) && !"hevc".equals(hncVar.m) && !"h265".equals(hncVar.m) && !"vp9".equals(hncVar.m)) || C0(hncVar.m))) {
                arrayList4.add(hncVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((hnc) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            hnc hncVar2 = (hnc) obj;
            if (hncVar2.b) {
                arrayList6.add(new fnc(hncVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        fncVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    fncVar = (fnc) obj2;
                    if (!fncVar.a && fncVar.b == hncVar2.i && fncVar.c == hncVar2.j) {
                        break;
                    }
                }
                if (fncVar == null || fma.M0) {
                    arrayList6.add(new fnc(hncVar2));
                } else {
                    fncVar.d.add(hncVar2);
                }
            }
        }
        return arrayList6;
    }

    public static hnc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((fnc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                hnc hncVar = (hnc) obj2;
                if (hncVar.b && hncVar.b()) {
                    return hncVar;
                }
            }
        }
        int size3 = arrayList.size();
        hnc hncVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((fnc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                hnc hncVar3 = (hnc) obj4;
                if (!hncVar3.b && C0(hncVar3.m) && (hncVar2 == null || (i = hncVar3.i * hncVar3.j) > (i2 = hncVar2.i * hncVar2.j) || (i == i2 && hncVar3.l < hncVar2.l))) {
                    hncVar2 = hncVar3;
                }
            }
        }
        if (hncVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((fnc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    hnc hncVar4 = (hnc) obj6;
                    if (hncVar2 == null || hncVar2.i * hncVar2.j > hncVar4.i * hncVar4.j || hncVar4.l < hncVar2.l) {
                        hncVar2 = hncVar4;
                    }
                }
            }
        }
        return hncVar2;
    }

    public static hnc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((fnc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                hnc hncVar = (hnc) obj2;
                if (hncVar.b()) {
                    return hncVar;
                }
            }
        }
        int size3 = arrayList.size();
        hnc hncVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((fnc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                hnc hncVar3 = (hnc) obj4;
                if (!hncVar3.b && (hncVar2 == null || hncVar2.i * hncVar2.j > hncVar3.i * hncVar3.j || hncVar3.l < hncVar2.l)) {
                    if (hncVar3.i <= 900 && hncVar3.j <= 900) {
                        hncVar2 = hncVar3;
                    }
                }
            }
        }
        if (hncVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((fnc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    hnc hncVar4 = (hnc) obj6;
                    if (hncVar2 == null || hncVar2.i * hncVar2.j > hncVar4.i * hncVar4.j || hncVar4.l < hncVar2.l) {
                        hncVar2 = hncVar4;
                    }
                }
            }
        }
        return hncVar2;
    }

    public static void m0(k97 k97Var, boolean z) {
        if (k97Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(k97.B0(k97Var.k) + "_" + k97Var.f1() + "loop", z).apply();
    }

    public static void n0(fnc fncVar, k97 k97Var) {
        if (k97Var == null) {
            return;
        }
        long B0 = k97.B0(k97Var.k);
        int f1 = k97Var.f1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (fncVar == null) {
            edit.remove(B0 + "_" + f1 + "q2");
        } else {
            String str = B0 + "_" + f1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(fncVar.b);
            sb.append("x");
            sb.append(fncVar.c);
            sb.append(fncVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    public final void A0(float f) {
        x84 x84Var = this.d;
        if (x84Var != null) {
            x84Var.R(f);
        }
        x84 x84Var2 = this.e;
        if (x84Var2 != null) {
            x84Var2.R(f);
        }
    }

    public final void B0(br3 br3Var) {
        this.b = br3Var;
        x84 x84Var = this.d;
        if (br3Var != null) {
            x84Var.s0 = new kg2(br3Var, (byte) 7);
        } else {
            x84Var.s0 = null;
        }
    }

    @Override // vm8
    public final void F(j84 j84Var) {
        ul.e3(new bnc(this, j84Var, (byte) 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // vm8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, boolean z) {
        x84 x84Var = this.d;
        if (x84Var != null) {
            boolean s = x84Var.s();
            int h = this.d.h();
            if (this.N != s || this.M != h) {
                this.K.onStateChanged(s, h);
                this.N = s;
                this.M = h;
            }
        }
        if (z && i == 3) {
            x84 x84Var2 = this.d;
            if (x84Var2 != null) {
                x84Var2.y1();
            }
            if (this.Y) {
                yt7.e().k(yt7.M4, this);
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
            cnc cncVar = this.L;
            if (cncVar != null) {
                cncVar.s(false, null);
            }
        }
    }

    public final void I() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(cn8.c.a, 144179200);
        fg0 fg0Var = new fg0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        je3.a(i2, 0, "bufferForPlaybackMs", "0");
        je3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        je3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        je3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        je3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        je3.a(0, 0, "backBufferDurationMs", "0");
        je3 je3Var = new je3(fg0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 2;
        if (this.d == null) {
            te3 dncVar = this.L != null ? new dnc(this, a.b) : new te3(a.b);
            dncVar.c = true;
            k84 k84Var = new k84(a.b);
            u4f.p(!k84Var.A);
            k84Var.c = new me3(dncVar, (byte) 3);
            rf3 rf3Var = this.f;
            u4f.p(!k84Var.A);
            rf3Var.getClass();
            k84Var.e = new me3(rf3Var, b);
            k84Var.b(je3Var);
            u4f.p(!k84Var.A);
            k84Var.C = false;
            x84 a = k84Var.a();
            this.d = a;
            a.i0(new t00(3, 0, 1, 1, false, 0, true), false);
            ic3 ic3Var = this.d.s;
            ic3Var.getClass();
            ic3Var.f.a(this);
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
                        x84 x84Var = this.d;
                        x84Var.y1();
                        x84Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.X ? 2 : 0);
        }
        if (this.y && this.e == null) {
            k84 k84Var2 = new k84(a.b);
            rf3 rf3Var2 = this.f;
            u4f.p(!k84Var2.A);
            rf3Var2.getClass();
            k84Var2.e = new me3(rf3Var2, b);
            k84Var2.b(je3Var);
            u4f.p(!k84Var2.A);
            k84Var2.C = false;
            x84 a2 = k84Var2.a();
            this.e = a2;
            a2.i0(new t00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new e40(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        x84 x84Var = this.d;
        if (x84Var != null) {
            return this.w ? x84Var.b0() : x84Var.getDuration();
        }
        return 0L;
    }

    public final kj2 Q(String str, String str2, String str3) {
        if (this.O == null) {
            if (this.S == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.S.getQueryParameter("mime");
            ij2 ij2Var = new ij2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.S, concat);
            ij2Var.e = str2;
            ij2Var.f = str3;
            return new kj2(new jj2(ij2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((fnc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                hnc hncVar = (hnc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(hncVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = hncVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                ij2 ij2Var2 = new ij2(str4, hncVar.d, sb2);
                ij2Var2.e = str2;
                ij2Var2.f = str3;
                int i4 = hncVar.i;
                int i5 = hncVar.j;
                ij2Var2.a = i4;
                ij2Var2.b = i5;
                arrayList.add(new jj2(ij2Var2));
                size = i3;
            }
        }
        return new kj2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        hnc hncVar;
        TLRPC.Document document;
        x84 x84Var = this.d;
        if (x84Var == null) {
            return null;
        }
        if (!this.g0 && (hncVar = this.Q) != null && (document = hncVar.g) != null) {
            return document;
        }
        x84Var.y1();
        or4 or4Var = x84Var.S;
        if (or4Var == null || or4Var.p == 0 || (arrayList = this.O) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((fnc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                hnc hncVar2 = (hnc) obj2;
                if (hncVar2.c == or4Var.p) {
                    return hncVar2.g;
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
        x84 x84Var = this.d;
        if (x84Var != null) {
            return x84Var.k();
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
                x84 x84Var = this.d;
                if (x84Var != null) {
                    x84Var.y1();
                    or4 or4Var = x84Var.S;
                    if (or4Var != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            fnc Z = Z(i2);
                            if (!Z.a && or4Var.A == Z.b && or4Var.B == Z.c && or4Var.k == ((int) Math.floor(((hnc) Z.d.get(0)).l * 8.0d))) {
                                return i2;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                if4.g(e, true);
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
        x84 x84Var = this.d;
        if (x84Var != null) {
            return x84Var.getDuration();
        }
        return 0L;
    }

    public final tfb V(tfb tfbVar) {
        if (tfbVar == null) {
            tfbVar = new tfb();
        }
        try {
            x84 x84Var = this.d;
            x84Var.y1();
            MediaFormat mediaFormat = ((hr6) x84Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    tfbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    tfbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return tfbVar;
    }

    public final fnc W(Boolean bool) {
        fnc fncVar = null;
        for (int i = 0; i < Y(); i++) {
            fnc Z = Z(i);
            if (Z.a == bool.booleanValue() && (fncVar == null || fncVar.b * fncVar.c < Z.b * Z.c)) {
                fncVar = Z;
            }
        }
        return fncVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final fnc Z(int i) {
        ArrayList arrayList = this.O;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (fnc) this.O.get(i);
    }

    @Override // vm8
    public final void b(foc focVar) {
        if (Objects.equals(focVar, foc.d)) {
            return;
        }
        this.K.onVideoSizeChanged(focVar.a, focVar.b, 0, focVar.c);
    }

    public final boolean c0() {
        if (this.y && this.J) {
            return true;
        }
        x84 x84Var = this.d;
        return x84Var != null && x84Var.s();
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
            ArrayList arrayList3 = ((fnc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                hnc hncVar = (hnc) obj2;
                long j = hncVar.c;
                Uri uri = hncVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(hncVar.e, hncVar.f);
                if (hncVar.f != null) {
                    this.R.add(hncVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(hncVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(hncVar.i);
                    sb2.append("x");
                    sb2.append(hncVar.j);
                    String str2 = hncVar.m;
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
                        er8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (hncVar.b() && hncVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(hncVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(hncVar.a);
                    sb2.append("\"\n");
                    if (hncVar.c()) {
                        sb2.append(hncVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(hncVar.e);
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

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yt7.M4 || ((inc) objArr[0]) == this || !c0() || this.E) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final uh0 e0(long j, Uri uri, String str) {
        mx6 mx6Var;
        ox6 ox6Var;
        wt3 y;
        wt3 wt3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        hx6 hx6Var = new hx6();
        kx6 kx6Var = new kx6();
        List list = Collections.EMPTY_LIST;
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        mx6 mx6Var2 = new mx6();
        px6 px6Var = px6.d;
        u4f.p(kx6Var.b == null || kx6Var.a != null);
        if (uri != null) {
            lx6 lx6Var = kx6Var.a != null ? new lx6(kx6Var) : null;
            mx6Var = mx6Var2;
            ox6Var = new ox6(uri, null, lx6Var, null, list, null, ig9Var, -9223372036854775807L);
        } else {
            mx6Var = mx6Var2;
            ox6Var = null;
        }
        tx6 tx6Var = new tx6("", new jx6(hx6Var), ox6Var, new nx6(mx6Var), by6.M, px6Var);
        if (j != 0) {
            m12 m12Var = new m12((Object) this, j, (byte) 15);
            z58 z58Var = new z58((Object) new id3(), (byte) 21);
            Object obj = new Object();
            lff lffVar = new lff((byte) 17);
            tx6Var.b.getClass();
            tx6Var.b.getClass();
            lx6 lx6Var2 = tx6Var.b.c;
            if (lx6Var2 == null) {
                wt3Var = wt3.u;
            } else {
                synchronized (obj) {
                    y = !lx6Var2.equals(null) ? f27.y(lx6Var2) : null;
                    y.getClass();
                }
                wt3Var = y;
            }
            return new e39(tx6Var, m12Var, z58Var, wt3Var, lffVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new i47(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final bu9 a;
                    public nd3 b;
                    public grf c;
                    public final lcf f;
                    public final lff j;
                    public final f27 i = new f27();
                    public final hc3 g = rd3.N;
                    public final ol7 h = new ol7((byte) 17);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new bu9((Object) extendedDefaultDataSourceFactory, (byte) 21);
                        byte b = 17;
                        this.f = new lcf(b);
                        this.j = new lff(b);
                    }

                    @Override // i47
                    public final i47 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // i47
                    public final i47 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // i47
                    public final i47 c(grf grfVar) {
                        this.c = grfVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [fj2] */
                    @Override // i47
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final pl5 d(tx6 tx6Var2) {
                        tx6Var2.b.getClass();
                        nd3 nd3Var = this.b;
                        if (nd3Var == null) {
                            nd3Var = new nd3();
                            nd3Var.c = new grf((byte) 17);
                            nd3Var.b = (byte) 3;
                            this.b = nd3Var;
                        }
                        nd3 nd3Var2 = nd3Var;
                        grf grfVar = this.c;
                        if (grfVar != null) {
                            nd3Var2.c = grfVar;
                        }
                        nd3Var2.a = this.d;
                        nd3Var2.b = this.e;
                        List list2 = tx6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        lcf lcfVar = this.f;
                        if (!isEmpty) {
                            lcfVar = new fj2((Object) lcfVar, (Object) list2, (byte) 28);
                        }
                        wt3 H = this.i.H(tx6Var2);
                        this.g.getClass();
                        bu9 bu9Var = this.a;
                        lff lffVar2 = this.j;
                        return new pl5(tx6Var2, bu9Var, nd3Var2, this.h, H, lffVar2, new rd3(bu9Var, lffVar2, lcfVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.a0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(tx6Var);
        }
        if (!str.equals("dash")) {
            d39 d39Var = this.b0;
            if (d39Var == null) {
                d39Var = new d39(extendedDefaultDataSourceFactory, new id3());
                this.b0 = d39Var;
            }
            return d39Var.d(tx6Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.Z;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new i47(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final fj2 a;
                public final j93 b;
                public final f27 c;
                public final ol7 d;
                public final lff e;
                public final short f;
                public final int g;

                {
                    fj2 fj2Var = new fj2(extendedDefaultDataSourceFactory);
                    this.a = fj2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new f27();
                    this.e = new lff((byte) 17);
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new ol7((byte) 17);
                    ((r41) fj2Var.c).b = true;
                }

                @Override // i47
                public final i47 a() {
                    ((r41) this.a.c).b = true;
                    return this;
                }

                @Override // i47
                public final i47 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // i47
                public final i47 c(grf grfVar) {
                    ((r41) this.a.c).c = grfVar;
                    return this;
                }

                @Override // i47
                public final uh0 d(tx6 tx6Var2) {
                    v48 v48Var;
                    tx6Var2.b.getClass();
                    v48 f83Var = new f83();
                    List list2 = tx6Var2.b.e;
                    if (list2.isEmpty()) {
                        v48Var = f83Var;
                    } else {
                        v48Var = new e27(f83Var, list2, false, (byte) 26);
                    }
                    return new m83(tx6Var2, this.b, v48Var, this.a, this.d, this.c.H(tx6Var2), this.e, this.f, this.g);
                }
            };
            this.Z = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(tx6Var);
    }

    public void f0() {
        this.J = false;
        x84 x84Var = this.d;
        if (x84Var != null) {
            x84Var.V(false);
        }
        x84 x84Var2 = this.e;
        if (x84Var2 != null) {
            x84Var2.V(false);
        }
        if (this.L != null) {
            this.c0.removeCallbacksAndMessages(null);
            this.L.s(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (!this.y || (this.I && this.H)) {
            x84 x84Var = this.d;
            if (x84Var != null) {
                x84Var.V(true);
            }
            x84 x84Var2 = this.e;
            if (x84Var2 != null) {
                x84Var2.V(true);
                return;
            }
            return;
        }
        x84 x84Var3 = this.d;
        if (x84Var3 != null) {
            x84Var3.V(false);
        }
        x84 x84Var4 = this.e;
        if (x84Var4 != null) {
            x84Var4.V(false);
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

    public final void j0(ArrayList arrayList, fnc fncVar) {
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = fncVar;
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
        this.f0 = (fncVar == null || (arrayList2 = this.O) == null) ? -1 : arrayList2.indexOf(fncVar);
        v0(true, fncVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        um6 um6Var = null;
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
        um6 um6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            um6 um6Var3 = new um6(e0(0L, uri3, str3));
            if (i == 0) {
                um6Var = um6Var3;
            } else {
                um6Var2 = um6Var3;
            }
        }
        this.d.n1(um6Var, true);
        this.d.a();
        this.e.n1(um6Var2, true);
        this.e.a();
        m0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        m0.remove(Integer.valueOf(this.a));
        x84 x84Var = this.d;
        if (x84Var != null) {
            x84Var.g1();
            this.d = null;
        }
        x84 x84Var2 = this.e;
        if (x84Var2 != null) {
            x84Var2.g1();
            this.e = null;
        }
        if (this.Y) {
            yt7.e().n(this, yt7.M4);
        }
    }

    @Override // vm8
    public final void m(u9c u9cVar) {
        og8 og8Var = this.j0;
        if (og8Var != null) {
            ul.e3(og8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // jk
    public final void onRenderedFirstFrame(ik ikVar) {
        this.i0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        gnc gncVar = this.K;
        if (gncVar != null) {
            gncVar.onRenderedFirstFrame(ikVar);
        }
    }

    @Override // jk
    public final void onSeekStarted(ik ikVar) {
        gnc gncVar = this.K;
        if (gncVar != null) {
            gncVar.onSeekStarted(ikVar);
        }
    }

    public final void p0(long j, boolean z) {
        x84 x84Var = this.d;
        if (x84Var != null) {
            x84Var.p1(z ? d6a.d : d6a.c);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.k0.add(runnable);
            }
            this.d.p1(z ? d6a.d : d6a.c);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.X != z) {
            this.X = z;
            x84 x84Var = this.d;
            if (x84Var != null) {
                x84Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        x84 x84Var = this.d;
        if (x84Var != null) {
            x84Var.R(z ? 0.0f : 1.0f);
        }
        x84 x84Var2 = this.e;
        if (x84Var2 != null) {
            x84Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            x84 x84Var = this.d;
            if (x84Var != null) {
                x84Var.V(false);
            }
            x84 x84Var2 = this.e;
            if (x84Var2 != null) {
                x84Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        x84 x84Var3 = this.d;
        if (x84Var3 != null) {
            x84Var3.V(z);
        }
        x84 x84Var4 = this.e;
        if (x84Var4 != null) {
            x84Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            x84 x84Var = this.d;
            if (x84Var != null) {
                x84Var.c(new im8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ac A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, fnc fncVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        r9c r9cVar;
        int i4;
        fnc fncVar2;
        x84 x84Var = this.d;
        if (x84Var != null) {
            boolean g = x84Var.g();
            long k = this.d.k();
            if (!z) {
                this.i0 = k;
                this.h0 = this.d.getDuration();
            }
            this.P = fncVar;
            rf3 rf3Var = this.f;
            int i5 = 0;
            if (fncVar == null) {
                Uri d0 = d0(this.O);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        fncVar2 = null;
                        break;
                    }
                    fncVar2 = Z(i6);
                    if (fncVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (fncVar2 != null) {
                    ArrayList arrayList = fncVar2.d;
                    if (arrayList.size() == 1 && ((hnc) arrayList.get(0)).b()) {
                        this.g0 = false;
                        this.e0 = true;
                        this.P = fncVar2;
                        x84 x84Var2 = this.d;
                        hnc a = fncVar2.a();
                        this.Q = a;
                        x84Var2.n1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = g;
                    }
                }
                if (d0 != null) {
                    this.e0 = false;
                    mf3 mf3Var = rf3Var.f;
                    mf3Var.getClass();
                    lf3 lf3Var = new lf3(mf3Var);
                    lf3Var.c();
                    rf3Var.m(new mf3(lf3Var));
                    if (!this.g0) {
                        this.g0 = true;
                        this.Q = null;
                        this.d.n1(e0(0L, d0, "hls"), false);
                    }
                    z2 = g;
                } else {
                    fnc W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.g0 = false;
                    this.P = W;
                    this.e0 = W.a;
                    x84 x84Var3 = this.d;
                    hnc a2 = W.a();
                    this.Q = a2;
                    x84Var3.n1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = g;
            } else {
                ArrayList arrayList2 = fncVar.d;
                this.e0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.O) : null;
                if (d02 == null || arrayList2.size() == 1 || rf3Var.c == null) {
                    z2 = g;
                    this.g0 = false;
                    x84 x84Var4 = this.d;
                    hnc a3 = fncVar.a();
                    this.Q = a3;
                    x84Var4.n1(e0(0L, a3.d, "other"), false);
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
                    mf3 mf3Var2 = rf3Var.f;
                    mf3Var2.getClass();
                    lf3 lf3Var2 = new lf3(mf3Var2);
                    lf3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        hnc hncVar = (hnc) arrayList2.get(i7);
                        try {
                            int indexOf = this.R.indexOf(hncVar);
                            yx4 yx4Var = rf3Var.c;
                            int i9 = i5;
                            while (i9 < yx4Var.a) {
                                m9c m9cVar = ((m9c[]) yx4Var.c)[i9];
                                z3 = g;
                                int i10 = 0;
                                while (i10 < m9cVar.a) {
                                    try {
                                        l9c a4 = m9cVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                or4 or4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(or4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    r9cVar = new r9c(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (or4Var.A == hncVar.i && or4Var.B == hncVar.j) {
                                                    r9cVar = new r9c(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                if4.g(e, true);
                                                r9cVar = null;
                                                if (r9cVar != null) {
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
                                        if4.g(e, true);
                                        r9cVar = null;
                                        if (r9cVar != null) {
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
                        r9cVar = null;
                        if (r9cVar != null) {
                            lf3Var2.H.put(r9cVar.a, r9cVar);
                        }
                        i = i2;
                        i7 = i8;
                        g = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = g;
                    rf3Var.m(new mf3(lf3Var2));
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
                og8 og8Var = this.j0;
                if (og8Var != null) {
                    ul.e3(og8Var);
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
        x84 x84Var = this.d;
        if (x84Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            x84Var.i0(new t00(i5, 0, i4, 1, false, 0, true), false);
        }
        x84 x84Var2 = this.e;
        if (x84Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            x84Var2.i0(new t00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            x84 x84Var = this.d;
            if (x84Var == null) {
                return;
            }
            x84Var.r1(surface);
        }
    }

    @Override // jk
    public final void y(ik ikVar, int i) {
        if (i == 1) {
            gnc gncVar = this.K;
            if (gncVar != null) {
                gncVar.onSeekFinished(ikVar);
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
            x84 x84Var = this.d;
            if (x84Var == null) {
                return;
            }
            x84Var.y1();
            x84Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // vm8
    public final void z(x9c x9cVar) {
        og8 og8Var = this.j0;
        if (og8Var != null) {
            ul.e3(og8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            x84 x84Var = this.d;
            if (x84Var == null) {
                return;
            }
            x84Var.s1(textureView);
        }
    }

    @Override // vm8
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override // vm8
    public final void B(by6 by6Var) {
    }

    @Override // vm8
    public final void C(by6 by6Var) {
    }

    @Override // vm8
    public final void E(j84 j84Var) {
    }

    @Override // vm8
    public final void G(ig9 ig9Var) {
    }

    @Override // vm8
    public final void J(im8 im8Var) {
    }

    @Override // vm8
    public final void K(tm8 tm8Var) {
    }

    @Override // vm8
    public final void L(rk7 rk7Var) {
    }

    @Override // vm8
    public final void P(boolean z) {
    }

    @Override // jk
    public final void a(xx6 xx6Var) {
    }

    @Override // vm8
    public final void c(int i) {
    }

    @Override // vm8
    public final void d(int i) {
    }

    @Override // vm8
    public final void e(um8 um8Var) {
    }

    @Override // vm8
    public final void f(boolean z) {
    }

    @Override // vm8
    public final void g(int i) {
    }

    @Override // vm8
    public final void h(boolean z) {
    }

    @Override // vm8
    public final void i(int i) {
    }

    @Override // jk
    public final void j(tb3 tb3Var) {
    }

    @Override // vm8
    public final void l(t00 t00Var) {
    }

    @Override // vm8
    public final void o(boolean z) {
    }

    @Override // vm8
    public final void q(float f) {
    }

    @Override // jk
    public final void s(foc focVar) {
    }

    @Override // vm8
    public final void t(int i) {
    }

    @Override // jk
    public final void u(j84 j84Var) {
    }

    @Override // vm8
    public final void v(boolean z) {
    }

    @Override // vm8
    public final void x(q63 q63Var) {
    }

    @Override // vm8
    public final void D(uzb uzbVar, int i) {
    }

    @Override // vm8
    public final void M(int i, int i2) {
    }

    @Override // jk
    public final void k(x84 x84Var, e27 e27Var) {
    }

    @Override // vm8
    public final void p(int i, boolean z) {
    }

    @Override // vm8
    public final void r(int i, tx6 tx6Var) {
    }

    @Override // jk
    public final void w(ik ikVar, xx6 xx6Var) {
    }

    @Override // vm8
    public final void A(int i, wm8 wm8Var, wm8 wm8Var2) {
    }

    @Override // jk
    public final void n(ik ikVar, int i, long j) {
    }

    public inc() {
        this(true, false);
    }
}
