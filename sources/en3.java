// default package

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class en3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public en3(Context context, tic ticVar) {
        this.d = context.getApplicationContext();
        this.e = ticVar;
        this.c = 15000L;
        this.h = new uic();
        this.g = skb.a;
    }

    public static en3 c(cn3 cn3Var, za6 za6Var) {
        long nativeSessionNew;
        an3 an3Var = (an3) cn3Var.b;
        long h = DictationAsr.h(an3Var);
        if (h == 0) {
            return null;
        }
        en3 en3Var = new en3(cn3Var, za6Var);
        String a = an3Var.a((String) cn3Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, a.split(",")[0], qia.o() == 0 ? 2 : 4);
        en3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return en3Var;
        }
        DictationAsr.V(an3Var);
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
        DictationAsr.V((an3) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        za6 za6Var = (za6) this.f;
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
                                    Log.e("Dictation", "tinyasr: unreadable events (" + str.length() + " chars)", e);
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
                            DictationAsr.m(sb2, jSONObject.optJSONArray("open"), null);
                            DictationAsr.m(sb2, jSONObject.optJSONArray("tail"), null);
                            this.h = sb2.toString();
                            z2 = true;
                        }
                    } else if (optString.equals("commit")) {
                        DictationAsr.m(sb, jSONObject.optJSONArray("words"), null);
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
            za6Var.w++;
            if (za6Var.g > sb3.length()) {
                za6Var.g = 0;
            }
            za6Var.h = sb3.length();
            za6Var.i = str2.isEmpty();
            String trim = sb3.substring(za6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                hl.d3(new k61((Object) za6Var, za6Var.f, (Object) trim, z, (byte) 2));
                ab6 ab6Var = za6Var.x;
                long j = ab6Var.f;
                ab6Var.f = 1 + j;
                za6Var.f = j;
                za6Var.g = sb3.length();
                za6Var.q.reset();
                trim = "";
            }
            String p = DictationAsr.p(trim, str2, z5);
            if (!p.equals(za6Var.j)) {
                za6Var.j = p;
                boolean z6 = 0;
                hl.d3(new k61((Object) za6Var, za6Var.f, (Object) p, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    za6Var.b();
                    za6Var.h = i;
                    za6Var.g = i;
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

    public en3(cn3 cn3Var, za6 za6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = cn3Var;
        this.e = (an3) cn3Var.b;
        this.f = za6Var;
    }
}
