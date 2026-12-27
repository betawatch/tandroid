// default package

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dt3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public dt3(Context context, kke kkeVar) {
        this.d = context.getApplicationContext();
        this.e = kkeVar;
        this.c = 15000L;
        this.h = new lke();
        this.g = y0c.a;
    }

    public static dt3 c(t63 t63Var, tl6 tl6Var) {
        long nativeSessionNew;
        ys3 ys3Var = (ys3) t63Var.b;
        long n = DictationAsr.n(ys3Var);
        if (n == 0) {
            return null;
        }
        dt3 dt3Var = new dt3(t63Var, tl6Var);
        String a = ys3Var.a((String) t63Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, a.split(",")[0], DictationAsr.P() ? 4 : 2, !DictationAsr.P());
        dt3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return dt3Var;
        }
        DictationAsr.s0(ys3Var);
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
        DictationAsr.s0((ys3) this.e);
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
        tl6 tl6Var = (tl6) this.f;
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
                                    mk4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
            tl6Var.w++;
            if (tl6Var.g > sb3.length()) {
                tl6Var.g = 0;
            }
            tl6Var.h = sb3.length();
            tl6Var.i = str2.isEmpty();
            String trim = sb3.substring(tl6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                an.h3(new g91((Object) tl6Var, tl6Var.f, (Object) trim, z, (byte) 2));
                ul6 ul6Var = tl6Var.x;
                long j = ul6Var.f;
                ul6Var.f = 1 + j;
                tl6Var.f = j;
                tl6Var.g = sb3.length();
                tl6Var.q.reset();
                trim = "";
            }
            String w = DictationAsr.w(trim, str2, z5);
            if (!w.equals(tl6Var.j)) {
                tl6Var.j = w;
                boolean z6 = 0;
                an.h3(new g91((Object) tl6Var, tl6Var.f, (Object) w, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    tl6Var.b();
                    tl6Var.h = i;
                    tl6Var.g = i;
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

    public dt3(t63 t63Var, tl6 tl6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = t63Var;
        this.e = (ys3) t63Var.b;
        this.f = tl6Var;
    }
}
