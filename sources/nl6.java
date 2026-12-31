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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl6 b;

    public /* synthetic */ nl6(sl6 sl6Var, byte b) {
        this.a = b;
        this.b = sl6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: pl6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        oy2 oy2Var;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        sl6 sl6Var2 = sl6Var;
                        switch (b3) {
                            case 0:
                                ql6 ql6Var = sl6Var2.a;
                                HashMap hashMap = sl6Var2.M;
                                ArrayList arrayList = sl6Var2.K;
                                HashMap hashMap2 = sl6Var2.L;
                                if (jxbVar2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    ojd ojdVar = (ojd) tLObject2;
                                    for (int i2 = 0; i2 < ojdVar.countries.size(); i2++) {
                                        qjd qjdVar = ojdVar.countries.get(i2);
                                        for (int i3 = 0; i3 < qjdVar.country_codes.size(); i3++) {
                                            rjd rjdVar = qjdVar.country_codes.get(i3);
                                            if (rjdVar != null) {
                                                oy2 oy2Var2 = new oy2();
                                                String str = qjdVar.name;
                                                oy2Var2.a = str;
                                                String str2 = qjdVar.default_name;
                                                oy2Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    oy2Var2.a = str2;
                                                }
                                                oy2Var2.c = rjdVar.country_code;
                                                oy2Var2.d = qjdVar.iso2;
                                                arrayList.add(oy2Var2);
                                                List list = (List) hashMap2.get(rjdVar.country_code);
                                                if (list == null) {
                                                    String str3 = rjdVar.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(oy2Var2);
                                                if (rjdVar.patterns.size() > 0) {
                                                    hashMap.put(rjdVar.country_code, rjdVar.patterns);
                                                }
                                            }
                                        }
                                    }
                                    tl6 tl6Var = sl6Var2.n0;
                                    if (tl6Var.J == 2) {
                                        i = ((e) tl6Var).currentAccount;
                                        String i4 = oc8.i(zhf.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        oy2Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = gg7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = vp1.n(1, list2);
                                                        if (string != null) {
                                                            oy2Var = (oy2) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    oy2 oy2Var3 = (oy2) obj;
                                                                    if (Objects.equals(oy2Var3.d, string)) {
                                                                        oy2Var = oy2Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            oy2Var = (oy2) n;
                                                        }
                                                    } else {
                                                        oy2Var = (oy2) list2.get(0);
                                                    }
                                                    if (oy2Var != null) {
                                                        ql6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                ql6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                sl6Var2.Q = false;
                                tl6 tl6Var2 = sl6Var2.n0;
                                tl6Var2.b2(false, true);
                                if (jxbVar2 == null) {
                                    led ledVar = (led) tLObject2;
                                    if (TwoStepVerificationActivity.i0(ledVar, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(ledVar.getObjectSize());
                                        ledVar.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        tl6Var2.a2(6, true, bundle, false);
                                        break;
                                    } else {
                                        sk.u0(tl6Var2.getParentActivity(), rf6.M0(2131743233, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: pl6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        oy2 oy2Var;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        sl6 sl6Var2 = sl6Var;
                        switch (b32) {
                            case 0:
                                ql6 ql6Var = sl6Var2.a;
                                HashMap hashMap = sl6Var2.M;
                                ArrayList arrayList = sl6Var2.K;
                                HashMap hashMap2 = sl6Var2.L;
                                if (jxbVar2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    ojd ojdVar = (ojd) tLObject2;
                                    for (int i2 = 0; i2 < ojdVar.countries.size(); i2++) {
                                        qjd qjdVar = ojdVar.countries.get(i2);
                                        for (int i3 = 0; i3 < qjdVar.country_codes.size(); i3++) {
                                            rjd rjdVar = qjdVar.country_codes.get(i3);
                                            if (rjdVar != null) {
                                                oy2 oy2Var2 = new oy2();
                                                String str = qjdVar.name;
                                                oy2Var2.a = str;
                                                String str2 = qjdVar.default_name;
                                                oy2Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    oy2Var2.a = str2;
                                                }
                                                oy2Var2.c = rjdVar.country_code;
                                                oy2Var2.d = qjdVar.iso2;
                                                arrayList.add(oy2Var2);
                                                List list = (List) hashMap2.get(rjdVar.country_code);
                                                if (list == null) {
                                                    String str3 = rjdVar.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(oy2Var2);
                                                if (rjdVar.patterns.size() > 0) {
                                                    hashMap.put(rjdVar.country_code, rjdVar.patterns);
                                                }
                                            }
                                        }
                                    }
                                    tl6 tl6Var = sl6Var2.n0;
                                    if (tl6Var.J == 2) {
                                        i = ((e) tl6Var).currentAccount;
                                        String i4 = oc8.i(zhf.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        oy2Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = gg7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = vp1.n(1, list2);
                                                        if (string != null) {
                                                            oy2Var = (oy2) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    oy2 oy2Var3 = (oy2) obj;
                                                                    if (Objects.equals(oy2Var3.d, string)) {
                                                                        oy2Var = oy2Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            oy2Var = (oy2) n;
                                                        }
                                                    } else {
                                                        oy2Var = (oy2) list2.get(0);
                                                    }
                                                    if (oy2Var != null) {
                                                        ql6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                ql6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                sl6Var2.Q = false;
                                tl6 tl6Var2 = sl6Var2.n0;
                                tl6Var2.b2(false, true);
                                if (jxbVar2 == null) {
                                    led ledVar = (led) tLObject2;
                                    if (TwoStepVerificationActivity.i0(ledVar, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(ledVar.getObjectSize());
                                        ledVar.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        tl6Var2.a2(6, true, bundle, false);
                                        break;
                                    } else {
                                        sk.u0(tl6Var2.getParentActivity(), rf6.M0(2131743233, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
