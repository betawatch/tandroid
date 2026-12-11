// default package

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn6 b;

    public /* synthetic */ gn6(mn6 mn6Var, byte b) {
        this.a = b;
        this.b = mn6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                am.f3(new Runnable() { // from class: in6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        k03 k03Var;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mn6 mn6Var2 = mn6Var;
                        switch (b3) {
                            case 0:
                                kn6 kn6Var = mn6Var2.a;
                                HashMap hashMap = mn6Var2.J;
                                ArrayList arrayList = mn6Var2.H;
                                HashMap hashMap2 = mn6Var2.I;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject2;
                                    for (int i2 = 0; i2 < tL_help_countriesList.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i2);
                                        for (int i3 = 0; i3 < tL_help_country.country_codes.size(); i3++) {
                                            TLRPC.TL_help_countryCode tL_help_countryCode = tL_help_country.country_codes.get(i3);
                                            if (tL_help_countryCode != null) {
                                                k03 k03Var2 = new k03();
                                                String str = tL_help_country.name;
                                                k03Var2.a = str;
                                                String str2 = tL_help_country.default_name;
                                                k03Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    k03Var2.a = str2;
                                                }
                                                k03Var2.c = tL_help_countryCode.country_code;
                                                k03Var2.d = tL_help_country.iso2;
                                                arrayList.add(k03Var2);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(k03Var2);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    nn6 nn6Var = mn6Var2.h0;
                                    if (nn6Var.G == 2) {
                                        i = ((e) nn6Var).currentAccount;
                                        String i4 = qe8.i(djc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        k03Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = li7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object o = kq1.o(1, list2);
                                                        if (string != null) {
                                                            k03Var = (k03) o;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    k03 k03Var3 = (k03) obj;
                                                                    if (Objects.equals(k03Var3.d, string)) {
                                                                        k03Var = k03Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            k03Var = (k03) o;
                                                        }
                                                    } else {
                                                        k03Var = (k03) list2.get(0);
                                                    }
                                                    if (k03Var != null) {
                                                        kn6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                kn6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                mn6Var2.N = false;
                                nn6 nn6Var2 = mn6Var2.h0;
                                nn6Var2.M1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (TwoStepVerificationActivity.c0(password, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        nn6Var2.L1(6, true, bundle, false);
                                        break;
                                    } else {
                                        ck.u0(nn6Var2.getParentActivity(), jh6.M0(2131743394, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    nn6Var2.A1(jh6.M0(2131745726, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                am.f3(new Runnable() { // from class: in6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        k03 k03Var;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mn6 mn6Var2 = mn6Var;
                        switch (b32) {
                            case 0:
                                kn6 kn6Var = mn6Var2.a;
                                HashMap hashMap = mn6Var2.J;
                                ArrayList arrayList = mn6Var2.H;
                                HashMap hashMap2 = mn6Var2.I;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject2;
                                    for (int i2 = 0; i2 < tL_help_countriesList.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i2);
                                        for (int i3 = 0; i3 < tL_help_country.country_codes.size(); i3++) {
                                            TLRPC.TL_help_countryCode tL_help_countryCode = tL_help_country.country_codes.get(i3);
                                            if (tL_help_countryCode != null) {
                                                k03 k03Var2 = new k03();
                                                String str = tL_help_country.name;
                                                k03Var2.a = str;
                                                String str2 = tL_help_country.default_name;
                                                k03Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    k03Var2.a = str2;
                                                }
                                                k03Var2.c = tL_help_countryCode.country_code;
                                                k03Var2.d = tL_help_country.iso2;
                                                arrayList.add(k03Var2);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(k03Var2);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    nn6 nn6Var = mn6Var2.h0;
                                    if (nn6Var.G == 2) {
                                        i = ((e) nn6Var).currentAccount;
                                        String i4 = qe8.i(djc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        k03Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = li7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object o = kq1.o(1, list2);
                                                        if (string != null) {
                                                            k03Var = (k03) o;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    k03 k03Var3 = (k03) obj;
                                                                    if (Objects.equals(k03Var3.d, string)) {
                                                                        k03Var = k03Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            k03Var = (k03) o;
                                                        }
                                                    } else {
                                                        k03Var = (k03) list2.get(0);
                                                    }
                                                    if (k03Var != null) {
                                                        kn6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                kn6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                mn6Var2.N = false;
                                nn6 nn6Var2 = mn6Var2.h0;
                                nn6Var2.M1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (TwoStepVerificationActivity.c0(password, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        nn6Var2.L1(6, true, bundle, false);
                                        break;
                                    } else {
                                        ck.u0(nn6Var2.getParentActivity(), jh6.M0(2131743394, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    nn6Var2.A1(jh6.M0(2131745726, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
