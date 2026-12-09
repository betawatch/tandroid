// default package

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bp3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public bp3(Context context, nnc nncVar) {
        this.d = context.getApplicationContext();
        this.e = nncVar;
        this.c = 15000L;
        this.h = new onc();
        this.g = ipb.a;
    }

    public static bp3 c(xo3 xo3Var, me6 me6Var) {
        long nativeSessionNew;
        vo3 vo3Var = (vo3) xo3Var.b;
        long h = DictationAsr.h(vo3Var);
        if (h == 0) {
            return null;
        }
        bp3 bp3Var = new bp3(xo3Var, me6Var);
        String a = vo3Var.a((String) xo3Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, a.split(",")[0], DictationAsr.D() ? 4 : 2, !DictationAsr.D());
        bp3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return bp3Var;
        }
        DictationAsr.d0(vo3Var);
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
        DictationAsr.d0((vo3) this.e);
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
        me6 me6Var = (me6) this.f;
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
                                    mf4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
            me6Var.w++;
            if (me6Var.g > sb3.length()) {
                me6Var.g = 0;
            }
            me6Var.h = sb3.length();
            me6Var.i = str2.isEmpty();
            String trim = sb3.substring(me6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                bm.f3(new s71((Object) me6Var, me6Var.f, (Object) trim, z, (byte) 2));
                ne6 ne6Var = me6Var.x;
                long j = ne6Var.f;
                ne6Var.f = 1 + j;
                me6Var.f = j;
                me6Var.g = sb3.length();
                me6Var.q.reset();
                trim = "";
            }
            String q = DictationAsr.q(trim, str2, z5);
            if (!q.equals(me6Var.j)) {
                me6Var.j = q;
                boolean z6 = 0;
                bm.f3(new s71((Object) me6Var, me6Var.f, (Object) q, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    me6Var.b();
                    me6Var.h = i;
                    me6Var.g = i;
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

    public bp3(xo3 xo3Var, me6 me6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = xo3Var;
        this.e = (vo3) xo3Var.b;
        this.f = me6Var;
    }
}
