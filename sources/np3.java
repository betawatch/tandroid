// default package

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class np3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public np3(Context context, woc wocVar) {
        this.d = context.getApplicationContext();
        this.e = wocVar;
        this.c = 15000L;
        this.h = new xoc();
        this.g = pqb.a;
    }

    public static np3 c(jp3 jp3Var, hf6 hf6Var) {
        long nativeSessionNew;
        hp3 hp3Var = (hp3) jp3Var.b;
        long h = DictationAsr.h(hp3Var);
        if (h == 0) {
            return null;
        }
        np3 np3Var = new np3(jp3Var, hf6Var);
        String a = hp3Var.a((String) jp3Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, a.split(",")[0], DictationAsr.D() ? 4 : 2, !DictationAsr.D());
        np3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return np3Var;
        }
        DictationAsr.e0(hp3Var);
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
        DictationAsr.e0((hp3) this.e);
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
        hf6 hf6Var = (hf6) this.f;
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
                                    zf4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
                            this.a = DictationAsr.y(jSONObject.optJSONArray("open"), jSONObject.optJSONArray("tail"));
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
            hf6Var.w++;
            if (hf6Var.g > sb3.length()) {
                hf6Var.g = 0;
            }
            hf6Var.h = sb3.length();
            hf6Var.i = str2.isEmpty();
            String trim = sb3.substring(hf6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                bm.f3(new v71((Object) hf6Var, hf6Var.f, (Object) trim, z, (byte) 2));
                if6 if6Var = hf6Var.x;
                long j = if6Var.f;
                if6Var.f = 1 + j;
                hf6Var.f = j;
                hf6Var.g = sb3.length();
                hf6Var.q.reset();
                trim = "";
            }
            String q = DictationAsr.q(trim, str2, z5);
            if (!q.equals(hf6Var.j)) {
                hf6Var.j = q;
                boolean z6 = 0;
                bm.f3(new v71((Object) hf6Var, hf6Var.f, (Object) q, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    hf6Var.b();
                    hf6Var.h = i;
                    hf6Var.g = i;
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

    public np3(jp3 jp3Var, hf6 hf6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = jp3Var;
        this.e = (hp3) jp3Var.b;
        this.f = hf6Var;
    }
}
