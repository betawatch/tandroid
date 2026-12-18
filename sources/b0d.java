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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class b0d implements pv8, fzc, qk, r18 {
    public static int r0;
    public static final HashSet s0 = new HashSet();
    public static HashMap t0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public zzc N;
    public vzc O;
    public int P;
    public boolean Q;
    public ArrayList R;
    public yzc S;
    public a0d T;
    public ArrayList U;
    public Uri V;
    public Uri W;
    public String X;
    public String Y;
    public boolean Z;
    public final int a;
    public boolean a0;
    public ju3 b;
    public final boolean b0;
    public boolean c;
    public DashMediaSource$Factory c0;
    public vc4 d;
    public HlsMediaSource$Factory d0;
    public vc4 e;
    public dc9 e0;
    public final fi3 f;
    public final Handler f0;
    public final boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public List h0;
    public v1b i0;
    public boolean j0;
    public int k0;
    public boolean l0;
    public long m0;
    public TextureView n;
    public long n0;
    public long o0;
    public hp8 p0;
    public final ArrayList q0;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public b0d(boolean z, boolean z2) {
        int i = r0;
        r0 = i + 1;
        this.a = i;
        this.f0 = new Handler(Looper.getMainLooper());
        this.j0 = false;
        this.k0 = -1;
        this.n0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        this.q0 = new ArrayList();
        this.g0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        fi3 fi3Var = new fi3(a.b, new c5g((byte) 13));
        this.f = fi3Var;
        if (z2) {
            ai3 ai3Var = fi3Var.f;
            ai3Var.getClass();
            zh3 zh3Var = new zh3(ai3Var);
            zh3Var.I.add(1);
            fi3Var.m(new ai3(zh3Var));
        }
        this.P = 1;
        this.b0 = z;
        if (z) {
            v18.e().a(this, v18.M4);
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
                        pj4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = t0;
            if (hashMap == null) {
                hashMap = new HashMap();
                t0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!ep7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && mz6.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                t0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                    }
                }
                t0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static a0d O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((yzc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                a0d a0dVar = (a0d) obj2;
                if (a0dVar.b()) {
                    return a0dVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        yzc yzcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!ep7.s1(i).q4.c3.f && arrayList != null) {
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
                    pj4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    a0d d = a0d.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            a0d a0dVar = (a0d) arrayList3.get(i5);
            String str2 = a0dVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(a0dVar.m) && !"hevc".equals(a0dVar.m) && !"h265".equals(a0dVar.m) && !"vp9".equals(a0dVar.m)) || D0(a0dVar.m))) {
                arrayList4.add(a0dVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((a0d) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            a0d a0dVar2 = (a0d) obj;
            if (a0dVar2.b) {
                arrayList6.add(new yzc(a0dVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        yzcVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    yzcVar = (yzc) obj2;
                    if (!yzcVar.a && yzcVar.b == a0dVar2.i && yzcVar.c == a0dVar2.j) {
                        break;
                    }
                }
                if (yzcVar == null || hwa.N0) {
                    arrayList6.add(new yzc(a0dVar2));
                } else {
                    yzcVar.d.add(a0dVar2);
                }
            }
        }
        return arrayList6;
    }

    public static a0d a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((yzc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                a0d a0dVar = (a0d) obj2;
                if (a0dVar.b && a0dVar.b()) {
                    return a0dVar;
                }
            }
        }
        int size3 = arrayList.size();
        a0d a0dVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((yzc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                a0d a0dVar3 = (a0d) obj4;
                if (!a0dVar3.b && D0(a0dVar3.m) && (a0dVar2 == null || (i = a0dVar3.i * a0dVar3.j) > (i2 = a0dVar2.i * a0dVar2.j) || (i == i2 && a0dVar3.l < a0dVar2.l))) {
                    a0dVar2 = a0dVar3;
                }
            }
        }
        if (a0dVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((yzc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    a0d a0dVar4 = (a0d) obj6;
                    if (a0dVar2 == null || a0dVar2.i * a0dVar2.j > a0dVar4.i * a0dVar4.j || a0dVar4.l < a0dVar2.l) {
                        a0dVar2 = a0dVar4;
                    }
                }
            }
        }
        return a0dVar2;
    }

    public static a0d b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((yzc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                a0d a0dVar = (a0d) obj2;
                if (a0dVar.b()) {
                    return a0dVar;
                }
            }
        }
        int size3 = arrayList.size();
        a0d a0dVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((yzc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                a0d a0dVar3 = (a0d) obj4;
                if (!a0dVar3.b && (a0dVar2 == null || a0dVar2.i * a0dVar2.j > a0dVar3.i * a0dVar3.j || a0dVar3.l < a0dVar2.l)) {
                    if (a0dVar3.i <= 900 && a0dVar3.j <= 900) {
                        a0dVar2 = a0dVar3;
                    }
                }
            }
        }
        if (a0dVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((yzc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    a0d a0dVar4 = (a0d) obj6;
                    if (a0dVar2 == null || a0dVar2.i * a0dVar2.j > a0dVar4.i * a0dVar4.j || a0dVar4.l < a0dVar2.l) {
                        a0dVar2 = a0dVar4;
                    }
                }
            }
        }
        return a0dVar2;
    }

    public static void m0(ug7 ug7Var, boolean z) {
        if (ug7Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(ug7.B0(ug7Var.k) + "_" + ug7Var.f1() + "loop", z).apply();
    }

    public static void n0(yzc yzcVar, ug7 ug7Var) {
        if (ug7Var == null) {
            return;
        }
        long B0 = ug7.B0(ug7Var.k);
        int f1 = ug7Var.f1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (yzcVar == null) {
            edit.remove(B0 + "_" + f1 + "q2");
        } else {
            String str = B0 + "_" + f1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(yzcVar.b);
            sb.append("x");
            sb.append(yzcVar.c);
            sb.append(yzcVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    @Override // pv8
    public final void A(ykc ykcVar) {
        hp8 hp8Var = this.p0;
        if (hp8Var != null) {
            cm.f3(hp8Var);
        }
    }

    public final void A0(List list) {
        this.h0 = list;
        if (this.i0 == null && list != null && !list.isEmpty()) {
            this.i0 = new v1b();
        }
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            vc4Var.r1(list);
            v1b v1bVar = this.i0;
            if (v1bVar != null) {
                this.d.s1(v1bVar);
            }
        }
    }

    public final void B0(float f) {
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            vc4Var.R(f);
        }
        vc4 vc4Var2 = this.e;
        if (vc4Var2 != null) {
            vc4Var2.R(f);
        }
    }

    public final void C0(ju3 ju3Var) {
        this.b = ju3Var;
        vc4 vc4Var = this.d;
        if (ju3Var != null) {
            vc4Var.s0 = new zh2(ju3Var, (byte) 6);
        } else {
            vc4Var.s0 = null;
        }
    }

    @Override // pv8
    public final void G(dc4 dc4Var) {
        cm.f3(new gyc(this, dc4Var, (byte) 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // pv8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(int i, boolean z) {
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            boolean s = vc4Var.s();
            int h = this.d.h();
            if (this.Q != s || this.P != h) {
                this.N.onStateChanged(s, h);
                this.Q = s;
                this.P = h;
            }
        }
        if (z && i == 3) {
            vc4 vc4Var2 = this.d;
            if (vc4Var2 != null) {
                vc4Var2.B1();
            }
            if (this.b0) {
                v18.e().k(v18.M4, this);
            }
        }
        if (!this.K && i == 3) {
            this.K = true;
            if (this.L && this.M) {
                g0();
            }
        }
        if (i != 3) {
            this.f0.removeCallbacksAndMessages(null);
            vzc vzcVar = this.O;
            if (vzcVar != null) {
                vzcVar.B(false, null);
            }
        }
    }

    public final long J() {
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            return this.w ? vc4Var.b0() : vc4Var.getDuration();
        }
        return 0L;
    }

    public final dl2 Q(String str, String str2, String str3) {
        if (this.R == null) {
            if (this.V == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.V.getQueryParameter("mime");
            bl2 bl2Var = new bl2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.V, concat);
            bl2Var.e = str2;
            bl2Var.f = str3;
            return new dl2(new cl2(bl2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.R;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((yzc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                a0d a0dVar = (a0d) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(a0dVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = a0dVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                bl2 bl2Var2 = new bl2(str4, a0dVar.d, sb2);
                bl2Var2.e = str2;
                bl2Var2.f = str3;
                int i4 = a0dVar.i;
                int i5 = a0dVar.j;
                bl2Var2.a = i4;
                bl2Var2.b = i5;
                arrayList.add(new cl2(bl2Var2));
                size = i3;
            }
        }
        return new dl2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        a0d a0dVar;
        TLRPC.Document document;
        vc4 vc4Var = this.d;
        if (vc4Var == null) {
            return null;
        }
        if (!this.l0 && (a0dVar = this.T) != null && (document = a0dVar.g) != null) {
            return document;
        }
        vc4Var.B1();
        ew4 ew4Var = vc4Var.S;
        long j = ew4Var == null ? 0L : ew4Var.p;
        if (j == 0 && this.l0) {
            j = this.m0;
        }
        if (j == 0 || (arrayList = this.R) == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((yzc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                a0d a0dVar2 = (a0d) obj2;
                if (a0dVar2.c == j) {
                    return a0dVar2.g;
                }
            }
        }
        return null;
    }

    public final long S() {
        long j = this.o0;
        if (j != -9223372036854775807L) {
            return j;
        }
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            return vc4Var.k();
        }
        return 0L;
    }

    public final int T() {
        if (this.k0 == -1) {
            try {
                if (this.j0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                if (this.d != null) {
                    TLRPC.Document R = this.l0 ? R() : null;
                    if (R != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            ArrayList arrayList = Z(i2).d;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((a0d) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    vc4 vc4Var = this.d;
                    vc4Var.B1();
                    ew4 ew4Var = vc4Var.S;
                    if (ew4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            yzc Z = Z(i4);
                            if (!Z.a && ew4Var.A == Z.b && ew4Var.B == Z.c && ew4Var.k == ((int) Math.floor(((a0d) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                pj4.g(e, true);
                return -1;
            }
        }
        return this.k0;
    }

    public final long U() {
        long j = this.n0;
        if (j != -9223372036854775807L) {
            return j;
        }
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            return vc4Var.getDuration();
        }
        return 0L;
    }

    public final zpb V(zpb zpbVar) {
        if (zpbVar == null) {
            zpbVar = new zpb();
        }
        try {
            vc4 vc4Var = this.d;
            vc4Var.B1();
            MediaFormat mediaFormat = ((gz6) vc4Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    zpbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    zpbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return zpbVar;
    }

    public final yzc W(Boolean bool) {
        yzc yzcVar = null;
        for (int i = 0; i < Y(); i++) {
            yzc Z = Z(i);
            if (Z.a == bool.booleanValue() && (yzcVar == null || yzcVar.b * yzcVar.c < Z.b * Z.c)) {
                yzcVar = Z;
            }
        }
        return yzcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.R;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final yzc Z(int i) {
        ArrayList arrayList = this.R;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (yzc) this.R.get(i);
    }

    @Override // pv8
    public final void b(b1d b1dVar) {
        if (Objects.equals(b1dVar, b1d.d)) {
            return;
        }
        this.N.onVideoSizeChanged(b1dVar.a, b1dVar.b, 0, b1dVar.c);
    }

    public final boolean c0() {
        if (this.y && this.M) {
            return true;
        }
        vc4 vc4Var = this.d;
        return vc4Var != null && vc4Var.s();
    }

    public final Uri d0(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("#EXTM3U\n#EXT-X-VERSION:6\n#EXT-X-INDEPENDENT-SEGMENTS\n\n");
        this.U = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList3 = ((yzc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                a0d a0dVar = (a0d) obj2;
                long j = a0dVar.c;
                Uri uri = a0dVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(a0dVar.e, a0dVar.f);
                if (a0dVar.f != null) {
                    this.U.add(a0dVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(a0dVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(a0dVar.i);
                    sb2.append("x");
                    sb2.append(a0dVar.j);
                    String str2 = a0dVar.m;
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
                        wz8.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (a0dVar.b() && a0dVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(a0dVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(a0dVar.a);
                    sb2.append("\"\n");
                    if (a0dVar.c()) {
                        sb2.append(a0dVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(a0dVar.e);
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

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.M4 || ((b0d) objArr[0]) == this || !c0() || this.H) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final ni0 e0(long j, Uri uri, String str) {
        z47 z47Var;
        b57 b57Var;
        dx3 l;
        dx3 dx3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        u47 u47Var = new u47();
        x47 x47Var = new x47();
        List list = Collections.EMPTY_LIST;
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        z47 z47Var2 = new z47();
        c57 c57Var = c57.d;
        nif.q(x47Var.b == null || x47Var.a != null);
        if (uri != null) {
            y47 y47Var = x47Var.a != null ? new y47(x47Var) : null;
            z47Var = z47Var2;
            b57Var = new b57(uri, null, y47Var, null, list, null, hp9Var, -9223372036854775807L);
        } else {
            z47Var = z47Var2;
            b57Var = null;
        }
        g57 g57Var = new g57("", new w47(u47Var), b57Var, new a57(z47Var), o57.M, c57Var);
        if (j != 0) {
            o22 o22Var = new o22((Object) this, j, (byte) 17);
            td8 td8Var = new td8(new uf3(), (byte) 23);
            Object obj = new Object();
            ewe eweVar = new ewe();
            g57Var.b.getClass();
            g57Var.b.getClass();
            y47 y47Var2 = g57Var.b.c;
            if (y47Var2 == null) {
                dx3Var = dx3.u;
            } else {
                synchronized (obj) {
                    l = !y47Var2.equals(null) ? re3.l(y47Var2) : null;
                    l.getClass();
                }
                dx3Var = l;
            }
            return new ec9(g57Var, o22Var, td8Var, dx3Var, eweVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.d0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new rb7(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final ha5 a;
                    public zf3 b;
                    public jsf c;
                    public final re3 i = new re3((byte) 2);
                    public final bt7 f = new bt7();
                    public final ie3 g = dg3.Q;
                    public final ewe j = new ewe();
                    public final en2 h = new en2((byte) 18);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new ha5(extendedDefaultDataSourceFactory);
                    }

                    @Override // rb7
                    public final rb7 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // rb7
                    public final rb7 b(jsf jsfVar) {
                        this.c = jsfVar;
                        return this;
                    }

                    @Override // rb7
                    public final rb7 c() {
                        this.e = (byte) 3;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [bb4] */
                    @Override // rb7
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final ks5 d(g57 g57Var2) {
                        g57Var2.b.getClass();
                        zf3 zf3Var = this.b;
                        if (zf3Var == null) {
                            zf3Var = new zf3();
                            zf3Var.c = new jsf((byte) 18);
                            zf3Var.b = (byte) 3;
                            this.b = zf3Var;
                        }
                        zf3 zf3Var2 = zf3Var;
                        jsf jsfVar = this.c;
                        if (jsfVar != null) {
                            zf3Var2.c = jsfVar;
                        }
                        zf3Var2.a = this.d;
                        zf3Var2.b = this.e;
                        List list2 = g57Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        bt7 bt7Var = this.f;
                        if (!isEmpty) {
                            bt7Var = new bb4(bt7Var, list2, (byte) 2);
                        }
                        dx3 s = this.i.s(g57Var2);
                        this.g.getClass();
                        ha5 ha5Var = this.a;
                        ewe eweVar2 = this.j;
                        return new ks5(g57Var2, ha5Var, zf3Var2, this.h, s, eweVar2, new dg3(ha5Var, eweVar2, bt7Var), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.d0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(g57Var);
        }
        if (!str.equals("dash")) {
            dc9 dc9Var = this.e0;
            if (dc9Var == null) {
                dc9Var = new dc9(extendedDefaultDataSourceFactory, new uf3());
                this.e0 = dc9Var;
            }
            return dc9Var.d(g57Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.c0;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new rb7(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final o97 a;
                public final gb3 b;
                public final re3 c;
                public final en2 d;
                public final ewe e;
                public final short f;
                public final int g;

                {
                    n51 n51Var = new n51((byte) 0);
                    n51Var.c = new jsf((byte) 18);
                    o97 o97Var = new o97();
                    o97Var.b = n51Var;
                    o97Var.a = extendedDefaultDataSourceFactory;
                    this.a = o97Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new re3((byte) 2);
                    this.e = new ewe();
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new en2((byte) 18);
                    ((n51) o97Var.b).b = true;
                }

                @Override // rb7
                public final rb7 a() {
                    ((n51) this.a.b).b = true;
                    return this;
                }

                @Override // rb7
                public final rb7 b(jsf jsfVar) {
                    ((n51) this.a.b).c = jsfVar;
                    return this;
                }

                @Override // rb7
                public final rb7 c() {
                    Object obj2 = this.a.b;
                    return this;
                }

                @Override // rb7
                public final ni0 d(g57 g57Var2) {
                    g57Var2.b.getClass();
                    nd8 ca3Var = new ca3();
                    List list2 = g57Var2.b.e;
                    return new ja3(g57Var2, this.b, !list2.isEmpty() ? new o97(ca3Var, list2, false) : ca3Var, this.a, this.d, this.c.s(g57Var2), this.e, this.f, this.g);
                }
            };
            this.c0 = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(g57Var);
    }

    public void f0() {
        this.M = false;
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            vc4Var.V(false);
        }
        vc4 vc4Var2 = this.e;
        if (vc4Var2 != null) {
            vc4Var2.V(false);
        }
        if (this.O != null) {
            this.f0.removeCallbacksAndMessages(null);
            this.O.B(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (!this.y || (this.L && this.K)) {
            vc4 vc4Var = this.d;
            if (vc4Var != null) {
                vc4Var.V(true);
            }
            vc4 vc4Var2 = this.e;
            if (vc4Var2 != null) {
                vc4Var2.V(true);
                return;
            }
            return;
        }
        vc4 vc4Var3 = this.d;
        if (vc4Var3 != null) {
            vc4Var3.V(false);
        }
        vc4 vc4Var4 = this.e;
        if (vc4Var4 != null) {
            vc4Var4.V(false);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        this.R = null;
        this.S = null;
        this.T = null;
        this.m0 = 0L;
        this.V = uri;
        this.X = str;
        this.W = null;
        this.Y = null;
        boolean z = false;
        this.Z = false;
        this.j0 = false;
        this.l0 = false;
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

    public final void j0(ArrayList arrayList, yzc yzcVar) {
        ArrayList arrayList2;
        this.R = arrayList;
        this.S = yzcVar;
        this.T = null;
        this.m0 = 0L;
        this.V = null;
        this.X = "hls";
        this.W = null;
        this.Y = null;
        this.Z = false;
        this.j0 = false;
        this.K = false;
        this.y = false;
        this.J = null;
        this.w = true;
        z();
        this.l0 = false;
        this.k0 = (yzcVar == null || (arrayList2 = this.R) == null) ? -1 : arrayList2.indexOf(yzcVar);
        v0(true, yzcVar);
        if (this.j0) {
            this.k0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        gu6 gu6Var = null;
        this.R = null;
        this.S = null;
        this.T = null;
        this.m0 = 0L;
        this.V = uri;
        this.W = uri2;
        this.X = str;
        this.Y = str2;
        this.Z = true;
        this.l0 = false;
        this.y = true;
        this.L = false;
        this.K = false;
        z();
        gu6 gu6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            gu6 gu6Var3 = new gu6(e0(0L, uri3, str3));
            if (i == 0) {
                gu6Var = gu6Var3;
            } else {
                gu6Var2 = gu6Var3;
            }
        }
        this.d.o1(gu6Var, true);
        this.d.d();
        this.e.o1(gu6Var2, true);
        this.e.d();
        s0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        s0.remove(Integer.valueOf(this.a));
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            vc4Var.h1();
            this.d = null;
        }
        vc4 vc4Var2 = this.e;
        if (vc4Var2 != null) {
            vc4Var2.h1();
            this.e = null;
        }
        if (this.b0) {
            v18.e().n(this, v18.M4);
        }
    }

    @Override // pv8
    public final void n(wkc wkcVar) {
        hp8 hp8Var = this.p0;
        if (hp8Var != null) {
            cm.f3(hp8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // qk
    public final void onRenderedFirstFrame(pk pkVar) {
        this.o0 = -9223372036854775807L;
        this.n0 = -9223372036854775807L;
        zzc zzcVar = this.N;
        if (zzcVar != null) {
            zzcVar.onRenderedFirstFrame(pkVar);
        }
    }

    @Override // qk
    public final void onSeekStarted(pk pkVar) {
        zzc zzcVar = this.N;
        if (zzcVar != null) {
            zzcVar.onSeekStarted(pkVar);
        }
    }

    public final void p0(long j, boolean z) {
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            vc4Var.q1(z ? tfa.d : tfa.c);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.q0.add(runnable);
            }
            this.d.q1(z ? tfa.d : tfa.c);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.a0 != z) {
            this.a0 = z;
            vc4 vc4Var = this.d;
            if (vc4Var != null) {
                vc4Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            vc4Var.R(z ? 0.0f : 1.0f);
        }
        vc4 vc4Var2 = this.e;
        if (vc4Var2 != null) {
            vc4Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            vc4 vc4Var = this.d;
            if (vc4Var != null) {
                vc4Var.V(false);
            }
            vc4 vc4Var2 = this.e;
            if (vc4Var2 != null) {
                vc4Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        vc4 vc4Var3 = this.d;
        if (vc4Var3 != null) {
            vc4Var3.V(z);
        }
        vc4 vc4Var4 = this.e;
        if (vc4Var4 != null) {
            vc4Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            vc4 vc4Var = this.d;
            if (vc4Var != null) {
                vc4Var.b(new bv8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    @Override // qk
    public final void v(pk pkVar, k57 k57Var) {
        ew4 ew4Var;
        int i = k57Var.b;
        if ((i == 0 || i == 2) && (ew4Var = k57Var.c) != null) {
            long j = ew4Var.p;
            if (j == 0 || j == this.m0) {
                return;
            }
            this.m0 = j;
            hp8 hp8Var = this.p0;
            if (hp8Var != null) {
                cm.f3(hp8Var);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, yzc yzcVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        tkc tkcVar;
        int i4;
        yzc yzcVar2;
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            boolean g = vc4Var.g();
            long k = this.d.k();
            if (!z) {
                this.o0 = k;
                this.n0 = this.d.getDuration();
            }
            this.S = yzcVar;
            fi3 fi3Var = this.f;
            int i5 = 0;
            if (yzcVar == null) {
                Uri d0 = d0(this.R);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        yzcVar2 = null;
                        break;
                    }
                    yzcVar2 = Z(i6);
                    if (yzcVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (yzcVar2 != null) {
                    ArrayList arrayList = yzcVar2.d;
                    if (arrayList.size() == 1 && ((a0d) arrayList.get(0)).b()) {
                        this.l0 = false;
                        this.j0 = true;
                        this.S = yzcVar2;
                        vc4 vc4Var2 = this.d;
                        a0d a = yzcVar2.a();
                        this.T = a;
                        vc4Var2.o1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = g;
                    }
                }
                if (d0 != null) {
                    this.j0 = false;
                    ai3 ai3Var = fi3Var.f;
                    ai3Var.getClass();
                    zh3 zh3Var = new zh3(ai3Var);
                    zh3Var.c();
                    fi3Var.m(new ai3(zh3Var));
                    if (!this.l0) {
                        this.l0 = true;
                        this.T = null;
                        this.m0 = 0L;
                        this.d.o1(e0(0L, d0, "hls"), false);
                    }
                    z2 = g;
                } else {
                    yzc W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.l0 = false;
                    this.S = W;
                    this.j0 = W.a;
                    vc4 vc4Var3 = this.d;
                    a0d a2 = W.a();
                    this.T = a2;
                    vc4Var3.o1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = g;
            } else {
                ArrayList arrayList2 = yzcVar.d;
                this.j0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.R) : null;
                if (d02 == null || arrayList2.size() == 1 || fi3Var.c == null) {
                    z2 = g;
                    this.l0 = false;
                    vc4 vc4Var4 = this.d;
                    a0d a3 = yzcVar.a();
                    this.T = a3;
                    vc4Var4.o1(e0(0L, a3.d, "other"), false);
                    i5 = 1;
                } else {
                    if (this.l0) {
                        i = 0;
                    } else {
                        this.l0 = true;
                        this.T = null;
                        this.m0 = 0L;
                        this.d.o1(e0(0L, d02, "hls"), false);
                        i = 1;
                    }
                    ai3 ai3Var2 = fi3Var.f;
                    ai3Var2.getClass();
                    zh3 zh3Var2 = new zh3(ai3Var2);
                    zh3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        a0d a0dVar = (a0d) arrayList2.get(i7);
                        try {
                            int indexOf = this.U.indexOf(a0dVar);
                            u25 u25Var = fi3Var.c;
                            int i9 = i5;
                            while (i9 < u25Var.a) {
                                okc okcVar = ((okc[]) u25Var.c)[i9];
                                z3 = g;
                                int i10 = 0;
                                while (i10 < okcVar.a) {
                                    try {
                                        nkc a4 = okcVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                ew4 ew4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(ew4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    tkcVar = new tkc(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (ew4Var.A == a0dVar.i && ew4Var.B == a0dVar.j) {
                                                    tkcVar = new tkc(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                pj4.g(e, true);
                                                tkcVar = null;
                                                if (tkcVar != null) {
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
                                        pj4.g(e, true);
                                        tkcVar = null;
                                        if (tkcVar != null) {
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
                        tkcVar = null;
                        if (tkcVar != null) {
                            zh3Var2.H.put(tkcVar.a, tkcVar);
                        }
                        i = i2;
                        i7 = i8;
                        g = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = g;
                    fi3Var.m(new ai3(zh3Var2));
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
                hp8 hp8Var = this.p0;
                if (hp8Var != null) {
                    cm.f3(hp8Var);
                }
                s0.add(Integer.valueOf(this.a));
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        vc4 vc4Var = this.d;
        if (vc4Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            vc4Var.i0(new e10(i5, 0, i4, 1, false, 0, true), false);
        }
        vc4 vc4Var2 = this.e;
        if (vc4Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            vc4Var2.i0(new e10(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    @Override // qk
    public final void x(pk pkVar, int i) {
        if (i == 1) {
            zzc zzcVar = this.N;
            if (zzcVar != null) {
                zzcVar.onSeekFinished(pkVar);
            }
            ArrayList arrayList = this.q0;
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

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            vc4 vc4Var = this.d;
            if (vc4Var == null) {
                return;
            }
            vc4Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            vc4 vc4Var = this.d;
            if (vc4Var == null) {
                return;
            }
            vc4Var.B1();
            vc4Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    public final void z() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(wv8.c.a, 144179200);
        wg0 wg0Var = new wg0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        ug3.a(i2, 0, "bufferForPlaybackMs", "0");
        ug3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        ug3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        ug3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        ug3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        ug3.a(0, 0, "backBufferDurationMs", "0");
        ug3 ug3Var = new ug3(wg0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 4;
        if (this.d == null) {
            gh3 wzcVar = this.O != null ? new wzc(this, a.b) : new gh3(a.b);
            wzcVar.c = true;
            ec4 ec4Var = new ec4(a.b);
            nif.q(!ec4Var.A);
            ec4Var.c = new xg3(wzcVar, b);
            ec4Var.d(this.f);
            ec4Var.c(ug3Var);
            ec4Var.b();
            vc4 a = ec4Var.a();
            this.d = a;
            List list = this.h0;
            if (list != null) {
                a.r1(list);
            }
            v1b v1bVar = this.i0;
            if (v1bVar != null) {
                this.d.s1(v1bVar);
            }
            this.d.i0(new e10(3, 0, 1, 1, false, 0, true), false);
            je3 je3Var = this.d.s;
            je3Var.getClass();
            je3Var.f.a(this);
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
                        vc4 vc4Var = this.d;
                        vc4Var.B1();
                        vc4Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.a0 ? 2 : 0);
        }
        if (this.y && this.e == null) {
            ec4 ec4Var2 = new ec4(a.b);
            ec4Var2.d(this.f);
            ec4Var2.c(ug3Var);
            ec4Var2.b();
            vc4 a2 = ec4Var2.a();
            this.e = a2;
            a2.i0(new e10(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new t40(this, b));
            this.e.V(this.x);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            vc4 vc4Var = this.d;
            if (vc4Var == null) {
                return;
            }
            vc4Var.v1(textureView);
        }
    }

    @Override // pv8
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override // pv8
    public final void C(o57 o57Var) {
    }

    @Override // pv8
    public final void D(o57 o57Var) {
    }

    @Override // pv8
    public final void F(dc4 dc4Var) {
    }

    @Override // pv8
    public final void H(hp9 hp9Var) {
    }

    @Override // pv8
    public final void K(bv8 bv8Var) {
    }

    @Override // pv8
    public final void L(nv8 nv8Var) {
    }

    @Override // pv8
    public final void M(es7 es7Var) {
    }

    @Override // pv8
    public final void P(boolean z) {
    }

    @Override // qk
    public final void a(k57 k57Var) {
    }

    @Override // pv8
    public final void c(int i) {
    }

    @Override // pv8
    public final void d(ov8 ov8Var) {
    }

    @Override // pv8
    public final void e(boolean z) {
    }

    @Override // pv8
    public final void f(int i) {
    }

    @Override // pv8
    public final void g(int i) {
    }

    @Override // pv8
    public final void h(int i) {
    }

    @Override // qk
    public final void i(ud3 ud3Var) {
    }

    @Override // pv8
    public final void j(boolean z) {
    }

    @Override // pv8
    public final void l(e10 e10Var) {
    }

    @Override // qk
    public final void o(b1d b1dVar) {
    }

    @Override // pv8
    public final void p(boolean z) {
    }

    @Override // pv8
    public final void r(float f) {
    }

    @Override // qk
    public final void t(dc4 dc4Var) {
    }

    @Override // pv8
    public final void u(int i) {
    }

    @Override // pv8
    public final void w(boolean z) {
    }

    @Override // pv8
    public final void y(l83 l83Var) {
    }

    @Override // pv8
    public final void E(uac uacVar, int i) {
    }

    @Override // pv8
    public final void N(int i, int i2) {
    }

    @Override // qk
    public final void k(vc4 vc4Var, o97 o97Var) {
    }

    @Override // pv8
    public final void q(int i, boolean z) {
    }

    @Override // pv8
    public final void s(int i, g57 g57Var) {
    }

    @Override // pv8
    public final void B(int i, qv8 qv8Var, qv8 qv8Var2) {
    }

    @Override // qk
    public final void m(pk pkVar, int i, long j) {
    }

    public b0d() {
        this(true, false);
    }
}
