// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.URLSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public id0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final ld2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public yz2 j;
    public fn8 k;
    public bm8 l;
    public rm8 m;
    public rm8 n;
    public int o;
    public int p;
    public int q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public long y;
    public String z;

    public rd2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new ta((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            kd2 kd2Var = (kd2) arrayList.get(i2);
            int i3 = kd2Var.d;
            if (i3 > 0) {
                kd2Var.d = i3 + 1;
                i--;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0108, code lost:
    
        if (r6.length == 0) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(MotionEvent motionEvent) {
        boolean z;
        float f;
        boolean z2;
        CharacterStyle characterStyle;
        om omVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        jg9 jg9Var;
        ld2 ld2Var = this.a;
        ja6 ja6Var = ld2Var.x4;
        sd2 sd2Var = ld2Var.yb;
        if ((this.d instanceof Spannable) && ld2Var.t3 != null && ld2Var.w4 == -1 && !ld2Var.vc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (ld2Var.y4 == 1 || ld2Var.v4 != null))) {
                int x = (int) motionEvent.getX();
                int P1 = (int) ld2Var.P1(motionEvent);
                float f2 = x;
                float f3 = ld2Var.x5;
                if (f2 >= f3) {
                    float f4 = P1;
                    float f5 = ld2Var.y5;
                    if (f4 >= f5) {
                        q87 q87Var = ld2Var.t3;
                        if (f2 <= f3 + q87Var.c && f4 <= f5 + q87Var.c(sd2Var)) {
                            int i = (int) (f4 - ld2Var.y5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < ld2Var.t3.f.size() && ((p87) ld2Var.t3.f.get(i3)).r(ld2Var.t3.f, sd2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                p87 p87Var = (p87) ld2Var.t3.f.get(i2);
                                float f6 = ld2Var.x5;
                                if (p87Var.n()) {
                                    try {
                                        f = ld2Var.t3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        ue4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - p87Var.r(ld2Var.t3.f, sd2Var));
                                int lineForVertical = p87Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = p87Var.n + p87Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = p87Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + p87Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, eec.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, om.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof cec) || cec.h) && !ol.B1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof om) {
                                                om omVar2 = ld2Var.t4;
                                                if (omVar2 == null || omVar2 != characterStyle2) {
                                                    ld2Var.i3(1);
                                                    ld2Var.t4 = (om) characterStyleArr3[0];
                                                    ld2Var.y4 = 1;
                                                }
                                            } else {
                                                na6 na6Var = ld2Var.u4;
                                                if (na6Var == null || na6Var.i != characterStyle2) {
                                                    ja6Var.l(na6Var, true);
                                                    float[] fArr = ld2.Md;
                                                    na6 na6Var2 = new na6(characterStyleArr3[0], ld2Var.gc, f7, r, 0);
                                                    ld2Var.u4 = na6Var2;
                                                    na6Var2.d(wtb.v0(ld2Var.T5.O3() ? wtb.Dc : wtb.Ce, ld2Var.gc));
                                                    if (p87Var.J && (jg9Var = ld2Var.q8) != null) {
                                                        ld2Var.u4.d(wtb.p1(wtb.I.o() ? 0.13f : 0.1f, jg9Var.h()));
                                                    }
                                                    ld2Var.z0 = i2;
                                                    ld2Var.y0 = -1;
                                                    ld2Var.y4 = 1;
                                                    try {
                                                        ca6 b = ld2Var.u4.b();
                                                        int[] Z1 = ld2.Z1(spannable, ld2Var.u4.i);
                                                        int i6 = Z1[0];
                                                        int i7 = p87Var.n;
                                                        int i8 = i6 - i7;
                                                        Z1[0] = i8;
                                                        Z1[1] = Z1[1] - i7;
                                                        b.d(p87Var.e, i8, 0.0f);
                                                        p87Var.e.getSelectionPath(Z1[0], Z1[1], b);
                                                        if (Z1[1] >= p87Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < ld2Var.t3.f.size()) {
                                                                p87 p87Var2 = (p87) ld2Var.t3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = p87Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, eec.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        ue4.g(e, z4);
                                                                        ja6Var.a(ld2Var.u4, Integer.valueOf(z4 ? 1 : 0));
                                                                        ld2Var.uc = z4;
                                                                        ld2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = p87Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                na6 na6Var3 = ld2Var.u4;
                                                                if (characterStyle3 != na6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                ca6 b2 = na6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(p87Var2.e, i5, p87Var2.r(ld2Var.t3.f, sd2Var) - p87Var.r(ld2Var.t3.f, sd2Var));
                                                                    int i12 = (Z1[z3 ? 1 : 0] + p87Var.n) - p87Var2.n;
                                                                    p87Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < p87Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    ue4.g(e, z4);
                                                                    ja6Var.a(ld2Var.u4, Integer.valueOf(z4 ? 1 : 0));
                                                                    ld2Var.uc = z4;
                                                                    ld2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (Z1[i5] <= p87Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                p87 p87Var3 = (p87) ld2Var.t3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = p87Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, eec.class);
                                                                } else {
                                                                    int i16 = p87Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                na6 na6Var4 = ld2Var.u4;
                                                                if (characterStyle4 != na6Var4.i) {
                                                                    break;
                                                                }
                                                                ca6 b3 = na6Var4.b();
                                                                i13 -= p87Var3.w;
                                                                int i17 = Z1[0];
                                                                int i18 = p87Var.n;
                                                                int i19 = p87Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (Z1[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(p87Var3.e, i20, i13);
                                                                p87Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > p87Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    ja6Var.a(ld2Var.u4, Integer.valueOf(z4 ? 1 : 0));
                                                    ld2Var.uc = z4;
                                                    ld2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            ld2Var.uc = z4;
                                            ld2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof om) && (omVar = ld2Var.t4) == characterStyle5) {
                                            if (ld2Var.ib.A1(omVar)) {
                                                z = true;
                                                try {
                                                    ld2Var.i3(1);
                                                    ld2Var.t4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    ue4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            ld2Var.i3(1);
                                            ld2Var.t4 = null;
                                        } else {
                                            na6 na6Var5 = ld2Var.u4;
                                            if (na6Var5 != null && characterStyle5 == (characterStyle = na6Var5.i)) {
                                                ld2Var.ib.L(ld2Var, characterStyle, false);
                                                ld2Var.i3(1);
                                                return true;
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                z = true;
                            }
                            return false;
                        }
                    }
                }
                ld2Var.i3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                ld2Var.v4 = null;
                ld2Var.f3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        ld2 ld2Var = this.a;
        s87 s87Var = ld2Var.T5;
        if (s87Var != null) {
            TLRPC.MessageMedia m1 = s87.m1(s87Var);
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
                byte b = 0;
                if (ld2Var.i7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), ld2Var.i7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = ld2Var.i7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = ld2Var.Z4;
                boolean z4 = (z3 || ld2Var.a5 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || ld2Var.a5 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = of6.M0(2131746891, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = of6.M0(2131746870, null);
                        b = 83;
                    } else if (!ld2Var.m6 && z6 && ((z3 && (!this.v || this.w)) || (ld2Var.a5 && pollResults.total_voters != 0))) {
                        charSequence = of6.a0(null, null, 2131746819, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = of6.a0(null, null, 2131746819, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (s87Var.M0) {
                    charSequence = ol.G2(of6.M0(2131746825, null), false, -ol.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = ol.E2(of6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        fn8 fn8Var = new fn8(ld2Var, ld2Var.gc);
                        this.k = fn8Var;
                        fn8Var.setCallback(ld2Var);
                        fn8Var.a.setCallback(ld2Var);
                        fn8Var.d.setCallback(ld2Var);
                    }
                    ld2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    ld2Var.u2 = true;
                    ld2Var.y2 = b;
                    ld2Var.y0();
                }
                ld2Var.c0(z);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x019b, code lost:
    
        if (r13.i != r12[r17]) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x024b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0280 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(MotionEvent motionEvent) {
        Drawable drawable;
        ld2 ld2Var;
        boolean z;
        fd2 fd2Var;
        int i;
        bm8 bm8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        ld2 ld2Var2 = this.a;
        ja6 ja6Var = ld2Var2.x4;
        int[] iArr2 = ld2Var2.N2;
        int[] iArr3 = ld2Var2.L2;
        Drawable[] drawableArr = ld2Var2.J2;
        ArrayList arrayList = ld2Var2.T4;
        s87 s87Var = ld2Var2.T5;
        int i6 = 0;
        if (s87Var.T == 0 && (((!ld2Var2.c5 && !ld2Var2.e5) || s87Var.C4()) && !arrayList.isEmpty())) {
            s87 s87Var2 = ld2Var2.T5;
            if (s87Var2.D == 17 && s87Var2.p4()) {
                int x = (int) motionEvent.getX();
                int P1 = (int) ld2Var2.P1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((ld2Var2.l5 == -1 && !ld2Var2.t5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    if (ld2Var2.w5 != -1) {
                        ld2Var2.playSoundEffect(0);
                        if (ld2Var2.T5 != null && (fd2Var = ld2Var2.ib) != null && ld2Var2.w5 == 0) {
                            fd2Var.m2(ld2Var2);
                        }
                        ld2Var2.w5 = -1;
                        h();
                        return false;
                    }
                    if (ld2Var2.B5) {
                        ld2Var2.playSoundEffect(0);
                        ld2Var2.G0();
                        ld2Var2.B5 = false;
                        h();
                        return false;
                    }
                    if (ld2Var2.t5) {
                        ld2Var2.playSoundEffect(0);
                        ld2Var2.G0();
                        ld2Var2.t5 = false;
                        ld2Var2.w5 = -1;
                        h();
                        return false;
                    }
                    na6 na6Var = ld2Var2.u4;
                    if (na6Var != null) {
                        CharacterStyle characterStyle = na6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            ld2Var2.ib.L(ld2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(ld2Var2);
                        }
                        ld2Var2.i3(4);
                        return false;
                    }
                    if (ld2Var2.l5 == -1) {
                        return false;
                    }
                    ld2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        kd2 kd2Var = (kd2) arrayList.get(ld2Var2.l5);
                        ImageReceiver imageReceiver = kd2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = kd2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = kd2Var.s.unshuffled_index;
                        fd2 fd2Var2 = ld2Var2.ib;
                        if (fd2Var2 != null) {
                            fd2Var2.p(ld2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (ld2Var2.T5.r1) {
                        Toast.makeText(ld2Var2.getContext(), of6.M0(ld2Var2.T5.C4() ? 2131748236 : 2131748234, null), 1).show();
                    } else {
                        kd2 kd2Var2 = (kd2) arrayList.get(ld2Var2.l5);
                        TLRPC.PollAnswer pollAnswer2 = kd2Var2.s;
                        if (ld2Var2.Z4 || ld2Var2.a5) {
                            new ArrayList().add(pollAnswer2);
                            ld2Var2.ib.s0(ld2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                ld2Var = ld2Var2;
                                ld2Var2.ib.b1(ld2Var, arrayList2, kd2Var2.j, ol.M(50.0f) + kd2Var2.a, ld2Var2.kb + kd2Var2.b);
                            } else {
                                TLRPC.Poll poll = ld2Var2.m5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = ld2Var2.l5;
                                    ld2Var2.g5 = i8;
                                    ld2Var2.c5 = true;
                                    ld2Var2.k5 = 0.0f;
                                    ld2Var2.i5 = true;
                                    ld2Var2.h5 = 360.0f;
                                    ld2Var2.j5 = false;
                                    if (kd2Var2.t != null) {
                                        ld2Var2.Q3(i8, true);
                                    } else {
                                        ld2Var2.d5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        ld2Var = ld2Var2;
                                        ld2Var2.ib.b1(ld2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = ld2Var2.T5.x1.contains(pollAnswer2);
                                    s87 s87Var3 = ld2Var2.T5;
                                    if (contains) {
                                        s87Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        ld2Var2.i7[ld2Var2.l5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        s87Var3.x1.add(pollAnswer2);
                                        ld2Var2.i7[ld2Var2.l5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            ld2Var2 = ld2Var;
                        }
                    }
                    ld2Var2.l5 = -1;
                    ld2Var2.invalidate();
                    return false;
                }
                ld2Var2.l5 = -1;
                ld2Var2.t5 = false;
                ld2Var2.w5 = -1;
                ld2Var2.B5 = false;
                ld2Var2.i3(4);
                int i9 = ld2Var2.z5;
                if (i9 != -1 && ld2Var2.A5 != -1 && Math.abs(x - i9) < ol.M(20.0f) && Math.abs(P1 - ld2Var2.A5) < ol.M(20.0f)) {
                    ld2Var2.B5 = true;
                    h();
                    ld2Var2.invalidate();
                    return true;
                }
                if (ld2Var2.u5 && (i4 = ld2Var2.r5) != -1 && x >= i4 && x <= ol.M(40.0f) + i4 && P1 >= (i5 = ld2Var2.s5) && P1 <= ol.M(40.0f) + i5) {
                    ld2Var2.t5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(ld2Var2.r5 - ol.M(8.0f), ld2Var2.s5 - ol.M(8.0f), ol.M(32.0f) + ld2Var2.r5, ol.M(32.0f) + ld2Var2.s5);
                        drawableArr[0].setHotspot(x, P1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    ld2Var2.invalidate();
                    return true;
                }
                if (ld2Var2.T5.M0) {
                    h();
                    ld2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    kd2 kd2Var3 = (kd2) arrayList.get(i10);
                    int M = (kd2Var3.b + ld2Var2.kb) - ol.M(13.0f);
                    StaticLayout staticLayout = kd2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = kd2Var3.m;
                        if (f >= f2) {
                            float f3 = P1;
                            float f4 = kd2Var3.n;
                            if (f3 >= f4 && !ld2Var2.T5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = P1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= kd2Var3.p.getHeight()) {
                                    int lineForVertical = kd2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = kd2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = kd2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + kd2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) kd2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof cec) || cec.h) && !ol.B1())) {
                                            na6 na6Var2 = ld2Var2.u4;
                                            if (na6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    ue4.g(e, z2);
                                                    i3 = kd2Var3.a;
                                                    if (x >= i3) {
                                                        if (P1 > ol.M(26.0f) + M + kd2Var3.c) {
                                                        }
                                                    }
                                                    i10++;
                                                    i6 = i;
                                                    iArr3 = iArr;
                                                }
                                                try {
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    z4 = z3;
                                                    z2 = true;
                                                    ue4.g(e, z2);
                                                    i3 = kd2Var3.a;
                                                    if (x >= i3) {
                                                    }
                                                    i10++;
                                                    i6 = i;
                                                    iArr3 = iArr;
                                                }
                                            } else {
                                                iArr = iArr3;
                                                z3 = z4;
                                            }
                                            ja6Var.l(na6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            rtb rtbVar = ld2Var2.gc;
                                            float[] fArr = ld2.Md;
                                            na6 na6Var3 = new na6(clickableSpan, rtbVar, f, f3, 0);
                                            ld2Var2.u4 = na6Var3;
                                            na6Var3.d(wtb.v0(ld2Var2.T5.O3() ? wtb.Dc : wtb.Ce, ld2Var2.gc));
                                            ld2Var2.y0 = i10;
                                            ld2Var2.y4 = 4;
                                            ld2Var2.u();
                                            try {
                                                ca6 b = ld2Var2.u4.b();
                                                int[] Z1 = ld2.Z1(spannable, ld2Var2.u4.i);
                                                b.d(kd2Var3.p, Z1[i], 0.0f);
                                                kd2Var3.p.getSelectionPath(Z1[i], Z1[1], b);
                                            } catch (Exception e4) {
                                                ue4.g(e4, true);
                                            }
                                            ja6Var.a(ld2Var2.u4, 4);
                                            try {
                                                ld2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                ue4.g(e, z2);
                                                i3 = kd2Var3.a;
                                                if (x >= i3) {
                                                }
                                                i10++;
                                                i6 = i;
                                                iArr3 = iArr;
                                            }
                                            z4 = true;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    iArr = iArr3;
                    z4 = z4;
                    i3 = kd2Var3.a;
                    if (x >= i3 && x <= (i3 + ld2Var2.e7) - ol.M(31.0f) && P1 >= M) {
                        if (P1 > ol.M(26.0f) + M + kd2Var3.c) {
                            ld2Var2.l5 = i10;
                            pm8 pm8Var = kd2Var3.x;
                            boolean z5 = (pm8Var == null || !pm8Var.h || x <= (kd2Var3.a + ld2Var2.e7) - ol.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                kd2Var3.w.setHotspot(x, P1);
                                kd2Var3.w.setState(iArr2);
                                ld2Var2.invalidate();
                            }
                            z4 = true;
                            break;
                        }
                    }
                    i10++;
                    i6 = i;
                    iArr3 = iArr;
                }
                i = i6;
                if (!z4 && this.s && (bm8Var = this.l) != null) {
                    eg0 eg0Var = bm8Var.a;
                    if (bm8Var.getBounds().contains(x, P1)) {
                        eg0Var.setHotspot(x, P1);
                        eg0Var.setState(bm8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    ld2Var2.w5 = i2;
                    if (i2 != -1) {
                        return true;
                    }
                }
                return z4;
            }
        }
        return false;
    }

    public final boolean d(MotionEvent motionEvent) {
        rm8 rm8Var;
        rm8 rm8Var2;
        ld2 ld2Var = this.a;
        s87 s87Var = ld2Var.T5;
        if (s87Var != null && s87Var.D == 17 && !s87Var.n4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) ld2Var.P1(motionEvent);
            rm8 rm8Var3 = this.m;
            if (rm8Var3 != null) {
                if (rm8Var3.Y && rm8Var3.a.f && rm8Var3.L.e(x - rm8Var3.M, P1 - rm8Var3.N, action)) {
                    if (action == 0) {
                        ld2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
                rm8 rm8Var4 = this.m;
                if ((rm8Var4.Y || rm8Var4.X) && rm8Var4.k(x, P1, action)) {
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
            }
            if (ld2Var.T5.L0 && (rm8Var2 = this.n) != null) {
                if (rm8Var2.Y && rm8Var2.a.f && rm8Var2.L.e(x - rm8Var2.M, P1 - rm8Var2.N, action)) {
                    if (action == 0) {
                        ld2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
                rm8 rm8Var5 = this.n;
                if ((rm8Var5.Y || rm8Var5.X) && rm8Var5.k(x, P1, action)) {
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                rm8 rm8Var6 = this.m;
                if (rm8Var6 != null && rm8Var6.T && rm8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    ld2Var.invalidate();
                    return true;
                }
                if (ld2Var.T5.L0 && (rm8Var = this.n) != null && rm8Var.T && rm8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    ld2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                ld2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    rm8 rm8Var7 = this.m;
                    ImageReceiver imageReceiver = rm8Var7.b;
                    TLRPC.MessageMedia messageMedia = rm8Var7.U;
                    fd2 fd2Var = ld2Var.ib;
                    if (fd2Var != null) {
                        fd2Var.p(ld2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    rm8 rm8Var8 = this.n;
                    ImageReceiver imageReceiver2 = rm8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = rm8Var8.U;
                    fd2 fd2Var2 = ld2Var.ib;
                    if (fd2Var2 != null) {
                        fd2Var2.p(ld2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                ld2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i) {
        ld2 ld2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = ld2Var.i7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = ld2Var.i7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new id0(ld2Var.d6, ld2Var, ol.M(16.0f), ol.M(7.0f), ol.O(1.0f));
                return;
            }
            return;
        }
        ld2Var.i7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = ld2Var.i7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, ld2Var.gc, ld2Var);
            ld2Var.i7[i3].k(false);
            ld2Var.i7[i3].j(true);
            ld2Var.i7[i3].d(9);
            i3++;
        }
        if (this.I != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x06fb, code lost:
    
        if (r64.y != r3) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x10c7, code lost:
    
        if (r42 == false) goto L646;
     */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0cf5  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0d7e  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0e52  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0ea7  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0ec2  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x1029  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x1039  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x1066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x107d  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x108f  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x109b  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x10cb  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x10db  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x10f0  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x1100  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x111b  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x112b  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x113e  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x1146  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x116c  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x11cc  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x116f  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x112e  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x1121  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x1103  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x10f4  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x10bb  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x1092  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x1080  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x104e  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0f9f  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0e69  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0e1f  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0d76  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas) {
        int a2;
        int a22;
        int a23;
        float f;
        float f2;
        int i;
        int i2;
        float f3;
        float M;
        int i3;
        int i4;
        long j;
        int i5;
        ld2 ld2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f4;
        sd2 sd2Var;
        ArrayList arrayList;
        int[] iArr;
        int i7;
        int i8;
        int i9;
        float f5;
        float f6;
        ?? r12;
        float f7;
        int i10;
        int i11;
        int i12;
        float f8;
        int i13;
        long j2;
        float f9;
        int i14;
        int i15;
        int i16;
        int i17;
        float f10;
        float f11;
        r77 r77Var;
        fn8 fn8Var;
        tn tnVar;
        byte[] bArr;
        TLRPC.PollAnswer pollAnswer;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        float f12;
        int i24;
        int i25;
        int i26;
        float f13;
        long j3;
        ArrayList arrayList2;
        int i27;
        int i28;
        Canvas canvas2;
        int i29;
        RectF rectF2;
        int i30;
        int i31;
        Canvas canvas3;
        int i32;
        int i33;
        int i34;
        float f14;
        int i35;
        StaticLayout staticLayout;
        TLRPC.Poll poll;
        CheckBoxBase checkBoxBase;
        pm8 pm8Var;
        CheckBoxBase checkBoxBase2;
        byte[] bArr2;
        int i36;
        TLRPC.Poll poll2;
        float f15;
        float M2;
        int extraTextX;
        float f16;
        float f17;
        Canvas canvas4 = canvas;
        ld2 ld2Var2 = this.a;
        ArrayList arrayList3 = ld2Var2.T4;
        int[] iArr2 = ld2Var2.L2;
        Drawable[] drawableArr2 = ld2Var2.J2;
        RectF rectF3 = ld2Var2.f4;
        sd2 sd2Var2 = ld2Var2.yb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (ld2Var2.T5.O3()) {
            a2 = ld2Var2.a2(wtb.Wc);
            a22 = ld2Var2.a2(ld2Var2.A2() ? wtb.ec : wtb.jc);
            a23 = ld2Var2.a2(wtb.Yc);
        } else {
            a2 = ld2Var2.a2(wtb.Vc);
            a22 = ld2Var2.a2(ld2Var2.A2() ? wtb.fe : wtb.ee);
            a23 = ld2Var2.a2(wtb.Xc);
        }
        wtb.O2.setColor(a2);
        TextPaint textPaint = wtb.P2;
        textPaint.linkColor = a23;
        textPaint.setColor(a2);
        wtb.M2.setColor(a2);
        wtb.T2.setColor(a22);
        wtb.F2.setColor(a22);
        wtb.I2.setColor(a22);
        canvas4.save();
        int i37 = ld2Var2.T5.L0 ? this.g : 0;
        if (sd2Var2.i3) {
            float f18 = i37;
            f = ol.S1(sd2Var2.h3 ? this.g : 0.0f, f18, sd2Var2.L1);
            float f19 = f - f18;
            canvas4.translate(0.0f, f19);
            f2 = f19;
        } else {
            f = i37;
            f2 = 0.0f;
        }
        float f20 = f2;
        if (sd2Var2.G2) {
            int i38 = ld2Var2.kb;
            i = a2;
            i2 = a22;
            f3 = 0.0f;
            canvas4.translate(0.0f, ol.V1(sd2Var2.L1, sd2Var2.H2, i38) + (-i38));
        } else {
            i = a2;
            i2 = a22;
            if (sd2Var2.u2) {
                float f21 = ld2Var2.kb;
                float f22 = sd2Var2.L1;
                float A = ig4.A(1.0f, f22, sd2Var2.v2, f21 * f22);
                if (ld2Var2.T5.n5()) {
                    A -= ld2Var2.kb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, A);
            } else {
                f3 = 0.0f;
            }
        }
        if (sd2Var2.x0) {
            canvas4.translate(f3, sd2Var2.k0);
        }
        if (ld2Var2.T5.O3()) {
            M = ol.M(11.0f) + (ld2Var2.g7 - ld2Var2.e7);
        } else {
            M = ld2Var2.b7 ? ol.M(91.0f) : ld2Var2.b3() ? ol.M(68.0f) : ol.M(20.0f);
        }
        boolean z = sd2Var2.x0;
        if (z) {
            M += sd2Var2.h0;
        }
        float f23 = M;
        float f24 = ld2Var2.e7;
        if (z) {
            f24 += sd2Var2.i0 - sd2Var2.h0;
        }
        float f25 = f24;
        int M3 = (int) (f23 - ol.M(9.0f));
        float f26 = f23 + f25;
        int M4 = (int) (f26 - ol.M(22.0f));
        if (f > ol.M(8.0f)) {
            if (ld2Var2.q8 == null) {
                ld2Var2.q8 = new jg9(ld2Var2);
            }
            RectF rectF4 = ol.P;
            rectF4.set(0.0f, ol.M(5.0f), f25 - ol.M(33.0f), f - ol.M(3.0f));
            rectF4.offset(f23 + ol.M(1.0f), ((((ol.M(10.0f) + ld2Var2.kb) + this.q) + ld2Var2.x3) + i37) - f);
            ld2Var2.q8.a(ld2Var2.T5, ld2Var2.za, ld2Var2.Aa, ld2Var2.gc, 3);
            int i39 = a23;
            i5 = i37;
            int i40 = i2;
            iArr = iArr2;
            drawableArr = drawableArr2;
            i4 = M4;
            j = j4;
            int i41 = i;
            ld2Var2.q8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
            canvas4 = canvas;
            ld2Var2.q8.f(canvas4, rectF4, 1.0f);
            if (ld2Var2.t3 != null) {
                int color = wtb.a3.getColor();
                wtb.a3.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                rm8 rm8Var = this.n;
                if (rm8Var != null && rm8Var.T) {
                    int M5 = ol.M(10.0f) + ((int) rectF4.left);
                    int M6 = (((int) (rectF4.top + (this.g - ol.M(8.0f)))) - this.f) - ol.M(8.0f);
                    this.n.setBounds(M5, M6, this.e + M5, this.f + M6);
                    this.n.b(ld2Var2.T5.N3());
                    rm8 rm8Var2 = this.n;
                    ld2Var2.a2(ld2Var2.T5.N3() ? wtb.Ec : wtb.Ze);
                    mqb mqbVar = rm8Var2.r;
                    if (mqbVar != null) {
                        mqbVar.m(i41);
                    }
                    mqb mqbVar2 = rm8Var2.s;
                    if (mqbVar2 != null) {
                        mqbVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = wtb.Y2.getColor();
                    wtb.Y2.setColor(ld2Var2.q8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + ol.M(10.0f), rectF4.top + ol.M(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    wtb.Y2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != ld2Var2.q8.h()) {
                            this.i = ld2Var2.q8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        ld2Var2.z5 = ((int) rectF4.right) - ol.M(16.33f);
                        ld2Var2.A5 = ol.M(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, ld2Var2.z5, ld2Var2.A5);
                        int A2 = cq1.A(2, ld2Var2.z5, this.h);
                        int y = cq1.y(2, ld2Var2.A5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(A2, y, drawable.getIntrinsicWidth() + A2, this.h.getIntrinsicHeight() + y);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                wtb.b3.setColor(wtb.a3.getColor());
                wtb.b3.linkColor = i39;
                float M7 = rectF4.left + ol.M(10.0f);
                ld2Var2.x5 = M7;
                float M8 = rectF4.top + ol.M(25.0f);
                ld2Var2.y5 = M8;
                q87 q87Var = ld2Var2.t3;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                sd2Var = sd2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                ld2Var2.f1(M7, M8, canvas, q87Var.f, q87Var.e, true, 1.0f, true, false, false, true);
                float M9 = rectF4.left + ol.M(10.0f);
                float M10 = rectF4.top + ol.M(25.0f);
                q87 q87Var2 = ld2Var2.t3;
                ld2Var2.I0(M9, M10, canvas, q87Var2.f, ld2Var2.Ua, true, 1.0f, q87Var2.e, true);
                ld2Var = ld2Var2;
                canvas4 = canvas;
                canvas4.restore();
                wtb.a3.setColor(color);
            } else {
                f4 = 1.0f;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                sd2Var = sd2Var2;
                i = i41;
                arrayList = arrayList3;
                ld2Var = ld2Var2;
            }
        } else {
            i3 = M3;
            i4 = M4;
            j = j4;
            i5 = i37;
            ld2Var = ld2Var2;
            drawableArr = drawableArr2;
            rectF = rectF3;
            i6 = i2;
            f4 = 1.0f;
            sd2Var = sd2Var2;
            arrayList = arrayList3;
            iArr = iArr2;
        }
        if (ld2Var.o2 != null) {
            canvas4.save();
            canvas4.translate(f23 + ld2Var.getExtraTextX(), ol.M(15.0f) + ld2Var.kb + this.q + ld2Var.x3 + i5);
            int alpha = wtb.O2.getAlpha();
            if (sd2Var.l3 != null) {
                wtb.O2.setAlpha((int) (sd2Var.L1 * alpha));
            }
            ld2Var.o2.draw(canvas4);
            StaticLayout staticLayout2 = ld2Var.o2;
            om.drawAnimatedEmojis(canvas4, staticLayout2, ld2Var.Ta, 0.0f, null, 0.0f, 0.0f, 0.0f, sd2Var.l3 != null ? sd2Var.L1 : f4, ld2Var.L1(1, staticLayout2.getPaint().getColor()));
            if (sd2Var.l3 != null) {
                wtb.O2.setAlpha(alpha);
            }
            int height = ld2Var.o2.getHeight();
            if (sd2Var.l3 != null) {
                wtb.O2.setAlpha((int) ((f4 - sd2Var.L1) * alpha));
                sd2Var.l3.draw(canvas4);
                wtb.O2.setAlpha(alpha);
                StaticLayout staticLayout3 = sd2Var.l3;
                om.drawAnimatedEmojis(canvas4, staticLayout3, sd2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - sd2Var.L1, ld2Var.L1(1, staticLayout3.getPaint().getColor()));
                i7 = ol.V1(sd2Var.L1, sd2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        rm8 rm8Var3 = this.m;
        if (rm8Var3 == null || !rm8Var3.T) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int M11 = (ol.M(ld2Var.kb > 0 ? 11.0f : 5.0f) + ld2Var.kb) - ((int) f20);
            f5 = f23;
            int M12 = ol.M(2.0f) + (((int) f5) - ol.M(9.0f));
            this.m.setBounds(M12, M11, this.o + M12, this.p + M11);
            this.m.b(ld2Var.T5.N3());
            rm8 rm8Var4 = this.m;
            ld2Var.a2(ld2Var.T5.N3() ? wtb.Ec : wtb.Ze);
            mqb mqbVar3 = rm8Var4.r;
            i9 = i;
            if (mqbVar3 != null) {
                mqbVar3.m(i9);
            }
            mqb mqbVar4 = rm8Var4.s;
            i8 = i6;
            if (mqbVar4 != null) {
                mqbVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int M13 = ol.M(20.0f) + i7 + ld2Var.kb + this.q + ld2Var.x3 + i5;
        if (ld2Var.h3 != null) {
            canvas4.save();
            canvas4.translate(ld2Var.j3 + f5 + ld2Var.getExtraTextX(), M13);
            ld2Var.h3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia n1 = s87.n1(ld2Var.T5.k);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                if (!tL_messageMediaPoll.poll.quiz || (!(ld2Var.Z4 || ld2Var.a5 || ld2Var.b5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    ld2Var.r5 = -1;
                } else {
                    Drawable b2 = ld2Var.b2(ld2Var.T5.O3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (ld2Var.c5) {
                        b2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        b2.setAlpha(ds7.d4);
                    }
                    ld2Var.r5 = (int) (((f26 - ol.M(23.0f)) - b2.getIntrinsicWidth()) - ol.M(8.0f));
                    ld2Var.s5 = M13 - ol.M(6.0f);
                    int w = cq1.w(2, ld2Var.r5, b2);
                    f7 = 0.3f;
                    int i42 = cq1.i(2, ld2Var.s5, b2);
                    i10 = 2;
                    if (ld2Var.u5) {
                        float f27 = ld2Var.v5;
                        if (f27 < f4) {
                            f6 = 2.0f;
                            f17 = fo.a.getInterpolation(f27);
                            int intrinsicWidth = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                            int intrinsicHeight = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                            b2.setBounds(w - intrinsicWidth, i42 - intrinsicHeight, w + intrinsicWidth, i42 + intrinsicHeight);
                            b2.draw(canvas4);
                        }
                    }
                    f6 = 2.0f;
                    f17 = ld2Var.v5;
                    int intrinsicWidth2 = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                    b2.setBounds(w - intrinsicWidth2, i42 - intrinsicHeight2, w + intrinsicWidth2, i42 + intrinsicHeight2);
                    b2.draw(canvas4);
                }
            } else {
                f6 = 2.0f;
                f7 = 0.3f;
                i10 = 2;
                ld2Var.r5 = -1;
            }
            if (this.I == null || ld2Var.m6) {
                r12 = 0;
            } else {
                r12 = 0;
                int ceil = (int) Math.ceil(ld2Var.h3.getLineLeft(0));
                int i43 = ld2Var.j3;
                if (i43 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(ld2Var.h3.getLineWidth(0))) + f5 + ol.M(7.0f) + ld2Var.getExtraTextX();
                } else {
                    if (i43 != 0) {
                        M2 = (i43 + f5) - ol.M(23.0f);
                        extraTextX = ld2Var.getExtraTextX();
                    } else {
                        M2 = (ceil + f5) - ol.M(23.0f);
                        extraTextX = ld2Var.getExtraTextX();
                    }
                    f16 = M2 - extraTextX;
                }
                if (ld2Var.f5 && this.C) {
                    id0 id0Var = this.I;
                    boolean z2 = ld2Var.e5;
                    float f28 = this.r;
                    if (z2) {
                        f28 = (f4 - f28) / f7;
                    }
                    id0Var.setAlpha((int) (yze.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(ds7.d4);
                }
                this.I.setBounds((int) f16, M13 - ol.M(1.0f), (int) (this.I.c.d.f.a + f16), ol.M(16.0f) + (M13 - ol.M(1.0f)));
                id0 id0Var2 = this.I;
                Paint paint = ld2Var.O6.c;
                id0Var2.c(canvas4);
            }
        } else {
            f6 = 2.0f;
            r12 = 0;
            f7 = 0.3f;
            i10 = 2;
        }
        if (((ld2Var.a5 || ld2Var.Z4 || ld2Var.b5) && !ld2Var.c5) || (poll2 = ld2Var.m5) == null || !poll2.quiz || poll2.close_period == 0 || !ld2Var.m6) {
            i11 = i9;
            i12 = i8;
            f8 = 13.0f;
            i13 = -1;
            j2 = j;
        } else {
            i12 = i8;
            long max = Math.max(0L, (ld2Var.m5.close_date * 1000) - ConnectionsManager.getInstance(ld2Var.d6).getCurrentTimeMillis());
            i11 = i9;
            if (this.z != null) {
                f15 = 1000.0f;
            } else {
                f15 = 1000.0f;
            }
            this.z = ol.i0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(wtb.T2.measureText(r6));
            this.y = max;
            if (max <= 0 && !ld2Var.a5) {
                if (ld2Var.T5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    ld2Var.T5.w0 = 0L;
                }
                ld2Var.ib.d2();
            }
            int M14 = (ld2Var.O6.getBounds().right - this.A) - ol.M(ld2Var.T5.O3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                wtb.T2.setColor(ld2Var.a2(ld2Var.T5.O3() ? wtb.ha : wtb.ga));
            }
            if (this.B) {
                wtb.T2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, M14, ol.M(11.0f) + M13, wtb.T2);
            wtb.Z1.setColor(wtb.T2.getColor());
            int w2 = cn9.w(13.0f, this.A, M14);
            int M15 = ol.M(5.1f);
            int M16 = ol.M(6.0f) + M13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(w2 - M15, M16 - M15, w2 + M15, M15 + M16);
                float min = (max / (Math.min(60, ld2Var.m5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, wtb.Z1);
                ld2Var.p5.a(min, ld2Var.c5 ? 1.0f - this.r : 1.0f, canvas, wtb.Z1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(w2, M16, M15, wtb.Z1);
            }
            if (max > 60000 || this.H != 0.0f) {
                wtb.Z1.setAlpha((int) (this.H * 255.0f));
                float f30 = w2;
                canvas4.drawLine(f30 - (ol.M(2.1f) * this.H), M16 - ol.M(7.5f), (ol.M(2.1f) * this.H) + f30, M16 - ol.M(7.5f), wtb.Z1);
                float f31 = M16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (ol.M(3.0f) * this.H), f30, f31, wtb.Z1);
                if (max <= 60000) {
                    j2 = j;
                    float f32 = this.H - (j2 / 180.0f);
                    this.H = f32;
                    if (f32 < 0.0f) {
                        this.H = 0.0f;
                    }
                    ld2Var.invalidate();
                }
            }
            j2 = j;
            ld2Var.invalidate();
        }
        if (drawableArr[r12] != null && ((i36 = iArr[r12]) == 1 || i36 == 3)) {
            if (i36 == 3) {
                canvas4.save();
                float f33 = ld2Var.v5;
                canvas4.scale(f33, f33, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
                canvas4.restore();
            }
        }
        boolean C4 = ld2Var.T5.C4();
        TLRPC.Poll poll3 = ld2Var.m5;
        boolean z3 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z4 = (C4 && ld2Var.T5.q()) ? true : r12;
        boolean z5 = (ld2Var.Z4 && !this.w && this.v) ? true : r12;
        if (!this.C || z5) {
            f9 = 255.0f;
        } else {
            boolean z6 = ld2Var.e5;
            float f34 = this.r;
            if (z6) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i44 = (int) f9;
        int max2 = Math.max(ld2Var.V4, (int) r12);
        while (true) {
            int i45 = ld2Var.W4;
            if (i45 == i13) {
                i45 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i45, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            kd2 kd2Var = (kd2) arrayList4.get(max2);
            kd2Var.a = (int) f5;
            int i46 = kd2Var.b;
            int i47 = kd2Var.c;
            if (kd2Var.A != null) {
                i46 = ol.V1(sd2Var.L1, kd2Var.C, i46);
                i47 = ol.V1(sd2Var.L1, kd2Var.D, i47);
            }
            int i48 = i47;
            TLRPC.TodoItem todoItem = kd2Var.t;
            if ((todoItem == null || todoItem.id != ld2Var.f6) && (((bArr = ld2Var.h6) == null || Arrays.equals(kd2Var.s.option, bArr)) && ((pollAnswer = kd2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, ld2Var.g6)))) {
                canvas4.save();
                int i49 = i12;
                int p1 = wtb.p1(0.12f, i49);
                if (kd2Var.v != p1) {
                    eg0 eg0Var = kd2Var.w;
                    kd2Var.v = p1;
                    i18 = i44;
                    wtb.F1(eg0Var, p1, false);
                } else {
                    i18 = i44;
                }
                long j5 = j2;
                kd2Var.w.setBounds((int) (f5 - ol.M(8.0f)), (ld2Var.kb + i46) - ol.M(f8), (int) (f26 - ol.M(23.0f)), ol.M(f8) + ld2Var.kb + i46 + i48);
                kd2Var.w.draw(canvas4);
                canvas4.restore();
                pm8 pm8Var2 = kd2Var.x;
                if (pm8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    pm8Var2.setBounds(i19, (ld2Var.kb + i46) - ol.M(f8), i21, ol.M(f8) + ld2Var.kb + i46 + i48);
                    i20 = i11;
                    kd2Var.x.k(i20);
                    pm8 pm8Var3 = kd2Var.x;
                    Paint paint2 = ld2Var.O6.c;
                    pm8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                kd2Var.m = ol.M(z4 ? 48.0f : 35.0f) + f5;
                kd2Var.n = ld2Var.kb + i46;
                canvas4.translate(ol.M(z4 ? 48.0f : 35.0f) + f5, i46 + ld2Var.kb);
                if (sd2Var.x0) {
                    canvas4.translate(0.0f, sd2Var.k0);
                }
                int alpha2 = wtb.P2.getAlpha();
                if (kd2Var.A != null) {
                    i22 = alpha2;
                    wtb.P2.setAlpha((int) (alpha2 * sd2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (C4 && z4 && kd2Var.q != null && (checkBoxBase2 = ld2Var.i7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-ol.M(7.66f)) * progress);
                    kd2Var.n = ((-ol.M(7.66f)) * progress) + kd2Var.n;
                }
                if (max2 == ld2Var.y0 && ld2Var.x4.h(canvas4, 4)) {
                    ld2Var.invalidate();
                }
                if (kd2Var.o && (pm8Var = kd2Var.x) != null) {
                    canvas4.translate(-pm8Var.d(ol.M(7.0f)), 0.0f);
                }
                kd2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = kd2Var.p;
                km kmVar = kd2Var.r;
                if (kd2Var.A != null) {
                    int i50 = i20;
                    f12 = sd2Var.L1;
                    i23 = i50;
                } else {
                    i23 = i20;
                    f12 = 1.0f;
                }
                i24 = max2;
                i25 = i23;
                i26 = i21;
                f13 = f5;
                int i51 = i22;
                j3 = j5;
                arrayList2 = arrayList4;
                i27 = i19;
                i28 = i18;
                om.drawAnimatedEmojis(canvas, staticLayout4, kmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, ld2Var.L1(1, staticLayout4.getPaint().getColor()));
                if (kd2Var.A != null) {
                    wtb.P2.setAlpha((int) ((1.0f - sd2Var.L1) * i51));
                    kd2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = kd2Var.A;
                    om.drawAnimatedEmojis(canvas, staticLayout5, kd2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - sd2Var.L1, ld2Var.L1(1, staticLayout5.getPaint().getColor()));
                    wtb.P2.setAlpha(i51);
                }
                canvas.restore();
                if (C4 && z4 && kd2Var.q != null && (checkBoxBase = ld2Var.i7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        mqb mqbVar5 = kd2Var.q;
                        mqbVar5.p = f25 - ol.M(8.0f);
                        mqbVar5.c(0.0f, (kd2Var.q.h() / f6) + (kd2Var.p.getHeight() - ol.M(6.0f)), progress2, i49, canvas);
                        i29 = i49;
                        canvas2 = canvas;
                        wtb.P2.setAlpha(i51);
                        if (!C4 || ((!ld2Var.Z4 || (!this.w && this.v)) && !ld2Var.a5 && !ld2Var.b5 && ((!this.x || (this.v && !this.w)) && (!this.C || z5)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = ld2Var.m5;
                            if (poll4 == null || !poll4.quiz) {
                                wtb.S1.setColor(ld2Var.a2(ld2Var.T5.O3() ? wtb.qc : wtb.oe));
                            } else {
                                boolean z7 = kd2Var.l;
                                s87 s87Var = ld2Var.T5;
                                int i52 = z7 ? s87Var.O3() ? wtb.fa : wtb.ea : s87Var.O3() ? wtb.ha : wtb.ga;
                                if (!ld2Var.O6.l() || wtb.d1(i52)) {
                                    wtb.S1.setColor(ld2Var.a2(i52));
                                } else {
                                    wtb.S1.setColor(ld2Var.a2(ld2Var.T5.O3() ? wtb.qc : wtb.oe));
                                }
                            }
                            if (this.C && !z5) {
                                float f35 = i28;
                                wtb.M2.setAlpha((int) ((wtb.M2.getAlpha() / 255.0f) * f35));
                                wtb.S1.setAlpha((int) (f35 * (wtb.S1.getAlpha() / 255.0f)));
                            }
                            boolean z8 = kd2Var.i || kd2Var.k || ((poll = ld2Var.m5) != null && poll.quiz && kd2Var.l && (ld2Var.Z4 || ld2Var.a5 || ld2Var.b5 || (this.x && (!this.v || this.w))));
                            int i53 = kd2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(yze.b((int) Math.ceil(((kd2Var.d - i53) * this.r) + i53), 0, 100)));
                            float ceil2 = (-ol.M(6.5f)) - ((int) Math.ceil(wtb.M2.measureText(format)));
                            float M17 = ol.M(14.0f);
                            if (!z8 || (staticLayout = kd2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = ld2Var.X4;
                                    canvas2.drawText(format, ceil2, M17 + f14, wtb.M2);
                                    int M18 = ld2Var.e7 - ol.M(76.0f);
                                    float f36 = kd2Var.h;
                                    float f37 = ((kd2Var.g - f36) * this.r) + f36;
                                    if (z5) {
                                        int color3 = wtb.S1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float M19 = M18 - (this.u ? ol.M(37.33f) : 0);
                                        i35 = i25;
                                        wtb.S1.setColor(lo2.o(i35, (alpha3 << 4) / ds7.d4));
                                        float f38 = f37 * M19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - ol.M(f6), 0.0f), ol.M(6.0f) + i48, M19, ol.M(11.0f) + i48);
                                        canvas2.drawRoundRect(rectF2, ol.M(f6), ol.M(f6), wtb.S1);
                                        wtb.S1.setColor(color3);
                                        rectF2.set(0.0f, ol.M(6.0f) + i48, f38, ol.M(11.0f) + i48);
                                        canvas2.drawRoundRect(rectF2, ol.M(f6), ol.M(f6), wtb.S1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z8) {
                                        i25 = i35;
                                    } else {
                                        float M20 = rectF2.left - ol.M(15.5f);
                                        float centerY = rectF2.centerY() + ld2Var.X4;
                                        float M21 = ol.M(7.0f);
                                        float M22 = ol.M(z3 ? 4.5f : 7.0f);
                                        float f39 = M20 - M21;
                                        float f40 = centerY - M21;
                                        float f41 = M20 + M21;
                                        float f42 = centerY + M21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = ld2Var.m5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || kd2Var.l) ? wtb.K4[ld2Var.T5.O3() ? 1 : 0] : wtb.L4[ld2Var.T5.O3() ? 1 : 0];
                                        gg0.t(drawable2, M20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (ld2Var.ud == null) {
                                            Paint paint3 = new Paint(1);
                                            ld2Var.ud = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        ld2Var.ud.setColor(wtb.S1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, M22, M22, ld2Var.ud);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, M17 + f14, wtb.M2);
                            int M182 = ld2Var.e7 - ol.M(76.0f);
                            float f362 = kd2Var.h;
                            float f372 = ((kd2Var.g - f362) * this.r) + f362;
                            if (z5) {
                            }
                            if (z8) {
                            }
                        }
                        if (!C4 || (!(ld2Var.Z4 || ld2Var.a5 || ld2Var.b5 || (this.x && (!this.v || this.w))) || z5 || this.C)) {
                            if (ld2Var.A2()) {
                                wtb.a2.setColor(ld2Var.a2(ld2Var.T5.O3() ? wtb.rc : wtb.pe));
                            } else {
                                wtb.a2.setColor(ld2Var.a2(ld2Var.T5.O3() ? wtb.sc : wtb.qe));
                            }
                            if (this.C && !z5) {
                                wtb.a2.setAlpha((int) ((255 - i28) * (wtb.a2.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-ol.M(f6), ol.M(f8) + i48, f25 - ol.M(z4 ? 71.0f : 58.0f), ol.M(f8) + i48, wtb.a2);
                            if (C4) {
                                if (ld2Var.c5) {
                                    i31 = i24;
                                    if (i31 != ld2Var.g5 || z5) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (ld2Var.T5.O3()) {
                                                wtb.X1.setColor(ld2Var.a2(ld2Var.A2() ? wtb.Lb : wtb.Kb));
                                            } else {
                                                wtb.X1.setColor(ld2Var.a2(ld2Var.A2() ? wtb.sd : wtb.rd));
                                            }
                                            if (this.C && !z5) {
                                                wtb.X1.setAlpha((int) ((255 - i28) * (wtb.X1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -ol.M(z4 ? 35.0f : 22.0f);
                                            float M23 = ol.M(9.0f);
                                            float M24 = ol.M(z3 ? 8.0f : 8.5f);
                                            if (z3) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - M24, M23 - M24, f43 + M24, M24 + M23, ol.M(4.0f), ol.M(4.0f), wtb.X1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, M23, M24, wtb.X1);
                                                if (!z5) {
                                                }
                                            }
                                            int M25 = ol.M(z3 ? 8.0f : 8.5f);
                                            i32 = wtb.k7;
                                            if (ld2Var.T5.O3() && ld2Var.a2(i32) == -1) {
                                                i32 = wtb.rb;
                                            }
                                            ld2Var.i7[i24].h(-1, ld2Var.T5.O3() ? wtb.qc : wtb.oe, i32);
                                            i33 = M25 / 2;
                                            ld2Var.i7[i24].e((-ol.M(z4 ? 35.0f : 22.0f)) - i33, ol.M(9.0f) - i33, M25, M25);
                                            ld2Var.i7[i24].i(z3 ? ol.M(5.0f) : 0.0f);
                                            ld2Var.i7[i24].l(z3 ? 19.0f : 20.0f);
                                            ld2Var.i7[i24].a(canvas3);
                                            if (kd2Var.t != null && kd2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = ld2Var.i7[i24].getProgress();
                                                float S1 = ol.S1(0.5f, 1.0f, progress3);
                                                kd2Var.z.i0(ol.M(8.0f) + ((-ol.M(!z4 ? 35.0f : 22.0f)) - i33), ol.M(9.0f) - (ol.M(20.0f) / 2), ol.M(20.0f), ol.M(20.0f));
                                                ImageReceiver imageReceiver = kd2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), kd2Var.z.x(), ds7.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = kd2Var.z;
                                                canvas4.scale(S1, S1, imageReceiver2.L0, imageReceiver2.s());
                                                kd2Var.z.setAlpha(progress3);
                                                kd2Var.z.g(canvas4);
                                                canvas4.restore();
                                                canvas4.drawCircle(-ol.M(z4 ? 35.0f : 22.0f), ol.M(9.0f), ol.M(11.0f), this.J);
                                                canvas4.restore();
                                                canvas4.restore();
                                            }
                                            canvas4 = canvas3;
                                            canvas4.restore();
                                        }
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    } else {
                                        wtb.X1.setColor(ld2Var.a2(ld2Var.T5.O3() ? wtb.qc : wtb.oe));
                                        if (this.C && !z5) {
                                            wtb.X1.setAlpha((int) ((255 - i28) * (wtb.X1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-ol.M(z4 ? 35.0f : 22.0f)) - ol.M(8.5f), ol.M(9.0f) - ol.M(8.5f), ol.M(8.5f) + (-ol.M(23.0f)), ol.M(8.5f) + ol.M(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, ld2Var.h5, false, wtb.X1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z4) {
                                if (kd2Var.i) {
                                    if (this.L == null) {
                                        Path path = new Path();
                                        this.L = path;
                                        path.moveTo(-ol.M(3.66f), ol.M(0.16f));
                                        this.L.lineTo(ol.M(-1.0f), ol.M(3.0f));
                                        this.L.lineTo(ol.M(3.66f), ol.M(-3.0f));
                                    }
                                    if (this.K == null) {
                                        Paint paint5 = new Paint(1);
                                        this.K = paint5;
                                        paint5.setStyle(Paint.Style.STROKE);
                                        this.K.setStrokeCap(Paint.Cap.ROUND);
                                        this.K.setStrokeJoin(Paint.Join.ROUND);
                                    }
                                    this.K.setStrokeWidth(ol.M(1.833f));
                                    this.K.setColor(ld2Var.a2(ld2Var.T5.O3() ? wtb.qc : wtb.oe));
                                    canvas4.save();
                                    canvas4.translate(-ol.M(z4 ? 35.0f : 22.0f), ol.M(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    wtb.a2.setColor(ld2Var.a2(ld2Var.T5.O3() ? wtb.qc : wtb.oe));
                                    canvas4.drawCircle(-ol.M(z4 ? 35.0f : 22.0f), ol.M(9.0f), ol.M(2.5f), wtb.a2);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (ld2Var.T5.O3()) {
                            }
                            if (this.C) {
                                wtb.X1.setAlpha((int) ((255 - i28) * (wtb.X1.getAlpha() / 255.0f)));
                            }
                            float f432 = -ol.M(z4 ? 35.0f : 22.0f);
                            float M232 = ol.M(9.0f);
                            float M242 = ol.M(z3 ? 8.0f : 8.5f);
                            if (z3) {
                            }
                            int M252 = ol.M(z3 ? 8.0f : 8.5f);
                            i32 = wtb.k7;
                            if (ld2Var.T5.O3()) {
                                i32 = wtb.rb;
                            }
                            ld2Var.i7[i24].h(-1, ld2Var.T5.O3() ? wtb.qc : wtb.oe, i32);
                            i33 = M252 / 2;
                            ld2Var.i7[i24].e((-ol.M(z4 ? 35.0f : 22.0f)) - i33, ol.M(9.0f) - i33, M252, M252);
                            ld2Var.i7[i24].i(z3 ? ol.M(5.0f) : 0.0f);
                            ld2Var.i7[i24].l(z3 ? 19.0f : 20.0f);
                            ld2Var.i7[i24].a(canvas3);
                            if (kd2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = ld2Var.i7[i24].getProgress();
                                float S12 = ol.S1(0.5f, 1.0f, progress32);
                                kd2Var.z.i0(ol.M(8.0f) + ((-ol.M(!z4 ? 35.0f : 22.0f)) - i33), ol.M(9.0f) - (ol.M(20.0f) / 2), ol.M(20.0f), ol.M(20.0f));
                                ImageReceiver imageReceiver3 = kd2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), kd2Var.z.x(), ds7.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = kd2Var.z;
                                canvas4.scale(S12, S12, imageReceiver22.L0, imageReceiver22.s());
                                kd2Var.z.setAlpha(progress32);
                                kd2Var.z.g(canvas4);
                                canvas4.restore();
                                canvas4.drawCircle(-ol.M(z4 ? 35.0f : 22.0f), ol.M(9.0f), ol.M(11.0f), this.J);
                                canvas4.restore();
                                canvas4.restore();
                            }
                            canvas4 = canvas3;
                            canvas4.restore();
                        } else {
                            canvas4 = canvas;
                        }
                        rectF = rectF2;
                        canvas4.restore();
                    }
                }
                canvas2 = canvas;
                i29 = i49;
                wtb.P2.setAlpha(i51);
                if (C4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (C4) {
                }
                if (ld2Var.A2()) {
                }
                if (this.C) {
                    wtb.a2.setAlpha((int) ((255 - i28) * (wtb.a2.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-ol.M(f6), ol.M(f8) + i48, f25 - ol.M(z4 ? 71.0f : 58.0f), ol.M(f8) + i48, wtb.a2);
                if (C4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (ld2Var.T5.O3()) {
                }
                if (this.C) {
                }
                float f4322 = -ol.M(z4 ? 35.0f : 22.0f);
                float M2322 = ol.M(9.0f);
                float M2422 = ol.M(z3 ? 8.0f : 8.5f);
                if (z3) {
                }
                int M2522 = ol.M(z3 ? 8.0f : 8.5f);
                i32 = wtb.k7;
                if (ld2Var.T5.O3()) {
                }
                ld2Var.i7[i24].h(-1, ld2Var.T5.O3() ? wtb.qc : wtb.oe, i32);
                i33 = M2522 / 2;
                ld2Var.i7[i24].e((-ol.M(z4 ? 35.0f : 22.0f)) - i33, ol.M(9.0f) - i33, M2522, M2522);
                ld2Var.i7[i24].i(z3 ? ol.M(5.0f) : 0.0f);
                ld2Var.i7[i24].l(z3 ? 19.0f : 20.0f);
                ld2Var.i7[i24].a(canvas3);
                if (kd2Var.t != null) {
                }
                canvas4 = canvas3;
                canvas4.restore();
            } else {
                i28 = i44;
                j3 = j2;
                i24 = max2;
                arrayList2 = arrayList4;
                f13 = f5;
                i30 = i10;
                i29 = i12;
                i25 = i11;
                i26 = i4;
                i27 = i3;
            }
            max2 = i24 + 1;
            i12 = i29;
            i44 = i28;
            f5 = f13;
            i3 = i27;
            i11 = i25;
            arrayList = arrayList2;
            j2 = j3;
            i4 = i26;
            i10 = i30;
            i13 = -1;
        }
        int i54 = i44;
        long j6 = j2;
        float f44 = f5;
        ArrayList arrayList5 = arrayList;
        int i55 = i10;
        int i56 = i4;
        int i57 = i3;
        if (arrayList5.isEmpty()) {
            i14 = 0;
        } else {
            kd2 kd2Var2 = (kd2) z00.g(1, arrayList5);
            int i58 = kd2Var2.b;
            int i59 = kd2Var2.c;
            if (kd2Var2.A != null) {
                i58 = ol.V1(sd2Var.L1, kd2Var2.C, i58);
                i59 = ol.V1(sd2Var.L1, kd2Var2.D, i59);
            }
            i14 = ld2Var.kb + i58 + i59;
        }
        if (this.s) {
            i15 = sd2Var.V2 ? ol.V1(sd2Var.L1, sd2Var.X2, ld2Var.Q1) : ld2Var.Q1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i57;
            i17 = i56;
        } else {
            int M26 = ol.M(f8) + i14;
            int M27 = ol.M(44.33f);
            bm8 bm8Var = this.l;
            TLRPC.Poll poll6 = ld2Var.m5;
            bm8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? wtb.I2 : wtb.F2).getColor());
            i16 = i57;
            i17 = i56;
            this.l.setBounds(i16, M26, i17, M27 + M26);
            this.l.draw(canvas4);
            if (ld2Var.ib != null) {
                canvas4.save();
                canvas4.translate(i16, M26);
                ld2Var.ib.h1(ld2Var);
                canvas4.restore();
            }
            if ((!ld2Var.Z4 && !ld2Var.a5 && !ld2Var.b5) || z5 || this.C) {
                int color4 = wtb.a2.getColor();
                if (ld2Var.A2()) {
                    wtb.a2.setColor(ld2Var.a2(ld2Var.T5.O3() ? wtb.sc : wtb.qe));
                } else {
                    wtb.a2.setColor(ld2Var.a2(ld2Var.T5.O3() ? wtb.rc : wtb.pe));
                }
                if (this.C && !z5) {
                    wtb.a2.setAlpha((int) ((255 - i54) * (wtb.a2.getAlpha() / 255.0f)));
                }
                float f45 = M26 + i15;
                canvas4.drawLine((f44 + ol.M(35.0f)) - ol.M(f6), f45, ((f44 + ol.M(35.0f)) + f25) - ol.M(58.0f), f45, wtb.a2);
                wtb.a2.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        fn8 fn8Var2 = this.k;
        float b = fn8Var2 != null ? fn8Var2.b() : 0.0f;
        float f46 = (C4 || (tnVar = ld2Var.C3) == null || !tnVar.isVisible()) ? 0.0f : 1.0f;
        boolean z9 = ld2Var.u2;
        float f47 = z9 ? 1.0f : 0.0f;
        if (z9) {
            int M28 = ol.M((ld2Var.T5.O3() || ld2Var.F6 || ld2Var.K) ? f6 : 8.0f) + ld2Var.getCurrentBackgroundLeft();
            int M29 = ol.M(f8) + i14;
            if (ld2Var.T5.O3()) {
                wtb.M2.setColor(ld2Var.a2(wtb.Ob));
            } else {
                wtb.M2.setColor(ld2Var.a2(wtb.Bd));
            }
            f10 = b;
            ld2Var.M2.set(M28, M29, ld2Var.D2 + M28, ol.M(44.0f) + M29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i55) {
                drawable3.setBounds(M28 - ol.M(this.b ? 6.0f : 0.0f), M29, ld2Var.D2 + M28, ol.M(44.0f) + M29);
                drawableArr[0].draw(canvas4);
            }
            if (ld2Var.T5.S3() && (fn8Var = this.k) != null) {
                fn8Var.c(ld2Var.a2(ld2Var.T5.O3() ? wtb.Ob : wtb.Bd));
                this.k.setBounds(i16, M29, i17, ol.M(44.0f) + M29);
                this.k.d((-ol.M(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (ld2Var.r2 != null) {
                canvas4.save();
                canvas4.translate(M28 + ld2Var.B2, ol.M(14.5f) + M29);
                ld2Var.r2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (ld2Var.B3 != null) {
                float M30 = ((1.0f - f46) * ol.M(6.0f)) + ol.M(25.0f) + i14;
                canvas4.save();
                if (sd2Var.x0) {
                    canvas4.translate(((ld2Var.getBackgroundDrawableRight() + sd2Var.i0) + (ld2Var.getBackgroundDrawableLeft() + sd2Var.h0)) / f6, M30);
                } else {
                    canvas4.translate((ld2Var.getBackgroundDrawableRight() + ld2Var.getBackgroundDrawableLeft()) / f6, M30);
                }
                ld2Var.B3.setBounds(-1, -1, 1, 1);
                tn tnVar2 = ld2Var.B3;
                TLRPC.Poll poll7 = ld2Var.m5;
                tnVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? wtb.I2 : wtb.F2).getColor());
                ld2Var.B3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (C4 || ld2Var.C3 == null) {
            f11 = 1.0f;
        } else {
            float M31 = (ol.M(3.0f) * f47) + ig4.A(1.0f, f46, ol.M(6.0f), ol.M(41.0f) + i14);
            canvas4.save();
            if (sd2Var.x0) {
                canvas4.translate(((ld2Var.getBackgroundDrawableRight() + sd2Var.i0) + (ld2Var.getBackgroundDrawableLeft() + sd2Var.h0)) / f6, M31);
            } else {
                canvas4.translate((i16 + i17) / f6, M31);
            }
            ld2Var.C3.setBounds(-1, -1, 1, 1);
            tn tnVar3 = ld2Var.C3;
            TLRPC.Poll poll8 = ld2Var.m5;
            tnVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? wtb.I2 : wtb.F2).getColor());
            f11 = 1.0f;
            ct3.b(canvas4, ld2Var.C3, 1.0f - f10);
            canvas4.restore();
        }
        j(j6);
        canvas4.restore();
        if (f10 >= f11) {
            ld2Var.c0(true);
        }
        v69 v69Var = ld2Var.r3;
        if (v69Var != null) {
            if ((v69Var.e || v69Var.f) && (r77Var = ld2Var.O6) != null) {
                canvas4.save();
                canvas4.clipPath(r77Var.n());
                Paint paint6 = ld2Var.r3.i;
                s87 s87Var2 = ld2Var.T5;
                int a24 = ld2Var.a2((s87Var2 == null || !s87Var2.O3() || ld2Var.T5.t1) ? wtb.Ld : wtb.Rb);
                wtb.h1();
                paint6.setColor(wtb.p1(0.2f, a24));
                ld2Var.r3.c(canvas4, ld2Var.o0, ld2Var.u0, r77Var.getBounds(), ld2Var.R1(true));
                canvas.restore();
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.T4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((kd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        bm8 bm8Var = this.l;
        if (bm8Var != null) {
            bm8Var.a.setState(StateSet.NOTHING);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0a18  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0a29  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0a5c  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0aa6  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0aae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(s87 s87Var, boolean z) {
        boolean z2;
        float f;
        String L0;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        CharSequence charSequence;
        float f2;
        boolean z8;
        boolean z9;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte[] bArr;
        fa9 fa9Var;
        int i2;
        int i3;
        boolean z10;
        int i4;
        CharSequence charSequence2;
        int i5;
        int i6;
        Object obj;
        Object obj2;
        int i7;
        kd2 kd2Var;
        Boolean bool;
        eg0 Y;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i8;
        fa9 fa9Var2;
        ArrayList arrayList3;
        Object obj3;
        Object obj4;
        int i9;
        TLRPC.PollAnswer pollAnswer;
        boolean z11;
        boolean z12;
        CharSequence charSequence4;
        byte[] bArr2;
        int i10;
        CharSequence charSequence5;
        int i11;
        kd2 kd2Var2;
        int i12;
        float f3;
        boolean z13;
        ArrayList arrayList4;
        int i13;
        boolean contains;
        int i14;
        boolean z14;
        int i15;
        int i16;
        boolean z15;
        boolean z16;
        TLRPC.Message message;
        vac vacVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        tn tnVar;
        int currentTime;
        int i17;
        TLRPC.Message message2;
        vac vacVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i18;
        boolean z17;
        int i19;
        s87 s87Var2 = s87Var;
        ld2 ld2Var = this.a;
        fa9 fa9Var3 = ld2Var.O;
        ArrayList arrayList5 = ld2Var.T4;
        int i20 = ld2Var.d6;
        if (ld2Var.p5 == null) {
            ld2Var.p5 = new qyb();
        }
        ld2Var.b5 = false;
        ld2Var.B0(0);
        ld2Var.y9 = true;
        ld2Var.I9 = !ld2Var.x6;
        ld2Var.O1 = false;
        int min = Math.min(ol.M(500.0f), s87Var2.l1());
        ld2Var.e7 = ol.M(31.0f) + min;
        TLRPC.MessageMedia n1 = s87.n1(s87Var2.k);
        boolean z18 = n1 instanceof TLRPC.TL_messageMediaPoll;
        if (z18) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
            TLRPC.Poll poll = tL_messageMediaPoll.poll;
            boolean z19 = poll.quiz;
            z5 = poll.public_voters;
            boolean z20 = poll.multiple_choice;
            int i21 = tL_messageMediaPoll.results.total_voters;
            this.H = poll.close_date - ConnectionsManager.getInstance(i20).getCurrentTime() < 60 ? 0.0f : 1.0f;
            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
            boolean z21 = poll2.closed;
            ld2Var.a5 = z21;
            z2 = z18;
            ld2Var.b5 = s87Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = of6.L0(2131750647);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? of6.L0(z23 ? 2131746159 : 2131754233) : z23 ? of6.L0(2131746302) : of6.L0(2131754234);
            }
            L0 = L02;
            ld2Var.m5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            ld2Var.n5 = pollResults2.results;
            ld2Var.o5 = pollResults2.total_voters;
            CharSequence charSequence6 = s87Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                s87Var2.l0();
                this.d = s87Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = ld2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = ld2Var.e7 - ol.M(38.0f);
                this.e = M2 - ol.M(18.0f);
                this.f = 0;
                TLRPC.PollResults pollResults3 = tL_messageMediaPoll.results;
                if (pollResults3 == null || pollResults3.solution_media == null) {
                    tL_textWithEntities3 = tL_textWithEntities4;
                    i18 = i21;
                    i19 = M2;
                    z17 = z19;
                    z6 = z20;
                    f = 1.0f;
                } else {
                    if (this.n == null) {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                        this.n = new rm8(i20, ld2Var, ld2Var.gc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                    }
                    z17 = z19;
                    i19 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(s87Var2, tL_messageMediaPoll.results.solution_media, s87Var, i19, nm8.c(-3, s87Var2.k), !z);
                    rm8 rm8Var = this.n;
                    if (rm8Var.T) {
                        this.f = rm8Var.f(i19);
                    }
                    if (ld2Var.O0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(of6.L0(2131746160), wtb.Y2, min - ol.M(30.0f), TextUtils.TruncateAt.END), wtb.Y2, min - ol.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                q87 q87Var = new q87(s87Var2, this.d, wtb.a3, i19 - ol.M(11.0f));
                ld2Var.t3 = q87Var;
                int M3 = ol.M(37.0f) + q87Var.b();
                int i22 = this.f;
                this.g = M3 + (i22 > 0 ? i22 + ol.M(14.0f) : 0);
                z3 = false;
                ld2Var.Ua = om.update(0, (View) ld2Var, false, ld2Var.Ua, (ArrayList<p87>) ld2Var.t3.f);
            } else {
                tL_textWithEntities3 = tL_textWithEntities4;
                i18 = i21;
                z17 = z19;
                z6 = z20;
                z3 = false;
                f = 1.0f;
            }
            tL_textWithEntities = tL_textWithEntities3;
            i = i18;
            z4 = z17;
        } else {
            z2 = z18;
            f = 1.0f;
            this.H = 1.0f;
            ld2Var.a5 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) n1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = of6.L0((!todoList.others_can_complete || s87Var2.A0() == xgc.h(i20).e()) ? 2131748211 : 2131748331);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (s87Var2.L2 && (message2 = s87Var2.k) != null && (vacVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = vacVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        ld2Var.Z4 = s87Var2.U4();
        this.w = s87Var2.E2();
        float f4 = f;
        this.x = a0e.a(sn8.a(s87Var2), 7);
        if (ld2Var.Z4) {
            s87Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = sx3.l(new SpannableStringBuilder(tL_textWithEntities.text), wtb.O2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable B5 = s87.B5(l, arrayList6, wtb.O2.getFontMetricsInt(), true);
            s87.a(B5, tL_textWithEntities.entities, ld2Var.T5.O3(), false, false);
            charSequence = B5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, wtb.O2, (ol.M(2.0f) + min) - (ld2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        ld2Var.o2 = staticLayout;
        ld2Var.Ta = om.update(0, (View) ld2Var, false, ld2Var.Ta, staticLayout);
        StaticLayout staticLayout2 = ld2Var.o2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i23 = 0; i23 < lineCount; i23++) {
                f2 = 0.0f;
                if (ld2Var.o2.getLineLeft(i23) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, wtb.T2, min, truncateAt), wtb.T2, (ol.M(2.0f) + min) - (ld2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        ld2Var.h3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = of6.a0;
            if (!z8) {
                i17 = 0;
                if (z25) {
                    ld2Var.j3 = -((int) Math.ceil(ld2Var.h3.getLineLeft(0)));
                }
                ld2Var.j3 = i17;
            } else if (z25) {
                i17 = 0;
                ld2Var.j3 = i17;
            } else {
                ld2Var.j3 = (int) Math.ceil(r7 - ld2Var.h3.getLineWidth(0));
            }
        }
        int M4 = min - ol.M(s87Var2.O3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (ld2Var.m6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? wtb.I2 : wtb.F2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) n1;
                ellipsize = (ld2Var.T5.O3() || ld2Var.T5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? of6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(s87.z0(tL_messageMediaToDo2))) : of6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(s87.z0(tL_messageMediaToDo2)), uh3.k(xgc.t0, ld2Var.T5.Z0()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? of6.L0(2131747847) : of6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? of6.L0(2131747848) : of6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!ld2Var.a5 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) n1;
                int i24 = tL_messageMediaPoll2.poll.close_date;
                if (i24 > 0 && (currentTime = i24 - ConnectionsManager.getInstance(i20).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    yz2 yz2Var = this.j;
                    if (yz2Var == null) {
                        yz2Var = new yz2(new r51((byte) 3, this, z26));
                        this.j = yz2Var;
                    }
                    z9 = z5;
                    yz2Var.a(currentTime);
                    tn tnVar2 = ld2Var.C3;
                    if (tnVar2 == null) {
                        tn tnVar3 = new tn(false, true, true);
                        ld2Var.C3 = tnVar3;
                        tnVar3.setCallback(ld2Var);
                        tnVar2 = ld2Var.C3;
                        tnVar2.b = 17;
                        tnVar2.N = ol.q.x;
                    }
                    tnVar2.w(ol.M(11.0f));
                    ld2Var.C3.u(((z9 || z6) ? wtb.I2 : wtb.F2).getColor());
                    ld2Var.C3.t(of6.M(currentTime, z26), !z, true);
                    tnVar = ld2Var.B3;
                    if (tnVar == null) {
                        tn tnVar4 = new tn(false, true, true);
                        ld2Var.B3 = tnVar4;
                        tnVar4.setCallback(ld2Var);
                        tnVar = ld2Var.B3;
                        tnVar.b = 17;
                        tnVar.N = ol.q.x;
                    }
                    tnVar.w(ol.M(13.0f));
                    ld2Var.B3.u(((!z9 || z6) ? wtb.I2 : wtb.F2).getColor());
                    ld2Var.B3.t(ellipsize, !z, true);
                    ld2Var.A3 = null;
                }
            }
            z9 = z5;
            yz2 yz2Var2 = this.j;
            if (yz2Var2 != null) {
                yz2Var2.b();
            }
            ld2Var.C3 = null;
            tnVar = ld2Var.B3;
            if (tnVar == null) {
            }
            tnVar.w(ol.M(13.0f));
            ld2Var.B3.u(((!z9 || z6) ? wtb.I2 : wtb.F2).getColor());
            ld2Var.B3.t(ellipsize, !z, true);
            ld2Var.A3 = null;
        }
        ld2Var.Z2(s87Var2);
        e(z24 ? 30 : yg7.s1(i20).l4.S.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) n1).results) == null) {
            id0 id0Var = this.I;
            if (id0Var != null) {
                id0Var.d(null, false);
            }
        } else {
            id0 id0Var2 = this.I;
            if (id0Var2 != null) {
                id0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && ld2Var.c5 && ld2Var.d5) {
            try {
                ld2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = ld2Var.O0 && (ld2Var.c5 || ld2Var.e5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = ld2Var.S4;
        ArrayList arrayList8 = new ArrayList();
        if (arrayList5.isEmpty()) {
            arrayList = arrayList7;
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList(arrayList5);
            int size = arrayList5.size();
            int i25 = 0;
            while (i25 < size) {
                Object obj5 = arrayList5.get(i25);
                i25++;
                kd2 kd2Var3 = (kd2) obj5;
                kd2Var3.b();
                ld2 ld2Var2 = kd2Var3.E;
                om.release(ld2Var2, kd2Var3.r);
                kd2Var3.r = null;
                om.release(ld2Var2, kd2Var3.B);
                kd2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = ld2Var.O0 && (ld2Var.Z4 || ld2Var.a5 || ld2Var.b5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i26 = 0; i26 < size2; i26++) {
                    kd2 kd2Var4 = (kd2) arrayList2.get(i26);
                    int i27 = kd2Var4.f;
                    kd2Var4.d = (int) Math.ceil(((kd2Var4.d - i27) * this.r) + i27);
                    float f7 = kd2Var4.h;
                    kd2Var4.g = ((kd2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            ld2Var.c5 = false;
            ld2Var.g5 = -1;
            cda B = cda.B(i20);
            s87 s87Var3 = ld2Var.T5;
            bArr = s87Var3 == null ? null : (byte[]) B.w.get("poll_" + s87Var3.D1());
        }
        int i28 = s87Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = ld2Var.o2;
        int height = i28 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i29 = 100;
        if (z2) {
            ld2Var.w1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) n1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    rm8 rm8Var2 = new rm8(i20, ld2Var, ld2Var.gc, false);
                    this.m = rm8Var2;
                    rm8Var2.b.s0(ld2Var.T0);
                }
                int M5 = ((ld2Var.e7 - ol.M(13.0f)) - ol.M(2.0f)) - ol.M(2.0f);
                fa9Var = fa9Var3;
                i2 = min;
                arrayList3 = arrayList2;
                obj3 = om.class;
                obj4 = px3.class;
                this.m.o(s87Var2, tL_messageMediaPoll3.attached_media, s87Var, M5, nm8.c(-2, s87Var2.k), !z);
                rm8 rm8Var3 = this.m;
                if (rm8Var3.T) {
                    this.o = M5;
                    int f8 = rm8Var3.f(M5);
                    this.p = f8;
                    int M6 = ol.M(4.0f) + ol.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (ld2Var.O0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                fa9Var = fa9Var3;
                i2 = min;
                obj3 = om.class;
                obj4 = px3.class;
            }
            yyb.b(tL_messageMediaPoll3.poll, xgc.h(i20).e());
            TLRPC.Poll poll4 = tL_messageMediaPoll3.poll;
            ArrayList<TLRPC.PollAnswer> arrayList9 = poll4.shuffled_answers;
            if (arrayList9 == null) {
                arrayList9 = poll4.answers;
            }
            ArrayList<TLRPC.PollAnswer> arrayList10 = arrayList9;
            int size3 = poll4.answers.size();
            int i30 = 0;
            while (true) {
                if (i30 >= size3) {
                    break;
                }
                if (tL_messageMediaPoll3.poll.answers.get(i30).media != null) {
                    this.u = true;
                    break;
                }
                i30++;
            }
            int size4 = arrayList10.size();
            byte[] bArr3 = bArr;
            int i31 = 0;
            int i32 = 0;
            boolean z28 = false;
            int i33 = 0;
            while (i31 < size4) {
                TLRPC.PollAnswer pollAnswer2 = arrayList10.get(i31);
                int i34 = size4;
                s87 s87Var4 = ld2Var.T5;
                int i35 = i31;
                if (!s87Var4.L2 || (message = s87Var4.k) == null || (vacVar = message.translatedPoll) == null) {
                    i9 = i32;
                } else {
                    ArrayList arrayList11 = vacVar.b;
                    int size5 = arrayList11.size();
                    i9 = i32;
                    int i36 = 0;
                    while (i36 < size5) {
                        Object obj6 = arrayList11.get(i36);
                        i36++;
                        ArrayList arrayList12 = arrayList11;
                        TLRPC.PollAnswer pollAnswer3 = (TLRPC.PollAnswer) obj6;
                        int i37 = size5;
                        if (Arrays.equals(pollAnswer3.option, pollAnswer2.option)) {
                            pollAnswer = pollAnswer3;
                            z11 = true;
                            break;
                        } else {
                            size5 = i37;
                            arrayList11 = arrayList12;
                        }
                    }
                }
                pollAnswer = pollAnswer2;
                z11 = false;
                int i38 = i33;
                CharSequence n = sx3.n(new SpannableStringBuilder(pollAnswer.text.text), wtb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i38);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable C5 = s87.C5(n, arrayList13, wtb.P2.getFontMetricsInt(), true, 1.2f, i38);
                    z12 = z11;
                    bArr2 = bArr3;
                    i10 = 0;
                    s87.a(C5, pollAnswer.text.entities, ld2Var.T5.O3(), false, false);
                    charSequence4 = C5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                    bArr2 = bArr3;
                    i10 = 0;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    i11 = ((om[]) spannable.getSpans(i10, charSequence5.length(), obj3)).length + ((px3[]) spannable.getSpans(i10, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    i11 = 0;
                }
                i33 = i38 + i11;
                if (arrayList != null) {
                    for (int i39 = 0; i39 < arrayList.size(); i39++) {
                        TLRPC.PollAnswer pollAnswer4 = ((kd2) arrayList.get(i39)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((kd2) arrayList.get(i39)).s.option, pollAnswer.option))) {
                            kd2Var2 = (kd2) arrayList.get(i39);
                            break;
                        }
                    }
                }
                kd2Var2 = null;
                kd2 kd2Var5 = new kd2(ld2Var);
                if (kd2Var2 != null) {
                    kd2Var5.v = kd2Var2.v;
                    kd2Var5.w = kd2Var2.w;
                    kd2Var5.x = kd2Var2.x;
                    kd2Var2.x = null;
                } else {
                    int a2 = ld2Var.a2(wtb.i6);
                    kd2Var5.v = a2;
                    kd2Var5.w = wtb.Y(a2, 0, 0);
                }
                if (kd2Var5.x == null) {
                    kd2Var5.x = new pm8(i20, ld2Var);
                }
                String c = nm8.c(pollAnswer.unshuffled_index, s87Var2.k);
                pm8 pm8Var = kd2Var5.x;
                pm8Var.f = this.u;
                kd2 kd2Var6 = kd2Var2;
                TLRPC.PollAnswer pollAnswer5 = pollAnswer;
                byte[] bArr4 = bArr2;
                ArrayList arrayList14 = arrayList;
                ArrayList<TLRPC.PollAnswer> arrayList15 = arrayList10;
                int i40 = i9;
                Object obj7 = obj3;
                int i41 = height;
                int i42 = i20;
                boolean z29 = z12;
                Object obj8 = obj4;
                s87Var2 = s87Var;
                pm8Var.g(s87Var2, pollAnswer.media, s87Var, c, !z);
                if (ld2Var.O0) {
                    kd2Var5.a();
                }
                kd2Var5.w.setCallback(ld2Var);
                kd2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, wtb.P2, i2 - ol.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                kd2Var5.p = staticLayout5;
                kd2Var5.o = false;
                kd2Var5.r = om.update(0, (View) ld2Var, false, kd2Var5.r, staticLayout5);
                kd2Var5.b = ol.M(52.0f) + i41;
                kd2Var5.c = kd2Var5.p.getHeight();
                kd2Var5.u = z29;
                if (kd2Var6 != null && kd2Var6.u != z29) {
                    StaticLayout staticLayout6 = kd2Var6.p;
                    kd2Var5.A = staticLayout6;
                    kd2Var5.B = om.update(0, (View) ld2Var, false, kd2Var5.B, staticLayout6);
                    kd2Var5.C = kd2Var6.b;
                    kd2Var5.D = kd2Var6.c;
                }
                arrayList5.add(kd2Var5);
                arrayList8.add(kd2Var5);
                int w = cn9.w(26.66f, kd2Var5.c, i41);
                int lineCount2 = kd2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? kd2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && kd2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - ol.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i43 = 0;
                    while (i43 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i43);
                        int i44 = w;
                        int i45 = size6;
                        if (Arrays.equals(kd2Var5.s.option, pollAnswerVoters.option)) {
                            pm8 pm8Var2 = kd2Var5.x;
                            if (pm8Var2 != null) {
                                boolean z31 = !ld2Var.m6 && (ld2Var.Z4 || ld2Var.b5 || ld2Var.a5 || (this.x && (!this.v || this.w)));
                                pm8Var2.E.a(z31, (kd2Var6 == null || z) ? false : true);
                                pm8 pm8Var3 = kd2Var5.x;
                                int i46 = pollAnswerVoters.voters;
                                if (kd2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                pm8Var3.j(i46, z16);
                                kd2Var5.x.i(pollAnswerVoters.recent_voters, (kd2Var6 == null || z) ? false : true);
                                float e = kd2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) ol.M(10.0f)) > e;
                                kd2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i14 = i44;
                                } else {
                                    kd2Var5.c = ol.M(22.0f) + kd2Var5.c;
                                    i14 = ol.M(22.0f) + i44;
                                }
                                z14 = true;
                            } else {
                                i14 = i44;
                                z14 = false;
                            }
                            kd2Var5.i = pollAnswerVoters.chosen;
                            int i47 = pollAnswerVoters.voters;
                            kd2Var5.j = i47;
                            kd2Var5.l = pollAnswerVoters.correct;
                            if ((ld2Var.Z4 || ld2Var.a5 || ld2Var.b5 || (this.x && (!this.v || this.w))) && (i15 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = yze.a(i47 / i15, f3, f4) * 100.0f;
                                i16 = (int) a;
                                kd2Var5.d = i16;
                                kd2Var5.e = a - i16;
                            } else {
                                f3 = f5;
                                kd2Var5.d = 0;
                                kd2Var5.e = f3;
                                i16 = 0;
                            }
                            if (i40 == 0) {
                                i40 = i16;
                            } else if (i16 != 0 && i40 != i16) {
                                z28 = true;
                            }
                            i29 -= i16;
                            i12 = i14;
                            z13 = z14;
                            i32 = i40;
                            if (!z13) {
                                kd2Var5.x.E.a(false, (kd2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i48 = 0;
                                while (i48 < size7) {
                                    arrayList4 = arrayList3;
                                    kd2 kd2Var7 = (kd2) arrayList4.get(i48);
                                    if (Arrays.equals(kd2Var5.s.option, kd2Var7.s.option)) {
                                        kd2Var5.f = kd2Var7.d;
                                        kd2Var5.h = kd2Var7.g;
                                        kd2Var5.k = kd2Var7.i;
                                        break;
                                    }
                                    i48++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = kd2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i13 = i35;
                                        ld2Var.g5 = i13;
                                        ld2Var.c5 = true;
                                        ld2Var.d5 = true;
                                        bArr3 = null;
                                    } else {
                                        i13 = i35;
                                    }
                                    if (ld2Var.Z4 || this.w || !this.v) {
                                        contains = ld2Var.T5.x1.contains(kd2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = ld2Var.i7;
                                        if (contains) {
                                            checkBoxBaseArr[i13].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i13].g(false, false);
                                        }
                                    } else {
                                        ld2Var.i7[i13].g(kd2Var5.i, false);
                                    }
                                    ld2Var.i7[i13].e = 0.85f;
                                    i31 = i13 + 1;
                                    arrayList3 = arrayList4;
                                    f5 = f3;
                                    size4 = i34;
                                    i20 = i42;
                                    obj3 = obj7;
                                    obj4 = obj8;
                                    arrayList = arrayList14;
                                    height = i12;
                                    arrayList10 = arrayList15;
                                    f4 = 1.0f;
                                }
                            }
                            i13 = i35;
                            bArr3 = bArr4;
                            if (ld2Var.Z4) {
                            }
                            contains = ld2Var.T5.x1.contains(kd2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = ld2Var.i7;
                            if (contains) {
                            }
                            ld2Var.i7[i13].e = 0.85f;
                            i31 = i13 + 1;
                            arrayList3 = arrayList4;
                            f5 = f3;
                            size4 = i34;
                            i20 = i42;
                            obj3 = obj7;
                            obj4 = obj8;
                            arrayList = arrayList14;
                            height = i12;
                            arrayList10 = arrayList15;
                            f4 = 1.0f;
                        } else {
                            i43++;
                            w = i44;
                            size6 = i45;
                            f4 = 1.0f;
                        }
                    }
                }
                i12 = w;
                f3 = f5;
                z13 = false;
                i32 = i40;
                if (!z13) {
                }
                if (arrayList3 != null) {
                }
                arrayList4 = arrayList3;
                if (bArr4 != null) {
                }
                i13 = i35;
                bArr3 = bArr4;
                if (ld2Var.Z4) {
                }
                contains = ld2Var.T5.x1.contains(kd2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = ld2Var.i7;
                if (contains) {
                }
                ld2Var.i7[i13].e = 0.85f;
                i31 = i13 + 1;
                arrayList3 = arrayList4;
                f5 = f3;
                size4 = i34;
                i20 = i42;
                obj3 = obj7;
                obj4 = obj8;
                arrayList = arrayList14;
                height = i12;
                arrayList10 = arrayList15;
                f4 = 1.0f;
            }
            int i49 = i20;
            ArrayList arrayList16 = arrayList;
            int i50 = height;
            fd2 fd2Var = ld2Var.ib;
            if (fd2Var == null || !fd2Var.Z() || !tL_messageMediaPoll3.poll.open_answers || ld2Var.a5 || s87Var2.r1 || s87Var2.j3() || tL_messageMediaPoll3.poll.answers.size() >= yg7.s1(i49).l4.S.f()) {
                height = i50;
            } else {
                if (this.l == null) {
                    bm8 bm8Var = new bm8(ld2Var.getContext(), ld2Var.gc);
                    this.l = bm8Var;
                    bm8Var.setCallback(ld2Var);
                    bm8Var.a.setCallback(ld2Var);
                }
                this.s = true;
                fd2 fd2Var2 = ld2Var.ib;
                int P = fd2Var2 != null ? fd2Var2.P(ld2Var) : 0;
                boolean z33 = P > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(ol.M(44.33f), P);
                ld2Var.Q1 = max;
                height = i50 + max;
            }
            int size8 = arrayList16.size();
            int i51 = 0;
            while (i51 < size8) {
                Object obj9 = arrayList16.get(i51);
                i51++;
                kd2 kd2Var8 = (kd2) obj9;
                kd2Var8.b();
                kd2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i29;
        } else {
            Object obj10 = om.class;
            Object obj11 = px3.class;
            fa9Var = fa9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (n1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) n1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i52 = height;
                int i53 = 0;
                int i54 = 0;
                while (i53 < size9) {
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo3.todo.list.get(i53);
                    int i55 = i54;
                    CharSequence n2 = sx3.n(new SpannableStringBuilder(todoItem.title.text), wtb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i55);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable C52 = s87.C5(n2, arrayList18, wtb.P2.getFontMetricsInt(), true, 1.2f, i55);
                        i4 = 0;
                        s87.a(C52, todoItem.title.entities, ld2Var.T5.O3(), false, false);
                        charSequence2 = C52;
                    } else {
                        i4 = 0;
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i5 = size9;
                        i6 = i53;
                        obj = obj10;
                        i7 = ((om[]) spannable2.getSpans(i4, charSequence2.length(), obj)).length + ((px3[]) spannable2.getSpans(i4, charSequence2.length(), obj2)).length;
                    } else {
                        i5 = size9;
                        i6 = i53;
                        obj = obj10;
                        obj2 = obj11;
                        i7 = 0;
                    }
                    i54 = i55 + i7;
                    if (arrayList17 != null) {
                        for (int i56 = 0; i56 < arrayList17.size(); i56++) {
                            kd2Var = (kd2) arrayList17.get(i56);
                            TLRPC.TodoItem todoItem2 = kd2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    kd2Var = null;
                    Boolean E = cda.B(i20).E(s87Var2, todoItem);
                    kd2 kd2Var9 = new kd2(ld2Var);
                    kd2Var9.q = kd2Var != null ? kd2Var.q : null;
                    if (kd2Var != null) {
                        kd2Var9.v = kd2Var.v;
                        Y = kd2Var.w;
                        kd2Var9.w = Y;
                        bool = E;
                    } else {
                        int a22 = ld2Var.a2(wtb.i6);
                        kd2Var9.v = a22;
                        bool = E;
                        Y = wtb.Y(a22, 0, 0);
                        kd2Var9.w = Y;
                    }
                    Y.setCallback(ld2Var);
                    if (kd2Var != null) {
                        kd2Var9.y = kd2Var.y;
                        kd2Var9.z = kd2Var.z;
                        kd2Var.y = null;
                        kd2Var.z = null;
                    }
                    if (kd2Var9.y == null) {
                        kd2Var9.y = new oc0();
                    }
                    if (kd2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(ld2Var);
                        kd2Var9.z = imageReceiver;
                        imageReceiver.q0(ol.M(20.0f));
                    }
                    if (ld2Var.O0) {
                        kd2Var9.a();
                    }
                    kd2Var9.i = false;
                    if (tL_messageMediaToDo3.completions.isEmpty()) {
                        obj10 = obj;
                    } else {
                        ArrayList<TLRPC.TodoCompletion> arrayList19 = tL_messageMediaToDo3.completions;
                        int size10 = arrayList19.size();
                        obj10 = obj;
                        int i57 = 0;
                        while (i57 < size10) {
                            TLRPC.TodoCompletion todoCompletion = arrayList19.get(i57);
                            int i58 = i57 + 1;
                            ArrayList<TLRPC.TodoCompletion> arrayList20 = arrayList19;
                            TLRPC.TodoCompletion todoCompletion2 = todoCompletion;
                            int i59 = size10;
                            if (todoCompletion2.id == todoItem.id) {
                                kd2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject b2 = yg7.s1(i20).b2(uh3.n(todoCompletion2.completed_by));
                                kd2Var9.y.k(b2);
                                kd2Var9.z.U(b2, kd2Var9.y, null);
                                kd2Var9.q = new mqb(uh3.l(b2), 12.0f);
                                break;
                            }
                            i57 = i58;
                            arrayList19 = arrayList20;
                            size10 = i59;
                        }
                    }
                    obj11 = obj2;
                    tL_messageMediaToDo = tL_messageMediaToDo3;
                    if (bool != null) {
                        kd2Var9.i = bool.booleanValue();
                    }
                    if (!kd2Var9.i || s87Var2.q()) {
                        charSequence3 = charSequence2;
                    } else {
                        boolean z34 = charSequence2 instanceof SpannableStringBuilder;
                        CharSequence charSequence7 = charSequence2;
                        if (!z34) {
                            charSequence7 = new SpannableStringBuilder(charSequence2);
                        }
                        ((SpannableStringBuilder) charSequence7).setSpan(new StrikethroughSpan(), 0, charSequence7.length(), 33);
                        charSequence3 = charSequence7;
                    }
                    kd2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, wtb.P2, i2 - ol.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    kd2Var9.p = staticLayout7;
                    kd2Var9.r = om.update(0, (View) ld2Var, false, kd2Var9.r, staticLayout7);
                    kd2Var9.b = ol.M(52.0f) + i52;
                    kd2Var9.c = kd2Var9.p.getHeight();
                    kd2Var9.u = false;
                    if (kd2Var != null && kd2Var.u) {
                        StaticLayout staticLayout8 = kd2Var.p;
                        kd2Var9.A = staticLayout8;
                        kd2Var9.B = om.update(0, (View) ld2Var, false, kd2Var9.B, staticLayout8);
                        kd2Var9.C = kd2Var.b;
                        kd2Var9.D = kd2Var.c;
                    }
                    arrayList5.add(kd2Var9);
                    arrayList8.add(kd2Var9);
                    i52 = cn9.w(26.66f, kd2Var9.c, i52);
                    ld2Var.i7[i6].g(kd2Var9.i, !z);
                    ld2Var.i7[i6].e = 1.0f;
                    i53 = i6 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i5;
                }
                int size11 = arrayList17.size();
                int i60 = 0;
                while (i60 < size11) {
                    Object obj12 = arrayList17.get(i60);
                    i60++;
                    kd2 kd2Var10 = (kd2) obj12;
                    ImageReceiver imageReceiver2 = kd2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.K();
                        kd2Var10.z = null;
                    }
                }
                height = i52;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = ld2Var.e7 - ol.M(76.0f);
        int size12 = arrayList5.size();
        for (int i61 = 0; i61 < size12; i61++) {
            ((kd2) arrayList5.get(i61)).g = Math.max(ol.M(5.0f) / M8, r6.d / 100.0f);
        }
        ld2Var.setMessageObjectInternal(s87Var2);
        this.b = false;
        if (!ld2Var.m6 || ld2Var.u2) {
            this.b = true;
            M = ol.M(13.0f) + height;
        } else {
            M = height - ol.M(10.0f);
        }
        int M9 = ol.M(73.0f);
        int i62 = ld2Var.kb;
        ld2Var.v0 = M9 + i62 + M;
        if (ld2Var.J) {
            ld2Var.kb = i62 - ol.M(1.0f);
        }
        ld2Var.E2 = false;
        if (z9 || z6) {
            int i63 = 0;
            int i64 = 0;
            i8 = 3;
            while (i63 < 3) {
                i64 = Math.max(i64, (int) Math.ceil(wtb.M2.measureText(i63 == 0 ? of6.L0(2131746824) : i63 == 1 ? of6.L0(2131746870) : of6.L0(2131747848))));
                i63++;
            }
            int extraTimeX = ld2Var.getExtraTimeX() + ld2Var.Q9 + (s87Var2.O3() ? ol.M(20.0f) : 0);
            fa9Var.getClass();
            fa9Var2 = fa9Var;
            if (fa9Var2.p && !ld2Var.y2() && extraTimeX >= ((ld2Var.e7 - ol.M(76.0f)) - i64) / 2) {
                ld2Var.v0 = ol.M(18.0f) + ld2Var.v0;
                ld2Var.E2 = true;
            }
        } else {
            fa9Var2 = fa9Var;
            i8 = 3;
        }
        fa9Var2.getClass();
        if (fa9Var2.p) {
            return;
        }
        fa9Var2.o(i2, i8);
        ld2Var.v0 = cn9.w(12.0f, fa9Var2.m, ld2Var.v0);
        int extraTimeX2 = ld2Var.getExtraTimeX() + ld2Var.Q9 + (s87Var2.O3() ? ol.M(20.0f) : 0);
        if (ld2Var.y2() || extraTimeX2 < (ld2Var.e7 - ol.M(24.0f)) - fa9Var2.r) {
            return;
        }
        ld2Var.v0 = ol.M(16.0f) + ld2Var.v0;
        fa9Var2.k -= ol.M(16.0f);
    }

    public final void j(long j) {
        id0 id0Var;
        s87 s87Var;
        ld2 ld2Var = this.a;
        ArrayList arrayList = ld2Var.T4;
        if (ld2Var.c5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = ld2Var.k5 + j;
            ld2Var.k5 = f;
            if (f >= 500.0f) {
                ld2Var.k5 = 500.0f;
                f = 500.0f;
            }
            if (ld2Var.j5) {
                ld2Var.h5 = (ol.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                ld2Var.h5 = 4.0f - ((1.0f - ol.F.getInterpolation(f / 500.0f)) * (ld2Var.i5 ? 360 : ds7.s4));
            }
            if (ld2Var.k5 == 500.0f) {
                boolean z = ld2Var.j5;
                if (z) {
                    this.E += 270.0f;
                    ld2Var.h5 = -266.0f;
                }
                ld2Var.j5 = !z;
                if (ld2Var.i5) {
                    ld2Var.i5 = false;
                }
                ld2Var.k5 = 0.0f;
            }
            ld2Var.invalidate();
        }
        if (!ld2Var.u5 || ((s87Var = ld2Var.T5) != null && s87Var.L0)) {
            float f2 = ld2Var.v5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                ld2Var.v5 = f3;
                if (f3 < 0.0f) {
                    ld2Var.v5 = 0.0f;
                }
                ld2Var.invalidate();
            }
        } else {
            float f4 = ld2Var.v5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                ld2Var.v5 = f5;
                if (f5 > 1.0f) {
                    ld2Var.v5 = 1.0f;
                }
                ld2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = ld2Var.U4 + j;
            ld2Var.U4 = f6;
            if (f6 >= 300.0f) {
                ld2Var.U4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = ol.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                ld2Var.c5 = false;
                if (ld2Var.e5 && ld2Var.f5 && (id0Var = this.I) != null) {
                    id0Var.d(null, false);
                }
                ld2Var.e5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((kd2) arrayList.get(i)).k = false;
                }
            }
            ld2Var.invalidate();
        }
    }
}
