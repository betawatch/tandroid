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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui6 b;

    public /* synthetic */ oi6(ui6 ui6Var, byte b) {
        this.a = b;
        this.b = ui6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ui6 ui6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: qi6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        py2 py2Var;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ui6 ui6Var2 = ui6Var;
                        switch (b3) {
                            case 0:
                                ri6 ri6Var = ui6Var2.a;
                                HashMap hashMap = ui6Var2.J;
                                ArrayList arrayList = ui6Var2.H;
                                HashMap hashMap2 = ui6Var2.I;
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
                                                py2 py2Var2 = new py2();
                                                String str = tL_help_country.name;
                                                py2Var2.a = str;
                                                String str2 = tL_help_country.default_name;
                                                py2Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    py2Var2.a = str2;
                                                }
                                                py2Var2.c = tL_help_countryCode.country_code;
                                                py2Var2.d = tL_help_country.iso2;
                                                arrayList.add(py2Var2);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(py2Var2);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    vi6 vi6Var = ui6Var2.h0;
                                    if (vi6Var.G == 2) {
                                        i = ((e) vi6Var).currentAccount;
                                        String h = d98.h(pdc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(h)) {
                                            if (h.length() > 4) {
                                                for (int i4 = 4; i4 >= 1; i4--) {
                                                    String substring = h.substring(0, i4);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        py2Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = ce7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object m = dp1.m(1, list2);
                                                        if (string != null) {
                                                            py2Var = (py2) m;
                                                            int size = arrayList.size();
                                                            int i5 = 0;
                                                            while (true) {
                                                                if (i5 < size) {
                                                                    Object obj = arrayList.get(i5);
                                                                    i5++;
                                                                    py2 py2Var3 = (py2) obj;
                                                                    if (Objects.equals(py2Var3.d, string)) {
                                                                        py2Var = py2Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            py2Var = (py2) m;
                                                        }
                                                    } else {
                                                        py2Var = (py2) list2.get(0);
                                                    }
                                                    if (py2Var != null) {
                                                        ri6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                ri6Var.setText(h.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                ui6Var2.N = false;
                                vi6 vi6Var2 = ui6Var2.h0;
                                vi6Var2.J1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (TwoStepVerificationActivity.Z(password, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        vi6Var2.I1(6, true, bundle, false);
                                        break;
                                    } else {
                                        ij.u0(vi6Var2.getParentActivity(), sc6.M0(2131743467, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    vi6Var2.y1(sc6.M0(2131745790, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: qi6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        py2 py2Var;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ui6 ui6Var2 = ui6Var;
                        switch (b32) {
                            case 0:
                                ri6 ri6Var = ui6Var2.a;
                                HashMap hashMap = ui6Var2.J;
                                ArrayList arrayList = ui6Var2.H;
                                HashMap hashMap2 = ui6Var2.I;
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
                                                py2 py2Var2 = new py2();
                                                String str = tL_help_country.name;
                                                py2Var2.a = str;
                                                String str2 = tL_help_country.default_name;
                                                py2Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    py2Var2.a = str2;
                                                }
                                                py2Var2.c = tL_help_countryCode.country_code;
                                                py2Var2.d = tL_help_country.iso2;
                                                arrayList.add(py2Var2);
                                                List list = (List) hashMap2.get(tL_help_countryCode.country_code);
                                                if (list == null) {
                                                    String str3 = tL_help_countryCode.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(py2Var2);
                                                if (tL_help_countryCode.patterns.size() > 0) {
                                                    hashMap.put(tL_help_countryCode.country_code, tL_help_countryCode.patterns);
                                                }
                                            }
                                        }
                                    }
                                    vi6 vi6Var = ui6Var2.h0;
                                    if (vi6Var.G == 2) {
                                        i = ((e) vi6Var).currentAccount;
                                        String h = d98.h(pdc.h(i).d(), false);
                                        if (!TextUtils.isEmpty(h)) {
                                            if (h.length() > 4) {
                                                for (int i4 = 4; i4 >= 1; i4--) {
                                                    String substring = h.substring(0, i4);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        py2Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = ce7.e1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object m = dp1.m(1, list2);
                                                        if (string != null) {
                                                            py2Var = (py2) m;
                                                            int size = arrayList.size();
                                                            int i5 = 0;
                                                            while (true) {
                                                                if (i5 < size) {
                                                                    Object obj = arrayList.get(i5);
                                                                    i5++;
                                                                    py2 py2Var3 = (py2) obj;
                                                                    if (Objects.equals(py2Var3.d, string)) {
                                                                        py2Var = py2Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            py2Var = (py2) m;
                                                        }
                                                    } else {
                                                        py2Var = (py2) list2.get(0);
                                                    }
                                                    if (py2Var != null) {
                                                        ri6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                ri6Var.setText(h.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                ui6Var2.N = false;
                                vi6 vi6Var2 = ui6Var2.h0;
                                vi6Var2.J1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (TwoStepVerificationActivity.Z(password, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                                        password.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        vi6Var2.I1(6, true, bundle, false);
                                        break;
                                    } else {
                                        ij.u0(vi6Var2.getParentActivity(), sc6.M0(2131743467, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    vi6Var2.y1(sc6.M0(2131745790, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
