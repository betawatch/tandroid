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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cg2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public df0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final wf2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public r23 j;
    public wy8 k;
    public sx8 l;
    public iy8 m;
    public iy8 n;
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

    public cg2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new wa((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            uf2 uf2Var = (uf2) arrayList.get(i2);
            int i3 = uf2Var.d;
            if (i3 > 0) {
                uf2Var.d = i3 + 1;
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
        ao aoVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        ms9 ms9Var;
        wf2 wf2Var = this.a;
        mj6 mj6Var = wf2Var.A4;
        dg2 dg2Var = wf2Var.Hb;
        if ((this.d instanceof Spannable) && wf2Var.w3 != null && wf2Var.z4 == -1 && !wf2Var.Dc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (wf2Var.B4 == 1 || wf2Var.y4 != null))) {
                int x = (int) motionEvent.getX();
                int T1 = (int) wf2Var.T1(motionEvent);
                float f2 = x;
                float f3 = wf2Var.A5;
                if (f2 >= f3) {
                    float f4 = T1;
                    float f5 = wf2Var.B5;
                    if (f4 >= f5) {
                        th7 th7Var = wf2Var.w3;
                        if (f2 <= f3 + th7Var.c && f4 <= f5 + th7Var.c(dg2Var)) {
                            int i = (int) (f4 - wf2Var.B5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < wf2Var.w3.f.size() && ((sh7) wf2Var.w3.f.get(i3)).r(wf2Var.w3.f, dg2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                sh7 sh7Var = (sh7) wf2Var.w3.f.get(i2);
                                float f6 = wf2Var.A5;
                                if (sh7Var.n()) {
                                    try {
                                        f = wf2Var.w3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        mk4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - sh7Var.r(wf2Var.w3.f, dg2Var));
                                int lineForVertical = sh7Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = sh7Var.n + sh7Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = sh7Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + sh7Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, oce.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ao.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof mce) || mce.h) && !an.E1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof ao) {
                                                ao aoVar2 = wf2Var.w4;
                                                if (aoVar2 == null || aoVar2 != characterStyle2) {
                                                    wf2Var.v3(1);
                                                    wf2Var.w4 = (ao) characterStyleArr3[0];
                                                    wf2Var.B4 = 1;
                                                }
                                            } else {
                                                qj6 qj6Var = wf2Var.x4;
                                                if (qj6Var == null || qj6Var.i != characterStyle2) {
                                                    mj6Var.l(qj6Var, true);
                                                    float[] fArr = wf2.Ee;
                                                    qj6 qj6Var2 = new qj6(characterStyleArr3[0], wf2Var.pc, f7, r, 0);
                                                    wf2Var.x4 = qj6Var2;
                                                    qj6Var2.d(ord.u0(wf2Var.W5.a4() ? ord.xc : ord.we, wf2Var.pc));
                                                    if (sh7Var.M && (ms9Var = wf2Var.v8) != null) {
                                                        wf2Var.x4.d(ord.q1(ord.I.o() ? 0.13f : 0.1f, ms9Var.h()));
                                                    }
                                                    wf2Var.C0 = i2;
                                                    wf2Var.B0 = -1;
                                                    wf2Var.B4 = 1;
                                                    try {
                                                        fj6 b = wf2Var.x4.b();
                                                        int[] d2 = wf2.d2(spannable, wf2Var.x4.i);
                                                        int i6 = d2[0];
                                                        int i7 = sh7Var.n;
                                                        int i8 = i6 - i7;
                                                        d2[0] = i8;
                                                        d2[1] = d2[1] - i7;
                                                        b.d(sh7Var.e, i8, 0.0f);
                                                        sh7Var.e.getSelectionPath(d2[0], d2[1], b);
                                                        if (d2[1] >= sh7Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < wf2Var.w3.f.size()) {
                                                                sh7 sh7Var2 = (sh7) wf2Var.w3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = sh7Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, oce.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        mk4.g(e, z4);
                                                                        mj6Var.a(wf2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                        wf2Var.Cc = z4;
                                                                        wf2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = sh7Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                qj6 qj6Var3 = wf2Var.x4;
                                                                if (characterStyle3 != qj6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                fj6 b2 = qj6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(sh7Var2.e, i5, sh7Var2.r(wf2Var.w3.f, dg2Var) - sh7Var.r(wf2Var.w3.f, dg2Var));
                                                                    int i12 = (d2[z3 ? 1 : 0] + sh7Var.n) - sh7Var2.n;
                                                                    sh7Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < sh7Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    mk4.g(e, z4);
                                                                    mj6Var.a(wf2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                    wf2Var.Cc = z4;
                                                                    wf2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (d2[i5] <= sh7Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                sh7 sh7Var3 = (sh7) wf2Var.w3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = sh7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, oce.class);
                                                                } else {
                                                                    int i16 = sh7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                qj6 qj6Var4 = wf2Var.x4;
                                                                if (characterStyle4 != qj6Var4.i) {
                                                                    break;
                                                                }
                                                                fj6 b3 = qj6Var4.b();
                                                                i13 -= sh7Var3.w;
                                                                int i17 = d2[0];
                                                                int i18 = sh7Var.n;
                                                                int i19 = sh7Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (d2[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(sh7Var3.e, i20, i13);
                                                                sh7Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > sh7Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    mj6Var.a(wf2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                    wf2Var.Cc = z4;
                                                    wf2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            wf2Var.Cc = z4;
                                            wf2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof ao) && (aoVar = wf2Var.w4) == characterStyle5) {
                                            if (wf2Var.rb.B1(aoVar)) {
                                                z = true;
                                                try {
                                                    wf2Var.v3(1);
                                                    wf2Var.w4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    mk4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            wf2Var.v3(1);
                                            wf2Var.w4 = null;
                                        } else {
                                            qj6 qj6Var5 = wf2Var.x4;
                                            if (qj6Var5 != null && characterStyle5 == (characterStyle = qj6Var5.i)) {
                                                wf2Var.rb.K(wf2Var, characterStyle, false);
                                                wf2Var.v3(1);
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
                wf2Var.v3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                wf2Var.y4 = null;
                wf2Var.s3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        wf2 wf2Var = this.a;
        vh7 vh7Var = wf2Var.W5;
        if (vh7Var != null) {
            TLRPC.MessageMedia q1 = vh7.q1(vh7Var);
            if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
                byte b = 0;
                if (wf2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), wf2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = wf2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = wf2Var.c5;
                boolean z4 = (z3 || wf2Var.d5 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || wf2Var.d5 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = qo6.M0(2131746741, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = qo6.M0(2131746720, null);
                        b = 83;
                    } else if (!wf2Var.p6 && z6 && ((z3 && (!this.v || this.w)) || (wf2Var.d5 && pollResults.total_voters != 0))) {
                        charSequence = qo6.a0(null, null, 2131746669, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = qo6.a0(null, null, 2131746669, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (vh7Var.M0) {
                    charSequence = an.K2(qo6.M0(2131746675, null), false, -an.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = an.I2(qo6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        wy8 wy8Var = new wy8(wf2Var, wf2Var.pc);
                        this.k = wy8Var;
                        wy8Var.setCallback(wf2Var);
                        wy8Var.a.setCallback(wf2Var);
                        wy8Var.d.setCallback(wf2Var);
                    }
                    wf2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    wf2Var.x2 = true;
                    wf2Var.B2 = b;
                    wf2Var.y0();
                }
                wf2Var.X(z);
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
        wf2 wf2Var;
        boolean z;
        pf2 pf2Var;
        int i;
        sx8 sx8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        wf2 wf2Var2 = this.a;
        mj6 mj6Var = wf2Var2.A4;
        int[] iArr2 = wf2Var2.Q2;
        int[] iArr3 = wf2Var2.O2;
        Drawable[] drawableArr = wf2Var2.M2;
        ArrayList arrayList = wf2Var2.W4;
        vh7 vh7Var = wf2Var2.W5;
        int i6 = 0;
        if (vh7Var.T == 0 && (((!wf2Var2.f5 && !wf2Var2.h5) || vh7Var.O4()) && !arrayList.isEmpty())) {
            vh7 vh7Var2 = wf2Var2.W5;
            if (vh7Var2.D == 17 && vh7Var2.B4()) {
                int x = (int) motionEvent.getX();
                int T1 = (int) wf2Var2.T1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((wf2Var2.o5 == -1 && !wf2Var2.w5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, T1);
                        return false;
                    }
                    if (wf2Var2.z5 != -1) {
                        wf2Var2.playSoundEffect(0);
                        if (wf2Var2.W5 != null && (pf2Var = wf2Var2.rb) != null && wf2Var2.z5 == 0) {
                            pf2Var.m2(wf2Var2);
                        }
                        wf2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    if (wf2Var2.E5) {
                        wf2Var2.playSoundEffect(0);
                        wf2Var2.G0();
                        wf2Var2.E5 = false;
                        h();
                        return false;
                    }
                    if (wf2Var2.w5) {
                        wf2Var2.playSoundEffect(0);
                        wf2Var2.G0();
                        wf2Var2.w5 = false;
                        wf2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    qj6 qj6Var = wf2Var2.x4;
                    if (qj6Var != null) {
                        CharacterStyle characterStyle = qj6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            wf2Var2.rb.K(wf2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(wf2Var2);
                        }
                        wf2Var2.v3(4);
                        return false;
                    }
                    if (wf2Var2.o5 == -1) {
                        return false;
                    }
                    wf2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        uf2 uf2Var = (uf2) arrayList.get(wf2Var2.o5);
                        ImageReceiver imageReceiver = uf2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = uf2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = uf2Var.s.unshuffled_index;
                        pf2 pf2Var2 = wf2Var2.rb;
                        if (pf2Var2 != null) {
                            pf2Var2.q(wf2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (wf2Var2.W5.r1) {
                        Toast.makeText(wf2Var2.getContext(), qo6.M0(wf2Var2.W5.O4() ? 2131748132 : 2131748130, null), 1).show();
                    } else {
                        uf2 uf2Var2 = (uf2) arrayList.get(wf2Var2.o5);
                        TLRPC.PollAnswer pollAnswer2 = uf2Var2.s;
                        if (wf2Var2.c5 || wf2Var2.d5) {
                            new ArrayList().add(pollAnswer2);
                            wf2Var2.rb.r0(wf2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                wf2Var = wf2Var2;
                                wf2Var2.rb.b1(wf2Var, arrayList2, uf2Var2.j, an.M(50.0f) + uf2Var2.a, wf2Var2.tb + uf2Var2.b);
                            } else {
                                TLRPC.Poll poll = wf2Var2.p5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = wf2Var2.o5;
                                    wf2Var2.j5 = i8;
                                    wf2Var2.f5 = true;
                                    wf2Var2.n5 = 0.0f;
                                    wf2Var2.l5 = true;
                                    wf2Var2.k5 = 360.0f;
                                    wf2Var2.m5 = false;
                                    if (uf2Var2.t != null) {
                                        wf2Var2.g4(i8, true);
                                    } else {
                                        wf2Var2.g5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        wf2Var = wf2Var2;
                                        wf2Var2.rb.b1(wf2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = wf2Var2.W5.x1.contains(pollAnswer2);
                                    vh7 vh7Var3 = wf2Var2.W5;
                                    if (contains) {
                                        vh7Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        wf2Var2.n7[wf2Var2.o5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        vh7Var3.x1.add(pollAnswer2);
                                        wf2Var2.n7[wf2Var2.o5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            wf2Var2 = wf2Var;
                        }
                    }
                    wf2Var2.o5 = -1;
                    wf2Var2.invalidate();
                    return false;
                }
                wf2Var2.o5 = -1;
                wf2Var2.w5 = false;
                wf2Var2.z5 = -1;
                wf2Var2.E5 = false;
                wf2Var2.v3(4);
                int i9 = wf2Var2.C5;
                if (i9 != -1 && wf2Var2.D5 != -1 && Math.abs(x - i9) < an.M(20.0f) && Math.abs(T1 - wf2Var2.D5) < an.M(20.0f)) {
                    wf2Var2.E5 = true;
                    h();
                    wf2Var2.invalidate();
                    return true;
                }
                if (wf2Var2.x5 && (i4 = wf2Var2.u5) != -1 && x >= i4 && x <= an.M(40.0f) + i4 && T1 >= (i5 = wf2Var2.v5) && T1 <= an.M(40.0f) + i5) {
                    wf2Var2.w5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(wf2Var2.u5 - an.M(8.0f), wf2Var2.v5 - an.M(8.0f), an.M(32.0f) + wf2Var2.u5, an.M(32.0f) + wf2Var2.v5);
                        drawableArr[0].setHotspot(x, T1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    wf2Var2.invalidate();
                    return true;
                }
                if (wf2Var2.W5.M0) {
                    h();
                    wf2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    uf2 uf2Var3 = (uf2) arrayList.get(i10);
                    int M = (uf2Var3.b + wf2Var2.tb) - an.M(13.0f);
                    StaticLayout staticLayout = uf2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = uf2Var3.m;
                        if (f >= f2) {
                            float f3 = T1;
                            float f4 = uf2Var3.n;
                            if (f3 >= f4 && !wf2Var2.W5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = T1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= uf2Var3.p.getHeight()) {
                                    int lineForVertical = uf2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = uf2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = uf2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + uf2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) uf2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof mce) || mce.h) && !an.E1())) {
                                            qj6 qj6Var2 = wf2Var2.x4;
                                            if (qj6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    mk4.g(e, z2);
                                                    i3 = uf2Var3.a;
                                                    if (x >= i3) {
                                                        if (T1 > an.M(26.0f) + M + uf2Var3.c) {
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
                                                    mk4.g(e, z2);
                                                    i3 = uf2Var3.a;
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
                                            mj6Var.l(qj6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            krd krdVar = wf2Var2.pc;
                                            float[] fArr = wf2.Ee;
                                            qj6 qj6Var3 = new qj6(clickableSpan, krdVar, f, f3, 0);
                                            wf2Var2.x4 = qj6Var3;
                                            qj6Var3.d(ord.u0(wf2Var2.W5.a4() ? ord.xc : ord.we, wf2Var2.pc));
                                            wf2Var2.B0 = i10;
                                            wf2Var2.B4 = 4;
                                            wf2Var2.q();
                                            try {
                                                fj6 b = wf2Var2.x4.b();
                                                int[] d2 = wf2.d2(spannable, wf2Var2.x4.i);
                                                b.d(uf2Var3.p, d2[i], 0.0f);
                                                uf2Var3.p.getSelectionPath(d2[i], d2[1], b);
                                            } catch (Exception e4) {
                                                mk4.g(e4, true);
                                            }
                                            mj6Var.a(wf2Var2.x4, 4);
                                            try {
                                                wf2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                mk4.g(e, z2);
                                                i3 = uf2Var3.a;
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
                    i3 = uf2Var3.a;
                    if (x >= i3 && x <= (i3 + wf2Var2.j7) - an.M(31.0f) && T1 >= M) {
                        if (T1 > an.M(26.0f) + M + uf2Var3.c) {
                            wf2Var2.o5 = i10;
                            gy8 gy8Var = uf2Var3.x;
                            boolean z5 = (gy8Var == null || !gy8Var.h || x <= (uf2Var3.a + wf2Var2.j7) - an.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                uf2Var3.w.setHotspot(x, T1);
                                uf2Var3.w.setState(iArr2);
                                wf2Var2.invalidate();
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
                if (!z4 && this.s && (sx8Var = this.l) != null) {
                    e4a e4aVar = sx8Var.a;
                    if (sx8Var.getBounds().contains(x, T1)) {
                        e4aVar.setHotspot(x, T1);
                        e4aVar.setState(sx8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    wf2Var2.z5 = i2;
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
        iy8 iy8Var;
        iy8 iy8Var2;
        wf2 wf2Var = this.a;
        vh7 vh7Var = wf2Var.W5;
        if (vh7Var != null && vh7Var.D == 17 && !vh7Var.z4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int T1 = (int) wf2Var.T1(motionEvent);
            iy8 iy8Var3 = this.m;
            if (iy8Var3 != null) {
                if (iy8Var3.b0 && iy8Var3.a.f && iy8Var3.O.e(x - iy8Var3.P, T1 - iy8Var3.Q, action)) {
                    if (action == 0) {
                        wf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    wf2Var.j1 = true;
                    wf2Var.invalidate();
                    return true;
                }
                iy8 iy8Var4 = this.m;
                if ((iy8Var4.b0 || iy8Var4.a0) && iy8Var4.h(x, T1, action)) {
                    wf2Var.j1 = true;
                    wf2Var.invalidate();
                    return true;
                }
            }
            if (wf2Var.W5.L0 && (iy8Var2 = this.n) != null) {
                if (iy8Var2.b0 && iy8Var2.a.f && iy8Var2.O.e(x - iy8Var2.P, T1 - iy8Var2.Q, action)) {
                    if (action == 0) {
                        wf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    wf2Var.j1 = true;
                    wf2Var.invalidate();
                    return true;
                }
                iy8 iy8Var5 = this.n;
                if ((iy8Var5.b0 || iy8Var5.a0) && iy8Var5.h(x, T1, action)) {
                    wf2Var.j1 = true;
                    wf2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                iy8 iy8Var6 = this.m;
                if (iy8Var6 != null && iy8Var6.W && iy8Var6.getBounds().contains(x, T1)) {
                    this.G = (byte) -2;
                    wf2Var.invalidate();
                    return true;
                }
                if (wf2Var.W5.L0 && (iy8Var = this.n) != null && iy8Var.W && iy8Var.getBounds().contains(x, T1)) {
                    this.G = (byte) -3;
                    wf2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                wf2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    iy8 iy8Var7 = this.m;
                    ImageReceiver imageReceiver = iy8Var7.b;
                    TLRPC.MessageMedia messageMedia = iy8Var7.X;
                    pf2 pf2Var = wf2Var.rb;
                    if (pf2Var != null) {
                        pf2Var.q(wf2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    iy8 iy8Var8 = this.n;
                    ImageReceiver imageReceiver2 = iy8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = iy8Var8.X;
                    pf2 pf2Var2 = wf2Var.rb;
                    if (pf2Var2 != null) {
                        pf2Var2.q(wf2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                wf2Var.invalidate();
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
        wf2 wf2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = wf2Var.n7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = wf2Var.n7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new df0(wf2Var.g6, wf2Var, an.M(16.0f), an.M(7.0f), an.O(1.0f));
                return;
            }
            return;
        }
        wf2Var.n7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = wf2Var.n7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, wf2Var.pc, wf2Var);
            wf2Var.n7[i3].k(false);
            wf2Var.n7[i3].j(true);
            wf2Var.n7[i3].d(9);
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
        int f2;
        int f22;
        int f23;
        float f;
        float f3;
        int i;
        int i2;
        float f4;
        int M;
        int compactAvatarColumnWidth;
        int M2;
        float f5;
        boolean z;
        float f6;
        int i3;
        int i4;
        long j;
        int i5;
        wf2 wf2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f7;
        dg2 dg2Var;
        ArrayList arrayList;
        int[] iArr;
        int i7;
        iy8 iy8Var;
        int i8;
        int i9;
        float f8;
        float f9;
        ?? r12;
        float f10;
        int i10;
        int i11;
        int i12;
        float f11;
        int i13;
        long j2;
        boolean O4;
        float f12;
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
        float f13;
        float f14;
        bj9 bj9Var;
        vg7 vg7Var;
        wy8 wy8Var;
        hp hpVar;
        byte[] bArr;
        TLRPC.PollAnswer pollAnswer;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        float f15;
        int i28;
        int i29;
        int i30;
        float f16;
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
        float f17;
        int i39;
        StaticLayout staticLayout;
        TLRPC.Poll poll;
        CheckBoxBase checkBoxBase;
        gy8 gy8Var;
        CheckBoxBase checkBoxBase2;
        byte[] bArr2;
        int i40;
        TLRPC.Poll poll2;
        float f18;
        float M3;
        int extraTextX;
        float f19;
        float f20;
        Canvas canvas4 = canvas;
        wf2 wf2Var2 = this.a;
        ArrayList arrayList4 = wf2Var2.W4;
        int[] iArr2 = wf2Var2.O2;
        Drawable[] drawableArr2 = wf2Var2.M2;
        RectF rectF3 = wf2Var2.i4;
        dg2 dg2Var2 = wf2Var2.Hb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (wf2Var2.W5.a4()) {
            f2 = wf2Var2.f2(ord.Qc);
            f22 = wf2Var2.f2(wf2Var2.K2() ? ord.Yb : ord.dc);
            f23 = wf2Var2.f2(ord.Sc);
        } else {
            f2 = wf2Var2.f2(ord.Pc);
            f22 = wf2Var2.f2(wf2Var2.K2() ? ord.Zd : ord.Yd);
            f23 = wf2Var2.f2(ord.Rc);
        }
        ord.I2.setColor(f2);
        TextPaint textPaint = ord.J2;
        textPaint.linkColor = f23;
        textPaint.setColor(f2);
        ord.G2.setColor(f2);
        ord.N2.setColor(f22);
        ord.z2.setColor(f22);
        ord.C2.setColor(f22);
        canvas4.save();
        int i41 = wf2Var2.W5.L0 ? this.g : 0;
        if (dg2Var2.k3) {
            float f21 = i41;
            f = an.V1(dg2Var2.j3 ? this.g : 0.0f, f21, dg2Var2.N1);
            float f24 = f - f21;
            canvas4.translate(0.0f, f24);
            f3 = f24;
        } else {
            f = i41;
            f3 = 0.0f;
        }
        float f25 = f3;
        if (dg2Var2.I2) {
            int i42 = wf2Var2.tb;
            i = f2;
            i2 = f22;
            f4 = 0.0f;
            canvas4.translate(0.0f, an.Y1(dg2Var2.N1, dg2Var2.J2, i42) + (-i42));
        } else {
            i = f2;
            i2 = f22;
            if (dg2Var2.w2) {
                float f26 = wf2Var2.tb;
                float f27 = dg2Var2.N1;
                float z3 = kl4.z(1.0f, f27, dg2Var2.x2, f26 * f27);
                if (wf2Var2.W5.B5()) {
                    z3 -= wf2Var2.tb;
                }
                f4 = 0.0f;
                canvas4.translate(0.0f, z3);
            } else {
                f4 = 0.0f;
            }
        }
        if (dg2Var2.x0) {
            canvas4.translate(f4, dg2Var2.k0);
        }
        if (!wf2Var2.W5.a4()) {
            if (wf2Var2.g7) {
                M2 = an.M(91.0f);
            } else if (wf2Var2.o3()) {
                M2 = an.M(68.0f);
            } else {
                M = an.M(20.0f);
                compactAvatarColumnWidth = wf2Var2.getCompactAvatarColumnWidth();
            }
            f5 = M2;
            z = dg2Var2.x0;
            if (z) {
                f5 += dg2Var2.h0;
            }
            f6 = f5;
            float f28 = wf2Var2.j7;
            if (z) {
                f28 += dg2Var2.i0 - dg2Var2.h0;
            }
            float f29 = f28;
            int M4 = (int) (f6 - an.M(9.0f));
            float f30 = f6 + f29;
            int M5 = (int) (f30 - an.M(22.0f));
            if (f <= an.M(8.0f)) {
                if (wf2Var2.v8 == null) {
                    wf2Var2.v8 = new ms9(wf2Var2);
                }
                RectF rectF4 = an.P;
                rectF4.set(0.0f, an.M(5.0f), f29 - an.M(33.0f), f - an.M(3.0f));
                rectF4.offset(f6 + an.M(1.0f), ((((an.M(10.0f) + wf2Var2.tb) + this.q) + wf2Var2.A3) + i41) - f);
                wf2Var2.v8.a(wf2Var2.W5, wf2Var2.Ia, wf2Var2.Ja, wf2Var2.pc, 3);
                int i43 = f23;
                i5 = i41;
                int i44 = i2;
                iArr = iArr2;
                drawableArr = drawableArr2;
                i4 = M5;
                j = j4;
                int i45 = i;
                wf2Var2.v8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
                canvas4 = canvas;
                wf2Var2.v8.f(canvas4, rectF4, 1.0f);
                if (wf2Var2.w3 != null) {
                    int color = ord.U2.getColor();
                    ord.U2.setColor(i45);
                    canvas4.save();
                    canvas4.clipRect(rectF4);
                    iy8 iy8Var2 = this.n;
                    if (iy8Var2 != null && iy8Var2.W) {
                        int M6 = an.M(10.0f) + ((int) rectF4.left);
                        int M7 = (((int) (rectF4.top + (this.g - an.M(8.0f)))) - this.f) - an.M(8.0f);
                        this.n.setBounds(M6, M7, this.e + M6, this.f + M7);
                        this.n.b(wf2Var2.W5.Z3());
                        iy8 iy8Var3 = this.n;
                        wf2Var2.f2(wf2Var2.W5.Z3() ? ord.yc : ord.Te);
                        eod eodVar = iy8Var3.r;
                        if (eodVar != null) {
                            eodVar.m(i45);
                        }
                        eod eodVar2 = iy8Var3.s;
                        if (eodVar2 != null) {
                            eodVar2.m(i44);
                        }
                        this.n.draw(canvas4);
                    }
                    if (this.c != null) {
                        int color2 = ord.S2.getColor();
                        ord.S2.setColor(wf2Var2.v8.h());
                        canvas4.save();
                        canvas4.translate(rectF4.left + an.M(10.0f), rectF4.top + an.M(6.0f));
                        this.c.draw(canvas4);
                        canvas4.restore();
                        ord.S2.setColor(color2);
                        if (this.h != null) {
                            if (this.i != wf2Var2.v8.h()) {
                                this.i = wf2Var2.v8.h();
                                this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                            }
                            wf2Var2.C5 = ((int) rectF4.right) - an.M(16.33f);
                            wf2Var2.D5 = an.M(16.33f) + ((int) rectF4.top);
                            canvas4.save();
                            canvas4.scale(0.85f, 0.85f, wf2Var2.C5, wf2Var2.D5);
                            int z4 = xr1.z(2, wf2Var2.C5, this.h);
                            int y = xr1.y(2, wf2Var2.D5, this.h);
                            Drawable drawable = this.h;
                            drawable.setBounds(z4, y, drawable.getIntrinsicWidth() + z4, this.h.getIntrinsicHeight() + y);
                            this.h.draw(canvas4);
                            canvas4.restore();
                        }
                    }
                    ord.V2.setColor(ord.U2.getColor());
                    ord.V2.linkColor = i43;
                    float M8 = rectF4.left + an.M(10.0f);
                    wf2Var2.A5 = M8;
                    float M9 = rectF4.top + an.M(25.0f);
                    wf2Var2.B5 = M9;
                    th7 th7Var = wf2Var2.w3;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    dg2Var = dg2Var2;
                    i = i45;
                    f7 = 1.0f;
                    arrayList = arrayList4;
                    wf2Var2.h1(M8, M9, canvas, th7Var.f, th7Var.e, true, 1.0f, true, false, false, true);
                    float M10 = rectF4.left + an.M(10.0f);
                    float M11 = rectF4.top + an.M(25.0f);
                    th7 th7Var2 = wf2Var2.w3;
                    wf2Var2.J0(M10, M11, canvas, th7Var2.f, wf2Var2.db, true, 1.0f, th7Var2.e, true);
                    wf2Var = wf2Var2;
                    canvas4 = canvas;
                    canvas4.restore();
                    ord.U2.setColor(color);
                } else {
                    f7 = 1.0f;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    dg2Var = dg2Var2;
                    i = i45;
                    arrayList = arrayList4;
                    wf2Var = wf2Var2;
                }
            } else {
                i3 = M4;
                i4 = M5;
                j = j4;
                i5 = i41;
                wf2Var = wf2Var2;
                drawableArr = drawableArr2;
                rectF = rectF3;
                i6 = i2;
                f7 = 1.0f;
                dg2Var = dg2Var2;
                arrayList = arrayList4;
                iArr = iArr2;
            }
            if (wf2Var.r2 == null) {
                canvas4.save();
                canvas4.translate(f6 + wf2Var.getExtraTextX(), an.M(15.0f) + wf2Var.tb + this.q + wf2Var.A3 + i5);
                int alpha = ord.I2.getAlpha();
                if (dg2Var.n3 != null) {
                    ord.I2.setAlpha((int) (dg2Var.N1 * alpha));
                }
                wf2Var.r2.draw(canvas4);
                StaticLayout staticLayout2 = wf2Var.r2;
                ao.drawAnimatedEmojis(canvas4, staticLayout2, wf2Var.cb, 0.0f, null, 0.0f, 0.0f, 0.0f, dg2Var.n3 != null ? dg2Var.N1 : f7, wf2Var.P1(1, staticLayout2.getPaint().getColor()));
                if (dg2Var.n3 != null) {
                    ord.I2.setAlpha(alpha);
                }
                int height = wf2Var.r2.getHeight();
                if (dg2Var.n3 != null) {
                    ord.I2.setAlpha((int) ((f7 - dg2Var.N1) * alpha));
                    dg2Var.n3.draw(canvas4);
                    ord.I2.setAlpha(alpha);
                    StaticLayout staticLayout3 = dg2Var.n3;
                    ao.drawAnimatedEmojis(canvas4, staticLayout3, dg2Var.o3, 0.0f, null, 0.0f, 0.0f, 0.0f, f7 - dg2Var.N1, wf2Var.P1(1, staticLayout3.getPaint().getColor()));
                    i7 = an.Y1(dg2Var.N1, dg2Var.n3.getHeight(), height);
                } else {
                    i7 = height;
                }
                canvas4.restore();
            } else {
                i7 = 0;
            }
            iy8Var = this.m;
            if (iy8Var == null && iy8Var.W) {
                int M12 = (an.M(wf2Var.tb > 0 ? 11.0f : 5.0f) + wf2Var.tb) - ((int) f25);
                f8 = f6;
                int M13 = an.M(2.0f) + (((int) f8) - an.M(9.0f));
                this.m.setBounds(M13, M12, this.o + M13, this.p + M12);
                this.m.b(wf2Var.W5.Z3());
                iy8 iy8Var4 = this.m;
                wf2Var.f2(wf2Var.W5.Z3() ? ord.yc : ord.Te);
                eod eodVar3 = iy8Var4.r;
                i9 = i;
                if (eodVar3 != null) {
                    eodVar3.m(i9);
                }
                eod eodVar4 = iy8Var4.s;
                i8 = i6;
                if (eodVar4 != null) {
                    eodVar4.m(i8);
                }
                this.m.draw(canvas4);
            } else {
                i8 = i6;
                i9 = i;
                f8 = f6;
            }
            int M14 = an.M(20.0f) + i7 + wf2Var.tb + this.q + wf2Var.A3 + i5;
            if (wf2Var.k3 == null) {
                canvas4.save();
                canvas4.translate(wf2Var.m3 + f8 + wf2Var.getExtraTextX(), M14);
                wf2Var.k3.draw(canvas4);
                canvas4.restore();
                TLRPC.MessageMedia r1 = vh7.r1(wf2Var.W5.k);
                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
                    if (!tL_messageMediaPoll.poll.quiz || (!(wf2Var.c5 || wf2Var.d5 || wf2Var.e5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                        f9 = 2.0f;
                        f10 = 0.3f;
                        i10 = 2;
                        wf2Var.u5 = -1;
                    } else {
                        Drawable g2 = wf2Var.g2(wf2Var.W5.a4() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                        if (wf2Var.f5) {
                            g2.setAlpha((int) (this.r * 255.0f));
                        } else {
                            g2.setAlpha(e38.d4);
                        }
                        wf2Var.u5 = (int) (((f30 - an.M(23.0f)) - g2.getIntrinsicWidth()) - an.M(8.0f));
                        wf2Var.v5 = M14 - an.M(6.0f);
                        int w = xr1.w(2, wf2Var.u5, g2);
                        f10 = 0.3f;
                        int j5 = xr1.j(2, wf2Var.v5, g2);
                        i10 = 2;
                        if (wf2Var.x5) {
                            float f31 = wf2Var.y5;
                            if (f31 < f7) {
                                f9 = 2.0f;
                                f20 = sp.a.getInterpolation(f31);
                                int intrinsicWidth = ((int) (g2.getIntrinsicWidth() * f20)) / 2;
                                int intrinsicHeight = ((int) (g2.getIntrinsicHeight() * f20)) / 2;
                                g2.setBounds(w - intrinsicWidth, j5 - intrinsicHeight, w + intrinsicWidth, j5 + intrinsicHeight);
                                g2.draw(canvas4);
                            }
                        }
                        f9 = 2.0f;
                        f20 = wf2Var.y5;
                        int intrinsicWidth2 = ((int) (g2.getIntrinsicWidth() * f20)) / 2;
                        int intrinsicHeight2 = ((int) (g2.getIntrinsicHeight() * f20)) / 2;
                        g2.setBounds(w - intrinsicWidth2, j5 - intrinsicHeight2, w + intrinsicWidth2, j5 + intrinsicHeight2);
                        g2.draw(canvas4);
                    }
                } else {
                    f9 = 2.0f;
                    f10 = 0.3f;
                    i10 = 2;
                    wf2Var.u5 = -1;
                }
                if (this.I == null || wf2Var.p6) {
                    r12 = 0;
                } else {
                    r12 = 0;
                    int ceil = (int) Math.ceil(wf2Var.k3.getLineLeft(0));
                    int i46 = wf2Var.m3;
                    if (i46 == 0 && ceil == 0) {
                        f19 = ((int) Math.ceil(wf2Var.k3.getLineWidth(0))) + f8 + an.M(7.0f) + wf2Var.getExtraTextX();
                    } else {
                        if (i46 != 0) {
                            M3 = (i46 + f8) - an.M(23.0f);
                            extraTextX = wf2Var.getExtraTextX();
                        } else {
                            M3 = (ceil + f8) - an.M(23.0f);
                            extraTextX = wf2Var.getExtraTextX();
                        }
                        f19 = M3 - extraTextX;
                    }
                    if (wf2Var.i5 && this.C) {
                        df0 df0Var = this.I;
                        boolean z5 = wf2Var.h5;
                        float f32 = this.r;
                        if (z5) {
                            f32 = (f7 - f32) / f10;
                        }
                        df0Var.setAlpha((int) (x0h.a(f32, 0.0f, f7) * 255.0f));
                    } else {
                        this.I.setAlpha(e38.d4);
                    }
                    this.I.setBounds((int) f19, M14 - an.M(1.0f), (int) (this.I.c.d.f.a + f19), an.M(16.0f) + (M14 - an.M(1.0f)));
                    df0 df0Var2 = this.I;
                    Paint paint = wf2Var.T6.c;
                    df0Var2.c(canvas4);
                }
            } else {
                f9 = 2.0f;
                r12 = 0;
                f10 = 0.3f;
                i10 = 2;
            }
            if (((!wf2Var.d5 || wf2Var.c5 || wf2Var.e5) && !wf2Var.f5) || (poll2 = wf2Var.p5) == null || !poll2.quiz || poll2.close_period == 0 || !wf2Var.p6) {
                i11 = i9;
                i12 = i8;
                f11 = 13.0f;
                i13 = -1;
                j2 = j;
            } else {
                i12 = i8;
                long max2 = Math.max(0L, (wf2Var.p5.close_date * 1000) - ConnectionsManager.getInstance(wf2Var.g6).getCurrentTimeMillis());
                i11 = i9;
                if (this.z != null) {
                    f18 = 1000.0f;
                } else {
                    f18 = 1000.0f;
                }
                this.z = an.i0((int) Math.ceil(max2 / f18), r12);
                this.A = (int) Math.ceil(ord.N2.measureText(r6));
                this.y = max2;
                if (max2 <= 0 && !wf2Var.d5) {
                    if (wf2Var.W5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                        wf2Var.W5.w0 = 0L;
                    }
                    wf2Var.rb.d2();
                }
                int M15 = (wf2Var.T6.getBounds().right - this.A) - an.M(wf2Var.W5.a4() ? 40.0f : 34.0f);
                if (max2 <= 5000) {
                    ord.N2.setColor(wf2Var.f2(wf2Var.W5.a4() ? ord.ba : ord.aa));
                }
                if (this.B) {
                    ord.N2.setAlpha((int) ((1.0f - this.r) * 255.0f));
                }
                float f33 = f18;
                canvas4.drawText(this.z, M15, an.M(11.0f) + M14, ord.N2);
                ord.X1.setColor(ord.N2.getColor());
                int v = de9.v(13.0f, this.A, M15);
                int M16 = an.M(5.1f);
                int M17 = an.M(6.0f) + M14;
                if (max2 <= 60000) {
                    f11 = 13.0f;
                    RectF rectF5 = rectF;
                    rectF5.set(v - M16, M17 - M16, v + M16, M16 + M17);
                    float min = (max2 / (Math.min(60, wf2Var.p5.close_period) * f33)) * (-360.0f);
                    i13 = -1;
                    canvas4.drawArc(rectF5, -90.0f, min, false, ord.X1);
                    wf2Var.s5.a(min, wf2Var.f5 ? 1.0f - this.r : 1.0f, canvas, ord.X1, rectF5);
                    canvas4 = canvas;
                    rectF = rectF5;
                } else {
                    f11 = 13.0f;
                    i13 = -1;
                    canvas4.drawCircle(v, M17, M16, ord.X1);
                }
                if (max2 > 60000 || this.H != 0.0f) {
                    ord.X1.setAlpha((int) (this.H * 255.0f));
                    float f34 = v;
                    canvas4.drawLine(f34 - (an.M(2.1f) * this.H), M17 - an.M(7.5f), (an.M(2.1f) * this.H) + f34, M17 - an.M(7.5f), ord.X1);
                    float f35 = M17;
                    canvas4 = canvas;
                    canvas4.drawLine(f34, f35 - (an.M(3.0f) * this.H), f34, f35, ord.X1);
                    if (max2 <= 60000) {
                        j2 = j;
                        float f36 = this.H - (j2 / 180.0f);
                        this.H = f36;
                        if (f36 < 0.0f) {
                            this.H = 0.0f;
                        }
                        wf2Var.invalidate();
                    }
                }
                j2 = j;
                wf2Var.invalidate();
            }
            if (drawableArr[r12] != null && ((i40 = iArr[r12]) == 1 || i40 == 3)) {
                if (i40 == 3) {
                    canvas4.save();
                    float f37 = wf2Var.y5;
                    canvas4.scale(f37, f37, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
                }
                drawableArr[r12].draw(canvas4);
                if (iArr[r12] == 3) {
                    canvas4.restore();
                }
            }
            O4 = wf2Var.W5.O4();
            TLRPC.Poll poll3 = wf2Var.p5;
            boolean z6 = (poll3 == null && poll3.multiple_choice) ? true : r12;
            boolean z7 = (O4 || !wf2Var.W5.q()) ? r12 : true;
            boolean z8 = (wf2Var.c5 || this.w || !this.v) ? r12 : true;
            if (this.C || z8) {
                f12 = 255.0f;
            } else {
                boolean z9 = wf2Var.h5;
                float f38 = this.r;
                if (z9) {
                    f38 = 1.0f - f38;
                }
                f12 = Math.min(f38 / f10, 1.0f) * 255.0f;
            }
            i14 = (int) f12;
            max = Math.max(wf2Var.Y4, (int) r12);
            while (true) {
                i15 = wf2Var.Z4;
                if (i15 == i13) {
                    i15 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                if (max <= Math.min(i15, arrayList.size() - 1)) {
                    break;
                }
                ArrayList arrayList5 = arrayList;
                uf2 uf2Var = (uf2) arrayList5.get(max);
                uf2Var.a = (int) f8;
                int i47 = uf2Var.b;
                int i48 = uf2Var.c;
                if (uf2Var.A != null) {
                    i47 = an.Y1(dg2Var.N1, uf2Var.C, i47);
                    i48 = an.Y1(dg2Var.N1, uf2Var.D, i48);
                }
                int i49 = i48;
                q9c q9cVar = uf2Var.t;
                if ((q9cVar == null || q9cVar.id != wf2Var.i6) && (((bArr = wf2Var.k6) == null || Arrays.equals(uf2Var.s.option, bArr)) && ((pollAnswer = uf2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, wf2Var.j6)))) {
                    canvas4.save();
                    int i50 = i12;
                    int q1 = ord.q1(0.12f, i50);
                    if (uf2Var.v != q1) {
                        e4a e4aVar = uf2Var.w;
                        uf2Var.v = q1;
                        i22 = i14;
                        ord.G1(e4aVar, q1, false);
                    } else {
                        i22 = i14;
                    }
                    long j6 = j2;
                    uf2Var.w.setBounds((int) (f8 - an.M(8.0f)), (wf2Var.tb + i47) - an.M(f11), (int) (f30 - an.M(23.0f)), an.M(f11) + wf2Var.tb + i47 + i49);
                    uf2Var.w.draw(canvas4);
                    canvas4.restore();
                    gy8 gy8Var2 = uf2Var.x;
                    if (gy8Var2 != null) {
                        i23 = i3;
                        i25 = i4;
                        gy8Var2.setBounds(i23, (wf2Var.tb + i47) - an.M(f11), i25, an.M(f11) + wf2Var.tb + i47 + i49);
                        i24 = i11;
                        uf2Var.x.k(i24);
                        gy8 gy8Var3 = uf2Var.x;
                        Paint paint2 = wf2Var.T6.c;
                        gy8Var3.c(canvas4);
                    } else {
                        i23 = i3;
                        i24 = i11;
                        i25 = i4;
                    }
                    canvas4.save();
                    uf2Var.m = an.M(z7 ? 48.0f : 35.0f) + f8;
                    uf2Var.n = wf2Var.tb + i47;
                    canvas4.translate(an.M(z7 ? 48.0f : 35.0f) + f8, i47 + wf2Var.tb);
                    if (dg2Var.x0) {
                        canvas4.translate(0.0f, dg2Var.k0);
                    }
                    int alpha2 = ord.J2.getAlpha();
                    if (uf2Var.A != null) {
                        i26 = alpha2;
                        ord.J2.setAlpha((int) (alpha2 * dg2Var.N1));
                    } else {
                        i26 = alpha2;
                    }
                    canvas4.save();
                    if (O4 && z7 && uf2Var.q != null && (checkBoxBase2 = wf2Var.n7[max]) != null) {
                        float progress = checkBoxBase2.getProgress();
                        canvas4.translate(0.0f, (-an.M(7.66f)) * progress);
                        uf2Var.n = ((-an.M(7.66f)) * progress) + uf2Var.n;
                    }
                    if (max == wf2Var.B0 && wf2Var.A4.h(canvas4, 4)) {
                        wf2Var.invalidate();
                    }
                    if (uf2Var.o && (gy8Var = uf2Var.x) != null) {
                        canvas4.translate(-gy8Var.d(an.M(7.0f)), 0.0f);
                    }
                    uf2Var.p.draw(canvas4);
                    StaticLayout staticLayout4 = uf2Var.p;
                    wn wnVar = uf2Var.r;
                    if (uf2Var.A != null) {
                        int i51 = i24;
                        f15 = dg2Var.N1;
                        i27 = i51;
                    } else {
                        i27 = i24;
                        f15 = 1.0f;
                    }
                    i28 = max;
                    i29 = i27;
                    i30 = i25;
                    f16 = f8;
                    int i52 = i26;
                    j3 = j6;
                    arrayList3 = arrayList5;
                    i31 = i23;
                    i32 = i22;
                    ao.drawAnimatedEmojis(canvas, staticLayout4, wnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f15, wf2Var.P1(1, staticLayout4.getPaint().getColor()));
                    if (uf2Var.A != null) {
                        ord.J2.setAlpha((int) ((1.0f - dg2Var.N1) * i52));
                        uf2Var.A.draw(canvas);
                        StaticLayout staticLayout5 = uf2Var.A;
                        ao.drawAnimatedEmojis(canvas, staticLayout5, uf2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - dg2Var.N1, wf2Var.P1(1, staticLayout5.getPaint().getColor()));
                        ord.J2.setAlpha(i52);
                    }
                    canvas.restore();
                    if (O4 && z7 && uf2Var.q != null && (checkBoxBase = wf2Var.n7[i28]) != null) {
                        float progress2 = checkBoxBase.getProgress();
                        if (progress2 > 0.0f) {
                            eod eodVar5 = uf2Var.q;
                            eodVar5.p = f29 - an.M(8.0f);
                            eodVar5.c(0.0f, (uf2Var.q.h() / f9) + (uf2Var.p.getHeight() - an.M(6.0f)), progress2, i50, canvas);
                            i33 = i50;
                            canvas2 = canvas;
                            ord.J2.setAlpha(i52);
                            if (!O4 || ((!wf2Var.c5 || (!this.w && this.v)) && !wf2Var.d5 && !wf2Var.e5 && ((!this.x || (this.v && !this.w)) && (!this.C || z8)))) {
                                rectF2 = rectF;
                                i34 = 2;
                            } else {
                                TLRPC.Poll poll4 = wf2Var.p5;
                                if (poll4 == null || !poll4.quiz) {
                                    ord.Q1.setColor(wf2Var.f2(wf2Var.W5.a4() ? ord.kc : ord.ie));
                                } else {
                                    boolean z10 = uf2Var.l;
                                    vh7 vh7Var = wf2Var.W5;
                                    int i53 = z10 ? vh7Var.a4() ? ord.Z9 : ord.Y9 : vh7Var.a4() ? ord.ba : ord.aa;
                                    if (!wf2Var.T6.l() || ord.e1(i53)) {
                                        ord.Q1.setColor(wf2Var.f2(i53));
                                    } else {
                                        ord.Q1.setColor(wf2Var.f2(wf2Var.W5.a4() ? ord.kc : ord.ie));
                                    }
                                }
                                if (this.C && !z8) {
                                    float f39 = i32;
                                    ord.G2.setAlpha((int) ((ord.G2.getAlpha() / 255.0f) * f39));
                                    ord.Q1.setAlpha((int) (f39 * (ord.Q1.getAlpha() / 255.0f)));
                                }
                                boolean z11 = uf2Var.i || uf2Var.k || ((poll = wf2Var.p5) != null && poll.quiz && uf2Var.l && (wf2Var.c5 || wf2Var.d5 || wf2Var.e5 || (this.x && (!this.v || this.w))));
                                int i54 = uf2Var.f;
                                String format = String.format("%d%%", Integer.valueOf(x0h.b((int) Math.ceil(((uf2Var.d - i54) * this.r) + i54), 0, 100)));
                                float ceil2 = (-an.M(6.5f)) - ((int) Math.ceil(ord.G2.measureText(format)));
                                float M18 = an.M(14.0f);
                                if (!z11 || (staticLayout = uf2Var.p) == null) {
                                    i38 = 2;
                                } else {
                                    i38 = 2;
                                    if (staticLayout.getLineCount() < 2) {
                                        f17 = wf2Var.a5;
                                        canvas2.drawText(format, ceil2, M18 + f17, ord.G2);
                                        int M19 = wf2Var.j7 - an.M(76.0f);
                                        float f40 = uf2Var.h;
                                        float f41 = ((uf2Var.g - f40) * this.r) + f40;
                                        if (z8) {
                                            int color3 = ord.Q1.getColor();
                                            int alpha3 = Color.alpha(color3);
                                            float M20 = M19 - (this.u ? an.M(37.33f) : 0);
                                            i39 = i29;
                                            ord.Q1.setColor(gr2.p(i39, (alpha3 << 4) / e38.d4));
                                            float f42 = f41 * M20;
                                            i34 = i38;
                                            rectF2 = rectF;
                                            rectF2.set(Math.max(f42 - an.M(f9), 0.0f), an.M(6.0f) + i49, M20, an.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, an.M(f9), an.M(f9), ord.Q1);
                                            ord.Q1.setColor(color3);
                                            rectF2.set(0.0f, an.M(6.0f) + i49, f42, an.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, an.M(f9), an.M(f9), ord.Q1);
                                        } else {
                                            i34 = i38;
                                            rectF2 = rectF;
                                            i39 = i29;
                                        }
                                        if (z11) {
                                            i29 = i39;
                                        } else {
                                            float M21 = rectF2.left - an.M(15.5f);
                                            float centerY = rectF2.centerY() + wf2Var.a5;
                                            float M22 = an.M(7.0f);
                                            float M23 = an.M(z6 ? 4.5f : 7.0f);
                                            float f43 = M21 - M22;
                                            float f44 = centerY - M22;
                                            float f45 = M21 + M22;
                                            float f46 = centerY + M22;
                                            canvas2.saveLayerAlpha(f43, f44, f45, f46, i32);
                                            TLRPC.Poll poll5 = wf2Var.p5;
                                            Drawable drawable2 = (poll5 == null || !poll5.quiz || uf2Var.l) ? ord.E4[wf2Var.W5.a4() ? 1 : 0] : ord.F4[wf2Var.W5.a4() ? 1 : 0];
                                            ai0.p(drawable2, M21 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                            drawable2.draw(canvas2);
                                            if (wf2Var.fe == null) {
                                                Paint paint3 = new Paint(1);
                                                wf2Var.fe = paint3;
                                                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                            }
                                            wf2Var.fe.setColor(ord.Q1.getColor());
                                            i29 = i39;
                                            i32 = i32;
                                            canvas2.drawRoundRect(f43, f44, f45, f46, M23, M23, wf2Var.fe);
                                            canvas.restore();
                                        }
                                    }
                                }
                                f17 = 0.0f;
                                canvas2.drawText(format, ceil2, M18 + f17, ord.G2);
                                int M192 = wf2Var.j7 - an.M(76.0f);
                                float f402 = uf2Var.h;
                                float f412 = ((uf2Var.g - f402) * this.r) + f402;
                                if (z8) {
                                }
                                if (z11) {
                                }
                            }
                            if (!O4 || (!(wf2Var.c5 || wf2Var.d5 || wf2Var.e5 || (this.x && (!this.v || this.w))) || z8 || this.C)) {
                                if (wf2Var.K2()) {
                                    ord.Y1.setColor(wf2Var.f2(wf2Var.W5.a4() ? ord.lc : ord.je));
                                } else {
                                    ord.Y1.setColor(wf2Var.f2(wf2Var.W5.a4() ? ord.mc : ord.ke));
                                }
                                if (this.C && !z8) {
                                    ord.Y1.setAlpha((int) ((255 - i32) * (ord.Y1.getAlpha() / 255.0f)));
                                }
                                canvas4 = canvas;
                                canvas4.drawLine(-an.M(f9), an.M(f11) + i49, f29 - an.M(z7 ? 71.0f : 58.0f), an.M(f11) + i49, ord.Y1);
                                if (O4) {
                                    if (wf2Var.f5) {
                                        i35 = i28;
                                        if (i35 != wf2Var.j5 || z8) {
                                            rectF = rectF2;
                                            if (this.x || (this.v && !this.w)) {
                                                if (wf2Var.W5.a4()) {
                                                    ord.V1.setColor(wf2Var.f2(wf2Var.K2() ? ord.Fb : ord.Eb));
                                                } else {
                                                    ord.V1.setColor(wf2Var.f2(wf2Var.K2() ? ord.md : ord.ld));
                                                }
                                                if (this.C && !z8) {
                                                    ord.V1.setAlpha((int) ((255 - i32) * (ord.V1.getAlpha() / 255.0f)));
                                                }
                                                float f47 = -an.M(z7 ? 35.0f : 22.0f);
                                                float M24 = an.M(9.0f);
                                                float M25 = an.M(z6 ? 8.0f : 8.5f);
                                                if (z6) {
                                                    i28 = i35;
                                                    canvas.drawRoundRect(f47 - M25, M24 - M25, f47 + M25, M25 + M24, an.M(4.0f), an.M(4.0f), ord.V1);
                                                    canvas3 = canvas;
                                                } else {
                                                    i28 = i35;
                                                    canvas3 = canvas;
                                                    canvas3.drawCircle(f47, M24, M25, ord.V1);
                                                    if (!z8) {
                                                    }
                                                }
                                                int M26 = an.M(z6 ? 8.0f : 8.5f);
                                                i36 = ord.e7;
                                                if (wf2Var.W5.a4() && wf2Var.f2(i36) == -1) {
                                                    i36 = ord.lb;
                                                }
                                                wf2Var.n7[i28].h(-1, wf2Var.W5.a4() ? ord.kc : ord.ie, i36);
                                                i37 = M26 / 2;
                                                wf2Var.n7[i28].e((-an.M(z7 ? 35.0f : 22.0f)) - i37, an.M(9.0f) - i37, M26, M26);
                                                wf2Var.n7[i28].i(z6 ? an.M(5.0f) : 0.0f);
                                                wf2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                                                wf2Var.n7[i28].a(canvas3);
                                                if (uf2Var.t != null && uf2Var.z != null) {
                                                    if (this.J == null) {
                                                        Paint paint4 = new Paint(1);
                                                        this.J = paint4;
                                                        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                    }
                                                    float progress3 = wf2Var.n7[i28].getProgress();
                                                    float V1 = an.V1(0.5f, 1.0f, progress3);
                                                    uf2Var.z.h0(an.M(8.0f) + ((-an.M(!z7 ? 35.0f : 22.0f)) - i37), an.M(9.0f) - (an.M(20.0f) / 2), an.M(20.0f), an.M(20.0f));
                                                    ImageReceiver imageReceiver = uf2Var.z;
                                                    canvas4 = canvas;
                                                    canvas4.saveLayerAlpha(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), uf2Var.z.w(), e38.d4, 31);
                                                    canvas4.save();
                                                    ImageReceiver imageReceiver2 = uf2Var.z;
                                                    canvas4.scale(V1, V1, imageReceiver2.O0, imageReceiver2.r());
                                                    uf2Var.z.setAlpha(progress3);
                                                    uf2Var.z.g(canvas4);
                                                    canvas4.restore();
                                                    canvas4.drawCircle(-an.M(z7 ? 35.0f : 22.0f), an.M(9.0f), an.M(11.0f), this.J);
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
                                            ord.V1.setColor(wf2Var.f2(wf2Var.W5.a4() ? ord.kc : ord.ie));
                                            if (this.C && !z8) {
                                                ord.V1.setAlpha((int) ((255 - i32) * (ord.V1.getAlpha() / 255.0f)));
                                            }
                                            rectF2.set((-an.M(z7 ? 35.0f : 22.0f)) - an.M(8.5f), an.M(9.0f) - an.M(8.5f), an.M(8.5f) + (-an.M(23.0f)), an.M(8.5f) + an.M(9.0f));
                                            RectF rectF6 = rectF2;
                                            canvas4.drawArc(rectF6, this.E, wf2Var.k5, false, ord.V1);
                                            rectF = rectF6;
                                            canvas4 = canvas;
                                            i28 = i35;
                                            canvas4.restore();
                                        }
                                    }
                                } else if (!z7) {
                                    if (uf2Var.i) {
                                        if (this.L == null) {
                                            Path path = new Path();
                                            this.L = path;
                                            path.moveTo(-an.M(3.66f), an.M(0.16f));
                                            this.L.lineTo(an.M(-1.0f), an.M(3.0f));
                                            this.L.lineTo(an.M(3.66f), an.M(-3.0f));
                                        }
                                        if (this.K == null) {
                                            Paint paint5 = new Paint(1);
                                            this.K = paint5;
                                            paint5.setStyle(Paint.Style.STROKE);
                                            this.K.setStrokeCap(Paint.Cap.ROUND);
                                            this.K.setStrokeJoin(Paint.Join.ROUND);
                                        }
                                        this.K.setStrokeWidth(an.M(1.833f));
                                        this.K.setColor(wf2Var.f2(wf2Var.W5.a4() ? ord.kc : ord.ie));
                                        canvas4.save();
                                        canvas4.translate(-an.M(z7 ? 35.0f : 22.0f), an.M(9.0f));
                                        canvas4.drawPath(this.L, this.K);
                                        canvas4.restore();
                                    } else {
                                        ord.Y1.setColor(wf2Var.f2(wf2Var.W5.a4() ? ord.kc : ord.ie));
                                        canvas4.drawCircle(-an.M(z7 ? 35.0f : 22.0f), an.M(9.0f), an.M(2.5f), ord.Y1);
                                    }
                                }
                                rectF = rectF2;
                                i35 = i28;
                                if (this.x) {
                                }
                                if (wf2Var.W5.a4()) {
                                }
                                if (this.C) {
                                    ord.V1.setAlpha((int) ((255 - i32) * (ord.V1.getAlpha() / 255.0f)));
                                }
                                float f472 = -an.M(z7 ? 35.0f : 22.0f);
                                float M242 = an.M(9.0f);
                                float M252 = an.M(z6 ? 8.0f : 8.5f);
                                if (z6) {
                                }
                                int M262 = an.M(z6 ? 8.0f : 8.5f);
                                i36 = ord.e7;
                                if (wf2Var.W5.a4()) {
                                    i36 = ord.lb;
                                }
                                wf2Var.n7[i28].h(-1, wf2Var.W5.a4() ? ord.kc : ord.ie, i36);
                                i37 = M262 / 2;
                                wf2Var.n7[i28].e((-an.M(z7 ? 35.0f : 22.0f)) - i37, an.M(9.0f) - i37, M262, M262);
                                wf2Var.n7[i28].i(z6 ? an.M(5.0f) : 0.0f);
                                wf2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                                wf2Var.n7[i28].a(canvas3);
                                if (uf2Var.t != null) {
                                    if (this.J == null) {
                                    }
                                    float progress32 = wf2Var.n7[i28].getProgress();
                                    float V12 = an.V1(0.5f, 1.0f, progress32);
                                    uf2Var.z.h0(an.M(8.0f) + ((-an.M(!z7 ? 35.0f : 22.0f)) - i37), an.M(9.0f) - (an.M(20.0f) / 2), an.M(20.0f), an.M(20.0f));
                                    ImageReceiver imageReceiver3 = uf2Var.z;
                                    canvas4 = canvas;
                                    canvas4.saveLayerAlpha(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), uf2Var.z.w(), e38.d4, 31);
                                    canvas4.save();
                                    ImageReceiver imageReceiver22 = uf2Var.z;
                                    canvas4.scale(V12, V12, imageReceiver22.O0, imageReceiver22.r());
                                    uf2Var.z.setAlpha(progress32);
                                    uf2Var.z.g(canvas4);
                                    canvas4.restore();
                                    canvas4.drawCircle(-an.M(z7 ? 35.0f : 22.0f), an.M(9.0f), an.M(11.0f), this.J);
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
                    ord.J2.setAlpha(i52);
                    if (O4) {
                    }
                    rectF2 = rectF;
                    i34 = 2;
                    if (O4) {
                    }
                    if (wf2Var.K2()) {
                    }
                    if (this.C) {
                        ord.Y1.setAlpha((int) ((255 - i32) * (ord.Y1.getAlpha() / 255.0f)));
                    }
                    canvas4 = canvas;
                    canvas4.drawLine(-an.M(f9), an.M(f11) + i49, f29 - an.M(z7 ? 71.0f : 58.0f), an.M(f11) + i49, ord.Y1);
                    if (O4) {
                    }
                    rectF = rectF2;
                    i35 = i28;
                    if (this.x) {
                    }
                    if (wf2Var.W5.a4()) {
                    }
                    if (this.C) {
                    }
                    float f4722 = -an.M(z7 ? 35.0f : 22.0f);
                    float M2422 = an.M(9.0f);
                    float M2522 = an.M(z6 ? 8.0f : 8.5f);
                    if (z6) {
                    }
                    int M2622 = an.M(z6 ? 8.0f : 8.5f);
                    i36 = ord.e7;
                    if (wf2Var.W5.a4()) {
                    }
                    wf2Var.n7[i28].h(-1, wf2Var.W5.a4() ? ord.kc : ord.ie, i36);
                    i37 = M2622 / 2;
                    wf2Var.n7[i28].e((-an.M(z7 ? 35.0f : 22.0f)) - i37, an.M(9.0f) - i37, M2622, M2622);
                    wf2Var.n7[i28].i(z6 ? an.M(5.0f) : 0.0f);
                    wf2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                    wf2Var.n7[i28].a(canvas3);
                    if (uf2Var.t != null) {
                    }
                    canvas4 = canvas3;
                    canvas4.restore();
                } else {
                    i32 = i14;
                    j3 = j2;
                    i28 = max;
                    arrayList3 = arrayList5;
                    f16 = f8;
                    i34 = i10;
                    i33 = i12;
                    i29 = i11;
                    i30 = i4;
                    i31 = i3;
                }
                max = i28 + 1;
                i12 = i33;
                i14 = i32;
                f8 = f16;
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
            float f48 = f8;
            arrayList2 = arrayList;
            int i56 = i10;
            i16 = i4;
            i17 = i3;
            if (arrayList2.isEmpty()) {
                uf2 uf2Var2 = (uf2) w50.g(1, arrayList2);
                int i57 = uf2Var2.b;
                int i58 = uf2Var2.c;
                if (uf2Var2.A != null) {
                    i57 = an.Y1(dg2Var.N1, uf2Var2.C, i57);
                    i58 = an.Y1(dg2Var.N1, uf2Var2.D, i58);
                }
                i18 = wf2Var.tb + i57 + i58;
            } else {
                i18 = 0;
            }
            if (this.s) {
                i19 = 0;
            } else {
                i19 = dg2Var.X2 ? an.Y1(dg2Var.N1, dg2Var.Z2, wf2Var.T1) : wf2Var.T1;
            }
            if (this.s || this.l == null) {
                i20 = i17;
                i21 = i16;
            } else {
                int M27 = an.M(f11) + i18;
                int M28 = an.M(44.33f);
                sx8 sx8Var = this.l;
                TLRPC.Poll poll6 = wf2Var.p5;
                sx8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? ord.C2 : ord.z2).getColor());
                i20 = i17;
                i21 = i16;
                this.l.setBounds(i20, M27, i21, M28 + M27);
                this.l.draw(canvas4);
                if (wf2Var.rb != null) {
                    canvas4.save();
                    canvas4.translate(i20, M27);
                    wf2Var.rb.g1(wf2Var);
                    canvas4.restore();
                }
                if ((!wf2Var.c5 && !wf2Var.d5 && !wf2Var.e5) || z8 || this.C) {
                    int color4 = ord.Y1.getColor();
                    if (wf2Var.K2()) {
                        ord.Y1.setColor(wf2Var.f2(wf2Var.W5.a4() ? ord.mc : ord.ke));
                    } else {
                        ord.Y1.setColor(wf2Var.f2(wf2Var.W5.a4() ? ord.lc : ord.je));
                    }
                    if (this.C && !z8) {
                        ord.Y1.setAlpha((int) ((255 - i55) * (ord.Y1.getAlpha() / 255.0f)));
                    }
                    float f49 = M27 + i19;
                    canvas4.drawLine((f48 + an.M(35.0f)) - an.M(f9), f49, ((f48 + an.M(35.0f)) + f29) - an.M(58.0f), f49, ord.Y1);
                    ord.Y1.setColor(color4);
                }
            }
            if (this.s) {
                i18 += i19;
            }
            wy8 wy8Var2 = this.k;
            float b = wy8Var2 == null ? wy8Var2.b() : 0.0f;
            float f50 = (O4 && (hpVar = wf2Var.F3) != null && hpVar.isVisible()) ? 1.0f : 0.0f;
            z2 = wf2Var.x2;
            float f51 = !z2 ? 1.0f : 0.0f;
            if (z2) {
                f13 = b;
                if (wf2Var.E3 != null) {
                    float M29 = ((1.0f - f50) * an.M(6.0f)) + an.M(25.0f) + i18;
                    canvas4.save();
                    if (dg2Var.x0) {
                        canvas4.translate(((wf2Var.getBackgroundDrawableRight() + dg2Var.i0) + (wf2Var.getBackgroundDrawableLeft() + dg2Var.h0)) / f9, M29);
                    } else {
                        canvas4.translate((wf2Var.getBackgroundDrawableRight() + wf2Var.getBackgroundDrawableLeft()) / f9, M29);
                    }
                    wf2Var.E3.setBounds(-1, -1, 1, 1);
                    hp hpVar2 = wf2Var.E3;
                    TLRPC.Poll poll7 = wf2Var.p5;
                    hpVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? ord.C2 : ord.z2).getColor());
                    wf2Var.E3.draw(canvas4);
                    canvas4.restore();
                }
            } else {
                int M30 = an.M((wf2Var.W5.a4() || wf2Var.I6 || wf2Var.M) ? f9 : 8.0f) + wf2Var.getCurrentBackgroundLeft();
                int M31 = an.M(f11) + i18;
                if (wf2Var.W5.a4()) {
                    ord.G2.setColor(wf2Var.f2(ord.Ib));
                } else {
                    ord.G2.setColor(wf2Var.f2(ord.vd));
                }
                f13 = b;
                wf2Var.P2.set(M30, M31, wf2Var.G2 + M30, an.M(44.0f) + M31);
                Drawable drawable3 = drawableArr[0];
                if (drawable3 != null && iArr[0] == i56) {
                    drawable3.setBounds(M30 - an.M(this.b ? 6.0f : 0.0f), M31, wf2Var.G2 + M30, an.M(44.0f) + M31);
                    drawableArr[0].draw(canvas4);
                }
                if (wf2Var.W5.e4() && (wy8Var = this.k) != null) {
                    wy8Var.c(wf2Var.f2(wf2Var.W5.a4() ? ord.Ib : ord.vd));
                    this.k.setBounds(i20, M31, i21, an.M(44.0f) + M31);
                    this.k.d((-an.M(7.0f)) * f50);
                    this.k.draw(canvas4);
                } else if (wf2Var.u2 != null) {
                    canvas4.save();
                    canvas4.translate(M30 + wf2Var.E2, an.M(14.5f) + M31);
                    wf2Var.u2.draw(canvas4);
                    canvas4.restore();
                }
            }
            if (!O4 || wf2Var.F3 == null) {
                f14 = 1.0f;
            } else {
                float M32 = (an.M(3.0f) * f51) + kl4.z(1.0f, f50, an.M(6.0f), an.M(41.0f) + i18);
                canvas4.save();
                if (dg2Var.x0) {
                    canvas4.translate(((wf2Var.getBackgroundDrawableRight() + dg2Var.i0) + (wf2Var.getBackgroundDrawableLeft() + dg2Var.h0)) / f9, M32);
                } else {
                    canvas4.translate((i20 + i21) / f9, M32);
                }
                wf2Var.F3.setBounds(-1, -1, 1, 1);
                hp hpVar3 = wf2Var.F3;
                TLRPC.Poll poll8 = wf2Var.p5;
                hpVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? ord.C2 : ord.z2).getColor());
                f14 = 1.0f;
                sx3.b(canvas4, wf2Var.F3, 1.0f - f13);
                canvas4.restore();
            }
            j(j7);
            canvas4.restore();
            if (f13 >= f14) {
                wf2Var.X(true);
            }
            bj9Var = wf2Var.u3;
            if (bj9Var == null) {
                if ((bj9Var.e || bj9Var.f) && (vg7Var = wf2Var.T6) != null) {
                    canvas4.save();
                    canvas4.clipPath(vg7Var.n());
                    Paint paint6 = wf2Var.u3.i;
                    vh7 vh7Var2 = wf2Var.W5;
                    int f210 = wf2Var.f2((vh7Var2 == null || !vh7Var2.a4() || wf2Var.W5.t1) ? ord.Fd : ord.Lb);
                    ord.i1();
                    paint6.setColor(ord.q1(0.2f, f210));
                    wf2Var.u3.c(canvas4, wf2Var.r0, wf2Var.x0, vg7Var.getBounds(), wf2Var.V1(true));
                    canvas.restore();
                    return;
                }
                return;
            }
            return;
        }
        M = wf2Var2.l7 - wf2Var2.j7;
        compactAvatarColumnWidth = an.M(11.0f);
        f5 = compactAvatarColumnWidth + M;
        z = dg2Var2.x0;
        if (z) {
        }
        f6 = f5;
        float f282 = wf2Var2.j7;
        if (z) {
        }
        float f292 = f282;
        int M42 = (int) (f6 - an.M(9.0f));
        float f302 = f6 + f292;
        int M52 = (int) (f302 - an.M(22.0f));
        if (f <= an.M(8.0f)) {
        }
        if (wf2Var.r2 == null) {
        }
        iy8Var = this.m;
        if (iy8Var == null) {
        }
        i8 = i6;
        i9 = i;
        f8 = f6;
        int M142 = an.M(20.0f) + i7 + wf2Var.tb + this.q + wf2Var.A3 + i5;
        if (wf2Var.k3 == null) {
        }
        if (wf2Var.d5) {
        }
        i11 = i9;
        i12 = i8;
        f11 = 13.0f;
        i13 = -1;
        j2 = j;
        if (drawableArr[r12] != null) {
            if (i40 == 3) {
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
            }
        }
        O4 = wf2Var.W5.O4();
        TLRPC.Poll poll32 = wf2Var.p5;
        if (poll32 == null) {
        }
        if (O4) {
        }
        if (wf2Var.c5) {
        }
        if (this.C) {
        }
        f12 = 255.0f;
        i14 = (int) f12;
        max = Math.max(wf2Var.Y4, (int) r12);
        while (true) {
            i15 = wf2Var.Z4;
            if (i15 == i13) {
            }
            if (max <= Math.min(i15, arrayList.size() - 1)) {
            }
            max = i28 + 1;
            i12 = i33;
            i14 = i32;
            f8 = f16;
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
        float f482 = f8;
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
        wy8 wy8Var22 = this.k;
        if (wy8Var22 == null) {
        }
        if (O4) {
        }
        z2 = wf2Var.x2;
        if (!z2) {
        }
        if (z2) {
        }
        if (O4) {
        }
        f14 = 1.0f;
        j(j72);
        canvas4.restore();
        if (f13 >= f14) {
        }
        bj9Var = wf2Var.u3;
        if (bj9Var == null) {
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((uf2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        sx8 sx8Var = this.l;
        if (sx8Var != null) {
            sx8Var.a.setState(StateSet.NOTHING);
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
    public final void i(vh7 vh7Var, boolean z) {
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
        km9 km9Var;
        int i2;
        int i3;
        boolean z10;
        CharSequence charSequence2;
        int i4;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        uf2 uf2Var;
        Boolean bool;
        e4a W;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i7;
        km9 km9Var2;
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
        uf2 uf2Var2;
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
        i9e i9eVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        hp hpVar;
        int currentTime;
        int i15;
        TLRPC.Message message2;
        i9e i9eVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i16;
        boolean z17;
        int i17;
        vh7 vh7Var2 = vh7Var;
        wf2 wf2Var = this.a;
        km9 km9Var3 = wf2Var.R;
        ArrayList arrayList5 = wf2Var.W4;
        int i18 = wf2Var.g6;
        if (wf2Var.s5 == null) {
            wf2Var.s5 = new xwd();
        }
        wf2Var.e5 = false;
        wf2Var.B0(0);
        wf2Var.D9 = true;
        wf2Var.N9 = !wf2Var.A6;
        wf2Var.R1 = false;
        int min = Math.min(an.M(500.0f), vh7Var2.p1());
        wf2Var.j7 = an.M(31.0f) + min;
        TLRPC.MessageMedia r1 = vh7.r1(vh7Var2.k);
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
            wf2Var.d5 = z21;
            z2 = z18;
            wf2Var.e5 = vh7Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = qo6.L0(2131750613);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? qo6.L0(z23 ? 2131746009 : 2131754201) : z23 ? qo6.L0(2131746152) : qo6.L0(2131754202);
            }
            L0 = L02;
            wf2Var.p5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            wf2Var.q5 = pollResults2.results;
            wf2Var.r5 = pollResults2.total_voters;
            CharSequence charSequence6 = vh7Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                vh7Var2.m0();
                this.d = vh7Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = wf2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = wf2Var.j7 - an.M(38.0f);
                this.e = M2 - an.M(18.0f);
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
                        this.n = new iy8(i18, wf2Var, wf2Var.pc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                    }
                    z17 = z19;
                    i17 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.l(vh7Var2, tL_messageMediaPoll.results.solution_media, vh7Var, i17, ey8.c(-3, vh7Var2.k), !z);
                    iy8 iy8Var = this.n;
                    if (iy8Var.W) {
                        this.f = iy8Var.f(i17);
                    }
                    if (wf2Var.R0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(qo6.L0(2131746010), ord.S2, min - an.M(30.0f), TextUtils.TruncateAt.END), ord.S2, min - an.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                th7 th7Var = new th7(vh7Var2, this.d, ord.U2, i17 - an.M(11.0f));
                wf2Var.w3 = th7Var;
                int M3 = an.M(37.0f) + th7Var.b();
                int i20 = this.f;
                this.g = M3 + (i20 > 0 ? i20 + an.M(14.0f) : 0);
                z3 = false;
                wf2Var.db = ao.update(0, (View) wf2Var, false, wf2Var.db, (ArrayList<sh7>) wf2Var.w3.f);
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
            wf2Var.d5 = false;
            this.v = false;
            r9c r9cVar = ((TLRPC.TL_messageMediaToDo) r1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = r9cVar.title;
            L0 = qo6.L0((!r9cVar.others_can_complete || vh7Var2.D0() == mfe.h(i18).e()) ? 2131748102 : 2131748227);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (vh7Var2.M2 && (message2 = vh7Var2.k) != null && (i9eVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = i9eVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        wf2Var.c5 = vh7Var2.h5();
        this.w = vh7Var2.O2();
        float f4 = f;
        this.x = e1g.a(jz8.a(vh7Var2), 7);
        if (wf2Var.c5) {
            vh7Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = p24.l(new SpannableStringBuilder(tL_textWithEntities.text), ord.I2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable O5 = vh7.O5(l, arrayList6, ord.I2.getFontMetricsInt(), true);
            vh7.a(O5, tL_textWithEntities.entities, wf2Var.W5.a4());
            charSequence = O5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, ord.I2, (an.M(2.0f) + min) - (wf2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        wf2Var.r2 = staticLayout;
        wf2Var.cb = ao.update(0, (View) wf2Var, false, wf2Var.cb, staticLayout);
        StaticLayout staticLayout2 = wf2Var.r2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i21 = 0; i21 < lineCount; i21++) {
                f2 = 0.0f;
                if (wf2Var.r2.getLineLeft(i21) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, ord.N2, min, truncateAt), ord.N2, (an.M(2.0f) + min) - (wf2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        wf2Var.k3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = qo6.a0;
            if (!z8) {
                i15 = 0;
                if (z25) {
                    wf2Var.m3 = -((int) Math.ceil(wf2Var.k3.getLineLeft(0)));
                }
                wf2Var.m3 = i15;
            } else if (z25) {
                i15 = 0;
                wf2Var.m3 = i15;
            } else {
                wf2Var.m3 = (int) Math.ceil(r7 - wf2Var.k3.getLineWidth(0));
            }
        }
        int M4 = min - an.M(vh7Var2.a4() ? 28.0f : 8.0f);
        float f5 = f2;
        if (wf2Var.p6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? ord.C2 : ord.z2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) r1;
                ellipsize = (wf2Var.W5.a4() || wf2Var.W5.D0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? qo6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(vh7.C0(tL_messageMediaToDo2))) : qo6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(vh7.C0(tL_messageMediaToDo2)), dm3.k(mfe.w0, wf2Var.W5.d1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? qo6.L0(2131747698) : qo6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? qo6.L0(2131747699) : qo6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!wf2Var.d5 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) r1;
                int i22 = tL_messageMediaPoll2.poll.close_date;
                if (i22 > 0 && (currentTime = i22 - ConnectionsManager.getInstance(i18).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    r23 r23Var = this.j;
                    if (r23Var == null) {
                        r23Var = new r23(new n71((byte) 3, this, z26));
                        this.j = r23Var;
                    }
                    z9 = z5;
                    r23Var.a(currentTime);
                    hp hpVar2 = wf2Var.F3;
                    if (hpVar2 == null) {
                        hp hpVar3 = new hp(false, true, true);
                        wf2Var.F3 = hpVar3;
                        hpVar3.setCallback(wf2Var);
                        hpVar2 = wf2Var.F3;
                        hpVar2.b = 17;
                        hpVar2.N = an.q.x;
                    }
                    hpVar2.w(an.M(11.0f));
                    wf2Var.F3.u(((z9 || z6) ? ord.C2 : ord.z2).getColor());
                    wf2Var.F3.t(qo6.M(currentTime, z26), !z, true);
                    hpVar = wf2Var.E3;
                    if (hpVar == null) {
                        hp hpVar4 = new hp(false, true, true);
                        wf2Var.E3 = hpVar4;
                        hpVar4.setCallback(wf2Var);
                        hpVar = wf2Var.E3;
                        hpVar.b = 17;
                        hpVar.N = an.q.x;
                    }
                    hpVar.w(an.M(13.0f));
                    wf2Var.E3.u(((!z9 || z6) ? ord.C2 : ord.z2).getColor());
                    wf2Var.E3.t(ellipsize, !z, true);
                    wf2Var.D3 = null;
                }
            }
            z9 = z5;
            r23 r23Var2 = this.j;
            if (r23Var2 != null) {
                r23Var2.b();
            }
            wf2Var.F3 = null;
            hpVar = wf2Var.E3;
            if (hpVar == null) {
            }
            hpVar.w(an.M(13.0f));
            wf2Var.E3.u(((!z9 || z6) ? ord.C2 : ord.z2).getColor());
            wf2Var.E3.t(ellipsize, !z, true);
            wf2Var.D3 = null;
        }
        wf2Var.l3(vh7Var2);
        e(z24 ? 30 : kq7.w1(i18).r4.Y.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) r1).results) == null) {
            df0 df0Var = this.I;
            if (df0Var != null) {
                df0Var.d(null, false);
            }
        } else {
            df0 df0Var2 = this.I;
            if (df0Var2 != null) {
                df0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && wf2Var.f5 && wf2Var.g5) {
            try {
                wf2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = wf2Var.R0 && (wf2Var.f5 || wf2Var.h5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = wf2Var.V4;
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
                uf2 uf2Var3 = (uf2) obj5;
                uf2Var3.b();
                wf2 wf2Var2 = uf2Var3.E;
                ao.release(wf2Var2, uf2Var3.r);
                uf2Var3.r = null;
                ao.release(wf2Var2, uf2Var3.B);
                uf2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = wf2Var.R0 && (wf2Var.c5 || wf2Var.d5 || wf2Var.e5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    uf2 uf2Var4 = (uf2) arrayList2.get(i24);
                    int i25 = uf2Var4.f;
                    uf2Var4.d = (int) Math.ceil(((uf2Var4.d - i25) * this.r) + i25);
                    float f7 = uf2Var4.h;
                    uf2Var4.g = ((uf2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            wf2Var.f5 = false;
            wf2Var.j5 = -1;
            wpa B = wpa.B(i18);
            vh7 vh7Var3 = wf2Var.W5;
            bArr = vh7Var3 == null ? null : (byte[]) B.w.get("poll_" + vh7Var3.H1());
        }
        int i26 = vh7Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = wf2Var.r2;
        int height = i26 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i27 = 100;
        if (z2) {
            wf2Var.z1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) r1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    iy8 iy8Var2 = new iy8(i18, wf2Var, wf2Var.pc, false);
                    this.m = iy8Var2;
                    iy8Var2.b.r0(wf2Var.W0);
                }
                int M5 = ((wf2Var.j7 - an.M(13.0f)) - an.M(2.0f)) - an.M(2.0f);
                arrayList3 = arrayList2;
                km9Var = km9Var3;
                i2 = min;
                obj3 = ao.class;
                obj4 = m24.class;
                this.m.l(vh7Var2, tL_messageMediaPoll3.attached_media, vh7Var, M5, ey8.c(-2, vh7Var2.k), !z);
                iy8 iy8Var3 = this.m;
                if (iy8Var3.W) {
                    this.o = M5;
                    int f8 = iy8Var3.f(M5);
                    this.p = f8;
                    int M6 = an.M(4.0f) + an.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (wf2Var.R0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                km9Var = km9Var3;
                i2 = min;
                obj3 = ao.class;
                obj4 = m24.class;
            }
            fxd.b(tL_messageMediaPoll3.poll, mfe.h(i18).e());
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
                vh7 vh7Var4 = wf2Var.W5;
                int i33 = i29;
                if (!vh7Var4.M2 || (message = vh7Var4.k) == null || (i9eVar = message.translatedPoll) == null) {
                    i8 = i30;
                } else {
                    ArrayList arrayList11 = i9eVar.b;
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
                CharSequence n = p24.n(new SpannableStringBuilder(pollAnswer.text.text), ord.I2.getFontMetricsInt(), false, null, 0, 1.0f, i36);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable P5 = vh7.P5(n, arrayList13, ord.J2.getFontMetricsInt(), true, 1.2f, i36);
                    z12 = z11;
                    vh7.a(P5, pollAnswer.text.entities, wf2Var.W5.a4());
                    charSequence4 = P5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = ((ao[]) spannable.getSpans(0, charSequence5.length(), obj3)).length + ((m24[]) spannable.getSpans(0, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = 0;
                }
                i31 = i36 + i9;
                if (arrayList != null) {
                    for (int i37 = 0; i37 < arrayList.size(); i37++) {
                        TLRPC.PollAnswer pollAnswer4 = ((uf2) arrayList.get(i37)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((uf2) arrayList.get(i37)).s.option, pollAnswer.option))) {
                            uf2Var2 = (uf2) arrayList.get(i37);
                            break;
                        }
                    }
                }
                uf2Var2 = null;
                uf2 uf2Var5 = new uf2(wf2Var);
                if (uf2Var2 != null) {
                    uf2Var5.v = uf2Var2.v;
                    uf2Var5.w = uf2Var2.w;
                    uf2Var5.x = uf2Var2.x;
                    uf2Var2.x = null;
                } else {
                    int f22 = wf2Var.f2(ord.c6);
                    uf2Var5.v = f22;
                    uf2Var5.w = ord.W(f22, 0, 0);
                }
                if (uf2Var5.x == null) {
                    uf2Var5.x = new gy8(i18, wf2Var);
                }
                String c = ey8.c(pollAnswer.unshuffled_index, vh7Var2.k);
                gy8 gy8Var = uf2Var5.x;
                gy8Var.f = this.u;
                uf2 uf2Var6 = uf2Var2;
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
                vh7Var2 = vh7Var;
                gy8Var.g(vh7Var2, pollAnswer.media, vh7Var, c, !z);
                if (wf2Var.R0) {
                    uf2Var5.a();
                }
                uf2Var5.w.setCallback(wf2Var);
                uf2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, ord.J2, i2 - an.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                uf2Var5.p = staticLayout5;
                uf2Var5.o = false;
                uf2Var5.r = ao.update(0, (View) wf2Var, false, uf2Var5.r, staticLayout5);
                uf2Var5.b = an.M(52.0f) + i39;
                uf2Var5.c = uf2Var5.p.getHeight();
                uf2Var5.u = z29;
                if (uf2Var6 != null && uf2Var6.u != z29) {
                    StaticLayout staticLayout6 = uf2Var6.p;
                    uf2Var5.A = staticLayout6;
                    uf2Var5.B = ao.update(0, (View) wf2Var, false, uf2Var5.B, staticLayout6);
                    uf2Var5.C = uf2Var6.b;
                    uf2Var5.D = uf2Var6.c;
                }
                arrayList5.add(uf2Var5);
                arrayList8.add(uf2Var5);
                int v = de9.v(26.66f, uf2Var5.c, i39);
                int lineCount2 = uf2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? uf2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && uf2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - an.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i41 = 0;
                    while (i41 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i41);
                        int i42 = v;
                        int i43 = size6;
                        if (Arrays.equals(uf2Var5.s.option, pollAnswerVoters.option)) {
                            gy8 gy8Var2 = uf2Var5.x;
                            if (gy8Var2 != null) {
                                boolean z31 = !wf2Var.p6 && (wf2Var.c5 || wf2Var.e5 || wf2Var.d5 || (this.x && (!this.v || this.w)));
                                gy8Var2.H.a(z31, (uf2Var6 == null || z) ? false : true);
                                gy8 gy8Var3 = uf2Var5.x;
                                int i44 = pollAnswerVoters.voters;
                                if (uf2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                gy8Var3.j(i44, z16);
                                uf2Var5.x.h(pollAnswerVoters.recent_voters, (uf2Var6 == null || z) ? false : true);
                                float e = uf2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) an.M(10.0f)) > e;
                                uf2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i12 = i42;
                                } else {
                                    uf2Var5.c = an.M(22.0f) + uf2Var5.c;
                                    i12 = an.M(22.0f) + i42;
                                }
                                z14 = true;
                            } else {
                                i12 = i42;
                                z14 = false;
                            }
                            uf2Var5.i = pollAnswerVoters.chosen;
                            int i45 = pollAnswerVoters.voters;
                            uf2Var5.j = i45;
                            uf2Var5.l = pollAnswerVoters.correct;
                            if ((wf2Var.c5 || wf2Var.d5 || wf2Var.e5 || (this.x && (!this.v || this.w))) && (i13 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = x0h.a(i45 / i13, f3, f4) * 100.0f;
                                i14 = (int) a;
                                uf2Var5.d = i14;
                                uf2Var5.e = a - i14;
                            } else {
                                f3 = f5;
                                uf2Var5.d = 0;
                                uf2Var5.e = f3;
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
                                uf2Var5.x.H.a(false, (uf2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i46 = 0;
                                while (i46 < size7) {
                                    arrayList4 = arrayList3;
                                    uf2 uf2Var7 = (uf2) arrayList4.get(i46);
                                    if (Arrays.equals(uf2Var5.s.option, uf2Var7.s.option)) {
                                        uf2Var5.f = uf2Var7.d;
                                        uf2Var5.h = uf2Var7.g;
                                        uf2Var5.k = uf2Var7.i;
                                        break;
                                    }
                                    i46++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = uf2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i11 = i33;
                                        wf2Var.j5 = i11;
                                        wf2Var.f5 = true;
                                        wf2Var.g5 = true;
                                        bArr3 = null;
                                    } else {
                                        i11 = i33;
                                    }
                                    if (wf2Var.c5 || this.w || !this.v) {
                                        contains = wf2Var.W5.x1.contains(uf2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = wf2Var.n7;
                                        if (contains) {
                                            checkBoxBaseArr[i11].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i11].g(false, false);
                                        }
                                    } else {
                                        wf2Var.n7[i11].g(uf2Var5.i, false);
                                    }
                                    wf2Var.n7[i11].e = 0.85f;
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
                            if (wf2Var.c5) {
                            }
                            contains = wf2Var.W5.x1.contains(uf2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = wf2Var.n7;
                            if (contains) {
                            }
                            wf2Var.n7[i11].e = 0.85f;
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
                if (wf2Var.c5) {
                }
                contains = wf2Var.W5.x1.contains(uf2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = wf2Var.n7;
                if (contains) {
                }
                wf2Var.n7[i11].e = 0.85f;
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
            pf2 pf2Var = wf2Var.rb;
            if (pf2Var == null || !pf2Var.a0() || !tL_messageMediaPoll3.poll.open_answers || wf2Var.d5 || vh7Var2.r1 || vh7Var2.v3() || tL_messageMediaPoll3.poll.answers.size() >= kq7.w1(i47).r4.Y.f()) {
                height = i48;
            } else {
                if (this.l == null) {
                    sx8 sx8Var = new sx8(wf2Var.getContext(), wf2Var.pc);
                    this.l = sx8Var;
                    sx8Var.setCallback(wf2Var);
                    sx8Var.a.setCallback(wf2Var);
                }
                this.s = true;
                pf2 pf2Var2 = wf2Var.rb;
                int Q = pf2Var2 != null ? pf2Var2.Q(wf2Var) : 0;
                boolean z33 = Q > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(an.M(44.33f), Q);
                wf2Var.T1 = max;
                height = i48 + max;
            }
            int size8 = arrayList16.size();
            int i49 = 0;
            while (i49 < size8) {
                Object obj9 = arrayList16.get(i49);
                i49++;
                uf2 uf2Var8 = (uf2) obj9;
                uf2Var8.b();
                uf2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i27;
        } else {
            Object obj10 = ao.class;
            Object obj11 = m24.class;
            km9Var = km9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (r1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) r1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i50 = height;
                int i51 = 0;
                int i52 = 0;
                while (i51 < size9) {
                    q9c q9cVar = tL_messageMediaToDo3.todo.list.get(i51);
                    int i53 = i52;
                    CharSequence n2 = p24.n(new SpannableStringBuilder(q9cVar.title.text), ord.I2.getFontMetricsInt(), false, null, 0, 1.0f, i53);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = q9cVar.title.entities;
                    if (arrayList18 != null) {
                        Spannable P52 = vh7.P5(n2, arrayList18, ord.J2.getFontMetricsInt(), true, 1.2f, i53);
                        vh7.a(P52, q9cVar.title.entities, wf2Var.W5.a4());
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
                        i6 = ((ao[]) spannable2.getSpans(0, charSequence2.length(), obj)).length + ((m24[]) spannable2.getSpans(0, charSequence2.length(), obj2)).length;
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
                            uf2Var = (uf2) arrayList17.get(i54);
                            q9c q9cVar2 = uf2Var.t;
                            if (q9cVar2 == q9cVar || (q9cVar2 != null && q9cVar2.id == q9cVar.id)) {
                                break;
                            }
                        }
                    }
                    uf2Var = null;
                    Boolean E = wpa.B(i18).E(vh7Var2, q9cVar);
                    uf2 uf2Var9 = new uf2(wf2Var);
                    uf2Var9.q = uf2Var != null ? uf2Var.q : null;
                    if (uf2Var != null) {
                        uf2Var9.v = uf2Var.v;
                        W = uf2Var.w;
                        uf2Var9.w = W;
                        bool = E;
                    } else {
                        int f23 = wf2Var.f2(ord.c6);
                        uf2Var9.v = f23;
                        bool = E;
                        W = ord.W(f23, 0, 0);
                        uf2Var9.w = W;
                    }
                    W.setCallback(wf2Var);
                    if (uf2Var != null) {
                        uf2Var9.y = uf2Var.y;
                        uf2Var9.z = uf2Var.z;
                        uf2Var.y = null;
                        uf2Var.z = null;
                    }
                    if (uf2Var9.y == null) {
                        uf2Var9.y = new je0();
                    }
                    if (uf2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(wf2Var);
                        uf2Var9.z = imageReceiver;
                        imageReceiver.p0(an.M(20.0f));
                    }
                    if (wf2Var.R0) {
                        uf2Var9.a();
                    }
                    uf2Var9.i = false;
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
                            if (todoCompletion2.id == q9cVar.id) {
                                uf2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject f24 = kq7.w1(i18).f2(dm3.n(todoCompletion2.completed_by));
                                uf2Var9.y.k(f24);
                                uf2Var9.z.S(f24, uf2Var9.y);
                                uf2Var9.q = new eod(dm3.l(f24), 12.0f);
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
                        uf2Var9.i = bool.booleanValue();
                    }
                    if (!uf2Var9.i || vh7Var2.q()) {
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
                    uf2Var9.t = q9cVar;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, ord.J2, i2 - an.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    uf2Var9.p = staticLayout7;
                    uf2Var9.r = ao.update(0, (View) wf2Var, false, uf2Var9.r, staticLayout7);
                    uf2Var9.b = an.M(52.0f) + i50;
                    uf2Var9.c = uf2Var9.p.getHeight();
                    uf2Var9.u = false;
                    if (uf2Var != null && uf2Var.u) {
                        StaticLayout staticLayout8 = uf2Var.p;
                        uf2Var9.A = staticLayout8;
                        uf2Var9.B = ao.update(0, (View) wf2Var, false, uf2Var9.B, staticLayout8);
                        uf2Var9.C = uf2Var.b;
                        uf2Var9.D = uf2Var.c;
                    }
                    arrayList5.add(uf2Var9);
                    arrayList8.add(uf2Var9);
                    i50 = de9.v(26.66f, uf2Var9.c, i50);
                    wf2Var.n7[i5].g(uf2Var9.i, !z);
                    wf2Var.n7[i5].e = 1.0f;
                    i51 = i5 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i4;
                }
                int size11 = arrayList17.size();
                int i58 = 0;
                while (i58 < size11) {
                    Object obj12 = arrayList17.get(i58);
                    i58++;
                    uf2 uf2Var10 = (uf2) obj12;
                    ImageReceiver imageReceiver2 = uf2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.J();
                        uf2Var10.z = null;
                    }
                }
                height = i50;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = wf2Var.j7 - an.M(76.0f);
        int size12 = arrayList5.size();
        for (int i59 = 0; i59 < size12; i59++) {
            ((uf2) arrayList5.get(i59)).g = Math.max(an.M(5.0f) / M8, r6.d / 100.0f);
        }
        wf2Var.setMessageObjectInternal(vh7Var2);
        this.b = false;
        if (!wf2Var.p6 || wf2Var.x2) {
            this.b = true;
            M = an.M(13.0f) + height;
        } else {
            M = height - an.M(10.0f);
        }
        int M9 = an.M(73.0f);
        int i60 = wf2Var.tb;
        wf2Var.y0 = M9 + i60 + M;
        if (wf2Var.L) {
            wf2Var.tb = i60 - an.M(1.0f);
        }
        wf2Var.H2 = false;
        if (z9 || z6) {
            int i61 = 0;
            int i62 = 0;
            i7 = 3;
            while (i61 < 3) {
                i62 = Math.max(i62, (int) Math.ceil(ord.G2.measureText(i61 == 0 ? qo6.L0(2131746674) : i61 == 1 ? qo6.L0(2131746720) : qo6.L0(2131747699))));
                i61++;
            }
            int extraTimeX = wf2Var.getExtraTimeX() + wf2Var.V9 + (vh7Var2.a4() ? an.M(20.0f) : 0);
            km9Var.getClass();
            km9Var2 = km9Var;
            if (km9Var2.p && !wf2Var.H2() && extraTimeX >= ((wf2Var.j7 - an.M(76.0f)) - i62) / 2) {
                wf2Var.y0 = an.M(18.0f) + wf2Var.y0;
                wf2Var.H2 = true;
            }
        } else {
            km9Var2 = km9Var;
            i7 = 3;
        }
        km9Var2.getClass();
        if (km9Var2.p) {
            return;
        }
        km9Var2.o(i2, i7);
        wf2Var.y0 = de9.v(12.0f, km9Var2.m, wf2Var.y0);
        int extraTimeX2 = wf2Var.getExtraTimeX() + wf2Var.V9 + (vh7Var2.a4() ? an.M(20.0f) : 0);
        if (wf2Var.H2() || extraTimeX2 < (wf2Var.j7 - an.M(24.0f)) - km9Var2.r) {
            return;
        }
        wf2Var.y0 = an.M(16.0f) + wf2Var.y0;
        km9Var2.k -= an.M(16.0f);
    }

    public final void j(long j) {
        df0 df0Var;
        vh7 vh7Var;
        wf2 wf2Var = this.a;
        ArrayList arrayList = wf2Var.W4;
        if (wf2Var.f5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = wf2Var.n5 + j;
            wf2Var.n5 = f;
            if (f >= 500.0f) {
                wf2Var.n5 = 500.0f;
                f = 500.0f;
            }
            if (wf2Var.m5) {
                wf2Var.k5 = (an.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                wf2Var.k5 = 4.0f - ((1.0f - an.F.getInterpolation(f / 500.0f)) * (wf2Var.l5 ? 360 : e38.s4));
            }
            if (wf2Var.n5 == 500.0f) {
                boolean z = wf2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    wf2Var.k5 = -266.0f;
                }
                wf2Var.m5 = !z;
                if (wf2Var.l5) {
                    wf2Var.l5 = false;
                }
                wf2Var.n5 = 0.0f;
            }
            wf2Var.invalidate();
        }
        if (!wf2Var.x5 || ((vh7Var = wf2Var.W5) != null && vh7Var.L0)) {
            float f2 = wf2Var.y5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                wf2Var.y5 = f3;
                if (f3 < 0.0f) {
                    wf2Var.y5 = 0.0f;
                }
                wf2Var.invalidate();
            }
        } else {
            float f4 = wf2Var.y5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                wf2Var.y5 = f5;
                if (f5 > 1.0f) {
                    wf2Var.y5 = 1.0f;
                }
                wf2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = wf2Var.X4 + j;
            wf2Var.X4 = f6;
            if (f6 >= 300.0f) {
                wf2Var.X4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = an.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                wf2Var.f5 = false;
                if (wf2Var.h5 && wf2Var.i5 && (df0Var = this.I) != null) {
                    df0Var.d(null, false);
                }
                wf2Var.h5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((uf2) arrayList.get(i)).k = false;
                }
            }
            wf2Var.invalidate();
        }
    }
}
