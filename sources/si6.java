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
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class si6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ si6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v22, types: [py2] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor, ri6] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r9v16, types: [py2] */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String str;
        boolean z;
        String str2;
        byte b;
        py2 py2Var;
        boolean z2;
        ?? r7;
        String str3;
        py2 py2Var2;
        py2 py2Var3;
        gfc gfcVar;
        String obj;
        int indexOf;
        gfc gfcVar2;
        ry9 ry9Var;
        long j = 0;
        byte b2 = 3;
        str = "";
        String str4 = null;
        r15 = null;
        r15 = null;
        r15 = null;
        String str5 = null;
        r4 = false;
        r4 = false;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                ui6 ui6Var = (ui6) this.b;
                HashMap hashMap = ui6Var.I;
                ArrayList arrayList = ui6Var.H;
                ri6 ri6Var = ui6Var.a;
                ?? r6 = ui6Var.b;
                if (!ui6Var.L) {
                    ui6Var.L = true;
                    String h = d98.h(ri6Var.getText().toString(), false);
                    ri6Var.setText(h);
                    if (h.length() == 0) {
                        ui6Var.setCountryButtonText(null);
                        r6.setHintText(null);
                        ui6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        int i = 4;
                        if (h.length() > 4) {
                            while (true) {
                                if (i >= r9) {
                                    String substring = h.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r9) {
                                            String string = ce7.e1().getString("phone_code_last_matched_".concat(substring), str4);
                                            ?? r11 = (py2) dp1.m(r9, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < size) {
                                                        Object obj2 = arrayList.get(i2);
                                                        i2++;
                                                        py2 py2Var4 = (py2) obj2;
                                                        if (Objects.equals(py2Var4.d, string)) {
                                                            r11 = py2Var4;
                                                        }
                                                    }
                                                }
                                            }
                                            str4 = r11;
                                        } else {
                                            str4 = (py2) list.get(0);
                                        }
                                    }
                                    if (str4 != null) {
                                        String str6 = h.substring(i) + r6.getText().toString();
                                        ri6Var.setText(substring);
                                        str2 = str6;
                                        h = substring;
                                        z = true;
                                    } else {
                                        i--;
                                        r9 = 1;
                                        str4 = null;
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = h.substring(1) + r6.getText().toString();
                                h = h.substring(0, 1);
                                ri6Var.setText(h);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i3 = 0;
                        int i4 = 0;
                        py2 py2Var5 = null;
                        while (i4 < size2) {
                            Object obj3 = arrayList.get(i4);
                            i4++;
                            py2 py2Var6 = (py2) obj3;
                            if (py2Var6.c.startsWith(h)) {
                                int i5 = i3 + 1;
                                if (py2Var6.c.equals(h)) {
                                    if (py2Var5 == null || !py2Var5.c.equals(py2Var6.c)) {
                                        i3 = i5;
                                    }
                                    py2Var5 = py2Var6;
                                } else {
                                    i3 = i5;
                                }
                            }
                        }
                        if (i3 == 1 && py2Var5 != null && str2 == null) {
                            str2 = h.substring(py2Var5.c.length()) + r6.getText().toString();
                            h = py2Var5.c;
                            ri6Var.setText(h);
                        }
                        List list2 = (List) hashMap.get(h);
                        if (list2 == null) {
                            b = 0;
                            py2Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = ce7.e1().getString("phone_code_last_matched_" + h, null);
                            py2 py2Var7 = (py2) dp1.m(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i6 = 0;
                                while (i6 < size3) {
                                    Object obj4 = arrayList.get(i6);
                                    i6++;
                                    py2Var = (py2) obj4;
                                    if (Objects.equals(py2Var.d, string2)) {
                                        b = 0;
                                    }
                                }
                            }
                            py2Var = py2Var7;
                            b = 0;
                        } else {
                            b = 0;
                            py2Var = (py2) list2.get(0);
                        }
                        if (py2Var != null) {
                            ui6Var.K = true;
                            ui6Var.G = py2Var;
                            ui6Var.u(h, py2Var);
                            ui6Var.F = b;
                        } else {
                            ui6Var.setCountryButtonText(null);
                            r6.setHintText(null);
                            ui6Var.F = (byte) 2;
                        }
                        if (!z) {
                            ri6Var.setSelection(ri6Var.getText().length());
                        }
                        if (str2 != null) {
                            r6.requestFocus();
                            r6.setText(str2);
                            r6.setSelection(r6.length());
                        }
                        z2 = false;
                    }
                    ui6Var.L = z2;
                    break;
                }
                break;
            case 1:
                oj ojVar = oj.a;
                h87 h87Var = (h87) this.b;
                EditTextBoldCursor editTextBoldCursor = h87Var.p1;
                h87Var.H0((editable == null || editable.toString().isEmpty()) ? nj.j(0L, ojVar) : nj.i(editable.toString(), ojVar), false, false, true);
                h87Var.o1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 2:
                cn7 cn7Var = (cn7) this.b;
                HashMap hashMap2 = cn7Var.v1;
                ArrayList arrayList2 = cn7Var.u1;
                if (!cn7Var.x1) {
                    cn7Var.x1 = true;
                    String h2 = d98.h(cn7Var.H1.getText().toString(), false);
                    cn7Var.H1.setText(h2);
                    if (h2.length() == 0) {
                        cn7Var.G0(null);
                        cn7Var.J1.setHintText((String) null);
                    } else {
                        if (h2.length() > 4) {
                            int i7 = 4;
                            while (true) {
                                if (i7 >= 1) {
                                    String substring2 = h2.substring(0, i7);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        py2Var3 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = ce7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        py2Var3 = (py2) dp1.m(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i8 = 0;
                                            while (true) {
                                                if (i8 < size4) {
                                                    Object obj5 = arrayList2.get(i8);
                                                    i8++;
                                                    py2 py2Var8 = (py2) obj5;
                                                    if (Objects.equals(py2Var8.d, string3)) {
                                                        py2Var3 = py2Var8;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        py2Var3 = (py2) list3.get(0);
                                    }
                                    if (py2Var3 != null) {
                                        String str7 = h2.substring(i7) + cn7Var.J1.getText().toString();
                                        cn7Var.H1.setText(substring2);
                                        str3 = str7;
                                        h2 = substring2;
                                        r7 = true;
                                    } else {
                                        i7--;
                                    }
                                } else {
                                    r7 = false;
                                    str3 = null;
                                }
                            }
                            if (r7 == false) {
                                str3 = h2.substring(1) + cn7Var.J1.getText().toString();
                                bn7 bn7Var = cn7Var.H1;
                                h2 = h2.substring(0, 1);
                                bn7Var.setText(h2);
                            }
                        } else {
                            r7 = false;
                            str3 = null;
                        }
                        int size5 = arrayList2.size();
                        int i9 = 0;
                        int i10 = 0;
                        py2 py2Var9 = null;
                        while (i10 < size5) {
                            Object obj6 = arrayList2.get(i10);
                            i10++;
                            py2 py2Var10 = (py2) obj6;
                            if (py2Var10.c.startsWith(h2)) {
                                i9++;
                                if (py2Var10.c.equals(h2)) {
                                    py2Var9 = py2Var10;
                                }
                            }
                        }
                        if (i9 == 1 && py2Var9 != null && str3 == null) {
                            str3 = h2.substring(py2Var9.c.length()) + cn7Var.J1.getText().toString();
                            bn7 bn7Var2 = cn7Var.H1;
                            String str8 = py2Var9.c;
                            bn7Var2.setText(str8);
                            h2 = str8;
                        }
                        List list4 = (List) hashMap2.get(h2);
                        if (list4 == null) {
                            py2Var2 = null;
                        } else if (list4.size() > 1) {
                            String string4 = ce7.e1().getString("phone_code_last_matched_" + h2, null);
                            py2Var2 = (py2) dp1.m(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i11 = 0;
                                while (true) {
                                    if (i11 < size6) {
                                        Object obj7 = arrayList2.get(i11);
                                        i11++;
                                        py2 py2Var11 = (py2) obj7;
                                        if (Objects.equals(py2Var11.d, string4)) {
                                            py2Var2 = py2Var11;
                                        }
                                    }
                                }
                            }
                        } else {
                            py2Var2 = (py2) list4.get(0);
                        }
                        if (py2Var2 != null) {
                            cn7Var.z1 = true;
                            cn7Var.H0(h2, py2Var2);
                        } else {
                            cn7Var.G0(null);
                            cn7Var.J1.setHintText((String) null);
                        }
                        if (r7 == false) {
                            bn7 bn7Var3 = cn7Var.H1;
                            bn7Var3.setSelection(bn7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            cn7Var.J1.requestFocus();
                            cn7Var.J1.setText(str3);
                            bn7 bn7Var4 = cn7Var.J1;
                            bn7Var4.setSelection(bn7Var4.length());
                        }
                    }
                    cn7Var.x1 = false;
                    cn7Var.M0();
                    break;
                }
                break;
            case 3:
                zn7 zn7Var = (zn7) this.b;
                if (zn7Var.M) {
                    zn7Var.K0(editable.toString().trim());
                    break;
                }
                break;
            case 4:
                lv7 lv7Var = (lv7) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!lv7Var.w1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r4 = (str.isEmpty() || ".".equals(str)) ? (byte) 1 : (byte) 0;
                    nj i12 = r4 == 0 ? nj.i(str, oj.b) : null;
                    if (r4 == 0) {
                        if (i12 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i12.b;
                        }
                    }
                    lv7Var.E0(j);
                    break;
                }
                break;
            case 5:
                e18 e18Var = (e18) this.b;
                if (e18Var.r.length() == 4 && kha.q == 0) {
                    e18Var.n(false);
                    break;
                }
                break;
            case 6:
                hb8 hb8Var = ((jb8) this.b).t0;
                if (hb8Var != null) {
                    hb8Var.l(editable);
                    break;
                }
                break;
            case 7:
                zi8 zi8Var = (zi8) this.b;
                int length = zi8Var.a.getText().length();
                fm0 fm0Var = zi8Var.I;
                int i13 = zi8Var.y;
                fm0Var.a(length > (i13 * 7) / 10, true);
                zi8Var.J.a(length > i13, true);
                zi8Var.f.l(Integer.toString(i13 - length), false);
                break;
            case 8:
                my9 my9Var = (my9) this.b;
                ImageView imageView = my9Var.b;
                xs0 xs0Var = my9Var.d;
                byte b3 = xs0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b3 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b3 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b3 != 0 ? 1.0f : 0.1f).scaleY(b3 == 0 ? 0.1f : 1.0f).start();
                }
                my9Var.a(xs0Var.getText().toString());
                break;
            case 9:
                break;
            case 10:
                p2a p2aVar = (p2a) this.b;
                py pyVar = p2aVar.h;
                String obj8 = (pyVar.getText() == null || gl.K3(pyVar.getText(), null).length() == 0) ? null : pyVar.getText().toString();
                p2aVar.G.v(obj8, true, true);
                m3a m3aVar = p2aVar.n;
                if (m3aVar != null) {
                    m3aVar.L1(null);
                    p2aVar.n.M1(TextUtils.isEmpty(obj8), true);
                }
                if (pyVar != null) {
                    pyVar.clearAnimation();
                    pyVar.animate().translationX(0.0f).setInterpolator(t43.h).start();
                }
                p2aVar.b(false);
                break;
            case 11:
                ((c4a) this.b).l2 = editable.toString();
                c4a c4aVar = (c4a) this.b;
                if (!c4aVar.U1) {
                    String str9 = c4aVar.q2;
                    String str10 = c4aVar.l2;
                    if (str10 == null) {
                        str10 = "";
                    }
                    if (!TextUtils.equals(str9, str10)) {
                        ((c4a) this.b).b1();
                        c4a c4aVar2 = (c4a) this.b;
                        String str11 = c4aVar2.l2;
                        c4aVar2.p2 = str11 != null && str11.length() > 0;
                    }
                    c4a c4aVar3 = (c4a) this.b;
                    String str12 = c4aVar3.B2;
                    String str13 = c4aVar3.l2;
                    if (!TextUtils.equals(str12, str13 != null ? str13 : "")) {
                        ((c4a) this.b).a1();
                        c4a c4aVar4 = (c4a) this.b;
                        String str14 = c4aVar4.l2;
                        if (str14 != null && str14.length() > 3 && !TextUtils.isEmpty(ce7.s1(((c4a) this.b).a).l4.Q.f)) {
                            z3 = true;
                        }
                        c4aVar4.w2 = z3;
                    }
                    a4a a4aVar = ((c4a) this.b).s2;
                    gl.r(a4aVar);
                    gl.e3(a4aVar, 400L);
                    a4a a4aVar2 = ((c4a) this.b).D2;
                    gl.r(a4aVar2);
                    gl.e3(a4aVar2, 400L);
                }
                ((c4a) this.b).j2.O(true);
                break;
            case 12:
                m5a m5aVar = (m5a) this.b;
                if (!m5aVar.h && (gfcVar = m5aVar.n) != null && editable != null) {
                    gfcVar.a(editable.toString());
                    break;
                }
                break;
            case 13:
                s6a s6aVar = (s6a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = s6aVar.m1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                s6aVar.F0(r3 == false ? nj.i(editable.toString(), s6aVar.y1.a) : nj.j(0L, s6aVar.y1.a), false, false, true);
                s6aVar.l1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 14:
                break;
            case 15:
                lcb lcbVar = (lcb) this.b;
                if (!lcbVar.n && (gfcVar2 = lcbVar.r) != null && editable != null) {
                    gfcVar2.a(editable.toString());
                    break;
                }
                break;
            case 16:
                qhb qhbVar = (qhb) this.b;
                ohb ohbVar = qhbVar.c;
                if (ohbVar != null && ohbVar.getVisibility() == 0) {
                    qhbVar.e();
                    break;
                }
                break;
            case 17:
                hmb hmbVar = (hmb) this.b;
                if (!hmbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    hn hnVar = hmbVar.n;
                    if (length2 > 16) {
                        hnVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        hnVar.setText("");
                    }
                    gfc gfcVar3 = hmbVar.x;
                    if (gfcVar3 != null) {
                        gfcVar3.a(trim);
                    }
                    y57 y57Var = hmbVar.r;
                    if (y57Var != null) {
                        y57Var.M1 = true;
                        hmbVar.d.z3(y57Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 18:
                ntb ntbVar = (ntb) this.b;
                if (!ntbVar.I) {
                    if (ntbVar.a.length() <= 0) {
                        ntbVar.d.setText(ntbVar.H);
                        break;
                    } else {
                        String str15 = "https://" + ntbVar.getMessagesController().N2 + "/addtheme/" + ((Object) ntbVar.a.getText());
                        String a0 = sc6.a0("ThemeHelpLink", null, 2131743826, str15);
                        int indexOf3 = a0.indexOf(str15);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str15, (e) ntbVar), indexOf3, str15.length() + indexOf3, 33);
                        }
                        ntbVar.d.setText(TextUtils.concat(ntbVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 19:
                String trim2 = editable.toString().trim();
                n0c n0cVar = (n0c) this.b;
                String str16 = n0cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    n0cVar.n = str;
                } else {
                    n0cVar.n = "";
                }
                if (!str16.equals(str)) {
                    u36 u36Var = new u36(1, null);
                    u36Var.a(n0cVar.n);
                    gd9 gd9Var = n0cVar.w;
                    if (gd9Var != null) {
                        gd9Var.b(u36Var, true);
                        break;
                    }
                }
                break;
            case 20:
                e3c e3cVar = (e3c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                e3cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    e3cVar.M = e3cVar.M.substring(1);
                }
                e3cVar.l(true);
                e3cVar.n();
                break;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                k9c k9cVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    gl.r(k9cVar);
                    k9cVar.run();
                    break;
                }
                break;
            case 22:
                nec necVar = (nec) this.b;
                String obj9 = necVar.L.getText().toString();
                oec oecVar = necVar.M;
                int b4 = oecVar.n1.getAdapter() == null ? 0 : oecVar.n1.getAdapter().b();
                oecVar.H0(obj9);
                if (TextUtils.isEmpty(obj9) && (ry9Var = oecVar.n1) != null) {
                    r99 adapter = ry9Var.getAdapter();
                    k99 k99Var = oecVar.p1;
                    if (adapter != k99Var) {
                        ry9 ry9Var2 = oecVar.n1;
                        ry9Var2.X1 = false;
                        ry9Var2.Y1 = false;
                        ry9Var2.setAdapter(k99Var);
                        ry9 ry9Var3 = oecVar.n1;
                        ry9Var3.X1 = true;
                        ry9Var3.Y1 = false;
                        if (b4 == 0) {
                            oecVar.K0(0);
                        }
                    }
                }
                oecVar.u1.setVisibility(0);
                break;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    sec secVar = usersSelectActivity.h;
                    if (secVar.n) {
                        secVar.n = false;
                        secVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(sc6.M0(2131747946, null));
                    break;
                } else {
                    sec secVar2 = usersSelectActivity.h;
                    boolean z4 = secVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            secVar2.n = true;
                            secVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(sc6.M0(2131747890, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 24:
                mqc mqcVar = (mqc) this.b;
                mqcVar.n = editable.toString();
                eqc eqcVar = mqcVar.L;
                if (eqcVar != null) {
                    eqcVar.invalidate();
                    break;
                }
                break;
            case 25:
                break;
            case 26:
                ((zwc) this.b).B0();
                break;
            case 27:
                final hxc hxcVar = (hxc) this.b;
                ArrayList arrayList3 = hxcVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = hxcVar.L;
                if (runnable != null) {
                    gl.r(runnable);
                    hxcVar.L = null;
                }
                if (hxcVar.F != 0) {
                    hxcVar.getConnectionsManager().cancelRequest(hxcVar.F, true);
                    hxcVar.F = 0;
                }
                String str17 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                hxcVar.y = str17;
                if (str17 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str5 = lowerCase2;
                    }
                }
                hxcVar.E = str5;
                final int i14 = hxcVar.K + 1;
                hxcVar.K = i14;
                hxcVar.M = !TextUtils.isEmpty(trim3) && hxcVar.y == null;
                hxcVar.x.g(null, true, false, false, false, 0L, false, 0, i14);
                d51 d51Var = hxcVar.a0;
                if (d51Var != null) {
                    d51Var.setEnabled(hxcVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && hxcVar.y == null && hxcVar.E == null) {
                    hxcVar.h0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: gxc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = r4;
                            hxc hxcVar2 = hxcVar;
                            switch (b5) {
                                case 0:
                                    hxcVar2.e0(i14, trim3);
                                    break;
                                default:
                                    hxcVar2.L = null;
                                    cy9 cy9Var = hxcVar2.x;
                                    int i15 = i14;
                                    cy9Var.h(trim3, true, false, false, false, false, 0L, false, 0, i15, 0L, new puc(hxcVar2, i15, (byte) 2));
                                    break;
                            }
                        }
                    };
                    hxcVar.L = runnable2;
                    gl.e3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    hxcVar.a.g3.O(true);
                    final String str18 = hxcVar.E;
                    if (str18 != null) {
                        Runnable runnable3 = new Runnable() { // from class: gxc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = r4;
                                hxc hxcVar2 = hxcVar;
                                switch (b5) {
                                    case 0:
                                        hxcVar2.e0(i14, str18);
                                        break;
                                    default:
                                        hxcVar2.L = null;
                                        cy9 cy9Var = hxcVar2.x;
                                        int i15 = i14;
                                        cy9Var.h(str18, true, false, false, false, false, 0L, false, 0, i15, 0L, new puc(hxcVar2, i15, (byte) 2));
                                        break;
                                }
                            }
                        };
                        hxcVar.L = runnable3;
                        gl.e3(runnable3, 300L);
                    }
                }
                hxcVar.n0(true);
                break;
            case 28:
                uxc uxcVar = (uxc) this.b;
                if (uxcVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && uxcVar.b()) {
                    uxcVar.setError(false);
                }
                uxcVar.e();
                uxcVar.d();
                if (uxcVar.a.hasFocus()) {
                    uxcVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = uxcVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    break;
                }
                break;
            default:
                wt wtVar = (wt) this.b;
                gl.Q3(wtVar.K, editable.length() > 0 && wtVar.U, true);
                String obj10 = editable.toString();
                o oVar = wtVar.C0;
                String lowerCase3 = obj10.toLowerCase();
                ig7 ig7Var = oVar.X0;
                if (ig7Var != null) {
                    gl.r(ig7Var);
                    oVar.X0 = null;
                }
                byte b5 = 7;
                if (!TextUtils.isEmpty(lowerCase3)) {
                    int i15 = oVar.Y0 + 1;
                    oVar.Y0 = i15;
                    if (!oVar.v0[0].e()) {
                        ig7 ig7Var2 = new ig7(oVar, lowerCase3, i15, b2);
                        oVar.X0 = ig7Var2;
                        gl.e3(ig7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.v0[0].getWebView() != null) {
                            nv0 webView = oVar.v0[0].getWebView();
                            webView.J = new xs(oVar, b5);
                            webView.findAllAsync(lowerCase3);
                            oVar.f0();
                            break;
                        }
                    }
                } else {
                    oVar.F.clear();
                    oVar.G = lowerCase3;
                    oVar.v0[0].c.E.clear();
                    oVar.b0(false);
                    boolean e = oVar.v0[0].e();
                    m[] mVarArr = oVar.v0;
                    if (!e) {
                        mVarArr[0].b.k1();
                        oVar.U(0);
                    } else if (mVarArr[0].getWebView() != null) {
                        nv0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new xs(oVar, b5);
                        webView2.findAllAsync("");
                        oVar.f0();
                    }
                    oVar.Y0 = -1;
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
                e18 e18Var = (e18) this.b;
                LinkedList linkedList = e18Var.W;
                LinkedList linkedList2 = e18Var.V;
                Drawable drawable = e18Var.a;
                if (drawable instanceof pi7) {
                    pi7 pi7Var = (pi7) drawable;
                    pi7Var.C = null;
                    pi7Var.x();
                    float f = pi7Var.h;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        pi7Var.v(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        pi7Var.w();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            e18Var.a(pi7Var);
                            break;
                        } else {
                            linkedList2.offer(new zs6((Object) this, z, (Object) pi7Var, (byte) 7));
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
                vna vnaVar = (vna) obj;
                vnaVar.m();
                searchListener = vnaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(vnaVar.s);
                    break;
                }
                break;
            case 18:
                ntb ntbVar = (ntb) obj;
                if (!ntbVar.G) {
                    ntbVar.X(ntbVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 25:
                ((zrc) obj).a(charSequence.toString());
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
