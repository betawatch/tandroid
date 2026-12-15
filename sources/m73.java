// default package

import java.io.InputStream;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n73 b;
    public final /* synthetic */ TL_wallet.currencyRates c;

    public /* synthetic */ m73(n73 n73Var, TL_wallet.currencyRates currencyrates, byte b) {
        this.a = b;
        this.b = n73Var;
        this.c = currencyrates;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        switch (this.a) {
            case 0:
                n73 n73Var = this.b;
                TL_wallet.currencyRates currencyrates = this.c;
                boolean z = true;
                if (currencyrates == null || currencyrates.rates == null) {
                    b = 1;
                } else {
                    try {
                        InputStream open = a.b.getAssets().open("currencies.json");
                        try {
                            String str = gmc.a;
                            JSONObject jSONObject = new JSONObject(new String(v61.b(open), xl1.a));
                            ArrayList<TL_wallet.currencyRate> arrayList = currencyrates.rates;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                TL_wallet.currencyRate currencyrate = arrayList.get(i);
                                i++;
                                TL_wallet.currencyRate currencyrate2 = currencyrate;
                                if (currencyrate2 != null) {
                                    JSONObject optJSONObject = jSONObject.optJSONObject(currencyrate2.currency);
                                    if (optJSONObject == null) {
                                        String str2 = currencyrate2.currency;
                                        currencyrate2.title = str2;
                                        currencyrate2.symbol = str2;
                                        currencyrate2.thousandsSeparator = ",";
                                        currencyrate2.decimalSeparator = ".";
                                        currencyrate2.spaceBetween = z;
                                        currencyrate2.exp = 2;
                                    } else {
                                        currencyrate2.title = optJSONObject.optString("title", currencyrate2.currency);
                                        String optString = optJSONObject.optString("native", currencyrate2.currency);
                                        currencyrate2.symbol = "AED".equals(currencyrate2.currency) ? "\u20c3" : "GEL".equals(currencyrate2.currency) ? "₾" : ("$".equals(optString) && !"USD".equals(currencyrate2.currency)) || "kr".equals(optString) ? optJSONObject.optString("symbol", currencyrate2.currency) : optString;
                                        currencyrate2.thousandsSeparator = optJSONObject.optString("thousands_sep", ",");
                                        currencyrate2.decimalSeparator = optJSONObject.optString("decimal_sep", ".");
                                        currencyrate2.symbolLeft = optJSONObject.optBoolean("symbol_left");
                                        currencyrate2.spaceBetween = optJSONObject.optBoolean("space_between");
                                        currencyrate2.dropZeros = optJSONObject.optBoolean("drop_zeros");
                                        currencyrate2.exp = optJSONObject.optInt("exp", 2);
                                        if ("AED".equals(currencyrate2.currency)) {
                                            currencyrate2.title = currencyrate2.title.replace("United Arab Emirates", "UAE");
                                        } else if ("USD".equalsIgnoreCase(currencyrate2.currency)) {
                                            currencyrate2.title = currencyrate2.title.replace("United States", "US");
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
                        zf4.g(e, true);
                    }
                }
                bm.f3(new m73(n73Var, currencyrates, b));
                return;
            default:
                n73 n73Var2 = this.b;
                n73Var2.d = this.c;
                n73Var2.c = false;
                n73Var2.b.W();
                return;
        }
    }
}
