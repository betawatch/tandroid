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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ie2 extends AccessibilityNodeProvider {
    public final bf2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public ie2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i == 5000) {
            return null;
        }
        bf2 bf2Var = this.a;
        if (z) {
            int i2 = i - 3000;
            CharSequence charSequence = bf2Var.W5.z;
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
        CharSequence charSequence2 = bf2Var.W5.v;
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

    public final yz9 b(int[] iArr, int i) {
        d1a d1aVar;
        ug7 ug7Var = this.a.W5;
        if (ug7Var == null || (d1aVar = ug7Var.y2) == null) {
            return null;
        }
        ArrayList arrayList = d1aVar.g;
        int i2 = i - 6000;
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            yz9 yz9Var = (yz9) arrayList.get(i4);
            if (yz9Var.T()) {
                int C = yz9Var.C() + (yz9Var.r == null ? 0 : 1) + i3;
                if (i2 < C) {
                    iArr[0] = i2 - i3;
                    return yz9Var;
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
        d1a d1aVar;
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
        cf2 cf2Var;
        byte b2;
        ug7 ug7Var;
        d1a d1aVar2;
        int i9;
        RectF rectF;
        ArrayList arrayList8;
        int size3;
        int i10;
        int[] iArr = {0, 0};
        bf2 bf2Var = this.a;
        bf2Var.getLocationOnScreen(iArr);
        ArrayList arrayList9 = bf2Var.W4;
        ArrayList arrayList10 = bf2Var.O5;
        StaticLayout[] staticLayoutArr2 = bf2Var.L9;
        SparseArray sparseArray = bf2Var.Wb;
        if (i != -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setSource(bf2Var, i);
            obtain.setParent(bf2Var);
            obtain.setPackageName(bf2Var.getContext().getPackageName());
            Rect rect = this.d;
            if (i == 5000) {
                TLRPC.User user = bf2Var.Ia;
                if (user != null) {
                    obtain.setText(muc.r(user));
                    float f = bf2Var.B9;
                    int i11 = (int) f;
                    float f2 = bf2Var.C9;
                    rect.set(i11, (int) f2, (int) (f + bf2Var.z9), (int) (f2 + (bf2Var.p9 != null ? r4.getHeight() : 10)));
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
                yz9 b3 = b(iArr2, i);
                if (b3 != null) {
                    obtain.setText(b3.y(iArr2[0]));
                    b3.x(iArr2[0], rect);
                    rect.offset(bf2Var.r0, bf2Var.x0);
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
                CharSequence charSequence = bf2Var.W5.z;
                if ((charSequence instanceof Spannable) && bf2Var.s3 != null) {
                    Spannable spannable = (Spannable) charSequence;
                    ClickableSpan a = a(i, false);
                    if (a != null) {
                        int[] Z1 = bf2.Z1(spannable, a);
                        obtain.setText(spannable.subSequence(Z1[0], Z1[1]).toString());
                        ArrayList arrayList11 = bf2Var.s3.f;
                        int size4 = arrayList11.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size4) {
                                z4 = true;
                                break;
                            }
                            Object obj = arrayList11.get(i13);
                            i13++;
                            rg7 rg7Var = (rg7) obj;
                            int length = rg7Var.e.getText().length();
                            int i14 = rg7Var.n;
                            int[] iArr3 = iArr;
                            int i15 = Z1[0];
                            if (i14 <= i15) {
                                int i16 = length + i14;
                                int i17 = Z1[1];
                                if (i16 >= i17) {
                                    rg7Var.e.getSelectionPath(i15 - i14, i17 - i14, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) rg7Var.r(bf2Var.s3.f, bf2Var.Hb));
                                    rect.offset(bf2Var.r0, bf2Var.x0);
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
                CharSequence charSequence2 = bf2Var.W5.v;
                if (charSequence2 instanceof Spannable) {
                    Spannable spannable2 = (Spannable) charSequence2;
                    ClickableSpan a2 = a(i, false);
                    if (a2 != null) {
                        int[] Z12 = bf2.Z1(spannable2, a2);
                        obtain.setText(spannable2.subSequence(Z12[0], Z12[1]).toString());
                        ArrayList arrayList12 = bf2Var.W5.B2;
                        int size5 = arrayList12.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size5) {
                                z3 = true;
                                break;
                            }
                            Object obj2 = arrayList12.get(i18);
                            i18++;
                            rg7 rg7Var2 = (rg7) obj2;
                            int length2 = rg7Var2.e.getText().length();
                            int i19 = rg7Var2.n;
                            int i20 = Z12[0];
                            if (i19 <= i20) {
                                int i21 = length2 + i19;
                                arrayList2 = arrayList12;
                                int i22 = Z12[1];
                                if (i21 >= i22) {
                                    rg7Var2.e.getSelectionPath(i20 - i19, i22 - i19, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) rg7Var2.r(bf2Var.W5.B2, bf2Var.Hb));
                                    rect.offset(bf2Var.r0, bf2Var.x0);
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
                    vq0 vq0Var = (vq0) arrayList10.get(i24);
                    if (!vq0Var.b) {
                        obtain.setText(vq0Var.h.i());
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        obtain.setClickable(true);
                        obtain.addAction(16);
                        float f3 = vq0Var.c;
                        float f4 = bf2Var.Q5;
                        int i25 = vq0Var.d;
                        rect.set((int) (f3 * f4), i25, (int) ((f3 + vq0Var.e) * f4), vq0Var.f + i25);
                        rect.offset(bf2Var.W5.T3() ? (bf2Var.getMeasuredWidth() - bf2Var.getWidthForButtons()) - cm.M(10.0f) : bf2Var.V6 + cm.M(bf2Var.I6 ? 1.0f : 7.0f), bf2Var.m7);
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
                    af2 af2Var = (af2) arrayList9.get(i26);
                    StringBuilder sb = new StringBuilder(af2Var.p.getText());
                    if (bf2Var.c5) {
                        obtain.setSelected(af2Var.i);
                        sb.append(", ");
                        sb.append(af2Var.d);
                        sb.append("%");
                        TLRPC.Poll poll = bf2Var.p5;
                        if (poll != null && poll.quiz && (af2Var.i || af2Var.l)) {
                            sb.append(", ");
                            if (af2Var.l) {
                                str2 = "AccDescrQuizCorrectAnswer";
                                i3 = 2131754791;
                            } else {
                                str2 = "AccDescrQuizIncorrectAnswer";
                                i3 = 2131754789;
                            }
                            sb.append(on6.M0(i3, str2));
                        }
                    } else {
                        obtain.setClassName("android.widget.Button");
                    }
                    obtain.setText(sb);
                    obtain.setEnabled(true);
                    obtain.addAction(16);
                    int i27 = af2Var.b + bf2Var.tb;
                    int M = bf2Var.j7 - cm.M(76.0f);
                    int i28 = af2Var.a;
                    rect.set(i28, i27, M + i28, af2Var.c + i27);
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
                obtain.setText(on6.L0(2131754790));
                obtain.addAction(16);
                rect.set(bf2Var.u5 - cm.M(8.0f), bf2Var.v5 - cm.M(8.0f), cm.M(32.0f) + bf2Var.u5, cm.M(32.0f) + bf2Var.v5);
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
                StaticLayout staticLayout2 = bf2Var.u2;
                if (staticLayout2 != null) {
                    obtain.setText(staticLayout2.getText());
                }
                obtain.addAction(16);
                bf2Var.P2.round(rect);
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
                StaticLayout staticLayout3 = bf2Var.r2;
                if (staticLayout3 != null) {
                    obtain.setText(staticLayout3.getText());
                }
                obtain.addAction(16);
                bf2Var.y2.round(rect);
                cf2 cf2Var2 = bf2Var.z2;
                if (cf2Var2 != null && (arrayList = cf2Var2.g) != null && arrayList.size() > 1) {
                    xe2 xe2Var = (xe2) bf2Var.z2.g.get(0);
                    if (!xe2Var.e.isEmpty()) {
                        rect.set(rect.left, rect.top, rect.right, (int) (rect.bottom - xe2Var.e.height()));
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
                        if (bf2Var.K2(bf2Var.W5)) {
                            obtain.setContentDescription(on6.M0(2131754814, "AccDescrOpenChat"));
                        } else {
                            obtain.setContentDescription(on6.M0(2131745057, "ShareFile"));
                        }
                        obtain.addAction(16);
                        int i30 = (int) bf2Var.l9;
                        rect.set(i30, (int) bf2Var.m9, cm.M(40.0f) + i30, cm.M(32.0f) + ((int) bf2Var.m9));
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
                        StringBuilder sb2 = new StringBuilder(on6.M0(2131745867, "Reply"));
                        sb2.append(", ");
                        StaticLayout staticLayout4 = bf2Var.Y7;
                        if (staticLayout4 != null) {
                            sb2.append(staticLayout4.getText());
                            sb2.append(", ");
                        }
                        StaticLayout staticLayout5 = bf2Var.Z7;
                        if (staticLayout5 != null) {
                            sb2.append(staticLayout5.getText());
                        }
                        obtain.setContentDescription(sb2.toString());
                        obtain.addAction(16);
                        int i31 = bf2Var.c8;
                        rect.set(i31, bf2Var.d8, Math.max(bf2Var.f8, bf2Var.h8) + i31, bf2Var.d8 + ((int) bf2Var.e8));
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
                        float f5 = bf2Var.O9;
                        float[] fArr = bf2Var.R9;
                        int min = (int) Math.min(f5 - fArr[0], f5 - fArr[1]);
                        int i33 = bf2Var.P9;
                        rect.set(min, i33, bf2Var.M9 + min, bf2Var.Q9 + i33);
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
                        int repliesCount = bf2Var.getRepliesCount();
                        ug7 ug7Var2 = bf2Var.W5;
                        if (ug7Var2 == null || ug7Var2.W5() || bf2Var.W5.L2()) {
                            S = (bf2Var.A6 || repliesCount <= 0) ? null : on6.S(null, repliesCount);
                        } else if (bf2Var.A6) {
                            S = on6.M0(2131743071, "ViewInChat");
                        } else {
                            S = repliesCount == 0 ? on6.M0(2131748690, "LeaveAComment") : on6.G(repliesCount, "CommentsCount", new Object[0]);
                        }
                        if (S != null) {
                            obtain.setText(S);
                        }
                        obtain.addAction(16);
                        rect.set(bf2Var.G7);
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
                        if (bf2Var.W5.Y4()) {
                            str = "AccActionCloseTranscription";
                            i2 = 2131754935;
                        } else {
                            str = "AccActionOpenTranscription";
                            i2 = 2131754927;
                        }
                        obtain.setText(on6.M0(i2, str));
                        obtain.addAction(16);
                        if (bf2Var.P4 != null) {
                            rect.set((int) bf2Var.E1().b, (int) bf2Var.E1().c, (int) (bf2Var.E1().b + bf2Var.P4.G()), (int) (bf2Var.E1().c + bf2Var.P4.j()));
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
                    cf2 cf2Var3 = bf2Var.z2;
                    if (cf2Var3 == null || i34 >= cf2Var3.g.size()) {
                        break;
                    }
                    xe2 xe2Var2 = (xe2) bf2Var.z2.g.get(i34);
                    if (xe2Var2.a == b4) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        StaticLayout staticLayout6 = xe2Var2.d;
                        if (staticLayout6 != null) {
                            obtain.setText(staticLayout6.getText());
                        }
                        obtain.addAction(16);
                        xe2Var2.e.round(rect);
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
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(bf2Var);
        bf2Var.onInitializeAccessibilityNodeInfo(obtain2);
        ug7 ug7Var3 = bf2Var.W5;
        if (ug7Var3 != null && ug7Var3.S3()) {
            ug7 ug7Var4 = bf2Var.W5;
            if (!ug7Var4.r1 && ug7Var4.K4()) {
                z5 = true;
                ug7 ug7Var5 = bf2Var.W5;
                boolean z8 = ug7Var5 == null && ug7Var5.W2();
                ug7 ug7Var6 = bf2Var.W5;
                j = ug7Var6 == null ? ug7Var6.H0 : 0L;
                spannableStringBuilder = bf2Var.S2;
                if (spannableStringBuilder == null) {
                    staticLayoutArr = staticLayoutArr2;
                    if (bf2Var.T2 == z5 && bf2Var.U2 == z8) {
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList10;
                        if (bf2Var.V2 == j) {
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
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, on6.M0(2131754932, "AccActionMessageOptions")));
                            int iconForCurrentState = bf2Var.getIconForCurrentState();
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 0 ? iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? iconForCurrentState != 5 ? bf2Var.W5.D == 16 ? on6.M0(2131752608, "CallAgain") : null : on6.M0(2131754929, "AccActionOpenFile") : on6.M0(2131754937, "AccActionCancelDownload") : on6.M0(2131754934, "AccActionDownload") : on6.M0(2131754926, "AccActionPause") : on6.M0(2131754925, "AccActionPlay")));
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, on6.M0(2131754933, "AccActionEnterSelectionMode")));
                            if (bf2Var.getMiniIconForCurrentState() == 2) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_small_button, on6.M0(2131754934, "AccActionDownload")));
                            }
                            if (!bf2Var.d9 || bf2Var.A8) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, on6.M0(2131743848, "SummaryTitle")));
                            }
                            arrayList7 = bf2Var.W5.B2;
                            if (arrayList7 != null) {
                                int size6 = arrayList7.size();
                                int i35 = 0;
                                while (true) {
                                    if (i35 >= size6) {
                                        break;
                                    }
                                    Object obj3 = arrayList7.get(i35);
                                    i35++;
                                    if (((rg7) obj3).R) {
                                        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_copy_code, on6.M0(2131751724, "CopyCode")));
                                        break;
                                    }
                                }
                            }
                            if ((!bf2Var.W5.U4() || bf2Var.W5.l4() || bf2Var.W5.N3()) && MediaController.x().H(bf2Var.W5)) {
                                bf2Var.L4.f(accessibilityNodeInfo2);
                            }
                            if (bf2Var.O4 && bf2Var.P4 != null) {
                                accessibilityNodeInfo2.addChild(bf2Var, 493);
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                                if (bf2Var.l6 && bf2Var.Ia != null && !bf2Var.W5.S3()) {
                                    accessibilityNodeInfo2.addChild(bf2Var, 5000);
                                }
                                CharSequence charSequence3 = bf2Var.W5.v;
                                if (charSequence3 instanceof Spannable) {
                                    Spannable spannable3 = (Spannable) charSequence3;
                                    int i36 = 0;
                                    for (CharacterStyle characterStyle : (CharacterStyle[]) spannable3.getSpans(0, spannable3.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(bf2Var, i36 + 2000);
                                        i36++;
                                    }
                                }
                                CharSequence charSequence4 = bf2Var.W5.z;
                                if ((charSequence4 instanceof Spannable) && bf2Var.s3 != null) {
                                    Spannable spannable4 = (Spannable) charSequence4;
                                    int i37 = 0;
                                    for (CharacterStyle characterStyle2 : (CharacterStyle[]) spannable4.getSpans(0, spannable4.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(bf2Var, i37 + 3000);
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
                                accessibilityNodeInfo2.addChild(bf2Var, i38 + 1000);
                                i38++;
                            }
                            if (bf2Var.x5 && bf2Var.u5 != -1 && bf2Var.W5.X3()) {
                                accessibilityNodeInfo2.addChild(bf2Var, 495);
                            }
                            size2 = arrayList5.size();
                            int i39 = 0;
                            i8 = 0;
                            while (i8 < size2) {
                                Object obj5 = arrayList5.get(i8);
                                i8++;
                                accessibilityNodeInfo2.addChild(bf2Var, i39 + 500);
                                i39++;
                            }
                            if (bf2Var.x2 && !bf2Var.P2.isEmpty()) {
                                accessibilityNodeInfo2.addChild(bf2Var, 499);
                            }
                            cf2Var = bf2Var.z2;
                            if (cf2Var != null && cf2Var.b && (rectF = bf2Var.y2) != null && !rectF.isEmpty()) {
                                accessibilityNodeInfo2.addChild(bf2Var, 492);
                                arrayList8 = bf2Var.z2.g;
                                if (arrayList8 != null && arrayList8.size() > 1) {
                                    ArrayList arrayList13 = bf2Var.z2.g;
                                    size3 = arrayList13.size();
                                    i10 = 0;
                                    while (i10 < size3) {
                                        Object obj6 = arrayList13.get(i10);
                                        i10++;
                                        xe2 xe2Var3 = (xe2) obj6;
                                        if (bf2Var.z2.d && xe2Var3.a == 5 && !xe2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(bf2Var, 491);
                                        }
                                        if (bf2Var.z2.e && xe2Var3.a == 31 && !xe2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(bf2Var, 490);
                                        }
                                        if (bf2Var.z2.c && xe2Var3.a == 30 && !xe2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(bf2Var, 489);
                                        }
                                    }
                                }
                            }
                            if (bf2Var.v7 != null) {
                                accessibilityNodeInfo2.addChild(bf2Var, 496);
                            }
                            b2 = bf2Var.Z8;
                            if (b2 != 1 || b2 == 2) {
                                accessibilityNodeInfo2.addChild(bf2Var, 498);
                            }
                            if (bf2Var.Y7 != null) {
                                accessibilityNodeInfo2.addChild(bf2Var, 497);
                            }
                            ug7Var = bf2Var.W5;
                            if (ug7Var != null && (d1aVar2 = ug7Var.y2) != null) {
                                int i40 = 0;
                                for (i9 = 0; i9 < d1aVar2.g.size(); i9++) {
                                    yz9 yz9Var = (yz9) d1aVar2.g.get(i9);
                                    if (yz9Var.T()) {
                                        int C = yz9Var.C() + (yz9Var.r == null ? 0 : 1);
                                        for (int i41 = 0; i41 < C; i41++) {
                                            accessibilityNodeInfo2.addChild(bf2Var, i40 + 6000 + i41);
                                        }
                                        i40 += C;
                                    }
                                }
                            }
                            if (staticLayoutArr[0] != null && staticLayoutArr[1] != null) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, on6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                            }
                            if (bf2Var.n1 && bf2Var.getBackground() == null) {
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
                if (bf2Var.l6 || bf2Var.Ia == null || bf2Var.W5.S3()) {
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    j2 = j;
                } else {
                    spannableStringBuilder.append((CharSequence) muc.r(bf2Var.Ia));
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    spannableStringBuilder.setSpan(new he2(this, bf2Var.Ia), 0, spannableStringBuilder.length(), 33);
                    CharSequence adminAccessibilityText = bf2Var.getAdminAccessibilityText();
                    if (TextUtils.isEmpty(adminAccessibilityText)) {
                        j2 = j;
                    } else if (bf2Var.t9) {
                        j2 = j;
                        spannableStringBuilder.append(' ').append((CharSequence) on6.Z(bf2Var.r9 ? 2131754722 : 2131754721, adminAccessibilityText));
                    } else {
                        j2 = j;
                        spannableStringBuilder.append((CharSequence) ", ").append(adminAccessibilityText);
                    }
                    spannableStringBuilder.append('\n');
                }
                if (bf2Var.N9) {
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
                document = bf2Var.Q1;
                if (document != null && bf2Var.P1 == 1) {
                    t = kj4.t(document);
                    if (t.indexOf(46) != -1) {
                        spannableStringBuilder.append((CharSequence) on6.Z(2131754885, t.substring(t.lastIndexOf(46) + 1).toUpperCase(Locale.ROOT)));
                    }
                }
                d1aVar = bf2Var.W5.y2;
                if (d1aVar == null && !d1aVar.g.isEmpty()) {
                    ArrayList arrayList14 = bf2Var.W5.y2.g;
                    int size7 = arrayList14.size();
                    int i43 = 0;
                    while (i43 < size7) {
                        Object obj7 = arrayList14.get(i43);
                        i43++;
                        yz9 yz9Var2 = (yz9) obj7;
                        if (yz9Var2.T()) {
                            int length3 = spannableStringBuilder.length();
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            yz9Var2.l(spannableStringBuilder2);
                            ArrayList arrayList15 = arrayList14;
                            CharSequence z9 = yz9Var2.z();
                            int i44 = size7;
                            CharSequence text = (!yz9Var2.x || (staticLayout = yz9Var2.d) == null) ? null : staticLayout.getText();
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
                } else if (!TextUtils.isEmpty(bf2Var.W5.v)) {
                    CharSequence charSequence5 = bf2Var.W5.v;
                    if (charSequence5 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence5;
                        xn2[] xn2VarArr = (xn2[]) spanned.getSpans(0, spanned.length(), xn2.class);
                        if (xn2VarArr != null && xn2VarArr.length > 0) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence5);
                            Arrays.sort(xn2VarArr, new ln(spanned, (byte) 1));
                            int length4 = xn2VarArr.length;
                            int i45 = 0;
                            while (i45 < length4) {
                                xn2 xn2Var = xn2VarArr[i45];
                                int i46 = length4;
                                int spanStart = spanned.getSpanStart(xn2Var);
                                Spanned spanned2 = spanned;
                                if (spanStart >= 0) {
                                    spannableStringBuilder3.insert(spanStart, (CharSequence) (((Object) (TextUtils.isEmpty(xn2Var.a) ? on6.L0(2131754893) : on6.Z(2131754892, rg7.b(xn2Var.a)))) + ". "));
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
                if (bf2Var.Q1 != null && (((b = bf2Var.P1) == 1 || b == 2 || b == 4) && bf2Var.U3 == 1 && bf2Var.G3 != null)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (bf2Var.W5.s4()) {
                        str4 = "AccDescrDownloadProgress";
                        i6 = 2131754884;
                    } else {
                        str4 = "AccDescrUploadProgress";
                        i6 = 2131754737;
                    }
                    spannableStringBuilder.append((CharSequence) on6.Y(i6, str4, cm.j0(bf2Var.W5.H0, false, false), cm.j0(bf2Var.D1, false, false)));
                }
                if (!bf2Var.W5.N3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) on6.Y(2131754827, "AccDescrMusicInfo", bf2Var.W5.x1(true), bf2Var.W5.z1(true)));
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) on6.z((int) bf2Var.W5.M0()));
                } else if (bf2Var.W5.U4() || bf2Var.Xb) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) on6.z((int) bf2Var.W5.M0()));
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (bf2Var.W5.W2()) {
                        spannableStringBuilder.append((CharSequence) on6.M0(2131754833, "AccDescrMsgNotPlayed"));
                    } else {
                        spannableStringBuilder.append((CharSequence) on6.M0(2131754832, "AccDescrMsgPlayed"));
                    }
                }
                if (bf2Var.p5 != null) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) bf2Var.p5.question.text);
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (bf2Var.d5) {
                        M0 = on6.M0(2131750649, "FinalResults");
                    } else {
                        TLRPC.Poll poll2 = bf2Var.p5;
                        boolean z10 = poll2.quiz;
                        boolean z11 = poll2.public_voters;
                        M0 = z10 ? z11 ? on6.M0(2131746051, "QuizPoll") : on6.M0(2131754233, "AnonymousQuizPoll") : z11 ? on6.M0(2131746194, "PublicPoll") : on6.M0(2131754234, "AnonymousPoll");
                    }
                    spannableStringBuilder.append((CharSequence) M0);
                }
                if (bf2Var.Q1 != null) {
                    if (bf2Var.P1 == 4) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) on6.z((int) bf2Var.W5.M0()));
                    }
                    if (bf2Var.U3 == 0 || bf2Var.P1 == 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) cm.j0(bf2Var.Q1.size, false, false));
                    }
                }
                if (!bf2Var.W5.Y4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(bf2Var.W5.m2());
                } else if (ug7.o1(bf2Var.W5.k) != null && !TextUtils.isEmpty(bf2Var.W5.z)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(bf2Var.W5.z);
                }
                if (bf2Var.W5.S3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) on6.Y(2131754784, "AccDescrReceivedDate", on6.M0(2131743632, "TodayAt") + " " + ((Object) bf2Var.Z9)));
                } else if (bf2Var.W5.u4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (bf2Var.W5.r1) {
                        spannableStringBuilder.append((CharSequence) on6.Y(2131754776, "AccDescrScheduledDate", bf2Var.Z9));
                    } else {
                        spannableStringBuilder.append((CharSequence) on6.Y(2131754760, "AccDescrSentDate", on6.M0(2131743632, "TodayAt") + " " + ((Object) bf2Var.Z9)));
                        spannableStringBuilder.append((CharSequence) ", ");
                        if (bf2Var.W5.K4()) {
                            str3 = "AccDescrMsgUnread";
                            i5 = 2131754828;
                        } else {
                            str3 = "AccDescrMsgRead";
                            i5 = 2131754831;
                        }
                        spannableStringBuilder.append((CharSequence) on6.M0(i5, str3));
                    }
                } else if (bf2Var.W5.s4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) on6.M0(2131754830, "AccDescrMsgSending"));
                    RadialProgress2 radialProgress2 = bf2Var.T0;
                    float f6 = (radialProgress2.c ? radialProgress2.j : radialProgress2.i).w;
                    if (f6 > 0.0f) {
                        spannableStringBuilder.append((CharSequence) Integer.toString(Math.round(f6 * 100.0f))).append((CharSequence) "%");
                    }
                } else if (bf2Var.W5.r4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) on6.M0(2131754829, "AccDescrMsgSendingError"));
                }
                if (bf2Var.getRepliesCount() > 0 && !bf2Var.F7) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) on6.G(bf2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
                }
                tL_messageReactions = bf2Var.W5.k.reactions;
                if (tL_messageReactions != null && (arrayList6 = tL_messageReactions.results) != null) {
                    String str5 = "";
                    if (arrayList6.size() != 1) {
                        TLRPC.ReactionCount reactionCount = bf2Var.W5.k.reactions.results.get(0);
                        TLRPC.Reaction reaction = reactionCount.reaction;
                        String str6 = reaction instanceof TLRPC.TL_reactionEmoji ? ((TLRPC.TL_reactionEmoji) reaction).emoticon : "";
                        int i47 = reactionCount.count;
                        if (i47 == 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            ArrayList<TLRPC.MessagePeerReaction> arrayList16 = bf2Var.W5.k.reactions.recent_reactions;
                            if (arrayList16 == null || arrayList16.size() != 1 || (messagePeerReaction = bf2Var.W5.k.reactions.recent_reactions.get(0)) == null) {
                                z6 = false;
                            } else {
                                TLRPC.User X1 = ep7.s1(bf2Var.g6).X1(Long.valueOf(ug7.C1(messagePeerReaction.peer_id)));
                                z6 = muc.D(X1);
                                if (X1 != null) {
                                    str5 = muc.j(X1);
                                }
                            }
                            if (z6) {
                                spannableStringBuilder.append((CharSequence) on6.Y(2131754720, "AccDescrYouReactedWith", str6));
                            } else {
                                spannableStringBuilder.append((CharSequence) on6.Y(2131754786, "AccDescrReactedWith", str5, str6));
                            }
                        } else if (i47 > 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            spannableStringBuilder.append((CharSequence) on6.G(reactionCount.count, "AccDescrNumberOfPeopleReactions", str6));
                        }
                    } else {
                        spannableStringBuilder.append((CharSequence) on6.M0(2131745993, "Reactions")).append((CharSequence) ": ");
                        int size8 = bf2Var.W5.k.reactions.results.size();
                        int i48 = 0;
                        while (i48 < size8) {
                            TLRPC.ReactionCount reactionCount2 = bf2Var.W5.k.reactions.results.get(i48);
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
                if ((bf2Var.W5.k.flags & 1024) == 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i4 = 0;
                    spannableStringBuilder.append((CharSequence) on6.G(bf2Var.W5.k.views, "AccDescrNumberOfViews", new Object[0]));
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
                bf2Var.S2 = spannableStringBuilder;
                bf2Var.T2 = z5;
                bf2Var.U2 = z8;
                bf2Var.V2 = j2;
                if (Build.VERSION.SDK_INT < 24) {
                }
                accessibilityNodeInfo2.setEnabled(true);
                collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, on6.M0(2131754932, "AccActionMessageOptions")));
                int iconForCurrentState2 = bf2Var.getIconForCurrentState();
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState2 != 0 ? iconForCurrentState2 != 1 ? iconForCurrentState2 != 2 ? iconForCurrentState2 != 3 ? iconForCurrentState2 != 5 ? bf2Var.W5.D == 16 ? on6.M0(2131752608, "CallAgain") : null : on6.M0(2131754929, "AccActionOpenFile") : on6.M0(2131754937, "AccActionCancelDownload") : on6.M0(2131754934, "AccActionDownload") : on6.M0(2131754926, "AccActionPause") : on6.M0(2131754925, "AccActionPlay")));
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, on6.M0(2131754933, "AccActionEnterSelectionMode")));
                if (bf2Var.getMiniIconForCurrentState() == 2) {
                }
                if (!bf2Var.d9) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, on6.M0(2131743848, "SummaryTitle")));
                arrayList7 = bf2Var.W5.B2;
                if (arrayList7 != null) {
                }
                if (!bf2Var.W5.U4()) {
                }
                bf2Var.L4.f(accessibilityNodeInfo2);
                if (bf2Var.O4) {
                    accessibilityNodeInfo2.addChild(bf2Var, 493);
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                size = arrayList3.size();
                int i382 = 0;
                i7 = 0;
                while (i7 < size) {
                }
                if (bf2Var.x5) {
                    accessibilityNodeInfo2.addChild(bf2Var, 495);
                }
                size2 = arrayList5.size();
                int i392 = 0;
                i8 = 0;
                while (i8 < size2) {
                }
                if (bf2Var.x2) {
                    accessibilityNodeInfo2.addChild(bf2Var, 499);
                }
                cf2Var = bf2Var.z2;
                if (cf2Var != null) {
                    accessibilityNodeInfo2.addChild(bf2Var, 492);
                    arrayList8 = bf2Var.z2.g;
                    if (arrayList8 != null) {
                        ArrayList arrayList132 = bf2Var.z2.g;
                        size3 = arrayList132.size();
                        i10 = 0;
                        while (i10 < size3) {
                        }
                    }
                }
                if (bf2Var.v7 != null) {
                }
                b2 = bf2Var.Z8;
                if (b2 != 1) {
                }
                accessibilityNodeInfo2.addChild(bf2Var, 498);
                if (bf2Var.Y7 != null) {
                }
                ug7Var = bf2Var.W5;
                if (ug7Var != null) {
                    int i402 = 0;
                    while (i9 < d1aVar2.g.size()) {
                    }
                }
                if (staticLayoutArr[0] != null) {
                    accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, on6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                }
                if (bf2Var.n1) {
                }
                accessibilityNodeInfo2.setSelected(true);
                return accessibilityNodeInfo2;
            }
        }
        z5 = false;
        ug7 ug7Var52 = bf2Var.W5;
        if (ug7Var52 == null) {
        }
        ug7 ug7Var62 = bf2Var.W5;
        if (ug7Var62 == null) {
        }
        spannableStringBuilder = bf2Var.S2;
        if (spannableStringBuilder == null) {
        }
        spannableStringBuilder = new SpannableStringBuilder();
        if (bf2Var.l6) {
        }
        accessibilityNodeInfo = obtain2;
        arrayList5 = arrayList4;
        j2 = j;
        if (bf2Var.N9) {
        }
        document = bf2Var.Q1;
        if (document != null) {
            t = kj4.t(document);
            if (t.indexOf(46) != -1) {
            }
        }
        d1aVar = bf2Var.W5.y2;
        if (d1aVar == null) {
        }
        if (!TextUtils.isEmpty(bf2Var.W5.v)) {
        }
        if (bf2Var.Q1 != null) {
            spannableStringBuilder.append((CharSequence) "\n");
            if (bf2Var.W5.s4()) {
            }
            spannableStringBuilder.append((CharSequence) on6.Y(i6, str4, cm.j0(bf2Var.W5.H0, false, false), cm.j0(bf2Var.D1, false, false)));
        }
        if (!bf2Var.W5.N3()) {
        }
        if (bf2Var.p5 != null) {
        }
        if (bf2Var.Q1 != null) {
        }
        if (!bf2Var.W5.Y4()) {
        }
        if (bf2Var.W5.S3()) {
        }
        if (bf2Var.getRepliesCount() > 0) {
            spannableStringBuilder.append((CharSequence) "\n");
            spannableStringBuilder.append((CharSequence) on6.G(bf2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
        }
        tL_messageReactions = bf2Var.W5.k.reactions;
        if (tL_messageReactions != null) {
            String str52 = "";
            if (arrayList6.size() != 1) {
            }
        }
        if ((bf2Var.W5.k.flags & 1024) == 0) {
        }
        spannableStringBuilder.append((CharSequence) "\n");
        while (r6 < r5) {
        }
        bf2Var.S2 = spannableStringBuilder;
        bf2Var.T2 = z5;
        bf2Var.U2 = z8;
        bf2Var.V2 = j2;
        if (Build.VERSION.SDK_INT < 24) {
        }
        accessibilityNodeInfo2.setEnabled(true);
        collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
        if (collectionItemInfo != null) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, on6.M0(2131754932, "AccActionMessageOptions")));
        int iconForCurrentState22 = bf2Var.getIconForCurrentState();
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState22 != 0 ? iconForCurrentState22 != 1 ? iconForCurrentState22 != 2 ? iconForCurrentState22 != 3 ? iconForCurrentState22 != 5 ? bf2Var.W5.D == 16 ? on6.M0(2131752608, "CallAgain") : null : on6.M0(2131754929, "AccActionOpenFile") : on6.M0(2131754937, "AccActionCancelDownload") : on6.M0(2131754934, "AccActionDownload") : on6.M0(2131754926, "AccActionPause") : on6.M0(2131754925, "AccActionPlay")));
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, on6.M0(2131754933, "AccActionEnterSelectionMode")));
        if (bf2Var.getMiniIconForCurrentState() == 2) {
        }
        if (!bf2Var.d9) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, on6.M0(2131743848, "SummaryTitle")));
        arrayList7 = bf2Var.W5.B2;
        if (arrayList7 != null) {
        }
        if (!bf2Var.W5.U4()) {
        }
        bf2Var.L4.f(accessibilityNodeInfo2);
        if (bf2Var.O4) {
        }
        if (Build.VERSION.SDK_INT < 24) {
        }
        size = arrayList3.size();
        int i3822 = 0;
        i7 = 0;
        while (i7 < size) {
        }
        if (bf2Var.x5) {
        }
        size2 = arrayList5.size();
        int i3922 = 0;
        i8 = 0;
        while (i8 < size2) {
        }
        if (bf2Var.x2) {
        }
        cf2Var = bf2Var.z2;
        if (cf2Var != null) {
        }
        if (bf2Var.v7 != null) {
        }
        b2 = bf2Var.Z8;
        if (b2 != 1) {
        }
        accessibilityNodeInfo2.addChild(bf2Var, 498);
        if (bf2Var.Y7 != null) {
        }
        ug7Var = bf2Var.W5;
        if (ug7Var != null) {
        }
        if (staticLayoutArr[0] != null) {
        }
        if (bf2Var.n1) {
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
        ve2 ve2Var;
        je2 je2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        boolean V;
        CharSequence D;
        bf2 bf2Var = this.a;
        if (i == -1) {
            bf2Var.performAccessibilityAction(i2, bundle);
            return true;
        }
        if (i2 == 64) {
            bf2Var.p3(i, 32768, null);
            return true;
        }
        if (i2 == 16) {
            if (i == 5000) {
                ve2 ve2Var2 = bf2Var.rb;
                if (ve2Var2 != null) {
                    ve2Var2.X(bf2Var, bf2Var.Ia, 0.0f, 0.0f);
                    return true;
                }
            } else if (i >= 6000) {
                int[] iArr = {0};
                yz9 b = b(iArr, i);
                if (b != null) {
                    int i3 = iArr[0];
                    CheckBoxBase checkBoxBase = b.r;
                    if (checkBoxBase == null || i3 != 0) {
                        V = b.V(i3 - (checkBoxBase == null ? 0 : 1), bf2Var);
                    } else if (b.p()) {
                        b.f0();
                        V = true;
                    } else {
                        V = false;
                    }
                    if (V) {
                        bf2Var.p3(i, 1, null);
                        int i4 = iArr[0];
                        if (b.r == null || i4 != 0) {
                            D = b.D();
                        } else {
                            D = on6.M0(b.H() ? 2131754898 : 2131754825, null);
                        }
                        cm.j2(D);
                        return true;
                    }
                }
            } else if (i >= 3000) {
                ClickableSpan a = a(i, true);
                if (a != null) {
                    bf2Var.rb.J(bf2Var, a, false);
                    bf2Var.p3(i, 1, null);
                    return true;
                }
            } else {
                if (i < 2000) {
                    if (i >= 1000) {
                        int i5 = i - 1000;
                        if (i5 < bf2Var.O5.size()) {
                            vq0 vq0Var = (vq0) bf2Var.O5.get(i5);
                            ve2 ve2Var3 = bf2Var.rb;
                            if (ve2Var3 != null && !vq0Var.m) {
                                hs0 hs0Var = vq0Var.j;
                                if (hs0Var != null) {
                                    ve2Var3.v1(bf2Var, hs0Var);
                                } else {
                                    TL_keyboard.KeyboardInlineButton keyboardInlineButton = vq0Var.i;
                                    if (keyboardInlineButton != null) {
                                        ve2Var3.I0(bf2Var, keyboardInlineButton);
                                    }
                                }
                            }
                            bf2Var.p3(i, 1, null);
                            return true;
                        }
                    } else if (i >= 500) {
                        int i6 = i - 500;
                        if (i6 < bf2Var.W4.size()) {
                            af2 af2Var = (af2) bf2Var.W4.get(i6);
                            if (bf2Var.rb != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(af2Var.s);
                                bf2Var.rb.a1(bf2Var, arrayList, -1, 0, 0);
                            }
                            bf2Var.p3(i, 1, null);
                            return true;
                        }
                    } else {
                        if (i == 495) {
                            bf2Var.F0();
                            return true;
                        }
                        if (i == 499) {
                            ve2 ve2Var4 = bf2Var.rb;
                            if (ve2Var4 != null) {
                                ve2Var4.p1(bf2Var, bf2Var.B2);
                                return true;
                            }
                        } else if (i == 492) {
                            ve2 ve2Var5 = bf2Var.rb;
                            if (ve2Var5 != null) {
                                ve2Var5.p1(bf2Var, 5);
                                return true;
                            }
                        } else if (i == 491) {
                            ve2 ve2Var6 = bf2Var.rb;
                            if (ve2Var6 != null) {
                                ve2Var6.p1(bf2Var, 5);
                                return true;
                            }
                        } else if (i == 490) {
                            ve2 ve2Var7 = bf2Var.rb;
                            if (ve2Var7 != null) {
                                ve2Var7.p1(bf2Var, 31);
                                return true;
                            }
                        } else if (i == 489) {
                            ve2 ve2Var8 = bf2Var.rb;
                            if (ve2Var8 != null) {
                                ve2Var8.p1(bf2Var, 30);
                                return true;
                            }
                        } else if (i == 498) {
                            ve2 ve2Var9 = bf2Var.rb;
                            if (ve2Var9 != null) {
                                ve2Var9.Y0(bf2Var);
                                return true;
                            }
                        } else if (i == 497) {
                            if (bf2Var.rb != null) {
                                if (bf2Var.u6 && !bf2Var.s6) {
                                    TLRPC.MessageReplyHeader messageReplyHeader2 = bf2Var.W5.k.reply_to;
                                }
                                if (bf2Var.W5.G2() || bf2Var.U7 || ((message = bf2Var.W5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null)) {
                                    bf2Var.rb.H(bf2Var, bf2Var.W5.O1(), 0.0f, 0.0f, false);
                                    return true;
                                }
                            }
                        } else if (i == 494) {
                            ve2 ve2Var10 = bf2Var.rb;
                            if (ve2Var10 != null) {
                                TLRPC.Chat chat = bf2Var.Ta;
                                if (chat != null) {
                                    ve2Var10.P1(bf2Var, chat, bf2Var.W5.k.fwd_from.channel_post, bf2Var.k1, bf2Var.l1, false);
                                    return true;
                                }
                                TLRPC.User user = bf2Var.Ra;
                                if (user != null) {
                                    ve2Var10.X(bf2Var, user, bf2Var.k1, bf2Var.l1);
                                    return true;
                                }
                                if (bf2Var.Ua != null) {
                                    ve2Var10.Q0(bf2Var);
                                    return true;
                                }
                            }
                        } else if (i == 496) {
                            ve2 ve2Var11 = bf2Var.rb;
                            if (ve2Var11 != null) {
                                if (bf2Var.A6) {
                                    ve2Var11.Y0(bf2Var);
                                    return true;
                                }
                                ve2Var11.D0(bf2Var);
                                return true;
                            }
                        } else if (i == 493 && (je2Var = bf2Var.P4) != null) {
                            je2Var.t();
                            return true;
                        }
                    }
                    return false;
                }
                ClickableSpan a2 = a(i, false);
                if (a2 != null) {
                    bf2Var.rb.J(bf2Var, a2, false);
                    bf2Var.p3(i, 1, null);
                    return true;
                }
            }
        } else if (i2 == 32) {
            ClickableSpan a3 = a(i, i >= 3000);
            if (a3 != null && (ve2Var = bf2Var.rb) != null) {
                ve2Var.J(bf2Var, a3, true);
                bf2Var.p3(i, 2, null);
            }
        }
        return true;
    }
}
