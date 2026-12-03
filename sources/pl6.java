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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pl6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pl6(Object obj, byte b) {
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
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, ol6, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor] */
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
        qic qicVar;
        String obj;
        int indexOf;
        qic qicVar2;
        s1a s1aVar;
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
                rl6 rl6Var = (rl6) this.b;
                HashMap hashMap = rl6Var.I;
                ArrayList arrayList = rl6Var.H;
                ol6 ol6Var = rl6Var.a;
                ?? r5 = rl6Var.b;
                if (!rl6Var.L) {
                    rl6Var.L = true;
                    String i2 = fc8.i(ol6Var.getText().toString(), false);
                    ol6Var.setText(i2);
                    if (i2.length() == 0) {
                        rl6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        rl6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = zg7.e1().getString("phone_code_last_matched_".concat(substring), r13);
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
                                            ol6Var.setText(substring);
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
                                ol6Var.setText(i2);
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
                            ol6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            d03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = zg7.e1().getString("phone_code_last_matched_" + i2, null);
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
                            rl6Var.K = true;
                            rl6Var.G = d03Var;
                            rl6Var.u(i2, d03Var);
                            rl6Var.F = b;
                        } else {
                            rl6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            rl6Var.F = (byte) 2;
                        }
                        if (!z) {
                            ol6Var.setSelection(ol6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    rl6Var.L = z2;
                    break;
                }
                break;
            case 1:
                wj wjVar = wj.a;
                db7 db7Var = (db7) this.b;
                EditTextBoldCursor editTextBoldCursor = db7Var.l1;
                db7Var.B0((editable == null || editable.toString().isEmpty()) ? vj.j(0L, wjVar) : vj.i(editable.toString(), wjVar), false, false, true);
                db7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 2:
                up7 up7Var = (up7) this.b;
                HashMap hashMap2 = up7Var.r1;
                ArrayList arrayList2 = up7Var.q1;
                if (!up7Var.t1) {
                    up7Var.t1 = true;
                    String i8 = fc8.i(up7Var.D1.getText().toString(), false);
                    up7Var.D1.setText(i8);
                    if (i8.length() == 0) {
                        up7Var.A0(null);
                        up7Var.F1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        d03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = zg7.e1().getString("phone_code_last_matched_".concat(substring2), null);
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
                                        String str6 = i8.substring(i) + up7Var.F1.getText().toString();
                                        up7Var.D1.setText(substring2);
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
                                str3 = i8.substring(1) + up7Var.F1.getText().toString();
                                tp7 tp7Var = up7Var.D1;
                                i8 = i8.substring(0, 1);
                                tp7Var.setText(i8);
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
                            str3 = i8.substring(d03Var10.c.length()) + up7Var.F1.getText().toString();
                            tp7 tp7Var2 = up7Var.D1;
                            String str7 = d03Var10.c;
                            tp7Var2.setText(str7);
                            i8 = str7;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            d03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = zg7.e1().getString("phone_code_last_matched_" + i8, null);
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
                            up7Var.v1 = true;
                            up7Var.B0(i8, d03Var3);
                        } else {
                            up7Var.A0(null);
                            up7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            tp7 tp7Var3 = up7Var.D1;
                            tp7Var3.setSelection(tp7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            up7Var.F1.requestFocus();
                            up7Var.F1.setText(str3);
                            tp7 tp7Var4 = up7Var.F1;
                            tp7Var4.setSelection(tp7Var4.length());
                        }
                    }
                    up7Var.t1 = false;
                    up7Var.G0();
                    break;
                }
                break;
            case 3:
                xq7 xq7Var = (xq7) this.b;
                if (xq7Var.N) {
                    xq7Var.j1(editable.toString().trim());
                    break;
                }
                break;
            case 4:
                ny7 ny7Var = (ny7) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!ny7Var.s1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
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
                    ny7Var.y0(j);
                    break;
                }
                break;
            case 5:
                e48 e48Var = (e48) this.b;
                if (e48Var.r.length() == 4 && mka.p == 0) {
                    e48Var.n(false);
                    break;
                }
                break;
            case 6:
                ie8 ie8Var = ((ke8) this.b).t0;
                if (ie8Var != null) {
                    ie8Var.j(editable);
                    break;
                }
                break;
            case 7:
                dm8 dm8Var = (dm8) this.b;
                int length = dm8Var.a.getText().length();
                cn0 cn0Var = dm8Var.I;
                int i14 = dm8Var.y;
                cn0Var.a(length > (i14 * 7) / 10, true);
                dm8Var.J.a(length > i14, true);
                dm8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 8:
                n1a n1aVar = (n1a) this.b;
                ImageView imageView = n1aVar.b;
                vt0 vt0Var = n1aVar.d;
                byte b2 = vt0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                n1aVar.a(vt0Var.getText().toString());
                break;
            case 9:
                break;
            case 10:
                p5a p5aVar = (p5a) this.b;
                oz ozVar = p5aVar.h;
                String obj8 = (ozVar.getText() == null || ol.K3(ozVar.getText(), null).length() == 0) ? null : ozVar.getText().toString();
                p5aVar.G.v(obj8, true, true);
                m6a m6aVar = p5aVar.n;
                if (m6aVar != null) {
                    m6aVar.P1(null);
                    p5aVar.n.Q1(TextUtils.isEmpty(obj8), true);
                }
                if (ozVar != null) {
                    ozVar.clearAnimation();
                    ozVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
                }
                p5aVar.b(false);
                break;
            case 11:
                ((c7a) this.b).h2 = editable.toString();
                c7a c7aVar = (c7a) this.b;
                if (!c7aVar.Q1) {
                    String str8 = c7aVar.m2;
                    String str9 = c7aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((c7a) this.b).V0();
                        c7a c7aVar2 = (c7a) this.b;
                        String str10 = c7aVar2.h2;
                        c7aVar2.l2 = str10 != null && str10.length() > 0;
                    }
                    c7a c7aVar3 = (c7a) this.b;
                    String str11 = c7aVar3.x2;
                    String str12 = c7aVar3.h2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((c7a) this.b).U0();
                        c7a c7aVar4 = (c7a) this.b;
                        String str13 = c7aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(zg7.s1(((c7a) this.b).a).l4.Q.f)) {
                            z3 = true;
                        }
                        c7aVar4.s2 = z3;
                    }
                    a7a a7aVar = ((c7a) this.b).o2;
                    ol.r(a7aVar);
                    ol.e3(a7aVar, 400L);
                    a7a a7aVar2 = ((c7a) this.b).z2;
                    ol.r(a7aVar2);
                    ol.e3(a7aVar2, 400L);
                }
                ((c7a) this.b).f2.O(true);
                break;
            case 12:
                m8a m8aVar = (m8a) this.b;
                if (!m8aVar.h && (qicVar = m8aVar.n) != null && editable != null) {
                    qicVar.a(editable.toString());
                    break;
                }
                break;
            case 13:
                s9a s9aVar = (s9a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = s9aVar.i1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                s9aVar.z0(r3 == false ? vj.i(editable.toString(), s9aVar.u1.a) : vj.j(0L, s9aVar.u1.a), false, false, true);
                s9aVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 14:
                break;
            case 15:
                pfb pfbVar = (pfb) this.b;
                if (!pfbVar.n && (qicVar2 = pfbVar.r) != null && editable != null) {
                    qicVar2.a(editable.toString());
                    break;
                }
                break;
            case 16:
                wkb wkbVar = (wkb) this.b;
                ukb ukbVar = wkbVar.c;
                if (ukbVar != null && ukbVar.getVisibility() == 0) {
                    wkbVar.e();
                    break;
                }
                break;
            case 17:
                ppb ppbVar = (ppb) this.b;
                if (!ppbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    un unVar = ppbVar.n;
                    if (length2 > 16) {
                        unVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        unVar.setText("");
                    }
                    qic qicVar3 = ppbVar.x;
                    if (qicVar3 != null) {
                        qicVar3.a(trim);
                    }
                    t87 t87Var = ppbVar.r;
                    if (t87Var != null) {
                        t87Var.M1 = true;
                        ppbVar.d.z3(t87Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 18:
                vwb vwbVar = (vwb) this.b;
                if (!vwbVar.I) {
                    if (vwbVar.a.length() <= 0) {
                        vwbVar.d.setText(vwbVar.H);
                        break;
                    } else {
                        String str14 = "https://" + vwbVar.getMessagesController().N2 + "/addtheme/" + ((Object) vwbVar.a.getText());
                        String a0 = pf6.a0("ThemeHelpLink", null, 2131743820, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) vwbVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        vwbVar.d.setText(TextUtils.concat(vwbVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 19:
                String trim2 = editable.toString().trim();
                w3c w3cVar = (w3c) this.b;
                String str15 = w3cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    w3cVar.n = str;
                } else {
                    w3cVar.n = "";
                }
                if (!str15.equals(str)) {
                    p66 p66Var = new p66(1, null);
                    p66Var.a(w3cVar.n);
                    ig9 ig9Var = w3cVar.w;
                    if (ig9Var != null) {
                        ig9Var.b(p66Var, true);
                        break;
                    }
                }
                break;
            case 20:
                l6c l6cVar = (l6c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                l6cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    l6cVar.M = l6cVar.M.substring(1);
                }
                l6cVar.l(true);
                l6cVar.n();
                break;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                ucc uccVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    ol.r(uccVar);
                    uccVar.run();
                    break;
                }
                break;
            case 22:
                xhc xhcVar = (xhc) this.b;
                String obj9 = xhcVar.L.getText().toString();
                yhc yhcVar = xhcVar.M;
                int b3 = yhcVar.j1.getAdapter() == null ? 0 : yhcVar.j1.getAdapter().b();
                yhcVar.B0(obj9);
                if (TextUtils.isEmpty(obj9) && (s1aVar = yhcVar.j1) != null) {
                    sc9 adapter = s1aVar.getAdapter();
                    lc9 lc9Var = yhcVar.l1;
                    if (adapter != lc9Var) {
                        s1a s1aVar2 = yhcVar.j1;
                        s1aVar2.X1 = false;
                        s1aVar2.Y1 = false;
                        s1aVar2.setAdapter(lc9Var);
                        s1a s1aVar3 = yhcVar.j1;
                        s1aVar3.X1 = true;
                        s1aVar3.Y1 = false;
                        if (b3 == 0) {
                            yhcVar.E0(0);
                        }
                    }
                }
                yhcVar.q1.setVisibility(0);
                break;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    cic cicVar = usersSelectActivity.h;
                    if (cicVar.n) {
                        cicVar.n = false;
                        cicVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(pf6.M0(2131747941, null));
                    break;
                } else {
                    cic cicVar2 = usersSelectActivity.h;
                    boolean z4 = cicVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            cicVar2.n = true;
                            cicVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(pf6.M0(2131747885, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 24:
                wtc wtcVar = (wtc) this.b;
                wtcVar.n = editable.toString();
                otc otcVar = wtcVar.L;
                if (otcVar != null) {
                    otcVar.invalidate();
                    break;
                }
                break;
            case 25:
                break;
            case 26:
                ((k0d) this.b).C0();
                break;
            case 27:
                final s0d s0dVar = (s0d) this.b;
                ArrayList arrayList3 = s0dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = s0dVar.L;
                if (runnable != null) {
                    ol.r(runnable);
                    s0dVar.L = null;
                }
                if (s0dVar.F != 0) {
                    s0dVar.getConnectionsManager().cancelRequest(s0dVar.F, true);
                    s0dVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                s0dVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                s0dVar.E = str4;
                final int i15 = s0dVar.K + 1;
                s0dVar.K = i15;
                s0dVar.M = !TextUtils.isEmpty(trim3) && s0dVar.y == null;
                s0dVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                a61 a61Var = s0dVar.a0;
                if (a61Var != null) {
                    a61Var.setEnabled(s0dVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && s0dVar.y == null && s0dVar.E == null) {
                    s0dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: r0d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            s0d s0dVar2 = s0dVar;
                            switch (b4) {
                                case 0:
                                    s0dVar2.g0(i15, trim3);
                                    break;
                                default:
                                    s0dVar2.L = null;
                                    c1a c1aVar = s0dVar2.x;
                                    int i16 = i15;
                                    c1aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new axc(s0dVar2, i16, (byte) 3));
                                    break;
                            }
                        }
                    };
                    s0dVar.L = runnable2;
                    ol.e3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    s0dVar.a.g3.O(true);
                    final String str17 = s0dVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: r0d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                s0d s0dVar2 = s0dVar;
                                switch (b4) {
                                    case 0:
                                        s0dVar2.g0(i15, str17);
                                        break;
                                    default:
                                        s0dVar2.L = null;
                                        c1a c1aVar = s0dVar2.x;
                                        int i16 = i15;
                                        c1aVar.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new axc(s0dVar2, i16, (byte) 3));
                                        break;
                                }
                            }
                        };
                        s0dVar.L = runnable3;
                        ol.e3(runnable3, 300L);
                    }
                }
                s0dVar.p0(true);
                break;
            case 28:
                z0d z0dVar = (z0d) this.b;
                if (z0dVar.K && !TextUtils.equals(editable, z0dVar.L)) {
                    z0dVar.K = false;
                }
                z0dVar.q0();
                break;
            default:
                l1d l1dVar = (l1d) this.b;
                if (l1dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && l1dVar.b()) {
                    l1dVar.setError(false);
                }
                l1dVar.e();
                l1dVar.d();
                if (l1dVar.a.hasFocus()) {
                    l1dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = l1dVar.f;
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
                e48 e48Var = (e48) this.b;
                LinkedList linkedList = e48Var.W;
                LinkedList linkedList2 = e48Var.V;
                Drawable drawable = e48Var.a;
                if (drawable instanceof nl7) {
                    nl7 nl7Var = (nl7) drawable;
                    nl7Var.w = null;
                    nl7Var.z();
                    float f = nl7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        nl7Var.x(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        nl7Var.y();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            e48Var.a(nl7Var);
                            break;
                        } else {
                            linkedList2.offer(new sv6((Object) this, z, (Object) nl7Var, (byte) 7));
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
                bra braVar = (bra) obj;
                braVar.s();
                searchListener = braVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(braVar.s);
                    break;
                }
                break;
            case 18:
                vwb vwbVar = (vwb) obj;
                if (!vwbVar.G) {
                    vwbVar.Z(vwbVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 25:
                ((kvc) obj).a(charSequence.toString());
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
