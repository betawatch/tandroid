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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sl6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sl6(Object obj, byte b) {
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
    /* JADX WARN: Type inference failed for: r13v7, types: [n03] */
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
        n03 n03Var;
        boolean z2;
        n03 n03Var2;
        String str3;
        ?? r6;
        n03 n03Var3;
        n03 n03Var4;
        glc glcVar;
        String obj;
        int indexOf;
        glc glcVar2;
        t3a t3aVar;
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
                    String i2 = ze8.i(kn6Var.getText().toString(), false);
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
                                            String string = xi7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            n03Var2 = (n03) nq1.o(r14, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj2 = arrayList.get(i3);
                                                    i3++;
                                                    r13 = (n03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            n03Var2 = (n03) list.get(0);
                                        }
                                        if (n03Var2 == null) {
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
                                    n03Var2 = r13;
                                    if (n03Var2 == null) {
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
                        n03 n03Var5 = null;
                        while (i5 < size2) {
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            n03 n03Var6 = (n03) obj3;
                            if (n03Var6.c.startsWith(i2)) {
                                int i6 = i4 + 1;
                                if (n03Var6.c.equals(i2)) {
                                    if (n03Var5 == null || !n03Var5.c.equals(n03Var6.c)) {
                                        i4 = i6;
                                    }
                                    n03Var5 = n03Var6;
                                } else {
                                    i4 = i6;
                                }
                            }
                        }
                        if (i4 == 1 && n03Var5 != null && str2 == null) {
                            str2 = i2.substring(n03Var5.c.length()) + r5.getText().toString();
                            i2 = n03Var5.c;
                            kn6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            n03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = xi7.e1().getString("phone_code_last_matched_" + i2, null);
                            n03 n03Var7 = (n03) nq1.o(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj4 = arrayList.get(i7);
                                    i7++;
                                    n03 n03Var8 = (n03) obj4;
                                    if (Objects.equals(n03Var8.d, string2)) {
                                        n03Var = n03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            n03Var = n03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            n03Var = (n03) list2.get(0);
                        }
                        if (n03Var != null) {
                            mn6Var.K = true;
                            mn6Var.G = n03Var;
                            mn6Var.u(i2, n03Var);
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
                jk jkVar = jk.a;
                ad7 ad7Var = (ad7) this.b;
                EditTextBoldCursor editTextBoldCursor = ad7Var.l1;
                ad7Var.B0((editable == null || editable.toString().isEmpty()) ? ik.j(0L, jkVar) : ik.i(editable.toString(), jkVar), false, false, true);
                ad7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 4:
                sr7 sr7Var = (sr7) this.b;
                HashMap hashMap2 = sr7Var.r1;
                ArrayList arrayList2 = sr7Var.q1;
                if (!sr7Var.t1) {
                    sr7Var.t1 = true;
                    String i8 = ze8.i(sr7Var.D1.getText().toString(), false);
                    sr7Var.D1.setText(i8);
                    if (i8.length() == 0) {
                        sr7Var.A0(null);
                        sr7Var.F1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        n03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = xi7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        n03Var4 = (n03) nq1.o(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    n03 n03Var9 = (n03) obj5;
                                                    if (Objects.equals(n03Var9.d, string3)) {
                                                        n03Var4 = n03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        n03Var4 = (n03) list3.get(0);
                                    }
                                    if (n03Var4 != null) {
                                        String str6 = i8.substring(i) + sr7Var.F1.getText().toString();
                                        sr7Var.D1.setText(substring2);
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
                                str3 = i8.substring(1) + sr7Var.F1.getText().toString();
                                rr7 rr7Var = sr7Var.D1;
                                i8 = i8.substring(0, 1);
                                rr7Var.setText(i8);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        n03 n03Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            n03 n03Var11 = (n03) obj6;
                            if (n03Var11.c.startsWith(i8)) {
                                i10++;
                                if (n03Var11.c.equals(i8)) {
                                    n03Var10 = n03Var11;
                                }
                            }
                        }
                        if (i10 == 1 && n03Var10 != null && str3 == null) {
                            str3 = i8.substring(n03Var10.c.length()) + sr7Var.F1.getText().toString();
                            rr7 rr7Var2 = sr7Var.D1;
                            String str7 = n03Var10.c;
                            rr7Var2.setText(str7);
                            i8 = str7;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            n03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = xi7.e1().getString("phone_code_last_matched_" + i8, null);
                            n03Var3 = (n03) nq1.o(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        n03 n03Var12 = (n03) obj7;
                                        if (Objects.equals(n03Var12.d, string4)) {
                                            n03Var3 = n03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            n03Var3 = (n03) list4.get(0);
                        }
                        if (n03Var3 != null) {
                            sr7Var.v1 = true;
                            sr7Var.B0(i8, n03Var3);
                        } else {
                            sr7Var.A0(null);
                            sr7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            rr7 rr7Var3 = sr7Var.D1;
                            rr7Var3.setSelection(rr7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            sr7Var.F1.requestFocus();
                            sr7Var.F1.setText(str3);
                            rr7 rr7Var4 = sr7Var.F1;
                            rr7Var4.setSelection(rr7Var4.length());
                        }
                    }
                    sr7Var.t1 = false;
                    sr7Var.G0();
                    break;
                }
                break;
            case 5:
                zs7 zs7Var = (zs7) this.b;
                if (zs7Var.N) {
                    zs7Var.L1(editable.toString().trim());
                    break;
                }
                break;
            case 6:
                h18 h18Var = (h18) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!h18Var.s1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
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
                    h18Var.y0(j);
                    break;
                }
                break;
            case 7:
                b78 b78Var = (b78) this.b;
                if (b78Var.r.length() == 4 && bna.q == 0) {
                    b78Var.n(false);
                    break;
                }
                break;
            case 8:
                ch8 ch8Var = ((eh8) this.b).t0;
                if (ch8Var != null) {
                    ch8Var.k(editable);
                    break;
                }
                break;
            case 9:
                yo8 yo8Var = (yo8) this.b;
                int length = yo8Var.a.getText().length();
                nn0 nn0Var = yo8Var.I;
                int i14 = yo8Var.y;
                nn0Var.a(length > (i14 * 7) / 10, true);
                yo8Var.J.a(length > i14, true);
                yo8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 10:
                a4a a4aVar = (a4a) this.b;
                ImageView imageView = a4aVar.b;
                gu0 gu0Var = a4aVar.d;
                byte b2 = gu0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                a4aVar.a(gu0Var.getText().toString());
                break;
            case 11:
                break;
            case 12:
                c8a c8aVar = (c8a) this.b;
                a00 a00Var = c8aVar.h;
                String obj8 = (a00Var.getText() == null || bm.M3(a00Var.getText(), null).length() == 0) ? null : a00Var.getText().toString();
                c8aVar.G.v(obj8, true, true);
                a9a a9aVar = c8aVar.n;
                if (a9aVar != null) {
                    a9aVar.P1(null);
                    c8aVar.n.Q1(TextUtils.isEmpty(obj8), true);
                }
                if (a00Var != null) {
                    a00Var.clearAnimation();
                    a00Var.animate().translationX(0.0f).setInterpolator(t63.h).start();
                }
                c8aVar.b(false);
                break;
            case 13:
                ((q9a) this.b).h2 = editable.toString();
                q9a q9aVar = (q9a) this.b;
                if (!q9aVar.Q1) {
                    String str8 = q9aVar.m2;
                    String str9 = q9aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((q9a) this.b).V0();
                        q9a q9aVar2 = (q9a) this.b;
                        String str10 = q9aVar2.h2;
                        q9aVar2.l2 = str10 != null && str10.length() > 0;
                    }
                    q9a q9aVar3 = (q9a) this.b;
                    String str11 = q9aVar3.x2;
                    String str12 = q9aVar3.h2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((q9a) this.b).U0();
                        q9a q9aVar4 = (q9a) this.b;
                        String str13 = q9aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(xi7.s1(((q9a) this.b).a).n4.S.f)) {
                            z3 = true;
                        }
                        q9aVar4.s2 = z3;
                    }
                    o9a o9aVar = ((q9a) this.b).o2;
                    bm.r(o9aVar);
                    bm.g3(o9aVar, 400L);
                    o9a o9aVar2 = ((q9a) this.b).z2;
                    bm.r(o9aVar2);
                    bm.g3(o9aVar2, 400L);
                }
                ((q9a) this.b).f2.O(true);
                break;
            case 14:
                zaa zaaVar = (zaa) this.b;
                if (!zaaVar.h && (glcVar = zaaVar.n) != null && editable != null) {
                    glcVar.a(editable.toString());
                    break;
                }
                break;
            case 15:
                fca fcaVar = (fca) this.b;
                EditTextBoldCursor editTextBoldCursor2 = fcaVar.i1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                fcaVar.z0(r3 == false ? ik.i(editable.toString(), fcaVar.u1.a) : ik.j(0L, fcaVar.u1.a), false, false, true);
                fcaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 16:
                break;
            case 17:
                hib hibVar = (hib) this.b;
                if (!hibVar.n && (glcVar2 = hibVar.r) != null && editable != null) {
                    glcVar2.a(editable.toString());
                    break;
                }
                break;
            case 18:
                nnb nnbVar = (nnb) this.b;
                lnb lnbVar = nnbVar.c;
                if (lnbVar != null && lnbVar.getVisibility() == 0) {
                    nnbVar.e();
                    break;
                }
                break;
            case 19:
                esb esbVar = (esb) this.b;
                if (!esbVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    io ioVar = esbVar.h;
                    if (length2 > 16) {
                        ioVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        ioVar.setText("");
                    }
                    glc glcVar3 = esbVar.w;
                    if (glcVar3 != null) {
                        glcVar3.a(trim);
                    }
                    pa7 pa7Var = esbVar.n;
                    if (pa7Var != null) {
                        pa7Var.M1 = true;
                        esbVar.c.w3(pa7Var, null, false, false, false, false);
                        break;
                    }
                }
                break;
            case 20:
                mzb mzbVar = (mzb) this.b;
                if (!mzbVar.I) {
                    if (mzbVar.a.length() <= 0) {
                        mzbVar.d.setText(mzbVar.H);
                        break;
                    } else {
                        String str14 = "https://" + mzbVar.getMessagesController().P2 + "/addtheme/" + ((Object) mzbVar.a.getText());
                        String a0 = kh6.a0("ThemeHelpLink", null, 2131743767, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) mzbVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        mzbVar.d.setText(TextUtils.concat(mzbVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 21:
                String trim2 = editable.toString().trim();
                l6c l6cVar = (l6c) this.b;
                String str15 = l6cVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    l6cVar.n = str;
                } else {
                    l6cVar.n = "";
                }
                if (!str15.equals(str)) {
                    l86 l86Var = new l86(1, null);
                    l86Var.a(l6cVar.n);
                    bj9 bj9Var = l6cVar.w;
                    if (bj9Var != null) {
                        bj9Var.b(l86Var, true);
                        break;
                    }
                }
                break;
            case 22:
                z8c z8cVar = (z8c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                z8cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    z8cVar.M = z8cVar.M.substring(1);
                }
                z8cVar.l(true);
                z8cVar.n();
                break;
            case 23:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                kfc kfcVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    bm.r(kfcVar);
                    kfcVar.run();
                    break;
                }
                break;
            case 24:
                mkc mkcVar = (mkc) this.b;
                String obj9 = mkcVar.L.getText().toString();
                nkc nkcVar = mkcVar.M;
                int b3 = nkcVar.j1.getAdapter() == null ? 0 : nkcVar.j1.getAdapter().b();
                nkcVar.B0(obj9);
                if (TextUtils.isEmpty(obj9) && (t3aVar = nkcVar.j1) != null) {
                    mf9 adapter = t3aVar.getAdapter();
                    gf9 gf9Var = nkcVar.l1;
                    if (adapter != gf9Var) {
                        t3a t3aVar2 = nkcVar.j1;
                        t3aVar2.X1 = false;
                        t3aVar2.Y1 = false;
                        t3aVar2.setAdapter(gf9Var);
                        t3a t3aVar3 = nkcVar.j1;
                        t3aVar3.X1 = true;
                        t3aVar3.Y1 = false;
                        if (b3 == 0) {
                            nkcVar.E0(0);
                        }
                    }
                }
                nkcVar.q1.setVisibility(0);
                break;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    rkc rkcVar = usersSelectActivity.h;
                    if (rkcVar.n) {
                        rkcVar.n = false;
                        rkcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(kh6.M0(2131747893, null));
                    break;
                } else {
                    rkc rkcVar2 = usersSelectActivity.h;
                    boolean z4 = rkcVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            rkcVar2.n = true;
                            rkcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(kh6.M0(2131747837, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 26:
                mwc mwcVar = (mwc) this.b;
                mwcVar.n = editable.toString();
                dwc dwcVar = mwcVar.L;
                if (dwcVar != null) {
                    dwcVar.invalidate();
                    break;
                }
                break;
            case 27:
                break;
            case 28:
                ((a3d) this.b).C0();
                break;
            default:
                final i3d i3dVar = (i3d) this.b;
                ArrayList arrayList3 = i3dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = i3dVar.L;
                if (runnable != null) {
                    bm.r(runnable);
                    i3dVar.L = null;
                }
                if (i3dVar.F != 0) {
                    i3dVar.getConnectionsManager().cancelRequest(i3dVar.F, true);
                    i3dVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                i3dVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                i3dVar.E = str4;
                final int i15 = i3dVar.K + 1;
                i3dVar.K = i15;
                i3dVar.M = !TextUtils.isEmpty(trim3) && i3dVar.y == null;
                i3dVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                l61 l61Var = i3dVar.a0;
                if (l61Var != null) {
                    l61Var.setEnabled(i3dVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && i3dVar.y == null && i3dVar.E == null) {
                    i3dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: h3d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            i3d i3dVar2 = i3dVar;
                            switch (b4) {
                                case 0:
                                    i3dVar2.g0(i15, trim3);
                                    break;
                                default:
                                    i3dVar2.L = null;
                                    p3a p3aVar = i3dVar2.x;
                                    int i16 = i15;
                                    p3aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new xkc(i3dVar2, i16, (byte) 7));
                                    break;
                            }
                        }
                    };
                    i3dVar.L = runnable2;
                    bm.g3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    i3dVar.a.h3.O(true);
                    final String str17 = i3dVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: h3d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                i3d i3dVar2 = i3dVar;
                                switch (b4) {
                                    case 0:
                                        i3dVar2.g0(i15, str17);
                                        break;
                                    default:
                                        i3dVar2.L = null;
                                        p3a p3aVar = i3dVar2.x;
                                        int i16 = i15;
                                        p3aVar.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new xkc(i3dVar2, i16, (byte) 7));
                                        break;
                                }
                            }
                        };
                        i3dVar.L = runnable3;
                        bm.g3(runnable3, 300L);
                    }
                }
                i3dVar.p0(true);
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
                tl6 tl6Var = (tl6) obj;
                ql6 ql6Var = tl6Var.y;
                if (tl6Var.x) {
                    tl6Var.removeCallbacks(ql6Var);
                    ql6Var.run();
                    break;
                }
                break;
            case 1:
                rm6 rm6Var = (rm6) obj;
                em6 em6Var = rm6Var.u0;
                if (rm6Var.t0) {
                    rm6Var.removeCallbacks(em6Var);
                    em6Var.run();
                    break;
                }
                break;
            case 7:
                b78 b78Var = (b78) obj;
                LinkedList linkedList = b78Var.W;
                LinkedList linkedList2 = b78Var.V;
                Drawable drawable = b78Var.a;
                if (drawable instanceof kn7) {
                    kn7 kn7Var = (kn7) drawable;
                    kn7Var.A = null;
                    kn7Var.z();
                    float f = kn7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        kn7Var.x(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        kn7Var.y();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            b78Var.a(kn7Var);
                            break;
                        } else {
                            linkedList2.offer(new ox6((Object) this, z, (Object) kn7Var, (byte) 8));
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
                xta xtaVar = (xta) obj;
                xtaVar.s();
                searchListener = xtaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(xtaVar.s);
                    break;
                }
                break;
            case 20:
                mzb mzbVar = (mzb) obj;
                if (!mzbVar.G) {
                    mzbVar.Z(mzbVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 27:
                ((ayc) obj).a(charSequence.toString());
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
