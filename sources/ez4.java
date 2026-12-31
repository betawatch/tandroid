// default package

import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ez4 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ez4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0604 A[LOOP:5: B:320:0x059a->B:335:0x0604, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x05e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x06ea  */
    /* JADX WARN: Type inference failed for: r11v17, types: [android.content.SharedPreferences] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v10, types: [oy2] */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void afterTextChanged(Editable editable) {
        String obj;
        int indexOf;
        boolean z;
        String str;
        byte b;
        oy2 oy2Var;
        boolean z2;
        oy2 oy2Var2;
        boolean z3;
        String str2;
        oy2 oy2Var3;
        oy2 oy2Var4;
        String obj2;
        yjf yjfVar;
        String obj3;
        int indexOf2;
        yjf yjfVar2;
        Editable editable2 = editable;
        int i = 4;
        ?? r14 = 0;
        switch (this.a) {
            case 0:
                String lowerCase = editable2.toString().trim().toLowerCase();
                nz4 nz4Var = (nz4) this.b;
                if (!lowerCase.equals(nz4Var.u1)) {
                    boolean z4 = nz4Var.O1 <= 0;
                    nz4Var.u1 = lowerCase;
                    nz4Var.z0();
                    l86 l86Var = nz4Var.M1;
                    if (l86Var != null) {
                        int i2 = nz4Var.C1;
                        if (!z4) {
                            i2 -= nz4Var.O1;
                        }
                        l86Var.g1(0, -i2);
                        break;
                    }
                }
                break;
            case 1:
                xz4 xz4Var = (xz4) this.b;
                xz4Var.y = editable2.toString();
                oz4 oz4Var = xz4Var.J;
                pm.r(oz4Var);
                pm.i3(oz4Var, 250L);
                xz4Var.m();
                break;
            case 2:
                x05 x05Var = (x05) this.b;
                boolean z5 = editable2 == null || editable2.toString().isEmpty() || ".".equals(editable2.toString());
                if (!z5 && (indexOf = (obj = editable2.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable2.delete(indexOf + 3, obj.length());
                }
                x05Var.z0(!z5 ? wk.i(editable2.toString(), x05Var.z1.a) : wk.j(0L, x05Var.z1.a), false, false, true);
                break;
            case 3:
                rd5 rd5Var = (rd5) this.b;
                xo xoVar = rd5Var.E1;
                rd5Var.o5.a(TextUtils.isEmpty(editable2), true);
                int codePointCount = Character.codePointCount(editable2, 0, editable2.length());
                int i3 = rd5Var.V1;
                String valueOf = codePointCount + 25 > i3 ? String.valueOf(i3 - codePointCount) : null;
                xoVar.a();
                xoVar.setText(valueOf);
                xoVar.setTextColor(codePointCount >= i3 ? -1280137 : -1);
                if (codePointCount > i3) {
                    dy0.H.a();
                    break;
                }
                break;
            case 4:
                mg5 mg5Var = (mg5) this.b;
                if (mg5Var.f.r.length() == 0) {
                    mg5Var.X = false;
                    mg5Var.W = false;
                    kg5 kg5Var = mg5Var.w;
                    if (kg5Var.n) {
                        kg5Var.n = false;
                        kg5Var.f();
                    }
                    mg5Var.w.L(null);
                    mg5Var.n.setFastScrollVisible(true);
                    mg5Var.n.setVerticalScrollBarEnabled(false);
                    mg5Var.B0(0);
                    break;
                } else {
                    kg5 kg5Var2 = mg5Var.w;
                    boolean z6 = kg5Var2.n;
                    if (!z6) {
                        mg5Var.X = true;
                        mg5Var.W = true;
                        if (!z6) {
                            kg5Var2.n = true;
                            kg5Var2.f();
                        }
                        mg5Var.n.setFastScrollVisible(false);
                        mg5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    mg5Var.w.L(mg5Var.f.r.getText().toString());
                    mg5Var.s.e(true, false);
                    break;
                }
            case 5:
                ((qg5) this.b).w.a(editable2.length() > 0, true);
                break;
            case 6:
                String trim = editable2.toString().trim();
                ah5 ah5Var = (ah5) this.b;
                ch5 ch5Var = ah5Var.h;
                if (ah5Var.c != 0) {
                    ch5Var.getConnectionsManager().cancelRequest(ah5Var.c, true);
                    ah5Var.c = 0;
                }
                b85 b85Var = ah5Var.d;
                if (b85Var != null) {
                    pm.r(b85Var);
                }
                ah5Var.e = null;
                if (!trim.isEmpty()) {
                    b85 b85Var2 = new b85(this, trim, (byte) 10);
                    ah5Var.d = b85Var2;
                    pm.i3(b85Var2, 300L);
                    break;
                } else {
                    ch5Var.p0(null);
                    break;
                }
            case 7:
                ug6 ug6Var = (ug6) this.b;
                if (!ug6Var.c) {
                    ug6Var.H = false;
                    ug6Var.y = editable2.toString();
                    ug6Var.e0(true);
                    break;
                }
                break;
            case 8:
            case 9:
            case 10:
                break;
            case 11:
                sl6 sl6Var = (sl6) this.b;
                HashMap hashMap = sl6Var.L;
                ArrayList arrayList = sl6Var.K;
                ql6 ql6Var = sl6Var.a;
                ql6 ql6Var2 = sl6Var.b;
                if (!sl6Var.O) {
                    sl6Var.O = true;
                    String i4 = oc8.i(ql6Var.getText().toString(), false);
                    ql6Var.setText(i4);
                    if (i4.length() == 0) {
                        sl6Var.setCountryButtonText(null);
                        ql6Var2.setHintText((String) null);
                        sl6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i >= r15) {
                                    String substring = i4.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r15) {
                                            String string = gg7.g1().getString("phone_code_last_matched_".concat(substring), r14);
                                            oy2Var2 = (oy2) vp1.n(r15, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj4 = arrayList.get(i5);
                                                    i5++;
                                                    r14 = (oy2) obj4;
                                                    if (Objects.equals(r14.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            oy2Var2 = (oy2) list.get(0);
                                        }
                                        if (oy2Var2 == null) {
                                            String str3 = i4.substring(i) + ql6Var2.getText().toString();
                                            ql6Var.setText(substring);
                                            i4 = substring;
                                            str = str3;
                                            z = true;
                                        } else {
                                            i--;
                                            r14 = 0;
                                            r15 = 1;
                                        }
                                    }
                                    oy2Var2 = r14;
                                    if (oy2Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = i4.substring(1) + ql6Var2.getText().toString();
                                i4 = i4.substring(0, 1);
                                ql6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        oy2 oy2Var5 = null;
                        while (i7 < size2) {
                            Object obj5 = arrayList.get(i7);
                            i7++;
                            oy2 oy2Var6 = (oy2) obj5;
                            if (oy2Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (oy2Var6.c.equals(i4)) {
                                    if (oy2Var5 == null || !oy2Var5.c.equals(oy2Var6.c)) {
                                        i6 = i8;
                                    }
                                    oy2Var5 = oy2Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && oy2Var5 != null && str == null) {
                            str = i4.substring(oy2Var5.c.length()) + ql6Var2.getText().toString();
                            i4 = oy2Var5.c;
                            ql6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            oy2Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = gg7.g1().getString("phone_code_last_matched_" + i4, null);
                            oy2Var = (oy2) vp1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (true) {
                                    if (i9 < size3) {
                                        Object obj6 = arrayList.get(i9);
                                        i9++;
                                        oy2 oy2Var7 = (oy2) obj6;
                                        if (Objects.equals(oy2Var7.d, string2)) {
                                            oy2Var = oy2Var7;
                                        }
                                    }
                                }
                            }
                        } else {
                            b = 0;
                            oy2Var = (oy2) list2.get(0);
                            if (oy2Var == null) {
                                sl6Var.N = true;
                                sl6Var.J = oy2Var;
                                sl6Var.u(i4, oy2Var);
                                sl6Var.I = b;
                            } else {
                                sl6Var.setCountryButtonText(null);
                                ql6Var2.setHintText((String) null);
                                sl6Var.I = (byte) 2;
                            }
                            if (!z) {
                                ql6Var.setSelection(ql6Var.getText().length());
                            }
                            if (str != null) {
                                ql6Var2.requestFocus();
                                ql6Var2.setText(str);
                                ql6Var2.setSelection(ql6Var2.length());
                            }
                            z2 = false;
                        }
                        b = 0;
                        if (oy2Var == null) {
                        }
                        if (!z) {
                        }
                        if (str != null) {
                        }
                        z2 = false;
                    }
                    sl6Var.O = z2;
                    break;
                }
                break;
            case 12:
                xk xkVar = xk.a;
                ga7 ga7Var = (ga7) this.b;
                EditTextBoldCursor editTextBoldCursor = ga7Var.o1;
                ga7Var.B0((editable2 == null || editable2.toString().isEmpty()) ? wk.j(0L, xkVar) : wk.i(editable2.toString(), xkVar), false, false, true);
                ga7Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 13:
                kp7 kp7Var = (kp7) this.b;
                HashMap hashMap2 = kp7Var.u1;
                ArrayList arrayList2 = kp7Var.t1;
                if (!kp7Var.w1) {
                    kp7Var.w1 = true;
                    String i10 = oc8.i(kp7Var.G1.getText().toString(), false);
                    kp7Var.G1.setText(i10);
                    if (i10.length() == 0) {
                        kp7Var.A0(null);
                        kp7Var.I1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i10.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        oy2Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = gg7.g1().getString("phone_code_last_matched_".concat(substring2), null);
                                        oy2Var4 = (oy2) vp1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj7 = arrayList2.get(i11);
                                                    i11++;
                                                    oy2 oy2Var8 = (oy2) obj7;
                                                    if (Objects.equals(oy2Var8.d, string3)) {
                                                        oy2Var4 = oy2Var8;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        oy2Var4 = (oy2) list3.get(0);
                                    }
                                    if (oy2Var4 != null) {
                                        String str4 = i10.substring(i) + kp7Var.I1.getText().toString();
                                        kp7Var.G1.setText(substring2);
                                        str2 = str4;
                                        i10 = substring2;
                                        z3 = true;
                                    } else {
                                        i--;
                                    }
                                } else {
                                    z3 = false;
                                    str2 = null;
                                }
                            }
                            if (!z3) {
                                str2 = i10.substring(1) + kp7Var.I1.getText().toString();
                                jp7 jp7Var = kp7Var.G1;
                                i10 = i10.substring(0, 1);
                                jp7Var.setText(i10);
                            }
                        } else {
                            z3 = false;
                            str2 = null;
                        }
                        int size5 = arrayList2.size();
                        int i12 = 0;
                        int i13 = 0;
                        oy2 oy2Var9 = null;
                        while (i13 < size5) {
                            Object obj8 = arrayList2.get(i13);
                            i13++;
                            oy2 oy2Var10 = (oy2) obj8;
                            if (oy2Var10.c.startsWith(i10)) {
                                i12++;
                                if (oy2Var10.c.equals(i10)) {
                                    oy2Var9 = oy2Var10;
                                }
                            }
                        }
                        if (i12 == 1 && oy2Var9 != null && str2 == null) {
                            str2 = i10.substring(oy2Var9.c.length()) + kp7Var.I1.getText().toString();
                            jp7 jp7Var2 = kp7Var.G1;
                            String str5 = oy2Var9.c;
                            jp7Var2.setText(str5);
                            i10 = str5;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            oy2Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = gg7.g1().getString("phone_code_last_matched_" + i10, null);
                            oy2Var3 = (oy2) vp1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj9 = arrayList2.get(i14);
                                        i14++;
                                        oy2 oy2Var11 = (oy2) obj9;
                                        if (Objects.equals(oy2Var11.d, string4)) {
                                            oy2Var3 = oy2Var11;
                                        }
                                    }
                                }
                            }
                        } else {
                            oy2Var3 = (oy2) list4.get(0);
                        }
                        if (oy2Var3 != null) {
                            kp7Var.y1 = true;
                            kp7Var.B0(i10, oy2Var3);
                        } else {
                            kp7Var.A0(null);
                            kp7Var.I1.setHintText((String) null);
                        }
                        if (!z3) {
                            jp7 jp7Var3 = kp7Var.G1;
                            jp7Var3.setSelection(jp7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            kp7Var.I1.requestFocus();
                            kp7Var.I1.setText(str2);
                            jp7 jp7Var4 = kp7Var.I1;
                            jp7Var4.setSelection(jp7Var4.length());
                        }
                    }
                    kp7Var.w1 = false;
                    kp7Var.H0();
                    break;
                }
                break;
            case 14:
                rq7 rq7Var = (rq7) this.b;
                if (rq7Var.Q) {
                    rq7Var.T1(editable2.toString().trim());
                    break;
                }
                break;
            case 15:
                obj2 = editable2 != null ? editable2.toString() : "";
                int indexOf3 = obj2.indexOf(46);
                if (indexOf3 >= 0 && (obj2.length() - indexOf3) - 1 > 2) {
                    editable2.delete(indexOf3 + 3, obj2.length());
                    break;
                } else {
                    r6 = obj2.isEmpty() || ".".equals(obj2);
                    wk i15 = r6 ? null : wk.i(obj2, xk.b);
                    if (!r6 && i15 == null) {
                        editable2.delete(obj2.length() - 1, obj2.length());
                        break;
                    } else {
                        ((qz7) this.b).z0(r6 ? 0L : i15.b);
                        break;
                    }
                }
                break;
            case 16:
                rz7 rz7Var = (rz7) this.b;
                obj2 = editable2 != null ? editable2.toString() : "";
                int indexOf4 = obj2.indexOf(46);
                if (!rz7Var.v1 && indexOf4 >= 0 && (obj2.length() - indexOf4) - 1 > 2) {
                    editable2.delete(indexOf4 + 3, obj2.length());
                    break;
                } else {
                    r6 = obj2.isEmpty() || ".".equals(obj2);
                    wk i16 = r6 ? null : wk.i(obj2, xk.b);
                    if (!r6) {
                        if (i16 == null) {
                            editable2.delete(obj2.length() - 1, obj2.length());
                            break;
                        } else {
                            r10 = i16.b;
                        }
                    }
                    rz7Var.y0(r10);
                    break;
                }
                break;
            case 17:
                g58 g58Var = (g58) this.b;
                if (g58Var.r.length() == 4 && oia.p == 0) {
                    g58Var.n(false);
                    break;
                }
                break;
            case 18:
                ne8 ne8Var = ((pe8) this.b).w0;
                if (ne8Var != null) {
                    ne8Var.y(editable2);
                    break;
                }
                break;
            case 19:
                hm8 hm8Var = (hm8) this.b;
                int length = hm8Var.a.getText().length();
                zn0 zn0Var = hm8Var.L;
                int i17 = hm8Var.y;
                zn0Var.a(length > (i17 * 7) / 10, true);
                hm8Var.M.a(length > i17, true);
                hm8Var.f.l(Integer.toString(i17 - length), false);
                break;
            case 20:
                dj9 dj9Var = (dj9) this.b;
                if (dj9Var.c2 != null) {
                    dj9Var.c2 = null;
                    dj9Var.Z1.i(rf6.M0(2131754012, null), true, true);
                    kgf kgfVar = dj9Var.T1;
                    if (kgfVar != null) {
                        kgfVar.O(true);
                    }
                }
                dj9Var.U0();
                break;
            case 21:
                gk9 gk9Var = (gk9) this.b;
                if (!gk9Var.m2 && gk9Var.i2 != null) {
                    if (gk9Var.u2 && editable2.length() > 0) {
                        eq9.o(editable, 0, editable2.length(), 1, true, gk9Var.B2);
                        editable2 = editable;
                    }
                    if (!gk9Var.r2 && !gk9Var.n2 && !gk9Var.o2) {
                        gk9Var.m2 = true;
                        int length2 = editable2.length() - 1;
                        boolean z7 = false;
                        while (length2 >= 0) {
                            if (editable2.charAt(length2) == '\n') {
                                editable2.delete(length2, length2 + 1);
                                z7 = true;
                            }
                            length2--;
                            z7 = z7;
                        }
                        gk9Var.m2 = false;
                        fk9 fk9Var = gk9Var.i2;
                        if (!z7) {
                            fk9Var.R0(editable2);
                            break;
                        } else {
                            fk9Var.T0(gk9Var);
                            break;
                        }
                    } else {
                        gk9Var.i2.R0(editable2);
                        break;
                    }
                }
                break;
            case 22:
                d0a d0aVar = (d0a) this.b;
                ImageView imageView = d0aVar.b;
                yc ycVar = d0aVar.d;
                int i18 = ycVar.length() > 0 ? 1 : 0;
                if (i18 != (imageView.getAlpha() == 0.0f ? 0 : 1)) {
                    imageView.animate().alpha(i18 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(i18 != 0 ? 1.0f : 0.1f).scaleY(i18 == 0 ? 0.1f : 1.0f).start();
                }
                d0aVar.a(ycVar.getText().toString());
                break;
            case 23:
                break;
            case 24:
                h4a h4aVar = (h4a) this.b;
                l00 l00Var = h4aVar.h;
                String obj10 = (l00Var.getText() == null || pm.O3(l00Var.getText(), null).length() == 0) ? null : l00Var.getText().toString();
                h4aVar.J.u(obj10, true, true);
                f5a f5aVar = h4aVar.n;
                if (f5aVar != null) {
                    f5aVar.R1(null);
                    h4aVar.n.S1(TextUtils.isEmpty(obj10), true);
                }
                if (l00Var != null) {
                    l00Var.clearAnimation();
                    l00Var.animate().translationX(0.0f).setInterpolator(t43.h).start();
                }
                h4aVar.b(false);
                break;
            case 25:
                ((u5a) this.b).k2 = editable2.toString();
                u5a u5aVar = (u5a) this.b;
                if (!u5aVar.T1) {
                    String str6 = u5aVar.p2;
                    String str7 = u5aVar.k2;
                    if (str7 == null) {
                        str7 = "";
                    }
                    if (!TextUtils.equals(str6, str7)) {
                        ((u5a) this.b).W0();
                        u5a u5aVar2 = (u5a) this.b;
                        String str8 = u5aVar2.k2;
                        u5aVar2.o2 = str8 != null && str8.length() > 0;
                    }
                    u5a u5aVar3 = (u5a) this.b;
                    String str9 = u5aVar3.A2;
                    String str10 = u5aVar3.k2;
                    if (!TextUtils.equals(str9, str10 != null ? str10 : "")) {
                        ((u5a) this.b).V0();
                        u5a u5aVar4 = (u5a) this.b;
                        String str11 = u5aVar4.k2;
                        if (str11 != null && str11.length() > 3 && !TextUtils.isEmpty((String) gg7.w1(((u5a) this.b).a).r4.X.g)) {
                            r6 = true;
                        }
                        u5aVar4.v2 = r6;
                    }
                    s5a s5aVar = ((u5a) this.b).r2;
                    pm.r(s5aVar);
                    pm.i3(s5aVar, 400L);
                    s5a s5aVar2 = ((u5a) this.b).C2;
                    pm.r(s5aVar2);
                    pm.i3(s5aVar2, 400L);
                }
                ((u5a) this.b).i2.O(true);
                break;
            case 26:
                y6a y6aVar = (y6a) this.b;
                if (!y6aVar.h && (yjfVar = y6aVar.n) != null && editable2 != null) {
                    yjfVar.a(editable2.toString());
                    break;
                }
                break;
            case 27:
                c8a c8aVar = (c8a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = c8aVar.l1;
                boolean z8 = editable2 == null || editable2.toString().isEmpty() || ".".equals(editable2.toString());
                if (!z8 && (indexOf2 = (obj3 = editable2.toString()).indexOf(46)) >= 0 && (obj3.length() - indexOf2) - 1 > 2) {
                    editable2.delete(indexOf2 + 3, obj3.length());
                }
                c8aVar.z0(!z8 ? wk.i(editable2.toString(), c8aVar.x1.a) : wk.j(0L, c8aVar.x1.a), false, false, true);
                c8aVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 28:
                break;
            default:
                qcb qcbVar = (qcb) this.b;
                if (!qcbVar.n && (yjfVar2 = qcbVar.r) != null && editable2 != null) {
                    yjfVar2.a(editable2.toString());
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        fk9 fk9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ej6 ej6Var = (ej6) obj;
                yi6 yi6Var = ej6Var.W;
                if (ej6Var.V) {
                    ej6Var.removeCallbacks(yi6Var);
                    yi6Var.run();
                    break;
                }
                break;
            case 9:
                yj6 yj6Var = (yj6) obj;
                wj6 wj6Var = yj6Var.y;
                if (yj6Var.x) {
                    yj6Var.removeCallbacks(wj6Var);
                    wj6Var.run();
                    break;
                }
                break;
            case 10:
                yk6 yk6Var = (yk6) obj;
                lk6 lk6Var = yk6Var.x0;
                if (yk6Var.w0) {
                    yk6Var.removeCallbacks(lk6Var);
                    lk6Var.run();
                    break;
                }
                break;
            case 17:
                g58 g58Var = (g58) obj;
                LinkedList linkedList = g58Var.c0;
                LinkedList linkedList2 = g58Var.b0;
                Drawable drawable = g58Var.a;
                if (drawable instanceof vk7) {
                    vk7 vk7Var = (vk7) drawable;
                    vk7Var.A = null;
                    vk7Var.A();
                    float f = vk7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        vk7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        vk7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            g58Var.a(vk7Var);
                            break;
                        } else {
                            linkedList2.offer(new pv6((Object) this, z, (Object) vk7Var, (byte) 8));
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
            case 21:
                gk9 gk9Var = (gk9) obj;
                if (!gk9Var.m2 && (fk9Var = gk9Var.i2) != null) {
                    fk9Var.s(i2, i3);
                    break;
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
            case 21:
                gk9 gk9Var = (gk9) obj;
                if (i2 > 0 && i3 == 0) {
                    gk9Var.C2 = SystemClock.uptimeMillis();
                }
                gk9Var.z2 = true;
                gk9Var.O();
                gk9Var.setLongClickable(gk9Var.length() == 0);
                break;
            case 23:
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
            case 28:
                poa poaVar = (poa) obj;
                poaVar.u();
                searchListener = poaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(poaVar.s);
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
