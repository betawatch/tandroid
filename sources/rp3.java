// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rp3 {
    public final tp3 a;
    public final np3 b;
    public final String c;
    public final wf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public qp3 h;
    public int i;
    public final int j;
    public final int k;
    public String l;
    public int m;
    public boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public volatile int q;
    public volatile String r;
    public wq3 s;
    public lp3 t;

    public rp3(tp3 tp3Var, ue3 ue3Var, qp3 qp3Var, wf wfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = tp3Var;
        this.b = (np3) ue3Var.b;
        this.c = (String) ue3Var.c;
        this.d = wfVar;
        if (qp3Var != null && !TextUtils.isEmpty(qp3Var.a)) {
            sb.append(qp3Var.a);
            int[] iArr = qp3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = ho4.g(iArr[i], i, 1, this.f);
            }
            this.g = qp3Var.b;
            this.h = qp3Var;
            this.q = qp3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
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
                    switch (optString.hashCode()) {
                        case -1613589672:
                            if (!optString.equals("language")) {
                                break;
                            } else {
                                String optString2 = jSONObject.optString("lang");
                                zf4.b("Dictation: tinyasr: language → " + optString2);
                                if (TextUtils.isEmpty(optString2)) {
                                    break;
                                } else {
                                    this.r = DictationAsr.u(optString2);
                                    continue;
                                }
                            }
                        case -1354815177:
                            if (optString.equals("commit")) {
                                DictationAsr.t(this.e, jSONObject.optJSONArray("words"), this.f, this.i);
                                break;
                            } else {
                                break;
                            }
                        case -792934015:
                            if (optString.equals("partial")) {
                                StringBuilder sb = new StringBuilder();
                                this.n = DictationAsr.J(jSONObject.optJSONArray("open"), jSONObject.optJSONArray("tail"));
                                DictationAsr.t(sb, jSONObject.optJSONArray("open"), null, 0);
                                this.m = sb.length();
                                DictationAsr.t(sb, jSONObject.optJSONArray("tail"), null, 0);
                                this.l = sb.toString();
                                break;
                            } else {
                                break;
                            }
                        case 1094496948:
                            if (optString.equals("replace")) {
                                this.e.setLength(this.j);
                                while (this.f.size() > this.k) {
                                    ArrayList arrayList = this.f;
                                    arrayList.remove(arrayList.size() - 1);
                                }
                                DictationAsr.t(this.e, jSONObject.optJSONArray("words"), this.f, this.i);
                                break;
                            } else {
                                break;
                            }
                    }
                    z = true;
                } catch (Exception e) {
                    e = e;
                    z2 = z;
                    zf4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
        bm.g3(new Runnable() { // from class: pp3
            @Override // java.lang.Runnable
            public final void run() {
                rp3 rp3Var = rp3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str2 = w;
                String str3 = sb;
                String str4 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (rp3Var.p) {
                    return;
                }
                rp3Var.g = iArr2;
                if (i3 > 0 && !str2.isEmpty()) {
                    rp3Var.h = new qp3(i3, str2, iArr2);
                }
                wf wfVar = rp3Var.d;
                fr3 fr3Var = (fr3) wfVar.c;
                int i5 = wfVar.b;
                ue3 ue3Var = (ue3) wfVar.d;
                if (!fr3Var.i && i5 == fr3Var.s) {
                    String w2 = DictationAsr.w(str3, str4, z2);
                    fr3Var.r = w2;
                    if (!w2.trim().isEmpty()) {
                        rp3 rp3Var2 = fr3Var.o;
                        String str5 = rp3Var2 != null ? rp3Var2.r : null;
                        if (str5 == null) {
                            str5 = ue3Var.s();
                        }
                        fr3Var.n(str5);
                    }
                    int length = i4 <= 0 ? str3.length() : DictationAsr.w(str3, str4.substring(0, i4), z2).length();
                    if (!fr3Var.h) {
                        fr3Var.d.h(length, fr3Var.r);
                    }
                }
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
