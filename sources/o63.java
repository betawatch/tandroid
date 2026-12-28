// default package

import java.io.InputStream;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p63 b;
    public final /* synthetic */ ued c;

    public /* synthetic */ o63(p63 p63Var, ued uedVar, byte b) {
        this.a = b;
        this.b = p63Var;
        this.c = uedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        switch (this.a) {
            case 0:
                p63 p63Var = this.b;
                ued uedVar = this.c;
                boolean z = true;
                if (uedVar == null || uedVar.rates == null) {
                    b = 1;
                } else {
                    try {
                        InputStream open = a.b.getAssets().open("currencies.json");
                        try {
                            String str = t7f.a;
                            JSONObject jSONObject = new JSONObject(new String(c71.b(open), am1.a));
                            ArrayList<uxb> arrayList = uedVar.rates;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                uxb uxbVar = arrayList.get(i);
                                i++;
                                uxb uxbVar2 = uxbVar;
                                if (uxbVar2 != null) {
                                    JSONObject optJSONObject = jSONObject.optJSONObject(uxbVar2.currency);
                                    if (optJSONObject == null) {
                                        String str2 = uxbVar2.currency;
                                        uxbVar2.title = str2;
                                        uxbVar2.symbol = str2;
                                        uxbVar2.thousandsSeparator = ",";
                                        uxbVar2.decimalSeparator = ".";
                                        uxbVar2.spaceBetween = z;
                                        uxbVar2.exp = 2;
                                    } else {
                                        uxbVar2.title = optJSONObject.optString("title", uxbVar2.currency);
                                        String optString = optJSONObject.optString("native", uxbVar2.currency);
                                        uxbVar2.symbol = "AED".equals(uxbVar2.currency) ? "\u20c3" : "GEL".equals(uxbVar2.currency) ? "₾" : ("$".equals(optString) && !"USD".equals(uxbVar2.currency)) || "kr".equals(optString) ? optJSONObject.optString("symbol", uxbVar2.currency) : optString;
                                        uxbVar2.thousandsSeparator = optJSONObject.optString("thousands_sep", ",");
                                        uxbVar2.decimalSeparator = optJSONObject.optString("decimal_sep", ".");
                                        uxbVar2.symbolLeft = optJSONObject.optBoolean("symbol_left");
                                        uxbVar2.spaceBetween = optJSONObject.optBoolean("space_between");
                                        uxbVar2.dropZeros = optJSONObject.optBoolean("drop_zeros");
                                        uxbVar2.exp = optJSONObject.optInt("exp", 2);
                                        if ("AED".equals(uxbVar2.currency)) {
                                            uxbVar2.title = uxbVar2.title.replace("United Arab Emirates", "UAE");
                                        } else if ("USD".equalsIgnoreCase(uxbVar2.currency)) {
                                            uxbVar2.title = uxbVar2.title.replace("United States", "US");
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
                        tg4.g(e, true);
                    }
                }
                nm.h3(new o63(p63Var, uedVar, b));
                return;
            default:
                p63 p63Var2 = this.b;
                p63Var2.d = this.c;
                p63Var2.c = false;
                p63Var2.b.Z();
                return;
        }
    }
}
