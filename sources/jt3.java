// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jt3 {
    public final lt3 a;
    public final ft3 b;
    public final String c;
    public final xg d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public it3 h;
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
    public ou3 s;
    public dt3 t;

    public jt3(lt3 lt3Var, b73 b73Var, it3 it3Var, xg xgVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = lt3Var;
        this.b = (ft3) b73Var.b;
        this.c = (String) b73Var.c;
        this.d = xgVar;
        if (it3Var != null && !TextUtils.isEmpty(it3Var.a)) {
            sb.append(it3Var.a);
            int[] iArr = it3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = yz6.e(iArr[i], i, 1, this.f);
            }
            this.g = it3Var.b;
            this.h = it3Var;
            this.q = it3Var.c;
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
                                tk4.b("Dictation: tinyasr: language → " + optString2);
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
                    tk4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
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
        cn.g3(new Runnable() { // from class: ht3
            @Override // java.lang.Runnable
            public final void run() {
                jt3 jt3Var = jt3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str2 = w;
                String str3 = sb;
                String str4 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (jt3Var.p) {
                    return;
                }
                jt3Var.g = iArr2;
                if (i3 > 0 && !str2.isEmpty()) {
                    jt3Var.h = new it3(i3, str2, iArr2);
                }
                xg xgVar = jt3Var.d;
                xu3 xu3Var = (xu3) xgVar.c;
                int i5 = xgVar.b;
                b73 b73Var = (b73) xgVar.d;
                if (!xu3Var.i && i5 == xu3Var.s) {
                    String w2 = DictationAsr.w(str3, str4, z2);
                    xu3Var.r = w2;
                    if (!w2.trim().isEmpty()) {
                        jt3 jt3Var2 = xu3Var.o;
                        String str5 = jt3Var2 != null ? jt3Var2.r : null;
                        if (str5 == null) {
                            str5 = b73Var.o();
                        }
                        xu3Var.n(str5);
                    }
                    int length = i4 <= 0 ? str3.length() : DictationAsr.w(str3, str4.substring(0, i4), z2).length();
                    if (!xu3Var.h) {
                        xu3Var.d.k(length, xu3Var.r);
                    }
                }
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
