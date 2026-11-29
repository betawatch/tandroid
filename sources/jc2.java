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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jc2 extends AccessibilityNodeProvider {
    public final bd2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public jc2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i == 5000) {
            return null;
        }
        bd2 bd2Var = this.a;
        if (z) {
            int i2 = i - 3000;
            CharSequence charSequence = bd2Var.Q5.z;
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
        CharSequence charSequence2 = bd2Var.Q5.v;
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

    public final vm9 b(int[] iArr, int i) {
        zn9 zn9Var;
        s67 s67Var = this.a.Q5;
        if (s67Var == null || (zn9Var = s67Var.y2) == null) {
            return null;
        }
        ArrayList arrayList = zn9Var.g;
        int i2 = i - 6000;
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vm9 vm9Var = (vm9) arrayList.get(i4);
            if (vm9Var.R()) {
                int B = vm9Var.B() + (vm9Var.r == null ? 0 : 1) + i3;
                if (i2 < B) {
                    iArr[0] = i2 - i3;
                    return vm9Var;
                }
                i3 = B;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x085a A[LOOP:3: B:101:0x0858->B:102:0x085a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x088c A[LOOP:4: B:112:0x088a->B:113:0x088c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0956  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0964  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0994  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0676 A[LOOP:11: B:405:0x0674->B:406:0x0676, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x07e9  */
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
        TLRPC.Document document;
        zn9 zn9Var;
        TLRPC.TL_messageReactions tL_messageReactions;
        int i4;
        ArrayList<TLRPC.ReactionCount> arrayList6;
        boolean z6;
        TLRPC.MessagePeerReaction messagePeerReaction;
        String str3;
        int i5;
        String M0;
        byte b;
        String str4;
        int i6;
        StaticLayout staticLayout;
        String s;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        ArrayList arrayList7;
        int size;
        int i7;
        int size2;
        int i8;
        cd2 cd2Var;
        byte b2;
        s67 s67Var;
        zn9 zn9Var2;
        int i9;
        RectF rectF;
        ArrayList arrayList8;
        int size3;
        int i10;
        int[] iArr = {0, 0};
        bd2 bd2Var = this.a;
        bd2Var.getLocationOnScreen(iArr);
        ArrayList arrayList9 = bd2Var.Q4;
        ArrayList arrayList10 = bd2Var.I5;
        StaticLayout[] staticLayoutArr2 = bd2Var.D9;
        SparseArray sparseArray = bd2Var.Kb;
        if (i != -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setSource(bd2Var, i);
            obtain.setParent(bd2Var);
            obtain.setPackageName(bd2Var.getContext().getPackageName());
            Rect rect = this.d;
            if (i == 5000) {
                TLRPC.User user = bd2Var.wa;
                if (user != null) {
                    obtain.setText(nec.r(user));
                    float f = bd2Var.t9;
                    int i11 = (int) f;
                    float f2 = bd2Var.u9;
                    rect.set(i11, (int) f2, (int) (f + bd2Var.r9), (int) (f2 + (bd2Var.h9 != null ? r4.getHeight() : 10)));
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
                vm9 b3 = b(iArr2, i);
                if (b3 != null) {
                    obtain.setText(b3.w(iArr2[0]));
                    b3.v(iArr2[0], rect);
                    rect.offset(bd2Var.o0, bd2Var.u0);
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
                    } else if (b3.O(i12)) {
                        obtain.setClassName("android.widget.TextView");
                    } else {
                        obtain.setClassName("android.widget.ImageView");
                    }
                    obtain.setEnabled(true);
                    if (z7) {
                        obtain.setCheckable(true);
                        c = 0;
                        obtain.setChecked(b3.L(iArr2[0]));
                    } else {
                        c = 0;
                    }
                    boolean M = b3.M(iArr2[c]);
                    obtain.setClickable(M);
                    if (M) {
                        obtain.addAction(16);
                    }
                    z2 = true;
                }
                return null;
            }
            RectF rectF2 = this.c;
            if (i >= 3000) {
                CharSequence charSequence = bd2Var.Q5.z;
                if ((charSequence instanceof Spannable) && bd2Var.m3 != null) {
                    Spannable spannable = (Spannable) charSequence;
                    ClickableSpan a = a(i, false);
                    if (a != null) {
                        int[] Z1 = bd2.Z1(spannable, a);
                        obtain.setText(spannable.subSequence(Z1[0], Z1[1]).toString());
                        ArrayList arrayList11 = bd2Var.m3.e;
                        int size4 = arrayList11.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size4) {
                                z4 = true;
                                break;
                            }
                            Object obj = arrayList11.get(i13);
                            i13++;
                            p67 p67Var = (p67) obj;
                            int length = p67Var.e.getText().length();
                            int i14 = p67Var.n;
                            int[] iArr3 = iArr;
                            int i15 = Z1[0];
                            if (i14 <= i15) {
                                int i16 = length + i14;
                                int i17 = Z1[1];
                                if (i16 >= i17) {
                                    p67Var.e.getSelectionPath(i15 - i14, i17 - i14, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) p67Var.p(bd2Var.m3.e, bd2Var.vb));
                                    rect.offset(bd2Var.o0, bd2Var.u0);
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
                CharSequence charSequence2 = bd2Var.Q5.v;
                if (charSequence2 instanceof Spannable) {
                    Spannable spannable2 = (Spannable) charSequence2;
                    ClickableSpan a2 = a(i, false);
                    if (a2 != null) {
                        int[] Z12 = bd2.Z1(spannable2, a2);
                        obtain.setText(spannable2.subSequence(Z12[0], Z12[1]).toString());
                        ArrayList arrayList12 = bd2Var.Q5.B2;
                        int size5 = arrayList12.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size5) {
                                z3 = true;
                                break;
                            }
                            Object obj2 = arrayList12.get(i18);
                            i18++;
                            p67 p67Var2 = (p67) obj2;
                            int length2 = p67Var2.e.getText().length();
                            int i19 = p67Var2.n;
                            int i20 = Z12[0];
                            if (i19 <= i20) {
                                int i21 = length2 + i19;
                                arrayList2 = arrayList12;
                                int i22 = Z12[1];
                                if (i21 >= i22) {
                                    p67Var2.e.getSelectionPath(i20 - i19, i22 - i19, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) p67Var2.p(bd2Var.Q5.B2, bd2Var.vb));
                                    rect.offset(bd2Var.o0, bd2Var.u0);
                                    obtain.setBoundsInParent(rect);
                                    if (sparseArray.get(i) == null) {
                                        sparseArray.put(i, new Rect(rect));
                                    }
                                    z3 = true;
                                    rect.offset(iArr[0], iArr[1]);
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
                int i23 = i - 1000;
                if (i23 < arrayList10.size()) {
                    wp0 wp0Var = (wp0) arrayList10.get(i23);
                    if (!wp0Var.b) {
                        obtain.setText(wp0Var.h.i());
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        obtain.setClickable(true);
                        obtain.addAction(16);
                        float f3 = wp0Var.c;
                        float f4 = bd2Var.K5;
                        int i24 = wp0Var.d;
                        rect.set((int) (f3 * f4), i24, (int) ((f3 + wp0Var.e) * f4), wp0Var.f + i24);
                        rect.offset(bd2Var.Q5.O3() ? (bd2Var.getMeasuredWidth() - bd2Var.getWidthForButtons()) - hm.L(10.0f) : bd2Var.N6 + hm.L(bd2Var.C6 ? 1.0f : 7.0f), bd2Var.e7);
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
                int i25 = i - 500;
                if (i25 < arrayList9.size()) {
                    ad2 ad2Var = (ad2) arrayList9.get(i25);
                    StringBuilder sb = new StringBuilder(ad2Var.p.getText());
                    if (bd2Var.W4) {
                        obtain.setSelected(ad2Var.i);
                        sb.append(", ");
                        sb.append(ad2Var.d);
                        sb.append("%");
                        TLRPC.Poll poll = bd2Var.j5;
                        if (poll != null && poll.quiz && (ad2Var.i || ad2Var.l)) {
                            sb.append(", ");
                            if (ad2Var.l) {
                                str2 = "AccDescrQuizCorrectAnswer";
                                i3 = 2131754791;
                            } else {
                                str2 = "AccDescrQuizIncorrectAnswer";
                                i3 = 2131754789;
                            }
                            sb.append(nd6.M0(i3, str2));
                        }
                    } else {
                        obtain.setClassName("android.widget.Button");
                    }
                    obtain.setText(sb);
                    obtain.setEnabled(true);
                    obtain.addAction(16);
                    int i26 = ad2Var.b + bd2Var.hb;
                    int L = bd2Var.b7 - hm.L(76.0f);
                    int i27 = ad2Var.a;
                    rect.set(i27, i26, L + i27, ad2Var.c + i26);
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
                obtain.setText(nd6.L0(2131754790));
                obtain.addAction(16);
                rect.set(bd2Var.o5 - hm.L(8.0f), bd2Var.p5 - hm.L(8.0f), hm.L(32.0f) + bd2Var.o5, hm.L(32.0f) + bd2Var.p5);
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
                StaticLayout staticLayout2 = bd2Var.r2;
                if (staticLayout2 != null) {
                    obtain.setText(staticLayout2.getText());
                }
                obtain.addAction(16);
                bd2Var.M2.round(rect);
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
                StaticLayout staticLayout3 = bd2Var.o2;
                if (staticLayout3 != null) {
                    obtain.setText(staticLayout3.getText());
                }
                obtain.addAction(16);
                bd2Var.v2.round(rect);
                cd2 cd2Var2 = bd2Var.w2;
                if (cd2Var2 != null && (arrayList = cd2Var2.g) != null && arrayList.size() > 1) {
                    xc2 xc2Var = (xc2) bd2Var.w2.g.get(0);
                    if (!xc2Var.e.isEmpty()) {
                        rect.set(rect.left, rect.top, rect.right, (int) (rect.bottom - xc2Var.e.height()));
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
                int i28 = 491;
                if (i != 491) {
                    if (i == 490 || i == 489) {
                        i28 = 491;
                    } else if (i == 498) {
                        obtain.setClassName("android.widget.ImageButton");
                        obtain.setEnabled(true);
                        if (bd2Var.I2(bd2Var.Q5)) {
                            obtain.setContentDescription(nd6.M0(2131754814, "AccDescrOpenChat"));
                        } else {
                            obtain.setContentDescription(nd6.M0(2131745155, "ShareFile"));
                        }
                        obtain.addAction(16);
                        int i29 = (int) bd2Var.d9;
                        rect.set(i29, (int) bd2Var.e9, hm.L(40.0f) + i29, hm.L(32.0f) + ((int) bd2Var.e9));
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
                        StringBuilder sb2 = new StringBuilder(nd6.M0(2131745958, "Reply"));
                        sb2.append(", ");
                        StaticLayout staticLayout4 = bd2Var.Q7;
                        if (staticLayout4 != null) {
                            sb2.append(staticLayout4.getText());
                            sb2.append(", ");
                        }
                        StaticLayout staticLayout5 = bd2Var.R7;
                        if (staticLayout5 != null) {
                            sb2.append(staticLayout5.getText());
                        }
                        obtain.setContentDescription(sb2.toString());
                        obtain.addAction(16);
                        int i30 = bd2Var.U7;
                        rect.set(i30, bd2Var.V7, Math.max(bd2Var.X7, bd2Var.Z7) + i30, bd2Var.V7 + ((int) bd2Var.W7));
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
                            int i31 = 0;
                            while (i31 < 2) {
                                sb3.append(staticLayoutArr2[i31].getText());
                                sb3.append(i31 == 0 ? " " : "\n");
                                i31++;
                            }
                        }
                        obtain.setContentDescription(sb3.toString());
                        obtain.addAction(16);
                        float f5 = bd2Var.G9;
                        float[] fArr = bd2Var.J9;
                        int min = (int) Math.min(f5 - fArr[0], f5 - fArr[1]);
                        int i32 = bd2Var.H9;
                        rect.set(min, i32, bd2Var.E9 + min, bd2Var.I9 + i32);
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
                        int repliesCount = bd2Var.getRepliesCount();
                        s67 s67Var2 = bd2Var.Q5;
                        if (s67Var2 == null || s67Var2.O5() || bd2Var.Q5.G2()) {
                            S = (bd2Var.u6 || repliesCount <= 0) ? null : nd6.S(null, repliesCount);
                        } else if (bd2Var.u6) {
                            S = nd6.M0(2131743172, "ViewInChat");
                        } else {
                            S = repliesCount == 0 ? nd6.M0(2131748730, "LeaveAComment") : nd6.G(repliesCount, "CommentsCount", new Object[0]);
                        }
                        if (S != null) {
                            obtain.setText(S);
                        }
                        obtain.addAction(16);
                        rect.set(bd2Var.y7);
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
                        if (bd2Var.Q5.S4()) {
                            str = "AccActionCloseTranscription";
                            i2 = 2131754935;
                        } else {
                            str = "AccActionOpenTranscription";
                            i2 = 2131754927;
                        }
                        obtain.setText(nd6.M0(i2, str));
                        obtain.addAction(16);
                        if (bd2Var.J4 != null) {
                            rect.set((int) bd2Var.F1().b, (int) bd2Var.F1().c, (int) (bd2Var.F1().b + bd2Var.J4.C()), (int) (bd2Var.F1().c + bd2Var.J4.i()));
                        }
                        obtain.setBoundsInParent(rect);
                        z = true;
                        rect.offset(iArr[0], iArr[1]);
                        obtain.setBoundsInScreen(rect);
                        obtain.setClickable(true);
                    }
                }
                byte b4 = i == i28 ? (byte) 5 : i == 490 ? (byte) 31 : (byte) 30;
                int i33 = 0;
                while (true) {
                    cd2 cd2Var3 = bd2Var.w2;
                    if (cd2Var3 == null || i33 >= cd2Var3.g.size()) {
                        break;
                    }
                    xc2 xc2Var2 = (xc2) bd2Var.w2.g.get(i33);
                    if (xc2Var2.a == b4) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        StaticLayout staticLayout6 = xc2Var2.d;
                        if (staticLayout6 != null) {
                            obtain.setText(staticLayout6.getText());
                        }
                        obtain.addAction(16);
                        xc2Var2.e.round(rect);
                        obtain.setBoundsInParent(rect);
                        if (sparseArray.get(i) == null || !((Rect) sparseArray.get(i)).equals(rect)) {
                            sparseArray.put(i, new Rect(rect));
                        }
                        z2 = true;
                        rect.offset(iArr[0], iArr[1]);
                        obtain.setBoundsInScreen(rect);
                        obtain.setClickable(true);
                    } else {
                        i33++;
                    }
                }
                z2 = true;
            }
            z2 = z;
            obtain.setFocusable(z2);
            obtain.setVisibleToUser(z2);
            return obtain;
        }
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(bd2Var);
        bd2Var.onInitializeAccessibilityNodeInfo(obtain2);
        s67 s67Var3 = bd2Var.Q5;
        if (s67Var3 != null && s67Var3.N3()) {
            s67 s67Var4 = bd2Var.Q5;
            if (!s67Var4.r1 && s67Var4.E4()) {
                z5 = true;
                s67 s67Var5 = bd2Var.Q5;
                boolean z8 = s67Var5 == null && s67Var5.R2();
                s67 s67Var6 = bd2Var.Q5;
                j = s67Var6 == null ? s67Var6.H0 : 0L;
                spannableStringBuilder = bd2Var.P2;
                if (spannableStringBuilder == null) {
                    staticLayoutArr = staticLayoutArr2;
                    if (bd2Var.Q2 == z5 && bd2Var.R2 == z8) {
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList10;
                        if (bd2Var.S2 == j) {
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
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, nd6.M0(2131754932, "AccActionMessageOptions")));
                            int iconForCurrentState = bd2Var.getIconForCurrentState();
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 0 ? iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? iconForCurrentState != 5 ? bd2Var.Q5.D == 16 ? nd6.M0(2131752582, "CallAgain") : null : nd6.M0(2131754929, "AccActionOpenFile") : nd6.M0(2131754937, "AccActionCancelDownload") : nd6.M0(2131754934, "AccActionDownload") : nd6.M0(2131754926, "AccActionPause") : nd6.M0(2131754925, "AccActionPlay")));
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, nd6.M0(2131754933, "AccActionEnterSelectionMode")));
                            if (bd2Var.getMiniIconForCurrentState() == 2) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_small_button, nd6.M0(2131754934, "AccActionDownload")));
                            }
                            if (!bd2Var.V8 || bd2Var.s8) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, nd6.M0(2131743949, "SummaryTitle")));
                            }
                            arrayList7 = bd2Var.Q5.B2;
                            if (arrayList7 != null) {
                                int size6 = arrayList7.size();
                                int i34 = 0;
                                while (true) {
                                    if (i34 >= size6) {
                                        break;
                                    }
                                    Object obj3 = arrayList7.get(i34);
                                    i34++;
                                    if (((p67) obj3).O) {
                                        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_copy_code, nd6.M0(2131751698, "CopyCode")));
                                        break;
                                    }
                                }
                            }
                            if ((!bd2Var.Q5.O4() || bd2Var.Q5.g4() || bd2Var.Q5.I3()) && MediaController.z().H(bd2Var.Q5)) {
                                bd2Var.F4.f(accessibilityNodeInfo2);
                            }
                            if (bd2Var.I4 && bd2Var.J4 != null) {
                                accessibilityNodeInfo2.addChild(bd2Var, 493);
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                                if (bd2Var.f6 && bd2Var.wa != null && !bd2Var.Q5.N3()) {
                                    accessibilityNodeInfo2.addChild(bd2Var, 5000);
                                }
                                CharSequence charSequence3 = bd2Var.Q5.v;
                                if (charSequence3 instanceof Spannable) {
                                    Spannable spannable3 = (Spannable) charSequence3;
                                    int i35 = 0;
                                    for (CharacterStyle characterStyle : (CharacterStyle[]) spannable3.getSpans(0, spannable3.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(bd2Var, i35 + 2000);
                                        i35++;
                                    }
                                }
                                CharSequence charSequence4 = bd2Var.Q5.z;
                                if ((charSequence4 instanceof Spannable) && bd2Var.m3 != null) {
                                    Spannable spannable4 = (Spannable) charSequence4;
                                    int i36 = 0;
                                    for (CharacterStyle characterStyle2 : (CharacterStyle[]) spannable4.getSpans(0, spannable4.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(bd2Var, i36 + 3000);
                                        i36++;
                                    }
                                }
                            }
                            size = arrayList3.size();
                            int i37 = 0;
                            i7 = 0;
                            while (i7 < size) {
                                Object obj4 = arrayList3.get(i7);
                                i7++;
                                accessibilityNodeInfo2.addChild(bd2Var, i37 + 1000);
                                i37++;
                            }
                            if (bd2Var.r5 && bd2Var.o5 != -1 && bd2Var.Q5.S3()) {
                                accessibilityNodeInfo2.addChild(bd2Var, 495);
                            }
                            size2 = arrayList5.size();
                            int i38 = 0;
                            i8 = 0;
                            while (i8 < size2) {
                                Object obj5 = arrayList5.get(i8);
                                i8++;
                                accessibilityNodeInfo2.addChild(bd2Var, i38 + 500);
                                i38++;
                            }
                            if (bd2Var.u2 && !bd2Var.M2.isEmpty()) {
                                accessibilityNodeInfo2.addChild(bd2Var, 499);
                            }
                            cd2Var = bd2Var.w2;
                            if (cd2Var != null && cd2Var.b && (rectF = bd2Var.v2) != null && !rectF.isEmpty()) {
                                accessibilityNodeInfo2.addChild(bd2Var, 492);
                                arrayList8 = bd2Var.w2.g;
                                if (arrayList8 != null && arrayList8.size() > 1) {
                                    ArrayList arrayList13 = bd2Var.w2.g;
                                    size3 = arrayList13.size();
                                    i10 = 0;
                                    while (i10 < size3) {
                                        Object obj6 = arrayList13.get(i10);
                                        i10++;
                                        xc2 xc2Var3 = (xc2) obj6;
                                        if (bd2Var.w2.d && xc2Var3.a == 5 && !xc2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(bd2Var, 491);
                                        }
                                        if (bd2Var.w2.e && xc2Var3.a == 31 && !xc2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(bd2Var, 490);
                                        }
                                        if (bd2Var.w2.c && xc2Var3.a == 30 && !xc2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(bd2Var, 489);
                                        }
                                    }
                                }
                            }
                            if (bd2Var.n7 != null) {
                                accessibilityNodeInfo2.addChild(bd2Var, 496);
                            }
                            b2 = bd2Var.R8;
                            if (b2 != 1 || b2 == 2) {
                                accessibilityNodeInfo2.addChild(bd2Var, 498);
                            }
                            if (bd2Var.Q7 != null) {
                                accessibilityNodeInfo2.addChild(bd2Var, 497);
                            }
                            s67Var = bd2Var.Q5;
                            if (s67Var != null && (zn9Var2 = s67Var.y2) != null) {
                                int i39 = 0;
                                for (i9 = 0; i9 < zn9Var2.g.size(); i9++) {
                                    vm9 vm9Var = (vm9) zn9Var2.g.get(i9);
                                    if (vm9Var.R()) {
                                        int B = vm9Var.B() + (vm9Var.r == null ? 0 : 1);
                                        for (int i40 = 0; i40 < B; i40++) {
                                            accessibilityNodeInfo2.addChild(bd2Var, i39 + 6000 + i40);
                                        }
                                        i39 += B;
                                    }
                                }
                            }
                            if (staticLayoutArr[0] != null && staticLayoutArr[1] != null) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, nd6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                            }
                            if (bd2Var.k1 && bd2Var.getBackground() == null) {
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
                if (bd2Var.f6 || bd2Var.wa == null || bd2Var.Q5.N3()) {
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    j2 = j;
                } else {
                    spannableStringBuilder.append((CharSequence) nec.r(bd2Var.wa));
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    spannableStringBuilder.setSpan(new ic2(this, bd2Var.wa), 0, spannableStringBuilder.length(), 33);
                    CharSequence adminAccessibilityText = bd2Var.getAdminAccessibilityText();
                    if (TextUtils.isEmpty(adminAccessibilityText)) {
                        j2 = j;
                    } else if (bd2Var.l9) {
                        j2 = j;
                        spannableStringBuilder.append(' ').append((CharSequence) nd6.Z(bd2Var.j9 ? 2131754722 : 2131754721, adminAccessibilityText));
                    } else {
                        j2 = j;
                        spannableStringBuilder.append((CharSequence) ", ").append(adminAccessibilityText);
                    }
                    spannableStringBuilder.append('\n');
                }
                if (bd2Var.F9) {
                    int i41 = 0;
                    while (i41 < 2) {
                        StaticLayout staticLayout7 = staticLayoutArr[i41];
                        if (staticLayout7 != null && staticLayout7.getText() != null) {
                            spannableStringBuilder.append(staticLayoutArr[i41].getText());
                            spannableStringBuilder.append(i41 == 0 ? " " : "\n");
                        }
                        i41++;
                    }
                }
                document = bd2Var.N1;
                if (document != null && bd2Var.M1 == 1) {
                    s = ad4.s(document);
                    if (s.indexOf(46) != -1) {
                        spannableStringBuilder.append((CharSequence) nd6.Z(2131754885, s.substring(s.lastIndexOf(46) + 1).toUpperCase(Locale.ROOT)));
                    }
                }
                zn9Var = bd2Var.Q5.y2;
                if (zn9Var == null && !zn9Var.g.isEmpty()) {
                    ArrayList arrayList14 = bd2Var.Q5.y2.g;
                    int size7 = arrayList14.size();
                    int i42 = 0;
                    while (i42 < size7) {
                        Object obj7 = arrayList14.get(i42);
                        i42++;
                        vm9 vm9Var2 = (vm9) obj7;
                        if (vm9Var2.R()) {
                            int length3 = spannableStringBuilder.length();
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            vm9Var2.j(spannableStringBuilder2);
                            ArrayList arrayList15 = arrayList14;
                            CharSequence x = vm9Var2.x();
                            int i43 = size7;
                            CharSequence text = (!vm9Var2.x || (staticLayout = vm9Var2.d) == null) ? null : staticLayout.getText();
                            if (!TextUtils.isEmpty(text)) {
                                spannableStringBuilder.append(text);
                                if (!TextUtils.isEmpty(x) || spannableStringBuilder2.length() > 0) {
                                    spannableStringBuilder.append(' ');
                                }
                            }
                            if (!TextUtils.isEmpty(x)) {
                                spannableStringBuilder.append(x);
                                if (spannableStringBuilder2.length() > 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                            }
                            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                            if (spannableStringBuilder.length() > length3 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                                spannableStringBuilder.append('\n');
                            }
                            arrayList14 = arrayList15;
                            size7 = i43;
                        }
                    }
                } else if (!TextUtils.isEmpty(bd2Var.Q5.v)) {
                    CharSequence charSequence5 = bd2Var.Q5.v;
                    if (charSequence5 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence5;
                        ql2[] ql2VarArr = (ql2[]) spanned.getSpans(0, spanned.length(), ql2.class);
                        if (ql2VarArr != null && ql2VarArr.length > 0) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence5);
                            Arrays.sort(ql2VarArr, new hc2(spanned, (byte) 0));
                            int length4 = ql2VarArr.length;
                            int i44 = 0;
                            while (i44 < length4) {
                                ql2 ql2Var = ql2VarArr[i44];
                                int i45 = length4;
                                int spanStart = spanned.getSpanStart(ql2Var);
                                Spanned spanned2 = spanned;
                                if (spanStart >= 0) {
                                    spannableStringBuilder3.insert(spanStart, (CharSequence) (((Object) (TextUtils.isEmpty(ql2Var.a) ? nd6.L0(2131754893) : nd6.Z(2131754892, p67.b(ql2Var.a)))) + ". "));
                                }
                                i44++;
                                length4 = i45;
                                spanned = spanned2;
                            }
                            charSequence5 = spannableStringBuilder3;
                        }
                    }
                    spannableStringBuilder.append(charSequence5);
                }
                if (bd2Var.N1 != null && (((b = bd2Var.M1) == 1 || b == 2 || b == 4) && bd2Var.O3 == 1 && bd2Var.A3 != null)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (bd2Var.Q5.n4()) {
                        str4 = "AccDescrDownloadProgress";
                        i6 = 2131754884;
                    } else {
                        str4 = "AccDescrUploadProgress";
                        i6 = 2131754737;
                    }
                    spannableStringBuilder.append((CharSequence) nd6.Y(i6, str4, hm.i0(bd2Var.Q5.H0, false, false), hm.i0(bd2Var.A1, false, false)));
                }
                if (!bd2Var.Q5.I3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) nd6.Y(2131754827, "AccDescrMusicInfo", bd2Var.Q5.w1(true), bd2Var.Q5.y1(true)));
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) nd6.z((int) bd2Var.Q5.L0()));
                } else if (bd2Var.Q5.O4() || bd2Var.Lb) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) nd6.z((int) bd2Var.Q5.L0()));
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (bd2Var.Q5.R2()) {
                        spannableStringBuilder.append((CharSequence) nd6.M0(2131754833, "AccDescrMsgNotPlayed"));
                    } else {
                        spannableStringBuilder.append((CharSequence) nd6.M0(2131754832, "AccDescrMsgPlayed"));
                    }
                }
                if (bd2Var.j5 != null) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) bd2Var.j5.question.text);
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (bd2Var.X4) {
                        M0 = nd6.M0(2131750623, "FinalResults");
                    } else {
                        TLRPC.Poll poll2 = bd2Var.j5;
                        boolean z9 = poll2.quiz;
                        boolean z10 = poll2.public_voters;
                        M0 = z9 ? z10 ? nd6.M0(2131746140, "QuizPoll") : nd6.M0(2131754209, "AnonymousQuizPoll") : z10 ? nd6.M0(2131746283, "PublicPoll") : nd6.M0(2131754210, "AnonymousPoll");
                    }
                    spannableStringBuilder.append((CharSequence) M0);
                }
                if (bd2Var.N1 != null) {
                    if (bd2Var.M1 == 4) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) nd6.z((int) bd2Var.Q5.L0()));
                    }
                    if (bd2Var.O3 == 0 || bd2Var.M1 == 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) hm.i0(bd2Var.N1.size, false, false));
                    }
                }
                if (!bd2Var.Q5.S4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(bd2Var.Q5.i2());
                } else if (s67.n1(bd2Var.Q5.k) != null && !TextUtils.isEmpty(bd2Var.Q5.z)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(bd2Var.Q5.z);
                }
                if (bd2Var.Q5.N3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) nd6.Y(2131754784, "AccDescrReceivedDate", nd6.M0(2131743733, "TodayAt") + " " + ((Object) bd2Var.R9)));
                } else if (bd2Var.Q5.p4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (bd2Var.Q5.r1) {
                        spannableStringBuilder.append((CharSequence) nd6.Y(2131754776, "AccDescrScheduledDate", bd2Var.R9));
                    } else {
                        spannableStringBuilder.append((CharSequence) nd6.Y(2131754760, "AccDescrSentDate", nd6.M0(2131743733, "TodayAt") + " " + ((Object) bd2Var.R9)));
                        spannableStringBuilder.append((CharSequence) ", ");
                        if (bd2Var.Q5.E4()) {
                            str3 = "AccDescrMsgUnread";
                            i5 = 2131754828;
                        } else {
                            str3 = "AccDescrMsgRead";
                            i5 = 2131754831;
                        }
                        spannableStringBuilder.append((CharSequence) nd6.M0(i5, str3));
                    }
                } else if (bd2Var.Q5.n4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) nd6.M0(2131754830, "AccDescrMsgSending"));
                    RadialProgress2 radialProgress2 = bd2Var.Q0;
                    float f6 = (radialProgress2.c ? radialProgress2.j : radialProgress2.i).w;
                    if (f6 > 0.0f) {
                        spannableStringBuilder.append((CharSequence) Integer.toString(Math.round(f6 * 100.0f))).append((CharSequence) "%");
                    }
                } else if (bd2Var.Q5.m4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) nd6.M0(2131754829, "AccDescrMsgSendingError"));
                }
                if (bd2Var.getRepliesCount() > 0 && !bd2Var.x7) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) nd6.G(bd2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
                }
                tL_messageReactions = bd2Var.Q5.k.reactions;
                if (tL_messageReactions != null && (arrayList6 = tL_messageReactions.results) != null) {
                    String str5 = "";
                    if (arrayList6.size() != 1) {
                        TLRPC.ReactionCount reactionCount = bd2Var.Q5.k.reactions.results.get(0);
                        TLRPC.Reaction reaction = reactionCount.reaction;
                        String str6 = reaction instanceof TLRPC.TL_reactionEmoji ? ((TLRPC.TL_reactionEmoji) reaction).emoticon : "";
                        int i46 = reactionCount.count;
                        if (i46 == 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            ArrayList<TLRPC.MessagePeerReaction> arrayList16 = bd2Var.Q5.k.reactions.recent_reactions;
                            if (arrayList16 == null || arrayList16.size() != 1 || (messagePeerReaction = bd2Var.Q5.k.reactions.recent_reactions.get(0)) == null) {
                                z6 = false;
                            } else {
                                TLRPC.User Y1 = ye7.t1(bd2Var.a6).Y1(Long.valueOf(s67.B1(messagePeerReaction.peer_id)));
                                z6 = nec.D(Y1);
                                if (Y1 != null) {
                                    str5 = nec.j(Y1);
                                }
                            }
                            if (z6) {
                                spannableStringBuilder.append((CharSequence) nd6.Y(2131754720, "AccDescrYouReactedWith", str6));
                            } else {
                                spannableStringBuilder.append((CharSequence) nd6.Y(2131754786, "AccDescrReactedWith", str5, str6));
                            }
                        } else if (i46 > 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            spannableStringBuilder.append((CharSequence) nd6.G(reactionCount.count, "AccDescrNumberOfPeopleReactions", str6));
                        }
                    } else {
                        spannableStringBuilder.append((CharSequence) nd6.M0(2131746082, "Reactions")).append((CharSequence) ": ");
                        int size8 = bd2Var.Q5.k.reactions.results.size();
                        int i47 = 0;
                        while (i47 < size8) {
                            TLRPC.ReactionCount reactionCount2 = bd2Var.Q5.k.reactions.results.get(i47);
                            TLRPC.Reaction reaction2 = reactionCount2.reaction;
                            spannableStringBuilder.append((CharSequence) (reaction2 instanceof TLRPC.TL_reactionEmoji ? ((TLRPC.TL_reactionEmoji) reaction2).emoticon : "")).append((CharSequence) " ").append((CharSequence) (reactionCount2.count + ""));
                            i47++;
                            if (i47 < size8) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                        }
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                }
                if ((bd2Var.Q5.k.flags & 1024) == 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i4 = 0;
                    spannableStringBuilder.append((CharSequence) nd6.G(bd2Var.Q5.k.views, "AccDescrNumberOfViews", new Object[0]));
                } else {
                    i4 = 0;
                }
                spannableStringBuilder.append((CharSequence) "\n");
                for (CharacterStyle characterStyle3 : (CharacterStyle[]) spannableStringBuilder.getSpans(i4, spannableStringBuilder.length(), ClickableSpan.class)) {
                    int spanStart2 = spannableStringBuilder.getSpanStart(characterStyle3);
                    int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle3);
                    spannableStringBuilder.removeSpan(characterStyle3);
                    spannableStringBuilder.setSpan(new r1((Object) this, (Object) characterStyle3, (byte) 5), spanStart2, spanEnd, 33);
                }
                bd2Var.P2 = spannableStringBuilder;
                bd2Var.Q2 = z5;
                bd2Var.R2 = z8;
                bd2Var.S2 = j2;
                if (Build.VERSION.SDK_INT < 24) {
                }
                accessibilityNodeInfo2.setEnabled(true);
                collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, nd6.M0(2131754932, "AccActionMessageOptions")));
                int iconForCurrentState2 = bd2Var.getIconForCurrentState();
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState2 != 0 ? iconForCurrentState2 != 1 ? iconForCurrentState2 != 2 ? iconForCurrentState2 != 3 ? iconForCurrentState2 != 5 ? bd2Var.Q5.D == 16 ? nd6.M0(2131752582, "CallAgain") : null : nd6.M0(2131754929, "AccActionOpenFile") : nd6.M0(2131754937, "AccActionCancelDownload") : nd6.M0(2131754934, "AccActionDownload") : nd6.M0(2131754926, "AccActionPause") : nd6.M0(2131754925, "AccActionPlay")));
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, nd6.M0(2131754933, "AccActionEnterSelectionMode")));
                if (bd2Var.getMiniIconForCurrentState() == 2) {
                }
                if (!bd2Var.V8) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, nd6.M0(2131743949, "SummaryTitle")));
                arrayList7 = bd2Var.Q5.B2;
                if (arrayList7 != null) {
                }
                if (!bd2Var.Q5.O4()) {
                }
                bd2Var.F4.f(accessibilityNodeInfo2);
                if (bd2Var.I4) {
                    accessibilityNodeInfo2.addChild(bd2Var, 493);
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                size = arrayList3.size();
                int i372 = 0;
                i7 = 0;
                while (i7 < size) {
                }
                if (bd2Var.r5) {
                    accessibilityNodeInfo2.addChild(bd2Var, 495);
                }
                size2 = arrayList5.size();
                int i382 = 0;
                i8 = 0;
                while (i8 < size2) {
                }
                if (bd2Var.u2) {
                    accessibilityNodeInfo2.addChild(bd2Var, 499);
                }
                cd2Var = bd2Var.w2;
                if (cd2Var != null) {
                    accessibilityNodeInfo2.addChild(bd2Var, 492);
                    arrayList8 = bd2Var.w2.g;
                    if (arrayList8 != null) {
                        ArrayList arrayList132 = bd2Var.w2.g;
                        size3 = arrayList132.size();
                        i10 = 0;
                        while (i10 < size3) {
                        }
                    }
                }
                if (bd2Var.n7 != null) {
                }
                b2 = bd2Var.R8;
                if (b2 != 1) {
                }
                accessibilityNodeInfo2.addChild(bd2Var, 498);
                if (bd2Var.Q7 != null) {
                }
                s67Var = bd2Var.Q5;
                if (s67Var != null) {
                    int i392 = 0;
                    while (i9 < zn9Var2.g.size()) {
                    }
                }
                if (staticLayoutArr[0] != null) {
                    accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, nd6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                }
                if (bd2Var.k1) {
                }
                accessibilityNodeInfo2.setSelected(true);
                return accessibilityNodeInfo2;
            }
        }
        z5 = false;
        s67 s67Var52 = bd2Var.Q5;
        if (s67Var52 == null) {
        }
        s67 s67Var62 = bd2Var.Q5;
        if (s67Var62 == null) {
        }
        spannableStringBuilder = bd2Var.P2;
        if (spannableStringBuilder == null) {
        }
        spannableStringBuilder = new SpannableStringBuilder();
        if (bd2Var.f6) {
        }
        accessibilityNodeInfo = obtain2;
        arrayList5 = arrayList4;
        j2 = j;
        if (bd2Var.F9) {
        }
        document = bd2Var.N1;
        if (document != null) {
            s = ad4.s(document);
            if (s.indexOf(46) != -1) {
            }
        }
        zn9Var = bd2Var.Q5.y2;
        if (zn9Var == null) {
        }
        if (!TextUtils.isEmpty(bd2Var.Q5.v)) {
        }
        if (bd2Var.N1 != null) {
            spannableStringBuilder.append((CharSequence) "\n");
            if (bd2Var.Q5.n4()) {
            }
            spannableStringBuilder.append((CharSequence) nd6.Y(i6, str4, hm.i0(bd2Var.Q5.H0, false, false), hm.i0(bd2Var.A1, false, false)));
        }
        if (!bd2Var.Q5.I3()) {
        }
        if (bd2Var.j5 != null) {
        }
        if (bd2Var.N1 != null) {
        }
        if (!bd2Var.Q5.S4()) {
        }
        if (bd2Var.Q5.N3()) {
        }
        if (bd2Var.getRepliesCount() > 0) {
            spannableStringBuilder.append((CharSequence) "\n");
            spannableStringBuilder.append((CharSequence) nd6.G(bd2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
        }
        tL_messageReactions = bd2Var.Q5.k.reactions;
        if (tL_messageReactions != null) {
            String str52 = "";
            if (arrayList6.size() != 1) {
            }
        }
        if ((bd2Var.Q5.k.flags & 1024) == 0) {
        }
        spannableStringBuilder.append((CharSequence) "\n");
        while (r6 < r5) {
        }
        bd2Var.P2 = spannableStringBuilder;
        bd2Var.Q2 = z5;
        bd2Var.R2 = z8;
        bd2Var.S2 = j2;
        if (Build.VERSION.SDK_INT < 24) {
        }
        accessibilityNodeInfo2.setEnabled(true);
        collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
        if (collectionItemInfo != null) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, nd6.M0(2131754932, "AccActionMessageOptions")));
        int iconForCurrentState22 = bd2Var.getIconForCurrentState();
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState22 != 0 ? iconForCurrentState22 != 1 ? iconForCurrentState22 != 2 ? iconForCurrentState22 != 3 ? iconForCurrentState22 != 5 ? bd2Var.Q5.D == 16 ? nd6.M0(2131752582, "CallAgain") : null : nd6.M0(2131754929, "AccActionOpenFile") : nd6.M0(2131754937, "AccActionCancelDownload") : nd6.M0(2131754934, "AccActionDownload") : nd6.M0(2131754926, "AccActionPause") : nd6.M0(2131754925, "AccActionPlay")));
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, nd6.M0(2131754933, "AccActionEnterSelectionMode")));
        if (bd2Var.getMiniIconForCurrentState() == 2) {
        }
        if (!bd2Var.V8) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, nd6.M0(2131743949, "SummaryTitle")));
        arrayList7 = bd2Var.Q5.B2;
        if (arrayList7 != null) {
        }
        if (!bd2Var.Q5.O4()) {
        }
        bd2Var.F4.f(accessibilityNodeInfo2);
        if (bd2Var.I4) {
        }
        if (Build.VERSION.SDK_INT < 24) {
        }
        size = arrayList3.size();
        int i3722 = 0;
        i7 = 0;
        while (i7 < size) {
        }
        if (bd2Var.r5) {
        }
        size2 = arrayList5.size();
        int i3822 = 0;
        i8 = 0;
        while (i8 < size2) {
        }
        if (bd2Var.u2) {
        }
        cd2Var = bd2Var.w2;
        if (cd2Var != null) {
        }
        if (bd2Var.n7 != null) {
        }
        b2 = bd2Var.R8;
        if (b2 != 1) {
        }
        accessibilityNodeInfo2.addChild(bd2Var, 498);
        if (bd2Var.Q7 != null) {
        }
        s67Var = bd2Var.Q5;
        if (s67Var != null) {
        }
        if (staticLayoutArr[0] != null) {
        }
        if (bd2Var.k1) {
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
        vc2 vc2Var;
        kc2 kc2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        boolean T;
        CharSequence C;
        bd2 bd2Var = this.a;
        if (i == -1) {
            bd2Var.performAccessibilityAction(i2, bundle);
            return true;
        }
        if (i2 == 64) {
            bd2Var.l3(i, 32768, null);
            return true;
        }
        if (i2 == 16) {
            if (i == 5000) {
                vc2 vc2Var2 = bd2Var.fb;
                if (vc2Var2 != null) {
                    vc2Var2.W(bd2Var, bd2Var.wa, 0.0f, 0.0f);
                    return true;
                }
            } else if (i >= 6000) {
                int[] iArr = {0};
                vm9 b = b(iArr, i);
                if (b != null) {
                    int i3 = iArr[0];
                    CheckBoxBase checkBoxBase = b.r;
                    if (checkBoxBase == null || i3 != 0) {
                        T = b.T(i3 - (checkBoxBase == null ? 0 : 1), bd2Var);
                    } else if (b.n()) {
                        b.d0();
                        T = true;
                    } else {
                        T = false;
                    }
                    if (T) {
                        bd2Var.l3(i, 1, null);
                        int i4 = iArr[0];
                        if (b.r == null || i4 != 0) {
                            C = b.C();
                        } else {
                            C = nd6.M0(b.F() ? 2131754898 : 2131754825, null);
                        }
                        hm.g2(C);
                        return true;
                    }
                }
            } else if (i >= 3000) {
                ClickableSpan a = a(i, true);
                if (a != null) {
                    bd2Var.fb.L(bd2Var, a, false);
                    bd2Var.l3(i, 1, null);
                    return true;
                }
            } else {
                if (i < 2000) {
                    if (i >= 1000) {
                        int i5 = i - 1000;
                        if (i5 < bd2Var.I5.size()) {
                            wp0 wp0Var = (wp0) bd2Var.I5.get(i5);
                            vc2 vc2Var3 = bd2Var.fb;
                            if (vc2Var3 != null && !wp0Var.m) {
                                ir0 ir0Var = wp0Var.j;
                                if (ir0Var != null) {
                                    vc2Var3.y1(bd2Var, ir0Var);
                                } else {
                                    TL_keyboard.KeyboardInlineButton keyboardInlineButton = wp0Var.i;
                                    if (keyboardInlineButton != null) {
                                        vc2Var3.I0(bd2Var, keyboardInlineButton);
                                    }
                                }
                            }
                            bd2Var.l3(i, 1, null);
                            return true;
                        }
                    } else if (i >= 500) {
                        int i6 = i - 500;
                        if (i6 < bd2Var.Q4.size()) {
                            ad2 ad2Var = (ad2) bd2Var.Q4.get(i6);
                            if (bd2Var.fb != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(ad2Var.s);
                                bd2Var.fb.b1(bd2Var, arrayList, -1, 0, 0);
                            }
                            bd2Var.l3(i, 1, null);
                            return true;
                        }
                    } else {
                        if (i == 495) {
                            bd2Var.G0();
                            return true;
                        }
                        if (i == 499) {
                            vc2 vc2Var4 = bd2Var.fb;
                            if (vc2Var4 != null) {
                                vc2Var4.q1(bd2Var, bd2Var.y2);
                                return true;
                            }
                        } else if (i == 492) {
                            vc2 vc2Var5 = bd2Var.fb;
                            if (vc2Var5 != null) {
                                vc2Var5.q1(bd2Var, 5);
                                return true;
                            }
                        } else if (i == 491) {
                            vc2 vc2Var6 = bd2Var.fb;
                            if (vc2Var6 != null) {
                                vc2Var6.q1(bd2Var, 5);
                                return true;
                            }
                        } else if (i == 490) {
                            vc2 vc2Var7 = bd2Var.fb;
                            if (vc2Var7 != null) {
                                vc2Var7.q1(bd2Var, 31);
                                return true;
                            }
                        } else if (i == 489) {
                            vc2 vc2Var8 = bd2Var.fb;
                            if (vc2Var8 != null) {
                                vc2Var8.q1(bd2Var, 30);
                                return true;
                            }
                        } else if (i == 498) {
                            vc2 vc2Var9 = bd2Var.fb;
                            if (vc2Var9 != null) {
                                vc2Var9.Z0(bd2Var);
                                return true;
                            }
                        } else if (i == 497) {
                            if (bd2Var.fb != null) {
                                if (bd2Var.o6 && !bd2Var.m6) {
                                    TLRPC.MessageReplyHeader messageReplyHeader2 = bd2Var.Q5.k.reply_to;
                                }
                                if (bd2Var.Q5.B2() || bd2Var.M7 || ((message = bd2Var.Q5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null)) {
                                    bd2Var.fb.H(bd2Var, bd2Var.Q5.N1(), 0.0f, 0.0f, false);
                                    return true;
                                }
                            }
                        } else if (i == 494) {
                            vc2 vc2Var10 = bd2Var.fb;
                            if (vc2Var10 != null) {
                                TLRPC.Chat chat = bd2Var.Ha;
                                if (chat != null) {
                                    vc2Var10.T1(bd2Var, chat, bd2Var.Q5.k.fwd_from.channel_post, bd2Var.h1, bd2Var.i1, false);
                                    return true;
                                }
                                TLRPC.User user = bd2Var.Fa;
                                if (user != null) {
                                    vc2Var10.W(bd2Var, user, bd2Var.h1, bd2Var.i1);
                                    return true;
                                }
                                if (bd2Var.Ia != null) {
                                    vc2Var10.N0(bd2Var);
                                    return true;
                                }
                            }
                        } else if (i == 496) {
                            vc2 vc2Var11 = bd2Var.fb;
                            if (vc2Var11 != null) {
                                if (bd2Var.u6) {
                                    vc2Var11.Z0(bd2Var);
                                    return true;
                                }
                                vc2Var11.C0(bd2Var);
                                return true;
                            }
                        } else if (i == 493 && (kc2Var = bd2Var.J4) != null) {
                            kc2Var.q();
                            return true;
                        }
                    }
                    return false;
                }
                ClickableSpan a2 = a(i, false);
                if (a2 != null) {
                    bd2Var.fb.L(bd2Var, a2, false);
                    bd2Var.l3(i, 1, null);
                    return true;
                }
            }
        } else if (i2 == 32) {
            ClickableSpan a3 = a(i, i >= 3000);
            if (a3 != null && (vc2Var = bd2Var.fb) != null) {
                vc2Var.L(bd2Var, a3, true);
                bd2Var.l3(i, 2, null);
            }
        }
        return true;
    }
}
