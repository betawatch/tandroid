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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class sof implements qr3 {
    public static boolean v0;
    public static final HashMap w0 = new HashMap();
    public volatile char H;
    public volatile byte I;
    public volatile boolean J;
    public rr3 K;
    public ng2 L;
    public final jof M;
    public String N;
    public final mof O;
    public String[] P;
    public boolean Q;
    public iof R;
    public long U;
    public long V;
    public final Context a;
    public boolean a0;
    public final c b;
    public rr3 b0;
    public eq3 d;
    public final mof d0;
    public aie e;
    public l7 e0;
    public rr3 f;
    public int f0;
    public int g0;
    public vof h;
    public float h0;
    public int j0;
    public String m0;
    public int n0;
    public String o0;
    public boolean p0;
    public boolean q0;
    public long r;
    public final jof r0;
    public long s;
    public final mof s0;
    public String t0;
    public final jof u0;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public byte c = 0;
    public String n = "";
    public final ArrayList S = new ArrayList();
    public final ArrayList T = new ArrayList();
    public float W = 0.0f;
    public float X = 1.0f;
    public float Y = 0.0f;
    public float Z = 1.0f;
    public final float[] c0 = new float[3];
    public String i0 = "";
    public final int[] k0 = new int[2];
    public final int[] l0 = new int[2];

    public sof(Context context, c cVar) {
        byte b = 0;
        this.M = new jof(this, b);
        this.O = new mof(this, b);
        byte b2 = 1;
        this.d0 = new mof(this, b2);
        byte b3 = 2;
        this.r0 = new jof(this, b2);
        this.s0 = new mof(this, b3);
        this.u0 = new jof(this, b3);
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList x(String[] strArr, boolean z, ubf ubfVar) {
        ubf ubfVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            yp3 j0 = DictationAsr.j0(str);
            String[] d = j0 != null ? j0.d(str) : new String[0];
            if (d.length < 2) {
                arrayList.add(null);
                ubfVar2 = ubfVar;
            } else {
                String M0 = DictationAsr.M0(j0, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < d.length; i4++) {
                    arrayList2.add(nq3.S(d[i4]));
                    if (!z && DictationAsr.Q(str) && d[i4].equals(M0)) {
                        i3 = i4;
                    }
                }
                ubfVar2 = ubfVar;
                arrayList.add(new oof(nq3.T(M0), arrayList2, i3, new wq2((Object) str, (Object) d, (Object) ubfVar2, i2, (byte) 13)));
            }
            ubfVar = ubfVar2;
            i = i2;
        }
        return arrayList;
    }

    public static String y(String str) {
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

    @Override // qr3
    public final void C(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            vof vofVar = this.h;
            if (vofVar != null) {
                vofVar.t(i, str);
            }
        }
    }

    @Override // qr3
    public final void I(String str) {
        String M = str == null ? null : nq3.M(str);
        vof vofVar = this.h;
        if (vofVar != null && this.c == 2) {
            vofVar.setLanguage(M);
        }
        iof iofVar = this.R;
        if (iofVar != null && this.Q && this.c == 2) {
            this.t0 = M;
            iofVar.setLanguage(M);
        }
    }

    public final ArrayList a() {
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        ArrayList arrayList2 = this.T;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    public final void b() {
        String G0 = DictationAsr.G0();
        if (G0 != null) {
            String M = nq3.M(G0);
            vof vofVar = this.h;
            if (vofVar != null) {
                vofVar.setLanguage(M);
            }
            iof iofVar = this.R;
            if (iofVar == null || !this.Q) {
                return;
            }
            this.t0 = M;
            iofVar.setLanguage(M);
        }
    }

    public final void c() {
        ArrayList arrayList = this.S;
        ArrayList arrayList2 = this.T;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    public final boolean[] d(ArrayList arrayList, float f, float f2) {
        boolean[] zArr = new boolean[arrayList.size()];
        if (this.c == 4) {
            long j = this.V;
            if (j > 0 && (f > 0.001f || f2 < 0.999f)) {
                float f3 = j;
                long j2 = (long) (f * f3);
                long j3 = (long) (f2 * f3);
                int i = 0;
                long j4 = 0;
                while (i < arrayList.size()) {
                    long j5 = ((rof) arrayList.get(i)).b;
                    long max = ((((rof) arrayList.get(i)).c >= 0 ? ((rof) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    public final void e(boolean z) {
        nm.r(this.M);
        ng2 ng2Var = this.L;
        rr3 rr3Var = this.K;
        this.L = null;
        this.K = null;
        if (ng2Var == null) {
            return;
        }
        if (z && rr3Var != null) {
            ug4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            rr3Var.c();
        }
        c();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rof rofVar = (rof) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(rofVar.a);
        }
        ng2Var.a(m(0L, -1L, sb.toString()));
    }

    public final void f(String str, boolean z) {
        vof vofVar;
        iof iofVar;
        iof iofVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.R == null) {
            return;
        }
        boolean z2 = this.Q && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.Q && this.c != 0 && !z2) {
            w0.remove(r());
        }
        if (this.c != 0) {
            StringBuilder p = nu8.p("VoiceLive: dispose (", str, ") state=");
            byte b2 = this.c;
            p.append(b2 == 2 ? "live" : b2 == 3 ? "review" : b2 == 4 ? "paused" : "buffering");
            p.append(" chars=");
            p.append(this.n.length());
            p.append(" chunks=");
            h50.q(this.y, p);
        }
        this.c = (byte) 0;
        this.N = null;
        nm.r(this.d0);
        rr3 rr3Var = this.b0;
        if (rr3Var != null) {
            rr3Var.c();
            this.b0 = null;
        }
        h(true);
        if (z2) {
            if (this.b0 == null) {
                c();
            }
            pof pofVar = new pof();
            ArrayList arrayList = pofVar.a;
            ArrayList arrayList2 = this.S;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                rof rofVar = (rof) obj;
                rof rofVar2 = new rof(rofVar.a, rofVar.b);
                rofVar2.c = rofVar.c;
                arrayList.add(rofVar2);
            }
            ArrayList arrayList3 = this.T;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                rof rofVar3 = (rof) obj2;
                rof rofVar4 = new rof(rofVar3.a, rofVar3.b);
                rofVar4.c = rofVar3.c;
                arrayList.add(rofVar4);
            }
            pofVar.b = this.V;
            pofVar.c = this.W;
            pofVar.d = this.X;
            pofVar.e = this.m0;
            pofVar.g = this.n0;
            pofVar.f = this.o0;
            pofVar.h = this.p0;
            pofVar.i = this.t0;
            w0.put(r(), pofVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.m0 != null ? ", styled / edited" : "");
            sb.append(")");
            ug4.b(sb.toString());
        }
        this.m0 = null;
        this.o0 = null;
        this.q0 = false;
        if (!z || (iofVar2 = this.R) == null || !iofVar2.T) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (iofVar = this.R) != null && iofVar.T) {
            iofVar.T = false;
            iofVar.h0 = -1;
            iofVar.invalidate();
        }
        nm.r(this.O);
        DictationAsr.t0(this.u0);
        nm.r(this.s0);
        nm.r(this.r0);
        if (p5i.a == this) {
            p5i.a = null;
        }
        rr3 rr3Var2 = this.f;
        if (rr3Var2 != null) {
            rr3Var2.c();
            this.f = null;
        }
        eq3 eq3Var = this.d;
        if (eq3Var != null) {
            eq3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (vofVar = this.h) == null) {
            return;
        }
        vofVar.m();
    }

    @Override // qr3
    public final void g(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = nu8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            ug4.b(p.toString());
            this.f = null;
            if (p5i.a == this) {
                p5i.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            vof vofVar = this.h;
            if (isEmpty) {
                if (vofVar != null) {
                    vofVar.m();
                }
            } else if (vofVar != null) {
                vofVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    public final void h(boolean z) {
        l7 l7Var = this.e0;
        if (l7Var == null) {
            return;
        }
        this.e0 = null;
        String obj = l7Var.getText() == null ? this.n : l7Var.getText().toString();
        this.n = obj;
        this.m0 = obj.trim();
        this.n0 = a().size();
        if (z && this.R != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.R.E(arrayList, null, false);
        }
        if (l7Var.hasFocus()) {
            nm.x1(l7Var);
        }
        nm.F2(l7Var);
    }

    public final void j(Object obj) {
        if (obj == null || this.q0 || this.R == null) {
            return;
        }
        if (this.e0 != null) {
            h(false);
        }
        String str = this.o0;
        if (str == null) {
            str = this.n.trim();
            this.o0 = str;
            this.p0 = this.m0 != null;
        }
        if (str.isEmpty()) {
            return;
        }
        this.q0 = true;
        this.R.setBusy(true);
        StringBuilder sb = new StringBuilder("VoiceLive: field: style ");
        c cVar = this.b;
        cVar.getClass();
        sb.append(obj instanceof hp3 ? ((hp3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        ug4.b(sb.toString());
        cVar.f(obj, str, new w24(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    @Override // qr3
    public final void k(float f) {
        if (this.c == 2) {
            if (this.Q) {
                iof iofVar = this.R;
                if (iofVar != null) {
                    iofVar.setLevel(f);
                    return;
                }
                return;
            }
            vof vofVar = this.h;
            if (vofVar != null) {
                vofVar.setLevel(f);
            }
        }
    }

    @Override // qr3
    public final void l(String str) {
        C(-1, str);
    }

    public final qof m(long j, long j2, String str) {
        String trim = str == null ? "" : str.trim();
        int[] iArr = null;
        if (trim.isEmpty() || trim.length() > 8192) {
            return null;
        }
        try {
            iArr = u(Math.max(0L, j), j2, trim);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("VoiceLive: field: the voice goes with its text (");
        sb.append(trim.length());
        sb.append(" chars, ");
        sb.append(iArr == null ? 0 : iArr.length / 2);
        sb.append(" timestamps)");
        ug4.b(sb.toString());
        return new qof(trim, iArr);
    }

    public final void n(int i, ByteBuffer byteBuffer) {
        eq3 eq3Var = this.d;
        aie aieVar = this.e;
        if (eq3Var == null || aieVar == null) {
            return;
        }
        this.H = (char) 48000;
        this.I = (byte) 2;
        this.y++;
        this.w += i;
        int c = aieVar.c(i, byteBuffer);
        if (aieVar.b <= 0) {
            if (this.J) {
                return;
            }
            this.J = true;
            ug4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) aieVar.g;
            if (c > 0) {
                synchronized (eq3Var.a) {
                    if (eq3Var.d) {
                        return;
                    }
                    eq3Var.a(c, bArr);
                    int i2 = c / 2;
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = i3 << 1;
                        double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                        eq3Var.h = (d * d) + eq3Var.h;
                    }
                    int i5 = eq3Var.i + i2;
                    eq3Var.i = i5;
                    if (i5 >= 1600) {
                        double sqrt = Math.sqrt(eq3Var.h / Math.max(1, i5));
                        eq3Var.h = 0.0d;
                        eq3Var.i = 0;
                        mr3 mr3Var = eq3Var.g;
                        if (mr3Var != null) {
                            mr3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    public final void o(rr3 rr3Var, String str, int i) {
        if (rr3Var != null && rr3Var == this.K) {
            w(rr3Var, str);
            return;
        }
        if (rr3Var == this.f || rr3Var == this.b0) {
            if (!this.Q) {
                C(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                w(rr3Var, str);
                p();
            }
        }
    }

    public final void p() {
        String str;
        int i;
        ArrayList a = a();
        l7 l7Var = this.e0;
        int i2 = 0;
        if (l7Var != null) {
            Editable text = l7Var.getText();
            if (text != null) {
                int i3 = this.g0;
                if (i3 < 0 || this.i0.length() + i3 != text.length() || !text.toString().substring(this.g0).equals(this.i0)) {
                    this.f0 = Math.min(this.j0, a.size());
                    this.g0 = text.length();
                    this.i0 = "";
                }
                if (this.f0 > a.size()) {
                    this.f0 = a.size();
                }
                this.j0 = a.size();
                StringBuilder sb = new StringBuilder();
                for (int i4 = this.f0; i4 < a.size(); i4++) {
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(((rof) a.get(i4)).a);
                }
                if (sb.length() == 0 && this.i0.isEmpty()) {
                    return;
                }
                if (sb.length() > 0 && (i = this.g0) > 0 && !Character.isWhitespace(text.charAt(i - 1))) {
                    i2 = 1;
                }
                if (sb.length() != 0) {
                    str = (i2 != 0 ? " " : "") + ((Object) sb);
                }
                if (str.equals(this.i0)) {
                    return;
                }
                text.replace(this.g0, text.length(), str);
                this.i0 = str;
                return;
            }
            return;
        }
        if (this.m0 != null) {
            if (this.n0 > a.size()) {
                this.n0 = a.size();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.m0);
            StringBuilder sb2 = new StringBuilder(this.m0);
            for (int i5 = this.n0; i5 < a.size(); i5++) {
                arrayList.add(((rof) a.get(i5)).a);
                sb2.append(' ');
                sb2.append(((rof) a.get(i5)).a);
            }
            this.n = sb2.toString();
            iof iofVar = this.R;
            if (iofVar != null) {
                iofVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] d = d(a, this.W, this.X);
        boolean[] d2 = this.a0 ? d(a, this.Y, this.Z) : null;
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(a.size());
        boolean[] zArr = new boolean[a.size()];
        int i6 = 0;
        while (i2 < a.size()) {
            if (d2 == null || !d2[i2] || !d[i2]) {
                arrayList2.add(((rof) a.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = d[i2];
                if (!d[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((rof) a.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        iof iofVar2 = this.R;
        if (iofVar2 != null) {
            iofVar2.E(arrayList2, Arrays.copyOf(zArr, i6), this.a0);
        }
    }

    public final void q() {
        c cVar = this.b;
        uwa uwaVar = cVar.a.e2;
        if (uwaVar == null) {
            return;
        }
        if (this.R == null) {
            this.R = new iof(this.a, cVar.a.N4, new zia(this, uwaVar));
        }
        View a = cVar.a();
        if (this.R.getParent() != uwaVar) {
            nm.F2(this.R);
            int indexOfChild = (a == null || a.getParent() != uwaVar) ? -1 : uwaVar.indexOfChild(a);
            iof iofVar = this.R;
            if (indexOfChild >= 0) {
                uwaVar.addView(iofVar, indexOfChild, euh.c(-1.0f, -1));
            } else {
                uwaVar.addView(iofVar, euh.c(-1.0f, -1));
            }
        }
        this.R.L();
        this.R.setPaused(false);
        this.R.setListening(true);
        p();
        this.R.G();
        ug4.b("VoiceLive: field shown");
    }

    public final String r() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.U);
        sb.append(":");
        sb.append(cVar.a.I3);
        return sb.toString();
    }

    public final void s() {
        String[] strArr = DictationAsr.Y() ? nq3.O0 : null;
        this.P = strArr;
        vof vofVar = this.h;
        if (vofVar != null) {
            vofVar.setDetected(strArr);
        }
        iof iofVar = this.R;
        if (iofVar != null) {
            iofVar.setDetected(this.P);
        }
        uk9 uk9Var = new uk9(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        rr3 rr3Var = new rr3(this.a, chatActivityEnterView.U, chatActivityEnterView.I3, false, uk9Var);
        uk9Var.b = rr3Var;
        this.f = rr3Var;
        rr3Var.B = this.d;
        rr3Var.o();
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
            if (b2 == 0 && mk7.g1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                pof pofVar = (pof) w0.get(r());
                if (pofVar != null) {
                    mof mofVar = this.s0;
                    mof mofVar2 = this.d0;
                    float[] fArr = this.c0;
                    this.Q = true;
                    ArrayList arrayList = this.S;
                    arrayList.clear();
                    ArrayList arrayList2 = pofVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        rof rofVar = (rof) obj;
                        rof rofVar2 = new rof(rofVar.a, rofVar.b);
                        rofVar2.c = rofVar.c;
                        arrayList.add(rofVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.T.clear();
                    this.V = pofVar.b;
                    this.m0 = pofVar.e;
                    this.n0 = Math.min(pofVar.g, arrayList.size());
                    this.o0 = pofVar.f;
                    this.p0 = pofVar.h;
                    this.t0 = pofVar.i;
                    this.c = (byte) 4;
                    this.W = 0.0f;
                    this.X = 1.0f;
                    this.a0 = false;
                    Object[] objArr = (pofVar.c > 0.001f || pofVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.V > 0) {
                        float f2 = pofVar.c;
                        this.W = f2;
                        float f3 = pofVar.d;
                        this.X = f3;
                        boolean[] d = d(arrayList, f2, f3);
                        float f4 = this.W;
                        float f5 = this.V;
                        long j4 = (long) (f4 * f5);
                        long j5 = (long) (this.X * f5);
                        ArrayList arrayList3 = new ArrayList();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (d[i2]) {
                                j2 = j5;
                            } else {
                                rof rofVar3 = (rof) arrayList.get(i2);
                                j2 = j5;
                                long j6 = j3;
                                rofVar3.b = Math.max(j6, rofVar3.b - j4);
                                long j7 = rofVar3.c;
                                if (j7 >= j6) {
                                    rofVar3.c = Math.max(j6, j7 - j4);
                                }
                                arrayList3.add(rofVar3);
                            }
                            i2++;
                            j5 = j2;
                            j3 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.V = Math.max(0L, j5 - j4);
                        this.W = 0.0f;
                        this.X = 1.0f;
                    } else if (objArr2 != false) {
                        this.W = fArr[0];
                        this.X = fArr[z3 ? 1 : 0];
                    }
                    ug4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.V + " ms)");
                    q();
                    iof iofVar = this.R;
                    if (iofVar != null) {
                        iofVar.setListening(false);
                        this.R.setPaused(z3);
                        this.R.setRevertShown(this.o0 != null);
                        iof iofVar2 = this.R;
                        zia ziaVar = iofVar2.a;
                        iofVar2.G();
                        iofVar2.b0 = 1.0f;
                        boolean z4 = iofVar2.V;
                        iofVar2.c0 = z4 ? 1.0f : 0.0f;
                        iofVar2.W0 = (z4 && ziaVar.i()) ? 1.0f : 0.0f;
                        ziaVar.getClass();
                        iofVar2.X0 = mk7.g1().getBoolean("voice_field_save_text", true) ? 1.0f : 0.0f;
                        iofVar2.d0 = 0.0f;
                        iofVar2.H0 = -1.0f;
                        iofVar2.invalidate();
                        this.R.setLanguage(this.t0);
                        b();
                    }
                    p();
                    nm.r(mofVar2);
                    nm.i3(mofVar2, 50L);
                    nm.r(mofVar);
                    nm.i3(mofVar, 250L);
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
                    f("draft gone", true);
                    return;
                }
                nm.r(this.d0);
                rr3 rr3Var = this.b0;
                if (rr3Var != null) {
                    this.b0 = null;
                    rr3Var.c();
                    c();
                }
                c();
                float f6 = this.W;
                long j8 = this.V;
                float f7 = j8;
                long j9 = (long) (f6 * f7);
                float f8 = this.X;
                long j10 = (long) (f7 * f8);
                if (j8 <= 0 || (f6 <= 0.001f && f8 >= f)) {
                    this.U = j8;
                    ug4.b("VoiceLive: field: resumed at " + this.U + " ms");
                } else {
                    boolean[] d2 = d(this.S, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.S.size()) {
                        if (d2[i3]) {
                            j = j10;
                        } else {
                            rof rofVar4 = (rof) this.S.get(i3);
                            j = j10;
                            rofVar4.b = Math.max(0L, rofVar4.b - j9);
                            long j11 = rofVar4.c;
                            if (j11 >= 0) {
                                rofVar4.c = Math.max(0L, j11 - j9);
                            }
                            arrayList4.add(rofVar4);
                        }
                        i3++;
                        j10 = j;
                    }
                    long j12 = j10;
                    this.S.clear();
                    this.S.addAll(arrayList4);
                    this.U = Math.max(0L, j12 - j9);
                    StringBuilder o = nu8.o(j9, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j12);
                    o.append(" ms, ");
                    o.append(this.S.size());
                    o.append(" words kept");
                    ug4.b(o.toString());
                }
                this.W = 0.0f;
                this.X = 1.0f;
                this.a0 = false;
                if (this.m0 != null) {
                    this.n0 = this.S.size();
                }
                if (this.e0 != null) {
                    int size2 = this.S.size();
                    this.j0 = size2;
                    this.f0 = size2;
                    this.g0 = this.e0.length();
                    this.i0 = "";
                }
                this.d = new eq3();
                this.e = new aie((byte) 1);
                p5i.a = this;
                this.c = (byte) 2;
                s();
                iof iofVar3 = this.R;
                if (iofVar3 != null) {
                    iofVar3.setPaused(false);
                    this.R.setListening(true);
                }
                b();
                DictationAsr.t0(this.u0);
                DictationAsr.p(this.u0);
                v();
                p();
                nm.r(this.s0);
                nm.i3(this.s0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!n5i.a()) {
                if (this.c != 0) {
                    f("unavailable", true);
                    return;
                }
                return;
            }
            if (!this.b.d()) {
                if (this.Q && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.x().J() || cVar2.a.T3 != null) && this.b.c()) {
                        mof mofVar3 = this.d0;
                        this.c = (byte) 4;
                        nm.r(this.r0);
                        this.V = this.U + (this.d != null ? r2.c() / 32 : 0L);
                        if (p5i.a == this) {
                            p5i.a = null;
                        }
                        rr3 rr3Var2 = this.f;
                        if (rr3Var2 != null) {
                            this.b0 = rr3Var2;
                            this.f = null;
                            eq3 eq3Var = this.d;
                            if (eq3Var != null) {
                                eq3Var.d();
                            }
                            this.b0.p();
                        } else {
                            c();
                        }
                        this.d = null;
                        this.e = null;
                        this.W = 0.0f;
                        this.X = 1.0f;
                        this.a0 = false;
                        ug4.b("VoiceLive: field: paused at " + this.V + " ms, " + (this.T.size() + this.S.size()) + " words");
                        iof iofVar4 = this.R;
                        if (iofVar4 != null) {
                            iofVar4.setListening(false);
                            this.R.setPaused(true);
                        }
                        p();
                        nm.r(mofVar3);
                        nm.i3(mofVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    f("not recording", true);
                    return;
                }
                return;
            }
            byte b5 = 1;
            if (this.c == 0) {
                if (v0) {
                    b = 2;
                } else {
                    v0 = true;
                    StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                    StringBuilder sb2 = new StringBuilder();
                    int[] iArr = {1000, 12000};
                    int i4 = 0;
                    while (i4 < b4) {
                        int i5 = iArr[i4];
                        aie aieVar = new aie((byte) 1);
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
                        int c = aieVar.c(19200, allocate);
                        byte[] bArr = (byte[]) aieVar.g;
                        double d3 = 0.0d;
                        int i8 = 0;
                        for (int i9 = ex7.d3; i9 < c / 2; i9++) {
                            int i10 = i9 << 1;
                            double d4 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                            d3 += d4 * d4;
                            i8++;
                        }
                        double log10 = Math.log10(Math.max(1.0E-9d, Math.sqrt(d3 / Math.max(1, i8)) / 11313.708498984759d)) * 20.0d;
                        sb2.append(i5);
                        sb2.append("Hz=");
                        sb2.append(String.format(Locale.US, "%.1f", Double.valueOf(log10)));
                        sb2.append("dB ");
                        i4++;
                        b4 = b7;
                    }
                    b = b4;
                    sb.append(sb2.toString().trim());
                    ug4.b(sb.toString());
                }
                this.d = new eq3();
                this.e = new aie((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.H = (char) 0;
                this.I = (byte) 0;
                this.J = false;
                this.n = "";
                if (this.L != null) {
                    e(true);
                }
                this.Q = mk7.g1().getBoolean("design_voice_live_field", true);
                this.S.clear();
                this.T.clear();
                this.U = 0L;
                this.W = 0.0f;
                this.X = 1.0f;
                this.a0 = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                p5i.a = this;
                nm.r(this.s0);
                nm.i3(this.s0, 250L);
                ug4.b("VoiceLive: buffering: recorder tap on");
            } else {
                b = 2;
            }
            if (this.c == b5) {
                ChatActivityEnterView chatActivityEnterView2 = this.b.a;
                if (chatActivityEnterView2.b1() || (chatActivityEnterView2.x3 && chatActivityEnterView2.V0())) {
                    this.c = b;
                    this.t0 = null;
                    this.s = SystemClock.elapsedRealtime();
                    StringBuilder sb3 = new StringBuilder("VoiceLive: locked → live: buffered ");
                    sb3.append((this.d.c() * 1000) / 32000);
                    sb3.append(" ms, chunks=");
                    sb3.append(this.y);
                    sb3.append(" rate=");
                    sb3.append((int) this.H);
                    sb3.append(" source=");
                    sb3.append(this.I == 2 ? "AudioRecorderV2" : "none");
                    sb3.append(" (");
                    sb3.append(this.s - this.r);
                    sb3.append(" ms since start)");
                    ug4.b(sb3.toString());
                    s();
                    if (this.Q) {
                        q();
                    } else {
                        c cVar3 = this.b;
                        uwa uwaVar = cVar3.a.e2;
                        if (uwaVar != null) {
                            if (this.h == null) {
                                this.h = new vof(this.a, cVar3.a.N4, this);
                            }
                            View a = cVar3.a();
                            int indexOfChild = (a == null || a.getParent() != uwaVar) ? -1 : uwaVar.indexOfChild(a);
                            if (this.h.getParent() != uwaVar || (indexOfChild >= 0 && uwaVar.indexOfChild(this.h) != indexOfChild - 1)) {
                                nm.F2(this.h);
                                int indexOfChild2 = (a == null || a.getParent() != uwaVar) ? -1 : uwaVar.indexOfChild(a);
                                vof vofVar = this.h;
                                if (indexOfChild2 >= 0) {
                                    uwaVar.addView(vofVar, indexOfChild2, euh.e(-1, -1, 80));
                                } else {
                                    uwaVar.addView(vofVar, euh.e(-1, -1, 80));
                                    ug4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            vof vofVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            int i11 = yle.Je;
                            float f9 = ChatActivityEnterView.s9;
                            vofVar2.setAccent(chatActivityEnterView3.M0(i11) | (-16777216));
                            vof vofVar3 = this.h;
                            TextPaint textPaint = vofVar3.d;
                            TextPaint textPaint2 = vofVar3.c;
                            int i12 = yle.X5;
                            ule uleVar = vofVar3.b;
                            vofVar3.m0 = nm.B(yle.u0(i12, uleVar)) < 0.5f;
                            int u0 = yle.u0(yle.A6, uleVar) | (-16777216);
                            vofVar3.n0 = u0;
                            textPaint2.setColor(u0);
                            int i13 = vofVar3.n0;
                            vof.e2 = i13;
                            boolean z5 = vofVar3.m0;
                            int i14 = vofVar3.o0;
                            vof.d2 = z5 ? so2.f(0.12f, i14, -1) : so2.f(0.32f, i14, i13);
                            vof.f2 = nm.M(7.0f);
                            textPaint.setColor(yle.q1(vofVar3.m0 ? 0.42f : 0.36f, vofVar3.n0));
                            vofVar3.p0 = Build.VERSION.SDK_INT >= 31 && apa.o() != 0;
                            vofVar3.r = 0;
                            vofVar3.s.setColor(vofVar3.m0 ? 0 : 335544320);
                            vofVar3.q0 = "";
                            vofVar3.E1 = -1;
                            vofVar3.r0 = null;
                            vofVar3.u0.clear();
                            vofVar3.a1 = true;
                            vofVar3.J0 = 0.0f;
                            vofVar3.I0 = 0.0f;
                            vofVar3.K0 = 0.0f;
                            vofVar3.L0 = 0.0f;
                            vofVar3.N0 = -1.0f;
                            vofVar3.M0 = -1.0f;
                            vofVar3.P0 = -1.0f;
                            vofVar3.R0 = false;
                            vofVar3.setStyleIcon(null);
                            vofVar3.S0 = false;
                            vofVar3.V0 = false;
                            vofVar3.D1 = null;
                            vofVar3.V1 = false;
                            vofVar3.F1 = false;
                            vofVar3.J1 = null;
                            vofVar3.K1.clear();
                            textPaint2.setShader(null);
                            vofVar3.Y0 = 0L;
                            vofVar3.Z0 = 0.0f;
                            vofVar3.G0 = true;
                            vofVar3.d1 = 0.0f;
                            vofVar3.e1 = 0.0f;
                            vofVar3.f1 = true;
                            vofVar3.g1 = 1.0f;
                            vofVar3.h1 = 0.0f;
                            vofVar3.r1 = -1;
                            Arrays.fill(vofVar3.s1, 0.0f);
                            vofVar3.T = null;
                            vofVar3.U = 0.0f;
                            vofVar3.V = 0.0f;
                            vofVar3.e0 = false;
                            vofVar3.W.setEmpty();
                            vofVar3.Q = null;
                            cz czVar = vofVar3.R;
                            if (czVar == null) {
                                czVar = new cz(vofVar3, textPaint.getTextSize());
                                vofVar3.R = czVar;
                            }
                            czVar.i(vofVar3.O, false);
                            vofVar3.v0 = true;
                            vofVar3.x0 = SystemClock.uptimeMillis();
                            vofVar3.z0 = 0L;
                            vofVar3.l0 = 0L;
                            vofVar3.setVisibility(0);
                            vofVar3.invalidate();
                            ug4.b("VoiceLive: overlay shown at index " + uwaVar.indexOfChild(this.h) + "/" + uwaVar.getChildCount());
                        }
                    }
                    vof vofVar4 = this.h;
                    if (vofVar4 != null) {
                        vofVar4.setDetected(this.P);
                    }
                    iof iofVar5 = this.R;
                    if (iofVar5 != null) {
                        iofVar5.setDetected(this.P);
                    }
                    iof iofVar6 = this.R;
                    if (iofVar6 != null && this.Q && (str = this.t0) != null) {
                        iofVar6.setLanguage(str);
                    }
                    b();
                    DictationAsr.t0(this.u0);
                    DictationAsr.p(this.u0);
                    v();
                    nm.i3(this.r0, 1500L);
                }
            }
        }
    }

    public final int[] u(long j, long j2, String str) {
        ArrayList a = a();
        boolean[] d = d(a, this.W, this.X);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (int i = 0; i < a.size(); i++) {
            rof rofVar = (rof) a.get(i);
            long j4 = rofVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, rofVar.b - 900);
            }
            j3 = rofVar.b;
            if (!d[i]) {
                arrayList.add(y(rofVar.a));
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
                arrayList3.add(y(str.substring(i2, i3)));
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

    public final void v() {
        String a0 = DictationAsr.h0(new long[2]) ? fj6.a0(null, null, 2131744746, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        vof vofVar = this.h;
        if (vofVar != null) {
            vofVar.setPlaceholder(a0);
        }
        iof iofVar = this.R;
        if (iofVar == null || !this.Q) {
            return;
        }
        iofVar.setPlaceholder(a0);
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
    public final void w(rr3 rr3Var, String str) {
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
        cq3 cq3Var = rr3Var.o;
        int i6 = cq3Var != null ? cq3Var.q : -1;
        if (i6 < 0) {
            eq3 eq3Var = this.d;
            if (eq3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.U;
                min = Math.min(this.T.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((rof) this.T.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.S.isEmpty();
                    long j5 = this.U;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((rof) h50.g(1, this.S)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.T.size() > i5) {
                    sh4.v(1, this.T);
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
                            ((rof) this.T.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.T.add(new rof(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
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
                cq3 cq3Var2 = rr3Var.o;
                iArr = cq3Var2 == null ? cq3Var2.g : null;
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
                        if (j7 < j6 || i13 >= this.T.size()) {
                            j2 = j6;
                        } else {
                            rof rofVar = (rof) this.T.get(i13);
                            long j9 = this.U;
                            rofVar.b = j7 + j9;
                            j2 = j6;
                            rofVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = eq3Var.c();
        }
        i = i6 / 32;
        long max22 = Math.max(0L, i - 350) + this.U;
        min = Math.min(this.T.size(), i5);
        int i72 = 1;
        if (min <= 0) {
        }
        int i82 = i5 - min;
        while (this.T.size() > i5) {
        }
        length = split.length;
        i2 = 0;
        int i92 = 0;
        int i102 = 0;
        while (i2 < length) {
        }
        long j62 = j;
        cq3 cq3Var22 = rr3Var.o;
        if (cq3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // qr3
    public final void i(String[] strArr, float[] fArr, int i) {
    }
}
