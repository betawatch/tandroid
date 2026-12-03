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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ol6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ol6(Object obj, byte b) {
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
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, nl6, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor] */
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
        pic picVar;
        String obj;
        int indexOf;
        pic picVar2;
        r1a r1aVar;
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
                ql6 ql6Var = (ql6) this.b;
                HashMap hashMap = ql6Var.I;
                ArrayList arrayList = ql6Var.H;
                nl6 nl6Var = ql6Var.a;
                ?? r5 = ql6Var.b;
                if (!ql6Var.L) {
                    ql6Var.L = true;
                    String i2 = ec8.i(nl6Var.getText().toString(), false);
                    nl6Var.setText(i2);
                    if (i2.length() == 0) {
                        ql6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        ql6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = yg7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            d03Var2 = (d03) cq1.m(r14, list);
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
                                            nl6Var.setText(substring);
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
                                nl6Var.setText(i2);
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
                            nl6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            d03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = yg7.e1().getString("phone_code_last_matched_" + i2, null);
                            d03 d03Var7 = (d03) cq1.m(1, list2);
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
                            ql6Var.K = true;
                            ql6Var.G = d03Var;
                            ql6Var.u(i2, d03Var);
                            ql6Var.F = b;
                        } else {
                            ql6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            ql6Var.F = (byte) 2;
                        }
                        if (!z) {
                            nl6Var.setSelection(nl6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    ql6Var.L = z2;
                    break;
                }
                break;
            case 1:
                wj wjVar = wj.a;
                cb7 cb7Var = (cb7) this.b;
                EditTextBoldCursor editTextBoldCursor = cb7Var.l1;
                cb7Var.B0((editable == null || editable.toString().isEmpty()) ? vj.j(0L, wjVar) : vj.i(editable.toString(), wjVar), false, false, true);
                cb7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 2:
                tp7 tp7Var = (tp7) this.b;
                HashMap hashMap2 = tp7Var.r1;
                ArrayList arrayList2 = tp7Var.q1;
                if (!tp7Var.t1) {
                    tp7Var.t1 = true;
                    String i8 = ec8.i(tp7Var.D1.getText().toString(), false);
                    tp7Var.D1.setText(i8);
                    if (i8.length() == 0) {
                        tp7Var.A0(null);
                        tp7Var.F1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        d03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = yg7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        d03Var4 = (d03) cq1.m(1, list3);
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
                                        String str6 = i8.substring(i) + tp7Var.F1.getText().toString();
                                        tp7Var.D1.setText(substring2);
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
                                str3 = i8.substring(1) + tp7Var.F1.getText().toString();
                                sp7 sp7Var = tp7Var.D1;
                                i8 = i8.substring(0, 1);
                                sp7Var.setText(i8);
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
                            str3 = i8.substring(d03Var10.c.length()) + tp7Var.F1.getText().toString();
                            sp7 sp7Var2 = tp7Var.D1;
                            String str7 = d03Var10.c;
                            sp7Var2.setText(str7);
                            i8 = str7;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            d03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = yg7.e1().getString("phone_code_last_matched_" + i8, null);
                            d03Var3 = (d03) cq1.m(1, list4);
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
                            tp7Var.v1 = true;
                            tp7Var.B0(i8, d03Var3);
                        } else {
                            tp7Var.A0(null);
                            tp7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            sp7 sp7Var3 = tp7Var.D1;
                            sp7Var3.setSelection(sp7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            tp7Var.F1.requestFocus();
                            tp7Var.F1.setText(str3);
                            sp7 sp7Var4 = tp7Var.F1;
                            sp7Var4.setSelection(sp7Var4.length());
                        }
                    }
                    tp7Var.t1 = false;
                    tp7Var.G0();
                    break;
                }
                break;
            case 3:
                wq7 wq7Var = (wq7) this.b;
                if (wq7Var.N) {
                    wq7Var.j1(editable.toString().trim());
                    break;
                }
                break;
            case 4:
                my7 my7Var = (my7) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!my7Var.s1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r15 = (str.isEmpty() || ".".equals(str)) ? (byte) 1 : (byte) 0;
                    vj i13 = r15 == 0 ? vj.i(str, wj.b) : null;
                    if (r15 == 0) {
                        if (i13 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i13.b;
                        }
                    }
                    my7Var.y0(j);
                    break;
                }
                break;
            case 5:
                d48 d48Var = (d48) this.b;
                if (d48Var.r.length() == 4 && lka.p == 0) {
                    d48Var.n(false);
                    break;
                }
                break;
            case 6:
                he8 he8Var = ((je8) this.b).t0;
                if (he8Var != null) {
                    he8Var.j(editable);
                    break;
                }
                break;
            case 7:
                cm8 cm8Var = (cm8) this.b;
                int length = cm8Var.a.getText().length();
                cn0 cn0Var = cm8Var.I;
                int i14 = cm8Var.y;
                cn0Var.a(length > (i14 * 7) / 10, true);
                cm8Var.J.a(length > i14, true);
                cm8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 8:
                m1a m1aVar = (m1a) this.b;
                ImageView imageView = m1aVar.b;
                vt0 vt0Var = m1aVar.d;
                byte b2 = vt0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                m1aVar.a(vt0Var.getText().toString());
                break;
            case 9:
                break;
            case 10:
                o5a o5aVar = (o5a) this.b;
                oz ozVar = o5aVar.h;
                String obj8 = (ozVar.getText() == null || ol.K3(ozVar.getText(), null).length() == 0) ? null : ozVar.getText().toString();
                o5aVar.G.v(obj8, true, true);
                l6a l6aVar = o5aVar.n;
                if (l6aVar != null) {
                    l6aVar.P1(null);
                    o5aVar.n.Q1(TextUtils.isEmpty(obj8), true);
                }
                if (ozVar != null) {
                    ozVar.clearAnimation();
                    ozVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
                }
                o5aVar.b(false);
                break;
            case 11:
                ((b7a) this.b).h2 = editable.toString();
                b7a b7aVar = (b7a) this.b;
                if (!b7aVar.Q1) {
                    String str8 = b7aVar.m2;
                    String str9 = b7aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((b7a) this.b).V0();
                        b7a b7aVar2 = (b7a) this.b;
                        String str10 = b7aVar2.h2;
                        b7aVar2.l2 = str10 != null && str10.length() > 0;
                    }
                    b7a b7aVar3 = (b7a) this.b;
                    String str11 = b7aVar3.x2;
                    String str12 = b7aVar3.h2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((b7a) this.b).U0();
                        b7a b7aVar4 = (b7a) this.b;
                        String str13 = b7aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(yg7.s1(((b7a) this.b).a).l4.R.f)) {
                            z3 = true;
                        }
                        b7aVar4.s2 = z3;
                    }
                    z6a z6aVar = ((b7a) this.b).o2;
                    ol.r(z6aVar);
                    ol.e3(z6aVar, 400L);
                    z6a z6aVar2 = ((b7a) this.b).z2;
                    ol.r(z6aVar2);
                    ol.e3(z6aVar2, 400L);
                }
                ((b7a) this.b).f2.O(true);
                break;
            case 12:
                l8a l8aVar = (l8a) this.b;
                if (!l8aVar.h && (picVar = l8aVar.n) != null && editable != null) {
                    picVar.a(editable.toString());
                    break;
                }
                break;
            case 13:
                r9a r9aVar = (r9a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = r9aVar.i1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                r9aVar.z0(r3 == false ? vj.i(editable.toString(), r9aVar.u1.a) : vj.j(0L, r9aVar.u1.a), false, false, true);
                r9aVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 14:
                break;
            case 15:
                ofb ofbVar = (ofb) this.b;
                if (!ofbVar.n && (picVar2 = ofbVar.r) != null && editable != null) {
                    picVar2.a(editable.toString());
                    break;
                }
                break;
            case 16:
                vkb vkbVar = (vkb) this.b;
                tkb tkbVar = vkbVar.c;
                if (tkbVar != null && tkbVar.getVisibility() == 0) {
                    vkbVar.e();
                    break;
                }
                break;
            case 17:
                opb opbVar = (opb) this.b;
                if (!opbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    un unVar = opbVar.n;
                    if (length2 > 16) {
                        unVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        unVar.setText("");
                    }
                    pic picVar3 = opbVar.x;
                    if (picVar3 != null) {
                        picVar3.a(trim);
                    }
                    s87 s87Var = opbVar.r;
                    if (s87Var != null) {
                        s87Var.M1 = true;
                        opbVar.d.z3(s87Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 18:
                uwb uwbVar = (uwb) this.b;
                if (!uwbVar.I) {
                    if (uwbVar.a.length() <= 0) {
                        uwbVar.d.setText(uwbVar.H);
                        break;
                    } else {
                        String str14 = "https://" + uwbVar.getMessagesController().N2 + "/addtheme/" + ((Object) uwbVar.a.getText());
                        String a0 = of6.a0("ThemeHelpLink", null, 2131743820, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) uwbVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        uwbVar.d.setText(TextUtils.concat(uwbVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 19:
                String trim2 = editable.toString().trim();
                v3c v3cVar = (v3c) this.b;
                String str15 = v3cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    v3cVar.n = str;
                } else {
                    v3cVar.n = "";
                }
                if (!str15.equals(str)) {
                    o66 o66Var = new o66(1, null);
                    o66Var.a(v3cVar.n);
                    hg9 hg9Var = v3cVar.w;
                    if (hg9Var != null) {
                        hg9Var.b(o66Var, true);
                        break;
                    }
                }
                break;
            case 20:
                k6c k6cVar = (k6c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                k6cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    k6cVar.M = k6cVar.M.substring(1);
                }
                k6cVar.l(true);
                k6cVar.n();
                break;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                tcc tccVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    ol.r(tccVar);
                    tccVar.run();
                    break;
                }
                break;
            case 22:
                whc whcVar = (whc) this.b;
                String obj9 = whcVar.L.getText().toString();
                xhc xhcVar = whcVar.M;
                int b3 = xhcVar.j1.getAdapter() == null ? 0 : xhcVar.j1.getAdapter().b();
                xhcVar.B0(obj9);
                if (TextUtils.isEmpty(obj9) && (r1aVar = xhcVar.j1) != null) {
                    rc9 adapter = r1aVar.getAdapter();
                    kc9 kc9Var = xhcVar.l1;
                    if (adapter != kc9Var) {
                        r1a r1aVar2 = xhcVar.j1;
                        r1aVar2.X1 = false;
                        r1aVar2.Y1 = false;
                        r1aVar2.setAdapter(kc9Var);
                        r1a r1aVar3 = xhcVar.j1;
                        r1aVar3.X1 = true;
                        r1aVar3.Y1 = false;
                        if (b3 == 0) {
                            xhcVar.E0(0);
                        }
                    }
                }
                xhcVar.q1.setVisibility(0);
                break;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    bic bicVar = usersSelectActivity.h;
                    if (bicVar.n) {
                        bicVar.n = false;
                        bicVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(of6.M0(2131747941, null));
                    break;
                } else {
                    bic bicVar2 = usersSelectActivity.h;
                    boolean z4 = bicVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            bicVar2.n = true;
                            bicVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(of6.M0(2131747885, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 24:
                vtc vtcVar = (vtc) this.b;
                vtcVar.n = editable.toString();
                ntc ntcVar = vtcVar.L;
                if (ntcVar != null) {
                    ntcVar.invalidate();
                    break;
                }
                break;
            case 25:
                break;
            case 26:
                ((j0d) this.b).C0();
                break;
            case 27:
                final r0d r0dVar = (r0d) this.b;
                ArrayList arrayList3 = r0dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = r0dVar.L;
                if (runnable != null) {
                    ol.r(runnable);
                    r0dVar.L = null;
                }
                if (r0dVar.F != 0) {
                    r0dVar.getConnectionsManager().cancelRequest(r0dVar.F, true);
                    r0dVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                r0dVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                r0dVar.E = str4;
                final int i15 = r0dVar.K + 1;
                r0dVar.K = i15;
                r0dVar.M = !TextUtils.isEmpty(trim3) && r0dVar.y == null;
                r0dVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                a61 a61Var = r0dVar.a0;
                if (a61Var != null) {
                    a61Var.setEnabled(r0dVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && r0dVar.y == null && r0dVar.E == null) {
                    r0dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: q0d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            r0d r0dVar2 = r0dVar;
                            switch (b4) {
                                case 0:
                                    r0dVar2.g0(i15, trim3);
                                    break;
                                default:
                                    r0dVar2.L = null;
                                    b1a b1aVar = r0dVar2.x;
                                    int i16 = i15;
                                    b1aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new zwc(r0dVar2, i16, (byte) 3));
                                    break;
                            }
                        }
                    };
                    r0dVar.L = runnable2;
                    ol.e3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    r0dVar.a.g3.O(true);
                    final String str17 = r0dVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: q0d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                r0d r0dVar2 = r0dVar;
                                switch (b4) {
                                    case 0:
                                        r0dVar2.g0(i15, str17);
                                        break;
                                    default:
                                        r0dVar2.L = null;
                                        b1a b1aVar = r0dVar2.x;
                                        int i16 = i15;
                                        b1aVar.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new zwc(r0dVar2, i16, (byte) 3));
                                        break;
                                }
                            }
                        };
                        r0dVar.L = runnable3;
                        ol.e3(runnable3, 300L);
                    }
                }
                r0dVar.p0(true);
                break;
            case 28:
                y0d y0dVar = (y0d) this.b;
                if (y0dVar.K && !TextUtils.equals(editable, y0dVar.L)) {
                    y0dVar.K = false;
                }
                y0dVar.q0();
                break;
            default:
                k1d k1dVar = (k1d) this.b;
                if (k1dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && k1dVar.b()) {
                    k1dVar.setError(false);
                }
                k1dVar.e();
                k1dVar.d();
                if (k1dVar.a.hasFocus()) {
                    k1dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = k1dVar.f;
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
                d48 d48Var = (d48) this.b;
                LinkedList linkedList = d48Var.W;
                LinkedList linkedList2 = d48Var.V;
                Drawable drawable = d48Var.a;
                if (drawable instanceof ml7) {
                    ml7 ml7Var = (ml7) drawable;
                    ml7Var.w = null;
                    ml7Var.z();
                    float f = ml7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        ml7Var.x(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        ml7Var.y();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            d48Var.a(ml7Var);
                            break;
                        } else {
                            linkedList2.offer(new rv6((Object) this, z, (Object) ml7Var, (byte) 7));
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
        n7 searchListener;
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
                ara araVar = (ara) obj;
                araVar.s();
                searchListener = araVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(araVar.s);
                    break;
                }
                break;
            case 18:
                uwb uwbVar = (uwb) obj;
                if (!uwbVar.G) {
                    uwbVar.Z(uwbVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 25:
                ((jvc) obj).a(charSequence.toString());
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
