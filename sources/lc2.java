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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lc2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public lc0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final fc2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public my2 j;
    public ll8 k;
    public gk8 l;
    public xk8 m;
    public xk8 n;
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

    public lc2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new ta((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            ec2 ec2Var = (ec2) arrayList.get(i2);
            int i3 = ec2Var.d;
            if (i3 > 0) {
                ec2Var.d = i3 + 1;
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
        hm hmVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        qe9 qe9Var;
        fc2 fc2Var = this.a;
        s86 s86Var = fc2Var.u4;
        mc2 mc2Var = fc2Var.vb;
        if ((this.d instanceof Spannable) && fc2Var.q3 != null && fc2Var.t4 == -1 && !fc2Var.sc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (fc2Var.v4 == 1 || fc2Var.s4 != null))) {
                int x = (int) motionEvent.getX();
                int P1 = (int) fc2Var.P1(motionEvent);
                float f2 = x;
                float f3 = fc2Var.u5;
                if (f2 >= f3) {
                    float f4 = P1;
                    float f5 = fc2Var.v5;
                    if (f4 >= f5) {
                        y67 y67Var = fc2Var.q3;
                        if (f2 <= f3 + y67Var.c && f4 <= f5 + y67Var.c(mc2Var)) {
                            int i = (int) (f4 - fc2Var.v5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < fc2Var.q3.e.size() && ((x67) fc2Var.q3.e.get(i3)).r(fc2Var.q3.e, mc2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                x67 x67Var = (x67) fc2Var.q3.e.get(i2);
                                float f6 = fc2Var.u5;
                                if (x67Var.n()) {
                                    try {
                                        f = fc2Var.q3.d;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        ed4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - x67Var.r(fc2Var.q3.e, mc2Var));
                                int lineForVertical = x67Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = x67Var.n + x67Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = x67Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + x67Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, dcc.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, hm.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof bcc) || bcc.h) && !hl.B1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof hm) {
                                                hm hmVar2 = fc2Var.q4;
                                                if (hmVar2 == null || hmVar2 != characterStyle2) {
                                                    fc2Var.i3(1);
                                                    fc2Var.q4 = (hm) characterStyleArr3[0];
                                                    fc2Var.v4 = 1;
                                                }
                                            } else {
                                                w86 w86Var = fc2Var.r4;
                                                if (w86Var == null || w86Var.i != characterStyle2) {
                                                    s86Var.l(w86Var, true);
                                                    float[] fArr = fc2.Jd;
                                                    w86 w86Var2 = new w86(characterStyleArr3[0], fc2Var.dc, f7, r, 0);
                                                    fc2Var.r4 = w86Var2;
                                                    w86Var2.d(xrb.v0(fc2Var.Q5.O3() ? xrb.Dc : xrb.Ce, fc2Var.dc));
                                                    if (x67Var.J && (qe9Var = fc2Var.n8) != null) {
                                                        fc2Var.r4.d(xrb.p1(xrb.I.o() ? 0.13f : 0.1f, qe9Var.h()));
                                                    }
                                                    fc2Var.z0 = i2;
                                                    fc2Var.y0 = -1;
                                                    fc2Var.v4 = 1;
                                                    try {
                                                        l86 b = fc2Var.r4.b();
                                                        int[] Z1 = fc2.Z1(spannable, fc2Var.r4.i);
                                                        int i6 = Z1[0];
                                                        int i7 = x67Var.n;
                                                        int i8 = i6 - i7;
                                                        Z1[0] = i8;
                                                        Z1[1] = Z1[1] - i7;
                                                        b.d(x67Var.e, i8, 0.0f);
                                                        x67Var.e.getSelectionPath(Z1[0], Z1[1], b);
                                                        if (Z1[1] >= x67Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < fc2Var.q3.e.size()) {
                                                                x67 x67Var2 = (x67) fc2Var.q3.e.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = x67Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, dcc.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        ed4.g(e, z4);
                                                                        s86Var.a(fc2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                                        fc2Var.rc = z4;
                                                                        fc2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = x67Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                w86 w86Var3 = fc2Var.r4;
                                                                if (characterStyle3 != w86Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                l86 b2 = w86Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(x67Var2.e, i5, x67Var2.r(fc2Var.q3.e, mc2Var) - x67Var.r(fc2Var.q3.e, mc2Var));
                                                                    int i12 = (Z1[z3 ? 1 : 0] + x67Var.n) - x67Var2.n;
                                                                    x67Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < x67Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    ed4.g(e, z4);
                                                                    s86Var.a(fc2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                                    fc2Var.rc = z4;
                                                                    fc2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (Z1[i5] <= x67Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                x67 x67Var3 = (x67) fc2Var.q3.e.get(i14);
                                                                if (z6) {
                                                                    int i15 = x67Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, dcc.class);
                                                                } else {
                                                                    int i16 = x67Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                w86 w86Var4 = fc2Var.r4;
                                                                if (characterStyle4 != w86Var4.i) {
                                                                    break;
                                                                }
                                                                l86 b3 = w86Var4.b();
                                                                i13 -= x67Var3.w;
                                                                int i17 = Z1[0];
                                                                int i18 = x67Var.n;
                                                                int i19 = x67Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (Z1[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(x67Var3.e, i20, i13);
                                                                x67Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > x67Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    s86Var.a(fc2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                    fc2Var.rc = z4;
                                                    fc2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            fc2Var.rc = z4;
                                            fc2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof hm) && (hmVar = fc2Var.q4) == characterStyle5) {
                                            if (fc2Var.fb.A1(hmVar)) {
                                                z = true;
                                                try {
                                                    fc2Var.i3(1);
                                                    fc2Var.q4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    ed4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            fc2Var.i3(1);
                                            fc2Var.q4 = null;
                                        } else {
                                            w86 w86Var5 = fc2Var.r4;
                                            if (w86Var5 != null && characterStyle5 == (characterStyle = w86Var5.i)) {
                                                fc2Var.fb.L(fc2Var, characterStyle, false);
                                                fc2Var.i3(1);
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
                fc2Var.i3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                fc2Var.s4 = null;
                fc2Var.f3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        fc2 fc2Var = this.a;
        a77 a77Var = fc2Var.Q5;
        if (a77Var != null) {
            TLRPC.MessageMedia m1 = a77.m1(a77Var);
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
                byte b = 0;
                if (fc2Var.f7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), fc2Var.f7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = fc2Var.f7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = fc2Var.W4;
                boolean z4 = (z3 || fc2Var.X4 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || fc2Var.X4 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = xd6.M0(2131746896, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = xd6.M0(2131746875, null);
                        b = 83;
                    } else if (!fc2Var.j6 && z6 && ((z3 && (!this.v || this.w)) || (fc2Var.X4 && pollResults.total_voters != 0))) {
                        charSequence = xd6.a0(null, null, 2131746824, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = xd6.a0(null, null, 2131746824, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (a77Var.M0) {
                    charSequence = hl.G2(xd6.M0(2131746830, null), false, -hl.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = hl.E2(xd6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        ll8 ll8Var = new ll8(fc2Var, fc2Var.dc);
                        this.k = ll8Var;
                        ll8Var.setCallback(fc2Var);
                        ll8Var.a.setCallback(fc2Var);
                        ll8Var.d.setCallback(fc2Var);
                    }
                    fc2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    fc2Var.u2 = true;
                    fc2Var.y2 = b;
                    fc2Var.y0();
                }
                fc2Var.c0(z);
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
        fc2 fc2Var;
        boolean z;
        zb2 zb2Var;
        int i;
        gk8 gk8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        fc2 fc2Var2 = this.a;
        s86 s86Var = fc2Var2.u4;
        int[] iArr2 = fc2Var2.N2;
        int[] iArr3 = fc2Var2.L2;
        Drawable[] drawableArr = fc2Var2.J2;
        ArrayList arrayList = fc2Var2.Q4;
        a77 a77Var = fc2Var2.Q5;
        int i6 = 0;
        if (a77Var.T == 0 && (((!fc2Var2.Z4 && !fc2Var2.b5) || a77Var.C4()) && !arrayList.isEmpty())) {
            a77 a77Var2 = fc2Var2.Q5;
            if (a77Var2.D == 17 && a77Var2.p4()) {
                int x = (int) motionEvent.getX();
                int P1 = (int) fc2Var2.P1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((fc2Var2.i5 == -1 && !fc2Var2.q5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    if (fc2Var2.t5 != -1) {
                        fc2Var2.playSoundEffect(0);
                        if (fc2Var2.Q5 != null && (zb2Var = fc2Var2.fb) != null && fc2Var2.t5 == 0) {
                            zb2Var.m2(fc2Var2);
                        }
                        fc2Var2.t5 = -1;
                        h();
                        return false;
                    }
                    if (fc2Var2.y5) {
                        fc2Var2.playSoundEffect(0);
                        fc2Var2.G0();
                        fc2Var2.y5 = false;
                        h();
                        return false;
                    }
                    if (fc2Var2.q5) {
                        fc2Var2.playSoundEffect(0);
                        fc2Var2.G0();
                        fc2Var2.q5 = false;
                        fc2Var2.t5 = -1;
                        h();
                        return false;
                    }
                    w86 w86Var = fc2Var2.r4;
                    if (w86Var != null) {
                        CharacterStyle characterStyle = w86Var.i;
                        if (characterStyle instanceof URLSpan) {
                            fc2Var2.fb.L(fc2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(fc2Var2);
                        }
                        fc2Var2.i3(4);
                        return false;
                    }
                    if (fc2Var2.i5 == -1) {
                        return false;
                    }
                    fc2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        ec2 ec2Var = (ec2) arrayList.get(fc2Var2.i5);
                        ImageReceiver imageReceiver = ec2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = ec2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = ec2Var.s.unshuffled_index;
                        zb2 zb2Var2 = fc2Var2.fb;
                        if (zb2Var2 != null) {
                            zb2Var2.m(fc2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (fc2Var2.Q5.r1) {
                        Toast.makeText(fc2Var2.getContext(), xd6.M0(fc2Var2.Q5.C4() ? 2131748239 : 2131748237, null), 1).show();
                    } else {
                        ec2 ec2Var2 = (ec2) arrayList.get(fc2Var2.i5);
                        TLRPC.PollAnswer pollAnswer2 = ec2Var2.s;
                        if (fc2Var2.W4 || fc2Var2.X4) {
                            new ArrayList().add(pollAnswer2);
                            fc2Var2.fb.s0(fc2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                fc2Var = fc2Var2;
                                fc2Var2.fb.c1(fc2Var, arrayList2, ec2Var2.j, hl.M(50.0f) + ec2Var2.a, fc2Var2.hb + ec2Var2.b);
                            } else {
                                TLRPC.Poll poll = fc2Var2.j5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = fc2Var2.i5;
                                    fc2Var2.d5 = i8;
                                    fc2Var2.Z4 = true;
                                    fc2Var2.h5 = 0.0f;
                                    fc2Var2.f5 = true;
                                    fc2Var2.e5 = 360.0f;
                                    fc2Var2.g5 = false;
                                    if (ec2Var2.t != null) {
                                        fc2Var2.P3(i8, true);
                                    } else {
                                        fc2Var2.a5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        fc2Var = fc2Var2;
                                        fc2Var2.fb.c1(fc2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = fc2Var2.Q5.x1.contains(pollAnswer2);
                                    a77 a77Var3 = fc2Var2.Q5;
                                    if (contains) {
                                        a77Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        fc2Var2.f7[fc2Var2.i5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        a77Var3.x1.add(pollAnswer2);
                                        fc2Var2.f7[fc2Var2.i5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            fc2Var2 = fc2Var;
                        }
                    }
                    fc2Var2.i5 = -1;
                    fc2Var2.invalidate();
                    return false;
                }
                fc2Var2.i5 = -1;
                fc2Var2.q5 = false;
                fc2Var2.t5 = -1;
                fc2Var2.y5 = false;
                fc2Var2.i3(4);
                int i9 = fc2Var2.w5;
                if (i9 != -1 && fc2Var2.x5 != -1 && Math.abs(x - i9) < hl.M(20.0f) && Math.abs(P1 - fc2Var2.x5) < hl.M(20.0f)) {
                    fc2Var2.y5 = true;
                    h();
                    fc2Var2.invalidate();
                    return true;
                }
                if (fc2Var2.r5 && (i4 = fc2Var2.o5) != -1 && x >= i4 && x <= hl.M(40.0f) + i4 && P1 >= (i5 = fc2Var2.p5) && P1 <= hl.M(40.0f) + i5) {
                    fc2Var2.q5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(fc2Var2.o5 - hl.M(8.0f), fc2Var2.p5 - hl.M(8.0f), hl.M(32.0f) + fc2Var2.o5, hl.M(32.0f) + fc2Var2.p5);
                        drawableArr[0].setHotspot(x, P1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    fc2Var2.invalidate();
                    return true;
                }
                if (fc2Var2.Q5.M0) {
                    h();
                    fc2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    ec2 ec2Var3 = (ec2) arrayList.get(i10);
                    int M = (ec2Var3.b + fc2Var2.hb) - hl.M(13.0f);
                    StaticLayout staticLayout = ec2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = ec2Var3.m;
                        if (f >= f2) {
                            float f3 = P1;
                            float f4 = ec2Var3.n;
                            if (f3 >= f4 && !fc2Var2.Q5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = P1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= ec2Var3.p.getHeight()) {
                                    int lineForVertical = ec2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = ec2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = ec2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + ec2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) ec2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof bcc) || bcc.h) && !hl.B1())) {
                                            w86 w86Var2 = fc2Var2.r4;
                                            if (w86Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    ed4.g(e, z2);
                                                    i3 = ec2Var3.a;
                                                    if (x >= i3) {
                                                        if (P1 > hl.M(26.0f) + M + ec2Var3.c) {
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
                                                    ed4.g(e, z2);
                                                    i3 = ec2Var3.a;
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
                                            s86Var.l(w86Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            trb trbVar = fc2Var2.dc;
                                            float[] fArr = fc2.Jd;
                                            w86 w86Var3 = new w86(clickableSpan, trbVar, f, f3, 0);
                                            fc2Var2.r4 = w86Var3;
                                            w86Var3.d(xrb.v0(fc2Var2.Q5.O3() ? xrb.Dc : xrb.Ce, fc2Var2.dc));
                                            fc2Var2.y0 = i10;
                                            fc2Var2.v4 = 4;
                                            fc2Var2.v();
                                            try {
                                                l86 b = fc2Var2.r4.b();
                                                int[] Z1 = fc2.Z1(spannable, fc2Var2.r4.i);
                                                b.d(ec2Var3.p, Z1[i], 0.0f);
                                                ec2Var3.p.getSelectionPath(Z1[i], Z1[1], b);
                                            } catch (Exception e4) {
                                                ed4.g(e4, true);
                                            }
                                            s86Var.a(fc2Var2.r4, 4);
                                            try {
                                                fc2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                ed4.g(e, z2);
                                                i3 = ec2Var3.a;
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
                    i3 = ec2Var3.a;
                    if (x >= i3 && x <= (i3 + fc2Var2.b7) - hl.M(31.0f) && P1 >= M) {
                        if (P1 > hl.M(26.0f) + M + ec2Var3.c) {
                            fc2Var2.i5 = i10;
                            vk8 vk8Var = ec2Var3.x;
                            boolean z5 = (vk8Var == null || !vk8Var.h || x <= (ec2Var3.a + fc2Var2.b7) - hl.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                ec2Var3.w.setHotspot(x, P1);
                                ec2Var3.w.setState(iArr2);
                                fc2Var2.invalidate();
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
                if (!z4 && this.s && (gk8Var = this.l) != null) {
                    hf0 hf0Var = gk8Var.a;
                    if (gk8Var.getBounds().contains(x, P1)) {
                        hf0Var.setHotspot(x, P1);
                        hf0Var.setState(gk8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    fc2Var2.t5 = i2;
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
        xk8 xk8Var;
        xk8 xk8Var2;
        fc2 fc2Var = this.a;
        a77 a77Var = fc2Var.Q5;
        if (a77Var != null && a77Var.D == 17 && !a77Var.n4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) fc2Var.P1(motionEvent);
            xk8 xk8Var3 = this.m;
            if (xk8Var3 != null) {
                if (xk8Var3.Y && xk8Var3.a.f && xk8Var3.L.e(x - xk8Var3.M, P1 - xk8Var3.N, action)) {
                    if (action == 0) {
                        fc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    fc2Var.g1 = true;
                    fc2Var.invalidate();
                    return true;
                }
                xk8 xk8Var4 = this.m;
                if ((xk8Var4.Y || xk8Var4.X) && xk8Var4.k(x, P1, action)) {
                    fc2Var.g1 = true;
                    fc2Var.invalidate();
                    return true;
                }
            }
            if (fc2Var.Q5.L0 && (xk8Var2 = this.n) != null) {
                if (xk8Var2.Y && xk8Var2.a.f && xk8Var2.L.e(x - xk8Var2.M, P1 - xk8Var2.N, action)) {
                    if (action == 0) {
                        fc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    fc2Var.g1 = true;
                    fc2Var.invalidate();
                    return true;
                }
                xk8 xk8Var5 = this.n;
                if ((xk8Var5.Y || xk8Var5.X) && xk8Var5.k(x, P1, action)) {
                    fc2Var.g1 = true;
                    fc2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                xk8 xk8Var6 = this.m;
                if (xk8Var6 != null && xk8Var6.T && xk8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    fc2Var.invalidate();
                    return true;
                }
                if (fc2Var.Q5.L0 && (xk8Var = this.n) != null && xk8Var.T && xk8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    fc2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                fc2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    xk8 xk8Var7 = this.m;
                    ImageReceiver imageReceiver = xk8Var7.b;
                    TLRPC.MessageMedia messageMedia = xk8Var7.U;
                    zb2 zb2Var = fc2Var.fb;
                    if (zb2Var != null) {
                        zb2Var.m(fc2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    xk8 xk8Var8 = this.n;
                    ImageReceiver imageReceiver2 = xk8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = xk8Var8.U;
                    zb2 zb2Var2 = fc2Var.fb;
                    if (zb2Var2 != null) {
                        zb2Var2.m(fc2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                fc2Var.invalidate();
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
        fc2 fc2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = fc2Var.f7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = fc2Var.f7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new lc0(fc2Var.a6, fc2Var, hl.M(16.0f), hl.M(7.0f), hl.O(1.0f));
                return;
            }
            return;
        }
        fc2Var.f7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = fc2Var.f7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, fc2Var.dc, fc2Var);
            fc2Var.f7[i3].k(false);
            fc2Var.f7[i3].j(true);
            fc2Var.f7[i3].d(9);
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
        fc2 fc2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f4;
        mc2 mc2Var;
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
        a67 a67Var;
        ll8 ll8Var;
        hn hnVar;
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
        vk8 vk8Var;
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
        fc2 fc2Var2 = this.a;
        ArrayList arrayList3 = fc2Var2.Q4;
        int[] iArr2 = fc2Var2.L2;
        Drawable[] drawableArr2 = fc2Var2.J2;
        RectF rectF3 = fc2Var2.c4;
        mc2 mc2Var2 = fc2Var2.vb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (fc2Var2.Q5.O3()) {
            a2 = fc2Var2.a2(xrb.Wc);
            a22 = fc2Var2.a2(fc2Var2.A2() ? xrb.ec : xrb.jc);
            a23 = fc2Var2.a2(xrb.Yc);
        } else {
            a2 = fc2Var2.a2(xrb.Vc);
            a22 = fc2Var2.a2(fc2Var2.A2() ? xrb.fe : xrb.ee);
            a23 = fc2Var2.a2(xrb.Xc);
        }
        xrb.O2.setColor(a2);
        TextPaint textPaint = xrb.P2;
        textPaint.linkColor = a23;
        textPaint.setColor(a2);
        xrb.M2.setColor(a2);
        xrb.T2.setColor(a22);
        xrb.F2.setColor(a22);
        xrb.I2.setColor(a22);
        canvas4.save();
        int i37 = fc2Var2.Q5.L0 ? this.g : 0;
        if (mc2Var2.i3) {
            float f18 = i37;
            f = hl.S1(mc2Var2.h3 ? this.g : 0.0f, f18, mc2Var2.L1);
            float f19 = f - f18;
            canvas4.translate(0.0f, f19);
            f2 = f19;
        } else {
            f = i37;
            f2 = 0.0f;
        }
        float f20 = f2;
        if (mc2Var2.G2) {
            int i38 = fc2Var2.hb;
            i = a2;
            i2 = a22;
            f3 = 0.0f;
            canvas4.translate(0.0f, hl.V1(mc2Var2.L1, mc2Var2.H2, i38) + (-i38));
        } else {
            i = a2;
            i2 = a22;
            if (mc2Var2.u2) {
                float f21 = fc2Var2.hb;
                float f22 = mc2Var2.L1;
                float A = se4.A(1.0f, f22, mc2Var2.v2, f21 * f22);
                if (fc2Var2.Q5.m5()) {
                    A -= fc2Var2.hb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, A);
            } else {
                f3 = 0.0f;
            }
        }
        if (mc2Var2.x0) {
            canvas4.translate(f3, mc2Var2.k0);
        }
        if (fc2Var2.Q5.O3()) {
            M = hl.M(11.0f) + (fc2Var2.d7 - fc2Var2.b7);
        } else {
            M = fc2Var2.Y6 ? hl.M(91.0f) : fc2Var2.b3() ? hl.M(68.0f) : hl.M(20.0f);
        }
        boolean z = mc2Var2.x0;
        if (z) {
            M += mc2Var2.h0;
        }
        float f23 = M;
        float f24 = fc2Var2.b7;
        if (z) {
            f24 += mc2Var2.i0 - mc2Var2.h0;
        }
        float f25 = f24;
        int M3 = (int) (f23 - hl.M(9.0f));
        float f26 = f23 + f25;
        int M4 = (int) (f26 - hl.M(22.0f));
        if (f > hl.M(8.0f)) {
            if (fc2Var2.n8 == null) {
                fc2Var2.n8 = new qe9(fc2Var2);
            }
            RectF rectF4 = hl.P;
            rectF4.set(0.0f, hl.M(5.0f), f25 - hl.M(33.0f), f - hl.M(3.0f));
            rectF4.offset(f23 + hl.M(1.0f), ((((hl.M(10.0f) + fc2Var2.hb) + this.q) + fc2Var2.u3) + i37) - f);
            fc2Var2.n8.a(fc2Var2.Q5, fc2Var2.wa, fc2Var2.xa, fc2Var2.dc, 3);
            int i39 = a23;
            i5 = i37;
            int i40 = i2;
            iArr = iArr2;
            drawableArr = drawableArr2;
            i4 = M4;
            j = j4;
            int i41 = i;
            fc2Var2.n8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
            canvas4 = canvas;
            fc2Var2.n8.f(canvas4, rectF4, 1.0f);
            if (fc2Var2.q3 != null) {
                int color = xrb.a3.getColor();
                xrb.a3.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                xk8 xk8Var = this.n;
                if (xk8Var != null && xk8Var.T) {
                    int M5 = hl.M(10.0f) + ((int) rectF4.left);
                    int M6 = (((int) (rectF4.top + (this.g - hl.M(8.0f)))) - this.f) - hl.M(8.0f);
                    this.n.setBounds(M5, M6, this.e + M5, this.f + M6);
                    this.n.b(fc2Var2.Q5.N3());
                    xk8 xk8Var2 = this.n;
                    fc2Var2.a2(fc2Var2.Q5.N3() ? xrb.Ec : xrb.Ze);
                    mob mobVar = xk8Var2.r;
                    if (mobVar != null) {
                        mobVar.m(i41);
                    }
                    mob mobVar2 = xk8Var2.s;
                    if (mobVar2 != null) {
                        mobVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = xrb.Y2.getColor();
                    xrb.Y2.setColor(fc2Var2.n8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + hl.M(10.0f), rectF4.top + hl.M(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    xrb.Y2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != fc2Var2.n8.h()) {
                            this.i = fc2Var2.n8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        fc2Var2.w5 = ((int) rectF4.right) - hl.M(16.33f);
                        fc2Var2.x5 = hl.M(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, fc2Var2.w5, fc2Var2.x5);
                        int A2 = dp1.A(2, fc2Var2.w5, this.h);
                        int y = dp1.y(2, fc2Var2.x5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(A2, y, drawable.getIntrinsicWidth() + A2, this.h.getIntrinsicHeight() + y);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                xrb.b3.setColor(xrb.a3.getColor());
                xrb.b3.linkColor = i39;
                float M7 = rectF4.left + hl.M(10.0f);
                fc2Var2.u5 = M7;
                float M8 = rectF4.top + hl.M(25.0f);
                fc2Var2.v5 = M8;
                y67 y67Var = fc2Var2.q3;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                mc2Var = mc2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                fc2Var2.f1(M7, M8, canvas, y67Var.e, y67Var.d, true, 1.0f, true, false, false, true);
                float M9 = rectF4.left + hl.M(10.0f);
                float M10 = rectF4.top + hl.M(25.0f);
                y67 y67Var2 = fc2Var2.q3;
                fc2Var2.I0(M9, M10, canvas, y67Var2.e, fc2Var2.Ra, true, 1.0f, y67Var2.d, true);
                fc2Var = fc2Var2;
                canvas4 = canvas;
                canvas4.restore();
                xrb.a3.setColor(color);
            } else {
                f4 = 1.0f;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                mc2Var = mc2Var2;
                i = i41;
                arrayList = arrayList3;
                fc2Var = fc2Var2;
            }
        } else {
            i3 = M3;
            i4 = M4;
            j = j4;
            i5 = i37;
            fc2Var = fc2Var2;
            drawableArr = drawableArr2;
            rectF = rectF3;
            i6 = i2;
            f4 = 1.0f;
            mc2Var = mc2Var2;
            arrayList = arrayList3;
            iArr = iArr2;
        }
        if (fc2Var.o2 != null) {
            canvas4.save();
            canvas4.translate(f23 + fc2Var.getExtraTextX(), hl.M(15.0f) + fc2Var.hb + this.q + fc2Var.u3 + i5);
            int alpha = xrb.O2.getAlpha();
            if (mc2Var.l3 != null) {
                xrb.O2.setAlpha((int) (mc2Var.L1 * alpha));
            }
            fc2Var.o2.draw(canvas4);
            StaticLayout staticLayout2 = fc2Var.o2;
            hm.drawAnimatedEmojis(canvas4, staticLayout2, fc2Var.Qa, 0.0f, null, 0.0f, 0.0f, 0.0f, mc2Var.l3 != null ? mc2Var.L1 : f4, fc2Var.L1(1, staticLayout2.getPaint().getColor()));
            if (mc2Var.l3 != null) {
                xrb.O2.setAlpha(alpha);
            }
            int height = fc2Var.o2.getHeight();
            if (mc2Var.l3 != null) {
                xrb.O2.setAlpha((int) ((f4 - mc2Var.L1) * alpha));
                mc2Var.l3.draw(canvas4);
                xrb.O2.setAlpha(alpha);
                StaticLayout staticLayout3 = mc2Var.l3;
                hm.drawAnimatedEmojis(canvas4, staticLayout3, mc2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - mc2Var.L1, fc2Var.L1(1, staticLayout3.getPaint().getColor()));
                i7 = hl.V1(mc2Var.L1, mc2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        xk8 xk8Var3 = this.m;
        if (xk8Var3 == null || !xk8Var3.T) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int M11 = (hl.M(fc2Var.hb > 0 ? 11.0f : 5.0f) + fc2Var.hb) - ((int) f20);
            f5 = f23;
            int M12 = hl.M(2.0f) + (((int) f5) - hl.M(9.0f));
            this.m.setBounds(M12, M11, this.o + M12, this.p + M11);
            this.m.b(fc2Var.Q5.N3());
            xk8 xk8Var4 = this.m;
            fc2Var.a2(fc2Var.Q5.N3() ? xrb.Ec : xrb.Ze);
            mob mobVar3 = xk8Var4.r;
            i9 = i;
            if (mobVar3 != null) {
                mobVar3.m(i9);
            }
            mob mobVar4 = xk8Var4.s;
            i8 = i6;
            if (mobVar4 != null) {
                mobVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int M13 = hl.M(20.0f) + i7 + fc2Var.hb + this.q + fc2Var.u3 + i5;
        if (fc2Var.e3 != null) {
            canvas4.save();
            canvas4.translate(fc2Var.g3 + f5 + fc2Var.getExtraTextX(), M13);
            fc2Var.e3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia n1 = a77.n1(fc2Var.Q5.k);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                if (!tL_messageMediaPoll.poll.quiz || (!(fc2Var.W4 || fc2Var.X4 || fc2Var.Y4 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    fc2Var.o5 = -1;
                } else {
                    Drawable b2 = fc2Var.b2(fc2Var.Q5.O3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (fc2Var.Z4) {
                        b2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        b2.setAlpha(lq7.d4);
                    }
                    fc2Var.o5 = (int) (((f26 - hl.M(23.0f)) - b2.getIntrinsicWidth()) - hl.M(8.0f));
                    fc2Var.p5 = M13 - hl.M(6.0f);
                    int w = dp1.w(2, fc2Var.o5, b2);
                    f7 = 0.3f;
                    int i42 = dp1.i(2, fc2Var.p5, b2);
                    i10 = 2;
                    if (fc2Var.r5) {
                        float f27 = fc2Var.s5;
                        if (f27 < f4) {
                            f6 = 2.0f;
                            f17 = sn.a.getInterpolation(f27);
                            int intrinsicWidth = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                            int intrinsicHeight = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                            b2.setBounds(w - intrinsicWidth, i42 - intrinsicHeight, w + intrinsicWidth, i42 + intrinsicHeight);
                            b2.draw(canvas4);
                        }
                    }
                    f6 = 2.0f;
                    f17 = fc2Var.s5;
                    int intrinsicWidth2 = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                    b2.setBounds(w - intrinsicWidth2, i42 - intrinsicHeight2, w + intrinsicWidth2, i42 + intrinsicHeight2);
                    b2.draw(canvas4);
                }
            } else {
                f6 = 2.0f;
                f7 = 0.3f;
                i10 = 2;
                fc2Var.o5 = -1;
            }
            if (this.I == null || fc2Var.j6) {
                r12 = 0;
            } else {
                r12 = 0;
                int ceil = (int) Math.ceil(fc2Var.e3.getLineLeft(0));
                int i43 = fc2Var.g3;
                if (i43 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(fc2Var.e3.getLineWidth(0))) + f5 + hl.M(7.0f) + fc2Var.getExtraTextX();
                } else {
                    if (i43 != 0) {
                        M2 = (i43 + f5) - hl.M(23.0f);
                        extraTextX = fc2Var.getExtraTextX();
                    } else {
                        M2 = (ceil + f5) - hl.M(23.0f);
                        extraTextX = fc2Var.getExtraTextX();
                    }
                    f16 = M2 - extraTextX;
                }
                if (fc2Var.c5 && this.C) {
                    lc0 lc0Var = this.I;
                    boolean z2 = fc2Var.b5;
                    float f28 = this.r;
                    if (z2) {
                        f28 = (f4 - f28) / f7;
                    }
                    lc0Var.setAlpha((int) (xxe.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(lq7.d4);
                }
                this.I.setBounds((int) f16, M13 - hl.M(1.0f), (int) (this.I.c.d.f.a + f16), hl.M(16.0f) + (M13 - hl.M(1.0f)));
                lc0 lc0Var2 = this.I;
                Paint paint = fc2Var.L6.c;
                lc0Var2.c(canvas4);
            }
        } else {
            f6 = 2.0f;
            r12 = 0;
            f7 = 0.3f;
            i10 = 2;
        }
        if (((fc2Var.X4 || fc2Var.W4 || fc2Var.Y4) && !fc2Var.Z4) || (poll2 = fc2Var.j5) == null || !poll2.quiz || poll2.close_period == 0 || !fc2Var.j6) {
            i11 = i9;
            i12 = i8;
            f8 = 13.0f;
            i13 = -1;
            j2 = j;
        } else {
            i12 = i8;
            long max = Math.max(0L, (fc2Var.j5.close_date * 1000) - ConnectionsManager.getInstance(fc2Var.a6).getCurrentTimeMillis());
            i11 = i9;
            if (this.z != null) {
                f15 = 1000.0f;
            } else {
                f15 = 1000.0f;
            }
            this.z = hl.i0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(xrb.T2.measureText(r6));
            this.y = max;
            if (max <= 0 && !fc2Var.X4) {
                if (fc2Var.Q5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    fc2Var.Q5.w0 = 0L;
                }
                fc2Var.fb.d2();
            }
            int M14 = (fc2Var.L6.getBounds().right - this.A) - hl.M(fc2Var.Q5.O3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                xrb.T2.setColor(fc2Var.a2(fc2Var.Q5.O3() ? xrb.ha : xrb.ga));
            }
            if (this.B) {
                xrb.T2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, M14, hl.M(11.0f) + M13, xrb.T2);
            xrb.Z1.setColor(xrb.T2.getColor());
            int v = jl9.v(13.0f, this.A, M14);
            int M15 = hl.M(5.1f);
            int M16 = hl.M(6.0f) + M13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(v - M15, M16 - M15, v + M15, M15 + M16);
                float min = (max / (Math.min(60, fc2Var.j5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, xrb.Z1);
                fc2Var.m5.a(min, fc2Var.Z4 ? 1.0f - this.r : 1.0f, canvas, xrb.Z1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(v, M16, M15, xrb.Z1);
            }
            if (max > 60000 || this.H != 0.0f) {
                xrb.Z1.setAlpha((int) (this.H * 255.0f));
                float f30 = v;
                canvas4.drawLine(f30 - (hl.M(2.1f) * this.H), M16 - hl.M(7.5f), (hl.M(2.1f) * this.H) + f30, M16 - hl.M(7.5f), xrb.Z1);
                float f31 = M16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (hl.M(3.0f) * this.H), f30, f31, xrb.Z1);
                if (max <= 60000) {
                    j2 = j;
                    float f32 = this.H - (j2 / 180.0f);
                    this.H = f32;
                    if (f32 < 0.0f) {
                        this.H = 0.0f;
                    }
                    fc2Var.invalidate();
                }
            }
            j2 = j;
            fc2Var.invalidate();
        }
        if (drawableArr[r12] != null && ((i36 = iArr[r12]) == 1 || i36 == 3)) {
            if (i36 == 3) {
                canvas4.save();
                float f33 = fc2Var.s5;
                canvas4.scale(f33, f33, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
                canvas4.restore();
            }
        }
        boolean C4 = fc2Var.Q5.C4();
        TLRPC.Poll poll3 = fc2Var.j5;
        boolean z3 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z4 = (C4 && fc2Var.Q5.q()) ? true : r12;
        boolean z5 = (fc2Var.W4 && !this.w && this.v) ? true : r12;
        if (!this.C || z5) {
            f9 = 255.0f;
        } else {
            boolean z6 = fc2Var.b5;
            float f34 = this.r;
            if (z6) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i44 = (int) f9;
        int max2 = Math.max(fc2Var.S4, (int) r12);
        while (true) {
            int i45 = fc2Var.T4;
            if (i45 == i13) {
                i45 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i45, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            ec2 ec2Var = (ec2) arrayList4.get(max2);
            ec2Var.a = (int) f5;
            int i46 = ec2Var.b;
            int i47 = ec2Var.c;
            if (ec2Var.A != null) {
                i46 = hl.V1(mc2Var.L1, ec2Var.C, i46);
                i47 = hl.V1(mc2Var.L1, ec2Var.D, i47);
            }
            int i48 = i47;
            TLRPC.TodoItem todoItem = ec2Var.t;
            if ((todoItem == null || todoItem.id != fc2Var.c6) && (((bArr = fc2Var.e6) == null || Arrays.equals(ec2Var.s.option, bArr)) && ((pollAnswer = ec2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, fc2Var.d6)))) {
                canvas4.save();
                int i49 = i12;
                int p1 = xrb.p1(0.12f, i49);
                if (ec2Var.v != p1) {
                    hf0 hf0Var = ec2Var.w;
                    ec2Var.v = p1;
                    i18 = i44;
                    xrb.F1(hf0Var, p1, false);
                } else {
                    i18 = i44;
                }
                long j5 = j2;
                ec2Var.w.setBounds((int) (f5 - hl.M(8.0f)), (fc2Var.hb + i46) - hl.M(f8), (int) (f26 - hl.M(23.0f)), hl.M(f8) + fc2Var.hb + i46 + i48);
                ec2Var.w.draw(canvas4);
                canvas4.restore();
                vk8 vk8Var2 = ec2Var.x;
                if (vk8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    vk8Var2.setBounds(i19, (fc2Var.hb + i46) - hl.M(f8), i21, hl.M(f8) + fc2Var.hb + i46 + i48);
                    i20 = i11;
                    ec2Var.x.k(i20);
                    vk8 vk8Var3 = ec2Var.x;
                    Paint paint2 = fc2Var.L6.c;
                    vk8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                ec2Var.m = hl.M(z4 ? 48.0f : 35.0f) + f5;
                ec2Var.n = fc2Var.hb + i46;
                canvas4.translate(hl.M(z4 ? 48.0f : 35.0f) + f5, i46 + fc2Var.hb);
                if (mc2Var.x0) {
                    canvas4.translate(0.0f, mc2Var.k0);
                }
                int alpha2 = xrb.P2.getAlpha();
                if (ec2Var.A != null) {
                    i22 = alpha2;
                    xrb.P2.setAlpha((int) (alpha2 * mc2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (C4 && z4 && ec2Var.q != null && (checkBoxBase2 = fc2Var.f7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-hl.M(7.66f)) * progress);
                    ec2Var.n = ((-hl.M(7.66f)) * progress) + ec2Var.n;
                }
                if (max2 == fc2Var.y0 && fc2Var.u4.h(canvas4, 4)) {
                    fc2Var.invalidate();
                }
                if (ec2Var.o && (vk8Var = ec2Var.x) != null) {
                    canvas4.translate(-vk8Var.d(hl.M(7.0f)), 0.0f);
                }
                ec2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = ec2Var.p;
                dm dmVar = ec2Var.r;
                if (ec2Var.A != null) {
                    int i50 = i20;
                    f12 = mc2Var.L1;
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
                hm.drawAnimatedEmojis(canvas, staticLayout4, dmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, fc2Var.L1(1, staticLayout4.getPaint().getColor()));
                if (ec2Var.A != null) {
                    xrb.P2.setAlpha((int) ((1.0f - mc2Var.L1) * i51));
                    ec2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = ec2Var.A;
                    hm.drawAnimatedEmojis(canvas, staticLayout5, ec2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - mc2Var.L1, fc2Var.L1(1, staticLayout5.getPaint().getColor()));
                    xrb.P2.setAlpha(i51);
                }
                canvas.restore();
                if (C4 && z4 && ec2Var.q != null && (checkBoxBase = fc2Var.f7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        mob mobVar5 = ec2Var.q;
                        mobVar5.p = f25 - hl.M(8.0f);
                        mobVar5.c(0.0f, (ec2Var.q.h() / f6) + (ec2Var.p.getHeight() - hl.M(6.0f)), progress2, i49, canvas);
                        i29 = i49;
                        canvas2 = canvas;
                        xrb.P2.setAlpha(i51);
                        if (!C4 || ((!fc2Var.W4 || (!this.w && this.v)) && !fc2Var.X4 && !fc2Var.Y4 && ((!this.x || (this.v && !this.w)) && (!this.C || z5)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = fc2Var.j5;
                            if (poll4 == null || !poll4.quiz) {
                                xrb.S1.setColor(fc2Var.a2(fc2Var.Q5.O3() ? xrb.qc : xrb.oe));
                            } else {
                                boolean z7 = ec2Var.l;
                                a77 a77Var = fc2Var.Q5;
                                int i52 = z7 ? a77Var.O3() ? xrb.fa : xrb.ea : a77Var.O3() ? xrb.ha : xrb.ga;
                                if (!fc2Var.L6.l() || xrb.d1(i52)) {
                                    xrb.S1.setColor(fc2Var.a2(i52));
                                } else {
                                    xrb.S1.setColor(fc2Var.a2(fc2Var.Q5.O3() ? xrb.qc : xrb.oe));
                                }
                            }
                            if (this.C && !z5) {
                                float f35 = i28;
                                xrb.M2.setAlpha((int) ((xrb.M2.getAlpha() / 255.0f) * f35));
                                xrb.S1.setAlpha((int) (f35 * (xrb.S1.getAlpha() / 255.0f)));
                            }
                            boolean z8 = ec2Var.i || ec2Var.k || ((poll = fc2Var.j5) != null && poll.quiz && ec2Var.l && (fc2Var.W4 || fc2Var.X4 || fc2Var.Y4 || (this.x && (!this.v || this.w))));
                            int i53 = ec2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(xxe.b((int) Math.ceil(((ec2Var.d - i53) * this.r) + i53), 0, 100)));
                            float ceil2 = (-hl.M(6.5f)) - ((int) Math.ceil(xrb.M2.measureText(format)));
                            float M17 = hl.M(14.0f);
                            if (!z8 || (staticLayout = ec2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = fc2Var.U4;
                                    canvas2.drawText(format, ceil2, M17 + f14, xrb.M2);
                                    int M18 = fc2Var.b7 - hl.M(76.0f);
                                    float f36 = ec2Var.h;
                                    float f37 = ((ec2Var.g - f36) * this.r) + f36;
                                    if (z5) {
                                        int color3 = xrb.S1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float M19 = M18 - (this.u ? hl.M(37.33f) : 0);
                                        i35 = i25;
                                        xrb.S1.setColor(fn2.o(i35, (alpha3 << 4) / lq7.d4));
                                        float f38 = f37 * M19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - hl.M(f6), 0.0f), hl.M(6.0f) + i48, M19, hl.M(11.0f) + i48);
                                        canvas2.drawRoundRect(rectF2, hl.M(f6), hl.M(f6), xrb.S1);
                                        xrb.S1.setColor(color3);
                                        rectF2.set(0.0f, hl.M(6.0f) + i48, f38, hl.M(11.0f) + i48);
                                        canvas2.drawRoundRect(rectF2, hl.M(f6), hl.M(f6), xrb.S1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z8) {
                                        i25 = i35;
                                    } else {
                                        float M20 = rectF2.left - hl.M(15.5f);
                                        float centerY = rectF2.centerY() + fc2Var.U4;
                                        float M21 = hl.M(7.0f);
                                        float M22 = hl.M(z3 ? 4.5f : 7.0f);
                                        float f39 = M20 - M21;
                                        float f40 = centerY - M21;
                                        float f41 = M20 + M21;
                                        float f42 = centerY + M21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = fc2Var.j5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || ec2Var.l) ? xrb.K4[fc2Var.Q5.O3() ? 1 : 0] : xrb.L4[fc2Var.Q5.O3() ? 1 : 0];
                                        jf0.u(drawable2, M20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (fc2Var.rd == null) {
                                            Paint paint3 = new Paint(1);
                                            fc2Var.rd = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        fc2Var.rd.setColor(xrb.S1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, M22, M22, fc2Var.rd);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, M17 + f14, xrb.M2);
                            int M182 = fc2Var.b7 - hl.M(76.0f);
                            float f362 = ec2Var.h;
                            float f372 = ((ec2Var.g - f362) * this.r) + f362;
                            if (z5) {
                            }
                            if (z8) {
                            }
                        }
                        if (!C4 || (!(fc2Var.W4 || fc2Var.X4 || fc2Var.Y4 || (this.x && (!this.v || this.w))) || z5 || this.C)) {
                            if (fc2Var.A2()) {
                                xrb.a2.setColor(fc2Var.a2(fc2Var.Q5.O3() ? xrb.rc : xrb.pe));
                            } else {
                                xrb.a2.setColor(fc2Var.a2(fc2Var.Q5.O3() ? xrb.sc : xrb.qe));
                            }
                            if (this.C && !z5) {
                                xrb.a2.setAlpha((int) ((255 - i28) * (xrb.a2.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-hl.M(f6), hl.M(f8) + i48, f25 - hl.M(z4 ? 71.0f : 58.0f), hl.M(f8) + i48, xrb.a2);
                            if (C4) {
                                if (fc2Var.Z4) {
                                    i31 = i24;
                                    if (i31 != fc2Var.d5 || z5) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (fc2Var.Q5.O3()) {
                                                xrb.X1.setColor(fc2Var.a2(fc2Var.A2() ? xrb.Lb : xrb.Kb));
                                            } else {
                                                xrb.X1.setColor(fc2Var.a2(fc2Var.A2() ? xrb.sd : xrb.rd));
                                            }
                                            if (this.C && !z5) {
                                                xrb.X1.setAlpha((int) ((255 - i28) * (xrb.X1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -hl.M(z4 ? 35.0f : 22.0f);
                                            float M23 = hl.M(9.0f);
                                            float M24 = hl.M(z3 ? 8.0f : 8.5f);
                                            if (z3) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - M24, M23 - M24, f43 + M24, M24 + M23, hl.M(4.0f), hl.M(4.0f), xrb.X1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, M23, M24, xrb.X1);
                                                if (!z5) {
                                                }
                                            }
                                            int M25 = hl.M(z3 ? 8.0f : 8.5f);
                                            i32 = xrb.k7;
                                            if (fc2Var.Q5.O3() && fc2Var.a2(i32) == -1) {
                                                i32 = xrb.rb;
                                            }
                                            fc2Var.f7[i24].h(-1, fc2Var.Q5.O3() ? xrb.qc : xrb.oe, i32);
                                            i33 = M25 / 2;
                                            fc2Var.f7[i24].e((-hl.M(z4 ? 35.0f : 22.0f)) - i33, hl.M(9.0f) - i33, M25, M25);
                                            fc2Var.f7[i24].i(z3 ? hl.M(5.0f) : 0.0f);
                                            fc2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                                            fc2Var.f7[i24].a(canvas3);
                                            if (ec2Var.t != null && ec2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = fc2Var.f7[i24].getProgress();
                                                float S1 = hl.S1(0.5f, 1.0f, progress3);
                                                ec2Var.z.i0(hl.M(8.0f) + ((-hl.M(!z4 ? 35.0f : 22.0f)) - i33), hl.M(9.0f) - (hl.M(20.0f) / 2), hl.M(20.0f), hl.M(20.0f));
                                                ImageReceiver imageReceiver = ec2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), ec2Var.z.x(), lq7.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = ec2Var.z;
                                                canvas4.scale(S1, S1, imageReceiver2.L0, imageReceiver2.s());
                                                ec2Var.z.setAlpha(progress3);
                                                ec2Var.z.g(canvas4);
                                                canvas4.restore();
                                                canvas4.drawCircle(-hl.M(z4 ? 35.0f : 22.0f), hl.M(9.0f), hl.M(11.0f), this.J);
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
                                        xrb.X1.setColor(fc2Var.a2(fc2Var.Q5.O3() ? xrb.qc : xrb.oe));
                                        if (this.C && !z5) {
                                            xrb.X1.setAlpha((int) ((255 - i28) * (xrb.X1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-hl.M(z4 ? 35.0f : 22.0f)) - hl.M(8.5f), hl.M(9.0f) - hl.M(8.5f), hl.M(8.5f) + (-hl.M(23.0f)), hl.M(8.5f) + hl.M(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, fc2Var.e5, false, xrb.X1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z4) {
                                if (ec2Var.i) {
                                    if (this.L == null) {
                                        Path path = new Path();
                                        this.L = path;
                                        path.moveTo(-hl.M(3.66f), hl.M(0.16f));
                                        this.L.lineTo(hl.M(-1.0f), hl.M(3.0f));
                                        this.L.lineTo(hl.M(3.66f), hl.M(-3.0f));
                                    }
                                    if (this.K == null) {
                                        Paint paint5 = new Paint(1);
                                        this.K = paint5;
                                        paint5.setStyle(Paint.Style.STROKE);
                                        this.K.setStrokeCap(Paint.Cap.ROUND);
                                        this.K.setStrokeJoin(Paint.Join.ROUND);
                                    }
                                    this.K.setStrokeWidth(hl.M(1.833f));
                                    this.K.setColor(fc2Var.a2(fc2Var.Q5.O3() ? xrb.qc : xrb.oe));
                                    canvas4.save();
                                    canvas4.translate(-hl.M(z4 ? 35.0f : 22.0f), hl.M(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    xrb.a2.setColor(fc2Var.a2(fc2Var.Q5.O3() ? xrb.qc : xrb.oe));
                                    canvas4.drawCircle(-hl.M(z4 ? 35.0f : 22.0f), hl.M(9.0f), hl.M(2.5f), xrb.a2);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (fc2Var.Q5.O3()) {
                            }
                            if (this.C) {
                                xrb.X1.setAlpha((int) ((255 - i28) * (xrb.X1.getAlpha() / 255.0f)));
                            }
                            float f432 = -hl.M(z4 ? 35.0f : 22.0f);
                            float M232 = hl.M(9.0f);
                            float M242 = hl.M(z3 ? 8.0f : 8.5f);
                            if (z3) {
                            }
                            int M252 = hl.M(z3 ? 8.0f : 8.5f);
                            i32 = xrb.k7;
                            if (fc2Var.Q5.O3()) {
                                i32 = xrb.rb;
                            }
                            fc2Var.f7[i24].h(-1, fc2Var.Q5.O3() ? xrb.qc : xrb.oe, i32);
                            i33 = M252 / 2;
                            fc2Var.f7[i24].e((-hl.M(z4 ? 35.0f : 22.0f)) - i33, hl.M(9.0f) - i33, M252, M252);
                            fc2Var.f7[i24].i(z3 ? hl.M(5.0f) : 0.0f);
                            fc2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                            fc2Var.f7[i24].a(canvas3);
                            if (ec2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = fc2Var.f7[i24].getProgress();
                                float S12 = hl.S1(0.5f, 1.0f, progress32);
                                ec2Var.z.i0(hl.M(8.0f) + ((-hl.M(!z4 ? 35.0f : 22.0f)) - i33), hl.M(9.0f) - (hl.M(20.0f) / 2), hl.M(20.0f), hl.M(20.0f));
                                ImageReceiver imageReceiver3 = ec2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), ec2Var.z.x(), lq7.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = ec2Var.z;
                                canvas4.scale(S12, S12, imageReceiver22.L0, imageReceiver22.s());
                                ec2Var.z.setAlpha(progress32);
                                ec2Var.z.g(canvas4);
                                canvas4.restore();
                                canvas4.drawCircle(-hl.M(z4 ? 35.0f : 22.0f), hl.M(9.0f), hl.M(11.0f), this.J);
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
                xrb.P2.setAlpha(i51);
                if (C4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (C4) {
                }
                if (fc2Var.A2()) {
                }
                if (this.C) {
                    xrb.a2.setAlpha((int) ((255 - i28) * (xrb.a2.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-hl.M(f6), hl.M(f8) + i48, f25 - hl.M(z4 ? 71.0f : 58.0f), hl.M(f8) + i48, xrb.a2);
                if (C4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (fc2Var.Q5.O3()) {
                }
                if (this.C) {
                }
                float f4322 = -hl.M(z4 ? 35.0f : 22.0f);
                float M2322 = hl.M(9.0f);
                float M2422 = hl.M(z3 ? 8.0f : 8.5f);
                if (z3) {
                }
                int M2522 = hl.M(z3 ? 8.0f : 8.5f);
                i32 = xrb.k7;
                if (fc2Var.Q5.O3()) {
                }
                fc2Var.f7[i24].h(-1, fc2Var.Q5.O3() ? xrb.qc : xrb.oe, i32);
                i33 = M2522 / 2;
                fc2Var.f7[i24].e((-hl.M(z4 ? 35.0f : 22.0f)) - i33, hl.M(9.0f) - i33, M2522, M2522);
                fc2Var.f7[i24].i(z3 ? hl.M(5.0f) : 0.0f);
                fc2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                fc2Var.f7[i24].a(canvas3);
                if (ec2Var.t != null) {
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
            ec2 ec2Var2 = (ec2) b00.g(1, arrayList5);
            int i58 = ec2Var2.b;
            int i59 = ec2Var2.c;
            if (ec2Var2.A != null) {
                i58 = hl.V1(mc2Var.L1, ec2Var2.C, i58);
                i59 = hl.V1(mc2Var.L1, ec2Var2.D, i59);
            }
            i14 = fc2Var.hb + i58 + i59;
        }
        if (this.s) {
            i15 = mc2Var.V2 ? hl.V1(mc2Var.L1, mc2Var.X2, fc2Var.Q1) : fc2Var.Q1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i57;
            i17 = i56;
        } else {
            int M26 = hl.M(f8) + i14;
            int M27 = hl.M(44.33f);
            gk8 gk8Var = this.l;
            TLRPC.Poll poll6 = fc2Var.j5;
            gk8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? xrb.I2 : xrb.F2).getColor());
            i16 = i57;
            i17 = i56;
            this.l.setBounds(i16, M26, i17, M27 + M26);
            this.l.draw(canvas4);
            if (fc2Var.fb != null) {
                canvas4.save();
                canvas4.translate(i16, M26);
                fc2Var.fb.h1(fc2Var);
                canvas4.restore();
            }
            if ((!fc2Var.W4 && !fc2Var.X4 && !fc2Var.Y4) || z5 || this.C) {
                int color4 = xrb.a2.getColor();
                if (fc2Var.A2()) {
                    xrb.a2.setColor(fc2Var.a2(fc2Var.Q5.O3() ? xrb.sc : xrb.qe));
                } else {
                    xrb.a2.setColor(fc2Var.a2(fc2Var.Q5.O3() ? xrb.rc : xrb.pe));
                }
                if (this.C && !z5) {
                    xrb.a2.setAlpha((int) ((255 - i54) * (xrb.a2.getAlpha() / 255.0f)));
                }
                float f45 = M26 + i15;
                canvas4.drawLine((f44 + hl.M(35.0f)) - hl.M(f6), f45, ((f44 + hl.M(35.0f)) + f25) - hl.M(58.0f), f45, xrb.a2);
                xrb.a2.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        ll8 ll8Var2 = this.k;
        float b = ll8Var2 != null ? ll8Var2.b() : 0.0f;
        float f46 = (C4 || (hnVar = fc2Var.z3) == null || !hnVar.isVisible()) ? 0.0f : 1.0f;
        boolean z9 = fc2Var.u2;
        float f47 = z9 ? 1.0f : 0.0f;
        if (z9) {
            int M28 = hl.M((fc2Var.Q5.O3() || fc2Var.C6 || fc2Var.K) ? f6 : 8.0f) + fc2Var.getCurrentBackgroundLeft();
            int M29 = hl.M(f8) + i14;
            if (fc2Var.Q5.O3()) {
                xrb.M2.setColor(fc2Var.a2(xrb.Ob));
            } else {
                xrb.M2.setColor(fc2Var.a2(xrb.Bd));
            }
            f10 = b;
            fc2Var.M2.set(M28, M29, fc2Var.D2 + M28, hl.M(44.0f) + M29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i55) {
                drawable3.setBounds(M28 - hl.M(this.b ? 6.0f : 0.0f), M29, fc2Var.D2 + M28, hl.M(44.0f) + M29);
                drawableArr[0].draw(canvas4);
            }
            if (fc2Var.Q5.S3() && (ll8Var = this.k) != null) {
                ll8Var.c(fc2Var.a2(fc2Var.Q5.O3() ? xrb.Ob : xrb.Bd));
                this.k.setBounds(i16, M29, i17, hl.M(44.0f) + M29);
                this.k.d((-hl.M(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (fc2Var.r2 != null) {
                canvas4.save();
                canvas4.translate(M28 + fc2Var.B2, hl.M(14.5f) + M29);
                fc2Var.r2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (fc2Var.y3 != null) {
                float M30 = ((1.0f - f46) * hl.M(6.0f)) + hl.M(25.0f) + i14;
                canvas4.save();
                if (mc2Var.x0) {
                    canvas4.translate(((fc2Var.getBackgroundDrawableRight() + mc2Var.i0) + (fc2Var.getBackgroundDrawableLeft() + mc2Var.h0)) / f6, M30);
                } else {
                    canvas4.translate((fc2Var.getBackgroundDrawableRight() + fc2Var.getBackgroundDrawableLeft()) / f6, M30);
                }
                fc2Var.y3.setBounds(-1, -1, 1, 1);
                hn hnVar2 = fc2Var.y3;
                TLRPC.Poll poll7 = fc2Var.j5;
                hnVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? xrb.I2 : xrb.F2).getColor());
                fc2Var.y3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (C4 || fc2Var.z3 == null) {
            f11 = 1.0f;
        } else {
            float M31 = (hl.M(3.0f) * f47) + se4.A(1.0f, f46, hl.M(6.0f), hl.M(41.0f) + i14);
            canvas4.save();
            if (mc2Var.x0) {
                canvas4.translate(((fc2Var.getBackgroundDrawableRight() + mc2Var.i0) + (fc2Var.getBackgroundDrawableLeft() + mc2Var.h0)) / f6, M31);
            } else {
                canvas4.translate((i16 + i17) / f6, M31);
            }
            fc2Var.z3.setBounds(-1, -1, 1, 1);
            hn hnVar3 = fc2Var.z3;
            TLRPC.Poll poll8 = fc2Var.j5;
            hnVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? xrb.I2 : xrb.F2).getColor());
            f11 = 1.0f;
            or3.b(canvas4, fc2Var.z3, 1.0f - f10);
            canvas4.restore();
        }
        j(j6);
        canvas4.restore();
        if (f10 >= f11) {
            fc2Var.c0(true);
        }
        a59 a59Var = fc2Var.o3;
        if (a59Var != null) {
            if ((a59Var.e || a59Var.f) && (a67Var = fc2Var.L6) != null) {
                canvas4.save();
                canvas4.clipPath(a67Var.n());
                Paint paint6 = fc2Var.o3.i;
                a77 a77Var2 = fc2Var.Q5;
                int a24 = fc2Var.a2((a77Var2 == null || !a77Var2.O3() || fc2Var.Q5.t1) ? xrb.Ld : xrb.Rb);
                xrb.h1();
                paint6.setColor(xrb.p1(0.2f, a24));
                fc2Var.o3.c(canvas4, fc2Var.o0, fc2Var.u0, a67Var.getBounds(), fc2Var.R1(true));
                canvas.restore();
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.Q4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ec2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        gk8 gk8Var = this.l;
        if (gk8Var != null) {
            gk8Var.a.setState(StateSet.NOTHING);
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
    public final void i(a77 a77Var, boolean z) {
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
        l89 l89Var;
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
        ec2 ec2Var;
        Boolean bool;
        hf0 Y;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i8;
        l89 l89Var2;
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
        ec2 ec2Var2;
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
        v8c v8cVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        hn hnVar;
        int currentTime;
        int i17;
        TLRPC.Message message2;
        v8c v8cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i18;
        boolean z17;
        int i19;
        a77 a77Var2 = a77Var;
        fc2 fc2Var = this.a;
        l89 l89Var3 = fc2Var.O;
        ArrayList arrayList5 = fc2Var.Q4;
        int i20 = fc2Var.a6;
        if (fc2Var.m5 == null) {
            fc2Var.m5 = new qwb();
        }
        fc2Var.Y4 = false;
        fc2Var.B0(0);
        fc2Var.v9 = true;
        fc2Var.F9 = !fc2Var.u6;
        fc2Var.O1 = false;
        int min = Math.min(hl.M(500.0f), a77Var2.l1());
        fc2Var.b7 = hl.M(31.0f) + min;
        TLRPC.MessageMedia n1 = a77.n1(a77Var2.k);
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
            fc2Var.X4 = z21;
            z2 = z18;
            fc2Var.Y4 = a77Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = xd6.L0(2131750647);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? xd6.L0(z23 ? 2131746164 : 2131754233) : z23 ? xd6.L0(2131746307) : xd6.L0(2131754234);
            }
            L0 = L02;
            fc2Var.j5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            fc2Var.k5 = pollResults2.results;
            fc2Var.l5 = pollResults2.total_voters;
            CharSequence charSequence6 = a77Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                a77Var2.l0();
                this.d = a77Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = fc2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = fc2Var.b7 - hl.M(38.0f);
                this.e = M2 - hl.M(18.0f);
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
                        this.n = new xk8(i20, fc2Var, fc2Var.dc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                    }
                    z17 = z19;
                    i19 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(a77Var2, tL_messageMediaPoll.results.solution_media, a77Var, i19, tk8.c(-3, a77Var2.k), !z);
                    xk8 xk8Var = this.n;
                    if (xk8Var.T) {
                        this.f = xk8Var.f(i19);
                    }
                    if (fc2Var.O0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(xd6.L0(2131746165), xrb.Y2, min - hl.M(30.0f), TextUtils.TruncateAt.END), xrb.Y2, min - hl.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                y67 y67Var = new y67(a77Var2, this.d, xrb.a3, i19 - hl.M(11.0f));
                fc2Var.q3 = y67Var;
                int M3 = hl.M(37.0f) + y67Var.b();
                int i22 = this.f;
                this.g = M3 + (i22 > 0 ? i22 + hl.M(14.0f) : 0);
                z3 = false;
                fc2Var.Ra = hm.update(0, (View) fc2Var, false, fc2Var.Ra, (ArrayList<x67>) fc2Var.q3.e);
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
            fc2Var.X4 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) n1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = xd6.L0((!todoList.others_can_complete || a77Var2.A0() == wec.h(i20).e()) ? 2131748214 : 2131748334);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (a77Var2.L2 && (message2 = a77Var2.k) != null && (v8cVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = v8cVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        fc2Var.W4 = a77Var2.U4();
        this.w = a77Var2.E2();
        float f4 = f;
        this.x = uxd.a(yl8.a(a77Var2), 7);
        if (fc2Var.W4) {
            a77Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = bw3.l(new SpannableStringBuilder(tL_textWithEntities.text), xrb.O2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable A5 = a77.A5(l, arrayList6, xrb.O2.getFontMetricsInt(), true);
            a77.a(A5, tL_textWithEntities.entities, fc2Var.Q5.O3(), false, false);
            charSequence = A5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, xrb.O2, (hl.M(2.0f) + min) - (fc2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        fc2Var.o2 = staticLayout;
        fc2Var.Qa = hm.update(0, (View) fc2Var, false, fc2Var.Qa, staticLayout);
        StaticLayout staticLayout2 = fc2Var.o2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i23 = 0; i23 < lineCount; i23++) {
                f2 = 0.0f;
                if (fc2Var.o2.getLineLeft(i23) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, xrb.T2, min, truncateAt), xrb.T2, (hl.M(2.0f) + min) - (fc2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        fc2Var.e3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = xd6.a0;
            if (!z8) {
                i17 = 0;
                if (z25) {
                    fc2Var.g3 = -((int) Math.ceil(fc2Var.e3.getLineLeft(0)));
                }
                fc2Var.g3 = i17;
            } else if (z25) {
                i17 = 0;
                fc2Var.g3 = i17;
            } else {
                fc2Var.g3 = (int) Math.ceil(r7 - fc2Var.e3.getLineWidth(0));
            }
        }
        int M4 = min - hl.M(a77Var2.O3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (fc2Var.j6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? xrb.I2 : xrb.F2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) n1;
                ellipsize = (fc2Var.Q5.O3() || fc2Var.Q5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? xd6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(a77.z0(tL_messageMediaToDo2))) : xd6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(a77.z0(tL_messageMediaToDo2)), ig3.k(wec.t0, fc2Var.Q5.Z0()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? xd6.L0(2131747852) : xd6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? xd6.L0(2131747853) : xd6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!fc2Var.X4 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) n1;
                int i24 = tL_messageMediaPoll2.poll.close_date;
                if (i24 > 0 && (currentTime = i24 - ConnectionsManager.getInstance(i20).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    my2 my2Var = this.j;
                    if (my2Var == null) {
                        my2Var = new my2(new u41((byte) 3, this, z26));
                        this.j = my2Var;
                    }
                    z9 = z5;
                    my2Var.a(currentTime);
                    hn hnVar2 = fc2Var.z3;
                    if (hnVar2 == null) {
                        hn hnVar3 = new hn(false, true, true);
                        fc2Var.z3 = hnVar3;
                        hnVar3.setCallback(fc2Var);
                        hnVar2 = fc2Var.z3;
                        hnVar2.b = 17;
                        hnVar2.N = hl.q.x;
                    }
                    hnVar2.w(hl.M(11.0f));
                    fc2Var.z3.u(((z9 || z6) ? xrb.I2 : xrb.F2).getColor());
                    fc2Var.z3.t(xd6.M(currentTime, z26), !z, true);
                    hnVar = fc2Var.y3;
                    if (hnVar == null) {
                        hn hnVar4 = new hn(false, true, true);
                        fc2Var.y3 = hnVar4;
                        hnVar4.setCallback(fc2Var);
                        hnVar = fc2Var.y3;
                        hnVar.b = 17;
                        hnVar.N = hl.q.x;
                    }
                    hnVar.w(hl.M(13.0f));
                    fc2Var.y3.u(((!z9 || z6) ? xrb.I2 : xrb.F2).getColor());
                    fc2Var.y3.t(ellipsize, !z, true);
                    fc2Var.x3 = null;
                }
            }
            z9 = z5;
            my2 my2Var2 = this.j;
            if (my2Var2 != null) {
                my2Var2.b();
            }
            fc2Var.z3 = null;
            hnVar = fc2Var.y3;
            if (hnVar == null) {
            }
            hnVar.w(hl.M(13.0f));
            fc2Var.y3.u(((!z9 || z6) ? xrb.I2 : xrb.F2).getColor());
            fc2Var.y3.t(ellipsize, !z, true);
            fc2Var.x3 = null;
        }
        fc2Var.Z2(a77Var2);
        e(z24 ? 30 : ef7.s1(i20).l4.R.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) n1).results) == null) {
            lc0 lc0Var = this.I;
            if (lc0Var != null) {
                lc0Var.d(null, false);
            }
        } else {
            lc0 lc0Var2 = this.I;
            if (lc0Var2 != null) {
                lc0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && fc2Var.Z4 && fc2Var.a5) {
            try {
                fc2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = fc2Var.O0 && (fc2Var.Z4 || fc2Var.b5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = fc2Var.P4;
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
                ec2 ec2Var3 = (ec2) obj5;
                ec2Var3.b();
                fc2 fc2Var2 = ec2Var3.E;
                hm.release(fc2Var2, ec2Var3.r);
                ec2Var3.r = null;
                hm.release(fc2Var2, ec2Var3.B);
                ec2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = fc2Var.O0 && (fc2Var.W4 || fc2Var.X4 || fc2Var.Y4);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i26 = 0; i26 < size2; i26++) {
                    ec2 ec2Var4 = (ec2) arrayList2.get(i26);
                    int i27 = ec2Var4.f;
                    ec2Var4.d = (int) Math.ceil(((ec2Var4.d - i27) * this.r) + i27);
                    float f7 = ec2Var4.h;
                    ec2Var4.g = ((ec2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            fc2Var.Z4 = false;
            fc2Var.d5 = -1;
            kba B = kba.B(i20);
            a77 a77Var3 = fc2Var.Q5;
            bArr = a77Var3 == null ? null : (byte[]) B.w.get("poll_" + a77Var3.D1());
        }
        int i28 = a77Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = fc2Var.o2;
        int height = i28 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i29 = 100;
        if (z2) {
            fc2Var.w1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) n1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    xk8 xk8Var2 = new xk8(i20, fc2Var, fc2Var.dc, false);
                    this.m = xk8Var2;
                    xk8Var2.b.s0(fc2Var.T0);
                }
                int M5 = ((fc2Var.b7 - hl.M(13.0f)) - hl.M(2.0f)) - hl.M(2.0f);
                l89Var = l89Var3;
                i2 = min;
                arrayList3 = arrayList2;
                obj3 = hm.class;
                obj4 = yv3.class;
                this.m.o(a77Var2, tL_messageMediaPoll3.attached_media, a77Var, M5, tk8.c(-2, a77Var2.k), !z);
                xk8 xk8Var3 = this.m;
                if (xk8Var3.T) {
                    this.o = M5;
                    int f8 = xk8Var3.f(M5);
                    this.p = f8;
                    int M6 = hl.M(4.0f) + hl.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (fc2Var.O0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                l89Var = l89Var3;
                i2 = min;
                obj3 = hm.class;
                obj4 = yv3.class;
            }
            ywb.b(tL_messageMediaPoll3.poll, wec.h(i20).e());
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
                a77 a77Var4 = fc2Var.Q5;
                int i35 = i31;
                if (!a77Var4.L2 || (message = a77Var4.k) == null || (v8cVar = message.translatedPoll) == null) {
                    i9 = i32;
                } else {
                    ArrayList arrayList11 = v8cVar.b;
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
                CharSequence n = bw3.n(new SpannableStringBuilder(pollAnswer.text.text), xrb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i38);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable B5 = a77.B5(n, arrayList13, xrb.P2.getFontMetricsInt(), true, 1.2f, i38);
                    z12 = z11;
                    bArr2 = bArr3;
                    i10 = 0;
                    a77.a(B5, pollAnswer.text.entities, fc2Var.Q5.O3(), false, false);
                    charSequence4 = B5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                    bArr2 = bArr3;
                    i10 = 0;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    i11 = ((hm[]) spannable.getSpans(i10, charSequence5.length(), obj3)).length + ((yv3[]) spannable.getSpans(i10, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    i11 = 0;
                }
                i33 = i38 + i11;
                if (arrayList != null) {
                    for (int i39 = 0; i39 < arrayList.size(); i39++) {
                        TLRPC.PollAnswer pollAnswer4 = ((ec2) arrayList.get(i39)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((ec2) arrayList.get(i39)).s.option, pollAnswer.option))) {
                            ec2Var2 = (ec2) arrayList.get(i39);
                            break;
                        }
                    }
                }
                ec2Var2 = null;
                ec2 ec2Var5 = new ec2(fc2Var);
                if (ec2Var2 != null) {
                    ec2Var5.v = ec2Var2.v;
                    ec2Var5.w = ec2Var2.w;
                    ec2Var5.x = ec2Var2.x;
                    ec2Var2.x = null;
                } else {
                    int a2 = fc2Var.a2(xrb.i6);
                    ec2Var5.v = a2;
                    ec2Var5.w = xrb.Y(a2, 0, 0);
                }
                if (ec2Var5.x == null) {
                    ec2Var5.x = new vk8(i20, fc2Var);
                }
                String c = tk8.c(pollAnswer.unshuffled_index, a77Var2.k);
                vk8 vk8Var = ec2Var5.x;
                vk8Var.f = this.u;
                ec2 ec2Var6 = ec2Var2;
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
                a77Var2 = a77Var;
                vk8Var.g(a77Var2, pollAnswer.media, a77Var, c, !z);
                if (fc2Var.O0) {
                    ec2Var5.a();
                }
                ec2Var5.w.setCallback(fc2Var);
                ec2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, xrb.P2, i2 - hl.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                ec2Var5.p = staticLayout5;
                ec2Var5.o = false;
                ec2Var5.r = hm.update(0, (View) fc2Var, false, ec2Var5.r, staticLayout5);
                ec2Var5.b = hl.M(52.0f) + i41;
                ec2Var5.c = ec2Var5.p.getHeight();
                ec2Var5.u = z29;
                if (ec2Var6 != null && ec2Var6.u != z29) {
                    StaticLayout staticLayout6 = ec2Var6.p;
                    ec2Var5.A = staticLayout6;
                    ec2Var5.B = hm.update(0, (View) fc2Var, false, ec2Var5.B, staticLayout6);
                    ec2Var5.C = ec2Var6.b;
                    ec2Var5.D = ec2Var6.c;
                }
                arrayList5.add(ec2Var5);
                arrayList8.add(ec2Var5);
                int v = jl9.v(26.66f, ec2Var5.c, i41);
                int lineCount2 = ec2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? ec2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && ec2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - hl.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i43 = 0;
                    while (i43 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i43);
                        int i44 = v;
                        int i45 = size6;
                        if (Arrays.equals(ec2Var5.s.option, pollAnswerVoters.option)) {
                            vk8 vk8Var2 = ec2Var5.x;
                            if (vk8Var2 != null) {
                                boolean z31 = !fc2Var.j6 && (fc2Var.W4 || fc2Var.Y4 || fc2Var.X4 || (this.x && (!this.v || this.w)));
                                vk8Var2.E.a(z31, (ec2Var6 == null || z) ? false : true);
                                vk8 vk8Var3 = ec2Var5.x;
                                int i46 = pollAnswerVoters.voters;
                                if (ec2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                vk8Var3.j(i46, z16);
                                ec2Var5.x.i(pollAnswerVoters.recent_voters, (ec2Var6 == null || z) ? false : true);
                                float e = ec2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) hl.M(10.0f)) > e;
                                ec2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i14 = i44;
                                } else {
                                    ec2Var5.c = hl.M(22.0f) + ec2Var5.c;
                                    i14 = hl.M(22.0f) + i44;
                                }
                                z14 = true;
                            } else {
                                i14 = i44;
                                z14 = false;
                            }
                            ec2Var5.i = pollAnswerVoters.chosen;
                            int i47 = pollAnswerVoters.voters;
                            ec2Var5.j = i47;
                            ec2Var5.l = pollAnswerVoters.correct;
                            if ((fc2Var.W4 || fc2Var.X4 || fc2Var.Y4 || (this.x && (!this.v || this.w))) && (i15 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = xxe.a(i47 / i15, f3, f4) * 100.0f;
                                i16 = (int) a;
                                ec2Var5.d = i16;
                                ec2Var5.e = a - i16;
                            } else {
                                f3 = f5;
                                ec2Var5.d = 0;
                                ec2Var5.e = f3;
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
                                ec2Var5.x.E.a(false, (ec2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i48 = 0;
                                while (i48 < size7) {
                                    arrayList4 = arrayList3;
                                    ec2 ec2Var7 = (ec2) arrayList4.get(i48);
                                    if (Arrays.equals(ec2Var5.s.option, ec2Var7.s.option)) {
                                        ec2Var5.f = ec2Var7.d;
                                        ec2Var5.h = ec2Var7.g;
                                        ec2Var5.k = ec2Var7.i;
                                        break;
                                    }
                                    i48++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = ec2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i13 = i35;
                                        fc2Var.d5 = i13;
                                        fc2Var.Z4 = true;
                                        fc2Var.a5 = true;
                                        bArr3 = null;
                                    } else {
                                        i13 = i35;
                                    }
                                    if (fc2Var.W4 || this.w || !this.v) {
                                        contains = fc2Var.Q5.x1.contains(ec2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = fc2Var.f7;
                                        if (contains) {
                                            checkBoxBaseArr[i13].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i13].g(false, false);
                                        }
                                    } else {
                                        fc2Var.f7[i13].g(ec2Var5.i, false);
                                    }
                                    fc2Var.f7[i13].e = 0.85f;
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
                            if (fc2Var.W4) {
                            }
                            contains = fc2Var.Q5.x1.contains(ec2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = fc2Var.f7;
                            if (contains) {
                            }
                            fc2Var.f7[i13].e = 0.85f;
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
                if (fc2Var.W4) {
                }
                contains = fc2Var.Q5.x1.contains(ec2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = fc2Var.f7;
                if (contains) {
                }
                fc2Var.f7[i13].e = 0.85f;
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
            zb2 zb2Var = fc2Var.fb;
            if (zb2Var == null || !zb2Var.Z() || !tL_messageMediaPoll3.poll.open_answers || fc2Var.X4 || a77Var2.r1 || a77Var2.j3() || tL_messageMediaPoll3.poll.answers.size() >= ef7.s1(i49).l4.R.f()) {
                height = i50;
            } else {
                if (this.l == null) {
                    gk8 gk8Var = new gk8(fc2Var.getContext(), fc2Var.dc);
                    this.l = gk8Var;
                    gk8Var.setCallback(fc2Var);
                    gk8Var.a.setCallback(fc2Var);
                }
                this.s = true;
                zb2 zb2Var2 = fc2Var.fb;
                int P = zb2Var2 != null ? zb2Var2.P(fc2Var) : 0;
                boolean z33 = P > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(hl.M(44.33f), P);
                fc2Var.Q1 = max;
                height = i50 + max;
            }
            int size8 = arrayList16.size();
            int i51 = 0;
            while (i51 < size8) {
                Object obj9 = arrayList16.get(i51);
                i51++;
                ec2 ec2Var8 = (ec2) obj9;
                ec2Var8.b();
                ec2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i29;
        } else {
            Object obj10 = hm.class;
            Object obj11 = yv3.class;
            l89Var = l89Var3;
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
                    CharSequence n2 = bw3.n(new SpannableStringBuilder(todoItem.title.text), xrb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i55);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable B52 = a77.B5(n2, arrayList18, xrb.P2.getFontMetricsInt(), true, 1.2f, i55);
                        i4 = 0;
                        a77.a(B52, todoItem.title.entities, fc2Var.Q5.O3(), false, false);
                        charSequence2 = B52;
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
                        i7 = ((hm[]) spannable2.getSpans(i4, charSequence2.length(), obj)).length + ((yv3[]) spannable2.getSpans(i4, charSequence2.length(), obj2)).length;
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
                            ec2Var = (ec2) arrayList17.get(i56);
                            TLRPC.TodoItem todoItem2 = ec2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    ec2Var = null;
                    Boolean E = kba.B(i20).E(a77Var2, todoItem);
                    ec2 ec2Var9 = new ec2(fc2Var);
                    ec2Var9.q = ec2Var != null ? ec2Var.q : null;
                    if (ec2Var != null) {
                        ec2Var9.v = ec2Var.v;
                        Y = ec2Var.w;
                        ec2Var9.w = Y;
                        bool = E;
                    } else {
                        int a22 = fc2Var.a2(xrb.i6);
                        ec2Var9.v = a22;
                        bool = E;
                        Y = xrb.Y(a22, 0, 0);
                        ec2Var9.w = Y;
                    }
                    Y.setCallback(fc2Var);
                    if (ec2Var != null) {
                        ec2Var9.y = ec2Var.y;
                        ec2Var9.z = ec2Var.z;
                        ec2Var.y = null;
                        ec2Var.z = null;
                    }
                    if (ec2Var9.y == null) {
                        ec2Var9.y = new rb0();
                    }
                    if (ec2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(fc2Var);
                        ec2Var9.z = imageReceiver;
                        imageReceiver.q0(hl.M(20.0f));
                    }
                    if (fc2Var.O0) {
                        ec2Var9.a();
                    }
                    ec2Var9.i = false;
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
                                ec2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject b2 = ef7.s1(i20).b2(ig3.n(todoCompletion2.completed_by));
                                ec2Var9.y.k(b2);
                                ec2Var9.z.U(b2, ec2Var9.y, null);
                                ec2Var9.q = new mob(ig3.l(b2), 12.0f);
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
                        ec2Var9.i = bool.booleanValue();
                    }
                    if (!ec2Var9.i || a77Var2.q()) {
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
                    ec2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, xrb.P2, i2 - hl.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    ec2Var9.p = staticLayout7;
                    ec2Var9.r = hm.update(0, (View) fc2Var, false, ec2Var9.r, staticLayout7);
                    ec2Var9.b = hl.M(52.0f) + i52;
                    ec2Var9.c = ec2Var9.p.getHeight();
                    ec2Var9.u = false;
                    if (ec2Var != null && ec2Var.u) {
                        StaticLayout staticLayout8 = ec2Var.p;
                        ec2Var9.A = staticLayout8;
                        ec2Var9.B = hm.update(0, (View) fc2Var, false, ec2Var9.B, staticLayout8);
                        ec2Var9.C = ec2Var.b;
                        ec2Var9.D = ec2Var.c;
                    }
                    arrayList5.add(ec2Var9);
                    arrayList8.add(ec2Var9);
                    i52 = jl9.v(26.66f, ec2Var9.c, i52);
                    fc2Var.f7[i6].g(ec2Var9.i, !z);
                    fc2Var.f7[i6].e = 1.0f;
                    i53 = i6 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i5;
                }
                int size11 = arrayList17.size();
                int i60 = 0;
                while (i60 < size11) {
                    Object obj12 = arrayList17.get(i60);
                    i60++;
                    ec2 ec2Var10 = (ec2) obj12;
                    ImageReceiver imageReceiver2 = ec2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.K();
                        ec2Var10.z = null;
                    }
                }
                height = i52;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = fc2Var.b7 - hl.M(76.0f);
        int size12 = arrayList5.size();
        for (int i61 = 0; i61 < size12; i61++) {
            ((ec2) arrayList5.get(i61)).g = Math.max(hl.M(5.0f) / M8, r6.d / 100.0f);
        }
        fc2Var.setMessageObjectInternal(a77Var2);
        this.b = false;
        if (!fc2Var.j6 || fc2Var.u2) {
            this.b = true;
            M = hl.M(13.0f) + height;
        } else {
            M = height - hl.M(10.0f);
        }
        int M9 = hl.M(73.0f);
        int i62 = fc2Var.hb;
        fc2Var.v0 = M9 + i62 + M;
        if (fc2Var.J) {
            fc2Var.hb = i62 - hl.M(1.0f);
        }
        fc2Var.E2 = false;
        if (z9 || z6) {
            int i63 = 0;
            int i64 = 0;
            i8 = 3;
            while (i63 < 3) {
                i64 = Math.max(i64, (int) Math.ceil(xrb.M2.measureText(i63 == 0 ? xd6.L0(2131746829) : i63 == 1 ? xd6.L0(2131746875) : xd6.L0(2131747853))));
                i63++;
            }
            int extraTimeX = fc2Var.getExtraTimeX() + fc2Var.N9 + (a77Var2.O3() ? hl.M(20.0f) : 0);
            l89Var.getClass();
            l89Var2 = l89Var;
            if (l89Var2.p && !fc2Var.y2() && extraTimeX >= ((fc2Var.b7 - hl.M(76.0f)) - i64) / 2) {
                fc2Var.v0 = hl.M(18.0f) + fc2Var.v0;
                fc2Var.E2 = true;
            }
        } else {
            l89Var2 = l89Var;
            i8 = 3;
        }
        l89Var2.getClass();
        if (l89Var2.p) {
            return;
        }
        l89Var2.o(i2, i8);
        fc2Var.v0 = jl9.v(12.0f, l89Var2.m, fc2Var.v0);
        int extraTimeX2 = fc2Var.getExtraTimeX() + fc2Var.N9 + (a77Var2.O3() ? hl.M(20.0f) : 0);
        if (fc2Var.y2() || extraTimeX2 < (fc2Var.b7 - hl.M(24.0f)) - l89Var2.r) {
            return;
        }
        fc2Var.v0 = hl.M(16.0f) + fc2Var.v0;
        l89Var2.k -= hl.M(16.0f);
    }

    public final void j(long j) {
        lc0 lc0Var;
        a77 a77Var;
        fc2 fc2Var = this.a;
        ArrayList arrayList = fc2Var.Q4;
        if (fc2Var.Z4) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = fc2Var.h5 + j;
            fc2Var.h5 = f;
            if (f >= 500.0f) {
                fc2Var.h5 = 500.0f;
                f = 500.0f;
            }
            if (fc2Var.g5) {
                fc2Var.e5 = (hl.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                fc2Var.e5 = 4.0f - ((1.0f - hl.F.getInterpolation(f / 500.0f)) * (fc2Var.f5 ? 360 : lq7.s4));
            }
            if (fc2Var.h5 == 500.0f) {
                boolean z = fc2Var.g5;
                if (z) {
                    this.E += 270.0f;
                    fc2Var.e5 = -266.0f;
                }
                fc2Var.g5 = !z;
                if (fc2Var.f5) {
                    fc2Var.f5 = false;
                }
                fc2Var.h5 = 0.0f;
            }
            fc2Var.invalidate();
        }
        if (!fc2Var.r5 || ((a77Var = fc2Var.Q5) != null && a77Var.L0)) {
            float f2 = fc2Var.s5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                fc2Var.s5 = f3;
                if (f3 < 0.0f) {
                    fc2Var.s5 = 0.0f;
                }
                fc2Var.invalidate();
            }
        } else {
            float f4 = fc2Var.s5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                fc2Var.s5 = f5;
                if (f5 > 1.0f) {
                    fc2Var.s5 = 1.0f;
                }
                fc2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = fc2Var.R4 + j;
            fc2Var.R4 = f6;
            if (f6 >= 300.0f) {
                fc2Var.R4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = hl.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                fc2Var.Z4 = false;
                if (fc2Var.b5 && fc2Var.c5 && (lc0Var = this.I) != null) {
                    lc0Var.d(null, false);
                }
                fc2Var.b5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((ec2) arrayList.get(i)).k = false;
                }
            }
            fc2Var.invalidate();
        }
    }
}
