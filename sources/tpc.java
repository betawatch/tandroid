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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class tpc implements vo8, lpc, pk, nv7 {
    public static int m0;
    public static final HashSet n0 = new HashSet();
    public static HashMap o0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public rpc K;
    public npc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public qpc P;
    public spc Q;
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
    public tr3 b;
    public i59 b0;
    public boolean c;
    public final Handler c0;
    public q94 d;
    public final boolean d0;
    public q94 e;
    public boolean e0;
    public final hg3 f;
    public int f0;
    public boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public long i0;
    public long j0;
    public oi8 k0;
    public final ArrayList l0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public tpc(boolean z, boolean z2) {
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
        hg3 hg3Var = new hg3(a.b, new elf((byte) 13));
        this.f = hg3Var;
        if (z2) {
            cg3 cg3Var = hg3Var.f;
            cg3Var.getClass();
            bg3 bg3Var = new bg3(cg3Var);
            bg3Var.I.add(1);
            hg3Var.m(new cg3(bg3Var));
        }
        this.M = 1;
        this.Y = z;
        if (z) {
            rv7.e().a(this, rv7.M4);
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
                        bg4.g(e, true);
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
            if (!lj7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && ot6.i(codecInfoAt, concat)) {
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

    public static spc O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((qpc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                spc spcVar = (spc) obj2;
                if (spcVar.b()) {
                    return spcVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        qpc qpcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!lj7.s1(i).n4.b3.f && arrayList != null) {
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
                    bg4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    spc d = spc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                bg4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            spc spcVar = (spc) arrayList3.get(i5);
            String str2 = spcVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(spcVar.m) && !"hevc".equals(spcVar.m) && !"h265".equals(spcVar.m) && !"vp9".equals(spcVar.m)) || C0(spcVar.m))) {
                arrayList4.add(spcVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((spc) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            spc spcVar2 = (spc) obj;
            if (spcVar2.b) {
                arrayList6.add(new qpc(spcVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        qpcVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    qpcVar = (qpc) obj2;
                    if (!qpcVar.a && qpcVar.b == spcVar2.i && qpcVar.c == spcVar2.j) {
                        break;
                    }
                }
                if (qpcVar == null || goa.N0) {
                    arrayList6.add(new qpc(spcVar2));
                } else {
                    qpcVar.d.add(spcVar2);
                }
            }
        }
        return arrayList6;
    }

    public static spc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((qpc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                spc spcVar = (spc) obj2;
                if (spcVar.b && spcVar.b()) {
                    return spcVar;
                }
            }
        }
        int size3 = arrayList.size();
        spc spcVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((qpc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                spc spcVar3 = (spc) obj4;
                if (!spcVar3.b && C0(spcVar3.m) && (spcVar2 == null || (i = spcVar3.i * spcVar3.j) > (i2 = spcVar2.i * spcVar2.j) || (i == i2 && spcVar3.l < spcVar2.l))) {
                    spcVar2 = spcVar3;
                }
            }
        }
        if (spcVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((qpc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    spc spcVar4 = (spc) obj6;
                    if (spcVar2 == null || spcVar2.i * spcVar2.j > spcVar4.i * spcVar4.j || spcVar4.l < spcVar2.l) {
                        spcVar2 = spcVar4;
                    }
                }
            }
        }
        return spcVar2;
    }

    public static spc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((qpc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                spc spcVar = (spc) obj2;
                if (spcVar.b()) {
                    return spcVar;
                }
            }
        }
        int size3 = arrayList.size();
        spc spcVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((qpc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                spc spcVar3 = (spc) obj4;
                if (!spcVar3.b && (spcVar2 == null || spcVar2.i * spcVar2.j > spcVar3.i * spcVar3.j || spcVar3.l < spcVar2.l)) {
                    if (spcVar3.i <= 900 && spcVar3.j <= 900) {
                        spcVar2 = spcVar3;
                    }
                }
            }
        }
        if (spcVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((qpc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    spc spcVar4 = (spc) obj6;
                    if (spcVar2 == null || spcVar2.i * spcVar2.j > spcVar4.i * spcVar4.j || spcVar4.l < spcVar2.l) {
                        spcVar2 = spcVar4;
                    }
                }
            }
        }
        return spcVar2;
    }

    public static void m0(ab7 ab7Var, boolean z) {
        if (ab7Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(ab7.B0(ab7Var.k) + "_" + ab7Var.f1() + "loop", z).apply();
    }

    public static void n0(qpc qpcVar, ab7 ab7Var) {
        if (ab7Var == null) {
            return;
        }
        long B0 = ab7.B0(ab7Var.k);
        int f1 = ab7Var.f1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (qpcVar == null) {
            edit.remove(B0 + "_" + f1 + "q2");
        } else {
            String str = B0 + "_" + f1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(qpcVar.b);
            sb.append("x");
            sb.append(qpcVar.c);
            sb.append(qpcVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    public final void A0(float f) {
        q94 q94Var = this.d;
        if (q94Var != null) {
            q94Var.R(f);
        }
        q94 q94Var2 = this.e;
        if (q94Var2 != null) {
            q94Var2.R(f);
        }
    }

    public final void B0(tr3 tr3Var) {
        this.b = tr3Var;
        q94 q94Var = this.d;
        if (tr3Var != null) {
            q94Var.s0 = new wg2(tr3Var, (byte) 7);
        } else {
            q94Var.s0 = null;
        }
    }

    @Override // vo8
    public final void F(c94 c94Var) {
        bm.f3(new hlc(this, c94Var, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // vo8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, boolean z) {
        q94 q94Var = this.d;
        if (q94Var != null) {
            boolean s = q94Var.s();
            int h = this.d.h();
            if (this.N != s || this.M != h) {
                this.K.onStateChanged(s, h);
                this.N = s;
                this.M = h;
            }
        }
        if (z && i == 3) {
            q94 q94Var2 = this.d;
            if (q94Var2 != null) {
                q94Var2.y1();
            }
            if (this.Y) {
                rv7.e().k(rv7.M4, this);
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
            npc npcVar = this.L;
            if (npcVar != null) {
                npcVar.v(false, null);
            }
        }
    }

    public final void I() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(cp8.c.a, 144179200);
        lg0 lg0Var = new lg0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        af3.a(i2, 0, "bufferForPlaybackMs", "0");
        af3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        af3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        af3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        af3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        af3.a(0, 0, "backBufferDurationMs", "0");
        af3 af3Var = new af3(lg0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 2;
        if (this.d == null) {
            kf3 opcVar = this.L != null ? new opc(this, a.b) : new kf3(a.b);
            opcVar.c = true;
            d94 d94Var = new d94(a.b);
            k7f.p(!d94Var.A);
            d94Var.c = new df3(opcVar, (byte) 3);
            hg3 hg3Var = this.f;
            k7f.p(!d94Var.A);
            hg3Var.getClass();
            d94Var.e = new df3(hg3Var, b);
            d94Var.b(af3Var);
            k7f.p(!d94Var.A);
            d94Var.C = false;
            q94 a = d94Var.a();
            this.d = a;
            a.i0(new y00(3, 0, 1, 1, false, 0, true), false);
            zc3 zc3Var = this.d.s;
            zc3Var.getClass();
            zc3Var.f.a(this);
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
                        q94 q94Var = this.d;
                        q94Var.y1();
                        q94Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.X ? 2 : 0);
        }
        if (this.y && this.e == null) {
            d94 d94Var2 = new d94(a.b);
            hg3 hg3Var2 = this.f;
            k7f.p(!d94Var2.A);
            hg3Var2.getClass();
            d94Var2.e = new df3(hg3Var2, b);
            d94Var2.b(af3Var);
            k7f.p(!d94Var2.A);
            d94Var2.C = false;
            q94 a2 = d94Var2.a();
            this.e = a2;
            a2.i0(new y00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new j40(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        q94 q94Var = this.d;
        if (q94Var != null) {
            return this.w ? q94Var.b0() : q94Var.getDuration();
        }
        return 0L;
    }

    public final ak2 Q(String str, String str2, String str3) {
        if (this.O == null) {
            if (this.S == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.S.getQueryParameter("mime");
            yj2 yj2Var = new yj2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.S, concat);
            yj2Var.e = str2;
            yj2Var.f = str3;
            return new ak2(new zj2(yj2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((qpc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                spc spcVar = (spc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(spcVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = spcVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                yj2 yj2Var2 = new yj2(str4, spcVar.d, sb2);
                yj2Var2.e = str2;
                yj2Var2.f = str3;
                int i4 = spcVar.i;
                int i5 = spcVar.j;
                yj2Var2.a = i4;
                yj2Var2.b = i5;
                arrayList.add(new zj2(yj2Var2));
                size = i3;
            }
        }
        ak2 ak2Var = new ak2();
        ak2Var.a = arrayList;
        return ak2Var;
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        spc spcVar;
        TLRPC.Document document;
        q94 q94Var = this.d;
        if (q94Var == null) {
            return null;
        }
        if (!this.g0 && (spcVar = this.Q) != null && (document = spcVar.g) != null) {
            return document;
        }
        q94Var.y1();
        hs4 hs4Var = q94Var.S;
        long j = hs4Var == null ? 0L : hs4Var.p;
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
            ArrayList arrayList2 = ((qpc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                spc spcVar2 = (spc) obj2;
                if (spcVar2.c == j) {
                    return spcVar2.g;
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
        q94 q94Var = this.d;
        if (q94Var != null) {
            return q94Var.n();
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
                                if (((spc) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    q94 q94Var = this.d;
                    q94Var.y1();
                    hs4 hs4Var = q94Var.S;
                    if (hs4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            qpc Z = Z(i4);
                            if (!Z.a && hs4Var.A == Z.b && hs4Var.B == Z.c && hs4Var.k == ((int) Math.floor(((spc) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                bg4.g(e, true);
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
        q94 q94Var = this.d;
        if (q94Var != null) {
            return q94Var.getDuration();
        }
        return 0L;
    }

    public final cib V(cib cibVar) {
        if (cibVar == null) {
            cibVar = new cib();
        }
        try {
            q94 q94Var = this.d;
            q94Var.y1();
            MediaFormat mediaFormat = ((jt6) q94Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    cibVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    cibVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return cibVar;
    }

    public final qpc W(Boolean bool) {
        qpc qpcVar = null;
        for (int i = 0; i < Y(); i++) {
            qpc Z = Z(i);
            if (Z.a == bool.booleanValue() && (qpcVar == null || qpcVar.b * qpcVar.c < Z.b * Z.c)) {
                qpcVar = Z;
            }
        }
        return qpcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final qpc Z(int i) {
        ArrayList arrayList = this.O;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (qpc) this.O.get(i);
    }

    @Override // vo8
    public final void b(qqc qqcVar) {
        if (Objects.equals(qqcVar, qqc.d)) {
            return;
        }
        this.K.onVideoSizeChanged(qqcVar.a, qqcVar.b, 0, qqcVar.c);
    }

    public final boolean c0() {
        if (this.y && this.J) {
            return true;
        }
        q94 q94Var = this.d;
        return q94Var != null && q94Var.s();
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
            ArrayList arrayList3 = ((qpc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                spc spcVar = (spc) obj2;
                long j = spcVar.c;
                Uri uri = spcVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(spcVar.e, spcVar.f);
                if (spcVar.f != null) {
                    this.R.add(spcVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(spcVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(spcVar.i);
                    sb2.append("x");
                    sb2.append(spcVar.j);
                    String str2 = spcVar.m;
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
                        ct8.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (spcVar.b() && spcVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(spcVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(spcVar.a);
                    sb2.append("\"\n");
                    if (spcVar.c()) {
                        sb2.append(spcVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(spcVar.e);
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

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rv7.M4 || ((tpc) objArr[0]) == this || !c0() || this.E) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final bi0 e0(long j, Uri uri, String str) {
        dz6 dz6Var;
        fz6 fz6Var;
        ou3 x;
        ou3 ou3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        yy6 yy6Var = new yy6();
        bz6 bz6Var = new bz6();
        List list = Collections.EMPTY_LIST;
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        dz6 dz6Var2 = new dz6();
        gz6 gz6Var = gz6.d;
        k7f.p(bz6Var.b == null || bz6Var.a != null);
        if (uri != null) {
            cz6 cz6Var = bz6Var.a != null ? new cz6(bz6Var) : null;
            dz6Var = dz6Var2;
            fz6Var = new fz6(uri, null, cz6Var, null, list, null, ii9Var, -9223372036854775807L);
        } else {
            dz6Var = dz6Var2;
            fz6Var = null;
        }
        kz6 kz6Var = new kz6("", new az6(yy6Var), fz6Var, new ez6(dz6Var), sz6.M, gz6Var);
        if (j != 0) {
            m12 m12Var = new m12((Object) this, j, (byte) 15);
            x78 x78Var = new x78((Object) new zd3(), (byte) 21);
            Object obj = new Object();
            yhf yhfVar = new yhf((byte) 17);
            kz6Var.b.getClass();
            kz6Var.b.getClass();
            cz6 cz6Var2 = kz6Var.b.c;
            if (cz6Var2 == null) {
                ou3Var = ou3.u;
            } else {
                synchronized (obj) {
                    x = !cz6Var2.equals(null) ? v37.x(cz6Var2) : null;
                    x.getClass();
                }
                ou3Var = x;
            }
            return new j59(kz6Var, m12Var, x78Var, ou3Var, yhfVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new y57(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final xi9 a;
                    public ee3 b;
                    public utf c;
                    public final yef f;
                    public final yhf j;
                    public final v37 i = new v37();
                    public final yc3 g = ie3.N;
                    public final hn7 h = new hn7((byte) 17);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new xi9(extendedDefaultDataSourceFactory);
                        byte b = 17;
                        this.f = new yef(b);
                        this.j = new yhf(b);
                    }

                    @Override // y57
                    public final y57 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // y57
                    public final y57 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // y57
                    public final y57 c(utf utfVar) {
                        this.c = utfVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [vj2] */
                    @Override // y57
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final pn5 d(kz6 kz6Var2) {
                        kz6Var2.b.getClass();
                        ee3 ee3Var = this.b;
                        if (ee3Var == null) {
                            ee3Var = new ee3();
                            ee3Var.c = new utf((byte) 17);
                            ee3Var.b = (byte) 3;
                            this.b = ee3Var;
                        }
                        ee3 ee3Var2 = ee3Var;
                        utf utfVar = this.c;
                        if (utfVar != null) {
                            ee3Var2.c = utfVar;
                        }
                        ee3Var2.a = this.d;
                        ee3Var2.b = this.e;
                        List list2 = kz6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        yef yefVar = this.f;
                        if (!isEmpty) {
                            yefVar = new vj2((Object) yefVar, (Object) list2, (byte) 28);
                        }
                        ou3 G = this.i.G(kz6Var2);
                        this.g.getClass();
                        xi9 xi9Var = this.a;
                        yhf yhfVar2 = this.j;
                        return new pn5(kz6Var2, xi9Var, ee3Var2, this.h, G, yhfVar2, new ie3(xi9Var, yhfVar2, yefVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.a0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(kz6Var);
        }
        if (!str.equals("dash")) {
            i59 i59Var = this.b0;
            if (i59Var == null) {
                i59Var = new i59(extendedDefaultDataSourceFactory, new zd3());
                this.b0 = i59Var;
            }
            return i59Var.d(kz6Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.Z;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new y57(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final vj2 a;
                public final aa3 b;
                public final v37 c;
                public final hn7 d;
                public final yhf e;
                public final short f;
                public final int g;

                {
                    vj2 vj2Var = new vj2(extendedDefaultDataSourceFactory);
                    this.a = vj2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new v37();
                    this.e = new yhf((byte) 17);
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new hn7((byte) 17);
                    ((w41) vj2Var.c).b = true;
                }

                @Override // y57
                public final y57 a() {
                    ((w41) this.a.c).b = true;
                    return this;
                }

                @Override // y57
                public final y57 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // y57
                public final y57 c(utf utfVar) {
                    ((w41) this.a.c).c = utfVar;
                    return this;
                }

                @Override // y57
                public final bi0 d(kz6 kz6Var2) {
                    w68 w68Var;
                    kz6Var2.b.getClass();
                    w68 w83Var = new w83();
                    List list2 = kz6Var2.b.e;
                    if (list2.isEmpty()) {
                        w68Var = w83Var;
                    } else {
                        w68Var = new u37(w83Var, list2, false, (byte) 26);
                    }
                    return new d93(kz6Var2, this.b, w68Var, this.a, this.d, this.c.G(kz6Var2), this.e, this.f, this.g);
                }
            };
            this.Z = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(kz6Var);
    }

    public void f0() {
        this.J = false;
        q94 q94Var = this.d;
        if (q94Var != null) {
            q94Var.V(false);
        }
        q94 q94Var2 = this.e;
        if (q94Var2 != null) {
            q94Var2.V(false);
        }
        if (this.L != null) {
            this.c0.removeCallbacksAndMessages(null);
            this.L.v(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (!this.y || (this.I && this.H)) {
            q94 q94Var = this.d;
            if (q94Var != null) {
                q94Var.V(true);
            }
            q94 q94Var2 = this.e;
            if (q94Var2 != null) {
                q94Var2.V(true);
                return;
            }
            return;
        }
        q94 q94Var3 = this.d;
        if (q94Var3 != null) {
            q94Var3.V(false);
        }
        q94 q94Var4 = this.e;
        if (q94Var4 != null) {
            q94Var4.V(false);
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

    public final void j0(ArrayList arrayList, qpc qpcVar) {
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = qpcVar;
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
        this.f0 = (qpcVar == null || (arrayList2 = this.O) == null) ? -1 : arrayList2.indexOf(qpcVar);
        v0(true, qpcVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        xo6 xo6Var = null;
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
        xo6 xo6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            xo6 xo6Var3 = new xo6(e0(0L, uri3, str3));
            if (i == 0) {
                xo6Var = xo6Var3;
            } else {
                xo6Var2 = xo6Var3;
            }
        }
        this.d.n1(xo6Var, true);
        this.d.a();
        this.e.n1(xo6Var2, true);
        this.e.a();
        n0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        n0.remove(Integer.valueOf(this.a));
        q94 q94Var = this.d;
        if (q94Var != null) {
            q94Var.g1();
            this.d = null;
        }
        q94 q94Var2 = this.e;
        if (q94Var2 != null) {
            q94Var2.g1();
            this.e = null;
        }
        if (this.Y) {
            rv7.e().n(this, rv7.M4);
        }
    }

    @Override // vo8
    public final void m(icc iccVar) {
        oi8 oi8Var = this.k0;
        if (oi8Var != null) {
            bm.f3(oi8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // pk
    public final void onRenderedFirstFrame(ok okVar) {
        this.j0 = -9223372036854775807L;
        this.i0 = -9223372036854775807L;
        rpc rpcVar = this.K;
        if (rpcVar != null) {
            rpcVar.onRenderedFirstFrame(okVar);
        }
    }

    @Override // pk
    public final void onSeekStarted(ok okVar) {
        rpc rpcVar = this.K;
        if (rpcVar != null) {
            rpcVar.onSeekStarted(okVar);
        }
    }

    public final void p0(long j, boolean z) {
        q94 q94Var = this.d;
        if (q94Var != null) {
            q94Var.p1(z ? y7a.d : y7a.c);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.l0.add(runnable);
            }
            this.d.p1(z ? y7a.d : y7a.c);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.X != z) {
            this.X = z;
            q94 q94Var = this.d;
            if (q94Var != null) {
                q94Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        q94 q94Var = this.d;
        if (q94Var != null) {
            q94Var.R(z ? 0.0f : 1.0f);
        }
        q94 q94Var2 = this.e;
        if (q94Var2 != null) {
            q94Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            q94 q94Var = this.d;
            if (q94Var != null) {
                q94Var.V(false);
            }
            q94 q94Var2 = this.e;
            if (q94Var2 != null) {
                q94Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        q94 q94Var3 = this.d;
        if (q94Var3 != null) {
            q94Var3.V(z);
        }
        q94 q94Var4 = this.e;
        if (q94Var4 != null) {
            q94Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            q94 q94Var = this.d;
            if (q94Var != null) {
                q94Var.b(new io8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, qpc qpcVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        fcc fccVar;
        int i4;
        qpc qpcVar2;
        q94 q94Var = this.d;
        if (q94Var != null) {
            boolean k = q94Var.k();
            long n = this.d.n();
            if (!z) {
                this.j0 = n;
                this.i0 = this.d.getDuration();
            }
            this.P = qpcVar;
            hg3 hg3Var = this.f;
            int i5 = 0;
            if (qpcVar == null) {
                Uri d0 = d0(this.O);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        qpcVar2 = null;
                        break;
                    }
                    qpcVar2 = Z(i6);
                    if (qpcVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (qpcVar2 != null) {
                    ArrayList arrayList = qpcVar2.d;
                    if (arrayList.size() == 1 && ((spc) arrayList.get(0)).b()) {
                        this.g0 = false;
                        this.e0 = true;
                        this.P = qpcVar2;
                        q94 q94Var2 = this.d;
                        spc a = qpcVar2.a();
                        this.Q = a;
                        q94Var2.n1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = k;
                    }
                }
                if (d0 != null) {
                    this.e0 = false;
                    cg3 cg3Var = hg3Var.f;
                    cg3Var.getClass();
                    bg3 bg3Var = new bg3(cg3Var);
                    bg3Var.c();
                    hg3Var.m(new cg3(bg3Var));
                    if (!this.g0) {
                        this.g0 = true;
                        this.Q = null;
                        this.h0 = 0L;
                        this.d.n1(e0(0L, d0, "hls"), false);
                    }
                    z2 = k;
                } else {
                    qpc W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.g0 = false;
                    this.P = W;
                    this.e0 = W.a;
                    q94 q94Var3 = this.d;
                    spc a2 = W.a();
                    this.Q = a2;
                    q94Var3.n1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = k;
            } else {
                ArrayList arrayList2 = qpcVar.d;
                this.e0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.O) : null;
                if (d02 == null || arrayList2.size() == 1 || hg3Var.c == null) {
                    z2 = k;
                    this.g0 = false;
                    q94 q94Var4 = this.d;
                    spc a3 = qpcVar.a();
                    this.Q = a3;
                    q94Var4.n1(e0(0L, a3.d, "other"), false);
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
                    cg3 cg3Var2 = hg3Var.f;
                    cg3Var2.getClass();
                    bg3 bg3Var2 = new bg3(cg3Var2);
                    bg3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        spc spcVar = (spc) arrayList2.get(i7);
                        try {
                            int indexOf = this.R.indexOf(spcVar);
                            qy4 qy4Var = hg3Var.c;
                            int i9 = i5;
                            while (i9 < qy4Var.a) {
                                acc accVar = ((acc[]) qy4Var.c)[i9];
                                z3 = k;
                                int i10 = 0;
                                while (i10 < accVar.a) {
                                    try {
                                        zbc a4 = accVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                hs4 hs4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(hs4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    fccVar = new fcc(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (hs4Var.A == spcVar.i && hs4Var.B == spcVar.j) {
                                                    fccVar = new fcc(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                bg4.g(e, true);
                                                fccVar = null;
                                                if (fccVar != null) {
                                                }
                                                i = i2;
                                                i7 = i8;
                                                k = z3;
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
                                        bg4.g(e, true);
                                        fccVar = null;
                                        if (fccVar != null) {
                                        }
                                        i = i2;
                                        i7 = i8;
                                        k = z3;
                                        size = i3;
                                        i5 = 0;
                                    }
                                }
                                i9++;
                                k = z3;
                            }
                            z3 = k;
                            i2 = i;
                            i3 = size;
                        } catch (Exception e3) {
                            e = e3;
                            z3 = k;
                        }
                        fccVar = null;
                        if (fccVar != null) {
                            bg3Var2.H.put(fccVar.a, fccVar);
                        }
                        i = i2;
                        i7 = i8;
                        k = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = k;
                    hg3Var.m(new cg3(bg3Var2));
                    i5 = i;
                }
            }
            if (i5 != 0) {
                this.d.a();
                if (!z) {
                    this.d.k1(n);
                    if (z2) {
                        this.d.V(true);
                    }
                }
                oi8 oi8Var = this.k0;
                if (oi8Var != null) {
                    bm.f3(oi8Var);
                }
                n0.add(Integer.valueOf(this.a));
            }
        }
    }

    @Override // pk
    public final void w(ok okVar, oz6 oz6Var) {
        hs4 hs4Var;
        int i = oz6Var.b;
        if ((i == 0 || i == 2) && (hs4Var = oz6Var.c) != null) {
            long j = hs4Var.p;
            if (j == 0 || j == this.h0) {
                return;
            }
            this.h0 = j;
            oi8 oi8Var = this.k0;
            if (oi8Var != null) {
                bm.f3(oi8Var);
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        q94 q94Var = this.d;
        if (q94Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            q94Var.i0(new y00(i5, 0, i4, 1, false, 0, true), false);
        }
        q94 q94Var2 = this.e;
        if (q94Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            q94Var2.i0(new y00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            q94 q94Var = this.d;
            if (q94Var == null) {
                return;
            }
            q94Var.r1(surface);
        }
    }

    @Override // pk
    public final void y(ok okVar, int i) {
        if (i == 1) {
            rpc rpcVar = this.K;
            if (rpcVar != null) {
                rpcVar.onSeekFinished(okVar);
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
            q94 q94Var = this.d;
            if (q94Var == null) {
                return;
            }
            q94Var.y1();
            q94Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // vo8
    public final void z(lcc lccVar) {
        oi8 oi8Var = this.k0;
        if (oi8Var != null) {
            bm.f3(oi8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            q94 q94Var = this.d;
            if (q94Var == null) {
                return;
            }
            q94Var.s1(textureView);
        }
    }

    @Override // vo8
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override // vo8
    public final void B(sz6 sz6Var) {
    }

    @Override // vo8
    public final void C(sz6 sz6Var) {
    }

    @Override // vo8
    public final void E(c94 c94Var) {
    }

    @Override // vo8
    public final void G(ii9 ii9Var) {
    }

    @Override // vo8
    public final void J(io8 io8Var) {
    }

    @Override // vo8
    public final void K(to8 to8Var) {
    }

    @Override // vo8
    public final void L(km7 km7Var) {
    }

    @Override // vo8
    public final void P(boolean z) {
    }

    @Override // pk
    public final void a(oz6 oz6Var) {
    }

    @Override // vo8
    public final void c(int i) {
    }

    @Override // vo8
    public final void d(uo8 uo8Var) {
    }

    @Override // vo8
    public final void e(int i) {
    }

    @Override // vo8
    public final void f(boolean z) {
    }

    @Override // vo8
    public final void g(int i) {
    }

    @Override // vo8
    public final void h(int i) {
    }

    @Override // pk
    public final void i(kc3 kc3Var) {
    }

    @Override // vo8
    public final void j(boolean z) {
    }

    @Override // vo8
    public final void l(y00 y00Var) {
    }

    @Override // vo8
    public final void o(boolean z) {
    }

    @Override // vo8
    public final void q(float f) {
    }

    @Override // pk
    public final void s(qqc qqcVar) {
    }

    @Override // vo8
    public final void t(int i) {
    }

    @Override // pk
    public final void u(c94 c94Var) {
    }

    @Override // vo8
    public final void v(boolean z) {
    }

    @Override // vo8
    public final void x(i73 i73Var) {
    }

    @Override // vo8
    public final void D(h2c h2cVar, int i) {
    }

    @Override // vo8
    public final void M(int i, int i2) {
    }

    @Override // pk
    public final void k(q94 q94Var, u37 u37Var) {
    }

    @Override // vo8
    public final void p(int i, boolean z) {
    }

    @Override // vo8
    public final void r(int i, kz6 kz6Var) {
    }

    @Override // vo8
    public final void A(int i, wo8 wo8Var, wo8 wo8Var2) {
    }

    @Override // pk
    public final void n(ok okVar, int i, long j) {
    }

    public tpc() {
        this(true, false);
    }
}
