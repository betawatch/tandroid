// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mo3 {
    public final oo3 a;
    public final io3 b;
    public final String c;
    public final ug d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public lo3 h;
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
    public sp3 s;
    public go3 t;

    public mo3(oo3 oo3Var, oh2 oh2Var, lo3 lo3Var, ug ugVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = oo3Var;
        this.b = (io3) oh2Var.b;
        this.c = (String) oh2Var.c;
        this.d = ugVar;
        if (lo3Var != null && !TextUtils.isEmpty(lo3Var.a)) {
            sb.append(lo3Var.a);
            int[] iArr = lo3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = zo6.h(iArr[i], i, 1, this.f);
            }
            this.g = lo3Var.b;
            this.h = lo3Var;
            this.q = lo3Var.c;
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
                                qe4.b("Dictation: tinyasr: language → " + optString2);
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
                    qe4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
        pm.h3(new Runnable() { // from class: ko3
            @Override // java.lang.Runnable
            public final void run() {
                mo3 mo3Var = mo3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str2 = w;
                String str3 = sb;
                String str4 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (mo3Var.p) {
                    return;
                }
                mo3Var.g = iArr2;
                if (i3 > 0 && !str2.isEmpty()) {
                    mo3Var.h = new lo3(i3, str2, iArr2);
                }
                ug ugVar = mo3Var.d;
                bq3 bq3Var = (bq3) ugVar.c;
                int i5 = ugVar.b;
                oh2 oh2Var = (oh2) ugVar.d;
                if (!bq3Var.i && i5 == bq3Var.s) {
                    String w2 = DictationAsr.w(str3, str4, z2);
                    bq3Var.r = w2;
                    if (!w2.trim().isEmpty()) {
                        mo3 mo3Var2 = bq3Var.o;
                        String str5 = mo3Var2 != null ? mo3Var2.r : null;
                        if (str5 == null) {
                            str5 = oh2Var.o();
                        }
                        bq3Var.n(str5);
                    }
                    int length = i4 <= 0 ? str3.length() : DictationAsr.w(str3, str4.substring(0, i4), z2).length();
                    if (!bq3Var.h) {
                        bq3Var.d.m(length, bq3Var.r);
                    }
                }
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
