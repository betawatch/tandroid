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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class q1d implements er3 {
    public static boolean s0;
    public static final HashMap t0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public fr3 H;
    public ah2 I;
    public final i1d J;
    public String K;
    public final l1d L;
    public String[] M;
    public boolean N;
    public h1d O;
    public long R;
    public long S;
    public boolean X;
    public fr3 Y;
    public final Context a;
    public final l1d a0;
    public final c b;
    public n7 b0;
    public int c0;
    public tp3 d;
    public int d0;
    public swb e;
    public float e0;
    public fr3 f;
    public int g0;
    public t1d h;
    public String j0;
    public int k0;
    public String l0;
    public boolean m0;
    public boolean n0;
    public final i1d o0;
    public final l1d p0;
    public String q0;
    public long r;
    public final i1d r0;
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

    public q1d(Context context, c cVar) {
        byte b = 0;
        this.J = new i1d(this, b);
        this.L = new l1d(this, b);
        byte b2 = 1;
        this.a0 = new l1d(this, b2);
        byte b3 = 2;
        this.o0 = new i1d(this, b2);
        this.p0 = new l1d(this, b3);
        this.r0 = new i1d(this, b3);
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

    public static ArrayList z(String[] strArr, boolean z, cqc cqcVar) {
        cqc cqcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            np3 j0 = DictationAsr.j0(str);
            String[] d = j0 != null ? j0.d(str) : new String[0];
            if (d.length < 2) {
                arrayList.add(null);
                cqcVar2 = cqcVar;
            } else {
                String M0 = DictationAsr.M0(j0, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < d.length; i4++) {
                    arrayList2.add(cq3.R(d[i4]));
                    if (!z && DictationAsr.Q(str) && d[i4].equals(M0)) {
                        i3 = i4;
                    }
                }
                cqcVar2 = cqcVar;
                arrayList.add(new m1d(cq3.S(M0), arrayList2, i3, new ir2((Object) str, (Object) d, (Object) cqcVar2, i2, (byte) 11)));
            }
            cqcVar = cqcVar2;
            i = i2;
        }
        return arrayList;
    }

    @Override // er3
    public final void a(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = vu8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            zf4.b(p.toString());
            this.f = null;
            if (jhf.a == this) {
                jhf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            t1d t1dVar = this.h;
            if (isEmpty) {
                if (t1dVar != null) {
                    t1dVar.m();
                }
            } else if (t1dVar != null) {
                t1dVar.setText(this.n);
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
        String G0 = DictationAsr.G0();
        if (G0 != null) {
            String L = cq3.L(G0);
            t1d t1dVar = this.h;
            if (t1dVar != null) {
                t1dVar.setLanguage(L);
            }
            h1d h1dVar = this.O;
            if (h1dVar == null || !this.N) {
                return;
            }
            this.q0 = L;
            h1dVar.setLanguage(L);
        }
    }

    @Override // er3
    public final void e(float f) {
        if (this.c == 2) {
            if (this.N) {
                h1d h1dVar = this.O;
                if (h1dVar != null) {
                    h1dVar.setLevel(f);
                    return;
                }
                return;
            }
            t1d t1dVar = this.h;
            if (t1dVar != null) {
                t1dVar.setLevel(f);
            }
        }
    }

    @Override // er3
    public final void f(String str) {
        h(-1, str);
    }

    public final void g() {
        ArrayList arrayList = this.P;
        ArrayList arrayList2 = this.Q;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    @Override // er3
    public final void h(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            t1d t1dVar = this.h;
            if (t1dVar != null) {
                t1dVar.t(i, str);
            }
        }
    }

    @Override // er3
    public final void i(String str) {
        String L = str == null ? null : cq3.L(str);
        t1d t1dVar = this.h;
        if (t1dVar != null && this.c == 2) {
            t1dVar.setLanguage(L);
        }
        h1d h1dVar = this.O;
        if (h1dVar != null && this.N && this.c == 2) {
            this.q0 = L;
            h1dVar.setLanguage(L);
        }
    }

    public final boolean[] j(ArrayList arrayList, float f, float f2) {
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
                    long j5 = ((p1d) arrayList.get(i)).b;
                    long max = ((((p1d) arrayList.get(i)).c >= 0 ? ((p1d) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    public final void k(boolean z) {
        bm.r(this.J);
        ah2 ah2Var = this.I;
        fr3 fr3Var = this.H;
        this.I = null;
        this.H = null;
        if (ah2Var == null) {
            return;
        }
        if (z && fr3Var != null) {
            zf4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            fr3Var.c();
        }
        g();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p1d p1dVar = (p1d) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(p1dVar.a);
        }
        ah2Var.a(o(0L, -1L, sb.toString()));
    }

    public final void l(String str, boolean z) {
        t1d t1dVar;
        h1d h1dVar;
        h1d h1dVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.O == null) {
            return;
        }
        boolean z2 = this.N && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.N && this.c != 0 && !z2) {
            t0.remove(t());
        }
        if (this.c != 0) {
            StringBuilder p = vu8.p("VoiceLive: dispose (", str, ") state=");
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
        fr3 fr3Var = this.Y;
        if (fr3Var != null) {
            fr3Var.c();
            this.Y = null;
        }
        m(true);
        if (z2) {
            if (this.Y == null) {
                g();
            }
            n1d n1dVar = new n1d();
            ArrayList arrayList = n1dVar.a;
            ArrayList arrayList2 = this.P;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                p1d p1dVar = (p1d) obj;
                p1d p1dVar2 = new p1d(p1dVar.a, p1dVar.b);
                p1dVar2.c = p1dVar.c;
                arrayList.add(p1dVar2);
            }
            ArrayList arrayList3 = this.Q;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                p1d p1dVar3 = (p1d) obj2;
                p1d p1dVar4 = new p1d(p1dVar3.a, p1dVar3.b);
                p1dVar4.c = p1dVar3.c;
                arrayList.add(p1dVar4);
            }
            n1dVar.b = this.S;
            n1dVar.c = this.T;
            n1dVar.d = this.U;
            n1dVar.e = this.j0;
            n1dVar.g = this.k0;
            n1dVar.f = this.l0;
            n1dVar.h = this.m0;
            n1dVar.i = this.q0;
            t0.put(t(), n1dVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.j0 != null ? ", styled / edited" : "");
            sb.append(")");
            zf4.b(sb.toString());
        }
        this.j0 = null;
        this.l0 = null;
        this.n0 = false;
        if (!z || (h1dVar2 = this.O) == null || !h1dVar2.Q) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (h1dVar = this.O) != null && h1dVar.Q) {
            h1dVar.Q = false;
            h1dVar.e0 = -1;
            h1dVar.invalidate();
        }
        bm.r(this.L);
        DictationAsr.t0(this.r0);
        bm.r(this.p0);
        bm.r(this.o0);
        if (jhf.a == this) {
            jhf.a = null;
        }
        fr3 fr3Var2 = this.f;
        if (fr3Var2 != null) {
            fr3Var2.c();
            this.f = null;
        }
        tp3 tp3Var = this.d;
        if (tp3Var != null) {
            tp3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (t1dVar = this.h) == null) {
            return;
        }
        t1dVar.m();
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
            bm.x1(n7Var);
        }
        bm.F2(n7Var);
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
        sb.append(obj instanceof vo3 ? ((vo3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        zf4.b(sb.toString());
        cVar.f(obj, str, new c24(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    public final o1d o(long j, long j2, String str) {
        String trim = str == null ? "" : str.trim();
        int[] iArr = null;
        if (trim.isEmpty() || trim.length() > 8192) {
            return null;
        }
        try {
            iArr = w(Math.max(0L, j), j2, trim);
        } catch (Exception e) {
            zf4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("VoiceLive: field: the voice goes with its text (");
        sb.append(trim.length());
        sb.append(" chars, ");
        sb.append(iArr == null ? 0 : iArr.length / 2);
        sb.append(" timestamps)");
        zf4.b(sb.toString());
        return new o1d(trim, iArr);
    }

    public final void p(int i, ByteBuffer byteBuffer) {
        tp3 tp3Var = this.d;
        swb swbVar = this.e;
        if (tp3Var == null || swbVar == null) {
            return;
        }
        this.E = (char) 48000;
        this.F = (byte) 2;
        this.y++;
        this.w += i;
        int c = swbVar.c(i, byteBuffer);
        if (swbVar.b <= 0) {
            if (this.G) {
                return;
            }
            this.G = true;
            zf4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) swbVar.g;
            if (c > 0) {
                synchronized (tp3Var.a) {
                    if (tp3Var.d) {
                        return;
                    }
                    tp3Var.a(c, bArr);
                    int i2 = c / 2;
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = i3 << 1;
                        double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                        tp3Var.h = (d * d) + tp3Var.h;
                    }
                    int i5 = tp3Var.i + i2;
                    tp3Var.i = i5;
                    if (i5 >= 1600) {
                        double sqrt = Math.sqrt(tp3Var.h / Math.max(1, i5));
                        tp3Var.h = 0.0d;
                        tp3Var.i = 0;
                        ar3 ar3Var = tp3Var.g;
                        if (ar3Var != null) {
                            ar3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    public final void q(fr3 fr3Var, String str, int i) {
        if (fr3Var != null && fr3Var == this.H) {
            y(fr3Var, str);
            return;
        }
        if (fr3Var == this.f || fr3Var == this.Y) {
            if (!this.N) {
                h(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                y(fr3Var, str);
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
                    sb.append(((p1d) b.get(i4)).a);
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
                arrayList.add(((p1d) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((p1d) b.get(i5)).a);
            }
            this.n = sb2.toString();
            h1d h1dVar = this.O;
            if (h1dVar != null) {
                h1dVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] j = j(b, this.T, this.U);
        boolean[] j2 = this.X ? j(b, this.V, this.W) : null;
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (j2 == null || !j2[i2] || !j[i2]) {
                arrayList2.add(((p1d) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = j[i2];
                if (!j[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((p1d) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        h1d h1dVar2 = this.O;
        if (h1dVar2 != null) {
            h1dVar2.E(arrayList2, Arrays.copyOf(zArr, i6), this.X);
        }
    }

    public final void s() {
        c cVar = this.b;
        oya oyaVar = cVar.a.b2;
        if (oyaVar == null) {
            return;
        }
        if (this.O == null) {
            this.O = new h1d(this.a, cVar.a.K4, new yja(this, oyaVar));
        }
        View a = cVar.a();
        if (this.O.getParent() != oyaVar) {
            bm.F2(this.O);
            int indexOfChild = (a == null || a.getParent() != oyaVar) ? -1 : oyaVar.indexOfChild(a);
            h1d h1dVar = this.O;
            if (indexOfChild >= 0) {
                oyaVar.addView(h1dVar, indexOfChild, n6f.c(-1.0f, -1));
            } else {
                oyaVar.addView(h1dVar, n6f.c(-1.0f, -1));
            }
        }
        this.O.L();
        this.O.setPaused(false);
        this.O.setListening(true);
        r();
        this.O.G();
        zf4.b("VoiceLive: field shown");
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
        String[] strArr = DictationAsr.Y() ? cq3.L0 : null;
        this.M = strArr;
        t1d t1dVar = this.h;
        if (t1dVar != null) {
            t1dVar.setDetected(strArr);
        }
        h1d h1dVar = this.O;
        if (h1dVar != null) {
            h1dVar.setDetected(this.M);
        }
        zob zobVar = new zob(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        fr3 fr3Var = new fr3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, zobVar);
        zobVar.b = fr3Var;
        this.f = fr3Var;
        fr3Var.B = this.d;
        fr3Var.o();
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
            if (b2 == 0 && pk7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                n1d n1dVar = (n1d) t0.get(t());
                if (n1dVar != null) {
                    l1d l1dVar = this.p0;
                    l1d l1dVar2 = this.a0;
                    float[] fArr = this.Z;
                    this.N = true;
                    ArrayList arrayList = this.P;
                    arrayList.clear();
                    ArrayList arrayList2 = n1dVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        p1d p1dVar = (p1d) obj;
                        p1d p1dVar2 = new p1d(p1dVar.a, p1dVar.b);
                        p1dVar2.c = p1dVar.c;
                        arrayList.add(p1dVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.Q.clear();
                    this.S = n1dVar.b;
                    this.j0 = n1dVar.e;
                    this.k0 = Math.min(n1dVar.g, arrayList.size());
                    this.l0 = n1dVar.f;
                    this.m0 = n1dVar.h;
                    this.q0 = n1dVar.i;
                    this.c = (byte) 4;
                    this.T = 0.0f;
                    this.U = 1.0f;
                    this.X = false;
                    Object[] objArr = (n1dVar.c > 0.001f || n1dVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.S > 0) {
                        float f2 = n1dVar.c;
                        this.T = f2;
                        float f3 = n1dVar.d;
                        this.U = f3;
                        boolean[] j4 = j(arrayList, f2, f3);
                        float f4 = this.T;
                        float f5 = this.S;
                        long j5 = (long) (f4 * f5);
                        long j6 = (long) (this.U * f5);
                        ArrayList arrayList3 = new ArrayList();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (j4[i2]) {
                                j2 = j6;
                            } else {
                                p1d p1dVar3 = (p1d) arrayList.get(i2);
                                j2 = j6;
                                long j7 = j3;
                                p1dVar3.b = Math.max(j7, p1dVar3.b - j5);
                                long j8 = p1dVar3.c;
                                if (j8 >= j7) {
                                    p1dVar3.c = Math.max(j7, j8 - j5);
                                }
                                arrayList3.add(p1dVar3);
                            }
                            i2++;
                            j6 = j2;
                            j3 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.S = Math.max(0L, j6 - j5);
                        this.T = 0.0f;
                        this.U = 1.0f;
                    } else if (objArr2 != false) {
                        this.T = fArr[0];
                        this.U = fArr[z3 ? 1 : 0];
                    }
                    zf4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.S + " ms)");
                    s();
                    h1d h1dVar = this.O;
                    if (h1dVar != null) {
                        h1dVar.setListening(false);
                        this.O.setPaused(z3);
                        this.O.setRevertShown(this.l0 != null);
                        h1d h1dVar2 = this.O;
                        yja yjaVar = h1dVar2.a;
                        h1dVar2.G();
                        h1dVar2.V = 1.0f;
                        boolean z4 = h1dVar2.S;
                        h1dVar2.W = z4 ? 1.0f : 0.0f;
                        h1dVar2.T0 = (z4 && yjaVar.k()) ? 1.0f : 0.0f;
                        yjaVar.getClass();
                        h1dVar2.U0 = pk7.e1().getBoolean("voice_field_save_text", true) ? 1.0f : 0.0f;
                        h1dVar2.a0 = 0.0f;
                        h1dVar2.E0 = -1.0f;
                        h1dVar2.invalidate();
                        this.O.setLanguage(this.q0);
                        c();
                    }
                    r();
                    bm.r(l1dVar2);
                    bm.h3(l1dVar2, 50L);
                    bm.r(l1dVar);
                    bm.h3(l1dVar, 250L);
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
                    l("draft gone", true);
                    return;
                }
                bm.r(this.a0);
                fr3 fr3Var = this.Y;
                if (fr3Var != null) {
                    this.Y = null;
                    fr3Var.c();
                    g();
                }
                g();
                float f6 = this.T;
                long j9 = this.S;
                float f7 = j9;
                long j10 = (long) (f6 * f7);
                float f8 = this.U;
                long j11 = (long) (f7 * f8);
                if (j9 <= 0 || (f6 <= 0.001f && f8 >= f)) {
                    this.R = j9;
                    zf4.b("VoiceLive: field: resumed at " + this.R + " ms");
                } else {
                    boolean[] j12 = j(this.P, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.P.size()) {
                        if (j12[i3]) {
                            j = j11;
                        } else {
                            p1d p1dVar4 = (p1d) this.P.get(i3);
                            j = j11;
                            p1dVar4.b = Math.max(0L, p1dVar4.b - j10);
                            long j13 = p1dVar4.c;
                            if (j13 >= 0) {
                                p1dVar4.c = Math.max(0L, j13 - j10);
                            }
                            arrayList4.add(p1dVar4);
                        }
                        i3++;
                        j11 = j;
                    }
                    long j14 = j11;
                    this.P.clear();
                    this.P.addAll(arrayList4);
                    this.R = Math.max(0L, j14 - j10);
                    StringBuilder o = vu8.o(j10, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j14);
                    o.append(" ms, ");
                    o.append(this.P.size());
                    o.append(" words kept");
                    zf4.b(o.toString());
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
                this.d = new tp3();
                this.e = new swb((byte) 1);
                jhf.a = this;
                this.c = (byte) 2;
                u();
                h1d h1dVar3 = this.O;
                if (h1dVar3 != null) {
                    h1dVar3.setPaused(false);
                    this.O.setListening(true);
                }
                c();
                DictationAsr.t0(this.r0);
                DictationAsr.p(this.r0);
                x();
                r();
                bm.r(this.p0);
                bm.h3(this.p0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!ihf.a()) {
                if (this.c != 0) {
                    l("unavailable", true);
                    return;
                }
                return;
            }
            if (!this.b.d()) {
                if (this.N && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.y().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        l1d l1dVar3 = this.a0;
                        this.c = (byte) 4;
                        bm.r(this.o0);
                        this.S = this.R + (this.d != null ? r2.c() / 32 : 0L);
                        if (jhf.a == this) {
                            jhf.a = null;
                        }
                        fr3 fr3Var2 = this.f;
                        if (fr3Var2 != null) {
                            this.Y = fr3Var2;
                            this.f = null;
                            tp3 tp3Var = this.d;
                            if (tp3Var != null) {
                                tp3Var.d();
                            }
                            this.Y.p();
                        } else {
                            g();
                        }
                        this.d = null;
                        this.e = null;
                        this.T = 0.0f;
                        this.U = 1.0f;
                        this.X = false;
                        zf4.b("VoiceLive: field: paused at " + this.S + " ms, " + (this.Q.size() + this.P.size()) + " words");
                        h1d h1dVar4 = this.O;
                        if (h1dVar4 != null) {
                            h1dVar4.setListening(false);
                            this.O.setPaused(true);
                        }
                        r();
                        bm.r(l1dVar3);
                        bm.h3(l1dVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    l("not recording", true);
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
                        swb swbVar = new swb((byte) 1);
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
                        int c = swbVar.c(19200, allocate);
                        byte[] bArr = (byte[]) swbVar.g;
                        double d = 0.0d;
                        int i8 = 0;
                        for (int i9 = xw7.d3; i9 < c / 2; i9++) {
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
                    zf4.b(sb.toString());
                }
                this.d = new tp3();
                this.e = new swb((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.E = (char) 0;
                this.F = (byte) 0;
                this.G = false;
                this.n = "";
                if (this.I != null) {
                    k(true);
                }
                this.N = pk7.e1().getBoolean("design_voice_live_field", true);
                this.P.clear();
                this.Q.clear();
                this.R = 0L;
                this.T = 0.0f;
                this.U = 1.0f;
                this.X = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                jhf.a = this;
                bm.r(this.p0);
                bm.h3(this.p0, 250L);
                zf4.b("VoiceLive: buffering: recorder tap on");
            } else {
                b = 2;
            }
            if (this.c == b5 && this.b.a.W0()) {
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
                zf4.b(sb3.toString());
                u();
                if (this.N) {
                    s();
                } else {
                    c cVar3 = this.b;
                    oya oyaVar = cVar3.a.b2;
                    if (oyaVar != null) {
                        if (this.h == null) {
                            this.h = new t1d(this.a, cVar3.a.K4, this);
                        }
                        View a = cVar3.a();
                        int indexOfChild = (a == null || a.getParent() != oyaVar) ? -1 : oyaVar.indexOfChild(a);
                        if (this.h.getParent() != oyaVar || (indexOfChild >= 0 && oyaVar.indexOfChild(this.h) != indexOfChild - 1)) {
                            bm.F2(this.h);
                            int indexOfChild2 = (a == null || a.getParent() != oyaVar) ? -1 : oyaVar.indexOfChild(a);
                            t1d t1dVar = this.h;
                            if (indexOfChild2 >= 0) {
                                oyaVar.addView(t1dVar, indexOfChild2, n6f.e(-1, -1, 80));
                            } else {
                                oyaVar.addView(t1dVar, n6f.e(-1, -1, 80));
                                zf4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                            }
                        }
                        t1d t1dVar2 = this.h;
                        ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                        int i11 = p0c.Je;
                        int i12 = ChatActivityEnterView.V7;
                        t1dVar2.setAccent(chatActivityEnterView2.J0(i11) | (-16777216));
                        t1d t1dVar3 = this.h;
                        TextPaint textPaint = t1dVar3.d;
                        TextPaint textPaint2 = t1dVar3.c;
                        int i13 = p0c.X5;
                        k0c k0cVar = t1dVar3.b;
                        t1dVar3.j0 = bm.B(p0c.u0(i13, k0cVar)) < 0.5f;
                        int u0 = p0c.u0(p0c.A6, k0cVar) | (-16777216);
                        t1dVar3.k0 = u0;
                        textPaint2.setColor(u0);
                        int i14 = t1dVar3.k0;
                        t1d.b2 = i14;
                        boolean z5 = t1dVar3.j0;
                        int i15 = t1dVar3.l0;
                        t1d.a2 = z5 ? fp2.f(0.12f, i15, -1) : fp2.f(0.32f, i15, i14);
                        t1d.c2 = bm.M(7.0f);
                        textPaint.setColor(p0c.p1(t1dVar3.j0 ? 0.42f : 0.36f, t1dVar3.k0));
                        t1dVar3.m0 = Build.VERSION.SDK_INT >= 31 && hqa.o() != 0;
                        t1dVar3.r = 0;
                        t1dVar3.s.setColor(t1dVar3.j0 ? 0 : 335544320);
                        t1dVar3.n0 = "";
                        t1dVar3.B1 = -1;
                        t1dVar3.o0 = null;
                        t1dVar3.r0.clear();
                        t1dVar3.X0 = true;
                        t1dVar3.G0 = 0.0f;
                        t1dVar3.F0 = 0.0f;
                        t1dVar3.H0 = 0.0f;
                        t1dVar3.I0 = 0.0f;
                        t1dVar3.K0 = -1.0f;
                        t1dVar3.J0 = -1.0f;
                        t1dVar3.M0 = -1.0f;
                        t1dVar3.O0 = false;
                        t1dVar3.setStyleIcon(null);
                        t1dVar3.P0 = false;
                        t1dVar3.S0 = false;
                        t1dVar3.A1 = null;
                        t1dVar3.S1 = false;
                        t1dVar3.C1 = false;
                        t1dVar3.G1 = null;
                        t1dVar3.H1.clear();
                        textPaint2.setShader(null);
                        t1dVar3.V0 = 0L;
                        t1dVar3.W0 = 0.0f;
                        t1dVar3.D0 = true;
                        t1dVar3.a1 = 0.0f;
                        t1dVar3.b1 = 0.0f;
                        t1dVar3.c1 = true;
                        t1dVar3.d1 = 1.0f;
                        t1dVar3.e1 = 0.0f;
                        t1dVar3.o1 = -1;
                        Arrays.fill(t1dVar3.p1, 0.0f);
                        t1dVar3.Q = null;
                        t1dVar3.R = 0.0f;
                        t1dVar3.S = 0.0f;
                        t1dVar3.b0 = false;
                        t1dVar3.T.setEmpty();
                        t1dVar3.N = null;
                        oy oyVar = t1dVar3.O;
                        if (oyVar == null) {
                            oyVar = new oy(t1dVar3, textPaint.getTextSize());
                            t1dVar3.O = oyVar;
                        }
                        oyVar.i(t1dVar3.L, false);
                        t1dVar3.s0 = true;
                        t1dVar3.u0 = SystemClock.uptimeMillis();
                        t1dVar3.w0 = 0L;
                        t1dVar3.i0 = 0L;
                        t1dVar3.setVisibility(0);
                        t1dVar3.invalidate();
                        zf4.b("VoiceLive: overlay shown at index " + oyaVar.indexOfChild(this.h) + "/" + oyaVar.getChildCount());
                    }
                }
                t1d t1dVar4 = this.h;
                if (t1dVar4 != null) {
                    t1dVar4.setDetected(this.M);
                }
                h1d h1dVar5 = this.O;
                if (h1dVar5 != null) {
                    h1dVar5.setDetected(this.M);
                }
                h1d h1dVar6 = this.O;
                if (h1dVar6 != null && this.N && (str = this.q0) != null) {
                    h1dVar6.setLanguage(str);
                }
                c();
                DictationAsr.t0(this.r0);
                DictationAsr.p(this.r0);
                x();
                bm.h3(this.o0, 1500L);
            }
        }
    }

    public final int[] w(long j, long j2, String str) {
        ArrayList b = b();
        boolean[] j3 = j(b, this.T, this.U);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j4 = 0;
        for (int i = 0; i < b.size(); i++) {
            p1d p1dVar = (p1d) b.get(i);
            long j5 = p1dVar.c;
            if (j5 < 0) {
                j5 = Math.max(j4, p1dVar.b - 900);
            }
            j4 = p1dVar.b;
            if (!j3[i]) {
                arrayList.add(A(p1dVar.a));
                arrayList2.add(Long.valueOf(j5));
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
        long j6 = -1;
        for (int i10 = 0; i10 < size; i10++) {
            int i11 = iArr[i10];
            if (i11 >= 0) {
                long longValue = ((Long) arrayList2.get(i11)).longValue() - j;
                if (j2 > j) {
                    longValue = Math.min(longValue, j2 - j);
                }
                long max = Math.max(0L, longValue);
                if (max >= j6) {
                    arrayList5.add((Integer) arrayList4.get(i10));
                    arrayList5.add(Integer.valueOf((int) max));
                    j6 = max;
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
        String a0 = DictationAsr.h0(new long[2]) ? wi6.a0(null, null, 2131744807, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        t1d t1dVar = this.h;
        if (t1dVar != null) {
            t1dVar.setPlaceholder(a0);
        }
        h1d h1dVar = this.O;
        if (h1dVar == null || !this.N) {
            return;
        }
        h1dVar.setPlaceholder(a0);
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
    public final void y(fr3 fr3Var, String str) {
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
        rp3 rp3Var = fr3Var.o;
        int i6 = rp3Var != null ? rp3Var.q : -1;
        if (i6 < 0) {
            tp3 tp3Var = this.d;
            if (tp3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.R;
                min = Math.min(this.Q.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((p1d) this.Q.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.P.isEmpty();
                    long j5 = this.R;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((p1d) o40.h(1, this.P)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.Q.size() > i5) {
                    ho4.v(1, this.Q);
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
                            ((p1d) this.Q.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.Q.add(new p1d(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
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
                rp3 rp3Var2 = fr3Var.o;
                iArr = rp3Var2 == null ? rp3Var2.g : null;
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
                            p1d p1dVar = (p1d) this.Q.get(i13);
                            long j9 = this.R;
                            p1dVar.b = j7 + j9;
                            j2 = j6;
                            p1dVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = tp3Var.c();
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
        rp3 rp3Var22 = fr3Var.o;
        if (rp3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // er3
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
