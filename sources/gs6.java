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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gs6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gs6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:370:0x077c A[LOOP:4: B:355:0x0711->B:370:0x077c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x075c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7, types: [v23] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor, su6] */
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
        v23 v23Var;
        boolean z2;
        v23 v23Var2;
        String str3;
        ?? r6;
        v23 v23Var3;
        v23 v23Var4;
        ege egeVar;
        String obj;
        int indexOf;
        ege egeVar2;
        uca ucaVar;
        int i = 4;
        long j = 0;
        str = "";
        ?? r13 = 0;
        int i2 = 1;
        switch (this.a) {
            case 3:
                uu6 uu6Var = (uu6) this.b;
                HashMap hashMap = uu6Var.L;
                ArrayList arrayList = uu6Var.K;
                su6 su6Var = uu6Var.a;
                ?? r5 = uu6Var.b;
                if (!uu6Var.O) {
                    uu6Var.O = true;
                    String i3 = wm8.i(su6Var.getText().toString(), false);
                    su6Var.setText(i3);
                    if (i3.length() == 0) {
                        uu6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        uu6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i3.length() > 4) {
                            while (true) {
                                if (i >= i2) {
                                    String substring = i3.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i2) {
                                            String string = wp7.g1().getString("phone_code_last_matched_".concat(substring), r13);
                                            v23Var2 = (v23) wr1.n(i2, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    r13 = (v23) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            v23Var2 = (v23) list.get(0);
                                        }
                                        if (v23Var2 == null) {
                                            String str4 = i3.substring(i) + r5.getText().toString();
                                            su6Var.setText(substring);
                                            str2 = str4;
                                            i3 = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            i2 = 1;
                                        }
                                    }
                                    v23Var2 = r13;
                                    if (v23Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = i3.substring(1) + r5.getText().toString();
                                i3 = i3.substring(0, 1);
                                su6Var.setText(i3);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i5 = 0;
                        int i6 = 0;
                        v23 v23Var5 = null;
                        while (i6 < size2) {
                            Object obj3 = arrayList.get(i6);
                            i6++;
                            v23 v23Var6 = (v23) obj3;
                            if (v23Var6.c.startsWith(i3)) {
                                int i7 = i5 + 1;
                                if (v23Var6.c.equals(i3)) {
                                    if (v23Var5 == null || !v23Var5.c.equals(v23Var6.c)) {
                                        i5 = i7;
                                    }
                                    v23Var5 = v23Var6;
                                } else {
                                    i5 = i7;
                                }
                            }
                        }
                        if (i5 == 1 && v23Var5 != null && str2 == null) {
                            str2 = i3.substring(v23Var5.c.length()) + r5.getText().toString();
                            i3 = v23Var5.c;
                            su6Var.setText(i3);
                        }
                        List list2 = (List) hashMap.get(i3);
                        if (list2 == null) {
                            b = 0;
                            v23Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = wp7.g1().getString("phone_code_last_matched_" + i3, null);
                            v23 v23Var7 = (v23) wr1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj4 = arrayList.get(i8);
                                    i8++;
                                    v23 v23Var8 = (v23) obj4;
                                    if (Objects.equals(v23Var8.d, string2)) {
                                        v23Var = v23Var8;
                                        b = 0;
                                    }
                                }
                            }
                            v23Var = v23Var7;
                            b = 0;
                        } else {
                            b = 0;
                            v23Var = (v23) list2.get(0);
                        }
                        if (v23Var != null) {
                            uu6Var.N = true;
                            uu6Var.J = v23Var;
                            uu6Var.u(i3, v23Var);
                            uu6Var.I = b;
                        } else {
                            uu6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            uu6Var.I = (byte) 2;
                        }
                        if (!z) {
                            su6Var.setSelection(su6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    uu6Var.O = z2;
                    break;
                }
                break;
            case 4:
                il ilVar = il.a;
                vj7 vj7Var = (vj7) this.b;
                EditTextBoldCursor editTextBoldCursor = vj7Var.o1;
                vj7Var.C0((editable == null || editable.toString().isEmpty()) ? hl.j(0L, ilVar) : hl.i(editable.toString(), ilVar), false, false, true);
                vj7Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 5:
                dz7 dz7Var = (dz7) this.b;
                HashMap hashMap2 = dz7Var.u1;
                ArrayList arrayList2 = dz7Var.t1;
                if (!dz7Var.w1) {
                    dz7Var.w1 = true;
                    String i9 = wm8.i(dz7Var.G1.getText().toString(), false);
                    dz7Var.G1.setText(i9);
                    if (i9.length() == 0) {
                        dz7Var.B0(null);
                        dz7Var.I1.setHintText((String) null);
                    } else {
                        if (i9.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i9.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        v23Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = wp7.g1().getString("phone_code_last_matched_".concat(substring2), null);
                                        v23Var4 = (v23) wr1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 < size4) {
                                                    Object obj5 = arrayList2.get(i10);
                                                    i10++;
                                                    v23 v23Var9 = (v23) obj5;
                                                    if (Objects.equals(v23Var9.d, string3)) {
                                                        v23Var4 = v23Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        v23Var4 = (v23) list3.get(0);
                                    }
                                    if (v23Var4 != null) {
                                        String str5 = i9.substring(i) + dz7Var.I1.getText().toString();
                                        dz7Var.G1.setText(substring2);
                                        str3 = str5;
                                        i9 = substring2;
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
                                str3 = i9.substring(1) + dz7Var.I1.getText().toString();
                                cz7 cz7Var = dz7Var.G1;
                                i9 = i9.substring(0, 1);
                                cz7Var.setText(i9);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        v23 v23Var10 = null;
                        int i11 = 0;
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj6 = arrayList2.get(i12);
                            i12++;
                            v23 v23Var11 = (v23) obj6;
                            if (v23Var11.c.startsWith(i9)) {
                                i11++;
                                if (v23Var11.c.equals(i9)) {
                                    v23Var10 = v23Var11;
                                }
                            }
                        }
                        if (i11 == 1 && v23Var10 != null && str3 == null) {
                            str3 = i9.substring(v23Var10.c.length()) + dz7Var.I1.getText().toString();
                            cz7 cz7Var2 = dz7Var.G1;
                            String str6 = v23Var10.c;
                            cz7Var2.setText(str6);
                            i9 = str6;
                        }
                        List list4 = (List) hashMap2.get(i9);
                        if (list4 == null) {
                            v23Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = wp7.g1().getString("phone_code_last_matched_" + i9, null);
                            v23Var3 = (v23) wr1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i13 = 0;
                                while (true) {
                                    if (i13 < size6) {
                                        Object obj7 = arrayList2.get(i13);
                                        i13++;
                                        v23 v23Var12 = (v23) obj7;
                                        if (Objects.equals(v23Var12.d, string4)) {
                                            v23Var3 = v23Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            v23Var3 = (v23) list4.get(0);
                        }
                        if (v23Var3 != null) {
                            dz7Var.y1 = true;
                            dz7Var.C0(i9, v23Var3);
                        } else {
                            dz7Var.B0(null);
                            dz7Var.I1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            cz7 cz7Var3 = dz7Var.G1;
                            cz7Var3.setSelection(cz7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            dz7Var.I1.requestFocus();
                            dz7Var.I1.setText(str3);
                            cz7 cz7Var4 = dz7Var.I1;
                            cz7Var4.setSelection(cz7Var4.length());
                        }
                    }
                    dz7Var.w1 = false;
                    dz7Var.H0();
                    break;
                }
                break;
            case 6:
                k08 k08Var = (k08) this.b;
                if (k08Var.Q) {
                    k08Var.T1(editable.toString().trim());
                    break;
                }
                break;
            case 7:
                c98 c98Var = (c98) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!c98Var.v1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r14 = str.isEmpty() || ".".equals(str);
                    hl i14 = r14 ? null : hl.i(str, il.b);
                    if (!r14) {
                        if (i14 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i14.b;
                        }
                    }
                    c98Var.z0(j);
                    break;
                }
                break;
            case 8:
                ve8 ve8Var = (ve8) this.b;
                if (ve8Var.r.length() == 4 && pwa.p == 0) {
                    ve8Var.n(false);
                    break;
                }
                break;
            case 9:
                zo8 zo8Var = ((bp8) this.b).w0;
                if (zo8Var != null) {
                    zo8Var.x(editable);
                    break;
                }
                break;
            case 10:
                tw8 tw8Var = (tw8) this.b;
                int length = tw8Var.a.getText().length();
                bp0 bp0Var = tw8Var.L;
                int i15 = tw8Var.y;
                bp0Var.a(length > (i15 * 7) / 10, true);
                tw8Var.M.a(length > i15, true);
                tw8Var.f.l(Integer.toString(i15 - length), false);
                break;
            case 11:
                dv9 dv9Var = (dv9) this.b;
                if (dv9Var.c2 != null) {
                    dv9Var.c2 = null;
                    dv9Var.Z1.i(oo6.M0(2131754012, null), true, true);
                    kce kceVar = dv9Var.T1;
                    if (kceVar != null) {
                        kceVar.O(true);
                    }
                }
                dv9Var.U0();
                break;
            case 12:
                bda bdaVar = (bda) this.b;
                ImageView imageView = bdaVar.b;
                ad adVar = bdaVar.d;
                boolean z3 = adVar.length() > 0;
                if (z3 != (imageView.getAlpha() != 0.0f)) {
                    imageView.animate().alpha(z3 ? 1.0f : 0.0f).setDuration(150L).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).start();
                }
                bdaVar.a(adVar.getText().toString());
                break;
            case 14:
                hha hhaVar = (hha) this.b;
                e10 e10Var = hhaVar.h;
                String obj8 = (e10Var.getText() == null || an.O3(e10Var.getText(), null).length() == 0) ? null : e10Var.getText().toString();
                hhaVar.J.u(obj8, true, true);
                eia eiaVar = hhaVar.n;
                if (eiaVar != null) {
                    eiaVar.R1(null);
                    hhaVar.n.S1(TextUtils.isEmpty(obj8), true);
                }
                if (e10Var != null) {
                    e10Var.clearAnimation();
                    e10Var.animate().translationX(0.0f).setInterpolator(c93.h).start();
                }
                hhaVar.b(false);
                break;
            case 15:
                ((uia) this.b).k2 = editable.toString();
                uia uiaVar = (uia) this.b;
                if (!uiaVar.T1) {
                    String str7 = uiaVar.p2;
                    String str8 = uiaVar.k2;
                    if (str8 == null) {
                        str8 = "";
                    }
                    if (!TextUtils.equals(str7, str8)) {
                        ((uia) this.b).W0();
                        uia uiaVar2 = (uia) this.b;
                        String str9 = uiaVar2.k2;
                        uiaVar2.o2 = str9 != null && str9.length() > 0;
                    }
                    uia uiaVar3 = (uia) this.b;
                    String str10 = uiaVar3.A2;
                    String str11 = uiaVar3.k2;
                    if (!TextUtils.equals(str10, str11 != null ? str11 : "")) {
                        ((uia) this.b).V0();
                        uia uiaVar4 = (uia) this.b;
                        String str12 = uiaVar4.k2;
                        if (str12 != null && str12.length() > 3 && !TextUtils.isEmpty(wp7.w1(((uia) this.b).a).r4.W.f)) {
                            r14 = true;
                        }
                        uiaVar4.v2 = r14;
                    }
                    ria riaVar = ((uia) this.b).r2;
                    an.r(riaVar);
                    an.i3(riaVar, 400L);
                    ria riaVar2 = ((uia) this.b).C2;
                    an.r(riaVar2);
                    an.i3(riaVar2, 400L);
                }
                ((uia) this.b).i2.O(true);
                break;
            case 16:
                gka gkaVar = (gka) this.b;
                if (!gkaVar.h && (egeVar = gkaVar.n) != null && editable != null) {
                    egeVar.a(editable.toString());
                    break;
                }
                break;
            case 17:
                mla mlaVar = (mla) this.b;
                EditTextBoldCursor editTextBoldCursor2 = mlaVar.l1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                mlaVar.A0(r3 == false ? hl.i(editable.toString(), mlaVar.x1.a) : hl.j(0L, mlaVar.x1.a), false, false, true);
                mlaVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 19:
                nsb nsbVar = (nsb) this.b;
                if (!nsbVar.n && (egeVar2 = nsbVar.r) != null && editable != null) {
                    egeVar2.a(editable.toString());
                    break;
                }
                break;
            case 20:
                vxb vxbVar = (vxb) this.b;
                txb txbVar = vxbVar.c;
                if (txbVar != null && txbVar.getVisibility() == 0) {
                    vxbVar.e();
                    break;
                }
                break;
            case 21:
                xld xldVar = (xld) this.b;
                if (!xldVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    ip ipVar = xldVar.h;
                    if (length2 > 16) {
                        ipVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        ipVar.setText("");
                    }
                    ege egeVar3 = xldVar.w;
                    if (egeVar3 != null) {
                        egeVar3.a(trim);
                    }
                    hh7 hh7Var = xldVar.n;
                    if (hh7Var != null) {
                        hh7Var.M1 = true;
                        xldVar.c.M3(hh7Var, null, false, false, false);
                        break;
                    }
                }
                break;
            case 22:
                jtd jtdVar = (jtd) this.b;
                if (!jtdVar.L) {
                    if (jtdVar.a.length() <= 0) {
                        jtdVar.d.setText(jtdVar.K);
                        break;
                    } else {
                        String str13 = "https://" + jtdVar.getMessagesController().S2 + "/addtheme/" + ((Object) jtdVar.a.getText());
                        String a0 = oo6.a0("ThemeHelpLink", null, 2131743630, str13);
                        int indexOf3 = a0.indexOf(str13);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str13, (e) jtdVar), indexOf3, str13.length() + indexOf3, 33);
                        }
                        jtdVar.d.setText(TextUtils.concat(jtdVar.K, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 23:
                String trim2 = editable.toString().trim();
                n0e n0eVar = (n0e) this.b;
                String str14 = n0eVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    n0eVar.n = str;
                } else {
                    n0eVar.n = "";
                }
                if (!str14.equals(str)) {
                    nf6 nf6Var = new nf6(1, null);
                    nf6Var.a(n0eVar.n);
                    kr9 kr9Var = n0eVar.w;
                    if (kr9Var != null) {
                        kr9Var.b(nf6Var, true);
                        break;
                    }
                }
                break;
            case 24:
                a3e a3eVar = (a3e) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                a3eVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    a3eVar.P = a3eVar.P.substring(1);
                }
                a3eVar.l(true);
                a3eVar.n();
                break;
            case 25:
                ((TwoStepVerificationActivity) this.b).c.a(editable.length() > 0, true);
                break;
            case 26:
                kfe kfeVar = (kfe) this.b;
                String obj9 = kfeVar.O.getText().toString();
                lfe lfeVar = kfeVar.P;
                int b2 = lfeVar.m1.getAdapter() == null ? 0 : lfeVar.m1.getAdapter().b();
                lfeVar.C0(obj9);
                if (TextUtils.isEmpty(obj9) && (ucaVar = lfeVar.m1) != null) {
                    un9 adapter = ucaVar.getAdapter();
                    on9 on9Var = lfeVar.o1;
                    if (adapter != on9Var) {
                        uca ucaVar2 = lfeVar.m1;
                        ucaVar2.a2 = false;
                        ucaVar2.b2 = false;
                        ucaVar2.setAdapter(on9Var);
                        uca ucaVar3 = lfeVar.m1;
                        ucaVar3.a2 = true;
                        ucaVar3.b2 = false;
                        if (b2 == 0) {
                            lfeVar.F0(0);
                        }
                    }
                }
                lfeVar.t1.setVisibility(0);
                break;
            case 27:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.R = false;
                    usersSelectActivity.Q = false;
                    pfe pfeVar = usersSelectActivity.h;
                    if (pfeVar.n) {
                        pfeVar.n = false;
                        pfeVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(oo6.M0(2131747792, null));
                    break;
                } else {
                    pfe pfeVar2 = usersSelectActivity.h;
                    boolean z4 = pfeVar2.n;
                    if (!z4) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z4) {
                            pfeVar2.n = true;
                            pfeVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(oo6.M0(2131747736, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 28:
                xse xseVar = (xse) this.b;
                xseVar.n = editable.toString();
                mse mseVar = xseVar.R;
                if (mseVar != null) {
                    mseVar.invalidate();
                    break;
                }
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
                hs6 hs6Var = (hs6) obj;
                zr6 zr6Var = hs6Var.W;
                if (hs6Var.V) {
                    hs6Var.removeCallbacks(zr6Var);
                    zr6Var.run();
                    break;
                }
                break;
            case 1:
                zs6 zs6Var = (zs6) obj;
                xs6 xs6Var = zs6Var.y;
                if (zs6Var.x) {
                    zs6Var.removeCallbacks(xs6Var);
                    xs6Var.run();
                    break;
                }
                break;
            case 2:
                au6 au6Var = (au6) obj;
                lt6 lt6Var = au6Var.x0;
                if (au6Var.w0) {
                    au6Var.removeCallbacks(lt6Var);
                    lt6Var.run();
                    break;
                }
                break;
            case 8:
                ve8 ve8Var = (ve8) obj;
                LinkedList linkedList = ve8Var.c0;
                LinkedList linkedList2 = ve8Var.b0;
                Drawable drawable = ve8Var.a;
                if (drawable instanceof lu7) {
                    lu7 lu7Var = (lu7) drawable;
                    lu7Var.A = null;
                    lu7Var.A();
                    float f = lu7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        lu7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        lu7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            ve8Var.a(lu7Var);
                            break;
                        } else {
                            linkedList2.offer(new k47((Object) this, z, (Object) lu7Var, (byte) 8));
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
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                break;
            case 13:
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
            case 14:
            case 15:
            case 16:
            case 17:
                break;
            case 18:
                o3b o3bVar = (o3b) obj;
                o3bVar.u();
                searchListener = o3bVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(o3bVar.s);
                    break;
                }
                break;
            case 19:
            case 20:
            case 21:
                break;
            case 22:
                jtd jtdVar = (jtd) obj;
                if (!jtdVar.J) {
                    jtdVar.h0(jtdVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
                break;
            default:
                ((nue) obj).a(charSequence.toString());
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
