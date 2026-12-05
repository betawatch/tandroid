// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
    public final int j;
    public final int k;
    public String l;
    public int m;
    public boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public volatile int q;
    public volatile String r;
    public wp3 s;

    public ro3(to3 to3Var, oo3 oo3Var, qo3 qo3Var, kf kfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = to3Var;
        this.b = (mo3) oo3Var.b;
        this.c = (String) oo3Var.c;
        this.d = kfVar;
        if (qo3Var != null && !TextUtils.isEmpty(qo3Var.a)) {
            sb.append(qo3Var.a);
            int[] iArr = qo3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = tg4.g(iArr[i], i, 1, this.f);
            }
            this.g = qo3Var.b;
            this.h = qo3Var;
            this.q = qo3Var.c;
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
                                ef4.b("Dictation: tinyasr: language → " + optString2);
                                if (TextUtils.isEmpty(optString2)) {
                                    break;
                                } else {
                                    this.r = DictationAsr.o(optString2);
                                    continue;
                                }
                            }
                        case -1354815177:
                            if (optString.equals("commit")) {
                                DictationAsr.n(this.e, jSONObject.optJSONArray("words"), this.f, this.i);
                                break;
                            } else {
                                break;
                            }
                        case -792934015:
                            if (optString.equals("partial")) {
                                StringBuilder sb = new StringBuilder();
                                this.n = DictationAsr.y(jSONObject.optJSONArray("open"), jSONObject.optJSONArray("tail"));
                                DictationAsr.n(sb, jSONObject.optJSONArray("open"), null, 0);
                                this.m = sb.length();
                                DictationAsr.n(sb, jSONObject.optJSONArray("tail"), null, 0);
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
                                DictationAsr.n(this.e, jSONObject.optJSONArray("words"), this.f, this.i);
                                break;
                            } else {
                                break;
                            }
                    }
                    z = true;
                } catch (Exception e) {
                    e = e;
                    z2 = z;
                    ef4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
        final String q = DictationAsr.q(sb, str, z);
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
                String str2 = q;
                String str3 = sb;
                String str4 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (ro3Var.p) {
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
                    String q2 = DictationAsr.q(str3, str4, z2);
                    eq3Var.r = q2;
                    if (!q2.trim().isEmpty()) {
                        ro3 ro3Var2 = eq3Var.o;
                        String str5 = ro3Var2 != null ? ro3Var2.r : null;
                        if (str5 == null) {
                            str5 = oo3Var.t();
                        }
                        eq3Var.m(str5);
                    }
                    int length = i4 <= 0 ? str3.length() : DictationAsr.q(str3, str4.substring(0, i4), z2).length();
                    if (!eq3Var.h) {
                        eq3Var.d.j(length, eq3Var.r);
                    }
                }
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
