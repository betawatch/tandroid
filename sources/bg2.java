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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bg2 {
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
    public final vf2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public q23 j;
    public wx8 k;
    public sw8 l;
    public ix8 m;
    public ix8 n;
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

    public bg2(vf2 vf2Var) {
        this.a = vf2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new wa((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            tf2 tf2Var = (tf2) arrayList.get(i2);
            int i3 = tf2Var.d;
            if (i3 > 0) {
                tf2Var.d = i3 + 1;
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
        nr9 nr9Var;
        vf2 vf2Var = this.a;
        kj6 kj6Var = vf2Var.A4;
        cg2 cg2Var = vf2Var.Hb;
        if ((this.d instanceof Spannable) && vf2Var.w3 != null && vf2Var.z4 == -1 && !vf2Var.Dc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (vf2Var.B4 == 1 || vf2Var.y4 != null))) {
                int x = (int) motionEvent.getX();
                int T1 = (int) vf2Var.T1(motionEvent);
                float f2 = x;
                float f3 = vf2Var.A5;
                if (f2 >= f3) {
                    float f4 = T1;
                    float f5 = vf2Var.B5;
                    if (f4 >= f5) {
                        fh7 fh7Var = vf2Var.w3;
                        if (f2 <= f3 + fh7Var.c && f4 <= f5 + fh7Var.c(cg2Var)) {
                            int i = (int) (f4 - vf2Var.B5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < vf2Var.w3.f.size() && ((eh7) vf2Var.w3.f.get(i3)).r(vf2Var.w3.f, cg2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                eh7 eh7Var = (eh7) vf2Var.w3.f.get(i2);
                                float f6 = vf2Var.A5;
                                if (eh7Var.n()) {
                                    try {
                                        f = vf2Var.w3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        lk4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - eh7Var.r(vf2Var.w3.f, cg2Var));
                                int lineForVertical = eh7Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = eh7Var.n + eh7Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = eh7Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + eh7Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cbe.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ao.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof abe) || abe.h) && !an.E1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof ao) {
                                                ao aoVar2 = vf2Var.w4;
                                                if (aoVar2 == null || aoVar2 != characterStyle2) {
                                                    vf2Var.v3(1);
                                                    vf2Var.w4 = (ao) characterStyleArr3[0];
                                                    vf2Var.B4 = 1;
                                                }
                                            } else {
                                                oj6 oj6Var = vf2Var.x4;
                                                if (oj6Var == null || oj6Var.i != characterStyle2) {
                                                    kj6Var.l(oj6Var, true);
                                                    float[] fArr = vf2.Ee;
                                                    oj6 oj6Var2 = new oj6(characterStyleArr3[0], vf2Var.pc, f7, r, 0);
                                                    vf2Var.x4 = oj6Var2;
                                                    oj6Var2.d(fqd.u0(vf2Var.W5.a4() ? fqd.xc : fqd.we, vf2Var.pc));
                                                    if (eh7Var.M && (nr9Var = vf2Var.v8) != null) {
                                                        vf2Var.x4.d(fqd.q1(fqd.I.o() ? 0.13f : 0.1f, nr9Var.h()));
                                                    }
                                                    vf2Var.C0 = i2;
                                                    vf2Var.B0 = -1;
                                                    vf2Var.B4 = 1;
                                                    try {
                                                        dj6 b = vf2Var.x4.b();
                                                        int[] d2 = vf2.d2(spannable, vf2Var.x4.i);
                                                        int i6 = d2[0];
                                                        int i7 = eh7Var.n;
                                                        int i8 = i6 - i7;
                                                        d2[0] = i8;
                                                        d2[1] = d2[1] - i7;
                                                        b.d(eh7Var.e, i8, 0.0f);
                                                        eh7Var.e.getSelectionPath(d2[0], d2[1], b);
                                                        if (d2[1] >= eh7Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < vf2Var.w3.f.size()) {
                                                                eh7 eh7Var2 = (eh7) vf2Var.w3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = eh7Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, cbe.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        lk4.g(e, z4);
                                                                        kj6Var.a(vf2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                        vf2Var.Cc = z4;
                                                                        vf2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = eh7Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                oj6 oj6Var3 = vf2Var.x4;
                                                                if (characterStyle3 != oj6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                dj6 b2 = oj6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(eh7Var2.e, i5, eh7Var2.r(vf2Var.w3.f, cg2Var) - eh7Var.r(vf2Var.w3.f, cg2Var));
                                                                    int i12 = (d2[z3 ? 1 : 0] + eh7Var.n) - eh7Var2.n;
                                                                    eh7Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < eh7Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    lk4.g(e, z4);
                                                                    kj6Var.a(vf2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                    vf2Var.Cc = z4;
                                                                    vf2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (d2[i5] <= eh7Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                eh7 eh7Var3 = (eh7) vf2Var.w3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = eh7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, cbe.class);
                                                                } else {
                                                                    int i16 = eh7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                oj6 oj6Var4 = vf2Var.x4;
                                                                if (characterStyle4 != oj6Var4.i) {
                                                                    break;
                                                                }
                                                                dj6 b3 = oj6Var4.b();
                                                                i13 -= eh7Var3.w;
                                                                int i17 = d2[0];
                                                                int i18 = eh7Var.n;
                                                                int i19 = eh7Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (d2[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(eh7Var3.e, i20, i13);
                                                                eh7Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > eh7Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    kj6Var.a(vf2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                    vf2Var.Cc = z4;
                                                    vf2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            vf2Var.Cc = z4;
                                            vf2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof ao) && (aoVar = vf2Var.w4) == characterStyle5) {
                                            if (vf2Var.rb.A1(aoVar)) {
                                                z = true;
                                                try {
                                                    vf2Var.v3(1);
                                                    vf2Var.w4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    lk4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            vf2Var.v3(1);
                                            vf2Var.w4 = null;
                                        } else {
                                            oj6 oj6Var5 = vf2Var.x4;
                                            if (oj6Var5 != null && characterStyle5 == (characterStyle = oj6Var5.i)) {
                                                vf2Var.rb.K(vf2Var, characterStyle, false);
                                                vf2Var.v3(1);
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
                vf2Var.v3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                vf2Var.y4 = null;
                vf2Var.s3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        vf2 vf2Var = this.a;
        hh7 hh7Var = vf2Var.W5;
        if (hh7Var != null) {
            TLRPC.MessageMedia q1 = hh7.q1(hh7Var);
            if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
                byte b = 0;
                if (vf2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), vf2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = vf2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = vf2Var.c5;
                boolean z4 = (z3 || vf2Var.d5 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || vf2Var.d5 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = oo6.M0(2131746741, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = oo6.M0(2131746720, null);
                        b = 83;
                    } else if (!vf2Var.p6 && z6 && ((z3 && (!this.v || this.w)) || (vf2Var.d5 && pollResults.total_voters != 0))) {
                        charSequence = oo6.a0(null, null, 2131746669, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = oo6.a0(null, null, 2131746669, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (hh7Var.M0) {
                    charSequence = an.K2(oo6.M0(2131746675, null), false, -an.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = an.I2(oo6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        wx8 wx8Var = new wx8(vf2Var, vf2Var.pc);
                        this.k = wx8Var;
                        wx8Var.setCallback(vf2Var);
                        wx8Var.a.setCallback(vf2Var);
                        wx8Var.d.setCallback(vf2Var);
                    }
                    vf2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    vf2Var.x2 = true;
                    vf2Var.B2 = b;
                    vf2Var.y0();
                }
                vf2Var.Y(z);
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
        vf2 vf2Var;
        boolean z;
        of2 of2Var;
        int i;
        sw8 sw8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        vf2 vf2Var2 = this.a;
        kj6 kj6Var = vf2Var2.A4;
        int[] iArr2 = vf2Var2.Q2;
        int[] iArr3 = vf2Var2.O2;
        Drawable[] drawableArr = vf2Var2.M2;
        ArrayList arrayList = vf2Var2.W4;
        hh7 hh7Var = vf2Var2.W5;
        int i6 = 0;
        if (hh7Var.T == 0 && (((!vf2Var2.f5 && !vf2Var2.h5) || hh7Var.O4()) && !arrayList.isEmpty())) {
            hh7 hh7Var2 = vf2Var2.W5;
            if (hh7Var2.D == 17 && hh7Var2.B4()) {
                int x = (int) motionEvent.getX();
                int T1 = (int) vf2Var2.T1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((vf2Var2.o5 == -1 && !vf2Var2.w5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, T1);
                        return false;
                    }
                    if (vf2Var2.z5 != -1) {
                        vf2Var2.playSoundEffect(0);
                        if (vf2Var2.W5 != null && (of2Var = vf2Var2.rb) != null && vf2Var2.z5 == 0) {
                            of2Var.m2(vf2Var2);
                        }
                        vf2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    if (vf2Var2.E5) {
                        vf2Var2.playSoundEffect(0);
                        vf2Var2.H0();
                        vf2Var2.E5 = false;
                        h();
                        return false;
                    }
                    if (vf2Var2.w5) {
                        vf2Var2.playSoundEffect(0);
                        vf2Var2.H0();
                        vf2Var2.w5 = false;
                        vf2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    oj6 oj6Var = vf2Var2.x4;
                    if (oj6Var != null) {
                        CharacterStyle characterStyle = oj6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            vf2Var2.rb.K(vf2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(vf2Var2);
                        }
                        vf2Var2.v3(4);
                        return false;
                    }
                    if (vf2Var2.o5 == -1) {
                        return false;
                    }
                    vf2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        tf2 tf2Var = (tf2) arrayList.get(vf2Var2.o5);
                        ImageReceiver imageReceiver = tf2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = tf2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = tf2Var.s.unshuffled_index;
                        of2 of2Var2 = vf2Var2.rb;
                        if (of2Var2 != null) {
                            of2Var2.q(vf2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (vf2Var2.W5.r1) {
                        Toast.makeText(vf2Var2.getContext(), oo6.M0(vf2Var2.W5.O4() ? 2131748132 : 2131748130, null), 1).show();
                    } else {
                        tf2 tf2Var2 = (tf2) arrayList.get(vf2Var2.o5);
                        TLRPC.PollAnswer pollAnswer2 = tf2Var2.s;
                        if (vf2Var2.c5 || vf2Var2.d5) {
                            new ArrayList().add(pollAnswer2);
                            vf2Var2.rb.q0(vf2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                vf2Var = vf2Var2;
                                vf2Var2.rb.a1(vf2Var, arrayList2, tf2Var2.j, an.M(50.0f) + tf2Var2.a, vf2Var2.tb + tf2Var2.b);
                            } else {
                                TLRPC.Poll poll = vf2Var2.p5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = vf2Var2.o5;
                                    vf2Var2.j5 = i8;
                                    vf2Var2.f5 = true;
                                    vf2Var2.n5 = 0.0f;
                                    vf2Var2.l5 = true;
                                    vf2Var2.k5 = 360.0f;
                                    vf2Var2.m5 = false;
                                    if (tf2Var2.t != null) {
                                        vf2Var2.g4(i8, true);
                                    } else {
                                        vf2Var2.g5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        vf2Var = vf2Var2;
                                        vf2Var2.rb.a1(vf2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = vf2Var2.W5.x1.contains(pollAnswer2);
                                    hh7 hh7Var3 = vf2Var2.W5;
                                    if (contains) {
                                        hh7Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        vf2Var2.n7[vf2Var2.o5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        hh7Var3.x1.add(pollAnswer2);
                                        vf2Var2.n7[vf2Var2.o5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            vf2Var2 = vf2Var;
                        }
                    }
                    vf2Var2.o5 = -1;
                    vf2Var2.invalidate();
                    return false;
                }
                vf2Var2.o5 = -1;
                vf2Var2.w5 = false;
                vf2Var2.z5 = -1;
                vf2Var2.E5 = false;
                vf2Var2.v3(4);
                int i9 = vf2Var2.C5;
                if (i9 != -1 && vf2Var2.D5 != -1 && Math.abs(x - i9) < an.M(20.0f) && Math.abs(T1 - vf2Var2.D5) < an.M(20.0f)) {
                    vf2Var2.E5 = true;
                    h();
                    vf2Var2.invalidate();
                    return true;
                }
                if (vf2Var2.x5 && (i4 = vf2Var2.u5) != -1 && x >= i4 && x <= an.M(40.0f) + i4 && T1 >= (i5 = vf2Var2.v5) && T1 <= an.M(40.0f) + i5) {
                    vf2Var2.w5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(vf2Var2.u5 - an.M(8.0f), vf2Var2.v5 - an.M(8.0f), an.M(32.0f) + vf2Var2.u5, an.M(32.0f) + vf2Var2.v5);
                        drawableArr[0].setHotspot(x, T1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    vf2Var2.invalidate();
                    return true;
                }
                if (vf2Var2.W5.M0) {
                    h();
                    vf2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    tf2 tf2Var3 = (tf2) arrayList.get(i10);
                    int M = (tf2Var3.b + vf2Var2.tb) - an.M(13.0f);
                    StaticLayout staticLayout = tf2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = tf2Var3.m;
                        if (f >= f2) {
                            float f3 = T1;
                            float f4 = tf2Var3.n;
                            if (f3 >= f4 && !vf2Var2.W5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = T1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= tf2Var3.p.getHeight()) {
                                    int lineForVertical = tf2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = tf2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = tf2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + tf2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) tf2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof abe) || abe.h) && !an.E1())) {
                                            oj6 oj6Var2 = vf2Var2.x4;
                                            if (oj6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    lk4.g(e, z2);
                                                    i3 = tf2Var3.a;
                                                    if (x >= i3) {
                                                        if (T1 > an.M(26.0f) + M + tf2Var3.c) {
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
                                                    lk4.g(e, z2);
                                                    i3 = tf2Var3.a;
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
                                            kj6Var.l(oj6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            bqd bqdVar = vf2Var2.pc;
                                            float[] fArr = vf2.Ee;
                                            oj6 oj6Var3 = new oj6(clickableSpan, bqdVar, f, f3, 0);
                                            vf2Var2.x4 = oj6Var3;
                                            oj6Var3.d(fqd.u0(vf2Var2.W5.a4() ? fqd.xc : fqd.we, vf2Var2.pc));
                                            vf2Var2.B0 = i10;
                                            vf2Var2.B4 = 4;
                                            vf2Var2.q();
                                            try {
                                                dj6 b = vf2Var2.x4.b();
                                                int[] d2 = vf2.d2(spannable, vf2Var2.x4.i);
                                                b.d(tf2Var3.p, d2[i], 0.0f);
                                                tf2Var3.p.getSelectionPath(d2[i], d2[1], b);
                                            } catch (Exception e4) {
                                                lk4.g(e4, true);
                                            }
                                            kj6Var.a(vf2Var2.x4, 4);
                                            try {
                                                vf2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                lk4.g(e, z2);
                                                i3 = tf2Var3.a;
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
                    i3 = tf2Var3.a;
                    if (x >= i3 && x <= (i3 + vf2Var2.j7) - an.M(31.0f) && T1 >= M) {
                        if (T1 > an.M(26.0f) + M + tf2Var3.c) {
                            vf2Var2.o5 = i10;
                            gx8 gx8Var = tf2Var3.x;
                            boolean z5 = (gx8Var == null || !gx8Var.h || x <= (tf2Var3.a + vf2Var2.j7) - an.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                tf2Var3.w.setHotspot(x, T1);
                                tf2Var3.w.setState(iArr2);
                                vf2Var2.invalidate();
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
                if (!z4 && this.s && (sw8Var = this.l) != null) {
                    f3a f3aVar = sw8Var.a;
                    if (sw8Var.getBounds().contains(x, T1)) {
                        f3aVar.setHotspot(x, T1);
                        f3aVar.setState(sw8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    vf2Var2.z5 = i2;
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
        ix8 ix8Var;
        ix8 ix8Var2;
        vf2 vf2Var = this.a;
        hh7 hh7Var = vf2Var.W5;
        if (hh7Var != null && hh7Var.D == 17 && !hh7Var.z4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int T1 = (int) vf2Var.T1(motionEvent);
            ix8 ix8Var3 = this.m;
            if (ix8Var3 != null) {
                if (ix8Var3.b0 && ix8Var3.a.f && ix8Var3.O.e(x - ix8Var3.P, T1 - ix8Var3.Q, action)) {
                    if (action == 0) {
                        vf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    vf2Var.j1 = true;
                    vf2Var.invalidate();
                    return true;
                }
                ix8 ix8Var4 = this.m;
                if ((ix8Var4.b0 || ix8Var4.a0) && ix8Var4.h(x, T1, action)) {
                    vf2Var.j1 = true;
                    vf2Var.invalidate();
                    return true;
                }
            }
            if (vf2Var.W5.L0 && (ix8Var2 = this.n) != null) {
                if (ix8Var2.b0 && ix8Var2.a.f && ix8Var2.O.e(x - ix8Var2.P, T1 - ix8Var2.Q, action)) {
                    if (action == 0) {
                        vf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    vf2Var.j1 = true;
                    vf2Var.invalidate();
                    return true;
                }
                ix8 ix8Var5 = this.n;
                if ((ix8Var5.b0 || ix8Var5.a0) && ix8Var5.h(x, T1, action)) {
                    vf2Var.j1 = true;
                    vf2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                ix8 ix8Var6 = this.m;
                if (ix8Var6 != null && ix8Var6.W && ix8Var6.getBounds().contains(x, T1)) {
                    this.G = (byte) -2;
                    vf2Var.invalidate();
                    return true;
                }
                if (vf2Var.W5.L0 && (ix8Var = this.n) != null && ix8Var.W && ix8Var.getBounds().contains(x, T1)) {
                    this.G = (byte) -3;
                    vf2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                vf2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    ix8 ix8Var7 = this.m;
                    ImageReceiver imageReceiver = ix8Var7.b;
                    TLRPC.MessageMedia messageMedia = ix8Var7.X;
                    of2 of2Var = vf2Var.rb;
                    if (of2Var != null) {
                        of2Var.q(vf2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    ix8 ix8Var8 = this.n;
                    ImageReceiver imageReceiver2 = ix8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = ix8Var8.X;
                    of2 of2Var2 = vf2Var.rb;
                    if (of2Var2 != null) {
                        of2Var2.q(vf2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                vf2Var.invalidate();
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
        vf2 vf2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = vf2Var.n7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = vf2Var.n7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new df0(vf2Var.g6, vf2Var, an.M(16.0f), an.M(7.0f), an.O(1.0f));
                return;
            }
            return;
        }
        vf2Var.n7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = vf2Var.n7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, vf2Var.pc, vf2Var);
            vf2Var.n7[i3].k(false);
            vf2Var.n7[i3].j(true);
            vf2Var.n7[i3].d(9);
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
        vf2 vf2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f7;
        cg2 cg2Var;
        ArrayList arrayList;
        int[] iArr;
        int i7;
        ix8 ix8Var;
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
        bi9 bi9Var;
        hg7 hg7Var;
        wx8 wx8Var;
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
        gx8 gx8Var;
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
        vf2 vf2Var2 = this.a;
        ArrayList arrayList4 = vf2Var2.W4;
        int[] iArr2 = vf2Var2.O2;
        Drawable[] drawableArr2 = vf2Var2.M2;
        RectF rectF3 = vf2Var2.i4;
        cg2 cg2Var2 = vf2Var2.Hb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (vf2Var2.W5.a4()) {
            f2 = vf2Var2.f2(fqd.Qc);
            f22 = vf2Var2.f2(vf2Var2.K2() ? fqd.Yb : fqd.dc);
            f23 = vf2Var2.f2(fqd.Sc);
        } else {
            f2 = vf2Var2.f2(fqd.Pc);
            f22 = vf2Var2.f2(vf2Var2.K2() ? fqd.Zd : fqd.Yd);
            f23 = vf2Var2.f2(fqd.Rc);
        }
        fqd.I2.setColor(f2);
        TextPaint textPaint = fqd.J2;
        textPaint.linkColor = f23;
        textPaint.setColor(f2);
        fqd.G2.setColor(f2);
        fqd.N2.setColor(f22);
        fqd.z2.setColor(f22);
        fqd.C2.setColor(f22);
        canvas4.save();
        int i41 = vf2Var2.W5.L0 ? this.g : 0;
        if (cg2Var2.k3) {
            float f21 = i41;
            f = an.V1(cg2Var2.j3 ? this.g : 0.0f, f21, cg2Var2.N1);
            float f24 = f - f21;
            canvas4.translate(0.0f, f24);
            f3 = f24;
        } else {
            f = i41;
            f3 = 0.0f;
        }
        float f25 = f3;
        if (cg2Var2.I2) {
            int i42 = vf2Var2.tb;
            i = f2;
            i2 = f22;
            f4 = 0.0f;
            canvas4.translate(0.0f, an.Y1(cg2Var2.N1, cg2Var2.J2, i42) + (-i42));
        } else {
            i = f2;
            i2 = f22;
            if (cg2Var2.w2) {
                float f26 = vf2Var2.tb;
                float f27 = cg2Var2.N1;
                float z3 = jl4.z(1.0f, f27, cg2Var2.x2, f26 * f27);
                if (vf2Var2.W5.B5()) {
                    z3 -= vf2Var2.tb;
                }
                f4 = 0.0f;
                canvas4.translate(0.0f, z3);
            } else {
                f4 = 0.0f;
            }
        }
        if (cg2Var2.x0) {
            canvas4.translate(f4, cg2Var2.k0);
        }
        if (!vf2Var2.W5.a4()) {
            if (vf2Var2.g7) {
                M2 = an.M(91.0f);
            } else if (vf2Var2.o3()) {
                M2 = an.M(68.0f);
            } else {
                M = an.M(20.0f);
                compactAvatarColumnWidth = vf2Var2.getCompactAvatarColumnWidth();
            }
            f5 = M2;
            z = cg2Var2.x0;
            if (z) {
                f5 += cg2Var2.h0;
            }
            f6 = f5;
            float f28 = vf2Var2.j7;
            if (z) {
                f28 += cg2Var2.i0 - cg2Var2.h0;
            }
            float f29 = f28;
            int M4 = (int) (f6 - an.M(9.0f));
            float f30 = f6 + f29;
            int M5 = (int) (f30 - an.M(22.0f));
            if (f <= an.M(8.0f)) {
                if (vf2Var2.v8 == null) {
                    vf2Var2.v8 = new nr9(vf2Var2);
                }
                RectF rectF4 = an.P;
                rectF4.set(0.0f, an.M(5.0f), f29 - an.M(33.0f), f - an.M(3.0f));
                rectF4.offset(f6 + an.M(1.0f), ((((an.M(10.0f) + vf2Var2.tb) + this.q) + vf2Var2.A3) + i41) - f);
                vf2Var2.v8.a(vf2Var2.W5, vf2Var2.Ia, vf2Var2.Ja, vf2Var2.pc, 3);
                int i43 = f23;
                i5 = i41;
                int i44 = i2;
                iArr = iArr2;
                drawableArr = drawableArr2;
                i4 = M5;
                j = j4;
                int i45 = i;
                vf2Var2.v8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
                canvas4 = canvas;
                vf2Var2.v8.f(canvas4, rectF4, 1.0f);
                if (vf2Var2.w3 != null) {
                    int color = fqd.U2.getColor();
                    fqd.U2.setColor(i45);
                    canvas4.save();
                    canvas4.clipRect(rectF4);
                    ix8 ix8Var2 = this.n;
                    if (ix8Var2 != null && ix8Var2.W) {
                        int M6 = an.M(10.0f) + ((int) rectF4.left);
                        int M7 = (((int) (rectF4.top + (this.g - an.M(8.0f)))) - this.f) - an.M(8.0f);
                        this.n.setBounds(M6, M7, this.e + M6, this.f + M7);
                        this.n.b(vf2Var2.W5.Z3());
                        ix8 ix8Var3 = this.n;
                        vf2Var2.f2(vf2Var2.W5.Z3() ? fqd.yc : fqd.Te);
                        vmd vmdVar = ix8Var3.r;
                        if (vmdVar != null) {
                            vmdVar.m(i45);
                        }
                        vmd vmdVar2 = ix8Var3.s;
                        if (vmdVar2 != null) {
                            vmdVar2.m(i44);
                        }
                        this.n.draw(canvas4);
                    }
                    if (this.c != null) {
                        int color2 = fqd.S2.getColor();
                        fqd.S2.setColor(vf2Var2.v8.h());
                        canvas4.save();
                        canvas4.translate(rectF4.left + an.M(10.0f), rectF4.top + an.M(6.0f));
                        this.c.draw(canvas4);
                        canvas4.restore();
                        fqd.S2.setColor(color2);
                        if (this.h != null) {
                            if (this.i != vf2Var2.v8.h()) {
                                this.i = vf2Var2.v8.h();
                                this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                            }
                            vf2Var2.C5 = ((int) rectF4.right) - an.M(16.33f);
                            vf2Var2.D5 = an.M(16.33f) + ((int) rectF4.top);
                            canvas4.save();
                            canvas4.scale(0.85f, 0.85f, vf2Var2.C5, vf2Var2.D5);
                            int z4 = wr1.z(2, vf2Var2.C5, this.h);
                            int y = wr1.y(2, vf2Var2.D5, this.h);
                            Drawable drawable = this.h;
                            drawable.setBounds(z4, y, drawable.getIntrinsicWidth() + z4, this.h.getIntrinsicHeight() + y);
                            this.h.draw(canvas4);
                            canvas4.restore();
                        }
                    }
                    fqd.V2.setColor(fqd.U2.getColor());
                    fqd.V2.linkColor = i43;
                    float M8 = rectF4.left + an.M(10.0f);
                    vf2Var2.A5 = M8;
                    float M9 = rectF4.top + an.M(25.0f);
                    vf2Var2.B5 = M9;
                    fh7 fh7Var = vf2Var2.w3;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    cg2Var = cg2Var2;
                    i = i45;
                    f7 = 1.0f;
                    arrayList = arrayList4;
                    vf2Var2.h1(M8, M9, canvas, fh7Var.f, fh7Var.e, true, 1.0f, true, false, false, true);
                    float M10 = rectF4.left + an.M(10.0f);
                    float M11 = rectF4.top + an.M(25.0f);
                    fh7 fh7Var2 = vf2Var2.w3;
                    vf2Var2.J0(M10, M11, canvas, fh7Var2.f, vf2Var2.db, true, 1.0f, fh7Var2.e, true);
                    vf2Var = vf2Var2;
                    canvas4 = canvas;
                    canvas4.restore();
                    fqd.U2.setColor(color);
                } else {
                    f7 = 1.0f;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    cg2Var = cg2Var2;
                    i = i45;
                    arrayList = arrayList4;
                    vf2Var = vf2Var2;
                }
            } else {
                i3 = M4;
                i4 = M5;
                j = j4;
                i5 = i41;
                vf2Var = vf2Var2;
                drawableArr = drawableArr2;
                rectF = rectF3;
                i6 = i2;
                f7 = 1.0f;
                cg2Var = cg2Var2;
                arrayList = arrayList4;
                iArr = iArr2;
            }
            if (vf2Var.r2 == null) {
                canvas4.save();
                canvas4.translate(f6 + vf2Var.getExtraTextX(), an.M(15.0f) + vf2Var.tb + this.q + vf2Var.A3 + i5);
                int alpha = fqd.I2.getAlpha();
                if (cg2Var.n3 != null) {
                    fqd.I2.setAlpha((int) (cg2Var.N1 * alpha));
                }
                vf2Var.r2.draw(canvas4);
                StaticLayout staticLayout2 = vf2Var.r2;
                ao.drawAnimatedEmojis(canvas4, staticLayout2, vf2Var.cb, 0.0f, null, 0.0f, 0.0f, 0.0f, cg2Var.n3 != null ? cg2Var.N1 : f7, vf2Var.P1(1, staticLayout2.getPaint().getColor()));
                if (cg2Var.n3 != null) {
                    fqd.I2.setAlpha(alpha);
                }
                int height = vf2Var.r2.getHeight();
                if (cg2Var.n3 != null) {
                    fqd.I2.setAlpha((int) ((f7 - cg2Var.N1) * alpha));
                    cg2Var.n3.draw(canvas4);
                    fqd.I2.setAlpha(alpha);
                    StaticLayout staticLayout3 = cg2Var.n3;
                    ao.drawAnimatedEmojis(canvas4, staticLayout3, cg2Var.o3, 0.0f, null, 0.0f, 0.0f, 0.0f, f7 - cg2Var.N1, vf2Var.P1(1, staticLayout3.getPaint().getColor()));
                    i7 = an.Y1(cg2Var.N1, cg2Var.n3.getHeight(), height);
                } else {
                    i7 = height;
                }
                canvas4.restore();
            } else {
                i7 = 0;
            }
            ix8Var = this.m;
            if (ix8Var == null && ix8Var.W) {
                int M12 = (an.M(vf2Var.tb > 0 ? 11.0f : 5.0f) + vf2Var.tb) - ((int) f25);
                f8 = f6;
                int M13 = an.M(2.0f) + (((int) f8) - an.M(9.0f));
                this.m.setBounds(M13, M12, this.o + M13, this.p + M12);
                this.m.b(vf2Var.W5.Z3());
                ix8 ix8Var4 = this.m;
                vf2Var.f2(vf2Var.W5.Z3() ? fqd.yc : fqd.Te);
                vmd vmdVar3 = ix8Var4.r;
                i9 = i;
                if (vmdVar3 != null) {
                    vmdVar3.m(i9);
                }
                vmd vmdVar4 = ix8Var4.s;
                i8 = i6;
                if (vmdVar4 != null) {
                    vmdVar4.m(i8);
                }
                this.m.draw(canvas4);
            } else {
                i8 = i6;
                i9 = i;
                f8 = f6;
            }
            int M14 = an.M(20.0f) + i7 + vf2Var.tb + this.q + vf2Var.A3 + i5;
            if (vf2Var.k3 == null) {
                canvas4.save();
                canvas4.translate(vf2Var.m3 + f8 + vf2Var.getExtraTextX(), M14);
                vf2Var.k3.draw(canvas4);
                canvas4.restore();
                TLRPC.MessageMedia r1 = hh7.r1(vf2Var.W5.k);
                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
                    if (!tL_messageMediaPoll.poll.quiz || (!(vf2Var.c5 || vf2Var.d5 || vf2Var.e5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                        f9 = 2.0f;
                        f10 = 0.3f;
                        i10 = 2;
                        vf2Var.u5 = -1;
                    } else {
                        Drawable g2 = vf2Var.g2(vf2Var.W5.a4() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                        if (vf2Var.f5) {
                            g2.setAlpha((int) (this.r * 255.0f));
                        } else {
                            g2.setAlpha(q28.d4);
                        }
                        vf2Var.u5 = (int) (((f30 - an.M(23.0f)) - g2.getIntrinsicWidth()) - an.M(8.0f));
                        vf2Var.v5 = M14 - an.M(6.0f);
                        int w = wr1.w(2, vf2Var.u5, g2);
                        f10 = 0.3f;
                        int j5 = wr1.j(2, vf2Var.v5, g2);
                        i10 = 2;
                        if (vf2Var.x5) {
                            float f31 = vf2Var.y5;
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
                        f20 = vf2Var.y5;
                        int intrinsicWidth2 = ((int) (g2.getIntrinsicWidth() * f20)) / 2;
                        int intrinsicHeight2 = ((int) (g2.getIntrinsicHeight() * f20)) / 2;
                        g2.setBounds(w - intrinsicWidth2, j5 - intrinsicHeight2, w + intrinsicWidth2, j5 + intrinsicHeight2);
                        g2.draw(canvas4);
                    }
                } else {
                    f9 = 2.0f;
                    f10 = 0.3f;
                    i10 = 2;
                    vf2Var.u5 = -1;
                }
                if (this.I == null || vf2Var.p6) {
                    r12 = 0;
                } else {
                    r12 = 0;
                    int ceil = (int) Math.ceil(vf2Var.k3.getLineLeft(0));
                    int i46 = vf2Var.m3;
                    if (i46 == 0 && ceil == 0) {
                        f19 = ((int) Math.ceil(vf2Var.k3.getLineWidth(0))) + f8 + an.M(7.0f) + vf2Var.getExtraTextX();
                    } else {
                        if (i46 != 0) {
                            M3 = (i46 + f8) - an.M(23.0f);
                            extraTextX = vf2Var.getExtraTextX();
                        } else {
                            M3 = (ceil + f8) - an.M(23.0f);
                            extraTextX = vf2Var.getExtraTextX();
                        }
                        f19 = M3 - extraTextX;
                    }
                    if (vf2Var.i5 && this.C) {
                        df0 df0Var = this.I;
                        boolean z5 = vf2Var.h5;
                        float f32 = this.r;
                        if (z5) {
                            f32 = (f7 - f32) / f10;
                        }
                        df0Var.setAlpha((int) (lzg.a(f32, 0.0f, f7) * 255.0f));
                    } else {
                        this.I.setAlpha(q28.d4);
                    }
                    this.I.setBounds((int) f19, M14 - an.M(1.0f), (int) (this.I.c.d.f.a + f19), an.M(16.0f) + (M14 - an.M(1.0f)));
                    df0 df0Var2 = this.I;
                    Paint paint = vf2Var.T6.c;
                    df0Var2.c(canvas4);
                }
            } else {
                f9 = 2.0f;
                r12 = 0;
                f10 = 0.3f;
                i10 = 2;
            }
            if (((!vf2Var.d5 || vf2Var.c5 || vf2Var.e5) && !vf2Var.f5) || (poll2 = vf2Var.p5) == null || !poll2.quiz || poll2.close_period == 0 || !vf2Var.p6) {
                i11 = i9;
                i12 = i8;
                f11 = 13.0f;
                i13 = -1;
                j2 = j;
            } else {
                i12 = i8;
                long max2 = Math.max(0L, (vf2Var.p5.close_date * 1000) - ConnectionsManager.getInstance(vf2Var.g6).getCurrentTimeMillis());
                i11 = i9;
                if (this.z != null) {
                    f18 = 1000.0f;
                } else {
                    f18 = 1000.0f;
                }
                this.z = an.i0((int) Math.ceil(max2 / f18), r12);
                this.A = (int) Math.ceil(fqd.N2.measureText(r6));
                this.y = max2;
                if (max2 <= 0 && !vf2Var.d5) {
                    if (vf2Var.W5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                        vf2Var.W5.w0 = 0L;
                    }
                    vf2Var.rb.d2();
                }
                int M15 = (vf2Var.T6.getBounds().right - this.A) - an.M(vf2Var.W5.a4() ? 40.0f : 34.0f);
                if (max2 <= 5000) {
                    fqd.N2.setColor(vf2Var.f2(vf2Var.W5.a4() ? fqd.ba : fqd.aa));
                }
                if (this.B) {
                    fqd.N2.setAlpha((int) ((1.0f - this.r) * 255.0f));
                }
                float f33 = f18;
                canvas4.drawText(this.z, M15, an.M(11.0f) + M14, fqd.N2);
                fqd.X1.setColor(fqd.N2.getColor());
                int v = dd9.v(13.0f, this.A, M15);
                int M16 = an.M(5.1f);
                int M17 = an.M(6.0f) + M14;
                if (max2 <= 60000) {
                    f11 = 13.0f;
                    RectF rectF5 = rectF;
                    rectF5.set(v - M16, M17 - M16, v + M16, M16 + M17);
                    float min = (max2 / (Math.min(60, vf2Var.p5.close_period) * f33)) * (-360.0f);
                    i13 = -1;
                    canvas4.drawArc(rectF5, -90.0f, min, false, fqd.X1);
                    vf2Var.s5.a(min, vf2Var.f5 ? 1.0f - this.r : 1.0f, canvas, fqd.X1, rectF5);
                    canvas4 = canvas;
                    rectF = rectF5;
                } else {
                    f11 = 13.0f;
                    i13 = -1;
                    canvas4.drawCircle(v, M17, M16, fqd.X1);
                }
                if (max2 > 60000 || this.H != 0.0f) {
                    fqd.X1.setAlpha((int) (this.H * 255.0f));
                    float f34 = v;
                    canvas4.drawLine(f34 - (an.M(2.1f) * this.H), M17 - an.M(7.5f), (an.M(2.1f) * this.H) + f34, M17 - an.M(7.5f), fqd.X1);
                    float f35 = M17;
                    canvas4 = canvas;
                    canvas4.drawLine(f34, f35 - (an.M(3.0f) * this.H), f34, f35, fqd.X1);
                    if (max2 <= 60000) {
                        j2 = j;
                        float f36 = this.H - (j2 / 180.0f);
                        this.H = f36;
                        if (f36 < 0.0f) {
                            this.H = 0.0f;
                        }
                        vf2Var.invalidate();
                    }
                }
                j2 = j;
                vf2Var.invalidate();
            }
            if (drawableArr[r12] != null && ((i40 = iArr[r12]) == 1 || i40 == 3)) {
                if (i40 == 3) {
                    canvas4.save();
                    float f37 = vf2Var.y5;
                    canvas4.scale(f37, f37, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
                }
                drawableArr[r12].draw(canvas4);
                if (iArr[r12] == 3) {
                    canvas4.restore();
                }
            }
            O4 = vf2Var.W5.O4();
            TLRPC.Poll poll3 = vf2Var.p5;
            boolean z6 = (poll3 == null && poll3.multiple_choice) ? true : r12;
            boolean z7 = (O4 || !vf2Var.W5.q()) ? r12 : true;
            boolean z8 = (vf2Var.c5 || this.w || !this.v) ? r12 : true;
            if (this.C || z8) {
                f12 = 255.0f;
            } else {
                boolean z9 = vf2Var.h5;
                float f38 = this.r;
                if (z9) {
                    f38 = 1.0f - f38;
                }
                f12 = Math.min(f38 / f10, 1.0f) * 255.0f;
            }
            i14 = (int) f12;
            max = Math.max(vf2Var.Y4, (int) r12);
            while (true) {
                i15 = vf2Var.Z4;
                if (i15 == i13) {
                    i15 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                if (max <= Math.min(i15, arrayList.size() - 1)) {
                    break;
                }
                ArrayList arrayList5 = arrayList;
                tf2 tf2Var = (tf2) arrayList5.get(max);
                tf2Var.a = (int) f8;
                int i47 = tf2Var.b;
                int i48 = tf2Var.c;
                if (tf2Var.A != null) {
                    i47 = an.Y1(cg2Var.N1, tf2Var.C, i47);
                    i48 = an.Y1(cg2Var.N1, tf2Var.D, i48);
                }
                int i49 = i48;
                i8c i8cVar = tf2Var.t;
                if ((i8cVar == null || i8cVar.id != vf2Var.i6) && (((bArr = vf2Var.k6) == null || Arrays.equals(tf2Var.s.option, bArr)) && ((pollAnswer = tf2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, vf2Var.j6)))) {
                    canvas4.save();
                    int i50 = i12;
                    int q1 = fqd.q1(0.12f, i50);
                    if (tf2Var.v != q1) {
                        f3a f3aVar = tf2Var.w;
                        tf2Var.v = q1;
                        i22 = i14;
                        fqd.G1(f3aVar, q1, false);
                    } else {
                        i22 = i14;
                    }
                    long j6 = j2;
                    tf2Var.w.setBounds((int) (f8 - an.M(8.0f)), (vf2Var.tb + i47) - an.M(f11), (int) (f30 - an.M(23.0f)), an.M(f11) + vf2Var.tb + i47 + i49);
                    tf2Var.w.draw(canvas4);
                    canvas4.restore();
                    gx8 gx8Var2 = tf2Var.x;
                    if (gx8Var2 != null) {
                        i23 = i3;
                        i25 = i4;
                        gx8Var2.setBounds(i23, (vf2Var.tb + i47) - an.M(f11), i25, an.M(f11) + vf2Var.tb + i47 + i49);
                        i24 = i11;
                        tf2Var.x.k(i24);
                        gx8 gx8Var3 = tf2Var.x;
                        Paint paint2 = vf2Var.T6.c;
                        gx8Var3.c(canvas4);
                    } else {
                        i23 = i3;
                        i24 = i11;
                        i25 = i4;
                    }
                    canvas4.save();
                    tf2Var.m = an.M(z7 ? 48.0f : 35.0f) + f8;
                    tf2Var.n = vf2Var.tb + i47;
                    canvas4.translate(an.M(z7 ? 48.0f : 35.0f) + f8, i47 + vf2Var.tb);
                    if (cg2Var.x0) {
                        canvas4.translate(0.0f, cg2Var.k0);
                    }
                    int alpha2 = fqd.J2.getAlpha();
                    if (tf2Var.A != null) {
                        i26 = alpha2;
                        fqd.J2.setAlpha((int) (alpha2 * cg2Var.N1));
                    } else {
                        i26 = alpha2;
                    }
                    canvas4.save();
                    if (O4 && z7 && tf2Var.q != null && (checkBoxBase2 = vf2Var.n7[max]) != null) {
                        float progress = checkBoxBase2.getProgress();
                        canvas4.translate(0.0f, (-an.M(7.66f)) * progress);
                        tf2Var.n = ((-an.M(7.66f)) * progress) + tf2Var.n;
                    }
                    if (max == vf2Var.B0 && vf2Var.A4.h(canvas4, 4)) {
                        vf2Var.invalidate();
                    }
                    if (tf2Var.o && (gx8Var = tf2Var.x) != null) {
                        canvas4.translate(-gx8Var.d(an.M(7.0f)), 0.0f);
                    }
                    tf2Var.p.draw(canvas4);
                    StaticLayout staticLayout4 = tf2Var.p;
                    wn wnVar = tf2Var.r;
                    if (tf2Var.A != null) {
                        int i51 = i24;
                        f15 = cg2Var.N1;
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
                    ao.drawAnimatedEmojis(canvas, staticLayout4, wnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f15, vf2Var.P1(1, staticLayout4.getPaint().getColor()));
                    if (tf2Var.A != null) {
                        fqd.J2.setAlpha((int) ((1.0f - cg2Var.N1) * i52));
                        tf2Var.A.draw(canvas);
                        StaticLayout staticLayout5 = tf2Var.A;
                        ao.drawAnimatedEmojis(canvas, staticLayout5, tf2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - cg2Var.N1, vf2Var.P1(1, staticLayout5.getPaint().getColor()));
                        fqd.J2.setAlpha(i52);
                    }
                    canvas.restore();
                    if (O4 && z7 && tf2Var.q != null && (checkBoxBase = vf2Var.n7[i28]) != null) {
                        float progress2 = checkBoxBase.getProgress();
                        if (progress2 > 0.0f) {
                            vmd vmdVar5 = tf2Var.q;
                            vmdVar5.p = f29 - an.M(8.0f);
                            vmdVar5.c(0.0f, (tf2Var.q.h() / f9) + (tf2Var.p.getHeight() - an.M(6.0f)), progress2, i50, canvas);
                            i33 = i50;
                            canvas2 = canvas;
                            fqd.J2.setAlpha(i52);
                            if (!O4 || ((!vf2Var.c5 || (!this.w && this.v)) && !vf2Var.d5 && !vf2Var.e5 && ((!this.x || (this.v && !this.w)) && (!this.C || z8)))) {
                                rectF2 = rectF;
                                i34 = 2;
                            } else {
                                TLRPC.Poll poll4 = vf2Var.p5;
                                if (poll4 == null || !poll4.quiz) {
                                    fqd.Q1.setColor(vf2Var.f2(vf2Var.W5.a4() ? fqd.kc : fqd.ie));
                                } else {
                                    boolean z10 = tf2Var.l;
                                    hh7 hh7Var = vf2Var.W5;
                                    int i53 = z10 ? hh7Var.a4() ? fqd.Z9 : fqd.Y9 : hh7Var.a4() ? fqd.ba : fqd.aa;
                                    if (!vf2Var.T6.l() || fqd.e1(i53)) {
                                        fqd.Q1.setColor(vf2Var.f2(i53));
                                    } else {
                                        fqd.Q1.setColor(vf2Var.f2(vf2Var.W5.a4() ? fqd.kc : fqd.ie));
                                    }
                                }
                                if (this.C && !z8) {
                                    float f39 = i32;
                                    fqd.G2.setAlpha((int) ((fqd.G2.getAlpha() / 255.0f) * f39));
                                    fqd.Q1.setAlpha((int) (f39 * (fqd.Q1.getAlpha() / 255.0f)));
                                }
                                boolean z11 = tf2Var.i || tf2Var.k || ((poll = vf2Var.p5) != null && poll.quiz && tf2Var.l && (vf2Var.c5 || vf2Var.d5 || vf2Var.e5 || (this.x && (!this.v || this.w))));
                                int i54 = tf2Var.f;
                                String format = String.format("%d%%", Integer.valueOf(lzg.b((int) Math.ceil(((tf2Var.d - i54) * this.r) + i54), 0, 100)));
                                float ceil2 = (-an.M(6.5f)) - ((int) Math.ceil(fqd.G2.measureText(format)));
                                float M18 = an.M(14.0f);
                                if (!z11 || (staticLayout = tf2Var.p) == null) {
                                    i38 = 2;
                                } else {
                                    i38 = 2;
                                    if (staticLayout.getLineCount() < 2) {
                                        f17 = vf2Var.a5;
                                        canvas2.drawText(format, ceil2, M18 + f17, fqd.G2);
                                        int M19 = vf2Var.j7 - an.M(76.0f);
                                        float f40 = tf2Var.h;
                                        float f41 = ((tf2Var.g - f40) * this.r) + f40;
                                        if (z8) {
                                            int color3 = fqd.Q1.getColor();
                                            int alpha3 = Color.alpha(color3);
                                            float M20 = M19 - (this.u ? an.M(37.33f) : 0);
                                            i39 = i29;
                                            fqd.Q1.setColor(fr2.p(i39, (alpha3 << 4) / q28.d4));
                                            float f42 = f41 * M20;
                                            i34 = i38;
                                            rectF2 = rectF;
                                            rectF2.set(Math.max(f42 - an.M(f9), 0.0f), an.M(6.0f) + i49, M20, an.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, an.M(f9), an.M(f9), fqd.Q1);
                                            fqd.Q1.setColor(color3);
                                            rectF2.set(0.0f, an.M(6.0f) + i49, f42, an.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, an.M(f9), an.M(f9), fqd.Q1);
                                        } else {
                                            i34 = i38;
                                            rectF2 = rectF;
                                            i39 = i29;
                                        }
                                        if (z11) {
                                            i29 = i39;
                                        } else {
                                            float M21 = rectF2.left - an.M(15.5f);
                                            float centerY = rectF2.centerY() + vf2Var.a5;
                                            float M22 = an.M(7.0f);
                                            float M23 = an.M(z6 ? 4.5f : 7.0f);
                                            float f43 = M21 - M22;
                                            float f44 = centerY - M22;
                                            float f45 = M21 + M22;
                                            float f46 = centerY + M22;
                                            canvas2.saveLayerAlpha(f43, f44, f45, f46, i32);
                                            TLRPC.Poll poll5 = vf2Var.p5;
                                            Drawable drawable2 = (poll5 == null || !poll5.quiz || tf2Var.l) ? fqd.E4[vf2Var.W5.a4() ? 1 : 0] : fqd.F4[vf2Var.W5.a4() ? 1 : 0];
                                            ai0.p(drawable2, M21 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                            drawable2.draw(canvas2);
                                            if (vf2Var.fe == null) {
                                                Paint paint3 = new Paint(1);
                                                vf2Var.fe = paint3;
                                                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                            }
                                            vf2Var.fe.setColor(fqd.Q1.getColor());
                                            i29 = i39;
                                            i32 = i32;
                                            canvas2.drawRoundRect(f43, f44, f45, f46, M23, M23, vf2Var.fe);
                                            canvas.restore();
                                        }
                                    }
                                }
                                f17 = 0.0f;
                                canvas2.drawText(format, ceil2, M18 + f17, fqd.G2);
                                int M192 = vf2Var.j7 - an.M(76.0f);
                                float f402 = tf2Var.h;
                                float f412 = ((tf2Var.g - f402) * this.r) + f402;
                                if (z8) {
                                }
                                if (z11) {
                                }
                            }
                            if (!O4 || (!(vf2Var.c5 || vf2Var.d5 || vf2Var.e5 || (this.x && (!this.v || this.w))) || z8 || this.C)) {
                                if (vf2Var.K2()) {
                                    fqd.Y1.setColor(vf2Var.f2(vf2Var.W5.a4() ? fqd.lc : fqd.je));
                                } else {
                                    fqd.Y1.setColor(vf2Var.f2(vf2Var.W5.a4() ? fqd.mc : fqd.ke));
                                }
                                if (this.C && !z8) {
                                    fqd.Y1.setAlpha((int) ((255 - i32) * (fqd.Y1.getAlpha() / 255.0f)));
                                }
                                canvas4 = canvas;
                                canvas4.drawLine(-an.M(f9), an.M(f11) + i49, f29 - an.M(z7 ? 71.0f : 58.0f), an.M(f11) + i49, fqd.Y1);
                                if (O4) {
                                    if (vf2Var.f5) {
                                        i35 = i28;
                                        if (i35 != vf2Var.j5 || z8) {
                                            rectF = rectF2;
                                            if (this.x || (this.v && !this.w)) {
                                                if (vf2Var.W5.a4()) {
                                                    fqd.V1.setColor(vf2Var.f2(vf2Var.K2() ? fqd.Fb : fqd.Eb));
                                                } else {
                                                    fqd.V1.setColor(vf2Var.f2(vf2Var.K2() ? fqd.md : fqd.ld));
                                                }
                                                if (this.C && !z8) {
                                                    fqd.V1.setAlpha((int) ((255 - i32) * (fqd.V1.getAlpha() / 255.0f)));
                                                }
                                                float f47 = -an.M(z7 ? 35.0f : 22.0f);
                                                float M24 = an.M(9.0f);
                                                float M25 = an.M(z6 ? 8.0f : 8.5f);
                                                if (z6) {
                                                    i28 = i35;
                                                    canvas.drawRoundRect(f47 - M25, M24 - M25, f47 + M25, M25 + M24, an.M(4.0f), an.M(4.0f), fqd.V1);
                                                    canvas3 = canvas;
                                                } else {
                                                    i28 = i35;
                                                    canvas3 = canvas;
                                                    canvas3.drawCircle(f47, M24, M25, fqd.V1);
                                                    if (!z8) {
                                                    }
                                                }
                                                int M26 = an.M(z6 ? 8.0f : 8.5f);
                                                i36 = fqd.e7;
                                                if (vf2Var.W5.a4() && vf2Var.f2(i36) == -1) {
                                                    i36 = fqd.lb;
                                                }
                                                vf2Var.n7[i28].h(-1, vf2Var.W5.a4() ? fqd.kc : fqd.ie, i36);
                                                i37 = M26 / 2;
                                                vf2Var.n7[i28].e((-an.M(z7 ? 35.0f : 22.0f)) - i37, an.M(9.0f) - i37, M26, M26);
                                                vf2Var.n7[i28].i(z6 ? an.M(5.0f) : 0.0f);
                                                vf2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                                                vf2Var.n7[i28].a(canvas3);
                                                if (tf2Var.t != null && tf2Var.z != null) {
                                                    if (this.J == null) {
                                                        Paint paint4 = new Paint(1);
                                                        this.J = paint4;
                                                        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                    }
                                                    float progress3 = vf2Var.n7[i28].getProgress();
                                                    float V1 = an.V1(0.5f, 1.0f, progress3);
                                                    tf2Var.z.h0(an.M(8.0f) + ((-an.M(!z7 ? 35.0f : 22.0f)) - i37), an.M(9.0f) - (an.M(20.0f) / 2), an.M(20.0f), an.M(20.0f));
                                                    ImageReceiver imageReceiver = tf2Var.z;
                                                    canvas4 = canvas;
                                                    canvas4.saveLayerAlpha(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), tf2Var.z.w(), q28.d4, 31);
                                                    canvas4.save();
                                                    ImageReceiver imageReceiver2 = tf2Var.z;
                                                    canvas4.scale(V1, V1, imageReceiver2.O0, imageReceiver2.r());
                                                    tf2Var.z.setAlpha(progress3);
                                                    tf2Var.z.g(canvas4);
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
                                            fqd.V1.setColor(vf2Var.f2(vf2Var.W5.a4() ? fqd.kc : fqd.ie));
                                            if (this.C && !z8) {
                                                fqd.V1.setAlpha((int) ((255 - i32) * (fqd.V1.getAlpha() / 255.0f)));
                                            }
                                            rectF2.set((-an.M(z7 ? 35.0f : 22.0f)) - an.M(8.5f), an.M(9.0f) - an.M(8.5f), an.M(8.5f) + (-an.M(23.0f)), an.M(8.5f) + an.M(9.0f));
                                            RectF rectF6 = rectF2;
                                            canvas4.drawArc(rectF6, this.E, vf2Var.k5, false, fqd.V1);
                                            rectF = rectF6;
                                            canvas4 = canvas;
                                            i28 = i35;
                                            canvas4.restore();
                                        }
                                    }
                                } else if (!z7) {
                                    if (tf2Var.i) {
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
                                        this.K.setColor(vf2Var.f2(vf2Var.W5.a4() ? fqd.kc : fqd.ie));
                                        canvas4.save();
                                        canvas4.translate(-an.M(z7 ? 35.0f : 22.0f), an.M(9.0f));
                                        canvas4.drawPath(this.L, this.K);
                                        canvas4.restore();
                                    } else {
                                        fqd.Y1.setColor(vf2Var.f2(vf2Var.W5.a4() ? fqd.kc : fqd.ie));
                                        canvas4.drawCircle(-an.M(z7 ? 35.0f : 22.0f), an.M(9.0f), an.M(2.5f), fqd.Y1);
                                    }
                                }
                                rectF = rectF2;
                                i35 = i28;
                                if (this.x) {
                                }
                                if (vf2Var.W5.a4()) {
                                }
                                if (this.C) {
                                    fqd.V1.setAlpha((int) ((255 - i32) * (fqd.V1.getAlpha() / 255.0f)));
                                }
                                float f472 = -an.M(z7 ? 35.0f : 22.0f);
                                float M242 = an.M(9.0f);
                                float M252 = an.M(z6 ? 8.0f : 8.5f);
                                if (z6) {
                                }
                                int M262 = an.M(z6 ? 8.0f : 8.5f);
                                i36 = fqd.e7;
                                if (vf2Var.W5.a4()) {
                                    i36 = fqd.lb;
                                }
                                vf2Var.n7[i28].h(-1, vf2Var.W5.a4() ? fqd.kc : fqd.ie, i36);
                                i37 = M262 / 2;
                                vf2Var.n7[i28].e((-an.M(z7 ? 35.0f : 22.0f)) - i37, an.M(9.0f) - i37, M262, M262);
                                vf2Var.n7[i28].i(z6 ? an.M(5.0f) : 0.0f);
                                vf2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                                vf2Var.n7[i28].a(canvas3);
                                if (tf2Var.t != null) {
                                    if (this.J == null) {
                                    }
                                    float progress32 = vf2Var.n7[i28].getProgress();
                                    float V12 = an.V1(0.5f, 1.0f, progress32);
                                    tf2Var.z.h0(an.M(8.0f) + ((-an.M(!z7 ? 35.0f : 22.0f)) - i37), an.M(9.0f) - (an.M(20.0f) / 2), an.M(20.0f), an.M(20.0f));
                                    ImageReceiver imageReceiver3 = tf2Var.z;
                                    canvas4 = canvas;
                                    canvas4.saveLayerAlpha(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), tf2Var.z.w(), q28.d4, 31);
                                    canvas4.save();
                                    ImageReceiver imageReceiver22 = tf2Var.z;
                                    canvas4.scale(V12, V12, imageReceiver22.O0, imageReceiver22.r());
                                    tf2Var.z.setAlpha(progress32);
                                    tf2Var.z.g(canvas4);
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
                    fqd.J2.setAlpha(i52);
                    if (O4) {
                    }
                    rectF2 = rectF;
                    i34 = 2;
                    if (O4) {
                    }
                    if (vf2Var.K2()) {
                    }
                    if (this.C) {
                        fqd.Y1.setAlpha((int) ((255 - i32) * (fqd.Y1.getAlpha() / 255.0f)));
                    }
                    canvas4 = canvas;
                    canvas4.drawLine(-an.M(f9), an.M(f11) + i49, f29 - an.M(z7 ? 71.0f : 58.0f), an.M(f11) + i49, fqd.Y1);
                    if (O4) {
                    }
                    rectF = rectF2;
                    i35 = i28;
                    if (this.x) {
                    }
                    if (vf2Var.W5.a4()) {
                    }
                    if (this.C) {
                    }
                    float f4722 = -an.M(z7 ? 35.0f : 22.0f);
                    float M2422 = an.M(9.0f);
                    float M2522 = an.M(z6 ? 8.0f : 8.5f);
                    if (z6) {
                    }
                    int M2622 = an.M(z6 ? 8.0f : 8.5f);
                    i36 = fqd.e7;
                    if (vf2Var.W5.a4()) {
                    }
                    vf2Var.n7[i28].h(-1, vf2Var.W5.a4() ? fqd.kc : fqd.ie, i36);
                    i37 = M2622 / 2;
                    vf2Var.n7[i28].e((-an.M(z7 ? 35.0f : 22.0f)) - i37, an.M(9.0f) - i37, M2622, M2622);
                    vf2Var.n7[i28].i(z6 ? an.M(5.0f) : 0.0f);
                    vf2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                    vf2Var.n7[i28].a(canvas3);
                    if (tf2Var.t != null) {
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
                tf2 tf2Var2 = (tf2) w50.g(1, arrayList2);
                int i57 = tf2Var2.b;
                int i58 = tf2Var2.c;
                if (tf2Var2.A != null) {
                    i57 = an.Y1(cg2Var.N1, tf2Var2.C, i57);
                    i58 = an.Y1(cg2Var.N1, tf2Var2.D, i58);
                }
                i18 = vf2Var.tb + i57 + i58;
            } else {
                i18 = 0;
            }
            if (this.s) {
                i19 = 0;
            } else {
                i19 = cg2Var.X2 ? an.Y1(cg2Var.N1, cg2Var.Z2, vf2Var.T1) : vf2Var.T1;
            }
            if (this.s || this.l == null) {
                i20 = i17;
                i21 = i16;
            } else {
                int M27 = an.M(f11) + i18;
                int M28 = an.M(44.33f);
                sw8 sw8Var = this.l;
                TLRPC.Poll poll6 = vf2Var.p5;
                sw8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? fqd.C2 : fqd.z2).getColor());
                i20 = i17;
                i21 = i16;
                this.l.setBounds(i20, M27, i21, M28 + M27);
                this.l.draw(canvas4);
                if (vf2Var.rb != null) {
                    canvas4.save();
                    canvas4.translate(i20, M27);
                    vf2Var.rb.f1(vf2Var);
                    canvas4.restore();
                }
                if ((!vf2Var.c5 && !vf2Var.d5 && !vf2Var.e5) || z8 || this.C) {
                    int color4 = fqd.Y1.getColor();
                    if (vf2Var.K2()) {
                        fqd.Y1.setColor(vf2Var.f2(vf2Var.W5.a4() ? fqd.mc : fqd.ke));
                    } else {
                        fqd.Y1.setColor(vf2Var.f2(vf2Var.W5.a4() ? fqd.lc : fqd.je));
                    }
                    if (this.C && !z8) {
                        fqd.Y1.setAlpha((int) ((255 - i55) * (fqd.Y1.getAlpha() / 255.0f)));
                    }
                    float f49 = M27 + i19;
                    canvas4.drawLine((f48 + an.M(35.0f)) - an.M(f9), f49, ((f48 + an.M(35.0f)) + f29) - an.M(58.0f), f49, fqd.Y1);
                    fqd.Y1.setColor(color4);
                }
            }
            if (this.s) {
                i18 += i19;
            }
            wx8 wx8Var2 = this.k;
            float b = wx8Var2 == null ? wx8Var2.b() : 0.0f;
            float f50 = (O4 && (hpVar = vf2Var.F3) != null && hpVar.isVisible()) ? 1.0f : 0.0f;
            z2 = vf2Var.x2;
            float f51 = !z2 ? 1.0f : 0.0f;
            if (z2) {
                f13 = b;
                if (vf2Var.E3 != null) {
                    float M29 = ((1.0f - f50) * an.M(6.0f)) + an.M(25.0f) + i18;
                    canvas4.save();
                    if (cg2Var.x0) {
                        canvas4.translate(((vf2Var.getBackgroundDrawableRight() + cg2Var.i0) + (vf2Var.getBackgroundDrawableLeft() + cg2Var.h0)) / f9, M29);
                    } else {
                        canvas4.translate((vf2Var.getBackgroundDrawableRight() + vf2Var.getBackgroundDrawableLeft()) / f9, M29);
                    }
                    vf2Var.E3.setBounds(-1, -1, 1, 1);
                    hp hpVar2 = vf2Var.E3;
                    TLRPC.Poll poll7 = vf2Var.p5;
                    hpVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? fqd.C2 : fqd.z2).getColor());
                    vf2Var.E3.draw(canvas4);
                    canvas4.restore();
                }
            } else {
                int M30 = an.M((vf2Var.W5.a4() || vf2Var.I6 || vf2Var.M) ? f9 : 8.0f) + vf2Var.getCurrentBackgroundLeft();
                int M31 = an.M(f11) + i18;
                if (vf2Var.W5.a4()) {
                    fqd.G2.setColor(vf2Var.f2(fqd.Ib));
                } else {
                    fqd.G2.setColor(vf2Var.f2(fqd.vd));
                }
                f13 = b;
                vf2Var.P2.set(M30, M31, vf2Var.G2 + M30, an.M(44.0f) + M31);
                Drawable drawable3 = drawableArr[0];
                if (drawable3 != null && iArr[0] == i56) {
                    drawable3.setBounds(M30 - an.M(this.b ? 6.0f : 0.0f), M31, vf2Var.G2 + M30, an.M(44.0f) + M31);
                    drawableArr[0].draw(canvas4);
                }
                if (vf2Var.W5.e4() && (wx8Var = this.k) != null) {
                    wx8Var.c(vf2Var.f2(vf2Var.W5.a4() ? fqd.Ib : fqd.vd));
                    this.k.setBounds(i20, M31, i21, an.M(44.0f) + M31);
                    this.k.d((-an.M(7.0f)) * f50);
                    this.k.draw(canvas4);
                } else if (vf2Var.u2 != null) {
                    canvas4.save();
                    canvas4.translate(M30 + vf2Var.E2, an.M(14.5f) + M31);
                    vf2Var.u2.draw(canvas4);
                    canvas4.restore();
                }
            }
            if (!O4 || vf2Var.F3 == null) {
                f14 = 1.0f;
            } else {
                float M32 = (an.M(3.0f) * f51) + jl4.z(1.0f, f50, an.M(6.0f), an.M(41.0f) + i18);
                canvas4.save();
                if (cg2Var.x0) {
                    canvas4.translate(((vf2Var.getBackgroundDrawableRight() + cg2Var.i0) + (vf2Var.getBackgroundDrawableLeft() + cg2Var.h0)) / f9, M32);
                } else {
                    canvas4.translate((i20 + i21) / f9, M32);
                }
                vf2Var.F3.setBounds(-1, -1, 1, 1);
                hp hpVar3 = vf2Var.F3;
                TLRPC.Poll poll8 = vf2Var.p5;
                hpVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? fqd.C2 : fqd.z2).getColor());
                f14 = 1.0f;
                rx3.b(canvas4, vf2Var.F3, 1.0f - f13);
                canvas4.restore();
            }
            j(j7);
            canvas4.restore();
            if (f13 >= f14) {
                vf2Var.Y(true);
            }
            bi9Var = vf2Var.u3;
            if (bi9Var == null) {
                if ((bi9Var.e || bi9Var.f) && (hg7Var = vf2Var.T6) != null) {
                    canvas4.save();
                    canvas4.clipPath(hg7Var.n());
                    Paint paint6 = vf2Var.u3.i;
                    hh7 hh7Var2 = vf2Var.W5;
                    int f210 = vf2Var.f2((hh7Var2 == null || !hh7Var2.a4() || vf2Var.W5.t1) ? fqd.Fd : fqd.Lb);
                    fqd.i1();
                    paint6.setColor(fqd.q1(0.2f, f210));
                    vf2Var.u3.c(canvas4, vf2Var.r0, vf2Var.x0, hg7Var.getBounds(), vf2Var.V1(true));
                    canvas.restore();
                    return;
                }
                return;
            }
            return;
        }
        M = vf2Var2.l7 - vf2Var2.j7;
        compactAvatarColumnWidth = an.M(11.0f);
        f5 = compactAvatarColumnWidth + M;
        z = cg2Var2.x0;
        if (z) {
        }
        f6 = f5;
        float f282 = vf2Var2.j7;
        if (z) {
        }
        float f292 = f282;
        int M42 = (int) (f6 - an.M(9.0f));
        float f302 = f6 + f292;
        int M52 = (int) (f302 - an.M(22.0f));
        if (f <= an.M(8.0f)) {
        }
        if (vf2Var.r2 == null) {
        }
        ix8Var = this.m;
        if (ix8Var == null) {
        }
        i8 = i6;
        i9 = i;
        f8 = f6;
        int M142 = an.M(20.0f) + i7 + vf2Var.tb + this.q + vf2Var.A3 + i5;
        if (vf2Var.k3 == null) {
        }
        if (vf2Var.d5) {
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
        O4 = vf2Var.W5.O4();
        TLRPC.Poll poll32 = vf2Var.p5;
        if (poll32 == null) {
        }
        if (O4) {
        }
        if (vf2Var.c5) {
        }
        if (this.C) {
        }
        f12 = 255.0f;
        i14 = (int) f12;
        max = Math.max(vf2Var.Y4, (int) r12);
        while (true) {
            i15 = vf2Var.Z4;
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
        wx8 wx8Var22 = this.k;
        if (wx8Var22 == null) {
        }
        if (O4) {
        }
        z2 = vf2Var.x2;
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
        bi9Var = vf2Var.u3;
        if (bi9Var == null) {
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((tf2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        sw8 sw8Var = this.l;
        if (sw8Var != null) {
            sw8Var.a.setState(StateSet.NOTHING);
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
    public final void i(hh7 hh7Var, boolean z) {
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
        ll9 ll9Var;
        int i2;
        int i3;
        boolean z10;
        CharSequence charSequence2;
        int i4;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        tf2 tf2Var;
        Boolean bool;
        f3a W;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i7;
        ll9 ll9Var2;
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
        tf2 tf2Var2;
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
        w7e w7eVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        hp hpVar;
        int currentTime;
        int i15;
        TLRPC.Message message2;
        w7e w7eVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i16;
        boolean z17;
        int i17;
        hh7 hh7Var2 = hh7Var;
        vf2 vf2Var = this.a;
        ll9 ll9Var3 = vf2Var.R;
        ArrayList arrayList5 = vf2Var.W4;
        int i18 = vf2Var.g6;
        if (vf2Var.s5 == null) {
            vf2Var.s5 = new kvd();
        }
        vf2Var.e5 = false;
        vf2Var.B0(0);
        vf2Var.D9 = true;
        vf2Var.N9 = !vf2Var.A6;
        vf2Var.R1 = false;
        int min = Math.min(an.M(500.0f), hh7Var2.p1());
        vf2Var.j7 = an.M(31.0f) + min;
        TLRPC.MessageMedia r1 = hh7.r1(hh7Var2.k);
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
            vf2Var.d5 = z21;
            z2 = z18;
            vf2Var.e5 = hh7Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = oo6.L0(2131750613);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? oo6.L0(z23 ? 2131746009 : 2131754201) : z23 ? oo6.L0(2131746152) : oo6.L0(2131754202);
            }
            L0 = L02;
            vf2Var.p5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            vf2Var.q5 = pollResults2.results;
            vf2Var.r5 = pollResults2.total_voters;
            CharSequence charSequence6 = hh7Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                hh7Var2.m0();
                this.d = hh7Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = vf2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = vf2Var.j7 - an.M(38.0f);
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
                        this.n = new ix8(i18, vf2Var, vf2Var.pc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                    }
                    z17 = z19;
                    i17 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.l(hh7Var2, tL_messageMediaPoll.results.solution_media, hh7Var, i17, ex8.c(-3, hh7Var2.k), !z);
                    ix8 ix8Var = this.n;
                    if (ix8Var.W) {
                        this.f = ix8Var.f(i17);
                    }
                    if (vf2Var.R0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(oo6.L0(2131746010), fqd.S2, min - an.M(30.0f), TextUtils.TruncateAt.END), fqd.S2, min - an.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                fh7 fh7Var = new fh7(hh7Var2, this.d, fqd.U2, i17 - an.M(11.0f));
                vf2Var.w3 = fh7Var;
                int M3 = an.M(37.0f) + fh7Var.b();
                int i20 = this.f;
                this.g = M3 + (i20 > 0 ? i20 + an.M(14.0f) : 0);
                z3 = false;
                vf2Var.db = ao.update(0, (View) vf2Var, false, vf2Var.db, (ArrayList<eh7>) vf2Var.w3.f);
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
            vf2Var.d5 = false;
            this.v = false;
            j8c j8cVar = ((TLRPC.TL_messageMediaToDo) r1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = j8cVar.title;
            L0 = oo6.L0((!j8cVar.others_can_complete || hh7Var2.D0() == aee.h(i18).e()) ? 2131748102 : 2131748227);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (hh7Var2.M2 && (message2 = hh7Var2.k) != null && (w7eVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = w7eVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        vf2Var.c5 = hh7Var2.h5();
        this.w = hh7Var2.O2();
        float f4 = f;
        this.x = wzf.a(jy8.a(hh7Var2), 7);
        if (vf2Var.c5) {
            hh7Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = o24.l(new SpannableStringBuilder(tL_textWithEntities.text), fqd.I2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable O5 = hh7.O5(l, arrayList6, fqd.I2.getFontMetricsInt(), true);
            hh7.a(O5, tL_textWithEntities.entities, vf2Var.W5.a4());
            charSequence = O5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, fqd.I2, (an.M(2.0f) + min) - (vf2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        vf2Var.r2 = staticLayout;
        vf2Var.cb = ao.update(0, (View) vf2Var, false, vf2Var.cb, staticLayout);
        StaticLayout staticLayout2 = vf2Var.r2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i21 = 0; i21 < lineCount; i21++) {
                f2 = 0.0f;
                if (vf2Var.r2.getLineLeft(i21) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, fqd.N2, min, truncateAt), fqd.N2, (an.M(2.0f) + min) - (vf2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        vf2Var.k3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = oo6.a0;
            if (!z8) {
                i15 = 0;
                if (z25) {
                    vf2Var.m3 = -((int) Math.ceil(vf2Var.k3.getLineLeft(0)));
                }
                vf2Var.m3 = i15;
            } else if (z25) {
                i15 = 0;
                vf2Var.m3 = i15;
            } else {
                vf2Var.m3 = (int) Math.ceil(r7 - vf2Var.k3.getLineWidth(0));
            }
        }
        int M4 = min - an.M(hh7Var2.a4() ? 28.0f : 8.0f);
        float f5 = f2;
        if (vf2Var.p6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? fqd.C2 : fqd.z2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) r1;
                ellipsize = (vf2Var.W5.a4() || vf2Var.W5.D0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? oo6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(hh7.C0(tL_messageMediaToDo2))) : oo6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(hh7.C0(tL_messageMediaToDo2)), cm3.k(aee.w0, vf2Var.W5.d1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? oo6.L0(2131747698) : oo6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? oo6.L0(2131747699) : oo6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!vf2Var.d5 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) r1;
                int i22 = tL_messageMediaPoll2.poll.close_date;
                if (i22 > 0 && (currentTime = i22 - ConnectionsManager.getInstance(i18).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    q23 q23Var = this.j;
                    if (q23Var == null) {
                        q23Var = new q23(new m71((byte) 3, this, z26));
                        this.j = q23Var;
                    }
                    z9 = z5;
                    q23Var.a(currentTime);
                    hp hpVar2 = vf2Var.F3;
                    if (hpVar2 == null) {
                        hp hpVar3 = new hp(false, true, true);
                        vf2Var.F3 = hpVar3;
                        hpVar3.setCallback(vf2Var);
                        hpVar2 = vf2Var.F3;
                        hpVar2.b = 17;
                        hpVar2.N = an.q.x;
                    }
                    hpVar2.w(an.M(11.0f));
                    vf2Var.F3.u(((z9 || z6) ? fqd.C2 : fqd.z2).getColor());
                    vf2Var.F3.t(oo6.M(currentTime, z26), !z, true);
                    hpVar = vf2Var.E3;
                    if (hpVar == null) {
                        hp hpVar4 = new hp(false, true, true);
                        vf2Var.E3 = hpVar4;
                        hpVar4.setCallback(vf2Var);
                        hpVar = vf2Var.E3;
                        hpVar.b = 17;
                        hpVar.N = an.q.x;
                    }
                    hpVar.w(an.M(13.0f));
                    vf2Var.E3.u(((!z9 || z6) ? fqd.C2 : fqd.z2).getColor());
                    vf2Var.E3.t(ellipsize, !z, true);
                    vf2Var.D3 = null;
                }
            }
            z9 = z5;
            q23 q23Var2 = this.j;
            if (q23Var2 != null) {
                q23Var2.b();
            }
            vf2Var.F3 = null;
            hpVar = vf2Var.E3;
            if (hpVar == null) {
            }
            hpVar.w(an.M(13.0f));
            vf2Var.E3.u(((!z9 || z6) ? fqd.C2 : fqd.z2).getColor());
            vf2Var.E3.t(ellipsize, !z, true);
            vf2Var.D3 = null;
        }
        vf2Var.l3(hh7Var2);
        e(z24 ? 30 : wp7.w1(i18).r4.X.f());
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
        if (!this.B && vf2Var.f5 && vf2Var.g5) {
            try {
                vf2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = vf2Var.R0 && (vf2Var.f5 || vf2Var.h5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = vf2Var.V4;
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
                tf2 tf2Var3 = (tf2) obj5;
                tf2Var3.b();
                vf2 vf2Var2 = tf2Var3.E;
                ao.release(vf2Var2, tf2Var3.r);
                tf2Var3.r = null;
                ao.release(vf2Var2, tf2Var3.B);
                tf2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = vf2Var.R0 && (vf2Var.c5 || vf2Var.d5 || vf2Var.e5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    tf2 tf2Var4 = (tf2) arrayList2.get(i24);
                    int i25 = tf2Var4.f;
                    tf2Var4.d = (int) Math.ceil(((tf2Var4.d - i25) * this.r) + i25);
                    float f7 = tf2Var4.h;
                    tf2Var4.g = ((tf2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            vf2Var.f5 = false;
            vf2Var.j5 = -1;
            xoa B = xoa.B(i18);
            hh7 hh7Var3 = vf2Var.W5;
            bArr = hh7Var3 == null ? null : (byte[]) B.w.get("poll_" + hh7Var3.H1());
        }
        int i26 = hh7Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = vf2Var.r2;
        int height = i26 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i27 = 100;
        if (z2) {
            vf2Var.z1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) r1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    ix8 ix8Var2 = new ix8(i18, vf2Var, vf2Var.pc, false);
                    this.m = ix8Var2;
                    ix8Var2.b.r0(vf2Var.W0);
                }
                int M5 = ((vf2Var.j7 - an.M(13.0f)) - an.M(2.0f)) - an.M(2.0f);
                arrayList3 = arrayList2;
                ll9Var = ll9Var3;
                i2 = min;
                obj3 = ao.class;
                obj4 = l24.class;
                this.m.l(hh7Var2, tL_messageMediaPoll3.attached_media, hh7Var, M5, ex8.c(-2, hh7Var2.k), !z);
                ix8 ix8Var3 = this.m;
                if (ix8Var3.W) {
                    this.o = M5;
                    int f8 = ix8Var3.f(M5);
                    this.p = f8;
                    int M6 = an.M(4.0f) + an.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (vf2Var.R0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                ll9Var = ll9Var3;
                i2 = min;
                obj3 = ao.class;
                obj4 = l24.class;
            }
            svd.b(tL_messageMediaPoll3.poll, aee.h(i18).e());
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
                hh7 hh7Var4 = vf2Var.W5;
                int i33 = i29;
                if (!hh7Var4.M2 || (message = hh7Var4.k) == null || (w7eVar = message.translatedPoll) == null) {
                    i8 = i30;
                } else {
                    ArrayList arrayList11 = w7eVar.b;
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
                CharSequence n = o24.n(new SpannableStringBuilder(pollAnswer.text.text), fqd.I2.getFontMetricsInt(), false, null, 0, 1.0f, i36);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable P5 = hh7.P5(n, arrayList13, fqd.J2.getFontMetricsInt(), true, 1.2f, i36);
                    z12 = z11;
                    hh7.a(P5, pollAnswer.text.entities, vf2Var.W5.a4());
                    charSequence4 = P5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = ((ao[]) spannable.getSpans(0, charSequence5.length(), obj3)).length + ((l24[]) spannable.getSpans(0, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = 0;
                }
                i31 = i36 + i9;
                if (arrayList != null) {
                    for (int i37 = 0; i37 < arrayList.size(); i37++) {
                        TLRPC.PollAnswer pollAnswer4 = ((tf2) arrayList.get(i37)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((tf2) arrayList.get(i37)).s.option, pollAnswer.option))) {
                            tf2Var2 = (tf2) arrayList.get(i37);
                            break;
                        }
                    }
                }
                tf2Var2 = null;
                tf2 tf2Var5 = new tf2(vf2Var);
                if (tf2Var2 != null) {
                    tf2Var5.v = tf2Var2.v;
                    tf2Var5.w = tf2Var2.w;
                    tf2Var5.x = tf2Var2.x;
                    tf2Var2.x = null;
                } else {
                    int f22 = vf2Var.f2(fqd.c6);
                    tf2Var5.v = f22;
                    tf2Var5.w = fqd.W(f22, 0, 0);
                }
                if (tf2Var5.x == null) {
                    tf2Var5.x = new gx8(i18, vf2Var);
                }
                String c = ex8.c(pollAnswer.unshuffled_index, hh7Var2.k);
                gx8 gx8Var = tf2Var5.x;
                gx8Var.f = this.u;
                tf2 tf2Var6 = tf2Var2;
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
                hh7Var2 = hh7Var;
                gx8Var.g(hh7Var2, pollAnswer.media, hh7Var, c, !z);
                if (vf2Var.R0) {
                    tf2Var5.a();
                }
                tf2Var5.w.setCallback(vf2Var);
                tf2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, fqd.J2, i2 - an.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                tf2Var5.p = staticLayout5;
                tf2Var5.o = false;
                tf2Var5.r = ao.update(0, (View) vf2Var, false, tf2Var5.r, staticLayout5);
                tf2Var5.b = an.M(52.0f) + i39;
                tf2Var5.c = tf2Var5.p.getHeight();
                tf2Var5.u = z29;
                if (tf2Var6 != null && tf2Var6.u != z29) {
                    StaticLayout staticLayout6 = tf2Var6.p;
                    tf2Var5.A = staticLayout6;
                    tf2Var5.B = ao.update(0, (View) vf2Var, false, tf2Var5.B, staticLayout6);
                    tf2Var5.C = tf2Var6.b;
                    tf2Var5.D = tf2Var6.c;
                }
                arrayList5.add(tf2Var5);
                arrayList8.add(tf2Var5);
                int v = dd9.v(26.66f, tf2Var5.c, i39);
                int lineCount2 = tf2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? tf2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && tf2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - an.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i41 = 0;
                    while (i41 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i41);
                        int i42 = v;
                        int i43 = size6;
                        if (Arrays.equals(tf2Var5.s.option, pollAnswerVoters.option)) {
                            gx8 gx8Var2 = tf2Var5.x;
                            if (gx8Var2 != null) {
                                boolean z31 = !vf2Var.p6 && (vf2Var.c5 || vf2Var.e5 || vf2Var.d5 || (this.x && (!this.v || this.w)));
                                gx8Var2.H.a(z31, (tf2Var6 == null || z) ? false : true);
                                gx8 gx8Var3 = tf2Var5.x;
                                int i44 = pollAnswerVoters.voters;
                                if (tf2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                gx8Var3.j(i44, z16);
                                tf2Var5.x.h(pollAnswerVoters.recent_voters, (tf2Var6 == null || z) ? false : true);
                                float e = tf2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) an.M(10.0f)) > e;
                                tf2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i12 = i42;
                                } else {
                                    tf2Var5.c = an.M(22.0f) + tf2Var5.c;
                                    i12 = an.M(22.0f) + i42;
                                }
                                z14 = true;
                            } else {
                                i12 = i42;
                                z14 = false;
                            }
                            tf2Var5.i = pollAnswerVoters.chosen;
                            int i45 = pollAnswerVoters.voters;
                            tf2Var5.j = i45;
                            tf2Var5.l = pollAnswerVoters.correct;
                            if ((vf2Var.c5 || vf2Var.d5 || vf2Var.e5 || (this.x && (!this.v || this.w))) && (i13 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = lzg.a(i45 / i13, f3, f4) * 100.0f;
                                i14 = (int) a;
                                tf2Var5.d = i14;
                                tf2Var5.e = a - i14;
                            } else {
                                f3 = f5;
                                tf2Var5.d = 0;
                                tf2Var5.e = f3;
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
                                tf2Var5.x.H.a(false, (tf2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i46 = 0;
                                while (i46 < size7) {
                                    arrayList4 = arrayList3;
                                    tf2 tf2Var7 = (tf2) arrayList4.get(i46);
                                    if (Arrays.equals(tf2Var5.s.option, tf2Var7.s.option)) {
                                        tf2Var5.f = tf2Var7.d;
                                        tf2Var5.h = tf2Var7.g;
                                        tf2Var5.k = tf2Var7.i;
                                        break;
                                    }
                                    i46++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = tf2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i11 = i33;
                                        vf2Var.j5 = i11;
                                        vf2Var.f5 = true;
                                        vf2Var.g5 = true;
                                        bArr3 = null;
                                    } else {
                                        i11 = i33;
                                    }
                                    if (vf2Var.c5 || this.w || !this.v) {
                                        contains = vf2Var.W5.x1.contains(tf2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = vf2Var.n7;
                                        if (contains) {
                                            checkBoxBaseArr[i11].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i11].g(false, false);
                                        }
                                    } else {
                                        vf2Var.n7[i11].g(tf2Var5.i, false);
                                    }
                                    vf2Var.n7[i11].e = 0.85f;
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
                            if (vf2Var.c5) {
                            }
                            contains = vf2Var.W5.x1.contains(tf2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = vf2Var.n7;
                            if (contains) {
                            }
                            vf2Var.n7[i11].e = 0.85f;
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
                if (vf2Var.c5) {
                }
                contains = vf2Var.W5.x1.contains(tf2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = vf2Var.n7;
                if (contains) {
                }
                vf2Var.n7[i11].e = 0.85f;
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
            of2 of2Var = vf2Var.rb;
            if (of2Var == null || !of2Var.Z() || !tL_messageMediaPoll3.poll.open_answers || vf2Var.d5 || hh7Var2.r1 || hh7Var2.v3() || tL_messageMediaPoll3.poll.answers.size() >= wp7.w1(i47).r4.X.f()) {
                height = i48;
            } else {
                if (this.l == null) {
                    sw8 sw8Var = new sw8(vf2Var.getContext(), vf2Var.pc);
                    this.l = sw8Var;
                    sw8Var.setCallback(vf2Var);
                    sw8Var.a.setCallback(vf2Var);
                }
                this.s = true;
                of2 of2Var2 = vf2Var.rb;
                int Q = of2Var2 != null ? of2Var2.Q(vf2Var) : 0;
                boolean z33 = Q > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(an.M(44.33f), Q);
                vf2Var.T1 = max;
                height = i48 + max;
            }
            int size8 = arrayList16.size();
            int i49 = 0;
            while (i49 < size8) {
                Object obj9 = arrayList16.get(i49);
                i49++;
                tf2 tf2Var8 = (tf2) obj9;
                tf2Var8.b();
                tf2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i27;
        } else {
            Object obj10 = ao.class;
            Object obj11 = l24.class;
            ll9Var = ll9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (r1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) r1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i50 = height;
                int i51 = 0;
                int i52 = 0;
                while (i51 < size9) {
                    i8c i8cVar = tL_messageMediaToDo3.todo.list.get(i51);
                    int i53 = i52;
                    CharSequence n2 = o24.n(new SpannableStringBuilder(i8cVar.title.text), fqd.I2.getFontMetricsInt(), false, null, 0, 1.0f, i53);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = i8cVar.title.entities;
                    if (arrayList18 != null) {
                        Spannable P52 = hh7.P5(n2, arrayList18, fqd.J2.getFontMetricsInt(), true, 1.2f, i53);
                        hh7.a(P52, i8cVar.title.entities, vf2Var.W5.a4());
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
                        i6 = ((ao[]) spannable2.getSpans(0, charSequence2.length(), obj)).length + ((l24[]) spannable2.getSpans(0, charSequence2.length(), obj2)).length;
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
                            tf2Var = (tf2) arrayList17.get(i54);
                            i8c i8cVar2 = tf2Var.t;
                            if (i8cVar2 == i8cVar || (i8cVar2 != null && i8cVar2.id == i8cVar.id)) {
                                break;
                            }
                        }
                    }
                    tf2Var = null;
                    Boolean E = xoa.B(i18).E(hh7Var2, i8cVar);
                    tf2 tf2Var9 = new tf2(vf2Var);
                    tf2Var9.q = tf2Var != null ? tf2Var.q : null;
                    if (tf2Var != null) {
                        tf2Var9.v = tf2Var.v;
                        W = tf2Var.w;
                        tf2Var9.w = W;
                        bool = E;
                    } else {
                        int f23 = vf2Var.f2(fqd.c6);
                        tf2Var9.v = f23;
                        bool = E;
                        W = fqd.W(f23, 0, 0);
                        tf2Var9.w = W;
                    }
                    W.setCallback(vf2Var);
                    if (tf2Var != null) {
                        tf2Var9.y = tf2Var.y;
                        tf2Var9.z = tf2Var.z;
                        tf2Var.y = null;
                        tf2Var.z = null;
                    }
                    if (tf2Var9.y == null) {
                        tf2Var9.y = new je0();
                    }
                    if (tf2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(vf2Var);
                        tf2Var9.z = imageReceiver;
                        imageReceiver.p0(an.M(20.0f));
                    }
                    if (vf2Var.R0) {
                        tf2Var9.a();
                    }
                    tf2Var9.i = false;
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
                            if (todoCompletion2.id == i8cVar.id) {
                                tf2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject f24 = wp7.w1(i18).f2(cm3.n(todoCompletion2.completed_by));
                                tf2Var9.y.k(f24);
                                tf2Var9.z.S(f24, tf2Var9.y);
                                tf2Var9.q = new vmd(cm3.l(f24), 12.0f);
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
                        tf2Var9.i = bool.booleanValue();
                    }
                    if (!tf2Var9.i || hh7Var2.q()) {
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
                    tf2Var9.t = i8cVar;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, fqd.J2, i2 - an.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    tf2Var9.p = staticLayout7;
                    tf2Var9.r = ao.update(0, (View) vf2Var, false, tf2Var9.r, staticLayout7);
                    tf2Var9.b = an.M(52.0f) + i50;
                    tf2Var9.c = tf2Var9.p.getHeight();
                    tf2Var9.u = false;
                    if (tf2Var != null && tf2Var.u) {
                        StaticLayout staticLayout8 = tf2Var.p;
                        tf2Var9.A = staticLayout8;
                        tf2Var9.B = ao.update(0, (View) vf2Var, false, tf2Var9.B, staticLayout8);
                        tf2Var9.C = tf2Var.b;
                        tf2Var9.D = tf2Var.c;
                    }
                    arrayList5.add(tf2Var9);
                    arrayList8.add(tf2Var9);
                    i50 = dd9.v(26.66f, tf2Var9.c, i50);
                    vf2Var.n7[i5].g(tf2Var9.i, !z);
                    vf2Var.n7[i5].e = 1.0f;
                    i51 = i5 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i4;
                }
                int size11 = arrayList17.size();
                int i58 = 0;
                while (i58 < size11) {
                    Object obj12 = arrayList17.get(i58);
                    i58++;
                    tf2 tf2Var10 = (tf2) obj12;
                    ImageReceiver imageReceiver2 = tf2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.J();
                        tf2Var10.z = null;
                    }
                }
                height = i50;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = vf2Var.j7 - an.M(76.0f);
        int size12 = arrayList5.size();
        for (int i59 = 0; i59 < size12; i59++) {
            ((tf2) arrayList5.get(i59)).g = Math.max(an.M(5.0f) / M8, r6.d / 100.0f);
        }
        vf2Var.setMessageObjectInternal(hh7Var2);
        this.b = false;
        if (!vf2Var.p6 || vf2Var.x2) {
            this.b = true;
            M = an.M(13.0f) + height;
        } else {
            M = height - an.M(10.0f);
        }
        int M9 = an.M(73.0f);
        int i60 = vf2Var.tb;
        vf2Var.y0 = M9 + i60 + M;
        if (vf2Var.L) {
            vf2Var.tb = i60 - an.M(1.0f);
        }
        vf2Var.H2 = false;
        if (z9 || z6) {
            int i61 = 0;
            int i62 = 0;
            i7 = 3;
            while (i61 < 3) {
                i62 = Math.max(i62, (int) Math.ceil(fqd.G2.measureText(i61 == 0 ? oo6.L0(2131746674) : i61 == 1 ? oo6.L0(2131746720) : oo6.L0(2131747699))));
                i61++;
            }
            int extraTimeX = vf2Var.getExtraTimeX() + vf2Var.V9 + (hh7Var2.a4() ? an.M(20.0f) : 0);
            ll9Var.getClass();
            ll9Var2 = ll9Var;
            if (ll9Var2.p && !vf2Var.H2() && extraTimeX >= ((vf2Var.j7 - an.M(76.0f)) - i62) / 2) {
                vf2Var.y0 = an.M(18.0f) + vf2Var.y0;
                vf2Var.H2 = true;
            }
        } else {
            ll9Var2 = ll9Var;
            i7 = 3;
        }
        ll9Var2.getClass();
        if (ll9Var2.p) {
            return;
        }
        ll9Var2.o(i2, i7);
        vf2Var.y0 = dd9.v(12.0f, ll9Var2.m, vf2Var.y0);
        int extraTimeX2 = vf2Var.getExtraTimeX() + vf2Var.V9 + (hh7Var2.a4() ? an.M(20.0f) : 0);
        if (vf2Var.H2() || extraTimeX2 < (vf2Var.j7 - an.M(24.0f)) - ll9Var2.r) {
            return;
        }
        vf2Var.y0 = an.M(16.0f) + vf2Var.y0;
        ll9Var2.k -= an.M(16.0f);
    }

    public final void j(long j) {
        df0 df0Var;
        hh7 hh7Var;
        vf2 vf2Var = this.a;
        ArrayList arrayList = vf2Var.W4;
        if (vf2Var.f5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = vf2Var.n5 + j;
            vf2Var.n5 = f;
            if (f >= 500.0f) {
                vf2Var.n5 = 500.0f;
                f = 500.0f;
            }
            if (vf2Var.m5) {
                vf2Var.k5 = (an.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                vf2Var.k5 = 4.0f - ((1.0f - an.F.getInterpolation(f / 500.0f)) * (vf2Var.l5 ? 360 : q28.s4));
            }
            if (vf2Var.n5 == 500.0f) {
                boolean z = vf2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    vf2Var.k5 = -266.0f;
                }
                vf2Var.m5 = !z;
                if (vf2Var.l5) {
                    vf2Var.l5 = false;
                }
                vf2Var.n5 = 0.0f;
            }
            vf2Var.invalidate();
        }
        if (!vf2Var.x5 || ((hh7Var = vf2Var.W5) != null && hh7Var.L0)) {
            float f2 = vf2Var.y5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                vf2Var.y5 = f3;
                if (f3 < 0.0f) {
                    vf2Var.y5 = 0.0f;
                }
                vf2Var.invalidate();
            }
        } else {
            float f4 = vf2Var.y5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                vf2Var.y5 = f5;
                if (f5 > 1.0f) {
                    vf2Var.y5 = 1.0f;
                }
                vf2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = vf2Var.X4 + j;
            vf2Var.X4 = f6;
            if (f6 >= 300.0f) {
                vf2Var.X4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = an.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                vf2Var.f5 = false;
                if (vf2Var.h5 && vf2Var.i5 && (df0Var = this.I) != null) {
                    df0Var.d(null, false);
                }
                vf2Var.h5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((tf2) arrayList.get(i)).k = false;
                }
            }
            vf2Var.invalidate();
        }
    }
}
