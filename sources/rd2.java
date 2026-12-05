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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
    public jd0 I;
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
    public no8 k;
    public jn8 l;
    public zn8 m;
    public zn8 n;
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
        pm pmVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        ph9 ph9Var;
        ld2 ld2Var = this.a;
        va6 va6Var = ld2Var.x4;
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
                        c97 c97Var = ld2Var.t3;
                        if (f2 <= f3 + c97Var.c && f4 <= f5 + c97Var.c(sd2Var)) {
                            int i = (int) (f4 - ld2Var.y5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < ld2Var.t3.f.size() && ((b97) ld2Var.t3.f.get(i3)).r(ld2Var.t3.f, sd2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                b97 b97Var = (b97) ld2Var.t3.f.get(i2);
                                float f6 = ld2Var.x5;
                                if (b97Var.n()) {
                                    try {
                                        f = ld2Var.t3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        ef4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - b97Var.r(ld2Var.t3.f, sd2Var));
                                int lineForVertical = b97Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = b97Var.n + b97Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = b97Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + b97Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ufc.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, pm.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof sfc) || sfc.h) && !pl.C1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof pm) {
                                                pm pmVar2 = ld2Var.t4;
                                                if (pmVar2 == null || pmVar2 != characterStyle2) {
                                                    ld2Var.i3(1);
                                                    ld2Var.t4 = (pm) characterStyleArr3[0];
                                                    ld2Var.y4 = 1;
                                                }
                                            } else {
                                                za6 za6Var = ld2Var.u4;
                                                if (za6Var == null || za6Var.i != characterStyle2) {
                                                    va6Var.l(za6Var, true);
                                                    float[] fArr = ld2.Md;
                                                    za6 za6Var2 = new za6(characterStyleArr3[0], ld2Var.gc, f7, r, 0);
                                                    ld2Var.u4 = za6Var2;
                                                    za6Var2.d(lvb.v0(ld2Var.T5.P3() ? lvb.Dc : lvb.Ce, ld2Var.gc));
                                                    if (b97Var.J && (ph9Var = ld2Var.q8) != null) {
                                                        ld2Var.u4.d(lvb.p1(lvb.I.o() ? 0.13f : 0.1f, ph9Var.h()));
                                                    }
                                                    ld2Var.z0 = i2;
                                                    ld2Var.y0 = -1;
                                                    ld2Var.y4 = 1;
                                                    try {
                                                        oa6 b = ld2Var.u4.b();
                                                        int[] Z1 = ld2.Z1(spannable, ld2Var.u4.i);
                                                        int i6 = Z1[0];
                                                        int i7 = b97Var.n;
                                                        int i8 = i6 - i7;
                                                        Z1[0] = i8;
                                                        Z1[1] = Z1[1] - i7;
                                                        b.d(b97Var.e, i8, 0.0f);
                                                        b97Var.e.getSelectionPath(Z1[0], Z1[1], b);
                                                        if (Z1[1] >= b97Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < ld2Var.t3.f.size()) {
                                                                b97 b97Var2 = (b97) ld2Var.t3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = b97Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, ufc.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        ef4.g(e, z4);
                                                                        va6Var.a(ld2Var.u4, Integer.valueOf(z4 ? 1 : 0));
                                                                        ld2Var.uc = z4;
                                                                        ld2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = b97Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                za6 za6Var3 = ld2Var.u4;
                                                                if (characterStyle3 != za6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                oa6 b2 = za6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(b97Var2.e, i5, b97Var2.r(ld2Var.t3.f, sd2Var) - b97Var.r(ld2Var.t3.f, sd2Var));
                                                                    int i12 = (Z1[z3 ? 1 : 0] + b97Var.n) - b97Var2.n;
                                                                    b97Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < b97Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    ef4.g(e, z4);
                                                                    va6Var.a(ld2Var.u4, Integer.valueOf(z4 ? 1 : 0));
                                                                    ld2Var.uc = z4;
                                                                    ld2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (Z1[i5] <= b97Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                b97 b97Var3 = (b97) ld2Var.t3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = b97Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, ufc.class);
                                                                } else {
                                                                    int i16 = b97Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                za6 za6Var4 = ld2Var.u4;
                                                                if (characterStyle4 != za6Var4.i) {
                                                                    break;
                                                                }
                                                                oa6 b3 = za6Var4.b();
                                                                i13 -= b97Var3.w;
                                                                int i17 = Z1[0];
                                                                int i18 = b97Var.n;
                                                                int i19 = b97Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (Z1[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(b97Var3.e, i20, i13);
                                                                b97Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > b97Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    va6Var.a(ld2Var.u4, Integer.valueOf(z4 ? 1 : 0));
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
                                        if ((characterStyle5 instanceof pm) && (pmVar = ld2Var.t4) == characterStyle5) {
                                            if (ld2Var.ib.B1(pmVar)) {
                                                z = true;
                                                try {
                                                    ld2Var.i3(1);
                                                    ld2Var.t4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    ef4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            ld2Var.i3(1);
                                            ld2Var.t4 = null;
                                        } else {
                                            za6 za6Var5 = ld2Var.u4;
                                            if (za6Var5 != null && characterStyle5 == (characterStyle = za6Var5.i)) {
                                                ld2Var.ib.M(ld2Var, characterStyle, false);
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
        e97 e97Var = ld2Var.T5;
        if (e97Var != null) {
            TLRPC.MessageMedia n1 = e97.n1(e97Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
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
                    charSequence = ag6.M0(2131746851, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = ag6.M0(2131746830, null);
                        b = 83;
                    } else if (!ld2Var.m6 && z6 && ((z3 && (!this.v || this.w)) || (ld2Var.a5 && pollResults.total_voters != 0))) {
                        charSequence = ag6.a0(null, null, 2131746779, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = ag6.a0(null, null, 2131746779, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (e97Var.M0) {
                    charSequence = pl.H2(ag6.M0(2131746785, null), false, -pl.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = pl.F2(ag6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        no8 no8Var = new no8(ld2Var, ld2Var.gc);
                        this.k = no8Var;
                        no8Var.setCallback(ld2Var);
                        no8Var.a.setCallback(ld2Var);
                        no8Var.d.setCallback(ld2Var);
                    }
                    ld2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    ld2Var.u2 = true;
                    ld2Var.y2 = b;
                    ld2Var.x0();
                }
                ld2Var.a0(z);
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
        jn8 jn8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        ld2 ld2Var2 = this.a;
        va6 va6Var = ld2Var2.x4;
        int[] iArr2 = ld2Var2.N2;
        int[] iArr3 = ld2Var2.L2;
        Drawable[] drawableArr = ld2Var2.J2;
        ArrayList arrayList = ld2Var2.T4;
        e97 e97Var = ld2Var2.T5;
        int i6 = 0;
        if (e97Var.T == 0 && (((!ld2Var2.c5 && !ld2Var2.e5) || e97Var.D4()) && !arrayList.isEmpty())) {
            e97 e97Var2 = ld2Var2.T5;
            if (e97Var2.D == 17 && e97Var2.q4()) {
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
                            fd2Var.o2(ld2Var2);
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
                    za6 za6Var = ld2Var2.u4;
                    if (za6Var != null) {
                        CharacterStyle characterStyle = za6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            ld2Var2.ib.M(ld2Var2, characterStyle, false);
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
                        Toast.makeText(ld2Var2.getContext(), ag6.M0(ld2Var2.T5.D4() ? 2131748236 : 2131748234, null), 1).show();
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
                                ld2Var2.ib.b1(ld2Var, arrayList2, kd2Var2.j, pl.M(50.0f) + kd2Var2.a, ld2Var2.kb + kd2Var2.b);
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
                                    e97 e97Var3 = ld2Var2.T5;
                                    if (contains) {
                                        e97Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        ld2Var2.i7[ld2Var2.l5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        e97Var3.x1.add(pollAnswer2);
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
                if (i9 != -1 && ld2Var2.A5 != -1 && Math.abs(x - i9) < pl.M(20.0f) && Math.abs(P1 - ld2Var2.A5) < pl.M(20.0f)) {
                    ld2Var2.B5 = true;
                    h();
                    ld2Var2.invalidate();
                    return true;
                }
                if (ld2Var2.u5 && (i4 = ld2Var2.r5) != -1 && x >= i4 && x <= pl.M(40.0f) + i4 && P1 >= (i5 = ld2Var2.s5) && P1 <= pl.M(40.0f) + i5) {
                    ld2Var2.t5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(ld2Var2.r5 - pl.M(8.0f), ld2Var2.s5 - pl.M(8.0f), pl.M(32.0f) + ld2Var2.r5, pl.M(32.0f) + ld2Var2.s5);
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
                    int M = (kd2Var3.b + ld2Var2.kb) - pl.M(13.0f);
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
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof sfc) || sfc.h) && !pl.C1())) {
                                            za6 za6Var2 = ld2Var2.u4;
                                            if (za6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    ef4.g(e, z2);
                                                    i3 = kd2Var3.a;
                                                    if (x >= i3) {
                                                        if (P1 > pl.M(26.0f) + M + kd2Var3.c) {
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
                                                    ef4.g(e, z2);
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
                                            va6Var.l(za6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            hvb hvbVar = ld2Var2.gc;
                                            float[] fArr = ld2.Md;
                                            za6 za6Var3 = new za6(clickableSpan, hvbVar, f, f3, 0);
                                            ld2Var2.u4 = za6Var3;
                                            za6Var3.d(lvb.v0(ld2Var2.T5.P3() ? lvb.Dc : lvb.Ce, ld2Var2.gc));
                                            ld2Var2.y0 = i10;
                                            ld2Var2.y4 = 4;
                                            ld2Var2.u();
                                            try {
                                                oa6 b = ld2Var2.u4.b();
                                                int[] Z1 = ld2.Z1(spannable, ld2Var2.u4.i);
                                                b.d(kd2Var3.p, Z1[i], 0.0f);
                                                kd2Var3.p.getSelectionPath(Z1[i], Z1[1], b);
                                            } catch (Exception e4) {
                                                ef4.g(e4, true);
                                            }
                                            va6Var.a(ld2Var2.u4, 4);
                                            try {
                                                ld2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                ef4.g(e, z2);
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
                    if (x >= i3 && x <= (i3 + ld2Var2.e7) - pl.M(31.0f) && P1 >= M) {
                        if (P1 > pl.M(26.0f) + M + kd2Var3.c) {
                            ld2Var2.l5 = i10;
                            xn8 xn8Var = kd2Var3.x;
                            boolean z5 = (xn8Var == null || !xn8Var.h || x <= (kd2Var3.a + ld2Var2.e7) - pl.M(81.0f)) ? i : 1;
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
                if (!z4 && this.s && (jn8Var = this.l) != null) {
                    fg0 fg0Var = jn8Var.a;
                    if (jn8Var.getBounds().contains(x, P1)) {
                        fg0Var.setHotspot(x, P1);
                        fg0Var.setState(jn8Var.e);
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
        zn8 zn8Var;
        zn8 zn8Var2;
        ld2 ld2Var = this.a;
        e97 e97Var = ld2Var.T5;
        if (e97Var != null && e97Var.D == 17 && !e97Var.o4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) ld2Var.P1(motionEvent);
            zn8 zn8Var3 = this.m;
            if (zn8Var3 != null) {
                if (zn8Var3.Y && zn8Var3.a.f && zn8Var3.L.e(x - zn8Var3.M, P1 - zn8Var3.N, action)) {
                    if (action == 0) {
                        ld2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
                zn8 zn8Var4 = this.m;
                if ((zn8Var4.Y || zn8Var4.X) && zn8Var4.k(x, P1, action)) {
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
            }
            if (ld2Var.T5.L0 && (zn8Var2 = this.n) != null) {
                if (zn8Var2.Y && zn8Var2.a.f && zn8Var2.L.e(x - zn8Var2.M, P1 - zn8Var2.N, action)) {
                    if (action == 0) {
                        ld2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
                zn8 zn8Var5 = this.n;
                if ((zn8Var5.Y || zn8Var5.X) && zn8Var5.k(x, P1, action)) {
                    ld2Var.g1 = true;
                    ld2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                zn8 zn8Var6 = this.m;
                if (zn8Var6 != null && zn8Var6.T && zn8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    ld2Var.invalidate();
                    return true;
                }
                if (ld2Var.T5.L0 && (zn8Var = this.n) != null && zn8Var.T && zn8Var.getBounds().contains(x, P1)) {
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
                    zn8 zn8Var7 = this.m;
                    ImageReceiver imageReceiver = zn8Var7.b;
                    TLRPC.MessageMedia messageMedia = zn8Var7.U;
                    fd2 fd2Var = ld2Var.ib;
                    if (fd2Var != null) {
                        fd2Var.p(ld2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    zn8 zn8Var8 = this.n;
                    ImageReceiver imageReceiver2 = zn8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = zn8Var8.U;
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
                this.I = new jd0(ld2Var.d6, ld2Var, pl.M(16.0f), pl.M(7.0f), pl.O(1.0f));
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
        d87 d87Var;
        no8 no8Var;
        un unVar;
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
        xn8 xn8Var;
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
        if (ld2Var2.T5.P3()) {
            a2 = ld2Var2.a2(lvb.Wc);
            a22 = ld2Var2.a2(ld2Var2.A2() ? lvb.ec : lvb.jc);
            a23 = ld2Var2.a2(lvb.Yc);
        } else {
            a2 = ld2Var2.a2(lvb.Vc);
            a22 = ld2Var2.a2(ld2Var2.A2() ? lvb.fe : lvb.ee);
            a23 = ld2Var2.a2(lvb.Xc);
        }
        lvb.O2.setColor(a2);
        TextPaint textPaint = lvb.P2;
        textPaint.linkColor = a23;
        textPaint.setColor(a2);
        lvb.M2.setColor(a2);
        lvb.T2.setColor(a22);
        lvb.F2.setColor(a22);
        lvb.I2.setColor(a22);
        canvas4.save();
        int i37 = ld2Var2.T5.L0 ? this.g : 0;
        if (sd2Var2.i3) {
            float f18 = i37;
            f = pl.T1(sd2Var2.h3 ? this.g : 0.0f, f18, sd2Var2.L1);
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
            canvas4.translate(0.0f, pl.W1(sd2Var2.L1, sd2Var2.H2, i38) + (-i38));
        } else {
            i = a2;
            i2 = a22;
            if (sd2Var2.u2) {
                float f21 = ld2Var2.kb;
                float f22 = sd2Var2.L1;
                float A = tg4.A(1.0f, f22, sd2Var2.v2, f21 * f22);
                if (ld2Var2.T5.o5()) {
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
        if (ld2Var2.T5.P3()) {
            M = pl.M(11.0f) + (ld2Var2.g7 - ld2Var2.e7);
        } else {
            M = ld2Var2.b7 ? pl.M(91.0f) : ld2Var2.b3() ? pl.M(68.0f) : pl.M(20.0f);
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
        int M3 = (int) (f23 - pl.M(9.0f));
        float f26 = f23 + f25;
        int M4 = (int) (f26 - pl.M(22.0f));
        if (f > pl.M(8.0f)) {
            if (ld2Var2.q8 == null) {
                ld2Var2.q8 = new ph9(ld2Var2);
            }
            RectF rectF4 = pl.P;
            rectF4.set(0.0f, pl.M(5.0f), f25 - pl.M(33.0f), f - pl.M(3.0f));
            rectF4.offset(f23 + pl.M(1.0f), ((((pl.M(10.0f) + ld2Var2.kb) + this.q) + ld2Var2.x3) + i37) - f);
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
                int color = lvb.a3.getColor();
                lvb.a3.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                zn8 zn8Var = this.n;
                if (zn8Var != null && zn8Var.T) {
                    int M5 = pl.M(10.0f) + ((int) rectF4.left);
                    int M6 = (((int) (rectF4.top + (this.g - pl.M(8.0f)))) - this.f) - pl.M(8.0f);
                    this.n.setBounds(M5, M6, this.e + M5, this.f + M6);
                    this.n.b(ld2Var2.T5.O3());
                    zn8 zn8Var2 = this.n;
                    ld2Var2.a2(ld2Var2.T5.O3() ? lvb.Ec : lvb.Ze);
                    asb asbVar = zn8Var2.r;
                    if (asbVar != null) {
                        asbVar.m(i41);
                    }
                    asb asbVar2 = zn8Var2.s;
                    if (asbVar2 != null) {
                        asbVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = lvb.Y2.getColor();
                    lvb.Y2.setColor(ld2Var2.q8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + pl.M(10.0f), rectF4.top + pl.M(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    lvb.Y2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != ld2Var2.q8.h()) {
                            this.i = ld2Var2.q8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        ld2Var2.z5 = ((int) rectF4.right) - pl.M(16.33f);
                        ld2Var2.A5 = pl.M(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, ld2Var2.z5, ld2Var2.A5);
                        int A2 = cq1.A(2, ld2Var2.z5, this.h);
                        int z2 = cq1.z(2, ld2Var2.A5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(A2, z2, drawable.getIntrinsicWidth() + A2, this.h.getIntrinsicHeight() + z2);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                lvb.b3.setColor(lvb.a3.getColor());
                lvb.b3.linkColor = i39;
                float M7 = rectF4.left + pl.M(10.0f);
                ld2Var2.x5 = M7;
                float M8 = rectF4.top + pl.M(25.0f);
                ld2Var2.y5 = M8;
                c97 c97Var = ld2Var2.t3;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                sd2Var = sd2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                ld2Var2.f1(M7, M8, canvas, c97Var.f, c97Var.e, true, 1.0f, true, false, false, true);
                float M9 = rectF4.left + pl.M(10.0f);
                float M10 = rectF4.top + pl.M(25.0f);
                c97 c97Var2 = ld2Var2.t3;
                ld2Var2.I0(M9, M10, canvas, c97Var2.f, ld2Var2.Ua, true, 1.0f, c97Var2.e, true);
                ld2Var = ld2Var2;
                canvas4 = canvas;
                canvas4.restore();
                lvb.a3.setColor(color);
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
            canvas4.translate(f23 + ld2Var.getExtraTextX(), pl.M(15.0f) + ld2Var.kb + this.q + ld2Var.x3 + i5);
            int alpha = lvb.O2.getAlpha();
            if (sd2Var.l3 != null) {
                lvb.O2.setAlpha((int) (sd2Var.L1 * alpha));
            }
            ld2Var.o2.draw(canvas4);
            StaticLayout staticLayout2 = ld2Var.o2;
            pm.drawAnimatedEmojis(canvas4, staticLayout2, ld2Var.Ta, 0.0f, null, 0.0f, 0.0f, 0.0f, sd2Var.l3 != null ? sd2Var.L1 : f4, ld2Var.L1(1, staticLayout2.getPaint().getColor()));
            if (sd2Var.l3 != null) {
                lvb.O2.setAlpha(alpha);
            }
            int height = ld2Var.o2.getHeight();
            if (sd2Var.l3 != null) {
                lvb.O2.setAlpha((int) ((f4 - sd2Var.L1) * alpha));
                sd2Var.l3.draw(canvas4);
                lvb.O2.setAlpha(alpha);
                StaticLayout staticLayout3 = sd2Var.l3;
                pm.drawAnimatedEmojis(canvas4, staticLayout3, sd2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - sd2Var.L1, ld2Var.L1(1, staticLayout3.getPaint().getColor()));
                i7 = pl.W1(sd2Var.L1, sd2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        zn8 zn8Var3 = this.m;
        if (zn8Var3 == null || !zn8Var3.T) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int M11 = (pl.M(ld2Var.kb > 0 ? 11.0f : 5.0f) + ld2Var.kb) - ((int) f20);
            f5 = f23;
            int M12 = pl.M(2.0f) + (((int) f5) - pl.M(9.0f));
            this.m.setBounds(M12, M11, this.o + M12, this.p + M11);
            this.m.b(ld2Var.T5.O3());
            zn8 zn8Var4 = this.m;
            ld2Var.a2(ld2Var.T5.O3() ? lvb.Ec : lvb.Ze);
            asb asbVar3 = zn8Var4.r;
            i9 = i;
            if (asbVar3 != null) {
                asbVar3.m(i9);
            }
            asb asbVar4 = zn8Var4.s;
            i8 = i6;
            if (asbVar4 != null) {
                asbVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int M13 = pl.M(20.0f) + i7 + ld2Var.kb + this.q + ld2Var.x3 + i5;
        if (ld2Var.h3 != null) {
            canvas4.save();
            canvas4.translate(ld2Var.j3 + f5 + ld2Var.getExtraTextX(), M13);
            ld2Var.h3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia o1 = e97.o1(ld2Var.T5.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) o1;
                if (!tL_messageMediaPoll.poll.quiz || (!(ld2Var.Z4 || ld2Var.a5 || ld2Var.b5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    ld2Var.r5 = -1;
                } else {
                    Drawable b2 = ld2Var.b2(ld2Var.T5.P3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (ld2Var.c5) {
                        b2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        b2.setAlpha(rt7.d4);
                    }
                    ld2Var.r5 = (int) (((f26 - pl.M(23.0f)) - b2.getIntrinsicWidth()) - pl.M(8.0f));
                    ld2Var.s5 = M13 - pl.M(6.0f);
                    int x = cq1.x(2, ld2Var.r5, b2);
                    f7 = 0.3f;
                    int j5 = cq1.j(2, ld2Var.s5, b2);
                    i10 = 2;
                    if (ld2Var.u5) {
                        float f27 = ld2Var.v5;
                        if (f27 < f4) {
                            f6 = 2.0f;
                            f17 = go.a.getInterpolation(f27);
                            int intrinsicWidth = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                            int intrinsicHeight = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                            b2.setBounds(x - intrinsicWidth, j5 - intrinsicHeight, x + intrinsicWidth, j5 + intrinsicHeight);
                            b2.draw(canvas4);
                        }
                    }
                    f6 = 2.0f;
                    f17 = ld2Var.v5;
                    int intrinsicWidth2 = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                    b2.setBounds(x - intrinsicWidth2, j5 - intrinsicHeight2, x + intrinsicWidth2, j5 + intrinsicHeight2);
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
                int i42 = ld2Var.j3;
                if (i42 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(ld2Var.h3.getLineWidth(0))) + f5 + pl.M(7.0f) + ld2Var.getExtraTextX();
                } else {
                    if (i42 != 0) {
                        M2 = (i42 + f5) - pl.M(23.0f);
                        extraTextX = ld2Var.getExtraTextX();
                    } else {
                        M2 = (ceil + f5) - pl.M(23.0f);
                        extraTextX = ld2Var.getExtraTextX();
                    }
                    f16 = M2 - extraTextX;
                }
                if (ld2Var.f5 && this.C) {
                    jd0 jd0Var = this.I;
                    boolean z3 = ld2Var.e5;
                    float f28 = this.r;
                    if (z3) {
                        f28 = (f4 - f28) / f7;
                    }
                    jd0Var.setAlpha((int) (p1f.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(rt7.d4);
                }
                this.I.setBounds((int) f16, M13 - pl.M(1.0f), (int) (this.I.c.d.f.a + f16), pl.M(16.0f) + (M13 - pl.M(1.0f)));
                jd0 jd0Var2 = this.I;
                Paint paint = ld2Var.O6.c;
                jd0Var2.c(canvas4);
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
            this.z = pl.i0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(lvb.T2.measureText(r6));
            this.y = max;
            if (max <= 0 && !ld2Var.a5) {
                if (ld2Var.T5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    ld2Var.T5.w0 = 0L;
                }
                ld2Var.ib.e2();
            }
            int M14 = (ld2Var.O6.getBounds().right - this.A) - pl.M(ld2Var.T5.P3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                lvb.T2.setColor(ld2Var.a2(ld2Var.T5.P3() ? lvb.ha : lvb.ga));
            }
            if (this.B) {
                lvb.T2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, M14, pl.M(11.0f) + M13, lvb.T2);
            lvb.Z1.setColor(lvb.T2.getColor());
            int v = io9.v(13.0f, this.A, M14);
            int M15 = pl.M(5.1f);
            int M16 = pl.M(6.0f) + M13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(v - M15, M16 - M15, v + M15, M15 + M16);
                float min = (max / (Math.min(60, ld2Var.m5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, lvb.Z1);
                ld2Var.p5.a(min, ld2Var.c5 ? 1.0f - this.r : 1.0f, canvas, lvb.Z1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(v, M16, M15, lvb.Z1);
            }
            if (max > 60000 || this.H != 0.0f) {
                lvb.Z1.setAlpha((int) (this.H * 255.0f));
                float f30 = v;
                canvas4.drawLine(f30 - (pl.M(2.1f) * this.H), M16 - pl.M(7.5f), (pl.M(2.1f) * this.H) + f30, M16 - pl.M(7.5f), lvb.Z1);
                float f31 = M16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (pl.M(3.0f) * this.H), f30, f31, lvb.Z1);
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
        boolean D4 = ld2Var.T5.D4();
        TLRPC.Poll poll3 = ld2Var.m5;
        boolean z4 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z5 = (D4 && ld2Var.T5.q()) ? true : r12;
        boolean z6 = (ld2Var.Z4 && !this.w && this.v) ? true : r12;
        if (!this.C || z6) {
            f9 = 255.0f;
        } else {
            boolean z7 = ld2Var.e5;
            float f34 = this.r;
            if (z7) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i43 = (int) f9;
        int max2 = Math.max(ld2Var.V4, (int) r12);
        while (true) {
            int i44 = ld2Var.W4;
            if (i44 == i13) {
                i44 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i44, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            kd2 kd2Var = (kd2) arrayList4.get(max2);
            kd2Var.a = (int) f5;
            int i45 = kd2Var.b;
            int i46 = kd2Var.c;
            if (kd2Var.A != null) {
                i45 = pl.W1(sd2Var.L1, kd2Var.C, i45);
                i46 = pl.W1(sd2Var.L1, kd2Var.D, i46);
            }
            int i47 = i46;
            TLRPC.TodoItem todoItem = kd2Var.t;
            if ((todoItem == null || todoItem.id != ld2Var.f6) && (((bArr = ld2Var.h6) == null || Arrays.equals(kd2Var.s.option, bArr)) && ((pollAnswer = kd2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, ld2Var.g6)))) {
                canvas4.save();
                int i48 = i12;
                int p1 = lvb.p1(0.12f, i48);
                if (kd2Var.v != p1) {
                    fg0 fg0Var = kd2Var.w;
                    kd2Var.v = p1;
                    i18 = i43;
                    lvb.F1(fg0Var, p1, false);
                } else {
                    i18 = i43;
                }
                long j6 = j2;
                kd2Var.w.setBounds((int) (f5 - pl.M(8.0f)), (ld2Var.kb + i45) - pl.M(f8), (int) (f26 - pl.M(23.0f)), pl.M(f8) + ld2Var.kb + i45 + i47);
                kd2Var.w.draw(canvas4);
                canvas4.restore();
                xn8 xn8Var2 = kd2Var.x;
                if (xn8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    xn8Var2.setBounds(i19, (ld2Var.kb + i45) - pl.M(f8), i21, pl.M(f8) + ld2Var.kb + i45 + i47);
                    i20 = i11;
                    kd2Var.x.k(i20);
                    xn8 xn8Var3 = kd2Var.x;
                    Paint paint2 = ld2Var.O6.c;
                    xn8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                kd2Var.m = pl.M(z5 ? 48.0f : 35.0f) + f5;
                kd2Var.n = ld2Var.kb + i45;
                canvas4.translate(pl.M(z5 ? 48.0f : 35.0f) + f5, i45 + ld2Var.kb);
                if (sd2Var.x0) {
                    canvas4.translate(0.0f, sd2Var.k0);
                }
                int alpha2 = lvb.P2.getAlpha();
                if (kd2Var.A != null) {
                    i22 = alpha2;
                    lvb.P2.setAlpha((int) (alpha2 * sd2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (D4 && z5 && kd2Var.q != null && (checkBoxBase2 = ld2Var.i7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-pl.M(7.66f)) * progress);
                    kd2Var.n = ((-pl.M(7.66f)) * progress) + kd2Var.n;
                }
                if (max2 == ld2Var.y0 && ld2Var.x4.h(canvas4, 4)) {
                    ld2Var.invalidate();
                }
                if (kd2Var.o && (xn8Var = kd2Var.x) != null) {
                    canvas4.translate(-xn8Var.d(pl.M(7.0f)), 0.0f);
                }
                kd2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = kd2Var.p;
                lm lmVar = kd2Var.r;
                if (kd2Var.A != null) {
                    int i49 = i20;
                    f12 = sd2Var.L1;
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
                j3 = j6;
                arrayList2 = arrayList4;
                i27 = i19;
                i28 = i18;
                pm.drawAnimatedEmojis(canvas, staticLayout4, lmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, ld2Var.L1(1, staticLayout4.getPaint().getColor()));
                if (kd2Var.A != null) {
                    lvb.P2.setAlpha((int) ((1.0f - sd2Var.L1) * i50));
                    kd2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = kd2Var.A;
                    pm.drawAnimatedEmojis(canvas, staticLayout5, kd2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - sd2Var.L1, ld2Var.L1(1, staticLayout5.getPaint().getColor()));
                    lvb.P2.setAlpha(i50);
                }
                canvas.restore();
                if (D4 && z5 && kd2Var.q != null && (checkBoxBase = ld2Var.i7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        asb asbVar5 = kd2Var.q;
                        asbVar5.p = f25 - pl.M(8.0f);
                        asbVar5.c(0.0f, (kd2Var.q.h() / f6) + (kd2Var.p.getHeight() - pl.M(6.0f)), progress2, i48, canvas);
                        i29 = i48;
                        canvas2 = canvas;
                        lvb.P2.setAlpha(i50);
                        if (!D4 || ((!ld2Var.Z4 || (!this.w && this.v)) && !ld2Var.a5 && !ld2Var.b5 && ((!this.x || (this.v && !this.w)) && (!this.C || z6)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = ld2Var.m5;
                            if (poll4 == null || !poll4.quiz) {
                                lvb.S1.setColor(ld2Var.a2(ld2Var.T5.P3() ? lvb.qc : lvb.oe));
                            } else {
                                boolean z8 = kd2Var.l;
                                e97 e97Var = ld2Var.T5;
                                int i51 = z8 ? e97Var.P3() ? lvb.fa : lvb.ea : e97Var.P3() ? lvb.ha : lvb.ga;
                                if (!ld2Var.O6.l() || lvb.d1(i51)) {
                                    lvb.S1.setColor(ld2Var.a2(i51));
                                } else {
                                    lvb.S1.setColor(ld2Var.a2(ld2Var.T5.P3() ? lvb.qc : lvb.oe));
                                }
                            }
                            if (this.C && !z6) {
                                float f35 = i28;
                                lvb.M2.setAlpha((int) ((lvb.M2.getAlpha() / 255.0f) * f35));
                                lvb.S1.setAlpha((int) (f35 * (lvb.S1.getAlpha() / 255.0f)));
                            }
                            boolean z9 = kd2Var.i || kd2Var.k || ((poll = ld2Var.m5) != null && poll.quiz && kd2Var.l && (ld2Var.Z4 || ld2Var.a5 || ld2Var.b5 || (this.x && (!this.v || this.w))));
                            int i52 = kd2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(p1f.b((int) Math.ceil(((kd2Var.d - i52) * this.r) + i52), 0, 100)));
                            float ceil2 = (-pl.M(6.5f)) - ((int) Math.ceil(lvb.M2.measureText(format)));
                            float M17 = pl.M(14.0f);
                            if (!z9 || (staticLayout = kd2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = ld2Var.X4;
                                    canvas2.drawText(format, ceil2, M17 + f14, lvb.M2);
                                    int M18 = ld2Var.e7 - pl.M(76.0f);
                                    float f36 = kd2Var.h;
                                    float f37 = ((kd2Var.g - f36) * this.r) + f36;
                                    if (z6) {
                                        int color3 = lvb.S1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float M19 = M18 - (this.u ? pl.M(37.33f) : 0);
                                        i35 = i25;
                                        lvb.S1.setColor(mo2.o(i35, (alpha3 << 4) / rt7.d4));
                                        float f38 = f37 * M19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - pl.M(f6), 0.0f), pl.M(6.0f) + i47, M19, pl.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, pl.M(f6), pl.M(f6), lvb.S1);
                                        lvb.S1.setColor(color3);
                                        rectF2.set(0.0f, pl.M(6.0f) + i47, f38, pl.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, pl.M(f6), pl.M(f6), lvb.S1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z9) {
                                        i25 = i35;
                                    } else {
                                        float M20 = rectF2.left - pl.M(15.5f);
                                        float centerY = rectF2.centerY() + ld2Var.X4;
                                        float M21 = pl.M(7.0f);
                                        float M22 = pl.M(z4 ? 4.5f : 7.0f);
                                        float f39 = M20 - M21;
                                        float f40 = centerY - M21;
                                        float f41 = M20 + M21;
                                        float f42 = centerY + M21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = ld2Var.m5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || kd2Var.l) ? lvb.K4[ld2Var.T5.P3() ? 1 : 0] : lvb.L4[ld2Var.T5.P3() ? 1 : 0];
                                        hg0.t(drawable2, M20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (ld2Var.ud == null) {
                                            Paint paint3 = new Paint(1);
                                            ld2Var.ud = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        ld2Var.ud.setColor(lvb.S1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, M22, M22, ld2Var.ud);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, M17 + f14, lvb.M2);
                            int M182 = ld2Var.e7 - pl.M(76.0f);
                            float f362 = kd2Var.h;
                            float f372 = ((kd2Var.g - f362) * this.r) + f362;
                            if (z6) {
                            }
                            if (z9) {
                            }
                        }
                        if (!D4 || (!(ld2Var.Z4 || ld2Var.a5 || ld2Var.b5 || (this.x && (!this.v || this.w))) || z6 || this.C)) {
                            if (ld2Var.A2()) {
                                lvb.a2.setColor(ld2Var.a2(ld2Var.T5.P3() ? lvb.rc : lvb.pe));
                            } else {
                                lvb.a2.setColor(ld2Var.a2(ld2Var.T5.P3() ? lvb.sc : lvb.qe));
                            }
                            if (this.C && !z6) {
                                lvb.a2.setAlpha((int) ((255 - i28) * (lvb.a2.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-pl.M(f6), pl.M(f8) + i47, f25 - pl.M(z5 ? 71.0f : 58.0f), pl.M(f8) + i47, lvb.a2);
                            if (D4) {
                                if (ld2Var.c5) {
                                    i31 = i24;
                                    if (i31 != ld2Var.g5 || z6) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (ld2Var.T5.P3()) {
                                                lvb.X1.setColor(ld2Var.a2(ld2Var.A2() ? lvb.Lb : lvb.Kb));
                                            } else {
                                                lvb.X1.setColor(ld2Var.a2(ld2Var.A2() ? lvb.sd : lvb.rd));
                                            }
                                            if (this.C && !z6) {
                                                lvb.X1.setAlpha((int) ((255 - i28) * (lvb.X1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -pl.M(z5 ? 35.0f : 22.0f);
                                            float M23 = pl.M(9.0f);
                                            float M24 = pl.M(z4 ? 8.0f : 8.5f);
                                            if (z4) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - M24, M23 - M24, f43 + M24, M24 + M23, pl.M(4.0f), pl.M(4.0f), lvb.X1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, M23, M24, lvb.X1);
                                                if (!z6) {
                                                }
                                            }
                                            int M25 = pl.M(z4 ? 8.0f : 8.5f);
                                            i32 = lvb.k7;
                                            if (ld2Var.T5.P3() && ld2Var.a2(i32) == -1) {
                                                i32 = lvb.rb;
                                            }
                                            ld2Var.i7[i24].h(-1, ld2Var.T5.P3() ? lvb.qc : lvb.oe, i32);
                                            i33 = M25 / 2;
                                            ld2Var.i7[i24].e((-pl.M(z5 ? 35.0f : 22.0f)) - i33, pl.M(9.0f) - i33, M25, M25);
                                            ld2Var.i7[i24].i(z4 ? pl.M(5.0f) : 0.0f);
                                            ld2Var.i7[i24].l(z4 ? 19.0f : 20.0f);
                                            ld2Var.i7[i24].a(canvas3);
                                            if (kd2Var.t != null && kd2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = ld2Var.i7[i24].getProgress();
                                                float T1 = pl.T1(0.5f, 1.0f, progress3);
                                                kd2Var.z.i0(pl.M(8.0f) + ((-pl.M(!z5 ? 35.0f : 22.0f)) - i33), pl.M(9.0f) - (pl.M(20.0f) / 2), pl.M(20.0f), pl.M(20.0f));
                                                ImageReceiver imageReceiver = kd2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), kd2Var.z.x(), rt7.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = kd2Var.z;
                                                canvas4.scale(T1, T1, imageReceiver2.L0, imageReceiver2.s());
                                                kd2Var.z.setAlpha(progress3);
                                                kd2Var.z.g(canvas4);
                                                canvas4.restore();
                                                canvas4.drawCircle(-pl.M(z5 ? 35.0f : 22.0f), pl.M(9.0f), pl.M(11.0f), this.J);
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
                                        lvb.X1.setColor(ld2Var.a2(ld2Var.T5.P3() ? lvb.qc : lvb.oe));
                                        if (this.C && !z6) {
                                            lvb.X1.setAlpha((int) ((255 - i28) * (lvb.X1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-pl.M(z5 ? 35.0f : 22.0f)) - pl.M(8.5f), pl.M(9.0f) - pl.M(8.5f), pl.M(8.5f) + (-pl.M(23.0f)), pl.M(8.5f) + pl.M(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, ld2Var.h5, false, lvb.X1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z5) {
                                if (kd2Var.i) {
                                    if (this.L == null) {
                                        Path path = new Path();
                                        this.L = path;
                                        path.moveTo(-pl.M(3.66f), pl.M(0.16f));
                                        this.L.lineTo(pl.M(-1.0f), pl.M(3.0f));
                                        this.L.lineTo(pl.M(3.66f), pl.M(-3.0f));
                                    }
                                    if (this.K == null) {
                                        Paint paint5 = new Paint(1);
                                        this.K = paint5;
                                        paint5.setStyle(Paint.Style.STROKE);
                                        this.K.setStrokeCap(Paint.Cap.ROUND);
                                        this.K.setStrokeJoin(Paint.Join.ROUND);
                                    }
                                    this.K.setStrokeWidth(pl.M(1.833f));
                                    this.K.setColor(ld2Var.a2(ld2Var.T5.P3() ? lvb.qc : lvb.oe));
                                    canvas4.save();
                                    canvas4.translate(-pl.M(z5 ? 35.0f : 22.0f), pl.M(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    lvb.a2.setColor(ld2Var.a2(ld2Var.T5.P3() ? lvb.qc : lvb.oe));
                                    canvas4.drawCircle(-pl.M(z5 ? 35.0f : 22.0f), pl.M(9.0f), pl.M(2.5f), lvb.a2);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (ld2Var.T5.P3()) {
                            }
                            if (this.C) {
                                lvb.X1.setAlpha((int) ((255 - i28) * (lvb.X1.getAlpha() / 255.0f)));
                            }
                            float f432 = -pl.M(z5 ? 35.0f : 22.0f);
                            float M232 = pl.M(9.0f);
                            float M242 = pl.M(z4 ? 8.0f : 8.5f);
                            if (z4) {
                            }
                            int M252 = pl.M(z4 ? 8.0f : 8.5f);
                            i32 = lvb.k7;
                            if (ld2Var.T5.P3()) {
                                i32 = lvb.rb;
                            }
                            ld2Var.i7[i24].h(-1, ld2Var.T5.P3() ? lvb.qc : lvb.oe, i32);
                            i33 = M252 / 2;
                            ld2Var.i7[i24].e((-pl.M(z5 ? 35.0f : 22.0f)) - i33, pl.M(9.0f) - i33, M252, M252);
                            ld2Var.i7[i24].i(z4 ? pl.M(5.0f) : 0.0f);
                            ld2Var.i7[i24].l(z4 ? 19.0f : 20.0f);
                            ld2Var.i7[i24].a(canvas3);
                            if (kd2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = ld2Var.i7[i24].getProgress();
                                float T12 = pl.T1(0.5f, 1.0f, progress32);
                                kd2Var.z.i0(pl.M(8.0f) + ((-pl.M(!z5 ? 35.0f : 22.0f)) - i33), pl.M(9.0f) - (pl.M(20.0f) / 2), pl.M(20.0f), pl.M(20.0f));
                                ImageReceiver imageReceiver3 = kd2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), kd2Var.z.x(), rt7.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = kd2Var.z;
                                canvas4.scale(T12, T12, imageReceiver22.L0, imageReceiver22.s());
                                kd2Var.z.setAlpha(progress32);
                                kd2Var.z.g(canvas4);
                                canvas4.restore();
                                canvas4.drawCircle(-pl.M(z5 ? 35.0f : 22.0f), pl.M(9.0f), pl.M(11.0f), this.J);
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
                lvb.P2.setAlpha(i50);
                if (D4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (D4) {
                }
                if (ld2Var.A2()) {
                }
                if (this.C) {
                    lvb.a2.setAlpha((int) ((255 - i28) * (lvb.a2.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-pl.M(f6), pl.M(f8) + i47, f25 - pl.M(z5 ? 71.0f : 58.0f), pl.M(f8) + i47, lvb.a2);
                if (D4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (ld2Var.T5.P3()) {
                }
                if (this.C) {
                }
                float f4322 = -pl.M(z5 ? 35.0f : 22.0f);
                float M2322 = pl.M(9.0f);
                float M2422 = pl.M(z4 ? 8.0f : 8.5f);
                if (z4) {
                }
                int M2522 = pl.M(z4 ? 8.0f : 8.5f);
                i32 = lvb.k7;
                if (ld2Var.T5.P3()) {
                }
                ld2Var.i7[i24].h(-1, ld2Var.T5.P3() ? lvb.qc : lvb.oe, i32);
                i33 = M2522 / 2;
                ld2Var.i7[i24].e((-pl.M(z5 ? 35.0f : 22.0f)) - i33, pl.M(9.0f) - i33, M2522, M2522);
                ld2Var.i7[i24].i(z4 ? pl.M(5.0f) : 0.0f);
                ld2Var.i7[i24].l(z4 ? 19.0f : 20.0f);
                ld2Var.i7[i24].a(canvas3);
                if (kd2Var.t != null) {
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
        long j7 = j2;
        float f44 = f5;
        ArrayList arrayList5 = arrayList;
        int i54 = i10;
        int i55 = i4;
        int i56 = i3;
        if (arrayList5.isEmpty()) {
            i14 = 0;
        } else {
            kd2 kd2Var2 = (kd2) a10.g(1, arrayList5);
            int i57 = kd2Var2.b;
            int i58 = kd2Var2.c;
            if (kd2Var2.A != null) {
                i57 = pl.W1(sd2Var.L1, kd2Var2.C, i57);
                i58 = pl.W1(sd2Var.L1, kd2Var2.D, i58);
            }
            i14 = ld2Var.kb + i57 + i58;
        }
        if (this.s) {
            i15 = sd2Var.V2 ? pl.W1(sd2Var.L1, sd2Var.X2, ld2Var.Q1) : ld2Var.Q1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i56;
            i17 = i55;
        } else {
            int M26 = pl.M(f8) + i14;
            int M27 = pl.M(44.33f);
            jn8 jn8Var = this.l;
            TLRPC.Poll poll6 = ld2Var.m5;
            jn8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? lvb.I2 : lvb.F2).getColor());
            i16 = i56;
            i17 = i55;
            this.l.setBounds(i16, M26, i17, M27 + M26);
            this.l.draw(canvas4);
            if (ld2Var.ib != null) {
                canvas4.save();
                canvas4.translate(i16, M26);
                ld2Var.ib.i1(ld2Var);
                canvas4.restore();
            }
            if ((!ld2Var.Z4 && !ld2Var.a5 && !ld2Var.b5) || z6 || this.C) {
                int color4 = lvb.a2.getColor();
                if (ld2Var.A2()) {
                    lvb.a2.setColor(ld2Var.a2(ld2Var.T5.P3() ? lvb.sc : lvb.qe));
                } else {
                    lvb.a2.setColor(ld2Var.a2(ld2Var.T5.P3() ? lvb.rc : lvb.pe));
                }
                if (this.C && !z6) {
                    lvb.a2.setAlpha((int) ((255 - i53) * (lvb.a2.getAlpha() / 255.0f)));
                }
                float f45 = M26 + i15;
                canvas4.drawLine((f44 + pl.M(35.0f)) - pl.M(f6), f45, ((f44 + pl.M(35.0f)) + f25) - pl.M(58.0f), f45, lvb.a2);
                lvb.a2.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        no8 no8Var2 = this.k;
        float b = no8Var2 != null ? no8Var2.b() : 0.0f;
        float f46 = (D4 || (unVar = ld2Var.C3) == null || !unVar.isVisible()) ? 0.0f : 1.0f;
        boolean z10 = ld2Var.u2;
        float f47 = z10 ? 1.0f : 0.0f;
        if (z10) {
            int M28 = pl.M((ld2Var.T5.P3() || ld2Var.F6 || ld2Var.K) ? f6 : 8.0f) + ld2Var.getCurrentBackgroundLeft();
            int M29 = pl.M(f8) + i14;
            if (ld2Var.T5.P3()) {
                lvb.M2.setColor(ld2Var.a2(lvb.Ob));
            } else {
                lvb.M2.setColor(ld2Var.a2(lvb.Bd));
            }
            f10 = b;
            ld2Var.M2.set(M28, M29, ld2Var.D2 + M28, pl.M(44.0f) + M29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i54) {
                drawable3.setBounds(M28 - pl.M(this.b ? 6.0f : 0.0f), M29, ld2Var.D2 + M28, pl.M(44.0f) + M29);
                drawableArr[0].draw(canvas4);
            }
            if (ld2Var.T5.T3() && (no8Var = this.k) != null) {
                no8Var.c(ld2Var.a2(ld2Var.T5.P3() ? lvb.Ob : lvb.Bd));
                this.k.setBounds(i16, M29, i17, pl.M(44.0f) + M29);
                this.k.d((-pl.M(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (ld2Var.r2 != null) {
                canvas4.save();
                canvas4.translate(M28 + ld2Var.B2, pl.M(14.5f) + M29);
                ld2Var.r2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (ld2Var.B3 != null) {
                float M30 = ((1.0f - f46) * pl.M(6.0f)) + pl.M(25.0f) + i14;
                canvas4.save();
                if (sd2Var.x0) {
                    canvas4.translate(((ld2Var.getBackgroundDrawableRight() + sd2Var.i0) + (ld2Var.getBackgroundDrawableLeft() + sd2Var.h0)) / f6, M30);
                } else {
                    canvas4.translate((ld2Var.getBackgroundDrawableRight() + ld2Var.getBackgroundDrawableLeft()) / f6, M30);
                }
                ld2Var.B3.setBounds(-1, -1, 1, 1);
                un unVar2 = ld2Var.B3;
                TLRPC.Poll poll7 = ld2Var.m5;
                unVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? lvb.I2 : lvb.F2).getColor());
                ld2Var.B3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (D4 || ld2Var.C3 == null) {
            f11 = 1.0f;
        } else {
            float M31 = (pl.M(3.0f) * f47) + tg4.A(1.0f, f46, pl.M(6.0f), pl.M(41.0f) + i14);
            canvas4.save();
            if (sd2Var.x0) {
                canvas4.translate(((ld2Var.getBackgroundDrawableRight() + sd2Var.i0) + (ld2Var.getBackgroundDrawableLeft() + sd2Var.h0)) / f6, M31);
            } else {
                canvas4.translate((i16 + i17) / f6, M31);
            }
            ld2Var.C3.setBounds(-1, -1, 1, 1);
            un unVar3 = ld2Var.C3;
            TLRPC.Poll poll8 = ld2Var.m5;
            unVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? lvb.I2 : lvb.F2).getColor());
            f11 = 1.0f;
            et3.b(canvas4, ld2Var.C3, 1.0f - f10);
            canvas4.restore();
        }
        j(j7);
        canvas4.restore();
        if (f10 >= f11) {
            ld2Var.a0(true);
        }
        f89 f89Var = ld2Var.r3;
        if (f89Var != null) {
            if ((f89Var.e || f89Var.f) && (d87Var = ld2Var.O6) != null) {
                canvas4.save();
                canvas4.clipPath(d87Var.n());
                Paint paint6 = ld2Var.r3.i;
                e97 e97Var2 = ld2Var.T5;
                int a24 = ld2Var.a2((e97Var2 == null || !e97Var2.P3() || ld2Var.T5.t1) ? lvb.Ld : lvb.Rb);
                lvb.h1();
                paint6.setColor(lvb.p1(0.2f, a24));
                ld2Var.r3.c(canvas4, ld2Var.o0, ld2Var.u0, d87Var.getBounds(), ld2Var.R1(true));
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
        jn8 jn8Var = this.l;
        if (jn8Var != null) {
            jn8Var.a.setState(StateSet.NOTHING);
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
    public final void i(e97 e97Var, boolean z) {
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
        ob9 ob9Var;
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
        fg0 Y;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i8;
        ob9 ob9Var2;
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
        kcc kccVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        un unVar;
        int currentTime;
        int i17;
        TLRPC.Message message2;
        kcc kccVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i18;
        boolean z17;
        int i19;
        e97 e97Var2 = e97Var;
        ld2 ld2Var = this.a;
        ob9 ob9Var3 = ld2Var.O;
        ArrayList arrayList5 = ld2Var.T4;
        int i20 = ld2Var.d6;
        if (ld2Var.p5 == null) {
            ld2Var.p5 = new g0c();
        }
        ld2Var.b5 = false;
        ld2Var.B0(0);
        ld2Var.y9 = true;
        ld2Var.I9 = !ld2Var.x6;
        ld2Var.O1 = false;
        int min = Math.min(pl.M(500.0f), e97Var2.m1());
        ld2Var.e7 = pl.M(31.0f) + min;
        TLRPC.MessageMedia o1 = e97.o1(e97Var2.k);
        boolean z18 = o1 instanceof TLRPC.TL_messageMediaPoll;
        if (z18) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) o1;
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
            ld2Var.b5 = e97Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = ag6.L0(2131750647);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? ag6.L0(z23 ? 2131746119 : 2131754233) : z23 ? ag6.L0(2131746262) : ag6.L0(2131754234);
            }
            L0 = L02;
            ld2Var.m5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            ld2Var.n5 = pollResults2.results;
            ld2Var.o5 = pollResults2.total_voters;
            CharSequence charSequence6 = e97Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                e97Var2.l0();
                this.d = e97Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = ld2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = ld2Var.e7 - pl.M(38.0f);
                this.e = M2 - pl.M(18.0f);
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
                        this.n = new zn8(i20, ld2Var, ld2Var.gc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                    }
                    z17 = z19;
                    i19 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(e97Var2, tL_messageMediaPoll.results.solution_media, e97Var, i19, vn8.c(-3, e97Var2.k), !z);
                    zn8 zn8Var = this.n;
                    if (zn8Var.T) {
                        this.f = zn8Var.f(i19);
                    }
                    if (ld2Var.O0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(ag6.L0(2131746120), lvb.Y2, min - pl.M(30.0f), TextUtils.TruncateAt.END), lvb.Y2, min - pl.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                c97 c97Var = new c97(e97Var2, this.d, lvb.a3, i19 - pl.M(11.0f));
                ld2Var.t3 = c97Var;
                int M3 = pl.M(37.0f) + c97Var.b();
                int i22 = this.f;
                this.g = M3 + (i22 > 0 ? i22 + pl.M(14.0f) : 0);
                z3 = false;
                ld2Var.Ua = pm.update(0, (View) ld2Var, false, ld2Var.Ua, (ArrayList<b97>) ld2Var.t3.f);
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
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) o1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = ag6.L0((!todoList.others_can_complete || e97Var2.A0() == nic.h(i20).e()) ? 2131748211 : 2131748331);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (e97Var2.L2 && (message2 = e97Var2.k) != null && (kccVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = kccVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        ld2Var.Z4 = e97Var2.V4();
        this.w = e97Var2.F2();
        float f4 = f;
        this.x = q1e.a(bp8.a(e97Var2), 7);
        if (ld2Var.Z4) {
            e97Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = ux3.l(new SpannableStringBuilder(tL_textWithEntities.text), lvb.O2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable C5 = e97.C5(l, arrayList6, lvb.O2.getFontMetricsInt(), true);
            e97.a(C5, tL_textWithEntities.entities, ld2Var.T5.P3(), false, false);
            charSequence = C5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, lvb.O2, (pl.M(2.0f) + min) - (ld2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        ld2Var.o2 = staticLayout;
        ld2Var.Ta = pm.update(0, (View) ld2Var, false, ld2Var.Ta, staticLayout);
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
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, lvb.T2, min, truncateAt), lvb.T2, (pl.M(2.0f) + min) - (ld2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        ld2Var.h3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = ag6.a0;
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
        int M4 = min - pl.M(e97Var2.P3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (ld2Var.m6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? lvb.I2 : lvb.F2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) o1;
                ellipsize = (ld2Var.T5.P3() || ld2Var.T5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? ag6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(e97.z0(tL_messageMediaToDo2))) : ag6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(e97.z0(tL_messageMediaToDo2)), uh3.k(nic.t0, ld2Var.T5.a1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? ag6.L0(2131747807) : ag6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? ag6.L0(2131747808) : ag6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!ld2Var.a5 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) o1;
                int i24 = tL_messageMediaPoll2.poll.close_date;
                if (i24 > 0 && (currentTime = i24 - ConnectionsManager.getInstance(i20).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    yz2 yz2Var = this.j;
                    if (yz2Var == null) {
                        yz2Var = new yz2(new s51((byte) 3, this, z26));
                        this.j = yz2Var;
                    }
                    z9 = z5;
                    yz2Var.a(currentTime);
                    un unVar2 = ld2Var.C3;
                    if (unVar2 == null) {
                        un unVar3 = new un(false, true, true);
                        ld2Var.C3 = unVar3;
                        unVar3.setCallback(ld2Var);
                        unVar2 = ld2Var.C3;
                        unVar2.b = 17;
                        unVar2.N = pl.q.x;
                    }
                    unVar2.w(pl.M(11.0f));
                    ld2Var.C3.u(((z9 || z6) ? lvb.I2 : lvb.F2).getColor());
                    ld2Var.C3.t(ag6.M(currentTime, z26), !z, true);
                    unVar = ld2Var.B3;
                    if (unVar == null) {
                        un unVar4 = new un(false, true, true);
                        ld2Var.B3 = unVar4;
                        unVar4.setCallback(ld2Var);
                        unVar = ld2Var.B3;
                        unVar.b = 17;
                        unVar.N = pl.q.x;
                    }
                    unVar.w(pl.M(13.0f));
                    ld2Var.B3.u(((!z9 || z6) ? lvb.I2 : lvb.F2).getColor());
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
            unVar = ld2Var.B3;
            if (unVar == null) {
            }
            unVar.w(pl.M(13.0f));
            ld2Var.B3.u(((!z9 || z6) ? lvb.I2 : lvb.F2).getColor());
            ld2Var.B3.t(ellipsize, !z, true);
            ld2Var.A3 = null;
        }
        ld2Var.Z2(e97Var2);
        e(z24 ? 30 : kh7.s1(i20).n4.T.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) o1).results) == null) {
            jd0 jd0Var = this.I;
            if (jd0Var != null) {
                jd0Var.d(null, false);
            }
        } else {
            jd0 jd0Var2 = this.I;
            if (jd0Var2 != null) {
                jd0Var2.d(pollResults.recent_voters, !z);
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
                pm.release(ld2Var2, kd2Var3.r);
                kd2Var3.r = null;
                pm.release(ld2Var2, kd2Var3.B);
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
            kea B = kea.B(i20);
            e97 e97Var3 = ld2Var.T5;
            bArr = e97Var3 == null ? null : (byte[]) B.w.get("poll_" + e97Var3.E1());
        }
        int i28 = e97Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = ld2Var.o2;
        int height = i28 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i29 = 100;
        if (z2) {
            ld2Var.w1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) o1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    zn8 zn8Var2 = new zn8(i20, ld2Var, ld2Var.gc, false);
                    this.m = zn8Var2;
                    zn8Var2.b.s0(ld2Var.T0);
                }
                int M5 = ((ld2Var.e7 - pl.M(13.0f)) - pl.M(2.0f)) - pl.M(2.0f);
                ob9Var = ob9Var3;
                i2 = min;
                arrayList3 = arrayList2;
                obj3 = pm.class;
                obj4 = rx3.class;
                this.m.o(e97Var2, tL_messageMediaPoll3.attached_media, e97Var, M5, vn8.c(-2, e97Var2.k), !z);
                zn8 zn8Var3 = this.m;
                if (zn8Var3.T) {
                    this.o = M5;
                    int f8 = zn8Var3.f(M5);
                    this.p = f8;
                    int M6 = pl.M(4.0f) + pl.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (ld2Var.O0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                ob9Var = ob9Var3;
                i2 = min;
                obj3 = pm.class;
                obj4 = rx3.class;
            }
            n0c.b(tL_messageMediaPoll3.poll, nic.h(i20).e());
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
                e97 e97Var4 = ld2Var.T5;
                int i35 = i31;
                if (!e97Var4.L2 || (message = e97Var4.k) == null || (kccVar = message.translatedPoll) == null) {
                    i9 = i32;
                } else {
                    ArrayList arrayList11 = kccVar.b;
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
                CharSequence n = ux3.n(new SpannableStringBuilder(pollAnswer.text.text), lvb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i38);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable D5 = e97.D5(n, arrayList13, lvb.P2.getFontMetricsInt(), true, 1.2f, i38);
                    z12 = z11;
                    bArr2 = bArr3;
                    i10 = 0;
                    e97.a(D5, pollAnswer.text.entities, ld2Var.T5.P3(), false, false);
                    charSequence4 = D5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                    bArr2 = bArr3;
                    i10 = 0;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    i11 = ((pm[]) spannable.getSpans(i10, charSequence5.length(), obj3)).length + ((rx3[]) spannable.getSpans(i10, charSequence4.length(), obj4)).length;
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
                    int a2 = ld2Var.a2(lvb.i6);
                    kd2Var5.v = a2;
                    kd2Var5.w = lvb.Y(a2, 0, 0);
                }
                if (kd2Var5.x == null) {
                    kd2Var5.x = new xn8(i20, ld2Var);
                }
                String c = vn8.c(pollAnswer.unshuffled_index, e97Var2.k);
                xn8 xn8Var = kd2Var5.x;
                xn8Var.f = this.u;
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
                e97Var2 = e97Var;
                xn8Var.g(e97Var2, pollAnswer.media, e97Var, c, !z);
                if (ld2Var.O0) {
                    kd2Var5.a();
                }
                kd2Var5.w.setCallback(ld2Var);
                kd2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, lvb.P2, i2 - pl.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                kd2Var5.p = staticLayout5;
                kd2Var5.o = false;
                kd2Var5.r = pm.update(0, (View) ld2Var, false, kd2Var5.r, staticLayout5);
                kd2Var5.b = pl.M(52.0f) + i41;
                kd2Var5.c = kd2Var5.p.getHeight();
                kd2Var5.u = z29;
                if (kd2Var6 != null && kd2Var6.u != z29) {
                    StaticLayout staticLayout6 = kd2Var6.p;
                    kd2Var5.A = staticLayout6;
                    kd2Var5.B = pm.update(0, (View) ld2Var, false, kd2Var5.B, staticLayout6);
                    kd2Var5.C = kd2Var6.b;
                    kd2Var5.D = kd2Var6.c;
                }
                arrayList5.add(kd2Var5);
                arrayList8.add(kd2Var5);
                int v = io9.v(26.66f, kd2Var5.c, i41);
                int lineCount2 = kd2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? kd2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && kd2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - pl.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i43 = 0;
                    while (i43 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i43);
                        int i44 = v;
                        int i45 = size6;
                        if (Arrays.equals(kd2Var5.s.option, pollAnswerVoters.option)) {
                            xn8 xn8Var2 = kd2Var5.x;
                            if (xn8Var2 != null) {
                                boolean z31 = !ld2Var.m6 && (ld2Var.Z4 || ld2Var.b5 || ld2Var.a5 || (this.x && (!this.v || this.w)));
                                xn8Var2.E.a(z31, (kd2Var6 == null || z) ? false : true);
                                xn8 xn8Var3 = kd2Var5.x;
                                int i46 = pollAnswerVoters.voters;
                                if (kd2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                xn8Var3.j(i46, z16);
                                kd2Var5.x.h(pollAnswerVoters.recent_voters, (kd2Var6 == null || z) ? false : true);
                                float e = kd2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) pl.M(10.0f)) > e;
                                kd2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i14 = i44;
                                } else {
                                    kd2Var5.c = pl.M(22.0f) + kd2Var5.c;
                                    i14 = pl.M(22.0f) + i44;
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
                                float a = p1f.a(i47 / i15, f3, f4) * 100.0f;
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
                            v = i44;
                            size6 = i45;
                            f4 = 1.0f;
                        }
                    }
                }
                i12 = v;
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
            if (fd2Var == null || !fd2Var.Z() || !tL_messageMediaPoll3.poll.open_answers || ld2Var.a5 || e97Var2.r1 || e97Var2.k3() || tL_messageMediaPoll3.poll.answers.size() >= kh7.s1(i49).n4.T.f()) {
                height = i50;
            } else {
                if (this.l == null) {
                    jn8 jn8Var = new jn8(ld2Var.getContext(), ld2Var.gc);
                    this.l = jn8Var;
                    jn8Var.setCallback(ld2Var);
                    jn8Var.a.setCallback(ld2Var);
                }
                this.s = true;
                fd2 fd2Var2 = ld2Var.ib;
                int Q = fd2Var2 != null ? fd2Var2.Q(ld2Var) : 0;
                boolean z33 = Q > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(pl.M(44.33f), Q);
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
            Object obj10 = pm.class;
            Object obj11 = rx3.class;
            ob9Var = ob9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (o1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) o1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i52 = height;
                int i53 = 0;
                int i54 = 0;
                while (i53 < size9) {
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo3.todo.list.get(i53);
                    int i55 = i54;
                    CharSequence n2 = ux3.n(new SpannableStringBuilder(todoItem.title.text), lvb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i55);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable D52 = e97.D5(n2, arrayList18, lvb.P2.getFontMetricsInt(), true, 1.2f, i55);
                        i4 = 0;
                        e97.a(D52, todoItem.title.entities, ld2Var.T5.P3(), false, false);
                        charSequence2 = D52;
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
                        i7 = ((pm[]) spannable2.getSpans(i4, charSequence2.length(), obj)).length + ((rx3[]) spannable2.getSpans(i4, charSequence2.length(), obj2)).length;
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
                    Boolean E = kea.B(i20).E(e97Var2, todoItem);
                    kd2 kd2Var9 = new kd2(ld2Var);
                    kd2Var9.q = kd2Var != null ? kd2Var.q : null;
                    if (kd2Var != null) {
                        kd2Var9.v = kd2Var.v;
                        Y = kd2Var.w;
                        kd2Var9.w = Y;
                        bool = E;
                    } else {
                        int a22 = ld2Var.a2(lvb.i6);
                        kd2Var9.v = a22;
                        bool = E;
                        Y = lvb.Y(a22, 0, 0);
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
                        kd2Var9.y = new pc0();
                    }
                    if (kd2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(ld2Var);
                        kd2Var9.z = imageReceiver;
                        imageReceiver.q0(pl.M(20.0f));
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
                                TLObject b2 = kh7.s1(i20).b2(uh3.n(todoCompletion2.completed_by));
                                kd2Var9.y.k(b2);
                                kd2Var9.z.U(b2, kd2Var9.y, null);
                                kd2Var9.q = new asb(uh3.l(b2), 12.0f);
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
                    if (!kd2Var9.i || e97Var2.q()) {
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
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, lvb.P2, i2 - pl.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    kd2Var9.p = staticLayout7;
                    kd2Var9.r = pm.update(0, (View) ld2Var, false, kd2Var9.r, staticLayout7);
                    kd2Var9.b = pl.M(52.0f) + i52;
                    kd2Var9.c = kd2Var9.p.getHeight();
                    kd2Var9.u = false;
                    if (kd2Var != null && kd2Var.u) {
                        StaticLayout staticLayout8 = kd2Var.p;
                        kd2Var9.A = staticLayout8;
                        kd2Var9.B = pm.update(0, (View) ld2Var, false, kd2Var9.B, staticLayout8);
                        kd2Var9.C = kd2Var.b;
                        kd2Var9.D = kd2Var.c;
                    }
                    arrayList5.add(kd2Var9);
                    arrayList8.add(kd2Var9);
                    i52 = io9.v(26.66f, kd2Var9.c, i52);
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
        int M8 = ld2Var.e7 - pl.M(76.0f);
        int size12 = arrayList5.size();
        for (int i61 = 0; i61 < size12; i61++) {
            ((kd2) arrayList5.get(i61)).g = Math.max(pl.M(5.0f) / M8, r6.d / 100.0f);
        }
        ld2Var.setMessageObjectInternal(e97Var2);
        this.b = false;
        if (!ld2Var.m6 || ld2Var.u2) {
            this.b = true;
            M = pl.M(13.0f) + height;
        } else {
            M = height - pl.M(10.0f);
        }
        int M9 = pl.M(73.0f);
        int i62 = ld2Var.kb;
        ld2Var.v0 = M9 + i62 + M;
        if (ld2Var.J) {
            ld2Var.kb = i62 - pl.M(1.0f);
        }
        ld2Var.E2 = false;
        if (z9 || z6) {
            int i63 = 0;
            int i64 = 0;
            i8 = 3;
            while (i63 < 3) {
                i64 = Math.max(i64, (int) Math.ceil(lvb.M2.measureText(i63 == 0 ? ag6.L0(2131746784) : i63 == 1 ? ag6.L0(2131746830) : ag6.L0(2131747808))));
                i63++;
            }
            int extraTimeX = ld2Var.getExtraTimeX() + ld2Var.Q9 + (e97Var2.P3() ? pl.M(20.0f) : 0);
            ob9Var.getClass();
            ob9Var2 = ob9Var;
            if (ob9Var2.p && !ld2Var.y2() && extraTimeX >= ((ld2Var.e7 - pl.M(76.0f)) - i64) / 2) {
                ld2Var.v0 = pl.M(18.0f) + ld2Var.v0;
                ld2Var.E2 = true;
            }
        } else {
            ob9Var2 = ob9Var;
            i8 = 3;
        }
        ob9Var2.getClass();
        if (ob9Var2.p) {
            return;
        }
        ob9Var2.o(i2, i8);
        ld2Var.v0 = io9.v(12.0f, ob9Var2.m, ld2Var.v0);
        int extraTimeX2 = ld2Var.getExtraTimeX() + ld2Var.Q9 + (e97Var2.P3() ? pl.M(20.0f) : 0);
        if (ld2Var.y2() || extraTimeX2 < (ld2Var.e7 - pl.M(24.0f)) - ob9Var2.r) {
            return;
        }
        ld2Var.v0 = pl.M(16.0f) + ld2Var.v0;
        ob9Var2.k -= pl.M(16.0f);
    }

    public final void j(long j) {
        jd0 jd0Var;
        e97 e97Var;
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
                ld2Var.h5 = (pl.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                ld2Var.h5 = 4.0f - ((1.0f - pl.F.getInterpolation(f / 500.0f)) * (ld2Var.i5 ? 360 : rt7.s4));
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
        if (!ld2Var.u5 || ((e97Var = ld2Var.T5) != null && e97Var.L0)) {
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
            float interpolation = pl.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                ld2Var.c5 = false;
                if (ld2Var.e5 && ld2Var.f5 && (jd0Var = this.I) != null) {
                    jd0Var.d(null, false);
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
