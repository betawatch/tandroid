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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fd2 extends AccessibilityNodeProvider {
    public final yd2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public fd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i == 5000) {
            return null;
        }
        yd2 yd2Var = this.a;
        if (z) {
            int i2 = i - 3000;
            CharSequence charSequence = yd2Var.T5.z;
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
        CharSequence charSequence2 = yd2Var.T5.v;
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

    public final bt9 b(int[] iArr, int i) {
        gu9 gu9Var;
        db7 db7Var = this.a.T5;
        if (db7Var == null || (gu9Var = db7Var.y2) == null) {
            return null;
        }
        ArrayList arrayList = gu9Var.g;
        int i2 = i - 6000;
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            bt9 bt9Var = (bt9) arrayList.get(i4);
            if (bt9Var.T()) {
                int D = bt9Var.D() + (bt9Var.r == null ? 0 : 1) + i3;
                if (i2 < D) {
                    iArr[0] = i2 - i3;
                    return bt9Var;
                }
                i3 = D;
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
        TLRPC.Document document;
        gu9 gu9Var;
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
        zd2 zd2Var;
        byte b2;
        db7 db7Var;
        gu9 gu9Var2;
        int i9;
        RectF rectF;
        ArrayList arrayList8;
        int size3;
        int i10;
        int[] iArr = {0, 0};
        yd2 yd2Var = this.a;
        yd2Var.getLocationOnScreen(iArr);
        ArrayList arrayList9 = yd2Var.T4;
        ArrayList arrayList10 = yd2Var.L5;
        StaticLayout[] staticLayoutArr2 = yd2Var.I9;
        SparseArray sparseArray = yd2Var.Pb;
        if (i != -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setSource(yd2Var, i);
            obtain.setParent(yd2Var);
            obtain.setPackageName(yd2Var.getContext().getPackageName());
            Rect rect = this.d;
            if (i == 5000) {
                TLRPC.User user = yd2Var.Ba;
                if (user != null) {
                    obtain.setText(wlc.r(user));
                    float f = yd2Var.y9;
                    int i11 = (int) f;
                    float f2 = yd2Var.z9;
                    rect.set(i11, (int) f2, (int) (f + yd2Var.w9), (int) (f2 + (yd2Var.m9 != null ? r4.getHeight() : 10)));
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
                bt9 b3 = b(iArr2, i);
                if (b3 != null) {
                    obtain.setText(b3.y(iArr2[0]));
                    b3.x(iArr2[0], rect);
                    rect.offset(yd2Var.o0, yd2Var.u0);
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
                        obtain.setChecked(b3.N(iArr2[0]));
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
                CharSequence charSequence = yd2Var.T5.z;
                if ((charSequence instanceof Spannable) && yd2Var.p3 != null) {
                    Spannable spannable = (Spannable) charSequence;
                    ClickableSpan a = a(i, false);
                    if (a != null) {
                        int[] Y1 = yd2.Y1(spannable, a);
                        obtain.setText(spannable.subSequence(Y1[0], Y1[1]).toString());
                        ArrayList arrayList11 = yd2Var.p3.f;
                        int size4 = arrayList11.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size4) {
                                z4 = true;
                                break;
                            }
                            Object obj = arrayList11.get(i13);
                            i13++;
                            ab7 ab7Var = (ab7) obj;
                            int length = ab7Var.e.getText().length();
                            int i14 = ab7Var.n;
                            int[] iArr3 = iArr;
                            int i15 = Y1[0];
                            if (i14 <= i15) {
                                int i16 = length + i14;
                                int i17 = Y1[1];
                                if (i16 >= i17) {
                                    ab7Var.e.getSelectionPath(i15 - i14, i17 - i14, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) ab7Var.r(yd2Var.p3.f, yd2Var.Ab));
                                    rect.offset(yd2Var.o0, yd2Var.u0);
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
                CharSequence charSequence2 = yd2Var.T5.v;
                if (charSequence2 instanceof Spannable) {
                    Spannable spannable2 = (Spannable) charSequence2;
                    ClickableSpan a2 = a(i, false);
                    if (a2 != null) {
                        int[] Y12 = yd2.Y1(spannable2, a2);
                        obtain.setText(spannable2.subSequence(Y12[0], Y12[1]).toString());
                        ArrayList arrayList12 = yd2Var.T5.B2;
                        int size5 = arrayList12.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size5) {
                                z3 = true;
                                break;
                            }
                            Object obj2 = arrayList12.get(i18);
                            i18++;
                            ab7 ab7Var2 = (ab7) obj2;
                            int length2 = ab7Var2.e.getText().length();
                            int i19 = ab7Var2.n;
                            int i20 = Y12[0];
                            if (i19 <= i20) {
                                int i21 = length2 + i19;
                                arrayList2 = arrayList12;
                                int i22 = Y12[1];
                                if (i21 >= i22) {
                                    ab7Var2.e.getSelectionPath(i20 - i19, i22 - i19, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) ab7Var2.r(yd2Var.T5.B2, yd2Var.Ab));
                                    rect.offset(yd2Var.o0, yd2Var.u0);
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
                    fq0 fq0Var = (fq0) arrayList10.get(i24);
                    if (!fq0Var.b) {
                        obtain.setText(fq0Var.h.i());
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        obtain.setClickable(true);
                        obtain.addAction(16);
                        float f3 = fq0Var.c;
                        float f4 = yd2Var.N5;
                        int i25 = fq0Var.d;
                        rect.set((int) (f3 * f4), i25, (int) ((f3 + fq0Var.e) * f4), fq0Var.f + i25);
                        rect.offset(yd2Var.T5.Q3() ? (yd2Var.getMeasuredWidth() - yd2Var.getWidthForButtons()) - bm.M(10.0f) : yd2Var.S6 + bm.M(yd2Var.F6 ? 1.0f : 7.0f), yd2Var.j7);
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
                    xd2 xd2Var = (xd2) arrayList9.get(i26);
                    StringBuilder sb = new StringBuilder(xd2Var.p.getText());
                    if (yd2Var.Z4) {
                        obtain.setSelected(xd2Var.i);
                        sb.append(", ");
                        sb.append(xd2Var.d);
                        sb.append("%");
                        TLRPC.Poll poll = yd2Var.m5;
                        if (poll != null && poll.quiz && (xd2Var.i || xd2Var.l)) {
                            sb.append(", ");
                            if (xd2Var.l) {
                                str2 = "AccDescrQuizCorrectAnswer";
                                i3 = 2131754791;
                            } else {
                                str2 = "AccDescrQuizIncorrectAnswer";
                                i3 = 2131754789;
                            }
                            sb.append(ki6.M0(i3, str2));
                        }
                    } else {
                        obtain.setClassName("android.widget.Button");
                    }
                    obtain.setText(sb);
                    obtain.setEnabled(true);
                    obtain.addAction(16);
                    int i27 = xd2Var.b + yd2Var.mb;
                    int M = yd2Var.g7 - bm.M(76.0f);
                    int i28 = xd2Var.a;
                    rect.set(i28, i27, M + i28, xd2Var.c + i27);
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
                obtain.setText(ki6.L0(2131754790));
                obtain.addAction(16);
                rect.set(yd2Var.r5 - bm.M(8.0f), yd2Var.s5 - bm.M(8.0f), bm.M(32.0f) + yd2Var.r5, bm.M(32.0f) + yd2Var.s5);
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
                StaticLayout staticLayout2 = yd2Var.r2;
                if (staticLayout2 != null) {
                    obtain.setText(staticLayout2.getText());
                }
                obtain.addAction(16);
                yd2Var.M2.round(rect);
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
                StaticLayout staticLayout3 = yd2Var.o2;
                if (staticLayout3 != null) {
                    obtain.setText(staticLayout3.getText());
                }
                obtain.addAction(16);
                yd2Var.v2.round(rect);
                zd2 zd2Var2 = yd2Var.w2;
                if (zd2Var2 != null && (arrayList = zd2Var2.g) != null && arrayList.size() > 1) {
                    ud2 ud2Var = (ud2) yd2Var.w2.g.get(0);
                    if (!ud2Var.e.isEmpty()) {
                        rect.set(rect.left, rect.top, rect.right, (int) (rect.bottom - ud2Var.e.height()));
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
                        if (yd2Var.J2(yd2Var.T5)) {
                            obtain.setContentDescription(ki6.M0(2131754814, "AccDescrOpenChat"));
                        } else {
                            obtain.setContentDescription(ki6.M0(2131745093, "ShareFile"));
                        }
                        obtain.addAction(16);
                        int i30 = (int) yd2Var.i9;
                        rect.set(i30, (int) yd2Var.j9, bm.M(40.0f) + i30, bm.M(32.0f) + ((int) yd2Var.j9));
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
                        StringBuilder sb2 = new StringBuilder(ki6.M0(2131745903, "Reply"));
                        sb2.append(", ");
                        StaticLayout staticLayout4 = yd2Var.V7;
                        if (staticLayout4 != null) {
                            sb2.append(staticLayout4.getText());
                            sb2.append(", ");
                        }
                        StaticLayout staticLayout5 = yd2Var.W7;
                        if (staticLayout5 != null) {
                            sb2.append(staticLayout5.getText());
                        }
                        obtain.setContentDescription(sb2.toString());
                        obtain.addAction(16);
                        int i31 = yd2Var.Z7;
                        rect.set(i31, yd2Var.a8, Math.max(yd2Var.c8, yd2Var.e8) + i31, yd2Var.a8 + ((int) yd2Var.b8));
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
                        float f5 = yd2Var.L9;
                        float[] fArr = yd2Var.O9;
                        int min = (int) Math.min(f5 - fArr[0], f5 - fArr[1]);
                        int i33 = yd2Var.M9;
                        rect.set(min, i33, yd2Var.J9 + min, yd2Var.N9 + i33);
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
                        int repliesCount = yd2Var.getRepliesCount();
                        db7 db7Var2 = yd2Var.T5;
                        if (db7Var2 == null || db7Var2.T5() || yd2Var.T5.I2()) {
                            S = (yd2Var.x6 || repliesCount <= 0) ? null : ki6.S(null, repliesCount);
                        } else if (yd2Var.x6) {
                            S = ki6.M0(2131743107, "ViewInChat");
                        } else {
                            S = repliesCount == 0 ? ki6.M0(2131748726, "LeaveAComment") : ki6.G(repliesCount, "CommentsCount", new Object[0]);
                        }
                        if (S != null) {
                            obtain.setText(S);
                        }
                        obtain.addAction(16);
                        rect.set(yd2Var.D7);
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
                        if (yd2Var.T5.V4()) {
                            str = "AccActionCloseTranscription";
                            i2 = 2131754935;
                        } else {
                            str = "AccActionOpenTranscription";
                            i2 = 2131754927;
                        }
                        obtain.setText(ki6.M0(i2, str));
                        obtain.addAction(16);
                        if (yd2Var.M4 != null) {
                            rect.set((int) yd2Var.D1().b, (int) yd2Var.D1().c, (int) (yd2Var.D1().b + yd2Var.M4.G()), (int) (yd2Var.D1().c + yd2Var.M4.j()));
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
                    zd2 zd2Var3 = yd2Var.w2;
                    if (zd2Var3 == null || i34 >= zd2Var3.g.size()) {
                        break;
                    }
                    ud2 ud2Var2 = (ud2) yd2Var.w2.g.get(i34);
                    if (ud2Var2.a == b4) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        StaticLayout staticLayout6 = ud2Var2.d;
                        if (staticLayout6 != null) {
                            obtain.setText(staticLayout6.getText());
                        }
                        obtain.addAction(16);
                        ud2Var2.e.round(rect);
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
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(yd2Var);
        yd2Var.onInitializeAccessibilityNodeInfo(obtain2);
        db7 db7Var3 = yd2Var.T5;
        if (db7Var3 != null && db7Var3.P3()) {
            db7 db7Var4 = yd2Var.T5;
            if (!db7Var4.r1 && db7Var4.H4()) {
                z5 = true;
                db7 db7Var5 = yd2Var.T5;
                boolean z8 = db7Var5 == null && db7Var5.T2();
                db7 db7Var6 = yd2Var.T5;
                j = db7Var6 == null ? db7Var6.H0 : 0L;
                spannableStringBuilder = yd2Var.P2;
                if (spannableStringBuilder == null) {
                    staticLayoutArr = staticLayoutArr2;
                    if (yd2Var.Q2 == z5 && yd2Var.R2 == z8) {
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList10;
                        if (yd2Var.S2 == j) {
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
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, ki6.M0(2131754932, "AccActionMessageOptions")));
                            int iconForCurrentState = yd2Var.getIconForCurrentState();
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 0 ? iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? iconForCurrentState != 5 ? yd2Var.T5.D == 16 ? ki6.M0(2131752608, "CallAgain") : null : ki6.M0(2131754929, "AccActionOpenFile") : ki6.M0(2131754937, "AccActionCancelDownload") : ki6.M0(2131754934, "AccActionDownload") : ki6.M0(2131754926, "AccActionPause") : ki6.M0(2131754925, "AccActionPlay")));
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, ki6.M0(2131754933, "AccActionEnterSelectionMode")));
                            if (yd2Var.getMiniIconForCurrentState() == 2) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_small_button, ki6.M0(2131754934, "AccActionDownload")));
                            }
                            if (!yd2Var.a9 || yd2Var.x8) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, ki6.M0(2131743884, "SummaryTitle")));
                            }
                            arrayList7 = yd2Var.T5.B2;
                            if (arrayList7 != null) {
                                int size6 = arrayList7.size();
                                int i35 = 0;
                                while (true) {
                                    if (i35 >= size6) {
                                        break;
                                    }
                                    Object obj3 = arrayList7.get(i35);
                                    i35++;
                                    if (((ab7) obj3).O) {
                                        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_copy_code, ki6.M0(2131751724, "CopyCode")));
                                        break;
                                    }
                                }
                            }
                            if ((!yd2Var.T5.R4() || yd2Var.T5.i4() || yd2Var.T5.K3()) && MediaController.y().H(yd2Var.T5)) {
                                yd2Var.I4.f(accessibilityNodeInfo2);
                            }
                            if (yd2Var.L4 && yd2Var.M4 != null) {
                                accessibilityNodeInfo2.addChild(yd2Var, 493);
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                                if (yd2Var.i6 && yd2Var.Ba != null && !yd2Var.T5.P3()) {
                                    accessibilityNodeInfo2.addChild(yd2Var, 5000);
                                }
                                CharSequence charSequence3 = yd2Var.T5.v;
                                if (charSequence3 instanceof Spannable) {
                                    Spannable spannable3 = (Spannable) charSequence3;
                                    int i36 = 0;
                                    for (CharacterStyle characterStyle : (CharacterStyle[]) spannable3.getSpans(0, spannable3.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(yd2Var, i36 + 2000);
                                        i36++;
                                    }
                                }
                                CharSequence charSequence4 = yd2Var.T5.z;
                                if ((charSequence4 instanceof Spannable) && yd2Var.p3 != null) {
                                    Spannable spannable4 = (Spannable) charSequence4;
                                    int i37 = 0;
                                    for (CharacterStyle characterStyle2 : (CharacterStyle[]) spannable4.getSpans(0, spannable4.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(yd2Var, i37 + 3000);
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
                                accessibilityNodeInfo2.addChild(yd2Var, i38 + 1000);
                                i38++;
                            }
                            if (yd2Var.u5 && yd2Var.r5 != -1 && yd2Var.T5.U3()) {
                                accessibilityNodeInfo2.addChild(yd2Var, 495);
                            }
                            size2 = arrayList5.size();
                            int i39 = 0;
                            i8 = 0;
                            while (i8 < size2) {
                                Object obj5 = arrayList5.get(i8);
                                i8++;
                                accessibilityNodeInfo2.addChild(yd2Var, i39 + 500);
                                i39++;
                            }
                            if (yd2Var.u2 && !yd2Var.M2.isEmpty()) {
                                accessibilityNodeInfo2.addChild(yd2Var, 499);
                            }
                            zd2Var = yd2Var.w2;
                            if (zd2Var != null && zd2Var.b && (rectF = yd2Var.v2) != null && !rectF.isEmpty()) {
                                accessibilityNodeInfo2.addChild(yd2Var, 492);
                                arrayList8 = yd2Var.w2.g;
                                if (arrayList8 != null && arrayList8.size() > 1) {
                                    ArrayList arrayList13 = yd2Var.w2.g;
                                    size3 = arrayList13.size();
                                    i10 = 0;
                                    while (i10 < size3) {
                                        Object obj6 = arrayList13.get(i10);
                                        i10++;
                                        ud2 ud2Var3 = (ud2) obj6;
                                        if (yd2Var.w2.d && ud2Var3.a == 5 && !ud2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(yd2Var, 491);
                                        }
                                        if (yd2Var.w2.e && ud2Var3.a == 31 && !ud2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(yd2Var, 490);
                                        }
                                        if (yd2Var.w2.c && ud2Var3.a == 30 && !ud2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(yd2Var, 489);
                                        }
                                    }
                                }
                            }
                            if (yd2Var.s7 != null) {
                                accessibilityNodeInfo2.addChild(yd2Var, 496);
                            }
                            b2 = yd2Var.W8;
                            if (b2 != 1 || b2 == 2) {
                                accessibilityNodeInfo2.addChild(yd2Var, 498);
                            }
                            if (yd2Var.V7 != null) {
                                accessibilityNodeInfo2.addChild(yd2Var, 497);
                            }
                            db7Var = yd2Var.T5;
                            if (db7Var != null && (gu9Var2 = db7Var.y2) != null) {
                                int i40 = 0;
                                for (i9 = 0; i9 < gu9Var2.g.size(); i9++) {
                                    bt9 bt9Var = (bt9) gu9Var2.g.get(i9);
                                    if (bt9Var.T()) {
                                        int D = bt9Var.D() + (bt9Var.r == null ? 0 : 1);
                                        for (int i41 = 0; i41 < D; i41++) {
                                            accessibilityNodeInfo2.addChild(yd2Var, i40 + 6000 + i41);
                                        }
                                        i40 += D;
                                    }
                                }
                            }
                            if (staticLayoutArr[0] != null && staticLayoutArr[1] != null) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, ki6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                            }
                            if (yd2Var.k1 && yd2Var.getBackground() == null) {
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
                if (yd2Var.i6 || yd2Var.Ba == null || yd2Var.T5.P3()) {
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    j2 = j;
                } else {
                    spannableStringBuilder.append((CharSequence) wlc.r(yd2Var.Ba));
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    spannableStringBuilder.setSpan(new ed2(this, yd2Var.Ba), 0, spannableStringBuilder.length(), 33);
                    CharSequence adminAccessibilityText = yd2Var.getAdminAccessibilityText();
                    if (TextUtils.isEmpty(adminAccessibilityText)) {
                        j2 = j;
                    } else if (yd2Var.q9) {
                        j2 = j;
                        spannableStringBuilder.append(' ').append((CharSequence) ki6.Z(yd2Var.o9 ? 2131754722 : 2131754721, adminAccessibilityText));
                    } else {
                        j2 = j;
                        spannableStringBuilder.append((CharSequence) ", ").append(adminAccessibilityText);
                    }
                    spannableStringBuilder.append('\n');
                }
                if (yd2Var.K9) {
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
                document = yd2Var.N1;
                if (document != null && yd2Var.M1 == 1) {
                    t = xf4.t(document);
                    if (t.indexOf(46) != -1) {
                        spannableStringBuilder.append((CharSequence) ki6.Z(2131754885, t.substring(t.lastIndexOf(46) + 1).toUpperCase(Locale.ROOT)));
                    }
                }
                gu9Var = yd2Var.T5.y2;
                if (gu9Var == null && !gu9Var.g.isEmpty()) {
                    ArrayList arrayList14 = yd2Var.T5.y2.g;
                    int size7 = arrayList14.size();
                    int i43 = 0;
                    while (i43 < size7) {
                        Object obj7 = arrayList14.get(i43);
                        i43++;
                        bt9 bt9Var2 = (bt9) obj7;
                        if (bt9Var2.T()) {
                            int length3 = spannableStringBuilder.length();
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            bt9Var2.l(spannableStringBuilder2);
                            ArrayList arrayList15 = arrayList14;
                            CharSequence z9 = bt9Var2.z();
                            int i44 = size7;
                            CharSequence text = (!bt9Var2.x || (staticLayout = bt9Var2.d) == null) ? null : staticLayout.getText();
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
                } else if (!TextUtils.isEmpty(yd2Var.T5.v)) {
                    CharSequence charSequence5 = yd2Var.T5.v;
                    if (charSequence5 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence5;
                        um2[] um2VarArr = (um2[]) spanned.getSpans(0, spanned.length(), um2.class);
                        if (um2VarArr != null && um2VarArr.length > 0) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence5);
                            Arrays.sort(um2VarArr, new kn(spanned, (byte) 1));
                            int length4 = um2VarArr.length;
                            int i45 = 0;
                            while (i45 < length4) {
                                um2 um2Var = um2VarArr[i45];
                                int i46 = length4;
                                int spanStart = spanned.getSpanStart(um2Var);
                                Spanned spanned2 = spanned;
                                if (spanStart >= 0) {
                                    spannableStringBuilder3.insert(spanStart, (CharSequence) (((Object) (TextUtils.isEmpty(um2Var.a) ? ki6.L0(2131754893) : ki6.Z(2131754892, ab7.b(um2Var.a)))) + ". "));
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
                if (yd2Var.N1 != null && (((b = yd2Var.M1) == 1 || b == 2 || b == 4) && yd2Var.R3 == 1 && yd2Var.D3 != null)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (yd2Var.T5.p4()) {
                        str4 = "AccDescrDownloadProgress";
                        i6 = 2131754884;
                    } else {
                        str4 = "AccDescrUploadProgress";
                        i6 = 2131754737;
                    }
                    spannableStringBuilder.append((CharSequence) ki6.Y(i6, str4, bm.j0(yd2Var.T5.H0, false, false), bm.j0(yd2Var.A1, false, false)));
                }
                if (!yd2Var.T5.K3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) ki6.Y(2131754827, "AccDescrMusicInfo", yd2Var.T5.x1(true), yd2Var.T5.z1(true)));
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) ki6.z((int) yd2Var.T5.M0()));
                } else if (yd2Var.T5.R4() || yd2Var.Qb) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) ki6.z((int) yd2Var.T5.M0()));
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (yd2Var.T5.T2()) {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131754833, "AccDescrMsgNotPlayed"));
                    } else {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131754832, "AccDescrMsgPlayed"));
                    }
                }
                if (yd2Var.m5 != null) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) yd2Var.m5.question.text);
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (yd2Var.a5) {
                        M0 = ki6.M0(2131750649, "FinalResults");
                    } else {
                        TLRPC.Poll poll2 = yd2Var.m5;
                        boolean z10 = poll2.quiz;
                        boolean z11 = poll2.public_voters;
                        M0 = z10 ? z11 ? ki6.M0(2131746087, "QuizPoll") : ki6.M0(2131754233, "AnonymousQuizPoll") : z11 ? ki6.M0(2131746230, "PublicPoll") : ki6.M0(2131754234, "AnonymousPoll");
                    }
                    spannableStringBuilder.append((CharSequence) M0);
                }
                if (yd2Var.N1 != null) {
                    if (yd2Var.M1 == 4) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) ki6.z((int) yd2Var.T5.M0()));
                    }
                    if (yd2Var.R3 == 0 || yd2Var.M1 == 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) bm.j0(yd2Var.N1.size, false, false));
                    }
                }
                if (!yd2Var.T5.V4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(yd2Var.T5.j2());
                } else if (db7.o1(yd2Var.T5.k) != null && !TextUtils.isEmpty(yd2Var.T5.z)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(yd2Var.T5.z);
                }
                if (yd2Var.T5.P3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) ki6.Y(2131754784, "AccDescrReceivedDate", ki6.M0(2131743668, "TodayAt") + " " + ((Object) yd2Var.W9)));
                } else if (yd2Var.T5.r4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (yd2Var.T5.r1) {
                        spannableStringBuilder.append((CharSequence) ki6.Y(2131754776, "AccDescrScheduledDate", yd2Var.W9));
                    } else {
                        spannableStringBuilder.append((CharSequence) ki6.Y(2131754760, "AccDescrSentDate", ki6.M0(2131743668, "TodayAt") + " " + ((Object) yd2Var.W9)));
                        spannableStringBuilder.append((CharSequence) ", ");
                        if (yd2Var.T5.H4()) {
                            str3 = "AccDescrMsgUnread";
                            i5 = 2131754828;
                        } else {
                            str3 = "AccDescrMsgRead";
                            i5 = 2131754831;
                        }
                        spannableStringBuilder.append((CharSequence) ki6.M0(i5, str3));
                    }
                } else if (yd2Var.T5.p4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131754830, "AccDescrMsgSending"));
                    RadialProgress2 radialProgress2 = yd2Var.Q0;
                    float f6 = (radialProgress2.c ? radialProgress2.j : radialProgress2.i).w;
                    if (f6 > 0.0f) {
                        spannableStringBuilder.append((CharSequence) Integer.toString(Math.round(f6 * 100.0f))).append((CharSequence) "%");
                    }
                } else if (yd2Var.T5.o4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131754829, "AccDescrMsgSendingError"));
                }
                if (yd2Var.getRepliesCount() > 0 && !yd2Var.C7) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) ki6.G(yd2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
                }
                tL_messageReactions = yd2Var.T5.k.reactions;
                if (tL_messageReactions != null && (arrayList6 = tL_messageReactions.results) != null) {
                    String str5 = "";
                    if (arrayList6.size() != 1) {
                        TLRPC.ReactionCount reactionCount = yd2Var.T5.k.reactions.results.get(0);
                        TLRPC.Reaction reaction = reactionCount.reaction;
                        String str6 = reaction instanceof TLRPC.TL_reactionEmoji ? ((TLRPC.TL_reactionEmoji) reaction).emoticon : "";
                        int i47 = reactionCount.count;
                        if (i47 == 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            ArrayList<TLRPC.MessagePeerReaction> arrayList16 = yd2Var.T5.k.reactions.recent_reactions;
                            if (arrayList16 == null || arrayList16.size() != 1 || (messagePeerReaction = yd2Var.T5.k.reactions.recent_reactions.get(0)) == null) {
                                z6 = false;
                            } else {
                                TLRPC.User X1 = oj7.s1(yd2Var.d6).X1(Long.valueOf(db7.C1(messagePeerReaction.peer_id)));
                                z6 = wlc.D(X1);
                                if (X1 != null) {
                                    str5 = wlc.j(X1);
                                }
                            }
                            if (z6) {
                                spannableStringBuilder.append((CharSequence) ki6.Y(2131754720, "AccDescrYouReactedWith", str6));
                            } else {
                                spannableStringBuilder.append((CharSequence) ki6.Y(2131754786, "AccDescrReactedWith", str5, str6));
                            }
                        } else if (i47 > 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            spannableStringBuilder.append((CharSequence) ki6.G(reactionCount.count, "AccDescrNumberOfPeopleReactions", str6));
                        }
                    } else {
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131746029, "Reactions")).append((CharSequence) ": ");
                        int size8 = yd2Var.T5.k.reactions.results.size();
                        int i48 = 0;
                        while (i48 < size8) {
                            TLRPC.ReactionCount reactionCount2 = yd2Var.T5.k.reactions.results.get(i48);
                            TLRPC.Reaction reaction2 = reactionCount2.reaction;
                            spannableStringBuilder.append((CharSequence) (reaction2 instanceof TLRPC.TL_reactionEmoji ? ((TLRPC.TL_reactionEmoji) reaction2).emoticon : "")).append((CharSequence) " ").append((CharSequence) (reactionCount2.count + ""));
                            i48++;
                            if (i48 < size8) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                        }
                        spannableStringBuilder.append((CharSequence) "\n");
                    }
                }
                if ((yd2Var.T5.k.flags & 1024) == 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i4 = 0;
                    spannableStringBuilder.append((CharSequence) ki6.G(yd2Var.T5.k.views, "AccDescrNumberOfViews", new Object[0]));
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
                yd2Var.P2 = spannableStringBuilder;
                yd2Var.Q2 = z5;
                yd2Var.R2 = z8;
                yd2Var.S2 = j2;
                if (Build.VERSION.SDK_INT < 24) {
                }
                accessibilityNodeInfo2.setEnabled(true);
                collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, ki6.M0(2131754932, "AccActionMessageOptions")));
                int iconForCurrentState2 = yd2Var.getIconForCurrentState();
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState2 != 0 ? iconForCurrentState2 != 1 ? iconForCurrentState2 != 2 ? iconForCurrentState2 != 3 ? iconForCurrentState2 != 5 ? yd2Var.T5.D == 16 ? ki6.M0(2131752608, "CallAgain") : null : ki6.M0(2131754929, "AccActionOpenFile") : ki6.M0(2131754937, "AccActionCancelDownload") : ki6.M0(2131754934, "AccActionDownload") : ki6.M0(2131754926, "AccActionPause") : ki6.M0(2131754925, "AccActionPlay")));
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, ki6.M0(2131754933, "AccActionEnterSelectionMode")));
                if (yd2Var.getMiniIconForCurrentState() == 2) {
                }
                if (!yd2Var.a9) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, ki6.M0(2131743884, "SummaryTitle")));
                arrayList7 = yd2Var.T5.B2;
                if (arrayList7 != null) {
                }
                if (!yd2Var.T5.R4()) {
                }
                yd2Var.I4.f(accessibilityNodeInfo2);
                if (yd2Var.L4) {
                    accessibilityNodeInfo2.addChild(yd2Var, 493);
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                size = arrayList3.size();
                int i382 = 0;
                i7 = 0;
                while (i7 < size) {
                }
                if (yd2Var.u5) {
                    accessibilityNodeInfo2.addChild(yd2Var, 495);
                }
                size2 = arrayList5.size();
                int i392 = 0;
                i8 = 0;
                while (i8 < size2) {
                }
                if (yd2Var.u2) {
                    accessibilityNodeInfo2.addChild(yd2Var, 499);
                }
                zd2Var = yd2Var.w2;
                if (zd2Var != null) {
                    accessibilityNodeInfo2.addChild(yd2Var, 492);
                    arrayList8 = yd2Var.w2.g;
                    if (arrayList8 != null) {
                        ArrayList arrayList132 = yd2Var.w2.g;
                        size3 = arrayList132.size();
                        i10 = 0;
                        while (i10 < size3) {
                        }
                    }
                }
                if (yd2Var.s7 != null) {
                }
                b2 = yd2Var.W8;
                if (b2 != 1) {
                }
                accessibilityNodeInfo2.addChild(yd2Var, 498);
                if (yd2Var.V7 != null) {
                }
                db7Var = yd2Var.T5;
                if (db7Var != null) {
                    int i402 = 0;
                    while (i9 < gu9Var2.g.size()) {
                    }
                }
                if (staticLayoutArr[0] != null) {
                    accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, ki6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                }
                if (yd2Var.k1) {
                }
                accessibilityNodeInfo2.setSelected(true);
                return accessibilityNodeInfo2;
            }
        }
        z5 = false;
        db7 db7Var52 = yd2Var.T5;
        if (db7Var52 == null) {
        }
        db7 db7Var62 = yd2Var.T5;
        if (db7Var62 == null) {
        }
        spannableStringBuilder = yd2Var.P2;
        if (spannableStringBuilder == null) {
        }
        spannableStringBuilder = new SpannableStringBuilder();
        if (yd2Var.i6) {
        }
        accessibilityNodeInfo = obtain2;
        arrayList5 = arrayList4;
        j2 = j;
        if (yd2Var.K9) {
        }
        document = yd2Var.N1;
        if (document != null) {
            t = xf4.t(document);
            if (t.indexOf(46) != -1) {
            }
        }
        gu9Var = yd2Var.T5.y2;
        if (gu9Var == null) {
        }
        if (!TextUtils.isEmpty(yd2Var.T5.v)) {
        }
        if (yd2Var.N1 != null) {
            spannableStringBuilder.append((CharSequence) "\n");
            if (yd2Var.T5.p4()) {
            }
            spannableStringBuilder.append((CharSequence) ki6.Y(i6, str4, bm.j0(yd2Var.T5.H0, false, false), bm.j0(yd2Var.A1, false, false)));
        }
        if (!yd2Var.T5.K3()) {
        }
        if (yd2Var.m5 != null) {
        }
        if (yd2Var.N1 != null) {
        }
        if (!yd2Var.T5.V4()) {
        }
        if (yd2Var.T5.P3()) {
        }
        if (yd2Var.getRepliesCount() > 0) {
            spannableStringBuilder.append((CharSequence) "\n");
            spannableStringBuilder.append((CharSequence) ki6.G(yd2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
        }
        tL_messageReactions = yd2Var.T5.k.reactions;
        if (tL_messageReactions != null) {
            String str52 = "";
            if (arrayList6.size() != 1) {
            }
        }
        if ((yd2Var.T5.k.flags & 1024) == 0) {
        }
        spannableStringBuilder.append((CharSequence) "\n");
        while (r6 < r5) {
        }
        yd2Var.P2 = spannableStringBuilder;
        yd2Var.Q2 = z5;
        yd2Var.R2 = z8;
        yd2Var.S2 = j2;
        if (Build.VERSION.SDK_INT < 24) {
        }
        accessibilityNodeInfo2.setEnabled(true);
        collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
        if (collectionItemInfo != null) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, ki6.M0(2131754932, "AccActionMessageOptions")));
        int iconForCurrentState22 = yd2Var.getIconForCurrentState();
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState22 != 0 ? iconForCurrentState22 != 1 ? iconForCurrentState22 != 2 ? iconForCurrentState22 != 3 ? iconForCurrentState22 != 5 ? yd2Var.T5.D == 16 ? ki6.M0(2131752608, "CallAgain") : null : ki6.M0(2131754929, "AccActionOpenFile") : ki6.M0(2131754937, "AccActionCancelDownload") : ki6.M0(2131754934, "AccActionDownload") : ki6.M0(2131754926, "AccActionPause") : ki6.M0(2131754925, "AccActionPlay")));
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, ki6.M0(2131754933, "AccActionEnterSelectionMode")));
        if (yd2Var.getMiniIconForCurrentState() == 2) {
        }
        if (!yd2Var.a9) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, ki6.M0(2131743884, "SummaryTitle")));
        arrayList7 = yd2Var.T5.B2;
        if (arrayList7 != null) {
        }
        if (!yd2Var.T5.R4()) {
        }
        yd2Var.I4.f(accessibilityNodeInfo2);
        if (yd2Var.L4) {
        }
        if (Build.VERSION.SDK_INT < 24) {
        }
        size = arrayList3.size();
        int i3822 = 0;
        i7 = 0;
        while (i7 < size) {
        }
        if (yd2Var.u5) {
        }
        size2 = arrayList5.size();
        int i3922 = 0;
        i8 = 0;
        while (i8 < size2) {
        }
        if (yd2Var.u2) {
        }
        zd2Var = yd2Var.w2;
        if (zd2Var != null) {
        }
        if (yd2Var.s7 != null) {
        }
        b2 = yd2Var.W8;
        if (b2 != 1) {
        }
        accessibilityNodeInfo2.addChild(yd2Var, 498);
        if (yd2Var.V7 != null) {
        }
        db7Var = yd2Var.T5;
        if (db7Var != null) {
        }
        if (staticLayoutArr[0] != null) {
        }
        if (yd2Var.k1) {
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
        sd2 sd2Var;
        gd2 gd2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        boolean V;
        CharSequence E;
        yd2 yd2Var = this.a;
        if (i == -1) {
            yd2Var.performAccessibilityAction(i2, bundle);
            return true;
        }
        if (i2 == 64) {
            yd2Var.n3(i, 32768, null);
            return true;
        }
        if (i2 == 16) {
            if (i == 5000) {
                sd2 sd2Var2 = yd2Var.kb;
                if (sd2Var2 != null) {
                    sd2Var2.d0(yd2Var, yd2Var.Ba, 0.0f, 0.0f);
                    return true;
                }
            } else if (i >= 6000) {
                int[] iArr = {0};
                bt9 b = b(iArr, i);
                if (b != null) {
                    int i3 = iArr[0];
                    CheckBoxBase checkBoxBase = b.r;
                    if (checkBoxBase == null || i3 != 0) {
                        V = b.V(i3 - (checkBoxBase == null ? 0 : 1), yd2Var);
                    } else if (b.p()) {
                        b.f0();
                        V = true;
                    } else {
                        V = false;
                    }
                    if (V) {
                        yd2Var.n3(i, 1, null);
                        int i4 = iArr[0];
                        if (b.r == null || i4 != 0) {
                            E = b.E();
                        } else {
                            E = ki6.M0(b.H() ? 2131754898 : 2131754825, null);
                        }
                        bm.j2(E);
                        return true;
                    }
                }
            } else if (i >= 3000) {
                ClickableSpan a = a(i, true);
                if (a != null) {
                    yd2Var.kb.Q(yd2Var, a, false);
                    yd2Var.n3(i, 1, null);
                    return true;
                }
            } else {
                if (i < 2000) {
                    if (i >= 1000) {
                        int i5 = i - 1000;
                        if (i5 < yd2Var.L5.size()) {
                            fq0 fq0Var = (fq0) yd2Var.L5.get(i5);
                            sd2 sd2Var3 = yd2Var.kb;
                            if (sd2Var3 != null && !fq0Var.m) {
                                rr0 rr0Var = fq0Var.j;
                                if (rr0Var != null) {
                                    sd2Var3.N1(yd2Var, rr0Var);
                                } else {
                                    TL_keyboard.KeyboardInlineButton keyboardInlineButton = fq0Var.i;
                                    if (keyboardInlineButton != null) {
                                        sd2Var3.Z0(yd2Var, keyboardInlineButton);
                                    }
                                }
                            }
                            yd2Var.n3(i, 1, null);
                            return true;
                        }
                    } else if (i >= 500) {
                        int i6 = i - 500;
                        if (i6 < yd2Var.T4.size()) {
                            xd2 xd2Var = (xd2) yd2Var.T4.get(i6);
                            if (yd2Var.kb != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(xd2Var.s);
                                yd2Var.kb.t1(yd2Var, arrayList, -1, 0, 0);
                            }
                            yd2Var.n3(i, 1, null);
                            return true;
                        }
                    } else {
                        if (i == 495) {
                            yd2Var.F0();
                            return true;
                        }
                        if (i == 499) {
                            sd2 sd2Var4 = yd2Var.kb;
                            if (sd2Var4 != null) {
                                sd2Var4.G1(yd2Var, yd2Var.y2);
                                return true;
                            }
                        } else if (i == 492) {
                            sd2 sd2Var5 = yd2Var.kb;
                            if (sd2Var5 != null) {
                                sd2Var5.G1(yd2Var, 5);
                                return true;
                            }
                        } else if (i == 491) {
                            sd2 sd2Var6 = yd2Var.kb;
                            if (sd2Var6 != null) {
                                sd2Var6.G1(yd2Var, 5);
                                return true;
                            }
                        } else if (i == 490) {
                            sd2 sd2Var7 = yd2Var.kb;
                            if (sd2Var7 != null) {
                                sd2Var7.G1(yd2Var, 31);
                                return true;
                            }
                        } else if (i == 489) {
                            sd2 sd2Var8 = yd2Var.kb;
                            if (sd2Var8 != null) {
                                sd2Var8.G1(yd2Var, 30);
                                return true;
                            }
                        } else if (i == 498) {
                            sd2 sd2Var9 = yd2Var.kb;
                            if (sd2Var9 != null) {
                                sd2Var9.s1(yd2Var);
                                return true;
                            }
                        } else if (i == 497) {
                            if (yd2Var.kb != null) {
                                if (yd2Var.r6 && !yd2Var.p6) {
                                    TLRPC.MessageReplyHeader messageReplyHeader2 = yd2Var.T5.k.reply_to;
                                }
                                if (yd2Var.T5.D2() || yd2Var.R7 || ((message = yd2Var.T5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null)) {
                                    yd2Var.kb.N(yd2Var, yd2Var.T5.O1(), 0.0f, 0.0f, false);
                                    return true;
                                }
                            }
                        } else if (i == 494) {
                            sd2 sd2Var10 = yd2Var.kb;
                            if (sd2Var10 != null) {
                                TLRPC.Chat chat = yd2Var.Ma;
                                if (chat != null) {
                                    sd2Var10.h2(yd2Var, chat, yd2Var.T5.k.fwd_from.channel_post, yd2Var.h1, yd2Var.i1, false);
                                    return true;
                                }
                                TLRPC.User user = yd2Var.Ka;
                                if (user != null) {
                                    sd2Var10.d0(yd2Var, user, yd2Var.h1, yd2Var.i1);
                                    return true;
                                }
                                if (yd2Var.Na != null) {
                                    sd2Var10.f1(yd2Var);
                                    return true;
                                }
                            }
                        } else if (i == 496) {
                            sd2 sd2Var11 = yd2Var.kb;
                            if (sd2Var11 != null) {
                                if (yd2Var.x6) {
                                    sd2Var11.s1(yd2Var);
                                    return true;
                                }
                                sd2Var11.R0(yd2Var);
                                return true;
                            }
                        } else if (i == 493 && (gd2Var = yd2Var.M4) != null) {
                            gd2Var.t();
                            return true;
                        }
                    }
                    return false;
                }
                ClickableSpan a2 = a(i, false);
                if (a2 != null) {
                    yd2Var.kb.Q(yd2Var, a2, false);
                    yd2Var.n3(i, 1, null);
                    return true;
                }
            }
        } else if (i2 == 32) {
            ClickableSpan a3 = a(i, i >= 3000);
            if (a3 != null && (sd2Var = yd2Var.kb) != null) {
                sd2Var.Q(yd2Var, a3, true);
                yd2Var.n3(i, 2, null);
            }
        }
        return true;
    }
}
