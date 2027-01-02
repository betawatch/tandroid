// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cn3 {
    public final en3 a;
    public final ym3 b;
    public final String c;
    public final xg d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public bn3 h;
    public int i;
    public final int j;
    public final int k;
    public String l;
    public int m;
    public boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public volatile int q;
    public jo3 r;
    public wm3 s;

    public cn3(en3 en3Var, qg2 qg2Var, bn3 bn3Var, xg xgVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = en3Var;
        this.b = (ym3) qg2Var.b;
        this.c = (String) qg2Var.c;
        this.d = xgVar;
        if (bn3Var != null && !TextUtils.isEmpty(bn3Var.a)) {
            sb.append(bn3Var.a);
            int[] iArr = bn3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = tm6.i(iArr[i], i, 1, this.f);
            }
            this.g = bn3Var.b;
            this.h = bn3Var;
            this.q = bn3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str) {
        boolean z;
        if (str == null || str.length() <= 2) {
            return;
        }
        boolean z2 = false;
        try {
            JSONArray jSONArray = new JSONArray(str);
            z = false;
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String optString = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
                    int hashCode = optString.hashCode();
                    StringBuilder sb = this.e;
                    ArrayList arrayList = this.f;
                    if (hashCode != -1354815177) {
                        if (hashCode != -792934015) {
                            if (hashCode == 1094496948 && optString.equals("replace")) {
                                sb.setLength(this.j);
                                while (arrayList.size() > this.k) {
                                    arrayList.remove(arrayList.size() - 1);
                                }
                                DictationAsr.t(sb, jSONObject.optJSONArray("words"), arrayList, this.i);
                                z = true;
                            }
                        } else if (optString.equals("partial")) {
                            StringBuilder sb2 = new StringBuilder();
                            this.n = DictationAsr.J(jSONObject.optJSONArray("open"), jSONObject.optJSONArray("tail"));
                            DictationAsr.t(sb2, jSONObject.optJSONArray("open"), null, 0);
                            this.m = sb2.length();
                            DictationAsr.t(sb2, jSONObject.optJSONArray("tail"), null, 0);
                            this.l = sb2.toString();
                            z = true;
                        }
                    } else if (optString.equals("commit")) {
                        DictationAsr.t(sb, jSONObject.optJSONArray("words"), arrayList, this.i);
                        z = true;
                    }
                } catch (Exception e) {
                    e = e;
                    z2 = z;
                    xc4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
                    z = z2;
                    if (z) {
                    }
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (z) {
            return;
        }
        b(null);
    }

    public final void b(final Runnable runnable) {
        final String sb = this.e.toString();
        final String str = this.l;
        final boolean z = this.n;
        final int i = this.m;
        final int max = Math.max(0, this.q);
        final String w = DictationAsr.w(sb, str, z);
        int size = this.f.size();
        final int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) this.f.get(i2)).intValue();
        }
        pm.h3(new Runnable() { // from class: an3
            @Override // java.lang.Runnable
            public final void run() {
                cn3 cn3Var = cn3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str2 = w;
                String str3 = sb;
                String str4 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (cn3Var.p) {
                    return;
                }
                cn3Var.g = iArr2;
                if (i3 > 0 && !str2.isEmpty()) {
                    cn3Var.h = new bn3(i3, str2, iArr2);
                }
                xg xgVar = cn3Var.d;
                so3 so3Var = (so3) xgVar.c;
                int i5 = xgVar.b;
                qg2 qg2Var = (qg2) xgVar.d;
                if (!so3Var.i && i5 == so3Var.s) {
                    String w2 = DictationAsr.w(str3, str4, z2);
                    so3Var.r = w2;
                    if (!w2.trim().isEmpty() && (!so3Var.D || so3Var.h)) {
                        so3Var.n((String) qg2Var.c);
                    }
                    int length = i4 <= 0 ? str3.length() : DictationAsr.w(str3, str4.substring(0, i4), z2).length();
                    if (!so3Var.h) {
                        so3Var.d.m(length, so3Var.r);
                    }
                }
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
