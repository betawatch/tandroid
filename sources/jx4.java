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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jx4 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jx4(Object obj, byte b) {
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
    /* JADX WARN: Type inference failed for: r14v10, types: [ox2] */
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
        ox2 ox2Var;
        boolean z2;
        ox2 ox2Var2;
        boolean z3;
        String str2;
        ox2 ox2Var3;
        ox2 ox2Var4;
        String obj2;
        xjf xjfVar;
        String obj3;
        int indexOf2;
        xjf xjfVar2;
        Editable editable2 = editable;
        int i = 4;
        ?? r14 = 0;
        switch (this.a) {
            case 0:
                String lowerCase = editable2.toString().trim().toLowerCase();
                sx4 sx4Var = (sx4) this.b;
                if (!lowerCase.equals(sx4Var.u1)) {
                    boolean z4 = sx4Var.O1 <= 0;
                    sx4Var.u1 = lowerCase;
                    sx4Var.A0();
                    h66 h66Var = sx4Var.M1;
                    if (h66Var != null) {
                        int i2 = sx4Var.C1;
                        if (!z4) {
                            i2 -= sx4Var.O1;
                        }
                        h66Var.g1(0, -i2);
                        break;
                    }
                }
                break;
            case 1:
                cy4 cy4Var = (cy4) this.b;
                cy4Var.y = editable2.toString();
                tx4 tx4Var = cy4Var.J;
                pm.r(tx4Var);
                pm.i3(tx4Var, 250L);
                cy4Var.m();
                break;
            case 2:
                bz4 bz4Var = (bz4) this.b;
                boolean z5 = editable2 == null || editable2.toString().isEmpty() || ".".equals(editable2.toString());
                if (!z5 && (indexOf = (obj = editable2.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable2.delete(indexOf + 3, obj.length());
                }
                bz4Var.A0(!z5 ? wk.i(editable2.toString(), bz4Var.z1.a) : wk.j(0L, bz4Var.z1.a), false, false, true);
                break;
            case 3:
                vb5 vb5Var = (vb5) this.b;
                xo xoVar = vb5Var.E1;
                vb5Var.o5.a(TextUtils.isEmpty(editable2), true);
                int codePointCount = Character.codePointCount(editable2, 0, editable2.length());
                int i3 = vb5Var.V1;
                String valueOf = codePointCount + 25 > i3 ? String.valueOf(i3 - codePointCount) : null;
                xoVar.a();
                xoVar.setText(valueOf);
                xoVar.setTextColor(codePointCount >= i3 ? -1280137 : -1);
                if (codePointCount > i3) {
                    yx0.H.a();
                    break;
                }
                break;
            case 4:
                qe5 qe5Var = (qe5) this.b;
                if (qe5Var.f.r.length() == 0) {
                    qe5Var.X = false;
                    qe5Var.W = false;
                    oe5 oe5Var = qe5Var.w;
                    if (oe5Var.n) {
                        oe5Var.n = false;
                        oe5Var.f();
                    }
                    qe5Var.w.L(null);
                    qe5Var.n.setFastScrollVisible(true);
                    qe5Var.n.setVerticalScrollBarEnabled(false);
                    qe5Var.C0(0);
                    break;
                } else {
                    oe5 oe5Var2 = qe5Var.w;
                    boolean z6 = oe5Var2.n;
                    if (!z6) {
                        qe5Var.X = true;
                        qe5Var.W = true;
                        if (!z6) {
                            oe5Var2.n = true;
                            oe5Var2.f();
                        }
                        qe5Var.n.setFastScrollVisible(false);
                        qe5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    qe5Var.w.L(qe5Var.f.r.getText().toString());
                    qe5Var.s.e(true, false);
                    break;
                }
            case 5:
                ((ue5) this.b).w.a(editable2.length() > 0, true);
                break;
            case 6:
                String trim = editable2.toString().trim();
                ef5 ef5Var = (ef5) this.b;
                gf5 gf5Var = ef5Var.h;
                if (ef5Var.c != 0) {
                    gf5Var.getConnectionsManager().cancelRequest(ef5Var.c, true);
                    ef5Var.c = 0;
                }
                f65 f65Var = ef5Var.d;
                if (f65Var != null) {
                    pm.r(f65Var);
                }
                ef5Var.e = null;
                if (!trim.isEmpty()) {
                    f65 f65Var2 = new f65(this, trim, (byte) 10);
                    ef5Var.d = f65Var2;
                    pm.i3(f65Var2, 300L);
                    break;
                } else {
                    gf5Var.p0(null);
                    break;
                }
            case 7:
                pe6 pe6Var = (pe6) this.b;
                if (!pe6Var.c) {
                    pe6Var.H = false;
                    pe6Var.y = editable2.toString();
                    pe6Var.e0(true);
                    break;
                }
                break;
            case 8:
            case 9:
            case 10:
                break;
            case 11:
                oj6 oj6Var = (oj6) this.b;
                HashMap hashMap = oj6Var.L;
                ArrayList arrayList = oj6Var.K;
                mj6 mj6Var = oj6Var.a;
                mj6 mj6Var2 = oj6Var.b;
                if (!oj6Var.O) {
                    oj6Var.O = true;
                    String i4 = x98.i(mj6Var.getText().toString(), false);
                    mj6Var.setText(i4);
                    if (i4.length() == 0) {
                        oj6Var.setCountryButtonText(null);
                        mj6Var2.setHintText((String) null);
                        oj6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i >= r15) {
                                    String substring = i4.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > r15) {
                                            String string = rd7.g1().getString("phone_code_last_matched_".concat(substring), r14);
                                            ox2Var2 = (ox2) op1.n(r15, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj4 = arrayList.get(i5);
                                                    i5++;
                                                    r14 = (ox2) obj4;
                                                    if (Objects.equals(r14.d, string)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            ox2Var2 = (ox2) list.get(0);
                                        }
                                        if (ox2Var2 == null) {
                                            String str3 = i4.substring(i) + mj6Var2.getText().toString();
                                            mj6Var.setText(substring);
                                            i4 = substring;
                                            str = str3;
                                            z = true;
                                        } else {
                                            i--;
                                            r14 = 0;
                                            r15 = 1;
                                        }
                                    }
                                    ox2Var2 = r14;
                                    if (ox2Var2 == null) {
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = i4.substring(1) + mj6Var2.getText().toString();
                                i4 = i4.substring(0, 1);
                                mj6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        ox2 ox2Var5 = null;
                        while (i7 < size2) {
                            Object obj5 = arrayList.get(i7);
                            i7++;
                            ox2 ox2Var6 = (ox2) obj5;
                            if (ox2Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (ox2Var6.c.equals(i4)) {
                                    if (ox2Var5 == null || !ox2Var5.c.equals(ox2Var6.c)) {
                                        i6 = i8;
                                    }
                                    ox2Var5 = ox2Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && ox2Var5 != null && str == null) {
                            str = i4.substring(ox2Var5.c.length()) + mj6Var2.getText().toString();
                            i4 = ox2Var5.c;
                            mj6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            ox2Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = rd7.g1().getString("phone_code_last_matched_" + i4, null);
                            ox2Var = (ox2) op1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (true) {
                                    if (i9 < size3) {
                                        Object obj6 = arrayList.get(i9);
                                        i9++;
                                        ox2 ox2Var7 = (ox2) obj6;
                                        if (Objects.equals(ox2Var7.d, string2)) {
                                            ox2Var = ox2Var7;
                                        }
                                    }
                                }
                            }
                        } else {
                            b = 0;
                            ox2Var = (ox2) list2.get(0);
                            if (ox2Var == null) {
                                oj6Var.N = true;
                                oj6Var.J = ox2Var;
                                oj6Var.u(i4, ox2Var);
                                oj6Var.I = b;
                            } else {
                                oj6Var.setCountryButtonText(null);
                                mj6Var2.setHintText((String) null);
                                oj6Var.I = (byte) 2;
                            }
                            if (!z) {
                                mj6Var.setSelection(mj6Var.getText().length());
                            }
                            if (str != null) {
                                mj6Var2.requestFocus();
                                mj6Var2.setText(str);
                                mj6Var2.setSelection(mj6Var2.length());
                            }
                            z2 = false;
                        }
                        b = 0;
                        if (ox2Var == null) {
                        }
                        if (!z) {
                        }
                        if (str != null) {
                        }
                        z2 = false;
                    }
                    oj6Var.O = z2;
                    break;
                }
                break;
            case 12:
                xk xkVar = xk.a;
                r77 r77Var = (r77) this.b;
                EditTextBoldCursor editTextBoldCursor = r77Var.o1;
                r77Var.C0((editable2 == null || editable2.toString().isEmpty()) ? wk.j(0L, xkVar) : wk.i(editable2.toString(), xkVar), false, false, true);
                r77Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                break;
            case 13:
                xm7 xm7Var = (xm7) this.b;
                HashMap hashMap2 = xm7Var.u1;
                ArrayList arrayList2 = xm7Var.t1;
                if (!xm7Var.w1) {
                    xm7Var.w1 = true;
                    String i10 = x98.i(xm7Var.G1.getText().toString(), false);
                    xm7Var.G1.setText(i10);
                    if (i10.length() == 0) {
                        xm7Var.B0(null);
                        xm7Var.I1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i10.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        ox2Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = rd7.g1().getString("phone_code_last_matched_".concat(substring2), null);
                                        ox2Var4 = (ox2) op1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj7 = arrayList2.get(i11);
                                                    i11++;
                                                    ox2 ox2Var8 = (ox2) obj7;
                                                    if (Objects.equals(ox2Var8.d, string3)) {
                                                        ox2Var4 = ox2Var8;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        ox2Var4 = (ox2) list3.get(0);
                                    }
                                    if (ox2Var4 != null) {
                                        String str4 = i10.substring(i) + xm7Var.I1.getText().toString();
                                        xm7Var.G1.setText(substring2);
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
                                str2 = i10.substring(1) + xm7Var.I1.getText().toString();
                                wm7 wm7Var = xm7Var.G1;
                                i10 = i10.substring(0, 1);
                                wm7Var.setText(i10);
                            }
                        } else {
                            z3 = false;
                            str2 = null;
                        }
                        int size5 = arrayList2.size();
                        int i12 = 0;
                        int i13 = 0;
                        ox2 ox2Var9 = null;
                        while (i13 < size5) {
                            Object obj8 = arrayList2.get(i13);
                            i13++;
                            ox2 ox2Var10 = (ox2) obj8;
                            if (ox2Var10.c.startsWith(i10)) {
                                i12++;
                                if (ox2Var10.c.equals(i10)) {
                                    ox2Var9 = ox2Var10;
                                }
                            }
                        }
                        if (i12 == 1 && ox2Var9 != null && str2 == null) {
                            str2 = i10.substring(ox2Var9.c.length()) + xm7Var.I1.getText().toString();
                            wm7 wm7Var2 = xm7Var.G1;
                            String str5 = ox2Var9.c;
                            wm7Var2.setText(str5);
                            i10 = str5;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            ox2Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = rd7.g1().getString("phone_code_last_matched_" + i10, null);
                            ox2Var3 = (ox2) op1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj9 = arrayList2.get(i14);
                                        i14++;
                                        ox2 ox2Var11 = (ox2) obj9;
                                        if (Objects.equals(ox2Var11.d, string4)) {
                                            ox2Var3 = ox2Var11;
                                        }
                                    }
                                }
                            }
                        } else {
                            ox2Var3 = (ox2) list4.get(0);
                        }
                        if (ox2Var3 != null) {
                            xm7Var.y1 = true;
                            xm7Var.C0(i10, ox2Var3);
                        } else {
                            xm7Var.B0(null);
                            xm7Var.I1.setHintText((String) null);
                        }
                        if (!z3) {
                            wm7 wm7Var3 = xm7Var.G1;
                            wm7Var3.setSelection(wm7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            xm7Var.I1.requestFocus();
                            xm7Var.I1.setText(str2);
                            wm7 wm7Var4 = xm7Var.I1;
                            wm7Var4.setSelection(wm7Var4.length());
                        }
                    }
                    xm7Var.w1 = false;
                    xm7Var.H0();
                    break;
                }
                break;
            case 14:
                eo7 eo7Var = (eo7) this.b;
                if (eo7Var.Q) {
                    eo7Var.T1(editable2.toString().trim());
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
                        ((ax7) this.b).A0(r6 ? 0L : i15.b);
                        break;
                    }
                }
                break;
            case 16:
                bx7 bx7Var = (bx7) this.b;
                obj2 = editable2 != null ? editable2.toString() : "";
                int indexOf4 = obj2.indexOf(46);
                if (!bx7Var.v1 && indexOf4 >= 0 && (obj2.length() - indexOf4) - 1 > 2) {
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
                    bx7Var.z0(r10);
                    break;
                }
                break;
            case 17:
                q28 q28Var = (q28) this.b;
                if (q28Var.r.length() == 4 && yda.p == 0) {
                    q28Var.n(false);
                    break;
                }
                break;
            case 18:
                ub8 ub8Var = ((wb8) this.b).w0;
                if (ub8Var != null) {
                    ub8Var.l(editable2);
                    break;
                }
                break;
            case 19:
                nj8 nj8Var = (nj8) this.b;
                int length = nj8Var.a.getText().length();
                wn0 wn0Var = nj8Var.L;
                int i17 = nj8Var.y;
                wn0Var.a(length > (i17 * 7) / 10, true);
                nj8Var.M.a(length > i17, true);
                nj8Var.f.l(Integer.toString(i17 - length), false);
                break;
            case 20:
                if9 if9Var = (if9) this.b;
                if (if9Var.c2 != null) {
                    if9Var.c2 = null;
                    if9Var.Z1.i(md6.M0(2131754012, null), true, true);
                    jgf jgfVar = if9Var.T1;
                    if (jgfVar != null) {
                        jgfVar.O(true);
                    }
                }
                if9Var.U0();
                break;
            case 21:
                kg9 kg9Var = (kg9) this.b;
                if (!kg9Var.m2 && kg9Var.i2 != null) {
                    if (kg9Var.u2 && editable2.length() > 0) {
                        gqg.o(editable, 0, editable2.length(), 1, true, kg9Var.B2);
                        editable2 = editable;
                    }
                    if (!kg9Var.r2 && !kg9Var.n2 && !kg9Var.o2) {
                        kg9Var.m2 = true;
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
                        kg9Var.m2 = false;
                        jg9 jg9Var = kg9Var.i2;
                        if (!z7) {
                            jg9Var.m1(editable2);
                            break;
                        } else {
                            jg9Var.E1(kg9Var);
                            break;
                        }
                    } else {
                        kg9Var.i2.m1(editable2);
                        break;
                    }
                }
                break;
            case 22:
                tv9 tv9Var = (tv9) this.b;
                ImageView imageView = tv9Var.b;
                yc ycVar = tv9Var.d;
                int i18 = ycVar.length() > 0 ? 1 : 0;
                if (i18 != (imageView.getAlpha() == 0.0f ? 0 : 1)) {
                    imageView.animate().alpha(i18 != 0 ? 1.0f : 0.0f).setDuration(150L).scaleX(i18 != 0 ? 1.0f : 0.1f).scaleY(i18 == 0 ? 0.1f : 1.0f).start();
                }
                tv9Var.a(ycVar.getText().toString());
                break;
            case 23:
                break;
            case 24:
                wz9 wz9Var = (wz9) this.b;
                k00 k00Var = wz9Var.h;
                String obj10 = (k00Var.getText() == null || pm.O3(k00Var.getText(), null).length() == 0) ? null : k00Var.getText().toString();
                wz9Var.J.u(obj10, true, true);
                s0a s0aVar = wz9Var.n;
                if (s0aVar != null) {
                    s0aVar.R1(null);
                    wz9Var.n.S1(TextUtils.isEmpty(obj10), true);
                }
                if (k00Var != null) {
                    k00Var.clearAnimation();
                    k00Var.animate().translationX(0.0f).setInterpolator(q33.h).start();
                }
                wz9Var.b(false);
                break;
            case 25:
                ((h1a) this.b).k2 = editable2.toString();
                h1a h1aVar = (h1a) this.b;
                if (!h1aVar.T1) {
                    String str6 = h1aVar.p2;
                    String str7 = h1aVar.k2;
                    if (str7 == null) {
                        str7 = "";
                    }
                    if (!TextUtils.equals(str6, str7)) {
                        ((h1a) this.b).W0();
                        h1a h1aVar2 = (h1a) this.b;
                        String str8 = h1aVar2.k2;
                        h1aVar2.o2 = str8 != null && str8.length() > 0;
                    }
                    h1a h1aVar3 = (h1a) this.b;
                    String str9 = h1aVar3.A2;
                    String str10 = h1aVar3.k2;
                    if (!TextUtils.equals(str9, str10 != null ? str10 : "")) {
                        ((h1a) this.b).V0();
                        h1a h1aVar4 = (h1a) this.b;
                        String str11 = h1aVar4.k2;
                        if (str11 != null && str11.length() > 3 && !TextUtils.isEmpty((String) rd7.w1(((h1a) this.b).a).r4.X.g)) {
                            r6 = true;
                        }
                        h1aVar4.v2 = r6;
                    }
                    f1a f1aVar = ((h1a) this.b).r2;
                    pm.r(f1aVar);
                    pm.i3(f1aVar, 400L);
                    f1a f1aVar2 = ((h1a) this.b).C2;
                    pm.r(f1aVar2);
                    pm.i3(f1aVar2, 400L);
                }
                ((h1a) this.b).i2.O(true);
                break;
            case 26:
                m2a m2aVar = (m2a) this.b;
                if (!m2aVar.h && (xjfVar = m2aVar.n) != null && editable2 != null) {
                    xjfVar.a(editable2.toString());
                    break;
                }
                break;
            case 27:
                q3a q3aVar = (q3a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = q3aVar.l1;
                boolean z8 = editable2 == null || editable2.toString().isEmpty() || ".".equals(editable2.toString());
                if (!z8 && (indexOf2 = (obj3 = editable2.toString()).indexOf(46)) >= 0 && (obj3.length() - indexOf2) - 1 > 2) {
                    editable2.delete(indexOf2 + 3, obj3.length());
                }
                q3aVar.A0(!z8 ? wk.i(editable2.toString(), q3aVar.x1.a) : wk.j(0L, q3aVar.x1.a), false, false, true);
                q3aVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                break;
            case 28:
                break;
            default:
                g7b g7bVar = (g7b) this.b;
                if (!g7bVar.n && (xjfVar2 = g7bVar.r) != null && editable2 != null) {
                    xjfVar2.a(editable2.toString());
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        jg9 jg9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                zg6 zg6Var = (zg6) obj;
                tg6 tg6Var = zg6Var.W;
                if (zg6Var.V) {
                    zg6Var.removeCallbacks(tg6Var);
                    tg6Var.run();
                    break;
                }
                break;
            case 9:
                th6 th6Var = (th6) obj;
                rh6 rh6Var = th6Var.y;
                if (th6Var.x) {
                    th6Var.removeCallbacks(rh6Var);
                    rh6Var.run();
                    break;
                }
                break;
            case 10:
                ui6 ui6Var = (ui6) obj;
                hi6 hi6Var = ui6Var.x0;
                if (ui6Var.w0) {
                    ui6Var.removeCallbacks(hi6Var);
                    hi6Var.run();
                    break;
                }
                break;
            case 17:
                q28 q28Var = (q28) obj;
                LinkedList linkedList = q28Var.c0;
                LinkedList linkedList2 = q28Var.b0;
                Drawable drawable = q28Var.a;
                if (drawable instanceof gi7) {
                    gi7 gi7Var = (gi7) drawable;
                    gi7Var.A = null;
                    gi7Var.A();
                    float f = gi7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        gi7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        gi7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            q28Var.a(gi7Var);
                            break;
                        } else {
                            linkedList2.offer(new pq6((Object) this, z, (Object) gi7Var, (byte) 8));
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
                kg9 kg9Var = (kg9) obj;
                if (!kg9Var.m2 && (jg9Var = kg9Var.i2) != null) {
                    jg9Var.u(i2, i3);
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
                kg9 kg9Var = (kg9) obj;
                if (i2 > 0 && i3 == 0) {
                    kg9Var.C2 = SystemClock.uptimeMillis();
                }
                kg9Var.z2 = true;
                kg9Var.O();
                kg9Var.setLongClickable(kg9Var.length() == 0);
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
                sja sjaVar = (sja) obj;
                sjaVar.u();
                searchListener = sjaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(sjaVar.s);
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
