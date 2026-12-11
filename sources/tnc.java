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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class tnc implements sn8, lnc, ok, nu7 {
    public static int m0;
    public static final HashSet n0 = new HashSet();
    public static HashMap o0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public rnc K;
    public nnc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public qnc P;
    public snc Q;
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
    public dr3 b;
    public d49 b0;
    public boolean c;
    public final Handler c0;
    public a94 d;
    public final boolean d0;
    public a94 e;
    public boolean e0;
    public final uf3 f;
    public int f0;
    public boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public long i0;
    public long j0;
    public kh8 k0;
    public final ArrayList l0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public tnc(boolean z, boolean z2) {
        int i = m0;
        m0 = i + 1;
        this.a = i;
        this.c0 = new Handler(Looper.getMainLooper());
        this.e0 = false;
        this.f0 = -1;
        this.i0 = -9223372036854775807L;
        this.j0 = -9223372036854775807L;
        this.l0 = new ArrayList();
        this.d0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        uf3 uf3Var = new uf3(a.b, new cjf((byte) 13));
        this.f = uf3Var;
        if (z2) {
            pf3 pf3Var = uf3Var.f;
            pf3Var.getClass();
            of3 of3Var = new of3(pf3Var);
            of3Var.I.add(1);
            uf3Var.m(new pf3(of3Var));
        }
        this.M = 1;
        this.Y = z;
        if (z) {
            ru7.e().a(this, ru7.M4);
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
                        lf4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = o0;
            if (hashMap == null) {
                hashMap = new HashMap();
                o0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!li7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && rs6.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                o0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                    }
                }
                o0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static snc O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((qnc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                snc sncVar = (snc) obj2;
                if (sncVar.b()) {
                    return sncVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        qnc qncVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!li7.s1(i).n4.c3.f && arrayList != null) {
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
                    lf4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    snc d = snc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            snc sncVar = (snc) arrayList3.get(i5);
            String str2 = sncVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(sncVar.m) && !"hevc".equals(sncVar.m) && !"h265".equals(sncVar.m) && !"vp9".equals(sncVar.m)) || C0(sncVar.m))) {
                arrayList4.add(sncVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((snc) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            snc sncVar2 = (snc) obj;
            if (sncVar2.b) {
                arrayList6.add(new qnc(sncVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        qncVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    qncVar = (qnc) obj2;
                    if (!qncVar.a && qncVar.b == sncVar2.i && qncVar.c == sncVar2.j) {
                        break;
                    }
                }
                if (qncVar == null || uma.M0) {
                    arrayList6.add(new qnc(sncVar2));
                } else {
                    qncVar.d.add(sncVar2);
                }
            }
        }
        return arrayList6;
    }

    public static snc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((qnc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                snc sncVar = (snc) obj2;
                if (sncVar.b && sncVar.b()) {
                    return sncVar;
                }
            }
        }
        int size3 = arrayList.size();
        snc sncVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((qnc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                snc sncVar3 = (snc) obj4;
                if (!sncVar3.b && C0(sncVar3.m) && (sncVar2 == null || (i = sncVar3.i * sncVar3.j) > (i2 = sncVar2.i * sncVar2.j) || (i == i2 && sncVar3.l < sncVar2.l))) {
                    sncVar2 = sncVar3;
                }
            }
        }
        if (sncVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((qnc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    snc sncVar4 = (snc) obj6;
                    if (sncVar2 == null || sncVar2.i * sncVar2.j > sncVar4.i * sncVar4.j || sncVar4.l < sncVar2.l) {
                        sncVar2 = sncVar4;
                    }
                }
            }
        }
        return sncVar2;
    }

    public static snc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((qnc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                snc sncVar = (snc) obj2;
                if (sncVar.b()) {
                    return sncVar;
                }
            }
        }
        int size3 = arrayList.size();
        snc sncVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((qnc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                snc sncVar3 = (snc) obj4;
                if (!sncVar3.b && (sncVar2 == null || sncVar2.i * sncVar2.j > sncVar3.i * sncVar3.j || sncVar3.l < sncVar2.l)) {
                    if (sncVar3.i <= 900 && sncVar3.j <= 900) {
                        sncVar2 = sncVar3;
                    }
                }
            }
        }
        if (sncVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((qnc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    snc sncVar4 = (snc) obj6;
                    if (sncVar2 == null || sncVar2.i * sncVar2.j > sncVar4.i * sncVar4.j || sncVar4.l < sncVar2.l) {
                        sncVar2 = sncVar4;
                    }
                }
            }
        }
        return sncVar2;
    }

    public static void m0(ca7 ca7Var, boolean z) {
        if (ca7Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(ca7.B0(ca7Var.k) + "_" + ca7Var.f1() + "loop", z).apply();
    }

    public static void n0(qnc qncVar, ca7 ca7Var) {
        if (ca7Var == null) {
            return;
        }
        long B0 = ca7.B0(ca7Var.k);
        int f1 = ca7Var.f1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (qncVar == null) {
            edit.remove(B0 + "_" + f1 + "q2");
        } else {
            String str = B0 + "_" + f1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(qncVar.b);
            sb.append("x");
            sb.append(qncVar.c);
            sb.append(qncVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    public final void A0(float f) {
        a94 a94Var = this.d;
        if (a94Var != null) {
            a94Var.R(f);
        }
        a94 a94Var2 = this.e;
        if (a94Var2 != null) {
            a94Var2.R(f);
        }
    }

    public final void B0(dr3 dr3Var) {
        this.b = dr3Var;
        a94 a94Var = this.d;
        if (dr3Var != null) {
            a94Var.s0 = new ng2(dr3Var, (byte) 7);
        } else {
            a94Var.s0 = null;
        }
    }

    @Override // sn8
    public final void F(m84 m84Var) {
        am.f3(new hjc(this, m84Var, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // sn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, boolean z) {
        a94 a94Var = this.d;
        if (a94Var != null) {
            boolean s = a94Var.s();
            int h = this.d.h();
            if (this.N != s || this.M != h) {
                this.K.onStateChanged(s, h);
                this.N = s;
                this.M = h;
            }
        }
        if (z && i == 3) {
            a94 a94Var2 = this.d;
            if (a94Var2 != null) {
                a94Var2.y1();
            }
            if (this.Y) {
                ru7.e().k(ru7.M4, this);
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
            nnc nncVar = this.L;
            if (nncVar != null) {
                nncVar.r(false, null);
            }
        }
    }

    public final void I() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(zn8.c.a, 144179200);
        kg0 kg0Var = new kg0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        me3.a(i2, 0, "bufferForPlaybackMs", "0");
        me3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        me3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        me3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        me3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        me3.a(0, 0, "backBufferDurationMs", "0");
        me3 me3Var = new me3(kg0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 2;
        if (this.d == null) {
            we3 oncVar = this.L != null ? new onc(this, a.b) : new we3(a.b);
            oncVar.c = true;
            n84 n84Var = new n84(a.b);
            g5f.p(!n84Var.A);
            n84Var.c = new pe3(oncVar, (byte) 3);
            uf3 uf3Var = this.f;
            g5f.p(!n84Var.A);
            uf3Var.getClass();
            n84Var.e = new pe3(uf3Var, b);
            n84Var.b(me3Var);
            g5f.p(!n84Var.A);
            n84Var.C = false;
            a94 a = n84Var.a();
            this.d = a;
            a.i0(new x00(3, 0, 1, 1, false, 0, true), false);
            lc3 lc3Var = this.d.s;
            lc3Var.getClass();
            lc3Var.f.a(this);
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
                        a94 a94Var = this.d;
                        a94Var.y1();
                        a94Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.X ? 2 : 0);
        }
        if (this.y && this.e == null) {
            n84 n84Var2 = new n84(a.b);
            uf3 uf3Var2 = this.f;
            g5f.p(!n84Var2.A);
            uf3Var2.getClass();
            n84Var2.e = new pe3(uf3Var2, b);
            n84Var2.b(me3Var);
            g5f.p(!n84Var2.A);
            n84Var2.C = false;
            a94 a2 = n84Var2.a();
            this.e = a2;
            a2.i0(new x00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new j40(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        a94 a94Var = this.d;
        if (a94Var != null) {
            return this.w ? a94Var.b0() : a94Var.getDuration();
        }
        return 0L;
    }

    public final oj2 Q(String str, String str2, String str3) {
        if (this.O == null) {
            if (this.S == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.S.getQueryParameter("mime");
            mj2 mj2Var = new mj2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.S, concat);
            mj2Var.e = str2;
            mj2Var.f = str3;
            return new oj2(new nj2(mj2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((qnc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                snc sncVar = (snc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(sncVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = sncVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                mj2 mj2Var2 = new mj2(str4, sncVar.d, sb2);
                mj2Var2.e = str2;
                mj2Var2.f = str3;
                int i4 = sncVar.i;
                int i5 = sncVar.j;
                mj2Var2.a = i4;
                mj2Var2.b = i5;
                arrayList.add(new nj2(mj2Var2));
                size = i3;
            }
        }
        oj2 oj2Var = new oj2();
        oj2Var.a = arrayList;
        return oj2Var;
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        snc sncVar;
        TLRPC.Document document;
        a94 a94Var = this.d;
        if (a94Var == null) {
            return null;
        }
        if (!this.g0 && (sncVar = this.Q) != null && (document = sncVar.g) != null) {
            return document;
        }
        a94Var.y1();
        sr4 sr4Var = a94Var.S;
        long j = sr4Var == null ? 0L : sr4Var.p;
        if (j == 0 && this.g0) {
            j = this.h0;
        }
        if (j == 0 || (arrayList = this.O) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((qnc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                snc sncVar2 = (snc) obj2;
                if (sncVar2.c == j) {
                    return sncVar2.g;
                }
            }
        }
        return null;
    }

    public final long S() {
        long j = this.j0;
        if (j != -9223372036854775807L) {
            return j;
        }
        a94 a94Var = this.d;
        if (a94Var != null) {
            return a94Var.k();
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
                if (this.d != null) {
                    TLRPC.Document R = this.g0 ? R() : null;
                    if (R != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            ArrayList arrayList = Z(i2).d;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((snc) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    a94 a94Var = this.d;
                    a94Var.y1();
                    sr4 sr4Var = a94Var.S;
                    if (sr4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            qnc Z = Z(i4);
                            if (!Z.a && sr4Var.A == Z.b && sr4Var.B == Z.c && sr4Var.k == ((int) Math.floor(((snc) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                lf4.g(e, true);
                return -1;
            }
        }
        return this.f0;
    }

    public final long U() {
        long j = this.i0;
        if (j != -9223372036854775807L) {
            return j;
        }
        a94 a94Var = this.d;
        if (a94Var != null) {
            return a94Var.getDuration();
        }
        return 0L;
    }

    public final jgb V(jgb jgbVar) {
        if (jgbVar == null) {
            jgbVar = new jgb();
        }
        try {
            a94 a94Var = this.d;
            a94Var.y1();
            MediaFormat mediaFormat = ((ls6) a94Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    jgbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    jgbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return jgbVar;
    }

    public final qnc W(Boolean bool) {
        qnc qncVar = null;
        for (int i = 0; i < Y(); i++) {
            qnc Z = Z(i);
            if (Z.a == bool.booleanValue() && (qncVar == null || qncVar.b * qncVar.c < Z.b * Z.c)) {
                qncVar = Z;
            }
        }
        return qncVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final qnc Z(int i) {
        ArrayList arrayList = this.O;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (qnc) this.O.get(i);
    }

    @Override // sn8
    public final void b(poc pocVar) {
        if (Objects.equals(pocVar, poc.d)) {
            return;
        }
        this.K.onVideoSizeChanged(pocVar.a, pocVar.b, 0, pocVar.c);
    }

    public final boolean c0() {
        if (this.y && this.J) {
            return true;
        }
        a94 a94Var = this.d;
        return a94Var != null && a94Var.s();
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
            ArrayList arrayList3 = ((qnc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                snc sncVar = (snc) obj2;
                long j = sncVar.c;
                Uri uri = sncVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(sncVar.e, sncVar.f);
                if (sncVar.f != null) {
                    this.R.add(sncVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(sncVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(sncVar.i);
                    sb2.append("x");
                    sb2.append(sncVar.j);
                    String str2 = sncVar.m;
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
                        zr8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (sncVar.b() && sncVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(sncVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(sncVar.a);
                    sb2.append("\"\n");
                    if (sncVar.c()) {
                        sb2.append(sncVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(sncVar.e);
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

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ru7.M4 || ((tnc) objArr[0]) == this || !c0() || this.E) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final bi0 e0(long j, Uri uri, String str) {
        fy6 fy6Var;
        hy6 hy6Var;
        yt3 A;
        yt3 yt3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        ay6 ay6Var = new ay6();
        dy6 dy6Var = new dy6();
        List list = Collections.EMPTY_LIST;
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        fy6 fy6Var2 = new fy6();
        iy6 iy6Var = iy6.d;
        g5f.p(dy6Var.b == null || dy6Var.a != null);
        if (uri != null) {
            ey6 ey6Var = dy6Var.a != null ? new ey6(dy6Var) : null;
            fy6Var = fy6Var2;
            hy6Var = new hy6(uri, null, ey6Var, null, list, null, dh9Var, -9223372036854775807L);
        } else {
            fy6Var = fy6Var2;
            hy6Var = null;
        }
        my6 my6Var = new my6("", new cy6(ay6Var), hy6Var, new gy6(fy6Var), uy6.M, iy6Var);
        if (j != 0) {
            m12 m12Var = new m12((Object) this, j, (byte) 15);
            e68 e68Var = new e68((Object) new ld3(), (byte) 22);
            Object obj = new Object();
            wff wffVar = new wff((byte) 17);
            my6Var.b.getClass();
            my6Var.b.getClass();
            ey6 ey6Var2 = my6Var.b.c;
            if (ey6Var2 == null) {
                yt3Var = yt3.u;
            } else {
                synchronized (obj) {
                    A = !ey6Var2.equals(null) ? x27.A(ey6Var2) : null;
                    A.getClass();
                }
                yt3Var = A;
            }
            return new e49(my6Var, m12Var, e68Var, yt3Var, wffVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new a57(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final a55 a;
                    public qd3 b;
                    public rrf c;
                    public final wcf f;
                    public final wff j;
                    public final x27 i = new x27();
                    public final kc3 g = ud3.N;
                    public final hm7 h = new hm7((byte) 17);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new a55(extendedDefaultDataSourceFactory);
                        byte b = 17;
                        this.f = new wcf(b);
                        this.j = new wff(b);
                    }

                    @Override // a57
                    public final a57 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // a57
                    public final a57 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // a57
                    public final a57 c(rrf rrfVar) {
                        this.c = rrfVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [jj2] */
                    @Override // a57
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final sm5 d(my6 my6Var2) {
                        my6Var2.b.getClass();
                        qd3 qd3Var = this.b;
                        if (qd3Var == null) {
                            qd3Var = new qd3();
                            qd3Var.c = new rrf((byte) 17);
                            qd3Var.b = (byte) 3;
                            this.b = qd3Var;
                        }
                        qd3 qd3Var2 = qd3Var;
                        rrf rrfVar = this.c;
                        if (rrfVar != null) {
                            qd3Var2.c = rrfVar;
                        }
                        qd3Var2.a = this.d;
                        qd3Var2.b = this.e;
                        List list2 = my6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        wcf wcfVar = this.f;
                        if (!isEmpty) {
                            wcfVar = new jj2((Object) wcfVar, (Object) list2, (byte) 28);
                        }
                        yt3 H = this.i.H(my6Var2);
                        this.g.getClass();
                        a55 a55Var = this.a;
                        wff wffVar2 = this.j;
                        return new sm5(my6Var2, a55Var, qd3Var2, this.h, H, wffVar2, new ud3(a55Var, wffVar2, wcfVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.a0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(my6Var);
        }
        if (!str.equals("dash")) {
            d49 d49Var = this.b0;
            if (d49Var == null) {
                d49Var = new d49(extendedDefaultDataSourceFactory, new ld3());
                this.b0 = d49Var;
            }
            return d49Var.d(my6Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.Z;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new a57(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final jj2 a;
                public final m93 b;
                public final x27 c;
                public final hm7 d;
                public final wff e;
                public final short f;
                public final int g;

                {
                    jj2 jj2Var = new jj2(extendedDefaultDataSourceFactory);
                    this.a = jj2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new x27();
                    this.e = new wff((byte) 17);
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new hm7((byte) 17);
                    ((w41) jj2Var.c).b = true;
                }

                @Override // a57
                public final a57 a() {
                    ((w41) this.a.c).b = true;
                    return this;
                }

                @Override // a57
                public final a57 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // a57
                public final a57 c(rrf rrfVar) {
                    ((w41) this.a.c).c = rrfVar;
                    return this;
                }

                @Override // a57
                public final bi0 d(my6 my6Var2) {
                    s58 s58Var;
                    my6Var2.b.getClass();
                    s58 i83Var = new i83();
                    List list2 = my6Var2.b.e;
                    if (list2.isEmpty()) {
                        s58Var = i83Var;
                    } else {
                        s58Var = new w27(i83Var, list2, false, (byte) 26);
                    }
                    return new p83(my6Var2, this.b, s58Var, this.a, this.d, this.c.H(my6Var2), this.e, this.f, this.g);
                }
            };
            this.Z = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(my6Var);
    }

    public void f0() {
        this.J = false;
        a94 a94Var = this.d;
        if (a94Var != null) {
            a94Var.V(false);
        }
        a94 a94Var2 = this.e;
        if (a94Var2 != null) {
            a94Var2.V(false);
        }
        if (this.L != null) {
            this.c0.removeCallbacksAndMessages(null);
            this.L.r(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (!this.y || (this.I && this.H)) {
            a94 a94Var = this.d;
            if (a94Var != null) {
                a94Var.V(true);
            }
            a94 a94Var2 = this.e;
            if (a94Var2 != null) {
                a94Var2.V(true);
                return;
            }
            return;
        }
        a94 a94Var3 = this.d;
        if (a94Var3 != null) {
            a94Var3.V(false);
        }
        a94 a94Var4 = this.e;
        if (a94Var4 != null) {
            a94Var4.V(false);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        this.O = null;
        this.P = null;
        this.Q = null;
        this.h0 = 0L;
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

    public final void j0(ArrayList arrayList, qnc qncVar) {
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = qncVar;
        this.Q = null;
        this.h0 = 0L;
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
        this.f0 = (qncVar == null || (arrayList2 = this.O) == null) ? -1 : arrayList2.indexOf(qncVar);
        v0(true, qncVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        zn6 zn6Var = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.h0 = 0L;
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
        zn6 zn6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            zn6 zn6Var3 = new zn6(e0(0L, uri3, str3));
            if (i == 0) {
                zn6Var = zn6Var3;
            } else {
                zn6Var2 = zn6Var3;
            }
        }
        this.d.n1(zn6Var, true);
        this.d.a();
        this.e.n1(zn6Var2, true);
        this.e.a();
        n0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        n0.remove(Integer.valueOf(this.a));
        a94 a94Var = this.d;
        if (a94Var != null) {
            a94Var.g1();
            this.d = null;
        }
        a94 a94Var2 = this.e;
        if (a94Var2 != null) {
            a94Var2.g1();
            this.e = null;
        }
        if (this.Y) {
            ru7.e().n(this, ru7.M4);
        }
    }

    @Override // sn8
    public final void m(iac iacVar) {
        kh8 kh8Var = this.k0;
        if (kh8Var != null) {
            am.f3(kh8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // ok
    public final void onRenderedFirstFrame(nk nkVar) {
        this.j0 = -9223372036854775807L;
        this.i0 = -9223372036854775807L;
        rnc rncVar = this.K;
        if (rncVar != null) {
            rncVar.onRenderedFirstFrame(nkVar);
        }
    }

    @Override // ok
    public final void onSeekStarted(nk nkVar) {
        rnc rncVar = this.K;
        if (rncVar != null) {
            rncVar.onSeekStarted(nkVar);
        }
    }

    public final void p0(long j, boolean z) {
        a94 a94Var = this.d;
        if (a94Var != null) {
            a94Var.p1(z ? r6a.d : r6a.c);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.l0.add(runnable);
            }
            this.d.p1(z ? r6a.d : r6a.c);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.X != z) {
            this.X = z;
            a94 a94Var = this.d;
            if (a94Var != null) {
                a94Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        a94 a94Var = this.d;
        if (a94Var != null) {
            a94Var.R(z ? 0.0f : 1.0f);
        }
        a94 a94Var2 = this.e;
        if (a94Var2 != null) {
            a94Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            a94 a94Var = this.d;
            if (a94Var != null) {
                a94Var.V(false);
            }
            a94 a94Var2 = this.e;
            if (a94Var2 != null) {
                a94Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        a94 a94Var3 = this.d;
        if (a94Var3 != null) {
            a94Var3.V(z);
        }
        a94 a94Var4 = this.e;
        if (a94Var4 != null) {
            a94Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            a94 a94Var = this.d;
            if (a94Var != null) {
                a94Var.c(new fn8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, qnc qncVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        fac facVar;
        int i4;
        qnc qncVar2;
        a94 a94Var = this.d;
        if (a94Var != null) {
            boolean f = a94Var.f();
            long k = this.d.k();
            if (!z) {
                this.j0 = k;
                this.i0 = this.d.getDuration();
            }
            this.P = qncVar;
            uf3 uf3Var = this.f;
            int i5 = 0;
            if (qncVar == null) {
                Uri d0 = d0(this.O);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        qncVar2 = null;
                        break;
                    }
                    qncVar2 = Z(i6);
                    if (qncVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (qncVar2 != null) {
                    ArrayList arrayList = qncVar2.d;
                    if (arrayList.size() == 1 && ((snc) arrayList.get(0)).b()) {
                        this.g0 = false;
                        this.e0 = true;
                        this.P = qncVar2;
                        a94 a94Var2 = this.d;
                        snc a = qncVar2.a();
                        this.Q = a;
                        a94Var2.n1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = f;
                    }
                }
                if (d0 != null) {
                    this.e0 = false;
                    pf3 pf3Var = uf3Var.f;
                    pf3Var.getClass();
                    of3 of3Var = new of3(pf3Var);
                    of3Var.c();
                    uf3Var.m(new pf3(of3Var));
                    if (!this.g0) {
                        this.g0 = true;
                        this.Q = null;
                        this.h0 = 0L;
                        this.d.n1(e0(0L, d0, "hls"), false);
                    }
                    z2 = f;
                } else {
                    qnc W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.g0 = false;
                    this.P = W;
                    this.e0 = W.a;
                    a94 a94Var3 = this.d;
                    snc a2 = W.a();
                    this.Q = a2;
                    a94Var3.n1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = f;
            } else {
                ArrayList arrayList2 = qncVar.d;
                this.e0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.O) : null;
                if (d02 == null || arrayList2.size() == 1 || uf3Var.c == null) {
                    z2 = f;
                    this.g0 = false;
                    a94 a94Var4 = this.d;
                    snc a3 = qncVar.a();
                    this.Q = a3;
                    a94Var4.n1(e0(0L, a3.d, "other"), false);
                    i5 = 1;
                } else {
                    if (this.g0) {
                        i = 0;
                    } else {
                        this.g0 = true;
                        this.Q = null;
                        this.h0 = 0L;
                        this.d.n1(e0(0L, d02, "hls"), false);
                        i = 1;
                    }
                    pf3 pf3Var2 = uf3Var.f;
                    pf3Var2.getClass();
                    of3 of3Var2 = new of3(pf3Var2);
                    of3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        snc sncVar = (snc) arrayList2.get(i7);
                        try {
                            int indexOf = this.R.indexOf(sncVar);
                            ay4 ay4Var = uf3Var.c;
                            int i9 = i5;
                            while (i9 < ay4Var.a) {
                                aac aacVar = ((aac[]) ay4Var.c)[i9];
                                z3 = f;
                                int i10 = 0;
                                while (i10 < aacVar.a) {
                                    try {
                                        z9c a4 = aacVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                sr4 sr4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(sr4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    facVar = new fac(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (sr4Var.A == sncVar.i && sr4Var.B == sncVar.j) {
                                                    facVar = new fac(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                lf4.g(e, true);
                                                facVar = null;
                                                if (facVar != null) {
                                                }
                                                i = i2;
                                                i7 = i8;
                                                f = z3;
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
                                        lf4.g(e, true);
                                        facVar = null;
                                        if (facVar != null) {
                                        }
                                        i = i2;
                                        i7 = i8;
                                        f = z3;
                                        size = i3;
                                        i5 = 0;
                                    }
                                }
                                i9++;
                                f = z3;
                            }
                            z3 = f;
                            i2 = i;
                            i3 = size;
                        } catch (Exception e3) {
                            e = e3;
                            z3 = f;
                        }
                        facVar = null;
                        if (facVar != null) {
                            of3Var2.H.put(facVar.a, facVar);
                        }
                        i = i2;
                        i7 = i8;
                        f = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = f;
                    uf3Var.m(new pf3(of3Var2));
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
                kh8 kh8Var = this.k0;
                if (kh8Var != null) {
                    am.f3(kh8Var);
                }
                n0.add(Integer.valueOf(this.a));
            }
        }
    }

    @Override // ok
    public final void w(nk nkVar, qy6 qy6Var) {
        sr4 sr4Var;
        int i = qy6Var.b;
        if ((i == 0 || i == 2) && (sr4Var = qy6Var.c) != null) {
            long j = sr4Var.p;
            if (j == 0 || j == this.h0) {
                return;
            }
            this.h0 = j;
            kh8 kh8Var = this.k0;
            if (kh8Var != null) {
                am.f3(kh8Var);
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        a94 a94Var = this.d;
        if (a94Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            a94Var.i0(new x00(i5, 0, i4, 1, false, 0, true), false);
        }
        a94 a94Var2 = this.e;
        if (a94Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            a94Var2.i0(new x00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            a94 a94Var = this.d;
            if (a94Var == null) {
                return;
            }
            a94Var.r1(surface);
        }
    }

    @Override // ok
    public final void y(nk nkVar, int i) {
        if (i == 1) {
            rnc rncVar = this.K;
            if (rncVar != null) {
                rncVar.onSeekFinished(nkVar);
            }
            ArrayList arrayList = this.l0;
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
            a94 a94Var = this.d;
            if (a94Var == null) {
                return;
            }
            a94Var.y1();
            a94Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // sn8
    public final void z(lac lacVar) {
        kh8 kh8Var = this.k0;
        if (kh8Var != null) {
            am.f3(kh8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            a94 a94Var = this.d;
            if (a94Var == null) {
                return;
            }
            a94Var.s1(textureView);
        }
    }

    @Override // sn8
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override // sn8
    public final void B(uy6 uy6Var) {
    }

    @Override // sn8
    public final void C(uy6 uy6Var) {
    }

    @Override // sn8
    public final void E(m84 m84Var) {
    }

    @Override // sn8
    public final void G(dh9 dh9Var) {
    }

    @Override // sn8
    public final void J(fn8 fn8Var) {
    }

    @Override // sn8
    public final void K(qn8 qn8Var) {
    }

    @Override // sn8
    public final void L(kl7 kl7Var) {
    }

    @Override // sn8
    public final void P(boolean z) {
    }

    @Override // ok
    public final void a(qy6 qy6Var) {
    }

    @Override // sn8
    public final void c(int i) {
    }

    @Override // sn8
    public final void d(int i) {
    }

    @Override // sn8
    public final void e(rn8 rn8Var) {
    }

    @Override // sn8
    public final void f(boolean z) {
    }

    @Override // sn8
    public final void g(int i) {
    }

    @Override // sn8
    public final void h(boolean z) {
    }

    @Override // sn8
    public final void i(int i) {
    }

    @Override // ok
    public final void j(wb3 wb3Var) {
    }

    @Override // sn8
    public final void l(x00 x00Var) {
    }

    @Override // sn8
    public final void o(boolean z) {
    }

    @Override // sn8
    public final void q(float f) {
    }

    @Override // ok
    public final void s(poc pocVar) {
    }

    @Override // sn8
    public final void t(int i) {
    }

    @Override // ok
    public final void u(m84 m84Var) {
    }

    @Override // sn8
    public final void v(boolean z) {
    }

    @Override // sn8
    public final void x(u63 u63Var) {
    }

    @Override // sn8
    public final void D(j0c j0cVar, int i) {
    }

    @Override // sn8
    public final void M(int i, int i2) {
    }

    @Override // ok
    public final void k(a94 a94Var, w27 w27Var) {
    }

    @Override // sn8
    public final void p(int i, boolean z) {
    }

    @Override // sn8
    public final void r(int i, my6 my6Var) {
    }

    @Override // sn8
    public final void A(int i, tn8 tn8Var, tn8 tn8Var2) {
    }

    @Override // ok
    public final void n(nk nkVar, int i, long j) {
    }

    public tnc() {
        this(true, false);
    }
}
