// default package

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class so3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public so3(Context context, wkc wkcVar) {
        this.d = context.getApplicationContext();
        this.e = wkcVar;
        this.c = 15000L;
        this.h = new xkc();
        this.g = rmb.a;
    }

    public static so3 c(oo3 oo3Var, tc6 tc6Var) {
        long nativeSessionNew;
        mo3 mo3Var = (mo3) oo3Var.b;
        long h = DictationAsr.h(mo3Var);
        if (h == 0) {
            return null;
        }
        so3 so3Var = new so3(oo3Var, tc6Var);
        String a = mo3Var.a((String) oo3Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, a.split(",")[0], DictationAsr.B() ? 4 : 2, !DictationAsr.B());
        so3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return so3Var;
        }
        DictationAsr.a0(mo3Var);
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
        DictationAsr.a0((mo3) this.e);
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
        tc6 tc6Var = (tc6) this.f;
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
                                    ve4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
                            this.a = DictationAsr.w(jSONObject.optJSONArray("open"), jSONObject.optJSONArray("tail"));
                            DictationAsr.m(sb2, jSONObject.optJSONArray("open"), null, 0);
                            DictationAsr.m(sb2, jSONObject.optJSONArray("tail"), null, 0);
                            this.h = sb2.toString();
                            z2 = true;
                        }
                    } else if (optString.equals("commit")) {
                        DictationAsr.m(sb, jSONObject.optJSONArray("words"), null, 0);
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
            tc6Var.w++;
            if (tc6Var.g > sb3.length()) {
                tc6Var.g = 0;
            }
            tc6Var.h = sb3.length();
            tc6Var.i = str2.isEmpty();
            String trim = sb3.substring(tc6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                pl.e3(new i71((Object) tc6Var, tc6Var.f, (Object) trim, z, (byte) 2));
                uc6 uc6Var = tc6Var.x;
                long j = uc6Var.f;
                uc6Var.f = 1 + j;
                tc6Var.f = j;
                tc6Var.g = sb3.length();
                tc6Var.q.reset();
                trim = "";
            }
            String p = DictationAsr.p(trim, str2, z5);
            if (!p.equals(tc6Var.j)) {
                tc6Var.j = p;
                boolean z6 = 0;
                pl.e3(new i71((Object) tc6Var, tc6Var.f, (Object) p, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    tc6Var.b();
                    tc6Var.h = i;
                    tc6Var.g = i;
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

    public so3(oo3 oo3Var, tc6 tc6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = oo3Var;
        this.e = (mo3) oo3Var.b;
        this.f = tc6Var;
    }
}
