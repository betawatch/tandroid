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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj6 b;

    public /* synthetic */ jj6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        final oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: lj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        ox2 ox2Var;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        oj6 oj6Var2 = oj6Var;
                        switch (b3) {
                            case 0:
                                mj6 mj6Var = oj6Var2.a;
                                HashMap hashMap = oj6Var2.M;
                                ArrayList arrayList = oj6Var2.K;
                                HashMap hashMap2 = oj6Var2.L;
                                if (bvbVar2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    sjd sjdVar = (sjd) tLObject2;
                                    for (int i2 = 0; i2 < sjdVar.countries.size(); i2++) {
                                        ujd ujdVar = sjdVar.countries.get(i2);
                                        for (int i3 = 0; i3 < ujdVar.country_codes.size(); i3++) {
                                            vjd vjdVar = ujdVar.country_codes.get(i3);
                                            if (vjdVar != null) {
                                                ox2 ox2Var2 = new ox2();
                                                String str = ujdVar.name;
                                                ox2Var2.a = str;
                                                String str2 = ujdVar.default_name;
                                                ox2Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    ox2Var2.a = str2;
                                                }
                                                ox2Var2.c = vjdVar.country_code;
                                                ox2Var2.d = ujdVar.iso2;
                                                arrayList.add(ox2Var2);
                                                List list = (List) hashMap2.get(vjdVar.country_code);
                                                if (list == null) {
                                                    String str3 = vjdVar.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(ox2Var2);
                                                if (vjdVar.patterns.size() > 0) {
                                                    hashMap.put(vjdVar.country_code, vjdVar.patterns);
                                                }
                                            }
                                        }
                                    }
                                    pj6 pj6Var = oj6Var2.n0;
                                    if (pj6Var.J == 2) {
                                        i = ((e) pj6Var).currentAccount;
                                        String i4 = x98.i(yhf.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        ox2Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = rd7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = op1.n(1, list2);
                                                        if (string != null) {
                                                            ox2Var = (ox2) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    ox2 ox2Var3 = (ox2) obj;
                                                                    if (Objects.equals(ox2Var3.d, string)) {
                                                                        ox2Var = ox2Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            ox2Var = (ox2) n;
                                                        }
                                                    } else {
                                                        ox2Var = (ox2) list2.get(0);
                                                    }
                                                    if (ox2Var != null) {
                                                        mj6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                mj6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                oj6Var2.Q = false;
                                pj6 pj6Var2 = oj6Var2.n0;
                                pj6Var2.b2(false, true);
                                if (bvbVar2 == null) {
                                    oed oedVar = (oed) tLObject2;
                                    if (TwoStepVerificationActivity.h0(oedVar, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(oedVar.getObjectSize());
                                        oedVar.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        pj6Var2.a2(6, true, bundle, false);
                                        break;
                                    } else {
                                        sk.u0(pj6Var2.getParentActivity(), md6.M0(2131743171, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    pj6Var2.P1(md6.M0(2131745599, null), bvbVar2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: lj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        ox2 ox2Var;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        oj6 oj6Var2 = oj6Var;
                        switch (b32) {
                            case 0:
                                mj6 mj6Var = oj6Var2.a;
                                HashMap hashMap = oj6Var2.M;
                                ArrayList arrayList = oj6Var2.K;
                                HashMap hashMap2 = oj6Var2.L;
                                if (bvbVar2 == null) {
                                    arrayList.clear();
                                    hashMap2.clear();
                                    hashMap.clear();
                                    sjd sjdVar = (sjd) tLObject2;
                                    for (int i2 = 0; i2 < sjdVar.countries.size(); i2++) {
                                        ujd ujdVar = sjdVar.countries.get(i2);
                                        for (int i3 = 0; i3 < ujdVar.country_codes.size(); i3++) {
                                            vjd vjdVar = ujdVar.country_codes.get(i3);
                                            if (vjdVar != null) {
                                                ox2 ox2Var2 = new ox2();
                                                String str = ujdVar.name;
                                                ox2Var2.a = str;
                                                String str2 = ujdVar.default_name;
                                                ox2Var2.b = str2;
                                                if (str == null && str2 != null) {
                                                    ox2Var2.a = str2;
                                                }
                                                ox2Var2.c = vjdVar.country_code;
                                                ox2Var2.d = ujdVar.iso2;
                                                arrayList.add(ox2Var2);
                                                List list = (List) hashMap2.get(vjdVar.country_code);
                                                if (list == null) {
                                                    String str3 = vjdVar.country_code;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    hashMap2.put(str3, arrayList2);
                                                    list = arrayList2;
                                                }
                                                list.add(ox2Var2);
                                                if (vjdVar.patterns.size() > 0) {
                                                    hashMap.put(vjdVar.country_code, vjdVar.patterns);
                                                }
                                            }
                                        }
                                    }
                                    pj6 pj6Var = oj6Var2.n0;
                                    if (pj6Var.J == 2) {
                                        i = ((e) pj6Var).currentAccount;
                                        String i4 = x98.i(yhf.h(i).d(), false);
                                        if (!TextUtils.isEmpty(i4)) {
                                            if (i4.length() > 4) {
                                                for (int i5 = 4; i5 >= 1; i5--) {
                                                    String substring = i4.substring(0, i5);
                                                    List list2 = (List) hashMap2.get(substring);
                                                    if (list2 == null) {
                                                        ox2Var = null;
                                                    } else if (list2.size() > 1) {
                                                        String string = rd7.g1().getString("phone_code_last_matched_".concat(substring), null);
                                                        Object n = op1.n(1, list2);
                                                        if (string != null) {
                                                            ox2Var = (ox2) n;
                                                            int size = arrayList.size();
                                                            int i6 = 0;
                                                            while (true) {
                                                                if (i6 < size) {
                                                                    Object obj = arrayList.get(i6);
                                                                    i6++;
                                                                    ox2 ox2Var3 = (ox2) obj;
                                                                    if (Objects.equals(ox2Var3.d, string)) {
                                                                        ox2Var = ox2Var3;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            ox2Var = (ox2) n;
                                                        }
                                                    } else {
                                                        ox2Var = (ox2) list2.get(0);
                                                    }
                                                    if (ox2Var != null) {
                                                        mj6Var.setText(substring);
                                                        break;
                                                    }
                                                }
                                                mj6Var.setText(i4.substring(0, 1));
                                                break;
                                            }
                                        }
                                    }
                                }
                                break;
                            default:
                                oj6Var2.Q = false;
                                pj6 pj6Var2 = oj6Var2.n0;
                                pj6Var2.b2(false, true);
                                if (bvbVar2 == null) {
                                    oed oedVar = (oed) tLObject2;
                                    if (TwoStepVerificationActivity.h0(oedVar, true)) {
                                        Bundle bundle = new Bundle();
                                        SerializedData serializedData = new SerializedData(oedVar.getObjectSize());
                                        oedVar.serializeToStream(serializedData);
                                        bundle.putString("password", Utilities.f(serializedData.toByteArray()));
                                        pj6Var2.a2(6, true, bundle, false);
                                        break;
                                    } else {
                                        sk.u0(pj6Var2.getParentActivity(), md6.M0(2131743171, "UpdateAppAlert"), true);
                                        break;
                                    }
                                } else {
                                    pj6Var2.P1(md6.M0(2131745599, null), bvbVar2.text);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
