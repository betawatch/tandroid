// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sa2 extends AccessibilityNodeProvider {
    public final nb2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public sa2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i == 5000) {
            return null;
        }
        nb2 nb2Var = this.a;
        if (z) {
            int i2 = i - 3000;
            CharSequence charSequence = nb2Var.W5.z;
            if (!(charSequence instanceof Spannable) || i2 < 0) {
                return null;
            }
            Spannable spannable = (Spannable) charSequence;
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(0, spannable.length(), ClickableSpan.class);
            if (clickableSpanArr.length > i2) {
                return clickableSpanArr[i2];
            }
            return null;
        }
        int i3 = i - 2000;
        CharSequence charSequence2 = nb2Var.W5.v;
        if (!(charSequence2 instanceof Spannable) || i3 < 0) {
            return null;
        }
        Spannable spannable2 = (Spannable) charSequence2;
        ClickableSpan[] clickableSpanArr2 = (ClickableSpan[]) spannable2.getSpans(0, spannable2.length(), ClickableSpan.class);
        if (clickableSpanArr2.length > i3) {
            return clickableSpanArr2[i3];
        }
        return null;
    }

    public final wj9 b(int[] iArr, int i) {
        al9 al9Var;
        n57 n57Var = this.a.W5;
        if (n57Var == null || (al9Var = n57Var.z2) == null) {
            return null;
        }
        ArrayList arrayList = al9Var.g;
        int i2 = i - 6000;
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            wj9 wj9Var = (wj9) arrayList.get(i4);
            if (wj9Var.S()) {
                int C = wj9Var.C() + (wj9Var.r == null ? 0 : 1) + i3;
                if (i2 < C) {
                    iArr[0] = i2 - i3;
                    return wj9Var;
                }
                i3 = C;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x085b A[LOOP:3: B:101:0x0859->B:102:0x085b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x088d A[LOOP:4: B:112:0x088b->B:113:0x088d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0938  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0957  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0677 A[LOOP:11: B:405:0x0675->B:406:0x0677, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x07ea  */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        boolean z;
        boolean z2;
        String str;
        int i2;
        String S;
        ArrayList arrayList;
        String str2;
        int i3;
        boolean z3;
        ArrayList arrayList2;
        boolean z4;
        char c;
        boolean z5;
        long j;
        SpannableStringBuilder spannableStringBuilder;
        ArrayList arrayList3;
        StaticLayout[] staticLayoutArr;
        ArrayList arrayList4;
        AccessibilityNodeInfo accessibilityNodeInfo;
        ArrayList arrayList5;
        long j2;
        dsb dsbVar;
        al9 al9Var;
        sfc sfcVar;
        int i4;
        ArrayList<aqc> arrayList6;
        boolean z6;
        lfc lfcVar;
        String str3;
        int i5;
        String M0;
        byte b;
        String str4;
        int i6;
        StaticLayout staticLayout;
        String u;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        ArrayList arrayList7;
        int size;
        int i7;
        int size2;
        int i8;
        ob2 ob2Var;
        byte b2;
        n57 n57Var;
        al9 al9Var2;
        int i9;
        RectF rectF;
        ArrayList arrayList8;
        int size3;
        int i10;
        int[] iArr = {0, 0};
        nb2 nb2Var = this.a;
        nb2Var.getLocationOnScreen(iArr);
        ArrayList arrayList9 = nb2Var.W4;
        ArrayList arrayList10 = nb2Var.O5;
        StaticLayout[] staticLayoutArr2 = nb2Var.Y9;
        SparseArray sparseArray = nb2Var.kc;
        if (i != -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setSource(nb2Var, i);
            obtain.setParent(nb2Var);
            obtain.setPackageName(nb2Var.getContext().getPackageName());
            Rect rect = this.d;
            if (i == 5000) {
                w8d w8dVar = nb2Var.Va;
                if (w8dVar != null) {
                    obtain.setText(hif.r(w8dVar));
                    float f = nb2Var.O9;
                    int i11 = (int) f;
                    float f2 = nb2Var.P9;
                    rect.set(i11, (int) f2, (int) (f + nb2Var.M9), (int) (f2 + (nb2Var.C9 != null ? r4.getHeight() : 10)));
                    obtain.setBoundsInParent(rect);
                    if (sparseArray.get(i) == null) {
                        sparseArray.put(i, new Rect(rect));
                    }
                    rect.offset(iArr[0], iArr[1]);
                    obtain.setBoundsInScreen(rect);
                    obtain.setClassName("android.widget.TextView");
                    obtain.setEnabled(true);
                    obtain.setClickable(true);
                    obtain.setLongClickable(true);
                    obtain.addAction(16);
                    obtain.addAction(32);
                    z2 = true;
                }
                return null;
            }
            if (i >= 6000) {
                int[] iArr2 = {0};
                wj9 b3 = b(iArr2, i);
                if (b3 != null) {
                    obtain.setText(b3.y(iArr2[0]));
                    b3.x(iArr2[0], rect);
                    rect.offset(nb2Var.r0, nb2Var.x0);
                    obtain.setBoundsInParent(rect);
                    if (sparseArray.get(i) == null) {
                        sparseArray.put(i, new Rect(rect));
                    }
                    rect.offset(iArr[0], iArr[1]);
                    obtain.setBoundsInScreen(rect);
                    int i12 = iArr2[0];
                    boolean z7 = b3.r != null && i12 == 0;
                    if (z7) {
                        obtain.setClassName("android.widget.CheckBox");
                    } else if (b3.P(i12)) {
                        obtain.setClassName("android.widget.TextView");
                    } else {
                        obtain.setClassName("android.widget.ImageView");
                    }
                    obtain.setEnabled(true);
                    if (z7) {
                        obtain.setCheckable(true);
                        c = 0;
                        obtain.setChecked(b3.N(iArr2[0]));
                    } else {
                        c = 0;
                    }
                    boolean O = b3.O(iArr2[c]);
                    obtain.setClickable(O);
                    if (O) {
                        obtain.addAction(16);
                    }
                    z2 = true;
                }
                return null;
            }
            RectF rectF2 = this.c;
            if (i >= 3000) {
                CharSequence charSequence = nb2Var.W5.z;
                if ((charSequence instanceof Spannable) && nb2Var.s3 != null) {
                    Spannable spannable = (Spannable) charSequence;
                    ClickableSpan a = a(i, false);
                    if (a != null) {
                        int[] f22 = nb2.f2(spannable, a);
                        obtain.setText(spannable.subSequence(f22[0], f22[1]).toString());
                        ArrayList arrayList11 = nb2Var.s3.f;
                        int size4 = arrayList11.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size4) {
                                z4 = true;
                                break;
                            }
                            Object obj = arrayList11.get(i13);
                            i13++;
                            k57 k57Var = (k57) obj;
                            int length = k57Var.e.getText().length();
                            int i14 = k57Var.n;
                            int[] iArr3 = iArr;
                            int i15 = f22[0];
                            if (i14 <= i15) {
                                int i16 = length + i14;
                                int i17 = f22[1];
                                if (i16 >= i17) {
                                    k57Var.e.getSelectionPath(i15 - i14, i17 - i14, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) k57Var.t(nb2Var.s3.f, nb2Var.Vb));
                                    rect.offset(nb2Var.r0, nb2Var.x0);
                                    obtain.setBoundsInParent(rect);
                                    if (sparseArray.get(i) == null) {
                                        sparseArray.put(i, new Rect(rect));
                                    }
                                    z4 = true;
                                    rect.offset(iArr3[0], iArr3[1]);
                                    obtain.setBoundsInScreen(rect);
                                }
                            }
                            iArr = iArr3;
                        }
                        obtain.setClassName("android.widget.TextView");
                        obtain.setEnabled(z4);
                        obtain.setClickable(z4);
                        obtain.setLongClickable(z4);
                        obtain.addAction(16);
                        obtain.addAction(32);
                        z2 = true;
                    }
                }
                return null;
            }
            if (i >= 2000) {
                CharSequence charSequence2 = nb2Var.W5.v;
                if (charSequence2 instanceof Spannable) {
                    Spannable spannable2 = (Spannable) charSequence2;
                    ClickableSpan a2 = a(i, false);
                    if (a2 != null) {
                        int[] f23 = nb2.f2(spannable2, a2);
                        obtain.setText(spannable2.subSequence(f23[0], f23[1]).toString());
                        ArrayList arrayList12 = nb2Var.W5.C2;
                        int size5 = arrayList12.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size5) {
                                z3 = true;
                                break;
                            }
                            Object obj2 = arrayList12.get(i18);
                            i18++;
                            k57 k57Var2 = (k57) obj2;
                            int length2 = k57Var2.e.getText().length();
                            int i19 = k57Var2.n;
                            int i20 = f23[0];
                            if (i19 <= i20) {
                                int i21 = length2 + i19;
                                arrayList2 = arrayList12;
                                int i22 = f23[1];
                                if (i21 >= i22) {
                                    k57Var2.e.getSelectionPath(i20 - i19, i22 - i19, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) k57Var2.t(nb2Var.W5.C2, nb2Var.Vb));
                                    rect.offset(nb2Var.r0, nb2Var.x0);
                                    obtain.setBoundsInParent(rect);
                                    if (sparseArray.get(i) == null) {
                                        sparseArray.put(i, new Rect(rect));
                                    }
                                    int i23 = iArr[0];
                                    z3 = true;
                                    rect.offset(i23, iArr[1]);
                                    obtain.setBoundsInScreen(rect);
                                }
                            } else {
                                arrayList2 = arrayList12;
                            }
                            arrayList12 = arrayList2;
                        }
                        obtain.setClassName("android.widget.TextView");
                        obtain.setEnabled(z3);
                        obtain.setClickable(z3);
                        obtain.setLongClickable(z3);
                        obtain.addAction(16);
                        obtain.addAction(32);
                        z2 = true;
                    }
                }
                return null;
            }
            if (i >= 1000) {
                int i24 = i - 1000;
                if (i24 < arrayList10.size()) {
                    hq0 hq0Var = (hq0) arrayList10.get(i24);
                    if (!hq0Var.b) {
                        obtain.setText(hq0Var.h.i());
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        obtain.setClickable(true);
                        obtain.addAction(16);
                        float f3 = hq0Var.c;
                        float f4 = nb2Var.Q5;
                        int i25 = hq0Var.d;
                        rect.set((int) (f3 * f4), i25, (int) ((f3 + hq0Var.e) * f4), hq0Var.f + i25);
                        rect.offset(nb2Var.W5.c4() ? (nb2Var.getMeasuredWidth() - nb2Var.getWidthForButtons()) - pm.M(10.0f) : nb2Var.V6 + pm.M(nb2Var.I6 ? 1.0f : 7.0f), nb2Var.m7);
                        obtain.setBoundsInParent(rect);
                        if (sparseArray.get(i) == null) {
                            sparseArray.put(i, new Rect(rect));
                        }
                        rect.offset(iArr[0], iArr[1]);
                        obtain.setBoundsInScreen(rect);
                        z2 = true;
                    }
                }
                return null;
            }
            if (i >= 500) {
                int i26 = i - 500;
                if (i26 < arrayList9.size()) {
                    lb2 lb2Var = (lb2) arrayList9.get(i26);
                    StringBuilder sb = new StringBuilder(lb2Var.p.getText());
                    if (nb2Var.c5) {
                        obtain.setSelected(lb2Var.i);
                        sb.append(", ");
                        sb.append(lb2Var.d);
                        sb.append("%");
                        aoc aocVar = nb2Var.p5;
                        if (aocVar != null && aocVar.quiz && (lb2Var.i || lb2Var.l)) {
                            sb.append(", ");
                            if (lb2Var.l) {
                                str2 = "AccDescrQuizCorrectAnswer";
                                i3 = 2131754791;
                            } else {
                                str2 = "AccDescrQuizIncorrectAnswer";
                                i3 = 2131754789;
                            }
                            sb.append(md6.M0(i3, str2));
                        }
                    } else {
                        obtain.setClassName("android.widget.Button");
                    }
                    obtain.setText(sb);
                    obtain.setEnabled(true);
                    obtain.addAction(16);
                    int i27 = lb2Var.b + nb2Var.Gb;
                    int M = nb2Var.j7 - pm.M(76.0f);
                    int i28 = lb2Var.a;
                    rect.set(i28, i27, M + i28, lb2Var.c + i27);
                    obtain.setBoundsInParent(rect);
                    if (sparseArray.get(i) == null) {
                        sparseArray.put(i, new Rect(rect));
                    }
                    z = true;
                    rect.offset(iArr[0], iArr[1]);
                    obtain.setBoundsInScreen(rect);
                    obtain.setClickable(true);
                }
                return null;
            }
            z = true;
            if (i == 495) {
                obtain.setClassName("android.widget.Button");
                obtain.setEnabled(true);
                obtain.setText(md6.L0(2131754790));
                obtain.addAction(16);
                rect.set(nb2Var.u5 - pm.M(8.0f), nb2Var.v5 - pm.M(8.0f), pm.M(32.0f) + nb2Var.u5, pm.M(32.0f) + nb2Var.v5);
                obtain.setBoundsInParent(rect);
                if (sparseArray.get(i) == null || !((Rect) sparseArray.get(i)).equals(rect)) {
                    sparseArray.put(i, new Rect(rect));
                }
                z = true;
                rect.offset(iArr[0], iArr[1]);
                obtain.setBoundsInScreen(rect);
                obtain.setClickable(true);
            } else if (i == 499) {
                obtain.setClassName("android.widget.Button");
                obtain.setEnabled(true);
                StaticLayout staticLayout2 = nb2Var.u2;
                if (staticLayout2 != null) {
                    obtain.setText(staticLayout2.getText());
                }
                obtain.addAction(16);
                nb2Var.P2.round(rect);
                obtain.setBoundsInParent(rect);
                if (sparseArray.get(i) == null || !((Rect) sparseArray.get(i)).equals(rect)) {
                    sparseArray.put(i, new Rect(rect));
                }
                z = true;
                rect.offset(iArr[0], iArr[1]);
                obtain.setBoundsInScreen(rect);
                obtain.setClickable(true);
            } else if (i == 492) {
                obtain.setClassName("android.widget.Button");
                obtain.setEnabled(true);
                StaticLayout staticLayout3 = nb2Var.r2;
                if (staticLayout3 != null) {
                    obtain.setText(staticLayout3.getText());
                }
                obtain.addAction(16);
                nb2Var.y2.round(rect);
                ob2 ob2Var2 = nb2Var.z2;
                if (ob2Var2 != null && (arrayList = ob2Var2.g) != null && arrayList.size() > 1) {
                    ib2 ib2Var = (ib2) nb2Var.z2.g.get(0);
                    if (!ib2Var.e.isEmpty()) {
                        rect.set(rect.left, rect.top, rect.right, (int) (rect.bottom - ib2Var.e.height()));
                    }
                }
                obtain.setBoundsInParent(rect);
                if (sparseArray.get(i) == null || !((Rect) sparseArray.get(i)).equals(rect)) {
                    sparseArray.put(i, new Rect(rect));
                }
                z = true;
                rect.offset(iArr[0], iArr[1]);
                obtain.setBoundsInScreen(rect);
                obtain.setClickable(true);
            } else {
                int i29 = 491;
                if (i != 491) {
                    if (i == 490 || i == 489) {
                        i29 = 491;
                    } else if (i == 498) {
                        obtain.setClassName("android.widget.ImageButton");
                        obtain.setEnabled(true);
                        if (nb2Var.V2(nb2Var.W5)) {
                            obtain.setContentDescription(md6.M0(2131754814, "AccDescrOpenChat"));
                        } else {
                            obtain.setContentDescription(md6.M0(2131744982, "ShareFile"));
                        }
                        obtain.addAction(16);
                        int i30 = (int) nb2Var.y9;
                        rect.set(i30, (int) nb2Var.z9, pm.M(40.0f) + i30, pm.M(32.0f) + ((int) nb2Var.z9));
                        obtain.setBoundsInParent(rect);
                        if (sparseArray.get(i) == null || !((Rect) sparseArray.get(i)).equals(rect)) {
                            sparseArray.put(i, new Rect(rect));
                        }
                        z = true;
                        rect.offset(iArr[0], iArr[1]);
                        obtain.setBoundsInScreen(rect);
                        obtain.setClickable(true);
                    } else if (i == 497) {
                        obtain.setEnabled(true);
                        StringBuilder sb2 = new StringBuilder(md6.M0(2131745792, "Reply"));
                        sb2.append(", ");
                        StaticLayout staticLayout4 = nb2Var.Y7;
                        if (staticLayout4 != null) {
                            sb2.append(staticLayout4.getText());
                            sb2.append(", ");
                        }
                        StaticLayout staticLayout5 = nb2Var.Z7;
                        if (staticLayout5 != null) {
                            sb2.append(staticLayout5.getText());
                        }
                        obtain.setContentDescription(sb2.toString());
                        obtain.addAction(16);
                        int i31 = nb2Var.c8;
                        rect.set(i31, nb2Var.d8, Math.max(nb2Var.f8, nb2Var.h8) + i31, nb2Var.d8 + ((int) nb2Var.e8));
                        obtain.setBoundsInParent(rect);
                        if (sparseArray.get(i) == null || !((Rect) sparseArray.get(i)).equals(rect)) {
                            sparseArray.put(i, new Rect(rect));
                        }
                        z = true;
                        rect.offset(iArr[0], iArr[1]);
                        obtain.setBoundsInScreen(rect);
                        obtain.setClickable(true);
                    } else if (i == 494) {
                        obtain.setEnabled(true);
                        StringBuilder sb3 = new StringBuilder();
                        if (staticLayoutArr2[0] != null && staticLayoutArr2[1] != null) {
                            int i32 = 0;
                            while (i32 < 2) {
                                sb3.append(staticLayoutArr2[i32].getText());
                                sb3.append(i32 == 0 ? " " : "\n");
                                i32++;
                            }
                        }
                        obtain.setContentDescription(sb3.toString());
                        obtain.addAction(16);
                        float f5 = nb2Var.ba;
                        float[] fArr = nb2Var.ea;
                        int min = (int) Math.min(f5 - fArr[0], f5 - fArr[1]);
                        int i33 = nb2Var.ca;
                        rect.set(min, i33, nb2Var.Z9 + min, nb2Var.da + i33);
                        obtain.setBoundsInParent(rect);
                        if (sparseArray.get(i) == null || !((Rect) sparseArray.get(i)).equals(rect)) {
                            sparseArray.put(i, new Rect(rect));
                        }
                        z = true;
                        rect.offset(iArr[0], iArr[1]);
                        obtain.setBoundsInScreen(rect);
                        obtain.setClickable(true);
                    } else if (i == 496) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        int repliesCount = nb2Var.getRepliesCount();
                        n57 n57Var2 = nb2Var.W5;
                        if (n57Var2 == null || n57Var2.f6() || nb2Var.W5.S2()) {
                            S = (nb2Var.A6 || repliesCount <= 0) ? null : md6.S(null, repliesCount);
                        } else if (nb2Var.A6) {
                            S = md6.M0(2131742899, "ViewInChat");
                        } else {
                            S = repliesCount == 0 ? md6.M0(2131748644, "LeaveAComment") : md6.G(repliesCount, "CommentsCount", new Object[0]);
                        }
                        if (S != null) {
                            obtain.setText(S);
                        }
                        obtain.addAction(16);
                        rect.set(nb2Var.G7);
                        obtain.setBoundsInParent(rect);
                        if (sparseArray.get(i) == null || !((Rect) sparseArray.get(i)).equals(rect)) {
                            sparseArray.put(i, new Rect(rect));
                        }
                        z = true;
                        rect.offset(iArr[0], iArr[1]);
                        obtain.setBoundsInScreen(rect);
                        obtain.setClickable(true);
                    } else if (i == 493) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        if (nb2Var.W5.h5()) {
                            str = "AccActionCloseTranscription";
                            i2 = 2131754935;
                        } else {
                            str = "AccActionOpenTranscription";
                            i2 = 2131754927;
                        }
                        obtain.setText(md6.M0(i2, str));
                        obtain.addAction(16);
                        if (nb2Var.P4 != null) {
                            rect.set((int) nb2Var.K1().b, (int) nb2Var.K1().c, (int) (nb2Var.K1().b + nb2Var.P4.G()), (int) (nb2Var.K1().c + nb2Var.P4.j()));
                        }
                        obtain.setBoundsInParent(rect);
                        z = true;
                        rect.offset(iArr[0], iArr[1]);
                        obtain.setBoundsInScreen(rect);
                        obtain.setClickable(true);
                    }
                }
                byte b4 = i == i29 ? (byte) 5 : i == 490 ? (byte) 31 : (byte) 30;
                int i34 = 0;
                while (true) {
                    ob2 ob2Var3 = nb2Var.z2;
                    if (ob2Var3 == null || i34 >= ob2Var3.g.size()) {
                        break;
                    }
                    ib2 ib2Var2 = (ib2) nb2Var.z2.g.get(i34);
                    if (ib2Var2.a == b4) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        StaticLayout staticLayout6 = ib2Var2.d;
                        if (staticLayout6 != null) {
                            obtain.setText(staticLayout6.getText());
                        }
                        obtain.addAction(16);
                        ib2Var2.e.round(rect);
                        obtain.setBoundsInParent(rect);
                        if (sparseArray.get(i) == null || !((Rect) sparseArray.get(i)).equals(rect)) {
                            sparseArray.put(i, new Rect(rect));
                        }
                        z2 = true;
                        rect.offset(iArr[0], iArr[1]);
                        obtain.setBoundsInScreen(rect);
                        obtain.setClickable(true);
                    } else {
                        i34++;
                    }
                }
                z2 = true;
            }
            z2 = z;
            obtain.setFocusable(z2);
            obtain.setVisibleToUser(z2);
            return obtain;
        }
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(nb2Var);
        nb2Var.onInitializeAccessibilityNodeInfo(obtain2);
        n57 n57Var3 = nb2Var.W5;
        if (n57Var3 != null && n57Var3.b4()) {
            n57 n57Var4 = nb2Var.W5;
            if (!n57Var4.r1 && n57Var4.T4()) {
                z5 = true;
                n57 n57Var5 = nb2Var.W5;
                boolean z8 = n57Var5 == null && n57Var5.f3();
                n57 n57Var6 = nb2Var.W5;
                j = n57Var6 == null ? n57Var6.H0 : 0L;
                spannableStringBuilder = nb2Var.S2;
                if (spannableStringBuilder == null) {
                    staticLayoutArr = staticLayoutArr2;
                    if (nb2Var.T2 == z5 && nb2Var.U2 == z8) {
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList10;
                        if (nb2Var.V2 == j) {
                            accessibilityNodeInfo = obtain2;
                            arrayList5 = arrayList4;
                            if (Build.VERSION.SDK_INT < 24) {
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                accessibilityNodeInfo2.setContentDescription(spannableStringBuilder.toString());
                            } else {
                                accessibilityNodeInfo2 = accessibilityNodeInfo;
                                accessibilityNodeInfo2.setText(spannableStringBuilder);
                            }
                            accessibilityNodeInfo2.setEnabled(true);
                            collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
                            if (collectionItemInfo != null) {
                                accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo.getRowIndex(), 1, 0, 1, false));
                            }
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, md6.M0(2131754932, "AccActionMessageOptions")));
                            int iconForCurrentState = nb2Var.getIconForCurrentState();
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 0 ? iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? iconForCurrentState != 5 ? nb2Var.W5.D == 16 ? md6.M0(2131752576, "CallAgain") : null : md6.M0(2131754929, "AccActionOpenFile") : md6.M0(2131754937, "AccActionCancelDownload") : md6.M0(2131754934, "AccActionDownload") : md6.M0(2131754926, "AccActionPause") : md6.M0(2131754925, "AccActionPlay")));
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, md6.M0(2131754933, "AccActionEnterSelectionMode")));
                            if (nb2Var.getMiniIconForCurrentState() == 2) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_small_button, md6.M0(2131754934, "AccActionDownload")));
                            }
                            if (!nb2Var.q9 || nb2Var.A8) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, md6.M0(2131743679, "SummaryTitle")));
                            }
                            arrayList7 = nb2Var.W5.C2;
                            if (arrayList7 != null) {
                                int size6 = arrayList7.size();
                                int i35 = 0;
                                while (true) {
                                    if (i35 >= size6) {
                                        break;
                                    }
                                    Object obj3 = arrayList7.get(i35);
                                    i35++;
                                    if (((k57) obj3).R) {
                                        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_copy_code, md6.M0(2131751688, "CopyCode")));
                                        break;
                                    }
                                }
                            }
                            if ((!nb2Var.W5.d5() || nb2Var.W5.u4() || nb2Var.W5.W3()) && MediaController.x().H(nb2Var.W5)) {
                                nb2Var.L4.f(accessibilityNodeInfo2);
                            }
                            if (nb2Var.O4 && nb2Var.P4 != null) {
                                accessibilityNodeInfo2.addChild(nb2Var, 493);
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                                if (nb2Var.l6 && nb2Var.Va != null && !nb2Var.W5.b4()) {
                                    accessibilityNodeInfo2.addChild(nb2Var, 5000);
                                }
                                CharSequence charSequence3 = nb2Var.W5.v;
                                if (charSequence3 instanceof Spannable) {
                                    Spannable spannable3 = (Spannable) charSequence3;
                                    int i36 = 0;
                                    for (CharacterStyle characterStyle : (CharacterStyle[]) spannable3.getSpans(0, spannable3.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(nb2Var, i36 + 2000);
                                        i36++;
                                    }
                                }
                                CharSequence charSequence4 = nb2Var.W5.z;
                                if ((charSequence4 instanceof Spannable) && nb2Var.s3 != null) {
                                    Spannable spannable4 = (Spannable) charSequence4;
                                    int i37 = 0;
                                    for (CharacterStyle characterStyle2 : (CharacterStyle[]) spannable4.getSpans(0, spannable4.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(nb2Var, i37 + 3000);
                                        i37++;
                                    }
                                }
                            }
                            size = arrayList3.size();
                            int i38 = 0;
                            i7 = 0;
                            while (i7 < size) {
                                Object obj4 = arrayList3.get(i7);
                                i7++;
                                accessibilityNodeInfo2.addChild(nb2Var, i38 + 1000);
                                i38++;
                            }
                            if (nb2Var.x5 && nb2Var.u5 != -1 && nb2Var.W5.g4()) {
                                accessibilityNodeInfo2.addChild(nb2Var, 495);
                            }
                            size2 = arrayList5.size();
                            int i39 = 0;
                            i8 = 0;
                            while (i8 < size2) {
                                Object obj5 = arrayList5.get(i8);
                                i8++;
                                accessibilityNodeInfo2.addChild(nb2Var, i39 + 500);
                                i39++;
                            }
                            if (nb2Var.x2 && !nb2Var.P2.isEmpty()) {
                                accessibilityNodeInfo2.addChild(nb2Var, 499);
                            }
                            ob2Var = nb2Var.z2;
                            if (ob2Var != null && ob2Var.b && (rectF = nb2Var.y2) != null && !rectF.isEmpty()) {
                                accessibilityNodeInfo2.addChild(nb2Var, 492);
                                arrayList8 = nb2Var.z2.g;
                                if (arrayList8 != null && arrayList8.size() > 1) {
                                    ArrayList arrayList13 = nb2Var.z2.g;
                                    size3 = arrayList13.size();
                                    i10 = 0;
                                    while (i10 < size3) {
                                        Object obj6 = arrayList13.get(i10);
                                        i10++;
                                        ib2 ib2Var3 = (ib2) obj6;
                                        if (nb2Var.z2.d && ib2Var3.a == 5 && !ib2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(nb2Var, 491);
                                        }
                                        if (nb2Var.z2.e && ib2Var3.a == 31 && !ib2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(nb2Var, 490);
                                        }
                                        if (nb2Var.z2.c && ib2Var3.a == 30 && !ib2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(nb2Var, 489);
                                        }
                                    }
                                }
                            }
                            if (nb2Var.v7 != null) {
                                accessibilityNodeInfo2.addChild(nb2Var, 496);
                            }
                            b2 = nb2Var.m9;
                            if (b2 != 1 || b2 == 2) {
                                accessibilityNodeInfo2.addChild(nb2Var, 498);
                            }
                            if (nb2Var.Y7 != null) {
                                accessibilityNodeInfo2.addChild(nb2Var, 497);
                            }
                            n57Var = nb2Var.W5;
                            if (n57Var != null && (al9Var2 = n57Var.z2) != null) {
                                int i40 = 0;
                                for (i9 = 0; i9 < al9Var2.g.size(); i9++) {
                                    wj9 wj9Var = (wj9) al9Var2.g.get(i9);
                                    if (wj9Var.S()) {
                                        int C = wj9Var.C() + (wj9Var.r == null ? 0 : 1);
                                        for (int i41 = 0; i41 < C; i41++) {
                                            accessibilityNodeInfo2.addChild(nb2Var, i40 + 6000 + i41);
                                        }
                                        i40 += C;
                                    }
                                }
                            }
                            if (staticLayoutArr[0] != null && staticLayoutArr[1] != null) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, md6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                            }
                            if (nb2Var.n1 && nb2Var.getBackground() == null) {
                                return accessibilityNodeInfo2;
                            }
                            accessibilityNodeInfo2.setSelected(true);
                            return accessibilityNodeInfo2;
                        }
                    } else {
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList10;
                    }
                } else {
                    arrayList3 = arrayList10;
                    staticLayoutArr = staticLayoutArr2;
                    arrayList4 = arrayList9;
                }
                spannableStringBuilder = new SpannableStringBuilder();
                if (nb2Var.l6 || nb2Var.Va == null || nb2Var.W5.b4()) {
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    j2 = j;
                } else {
                    spannableStringBuilder.append((CharSequence) hif.r(nb2Var.Va));
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    spannableStringBuilder.setSpan(new ra2(this, nb2Var.Va), 0, spannableStringBuilder.length(), 33);
                    CharSequence adminAccessibilityText = nb2Var.getAdminAccessibilityText();
                    if (TextUtils.isEmpty(adminAccessibilityText)) {
                        j2 = j;
                    } else if (nb2Var.G9) {
                        j2 = j;
                        spannableStringBuilder.append(' ').append((CharSequence) md6.Z(nb2Var.E9 ? 2131754722 : 2131754721, adminAccessibilityText));
                    } else {
                        j2 = j;
                        spannableStringBuilder.append((CharSequence) ", ").append(adminAccessibilityText);
                    }
                    spannableStringBuilder.append('\n');
                }
                if (nb2Var.aa) {
                    int i42 = 0;
                    while (i42 < 2) {
                        StaticLayout staticLayout7 = staticLayoutArr[i42];
                        if (staticLayout7 != null && staticLayout7.getText() != null) {
                            spannableStringBuilder.append(staticLayoutArr[i42].getText());
                            spannableStringBuilder.append(i42 == 0 ? " " : "\n");
                        }
                        i42++;
                    }
                }
                dsbVar = nb2Var.Q1;
                if (dsbVar != null && nb2Var.P1 == 1) {
                    u = sc4.u(dsbVar);
                    if (u.indexOf(46) != -1) {
                        spannableStringBuilder.append((CharSequence) md6.Z(2131754885, u.substring(u.lastIndexOf(46) + 1).toUpperCase(Locale.ROOT)));
                    }
                }
                al9Var = nb2Var.W5.z2;
                if (al9Var == null && !al9Var.g.isEmpty()) {
                    ArrayList arrayList14 = nb2Var.W5.z2.g;
                    int size7 = arrayList14.size();
                    int i43 = 0;
                    while (i43 < size7) {
                        Object obj7 = arrayList14.get(i43);
                        i43++;
                        wj9 wj9Var2 = (wj9) obj7;
                        if (wj9Var2.S()) {
                            int length3 = spannableStringBuilder.length();
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            wj9Var2.l(spannableStringBuilder2);
                            ArrayList arrayList15 = arrayList14;
                            CharSequence z9 = wj9Var2.z();
                            int i44 = size7;
                            CharSequence text = (!wj9Var2.x || (staticLayout = wj9Var2.d) == null) ? null : staticLayout.getText();
                            if (!TextUtils.isEmpty(text)) {
                                spannableStringBuilder.append(text);
                                if (!TextUtils.isEmpty(z9) || spannableStringBuilder2.length() > 0) {
                                    spannableStringBuilder.append(' ');
                                }
                            }
                            if (!TextUtils.isEmpty(z9)) {
                                spannableStringBuilder.append(z9);
                                if (spannableStringBuilder2.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                            }
                            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                            if (spannableStringBuilder.length() > length3 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                                spannableStringBuilder.append('\n');
                            }
                            arrayList14 = arrayList15;
                            size7 = i44;
                        }
                    }
                } else if (!TextUtils.isEmpty(nb2Var.W5.v)) {
                    CharSequence charSequence5 = nb2Var.W5.v;
                    if (charSequence5 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence5;
                        uj2[] uj2VarArr = (uj2[]) spanned.getSpans(0, spanned.length(), uj2.class);
                        if (uj2VarArr != null && uj2VarArr.length > 0) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence5);
                            Arrays.sort(uj2VarArr, new yn(spanned, (byte) 1));
                            int length4 = uj2VarArr.length;
                            int i45 = 0;
                            while (i45 < length4) {
                                uj2 uj2Var = uj2VarArr[i45];
                                int i46 = length4;
                                int spanStart = spanned.getSpanStart(uj2Var);
                                Spanned spanned2 = spanned;
                                if (spanStart >= 0) {
                                    spannableStringBuilder3.insert(spanStart, (CharSequence) (((Object) (TextUtils.isEmpty(uj2Var.a) ? md6.L0(2131754893) : md6.Z(2131754892, k57.b(uj2Var.a)))) + ". "));
                                }
                                i45++;
                                length4 = i46;
                                spanned = spanned2;
                            }
                            charSequence5 = spannableStringBuilder3;
                        }
                    }
                    spannableStringBuilder.append(charSequence5);
                }
                if (nb2Var.Q1 != null && (((b = nb2Var.P1) == 1 || b == 2 || b == 4) && nb2Var.U3 == 1 && nb2Var.G3 != null)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (nb2Var.W5.B4()) {
                        str4 = "AccDescrDownloadProgress";
                        i6 = 2131754884;
                    } else {
                        str4 = "AccDescrUploadProgress";
                        i6 = 2131754737;
                    }
                    spannableStringBuilder.append((CharSequence) md6.Y(i6, str4, pm.j0(nb2Var.W5.H0, false, false), pm.j0(nb2Var.D1, false, false)));
                }
                if (!nb2Var.W5.W3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) md6.Y(2131754827, "AccDescrMusicInfo", nb2Var.W5.B1(true), nb2Var.W5.D1(true)));
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) md6.z((int) nb2Var.W5.P0()));
                } else if (nb2Var.W5.d5() || nb2Var.lc) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) md6.z((int) nb2Var.W5.P0()));
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (nb2Var.W5.f3()) {
                        spannableStringBuilder.append((CharSequence) md6.M0(2131754833, "AccDescrMsgNotPlayed"));
                    } else {
                        spannableStringBuilder.append((CharSequence) md6.M0(2131754832, "AccDescrMsgPlayed"));
                    }
                }
                if (nb2Var.p5 != null) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) nb2Var.p5.question.text);
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (nb2Var.d5) {
                        M0 = md6.M0(2131750613, "FinalResults");
                    } else {
                        aoc aocVar2 = nb2Var.p5;
                        boolean z10 = aocVar2.quiz;
                        boolean z11 = aocVar2.public_voters;
                        M0 = z10 ? z11 ? md6.M0(2131745976, "QuizPoll") : md6.M0(2131754201, "AnonymousQuizPoll") : z11 ? md6.M0(2131746119, "PublicPoll") : md6.M0(2131754202, "AnonymousPoll");
                    }
                    spannableStringBuilder.append((CharSequence) M0);
                }
                if (nb2Var.Q1 != null) {
                    if (nb2Var.P1 == 4) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) md6.z((int) nb2Var.W5.P0()));
                    }
                    if (nb2Var.U3 == 0 || nb2Var.P1 == 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) pm.j0(nb2Var.Q1.size, false, false));
                    }
                }
                if (!nb2Var.W5.h5()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(nb2Var.W5.s2());
                } else if (n57.s1(nb2Var.W5.k) != null && !TextUtils.isEmpty(nb2Var.W5.z)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(nb2Var.W5.z);
                }
                if (nb2Var.W5.b4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) md6.Y(2131754784, "AccDescrReceivedDate", md6.M0(2131743461, "TodayAt") + " " + ((Object) nb2Var.ma)));
                } else if (nb2Var.W5.D4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (nb2Var.W5.r1) {
                        spannableStringBuilder.append((CharSequence) md6.Y(2131754776, "AccDescrScheduledDate", nb2Var.ma));
                    } else {
                        spannableStringBuilder.append((CharSequence) md6.Y(2131754760, "AccDescrSentDate", md6.M0(2131743461, "TodayAt") + " " + ((Object) nb2Var.ma)));
                        spannableStringBuilder.append((CharSequence) ", ");
                        if (nb2Var.W5.T4()) {
                            str3 = "AccDescrMsgUnread";
                            i5 = 2131754828;
                        } else {
                            str3 = "AccDescrMsgRead";
                            i5 = 2131754831;
                        }
                        spannableStringBuilder.append((CharSequence) md6.M0(i5, str3));
                    }
                } else if (nb2Var.W5.B4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) md6.M0(2131754830, "AccDescrMsgSending"));
                    RadialProgress2 radialProgress2 = nb2Var.T0;
                    float f6 = (radialProgress2.c ? radialProgress2.j : radialProgress2.i).w;
                    if (f6 > 0.0f) {
                        spannableStringBuilder.append((CharSequence) Integer.toString(Math.round(f6 * 100.0f))).append((CharSequence) "%");
                    }
                } else if (nb2Var.W5.A4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) md6.M0(2131754829, "AccDescrMsgSendingError"));
                }
                if (nb2Var.getRepliesCount() > 0 && !nb2Var.F7) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) md6.G(nb2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
                }
                sfcVar = nb2Var.W5.k.reactions;
                if (sfcVar != null && (arrayList6 = sfcVar.results) != null) {
                    String str5 = "";
                    if (arrayList6.size() != 1) {
                        aqc aqcVar = nb2Var.W5.k.reactions.results.get(0);
                        zpc zpcVar = aqcVar.reaction;
                        String str6 = zpcVar instanceof eqc ? ((eqc) zpcVar).emoticon : "";
                        int i47 = aqcVar.count;
                        if (i47 == 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            ArrayList<lfc> arrayList16 = nb2Var.W5.k.reactions.recent_reactions;
                            if (arrayList16 == null || arrayList16.size() != 1 || (lfcVar = nb2Var.W5.k.reactions.recent_reactions.get(0)) == null) {
                                z6 = false;
                            } else {
                                w8d b22 = rd7.w1(nb2Var.g6).b2(Long.valueOf(n57.G1(lfcVar.peer_id)));
                                z6 = hif.D(b22);
                                if (b22 != null) {
                                    str5 = hif.j(b22);
                                }
                            }
                            if (z6) {
                                spannableStringBuilder.append((CharSequence) md6.Y(2131754720, "AccDescrYouReactedWith", str6));
                            } else {
                                spannableStringBuilder.append((CharSequence) md6.Y(2131754786, "AccDescrReactedWith", str5, str6));
                            }
                        } else if (i47 > 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            spannableStringBuilder.append((CharSequence) md6.G(aqcVar.count, "AccDescrNumberOfPeopleReactions", str6));
                        }
                    } else {
                        spannableStringBuilder.append((CharSequence) md6.M0(2131745918, "Reactions")).append((CharSequence) ": ");
                        int size8 = nb2Var.W5.k.reactions.results.size();
                        int i48 = 0;
                        while (i48 < size8) {
                            aqc aqcVar2 = nb2Var.W5.k.reactions.results.get(i48);
                            zpc zpcVar2 = aqcVar2.reaction;
                            spannableStringBuilder.append((CharSequence) (zpcVar2 instanceof eqc ? ((eqc) zpcVar2).emoticon : "")).append((CharSequence) " ").append((CharSequence) (aqcVar2.count + ""));
                            i48++;
                            if (i48 < size8) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                        }
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                }
                if ((nb2Var.W5.k.flags & 1024) == 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i4 = 0;
                    spannableStringBuilder.append((CharSequence) md6.G(nb2Var.W5.k.views, "AccDescrNumberOfViews", new Object[0]));
                } else {
                    i4 = 0;
                }
                spannableStringBuilder.append((CharSequence) "\n");
                for (CharacterStyle characterStyle3 : (CharacterStyle[]) spannableStringBuilder.getSpans(i4, spannableStringBuilder.length(), ClickableSpan.class)) {
                    int spanStart2 = spannableStringBuilder.getSpanStart(characterStyle3);
                    int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle3);
                    spannableStringBuilder.removeSpan(characterStyle3);
                    spannableStringBuilder.setSpan(new q1((Object) this, (Object) characterStyle3, (byte) 5), spanStart2, spanEnd, 33);
                }
                nb2Var.S2 = spannableStringBuilder;
                nb2Var.T2 = z5;
                nb2Var.U2 = z8;
                nb2Var.V2 = j2;
                if (Build.VERSION.SDK_INT < 24) {
                }
                accessibilityNodeInfo2.setEnabled(true);
                collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, md6.M0(2131754932, "AccActionMessageOptions")));
                int iconForCurrentState2 = nb2Var.getIconForCurrentState();
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState2 != 0 ? iconForCurrentState2 != 1 ? iconForCurrentState2 != 2 ? iconForCurrentState2 != 3 ? iconForCurrentState2 != 5 ? nb2Var.W5.D == 16 ? md6.M0(2131752576, "CallAgain") : null : md6.M0(2131754929, "AccActionOpenFile") : md6.M0(2131754937, "AccActionCancelDownload") : md6.M0(2131754934, "AccActionDownload") : md6.M0(2131754926, "AccActionPause") : md6.M0(2131754925, "AccActionPlay")));
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, md6.M0(2131754933, "AccActionEnterSelectionMode")));
                if (nb2Var.getMiniIconForCurrentState() == 2) {
                }
                if (!nb2Var.q9) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, md6.M0(2131743679, "SummaryTitle")));
                arrayList7 = nb2Var.W5.C2;
                if (arrayList7 != null) {
                }
                if (!nb2Var.W5.d5()) {
                }
                nb2Var.L4.f(accessibilityNodeInfo2);
                if (nb2Var.O4) {
                    accessibilityNodeInfo2.addChild(nb2Var, 493);
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                size = arrayList3.size();
                int i382 = 0;
                i7 = 0;
                while (i7 < size) {
                }
                if (nb2Var.x5) {
                    accessibilityNodeInfo2.addChild(nb2Var, 495);
                }
                size2 = arrayList5.size();
                int i392 = 0;
                i8 = 0;
                while (i8 < size2) {
                }
                if (nb2Var.x2) {
                    accessibilityNodeInfo2.addChild(nb2Var, 499);
                }
                ob2Var = nb2Var.z2;
                if (ob2Var != null) {
                    accessibilityNodeInfo2.addChild(nb2Var, 492);
                    arrayList8 = nb2Var.z2.g;
                    if (arrayList8 != null) {
                        ArrayList arrayList132 = nb2Var.z2.g;
                        size3 = arrayList132.size();
                        i10 = 0;
                        while (i10 < size3) {
                        }
                    }
                }
                if (nb2Var.v7 != null) {
                }
                b2 = nb2Var.m9;
                if (b2 != 1) {
                }
                accessibilityNodeInfo2.addChild(nb2Var, 498);
                if (nb2Var.Y7 != null) {
                }
                n57Var = nb2Var.W5;
                if (n57Var != null) {
                    int i402 = 0;
                    while (i9 < al9Var2.g.size()) {
                    }
                }
                if (staticLayoutArr[0] != null) {
                    accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, md6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                }
                if (nb2Var.n1) {
                }
                accessibilityNodeInfo2.setSelected(true);
                return accessibilityNodeInfo2;
            }
        }
        z5 = false;
        n57 n57Var52 = nb2Var.W5;
        if (n57Var52 == null) {
        }
        n57 n57Var62 = nb2Var.W5;
        if (n57Var62 == null) {
        }
        spannableStringBuilder = nb2Var.S2;
        if (spannableStringBuilder == null) {
        }
        spannableStringBuilder = new SpannableStringBuilder();
        if (nb2Var.l6) {
        }
        accessibilityNodeInfo = obtain2;
        arrayList5 = arrayList4;
        j2 = j;
        if (nb2Var.aa) {
        }
        dsbVar = nb2Var.Q1;
        if (dsbVar != null) {
            u = sc4.u(dsbVar);
            if (u.indexOf(46) != -1) {
            }
        }
        al9Var = nb2Var.W5.z2;
        if (al9Var == null) {
        }
        if (!TextUtils.isEmpty(nb2Var.W5.v)) {
        }
        if (nb2Var.Q1 != null) {
            spannableStringBuilder.append((CharSequence) "\n");
            if (nb2Var.W5.B4()) {
            }
            spannableStringBuilder.append((CharSequence) md6.Y(i6, str4, pm.j0(nb2Var.W5.H0, false, false), pm.j0(nb2Var.D1, false, false)));
        }
        if (!nb2Var.W5.W3()) {
        }
        if (nb2Var.p5 != null) {
        }
        if (nb2Var.Q1 != null) {
        }
        if (!nb2Var.W5.h5()) {
        }
        if (nb2Var.W5.b4()) {
        }
        if (nb2Var.getRepliesCount() > 0) {
            spannableStringBuilder.append((CharSequence) "\n");
            spannableStringBuilder.append((CharSequence) md6.G(nb2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
        }
        sfcVar = nb2Var.W5.k.reactions;
        if (sfcVar != null) {
            String str52 = "";
            if (arrayList6.size() != 1) {
            }
        }
        if ((nb2Var.W5.k.flags & 1024) == 0) {
        }
        spannableStringBuilder.append((CharSequence) "\n");
        while (r6 < r5) {
        }
        nb2Var.S2 = spannableStringBuilder;
        nb2Var.T2 = z5;
        nb2Var.U2 = z8;
        nb2Var.V2 = j2;
        if (Build.VERSION.SDK_INT < 24) {
        }
        accessibilityNodeInfo2.setEnabled(true);
        collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
        if (collectionItemInfo != null) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, md6.M0(2131754932, "AccActionMessageOptions")));
        int iconForCurrentState22 = nb2Var.getIconForCurrentState();
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState22 != 0 ? iconForCurrentState22 != 1 ? iconForCurrentState22 != 2 ? iconForCurrentState22 != 3 ? iconForCurrentState22 != 5 ? nb2Var.W5.D == 16 ? md6.M0(2131752576, "CallAgain") : null : md6.M0(2131754929, "AccActionOpenFile") : md6.M0(2131754937, "AccActionCancelDownload") : md6.M0(2131754934, "AccActionDownload") : md6.M0(2131754926, "AccActionPause") : md6.M0(2131754925, "AccActionPlay")));
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, md6.M0(2131754933, "AccActionEnterSelectionMode")));
        if (nb2Var.getMiniIconForCurrentState() == 2) {
        }
        if (!nb2Var.q9) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, md6.M0(2131743679, "SummaryTitle")));
        arrayList7 = nb2Var.W5.C2;
        if (arrayList7 != null) {
        }
        if (!nb2Var.W5.d5()) {
        }
        nb2Var.L4.f(accessibilityNodeInfo2);
        if (nb2Var.O4) {
        }
        if (Build.VERSION.SDK_INT < 24) {
        }
        size = arrayList3.size();
        int i3822 = 0;
        i7 = 0;
        while (i7 < size) {
        }
        if (nb2Var.x5) {
        }
        size2 = arrayList5.size();
        int i3922 = 0;
        i8 = 0;
        while (i8 < size2) {
        }
        if (nb2Var.x2) {
        }
        ob2Var = nb2Var.z2;
        if (ob2Var != null) {
        }
        if (nb2Var.v7 != null) {
        }
        b2 = nb2Var.m9;
        if (b2 != 1) {
        }
        accessibilityNodeInfo2.addChild(nb2Var, 498);
        if (nb2Var.Y7 != null) {
        }
        n57Var = nb2Var.W5;
        if (n57Var != null) {
        }
        if (staticLayoutArr[0] != null) {
        }
        if (nb2Var.n1) {
        }
        accessibilityNodeInfo2.setSelected(true);
        return accessibilityNodeInfo2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0177, code lost:
    
        if ((r9 != null ? r9.reply_to_top_id : 0) != 0) goto L134;
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean performAction(int i, int i2, Bundle bundle) {
        gb2 gb2Var;
        ta2 ta2Var;
        a9c a9cVar;
        agc agcVar;
        boolean V;
        CharSequence D;
        nb2 nb2Var = this.a;
        if (i == -1) {
            nb2Var.performAccessibilityAction(i2, bundle);
            return true;
        }
        if (i2 == 64) {
            nb2Var.A3(i, 32768, null);
            return true;
        }
        if (i2 == 16) {
            if (i == 5000) {
                gb2 gb2Var2 = nb2Var.Eb;
                if (gb2Var2 != null) {
                    gb2Var2.F2(nb2Var, nb2Var.Va, 0.0f, 0.0f);
                    return true;
                }
            } else if (i >= 6000) {
                int[] iArr = {0};
                wj9 b = b(iArr, i);
                if (b != null) {
                    int i3 = iArr[0];
                    CheckBoxBase checkBoxBase = b.r;
                    if (checkBoxBase == null || i3 != 0) {
                        V = b.V(i3 - (checkBoxBase == null ? 0 : 1), nb2Var);
                    } else if (b.p()) {
                        b.f0();
                        V = true;
                    } else {
                        V = false;
                    }
                    if (V) {
                        nb2Var.A3(i, 1, null);
                        int i4 = iArr[0];
                        if (b.r == null || i4 != 0) {
                            D = b.D();
                        } else {
                            D = md6.M0(b.H() ? 2131754898 : 2131754825, null);
                        }
                        pm.k2(D);
                        return true;
                    }
                }
            } else if (i >= 3000) {
                ClickableSpan a = a(i, true);
                if (a != null) {
                    nb2Var.Eb.d0(nb2Var, a, false);
                    nb2Var.A3(i, 1, null);
                    return true;
                }
            } else {
                if (i < 2000) {
                    if (i >= 1000) {
                        int i5 = i - 1000;
                        if (i5 < nb2Var.O5.size()) {
                            hq0 hq0Var = (hq0) nb2Var.O5.get(i5);
                            gb2 gb2Var3 = nb2Var.Eb;
                            if (gb2Var3 != null && !hq0Var.m) {
                                tr0 tr0Var = hq0Var.j;
                                if (tr0Var != null) {
                                    gb2Var3.j2(nb2Var, tr0Var);
                                } else {
                                    v7c v7cVar = hq0Var.i;
                                    if (v7cVar != null) {
                                        gb2Var3.p1(nb2Var, v7cVar);
                                    }
                                }
                            }
                            nb2Var.A3(i, 1, null);
                            return true;
                        }
                    } else if (i >= 500) {
                        int i6 = i - 500;
                        if (i6 < nb2Var.W4.size()) {
                            lb2 lb2Var = (lb2) nb2Var.W4.get(i6);
                            if (nb2Var.Eb != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(lb2Var.s);
                                nb2Var.Eb.F1(nb2Var, arrayList, -1, 0, 0);
                            }
                            nb2Var.A3(i, 1, null);
                            return true;
                        }
                    } else {
                        if (i == 495) {
                            nb2Var.G0();
                            return true;
                        }
                        if (i == 499) {
                            gb2 gb2Var4 = nb2Var.Eb;
                            if (gb2Var4 != null) {
                                gb2Var4.a2(nb2Var, nb2Var.B2);
                                return true;
                            }
                        } else if (i == 492) {
                            gb2 gb2Var5 = nb2Var.Eb;
                            if (gb2Var5 != null) {
                                gb2Var5.a2(nb2Var, 5);
                                return true;
                            }
                        } else if (i == 491) {
                            gb2 gb2Var6 = nb2Var.Eb;
                            if (gb2Var6 != null) {
                                gb2Var6.a2(nb2Var, 5);
                                return true;
                            }
                        } else if (i == 490) {
                            gb2 gb2Var7 = nb2Var.Eb;
                            if (gb2Var7 != null) {
                                gb2Var7.a2(nb2Var, 31);
                                return true;
                            }
                        } else if (i == 489) {
                            gb2 gb2Var8 = nb2Var.Eb;
                            if (gb2Var8 != null) {
                                gb2Var8.a2(nb2Var, 30);
                                return true;
                            }
                        } else if (i == 498) {
                            gb2 gb2Var9 = nb2Var.Eb;
                            if (gb2Var9 != null) {
                                gb2Var9.C1(nb2Var);
                                return true;
                            }
                        } else if (i == 497) {
                            if (nb2Var.Eb != null) {
                                if (nb2Var.u6 && !nb2Var.s6) {
                                    agc agcVar2 = nb2Var.W5.k.reply_to;
                                }
                                if (nb2Var.W5.N2() || nb2Var.U7 || ((a9cVar = nb2Var.W5.k) != null && (agcVar = a9cVar.reply_to) != null && agcVar.reply_from != null)) {
                                    nb2Var.Eb.Z(nb2Var, nb2Var.W5.S1(), 0.0f, 0.0f, false);
                                    return true;
                                }
                            }
                        } else if (i == 494) {
                            gb2 gb2Var10 = nb2Var.Eb;
                            if (gb2Var10 != null) {
                                jlb jlbVar = nb2Var.gb;
                                if (jlbVar != null) {
                                    gb2Var10.B0(nb2Var, jlbVar, nb2Var.W5.k.fwd_from.channel_post, nb2Var.k1, nb2Var.l1, false);
                                    return true;
                                }
                                w8d w8dVar = nb2Var.eb;
                                if (w8dVar != null) {
                                    gb2Var10.F2(nb2Var, w8dVar, nb2Var.k1, nb2Var.l1);
                                    return true;
                                }
                                if (nb2Var.hb != null) {
                                    gb2Var10.v1(nb2Var);
                                    return true;
                                }
                            }
                        } else if (i == 496) {
                            gb2 gb2Var11 = nb2Var.Eb;
                            if (gb2Var11 != null) {
                                if (nb2Var.A6) {
                                    gb2Var11.C1(nb2Var);
                                    return true;
                                }
                                gb2Var11.j1(nb2Var);
                                return true;
                            }
                        } else if (i == 493 && (ta2Var = nb2Var.P4) != null) {
                            ta2Var.t();
                            return true;
                        }
                    }
                    return false;
                }
                ClickableSpan a2 = a(i, false);
                if (a2 != null) {
                    nb2Var.Eb.d0(nb2Var, a2, false);
                    nb2Var.A3(i, 1, null);
                    return true;
                }
            }
        } else if (i2 == 32) {
            ClickableSpan a3 = a(i, i >= 3000);
            if (a3 != null && (gb2Var = nb2Var.Eb) != null) {
                gb2Var.d0(nb2Var, a3, true);
                nb2Var.A3(i, 2, null);
            }
        }
        return true;
    }
}
