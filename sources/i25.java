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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class i25 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i25(Object obj, byte b) {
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
    /* JADX WARN: Type inference failed for: r13v10, types: [d03] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View, android.widget.EditText, android.widget.TextView, hp6, org.telegram.ui.Components.AnimatedPhoneNumberEditText, org.telegram.ui.Components.EditTextBoldCursor] */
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
        ubf ubfVar;
        String obj;
        int indexOf;
        ubf ubfVar2;
        int i = 4;
        long j = 0;
        str = "";
        ?? r13 = 0;
        int i2 = 1;
        switch (this.a) {
            case 0:
                n25 n25Var = (n25) this.b;
                n25Var.y = editable.toString();
                d25 d25Var = n25Var.J;
                nm.r(d25Var);
                nm.i3(d25Var, 250L);
                n25Var.m();
                break;
            case 1:
                og5 og5Var = (og5) this.b;
                vo voVar = og5Var.E1;
                og5Var.o5.a(TextUtils.isEmpty(editable), true);
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                int i3 = og5Var.V1;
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
                lj5 lj5Var = (lj5) this.b;
                if (lj5Var.f.r.length() == 0) {
                    lj5Var.X = false;
                    lj5Var.W = false;
                    jj5 jj5Var = lj5Var.w;
                    if (jj5Var.n) {
                        jj5Var.n = false;
                        jj5Var.f();
                    }
                    lj5Var.w.L(null);
                    lj5Var.n.setFastScrollVisible(true);
                    lj5Var.n.setVerticalScrollBarEnabled(false);
                    lj5Var.C0(0);
                    break;
                } else {
                    jj5 jj5Var2 = lj5Var.w;
                    boolean z3 = jj5Var2.n;
                    if (!z3) {
                        lj5Var.X = true;
                        lj5Var.W = true;
                        if (!z3) {
                            jj5Var2.n = true;
                            jj5Var2.f();
                        }
                        lj5Var.n.setFastScrollVisible(false);
                        lj5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    lj5Var.w.L(lj5Var.f.r.getText().toString());
                    lj5Var.s.e(true, false);
                    break;
                }
            case 3:
                ((pj5) this.b).w.a(editable.length() > 0, true);
                break;
            case 4:
                kk6 kk6Var = (kk6) this.b;
                if (!kk6Var.c) {
                    kk6Var.H = false;
                    kk6Var.y = editable.toString();
                    kk6Var.h0(true);
                    break;
                }
                break;
            case 5:
            case 6:
            case 7:
                break;
            case 8:
                jp6 jp6Var = (jp6) this.b;
                HashMap hashMap = jp6Var.L;
                ArrayList arrayList = jp6Var.K;
                hp6 hp6Var = jp6Var.a;
                ?? r5 = jp6Var.b;
                if (!jp6Var.O) {
                    jp6Var.O = true;
                    String i4 = kh8.i(hp6Var.getText().toString(), false);
                    hp6Var.setText(i4);
                    if (i4.length() == 0) {
                        jp6Var.setCountryButtonText(null);
                        r5.setHintText(null);
                        jp6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i >= i2) {
                                    String substring = i4.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i2) {
                                            String string = mk7.g1().getString("phone_code_last_matched_".concat(substring), r13);
                                            d03Var2 = (d03) oq1.n(i2, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (d03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            d03Var2 = (d03) list.get(0);
                                        }
                                        if (d03Var2 == null) {
                                            String str4 = i4.substring(i) + r5.getText().toString();
                                            hp6Var.setText(substring);
                                            str2 = str4;
                                            i4 = substring;
                                            z = true;
                                        } else {
                                            i--;
                                            r13 = 0;
                                            i2 = 1;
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
                                str2 = i4.substring(1) + r5.getText().toString();
                                i4 = i4.substring(0, 1);
                                hp6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str2 = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        d03 d03Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            d03 d03Var6 = (d03) obj3;
                            if (d03Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (d03Var6.c.equals(i4)) {
                                    if (d03Var5 == null || !d03Var5.c.equals(d03Var6.c)) {
                                        i6 = i8;
                                    }
                                    d03Var5 = d03Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && d03Var5 != null && str2 == null) {
                            str2 = i4.substring(d03Var5.c.length()) + r5.getText().toString();
                            i4 = d03Var5.c;
                            hp6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            d03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = mk7.g1().getString("phone_code_last_matched_" + i4, null);
                            d03Var = (d03) oq1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (true) {
                                    if (i9 < size3) {
                                        Object obj4 = arrayList.get(i9);
                                        i9++;
                                        d03 d03Var7 = (d03) obj4;
                                        if (Objects.equals(d03Var7.d, string2)) {
                                            d03Var = d03Var7;
                                        }
                                    }
                                }
                            }
                        } else {
                            b = 0;
                            d03Var = (d03) list2.get(0);
                            if (d03Var == null) {
                                jp6Var.N = true;
                                jp6Var.J = d03Var;
                                jp6Var.v(i4, d03Var);
                                jp6Var.I = b;
                            } else {
                                jp6Var.setCountryButtonText(null);
                                r5.setHintText(null);
                                jp6Var.I = (byte) 2;
                            }
                            if (!z) {
                                hp6Var.setSelection(hp6Var.getText().length());
                            }
                            if (str2 != null) {
                                r5.requestFocus();
                                r5.setText(str2);
                                r5.setSelection(r5.length());
                            }
                            z2 = false;
                        }
                        b = 0;
                        if (d03Var == null) {
                        }
                        if (!z) {
                        }
                        if (str2 != null) {
                        }
                        z2 = false;
                    }
                    jp6Var.O = z2;
                    break;
                }
                break;
            case 9:
                vk vkVar = vk.a;
                me7 me7Var = (me7) this.b;
                EditTextBoldCursor editTextBoldCursor = me7Var.o1;
                me7Var.C0((editable == null || editable.toString().isEmpty()) ? uk.j(0L, vkVar) : uk.i(editable.toString(), vkVar), false, false, true);
                me7Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 10:
                qt7 qt7Var = (qt7) this.b;
                HashMap hashMap2 = qt7Var.u1;
                ArrayList arrayList2 = qt7Var.t1;
                if (!qt7Var.w1) {
                    qt7Var.w1 = true;
                    String i10 = kh8.i(qt7Var.G1.getText().toString(), false);
                    qt7Var.G1.setText(i10);
                    if (i10.length() == 0) {
                        qt7Var.B0(null);
                        qt7Var.I1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i10.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        d03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = mk7.g1().getString("phone_code_last_matched_".concat(substring2), null);
                                        d03Var4 = (d03) oq1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    d03 d03Var8 = (d03) obj5;
                                                    if (Objects.equals(d03Var8.d, string3)) {
                                                        d03Var4 = d03Var8;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        d03Var4 = (d03) list3.get(0);
                                    }
                                    if (d03Var4 != null) {
                                        String str5 = i10.substring(i) + qt7Var.I1.getText().toString();
                                        qt7Var.G1.setText(substring2);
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
                                str3 = i10.substring(1) + qt7Var.I1.getText().toString();
                                pt7 pt7Var = qt7Var.G1;
                                i10 = i10.substring(0, 1);
                                pt7Var.setText(i10);
                            }
                        } else {
                            str3 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        d03 d03Var9 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            d03 d03Var10 = (d03) obj6;
                            if (d03Var10.c.startsWith(i10)) {
                                i12++;
                                if (d03Var10.c.equals(i10)) {
                                    d03Var9 = d03Var10;
                                }
                            }
                        }
                        if (i12 == 1 && d03Var9 != null && str3 == null) {
                            str3 = i10.substring(d03Var9.c.length()) + qt7Var.I1.getText().toString();
                            pt7 pt7Var2 = qt7Var.G1;
                            String str6 = d03Var9.c;
                            pt7Var2.setText(str6);
                            i10 = str6;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            d03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = mk7.g1().getString("phone_code_last_matched_" + i10, null);
                            d03Var3 = (d03) oq1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        d03 d03Var11 = (d03) obj7;
                                        if (Objects.equals(d03Var11.d, string4)) {
                                            d03Var3 = d03Var11;
                                        }
                                    }
                                }
                            }
                        } else {
                            d03Var3 = (d03) list4.get(0);
                        }
                        if (d03Var3 != null) {
                            qt7Var.y1 = true;
                            qt7Var.C0(i10, d03Var3);
                        } else {
                            qt7Var.B0(null);
                            qt7Var.I1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            pt7 pt7Var3 = qt7Var.G1;
                            pt7Var3.setSelection(pt7Var3.getText().length());
                        }
                        if (str3 != null && str3.length() != 0) {
                            qt7Var.I1.requestFocus();
                            qt7Var.I1.setText(str3);
                            pt7 pt7Var4 = qt7Var.I1;
                            pt7Var4.setSelection(pt7Var4.length());
                        }
                    }
                    qt7Var.w1 = false;
                    qt7Var.H0();
                    break;
                }
                break;
            case 11:
                xu7 xu7Var = (xu7) this.b;
                if (xu7Var.Q) {
                    xu7Var.T1(editable.toString().trim());
                    break;
                }
                break;
            case 12:
                b48 b48Var = (b48) this.b;
                str = editable != null ? editable.toString() : "";
                int indexOf2 = str.indexOf(46);
                if (!b48Var.v1 && indexOf2 >= 0 && (str.length() - indexOf2) - 1 > 2) {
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
                    b48Var.z0(j);
                    break;
                }
                break;
            case 13:
                r98 r98Var = (r98) this.b;
                if (r98Var.r.length() == 4 && apa.p == 0) {
                    r98Var.n(false);
                    break;
                }
                break;
            case 14:
                ij8 ij8Var = ((kj8) this.b).w0;
                if (ij8Var != null) {
                    ij8Var.h(editable);
                    break;
                }
                break;
            case 15:
                br8 br8Var = (br8) this.b;
                int length = br8Var.a.getText().length();
                fo0 fo0Var = br8Var.L;
                int i16 = br8Var.y;
                fo0Var.a(length > (i16 * 7) / 10, true);
                br8Var.M.a(length > i16, true);
                br8Var.f.l(Integer.toString(i16 - length), false);
                break;
            case 16:
                qo9 qo9Var = (qo9) this.b;
                if (qo9Var.c2 != null) {
                    qo9Var.c2 = null;
                    qo9Var.Z1.i(fj6.M0(2131754012, null), true, true);
                    f8f f8fVar = qo9Var.T1;
                    if (f8fVar != null) {
                        f8fVar.O(true);
                    }
                }
                qo9Var.U0();
                break;
            case 17:
                b6a b6aVar = (b6a) this.b;
                ImageView imageView = b6aVar.b;
                wc wcVar = b6aVar.d;
                boolean z4 = wcVar.length() > 0;
                if (z4 != (imageView.getAlpha() != 0.0f)) {
                    imageView.animate().alpha(z4 ? 1.0f : 0.0f).setDuration(150L).scaleX(z4 ? 1.0f : 0.1f).scaleY(z4 ? 1.0f : 0.1f).start();
                }
                b6aVar.a(wcVar.getText().toString());
                break;
            case 18:
                break;
            case 19:
                iaa iaaVar = (iaa) this.b;
                p00 p00Var = iaaVar.h;
                String obj8 = (p00Var.getText() == null || nm.O3(p00Var.getText(), null).length() == 0) ? null : p00Var.getText().toString();
                iaaVar.J.u(obj8, true, true);
                fba fbaVar = iaaVar.n;
                if (fbaVar != null) {
                    fbaVar.R1(null);
                    iaaVar.n.S1(TextUtils.isEmpty(obj8), true);
                }
                if (p00Var != null) {
                    p00Var.clearAnimation();
                    p00Var.animate().translationX(0.0f).setInterpolator(i63.h).start();
                }
                iaaVar.b(false);
                break;
            case 20:
                ((uba) this.b).k2 = editable.toString();
                uba ubaVar = (uba) this.b;
                if (!ubaVar.T1) {
                    String str7 = ubaVar.p2;
                    String str8 = ubaVar.k2;
                    if (str8 == null) {
                        str8 = "";
                    }
                    if (!TextUtils.equals(str7, str8)) {
                        ((uba) this.b).W0();
                        uba ubaVar2 = (uba) this.b;
                        String str9 = ubaVar2.k2;
                        ubaVar2.o2 = str9 != null && str9.length() > 0;
                    }
                    uba ubaVar3 = (uba) this.b;
                    String str10 = ubaVar3.A2;
                    String str11 = ubaVar3.k2;
                    if (!TextUtils.equals(str10, str11 != null ? str11 : "")) {
                        ((uba) this.b).V0();
                        uba ubaVar4 = (uba) this.b;
                        String str12 = ubaVar4.k2;
                        if (str12 != null && str12.length() > 3 && !TextUtils.isEmpty((String) mk7.w1(((uba) this.b).a).r4.X.g)) {
                            r14 = true;
                        }
                        ubaVar4.v2 = r14;
                    }
                    sba sbaVar = ((uba) this.b).r2;
                    nm.r(sbaVar);
                    nm.i3(sbaVar, 400L);
                    sba sbaVar2 = ((uba) this.b).C2;
                    nm.r(sbaVar2);
                    nm.i3(sbaVar2, 400L);
                }
                ((uba) this.b).i2.O(true);
                break;
            case 21:
                yca ycaVar = (yca) this.b;
                if (!ycaVar.h && (ubfVar = ycaVar.n) != null && editable != null) {
                    ubfVar.a(editable.toString());
                    break;
                }
                break;
            case 22:
                eea eeaVar = (eea) this.b;
                EditTextBoldCursor editTextBoldCursor2 = eeaVar.l1;
                ?? r3 = editable == null || editable.toString().isEmpty() || ".".equals(editable.toString());
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                eeaVar.A0(r3 == false ? uk.i(editable.toString(), eeaVar.x1.a) : uk.j(0L, eeaVar.x1.a), false, false, true);
                eeaVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 23:
                break;
            case 24:
                ujb ujbVar = (ujb) this.b;
                if (!ujbVar.n && (ubfVar2 = ujbVar.r) != null && editable != null) {
                    ubfVar2.a(editable.toString());
                    break;
                }
                break;
            case 25:
                mpb mpbVar = (mpb) this.b;
                kpb kpbVar = mpbVar.c;
                if (kpbVar != null && kpbVar.getVisibility() == 0) {
                    mpbVar.e();
                    break;
                }
                break;
            case 26:
                phe pheVar = (phe) this.b;
                if (!pheVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    vo voVar2 = pheVar.h;
                    if (length2 > 16) {
                        voVar2.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        voVar2.setText("");
                    }
                    ubf ubfVar3 = pheVar.w;
                    if (ubfVar3 != null) {
                        ubfVar3.a(trim);
                    }
                    dc7 dc7Var = pheVar.n;
                    if (dc7Var != null) {
                        dc7Var.M1 = true;
                        pheVar.c.O3(dc7Var, null, false, false, false);
                        break;
                    }
                }
                break;
            case 27:
                yoe yoeVar = (yoe) this.b;
                if (!yoeVar.L) {
                    if (yoeVar.a.length() <= 0) {
                        yoeVar.d.setText(yoeVar.K);
                        break;
                    } else {
                        String str13 = "https://" + yoeVar.getMessagesController().S2 + "/addtheme/" + ((Object) yoeVar.a.getText());
                        String a0 = fj6.a0("ThemeHelpLink", null, 2131743596, str13);
                        int indexOf3 = a0.indexOf(str13);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str13, (e) yoeVar), indexOf3, str13.length() + indexOf3, 33);
                        }
                        yoeVar.d.setText(TextUtils.concat(yoeVar.K, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 28:
                String trim2 = editable.toString().trim();
                cwe cweVar = (cwe) this.b;
                String str14 = cweVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    cweVar.n = str;
                } else {
                    cweVar.n = "";
                }
                if (!str14.equals(str)) {
                    r96 r96Var = new r96(1, null);
                    r96Var.a(cweVar.n);
                    xk9 xk9Var = cweVar.w;
                    if (xk9Var != null) {
                        xk9Var.b(r96Var, true);
                        break;
                    }
                }
                break;
            default:
                rye ryeVar = (rye) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                ryeVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    ryeVar.P = ryeVar.P.substring(1);
                }
                ryeVar.l(true);
                ryeVar.n();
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
                vm6 vm6Var = (vm6) obj;
                pm6 pm6Var = vm6Var.W;
                if (vm6Var.V) {
                    vm6Var.removeCallbacks(pm6Var);
                    pm6Var.run();
                    break;
                }
                break;
            case 6:
                pn6 pn6Var = (pn6) obj;
                nn6 nn6Var = pn6Var.y;
                if (pn6Var.x) {
                    pn6Var.removeCallbacks(nn6Var);
                    nn6Var.run();
                    break;
                }
                break;
            case 7:
                po6 po6Var = (po6) obj;
                co6 co6Var = po6Var.x0;
                if (po6Var.w0) {
                    po6Var.removeCallbacks(co6Var);
                    co6Var.run();
                    break;
                }
                break;
            case 13:
                r98 r98Var = (r98) obj;
                LinkedList linkedList = r98Var.c0;
                LinkedList linkedList2 = r98Var.b0;
                Drawable drawable = r98Var.a;
                if (drawable instanceof bp7) {
                    bp7 bp7Var = (bp7) drawable;
                    bp7Var.A = null;
                    bp7Var.A();
                    float f = bp7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        bp7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        bp7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            r98Var.a(bp7Var);
                            break;
                        } else {
                            linkedList2.offer(new kz6((Object) this, z, (Object) bp7Var, (byte) 8));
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
                gva gvaVar = (gva) obj;
                gvaVar.u();
                searchListener = gvaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(gvaVar.s);
                    break;
                }
                break;
            case 27:
                yoe yoeVar = (yoe) obj;
                if (!yoeVar.J) {
                    yoeVar.h0(yoeVar.a.getText().toString(), false);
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
