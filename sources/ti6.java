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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ti6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ti6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0873 A[LOOP:4: B:407:0x0808->B:422:0x0873, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0853 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7, types: [mz2] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, oj6, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor] */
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
        mz2 mz2Var;
        boolean z2;
        mz2 mz2Var2;
        String str3;
        ?? r6;
        mz2 mz2Var3;
        mz2 mz2Var4;
        rfc rfcVar;
        String obj;
        int indexOf;
        rfc rfcVar2;
        az9 az9Var;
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
                break;
            case 1:
                qj6 qj6Var = (qj6) this.b;
                HashMap hashMap = qj6Var.I;
                ArrayList arrayList = qj6Var.H;
                oj6 oj6Var = qj6Var.a;
                ?? r5 = qj6Var.b;
                if (!qj6Var.L) {
                    qj6Var.L = true;
                    String h = o98.h(oj6Var.getText().toString(), false);
                    oj6Var.setText(h);
                    if (h.length() == 0) {
                        qj6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        qj6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (h.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = h.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = ye7.f1().getString("phone_code_last_matched_".concat(substring), r13);
                                            mz2Var2 = (mz2) bq1.m(r14, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i2 = 0;
                                                while (i2 < size) {
                                                    Object obj2 = arrayList.get(i2);
                                                    i2++;
                                                    r13 = (mz2) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            mz2Var2 = (mz2) list.get(0);
                                        }
                                        if (mz2Var2 == null) {
                                            String str5 = h.substring(i) + r5.getText().toString();
                                            oj6Var.setText(substring);
                                            str2 = str5;
                                            h = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            r14 = 1;
                                        }
                                    }
                                    mz2Var2 = r13;
                                    if (mz2Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = h.substring(1) + r5.getText().toString();
                                h = h.substring(0, 1);
                                oj6Var.setText(h);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i3 = 0;
                        int i4 = 0;
                        mz2 mz2Var5 = null;
                        while (i4 < size2) {
                            Object obj3 = arrayList.get(i4);
                            i4++;
                            mz2 mz2Var6 = (mz2) obj3;
                            if (mz2Var6.c.startsWith(h)) {
                                int i5 = i3 + 1;
                                if (mz2Var6.c.equals(h)) {
                                    if (mz2Var5 == null || !mz2Var5.c.equals(mz2Var6.c)) {
                                        i3 = i5;
                                    }
                                    mz2Var5 = mz2Var6;
                                } else {
                                    i3 = i5;
                                }
                            }
                        }
                        if (i3 == 1 && mz2Var5 != null && str2 == null) {
                            str2 = h.substring(mz2Var5.c.length()) + r5.getText().toString();
                            h = mz2Var5.c;
                            oj6Var.setText(h);
                        }
                        List list2 = (List) hashMap.get(h);
                        if (list2 == null) {
                            b = 0;
                            mz2Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = ye7.f1().getString("phone_code_last_matched_" + h, null);
                            mz2 mz2Var7 = (mz2) bq1.m(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i6 = 0;
                                while (i6 < size3) {
                                    Object obj4 = arrayList.get(i6);
                                    i6++;
                                    mz2 mz2Var8 = (mz2) obj4;
                                    if (Objects.equals(mz2Var8.d, string2)) {
                                        mz2Var = mz2Var8;
                                        b = 0;
                                    }
                                }
                            }
                            mz2Var = mz2Var7;
                            b = 0;
                        } else {
                            b = 0;
                            mz2Var = (mz2) list2.get(0);
                        }
                        if (mz2Var != null) {
                            qj6Var.K = true;
                            qj6Var.G = mz2Var;
                            qj6Var.u(h, mz2Var);
                            qj6Var.F = b;
                        } else {
                            qj6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            qj6Var.F = (byte) 2;
                        }
                        if (!z) {
                            oj6Var.setSelection(oj6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    qj6Var.L = z2;
                    break;
                }
                break;
            case 2:
                pk pkVar = pk.a;
                d97 d97Var = (d97) this.b;
                EditTextBoldCursor editTextBoldCursor = d97Var.p1;
                d97Var.H0((editable == null || editable.toString().isEmpty()) ? ok.j(0L, pkVar) : ok.i(editable.toString(), pkVar), false, false, true);
                d97Var.o1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 3:
                xn7 xn7Var = (xn7) this.b;
                HashMap hashMap2 = xn7Var.v1;
                ArrayList arrayList2 = xn7Var.u1;
                if (!xn7Var.x1) {
                    xn7Var.x1 = true;
                    String h2 = o98.h(xn7Var.H1.getText().toString(), false);
                    xn7Var.H1.setText(h2);
                    if (h2.length() == 0) {
                        xn7Var.G0(null);
                        xn7Var.J1.setHintText((String) null);
                    } else {
                        if (h2.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = h2.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        mz2Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = ye7.f1().getString("phone_code_last_matched_".concat(substring2), null);
                                        mz2Var4 = (mz2) bq1.m(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i7 = 0;
                                            while (true) {
                                                if (i7 < size4) {
                                                    Object obj5 = arrayList2.get(i7);
                                                    i7++;
                                                    mz2 mz2Var9 = (mz2) obj5;
                                                    if (Objects.equals(mz2Var9.d, string3)) {
                                                        mz2Var4 = mz2Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        mz2Var4 = (mz2) list3.get(0);
                                    }
                                    if (mz2Var4 != null) {
                                        String str6 = h2.substring(i) + xn7Var.J1.getText().toString();
                                        xn7Var.H1.setText(substring2);
                                        str3 = str6;
                                        h2 = substring2;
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
                                str3 = h2.substring(1) + xn7Var.J1.getText().toString();
                                wn7 wn7Var = xn7Var.H1;
                                h2 = h2.substring(0, 1);
                                wn7Var.setText(h2);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        mz2 mz2Var10 = null;
                        int i8 = 0;
                        int i9 = 0;
                        while (i9 < size5) {
                            Object obj6 = arrayList2.get(i9);
                            i9++;
                            mz2 mz2Var11 = (mz2) obj6;
                            if (mz2Var11.c.startsWith(h2)) {
                                i8++;
                                if (mz2Var11.c.equals(h2)) {
                                    mz2Var10 = mz2Var11;
                                }
                            }
                        }
                        if (i8 == 1 && mz2Var10 != null && str3 == null) {
                            str3 = h2.substring(mz2Var10.c.length()) + xn7Var.J1.getText().toString();
                            wn7 wn7Var2 = xn7Var.H1;
                            String str7 = mz2Var10.c;
                            wn7Var2.setText(str7);
                            h2 = str7;
                        }
                        List list4 = (List) hashMap2.get(h2);
                        if (list4 == null) {
                            mz2Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = ye7.f1().getString("phone_code_last_matched_" + h2, null);
                            mz2Var3 = (mz2) bq1.m(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i10 = 0;
                                while (true) {
                                    if (i10 < size6) {
                                        Object obj7 = arrayList2.get(i10);
                                        i10++;
                                        mz2 mz2Var12 = (mz2) obj7;
                                        if (Objects.equals(mz2Var12.d, string4)) {
                                            mz2Var3 = mz2Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            mz2Var3 = (mz2) list4.get(0);
                        }
                        if (mz2Var3 != null) {
                            xn7Var.z1 = true;
                            xn7Var.H0(h2, mz2Var3);
                        } else {
                            xn7Var.G0(null);
                            xn7Var.J1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            wn7 wn7Var3 = xn7Var.H1;
                            wn7Var3.setSelection(wn7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            xn7Var.J1.requestFocus();
                            xn7Var.J1.setText(str3);
                            wn7 wn7Var4 = xn7Var.J1;
                            wn7Var4.setSelection(wn7Var4.length());
                        }
                    }
                    xn7Var.x1 = false;
                    xn7Var.M0();
                    break;
                }
                break;
            case 4:
                qo7 qo7Var = (qo7) this.b;
                if (qo7Var.M) {
                    qo7Var.F0(editable.toString().trim());
                    break;
                }
                break;
            case 5:
                uv7 uv7Var = (uv7) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!uv7Var.w1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r15 = (str.isEmpty() || ".".equals(str)) ? (byte) 1 : (byte) 0;
                    ok i11 = r15 == 0 ? ok.i(str, pk.b) : null;
                    if (r15 == 0) {
                        if (i11 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i11.b;
                        }
                    }
                    uv7Var.E0(j);
                    break;
                }
                break;
            case 6:
                o18 o18Var = (o18) this.b;
                if (o18Var.r.length() == 4 && rha.q == 0) {
                    o18Var.n(false);
                    break;
                }
                break;
            case 7:
                qb8 qb8Var = ((sb8) this.b).t0;
                if (qb8Var != null) {
                    qb8Var.l(editable);
                    break;
                }
                break;
            case 8:
                jj8 jj8Var = (jj8) this.b;
                int length = jj8Var.a.getText().length();
                fn0 fn0Var = jj8Var.I;
                int i12 = jj8Var.y;
                fn0Var.a(length > (i12 * 7) / 10, true);
                jj8Var.J.a(length > i12, true);
                jj8Var.f.l(Integer.toString(i12 - length), false);
                break;
            case 9:
                uy9 uy9Var = (uy9) this.b;
                ImageView imageView = uy9Var.b;
                wc wcVar = uy9Var.d;
                byte b2 = wcVar.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                uy9Var.a(wcVar.getText().toString());
                break;
            case 10:
                break;
            case 11:
                x2a x2aVar = (x2a) this.b;
                pz pzVar = x2aVar.h;
                String obj8 = (pzVar.getText() == null || hm.J3(pzVar.getText(), null).length() == 0) ? null : pzVar.getText().toString();
                x2aVar.G.v(obj8, true, true);
                u3a u3aVar = x2aVar.n;
                if (u3aVar != null) {
                    u3aVar.K1(null);
                    x2aVar.n.L1(TextUtils.isEmpty(obj8), true);
                }
                if (pzVar != null) {
                    pzVar.clearAnimation();
                    pzVar.animate().translationX(0.0f).setInterpolator(r53.h).start();
                }
                x2aVar.b(false);
                break;
            case 12:
                ((k4a) this.b).l2 = editable.toString();
                k4a k4aVar = (k4a) this.b;
                if (!k4aVar.U1) {
                    String str8 = k4aVar.q2;
                    String str9 = k4aVar.l2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((k4a) this.b).b1();
                        k4a k4aVar2 = (k4a) this.b;
                        String str10 = k4aVar2.l2;
                        k4aVar2.p2 = str10 != null && str10.length() > 0;
                    }
                    k4a k4aVar3 = (k4a) this.b;
                    String str11 = k4aVar3.B2;
                    String str12 = k4aVar3.l2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((k4a) this.b).a1();
                        k4a k4aVar4 = (k4a) this.b;
                        String str13 = k4aVar4.l2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(ye7.t1(((k4a) this.b).a).m4.Q.f)) {
                            z3 = true;
                        }
                        k4aVar4.w2 = z3;
                    }
                    i4a i4aVar = ((k4a) this.b).s2;
                    hm.r(i4aVar);
                    hm.d3(i4aVar, 400L);
                    i4a i4aVar2 = ((k4a) this.b).D2;
                    hm.r(i4aVar2);
                    hm.d3(i4aVar2, 400L);
                }
                ((k4a) this.b).j2.O(true);
                break;
            case 13:
                t5a t5aVar = (t5a) this.b;
                if (!t5aVar.h && (rfcVar = t5aVar.n) != null && editable != null) {
                    rfcVar.a(editable.toString());
                    break;
                }
                break;
            case 14:
                z6a z6aVar = (z6a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = z6aVar.m1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                z6aVar.F0(r3 == false ? ok.i(editable.toString(), z6aVar.y1.a) : ok.j(0L, z6aVar.y1.a), false, false, true);
                z6aVar.l1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 15:
                break;
            case 16:
                tcb tcbVar = (tcb) this.b;
                if (!tcbVar.n && (rfcVar2 = tcbVar.r) != null && editable != null) {
                    rfcVar2.a(editable.toString());
                    break;
                }
                break;
            case 17:
                aib aibVar = (aib) this.b;
                yhb yhbVar = aibVar.c;
                if (yhbVar != null && yhbVar.getVisibility() == 0) {
                    aibVar.e();
                    break;
                }
                break;
            case 18:
                tmb tmbVar = (tmb) this.b;
                if (!tmbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    jo joVar = tmbVar.n;
                    if (length2 > 16) {
                        joVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        joVar.setText("");
                    }
                    rfc rfcVar3 = tmbVar.x;
                    if (rfcVar3 != null) {
                        rfcVar3.a(trim);
                    }
                    s67 s67Var = tmbVar.r;
                    if (s67Var != null) {
                        s67Var.M1 = true;
                        tmbVar.d.z3(s67Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 19:
                aub aubVar = (aub) this.b;
                if (!aubVar.I) {
                    if (aubVar.a.length() <= 0) {
                        aubVar.d.setText(aubVar.H);
                        break;
                    } else {
                        String str14 = "https://" + aubVar.getMessagesController().N2 + "/addtheme/" + ((Object) aubVar.a.getText());
                        String a0 = nd6.a0("ThemeHelpLink", null, 2131743802, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) aubVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        aubVar.d.setText(TextUtils.concat(aubVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 20:
                String trim2 = editable.toString().trim();
                y0c y0cVar = (y0c) this.b;
                String str15 = y0cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    y0cVar.n = str;
                } else {
                    y0cVar.n = "";
                }
                if (!str15.equals(str)) {
                    p46 p46Var = new p46(1, null);
                    p46Var.a(y0cVar.n);
                    qd9 qd9Var = y0cVar.w;
                    if (qd9Var != null) {
                        qd9Var.b(p46Var, true);
                        break;
                    }
                }
                break;
            case 21:
                o3c o3cVar = (o3c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                o3cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    o3cVar.M = o3cVar.M.substring(1);
                }
                o3cVar.l(true);
                o3cVar.n();
                break;
            case 22:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                v9c v9cVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    hm.r(v9cVar);
                    v9cVar.run();
                    break;
                }
                break;
            case 23:
                yec yecVar = (yec) this.b;
                String obj9 = yecVar.L.getText().toString();
                zec zecVar = yecVar.M;
                int b3 = zecVar.n1.getAdapter() == null ? 0 : zecVar.n1.getAdapter().b();
                zecVar.H0(obj9);
                if (TextUtils.isEmpty(obj9) && (az9Var = zecVar.n1) != null) {
                    aa9 adapter = az9Var.getAdapter();
                    t99 t99Var = zecVar.p1;
                    if (adapter != t99Var) {
                        az9 az9Var2 = zecVar.n1;
                        az9Var2.X1 = false;
                        az9Var2.Y1 = false;
                        az9Var2.setAdapter(t99Var);
                        az9 az9Var3 = zecVar.n1;
                        az9Var3.X1 = true;
                        az9Var3.Y1 = false;
                        if (b3 == 0) {
                            zecVar.K0(0);
                        }
                    }
                }
                zecVar.u1.setVisibility(0);
                break;
            case 24:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    dfc dfcVar = usersSelectActivity.h;
                    if (dfcVar.n) {
                        dfcVar.n = false;
                        dfcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(nd6.M0(2131747922, null));
                    break;
                } else {
                    dfc dfcVar2 = usersSelectActivity.h;
                    boolean z4 = dfcVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            dfcVar2.n = true;
                            dfcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(nd6.M0(2131747866, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 25:
                wqc wqcVar = (wqc) this.b;
                wqcVar.n = editable.toString();
                oqc oqcVar = wqcVar.L;
                if (oqcVar != null) {
                    oqcVar.invalidate();
                    break;
                }
                break;
            case 26:
                break;
            case 27:
                ((jxc) this.b).C0();
                break;
            case 28:
                final rxc rxcVar = (rxc) this.b;
                ArrayList arrayList3 = rxcVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = rxcVar.L;
                if (runnable != null) {
                    hm.r(runnable);
                    rxcVar.L = null;
                }
                if (rxcVar.F != 0) {
                    rxcVar.getConnectionsManager().cancelRequest(rxcVar.F, true);
                    rxcVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                rxcVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                rxcVar.E = str4;
                final int i13 = rxcVar.K + 1;
                rxcVar.K = i13;
                rxcVar.M = !TextUtils.isEmpty(trim3) && rxcVar.y == null;
                rxcVar.x.g(null, true, false, false, false, 0L, false, 0, i13);
                c61 c61Var = rxcVar.a0;
                if (c61Var != null) {
                    c61Var.setEnabled(rxcVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && rxcVar.y == null && rxcVar.E == null) {
                    rxcVar.j0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: qxc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            rxc rxcVar2 = rxcVar;
                            switch (b4) {
                                case 0:
                                    rxcVar2.g0(i13, trim3);
                                    break;
                                default:
                                    rxcVar2.L = null;
                                    ky9 ky9Var = rxcVar2.x;
                                    int i14 = i13;
                                    ky9Var.h(trim3, true, false, false, false, false, 0L, false, 0, i14, 0L, new fwc(rxcVar2, i14, (byte) 1));
                                    break;
                            }
                        }
                    };
                    rxcVar.L = runnable2;
                    hm.d3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    rxcVar.a.g3.O(true);
                    final String str17 = rxcVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: qxc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                rxc rxcVar2 = rxcVar;
                                switch (b4) {
                                    case 0:
                                        rxcVar2.g0(i13, str17);
                                        break;
                                    default:
                                        rxcVar2.L = null;
                                        ky9 ky9Var = rxcVar2.x;
                                        int i14 = i13;
                                        ky9Var.h(str17, true, false, false, false, false, 0L, false, 0, i14, 0L, new fwc(rxcVar2, i14, (byte) 1));
                                        break;
                                }
                            }
                        };
                        rxcVar.L = runnable3;
                        hm.d3(runnable3, 300L);
                    }
                }
                rxcVar.p0(true);
                break;
            default:
                eyc eycVar = (eyc) this.b;
                if (eycVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && eycVar.b()) {
                    eycVar.setError(false);
                }
                eycVar.e();
                eycVar.d();
                if (eycVar.a.hasFocus()) {
                    eycVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = eycVar.f;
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
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vi6 vi6Var = (vi6) obj;
                hi6 hi6Var = vi6Var.u0;
                if (vi6Var.t0) {
                    vi6Var.removeCallbacks(hi6Var);
                    hi6Var.run();
                    break;
                }
                break;
            case 6:
                o18 o18Var = (o18) obj;
                LinkedList linkedList = o18Var.W;
                LinkedList linkedList2 = o18Var.V;
                Drawable drawable = o18Var.a;
                if (drawable instanceof lj7) {
                    lj7 lj7Var = (lj7) drawable;
                    lj7Var.C = null;
                    lj7Var.x();
                    float f = lj7Var.h;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        lj7Var.v(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        lj7Var.w();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            o18Var.a(lj7Var);
                            break;
                        } else {
                            linkedList2.offer(new tt6((Object) this, z, (Object) lj7Var, (byte) 7));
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
        n7 searchListener;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 10:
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
            case 15:
                eoa eoaVar = (eoa) obj;
                eoaVar.n();
                searchListener = eoaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(eoaVar.s);
                    break;
                }
                break;
            case 19:
                aub aubVar = (aub) obj;
                if (!aubVar.G) {
                    aubVar.Z(aubVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 26:
                ((jsc) obj).a(charSequence.toString());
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
