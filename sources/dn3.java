// default package

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dn3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public dn3(Context context, umf umfVar) {
        this.d = context.getApplicationContext();
        this.e = umfVar;
        this.c = 15000L;
        this.h = new vmf();
        this.g = peb.a;
    }

    public static dn3 c(qg2 qg2Var, ba6 ba6Var) {
        long nativeSessionNew;
        ym3 ym3Var = (ym3) qg2Var.b;
        long n = DictationAsr.n(ym3Var);
        if (n == 0) {
            return null;
        }
        dn3 dn3Var = new dn3(qg2Var, ba6Var);
        String str = (String) qg2Var.c;
        ym3Var.getClass();
        nativeSessionNew = DictationAsr.nativeSessionNew(n, DictationAsr.K0(ym3Var, str), DictationAsr.O() ? 4 : 2, !DictationAsr.O());
        dn3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return dn3Var;
        }
        DictationAsr.s0(ym3Var);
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
        DictationAsr.s0((ym3) this.e);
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
        ba6 ba6Var = (ba6) this.f;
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
                                    xc4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
            ba6Var.w++;
            if (ba6Var.g > sb3.length()) {
                ba6Var.g = 0;
            }
            ba6Var.h = sb3.length();
            ba6Var.i = str2.isEmpty();
            String trim = sb3.substring(ba6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                pm.h3(new k71((Object) ba6Var, ba6Var.f, (Object) trim, z, (byte) 2));
                ca6 ca6Var = ba6Var.x;
                long j = ca6Var.f;
                ca6Var.f = 1 + j;
                ba6Var.f = j;
                ba6Var.g = sb3.length();
                ba6Var.q.reset();
                trim = "";
            }
            String w = DictationAsr.w(trim, str2, z5);
            if (!w.equals(ba6Var.j)) {
                ba6Var.j = w;
                boolean z6 = 0;
                pm.h3(new k71((Object) ba6Var, ba6Var.f, (Object) w, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    ba6Var.b();
                    ba6Var.h = i;
                    ba6Var.g = i;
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

    public dn3(qg2 qg2Var, ba6 ba6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = qg2Var;
        this.e = (ym3) qg2Var.b;
        this.f = ba6Var;
    }
}
