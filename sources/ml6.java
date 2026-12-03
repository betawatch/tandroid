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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl6 b;

    public /* synthetic */ ml6(sl6 sl6Var, byte b) {
        this.a = b;
        this.b = sl6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pl.e3(new Runnable() { // from class: ol6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        e03 e03Var;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sl6 sl6Var2 = sl6Var;
                        switch (b3) {
                            case 0:
                                pl6 pl6Var = sl6Var2.a;
                                HashMap hashMap = sl6Var2.J;
                                ArrayList arrayList = sl6Var2.H;
                                HashMap hashMap2 = sl6Var2.I;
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
                                                e03 e03Var2 = new e03();
                                                String str = tL_help_country.name;
                                                e03Var2.a = str;
                                                String str2 = tL_help_country.default_name;
                                                e03Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    e03Var2.a = str2;
                                                }
                                                e03Var2.c = tL_help_countryCode.country_code;
                                                e03Var2.d = tL_help_country.iso2;
                                                arrayList.add(e03Var2);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(e03Var2);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    tl6 tl6Var = sl6Var2.h0;
                                    if (tl6Var.G == 2) {
                                        i = ((e) tl6Var).currentAccount;
                                        String i4 = fc8.i(ygc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        e03Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = ah7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = dq1.n(1, list2);
                                                        if (string != null) {
                                                            e03Var = (e03) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    e03 e03Var3 = (e03) obj;
                                                                    if (Objects.equals(e03Var3.d, string)) {
                                                                        e03Var = e03Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            e03Var = (e03) n;
                                                        }
                                                    } else {
                                                        e03Var = (e03) list2.get(0);
                                                    }
                                                    if (e03Var != null) {
                                                        pl6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                pl6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                sl6Var2.N = false;
                                tl6 tl6Var2 = sl6Var2.h0;
                                tl6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (TwoStepVerificationActivity.b0(password, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        tl6Var2.J1(6, true, bundle, false);
                                        break;
                                    } else {
                                        rj.u0(tl6Var2.getParentActivity(), qf6.M0(2131743459, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    tl6Var2.z1(qf6.M0(2131745783, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: ol6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        e03 e03Var;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sl6 sl6Var2 = sl6Var;
                        switch (b32) {
                            case 0:
                                pl6 pl6Var = sl6Var2.a;
                                HashMap hashMap = sl6Var2.J;
                                ArrayList arrayList = sl6Var2.H;
                                HashMap hashMap2 = sl6Var2.I;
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
                                                e03 e03Var2 = new e03();
                                                String str = tL_help_country.name;
                                                e03Var2.a = str;
                                                String str2 = tL_help_country.default_name;
                                                e03Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    e03Var2.a = str2;
                                                }
                                                e03Var2.c = tL_help_countryCode.country_code;
                                                e03Var2.d = tL_help_country.iso2;
                                                arrayList.add(e03Var2);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(e03Var2);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    tl6 tl6Var = sl6Var2.h0;
                                    if (tl6Var.G == 2) {
                                        i = ((e) tl6Var).currentAccount;
                                        String i4 = fc8.i(ygc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        e03Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = ah7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = dq1.n(1, list2);
                                                        if (string != null) {
                                                            e03Var = (e03) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    e03 e03Var3 = (e03) obj;
                                                                    if (Objects.equals(e03Var3.d, string)) {
                                                                        e03Var = e03Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            e03Var = (e03) n;
                                                        }
                                                    } else {
                                                        e03Var = (e03) list2.get(0);
                                                    }
                                                    if (e03Var != null) {
                                                        pl6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                pl6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                sl6Var2.N = false;
                                tl6 tl6Var2 = sl6Var2.h0;
                                tl6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (TwoStepVerificationActivity.b0(password, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        tl6Var2.J1(6, true, bundle, false);
                                        break;
                                    } else {
                                        rj.u0(tl6Var2.getParentActivity(), qf6.M0(2131743459, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    tl6Var2.z1(qf6.M0(2131745783, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
