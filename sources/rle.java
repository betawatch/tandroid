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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class rle implements xw8, vke, ol, a38 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public ple N;
    public lle O;
    public gc9 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public ole T;
    public qle U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public kv3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public td4 d;
    public DashMediaSource$Factory d0;
    public td4 e;
    public HlsMediaSource$Factory e0;
    public final bj3 f;
    public rd9 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public b3b j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public qq8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public rle(boolean z, boolean z2) {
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
        bj3 bj3Var = new bj3(a.b, new vqh((byte) 13));
        this.f = bj3Var;
        if (z2) {
            wi3 wi3Var = bj3Var.f;
            wi3Var.getClass();
            vi3 vi3Var = new vi3(wi3Var);
            vi3Var.I.add(1);
            bj3Var.m(new wi3(vi3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            e38.e().a(this, e38.Q4);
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
                        mk4.g(e, true);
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
            if (!kq7.g1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && p07.i(codecInfoAt, concat)) {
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

    public static qle O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ole) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                qle qleVar = (qle) obj2;
                if (qleVar.b()) {
                    return qleVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        ole oleVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!kq7.w1(i).r4.j3.f && arrayList != null) {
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
                    mk4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    qle d = qle.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            qle qleVar = (qle) arrayList3.get(i5);
            String str2 = qleVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(qleVar.m) && !"hevc".equals(qleVar.m) && !"h265".equals(qleVar.m) && !"vp9".equals(qleVar.m)) || D0(qleVar.m))) {
                arrayList4.add(qleVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((qle) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            qle qleVar2 = (qle) obj;
            if (qleVar2.b) {
                arrayList6.add(new ole(qleVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        oleVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    oleVar = (ole) obj2;
                    if (!oleVar.a && oleVar.b == qleVar2.i && oleVar.c == qleVar2.j) {
                        break;
                    }
                }
                if (oleVar == null || pxa.N0) {
                    arrayList6.add(new ole(qleVar2));
                } else {
                    oleVar.d.add(qleVar2);
                }
            }
        }
        return arrayList6;
    }

    public static qle a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((ole) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                qle qleVar = (qle) obj2;
                if (qleVar.b && qleVar.b()) {
                    return qleVar;
                }
            }
        }
        int size3 = arrayList.size();
        qle qleVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((ole) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                qle qleVar3 = (qle) obj4;
                if (!qleVar3.b && D0(qleVar3.m) && (qleVar2 == null || (i = qleVar3.i * qleVar3.j) > (i2 = qleVar2.i * qleVar2.j) || (i == i2 && qleVar3.l < qleVar2.l))) {
                    qleVar2 = qleVar3;
                }
            }
        }
        if (qleVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((ole) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    qle qleVar4 = (qle) obj6;
                    if (qleVar2 == null || qleVar2.i * qleVar2.j > qleVar4.i * qleVar4.j || qleVar4.l < qleVar2.l) {
                        qleVar2 = qleVar4;
                    }
                }
            }
        }
        return qleVar2;
    }

    public static qle b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ole) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                qle qleVar = (qle) obj2;
                if (qleVar.b()) {
                    return qleVar;
                }
            }
        }
        int size3 = arrayList.size();
        qle qleVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((ole) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                qle qleVar3 = (qle) obj4;
                if (!qleVar3.b && (qleVar2 == null || qleVar2.i * qleVar2.j > qleVar3.i * qleVar3.j || qleVar3.l < qleVar2.l)) {
                    if (qleVar3.i <= 900 && qleVar3.j <= 900) {
                        qleVar2 = qleVar3;
                    }
                }
            }
        }
        if (qleVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((ole) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    qle qleVar4 = (qle) obj6;
                    if (qleVar2 == null || qleVar2.i * qleVar2.j > qleVar4.i * qleVar4.j || qleVar4.l < qleVar2.l) {
                        qleVar2 = qleVar4;
                    }
                }
            }
        }
        return qleVar2;
    }

    public static void m0(vh7 vh7Var, boolean z) {
        if (vh7Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(vh7.E0(vh7Var.k) + "_" + vh7Var.i1() + "loop", z).apply();
    }

    public static void n0(ole oleVar, vh7 vh7Var) {
        if (vh7Var == null) {
            return;
        }
        long E0 = vh7.E0(vh7Var.k);
        int i1 = vh7Var.i1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (oleVar == null) {
            edit.remove(E0 + "_" + i1 + "q2");
        } else {
            String str = E0 + "_" + i1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(oleVar.b);
            sb.append("x");
            sb.append(oleVar.c);
            sb.append(oleVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    @Override // xw8
    public final void A(g6e g6eVar) {
        qq8 qq8Var = this.q0;
        if (qq8Var != null) {
            an.h3(qq8Var);
        }
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new b3b();
        }
        td4 td4Var = this.d;
        if (td4Var != null) {
            td4Var.r1(list);
            b3b b3bVar = this.j0;
            if (b3bVar != null) {
                this.d.s1(b3bVar);
            }
        }
    }

    public final void B0(float f) {
        td4 td4Var = this.d;
        if (td4Var != null) {
            td4Var.R(f);
        }
        td4 td4Var2 = this.e;
        if (td4Var2 != null) {
            td4Var2.R(f);
        }
    }

    public final void C0(kv3 kv3Var) {
        this.b = kv3Var;
        td4 td4Var = this.d;
        if (kv3Var != null) {
            td4Var.s0 = new ui2(kv3Var, (byte) 6);
        } else {
            td4Var.s0 = null;
        }
    }

    @Override // xw8
    public final void G(cd4 cd4Var) {
        an.h3(new mge(this, cd4Var, (byte) 13));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // xw8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(int i, boolean z) {
        td4 td4Var = this.d;
        if (td4Var != null) {
            boolean s = td4Var.s();
            int h = this.d.h();
            if (this.R != s || this.Q != h) {
                this.N.onStateChanged(s, h);
                this.R = s;
                this.Q = h;
            }
        }
        if (z && i == 3) {
            td4 td4Var2 = this.d;
            if (td4Var2 != null) {
                td4Var2.B1();
            }
            if (this.c0) {
                e38.e().k(e38.Q4, this);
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
            lle lleVar = this.O;
            if (lleVar != null) {
                lleVar.m(false, null);
            }
        }
    }

    public final long J() {
        td4 td4Var = this.d;
        if (td4Var != null) {
            return this.w ? td4Var.b0() : td4Var.getDuration();
        }
        return 0L;
    }

    public final xl2 Q(String str, String str2, String str3) {
        if (this.S == null) {
            if (this.W == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.W.getQueryParameter("mime");
            vl2 vl2Var = new vl2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.W, concat);
            vl2Var.e = str2;
            vl2Var.f = str3;
            return new xl2(new wl2(vl2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((ole) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                qle qleVar = (qle) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(qleVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = qleVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                vl2 vl2Var2 = new vl2(str4, qleVar.d, sb2);
                vl2Var2.e = str2;
                vl2Var2.f = str3;
                int i4 = qleVar.i;
                int i5 = qleVar.j;
                vl2Var2.a = i4;
                vl2Var2.b = i5;
                arrayList.add(new wl2(vl2Var2));
                size = i3;
            }
        }
        return new xl2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        qle qleVar;
        TLRPC.Document document;
        td4 td4Var = this.d;
        if (td4Var == null) {
            return null;
        }
        if (!this.m0 && (qleVar = this.U) != null && (document = qleVar.g) != null) {
            return document;
        }
        td4Var.B1();
        cx4 cx4Var = td4Var.S;
        long j = cx4Var == null ? 0L : cx4Var.p;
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
            ArrayList arrayList2 = ((ole) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                qle qleVar2 = (qle) obj2;
                if (qleVar2.c == j) {
                    return qleVar2.g;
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
        td4 td4Var = this.d;
        if (td4Var != null) {
            return td4Var.j();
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
                                if (((qle) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    td4 td4Var = this.d;
                    td4Var.B1();
                    cx4 cx4Var = td4Var.S;
                    if (cx4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            ole Z = Z(i4);
                            if (!Z.a && cx4Var.A == Z.b && cx4Var.B == Z.c && cx4Var.k == ((int) Math.floor(((qle) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                mk4.g(e, true);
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
        td4 td4Var = this.d;
        if (td4Var != null) {
            return td4Var.getDuration();
        }
        return 0L;
    }

    public final trb V(trb trbVar) {
        if (trbVar == null) {
            trbVar = new trb();
        }
        try {
            td4 td4Var = this.d;
            td4Var.B1();
            MediaFormat mediaFormat = ((j07) td4Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    trbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    trbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return trbVar;
    }

    public final ole W(Boolean bool) {
        ole oleVar = null;
        for (int i = 0; i < Y(); i++) {
            ole Z = Z(i);
            if (Z.a == bool.booleanValue() && (oleVar == null || oleVar.b * oleVar.c < Z.b * Z.c)) {
                oleVar = Z;
            }
        }
        return oleVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final ole Z(int i) {
        ArrayList arrayList = this.S;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (ole) this.S.get(i);
    }

    @Override // xw8
    public final void b(rme rmeVar) {
        if (Objects.equals(rmeVar, rme.d)) {
            return;
        }
        this.N.onVideoSizeChanged(rmeVar.a, rmeVar.b, 0, rmeVar.c);
    }

    public final boolean c0() {
        if (this.y && this.M) {
            return true;
        }
        td4 td4Var = this.d;
        return td4Var != null && td4Var.s();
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
            ArrayList arrayList3 = ((ole) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                qle qleVar = (qle) obj2;
                long j = qleVar.c;
                Uri uri = qleVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(qleVar.e, qleVar.f);
                if (qleVar.f != null) {
                    this.V.add(qleVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(qleVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(qleVar.i);
                    sb2.append("x");
                    sb2.append(qleVar.j);
                    String str2 = qleVar.m;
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
                        g19.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (qleVar.b() && qleVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(qleVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(qleVar.a);
                    sb2.append("\"\n");
                    if (qleVar.c()) {
                        sb2.append(qleVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(qleVar.e);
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.Q4 || ((rle) objArr[0]) == this || !c0() || this.H) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final kj0 e0(long j, Uri uri, String str) {
        e67 e67Var;
        g67 g67Var;
        fy3 j2;
        fy3 fy3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        z57 z57Var = new z57();
        c67 c67Var = new c67();
        List list = Collections.EMPTY_LIST;
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        e67 e67Var2 = new e67();
        h67 h67Var = h67.d;
        i4h.q(c67Var.b == null || c67Var.a != null);
        if (uri != null) {
            d67 d67Var = c67Var.a != null ? new d67(c67Var) : null;
            e67Var = e67Var2;
            g67Var = new g67(uri, null, d67Var, null, list, null, tq9Var, -9223372036854775807L);
        } else {
            e67Var = e67Var2;
            g67Var = null;
        }
        l67 l67Var = new l67("", new b67(z57Var), g67Var, new f67(e67Var), t67.M, h67Var);
        if (j != 0) {
            e32 e32Var = new e32((Object) this, j, (byte) 17);
            ha8 ha8Var = new ha8(new qg3(), (byte) 27);
            Object obj = new Object();
            yhg yhgVar = new yhg();
            l67Var.b.getClass();
            l67Var.b.getClass();
            d67 d67Var2 = l67Var.b.c;
            if (d67Var2 == null) {
                fy3Var = fy3.u;
            } else {
                synchronized (obj) {
                    j2 = !d67Var2.equals(null) ? t63.j(d67Var2) : null;
                    j2.getClass();
                }
                fy3Var = j2;
            }
            return new sd9(l67Var, e32Var, ha8Var, fy3Var, yhgVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new wc7(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final xv6 a;
                    public vg3 b;
                    public ceh c;
                    public final t63 i = new t63((byte) 3);
                    public final ju7 f = new ju7();
                    public final ef3 g = zg3.Q;
                    public final yhg j = new yhg();
                    public final zn2 h = new zn2((byte) 18);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new xv6(extendedDefaultDataSourceFactory);
                    }

                    @Override // wc7
                    public final wc7 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // wc7
                    public final wc7 b(ceh cehVar) {
                        this.c = cehVar;
                        return this;
                    }

                    @Override // wc7
                    public final wc7 c() {
                        this.e = (byte) 3;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [ti4] */
                    @Override // wc7
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final it5 d(l67 l67Var2) {
                        l67Var2.b.getClass();
                        vg3 vg3Var = this.b;
                        if (vg3Var == null) {
                            vg3Var = new vg3();
                            vg3Var.c = new ceh((byte) 18);
                            vg3Var.b = (byte) 3;
                            this.b = vg3Var;
                        }
                        vg3 vg3Var2 = vg3Var;
                        ceh cehVar = this.c;
                        if (cehVar != null) {
                            vg3Var2.c = cehVar;
                        }
                        vg3Var2.a = this.d;
                        vg3Var2.b = this.e;
                        List list2 = l67Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        ju7 ju7Var = this.f;
                        if (!isEmpty) {
                            ju7Var = new ti4(ju7Var, list2, (byte) 1);
                        }
                        fy3 q = this.i.q(l67Var2);
                        this.g.getClass();
                        xv6 xv6Var = this.a;
                        yhg yhgVar2 = this.j;
                        return new it5(l67Var2, xv6Var, vg3Var2, this.h, q, yhgVar2, new zg3(xv6Var, yhgVar2, ju7Var), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.e0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(l67Var);
        }
        if (!str.equals("dash")) {
            rd9 rd9Var = this.f0;
            if (rd9Var == null) {
                rd9Var = new rd9(extendedDefaultDataSourceFactory, new qg3());
                this.f0 = rd9Var;
            }
            return rd9Var.d(l67Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.d0;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new wc7(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final sl2 a;
                public final cc3 b;
                public final t63 c;
                public final zn2 d;
                public final yhg e;
                public final short f;
                public final int g;

                {
                    sl2 sl2Var = new sl2(extendedDefaultDataSourceFactory);
                    this.a = sl2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new t63((byte) 3);
                    this.e = new yhg();
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new zn2((byte) 18);
                    ((h61) sl2Var.c).b = true;
                }

                @Override // wc7
                public final wc7 a() {
                    ((h61) this.a.c).b = true;
                    return this;
                }

                @Override // wc7
                public final wc7 b(ceh cehVar) {
                    ((h61) this.a.c).c = cehVar;
                    return this;
                }

                @Override // wc7
                public final wc7 c() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // wc7
                public final kj0 d(l67 l67Var2) {
                    xe8 xe8Var;
                    l67Var2.b.getClass();
                    xe8 ya3Var = new ya3();
                    List list2 = l67Var2.b.e;
                    if (list2.isEmpty()) {
                        xe8Var = ya3Var;
                    } else {
                        xe8Var = new sl2(ya3Var, list2, false, (byte) 29);
                    }
                    return new fb3(l67Var2, this.b, xe8Var, this.a, this.d, this.c.q(l67Var2), this.e, this.f, this.g);
                }
            };
            this.d0 = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(l67Var);
    }

    public void f0() {
        this.M = false;
        td4 td4Var = this.d;
        if (td4Var != null) {
            td4Var.V(false);
        }
        td4 td4Var2 = this.e;
        if (td4Var2 != null) {
            td4Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.m(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (!this.y || (this.L && this.K)) {
            td4 td4Var = this.d;
            if (td4Var != null) {
                td4Var.V(true);
            }
            td4 td4Var2 = this.e;
            if (td4Var2 != null) {
                td4Var2.V(true);
                return;
            }
            return;
        }
        td4 td4Var3 = this.d;
        if (td4Var3 != null) {
            td4Var3.V(false);
        }
        td4 td4Var4 = this.e;
        if (td4Var4 != null) {
            td4Var4.V(false);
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
        z();
        this.d.o1(e0(j, uri, str), true);
        this.d.d();
    }

    public final void i0(Uri uri, String str) {
        h0(0L, uri, str);
    }

    public final void j0(ArrayList arrayList, ole oleVar) {
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = oleVar;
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
        z();
        this.m0 = false;
        this.l0 = (oleVar == null || (arrayList2 = this.S) == null) ? -1 : arrayList2.indexOf(oleVar);
        v0(true, oleVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        jv6 jv6Var = null;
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
        z();
        jv6 jv6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            jv6 jv6Var3 = new jv6(e0(0L, uri3, str3));
            if (i == 0) {
                jv6Var = jv6Var3;
            } else {
                jv6Var2 = jv6Var3;
            }
        }
        this.d.o1(jv6Var, true);
        this.d.d();
        this.e.o1(jv6Var2, true);
        this.e.d();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        td4 td4Var = this.d;
        if (td4Var != null) {
            td4Var.h1();
            this.d = null;
        }
        td4 td4Var2 = this.e;
        if (td4Var2 != null) {
            td4Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            e38.e().n(this, e38.Q4);
        }
    }

    @Override // xw8
    public final void n(e6e e6eVar) {
        qq8 qq8Var = this.q0;
        if (qq8Var != null) {
            an.h3(qq8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // ol
    public final void onRenderedFirstFrame(nl nlVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        ple pleVar = this.N;
        if (pleVar != null) {
            pleVar.onRenderedFirstFrame(nlVar);
        }
    }

    @Override // ol
    public final void onSeekStarted(nl nlVar) {
        ple pleVar = this.N;
        if (pleVar != null) {
            pleVar.onSeekStarted(nlVar);
        }
    }

    public final void p0(long j, boolean z) {
        td4 td4Var = this.d;
        if (td4Var != null) {
            td4Var.q1(z ? bha.d : bha.c);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            this.d.q1(z ? bha.d : bha.c);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            td4 td4Var = this.d;
            if (td4Var != null) {
                td4Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        td4 td4Var = this.d;
        if (td4Var != null) {
            td4Var.R(z ? 0.0f : 1.0f);
        }
        td4 td4Var2 = this.e;
        if (td4Var2 != null) {
            td4Var2.R(z ? 0.0f : 1.0f);
        }
    }

    @Override // ol
    public final void t(nl nlVar, p67 p67Var) {
        cx4 cx4Var;
        int i = p67Var.b;
        if ((i == 0 || i == 2) && (cx4Var = p67Var.c) != null) {
            long j = cx4Var.p;
            if (j == 0 || j == this.n0) {
                return;
            }
            this.n0 = j;
            qq8 qq8Var = this.q0;
            if (qq8Var != null) {
                an.h3(qq8Var);
            }
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            td4 td4Var = this.d;
            if (td4Var != null) {
                td4Var.V(false);
            }
            td4 td4Var2 = this.e;
            if (td4Var2 != null) {
                td4Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        td4 td4Var3 = this.d;
        if (td4Var3 != null) {
            td4Var3.V(z);
        }
        td4 td4Var4 = this.e;
        if (td4Var4 != null) {
            td4Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            td4 td4Var = this.d;
            if (td4Var != null) {
                td4Var.a(new jw8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    @Override // ol
    public final void v(nl nlVar, int i) {
        if (i == 1) {
            ple pleVar = this.N;
            if (pleVar != null) {
                pleVar.onSeekFinished(nlVar);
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

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, ole oleVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        b6e b6eVar;
        int i4;
        ole oleVar2;
        td4 td4Var = this.d;
        if (td4Var != null) {
            boolean g = td4Var.g();
            long j = this.d.j();
            if (!z) {
                this.p0 = j;
                this.o0 = this.d.getDuration();
            }
            this.T = oleVar;
            bj3 bj3Var = this.f;
            int i5 = 0;
            if (oleVar == null) {
                Uri d0 = d0(this.S);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        oleVar2 = null;
                        break;
                    }
                    oleVar2 = Z(i6);
                    if (oleVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (oleVar2 != null) {
                    ArrayList arrayList = oleVar2.d;
                    if (arrayList.size() == 1 && ((qle) arrayList.get(0)).b()) {
                        this.m0 = false;
                        this.k0 = true;
                        this.T = oleVar2;
                        td4 td4Var2 = this.d;
                        qle a = oleVar2.a();
                        this.U = a;
                        td4Var2.o1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = g;
                    }
                }
                if (d0 != null) {
                    this.k0 = false;
                    wi3 wi3Var = bj3Var.f;
                    wi3Var.getClass();
                    vi3 vi3Var = new vi3(wi3Var);
                    vi3Var.c();
                    bj3Var.m(new wi3(vi3Var));
                    if (!this.m0) {
                        this.m0 = true;
                        this.U = null;
                        this.n0 = 0L;
                        this.d.o1(e0(0L, d0, "hls"), false);
                    }
                    z2 = g;
                } else {
                    ole W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.m0 = false;
                    this.T = W;
                    this.k0 = W.a;
                    td4 td4Var3 = this.d;
                    qle a2 = W.a();
                    this.U = a2;
                    td4Var3.o1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = g;
            } else {
                ArrayList arrayList2 = oleVar.d;
                this.k0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.S) : null;
                if (d02 == null || arrayList2.size() == 1 || bj3Var.c == null) {
                    z2 = g;
                    this.m0 = false;
                    td4 td4Var4 = this.d;
                    qle a3 = oleVar.a();
                    this.U = a3;
                    td4Var4.o1(e0(0L, a3.d, "other"), false);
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
                    wi3 wi3Var2 = bj3Var.f;
                    wi3Var2.getClass();
                    vi3 vi3Var2 = new vi3(wi3Var2);
                    vi3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        qle qleVar = (qle) arrayList2.get(i7);
                        try {
                            int indexOf = this.V.indexOf(qleVar);
                            t35 t35Var = bj3Var.c;
                            int i9 = i5;
                            while (i9 < t35Var.a) {
                                w5e w5eVar = ((w5e[]) t35Var.c)[i9];
                                z3 = g;
                                int i10 = 0;
                                while (i10 < w5eVar.a) {
                                    try {
                                        v5e a4 = w5eVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                cx4 cx4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(cx4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    b6eVar = new b6e(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (cx4Var.A == qleVar.i && cx4Var.B == qleVar.j) {
                                                    b6eVar = new b6e(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                mk4.g(e, true);
                                                b6eVar = null;
                                                if (b6eVar != null) {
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
                                        mk4.g(e, true);
                                        b6eVar = null;
                                        if (b6eVar != null) {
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
                        b6eVar = null;
                        if (b6eVar != null) {
                            vi3Var2.H.put(b6eVar.a, b6eVar);
                        }
                        i = i2;
                        i7 = i8;
                        g = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = g;
                    bj3Var.m(new wi3(vi3Var2));
                    i5 = i;
                }
            }
            if (i5 != 0) {
                this.d.d();
                if (!z) {
                    this.d.l1(j);
                    if (z2) {
                        this.d.V(true);
                    }
                }
                qq8 qq8Var = this.q0;
                if (qq8Var != null) {
                    an.h3(qq8Var);
                }
                t0.add(Integer.valueOf(this.a));
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        td4 td4Var = this.d;
        if (td4Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            td4Var.i0(new c20(i5, 0, i4, 1, false, 0, true), false);
        }
        td4 td4Var2 = this.e;
        if (td4Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            td4Var2.i0(new c20(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            td4 td4Var = this.d;
            if (td4Var == null) {
                return;
            }
            td4Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            td4 td4Var = this.d;
            if (td4Var == null) {
                return;
            }
            td4Var.B1();
            td4Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    public final void z() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(ex8.c.a, 144179200);
        uh0 uh0Var = new uh0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        qh3.a(i2, 0, "bufferForPlaybackMs", "0");
        qh3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        qh3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        qh3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        qh3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        qh3.a(0, 0, "backBufferDurationMs", "0");
        qh3 qh3Var = new qh3(uh0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 4;
        if (this.d == null) {
            bi3 mleVar = this.O != null ? new mle(this, a.b) : new bi3(a.b);
            mleVar.c = true;
            dd4 dd4Var = new dd4(a.b);
            i4h.q(!dd4Var.A);
            dd4Var.c = new th3(mleVar, b);
            dd4Var.d(this.f);
            dd4Var.c(qh3Var);
            dd4Var.b();
            td4 a = dd4Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            b3b b3bVar = this.j0;
            if (b3bVar != null) {
                this.d.s1(b3bVar);
            }
            this.d.i0(new c20(3, 0, 1, 1, false, 0, true), false);
            ff3 ff3Var = this.d.s;
            ff3Var.getClass();
            ff3Var.f.a(this);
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
                        td4 td4Var = this.d;
                        td4Var.B1();
                        td4Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.b0 ? 2 : 0);
        }
        if (this.y && this.e == null) {
            dd4 dd4Var2 = new dd4(a.b);
            dd4Var2.d(this.f);
            dd4Var2.c(qh3Var);
            dd4Var2.b();
            td4 a2 = dd4Var2.a();
            this.e = a2;
            a2.i0(new c20(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new r50(this, b));
            this.e.V(this.x);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            td4 td4Var = this.d;
            if (td4Var == null) {
                return;
            }
            td4Var.v1(textureView);
        }
    }

    @Override // xw8
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override // xw8
    public final void C(t67 t67Var) {
    }

    @Override // xw8
    public final void D(t67 t67Var) {
    }

    @Override // xw8
    public final void F(cd4 cd4Var) {
    }

    @Override // xw8
    public final void H(tq9 tq9Var) {
    }

    @Override // xw8
    public final void K(jw8 jw8Var) {
    }

    @Override // xw8
    public final void L(vw8 vw8Var) {
    }

    @Override // xw8
    public final void M(mt7 mt7Var) {
    }

    @Override // xw8
    public final void P(boolean z) {
    }

    @Override // ol
    public final void a(p67 p67Var) {
    }

    @Override // xw8
    public final void c(int i) {
    }

    @Override // xw8
    public final void d(ww8 ww8Var) {
    }

    @Override // xw8
    public final void e(boolean z) {
    }

    @Override // xw8
    public final void f(int i) {
    }

    @Override // xw8
    public final void g(int i) {
    }

    @Override // xw8
    public final void h(int i) {
    }

    @Override // ol
    public final void i(qe3 qe3Var) {
    }

    @Override // xw8
    public final void k(boolean z) {
    }

    @Override // xw8
    public final void l(c20 c20Var) {
    }

    @Override // ol
    public final void m(rme rmeVar) {
    }

    @Override // ol
    public final void o(cd4 cd4Var) {
    }

    @Override // xw8
    public final void p(boolean z) {
    }

    @Override // xw8
    public final void r(float f) {
    }

    @Override // xw8
    public final void u(int i) {
    }

    @Override // xw8
    public final void w(boolean z) {
    }

    @Override // xw8
    public final void y(g93 g93Var) {
    }

    @Override // xw8
    public final void E(awd awdVar, int i) {
    }

    @Override // xw8
    public final void N(int i, int i2) {
    }

    @Override // xw8
    public final void q(int i, boolean z) {
    }

    @Override // xw8
    public final void s(int i, l67 l67Var) {
    }

    @Override // ol
    public final void x(td4 td4Var, sl2 sl2Var) {
    }

    @Override // xw8
    public final void B(int i, yw8 yw8Var, yw8 yw8Var2) {
    }

    @Override // ol
    public final void j(nl nlVar, int i, long j) {
    }

    public rle() {
        this(true, false);
    }
}
