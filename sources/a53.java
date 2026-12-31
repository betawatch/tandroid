// default package

import java.io.InputStream;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class a53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b53 b;
    public final /* synthetic */ dqd c;

    public /* synthetic */ a53(b53 b53Var, dqd dqdVar, byte b) {
        this.a = b;
        this.b = b53Var;
        this.c = dqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        switch (this.a) {
            case 0:
                b53 b53Var = this.b;
                dqd dqdVar = this.c;
                boolean z = true;
                if (dqdVar == null || dqdVar.rates == null) {
                    b = 1;
                } else {
                    try {
                        InputStream open = a.b.getAssets().open("currencies.json");
                        try {
                            String str = pjf.a;
                            JSONObject jSONObject = new JSONObject(new String(r61.b(open), il1.a));
                            ArrayList<mub> arrayList = dqdVar.rates;
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                mub mubVar = arrayList.get(i);
                                i++;
                                mub mubVar2 = mubVar;
                                if (mubVar2 != null) {
                                    JSONObject optJSONObject = jSONObject.optJSONObject(mubVar2.currency);
                                    if (optJSONObject == null) {
                                        String str2 = mubVar2.currency;
                                        mubVar2.title = str2;
                                        mubVar2.symbol = str2;
                                        mubVar2.thousandsSeparator = ",";
                                        mubVar2.decimalSeparator = ".";
                                        mubVar2.spaceBetween = z;
                                        mubVar2.exp = 2;
                                    } else {
                                        mubVar2.title = optJSONObject.optString("title", mubVar2.currency);
                                        String optString = optJSONObject.optString("native", mubVar2.currency);
                                        mubVar2.symbol = "AED".equals(mubVar2.currency) ? "\u20c3" : "GEL".equals(mubVar2.currency) ? "₾" : ("$".equals(optString) && !"USD".equals(mubVar2.currency)) || "kr".equals(optString) ? optJSONObject.optString("symbol", mubVar2.currency) : optString;
                                        mubVar2.thousandsSeparator = optJSONObject.optString("thousands_sep", ",");
                                        mubVar2.decimalSeparator = optJSONObject.optString("decimal_sep", ".");
                                        mubVar2.symbolLeft = optJSONObject.optBoolean("symbol_left");
                                        mubVar2.spaceBetween = optJSONObject.optBoolean("space_between");
                                        mubVar2.dropZeros = optJSONObject.optBoolean("drop_zeros");
                                        mubVar2.exp = optJSONObject.optInt("exp", 2);
                                        if ("AED".equals(mubVar2.currency)) {
                                            mubVar2.title = mubVar2.title.replace("United Arab Emirates", "UAE");
                                        } else if ("USD".equalsIgnoreCase(mubVar2.currency)) {
                                            mubVar2.title = mubVar2.title.replace("United States", "US");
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
                        qe4.g(e, true);
                    }
                }
                pm.h3(new a53(b53Var, dqdVar, b));
                return;
            default:
                b53 b53Var2 = this.b;
                b53Var2.d = this.c;
                b53Var2.c = false;
                b53Var2.b.Z();
                return;
        }
    }
}
