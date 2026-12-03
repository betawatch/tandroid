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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tc2 extends AccessibilityNodeProvider {
    public final md2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public tc2(md2 md2Var) {
        this.a = md2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i == 5000) {
            return null;
        }
        md2 md2Var = this.a;
        if (z) {
            int i2 = i - 3000;
            CharSequence charSequence = md2Var.T5.z;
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
        CharSequence charSequence2 = md2Var.T5.v;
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

    public final np9 b(int[] iArr, int i) {
        rq9 rq9Var;
        u87 u87Var = this.a.T5;
        if (u87Var == null || (rq9Var = u87Var.y2) == null) {
            return null;
        }
        ArrayList arrayList = rq9Var.g;
        int i2 = i - 6000;
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            np9 np9Var = (np9) arrayList.get(i4);
            if (np9Var.T()) {
                int D = np9Var.D() + (np9Var.r == null ? 0 : 1) + i3;
                if (i2 < D) {
                    iArr[0] = i2 - i3;
                    return np9Var;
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
        rq9 rq9Var;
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
        nd2 nd2Var;
        byte b2;
        u87 u87Var;
        rq9 rq9Var2;
        int i9;
        RectF rectF;
        ArrayList arrayList8;
        int size3;
        int i10;
        int[] iArr = {0, 0};
        md2 md2Var = this.a;
        md2Var.getLocationOnScreen(iArr);
        ArrayList arrayList9 = md2Var.T4;
        ArrayList arrayList10 = md2Var.L5;
        StaticLayout[] staticLayoutArr2 = md2Var.G9;
        SparseArray sparseArray = md2Var.Nb;
        if (i != -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setSource(md2Var, i);
            obtain.setParent(md2Var);
            obtain.setPackageName(md2Var.getContext().getPackageName());
            Rect rect = this.d;
            if (i == 5000) {
                TLRPC.User user = md2Var.za;
                if (user != null) {
                    obtain.setText(mhc.r(user));
                    float f = md2Var.w9;
                    int i11 = (int) f;
                    float f2 = md2Var.x9;
                    rect.set(i11, (int) f2, (int) (f + md2Var.u9), (int) (f2 + (md2Var.k9 != null ? r4.getHeight() : 10)));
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
                np9 b3 = b(iArr2, i);
                if (b3 != null) {
                    obtain.setText(b3.y(iArr2[0]));
                    b3.x(iArr2[0], rect);
                    rect.offset(md2Var.o0, md2Var.u0);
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
                CharSequence charSequence = md2Var.T5.z;
                if ((charSequence instanceof Spannable) && md2Var.p3 != null) {
                    Spannable spannable = (Spannable) charSequence;
                    ClickableSpan a = a(i, false);
                    if (a != null) {
                        int[] Z1 = md2.Z1(spannable, a);
                        obtain.setText(spannable.subSequence(Z1[0], Z1[1]).toString());
                        ArrayList arrayList11 = md2Var.p3.f;
                        int size4 = arrayList11.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size4) {
                                z4 = true;
                                break;
                            }
                            Object obj = arrayList11.get(i13);
                            i13++;
                            r87 r87Var = (r87) obj;
                            int length = r87Var.e.getText().length();
                            int i14 = r87Var.n;
                            int[] iArr3 = iArr;
                            int i15 = Z1[0];
                            if (i14 <= i15) {
                                int i16 = length + i14;
                                int i17 = Z1[1];
                                if (i16 >= i17) {
                                    r87Var.e.getSelectionPath(i15 - i14, i17 - i14, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) r87Var.r(md2Var.p3.f, md2Var.yb));
                                    rect.offset(md2Var.o0, md2Var.u0);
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
                CharSequence charSequence2 = md2Var.T5.v;
                if (charSequence2 instanceof Spannable) {
                    Spannable spannable2 = (Spannable) charSequence2;
                    ClickableSpan a2 = a(i, false);
                    if (a2 != null) {
                        int[] Z12 = md2.Z1(spannable2, a2);
                        obtain.setText(spannable2.subSequence(Z12[0], Z12[1]).toString());
                        ArrayList arrayList12 = md2Var.T5.B2;
                        int size5 = arrayList12.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size5) {
                                z3 = true;
                                break;
                            }
                            Object obj2 = arrayList12.get(i18);
                            i18++;
                            r87 r87Var2 = (r87) obj2;
                            int length2 = r87Var2.e.getText().length();
                            int i19 = r87Var2.n;
                            int i20 = Z12[0];
                            if (i19 <= i20) {
                                int i21 = length2 + i19;
                                arrayList2 = arrayList12;
                                int i22 = Z12[1];
                                if (i21 >= i22) {
                                    r87Var2.e.getSelectionPath(i20 - i19, i22 - i19, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) r87Var2.r(md2Var.T5.B2, md2Var.yb));
                                    rect.offset(md2Var.o0, md2Var.u0);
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
                    up0 up0Var = (up0) arrayList10.get(i24);
                    if (!up0Var.b) {
                        obtain.setText(up0Var.h.i());
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        obtain.setClickable(true);
                        obtain.addAction(16);
                        float f3 = up0Var.c;
                        float f4 = md2Var.N5;
                        int i25 = up0Var.d;
                        rect.set((int) (f3 * f4), i25, (int) ((f3 + up0Var.e) * f4), up0Var.f + i25);
                        rect.offset(md2Var.T5.P3() ? (md2Var.getMeasuredWidth() - md2Var.getWidthForButtons()) - pl.M(10.0f) : md2Var.Q6 + pl.M(md2Var.F6 ? 1.0f : 7.0f), md2Var.h7);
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
                    ld2 ld2Var = (ld2) arrayList9.get(i26);
                    StringBuilder sb = new StringBuilder(ld2Var.p.getText());
                    if (md2Var.Z4) {
                        obtain.setSelected(ld2Var.i);
                        sb.append(", ");
                        sb.append(ld2Var.d);
                        sb.append("%");
                        TLRPC.Poll poll = md2Var.m5;
                        if (poll != null && poll.quiz && (ld2Var.i || ld2Var.l)) {
                            sb.append(", ");
                            if (ld2Var.l) {
                                str2 = "AccDescrQuizCorrectAnswer";
                                i3 = 2131754791;
                            } else {
                                str2 = "AccDescrQuizIncorrectAnswer";
                                i3 = 2131754789;
                            }
                            sb.append(qf6.M0(i3, str2));
                        }
                    } else {
                        obtain.setClassName("android.widget.Button");
                    }
                    obtain.setText(sb);
                    obtain.setEnabled(true);
                    obtain.addAction(16);
                    int i27 = ld2Var.b + md2Var.kb;
                    int M = md2Var.e7 - pl.M(76.0f);
                    int i28 = ld2Var.a;
                    rect.set(i28, i27, M + i28, ld2Var.c + i27);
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
                obtain.setText(qf6.L0(2131754790));
                obtain.addAction(16);
                rect.set(md2Var.r5 - pl.M(8.0f), md2Var.s5 - pl.M(8.0f), pl.M(32.0f) + md2Var.r5, pl.M(32.0f) + md2Var.s5);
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
                StaticLayout staticLayout2 = md2Var.r2;
                if (staticLayout2 != null) {
                    obtain.setText(staticLayout2.getText());
                }
                obtain.addAction(16);
                md2Var.M2.round(rect);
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
                StaticLayout staticLayout3 = md2Var.o2;
                if (staticLayout3 != null) {
                    obtain.setText(staticLayout3.getText());
                }
                obtain.addAction(16);
                md2Var.v2.round(rect);
                nd2 nd2Var2 = md2Var.w2;
                if (nd2Var2 != null && (arrayList = nd2Var2.g) != null && arrayList.size() > 1) {
                    id2 id2Var = (id2) md2Var.w2.g.get(0);
                    if (!id2Var.e.isEmpty()) {
                        rect.set(rect.left, rect.top, rect.right, (int) (rect.bottom - id2Var.e.height()));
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
                        if (md2Var.I2(md2Var.T5)) {
                            obtain.setContentDescription(qf6.M0(2131754814, "AccDescrOpenChat"));
                        } else {
                            obtain.setContentDescription(qf6.M0(2131745172, "ShareFile"));
                        }
                        obtain.addAction(16);
                        int i30 = (int) md2Var.g9;
                        rect.set(i30, (int) md2Var.h9, pl.M(40.0f) + i30, pl.M(32.0f) + ((int) md2Var.h9));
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
                        StringBuilder sb2 = new StringBuilder(qf6.M0(2131745975, "Reply"));
                        sb2.append(", ");
                        StaticLayout staticLayout4 = md2Var.T7;
                        if (staticLayout4 != null) {
                            sb2.append(staticLayout4.getText());
                            sb2.append(", ");
                        }
                        StaticLayout staticLayout5 = md2Var.U7;
                        if (staticLayout5 != null) {
                            sb2.append(staticLayout5.getText());
                        }
                        obtain.setContentDescription(sb2.toString());
                        obtain.addAction(16);
                        int i31 = md2Var.X7;
                        rect.set(i31, md2Var.Y7, Math.max(md2Var.a8, md2Var.c8) + i31, md2Var.Y7 + ((int) md2Var.Z7));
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
                        float f5 = md2Var.J9;
                        float[] fArr = md2Var.M9;
                        int min = (int) Math.min(f5 - fArr[0], f5 - fArr[1]);
                        int i33 = md2Var.K9;
                        rect.set(min, i33, md2Var.H9 + min, md2Var.L9 + i33);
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
                        int repliesCount = md2Var.getRepliesCount();
                        u87 u87Var2 = md2Var.T5;
                        if (u87Var2 == null || u87Var2.Q5() || md2Var.T5.H2()) {
                            S = (md2Var.x6 || repliesCount <= 0) ? null : qf6.S(null, repliesCount);
                        } else if (md2Var.x6) {
                            S = qf6.M0(2131743188, "ViewInChat");
                        } else {
                            S = repliesCount == 0 ? qf6.M0(2131748751, "LeaveAComment") : qf6.G(repliesCount, "CommentsCount", new Object[0]);
                        }
                        if (S != null) {
                            obtain.setText(S);
                        }
                        obtain.addAction(16);
                        rect.set(md2Var.B7);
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
                        if (md2Var.T5.T4()) {
                            str = "AccActionCloseTranscription";
                            i2 = 2131754935;
                        } else {
                            str = "AccActionOpenTranscription";
                            i2 = 2131754927;
                        }
                        obtain.setText(qf6.M0(i2, str));
                        obtain.addAction(16);
                        if (md2Var.M4 != null) {
                            rect.set((int) md2Var.F1().b, (int) md2Var.F1().c, (int) (md2Var.F1().b + md2Var.M4.G()), (int) (md2Var.F1().c + md2Var.M4.j()));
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
                    nd2 nd2Var3 = md2Var.w2;
                    if (nd2Var3 == null || i34 >= nd2Var3.g.size()) {
                        break;
                    }
                    id2 id2Var2 = (id2) md2Var.w2.g.get(i34);
                    if (id2Var2.a == b4) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        StaticLayout staticLayout6 = id2Var2.d;
                        if (staticLayout6 != null) {
                            obtain.setText(staticLayout6.getText());
                        }
                        obtain.addAction(16);
                        id2Var2.e.round(rect);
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
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(md2Var);
        md2Var.onInitializeAccessibilityNodeInfo(obtain2);
        u87 u87Var3 = md2Var.T5;
        if (u87Var3 != null && u87Var3.O3()) {
            u87 u87Var4 = md2Var.T5;
            if (!u87Var4.r1 && u87Var4.F4()) {
                z5 = true;
                u87 u87Var5 = md2Var.T5;
                boolean z8 = u87Var5 == null && u87Var5.S2();
                u87 u87Var6 = md2Var.T5;
                j = u87Var6 == null ? u87Var6.H0 : 0L;
                spannableStringBuilder = md2Var.P2;
                if (spannableStringBuilder == null) {
                    staticLayoutArr = staticLayoutArr2;
                    if (md2Var.Q2 == z5 && md2Var.R2 == z8) {
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList10;
                        if (md2Var.S2 == j) {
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
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, qf6.M0(2131754932, "AccActionMessageOptions")));
                            int iconForCurrentState = md2Var.getIconForCurrentState();
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 0 ? iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? iconForCurrentState != 5 ? md2Var.T5.D == 16 ? qf6.M0(2131752606, "CallAgain") : null : qf6.M0(2131754929, "AccActionOpenFile") : qf6.M0(2131754937, "AccActionCancelDownload") : qf6.M0(2131754934, "AccActionDownload") : qf6.M0(2131754926, "AccActionPause") : qf6.M0(2131754925, "AccActionPlay")));
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, qf6.M0(2131754933, "AccActionEnterSelectionMode")));
                            if (md2Var.getMiniIconForCurrentState() == 2) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_small_button, qf6.M0(2131754934, "AccActionDownload")));
                            }
                            if (!md2Var.Y8 || md2Var.v8) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, qf6.M0(2131743965, "SummaryTitle")));
                            }
                            arrayList7 = md2Var.T5.B2;
                            if (arrayList7 != null) {
                                int size6 = arrayList7.size();
                                int i35 = 0;
                                while (true) {
                                    if (i35 >= size6) {
                                        break;
                                    }
                                    Object obj3 = arrayList7.get(i35);
                                    i35++;
                                    if (((r87) obj3).O) {
                                        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_copy_code, qf6.M0(2131751722, "CopyCode")));
                                        break;
                                    }
                                }
                            }
                            if ((!md2Var.T5.P4() || md2Var.T5.h4() || md2Var.T5.J3()) && MediaController.z().H(md2Var.T5)) {
                                md2Var.I4.f(accessibilityNodeInfo2);
                            }
                            if (md2Var.L4 && md2Var.M4 != null) {
                                accessibilityNodeInfo2.addChild(md2Var, 493);
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                                if (md2Var.i6 && md2Var.za != null && !md2Var.T5.O3()) {
                                    accessibilityNodeInfo2.addChild(md2Var, 5000);
                                }
                                CharSequence charSequence3 = md2Var.T5.v;
                                if (charSequence3 instanceof Spannable) {
                                    Spannable spannable3 = (Spannable) charSequence3;
                                    int i36 = 0;
                                    for (CharacterStyle characterStyle : (CharacterStyle[]) spannable3.getSpans(0, spannable3.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(md2Var, i36 + 2000);
                                        i36++;
                                    }
                                }
                                CharSequence charSequence4 = md2Var.T5.z;
                                if ((charSequence4 instanceof Spannable) && md2Var.p3 != null) {
                                    Spannable spannable4 = (Spannable) charSequence4;
                                    int i37 = 0;
                                    for (CharacterStyle characterStyle2 : (CharacterStyle[]) spannable4.getSpans(0, spannable4.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(md2Var, i37 + 3000);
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
                                accessibilityNodeInfo2.addChild(md2Var, i38 + 1000);
                                i38++;
                            }
                            if (md2Var.u5 && md2Var.r5 != -1 && md2Var.T5.T3()) {
                                accessibilityNodeInfo2.addChild(md2Var, 495);
                            }
                            size2 = arrayList5.size();
                            int i39 = 0;
                            i8 = 0;
                            while (i8 < size2) {
                                Object obj5 = arrayList5.get(i8);
                                i8++;
                                accessibilityNodeInfo2.addChild(md2Var, i39 + 500);
                                i39++;
                            }
                            if (md2Var.u2 && !md2Var.M2.isEmpty()) {
                                accessibilityNodeInfo2.addChild(md2Var, 499);
                            }
                            nd2Var = md2Var.w2;
                            if (nd2Var != null && nd2Var.b && (rectF = md2Var.v2) != null && !rectF.isEmpty()) {
                                accessibilityNodeInfo2.addChild(md2Var, 492);
                                arrayList8 = md2Var.w2.g;
                                if (arrayList8 != null && arrayList8.size() > 1) {
                                    ArrayList arrayList13 = md2Var.w2.g;
                                    size3 = arrayList13.size();
                                    i10 = 0;
                                    while (i10 < size3) {
                                        Object obj6 = arrayList13.get(i10);
                                        i10++;
                                        id2 id2Var3 = (id2) obj6;
                                        if (md2Var.w2.d && id2Var3.a == 5 && !id2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(md2Var, 491);
                                        }
                                        if (md2Var.w2.e && id2Var3.a == 31 && !id2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(md2Var, 490);
                                        }
                                        if (md2Var.w2.c && id2Var3.a == 30 && !id2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(md2Var, 489);
                                        }
                                    }
                                }
                            }
                            if (md2Var.q7 != null) {
                                accessibilityNodeInfo2.addChild(md2Var, 496);
                            }
                            b2 = md2Var.U8;
                            if (b2 != 1 || b2 == 2) {
                                accessibilityNodeInfo2.addChild(md2Var, 498);
                            }
                            if (md2Var.T7 != null) {
                                accessibilityNodeInfo2.addChild(md2Var, 497);
                            }
                            u87Var = md2Var.T5;
                            if (u87Var != null && (rq9Var2 = u87Var.y2) != null) {
                                int i40 = 0;
                                for (i9 = 0; i9 < rq9Var2.g.size(); i9++) {
                                    np9 np9Var = (np9) rq9Var2.g.get(i9);
                                    if (np9Var.T()) {
                                        int D = np9Var.D() + (np9Var.r == null ? 0 : 1);
                                        for (int i41 = 0; i41 < D; i41++) {
                                            accessibilityNodeInfo2.addChild(md2Var, i40 + 6000 + i41);
                                        }
                                        i40 += D;
                                    }
                                }
                            }
                            if (staticLayoutArr[0] != null && staticLayoutArr[1] != null) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, qf6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                            }
                            if (md2Var.k1 && md2Var.getBackground() == null) {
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
                if (md2Var.i6 || md2Var.za == null || md2Var.T5.O3()) {
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    j2 = j;
                } else {
                    spannableStringBuilder.append((CharSequence) mhc.r(md2Var.za));
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    spannableStringBuilder.setSpan(new sc2(this, md2Var.za), 0, spannableStringBuilder.length(), 33);
                    CharSequence adminAccessibilityText = md2Var.getAdminAccessibilityText();
                    if (TextUtils.isEmpty(adminAccessibilityText)) {
                        j2 = j;
                    } else if (md2Var.o9) {
                        j2 = j;
                        spannableStringBuilder.append(' ').append((CharSequence) qf6.Z(md2Var.m9 ? 2131754722 : 2131754721, adminAccessibilityText));
                    } else {
                        j2 = j;
                        spannableStringBuilder.append((CharSequence) ", ").append(adminAccessibilityText);
                    }
                    spannableStringBuilder.append('\n');
                }
                if (md2Var.I9) {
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
                document = md2Var.N1;
                if (document != null && md2Var.M1 == 1) {
                    t = qe4.t(document);
                    if (t.indexOf(46) != -1) {
                        spannableStringBuilder.append((CharSequence) qf6.Z(2131754885, t.substring(t.lastIndexOf(46) + 1).toUpperCase(Locale.ROOT)));
                    }
                }
                rq9Var = md2Var.T5.y2;
                if (rq9Var == null && !rq9Var.g.isEmpty()) {
                    ArrayList arrayList14 = md2Var.T5.y2.g;
                    int size7 = arrayList14.size();
                    int i43 = 0;
                    while (i43 < size7) {
                        Object obj7 = arrayList14.get(i43);
                        i43++;
                        np9 np9Var2 = (np9) obj7;
                        if (np9Var2.T()) {
                            int length3 = spannableStringBuilder.length();
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            np9Var2.l(spannableStringBuilder2);
                            ArrayList arrayList15 = arrayList14;
                            CharSequence z9 = np9Var2.z();
                            int i44 = size7;
                            CharSequence text = (!np9Var2.x || (staticLayout = np9Var2.d) == null) ? null : staticLayout.getText();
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
                } else if (!TextUtils.isEmpty(md2Var.T5.v)) {
                    CharSequence charSequence5 = md2Var.T5.v;
                    if (charSequence5 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence5;
                        am2[] am2VarArr = (am2[]) spanned.getSpans(0, spanned.length(), am2.class);
                        if (am2VarArr != null && am2VarArr.length > 0) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence5);
                            Arrays.sort(am2VarArr, new ym(spanned, (byte) 1));
                            int length4 = am2VarArr.length;
                            int i45 = 0;
                            while (i45 < length4) {
                                am2 am2Var = am2VarArr[i45];
                                int i46 = length4;
                                int spanStart = spanned.getSpanStart(am2Var);
                                Spanned spanned2 = spanned;
                                if (spanStart >= 0) {
                                    spannableStringBuilder3.insert(spanStart, (CharSequence) (((Object) (TextUtils.isEmpty(am2Var.a) ? qf6.L0(2131754893) : qf6.Z(2131754892, r87.b(am2Var.a)))) + ". "));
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
                if (md2Var.N1 != null && (((b = md2Var.M1) == 1 || b == 2 || b == 4) && md2Var.R3 == 1 && md2Var.D3 != null)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (md2Var.T5.o4()) {
                        str4 = "AccDescrDownloadProgress";
                        i6 = 2131754884;
                    } else {
                        str4 = "AccDescrUploadProgress";
                        i6 = 2131754737;
                    }
                    spannableStringBuilder.append((CharSequence) qf6.Y(i6, str4, pl.j0(md2Var.T5.H0, false, false), pl.j0(md2Var.A1, false, false)));
                }
                if (!md2Var.T5.J3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) qf6.Y(2131754827, "AccDescrMusicInfo", md2Var.T5.x1(true), md2Var.T5.z1(true)));
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) qf6.z((int) md2Var.T5.M0()));
                } else if (md2Var.T5.P4() || md2Var.Ob) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) qf6.z((int) md2Var.T5.M0()));
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (md2Var.T5.S2()) {
                        spannableStringBuilder.append((CharSequence) qf6.M0(2131754833, "AccDescrMsgNotPlayed"));
                    } else {
                        spannableStringBuilder.append((CharSequence) qf6.M0(2131754832, "AccDescrMsgPlayed"));
                    }
                }
                if (md2Var.m5 != null) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) md2Var.m5.question.text);
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (md2Var.a5) {
                        M0 = qf6.M0(2131750647, "FinalResults");
                    } else {
                        TLRPC.Poll poll2 = md2Var.m5;
                        boolean z10 = poll2.quiz;
                        boolean z11 = poll2.public_voters;
                        M0 = z10 ? z11 ? qf6.M0(2131746159, "QuizPoll") : qf6.M0(2131754233, "AnonymousQuizPoll") : z11 ? qf6.M0(2131746302, "PublicPoll") : qf6.M0(2131754234, "AnonymousPoll");
                    }
                    spannableStringBuilder.append((CharSequence) M0);
                }
                if (md2Var.N1 != null) {
                    if (md2Var.M1 == 4) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) qf6.z((int) md2Var.T5.M0()));
                    }
                    if (md2Var.R3 == 0 || md2Var.M1 == 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) pl.j0(md2Var.N1.size, false, false));
                    }
                }
                if (!md2Var.T5.T4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(md2Var.T5.j2());
                } else if (u87.o1(md2Var.T5.k) != null && !TextUtils.isEmpty(md2Var.T5.z)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(md2Var.T5.z);
                }
                if (md2Var.T5.O3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) qf6.Y(2131754784, "AccDescrReceivedDate", qf6.M0(2131743749, "TodayAt") + " " + ((Object) md2Var.U9)));
                } else if (md2Var.T5.q4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (md2Var.T5.r1) {
                        spannableStringBuilder.append((CharSequence) qf6.Y(2131754776, "AccDescrScheduledDate", md2Var.U9));
                    } else {
                        spannableStringBuilder.append((CharSequence) qf6.Y(2131754760, "AccDescrSentDate", qf6.M0(2131743749, "TodayAt") + " " + ((Object) md2Var.U9)));
                        spannableStringBuilder.append((CharSequence) ", ");
                        if (md2Var.T5.F4()) {
                            str3 = "AccDescrMsgUnread";
                            i5 = 2131754828;
                        } else {
                            str3 = "AccDescrMsgRead";
                            i5 = 2131754831;
                        }
                        spannableStringBuilder.append((CharSequence) qf6.M0(i5, str3));
                    }
                } else if (md2Var.T5.o4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) qf6.M0(2131754830, "AccDescrMsgSending"));
                    RadialProgress2 radialProgress2 = md2Var.Q0;
                    float f6 = (radialProgress2.c ? radialProgress2.j : radialProgress2.i).w;
                    if (f6 > 0.0f) {
                        spannableStringBuilder.append((CharSequence) Integer.toString(Math.round(f6 * 100.0f))).append((CharSequence) "%");
                    }
                } else if (md2Var.T5.n4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) qf6.M0(2131754829, "AccDescrMsgSendingError"));
                }
                if (md2Var.getRepliesCount() > 0 && !md2Var.A7) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) qf6.G(md2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
                }
                tL_messageReactions = md2Var.T5.k.reactions;
                if (tL_messageReactions != null && (arrayList6 = tL_messageReactions.results) != null) {
                    String str5 = "";
                    if (arrayList6.size() != 1) {
                        TLRPC.ReactionCount reactionCount = md2Var.T5.k.reactions.results.get(0);
                        TLRPC.Reaction reaction = reactionCount.reaction;
                        String str6 = reaction instanceof TLRPC.TL_reactionEmoji ? ((TLRPC.TL_reactionEmoji) reaction).emoticon : "";
                        int i47 = reactionCount.count;
                        if (i47 == 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            ArrayList<TLRPC.MessagePeerReaction> arrayList16 = md2Var.T5.k.reactions.recent_reactions;
                            if (arrayList16 == null || arrayList16.size() != 1 || (messagePeerReaction = md2Var.T5.k.reactions.recent_reactions.get(0)) == null) {
                                z6 = false;
                            } else {
                                TLRPC.User X1 = ah7.s1(md2Var.d6).X1(Long.valueOf(u87.C1(messagePeerReaction.peer_id)));
                                z6 = mhc.D(X1);
                                if (X1 != null) {
                                    str5 = mhc.j(X1);
                                }
                            }
                            if (z6) {
                                spannableStringBuilder.append((CharSequence) qf6.Y(2131754720, "AccDescrYouReactedWith", str6));
                            } else {
                                spannableStringBuilder.append((CharSequence) qf6.Y(2131754786, "AccDescrReactedWith", str5, str6));
                            }
                        } else if (i47 > 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            spannableStringBuilder.append((CharSequence) qf6.G(reactionCount.count, "AccDescrNumberOfPeopleReactions", str6));
                        }
                    } else {
                        spannableStringBuilder.append((CharSequence) qf6.M0(2131746101, "Reactions")).append((CharSequence) ": ");
                        int size8 = md2Var.T5.k.reactions.results.size();
                        int i48 = 0;
                        while (i48 < size8) {
                            TLRPC.ReactionCount reactionCount2 = md2Var.T5.k.reactions.results.get(i48);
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
                if ((md2Var.T5.k.flags & 1024) == 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i4 = 0;
                    spannableStringBuilder.append((CharSequence) qf6.G(md2Var.T5.k.views, "AccDescrNumberOfViews", new Object[0]));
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
                md2Var.P2 = spannableStringBuilder;
                md2Var.Q2 = z5;
                md2Var.R2 = z8;
                md2Var.S2 = j2;
                if (Build.VERSION.SDK_INT < 24) {
                }
                accessibilityNodeInfo2.setEnabled(true);
                collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, qf6.M0(2131754932, "AccActionMessageOptions")));
                int iconForCurrentState2 = md2Var.getIconForCurrentState();
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState2 != 0 ? iconForCurrentState2 != 1 ? iconForCurrentState2 != 2 ? iconForCurrentState2 != 3 ? iconForCurrentState2 != 5 ? md2Var.T5.D == 16 ? qf6.M0(2131752606, "CallAgain") : null : qf6.M0(2131754929, "AccActionOpenFile") : qf6.M0(2131754937, "AccActionCancelDownload") : qf6.M0(2131754934, "AccActionDownload") : qf6.M0(2131754926, "AccActionPause") : qf6.M0(2131754925, "AccActionPlay")));
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, qf6.M0(2131754933, "AccActionEnterSelectionMode")));
                if (md2Var.getMiniIconForCurrentState() == 2) {
                }
                if (!md2Var.Y8) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, qf6.M0(2131743965, "SummaryTitle")));
                arrayList7 = md2Var.T5.B2;
                if (arrayList7 != null) {
                }
                if (!md2Var.T5.P4()) {
                }
                md2Var.I4.f(accessibilityNodeInfo2);
                if (md2Var.L4) {
                    accessibilityNodeInfo2.addChild(md2Var, 493);
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                size = arrayList3.size();
                int i382 = 0;
                i7 = 0;
                while (i7 < size) {
                }
                if (md2Var.u5) {
                    accessibilityNodeInfo2.addChild(md2Var, 495);
                }
                size2 = arrayList5.size();
                int i392 = 0;
                i8 = 0;
                while (i8 < size2) {
                }
                if (md2Var.u2) {
                    accessibilityNodeInfo2.addChild(md2Var, 499);
                }
                nd2Var = md2Var.w2;
                if (nd2Var != null) {
                    accessibilityNodeInfo2.addChild(md2Var, 492);
                    arrayList8 = md2Var.w2.g;
                    if (arrayList8 != null) {
                        ArrayList arrayList132 = md2Var.w2.g;
                        size3 = arrayList132.size();
                        i10 = 0;
                        while (i10 < size3) {
                        }
                    }
                }
                if (md2Var.q7 != null) {
                }
                b2 = md2Var.U8;
                if (b2 != 1) {
                }
                accessibilityNodeInfo2.addChild(md2Var, 498);
                if (md2Var.T7 != null) {
                }
                u87Var = md2Var.T5;
                if (u87Var != null) {
                    int i402 = 0;
                    while (i9 < rq9Var2.g.size()) {
                    }
                }
                if (staticLayoutArr[0] != null) {
                    accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, qf6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                }
                if (md2Var.k1) {
                }
                accessibilityNodeInfo2.setSelected(true);
                return accessibilityNodeInfo2;
            }
        }
        z5 = false;
        u87 u87Var52 = md2Var.T5;
        if (u87Var52 == null) {
        }
        u87 u87Var62 = md2Var.T5;
        if (u87Var62 == null) {
        }
        spannableStringBuilder = md2Var.P2;
        if (spannableStringBuilder == null) {
        }
        spannableStringBuilder = new SpannableStringBuilder();
        if (md2Var.i6) {
        }
        accessibilityNodeInfo = obtain2;
        arrayList5 = arrayList4;
        j2 = j;
        if (md2Var.I9) {
        }
        document = md2Var.N1;
        if (document != null) {
            t = qe4.t(document);
            if (t.indexOf(46) != -1) {
            }
        }
        rq9Var = md2Var.T5.y2;
        if (rq9Var == null) {
        }
        if (!TextUtils.isEmpty(md2Var.T5.v)) {
        }
        if (md2Var.N1 != null) {
            spannableStringBuilder.append((CharSequence) "\n");
            if (md2Var.T5.o4()) {
            }
            spannableStringBuilder.append((CharSequence) qf6.Y(i6, str4, pl.j0(md2Var.T5.H0, false, false), pl.j0(md2Var.A1, false, false)));
        }
        if (!md2Var.T5.J3()) {
        }
        if (md2Var.m5 != null) {
        }
        if (md2Var.N1 != null) {
        }
        if (!md2Var.T5.T4()) {
        }
        if (md2Var.T5.O3()) {
        }
        if (md2Var.getRepliesCount() > 0) {
            spannableStringBuilder.append((CharSequence) "\n");
            spannableStringBuilder.append((CharSequence) qf6.G(md2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
        }
        tL_messageReactions = md2Var.T5.k.reactions;
        if (tL_messageReactions != null) {
            String str52 = "";
            if (arrayList6.size() != 1) {
            }
        }
        if ((md2Var.T5.k.flags & 1024) == 0) {
        }
        spannableStringBuilder.append((CharSequence) "\n");
        while (r6 < r5) {
        }
        md2Var.P2 = spannableStringBuilder;
        md2Var.Q2 = z5;
        md2Var.R2 = z8;
        md2Var.S2 = j2;
        if (Build.VERSION.SDK_INT < 24) {
        }
        accessibilityNodeInfo2.setEnabled(true);
        collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
        if (collectionItemInfo != null) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, qf6.M0(2131754932, "AccActionMessageOptions")));
        int iconForCurrentState22 = md2Var.getIconForCurrentState();
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState22 != 0 ? iconForCurrentState22 != 1 ? iconForCurrentState22 != 2 ? iconForCurrentState22 != 3 ? iconForCurrentState22 != 5 ? md2Var.T5.D == 16 ? qf6.M0(2131752606, "CallAgain") : null : qf6.M0(2131754929, "AccActionOpenFile") : qf6.M0(2131754937, "AccActionCancelDownload") : qf6.M0(2131754934, "AccActionDownload") : qf6.M0(2131754926, "AccActionPause") : qf6.M0(2131754925, "AccActionPlay")));
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, qf6.M0(2131754933, "AccActionEnterSelectionMode")));
        if (md2Var.getMiniIconForCurrentState() == 2) {
        }
        if (!md2Var.Y8) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, qf6.M0(2131743965, "SummaryTitle")));
        arrayList7 = md2Var.T5.B2;
        if (arrayList7 != null) {
        }
        if (!md2Var.T5.P4()) {
        }
        md2Var.I4.f(accessibilityNodeInfo2);
        if (md2Var.L4) {
        }
        if (Build.VERSION.SDK_INT < 24) {
        }
        size = arrayList3.size();
        int i3822 = 0;
        i7 = 0;
        while (i7 < size) {
        }
        if (md2Var.u5) {
        }
        size2 = arrayList5.size();
        int i3922 = 0;
        i8 = 0;
        while (i8 < size2) {
        }
        if (md2Var.u2) {
        }
        nd2Var = md2Var.w2;
        if (nd2Var != null) {
        }
        if (md2Var.q7 != null) {
        }
        b2 = md2Var.U8;
        if (b2 != 1) {
        }
        accessibilityNodeInfo2.addChild(md2Var, 498);
        if (md2Var.T7 != null) {
        }
        u87Var = md2Var.T5;
        if (u87Var != null) {
        }
        if (staticLayoutArr[0] != null) {
        }
        if (md2Var.k1) {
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
        gd2 gd2Var;
        uc2 uc2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        boolean V;
        CharSequence E;
        md2 md2Var = this.a;
        if (i == -1) {
            md2Var.performAccessibilityAction(i2, bundle);
            return true;
        }
        if (i2 == 64) {
            md2Var.l3(i, 32768, null);
            return true;
        }
        if (i2 == 16) {
            if (i == 5000) {
                gd2 gd2Var2 = md2Var.ib;
                if (gd2Var2 != null) {
                    gd2Var2.W(md2Var, md2Var.za, 0.0f, 0.0f);
                    return true;
                }
            } else if (i >= 6000) {
                int[] iArr = {0};
                np9 b = b(iArr, i);
                if (b != null) {
                    int i3 = iArr[0];
                    CheckBoxBase checkBoxBase = b.r;
                    if (checkBoxBase == null || i3 != 0) {
                        V = b.V(i3 - (checkBoxBase == null ? 0 : 1), md2Var);
                    } else if (b.p()) {
                        b.f0();
                        V = true;
                    } else {
                        V = false;
                    }
                    if (V) {
                        md2Var.l3(i, 1, null);
                        int i4 = iArr[0];
                        if (b.r == null || i4 != 0) {
                            E = b.E();
                        } else {
                            E = qf6.M0(b.H() ? 2131754898 : 2131754825, null);
                        }
                        pl.i2(E);
                        return true;
                    }
                }
            } else if (i >= 3000) {
                ClickableSpan a = a(i, true);
                if (a != null) {
                    md2Var.ib.L(md2Var, a, false);
                    md2Var.l3(i, 1, null);
                    return true;
                }
            } else {
                if (i < 2000) {
                    if (i >= 1000) {
                        int i5 = i - 1000;
                        if (i5 < md2Var.L5.size()) {
                            up0 up0Var = (up0) md2Var.L5.get(i5);
                            gd2 gd2Var3 = md2Var.ib;
                            if (gd2Var3 != null && !up0Var.m) {
                                gr0 gr0Var = up0Var.j;
                                if (gr0Var != null) {
                                    gd2Var3.y1(md2Var, gr0Var);
                                } else {
                                    TL_keyboard.KeyboardInlineButton keyboardInlineButton = up0Var.i;
                                    if (keyboardInlineButton != null) {
                                        gd2Var3.I0(md2Var, keyboardInlineButton);
                                    }
                                }
                            }
                            md2Var.l3(i, 1, null);
                            return true;
                        }
                    } else if (i >= 500) {
                        int i6 = i - 500;
                        if (i6 < md2Var.T4.size()) {
                            ld2 ld2Var = (ld2) md2Var.T4.get(i6);
                            if (md2Var.ib != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(ld2Var.s);
                                md2Var.ib.b1(md2Var, arrayList, -1, 0, 0);
                            }
                            md2Var.l3(i, 1, null);
                            return true;
                        }
                    } else {
                        if (i == 495) {
                            md2Var.G0();
                            return true;
                        }
                        if (i == 499) {
                            gd2 gd2Var4 = md2Var.ib;
                            if (gd2Var4 != null) {
                                gd2Var4.q1(md2Var, md2Var.y2);
                                return true;
                            }
                        } else if (i == 492) {
                            gd2 gd2Var5 = md2Var.ib;
                            if (gd2Var5 != null) {
                                gd2Var5.q1(md2Var, 5);
                                return true;
                            }
                        } else if (i == 491) {
                            gd2 gd2Var6 = md2Var.ib;
                            if (gd2Var6 != null) {
                                gd2Var6.q1(md2Var, 5);
                                return true;
                            }
                        } else if (i == 490) {
                            gd2 gd2Var7 = md2Var.ib;
                            if (gd2Var7 != null) {
                                gd2Var7.q1(md2Var, 31);
                                return true;
                            }
                        } else if (i == 489) {
                            gd2 gd2Var8 = md2Var.ib;
                            if (gd2Var8 != null) {
                                gd2Var8.q1(md2Var, 30);
                                return true;
                            }
                        } else if (i == 498) {
                            gd2 gd2Var9 = md2Var.ib;
                            if (gd2Var9 != null) {
                                gd2Var9.Z0(md2Var);
                                return true;
                            }
                        } else if (i == 497) {
                            if (md2Var.ib != null) {
                                if (md2Var.r6 && !md2Var.p6) {
                                    TLRPC.MessageReplyHeader messageReplyHeader2 = md2Var.T5.k.reply_to;
                                }
                                if (md2Var.T5.C2() || md2Var.P7 || ((message = md2Var.T5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null)) {
                                    md2Var.ib.H(md2Var, md2Var.T5.O1(), 0.0f, 0.0f, false);
                                    return true;
                                }
                            }
                        } else if (i == 494) {
                            gd2 gd2Var10 = md2Var.ib;
                            if (gd2Var10 != null) {
                                TLRPC.Chat chat = md2Var.Ka;
                                if (chat != null) {
                                    gd2Var10.T1(md2Var, chat, md2Var.T5.k.fwd_from.channel_post, md2Var.h1, md2Var.i1, false);
                                    return true;
                                }
                                TLRPC.User user = md2Var.Ia;
                                if (user != null) {
                                    gd2Var10.W(md2Var, user, md2Var.h1, md2Var.i1);
                                    return true;
                                }
                                if (md2Var.La != null) {
                                    gd2Var10.N0(md2Var);
                                    return true;
                                }
                            }
                        } else if (i == 496) {
                            gd2 gd2Var11 = md2Var.ib;
                            if (gd2Var11 != null) {
                                if (md2Var.x6) {
                                    gd2Var11.Z0(md2Var);
                                    return true;
                                }
                                gd2Var11.C0(md2Var);
                                return true;
                            }
                        } else if (i == 493 && (uc2Var = md2Var.M4) != null) {
                            uc2Var.t();
                            return true;
                        }
                    }
                    return false;
                }
                ClickableSpan a2 = a(i, false);
                if (a2 != null) {
                    md2Var.ib.L(md2Var, a2, false);
                    md2Var.l3(i, 1, null);
                    return true;
                }
            }
        } else if (i2 == 32) {
            ClickableSpan a3 = a(i, i >= 3000);
            if (a3 != null && (gd2Var = md2Var.ib) != null) {
                gd2Var.L(md2Var, a3, true);
                md2Var.l3(i, 2, null);
            }
        }
        return true;
    }
}
