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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class bof implements ll8, fnf, dl, ss7 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public znf N;
    public vnf O;
    public xz8 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public ynf T;
    public aof U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public uq3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public e84 d;
    public DashMediaSource$Factory d0;
    public e84 e;
    public HlsMediaSource$Factory e0;
    public final qe3 f;
    public f19 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public ena j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public uf8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public bof(boolean z, boolean z2) {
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
        qe3 qe3Var = new qe3(a.b, new hsi((byte) 13));
        this.f = qe3Var;
        if (z2) {
            le3 le3Var = qe3Var.f;
            le3Var.getClass();
            ke3 ke3Var = new ke3(le3Var);
            ke3Var.I.add(1);
            qe3Var.m(new le3(ke3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            ws7.e().a(this, ws7.Q4);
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
                        qe4.g(e, true);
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
            if (!gg7.g1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && br6.i(codecInfoAt, concat)) {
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

    public static aof O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ynf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                aof aofVar = (aof) obj2;
                if (aofVar.b()) {
                    return aofVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        ynf ynfVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!gg7.w1(i).r4.k3.f && arrayList != null) {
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
                    qe4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    aof d = aof.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            aof aofVar = (aof) arrayList3.get(i5);
            String str2 = aofVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(aofVar.m) && !"hevc".equals(aofVar.m) && !"h265".equals(aofVar.m) && !"vp9".equals(aofVar.m)) || D0(aofVar.m))) {
                arrayList4.add(aofVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((aof) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            aof aofVar2 = (aof) obj;
            if (aofVar2.b) {
                arrayList6.add(new ynf(aofVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        ynfVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    ynfVar = (ynf) obj2;
                    if (!ynfVar.a && ynfVar.b == aofVar2.i && ynfVar.c == aofVar2.j) {
                        break;
                    }
                }
                if (ynfVar == null || oia.N0) {
                    arrayList6.add(new ynf(aofVar2));
                } else {
                    ynfVar.d.add(aofVar2);
                }
            }
        }
        return arrayList6;
    }

    public static aof a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((ynf) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                aof aofVar = (aof) obj2;
                if (aofVar.b && aofVar.b()) {
                    return aofVar;
                }
            }
        }
        int size3 = arrayList.size();
        aof aofVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((ynf) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                aof aofVar3 = (aof) obj4;
                if (!aofVar3.b && D0(aofVar3.m) && (aofVar2 == null || (i = aofVar3.i * aofVar3.j) > (i2 = aofVar2.i * aofVar2.j) || (i == i2 && aofVar3.l < aofVar2.l))) {
                    aofVar2 = aofVar3;
                }
            }
        }
        if (aofVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((ynf) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    aof aofVar4 = (aof) obj6;
                    if (aofVar2 == null || aofVar2.i * aofVar2.j > aofVar4.i * aofVar4.j || aofVar4.l < aofVar2.l) {
                        aofVar2 = aofVar4;
                    }
                }
            }
        }
        return aofVar2;
    }

    public static aof b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ynf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                aof aofVar = (aof) obj2;
                if (aofVar.b()) {
                    return aofVar;
                }
            }
        }
        int size3 = arrayList.size();
        aof aofVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((ynf) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                aof aofVar3 = (aof) obj4;
                if (!aofVar3.b && (aofVar2 == null || aofVar2.i * aofVar2.j > aofVar3.i * aofVar3.j || aofVar3.l < aofVar2.l)) {
                    if (aofVar3.i <= 900 && aofVar3.j <= 900) {
                        aofVar2 = aofVar3;
                    }
                }
            }
        }
        if (aofVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((ynf) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    aof aofVar4 = (aof) obj6;
                    if (aofVar2 == null || aofVar2.i * aofVar2.j > aofVar4.i * aofVar4.j || aofVar4.l < aofVar2.l) {
                        aofVar2 = aofVar4;
                    }
                }
            }
        }
        return aofVar2;
    }

    public static void m0(z77 z77Var, boolean z) {
        if (z77Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(z77.E0(z77Var.k) + "_" + z77Var.j1() + "loop", z).apply();
    }

    public static void n0(ynf ynfVar, z77 z77Var) {
        if (z77Var == null) {
            return;
        }
        long E0 = z77.E0(z77Var.k);
        int j1 = z77Var.j1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (ynfVar == null) {
            edit.remove(E0 + "_" + j1 + "q2");
        } else {
            String str = E0 + "_" + j1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(ynfVar.b);
            sb.append("x");
            sb.append(ynfVar.c);
            sb.append(ynfVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new ena();
        }
        e84 e84Var = this.d;
        if (e84Var != null) {
            e84Var.r1(list);
            ena enaVar = this.j0;
            if (enaVar != null) {
                this.d.s1(enaVar);
            }
        }
    }

    public final void B0(float f) {
        e84 e84Var = this.d;
        if (e84Var != null) {
            e84Var.R(f);
        }
        e84 e84Var2 = this.e;
        if (e84Var2 != null) {
            e84Var2.R(f);
        }
    }

    public final void C0(uq3 uq3Var) {
        this.b = uq3Var;
        e84 e84Var = this.d;
        if (uq3Var != null) {
            e84Var.s0 = new xe2(uq3Var, (byte) 6);
        } else {
            e84Var.s0 = null;
        }
    }

    @Override // ll8
    public final void F(n74 n74Var) {
        pm.h3(new nif(this, n74Var, (byte) 16));
    }

    public final void H() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(sl8.c.a, 144179200);
        vg0 vg0Var = new vg0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        fd3.a(i2, 0, "bufferForPlaybackMs", "0");
        fd3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        fd3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        fd3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        fd3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        fd3.a(0, 0, "backBufferDurationMs", "0");
        fd3 fd3Var = new fd3(vg0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 4;
        if (this.d == null) {
            qd3 wnfVar = this.O != null ? new wnf(this, a.b) : new qd3(a.b);
            wnfVar.c = true;
            o74 o74Var = new o74(a.b);
            a7i.q(!o74Var.A);
            o74Var.c = new id3(wnfVar, b);
            o74Var.d(this.f);
            o74Var.c(fd3Var);
            o74Var.b();
            e84 a = o74Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            ena enaVar = this.j0;
            if (enaVar != null) {
                this.d.s1(enaVar);
            }
            this.d.i0(new i10(3, 0, 1, 1, false, 0, true), false);
            ua3 ua3Var = this.d.s;
            ua3Var.getClass();
            ua3Var.f.a(this);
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
                        e84 e84Var = this.d;
                        e84Var.B1();
                        e84Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.b0 ? 2 : 0);
        }
        if (this.y && this.e == null) {
            o74 o74Var2 = new o74(a.b);
            o74Var2.d(this.f);
            o74Var2.c(fd3Var);
            o74Var2.b();
            e84 a2 = o74Var2.a();
            this.e = a2;
            a2.i0(new i10(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new x40(this, b));
            this.e.V(this.x);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // ll8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(int i, boolean z) {
        e84 e84Var = this.d;
        if (e84Var != null) {
            boolean s = e84Var.s();
            int h = this.d.h();
            if (this.R != s || this.Q != h) {
                this.N.onStateChanged(s, h);
                this.R = s;
                this.Q = h;
            }
        }
        if (z && i == 3) {
            e84 e84Var2 = this.d;
            if (e84Var2 != null) {
                e84Var2.B1();
            }
            if (this.c0) {
                ws7.e().k(ws7.Q4, this);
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
            vnf vnfVar = this.O;
            if (vnfVar != null) {
                vnfVar.t0(false, null);
            }
        }
    }

    public final long J() {
        e84 e84Var = this.d;
        if (e84Var != null) {
            return this.w ? e84Var.b0() : e84Var.getDuration();
        }
        return 0L;
    }

    public final zh2 Q(String str, String str2, String str3) {
        if (this.S == null) {
            if (this.W == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.W.getQueryParameter("mime");
            xh2 xh2Var = new xh2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.W, concat);
            xh2Var.e = str2;
            xh2Var.f = str3;
            return new zh2(new yh2(xh2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((ynf) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                aof aofVar = (aof) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(aofVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = aofVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                xh2 xh2Var2 = new xh2(str4, aofVar.d, sb2);
                xh2Var2.e = str2;
                xh2Var2.f = str3;
                int i4 = aofVar.i;
                int i5 = aofVar.j;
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
        aof aofVar;
        TLRPC.Document document;
        e84 e84Var = this.d;
        if (e84Var == null) {
            return null;
        }
        if (!this.m0 && (aofVar = this.U) != null && (document = aofVar.g) != null) {
            return document;
        }
        e84Var.B1();
        qq4 qq4Var = e84Var.S;
        long j = qq4Var == null ? 0L : qq4Var.p;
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
            ArrayList arrayList2 = ((ynf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                aof aofVar2 = (aof) obj2;
                if (aofVar2.c == j) {
                    return aofVar2.g;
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
        e84 e84Var = this.d;
        if (e84Var != null) {
            return e84Var.k();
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
                                if (((aof) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    e84 e84Var = this.d;
                    e84Var.B1();
                    qq4 qq4Var = e84Var.S;
                    if (qq4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            ynf Z = Z(i4);
                            if (!Z.a && qq4Var.A == Z.b && qq4Var.B == Z.c && qq4Var.k == ((int) Math.floor(((aof) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                qe4.g(e, true);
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
        e84 e84Var = this.d;
        if (e84Var != null) {
            return e84Var.getDuration();
        }
        return 0L;
    }

    public final abb V(abb abbVar) {
        if (abbVar == null) {
            abbVar = new abb();
        }
        try {
            e84 e84Var = this.d;
            e84Var.B1();
            MediaFormat mediaFormat = ((vq6) e84Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    abbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    abbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return abbVar;
    }

    public final ynf W(Boolean bool) {
        ynf ynfVar = null;
        for (int i = 0; i < Y(); i++) {
            ynf Z = Z(i);
            if (Z.a == bool.booleanValue() && (ynfVar == null || ynfVar.b * ynfVar.c < Z.b * Z.c)) {
                ynfVar = Z;
            }
        }
        return ynfVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final ynf Z(int i) {
        ArrayList arrayList = this.S;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (ynf) this.S.get(i);
    }

    public final boolean c0() {
        if (this.y && this.M) {
            return true;
        }
        e84 e84Var = this.d;
        return e84Var != null && e84Var.s();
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
            ArrayList arrayList3 = ((ynf) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                aof aofVar = (aof) obj2;
                long j = aofVar.c;
                Uri uri = aofVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(aofVar.e, aofVar.f);
                if (aofVar.f != null) {
                    this.V.add(aofVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(aofVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(aofVar.i);
                    sb2.append("x");
                    sb2.append(aofVar.j);
                    String str2 = aofVar.m;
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
                        qp8.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (aofVar.b() && aofVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(aofVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(aofVar.a);
                    sb2.append("\"\n");
                    if (aofVar.c()) {
                        sb2.append(aofVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(aofVar.e);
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

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.Q4 || ((bof) objArr[0]) == this || !c0() || this.H) {
            return;
        }
        f0();
    }

    @Override // ll8
    public final void e(dpf dpfVar) {
        if (Objects.equals(dpfVar, dpf.d)) {
            return;
        }
        this.N.onVideoSizeChanged(dpfVar.a, dpfVar.b, 0, dpfVar.c);
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final li0 e0(long j, Uri uri, String str) {
        ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory;
        qw6 qw6Var;
        byte b;
        sw6 sw6Var;
        pt3 j2;
        pt3 pt3Var;
        ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory2 = this.h;
        lw6 lw6Var = new lw6();
        ow6 ow6Var = new ow6();
        List list = Collections.EMPTY_LIST;
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        qw6 qw6Var2 = new qw6();
        tw6 tw6Var = tw6.d;
        a7i.q(ow6Var.b == null || ow6Var.a != null);
        if (uri != null) {
            pw6 pw6Var = ow6Var.a != null ? new pw6(ow6Var) : null;
            extendedDefaultDataSourceFactory = extendedDefaultDataSourceFactory2;
            b = 1;
            qw6Var = qw6Var2;
            sw6Var = new sw6(uri, null, pw6Var, null, list, null, wd9Var, -9223372036854775807L);
        } else {
            extendedDefaultDataSourceFactory = extendedDefaultDataSourceFactory2;
            qw6Var = qw6Var2;
            b = 1;
            sw6Var = null;
        }
        ww6 ww6Var = new ww6("", new nw6(lw6Var), sw6Var, new rw6(qw6Var), ex6.M, tw6Var);
        if (j != 0) {
            g02 g02Var = new g02((Object) this, j, (byte) 17);
            s09 s09Var = new s09(new fc3(), b);
            Object obj = new Object();
            rfi rfiVar = new rfi();
            ww6Var.b.getClass();
            ww6Var.b.getClass();
            pw6 pw6Var2 = ww6Var.b.c;
            if (pw6Var2 == null) {
                pt3Var = pt3.u;
            } else {
                synchronized (obj) {
                    j2 = !pw6Var2.equals(null) ? oh2.j(pw6Var2) : null;
                    j2.getClass();
                }
                pt3Var = j2;
            }
            return new g19(ww6Var, g02Var, s09Var, pt3Var, rfiVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory3 = extendedDefaultDataSourceFactory;
            HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new j37(extendedDefaultDataSourceFactory3) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final tq9 a;
                    public kc3 b;
                    public jri c;
                    public final oh2 i = new oh2((byte) 8);
                    public final qci f = new qci((byte) 18);
                    public final ta3 g = oc3.Q;
                    public final rfi j = new rfi();
                    public final fk7 h = new fk7((byte) 18);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new tq9(extendedDefaultDataSourceFactory3, (byte) 29);
                    }

                    @Override // j37
                    public final j37 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // j37
                    public final j37 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // j37
                    public final j37 c(jri jriVar) {
                        this.c = jriVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [oj3] */
                    @Override // j37
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final rk5 d(ww6 ww6Var2) {
                        ww6Var2.b.getClass();
                        kc3 kc3Var = this.b;
                        if (kc3Var == null) {
                            kc3Var = new kc3();
                            kc3Var.c = new jri((byte) 18);
                            kc3Var.b = (byte) 3;
                            this.b = kc3Var;
                        }
                        kc3 kc3Var2 = kc3Var;
                        jri jriVar = this.c;
                        if (jriVar != null) {
                            kc3Var2.c = jriVar;
                        }
                        kc3Var2.a = this.d;
                        kc3Var2.b = this.e;
                        List list2 = ww6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        qci qciVar = this.f;
                        if (!isEmpty) {
                            qciVar = new oj3(qciVar, list2, false, (byte) 7);
                        }
                        pt3 s = this.i.s(ww6Var2);
                        this.g.getClass();
                        tq9 tq9Var = this.a;
                        rfi rfiVar2 = this.j;
                        return new rk5(ww6Var2, tq9Var, kc3Var2, this.h, s, rfiVar2, new oc3(tq9Var, rfiVar2, qciVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.e0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(ww6Var);
        }
        if (!str.equals("dash")) {
            f19 f19Var = this.f0;
            if (f19Var == null) {
                f19Var = new f19(extendedDefaultDataSourceFactory, new fc3());
                this.f0 = f19Var;
            }
            return f19Var.d(ww6Var);
        }
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory4 = extendedDefaultDataSourceFactory;
        DashMediaSource$Factory dashMediaSource$Factory = this.d0;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new j37(extendedDefaultDataSourceFactory4) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final uh2 a;
                public final r73 b;
                public final oh2 c;
                public final fk7 d;
                public final rfi e;
                public final short f;
                public final int g;

                {
                    uh2 uh2Var = new uh2(extendedDefaultDataSourceFactory4);
                    this.a = uh2Var;
                    this.b = extendedDefaultDataSourceFactory4;
                    this.c = new oh2((byte) 8);
                    this.e = new rfi();
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new fk7((byte) 18);
                    ((t41) uh2Var.c).b = true;
                }

                @Override // j37
                public final j37 a() {
                    ((t41) this.a.c).b = true;
                    return this;
                }

                @Override // j37
                public final j37 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // j37
                public final j37 c(jri jriVar) {
                    ((t41) this.a.c).c = jriVar;
                    return this;
                }

                @Override // j37
                public final li0 d(ww6 ww6Var2) {
                    ww6Var2.b.getClass();
                    l48 n63Var = new n63();
                    List list2 = ww6Var2.b.e;
                    return new u63(ww6Var2, this.b, !list2.isEmpty() ? new nw3((Object) n63Var, (Object) list2, (byte) 5) : n63Var, this.a, this.d, this.c.s(ww6Var2), this.e, this.f, this.g);
                }
            };
            this.d0 = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(ww6Var);
    }

    public void f0() {
        this.M = false;
        e84 e84Var = this.d;
        if (e84Var != null) {
            e84Var.V(false);
        }
        e84 e84Var2 = this.e;
        if (e84Var2 != null) {
            e84Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.t0(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (!this.y || (this.L && this.K)) {
            e84 e84Var = this.d;
            if (e84Var != null) {
                e84Var.V(true);
            }
            e84 e84Var2 = this.e;
            if (e84Var2 != null) {
                e84Var2.V(true);
                return;
            }
            return;
        }
        e84 e84Var3 = this.d;
        if (e84Var3 != null) {
            e84Var3.V(false);
        }
        e84 e84Var4 = this.e;
        if (e84Var4 != null) {
            e84Var4.V(false);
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
        H();
        this.d.o1(e0(j, uri, str), true);
        this.d.a();
    }

    public final void i0(Uri uri, String str) {
        h0(0L, uri, str);
    }

    public final void j0(ArrayList arrayList, ynf ynfVar) {
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = ynfVar;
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
        H();
        this.m0 = false;
        this.l0 = (ynfVar == null || (arrayList2 = this.S) == null) ? -1 : arrayList2.indexOf(ynfVar);
        v0(true, ynfVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        fm6 fm6Var = null;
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
        H();
        fm6 fm6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            fm6 fm6Var3 = new fm6(e0(0L, uri3, str3));
            if (i == 0) {
                fm6Var = fm6Var3;
            } else {
                fm6Var2 = fm6Var3;
            }
        }
        this.d.o1(fm6Var, true);
        this.d.a();
        this.e.o1(fm6Var2, true);
        this.e.a();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        e84 e84Var = this.d;
        if (e84Var != null) {
            e84Var.h1();
            this.d = null;
        }
        e84 e84Var2 = this.e;
        if (e84Var2 != null) {
            e84Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            ws7.e().n(this, ws7.Q4);
        }
    }

    @Override // ll8
    public final void m(r8f r8fVar) {
        uf8 uf8Var = this.q0;
        if (uf8Var != null) {
            pm.h3(uf8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // dl
    public final void onRenderedFirstFrame(cl clVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        znf znfVar = this.N;
        if (znfVar != null) {
            znfVar.onRenderedFirstFrame(clVar);
        }
    }

    @Override // dl
    public final void onSeekStarted(cl clVar) {
        znf znfVar = this.N;
        if (znfVar != null) {
            znfVar.onSeekStarted(clVar);
        }
    }

    public final void p0(long j, boolean z) {
        e84 e84Var = this.d;
        if (e84Var != null) {
            e84Var.q1(z ? b3a.d : b3a.c);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            this.d.q1(z ? b3a.d : b3a.c);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            e84 e84Var = this.d;
            if (e84Var != null) {
                e84Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        e84 e84Var = this.d;
        if (e84Var != null) {
            e84Var.R(z ? 0.0f : 1.0f);
        }
        e84 e84Var2 = this.e;
        if (e84Var2 != null) {
            e84Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            e84 e84Var = this.d;
            if (e84Var != null) {
                e84Var.V(false);
            }
            e84 e84Var2 = this.e;
            if (e84Var2 != null) {
                e84Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        e84 e84Var3 = this.d;
        if (e84Var3 != null) {
            e84Var3.V(z);
        }
        e84 e84Var4 = this.e;
        if (e84Var4 != null) {
            e84Var4.V(z);
        }
    }

    @Override // dl
    public final void u(cl clVar, ax6 ax6Var) {
        qq4 qq4Var;
        int i = ax6Var.b;
        if ((i == 0 || i == 2) && (qq4Var = ax6Var.c) != null) {
            long j = qq4Var.p;
            if (j == 0 || j == this.n0) {
                return;
            }
            this.n0 = j;
            uf8 uf8Var = this.q0;
            if (uf8Var != null) {
                pm.h3(uf8Var);
            }
        }
    }

    public void u0(float f) {
        try {
            e84 e84Var = this.d;
            if (e84Var != null) {
                e84Var.b(new xk8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, ynf ynfVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        o8f o8fVar;
        int i4;
        ynf ynfVar2;
        e84 e84Var = this.d;
        if (e84Var != null) {
            boolean g = e84Var.g();
            long k = this.d.k();
            if (!z) {
                this.p0 = k;
                this.o0 = this.d.getDuration();
            }
            this.T = ynfVar;
            qe3 qe3Var = this.f;
            int i5 = 0;
            if (ynfVar == null) {
                Uri d0 = d0(this.S);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        ynfVar2 = null;
                        break;
                    }
                    ynfVar2 = Z(i6);
                    if (ynfVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (ynfVar2 != null) {
                    ArrayList arrayList = ynfVar2.d;
                    if (arrayList.size() == 1 && ((aof) arrayList.get(0)).b()) {
                        this.m0 = false;
                        this.k0 = true;
                        this.T = ynfVar2;
                        e84 e84Var2 = this.d;
                        aof a = ynfVar2.a();
                        this.U = a;
                        e84Var2.o1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = g;
                    }
                }
                if (d0 != null) {
                    this.k0 = false;
                    le3 le3Var = qe3Var.f;
                    le3Var.getClass();
                    ke3 ke3Var = new ke3(le3Var);
                    ke3Var.c();
                    qe3Var.m(new le3(ke3Var));
                    if (!this.m0) {
                        this.m0 = true;
                        this.U = null;
                        this.n0 = 0L;
                        this.d.o1(e0(0L, d0, "hls"), false);
                    }
                    z2 = g;
                } else {
                    ynf W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.m0 = false;
                    this.T = W;
                    this.k0 = W.a;
                    e84 e84Var3 = this.d;
                    aof a2 = W.a();
                    this.U = a2;
                    e84Var3.o1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = g;
            } else {
                ArrayList arrayList2 = ynfVar.d;
                this.k0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.S) : null;
                if (d02 == null || arrayList2.size() == 1 || qe3Var.c == null) {
                    z2 = g;
                    this.m0 = false;
                    e84 e84Var4 = this.d;
                    aof a3 = ynfVar.a();
                    this.U = a3;
                    e84Var4.o1(e0(0L, a3.d, "other"), false);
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
                    le3 le3Var2 = qe3Var.f;
                    le3Var2.getClass();
                    ke3 ke3Var2 = new ke3(le3Var2);
                    ke3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        aof aofVar = (aof) arrayList2.get(i7);
                        try {
                            int indexOf = this.V.indexOf(aofVar);
                            dx4 dx4Var = qe3Var.c;
                            int i9 = i5;
                            while (i9 < dx4Var.a) {
                                j8f j8fVar = ((j8f[]) dx4Var.c)[i9];
                                z3 = g;
                                int i10 = 0;
                                while (i10 < j8fVar.a) {
                                    try {
                                        i8f a4 = j8fVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                qq4 qq4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(qq4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    o8fVar = new o8f(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (qq4Var.A == aofVar.i && qq4Var.B == aofVar.j) {
                                                    o8fVar = new o8f(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                qe4.g(e, true);
                                                o8fVar = null;
                                                if (o8fVar != null) {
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
                                        qe4.g(e, true);
                                        o8fVar = null;
                                        if (o8fVar != null) {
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
                        o8fVar = null;
                        if (o8fVar != null) {
                            ke3Var2.H.put(o8fVar.a, o8fVar);
                        }
                        i = i2;
                        i7 = i8;
                        g = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = g;
                    qe3Var.m(new le3(ke3Var2));
                    i5 = i;
                }
            }
            if (i5 != 0) {
                this.d.a();
                if (!z) {
                    this.d.l1(k);
                    if (z2) {
                        this.d.V(true);
                    }
                }
                uf8 uf8Var = this.q0;
                if (uf8Var != null) {
                    pm.h3(uf8Var);
                }
                t0.add(Integer.valueOf(this.a));
            }
        }
    }

    @Override // dl
    public final void w(cl clVar, int i) {
        if (i == 1) {
            znf znfVar = this.N;
            if (znfVar != null) {
                znfVar.onSeekFinished(clVar);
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

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        e84 e84Var = this.d;
        if (e84Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            e84Var.i0(new i10(i5, 0, i4, 1, false, 0, true), false);
        }
        e84 e84Var2 = this.e;
        if (e84Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            e84Var2.i0(new i10(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            e84 e84Var = this.d;
            if (e84Var == null) {
                return;
            }
            e84Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            e84 e84Var = this.d;
            if (e84Var == null) {
                return;
            }
            e84Var.B1();
            e84Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // ll8
    public final void z(t8f t8fVar) {
        uf8 uf8Var = this.q0;
        if (uf8Var != null) {
            pm.h3(uf8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            e84 e84Var = this.d;
            if (e84Var == null) {
                return;
            }
            e84Var.v1(textureView);
        }
    }

    @Override // ll8
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override // ll8
    public final void B(ex6 ex6Var) {
    }

    @Override // ll8
    public final void C(ex6 ex6Var) {
    }

    @Override // ll8
    public final void E(n74 n74Var) {
    }

    @Override // ll8
    public final void G(wd9 wd9Var) {
    }

    @Override // ll8
    public final void K(xk8 xk8Var) {
    }

    @Override // ll8
    public final void L(jl8 jl8Var) {
    }

    @Override // ll8
    public final void M(ij7 ij7Var) {
    }

    @Override // ll8
    public final void P(boolean z) {
    }

    @Override // dl
    public final void a(ax6 ax6Var) {
    }

    @Override // dl
    public final void b(fa3 fa3Var) {
    }

    @Override // ll8
    public final void d(int i) {
    }

    @Override // ll8
    public final void f(int i) {
    }

    @Override // ll8
    public final void g(int i) {
    }

    @Override // ll8
    public final void h(boolean z) {
    }

    @Override // ll8
    public final void i(kl8 kl8Var) {
    }

    @Override // ll8
    public final void j(boolean z) {
    }

    @Override // ll8
    public final void k(int i) {
    }

    @Override // ll8
    public final void l(i10 i10Var) {
    }

    @Override // dl
    public final void n(dpf dpfVar) {
    }

    @Override // ll8
    public final void o(boolean z) {
    }

    @Override // ll8
    public final void q(float f) {
    }

    @Override // dl
    public final void s(n74 n74Var) {
    }

    @Override // ll8
    public final void t(int i) {
    }

    @Override // ll8
    public final void v(boolean z) {
    }

    @Override // ll8
    public final void x(w43 w43Var) {
    }

    @Override // ll8
    public final void D(zye zyeVar, int i) {
    }

    @Override // ll8
    public final void N(int i, int i2) {
    }

    @Override // ll8
    public final void p(int i, boolean z) {
    }

    @Override // ll8
    public final void r(int i, ww6 ww6Var) {
    }

    @Override // dl
    public final void y(e84 e84Var, uh2 uh2Var) {
    }

    @Override // ll8
    public final void A(int i, ml8 ml8Var, ml8 ml8Var2) {
    }

    @Override // dl
    public final void c(cl clVar, int i, long j) {
    }

    public bof() {
        this(true, false);
    }
}
