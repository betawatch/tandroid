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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qm6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qm6(Object obj, byte b) {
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
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, io6, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor] */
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
        zmc zmcVar;
        String obj;
        int indexOf;
        zmc zmcVar2;
        xc9 xc9Var;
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
                ko6 ko6Var = (ko6) this.b;
                HashMap hashMap = ko6Var.I;
                ArrayList arrayList = ko6Var.H;
                io6 io6Var = ko6Var.a;
                ?? r5 = ko6Var.b;
                if (!ko6Var.L) {
                    ko6Var.L = true;
                    String i2 = wf8.i(io6Var.getText().toString(), false);
                    io6Var.setText(i2);
                    if (i2.length() == 0) {
                        ko6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        ko6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = mj7.e1().getString("phone_code_last_matched_".concat(substring), r13);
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
                                            io6Var.setText(substring);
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
                                io6Var.setText(i2);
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
                            io6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            x03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = mj7.e1().getString("phone_code_last_matched_" + i2, null);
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
                            ko6Var.K = true;
                            ko6Var.G = x03Var;
                            ko6Var.u(i2, x03Var);
                            ko6Var.F = b;
                        } else {
                            ko6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            ko6Var.F = (byte) 2;
                        }
                        if (!z) {
                            io6Var.setSelection(io6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    ko6Var.L = z2;
                    break;
                }
                break;
            case 3:
                jk jkVar = jk.a;
                pd7 pd7Var = (pd7) this.b;
                EditTextBoldCursor editTextBoldCursor = pd7Var.l1;
                pd7Var.B0((editable == null || editable.toString().isEmpty()) ? ik.j(0L, jkVar) : ik.i(editable.toString(), jkVar), false, false, true);
                pd7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 4:
                fs7 fs7Var = (fs7) this.b;
                HashMap hashMap2 = fs7Var.r1;
                ArrayList arrayList2 = fs7Var.q1;
                if (!fs7Var.t1) {
                    fs7Var.t1 = true;
                    String i8 = wf8.i(fs7Var.D1.getText().toString(), false);
                    fs7Var.D1.setText(i8);
                    if (i8.length() == 0) {
                        fs7Var.A0(null);
                        fs7Var.F1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        x03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = mj7.e1().getString("phone_code_last_matched_".concat(substring2), null);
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
                                        String str6 = i8.substring(i) + fs7Var.F1.getText().toString();
                                        fs7Var.D1.setText(substring2);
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
                                str3 = i8.substring(1) + fs7Var.F1.getText().toString();
                                es7 es7Var = fs7Var.D1;
                                i8 = i8.substring(0, 1);
                                es7Var.setText(i8);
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
                            str3 = i8.substring(x03Var10.c.length()) + fs7Var.F1.getText().toString();
                            es7 es7Var2 = fs7Var.D1;
                            String str7 = x03Var10.c;
                            es7Var2.setText(str7);
                            i8 = str7;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            x03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = mj7.e1().getString("phone_code_last_matched_" + i8, null);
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
                            fs7Var.v1 = true;
                            fs7Var.B0(i8, x03Var3);
                        } else {
                            fs7Var.A0(null);
                            fs7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            es7 es7Var3 = fs7Var.D1;
                            es7Var3.setSelection(es7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            fs7Var.F1.requestFocus();
                            fs7Var.F1.setText(str3);
                            es7 es7Var4 = fs7Var.F1;
                            es7Var4.setSelection(es7Var4.length());
                        }
                    }
                    fs7Var.t1 = false;
                    fs7Var.G0();
                    break;
                }
                break;
            case 5:
                nt7 nt7Var = (nt7) this.b;
                if (nt7Var.N) {
                    nt7Var.M1(editable.toString().trim());
                    break;
                }
                break;
            case 6:
                c28 c28Var = (c28) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!c28Var.s1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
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
                    c28Var.y0(j);
                    break;
                }
                break;
            case 7:
                u78 u78Var = (u78) this.b;
                if (u78Var.r.length() == 4 && hoa.q == 0) {
                    u78Var.n(false);
                    break;
                }
                break;
            case 8:
                yh8 yh8Var = ((ai8) this.b).t0;
                if (yh8Var != null) {
                    yh8Var.i(editable);
                    break;
                }
                break;
            case 9:
                sp8 sp8Var = (sp8) this.b;
                int length = sp8Var.a.getText().length();
                on0 on0Var = sp8Var.I;
                int i14 = sp8Var.y;
                on0Var.a(length > (i14 * 7) / 10, true);
                sp8Var.J.a(length > i14, true);
                sp8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 10:
                a5a a5aVar = (a5a) this.b;
                ImageView imageView = a5aVar.b;
                gu0 gu0Var = a5aVar.d;
                byte b2 = gu0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                a5aVar.a(gu0Var.getText().toString());
                break;
            case 11:
                break;
            case 12:
                d9a d9aVar = (d9a) this.b;
                a00 a00Var = d9aVar.h;
                String obj8 = (a00Var.getText() == null || bm.M3(a00Var.getText(), null).length() == 0) ? null : a00Var.getText().toString();
                d9aVar.G.v(obj8, true, true);
                aaa aaaVar = d9aVar.n;
                if (aaaVar != null) {
                    aaaVar.P1(null);
                    d9aVar.n.Q1(TextUtils.isEmpty(obj8), true);
                }
                if (a00Var != null) {
                    a00Var.clearAnimation();
                    a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                }
                d9aVar.b(false);
                break;
            case 13:
                ((raa) this.b).h2 = editable.toString();
                raa raaVar = (raa) this.b;
                if (!raaVar.Q1) {
                    String str8 = raaVar.m2;
                    String str9 = raaVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((raa) this.b).V0();
                        raa raaVar2 = (raa) this.b;
                        String str10 = raaVar2.h2;
                        raaVar2.l2 = str10 != null && str10.length() > 0;
                    }
                    raa raaVar3 = (raa) this.b;
                    String str11 = raaVar3.x2;
                    String str12 = raaVar3.h2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((raa) this.b).U0();
                        raa raaVar4 = (raa) this.b;
                        String str13 = raaVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(mj7.s1(((raa) this.b).a).n4.S.f)) {
                            z3 = true;
                        }
                        raaVar4.s2 = z3;
                    }
                    paa paaVar = ((raa) this.b).o2;
                    bm.r(paaVar);
                    bm.g3(paaVar, 400L);
                    paa paaVar2 = ((raa) this.b).z2;
                    bm.r(paaVar2);
                    bm.g3(paaVar2, 400L);
                }
                ((raa) this.b).f2.O(true);
                break;
            case 14:
                aca acaVar = (aca) this.b;
                if (!acaVar.h && (zmcVar = acaVar.n) != null && editable != null) {
                    zmcVar.a(editable.toString());
                    break;
                }
                break;
            case 15:
                gda gdaVar = (gda) this.b;
                EditTextBoldCursor editTextBoldCursor2 = gdaVar.i1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                gdaVar.z0(r3 == false ? ik.i(editable.toString(), gdaVar.u1.a) : ik.j(0L, gdaVar.u1.a), false, false, true);
                gdaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 16:
                break;
            case 17:
                yjb yjbVar = (yjb) this.b;
                if (!yjbVar.n && (zmcVar2 = yjbVar.r) != null && editable != null) {
                    zmcVar2.a(editable.toString());
                    break;
                }
                break;
            case 18:
                fpb fpbVar = (fpb) this.b;
                dpb dpbVar = fpbVar.c;
                if (dpbVar != null && dpbVar.getVisibility() == 0) {
                    fpbVar.e();
                    break;
                }
                break;
            case 19:
                wtb wtbVar = (wtb) this.b;
                if (!wtbVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    jo joVar = wtbVar.h;
                    if (length2 > 16) {
                        joVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        joVar.setText("");
                    }
                    zmc zmcVar3 = wtbVar.w;
                    if (zmcVar3 != null) {
                        zmcVar3.a(trim);
                    }
                    bb7 bb7Var = wtbVar.n;
                    if (bb7Var != null) {
                        bb7Var.M1 = true;
                        wtbVar.c.B3(bb7Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 20:
                h1c h1cVar = (h1c) this.b;
                if (!h1cVar.I) {
                    if (h1cVar.a.length() <= 0) {
                        h1cVar.d.setText(h1cVar.H);
                        break;
                    } else {
                        String str14 = "https://" + h1cVar.getMessagesController().P2 + "/addtheme/" + ((Object) h1cVar.a.getText());
                        String a0 = ii6.a0("ThemeHelpLink", null, 2131743737, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) h1cVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        h1cVar.d.setText(TextUtils.concat(h1cVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 21:
                String trim2 = editable.toString().trim();
                h8c h8cVar = (h8c) this.b;
                String str15 = h8cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    h8cVar.n = str;
                } else {
                    h8cVar.n = "";
                }
                if (!str15.equals(str)) {
                    i96 i96Var = new i96(1, null);
                    i96Var.a(h8cVar.n);
                    yj9 yj9Var = h8cVar.w;
                    if (yj9Var != null) {
                        yj9Var.b(i96Var, true);
                        break;
                    }
                }
                break;
            case 22:
                uac uacVar = (uac) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                uacVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    uacVar.M = uacVar.M.substring(1);
                }
                uacVar.l(true);
                uacVar.n();
                break;
            case 23:
                ((TwoStepVerificationActivity) this.b).c.a(editable.length() > 0, true);
                break;
            case 24:
                fmc fmcVar = (fmc) this.b;
                String obj9 = fmcVar.L.getText().toString();
                gmc gmcVar = fmcVar.M;
                int b3 = gmcVar.j1.getAdapter() == null ? 0 : gmcVar.j1.getAdapter().b();
                gmcVar.B0(obj9);
                if (TextUtils.isEmpty(obj9) && (xc9Var = gmcVar.j1) != null) {
                    jg9 adapter = xc9Var.getAdapter();
                    dg9 dg9Var = gmcVar.l1;
                    if (adapter != dg9Var) {
                        xc9 xc9Var2 = gmcVar.j1;
                        xc9Var2.X1 = false;
                        xc9Var2.Y1 = false;
                        xc9Var2.setAdapter(dg9Var);
                        xc9 xc9Var3 = gmcVar.j1;
                        xc9Var3.X1 = true;
                        xc9Var3.Y1 = false;
                        if (b3 == 0) {
                            gmcVar.E0(0);
                        }
                    }
                }
                gmcVar.q1.setVisibility(0);
                break;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    kmc kmcVar = usersSelectActivity.h;
                    if (kmcVar.n) {
                        kmcVar.n = false;
                        kmcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(ii6.M0(2131747869, null));
                    break;
                } else {
                    kmc kmcVar2 = usersSelectActivity.h;
                    boolean z4 = kmcVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            kmcVar2.n = true;
                            kmcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(ii6.M0(2131747813, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 26:
                hyc hycVar = (hyc) this.b;
                hycVar.n = editable.toString();
                yxc yxcVar = hycVar.O;
                if (yxcVar != null) {
                    yxcVar.invalidate();
                    break;
                }
                break;
            case 27:
                break;
            case 28:
                ((v4d) this.b).D0();
                break;
            default:
                final d5d d5dVar = (d5d) this.b;
                ArrayList arrayList3 = d5dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = d5dVar.L;
                if (runnable != null) {
                    bm.r(runnable);
                    d5dVar.L = null;
                }
                if (d5dVar.F != 0) {
                    d5dVar.getConnectionsManager().cancelRequest(d5dVar.F, true);
                    d5dVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                d5dVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                d5dVar.E = str4;
                final int i15 = d5dVar.K + 1;
                d5dVar.K = i15;
                d5dVar.M = !TextUtils.isEmpty(trim3) && d5dVar.y == null;
                d5dVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                o61 o61Var = d5dVar.a0;
                if (o61Var != null) {
                    o61Var.setEnabled(d5dVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && d5dVar.y == null && d5dVar.E == null) {
                    d5dVar.k0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: c5d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            d5d d5dVar2 = d5dVar;
                            switch (b4) {
                                case 0:
                                    d5dVar2.h0(i15, trim3);
                                    break;
                                default:
                                    d5dVar2.L = null;
                                    q4a q4aVar = d5dVar2.x;
                                    int i16 = i15;
                                    q4aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new qmc(d5dVar2, i16, (byte) 7));
                                    break;
                            }
                        }
                    };
                    d5dVar.L = runnable2;
                    bm.g3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    d5dVar.a.h3.O(true);
                    final String str17 = d5dVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: c5d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                d5d d5dVar2 = d5dVar;
                                switch (b4) {
                                    case 0:
                                        d5dVar2.h0(i15, str17);
                                        break;
                                    default:
                                        d5dVar2.L = null;
                                        q4a q4aVar = d5dVar2.x;
                                        int i16 = i15;
                                        q4aVar.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new qmc(d5dVar2, i16, (byte) 7));
                                        break;
                                }
                            }
                        };
                        d5dVar.L = runnable3;
                        bm.g3(runnable3, 300L);
                    }
                }
                d5dVar.q0(true);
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
                rm6 rm6Var = (rm6) obj;
                om6 om6Var = rm6Var.y;
                if (rm6Var.x) {
                    rm6Var.removeCallbacks(om6Var);
                    om6Var.run();
                    break;
                }
                break;
            case 1:
                pn6 pn6Var = (pn6) obj;
                cn6 cn6Var = pn6Var.u0;
                if (pn6Var.t0) {
                    pn6Var.removeCallbacks(cn6Var);
                    cn6Var.run();
                    break;
                }
                break;
            case 7:
                u78 u78Var = (u78) obj;
                LinkedList linkedList = u78Var.W;
                LinkedList linkedList2 = u78Var.V;
                Drawable drawable = u78Var.a;
                if (drawable instanceof yn7) {
                    yn7 yn7Var = (yn7) drawable;
                    yn7Var.A = null;
                    yn7Var.A();
                    float f = yn7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        yn7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        yn7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            u78Var.a(yn7Var);
                            break;
                        } else {
                            linkedList2.offer(new iy6((Object) this, z, (Object) yn7Var, (byte) 7));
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
                cva cvaVar = (cva) obj;
                cvaVar.s();
                searchListener = cvaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(cvaVar.s);
                    break;
                }
                break;
            case 20:
                h1c h1cVar = (h1c) obj;
                if (!h1cVar.G) {
                    h1cVar.a0(h1cVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 27:
                ((vzc) obj).a(charSequence.toString());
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
