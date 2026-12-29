// default package

import java.io.InputStream;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class p63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q63 b;
    public final /* synthetic */ ohd c;

    public /* synthetic */ p63(q63 q63Var, ohd ohdVar, byte b) {
        this.a = b;
        this.b = q63Var;
        this.c = ohdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        switch (this.a) {
            case 0:
                q63 q63Var = this.b;
                ohd ohdVar = this.c;
                boolean z = true;
                if (ohdVar == null || ohdVar.rates == null) {
                    b = 1;
                } else {
                    try {
                        InputStream open = a.b.getAssets().open("currencies.json");
                        try {
                            String str = lbf.a;
                            JSONObject jSONObject = new JSONObject(new String(d71.b(open), bm1.a));
                            ArrayList<c0c> arrayList = ohdVar.rates;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                c0c c0cVar = arrayList.get(i);
                                i++;
                                c0c c0cVar2 = c0cVar;
                                if (c0cVar2 != null) {
                                    JSONObject optJSONObject = jSONObject.optJSONObject(c0cVar2.currency);
                                    if (optJSONObject == null) {
                                        String str2 = c0cVar2.currency;
                                        c0cVar2.title = str2;
                                        c0cVar2.symbol = str2;
                                        c0cVar2.thousandsSeparator = ",";
                                        c0cVar2.decimalSeparator = ".";
                                        c0cVar2.spaceBetween = z;
                                        c0cVar2.exp = 2;
                                    } else {
                                        c0cVar2.title = optJSONObject.optString("title", c0cVar2.currency);
                                        String optString = optJSONObject.optString("native", c0cVar2.currency);
                                        c0cVar2.symbol = "AED".equals(c0cVar2.currency) ? "\u20c3" : "GEL".equals(c0cVar2.currency) ? "₾" : ("$".equals(optString) && !"USD".equals(c0cVar2.currency)) || "kr".equals(optString) ? optJSONObject.optString("symbol", c0cVar2.currency) : optString;
                                        c0cVar2.thousandsSeparator = optJSONObject.optString("thousands_sep", ",");
                                        c0cVar2.decimalSeparator = optJSONObject.optString("decimal_sep", ".");
                                        c0cVar2.symbolLeft = optJSONObject.optBoolean("symbol_left");
                                        c0cVar2.spaceBetween = optJSONObject.optBoolean("space_between");
                                        c0cVar2.dropZeros = optJSONObject.optBoolean("drop_zeros");
                                        c0cVar2.exp = optJSONObject.optInt("exp", 2);
                                        if ("AED".equals(c0cVar2.currency)) {
                                            c0cVar2.title = c0cVar2.title.replace("United Arab Emirates", "UAE");
                                        } else if ("USD".equalsIgnoreCase(c0cVar2.currency)) {
                                            c0cVar2.title = c0cVar2.title.replace("United States", "US");
                                        }
                                        z = true;
                                    }
                                }
                            }
                            open.close();
                            b = 1;
                        } finally {
                        }
                    } catch (Exception e) {
                        b = 1;
                        ug4.g(e, true);
                    }
                }
                nm.h3(new p63(q63Var, ohdVar, b));
                return;
            default:
                q63 q63Var2 = this.b;
                q63Var2.d = this.c;
                q63Var2.c = false;
                q63Var2.b.Z();
                return;
        }
    }
}
