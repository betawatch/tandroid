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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class aof implements ri8, dl, fq7 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public ynf N;
    public unf O;
    public pw8 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public xnf T;
    public znf U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public lp3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public m64 d;
    public DashMediaSource$Factory d0;
    public m64 e;
    public HlsMediaSource$Factory e0;
    public final md3 f;
    public wx8 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public iia j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public bd8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public aof(boolean z, boolean z2) {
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
        md3 md3Var = new md3(a.b, new asi((byte) 13));
        this.f = md3Var;
        if (z2) {
            hd3 hd3Var = md3Var.f;
            hd3Var.getClass();
            gd3 gd3Var = new gd3(hd3Var);
            gd3Var.I.add(1);
            md3Var.m(new hd3(gd3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            jq7.e().a(this, jq7.Q4);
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
                        xc4.g(e, true);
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
            if (!rd7.g1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && vo6.i(codecInfoAt, concat)) {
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

    public static znf O(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((xnf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                znf znfVar = (znf) obj2;
                if (znfVar.b()) {
                    return znfVar;
                }
            }
        }
        return null;
    }

    public static ArrayList X(int i, dsb dsbVar, ArrayList arrayList, int i2, boolean z) {
        xnf xnfVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (dsbVar != null) {
            arrayList2.add(dsbVar);
        }
        if (!rd7.w1(i).r4.k3.f && arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        LongSparseArray longSparseArray = new LongSparseArray();
        int i3 = 0;
        while (i3 < arrayList2.size()) {
            dsb dsbVar2 = (dsb) arrayList2.get(i3);
            if ("application/x-mpegurl".equalsIgnoreCase(dsbVar2.mime_type) && (str = dsbVar2.file_name_fixed) != null && str.startsWith("mtproto")) {
                try {
                    longSparseArray.put(Long.parseLong(dsbVar2.file_name_fixed.substring(7)), dsbVar2);
                    arrayList2.remove(i3);
                    i3--;
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                dsb dsbVar3 = (dsb) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(dsbVar3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(dsbVar3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(dsbVar3.mime_type)) {
                    znf d = znf.d(i, dsbVar3, (dsb) longSparseArray.get(dsbVar3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (dsbVar3 == dsbVar) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            znf znfVar = (znf) arrayList3.get(i5);
            String str2 = znfVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(znfVar.m) && !"hevc".equals(znfVar.m) && !"h265".equals(znfVar.m) && !"vp9".equals(znfVar.m)) || D0(znfVar.m))) {
                arrayList4.add(znfVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((znf) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            znf znfVar2 = (znf) obj;
            if (znfVar2.b) {
                arrayList6.add(new xnf(znfVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size2) {
                        xnfVar = null;
                        break;
                    }
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    xnfVar = (xnf) obj2;
                    if (!xnfVar.a && xnfVar.b == znfVar2.i && xnfVar.c == znfVar2.j) {
                        break;
                    }
                }
                if (xnfVar == null || yda.N0) {
                    arrayList6.add(new xnf(znfVar2));
                } else {
                    xnfVar.d.add(znfVar2);
                }
            }
        }
        return arrayList6;
    }

    public static znf a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((xnf) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                znf znfVar = (znf) obj2;
                if (znfVar.b && znfVar.b()) {
                    return znfVar;
                }
            }
        }
        int size3 = arrayList.size();
        znf znfVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((xnf) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                znf znfVar3 = (znf) obj4;
                if (!znfVar3.b && D0(znfVar3.m) && (znfVar2 == null || (i = znfVar3.i * znfVar3.j) > (i2 = znfVar2.i * znfVar2.j) || (i == i2 && znfVar3.l < znfVar2.l))) {
                    znfVar2 = znfVar3;
                }
            }
        }
        if (znfVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((xnf) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    znf znfVar4 = (znf) obj6;
                    if (znfVar2 == null || znfVar2.i * znfVar2.j > znfVar4.i * znfVar4.j || znfVar4.l < znfVar2.l) {
                        znfVar2 = znfVar4;
                    }
                }
            }
        }
        return znfVar2;
    }

    public static znf b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((xnf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                znf znfVar = (znf) obj2;
                if (znfVar.b()) {
                    return znfVar;
                }
            }
        }
        int size3 = arrayList.size();
        znf znfVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((xnf) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                znf znfVar3 = (znf) obj4;
                if (!znfVar3.b && (znfVar2 == null || znfVar2.i * znfVar2.j > znfVar3.i * znfVar3.j || znfVar3.l < znfVar2.l)) {
                    if (znfVar3.i <= 900 && znfVar3.j <= 900) {
                        znfVar2 = znfVar3;
                    }
                }
            }
        }
        if (znfVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((xnf) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    znf znfVar4 = (znf) obj6;
                    if (znfVar2 == null || znfVar2.i * znfVar2.j > znfVar4.i * znfVar4.j || znfVar4.l < znfVar2.l) {
                        znfVar2 = znfVar4;
                    }
                }
            }
        }
        return znfVar2;
    }

    public static void m0(n57 n57Var, boolean z) {
        if (n57Var == null) {
            return;
        }
        a.b.getSharedPreferences("media_saved_pos", 0).edit().putBoolean(n57.E0(n57Var.k) + "_" + n57Var.j1() + "loop", z).apply();
    }

    public static void n0(xnf xnfVar, n57 n57Var) {
        if (n57Var == null) {
            return;
        }
        long E0 = n57.E0(n57Var.k);
        int j1 = n57Var.j1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (xnfVar == null) {
            edit.remove(E0 + "_" + j1 + "q2");
        } else {
            String str = E0 + "_" + j1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(xnfVar.b);
            sb.append("x");
            sb.append(xnfVar.c);
            sb.append(xnfVar.a ? "s" : "");
            edit.putString(str, sb.toString());
        }
        edit.apply();
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new iia();
        }
        m64 m64Var = this.d;
        if (m64Var != null) {
            m64Var.r1(list);
            iia iiaVar = this.j0;
            if (iiaVar != null) {
                this.d.s1(iiaVar);
            }
        }
    }

    public final void B0(float f) {
        m64 m64Var = this.d;
        if (m64Var != null) {
            m64Var.R(f);
        }
        m64 m64Var2 = this.e;
        if (m64Var2 != null) {
            m64Var2.R(f);
        }
    }

    public final void C0(lp3 lp3Var) {
        this.b = lp3Var;
        m64 m64Var = this.d;
        if (lp3Var != null) {
            m64Var.s0 = new ce2(lp3Var, (byte) 6);
        } else {
            m64Var.s0 = null;
        }
    }

    @Override // ri8
    public final void F(v54 v54Var) {
        pm.h3(new mif(this, v54Var, (byte) 16));
    }

    public final void H() {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put(yi8.c.a, 144179200);
        ug0 ug0Var = new ug0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        bc3.a(i2, 0, "bufferForPlaybackMs", "0");
        bc3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        bc3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        bc3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        bc3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        bc3.a(0, 0, "backBufferDurationMs", "0");
        bc3 bc3Var = new bc3(ug0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        byte b = 4;
        if (this.d == null) {
            mc3 vnfVar = this.O != null ? new vnf(this, a.b) : new mc3(a.b);
            vnfVar.c = true;
            w54 w54Var = new w54(a.b);
            d7i.q(!w54Var.A);
            w54Var.c = new ec3(vnfVar, b);
            w54Var.d(this.f);
            w54Var.c(bc3Var);
            w54Var.b();
            m64 a = w54Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            iia iiaVar = this.j0;
            if (iiaVar != null) {
                this.d.s1(iiaVar);
            }
            this.d.i0(new h10(3, 0, 1, 1, false, 0, true), false);
            p93 p93Var = this.d.s;
            p93Var.getClass();
            p93Var.f.a(this);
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
                        m64 m64Var = this.d;
                        m64Var.B1();
                        m64Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            this.d.n0(this.b0 ? 2 : 0);
        }
        if (this.y && this.e == null) {
            w54 w54Var2 = new w54(a.b);
            w54Var2.d(this.f);
            w54Var2.c(bc3Var);
            w54Var2.b();
            m64 a2 = w54Var2.a();
            this.e = a2;
            a2.i0(new h10(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new w40(this, b));
            this.e.V(this.x);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r7.b0 != 0.0f) goto L16;
     */
    @Override // ri8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(int i, boolean z) {
        m64 m64Var = this.d;
        if (m64Var != null) {
            boolean s = m64Var.s();
            int h = this.d.h();
            if (this.R != s || this.Q != h) {
                this.N.onStateChanged(s, h);
                this.R = s;
                this.Q = h;
            }
        }
        if (z && i == 3) {
            m64 m64Var2 = this.d;
            if (m64Var2 != null) {
                m64Var2.B1();
            }
            if (this.c0) {
                jq7.e().k(jq7.Q4, this);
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
            unf unfVar = this.O;
            if (unfVar != null) {
                unfVar.t0(false, null);
            }
        }
    }

    public final long J() {
        m64 m64Var = this.d;
        if (m64Var != null) {
            return this.w ? m64Var.b0() : m64Var.getDuration();
        }
        return 0L;
    }

    public final dh2 Q(String str, String str2, String str3) {
        if (this.S == null) {
            if (this.W == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.W.getQueryParameter("mime");
            bh2 bh2Var = new bh2(TextUtils.isEmpty(queryParameter) ? "video/mp4" : queryParameter, this.W, concat);
            bh2Var.e = str2;
            bh2Var.f = str3;
            return new dh2(new ch2(bh2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((xnf) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                znf znfVar = (znf) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(znfVar.c);
                String sb2 = sb.toString();
                dsb dsbVar = znfVar.g;
                String str4 = dsbVar != null ? dsbVar.mime_type : null;
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                bh2 bh2Var2 = new bh2(str4, znfVar.d, sb2);
                bh2Var2.e = str2;
                bh2Var2.f = str3;
                int i4 = znfVar.i;
                int i5 = znfVar.j;
                bh2Var2.a = i4;
                bh2Var2.b = i5;
                arrayList.add(new ch2(bh2Var2));
                size = i3;
            }
        }
        return new dh2(arrayList);
    }

    public final dsb R() {
        ArrayList arrayList;
        znf znfVar;
        dsb dsbVar;
        m64 m64Var = this.d;
        if (m64Var == null) {
            return null;
        }
        if (!this.m0 && (znfVar = this.U) != null && (dsbVar = znfVar.g) != null) {
            return dsbVar;
        }
        m64Var.B1();
        wo4 wo4Var = m64Var.S;
        long j = wo4Var == null ? 0L : wo4Var.p;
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
            ArrayList arrayList2 = ((xnf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                znf znfVar2 = (znf) obj2;
                if (znfVar2.c == j) {
                    return znfVar2.g;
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
        m64 m64Var = this.d;
        if (m64Var != null) {
            return m64Var.l();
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
                    dsb R = this.m0 ? R() : null;
                    if (R != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            ArrayList arrayList = Z(i2).d;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((znf) obj).c == R.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    m64 m64Var = this.d;
                    m64Var.B1();
                    wo4 wo4Var = m64Var.S;
                    if (wo4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            xnf Z = Z(i4);
                            if (!Z.a && wo4Var.A == Z.b && wo4Var.B == Z.c && wo4Var.k == ((int) Math.floor(((znf) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                xc4.g(e, true);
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
        m64 m64Var = this.d;
        if (m64Var != null) {
            return m64Var.getDuration();
        }
        return 0L;
    }

    public final r5b V(r5b r5bVar) {
        if (r5bVar == null) {
            r5bVar = new r5b();
        }
        try {
            m64 m64Var = this.d;
            m64Var.B1();
            MediaFormat mediaFormat = ((po6) m64Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    r5bVar.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    r5bVar.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return r5bVar;
    }

    public final xnf W(Boolean bool) {
        xnf xnfVar = null;
        for (int i = 0; i < Y(); i++) {
            xnf Z = Z(i);
            if (Z.a == bool.booleanValue() && (xnfVar == null || xnfVar.b * xnfVar.c < Z.b * Z.c)) {
                xnfVar = Z;
            }
        }
        return xnfVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final xnf Z(int i) {
        ArrayList arrayList = this.S;
        return arrayList == null ? W(Boolean.FALSE) : (i < 0 || i >= arrayList.size()) ? W(Boolean.FALSE) : (xnf) this.S.get(i);
    }

    public final boolean c0() {
        if (this.y && this.M) {
            return true;
        }
        m64 m64Var = this.d;
        return m64Var != null && m64Var.s();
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
            ArrayList arrayList3 = ((xnf) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                znf znfVar = (znf) obj2;
                long j = znfVar.c;
                Uri uri = znfVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(znfVar.e, znfVar.f);
                if (znfVar.f != null) {
                    this.V.add(znfVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(znfVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(znfVar.i);
                    sb2.append("x");
                    sb2.append(znfVar.j);
                    String str2 = znfVar.m;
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
                        qm8.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (znfVar.b() && znfVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(znfVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(znfVar.a);
                    sb2.append("\"\n");
                    if (znfVar.c()) {
                        sb2.append(znfVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(znfVar.e);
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.Q4 || ((aof) objArr[0]) == this || !c0() || this.H) {
            return;
        }
        f0();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    public final ki0 e0(long j, Uri uri, String str) {
        ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory;
        iu6 iu6Var;
        byte b;
        ku6 ku6Var;
        fs3 j2;
        fs3 fs3Var;
        ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory2 = this.h;
        du6 du6Var = new du6();
        gu6 gu6Var = new gu6();
        List list = Collections.EMPTY_LIST;
        sn4 sn4Var = xp5.b;
        da9 da9Var = da9.e;
        iu6 iu6Var2 = new iu6();
        mu6 mu6Var = mu6.d;
        d7i.q(gu6Var.b == null || gu6Var.a != null);
        if (uri != null) {
            hu6 hu6Var = gu6Var.a != null ? new hu6(gu6Var) : null;
            extendedDefaultDataSourceFactory = extendedDefaultDataSourceFactory2;
            b = 1;
            iu6Var = iu6Var2;
            ku6Var = new ku6(uri, null, hu6Var, null, list, null, da9Var, -9223372036854775807L);
        } else {
            extendedDefaultDataSourceFactory = extendedDefaultDataSourceFactory2;
            iu6Var = iu6Var2;
            b = 1;
            ku6Var = null;
        }
        pu6 pu6Var = new pu6("", new fu6(du6Var), ku6Var, new ju6(iu6Var), xu6.M, mu6Var);
        if (j != 0) {
            tz1 tz1Var = new tz1((Object) this, j, (byte) 17);
            jx8 jx8Var = new jx8(new bb3(), b);
            Object obj = new Object();
            kfi kfiVar = new kfi();
            pu6Var.b.getClass();
            pu6Var.b.getClass();
            hu6 hu6Var2 = pu6Var.b.c;
            if (hu6Var2 == null) {
                fs3Var = fs3.u;
            } else {
                synchronized (obj) {
                    j2 = !hu6Var2.equals(null) ? qg2.j(hu6Var2) : null;
                    j2.getClass();
                }
                fs3Var = j2;
            }
            return new xx8(pu6Var, tz1Var, jx8Var, fs3Var, kfiVar, TLObject.FLAG_20, null);
        }
        str.getClass();
        if (str.equals("hls")) {
            final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory3 = extendedDefaultDataSourceFactory;
            HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
            HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
            if (hlsMediaSource$Factory == null) {
                ?? r1 = new b17(extendedDefaultDataSourceFactory3) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory
                    public final o53 a;
                    public gb3 b;
                    public cri c;
                    public final qg2 i = new qg2((byte) 9);
                    public final kci f = new kci((byte) 18);
                    public final o93 g = kb3.Q;
                    public final kfi j = new kfi();
                    public final qh7 h = new qh7((byte) 18);
                    public final boolean l = true;
                    public final long m = -9223372036854775807L;
                    public final boolean k = true;
                    public byte e = 3;
                    public boolean d = true;

                    {
                        this.a = new o53((Object) extendedDefaultDataSourceFactory3, (byte) 2);
                    }

                    @Override // b17
                    public final b17 a() {
                        this.d = true;
                        return this;
                    }

                    @Override // b17
                    public final b17 b() {
                        this.e = (byte) 3;
                        return this;
                    }

                    @Override // b17
                    public final b17 c(cri criVar) {
                        this.c = criVar;
                        return this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [nf3] */
                    @Override // b17
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final ti5 d(pu6 pu6Var2) {
                        pu6Var2.b.getClass();
                        gb3 gb3Var = this.b;
                        if (gb3Var == null) {
                            gb3Var = new gb3();
                            gb3Var.c = new cri((byte) 18);
                            gb3Var.b = (byte) 3;
                            this.b = gb3Var;
                        }
                        gb3 gb3Var2 = gb3Var;
                        cri criVar = this.c;
                        if (criVar != null) {
                            gb3Var2.c = criVar;
                        }
                        gb3Var2.a = this.d;
                        gb3Var2.b = this.e;
                        List list2 = pu6Var2.b.e;
                        boolean isEmpty = list2.isEmpty();
                        kci kciVar = this.f;
                        if (!isEmpty) {
                            kciVar = new nf3(kciVar, list2, false, (byte) 8);
                        }
                        fs3 r = this.i.r(pu6Var2);
                        this.g.getClass();
                        o53 o53Var = this.a;
                        kfi kfiVar2 = this.j;
                        return new ti5(pu6Var2, o53Var, gb3Var2, this.h, r, kfiVar2, new kb3(o53Var, kfiVar2, kciVar), this.m, this.k, this.l ? 1 : 0);
                    }
                };
                this.e0 = r1;
                hlsMediaSource$Factory2 = r1;
            }
            return hlsMediaSource$Factory2.d(pu6Var);
        }
        if (!str.equals("dash")) {
            wx8 wx8Var = this.f0;
            if (wx8Var == null) {
                wx8Var = new wx8(extendedDefaultDataSourceFactory, new bb3());
                this.f0 = wx8Var;
            }
            return wx8Var.d(pu6Var);
        }
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory4 = extendedDefaultDataSourceFactory;
        DashMediaSource$Factory dashMediaSource$Factory = this.d0;
        DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
        if (dashMediaSource$Factory == null) {
            ?? r12 = new b17(extendedDefaultDataSourceFactory4) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory
                public final xy6 a;
                public final n63 b;
                public final qg2 c;
                public final qh7 d;
                public final kfi e;
                public final short f;
                public final int g;

                {
                    xy6 xy6Var = new xy6(extendedDefaultDataSourceFactory4);
                    this.a = xy6Var;
                    this.b = extendedDefaultDataSourceFactory4;
                    this.c = new qg2((byte) 9);
                    this.e = new kfi();
                    this.f = (short) 30000;
                    this.g = 5000000;
                    this.d = new qh7((byte) 18);
                    ((n41) xy6Var.c).b = true;
                }

                @Override // b17
                public final b17 a() {
                    ((n41) this.a.c).b = true;
                    return this;
                }

                @Override // b17
                public final b17 b() {
                    Object obj2 = this.a.c;
                    return this;
                }

                @Override // b17
                public final b17 c(cri criVar) {
                    ((n41) this.a.c).c = criVar;
                    return this;
                }

                @Override // b17
                public final ki0 d(pu6 pu6Var2) {
                    v18 v18Var;
                    pu6Var2.b.getClass();
                    v18 i53Var = new i53();
                    List list2 = pu6Var2.b.e;
                    if (list2.isEmpty()) {
                        v18Var = i53Var;
                    } else {
                        v18Var = new cu3(i53Var, list2, false, (byte) 7);
                    }
                    return new q53(pu6Var2, this.b, v18Var, this.a, this.d, this.c.r(pu6Var2), this.e, this.f, this.g);
                }
            };
            this.d0 = r12;
            dashMediaSource$Factory2 = r12;
        }
        return dashMediaSource$Factory2.d(pu6Var);
    }

    public void f0() {
        this.M = false;
        m64 m64Var = this.d;
        if (m64Var != null) {
            m64Var.V(false);
        }
        m64 m64Var2 = this.e;
        if (m64Var2 != null) {
            m64Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.t0(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (!this.y || (this.L && this.K)) {
            m64 m64Var = this.d;
            if (m64Var != null) {
                m64Var.V(true);
            }
            m64 m64Var2 = this.e;
            if (m64Var2 != null) {
                m64Var2.V(true);
                return;
            }
            return;
        }
        m64 m64Var3 = this.d;
        if (m64Var3 != null) {
            m64Var3.V(false);
        }
        m64 m64Var4 = this.e;
        if (m64Var4 != null) {
            m64Var4.V(false);
        }
    }

    @Override // ri8
    public final void h(bpf bpfVar) {
        if (Objects.equals(bpfVar, bpf.d)) {
            return;
        }
        this.N.onVideoSizeChanged(bpfVar.a, bpfVar.b, 0, bpfVar.c);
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

    public final void j0(ArrayList arrayList, xnf xnfVar) {
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = xnfVar;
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
        this.l0 = (xnfVar == null || (arrayList2 = this.S) == null) ? -1 : arrayList2.indexOf(xnfVar);
        v0(true, xnfVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        bk6 bk6Var = null;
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
        bk6 bk6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            bk6 bk6Var3 = new bk6(e0(0L, uri3, str3));
            if (i == 0) {
                bk6Var = bk6Var3;
            } else {
                bk6Var2 = bk6Var3;
            }
        }
        this.d.o1(bk6Var, true);
        this.d.a();
        this.e.o1(bk6Var2, true);
        this.e.a();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        m64 m64Var = this.d;
        if (m64Var != null) {
            m64Var.h1();
            this.d = null;
        }
        m64 m64Var2 = this.e;
        if (m64Var2 != null) {
            m64Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            jq7.e().n(this, jq7.Q4);
        }
    }

    @Override // ri8
    public final void o(u8f u8fVar) {
        bd8 bd8Var = this.q0;
        if (bd8Var != null) {
            pm.h3(bd8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override // dl
    public final void onRenderedFirstFrame(cl clVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        ynf ynfVar = this.N;
        if (ynfVar != null) {
            ynfVar.onRenderedFirstFrame(clVar);
        }
    }

    @Override // dl
    public final void onSeekStarted(cl clVar) {
        ynf ynfVar = this.N;
        if (ynfVar != null) {
            ynfVar.onSeekStarted(clVar);
        }
    }

    public final void p0(long j, boolean z) {
        m64 m64Var = this.d;
        if (m64Var != null) {
            m64Var.q1(z ? ry9.d : ry9.c);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            this.d.q1(z ? ry9.d : ry9.c);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            m64 m64Var = this.d;
            if (m64Var != null) {
                m64Var.n0(z ? 2 : 0);
            }
        }
    }

    public final void s0(boolean z) {
        m64 m64Var = this.d;
        if (m64Var != null) {
            m64Var.R(z ? 0.0f : 1.0f);
        }
        m64 m64Var2 = this.e;
        if (m64Var2 != null) {
            m64Var2.R(z ? 0.0f : 1.0f);
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            m64 m64Var = this.d;
            if (m64Var != null) {
                m64Var.V(false);
            }
            m64 m64Var2 = this.e;
            if (m64Var2 != null) {
                m64Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        m64 m64Var3 = this.d;
        if (m64Var3 != null) {
            m64Var3.V(z);
        }
        m64 m64Var4 = this.e;
        if (m64Var4 != null) {
            m64Var4.V(z);
        }
    }

    @Override // dl
    public final void u(cl clVar, tu6 tu6Var) {
        wo4 wo4Var;
        int i = tu6Var.b;
        if ((i == 0 || i == 2) && (wo4Var = tu6Var.c) != null) {
            long j = wo4Var.p;
            if (j == 0 || j == this.n0) {
                return;
            }
            this.n0 = j;
            bd8 bd8Var = this.q0;
            if (bd8Var != null) {
                pm.h3(bd8Var);
            }
        }
    }

    public void u0(float f) {
        try {
            m64 m64Var = this.d;
            if (m64Var != null) {
                m64Var.e(new di8(f, f > 1.0f ? 0.98f : 1.0f));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(boolean z, xnf xnfVar) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        r8f r8fVar;
        int i4;
        xnf xnfVar2;
        m64 m64Var = this.d;
        if (m64Var != null) {
            boolean j = m64Var.j();
            long l = this.d.l();
            if (!z) {
                this.p0 = l;
                this.o0 = this.d.getDuration();
            }
            this.T = xnfVar;
            md3 md3Var = this.f;
            int i5 = 0;
            if (xnfVar == null) {
                Uri d0 = d0(this.S);
                int i6 = 0;
                while (true) {
                    if (i6 >= Y()) {
                        xnfVar2 = null;
                        break;
                    }
                    xnfVar2 = Z(i6);
                    if (xnfVar2.a) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (xnfVar2 != null) {
                    ArrayList arrayList = xnfVar2.d;
                    if (arrayList.size() == 1 && ((znf) arrayList.get(0)).b()) {
                        this.m0 = false;
                        this.k0 = true;
                        this.T = xnfVar2;
                        m64 m64Var2 = this.d;
                        znf a = xnfVar2.a();
                        this.U = a;
                        m64Var2.o1(e0(0L, a.d, "other"), false);
                        i5 = 1;
                        z2 = j;
                    }
                }
                if (d0 != null) {
                    this.k0 = false;
                    hd3 hd3Var = md3Var.f;
                    hd3Var.getClass();
                    gd3 gd3Var = new gd3(hd3Var);
                    gd3Var.c();
                    md3Var.m(new hd3(gd3Var));
                    if (!this.m0) {
                        this.m0 = true;
                        this.U = null;
                        this.n0 = 0L;
                        this.d.o1(e0(0L, d0, "hls"), false);
                    }
                    z2 = j;
                } else {
                    xnf W = W(Boolean.TRUE);
                    if (W == null) {
                        W = W(Boolean.FALSE);
                    }
                    if (W == null || W.d.isEmpty()) {
                        return;
                    }
                    this.m0 = false;
                    this.T = W;
                    this.k0 = W.a;
                    m64 m64Var3 = this.d;
                    znf a2 = W.a();
                    this.U = a2;
                    m64Var3.o1(e0(0L, a2.d, "other"), false);
                }
                i5 = 1;
                z2 = j;
            } else {
                ArrayList arrayList2 = xnfVar.d;
                this.k0 = false;
                if (arrayList2.isEmpty()) {
                    return;
                }
                Uri d02 = arrayList2.size() > 1 ? d0(this.S) : null;
                if (d02 == null || arrayList2.size() == 1 || md3Var.c == null) {
                    z2 = j;
                    this.m0 = false;
                    m64 m64Var4 = this.d;
                    znf a3 = xnfVar.a();
                    this.U = a3;
                    m64Var4.o1(e0(0L, a3.d, "other"), false);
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
                    hd3 hd3Var2 = md3Var.f;
                    hd3Var2.getClass();
                    gd3 gd3Var2 = new gd3(hd3Var2);
                    gd3Var2.c();
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        int i8 = i7 + 1;
                        znf znfVar = (znf) arrayList2.get(i7);
                        try {
                            int indexOf = this.V.indexOf(znfVar);
                            jv4 jv4Var = md3Var.c;
                            int i9 = i5;
                            while (i9 < jv4Var.a) {
                                m8f m8fVar = ((m8f[]) jv4Var.c)[i9];
                                z3 = j;
                                int i10 = 0;
                                while (i10 < m8fVar.a) {
                                    try {
                                        l8f a4 = m8fVar.a(i10);
                                        i2 = i;
                                        i3 = size;
                                        int i11 = 0;
                                        while (i11 < a4.a) {
                                            try {
                                                wo4 wo4Var = a4.d[i11];
                                                int i12 = i9;
                                                try {
                                                    i4 = Integer.parseInt(wo4Var.a);
                                                } catch (Exception unused) {
                                                    i4 = -1;
                                                }
                                                if (i4 >= 0 && indexOf == i4) {
                                                    r8fVar = new r8f(a4, i11);
                                                    break;
                                                }
                                                int i13 = indexOf;
                                                if (wo4Var.A == znfVar.i && wo4Var.B == znfVar.j) {
                                                    r8fVar = new r8f(a4, i11);
                                                    break;
                                                } else {
                                                    i11++;
                                                    i9 = i12;
                                                    indexOf = i13;
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                xc4.g(e, true);
                                                r8fVar = null;
                                                if (r8fVar != null) {
                                                }
                                                i = i2;
                                                i7 = i8;
                                                j = z3;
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
                                        xc4.g(e, true);
                                        r8fVar = null;
                                        if (r8fVar != null) {
                                        }
                                        i = i2;
                                        i7 = i8;
                                        j = z3;
                                        size = i3;
                                        i5 = 0;
                                    }
                                }
                                i9++;
                                j = z3;
                            }
                            z3 = j;
                            i2 = i;
                            i3 = size;
                        } catch (Exception e3) {
                            e = e3;
                            z3 = j;
                        }
                        r8fVar = null;
                        if (r8fVar != null) {
                            gd3Var2.H.put(r8fVar.a, r8fVar);
                        }
                        i = i2;
                        i7 = i8;
                        j = z3;
                        size = i3;
                        i5 = 0;
                    }
                    z2 = j;
                    md3Var.m(new hd3(gd3Var2));
                    i5 = i;
                }
            }
            if (i5 != 0) {
                this.d.a();
                if (!z) {
                    this.d.l1(l);
                    if (z2) {
                        this.d.V(true);
                    }
                }
                bd8 bd8Var = this.q0;
                if (bd8Var != null) {
                    pm.h3(bd8Var);
                }
                t0.add(Integer.valueOf(this.a));
            }
        }
    }

    @Override // dl
    public final void w(cl clVar, int i) {
        if (i == 1) {
            ynf ynfVar = this.N;
            if (ynfVar != null) {
                ynfVar.onSeekFinished(clVar);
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
        m64 m64Var = this.d;
        if (m64Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            m64Var.i0(new h10(i5, 0, i4, 1, false, 0, true), false);
        }
        m64 m64Var2 = this.e;
        if (m64Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            m64Var2.i0(new h10(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            m64 m64Var = this.d;
            if (m64Var == null) {
                return;
            }
            m64Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        if (this.r != surfaceView) {
            this.r = surfaceView;
            m64 m64Var = this.d;
            if (m64Var == null) {
                return;
            }
            m64Var.B1();
            m64Var.Q(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // ri8
    public final void z(w8f w8fVar) {
        bd8 bd8Var = this.q0;
        if (bd8Var != null) {
            pm.h3(bd8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            m64 m64Var = this.d;
            if (m64Var == null) {
                return;
            }
            m64Var.v1(textureView);
        }
    }

    @Override // ri8
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override // ri8
    public final void B(xu6 xu6Var) {
    }

    @Override // ri8
    public final void C(xu6 xu6Var) {
    }

    @Override // ri8
    public final void E(v54 v54Var) {
    }

    @Override // ri8
    public final void G(da9 da9Var) {
    }

    @Override // ri8
    public final void K(di8 di8Var) {
    }

    @Override // ri8
    public final void L(pi8 pi8Var) {
    }

    @Override // ri8
    public final void M(tg7 tg7Var) {
    }

    @Override // ri8
    public final void P(boolean z) {
    }

    @Override // dl
    public final void a(tu6 tu6Var) {
    }

    @Override // dl
    public final void b(a93 a93Var) {
    }

    @Override // ri8
    public final void d(int i) {
    }

    @Override // dl
    public final void e(bpf bpfVar) {
    }

    @Override // dl
    public final void f(v54 v54Var) {
    }

    @Override // ri8
    public final void g(int i) {
    }

    @Override // ri8
    public final void i(int i) {
    }

    @Override // ri8
    public final void j(boolean z) {
    }

    @Override // ri8
    public final void k(qi8 qi8Var) {
    }

    @Override // ri8
    public final void l(boolean z) {
    }

    @Override // ri8
    public final void m(int i) {
    }

    @Override // ri8
    public final void n(h10 h10Var) {
    }

    @Override // ri8
    public final void p(boolean z) {
    }

    @Override // ri8
    public final void r(float f) {
    }

    @Override // ri8
    public final void t(int i) {
    }

    @Override // ri8
    public final void v(boolean z) {
    }

    @Override // ri8
    public final void x(t33 t33Var) {
    }

    @Override // ri8
    public final void D(dze dzeVar, int i) {
    }

    @Override // ri8
    public final void N(int i, int i2) {
    }

    @Override // ri8
    public final void q(int i, boolean z) {
    }

    @Override // ri8
    public final void s(int i, pu6 pu6Var) {
    }

    @Override // dl
    public final void y(m64 m64Var, yg2 yg2Var) {
    }

    @Override // ri8
    public final void A(int i, si8 si8Var, si8 si8Var2) {
    }

    @Override // dl
    public final void c(cl clVar, int i, long j) {
    }

    public aof() {
        this(true, false);
    }
}
