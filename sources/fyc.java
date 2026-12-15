// default package

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class fyc implements ar3 {
    public static boolean s0;
    public static final HashMap t0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public br3 H;
    public ah2 I;
    public final wxc J;
    public String K;
    public final ayc L;
    public String[] M;
    public boolean N;
    public vxc O;
    public long R;
    public long S;
    public boolean X;
    public br3 Y;
    public final Context a;
    public final ayc a0;
    public final c b;
    public n7 b0;
    public int c0;
    public qp3 d;
    public int d0;
    public iub e;
    public float e0;
    public br3 f;
    public int g0;
    public iyc h;
    public String j0;
    public int k0;
    public String l0;
    public boolean m0;
    public boolean n0;
    public final wxc o0;
    public final ayc p0;
    public String q0;
    public long r;
    public final wxc r0;
    public long s;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public byte c = 0;
    public String n = "";
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public float T = 0.0f;
    public float U = 1.0f;
    public float V = 0.0f;
    public float W = 1.0f;
    public final float[] Z = new float[3];
    public String f0 = "";
    public final int[] h0 = new int[2];
    public final int[] i0 = new int[2];

    public fyc(Context context, c cVar) {
        byte b = 0;
        this.J = new wxc(this, b);
        this.L = new ayc(this, b);
        byte b2 = 1;
        this.a0 = new ayc(this, b2);
        byte b3 = 2;
        this.o0 = new wxc(this, b2);
        this.p0 = new ayc(this, b3);
        this.r0 = new wxc(this, b3);
        this.a = context;
        this.b = cVar;
    }

    public static String A(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            if (Character.isLetterOrDigit(codePointAt)) {
                sb.appendCodePoint(Character.toLowerCase(codePointAt));
            }
            i += Character.charCount(codePointAt);
        }
        return sb.length() == 0 ? str : sb.toString();
    }

    public static ArrayList z(String[] strArr, boolean z, xmc xmcVar) {
        xmc xmcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            jp3 Y = DictationAsr.Y(str);
            String[] d = Y != null ? Y.d(str) : new String[0];
            if (d.length < 2) {
                arrayList.add(null);
                xmcVar2 = xmcVar;
            } else {
                String z0 = DictationAsr.z0(Y, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < d.length; i4++) {
                    arrayList2.add(zp3.R(d[i4]));
                    if (!z && DictationAsr.F(str) && d[i4].equals(z0)) {
                        i3 = i4;
                    }
                }
                xmcVar2 = xmcVar;
                arrayList.add(new byc(zp3.S(z0), arrayList2, i3, new kr2(str, d, xmcVar2, i2, (byte) 8)));
            }
            xmcVar = xmcVar2;
            i = i2;
        }
        return arrayList;
    }

    @Override // ar3
    public final void a(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = ct8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            bg4.b(p.toString());
            this.f = null;
            if (bef.a == this) {
                bef.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            iyc iycVar = this.h;
            if (isEmpty) {
                if (iycVar != null) {
                    iycVar.m();
                }
            } else if (iycVar != null) {
                iycVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Q;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    public final void c() {
        String u0 = DictationAsr.u0();
        if (u0 != null) {
            String L = zp3.L(u0);
            iyc iycVar = this.h;
            if (iycVar != null) {
                iycVar.setLanguage(L);
            }
            vxc vxcVar = this.O;
            if (vxcVar == null || !this.N) {
                return;
            }
            this.q0 = L;
            vxcVar.setLanguage(L);
        }
    }

    @Override // ar3
    public final void e(float f) {
        if (this.c == 2) {
            if (this.N) {
                vxc vxcVar = this.O;
                if (vxcVar != null) {
                    vxcVar.setLevel(f);
                    return;
                }
                return;
            }
            iyc iycVar = this.h;
            if (iycVar != null) {
                iycVar.setLevel(f);
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.P;
        ArrayList arrayList2 = this.Q;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    public final boolean[] g(ArrayList arrayList, float f, float f2) {
        boolean[] zArr = new boolean[arrayList.size()];
        if (this.c == 4) {
            long j = this.S;
            if (j > 0 && (f > 0.001f || f2 < 0.999f)) {
                float f3 = j;
                long j2 = (long) (f * f3);
                long j3 = (long) (f2 * f3);
                int i = 0;
                long j4 = 0;
                while (i < arrayList.size()) {
                    long j5 = ((eyc) arrayList.get(i)).b;
                    long max = ((((eyc) arrayList.get(i)).c >= 0 ? ((eyc) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    @Override // ar3
    public final void h(String str) {
        k(-1, str);
    }

    public final void i(boolean z) {
        bm.r(this.J);
        ah2 ah2Var = this.I;
        br3 br3Var = this.H;
        this.I = null;
        this.H = null;
        if (ah2Var == null) {
            return;
        }
        if (z && br3Var != null) {
            bg4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            br3Var.c();
        }
        f();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            eyc eycVar = (eyc) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(eycVar.a);
        }
        ah2Var.a(o(0L, -1L, sb.toString()));
    }

    public final void j(String str, boolean z) {
        iyc iycVar;
        vxc vxcVar;
        vxc vxcVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.O == null) {
            return;
        }
        boolean z2 = this.N && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.N && this.c != 0 && !z2) {
            t0.remove(t());
        }
        if (this.c != 0) {
            StringBuilder p = ct8.p("VoiceLive: dispose (", str, ") state=");
            byte b2 = this.c;
            p.append(b2 == 2 ? "live" : b2 == 3 ? "review" : b2 == 4 ? "paused" : "buffering");
            p.append(" chars=");
            p.append(this.n.length());
            p.append(" chunks=");
            o40.q(this.y, p);
        }
        this.c = (byte) 0;
        this.K = null;
        bm.r(this.a0);
        br3 br3Var = this.Y;
        if (br3Var != null) {
            br3Var.c();
            this.Y = null;
        }
        m(true);
        if (z2) {
            if (this.Y == null) {
                f();
            }
            cyc cycVar = new cyc();
            ArrayList arrayList = cycVar.a;
            ArrayList arrayList2 = this.P;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                eyc eycVar = (eyc) obj;
                eyc eycVar2 = new eyc(eycVar.a, eycVar.b);
                eycVar2.c = eycVar.c;
                arrayList.add(eycVar2);
            }
            ArrayList arrayList3 = this.Q;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                eyc eycVar3 = (eyc) obj2;
                eyc eycVar4 = new eyc(eycVar3.a, eycVar3.b);
                eycVar4.c = eycVar3.c;
                arrayList.add(eycVar4);
            }
            cycVar.b = this.S;
            cycVar.c = this.T;
            cycVar.d = this.U;
            cycVar.e = this.j0;
            cycVar.g = this.k0;
            cycVar.f = this.l0;
            cycVar.h = this.m0;
            cycVar.i = this.q0;
            t0.put(t(), cycVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.j0 != null ? ", styled / edited" : "");
            sb.append(")");
            bg4.b(sb.toString());
        }
        this.j0 = null;
        this.l0 = null;
        this.n0 = false;
        if (!z || (vxcVar2 = this.O) == null || !vxcVar2.Q) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (vxcVar = this.O) != null && vxcVar.Q) {
            vxcVar.Q = false;
            vxcVar.e0 = -1;
            vxcVar.invalidate();
        }
        bm.r(this.L);
        DictationAsr.h0(this.r0);
        bm.r(this.p0);
        bm.r(this.o0);
        if (bef.a == this) {
            bef.a = null;
        }
        br3 br3Var2 = this.f;
        if (br3Var2 != null) {
            br3Var2.c();
            this.f = null;
        }
        qp3 qp3Var = this.d;
        if (qp3Var != null) {
            qp3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (iycVar = this.h) == null) {
            return;
        }
        iycVar.m();
    }

    @Override // ar3
    public final void k(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            iyc iycVar = this.h;
            if (iycVar != null) {
                iycVar.t(i, str);
            }
        }
    }

    @Override // ar3
    public final void l(String str) {
        String L = str == null ? null : zp3.L(str);
        iyc iycVar = this.h;
        if (iycVar != null && this.c == 2) {
            iycVar.setLanguage(L);
        }
        vxc vxcVar = this.O;
        if (vxcVar != null && this.N && this.c == 2) {
            this.q0 = L;
            vxcVar.setLanguage(L);
        }
    }

    public final void m(boolean z) {
        n7 n7Var = this.b0;
        if (n7Var == null) {
            return;
        }
        this.b0 = null;
        String obj = n7Var.getText() == null ? this.n : n7Var.getText().toString();
        this.n = obj;
        this.j0 = obj.trim();
        this.k0 = b().size();
        if (z && this.O != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.O.E(arrayList, null, false);
        }
        if (n7Var.hasFocus()) {
            bm.w1(n7Var);
        }
        bm.E2(n7Var);
    }

    public final void n(Object obj) {
        if (obj == null || this.n0 || this.O == null) {
            return;
        }
        if (this.b0 != null) {
            m(false);
        }
        String str = this.l0;
        if (str == null) {
            str = this.n.trim();
            this.l0 = str;
            this.m0 = this.j0 != null;
        }
        if (str.isEmpty()) {
            return;
        }
        this.n0 = true;
        this.O.setBusy(true);
        StringBuilder sb = new StringBuilder("VoiceLive: field: style ");
        c cVar = this.b;
        cVar.getClass();
        sb.append(obj instanceof uo3 ? ((uo3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        bg4.b(sb.toString());
        cVar.f(obj, str, new c24(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    public final dyc o(long j, long j2, String str) {
        String trim = str == null ? "" : str.trim();
        int[] iArr = null;
        if (trim.isEmpty() || trim.length() > 8192) {
            return null;
        }
        try {
            iArr = w(Math.max(0L, j), j2, trim);
        } catch (Exception e) {
            bg4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("VoiceLive: field: the voice goes with its text (");
        sb.append(trim.length());
        sb.append(" chars, ");
        sb.append(iArr == null ? 0 : iArr.length / 2);
        sb.append(" timestamps)");
        bg4.b(sb.toString());
        return new dyc(trim, iArr);
    }

    public final void p(int i, ByteBuffer byteBuffer) {
        qp3 qp3Var = this.d;
        iub iubVar = this.e;
        if (qp3Var == null || iubVar == null) {
            return;
        }
        this.E = (char) 48000;
        this.F = (byte) 2;
        this.y++;
        this.w += i;
        int c = iubVar.c(i, byteBuffer);
        if (iubVar.b <= 0) {
            if (this.G) {
                return;
            }
            this.G = true;
            bg4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) iubVar.g;
            if (c > 0) {
                synchronized (qp3Var.a) {
                    if (qp3Var.d) {
                        return;
                    }
                    qp3Var.a(c, bArr);
                    int i2 = c / 2;
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = i3 << 1;
                        double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                        qp3Var.h = (d * d) + qp3Var.h;
                    }
                    int i5 = qp3Var.i + i2;
                    qp3Var.i = i5;
                    if (i5 >= 1600) {
                        double sqrt = Math.sqrt(qp3Var.h / Math.max(1, i5));
                        qp3Var.h = 0.0d;
                        qp3Var.i = 0;
                        wq3 wq3Var = qp3Var.g;
                        if (wq3Var != null) {
                            wq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    public final void q(br3 br3Var, String str, int i) {
        if (br3Var != null && br3Var == this.H) {
            y(br3Var, str);
            return;
        }
        if (br3Var == this.f || br3Var == this.Y) {
            if (!this.N) {
                k(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                y(br3Var, str);
                r();
            }
        }
    }

    public final void r() {
        String str;
        int i;
        ArrayList b = b();
        n7 n7Var = this.b0;
        int i2 = 0;
        if (n7Var != null) {
            Editable text = n7Var.getText();
            if (text != null) {
                int i3 = this.d0;
                if (i3 < 0 || this.f0.length() + i3 != text.length() || !text.toString().substring(this.d0).equals(this.f0)) {
                    this.c0 = Math.min(this.g0, b.size());
                    this.d0 = text.length();
                    this.f0 = "";
                }
                if (this.c0 > b.size()) {
                    this.c0 = b.size();
                }
                this.g0 = b.size();
                StringBuilder sb = new StringBuilder();
                for (int i4 = this.c0; i4 < b.size(); i4++) {
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(((eyc) b.get(i4)).a);
                }
                if (sb.length() == 0 && this.f0.isEmpty()) {
                    return;
                }
                if (sb.length() > 0 && (i = this.d0) > 0 && !Character.isWhitespace(text.charAt(i - 1))) {
                    i2 = 1;
                }
                if (sb.length() != 0) {
                    str = (i2 != 0 ? " " : "") + ((Object) sb);
                }
                if (str.equals(this.f0)) {
                    return;
                }
                text.replace(this.d0, text.length(), str);
                this.f0 = str;
                return;
            }
            return;
        }
        if (this.j0 != null) {
            if (this.k0 > b.size()) {
                this.k0 = b.size();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.j0);
            StringBuilder sb2 = new StringBuilder(this.j0);
            for (int i5 = this.k0; i5 < b.size(); i5++) {
                arrayList.add(((eyc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((eyc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            vxc vxcVar = this.O;
            if (vxcVar != null) {
                vxcVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] g = g(b, this.T, this.U);
        boolean[] g2 = this.X ? g(b, this.V, this.W) : null;
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (g2 == null || !g2[i2] || !g[i2]) {
                arrayList2.add(((eyc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = g[i2];
                if (!g[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((eyc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        vxc vxcVar2 = this.O;
        if (vxcVar2 != null) {
            vxcVar2.E(arrayList2, Arrays.copyOf(zArr, i6), this.X);
        }
    }

    public final void s() {
        c cVar = this.b;
        mwa mwaVar = cVar.a.b2;
        if (mwaVar == null) {
            return;
        }
        if (this.O == null) {
            this.O = new vxc(this.a, cVar.a.K4, new zha(this, mwaVar));
        }
        View a = cVar.a();
        if (this.O.getParent() != mwaVar) {
            bm.E2(this.O);
            int indexOfChild = (a == null || a.getParent() != mwaVar) ? -1 : mwaVar.indexOfChild(a);
            vxc vxcVar = this.O;
            if (indexOfChild >= 0) {
                mwaVar.addView(vxcVar, indexOfChild, h3f.c(-1.0f, -1));
            } else {
                mwaVar.addView(vxcVar, h3f.c(-1.0f, -1));
            }
        }
        this.O.L();
        this.O.setPaused(false);
        this.O.setListening(true);
        r();
        this.O.G();
        bg4.b("VoiceLive: field shown");
    }

    public final String t() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.R);
        sb.append(":");
        sb.append(cVar.a.F3);
        return sb.toString();
    }

    public final void u() {
        String[] strArr = DictationAsr.N() ? zp3.L0 : null;
        this.M = strArr;
        iyc iycVar = this.h;
        if (iycVar != null) {
            iycVar.setDetected(strArr);
        }
        vxc vxcVar = this.O;
        if (vxcVar != null) {
            vxcVar.setDetected(this.M);
        }
        qgc qgcVar = new qgc(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        br3 br3Var = new br3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, qgcVar);
        qgcVar.b = br3Var;
        this.f = br3Var;
        br3Var.B = this.d;
        br3Var.o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v() {
        float f;
        byte b;
        String str;
        long j;
        long j2;
        byte b2 = this.c;
        if (b2 != 3) {
            boolean z = true;
            if (b2 == 0 && lj7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                cyc cycVar = (cyc) t0.get(t());
                if (cycVar != null) {
                    ayc aycVar = this.p0;
                    ayc aycVar2 = this.a0;
                    float[] fArr = this.Z;
                    this.N = true;
                    ArrayList arrayList = this.P;
                    arrayList.clear();
                    ArrayList arrayList2 = cycVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        eyc eycVar = (eyc) obj;
                        eyc eycVar2 = new eyc(eycVar.a, eycVar.b);
                        eycVar2.c = eycVar.c;
                        arrayList.add(eycVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.Q.clear();
                    this.S = cycVar.b;
                    this.j0 = cycVar.e;
                    this.k0 = Math.min(cycVar.g, arrayList.size());
                    this.l0 = cycVar.f;
                    this.m0 = cycVar.h;
                    this.q0 = cycVar.i;
                    this.c = (byte) 4;
                    this.T = 0.0f;
                    this.U = 1.0f;
                    this.X = false;
                    Object[] objArr = (cycVar.c > 0.001f || cycVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.S > 0) {
                        float f2 = cycVar.c;
                        this.T = f2;
                        float f3 = cycVar.d;
                        this.U = f3;
                        boolean[] g = g(arrayList, f2, f3);
                        float f4 = this.T;
                        float f5 = this.S;
                        long j4 = (long) (f4 * f5);
                        long j5 = (long) (this.U * f5);
                        ArrayList arrayList3 = new ArrayList();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (g[i2]) {
                                j2 = j5;
                            } else {
                                eyc eycVar3 = (eyc) arrayList.get(i2);
                                j2 = j5;
                                long j6 = j3;
                                eycVar3.b = Math.max(j6, eycVar3.b - j4);
                                long j7 = eycVar3.c;
                                if (j7 >= j6) {
                                    eycVar3.c = Math.max(j6, j7 - j4);
                                }
                                arrayList3.add(eycVar3);
                            }
                            i2++;
                            j5 = j2;
                            j3 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.S = Math.max(0L, j5 - j4);
                        this.T = 0.0f;
                        this.U = 1.0f;
                    } else if (objArr2 != false) {
                        this.T = fArr[0];
                        this.U = fArr[z3 ? 1 : 0];
                    }
                    bg4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.S + " ms)");
                    s();
                    vxc vxcVar = this.O;
                    if (vxcVar != null) {
                        vxcVar.setListening(false);
                        this.O.setPaused(z3);
                        this.O.setRevertShown(this.l0 != null);
                        vxc vxcVar2 = this.O;
                        zha zhaVar = vxcVar2.a;
                        vxcVar2.G();
                        vxcVar2.V = 1.0f;
                        boolean z4 = vxcVar2.S;
                        vxcVar2.W = z4 ? 1.0f : 0.0f;
                        vxcVar2.T0 = (z4 && zhaVar.i()) ? 1.0f : 0.0f;
                        zhaVar.getClass();
                        vxcVar2.U0 = lj7.e1().getBoolean("voice_field_save_text", true) ? 1.0f : 0.0f;
                        vxcVar2.a0 = 0.0f;
                        vxcVar2.E0 = -1.0f;
                        vxcVar2.invalidate();
                        this.O.setLanguage(this.q0);
                        c();
                    }
                    r();
                    bm.r(aycVar2);
                    bm.g3(aycVar2, 50L);
                    bm.r(aycVar);
                    bm.g3(aycVar, 250L);
                    return;
                }
            } else {
                f = 0.999f;
            }
            byte b3 = this.c;
            c cVar = this.b;
            byte b4 = 2;
            if (b3 == 4) {
                if (!cVar.d()) {
                    if (this.b.c()) {
                        return;
                    }
                    j("draft gone", true);
                    return;
                }
                bm.r(this.a0);
                br3 br3Var = this.Y;
                if (br3Var != null) {
                    this.Y = null;
                    br3Var.c();
                    f();
                }
                f();
                float f6 = this.T;
                long j8 = this.S;
                float f7 = j8;
                long j9 = (long) (f6 * f7);
                float f8 = this.U;
                long j10 = (long) (f7 * f8);
                if (j8 <= 0 || (f6 <= 0.001f && f8 >= f)) {
                    this.R = j8;
                    bg4.b("VoiceLive: field: resumed at " + this.R + " ms");
                } else {
                    boolean[] g2 = g(this.P, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.P.size()) {
                        if (g2[i3]) {
                            j = j10;
                        } else {
                            eyc eycVar4 = (eyc) this.P.get(i3);
                            j = j10;
                            eycVar4.b = Math.max(0L, eycVar4.b - j9);
                            long j11 = eycVar4.c;
                            if (j11 >= 0) {
                                eycVar4.c = Math.max(0L, j11 - j9);
                            }
                            arrayList4.add(eycVar4);
                        }
                        i3++;
                        j10 = j;
                    }
                    long j12 = j10;
                    this.P.clear();
                    this.P.addAll(arrayList4);
                    this.R = Math.max(0L, j12 - j9);
                    StringBuilder o = ct8.o(j9, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j12);
                    o.append(" ms, ");
                    o.append(this.P.size());
                    o.append(" words kept");
                    bg4.b(o.toString());
                }
                this.T = 0.0f;
                this.U = 1.0f;
                this.X = false;
                if (this.j0 != null) {
                    this.k0 = this.P.size();
                }
                if (this.b0 != null) {
                    int size2 = this.P.size();
                    this.g0 = size2;
                    this.c0 = size2;
                    this.d0 = this.b0.length();
                    this.f0 = "";
                }
                this.d = new qp3();
                this.e = new iub((byte) 1);
                bef.a = this;
                this.c = (byte) 2;
                u();
                vxc vxcVar3 = this.O;
                if (vxcVar3 != null) {
                    vxcVar3.setPaused(false);
                    this.O.setListening(true);
                }
                c();
                DictationAsr.h0(this.r0);
                DictationAsr.j(this.r0);
                x();
                r();
                bm.r(this.p0);
                bm.g3(this.p0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!aef.a()) {
                if (this.c != 0) {
                    j("unavailable", true);
                    return;
                }
                return;
            }
            if (!this.b.d()) {
                if (this.N && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.y().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        ayc aycVar3 = this.a0;
                        this.c = (byte) 4;
                        bm.r(this.o0);
                        this.S = this.R + (this.d != null ? r2.c() / 32 : 0L);
                        if (bef.a == this) {
                            bef.a = null;
                        }
                        br3 br3Var2 = this.f;
                        if (br3Var2 != null) {
                            this.Y = br3Var2;
                            this.f = null;
                            qp3 qp3Var = this.d;
                            if (qp3Var != null) {
                                qp3Var.d();
                            }
                            this.Y.p();
                        } else {
                            f();
                        }
                        this.d = null;
                        this.e = null;
                        this.T = 0.0f;
                        this.U = 1.0f;
                        this.X = false;
                        bg4.b("VoiceLive: field: paused at " + this.S + " ms, " + (this.Q.size() + this.P.size()) + " words");
                        vxc vxcVar4 = this.O;
                        if (vxcVar4 != null) {
                            vxcVar4.setListening(false);
                            this.O.setPaused(true);
                        }
                        r();
                        bm.r(aycVar3);
                        bm.g3(aycVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    j("not recording", true);
                    return;
                }
                return;
            }
            byte b5 = 1;
            if (this.c == 0) {
                if (s0) {
                    b = 2;
                } else {
                    s0 = true;
                    StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                    StringBuilder sb2 = new StringBuilder();
                    int[] iArr = {1000, 12000};
                    int i4 = 0;
                    while (i4 < b4) {
                        int i5 = iArr[i4];
                        iub iubVar = new iub((byte) 1);
                        ByteBuffer allocate = ByteBuffer.allocate(19200);
                        int i6 = 0;
                        while (i6 < 9600) {
                            byte b6 = b4;
                            short sin = (short) (Math.sin(((i5 * 6.283185307179586d) * i6) / 48000.0d) * 16000.0d);
                            int i7 = i6 << 1;
                            allocate.put(i7, (byte) sin);
                            allocate.put(i7 + 1, (byte) (sin >> 8));
                            i6++;
                            b4 = b6;
                        }
                        byte b7 = b4;
                        int c = iubVar.c(19200, allocate);
                        byte[] bArr = (byte[]) iubVar.g;
                        double d = 0.0d;
                        int i8 = 0;
                        for (int i9 = rv7.d3; i9 < c / 2; i9++) {
                            int i10 = i9 << 1;
                            double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                            d += d2 * d2;
                            i8++;
                        }
                        double log10 = Math.log10(Math.max(1.0E-9d, Math.sqrt(d / Math.max(1, i8)) / 11313.708498984759d)) * 20.0d;
                        sb2.append(i5);
                        sb2.append("Hz=");
                        sb2.append(String.format(Locale.US, "%.1f", Double.valueOf(log10)));
                        sb2.append("dB ");
                        i4++;
                        b4 = b7;
                    }
                    b = b4;
                    sb.append(sb2.toString().trim());
                    bg4.b(sb.toString());
                }
                this.d = new qp3();
                this.e = new iub((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.E = (char) 0;
                this.F = (byte) 0;
                this.G = false;
                this.n = "";
                if (this.I != null) {
                    i(true);
                }
                this.N = lj7.e1().getBoolean("design_voice_live_field", true);
                this.P.clear();
                this.Q.clear();
                this.R = 0L;
                this.T = 0.0f;
                this.U = 1.0f;
                this.X = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                bef.a = this;
                bm.r(this.p0);
                bm.g3(this.p0, 250L);
                bg4.b("VoiceLive: buffering: recorder tap on");
            } else {
                b = 2;
            }
            if (this.c == b5 && this.b.a.V0()) {
                this.c = b;
                this.q0 = null;
                this.s = SystemClock.elapsedRealtime();
                StringBuilder sb3 = new StringBuilder("VoiceLive: locked → live: buffered ");
                sb3.append((this.d.c() * 1000) / 32000);
                sb3.append(" ms, chunks=");
                sb3.append(this.y);
                sb3.append(" rate=");
                sb3.append((int) this.E);
                sb3.append(" source=");
                sb3.append(this.F == 2 ? "AudioRecorderV2" : "none");
                sb3.append(" (");
                sb3.append(this.s - this.r);
                sb3.append(" ms since start)");
                bg4.b(sb3.toString());
                u();
                if (this.N) {
                    s();
                } else {
                    c cVar3 = this.b;
                    mwa mwaVar = cVar3.a.b2;
                    if (mwaVar != null) {
                        if (this.h == null) {
                            this.h = new iyc(this.a, cVar3.a.K4, this);
                        }
                        View a = cVar3.a();
                        int indexOfChild = (a == null || a.getParent() != mwaVar) ? -1 : mwaVar.indexOfChild(a);
                        if (this.h.getParent() != mwaVar || (indexOfChild >= 0 && mwaVar.indexOfChild(this.h) != indexOfChild - 1)) {
                            bm.E2(this.h);
                            int indexOfChild2 = (a == null || a.getParent() != mwaVar) ? -1 : mwaVar.indexOfChild(a);
                            iyc iycVar = this.h;
                            if (indexOfChild2 >= 0) {
                                mwaVar.addView(iycVar, indexOfChild2, h3f.e(-1, -1, 80));
                            } else {
                                mwaVar.addView(iycVar, h3f.e(-1, -1, 80));
                                bg4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                            }
                        }
                        iyc iycVar2 = this.h;
                        ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                        int i11 = cyb.Je;
                        int i12 = ChatActivityEnterView.U7;
                        iycVar2.setAccent(chatActivityEnterView2.I0(i11) | (-16777216));
                        iyc iycVar3 = this.h;
                        TextPaint textPaint = iycVar3.d;
                        TextPaint textPaint2 = iycVar3.c;
                        int i13 = cyb.X5;
                        yxb yxbVar = iycVar3.b;
                        iycVar3.j0 = bm.B(cyb.u0(i13, yxbVar)) < 0.5f;
                        int u0 = cyb.u0(cyb.A6, yxbVar) | (-16777216);
                        iycVar3.k0 = u0;
                        textPaint2.setColor(u0);
                        int i14 = iycVar3.k0;
                        iyc.b2 = i14;
                        boolean z5 = iycVar3.j0;
                        int i15 = iycVar3.l0;
                        iyc.a2 = z5 ? hp2.f(0.12f, i15, -1) : hp2.f(0.32f, i15, i14);
                        iyc.c2 = bm.M(7.0f);
                        textPaint.setColor(cyb.p1(iycVar3.j0 ? 0.42f : 0.36f, iycVar3.k0));
                        iycVar3.m0 = Build.VERSION.SDK_INT >= 31 && goa.o() != 0;
                        iycVar3.r = 0;
                        iycVar3.s.setColor(iycVar3.j0 ? 0 : 335544320);
                        iycVar3.n0 = "";
                        iycVar3.B1 = -1;
                        iycVar3.o0 = null;
                        iycVar3.r0.clear();
                        iycVar3.X0 = true;
                        iycVar3.G0 = 0.0f;
                        iycVar3.F0 = 0.0f;
                        iycVar3.H0 = 0.0f;
                        iycVar3.I0 = 0.0f;
                        iycVar3.K0 = -1.0f;
                        iycVar3.J0 = -1.0f;
                        iycVar3.M0 = -1.0f;
                        iycVar3.O0 = false;
                        iycVar3.setStyleIcon(null);
                        iycVar3.P0 = false;
                        iycVar3.S0 = false;
                        iycVar3.A1 = null;
                        iycVar3.S1 = false;
                        iycVar3.C1 = false;
                        iycVar3.G1 = null;
                        iycVar3.H1.clear();
                        textPaint2.setShader(null);
                        iycVar3.V0 = 0L;
                        iycVar3.W0 = 0.0f;
                        iycVar3.D0 = true;
                        iycVar3.a1 = 0.0f;
                        iycVar3.b1 = 0.0f;
                        iycVar3.c1 = true;
                        iycVar3.d1 = 1.0f;
                        iycVar3.e1 = 0.0f;
                        iycVar3.o1 = -1;
                        Arrays.fill(iycVar3.p1, 0.0f);
                        iycVar3.Q = null;
                        iycVar3.R = 0.0f;
                        iycVar3.S = 0.0f;
                        iycVar3.b0 = false;
                        iycVar3.T.setEmpty();
                        iycVar3.N = null;
                        oy oyVar = iycVar3.O;
                        if (oyVar == null) {
                            oyVar = new oy(iycVar3, textPaint.getTextSize());
                            iycVar3.O = oyVar;
                        }
                        oyVar.i(iycVar3.L, false);
                        iycVar3.s0 = true;
                        iycVar3.u0 = SystemClock.uptimeMillis();
                        iycVar3.w0 = 0L;
                        iycVar3.i0 = 0L;
                        iycVar3.setVisibility(0);
                        iycVar3.invalidate();
                        bg4.b("VoiceLive: overlay shown at index " + mwaVar.indexOfChild(this.h) + "/" + mwaVar.getChildCount());
                    }
                }
                iyc iycVar4 = this.h;
                if (iycVar4 != null) {
                    iycVar4.setDetected(this.M);
                }
                vxc vxcVar5 = this.O;
                if (vxcVar5 != null) {
                    vxcVar5.setDetected(this.M);
                }
                vxc vxcVar6 = this.O;
                if (vxcVar6 != null && this.N && (str = this.q0) != null) {
                    vxcVar6.setLanguage(str);
                }
                c();
                DictationAsr.h0(this.r0);
                DictationAsr.j(this.r0);
                x();
                bm.g3(this.o0, 1500L);
            }
        }
    }

    public final int[] w(long j, long j2, String str) {
        ArrayList b = b();
        boolean[] g = g(b, this.T, this.U);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (int i = 0; i < b.size(); i++) {
            eyc eycVar = (eyc) b.get(i);
            long j4 = eycVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, eycVar.b - 900);
            }
            j3 = eycVar.b;
            if (!g[i]) {
                arrayList.add(A(eycVar.a));
                arrayList2.add(Long.valueOf(j4));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < str.length()) {
            while (i2 < str.length() && Character.isWhitespace(str.charAt(i2))) {
                i2++;
            }
            int i3 = i2;
            while (i3 < str.length() && !Character.isWhitespace(str.charAt(i3))) {
                i3++;
            }
            if (i3 > i2) {
                arrayList3.add(A(str.substring(i2, i3)));
                arrayList4.add(Integer.valueOf(i2));
            }
            i2 = i3;
        }
        int size = arrayList3.size();
        int size2 = arrayList.size();
        if (size == 0 || size2 == 0 || size * size2 > 4000000) {
            return null;
        }
        int[] iArr = new int[size];
        Arrays.fill(iArr, -1);
        char c = 2;
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) Short.TYPE, size + 1, size2 + 1);
        for (int i4 = size - 1; i4 >= 0; i4--) {
            int i5 = size2 - 1;
            while (i5 >= 0) {
                char c2 = c;
                sArr[i4][i5] = (short) (((String) arrayList3.get(i4)).equals(arrayList.get(i5)) ? sArr[i4 + 1][i5 + 1] + 1 : Math.max((int) sArr[i4 + 1][i5], (int) sArr[i4][i5 + 1]));
                i5--;
                c = c2;
            }
        }
        int i6 = 0;
        int i7 = 0;
        while (i6 < size && i7 < size2) {
            if (((String) arrayList3.get(i6)).equals(arrayList.get(i7))) {
                iArr[i6] = i7;
                i6++;
                i7++;
            } else {
                int i8 = i6 + 1;
                int i9 = i7 + 1;
                if (sArr[i8][i7] >= sArr[i6][i9]) {
                    i6 = i8;
                } else {
                    i7 = i9;
                }
            }
        }
        ArrayList arrayList5 = new ArrayList();
        long j5 = -1;
        for (int i10 = 0; i10 < size; i10++) {
            int i11 = iArr[i10];
            if (i11 >= 0) {
                long longValue = ((Long) arrayList2.get(i11)).longValue() - j;
                if (j2 > j) {
                    longValue = Math.min(longValue, j2 - j);
                }
                long max = Math.max(0L, longValue);
                if (max >= j5) {
                    arrayList5.add((Integer) arrayList4.get(i10));
                    arrayList5.add(Integer.valueOf((int) max));
                    j5 = max;
                }
            }
        }
        if (arrayList5.isEmpty()) {
            return null;
        }
        int size3 = arrayList5.size() / 2;
        int i12 = (size3 + 2047) / 2048;
        int[] iArr2 = new int[(((size3 + i12) - 1) / i12) << 1];
        int i13 = 0;
        for (int i14 = 0; i14 < size3; i14 += i12) {
            int i15 = i13 + 1;
            int i16 = i14 << 1;
            iArr2[i13] = ((Integer) arrayList5.get(i16)).intValue();
            i13 += 2;
            iArr2[i15] = ((Integer) arrayList5.get(i16 + 1)).intValue();
        }
        return iArr2;
    }

    public final void x() {
        String a0 = DictationAsr.W(new long[2]) ? hi6.a0(null, null, 2131744886, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        iyc iycVar = this.h;
        if (iycVar != null) {
            iycVar.setPlaceholder(a0);
        }
        vxc vxcVar = this.O;
        if (vxcVar == null || !this.N) {
            return;
        }
        vxcVar.setPlaceholder(a0);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e A[LOOP:1: B:23:0x0086->B:25:0x008e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(br3 br3Var, String str) {
        int i;
        int min;
        long j;
        long max;
        int length;
        int i2;
        int[] iArr;
        long j2;
        long j3;
        int i3;
        long j4;
        int i4;
        String[] split = str == null ? new String[0] : str.trim().split("\\s+");
        int i5 = 0;
        for (String str2 : split) {
            if (!str2.isEmpty()) {
                i5++;
            }
        }
        op3 op3Var = br3Var.o;
        int i6 = op3Var != null ? op3Var.q : -1;
        if (i6 < 0) {
            qp3 qp3Var = this.d;
            if (qp3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.R;
                min = Math.min(this.Q.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((eyc) this.Q.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.P.isEmpty();
                    long j5 = this.R;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((eyc) o40.h(1, this.P)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.Q.size() > i5) {
                    io4.v(1, this.Q);
                }
                length = split.length;
                i2 = 0;
                int i9 = 0;
                int i10 = 0;
                while (i2 < length) {
                    String str3 = split[i2];
                    if (str3.isEmpty()) {
                        j4 = max2;
                        j3 = j;
                        i3 = i10;
                        i4 = length;
                    } else {
                        j3 = j;
                        if (i9 < min) {
                            ((eyc) this.Q.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.Q.add(new eyc(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
                        }
                        i9++;
                    }
                    i2++;
                    length = i4;
                    max2 = j4;
                    i7 = 1;
                    i10 = i3;
                    j = j3;
                }
                long j6 = j;
                op3 op3Var2 = br3Var.o;
                iArr = op3Var2 == null ? op3Var2.g : null;
                if (iArr != null || iArr.length < 4 || str == null) {
                    return;
                }
                int length2 = split.length;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (i11 < length2) {
                    String str4 = split[i11];
                    if (str4.isEmpty()) {
                        j2 = j6;
                    } else {
                        int indexOf = str.indexOf(str4, i12);
                        if (indexOf < 0) {
                            return;
                        }
                        int length3 = str4.length() + indexOf;
                        long j7 = -1;
                        long j8 = -1;
                        while (true) {
                            int i15 = i14 + 3;
                            if (i15 >= iArr.length || iArr[i14 + 1] > length3) {
                                break;
                            }
                            if (iArr[i14] >= indexOf) {
                                if (j8 < j6) {
                                    j8 = iArr[i14 + 2];
                                }
                                j7 = iArr[i15];
                            }
                            i14 += 4;
                        }
                        if (j7 < j6 || i13 >= this.Q.size()) {
                            j2 = j6;
                        } else {
                            eyc eycVar = (eyc) this.Q.get(i13);
                            long j9 = this.R;
                            eycVar.b = j7 + j9;
                            j2 = j6;
                            eycVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = qp3Var.c();
        }
        i = i6 / 32;
        long max22 = Math.max(0L, i - 350) + this.R;
        min = Math.min(this.Q.size(), i5);
        int i72 = 1;
        if (min <= 0) {
        }
        int i82 = i5 - min;
        while (this.Q.size() > i5) {
        }
        length = split.length;
        i2 = 0;
        int i92 = 0;
        int i102 = 0;
        while (i2 < length) {
        }
        long j62 = j;
        op3 op3Var22 = br3Var.o;
        if (op3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // ar3
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
