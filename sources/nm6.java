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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nm6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nm6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0829 A[LOOP:4: B:392:0x07be->B:407:0x0829, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0809 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7, types: [x03] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, fo6, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor] */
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
        x03 x03Var;
        boolean z2;
        x03 x03Var2;
        String str3;
        ?? r6;
        x03 x03Var3;
        x03 x03Var4;
        qmc qmcVar;
        String obj;
        int indexOf;
        qmc qmcVar2;
        tc9 tc9Var;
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
            case 1:
                break;
            case 2:
                ho6 ho6Var = (ho6) this.b;
                HashMap hashMap = ho6Var.I;
                ArrayList arrayList = ho6Var.H;
                fo6 fo6Var = ho6Var.a;
                ?? r5 = ho6Var.b;
                if (!ho6Var.L) {
                    ho6Var.L = true;
                    String i2 = sf8.i(fo6Var.getText().toString(), false);
                    fo6Var.setText(i2);
                    if (i2.length() == 0) {
                        ho6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        ho6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = ij7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            x03Var2 = (x03) ds1.p(r14, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj2 = arrayList.get(i3);
                                                    i3++;
                                                    r13 = (x03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            x03Var2 = (x03) list.get(0);
                                        }
                                        if (x03Var2 == null) {
                                            String str5 = i2.substring(i) + r5.getText().toString();
                                            fo6Var.setText(substring);
                                            str2 = str5;
                                            i2 = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            r14 = 1;
                                        }
                                    }
                                    x03Var2 = r13;
                                    if (x03Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = i2.substring(1) + r5.getText().toString();
                                i2 = i2.substring(0, 1);
                                fo6Var.setText(i2);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i4 = 0;
                        int i5 = 0;
                        x03 x03Var5 = null;
                        while (i5 < size2) {
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            x03 x03Var6 = (x03) obj3;
                            if (x03Var6.c.startsWith(i2)) {
                                int i6 = i4 + 1;
                                if (x03Var6.c.equals(i2)) {
                                    if (x03Var5 == null || !x03Var5.c.equals(x03Var6.c)) {
                                        i4 = i6;
                                    }
                                    x03Var5 = x03Var6;
                                } else {
                                    i4 = i6;
                                }
                            }
                        }
                        if (i4 == 1 && x03Var5 != null && str2 == null) {
                            str2 = i2.substring(x03Var5.c.length()) + r5.getText().toString();
                            i2 = x03Var5.c;
                            fo6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            x03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = ij7.e1().getString("phone_code_last_matched_" + i2, null);
                            x03 x03Var7 = (x03) ds1.p(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj4 = arrayList.get(i7);
                                    i7++;
                                    x03 x03Var8 = (x03) obj4;
                                    if (Objects.equals(x03Var8.d, string2)) {
                                        x03Var = x03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            x03Var = x03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            x03Var = (x03) list2.get(0);
                        }
                        if (x03Var != null) {
                            ho6Var.K = true;
                            ho6Var.G = x03Var;
                            ho6Var.u(i2, x03Var);
                            ho6Var.F = b;
                        } else {
                            ho6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            ho6Var.F = (byte) 2;
                        }
                        if (!z) {
                            fo6Var.setSelection(fo6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    ho6Var.L = z2;
                    break;
                }
                break;
            case 3:
                jk jkVar = jk.a;
                ld7 ld7Var = (ld7) this.b;
                EditTextBoldCursor editTextBoldCursor = ld7Var.l1;
                ld7Var.B0((editable == null || editable.toString().isEmpty()) ? ik.j(0L, jkVar) : ik.i(editable.toString(), jkVar), false, false, true);
                ld7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 4:
                bs7 bs7Var = (bs7) this.b;
                HashMap hashMap2 = bs7Var.r1;
                ArrayList arrayList2 = bs7Var.q1;
                if (!bs7Var.t1) {
                    bs7Var.t1 = true;
                    String i8 = sf8.i(bs7Var.D1.getText().toString(), false);
                    bs7Var.D1.setText(i8);
                    if (i8.length() == 0) {
                        bs7Var.A0(null);
                        bs7Var.F1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        x03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = ij7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        x03Var4 = (x03) ds1.p(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    x03 x03Var9 = (x03) obj5;
                                                    if (Objects.equals(x03Var9.d, string3)) {
                                                        x03Var4 = x03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        x03Var4 = (x03) list3.get(0);
                                    }
                                    if (x03Var4 != null) {
                                        String str6 = i8.substring(i) + bs7Var.F1.getText().toString();
                                        bs7Var.D1.setText(substring2);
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
                                str3 = i8.substring(1) + bs7Var.F1.getText().toString();
                                as7 as7Var = bs7Var.D1;
                                i8 = i8.substring(0, 1);
                                as7Var.setText(i8);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        x03 x03Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            x03 x03Var11 = (x03) obj6;
                            if (x03Var11.c.startsWith(i8)) {
                                i10++;
                                if (x03Var11.c.equals(i8)) {
                                    x03Var10 = x03Var11;
                                }
                            }
                        }
                        if (i10 == 1 && x03Var10 != null && str3 == null) {
                            str3 = i8.substring(x03Var10.c.length()) + bs7Var.F1.getText().toString();
                            as7 as7Var2 = bs7Var.D1;
                            String str7 = x03Var10.c;
                            as7Var2.setText(str7);
                            i8 = str7;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            x03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = ij7.e1().getString("phone_code_last_matched_" + i8, null);
                            x03Var3 = (x03) ds1.p(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        x03 x03Var12 = (x03) obj7;
                                        if (Objects.equals(x03Var12.d, string4)) {
                                            x03Var3 = x03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            x03Var3 = (x03) list4.get(0);
                        }
                        if (x03Var3 != null) {
                            bs7Var.v1 = true;
                            bs7Var.B0(i8, x03Var3);
                        } else {
                            bs7Var.A0(null);
                            bs7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            as7 as7Var3 = bs7Var.D1;
                            as7Var3.setSelection(as7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            bs7Var.F1.requestFocus();
                            bs7Var.F1.setText(str3);
                            as7 as7Var4 = bs7Var.F1;
                            as7Var4.setSelection(as7Var4.length());
                        }
                    }
                    bs7Var.t1 = false;
                    bs7Var.G0();
                    break;
                }
                break;
            case 5:
                jt7 jt7Var = (jt7) this.b;
                if (jt7Var.N) {
                    jt7Var.M1(editable.toString().trim());
                    break;
                }
                break;
            case 6:
                y18 y18Var = (y18) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!y18Var.s1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r15 = (str.isEmpty() || ".".equals(str)) ? (byte) 1 : (byte) 0;
                    ik i13 = r15 == 0 ? ik.i(str, jk.b) : null;
                    if (r15 == 0) {
                        if (i13 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i13.b;
                        }
                    }
                    y18Var.y0(j);
                    break;
                }
                break;
            case 7:
                q78 q78Var = (q78) this.b;
                if (q78Var.r.length() == 4 && doa.q == 0) {
                    q78Var.n(false);
                    break;
                }
                break;
            case 8:
                uh8 uh8Var = ((wh8) this.b).t0;
                if (uh8Var != null) {
                    uh8Var.i(editable);
                    break;
                }
                break;
            case 9:
                op8 op8Var = (op8) this.b;
                int length = op8Var.a.getText().length();
                on0 on0Var = op8Var.I;
                int i14 = op8Var.y;
                on0Var.a(length > (i14 * 7) / 10, true);
                op8Var.J.a(length > i14, true);
                op8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 10:
                w4a w4aVar = (w4a) this.b;
                ImageView imageView = w4aVar.b;
                gu0 gu0Var = w4aVar.d;
                byte b2 = gu0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                w4aVar.a(gu0Var.getText().toString());
                break;
            case 11:
                break;
            case 12:
                z8a z8aVar = (z8a) this.b;
                a00 a00Var = z8aVar.h;
                String obj8 = (a00Var.getText() == null || bm.M3(a00Var.getText(), null).length() == 0) ? null : a00Var.getText().toString();
                z8aVar.G.v(obj8, true, true);
                w9a w9aVar = z8aVar.n;
                if (w9aVar != null) {
                    w9aVar.P1(null);
                    z8aVar.n.Q1(TextUtils.isEmpty(obj8), true);
                }
                if (a00Var != null) {
                    a00Var.clearAnimation();
                    a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                }
                z8aVar.b(false);
                break;
            case 13:
                ((naa) this.b).h2 = editable.toString();
                naa naaVar = (naa) this.b;
                if (!naaVar.Q1) {
                    String str8 = naaVar.m2;
                    String str9 = naaVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((naa) this.b).V0();
                        naa naaVar2 = (naa) this.b;
                        String str10 = naaVar2.h2;
                        naaVar2.l2 = str10 != null && str10.length() > 0;
                    }
                    naa naaVar3 = (naa) this.b;
                    String str11 = naaVar3.x2;
                    String str12 = naaVar3.h2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((naa) this.b).U0();
                        naa naaVar4 = (naa) this.b;
                        String str13 = naaVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(ij7.s1(((naa) this.b).a).n4.S.f)) {
                            z3 = true;
                        }
                        naaVar4.s2 = z3;
                    }
                    laa laaVar = ((naa) this.b).o2;
                    bm.r(laaVar);
                    bm.g3(laaVar, 400L);
                    laa laaVar2 = ((naa) this.b).z2;
                    bm.r(laaVar2);
                    bm.g3(laaVar2, 400L);
                }
                ((naa) this.b).f2.O(true);
                break;
            case 14:
                wba wbaVar = (wba) this.b;
                if (!wbaVar.h && (qmcVar = wbaVar.n) != null && editable != null) {
                    qmcVar.a(editable.toString());
                    break;
                }
                break;
            case 15:
                cda cdaVar = (cda) this.b;
                EditTextBoldCursor editTextBoldCursor2 = cdaVar.i1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                cdaVar.z0(r3 == false ? ik.i(editable.toString(), cdaVar.u1.a) : ik.j(0L, cdaVar.u1.a), false, false, true);
                cdaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 16:
                break;
            case 17:
                ojb ojbVar = (ojb) this.b;
                if (!ojbVar.n && (qmcVar2 = ojbVar.r) != null && editable != null) {
                    qmcVar2.a(editable.toString());
                    break;
                }
                break;
            case 18:
                uob uobVar = (uob) this.b;
                sob sobVar = uobVar.c;
                if (sobVar != null && sobVar.getVisibility() == 0) {
                    uobVar.e();
                    break;
                }
                break;
            case 19:
                mtb mtbVar = (mtb) this.b;
                if (!mtbVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    jo joVar = mtbVar.h;
                    if (length2 > 16) {
                        joVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        joVar.setText("");
                    }
                    qmc qmcVar3 = mtbVar.w;
                    if (qmcVar3 != null) {
                        qmcVar3.a(trim);
                    }
                    xa7 xa7Var = mtbVar.n;
                    if (xa7Var != null) {
                        xa7Var.M1 = true;
                        mtbVar.c.A3(xa7Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 20:
                y0c y0cVar = (y0c) this.b;
                if (!y0cVar.I) {
                    if (y0cVar.a.length() <= 0) {
                        y0cVar.d.setText(y0cVar.H);
                        break;
                    } else {
                        String str14 = "https://" + y0cVar.getMessagesController().P2 + "/addtheme/" + ((Object) y0cVar.a.getText());
                        String a0 = fi6.a0("ThemeHelpLink", null, 2131743737, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) y0cVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        y0cVar.d.setText(TextUtils.concat(y0cVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 21:
                String trim2 = editable.toString().trim();
                y7c y7cVar = (y7c) this.b;
                String str15 = y7cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    y7cVar.n = str;
                } else {
                    y7cVar.n = "";
                }
                if (!str15.equals(str)) {
                    f96 f96Var = new f96(1, null);
                    f96Var.a(y7cVar.n);
                    uj9 uj9Var = y7cVar.w;
                    if (uj9Var != null) {
                        uj9Var.b(f96Var, true);
                        break;
                    }
                }
                break;
            case 22:
                lac lacVar = (lac) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                lacVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    lacVar.M = lacVar.M.substring(1);
                }
                lacVar.l(true);
                lacVar.n();
                break;
            case 23:
                ((TwoStepVerificationActivity) this.b).c.a(editable.length() > 0, true);
                break;
            case 24:
                wlc wlcVar = (wlc) this.b;
                String obj9 = wlcVar.L.getText().toString();
                xlc xlcVar = wlcVar.M;
                int b3 = xlcVar.j1.getAdapter() == null ? 0 : xlcVar.j1.getAdapter().b();
                xlcVar.B0(obj9);
                if (TextUtils.isEmpty(obj9) && (tc9Var = xlcVar.j1) != null) {
                    fg9 adapter = tc9Var.getAdapter();
                    zf9 zf9Var = xlcVar.l1;
                    if (adapter != zf9Var) {
                        tc9 tc9Var2 = xlcVar.j1;
                        tc9Var2.X1 = false;
                        tc9Var2.Y1 = false;
                        tc9Var2.setAdapter(zf9Var);
                        tc9 tc9Var3 = xlcVar.j1;
                        tc9Var3.X1 = true;
                        tc9Var3.Y1 = false;
                        if (b3 == 0) {
                            xlcVar.E0(0);
                        }
                    }
                }
                xlcVar.q1.setVisibility(0);
                break;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    bmc bmcVar = usersSelectActivity.h;
                    if (bmcVar.n) {
                        bmcVar.n = false;
                        bmcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(fi6.M0(2131747869, null));
                    break;
                } else {
                    bmc bmcVar2 = usersSelectActivity.h;
                    boolean z4 = bmcVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            bmcVar2.n = true;
                            bmcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(fi6.M0(2131747813, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 26:
                wxc wxcVar = (wxc) this.b;
                wxcVar.n = editable.toString();
                nxc nxcVar = wxcVar.L;
                if (nxcVar != null) {
                    nxcVar.invalidate();
                    break;
                }
                break;
            case 27:
                break;
            case 28:
                ((j4d) this.b).D0();
                break;
            default:
                final r4d r4dVar = (r4d) this.b;
                ArrayList arrayList3 = r4dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = r4dVar.L;
                if (runnable != null) {
                    bm.r(runnable);
                    r4dVar.L = null;
                }
                if (r4dVar.F != 0) {
                    r4dVar.getConnectionsManager().cancelRequest(r4dVar.F, true);
                    r4dVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                r4dVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                r4dVar.E = str4;
                final int i15 = r4dVar.K + 1;
                r4dVar.K = i15;
                r4dVar.M = !TextUtils.isEmpty(trim3) && r4dVar.y == null;
                r4dVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                o61 o61Var = r4dVar.a0;
                if (o61Var != null) {
                    o61Var.setEnabled(r4dVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && r4dVar.y == null && r4dVar.E == null) {
                    r4dVar.k0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: q4d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            r4d r4dVar2 = r4dVar;
                            switch (b4) {
                                case 0:
                                    r4dVar2.h0(i15, trim3);
                                    break;
                                default:
                                    r4dVar2.L = null;
                                    m4a m4aVar = r4dVar2.x;
                                    int i16 = i15;
                                    m4aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new hmc(r4dVar2, i16, (byte) 7));
                                    break;
                            }
                        }
                    };
                    r4dVar.L = runnable2;
                    bm.g3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    r4dVar.a.h3.O(true);
                    final String str17 = r4dVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: q4d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                r4d r4dVar2 = r4dVar;
                                switch (b4) {
                                    case 0:
                                        r4dVar2.h0(i15, str17);
                                        break;
                                    default:
                                        r4dVar2.L = null;
                                        m4a m4aVar = r4dVar2.x;
                                        int i16 = i15;
                                        m4aVar.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new hmc(r4dVar2, i16, (byte) 7));
                                        break;
                                }
                            }
                        };
                        r4dVar.L = runnable3;
                        bm.g3(runnable3, 300L);
                    }
                }
                r4dVar.q0(true);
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
                om6 om6Var = (om6) obj;
                lm6 lm6Var = om6Var.y;
                if (om6Var.x) {
                    om6Var.removeCallbacks(lm6Var);
                    lm6Var.run();
                    break;
                }
                break;
            case 1:
                mn6 mn6Var = (mn6) obj;
                zm6 zm6Var = mn6Var.u0;
                if (mn6Var.t0) {
                    mn6Var.removeCallbacks(zm6Var);
                    zm6Var.run();
                    break;
                }
                break;
            case 7:
                q78 q78Var = (q78) obj;
                LinkedList linkedList = q78Var.W;
                LinkedList linkedList2 = q78Var.V;
                Drawable drawable = q78Var.a;
                if (drawable instanceof un7) {
                    un7 un7Var = (un7) drawable;
                    un7Var.A = null;
                    un7Var.A();
                    float f = un7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        un7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        un7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            q78Var.a(un7Var);
                            break;
                        } else {
                            linkedList2.offer(new ey6((Object) this, z, (Object) un7Var, (byte) 7));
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
            case 11:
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
            case 16:
                yua yuaVar = (yua) obj;
                yuaVar.s();
                searchListener = yuaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(yuaVar.s);
                    break;
                }
                break;
            case 20:
                y0c y0cVar = (y0c) obj;
                if (!y0cVar.G) {
                    y0cVar.a0(y0cVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 27:
                ((kzc) obj).a(charSequence.toString());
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
