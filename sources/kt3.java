// default package

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kt3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public kt3(Context context, f1d f1dVar) {
        this.d = context.getApplicationContext();
        this.e = f1dVar;
        this.c = 15000L;
        this.h = new g1d();
        this.g = f1c.a;
    }

    public static kt3 c(b73 b73Var, zl6 zl6Var) {
        long nativeSessionNew;
        ft3 ft3Var = (ft3) b73Var.b;
        long n = DictationAsr.n(ft3Var);
        if (n == 0) {
            return null;
        }
        kt3 kt3Var = new kt3(b73Var, zl6Var);
        String a = ft3Var.a((String) b73Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, a.split(",")[0], DictationAsr.P() ? 4 : 2, !DictationAsr.P());
        kt3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return kt3Var;
        }
        DictationAsr.s0(ft3Var);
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
        DictationAsr.s0((ft3) this.e);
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
        zl6 zl6Var = (zl6) this.f;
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
                                    tk4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
            zl6Var.w++;
            if (zl6Var.g > sb3.length()) {
                zl6Var.g = 0;
            }
            zl6Var.h = sb3.length();
            zl6Var.i = str2.isEmpty();
            String trim = sb3.substring(zl6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                cn.g3(new m91((Object) zl6Var, zl6Var.f, (Object) trim, z, (byte) 2));
                am6 am6Var = zl6Var.x;
                long j = am6Var.f;
                am6Var.f = 1 + j;
                zl6Var.f = j;
                zl6Var.g = sb3.length();
                zl6Var.q.reset();
                trim = "";
            }
            String w = DictationAsr.w(trim, str2, z5);
            if (!w.equals(zl6Var.j)) {
                zl6Var.j = w;
                boolean z6 = 0;
                cn.g3(new m91((Object) zl6Var, zl6Var.f, (Object) w, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    zl6Var.b();
                    zl6Var.h = i;
                    zl6Var.g = i;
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

    public kt3(b73 b73Var, zl6 zl6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = b73Var;
        this.e = (ft3) b73Var.b;
        this.f = zl6Var;
    }
}
