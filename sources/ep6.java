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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp6 b;

    public /* synthetic */ ep6(jp6 jp6Var, byte b) {
        this.a = b;
        this.b = jp6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: gp6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        d03 d03Var;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jp6 jp6Var2 = jp6Var;
                        switch (b3) {
                            case 0:
                                hp6 hp6Var = jp6Var2.a;
                                HashMap hashMap = jp6Var2.M;
                                ArrayList arrayList = jp6Var2.K;
                                HashMap hashMap2 = jp6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    lbd lbdVar = (lbd) tLObject2;
                                    for (int i2 = 0; i2 < lbdVar.countries.size(); i2++) {
                                        nbd nbdVar = lbdVar.countries.get(i2);
                                        for (int i3 = 0; i3 < nbdVar.country_codes.size(); i3++) {
                                            obd obdVar = nbdVar.country_codes.get(i3);
                                            if (obdVar != null) {
                                                d03 d03Var2 = new d03();
                                                String str = nbdVar.name;
                                                d03Var2.a = str;
                                                String str2 = nbdVar.default_name;
                                                d03Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    d03Var2.a = str2;
                                                }
                                                d03Var2.c = obdVar.country_code;
                                                d03Var2.d = nbdVar.iso2;
                                                arrayList.add(d03Var2);
                                                List list = (List) hashMap2.get(obdVar.country_code);
                                                if (list == null) {
                                                    String str3 = obdVar.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(d03Var2);
                                                if (obdVar.patterns.size() > 0) {
                                                    hashMap.put(obdVar.country_code, obdVar.patterns);
                                                }
                                            }
                                        }
                                    }
                                    kp6 kp6Var = jp6Var2.m0;
                                    if (kp6Var.J == 2) {
                                        i = ((e) kp6Var).currentAccount;
                                        String i4 = kh8.i(t9f.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        d03Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = mk7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = oq1.n(1, list2);
                                                        if (string != null) {
                                                            d03Var = (d03) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    d03 d03Var3 = (d03) obj;
                                                                    if (Objects.equals(d03Var3.d, string)) {
                                                                        d03Var = d03Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            d03Var = (d03) n;
                                                        }
                                                    } else {
                                                        d03Var = (d03) list2.get(0);
                                                    }
                                                    if (d03Var != null) {
                                                        hp6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                hp6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                jp6Var2.Q = false;
                                kp6 kp6Var2 = jp6Var2.m0;
                                kp6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    j6d j6dVar = (j6d) tLObject2;
                                    if (TwoStepVerificationActivity.j0(j6dVar, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(j6dVar.getObjectSize());
                                        j6dVar.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        kp6Var2.a2(6, true, bundle, false);
                                        break;
                                    } else {
                                        qk.u0(kp6Var2.getParentActivity(), fj6.M0(2131743235, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    kp6Var2.P1(fj6.M0(2131745599, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: gp6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        d03 d03Var;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jp6 jp6Var2 = jp6Var;
                        switch (b32) {
                            case 0:
                                hp6 hp6Var = jp6Var2.a;
                                HashMap hashMap = jp6Var2.M;
                                ArrayList arrayList = jp6Var2.K;
                                HashMap hashMap2 = jp6Var2.L;
                                if (tL_error2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    lbd lbdVar = (lbd) tLObject2;
                                    for (int i2 = 0; i2 < lbdVar.countries.size(); i2++) {
                                        nbd nbdVar = lbdVar.countries.get(i2);
                                        for (int i3 = 0; i3 < nbdVar.country_codes.size(); i3++) {
                                            obd obdVar = nbdVar.country_codes.get(i3);
                                            if (obdVar != null) {
                                                d03 d03Var2 = new d03();
                                                String str = nbdVar.name;
                                                d03Var2.a = str;
                                                String str2 = nbdVar.default_name;
                                                d03Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    d03Var2.a = str2;
                                                }
                                                d03Var2.c = obdVar.country_code;
                                                d03Var2.d = nbdVar.iso2;
                                                arrayList.add(d03Var2);
                                                List list = (List) hashMap2.get(obdVar.country_code);
                                                if (list == null) {
                                                    String str3 = obdVar.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(d03Var2);
                                                if (obdVar.patterns.size() > 0) {
                                                    hashMap.put(obdVar.country_code, obdVar.patterns);
                                                }
                                            }
                                        }
                                    }
                                    kp6 kp6Var = jp6Var2.m0;
                                    if (kp6Var.J == 2) {
                                        i = ((e) kp6Var).currentAccount;
                                        String i4 = kh8.i(t9f.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        d03Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = mk7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = oq1.n(1, list2);
                                                        if (string != null) {
                                                            d03Var = (d03) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    d03 d03Var3 = (d03) obj;
                                                                    if (Objects.equals(d03Var3.d, string)) {
                                                                        d03Var = d03Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            d03Var = (d03) n;
                                                        }
                                                    } else {
                                                        d03Var = (d03) list2.get(0);
                                                    }
                                                    if (d03Var != null) {
                                                        hp6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                hp6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                jp6Var2.Q = false;
                                kp6 kp6Var2 = jp6Var2.m0;
                                kp6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    j6d j6dVar = (j6d) tLObject2;
                                    if (TwoStepVerificationActivity.j0(j6dVar, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(j6dVar.getObjectSize());
                                        j6dVar.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        kp6Var2.a2(6, true, bundle, false);
                                        break;
                                    } else {
                                        qk.u0(kp6Var2.getParentActivity(), fj6.M0(2131743235, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    kp6Var2.P1(fj6.M0(2131745599, null), tL_error2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
