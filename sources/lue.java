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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lue implements qu3 {
    public static boolean v0;
    public static final HashMap w0 = new HashMap();
    public volatile char H;
    public volatile byte I;
    public volatile boolean J;
    public ru3 K;
    public yi2 L;
    public final cue M;
    public String N;
    public final fue O;
    public String[] P;
    public boolean Q;
    public bue R;
    public long U;
    public long V;
    public final Context a;
    public boolean a0;
    public final c b;
    public ru3 b0;
    public et3 d;
    public final fue d0;
    public rnd e;
    public n7 e0;
    public ru3 f;
    public int f0;
    public int g0;
    public oue h;
    public float h0;
    public int j0;
    public String m0;
    public int n0;
    public String o0;
    public boolean p0;
    public boolean q0;
    public long r;
    public final cue r0;
    public long s;
    public final fue s0;
    public String t0;
    public final cue u0;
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

    public lue(Context context, c cVar) {
        byte b = 0;
        this.M = new cue(this, b);
        this.O = new fue(this, b);
        byte b2 = 1;
        this.d0 = new fue(this, b2);
        byte b3 = 2;
        this.r0 = new cue(this, b2);
        this.s0 = new fue(this, b3);
        this.u0 = new cue(this, b3);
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

    public static ArrayList z(String[] strArr, boolean z, qhe qheVar) {
        qhe qheVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            ys3 j0 = DictationAsr.j0(str);
            String[] d = j0 != null ? j0.d(str) : new String[0];
            if (d.length < 2) {
                arrayList.add(null);
                qheVar2 = qheVar;
            } else {
                String M0 = DictationAsr.M0(j0, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < d.length; i4++) {
                    arrayList2.add(nt3.R(d[i4]));
                    if (!z && DictationAsr.Q(str) && d[i4].equals(M0)) {
                        i3 = i4;
                    }
                }
                qheVar2 = qheVar;
                arrayList.add(new hue(nt3.S(M0), arrayList2, i3, new kt2((Object) str, (Object) d, (Object) qheVar2, i2, (byte) 12)));
            }
            qheVar = qheVar2;
            i = i2;
        }
        return arrayList;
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
            String L = nt3.L(G0);
            oue oueVar = this.h;
            if (oueVar != null) {
                oueVar.setLanguage(L);
            }
            bue bueVar = this.R;
            if (bueVar == null || !this.Q) {
                return;
            }
            this.t0 = L;
            bueVar.setLanguage(L);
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
                    long j5 = ((kue) arrayList.get(i)).b;
                    long max = ((((kue) arrayList.get(i)).c >= 0 ? ((kue) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    @Override // qu3
    public final void e(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = g19.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            mk4.b(p.toString());
            this.f = null;
            if (zah.a == this) {
                zah.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            oue oueVar = this.h;
            if (isEmpty) {
                if (oueVar != null) {
                    oueVar.m();
                }
            } else if (oueVar != null) {
                oueVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    @Override // qu3
    public final void g(float f) {
        if (this.c == 2) {
            if (this.Q) {
                bue bueVar = this.R;
                if (bueVar != null) {
                    bueVar.setLevel(f);
                    return;
                }
                return;
            }
            oue oueVar = this.h;
            if (oueVar != null) {
                oueVar.setLevel(f);
            }
        }
    }

    public final void h(boolean z) {
        an.r(this.M);
        yi2 yi2Var = this.L;
        ru3 ru3Var = this.K;
        this.L = null;
        this.K = null;
        if (yi2Var == null) {
            return;
        }
        if (z && ru3Var != null) {
            mk4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            ru3Var.c();
        }
        c();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kue kueVar = (kue) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(kueVar.a);
        }
        yi2Var.a(o(0L, -1L, sb.toString()));
    }

    @Override // qu3
    public final void i(String str) {
        j(-1, str);
    }

    @Override // qu3
    public final void j(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            oue oueVar = this.h;
            if (oueVar != null) {
                oueVar.t(i, str);
            }
        }
    }

    public final void k(String str, boolean z) {
        oue oueVar;
        bue bueVar;
        bue bueVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.R == null) {
            return;
        }
        boolean z2 = this.Q && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.Q && this.c != 0 && !z2) {
            w0.remove(t());
        }
        if (this.c != 0) {
            StringBuilder p = g19.p("VoiceLive: dispose (", str, ") state=");
            byte b2 = this.c;
            p.append(b2 == 2 ? "live" : b2 == 3 ? "review" : b2 == 4 ? "paused" : "buffering");
            p.append(" chars=");
            p.append(this.n.length());
            p.append(" chunks=");
            w50.q(this.y, p);
        }
        this.c = (byte) 0;
        this.N = null;
        an.r(this.d0);
        ru3 ru3Var = this.b0;
        if (ru3Var != null) {
            ru3Var.c();
            this.b0 = null;
        }
        l(true);
        if (z2) {
            if (this.b0 == null) {
                c();
            }
            iue iueVar = new iue();
            ArrayList arrayList = iueVar.a;
            ArrayList arrayList2 = this.S;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                kue kueVar = (kue) obj;
                kue kueVar2 = new kue(kueVar.a, kueVar.b);
                kueVar2.c = kueVar.c;
                arrayList.add(kueVar2);
            }
            ArrayList arrayList3 = this.T;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                kue kueVar3 = (kue) obj2;
                kue kueVar4 = new kue(kueVar3.a, kueVar3.b);
                kueVar4.c = kueVar3.c;
                arrayList.add(kueVar4);
            }
            iueVar.b = this.V;
            iueVar.c = this.W;
            iueVar.d = this.X;
            iueVar.e = this.m0;
            iueVar.g = this.n0;
            iueVar.f = this.o0;
            iueVar.h = this.p0;
            iueVar.i = this.t0;
            w0.put(t(), iueVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.m0 != null ? ", styled / edited" : "");
            sb.append(")");
            mk4.b(sb.toString());
        }
        this.m0 = null;
        this.o0 = null;
        this.q0 = false;
        if (!z || (bueVar2 = this.R) == null || !bueVar2.T) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (bueVar = this.R) != null && bueVar.T) {
            bueVar.T = false;
            bueVar.h0 = -1;
            bueVar.invalidate();
        }
        an.r(this.O);
        DictationAsr.t0(this.u0);
        an.r(this.s0);
        an.r(this.r0);
        if (zah.a == this) {
            zah.a = null;
        }
        ru3 ru3Var2 = this.f;
        if (ru3Var2 != null) {
            ru3Var2.c();
            this.f = null;
        }
        et3 et3Var = this.d;
        if (et3Var != null) {
            et3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (oueVar = this.h) == null) {
            return;
        }
        oueVar.m();
    }

    public final void l(boolean z) {
        n7 n7Var = this.e0;
        if (n7Var == null) {
            return;
        }
        this.e0 = null;
        String obj = n7Var.getText() == null ? this.n : n7Var.getText().toString();
        this.n = obj;
        this.m0 = obj.trim();
        this.n0 = a().size();
        if (z && this.R != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.R.E(arrayList, null, false);
        }
        if (n7Var.hasFocus()) {
            an.x1(n7Var);
        }
        an.F2(n7Var);
    }

    @Override // qu3
    public final void m(String str) {
        String L = str == null ? null : nt3.L(str);
        oue oueVar = this.h;
        if (oueVar != null && this.c == 2) {
            oueVar.setLanguage(L);
        }
        bue bueVar = this.R;
        if (bueVar != null && this.Q && this.c == 2) {
            this.t0 = L;
            bueVar.setLanguage(L);
        }
    }

    public final void n(Object obj) {
        if (obj == null || this.q0 || this.R == null) {
            return;
        }
        if (this.e0 != null) {
            l(false);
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
        sb.append(obj instanceof hs3 ? ((hs3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        mk4.b(sb.toString());
        cVar.f(obj, str, new z54(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    public final jue o(long j, long j2, String str) {
        String trim = str == null ? "" : str.trim();
        int[] iArr = null;
        if (trim.isEmpty() || trim.length() > 8192) {
            return null;
        }
        try {
            iArr = w(Math.max(0L, j), j2, trim);
        } catch (Exception e) {
            mk4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("VoiceLive: field: the voice goes with its text (");
        sb.append(trim.length());
        sb.append(" chars, ");
        sb.append(iArr == null ? 0 : iArr.length / 2);
        sb.append(" timestamps)");
        mk4.b(sb.toString());
        return new jue(trim, iArr);
    }

    public final void p(int i, ByteBuffer byteBuffer) {
        et3 et3Var = this.d;
        rnd rndVar = this.e;
        if (et3Var == null || rndVar == null) {
            return;
        }
        this.H = (char) 48000;
        this.I = (byte) 2;
        this.y++;
        this.w += i;
        int c = rndVar.c(i, byteBuffer);
        if (rndVar.b <= 0) {
            if (this.J) {
                return;
            }
            this.J = true;
            mk4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) rndVar.g;
            if (c > 0) {
                synchronized (et3Var.a) {
                    if (et3Var.d) {
                        return;
                    }
                    et3Var.a(c, bArr);
                    int i2 = c / 2;
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = i3 << 1;
                        double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                        et3Var.h = (d * d) + et3Var.h;
                    }
                    int i5 = et3Var.i + i2;
                    et3Var.i = i5;
                    if (i5 >= 1600) {
                        double sqrt = Math.sqrt(et3Var.h / Math.max(1, i5));
                        et3Var.h = 0.0d;
                        et3Var.i = 0;
                        mu3 mu3Var = et3Var.g;
                        if (mu3Var != null) {
                            mu3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    public final void q(ru3 ru3Var, String str, int i) {
        if (ru3Var != null && ru3Var == this.K) {
            y(ru3Var, str);
            return;
        }
        if (ru3Var == this.f || ru3Var == this.b0) {
            if (!this.Q) {
                j(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                y(ru3Var, str);
                r();
            }
        }
    }

    public final void r() {
        String str;
        int i;
        ArrayList a = a();
        n7 n7Var = this.e0;
        int i2 = 0;
        if (n7Var != null) {
            Editable text = n7Var.getText();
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
                    sb.append(((kue) a.get(i4)).a);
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
                arrayList.add(((kue) a.get(i5)).a);
                sb2.append(' ');
                sb2.append(((kue) a.get(i5)).a);
            }
            this.n = sb2.toString();
            bue bueVar = this.R;
            if (bueVar != null) {
                bueVar.E(arrayList, null, false);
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
                arrayList2.add(((kue) a.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = d[i2];
                if (!d[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((kue) a.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        bue bueVar2 = this.R;
        if (bueVar2 != null) {
            bueVar2.E(arrayList2, Arrays.copyOf(zArr, i6), this.a0);
        }
    }

    public final void s() {
        c cVar = this.b;
        b6b b6bVar = cVar.a.e2;
        if (b6bVar == null) {
            return;
        }
        if (this.R == null) {
            this.R = new bue(this.a, cVar.a.N4, new t5f(this, b6bVar));
        }
        View a = cVar.a();
        if (this.R.getParent() != b6bVar) {
            an.F2(this.R);
            int indexOfChild = (a == null || a.getParent() != b6bVar) ? -1 : b6bVar.indexOfChild(a);
            bue bueVar = this.R;
            if (indexOfChild >= 0) {
                b6bVar.addView(bueVar, indexOfChild, tzg.c(-1.0f, -1));
            } else {
                b6bVar.addView(bueVar, tzg.c(-1.0f, -1));
            }
        }
        this.R.L();
        this.R.setPaused(false);
        this.R.setListening(true);
        r();
        this.R.G();
        mk4.b("VoiceLive: field shown");
    }

    public final String t() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.U);
        sb.append(":");
        sb.append(cVar.a.I3);
        return sb.toString();
    }

    public final void u() {
        String[] strArr = DictationAsr.Y() ? nt3.O0 : null;
        this.P = strArr;
        oue oueVar = this.h;
        if (oueVar != null) {
            oueVar.setDetected(strArr);
        }
        bue bueVar = this.R;
        if (bueVar != null) {
            bueVar.setDetected(this.P);
        }
        l8b l8bVar = new l8b(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        ru3 ru3Var = new ru3(this.a, chatActivityEnterView.U, chatActivityEnterView.I3, false, l8bVar);
        l8bVar.b = ru3Var;
        this.f = ru3Var;
        ru3Var.B = this.d;
        ru3Var.o();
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
            if (b2 == 0 && kq7.g1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                iue iueVar = (iue) w0.get(t());
                if (iueVar != null) {
                    fue fueVar = this.s0;
                    fue fueVar2 = this.d0;
                    float[] fArr = this.c0;
                    this.Q = true;
                    ArrayList arrayList = this.S;
                    arrayList.clear();
                    ArrayList arrayList2 = iueVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        kue kueVar = (kue) obj;
                        kue kueVar2 = new kue(kueVar.a, kueVar.b);
                        kueVar2.c = kueVar.c;
                        arrayList.add(kueVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.T.clear();
                    this.V = iueVar.b;
                    this.m0 = iueVar.e;
                    this.n0 = Math.min(iueVar.g, arrayList.size());
                    this.o0 = iueVar.f;
                    this.p0 = iueVar.h;
                    this.t0 = iueVar.i;
                    this.c = (byte) 4;
                    this.W = 0.0f;
                    this.X = 1.0f;
                    this.a0 = false;
                    Object[] objArr = (iueVar.c > 0.001f || iueVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.V > 0) {
                        float f2 = iueVar.c;
                        this.W = f2;
                        float f3 = iueVar.d;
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
                                kue kueVar3 = (kue) arrayList.get(i2);
                                j2 = j5;
                                long j6 = j3;
                                kueVar3.b = Math.max(j6, kueVar3.b - j4);
                                long j7 = kueVar3.c;
                                if (j7 >= j6) {
                                    kueVar3.c = Math.max(j6, j7 - j4);
                                }
                                arrayList3.add(kueVar3);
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
                    mk4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.V + " ms)");
                    s();
                    bue bueVar = this.R;
                    if (bueVar != null) {
                        bueVar.setListening(false);
                        this.R.setPaused(z3);
                        this.R.setRevertShown(this.o0 != null);
                        bue bueVar2 = this.R;
                        t5f t5fVar = bueVar2.a;
                        bueVar2.G();
                        bueVar2.b0 = 1.0f;
                        boolean z4 = bueVar2.V;
                        bueVar2.c0 = z4 ? 1.0f : 0.0f;
                        bueVar2.W0 = (z4 && t5fVar.g()) ? 1.0f : 0.0f;
                        t5fVar.getClass();
                        bueVar2.X0 = kq7.g1().getBoolean("voice_field_save_text", true) ? 1.0f : 0.0f;
                        bueVar2.d0 = 0.0f;
                        bueVar2.H0 = -1.0f;
                        bueVar2.invalidate();
                        this.R.setLanguage(this.t0);
                        b();
                    }
                    r();
                    an.r(fueVar2);
                    an.i3(fueVar2, 50L);
                    an.r(fueVar);
                    an.i3(fueVar, 250L);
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
                an.r(this.d0);
                ru3 ru3Var = this.b0;
                if (ru3Var != null) {
                    this.b0 = null;
                    ru3Var.c();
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
                    mk4.b("VoiceLive: field: resumed at " + this.U + " ms");
                } else {
                    boolean[] d2 = d(this.S, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.S.size()) {
                        if (d2[i3]) {
                            j = j10;
                        } else {
                            kue kueVar4 = (kue) this.S.get(i3);
                            j = j10;
                            kueVar4.b = Math.max(0L, kueVar4.b - j9);
                            long j11 = kueVar4.c;
                            if (j11 >= 0) {
                                kueVar4.c = Math.max(0L, j11 - j9);
                            }
                            arrayList4.add(kueVar4);
                        }
                        i3++;
                        j10 = j;
                    }
                    long j12 = j10;
                    this.S.clear();
                    this.S.addAll(arrayList4);
                    this.U = Math.max(0L, j12 - j9);
                    StringBuilder o = g19.o(j9, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j12);
                    o.append(" ms, ");
                    o.append(this.S.size());
                    o.append(" words kept");
                    mk4.b(o.toString());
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
                this.d = new et3();
                this.e = new rnd((byte) 1);
                zah.a = this;
                this.c = (byte) 2;
                u();
                bue bueVar3 = this.R;
                if (bueVar3 != null) {
                    bueVar3.setPaused(false);
                    this.R.setListening(true);
                }
                b();
                DictationAsr.t0(this.u0);
                DictationAsr.p(this.u0);
                x();
                r();
                an.r(this.s0);
                an.i3(this.s0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!yah.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                    return;
                }
                return;
            }
            if (!this.b.d()) {
                if (this.Q && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.x().J() || cVar2.a.T3 != null) && this.b.c()) {
                        fue fueVar3 = this.d0;
                        this.c = (byte) 4;
                        an.r(this.r0);
                        this.V = this.U + (this.d != null ? r2.c() / 32 : 0L);
                        if (zah.a == this) {
                            zah.a = null;
                        }
                        ru3 ru3Var2 = this.f;
                        if (ru3Var2 != null) {
                            this.b0 = ru3Var2;
                            this.f = null;
                            et3 et3Var = this.d;
                            if (et3Var != null) {
                                et3Var.d();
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
                        mk4.b("VoiceLive: field: paused at " + this.V + " ms, " + (this.T.size() + this.S.size()) + " words");
                        bue bueVar4 = this.R;
                        if (bueVar4 != null) {
                            bueVar4.setListening(false);
                            this.R.setPaused(true);
                        }
                        r();
                        an.r(fueVar3);
                        an.i3(fueVar3, 50L);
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
                        rnd rndVar = new rnd((byte) 1);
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
                        int c = rndVar.c(19200, allocate);
                        byte[] bArr = (byte[]) rndVar.g;
                        double d3 = 0.0d;
                        int i8 = 0;
                        for (int i9 = e38.d3; i9 < c / 2; i9++) {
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
                    mk4.b(sb.toString());
                }
                this.d = new et3();
                this.e = new rnd((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.H = (char) 0;
                this.I = (byte) 0;
                this.J = false;
                this.n = "";
                if (this.L != null) {
                    h(true);
                }
                this.Q = kq7.g1().getBoolean("design_voice_live_field", true);
                this.S.clear();
                this.T.clear();
                this.U = 0L;
                this.W = 0.0f;
                this.X = 1.0f;
                this.a0 = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                zah.a = this;
                an.r(this.s0);
                an.i3(this.s0, 250L);
                mk4.b("VoiceLive: buffering: recorder tap on");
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
                    mk4.b(sb3.toString());
                    u();
                    if (this.Q) {
                        s();
                    } else {
                        c cVar3 = this.b;
                        b6b b6bVar = cVar3.a.e2;
                        if (b6bVar != null) {
                            if (this.h == null) {
                                this.h = new oue(this.a, cVar3.a.N4, this);
                            }
                            View a = cVar3.a();
                            int indexOfChild = (a == null || a.getParent() != b6bVar) ? -1 : b6bVar.indexOfChild(a);
                            if (this.h.getParent() != b6bVar || (indexOfChild >= 0 && b6bVar.indexOfChild(this.h) != indexOfChild - 1)) {
                                an.F2(this.h);
                                int indexOfChild2 = (a == null || a.getParent() != b6bVar) ? -1 : b6bVar.indexOfChild(a);
                                oue oueVar = this.h;
                                if (indexOfChild2 >= 0) {
                                    b6bVar.addView(oueVar, indexOfChild2, tzg.e(-1, -1, 80));
                                } else {
                                    b6bVar.addView(oueVar, tzg.e(-1, -1, 80));
                                    mk4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            oue oueVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            int i11 = ord.Je;
                            float f9 = ChatActivityEnterView.s9;
                            oueVar2.setAccent(chatActivityEnterView3.M0(i11) | (-16777216));
                            oue oueVar3 = this.h;
                            TextPaint textPaint = oueVar3.d;
                            TextPaint textPaint2 = oueVar3.c;
                            int i12 = ord.X5;
                            krd krdVar = oueVar3.b;
                            oueVar3.m0 = an.B(ord.u0(i12, krdVar)) < 0.5f;
                            int u0 = ord.u0(ord.A6, krdVar) | (-16777216);
                            oueVar3.n0 = u0;
                            textPaint2.setColor(u0);
                            int i13 = oueVar3.n0;
                            oue.e2 = i13;
                            boolean z5 = oueVar3.m0;
                            int i14 = oueVar3.o0;
                            oue.d2 = z5 ? gr2.f(0.12f, i14, -1) : gr2.f(0.32f, i14, i13);
                            oue.f2 = an.M(7.0f);
                            textPaint.setColor(ord.q1(oueVar3.m0 ? 0.42f : 0.36f, oueVar3.n0));
                            oueVar3.p0 = Build.VERSION.SDK_INT >= 31 && pxa.o() != 0;
                            oueVar3.r = 0;
                            oueVar3.s.setColor(oueVar3.m0 ? 0 : 335544320);
                            oueVar3.q0 = "";
                            oueVar3.E1 = -1;
                            oueVar3.r0 = null;
                            oueVar3.u0.clear();
                            oueVar3.a1 = true;
                            oueVar3.J0 = 0.0f;
                            oueVar3.I0 = 0.0f;
                            oueVar3.K0 = 0.0f;
                            oueVar3.L0 = 0.0f;
                            oueVar3.N0 = -1.0f;
                            oueVar3.M0 = -1.0f;
                            oueVar3.P0 = -1.0f;
                            oueVar3.R0 = false;
                            oueVar3.setStyleIcon(null);
                            oueVar3.S0 = false;
                            oueVar3.V0 = false;
                            oueVar3.D1 = null;
                            oueVar3.V1 = false;
                            oueVar3.F1 = false;
                            oueVar3.J1 = null;
                            oueVar3.K1.clear();
                            textPaint2.setShader(null);
                            oueVar3.Y0 = 0L;
                            oueVar3.Z0 = 0.0f;
                            oueVar3.G0 = true;
                            oueVar3.d1 = 0.0f;
                            oueVar3.e1 = 0.0f;
                            oueVar3.f1 = true;
                            oueVar3.g1 = 1.0f;
                            oueVar3.h1 = 0.0f;
                            oueVar3.r1 = -1;
                            Arrays.fill(oueVar3.s1, 0.0f);
                            oueVar3.T = null;
                            oueVar3.U = 0.0f;
                            oueVar3.V = 0.0f;
                            oueVar3.e0 = false;
                            oueVar3.W.setEmpty();
                            oueVar3.Q = null;
                            rz rzVar = oueVar3.R;
                            if (rzVar == null) {
                                rzVar = new rz(oueVar3, textPaint.getTextSize());
                                oueVar3.R = rzVar;
                            }
                            rzVar.i(oueVar3.O, false);
                            oueVar3.v0 = true;
                            oueVar3.x0 = SystemClock.uptimeMillis();
                            oueVar3.z0 = 0L;
                            oueVar3.l0 = 0L;
                            oueVar3.setVisibility(0);
                            oueVar3.invalidate();
                            mk4.b("VoiceLive: overlay shown at index " + b6bVar.indexOfChild(this.h) + "/" + b6bVar.getChildCount());
                        }
                    }
                    oue oueVar4 = this.h;
                    if (oueVar4 != null) {
                        oueVar4.setDetected(this.P);
                    }
                    bue bueVar5 = this.R;
                    if (bueVar5 != null) {
                        bueVar5.setDetected(this.P);
                    }
                    bue bueVar6 = this.R;
                    if (bueVar6 != null && this.Q && (str = this.t0) != null) {
                        bueVar6.setLanguage(str);
                    }
                    b();
                    DictationAsr.t0(this.u0);
                    DictationAsr.p(this.u0);
                    x();
                    an.i3(this.r0, 1500L);
                }
            }
        }
    }

    public final int[] w(long j, long j2, String str) {
        ArrayList a = a();
        boolean[] d = d(a, this.W, this.X);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (int i = 0; i < a.size(); i++) {
            kue kueVar = (kue) a.get(i);
            long j4 = kueVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, kueVar.b - 900);
            }
            j3 = kueVar.b;
            if (!d[i]) {
                arrayList.add(A(kueVar.a));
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
        String a0 = DictationAsr.h0(new long[2]) ? qo6.a0(null, null, 2131744779, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        oue oueVar = this.h;
        if (oueVar != null) {
            oueVar.setPlaceholder(a0);
        }
        bue bueVar = this.R;
        if (bueVar == null || !this.Q) {
            return;
        }
        bueVar.setPlaceholder(a0);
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
    public final void y(ru3 ru3Var, String str) {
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
        ct3 ct3Var = ru3Var.o;
        int i6 = ct3Var != null ? ct3Var.q : -1;
        if (i6 < 0) {
            et3 et3Var = this.d;
            if (et3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.U;
                min = Math.min(this.T.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((kue) this.T.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.S.isEmpty();
                    long j5 = this.U;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((kue) w50.g(1, this.S)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.T.size() > i5) {
                    kl4.v(1, this.T);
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
                            ((kue) this.T.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.T.add(new kue(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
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
                ct3 ct3Var2 = ru3Var.o;
                iArr = ct3Var2 == null ? ct3Var2.g : null;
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
                            kue kueVar = (kue) this.T.get(i13);
                            long j9 = this.U;
                            kueVar.b = j7 + j9;
                            j2 = j6;
                            kueVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = et3Var.c();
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
        ct3 ct3Var22 = ru3Var.o;
        if (ct3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // qu3
    public final void f(String[] strArr, float[] fArr, int i) {
    }
}
