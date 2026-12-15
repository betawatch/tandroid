// default package

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pp3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public pp3(Context context, fpc fpcVar) {
        this.d = context.getApplicationContext();
        this.e = fpcVar;
        this.c = 15000L;
        this.h = new gpc();
        this.g = arb.a;
    }

    public static pp3 c(lp3 lp3Var, kf6 kf6Var) {
        long nativeSessionNew;
        jp3 jp3Var = (jp3) lp3Var.b;
        long h = DictationAsr.h(jp3Var);
        if (h == 0) {
            return null;
        }
        pp3 pp3Var = new pp3(lp3Var, kf6Var);
        String a = jp3Var.a((String) lp3Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, a.split(",")[0], DictationAsr.F() ? 4 : 2, !DictationAsr.F());
        pp3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return pp3Var;
        }
        DictationAsr.h0(jp3Var);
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
        DictationAsr.h0((jp3) this.e);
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
        kf6 kf6Var = (kf6) this.f;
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
                                    cg4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
            kf6Var.w++;
            if (kf6Var.g > sb3.length()) {
                kf6Var.g = 0;
            }
            kf6Var.h = sb3.length();
            kf6Var.i = str2.isEmpty();
            String trim = sb3.substring(kf6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                bm.f3(new v71((Object) kf6Var, kf6Var.f, (Object) trim, z, (byte) 2));
                lf6 lf6Var = kf6Var.x;
                long j = lf6Var.f;
                lf6Var.f = 1 + j;
                kf6Var.f = j;
                kf6Var.g = sb3.length();
                kf6Var.q.reset();
                trim = "";
            }
            String q = DictationAsr.q(trim, str2, z5);
            if (!q.equals(kf6Var.j)) {
                kf6Var.j = q;
                boolean z6 = 0;
                bm.f3(new v71((Object) kf6Var, kf6Var.f, (Object) q, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    kf6Var.b();
                    kf6Var.h = i;
                    kf6Var.g = i;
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

    public pp3(lp3 lp3Var, kf6 kf6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = lp3Var;
        this.e = (jp3) lp3Var.b;
        this.f = kf6Var;
    }
}
