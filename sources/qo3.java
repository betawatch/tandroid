// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qo3 {
    public final so3 a;
    public final lo3 b;
    public final String c;
    public final jf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public po3 h;
    public int i;
    public String j;
    public int k;
    public boolean l;
    public volatile boolean m;
    public volatile boolean n;
    public volatile int o;
    public volatile String p;
    public vp3 q;

    public qo3(so3 so3Var, no3 no3Var, po3 po3Var, jf jfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.j = "";
        this.o = -1;
        this.a = so3Var;
        this.b = (lo3) no3Var.b;
        this.c = (String) no3Var.c;
        this.d = jfVar;
        if (po3Var == null || TextUtils.isEmpty(po3Var.a)) {
            return;
        }
        sb.append(po3Var.a);
        int[] iArr = po3Var.b;
        int length = iArr.length;
        int i = 0;
        while (i < length) {
            i = ig4.g(iArr[i], i, 1, this.f);
        }
        this.g = po3Var.b;
        this.h = po3Var;
        this.o = po3Var.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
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
                    if (hashCode != -1613589672) {
                        if (hashCode != -1354815177) {
                            if (hashCode == -792934015 && optString.equals("partial")) {
                                StringBuilder sb = new StringBuilder();
                                this.l = DictationAsr.w(jSONObject.optJSONArray("open"), jSONObject.optJSONArray("tail"));
                                DictationAsr.m(sb, jSONObject.optJSONArray("open"), null, 0);
                                this.k = sb.length();
                                DictationAsr.m(sb, jSONObject.optJSONArray("tail"), null, 0);
                                this.j = sb.toString();
                                z = true;
                            }
                        } else if (optString.equals("commit")) {
                            DictationAsr.m(this.e, jSONObject.optJSONArray("words"), this.f, this.i);
                            z = true;
                        }
                    } else if (optString.equals("language")) {
                        String optString2 = jSONObject.optString("lang");
                        ue4.b("Dictation: tinyasr: language → " + optString2);
                        if (!TextUtils.isEmpty(optString2)) {
                            this.p = DictationAsr.n(optString2);
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    z2 = z;
                    ue4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
        final String str = this.j;
        final boolean z = this.l;
        final int i = this.k;
        final int max = Math.max(0, this.o);
        final String p = DictationAsr.p(sb, str, z);
        int size = this.f.size();
        final int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) this.f.get(i2)).intValue();
        }
        ol.d3(new Runnable() { // from class: oo3
            @Override // java.lang.Runnable
            public final void run() {
                qo3 qo3Var = qo3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str2 = p;
                String str3 = sb;
                String str4 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (qo3Var.n) {
                    return;
                }
                qo3Var.g = iArr2;
                if (i3 > 0 && !str2.isEmpty()) {
                    qo3Var.h = new po3(i3, str2, iArr2);
                }
                jf jfVar = qo3Var.d;
                dq3 dq3Var = (dq3) jfVar.c;
                int i5 = jfVar.b;
                no3 no3Var = (no3) jfVar.d;
                if (!dq3Var.i && i5 == dq3Var.s) {
                    String p2 = DictationAsr.p(str3, str4, z2);
                    dq3Var.r = p2;
                    if (!p2.trim().isEmpty()) {
                        qo3 qo3Var2 = dq3Var.o;
                        String str5 = qo3Var2 != null ? qo3Var2.p : null;
                        if (str5 == null) {
                            str5 = no3Var.t();
                        }
                        dq3Var.m(str5);
                    }
                    int length = i4 <= 0 ? str3.length() : DictationAsr.p(str3, str4.substring(0, i4), z2).length();
                    if (!dq3Var.h) {
                        dq3Var.d.h(length, dq3Var.r);
                    }
                }
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
