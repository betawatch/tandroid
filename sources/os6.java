// default package

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class os6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ os6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0762 A[LOOP:4: B:349:0x06f7->B:364:0x0762, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0742 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7, types: [e33] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, bv6, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v33 */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void afterTextChanged(Editable editable) {
        String str;
        boolean z;
        String str2;
        byte b;
        e33 e33Var;
        boolean z2;
        e33 e33Var2;
        String str3;
        ?? r6;
        e33 e33Var3;
        e33 e33Var4;
        kyc kycVar;
        String obj;
        int indexOf;
        kyc kycVar2;
        bea beaVar;
        int i = 4;
        long j = 0;
        str = "";
        ?? r13 = 0;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                break;
            case 3:
                dv6 dv6Var = (dv6) this.b;
                HashMap hashMap = dv6Var.L;
                ArrayList arrayList = dv6Var.K;
                bv6 bv6Var = dv6Var.a;
                ?? r5 = dv6Var.b;
                if (!dv6Var.O) {
                    dv6Var.O = true;
                    String i2 = ao8.i(bv6Var.getText().toString(), false);
                    bv6Var.setText(i2);
                    if (i2.length() == 0) {
                        dv6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        dv6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = pq7.f1().getString("phone_code_last_matched_".concat(substring), r13);
                                            e33Var2 = (e33) ds1.n(r14, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj2 = arrayList.get(i3);
                                                    i3++;
                                                    r13 = (e33) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            e33Var2 = (e33) list.get(0);
                                        }
                                        if (e33Var2 == null) {
                                            String str4 = i2.substring(i) + r5.getText().toString();
                                            bv6Var.setText(substring);
                                            str2 = str4;
                                            i2 = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            r14 = 1;
                                        }
                                    }
                                    e33Var2 = r13;
                                    if (e33Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = i2.substring(1) + r5.getText().toString();
                                i2 = i2.substring(0, 1);
                                bv6Var.setText(i2);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i4 = 0;
                        int i5 = 0;
                        e33 e33Var5 = null;
                        while (i5 < size2) {
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            e33 e33Var6 = (e33) obj3;
                            if (e33Var6.c.startsWith(i2)) {
                                int i6 = i4 + 1;
                                if (e33Var6.c.equals(i2)) {
                                    if (e33Var5 == null || !e33Var5.c.equals(e33Var6.c)) {
                                        i4 = i6;
                                    }
                                    e33Var5 = e33Var6;
                                } else {
                                    i4 = i6;
                                }
                            }
                        }
                        if (i4 == 1 && e33Var5 != null && str2 == null) {
                            str2 = i2.substring(e33Var5.c.length()) + r5.getText().toString();
                            i2 = e33Var5.c;
                            bv6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            e33Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = pq7.f1().getString("phone_code_last_matched_" + i2, null);
                            e33 e33Var7 = (e33) ds1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj4 = arrayList.get(i7);
                                    i7++;
                                    e33 e33Var8 = (e33) obj4;
                                    if (Objects.equals(e33Var8.d, string2)) {
                                        e33Var = e33Var8;
                                        b = 0;
                                    }
                                }
                            }
                            e33Var = e33Var7;
                            b = 0;
                        } else {
                            b = 0;
                            e33Var = (e33) list2.get(0);
                        }
                        if (e33Var != null) {
                            dv6Var.N = true;
                            dv6Var.J = e33Var;
                            dv6Var.u(i2, e33Var);
                            dv6Var.I = b;
                        } else {
                            dv6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            dv6Var.I = (byte) 2;
                        }
                        if (!z) {
                            bv6Var.setSelection(bv6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    dv6Var.O = z2;
                    break;
                }
                break;
            case 4:
                kl klVar = kl.a;
                tk7 tk7Var = (tk7) this.b;
                EditTextBoldCursor editTextBoldCursor = tk7Var.o1;
                tk7Var.C0((editable == null || editable.toString().isEmpty()) ? jl.j(0L, klVar) : jl.i(editable.toString(), klVar), false, false, true);
                tk7Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 5:
                vz7 vz7Var = (vz7) this.b;
                HashMap hashMap2 = vz7Var.u1;
                ArrayList arrayList2 = vz7Var.t1;
                if (!vz7Var.w1) {
                    vz7Var.w1 = true;
                    String i8 = ao8.i(vz7Var.G1.getText().toString(), false);
                    vz7Var.G1.setText(i8);
                    if (i8.length() == 0) {
                        vz7Var.B0(null);
                        vz7Var.I1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        e33Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = pq7.f1().getString("phone_code_last_matched_".concat(substring2), null);
                                        e33Var4 = (e33) ds1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    e33 e33Var9 = (e33) obj5;
                                                    if (Objects.equals(e33Var9.d, string3)) {
                                                        e33Var4 = e33Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        e33Var4 = (e33) list3.get(0);
                                    }
                                    if (e33Var4 != null) {
                                        String str5 = i8.substring(i) + vz7Var.I1.getText().toString();
                                        vz7Var.G1.setText(substring2);
                                        str3 = str5;
                                        i8 = substring2;
                                        r6 = true;
                                    } else {
                                        i--;
                                    }
                                } else {
                                    str3 = null;
                                    r6 = false;
                                }
                            }
                            if (r6 == false) {
                                str3 = i8.substring(1) + vz7Var.I1.getText().toString();
                                uz7 uz7Var = vz7Var.G1;
                                i8 = i8.substring(0, 1);
                                uz7Var.setText(i8);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        e33 e33Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            e33 e33Var11 = (e33) obj6;
                            if (e33Var11.c.startsWith(i8)) {
                                i10++;
                                if (e33Var11.c.equals(i8)) {
                                    e33Var10 = e33Var11;
                                }
                            }
                        }
                        if (i10 == 1 && e33Var10 != null && str3 == null) {
                            str3 = i8.substring(e33Var10.c.length()) + vz7Var.I1.getText().toString();
                            uz7 uz7Var2 = vz7Var.G1;
                            String str6 = e33Var10.c;
                            uz7Var2.setText(str6);
                            i8 = str6;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            e33Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = pq7.f1().getString("phone_code_last_matched_" + i8, null);
                            e33Var3 = (e33) ds1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        e33 e33Var12 = (e33) obj7;
                                        if (Objects.equals(e33Var12.d, string4)) {
                                            e33Var3 = e33Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            e33Var3 = (e33) list4.get(0);
                        }
                        if (e33Var3 != null) {
                            vz7Var.y1 = true;
                            vz7Var.C0(i8, e33Var3);
                        } else {
                            vz7Var.B0(null);
                            vz7Var.I1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            uz7 uz7Var3 = vz7Var.G1;
                            uz7Var3.setSelection(uz7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            vz7Var.I1.requestFocus();
                            vz7Var.I1.setText(str3);
                            uz7 uz7Var4 = vz7Var.I1;
                            uz7Var4.setSelection(uz7Var4.length());
                        }
                    }
                    vz7Var.w1 = false;
                    vz7Var.H0();
                    break;
                }
                break;
            case 6:
                c18 c18Var = (c18) this.b;
                if (c18Var.Q) {
                    c18Var.T1(editable.toString().trim());
                    break;
                }
                break;
            case 7:
                fa8 fa8Var = (fa8) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!fa8Var.v1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r15 = str.isEmpty() || ".".equals(str);
                    jl i13 = r15 ? null : jl.i(str, kl.b);
                    if (!r15) {
                        if (i13 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i13.b;
                        }
                    }
                    fa8Var.z0(j);
                    break;
                }
                break;
            case 8:
                ag8 ag8Var = (ag8) this.b;
                if (ag8Var.r.length() == 4 && yxa.p == 0) {
                    ag8Var.n(false);
                    break;
                }
                break;
            case 9:
                eq8 eq8Var = ((gq8) this.b).w0;
                if (eq8Var != null) {
                    eq8Var.s(editable);
                    break;
                }
                break;
            case 10:
                yx8 yx8Var = (yx8) this.b;
                int length = yx8Var.a.getText().length();
                fp0 fp0Var = yx8Var.L;
                int i14 = yx8Var.y;
                fp0Var.a(length > (i14 * 7) / 10, true);
                yx8Var.M.a(length > i14, true);
                yx8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 11:
                iea ieaVar = (iea) this.b;
                ImageView imageView = ieaVar.b;
                ad adVar = ieaVar.d;
                int i15 = adVar.length() > 0 ? 1 : 0;
                if (i15 != (imageView.getAlpha() == 0.0f ? 0 : 1)) {
                    imageView.animate().alpha(i15 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(i15 != 0 ? 1.0f : 0.1f).scaleY(i15 == 0 ? 0.1f : 1.0f).start();
                }
                ieaVar.a(adVar.getText().toString());
                break;
            case 12:
                break;
            case 13:
                pia piaVar = (pia) this.b;
                g10 g10Var = piaVar.h;
                String obj8 = (g10Var.getText() == null || cn.N3(g10Var.getText(), null).length() == 0) ? null : g10Var.getText().toString();
                piaVar.J.u(obj8, true, true);
                mja mjaVar = piaVar.n;
                if (mjaVar != null) {
                    mjaVar.Q1(null);
                    piaVar.n.R1(TextUtils.isEmpty(obj8), true);
                }
                if (g10Var != null) {
                    g10Var.clearAnimation();
                    g10Var.animate().translationX(0.0f).setInterpolator(m93.h).start();
                }
                piaVar.b(false);
                break;
            case 14:
                ((cka) this.b).k2 = editable.toString();
                cka ckaVar = (cka) this.b;
                if (!ckaVar.T1) {
                    String str7 = ckaVar.p2;
                    String str8 = ckaVar.k2;
                    if (str8 == null) {
                        str8 = "";
                    }
                    if (!TextUtils.equals(str7, str8)) {
                        ((cka) this.b).W0();
                        cka ckaVar2 = (cka) this.b;
                        String str9 = ckaVar2.k2;
                        ckaVar2.o2 = str9 != null && str9.length() > 0;
                    }
                    cka ckaVar3 = (cka) this.b;
                    String str10 = ckaVar3.A2;
                    String str11 = ckaVar3.k2;
                    if (!TextUtils.equals(str10, str11 != null ? str11 : "")) {
                        ((cka) this.b).V0();
                        cka ckaVar4 = (cka) this.b;
                        String str12 = ckaVar4.k2;
                        if (str12 != null && str12.length() > 3 && !TextUtils.isEmpty(pq7.v1(((cka) this.b).a).r4.X.f)) {
                            r15 = true;
                        }
                        ckaVar4.v2 = r15;
                    }
                    zja zjaVar = ((cka) this.b).r2;
                    cn.r(zjaVar);
                    cn.h3(zjaVar, 400L);
                    zja zjaVar2 = ((cka) this.b).C2;
                    cn.r(zjaVar2);
                    cn.h3(zjaVar2, 400L);
                }
                ((cka) this.b).i2.O(true);
                break;
            case 15:
                ola olaVar = (ola) this.b;
                if (!olaVar.h && (kycVar = olaVar.n) != null && editable != null) {
                    kycVar.a(editable.toString());
                    break;
                }
                break;
            case 16:
                uma umaVar = (uma) this.b;
                EditTextBoldCursor editTextBoldCursor2 = umaVar.l1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                umaVar.A0(r3 == false ? jl.i(editable.toString(), umaVar.x1.a) : jl.j(0L, umaVar.x1.a), false, false, true);
                umaVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 17:
                break;
            case 18:
                ttb ttbVar = (ttb) this.b;
                if (!ttbVar.n && (kycVar2 = ttbVar.r) != null && editable != null) {
                    kycVar2.a(editable.toString());
                    break;
                }
                break;
            case 19:
                izb izbVar = (izb) this.b;
                gzb gzbVar = izbVar.c;
                if (gzbVar != null && gzbVar.getVisibility() == 0) {
                    izbVar.e();
                    break;
                }
                break;
            case 20:
                b4c b4cVar = (b4c) this.b;
                if (!b4cVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    kp kpVar = b4cVar.h;
                    if (length2 > 16) {
                        kpVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        kpVar.setText("");
                    }
                    kyc kycVar3 = b4cVar.w;
                    if (kycVar3 != null) {
                        kycVar3.a(trim);
                    }
                    fi7 fi7Var = b4cVar.n;
                    if (fi7Var != null) {
                        fi7Var.M1 = true;
                        b4cVar.c.L3(fi7Var, null, false, false, false);
                        break;
                    }
                }
                break;
            case 21:
                qbc qbcVar = (qbc) this.b;
                if (!qbcVar.L) {
                    if (qbcVar.a.length() <= 0) {
                        qbcVar.d.setText(qbcVar.K);
                        break;
                    } else {
                        String str13 = "https://" + qbcVar.getMessagesController().S2 + "/addtheme/" + ((Object) qbcVar.a.getText());
                        String a0 = xo6.a0("ThemeHelpLink", null, 2131743627, str13);
                        int indexOf3 = a0.indexOf(str13);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str13, (e) qbcVar), indexOf3, str13.length() + indexOf3, 33);
                        }
                        qbcVar.d.setText(TextUtils.concat(qbcVar.K, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 22:
                String trim2 = editable.toString().trim();
                wic wicVar = (wic) this.b;
                String str14 = wicVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    wicVar.n = str;
                } else {
                    wicVar.n = "";
                }
                if (!str14.equals(str)) {
                    xf6 xf6Var = new xf6(1, null);
                    xf6Var.a(wicVar.n);
                    ps9 ps9Var = wicVar.w;
                    if (ps9Var != null) {
                        ps9Var.b(xf6Var, true);
                        break;
                    }
                }
                break;
            case 23:
                jlc jlcVar = (jlc) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                jlcVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    jlcVar.P = jlcVar.P.substring(1);
                }
                jlcVar.l(true);
                jlcVar.n();
                break;
            case 24:
                ((TwoStepVerificationActivity) this.b).c.a(editable.length() > 0, true);
                break;
            case 25:
                qxc qxcVar = (qxc) this.b;
                String obj9 = qxcVar.O.getText().toString();
                rxc rxcVar = qxcVar.P;
                int b2 = rxcVar.m1.getAdapter() == null ? 0 : rxcVar.m1.getAdapter().b();
                rxcVar.C0(obj9);
                if (TextUtils.isEmpty(obj9) && (beaVar = rxcVar.m1) != null) {
                    zo9 adapter = beaVar.getAdapter();
                    to9 to9Var = rxcVar.o1;
                    if (adapter != to9Var) {
                        bea beaVar2 = rxcVar.m1;
                        beaVar2.a2 = false;
                        beaVar2.b2 = false;
                        beaVar2.setAdapter(to9Var);
                        bea beaVar3 = rxcVar.m1;
                        beaVar3.a2 = true;
                        beaVar3.b2 = false;
                        if (b2 == 0) {
                            rxcVar.F0(0);
                        }
                    }
                }
                rxcVar.t1.setVisibility(0);
                break;
            case 26:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.R = false;
                    usersSelectActivity.Q = false;
                    vxc vxcVar = usersSelectActivity.h;
                    if (vxcVar.n) {
                        vxcVar.n = false;
                        vxcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(xo6.M0(2131747789, null));
                    break;
                } else {
                    vxc vxcVar2 = usersSelectActivity.h;
                    boolean z3 = vxcVar2.n;
                    if (!z3) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z3) {
                            vxcVar2.n = true;
                            vxcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(xo6.M0(2131747733, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 27:
                ebd ebdVar = (ebd) this.b;
                ebdVar.n = editable.toString();
                vad vadVar = ebdVar.R;
                if (vadVar != null) {
                    vadVar.invalidate();
                    break;
                }
                break;
            case 28:
                break;
            default:
                ((thd) this.b).K0();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ps6 ps6Var = (ps6) obj;
                is6 is6Var = ps6Var.W;
                if (ps6Var.V) {
                    ps6Var.removeCallbacks(is6Var);
                    is6Var.run();
                    break;
                }
                break;
            case 1:
                it6 it6Var = (it6) obj;
                gt6 gt6Var = it6Var.y;
                if (it6Var.x) {
                    it6Var.removeCallbacks(gt6Var);
                    gt6Var.run();
                    break;
                }
                break;
            case 2:
                iu6 iu6Var = (iu6) obj;
                ut6 ut6Var = iu6Var.x0;
                if (iu6Var.w0) {
                    iu6Var.removeCallbacks(ut6Var);
                    ut6Var.run();
                    break;
                }
                break;
            case 8:
                ag8 ag8Var = (ag8) obj;
                LinkedList linkedList = ag8Var.c0;
                LinkedList linkedList2 = ag8Var.b0;
                Drawable drawable = ag8Var.a;
                if (drawable instanceof dv7) {
                    dv7 dv7Var = (dv7) drawable;
                    dv7Var.A = null;
                    dv7Var.A();
                    float f = dv7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        dv7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        dv7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            ag8Var.a(dv7Var);
                            break;
                        } else {
                            linkedList2.offer(new f57((Object) this, z, (Object) dv7Var, (byte) 8));
                            linkedList.offer(Boolean.valueOf(z));
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            for (int i5 = 0; i5 < linkedList2.size(); i5++) {
                                Runnable runnable = (Runnable) linkedList2.get(i5);
                                if (((Boolean) linkedList.get(i5)).booleanValue() != z) {
                                    arrayList.add(runnable);
                                    arrayList2.add(Integer.valueOf(i5));
                                }
                            }
                            int size = arrayList.size();
                            int i6 = 0;
                            while (i6 < size) {
                                Object obj2 = arrayList.get(i6);
                                i6++;
                                linkedList2.remove((Runnable) obj2);
                            }
                            int size2 = arrayList2.size();
                            while (i4 < size2) {
                                Object obj3 = arrayList2.get(i4);
                                i4++;
                                int intValue = ((Integer) obj3).intValue();
                                if (intValue < linkedList.size()) {
                                    linkedList.remove(intValue);
                                }
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        p7 searchListener;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 12:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.J.getText();
                searchView.s0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.r0 && !searchView.k0 && isEmpty) {
                    searchView.O.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.Q.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                break;
            case 17:
                v4b v4bVar = (v4b) obj;
                v4bVar.t();
                searchListener = v4bVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(v4bVar.s);
                    break;
                }
                break;
            case 21:
                qbc qbcVar = (qbc) obj;
                if (!qbcVar.J) {
                    qbcVar.g0(qbcVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 28:
                ((ucd) obj).a(charSequence.toString());
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void e(Editable editable) {
    }

    private final void f(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void K(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void L(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void M(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void N(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void O(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void P(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void R(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void S(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void T(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void U(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void V(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void W(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void X(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Z(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void a0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
