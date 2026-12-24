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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fn6 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fn6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0828 A[LOOP:4: B:392:0x07bd->B:407:0x0828, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0808 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7, types: [u03] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View, android.widget.EditText, android.widget.TextView, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor, zo6] */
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
        u03 u03Var;
        boolean z2;
        u03 u03Var2;
        String str3;
        ?? r6;
        u03 u03Var3;
        u03 u03Var4;
        cqc cqcVar;
        String obj;
        int indexOf;
        cqc cqcVar2;
        r6a r6aVar;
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
                bp6 bp6Var = (bp6) this.b;
                HashMap hashMap = bp6Var.I;
                ArrayList arrayList = bp6Var.H;
                zo6 zo6Var = bp6Var.a;
                ?? r5 = bp6Var.b;
                if (!bp6Var.L) {
                    bp6Var.L = true;
                    String i2 = mh8.i(zo6Var.getText().toString(), false);
                    zo6Var.setText(i2);
                    if (i2.length() == 0) {
                        bp6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        bp6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i2.length() > 4) {
                            while (true) {
                                if (i >= r14) {
                                    String substring = i2.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r14) {
                                            String string = pk7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            u03Var2 = (u03) xr1.p(r14, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (i3 < size) {
                                                    Object obj2 = arrayList.get(i3);
                                                    i3++;
                                                    r13 = (u03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            u03Var2 = (u03) list.get(0);
                                        }
                                        if (u03Var2 == null) {
                                            String str5 = i2.substring(i) + r5.getText().toString();
                                            zo6Var.setText(substring);
                                            str2 = str5;
                                            i2 = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            r14 = 1;
                                        }
                                    }
                                    u03Var2 = r13;
                                    if (u03Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = i2.substring(1) + r5.getText().toString();
                                i2 = i2.substring(0, 1);
                                zo6Var.setText(i2);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i4 = 0;
                        int i5 = 0;
                        u03 u03Var5 = null;
                        while (i5 < size2) {
                            Object obj3 = arrayList.get(i5);
                            i5++;
                            u03 u03Var6 = (u03) obj3;
                            if (u03Var6.c.startsWith(i2)) {
                                int i6 = i4 + 1;
                                if (u03Var6.c.equals(i2)) {
                                    if (u03Var5 == null || !u03Var5.c.equals(u03Var6.c)) {
                                        i4 = i6;
                                    }
                                    u03Var5 = u03Var6;
                                } else {
                                    i4 = i6;
                                }
                            }
                        }
                        if (i4 == 1 && u03Var5 != null && str2 == null) {
                            str2 = i2.substring(u03Var5.c.length()) + r5.getText().toString();
                            i2 = u03Var5.c;
                            zo6Var.setText(i2);
                        }
                        List list2 = (List) hashMap.get(i2);
                        if (list2 == null) {
                            b = 0;
                            u03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = pk7.e1().getString("phone_code_last_matched_" + i2, null);
                            u03 u03Var7 = (u03) xr1.p(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj4 = arrayList.get(i7);
                                    i7++;
                                    u03 u03Var8 = (u03) obj4;
                                    if (Objects.equals(u03Var8.d, string2)) {
                                        u03Var = u03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            u03Var = u03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            u03Var = (u03) list2.get(0);
                        }
                        if (u03Var != null) {
                            bp6Var.K = true;
                            bp6Var.G = u03Var;
                            bp6Var.u(i2, u03Var);
                            bp6Var.F = b;
                        } else {
                            bp6Var.setCountryButtonText(null);
                            r5.setHintText(null);
                            bp6Var.F = (byte) 2;
                        }
                        if (!z) {
                            zo6Var.setSelection(zo6Var.getText().length());
                        }
                        if (str2 != null) {
                            r5.requestFocus();
                            r5.setText(str2);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    bp6Var.L = z2;
                    break;
                }
                break;
            case 3:
                jk jkVar = jk.a;
                se7 se7Var = (se7) this.b;
                EditTextBoldCursor editTextBoldCursor = se7Var.l1;
                se7Var.C0((editable == null || editable.toString().isEmpty()) ? ik.j(0L, jkVar) : ik.i(editable.toString(), jkVar), false, false, true);
                se7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 4:
                jt7 jt7Var = (jt7) this.b;
                HashMap hashMap2 = jt7Var.r1;
                ArrayList arrayList2 = jt7Var.q1;
                if (!jt7Var.t1) {
                    jt7Var.t1 = true;
                    String i8 = mh8.i(jt7Var.D1.getText().toString(), false);
                    jt7Var.D1.setText(i8);
                    if (i8.length() == 0) {
                        jt7Var.B0(null);
                        jt7Var.F1.setHintText((String) null);
                    } else {
                        if (i8.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i8.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        u03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = pk7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        u03Var4 = (u03) xr1.p(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 < size4) {
                                                    Object obj5 = arrayList2.get(i9);
                                                    i9++;
                                                    u03 u03Var9 = (u03) obj5;
                                                    if (Objects.equals(u03Var9.d, string3)) {
                                                        u03Var4 = u03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        u03Var4 = (u03) list3.get(0);
                                    }
                                    if (u03Var4 != null) {
                                        String str6 = i8.substring(i) + jt7Var.F1.getText().toString();
                                        jt7Var.D1.setText(substring2);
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
                                str3 = i8.substring(1) + jt7Var.F1.getText().toString();
                                it7 it7Var = jt7Var.D1;
                                i8 = i8.substring(0, 1);
                                it7Var.setText(i8);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        u03 u03Var10 = null;
                        int i10 = 0;
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj6 = arrayList2.get(i11);
                            i11++;
                            u03 u03Var11 = (u03) obj6;
                            if (u03Var11.c.startsWith(i8)) {
                                i10++;
                                if (u03Var11.c.equals(i8)) {
                                    u03Var10 = u03Var11;
                                }
                            }
                        }
                        if (i10 == 1 && u03Var10 != null && str3 == null) {
                            str3 = i8.substring(u03Var10.c.length()) + jt7Var.F1.getText().toString();
                            it7 it7Var2 = jt7Var.D1;
                            String str7 = u03Var10.c;
                            it7Var2.setText(str7);
                            i8 = str7;
                        }
                        List list4 = (List) hashMap2.get(i8);
                        if (list4 == null) {
                            u03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = pk7.e1().getString("phone_code_last_matched_" + i8, null);
                            u03Var3 = (u03) xr1.p(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i12 = 0;
                                while (true) {
                                    if (i12 < size6) {
                                        Object obj7 = arrayList2.get(i12);
                                        i12++;
                                        u03 u03Var12 = (u03) obj7;
                                        if (Objects.equals(u03Var12.d, string4)) {
                                            u03Var3 = u03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            u03Var3 = (u03) list4.get(0);
                        }
                        if (u03Var3 != null) {
                            jt7Var.v1 = true;
                            jt7Var.C0(i8, u03Var3);
                        } else {
                            jt7Var.B0(null);
                            jt7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            it7 it7Var3 = jt7Var.D1;
                            it7Var3.setSelection(it7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            jt7Var.F1.requestFocus();
                            jt7Var.F1.setText(str3);
                            it7 it7Var4 = jt7Var.F1;
                            it7Var4.setSelection(it7Var4.length());
                        }
                    }
                    jt7Var.t1 = false;
                    jt7Var.H0();
                    break;
                }
                break;
            case 5:
                su7 su7Var = (su7) this.b;
                if (su7Var.N) {
                    su7Var.M1(editable.toString().trim());
                    break;
                }
                break;
            case 6:
                r38 r38Var = (r38) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!r38Var.s1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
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
                    r38Var.z0(j);
                    break;
                }
                break;
            case 7:
                n98 n98Var = (n98) this.b;
                if (n98Var.r.length() == 4 && hqa.p == 0) {
                    n98Var.n(false);
                    break;
                }
                break;
            case 8:
                pj8 pj8Var = ((rj8) this.b).t0;
                if (pj8Var != null) {
                    pj8Var.k(editable);
                    break;
                }
                break;
            case 9:
                kr8 kr8Var = (kr8) this.b;
                int length = kr8Var.a.getText().length();
                mn0 mn0Var = kr8Var.I;
                int i14 = kr8Var.y;
                mn0Var.a(length > (i14 * 7) / 10, true);
                kr8Var.J.a(length > i14, true);
                kr8Var.f.l(Integer.toString(i14 - length), false);
                break;
            case 10:
                y6a y6aVar = (y6a) this.b;
                ImageView imageView = y6aVar.b;
                cu0 cu0Var = y6aVar.d;
                byte b2 = cu0Var.length() > 0 ? (byte) 1 : (byte) 0;
                if (b2 != (imageView.getAlpha() == 0.0f ? (byte) 0 : (byte) 1)) {
                    imageView.animate().alpha(b2 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(b2 != 0 ? 1.0f : 0.1f).scaleY(b2 == 0 ? 0.1f : 1.0f).start();
                }
                y6aVar.a(cu0Var.getText().toString());
                break;
            case 11:
                break;
            case 12:
                aba abaVar = (aba) this.b;
                b00 b00Var = abaVar.h;
                String obj8 = (b00Var.getText() == null || bm.N3(b00Var.getText(), null).length() == 0) ? null : b00Var.getText().toString();
                abaVar.G.u(obj8, true, true);
                xba xbaVar = abaVar.n;
                if (xbaVar != null) {
                    xbaVar.Q1(null);
                    abaVar.n.R1(TextUtils.isEmpty(obj8), true);
                }
                if (b00Var != null) {
                    b00Var.clearAnimation();
                    b00Var.animate().translationX(0.0f).setInterpolator(a73.h).start();
                }
                abaVar.b(false);
                break;
            case 13:
                ((oca) this.b).h2 = editable.toString();
                oca ocaVar = (oca) this.b;
                if (!ocaVar.Q1) {
                    String str8 = ocaVar.m2;
                    String str9 = ocaVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((oca) this.b).W0();
                        oca ocaVar2 = (oca) this.b;
                        String str10 = ocaVar2.h2;
                        ocaVar2.l2 = str10 != null && str10.length() > 0;
                    }
                    oca ocaVar3 = (oca) this.b;
                    String str11 = ocaVar3.x2;
                    String str12 = ocaVar3.h2;
                    if (!TextUtils.equals(str11, str12 != null ? str12 : "")) {
                        ((oca) this.b).V0();
                        oca ocaVar4 = (oca) this.b;
                        String str13 = ocaVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(pk7.u1(((oca) this.b).a).n4.X.f)) {
                            z3 = true;
                        }
                        ocaVar4.s2 = z3;
                    }
                    lca lcaVar = ((oca) this.b).o2;
                    bm.r(lcaVar);
                    bm.h3(lcaVar, 400L);
                    lca lcaVar2 = ((oca) this.b).z2;
                    bm.r(lcaVar2);
                    bm.h3(lcaVar2, 400L);
                }
                ((oca) this.b).f2.O(true);
                break;
            case 14:
                xda xdaVar = (xda) this.b;
                if (!xdaVar.h && (cqcVar = xdaVar.n) != null && editable != null) {
                    cqcVar.a(editable.toString());
                    break;
                }
                break;
            case 15:
                efa efaVar = (efa) this.b;
                EditTextBoldCursor editTextBoldCursor2 = efaVar.i1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                efaVar.A0(r3 == false ? ik.i(editable.toString(), efaVar.u1.a) : ik.j(0L, efaVar.u1.a), false, false, true);
                efaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 16:
                break;
            case 17:
                ylb ylbVar = (ylb) this.b;
                if (!ylbVar.n && (cqcVar2 = ylbVar.r) != null && editable != null) {
                    cqcVar2.a(editable.toString());
                    break;
                }
                break;
            case 18:
                nrb nrbVar = (nrb) this.b;
                lrb lrbVar = nrbVar.c;
                if (lrbVar != null && lrbVar.getVisibility() == 0) {
                    nrbVar.e();
                    break;
                }
                break;
            case 19:
                gwb gwbVar = (gwb) this.b;
                if (!gwbVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    jo joVar = gwbVar.h;
                    if (length2 > 16) {
                        joVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        joVar.setText("");
                    }
                    cqc cqcVar3 = gwbVar.w;
                    if (cqcVar3 != null) {
                        cqcVar3.a(trim);
                    }
                    fc7 fc7Var = gwbVar.n;
                    if (fc7Var != null) {
                        fc7Var.M1 = true;
                        gwbVar.c.K3(fc7Var, null, false, false, false);
                        break;
                    }
                }
                break;
            case 20:
                t3c t3cVar = (t3c) this.b;
                if (!t3cVar.I) {
                    if (t3cVar.a.length() <= 0) {
                        t3cVar.d.setText(t3cVar.H);
                        break;
                    } else {
                        String str14 = "https://" + t3cVar.getMessagesController().P2 + "/addtheme/" + ((Object) t3cVar.a.getText());
                        String a0 = wi6.a0("ThemeHelpLink", null, 2131743658, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, (e) t3cVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        t3cVar.d.setText(TextUtils.concat(t3cVar.H, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 21:
                String trim2 = editable.toString().trim();
                yac yacVar = (yac) this.b;
                String str15 = yacVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    yacVar.n = str;
                } else {
                    yacVar.n = "";
                }
                if (!str15.equals(str)) {
                    w96 w96Var = new w96(1, null);
                    w96Var.a(yacVar.n);
                    vl9 vl9Var = yacVar.w;
                    if (vl9Var != null) {
                        vl9Var.b(w96Var, true);
                        break;
                    }
                }
                break;
            case 22:
                ldc ldcVar = (ldc) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                ldcVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    ldcVar.M = ldcVar.M.substring(1);
                }
                ldcVar.l(true);
                ldcVar.n();
                break;
            case 23:
                ((TwoStepVerificationActivity) this.b).c.a(editable.length() > 0, true);
                break;
            case 24:
                ipc ipcVar = (ipc) this.b;
                String obj9 = ipcVar.L.getText().toString();
                jpc jpcVar = ipcVar.M;
                int b3 = jpcVar.j1.getAdapter() == null ? 0 : jpcVar.j1.getAdapter().b();
                jpcVar.C0(obj9);
                if (TextUtils.isEmpty(obj9) && (r6aVar = jpcVar.j1) != null) {
                    gi9 adapter = r6aVar.getAdapter();
                    ai9 ai9Var = jpcVar.l1;
                    if (adapter != ai9Var) {
                        r6a r6aVar2 = jpcVar.j1;
                        r6aVar2.X1 = false;
                        r6aVar2.Y1 = false;
                        r6aVar2.setAdapter(ai9Var);
                        r6a r6aVar3 = jpcVar.j1;
                        r6aVar3.X1 = true;
                        r6aVar3.Y1 = false;
                        if (b3 == 0) {
                            jpcVar.F0(0);
                        }
                    }
                }
                jpcVar.q1.setVisibility(0);
                break;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.O = false;
                    usersSelectActivity.N = false;
                    npc npcVar = usersSelectActivity.h;
                    if (npcVar.n) {
                        npcVar.n = false;
                        npcVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(wi6.M0(2131747820, null));
                    break;
                } else {
                    npc npcVar2 = usersSelectActivity.h;
                    boolean z4 = npcVar2.n;
                    if (!z4) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z4) {
                            npcVar2.n = true;
                            npcVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(wi6.M0(2131747764, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 26:
                q1d q1dVar = (q1d) this.b;
                q1dVar.n = editable.toString();
                h1d h1dVar = q1dVar.O;
                if (h1dVar != null) {
                    h1dVar.invalidate();
                    break;
                }
                break;
            case 27:
                break;
            case 28:
                ((e8d) this.b).D0();
                break;
            default:
                final m8d m8dVar = (m8d) this.b;
                ArrayList arrayList3 = m8dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = m8dVar.L;
                if (runnable != null) {
                    bm.r(runnable);
                    m8dVar.L = null;
                }
                if (m8dVar.F != 0) {
                    m8dVar.getConnectionsManager().cancelRequest(m8dVar.F, true);
                    m8dVar.F = 0;
                }
                String str16 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                m8dVar.y = str16;
                if (str16 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str4 = lowerCase2;
                    }
                }
                m8dVar.E = str4;
                final int i15 = m8dVar.K + 1;
                m8dVar.K = i15;
                m8dVar.M = !TextUtils.isEmpty(trim3) && m8dVar.y == null;
                m8dVar.x.g(null, true, false, false, false, 0L, false, 0, i15);
                l61 l61Var = m8dVar.a0;
                if (l61Var != null) {
                    l61Var.setEnabled(m8dVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && m8dVar.y == null && m8dVar.E == null) {
                    m8dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: l8d
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = r4;
                            m8d m8dVar2 = m8dVar;
                            switch (b4) {
                                case 0:
                                    m8dVar2.g0(i15, trim3);
                                    break;
                                default:
                                    m8dVar2.L = null;
                                    m6a m6aVar = m8dVar2.x;
                                    int i16 = i15;
                                    m6aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i16, 0L, new tpc(m8dVar2, i16, (byte) 7));
                                    break;
                            }
                        }
                    };
                    m8dVar.L = runnable2;
                    bm.h3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    m8dVar.a.g3.O(true);
                    final String str17 = m8dVar.E;
                    if (str17 != null) {
                        Runnable runnable3 = new Runnable() { // from class: l8d
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = r4;
                                m8d m8dVar2 = m8dVar;
                                switch (b4) {
                                    case 0:
                                        m8dVar2.g0(i15, str17);
                                        break;
                                    default:
                                        m8dVar2.L = null;
                                        m6a m6aVar = m8dVar2.x;
                                        int i16 = i15;
                                        m6aVar.h(str17, true, false, false, false, false, 0L, false, 0, i16, 0L, new tpc(m8dVar2, i16, (byte) 7));
                                        break;
                                }
                            }
                        };
                        m8dVar.L = runnable3;
                        bm.h3(runnable3, 300L);
                    }
                }
                m8dVar.q0(true);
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
                gn6 gn6Var = (gn6) obj;
                dn6 dn6Var = gn6Var.y;
                if (gn6Var.x) {
                    gn6Var.removeCallbacks(dn6Var);
                    dn6Var.run();
                    break;
                }
                break;
            case 1:
                fo6 fo6Var = (fo6) obj;
                rn6 rn6Var = fo6Var.u0;
                if (fo6Var.t0) {
                    fo6Var.removeCallbacks(rn6Var);
                    rn6Var.run();
                    break;
                }
                break;
            case 7:
                n98 n98Var = (n98) obj;
                LinkedList linkedList = n98Var.W;
                LinkedList linkedList2 = n98Var.V;
                Drawable drawable = n98Var.a;
                if (drawable instanceof cp7) {
                    cp7 cp7Var = (cp7) drawable;
                    cp7Var.A = null;
                    cp7Var.A();
                    float f = cp7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        cp7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        cp7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            n98Var.a(cp7Var);
                            break;
                        } else {
                            linkedList2.offer(new kz6((Object) this, z, (Object) cp7Var, (byte) 7));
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
                dxa dxaVar = (dxa) obj;
                dxaVar.s();
                searchListener = dxaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(dxaVar.s);
                    break;
                }
                break;
            case 20:
                t3c t3cVar = (t3c) obj;
                if (!t3cVar.G) {
                    t3cVar.Z(t3cVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 27:
                ((e3d) obj).a(charSequence.toString());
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
