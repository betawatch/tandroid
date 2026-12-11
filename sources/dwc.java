// default package

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class dwc implements kq3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public final zvc I;
    public String[] J;
    public boolean K;
    public uvc L;
    public long O;
    public long P;
    public boolean U;
    public lq3 V;
    public final zvc X;
    public n7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public bp3 d;
    public int d0;
    public nsb e;
    public lq3 f;
    public String g0;
    public gwc h;
    public int h0;
    public String i0;
    public boolean j0;
    public boolean k0;
    public final vvc l0;
    public String n0;
    public final vvc o0;
    public long r;
    public long s;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public byte c = 0;
    public String n = "";
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public float Q = 0.0f;
    public float R = 1.0f;
    public float S = 0.0f;
    public float T = 1.0f;
    public final float[] W = new float[3];
    public String c0 = "";
    public final int[] e0 = new int[2];
    public final int[] f0 = new int[2];
    public final zvc m0 = new zvc(this, 2);

    public dwc(Context context, c cVar) {
        byte b = 0;
        this.I = new zvc(this, b);
        byte b2 = 1;
        this.X = new zvc(this, b2);
        this.l0 = new vvc(this, b);
        this.o0 = new vvc(this, b2);
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList w(String[] strArr, boolean z, xkc xkcVar) {
        xkc xkcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            uo3 V = DictationAsr.V(str);
            String[] d = V != null ? V.d(str) : new String[0];
            if (d.length < 2) {
                arrayList.add(null);
                xkcVar2 = xkcVar;
            } else {
                String v0 = DictationAsr.v0(V, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < d.length; i4++) {
                    arrayList2.add(kp3.R(d[i4]));
                    if (!z && DictationAsr.E(str) && d[i4].equals(v0)) {
                        i3 = i4;
                    }
                }
                xkcVar2 = xkcVar;
                arrayList.add(new awc(kp3.S(v0), arrayList2, i3, new yq2((Object) str, (Object) d, (Object) xkcVar2, i2, (byte) 8)));
            }
            xkcVar = xkcVar2;
            i = i2;
        }
        return arrayList;
    }

    @Override // kq3
    public final void a(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = zr8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            lf4.b(p.toString());
            this.f = null;
            if (ybf.a == this) {
                ybf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            gwc gwcVar = this.h;
            if (isEmpty) {
                if (gwcVar != null) {
                    gwcVar.m();
                }
            } else if (gwcVar != null) {
                gwcVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        ArrayList arrayList2 = this.N;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    public final void c() {
        String q02 = DictationAsr.q0();
        if (q02 != null) {
            String L = kp3.L(q02);
            gwc gwcVar = this.h;
            if (gwcVar != null) {
                gwcVar.setLanguage(L);
            }
            uvc uvcVar = this.L;
            if (uvcVar == null || !this.K) {
                return;
            }
            this.n0 = L;
            uvcVar.setLanguage(L);
        }
    }

    @Override // kq3
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                uvc uvcVar = this.L;
                if (uvcVar != null) {
                    uvcVar.setLevel(f);
                    return;
                }
                return;
            }
            gwc gwcVar = this.h;
            if (gwcVar != null) {
                gwcVar.setLevel(f);
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    @Override // kq3
    public final void g(String str) {
        j(-1, str);
    }

    public final boolean[] h(ArrayList arrayList, float f, float f2) {
        boolean[] zArr = new boolean[arrayList.size()];
        if (this.c == 4) {
            long j = this.P;
            if (j > 0 && (f > 0.001f || f2 < 0.999f)) {
                float f3 = j;
                long j2 = (long) (f * f3);
                long j3 = (long) (f2 * f3);
                int i = 0;
                long j4 = 0;
                while (i < arrayList.size()) {
                    long j5 = ((cwc) arrayList.get(i)).b;
                    long max = ((((cwc) arrayList.get(i)).c >= 0 ? ((cwc) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    public final void i(String str, boolean z) {
        gwc gwcVar;
        uvc uvcVar;
        uvc uvcVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.L == null) {
            return;
        }
        boolean z2 = this.K && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.K && this.c != 0 && !z2) {
            q0.remove(r());
        }
        if (this.c != 0) {
            StringBuilder p = zr8.p("VoiceLive: dispose (", str, ") state=");
            byte b2 = this.c;
            p.append(b2 == 2 ? "live" : b2 == 3 ? "review" : b2 == 4 ? "paused" : "buffering");
            p.append(" chars=");
            p.append(this.n.length());
            p.append(" chunks=");
            j10.q(this.y, p);
        }
        this.c = (byte) 0;
        this.H = null;
        am.r(this.X);
        lq3 lq3Var = this.V;
        if (lq3Var != null) {
            lq3Var.c();
            this.V = null;
        }
        l(true);
        if (z2) {
            if (this.V == null) {
                f();
            }
            bwc bwcVar = new bwc();
            ArrayList arrayList = bwcVar.a;
            ArrayList arrayList2 = this.M;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                cwc cwcVar = (cwc) obj;
                cwc cwcVar2 = new cwc(cwcVar.a, cwcVar.b);
                cwcVar2.c = cwcVar.c;
                arrayList.add(cwcVar2);
            }
            ArrayList arrayList3 = this.N;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                cwc cwcVar3 = (cwc) obj2;
                cwc cwcVar4 = new cwc(cwcVar3.a, cwcVar3.b);
                cwcVar4.c = cwcVar3.c;
                arrayList.add(cwcVar4);
            }
            bwcVar.b = this.P;
            bwcVar.c = this.Q;
            bwcVar.d = this.R;
            bwcVar.e = this.g0;
            bwcVar.g = this.h0;
            bwcVar.f = this.i0;
            bwcVar.h = this.j0;
            bwcVar.i = this.n0;
            q0.put(r(), bwcVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.g0 != null ? ", styled / edited" : "");
            sb.append(")");
            lf4.b(sb.toString());
        }
        this.g0 = null;
        this.i0 = null;
        this.k0 = false;
        if (!z || (uvcVar2 = this.L) == null || !uvcVar2.R) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (uvcVar = this.L) != null && uvcVar.R) {
            uvcVar.R = false;
            uvcVar.f0 = -1;
            uvcVar.invalidate();
        }
        am.r(this.I);
        DictationAsr.e0(this.o0);
        am.r(this.m0);
        am.r(this.l0);
        if (ybf.a == this) {
            ybf.a = null;
        }
        lq3 lq3Var2 = this.f;
        if (lq3Var2 != null) {
            lq3Var2.c();
            this.f = null;
        }
        bp3 bp3Var = this.d;
        if (bp3Var != null) {
            bp3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (gwcVar = this.h) == null) {
            return;
        }
        gwcVar.m();
    }

    @Override // kq3
    public final void j(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            gwc gwcVar = this.h;
            if (gwcVar != null) {
                gwcVar.t(i, str);
            }
        }
    }

    @Override // kq3
    public final void k(String str) {
        String L = str == null ? null : kp3.L(str);
        gwc gwcVar = this.h;
        if (gwcVar != null && this.c == 2) {
            gwcVar.setLanguage(L);
        }
        uvc uvcVar = this.L;
        if (uvcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            uvcVar.setLanguage(L);
        }
    }

    public final void l(boolean z) {
        n7 n7Var = this.Y;
        if (n7Var == null) {
            return;
        }
        this.Y = null;
        String obj = n7Var.getText() == null ? this.n : n7Var.getText().toString();
        this.n = obj;
        this.g0 = obj.trim();
        this.h0 = b().size();
        if (z && this.L != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.L.D(arrayList, null, false);
        }
        if (n7Var.hasFocus()) {
            am.w1(n7Var);
        }
        am.E2(n7Var);
    }

    public final void m(Object obj) {
        if (obj == null || this.k0 || this.L == null) {
            return;
        }
        if (this.Y != null) {
            l(false);
        }
        String str = this.i0;
        if (str == null) {
            str = this.n.trim();
            this.i0 = str;
            this.j0 = this.g0 != null;
        }
        if (str.isEmpty()) {
            return;
        }
        this.k0 = true;
        this.L.setBusy(true);
        StringBuilder sb = new StringBuilder("VoiceLive: field: style ");
        c cVar = this.b;
        cVar.getClass();
        sb.append(obj instanceof ho3 ? ((ho3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        lf4.b(sb.toString());
        cVar.f(obj, str, new n14(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    public final void n(int i, ByteBuffer byteBuffer) {
        bp3 bp3Var = this.d;
        nsb nsbVar = this.e;
        if (bp3Var == null || nsbVar == null) {
            return;
        }
        this.E = (char) 48000;
        this.F = (byte) 2;
        this.y++;
        this.w += i;
        int c = nsbVar.c(i, byteBuffer);
        if (nsbVar.b <= 0) {
            if (this.G) {
                return;
            }
            this.G = true;
            lf4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) nsbVar.g;
            if (c > 0) {
                synchronized (bp3Var.a) {
                    if (bp3Var.d) {
                        return;
                    }
                    bp3Var.a(c, bArr);
                    int i2 = c / 2;
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = i3 << 1;
                        double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                        bp3Var.h = (d * d) + bp3Var.h;
                    }
                    int i5 = bp3Var.i + i2;
                    bp3Var.i = i5;
                    if (i5 >= 1600) {
                        double sqrt = Math.sqrt(bp3Var.h / Math.max(1, i5));
                        bp3Var.h = 0.0d;
                        bp3Var.i = 0;
                        gq3 gq3Var = bp3Var.g;
                        if (gq3Var != null) {
                            gq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    public final void o(lq3 lq3Var, String str, int i) {
        if (lq3Var == this.f || lq3Var == this.V) {
            if (!this.K) {
                j(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                v(lq3Var, str);
                p();
            }
        }
    }

    public final void p() {
        String str;
        int i;
        ArrayList b = b();
        n7 n7Var = this.Y;
        int i2 = 0;
        if (n7Var != null) {
            Editable text = n7Var.getText();
            if (text != null) {
                int i3 = this.a0;
                if (i3 < 0 || this.c0.length() + i3 != text.length() || !text.toString().substring(this.a0).equals(this.c0)) {
                    this.Z = Math.min(this.d0, b.size());
                    this.a0 = text.length();
                    this.c0 = "";
                }
                if (this.Z > b.size()) {
                    this.Z = b.size();
                }
                this.d0 = b.size();
                StringBuilder sb = new StringBuilder();
                for (int i4 = this.Z; i4 < b.size(); i4++) {
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(((cwc) b.get(i4)).a);
                }
                if (sb.length() == 0 && this.c0.isEmpty()) {
                    return;
                }
                if (sb.length() > 0 && (i = this.a0) > 0 && !Character.isWhitespace(text.charAt(i - 1))) {
                    i2 = 1;
                }
                if (sb.length() != 0) {
                    str = (i2 != 0 ? " " : "") + ((Object) sb);
                }
                if (str.equals(this.c0)) {
                    return;
                }
                text.replace(this.a0, text.length(), str);
                this.c0 = str;
                return;
            }
            return;
        }
        if (this.g0 != null) {
            if (this.h0 > b.size()) {
                this.h0 = b.size();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.g0);
            StringBuilder sb2 = new StringBuilder(this.g0);
            for (int i5 = this.h0; i5 < b.size(); i5++) {
                arrayList.add(((cwc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((cwc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            uvc uvcVar = this.L;
            if (uvcVar != null) {
                uvcVar.D(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] h = h(b, this.Q, this.R);
        boolean[] h2 = this.U ? h(b, this.S, this.T) : null;
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (h2 == null || !h2[i2] || !h[i2]) {
                arrayList2.add(((cwc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = h[i2];
                if (!h[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((cwc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        uvc uvcVar2 = this.L;
        if (uvcVar2 != null) {
            uvcVar2.D(arrayList2, Arrays.copyOf(zArr, i6), this.U);
        }
    }

    public final void q() {
        c cVar = this.b;
        bva bvaVar = cVar.a.b2;
        if (bvaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new uvc(this.a, cVar.a.K4, new mga(this, bvaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != bvaVar) {
            am.E2(this.L);
            int indexOfChild = (a == null || a.getParent() != bvaVar) ? -1 : bvaVar.indexOfChild(a);
            uvc uvcVar = this.L;
            if (indexOfChild >= 0) {
                bvaVar.addView(uvcVar, indexOfChild, b1f.c(-1.0f, -1));
            } else {
                bvaVar.addView(uvcVar, b1f.c(-1.0f, -1));
            }
        }
        this.L.K();
        this.L.setPaused(false);
        this.L.setListening(true);
        p();
        this.L.F();
        lf4.b("VoiceLive: field shown");
    }

    public final String r() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.R);
        sb.append(":");
        sb.append(cVar.a.F3);
        return sb.toString();
    }

    public final void s() {
        String[] strArr = DictationAsr.L() ? kp3.K0 : null;
        this.J = strArr;
        gwc gwcVar = this.h;
        if (gwcVar != null) {
            gwcVar.setDetected(strArr);
        }
        uvc uvcVar = this.L;
        if (uvcVar != null) {
            uvcVar.setDetected(this.J);
        }
        qec qecVar = new qec(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        lq3 lq3Var = new lq3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, qecVar);
        qecVar.b = lq3Var;
        this.f = lq3Var;
        lq3Var.B = this.d;
        lq3Var.n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        float f;
        byte b;
        String str;
        long j;
        long j2;
        byte b2 = this.c;
        if (b2 != 3) {
            boolean z = true;
            if (b2 == 0 && li7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                bwc bwcVar = (bwc) q0.get(r());
                if (bwcVar != null) {
                    zvc zvcVar = this.m0;
                    zvc zvcVar2 = this.X;
                    float[] fArr = this.W;
                    this.K = true;
                    ArrayList arrayList = this.M;
                    arrayList.clear();
                    ArrayList arrayList2 = bwcVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        cwc cwcVar = (cwc) obj;
                        cwc cwcVar2 = new cwc(cwcVar.a, cwcVar.b);
                        cwcVar2.c = cwcVar.c;
                        arrayList.add(cwcVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.N.clear();
                    this.P = bwcVar.b;
                    this.g0 = bwcVar.e;
                    this.h0 = Math.min(bwcVar.g, arrayList.size());
                    this.i0 = bwcVar.f;
                    this.j0 = bwcVar.h;
                    this.n0 = bwcVar.i;
                    this.c = (byte) 4;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    Object[] objArr = (bwcVar.c > 0.001f || bwcVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.P > 0) {
                        float f2 = bwcVar.c;
                        this.Q = f2;
                        float f3 = bwcVar.d;
                        this.R = f3;
                        boolean[] h = h(arrayList, f2, f3);
                        float f4 = this.Q;
                        float f5 = this.P;
                        long j4 = (long) (f4 * f5);
                        long j5 = (long) (this.R * f5);
                        ArrayList arrayList3 = new ArrayList();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (h[i2]) {
                                j2 = j5;
                            } else {
                                cwc cwcVar3 = (cwc) arrayList.get(i2);
                                j2 = j5;
                                long j6 = j3;
                                cwcVar3.b = Math.max(j6, cwcVar3.b - j4);
                                long j7 = cwcVar3.c;
                                if (j7 >= j6) {
                                    cwcVar3.c = Math.max(j6, j7 - j4);
                                }
                                arrayList3.add(cwcVar3);
                            }
                            i2++;
                            j5 = j2;
                            j3 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.P = Math.max(0L, j5 - j4);
                        this.Q = 0.0f;
                        this.R = 1.0f;
                    } else if (objArr2 != false) {
                        this.Q = fArr[0];
                        this.R = fArr[z3 ? 1 : 0];
                    }
                    lf4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                    q();
                    uvc uvcVar = this.L;
                    if (uvcVar != null) {
                        uvcVar.setListening(false);
                        this.L.setPaused(z3);
                        this.L.setRevertShown(this.i0 != null);
                        uvc uvcVar2 = this.L;
                        uvcVar2.F();
                        uvcVar2.W = 1.0f;
                        boolean z4 = uvcVar2.T;
                        uvcVar2.a0 = z4 ? 1.0f : 0.0f;
                        uvcVar2.U0 = z4 ? 1.0f : 0.0f;
                        uvcVar2.b0 = 0.0f;
                        uvcVar2.F0 = -1.0f;
                        uvcVar2.invalidate();
                        this.L.setLanguage(this.n0);
                        c();
                    }
                    p();
                    am.r(zvcVar2);
                    am.g3(zvcVar2, 50L);
                    am.r(zvcVar);
                    am.g3(zvcVar, 250L);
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
                    i("draft gone", true);
                    return;
                }
                am.r(this.X);
                lq3 lq3Var = this.V;
                if (lq3Var != null) {
                    this.V = null;
                    lq3Var.c();
                    f();
                }
                f();
                float f6 = this.Q;
                long j8 = this.P;
                float f7 = j8;
                long j9 = (long) (f6 * f7);
                float f8 = this.R;
                long j10 = (long) (f7 * f8);
                if (j8 <= 0 || (f6 <= 0.001f && f8 >= f)) {
                    this.O = j8;
                    lf4.b("VoiceLive: field: resumed at " + this.O + " ms");
                } else {
                    boolean[] h2 = h(this.M, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.M.size()) {
                        if (h2[i3]) {
                            j = j10;
                        } else {
                            cwc cwcVar4 = (cwc) this.M.get(i3);
                            j = j10;
                            cwcVar4.b = Math.max(0L, cwcVar4.b - j9);
                            long j11 = cwcVar4.c;
                            if (j11 >= 0) {
                                cwcVar4.c = Math.max(0L, j11 - j9);
                            }
                            arrayList4.add(cwcVar4);
                        }
                        i3++;
                        j10 = j;
                    }
                    long j12 = j10;
                    this.M.clear();
                    this.M.addAll(arrayList4);
                    this.O = Math.max(0L, j12 - j9);
                    StringBuilder o = zr8.o(j9, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j12);
                    o.append(" ms, ");
                    o.append(this.M.size());
                    o.append(" words kept");
                    lf4.b(o.toString());
                }
                this.Q = 0.0f;
                this.R = 1.0f;
                this.U = false;
                if (this.g0 != null) {
                    this.h0 = this.M.size();
                }
                if (this.Y != null) {
                    int size2 = this.M.size();
                    this.d0 = size2;
                    this.Z = size2;
                    this.a0 = this.Y.length();
                    this.c0 = "";
                }
                this.d = new bp3();
                this.e = new nsb((byte) 1);
                ybf.a = this;
                this.c = (byte) 2;
                s();
                uvc uvcVar3 = this.L;
                if (uvcVar3 != null) {
                    uvcVar3.setPaused(false);
                    this.L.setListening(true);
                }
                c();
                DictationAsr.e0(this.o0);
                DictationAsr.j(this.o0);
                u();
                p();
                am.r(this.m0);
                am.g3(this.m0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!vbf.a()) {
                if (this.c != 0) {
                    i("unavailable", true);
                    return;
                }
                return;
            }
            if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.y().K() || cVar2.a.Q3 != null) && this.b.c()) {
                        zvc zvcVar3 = this.X;
                        this.c = (byte) 4;
                        am.r(this.l0);
                        this.P = this.O + (this.d != null ? r2.c() / 32 : 0L);
                        if (ybf.a == this) {
                            ybf.a = null;
                        }
                        lq3 lq3Var2 = this.f;
                        if (lq3Var2 != null) {
                            this.V = lq3Var2;
                            this.f = null;
                            bp3 bp3Var = this.d;
                            if (bp3Var != null) {
                                bp3Var.d();
                            }
                            this.V.o();
                        } else {
                            f();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        lf4.b("VoiceLive: field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        uvc uvcVar4 = this.L;
                        if (uvcVar4 != null) {
                            uvcVar4.setListening(false);
                            this.L.setPaused(true);
                        }
                        p();
                        am.r(zvcVar3);
                        am.g3(zvcVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    i("not recording", true);
                    return;
                }
                return;
            }
            byte b5 = 1;
            if (this.c == 0) {
                if (p0) {
                    b = 2;
                } else {
                    p0 = true;
                    StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                    StringBuilder sb2 = new StringBuilder();
                    int[] iArr = {1000, 12000};
                    int i4 = 0;
                    while (i4 < b4) {
                        int i5 = iArr[i4];
                        nsb nsbVar = new nsb((byte) 1);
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
                        int c = nsbVar.c(19200, allocate);
                        byte[] bArr = (byte[]) nsbVar.g;
                        double d = 0.0d;
                        int i8 = 0;
                        for (int i9 = ru7.d3; i9 < c / 2; i9++) {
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
                    lf4.b(sb.toString());
                }
                this.d = new bp3();
                this.e = new nsb((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.E = (char) 0;
                this.F = (byte) 0;
                this.G = false;
                this.n = "";
                this.K = li7.e1().getBoolean("design_voice_live_field", true);
                this.M.clear();
                this.N.clear();
                this.O = 0L;
                this.Q = 0.0f;
                this.R = 1.0f;
                this.U = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                ybf.a = this;
                am.r(this.m0);
                am.g3(this.m0, 250L);
                lf4.b("VoiceLive: buffering: recorder tap on");
            } else {
                b = 2;
            }
            if (this.c == b5 && this.b.a.V0()) {
                this.c = b;
                this.n0 = null;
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
                lf4.b(sb3.toString());
                s();
                if (this.K) {
                    q();
                } else {
                    c cVar3 = this.b;
                    bva bvaVar = cVar3.a.b2;
                    if (bvaVar != null) {
                        if (this.h == null) {
                            this.h = new gwc(this.a, cVar3.a.K4, this);
                        }
                        View a = cVar3.a();
                        int indexOfChild = (a == null || a.getParent() != bvaVar) ? -1 : bvaVar.indexOfChild(a);
                        if (this.h.getParent() != bvaVar || (indexOfChild >= 0 && bvaVar.indexOfChild(this.h) != indexOfChild - 1)) {
                            am.E2(this.h);
                            int indexOfChild2 = (a == null || a.getParent() != bvaVar) ? -1 : bvaVar.indexOfChild(a);
                            gwc gwcVar = this.h;
                            if (indexOfChild2 >= 0) {
                                bvaVar.addView(gwcVar, indexOfChild2, b1f.e(-1, -1, 80));
                            } else {
                                bvaVar.addView(gwcVar, b1f.e(-1, -1, 80));
                                lf4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                            }
                        }
                        gwc gwcVar2 = this.h;
                        ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                        int i11 = jwb.Pe;
                        int i12 = ChatActivityEnterView.W7;
                        gwcVar2.setAccent(chatActivityEnterView2.I0(i11) | (-16777216));
                        gwc gwcVar3 = this.h;
                        TextPaint textPaint = gwcVar3.d;
                        TextPaint textPaint2 = gwcVar3.c;
                        int i13 = jwb.d6;
                        ewb ewbVar = gwcVar3.b;
                        gwcVar3.j0 = am.B(jwb.w0(i13, ewbVar)) < 0.5f;
                        int w0 = jwb.w0(jwb.G6, ewbVar) | (-16777216);
                        gwcVar3.k0 = w0;
                        textPaint2.setColor(w0);
                        int i14 = gwcVar3.k0;
                        gwc.b2 = i14;
                        boolean z5 = gwcVar3.j0;
                        int i15 = gwcVar3.l0;
                        gwc.a2 = z5 ? vo2.f(0.12f, i15, -1) : vo2.f(0.32f, i15, i14);
                        gwc.c2 = am.M(7.0f);
                        textPaint.setColor(jwb.r1(gwcVar3.j0 ? 0.42f : 0.36f, gwcVar3.k0));
                        gwcVar3.m0 = Build.VERSION.SDK_INT >= 31 && uma.o() != 0;
                        gwcVar3.r = 0;
                        gwcVar3.s.setColor(gwcVar3.j0 ? 0 : 335544320);
                        gwcVar3.n0 = "";
                        gwcVar3.B1 = -1;
                        gwcVar3.o0 = null;
                        gwcVar3.r0.clear();
                        gwcVar3.X0 = true;
                        gwcVar3.G0 = 0.0f;
                        gwcVar3.F0 = 0.0f;
                        gwcVar3.H0 = 0.0f;
                        gwcVar3.I0 = 0.0f;
                        gwcVar3.K0 = -1.0f;
                        gwcVar3.J0 = -1.0f;
                        gwcVar3.M0 = -1.0f;
                        gwcVar3.O0 = false;
                        gwcVar3.setStyleIcon(null);
                        gwcVar3.P0 = false;
                        gwcVar3.S0 = false;
                        gwcVar3.A1 = null;
                        gwcVar3.S1 = false;
                        gwcVar3.C1 = false;
                        gwcVar3.G1 = null;
                        gwcVar3.H1.clear();
                        textPaint2.setShader(null);
                        gwcVar3.V0 = 0L;
                        gwcVar3.W0 = 0.0f;
                        gwcVar3.D0 = true;
                        gwcVar3.a1 = 0.0f;
                        gwcVar3.b1 = 0.0f;
                        gwcVar3.c1 = true;
                        gwcVar3.d1 = 1.0f;
                        gwcVar3.e1 = 0.0f;
                        gwcVar3.o1 = -1;
                        Arrays.fill(gwcVar3.p1, 0.0f);
                        gwcVar3.Q = null;
                        gwcVar3.R = 0.0f;
                        gwcVar3.S = 0.0f;
                        gwcVar3.b0 = false;
                        gwcVar3.T.setEmpty();
                        gwcVar3.N = null;
                        ny nyVar = gwcVar3.O;
                        if (nyVar == null) {
                            nyVar = new ny(gwcVar3, textPaint.getTextSize());
                            gwcVar3.O = nyVar;
                        }
                        nyVar.i(gwcVar3.L, false);
                        gwcVar3.s0 = true;
                        gwcVar3.u0 = SystemClock.uptimeMillis();
                        gwcVar3.w0 = 0L;
                        gwcVar3.i0 = 0L;
                        gwcVar3.setVisibility(0);
                        gwcVar3.invalidate();
                        lf4.b("VoiceLive: overlay shown at index " + bvaVar.indexOfChild(this.h) + "/" + bvaVar.getChildCount());
                    }
                }
                gwc gwcVar4 = this.h;
                if (gwcVar4 != null) {
                    gwcVar4.setDetected(this.J);
                }
                uvc uvcVar5 = this.L;
                if (uvcVar5 != null) {
                    uvcVar5.setDetected(this.J);
                }
                uvc uvcVar6 = this.L;
                if (uvcVar6 != null && this.K && (str = this.n0) != null) {
                    uvcVar6.setLanguage(str);
                }
                c();
                DictationAsr.e0(this.o0);
                DictationAsr.j(this.o0);
                u();
                am.g3(this.l0, 1500L);
            }
        }
    }

    public final void u() {
        String a0 = DictationAsr.T(new long[2]) ? jh6.a0(null, null, 2131744902, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        gwc gwcVar = this.h;
        if (gwcVar != null) {
            gwcVar.setPlaceholder(a0);
        }
        uvc uvcVar = this.L;
        if (uvcVar == null || !this.K) {
            return;
        }
        uvcVar.setPlaceholder(a0);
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
    public final void v(lq3 lq3Var, String str) {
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
        zo3 zo3Var = lq3Var.o;
        int i6 = zo3Var != null ? zo3Var.q : -1;
        if (i6 < 0) {
            bp3 bp3Var = this.d;
            if (bp3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.O;
                min = Math.min(this.N.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((cwc) this.N.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.M.isEmpty();
                    long j5 = this.O;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((cwc) j10.g(1, this.M)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.N.size() > i5) {
                    ah4.v(1, this.N);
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
                            ((cwc) this.N.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.N.add(new cwc(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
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
                zo3 zo3Var2 = lq3Var.o;
                iArr = zo3Var2 == null ? zo3Var2.g : null;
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
                        if (j7 < j6 || i13 >= this.N.size()) {
                            j2 = j6;
                        } else {
                            cwc cwcVar = (cwc) this.N.get(i13);
                            long j9 = this.O;
                            cwcVar.b = j7 + j9;
                            j2 = j6;
                            cwcVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = bp3Var.c();
        }
        i = i6 / 32;
        long max22 = Math.max(0L, i - 350) + this.O;
        min = Math.min(this.N.size(), i5);
        int i72 = 1;
        if (min <= 0) {
        }
        int i82 = i5 - min;
        while (this.N.size() > i5) {
        }
        length = split.length;
        i2 = 0;
        int i92 = 0;
        int i102 = 0;
        while (i2 < length) {
        }
        long j62 = j;
        zo3 zo3Var22 = lq3Var.o;
        if (zo3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // kq3
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
