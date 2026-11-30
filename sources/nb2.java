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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nb2 extends AccessibilityNodeProvider {
    public final fc2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public nb2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i == 5000) {
            return null;
        }
        fc2 fc2Var = this.a;
        if (z) {
            int i2 = i - 3000;
            CharSequence charSequence = fc2Var.Q5.z;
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
        CharSequence charSequence2 = fc2Var.Q5.v;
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

    public final sn9 b(int[] iArr, int i) {
        wo9 wo9Var;
        a77 a77Var = this.a.Q5;
        if (a77Var == null || (wo9Var = a77Var.y2) == null) {
            return null;
        }
        ArrayList arrayList = wo9Var.g;
        int i2 = i - 6000;
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            sn9 sn9Var = (sn9) arrayList.get(i4);
            if (sn9Var.T()) {
                int D = sn9Var.D() + (sn9Var.r == null ? 0 : 1) + i3;
                if (i2 < D) {
                    iArr[0] = i2 - i3;
                    return sn9Var;
                }
                i3 = D;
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
        wo9 wo9Var;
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
        String t;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        ArrayList arrayList7;
        int size;
        int i7;
        int size2;
        int i8;
        gc2 gc2Var;
        byte b2;
        a77 a77Var;
        wo9 wo9Var2;
        int i9;
        RectF rectF;
        ArrayList arrayList8;
        int size3;
        int i10;
        int[] iArr = {0, 0};
        fc2 fc2Var = this.a;
        fc2Var.getLocationOnScreen(iArr);
        ArrayList arrayList9 = fc2Var.Q4;
        ArrayList arrayList10 = fc2Var.I5;
        StaticLayout[] staticLayoutArr2 = fc2Var.D9;
        SparseArray sparseArray = fc2Var.Kb;
        if (i != -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setSource(fc2Var, i);
            obtain.setParent(fc2Var);
            obtain.setPackageName(fc2Var.getContext().getPackageName());
            Rect rect = this.d;
            if (i == 5000) {
                TLRPC.User user = fc2Var.wa;
                if (user != null) {
                    obtain.setText(jfc.r(user));
                    float f = fc2Var.t9;
                    int i11 = (int) f;
                    float f2 = fc2Var.u9;
                    rect.set(i11, (int) f2, (int) (f + fc2Var.r9), (int) (f2 + (fc2Var.h9 != null ? r4.getHeight() : 10)));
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
                sn9 b3 = b(iArr2, i);
                if (b3 != null) {
                    obtain.setText(b3.y(iArr2[0]));
                    b3.x(iArr2[0], rect);
                    rect.offset(fc2Var.o0, fc2Var.u0);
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
                    } else if (b3.Q(i12)) {
                        obtain.setClassName("android.widget.TextView");
                    } else {
                        obtain.setClassName("android.widget.ImageView");
                    }
                    obtain.setEnabled(true);
                    if (z7) {
                        obtain.setCheckable(true);
                        c = 0;
                        obtain.setChecked(b3.O(iArr2[0]));
                    } else {
                        c = 0;
                    }
                    boolean P = b3.P(iArr2[c]);
                    obtain.setClickable(P);
                    if (P) {
                        obtain.addAction(16);
                    }
                    z2 = true;
                }
                return null;
            }
            RectF rectF2 = this.c;
            if (i >= 3000) {
                CharSequence charSequence = fc2Var.Q5.z;
                if ((charSequence instanceof Spannable) && fc2Var.m3 != null) {
                    Spannable spannable = (Spannable) charSequence;
                    ClickableSpan a = a(i, false);
                    if (a != null) {
                        int[] Z1 = fc2.Z1(spannable, a);
                        obtain.setText(spannable.subSequence(Z1[0], Z1[1]).toString());
                        ArrayList arrayList11 = fc2Var.m3.e;
                        int size4 = arrayList11.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size4) {
                                z4 = true;
                                break;
                            }
                            Object obj = arrayList11.get(i13);
                            i13++;
                            x67 x67Var = (x67) obj;
                            int length = x67Var.e.getText().length();
                            int i14 = x67Var.n;
                            int[] iArr3 = iArr;
                            int i15 = Z1[0];
                            if (i14 <= i15) {
                                int i16 = length + i14;
                                int i17 = Z1[1];
                                if (i16 >= i17) {
                                    x67Var.e.getSelectionPath(i15 - i14, i17 - i14, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) x67Var.r(fc2Var.m3.e, fc2Var.vb));
                                    rect.offset(fc2Var.o0, fc2Var.u0);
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
                CharSequence charSequence2 = fc2Var.Q5.v;
                if (charSequence2 instanceof Spannable) {
                    Spannable spannable2 = (Spannable) charSequence2;
                    ClickableSpan a2 = a(i, false);
                    if (a2 != null) {
                        int[] Z12 = fc2.Z1(spannable2, a2);
                        obtain.setText(spannable2.subSequence(Z12[0], Z12[1]).toString());
                        ArrayList arrayList12 = fc2Var.Q5.B2;
                        int size5 = arrayList12.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size5) {
                                z3 = true;
                                break;
                            }
                            Object obj2 = arrayList12.get(i18);
                            i18++;
                            x67 x67Var2 = (x67) obj2;
                            int length2 = x67Var2.e.getText().length();
                            int i19 = x67Var2.n;
                            int i20 = Z12[0];
                            if (i19 <= i20) {
                                int i21 = length2 + i19;
                                arrayList2 = arrayList12;
                                int i22 = Z12[1];
                                if (i21 >= i22) {
                                    x67Var2.e.getSelectionPath(i20 - i19, i22 - i19, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) x67Var2.r(fc2Var.Q5.B2, fc2Var.vb));
                                    rect.offset(fc2Var.o0, fc2Var.u0);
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
                    wo0 wo0Var = (wo0) arrayList10.get(i23);
                    if (!wo0Var.b) {
                        obtain.setText(wo0Var.h.i());
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        obtain.setClickable(true);
                        obtain.addAction(16);
                        float f3 = wo0Var.c;
                        float f4 = fc2Var.K5;
                        int i24 = wo0Var.d;
                        rect.set((int) (f3 * f4), i24, (int) ((f3 + wo0Var.e) * f4), wo0Var.f + i24);
                        rect.offset(fc2Var.Q5.O3() ? (fc2Var.getMeasuredWidth() - fc2Var.getWidthForButtons()) - hl.M(10.0f) : fc2Var.N6 + hl.M(fc2Var.C6 ? 1.0f : 7.0f), fc2Var.e7);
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
                    ec2 ec2Var = (ec2) arrayList9.get(i25);
                    StringBuilder sb = new StringBuilder(ec2Var.p.getText());
                    if (fc2Var.W4) {
                        obtain.setSelected(ec2Var.i);
                        sb.append(", ");
                        sb.append(ec2Var.d);
                        sb.append("%");
                        TLRPC.Poll poll = fc2Var.j5;
                        if (poll != null && poll.quiz && (ec2Var.i || ec2Var.l)) {
                            sb.append(", ");
                            if (ec2Var.l) {
                                str2 = "AccDescrQuizCorrectAnswer";
                                i3 = 2131754791;
                            } else {
                                str2 = "AccDescrQuizIncorrectAnswer";
                                i3 = 2131754789;
                            }
                            sb.append(xd6.M0(i3, str2));
                        }
                    } else {
                        obtain.setClassName("android.widget.Button");
                    }
                    obtain.setText(sb);
                    obtain.setEnabled(true);
                    obtain.addAction(16);
                    int i26 = ec2Var.b + fc2Var.hb;
                    int M = fc2Var.b7 - hl.M(76.0f);
                    int i27 = ec2Var.a;
                    rect.set(i27, i26, M + i27, ec2Var.c + i26);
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
                obtain.setText(xd6.L0(2131754790));
                obtain.addAction(16);
                rect.set(fc2Var.o5 - hl.M(8.0f), fc2Var.p5 - hl.M(8.0f), hl.M(32.0f) + fc2Var.o5, hl.M(32.0f) + fc2Var.p5);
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
                StaticLayout staticLayout2 = fc2Var.r2;
                if (staticLayout2 != null) {
                    obtain.setText(staticLayout2.getText());
                }
                obtain.addAction(16);
                fc2Var.M2.round(rect);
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
                StaticLayout staticLayout3 = fc2Var.o2;
                if (staticLayout3 != null) {
                    obtain.setText(staticLayout3.getText());
                }
                obtain.addAction(16);
                fc2Var.v2.round(rect);
                gc2 gc2Var2 = fc2Var.w2;
                if (gc2Var2 != null && (arrayList = gc2Var2.g) != null && arrayList.size() > 1) {
                    bc2 bc2Var = (bc2) fc2Var.w2.g.get(0);
                    if (!bc2Var.e.isEmpty()) {
                        rect.set(rect.left, rect.top, rect.right, (int) (rect.bottom - bc2Var.e.height()));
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
                        if (fc2Var.I2(fc2Var.Q5)) {
                            obtain.setContentDescription(xd6.M0(2131754814, "AccDescrOpenChat"));
                        } else {
                            obtain.setContentDescription(xd6.M0(2131745179, "ShareFile"));
                        }
                        obtain.addAction(16);
                        int i29 = (int) fc2Var.d9;
                        rect.set(i29, (int) fc2Var.e9, hl.M(40.0f) + i29, hl.M(32.0f) + ((int) fc2Var.e9));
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
                        StringBuilder sb2 = new StringBuilder(xd6.M0(2131745982, "Reply"));
                        sb2.append(", ");
                        StaticLayout staticLayout4 = fc2Var.Q7;
                        if (staticLayout4 != null) {
                            sb2.append(staticLayout4.getText());
                            sb2.append(", ");
                        }
                        StaticLayout staticLayout5 = fc2Var.R7;
                        if (staticLayout5 != null) {
                            sb2.append(staticLayout5.getText());
                        }
                        obtain.setContentDescription(sb2.toString());
                        obtain.addAction(16);
                        int i30 = fc2Var.U7;
                        rect.set(i30, fc2Var.V7, Math.max(fc2Var.X7, fc2Var.Z7) + i30, fc2Var.V7 + ((int) fc2Var.W7));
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
                        float f5 = fc2Var.G9;
                        float[] fArr = fc2Var.J9;
                        int min = (int) Math.min(f5 - fArr[0], f5 - fArr[1]);
                        int i32 = fc2Var.H9;
                        rect.set(min, i32, fc2Var.E9 + min, fc2Var.I9 + i32);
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
                        int repliesCount = fc2Var.getRepliesCount();
                        a77 a77Var2 = fc2Var.Q5;
                        if (a77Var2 == null || a77Var2.O5() || fc2Var.Q5.G2()) {
                            S = (fc2Var.u6 || repliesCount <= 0) ? null : xd6.S(null, repliesCount);
                        } else if (fc2Var.u6) {
                            S = xd6.M0(2131743196, "ViewInChat");
                        } else {
                            S = repliesCount == 0 ? xd6.M0(2131748754, "LeaveAComment") : xd6.G(repliesCount, "CommentsCount", new Object[0]);
                        }
                        if (S != null) {
                            obtain.setText(S);
                        }
                        obtain.addAction(16);
                        rect.set(fc2Var.y7);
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
                        if (fc2Var.Q5.S4()) {
                            str = "AccActionCloseTranscription";
                            i2 = 2131754935;
                        } else {
                            str = "AccActionOpenTranscription";
                            i2 = 2131754927;
                        }
                        obtain.setText(xd6.M0(i2, str));
                        obtain.addAction(16);
                        if (fc2Var.J4 != null) {
                            rect.set((int) fc2Var.F1().b, (int) fc2Var.F1().c, (int) (fc2Var.F1().b + fc2Var.J4.G()), (int) (fc2Var.F1().c + fc2Var.J4.j()));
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
                    gc2 gc2Var3 = fc2Var.w2;
                    if (gc2Var3 == null || i33 >= gc2Var3.g.size()) {
                        break;
                    }
                    bc2 bc2Var2 = (bc2) fc2Var.w2.g.get(i33);
                    if (bc2Var2.a == b4) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        StaticLayout staticLayout6 = bc2Var2.d;
                        if (staticLayout6 != null) {
                            obtain.setText(staticLayout6.getText());
                        }
                        obtain.addAction(16);
                        bc2Var2.e.round(rect);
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
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(fc2Var);
        fc2Var.onInitializeAccessibilityNodeInfo(obtain2);
        a77 a77Var3 = fc2Var.Q5;
        if (a77Var3 != null && a77Var3.N3()) {
            a77 a77Var4 = fc2Var.Q5;
            if (!a77Var4.r1 && a77Var4.E4()) {
                z5 = true;
                a77 a77Var5 = fc2Var.Q5;
                boolean z8 = a77Var5 == null && a77Var5.R2();
                a77 a77Var6 = fc2Var.Q5;
                j = a77Var6 == null ? a77Var6.H0 : 0L;
                spannableStringBuilder = fc2Var.P2;
                if (spannableStringBuilder == null) {
                    staticLayoutArr = staticLayoutArr2;
                    if (fc2Var.Q2 == z5 && fc2Var.R2 == z8) {
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList10;
                        if (fc2Var.S2 == j) {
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
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, xd6.M0(2131754932, "AccActionMessageOptions")));
                            int iconForCurrentState = fc2Var.getIconForCurrentState();
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 0 ? iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? iconForCurrentState != 5 ? fc2Var.Q5.D == 16 ? xd6.M0(2131752606, "CallAgain") : null : xd6.M0(2131754929, "AccActionOpenFile") : xd6.M0(2131754937, "AccActionCancelDownload") : xd6.M0(2131754934, "AccActionDownload") : xd6.M0(2131754926, "AccActionPause") : xd6.M0(2131754925, "AccActionPlay")));
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, xd6.M0(2131754933, "AccActionEnterSelectionMode")));
                            if (fc2Var.getMiniIconForCurrentState() == 2) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_small_button, xd6.M0(2131754934, "AccActionDownload")));
                            }
                            if (!fc2Var.V8 || fc2Var.s8) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, xd6.M0(2131743973, "SummaryTitle")));
                            }
                            arrayList7 = fc2Var.Q5.B2;
                            if (arrayList7 != null) {
                                int size6 = arrayList7.size();
                                int i34 = 0;
                                while (true) {
                                    if (i34 >= size6) {
                                        break;
                                    }
                                    Object obj3 = arrayList7.get(i34);
                                    i34++;
                                    if (((x67) obj3).O) {
                                        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_copy_code, xd6.M0(2131751722, "CopyCode")));
                                        break;
                                    }
                                }
                            }
                            if ((!fc2Var.Q5.O4() || fc2Var.Q5.g4() || fc2Var.Q5.I3()) && MediaController.z().H(fc2Var.Q5)) {
                                fc2Var.F4.f(accessibilityNodeInfo2);
                            }
                            if (fc2Var.I4 && fc2Var.J4 != null) {
                                accessibilityNodeInfo2.addChild(fc2Var, 493);
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                                if (fc2Var.f6 && fc2Var.wa != null && !fc2Var.Q5.N3()) {
                                    accessibilityNodeInfo2.addChild(fc2Var, 5000);
                                }
                                CharSequence charSequence3 = fc2Var.Q5.v;
                                if (charSequence3 instanceof Spannable) {
                                    Spannable spannable3 = (Spannable) charSequence3;
                                    int i35 = 0;
                                    for (CharacterStyle characterStyle : (CharacterStyle[]) spannable3.getSpans(0, spannable3.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(fc2Var, i35 + 2000);
                                        i35++;
                                    }
                                }
                                CharSequence charSequence4 = fc2Var.Q5.z;
                                if ((charSequence4 instanceof Spannable) && fc2Var.m3 != null) {
                                    Spannable spannable4 = (Spannable) charSequence4;
                                    int i36 = 0;
                                    for (CharacterStyle characterStyle2 : (CharacterStyle[]) spannable4.getSpans(0, spannable4.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(fc2Var, i36 + 3000);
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
                                accessibilityNodeInfo2.addChild(fc2Var, i37 + 1000);
                                i37++;
                            }
                            if (fc2Var.r5 && fc2Var.o5 != -1 && fc2Var.Q5.S3()) {
                                accessibilityNodeInfo2.addChild(fc2Var, 495);
                            }
                            size2 = arrayList5.size();
                            int i38 = 0;
                            i8 = 0;
                            while (i8 < size2) {
                                Object obj5 = arrayList5.get(i8);
                                i8++;
                                accessibilityNodeInfo2.addChild(fc2Var, i38 + 500);
                                i38++;
                            }
                            if (fc2Var.u2 && !fc2Var.M2.isEmpty()) {
                                accessibilityNodeInfo2.addChild(fc2Var, 499);
                            }
                            gc2Var = fc2Var.w2;
                            if (gc2Var != null && gc2Var.b && (rectF = fc2Var.v2) != null && !rectF.isEmpty()) {
                                accessibilityNodeInfo2.addChild(fc2Var, 492);
                                arrayList8 = fc2Var.w2.g;
                                if (arrayList8 != null && arrayList8.size() > 1) {
                                    ArrayList arrayList13 = fc2Var.w2.g;
                                    size3 = arrayList13.size();
                                    i10 = 0;
                                    while (i10 < size3) {
                                        Object obj6 = arrayList13.get(i10);
                                        i10++;
                                        bc2 bc2Var3 = (bc2) obj6;
                                        if (fc2Var.w2.d && bc2Var3.a == 5 && !bc2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(fc2Var, 491);
                                        }
                                        if (fc2Var.w2.e && bc2Var3.a == 31 && !bc2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(fc2Var, 490);
                                        }
                                        if (fc2Var.w2.c && bc2Var3.a == 30 && !bc2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(fc2Var, 489);
                                        }
                                    }
                                }
                            }
                            if (fc2Var.n7 != null) {
                                accessibilityNodeInfo2.addChild(fc2Var, 496);
                            }
                            b2 = fc2Var.R8;
                            if (b2 != 1 || b2 == 2) {
                                accessibilityNodeInfo2.addChild(fc2Var, 498);
                            }
                            if (fc2Var.Q7 != null) {
                                accessibilityNodeInfo2.addChild(fc2Var, 497);
                            }
                            a77Var = fc2Var.Q5;
                            if (a77Var != null && (wo9Var2 = a77Var.y2) != null) {
                                int i39 = 0;
                                for (i9 = 0; i9 < wo9Var2.g.size(); i9++) {
                                    sn9 sn9Var = (sn9) wo9Var2.g.get(i9);
                                    if (sn9Var.T()) {
                                        int D = sn9Var.D() + (sn9Var.r == null ? 0 : 1);
                                        for (int i40 = 0; i40 < D; i40++) {
                                            accessibilityNodeInfo2.addChild(fc2Var, i39 + 6000 + i40);
                                        }
                                        i39 += D;
                                    }
                                }
                            }
                            if (staticLayoutArr[0] != null && staticLayoutArr[1] != null) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, xd6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                            }
                            if (fc2Var.k1 && fc2Var.getBackground() == null) {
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
                if (fc2Var.f6 || fc2Var.wa == null || fc2Var.Q5.N3()) {
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    j2 = j;
                } else {
                    spannableStringBuilder.append((CharSequence) jfc.r(fc2Var.wa));
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    spannableStringBuilder.setSpan(new mb2(this, fc2Var.wa), 0, spannableStringBuilder.length(), 33);
                    CharSequence adminAccessibilityText = fc2Var.getAdminAccessibilityText();
                    if (TextUtils.isEmpty(adminAccessibilityText)) {
                        j2 = j;
                    } else if (fc2Var.l9) {
                        j2 = j;
                        spannableStringBuilder.append(' ').append((CharSequence) xd6.Z(fc2Var.j9 ? 2131754722 : 2131754721, adminAccessibilityText));
                    } else {
                        j2 = j;
                        spannableStringBuilder.append((CharSequence) ", ").append(adminAccessibilityText);
                    }
                    spannableStringBuilder.append('\n');
                }
                if (fc2Var.F9) {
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
                document = fc2Var.N1;
                if (document != null && fc2Var.M1 == 1) {
                    t = zc4.t(document);
                    if (t.indexOf(46) != -1) {
                        spannableStringBuilder.append((CharSequence) xd6.Z(2131754885, t.substring(t.lastIndexOf(46) + 1).toUpperCase(Locale.ROOT)));
                    }
                }
                wo9Var = fc2Var.Q5.y2;
                if (wo9Var == null && !wo9Var.g.isEmpty()) {
                    ArrayList arrayList14 = fc2Var.Q5.y2.g;
                    int size7 = arrayList14.size();
                    int i42 = 0;
                    while (i42 < size7) {
                        Object obj7 = arrayList14.get(i42);
                        i42++;
                        sn9 sn9Var2 = (sn9) obj7;
                        if (sn9Var2.T()) {
                            int length3 = spannableStringBuilder.length();
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            sn9Var2.m(spannableStringBuilder2);
                            ArrayList arrayList15 = arrayList14;
                            CharSequence z9 = sn9Var2.z();
                            int i43 = size7;
                            CharSequence text = (!sn9Var2.x || (staticLayout = sn9Var2.d) == null) ? null : staticLayout.getText();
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
                            size7 = i43;
                        }
                    }
                } else if (!TextUtils.isEmpty(fc2Var.Q5.v)) {
                    CharSequence charSequence5 = fc2Var.Q5.v;
                    if (charSequence5 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence5;
                        tk2[] tk2VarArr = (tk2[]) spanned.getSpans(0, spanned.length(), tk2.class);
                        if (tk2VarArr != null && tk2VarArr.length > 0) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence5);
                            Arrays.sort(tk2VarArr, new lb2(spanned, (byte) 0));
                            int length4 = tk2VarArr.length;
                            int i44 = 0;
                            while (i44 < length4) {
                                tk2 tk2Var = tk2VarArr[i44];
                                int i45 = length4;
                                int spanStart = spanned.getSpanStart(tk2Var);
                                Spanned spanned2 = spanned;
                                if (spanStart >= 0) {
                                    spannableStringBuilder3.insert(spanStart, (CharSequence) (((Object) (TextUtils.isEmpty(tk2Var.a) ? xd6.L0(2131754893) : xd6.Z(2131754892, x67.b(tk2Var.a)))) + ". "));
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
                if (fc2Var.N1 != null && (((b = fc2Var.M1) == 1 || b == 2 || b == 4) && fc2Var.O3 == 1 && fc2Var.A3 != null)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (fc2Var.Q5.n4()) {
                        str4 = "AccDescrDownloadProgress";
                        i6 = 2131754884;
                    } else {
                        str4 = "AccDescrUploadProgress";
                        i6 = 2131754737;
                    }
                    spannableStringBuilder.append((CharSequence) xd6.Y(i6, str4, hl.j0(fc2Var.Q5.H0, false, false), hl.j0(fc2Var.A1, false, false)));
                }
                if (!fc2Var.Q5.I3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) xd6.Y(2131754827, "AccDescrMusicInfo", fc2Var.Q5.w1(true), fc2Var.Q5.y1(true)));
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) xd6.z((int) fc2Var.Q5.L0()));
                } else if (fc2Var.Q5.O4() || fc2Var.Lb) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) xd6.z((int) fc2Var.Q5.L0()));
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (fc2Var.Q5.R2()) {
                        spannableStringBuilder.append((CharSequence) xd6.M0(2131754833, "AccDescrMsgNotPlayed"));
                    } else {
                        spannableStringBuilder.append((CharSequence) xd6.M0(2131754832, "AccDescrMsgPlayed"));
                    }
                }
                if (fc2Var.j5 != null) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) fc2Var.j5.question.text);
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (fc2Var.X4) {
                        M0 = xd6.M0(2131750647, "FinalResults");
                    } else {
                        TLRPC.Poll poll2 = fc2Var.j5;
                        boolean z10 = poll2.quiz;
                        boolean z11 = poll2.public_voters;
                        M0 = z10 ? z11 ? xd6.M0(2131746164, "QuizPoll") : xd6.M0(2131754233, "AnonymousQuizPoll") : z11 ? xd6.M0(2131746307, "PublicPoll") : xd6.M0(2131754234, "AnonymousPoll");
                    }
                    spannableStringBuilder.append((CharSequence) M0);
                }
                if (fc2Var.N1 != null) {
                    if (fc2Var.M1 == 4) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) xd6.z((int) fc2Var.Q5.L0()));
                    }
                    if (fc2Var.O3 == 0 || fc2Var.M1 == 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) hl.j0(fc2Var.N1.size, false, false));
                    }
                }
                if (!fc2Var.Q5.S4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(fc2Var.Q5.i2());
                } else if (a77.n1(fc2Var.Q5.k) != null && !TextUtils.isEmpty(fc2Var.Q5.z)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(fc2Var.Q5.z);
                }
                if (fc2Var.Q5.N3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) xd6.Y(2131754784, "AccDescrReceivedDate", xd6.M0(2131743757, "TodayAt") + " " + ((Object) fc2Var.R9)));
                } else if (fc2Var.Q5.p4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (fc2Var.Q5.r1) {
                        spannableStringBuilder.append((CharSequence) xd6.Y(2131754776, "AccDescrScheduledDate", fc2Var.R9));
                    } else {
                        spannableStringBuilder.append((CharSequence) xd6.Y(2131754760, "AccDescrSentDate", xd6.M0(2131743757, "TodayAt") + " " + ((Object) fc2Var.R9)));
                        spannableStringBuilder.append((CharSequence) ", ");
                        if (fc2Var.Q5.E4()) {
                            str3 = "AccDescrMsgUnread";
                            i5 = 2131754828;
                        } else {
                            str3 = "AccDescrMsgRead";
                            i5 = 2131754831;
                        }
                        spannableStringBuilder.append((CharSequence) xd6.M0(i5, str3));
                    }
                } else if (fc2Var.Q5.n4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) xd6.M0(2131754830, "AccDescrMsgSending"));
                    RadialProgress2 radialProgress2 = fc2Var.Q0;
                    float f6 = (radialProgress2.c ? radialProgress2.j : radialProgress2.i).w;
                    if (f6 > 0.0f) {
                        spannableStringBuilder.append((CharSequence) Integer.toString(Math.round(f6 * 100.0f))).append((CharSequence) "%");
                    }
                } else if (fc2Var.Q5.m4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) xd6.M0(2131754829, "AccDescrMsgSendingError"));
                }
                if (fc2Var.getRepliesCount() > 0 && !fc2Var.x7) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) xd6.G(fc2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
                }
                tL_messageReactions = fc2Var.Q5.k.reactions;
                if (tL_messageReactions != null && (arrayList6 = tL_messageReactions.results) != null) {
                    String str5 = "";
                    if (arrayList6.size() != 1) {
                        TLRPC.ReactionCount reactionCount = fc2Var.Q5.k.reactions.results.get(0);
                        TLRPC.Reaction reaction = reactionCount.reaction;
                        String str6 = reaction instanceof TLRPC.TL_reactionEmoji ? ((TLRPC.TL_reactionEmoji) reaction).emoticon : "";
                        int i46 = reactionCount.count;
                        if (i46 == 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            ArrayList<TLRPC.MessagePeerReaction> arrayList16 = fc2Var.Q5.k.reactions.recent_reactions;
                            if (arrayList16 == null || arrayList16.size() != 1 || (messagePeerReaction = fc2Var.Q5.k.reactions.recent_reactions.get(0)) == null) {
                                z6 = false;
                            } else {
                                TLRPC.User X1 = ef7.s1(fc2Var.a6).X1(Long.valueOf(a77.B1(messagePeerReaction.peer_id)));
                                z6 = jfc.D(X1);
                                if (X1 != null) {
                                    str5 = jfc.j(X1);
                                }
                            }
                            if (z6) {
                                spannableStringBuilder.append((CharSequence) xd6.Y(2131754720, "AccDescrYouReactedWith", str6));
                            } else {
                                spannableStringBuilder.append((CharSequence) xd6.Y(2131754786, "AccDescrReactedWith", str5, str6));
                            }
                        } else if (i46 > 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            spannableStringBuilder.append((CharSequence) xd6.G(reactionCount.count, "AccDescrNumberOfPeopleReactions", str6));
                        }
                    } else {
                        spannableStringBuilder.append((CharSequence) xd6.M0(2131746106, "Reactions")).append((CharSequence) ": ");
                        int size8 = fc2Var.Q5.k.reactions.results.size();
                        int i47 = 0;
                        while (i47 < size8) {
                            TLRPC.ReactionCount reactionCount2 = fc2Var.Q5.k.reactions.results.get(i47);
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
                if ((fc2Var.Q5.k.flags & 1024) == 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i4 = 0;
                    spannableStringBuilder.append((CharSequence) xd6.G(fc2Var.Q5.k.views, "AccDescrNumberOfViews", new Object[0]));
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
                fc2Var.P2 = spannableStringBuilder;
                fc2Var.Q2 = z5;
                fc2Var.R2 = z8;
                fc2Var.S2 = j2;
                if (Build.VERSION.SDK_INT < 24) {
                }
                accessibilityNodeInfo2.setEnabled(true);
                collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, xd6.M0(2131754932, "AccActionMessageOptions")));
                int iconForCurrentState2 = fc2Var.getIconForCurrentState();
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState2 != 0 ? iconForCurrentState2 != 1 ? iconForCurrentState2 != 2 ? iconForCurrentState2 != 3 ? iconForCurrentState2 != 5 ? fc2Var.Q5.D == 16 ? xd6.M0(2131752606, "CallAgain") : null : xd6.M0(2131754929, "AccActionOpenFile") : xd6.M0(2131754937, "AccActionCancelDownload") : xd6.M0(2131754934, "AccActionDownload") : xd6.M0(2131754926, "AccActionPause") : xd6.M0(2131754925, "AccActionPlay")));
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, xd6.M0(2131754933, "AccActionEnterSelectionMode")));
                if (fc2Var.getMiniIconForCurrentState() == 2) {
                }
                if (!fc2Var.V8) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, xd6.M0(2131743973, "SummaryTitle")));
                arrayList7 = fc2Var.Q5.B2;
                if (arrayList7 != null) {
                }
                if (!fc2Var.Q5.O4()) {
                }
                fc2Var.F4.f(accessibilityNodeInfo2);
                if (fc2Var.I4) {
                    accessibilityNodeInfo2.addChild(fc2Var, 493);
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                size = arrayList3.size();
                int i372 = 0;
                i7 = 0;
                while (i7 < size) {
                }
                if (fc2Var.r5) {
                    accessibilityNodeInfo2.addChild(fc2Var, 495);
                }
                size2 = arrayList5.size();
                int i382 = 0;
                i8 = 0;
                while (i8 < size2) {
                }
                if (fc2Var.u2) {
                    accessibilityNodeInfo2.addChild(fc2Var, 499);
                }
                gc2Var = fc2Var.w2;
                if (gc2Var != null) {
                    accessibilityNodeInfo2.addChild(fc2Var, 492);
                    arrayList8 = fc2Var.w2.g;
                    if (arrayList8 != null) {
                        ArrayList arrayList132 = fc2Var.w2.g;
                        size3 = arrayList132.size();
                        i10 = 0;
                        while (i10 < size3) {
                        }
                    }
                }
                if (fc2Var.n7 != null) {
                }
                b2 = fc2Var.R8;
                if (b2 != 1) {
                }
                accessibilityNodeInfo2.addChild(fc2Var, 498);
                if (fc2Var.Q7 != null) {
                }
                a77Var = fc2Var.Q5;
                if (a77Var != null) {
                    int i392 = 0;
                    while (i9 < wo9Var2.g.size()) {
                    }
                }
                if (staticLayoutArr[0] != null) {
                    accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, xd6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                }
                if (fc2Var.k1) {
                }
                accessibilityNodeInfo2.setSelected(true);
                return accessibilityNodeInfo2;
            }
        }
        z5 = false;
        a77 a77Var52 = fc2Var.Q5;
        if (a77Var52 == null) {
        }
        a77 a77Var62 = fc2Var.Q5;
        if (a77Var62 == null) {
        }
        spannableStringBuilder = fc2Var.P2;
        if (spannableStringBuilder == null) {
        }
        spannableStringBuilder = new SpannableStringBuilder();
        if (fc2Var.f6) {
        }
        accessibilityNodeInfo = obtain2;
        arrayList5 = arrayList4;
        j2 = j;
        if (fc2Var.F9) {
        }
        document = fc2Var.N1;
        if (document != null) {
            t = zc4.t(document);
            if (t.indexOf(46) != -1) {
            }
        }
        wo9Var = fc2Var.Q5.y2;
        if (wo9Var == null) {
        }
        if (!TextUtils.isEmpty(fc2Var.Q5.v)) {
        }
        if (fc2Var.N1 != null) {
            spannableStringBuilder.append((CharSequence) "\n");
            if (fc2Var.Q5.n4()) {
            }
            spannableStringBuilder.append((CharSequence) xd6.Y(i6, str4, hl.j0(fc2Var.Q5.H0, false, false), hl.j0(fc2Var.A1, false, false)));
        }
        if (!fc2Var.Q5.I3()) {
        }
        if (fc2Var.j5 != null) {
        }
        if (fc2Var.N1 != null) {
        }
        if (!fc2Var.Q5.S4()) {
        }
        if (fc2Var.Q5.N3()) {
        }
        if (fc2Var.getRepliesCount() > 0) {
            spannableStringBuilder.append((CharSequence) "\n");
            spannableStringBuilder.append((CharSequence) xd6.G(fc2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
        }
        tL_messageReactions = fc2Var.Q5.k.reactions;
        if (tL_messageReactions != null) {
            String str52 = "";
            if (arrayList6.size() != 1) {
            }
        }
        if ((fc2Var.Q5.k.flags & 1024) == 0) {
        }
        spannableStringBuilder.append((CharSequence) "\n");
        while (r6 < r5) {
        }
        fc2Var.P2 = spannableStringBuilder;
        fc2Var.Q2 = z5;
        fc2Var.R2 = z8;
        fc2Var.S2 = j2;
        if (Build.VERSION.SDK_INT < 24) {
        }
        accessibilityNodeInfo2.setEnabled(true);
        collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
        if (collectionItemInfo != null) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, xd6.M0(2131754932, "AccActionMessageOptions")));
        int iconForCurrentState22 = fc2Var.getIconForCurrentState();
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState22 != 0 ? iconForCurrentState22 != 1 ? iconForCurrentState22 != 2 ? iconForCurrentState22 != 3 ? iconForCurrentState22 != 5 ? fc2Var.Q5.D == 16 ? xd6.M0(2131752606, "CallAgain") : null : xd6.M0(2131754929, "AccActionOpenFile") : xd6.M0(2131754937, "AccActionCancelDownload") : xd6.M0(2131754934, "AccActionDownload") : xd6.M0(2131754926, "AccActionPause") : xd6.M0(2131754925, "AccActionPlay")));
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, xd6.M0(2131754933, "AccActionEnterSelectionMode")));
        if (fc2Var.getMiniIconForCurrentState() == 2) {
        }
        if (!fc2Var.V8) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, xd6.M0(2131743973, "SummaryTitle")));
        arrayList7 = fc2Var.Q5.B2;
        if (arrayList7 != null) {
        }
        if (!fc2Var.Q5.O4()) {
        }
        fc2Var.F4.f(accessibilityNodeInfo2);
        if (fc2Var.I4) {
        }
        if (Build.VERSION.SDK_INT < 24) {
        }
        size = arrayList3.size();
        int i3722 = 0;
        i7 = 0;
        while (i7 < size) {
        }
        if (fc2Var.r5) {
        }
        size2 = arrayList5.size();
        int i3822 = 0;
        i8 = 0;
        while (i8 < size2) {
        }
        if (fc2Var.u2) {
        }
        gc2Var = fc2Var.w2;
        if (gc2Var != null) {
        }
        if (fc2Var.n7 != null) {
        }
        b2 = fc2Var.R8;
        if (b2 != 1) {
        }
        accessibilityNodeInfo2.addChild(fc2Var, 498);
        if (fc2Var.Q7 != null) {
        }
        a77Var = fc2Var.Q5;
        if (a77Var != null) {
        }
        if (staticLayoutArr[0] != null) {
        }
        if (fc2Var.k1) {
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
        zb2 zb2Var;
        ob2 ob2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        boolean V;
        CharSequence E;
        fc2 fc2Var = this.a;
        if (i == -1) {
            fc2Var.performAccessibilityAction(i2, bundle);
            return true;
        }
        if (i2 == 64) {
            fc2Var.l3(i, 32768, null);
            return true;
        }
        if (i2 == 16) {
            if (i == 5000) {
                zb2 zb2Var2 = fc2Var.fb;
                if (zb2Var2 != null) {
                    zb2Var2.W(fc2Var, fc2Var.wa, 0.0f, 0.0f);
                    return true;
                }
            } else if (i >= 6000) {
                int[] iArr = {0};
                sn9 b = b(iArr, i);
                if (b != null) {
                    int i3 = iArr[0];
                    CheckBoxBase checkBoxBase = b.r;
                    if (checkBoxBase == null || i3 != 0) {
                        V = b.V(i3 - (checkBoxBase == null ? 0 : 1), fc2Var);
                    } else if (b.p()) {
                        b.f0();
                        V = true;
                    } else {
                        V = false;
                    }
                    if (V) {
                        fc2Var.l3(i, 1, null);
                        int i4 = iArr[0];
                        if (b.r == null || i4 != 0) {
                            E = b.E();
                        } else {
                            E = xd6.M0(b.H() ? 2131754898 : 2131754825, null);
                        }
                        hl.h2(E);
                        return true;
                    }
                }
            } else if (i >= 3000) {
                ClickableSpan a = a(i, true);
                if (a != null) {
                    fc2Var.fb.L(fc2Var, a, false);
                    fc2Var.l3(i, 1, null);
                    return true;
                }
            } else {
                if (i < 2000) {
                    if (i >= 1000) {
                        int i5 = i - 1000;
                        if (i5 < fc2Var.I5.size()) {
                            wo0 wo0Var = (wo0) fc2Var.I5.get(i5);
                            zb2 zb2Var3 = fc2Var.fb;
                            if (zb2Var3 != null && !wo0Var.m) {
                                iq0 iq0Var = wo0Var.j;
                                if (iq0Var != null) {
                                    zb2Var3.y1(fc2Var, iq0Var);
                                } else {
                                    TL_keyboard.KeyboardInlineButton keyboardInlineButton = wo0Var.i;
                                    if (keyboardInlineButton != null) {
                                        zb2Var3.I0(fc2Var, keyboardInlineButton);
                                    }
                                }
                            }
                            fc2Var.l3(i, 1, null);
                            return true;
                        }
                    } else if (i >= 500) {
                        int i6 = i - 500;
                        if (i6 < fc2Var.Q4.size()) {
                            ec2 ec2Var = (ec2) fc2Var.Q4.get(i6);
                            if (fc2Var.fb != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(ec2Var.s);
                                fc2Var.fb.c1(fc2Var, arrayList, -1, 0, 0);
                            }
                            fc2Var.l3(i, 1, null);
                            return true;
                        }
                    } else {
                        if (i == 495) {
                            fc2Var.G0();
                            return true;
                        }
                        if (i == 499) {
                            zb2 zb2Var4 = fc2Var.fb;
                            if (zb2Var4 != null) {
                                zb2Var4.q1(fc2Var, fc2Var.y2);
                                return true;
                            }
                        } else if (i == 492) {
                            zb2 zb2Var5 = fc2Var.fb;
                            if (zb2Var5 != null) {
                                zb2Var5.q1(fc2Var, 5);
                                return true;
                            }
                        } else if (i == 491) {
                            zb2 zb2Var6 = fc2Var.fb;
                            if (zb2Var6 != null) {
                                zb2Var6.q1(fc2Var, 5);
                                return true;
                            }
                        } else if (i == 490) {
                            zb2 zb2Var7 = fc2Var.fb;
                            if (zb2Var7 != null) {
                                zb2Var7.q1(fc2Var, 31);
                                return true;
                            }
                        } else if (i == 489) {
                            zb2 zb2Var8 = fc2Var.fb;
                            if (zb2Var8 != null) {
                                zb2Var8.q1(fc2Var, 30);
                                return true;
                            }
                        } else if (i == 498) {
                            zb2 zb2Var9 = fc2Var.fb;
                            if (zb2Var9 != null) {
                                zb2Var9.a1(fc2Var);
                                return true;
                            }
                        } else if (i == 497) {
                            if (fc2Var.fb != null) {
                                if (fc2Var.o6 && !fc2Var.m6) {
                                    TLRPC.MessageReplyHeader messageReplyHeader2 = fc2Var.Q5.k.reply_to;
                                }
                                if (fc2Var.Q5.B2() || fc2Var.M7 || ((message = fc2Var.Q5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null)) {
                                    fc2Var.fb.H(fc2Var, fc2Var.Q5.N1(), 0.0f, 0.0f, false);
                                    return true;
                                }
                            }
                        } else if (i == 494) {
                            zb2 zb2Var10 = fc2Var.fb;
                            if (zb2Var10 != null) {
                                TLRPC.Chat chat = fc2Var.Ha;
                                if (chat != null) {
                                    zb2Var10.T1(fc2Var, chat, fc2Var.Q5.k.fwd_from.channel_post, fc2Var.h1, fc2Var.i1, false);
                                    return true;
                                }
                                TLRPC.User user = fc2Var.Fa;
                                if (user != null) {
                                    zb2Var10.W(fc2Var, user, fc2Var.h1, fc2Var.i1);
                                    return true;
                                }
                                if (fc2Var.Ia != null) {
                                    zb2Var10.N0(fc2Var);
                                    return true;
                                }
                            }
                        } else if (i == 496) {
                            zb2 zb2Var11 = fc2Var.fb;
                            if (zb2Var11 != null) {
                                if (fc2Var.u6) {
                                    zb2Var11.a1(fc2Var);
                                    return true;
                                }
                                zb2Var11.C0(fc2Var);
                                return true;
                            }
                        } else if (i == 493 && (ob2Var = fc2Var.J4) != null) {
                            ob2Var.t();
                            return true;
                        }
                    }
                    return false;
                }
                ClickableSpan a2 = a(i, false);
                if (a2 != null) {
                    fc2Var.fb.L(fc2Var, a2, false);
                    fc2Var.l3(i, 1, null);
                    return true;
                }
            }
        } else if (i2 == 32) {
            ClickableSpan a3 = a(i, i >= 3000);
            if (a3 != null && (zb2Var = fc2Var.fb) != null) {
                zb2Var.L(fc2Var, a3, true);
                fc2Var.l3(i, 2, null);
            }
        }
        return true;
    }
}
