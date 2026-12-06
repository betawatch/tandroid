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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class svc implements iq3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public final ovc I;
    public String[] J;
    public boolean K;
    public kvc L;
    public long O;
    public long P;
    public boolean U;
    public jq3 V;
    public final ovc X;
    public n7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public zo3 d;
    public int d0;
    public wrb e;
    public jq3 f;
    public String g0;
    public vvc h;
    public int h0;
    public String i0;
    public boolean j0;
    public boolean k0;
    public final lvc l0;
    public String n0;
    public final lvc o0;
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
    public final ovc m0 = new ovc(this, 2);

    public svc(Context context, c cVar) {
        byte b = 0;
        this.I = new ovc(this, b);
        byte b2 = 1;
        this.X = new ovc(this, b2);
        this.l0 = new lvc(this, b);
        this.o0 = new lvc(this, b2);
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList w(String[] strArr, boolean z, mkc mkcVar) {
        mkc mkcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            so3 V = DictationAsr.V(str);
            String[] d = V != null ? V.d(str) : new String[0];
            if (d.length < 2) {
                arrayList.add(null);
                mkcVar2 = mkcVar;
            } else {
                String v0 = DictationAsr.v0(V, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < d.length; i4++) {
                    arrayList2.add(ip3.R(d[i4]));
                    if (!z && DictationAsr.E(str) && d[i4].equals(v0)) {
                        i3 = i4;
                    }
                }
                mkcVar2 = mkcVar;
                arrayList.add(new pvc(ip3.S(v0), arrayList2, i3, new uq2((Object) str, (Object) d, (Object) mkcVar2, i2, (byte) 8)));
            }
            mkcVar = mkcVar2;
            i = i2;
        }
        return arrayList;
    }

    @Override // iq3
    public final void a(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = er8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            if4.b(p.toString());
            this.f = null;
            if (kbf.a == this) {
                kbf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            vvc vvcVar = this.h;
            if (isEmpty) {
                if (vvcVar != null) {
                    vvcVar.m();
                }
            } else if (vvcVar != null) {
                vvcVar.setText(this.n);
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
            String L = ip3.L(q02);
            vvc vvcVar = this.h;
            if (vvcVar != null) {
                vvcVar.setLanguage(L);
            }
            kvc kvcVar = this.L;
            if (kvcVar == null || !this.K) {
                return;
            }
            this.n0 = L;
            kvcVar.setLanguage(L);
        }
    }

    @Override // iq3
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                kvc kvcVar = this.L;
                if (kvcVar != null) {
                    kvcVar.setLevel(f);
                    return;
                }
                return;
            }
            vvc vvcVar = this.h;
            if (vvcVar != null) {
                vvcVar.setLevel(f);
            }
        }
    }

    @Override // iq3
    public final void f(String str) {
        g(-1, str);
    }

    @Override // iq3
    public final void g(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            vvc vvcVar = this.h;
            if (vvcVar != null) {
                vvcVar.t(i, str);
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    @Override // iq3
    public final void i(String str) {
        String L = str == null ? null : ip3.L(str);
        vvc vvcVar = this.h;
        if (vvcVar != null && this.c == 2) {
            vvcVar.setLanguage(L);
        }
        kvc kvcVar = this.L;
        if (kvcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            kvcVar.setLanguage(L);
        }
    }

    public final boolean[] j(ArrayList arrayList, float f, float f2) {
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
                    long j5 = ((rvc) arrayList.get(i)).b;
                    long max = ((((rvc) arrayList.get(i)).c >= 0 ? ((rvc) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    public final void k(String str, boolean z) {
        vvc vvcVar;
        kvc kvcVar;
        kvc kvcVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.L == null) {
            return;
        }
        boolean z2 = this.K && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.K && this.c != 0 && !z2) {
            q0.remove(r());
        }
        if (this.c != 0) {
            StringBuilder p = er8.p("VoiceLive: dispose (", str, ") state=");
            byte b2 = this.c;
            p.append(b2 == 2 ? "live" : b2 == 3 ? "review" : b2 == 4 ? "paused" : "buffering");
            p.append(" chars=");
            p.append(this.n.length());
            p.append(" chunks=");
            f10.q(this.y, p);
        }
        this.c = (byte) 0;
        this.H = null;
        ul.r(this.X);
        jq3 jq3Var = this.V;
        if (jq3Var != null) {
            jq3Var.c();
            this.V = null;
        }
        l(true);
        if (z2) {
            if (this.V == null) {
                h();
            }
            qvc qvcVar = new qvc();
            ArrayList arrayList = qvcVar.a;
            ArrayList arrayList2 = this.M;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                rvc rvcVar = (rvc) obj;
                rvc rvcVar2 = new rvc(rvcVar.a, rvcVar.b);
                rvcVar2.c = rvcVar.c;
                arrayList.add(rvcVar2);
            }
            ArrayList arrayList3 = this.N;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                rvc rvcVar3 = (rvc) obj2;
                rvc rvcVar4 = new rvc(rvcVar3.a, rvcVar3.b);
                rvcVar4.c = rvcVar3.c;
                arrayList.add(rvcVar4);
            }
            qvcVar.b = this.P;
            qvcVar.c = this.Q;
            qvcVar.d = this.R;
            qvcVar.e = this.g0;
            qvcVar.g = this.h0;
            qvcVar.f = this.i0;
            qvcVar.h = this.j0;
            qvcVar.i = this.n0;
            q0.put(r(), qvcVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.g0 != null ? ", styled / edited" : "");
            sb.append(")");
            if4.b(sb.toString());
        }
        this.g0 = null;
        this.i0 = null;
        this.k0 = false;
        if (!z || (kvcVar2 = this.L) == null || !kvcVar2.R) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (kvcVar = this.L) != null && kvcVar.R) {
            kvcVar.R = false;
            kvcVar.f0 = -1;
            kvcVar.invalidate();
        }
        ul.r(this.I);
        DictationAsr.e0(this.o0);
        ul.r(this.m0);
        ul.r(this.l0);
        if (kbf.a == this) {
            kbf.a = null;
        }
        jq3 jq3Var2 = this.f;
        if (jq3Var2 != null) {
            jq3Var2.c();
            this.f = null;
        }
        zo3 zo3Var = this.d;
        if (zo3Var != null) {
            zo3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (vvcVar = this.h) == null) {
            return;
        }
        vvcVar.m();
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
            ul.v1(n7Var);
        }
        ul.D2(n7Var);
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
        sb.append(obj instanceof fo3 ? ((fo3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        if4.b(sb.toString());
        cVar.f(obj, str, new k14(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(ByteBuffer byteBuffer, int i, int i2, int i3) {
        zo3 zo3Var = this.d;
        wrb wrbVar = this.e;
        if (zo3Var == null || wrbVar == null) {
            return;
        }
        this.E = i2;
        this.F = i3;
        this.y++;
        this.w += i;
        int c = wrbVar.c(byteBuffer, i, i2);
        if (wrbVar.b <= 0) {
            if (this.G) {
                return;
            }
            this.G = true;
            if4.l("VoiceLive: recorder rate " + i2 + " Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) wrbVar.g;
            if (c > 0) {
                synchronized (zo3Var.a) {
                    if (zo3Var.d) {
                        return;
                    }
                    zo3Var.a(c, bArr);
                    int i4 = c / 2;
                    for (int i5 = 0; i5 < i4; i5++) {
                        int i6 = i5 << 1;
                        double d = (short) ((bArr[i6] & 255) | (bArr[i6 + 1] << 8));
                        zo3Var.h = (d * d) + zo3Var.h;
                    }
                    int i7 = zo3Var.i + i4;
                    zo3Var.i = i7;
                    if (i7 >= 1600) {
                        double sqrt = Math.sqrt(zo3Var.h / Math.max(1, i7));
                        zo3Var.h = 0.0d;
                        zo3Var.i = 0;
                        eq3 eq3Var = zo3Var.g;
                        if (eq3Var != null) {
                            eq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    public final void o(jq3 jq3Var, String str, int i) {
        if (jq3Var == this.f || jq3Var == this.V) {
            if (!this.K) {
                g(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                v(jq3Var, str);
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
                    sb.append(((rvc) b.get(i4)).a);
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
                arrayList.add(((rvc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((rvc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            kvc kvcVar = this.L;
            if (kvcVar != null) {
                kvcVar.D(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] j = j(b, this.Q, this.R);
        boolean[] j2 = this.U ? j(b, this.S, this.T) : null;
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (j2 == null || !j2[i2] || !j[i2]) {
                arrayList2.add(((rvc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = j[i2];
                if (!j[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((rvc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        kvc kvcVar2 = this.L;
        if (kvcVar2 != null) {
            kvcVar2.D(arrayList2, Arrays.copyOf(zArr, i6), this.U);
        }
    }

    public final void q() {
        c cVar = this.b;
        kua kuaVar = cVar.a.b2;
        if (kuaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new kvc(this.a, cVar.a.K4, new z6d(this, kuaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != kuaVar) {
            ul.D2(this.L);
            int indexOfChild = (a == null || a.getParent() != kuaVar) ? -1 : kuaVar.indexOfChild(a);
            kvc kvcVar = this.L;
            if (indexOfChild >= 0) {
                kuaVar.addView(kvcVar, indexOfChild, n0f.c(-1.0f, -1));
            } else {
                kuaVar.addView(kvcVar, n0f.c(-1.0f, -1));
            }
        }
        this.L.K();
        this.L.setPaused(false);
        this.L.setListening(true);
        p();
        this.L.F();
        if4.b("VoiceLive: field shown");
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
        String[] strArr = DictationAsr.L() ? ip3.K0 : null;
        this.J = strArr;
        vvc vvcVar = this.h;
        if (vvcVar != null) {
            vvcVar.setDetected(strArr);
        }
        kvc kvcVar = this.L;
        if (kvcVar != null) {
            kvcVar.setDetected(this.J);
        }
        bec becVar = new bec(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        jq3 jq3Var = new jq3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, becVar);
        becVar.b = jq3Var;
        this.f = jq3Var;
        jq3Var.B = this.d;
        jq3Var.n();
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
            if (b2 == 0 && qh7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                qvc qvcVar = (qvc) q0.get(r());
                if (qvcVar != null) {
                    ovc ovcVar = this.m0;
                    ovc ovcVar2 = this.X;
                    float[] fArr = this.W;
                    this.K = true;
                    ArrayList arrayList = this.M;
                    arrayList.clear();
                    ArrayList arrayList2 = qvcVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        rvc rvcVar = (rvc) obj;
                        rvc rvcVar2 = new rvc(rvcVar.a, rvcVar.b);
                        rvcVar2.c = rvcVar.c;
                        arrayList.add(rvcVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.N.clear();
                    this.P = qvcVar.b;
                    this.g0 = qvcVar.e;
                    this.h0 = Math.min(qvcVar.g, arrayList.size());
                    this.i0 = qvcVar.f;
                    this.j0 = qvcVar.h;
                    this.n0 = qvcVar.i;
                    this.c = (byte) 4;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    Object[] objArr = (qvcVar.c > 0.001f || qvcVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.P > 0) {
                        float f2 = qvcVar.c;
                        this.Q = f2;
                        float f3 = qvcVar.d;
                        this.R = f3;
                        boolean[] j4 = j(arrayList, f2, f3);
                        float f4 = this.Q;
                        float f5 = this.P;
                        long j5 = (long) (f4 * f5);
                        long j6 = (long) (this.R * f5);
                        ArrayList arrayList3 = new ArrayList();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (j4[i2]) {
                                j2 = j6;
                            } else {
                                rvc rvcVar3 = (rvc) arrayList.get(i2);
                                j2 = j6;
                                long j7 = j3;
                                rvcVar3.b = Math.max(j7, rvcVar3.b - j5);
                                long j8 = rvcVar3.c;
                                if (j8 >= j7) {
                                    rvcVar3.c = Math.max(j7, j8 - j5);
                                }
                                arrayList3.add(rvcVar3);
                            }
                            i2++;
                            j6 = j2;
                            j3 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.P = Math.max(0L, j6 - j5);
                        this.Q = 0.0f;
                        this.R = 1.0f;
                    } else if (objArr2 != false) {
                        this.Q = fArr[0];
                        this.R = fArr[z3 ? 1 : 0];
                    }
                    if4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                    q();
                    kvc kvcVar = this.L;
                    if (kvcVar != null) {
                        kvcVar.setListening(false);
                        this.L.setPaused(z3);
                        this.L.setRevertShown(this.i0 != null);
                        kvc kvcVar2 = this.L;
                        kvcVar2.F();
                        kvcVar2.W = 1.0f;
                        boolean z4 = kvcVar2.T;
                        kvcVar2.a0 = z4 ? 1.0f : 0.0f;
                        kvcVar2.U0 = z4 ? 1.0f : 0.0f;
                        kvcVar2.b0 = 0.0f;
                        kvcVar2.F0 = -1.0f;
                        kvcVar2.invalidate();
                        this.L.setLanguage(this.n0);
                        c();
                    }
                    p();
                    ul.r(ovcVar2);
                    ul.f3(ovcVar2, 50L);
                    ul.r(ovcVar);
                    ul.f3(ovcVar, 250L);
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
                    k("draft gone", true);
                    return;
                }
                ul.r(this.X);
                jq3 jq3Var = this.V;
                if (jq3Var != null) {
                    this.V = null;
                    jq3Var.c();
                    h();
                }
                h();
                float f6 = this.Q;
                long j9 = this.P;
                float f7 = j9;
                long j10 = (long) (f6 * f7);
                float f8 = this.R;
                long j11 = (long) (f7 * f8);
                if (j9 <= 0 || (f6 <= 0.001f && f8 >= f)) {
                    this.O = j9;
                    if4.b("VoiceLive: field: resumed at " + this.O + " ms");
                } else {
                    boolean[] j12 = j(this.M, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.M.size()) {
                        if (j12[i3]) {
                            j = j11;
                        } else {
                            rvc rvcVar4 = (rvc) this.M.get(i3);
                            j = j11;
                            rvcVar4.b = Math.max(0L, rvcVar4.b - j10);
                            long j13 = rvcVar4.c;
                            if (j13 >= 0) {
                                rvcVar4.c = Math.max(0L, j13 - j10);
                            }
                            arrayList4.add(rvcVar4);
                        }
                        i3++;
                        j11 = j;
                    }
                    long j14 = j11;
                    this.M.clear();
                    this.M.addAll(arrayList4);
                    this.O = Math.max(0L, j14 - j10);
                    StringBuilder o = er8.o(j10, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j14);
                    o.append(" ms, ");
                    o.append(this.M.size());
                    o.append(" words kept");
                    if4.b(o.toString());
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
                this.d = new zo3();
                this.e = new wrb((byte) 1);
                kbf.a = this;
                this.c = (byte) 2;
                s();
                kvc kvcVar3 = this.L;
                if (kvcVar3 != null) {
                    kvcVar3.setPaused(false);
                    this.L.setListening(true);
                }
                c();
                DictationAsr.e0(this.o0);
                DictationAsr.j(this.o0);
                u();
                p();
                ul.r(this.m0);
                ul.f3(this.m0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!jbf.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                    return;
                }
                return;
            }
            if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.z().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        ovc ovcVar3 = this.X;
                        this.c = (byte) 4;
                        ul.r(this.l0);
                        this.P = this.O + (this.d != null ? r2.c() / 32 : 0L);
                        if (kbf.a == this) {
                            kbf.a = null;
                        }
                        jq3 jq3Var2 = this.f;
                        if (jq3Var2 != null) {
                            this.V = jq3Var2;
                            this.f = null;
                            zo3 zo3Var = this.d;
                            if (zo3Var != null) {
                                zo3Var.d();
                            }
                            this.V.o();
                        } else {
                            h();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        if4.b("VoiceLive: field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        kvc kvcVar4 = this.L;
                        if (kvcVar4 != null) {
                            kvcVar4.setListening(false);
                            this.L.setPaused(true);
                        }
                        p();
                        ul.r(ovcVar3);
                        ul.f3(ovcVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    k("not recording", true);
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
                        wrb wrbVar = new wrb((byte) 1);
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
                        int c = wrbVar.c(allocate, 19200, 48000);
                        byte[] bArr = (byte[]) wrbVar.g;
                        double d = 0.0d;
                        int i8 = 0;
                        for (int i9 = yt7.d3; i9 < c / 2; i9++) {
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
                    if4.b(sb.toString());
                }
                this.d = new zo3();
                this.e = new wrb((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.E = (char) 0;
                this.F = (byte) 0;
                this.G = false;
                this.n = "";
                this.K = qh7.e1().getBoolean("design_voice_live_field", true);
                this.M.clear();
                this.N.clear();
                this.O = 0L;
                this.Q = 0.0f;
                this.R = 1.0f;
                this.U = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                kbf.a = this;
                ul.r(this.m0);
                ul.f3(this.m0, 250L);
                if4.b("VoiceLive: buffering: recorder tap on");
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
                byte b8 = this.F;
                sb3.append(b8 == 1 ? "MediaController" : b8 == 2 ? "AudioRecorderV2" : "none");
                sb3.append(" (");
                sb3.append(this.s - this.r);
                sb3.append(" ms since start)");
                if4.b(sb3.toString());
                s();
                if (this.K) {
                    q();
                } else {
                    c cVar3 = this.b;
                    kua kuaVar = cVar3.a.b2;
                    if (kuaVar != null) {
                        if (this.h == null) {
                            this.h = new vvc(this.a, cVar3.a.K4, this);
                        }
                        View a = cVar3.a();
                        int indexOfChild = (a == null || a.getParent() != kuaVar) ? -1 : kuaVar.indexOfChild(a);
                        if (this.h.getParent() != kuaVar || (indexOfChild >= 0 && kuaVar.indexOfChild(this.h) != indexOfChild - 1)) {
                            ul.D2(this.h);
                            int indexOfChild2 = (a == null || a.getParent() != kuaVar) ? -1 : kuaVar.indexOfChild(a);
                            vvc vvcVar = this.h;
                            if (indexOfChild2 >= 0) {
                                kuaVar.addView(vvcVar, indexOfChild2, n0f.e(-1, -1, 80));
                            } else {
                                kuaVar.addView(vvcVar, n0f.e(-1, -1, 80));
                                if4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                            }
                        }
                        vvc vvcVar2 = this.h;
                        ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                        int i11 = svb.Pe;
                        int i12 = ChatActivityEnterView.W7;
                        vvcVar2.setAccent(chatActivityEnterView2.I0(i11) | (-16777216));
                        vvc vvcVar3 = this.h;
                        TextPaint textPaint = vvcVar3.d;
                        TextPaint textPaint2 = vvcVar3.c;
                        int i13 = svb.d6;
                        nvb nvbVar = vvcVar3.b;
                        vvcVar3.j0 = ul.B(svb.w0(i13, nvbVar)) < 0.5f;
                        int w0 = svb.w0(svb.G6, nvbVar) | (-16777216);
                        vvcVar3.k0 = w0;
                        textPaint2.setColor(w0);
                        int i14 = vvcVar3.k0;
                        vvc.b2 = i14;
                        boolean z5 = vvcVar3.j0;
                        int i15 = vvcVar3.l0;
                        vvc.a2 = z5 ? qo2.f(0.12f, i15, -1) : qo2.f(0.32f, i15, i14);
                        vvc.c2 = ul.M(7.0f);
                        textPaint.setColor(svb.r1(vvcVar3.j0 ? 0.42f : 0.36f, vvcVar3.k0));
                        vvcVar3.m0 = Build.VERSION.SDK_INT >= 31 && fma.o() != 0;
                        vvcVar3.r = 0;
                        vvcVar3.s.setColor(vvcVar3.j0 ? 0 : 335544320);
                        vvcVar3.n0 = "";
                        vvcVar3.B1 = -1;
                        vvcVar3.o0 = null;
                        vvcVar3.r0.clear();
                        vvcVar3.X0 = true;
                        vvcVar3.G0 = 0.0f;
                        vvcVar3.F0 = 0.0f;
                        vvcVar3.H0 = 0.0f;
                        vvcVar3.I0 = 0.0f;
                        vvcVar3.K0 = -1.0f;
                        vvcVar3.J0 = -1.0f;
                        vvcVar3.M0 = -1.0f;
                        vvcVar3.O0 = false;
                        vvcVar3.setStyleIcon(null);
                        vvcVar3.P0 = false;
                        vvcVar3.S0 = false;
                        vvcVar3.A1 = null;
                        vvcVar3.S1 = false;
                        vvcVar3.C1 = false;
                        vvcVar3.G1 = null;
                        vvcVar3.H1.clear();
                        textPaint2.setShader(null);
                        vvcVar3.V0 = 0L;
                        vvcVar3.W0 = 0.0f;
                        vvcVar3.D0 = true;
                        vvcVar3.a1 = 0.0f;
                        vvcVar3.b1 = 0.0f;
                        vvcVar3.c1 = true;
                        vvcVar3.d1 = 1.0f;
                        vvcVar3.e1 = 0.0f;
                        vvcVar3.o1 = -1;
                        Arrays.fill(vvcVar3.p1, 0.0f);
                        vvcVar3.Q = null;
                        vvcVar3.R = 0.0f;
                        vvcVar3.S = 0.0f;
                        vvcVar3.b0 = false;
                        vvcVar3.T.setEmpty();
                        vvcVar3.N = null;
                        jy jyVar = vvcVar3.O;
                        if (jyVar == null) {
                            jyVar = new jy(vvcVar3, textPaint.getTextSize());
                            vvcVar3.O = jyVar;
                        }
                        jyVar.i(vvcVar3.L, false);
                        vvcVar3.s0 = true;
                        vvcVar3.u0 = SystemClock.uptimeMillis();
                        vvcVar3.w0 = 0L;
                        vvcVar3.i0 = 0L;
                        vvcVar3.setVisibility(0);
                        vvcVar3.invalidate();
                        if4.b("VoiceLive: overlay shown at index " + kuaVar.indexOfChild(this.h) + "/" + kuaVar.getChildCount());
                    }
                }
                vvc vvcVar4 = this.h;
                if (vvcVar4 != null) {
                    vvcVar4.setDetected(this.J);
                }
                kvc kvcVar5 = this.L;
                if (kvcVar5 != null) {
                    kvcVar5.setDetected(this.J);
                }
                kvc kvcVar6 = this.L;
                if (kvcVar6 != null && this.K && (str = this.n0) != null) {
                    kvcVar6.setLanguage(str);
                }
                c();
                DictationAsr.e0(this.o0);
                DictationAsr.j(this.o0);
                u();
                ul.f3(this.l0, 1500L);
            }
        }
    }

    public final void u() {
        String a0 = DictationAsr.T(new long[2]) ? fg6.a0(null, null, 2131744925, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        vvc vvcVar = this.h;
        if (vvcVar != null) {
            vvcVar.setPlaceholder(a0);
        }
        kvc kvcVar = this.L;
        if (kvcVar == null || !this.K) {
            return;
        }
        kvcVar.setPlaceholder(a0);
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
    public final void v(jq3 jq3Var, String str) {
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
        xo3 xo3Var = jq3Var.o;
        int i6 = xo3Var != null ? xo3Var.q : -1;
        if (i6 < 0) {
            zo3 zo3Var = this.d;
            if (zo3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.O;
                min = Math.min(this.N.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((rvc) this.N.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.M.isEmpty();
                    long j5 = this.O;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((rvc) f10.g(1, this.M)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.N.size() > i5) {
                    xg4.v(1, this.N);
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
                            ((rvc) this.N.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.N.add(new rvc(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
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
                xo3 xo3Var2 = jq3Var.o;
                iArr = xo3Var2 == null ? xo3Var2.g : null;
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
                            rvc rvcVar = (rvc) this.N.get(i13);
                            long j9 = this.O;
                            rvcVar.b = j7 + j9;
                            j2 = j6;
                            rvcVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = zo3Var.c();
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
        xo3 xo3Var22 = jq3Var.o;
        if (xo3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // iq3
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
