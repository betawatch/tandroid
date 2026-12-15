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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ee2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ud0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final yd2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public s03 j;
    public uq8 k;
    public qp8 l;
    public gq8 m;
    public gq8 n;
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

    public ee2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new wa((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            xd2 xd2Var = (xd2) arrayList.get(i2);
            int i3 = xd2Var.d;
            if (i3 > 0) {
                xd2Var.d = i3 + 1;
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
        bn bnVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        zj9 zj9Var;
        yd2 yd2Var = this.a;
        cd6 cd6Var = yd2Var.x4;
        fe2 fe2Var = yd2Var.Ab;
        if ((this.d instanceof Spannable) && yd2Var.t3 != null && yd2Var.w4 == -1 && !yd2Var.wc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (yd2Var.y4 == 1 || yd2Var.v4 != null))) {
                int x = (int) motionEvent.getX();
                int O1 = (int) yd2Var.O1(motionEvent);
                float f2 = x;
                float f3 = yd2Var.x5;
                if (f2 >= f3) {
                    float f4 = O1;
                    float f5 = yd2Var.y5;
                    if (f4 >= f5) {
                        ya7 ya7Var = yd2Var.t3;
                        if (f2 <= f3 + ya7Var.c && f4 <= f5 + ya7Var.c(fe2Var)) {
                            int i = (int) (f4 - yd2Var.y5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < yd2Var.t3.f.size() && ((xa7) yd2Var.t3.f.get(i3)).r(yd2Var.t3.f, fe2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                xa7 xa7Var = (xa7) yd2Var.t3.f.get(i2);
                                float f6 = yd2Var.x5;
                                if (xa7Var.n()) {
                                    try {
                                        f = yd2Var.t3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        bg4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - xa7Var.r(yd2Var.t3.f, fe2Var));
                                int lineForVertical = xa7Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = xa7Var.n + xa7Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = xa7Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + xa7Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, jic.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bn.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof hic) || hic.h) && !bm.D1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof bn) {
                                                bn bnVar2 = yd2Var.t4;
                                                if (bnVar2 == null || bnVar2 != characterStyle2) {
                                                    yd2Var.k3(1);
                                                    yd2Var.t4 = (bn) characterStyleArr3[0];
                                                    yd2Var.y4 = 1;
                                                }
                                            } else {
                                                gd6 gd6Var = yd2Var.u4;
                                                if (gd6Var == null || gd6Var.i != characterStyle2) {
                                                    cd6Var.l(gd6Var, true);
                                                    float[] fArr = yd2.ge;
                                                    gd6 gd6Var2 = new gd6(characterStyleArr3[0], yd2Var.ic, f7, r, 0);
                                                    yd2Var.u4 = gd6Var2;
                                                    gd6Var2.d(cyb.u0(yd2Var.T5.Q3() ? cyb.xc : cyb.we, yd2Var.ic));
                                                    if (xa7Var.J && (zj9Var = yd2Var.s8) != null) {
                                                        yd2Var.u4.d(cyb.p1(cyb.I.o() ? 0.13f : 0.1f, zj9Var.h()));
                                                    }
                                                    yd2Var.z0 = i2;
                                                    yd2Var.y0 = -1;
                                                    yd2Var.y4 = 1;
                                                    try {
                                                        vc6 b = yd2Var.u4.b();
                                                        int[] Y1 = yd2.Y1(spannable, yd2Var.u4.i);
                                                        int i6 = Y1[0];
                                                        int i7 = xa7Var.n;
                                                        int i8 = i6 - i7;
                                                        Y1[0] = i8;
                                                        Y1[1] = Y1[1] - i7;
                                                        b.d(xa7Var.e, i8, 0.0f);
                                                        xa7Var.e.getSelectionPath(Y1[0], Y1[1], b);
                                                        if (Y1[1] >= xa7Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < yd2Var.t3.f.size()) {
                                                                xa7 xa7Var2 = (xa7) yd2Var.t3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = xa7Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, jic.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        bg4.g(e, z4);
                                                                        cd6Var.a(yd2Var.u4, Integer.valueOf(z4 ? 1 : 0));
                                                                        yd2Var.vc = z4;
                                                                        yd2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = xa7Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                gd6 gd6Var3 = yd2Var.u4;
                                                                if (characterStyle3 != gd6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                vc6 b2 = gd6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(xa7Var2.e, i5, xa7Var2.r(yd2Var.t3.f, fe2Var) - xa7Var.r(yd2Var.t3.f, fe2Var));
                                                                    int i12 = (Y1[z3 ? 1 : 0] + xa7Var.n) - xa7Var2.n;
                                                                    xa7Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < xa7Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    bg4.g(e, z4);
                                                                    cd6Var.a(yd2Var.u4, Integer.valueOf(z4 ? 1 : 0));
                                                                    yd2Var.vc = z4;
                                                                    yd2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (Y1[i5] <= xa7Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                xa7 xa7Var3 = (xa7) yd2Var.t3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = xa7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, jic.class);
                                                                } else {
                                                                    int i16 = xa7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                gd6 gd6Var4 = yd2Var.u4;
                                                                if (characterStyle4 != gd6Var4.i) {
                                                                    break;
                                                                }
                                                                vc6 b3 = gd6Var4.b();
                                                                i13 -= xa7Var3.w;
                                                                int i17 = Y1[0];
                                                                int i18 = xa7Var.n;
                                                                int i19 = xa7Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (Y1[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(xa7Var3.e, i20, i13);
                                                                xa7Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > xa7Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    cd6Var.a(yd2Var.u4, Integer.valueOf(z4 ? 1 : 0));
                                                    yd2Var.vc = z4;
                                                    yd2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            yd2Var.vc = z4;
                                            yd2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof bn) && (bnVar = yd2Var.t4) == characterStyle5) {
                                            if (yd2Var.kb.S1(bnVar)) {
                                                z = true;
                                                try {
                                                    yd2Var.k3(1);
                                                    yd2Var.t4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    bg4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            yd2Var.k3(1);
                                            yd2Var.t4 = null;
                                        } else {
                                            gd6 gd6Var5 = yd2Var.u4;
                                            if (gd6Var5 != null && characterStyle5 == (characterStyle = gd6Var5.i)) {
                                                yd2Var.kb.Q(yd2Var, characterStyle, false);
                                                yd2Var.k3(1);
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
                yd2Var.k3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                yd2Var.v4 = null;
                yd2Var.h3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        yd2 yd2Var = this.a;
        ab7 ab7Var = yd2Var.T5;
        if (ab7Var != null) {
            TLRPC.MessageMedia n1 = ab7.n1(ab7Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (yd2Var.k7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), yd2Var.k7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = yd2Var.k7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = yd2Var.Z4;
                boolean z4 = (z3 || yd2Var.a5 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || yd2Var.a5 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = hi6.M0(2131746819, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = hi6.M0(2131746798, null);
                        b = 83;
                    } else if (!yd2Var.m6 && z6 && ((z3 && (!this.v || this.w)) || (yd2Var.a5 && pollResults.total_voters != 0))) {
                        charSequence = hi6.a0(null, null, 2131746747, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = hi6.a0(null, null, 2131746747, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (ab7Var.M0) {
                    charSequence = bm.I2(hi6.M0(2131746753, null), false, -bm.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = bm.G2(hi6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        uq8 uq8Var = new uq8(yd2Var, yd2Var.ic);
                        this.k = uq8Var;
                        uq8Var.setCallback(yd2Var);
                        uq8Var.a.setCallback(yd2Var);
                        uq8Var.d.setCallback(yd2Var);
                    }
                    yd2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    yd2Var.u2 = true;
                    yd2Var.y2 = b;
                    yd2Var.x0();
                }
                yd2Var.Z(z);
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
        yd2 yd2Var;
        boolean z;
        sd2 sd2Var;
        int i;
        qp8 qp8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        yd2 yd2Var2 = this.a;
        cd6 cd6Var = yd2Var2.x4;
        int[] iArr2 = yd2Var2.N2;
        int[] iArr3 = yd2Var2.L2;
        Drawable[] drawableArr = yd2Var2.J2;
        ArrayList arrayList = yd2Var2.T4;
        ab7 ab7Var = yd2Var2.T5;
        int i6 = 0;
        if (ab7Var.T == 0 && (((!yd2Var2.c5 && !yd2Var2.e5) || ab7Var.E4()) && !arrayList.isEmpty())) {
            ab7 ab7Var2 = yd2Var2.T5;
            if (ab7Var2.D == 17 && ab7Var2.r4()) {
                int x = (int) motionEvent.getX();
                int O1 = (int) yd2Var2.O1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((yd2Var2.l5 == -1 && !yd2Var2.t5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, O1);
                        return false;
                    }
                    if (yd2Var2.w5 != -1) {
                        yd2Var2.playSoundEffect(0);
                        if (yd2Var2.T5 != null && (sd2Var = yd2Var2.kb) != null && yd2Var2.w5 == 0) {
                            sd2Var.E2(yd2Var2);
                        }
                        yd2Var2.w5 = -1;
                        h();
                        return false;
                    }
                    if (yd2Var2.B5) {
                        yd2Var2.playSoundEffect(0);
                        yd2Var2.F0();
                        yd2Var2.B5 = false;
                        h();
                        return false;
                    }
                    if (yd2Var2.t5) {
                        yd2Var2.playSoundEffect(0);
                        yd2Var2.F0();
                        yd2Var2.t5 = false;
                        yd2Var2.w5 = -1;
                        h();
                        return false;
                    }
                    gd6 gd6Var = yd2Var2.u4;
                    if (gd6Var != null) {
                        CharacterStyle characterStyle = gd6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            yd2Var2.kb.Q(yd2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(yd2Var2);
                        }
                        yd2Var2.k3(4);
                        return false;
                    }
                    if (yd2Var2.l5 == -1) {
                        return false;
                    }
                    yd2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        xd2 xd2Var = (xd2) arrayList.get(yd2Var2.l5);
                        ImageReceiver imageReceiver = xd2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = xd2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = xd2Var.s.unshuffled_index;
                        sd2 sd2Var2 = yd2Var2.kb;
                        if (sd2Var2 != null) {
                            sd2Var2.t(yd2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (yd2Var2.T5.r1) {
                        Toast.makeText(yd2Var2.getContext(), hi6.M0(yd2Var2.T5.E4() ? 2131748211 : 2131748209, null), 1).show();
                    } else {
                        xd2 xd2Var2 = (xd2) arrayList.get(yd2Var2.l5);
                        TLRPC.PollAnswer pollAnswer2 = xd2Var2.s;
                        if (yd2Var2.Z4 || yd2Var2.a5) {
                            new ArrayList().add(pollAnswer2);
                            yd2Var2.kb.F0(yd2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                yd2Var = yd2Var2;
                                yd2Var2.kb.t1(yd2Var, arrayList2, xd2Var2.j, bm.M(50.0f) + xd2Var2.a, yd2Var2.mb + xd2Var2.b);
                            } else {
                                TLRPC.Poll poll = yd2Var2.m5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = yd2Var2.l5;
                                    yd2Var2.g5 = i8;
                                    yd2Var2.c5 = true;
                                    yd2Var2.k5 = 0.0f;
                                    yd2Var2.i5 = true;
                                    yd2Var2.h5 = 360.0f;
                                    yd2Var2.j5 = false;
                                    if (xd2Var2.t != null) {
                                        yd2Var2.U3(i8, true);
                                    } else {
                                        yd2Var2.d5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        yd2Var = yd2Var2;
                                        yd2Var2.kb.t1(yd2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = yd2Var2.T5.x1.contains(pollAnswer2);
                                    ab7 ab7Var3 = yd2Var2.T5;
                                    if (contains) {
                                        ab7Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        yd2Var2.k7[yd2Var2.l5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        ab7Var3.x1.add(pollAnswer2);
                                        yd2Var2.k7[yd2Var2.l5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            yd2Var2 = yd2Var;
                        }
                    }
                    yd2Var2.l5 = -1;
                    yd2Var2.invalidate();
                    return false;
                }
                yd2Var2.l5 = -1;
                yd2Var2.t5 = false;
                yd2Var2.w5 = -1;
                yd2Var2.B5 = false;
                yd2Var2.k3(4);
                int i9 = yd2Var2.z5;
                if (i9 != -1 && yd2Var2.A5 != -1 && Math.abs(x - i9) < bm.M(20.0f) && Math.abs(O1 - yd2Var2.A5) < bm.M(20.0f)) {
                    yd2Var2.B5 = true;
                    h();
                    yd2Var2.invalidate();
                    return true;
                }
                if (yd2Var2.u5 && (i4 = yd2Var2.r5) != -1 && x >= i4 && x <= bm.M(40.0f) + i4 && O1 >= (i5 = yd2Var2.s5) && O1 <= bm.M(40.0f) + i5) {
                    yd2Var2.t5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(yd2Var2.r5 - bm.M(8.0f), yd2Var2.s5 - bm.M(8.0f), bm.M(32.0f) + yd2Var2.r5, bm.M(32.0f) + yd2Var2.s5);
                        drawableArr[0].setHotspot(x, O1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    yd2Var2.invalidate();
                    return true;
                }
                if (yd2Var2.T5.M0) {
                    h();
                    yd2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    xd2 xd2Var3 = (xd2) arrayList.get(i10);
                    int M = (xd2Var3.b + yd2Var2.mb) - bm.M(13.0f);
                    StaticLayout staticLayout = xd2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = xd2Var3.m;
                        if (f >= f2) {
                            float f3 = O1;
                            float f4 = xd2Var3.n;
                            if (f3 >= f4 && !yd2Var2.T5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = O1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= xd2Var3.p.getHeight()) {
                                    int lineForVertical = xd2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = xd2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = xd2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + xd2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) xd2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof hic) || hic.h) && !bm.D1())) {
                                            gd6 gd6Var2 = yd2Var2.u4;
                                            if (gd6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    bg4.g(e, z2);
                                                    i3 = xd2Var3.a;
                                                    if (x >= i3) {
                                                        if (O1 > bm.M(26.0f) + M + xd2Var3.c) {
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
                                                    bg4.g(e, z2);
                                                    i3 = xd2Var3.a;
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
                                            cd6Var.l(gd6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            yxb yxbVar = yd2Var2.ic;
                                            float[] fArr = yd2.ge;
                                            gd6 gd6Var3 = new gd6(clickableSpan, yxbVar, f, f3, 0);
                                            yd2Var2.u4 = gd6Var3;
                                            gd6Var3.d(cyb.u0(yd2Var2.T5.Q3() ? cyb.xc : cyb.we, yd2Var2.ic));
                                            yd2Var2.y0 = i10;
                                            yd2Var2.y4 = 4;
                                            yd2Var2.v();
                                            try {
                                                vc6 b = yd2Var2.u4.b();
                                                int[] Y1 = yd2.Y1(spannable, yd2Var2.u4.i);
                                                b.d(xd2Var3.p, Y1[i], 0.0f);
                                                xd2Var3.p.getSelectionPath(Y1[i], Y1[1], b);
                                            } catch (Exception e4) {
                                                bg4.g(e4, true);
                                            }
                                            cd6Var.a(yd2Var2.u4, 4);
                                            try {
                                                yd2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                bg4.g(e, z2);
                                                i3 = xd2Var3.a;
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
                    i3 = xd2Var3.a;
                    if (x >= i3 && x <= (i3 + yd2Var2.g7) - bm.M(31.0f) && O1 >= M) {
                        if (O1 > bm.M(26.0f) + M + xd2Var3.c) {
                            yd2Var2.l5 = i10;
                            eq8 eq8Var = xd2Var3.x;
                            boolean z5 = (eq8Var == null || !eq8Var.h || x <= (xd2Var3.a + yd2Var2.g7) - bm.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                xd2Var3.w.setHotspot(x, O1);
                                xd2Var3.w.setState(iArr2);
                                yd2Var2.invalidate();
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
                if (!z4 && this.s && (qp8Var = this.l) != null) {
                    wv9 wv9Var = qp8Var.a;
                    if (qp8Var.getBounds().contains(x, O1)) {
                        wv9Var.setHotspot(x, O1);
                        wv9Var.setState(qp8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    yd2Var2.w5 = i2;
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
        gq8 gq8Var;
        gq8 gq8Var2;
        yd2 yd2Var = this.a;
        ab7 ab7Var = yd2Var.T5;
        if (ab7Var != null && ab7Var.D == 17 && !ab7Var.p4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int O1 = (int) yd2Var.O1(motionEvent);
            gq8 gq8Var3 = this.m;
            if (gq8Var3 != null) {
                if (gq8Var3.Y && gq8Var3.a.f && gq8Var3.L.e(x - gq8Var3.M, O1 - gq8Var3.N, action)) {
                    if (action == 0) {
                        yd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
                gq8 gq8Var4 = this.m;
                if ((gq8Var4.Y || gq8Var4.X) && gq8Var4.k(x, O1, action)) {
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
            }
            if (yd2Var.T5.L0 && (gq8Var2 = this.n) != null) {
                if (gq8Var2.Y && gq8Var2.a.f && gq8Var2.L.e(x - gq8Var2.M, O1 - gq8Var2.N, action)) {
                    if (action == 0) {
                        yd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
                gq8 gq8Var5 = this.n;
                if ((gq8Var5.Y || gq8Var5.X) && gq8Var5.k(x, O1, action)) {
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                gq8 gq8Var6 = this.m;
                if (gq8Var6 != null && gq8Var6.T && gq8Var6.getBounds().contains(x, O1)) {
                    this.G = (byte) -2;
                    yd2Var.invalidate();
                    return true;
                }
                if (yd2Var.T5.L0 && (gq8Var = this.n) != null && gq8Var.T && gq8Var.getBounds().contains(x, O1)) {
                    this.G = (byte) -3;
                    yd2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                yd2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    gq8 gq8Var7 = this.m;
                    ImageReceiver imageReceiver = gq8Var7.b;
                    TLRPC.MessageMedia messageMedia = gq8Var7.U;
                    sd2 sd2Var = yd2Var.kb;
                    if (sd2Var != null) {
                        sd2Var.t(yd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    gq8 gq8Var8 = this.n;
                    ImageReceiver imageReceiver2 = gq8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = gq8Var8.U;
                    sd2 sd2Var2 = yd2Var.kb;
                    if (sd2Var2 != null) {
                        sd2Var2.t(yd2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                yd2Var.invalidate();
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
        yd2 yd2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = yd2Var.k7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = yd2Var.k7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new ud0(yd2Var.d6, yd2Var, bm.M(16.0f), bm.M(7.0f), bm.O(1.0f));
                return;
            }
            return;
        }
        yd2Var.k7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = yd2Var.k7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, yd2Var.ic, yd2Var);
            yd2Var.k7[i3].k(false);
            yd2Var.k7[i3].j(true);
            yd2Var.k7[i3].d(9);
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
        yd2 yd2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f4;
        fe2 fe2Var;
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
        z97 z97Var;
        uq8 uq8Var;
        io ioVar;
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
        eq8 eq8Var;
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
        yd2 yd2Var2 = this.a;
        ArrayList arrayList3 = yd2Var2.T4;
        int[] iArr2 = yd2Var2.L2;
        Drawable[] drawableArr2 = yd2Var2.J2;
        RectF rectF3 = yd2Var2.f4;
        fe2 fe2Var2 = yd2Var2.Ab;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (yd2Var2.T5.Q3()) {
            a2 = yd2Var2.a2(cyb.Qc);
            a22 = yd2Var2.a2(yd2Var2.A2() ? cyb.Yb : cyb.dc);
            a23 = yd2Var2.a2(cyb.Sc);
        } else {
            a2 = yd2Var2.a2(cyb.Pc);
            a22 = yd2Var2.a2(yd2Var2.A2() ? cyb.Zd : cyb.Yd);
            a23 = yd2Var2.a2(cyb.Rc);
        }
        cyb.I2.setColor(a2);
        TextPaint textPaint = cyb.J2;
        textPaint.linkColor = a23;
        textPaint.setColor(a2);
        cyb.G2.setColor(a2);
        cyb.N2.setColor(a22);
        cyb.z2.setColor(a22);
        cyb.C2.setColor(a22);
        canvas4.save();
        int i37 = yd2Var2.T5.L0 ? this.g : 0;
        if (fe2Var2.i3) {
            float f18 = i37;
            f = bm.U1(fe2Var2.h3 ? this.g : 0.0f, f18, fe2Var2.L1);
            float f19 = f - f18;
            canvas4.translate(0.0f, f19);
            f2 = f19;
        } else {
            f = i37;
            f2 = 0.0f;
        }
        float f20 = f2;
        if (fe2Var2.G2) {
            int i38 = yd2Var2.mb;
            i = a2;
            i2 = a22;
            f3 = 0.0f;
            canvas4.translate(0.0f, bm.X1(fe2Var2.L1, fe2Var2.H2, i38) + (-i38));
        } else {
            i = a2;
            i2 = a22;
            if (fe2Var2.u2) {
                float f21 = yd2Var2.mb;
                float f22 = fe2Var2.L1;
                float z = io4.z(1.0f, f22, fe2Var2.v2, f21 * f22);
                if (yd2Var2.T5.r5()) {
                    z -= yd2Var2.mb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, z);
            } else {
                f3 = 0.0f;
            }
        }
        if (fe2Var2.x0) {
            canvas4.translate(f3, fe2Var2.k0);
        }
        if (yd2Var2.T5.Q3()) {
            M = bm.M(11.0f) + (yd2Var2.i7 - yd2Var2.g7);
        } else {
            M = yd2Var2.d7 ? bm.M(91.0f) : yd2Var2.d3() ? bm.M(68.0f) : bm.M(20.0f);
        }
        boolean z2 = fe2Var2.x0;
        if (z2) {
            M += fe2Var2.h0;
        }
        float f23 = M;
        float f24 = yd2Var2.g7;
        if (z2) {
            f24 += fe2Var2.i0 - fe2Var2.h0;
        }
        float f25 = f24;
        int M3 = (int) (f23 - bm.M(9.0f));
        float f26 = f23 + f25;
        int M4 = (int) (f26 - bm.M(22.0f));
        if (f > bm.M(8.0f)) {
            if (yd2Var2.s8 == null) {
                yd2Var2.s8 = new zj9(yd2Var2);
            }
            RectF rectF4 = bm.P;
            rectF4.set(0.0f, bm.M(5.0f), f25 - bm.M(33.0f), f - bm.M(3.0f));
            rectF4.offset(f23 + bm.M(1.0f), ((((bm.M(10.0f) + yd2Var2.mb) + this.q) + yd2Var2.x3) + i37) - f);
            yd2Var2.s8.a(yd2Var2.T5, yd2Var2.Ba, yd2Var2.Ca, yd2Var2.ic, 3);
            int i39 = a23;
            i5 = i37;
            int i40 = i2;
            iArr = iArr2;
            drawableArr = drawableArr2;
            i4 = M4;
            j = j4;
            int i41 = i;
            yd2Var2.s8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
            canvas4 = canvas;
            yd2Var2.s8.f(canvas4, rectF4, 1.0f);
            if (yd2Var2.t3 != null) {
                int color = cyb.U2.getColor();
                cyb.U2.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                gq8 gq8Var = this.n;
                if (gq8Var != null && gq8Var.T) {
                    int M5 = bm.M(10.0f) + ((int) rectF4.left);
                    int M6 = (((int) (rectF4.top + (this.g - bm.M(8.0f)))) - this.f) - bm.M(8.0f);
                    this.n.setBounds(M5, M6, this.e + M5, this.f + M6);
                    this.n.b(yd2Var2.T5.P3());
                    gq8 gq8Var2 = this.n;
                    yd2Var2.a2(yd2Var2.T5.P3() ? cyb.yc : cyb.Te);
                    tub tubVar = gq8Var2.r;
                    if (tubVar != null) {
                        tubVar.m(i41);
                    }
                    tub tubVar2 = gq8Var2.s;
                    if (tubVar2 != null) {
                        tubVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = cyb.S2.getColor();
                    cyb.S2.setColor(yd2Var2.s8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + bm.M(10.0f), rectF4.top + bm.M(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    cyb.S2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != yd2Var2.s8.h()) {
                            this.i = yd2Var2.s8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        yd2Var2.z5 = ((int) rectF4.right) - bm.M(16.33f);
                        yd2Var2.A5 = bm.M(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, yd2Var2.z5, yd2Var2.A5);
                        int A = ds1.A(2, yd2Var2.z5, this.h);
                        int z3 = ds1.z(2, yd2Var2.A5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(A, z3, drawable.getIntrinsicWidth() + A, this.h.getIntrinsicHeight() + z3);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                cyb.V2.setColor(cyb.U2.getColor());
                cyb.V2.linkColor = i39;
                float M7 = rectF4.left + bm.M(10.0f);
                yd2Var2.x5 = M7;
                float M8 = rectF4.top + bm.M(25.0f);
                yd2Var2.y5 = M8;
                ya7 ya7Var = yd2Var2.t3;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                fe2Var = fe2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                yd2Var2.e1(M7, M8, canvas, ya7Var.f, ya7Var.e, true, 1.0f, true, false, false, true);
                float M9 = rectF4.left + bm.M(10.0f);
                float M10 = rectF4.top + bm.M(25.0f);
                ya7 ya7Var2 = yd2Var2.t3;
                yd2Var2.H0(M9, M10, canvas, ya7Var2.f, yd2Var2.Wa, true, 1.0f, ya7Var2.e, true);
                yd2Var = yd2Var2;
                canvas4 = canvas;
                canvas4.restore();
                cyb.U2.setColor(color);
            } else {
                f4 = 1.0f;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                fe2Var = fe2Var2;
                i = i41;
                arrayList = arrayList3;
                yd2Var = yd2Var2;
            }
        } else {
            i3 = M3;
            i4 = M4;
            j = j4;
            i5 = i37;
            yd2Var = yd2Var2;
            drawableArr = drawableArr2;
            rectF = rectF3;
            i6 = i2;
            f4 = 1.0f;
            fe2Var = fe2Var2;
            arrayList = arrayList3;
            iArr = iArr2;
        }
        if (yd2Var.o2 != null) {
            canvas4.save();
            canvas4.translate(f23 + yd2Var.getExtraTextX(), bm.M(15.0f) + yd2Var.mb + this.q + yd2Var.x3 + i5);
            int alpha = cyb.I2.getAlpha();
            if (fe2Var.l3 != null) {
                cyb.I2.setAlpha((int) (fe2Var.L1 * alpha));
            }
            yd2Var.o2.draw(canvas4);
            StaticLayout staticLayout2 = yd2Var.o2;
            bn.drawAnimatedEmojis(canvas4, staticLayout2, yd2Var.Va, 0.0f, null, 0.0f, 0.0f, 0.0f, fe2Var.l3 != null ? fe2Var.L1 : f4, yd2Var.K1(1, staticLayout2.getPaint().getColor()));
            if (fe2Var.l3 != null) {
                cyb.I2.setAlpha(alpha);
            }
            int height = yd2Var.o2.getHeight();
            if (fe2Var.l3 != null) {
                cyb.I2.setAlpha((int) ((f4 - fe2Var.L1) * alpha));
                fe2Var.l3.draw(canvas4);
                cyb.I2.setAlpha(alpha);
                StaticLayout staticLayout3 = fe2Var.l3;
                bn.drawAnimatedEmojis(canvas4, staticLayout3, fe2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - fe2Var.L1, yd2Var.K1(1, staticLayout3.getPaint().getColor()));
                i7 = bm.X1(fe2Var.L1, fe2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        gq8 gq8Var3 = this.m;
        if (gq8Var3 == null || !gq8Var3.T) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int M11 = (bm.M(yd2Var.mb > 0 ? 11.0f : 5.0f) + yd2Var.mb) - ((int) f20);
            f5 = f23;
            int M12 = bm.M(2.0f) + (((int) f5) - bm.M(9.0f));
            this.m.setBounds(M12, M11, this.o + M12, this.p + M11);
            this.m.b(yd2Var.T5.P3());
            gq8 gq8Var4 = this.m;
            yd2Var.a2(yd2Var.T5.P3() ? cyb.yc : cyb.Te);
            tub tubVar3 = gq8Var4.r;
            i9 = i;
            if (tubVar3 != null) {
                tubVar3.m(i9);
            }
            tub tubVar4 = gq8Var4.s;
            i8 = i6;
            if (tubVar4 != null) {
                tubVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int M13 = bm.M(20.0f) + i7 + yd2Var.mb + this.q + yd2Var.x3 + i5;
        if (yd2Var.h3 != null) {
            canvas4.save();
            canvas4.translate(yd2Var.j3 + f5 + yd2Var.getExtraTextX(), M13);
            yd2Var.h3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia o1 = ab7.o1(yd2Var.T5.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) o1;
                if (!tL_messageMediaPoll.poll.quiz || (!(yd2Var.Z4 || yd2Var.a5 || yd2Var.b5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    yd2Var.r5 = -1;
                } else {
                    Drawable b2 = yd2Var.b2(yd2Var.T5.Q3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (yd2Var.c5) {
                        b2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        b2.setAlpha(rv7.d4);
                    }
                    yd2Var.r5 = (int) (((f26 - bm.M(23.0f)) - b2.getIntrinsicWidth()) - bm.M(8.0f));
                    yd2Var.s5 = M13 - bm.M(6.0f);
                    int x = ds1.x(2, yd2Var.r5, b2);
                    f7 = 0.3f;
                    int m = ds1.m(2, yd2Var.s5, b2);
                    i10 = 2;
                    if (yd2Var.u5) {
                        float f27 = yd2Var.v5;
                        if (f27 < f4) {
                            f6 = 2.0f;
                            f17 = to.a.getInterpolation(f27);
                            int intrinsicWidth = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                            int intrinsicHeight = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                            b2.setBounds(x - intrinsicWidth, m - intrinsicHeight, x + intrinsicWidth, m + intrinsicHeight);
                            b2.draw(canvas4);
                        }
                    }
                    f6 = 2.0f;
                    f17 = yd2Var.v5;
                    int intrinsicWidth2 = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                    b2.setBounds(x - intrinsicWidth2, m - intrinsicHeight2, x + intrinsicWidth2, m + intrinsicHeight2);
                    b2.draw(canvas4);
                }
            } else {
                f6 = 2.0f;
                f7 = 0.3f;
                i10 = 2;
                yd2Var.r5 = -1;
            }
            if (this.I == null || yd2Var.m6) {
                r12 = 0;
            } else {
                r12 = 0;
                int ceil = (int) Math.ceil(yd2Var.h3.getLineLeft(0));
                int i42 = yd2Var.j3;
                if (i42 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(yd2Var.h3.getLineWidth(0))) + f5 + bm.M(7.0f) + yd2Var.getExtraTextX();
                } else {
                    if (i42 != 0) {
                        M2 = (i42 + f5) - bm.M(23.0f);
                        extraTextX = yd2Var.getExtraTextX();
                    } else {
                        M2 = (ceil + f5) - bm.M(23.0f);
                        extraTextX = yd2Var.getExtraTextX();
                    }
                    f16 = M2 - extraTextX;
                }
                if (yd2Var.f5 && this.C) {
                    ud0 ud0Var = this.I;
                    boolean z4 = yd2Var.e5;
                    float f28 = this.r;
                    if (z4) {
                        f28 = (f4 - f28) / f7;
                    }
                    ud0Var.setAlpha((int) (m4f.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(rv7.d4);
                }
                this.I.setBounds((int) f16, M13 - bm.M(1.0f), (int) (this.I.c.d.f.a + f16), bm.M(16.0f) + (M13 - bm.M(1.0f)));
                ud0 ud0Var2 = this.I;
                Paint paint = yd2Var.Q6.c;
                ud0Var2.c(canvas4);
            }
        } else {
            f6 = 2.0f;
            r12 = 0;
            f7 = 0.3f;
            i10 = 2;
        }
        if (((yd2Var.a5 || yd2Var.Z4 || yd2Var.b5) && !yd2Var.c5) || (poll2 = yd2Var.m5) == null || !poll2.quiz || poll2.close_period == 0 || !yd2Var.m6) {
            i11 = i9;
            i12 = i8;
            f8 = 13.0f;
            i13 = -1;
            j2 = j;
        } else {
            i12 = i8;
            long max = Math.max(0L, (yd2Var.m5.close_date * 1000) - ConnectionsManager.getInstance(yd2Var.d6).getCurrentTimeMillis());
            i11 = i9;
            if (this.z != null) {
                f15 = 1000.0f;
            } else {
                f15 = 1000.0f;
            }
            this.z = bm.i0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(cyb.N2.measureText(r6));
            this.y = max;
            if (max <= 0 && !yd2Var.a5) {
                if (yd2Var.T5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    yd2Var.T5.w0 = 0L;
                }
                yd2Var.kb.s2();
            }
            int M14 = (yd2Var.Q6.getBounds().right - this.A) - bm.M(yd2Var.T5.Q3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                cyb.N2.setColor(yd2Var.a2(yd2Var.T5.Q3() ? cyb.ba : cyb.aa));
            }
            if (this.B) {
                cyb.N2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, M14, bm.M(11.0f) + M13, cyb.N2);
            cyb.X1.setColor(cyb.N2.getColor());
            int v = ps9.v(13.0f, this.A, M14);
            int M15 = bm.M(5.1f);
            int M16 = bm.M(6.0f) + M13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(v - M15, M16 - M15, v + M15, M15 + M16);
                float min = (max / (Math.min(60, yd2Var.m5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, cyb.X1);
                yd2Var.p5.a(min, yd2Var.c5 ? 1.0f - this.r : 1.0f, canvas, cyb.X1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(v, M16, M15, cyb.X1);
            }
            if (max > 60000 || this.H != 0.0f) {
                cyb.X1.setAlpha((int) (this.H * 255.0f));
                float f30 = v;
                canvas4.drawLine(f30 - (bm.M(2.1f) * this.H), M16 - bm.M(7.5f), (bm.M(2.1f) * this.H) + f30, M16 - bm.M(7.5f), cyb.X1);
                float f31 = M16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (bm.M(3.0f) * this.H), f30, f31, cyb.X1);
                if (max <= 60000) {
                    j2 = j;
                    float f32 = this.H - (j2 / 180.0f);
                    this.H = f32;
                    if (f32 < 0.0f) {
                        this.H = 0.0f;
                    }
                    yd2Var.invalidate();
                }
            }
            j2 = j;
            yd2Var.invalidate();
        }
        if (drawableArr[r12] != null && ((i36 = iArr[r12]) == 1 || i36 == 3)) {
            if (i36 == 3) {
                canvas4.save();
                float f33 = yd2Var.v5;
                canvas4.scale(f33, f33, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
                canvas4.restore();
            }
        }
        boolean E4 = yd2Var.T5.E4();
        TLRPC.Poll poll3 = yd2Var.m5;
        boolean z5 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z6 = (E4 && yd2Var.T5.q()) ? true : r12;
        boolean z7 = (yd2Var.Z4 && !this.w && this.v) ? true : r12;
        if (!this.C || z7) {
            f9 = 255.0f;
        } else {
            boolean z8 = yd2Var.e5;
            float f34 = this.r;
            if (z8) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i43 = (int) f9;
        int max2 = Math.max(yd2Var.V4, (int) r12);
        while (true) {
            int i44 = yd2Var.W4;
            if (i44 == i13) {
                i44 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i44, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            xd2 xd2Var = (xd2) arrayList4.get(max2);
            xd2Var.a = (int) f5;
            int i45 = xd2Var.b;
            int i46 = xd2Var.c;
            if (xd2Var.A != null) {
                i45 = bm.X1(fe2Var.L1, xd2Var.C, i45);
                i46 = bm.X1(fe2Var.L1, xd2Var.D, i46);
            }
            int i47 = i46;
            TLRPC.TodoItem todoItem = xd2Var.t;
            if ((todoItem == null || todoItem.id != yd2Var.f6) && (((bArr = yd2Var.h6) == null || Arrays.equals(xd2Var.s.option, bArr)) && ((pollAnswer = xd2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, yd2Var.g6)))) {
                canvas4.save();
                int i48 = i12;
                int p1 = cyb.p1(0.12f, i48);
                if (xd2Var.v != p1) {
                    wv9 wv9Var = xd2Var.w;
                    xd2Var.v = p1;
                    i18 = i43;
                    cyb.F1(wv9Var, p1, false);
                } else {
                    i18 = i43;
                }
                long j5 = j2;
                xd2Var.w.setBounds((int) (f5 - bm.M(8.0f)), (yd2Var.mb + i45) - bm.M(f8), (int) (f26 - bm.M(23.0f)), bm.M(f8) + yd2Var.mb + i45 + i47);
                xd2Var.w.draw(canvas4);
                canvas4.restore();
                eq8 eq8Var2 = xd2Var.x;
                if (eq8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    eq8Var2.setBounds(i19, (yd2Var.mb + i45) - bm.M(f8), i21, bm.M(f8) + yd2Var.mb + i45 + i47);
                    i20 = i11;
                    xd2Var.x.k(i20);
                    eq8 eq8Var3 = xd2Var.x;
                    Paint paint2 = yd2Var.Q6.c;
                    eq8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                xd2Var.m = bm.M(z6 ? 48.0f : 35.0f) + f5;
                xd2Var.n = yd2Var.mb + i45;
                canvas4.translate(bm.M(z6 ? 48.0f : 35.0f) + f5, i45 + yd2Var.mb);
                if (fe2Var.x0) {
                    canvas4.translate(0.0f, fe2Var.k0);
                }
                int alpha2 = cyb.J2.getAlpha();
                if (xd2Var.A != null) {
                    i22 = alpha2;
                    cyb.J2.setAlpha((int) (alpha2 * fe2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (E4 && z6 && xd2Var.q != null && (checkBoxBase2 = yd2Var.k7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-bm.M(7.66f)) * progress);
                    xd2Var.n = ((-bm.M(7.66f)) * progress) + xd2Var.n;
                }
                if (max2 == yd2Var.y0 && yd2Var.x4.h(canvas4, 4)) {
                    yd2Var.invalidate();
                }
                if (xd2Var.o && (eq8Var = xd2Var.x) != null) {
                    canvas4.translate(-eq8Var.d(bm.M(7.0f)), 0.0f);
                }
                xd2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = xd2Var.p;
                xm xmVar = xd2Var.r;
                if (xd2Var.A != null) {
                    int i49 = i20;
                    f12 = fe2Var.L1;
                    i23 = i49;
                } else {
                    i23 = i20;
                    f12 = 1.0f;
                }
                i24 = max2;
                i25 = i23;
                i26 = i21;
                f13 = f5;
                int i50 = i22;
                j3 = j5;
                arrayList2 = arrayList4;
                i27 = i19;
                i28 = i18;
                bn.drawAnimatedEmojis(canvas, staticLayout4, xmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, yd2Var.K1(1, staticLayout4.getPaint().getColor()));
                if (xd2Var.A != null) {
                    cyb.J2.setAlpha((int) ((1.0f - fe2Var.L1) * i50));
                    xd2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = xd2Var.A;
                    bn.drawAnimatedEmojis(canvas, staticLayout5, xd2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - fe2Var.L1, yd2Var.K1(1, staticLayout5.getPaint().getColor()));
                    cyb.J2.setAlpha(i50);
                }
                canvas.restore();
                if (E4 && z6 && xd2Var.q != null && (checkBoxBase = yd2Var.k7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        tub tubVar5 = xd2Var.q;
                        tubVar5.p = f25 - bm.M(8.0f);
                        tubVar5.c(0.0f, (xd2Var.q.h() / f6) + (xd2Var.p.getHeight() - bm.M(6.0f)), progress2, i48, canvas);
                        i29 = i48;
                        canvas2 = canvas;
                        cyb.J2.setAlpha(i50);
                        if (!E4 || ((!yd2Var.Z4 || (!this.w && this.v)) && !yd2Var.a5 && !yd2Var.b5 && ((!this.x || (this.v && !this.w)) && (!this.C || z7)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = yd2Var.m5;
                            if (poll4 == null || !poll4.quiz) {
                                cyb.Q1.setColor(yd2Var.a2(yd2Var.T5.Q3() ? cyb.kc : cyb.ie));
                            } else {
                                boolean z9 = xd2Var.l;
                                ab7 ab7Var = yd2Var.T5;
                                int i51 = z9 ? ab7Var.Q3() ? cyb.Z9 : cyb.Y9 : ab7Var.Q3() ? cyb.ba : cyb.aa;
                                if (!yd2Var.Q6.m() || cyb.d1(i51)) {
                                    cyb.Q1.setColor(yd2Var.a2(i51));
                                } else {
                                    cyb.Q1.setColor(yd2Var.a2(yd2Var.T5.Q3() ? cyb.kc : cyb.ie));
                                }
                            }
                            if (this.C && !z7) {
                                float f35 = i28;
                                cyb.G2.setAlpha((int) ((cyb.G2.getAlpha() / 255.0f) * f35));
                                cyb.Q1.setAlpha((int) (f35 * (cyb.Q1.getAlpha() / 255.0f)));
                            }
                            boolean z10 = xd2Var.i || xd2Var.k || ((poll = yd2Var.m5) != null && poll.quiz && xd2Var.l && (yd2Var.Z4 || yd2Var.a5 || yd2Var.b5 || (this.x && (!this.v || this.w))));
                            int i52 = xd2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(m4f.b((int) Math.ceil(((xd2Var.d - i52) * this.r) + i52), 0, 100)));
                            float ceil2 = (-bm.M(6.5f)) - ((int) Math.ceil(cyb.G2.measureText(format)));
                            float M17 = bm.M(14.0f);
                            if (!z10 || (staticLayout = xd2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = yd2Var.X4;
                                    canvas2.drawText(format, ceil2, M17 + f14, cyb.G2);
                                    int M18 = yd2Var.g7 - bm.M(76.0f);
                                    float f36 = xd2Var.h;
                                    float f37 = ((xd2Var.g - f36) * this.r) + f36;
                                    if (z7) {
                                        int color3 = cyb.Q1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float M19 = M18 - (this.u ? bm.M(37.33f) : 0);
                                        i35 = i25;
                                        cyb.Q1.setColor(hp2.o(i35, (alpha3 << 4) / rv7.d4));
                                        float f38 = f37 * M19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - bm.M(f6), 0.0f), bm.M(6.0f) + i47, M19, bm.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, bm.M(f6), bm.M(f6), cyb.Q1);
                                        cyb.Q1.setColor(color3);
                                        rectF2.set(0.0f, bm.M(6.0f) + i47, f38, bm.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, bm.M(f6), bm.M(f6), cyb.Q1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z10) {
                                        i25 = i35;
                                    } else {
                                        float M20 = rectF2.left - bm.M(15.5f);
                                        float centerY = rectF2.centerY() + yd2Var.X4;
                                        float M21 = bm.M(7.0f);
                                        float M22 = bm.M(z5 ? 4.5f : 7.0f);
                                        float f39 = M20 - M21;
                                        float f40 = centerY - M21;
                                        float f41 = M20 + M21;
                                        float f42 = centerY + M21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = yd2Var.m5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || xd2Var.l) ? cyb.E4[yd2Var.T5.Q3() ? 1 : 0] : cyb.F4[yd2Var.T5.Q3() ? 1 : 0];
                                        rg0.s(drawable2, M20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (yd2Var.Od == null) {
                                            Paint paint3 = new Paint(1);
                                            yd2Var.Od = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        yd2Var.Od.setColor(cyb.Q1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, M22, M22, yd2Var.Od);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, M17 + f14, cyb.G2);
                            int M182 = yd2Var.g7 - bm.M(76.0f);
                            float f362 = xd2Var.h;
                            float f372 = ((xd2Var.g - f362) * this.r) + f362;
                            if (z7) {
                            }
                            if (z10) {
                            }
                        }
                        if (!E4 || (!(yd2Var.Z4 || yd2Var.a5 || yd2Var.b5 || (this.x && (!this.v || this.w))) || z7 || this.C)) {
                            if (yd2Var.A2()) {
                                cyb.Y1.setColor(yd2Var.a2(yd2Var.T5.Q3() ? cyb.lc : cyb.je));
                            } else {
                                cyb.Y1.setColor(yd2Var.a2(yd2Var.T5.Q3() ? cyb.mc : cyb.ke));
                            }
                            if (this.C && !z7) {
                                cyb.Y1.setAlpha((int) ((255 - i28) * (cyb.Y1.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-bm.M(f6), bm.M(f8) + i47, f25 - bm.M(z6 ? 71.0f : 58.0f), bm.M(f8) + i47, cyb.Y1);
                            if (E4) {
                                if (yd2Var.c5) {
                                    i31 = i24;
                                    if (i31 != yd2Var.g5 || z7) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (yd2Var.T5.Q3()) {
                                                cyb.V1.setColor(yd2Var.a2(yd2Var.A2() ? cyb.Fb : cyb.Eb));
                                            } else {
                                                cyb.V1.setColor(yd2Var.a2(yd2Var.A2() ? cyb.md : cyb.ld));
                                            }
                                            if (this.C && !z7) {
                                                cyb.V1.setAlpha((int) ((255 - i28) * (cyb.V1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -bm.M(z6 ? 35.0f : 22.0f);
                                            float M23 = bm.M(9.0f);
                                            float M24 = bm.M(z5 ? 8.0f : 8.5f);
                                            if (z5) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - M24, M23 - M24, f43 + M24, M24 + M23, bm.M(4.0f), bm.M(4.0f), cyb.V1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, M23, M24, cyb.V1);
                                                if (!z7) {
                                                }
                                            }
                                            int M25 = bm.M(z5 ? 8.0f : 8.5f);
                                            i32 = cyb.e7;
                                            if (yd2Var.T5.Q3() && yd2Var.a2(i32) == -1) {
                                                i32 = cyb.lb;
                                            }
                                            yd2Var.k7[i24].h(-1, yd2Var.T5.Q3() ? cyb.kc : cyb.ie, i32);
                                            i33 = M25 / 2;
                                            yd2Var.k7[i24].e((-bm.M(z6 ? 35.0f : 22.0f)) - i33, bm.M(9.0f) - i33, M25, M25);
                                            yd2Var.k7[i24].i(z5 ? bm.M(5.0f) : 0.0f);
                                            yd2Var.k7[i24].l(z5 ? 19.0f : 20.0f);
                                            yd2Var.k7[i24].a(canvas3);
                                            if (xd2Var.t != null && xd2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = yd2Var.k7[i24].getProgress();
                                                float U1 = bm.U1(0.5f, 1.0f, progress3);
                                                xd2Var.z.i0(bm.M(8.0f) + ((-bm.M(!z6 ? 35.0f : 22.0f)) - i33), bm.M(9.0f) - (bm.M(20.0f) / 2), bm.M(20.0f), bm.M(20.0f));
                                                ImageReceiver imageReceiver = xd2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), xd2Var.z.x(), rv7.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = xd2Var.z;
                                                canvas4.scale(U1, U1, imageReceiver2.L0, imageReceiver2.s());
                                                xd2Var.z.setAlpha(progress3);
                                                xd2Var.z.g(canvas4);
                                                canvas4.restore();
                                                canvas4.drawCircle(-bm.M(z6 ? 35.0f : 22.0f), bm.M(9.0f), bm.M(11.0f), this.J);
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
                                        cyb.V1.setColor(yd2Var.a2(yd2Var.T5.Q3() ? cyb.kc : cyb.ie));
                                        if (this.C && !z7) {
                                            cyb.V1.setAlpha((int) ((255 - i28) * (cyb.V1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-bm.M(z6 ? 35.0f : 22.0f)) - bm.M(8.5f), bm.M(9.0f) - bm.M(8.5f), bm.M(8.5f) + (-bm.M(23.0f)), bm.M(8.5f) + bm.M(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, yd2Var.h5, false, cyb.V1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z6) {
                                if (xd2Var.i) {
                                    if (this.L == null) {
                                        Path path = new Path();
                                        this.L = path;
                                        path.moveTo(-bm.M(3.66f), bm.M(0.16f));
                                        this.L.lineTo(bm.M(-1.0f), bm.M(3.0f));
                                        this.L.lineTo(bm.M(3.66f), bm.M(-3.0f));
                                    }
                                    if (this.K == null) {
                                        Paint paint5 = new Paint(1);
                                        this.K = paint5;
                                        paint5.setStyle(Paint.Style.STROKE);
                                        this.K.setStrokeCap(Paint.Cap.ROUND);
                                        this.K.setStrokeJoin(Paint.Join.ROUND);
                                    }
                                    this.K.setStrokeWidth(bm.M(1.833f));
                                    this.K.setColor(yd2Var.a2(yd2Var.T5.Q3() ? cyb.kc : cyb.ie));
                                    canvas4.save();
                                    canvas4.translate(-bm.M(z6 ? 35.0f : 22.0f), bm.M(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    cyb.Y1.setColor(yd2Var.a2(yd2Var.T5.Q3() ? cyb.kc : cyb.ie));
                                    canvas4.drawCircle(-bm.M(z6 ? 35.0f : 22.0f), bm.M(9.0f), bm.M(2.5f), cyb.Y1);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (yd2Var.T5.Q3()) {
                            }
                            if (this.C) {
                                cyb.V1.setAlpha((int) ((255 - i28) * (cyb.V1.getAlpha() / 255.0f)));
                            }
                            float f432 = -bm.M(z6 ? 35.0f : 22.0f);
                            float M232 = bm.M(9.0f);
                            float M242 = bm.M(z5 ? 8.0f : 8.5f);
                            if (z5) {
                            }
                            int M252 = bm.M(z5 ? 8.0f : 8.5f);
                            i32 = cyb.e7;
                            if (yd2Var.T5.Q3()) {
                                i32 = cyb.lb;
                            }
                            yd2Var.k7[i24].h(-1, yd2Var.T5.Q3() ? cyb.kc : cyb.ie, i32);
                            i33 = M252 / 2;
                            yd2Var.k7[i24].e((-bm.M(z6 ? 35.0f : 22.0f)) - i33, bm.M(9.0f) - i33, M252, M252);
                            yd2Var.k7[i24].i(z5 ? bm.M(5.0f) : 0.0f);
                            yd2Var.k7[i24].l(z5 ? 19.0f : 20.0f);
                            yd2Var.k7[i24].a(canvas3);
                            if (xd2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = yd2Var.k7[i24].getProgress();
                                float U12 = bm.U1(0.5f, 1.0f, progress32);
                                xd2Var.z.i0(bm.M(8.0f) + ((-bm.M(!z6 ? 35.0f : 22.0f)) - i33), bm.M(9.0f) - (bm.M(20.0f) / 2), bm.M(20.0f), bm.M(20.0f));
                                ImageReceiver imageReceiver3 = xd2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), xd2Var.z.x(), rv7.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = xd2Var.z;
                                canvas4.scale(U12, U12, imageReceiver22.L0, imageReceiver22.s());
                                xd2Var.z.setAlpha(progress32);
                                xd2Var.z.g(canvas4);
                                canvas4.restore();
                                canvas4.drawCircle(-bm.M(z6 ? 35.0f : 22.0f), bm.M(9.0f), bm.M(11.0f), this.J);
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
                i29 = i48;
                cyb.J2.setAlpha(i50);
                if (E4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (E4) {
                }
                if (yd2Var.A2()) {
                }
                if (this.C) {
                    cyb.Y1.setAlpha((int) ((255 - i28) * (cyb.Y1.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-bm.M(f6), bm.M(f8) + i47, f25 - bm.M(z6 ? 71.0f : 58.0f), bm.M(f8) + i47, cyb.Y1);
                if (E4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (yd2Var.T5.Q3()) {
                }
                if (this.C) {
                }
                float f4322 = -bm.M(z6 ? 35.0f : 22.0f);
                float M2322 = bm.M(9.0f);
                float M2422 = bm.M(z5 ? 8.0f : 8.5f);
                if (z5) {
                }
                int M2522 = bm.M(z5 ? 8.0f : 8.5f);
                i32 = cyb.e7;
                if (yd2Var.T5.Q3()) {
                }
                yd2Var.k7[i24].h(-1, yd2Var.T5.Q3() ? cyb.kc : cyb.ie, i32);
                i33 = M2522 / 2;
                yd2Var.k7[i24].e((-bm.M(z6 ? 35.0f : 22.0f)) - i33, bm.M(9.0f) - i33, M2522, M2522);
                yd2Var.k7[i24].i(z5 ? bm.M(5.0f) : 0.0f);
                yd2Var.k7[i24].l(z5 ? 19.0f : 20.0f);
                yd2Var.k7[i24].a(canvas3);
                if (xd2Var.t != null) {
                }
                canvas4 = canvas3;
                canvas4.restore();
            } else {
                i28 = i43;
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
            i43 = i28;
            f5 = f13;
            i3 = i27;
            i11 = i25;
            arrayList = arrayList2;
            j2 = j3;
            i4 = i26;
            i10 = i30;
            i13 = -1;
        }
        int i53 = i43;
        long j6 = j2;
        float f44 = f5;
        ArrayList arrayList5 = arrayList;
        int i54 = i10;
        int i55 = i4;
        int i56 = i3;
        if (arrayList5.isEmpty()) {
            i14 = 0;
        } else {
            xd2 xd2Var2 = (xd2) o40.h(1, arrayList5);
            int i57 = xd2Var2.b;
            int i58 = xd2Var2.c;
            if (xd2Var2.A != null) {
                i57 = bm.X1(fe2Var.L1, xd2Var2.C, i57);
                i58 = bm.X1(fe2Var.L1, xd2Var2.D, i58);
            }
            i14 = yd2Var.mb + i57 + i58;
        }
        if (this.s) {
            i15 = fe2Var.V2 ? bm.X1(fe2Var.L1, fe2Var.X2, yd2Var.Q1) : yd2Var.Q1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i56;
            i17 = i55;
        } else {
            int M26 = bm.M(f8) + i14;
            int M27 = bm.M(44.33f);
            qp8 qp8Var = this.l;
            TLRPC.Poll poll6 = yd2Var.m5;
            qp8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? cyb.C2 : cyb.z2).getColor());
            i16 = i56;
            i17 = i55;
            this.l.setBounds(i16, M26, i17, M27 + M26);
            this.l.draw(canvas4);
            if (yd2Var.kb != null) {
                canvas4.save();
                canvas4.translate(i16, M26);
                yd2Var.kb.y1(yd2Var);
                canvas4.restore();
            }
            if ((!yd2Var.Z4 && !yd2Var.a5 && !yd2Var.b5) || z7 || this.C) {
                int color4 = cyb.Y1.getColor();
                if (yd2Var.A2()) {
                    cyb.Y1.setColor(yd2Var.a2(yd2Var.T5.Q3() ? cyb.mc : cyb.ke));
                } else {
                    cyb.Y1.setColor(yd2Var.a2(yd2Var.T5.Q3() ? cyb.lc : cyb.je));
                }
                if (this.C && !z7) {
                    cyb.Y1.setAlpha((int) ((255 - i53) * (cyb.Y1.getAlpha() / 255.0f)));
                }
                float f45 = M26 + i15;
                canvas4.drawLine((f44 + bm.M(35.0f)) - bm.M(f6), f45, ((f44 + bm.M(35.0f)) + f25) - bm.M(58.0f), f45, cyb.Y1);
                cyb.Y1.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        uq8 uq8Var2 = this.k;
        float b = uq8Var2 != null ? uq8Var2.b() : 0.0f;
        float f46 = (E4 || (ioVar = yd2Var.C3) == null || !ioVar.isVisible()) ? 0.0f : 1.0f;
        boolean z11 = yd2Var.u2;
        float f47 = z11 ? 1.0f : 0.0f;
        if (z11) {
            int M28 = bm.M((yd2Var.T5.Q3() || yd2Var.F6 || yd2Var.J) ? f6 : 8.0f) + yd2Var.getCurrentBackgroundLeft();
            int M29 = bm.M(f8) + i14;
            if (yd2Var.T5.Q3()) {
                cyb.G2.setColor(yd2Var.a2(cyb.Ib));
            } else {
                cyb.G2.setColor(yd2Var.a2(cyb.vd));
            }
            f10 = b;
            yd2Var.M2.set(M28, M29, yd2Var.D2 + M28, bm.M(44.0f) + M29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i54) {
                drawable3.setBounds(M28 - bm.M(this.b ? 6.0f : 0.0f), M29, yd2Var.D2 + M28, bm.M(44.0f) + M29);
                drawableArr[0].draw(canvas4);
            }
            if (yd2Var.T5.U3() && (uq8Var = this.k) != null) {
                uq8Var.c(yd2Var.a2(yd2Var.T5.Q3() ? cyb.Ib : cyb.vd));
                this.k.setBounds(i16, M29, i17, bm.M(44.0f) + M29);
                this.k.d((-bm.M(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (yd2Var.r2 != null) {
                canvas4.save();
                canvas4.translate(M28 + yd2Var.B2, bm.M(14.5f) + M29);
                yd2Var.r2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (yd2Var.B3 != null) {
                float M30 = ((1.0f - f46) * bm.M(6.0f)) + bm.M(25.0f) + i14;
                canvas4.save();
                if (fe2Var.x0) {
                    canvas4.translate(((yd2Var.getBackgroundDrawableRight() + fe2Var.i0) + (yd2Var.getBackgroundDrawableLeft() + fe2Var.h0)) / f6, M30);
                } else {
                    canvas4.translate((yd2Var.getBackgroundDrawableRight() + yd2Var.getBackgroundDrawableLeft()) / f6, M30);
                }
                yd2Var.B3.setBounds(-1, -1, 1, 1);
                io ioVar2 = yd2Var.B3;
                TLRPC.Poll poll7 = yd2Var.m5;
                ioVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? cyb.C2 : cyb.z2).getColor());
                yd2Var.B3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (E4 || yd2Var.C3 == null) {
            f11 = 1.0f;
        } else {
            float M31 = (bm.M(3.0f) * f47) + io4.z(1.0f, f46, bm.M(6.0f), bm.M(41.0f) + i14);
            canvas4.save();
            if (fe2Var.x0) {
                canvas4.translate(((yd2Var.getBackgroundDrawableRight() + fe2Var.i0) + (yd2Var.getBackgroundDrawableLeft() + fe2Var.h0)) / f6, M31);
            } else {
                canvas4.translate((i16 + i17) / f6, M31);
            }
            yd2Var.C3.setBounds(-1, -1, 1, 1);
            io ioVar3 = yd2Var.C3;
            TLRPC.Poll poll8 = yd2Var.m5;
            ioVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? cyb.C2 : cyb.z2).getColor());
            f11 = 1.0f;
            au3.b(canvas4, yd2Var.C3, 1.0f - f10);
            canvas4.restore();
        }
        j(j6);
        canvas4.restore();
        if (f10 >= f11) {
            yd2Var.Z(true);
        }
        oa9 oa9Var = yd2Var.r3;
        if (oa9Var != null) {
            if ((oa9Var.e || oa9Var.f) && (z97Var = yd2Var.Q6) != null) {
                canvas4.save();
                canvas4.clipPath(z97Var.o());
                Paint paint6 = yd2Var.r3.i;
                ab7 ab7Var2 = yd2Var.T5;
                int a24 = yd2Var.a2((ab7Var2 == null || !ab7Var2.Q3() || yd2Var.T5.t1) ? cyb.Fd : cyb.Lb);
                cyb.h1();
                paint6.setColor(cyb.p1(0.2f, a24));
                yd2Var.r3.c(canvas4, yd2Var.o0, yd2Var.u0, z97Var.getBounds(), yd2Var.Q1(true));
                canvas.restore();
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.T4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((xd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        qp8 qp8Var = this.l;
        if (qp8Var != null) {
            qp8Var.a.setState(StateSet.NOTHING);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0a14  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0a25  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0aa2  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0aaa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(ab7 ab7Var, boolean z) {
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
        yd9 yd9Var;
        int i2;
        int i3;
        boolean z10;
        CharSequence charSequence2;
        int i4;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        xd2 xd2Var;
        Boolean bool;
        wv9 V;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i7;
        yd9 yd9Var2;
        ArrayList arrayList3;
        Object obj3;
        Object obj4;
        int i8;
        TLRPC.PollAnswer pollAnswer;
        boolean z11;
        boolean z12;
        CharSequence charSequence4;
        CharSequence charSequence5;
        byte[] bArr2;
        int i9;
        xd2 xd2Var2;
        int i10;
        float f3;
        boolean z13;
        ArrayList arrayList4;
        int i11;
        boolean contains;
        int i12;
        boolean z14;
        int i13;
        int i14;
        boolean z15;
        boolean z16;
        TLRPC.Message message;
        efc efcVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        io ioVar;
        int currentTime;
        int i15;
        TLRPC.Message message2;
        efc efcVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i16;
        boolean z17;
        int i17;
        ab7 ab7Var2 = ab7Var;
        yd2 yd2Var = this.a;
        yd9 yd9Var3 = yd2Var.O;
        ArrayList arrayList5 = yd2Var.T4;
        int i18 = yd2Var.d6;
        if (yd2Var.p5 == null) {
            yd2Var.p5 = new b3c();
        }
        yd2Var.b5 = false;
        yd2Var.A0(0);
        yd2Var.A9 = true;
        yd2Var.K9 = !yd2Var.x6;
        yd2Var.O1 = false;
        int min = Math.min(bm.M(500.0f), ab7Var2.m1());
        yd2Var.g7 = bm.M(31.0f) + min;
        TLRPC.MessageMedia o1 = ab7.o1(ab7Var2.k);
        boolean z18 = o1 instanceof TLRPC.TL_messageMediaPoll;
        if (z18) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) o1;
            TLRPC.Poll poll = tL_messageMediaPoll.poll;
            boolean z19 = poll.quiz;
            z5 = poll.public_voters;
            boolean z20 = poll.multiple_choice;
            int i19 = tL_messageMediaPoll.results.total_voters;
            this.H = poll.close_date - ConnectionsManager.getInstance(i18).getCurrentTime() < 60 ? 0.0f : 1.0f;
            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
            boolean z21 = poll2.closed;
            yd2Var.a5 = z21;
            z2 = z18;
            yd2Var.b5 = ab7Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = hi6.L0(2131750649);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? hi6.L0(z23 ? 2131746087 : 2131754233) : z23 ? hi6.L0(2131746230) : hi6.L0(2131754234);
            }
            L0 = L02;
            yd2Var.m5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            yd2Var.n5 = pollResults2.results;
            yd2Var.o5 = pollResults2.total_voters;
            CharSequence charSequence6 = ab7Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                ab7Var2.l0();
                this.d = ab7Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = yd2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = yd2Var.g7 - bm.M(38.0f);
                this.e = M2 - bm.M(18.0f);
                this.f = 0;
                TLRPC.PollResults pollResults3 = tL_messageMediaPoll.results;
                if (pollResults3 == null || pollResults3.solution_media == null) {
                    tL_textWithEntities3 = tL_textWithEntities4;
                    i16 = i19;
                    i17 = M2;
                    z17 = z19;
                    z6 = z20;
                    f = 1.0f;
                } else {
                    if (this.n == null) {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                        this.n = new gq8(i18, yd2Var, yd2Var.ic, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                    }
                    z17 = z19;
                    i17 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(ab7Var2, tL_messageMediaPoll.results.solution_media, ab7Var, i17, cq8.c(-3, ab7Var2.k), !z);
                    gq8 gq8Var = this.n;
                    if (gq8Var.T) {
                        this.f = gq8Var.g(i17);
                    }
                    if (yd2Var.O0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(hi6.L0(2131746088), cyb.S2, min - bm.M(30.0f), TextUtils.TruncateAt.END), cyb.S2, min - bm.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                ya7 ya7Var = new ya7(ab7Var2, this.d, cyb.U2, i17 - bm.M(11.0f));
                yd2Var.t3 = ya7Var;
                int M3 = bm.M(37.0f) + ya7Var.b();
                int i20 = this.f;
                this.g = M3 + (i20 > 0 ? i20 + bm.M(14.0f) : 0);
                z3 = false;
                yd2Var.Wa = bn.update(0, (View) yd2Var, false, yd2Var.Wa, (ArrayList<xa7>) yd2Var.t3.f);
            } else {
                tL_textWithEntities3 = tL_textWithEntities4;
                i16 = i19;
                z17 = z19;
                z6 = z20;
                z3 = false;
                f = 1.0f;
            }
            tL_textWithEntities = tL_textWithEntities3;
            i = i16;
            z4 = z17;
        } else {
            z2 = z18;
            f = 1.0f;
            this.H = 1.0f;
            yd2Var.a5 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) o1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = hi6.L0((!todoList.others_can_complete || ab7Var2.A0() == dlc.h(i18).e()) ? 2131748179 : 2131748306);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (ab7Var2.L2 && (message2 = ab7Var2.k) != null && (efcVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = efcVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        yd2Var.Z4 = ab7Var2.X4();
        this.w = ab7Var2.G2();
        float f4 = f;
        this.x = j4e.a(hr8.a(ab7Var2), 7);
        if (yd2Var.Z4) {
            ab7Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = qy3.l(new SpannableStringBuilder(tL_textWithEntities.text), cyb.I2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable E5 = ab7.E5(l, arrayList6, cyb.I2.getFontMetricsInt(), true);
            ab7.a(E5, tL_textWithEntities.entities, yd2Var.T5.Q3());
            charSequence = E5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, cyb.I2, (bm.M(2.0f) + min) - (yd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        yd2Var.o2 = staticLayout;
        yd2Var.Va = bn.update(0, (View) yd2Var, false, yd2Var.Va, staticLayout);
        StaticLayout staticLayout2 = yd2Var.o2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i21 = 0; i21 < lineCount; i21++) {
                f2 = 0.0f;
                if (yd2Var.o2.getLineLeft(i21) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, cyb.N2, min, truncateAt), cyb.N2, (bm.M(2.0f) + min) - (yd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        yd2Var.h3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = hi6.a0;
            if (!z8) {
                i15 = 0;
                if (z25) {
                    yd2Var.j3 = -((int) Math.ceil(yd2Var.h3.getLineLeft(0)));
                }
                yd2Var.j3 = i15;
            } else if (z25) {
                i15 = 0;
                yd2Var.j3 = i15;
            } else {
                yd2Var.j3 = (int) Math.ceil(r7 - yd2Var.h3.getLineWidth(0));
            }
        }
        int M4 = min - bm.M(ab7Var2.Q3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (yd2Var.m6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? cyb.C2 : cyb.z2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) o1;
                ellipsize = (yd2Var.T5.Q3() || yd2Var.T5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? hi6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(ab7.z0(tL_messageMediaToDo2))) : hi6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(ab7.z0(tL_messageMediaToDo2)), si3.k(dlc.t0, yd2Var.T5.a1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? hi6.L0(2131747775) : hi6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? hi6.L0(2131747776) : hi6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!yd2Var.a5 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) o1;
                int i22 = tL_messageMediaPoll2.poll.close_date;
                if (i22 > 0 && (currentTime = i22 - ConnectionsManager.getInstance(i18).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    s03 s03Var = this.j;
                    if (s03Var == null) {
                        s03Var = new s03(new c61((byte) 3, this, z26));
                        this.j = s03Var;
                    }
                    z9 = z5;
                    s03Var.a(currentTime);
                    io ioVar2 = yd2Var.C3;
                    if (ioVar2 == null) {
                        io ioVar3 = new io(false, true, true);
                        yd2Var.C3 = ioVar3;
                        ioVar3.setCallback(yd2Var);
                        ioVar2 = yd2Var.C3;
                        ioVar2.b = 17;
                        ioVar2.N = bm.q.x;
                    }
                    ioVar2.w(bm.M(11.0f));
                    yd2Var.C3.u(((z9 || z6) ? cyb.C2 : cyb.z2).getColor());
                    yd2Var.C3.t(hi6.M(currentTime, z26), !z, true);
                    ioVar = yd2Var.B3;
                    if (ioVar == null) {
                        io ioVar4 = new io(false, true, true);
                        yd2Var.B3 = ioVar4;
                        ioVar4.setCallback(yd2Var);
                        ioVar = yd2Var.B3;
                        ioVar.b = 17;
                        ioVar.N = bm.q.x;
                    }
                    ioVar.w(bm.M(13.0f));
                    yd2Var.B3.u(((!z9 || z6) ? cyb.C2 : cyb.z2).getColor());
                    yd2Var.B3.t(ellipsize, !z, true);
                    yd2Var.A3 = null;
                }
            }
            z9 = z5;
            s03 s03Var2 = this.j;
            if (s03Var2 != null) {
                s03Var2.b();
            }
            yd2Var.C3 = null;
            ioVar = yd2Var.B3;
            if (ioVar == null) {
            }
            ioVar.w(bm.M(13.0f));
            yd2Var.B3.u(((!z9 || z6) ? cyb.C2 : cyb.z2).getColor());
            yd2Var.B3.t(ellipsize, !z, true);
            yd2Var.A3 = null;
        }
        yd2Var.a3(ab7Var2);
        e(z24 ? 30 : lj7.s1(i18).n4.T.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) o1).results) == null) {
            ud0 ud0Var = this.I;
            if (ud0Var != null) {
                ud0Var.d(null, false);
            }
        } else {
            ud0 ud0Var2 = this.I;
            if (ud0Var2 != null) {
                ud0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && yd2Var.c5 && yd2Var.d5) {
            try {
                yd2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = yd2Var.O0 && (yd2Var.c5 || yd2Var.e5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = yd2Var.S4;
        ArrayList arrayList8 = new ArrayList();
        if (arrayList5.isEmpty()) {
            arrayList = arrayList7;
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList(arrayList5);
            int size = arrayList5.size();
            int i23 = 0;
            while (i23 < size) {
                Object obj5 = arrayList5.get(i23);
                i23++;
                xd2 xd2Var3 = (xd2) obj5;
                xd2Var3.b();
                yd2 yd2Var2 = xd2Var3.E;
                bn.release(yd2Var2, xd2Var3.r);
                xd2Var3.r = null;
                bn.release(yd2Var2, xd2Var3.B);
                xd2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = yd2Var.O0 && (yd2Var.Z4 || yd2Var.a5 || yd2Var.b5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    xd2 xd2Var4 = (xd2) arrayList2.get(i24);
                    int i25 = xd2Var4.f;
                    xd2Var4.d = (int) Math.ceil(((xd2Var4.d - i25) * this.r) + i25);
                    float f7 = xd2Var4.h;
                    xd2Var4.g = ((xd2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            yd2Var.c5 = false;
            yd2Var.g5 = -1;
            qga B = qga.B(i18);
            ab7 ab7Var3 = yd2Var.T5;
            bArr = ab7Var3 == null ? null : (byte[]) B.w.get("poll_" + ab7Var3.E1());
        }
        int i26 = ab7Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = yd2Var.o2;
        int height = i26 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i27 = 100;
        if (z2) {
            yd2Var.w1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) o1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    gq8 gq8Var2 = new gq8(i18, yd2Var, yd2Var.ic, false);
                    this.m = gq8Var2;
                    gq8Var2.b.s0(yd2Var.T0);
                }
                int M5 = ((yd2Var.g7 - bm.M(13.0f)) - bm.M(2.0f)) - bm.M(2.0f);
                arrayList3 = arrayList2;
                yd9Var = yd9Var3;
                i2 = min;
                obj3 = bn.class;
                obj4 = ny3.class;
                this.m.o(ab7Var2, tL_messageMediaPoll3.attached_media, ab7Var, M5, cq8.c(-2, ab7Var2.k), !z);
                gq8 gq8Var3 = this.m;
                if (gq8Var3.T) {
                    this.o = M5;
                    int g = gq8Var3.g(M5);
                    this.p = g;
                    int M6 = bm.M(4.0f) + bm.M(4.0f) + g;
                    this.q = M6;
                    height += M6;
                }
                if (yd2Var.O0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                yd9Var = yd9Var3;
                i2 = min;
                obj3 = bn.class;
                obj4 = ny3.class;
            }
            j3c.b(tL_messageMediaPoll3.poll, dlc.h(i18).e());
            TLRPC.Poll poll4 = tL_messageMediaPoll3.poll;
            ArrayList<TLRPC.PollAnswer> arrayList9 = poll4.shuffled_answers;
            if (arrayList9 == null) {
                arrayList9 = poll4.answers;
            }
            ArrayList<TLRPC.PollAnswer> arrayList10 = arrayList9;
            int size3 = poll4.answers.size();
            int i28 = 0;
            while (true) {
                if (i28 >= size3) {
                    break;
                }
                if (tL_messageMediaPoll3.poll.answers.get(i28).media != null) {
                    this.u = true;
                    break;
                }
                i28++;
            }
            int size4 = arrayList10.size();
            byte[] bArr3 = bArr;
            int i29 = 0;
            int i30 = 0;
            boolean z28 = false;
            int i31 = 0;
            while (i29 < size4) {
                TLRPC.PollAnswer pollAnswer2 = arrayList10.get(i29);
                int i32 = size4;
                ab7 ab7Var4 = yd2Var.T5;
                int i33 = i29;
                if (!ab7Var4.L2 || (message = ab7Var4.k) == null || (efcVar = message.translatedPoll) == null) {
                    i8 = i30;
                } else {
                    ArrayList arrayList11 = efcVar.b;
                    int size5 = arrayList11.size();
                    i8 = i30;
                    int i34 = 0;
                    while (i34 < size5) {
                        Object obj6 = arrayList11.get(i34);
                        i34++;
                        ArrayList arrayList12 = arrayList11;
                        TLRPC.PollAnswer pollAnswer3 = (TLRPC.PollAnswer) obj6;
                        int i35 = size5;
                        if (Arrays.equals(pollAnswer3.option, pollAnswer2.option)) {
                            pollAnswer = pollAnswer3;
                            z11 = true;
                            break;
                        } else {
                            size5 = i35;
                            arrayList11 = arrayList12;
                        }
                    }
                }
                pollAnswer = pollAnswer2;
                z11 = false;
                int i36 = i31;
                CharSequence n = qy3.n(new SpannableStringBuilder(pollAnswer.text.text), cyb.I2.getFontMetricsInt(), false, null, 0, 1.0f, i36);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable F5 = ab7.F5(n, arrayList13, cyb.J2.getFontMetricsInt(), true, 1.2f, i36);
                    z12 = z11;
                    ab7.a(F5, pollAnswer.text.entities, yd2Var.T5.Q3());
                    charSequence4 = F5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = ((bn[]) spannable.getSpans(0, charSequence5.length(), obj3)).length + ((ny3[]) spannable.getSpans(0, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = 0;
                }
                i31 = i36 + i9;
                if (arrayList != null) {
                    for (int i37 = 0; i37 < arrayList.size(); i37++) {
                        TLRPC.PollAnswer pollAnswer4 = ((xd2) arrayList.get(i37)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((xd2) arrayList.get(i37)).s.option, pollAnswer.option))) {
                            xd2Var2 = (xd2) arrayList.get(i37);
                            break;
                        }
                    }
                }
                xd2Var2 = null;
                xd2 xd2Var5 = new xd2(yd2Var);
                if (xd2Var2 != null) {
                    xd2Var5.v = xd2Var2.v;
                    xd2Var5.w = xd2Var2.w;
                    xd2Var5.x = xd2Var2.x;
                    xd2Var2.x = null;
                } else {
                    int a2 = yd2Var.a2(cyb.c6);
                    xd2Var5.v = a2;
                    xd2Var5.w = cyb.V(a2, 0, 0);
                }
                if (xd2Var5.x == null) {
                    xd2Var5.x = new eq8(i18, yd2Var);
                }
                String c = cq8.c(pollAnswer.unshuffled_index, ab7Var2.k);
                eq8 eq8Var = xd2Var5.x;
                eq8Var.f = this.u;
                xd2 xd2Var6 = xd2Var2;
                TLRPC.PollAnswer pollAnswer5 = pollAnswer;
                byte[] bArr4 = bArr2;
                ArrayList arrayList14 = arrayList;
                ArrayList<TLRPC.PollAnswer> arrayList15 = arrayList10;
                int i38 = i8;
                Object obj7 = obj3;
                int i39 = height;
                int i40 = i18;
                boolean z29 = z12;
                Object obj8 = obj4;
                ab7Var2 = ab7Var;
                eq8Var.g(ab7Var2, pollAnswer.media, ab7Var, c, !z);
                if (yd2Var.O0) {
                    xd2Var5.a();
                }
                xd2Var5.w.setCallback(yd2Var);
                xd2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, cyb.J2, i2 - bm.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                xd2Var5.p = staticLayout5;
                xd2Var5.o = false;
                xd2Var5.r = bn.update(0, (View) yd2Var, false, xd2Var5.r, staticLayout5);
                xd2Var5.b = bm.M(52.0f) + i39;
                xd2Var5.c = xd2Var5.p.getHeight();
                xd2Var5.u = z29;
                if (xd2Var6 != null && xd2Var6.u != z29) {
                    StaticLayout staticLayout6 = xd2Var6.p;
                    xd2Var5.A = staticLayout6;
                    xd2Var5.B = bn.update(0, (View) yd2Var, false, xd2Var5.B, staticLayout6);
                    xd2Var5.C = xd2Var6.b;
                    xd2Var5.D = xd2Var6.c;
                }
                arrayList5.add(xd2Var5);
                arrayList8.add(xd2Var5);
                int v = ps9.v(26.66f, xd2Var5.c, i39);
                int lineCount2 = xd2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? xd2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && xd2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - bm.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i41 = 0;
                    while (i41 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i41);
                        int i42 = v;
                        int i43 = size6;
                        if (Arrays.equals(xd2Var5.s.option, pollAnswerVoters.option)) {
                            eq8 eq8Var2 = xd2Var5.x;
                            if (eq8Var2 != null) {
                                boolean z31 = !yd2Var.m6 && (yd2Var.Z4 || yd2Var.b5 || yd2Var.a5 || (this.x && (!this.v || this.w)));
                                eq8Var2.E.a(z31, (xd2Var6 == null || z) ? false : true);
                                eq8 eq8Var3 = xd2Var5.x;
                                int i44 = pollAnswerVoters.voters;
                                if (xd2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                eq8Var3.j(i44, z16);
                                xd2Var5.x.h(pollAnswerVoters.recent_voters, (xd2Var6 == null || z) ? false : true);
                                float e = xd2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) bm.M(10.0f)) > e;
                                xd2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i12 = i42;
                                } else {
                                    xd2Var5.c = bm.M(22.0f) + xd2Var5.c;
                                    i12 = bm.M(22.0f) + i42;
                                }
                                z14 = true;
                            } else {
                                i12 = i42;
                                z14 = false;
                            }
                            xd2Var5.i = pollAnswerVoters.chosen;
                            int i45 = pollAnswerVoters.voters;
                            xd2Var5.j = i45;
                            xd2Var5.l = pollAnswerVoters.correct;
                            if ((yd2Var.Z4 || yd2Var.a5 || yd2Var.b5 || (this.x && (!this.v || this.w))) && (i13 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = m4f.a(i45 / i13, f3, f4) * 100.0f;
                                i14 = (int) a;
                                xd2Var5.d = i14;
                                xd2Var5.e = a - i14;
                            } else {
                                f3 = f5;
                                xd2Var5.d = 0;
                                xd2Var5.e = f3;
                                i14 = 0;
                            }
                            if (i38 == 0) {
                                i38 = i14;
                            } else if (i14 != 0 && i38 != i14) {
                                z28 = true;
                            }
                            i27 -= i14;
                            i10 = i12;
                            z13 = z14;
                            i30 = i38;
                            if (!z13) {
                                xd2Var5.x.E.a(false, (xd2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i46 = 0;
                                while (i46 < size7) {
                                    arrayList4 = arrayList3;
                                    xd2 xd2Var7 = (xd2) arrayList4.get(i46);
                                    if (Arrays.equals(xd2Var5.s.option, xd2Var7.s.option)) {
                                        xd2Var5.f = xd2Var7.d;
                                        xd2Var5.h = xd2Var7.g;
                                        xd2Var5.k = xd2Var7.i;
                                        break;
                                    }
                                    i46++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = xd2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i11 = i33;
                                        yd2Var.g5 = i11;
                                        yd2Var.c5 = true;
                                        yd2Var.d5 = true;
                                        bArr3 = null;
                                    } else {
                                        i11 = i33;
                                    }
                                    if (yd2Var.Z4 || this.w || !this.v) {
                                        contains = yd2Var.T5.x1.contains(xd2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = yd2Var.k7;
                                        if (contains) {
                                            checkBoxBaseArr[i11].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i11].g(false, false);
                                        }
                                    } else {
                                        yd2Var.k7[i11].g(xd2Var5.i, false);
                                    }
                                    yd2Var.k7[i11].e = 0.85f;
                                    i29 = i11 + 1;
                                    arrayList3 = arrayList4;
                                    f5 = f3;
                                    size4 = i32;
                                    i18 = i40;
                                    obj3 = obj7;
                                    obj4 = obj8;
                                    arrayList = arrayList14;
                                    height = i10;
                                    arrayList10 = arrayList15;
                                    f4 = 1.0f;
                                }
                            }
                            i11 = i33;
                            bArr3 = bArr4;
                            if (yd2Var.Z4) {
                            }
                            contains = yd2Var.T5.x1.contains(xd2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = yd2Var.k7;
                            if (contains) {
                            }
                            yd2Var.k7[i11].e = 0.85f;
                            i29 = i11 + 1;
                            arrayList3 = arrayList4;
                            f5 = f3;
                            size4 = i32;
                            i18 = i40;
                            obj3 = obj7;
                            obj4 = obj8;
                            arrayList = arrayList14;
                            height = i10;
                            arrayList10 = arrayList15;
                            f4 = 1.0f;
                        } else {
                            i41++;
                            v = i42;
                            size6 = i43;
                            f4 = 1.0f;
                        }
                    }
                }
                i10 = v;
                f3 = f5;
                z13 = false;
                i30 = i38;
                if (!z13) {
                }
                if (arrayList3 != null) {
                }
                arrayList4 = arrayList3;
                if (bArr4 != null) {
                }
                i11 = i33;
                bArr3 = bArr4;
                if (yd2Var.Z4) {
                }
                contains = yd2Var.T5.x1.contains(xd2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = yd2Var.k7;
                if (contains) {
                }
                yd2Var.k7[i11].e = 0.85f;
                i29 = i11 + 1;
                arrayList3 = arrayList4;
                f5 = f3;
                size4 = i32;
                i18 = i40;
                obj3 = obj7;
                obj4 = obj8;
                arrayList = arrayList14;
                height = i10;
                arrayList10 = arrayList15;
                f4 = 1.0f;
            }
            int i47 = i18;
            ArrayList arrayList16 = arrayList;
            int i48 = height;
            sd2 sd2Var = yd2Var.kb;
            if (sd2Var == null || !sd2Var.f0() || !tL_messageMediaPoll3.poll.open_answers || yd2Var.a5 || ab7Var2.r1 || ab7Var2.l3() || tL_messageMediaPoll3.poll.answers.size() >= lj7.s1(i47).n4.T.f()) {
                height = i48;
            } else {
                if (this.l == null) {
                    qp8 qp8Var = new qp8(yd2Var.getContext(), yd2Var.ic);
                    this.l = qp8Var;
                    qp8Var.setCallback(yd2Var);
                    qp8Var.a.setCallback(yd2Var);
                }
                this.s = true;
                sd2 sd2Var2 = yd2Var.kb;
                int Y = sd2Var2 != null ? sd2Var2.Y(yd2Var) : 0;
                boolean z33 = Y > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(bm.M(44.33f), Y);
                yd2Var.Q1 = max;
                height = i48 + max;
            }
            int size8 = arrayList16.size();
            int i49 = 0;
            while (i49 < size8) {
                Object obj9 = arrayList16.get(i49);
                i49++;
                xd2 xd2Var8 = (xd2) obj9;
                xd2Var8.b();
                xd2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i27;
        } else {
            Object obj10 = bn.class;
            Object obj11 = ny3.class;
            yd9Var = yd9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (o1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) o1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i50 = height;
                int i51 = 0;
                int i52 = 0;
                while (i51 < size9) {
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo3.todo.list.get(i51);
                    int i53 = i52;
                    CharSequence n2 = qy3.n(new SpannableStringBuilder(todoItem.title.text), cyb.I2.getFontMetricsInt(), false, null, 0, 1.0f, i53);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable F52 = ab7.F5(n2, arrayList18, cyb.J2.getFontMetricsInt(), true, 1.2f, i53);
                        ab7.a(F52, todoItem.title.entities, yd2Var.T5.Q3());
                        charSequence2 = F52;
                    } else {
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i4 = size9;
                        i5 = i51;
                        obj = obj10;
                        i6 = ((bn[]) spannable2.getSpans(0, charSequence2.length(), obj)).length + ((ny3[]) spannable2.getSpans(0, charSequence2.length(), obj2)).length;
                    } else {
                        i4 = size9;
                        i5 = i51;
                        obj = obj10;
                        obj2 = obj11;
                        i6 = 0;
                    }
                    i52 = i53 + i6;
                    if (arrayList17 != null) {
                        for (int i54 = 0; i54 < arrayList17.size(); i54++) {
                            xd2Var = (xd2) arrayList17.get(i54);
                            TLRPC.TodoItem todoItem2 = xd2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    xd2Var = null;
                    Boolean E = qga.B(i18).E(ab7Var2, todoItem);
                    xd2 xd2Var9 = new xd2(yd2Var);
                    xd2Var9.q = xd2Var != null ? xd2Var.q : null;
                    if (xd2Var != null) {
                        xd2Var9.v = xd2Var.v;
                        V = xd2Var.w;
                        xd2Var9.w = V;
                        bool = E;
                    } else {
                        int a22 = yd2Var.a2(cyb.c6);
                        xd2Var9.v = a22;
                        bool = E;
                        V = cyb.V(a22, 0, 0);
                        xd2Var9.w = V;
                    }
                    V.setCallback(yd2Var);
                    if (xd2Var != null) {
                        xd2Var9.y = xd2Var.y;
                        xd2Var9.z = xd2Var.z;
                        xd2Var.y = null;
                        xd2Var.z = null;
                    }
                    if (xd2Var9.y == null) {
                        xd2Var9.y = new ad0();
                    }
                    if (xd2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
                        xd2Var9.z = imageReceiver;
                        imageReceiver.q0(bm.M(20.0f));
                    }
                    if (yd2Var.O0) {
                        xd2Var9.a();
                    }
                    xd2Var9.i = false;
                    if (tL_messageMediaToDo3.completions.isEmpty()) {
                        obj10 = obj;
                    } else {
                        ArrayList<TLRPC.TodoCompletion> arrayList19 = tL_messageMediaToDo3.completions;
                        int size10 = arrayList19.size();
                        obj10 = obj;
                        int i55 = 0;
                        while (i55 < size10) {
                            TLRPC.TodoCompletion todoCompletion = arrayList19.get(i55);
                            int i56 = i55 + 1;
                            ArrayList<TLRPC.TodoCompletion> arrayList20 = arrayList19;
                            TLRPC.TodoCompletion todoCompletion2 = todoCompletion;
                            int i57 = size10;
                            if (todoCompletion2.id == todoItem.id) {
                                xd2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject b2 = lj7.s1(i18).b2(si3.n(todoCompletion2.completed_by));
                                xd2Var9.y.k(b2);
                                xd2Var9.z.U(b2, xd2Var9.y, null);
                                xd2Var9.q = new tub(si3.l(b2), 12.0f);
                                break;
                            }
                            i55 = i56;
                            arrayList19 = arrayList20;
                            size10 = i57;
                        }
                    }
                    obj11 = obj2;
                    tL_messageMediaToDo = tL_messageMediaToDo3;
                    if (bool != null) {
                        xd2Var9.i = bool.booleanValue();
                    }
                    if (!xd2Var9.i || ab7Var2.q()) {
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
                    xd2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, cyb.J2, i2 - bm.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    xd2Var9.p = staticLayout7;
                    xd2Var9.r = bn.update(0, (View) yd2Var, false, xd2Var9.r, staticLayout7);
                    xd2Var9.b = bm.M(52.0f) + i50;
                    xd2Var9.c = xd2Var9.p.getHeight();
                    xd2Var9.u = false;
                    if (xd2Var != null && xd2Var.u) {
                        StaticLayout staticLayout8 = xd2Var.p;
                        xd2Var9.A = staticLayout8;
                        xd2Var9.B = bn.update(0, (View) yd2Var, false, xd2Var9.B, staticLayout8);
                        xd2Var9.C = xd2Var.b;
                        xd2Var9.D = xd2Var.c;
                    }
                    arrayList5.add(xd2Var9);
                    arrayList8.add(xd2Var9);
                    i50 = ps9.v(26.66f, xd2Var9.c, i50);
                    yd2Var.k7[i5].g(xd2Var9.i, !z);
                    yd2Var.k7[i5].e = 1.0f;
                    i51 = i5 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i4;
                }
                int size11 = arrayList17.size();
                int i58 = 0;
                while (i58 < size11) {
                    Object obj12 = arrayList17.get(i58);
                    i58++;
                    xd2 xd2Var10 = (xd2) obj12;
                    ImageReceiver imageReceiver2 = xd2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.K();
                        xd2Var10.z = null;
                    }
                }
                height = i50;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = yd2Var.g7 - bm.M(76.0f);
        int size12 = arrayList5.size();
        for (int i59 = 0; i59 < size12; i59++) {
            ((xd2) arrayList5.get(i59)).g = Math.max(bm.M(5.0f) / M8, r6.d / 100.0f);
        }
        yd2Var.setMessageObjectInternal(ab7Var2);
        this.b = false;
        if (!yd2Var.m6 || yd2Var.u2) {
            this.b = true;
            M = bm.M(13.0f) + height;
        } else {
            M = height - bm.M(10.0f);
        }
        int M9 = bm.M(73.0f);
        int i60 = yd2Var.mb;
        yd2Var.v0 = M9 + i60 + M;
        if (yd2Var.I) {
            yd2Var.mb = i60 - bm.M(1.0f);
        }
        yd2Var.E2 = false;
        if (z9 || z6) {
            int i61 = 0;
            int i62 = 0;
            i7 = 3;
            while (i61 < 3) {
                i62 = Math.max(i62, (int) Math.ceil(cyb.G2.measureText(i61 == 0 ? hi6.L0(2131746752) : i61 == 1 ? hi6.L0(2131746798) : hi6.L0(2131747776))));
                i61++;
            }
            int extraTimeX = yd2Var.getExtraTimeX() + yd2Var.S9 + (ab7Var2.Q3() ? bm.M(20.0f) : 0);
            yd9Var.getClass();
            yd9Var2 = yd9Var;
            if (yd9Var2.p && !yd2Var.y2() && extraTimeX >= ((yd2Var.g7 - bm.M(76.0f)) - i62) / 2) {
                yd2Var.v0 = bm.M(18.0f) + yd2Var.v0;
                yd2Var.E2 = true;
            }
        } else {
            yd9Var2 = yd9Var;
            i7 = 3;
        }
        yd9Var2.getClass();
        if (yd9Var2.p) {
            return;
        }
        yd9Var2.o(i2, i7);
        yd2Var.v0 = ps9.v(12.0f, yd9Var2.m, yd2Var.v0);
        int extraTimeX2 = yd2Var.getExtraTimeX() + yd2Var.S9 + (ab7Var2.Q3() ? bm.M(20.0f) : 0);
        if (yd2Var.y2() || extraTimeX2 < (yd2Var.g7 - bm.M(24.0f)) - yd9Var2.r) {
            return;
        }
        yd2Var.v0 = bm.M(16.0f) + yd2Var.v0;
        yd9Var2.k -= bm.M(16.0f);
    }

    public final void j(long j) {
        ud0 ud0Var;
        ab7 ab7Var;
        yd2 yd2Var = this.a;
        ArrayList arrayList = yd2Var.T4;
        if (yd2Var.c5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = yd2Var.k5 + j;
            yd2Var.k5 = f;
            if (f >= 500.0f) {
                yd2Var.k5 = 500.0f;
                f = 500.0f;
            }
            if (yd2Var.j5) {
                yd2Var.h5 = (bm.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                yd2Var.h5 = 4.0f - ((1.0f - bm.F.getInterpolation(f / 500.0f)) * (yd2Var.i5 ? 360 : rv7.s4));
            }
            if (yd2Var.k5 == 500.0f) {
                boolean z = yd2Var.j5;
                if (z) {
                    this.E += 270.0f;
                    yd2Var.h5 = -266.0f;
                }
                yd2Var.j5 = !z;
                if (yd2Var.i5) {
                    yd2Var.i5 = false;
                }
                yd2Var.k5 = 0.0f;
            }
            yd2Var.invalidate();
        }
        if (!yd2Var.u5 || ((ab7Var = yd2Var.T5) != null && ab7Var.L0)) {
            float f2 = yd2Var.v5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                yd2Var.v5 = f3;
                if (f3 < 0.0f) {
                    yd2Var.v5 = 0.0f;
                }
                yd2Var.invalidate();
            }
        } else {
            float f4 = yd2Var.v5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                yd2Var.v5 = f5;
                if (f5 > 1.0f) {
                    yd2Var.v5 = 1.0f;
                }
                yd2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = yd2Var.U4 + j;
            yd2Var.U4 = f6;
            if (f6 >= 300.0f) {
                yd2Var.U4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = bm.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                yd2Var.c5 = false;
                if (yd2Var.e5 && yd2Var.f5 && (ud0Var = this.I) != null) {
                    ud0Var.d(null, false);
                }
                yd2Var.e5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((xd2) arrayList.get(i)).k = false;
                }
            }
            yd2Var.invalidate();
        }
    }
}
