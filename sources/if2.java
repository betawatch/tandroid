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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class if2 extends AccessibilityNodeProvider {
    public final dg2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public if2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i == 5000) {
            return null;
        }
        dg2 dg2Var = this.a;
        if (z) {
            int i2 = i - 3000;
            CharSequence charSequence = dg2Var.W5.z;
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
        CharSequence charSequence2 = dg2Var.W5.v;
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

    public final o0a b(int[] iArr, int i) {
        s1a s1aVar;
        qh7 qh7Var = this.a.W5;
        if (qh7Var == null || (s1aVar = qh7Var.z2) == null) {
            return null;
        }
        ArrayList arrayList = s1aVar.g;
        int i2 = i - 6000;
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            o0a o0aVar = (o0a) arrayList.get(i4);
            if (o0aVar.T()) {
                int C = o0aVar.C() + (o0aVar.r == null ? 0 : 1) + i3;
                if (i2 < C) {
                    iArr[0] = i2 - i3;
                    return o0aVar;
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
        TLRPC.Document document;
        s1a s1aVar;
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
        String u;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        ArrayList arrayList7;
        int size;
        int i7;
        int size2;
        int i8;
        eg2 eg2Var;
        byte b2;
        qh7 qh7Var;
        s1a s1aVar2;
        int i9;
        RectF rectF;
        ArrayList arrayList8;
        int size3;
        int i10;
        int[] iArr = {0, 0};
        dg2 dg2Var = this.a;
        dg2Var.getLocationOnScreen(iArr);
        ArrayList arrayList9 = dg2Var.W4;
        ArrayList arrayList10 = dg2Var.O5;
        StaticLayout[] staticLayoutArr2 = dg2Var.L9;
        SparseArray sparseArray = dg2Var.Wb;
        if (i != -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setSource(dg2Var, i);
            obtain.setParent(dg2Var);
            obtain.setPackageName(dg2Var.getContext().getPackageName());
            Rect rect = this.d;
            if (i == 5000) {
                TLRPC.User user = dg2Var.Ia;
                if (user != null) {
                    obtain.setText(lvc.r(user));
                    float f = dg2Var.B9;
                    int i11 = (int) f;
                    float f2 = dg2Var.C9;
                    rect.set(i11, (int) f2, (int) (f + dg2Var.z9), (int) (f2 + (dg2Var.p9 != null ? r4.getHeight() : 10)));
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
                o0a b3 = b(iArr2, i);
                if (b3 != null) {
                    obtain.setText(b3.y(iArr2[0]));
                    b3.x(iArr2[0], rect);
                    rect.offset(dg2Var.r0, dg2Var.x0);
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
                CharSequence charSequence = dg2Var.W5.z;
                if ((charSequence instanceof Spannable) && dg2Var.s3 != null) {
                    Spannable spannable = (Spannable) charSequence;
                    ClickableSpan a = a(i, false);
                    if (a != null) {
                        int[] c2 = dg2.c2(spannable, a);
                        obtain.setText(spannable.subSequence(c2[0], c2[1]).toString());
                        ArrayList arrayList11 = dg2Var.s3.f;
                        int size4 = arrayList11.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size4) {
                                z4 = true;
                                break;
                            }
                            Object obj = arrayList11.get(i13);
                            i13++;
                            nh7 nh7Var = (nh7) obj;
                            int length = nh7Var.e.getText().length();
                            int i14 = nh7Var.n;
                            int[] iArr3 = iArr;
                            int i15 = c2[0];
                            if (i14 <= i15) {
                                int i16 = length + i14;
                                int i17 = c2[1];
                                if (i16 >= i17) {
                                    nh7Var.e.getSelectionPath(i15 - i14, i17 - i14, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) nh7Var.r(dg2Var.s3.f, dg2Var.Hb));
                                    rect.offset(dg2Var.r0, dg2Var.x0);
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
                CharSequence charSequence2 = dg2Var.W5.v;
                if (charSequence2 instanceof Spannable) {
                    Spannable spannable2 = (Spannable) charSequence2;
                    ClickableSpan a2 = a(i, false);
                    if (a2 != null) {
                        int[] c22 = dg2.c2(spannable2, a2);
                        obtain.setText(spannable2.subSequence(c22[0], c22[1]).toString());
                        ArrayList arrayList12 = dg2Var.W5.C2;
                        int size5 = arrayList12.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size5) {
                                z3 = true;
                                break;
                            }
                            Object obj2 = arrayList12.get(i18);
                            i18++;
                            nh7 nh7Var2 = (nh7) obj2;
                            int length2 = nh7Var2.e.getText().length();
                            int i19 = nh7Var2.n;
                            int i20 = c22[0];
                            if (i19 <= i20) {
                                int i21 = length2 + i19;
                                arrayList2 = arrayList12;
                                int i22 = c22[1];
                                if (i21 >= i22) {
                                    nh7Var2.e.getSelectionPath(i20 - i19, i22 - i19, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) nh7Var2.r(dg2Var.W5.C2, dg2Var.Hb));
                                    rect.offset(dg2Var.r0, dg2Var.x0);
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
                    ur0 ur0Var = (ur0) arrayList10.get(i24);
                    if (!ur0Var.b) {
                        obtain.setText(ur0Var.h.i());
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        obtain.setClickable(true);
                        obtain.addAction(16);
                        float f3 = ur0Var.c;
                        float f4 = dg2Var.Q5;
                        int i25 = ur0Var.d;
                        rect.set((int) (f3 * f4), i25, (int) ((f3 + ur0Var.e) * f4), ur0Var.f + i25);
                        rect.offset(dg2Var.W5.a4() ? (dg2Var.getMeasuredWidth() - dg2Var.getWidthForButtons()) - cn.M(10.0f) : dg2Var.V6 + cn.M(dg2Var.I6 ? 1.0f : 7.0f), dg2Var.m7);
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
                    bg2 bg2Var = (bg2) arrayList9.get(i26);
                    StringBuilder sb = new StringBuilder(bg2Var.p.getText());
                    if (dg2Var.c5) {
                        obtain.setSelected(bg2Var.i);
                        sb.append(", ");
                        sb.append(bg2Var.d);
                        sb.append("%");
                        TLRPC.Poll poll = dg2Var.p5;
                        if (poll != null && poll.quiz && (bg2Var.i || bg2Var.l)) {
                            sb.append(", ");
                            if (bg2Var.l) {
                                str2 = "AccDescrQuizCorrectAnswer";
                                i3 = 2131754791;
                            } else {
                                str2 = "AccDescrQuizIncorrectAnswer";
                                i3 = 2131754789;
                            }
                            sb.append(uo6.M0(i3, str2));
                        }
                    } else {
                        obtain.setClassName("android.widget.Button");
                    }
                    obtain.setText(sb);
                    obtain.setEnabled(true);
                    obtain.addAction(16);
                    int i27 = bg2Var.b + dg2Var.tb;
                    int M = dg2Var.j7 - cn.M(76.0f);
                    int i28 = bg2Var.a;
                    rect.set(i28, i27, M + i28, bg2Var.c + i27);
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
                obtain.setText(uo6.L0(2131754790));
                obtain.addAction(16);
                rect.set(dg2Var.u5 - cn.M(8.0f), dg2Var.v5 - cn.M(8.0f), cn.M(32.0f) + dg2Var.u5, cn.M(32.0f) + dg2Var.v5);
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
                StaticLayout staticLayout2 = dg2Var.u2;
                if (staticLayout2 != null) {
                    obtain.setText(staticLayout2.getText());
                }
                obtain.addAction(16);
                dg2Var.P2.round(rect);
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
                StaticLayout staticLayout3 = dg2Var.r2;
                if (staticLayout3 != null) {
                    obtain.setText(staticLayout3.getText());
                }
                obtain.addAction(16);
                dg2Var.y2.round(rect);
                eg2 eg2Var2 = dg2Var.z2;
                if (eg2Var2 != null && (arrayList = eg2Var2.g) != null && arrayList.size() > 1) {
                    yf2 yf2Var = (yf2) dg2Var.z2.g.get(0);
                    if (!yf2Var.e.isEmpty()) {
                        rect.set(rect.left, rect.top, rect.right, (int) (rect.bottom - yf2Var.e.height()));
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
                        if (dg2Var.S2(dg2Var.W5)) {
                            obtain.setContentDescription(uo6.M0(2131754814, "AccDescrOpenChat"));
                        } else {
                            obtain.setContentDescription(uo6.M0(2131745015, "ShareFile"));
                        }
                        obtain.addAction(16);
                        int i30 = (int) dg2Var.l9;
                        rect.set(i30, (int) dg2Var.m9, cn.M(40.0f) + i30, cn.M(32.0f) + ((int) dg2Var.m9));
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
                        StringBuilder sb2 = new StringBuilder(uo6.M0(2131745825, "Reply"));
                        sb2.append(", ");
                        StaticLayout staticLayout4 = dg2Var.Y7;
                        if (staticLayout4 != null) {
                            sb2.append(staticLayout4.getText());
                            sb2.append(", ");
                        }
                        StaticLayout staticLayout5 = dg2Var.Z7;
                        if (staticLayout5 != null) {
                            sb2.append(staticLayout5.getText());
                        }
                        obtain.setContentDescription(sb2.toString());
                        obtain.addAction(16);
                        int i31 = dg2Var.c8;
                        rect.set(i31, dg2Var.d8, Math.max(dg2Var.f8, dg2Var.h8) + i31, dg2Var.d8 + ((int) dg2Var.e8));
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
                        float f5 = dg2Var.O9;
                        float[] fArr = dg2Var.R9;
                        int min = (int) Math.min(f5 - fArr[0], f5 - fArr[1]);
                        int i33 = dg2Var.P9;
                        rect.set(min, i33, dg2Var.M9 + min, dg2Var.Q9 + i33);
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
                        int repliesCount = dg2Var.getRepliesCount();
                        qh7 qh7Var2 = dg2Var.W5;
                        if (qh7Var2 == null || qh7Var2.d6() || dg2Var.W5.Q2()) {
                            S = (dg2Var.A6 || repliesCount <= 0) ? null : uo6.S(null, repliesCount);
                        } else if (dg2Var.A6) {
                            S = uo6.M0(2131742998, "ViewInChat");
                        } else {
                            S = repliesCount == 0 ? uo6.M0(2131748647, "LeaveAComment") : uo6.G(repliesCount, "CommentsCount", new Object[0]);
                        }
                        if (S != null) {
                            obtain.setText(S);
                        }
                        obtain.addAction(16);
                        rect.set(dg2Var.G7);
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
                        if (dg2Var.W5.f5()) {
                            str = "AccActionCloseTranscription";
                            i2 = 2131754935;
                        } else {
                            str = "AccActionOpenTranscription";
                            i2 = 2131754927;
                        }
                        obtain.setText(uo6.M0(i2, str));
                        obtain.addAction(16);
                        if (dg2Var.P4 != null) {
                            rect.set((int) dg2Var.H1().b, (int) dg2Var.H1().c, (int) (dg2Var.H1().b + dg2Var.P4.G()), (int) (dg2Var.H1().c + dg2Var.P4.j()));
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
                    eg2 eg2Var3 = dg2Var.z2;
                    if (eg2Var3 == null || i34 >= eg2Var3.g.size()) {
                        break;
                    }
                    yf2 yf2Var2 = (yf2) dg2Var.z2.g.get(i34);
                    if (yf2Var2.a == b4) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        StaticLayout staticLayout6 = yf2Var2.d;
                        if (staticLayout6 != null) {
                            obtain.setText(staticLayout6.getText());
                        }
                        obtain.addAction(16);
                        yf2Var2.e.round(rect);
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
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(dg2Var);
        dg2Var.onInitializeAccessibilityNodeInfo(obtain2);
        qh7 qh7Var3 = dg2Var.W5;
        if (qh7Var3 != null && qh7Var3.Z3()) {
            qh7 qh7Var4 = dg2Var.W5;
            if (!qh7Var4.r1 && qh7Var4.R4()) {
                z5 = true;
                qh7 qh7Var5 = dg2Var.W5;
                boolean z8 = qh7Var5 == null && qh7Var5.d3();
                qh7 qh7Var6 = dg2Var.W5;
                j = qh7Var6 == null ? qh7Var6.H0 : 0L;
                spannableStringBuilder = dg2Var.S2;
                if (spannableStringBuilder == null) {
                    staticLayoutArr = staticLayoutArr2;
                    if (dg2Var.T2 == z5 && dg2Var.U2 == z8) {
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList10;
                        if (dg2Var.V2 == j) {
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
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, uo6.M0(2131754932, "AccActionMessageOptions")));
                            int iconForCurrentState = dg2Var.getIconForCurrentState();
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 0 ? iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? iconForCurrentState != 5 ? dg2Var.W5.D == 16 ? uo6.M0(2131752576, "CallAgain") : null : uo6.M0(2131754929, "AccActionOpenFile") : uo6.M0(2131754937, "AccActionCancelDownload") : uo6.M0(2131754934, "AccActionDownload") : uo6.M0(2131754926, "AccActionPause") : uo6.M0(2131754925, "AccActionPlay")));
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, uo6.M0(2131754933, "AccActionEnterSelectionMode")));
                            if (dg2Var.getMiniIconForCurrentState() == 2) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_small_button, uo6.M0(2131754934, "AccActionDownload")));
                            }
                            if (!dg2Var.d9 || dg2Var.A8) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, uo6.M0(2131743777, "SummaryTitle")));
                            }
                            arrayList7 = dg2Var.W5.C2;
                            if (arrayList7 != null) {
                                int size6 = arrayList7.size();
                                int i35 = 0;
                                while (true) {
                                    if (i35 >= size6) {
                                        break;
                                    }
                                    Object obj3 = arrayList7.get(i35);
                                    i35++;
                                    if (((nh7) obj3).R) {
                                        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_copy_code, uo6.M0(2131751688, "CopyCode")));
                                        break;
                                    }
                                }
                            }
                            if ((!dg2Var.W5.b5() || dg2Var.W5.s4() || dg2Var.W5.U3()) && MediaController.x().H(dg2Var.W5)) {
                                dg2Var.L4.f(accessibilityNodeInfo2);
                            }
                            if (dg2Var.O4 && dg2Var.P4 != null) {
                                accessibilityNodeInfo2.addChild(dg2Var, 493);
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                                if (dg2Var.l6 && dg2Var.Ia != null && !dg2Var.W5.Z3()) {
                                    accessibilityNodeInfo2.addChild(dg2Var, 5000);
                                }
                                CharSequence charSequence3 = dg2Var.W5.v;
                                if (charSequence3 instanceof Spannable) {
                                    Spannable spannable3 = (Spannable) charSequence3;
                                    int i36 = 0;
                                    for (CharacterStyle characterStyle : (CharacterStyle[]) spannable3.getSpans(0, spannable3.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(dg2Var, i36 + 2000);
                                        i36++;
                                    }
                                }
                                CharSequence charSequence4 = dg2Var.W5.z;
                                if ((charSequence4 instanceof Spannable) && dg2Var.s3 != null) {
                                    Spannable spannable4 = (Spannable) charSequence4;
                                    int i37 = 0;
                                    for (CharacterStyle characterStyle2 : (CharacterStyle[]) spannable4.getSpans(0, spannable4.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(dg2Var, i37 + 3000);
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
                                accessibilityNodeInfo2.addChild(dg2Var, i38 + 1000);
                                i38++;
                            }
                            if (dg2Var.x5 && dg2Var.u5 != -1 && dg2Var.W5.e4()) {
                                accessibilityNodeInfo2.addChild(dg2Var, 495);
                            }
                            size2 = arrayList5.size();
                            int i39 = 0;
                            i8 = 0;
                            while (i8 < size2) {
                                Object obj5 = arrayList5.get(i8);
                                i8++;
                                accessibilityNodeInfo2.addChild(dg2Var, i39 + 500);
                                i39++;
                            }
                            if (dg2Var.x2 && !dg2Var.P2.isEmpty()) {
                                accessibilityNodeInfo2.addChild(dg2Var, 499);
                            }
                            eg2Var = dg2Var.z2;
                            if (eg2Var != null && eg2Var.b && (rectF = dg2Var.y2) != null && !rectF.isEmpty()) {
                                accessibilityNodeInfo2.addChild(dg2Var, 492);
                                arrayList8 = dg2Var.z2.g;
                                if (arrayList8 != null && arrayList8.size() > 1) {
                                    ArrayList arrayList13 = dg2Var.z2.g;
                                    size3 = arrayList13.size();
                                    i10 = 0;
                                    while (i10 < size3) {
                                        Object obj6 = arrayList13.get(i10);
                                        i10++;
                                        yf2 yf2Var3 = (yf2) obj6;
                                        if (dg2Var.z2.d && yf2Var3.a == 5 && !yf2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(dg2Var, 491);
                                        }
                                        if (dg2Var.z2.e && yf2Var3.a == 31 && !yf2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(dg2Var, 490);
                                        }
                                        if (dg2Var.z2.c && yf2Var3.a == 30 && !yf2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(dg2Var, 489);
                                        }
                                    }
                                }
                            }
                            if (dg2Var.v7 != null) {
                                accessibilityNodeInfo2.addChild(dg2Var, 496);
                            }
                            b2 = dg2Var.Z8;
                            if (b2 != 1 || b2 == 2) {
                                accessibilityNodeInfo2.addChild(dg2Var, 498);
                            }
                            if (dg2Var.Y7 != null) {
                                accessibilityNodeInfo2.addChild(dg2Var, 497);
                            }
                            qh7Var = dg2Var.W5;
                            if (qh7Var != null && (s1aVar2 = qh7Var.z2) != null) {
                                int i40 = 0;
                                for (i9 = 0; i9 < s1aVar2.g.size(); i9++) {
                                    o0a o0aVar = (o0a) s1aVar2.g.get(i9);
                                    if (o0aVar.T()) {
                                        int C = o0aVar.C() + (o0aVar.r == null ? 0 : 1);
                                        for (int i41 = 0; i41 < C; i41++) {
                                            accessibilityNodeInfo2.addChild(dg2Var, i40 + 6000 + i41);
                                        }
                                        i40 += C;
                                    }
                                }
                            }
                            if (staticLayoutArr[0] != null && staticLayoutArr[1] != null) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, uo6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                            }
                            if (dg2Var.n1 && dg2Var.getBackground() == null) {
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
                if (dg2Var.l6 || dg2Var.Ia == null || dg2Var.W5.Z3()) {
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    j2 = j;
                } else {
                    spannableStringBuilder.append((CharSequence) lvc.r(dg2Var.Ia));
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    spannableStringBuilder.setSpan(new hf2(this, dg2Var.Ia), 0, spannableStringBuilder.length(), 33);
                    CharSequence adminAccessibilityText = dg2Var.getAdminAccessibilityText();
                    if (TextUtils.isEmpty(adminAccessibilityText)) {
                        j2 = j;
                    } else if (dg2Var.t9) {
                        j2 = j;
                        spannableStringBuilder.append(' ').append((CharSequence) uo6.Z(dg2Var.r9 ? 2131754722 : 2131754721, adminAccessibilityText));
                    } else {
                        j2 = j;
                        spannableStringBuilder.append((CharSequence) ", ").append(adminAccessibilityText);
                    }
                    spannableStringBuilder.append('\n');
                }
                if (dg2Var.N9) {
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
                document = dg2Var.Q1;
                if (document != null && dg2Var.P1 == 1) {
                    u = mk4.u(document);
                    if (u.indexOf(46) != -1) {
                        spannableStringBuilder.append((CharSequence) uo6.Z(2131754885, u.substring(u.lastIndexOf(46) + 1).toUpperCase(Locale.ROOT)));
                    }
                }
                s1aVar = dg2Var.W5.z2;
                if (s1aVar == null && !s1aVar.g.isEmpty()) {
                    ArrayList arrayList14 = dg2Var.W5.z2.g;
                    int size7 = arrayList14.size();
                    int i43 = 0;
                    while (i43 < size7) {
                        Object obj7 = arrayList14.get(i43);
                        i43++;
                        o0a o0aVar2 = (o0a) obj7;
                        if (o0aVar2.T()) {
                            int length3 = spannableStringBuilder.length();
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            o0aVar2.l(spannableStringBuilder2);
                            ArrayList arrayList15 = arrayList14;
                            CharSequence z9 = o0aVar2.z();
                            int i44 = size7;
                            CharSequence text = (!o0aVar2.x || (staticLayout = o0aVar2.d) == null) ? null : staticLayout.getText();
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
                } else if (!TextUtils.isEmpty(dg2Var.W5.v)) {
                    CharSequence charSequence5 = dg2Var.W5.v;
                    if (charSequence5 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence5;
                        xo2[] xo2VarArr = (xo2[]) spanned.getSpans(0, spanned.length(), xo2.class);
                        if (xo2VarArr != null && xo2VarArr.length > 0) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence5);
                            Arrays.sort(xo2VarArr, new mo(spanned, (byte) 1));
                            int length4 = xo2VarArr.length;
                            int i45 = 0;
                            while (i45 < length4) {
                                xo2 xo2Var = xo2VarArr[i45];
                                int i46 = length4;
                                int spanStart = spanned.getSpanStart(xo2Var);
                                Spanned spanned2 = spanned;
                                if (spanStart >= 0) {
                                    spannableStringBuilder3.insert(spanStart, (CharSequence) (((Object) (TextUtils.isEmpty(xo2Var.a) ? uo6.L0(2131754893) : uo6.Z(2131754892, nh7.b(xo2Var.a)))) + ". "));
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
                if (dg2Var.Q1 != null && (((b = dg2Var.P1) == 1 || b == 2 || b == 4) && dg2Var.U3 == 1 && dg2Var.G3 != null)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (dg2Var.W5.z4()) {
                        str4 = "AccDescrDownloadProgress";
                        i6 = 2131754884;
                    } else {
                        str4 = "AccDescrUploadProgress";
                        i6 = 2131754737;
                    }
                    spannableStringBuilder.append((CharSequence) uo6.Y(i6, str4, cn.j0(dg2Var.W5.H0, false, false), cn.j0(dg2Var.D1, false, false)));
                }
                if (!dg2Var.W5.U3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) uo6.Y(2131754827, "AccDescrMusicInfo", dg2Var.W5.A1(true), dg2Var.W5.C1(true)));
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) uo6.z((int) dg2Var.W5.P0()));
                } else if (dg2Var.W5.b5() || dg2Var.Xb) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) uo6.z((int) dg2Var.W5.P0()));
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (dg2Var.W5.d3()) {
                        spannableStringBuilder.append((CharSequence) uo6.M0(2131754833, "AccDescrMsgNotPlayed"));
                    } else {
                        spannableStringBuilder.append((CharSequence) uo6.M0(2131754832, "AccDescrMsgPlayed"));
                    }
                }
                if (dg2Var.p5 != null) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) dg2Var.p5.question.text);
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (dg2Var.d5) {
                        M0 = uo6.M0(2131750613, "FinalResults");
                    } else {
                        TLRPC.Poll poll2 = dg2Var.p5;
                        boolean z10 = poll2.quiz;
                        boolean z11 = poll2.public_voters;
                        M0 = z10 ? z11 ? uo6.M0(2131746009, "QuizPoll") : uo6.M0(2131754201, "AnonymousQuizPoll") : z11 ? uo6.M0(2131746152, "PublicPoll") : uo6.M0(2131754202, "AnonymousPoll");
                    }
                    spannableStringBuilder.append((CharSequence) M0);
                }
                if (dg2Var.Q1 != null) {
                    if (dg2Var.P1 == 4) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) uo6.z((int) dg2Var.W5.P0()));
                    }
                    if (dg2Var.U3 == 0 || dg2Var.P1 == 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) cn.j0(dg2Var.Q1.size, false, false));
                    }
                }
                if (!dg2Var.W5.f5()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(dg2Var.W5.q2());
                } else if (qh7.r1(dg2Var.W5.k) != null && !TextUtils.isEmpty(dg2Var.W5.z)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(dg2Var.W5.z);
                }
                if (dg2Var.W5.Z3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) uo6.Y(2131754784, "AccDescrReceivedDate", uo6.M0(2131743559, "TodayAt") + " " + ((Object) dg2Var.Z9)));
                } else if (dg2Var.W5.B4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (dg2Var.W5.r1) {
                        spannableStringBuilder.append((CharSequence) uo6.Y(2131754776, "AccDescrScheduledDate", dg2Var.Z9));
                    } else {
                        spannableStringBuilder.append((CharSequence) uo6.Y(2131754760, "AccDescrSentDate", uo6.M0(2131743559, "TodayAt") + " " + ((Object) dg2Var.Z9)));
                        spannableStringBuilder.append((CharSequence) ", ");
                        if (dg2Var.W5.R4()) {
                            str3 = "AccDescrMsgUnread";
                            i5 = 2131754828;
                        } else {
                            str3 = "AccDescrMsgRead";
                            i5 = 2131754831;
                        }
                        spannableStringBuilder.append((CharSequence) uo6.M0(i5, str3));
                    }
                } else if (dg2Var.W5.z4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) uo6.M0(2131754830, "AccDescrMsgSending"));
                    RadialProgress2 radialProgress2 = dg2Var.T0;
                    float f6 = (radialProgress2.c ? radialProgress2.j : radialProgress2.i).w;
                    if (f6 > 0.0f) {
                        spannableStringBuilder.append((CharSequence) Integer.toString(Math.round(f6 * 100.0f))).append((CharSequence) "%");
                    }
                } else if (dg2Var.W5.y4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) uo6.M0(2131754829, "AccDescrMsgSendingError"));
                }
                if (dg2Var.getRepliesCount() > 0 && !dg2Var.F7) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) uo6.G(dg2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
                }
                tL_messageReactions = dg2Var.W5.k.reactions;
                if (tL_messageReactions != null && (arrayList6 = tL_messageReactions.results) != null) {
                    String str5 = "";
                    if (arrayList6.size() != 1) {
                        TLRPC.ReactionCount reactionCount = dg2Var.W5.k.reactions.results.get(0);
                        TLRPC.Reaction reaction = reactionCount.reaction;
                        String str6 = reaction instanceof TLRPC.TL_reactionEmoji ? ((TLRPC.TL_reactionEmoji) reaction).emoticon : "";
                        int i47 = reactionCount.count;
                        if (i47 == 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            ArrayList<TLRPC.MessagePeerReaction> arrayList16 = dg2Var.W5.k.reactions.recent_reactions;
                            if (arrayList16 == null || arrayList16.size() != 1 || (messagePeerReaction = dg2Var.W5.k.reactions.recent_reactions.get(0)) == null) {
                                z6 = false;
                            } else {
                                TLRPC.User b22 = cq7.w1(dg2Var.g6).b2(Long.valueOf(qh7.F1(messagePeerReaction.peer_id)));
                                z6 = lvc.D(b22);
                                if (b22 != null) {
                                    str5 = lvc.j(b22);
                                }
                            }
                            if (z6) {
                                spannableStringBuilder.append((CharSequence) uo6.Y(2131754720, "AccDescrYouReactedWith", str6));
                            } else {
                                spannableStringBuilder.append((CharSequence) uo6.Y(2131754786, "AccDescrReactedWith", str5, str6));
                            }
                        } else if (i47 > 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            spannableStringBuilder.append((CharSequence) uo6.G(reactionCount.count, "AccDescrNumberOfPeopleReactions", str6));
                        }
                    } else {
                        spannableStringBuilder.append((CharSequence) uo6.M0(2131745951, "Reactions")).append((CharSequence) ": ");
                        int size8 = dg2Var.W5.k.reactions.results.size();
                        int i48 = 0;
                        while (i48 < size8) {
                            TLRPC.ReactionCount reactionCount2 = dg2Var.W5.k.reactions.results.get(i48);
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
                if ((dg2Var.W5.k.flags & 1024) == 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i4 = 0;
                    spannableStringBuilder.append((CharSequence) uo6.G(dg2Var.W5.k.views, "AccDescrNumberOfViews", new Object[0]));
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
                dg2Var.S2 = spannableStringBuilder;
                dg2Var.T2 = z5;
                dg2Var.U2 = z8;
                dg2Var.V2 = j2;
                if (Build.VERSION.SDK_INT < 24) {
                }
                accessibilityNodeInfo2.setEnabled(true);
                collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, uo6.M0(2131754932, "AccActionMessageOptions")));
                int iconForCurrentState2 = dg2Var.getIconForCurrentState();
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState2 != 0 ? iconForCurrentState2 != 1 ? iconForCurrentState2 != 2 ? iconForCurrentState2 != 3 ? iconForCurrentState2 != 5 ? dg2Var.W5.D == 16 ? uo6.M0(2131752576, "CallAgain") : null : uo6.M0(2131754929, "AccActionOpenFile") : uo6.M0(2131754937, "AccActionCancelDownload") : uo6.M0(2131754934, "AccActionDownload") : uo6.M0(2131754926, "AccActionPause") : uo6.M0(2131754925, "AccActionPlay")));
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, uo6.M0(2131754933, "AccActionEnterSelectionMode")));
                if (dg2Var.getMiniIconForCurrentState() == 2) {
                }
                if (!dg2Var.d9) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, uo6.M0(2131743777, "SummaryTitle")));
                arrayList7 = dg2Var.W5.C2;
                if (arrayList7 != null) {
                }
                if (!dg2Var.W5.b5()) {
                }
                dg2Var.L4.f(accessibilityNodeInfo2);
                if (dg2Var.O4) {
                    accessibilityNodeInfo2.addChild(dg2Var, 493);
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                size = arrayList3.size();
                int i382 = 0;
                i7 = 0;
                while (i7 < size) {
                }
                if (dg2Var.x5) {
                    accessibilityNodeInfo2.addChild(dg2Var, 495);
                }
                size2 = arrayList5.size();
                int i392 = 0;
                i8 = 0;
                while (i8 < size2) {
                }
                if (dg2Var.x2) {
                    accessibilityNodeInfo2.addChild(dg2Var, 499);
                }
                eg2Var = dg2Var.z2;
                if (eg2Var != null) {
                    accessibilityNodeInfo2.addChild(dg2Var, 492);
                    arrayList8 = dg2Var.z2.g;
                    if (arrayList8 != null) {
                        ArrayList arrayList132 = dg2Var.z2.g;
                        size3 = arrayList132.size();
                        i10 = 0;
                        while (i10 < size3) {
                        }
                    }
                }
                if (dg2Var.v7 != null) {
                }
                b2 = dg2Var.Z8;
                if (b2 != 1) {
                }
                accessibilityNodeInfo2.addChild(dg2Var, 498);
                if (dg2Var.Y7 != null) {
                }
                qh7Var = dg2Var.W5;
                if (qh7Var != null) {
                    int i402 = 0;
                    while (i9 < s1aVar2.g.size()) {
                    }
                }
                if (staticLayoutArr[0] != null) {
                    accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, uo6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                }
                if (dg2Var.n1) {
                }
                accessibilityNodeInfo2.setSelected(true);
                return accessibilityNodeInfo2;
            }
        }
        z5 = false;
        qh7 qh7Var52 = dg2Var.W5;
        if (qh7Var52 == null) {
        }
        qh7 qh7Var62 = dg2Var.W5;
        if (qh7Var62 == null) {
        }
        spannableStringBuilder = dg2Var.S2;
        if (spannableStringBuilder == null) {
        }
        spannableStringBuilder = new SpannableStringBuilder();
        if (dg2Var.l6) {
        }
        accessibilityNodeInfo = obtain2;
        arrayList5 = arrayList4;
        j2 = j;
        if (dg2Var.N9) {
        }
        document = dg2Var.Q1;
        if (document != null) {
            u = mk4.u(document);
            if (u.indexOf(46) != -1) {
            }
        }
        s1aVar = dg2Var.W5.z2;
        if (s1aVar == null) {
        }
        if (!TextUtils.isEmpty(dg2Var.W5.v)) {
        }
        if (dg2Var.Q1 != null) {
            spannableStringBuilder.append((CharSequence) "\n");
            if (dg2Var.W5.z4()) {
            }
            spannableStringBuilder.append((CharSequence) uo6.Y(i6, str4, cn.j0(dg2Var.W5.H0, false, false), cn.j0(dg2Var.D1, false, false)));
        }
        if (!dg2Var.W5.U3()) {
        }
        if (dg2Var.p5 != null) {
        }
        if (dg2Var.Q1 != null) {
        }
        if (!dg2Var.W5.f5()) {
        }
        if (dg2Var.W5.Z3()) {
        }
        if (dg2Var.getRepliesCount() > 0) {
            spannableStringBuilder.append((CharSequence) "\n");
            spannableStringBuilder.append((CharSequence) uo6.G(dg2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
        }
        tL_messageReactions = dg2Var.W5.k.reactions;
        if (tL_messageReactions != null) {
            String str52 = "";
            if (arrayList6.size() != 1) {
            }
        }
        if ((dg2Var.W5.k.flags & 1024) == 0) {
        }
        spannableStringBuilder.append((CharSequence) "\n");
        while (r6 < r5) {
        }
        dg2Var.S2 = spannableStringBuilder;
        dg2Var.T2 = z5;
        dg2Var.U2 = z8;
        dg2Var.V2 = j2;
        if (Build.VERSION.SDK_INT < 24) {
        }
        accessibilityNodeInfo2.setEnabled(true);
        collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
        if (collectionItemInfo != null) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, uo6.M0(2131754932, "AccActionMessageOptions")));
        int iconForCurrentState22 = dg2Var.getIconForCurrentState();
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState22 != 0 ? iconForCurrentState22 != 1 ? iconForCurrentState22 != 2 ? iconForCurrentState22 != 3 ? iconForCurrentState22 != 5 ? dg2Var.W5.D == 16 ? uo6.M0(2131752576, "CallAgain") : null : uo6.M0(2131754929, "AccActionOpenFile") : uo6.M0(2131754937, "AccActionCancelDownload") : uo6.M0(2131754934, "AccActionDownload") : uo6.M0(2131754926, "AccActionPause") : uo6.M0(2131754925, "AccActionPlay")));
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, uo6.M0(2131754933, "AccActionEnterSelectionMode")));
        if (dg2Var.getMiniIconForCurrentState() == 2) {
        }
        if (!dg2Var.d9) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, uo6.M0(2131743777, "SummaryTitle")));
        arrayList7 = dg2Var.W5.C2;
        if (arrayList7 != null) {
        }
        if (!dg2Var.W5.b5()) {
        }
        dg2Var.L4.f(accessibilityNodeInfo2);
        if (dg2Var.O4) {
        }
        if (Build.VERSION.SDK_INT < 24) {
        }
        size = arrayList3.size();
        int i3822 = 0;
        i7 = 0;
        while (i7 < size) {
        }
        if (dg2Var.x5) {
        }
        size2 = arrayList5.size();
        int i3922 = 0;
        i8 = 0;
        while (i8 < size2) {
        }
        if (dg2Var.x2) {
        }
        eg2Var = dg2Var.z2;
        if (eg2Var != null) {
        }
        if (dg2Var.v7 != null) {
        }
        b2 = dg2Var.Z8;
        if (b2 != 1) {
        }
        accessibilityNodeInfo2.addChild(dg2Var, 498);
        if (dg2Var.Y7 != null) {
        }
        qh7Var = dg2Var.W5;
        if (qh7Var != null) {
        }
        if (staticLayoutArr[0] != null) {
        }
        if (dg2Var.n1) {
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
        wf2 wf2Var;
        jf2 jf2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        boolean V;
        CharSequence D;
        dg2 dg2Var = this.a;
        if (i == -1) {
            dg2Var.performAccessibilityAction(i2, bundle);
            return true;
        }
        if (i2 == 64) {
            dg2Var.x3(i, 32768, null);
            return true;
        }
        if (i2 == 16) {
            if (i == 5000) {
                wf2 wf2Var2 = dg2Var.rb;
                if (wf2Var2 != null) {
                    wf2Var2.U(dg2Var, dg2Var.Ia, 0.0f, 0.0f);
                    return true;
                }
            } else if (i >= 6000) {
                int[] iArr = {0};
                o0a b = b(iArr, i);
                if (b != null) {
                    int i3 = iArr[0];
                    CheckBoxBase checkBoxBase = b.r;
                    if (checkBoxBase == null || i3 != 0) {
                        V = b.V(i3 - (checkBoxBase == null ? 0 : 1), dg2Var);
                    } else if (b.p()) {
                        b.f0();
                        V = true;
                    } else {
                        V = false;
                    }
                    if (V) {
                        dg2Var.x3(i, 1, null);
                        int i4 = iArr[0];
                        if (b.r == null || i4 != 0) {
                            D = b.D();
                        } else {
                            D = uo6.M0(b.H() ? 2131754898 : 2131754825, null);
                        }
                        cn.k2(D);
                        return true;
                    }
                }
            } else if (i >= 3000) {
                ClickableSpan a = a(i, true);
                if (a != null) {
                    dg2Var.rb.H(dg2Var, a, false);
                    dg2Var.x3(i, 1, null);
                    return true;
                }
            } else {
                if (i < 2000) {
                    if (i >= 1000) {
                        int i5 = i - 1000;
                        if (i5 < dg2Var.O5.size()) {
                            ur0 ur0Var = (ur0) dg2Var.O5.get(i5);
                            wf2 wf2Var3 = dg2Var.rb;
                            if (wf2Var3 != null && !ur0Var.m) {
                                gt0 gt0Var = ur0Var.j;
                                if (gt0Var != null) {
                                    wf2Var3.t1(dg2Var, gt0Var);
                                } else {
                                    TL_keyboard.KeyboardInlineButton keyboardInlineButton = ur0Var.i;
                                    if (keyboardInlineButton != null) {
                                        wf2Var3.H0(dg2Var, keyboardInlineButton);
                                    }
                                }
                            }
                            dg2Var.x3(i, 1, null);
                            return true;
                        }
                    } else if (i >= 500) {
                        int i6 = i - 500;
                        if (i6 < dg2Var.W4.size()) {
                            bg2 bg2Var = (bg2) dg2Var.W4.get(i6);
                            if (dg2Var.rb != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(bg2Var.s);
                                dg2Var.rb.Y0(dg2Var, arrayList, -1, 0, 0);
                            }
                            dg2Var.x3(i, 1, null);
                            return true;
                        }
                    } else {
                        if (i == 495) {
                            dg2Var.H0();
                            return true;
                        }
                        if (i == 499) {
                            wf2 wf2Var4 = dg2Var.rb;
                            if (wf2Var4 != null) {
                                wf2Var4.n1(dg2Var, dg2Var.B2);
                                return true;
                            }
                        } else if (i == 492) {
                            wf2 wf2Var5 = dg2Var.rb;
                            if (wf2Var5 != null) {
                                wf2Var5.n1(dg2Var, 5);
                                return true;
                            }
                        } else if (i == 491) {
                            wf2 wf2Var6 = dg2Var.rb;
                            if (wf2Var6 != null) {
                                wf2Var6.n1(dg2Var, 5);
                                return true;
                            }
                        } else if (i == 490) {
                            wf2 wf2Var7 = dg2Var.rb;
                            if (wf2Var7 != null) {
                                wf2Var7.n1(dg2Var, 31);
                                return true;
                            }
                        } else if (i == 489) {
                            wf2 wf2Var8 = dg2Var.rb;
                            if (wf2Var8 != null) {
                                wf2Var8.n1(dg2Var, 30);
                                return true;
                            }
                        } else if (i == 498) {
                            wf2 wf2Var9 = dg2Var.rb;
                            if (wf2Var9 != null) {
                                wf2Var9.W0(dg2Var);
                                return true;
                            }
                        } else if (i == 497) {
                            if (dg2Var.rb != null) {
                                if (dg2Var.u6 && !dg2Var.s6) {
                                    TLRPC.MessageReplyHeader messageReplyHeader2 = dg2Var.W5.k.reply_to;
                                }
                                if (dg2Var.W5.L2() || dg2Var.U7 || ((message = dg2Var.W5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null)) {
                                    dg2Var.rb.F(dg2Var, dg2Var.W5.R1(), 0.0f, 0.0f, false);
                                    return true;
                                }
                            }
                        } else if (i == 494) {
                            wf2 wf2Var10 = dg2Var.rb;
                            if (wf2Var10 != null) {
                                TLRPC.Chat chat = dg2Var.Ta;
                                if (chat != null) {
                                    wf2Var10.R1(dg2Var, chat, dg2Var.W5.k.fwd_from.channel_post, dg2Var.k1, dg2Var.l1, false);
                                    return true;
                                }
                                TLRPC.User user = dg2Var.Ra;
                                if (user != null) {
                                    wf2Var10.U(dg2Var, user, dg2Var.k1, dg2Var.l1);
                                    return true;
                                }
                                if (dg2Var.Ua != null) {
                                    wf2Var10.O0(dg2Var);
                                    return true;
                                }
                            }
                        } else if (i == 496) {
                            wf2 wf2Var11 = dg2Var.rb;
                            if (wf2Var11 != null) {
                                if (dg2Var.A6) {
                                    wf2Var11.W0(dg2Var);
                                    return true;
                                }
                                wf2Var11.B0(dg2Var);
                                return true;
                            }
                        } else if (i == 493 && (jf2Var = dg2Var.P4) != null) {
                            jf2Var.t();
                            return true;
                        }
                    }
                    return false;
                }
                ClickableSpan a2 = a(i, false);
                if (a2 != null) {
                    dg2Var.rb.H(dg2Var, a2, false);
                    dg2Var.x3(i, 1, null);
                    return true;
                }
            }
        } else if (i2 == 32) {
            ClickableSpan a3 = a(i, i >= 3000);
            if (a3 != null && (wf2Var = dg2Var.rb) != null) {
                wf2Var.H(dg2Var, a3, true);
                dg2Var.x3(i, 2, null);
            }
        }
        return true;
    }
}
