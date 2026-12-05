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
import java.util.Locale;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class am6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ am6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0889 A[LOOP:4: B:414:0x081e->B:429:0x0889, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0869 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7, types: [d03] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor, zl6] */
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
        d03 d03Var;
        boolean z2;
        d03 d03Var2;
        String str3;
        ?? r6;
        d03 d03Var3;
        d03 d03Var4;
        fkc fkcVar;
        String obj;
        int indexOf;
        fkc fkcVar2;
        y2a y2aVar;
        int i = 4;
        long j = 0;
        str = "";
        ?? r13 = 0;
        r13 = null;
        r13 = null;
        r13 = null;
        String str4 = null;
        r15 = false;
        r15 = false;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                cm6 cm6Var = (cm6) this.b;
                HashMap hashMap = cm6Var.I;
                ArrayList arrayList = cm6Var.H;
                zl6 zl6Var = cm6Var.a;
                ?? r5 = cm6Var.b;
                if (!cm6Var.L) {
                    cm6Var.L = true;
                    String i2 = nd8.i(zl6Var.getText().toString(), false);
                    zl6Var.setText(i2);
                    if (i2.length() == 0) {
                        cm6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        cm6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = kh7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            d03Var2 = (d03) cq1.n(r14, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj2 = arrayList.get(i3);
                                                    i3++;
                                                    r13 = (d03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            d03Var2 = (d03) list.get(0);
                                        }
                                        if (d03Var2 == null) {
                                            String str5 = i2.substring(i) + r5.getText().toString();
                                            zl6Var.setText(substring);
                                            str2 = str5;
                                            i2 = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            r14 = 1;
                                        }
                                    }
                                    d03Var2 = r13;
                                    if (d03Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = i2.substring(1) + r5.getText().toString();
                                i2 = i2.substring(0, 1);
                                zl6Var.setText(i2);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i4 = 0;
                        int i5 = 0;
                        d03 d03Var5 = null;
                        while (i5 < size2) {
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            d03 d03Var6 = (d03) obj3;
                            if (d03Var6.c.startsWith(i2)) {
                                int i6 = i4 + 1;
                                if (d03Var6.c.equals(i2)) {
                                    if (d03Var5 == null || !d03Var5.c.equals(d03Var6.c)) {
                                        i4 = i6;
                                    }
                                    d03Var5 = d03Var6;
                                } else {
                                    i4 = i6;
                                }
                            }
                        }
                        if (i4 == 1 && d03Var5 != null && str2 == null) {
                            str2 = i2.substring(d03Var5.c.length()) + r5.getText().toString();
                            i2 = d03Var5.c;
                            zl6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            d03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = kh7.e1().getString("phone_code_last_matched_" + i2, null);
                            d03 d03Var7 = (d03) cq1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj4 = arrayList.get(i7);
                                    i7++;
                                    d03 d03Var8 = (d03) obj4;
                                    if (Objects.equals(d03Var8.d, string2)) {
                                        d03Var = d03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            d03Var = d03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            d03Var = (d03) list2.get(0);
                        }
                        if (d03Var != null) {
                            cm6Var.K = true;
                            cm6Var.G = d03Var;
                            cm6Var.u(i2, d03Var);
                            cm6Var.F = b;
                        } else {
                            cm6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            cm6Var.F = (byte) 2;
                        }
                        if (!z) {
                            zl6Var.setSelection(zl6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    cm6Var.L = z2;
                    break;
                }
                break;
            case 1:
                xj xjVar = xj.a;
                pb7 pb7Var = (pb7) this.b;
                EditTextBoldCursor editTextBoldCursor = pb7Var.l1;
                pb7Var.B0((editable == null || editable.toString().isEmpty()) ? wj.j(0L, xjVar) : wj.i(editable.toString(), xjVar), false, false, true);
                pb7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 2:
                eq7 eq7Var = (eq7) this.b;
                HashMap hashMap2 = eq7Var.r1;
                ArrayList arrayList2 = eq7Var.q1;
                if (!eq7Var.t1) {
                    eq7Var.t1 = true;
                    String i8 = nd8.i(eq7Var.D1.getText().toString(), false);
                    eq7Var.D1.setText(i8);
                    if (i8.length() == 0) {
                        eq7Var.A0(null);
                        eq7Var.F1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        d03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = kh7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        d03Var4 = (d03) cq1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    d03 d03Var9 = (d03) obj5;
                                                    if (Objects.equals(d03Var9.d, string3)) {
                                                        d03Var4 = d03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        d03Var4 = (d03) list3.get(0);
                                    }
                                    if (d03Var4 != null) {
                                        String str6 = i8.substring(i) + eq7Var.F1.getText().toString();
                                        eq7Var.D1.setText(substring2);
                                        str3 = str6;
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
                                str3 = i8.substring(1) + eq7Var.F1.getText().toString();
                                dq7 dq7Var = eq7Var.D1;
                                i8 = i8.substring(0, 1);
                                dq7Var.setText(i8);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        d03 d03Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            d03 d03Var11 = (d03) obj6;
                            if (d03Var11.c.startsWith(i8)) {
                                i10++;
                                if (d03Var11.c.equals(i8)) {
                                    d03Var10 = d03Var11;
                                }
                            }
                        }
                        if (i10 == 1 && d03Var10 != null && str3 == null) {
                            str3 = i8.substring(d03Var10.c.length()) + eq7Var.F1.getText().toString();
                            dq7 dq7Var2 = eq7Var.D1;
                            String str7 = d03Var10.c;
                            dq7Var2.setText(str7);
                            i8 = str7;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            d03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = kh7.e1().getString("phone_code_last_matched_" + i8, null);
                            d03Var3 = (d03) cq1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        d03 d03Var12 = (d03) obj7;
                                        if (Objects.equals(d03Var12.d, string4)) {
                                            d03Var3 = d03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            d03Var3 = (d03) list4.get(0);
                        }
                        if (d03Var3 != null) {
                            eq7Var.v1 = true;
                            eq7Var.B0(i8, d03Var3);
                        } else {
                            eq7Var.A0(null);
                            eq7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            dq7 dq7Var3 = eq7Var.D1;
                            dq7Var3.setSelection(dq7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            eq7Var.F1.requestFocus();
                            eq7Var.F1.setText(str3);
                            dq7 dq7Var4 = eq7Var.F1;
                            dq7Var4.setSelection(dq7Var4.length());
                        }
                    }
                    eq7Var.t1 = false;
                    eq7Var.G0();
                    break;
                }
                break;
            case 3:
                lr7 lr7Var = (lr7) this.b;
                if (lr7Var.N) {
                    lr7Var.F1(editable.toString().trim());
                    break;
                }
                break;
            case 4:
                vz7 vz7Var = (vz7) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!vz7Var.s1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r15 = (str.isEmpty() || ".".equals(str)) ? (byte) 1 : (byte) 0;
                    wj i13 = r15 == 0 ? wj.i(str, xj.b) : null;
                    if (r15 == 0) {
                        if (i13 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i13.b;
                        }
                    }
                    vz7Var.y0(j);
                    break;
                }
                break;
            case 5:
                n58 n58Var = (n58) this.b;
                if (n58Var.r.length() == 4 && tla.p == 0) {
                    n58Var.n(false);
                    break;
                }
                break;
            case 6:
                qf8 qf8Var = ((sf8) this.b).t0;
                if (qf8Var != null) {
                    qf8Var.l(editable);
                    break;
                }
                break;
            case 7:
                kn8 kn8Var = (kn8) this.b;
                int length = kn8Var.a.getText().length();
                dn0 dn0Var = kn8Var.I;
                int i14 = kn8Var.y;
                dn0Var.a(length > (i14 * 7) / 10, true);
                kn8Var.J.a(length > i14, true);
                kn8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 8:
                t2a t2aVar = (t2a) this.b;
                ImageView imageView = t2aVar.b;
                wt0 wt0Var = t2aVar.d;
                byte b2 = wt0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                t2aVar.a(wt0Var.getText().toString());
                break;
            case 9:
                break;
            case 10:
                x6a x6aVar = (x6a) this.b;
                pz pzVar = x6aVar.h;
                String obj8 = (pzVar.getText() == null || pl.L3(pzVar.getText(), null).length() == 0) ? null : pzVar.getText().toString();
                x6aVar.G.v(obj8, true, true);
                u7a u7aVar = x6aVar.n;
                if (u7aVar != null) {
                    u7aVar.O1(null);
                    x6aVar.n.P1(TextUtils.isEmpty(obj8), true);
                }
                if (pzVar != null) {
                    pzVar.clearAnimation();
                    pzVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
                }
                x6aVar.b(false);
                break;
            case 11:
                ((k8a) this.b).h2 = editable.toString();
                k8a k8aVar = (k8a) this.b;
                if (!k8aVar.Q1) {
                    String str8 = k8aVar.m2;
                    String str9 = k8aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((k8a) this.b).V0();
                        k8a k8aVar2 = (k8a) this.b;
                        String str10 = k8aVar2.h2;
                        k8aVar2.l2 = str10 != null && str10.length() > 0;
                    }
                    k8a k8aVar3 = (k8a) this.b;
                    String str11 = k8aVar3.x2;
                    String str12 = k8aVar3.h2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((k8a) this.b).U0();
                        k8a k8aVar4 = (k8a) this.b;
                        String str13 = k8aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(kh7.s1(((k8a) this.b).a).n4.S.f)) {
                            z3 = true;
                        }
                        k8aVar4.s2 = z3;
                    }
                    i8a i8aVar = ((k8a) this.b).o2;
                    pl.r(i8aVar);
                    pl.f3(i8aVar, 400L);
                    i8a i8aVar2 = ((k8a) this.b).z2;
                    pl.r(i8aVar2);
                    pl.f3(i8aVar2, 400L);
                }
                ((k8a) this.b).f2.O(true);
                break;
            case 12:
                t9a t9aVar = (t9a) this.b;
                if (!t9aVar.h && (fkcVar = t9aVar.n) != null && editable != null) {
                    fkcVar.a(editable.toString());
                    break;
                }
                break;
            case 13:
                aba abaVar = (aba) this.b;
                EditTextBoldCursor editTextBoldCursor2 = abaVar.i1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                abaVar.z0(r3 == false ? wj.i(editable.toString(), abaVar.u1.a) : wj.j(0L, abaVar.u1.a), false, false, true);
                abaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 14:
                break;
            case 15:
                chb chbVar = (chb) this.b;
                if (!chbVar.n && (fkcVar2 = chbVar.r) != null && editable != null) {
                    fkcVar2.a(editable.toString());
                    break;
                }
                break;
            case 16:
                jmb jmbVar = (jmb) this.b;
                hmb hmbVar = jmbVar.c;
                if (hmbVar != null && hmbVar.getVisibility() == 0) {
                    jmbVar.e();
                    break;
                }
                break;
            case 17:
                crb crbVar = (crb) this.b;
                if (!crbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    vn vnVar = crbVar.n;
                    if (length2 > 16) {
                        vnVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        vnVar.setText("");
                    }
                    fkc fkcVar3 = crbVar.x;
                    if (fkcVar3 != null) {
                        fkcVar3.a(trim);
                    }
                    e97 e97Var = crbVar.r;
                    if (e97Var != null) {
                        e97Var.M1 = true;
                        crbVar.d.z3(e97Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 18:
                lyb lybVar = (lyb) this.b;
                if (!lybVar.I) {
                    if (lybVar.a.length() <= 0) {
                        lybVar.d.setText(lybVar.H);
                        break;
                    } else {
                        String str14 = "https://" + lybVar.getMessagesController().P2 + "/addtheme/" + ((Object) lybVar.a.getText());
                        String a0 = ag6.a0("ThemeHelpLink", null, 2131743775, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) lybVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        lybVar.d.setText(TextUtils.concat(lybVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 19:
                String trim2 = editable.toString().trim();
                k5c k5cVar = (k5c) this.b;
                String str15 = k5cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    k5cVar.n = str;
                } else {
                    k5cVar.n = "";
                }
                if (!str15.equals(str)) {
                    z66 z66Var = new z66(1, null);
                    z66Var.a(k5cVar.n);
                    nh9 nh9Var = k5cVar.w;
                    if (nh9Var != null) {
                        nh9Var.b(z66Var, true);
                        break;
                    }
                }
                break;
            case 20:
                z7c z7cVar = (z7c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                z7cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    z7cVar.M = z7cVar.M.substring(1);
                }
                z7cVar.l(true);
                z7cVar.n();
                break;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                jec jecVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    pl.r(jecVar);
                    jecVar.run();
                    break;
                }
                break;
            case 22:
                mjc mjcVar = (mjc) this.b;
                String obj9 = mjcVar.L.getText().toString();
                njc njcVar = mjcVar.M;
                int b3 = njcVar.j1.getAdapter() == null ? 0 : njcVar.j1.getAdapter().b();
                njcVar.B0(obj9);
                if (TextUtils.isEmpty(obj9) && (y2aVar = njcVar.j1) != null) {
                    yd9 adapter = y2aVar.getAdapter();
                    sd9 sd9Var = njcVar.l1;
                    if (adapter != sd9Var) {
                        y2a y2aVar2 = njcVar.j1;
                        y2aVar2.X1 = false;
                        y2aVar2.Y1 = false;
                        y2aVar2.setAdapter(sd9Var);
                        y2a y2aVar3 = njcVar.j1;
                        y2aVar3.X1 = true;
                        y2aVar3.Y1 = false;
                        if (b3 == 0) {
                            njcVar.E0(0);
                        }
                    }
                }
                njcVar.q1.setVisibility(0);
                break;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    rjc rjcVar = usersSelectActivity.h;
                    if (rjcVar.n) {
                        rjcVar.n = false;
                        rjcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(ag6.M0(2131747901, null));
                    break;
                } else {
                    rjc rjcVar2 = usersSelectActivity.h;
                    boolean z4 = rjcVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            rjcVar2.n = true;
                            rjcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(ag6.M0(2131747845, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 24:
                lvc lvcVar = (lvc) this.b;
                lvcVar.n = editable.toString();
                dvc dvcVar = lvcVar.L;
                if (dvcVar != null) {
                    dvcVar.invalidate();
                    break;
                }
                break;
            case 25:
                break;
            case 26:
                ((x1d) this.b).C0();
                break;
            case 27:
                final f2d f2dVar = (f2d) this.b;
                ArrayList arrayList3 = f2dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = f2dVar.L;
                if (runnable != null) {
                    pl.r(runnable);
                    f2dVar.L = null;
                }
                if (f2dVar.F != 0) {
                    f2dVar.getConnectionsManager().cancelRequest(f2dVar.F, true);
                    f2dVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                f2dVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                f2dVar.E = str4;
                final int i15 = f2dVar.K + 1;
                f2dVar.K = i15;
                f2dVar.M = !TextUtils.isEmpty(trim3) && f2dVar.y == null;
                f2dVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                b61 b61Var = f2dVar.a0;
                if (b61Var != null) {
                    b61Var.setEnabled(f2dVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && f2dVar.y == null && f2dVar.E == null) {
                    f2dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: e2d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            f2d f2dVar2 = f2dVar;
                            switch (b4) {
                                case 0:
                                    f2dVar2.g0(i15, trim3);
                                    break;
                                default:
                                    f2dVar2.L = null;
                                    j2a j2aVar = f2dVar2.x;
                                    int i16 = i15;
                                    j2aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new eqc(f2dVar2, i16, (byte) 6));
                                    break;
                            }
                        }
                    };
                    f2dVar.L = runnable2;
                    pl.f3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    f2dVar.a.g3.O(true);
                    final String str17 = f2dVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: e2d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                f2d f2dVar2 = f2dVar;
                                switch (b4) {
                                    case 0:
                                        f2dVar2.g0(i15, str17);
                                        break;
                                    default:
                                        f2dVar2.L = null;
                                        j2a j2aVar = f2dVar2.x;
                                        int i16 = i15;
                                        j2aVar.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new eqc(f2dVar2, i16, (byte) 6));
                                        break;
                                }
                            }
                        };
                        f2dVar.L = runnable3;
                        pl.f3(runnable3, 300L);
                    }
                }
                f2dVar.p0(true);
                break;
            case 28:
                n2d n2dVar = (n2d) this.b;
                if (n2dVar.K && !TextUtils.equals(editable, n2dVar.L)) {
                    n2dVar.K = false;
                }
                n2dVar.q0();
                break;
            default:
                b3d b3dVar = (b3d) this.b;
                if (b3dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && b3dVar.b()) {
                    b3dVar.setError(false);
                }
                b3dVar.e();
                b3dVar.d();
                if (b3dVar.a.hasFocus()) {
                    b3dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = b3dVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        switch (this.a) {
            case 5:
                n58 n58Var = (n58) this.b;
                LinkedList linkedList = n58Var.W;
                LinkedList linkedList2 = n58Var.V;
                Drawable drawable = n58Var.a;
                if (drawable instanceof yl7) {
                    yl7 yl7Var = (yl7) drawable;
                    yl7Var.A = null;
                    yl7Var.z();
                    float f = yl7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        yl7Var.x(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        yl7Var.y();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            n58Var.a(yl7Var);
                            break;
                        } else {
                            linkedList2.offer(new dw6((Object) this, z, (Object) yl7Var, (byte) 7));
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
                                Object obj = arrayList.get(i6);
                                i6++;
                                linkedList2.remove((Runnable) obj);
                            }
                            int size2 = arrayList2.size();
                            while (i4 < size2) {
                                Object obj2 = arrayList2.get(i4);
                                i4++;
                                int intValue = ((Integer) obj2).intValue();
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
        o7 searchListener;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 9:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.G.getText();
                searchView.p0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.o0 && !searchView.h0 && isEmpty) {
                    searchView.L.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.N.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                break;
            case 14:
                nsa nsaVar = (nsa) obj;
                nsaVar.s();
                searchListener = nsaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(nsaVar.s);
                    break;
                }
                break;
            case 18:
                lyb lybVar = (lyb) obj;
                if (!lybVar.G) {
                    lybVar.Z(lybVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 25:
                ((axc) obj).a(charSequence.toString());
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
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

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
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
