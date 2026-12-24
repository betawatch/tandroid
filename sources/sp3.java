// default package

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sp3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public sp3(Context context, msc mscVar) {
        this.d = context.getApplicationContext();
        this.e = mscVar;
        this.c = 15000L;
        this.h = new nsc();
        this.g = itb.a;
    }

    public static sp3 c(ue3 ue3Var, yf6 yf6Var) {
        long nativeSessionNew;
        np3 np3Var = (np3) ue3Var.b;
        long n = DictationAsr.n(np3Var);
        if (n == 0) {
            return null;
        }
        sp3 sp3Var = new sp3(ue3Var, yf6Var);
        String a = np3Var.a((String) ue3Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(n, a, a.split(",")[0], DictationAsr.P() ? 4 : 2, !DictationAsr.P());
        sp3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return sp3Var;
        }
        DictationAsr.s0(np3Var);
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
        DictationAsr.s0((np3) this.e);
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
        yf6 yf6Var = (yf6) this.f;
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
            yf6Var.w++;
            if (yf6Var.g > sb3.length()) {
                yf6Var.g = 0;
            }
            yf6Var.h = sb3.length();
            yf6Var.i = str2.isEmpty();
            String trim = sb3.substring(yf6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                bm.g3(new s71((Object) yf6Var, yf6Var.f, (Object) trim, z, (byte) 2));
                zf6 zf6Var = yf6Var.x;
                long j = zf6Var.f;
                zf6Var.f = 1 + j;
                yf6Var.f = j;
                yf6Var.g = sb3.length();
                yf6Var.q.reset();
                trim = "";
            }
            String w = DictationAsr.w(trim, str2, z5);
            if (!w.equals(yf6Var.j)) {
                yf6Var.j = w;
                boolean z6 = 0;
                bm.g3(new s71((Object) yf6Var, yf6Var.f, (Object) w, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    yf6Var.b();
                    yf6Var.h = i;
                    yf6Var.g = i;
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

    public sp3(ue3 ue3Var, yf6 yf6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = ue3Var;
        this.e = (np3) ue3Var.b;
        this.f = yf6Var;
    }
}
