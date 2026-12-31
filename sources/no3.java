// default package

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class no3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public no3(Context context, umf umfVar) {
        this.d = context.getApplicationContext();
        this.e = umfVar;
        this.c = 15000L;
        this.h = new vmf();
        this.g = xjb.a;
    }

    public static no3 c(oh2 oh2Var, dc6 dc6Var) {
        long nativeSessionNew;
        io3 io3Var = (io3) oh2Var.b;
        long n = DictationAsr.n(io3Var);
        if (n == 0) {
            return null;
        }
        no3 no3Var = new no3(oh2Var, dc6Var);
        String a = io3Var.a((String) oh2Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, a.split(",")[0], DictationAsr.P() ? 4 : 2, !DictationAsr.P());
        no3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return no3Var;
        }
        DictationAsr.s0(io3Var);
        return null;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j == 0) {
            return;
        }
        nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
        b(nativeSessionFinish);
        DictationAsr.nativeSessionFree(this.c);
        this.c = 0L;
        DictationAsr.s0((io3) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        dc6 dc6Var = (dc6) this.f;
        StringBuilder sb = (StringBuilder) this.g;
        if (str == null || str.length() <= 2) {
            return;
        }
        boolean z4 = this.b;
        try {
            JSONArray jSONArray = new JSONArray(str);
            z2 = false;
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String optString = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
                    int hashCode = optString.hashCode();
                    z = true;
                    if (hashCode != -1354815177) {
                        if (hashCode != -792934015) {
                            if (hashCode == 100619) {
                                try {
                                    if (optString.equals("eou") && jSONObject.optDouble("p") > 0.5d) {
                                        z4 = true;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    qe4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
                                    z3 = z4;
                                    if (z2) {
                                    }
                                    i = 0;
                                    this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                                    if (z3) {
                                    }
                                }
                            } else {
                                continue;
                            }
                        } else if (optString.equals("partial")) {
                            StringBuilder sb2 = new StringBuilder();
                            this.a = DictationAsr.J(jSONObject.optJSONArray("open"), jSONObject.optJSONArray("tail"));
                            DictationAsr.t(sb2, jSONObject.optJSONArray("open"), null, 0);
                            DictationAsr.t(sb2, jSONObject.optJSONArray("tail"), null, 0);
                            this.h = sb2.toString();
                            z2 = true;
                        }
                    } else if (optString.equals("commit")) {
                        DictationAsr.t(sb, jSONObject.optJSONArray("words"), null, 0);
                        z2 = true;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
            }
            z = true;
        } catch (Exception e3) {
            e = e3;
            z = true;
            z2 = false;
        }
        z3 = z4;
        if (z2) {
            String sb3 = sb.toString();
            String str2 = (String) this.h;
            boolean z5 = this.a;
            dc6Var.w++;
            if (dc6Var.g > sb3.length()) {
                dc6Var.g = 0;
            }
            dc6Var.h = sb3.length();
            dc6Var.i = str2.isEmpty();
            String trim = sb3.substring(dc6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                pm.h3(new q71((Object) dc6Var, dc6Var.f, (Object) trim, z, (byte) 2));
                ec6 ec6Var = dc6Var.x;
                long j = ec6Var.f;
                ec6Var.f = 1 + j;
                dc6Var.f = j;
                dc6Var.g = sb3.length();
                dc6Var.q.reset();
                trim = "";
            }
            String w = DictationAsr.w(trim, str2, z5);
            if (!w.equals(dc6Var.j)) {
                dc6Var.j = w;
                boolean z6 = 0;
                pm.h3(new q71((Object) dc6Var, dc6Var.f, (Object) w, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    dc6Var.b();
                    dc6Var.h = i;
                    dc6Var.g = i;
                    return;
                }
                return;
            }
        }
        i = 0;
        this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
        if (z3) {
        }
    }

    public no3(oh2 oh2Var, dc6 dc6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = oh2Var;
        this.e = (io3) oh2Var.b;
        this.f = dc6Var;
    }
}
