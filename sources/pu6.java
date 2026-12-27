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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uu6 b;

    public /* synthetic */ pu6(uu6 uu6Var, byte b) {
        this.a = b;
        this.b = uu6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final uu6 uu6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: ru6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        v23 v23Var;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uu6 uu6Var2 = uu6Var;
                        switch (b3) {
                            case 0:
                                su6 su6Var = uu6Var2.a;
                                HashMap hashMap = uu6Var2.M;
                                ArrayList arrayList = uu6Var2.K;
                                HashMap hashMap2 = uu6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    uic uicVar = (uic) tLObject2;
                                    for (int i2 = 0; i2 < uicVar.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = uicVar.countries.get(i2);
                                        for (int i3 = 0; i3 < tL_help_country.country_codes.size(); i3++) {
                                            TLRPC.TL_help_countryCode tL_help_countryCode = tL_help_country.country_codes.get(i3);
                                            if (tL_help_countryCode != null) {
                                                v23 v23Var2 = new v23();
                                                String str = tL_help_country.name;
                                                v23Var2.a = str;
                                                String str2 = tL_help_country.default_name;
                                                v23Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    v23Var2.a = str2;
                                                }
                                                v23Var2.c = tL_help_countryCode.country_code;
                                                v23Var2.d = tL_help_country.iso2;
                                                arrayList.add(v23Var2);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(v23Var2);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    vu6 vu6Var = uu6Var2.m0;
                                    if (vu6Var.J == 2) {
                                        i = ((e) vu6Var).currentAccount;
                                        String i4 = wm8.i(aee.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        v23Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = wp7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = wr1.n(1, list2);
                                                        if (string != null) {
                                                            v23Var = (v23) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    v23 v23Var3 = (v23) obj;
                                                                    if (Objects.equals(v23Var3.d, string)) {
                                                                        v23Var = v23Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            v23Var = (v23) n;
                                                        }
                                                    } else {
                                                        v23Var = (v23) list2.get(0);
                                                    }
                                                    if (v23Var != null) {
                                                        su6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                su6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                uu6Var2.Q = false;
                                vu6 vu6Var2 = uu6Var2.m0;
                                vu6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (TwoStepVerificationActivity.j0(password, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        vu6Var2.a2(6, true, bundle, false);
                                        break;
                                    } else {
                                        dl.u0(vu6Var2.getParentActivity(), oo6.M0(2131743269, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    vu6Var2.P1(oo6.M0(2131745632, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: ru6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        v23 v23Var;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uu6 uu6Var2 = uu6Var;
                        switch (b32) {
                            case 0:
                                su6 su6Var = uu6Var2.a;
                                HashMap hashMap = uu6Var2.M;
                                ArrayList arrayList = uu6Var2.K;
                                HashMap hashMap2 = uu6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    uic uicVar = (uic) tLObject2;
                                    for (int i2 = 0; i2 < uicVar.countries.size(); i2++) {
                                        TLRPC.TL_help_country tL_help_country = uicVar.countries.get(i2);
                                        for (int i3 = 0; i3 < tL_help_country.country_codes.size(); i3++) {
                                            TLRPC.TL_help_countryCode tL_help_countryCode = tL_help_country.country_codes.get(i3);
                                            if (tL_help_countryCode != null) {
                                                v23 v23Var2 = new v23();
                                                String str = tL_help_country.name;
                                                v23Var2.a = str;
                                                String str2 = tL_help_country.default_name;
                                                v23Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    v23Var2.a = str2;
                                                }
                                                v23Var2.c = tL_help_countryCode.country_code;
                                                v23Var2.d = tL_help_country.iso2;
                                                arrayList.add(v23Var2);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(v23Var2);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    vu6 vu6Var = uu6Var2.m0;
                                    if (vu6Var.J == 2) {
                                        i = ((e) vu6Var).currentAccount;
                                        String i4 = wm8.i(aee.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        v23Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = wp7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = wr1.n(1, list2);
                                                        if (string != null) {
                                                            v23Var = (v23) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    v23 v23Var3 = (v23) obj;
                                                                    if (Objects.equals(v23Var3.d, string)) {
                                                                        v23Var = v23Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            v23Var = (v23) n;
                                                        }
                                                    } else {
                                                        v23Var = (v23) list2.get(0);
                                                    }
                                                    if (v23Var != null) {
                                                        su6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                su6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                uu6Var2.Q = false;
                                vu6 vu6Var2 = uu6Var2.m0;
                                vu6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (TwoStepVerificationActivity.j0(password, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        vu6Var2.a2(6, true, bundle, false);
                                        break;
                                    } else {
                                        dl.u0(vu6Var2.getParentActivity(), oo6.M0(2131743269, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    vu6Var2.P1(oo6.M0(2131745632, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
