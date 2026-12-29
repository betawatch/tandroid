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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uc2 extends AccessibilityNodeProvider {
    public final pd2 a;
    private Path b = new Path();
    public final RectF c = new RectF();
    public final Rect d = new Rect();

    public uc2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public final ClickableSpan a(int i, boolean z) {
        if (i == 5000) {
            return null;
        }
        pd2 pd2Var = this.a;
        if (z) {
            int i2 = i - 3000;
            CharSequence charSequence = pd2Var.W5.z;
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
        CharSequence charSequence2 = pd2Var.W5.v;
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

    public final tt9 b(int[] iArr, int i) {
        xu9 xu9Var;
        dc7 dc7Var = this.a.W5;
        if (dc7Var == null || (xu9Var = dc7Var.z2) == null) {
            return null;
        }
        ArrayList arrayList = xu9Var.g;
        int i2 = i - 6000;
        if (i2 < 0) {
            return null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            tt9 tt9Var = (tt9) arrayList.get(i4);
            if (tt9Var.S()) {
                int C = tt9Var.C() + (tt9Var.r == null ? 0 : 1) + i3;
                if (i2 < C) {
                    iArr[0] = i2 - i3;
                    return tt9Var;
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
        xu9 xu9Var;
        iic iicVar;
        int i4;
        ArrayList<TLRPC.ReactionCount> arrayList6;
        boolean z6;
        cic cicVar;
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
        qd2 qd2Var;
        byte b2;
        dc7 dc7Var;
        xu9 xu9Var2;
        int i9;
        RectF rectF;
        ArrayList arrayList8;
        int size3;
        int i10;
        int[] iArr = {0, 0};
        pd2 pd2Var = this.a;
        pd2Var.getLocationOnScreen(iArr);
        ArrayList arrayList9 = pd2Var.W4;
        ArrayList arrayList10 = pd2Var.O5;
        StaticLayout[] staticLayoutArr2 = pd2Var.Y9;
        SparseArray sparseArray = pd2Var.kc;
        if (i != -1) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            obtain.setSource(pd2Var, i);
            obtain.setParent(pd2Var);
            obtain.setPackageName(pd2Var.getContext().getPackageName());
            Rect rect = this.d;
            if (i == 5000) {
                k2d k2dVar = pd2Var.Va;
                if (k2dVar != null) {
                    obtain.setText(faf.r(k2dVar));
                    float f = pd2Var.O9;
                    int i11 = (int) f;
                    float f2 = pd2Var.P9;
                    rect.set(i11, (int) f2, (int) (f + pd2Var.M9), (int) (f2 + (pd2Var.C9 != null ? r4.getHeight() : 10)));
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
                tt9 b3 = b(iArr2, i);
                if (b3 != null) {
                    obtain.setText(b3.y(iArr2[0]));
                    b3.x(iArr2[0], rect);
                    rect.offset(pd2Var.r0, pd2Var.x0);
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
                CharSequence charSequence = pd2Var.W5.z;
                if ((charSequence instanceof Spannable) && pd2Var.s3 != null) {
                    Spannable spannable = (Spannable) charSequence;
                    ClickableSpan a = a(i, false);
                    if (a != null) {
                        int[] f22 = pd2.f2(spannable, a);
                        obtain.setText(spannable.subSequence(f22[0], f22[1]).toString());
                        ArrayList arrayList11 = pd2Var.s3.f;
                        int size4 = arrayList11.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size4) {
                                z4 = true;
                                break;
                            }
                            Object obj = arrayList11.get(i13);
                            i13++;
                            zb7 zb7Var = (zb7) obj;
                            int length = zb7Var.e.getText().length();
                            int i14 = zb7Var.n;
                            int[] iArr3 = iArr;
                            int i15 = f22[0];
                            if (i14 <= i15) {
                                int i16 = length + i14;
                                int i17 = f22[1];
                                if (i16 >= i17) {
                                    zb7Var.e.getSelectionPath(i15 - i14, i17 - i14, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) zb7Var.s(pd2Var.s3.f, pd2Var.Vb));
                                    rect.offset(pd2Var.r0, pd2Var.x0);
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
                CharSequence charSequence2 = pd2Var.W5.v;
                if (charSequence2 instanceof Spannable) {
                    Spannable spannable2 = (Spannable) charSequence2;
                    ClickableSpan a2 = a(i, false);
                    if (a2 != null) {
                        int[] f23 = pd2.f2(spannable2, a2);
                        obtain.setText(spannable2.subSequence(f23[0], f23[1]).toString());
                        ArrayList arrayList12 = pd2Var.W5.C2;
                        int size5 = arrayList12.size();
                        int i18 = 0;
                        while (true) {
                            if (i18 >= size5) {
                                z3 = true;
                                break;
                            }
                            Object obj2 = arrayList12.get(i18);
                            i18++;
                            zb7 zb7Var2 = (zb7) obj2;
                            int length2 = zb7Var2.e.getText().length();
                            int i19 = zb7Var2.n;
                            int i20 = f23[0];
                            if (i19 <= i20) {
                                int i21 = length2 + i19;
                                arrayList2 = arrayList12;
                                int i22 = f23[1];
                                if (i21 >= i22) {
                                    zb7Var2.e.getSelectionPath(i20 - i19, i22 - i19, this.b);
                                    this.b.computeBounds(rectF2, true);
                                    rect.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                                    rect.offset(0, (int) zb7Var2.s(pd2Var.W5.C2, pd2Var.Vb));
                                    rect.offset(pd2Var.r0, pd2Var.x0);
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
                    sq0 sq0Var = (sq0) arrayList10.get(i24);
                    if (!sq0Var.b) {
                        obtain.setText(sq0Var.h.i());
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        obtain.setClickable(true);
                        obtain.addAction(16);
                        float f3 = sq0Var.c;
                        float f4 = pd2Var.Q5;
                        int i25 = sq0Var.d;
                        rect.set((int) (f3 * f4), i25, (int) ((f3 + sq0Var.e) * f4), sq0Var.f + i25);
                        rect.offset(pd2Var.W5.c4() ? (pd2Var.getMeasuredWidth() - pd2Var.getWidthForButtons()) - nm.M(10.0f) : pd2Var.V6 + nm.M(pd2Var.I6 ? 1.0f : 7.0f), pd2Var.m7);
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
                    nd2 nd2Var = (nd2) arrayList9.get(i26);
                    StringBuilder sb = new StringBuilder(nd2Var.p.getText());
                    if (pd2Var.c5) {
                        obtain.setSelected(nd2Var.i);
                        sb.append(", ");
                        sb.append(nd2Var.d);
                        sb.append("%");
                        gmc gmcVar = pd2Var.p5;
                        if (gmcVar != null && gmcVar.quiz && (nd2Var.i || nd2Var.l)) {
                            sb.append(", ");
                            if (nd2Var.l) {
                                str2 = "AccDescrQuizCorrectAnswer";
                                i3 = 2131754791;
                            } else {
                                str2 = "AccDescrQuizIncorrectAnswer";
                                i3 = 2131754789;
                            }
                            sb.append(fj6.M0(i3, str2));
                        }
                    } else {
                        obtain.setClassName("android.widget.Button");
                    }
                    obtain.setText(sb);
                    obtain.setEnabled(true);
                    obtain.addAction(16);
                    int i27 = nd2Var.b + pd2Var.Gb;
                    int M = pd2Var.j7 - nm.M(76.0f);
                    int i28 = nd2Var.a;
                    rect.set(i28, i27, M + i28, nd2Var.c + i27);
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
                obtain.setText(fj6.L0(2131754790));
                obtain.addAction(16);
                rect.set(pd2Var.u5 - nm.M(8.0f), pd2Var.v5 - nm.M(8.0f), nm.M(32.0f) + pd2Var.u5, nm.M(32.0f) + pd2Var.v5);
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
                StaticLayout staticLayout2 = pd2Var.u2;
                if (staticLayout2 != null) {
                    obtain.setText(staticLayout2.getText());
                }
                obtain.addAction(16);
                pd2Var.P2.round(rect);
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
                StaticLayout staticLayout3 = pd2Var.r2;
                if (staticLayout3 != null) {
                    obtain.setText(staticLayout3.getText());
                }
                obtain.addAction(16);
                pd2Var.y2.round(rect);
                qd2 qd2Var2 = pd2Var.z2;
                if (qd2Var2 != null && (arrayList = qd2Var2.g) != null && arrayList.size() > 1) {
                    kd2 kd2Var = (kd2) pd2Var.z2.g.get(0);
                    if (!kd2Var.e.isEmpty()) {
                        rect.set(rect.left, rect.top, rect.right, (int) (rect.bottom - kd2Var.e.height()));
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
                        if (pd2Var.V2(pd2Var.W5)) {
                            obtain.setContentDescription(fj6.M0(2131754814, "AccDescrOpenChat"));
                        } else {
                            obtain.setContentDescription(fj6.M0(2131744982, "ShareFile"));
                        }
                        obtain.addAction(16);
                        int i30 = (int) pd2Var.y9;
                        rect.set(i30, (int) pd2Var.z9, nm.M(40.0f) + i30, nm.M(32.0f) + ((int) pd2Var.z9));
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
                        StringBuilder sb2 = new StringBuilder(fj6.M0(2131745792, "Reply"));
                        sb2.append(", ");
                        StaticLayout staticLayout4 = pd2Var.Y7;
                        if (staticLayout4 != null) {
                            sb2.append(staticLayout4.getText());
                            sb2.append(", ");
                        }
                        StaticLayout staticLayout5 = pd2Var.Z7;
                        if (staticLayout5 != null) {
                            sb2.append(staticLayout5.getText());
                        }
                        obtain.setContentDescription(sb2.toString());
                        obtain.addAction(16);
                        int i31 = pd2Var.c8;
                        rect.set(i31, pd2Var.d8, Math.max(pd2Var.f8, pd2Var.h8) + i31, pd2Var.d8 + ((int) pd2Var.e8));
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
                        float f5 = pd2Var.ba;
                        float[] fArr = pd2Var.ea;
                        int min = (int) Math.min(f5 - fArr[0], f5 - fArr[1]);
                        int i33 = pd2Var.ca;
                        rect.set(min, i33, pd2Var.Z9 + min, pd2Var.da + i33);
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
                        int repliesCount = pd2Var.getRepliesCount();
                        dc7 dc7Var2 = pd2Var.W5;
                        if (dc7Var2 == null || dc7Var2.f6() || pd2Var.W5.S2()) {
                            S = (pd2Var.A6 || repliesCount <= 0) ? null : fj6.S(null, repliesCount);
                        } else if (pd2Var.A6) {
                            S = fj6.M0(2131742963, "ViewInChat");
                        } else {
                            S = repliesCount == 0 ? fj6.M0(2131748644, "LeaveAComment") : fj6.G(repliesCount, "CommentsCount", new Object[0]);
                        }
                        if (S != null) {
                            obtain.setText(S);
                        }
                        obtain.addAction(16);
                        rect.set(pd2Var.G7);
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
                        if (pd2Var.W5.h5()) {
                            str = "AccActionCloseTranscription";
                            i2 = 2131754935;
                        } else {
                            str = "AccActionOpenTranscription";
                            i2 = 2131754927;
                        }
                        obtain.setText(fj6.M0(i2, str));
                        obtain.addAction(16);
                        if (pd2Var.P4 != null) {
                            rect.set((int) pd2Var.K1().b, (int) pd2Var.K1().c, (int) (pd2Var.K1().b + pd2Var.P4.G()), (int) (pd2Var.K1().c + pd2Var.P4.j()));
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
                    qd2 qd2Var3 = pd2Var.z2;
                    if (qd2Var3 == null || i34 >= qd2Var3.g.size()) {
                        break;
                    }
                    kd2 kd2Var2 = (kd2) pd2Var.z2.g.get(i34);
                    if (kd2Var2.a == b4) {
                        obtain.setClassName("android.widget.Button");
                        obtain.setEnabled(true);
                        StaticLayout staticLayout6 = kd2Var2.d;
                        if (staticLayout6 != null) {
                            obtain.setText(staticLayout6.getText());
                        }
                        obtain.addAction(16);
                        kd2Var2.e.round(rect);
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
        AccessibilityNodeInfo obtain2 = AccessibilityNodeInfo.obtain(pd2Var);
        pd2Var.onInitializeAccessibilityNodeInfo(obtain2);
        dc7 dc7Var3 = pd2Var.W5;
        if (dc7Var3 != null && dc7Var3.b4()) {
            dc7 dc7Var4 = pd2Var.W5;
            if (!dc7Var4.r1 && dc7Var4.T4()) {
                z5 = true;
                dc7 dc7Var5 = pd2Var.W5;
                boolean z8 = dc7Var5 == null && dc7Var5.f3();
                dc7 dc7Var6 = pd2Var.W5;
                j = dc7Var6 == null ? dc7Var6.H0 : 0L;
                spannableStringBuilder = pd2Var.S2;
                if (spannableStringBuilder == null) {
                    staticLayoutArr = staticLayoutArr2;
                    if (pd2Var.T2 == z5 && pd2Var.U2 == z8) {
                        arrayList4 = arrayList9;
                        arrayList3 = arrayList10;
                        if (pd2Var.V2 == j) {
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
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, fj6.M0(2131754932, "AccActionMessageOptions")));
                            int iconForCurrentState = pd2Var.getIconForCurrentState();
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState != 0 ? iconForCurrentState != 1 ? iconForCurrentState != 2 ? iconForCurrentState != 3 ? iconForCurrentState != 5 ? pd2Var.W5.D == 16 ? fj6.M0(2131752576, "CallAgain") : null : fj6.M0(2131754929, "AccActionOpenFile") : fj6.M0(2131754937, "AccActionCancelDownload") : fj6.M0(2131754934, "AccActionDownload") : fj6.M0(2131754926, "AccActionPause") : fj6.M0(2131754925, "AccActionPlay")));
                            accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, fj6.M0(2131754933, "AccActionEnterSelectionMode")));
                            if (pd2Var.getMiniIconForCurrentState() == 2) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_small_button, fj6.M0(2131754934, "AccActionDownload")));
                            }
                            if (!pd2Var.q9 || pd2Var.A8) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, fj6.M0(2131743743, "SummaryTitle")));
                            }
                            arrayList7 = pd2Var.W5.C2;
                            if (arrayList7 != null) {
                                int size6 = arrayList7.size();
                                int i35 = 0;
                                while (true) {
                                    if (i35 >= size6) {
                                        break;
                                    }
                                    Object obj3 = arrayList7.get(i35);
                                    i35++;
                                    if (((zb7) obj3).R) {
                                        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_copy_code, fj6.M0(2131751688, "CopyCode")));
                                        break;
                                    }
                                }
                            }
                            if ((!pd2Var.W5.d5() || pd2Var.W5.u4() || pd2Var.W5.W3()) && MediaController.x().H(pd2Var.W5)) {
                                pd2Var.L4.f(accessibilityNodeInfo2);
                            }
                            if (pd2Var.O4 && pd2Var.P4 != null) {
                                accessibilityNodeInfo2.addChild(pd2Var, 493);
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                                if (pd2Var.l6 && pd2Var.Va != null && !pd2Var.W5.b4()) {
                                    accessibilityNodeInfo2.addChild(pd2Var, 5000);
                                }
                                CharSequence charSequence3 = pd2Var.W5.v;
                                if (charSequence3 instanceof Spannable) {
                                    Spannable spannable3 = (Spannable) charSequence3;
                                    int i36 = 0;
                                    for (CharacterStyle characterStyle : (CharacterStyle[]) spannable3.getSpans(0, spannable3.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(pd2Var, i36 + 2000);
                                        i36++;
                                    }
                                }
                                CharSequence charSequence4 = pd2Var.W5.z;
                                if ((charSequence4 instanceof Spannable) && pd2Var.s3 != null) {
                                    Spannable spannable4 = (Spannable) charSequence4;
                                    int i37 = 0;
                                    for (CharacterStyle characterStyle2 : (CharacterStyle[]) spannable4.getSpans(0, spannable4.length(), ClickableSpan.class)) {
                                        accessibilityNodeInfo2.addChild(pd2Var, i37 + 3000);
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
                                accessibilityNodeInfo2.addChild(pd2Var, i38 + 1000);
                                i38++;
                            }
                            if (pd2Var.x5 && pd2Var.u5 != -1 && pd2Var.W5.g4()) {
                                accessibilityNodeInfo2.addChild(pd2Var, 495);
                            }
                            size2 = arrayList5.size();
                            int i39 = 0;
                            i8 = 0;
                            while (i8 < size2) {
                                Object obj5 = arrayList5.get(i8);
                                i8++;
                                accessibilityNodeInfo2.addChild(pd2Var, i39 + 500);
                                i39++;
                            }
                            if (pd2Var.x2 && !pd2Var.P2.isEmpty()) {
                                accessibilityNodeInfo2.addChild(pd2Var, 499);
                            }
                            qd2Var = pd2Var.z2;
                            if (qd2Var != null && qd2Var.b && (rectF = pd2Var.y2) != null && !rectF.isEmpty()) {
                                accessibilityNodeInfo2.addChild(pd2Var, 492);
                                arrayList8 = pd2Var.z2.g;
                                if (arrayList8 != null && arrayList8.size() > 1) {
                                    ArrayList arrayList13 = pd2Var.z2.g;
                                    size3 = arrayList13.size();
                                    i10 = 0;
                                    while (i10 < size3) {
                                        Object obj6 = arrayList13.get(i10);
                                        i10++;
                                        kd2 kd2Var3 = (kd2) obj6;
                                        if (pd2Var.z2.d && kd2Var3.a == 5 && !kd2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(pd2Var, 491);
                                        }
                                        if (pd2Var.z2.e && kd2Var3.a == 31 && !kd2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(pd2Var, 490);
                                        }
                                        if (pd2Var.z2.c && kd2Var3.a == 30 && !kd2Var3.e.isEmpty()) {
                                            accessibilityNodeInfo2.addChild(pd2Var, 489);
                                        }
                                    }
                                }
                            }
                            if (pd2Var.v7 != null) {
                                accessibilityNodeInfo2.addChild(pd2Var, 496);
                            }
                            b2 = pd2Var.m9;
                            if (b2 != 1 || b2 == 2) {
                                accessibilityNodeInfo2.addChild(pd2Var, 498);
                            }
                            if (pd2Var.Y7 != null) {
                                accessibilityNodeInfo2.addChild(pd2Var, 497);
                            }
                            dc7Var = pd2Var.W5;
                            if (dc7Var != null && (xu9Var2 = dc7Var.z2) != null) {
                                int i40 = 0;
                                for (i9 = 0; i9 < xu9Var2.g.size(); i9++) {
                                    tt9 tt9Var = (tt9) xu9Var2.g.get(i9);
                                    if (tt9Var.S()) {
                                        int C = tt9Var.C() + (tt9Var.r == null ? 0 : 1);
                                        for (int i41 = 0; i41 < C; i41++) {
                                            accessibilityNodeInfo2.addChild(pd2Var, i40 + 6000 + i41);
                                        }
                                        i40 += C;
                                    }
                                }
                            }
                            if (staticLayoutArr[0] != null && staticLayoutArr[1] != null) {
                                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, fj6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                            }
                            if (pd2Var.n1 && pd2Var.getBackground() == null) {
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
                if (pd2Var.l6 || pd2Var.Va == null || pd2Var.W5.b4()) {
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    j2 = j;
                } else {
                    spannableStringBuilder.append((CharSequence) faf.r(pd2Var.Va));
                    accessibilityNodeInfo = obtain2;
                    arrayList5 = arrayList4;
                    spannableStringBuilder.setSpan(new tc2(this, pd2Var.Va), 0, spannableStringBuilder.length(), 33);
                    CharSequence adminAccessibilityText = pd2Var.getAdminAccessibilityText();
                    if (TextUtils.isEmpty(adminAccessibilityText)) {
                        j2 = j;
                    } else if (pd2Var.G9) {
                        j2 = j;
                        spannableStringBuilder.append(' ').append((CharSequence) fj6.Z(pd2Var.E9 ? 2131754722 : 2131754721, adminAccessibilityText));
                    } else {
                        j2 = j;
                        spannableStringBuilder.append((CharSequence) ", ").append(adminAccessibilityText);
                    }
                    spannableStringBuilder.append('\n');
                }
                if (pd2Var.aa) {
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
                document = pd2Var.Q1;
                if (document != null && pd2Var.P1 == 1) {
                    u = pg4.u(document);
                    if (u.indexOf(46) != -1) {
                        spannableStringBuilder.append((CharSequence) fj6.Z(2131754885, u.substring(u.lastIndexOf(46) + 1).toUpperCase(Locale.ROOT)));
                    }
                }
                xu9Var = pd2Var.W5.z2;
                if (xu9Var == null && !xu9Var.g.isEmpty()) {
                    ArrayList arrayList14 = pd2Var.W5.z2.g;
                    int size7 = arrayList14.size();
                    int i43 = 0;
                    while (i43 < size7) {
                        Object obj7 = arrayList14.get(i43);
                        i43++;
                        tt9 tt9Var2 = (tt9) obj7;
                        if (tt9Var2.S()) {
                            int length3 = spannableStringBuilder.length();
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            tt9Var2.l(spannableStringBuilder2);
                            ArrayList arrayList15 = arrayList14;
                            CharSequence z9 = tt9Var2.z();
                            int i44 = size7;
                            CharSequence text = (!tt9Var2.x || (staticLayout = tt9Var2.d) == null) ? null : staticLayout.getText();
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
                } else if (!TextUtils.isEmpty(pd2Var.W5.v)) {
                    CharSequence charSequence5 = pd2Var.W5.v;
                    if (charSequence5 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence5;
                        dm2[] dm2VarArr = (dm2[]) spanned.getSpans(0, spanned.length(), dm2.class);
                        if (dm2VarArr != null && dm2VarArr.length > 0) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence5);
                            Arrays.sort(dm2VarArr, new wn(spanned, (byte) 1));
                            int length4 = dm2VarArr.length;
                            int i45 = 0;
                            while (i45 < length4) {
                                dm2 dm2Var = dm2VarArr[i45];
                                int i46 = length4;
                                int spanStart = spanned.getSpanStart(dm2Var);
                                Spanned spanned2 = spanned;
                                if (spanStart >= 0) {
                                    spannableStringBuilder3.insert(spanStart, (CharSequence) (((Object) (TextUtils.isEmpty(dm2Var.a) ? fj6.L0(2131754893) : fj6.Z(2131754892, zb7.b(dm2Var.a)))) + ". "));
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
                if (pd2Var.Q1 != null && (((b = pd2Var.P1) == 1 || b == 2 || b == 4) && pd2Var.U3 == 1 && pd2Var.G3 != null)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (pd2Var.W5.B4()) {
                        str4 = "AccDescrDownloadProgress";
                        i6 = 2131754884;
                    } else {
                        str4 = "AccDescrUploadProgress";
                        i6 = 2131754737;
                    }
                    spannableStringBuilder.append((CharSequence) fj6.Y(i6, str4, nm.j0(pd2Var.W5.H0, false, false), nm.j0(pd2Var.D1, false, false)));
                }
                if (!pd2Var.W5.W3()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) fj6.Y(2131754827, "AccDescrMusicInfo", pd2Var.W5.B1(true), pd2Var.W5.D1(true)));
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) fj6.z((int) pd2Var.W5.P0()));
                } else if (pd2Var.W5.d5() || pd2Var.lc) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) fj6.z((int) pd2Var.W5.P0()));
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (pd2Var.W5.f3()) {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131754833, "AccDescrMsgNotPlayed"));
                    } else {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131754832, "AccDescrMsgPlayed"));
                    }
                }
                if (pd2Var.p5 != null) {
                    spannableStringBuilder.append((CharSequence) ", ");
                    spannableStringBuilder.append((CharSequence) pd2Var.p5.question.text);
                    spannableStringBuilder.append((CharSequence) ", ");
                    if (pd2Var.d5) {
                        M0 = fj6.M0(2131750613, "FinalResults");
                    } else {
                        gmc gmcVar2 = pd2Var.p5;
                        boolean z10 = gmcVar2.quiz;
                        boolean z11 = gmcVar2.public_voters;
                        M0 = z10 ? z11 ? fj6.M0(2131745976, "QuizPoll") : fj6.M0(2131754201, "AnonymousQuizPoll") : z11 ? fj6.M0(2131746119, "PublicPoll") : fj6.M0(2131754202, "AnonymousPoll");
                    }
                    spannableStringBuilder.append((CharSequence) M0);
                }
                if (pd2Var.Q1 != null) {
                    if (pd2Var.P1 == 4) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) fj6.z((int) pd2Var.W5.P0()));
                    }
                    if (pd2Var.U3 == 0 || pd2Var.P1 == 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                        spannableStringBuilder.append((CharSequence) nm.j0(pd2Var.Q1.size, false, false));
                    }
                }
                if (!pd2Var.W5.h5()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(pd2Var.W5.s2());
                } else if (dc7.s1(pd2Var.W5.k) != null && !TextUtils.isEmpty(pd2Var.W5.z)) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append(pd2Var.W5.z);
                }
                if (pd2Var.W5.b4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) fj6.Y(2131754784, "AccDescrReceivedDate", fj6.M0(2131743525, "TodayAt") + " " + ((Object) pd2Var.ma)));
                } else if (pd2Var.W5.D4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    if (pd2Var.W5.r1) {
                        spannableStringBuilder.append((CharSequence) fj6.Y(2131754776, "AccDescrScheduledDate", pd2Var.ma));
                    } else {
                        spannableStringBuilder.append((CharSequence) fj6.Y(2131754760, "AccDescrSentDate", fj6.M0(2131743525, "TodayAt") + " " + ((Object) pd2Var.ma)));
                        spannableStringBuilder.append((CharSequence) ", ");
                        if (pd2Var.W5.T4()) {
                            str3 = "AccDescrMsgUnread";
                            i5 = 2131754828;
                        } else {
                            str3 = "AccDescrMsgRead";
                            i5 = 2131754831;
                        }
                        spannableStringBuilder.append((CharSequence) fj6.M0(i5, str3));
                    }
                } else if (pd2Var.W5.B4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) fj6.M0(2131754830, "AccDescrMsgSending"));
                    RadialProgress2 radialProgress2 = pd2Var.T0;
                    float f6 = (radialProgress2.c ? radialProgress2.j : radialProgress2.i).w;
                    if (f6 > 0.0f) {
                        spannableStringBuilder.append((CharSequence) Integer.toString(Math.round(f6 * 100.0f))).append((CharSequence) "%");
                    }
                } else if (pd2Var.W5.A4()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) fj6.M0(2131754829, "AccDescrMsgSendingError"));
                }
                if (pd2Var.getRepliesCount() > 0 && !pd2Var.F7) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.append((CharSequence) fj6.G(pd2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
                }
                iicVar = pd2Var.W5.k.reactions;
                if (iicVar != null && (arrayList6 = iicVar.results) != null) {
                    String str5 = "";
                    if (arrayList6.size() != 1) {
                        TLRPC.ReactionCount reactionCount = pd2Var.W5.k.reactions.results.get(0);
                        TLRPC.Reaction reaction = reactionCount.reaction;
                        String str6 = reaction instanceof TLRPC.TL_reactionEmoji ? ((TLRPC.TL_reactionEmoji) reaction).emoticon : "";
                        int i47 = reactionCount.count;
                        if (i47 == 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            ArrayList<cic> arrayList16 = pd2Var.W5.k.reactions.recent_reactions;
                            if (arrayList16 == null || arrayList16.size() != 1 || (cicVar = pd2Var.W5.k.reactions.recent_reactions.get(0)) == null) {
                                z6 = false;
                            } else {
                                k2d b22 = mk7.w1(pd2Var.g6).b2(Long.valueOf(dc7.G1(cicVar.peer_id)));
                                z6 = faf.D(b22);
                                if (b22 != null) {
                                    str5 = faf.j(b22);
                                }
                            }
                            if (z6) {
                                spannableStringBuilder.append((CharSequence) fj6.Y(2131754720, "AccDescrYouReactedWith", str6));
                            } else {
                                spannableStringBuilder.append((CharSequence) fj6.Y(2131754786, "AccDescrReactedWith", str5, str6));
                            }
                        } else if (i47 > 1) {
                            spannableStringBuilder.append((CharSequence) "\n");
                            spannableStringBuilder.append((CharSequence) fj6.G(reactionCount.count, "AccDescrNumberOfPeopleReactions", str6));
                        }
                    } else {
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131745918, "Reactions")).append((CharSequence) ": ");
                        int size8 = pd2Var.W5.k.reactions.results.size();
                        int i48 = 0;
                        while (i48 < size8) {
                            TLRPC.ReactionCount reactionCount2 = pd2Var.W5.k.reactions.results.get(i48);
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
                if ((pd2Var.W5.k.flags & 1024) == 0) {
                    spannableStringBuilder.append((CharSequence) "\n");
                    i4 = 0;
                    spannableStringBuilder.append((CharSequence) fj6.G(pd2Var.W5.k.views, "AccDescrNumberOfViews", new Object[0]));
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
                pd2Var.S2 = spannableStringBuilder;
                pd2Var.T2 = z5;
                pd2Var.U2 = z8;
                pd2Var.V2 = j2;
                if (Build.VERSION.SDK_INT < 24) {
                }
                accessibilityNodeInfo2.setEnabled(true);
                collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, fj6.M0(2131754932, "AccActionMessageOptions")));
                int iconForCurrentState2 = pd2Var.getIconForCurrentState();
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState2 != 0 ? iconForCurrentState2 != 1 ? iconForCurrentState2 != 2 ? iconForCurrentState2 != 3 ? iconForCurrentState2 != 5 ? pd2Var.W5.D == 16 ? fj6.M0(2131752576, "CallAgain") : null : fj6.M0(2131754929, "AccActionOpenFile") : fj6.M0(2131754937, "AccActionCancelDownload") : fj6.M0(2131754934, "AccActionDownload") : fj6.M0(2131754926, "AccActionPause") : fj6.M0(2131754925, "AccActionPlay")));
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, fj6.M0(2131754933, "AccActionEnterSelectionMode")));
                if (pd2Var.getMiniIconForCurrentState() == 2) {
                }
                if (!pd2Var.q9) {
                }
                accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, fj6.M0(2131743743, "SummaryTitle")));
                arrayList7 = pd2Var.W5.C2;
                if (arrayList7 != null) {
                }
                if (!pd2Var.W5.d5()) {
                }
                pd2Var.L4.f(accessibilityNodeInfo2);
                if (pd2Var.O4) {
                    accessibilityNodeInfo2.addChild(pd2Var, 493);
                }
                if (Build.VERSION.SDK_INT < 24) {
                }
                size = arrayList3.size();
                int i382 = 0;
                i7 = 0;
                while (i7 < size) {
                }
                if (pd2Var.x5) {
                    accessibilityNodeInfo2.addChild(pd2Var, 495);
                }
                size2 = arrayList5.size();
                int i392 = 0;
                i8 = 0;
                while (i8 < size2) {
                }
                if (pd2Var.x2) {
                    accessibilityNodeInfo2.addChild(pd2Var, 499);
                }
                qd2Var = pd2Var.z2;
                if (qd2Var != null) {
                    accessibilityNodeInfo2.addChild(pd2Var, 492);
                    arrayList8 = pd2Var.z2.g;
                    if (arrayList8 != null) {
                        ArrayList arrayList132 = pd2Var.z2.g;
                        size3 = arrayList132.size();
                        i10 = 0;
                        while (i10 < size3) {
                        }
                    }
                }
                if (pd2Var.v7 != null) {
                }
                b2 = pd2Var.m9;
                if (b2 != 1) {
                }
                accessibilityNodeInfo2.addChild(pd2Var, 498);
                if (pd2Var.Y7 != null) {
                }
                dc7Var = pd2Var.W5;
                if (dc7Var != null) {
                    int i402 = 0;
                    while (i9 < xu9Var2.g.size()) {
                    }
                }
                if (staticLayoutArr[0] != null) {
                    accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_open_forwarded_origin, fj6.M0(2131754928, "AccActionOpenForwardedOrigin")));
                }
                if (pd2Var.n1) {
                }
                accessibilityNodeInfo2.setSelected(true);
                return accessibilityNodeInfo2;
            }
        }
        z5 = false;
        dc7 dc7Var52 = pd2Var.W5;
        if (dc7Var52 == null) {
        }
        dc7 dc7Var62 = pd2Var.W5;
        if (dc7Var62 == null) {
        }
        spannableStringBuilder = pd2Var.S2;
        if (spannableStringBuilder == null) {
        }
        spannableStringBuilder = new SpannableStringBuilder();
        if (pd2Var.l6) {
        }
        accessibilityNodeInfo = obtain2;
        arrayList5 = arrayList4;
        j2 = j;
        if (pd2Var.aa) {
        }
        document = pd2Var.Q1;
        if (document != null) {
            u = pg4.u(document);
            if (u.indexOf(46) != -1) {
            }
        }
        xu9Var = pd2Var.W5.z2;
        if (xu9Var == null) {
        }
        if (!TextUtils.isEmpty(pd2Var.W5.v)) {
        }
        if (pd2Var.Q1 != null) {
            spannableStringBuilder.append((CharSequence) "\n");
            if (pd2Var.W5.B4()) {
            }
            spannableStringBuilder.append((CharSequence) fj6.Y(i6, str4, nm.j0(pd2Var.W5.H0, false, false), nm.j0(pd2Var.D1, false, false)));
        }
        if (!pd2Var.W5.W3()) {
        }
        if (pd2Var.p5 != null) {
        }
        if (pd2Var.Q1 != null) {
        }
        if (!pd2Var.W5.h5()) {
        }
        if (pd2Var.W5.b4()) {
        }
        if (pd2Var.getRepliesCount() > 0) {
            spannableStringBuilder.append((CharSequence) "\n");
            spannableStringBuilder.append((CharSequence) fj6.G(pd2Var.getRepliesCount(), "AccDescrNumberOfReplies", new Object[0]));
        }
        iicVar = pd2Var.W5.k.reactions;
        if (iicVar != null) {
            String str52 = "";
            if (arrayList6.size() != 1) {
            }
        }
        if ((pd2Var.W5.k.flags & 1024) == 0) {
        }
        spannableStringBuilder.append((CharSequence) "\n");
        while (r6 < r5) {
        }
        pd2Var.S2 = spannableStringBuilder;
        pd2Var.T2 = z5;
        pd2Var.U2 = z8;
        pd2Var.V2 = j2;
        if (Build.VERSION.SDK_INT < 24) {
        }
        accessibilityNodeInfo2.setEnabled(true);
        collectionItemInfo = accessibilityNodeInfo2.getCollectionItemInfo();
        if (collectionItemInfo != null) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_msg_options, fj6.M0(2131754932, "AccActionMessageOptions")));
        int iconForCurrentState22 = pd2Var.getIconForCurrentState();
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, iconForCurrentState22 != 0 ? iconForCurrentState22 != 1 ? iconForCurrentState22 != 2 ? iconForCurrentState22 != 3 ? iconForCurrentState22 != 5 ? pd2Var.W5.D == 16 ? fj6.M0(2131752576, "CallAgain") : null : fj6.M0(2131754929, "AccActionOpenFile") : fj6.M0(2131754937, "AccActionCancelDownload") : fj6.M0(2131754934, "AccActionDownload") : fj6.M0(2131754926, "AccActionPause") : fj6.M0(2131754925, "AccActionPlay")));
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, fj6.M0(2131754933, "AccActionEnterSelectionMode")));
        if (pd2Var.getMiniIconForCurrentState() == 2) {
        }
        if (!pd2Var.q9) {
        }
        accessibilityNodeInfo2.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.acc_action_summarize, fj6.M0(2131743743, "SummaryTitle")));
        arrayList7 = pd2Var.W5.C2;
        if (arrayList7 != null) {
        }
        if (!pd2Var.W5.d5()) {
        }
        pd2Var.L4.f(accessibilityNodeInfo2);
        if (pd2Var.O4) {
        }
        if (Build.VERSION.SDK_INT < 24) {
        }
        size = arrayList3.size();
        int i3822 = 0;
        i7 = 0;
        while (i7 < size) {
        }
        if (pd2Var.x5) {
        }
        size2 = arrayList5.size();
        int i3922 = 0;
        i8 = 0;
        while (i8 < size2) {
        }
        if (pd2Var.x2) {
        }
        qd2Var = pd2Var.z2;
        if (qd2Var != null) {
        }
        if (pd2Var.v7 != null) {
        }
        b2 = pd2Var.m9;
        if (b2 != 1) {
        }
        accessibilityNodeInfo2.addChild(pd2Var, 498);
        if (pd2Var.Y7 != null) {
        }
        dc7Var = pd2Var.W5;
        if (dc7Var != null) {
        }
        if (staticLayoutArr[0] != null) {
        }
        if (pd2Var.n1) {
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
        id2 id2Var;
        vc2 vc2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        boolean V;
        CharSequence D;
        pd2 pd2Var = this.a;
        if (i == -1) {
            pd2Var.performAccessibilityAction(i2, bundle);
            return true;
        }
        if (i2 == 64) {
            pd2Var.A3(i, 32768, null);
            return true;
        }
        if (i2 == 16) {
            if (i == 5000) {
                id2 id2Var2 = pd2Var.Eb;
                if (id2Var2 != null) {
                    id2Var2.W1(pd2Var, pd2Var.Va, 0.0f, 0.0f);
                    return true;
                }
            } else if (i >= 6000) {
                int[] iArr = {0};
                tt9 b = b(iArr, i);
                if (b != null) {
                    int i3 = iArr[0];
                    CheckBoxBase checkBoxBase = b.r;
                    if (checkBoxBase == null || i3 != 0) {
                        V = b.V(i3 - (checkBoxBase == null ? 0 : 1), pd2Var);
                    } else if (b.p()) {
                        b.f0();
                        V = true;
                    } else {
                        V = false;
                    }
                    if (V) {
                        pd2Var.A3(i, 1, null);
                        int i4 = iArr[0];
                        if (b.r == null || i4 != 0) {
                            D = b.D();
                        } else {
                            D = fj6.M0(b.G() ? 2131754898 : 2131754825, null);
                        }
                        nm.k2(D);
                        return true;
                    }
                }
            } else if (i >= 3000) {
                ClickableSpan a = a(i, true);
                if (a != null) {
                    pd2Var.Eb.K(pd2Var, a, false);
                    pd2Var.A3(i, 1, null);
                    return true;
                }
            } else {
                if (i < 2000) {
                    if (i >= 1000) {
                        int i5 = i - 1000;
                        if (i5 < pd2Var.O5.size()) {
                            sq0 sq0Var = (sq0) pd2Var.O5.get(i5);
                            id2 id2Var3 = pd2Var.Eb;
                            if (id2Var3 != null && !sq0Var.m) {
                                es0 es0Var = sq0Var.j;
                                if (es0Var != null) {
                                    id2Var3.G1(pd2Var, es0Var);
                                } else {
                                    TL_keyboard.KeyboardInlineButton keyboardInlineButton = sq0Var.i;
                                    if (keyboardInlineButton != null) {
                                        id2Var3.P0(pd2Var, keyboardInlineButton);
                                    }
                                }
                            }
                            pd2Var.A3(i, 1, null);
                            return true;
                        }
                    } else if (i >= 500) {
                        int i6 = i - 500;
                        if (i6 < pd2Var.W4.size()) {
                            nd2 nd2Var = (nd2) pd2Var.W4.get(i6);
                            if (pd2Var.Eb != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(nd2Var.s);
                                pd2Var.Eb.g1(pd2Var, arrayList, -1, 0, 0);
                            }
                            pd2Var.A3(i, 1, null);
                            return true;
                        }
                    } else {
                        if (i == 495) {
                            pd2Var.H0();
                            return true;
                        }
                        if (i == 499) {
                            id2 id2Var4 = pd2Var.Eb;
                            if (id2Var4 != null) {
                                id2Var4.x1(pd2Var, pd2Var.B2);
                                return true;
                            }
                        } else if (i == 492) {
                            id2 id2Var5 = pd2Var.Eb;
                            if (id2Var5 != null) {
                                id2Var5.x1(pd2Var, 5);
                                return true;
                            }
                        } else if (i == 491) {
                            id2 id2Var6 = pd2Var.Eb;
                            if (id2Var6 != null) {
                                id2Var6.x1(pd2Var, 5);
                                return true;
                            }
                        } else if (i == 490) {
                            id2 id2Var7 = pd2Var.Eb;
                            if (id2Var7 != null) {
                                id2Var7.x1(pd2Var, 31);
                                return true;
                            }
                        } else if (i == 489) {
                            id2 id2Var8 = pd2Var.Eb;
                            if (id2Var8 != null) {
                                id2Var8.x1(pd2Var, 30);
                                return true;
                            }
                        } else if (i == 498) {
                            id2 id2Var9 = pd2Var.Eb;
                            if (id2Var9 != null) {
                                id2Var9.f1(pd2Var);
                                return true;
                            }
                        } else if (i == 497) {
                            if (pd2Var.Eb != null) {
                                if (pd2Var.u6 && !pd2Var.s6) {
                                    TLRPC.MessageReplyHeader messageReplyHeader2 = pd2Var.W5.k.reply_to;
                                }
                                if (pd2Var.W5.N2() || pd2Var.U7 || ((message = pd2Var.W5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null)) {
                                    pd2Var.Eb.H(pd2Var, pd2Var.W5.S1(), 0.0f, 0.0f, false);
                                    return true;
                                }
                            }
                        } else if (i == 494) {
                            id2 id2Var10 = pd2Var.Eb;
                            if (id2Var10 != null) {
                                bxb bxbVar = pd2Var.gb;
                                if (bxbVar != null) {
                                    id2Var10.b0(pd2Var, bxbVar, pd2Var.W5.k.fwd_from.channel_post, pd2Var.k1, pd2Var.l1, false);
                                    return true;
                                }
                                k2d k2dVar = pd2Var.eb;
                                if (k2dVar != null) {
                                    id2Var10.W1(pd2Var, k2dVar, pd2Var.k1, pd2Var.l1);
                                    return true;
                                }
                                if (pd2Var.hb != null) {
                                    id2Var10.Y0(pd2Var);
                                    return true;
                                }
                            }
                        } else if (i == 496) {
                            id2 id2Var11 = pd2Var.Eb;
                            if (id2Var11 != null) {
                                if (pd2Var.A6) {
                                    id2Var11.f1(pd2Var);
                                    return true;
                                }
                                id2Var11.H0(pd2Var);
                                return true;
                            }
                        } else if (i == 493 && (vc2Var = pd2Var.P4) != null) {
                            vc2Var.t();
                            return true;
                        }
                    }
                    return false;
                }
                ClickableSpan a2 = a(i, false);
                if (a2 != null) {
                    pd2Var.Eb.K(pd2Var, a2, false);
                    pd2Var.A3(i, 1, null);
                    return true;
                }
            }
        } else if (i2 == 32) {
            ClickableSpan a3 = a(i, i >= 3000);
            if (a3 != null && (id2Var = pd2Var.Eb) != null) {
                id2Var.K(pd2Var, a3, true);
                pd2Var.A3(i, 2, null);
            }
        }
        return true;
    }
}
