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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rl6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rl6(Object obj, byte b) {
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
    /* JADX WARN: Type inference failed for: r13v7, types: [k03] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, kn6, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor] */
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
        k03 k03Var;
        boolean z2;
        k03 k03Var2;
        String str3;
        ?? r6;
        k03 k03Var3;
        k03 k03Var4;
        xkc xkcVar;
        String obj;
        int indexOf;
        xkc xkcVar2;
        k3a k3aVar;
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
                mn6 mn6Var = (mn6) this.b;
                HashMap hashMap = mn6Var.I;
                ArrayList arrayList = mn6Var.H;
                kn6 kn6Var = mn6Var.a;
                ?? r5 = mn6Var.b;
                if (!mn6Var.L) {
                    mn6Var.L = true;
                    String i2 = qe8.i(kn6Var.getText().toString(), false);
                    kn6Var.setText(i2);
                    if (i2.length() == 0) {
                        mn6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        mn6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = li7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            k03Var2 = (k03) kq1.o(r14, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj2 = arrayList.get(i3);
                                                    i3++;
                                                    r13 = (k03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            k03Var2 = (k03) list.get(0);
                                        }
                                        if (k03Var2 == null) {
                                            String str5 = i2.substring(i) + r5.getText().toString();
                                            kn6Var.setText(substring);
                                            str2 = str5;
                                            i2 = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            r14 = 1;
                                        }
                                    }
                                    k03Var2 = r13;
                                    if (k03Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = i2.substring(1) + r5.getText().toString();
                                i2 = i2.substring(0, 1);
                                kn6Var.setText(i2);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i4 = 0;
                        int i5 = 0;
                        k03 k03Var5 = null;
                        while (i5 < size2) {
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            k03 k03Var6 = (k03) obj3;
                            if (k03Var6.c.startsWith(i2)) {
                                int i6 = i4 + 1;
                                if (k03Var6.c.equals(i2)) {
                                    if (k03Var5 == null || !k03Var5.c.equals(k03Var6.c)) {
                                        i4 = i6;
                                    }
                                    k03Var5 = k03Var6;
                                } else {
                                    i4 = i6;
                                }
                            }
                        }
                        if (i4 == 1 && k03Var5 != null && str2 == null) {
                            str2 = i2.substring(k03Var5.c.length()) + r5.getText().toString();
                            i2 = k03Var5.c;
                            kn6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            k03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = li7.e1().getString("phone_code_last_matched_" + i2, null);
                            k03 k03Var7 = (k03) kq1.o(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj4 = arrayList.get(i7);
                                    i7++;
                                    k03 k03Var8 = (k03) obj4;
                                    if (Objects.equals(k03Var8.d, string2)) {
                                        k03Var = k03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            k03Var = k03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            k03Var = (k03) list2.get(0);
                        }
                        if (k03Var != null) {
                            mn6Var.K = true;
                            mn6Var.G = k03Var;
                            mn6Var.u(i2, k03Var);
                            mn6Var.F = b;
                        } else {
                            mn6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            mn6Var.F = (byte) 2;
                        }
                        if (!z) {
                            kn6Var.setSelection(kn6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    mn6Var.L = z2;
                    break;
                }
                break;
            case 3:
                ik ikVar = ik.a;
                oc7 oc7Var = (oc7) this.b;
                EditTextBoldCursor editTextBoldCursor = oc7Var.l1;
                oc7Var.B0((editable == null || editable.toString().isEmpty()) ? hk.j(0L, ikVar) : hk.i(editable.toString(), ikVar), false, false, true);
                oc7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 4:
                fr7 fr7Var = (fr7) this.b;
                HashMap hashMap2 = fr7Var.r1;
                ArrayList arrayList2 = fr7Var.q1;
                if (!fr7Var.t1) {
                    fr7Var.t1 = true;
                    String i8 = qe8.i(fr7Var.D1.getText().toString(), false);
                    fr7Var.D1.setText(i8);
                    if (i8.length() == 0) {
                        fr7Var.A0(null);
                        fr7Var.F1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        k03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = li7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        k03Var4 = (k03) kq1.o(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    k03 k03Var9 = (k03) obj5;
                                                    if (Objects.equals(k03Var9.d, string3)) {
                                                        k03Var4 = k03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        k03Var4 = (k03) list3.get(0);
                                    }
                                    if (k03Var4 != null) {
                                        String str6 = i8.substring(i) + fr7Var.F1.getText().toString();
                                        fr7Var.D1.setText(substring2);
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
                                str3 = i8.substring(1) + fr7Var.F1.getText().toString();
                                er7 er7Var = fr7Var.D1;
                                i8 = i8.substring(0, 1);
                                er7Var.setText(i8);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        k03 k03Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            k03 k03Var11 = (k03) obj6;
                            if (k03Var11.c.startsWith(i8)) {
                                i10++;
                                if (k03Var11.c.equals(i8)) {
                                    k03Var10 = k03Var11;
                                }
                            }
                        }
                        if (i10 == 1 && k03Var10 != null && str3 == null) {
                            str3 = i8.substring(k03Var10.c.length()) + fr7Var.F1.getText().toString();
                            er7 er7Var2 = fr7Var.D1;
                            String str7 = k03Var10.c;
                            er7Var2.setText(str7);
                            i8 = str7;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            k03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = li7.e1().getString("phone_code_last_matched_" + i8, null);
                            k03Var3 = (k03) kq1.o(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        k03 k03Var12 = (k03) obj7;
                                        if (Objects.equals(k03Var12.d, string4)) {
                                            k03Var3 = k03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            k03Var3 = (k03) list4.get(0);
                        }
                        if (k03Var3 != null) {
                            fr7Var.v1 = true;
                            fr7Var.B0(i8, k03Var3);
                        } else {
                            fr7Var.A0(null);
                            fr7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            er7 er7Var3 = fr7Var.D1;
                            er7Var3.setSelection(er7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            fr7Var.F1.requestFocus();
                            fr7Var.F1.setText(str3);
                            er7 er7Var4 = fr7Var.F1;
                            er7Var4.setSelection(er7Var4.length());
                        }
                    }
                    fr7Var.t1 = false;
                    fr7Var.G0();
                    break;
                }
                break;
            case 5:
                ms7 ms7Var = (ms7) this.b;
                if (ms7Var.N) {
                    ms7Var.N1(editable.toString().trim());
                    break;
                }
                break;
            case 6:
                w08 w08Var = (w08) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!w08Var.s1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r15 = (str.isEmpty() || ".".equals(str)) ? (byte) 1 : (byte) 0;
                    hk i13 = r15 == 0 ? hk.i(str, ik.b) : null;
                    if (r15 == 0) {
                        if (i13 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i13.b;
                        }
                    }
                    w08Var.y0(j);
                    break;
                }
                break;
            case 7:
                q68 q68Var = (q68) this.b;
                if (q68Var.r.length() == 4 && uma.q == 0) {
                    q68Var.n(false);
                    break;
                }
                break;
            case 8:
                tg8 tg8Var = ((vg8) this.b).t0;
                if (tg8Var != null) {
                    tg8Var.k(editable);
                    break;
                }
                break;
            case 9:
                oo8 oo8Var = (oo8) this.b;
                int length = oo8Var.a.getText().length();
                on0 on0Var = oo8Var.I;
                int i14 = oo8Var.y;
                on0Var.a(length > (i14 * 7) / 10, true);
                oo8Var.J.a(length > i14, true);
                oo8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 10:
                r3a r3aVar = (r3a) this.b;
                ImageView imageView = r3aVar.b;
                gu0 gu0Var = r3aVar.d;
                byte b2 = gu0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                r3aVar.a(gu0Var.getText().toString());
                break;
            case 11:
                break;
            case 12:
                v7a v7aVar = (v7a) this.b;
                zz zzVar = v7aVar.h;
                String obj8 = (zzVar.getText() == null || am.M3(zzVar.getText(), null).length() == 0) ? null : zzVar.getText().toString();
                v7aVar.G.v(obj8, true, true);
                s8a s8aVar = v7aVar.n;
                if (s8aVar != null) {
                    s8aVar.P1(null);
                    v7aVar.n.Q1(TextUtils.isEmpty(obj8), true);
                }
                if (zzVar != null) {
                    zzVar.clearAnimation();
                    zzVar.animate().translationX(0.0f).setInterpolator(r63.h).start();
                }
                v7aVar.b(false);
                break;
            case 13:
                ((i9a) this.b).h2 = editable.toString();
                i9a i9aVar = (i9a) this.b;
                if (!i9aVar.Q1) {
                    String str8 = i9aVar.m2;
                    String str9 = i9aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((i9a) this.b).V0();
                        i9a i9aVar2 = (i9a) this.b;
                        String str10 = i9aVar2.h2;
                        i9aVar2.l2 = str10 != null && str10.length() > 0;
                    }
                    i9a i9aVar3 = (i9a) this.b;
                    String str11 = i9aVar3.x2;
                    String str12 = i9aVar3.h2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((i9a) this.b).U0();
                        i9a i9aVar4 = (i9a) this.b;
                        String str13 = i9aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(li7.s1(((i9a) this.b).a).n4.S.f)) {
                            z3 = true;
                        }
                        i9aVar4.s2 = z3;
                    }
                    g9a g9aVar = ((i9a) this.b).o2;
                    am.r(g9aVar);
                    am.g3(g9aVar, 400L);
                    g9a g9aVar2 = ((i9a) this.b).z2;
                    am.r(g9aVar2);
                    am.g3(g9aVar2, 400L);
                }
                ((i9a) this.b).f2.O(true);
                break;
            case 14:
                saa saaVar = (saa) this.b;
                if (!saaVar.h && (xkcVar = saaVar.n) != null && editable != null) {
                    xkcVar.a(editable.toString());
                    break;
                }
                break;
            case 15:
                yba ybaVar = (yba) this.b;
                EditTextBoldCursor editTextBoldCursor2 = ybaVar.i1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                ybaVar.z0(r3 == false ? hk.i(editable.toString(), ybaVar.u1.a) : hk.j(0L, ybaVar.u1.a), false, false, true);
                ybaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 16:
                break;
            case 17:
                bib bibVar = (bib) this.b;
                if (!bibVar.n && (xkcVar2 = bibVar.r) != null && editable != null) {
                    xkcVar2.a(editable.toString());
                    break;
                }
                break;
            case 18:
                jnb jnbVar = (jnb) this.b;
                hnb hnbVar = jnbVar.c;
                if (hnbVar != null && hnbVar.getVisibility() == 0) {
                    jnbVar.e();
                    break;
                }
                break;
            case 19:
                asb asbVar = (asb) this.b;
                if (!asbVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    io ioVar = asbVar.h;
                    if (length2 > 16) {
                        ioVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        ioVar.setText("");
                    }
                    xkc xkcVar3 = asbVar.w;
                    if (xkcVar3 != null) {
                        xkcVar3.a(trim);
                    }
                    ca7 ca7Var = asbVar.n;
                    if (ca7Var != null) {
                        ca7Var.M1 = true;
                        asbVar.c.A3(ca7Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 20:
                hzb hzbVar = (hzb) this.b;
                if (!hzbVar.I) {
                    if (hzbVar.a.length() <= 0) {
                        hzbVar.d.setText(hzbVar.H);
                        break;
                    } else {
                        String str14 = "https://" + hzbVar.getMessagesController().P2 + "/addtheme/" + ((Object) hzbVar.a.getText());
                        String a0 = jh6.a0("ThemeHelpLink", null, 2131743753, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) hzbVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        hzbVar.d.setText(TextUtils.concat(hzbVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 21:
                String trim2 = editable.toString().trim();
                f6c f6cVar = (f6c) this.b;
                String str15 = f6cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    f6cVar.n = str;
                } else {
                    f6cVar.n = "";
                }
                if (!str15.equals(str)) {
                    j86 j86Var = new j86(1, null);
                    j86Var.a(f6cVar.n);
                    si9 si9Var = f6cVar.w;
                    if (si9Var != null) {
                        si9Var.b(j86Var, true);
                        break;
                    }
                }
                break;
            case 22:
                s8c s8cVar = (s8c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                s8cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    s8cVar.M = s8cVar.M.substring(1);
                }
                s8cVar.l(true);
                s8cVar.n();
                break;
            case 23:
                ((TwoStepVerificationActivity) this.b).c.a(editable.length() > 0, true);
                break;
            case 24:
                dkc dkcVar = (dkc) this.b;
                String obj9 = dkcVar.L.getText().toString();
                ekc ekcVar = dkcVar.M;
                int b3 = ekcVar.j1.getAdapter() == null ? 0 : ekcVar.j1.getAdapter().b();
                ekcVar.B0(obj9);
                if (TextUtils.isEmpty(obj9) && (k3aVar = ekcVar.j1) != null) {
                    df9 adapter = k3aVar.getAdapter();
                    xe9 xe9Var = ekcVar.l1;
                    if (adapter != xe9Var) {
                        k3a k3aVar2 = ekcVar.j1;
                        k3aVar2.X1 = false;
                        k3aVar2.Y1 = false;
                        k3aVar2.setAdapter(xe9Var);
                        k3a k3aVar3 = ekcVar.j1;
                        k3aVar3.X1 = true;
                        k3aVar3.Y1 = false;
                        if (b3 == 0) {
                            ekcVar.E0(0);
                        }
                    }
                }
                ekcVar.q1.setVisibility(0);
                break;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    ikc ikcVar = usersSelectActivity.h;
                    if (ikcVar.n) {
                        ikcVar.n = false;
                        ikcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(jh6.M0(2131747885, null));
                    break;
                } else {
                    ikc ikcVar2 = usersSelectActivity.h;
                    boolean z4 = ikcVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            ikcVar2.n = true;
                            ikcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(jh6.M0(2131747829, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 26:
                dwc dwcVar = (dwc) this.b;
                dwcVar.n = editable.toString();
                uvc uvcVar = dwcVar.L;
                if (uvcVar != null) {
                    uvcVar.invalidate();
                    break;
                }
                break;
            case 27:
                break;
            case 28:
                ((p2d) this.b).D0();
                break;
            default:
                final x2d x2dVar = (x2d) this.b;
                ArrayList arrayList3 = x2dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = x2dVar.L;
                if (runnable != null) {
                    am.r(runnable);
                    x2dVar.L = null;
                }
                if (x2dVar.F != 0) {
                    x2dVar.getConnectionsManager().cancelRequest(x2dVar.F, true);
                    x2dVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                x2dVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                x2dVar.E = str4;
                final int i15 = x2dVar.K + 1;
                x2dVar.K = i15;
                x2dVar.M = !TextUtils.isEmpty(trim3) && x2dVar.y == null;
                x2dVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                l61 l61Var = x2dVar.a0;
                if (l61Var != null) {
                    l61Var.setEnabled(x2dVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && x2dVar.y == null && x2dVar.E == null) {
                    x2dVar.k0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: w2d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            x2d x2dVar2 = x2dVar;
                            switch (b4) {
                                case 0:
                                    x2dVar2.h0(i15, trim3);
                                    break;
                                default:
                                    x2dVar2.L = null;
                                    g3a g3aVar = x2dVar2.x;
                                    int i16 = i15;
                                    g3aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new okc(x2dVar2, i16, (byte) 7));
                                    break;
                            }
                        }
                    };
                    x2dVar.L = runnable2;
                    am.g3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    x2dVar.a.h3.O(true);
                    final String str17 = x2dVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: w2d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                x2d x2dVar2 = x2dVar;
                                switch (b4) {
                                    case 0:
                                        x2dVar2.h0(i15, str17);
                                        break;
                                    default:
                                        x2dVar2.L = null;
                                        g3a g3aVar = x2dVar2.x;
                                        int i16 = i15;
                                        g3aVar.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new okc(x2dVar2, i16, (byte) 7));
                                        break;
                                }
                            }
                        };
                        x2dVar.L = runnable3;
                        am.g3(runnable3, 300L);
                    }
                }
                x2dVar.q0(true);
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
                sl6 sl6Var = (sl6) obj;
                pl6 pl6Var = sl6Var.y;
                if (sl6Var.x) {
                    sl6Var.removeCallbacks(pl6Var);
                    pl6Var.run();
                    break;
                }
                break;
            case 1:
                qm6 qm6Var = (qm6) obj;
                dm6 dm6Var = qm6Var.u0;
                if (qm6Var.t0) {
                    qm6Var.removeCallbacks(dm6Var);
                    dm6Var.run();
                    break;
                }
                break;
            case 7:
                q68 q68Var = (q68) obj;
                LinkedList linkedList = q68Var.W;
                LinkedList linkedList2 = q68Var.V;
                Drawable drawable = q68Var.a;
                if (drawable instanceof xm7) {
                    xm7 xm7Var = (xm7) drawable;
                    xm7Var.A = null;
                    xm7Var.z();
                    float f = xm7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        xm7Var.x(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        xm7Var.y();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            q68Var.a(xm7Var);
                            break;
                        } else {
                            linkedList2.offer(new jx6((Object) this, z, (Object) xm7Var, (byte) 7));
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
                qta qtaVar = (qta) obj;
                qtaVar.t();
                searchListener = qtaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(qtaVar.s);
                    break;
                }
                break;
            case 20:
                hzb hzbVar = (hzb) obj;
                if (!hzbVar.G) {
                    hzbVar.a0(hzbVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 27:
                ((rxc) obj).a(charSequence.toString());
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
