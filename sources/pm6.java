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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pm6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pm6(Object obj, byte b) {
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
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, ho6, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor] */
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
        xmc xmcVar;
        String obj;
        int indexOf;
        xmc xmcVar2;
        wc9 wc9Var;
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
                jo6 jo6Var = (jo6) this.b;
                HashMap hashMap = jo6Var.I;
                ArrayList arrayList = jo6Var.H;
                ho6 ho6Var = jo6Var.a;
                ?? r5 = jo6Var.b;
                if (!jo6Var.L) {
                    jo6Var.L = true;
                    String i2 = vf8.i(ho6Var.getText().toString(), false);
                    ho6Var.setText(i2);
                    if (i2.length() == 0) {
                        jo6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        jo6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = lj7.e1().getString("phone_code_last_matched_".concat(substring), r13);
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
                                            ho6Var.setText(substring);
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
                                ho6Var.setText(i2);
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
                            ho6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            x03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = lj7.e1().getString("phone_code_last_matched_" + i2, null);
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
                            jo6Var.K = true;
                            jo6Var.G = x03Var;
                            jo6Var.u(i2, x03Var);
                            jo6Var.F = b;
                        } else {
                            jo6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            jo6Var.F = (byte) 2;
                        }
                        if (!z) {
                            ho6Var.setSelection(ho6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    jo6Var.L = z2;
                    break;
                }
                break;
            case 3:
                jk jkVar = jk.a;
                od7 od7Var = (od7) this.b;
                EditTextBoldCursor editTextBoldCursor = od7Var.l1;
                od7Var.B0((editable == null || editable.toString().isEmpty()) ? ik.j(0L, jkVar) : ik.i(editable.toString(), jkVar), false, false, true);
                od7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 4:
                es7 es7Var = (es7) this.b;
                HashMap hashMap2 = es7Var.r1;
                ArrayList arrayList2 = es7Var.q1;
                if (!es7Var.t1) {
                    es7Var.t1 = true;
                    String i8 = vf8.i(es7Var.D1.getText().toString(), false);
                    es7Var.D1.setText(i8);
                    if (i8.length() == 0) {
                        es7Var.A0(null);
                        es7Var.F1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        x03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = lj7.e1().getString("phone_code_last_matched_".concat(substring2), null);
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
                                        String str6 = i8.substring(i) + es7Var.F1.getText().toString();
                                        es7Var.D1.setText(substring2);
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
                                str3 = i8.substring(1) + es7Var.F1.getText().toString();
                                ds7 ds7Var = es7Var.D1;
                                i8 = i8.substring(0, 1);
                                ds7Var.setText(i8);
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
                            str3 = i8.substring(x03Var10.c.length()) + es7Var.F1.getText().toString();
                            ds7 ds7Var2 = es7Var.D1;
                            String str7 = x03Var10.c;
                            ds7Var2.setText(str7);
                            i8 = str7;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            x03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = lj7.e1().getString("phone_code_last_matched_" + i8, null);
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
                            es7Var.v1 = true;
                            es7Var.B0(i8, x03Var3);
                        } else {
                            es7Var.A0(null);
                            es7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            ds7 ds7Var3 = es7Var.D1;
                            ds7Var3.setSelection(ds7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            es7Var.F1.requestFocus();
                            es7Var.F1.setText(str3);
                            ds7 ds7Var4 = es7Var.F1;
                            ds7Var4.setSelection(ds7Var4.length());
                        }
                    }
                    es7Var.t1 = false;
                    es7Var.G0();
                    break;
                }
                break;
            case 5:
                mt7 mt7Var = (mt7) this.b;
                if (mt7Var.N) {
                    mt7Var.M1(editable.toString().trim());
                    break;
                }
                break;
            case 6:
                b28 b28Var = (b28) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!b28Var.s1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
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
                    b28Var.y0(j);
                    break;
                }
                break;
            case 7:
                t78 t78Var = (t78) this.b;
                if (t78Var.r.length() == 4 && goa.q == 0) {
                    t78Var.n(false);
                    break;
                }
                break;
            case 8:
                xh8 xh8Var = ((zh8) this.b).t0;
                if (xh8Var != null) {
                    xh8Var.i(editable);
                    break;
                }
                break;
            case 9:
                rp8 rp8Var = (rp8) this.b;
                int length = rp8Var.a.getText().length();
                on0 on0Var = rp8Var.I;
                int i14 = rp8Var.y;
                on0Var.a(length > (i14 * 7) / 10, true);
                rp8Var.J.a(length > i14, true);
                rp8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 10:
                z4a z4aVar = (z4a) this.b;
                ImageView imageView = z4aVar.b;
                gu0 gu0Var = z4aVar.d;
                byte b2 = gu0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                z4aVar.a(gu0Var.getText().toString());
                break;
            case 11:
                break;
            case 12:
                c9a c9aVar = (c9a) this.b;
                a00 a00Var = c9aVar.h;
                String obj8 = (a00Var.getText() == null || bm.M3(a00Var.getText(), null).length() == 0) ? null : a00Var.getText().toString();
                c9aVar.G.v(obj8, true, true);
                z9a z9aVar = c9aVar.n;
                if (z9aVar != null) {
                    z9aVar.P1(null);
                    c9aVar.n.Q1(TextUtils.isEmpty(obj8), true);
                }
                if (a00Var != null) {
                    a00Var.clearAnimation();
                    a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                }
                c9aVar.b(false);
                break;
            case 13:
                ((qaa) this.b).h2 = editable.toString();
                qaa qaaVar = (qaa) this.b;
                if (!qaaVar.Q1) {
                    String str8 = qaaVar.m2;
                    String str9 = qaaVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((qaa) this.b).V0();
                        qaa qaaVar2 = (qaa) this.b;
                        String str10 = qaaVar2.h2;
                        qaaVar2.l2 = str10 != null && str10.length() > 0;
                    }
                    qaa qaaVar3 = (qaa) this.b;
                    String str11 = qaaVar3.x2;
                    String str12 = qaaVar3.h2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((qaa) this.b).U0();
                        qaa qaaVar4 = (qaa) this.b;
                        String str13 = qaaVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(lj7.s1(((qaa) this.b).a).n4.S.f)) {
                            z3 = true;
                        }
                        qaaVar4.s2 = z3;
                    }
                    oaa oaaVar = ((qaa) this.b).o2;
                    bm.r(oaaVar);
                    bm.g3(oaaVar, 400L);
                    oaa oaaVar2 = ((qaa) this.b).z2;
                    bm.r(oaaVar2);
                    bm.g3(oaaVar2, 400L);
                }
                ((qaa) this.b).f2.O(true);
                break;
            case 14:
                zba zbaVar = (zba) this.b;
                if (!zbaVar.h && (xmcVar = zbaVar.n) != null && editable != null) {
                    xmcVar.a(editable.toString());
                    break;
                }
                break;
            case 15:
                fda fdaVar = (fda) this.b;
                EditTextBoldCursor editTextBoldCursor2 = fdaVar.i1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                fdaVar.z0(r3 == false ? ik.i(editable.toString(), fdaVar.u1.a) : ik.j(0L, fdaVar.u1.a), false, false, true);
                fdaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 16:
                break;
            case 17:
                vjb vjbVar = (vjb) this.b;
                if (!vjbVar.n && (xmcVar2 = vjbVar.r) != null && editable != null) {
                    xmcVar2.a(editable.toString());
                    break;
                }
                break;
            case 18:
                bpb bpbVar = (bpb) this.b;
                zob zobVar = bpbVar.c;
                if (zobVar != null && zobVar.getVisibility() == 0) {
                    bpbVar.e();
                    break;
                }
                break;
            case 19:
                ttb ttbVar = (ttb) this.b;
                if (!ttbVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    jo joVar = ttbVar.h;
                    if (length2 > 16) {
                        joVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        joVar.setText("");
                    }
                    xmc xmcVar3 = ttbVar.w;
                    if (xmcVar3 != null) {
                        xmcVar3.a(trim);
                    }
                    ab7 ab7Var = ttbVar.n;
                    if (ab7Var != null) {
                        ab7Var.M1 = true;
                        ttbVar.c.B3(ab7Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 20:
                f1c f1cVar = (f1c) this.b;
                if (!f1cVar.I) {
                    if (f1cVar.a.length() <= 0) {
                        f1cVar.d.setText(f1cVar.H);
                        break;
                    } else {
                        String str14 = "https://" + f1cVar.getMessagesController().P2 + "/addtheme/" + ((Object) f1cVar.a.getText());
                        String a0 = hi6.a0("ThemeHelpLink", null, 2131743737, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) f1cVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        f1cVar.d.setText(TextUtils.concat(f1cVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 21:
                String trim2 = editable.toString().trim();
                f8c f8cVar = (f8c) this.b;
                String str15 = f8cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    f8cVar.n = str;
                } else {
                    f8cVar.n = "";
                }
                if (!str15.equals(str)) {
                    h96 h96Var = new h96(1, null);
                    h96Var.a(f8cVar.n);
                    xj9 xj9Var = f8cVar.w;
                    if (xj9Var != null) {
                        xj9Var.b(h96Var, true);
                        break;
                    }
                }
                break;
            case 22:
                sac sacVar = (sac) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                sacVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    sacVar.M = sacVar.M.substring(1);
                }
                sacVar.l(true);
                sacVar.n();
                break;
            case 23:
                ((TwoStepVerificationActivity) this.b).c.a(editable.length() > 0, true);
                break;
            case 24:
                dmc dmcVar = (dmc) this.b;
                String obj9 = dmcVar.L.getText().toString();
                emc emcVar = dmcVar.M;
                int b3 = emcVar.j1.getAdapter() == null ? 0 : emcVar.j1.getAdapter().b();
                emcVar.B0(obj9);
                if (TextUtils.isEmpty(obj9) && (wc9Var = emcVar.j1) != null) {
                    ig9 adapter = wc9Var.getAdapter();
                    cg9 cg9Var = emcVar.l1;
                    if (adapter != cg9Var) {
                        wc9 wc9Var2 = emcVar.j1;
                        wc9Var2.X1 = false;
                        wc9Var2.Y1 = false;
                        wc9Var2.setAdapter(cg9Var);
                        wc9 wc9Var3 = emcVar.j1;
                        wc9Var3.X1 = true;
                        wc9Var3.Y1 = false;
                        if (b3 == 0) {
                            emcVar.E0(0);
                        }
                    }
                }
                emcVar.q1.setVisibility(0);
                break;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    imc imcVar = usersSelectActivity.h;
                    if (imcVar.n) {
                        imcVar.n = false;
                        imcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(hi6.M0(2131747869, null));
                    break;
                } else {
                    imc imcVar2 = usersSelectActivity.h;
                    boolean z4 = imcVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            imcVar2.n = true;
                            imcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(hi6.M0(2131747813, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 26:
                fyc fycVar = (fyc) this.b;
                fycVar.n = editable.toString();
                vxc vxcVar = fycVar.O;
                if (vxcVar != null) {
                    vxcVar.invalidate();
                    break;
                }
                break;
            case 27:
                break;
            case 28:
                ((t4d) this.b).D0();
                break;
            default:
                final b5d b5dVar = (b5d) this.b;
                ArrayList arrayList3 = b5dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = b5dVar.L;
                if (runnable != null) {
                    bm.r(runnable);
                    b5dVar.L = null;
                }
                if (b5dVar.F != 0) {
                    b5dVar.getConnectionsManager().cancelRequest(b5dVar.F, true);
                    b5dVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                b5dVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                b5dVar.E = str4;
                final int i15 = b5dVar.K + 1;
                b5dVar.K = i15;
                b5dVar.M = !TextUtils.isEmpty(trim3) && b5dVar.y == null;
                b5dVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                o61 o61Var = b5dVar.a0;
                if (o61Var != null) {
                    o61Var.setEnabled(b5dVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && b5dVar.y == null && b5dVar.E == null) {
                    b5dVar.k0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: a5d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            b5d b5dVar2 = b5dVar;
                            switch (b4) {
                                case 0:
                                    b5dVar2.h0(i15, trim3);
                                    break;
                                default:
                                    b5dVar2.L = null;
                                    p4a p4aVar = b5dVar2.x;
                                    int i16 = i15;
                                    p4aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new omc(b5dVar2, i16, (byte) 7));
                                    break;
                            }
                        }
                    };
                    b5dVar.L = runnable2;
                    bm.g3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    b5dVar.a.h3.O(true);
                    final String str17 = b5dVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: a5d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                b5d b5dVar2 = b5dVar;
                                switch (b4) {
                                    case 0:
                                        b5dVar2.h0(i15, str17);
                                        break;
                                    default:
                                        b5dVar2.L = null;
                                        p4a p4aVar = b5dVar2.x;
                                        int i16 = i15;
                                        p4aVar.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new omc(b5dVar2, i16, (byte) 7));
                                        break;
                                }
                            }
                        };
                        b5dVar.L = runnable3;
                        bm.g3(runnable3, 300L);
                    }
                }
                b5dVar.q0(true);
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
                qm6 qm6Var = (qm6) obj;
                nm6 nm6Var = qm6Var.y;
                if (qm6Var.x) {
                    qm6Var.removeCallbacks(nm6Var);
                    nm6Var.run();
                    break;
                }
                break;
            case 1:
                on6 on6Var = (on6) obj;
                bn6 bn6Var = on6Var.u0;
                if (on6Var.t0) {
                    on6Var.removeCallbacks(bn6Var);
                    bn6Var.run();
                    break;
                }
                break;
            case 7:
                t78 t78Var = (t78) obj;
                LinkedList linkedList = t78Var.W;
                LinkedList linkedList2 = t78Var.V;
                Drawable drawable = t78Var.a;
                if (drawable instanceof xn7) {
                    xn7 xn7Var = (xn7) drawable;
                    xn7Var.A = null;
                    xn7Var.A();
                    float f = xn7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        xn7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        xn7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            t78Var.a(xn7Var);
                            break;
                        } else {
                            linkedList2.offer(new hy6((Object) this, z, (Object) xn7Var, (byte) 7));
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
                bva bvaVar = (bva) obj;
                bvaVar.s();
                searchListener = bvaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(bvaVar.s);
                    break;
                }
                break;
            case 20:
                f1c f1cVar = (f1c) obj;
                if (!f1cVar.G) {
                    f1cVar.a0(f1cVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 27:
                ((tzc) obj).a(charSequence.toString());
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
