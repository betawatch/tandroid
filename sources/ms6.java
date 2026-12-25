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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ms6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ms6(Object obj, byte b) {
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
    /* JADX WARN: Type inference failed for: r13v7, types: [c33] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor, yu6] */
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
        c33 c33Var;
        boolean z2;
        c33 c33Var2;
        String str3;
        ?? r6;
        c33 c33Var3;
        c33 c33Var4;
        cxc cxcVar;
        String obj;
        int indexOf;
        cxc cxcVar2;
        bda bdaVar;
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
                av6 av6Var = (av6) this.b;
                HashMap hashMap = av6Var.L;
                ArrayList arrayList = av6Var.K;
                yu6 yu6Var = av6Var.a;
                ?? r5 = av6Var.b;
                if (!av6Var.O) {
                    av6Var.O = true;
                    String i2 = an8.i(yu6Var.getText().toString(), false);
                    yu6Var.setText(i2);
                    if (i2.length() == 0) {
                        av6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        av6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = cq7.g1().getString("phone_code_last_matched_".concat(substring), r13);
                                            c33Var2 = (c33) bs1.n(r14, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj2 = arrayList.get(i3);
                                                    i3++;
                                                    r13 = (c33) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            c33Var2 = (c33) list.get(0);
                                        }
                                        if (c33Var2 == null) {
                                            String str4 = i2.substring(i) + r5.getText().toString();
                                            yu6Var.setText(substring);
                                            str2 = str4;
                                            i2 = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            r14 = 1;
                                        }
                                    }
                                    c33Var2 = r13;
                                    if (c33Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = i2.substring(1) + r5.getText().toString();
                                i2 = i2.substring(0, 1);
                                yu6Var.setText(i2);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i4 = 0;
                        int i5 = 0;
                        c33 c33Var5 = null;
                        while (i5 < size2) {
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            c33 c33Var6 = (c33) obj3;
                            if (c33Var6.c.startsWith(i2)) {
                                int i6 = i4 + 1;
                                if (c33Var6.c.equals(i2)) {
                                    if (c33Var5 == null || !c33Var5.c.equals(c33Var6.c)) {
                                        i4 = i6;
                                    }
                                    c33Var5 = c33Var6;
                                } else {
                                    i4 = i6;
                                }
                            }
                        }
                        if (i4 == 1 && c33Var5 != null && str2 == null) {
                            str2 = i2.substring(c33Var5.c.length()) + r5.getText().toString();
                            i2 = c33Var5.c;
                            yu6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            c33Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = cq7.g1().getString("phone_code_last_matched_" + i2, null);
                            c33 c33Var7 = (c33) bs1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj4 = arrayList.get(i7);
                                    i7++;
                                    c33 c33Var8 = (c33) obj4;
                                    if (Objects.equals(c33Var8.d, string2)) {
                                        c33Var = c33Var8;
                                        b = 0;
                                    }
                                }
                            }
                            c33Var = c33Var7;
                            b = 0;
                        } else {
                            b = 0;
                            c33Var = (c33) list2.get(0);
                        }
                        if (c33Var != null) {
                            av6Var.N = true;
                            av6Var.J = c33Var;
                            av6Var.u(i2, c33Var);
                            av6Var.I = b;
                        } else {
                            av6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            av6Var.I = (byte) 2;
                        }
                        if (!z) {
                            yu6Var.setSelection(yu6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    av6Var.O = z2;
                    break;
                }
                break;
            case 4:
                kl klVar = kl.a;
                ek7 ek7Var = (ek7) this.b;
                EditTextBoldCursor editTextBoldCursor = ek7Var.o1;
                ek7Var.C0((editable == null || editable.toString().isEmpty()) ? jl.j(0L, klVar) : jl.i(editable.toString(), klVar), false, false, true);
                ek7Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 5:
                hz7 hz7Var = (hz7) this.b;
                HashMap hashMap2 = hz7Var.u1;
                ArrayList arrayList2 = hz7Var.t1;
                if (!hz7Var.w1) {
                    hz7Var.w1 = true;
                    String i8 = an8.i(hz7Var.G1.getText().toString(), false);
                    hz7Var.G1.setText(i8);
                    if (i8.length() == 0) {
                        hz7Var.B0(null);
                        hz7Var.I1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        c33Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = cq7.g1().getString("phone_code_last_matched_".concat(substring2), null);
                                        c33Var4 = (c33) bs1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    c33 c33Var9 = (c33) obj5;
                                                    if (Objects.equals(c33Var9.d, string3)) {
                                                        c33Var4 = c33Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        c33Var4 = (c33) list3.get(0);
                                    }
                                    if (c33Var4 != null) {
                                        String str5 = i8.substring(i) + hz7Var.I1.getText().toString();
                                        hz7Var.G1.setText(substring2);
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
                                str3 = i8.substring(1) + hz7Var.I1.getText().toString();
                                gz7 gz7Var = hz7Var.G1;
                                i8 = i8.substring(0, 1);
                                gz7Var.setText(i8);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        c33 c33Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            c33 c33Var11 = (c33) obj6;
                            if (c33Var11.c.startsWith(i8)) {
                                i10++;
                                if (c33Var11.c.equals(i8)) {
                                    c33Var10 = c33Var11;
                                }
                            }
                        }
                        if (i10 == 1 && c33Var10 != null && str3 == null) {
                            str3 = i8.substring(c33Var10.c.length()) + hz7Var.I1.getText().toString();
                            gz7 gz7Var2 = hz7Var.G1;
                            String str6 = c33Var10.c;
                            gz7Var2.setText(str6);
                            i8 = str6;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            c33Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = cq7.g1().getString("phone_code_last_matched_" + i8, null);
                            c33Var3 = (c33) bs1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        c33 c33Var12 = (c33) obj7;
                                        if (Objects.equals(c33Var12.d, string4)) {
                                            c33Var3 = c33Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            c33Var3 = (c33) list4.get(0);
                        }
                        if (c33Var3 != null) {
                            hz7Var.y1 = true;
                            hz7Var.C0(i8, c33Var3);
                        } else {
                            hz7Var.B0(null);
                            hz7Var.I1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            gz7 gz7Var3 = hz7Var.G1;
                            gz7Var3.setSelection(gz7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            hz7Var.I1.requestFocus();
                            hz7Var.I1.setText(str3);
                            gz7 gz7Var4 = hz7Var.I1;
                            gz7Var4.setSelection(gz7Var4.length());
                        }
                    }
                    hz7Var.w1 = false;
                    hz7Var.H0();
                    break;
                }
                break;
            case 6:
                o08 o08Var = (o08) this.b;
                if (o08Var.Q) {
                    o08Var.T1(editable.toString().trim());
                    break;
                }
                break;
            case 7:
                h98 h98Var = (h98) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!h98Var.v1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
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
                    h98Var.z0(j);
                    break;
                }
                break;
            case 8:
                af8 af8Var = (af8) this.b;
                if (af8Var.r.length() == 4 && xwa.p == 0) {
                    af8Var.n(false);
                    break;
                }
                break;
            case 9:
                ep8 ep8Var = ((gp8) this.b).w0;
                if (ep8Var != null) {
                    ep8Var.s(editable);
                    break;
                }
                break;
            case 10:
                yw8 yw8Var = (yw8) this.b;
                int length = yw8Var.a.getText().length();
                ep0 ep0Var = yw8Var.L;
                int i14 = yw8Var.y;
                ep0Var.a(length > (i14 * 7) / 10, true);
                yw8Var.M.a(length > i14, true);
                yw8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 11:
                ida idaVar = (ida) this.b;
                ImageView imageView = idaVar.b;
                ad adVar = idaVar.d;
                int i15 = adVar.length() > 0 ? 1 : 0;
                if (i15 != (imageView.getAlpha() == 0.0f ? 0 : 1)) {
                    imageView.animate().alpha(i15 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(i15 != 0 ? 1.0f : 0.1f).scaleY(i15 == 0 ? 0.1f : 1.0f).start();
                }
                idaVar.a(adVar.getText().toString());
                break;
            case 12:
                break;
            case 13:
                oha ohaVar = (oha) this.b;
                g10 g10Var = ohaVar.h;
                String obj8 = (g10Var.getText() == null || cn.N3(g10Var.getText(), null).length() == 0) ? null : g10Var.getText().toString();
                ohaVar.J.u(obj8, true, true);
                mia miaVar = ohaVar.n;
                if (miaVar != null) {
                    miaVar.R1(null);
                    ohaVar.n.S1(TextUtils.isEmpty(obj8), true);
                }
                if (g10Var != null) {
                    g10Var.clearAnimation();
                    g10Var.animate().translationX(0.0f).setInterpolator(k93.h).start();
                }
                ohaVar.b(false);
                break;
            case 14:
                ((cja) this.b).k2 = editable.toString();
                cja cjaVar = (cja) this.b;
                if (!cjaVar.T1) {
                    String str7 = cjaVar.p2;
                    String str8 = cjaVar.k2;
                    if (str8 == null) {
                        str8 = "";
                    }
                    if (!TextUtils.equals(str7, str8)) {
                        ((cja) this.b).W0();
                        cja cjaVar2 = (cja) this.b;
                        String str9 = cjaVar2.k2;
                        cjaVar2.o2 = str9 != null && str9.length() > 0;
                    }
                    cja cjaVar3 = (cja) this.b;
                    String str10 = cjaVar3.A2;
                    String str11 = cjaVar3.k2;
                    if (!TextUtils.equals(str10, str11 != null ? str11 : "")) {
                        ((cja) this.b).V0();
                        cja cjaVar4 = (cja) this.b;
                        String str12 = cjaVar4.k2;
                        if (str12 != null && str12.length() > 3 && !TextUtils.isEmpty(cq7.w1(((cja) this.b).a).r4.X.f)) {
                            r15 = true;
                        }
                        cjaVar4.v2 = r15;
                    }
                    zia ziaVar = ((cja) this.b).r2;
                    cn.r(ziaVar);
                    cn.h3(ziaVar, 400L);
                    zia ziaVar2 = ((cja) this.b).C2;
                    cn.r(ziaVar2);
                    cn.h3(ziaVar2, 400L);
                }
                ((cja) this.b).i2.O(true);
                break;
            case 15:
                nka nkaVar = (nka) this.b;
                if (!nkaVar.h && (cxcVar = nkaVar.n) != null && editable != null) {
                    cxcVar.a(editable.toString());
                    break;
                }
                break;
            case 16:
                ula ulaVar = (ula) this.b;
                EditTextBoldCursor editTextBoldCursor2 = ulaVar.l1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                ulaVar.A0(r3 == false ? jl.i(editable.toString(), ulaVar.x1.a) : jl.j(0L, ulaVar.x1.a), false, false, true);
                ulaVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 17:
                break;
            case 18:
                vsb vsbVar = (vsb) this.b;
                if (!vsbVar.n && (cxcVar2 = vsbVar.r) != null && editable != null) {
                    cxcVar2.a(editable.toString());
                    break;
                }
                break;
            case 19:
                cyb cybVar = (cyb) this.b;
                ayb aybVar = cybVar.c;
                if (aybVar != null && aybVar.getVisibility() == 0) {
                    cybVar.e();
                    break;
                }
                break;
            case 20:
                v2c v2cVar = (v2c) this.b;
                if (!v2cVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    kp kpVar = v2cVar.h;
                    if (length2 > 16) {
                        kpVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        kpVar.setText("");
                    }
                    cxc cxcVar3 = v2cVar.w;
                    if (cxcVar3 != null) {
                        cxcVar3.a(trim);
                    }
                    qh7 qh7Var = v2cVar.n;
                    if (qh7Var != null) {
                        qh7Var.M1 = true;
                        v2cVar.c.L3(qh7Var, null, false, false, false);
                        break;
                    }
                }
                break;
            case 21:
                hac hacVar = (hac) this.b;
                if (!hacVar.L) {
                    if (hacVar.a.length() <= 0) {
                        hacVar.d.setText(hacVar.K);
                        break;
                    } else {
                        String str13 = "https://" + hacVar.getMessagesController().S2 + "/addtheme/" + ((Object) hacVar.a.getText());
                        String a0 = uo6.a0("ThemeHelpLink", null, 2131743630, str13);
                        int indexOf3 = a0.indexOf(str13);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str13, (e) hacVar), indexOf3, str13.length() + indexOf3, 33);
                        }
                        hacVar.d.setText(TextUtils.concat(hacVar.K, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 22:
                String trim2 = editable.toString().trim();
                mhc mhcVar = (mhc) this.b;
                String str14 = mhcVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    mhcVar.n = str;
                } else {
                    mhcVar.n = "";
                }
                if (!str14.equals(str)) {
                    uf6 uf6Var = new uf6(1, null);
                    uf6Var.a(mhcVar.n);
                    pr9 pr9Var = mhcVar.w;
                    if (pr9Var != null) {
                        pr9Var.b(uf6Var, true);
                        break;
                    }
                }
                break;
            case 23:
                zjc zjcVar = (zjc) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                zjcVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    zjcVar.P = zjcVar.P.substring(1);
                }
                zjcVar.l(true);
                zjcVar.n();
                break;
            case 24:
                ((TwoStepVerificationActivity) this.b).c.a(editable.length() > 0, true);
                break;
            case 25:
                iwc iwcVar = (iwc) this.b;
                String obj9 = iwcVar.O.getText().toString();
                jwc jwcVar = iwcVar.P;
                int b2 = jwcVar.m1.getAdapter() == null ? 0 : jwcVar.m1.getAdapter().b();
                jwcVar.C0(obj9);
                if (TextUtils.isEmpty(obj9) && (bdaVar = jwcVar.m1) != null) {
                    zn9 adapter = bdaVar.getAdapter();
                    tn9 tn9Var = jwcVar.o1;
                    if (adapter != tn9Var) {
                        bda bdaVar2 = jwcVar.m1;
                        bdaVar2.a2 = false;
                        bdaVar2.b2 = false;
                        bdaVar2.setAdapter(tn9Var);
                        bda bdaVar3 = jwcVar.m1;
                        bdaVar3.a2 = true;
                        bdaVar3.b2 = false;
                        if (b2 == 0) {
                            jwcVar.F0(0);
                        }
                    }
                }
                jwcVar.t1.setVisibility(0);
                break;
            case 26:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.R = false;
                    usersSelectActivity.Q = false;
                    nwc nwcVar = usersSelectActivity.h;
                    if (nwcVar.n) {
                        nwcVar.n = false;
                        nwcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(uo6.M0(2131747792, null));
                    break;
                } else {
                    nwc nwcVar2 = usersSelectActivity.h;
                    boolean z3 = nwcVar2.n;
                    if (!z3) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z3) {
                            nwcVar2.n = true;
                            nwcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(uo6.M0(2131747736, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 27:
                u9d u9dVar = (u9d) this.b;
                u9dVar.n = editable.toString();
                j9d j9dVar = u9dVar.R;
                if (j9dVar != null) {
                    j9dVar.invalidate();
                    break;
                }
                break;
            case 28:
                break;
            default:
                ((kgd) this.b).K0();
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
                ns6 ns6Var = (ns6) obj;
                fs6 fs6Var = ns6Var.W;
                if (ns6Var.V) {
                    ns6Var.removeCallbacks(fs6Var);
                    fs6Var.run();
                    break;
                }
                break;
            case 1:
                ft6 ft6Var = (ft6) obj;
                dt6 dt6Var = ft6Var.y;
                if (ft6Var.x) {
                    ft6Var.removeCallbacks(dt6Var);
                    dt6Var.run();
                    break;
                }
                break;
            case 2:
                fu6 fu6Var = (fu6) obj;
                rt6 rt6Var = fu6Var.x0;
                if (fu6Var.w0) {
                    fu6Var.removeCallbacks(rt6Var);
                    rt6Var.run();
                    break;
                }
                break;
            case 8:
                af8 af8Var = (af8) obj;
                LinkedList linkedList = af8Var.c0;
                LinkedList linkedList2 = af8Var.b0;
                Drawable drawable = af8Var.a;
                if (drawable instanceof pu7) {
                    pu7 pu7Var = (pu7) drawable;
                    pu7Var.A = null;
                    pu7Var.A();
                    float f = pu7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        pu7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        pu7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            af8Var.a(pu7Var);
                            break;
                        } else {
                            linkedList2.offer(new r47((Object) this, z, (Object) pu7Var, (byte) 8));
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
                v3b v3bVar = (v3b) obj;
                v3bVar.u();
                searchListener = v3bVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(v3bVar.s);
                    break;
                }
                break;
            case 21:
                hac hacVar = (hac) obj;
                if (!hacVar.J) {
                    hacVar.g0(hacVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 28:
                ((kbd) obj).a(charSequence.toString());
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
