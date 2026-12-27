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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class cke implements xv8, gje, ol, m28 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public ake N;
    public wje O;
    public hb9 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public zje T;
    public bke U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public jv3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public sd4 d;
    public DashMediaSource$Factory d0;
    public sd4 e;
    public HlsMediaSource$Factory e0;
    public final aj3 f;
    public rc9 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public c2b j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public qp8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public cke(boolean z, boolean z2) {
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
        aj3 aj3Var = new aj3(a.b, new gph((byte) 13));
        this.f = aj3Var;
        if (z2) {
            vi3 vi3Var = aj3Var.f;
            vi3Var.getClass();
            ui3 ui3Var = new ui3(vi3Var);
            ui3Var.I.add(1);
            aj3Var.m(new vi3(ui3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            q28.e().a(this, q28.Q4);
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
                        lk4.g(e, true);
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
            if (!wp7.g1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && b07.i(codecInfoAt, concat)) {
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

    public static bke O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((zje) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                bke bkeVar = (bke) obj2;
                if (bkeVar.b()) {
                    return bkeVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        zje zjeVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!wp7.w1(i).r4.i3.f && arrayList != null) {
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
                    lk4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    bke d = bke.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            bke bkeVar = (bke) arrayList3.get(i5);
            String str2 = bkeVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(bkeVar.m) && !"hevc".equals(bkeVar.m) && !"h265".equals(bkeVar.m) && !"vp9".equals(bkeVar.m)) || D0(bkeVar.m))) {
                arrayList4.add(bkeVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((bke) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            bke bkeVar2 = (bke) obj;
            if (bkeVar2.b) {
                arrayList6.add(new zje(bkeVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        zjeVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    zjeVar = (zje) obj2;
                    if (!zjeVar.a && zjeVar.b == bkeVar2.i && zjeVar.c == bkeVar2.j) {
                        break;
                    }
                }
                if (zjeVar == null || pwa.N0) {
                    arrayList6.add(new zje(bkeVar2));
                } else {
                    zjeVar.d.add(bkeVar2);
                }
            }
        }
        return arrayList6;
    }

    public static bke a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((zje) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                bke bkeVar = (bke) obj2;
                if (bkeVar.b && bkeVar.b()) {
                    return bkeVar;
                }
            }
        }
        int size3 = arrayList.size();
        bke bkeVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((zje) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                bke bkeVar3 = (bke) obj4;
                if (!bkeVar3.b && D0(bkeVar3.m) && (bkeVar2 == null || (i = bkeVar3.i * bkeVar3.j) > (i2 = bkeVar2.i * bkeVar2.j) || (i == i2 && bkeVar3.l < bkeVar2.l))) {
                    bkeVar2 = bkeVar3;
                }
            }
        }
        if (bkeVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((zje) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    bke bkeVar4 = (bke) obj6;
                    if (bkeVar2 == null || bkeVar2.i * bkeVar2.j > bkeVar4.i * bkeVar4.j || bkeVar4.l < bkeVar2.l) {
                        bkeVar2 = bkeVar4;
                    }
                }
            }
        }
        return bkeVar2;
    }

    public static bke b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((zje) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                bke bkeVar = (bke) obj2;
                if (bkeVar.b()) {
                    return bkeVar;
                }
            }
        }
        int size3 = arrayList.size();
        bke bkeVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((zje) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                bke bkeVar3 = (bke) obj4;
                if (!bkeVar3.b && (bkeVar2 == null || bkeVar2.i * bkeVar2.j > bkeVar3.i * bkeVar3.j || bkeVar3.l < bkeVar2.l)) {
                    if (bkeVar3.i <= 900 && bkeVar3.j <= 900) {
                        bkeVar2 = bkeVar3;
                    }
                }
            }
        }
        if (bkeVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((zje) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    bke bkeVar4 = (bke) obj6;
                    if (bkeVar2 == null || bkeVar2.i * bkeVar2.j > bkeVar4.i * bkeVar4.j || bkeVar4.l < bkeVar2.l) {
                        bkeVar2 = bkeVar4;
                    }
                }
            }
        }
        return bkeVar2;
    }

    public static void m0(hh7 hh7Var, boolean z) {
        if (hh7Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(hh7.E0(hh7Var.k) + "_" + hh7Var.i1() + "loop", z).apply();
    }

    public static void n0(zje zjeVar, hh7 hh7Var) {
        if (hh7Var == null) {
            return;
        }
        long E0 = hh7.E0(hh7Var.k);
        int i1 = hh7Var.i1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (zjeVar == null) {
            edit.remove(E0 + "_" + i1 + "q2");
        } else {
            String str = E0 + "_" + i1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(zjeVar.b);
            sb.append("x");
            sb.append(zjeVar.c);
            sb.append(zjeVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    @Override // xv8
    public final void A(u4e u4eVar) {
        qp8 qp8Var = this.q0;
        if (qp8Var != null) {
            an.h3(qp8Var);
        }
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new c2b();
        }
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            sd4Var.r1(list);
            c2b c2bVar = this.j0;
            if (c2bVar != null) {
                this.d.s1(c2bVar);
            }
        }
    }

    public final void B0(float f) {
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            sd4Var.R(f);
        }
        sd4 sd4Var2 = this.e;
        if (sd4Var2 != null) {
            sd4Var2.R(f);
        }
    }

    public final void C0(jv3 jv3Var) {
        this.b = jv3Var;
        sd4 sd4Var = this.d;
        if (jv3Var != null) {
            sd4Var.s0 = new ti2(jv3Var, (byte) 6);
        } else {
            sd4Var.s0 = null;
        }
    }

    @Override // xv8
    public final void G(bd4 bd4Var) {
        an.h3(new hfe((Object) this, (Object) bd4Var, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // xv8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(int i, boolean z) {
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            boolean s = sd4Var.s();
            int h = this.d.h();
            if (this.R != s || this.Q != h) {
                this.N.onStateChanged(s, h);
                this.R = s;
                this.Q = h;
            }
        }
        if (z && i == 3) {
            sd4 sd4Var2 = this.d;
            if (sd4Var2 != null) {
                sd4Var2.B1();
            }
            if (this.c0) {
                q28.e().k(q28.Q4, this);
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
            wje wjeVar = this.O;
            if (wjeVar != null) {
                wjeVar.m(false, null);
            }
        }
    }

    public final long J() {
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            return this.w ? sd4Var.b0() : sd4Var.getDuration();
        }
        return 0L;
    }

    public final wl2 Q(String str, String str2, String str3) {
        if (this.S == null) {
            if (this.W == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.W.getQueryParameter("mime");
            ul2 ul2Var = new ul2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.W, concat);
            ul2Var.e = str2;
            ul2Var.f = str3;
            return new wl2(new vl2(ul2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((zje) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                bke bkeVar = (bke) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(bkeVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = bkeVar.g;
                String str4 = document != null ? document.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                ul2 ul2Var2 = new ul2(str4, bkeVar.d, sb2);
                ul2Var2.e = str2;
                ul2Var2.f = str3;
                int i4 = bkeVar.i;
                int i5 = bkeVar.j;
                ul2Var2.a = i4;
                ul2Var2.b = i5;
                arrayList.add(new vl2(ul2Var2));
                size = i3;
            }
        }
        return new wl2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        bke bkeVar;
        TLRPC.Document document;
        sd4 sd4Var = this.d;
        if (sd4Var == null) {
            return null;
        }
        if (!this.m0 && (bkeVar = this.U) != null && (document = bkeVar.g) != null) {
            return document;
        }
        sd4Var.B1();
        bx4 bx4Var = sd4Var.S;
        long j = bx4Var == null ? 0L : bx4Var.p;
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
            ArrayList arrayList2 = ((zje) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                bke bkeVar2 = (bke) obj2;
                if (bkeVar2.c == j) {
                    return bkeVar2.g;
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
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            return sd4Var.j();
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
                                if (((bke) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    sd4 sd4Var = this.d;
                    sd4Var.B1();
                    bx4 bx4Var = sd4Var.S;
                    if (bx4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            zje Z = Z(i4);
                            if (!Z.a && bx4Var.A == Z.b && bx4Var.B == Z.c && bx4Var.k == ((int) Math.floor(((bke) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                lk4.g(e, true);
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
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            return sd4Var.getDuration();
        }
        return 0L;
    }

    public final uqb V(uqb uqbVar) {
        if (uqbVar == null) {
            uqbVar = new uqb();
        }
        try {
            sd4 sd4Var = this.d;
            sd4Var.B1();
            MediaFormat mediaFormat = ((vz6) sd4Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    uqbVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    uqbVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return uqbVar;
    }

    public final zje W(Boolean bool) {
        zje zjeVar = null;
        for (int i = 0; i < Y(); i++) {
            zje Z = Z(i);
            if (Z.a == bool.booleanValue() && (zjeVar == null || zjeVar.b * zjeVar.c < Z.b * Z.c)) {
                zjeVar = Z;
            }
        }
        return zjeVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final zje Z(int i) {
        ArrayList arrayList = this.S;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (zje) this.S.get(i);
    }

    @Override // xv8
    public final void b(cle cleVar) {
        if (Objects.equals(cleVar, cle.d)) {
            return;
        }
        this.N.onVideoSizeChanged(cleVar.a, cleVar.b, 0, cleVar.c);
    }

    public final boolean c0() {
        if (this.y && this.M) {
            return true;
        }
        sd4 sd4Var = this.d;
        return sd4Var != null && sd4Var.s();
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
            ArrayList arrayList3 = ((zje) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                bke bkeVar = (bke) obj2;
                long j = bkeVar.c;
                Uri uri = bkeVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(bkeVar.e, bkeVar.f);
                if (bkeVar.f != null) {
                    this.V.add(bkeVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(bkeVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(bkeVar.i);
                    sb2.append("x");
                    sb2.append(bkeVar.j);
                    String str2 = bkeVar.m;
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
                        g09.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (bkeVar.b() && bkeVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(bkeVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(bkeVar.a);
                    sb2.append("\"\n");
                    if (bkeVar.c()) {
                        sb2.append(bkeVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(bkeVar.e);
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != q28.Q4 || ((cke) objArr[0]) == this || !c0() || this.H) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final kj0 e0(long j, Uri uri, String str) {
        q57 q57Var;
        s57 s57Var;
        ey3 j2;
        ey3 ey3Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        l57 l57Var = new l57();
        o57 o57Var = new o57();
        List list = Collections.EMPTY_LIST;
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        q57 q57Var2 = new q57();
        t57 t57Var = t57.d;
        v2h.q(o57Var.b == null || o57Var.a != null);
        if (uri != null) {
            p57 p57Var = o57Var.a != null ? new p57(o57Var) : null;
            q57Var = q57Var2;
            s57Var = new s57(uri, null, p57Var, null, list, null, up9Var, -9223372036854775807L);
        } else {
            q57Var = q57Var2;
            s57Var = null;
        }
        x57 x57Var = new x57("", new n57(l57Var), s57Var, new r57(q57Var), f67.M, t57Var);
        if (j != 0) {
            d32 d32Var = new d32((Object) this, j, (byte) 16);
            yb8 yb8Var = new yb8(new pg3(), (byte) 25);
            Object obj = new Object();
            jgg jggVar = new jgg();
            x57Var.b.getClass();
            x57Var.b.getClass();
            p57 p57Var2 = x57Var.b.c;
            if (p57Var2 == null) {
                ey3Var = ey3.u;
            } else {
                synchronized (obj) {
                    j2 = !p57Var2.equals(null) ? s63.j(p57Var2) : null;
                    j2.getClass();
                }
                ey3Var = j2;
            }
            return new sc9(x57Var, d32Var, yb8Var, ey3Var, jggVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new ic7(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final vv6 a;
                    public ug3 b;
                    public nch c;
                    public final s63 i = new s63((byte) 3);
                    public final vt7 f = new vt7();
                    public final df3 g = yg3.Q;
                    public final jgg j = new jgg();
                    public final yn2 h = new yn2((byte) 18);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new vv6(extendedDefaultDataSourceFactory);
                    }

                    @Override // ic7
                    public final ic7 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // ic7
                    public final ic7 b(nch nchVar) {
                        this.c = nchVar;
                        return this;
                    }

                    @Override // ic7
                    public final ic7 c() {
                        this.e = (byte) 3;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [si4] */
                    @Override // ic7
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final gt5 d(x57 x57Var2) {
                        x57Var2.b.getClass();
                        ug3 ug3Var = this.b;
                        if (ug3Var == null) {
                            ug3Var = new ug3();
                            ug3Var.c = new nch((byte) 18);
                            ug3Var.b = (byte) 3;
                            this.b = ug3Var;
                        }
                        ug3 ug3Var2 = ug3Var;
                        nch nchVar = this.c;
                        if (nchVar != null) {
                            ug3Var2.c = nchVar;
                        }
                        ug3Var2.a = this.d;
                        ug3Var2.b = this.e;
                        List list2 = x57Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        vt7 vt7Var = this.f;
                        if (!isEmpty) {
                            vt7Var = new si4(vt7Var, list2, (byte) 1);
                        }
                        ey3 q = this.i.q(x57Var2);
                        this.g.getClass();
                        vv6 vv6Var = this.a;
                        jgg jggVar2 = this.j;
                        return new gt5(x57Var2, vv6Var, ug3Var2, this.h, q, jggVar2, new yg3(vv6Var, jggVar2, vt7Var), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.e0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(x57Var);
        }
        if (!str.equals("dash")) {
            rc9 rc9Var = this.f0;
            if (rc9Var == null) {
                rc9Var = new rc9(extendedDefaultDataSourceFactory, new pg3());
                this.f0 = rc9Var;
            }
            return rc9Var.d(x57Var);
        }
        DashMediaSource$Factory dashMediaSource$Factory = this.d0;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new ic7(extendedDefaultDataSourceFactory) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final rl2 a;
                public final bc3 b;
                public final s63 c;
                public final yn2 d;
                public final jgg e;
                public final short f;
                public final int g;

                {
                    rl2 rl2Var = new rl2(extendedDefaultDataSourceFactory);
                    this.a = rl2Var;
                    this.b = extendedDefaultDataSourceFactory;
                    this.c = new s63((byte) 3);
                    this.e = new jgg();
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new yn2((byte) 18);
                    ((g61) rl2Var.c).b = true;
                }

                @Override // ic7
                public final ic7 a() {
                    ((g61) this.a.c).b = true;
                    return this;
                }

                @Override // ic7
                public final ic7 b(nch nchVar) {
                    ((g61) this.a.c).c = nchVar;
                    return this;
                }

                @Override // ic7
                public final ic7 c() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // ic7
                public final kj0 d(x57 x57Var2) {
                    xd8 xd8Var;
                    x57Var2.b.getClass();
                    xd8 xa3Var = new xa3();
                    List list2 = x57Var2.b.e;
                    if (list2.isEmpty()) {
                        xd8Var = xa3Var;
                    } else {
                        xd8Var = new rl2(xa3Var, list2, false, (byte) 29);
                    }
                    return new eb3(x57Var2, this.b, xd8Var, this.a, this.d, this.c.q(x57Var2), this.e, this.f, this.g);
                }
            };
            this.d0 = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(x57Var);
    }

    public void f0() {
        this.M = false;
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            sd4Var.V(false);
        }
        sd4 sd4Var2 = this.e;
        if (sd4Var2 != null) {
            sd4Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.m(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (!this.y || (this.L && this.K)) {
            sd4 sd4Var = this.d;
            if (sd4Var != null) {
                sd4Var.V(true);
            }
            sd4 sd4Var2 = this.e;
            if (sd4Var2 != null) {
                sd4Var2.V(true);
                return;
            }
            return;
        }
        sd4 sd4Var3 = this.d;
        if (sd4Var3 != null) {
            sd4Var3.V(false);
        }
        sd4 sd4Var4 = this.e;
        if (sd4Var4 != null) {
            sd4Var4.V(false);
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

    public final void j0(ArrayList arrayList, zje zjeVar) {
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = zjeVar;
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
        this.l0 = (zjeVar == null || (arrayList2 = this.S) == null) ? -1 : arrayList2.indexOf(zjeVar);
        v0(true, zjeVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        hv6 hv6Var = null;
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
        hv6 hv6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            hv6 hv6Var3 = new hv6(e0(0L, uri3, str3));
            if (i == 0) {
                hv6Var = hv6Var3;
            } else {
                hv6Var2 = hv6Var3;
            }
        }
        this.d.o1(hv6Var, true);
        this.d.d();
        this.e.o1(hv6Var2, true);
        this.e.d();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            sd4Var.h1();
            this.d = null;
        }
        sd4 sd4Var2 = this.e;
        if (sd4Var2 != null) {
            sd4Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            q28.e().n(this, q28.Q4);
        }
    }

    @Override // xv8
    public final void n(r4e r4eVar) {
        qp8 qp8Var = this.q0;
        if (qp8Var != null) {
            an.h3(qp8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // ol
    public final void onRenderedFirstFrame(nl nlVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        ake akeVar = this.N;
        if (akeVar != null) {
            akeVar.onRenderedFirstFrame(nlVar);
        }
    }

    @Override // ol
    public final void onSeekStarted(nl nlVar) {
        ake akeVar = this.N;
        if (akeVar != null) {
            akeVar.onSeekStarted(nlVar);
        }
    }

    public final void p0(long j, boolean z) {
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            sd4Var.q1(z ? cga.d : cga.c);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            this.d.q1(z ? cga.d : cga.c);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            sd4 sd4Var = this.d;
            if (sd4Var != null) {
                sd4Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            sd4Var.R(z ? 0.0f : 1.0f);
        }
        sd4 sd4Var2 = this.e;
        if (sd4Var2 != null) {
            sd4Var2.R(z ? 0.0f : 1.0f);
        }
    }

    @Override // ol
    public final void t(nl nlVar, b67 b67Var) {
        bx4 bx4Var;
        int i = b67Var.b;
        if ((i == 0 || i == 2) && (bx4Var = b67Var.c) != null) {
            long j = bx4Var.p;
            if (j == 0 || j == this.n0) {
                return;
            }
            this.n0 = j;
            qp8 qp8Var = this.q0;
            if (qp8Var != null) {
                an.h3(qp8Var);
            }
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            sd4 sd4Var = this.d;
            if (sd4Var != null) {
                sd4Var.V(false);
            }
            sd4 sd4Var2 = this.e;
            if (sd4Var2 != null) {
                sd4Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        sd4 sd4Var3 = this.d;
        if (sd4Var3 != null) {
            sd4Var3.V(z);
        }
        sd4 sd4Var4 = this.e;
        if (sd4Var4 != null) {
            sd4Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            sd4 sd4Var = this.d;
            if (sd4Var != null) {
                sd4Var.a(new jv8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    @Override // ol
    public final void v(nl nlVar, int i) {
        if (i == 1) {
            ake akeVar = this.N;
            if (akeVar != null) {
                akeVar.onSeekFinished(nlVar);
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
    public final void v0(boolean z, zje zjeVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        o4e o4eVar;
        int i4;
        zje zjeVar2;
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            boolean g = sd4Var.g();
            long j = this.d.j();
            if (!z) {
                this.p0 = j;
                this.o0 = this.d.getDuration();
            }
            this.T = zjeVar;
            aj3 aj3Var = this.f;
            int i5 = 0;
            if (zjeVar == null) {
                Uri d0 = d0(this.S);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        zjeVar2 = null;
                        break;
                    }
                    zjeVar2 = Z(i6);
                    if (zjeVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (zjeVar2 != null) {
                    ArrayList arrayList = zjeVar2.d;
                    if (arrayList.size() == 1 && ((bke) arrayList.get(0)).b()) {
                        this.m0 = false;
                        this.k0 = true;
                        this.T = zjeVar2;
                        sd4 sd4Var2 = this.d;
                        bke a = zjeVar2.a();
                        this.U = a;
                        sd4Var2.o1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = g;
                    }
                }
                if (d0 != null) {
                    this.k0 = false;
                    vi3 vi3Var = aj3Var.f;
                    vi3Var.getClass();
                    ui3 ui3Var = new ui3(vi3Var);
                    ui3Var.c();
                    aj3Var.m(new vi3(ui3Var));
                    if (!this.m0) {
                        this.m0 = true;
                        this.U = null;
                        this.n0 = 0L;
                        this.d.o1(e0(0L, d0, "hls"), false);
                    }
                    z2 = g;
                } else {
                    zje W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.m0 = false;
                    this.T = W;
                    this.k0 = W.a;
                    sd4 sd4Var3 = this.d;
                    bke a2 = W.a();
                    this.U = a2;
                    sd4Var3.o1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = g;
            } else {
                ArrayList arrayList2 = zjeVar.d;
                this.k0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.S) : null;
                if (d02 == null || arrayList2.size() == 1 || aj3Var.c == null) {
                    z2 = g;
                    this.m0 = false;
                    sd4 sd4Var4 = this.d;
                    bke a3 = zjeVar.a();
                    this.U = a3;
                    sd4Var4.o1(e0(0L, a3.d, "other"), false);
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
                    vi3 vi3Var2 = aj3Var.f;
                    vi3Var2.getClass();
                    ui3 ui3Var2 = new ui3(vi3Var2);
                    ui3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        bke bkeVar = (bke) arrayList2.get(i7);
                        try {
                            int indexOf = this.V.indexOf(bkeVar);
                            s35 s35Var = aj3Var.c;
                            int i9 = i5;
                            while (i9 < s35Var.a) {
                                j4e j4eVar = ((j4e[]) s35Var.c)[i9];
                                z3 = g;
                                int i10 = 0;
                                while (i10 < j4eVar.a) {
                                    try {
                                        i4e a4 = j4eVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                bx4 bx4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(bx4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    o4eVar = new o4e(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (bx4Var.A == bkeVar.i && bx4Var.B == bkeVar.j) {
                                                    o4eVar = new o4e(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                lk4.g(e, true);
                                                o4eVar = null;
                                                if (o4eVar != null) {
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
                                        lk4.g(e, true);
                                        o4eVar = null;
                                        if (o4eVar != null) {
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
                        o4eVar = null;
                        if (o4eVar != null) {
                            ui3Var2.H.put(o4eVar.a, o4eVar);
                        }
                        i = i2;
                        i7 = i8;
                        g = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = g;
                    aj3Var.m(new vi3(ui3Var2));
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
                qp8 qp8Var = this.q0;
                if (qp8Var != null) {
                    an.h3(qp8Var);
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
        sd4 sd4Var = this.d;
        if (sd4Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            sd4Var.i0(new c20(i5, 0, i4, 1, false, 0, true), false);
        }
        sd4 sd4Var2 = this.e;
        if (sd4Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            sd4Var2.i0(new c20(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            sd4 sd4Var = this.d;
            if (sd4Var == null) {
                return;
            }
            sd4Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            sd4 sd4Var = this.d;
            if (sd4Var == null) {
                return;
            }
            sd4Var.B1();
            sd4Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    public final void z() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(ew8.c.a, 144179200);
        uh0 uh0Var = new uh0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        ph3.a(i2, 0, "bufferForPlaybackMs", "0");
        ph3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        ph3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        ph3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        ph3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        ph3.a(0, 0, "backBufferDurationMs", "0");
        ph3 ph3Var = new ph3(uh0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 4;
        if (this.d == null) {
            ai3 xjeVar = this.O != null ? new xje(this, a.b) : new ai3(a.b);
            xjeVar.c = true;
            cd4 cd4Var = new cd4(a.b);
            v2h.q(!cd4Var.A);
            cd4Var.c = new sh3(xjeVar, b);
            cd4Var.d(this.f);
            cd4Var.c(ph3Var);
            cd4Var.b();
            sd4 a = cd4Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            c2b c2bVar = this.j0;
            if (c2bVar != null) {
                this.d.s1(c2bVar);
            }
            this.d.i0(new c20(3, 0, 1, 1, false, 0, true), false);
            ef3 ef3Var = this.d.s;
            ef3Var.getClass();
            ef3Var.f.a(this);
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
                        sd4 sd4Var = this.d;
                        sd4Var.B1();
                        sd4Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.b0 ? 2 : 0);
        }
        if (this.y && this.e == null) {
            cd4 cd4Var2 = new cd4(a.b);
            cd4Var2.d(this.f);
            cd4Var2.c(ph3Var);
            cd4Var2.b();
            sd4 a2 = cd4Var2.a();
            this.e = a2;
            a2.i0(new c20(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new r50(this, b));
            this.e.V(this.x);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            sd4 sd4Var = this.d;
            if (sd4Var == null) {
                return;
            }
            sd4Var.v1(textureView);
        }
    }

    @Override // xv8
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override // xv8
    public final void C(f67 f67Var) {
    }

    @Override // xv8
    public final void D(f67 f67Var) {
    }

    @Override // xv8
    public final void F(bd4 bd4Var) {
    }

    @Override // xv8
    public final void H(up9 up9Var) {
    }

    @Override // xv8
    public final void K(jv8 jv8Var) {
    }

    @Override // xv8
    public final void L(vv8 vv8Var) {
    }

    @Override // xv8
    public final void M(ys7 ys7Var) {
    }

    @Override // xv8
    public final void P(boolean z) {
    }

    @Override // ol
    public final void a(b67 b67Var) {
    }

    @Override // xv8
    public final void c(int i) {
    }

    @Override // xv8
    public final void d(wv8 wv8Var) {
    }

    @Override // xv8
    public final void e(boolean z) {
    }

    @Override // xv8
    public final void f(int i) {
    }

    @Override // xv8
    public final void g(int i) {
    }

    @Override // xv8
    public final void h(int i) {
    }

    @Override // ol
    public final void i(pe3 pe3Var) {
    }

    @Override // xv8
    public final void k(boolean z) {
    }

    @Override // xv8
    public final void l(c20 c20Var) {
    }

    @Override // ol
    public final void m(cle cleVar) {
    }

    @Override // ol
    public final void o(bd4 bd4Var) {
    }

    @Override // xv8
    public final void p(boolean z) {
    }

    @Override // xv8
    public final void r(float f) {
    }

    @Override // xv8
    public final void u(int i) {
    }

    @Override // xv8
    public final void w(boolean z) {
    }

    @Override // xv8
    public final void y(f93 f93Var) {
    }

    @Override // xv8
    public final void E(nud nudVar, int i) {
    }

    @Override // xv8
    public final void N(int i, int i2) {
    }

    @Override // xv8
    public final void q(int i, boolean z) {
    }

    @Override // xv8
    public final void s(int i, x57 x57Var) {
    }

    @Override // ol
    public final void x(sd4 sd4Var, rl2 rl2Var) {
    }

    @Override // xv8
    public final void B(int i, yv8 yv8Var, yv8 yv8Var2) {
    }

    @Override // ol
    public final void j(nl nlVar, int i, long j) {
    }

    public cke() {
        this(true, false);
    }
}
