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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h25 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h25(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0690 A[LOOP:4: B:314:0x0625->B:329:0x0690, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0670 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0776  */
    /* JADX WARN: Type inference failed for: r11v10, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v10, types: [b03] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View, android.widget.EditText, android.widget.TextView, mo6, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor] */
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
        b03 b03Var;
        boolean z2;
        b03 b03Var2;
        String str3;
        ?? r6;
        b03 b03Var3;
        b03 b03Var4;
        d8f d8fVar;
        String obj;
        int indexOf;
        d8f d8fVar2;
        int i = 4;
        long j = 0;
        str = "";
        ?? r13 = 0;
        int i2 = 1;
        switch (this.a) {
            case 0:
                m25 m25Var = (m25) this.b;
                m25Var.y = editable.toString();
                c25 c25Var = m25Var.J;
                nm.r(c25Var);
                nm.i3(c25Var, 250L);
                m25Var.m();
                break;
            case 1:
                mg5 mg5Var = (mg5) this.b;
                vo voVar = mg5Var.E1;
                mg5Var.o5.a(TextUtils.isEmpty(editable), true);
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                int i3 = mg5Var.V1;
                String valueOf = codePointCount + 25 > i3 ? String.valueOf(i3 - codePointCount) : null;
                voVar.a();
                voVar.setText(valueOf);
                voVar.setTextColor(codePointCount >= i3 ? -1280137 : -1);
                if (codePointCount > i3) {
                    oy0.H.a();
                    break;
                }
                break;
            case 2:
                jj5 jj5Var = (jj5) this.b;
                if (jj5Var.f.r.length() == 0) {
                    jj5Var.X = false;
                    jj5Var.W = false;
                    hj5 hj5Var = jj5Var.w;
                    if (hj5Var.n) {
                        hj5Var.n = false;
                        hj5Var.f();
                    }
                    jj5Var.w.L(null);
                    jj5Var.n.setFastScrollVisible(true);
                    jj5Var.n.setVerticalScrollBarEnabled(false);
                    jj5Var.C0(0);
                    break;
                } else {
                    hj5 hj5Var2 = jj5Var.w;
                    boolean z3 = hj5Var2.n;
                    if (!z3) {
                        jj5Var.X = true;
                        jj5Var.W = true;
                        if (!z3) {
                            hj5Var2.n = true;
                            hj5Var2.f();
                        }
                        jj5Var.n.setFastScrollVisible(false);
                        jj5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    jj5Var.w.L(jj5Var.f.r.getText().toString());
                    jj5Var.s.e(true, false);
                    break;
                }
            case 3:
                ((nj5) this.b).w.a(editable.length() > 0, true);
                break;
            case 4:
                pj6 pj6Var = (pj6) this.b;
                if (!pj6Var.c) {
                    pj6Var.H = false;
                    pj6Var.y = editable.toString();
                    pj6Var.h0(true);
                    break;
                }
                break;
            case 5:
            case 6:
            case 7:
                break;
            case 8:
                oo6 oo6Var = (oo6) this.b;
                HashMap hashMap = oo6Var.L;
                ArrayList arrayList = oo6Var.K;
                mo6 mo6Var = oo6Var.a;
                ?? r5 = oo6Var.b;
                if (!oo6Var.O) {
                    oo6Var.O = true;
                    String i4 = sf8.i(mo6Var.getText().toString(), false);
                    mo6Var.setText(i4);
                    if (i4.length() == 0) {
                        oo6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        oo6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i >= i2) {
                                    String substring = i4.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i2) {
                                            String string = gj7.g1().getString("phone_code_last_matched_".concat(substring), r13);
                                            b03Var2 = (b03) mq1.n(i2, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (b03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            b03Var2 = (b03) list.get(0);
                                        }
                                        if (b03Var2 == null) {
                                            String str4 = i4.substring(i) + r5.getText().toString();
                                            mo6Var.setText(substring);
                                            str2 = str4;
                                            i4 = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            i2 = 1;
                                        }
                                    }
                                    b03Var2 = r13;
                                    if (b03Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str2 = null;
                                }
                            }
                            if (!z) {
                                str2 = i4.substring(1) + r5.getText().toString();
                                i4 = i4.substring(0, 1);
                                mo6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        b03 b03Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            b03 b03Var6 = (b03) obj3;
                            if (b03Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (b03Var6.c.equals(i4)) {
                                    if (b03Var5 == null || !b03Var5.c.equals(b03Var6.c)) {
                                        i6 = i8;
                                    }
                                    b03Var5 = b03Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && b03Var5 != null && str2 == null) {
                            str2 = i4.substring(b03Var5.c.length()) + r5.getText().toString();
                            i4 = b03Var5.c;
                            mo6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            b03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = gj7.g1().getString("phone_code_last_matched_" + i4, null);
                            b03Var = (b03) mq1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (true) {
                                    if (i9 < size3) {
                                        Object obj4 = arrayList.get(i9);
                                        i9++;
                                        b03 b03Var7 = (b03) obj4;
                                        if (Objects.equals(b03Var7.d, string2)) {
                                            b03Var = b03Var7;
                                        }
                                    }
                                }
                            }
                        } else {
                            b = 0;
                            b03Var = (b03) list2.get(0);
                            if (b03Var == null) {
                                oo6Var.N = true;
                                oo6Var.J = b03Var;
                                oo6Var.v(i4, b03Var);
                                oo6Var.I = b;
                            } else {
                                oo6Var.setCountryButtonText(null);
                                r5.setHintText(null);
                                oo6Var.I = (byte) 2;
                            }
                            if (!z) {
                                mo6Var.setSelection(mo6Var.getText().length());
                            }
                            if (str2 != null) {
                                r5.requestFocus();
                                r5.setText(str2);
                                r5.setSelection(r5.length());
                            }
                            z2 = false;
                        }
                        b = 0;
                        if (b03Var == null) {
                        }
                        if (!z) {
                        }
                        if (str2 != null) {
                        }
                        z2 = false;
                    }
                    oo6Var.O = z2;
                    break;
                }
                break;
            case 9:
                vk vkVar = vk.a;
                gd7 gd7Var = (gd7) this.b;
                EditTextBoldCursor editTextBoldCursor = gd7Var.o1;
                gd7Var.C0((editable == null || editable.toString().isEmpty()) ? uk.j(0L, vkVar) : uk.i(editable.toString(), vkVar), false, false, true);
                gd7Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 10:
                ls7 ls7Var = (ls7) this.b;
                HashMap hashMap2 = ls7Var.u1;
                ArrayList arrayList2 = ls7Var.t1;
                if (!ls7Var.w1) {
                    ls7Var.w1 = true;
                    String i10 = sf8.i(ls7Var.G1.getText().toString(), false);
                    ls7Var.G1.setText(i10);
                    if (i10.length() == 0) {
                        ls7Var.B0(null);
                        ls7Var.I1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i10.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        b03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = gj7.g1().getString("phone_code_last_matched_".concat(substring2), null);
                                        b03Var4 = (b03) mq1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    b03 b03Var8 = (b03) obj5;
                                                    if (Objects.equals(b03Var8.d, string3)) {
                                                        b03Var4 = b03Var8;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b03Var4 = (b03) list3.get(0);
                                    }
                                    if (b03Var4 != null) {
                                        String str5 = i10.substring(i) + ls7Var.I1.getText().toString();
                                        ls7Var.G1.setText(substring2);
                                        str3 = str5;
                                        i10 = substring2;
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
                                str3 = i10.substring(1) + ls7Var.I1.getText().toString();
                                ks7 ks7Var = ls7Var.G1;
                                i10 = i10.substring(0, 1);
                                ks7Var.setText(i10);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        b03 b03Var9 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            b03 b03Var10 = (b03) obj6;
                            if (b03Var10.c.startsWith(i10)) {
                                i12++;
                                if (b03Var10.c.equals(i10)) {
                                    b03Var9 = b03Var10;
                                }
                            }
                        }
                        if (i12 == 1 && b03Var9 != null && str3 == null) {
                            str3 = i10.substring(b03Var9.c.length()) + ls7Var.I1.getText().toString();
                            ks7 ks7Var2 = ls7Var.G1;
                            String str6 = b03Var9.c;
                            ks7Var2.setText(str6);
                            i10 = str6;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            b03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = gj7.g1().getString("phone_code_last_matched_" + i10, null);
                            b03Var3 = (b03) mq1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        b03 b03Var11 = (b03) obj7;
                                        if (Objects.equals(b03Var11.d, string4)) {
                                            b03Var3 = b03Var11;
                                        }
                                    }
                                }
                            }
                        } else {
                            b03Var3 = (b03) list4.get(0);
                        }
                        if (b03Var3 != null) {
                            ls7Var.y1 = true;
                            ls7Var.C0(i10, b03Var3);
                        } else {
                            ls7Var.B0(null);
                            ls7Var.I1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            ks7 ks7Var3 = ls7Var.G1;
                            ks7Var3.setSelection(ks7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            ls7Var.I1.requestFocus();
                            ls7Var.I1.setText(str3);
                            ks7 ks7Var4 = ls7Var.I1;
                            ks7Var4.setSelection(ks7Var4.length());
                        }
                    }
                    ls7Var.w1 = false;
                    ls7Var.H0();
                    break;
                }
                break;
            case 11:
                st7 st7Var = (st7) this.b;
                if (st7Var.Q) {
                    st7Var.T1(editable.toString().trim());
                    break;
                }
                break;
            case 12:
                j28 j28Var = (j28) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!j28Var.v1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str.length());
                    break;
                } else {
                    r14 = str.isEmpty() || ".".equals(str);
                    uk i15 = r14 ? null : uk.i(str, vk.b);
                    if (!r14) {
                        if (i15 == null) {
                            editable.delete(str.length() - 1, str.length());
                            break;
                        } else {
                            j = i15.b;
                        }
                    }
                    j28Var.z0(j);
                    break;
                }
                break;
            case 13:
                a88 a88Var = (a88) this.b;
                if (a88Var.r.length() == 4 && fna.p == 0) {
                    a88Var.n(false);
                    break;
                }
                break;
            case 14:
                qh8 qh8Var = ((sh8) this.b).w0;
                if (qh8Var != null) {
                    qh8Var.h(editable);
                    break;
                }
                break;
            case 15:
                jp8 jp8Var = (jp8) this.b;
                int length = jp8Var.a.getText().length();
                fo0 fo0Var = jp8Var.L;
                int i16 = jp8Var.y;
                fo0Var.a(length > (i16 * 7) / 10, true);
                jp8Var.M.a(length > i16, true);
                jp8Var.f.l(Integer.toString(i16 - length), false);
                break;
            case 16:
                xm9 xm9Var = (xm9) this.b;
                if (xm9Var.c2 != null) {
                    xm9Var.c2 = null;
                    xm9Var.Z1.i(ki6.M0(2131754012, null), true, true);
                    o4f o4fVar = xm9Var.T1;
                    if (o4fVar != null) {
                        o4fVar.O(true);
                    }
                }
                xm9Var.U0();
                break;
            case 17:
                g4a g4aVar = (g4a) this.b;
                ImageView imageView = g4aVar.b;
                wc wcVar = g4aVar.d;
                boolean z4 = wcVar.length() > 0;
                if (z4 != (imageView.getAlpha() != 0.0f)) {
                    imageView.animate().alpha(z4 ? 1.0f : 0.0f).setDuration(150L).scaleX(z4 ? 1.0f : 0.1f).scaleY(z4 ? 1.0f : 0.1f).start();
                }
                g4aVar.a(wcVar.getText().toString());
                break;
            case 18:
                break;
            case 19:
                n8a n8aVar = (n8a) this.b;
                p00 p00Var = n8aVar.h;
                String obj8 = (p00Var.getText() == null || nm.O3(p00Var.getText(), null).length() == 0) ? null : p00Var.getText().toString();
                n8aVar.J.u(obj8, true, true);
                k9a k9aVar = n8aVar.n;
                if (k9aVar != null) {
                    k9aVar.R1(null);
                    n8aVar.n.S1(TextUtils.isEmpty(obj8), true);
                }
                if (p00Var != null) {
                    p00Var.clearAnimation();
                    p00Var.animate().translationX(0.0f).setInterpolator(h63.h).start();
                }
                n8aVar.b(false);
                break;
            case 20:
                ((z9a) this.b).k2 = editable.toString();
                z9a z9aVar = (z9a) this.b;
                if (!z9aVar.T1) {
                    String str7 = z9aVar.p2;
                    String str8 = z9aVar.k2;
                    if (str8 == null) {
                        str8 = "";
                    }
                    if (!TextUtils.equals(str7, str8)) {
                        ((z9a) this.b).W0();
                        z9a z9aVar2 = (z9a) this.b;
                        String str9 = z9aVar2.k2;
                        z9aVar2.o2 = str9 != null && str9.length() > 0;
                    }
                    z9a z9aVar3 = (z9a) this.b;
                    String str10 = z9aVar3.A2;
                    String str11 = z9aVar3.k2;
                    if (!TextUtils.equals(str10, str11 != null ? str11 : "")) {
                        ((z9a) this.b).V0();
                        z9a z9aVar4 = (z9a) this.b;
                        String str12 = z9aVar4.k2;
                        if (str12 != null && str12.length() > 3 && !TextUtils.isEmpty((String) gj7.w1(((z9a) this.b).a).r4.W.g)) {
                            r14 = true;
                        }
                        z9aVar4.v2 = r14;
                    }
                    x9a x9aVar = ((z9a) this.b).r2;
                    nm.r(x9aVar);
                    nm.i3(x9aVar, 400L);
                    x9a x9aVar2 = ((z9a) this.b).C2;
                    nm.r(x9aVar2);
                    nm.i3(x9aVar2, 400L);
                }
                ((z9a) this.b).i2.O(true);
                break;
            case 21:
                eba ebaVar = (eba) this.b;
                if (!ebaVar.h && (d8fVar = ebaVar.n) != null && editable != null) {
                    d8fVar.a(editable.toString());
                    break;
                }
                break;
            case 22:
                kca kcaVar = (kca) this.b;
                EditTextBoldCursor editTextBoldCursor2 = kcaVar.l1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                kcaVar.A0(r3 == false ? uk.i(editable.toString(), kcaVar.x1.a) : uk.j(0L, kcaVar.x1.a), false, false, true);
                kcaVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 23:
                break;
            case 24:
                zhb zhbVar = (zhb) this.b;
                if (!zhbVar.n && (d8fVar2 = zhbVar.r) != null && editable != null) {
                    d8fVar2.a(editable.toString());
                    break;
                }
                break;
            case 25:
                enb enbVar = (enb) this.b;
                cnb cnbVar = enbVar.c;
                if (cnbVar != null && cnbVar.getVisibility() == 0) {
                    enbVar.e();
                    break;
                }
                break;
            case 26:
                tee teeVar = (tee) this.b;
                if (!teeVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    vo voVar2 = teeVar.h;
                    if (length2 > 16) {
                        voVar2.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        voVar2.setText("");
                    }
                    d8f d8fVar3 = teeVar.w;
                    if (d8fVar3 != null) {
                        d8fVar3.a(trim);
                    }
                    xa7 xa7Var = teeVar.n;
                    if (xa7Var != null) {
                        xa7Var.M1 = true;
                        teeVar.c.M3(xa7Var, null, false, false, false);
                        break;
                    }
                }
                break;
            case 27:
                zle zleVar = (zle) this.b;
                if (!zleVar.L) {
                    if (zleVar.a.length() <= 0) {
                        zleVar.d.setText(zleVar.K);
                        break;
                    } else {
                        String str13 = "https://" + zleVar.getMessagesController().S2 + "/addtheme/" + ((Object) zleVar.a.getText());
                        String a0 = ki6.a0("ThemeHelpLink", null, 2131743630, str13);
                        int indexOf3 = a0.indexOf(str13);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str13, (e) zleVar), indexOf3, str13.length() + indexOf3, 33);
                        }
                        zleVar.d.setText(TextUtils.concat(zleVar.K, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 28:
                String trim2 = editable.toString().trim();
                zse zseVar = (zse) this.b;
                String str14 = zseVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    zseVar.n = str;
                } else {
                    zseVar.n = "";
                }
                if (!str14.equals(str)) {
                    n96 n96Var = new n96(1, null);
                    n96Var.a(zseVar.n);
                    fj9 fj9Var = zseVar.w;
                    if (fj9Var != null) {
                        fj9Var.b(n96Var, true);
                        break;
                    }
                }
                break;
            default:
                nve nveVar = (nve) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                nveVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    nveVar.P = nveVar.P.substring(1);
                }
                nveVar.l(true);
                nveVar.n();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                bm6 bm6Var = (bm6) obj;
                ul6 ul6Var = bm6Var.W;
                if (bm6Var.V) {
                    bm6Var.removeCallbacks(ul6Var);
                    ul6Var.run();
                    break;
                }
                break;
            case 6:
                tm6 tm6Var = (tm6) obj;
                rm6 rm6Var = tm6Var.y;
                if (tm6Var.x) {
                    tm6Var.removeCallbacks(rm6Var);
                    rm6Var.run();
                    break;
                }
                break;
            case 7:
                un6 un6Var = (un6) obj;
                fn6 fn6Var = un6Var.x0;
                if (un6Var.w0) {
                    un6Var.removeCallbacks(fn6Var);
                    fn6Var.run();
                    break;
                }
                break;
            case 13:
                a88 a88Var = (a88) obj;
                LinkedList linkedList = a88Var.c0;
                LinkedList linkedList2 = a88Var.b0;
                Drawable drawable = a88Var.a;
                if (drawable instanceof wn7) {
                    wn7 wn7Var = (wn7) drawable;
                    wn7Var.A = null;
                    wn7Var.A();
                    float f = wn7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        wn7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        wn7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            a88Var.a(wn7Var);
                            break;
                        } else {
                            linkedList2.offer(new dy6((Object) this, z, (Object) wn7Var, (byte) 8));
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
            case 18:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.J.getText();
                searchView.s0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.r0 && !searchView.k0 && isEmpty) {
                    searchView.O.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.Q.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                break;
            case 23:
                mta mtaVar = (mta) obj;
                mtaVar.u();
                searchListener = mtaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(mtaVar.s);
                    break;
                }
                break;
            case 27:
                zle zleVar = (zle) obj;
                if (!zleVar.J) {
                    zleVar.h0(zleVar.a.getText().toString(), false);
                    break;
                }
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
