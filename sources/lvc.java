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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class lvc implements dq3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public final hvc I;
    public String[] J;
    public boolean K;
    public dvc L;
    public long O;
    public long P;
    public boolean U;
    public eq3 V;
    public final hvc X;
    public m7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public to3 d;
    public int d0;
    public prb e;
    public eq3 f;
    public String g0;
    public ovc h;
    public int h0;
    public String i0;
    public boolean j0;
    public boolean k0;
    public final evc l0;
    public String n0;
    public final evc o0;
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
    public final hvc m0 = new hvc(this, 2);

    public lvc(Context context, c cVar) {
        byte b = 0;
        this.I = new hvc(this, b);
        byte b2 = 1;
        this.X = new hvc(this, b2);
        this.l0 = new evc(this, b);
        this.o0 = new evc(this, b2);
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList w(String[] strArr, boolean z, fkc fkcVar) {
        fkc fkcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            mo3 V = DictationAsr.V(str);
            String[] d = V != null ? V.d(str) : new String[0];
            if (d.length < 2) {
                arrayList.add(null);
                fkcVar2 = fkcVar;
            } else {
                String v0 = DictationAsr.v0(V, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < d.length; i4++) {
                    arrayList2.add(dp3.R(d[i4]));
                    if (!z && DictationAsr.E(str) && d[i4].equals(v0)) {
                        i3 = i4;
                    }
                }
                fkcVar2 = fkcVar;
                arrayList.add(new ivc(dp3.S(v0), arrayList2, i3, new qq2((Object) str, (Object) d, (Object) fkcVar2, i2, (byte) 8)));
            }
            fkcVar = fkcVar2;
            i = i2;
        }
        return arrayList;
    }

    @Override // dq3
    public final void a(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = xq8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            ef4.b(p.toString());
            this.f = null;
            if (ebf.a == this) {
                ebf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            ovc ovcVar = this.h;
            if (isEmpty) {
                if (ovcVar != null) {
                    ovcVar.m();
                }
            } else if (ovcVar != null) {
                ovcVar.setText(this.n);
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
            String L = dp3.L(q02);
            ovc ovcVar = this.h;
            if (ovcVar != null) {
                ovcVar.setLanguage(L);
            }
            dvc dvcVar = this.L;
            if (dvcVar == null || !this.K) {
                return;
            }
            this.n0 = L;
            dvcVar.setLanguage(L);
        }
    }

    @Override // dq3
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                dvc dvcVar = this.L;
                if (dvcVar != null) {
                    dvcVar.setLevel(f);
                    return;
                }
                return;
            }
            ovc ovcVar = this.h;
            if (ovcVar != null) {
                ovcVar.setLevel(f);
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    public final boolean[] g(ArrayList arrayList, float f, float f2) {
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
                    long j5 = ((kvc) arrayList.get(i)).b;
                    long max = ((((kvc) arrayList.get(i)).c >= 0 ? ((kvc) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    @Override // dq3
    public final void h(String str) {
        j(-1, str);
    }

    public final void i(String str, boolean z) {
        ovc ovcVar;
        dvc dvcVar;
        dvc dvcVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.L == null) {
            return;
        }
        boolean z2 = this.K && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.K && this.c != 0 && !z2) {
            q0.remove(r());
        }
        if (this.c != 0) {
            StringBuilder p = xq8.p("VoiceLive: dispose (", str, ") state=");
            byte b2 = this.c;
            p.append(b2 == 2 ? "live" : b2 == 3 ? "review" : b2 == 4 ? "paused" : "buffering");
            p.append(" chars=");
            p.append(this.n.length());
            p.append(" chunks=");
            a10.q(this.y, p);
        }
        this.c = (byte) 0;
        this.H = null;
        pl.r(this.X);
        eq3 eq3Var = this.V;
        if (eq3Var != null) {
            eq3Var.c();
            this.V = null;
        }
        l(true);
        if (z2) {
            if (this.V == null) {
                f();
            }
            jvc jvcVar = new jvc();
            ArrayList arrayList = jvcVar.a;
            ArrayList arrayList2 = this.M;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                kvc kvcVar = (kvc) obj;
                kvc kvcVar2 = new kvc(kvcVar.a, kvcVar.b);
                kvcVar2.c = kvcVar.c;
                arrayList.add(kvcVar2);
            }
            ArrayList arrayList3 = this.N;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                kvc kvcVar3 = (kvc) obj2;
                kvc kvcVar4 = new kvc(kvcVar3.a, kvcVar3.b);
                kvcVar4.c = kvcVar3.c;
                arrayList.add(kvcVar4);
            }
            jvcVar.b = this.P;
            jvcVar.c = this.Q;
            jvcVar.d = this.R;
            jvcVar.e = this.g0;
            jvcVar.g = this.h0;
            jvcVar.f = this.i0;
            jvcVar.h = this.j0;
            jvcVar.i = this.n0;
            q0.put(r(), jvcVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.g0 != null ? ", styled / edited" : "");
            sb.append(")");
            ef4.b(sb.toString());
        }
        this.g0 = null;
        this.i0 = null;
        this.k0 = false;
        if (!z || (dvcVar2 = this.L) == null || !dvcVar2.R) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (dvcVar = this.L) != null && dvcVar.R) {
            dvcVar.R = false;
            dvcVar.f0 = -1;
            dvcVar.invalidate();
        }
        pl.r(this.I);
        DictationAsr.e0(this.o0);
        pl.r(this.m0);
        pl.r(this.l0);
        if (ebf.a == this) {
            ebf.a = null;
        }
        eq3 eq3Var2 = this.f;
        if (eq3Var2 != null) {
            eq3Var2.c();
            this.f = null;
        }
        to3 to3Var = this.d;
        if (to3Var != null) {
            to3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (ovcVar = this.h) == null) {
            return;
        }
        ovcVar.m();
    }

    @Override // dq3
    public final void j(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            ovc ovcVar = this.h;
            if (ovcVar != null) {
                ovcVar.t(i, str);
            }
        }
    }

    @Override // dq3
    public final void k(String str) {
        String L = str == null ? null : dp3.L(str);
        ovc ovcVar = this.h;
        if (ovcVar != null && this.c == 2) {
            ovcVar.setLanguage(L);
        }
        dvc dvcVar = this.L;
        if (dvcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            dvcVar.setLanguage(L);
        }
    }

    public final void l(boolean z) {
        m7 m7Var = this.Y;
        if (m7Var == null) {
            return;
        }
        this.Y = null;
        String obj = m7Var.getText() == null ? this.n : m7Var.getText().toString();
        this.n = obj;
        this.g0 = obj.trim();
        this.h0 = b().size();
        if (z && this.L != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.L.D(arrayList, null, false);
        }
        if (m7Var.hasFocus()) {
            pl.v1(m7Var);
        }
        pl.D2(m7Var);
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
        sb.append(obj instanceof zn3 ? ((zn3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        ef4.b(sb.toString());
        cVar.f(obj, str, new g14(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(ByteBuffer byteBuffer, int i, int i2, int i3) {
        to3 to3Var = this.d;
        prb prbVar = this.e;
        if (to3Var == null || prbVar == null) {
            return;
        }
        this.E = i2;
        this.F = i3;
        this.y++;
        this.w += i;
        int c = prbVar.c(byteBuffer, i, i2);
        if (prbVar.b <= 0) {
            if (this.G) {
                return;
            }
            this.G = true;
            ef4.l("VoiceLive: recorder rate " + i2 + " Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) prbVar.g;
            if (c > 0) {
                synchronized (to3Var.a) {
                    if (to3Var.d) {
                        return;
                    }
                    to3Var.a(c, bArr);
                    int i4 = c / 2;
                    for (int i5 = 0; i5 < i4; i5++) {
                        int i6 = i5 << 1;
                        double d = (short) ((bArr[i6] & 255) | (bArr[i6 + 1] << 8));
                        to3Var.h = (d * d) + to3Var.h;
                    }
                    int i7 = to3Var.i + i4;
                    to3Var.i = i7;
                    if (i7 >= 1600) {
                        double sqrt = Math.sqrt(to3Var.h / Math.max(1, i7));
                        to3Var.h = 0.0d;
                        to3Var.i = 0;
                        zp3 zp3Var = to3Var.g;
                        if (zp3Var != null) {
                            zp3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    public final void o(eq3 eq3Var, String str, int i) {
        if (eq3Var == this.f || eq3Var == this.V) {
            if (!this.K) {
                j(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                v(eq3Var, str);
                p();
            }
        }
    }

    public final void p() {
        String str;
        int i;
        ArrayList b = b();
        m7 m7Var = this.Y;
        int i2 = 0;
        if (m7Var != null) {
            Editable text = m7Var.getText();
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
                    sb.append(((kvc) b.get(i4)).a);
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
                arrayList.add(((kvc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((kvc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            dvc dvcVar = this.L;
            if (dvcVar != null) {
                dvcVar.D(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] g = g(b, this.Q, this.R);
        boolean[] g2 = this.U ? g(b, this.S, this.T) : null;
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (g2 == null || !g2[i2] || !g[i2]) {
                arrayList2.add(((kvc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = g[i2];
                if (!g[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((kvc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        dvc dvcVar2 = this.L;
        if (dvcVar2 != null) {
            dvcVar2.D(arrayList2, Arrays.copyOf(zArr, i6), this.U);
        }
    }

    public final void q() {
        c cVar = this.b;
        bua buaVar = cVar.a.b2;
        if (buaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new dvc(this.a, cVar.a.K4, new s6d(this, buaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != buaVar) {
            pl.D2(this.L);
            int indexOfChild = (a == null || a.getParent() != buaVar) ? -1 : buaVar.indexOfChild(a);
            dvc dvcVar = this.L;
            if (indexOfChild >= 0) {
                buaVar.addView(dvcVar, indexOfChild, j0f.c(-1.0f, -1));
            } else {
                buaVar.addView(dvcVar, j0f.c(-1.0f, -1));
            }
        }
        this.L.K();
        this.L.setPaused(false);
        this.L.setListening(true);
        p();
        this.L.F();
        ef4.b("VoiceLive: field shown");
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
        String[] strArr = DictationAsr.L() ? dp3.K0 : null;
        this.J = strArr;
        ovc ovcVar = this.h;
        if (ovcVar != null) {
            ovcVar.setDetected(strArr);
        }
        dvc dvcVar = this.L;
        if (dvcVar != null) {
            dvcVar.setDetected(this.J);
        }
        dkb dkbVar = new dkb(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        eq3 eq3Var = new eq3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, dkbVar);
        dkbVar.b = eq3Var;
        this.f = eq3Var;
        eq3Var.B = this.d;
        eq3Var.n();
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
            if (b2 == 0 && kh7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                jvc jvcVar = (jvc) q0.get(r());
                if (jvcVar != null) {
                    hvc hvcVar = this.m0;
                    hvc hvcVar2 = this.X;
                    float[] fArr = this.W;
                    this.K = true;
                    ArrayList arrayList = this.M;
                    arrayList.clear();
                    ArrayList arrayList2 = jvcVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        kvc kvcVar = (kvc) obj;
                        kvc kvcVar2 = new kvc(kvcVar.a, kvcVar.b);
                        kvcVar2.c = kvcVar.c;
                        arrayList.add(kvcVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.N.clear();
                    this.P = jvcVar.b;
                    this.g0 = jvcVar.e;
                    this.h0 = Math.min(jvcVar.g, arrayList.size());
                    this.i0 = jvcVar.f;
                    this.j0 = jvcVar.h;
                    this.n0 = jvcVar.i;
                    this.c = (byte) 4;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    Object[] objArr = (jvcVar.c > 0.001f || jvcVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.P > 0) {
                        float f2 = jvcVar.c;
                        this.Q = f2;
                        float f3 = jvcVar.d;
                        this.R = f3;
                        boolean[] g = g(arrayList, f2, f3);
                        float f4 = this.Q;
                        float f5 = this.P;
                        long j4 = (long) (f4 * f5);
                        long j5 = (long) (this.R * f5);
                        ArrayList arrayList3 = new ArrayList();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (g[i2]) {
                                j2 = j5;
                            } else {
                                kvc kvcVar3 = (kvc) arrayList.get(i2);
                                j2 = j5;
                                long j6 = j3;
                                kvcVar3.b = Math.max(j6, kvcVar3.b - j4);
                                long j7 = kvcVar3.c;
                                if (j7 >= j6) {
                                    kvcVar3.c = Math.max(j6, j7 - j4);
                                }
                                arrayList3.add(kvcVar3);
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
                    ef4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                    q();
                    dvc dvcVar = this.L;
                    if (dvcVar != null) {
                        dvcVar.setListening(false);
                        this.L.setPaused(z3);
                        this.L.setRevertShown(this.i0 != null);
                        dvc dvcVar2 = this.L;
                        dvcVar2.F();
                        dvcVar2.W = 1.0f;
                        boolean z4 = dvcVar2.T;
                        dvcVar2.a0 = z4 ? 1.0f : 0.0f;
                        dvcVar2.U0 = z4 ? 1.0f : 0.0f;
                        dvcVar2.b0 = 0.0f;
                        dvcVar2.F0 = -1.0f;
                        dvcVar2.invalidate();
                        this.L.setLanguage(this.n0);
                        c();
                    }
                    p();
                    pl.r(hvcVar2);
                    pl.f3(hvcVar2, 50L);
                    pl.r(hvcVar);
                    pl.f3(hvcVar, 250L);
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
                pl.r(this.X);
                eq3 eq3Var = this.V;
                if (eq3Var != null) {
                    this.V = null;
                    eq3Var.c();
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
                    ef4.b("VoiceLive: field: resumed at " + this.O + " ms");
                } else {
                    boolean[] g2 = g(this.M, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.M.size()) {
                        if (g2[i3]) {
                            j = j10;
                        } else {
                            kvc kvcVar4 = (kvc) this.M.get(i3);
                            j = j10;
                            kvcVar4.b = Math.max(0L, kvcVar4.b - j9);
                            long j11 = kvcVar4.c;
                            if (j11 >= 0) {
                                kvcVar4.c = Math.max(0L, j11 - j9);
                            }
                            arrayList4.add(kvcVar4);
                        }
                        i3++;
                        j10 = j;
                    }
                    long j12 = j10;
                    this.M.clear();
                    this.M.addAll(arrayList4);
                    this.O = Math.max(0L, j12 - j9);
                    StringBuilder o = xq8.o(j9, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j12);
                    o.append(" ms, ");
                    o.append(this.M.size());
                    o.append(" words kept");
                    ef4.b(o.toString());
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
                this.d = new to3();
                this.e = new prb((byte) 1);
                ebf.a = this;
                this.c = (byte) 2;
                s();
                dvc dvcVar3 = this.L;
                if (dvcVar3 != null) {
                    dvcVar3.setPaused(false);
                    this.L.setListening(true);
                }
                c();
                DictationAsr.e0(this.o0);
                DictationAsr.j(this.o0);
                u();
                p();
                pl.r(this.m0);
                pl.f3(this.m0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!dbf.a()) {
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
                    if ((MediaController.z().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        hvc hvcVar3 = this.X;
                        this.c = (byte) 4;
                        pl.r(this.l0);
                        this.P = this.O + (this.d != null ? r2.c() / 32 : 0L);
                        if (ebf.a == this) {
                            ebf.a = null;
                        }
                        eq3 eq3Var2 = this.f;
                        if (eq3Var2 != null) {
                            this.V = eq3Var2;
                            this.f = null;
                            to3 to3Var = this.d;
                            if (to3Var != null) {
                                to3Var.d();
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
                        ef4.b("VoiceLive: field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        dvc dvcVar4 = this.L;
                        if (dvcVar4 != null) {
                            dvcVar4.setListening(false);
                            this.L.setPaused(true);
                        }
                        p();
                        pl.r(hvcVar3);
                        pl.f3(hvcVar3, 50L);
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
                        prb prbVar = new prb((byte) 1);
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
                        int c = prbVar.c(allocate, 19200, 48000);
                        byte[] bArr = (byte[]) prbVar.g;
                        double d = 0.0d;
                        int i8 = 0;
                        for (int i9 = rt7.d3; i9 < c / 2; i9++) {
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
                    ef4.b(sb.toString());
                }
                this.d = new to3();
                this.e = new prb((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.E = (char) 0;
                this.F = (byte) 0;
                this.G = false;
                this.n = "";
                this.K = kh7.e1().getBoolean("design_voice_live_field", true);
                this.M.clear();
                this.N.clear();
                this.O = 0L;
                this.Q = 0.0f;
                this.R = 1.0f;
                this.U = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                ebf.a = this;
                pl.r(this.m0);
                pl.f3(this.m0, 250L);
                ef4.b("VoiceLive: buffering: recorder tap on");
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
                ef4.b(sb3.toString());
                s();
                if (this.K) {
                    q();
                } else {
                    c cVar3 = this.b;
                    bua buaVar = cVar3.a.b2;
                    if (buaVar != null) {
                        if (this.h == null) {
                            this.h = new ovc(this.a, cVar3.a.K4, this);
                        }
                        View a = cVar3.a();
                        int indexOfChild = (a == null || a.getParent() != buaVar) ? -1 : buaVar.indexOfChild(a);
                        if (this.h.getParent() != buaVar || (indexOfChild >= 0 && buaVar.indexOfChild(this.h) != indexOfChild - 1)) {
                            pl.D2(this.h);
                            int indexOfChild2 = (a == null || a.getParent() != buaVar) ? -1 : buaVar.indexOfChild(a);
                            ovc ovcVar = this.h;
                            if (indexOfChild2 >= 0) {
                                buaVar.addView(ovcVar, indexOfChild2, j0f.e(-1, -1, 80));
                            } else {
                                buaVar.addView(ovcVar, j0f.e(-1, -1, 80));
                                ef4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                            }
                        }
                        ovc ovcVar2 = this.h;
                        ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                        int i11 = lvb.Pe;
                        int i12 = ChatActivityEnterView.Y7;
                        ovcVar2.setAccent(chatActivityEnterView2.I0(i11) | (-16777216));
                        ovc ovcVar3 = this.h;
                        TextPaint textPaint = ovcVar3.d;
                        TextPaint textPaint2 = ovcVar3.c;
                        int i13 = lvb.d6;
                        hvb hvbVar = ovcVar3.b;
                        ovcVar3.j0 = pl.B(lvb.v0(i13, hvbVar)) < 0.5f;
                        int v0 = lvb.v0(lvb.G6, hvbVar) | (-16777216);
                        ovcVar3.k0 = v0;
                        textPaint2.setColor(v0);
                        int i14 = ovcVar3.k0;
                        ovc.b2 = i14;
                        boolean z5 = ovcVar3.j0;
                        int i15 = ovcVar3.l0;
                        ovc.a2 = z5 ? mo2.f(0.12f, i15, -1) : mo2.f(0.32f, i15, i14);
                        ovc.c2 = pl.M(7.0f);
                        textPaint.setColor(lvb.p1(ovcVar3.j0 ? 0.42f : 0.36f, ovcVar3.k0));
                        ovcVar3.m0 = Build.VERSION.SDK_INT >= 31 && tla.o() != 0;
                        ovcVar3.r = 0;
                        ovcVar3.s.setColor(ovcVar3.j0 ? 0 : 335544320);
                        ovcVar3.n0 = "";
                        ovcVar3.B1 = -1;
                        ovcVar3.o0 = null;
                        ovcVar3.r0.clear();
                        ovcVar3.X0 = true;
                        ovcVar3.G0 = 0.0f;
                        ovcVar3.F0 = 0.0f;
                        ovcVar3.H0 = 0.0f;
                        ovcVar3.I0 = 0.0f;
                        ovcVar3.K0 = -1.0f;
                        ovcVar3.J0 = -1.0f;
                        ovcVar3.M0 = -1.0f;
                        ovcVar3.O0 = false;
                        ovcVar3.setStyleIcon(null);
                        ovcVar3.P0 = false;
                        ovcVar3.S0 = false;
                        ovcVar3.A1 = null;
                        ovcVar3.S1 = false;
                        ovcVar3.C1 = false;
                        ovcVar3.G1 = null;
                        ovcVar3.H1.clear();
                        textPaint2.setShader(null);
                        ovcVar3.V0 = 0L;
                        ovcVar3.W0 = 0.0f;
                        ovcVar3.D0 = true;
                        ovcVar3.a1 = 0.0f;
                        ovcVar3.b1 = 0.0f;
                        ovcVar3.c1 = true;
                        ovcVar3.d1 = 1.0f;
                        ovcVar3.e1 = 0.0f;
                        ovcVar3.o1 = -1;
                        Arrays.fill(ovcVar3.p1, 0.0f);
                        ovcVar3.Q = null;
                        ovcVar3.R = 0.0f;
                        ovcVar3.S = 0.0f;
                        ovcVar3.b0 = false;
                        ovcVar3.T.setEmpty();
                        ovcVar3.N = null;
                        ey eyVar = ovcVar3.O;
                        if (eyVar == null) {
                            eyVar = new ey(ovcVar3, textPaint.getTextSize());
                            ovcVar3.O = eyVar;
                        }
                        eyVar.i(ovcVar3.L, false);
                        ovcVar3.s0 = true;
                        ovcVar3.u0 = SystemClock.uptimeMillis();
                        ovcVar3.w0 = 0L;
                        ovcVar3.i0 = 0L;
                        ovcVar3.setVisibility(0);
                        ovcVar3.invalidate();
                        ef4.b("VoiceLive: overlay shown at index " + buaVar.indexOfChild(this.h) + "/" + buaVar.getChildCount());
                    }
                }
                ovc ovcVar4 = this.h;
                if (ovcVar4 != null) {
                    ovcVar4.setDetected(this.J);
                }
                dvc dvcVar5 = this.L;
                if (dvcVar5 != null) {
                    dvcVar5.setDetected(this.J);
                }
                dvc dvcVar6 = this.L;
                if (dvcVar6 != null && this.K && (str = this.n0) != null) {
                    dvcVar6.setLanguage(str);
                }
                c();
                DictationAsr.e0(this.o0);
                DictationAsr.j(this.o0);
                u();
                pl.f3(this.l0, 1500L);
            }
        }
    }

    public final void u() {
        String a0 = DictationAsr.T(new long[2]) ? ag6.a0(null, null, 2131744924, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        ovc ovcVar = this.h;
        if (ovcVar != null) {
            ovcVar.setPlaceholder(a0);
        }
        dvc dvcVar = this.L;
        if (dvcVar == null || !this.K) {
            return;
        }
        dvcVar.setPlaceholder(a0);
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
    public final void v(eq3 eq3Var, String str) {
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
        ro3 ro3Var = eq3Var.o;
        int i6 = ro3Var != null ? ro3Var.q : -1;
        if (i6 < 0) {
            to3 to3Var = this.d;
            if (to3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.O;
                min = Math.min(this.N.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((kvc) this.N.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.M.isEmpty();
                    long j5 = this.O;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((kvc) a10.g(1, this.M)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.N.size() > i5) {
                    tg4.w(1, this.N);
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
                            ((kvc) this.N.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.N.add(new kvc(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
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
                ro3 ro3Var2 = eq3Var.o;
                iArr = ro3Var2 == null ? ro3Var2.g : null;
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
                            kvc kvcVar = (kvc) this.N.get(i13);
                            long j9 = this.O;
                            kvcVar.b = j7 + j9;
                            j2 = j6;
                            kvcVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = to3Var.c();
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
        ro3 ro3Var22 = eq3Var.o;
        if (ro3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // dq3
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
