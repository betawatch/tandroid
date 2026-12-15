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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class mpc implements so8, epc, pk, kv7 {
    public static int m0;
    public static final HashSet n0 = new HashSet();
    public static HashMap o0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public kpc K;
    public gpc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public jpc P;
    public lpc Q;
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
    public rr3 b;
    public f59 b0;
    public boolean c;
    public final Handler c0;
    public o94 d;
    public final boolean d0;
    public o94 e;
    public boolean e0;
    public final hg3 f;
    public int f0;
    public boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public long i0;
    public long j0;
    public li8 k0;
    public final ArrayList l0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public mpc(boolean z, boolean z2) {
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
        hg3 hg3Var = new hg3(a.b, new ukf((byte) 13));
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
            ov7.e().a(this, ov7.M4);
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
                        zf4.g(e, true);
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
            if (!ij7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && mt6.i(codecInfoAt, concat)) {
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

    public static lpc O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((jpc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                lpc lpcVar = (lpc) obj2;
                if (lpcVar.b()) {
                    return lpcVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        jpc jpcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!ij7.s1(i).n4.b3.f && arrayList != null) {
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
                    zf4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    lpc d = lpc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            lpc lpcVar = (lpc) arrayList3.get(i5);
            String str2 = lpcVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(lpcVar.m) && !"hevc".equals(lpcVar.m) && !"h265".equals(lpcVar.m) && !"vp9".equals(lpcVar.m)) || C0(lpcVar.m))) {
                arrayList4.add(lpcVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((lpc) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            lpc lpcVar2 = (lpc) obj;
            if (lpcVar2.b) {
                arrayList6.add(new jpc(lpcVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        jpcVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    jpcVar = (jpc) obj2;
                    if (!jpcVar.a && jpcVar.b == lpcVar2.i && jpcVar.c == lpcVar2.j) {
                        break;
                    }
                }
                if (jpcVar == null || doa.N0) {
                    arrayList6.add(new jpc(lpcVar2));
                } else {
                    jpcVar.d.add(lpcVar2);
                }
            }
        }
        return arrayList6;
    }

    public static lpc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((jpc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                lpc lpcVar = (lpc) obj2;
                if (lpcVar.b && lpcVar.b()) {
                    return lpcVar;
                }
            }
        }
        int size3 = arrayList.size();
        lpc lpcVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((jpc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                lpc lpcVar3 = (lpc) obj4;
                if (!lpcVar3.b && C0(lpcVar3.m) && (lpcVar2 == null || (i = lpcVar3.i * lpcVar3.j) > (i2 = lpcVar2.i * lpcVar2.j) || (i == i2 && lpcVar3.l < lpcVar2.l))) {
                    lpcVar2 = lpcVar3;
                }
            }
        }
        if (lpcVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((jpc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    lpc lpcVar4 = (lpc) obj6;
                    if (lpcVar2 == null || lpcVar2.i * lpcVar2.j > lpcVar4.i * lpcVar4.j || lpcVar4.l < lpcVar2.l) {
                        lpcVar2 = lpcVar4;
                    }
                }
            }
        }
        return lpcVar2;
    }

    public static lpc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((jpc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                lpc lpcVar = (lpc) obj2;
                if (lpcVar.b()) {
                    return lpcVar;
                }
            }
        }
        int size3 = arrayList.size();
        lpc lpcVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((jpc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                lpc lpcVar3 = (lpc) obj4;
                if (!lpcVar3.b && (lpcVar2 == null || lpcVar2.i * lpcVar2.j > lpcVar3.i * lpcVar3.j || lpcVar3.l < lpcVar2.l)) {
                    if (lpcVar3.i <= 900 && lpcVar3.j <= 900) {
                        lpcVar2 = lpcVar3;
                    }
                }
            }
        }
        if (lpcVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((jpc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    lpc lpcVar4 = (lpc) obj6;
                    if (lpcVar2 == null || lpcVar2.i * lpcVar2.j > lpcVar4.i * lpcVar4.j || lpcVar4.l < lpcVar2.l) {
                        lpcVar2 = lpcVar4;
                    }
                }
            }
        }
        return lpcVar2;
    }

    public static void m0(xa7 xa7Var, boolean z) {
        if (xa7Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(xa7.B0(xa7Var.k) + "_" + xa7Var.f1() + "loop", z).apply();
    }

    public static void n0(jpc jpcVar, xa7 xa7Var) {
        if (xa7Var == null) {
            return;
        }
        long B0 = xa7.B0(xa7Var.k);
        int f1 = xa7Var.f1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (jpcVar == null) {
            edit.remove(B0 + "_" + f1 + "q2");
        } else {
            String str = B0 + "_" + f1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(jpcVar.b);
            sb.append("x");
            sb.append(jpcVar.c);
            sb.append(jpcVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    public final void A0(float f) {
        o94 o94Var = this.d;
        if (o94Var != null) {
            o94Var.R(f);
        }
        o94 o94Var2 = this.e;
        if (o94Var2 != null) {
            o94Var2.R(f);
        }
    }

    public final void B0(rr3 rr3Var) {
        this.b = rr3Var;
        o94 o94Var = this.d;
        if (rr3Var != null) {
            o94Var.s0 = new wg2(rr3Var, (byte) 7);
        } else {
            o94Var.s0 = null;
        }
    }

    @Override // so8
    public final void F(a94 a94Var) {
        bm.f3(new alc(this, a94Var, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // so8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, boolean z) {
        o94 o94Var = this.d;
        if (o94Var != null) {
            boolean s = o94Var.s();
            int h = this.d.h();
            if (this.N != s || this.M != h) {
                this.K.onStateChanged(s, h);
                this.N = s;
                this.M = h;
            }
        }
        if (z && i == 3) {
            o94 o94Var2 = this.d;
            if (o94Var2 != null) {
                o94Var2.y1();
            }
            if (this.Y) {
                ov7.e().k(ov7.M4, this);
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
            gpc gpcVar = this.L;
            if (gpcVar != null) {
                gpcVar.v(false, null);
            }
        }
    }

    public final void I() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(zo8.c.a, 144179200);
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
            kf3 hpcVar = this.L != null ? new hpc(this, a.b) : new kf3(a.b);
            hpcVar.c = true;
            b94 b94Var = new b94(a.b);
            a7f.p(!b94Var.A);
            b94Var.c = new df3(hpcVar, (byte) 3);
            hg3 hg3Var = this.f;
            a7f.p(!b94Var.A);
            hg3Var.getClass();
            b94Var.e = new df3(hg3Var, b);
            b94Var.b(af3Var);
            a7f.p(!b94Var.A);
            b94Var.C = false;
            o94 a = b94Var.a();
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
                        o94 o94Var = this.d;
                        o94Var.y1();
                        o94Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.X ? 2 : 0);
        }
        if (this.y && this.e == null) {
            b94 b94Var2 = new b94(a.b);
            hg3 hg3Var2 = this.f;
            a7f.p(!b94Var2.A);
            hg3Var2.getClass();
            b94Var2.e = new df3(hg3Var2, b);
            b94Var2.b(af3Var);
            a7f.p(!b94Var2.A);
            b94Var2.C = false;
            o94 a2 = b94Var2.a();
            this.e = a2;
            a2.i0(new y00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new j40(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        o94 o94Var = this.d;
        if (o94Var != null) {
            return this.w ? o94Var.b0() : o94Var.getDuration();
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
            ArrayList arrayList3 = ((jpc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                lpc lpcVar = (lpc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(lpcVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = lpcVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                yj2 yj2Var2 = new yj2(str4, lpcVar.d, sb2);
                yj2Var2.e = str2;
                yj2Var2.f = str3;
                int i4 = lpcVar.i;
                int i5 = lpcVar.j;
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
        lpc lpcVar;
        TLRPC.Document document;
        o94 o94Var = this.d;
        if (o94Var == null) {
            return null;
        }
        if (!this.g0 && (lpcVar = this.Q) != null && (document = lpcVar.g) != null) {
            return document;
        }
        o94Var.y1();
        fs4 fs4Var = o94Var.S;
        long j = fs4Var == null ? 0L : fs4Var.p;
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
            ArrayList arrayList2 = ((jpc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                lpc lpcVar2 = (lpc) obj2;
                if (lpcVar2.c == j) {
                    return lpcVar2.g;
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
        o94 o94Var = this.d;
        if (o94Var != null) {
            return o94Var.n();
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
                                if (((lpc) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    o94 o94Var = this.d;
                    o94Var.y1();
                    fs4 fs4Var = o94Var.S;
                    if (fs4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            jpc Z = Z(i4);
                            if (!Z.a && fs4Var.A == Z.b && fs4Var.B == Z.c && fs4Var.k == ((int) Math.floor(((lpc) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                zf4.g(e, true);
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
        o94 o94Var = this.d;
        if (o94Var != null) {
            return o94Var.getDuration();
        }
        return 0L;
    }

    public final vhb V(vhb vhbVar) {
        if (vhbVar == null) {
            vhbVar = new vhb();
        }
        try {
            o94 o94Var = this.d;
            o94Var.y1();
            MediaFormat mediaFormat = ((ht6) o94Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    vhbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    vhbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return vhbVar;
    }

    public final jpc W(Boolean bool) {
        jpc jpcVar = null;
        for (int i = 0; i < Y(); i++) {
            jpc Z = Z(i);
            if (Z.a == bool.booleanValue() && (jpcVar == null || jpcVar.b * jpcVar.c < Z.b * Z.c)) {
                jpcVar = Z;
            }
        }
        return jpcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final jpc Z(int i) {
        ArrayList arrayList = this.O;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (jpc) this.O.get(i);
    }

    @Override // so8
    public final void b(iqc iqcVar) {
        if (Objects.equals(iqcVar, iqc.d)) {
            return;
        }
        this.K.onVideoSizeChanged(iqcVar.a, iqcVar.b, 0, iqcVar.c);
    }

    public final boolean c0() {
        if (this.y && this.J) {
            return true;
        }
        o94 o94Var = this.d;
        return o94Var != null && o94Var.s();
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
            ArrayList arrayList3 = ((jpc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                lpc lpcVar = (lpc) obj2;
                long j = lpcVar.c;
                Uri uri = lpcVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(lpcVar.e, lpcVar.f);
                if (lpcVar.f != null) {
                    this.R.add(lpcVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(lpcVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(lpcVar.i);
                    sb2.append("x");
                    sb2.append(lpcVar.j);
                    String str2 = lpcVar.m;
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
                        zs8.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (lpcVar.b() && lpcVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(lpcVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(lpcVar.a);
                    sb2.append("\"\n");
                    if (lpcVar.c()) {
                        sb2.append(lpcVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(lpcVar.e);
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

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ov7.M4 || ((mpc) objArr[0]) == this || !c0() || this.E) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final bi0 e0(long j, Uri uri, String str) {
        az6 az6Var;
        cz6 cz6Var;
        mu3 y;
        mu3 mu3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        vy6 vy6Var = new vy6();
        yy6 yy6Var = new yy6();
        List list = Collections.EMPTY_LIST;
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        az6 az6Var2 = new az6();
        dz6 dz6Var = dz6.d;
        a7f.p(yy6Var.b == null || yy6Var.a != null);
        if (uri != null) {
            zy6 zy6Var = yy6Var.a != null ? new zy6(yy6Var) : null;
            az6Var = az6Var2;
            cz6Var = new cz6(uri, null, zy6Var, null, list, null, fi9Var, -9223372036854775807L);
        } else {
            az6Var = az6Var2;
            cz6Var = null;
        }
        hz6 hz6Var = new hz6("", new xy6(vy6Var), cz6Var, new bz6(az6Var), pz6.M, dz6Var);
        if (j != 0) {
            m12 m12Var = new m12((Object) this, j, (byte) 15);
            u78 u78Var = new u78((Object) new zd3(), (byte) 21);
            Object obj = new Object();
            ohf ohfVar = new ohf((byte) 17);
            hz6Var.b.getClass();
            hz6Var.b.getClass();
            zy6 zy6Var2 = hz6Var.b.c;
            if (zy6Var2 == null) {
                mu3Var = mu3.u;
            } else {
                synchronized (obj) {
                    y = !zy6Var2.equals(null) ? s37.y(zy6Var2) : null;
                    y.getClass();
                }
                mu3Var = y;
            }
            return new g59(hz6Var, m12Var, u78Var, mu3Var, ohfVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new v57(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final ui9 a;
                    public ee3 b;
                    public ktf c;
                    public final oef f;
                    public final ohf j;
                    public final s37 i = new s37();
                    public final yc3 g = ie3.N;
                    public final en7 h = new en7((byte) 17);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new ui9(extendedDefaultDataSourceFactory);
                        byte b = 17;
                        this.f = new oef(b);
                        this.j = new ohf(b);
                    }

                    @Override // v57
                    public final v57 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // v57
                    public final v57 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // v57
                    public final v57 c(ktf ktfVar) {
                        this.c = ktfVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [vj2] */
                    @Override // v57
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final nn5 d(hz6 hz6Var2) {
                        hz6Var2.b.getClass();
                        ee3 ee3Var = this.b;
                        if (ee3Var == null) {
                            ee3Var = new ee3();
                            ee3Var.c = new ktf((byte) 17);
                            ee3Var.b = (byte) 3;
                            this.b = ee3Var;
                        }
                        ee3 ee3Var2 = ee3Var;
                        ktf ktfVar = this.c;
                        if (ktfVar != null) {
                            ee3Var2.c = ktfVar;
                        }
                        ee3Var2.a = this.d;
                        ee3Var2.b = this.e;
                        List list2 = hz6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        oef oefVar = this.f;
                        if (!isEmpty) {
                            oefVar = new vj2((Object) oefVar, (Object) list2, (byte) 28);
                        }
                        mu3 G = this.i.G(hz6Var2);
                        this.g.getClass();
                        ui9 ui9Var = this.a;
                        ohf ohfVar2 = this.j;
                        return new nn5(hz6Var2, ui9Var, ee3Var2, this.h, G, ohfVar2, new ie3(ui9Var, ohfVar2, oefVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.a0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(hz6Var);
        }
        if (!str.equals("dash")) {
            f59 f59Var = this.b0;
            if (f59Var == null) {
                f59Var = new f59(extendedDefaultDataSourceFactory, new zd3());
                this.b0 = f59Var;
            }
            return f59Var.d(hz6Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.Z;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new v57(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final vj2 a;
                public final aa3 b;
                public final s37 c;
                public final en7 d;
                public final ohf e;
                public final short f;
                public final int g;

                {
                    vj2 vj2Var = new vj2(extendedDefaultDataSourceFactory);
                    this.a = vj2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new s37();
                    this.e = new ohf((byte) 17);
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new en7((byte) 17);
                    ((w41) vj2Var.c).b = true;
                }

                @Override // v57
                public final v57 a() {
                    ((w41) this.a.c).b = true;
                    return this;
                }

                @Override // v57
                public final v57 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // v57
                public final v57 c(ktf ktfVar) {
                    ((w41) this.a.c).c = ktfVar;
                    return this;
                }

                @Override // v57
                public final bi0 d(hz6 hz6Var2) {
                    t68 t68Var;
                    hz6Var2.b.getClass();
                    t68 w83Var = new w83();
                    List list2 = hz6Var2.b.e;
                    if (list2.isEmpty()) {
                        t68Var = w83Var;
                    } else {
                        t68Var = new r37(w83Var, list2, false, (byte) 26);
                    }
                    return new d93(hz6Var2, this.b, t68Var, this.a, this.d, this.c.G(hz6Var2), this.e, this.f, this.g);
                }
            };
            this.Z = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(hz6Var);
    }

    public void f0() {
        this.J = false;
        o94 o94Var = this.d;
        if (o94Var != null) {
            o94Var.V(false);
        }
        o94 o94Var2 = this.e;
        if (o94Var2 != null) {
            o94Var2.V(false);
        }
        if (this.L != null) {
            this.c0.removeCallbacksAndMessages(null);
            this.L.v(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (!this.y || (this.I && this.H)) {
            o94 o94Var = this.d;
            if (o94Var != null) {
                o94Var.V(true);
            }
            o94 o94Var2 = this.e;
            if (o94Var2 != null) {
                o94Var2.V(true);
                return;
            }
            return;
        }
        o94 o94Var3 = this.d;
        if (o94Var3 != null) {
            o94Var3.V(false);
        }
        o94 o94Var4 = this.e;
        if (o94Var4 != null) {
            o94Var4.V(false);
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

    public final void j0(ArrayList arrayList, jpc jpcVar) {
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = jpcVar;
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
        this.f0 = (jpcVar == null || (arrayList2 = this.O) == null) ? -1 : arrayList2.indexOf(jpcVar);
        v0(true, jpcVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        vo6 vo6Var = null;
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
        vo6 vo6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            vo6 vo6Var3 = new vo6(e0(0L, uri3, str3));
            if (i == 0) {
                vo6Var = vo6Var3;
            } else {
                vo6Var2 = vo6Var3;
            }
        }
        this.d.n1(vo6Var, true);
        this.d.a();
        this.e.n1(vo6Var2, true);
        this.e.a();
        n0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        n0.remove(Integer.valueOf(this.a));
        o94 o94Var = this.d;
        if (o94Var != null) {
            o94Var.g1();
            this.d = null;
        }
        o94 o94Var2 = this.e;
        if (o94Var2 != null) {
            o94Var2.g1();
            this.e = null;
        }
        if (this.Y) {
            ov7.e().n(this, ov7.M4);
        }
    }

    @Override // so8
    public final void m(bcc bccVar) {
        li8 li8Var = this.k0;
        if (li8Var != null) {
            bm.f3(li8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // pk
    public final void onRenderedFirstFrame(ok okVar) {
        this.j0 = -9223372036854775807L;
        this.i0 = -9223372036854775807L;
        kpc kpcVar = this.K;
        if (kpcVar != null) {
            kpcVar.onRenderedFirstFrame(okVar);
        }
    }

    @Override // pk
    public final void onSeekStarted(ok okVar) {
        kpc kpcVar = this.K;
        if (kpcVar != null) {
            kpcVar.onSeekStarted(okVar);
        }
    }

    public final void p0(long j, boolean z) {
        o94 o94Var = this.d;
        if (o94Var != null) {
            o94Var.p1(z ? v7a.d : v7a.c);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.l0.add(runnable);
            }
            this.d.p1(z ? v7a.d : v7a.c);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.X != z) {
            this.X = z;
            o94 o94Var = this.d;
            if (o94Var != null) {
                o94Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        o94 o94Var = this.d;
        if (o94Var != null) {
            o94Var.R(z ? 0.0f : 1.0f);
        }
        o94 o94Var2 = this.e;
        if (o94Var2 != null) {
            o94Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            o94 o94Var = this.d;
            if (o94Var != null) {
                o94Var.V(false);
            }
            o94 o94Var2 = this.e;
            if (o94Var2 != null) {
                o94Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        o94 o94Var3 = this.d;
        if (o94Var3 != null) {
            o94Var3.V(z);
        }
        o94 o94Var4 = this.e;
        if (o94Var4 != null) {
            o94Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            o94 o94Var = this.d;
            if (o94Var != null) {
                o94Var.b(new fo8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, jpc jpcVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        ybc ybcVar;
        int i4;
        jpc jpcVar2;
        o94 o94Var = this.d;
        if (o94Var != null) {
            boolean k = o94Var.k();
            long n = this.d.n();
            if (!z) {
                this.j0 = n;
                this.i0 = this.d.getDuration();
            }
            this.P = jpcVar;
            hg3 hg3Var = this.f;
            int i5 = 0;
            if (jpcVar == null) {
                Uri d0 = d0(this.O);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        jpcVar2 = null;
                        break;
                    }
                    jpcVar2 = Z(i6);
                    if (jpcVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (jpcVar2 != null) {
                    ArrayList arrayList = jpcVar2.d;
                    if (arrayList.size() == 1 && ((lpc) arrayList.get(0)).b()) {
                        this.g0 = false;
                        this.e0 = true;
                        this.P = jpcVar2;
                        o94 o94Var2 = this.d;
                        lpc a = jpcVar2.a();
                        this.Q = a;
                        o94Var2.n1(e0(0L, a.d, "other"), false);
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
                    jpc W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.g0 = false;
                    this.P = W;
                    this.e0 = W.a;
                    o94 o94Var3 = this.d;
                    lpc a2 = W.a();
                    this.Q = a2;
                    o94Var3.n1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = k;
            } else {
                ArrayList arrayList2 = jpcVar.d;
                this.e0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.O) : null;
                if (d02 == null || arrayList2.size() == 1 || hg3Var.c == null) {
                    z2 = k;
                    this.g0 = false;
                    o94 o94Var4 = this.d;
                    lpc a3 = jpcVar.a();
                    this.Q = a3;
                    o94Var4.n1(e0(0L, a3.d, "other"), false);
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
                        lpc lpcVar = (lpc) arrayList2.get(i7);
                        try {
                            int indexOf = this.R.indexOf(lpcVar);
                            oy4 oy4Var = hg3Var.c;
                            int i9 = i5;
                            while (i9 < oy4Var.a) {
                                tbc tbcVar = ((tbc[]) oy4Var.c)[i9];
                                z3 = k;
                                int i10 = 0;
                                while (i10 < tbcVar.a) {
                                    try {
                                        sbc a4 = tbcVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                fs4 fs4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(fs4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    ybcVar = new ybc(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (fs4Var.A == lpcVar.i && fs4Var.B == lpcVar.j) {
                                                    ybcVar = new ybc(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                zf4.g(e, true);
                                                ybcVar = null;
                                                if (ybcVar != null) {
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
                                        zf4.g(e, true);
                                        ybcVar = null;
                                        if (ybcVar != null) {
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
                        ybcVar = null;
                        if (ybcVar != null) {
                            bg3Var2.H.put(ybcVar.a, ybcVar);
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
                li8 li8Var = this.k0;
                if (li8Var != null) {
                    bm.f3(li8Var);
                }
                n0.add(Integer.valueOf(this.a));
            }
        }
    }

    @Override // pk
    public final void w(ok okVar, lz6 lz6Var) {
        fs4 fs4Var;
        int i = lz6Var.b;
        if ((i == 0 || i == 2) && (fs4Var = lz6Var.c) != null) {
            long j = fs4Var.p;
            if (j == 0 || j == this.h0) {
                return;
            }
            this.h0 = j;
            li8 li8Var = this.k0;
            if (li8Var != null) {
                bm.f3(li8Var);
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        o94 o94Var = this.d;
        if (o94Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            o94Var.i0(new y00(i5, 0, i4, 1, false, 0, true), false);
        }
        o94 o94Var2 = this.e;
        if (o94Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            o94Var2.i0(new y00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            o94 o94Var = this.d;
            if (o94Var == null) {
                return;
            }
            o94Var.r1(surface);
        }
    }

    @Override // pk
    public final void y(ok okVar, int i) {
        if (i == 1) {
            kpc kpcVar = this.K;
            if (kpcVar != null) {
                kpcVar.onSeekFinished(okVar);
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
            o94 o94Var = this.d;
            if (o94Var == null) {
                return;
            }
            o94Var.y1();
            o94Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // so8
    public final void z(ecc eccVar) {
        li8 li8Var = this.k0;
        if (li8Var != null) {
            bm.f3(li8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            o94 o94Var = this.d;
            if (o94Var == null) {
                return;
            }
            o94Var.s1(textureView);
        }
    }

    @Override // so8
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override // so8
    public final void B(pz6 pz6Var) {
    }

    @Override // so8
    public final void C(pz6 pz6Var) {
    }

    @Override // so8
    public final void E(a94 a94Var) {
    }

    @Override // so8
    public final void G(fi9 fi9Var) {
    }

    @Override // so8
    public final void J(fo8 fo8Var) {
    }

    @Override // so8
    public final void K(qo8 qo8Var) {
    }

    @Override // so8
    public final void L(hm7 hm7Var) {
    }

    @Override // so8
    public final void P(boolean z) {
    }

    @Override // pk
    public final void a(lz6 lz6Var) {
    }

    @Override // so8
    public final void c(int i) {
    }

    @Override // so8
    public final void d(ro8 ro8Var) {
    }

    @Override // so8
    public final void e(int i) {
    }

    @Override // so8
    public final void f(boolean z) {
    }

    @Override // so8
    public final void g(int i) {
    }

    @Override // so8
    public final void h(int i) {
    }

    @Override // pk
    public final void i(kc3 kc3Var) {
    }

    @Override // so8
    public final void j(boolean z) {
    }

    @Override // so8
    public final void l(y00 y00Var) {
    }

    @Override // so8
    public final void o(boolean z) {
    }

    @Override // so8
    public final void q(float f) {
    }

    @Override // pk
    public final void s(iqc iqcVar) {
    }

    @Override // so8
    public final void t(int i) {
    }

    @Override // pk
    public final void u(a94 a94Var) {
    }

    @Override // so8
    public final void v(boolean z) {
    }

    @Override // so8
    public final void x(i73 i73Var) {
    }

    @Override // so8
    public final void D(a2c a2cVar, int i) {
    }

    @Override // so8
    public final void M(int i, int i2) {
    }

    @Override // pk
    public final void k(o94 o94Var, r37 r37Var) {
    }

    @Override // so8
    public final void p(int i, boolean z) {
    }

    @Override // so8
    public final void r(int i, hz6 hz6Var) {
    }

    @Override // so8
    public final void A(int i, to8 to8Var, to8 to8Var2) {
    }

    @Override // pk
    public final void n(ok okVar, int i, long j) {
    }

    public mpc() {
        this(true, false);
    }
}
