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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class twf implements ro3 {
    public static boolean w0;
    public static final HashMap x0 = new HashMap();
    public volatile char H;
    public volatile byte I;
    public volatile boolean J;
    public so3 K;
    public fe2 L;
    public final kwf M;
    public String N;
    public final nwf O;
    public String[] P;
    public boolean Q;
    public jwf R;
    public long U;
    public long V;
    public final Context a;
    public boolean a0;
    public final c b;
    public so3 b0;
    public en3 d;
    public final nwf d0;
    public hre e;
    public n7 e0;
    public so3 f;
    public int f0;
    public int g0;
    public wwf h;
    public float h0;
    public int j0;
    public String m0;
    public int n0;
    public String o0;
    public boolean p0;
    public boolean q0;
    public long r;
    public final kwf r0;
    public long s;
    public final nwf s0;
    public String t0;
    public boolean u0;
    public final kwf v0;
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

    public twf(Context context, c cVar) {
        byte b = 0;
        this.M = new kwf(this, b);
        this.O = new nwf(this, b);
        byte b2 = 1;
        this.d0 = new nwf(this, b2);
        byte b3 = 2;
        this.r0 = new kwf(this, b2);
        this.s0 = new nwf(this, b3);
        this.v0 = new kwf(this, b3);
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList A(String[] strArr, boolean z, xjf xjfVar) {
        xjf xjfVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            ym3 j0 = DictationAsr.j0(str);
            String[] c = j0 != null ? j0.c(str) : new String[0];
            if (c.length < 2) {
                arrayList.add(null);
                xjfVar2 = xjfVar;
            } else {
                String K0 = DictationAsr.K0(j0, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < c.length; i4++) {
                    arrayList2.add(on3.S(c[i4]));
                    if (!z && DictationAsr.P(str) && c[i4].equals(K0)) {
                        i3 = i4;
                    }
                }
                xjfVar2 = xjfVar;
                arrayList.add(new pwf(on3.T(K0), arrayList2, i3, new lo2((Object) str, (Object) c, (Object) xjfVar2, i2, (byte) 13)));
            }
            xjfVar = xjfVar2;
            i = i2;
        }
        return arrayList;
    }

    public static String B(String str) {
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

    public final ArrayList a() {
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        ArrayList arrayList2 = this.T;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    @Override // ro3
    public final void b(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = qm8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            xc4.b(p.toString());
            this.f = null;
            if (hfi.a == this) {
                hfi.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            wwf wwfVar = this.h;
            if (isEmpty) {
                if (wwfVar != null) {
                    wwfVar.m();
                }
            } else if (wwfVar != null) {
                wwfVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    public final void c() {
        String E0 = DictationAsr.E0();
        if (E0 != null) {
            String M = on3.M(E0);
            wwf wwfVar = this.h;
            if (wwfVar != null) {
                wwfVar.setLanguage(M);
            }
            if (this.R == null || !this.Q) {
                return;
            }
            this.t0 = M;
            this.u0 = DictationAsr.E0() != null;
            this.R.setLanguage(M);
            return;
        }
        if (this.u0) {
            this.t0 = null;
            this.u0 = false;
            wwf wwfVar2 = this.h;
            if (wwfVar2 != null) {
                wwfVar2.setLanguage(null);
            }
            jwf jwfVar = this.R;
            if (jwfVar != null) {
                jwfVar.setLanguage(null);
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.S;
        ArrayList arrayList2 = this.T;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    public final boolean[] e(ArrayList arrayList, float f, float f2) {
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
                    long j5 = ((swf) arrayList.get(i)).b;
                    long max = ((((swf) arrayList.get(i)).c >= 0 ? ((swf) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    public final void f(boolean z) {
        pm.r(this.M);
        fe2 fe2Var = this.L;
        so3 so3Var = this.K;
        this.L = null;
        this.K = null;
        if (fe2Var == null) {
            return;
        }
        if (z && so3Var != null) {
            xc4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            so3Var.c();
        }
        d();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            swf swfVar = (swf) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(swfVar.a);
        }
        fe2Var.a(n(0L, -1L, sb.toString()));
    }

    @Override // ro3
    public final void h(float f) {
        if (this.c == 2) {
            if (this.Q) {
                jwf jwfVar = this.R;
                if (jwfVar != null) {
                    jwfVar.setLevel(f);
                    return;
                }
                return;
            }
            wwf wwfVar = this.h;
            if (wwfVar != null) {
                wwfVar.setLevel(f);
            }
        }
    }

    public final void i(String str, boolean z) {
        wwf wwfVar;
        jwf jwfVar;
        jwf jwfVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.R == null) {
            return;
        }
        boolean z2 = this.Q && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.Q && this.c != 0 && !z2) {
            x0.remove(u());
        }
        if (this.c != 0) {
            StringBuilder p = qm8.p("VoiceLive: dispose (", str, ") state=");
            byte b2 = this.c;
            p.append(b2 == 2 ? "live" : b2 == 3 ? "review" : b2 == 4 ? "paused" : "buffering");
            p.append(" chars=");
            p.append(this.n.length());
            p.append(" chunks=");
            b50.q(this.y, p);
        }
        this.c = (byte) 0;
        this.N = null;
        pm.r(this.d0);
        so3 so3Var = this.b0;
        if (so3Var != null) {
            so3Var.c();
            this.b0 = null;
        }
        j(true);
        if (z2) {
            if (this.b0 == null) {
                d();
            }
            qwf qwfVar = new qwf();
            ArrayList arrayList = qwfVar.a;
            ArrayList arrayList2 = this.S;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                swf swfVar = (swf) obj;
                swf swfVar2 = new swf(swfVar.a, swfVar.b);
                swfVar2.c = swfVar.c;
                arrayList.add(swfVar2);
            }
            ArrayList arrayList3 = this.T;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                swf swfVar3 = (swf) obj2;
                swf swfVar4 = new swf(swfVar3.a, swfVar3.b);
                swfVar4.c = swfVar3.c;
                arrayList.add(swfVar4);
            }
            qwfVar.b = this.V;
            qwfVar.c = this.W;
            qwfVar.d = this.X;
            qwfVar.e = this.m0;
            qwfVar.g = this.n0;
            qwfVar.f = this.o0;
            qwfVar.h = this.p0;
            qwfVar.i = this.t0;
            x0.put(u(), qwfVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.m0 != null ? ", styled / edited" : "");
            sb.append(")");
            xc4.b(sb.toString());
        }
        this.m0 = null;
        this.o0 = null;
        this.q0 = false;
        if (!z || (jwfVar2 = this.R) == null || !jwfVar2.T) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (jwfVar = this.R) != null && jwfVar.T) {
            jwfVar.T = false;
            jwfVar.h0 = -1;
            jwfVar.invalidate();
        }
        pm.r(this.O);
        DictationAsr.t0(this.v0);
        pm.r(this.s0);
        pm.r(this.r0);
        if (hfi.a == this) {
            hfi.a = null;
        }
        so3 so3Var2 = this.f;
        if (so3Var2 != null) {
            so3Var2.c();
            this.f = null;
        }
        en3 en3Var = this.d;
        if (en3Var != null) {
            en3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (wwfVar = this.h) == null) {
            return;
        }
        wwfVar.m();
    }

    public final void j(boolean z) {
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
            pm.x1(n7Var);
        }
        pm.F2(n7Var);
    }

    public final void k(Object obj) {
        if (obj == null || this.q0 || this.R == null) {
            return;
        }
        if (this.e0 != null) {
            j(false);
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
        sb.append(obj instanceof jm3 ? ((jm3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        xc4.b(sb.toString());
        cVar.f(obj, str, new mz3(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    @Override // ro3
    public final void l(String str) {
        m(-1, str);
    }

    @Override // ro3
    public final void m(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            wwf wwfVar = this.h;
            if (wwfVar != null) {
                wwfVar.t(i, str);
            }
        }
    }

    public final rwf n(long j, long j2, String str) {
        String trim = str == null ? "" : str.trim();
        int[] iArr = null;
        if (trim.isEmpty() || trim.length() > 8192) {
            return null;
        }
        try {
            iArr = x(Math.max(0L, j), j2, trim);
        } catch (Exception e) {
            xc4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("VoiceLive: field: the voice goes with its text (");
        sb.append(trim.length());
        sb.append(" chars, ");
        sb.append(iArr == null ? 0 : iArr.length / 2);
        sb.append(" timestamps)");
        xc4.b(sb.toString());
        return new rwf(trim, iArr);
    }

    public final void o(int i, ByteBuffer byteBuffer) {
        en3 en3Var = this.d;
        hre hreVar = this.e;
        if (en3Var == null || hreVar == null) {
            return;
        }
        this.H = (char) 48000;
        this.I = (byte) 2;
        this.y++;
        this.w += i;
        int c = hreVar.c(i, byteBuffer);
        if (hreVar.b <= 0) {
            if (this.J) {
                return;
            }
            this.J = true;
            xc4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) hreVar.g;
            if (c > 0) {
                synchronized (en3Var.a) {
                    if (en3Var.d) {
                        return;
                    }
                    en3Var.a(c, bArr);
                    int i2 = c / 2;
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = i3 << 1;
                        double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                        en3Var.h = (d * d) + en3Var.h;
                    }
                    int i5 = en3Var.i + i2;
                    en3Var.i = i5;
                    if (i5 >= 1600) {
                        double sqrt = Math.sqrt(en3Var.h / Math.max(1, i5));
                        en3Var.h = 0.0d;
                        en3Var.i = 0;
                        no3 no3Var = en3Var.g;
                        if (no3Var != null) {
                            no3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    @Override // ro3
    public final void p(String str) {
        String M = str == null ? null : on3.M(str);
        wwf wwfVar = this.h;
        if (wwfVar != null && this.c == 2) {
            wwfVar.setLanguage(M);
        }
        if (this.R != null && this.Q && this.c == 2) {
            this.t0 = M;
            this.u0 = DictationAsr.E0() != null;
            this.R.setLanguage(M);
        }
    }

    public final void q(so3 so3Var, String str, int i) {
        if (so3Var != null && so3Var == this.K) {
            z(so3Var, str);
            return;
        }
        if (so3Var == this.f || so3Var == this.b0) {
            if (!this.Q) {
                m(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                z(so3Var, str);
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
                    sb.append(((swf) a.get(i4)).a);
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
                arrayList.add(((swf) a.get(i5)).a);
                sb2.append(' ');
                sb2.append(((swf) a.get(i5)).a);
            }
            this.n = sb2.toString();
            jwf jwfVar = this.R;
            if (jwfVar != null) {
                jwfVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] e = e(a, this.W, this.X);
        boolean[] e2 = this.a0 ? e(a, this.Y, this.Z) : null;
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(a.size());
        boolean[] zArr = new boolean[a.size()];
        int i6 = 0;
        while (i2 < a.size()) {
            if (e2 == null || !e2[i2] || !e[i2]) {
                arrayList2.add(((swf) a.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = e[i2];
                if (!e[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((swf) a.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        jwf jwfVar2 = this.R;
        if (jwfVar2 != null) {
            jwfVar2.E(arrayList2, Arrays.copyOf(zArr, i6), this.a0);
        }
    }

    public final void s() {
        so3 so3Var;
        if (DictationAsr.L()) {
            return;
        }
        rd7.g1().edit().putBoolean("asr_auto", true).apply();
        this.t0 = null;
        this.u0 = false;
        wwf wwfVar = this.h;
        if (wwfVar != null) {
            wwfVar.setLanguage(null);
        }
        jwf jwfVar = this.R;
        if (jwfVar != null) {
            jwfVar.setLanguage(null);
        }
        if (this.c == 2 && (so3Var = this.f) != null) {
            so3Var.l();
        }
        y();
    }

    public final void t() {
        c cVar = this.b;
        gla glaVar = cVar.a.e2;
        if (glaVar == null) {
            return;
        }
        if (this.R == null) {
            ave aveVar = cVar.a.N4;
            f8a f8aVar = new f8a();
            f8aVar.d = this;
            f8aVar.c = glaVar;
            f8aVar.a = new int[2];
            f8aVar.b = new int[2];
            this.R = new jwf(this.a, aveVar, f8aVar);
        }
        View a = cVar.a();
        if (this.R.getParent() != glaVar) {
            pm.F2(this.R);
            int indexOfChild = (a == null || a.getParent() != glaVar) ? -1 : glaVar.indexOfChild(a);
            jwf jwfVar = this.R;
            if (indexOfChild >= 0) {
                glaVar.addView(jwfVar, indexOfChild, f2i.c(-1.0f, -1));
            } else {
                glaVar.addView(jwfVar, f2i.c(-1.0f, -1));
            }
        }
        this.R.L();
        this.R.setPaused(false);
        this.R.setListening(true);
        r();
        this.R.G();
        xc4.b("VoiceLive: field shown");
    }

    public final String u() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.U);
        sb.append(":");
        sb.append(cVar.a.I3);
        return sb.toString();
    }

    public final void v() {
        String[] strArr = DictationAsr.X() ? on3.O0 : null;
        this.P = strArr;
        wwf wwfVar = this.h;
        if (wwfVar != null) {
            wwfVar.setDetected(strArr);
        }
        jwf jwfVar = this.R;
        if (jwfVar != null) {
            jwfVar.setDetected(this.P);
        }
        lq8 lq8Var = new lq8(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        so3 so3Var = new so3(this.a, chatActivityEnterView.U, chatActivityEnterView.I3, false, lq8Var);
        lq8Var.b = so3Var;
        this.f = so3Var;
        so3Var.B = this.d;
        so3Var.o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w() {
        float f;
        byte b;
        String str;
        long j;
        long j2;
        byte b2 = this.c;
        if (b2 != 3) {
            boolean z = true;
            if (b2 == 0 && rd7.g1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                qwf qwfVar = (qwf) x0.get(u());
                if (qwfVar != null) {
                    nwf nwfVar = this.s0;
                    nwf nwfVar2 = this.d0;
                    float[] fArr = this.c0;
                    this.Q = true;
                    ArrayList arrayList = this.S;
                    arrayList.clear();
                    ArrayList arrayList2 = qwfVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        swf swfVar = (swf) obj;
                        swf swfVar2 = new swf(swfVar.a, swfVar.b);
                        swfVar2.c = swfVar.c;
                        arrayList.add(swfVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.T.clear();
                    this.V = qwfVar.b;
                    this.m0 = qwfVar.e;
                    this.n0 = Math.min(qwfVar.g, arrayList.size());
                    this.o0 = qwfVar.f;
                    this.p0 = qwfVar.h;
                    this.t0 = qwfVar.i;
                    this.c = (byte) 4;
                    this.W = 0.0f;
                    this.X = 1.0f;
                    this.a0 = false;
                    Object[] objArr = (qwfVar.c > 0.001f || qwfVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.V > 0) {
                        float f2 = qwfVar.c;
                        this.W = f2;
                        float f3 = qwfVar.d;
                        this.X = f3;
                        boolean[] e = e(arrayList, f2, f3);
                        float f4 = this.W;
                        float f5 = this.V;
                        long j4 = (long) (f4 * f5);
                        long j5 = (long) (this.X * f5);
                        ArrayList arrayList3 = new ArrayList();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (e[i2]) {
                                j2 = j5;
                            } else {
                                swf swfVar3 = (swf) arrayList.get(i2);
                                j2 = j5;
                                long j6 = j3;
                                swfVar3.b = Math.max(j6, swfVar3.b - j4);
                                long j7 = swfVar3.c;
                                if (j7 >= j6) {
                                    swfVar3.c = Math.max(j6, j7 - j4);
                                }
                                arrayList3.add(swfVar3);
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
                    xc4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.V + " ms)");
                    t();
                    jwf jwfVar = this.R;
                    if (jwfVar != null) {
                        jwfVar.setListening(false);
                        this.R.setPaused(z3);
                        this.R.setRevertShown(this.o0 != null);
                        jwf jwfVar2 = this.R;
                        f8a f8aVar = jwfVar2.a;
                        jwfVar2.G();
                        jwfVar2.b0 = 1.0f;
                        boolean z4 = jwfVar2.V;
                        jwfVar2.c0 = z4 ? 1.0f : 0.0f;
                        jwfVar2.W0 = (z4 && f8aVar.m()) ? 1.0f : 0.0f;
                        f8aVar.getClass();
                        jwfVar2.X0 = rd7.g1().getBoolean("voice_field_save_text", true) ? 1.0f : 0.0f;
                        jwfVar2.d0 = 0.0f;
                        jwfVar2.H0 = -1.0f;
                        jwfVar2.invalidate();
                        this.R.setLanguage(this.t0);
                        c();
                    }
                    r();
                    pm.r(nwfVar2);
                    pm.i3(nwfVar2, 50L);
                    pm.r(nwfVar);
                    pm.i3(nwfVar, 250L);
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
                pm.r(this.d0);
                so3 so3Var = this.b0;
                if (so3Var != null) {
                    this.b0 = null;
                    so3Var.c();
                    d();
                }
                d();
                float f6 = this.W;
                long j8 = this.V;
                float f7 = j8;
                long j9 = (long) (f6 * f7);
                float f8 = this.X;
                long j10 = (long) (f7 * f8);
                if (j8 <= 0 || (f6 <= 0.001f && f8 >= f)) {
                    this.U = j8;
                    xc4.b("VoiceLive: field: resumed at " + this.U + " ms");
                } else {
                    boolean[] e2 = e(this.S, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.S.size()) {
                        if (e2[i3]) {
                            j = j10;
                        } else {
                            swf swfVar4 = (swf) this.S.get(i3);
                            j = j10;
                            swfVar4.b = Math.max(0L, swfVar4.b - j9);
                            long j11 = swfVar4.c;
                            if (j11 >= 0) {
                                swfVar4.c = Math.max(0L, j11 - j9);
                            }
                            arrayList4.add(swfVar4);
                        }
                        i3++;
                        j10 = j;
                    }
                    long j12 = j10;
                    this.S.clear();
                    this.S.addAll(arrayList4);
                    this.U = Math.max(0L, j12 - j9);
                    StringBuilder o = qm8.o(j9, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j12);
                    o.append(" ms, ");
                    o.append(this.S.size());
                    o.append(" words kept");
                    xc4.b(o.toString());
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
                this.d = new en3();
                this.e = new hre((byte) 1);
                hfi.a = this;
                this.c = (byte) 2;
                v();
                jwf jwfVar3 = this.R;
                if (jwfVar3 != null) {
                    jwfVar3.setPaused(false);
                    this.R.setListening(true);
                }
                c();
                DictationAsr.t0(this.v0);
                DictationAsr.p(this.v0);
                y();
                r();
                pm.r(this.s0);
                pm.i3(this.s0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!ffi.a()) {
                if (this.c != 0) {
                    i("unavailable", true);
                    return;
                }
                return;
            }
            if (!this.b.d()) {
                if (this.Q && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.x().J() || cVar2.a.T3 != null) && this.b.c()) {
                        nwf nwfVar3 = this.d0;
                        this.c = (byte) 4;
                        pm.r(this.r0);
                        this.V = this.U + (this.d != null ? r2.c() / 32 : 0L);
                        if (hfi.a == this) {
                            hfi.a = null;
                        }
                        so3 so3Var2 = this.f;
                        if (so3Var2 != null) {
                            this.b0 = so3Var2;
                            this.f = null;
                            en3 en3Var = this.d;
                            if (en3Var != null) {
                                en3Var.d();
                            }
                            this.b0.p();
                        } else {
                            d();
                        }
                        this.d = null;
                        this.e = null;
                        this.W = 0.0f;
                        this.X = 1.0f;
                        this.a0 = false;
                        xc4.b("VoiceLive: field: paused at " + this.V + " ms, " + (this.T.size() + this.S.size()) + " words");
                        jwf jwfVar4 = this.R;
                        if (jwfVar4 != null) {
                            jwfVar4.setListening(false);
                            this.R.setPaused(true);
                        }
                        r();
                        pm.r(nwfVar3);
                        pm.i3(nwfVar3, 50L);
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
                if (w0) {
                    b = 2;
                } else {
                    w0 = true;
                    StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                    StringBuilder sb2 = new StringBuilder();
                    int[] iArr = {1000, 12000};
                    int i4 = 0;
                    while (i4 < b4) {
                        int i5 = iArr[i4];
                        hre hreVar = new hre((byte) 1);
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
                        int c = hreVar.c(19200, allocate);
                        byte[] bArr = (byte[]) hreVar.g;
                        double d = 0.0d;
                        int i8 = 0;
                        for (int i9 = jq7.d3; i9 < c / 2; i9++) {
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
                    xc4.b(sb.toString());
                }
                this.d = new en3();
                this.e = new hre((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.H = (char) 0;
                this.I = (byte) 0;
                this.J = false;
                this.n = "";
                if (this.L != null) {
                    f(true);
                }
                this.Q = rd7.g1().getBoolean("design_voice_live_field", true);
                this.S.clear();
                this.T.clear();
                this.U = 0L;
                this.W = 0.0f;
                this.X = 1.0f;
                this.a0 = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                hfi.a = this;
                pm.r(this.s0);
                pm.i3(this.s0, 250L);
                xc4.b("VoiceLive: buffering: recorder tap on");
            } else {
                b = 2;
            }
            if (this.c == b5) {
                ChatActivityEnterView chatActivityEnterView2 = this.b.a;
                if (chatActivityEnterView2.c1() || (chatActivityEnterView2.x3 && chatActivityEnterView2.W0())) {
                    this.c = b;
                    this.u0 = false;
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
                    xc4.b(sb3.toString());
                    v();
                    if (this.Q) {
                        t();
                    } else {
                        c cVar3 = this.b;
                        gla glaVar = cVar3.a.e2;
                        if (glaVar != null) {
                            if (this.h == null) {
                                this.h = new wwf(this.a, cVar3.a.N4, this);
                            }
                            View a = cVar3.a();
                            int indexOfChild = (a == null || a.getParent() != glaVar) ? -1 : glaVar.indexOfChild(a);
                            if (this.h.getParent() != glaVar || (indexOfChild >= 0 && glaVar.indexOfChild(this.h) != indexOfChild - 1)) {
                                pm.F2(this.h);
                                int indexOfChild2 = (a == null || a.getParent() != glaVar) ? -1 : glaVar.indexOfChild(a);
                                wwf wwfVar = this.h;
                                if (indexOfChild2 >= 0) {
                                    glaVar.addView(wwfVar, indexOfChild2, f2i.e(-1, -1, 80));
                                } else {
                                    glaVar.addView(wwfVar, f2i.e(-1, -1, 80));
                                    xc4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            wwf wwfVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            int i11 = eve.Je;
                            float f9 = ChatActivityEnterView.s9;
                            wwfVar2.setAccent(chatActivityEnterView3.M0(i11) | (-16777216));
                            wwf wwfVar3 = this.h;
                            TextPaint textPaint = wwfVar3.d;
                            TextPaint textPaint2 = wwfVar3.c;
                            int i12 = eve.X5;
                            ave aveVar = wwfVar3.b;
                            wwfVar3.m0 = pm.B(eve.u0(i12, aveVar)) < 0.5f;
                            int u0 = eve.u0(eve.A6, aveVar) | (-16777216);
                            wwfVar3.n0 = u0;
                            textPaint2.setColor(u0);
                            int i13 = wwfVar3.n0;
                            wwf.e2 = i13;
                            boolean z5 = wwfVar3.m0;
                            int i14 = wwfVar3.o0;
                            wwf.d2 = z5 ? im2.f(0.12f, i14, -1) : im2.f(0.32f, i14, i13);
                            wwf.f2 = pm.M(7.0f);
                            textPaint.setColor(eve.q1(wwfVar3.m0 ? 0.42f : 0.36f, wwfVar3.n0));
                            wwfVar3.p0 = Build.VERSION.SDK_INT >= 31 && yda.o() != 0;
                            wwfVar3.r = 0;
                            wwfVar3.s.setColor(wwfVar3.m0 ? 0 : 335544320);
                            wwfVar3.q0 = "";
                            wwfVar3.E1 = -1;
                            wwfVar3.r0 = null;
                            wwfVar3.u0.clear();
                            wwfVar3.a1 = true;
                            wwfVar3.J0 = 0.0f;
                            wwfVar3.I0 = 0.0f;
                            wwfVar3.K0 = 0.0f;
                            wwfVar3.L0 = 0.0f;
                            wwfVar3.N0 = -1.0f;
                            wwfVar3.M0 = -1.0f;
                            wwfVar3.P0 = -1.0f;
                            wwfVar3.R0 = false;
                            wwfVar3.setStyleIcon(null);
                            wwfVar3.S0 = false;
                            wwfVar3.V0 = false;
                            wwfVar3.D1 = null;
                            wwfVar3.V1 = false;
                            wwfVar3.F1 = false;
                            wwfVar3.J1 = null;
                            wwfVar3.K1.clear();
                            textPaint2.setShader(null);
                            wwfVar3.Y0 = 0L;
                            wwfVar3.Z0 = 0.0f;
                            wwfVar3.G0 = true;
                            wwfVar3.d1 = 0.0f;
                            wwfVar3.e1 = 0.0f;
                            wwfVar3.f1 = true;
                            wwfVar3.g1 = 1.0f;
                            wwfVar3.h1 = 0.0f;
                            wwfVar3.r1 = -1;
                            Arrays.fill(wwfVar3.s1, 0.0f);
                            wwfVar3.T = null;
                            wwfVar3.U = 0.0f;
                            wwfVar3.V = 0.0f;
                            wwfVar3.e0 = false;
                            wwfVar3.W.setEmpty();
                            wwfVar3.Q = null;
                            xy xyVar = wwfVar3.R;
                            if (xyVar == null) {
                                xyVar = new xy(wwfVar3, textPaint.getTextSize());
                                wwfVar3.R = xyVar;
                            }
                            xyVar.i(wwfVar3.O, false);
                            wwfVar3.v0 = true;
                            wwfVar3.x0 = SystemClock.uptimeMillis();
                            wwfVar3.z0 = 0L;
                            wwfVar3.l0 = 0L;
                            wwfVar3.setVisibility(0);
                            wwfVar3.invalidate();
                            xc4.b("VoiceLive: overlay shown at index " + glaVar.indexOfChild(this.h) + "/" + glaVar.getChildCount());
                        }
                    }
                    wwf wwfVar4 = this.h;
                    if (wwfVar4 != null) {
                        wwfVar4.setDetected(this.P);
                    }
                    jwf jwfVar5 = this.R;
                    if (jwfVar5 != null) {
                        jwfVar5.setDetected(this.P);
                    }
                    jwf jwfVar6 = this.R;
                    if (jwfVar6 != null && this.Q && (str = this.t0) != null) {
                        jwfVar6.setLanguage(str);
                    }
                    c();
                    DictationAsr.t0(this.v0);
                    DictationAsr.p(this.v0);
                    y();
                    pm.i3(this.r0, 1500L);
                }
            }
        }
    }

    public final int[] x(long j, long j2, String str) {
        ArrayList a = a();
        boolean[] e = e(a, this.W, this.X);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (int i = 0; i < a.size(); i++) {
            swf swfVar = (swf) a.get(i);
            long j4 = swfVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, swfVar.b - 900);
            }
            j3 = swfVar.b;
            if (!e[i]) {
                arrayList.add(B(swfVar.a));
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
                arrayList3.add(B(str.substring(i2, i3)));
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

    public final void y() {
        String a0 = DictationAsr.g0(new long[2]) ? md6.a0(null, null, 2131744743, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        wwf wwfVar = this.h;
        if (wwfVar != null) {
            wwfVar.setPlaceholder(a0);
        }
        jwf jwfVar = this.R;
        if (jwfVar == null || !this.Q) {
            return;
        }
        jwfVar.setPlaceholder(a0);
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
    public final void z(so3 so3Var, String str) {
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
        cn3 cn3Var = so3Var.o;
        int i6 = cn3Var != null ? cn3Var.q : -1;
        if (i6 < 0) {
            en3 en3Var = this.d;
            if (en3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.U;
                min = Math.min(this.T.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((swf) this.T.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.S.isEmpty();
                    long j5 = this.U;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((swf) b50.g(1, this.S)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.T.size() > i5) {
                    vd4.w(1, this.T);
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
                            ((swf) this.T.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.T.add(new swf(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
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
                cn3 cn3Var2 = so3Var.o;
                iArr = cn3Var2 == null ? cn3Var2.g : null;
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
                            swf swfVar = (swf) this.T.get(i13);
                            long j9 = this.U;
                            swfVar.b = j7 + j9;
                            j2 = j6;
                            swfVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = en3Var.c();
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
        cn3 cn3Var22 = so3Var.o;
        if (cn3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // ro3
    public final void g(String[] strArr, float[] fArr, int i) {
    }
}
