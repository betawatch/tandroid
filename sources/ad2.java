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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ad2 extends AccessibilityNodeProvider {
    public final td2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public ad2(td2 td2Var) {
        this.a = td2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i == 5000) {
            return null;
        }
        td2 td2Var = this.a;
        if (z) {
            int i2 = i - 3000;
            CharSequence charSequence = td2Var.S5.z;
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
        CharSequence charSequence2 = td2Var.S5.v;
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

    public final qr9 b(int[] iArr, int i) {
        us9 us9Var;
        ca7 ca7Var = this.a.S5;
        if (ca7Var == null || (us9Var = ca7Var.y2) == null) {
            return null;
        }
        ArrayList arrayList = us9Var.g;
        int i2 = i - 6000;
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            qr9 qr9Var = (qr9) arrayList.get(i4);
            if (qr9Var.T()) {
                int D = qr9Var.D() + (qr9Var.r == null ? 0 : 1) + i3;
                if (i2 < D) {
                    iArr[0] = i2 - i3;
                    return qr9Var;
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
        us9 us9Var;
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
        ud2 ud2Var;
        byte b2;
        ca7 ca7Var;
        us9 us9Var2;
        int i9;
        RectF rectF;
        ArrayList arrayList8;
        int size3;
        int i10;
        int[] iArr = {0, 0};
        td2 td2Var = this.a;
        td2Var.getLocationOnScreen(iArr);
        ArrayList arrayList9 = td2Var.S4;
        ArrayList arrayList10 = td2Var.K5;
        StaticLayout[] staticLayoutArr2 = td2Var.F9;
        SparseArray sparseArray = td2Var.Mb;
        if (i != -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setSource(td2Var, i);
            obtain.setParent(td2Var);
            obtain.setPackageName(td2Var.getContext().getPackageName());
            Rect rect = this.d;
            if (i == 5000) {
                TLRPC.User user = td2Var.ya;
                if (user != null) {
                    obtain.setText(rjc.r(user));
                    float f = td2Var.v9;
                    int i11 = (int) f;
                    float f2 = td2Var.w9;
                    rect.set(i11, (int) f2, (int) (f + td2Var.t9), (int) (f2 + (td2Var.j9 != null ? r4.getHeight() : 10)));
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
                qr9 b3 = b(iArr2, i);
                if (b3 != null) {
                    obtain.setText(b3.y(iArr2[0]));
                    b3.x(iArr2[0], rect);
                    rect.offset(td2Var.n0, td2Var.t0);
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
                CharSequence charSequence = td2Var.S5.z;
                if ((charSequence instanceof Spannable) && td2Var.o3 != null) {
                    Spannable spannable = (Spannable) charSequence;
                    ClickableSpan a = a(i, false);
                    if (a != null) {
                        int[] b22 = td2.b2(spannable, a);
                        obtain.setText(spannable.subSequence(b22[0], b22[1]).toString());
                        ArrayList arrayList11 = td2Var.o3.f;
                        int size4 = arrayList11.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size4) {
                                z4 = true;
                                break;
                            }
                            Object obj = arrayList11.get(i13);
                            i13++;
                            z97 z97Var = (z97) obj;
                            int length = z97Var.e.getText().length();
                            int i14 = z97Var.n;
                            int[] iArr3 = iArr;
                            int i15 = b22[0];
                            if (i14 <= i15) {
                                int i16 = length + i14;
                                int i17 = b22[1];
                                if (i16 >= i17) {
                                    z97Var.e.getSelectionPath(i15 - i14, i17 - i14, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) z97Var.r(td2Var.o3.f, td2Var.xb));
                                    rect.offset(td2Var.n0, td2Var.t0);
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
                CharSequence charSequence2 = td2Var.S5.v;
                if (charSequence2 instanceof Spannable) {
                    Spannable spannable2 = (Spannable) charSequence2;
                    ClickableSpan a2 = a(i, false);
                    if (a2 != null) {
                        int[] b23 = td2.b2(spannable2, a2);
                        obtain.setText(spannable2.subSequence(b23[0], b23[1]).toString());
                        ArrayList arrayList12 = td2Var.S5.B2;
                        int size5 = arrayList12.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size5) {
                                z3 = true;
                                break;
                            }
                            Object obj2 = arrayList12.get(i18);
                            i18++;
                            z97 z97Var2 = (z97) obj2;
                            int length2 = z97Var2.e.getText().length();
                            int i19 = z97Var2.n;
                            int i20 = b23[0];
                            if (i19 <= i20) {
                                int i21 = length2 + i19;
                                arrayList2 = arrayList12;
                                int i22 = b23[1];
                                if (i21 >= i22) {
                                    z97Var2.e.getSelectionPath(i20 - i19, i22 - i19, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) z97Var2.r(td2Var.S5.B2, td2Var.xb));
                                    rect.offset(td2Var.n0, td2Var.t0);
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
                        float f4 = td2Var.M5;
                        int i25 = fq0Var.d;
                        rect.set((int) (f3 * f4), i25, (int) ((f3 + fq0Var.e) * f4), fq0Var.f + i25);
                        rect.offset(td2Var.S5.P3() ? (td2Var.getMeasuredWidth() - td2Var.getWidthForButtons()) - am.M(10.0f) : td2Var.P6 + am.M(td2Var.E6 ? 1.0f : 7.0f), td2Var.g7);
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
                    sd2 sd2Var = (sd2) arrayList9.get(i26);
                    StringBuilder sb = new StringBuilder(sd2Var.p.getText());
                    if (td2Var.Y4) {
                        obtain.setSelected(sd2Var.i);
                        sb.append(", ");
                        sb.append(sd2Var.d);
                        sb.append("%");
                        TLRPC.Poll poll = td2Var.l5;
                        if (poll != null && poll.quiz && (sd2Var.i || sd2Var.l)) {
                            sb.append(", ");
                            if (sd2Var.l) {
                                str2 = "AccDescrQuizCorrectAnswer";
                                i3 = 2131754791;
                            } else {
                                str2 = "AccDescrQuizIncorrectAnswer";
                                i3 = 2131754789;
                            }
                            sb.append(jh6.M0(i3, str2));
                        }
                    } else {
                        obtain.setClassName("android.widget.Button");
                    }
                    obtain.setText(sb);
                    obtain.setEnabled(true);
                    obtain.addAction(16);
                    int i27 = sd2Var.b + td2Var.jb;
                    int M = td2Var.d7 - am.M(76.0f);
                    int i28 = sd2Var.a;
                    rect.set(i28, i27, M + i28, sd2Var.c + i27);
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
                obtain.setText(jh6.L0(2131754790));
                obtain.addAction(16);
                rect.set(td2Var.q5 - am.M(8.0f), td2Var.r5 - am.M(8.0f), am.M(32.0f) + td2Var.q5, am.M(32.0f) + td2Var.r5);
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
                StaticLayout staticLayout2 = td2Var.q2;
                if (staticLayout2 != null) {
                    obtain.setText(staticLayout2.getText());
                }
                obtain.addAction(16);
                td2Var.L2.round(rect);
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
                StaticLayout staticLayout3 = td2Var.n2;
                if (staticLayout3 != null) {
                    obtain.setText(staticLayout3.getText());
                }
                obtain.addAction(16);
                td2Var.u2.round(rect);
                ud2 ud2Var2 = td2Var.v2;
                if (ud2Var2 != null && (arrayList = ud2Var2.g) != null && arrayList.size() > 1) {
                    pd2 pd2Var = (pd2) td2Var.v2.g.get(0);
                    if (!pd2Var.e.isEmpty()) {
                        rect.set(rect.left, rect.top, rect.right, (int) (rect.bottom - pd2Var.e.height()));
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
                        if (td2Var.K2(td2Var.S5)) {
                            obtain.setContentDescription(jh6.M0(2131754814, "AccDescrOpenChat"));
                        } else {
                            obtain.setContentDescription(jh6.M0(2131745109, "ShareFile"));
                        }
                        obtain.addAction(16);
                        int i30 = (int) td2Var.f9;
                        rect.set(i30, (int) td2Var.g9, am.M(40.0f) + i30, am.M(32.0f) + ((int) td2Var.g9));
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
                        StringBuilder sb2 = new StringBuilder(jh6.M0(2131745919, "Reply"));
                        sb2.append(", ");
                        StaticLayout staticLayout4 = td2Var.S7;
                        if (staticLayout4 != null) {
                            sb2.append(staticLayout4.getText());
                            sb2.append(", ");
                        }
                        StaticLayout staticLayout5 = td2Var.T7;
                        if (staticLayout5 != null) {
                            sb2.append(staticLayout5.getText());
                        }
                        obtain.setContentDescription(sb2.toString());
                        obtain.addAction(16);
                        int i31 = td2Var.W7;
                        rect.set(i31, td2Var.X7, Math.max(td2Var.Z7, td2Var.b8) + i31, td2Var.X7 + ((int) td2Var.Y7));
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
                        float f5 = td2Var.I9;
                        float[] fArr = td2Var.L9;
                        int min = (int) Math.min(f5 - fArr[0], f5 - fArr[1]);
                        int i33 = td2Var.J9;
                        rect.set(min, i33, td2Var.G9 + min, td2Var.K9 + i33);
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
                        int repliesCount = td2Var.getRepliesCount();
                        ca7 ca7Var2 = td2Var.S5;
                        if (ca7Var2 == null || ca7Var2.R5() || td2Var.S5.H2()) {
                            S = (td2Var.w6 || repliesCount <= 0) ? null : jh6.S(null, repliesCount);
                        } else if (td2Var.w6) {
                            S = jh6.M0(2131743123, "ViewInChat");
                        } else {
                            S = repliesCount == 0 ? jh6.M0(2131748735, "LeaveAComment") : jh6.G(repliesCount, "CommentsCount", new Object[0]);
                        }
                        if (S != null) {
                            obtain.setText(S);
                        }
                        obtain.addAction(16);
                        rect.set(td2Var.A7);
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
                        if (td2Var.S5.T4()) {
                            str = "AccActionCloseTranscription";
                            i2 = 2131754935;
                        } else {
                            str = "AccActionOpenTranscription";
                            i2 = 2131754927;
                        }
                        obtain.setText(jh6.M0(i2, str));
                        obtain.addAction(16);
                        if (td2Var.L4 != null) {
                            rect.set((int) td2Var.G1().b, (int) td2Var.G1().c, (int) (td2Var.G1().b + td2Var.L4.G()), (int) (td2Var.G1().c + td2Var.L4.j()));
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
                    ud2 ud2Var3 = td2Var.v2;
                    if (ud2Var3 == null || i34 >= ud2Var3.g.size()) {
                        break;
                    }
                    pd2 pd2Var2 = (pd2) td2Var.v2.g.get(i34);
                    if (pd2Var2.a == b4) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        StaticLayout staticLayout6 = pd2Var2.d;
                        if (staticLayout6 != null) {
                            obtain.setText(staticLayout6.getText());
                        }
                        obtain.addAction(16);
                        pd2Var2.e.round(rect);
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
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(td2Var);
        td2Var.onInitializeAccessibilityNodeInfo(obtain2);
        ca7 ca7Var3 = td2Var.S5;
        if (ca7Var3 != null && ca7Var3.O3()) {
            ca7 ca7Var4 = td2Var.S5;
            if (!ca7Var4.r1 && ca7Var4.F4()) {
                z5 = true;
                ca7 ca7Var5 = td2Var.S5;
                boolean z8 = ca7Var5 == null && ca7Var5.S2();
                ca7 ca7Var6 = td2Var.S5;
                j = ca7Var6 == null ? ca7Var6.H0 : 0L;
                spannableStringBuilder = td2Var.O2;
                if (spannableStringBuilder == null) {
                    staticLayoutArr = staticLayoutArr2;
                    if (td2Var.P2 == z5 && td2Var.Q2 == z8) {
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList10;
                        if (td2Var.R2 == j) {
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
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, jh6.M0(2131754932, "AccActionMessageOptions")));
                            int iconForCurrentState = td2Var.getIconForCurrentState();
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 0 ? iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? iconForCurrentState != 5 ? td2Var.S5.D == 16 ? jh6.M0(2131752608, "CallAgain") : null : jh6.M0(2131754929, "AccActionOpenFile") : jh6.M0(2131754937, "AccActionCancelDownload") : jh6.M0(2131754934, "AccActionDownload") : jh6.M0(2131754926, "AccActionPause") : jh6.M0(2131754925, "AccActionPlay")));
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, jh6.M0(2131754933, "AccActionEnterSelectionMode")));
                            if (td2Var.getMiniIconForCurrentState() == 2) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_small_button, jh6.M0(2131754934, "AccActionDownload")));
                            }
                            if (!td2Var.X8 || td2Var.u8) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, jh6.M0(2131743900, "SummaryTitle")));
                            }
                            arrayList7 = td2Var.S5.B2;
                            if (arrayList7 != null) {
                                int size6 = arrayList7.size();
                                int i35 = 0;
                                while (true) {
                                    if (i35 >= size6) {
                                        break;
                                    }
                                    Object obj3 = arrayList7.get(i35);
                                    i35++;
                                    if (((z97) obj3).O) {
                                        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_copy_code, jh6.M0(2131751724, "CopyCode")));
                                        break;
                                    }
                                }
                            }
                            if ((!td2Var.S5.P4() || td2Var.S5.h4() || td2Var.S5.J3()) && MediaController.y().I(td2Var.S5)) {
                                td2Var.H4.f(accessibilityNodeInfo2);
                            }
                            if (td2Var.K4 && td2Var.L4 != null) {
                                accessibilityNodeInfo2.addChild(td2Var, 493);
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                                if (td2Var.h6 && td2Var.ya != null && !td2Var.S5.O3()) {
                                    accessibilityNodeInfo2.addChild(td2Var, 5000);
                                }
                                CharSequence charSequence3 = td2Var.S5.v;
                                if (charSequence3 instanceof Spannable) {
                                    Spannable spannable3 = (Spannable) charSequence3;
                                    int i36 = 0;
                                    for (CharacterStyle characterStyle : (CharacterStyle[]) spannable3.getSpans(0, spannable3.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(td2Var, i36 + 2000);
                                        i36++;
                                    }
                                }
                                CharSequence charSequence4 = td2Var.S5.z;
                                if ((charSequence4 instanceof Spannable) && td2Var.o3 != null) {
                                    Spannable spannable4 = (Spannable) charSequence4;
                                    int i37 = 0;
                                    for (CharacterStyle characterStyle2 : (CharacterStyle[]) spannable4.getSpans(0, spannable4.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(td2Var, i37 + 3000);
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
                                accessibilityNodeInfo2.addChild(td2Var, i38 + 1000);
                                i38++;
                            }
                            if (td2Var.t5 && td2Var.q5 != -1 && td2Var.S5.T3()) {
                                accessibilityNodeInfo2.addChild(td2Var, 495);
                            }
                            size2 = arrayList5.size();
                            int i39 = 0;
                            i8 = 0;
                            while (i8 < size2) {
                                Object obj5 = arrayList5.get(i8);
                                i8++;
                                accessibilityNodeInfo2.addChild(td2Var, i39 + 500);
                                i39++;
                            }
                            if (td2Var.t2 && !td2Var.L2.isEmpty()) {
                                accessibilityNodeInfo2.addChild(td2Var, 499);
                            }
                            ud2Var = td2Var.v2;
                            if (ud2Var != null && ud2Var.b && (rectF = td2Var.u2) != null && !rectF.isEmpty()) {
                                accessibilityNodeInfo2.addChild(td2Var, 492);
                                arrayList8 = td2Var.v2.g;
                                if (arrayList8 != null && arrayList8.size() > 1) {
                                    ArrayList arrayList13 = td2Var.v2.g;
                                    size3 = arrayList13.size();
                                    i10 = 0;
                                    while (i10 < size3) {
                                        Object obj6 = arrayList13.get(i10);
                                        i10++;
                                        pd2 pd2Var3 = (pd2) obj6;
                                        if (td2Var.v2.d && pd2Var3.a == 5 && !pd2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(td2Var, 491);
                                        }
                                        if (td2Var.v2.e && pd2Var3.a == 31 && !pd2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(td2Var, 490);
                                        }
                                        if (td2Var.v2.c && pd2Var3.a == 30 && !pd2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(td2Var, 489);
                                        }
                                    }
                                }
                            }
                            if (td2Var.p7 != null) {
                                accessibilityNodeInfo2.addChild(td2Var, 496);
                            }
                            b2 = td2Var.T8;
                            if (b2 != 1 || b2 == 2) {
                                accessibilityNodeInfo2.addChild(td2Var, 498);
                            }
                            if (td2Var.S7 != null) {
                                accessibilityNodeInfo2.addChild(td2Var, 497);
                            }
                            ca7Var = td2Var.S5;
                            if (ca7Var != null && (us9Var2 = ca7Var.y2) != null) {
                                int i40 = 0;
                                for (i9 = 0; i9 < us9Var2.g.size(); i9++) {
                                    qr9 qr9Var = (qr9) us9Var2.g.get(i9);
                                    if (qr9Var.T()) {
                                        int D = qr9Var.D() + (qr9Var.r == null ? 0 : 1);
                                        for (int i41 = 0; i41 < D; i41++) {
                                            accessibilityNodeInfo2.addChild(td2Var, i40 + 6000 + i41);
                                        }
                                        i40 += D;
                                    }
                                }
                            }
                            if (staticLayoutArr[0] != null && staticLayoutArr[1] != null) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, jh6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                            }
                            if (td2Var.j1 && td2Var.getBackground() == null) {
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
                if (td2Var.h6 || td2Var.ya == null || td2Var.S5.O3()) {
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    j2 = j;
                } else {
                    spannableStringBuilder.append((CharSequence) rjc.r(td2Var.ya));
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    spannableStringBuilder.setSpan(new zc2(this, td2Var.ya), 0, spannableStringBuilder.length(), 33);
                    CharSequence adminAccessibilityText = td2Var.getAdminAccessibilityText();
                    if (TextUtils.isEmpty(adminAccessibilityText)) {
                        j2 = j;
                    } else if (td2Var.n9) {
                        j2 = j;
                        spannableStringBuilder.append(' ').append((CharSequence) jh6.Z(td2Var.l9 ? 2131754722 : 2131754721, adminAccessibilityText));
                    } else {
                        j2 = j;
                        spannableStringBuilder.append((CharSequence) ", ").append(adminAccessibilityText);
                    }
                    spannableStringBuilder.append('\n');
                }
                if (td2Var.H9) {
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
                document = td2Var.M1;
                if (document != null && td2Var.L1 == 1) {
                    t = gf4.t(document);
                    if (t.indexOf(46) != -1) {
                        spannableStringBuilder.append((CharSequence) jh6.Z(2131754885, t.substring(t.lastIndexOf(46) + 1).toUpperCase(Locale.ROOT)));
                    }
                }
                us9Var = td2Var.S5.y2;
                if (us9Var == null && !us9Var.g.isEmpty()) {
                    ArrayList arrayList14 = td2Var.S5.y2.g;
                    int size7 = arrayList14.size();
                    int i43 = 0;
                    while (i43 < size7) {
                        Object obj7 = arrayList14.get(i43);
                        i43++;
                        qr9 qr9Var2 = (qr9) obj7;
                        if (qr9Var2.T()) {
                            int length3 = spannableStringBuilder.length();
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            qr9Var2.l(spannableStringBuilder2);
                            ArrayList arrayList15 = arrayList14;
                            CharSequence z9 = qr9Var2.z();
                            int i44 = size7;
                            CharSequence text = (!qr9Var2.x || (staticLayout = qr9Var2.d) == null) ? null : staticLayout.getText();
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
                } else if (!TextUtils.isEmpty(td2Var.S5.v)) {
                    CharSequence charSequence5 = td2Var.S5.v;
                    if (charSequence5 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence5;
                        im2[] im2VarArr = (im2[]) spanned.getSpans(0, spanned.length(), im2.class);
                        if (im2VarArr != null && im2VarArr.length > 0) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence5);
                            Arrays.sort(im2VarArr, new jn(spanned, (byte) 1));
                            int length4 = im2VarArr.length;
                            int i45 = 0;
                            while (i45 < length4) {
                                im2 im2Var = im2VarArr[i45];
                                int i46 = length4;
                                int spanStart = spanned.getSpanStart(im2Var);
                                Spanned spanned2 = spanned;
                                if (spanStart >= 0) {
                                    spannableStringBuilder3.insert(spanStart, (CharSequence) (((Object) (TextUtils.isEmpty(im2Var.a) ? jh6.L0(2131754893) : jh6.Z(2131754892, z97.b(im2Var.a)))) + ". "));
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
                if (td2Var.M1 != null && (((b = td2Var.L1) == 1 || b == 2 || b == 4) && td2Var.Q3 == 1 && td2Var.C3 != null)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (td2Var.S5.o4()) {
                        str4 = "AccDescrDownloadProgress";
                        i6 = 2131754884;
                    } else {
                        str4 = "AccDescrUploadProgress";
                        i6 = 2131754737;
                    }
                    spannableStringBuilder.append((CharSequence) jh6.Y(i6, str4, am.j0(td2Var.S5.H0, false, false), am.j0(td2Var.z1, false, false)));
                }
                if (!td2Var.S5.J3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) jh6.Y(2131754827, "AccDescrMusicInfo", td2Var.S5.x1(true), td2Var.S5.z1(true)));
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) jh6.z((int) td2Var.S5.M0()));
                } else if (td2Var.S5.P4() || td2Var.Nb) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) jh6.z((int) td2Var.S5.M0()));
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (td2Var.S5.S2()) {
                        spannableStringBuilder.append((CharSequence) jh6.M0(2131754833, "AccDescrMsgNotPlayed"));
                    } else {
                        spannableStringBuilder.append((CharSequence) jh6.M0(2131754832, "AccDescrMsgPlayed"));
                    }
                }
                if (td2Var.l5 != null) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) td2Var.l5.question.text);
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (td2Var.Z4) {
                        M0 = jh6.M0(2131750649, "FinalResults");
                    } else {
                        TLRPC.Poll poll2 = td2Var.l5;
                        boolean z10 = poll2.quiz;
                        boolean z11 = poll2.public_voters;
                        M0 = z10 ? z11 ? jh6.M0(2131746103, "QuizPoll") : jh6.M0(2131754233, "AnonymousQuizPoll") : z11 ? jh6.M0(2131746246, "PublicPoll") : jh6.M0(2131754234, "AnonymousPoll");
                    }
                    spannableStringBuilder.append((CharSequence) M0);
                }
                if (td2Var.M1 != null) {
                    if (td2Var.L1 == 4) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) jh6.z((int) td2Var.S5.M0()));
                    }
                    if (td2Var.Q3 == 0 || td2Var.L1 == 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) am.j0(td2Var.M1.size, false, false));
                    }
                }
                if (!td2Var.S5.T4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(td2Var.S5.j2());
                } else if (ca7.o1(td2Var.S5.k) != null && !TextUtils.isEmpty(td2Var.S5.z)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(td2Var.S5.z);
                }
                if (td2Var.S5.O3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) jh6.Y(2131754784, "AccDescrReceivedDate", jh6.M0(2131743684, "TodayAt") + " " + ((Object) td2Var.T9)));
                } else if (td2Var.S5.q4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (td2Var.S5.r1) {
                        spannableStringBuilder.append((CharSequence) jh6.Y(2131754776, "AccDescrScheduledDate", td2Var.T9));
                    } else {
                        spannableStringBuilder.append((CharSequence) jh6.Y(2131754760, "AccDescrSentDate", jh6.M0(2131743684, "TodayAt") + " " + ((Object) td2Var.T9)));
                        spannableStringBuilder.append((CharSequence) ", ");
                        if (td2Var.S5.F4()) {
                            str3 = "AccDescrMsgUnread";
                            i5 = 2131754828;
                        } else {
                            str3 = "AccDescrMsgRead";
                            i5 = 2131754831;
                        }
                        spannableStringBuilder.append((CharSequence) jh6.M0(i5, str3));
                    }
                } else if (td2Var.S5.o4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) jh6.M0(2131754830, "AccDescrMsgSending"));
                    RadialProgress2 radialProgress2 = td2Var.P0;
                    float f6 = (radialProgress2.c ? radialProgress2.j : radialProgress2.i).w;
                    if (f6 > 0.0f) {
                        spannableStringBuilder.append((CharSequence) Integer.toString(Math.round(f6 * 100.0f))).append((CharSequence) "%");
                    }
                } else if (td2Var.S5.n4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) jh6.M0(2131754829, "AccDescrMsgSendingError"));
                }
                if (td2Var.getRepliesCount() > 0 && !td2Var.z7) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) jh6.G(td2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
                }
                tL_messageReactions = td2Var.S5.k.reactions;
                if (tL_messageReactions != null && (arrayList6 = tL_messageReactions.results) != null) {
                    String str5 = "";
                    if (arrayList6.size() != 1) {
                        TLRPC.ReactionCount reactionCount = td2Var.S5.k.reactions.results.get(0);
                        TLRPC.Reaction reaction = reactionCount.reaction;
                        String str6 = reaction instanceof TLRPC.TL_reactionEmoji ? ((TLRPC.TL_reactionEmoji) reaction).emoticon : "";
                        int i47 = reactionCount.count;
                        if (i47 == 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            ArrayList<TLRPC.MessagePeerReaction> arrayList16 = td2Var.S5.k.reactions.recent_reactions;
                            if (arrayList16 == null || arrayList16.size() != 1 || (messagePeerReaction = td2Var.S5.k.reactions.recent_reactions.get(0)) == null) {
                                z6 = false;
                            } else {
                                TLRPC.User X1 = li7.s1(td2Var.c6).X1(Long.valueOf(ca7.C1(messagePeerReaction.peer_id)));
                                z6 = rjc.D(X1);
                                if (X1 != null) {
                                    str5 = rjc.j(X1);
                                }
                            }
                            if (z6) {
                                spannableStringBuilder.append((CharSequence) jh6.Y(2131754720, "AccDescrYouReactedWith", str6));
                            } else {
                                spannableStringBuilder.append((CharSequence) jh6.Y(2131754786, "AccDescrReactedWith", str5, str6));
                            }
                        } else if (i47 > 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            spannableStringBuilder.append((CharSequence) jh6.G(reactionCount.count, "AccDescrNumberOfPeopleReactions", str6));
                        }
                    } else {
                        spannableStringBuilder.append((CharSequence) jh6.M0(2131746045, "Reactions")).append((CharSequence) ": ");
                        int size8 = td2Var.S5.k.reactions.results.size();
                        int i48 = 0;
                        while (i48 < size8) {
                            TLRPC.ReactionCount reactionCount2 = td2Var.S5.k.reactions.results.get(i48);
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
                if ((td2Var.S5.k.flags & 1024) == 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i4 = 0;
                    spannableStringBuilder.append((CharSequence) jh6.G(td2Var.S5.k.views, "AccDescrNumberOfViews", new Object[0]));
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
                td2Var.O2 = spannableStringBuilder;
                td2Var.P2 = z5;
                td2Var.Q2 = z8;
                td2Var.R2 = j2;
                if (Build.VERSION.SDK_INT < 24) {
                }
                accessibilityNodeInfo2.setEnabled(true);
                collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, jh6.M0(2131754932, "AccActionMessageOptions")));
                int iconForCurrentState2 = td2Var.getIconForCurrentState();
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState2 != 0 ? iconForCurrentState2 != 1 ? iconForCurrentState2 != 2 ? iconForCurrentState2 != 3 ? iconForCurrentState2 != 5 ? td2Var.S5.D == 16 ? jh6.M0(2131752608, "CallAgain") : null : jh6.M0(2131754929, "AccActionOpenFile") : jh6.M0(2131754937, "AccActionCancelDownload") : jh6.M0(2131754934, "AccActionDownload") : jh6.M0(2131754926, "AccActionPause") : jh6.M0(2131754925, "AccActionPlay")));
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, jh6.M0(2131754933, "AccActionEnterSelectionMode")));
                if (td2Var.getMiniIconForCurrentState() == 2) {
                }
                if (!td2Var.X8) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, jh6.M0(2131743900, "SummaryTitle")));
                arrayList7 = td2Var.S5.B2;
                if (arrayList7 != null) {
                }
                if (!td2Var.S5.P4()) {
                }
                td2Var.H4.f(accessibilityNodeInfo2);
                if (td2Var.K4) {
                    accessibilityNodeInfo2.addChild(td2Var, 493);
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                size = arrayList3.size();
                int i382 = 0;
                i7 = 0;
                while (i7 < size) {
                }
                if (td2Var.t5) {
                    accessibilityNodeInfo2.addChild(td2Var, 495);
                }
                size2 = arrayList5.size();
                int i392 = 0;
                i8 = 0;
                while (i8 < size2) {
                }
                if (td2Var.t2) {
                    accessibilityNodeInfo2.addChild(td2Var, 499);
                }
                ud2Var = td2Var.v2;
                if (ud2Var != null) {
                    accessibilityNodeInfo2.addChild(td2Var, 492);
                    arrayList8 = td2Var.v2.g;
                    if (arrayList8 != null) {
                        ArrayList arrayList132 = td2Var.v2.g;
                        size3 = arrayList132.size();
                        i10 = 0;
                        while (i10 < size3) {
                        }
                    }
                }
                if (td2Var.p7 != null) {
                }
                b2 = td2Var.T8;
                if (b2 != 1) {
                }
                accessibilityNodeInfo2.addChild(td2Var, 498);
                if (td2Var.S7 != null) {
                }
                ca7Var = td2Var.S5;
                if (ca7Var != null) {
                    int i402 = 0;
                    while (i9 < us9Var2.g.size()) {
                    }
                }
                if (staticLayoutArr[0] != null) {
                    accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, jh6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                }
                if (td2Var.j1) {
                }
                accessibilityNodeInfo2.setSelected(true);
                return accessibilityNodeInfo2;
            }
        }
        z5 = false;
        ca7 ca7Var52 = td2Var.S5;
        if (ca7Var52 == null) {
        }
        ca7 ca7Var62 = td2Var.S5;
        if (ca7Var62 == null) {
        }
        spannableStringBuilder = td2Var.O2;
        if (spannableStringBuilder == null) {
        }
        spannableStringBuilder = new SpannableStringBuilder();
        if (td2Var.h6) {
        }
        accessibilityNodeInfo = obtain2;
        arrayList5 = arrayList4;
        j2 = j;
        if (td2Var.H9) {
        }
        document = td2Var.M1;
        if (document != null) {
            t = gf4.t(document);
            if (t.indexOf(46) != -1) {
            }
        }
        us9Var = td2Var.S5.y2;
        if (us9Var == null) {
        }
        if (!TextUtils.isEmpty(td2Var.S5.v)) {
        }
        if (td2Var.M1 != null) {
            spannableStringBuilder.append((CharSequence) "\n");
            if (td2Var.S5.o4()) {
            }
            spannableStringBuilder.append((CharSequence) jh6.Y(i6, str4, am.j0(td2Var.S5.H0, false, false), am.j0(td2Var.z1, false, false)));
        }
        if (!td2Var.S5.J3()) {
        }
        if (td2Var.l5 != null) {
        }
        if (td2Var.M1 != null) {
        }
        if (!td2Var.S5.T4()) {
        }
        if (td2Var.S5.O3()) {
        }
        if (td2Var.getRepliesCount() > 0) {
            spannableStringBuilder.append((CharSequence) "\n");
            spannableStringBuilder.append((CharSequence) jh6.G(td2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
        }
        tL_messageReactions = td2Var.S5.k.reactions;
        if (tL_messageReactions != null) {
            String str52 = "";
            if (arrayList6.size() != 1) {
            }
        }
        if ((td2Var.S5.k.flags & 1024) == 0) {
        }
        spannableStringBuilder.append((CharSequence) "\n");
        while (r6 < r5) {
        }
        td2Var.O2 = spannableStringBuilder;
        td2Var.P2 = z5;
        td2Var.Q2 = z8;
        td2Var.R2 = j2;
        if (Build.VERSION.SDK_INT < 24) {
        }
        accessibilityNodeInfo2.setEnabled(true);
        collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
        if (collectionItemInfo != null) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, jh6.M0(2131754932, "AccActionMessageOptions")));
        int iconForCurrentState22 = td2Var.getIconForCurrentState();
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState22 != 0 ? iconForCurrentState22 != 1 ? iconForCurrentState22 != 2 ? iconForCurrentState22 != 3 ? iconForCurrentState22 != 5 ? td2Var.S5.D == 16 ? jh6.M0(2131752608, "CallAgain") : null : jh6.M0(2131754929, "AccActionOpenFile") : jh6.M0(2131754937, "AccActionCancelDownload") : jh6.M0(2131754934, "AccActionDownload") : jh6.M0(2131754926, "AccActionPause") : jh6.M0(2131754925, "AccActionPlay")));
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, jh6.M0(2131754933, "AccActionEnterSelectionMode")));
        if (td2Var.getMiniIconForCurrentState() == 2) {
        }
        if (!td2Var.X8) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, jh6.M0(2131743900, "SummaryTitle")));
        arrayList7 = td2Var.S5.B2;
        if (arrayList7 != null) {
        }
        if (!td2Var.S5.P4()) {
        }
        td2Var.H4.f(accessibilityNodeInfo2);
        if (td2Var.K4) {
        }
        if (Build.VERSION.SDK_INT < 24) {
        }
        size = arrayList3.size();
        int i3822 = 0;
        i7 = 0;
        while (i7 < size) {
        }
        if (td2Var.t5) {
        }
        size2 = arrayList5.size();
        int i3922 = 0;
        i8 = 0;
        while (i8 < size2) {
        }
        if (td2Var.t2) {
        }
        ud2Var = td2Var.v2;
        if (ud2Var != null) {
        }
        if (td2Var.p7 != null) {
        }
        b2 = td2Var.T8;
        if (b2 != 1) {
        }
        accessibilityNodeInfo2.addChild(td2Var, 498);
        if (td2Var.S7 != null) {
        }
        ca7Var = td2Var.S5;
        if (ca7Var != null) {
        }
        if (staticLayoutArr[0] != null) {
        }
        if (td2Var.j1) {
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
        nd2 nd2Var;
        bd2 bd2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        boolean V;
        CharSequence E;
        td2 td2Var = this.a;
        if (i == -1) {
            td2Var.performAccessibilityAction(i2, bundle);
            return true;
        }
        if (i2 == 64) {
            td2Var.m3(i, 32768, null);
            return true;
        }
        if (i2 == 16) {
            if (i == 5000) {
                nd2 nd2Var2 = td2Var.hb;
                if (nd2Var2 != null) {
                    nd2Var2.V(td2Var, td2Var.ya, 0.0f, 0.0f);
                    return true;
                }
            } else if (i >= 6000) {
                int[] iArr = {0};
                qr9 b = b(iArr, i);
                if (b != null) {
                    int i3 = iArr[0];
                    CheckBoxBase checkBoxBase = b.r;
                    if (checkBoxBase == null || i3 != 0) {
                        V = b.V(i3 - (checkBoxBase == null ? 0 : 1), td2Var);
                    } else if (b.p()) {
                        b.f0();
                        V = true;
                    } else {
                        V = false;
                    }
                    if (V) {
                        td2Var.m3(i, 1, null);
                        int i4 = iArr[0];
                        if (b.r == null || i4 != 0) {
                            E = b.E();
                        } else {
                            E = jh6.M0(b.H() ? 2131754898 : 2131754825, null);
                        }
                        am.j2(E);
                        return true;
                    }
                }
            } else if (i >= 3000) {
                ClickableSpan a = a(i, true);
                if (a != null) {
                    td2Var.hb.L(td2Var, a, false);
                    td2Var.m3(i, 1, null);
                    return true;
                }
            } else {
                if (i < 2000) {
                    if (i >= 1000) {
                        int i5 = i - 1000;
                        if (i5 < td2Var.K5.size()) {
                            fq0 fq0Var = (fq0) td2Var.K5.get(i5);
                            nd2 nd2Var3 = td2Var.hb;
                            if (nd2Var3 != null && !fq0Var.m) {
                                rr0 rr0Var = fq0Var.j;
                                if (rr0Var != null) {
                                    nd2Var3.B1(td2Var, rr0Var);
                                } else {
                                    TL_keyboard.KeyboardInlineButton keyboardInlineButton = fq0Var.i;
                                    if (keyboardInlineButton != null) {
                                        nd2Var3.I0(td2Var, keyboardInlineButton);
                                    }
                                }
                            }
                            td2Var.m3(i, 1, null);
                            return true;
                        }
                    } else if (i >= 500) {
                        int i6 = i - 500;
                        if (i6 < td2Var.S4.size()) {
                            sd2 sd2Var = (sd2) td2Var.S4.get(i6);
                            if (td2Var.hb != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(sd2Var.s);
                                td2Var.hb.f1(td2Var, arrayList, -1, 0, 0);
                            }
                            td2Var.m3(i, 1, null);
                            return true;
                        }
                    } else {
                        if (i == 495) {
                            td2Var.H0();
                            return true;
                        }
                        if (i == 499) {
                            nd2 nd2Var4 = td2Var.hb;
                            if (nd2Var4 != null) {
                                nd2Var4.u1(td2Var, td2Var.x2);
                                return true;
                            }
                        } else if (i == 492) {
                            nd2 nd2Var5 = td2Var.hb;
                            if (nd2Var5 != null) {
                                nd2Var5.u1(td2Var, 5);
                                return true;
                            }
                        } else if (i == 491) {
                            nd2 nd2Var6 = td2Var.hb;
                            if (nd2Var6 != null) {
                                nd2Var6.u1(td2Var, 5);
                                return true;
                            }
                        } else if (i == 490) {
                            nd2 nd2Var7 = td2Var.hb;
                            if (nd2Var7 != null) {
                                nd2Var7.u1(td2Var, 31);
                                return true;
                            }
                        } else if (i == 489) {
                            nd2 nd2Var8 = td2Var.hb;
                            if (nd2Var8 != null) {
                                nd2Var8.u1(td2Var, 30);
                                return true;
                            }
                        } else if (i == 498) {
                            nd2 nd2Var9 = td2Var.hb;
                            if (nd2Var9 != null) {
                                nd2Var9.d1(td2Var);
                                return true;
                            }
                        } else if (i == 497) {
                            if (td2Var.hb != null) {
                                if (td2Var.q6 && !td2Var.o6) {
                                    TLRPC.MessageReplyHeader messageReplyHeader2 = td2Var.S5.k.reply_to;
                                }
                                if (td2Var.S5.C2() || td2Var.O7 || ((message = td2Var.S5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null)) {
                                    td2Var.hb.G(td2Var, td2Var.S5.O1(), 0.0f, 0.0f, false);
                                    return true;
                                }
                            }
                        } else if (i == 494) {
                            nd2 nd2Var10 = td2Var.hb;
                            if (nd2Var10 != null) {
                                TLRPC.Chat chat = td2Var.Ja;
                                if (chat != null) {
                                    nd2Var10.T1(td2Var, chat, td2Var.S5.k.fwd_from.channel_post, td2Var.g1, td2Var.h1, false);
                                    return true;
                                }
                                TLRPC.User user = td2Var.Ha;
                                if (user != null) {
                                    nd2Var10.V(td2Var, user, td2Var.g1, td2Var.h1);
                                    return true;
                                }
                                if (td2Var.Ka != null) {
                                    nd2Var10.P0(td2Var);
                                    return true;
                                }
                            }
                        } else if (i == 496) {
                            nd2 nd2Var11 = td2Var.hb;
                            if (nd2Var11 != null) {
                                if (td2Var.w6) {
                                    nd2Var11.d1(td2Var);
                                    return true;
                                }
                                nd2Var11.C0(td2Var);
                                return true;
                            }
                        } else if (i == 493 && (bd2Var = td2Var.L4) != null) {
                            bd2Var.t();
                            return true;
                        }
                    }
                    return false;
                }
                ClickableSpan a2 = a(i, false);
                if (a2 != null) {
                    td2Var.hb.L(td2Var, a2, false);
                    td2Var.m3(i, 1, null);
                    return true;
                }
            }
        } else if (i2 == 32) {
            ClickableSpan a3 = a(i, i >= 3000);
            if (a3 != null && (nd2Var = td2Var.hb) != null) {
                nd2Var.L(td2Var, a3, true);
                td2Var.m3(i, 2, null);
            }
        }
        return true;
    }
}
