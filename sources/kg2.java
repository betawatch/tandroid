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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kg2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ff0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final eg2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public z23 j;
    public bz8 k;
    public xx8 l;
    public ny8 m;
    public ny8 n;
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

    public kg2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new wa((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            cg2 cg2Var = (cg2) arrayList.get(i2);
            int i3 = cg2Var.d;
            if (i3 > 0) {
                cg2Var.d = i3 + 1;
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
        co coVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        ss9 ss9Var;
        eg2 eg2Var = this.a;
        sj6 sj6Var = eg2Var.A4;
        lg2 lg2Var = eg2Var.Hb;
        if ((this.d instanceof Spannable) && eg2Var.w3 != null && eg2Var.z4 == -1 && !eg2Var.Dc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (eg2Var.B4 == 1 || eg2Var.y4 != null))) {
                int x = (int) motionEvent.getX();
                int S1 = (int) eg2Var.S1(motionEvent);
                float f2 = x;
                float f3 = eg2Var.A5;
                if (f2 >= f3) {
                    float f4 = S1;
                    float f5 = eg2Var.B5;
                    if (f4 >= f5) {
                        di7 di7Var = eg2Var.w3;
                        if (f2 <= f3 + di7Var.c && f4 <= f5 + di7Var.c(lg2Var)) {
                            int i = (int) (f4 - eg2Var.B5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < eg2Var.w3.f.size() && ((ci7) eg2Var.w3.f.get(i3)).r(eg2Var.w3.f, lg2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                ci7 ci7Var = (ci7) eg2Var.w3.f.get(i2);
                                float f6 = eg2Var.A5;
                                if (ci7Var.n()) {
                                    try {
                                        f = eg2Var.w3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        tk4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - ci7Var.r(eg2Var.w3.f, lg2Var));
                                int lineForVertical = ci7Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = ci7Var.n + ci7Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = ci7Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + ci7Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ktc.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, co.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof itc) || itc.h) && !cn.E1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof co) {
                                                co coVar2 = eg2Var.w4;
                                                if (coVar2 == null || coVar2 != characterStyle2) {
                                                    eg2Var.u3(1);
                                                    eg2Var.w4 = (co) characterStyleArr3[0];
                                                    eg2Var.B4 = 1;
                                                }
                                            } else {
                                                wj6 wj6Var = eg2Var.x4;
                                                if (wj6Var == null || wj6Var.i != characterStyle2) {
                                                    sj6Var.l(wj6Var, true);
                                                    float[] fArr = eg2.Ee;
                                                    wj6 wj6Var2 = new wj6(characterStyleArr3[0], eg2Var.pc, f7, r, 0);
                                                    eg2Var.x4 = wj6Var2;
                                                    wj6Var2.d(l8c.u0(eg2Var.W5.a4() ? l8c.xc : l8c.we, eg2Var.pc));
                                                    if (ci7Var.M && (ss9Var = eg2Var.v8) != null) {
                                                        eg2Var.x4.d(l8c.q1(l8c.I.o() ? 0.13f : 0.1f, ss9Var.h()));
                                                    }
                                                    eg2Var.C0 = i2;
                                                    eg2Var.B0 = -1;
                                                    eg2Var.B4 = 1;
                                                    try {
                                                        lj6 b = eg2Var.x4.b();
                                                        int[] c2 = eg2.c2(spannable, eg2Var.x4.i);
                                                        int i6 = c2[0];
                                                        int i7 = ci7Var.n;
                                                        int i8 = i6 - i7;
                                                        c2[0] = i8;
                                                        c2[1] = c2[1] - i7;
                                                        b.d(ci7Var.e, i8, 0.0f);
                                                        ci7Var.e.getSelectionPath(c2[0], c2[1], b);
                                                        if (c2[1] >= ci7Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < eg2Var.w3.f.size()) {
                                                                ci7 ci7Var2 = (ci7) eg2Var.w3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = ci7Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, ktc.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        tk4.g(e, z4);
                                                                        sj6Var.a(eg2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                        eg2Var.Cc = z4;
                                                                        eg2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = ci7Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                wj6 wj6Var3 = eg2Var.x4;
                                                                if (characterStyle3 != wj6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                lj6 b2 = wj6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(ci7Var2.e, i5, ci7Var2.r(eg2Var.w3.f, lg2Var) - ci7Var.r(eg2Var.w3.f, lg2Var));
                                                                    int i12 = (c2[z3 ? 1 : 0] + ci7Var.n) - ci7Var2.n;
                                                                    ci7Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < ci7Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    tk4.g(e, z4);
                                                                    sj6Var.a(eg2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                    eg2Var.Cc = z4;
                                                                    eg2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (c2[i5] <= ci7Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                ci7 ci7Var3 = (ci7) eg2Var.w3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = ci7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, ktc.class);
                                                                } else {
                                                                    int i16 = ci7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                wj6 wj6Var4 = eg2Var.x4;
                                                                if (characterStyle4 != wj6Var4.i) {
                                                                    break;
                                                                }
                                                                lj6 b3 = wj6Var4.b();
                                                                i13 -= ci7Var3.w;
                                                                int i17 = c2[0];
                                                                int i18 = ci7Var.n;
                                                                int i19 = ci7Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (c2[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(ci7Var3.e, i20, i13);
                                                                ci7Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > ci7Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    sj6Var.a(eg2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                    eg2Var.Cc = z4;
                                                    eg2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            eg2Var.Cc = z4;
                                            eg2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof co) && (coVar = eg2Var.w4) == characterStyle5) {
                                            if (eg2Var.rb.y1(coVar)) {
                                                z = true;
                                                try {
                                                    eg2Var.u3(1);
                                                    eg2Var.w4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    tk4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            eg2Var.u3(1);
                                            eg2Var.w4 = null;
                                        } else {
                                            wj6 wj6Var5 = eg2Var.x4;
                                            if (wj6Var5 != null && characterStyle5 == (characterStyle = wj6Var5.i)) {
                                                eg2Var.rb.H(eg2Var, characterStyle, false);
                                                eg2Var.u3(1);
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
                eg2Var.u3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                eg2Var.y4 = null;
                eg2Var.r3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        eg2 eg2Var = this.a;
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var != null) {
            TLRPC.MessageMedia q1 = fi7.q1(fi7Var);
            if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
                byte b = 0;
                if (eg2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), eg2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = eg2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = eg2Var.c5;
                boolean z4 = (z3 || eg2Var.d5 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || eg2Var.d5 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = xo6.M0(2131746738, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = xo6.M0(2131746717, null);
                        b = 83;
                    } else if (!eg2Var.p6 && z6 && ((z3 && (!this.v || this.w)) || (eg2Var.d5 && pollResults.total_voters != 0))) {
                        charSequence = xo6.a0(null, null, 2131746666, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = xo6.a0(null, null, 2131746666, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (fi7Var.M0) {
                    charSequence = cn.J2(xo6.M0(2131746672, null), false, -cn.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = cn.H2(xo6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        bz8 bz8Var = new bz8(eg2Var, eg2Var.pc);
                        this.k = bz8Var;
                        bz8Var.setCallback(eg2Var);
                        bz8Var.a.setCallback(eg2Var);
                        bz8Var.d.setCallback(eg2Var);
                    }
                    eg2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    eg2Var.x2 = true;
                    eg2Var.B2 = b;
                    eg2Var.y0();
                }
                eg2Var.X(z);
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
        eg2 eg2Var;
        boolean z;
        xf2 xf2Var;
        int i;
        xx8 xx8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        eg2 eg2Var2 = this.a;
        sj6 sj6Var = eg2Var2.A4;
        int[] iArr2 = eg2Var2.Q2;
        int[] iArr3 = eg2Var2.O2;
        Drawable[] drawableArr = eg2Var2.M2;
        ArrayList arrayList = eg2Var2.W4;
        fi7 fi7Var = eg2Var2.W5;
        int i6 = 0;
        if (fi7Var.T == 0 && (((!eg2Var2.f5 && !eg2Var2.h5) || fi7Var.O4()) && !arrayList.isEmpty())) {
            fi7 fi7Var2 = eg2Var2.W5;
            if (fi7Var2.D == 17 && fi7Var2.B4()) {
                int x = (int) motionEvent.getX();
                int S1 = (int) eg2Var2.S1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((eg2Var2.o5 == -1 && !eg2Var2.w5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, S1);
                        return false;
                    }
                    if (eg2Var2.z5 != -1) {
                        eg2Var2.playSoundEffect(0);
                        if (eg2Var2.W5 != null && (xf2Var = eg2Var2.rb) != null && eg2Var2.z5 == 0) {
                            xf2Var.i2(eg2Var2);
                        }
                        eg2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    if (eg2Var2.E5) {
                        eg2Var2.playSoundEffect(0);
                        eg2Var2.G0();
                        eg2Var2.E5 = false;
                        h();
                        return false;
                    }
                    if (eg2Var2.w5) {
                        eg2Var2.playSoundEffect(0);
                        eg2Var2.G0();
                        eg2Var2.w5 = false;
                        eg2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    wj6 wj6Var = eg2Var2.x4;
                    if (wj6Var != null) {
                        CharacterStyle characterStyle = wj6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            eg2Var2.rb.H(eg2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(eg2Var2);
                        }
                        eg2Var2.u3(4);
                        return false;
                    }
                    if (eg2Var2.o5 == -1) {
                        return false;
                    }
                    eg2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        cg2 cg2Var = (cg2) arrayList.get(eg2Var2.o5);
                        ImageReceiver imageReceiver = cg2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = cg2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = cg2Var.s.unshuffled_index;
                        xf2 xf2Var2 = eg2Var2.rb;
                        if (xf2Var2 != null) {
                            xf2Var2.o(eg2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (eg2Var2.W5.r1) {
                        Toast.makeText(eg2Var2.getContext(), xo6.M0(eg2Var2.W5.O4() ? 2131748129 : 2131748127, null), 1).show();
                    } else {
                        cg2 cg2Var2 = (cg2) arrayList.get(eg2Var2.o5);
                        TLRPC.PollAnswer pollAnswer2 = cg2Var2.s;
                        if (eg2Var2.c5 || eg2Var2.d5) {
                            new ArrayList().add(pollAnswer2);
                            eg2Var2.rb.p0(eg2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                eg2Var = eg2Var2;
                                eg2Var2.rb.Z0(eg2Var, arrayList2, cg2Var2.j, cn.M(50.0f) + cg2Var2.a, eg2Var2.tb + cg2Var2.b);
                            } else {
                                TLRPC.Poll poll = eg2Var2.p5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = eg2Var2.o5;
                                    eg2Var2.j5 = i8;
                                    eg2Var2.f5 = true;
                                    eg2Var2.n5 = 0.0f;
                                    eg2Var2.l5 = true;
                                    eg2Var2.k5 = 360.0f;
                                    eg2Var2.m5 = false;
                                    if (cg2Var2.t != null) {
                                        eg2Var2.f4(i8, true);
                                    } else {
                                        eg2Var2.g5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        eg2Var = eg2Var2;
                                        eg2Var2.rb.Z0(eg2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = eg2Var2.W5.x1.contains(pollAnswer2);
                                    fi7 fi7Var3 = eg2Var2.W5;
                                    if (contains) {
                                        fi7Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        eg2Var2.n7[eg2Var2.o5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        fi7Var3.x1.add(pollAnswer2);
                                        eg2Var2.n7[eg2Var2.o5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            eg2Var2 = eg2Var;
                        }
                    }
                    eg2Var2.o5 = -1;
                    eg2Var2.invalidate();
                    return false;
                }
                eg2Var2.o5 = -1;
                eg2Var2.w5 = false;
                eg2Var2.z5 = -1;
                eg2Var2.E5 = false;
                eg2Var2.u3(4);
                int i9 = eg2Var2.C5;
                if (i9 != -1 && eg2Var2.D5 != -1 && Math.abs(x - i9) < cn.M(20.0f) && Math.abs(S1 - eg2Var2.D5) < cn.M(20.0f)) {
                    eg2Var2.E5 = true;
                    h();
                    eg2Var2.invalidate();
                    return true;
                }
                if (eg2Var2.x5 && (i4 = eg2Var2.u5) != -1 && x >= i4 && x <= cn.M(40.0f) + i4 && S1 >= (i5 = eg2Var2.v5) && S1 <= cn.M(40.0f) + i5) {
                    eg2Var2.w5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(eg2Var2.u5 - cn.M(8.0f), eg2Var2.v5 - cn.M(8.0f), cn.M(32.0f) + eg2Var2.u5, cn.M(32.0f) + eg2Var2.v5);
                        drawableArr[0].setHotspot(x, S1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    eg2Var2.invalidate();
                    return true;
                }
                if (eg2Var2.W5.M0) {
                    h();
                    eg2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    cg2 cg2Var3 = (cg2) arrayList.get(i10);
                    int M = (cg2Var3.b + eg2Var2.tb) - cn.M(13.0f);
                    StaticLayout staticLayout = cg2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = cg2Var3.m;
                        if (f >= f2) {
                            float f3 = S1;
                            float f4 = cg2Var3.n;
                            if (f3 >= f4 && !eg2Var2.W5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = S1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= cg2Var3.p.getHeight()) {
                                    int lineForVertical = cg2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = cg2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = cg2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + cg2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) cg2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof itc) || itc.h) && !cn.E1())) {
                                            wj6 wj6Var2 = eg2Var2.x4;
                                            if (wj6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    tk4.g(e, z2);
                                                    i3 = cg2Var3.a;
                                                    if (x >= i3) {
                                                        if (S1 > cn.M(26.0f) + M + cg2Var3.c) {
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
                                                    tk4.g(e, z2);
                                                    i3 = cg2Var3.a;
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
                                            sj6Var.l(wj6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            h8c h8cVar = eg2Var2.pc;
                                            float[] fArr = eg2.Ee;
                                            wj6 wj6Var3 = new wj6(clickableSpan, h8cVar, f, f3, 0);
                                            eg2Var2.x4 = wj6Var3;
                                            wj6Var3.d(l8c.u0(eg2Var2.W5.a4() ? l8c.xc : l8c.we, eg2Var2.pc));
                                            eg2Var2.B0 = i10;
                                            eg2Var2.B4 = 4;
                                            eg2Var2.q();
                                            try {
                                                lj6 b = eg2Var2.x4.b();
                                                int[] c2 = eg2.c2(spannable, eg2Var2.x4.i);
                                                b.d(cg2Var3.p, c2[i], 0.0f);
                                                cg2Var3.p.getSelectionPath(c2[i], c2[1], b);
                                            } catch (Exception e4) {
                                                tk4.g(e4, true);
                                            }
                                            sj6Var.a(eg2Var2.x4, 4);
                                            try {
                                                eg2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                tk4.g(e, z2);
                                                i3 = cg2Var3.a;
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
                    i3 = cg2Var3.a;
                    if (x >= i3 && x <= (i3 + eg2Var2.j7) - cn.M(31.0f) && S1 >= M) {
                        if (S1 > cn.M(26.0f) + M + cg2Var3.c) {
                            eg2Var2.o5 = i10;
                            ly8 ly8Var = cg2Var3.x;
                            boolean z5 = (ly8Var == null || !ly8Var.h || x <= (cg2Var3.a + eg2Var2.j7) - cn.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                cg2Var3.w.setHotspot(x, S1);
                                cg2Var3.w.setState(iArr2);
                                eg2Var2.invalidate();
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
                if (!z4 && this.s && (xx8Var = this.l) != null) {
                    l4a l4aVar = xx8Var.a;
                    if (xx8Var.getBounds().contains(x, S1)) {
                        l4aVar.setHotspot(x, S1);
                        l4aVar.setState(xx8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    eg2Var2.z5 = i2;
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
        ny8 ny8Var;
        ny8 ny8Var2;
        eg2 eg2Var = this.a;
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var != null && fi7Var.D == 17 && !fi7Var.z4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int S1 = (int) eg2Var.S1(motionEvent);
            ny8 ny8Var3 = this.m;
            if (ny8Var3 != null) {
                if (ny8Var3.b0 && ny8Var3.a.f && ny8Var3.O.e(x - ny8Var3.P, S1 - ny8Var3.Q, action)) {
                    if (action == 0) {
                        eg2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    eg2Var.j1 = true;
                    eg2Var.invalidate();
                    return true;
                }
                ny8 ny8Var4 = this.m;
                if ((ny8Var4.b0 || ny8Var4.a0) && ny8Var4.h(x, S1, action)) {
                    eg2Var.j1 = true;
                    eg2Var.invalidate();
                    return true;
                }
            }
            if (eg2Var.W5.L0 && (ny8Var2 = this.n) != null) {
                if (ny8Var2.b0 && ny8Var2.a.f && ny8Var2.O.e(x - ny8Var2.P, S1 - ny8Var2.Q, action)) {
                    if (action == 0) {
                        eg2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    eg2Var.j1 = true;
                    eg2Var.invalidate();
                    return true;
                }
                ny8 ny8Var5 = this.n;
                if ((ny8Var5.b0 || ny8Var5.a0) && ny8Var5.h(x, S1, action)) {
                    eg2Var.j1 = true;
                    eg2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                ny8 ny8Var6 = this.m;
                if (ny8Var6 != null && ny8Var6.W && ny8Var6.getBounds().contains(x, S1)) {
                    this.G = (byte) -2;
                    eg2Var.invalidate();
                    return true;
                }
                if (eg2Var.W5.L0 && (ny8Var = this.n) != null && ny8Var.W && ny8Var.getBounds().contains(x, S1)) {
                    this.G = (byte) -3;
                    eg2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                eg2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    ny8 ny8Var7 = this.m;
                    ImageReceiver imageReceiver = ny8Var7.b;
                    TLRPC.MessageMedia messageMedia = ny8Var7.X;
                    xf2 xf2Var = eg2Var.rb;
                    if (xf2Var != null) {
                        xf2Var.o(eg2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    ny8 ny8Var8 = this.n;
                    ImageReceiver imageReceiver2 = ny8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = ny8Var8.X;
                    xf2 xf2Var2 = eg2Var.rb;
                    if (xf2Var2 != null) {
                        xf2Var2.o(eg2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                eg2Var.invalidate();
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
        eg2 eg2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = eg2Var.n7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = eg2Var.n7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new ff0(eg2Var.g6, eg2Var, cn.M(16.0f), cn.M(7.0f), cn.O(1.0f));
                return;
            }
            return;
        }
        eg2Var.n7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = eg2Var.n7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, eg2Var.pc, eg2Var);
            eg2Var.n7[i3].k(false);
            eg2Var.n7[i3].j(true);
            eg2Var.n7[i3].d(9);
            i3++;
        }
        if (this.I != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x06ff, code lost:
    
        if (r64.y != r3) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x10cb, code lost:
    
        if (r42 == false) goto L647;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x093d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0cf9  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0d82  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0e56  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0eab  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0ec6  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x102d  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x103d  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x106a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x1081  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x1093  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x109f  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x10cf  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x10df  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x10f4  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x1104  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x111f  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x112f  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x1142  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x114a  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x1170  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x11d0  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x1173  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x1132  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x1125  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x1107  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x10f8  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x10bf  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x1096  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x1084  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x1052  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0fa3  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0e6d  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0e23  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0d7a  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x1205 A[EDGE_INSN: B:589:0x1205->B:590:0x1205 BREAK  A[LOOP:0: B:232:0x0924->B:246:0x11ef], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:592:0x1218  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x1244  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x1346  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x134b  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x1365  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x136b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x1539  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x1541  */
    /* JADX WARN: Removed duplicated region for block: B:714:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:724:0x1449  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x1368  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x1350  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x1257  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x123f  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:792:0x03b4  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas) {
        int e2;
        int e22;
        int e23;
        float f;
        float f2;
        int i;
        int i2;
        float f3;
        int M;
        int compactAvatarColumnWidth;
        int M2;
        float f4;
        boolean z;
        float f5;
        int i3;
        int i4;
        long j;
        int i5;
        eg2 eg2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f6;
        lg2 lg2Var;
        ArrayList arrayList;
        int[] iArr;
        int i7;
        ny8 ny8Var;
        int i8;
        int i9;
        float f7;
        float f8;
        ?? r12;
        float f9;
        int i10;
        int i11;
        int i12;
        float f10;
        int i13;
        long j2;
        boolean O4;
        float f11;
        int i14;
        int max;
        int i15;
        ArrayList arrayList2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z2;
        float f12;
        float f13;
        gj9 gj9Var;
        fh7 fh7Var;
        bz8 bz8Var;
        jp jpVar;
        byte[] bArr;
        TLRPC.PollAnswer pollAnswer;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        float f14;
        int i28;
        int i29;
        int i30;
        float f15;
        long j3;
        ArrayList arrayList3;
        int i31;
        int i32;
        Canvas canvas2;
        int i33;
        RectF rectF2;
        int i34;
        int i35;
        Canvas canvas3;
        int i36;
        int i37;
        int i38;
        float f16;
        int i39;
        StaticLayout staticLayout;
        TLRPC.Poll poll;
        CheckBoxBase checkBoxBase;
        ly8 ly8Var;
        CheckBoxBase checkBoxBase2;
        byte[] bArr2;
        int i40;
        TLRPC.Poll poll2;
        float f17;
        float M3;
        int extraTextX;
        float f18;
        float f19;
        Canvas canvas4 = canvas;
        eg2 eg2Var2 = this.a;
        ArrayList arrayList4 = eg2Var2.W4;
        int[] iArr2 = eg2Var2.O2;
        Drawable[] drawableArr2 = eg2Var2.M2;
        RectF rectF3 = eg2Var2.i4;
        lg2 lg2Var2 = eg2Var2.Hb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (eg2Var2.W5.a4()) {
            e2 = eg2Var2.e2(l8c.Qc);
            e22 = eg2Var2.e2(eg2Var2.J2() ? l8c.Yb : l8c.dc);
            e23 = eg2Var2.e2(l8c.Sc);
        } else {
            e2 = eg2Var2.e2(l8c.Pc);
            e22 = eg2Var2.e2(eg2Var2.J2() ? l8c.Zd : l8c.Yd);
            e23 = eg2Var2.e2(l8c.Rc);
        }
        l8c.I2.setColor(e2);
        TextPaint textPaint = l8c.J2;
        textPaint.linkColor = e23;
        textPaint.setColor(e2);
        l8c.G2.setColor(e2);
        l8c.N2.setColor(e22);
        l8c.z2.setColor(e22);
        l8c.C2.setColor(e22);
        canvas4.save();
        int i41 = eg2Var2.W5.L0 ? this.g : 0;
        if (lg2Var2.k3) {
            float f20 = i41;
            f = cn.V1(lg2Var2.j3 ? this.g : 0.0f, f20, lg2Var2.N1);
            float f21 = f - f20;
            canvas4.translate(0.0f, f21);
            f2 = f21;
        } else {
            f = i41;
            f2 = 0.0f;
        }
        float f22 = f2;
        if (lg2Var2.I2) {
            int i42 = eg2Var2.tb;
            i = e2;
            i2 = e22;
            f3 = 0.0f;
            canvas4.translate(0.0f, cn.Y1(lg2Var2.N1, lg2Var2.J2, i42) + (-i42));
        } else {
            i = e2;
            i2 = e22;
            if (lg2Var2.w2) {
                float f23 = eg2Var2.tb;
                float f24 = lg2Var2.N1;
                float z3 = rl4.z(1.0f, f24, lg2Var2.x2, f23 * f24);
                if (eg2Var2.W5.B5()) {
                    z3 -= eg2Var2.tb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, z3);
            } else {
                f3 = 0.0f;
            }
        }
        if (lg2Var2.x0) {
            canvas4.translate(f3, lg2Var2.k0);
        }
        if (!eg2Var2.W5.a4()) {
            if (eg2Var2.g7) {
                M2 = cn.M(91.0f);
            } else if (eg2Var2.n3()) {
                M2 = cn.M(68.0f);
            } else {
                M = cn.M(20.0f);
                compactAvatarColumnWidth = eg2Var2.getCompactAvatarColumnWidth();
            }
            f4 = M2;
            z = lg2Var2.x0;
            if (z) {
                f4 += lg2Var2.h0;
            }
            f5 = f4;
            float f25 = eg2Var2.j7;
            if (z) {
                f25 += lg2Var2.i0 - lg2Var2.h0;
            }
            float f26 = f25;
            int M4 = (int) (f5 - cn.M(9.0f));
            float f27 = f5 + f26;
            int M5 = (int) (f27 - cn.M(22.0f));
            if (f <= cn.M(8.0f)) {
                if (eg2Var2.v8 == null) {
                    eg2Var2.v8 = new ss9(eg2Var2);
                }
                RectF rectF4 = cn.P;
                rectF4.set(0.0f, cn.M(5.0f), f26 - cn.M(33.0f), f - cn.M(3.0f));
                rectF4.offset(f5 + cn.M(1.0f), ((((cn.M(10.0f) + eg2Var2.tb) + this.q) + eg2Var2.A3) + i41) - f);
                eg2Var2.v8.a(eg2Var2.W5, eg2Var2.Ia, eg2Var2.Ja, eg2Var2.pc, 3);
                int i43 = e23;
                i5 = i41;
                int i44 = i2;
                iArr = iArr2;
                drawableArr = drawableArr2;
                i4 = M5;
                j = j4;
                int i45 = i;
                eg2Var2.v8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
                canvas4 = canvas;
                eg2Var2.v8.f(canvas4, rectF4, 1.0f);
                if (eg2Var2.w3 != null) {
                    int color = l8c.U2.getColor();
                    l8c.U2.setColor(i45);
                    canvas4.save();
                    canvas4.clipRect(rectF4);
                    ny8 ny8Var2 = this.n;
                    if (ny8Var2 != null && ny8Var2.W) {
                        int M6 = cn.M(10.0f) + ((int) rectF4.left);
                        int M7 = (((int) (rectF4.top + (this.g - cn.M(8.0f)))) - this.f) - cn.M(8.0f);
                        this.n.setBounds(M6, M7, this.e + M6, this.f + M7);
                        this.n.b(eg2Var2.W5.Z3());
                        ny8 ny8Var3 = this.n;
                        eg2Var2.e2(eg2Var2.W5.Z3() ? l8c.yc : l8c.Te);
                        z4c z4cVar = ny8Var3.r;
                        if (z4cVar != null) {
                            z4cVar.m(i45);
                        }
                        z4c z4cVar2 = ny8Var3.s;
                        if (z4cVar2 != null) {
                            z4cVar2.m(i44);
                        }
                        this.n.draw(canvas4);
                    }
                    if (this.c != null) {
                        int color2 = l8c.S2.getColor();
                        l8c.S2.setColor(eg2Var2.v8.h());
                        canvas4.save();
                        canvas4.translate(rectF4.left + cn.M(10.0f), rectF4.top + cn.M(6.0f));
                        this.c.draw(canvas4);
                        canvas4.restore();
                        l8c.S2.setColor(color2);
                        if (this.h != null) {
                            if (this.i != eg2Var2.v8.h()) {
                                this.i = eg2Var2.v8.h();
                                this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                            }
                            eg2Var2.C5 = ((int) rectF4.right) - cn.M(16.33f);
                            eg2Var2.D5 = cn.M(16.33f) + ((int) rectF4.top);
                            canvas4.save();
                            canvas4.scale(0.85f, 0.85f, eg2Var2.C5, eg2Var2.D5);
                            int z4 = ds1.z(2, eg2Var2.C5, this.h);
                            int y = ds1.y(2, eg2Var2.D5, this.h);
                            Drawable drawable = this.h;
                            drawable.setBounds(z4, y, drawable.getIntrinsicWidth() + z4, this.h.getIntrinsicHeight() + y);
                            this.h.draw(canvas4);
                            canvas4.restore();
                        }
                    }
                    l8c.V2.setColor(l8c.U2.getColor());
                    l8c.V2.linkColor = i43;
                    float M8 = rectF4.left + cn.M(10.0f);
                    eg2Var2.A5 = M8;
                    float M9 = rectF4.top + cn.M(25.0f);
                    eg2Var2.B5 = M9;
                    di7 di7Var = eg2Var2.w3;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    lg2Var = lg2Var2;
                    i = i45;
                    f6 = 1.0f;
                    arrayList = arrayList4;
                    eg2Var2.g1(M8, M9, canvas, di7Var.f, di7Var.e, true, 1.0f, true, false, false, true);
                    float M10 = rectF4.left + cn.M(10.0f);
                    float M11 = rectF4.top + cn.M(25.0f);
                    di7 di7Var2 = eg2Var2.w3;
                    eg2Var2.J0(M10, M11, canvas, di7Var2.f, eg2Var2.db, true, 1.0f, di7Var2.e, true);
                    eg2Var = eg2Var2;
                    canvas4 = canvas;
                    canvas4.restore();
                    l8c.U2.setColor(color);
                } else {
                    f6 = 1.0f;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    lg2Var = lg2Var2;
                    i = i45;
                    arrayList = arrayList4;
                    eg2Var = eg2Var2;
                }
            } else {
                i3 = M4;
                i4 = M5;
                j = j4;
                i5 = i41;
                eg2Var = eg2Var2;
                drawableArr = drawableArr2;
                rectF = rectF3;
                i6 = i2;
                f6 = 1.0f;
                lg2Var = lg2Var2;
                arrayList = arrayList4;
                iArr = iArr2;
            }
            if (eg2Var.r2 == null) {
                canvas4.save();
                canvas4.translate(f5 + eg2Var.getExtraTextX(), cn.M(15.0f) + eg2Var.tb + this.q + eg2Var.A3 + i5);
                int alpha = l8c.I2.getAlpha();
                if (lg2Var.n3 != null) {
                    l8c.I2.setAlpha((int) (lg2Var.N1 * alpha));
                }
                eg2Var.r2.draw(canvas4);
                StaticLayout staticLayout2 = eg2Var.r2;
                co.drawAnimatedEmojis(canvas4, staticLayout2, eg2Var.cb, 0.0f, null, 0.0f, 0.0f, 0.0f, lg2Var.n3 != null ? lg2Var.N1 : f6, eg2Var.O1(1, staticLayout2.getPaint().getColor()));
                if (lg2Var.n3 != null) {
                    l8c.I2.setAlpha(alpha);
                }
                int height = eg2Var.r2.getHeight();
                if (lg2Var.n3 != null) {
                    l8c.I2.setAlpha((int) ((f6 - lg2Var.N1) * alpha));
                    lg2Var.n3.draw(canvas4);
                    l8c.I2.setAlpha(alpha);
                    StaticLayout staticLayout3 = lg2Var.n3;
                    co.drawAnimatedEmojis(canvas4, staticLayout3, lg2Var.o3, 0.0f, null, 0.0f, 0.0f, 0.0f, f6 - lg2Var.N1, eg2Var.O1(1, staticLayout3.getPaint().getColor()));
                    i7 = cn.Y1(lg2Var.N1, lg2Var.n3.getHeight(), height);
                } else {
                    i7 = height;
                }
                canvas4.restore();
            } else {
                i7 = 0;
            }
            ny8Var = this.m;
            if (ny8Var == null && ny8Var.W) {
                int M12 = (cn.M(eg2Var.tb > 0 ? 11.0f : 5.0f) + eg2Var.tb) - ((int) f22);
                f7 = f5;
                int M13 = cn.M(2.0f) + (((int) f7) - cn.M(9.0f));
                this.m.setBounds(M13, M12, this.o + M13, this.p + M12);
                this.m.b(eg2Var.W5.Z3());
                ny8 ny8Var4 = this.m;
                eg2Var.e2(eg2Var.W5.Z3() ? l8c.yc : l8c.Te);
                z4c z4cVar3 = ny8Var4.r;
                i9 = i;
                if (z4cVar3 != null) {
                    z4cVar3.m(i9);
                }
                z4c z4cVar4 = ny8Var4.s;
                i8 = i6;
                if (z4cVar4 != null) {
                    z4cVar4.m(i8);
                }
                this.m.draw(canvas4);
            } else {
                i8 = i6;
                i9 = i;
                f7 = f5;
            }
            int M14 = cn.M(20.0f) + i7 + eg2Var.tb + this.q + eg2Var.A3 + i5;
            if (eg2Var.k3 == null) {
                canvas4.save();
                canvas4.translate(eg2Var.m3 + f7 + eg2Var.getExtraTextX(), M14);
                eg2Var.k3.draw(canvas4);
                canvas4.restore();
                TLRPC.MessageMedia r1 = fi7.r1(eg2Var.W5.k);
                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
                    if (!tL_messageMediaPoll.poll.quiz || (!(eg2Var.c5 || eg2Var.d5 || eg2Var.e5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                        f8 = 2.0f;
                        f9 = 0.3f;
                        i10 = 2;
                        eg2Var.u5 = -1;
                    } else {
                        Drawable f28 = eg2Var.f2(eg2Var.W5.a4() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                        if (eg2Var.f5) {
                            f28.setAlpha((int) (this.r * 255.0f));
                        } else {
                            f28.setAlpha(j38.d4);
                        }
                        eg2Var.u5 = (int) (((f27 - cn.M(23.0f)) - f28.getIntrinsicWidth()) - cn.M(8.0f));
                        eg2Var.v5 = M14 - cn.M(6.0f);
                        int w = ds1.w(2, eg2Var.u5, f28);
                        f9 = 0.3f;
                        int j5 = ds1.j(2, eg2Var.v5, f28);
                        i10 = 2;
                        if (eg2Var.x5) {
                            float f29 = eg2Var.y5;
                            if (f29 < f6) {
                                f8 = 2.0f;
                                f19 = up.a.getInterpolation(f29);
                                int intrinsicWidth = ((int) (f28.getIntrinsicWidth() * f19)) / 2;
                                int intrinsicHeight = ((int) (f28.getIntrinsicHeight() * f19)) / 2;
                                f28.setBounds(w - intrinsicWidth, j5 - intrinsicHeight, w + intrinsicWidth, j5 + intrinsicHeight);
                                f28.draw(canvas4);
                            }
                        }
                        f8 = 2.0f;
                        f19 = eg2Var.y5;
                        int intrinsicWidth2 = ((int) (f28.getIntrinsicWidth() * f19)) / 2;
                        int intrinsicHeight2 = ((int) (f28.getIntrinsicHeight() * f19)) / 2;
                        f28.setBounds(w - intrinsicWidth2, j5 - intrinsicHeight2, w + intrinsicWidth2, j5 + intrinsicHeight2);
                        f28.draw(canvas4);
                    }
                } else {
                    f8 = 2.0f;
                    f9 = 0.3f;
                    i10 = 2;
                    eg2Var.u5 = -1;
                }
                if (this.I == null || eg2Var.p6) {
                    r12 = 0;
                } else {
                    r12 = 0;
                    int ceil = (int) Math.ceil(eg2Var.k3.getLineLeft(0));
                    int i46 = eg2Var.m3;
                    if (i46 == 0 && ceil == 0) {
                        f18 = ((int) Math.ceil(eg2Var.k3.getLineWidth(0))) + f7 + cn.M(7.0f) + eg2Var.getExtraTextX();
                    } else {
                        if (i46 != 0) {
                            M3 = (i46 + f7) - cn.M(23.0f);
                            extraTextX = eg2Var.getExtraTextX();
                        } else {
                            M3 = (ceil + f7) - cn.M(23.0f);
                            extraTextX = eg2Var.getExtraTextX();
                        }
                        f18 = M3 - extraTextX;
                    }
                    if (eg2Var.i5 && this.C) {
                        ff0 ff0Var = this.I;
                        boolean z5 = eg2Var.h5;
                        float f30 = this.r;
                        if (z5) {
                            f30 = (f6 - f30) / f9;
                        }
                        ff0Var.setAlpha((int) (qhf.a(f30, 0.0f, f6) * 255.0f));
                    } else {
                        this.I.setAlpha(j38.d4);
                    }
                    this.I.setBounds((int) f18, M14 - cn.M(1.0f), (int) (this.I.c.d.f.a + f18), cn.M(16.0f) + (M14 - cn.M(1.0f)));
                    ff0 ff0Var2 = this.I;
                    Paint paint = eg2Var.T6.c;
                    ff0Var2.c(canvas4);
                }
            } else {
                f8 = 2.0f;
                r12 = 0;
                f9 = 0.3f;
                i10 = 2;
            }
            if (((!eg2Var.d5 || eg2Var.c5 || eg2Var.e5) && !eg2Var.f5) || (poll2 = eg2Var.p5) == null || !poll2.quiz || poll2.close_period == 0 || !eg2Var.p6) {
                i11 = i9;
                i12 = i8;
                f10 = 13.0f;
                i13 = -1;
                j2 = j;
            } else {
                i12 = i8;
                long max2 = Math.max(0L, (eg2Var.p5.close_date * 1000) - ConnectionsManager.getInstance(eg2Var.g6).getCurrentTimeMillis());
                i11 = i9;
                if (this.z != null) {
                    f17 = 1000.0f;
                } else {
                    f17 = 1000.0f;
                }
                this.z = cn.i0((int) Math.ceil(max2 / f17), r12);
                this.A = (int) Math.ceil(l8c.N2.measureText(r6));
                this.y = max2;
                if (max2 <= 0 && !eg2Var.d5) {
                    if (eg2Var.W5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                        eg2Var.W5.w0 = 0L;
                    }
                    eg2Var.rb.a2();
                }
                int M15 = (eg2Var.T6.getBounds().right - this.A) - cn.M(eg2Var.W5.a4() ? 40.0f : 34.0f);
                if (max2 <= 5000) {
                    l8c.N2.setColor(eg2Var.e2(eg2Var.W5.a4() ? l8c.ba : l8c.aa));
                }
                if (this.B) {
                    l8c.N2.setAlpha((int) ((1.0f - this.r) * 255.0f));
                }
                float f31 = f17;
                canvas4.drawText(this.z, M15, cn.M(11.0f) + M14, l8c.N2);
                l8c.X1.setColor(l8c.N2.getColor());
                int w2 = dg9.w(13.0f, this.A, M15);
                int M16 = cn.M(5.1f);
                int M17 = cn.M(6.0f) + M14;
                if (max2 <= 60000) {
                    f10 = 13.0f;
                    RectF rectF5 = rectF;
                    rectF5.set(w2 - M16, M17 - M16, w2 + M16, M16 + M17);
                    float min = (max2 / (Math.min(60, eg2Var.p5.close_period) * f31)) * (-360.0f);
                    i13 = -1;
                    canvas4.drawArc(rectF5, -90.0f, min, false, l8c.X1);
                    eg2Var.s5.a(min, eg2Var.f5 ? 1.0f - this.r : 1.0f, canvas, l8c.X1, rectF5);
                    canvas4 = canvas;
                    rectF = rectF5;
                } else {
                    f10 = 13.0f;
                    i13 = -1;
                    canvas4.drawCircle(w2, M17, M16, l8c.X1);
                }
                if (max2 > 60000 || this.H != 0.0f) {
                    l8c.X1.setAlpha((int) (this.H * 255.0f));
                    float f32 = w2;
                    canvas4.drawLine(f32 - (cn.M(2.1f) * this.H), M17 - cn.M(7.5f), (cn.M(2.1f) * this.H) + f32, M17 - cn.M(7.5f), l8c.X1);
                    float f33 = M17;
                    canvas4 = canvas;
                    canvas4.drawLine(f32, f33 - (cn.M(3.0f) * this.H), f32, f33, l8c.X1);
                    if (max2 <= 60000) {
                        j2 = j;
                        float f34 = this.H - (j2 / 180.0f);
                        this.H = f34;
                        if (f34 < 0.0f) {
                            this.H = 0.0f;
                        }
                        eg2Var.invalidate();
                    }
                }
                j2 = j;
                eg2Var.invalidate();
            }
            if (drawableArr[r12] != null && ((i40 = iArr[r12]) == 1 || i40 == 3)) {
                if (i40 == 3) {
                    canvas4.save();
                    float f35 = eg2Var.y5;
                    canvas4.scale(f35, f35, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
                }
                drawableArr[r12].draw(canvas4);
                if (iArr[r12] == 3) {
                    canvas4.restore();
                }
            }
            O4 = eg2Var.W5.O4();
            TLRPC.Poll poll3 = eg2Var.p5;
            boolean z6 = (poll3 == null && poll3.multiple_choice) ? true : r12;
            boolean z7 = (O4 || !eg2Var.W5.q()) ? r12 : true;
            boolean z8 = (eg2Var.c5 || this.w || !this.v) ? r12 : true;
            if (this.C || z8) {
                f11 = 255.0f;
            } else {
                boolean z9 = eg2Var.h5;
                float f36 = this.r;
                if (z9) {
                    f36 = 1.0f - f36;
                }
                f11 = Math.min(f36 / f9, 1.0f) * 255.0f;
            }
            i14 = (int) f11;
            max = Math.max(eg2Var.Y4, (int) r12);
            while (true) {
                i15 = eg2Var.Z4;
                if (i15 == i13) {
                    i15 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                if (max <= Math.min(i15, arrayList.size() - 1)) {
                    break;
                }
                ArrayList arrayList5 = arrayList;
                cg2 cg2Var = (cg2) arrayList5.get(max);
                cg2Var.a = (int) f7;
                int i47 = cg2Var.b;
                int i48 = cg2Var.c;
                if (cg2Var.A != null) {
                    i47 = cn.Y1(lg2Var.N1, cg2Var.C, i47);
                    i48 = cn.Y1(lg2Var.N1, cg2Var.D, i48);
                }
                int i49 = i48;
                TLRPC.TodoItem todoItem = cg2Var.t;
                if ((todoItem == null || todoItem.id != eg2Var.i6) && (((bArr = eg2Var.k6) == null || Arrays.equals(cg2Var.s.option, bArr)) && ((pollAnswer = cg2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, eg2Var.j6)))) {
                    canvas4.save();
                    int i50 = i12;
                    int q1 = l8c.q1(0.12f, i50);
                    if (cg2Var.v != q1) {
                        l4a l4aVar = cg2Var.w;
                        cg2Var.v = q1;
                        i22 = i14;
                        l8c.G1(l4aVar, q1, false);
                    } else {
                        i22 = i14;
                    }
                    long j6 = j2;
                    cg2Var.w.setBounds((int) (f7 - cn.M(8.0f)), (eg2Var.tb + i47) - cn.M(f10), (int) (f27 - cn.M(23.0f)), cn.M(f10) + eg2Var.tb + i47 + i49);
                    cg2Var.w.draw(canvas4);
                    canvas4.restore();
                    ly8 ly8Var2 = cg2Var.x;
                    if (ly8Var2 != null) {
                        i23 = i3;
                        i25 = i4;
                        ly8Var2.setBounds(i23, (eg2Var.tb + i47) - cn.M(f10), i25, cn.M(f10) + eg2Var.tb + i47 + i49);
                        i24 = i11;
                        cg2Var.x.k(i24);
                        ly8 ly8Var3 = cg2Var.x;
                        Paint paint2 = eg2Var.T6.c;
                        ly8Var3.c(canvas4);
                    } else {
                        i23 = i3;
                        i24 = i11;
                        i25 = i4;
                    }
                    canvas4.save();
                    cg2Var.m = cn.M(z7 ? 48.0f : 35.0f) + f7;
                    cg2Var.n = eg2Var.tb + i47;
                    canvas4.translate(cn.M(z7 ? 48.0f : 35.0f) + f7, i47 + eg2Var.tb);
                    if (lg2Var.x0) {
                        canvas4.translate(0.0f, lg2Var.k0);
                    }
                    int alpha2 = l8c.J2.getAlpha();
                    if (cg2Var.A != null) {
                        i26 = alpha2;
                        l8c.J2.setAlpha((int) (alpha2 * lg2Var.N1));
                    } else {
                        i26 = alpha2;
                    }
                    canvas4.save();
                    if (O4 && z7 && cg2Var.q != null && (checkBoxBase2 = eg2Var.n7[max]) != null) {
                        float progress = checkBoxBase2.getProgress();
                        canvas4.translate(0.0f, (-cn.M(7.66f)) * progress);
                        cg2Var.n = ((-cn.M(7.66f)) * progress) + cg2Var.n;
                    }
                    if (max == eg2Var.B0 && eg2Var.A4.h(canvas4, 4)) {
                        eg2Var.invalidate();
                    }
                    if (cg2Var.o && (ly8Var = cg2Var.x) != null) {
                        canvas4.translate(-ly8Var.d(cn.M(7.0f)), 0.0f);
                    }
                    cg2Var.p.draw(canvas4);
                    StaticLayout staticLayout4 = cg2Var.p;
                    yn ynVar = cg2Var.r;
                    if (cg2Var.A != null) {
                        int i51 = i24;
                        f14 = lg2Var.N1;
                        i27 = i51;
                    } else {
                        i27 = i24;
                        f14 = 1.0f;
                    }
                    i28 = max;
                    i29 = i27;
                    i30 = i25;
                    f15 = f7;
                    int i52 = i26;
                    j3 = j6;
                    arrayList3 = arrayList5;
                    i31 = i23;
                    i32 = i22;
                    co.drawAnimatedEmojis(canvas, staticLayout4, ynVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f14, eg2Var.O1(1, staticLayout4.getPaint().getColor()));
                    if (cg2Var.A != null) {
                        l8c.J2.setAlpha((int) ((1.0f - lg2Var.N1) * i52));
                        cg2Var.A.draw(canvas);
                        StaticLayout staticLayout5 = cg2Var.A;
                        co.drawAnimatedEmojis(canvas, staticLayout5, cg2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - lg2Var.N1, eg2Var.O1(1, staticLayout5.getPaint().getColor()));
                        l8c.J2.setAlpha(i52);
                    }
                    canvas.restore();
                    if (O4 && z7 && cg2Var.q != null && (checkBoxBase = eg2Var.n7[i28]) != null) {
                        float progress2 = checkBoxBase.getProgress();
                        if (progress2 > 0.0f) {
                            z4c z4cVar5 = cg2Var.q;
                            z4cVar5.p = f26 - cn.M(8.0f);
                            z4cVar5.c(0.0f, (cg2Var.q.h() / f8) + (cg2Var.p.getHeight() - cn.M(6.0f)), progress2, i50, canvas);
                            i33 = i50;
                            canvas2 = canvas;
                            l8c.J2.setAlpha(i52);
                            if (!O4 || ((!eg2Var.c5 || (!this.w && this.v)) && !eg2Var.d5 && !eg2Var.e5 && ((!this.x || (this.v && !this.w)) && (!this.C || z8)))) {
                                rectF2 = rectF;
                                i34 = 2;
                            } else {
                                TLRPC.Poll poll4 = eg2Var.p5;
                                if (poll4 == null || !poll4.quiz) {
                                    l8c.Q1.setColor(eg2Var.e2(eg2Var.W5.a4() ? l8c.kc : l8c.ie));
                                } else {
                                    boolean z10 = cg2Var.l;
                                    fi7 fi7Var = eg2Var.W5;
                                    int i53 = z10 ? fi7Var.a4() ? l8c.Z9 : l8c.Y9 : fi7Var.a4() ? l8c.ba : l8c.aa;
                                    if (!eg2Var.T6.l() || l8c.e1(i53)) {
                                        l8c.Q1.setColor(eg2Var.e2(i53));
                                    } else {
                                        l8c.Q1.setColor(eg2Var.e2(eg2Var.W5.a4() ? l8c.kc : l8c.ie));
                                    }
                                }
                                if (this.C && !z8) {
                                    float f37 = i32;
                                    l8c.G2.setAlpha((int) ((l8c.G2.getAlpha() / 255.0f) * f37));
                                    l8c.Q1.setAlpha((int) (f37 * (l8c.Q1.getAlpha() / 255.0f)));
                                }
                                boolean z11 = cg2Var.i || cg2Var.k || ((poll = eg2Var.p5) != null && poll.quiz && cg2Var.l && (eg2Var.c5 || eg2Var.d5 || eg2Var.e5 || (this.x && (!this.v || this.w))));
                                int i54 = cg2Var.f;
                                String format = String.format("%d%%", Integer.valueOf(qhf.b((int) Math.ceil(((cg2Var.d - i54) * this.r) + i54), 0, 100)));
                                float ceil2 = (-cn.M(6.5f)) - ((int) Math.ceil(l8c.G2.measureText(format)));
                                float M18 = cn.M(14.0f);
                                if (!z11 || (staticLayout = cg2Var.p) == null) {
                                    i38 = 2;
                                } else {
                                    i38 = 2;
                                    if (staticLayout.getLineCount() < 2) {
                                        f16 = eg2Var.a5;
                                        canvas2.drawText(format, ceil2, M18 + f16, l8c.G2);
                                        int M19 = eg2Var.j7 - cn.M(76.0f);
                                        float f38 = cg2Var.h;
                                        float f39 = ((cg2Var.g - f38) * this.r) + f38;
                                        if (z8) {
                                            int color3 = l8c.Q1.getColor();
                                            int alpha3 = Color.alpha(color3);
                                            float M20 = M19 - (this.u ? cn.M(37.33f) : 0);
                                            i39 = i29;
                                            l8c.Q1.setColor(or2.p(i39, (alpha3 << 4) / j38.d4));
                                            float f40 = f39 * M20;
                                            i34 = i38;
                                            rectF2 = rectF;
                                            rectF2.set(Math.max(f40 - cn.M(f8), 0.0f), cn.M(6.0f) + i49, M20, cn.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, cn.M(f8), cn.M(f8), l8c.Q1);
                                            l8c.Q1.setColor(color3);
                                            rectF2.set(0.0f, cn.M(6.0f) + i49, f40, cn.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, cn.M(f8), cn.M(f8), l8c.Q1);
                                        } else {
                                            i34 = i38;
                                            rectF2 = rectF;
                                            i39 = i29;
                                        }
                                        if (z11) {
                                            i29 = i39;
                                        } else {
                                            float M21 = rectF2.left - cn.M(15.5f);
                                            float centerY = rectF2.centerY() + eg2Var.a5;
                                            float M22 = cn.M(7.0f);
                                            float M23 = cn.M(z6 ? 4.5f : 7.0f);
                                            float f41 = M21 - M22;
                                            float f42 = centerY - M22;
                                            float f43 = M21 + M22;
                                            float f44 = centerY + M22;
                                            canvas2.saveLayerAlpha(f41, f42, f43, f44, i32);
                                            TLRPC.Poll poll5 = eg2Var.p5;
                                            Drawable drawable2 = (poll5 == null || !poll5.quiz || cg2Var.l) ? l8c.E4[eg2Var.W5.a4() ? 1 : 0] : l8c.F4[eg2Var.W5.a4() ? 1 : 0];
                                            di0.p(drawable2, M21 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                            drawable2.draw(canvas2);
                                            if (eg2Var.fe == null) {
                                                Paint paint3 = new Paint(1);
                                                eg2Var.fe = paint3;
                                                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                            }
                                            eg2Var.fe.setColor(l8c.Q1.getColor());
                                            i29 = i39;
                                            i32 = i32;
                                            canvas2.drawRoundRect(f41, f42, f43, f44, M23, M23, eg2Var.fe);
                                            canvas.restore();
                                        }
                                    }
                                }
                                f16 = 0.0f;
                                canvas2.drawText(format, ceil2, M18 + f16, l8c.G2);
                                int M192 = eg2Var.j7 - cn.M(76.0f);
                                float f382 = cg2Var.h;
                                float f392 = ((cg2Var.g - f382) * this.r) + f382;
                                if (z8) {
                                }
                                if (z11) {
                                }
                            }
                            if (!O4 || (!(eg2Var.c5 || eg2Var.d5 || eg2Var.e5 || (this.x && (!this.v || this.w))) || z8 || this.C)) {
                                if (eg2Var.J2()) {
                                    l8c.Y1.setColor(eg2Var.e2(eg2Var.W5.a4() ? l8c.lc : l8c.je));
                                } else {
                                    l8c.Y1.setColor(eg2Var.e2(eg2Var.W5.a4() ? l8c.mc : l8c.ke));
                                }
                                if (this.C && !z8) {
                                    l8c.Y1.setAlpha((int) ((255 - i32) * (l8c.Y1.getAlpha() / 255.0f)));
                                }
                                canvas4 = canvas;
                                canvas4.drawLine(-cn.M(f8), cn.M(f10) + i49, f26 - cn.M(z7 ? 71.0f : 58.0f), cn.M(f10) + i49, l8c.Y1);
                                if (O4) {
                                    if (eg2Var.f5) {
                                        i35 = i28;
                                        if (i35 != eg2Var.j5 || z8) {
                                            rectF = rectF2;
                                            if (this.x || (this.v && !this.w)) {
                                                if (eg2Var.W5.a4()) {
                                                    l8c.V1.setColor(eg2Var.e2(eg2Var.J2() ? l8c.Fb : l8c.Eb));
                                                } else {
                                                    l8c.V1.setColor(eg2Var.e2(eg2Var.J2() ? l8c.md : l8c.ld));
                                                }
                                                if (this.C && !z8) {
                                                    l8c.V1.setAlpha((int) ((255 - i32) * (l8c.V1.getAlpha() / 255.0f)));
                                                }
                                                float f45 = -cn.M(z7 ? 35.0f : 22.0f);
                                                float M24 = cn.M(9.0f);
                                                float M25 = cn.M(z6 ? 8.0f : 8.5f);
                                                if (z6) {
                                                    i28 = i35;
                                                    canvas.drawRoundRect(f45 - M25, M24 - M25, f45 + M25, M25 + M24, cn.M(4.0f), cn.M(4.0f), l8c.V1);
                                                    canvas3 = canvas;
                                                } else {
                                                    i28 = i35;
                                                    canvas3 = canvas;
                                                    canvas3.drawCircle(f45, M24, M25, l8c.V1);
                                                    if (!z8) {
                                                    }
                                                }
                                                int M26 = cn.M(z6 ? 8.0f : 8.5f);
                                                i36 = l8c.e7;
                                                if (eg2Var.W5.a4() && eg2Var.e2(i36) == -1) {
                                                    i36 = l8c.lb;
                                                }
                                                eg2Var.n7[i28].h(-1, eg2Var.W5.a4() ? l8c.kc : l8c.ie, i36);
                                                i37 = M26 / 2;
                                                eg2Var.n7[i28].e((-cn.M(z7 ? 35.0f : 22.0f)) - i37, cn.M(9.0f) - i37, M26, M26);
                                                eg2Var.n7[i28].i(z6 ? cn.M(5.0f) : 0.0f);
                                                eg2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                                                eg2Var.n7[i28].a(canvas3);
                                                if (cg2Var.t != null && cg2Var.z != null) {
                                                    if (this.J == null) {
                                                        Paint paint4 = new Paint(1);
                                                        this.J = paint4;
                                                        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                    }
                                                    float progress3 = eg2Var.n7[i28].getProgress();
                                                    float V1 = cn.V1(0.5f, 1.0f, progress3);
                                                    cg2Var.z.h0(cn.M(8.0f) + ((-cn.M(!z7 ? 35.0f : 22.0f)) - i37), cn.M(9.0f) - (cn.M(20.0f) / 2), cn.M(20.0f), cn.M(20.0f));
                                                    ImageReceiver imageReceiver = cg2Var.z;
                                                    canvas4 = canvas;
                                                    canvas4.saveLayerAlpha(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), cg2Var.z.w(), j38.d4, 31);
                                                    canvas4.save();
                                                    ImageReceiver imageReceiver2 = cg2Var.z;
                                                    canvas4.scale(V1, V1, imageReceiver2.O0, imageReceiver2.r());
                                                    cg2Var.z.setAlpha(progress3);
                                                    cg2Var.z.g(canvas4);
                                                    canvas4.restore();
                                                    canvas4.drawCircle(-cn.M(z7 ? 35.0f : 22.0f), cn.M(9.0f), cn.M(11.0f), this.J);
                                                    canvas4.restore();
                                                    canvas4.restore();
                                                }
                                                canvas4 = canvas3;
                                                canvas4.restore();
                                            }
                                            canvas4 = canvas;
                                            i28 = i35;
                                            canvas4.restore();
                                        } else {
                                            l8c.V1.setColor(eg2Var.e2(eg2Var.W5.a4() ? l8c.kc : l8c.ie));
                                            if (this.C && !z8) {
                                                l8c.V1.setAlpha((int) ((255 - i32) * (l8c.V1.getAlpha() / 255.0f)));
                                            }
                                            rectF2.set((-cn.M(z7 ? 35.0f : 22.0f)) - cn.M(8.5f), cn.M(9.0f) - cn.M(8.5f), cn.M(8.5f) + (-cn.M(23.0f)), cn.M(8.5f) + cn.M(9.0f));
                                            RectF rectF6 = rectF2;
                                            canvas4.drawArc(rectF6, this.E, eg2Var.k5, false, l8c.V1);
                                            rectF = rectF6;
                                            canvas4 = canvas;
                                            i28 = i35;
                                            canvas4.restore();
                                        }
                                    }
                                } else if (!z7) {
                                    if (cg2Var.i) {
                                        if (this.L == null) {
                                            Path path = new Path();
                                            this.L = path;
                                            path.moveTo(-cn.M(3.66f), cn.M(0.16f));
                                            this.L.lineTo(cn.M(-1.0f), cn.M(3.0f));
                                            this.L.lineTo(cn.M(3.66f), cn.M(-3.0f));
                                        }
                                        if (this.K == null) {
                                            Paint paint5 = new Paint(1);
                                            this.K = paint5;
                                            paint5.setStyle(Paint.Style.STROKE);
                                            this.K.setStrokeCap(Paint.Cap.ROUND);
                                            this.K.setStrokeJoin(Paint.Join.ROUND);
                                        }
                                        this.K.setStrokeWidth(cn.M(1.833f));
                                        this.K.setColor(eg2Var.e2(eg2Var.W5.a4() ? l8c.kc : l8c.ie));
                                        canvas4.save();
                                        canvas4.translate(-cn.M(z7 ? 35.0f : 22.0f), cn.M(9.0f));
                                        canvas4.drawPath(this.L, this.K);
                                        canvas4.restore();
                                    } else {
                                        l8c.Y1.setColor(eg2Var.e2(eg2Var.W5.a4() ? l8c.kc : l8c.ie));
                                        canvas4.drawCircle(-cn.M(z7 ? 35.0f : 22.0f), cn.M(9.0f), cn.M(2.5f), l8c.Y1);
                                    }
                                }
                                rectF = rectF2;
                                i35 = i28;
                                if (this.x) {
                                }
                                if (eg2Var.W5.a4()) {
                                }
                                if (this.C) {
                                    l8c.V1.setAlpha((int) ((255 - i32) * (l8c.V1.getAlpha() / 255.0f)));
                                }
                                float f452 = -cn.M(z7 ? 35.0f : 22.0f);
                                float M242 = cn.M(9.0f);
                                float M252 = cn.M(z6 ? 8.0f : 8.5f);
                                if (z6) {
                                }
                                int M262 = cn.M(z6 ? 8.0f : 8.5f);
                                i36 = l8c.e7;
                                if (eg2Var.W5.a4()) {
                                    i36 = l8c.lb;
                                }
                                eg2Var.n7[i28].h(-1, eg2Var.W5.a4() ? l8c.kc : l8c.ie, i36);
                                i37 = M262 / 2;
                                eg2Var.n7[i28].e((-cn.M(z7 ? 35.0f : 22.0f)) - i37, cn.M(9.0f) - i37, M262, M262);
                                eg2Var.n7[i28].i(z6 ? cn.M(5.0f) : 0.0f);
                                eg2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                                eg2Var.n7[i28].a(canvas3);
                                if (cg2Var.t != null) {
                                    if (this.J == null) {
                                    }
                                    float progress32 = eg2Var.n7[i28].getProgress();
                                    float V12 = cn.V1(0.5f, 1.0f, progress32);
                                    cg2Var.z.h0(cn.M(8.0f) + ((-cn.M(!z7 ? 35.0f : 22.0f)) - i37), cn.M(9.0f) - (cn.M(20.0f) / 2), cn.M(20.0f), cn.M(20.0f));
                                    ImageReceiver imageReceiver3 = cg2Var.z;
                                    canvas4 = canvas;
                                    canvas4.saveLayerAlpha(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), cg2Var.z.w(), j38.d4, 31);
                                    canvas4.save();
                                    ImageReceiver imageReceiver22 = cg2Var.z;
                                    canvas4.scale(V12, V12, imageReceiver22.O0, imageReceiver22.r());
                                    cg2Var.z.setAlpha(progress32);
                                    cg2Var.z.g(canvas4);
                                    canvas4.restore();
                                    canvas4.drawCircle(-cn.M(z7 ? 35.0f : 22.0f), cn.M(9.0f), cn.M(11.0f), this.J);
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
                    i33 = i50;
                    l8c.J2.setAlpha(i52);
                    if (O4) {
                    }
                    rectF2 = rectF;
                    i34 = 2;
                    if (O4) {
                    }
                    if (eg2Var.J2()) {
                    }
                    if (this.C) {
                        l8c.Y1.setAlpha((int) ((255 - i32) * (l8c.Y1.getAlpha() / 255.0f)));
                    }
                    canvas4 = canvas;
                    canvas4.drawLine(-cn.M(f8), cn.M(f10) + i49, f26 - cn.M(z7 ? 71.0f : 58.0f), cn.M(f10) + i49, l8c.Y1);
                    if (O4) {
                    }
                    rectF = rectF2;
                    i35 = i28;
                    if (this.x) {
                    }
                    if (eg2Var.W5.a4()) {
                    }
                    if (this.C) {
                    }
                    float f4522 = -cn.M(z7 ? 35.0f : 22.0f);
                    float M2422 = cn.M(9.0f);
                    float M2522 = cn.M(z6 ? 8.0f : 8.5f);
                    if (z6) {
                    }
                    int M2622 = cn.M(z6 ? 8.0f : 8.5f);
                    i36 = l8c.e7;
                    if (eg2Var.W5.a4()) {
                    }
                    eg2Var.n7[i28].h(-1, eg2Var.W5.a4() ? l8c.kc : l8c.ie, i36);
                    i37 = M2622 / 2;
                    eg2Var.n7[i28].e((-cn.M(z7 ? 35.0f : 22.0f)) - i37, cn.M(9.0f) - i37, M2622, M2622);
                    eg2Var.n7[i28].i(z6 ? cn.M(5.0f) : 0.0f);
                    eg2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                    eg2Var.n7[i28].a(canvas3);
                    if (cg2Var.t != null) {
                    }
                    canvas4 = canvas3;
                    canvas4.restore();
                } else {
                    i32 = i14;
                    j3 = j2;
                    i28 = max;
                    arrayList3 = arrayList5;
                    f15 = f7;
                    i34 = i10;
                    i33 = i12;
                    i29 = i11;
                    i30 = i4;
                    i31 = i3;
                }
                max = i28 + 1;
                i12 = i33;
                i14 = i32;
                f7 = f15;
                i3 = i31;
                i11 = i29;
                arrayList = arrayList3;
                j2 = j3;
                i4 = i30;
                i10 = i34;
                i13 = -1;
            }
            int i55 = i14;
            long j7 = j2;
            float f46 = f7;
            arrayList2 = arrayList;
            int i56 = i10;
            i16 = i4;
            i17 = i3;
            if (arrayList2.isEmpty()) {
                cg2 cg2Var2 = (cg2) y50.g(1, arrayList2);
                int i57 = cg2Var2.b;
                int i58 = cg2Var2.c;
                if (cg2Var2.A != null) {
                    i57 = cn.Y1(lg2Var.N1, cg2Var2.C, i57);
                    i58 = cn.Y1(lg2Var.N1, cg2Var2.D, i58);
                }
                i18 = eg2Var.tb + i57 + i58;
            } else {
                i18 = 0;
            }
            if (this.s) {
                i19 = 0;
            } else {
                i19 = lg2Var.X2 ? cn.Y1(lg2Var.N1, lg2Var.Z2, eg2Var.T1) : eg2Var.T1;
            }
            if (this.s || this.l == null) {
                i20 = i17;
                i21 = i16;
            } else {
                int M27 = cn.M(f10) + i18;
                int M28 = cn.M(44.33f);
                xx8 xx8Var = this.l;
                TLRPC.Poll poll6 = eg2Var.p5;
                xx8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? l8c.C2 : l8c.z2).getColor());
                i20 = i17;
                i21 = i16;
                this.l.setBounds(i20, M27, i21, M28 + M27);
                this.l.draw(canvas4);
                if (eg2Var.rb != null) {
                    canvas4.save();
                    canvas4.translate(i20, M27);
                    eg2Var.rb.d1(eg2Var);
                    canvas4.restore();
                }
                if ((!eg2Var.c5 && !eg2Var.d5 && !eg2Var.e5) || z8 || this.C) {
                    int color4 = l8c.Y1.getColor();
                    if (eg2Var.J2()) {
                        l8c.Y1.setColor(eg2Var.e2(eg2Var.W5.a4() ? l8c.mc : l8c.ke));
                    } else {
                        l8c.Y1.setColor(eg2Var.e2(eg2Var.W5.a4() ? l8c.lc : l8c.je));
                    }
                    if (this.C && !z8) {
                        l8c.Y1.setAlpha((int) ((255 - i55) * (l8c.Y1.getAlpha() / 255.0f)));
                    }
                    float f47 = M27 + i19;
                    canvas4.drawLine((f46 + cn.M(35.0f)) - cn.M(f8), f47, ((f46 + cn.M(35.0f)) + f26) - cn.M(58.0f), f47, l8c.Y1);
                    l8c.Y1.setColor(color4);
                }
            }
            if (this.s) {
                i18 += i19;
            }
            bz8 bz8Var2 = this.k;
            float b = bz8Var2 == null ? bz8Var2.b() : 0.0f;
            float f48 = (O4 && (jpVar = eg2Var.F3) != null && jpVar.isVisible()) ? 1.0f : 0.0f;
            z2 = eg2Var.x2;
            float f49 = !z2 ? 1.0f : 0.0f;
            if (z2) {
                f12 = b;
                if (eg2Var.E3 != null) {
                    float M29 = ((1.0f - f48) * cn.M(6.0f)) + cn.M(25.0f) + i18;
                    canvas4.save();
                    if (lg2Var.x0) {
                        canvas4.translate(((eg2Var.getBackgroundDrawableRight() + lg2Var.i0) + (eg2Var.getBackgroundDrawableLeft() + lg2Var.h0)) / f8, M29);
                    } else {
                        canvas4.translate((eg2Var.getBackgroundDrawableRight() + eg2Var.getBackgroundDrawableLeft()) / f8, M29);
                    }
                    eg2Var.E3.setBounds(-1, -1, 1, 1);
                    jp jpVar2 = eg2Var.E3;
                    TLRPC.Poll poll7 = eg2Var.p5;
                    jpVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? l8c.C2 : l8c.z2).getColor());
                    eg2Var.E3.draw(canvas4);
                    canvas4.restore();
                }
            } else {
                int M30 = cn.M((eg2Var.W5.a4() || eg2Var.I6 || eg2Var.M) ? f8 : 8.0f) + eg2Var.getCurrentBackgroundLeft();
                int M31 = cn.M(f10) + i18;
                if (eg2Var.W5.a4()) {
                    l8c.G2.setColor(eg2Var.e2(l8c.Ib));
                } else {
                    l8c.G2.setColor(eg2Var.e2(l8c.vd));
                }
                f12 = b;
                eg2Var.P2.set(M30, M31, eg2Var.G2 + M30, cn.M(44.0f) + M31);
                Drawable drawable3 = drawableArr[0];
                if (drawable3 != null && iArr[0] == i56) {
                    drawable3.setBounds(M30 - cn.M(this.b ? 6.0f : 0.0f), M31, eg2Var.G2 + M30, cn.M(44.0f) + M31);
                    drawableArr[0].draw(canvas4);
                }
                if (eg2Var.W5.e4() && (bz8Var = this.k) != null) {
                    bz8Var.c(eg2Var.e2(eg2Var.W5.a4() ? l8c.Ib : l8c.vd));
                    this.k.setBounds(i20, M31, i21, cn.M(44.0f) + M31);
                    this.k.d((-cn.M(7.0f)) * f48);
                    this.k.draw(canvas4);
                } else if (eg2Var.u2 != null) {
                    canvas4.save();
                    canvas4.translate(M30 + eg2Var.E2, cn.M(14.5f) + M31);
                    eg2Var.u2.draw(canvas4);
                    canvas4.restore();
                }
            }
            if (!O4 || eg2Var.F3 == null) {
                f13 = 1.0f;
            } else {
                float M32 = (cn.M(3.0f) * f49) + rl4.z(1.0f, f48, cn.M(6.0f), cn.M(41.0f) + i18);
                canvas4.save();
                if (lg2Var.x0) {
                    canvas4.translate(((eg2Var.getBackgroundDrawableRight() + lg2Var.i0) + (eg2Var.getBackgroundDrawableLeft() + lg2Var.h0)) / f8, M32);
                } else {
                    canvas4.translate((i20 + i21) / f8, M32);
                }
                eg2Var.F3.setBounds(-1, -1, 1, 1);
                jp jpVar3 = eg2Var.F3;
                TLRPC.Poll poll8 = eg2Var.p5;
                jpVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? l8c.C2 : l8c.z2).getColor());
                f13 = 1.0f;
                yx3.b(canvas4, eg2Var.F3, 1.0f - f12);
                canvas4.restore();
            }
            j(j7);
            canvas4.restore();
            if (f12 >= f13) {
                eg2Var.X(true);
            }
            gj9Var = eg2Var.u3;
            if (gj9Var == null) {
                if ((gj9Var.e || gj9Var.f) && (fh7Var = eg2Var.T6) != null) {
                    canvas4.save();
                    canvas4.clipPath(fh7Var.n());
                    Paint paint6 = eg2Var.u3.i;
                    fi7 fi7Var2 = eg2Var.W5;
                    int e24 = eg2Var.e2((fi7Var2 == null || !fi7Var2.a4() || eg2Var.W5.t1) ? l8c.Fd : l8c.Lb);
                    l8c.i1();
                    paint6.setColor(l8c.q1(0.2f, e24));
                    eg2Var.u3.c(canvas4, eg2Var.r0, eg2Var.x0, fh7Var.getBounds(), eg2Var.U1(true));
                    canvas.restore();
                    return;
                }
                return;
            }
            return;
        }
        M = eg2Var2.l7 - eg2Var2.j7;
        compactAvatarColumnWidth = cn.M(11.0f);
        f4 = compactAvatarColumnWidth + M;
        z = lg2Var2.x0;
        if (z) {
        }
        f5 = f4;
        float f252 = eg2Var2.j7;
        if (z) {
        }
        float f262 = f252;
        int M42 = (int) (f5 - cn.M(9.0f));
        float f272 = f5 + f262;
        int M52 = (int) (f272 - cn.M(22.0f));
        if (f <= cn.M(8.0f)) {
        }
        if (eg2Var.r2 == null) {
        }
        ny8Var = this.m;
        if (ny8Var == null) {
        }
        i8 = i6;
        i9 = i;
        f7 = f5;
        int M142 = cn.M(20.0f) + i7 + eg2Var.tb + this.q + eg2Var.A3 + i5;
        if (eg2Var.k3 == null) {
        }
        if (eg2Var.d5) {
        }
        i11 = i9;
        i12 = i8;
        f10 = 13.0f;
        i13 = -1;
        j2 = j;
        if (drawableArr[r12] != null) {
            if (i40 == 3) {
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
            }
        }
        O4 = eg2Var.W5.O4();
        TLRPC.Poll poll32 = eg2Var.p5;
        if (poll32 == null) {
        }
        if (O4) {
        }
        if (eg2Var.c5) {
        }
        if (this.C) {
        }
        f11 = 255.0f;
        i14 = (int) f11;
        max = Math.max(eg2Var.Y4, (int) r12);
        while (true) {
            i15 = eg2Var.Z4;
            if (i15 == i13) {
            }
            if (max <= Math.min(i15, arrayList.size() - 1)) {
            }
            max = i28 + 1;
            i12 = i33;
            i14 = i32;
            f7 = f15;
            i3 = i31;
            i11 = i29;
            arrayList = arrayList3;
            j2 = j3;
            i4 = i30;
            i10 = i34;
            i13 = -1;
        }
        int i552 = i14;
        long j72 = j2;
        float f462 = f7;
        arrayList2 = arrayList;
        int i562 = i10;
        i16 = i4;
        i17 = i3;
        if (arrayList2.isEmpty()) {
        }
        if (this.s) {
        }
        if (this.s) {
        }
        i20 = i17;
        i21 = i16;
        if (this.s) {
        }
        bz8 bz8Var22 = this.k;
        if (bz8Var22 == null) {
        }
        if (O4) {
        }
        z2 = eg2Var.x2;
        if (!z2) {
        }
        if (z2) {
        }
        if (O4) {
        }
        f13 = 1.0f;
        j(j72);
        canvas4.restore();
        if (f12 >= f13) {
        }
        gj9Var = eg2Var.u3;
        if (gj9Var == null) {
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((cg2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        xx8 xx8Var = this.l;
        if (xx8Var != null) {
            xx8Var.a.setState(StateSet.NOTHING);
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
    public final void i(fi7 fi7Var, boolean z) {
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
        qm9 qm9Var;
        int i2;
        int i3;
        boolean z10;
        CharSequence charSequence2;
        int i4;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        cg2 cg2Var;
        Boolean bool;
        l4a W;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i7;
        qm9 qm9Var2;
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
        cg2 cg2Var2;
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
        eqc eqcVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        jp jpVar;
        int currentTime;
        int i15;
        TLRPC.Message message2;
        eqc eqcVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i16;
        boolean z17;
        int i17;
        fi7 fi7Var2 = fi7Var;
        eg2 eg2Var = this.a;
        qm9 qm9Var3 = eg2Var.R;
        ArrayList arrayList5 = eg2Var.W4;
        int i18 = eg2Var.g6;
        if (eg2Var.s5 == null) {
            eg2Var.s5 = new tdc();
        }
        eg2Var.e5 = false;
        eg2Var.B0(0);
        eg2Var.D9 = true;
        eg2Var.N9 = !eg2Var.A6;
        eg2Var.R1 = false;
        int min = Math.min(cn.M(500.0f), fi7Var2.p1());
        eg2Var.j7 = cn.M(31.0f) + min;
        TLRPC.MessageMedia r1 = fi7.r1(fi7Var2.k);
        boolean z18 = r1 instanceof TLRPC.TL_messageMediaPoll;
        if (z18) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
            TLRPC.Poll poll = tL_messageMediaPoll.poll;
            boolean z19 = poll.quiz;
            z5 = poll.public_voters;
            boolean z20 = poll.multiple_choice;
            int i19 = tL_messageMediaPoll.results.total_voters;
            this.H = poll.close_date - ConnectionsManager.getInstance(i18).getCurrentTime() < 60 ? 0.0f : 1.0f;
            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
            boolean z21 = poll2.closed;
            eg2Var.d5 = z21;
            z2 = z18;
            eg2Var.e5 = fi7Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = xo6.L0(2131750613);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? xo6.L0(z23 ? 2131746006 : 2131754201) : z23 ? xo6.L0(2131746149) : xo6.L0(2131754202);
            }
            L0 = L02;
            eg2Var.p5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            eg2Var.q5 = pollResults2.results;
            eg2Var.r5 = pollResults2.total_voters;
            CharSequence charSequence6 = fi7Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                fi7Var2.m0();
                this.d = fi7Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = eg2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = eg2Var.j7 - cn.M(38.0f);
                this.e = M2 - cn.M(18.0f);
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
                        this.n = new ny8(i18, eg2Var, eg2Var.pc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                    }
                    z17 = z19;
                    i17 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.l(fi7Var2, tL_messageMediaPoll.results.solution_media, fi7Var, i17, jy8.c(-3, fi7Var2.k), !z);
                    ny8 ny8Var = this.n;
                    if (ny8Var.W) {
                        this.f = ny8Var.f(i17);
                    }
                    if (eg2Var.R0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(xo6.L0(2131746007), l8c.S2, min - cn.M(30.0f), TextUtils.TruncateAt.END), l8c.S2, min - cn.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                di7 di7Var = new di7(fi7Var2, this.d, l8c.U2, i17 - cn.M(11.0f));
                eg2Var.w3 = di7Var;
                int M3 = cn.M(37.0f) + di7Var.b();
                int i20 = this.f;
                this.g = M3 + (i20 > 0 ? i20 + cn.M(14.0f) : 0);
                z3 = false;
                eg2Var.db = co.update(0, (View) eg2Var, false, eg2Var.db, (ArrayList<ci7>) eg2Var.w3.f);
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
            eg2Var.d5 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) r1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = xo6.L0((!todoList.others_can_complete || fi7Var2.D0() == hwc.h(i18).e()) ? 2131748099 : 2131748224);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (fi7Var2.M2 && (message2 = fi7Var2.k) != null && (eqcVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = eqcVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        eg2Var.c5 = fi7Var2.h5();
        this.w = fi7Var2.O2();
        float f4 = f;
        this.x = the.a(oz8.a(fi7Var2), 7);
        if (eg2Var.c5) {
            fi7Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = u24.l(new SpannableStringBuilder(tL_textWithEntities.text), l8c.I2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable O5 = fi7.O5(l, arrayList6, l8c.I2.getFontMetricsInt(), true);
            fi7.a(O5, tL_textWithEntities.entities, eg2Var.W5.a4());
            charSequence = O5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, l8c.I2, (cn.M(2.0f) + min) - (eg2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        eg2Var.r2 = staticLayout;
        eg2Var.cb = co.update(0, (View) eg2Var, false, eg2Var.cb, staticLayout);
        StaticLayout staticLayout2 = eg2Var.r2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i21 = 0; i21 < lineCount; i21++) {
                f2 = 0.0f;
                if (eg2Var.r2.getLineLeft(i21) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, l8c.N2, min, truncateAt), l8c.N2, (cn.M(2.0f) + min) - (eg2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        eg2Var.k3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = xo6.a0;
            if (!z8) {
                i15 = 0;
                if (z25) {
                    eg2Var.m3 = -((int) Math.ceil(eg2Var.k3.getLineLeft(0)));
                }
                eg2Var.m3 = i15;
            } else if (z25) {
                i15 = 0;
                eg2Var.m3 = i15;
            } else {
                eg2Var.m3 = (int) Math.ceil(r7 - eg2Var.k3.getLineWidth(0));
            }
        }
        int M4 = min - cn.M(fi7Var2.a4() ? 28.0f : 8.0f);
        float f5 = f2;
        if (eg2Var.p6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? l8c.C2 : l8c.z2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) r1;
                ellipsize = (eg2Var.W5.a4() || eg2Var.W5.D0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? xo6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(fi7.C0(tL_messageMediaToDo2))) : xo6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(fi7.C0(tL_messageMediaToDo2)), km3.k(hwc.w0, eg2Var.W5.d1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? xo6.L0(2131747695) : xo6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? xo6.L0(2131747696) : xo6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!eg2Var.d5 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) r1;
                int i22 = tL_messageMediaPoll2.poll.close_date;
                if (i22 > 0 && (currentTime = i22 - ConnectionsManager.getInstance(i18).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    z23 z23Var = this.j;
                    if (z23Var == null) {
                        z23Var = new z23(new t71((byte) 3, this, z26));
                        this.j = z23Var;
                    }
                    z9 = z5;
                    z23Var.a(currentTime);
                    jp jpVar2 = eg2Var.F3;
                    if (jpVar2 == null) {
                        jp jpVar3 = new jp(false, true, true);
                        eg2Var.F3 = jpVar3;
                        jpVar3.setCallback(eg2Var);
                        jpVar2 = eg2Var.F3;
                        jpVar2.b = 17;
                        jpVar2.N = cn.q.x;
                    }
                    jpVar2.w(cn.M(11.0f));
                    eg2Var.F3.u(((z9 || z6) ? l8c.C2 : l8c.z2).getColor());
                    eg2Var.F3.t(xo6.M(currentTime, z26), !z, true);
                    jpVar = eg2Var.E3;
                    if (jpVar == null) {
                        jp jpVar4 = new jp(false, true, true);
                        eg2Var.E3 = jpVar4;
                        jpVar4.setCallback(eg2Var);
                        jpVar = eg2Var.E3;
                        jpVar.b = 17;
                        jpVar.N = cn.q.x;
                    }
                    jpVar.w(cn.M(13.0f));
                    eg2Var.E3.u(((!z9 || z6) ? l8c.C2 : l8c.z2).getColor());
                    eg2Var.E3.t(ellipsize, !z, true);
                    eg2Var.D3 = null;
                }
            }
            z9 = z5;
            z23 z23Var2 = this.j;
            if (z23Var2 != null) {
                z23Var2.b();
            }
            eg2Var.F3 = null;
            jpVar = eg2Var.E3;
            if (jpVar == null) {
            }
            jpVar.w(cn.M(13.0f));
            eg2Var.E3.u(((!z9 || z6) ? l8c.C2 : l8c.z2).getColor());
            eg2Var.E3.t(ellipsize, !z, true);
            eg2Var.D3 = null;
        }
        eg2Var.k3(fi7Var2);
        e(z24 ? 30 : pq7.v1(i18).r4.Y.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) r1).results) == null) {
            ff0 ff0Var = this.I;
            if (ff0Var != null) {
                ff0Var.d(null, false);
            }
        } else {
            ff0 ff0Var2 = this.I;
            if (ff0Var2 != null) {
                ff0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && eg2Var.f5 && eg2Var.g5) {
            try {
                eg2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = eg2Var.R0 && (eg2Var.f5 || eg2Var.h5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = eg2Var.V4;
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
                cg2 cg2Var3 = (cg2) obj5;
                cg2Var3.b();
                eg2 eg2Var2 = cg2Var3.E;
                co.release(eg2Var2, cg2Var3.r);
                cg2Var3.r = null;
                co.release(eg2Var2, cg2Var3.B);
                cg2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = eg2Var.R0 && (eg2Var.c5 || eg2Var.d5 || eg2Var.e5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    cg2 cg2Var4 = (cg2) arrayList2.get(i24);
                    int i25 = cg2Var4.f;
                    cg2Var4.d = (int) Math.ceil(((cg2Var4.d - i25) * this.r) + i25);
                    float f7 = cg2Var4.h;
                    cg2Var4.g = ((cg2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            eg2Var.f5 = false;
            eg2Var.j5 = -1;
            eqa B = eqa.B(i18);
            fi7 fi7Var3 = eg2Var.W5;
            bArr = fi7Var3 == null ? null : (byte[]) B.w.get("poll_" + fi7Var3.H1());
        }
        int i26 = fi7Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = eg2Var.r2;
        int height = i26 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i27 = 100;
        if (z2) {
            eg2Var.z1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) r1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    ny8 ny8Var2 = new ny8(i18, eg2Var, eg2Var.pc, false);
                    this.m = ny8Var2;
                    ny8Var2.b.r0(eg2Var.W0);
                }
                int M5 = ((eg2Var.j7 - cn.M(13.0f)) - cn.M(2.0f)) - cn.M(2.0f);
                arrayList3 = arrayList2;
                qm9Var = qm9Var3;
                i2 = min;
                obj3 = co.class;
                obj4 = r24.class;
                this.m.l(fi7Var2, tL_messageMediaPoll3.attached_media, fi7Var, M5, jy8.c(-2, fi7Var2.k), !z);
                ny8 ny8Var3 = this.m;
                if (ny8Var3.W) {
                    this.o = M5;
                    int f8 = ny8Var3.f(M5);
                    this.p = f8;
                    int M6 = cn.M(4.0f) + cn.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (eg2Var.R0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                qm9Var = qm9Var3;
                i2 = min;
                obj3 = co.class;
                obj4 = r24.class;
            }
            aec.b(tL_messageMediaPoll3.poll, hwc.h(i18).e());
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
                fi7 fi7Var4 = eg2Var.W5;
                int i33 = i29;
                if (!fi7Var4.M2 || (message = fi7Var4.k) == null || (eqcVar = message.translatedPoll) == null) {
                    i8 = i30;
                } else {
                    ArrayList arrayList11 = eqcVar.b;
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
                CharSequence n = u24.n(new SpannableStringBuilder(pollAnswer.text.text), l8c.I2.getFontMetricsInt(), false, null, 0, 1.0f, i36);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable P5 = fi7.P5(n, arrayList13, l8c.J2.getFontMetricsInt(), true, 1.2f, i36);
                    z12 = z11;
                    fi7.a(P5, pollAnswer.text.entities, eg2Var.W5.a4());
                    charSequence4 = P5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = ((co[]) spannable.getSpans(0, charSequence5.length(), obj3)).length + ((r24[]) spannable.getSpans(0, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = 0;
                }
                i31 = i36 + i9;
                if (arrayList != null) {
                    for (int i37 = 0; i37 < arrayList.size(); i37++) {
                        TLRPC.PollAnswer pollAnswer4 = ((cg2) arrayList.get(i37)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((cg2) arrayList.get(i37)).s.option, pollAnswer.option))) {
                            cg2Var2 = (cg2) arrayList.get(i37);
                            break;
                        }
                    }
                }
                cg2Var2 = null;
                cg2 cg2Var5 = new cg2(eg2Var);
                if (cg2Var2 != null) {
                    cg2Var5.v = cg2Var2.v;
                    cg2Var5.w = cg2Var2.w;
                    cg2Var5.x = cg2Var2.x;
                    cg2Var2.x = null;
                } else {
                    int e2 = eg2Var.e2(l8c.c6);
                    cg2Var5.v = e2;
                    cg2Var5.w = l8c.W(e2, 0, 0);
                }
                if (cg2Var5.x == null) {
                    cg2Var5.x = new ly8(i18, eg2Var);
                }
                String c = jy8.c(pollAnswer.unshuffled_index, fi7Var2.k);
                ly8 ly8Var = cg2Var5.x;
                ly8Var.f = this.u;
                cg2 cg2Var6 = cg2Var2;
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
                fi7Var2 = fi7Var;
                ly8Var.g(fi7Var2, pollAnswer.media, fi7Var, c, !z);
                if (eg2Var.R0) {
                    cg2Var5.a();
                }
                cg2Var5.w.setCallback(eg2Var);
                cg2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, l8c.J2, i2 - cn.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                cg2Var5.p = staticLayout5;
                cg2Var5.o = false;
                cg2Var5.r = co.update(0, (View) eg2Var, false, cg2Var5.r, staticLayout5);
                cg2Var5.b = cn.M(52.0f) + i39;
                cg2Var5.c = cg2Var5.p.getHeight();
                cg2Var5.u = z29;
                if (cg2Var6 != null && cg2Var6.u != z29) {
                    StaticLayout staticLayout6 = cg2Var6.p;
                    cg2Var5.A = staticLayout6;
                    cg2Var5.B = co.update(0, (View) eg2Var, false, cg2Var5.B, staticLayout6);
                    cg2Var5.C = cg2Var6.b;
                    cg2Var5.D = cg2Var6.c;
                }
                arrayList5.add(cg2Var5);
                arrayList8.add(cg2Var5);
                int w = dg9.w(26.66f, cg2Var5.c, i39);
                int lineCount2 = cg2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? cg2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && cg2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - cn.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i41 = 0;
                    while (i41 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i41);
                        int i42 = w;
                        int i43 = size6;
                        if (Arrays.equals(cg2Var5.s.option, pollAnswerVoters.option)) {
                            ly8 ly8Var2 = cg2Var5.x;
                            if (ly8Var2 != null) {
                                boolean z31 = !eg2Var.p6 && (eg2Var.c5 || eg2Var.e5 || eg2Var.d5 || (this.x && (!this.v || this.w)));
                                ly8Var2.H.a(z31, (cg2Var6 == null || z) ? false : true);
                                ly8 ly8Var3 = cg2Var5.x;
                                int i44 = pollAnswerVoters.voters;
                                if (cg2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                ly8Var3.j(i44, z16);
                                cg2Var5.x.h(pollAnswerVoters.recent_voters, (cg2Var6 == null || z) ? false : true);
                                float e = cg2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) cn.M(10.0f)) > e;
                                cg2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i12 = i42;
                                } else {
                                    cg2Var5.c = cn.M(22.0f) + cg2Var5.c;
                                    i12 = cn.M(22.0f) + i42;
                                }
                                z14 = true;
                            } else {
                                i12 = i42;
                                z14 = false;
                            }
                            cg2Var5.i = pollAnswerVoters.chosen;
                            int i45 = pollAnswerVoters.voters;
                            cg2Var5.j = i45;
                            cg2Var5.l = pollAnswerVoters.correct;
                            if ((eg2Var.c5 || eg2Var.d5 || eg2Var.e5 || (this.x && (!this.v || this.w))) && (i13 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = qhf.a(i45 / i13, f3, f4) * 100.0f;
                                i14 = (int) a;
                                cg2Var5.d = i14;
                                cg2Var5.e = a - i14;
                            } else {
                                f3 = f5;
                                cg2Var5.d = 0;
                                cg2Var5.e = f3;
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
                                cg2Var5.x.H.a(false, (cg2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i46 = 0;
                                while (i46 < size7) {
                                    arrayList4 = arrayList3;
                                    cg2 cg2Var7 = (cg2) arrayList4.get(i46);
                                    if (Arrays.equals(cg2Var5.s.option, cg2Var7.s.option)) {
                                        cg2Var5.f = cg2Var7.d;
                                        cg2Var5.h = cg2Var7.g;
                                        cg2Var5.k = cg2Var7.i;
                                        break;
                                    }
                                    i46++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = cg2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i11 = i33;
                                        eg2Var.j5 = i11;
                                        eg2Var.f5 = true;
                                        eg2Var.g5 = true;
                                        bArr3 = null;
                                    } else {
                                        i11 = i33;
                                    }
                                    if (eg2Var.c5 || this.w || !this.v) {
                                        contains = eg2Var.W5.x1.contains(cg2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = eg2Var.n7;
                                        if (contains) {
                                            checkBoxBaseArr[i11].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i11].g(false, false);
                                        }
                                    } else {
                                        eg2Var.n7[i11].g(cg2Var5.i, false);
                                    }
                                    eg2Var.n7[i11].e = 0.85f;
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
                            if (eg2Var.c5) {
                            }
                            contains = eg2Var.W5.x1.contains(cg2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = eg2Var.n7;
                            if (contains) {
                            }
                            eg2Var.n7[i11].e = 0.85f;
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
                            w = i42;
                            size6 = i43;
                            f4 = 1.0f;
                        }
                    }
                }
                i10 = w;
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
                if (eg2Var.c5) {
                }
                contains = eg2Var.W5.x1.contains(cg2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = eg2Var.n7;
                if (contains) {
                }
                eg2Var.n7[i11].e = 0.85f;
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
            xf2 xf2Var = eg2Var.rb;
            if (xf2Var == null || !xf2Var.X() || !tL_messageMediaPoll3.poll.open_answers || eg2Var.d5 || fi7Var2.r1 || fi7Var2.v3() || tL_messageMediaPoll3.poll.answers.size() >= pq7.v1(i47).r4.Y.f()) {
                height = i48;
            } else {
                if (this.l == null) {
                    xx8 xx8Var = new xx8(eg2Var.getContext(), eg2Var.pc);
                    this.l = xx8Var;
                    xx8Var.setCallback(eg2Var);
                    xx8Var.a.setCallback(eg2Var);
                }
                this.s = true;
                xf2 xf2Var2 = eg2Var.rb;
                int P = xf2Var2 != null ? xf2Var2.P(eg2Var) : 0;
                boolean z33 = P > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(cn.M(44.33f), P);
                eg2Var.T1 = max;
                height = i48 + max;
            }
            int size8 = arrayList16.size();
            int i49 = 0;
            while (i49 < size8) {
                Object obj9 = arrayList16.get(i49);
                i49++;
                cg2 cg2Var8 = (cg2) obj9;
                cg2Var8.b();
                cg2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i27;
        } else {
            Object obj10 = co.class;
            Object obj11 = r24.class;
            qm9Var = qm9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (r1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) r1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i50 = height;
                int i51 = 0;
                int i52 = 0;
                while (i51 < size9) {
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo3.todo.list.get(i51);
                    int i53 = i52;
                    CharSequence n2 = u24.n(new SpannableStringBuilder(todoItem.title.text), l8c.I2.getFontMetricsInt(), false, null, 0, 1.0f, i53);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable P52 = fi7.P5(n2, arrayList18, l8c.J2.getFontMetricsInt(), true, 1.2f, i53);
                        fi7.a(P52, todoItem.title.entities, eg2Var.W5.a4());
                        charSequence2 = P52;
                    } else {
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i4 = size9;
                        i5 = i51;
                        obj = obj10;
                        i6 = ((co[]) spannable2.getSpans(0, charSequence2.length(), obj)).length + ((r24[]) spannable2.getSpans(0, charSequence2.length(), obj2)).length;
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
                            cg2Var = (cg2) arrayList17.get(i54);
                            TLRPC.TodoItem todoItem2 = cg2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    cg2Var = null;
                    Boolean E = eqa.B(i18).E(fi7Var2, todoItem);
                    cg2 cg2Var9 = new cg2(eg2Var);
                    cg2Var9.q = cg2Var != null ? cg2Var.q : null;
                    if (cg2Var != null) {
                        cg2Var9.v = cg2Var.v;
                        W = cg2Var.w;
                        cg2Var9.w = W;
                        bool = E;
                    } else {
                        int e22 = eg2Var.e2(l8c.c6);
                        cg2Var9.v = e22;
                        bool = E;
                        W = l8c.W(e22, 0, 0);
                        cg2Var9.w = W;
                    }
                    W.setCallback(eg2Var);
                    if (cg2Var != null) {
                        cg2Var9.y = cg2Var.y;
                        cg2Var9.z = cg2Var.z;
                        cg2Var.y = null;
                        cg2Var.z = null;
                    }
                    if (cg2Var9.y == null) {
                        cg2Var9.y = new le0();
                    }
                    if (cg2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(eg2Var);
                        cg2Var9.z = imageReceiver;
                        imageReceiver.p0(cn.M(20.0f));
                    }
                    if (eg2Var.R0) {
                        cg2Var9.a();
                    }
                    cg2Var9.i = false;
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
                                cg2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject e23 = pq7.v1(i18).e2(km3.n(todoCompletion2.completed_by));
                                cg2Var9.y.k(e23);
                                cg2Var9.z.S(e23, cg2Var9.y);
                                cg2Var9.q = new z4c(km3.l(e23), 12.0f);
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
                        cg2Var9.i = bool.booleanValue();
                    }
                    if (!cg2Var9.i || fi7Var2.q()) {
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
                    cg2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, l8c.J2, i2 - cn.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    cg2Var9.p = staticLayout7;
                    cg2Var9.r = co.update(0, (View) eg2Var, false, cg2Var9.r, staticLayout7);
                    cg2Var9.b = cn.M(52.0f) + i50;
                    cg2Var9.c = cg2Var9.p.getHeight();
                    cg2Var9.u = false;
                    if (cg2Var != null && cg2Var.u) {
                        StaticLayout staticLayout8 = cg2Var.p;
                        cg2Var9.A = staticLayout8;
                        cg2Var9.B = co.update(0, (View) eg2Var, false, cg2Var9.B, staticLayout8);
                        cg2Var9.C = cg2Var.b;
                        cg2Var9.D = cg2Var.c;
                    }
                    arrayList5.add(cg2Var9);
                    arrayList8.add(cg2Var9);
                    i50 = dg9.w(26.66f, cg2Var9.c, i50);
                    eg2Var.n7[i5].g(cg2Var9.i, !z);
                    eg2Var.n7[i5].e = 1.0f;
                    i51 = i5 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i4;
                }
                int size11 = arrayList17.size();
                int i58 = 0;
                while (i58 < size11) {
                    Object obj12 = arrayList17.get(i58);
                    i58++;
                    cg2 cg2Var10 = (cg2) obj12;
                    ImageReceiver imageReceiver2 = cg2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.J();
                        cg2Var10.z = null;
                    }
                }
                height = i50;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = eg2Var.j7 - cn.M(76.0f);
        int size12 = arrayList5.size();
        for (int i59 = 0; i59 < size12; i59++) {
            ((cg2) arrayList5.get(i59)).g = Math.max(cn.M(5.0f) / M8, r6.d / 100.0f);
        }
        eg2Var.setMessageObjectInternal(fi7Var2);
        this.b = false;
        if (!eg2Var.p6 || eg2Var.x2) {
            this.b = true;
            M = cn.M(13.0f) + height;
        } else {
            M = height - cn.M(10.0f);
        }
        int M9 = cn.M(73.0f);
        int i60 = eg2Var.tb;
        eg2Var.y0 = M9 + i60 + M;
        if (eg2Var.L) {
            eg2Var.tb = i60 - cn.M(1.0f);
        }
        eg2Var.H2 = false;
        if (z9 || z6) {
            int i61 = 0;
            int i62 = 0;
            i7 = 3;
            while (i61 < 3) {
                i62 = Math.max(i62, (int) Math.ceil(l8c.G2.measureText(i61 == 0 ? xo6.L0(2131746671) : i61 == 1 ? xo6.L0(2131746717) : xo6.L0(2131747696))));
                i61++;
            }
            int extraTimeX = eg2Var.getExtraTimeX() + eg2Var.V9 + (fi7Var2.a4() ? cn.M(20.0f) : 0);
            qm9Var.getClass();
            qm9Var2 = qm9Var;
            if (qm9Var2.p && !eg2Var.G2() && extraTimeX >= ((eg2Var.j7 - cn.M(76.0f)) - i62) / 2) {
                eg2Var.y0 = cn.M(18.0f) + eg2Var.y0;
                eg2Var.H2 = true;
            }
        } else {
            qm9Var2 = qm9Var;
            i7 = 3;
        }
        qm9Var2.getClass();
        if (qm9Var2.p) {
            return;
        }
        qm9Var2.o(i2, i7);
        eg2Var.y0 = dg9.w(12.0f, qm9Var2.m, eg2Var.y0);
        int extraTimeX2 = eg2Var.getExtraTimeX() + eg2Var.V9 + (fi7Var2.a4() ? cn.M(20.0f) : 0);
        if (eg2Var.G2() || extraTimeX2 < (eg2Var.j7 - cn.M(24.0f)) - qm9Var2.r) {
            return;
        }
        eg2Var.y0 = cn.M(16.0f) + eg2Var.y0;
        qm9Var2.k -= cn.M(16.0f);
    }

    public final void j(long j) {
        ff0 ff0Var;
        fi7 fi7Var;
        eg2 eg2Var = this.a;
        ArrayList arrayList = eg2Var.W4;
        if (eg2Var.f5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = eg2Var.n5 + j;
            eg2Var.n5 = f;
            if (f >= 500.0f) {
                eg2Var.n5 = 500.0f;
                f = 500.0f;
            }
            if (eg2Var.m5) {
                eg2Var.k5 = (cn.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                eg2Var.k5 = 4.0f - ((1.0f - cn.F.getInterpolation(f / 500.0f)) * (eg2Var.l5 ? 360 : j38.s4));
            }
            if (eg2Var.n5 == 500.0f) {
                boolean z = eg2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    eg2Var.k5 = -266.0f;
                }
                eg2Var.m5 = !z;
                if (eg2Var.l5) {
                    eg2Var.l5 = false;
                }
                eg2Var.n5 = 0.0f;
            }
            eg2Var.invalidate();
        }
        if (!eg2Var.x5 || ((fi7Var = eg2Var.W5) != null && fi7Var.L0)) {
            float f2 = eg2Var.y5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                eg2Var.y5 = f3;
                if (f3 < 0.0f) {
                    eg2Var.y5 = 0.0f;
                }
                eg2Var.invalidate();
            }
        } else {
            float f4 = eg2Var.y5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                eg2Var.y5 = f5;
                if (f5 > 1.0f) {
                    eg2Var.y5 = 1.0f;
                }
                eg2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = eg2Var.X4 + j;
            eg2Var.X4 = f6;
            if (f6 >= 300.0f) {
                eg2Var.X4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = cn.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                eg2Var.f5 = false;
                if (eg2Var.h5 && eg2Var.i5 && (ff0Var = this.I) != null) {
                    ff0Var.d(null, false);
                }
                eg2Var.h5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((cg2) arrayList.get(i)).k = false;
                }
            }
            eg2Var.invalidate();
        }
    }
}
