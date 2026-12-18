// default package

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ds3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public ds3(Context context, uyc uycVar) {
        this.d = context.getApplicationContext();
        this.e = uycVar;
        this.c = 15000L;
        this.h = new vyc();
        this.g = dzb.a;
    }

    public static ds3 c(re3 re3Var, qk6 qk6Var) {
        long nativeSessionNew;
        yr3 yr3Var = (yr3) re3Var.b;
        long h = DictationAsr.h(yr3Var);
        if (h == 0) {
            return null;
        }
        ds3 ds3Var = new ds3(re3Var, qk6Var);
        String a = yr3Var.a((String) re3Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, a.split(",")[0], DictationAsr.F() ? 4 : 2, !DictationAsr.F());
        ds3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return ds3Var;
        }
        DictationAsr.h0(yr3Var);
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
        DictationAsr.h0((yr3) this.e);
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
        qk6 qk6Var = (qk6) this.f;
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
                                    pj4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
                            this.a = DictationAsr.z(jSONObject.optJSONArray("open"), jSONObject.optJSONArray("tail"));
                            DictationAsr.n(sb2, jSONObject.optJSONArray("open"), null, 0);
                            DictationAsr.n(sb2, jSONObject.optJSONArray("tail"), null, 0);
                            this.h = sb2.toString();
                            z2 = true;
                        }
                    } else if (optString.equals("commit")) {
                        DictationAsr.n(sb, jSONObject.optJSONArray("words"), null, 0);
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
            qk6Var.w++;
            if (qk6Var.g > sb3.length()) {
                qk6Var.g = 0;
            }
            qk6Var.h = sb3.length();
            qk6Var.i = str2.isEmpty();
            String trim = sb3.substring(qk6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                cm.f3(new m81((Object) qk6Var, qk6Var.f, (Object) trim, z, (byte) 2));
                rk6 rk6Var = qk6Var.x;
                long j = rk6Var.f;
                rk6Var.f = 1 + j;
                qk6Var.f = j;
                qk6Var.g = sb3.length();
                qk6Var.q.reset();
                trim = "";
            }
            String q = DictationAsr.q(trim, str2, z5);
            if (!q.equals(qk6Var.j)) {
                qk6Var.j = q;
                boolean z6 = 0;
                cm.f3(new m81((Object) qk6Var, qk6Var.f, (Object) q, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    qk6Var.b();
                    qk6Var.h = i;
                    qk6Var.g = i;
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

    public ds3(re3 re3Var, qk6 qk6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = re3Var;
        this.e = (yr3) re3Var.b;
        this.f = qk6Var;
    }
}
