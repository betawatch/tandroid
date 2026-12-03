// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ro3 {
    public final to3 a;
    public final mo3 b;
    public final String c;
    public final kf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public qo3 h;
    public int i;
    public String j;
    public int k;
    public boolean l;
    public volatile boolean m;
    public volatile boolean n;
    public volatile int o;
    public volatile String p;
    public wp3 q;

    public ro3(to3 to3Var, oo3 oo3Var, qo3 qo3Var, kf kfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.j = "";
        this.o = -1;
        this.a = to3Var;
        this.b = (mo3) oo3Var.b;
        this.c = (String) oo3Var.c;
        this.d = kfVar;
        if (qo3Var == null || TextUtils.isEmpty(qo3Var.a)) {
            return;
        }
        sb.append(qo3Var.a);
        int[] iArr = qo3Var.b;
        int length = iArr.length;
        int i = 0;
        while (i < length) {
            i = en4.g(iArr[i], i, 1, this.f);
        }
        this.g = qo3Var.b;
        this.h = qo3Var;
        this.o = qo3Var.c;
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
                        ve4.b("Dictation: tinyasr: language → " + optString2);
                        if (!TextUtils.isEmpty(optString2)) {
                            this.p = DictationAsr.n(optString2);
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    z2 = z;
                    ve4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
        pl.e3(new Runnable() { // from class: po3
            @Override // java.lang.Runnable
            public final void run() {
                ro3 ro3Var = ro3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str2 = p;
                String str3 = sb;
                String str4 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (ro3Var.n) {
                    return;
                }
                ro3Var.g = iArr2;
                if (i3 > 0 && !str2.isEmpty()) {
                    ro3Var.h = new qo3(i3, str2, iArr2);
                }
                kf kfVar = ro3Var.d;
                eq3 eq3Var = (eq3) kfVar.c;
                int i5 = kfVar.b;
                oo3 oo3Var = (oo3) kfVar.d;
                if (!eq3Var.i && i5 == eq3Var.s) {
                    String p2 = DictationAsr.p(str3, str4, z2);
                    eq3Var.r = p2;
                    if (!p2.trim().isEmpty()) {
                        ro3 ro3Var2 = eq3Var.o;
                        String str5 = ro3Var2 != null ? ro3Var2.p : null;
                        if (str5 == null) {
                            str5 = oo3Var.t();
                        }
                        eq3Var.m(str5);
                    }
                    int length = i4 <= 0 ? str3.length() : DictationAsr.p(str3, str4.substring(0, i4), z2).length();
                    if (!eq3Var.h) {
                        eq3Var.d.h(length, eq3Var.r);
                    }
                }
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
