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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ed2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public vc0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final yc2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public fz2 j;
    public pm8 k;
    public ll8 l;
    public bm8 m;
    public bm8 n;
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

    public ed2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new sa((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            xc2 xc2Var = (xc2) arrayList.get(i2);
            int i3 = xc2Var.d;
            if (i3 > 0) {
                xc2Var.d = i3 + 1;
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
        gm gmVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        tf9 tf9Var;
        yc2 yc2Var = this.a;
        q96 q96Var = yc2Var.u4;
        fd2 fd2Var = yc2Var.vb;
        if ((this.d instanceof Spannable) && yc2Var.q3 != null && yc2Var.t4 == -1 && !yc2Var.sc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (yc2Var.v4 == 1 || yc2Var.s4 != null))) {
                int x = (int) motionEvent.getX();
                int P1 = (int) yc2Var.P1(motionEvent);
                float f2 = x;
                float f3 = yc2Var.u5;
                if (f2 >= f3) {
                    float f4 = P1;
                    float f5 = yc2Var.v5;
                    if (f4 >= f5) {
                        y77 y77Var = yc2Var.q3;
                        if (f2 <= f3 + y77Var.c && f4 <= f5 + y77Var.c(fd2Var)) {
                            int i = (int) (f4 - yc2Var.v5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < yc2Var.q3.e.size() && ((x77) yc2Var.q3.e.get(i3)).r(yc2Var.q3.e, fd2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                x77 x77Var = (x77) yc2Var.q3.e.get(i2);
                                float f6 = yc2Var.u5;
                                if (x77Var.n()) {
                                    try {
                                        f = yc2Var.q3.d;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        ae4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - x77Var.r(yc2Var.q3.e, fd2Var));
                                int lineForVertical = x77Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = x77Var.n + x77Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = x77Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + x77Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, idc.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, gm.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof gdc) || gdc.h) && !gl.B1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof gm) {
                                                gm gmVar2 = yc2Var.q4;
                                                if (gmVar2 == null || gmVar2 != characterStyle2) {
                                                    yc2Var.i3(1);
                                                    yc2Var.q4 = (gm) characterStyleArr3[0];
                                                    yc2Var.v4 = 1;
                                                }
                                            } else {
                                                u96 u96Var = yc2Var.r4;
                                                if (u96Var == null || u96Var.i != characterStyle2) {
                                                    q96Var.l(u96Var, true);
                                                    float[] fArr = yc2.Jd;
                                                    u96 u96Var2 = new u96(characterStyleArr3[0], yc2Var.dc, f7, r, 0);
                                                    yc2Var.r4 = u96Var2;
                                                    u96Var2.d(ctb.v0(yc2Var.Q5.O3() ? ctb.Dc : ctb.Ce, yc2Var.dc));
                                                    if (x77Var.J && (tf9Var = yc2Var.n8) != null) {
                                                        yc2Var.r4.d(ctb.p1(ctb.I.o() ? 0.13f : 0.1f, tf9Var.h()));
                                                    }
                                                    yc2Var.z0 = i2;
                                                    yc2Var.y0 = -1;
                                                    yc2Var.v4 = 1;
                                                    try {
                                                        j96 b = yc2Var.r4.b();
                                                        int[] Z1 = yc2.Z1(spannable, yc2Var.r4.i);
                                                        int i6 = Z1[0];
                                                        int i7 = x77Var.n;
                                                        int i8 = i6 - i7;
                                                        Z1[0] = i8;
                                                        Z1[1] = Z1[1] - i7;
                                                        b.d(x77Var.e, i8, 0.0f);
                                                        x77Var.e.getSelectionPath(Z1[0], Z1[1], b);
                                                        if (Z1[1] >= x77Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < yc2Var.q3.e.size()) {
                                                                x77 x77Var2 = (x77) yc2Var.q3.e.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = x77Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, idc.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        ae4.g(e, z4);
                                                                        q96Var.a(yc2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                                        yc2Var.rc = z4;
                                                                        yc2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = x77Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                u96 u96Var3 = yc2Var.r4;
                                                                if (characterStyle3 != u96Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                j96 b2 = u96Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(x77Var2.e, i5, x77Var2.r(yc2Var.q3.e, fd2Var) - x77Var.r(yc2Var.q3.e, fd2Var));
                                                                    int i12 = (Z1[z3 ? 1 : 0] + x77Var.n) - x77Var2.n;
                                                                    x77Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < x77Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    ae4.g(e, z4);
                                                                    q96Var.a(yc2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                                    yc2Var.rc = z4;
                                                                    yc2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (Z1[i5] <= x77Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                x77 x77Var3 = (x77) yc2Var.q3.e.get(i14);
                                                                if (z6) {
                                                                    int i15 = x77Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, idc.class);
                                                                } else {
                                                                    int i16 = x77Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                u96 u96Var4 = yc2Var.r4;
                                                                if (characterStyle4 != u96Var4.i) {
                                                                    break;
                                                                }
                                                                j96 b3 = u96Var4.b();
                                                                i13 -= x77Var3.w;
                                                                int i17 = Z1[0];
                                                                int i18 = x77Var.n;
                                                                int i19 = x77Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (Z1[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(x77Var3.e, i20, i13);
                                                                x77Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > x77Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    q96Var.a(yc2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                    yc2Var.rc = z4;
                                                    yc2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            yc2Var.rc = z4;
                                            yc2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof gm) && (gmVar = yc2Var.q4) == characterStyle5) {
                                            if (yc2Var.fb.D1(gmVar)) {
                                                z = true;
                                                try {
                                                    yc2Var.i3(1);
                                                    yc2Var.q4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    ae4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            yc2Var.i3(1);
                                            yc2Var.q4 = null;
                                        } else {
                                            u96 u96Var5 = yc2Var.r4;
                                            if (u96Var5 != null && characterStyle5 == (characterStyle = u96Var5.i)) {
                                                yc2Var.fb.M(yc2Var, characterStyle, false);
                                                yc2Var.i3(1);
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
                yc2Var.i3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                yc2Var.s4 = null;
                yc2Var.f3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        yc2 yc2Var = this.a;
        a87 a87Var = yc2Var.Q5;
        if (a87Var != null) {
            TLRPC.MessageMedia m1 = a87.m1(a87Var);
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
                byte b = 0;
                if (yc2Var.f7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), yc2Var.f7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = yc2Var.f7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = yc2Var.W4;
                boolean z4 = (z3 || yc2Var.X4 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || yc2Var.X4 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = ve6.M0(2131746896, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = ve6.M0(2131746875, null);
                        b = 83;
                    } else if (!yc2Var.j6 && z6 && ((z3 && (!this.v || this.w)) || (yc2Var.X4 && pollResults.total_voters != 0))) {
                        charSequence = ve6.a0(null, null, 2131746824, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = ve6.a0(null, null, 2131746824, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (a87Var.M0) {
                    charSequence = gl.G2(ve6.M0(2131746830, null), false, -gl.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = gl.E2(ve6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        pm8 pm8Var = new pm8(yc2Var, yc2Var.dc);
                        this.k = pm8Var;
                        pm8Var.setCallback(yc2Var);
                        pm8Var.a.setCallback(yc2Var);
                        pm8Var.d.setCallback(yc2Var);
                    }
                    yc2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    yc2Var.u2 = true;
                    yc2Var.y2 = b;
                    yc2Var.x0();
                }
                yc2Var.a0(z);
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
        yc2 yc2Var;
        boolean z;
        sc2 sc2Var;
        int i;
        ll8 ll8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        yc2 yc2Var2 = this.a;
        q96 q96Var = yc2Var2.u4;
        int[] iArr2 = yc2Var2.N2;
        int[] iArr3 = yc2Var2.L2;
        Drawable[] drawableArr = yc2Var2.J2;
        ArrayList arrayList = yc2Var2.Q4;
        a87 a87Var = yc2Var2.Q5;
        int i6 = 0;
        if (a87Var.T == 0 && (((!yc2Var2.Z4 && !yc2Var2.b5) || a87Var.C4()) && !arrayList.isEmpty())) {
            a87 a87Var2 = yc2Var2.Q5;
            if (a87Var2.D == 17 && a87Var2.p4()) {
                int x = (int) motionEvent.getX();
                int P1 = (int) yc2Var2.P1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((yc2Var2.i5 == -1 && !yc2Var2.q5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    if (yc2Var2.t5 != -1) {
                        yc2Var2.playSoundEffect(0);
                        if (yc2Var2.Q5 != null && (sc2Var = yc2Var2.fb) != null && yc2Var2.t5 == 0) {
                            sc2Var.q2(yc2Var2);
                        }
                        yc2Var2.t5 = -1;
                        h();
                        return false;
                    }
                    if (yc2Var2.y5) {
                        yc2Var2.playSoundEffect(0);
                        yc2Var2.G0();
                        yc2Var2.y5 = false;
                        h();
                        return false;
                    }
                    if (yc2Var2.q5) {
                        yc2Var2.playSoundEffect(0);
                        yc2Var2.G0();
                        yc2Var2.q5 = false;
                        yc2Var2.t5 = -1;
                        h();
                        return false;
                    }
                    u96 u96Var = yc2Var2.r4;
                    if (u96Var != null) {
                        CharacterStyle characterStyle = u96Var.i;
                        if (characterStyle instanceof URLSpan) {
                            yc2Var2.fb.M(yc2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(yc2Var2);
                        }
                        yc2Var2.i3(4);
                        return false;
                    }
                    if (yc2Var2.i5 == -1) {
                        return false;
                    }
                    yc2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        xc2 xc2Var = (xc2) arrayList.get(yc2Var2.i5);
                        ImageReceiver imageReceiver = xc2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = xc2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = xc2Var.s.unshuffled_index;
                        sc2 sc2Var2 = yc2Var2.fb;
                        if (sc2Var2 != null) {
                            sc2Var2.m(yc2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (yc2Var2.Q5.r1) {
                        Toast.makeText(yc2Var2.getContext(), ve6.M0(yc2Var2.Q5.C4() ? 2131748239 : 2131748237, null), 1).show();
                    } else {
                        xc2 xc2Var2 = (xc2) arrayList.get(yc2Var2.i5);
                        TLRPC.PollAnswer pollAnswer2 = xc2Var2.s;
                        if (yc2Var2.W4 || yc2Var2.X4) {
                            new ArrayList().add(pollAnswer2);
                            yc2Var2.fb.t0(yc2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                yc2Var = yc2Var2;
                                yc2Var2.fb.b1(yc2Var, arrayList2, xc2Var2.j, gl.M(50.0f) + xc2Var2.a, yc2Var2.hb + xc2Var2.b);
                            } else {
                                TLRPC.Poll poll = yc2Var2.j5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = yc2Var2.i5;
                                    yc2Var2.d5 = i8;
                                    yc2Var2.Z4 = true;
                                    yc2Var2.h5 = 0.0f;
                                    yc2Var2.f5 = true;
                                    yc2Var2.e5 = 360.0f;
                                    yc2Var2.g5 = false;
                                    if (xc2Var2.t != null) {
                                        yc2Var2.P3(i8, true);
                                    } else {
                                        yc2Var2.a5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        yc2Var = yc2Var2;
                                        yc2Var2.fb.b1(yc2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = yc2Var2.Q5.x1.contains(pollAnswer2);
                                    a87 a87Var3 = yc2Var2.Q5;
                                    if (contains) {
                                        a87Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        yc2Var2.f7[yc2Var2.i5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        a87Var3.x1.add(pollAnswer2);
                                        yc2Var2.f7[yc2Var2.i5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            yc2Var2 = yc2Var;
                        }
                    }
                    yc2Var2.i5 = -1;
                    yc2Var2.invalidate();
                    return false;
                }
                yc2Var2.i5 = -1;
                yc2Var2.q5 = false;
                yc2Var2.t5 = -1;
                yc2Var2.y5 = false;
                yc2Var2.i3(4);
                int i9 = yc2Var2.w5;
                if (i9 != -1 && yc2Var2.x5 != -1 && Math.abs(x - i9) < gl.M(20.0f) && Math.abs(P1 - yc2Var2.x5) < gl.M(20.0f)) {
                    yc2Var2.y5 = true;
                    h();
                    yc2Var2.invalidate();
                    return true;
                }
                if (yc2Var2.r5 && (i4 = yc2Var2.o5) != -1 && x >= i4 && x <= gl.M(40.0f) + i4 && P1 >= (i5 = yc2Var2.p5) && P1 <= gl.M(40.0f) + i5) {
                    yc2Var2.q5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(yc2Var2.o5 - gl.M(8.0f), yc2Var2.p5 - gl.M(8.0f), gl.M(32.0f) + yc2Var2.o5, gl.M(32.0f) + yc2Var2.p5);
                        drawableArr[0].setHotspot(x, P1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    yc2Var2.invalidate();
                    return true;
                }
                if (yc2Var2.Q5.M0) {
                    h();
                    yc2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    xc2 xc2Var3 = (xc2) arrayList.get(i10);
                    int M = (xc2Var3.b + yc2Var2.hb) - gl.M(13.0f);
                    StaticLayout staticLayout = xc2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = xc2Var3.m;
                        if (f >= f2) {
                            float f3 = P1;
                            float f4 = xc2Var3.n;
                            if (f3 >= f4 && !yc2Var2.Q5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = P1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= xc2Var3.p.getHeight()) {
                                    int lineForVertical = xc2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = xc2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = xc2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + xc2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) xc2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof gdc) || gdc.h) && !gl.B1())) {
                                            u96 u96Var2 = yc2Var2.r4;
                                            if (u96Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    ae4.g(e, z2);
                                                    i3 = xc2Var3.a;
                                                    if (x >= i3) {
                                                        if (P1 > gl.M(26.0f) + M + xc2Var3.c) {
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
                                                    ae4.g(e, z2);
                                                    i3 = xc2Var3.a;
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
                                            q96Var.l(u96Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            ysb ysbVar = yc2Var2.dc;
                                            float[] fArr = yc2.Jd;
                                            u96 u96Var3 = new u96(clickableSpan, ysbVar, f, f3, 0);
                                            yc2Var2.r4 = u96Var3;
                                            u96Var3.d(ctb.v0(yc2Var2.Q5.O3() ? ctb.Dc : ctb.Ce, yc2Var2.dc));
                                            yc2Var2.y0 = i10;
                                            yc2Var2.v4 = 4;
                                            yc2Var2.u();
                                            try {
                                                j96 b = yc2Var2.r4.b();
                                                int[] Z1 = yc2.Z1(spannable, yc2Var2.r4.i);
                                                b.d(xc2Var3.p, Z1[i], 0.0f);
                                                xc2Var3.p.getSelectionPath(Z1[i], Z1[1], b);
                                            } catch (Exception e4) {
                                                ae4.g(e4, true);
                                            }
                                            q96Var.a(yc2Var2.r4, 4);
                                            try {
                                                yc2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                ae4.g(e, z2);
                                                i3 = xc2Var3.a;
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
                    i3 = xc2Var3.a;
                    if (x >= i3 && x <= (i3 + yc2Var2.b7) - gl.M(31.0f) && P1 >= M) {
                        if (P1 > gl.M(26.0f) + M + xc2Var3.c) {
                            yc2Var2.i5 = i10;
                            zl8 zl8Var = xc2Var3.x;
                            boolean z5 = (zl8Var == null || !zl8Var.h || x <= (xc2Var3.a + yc2Var2.b7) - gl.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                xc2Var3.w.setHotspot(x, P1);
                                xc2Var3.w.setState(iArr2);
                                yc2Var2.invalidate();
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
                if (!z4 && this.s && (ll8Var = this.l) != null) {
                    rf0 rf0Var = ll8Var.a;
                    if (ll8Var.getBounds().contains(x, P1)) {
                        rf0Var.setHotspot(x, P1);
                        rf0Var.setState(ll8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    yc2Var2.t5 = i2;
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
        bm8 bm8Var;
        bm8 bm8Var2;
        yc2 yc2Var = this.a;
        a87 a87Var = yc2Var.Q5;
        if (a87Var != null && a87Var.D == 17 && !a87Var.n4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) yc2Var.P1(motionEvent);
            bm8 bm8Var3 = this.m;
            if (bm8Var3 != null) {
                if (bm8Var3.Y && bm8Var3.a.f && bm8Var3.L.e(x - bm8Var3.M, P1 - bm8Var3.N, action)) {
                    if (action == 0) {
                        yc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    yc2Var.g1 = true;
                    yc2Var.invalidate();
                    return true;
                }
                bm8 bm8Var4 = this.m;
                if ((bm8Var4.Y || bm8Var4.X) && bm8Var4.k(x, P1, action)) {
                    yc2Var.g1 = true;
                    yc2Var.invalidate();
                    return true;
                }
            }
            if (yc2Var.Q5.L0 && (bm8Var2 = this.n) != null) {
                if (bm8Var2.Y && bm8Var2.a.f && bm8Var2.L.e(x - bm8Var2.M, P1 - bm8Var2.N, action)) {
                    if (action == 0) {
                        yc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    yc2Var.g1 = true;
                    yc2Var.invalidate();
                    return true;
                }
                bm8 bm8Var5 = this.n;
                if ((bm8Var5.Y || bm8Var5.X) && bm8Var5.k(x, P1, action)) {
                    yc2Var.g1 = true;
                    yc2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                bm8 bm8Var6 = this.m;
                if (bm8Var6 != null && bm8Var6.T && bm8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    yc2Var.invalidate();
                    return true;
                }
                if (yc2Var.Q5.L0 && (bm8Var = this.n) != null && bm8Var.T && bm8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    yc2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                yc2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    bm8 bm8Var7 = this.m;
                    ImageReceiver imageReceiver = bm8Var7.b;
                    TLRPC.MessageMedia messageMedia = bm8Var7.U;
                    sc2 sc2Var = yc2Var.fb;
                    if (sc2Var != null) {
                        sc2Var.m(yc2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    bm8 bm8Var8 = this.n;
                    ImageReceiver imageReceiver2 = bm8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = bm8Var8.U;
                    sc2 sc2Var2 = yc2Var.fb;
                    if (sc2Var2 != null) {
                        sc2Var2.m(yc2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                yc2Var.invalidate();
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
        yc2 yc2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = yc2Var.f7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = yc2Var.f7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new vc0(yc2Var.a6, yc2Var, gl.M(16.0f), gl.M(7.0f), gl.O(1.0f));
                return;
            }
            return;
        }
        yc2Var.f7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = yc2Var.f7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, yc2Var.dc, yc2Var);
            yc2Var.f7[i3].k(false);
            yc2Var.f7[i3].j(true);
            yc2Var.f7[i3].d(9);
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
        yc2 yc2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f4;
        fd2 fd2Var;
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
        z67 z67Var;
        pm8 pm8Var;
        gn gnVar;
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
        zl8 zl8Var;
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
        yc2 yc2Var2 = this.a;
        ArrayList arrayList3 = yc2Var2.Q4;
        int[] iArr2 = yc2Var2.L2;
        Drawable[] drawableArr2 = yc2Var2.J2;
        RectF rectF3 = yc2Var2.c4;
        fd2 fd2Var2 = yc2Var2.vb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (yc2Var2.Q5.O3()) {
            a2 = yc2Var2.a2(ctb.Wc);
            a22 = yc2Var2.a2(yc2Var2.A2() ? ctb.ec : ctb.jc);
            a23 = yc2Var2.a2(ctb.Yc);
        } else {
            a2 = yc2Var2.a2(ctb.Vc);
            a22 = yc2Var2.a2(yc2Var2.A2() ? ctb.fe : ctb.ee);
            a23 = yc2Var2.a2(ctb.Xc);
        }
        ctb.O2.setColor(a2);
        TextPaint textPaint = ctb.P2;
        textPaint.linkColor = a23;
        textPaint.setColor(a2);
        ctb.M2.setColor(a2);
        ctb.T2.setColor(a22);
        ctb.F2.setColor(a22);
        ctb.I2.setColor(a22);
        canvas4.save();
        int i37 = yc2Var2.Q5.L0 ? this.g : 0;
        if (fd2Var2.i3) {
            float f18 = i37;
            f = gl.S1(fd2Var2.h3 ? this.g : 0.0f, f18, fd2Var2.L1);
            float f19 = f - f18;
            canvas4.translate(0.0f, f19);
            f2 = f19;
        } else {
            f = i37;
            f2 = 0.0f;
        }
        float f20 = f2;
        if (fd2Var2.G2) {
            int i38 = yc2Var2.hb;
            i = a2;
            i2 = a22;
            f3 = 0.0f;
            canvas4.translate(0.0f, gl.V1(fd2Var2.L1, fd2Var2.H2, i38) + (-i38));
        } else {
            i = a2;
            i2 = a22;
            if (fd2Var2.u2) {
                float f21 = yc2Var2.hb;
                float f22 = fd2Var2.L1;
                float A = of4.A(1.0f, f22, fd2Var2.v2, f21 * f22);
                if (yc2Var2.Q5.m5()) {
                    A -= yc2Var2.hb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, A);
            } else {
                f3 = 0.0f;
            }
        }
        if (fd2Var2.x0) {
            canvas4.translate(f3, fd2Var2.k0);
        }
        if (yc2Var2.Q5.O3()) {
            M = gl.M(11.0f) + (yc2Var2.d7 - yc2Var2.b7);
        } else {
            M = yc2Var2.Y6 ? gl.M(91.0f) : yc2Var2.b3() ? gl.M(68.0f) : gl.M(20.0f);
        }
        boolean z = fd2Var2.x0;
        if (z) {
            M += fd2Var2.h0;
        }
        float f23 = M;
        float f24 = yc2Var2.b7;
        if (z) {
            f24 += fd2Var2.i0 - fd2Var2.h0;
        }
        float f25 = f24;
        int M3 = (int) (f23 - gl.M(9.0f));
        float f26 = f23 + f25;
        int M4 = (int) (f26 - gl.M(22.0f));
        if (f > gl.M(8.0f)) {
            if (yc2Var2.n8 == null) {
                yc2Var2.n8 = new tf9(yc2Var2);
            }
            RectF rectF4 = gl.P;
            rectF4.set(0.0f, gl.M(5.0f), f25 - gl.M(33.0f), f - gl.M(3.0f));
            rectF4.offset(f23 + gl.M(1.0f), ((((gl.M(10.0f) + yc2Var2.hb) + this.q) + yc2Var2.u3) + i37) - f);
            yc2Var2.n8.a(yc2Var2.Q5, yc2Var2.wa, yc2Var2.xa, yc2Var2.dc, 3);
            int i39 = a23;
            i5 = i37;
            int i40 = i2;
            iArr = iArr2;
            drawableArr = drawableArr2;
            i4 = M4;
            j = j4;
            int i41 = i;
            yc2Var2.n8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
            canvas4 = canvas;
            yc2Var2.n8.f(canvas4, rectF4, 1.0f);
            if (yc2Var2.q3 != null) {
                int color = ctb.a3.getColor();
                ctb.a3.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                bm8 bm8Var = this.n;
                if (bm8Var != null && bm8Var.T) {
                    int M5 = gl.M(10.0f) + ((int) rectF4.left);
                    int M6 = (((int) (rectF4.top + (this.g - gl.M(8.0f)))) - this.f) - gl.M(8.0f);
                    this.n.setBounds(M5, M6, this.e + M5, this.f + M6);
                    this.n.b(yc2Var2.Q5.N3());
                    bm8 bm8Var2 = this.n;
                    yc2Var2.a2(yc2Var2.Q5.N3() ? ctb.Ec : ctb.Ze);
                    spb spbVar = bm8Var2.r;
                    if (spbVar != null) {
                        spbVar.m(i41);
                    }
                    spb spbVar2 = bm8Var2.s;
                    if (spbVar2 != null) {
                        spbVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = ctb.Y2.getColor();
                    ctb.Y2.setColor(yc2Var2.n8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + gl.M(10.0f), rectF4.top + gl.M(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    ctb.Y2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != yc2Var2.n8.h()) {
                            this.i = yc2Var2.n8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        yc2Var2.w5 = ((int) rectF4.right) - gl.M(16.33f);
                        yc2Var2.x5 = gl.M(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, yc2Var2.w5, yc2Var2.x5);
                        int A2 = pp1.A(2, yc2Var2.w5, this.h);
                        int y = pp1.y(2, yc2Var2.x5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(A2, y, drawable.getIntrinsicWidth() + A2, this.h.getIntrinsicHeight() + y);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                ctb.b3.setColor(ctb.a3.getColor());
                ctb.b3.linkColor = i39;
                float M7 = rectF4.left + gl.M(10.0f);
                yc2Var2.u5 = M7;
                float M8 = rectF4.top + gl.M(25.0f);
                yc2Var2.v5 = M8;
                y77 y77Var = yc2Var2.q3;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                fd2Var = fd2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                yc2Var2.f1(M7, M8, canvas, y77Var.e, y77Var.d, true, 1.0f, true, false, false, true);
                float M9 = rectF4.left + gl.M(10.0f);
                float M10 = rectF4.top + gl.M(25.0f);
                y77 y77Var2 = yc2Var2.q3;
                yc2Var2.I0(M9, M10, canvas, y77Var2.e, yc2Var2.Ra, true, 1.0f, y77Var2.d, true);
                yc2Var = yc2Var2;
                canvas4 = canvas;
                canvas4.restore();
                ctb.a3.setColor(color);
            } else {
                f4 = 1.0f;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                fd2Var = fd2Var2;
                i = i41;
                arrayList = arrayList3;
                yc2Var = yc2Var2;
            }
        } else {
            i3 = M3;
            i4 = M4;
            j = j4;
            i5 = i37;
            yc2Var = yc2Var2;
            drawableArr = drawableArr2;
            rectF = rectF3;
            i6 = i2;
            f4 = 1.0f;
            fd2Var = fd2Var2;
            arrayList = arrayList3;
            iArr = iArr2;
        }
        if (yc2Var.o2 != null) {
            canvas4.save();
            canvas4.translate(f23 + yc2Var.getExtraTextX(), gl.M(15.0f) + yc2Var.hb + this.q + yc2Var.u3 + i5);
            int alpha = ctb.O2.getAlpha();
            if (fd2Var.l3 != null) {
                ctb.O2.setAlpha((int) (fd2Var.L1 * alpha));
            }
            yc2Var.o2.draw(canvas4);
            StaticLayout staticLayout2 = yc2Var.o2;
            gm.drawAnimatedEmojis(canvas4, staticLayout2, yc2Var.Qa, 0.0f, null, 0.0f, 0.0f, 0.0f, fd2Var.l3 != null ? fd2Var.L1 : f4, yc2Var.L1(1, staticLayout2.getPaint().getColor()));
            if (fd2Var.l3 != null) {
                ctb.O2.setAlpha(alpha);
            }
            int height = yc2Var.o2.getHeight();
            if (fd2Var.l3 != null) {
                ctb.O2.setAlpha((int) ((f4 - fd2Var.L1) * alpha));
                fd2Var.l3.draw(canvas4);
                ctb.O2.setAlpha(alpha);
                StaticLayout staticLayout3 = fd2Var.l3;
                gm.drawAnimatedEmojis(canvas4, staticLayout3, fd2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - fd2Var.L1, yc2Var.L1(1, staticLayout3.getPaint().getColor()));
                i7 = gl.V1(fd2Var.L1, fd2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        bm8 bm8Var3 = this.m;
        if (bm8Var3 == null || !bm8Var3.T) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int M11 = (gl.M(yc2Var.hb > 0 ? 11.0f : 5.0f) + yc2Var.hb) - ((int) f20);
            f5 = f23;
            int M12 = gl.M(2.0f) + (((int) f5) - gl.M(9.0f));
            this.m.setBounds(M12, M11, this.o + M12, this.p + M11);
            this.m.b(yc2Var.Q5.N3());
            bm8 bm8Var4 = this.m;
            yc2Var.a2(yc2Var.Q5.N3() ? ctb.Ec : ctb.Ze);
            spb spbVar3 = bm8Var4.r;
            i9 = i;
            if (spbVar3 != null) {
                spbVar3.m(i9);
            }
            spb spbVar4 = bm8Var4.s;
            i8 = i6;
            if (spbVar4 != null) {
                spbVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int M13 = gl.M(20.0f) + i7 + yc2Var.hb + this.q + yc2Var.u3 + i5;
        if (yc2Var.e3 != null) {
            canvas4.save();
            canvas4.translate(yc2Var.g3 + f5 + yc2Var.getExtraTextX(), M13);
            yc2Var.e3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia n1 = a87.n1(yc2Var.Q5.k);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                if (!tL_messageMediaPoll.poll.quiz || (!(yc2Var.W4 || yc2Var.X4 || yc2Var.Y4 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    yc2Var.o5 = -1;
                } else {
                    Drawable b2 = yc2Var.b2(yc2Var.Q5.O3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (yc2Var.Z4) {
                        b2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        b2.setAlpha(nr7.d4);
                    }
                    yc2Var.o5 = (int) (((f26 - gl.M(23.0f)) - b2.getIntrinsicWidth()) - gl.M(8.0f));
                    yc2Var.p5 = M13 - gl.M(6.0f);
                    int w = pp1.w(2, yc2Var.o5, b2);
                    f7 = 0.3f;
                    int i42 = pp1.i(2, yc2Var.p5, b2);
                    i10 = 2;
                    if (yc2Var.r5) {
                        float f27 = yc2Var.s5;
                        if (f27 < f4) {
                            f6 = 2.0f;
                            f17 = rn.a.getInterpolation(f27);
                            int intrinsicWidth = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                            int intrinsicHeight = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                            b2.setBounds(w - intrinsicWidth, i42 - intrinsicHeight, w + intrinsicWidth, i42 + intrinsicHeight);
                            b2.draw(canvas4);
                        }
                    }
                    f6 = 2.0f;
                    f17 = yc2Var.s5;
                    int intrinsicWidth2 = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                    b2.setBounds(w - intrinsicWidth2, i42 - intrinsicHeight2, w + intrinsicWidth2, i42 + intrinsicHeight2);
                    b2.draw(canvas4);
                }
            } else {
                f6 = 2.0f;
                f7 = 0.3f;
                i10 = 2;
                yc2Var.o5 = -1;
            }
            if (this.I == null || yc2Var.j6) {
                r12 = 0;
            } else {
                r12 = 0;
                int ceil = (int) Math.ceil(yc2Var.e3.getLineLeft(0));
                int i43 = yc2Var.g3;
                if (i43 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(yc2Var.e3.getLineWidth(0))) + f5 + gl.M(7.0f) + yc2Var.getExtraTextX();
                } else {
                    if (i43 != 0) {
                        M2 = (i43 + f5) - gl.M(23.0f);
                        extraTextX = yc2Var.getExtraTextX();
                    } else {
                        M2 = (ceil + f5) - gl.M(23.0f);
                        extraTextX = yc2Var.getExtraTextX();
                    }
                    f16 = M2 - extraTextX;
                }
                if (yc2Var.c5 && this.C) {
                    vc0 vc0Var = this.I;
                    boolean z2 = yc2Var.b5;
                    float f28 = this.r;
                    if (z2) {
                        f28 = (f4 - f28) / f7;
                    }
                    vc0Var.setAlpha((int) (aze.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(nr7.d4);
                }
                this.I.setBounds((int) f16, M13 - gl.M(1.0f), (int) (this.I.c.d.f.a + f16), gl.M(16.0f) + (M13 - gl.M(1.0f)));
                vc0 vc0Var2 = this.I;
                Paint paint = yc2Var.L6.c;
                vc0Var2.c(canvas4);
            }
        } else {
            f6 = 2.0f;
            r12 = 0;
            f7 = 0.3f;
            i10 = 2;
        }
        if (((yc2Var.X4 || yc2Var.W4 || yc2Var.Y4) && !yc2Var.Z4) || (poll2 = yc2Var.j5) == null || !poll2.quiz || poll2.close_period == 0 || !yc2Var.j6) {
            i11 = i9;
            i12 = i8;
            f8 = 13.0f;
            i13 = -1;
            j2 = j;
        } else {
            i12 = i8;
            long max = Math.max(0L, (yc2Var.j5.close_date * 1000) - ConnectionsManager.getInstance(yc2Var.a6).getCurrentTimeMillis());
            i11 = i9;
            if (this.z != null) {
                f15 = 1000.0f;
            } else {
                f15 = 1000.0f;
            }
            this.z = gl.i0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(ctb.T2.measureText(r6));
            this.y = max;
            if (max <= 0 && !yc2Var.X4) {
                if (yc2Var.Q5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    yc2Var.Q5.w0 = 0L;
                }
                yc2Var.fb.g2();
            }
            int M14 = (yc2Var.L6.getBounds().right - this.A) - gl.M(yc2Var.Q5.O3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                ctb.T2.setColor(yc2Var.a2(yc2Var.Q5.O3() ? ctb.ha : ctb.ga));
            }
            if (this.B) {
                ctb.T2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, M14, gl.M(11.0f) + M13, ctb.T2);
            ctb.Z1.setColor(ctb.T2.getColor());
            int v = mm9.v(13.0f, this.A, M14);
            int M15 = gl.M(5.1f);
            int M16 = gl.M(6.0f) + M13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(v - M15, M16 - M15, v + M15, M15 + M16);
                float min = (max / (Math.min(60, yc2Var.j5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, ctb.Z1);
                yc2Var.m5.a(min, yc2Var.Z4 ? 1.0f - this.r : 1.0f, canvas, ctb.Z1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(v, M16, M15, ctb.Z1);
            }
            if (max > 60000 || this.H != 0.0f) {
                ctb.Z1.setAlpha((int) (this.H * 255.0f));
                float f30 = v;
                canvas4.drawLine(f30 - (gl.M(2.1f) * this.H), M16 - gl.M(7.5f), (gl.M(2.1f) * this.H) + f30, M16 - gl.M(7.5f), ctb.Z1);
                float f31 = M16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (gl.M(3.0f) * this.H), f30, f31, ctb.Z1);
                if (max <= 60000) {
                    j2 = j;
                    float f32 = this.H - (j2 / 180.0f);
                    this.H = f32;
                    if (f32 < 0.0f) {
                        this.H = 0.0f;
                    }
                    yc2Var.invalidate();
                }
            }
            j2 = j;
            yc2Var.invalidate();
        }
        if (drawableArr[r12] != null && ((i36 = iArr[r12]) == 1 || i36 == 3)) {
            if (i36 == 3) {
                canvas4.save();
                float f33 = yc2Var.s5;
                canvas4.scale(f33, f33, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
                canvas4.restore();
            }
        }
        boolean C4 = yc2Var.Q5.C4();
        TLRPC.Poll poll3 = yc2Var.j5;
        boolean z3 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z4 = (C4 && yc2Var.Q5.q()) ? true : r12;
        boolean z5 = (yc2Var.W4 && !this.w && this.v) ? true : r12;
        if (!this.C || z5) {
            f9 = 255.0f;
        } else {
            boolean z6 = yc2Var.b5;
            float f34 = this.r;
            if (z6) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i44 = (int) f9;
        int max2 = Math.max(yc2Var.S4, (int) r12);
        while (true) {
            int i45 = yc2Var.T4;
            if (i45 == i13) {
                i45 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i45, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            xc2 xc2Var = (xc2) arrayList4.get(max2);
            xc2Var.a = (int) f5;
            int i46 = xc2Var.b;
            int i47 = xc2Var.c;
            if (xc2Var.A != null) {
                i46 = gl.V1(fd2Var.L1, xc2Var.C, i46);
                i47 = gl.V1(fd2Var.L1, xc2Var.D, i47);
            }
            int i48 = i47;
            TLRPC.TodoItem todoItem = xc2Var.t;
            if ((todoItem == null || todoItem.id != yc2Var.c6) && (((bArr = yc2Var.e6) == null || Arrays.equals(xc2Var.s.option, bArr)) && ((pollAnswer = xc2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, yc2Var.d6)))) {
                canvas4.save();
                int i49 = i12;
                int p1 = ctb.p1(0.12f, i49);
                if (xc2Var.v != p1) {
                    rf0 rf0Var = xc2Var.w;
                    xc2Var.v = p1;
                    i18 = i44;
                    ctb.F1(rf0Var, p1, false);
                } else {
                    i18 = i44;
                }
                long j5 = j2;
                xc2Var.w.setBounds((int) (f5 - gl.M(8.0f)), (yc2Var.hb + i46) - gl.M(f8), (int) (f26 - gl.M(23.0f)), gl.M(f8) + yc2Var.hb + i46 + i48);
                xc2Var.w.draw(canvas4);
                canvas4.restore();
                zl8 zl8Var2 = xc2Var.x;
                if (zl8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    zl8Var2.setBounds(i19, (yc2Var.hb + i46) - gl.M(f8), i21, gl.M(f8) + yc2Var.hb + i46 + i48);
                    i20 = i11;
                    xc2Var.x.k(i20);
                    zl8 zl8Var3 = xc2Var.x;
                    Paint paint2 = yc2Var.L6.c;
                    zl8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                xc2Var.m = gl.M(z4 ? 48.0f : 35.0f) + f5;
                xc2Var.n = yc2Var.hb + i46;
                canvas4.translate(gl.M(z4 ? 48.0f : 35.0f) + f5, i46 + yc2Var.hb);
                if (fd2Var.x0) {
                    canvas4.translate(0.0f, fd2Var.k0);
                }
                int alpha2 = ctb.P2.getAlpha();
                if (xc2Var.A != null) {
                    i22 = alpha2;
                    ctb.P2.setAlpha((int) (alpha2 * fd2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (C4 && z4 && xc2Var.q != null && (checkBoxBase2 = yc2Var.f7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-gl.M(7.66f)) * progress);
                    xc2Var.n = ((-gl.M(7.66f)) * progress) + xc2Var.n;
                }
                if (max2 == yc2Var.y0 && yc2Var.u4.h(canvas4, 4)) {
                    yc2Var.invalidate();
                }
                if (xc2Var.o && (zl8Var = xc2Var.x) != null) {
                    canvas4.translate(-zl8Var.d(gl.M(7.0f)), 0.0f);
                }
                xc2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = xc2Var.p;
                cm cmVar = xc2Var.r;
                if (xc2Var.A != null) {
                    int i50 = i20;
                    f12 = fd2Var.L1;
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
                gm.drawAnimatedEmojis(canvas, staticLayout4, cmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, yc2Var.L1(1, staticLayout4.getPaint().getColor()));
                if (xc2Var.A != null) {
                    ctb.P2.setAlpha((int) ((1.0f - fd2Var.L1) * i51));
                    xc2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = xc2Var.A;
                    gm.drawAnimatedEmojis(canvas, staticLayout5, xc2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - fd2Var.L1, yc2Var.L1(1, staticLayout5.getPaint().getColor()));
                    ctb.P2.setAlpha(i51);
                }
                canvas.restore();
                if (C4 && z4 && xc2Var.q != null && (checkBoxBase = yc2Var.f7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        spb spbVar5 = xc2Var.q;
                        spbVar5.p = f25 - gl.M(8.0f);
                        spbVar5.c(0.0f, (xc2Var.q.h() / f6) + (xc2Var.p.getHeight() - gl.M(6.0f)), progress2, i49, canvas);
                        i29 = i49;
                        canvas2 = canvas;
                        ctb.P2.setAlpha(i51);
                        if (!C4 || ((!yc2Var.W4 || (!this.w && this.v)) && !yc2Var.X4 && !yc2Var.Y4 && ((!this.x || (this.v && !this.w)) && (!this.C || z5)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = yc2Var.j5;
                            if (poll4 == null || !poll4.quiz) {
                                ctb.S1.setColor(yc2Var.a2(yc2Var.Q5.O3() ? ctb.qc : ctb.oe));
                            } else {
                                boolean z7 = xc2Var.l;
                                a87 a87Var = yc2Var.Q5;
                                int i52 = z7 ? a87Var.O3() ? ctb.fa : ctb.ea : a87Var.O3() ? ctb.ha : ctb.ga;
                                if (!yc2Var.L6.l() || ctb.d1(i52)) {
                                    ctb.S1.setColor(yc2Var.a2(i52));
                                } else {
                                    ctb.S1.setColor(yc2Var.a2(yc2Var.Q5.O3() ? ctb.qc : ctb.oe));
                                }
                            }
                            if (this.C && !z5) {
                                float f35 = i28;
                                ctb.M2.setAlpha((int) ((ctb.M2.getAlpha() / 255.0f) * f35));
                                ctb.S1.setAlpha((int) (f35 * (ctb.S1.getAlpha() / 255.0f)));
                            }
                            boolean z8 = xc2Var.i || xc2Var.k || ((poll = yc2Var.j5) != null && poll.quiz && xc2Var.l && (yc2Var.W4 || yc2Var.X4 || yc2Var.Y4 || (this.x && (!this.v || this.w))));
                            int i53 = xc2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(aze.b((int) Math.ceil(((xc2Var.d - i53) * this.r) + i53), 0, 100)));
                            float ceil2 = (-gl.M(6.5f)) - ((int) Math.ceil(ctb.M2.measureText(format)));
                            float M17 = gl.M(14.0f);
                            if (!z8 || (staticLayout = xc2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = yc2Var.U4;
                                    canvas2.drawText(format, ceil2, M17 + f14, ctb.M2);
                                    int M18 = yc2Var.b7 - gl.M(76.0f);
                                    float f36 = xc2Var.h;
                                    float f37 = ((xc2Var.g - f36) * this.r) + f36;
                                    if (z5) {
                                        int color3 = ctb.S1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float M19 = M18 - (this.u ? gl.M(37.33f) : 0);
                                        i35 = i25;
                                        ctb.S1.setColor(yn2.o(i35, (alpha3 << 4) / nr7.d4));
                                        float f38 = f37 * M19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - gl.M(f6), 0.0f), gl.M(6.0f) + i48, M19, gl.M(11.0f) + i48);
                                        canvas2.drawRoundRect(rectF2, gl.M(f6), gl.M(f6), ctb.S1);
                                        ctb.S1.setColor(color3);
                                        rectF2.set(0.0f, gl.M(6.0f) + i48, f38, gl.M(11.0f) + i48);
                                        canvas2.drawRoundRect(rectF2, gl.M(f6), gl.M(f6), ctb.S1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z8) {
                                        i25 = i35;
                                    } else {
                                        float M20 = rectF2.left - gl.M(15.5f);
                                        float centerY = rectF2.centerY() + yc2Var.U4;
                                        float M21 = gl.M(7.0f);
                                        float M22 = gl.M(z3 ? 4.5f : 7.0f);
                                        float f39 = M20 - M21;
                                        float f40 = centerY - M21;
                                        float f41 = M20 + M21;
                                        float f42 = centerY + M21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = yc2Var.j5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || xc2Var.l) ? ctb.K4[yc2Var.Q5.O3() ? 1 : 0] : ctb.L4[yc2Var.Q5.O3() ? 1 : 0];
                                        tf0.t(drawable2, M20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (yc2Var.rd == null) {
                                            Paint paint3 = new Paint(1);
                                            yc2Var.rd = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        yc2Var.rd.setColor(ctb.S1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, M22, M22, yc2Var.rd);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, M17 + f14, ctb.M2);
                            int M182 = yc2Var.b7 - gl.M(76.0f);
                            float f362 = xc2Var.h;
                            float f372 = ((xc2Var.g - f362) * this.r) + f362;
                            if (z5) {
                            }
                            if (z8) {
                            }
                        }
                        if (!C4 || (!(yc2Var.W4 || yc2Var.X4 || yc2Var.Y4 || (this.x && (!this.v || this.w))) || z5 || this.C)) {
                            if (yc2Var.A2()) {
                                ctb.a2.setColor(yc2Var.a2(yc2Var.Q5.O3() ? ctb.rc : ctb.pe));
                            } else {
                                ctb.a2.setColor(yc2Var.a2(yc2Var.Q5.O3() ? ctb.sc : ctb.qe));
                            }
                            if (this.C && !z5) {
                                ctb.a2.setAlpha((int) ((255 - i28) * (ctb.a2.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-gl.M(f6), gl.M(f8) + i48, f25 - gl.M(z4 ? 71.0f : 58.0f), gl.M(f8) + i48, ctb.a2);
                            if (C4) {
                                if (yc2Var.Z4) {
                                    i31 = i24;
                                    if (i31 != yc2Var.d5 || z5) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (yc2Var.Q5.O3()) {
                                                ctb.X1.setColor(yc2Var.a2(yc2Var.A2() ? ctb.Lb : ctb.Kb));
                                            } else {
                                                ctb.X1.setColor(yc2Var.a2(yc2Var.A2() ? ctb.sd : ctb.rd));
                                            }
                                            if (this.C && !z5) {
                                                ctb.X1.setAlpha((int) ((255 - i28) * (ctb.X1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -gl.M(z4 ? 35.0f : 22.0f);
                                            float M23 = gl.M(9.0f);
                                            float M24 = gl.M(z3 ? 8.0f : 8.5f);
                                            if (z3) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - M24, M23 - M24, f43 + M24, M24 + M23, gl.M(4.0f), gl.M(4.0f), ctb.X1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, M23, M24, ctb.X1);
                                                if (!z5) {
                                                }
                                            }
                                            int M25 = gl.M(z3 ? 8.0f : 8.5f);
                                            i32 = ctb.k7;
                                            if (yc2Var.Q5.O3() && yc2Var.a2(i32) == -1) {
                                                i32 = ctb.rb;
                                            }
                                            yc2Var.f7[i24].h(-1, yc2Var.Q5.O3() ? ctb.qc : ctb.oe, i32);
                                            i33 = M25 / 2;
                                            yc2Var.f7[i24].e((-gl.M(z4 ? 35.0f : 22.0f)) - i33, gl.M(9.0f) - i33, M25, M25);
                                            yc2Var.f7[i24].i(z3 ? gl.M(5.0f) : 0.0f);
                                            yc2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                                            yc2Var.f7[i24].a(canvas3);
                                            if (xc2Var.t != null && xc2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = yc2Var.f7[i24].getProgress();
                                                float S1 = gl.S1(0.5f, 1.0f, progress3);
                                                xc2Var.z.i0(gl.M(8.0f) + ((-gl.M(!z4 ? 35.0f : 22.0f)) - i33), gl.M(9.0f) - (gl.M(20.0f) / 2), gl.M(20.0f), gl.M(20.0f));
                                                ImageReceiver imageReceiver = xc2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), xc2Var.z.x(), nr7.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = xc2Var.z;
                                                canvas4.scale(S1, S1, imageReceiver2.L0, imageReceiver2.s());
                                                xc2Var.z.setAlpha(progress3);
                                                xc2Var.z.g(canvas4);
                                                canvas4.restore();
                                                canvas4.drawCircle(-gl.M(z4 ? 35.0f : 22.0f), gl.M(9.0f), gl.M(11.0f), this.J);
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
                                        ctb.X1.setColor(yc2Var.a2(yc2Var.Q5.O3() ? ctb.qc : ctb.oe));
                                        if (this.C && !z5) {
                                            ctb.X1.setAlpha((int) ((255 - i28) * (ctb.X1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-gl.M(z4 ? 35.0f : 22.0f)) - gl.M(8.5f), gl.M(9.0f) - gl.M(8.5f), gl.M(8.5f) + (-gl.M(23.0f)), gl.M(8.5f) + gl.M(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, yc2Var.e5, false, ctb.X1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z4) {
                                if (xc2Var.i) {
                                    if (this.L == null) {
                                        Path path = new Path();
                                        this.L = path;
                                        path.moveTo(-gl.M(3.66f), gl.M(0.16f));
                                        this.L.lineTo(gl.M(-1.0f), gl.M(3.0f));
                                        this.L.lineTo(gl.M(3.66f), gl.M(-3.0f));
                                    }
                                    if (this.K == null) {
                                        Paint paint5 = new Paint(1);
                                        this.K = paint5;
                                        paint5.setStyle(Paint.Style.STROKE);
                                        this.K.setStrokeCap(Paint.Cap.ROUND);
                                        this.K.setStrokeJoin(Paint.Join.ROUND);
                                    }
                                    this.K.setStrokeWidth(gl.M(1.833f));
                                    this.K.setColor(yc2Var.a2(yc2Var.Q5.O3() ? ctb.qc : ctb.oe));
                                    canvas4.save();
                                    canvas4.translate(-gl.M(z4 ? 35.0f : 22.0f), gl.M(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    ctb.a2.setColor(yc2Var.a2(yc2Var.Q5.O3() ? ctb.qc : ctb.oe));
                                    canvas4.drawCircle(-gl.M(z4 ? 35.0f : 22.0f), gl.M(9.0f), gl.M(2.5f), ctb.a2);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (yc2Var.Q5.O3()) {
                            }
                            if (this.C) {
                                ctb.X1.setAlpha((int) ((255 - i28) * (ctb.X1.getAlpha() / 255.0f)));
                            }
                            float f432 = -gl.M(z4 ? 35.0f : 22.0f);
                            float M232 = gl.M(9.0f);
                            float M242 = gl.M(z3 ? 8.0f : 8.5f);
                            if (z3) {
                            }
                            int M252 = gl.M(z3 ? 8.0f : 8.5f);
                            i32 = ctb.k7;
                            if (yc2Var.Q5.O3()) {
                                i32 = ctb.rb;
                            }
                            yc2Var.f7[i24].h(-1, yc2Var.Q5.O3() ? ctb.qc : ctb.oe, i32);
                            i33 = M252 / 2;
                            yc2Var.f7[i24].e((-gl.M(z4 ? 35.0f : 22.0f)) - i33, gl.M(9.0f) - i33, M252, M252);
                            yc2Var.f7[i24].i(z3 ? gl.M(5.0f) : 0.0f);
                            yc2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                            yc2Var.f7[i24].a(canvas3);
                            if (xc2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = yc2Var.f7[i24].getProgress();
                                float S12 = gl.S1(0.5f, 1.0f, progress32);
                                xc2Var.z.i0(gl.M(8.0f) + ((-gl.M(!z4 ? 35.0f : 22.0f)) - i33), gl.M(9.0f) - (gl.M(20.0f) / 2), gl.M(20.0f), gl.M(20.0f));
                                ImageReceiver imageReceiver3 = xc2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), xc2Var.z.x(), nr7.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = xc2Var.z;
                                canvas4.scale(S12, S12, imageReceiver22.L0, imageReceiver22.s());
                                xc2Var.z.setAlpha(progress32);
                                xc2Var.z.g(canvas4);
                                canvas4.restore();
                                canvas4.drawCircle(-gl.M(z4 ? 35.0f : 22.0f), gl.M(9.0f), gl.M(11.0f), this.J);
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
                ctb.P2.setAlpha(i51);
                if (C4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (C4) {
                }
                if (yc2Var.A2()) {
                }
                if (this.C) {
                    ctb.a2.setAlpha((int) ((255 - i28) * (ctb.a2.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-gl.M(f6), gl.M(f8) + i48, f25 - gl.M(z4 ? 71.0f : 58.0f), gl.M(f8) + i48, ctb.a2);
                if (C4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (yc2Var.Q5.O3()) {
                }
                if (this.C) {
                }
                float f4322 = -gl.M(z4 ? 35.0f : 22.0f);
                float M2322 = gl.M(9.0f);
                float M2422 = gl.M(z3 ? 8.0f : 8.5f);
                if (z3) {
                }
                int M2522 = gl.M(z3 ? 8.0f : 8.5f);
                i32 = ctb.k7;
                if (yc2Var.Q5.O3()) {
                }
                yc2Var.f7[i24].h(-1, yc2Var.Q5.O3() ? ctb.qc : ctb.oe, i32);
                i33 = M2522 / 2;
                yc2Var.f7[i24].e((-gl.M(z4 ? 35.0f : 22.0f)) - i33, gl.M(9.0f) - i33, M2522, M2522);
                yc2Var.f7[i24].i(z3 ? gl.M(5.0f) : 0.0f);
                yc2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                yc2Var.f7[i24].a(canvas3);
                if (xc2Var.t != null) {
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
            xc2 xc2Var2 = (xc2) m00.g(1, arrayList5);
            int i58 = xc2Var2.b;
            int i59 = xc2Var2.c;
            if (xc2Var2.A != null) {
                i58 = gl.V1(fd2Var.L1, xc2Var2.C, i58);
                i59 = gl.V1(fd2Var.L1, xc2Var2.D, i59);
            }
            i14 = yc2Var.hb + i58 + i59;
        }
        if (this.s) {
            i15 = fd2Var.V2 ? gl.V1(fd2Var.L1, fd2Var.X2, yc2Var.Q1) : yc2Var.Q1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i57;
            i17 = i56;
        } else {
            int M26 = gl.M(f8) + i14;
            int M27 = gl.M(44.33f);
            ll8 ll8Var = this.l;
            TLRPC.Poll poll6 = yc2Var.j5;
            ll8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? ctb.I2 : ctb.F2).getColor());
            i16 = i57;
            i17 = i56;
            this.l.setBounds(i16, M26, i17, M27 + M26);
            this.l.draw(canvas4);
            if (yc2Var.fb != null) {
                canvas4.save();
                canvas4.translate(i16, M26);
                yc2Var.fb.k1(yc2Var);
                canvas4.restore();
            }
            if ((!yc2Var.W4 && !yc2Var.X4 && !yc2Var.Y4) || z5 || this.C) {
                int color4 = ctb.a2.getColor();
                if (yc2Var.A2()) {
                    ctb.a2.setColor(yc2Var.a2(yc2Var.Q5.O3() ? ctb.sc : ctb.qe));
                } else {
                    ctb.a2.setColor(yc2Var.a2(yc2Var.Q5.O3() ? ctb.rc : ctb.pe));
                }
                if (this.C && !z5) {
                    ctb.a2.setAlpha((int) ((255 - i54) * (ctb.a2.getAlpha() / 255.0f)));
                }
                float f45 = M26 + i15;
                canvas4.drawLine((f44 + gl.M(35.0f)) - gl.M(f6), f45, ((f44 + gl.M(35.0f)) + f25) - gl.M(58.0f), f45, ctb.a2);
                ctb.a2.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        pm8 pm8Var2 = this.k;
        float b = pm8Var2 != null ? pm8Var2.b() : 0.0f;
        float f46 = (C4 || (gnVar = yc2Var.z3) == null || !gnVar.isVisible()) ? 0.0f : 1.0f;
        boolean z9 = yc2Var.u2;
        float f47 = z9 ? 1.0f : 0.0f;
        if (z9) {
            int M28 = gl.M((yc2Var.Q5.O3() || yc2Var.C6 || yc2Var.K) ? f6 : 8.0f) + yc2Var.getCurrentBackgroundLeft();
            int M29 = gl.M(f8) + i14;
            if (yc2Var.Q5.O3()) {
                ctb.M2.setColor(yc2Var.a2(ctb.Ob));
            } else {
                ctb.M2.setColor(yc2Var.a2(ctb.Bd));
            }
            f10 = b;
            yc2Var.M2.set(M28, M29, yc2Var.D2 + M28, gl.M(44.0f) + M29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i55) {
                drawable3.setBounds(M28 - gl.M(this.b ? 6.0f : 0.0f), M29, yc2Var.D2 + M28, gl.M(44.0f) + M29);
                drawableArr[0].draw(canvas4);
            }
            if (yc2Var.Q5.S3() && (pm8Var = this.k) != null) {
                pm8Var.c(yc2Var.a2(yc2Var.Q5.O3() ? ctb.Ob : ctb.Bd));
                this.k.setBounds(i16, M29, i17, gl.M(44.0f) + M29);
                this.k.d((-gl.M(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (yc2Var.r2 != null) {
                canvas4.save();
                canvas4.translate(M28 + yc2Var.B2, gl.M(14.5f) + M29);
                yc2Var.r2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (yc2Var.y3 != null) {
                float M30 = ((1.0f - f46) * gl.M(6.0f)) + gl.M(25.0f) + i14;
                canvas4.save();
                if (fd2Var.x0) {
                    canvas4.translate(((yc2Var.getBackgroundDrawableRight() + fd2Var.i0) + (yc2Var.getBackgroundDrawableLeft() + fd2Var.h0)) / f6, M30);
                } else {
                    canvas4.translate((yc2Var.getBackgroundDrawableRight() + yc2Var.getBackgroundDrawableLeft()) / f6, M30);
                }
                yc2Var.y3.setBounds(-1, -1, 1, 1);
                gn gnVar2 = yc2Var.y3;
                TLRPC.Poll poll7 = yc2Var.j5;
                gnVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? ctb.I2 : ctb.F2).getColor());
                yc2Var.y3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (C4 || yc2Var.z3 == null) {
            f11 = 1.0f;
        } else {
            float M31 = (gl.M(3.0f) * f47) + of4.A(1.0f, f46, gl.M(6.0f), gl.M(41.0f) + i14);
            canvas4.save();
            if (fd2Var.x0) {
                canvas4.translate(((yc2Var.getBackgroundDrawableRight() + fd2Var.i0) + (yc2Var.getBackgroundDrawableLeft() + fd2Var.h0)) / f6, M31);
            } else {
                canvas4.translate((i16 + i17) / f6, M31);
            }
            yc2Var.z3.setBounds(-1, -1, 1, 1);
            gn gnVar3 = yc2Var.z3;
            TLRPC.Poll poll8 = yc2Var.j5;
            gnVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? ctb.I2 : ctb.F2).getColor());
            f11 = 1.0f;
            js3.b(canvas4, yc2Var.z3, 1.0f - f10);
            canvas4.restore();
        }
        j(j6);
        canvas4.restore();
        if (f10 >= f11) {
            yc2Var.a0(true);
        }
        c69 c69Var = yc2Var.o3;
        if (c69Var != null) {
            if ((c69Var.e || c69Var.f) && (z67Var = yc2Var.L6) != null) {
                canvas4.save();
                canvas4.clipPath(z67Var.n());
                Paint paint6 = yc2Var.o3.i;
                a87 a87Var2 = yc2Var.Q5;
                int a24 = yc2Var.a2((a87Var2 == null || !a87Var2.O3() || yc2Var.Q5.t1) ? ctb.Ld : ctb.Rb);
                ctb.h1();
                paint6.setColor(ctb.p1(0.2f, a24));
                yc2Var.o3.c(canvas4, yc2Var.o0, yc2Var.u0, z67Var.getBounds(), yc2Var.R1(true));
                canvas.restore();
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.Q4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((xc2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        ll8 ll8Var = this.l;
        if (ll8Var != null) {
            ll8Var.a.setState(StateSet.NOTHING);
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
    public final void i(a87 a87Var, boolean z) {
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
        n99 n99Var;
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
        xc2 xc2Var;
        Boolean bool;
        rf0 Y;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i8;
        n99 n99Var2;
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
        xc2 xc2Var2;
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
        aac aacVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        gn gnVar;
        int currentTime;
        int i17;
        TLRPC.Message message2;
        aac aacVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i18;
        boolean z17;
        int i19;
        a87 a87Var2 = a87Var;
        yc2 yc2Var = this.a;
        n99 n99Var3 = yc2Var.O;
        ArrayList arrayList5 = yc2Var.Q4;
        int i20 = yc2Var.a6;
        if (yc2Var.m5 == null) {
            yc2Var.m5 = new wxb();
        }
        yc2Var.Y4 = false;
        yc2Var.A0(0);
        yc2Var.v9 = true;
        yc2Var.F9 = !yc2Var.u6;
        yc2Var.O1 = false;
        int min = Math.min(gl.M(500.0f), a87Var2.l1());
        yc2Var.b7 = gl.M(31.0f) + min;
        TLRPC.MessageMedia n1 = a87.n1(a87Var2.k);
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
            yc2Var.X4 = z21;
            z2 = z18;
            yc2Var.Y4 = a87Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = ve6.L0(2131750647);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? ve6.L0(z23 ? 2131746164 : 2131754233) : z23 ? ve6.L0(2131746307) : ve6.L0(2131754234);
            }
            L0 = L02;
            yc2Var.j5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            yc2Var.k5 = pollResults2.results;
            yc2Var.l5 = pollResults2.total_voters;
            CharSequence charSequence6 = a87Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                a87Var2.l0();
                this.d = a87Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = yc2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = yc2Var.b7 - gl.M(38.0f);
                this.e = M2 - gl.M(18.0f);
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
                        this.n = new bm8(i20, yc2Var, yc2Var.dc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                    }
                    z17 = z19;
                    i19 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(a87Var2, tL_messageMediaPoll.results.solution_media, a87Var, i19, xl8.c(-3, a87Var2.k), !z);
                    bm8 bm8Var = this.n;
                    if (bm8Var.T) {
                        this.f = bm8Var.f(i19);
                    }
                    if (yc2Var.O0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(ve6.L0(2131746165), ctb.Y2, min - gl.M(30.0f), TextUtils.TruncateAt.END), ctb.Y2, min - gl.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                y77 y77Var = new y77(a87Var2, this.d, ctb.a3, i19 - gl.M(11.0f));
                yc2Var.q3 = y77Var;
                int M3 = gl.M(37.0f) + y77Var.b();
                int i22 = this.f;
                this.g = M3 + (i22 > 0 ? i22 + gl.M(14.0f) : 0);
                z3 = false;
                yc2Var.Ra = gm.update(0, (View) yc2Var, false, yc2Var.Ra, (ArrayList<x77>) yc2Var.q3.e);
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
            yc2Var.X4 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) n1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = ve6.L0((!todoList.others_can_complete || a87Var2.A0() == bgc.h(i20).e()) ? 2131748214 : 2131748334);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (a87Var2.L2 && (message2 = a87Var2.k) != null && (aacVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = aacVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        yc2Var.W4 = a87Var2.U4();
        this.w = a87Var2.E2();
        float f4 = f;
        this.x = azd.a(dn8.a(a87Var2), 7);
        if (yc2Var.W4) {
            a87Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = zw3.l(new SpannableStringBuilder(tL_textWithEntities.text), ctb.O2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable A5 = a87.A5(l, arrayList6, ctb.O2.getFontMetricsInt(), true);
            a87.a(A5, tL_textWithEntities.entities, yc2Var.Q5.O3(), false, false);
            charSequence = A5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, ctb.O2, (gl.M(2.0f) + min) - (yc2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        yc2Var.o2 = staticLayout;
        yc2Var.Qa = gm.update(0, (View) yc2Var, false, yc2Var.Qa, staticLayout);
        StaticLayout staticLayout2 = yc2Var.o2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i23 = 0; i23 < lineCount; i23++) {
                f2 = 0.0f;
                if (yc2Var.o2.getLineLeft(i23) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, ctb.T2, min, truncateAt), ctb.T2, (gl.M(2.0f) + min) - (yc2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        yc2Var.e3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = ve6.a0;
            if (!z8) {
                i17 = 0;
                if (z25) {
                    yc2Var.g3 = -((int) Math.ceil(yc2Var.e3.getLineLeft(0)));
                }
                yc2Var.g3 = i17;
            } else if (z25) {
                i17 = 0;
                yc2Var.g3 = i17;
            } else {
                yc2Var.g3 = (int) Math.ceil(r7 - yc2Var.e3.getLineWidth(0));
            }
        }
        int M4 = min - gl.M(a87Var2.O3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (yc2Var.j6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? ctb.I2 : ctb.F2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) n1;
                ellipsize = (yc2Var.Q5.O3() || yc2Var.Q5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? ve6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(a87.z0(tL_messageMediaToDo2))) : ve6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(a87.z0(tL_messageMediaToDo2)), bh3.k(bgc.t0, yc2Var.Q5.Z0()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? ve6.L0(2131747852) : ve6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? ve6.L0(2131747853) : ve6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!yc2Var.X4 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) n1;
                int i24 = tL_messageMediaPoll2.poll.close_date;
                if (i24 > 0 && (currentTime = i24 - ConnectionsManager.getInstance(i20).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    fz2 fz2Var = this.j;
                    if (fz2Var == null) {
                        fz2Var = new fz2(new f51((byte) 3, this, z26));
                        this.j = fz2Var;
                    }
                    z9 = z5;
                    fz2Var.a(currentTime);
                    gn gnVar2 = yc2Var.z3;
                    if (gnVar2 == null) {
                        gn gnVar3 = new gn(false, true, true);
                        yc2Var.z3 = gnVar3;
                        gnVar3.setCallback(yc2Var);
                        gnVar2 = yc2Var.z3;
                        gnVar2.b = 17;
                        gnVar2.N = gl.q.x;
                    }
                    gnVar2.w(gl.M(11.0f));
                    yc2Var.z3.u(((z9 || z6) ? ctb.I2 : ctb.F2).getColor());
                    yc2Var.z3.t(ve6.M(currentTime, z26), !z, true);
                    gnVar = yc2Var.y3;
                    if (gnVar == null) {
                        gn gnVar4 = new gn(false, true, true);
                        yc2Var.y3 = gnVar4;
                        gnVar4.setCallback(yc2Var);
                        gnVar = yc2Var.y3;
                        gnVar.b = 17;
                        gnVar.N = gl.q.x;
                    }
                    gnVar.w(gl.M(13.0f));
                    yc2Var.y3.u(((!z9 || z6) ? ctb.I2 : ctb.F2).getColor());
                    yc2Var.y3.t(ellipsize, !z, true);
                    yc2Var.x3 = null;
                }
            }
            z9 = z5;
            fz2 fz2Var2 = this.j;
            if (fz2Var2 != null) {
                fz2Var2.b();
            }
            yc2Var.z3 = null;
            gnVar = yc2Var.y3;
            if (gnVar == null) {
            }
            gnVar.w(gl.M(13.0f));
            yc2Var.y3.u(((!z9 || z6) ? ctb.I2 : ctb.F2).getColor());
            yc2Var.y3.t(ellipsize, !z, true);
            yc2Var.x3 = null;
        }
        yc2Var.Z2(a87Var2);
        e(z24 ? 30 : fg7.s1(i20).l4.R.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) n1).results) == null) {
            vc0 vc0Var = this.I;
            if (vc0Var != null) {
                vc0Var.d(null, false);
            }
        } else {
            vc0 vc0Var2 = this.I;
            if (vc0Var2 != null) {
                vc0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && yc2Var.Z4 && yc2Var.a5) {
            try {
                yc2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = yc2Var.O0 && (yc2Var.Z4 || yc2Var.b5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = yc2Var.P4;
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
                xc2 xc2Var3 = (xc2) obj5;
                xc2Var3.b();
                yc2 yc2Var2 = xc2Var3.E;
                gm.release(yc2Var2, xc2Var3.r);
                xc2Var3.r = null;
                gm.release(yc2Var2, xc2Var3.B);
                xc2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = yc2Var.O0 && (yc2Var.W4 || yc2Var.X4 || yc2Var.Y4);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i26 = 0; i26 < size2; i26++) {
                    xc2 xc2Var4 = (xc2) arrayList2.get(i26);
                    int i27 = xc2Var4.f;
                    xc2Var4.d = (int) Math.ceil(((xc2Var4.d - i27) * this.r) + i27);
                    float f7 = xc2Var4.h;
                    xc2Var4.g = ((xc2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            yc2Var.Z4 = false;
            yc2Var.d5 = -1;
            nca B = nca.B(i20);
            a87 a87Var3 = yc2Var.Q5;
            bArr = a87Var3 == null ? null : (byte[]) B.w.get("poll_" + a87Var3.D1());
        }
        int i28 = a87Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = yc2Var.o2;
        int height = i28 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i29 = 100;
        if (z2) {
            yc2Var.w1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) n1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    bm8 bm8Var2 = new bm8(i20, yc2Var, yc2Var.dc, false);
                    this.m = bm8Var2;
                    bm8Var2.b.s0(yc2Var.T0);
                }
                int M5 = ((yc2Var.b7 - gl.M(13.0f)) - gl.M(2.0f)) - gl.M(2.0f);
                n99Var = n99Var3;
                i2 = min;
                arrayList3 = arrayList2;
                obj3 = gm.class;
                obj4 = ww3.class;
                this.m.o(a87Var2, tL_messageMediaPoll3.attached_media, a87Var, M5, xl8.c(-2, a87Var2.k), !z);
                bm8 bm8Var3 = this.m;
                if (bm8Var3.T) {
                    this.o = M5;
                    int f8 = bm8Var3.f(M5);
                    this.p = f8;
                    int M6 = gl.M(4.0f) + gl.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (yc2Var.O0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                n99Var = n99Var3;
                i2 = min;
                obj3 = gm.class;
                obj4 = ww3.class;
            }
            eyb.b(tL_messageMediaPoll3.poll, bgc.h(i20).e());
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
                a87 a87Var4 = yc2Var.Q5;
                int i35 = i31;
                if (!a87Var4.L2 || (message = a87Var4.k) == null || (aacVar = message.translatedPoll) == null) {
                    i9 = i32;
                } else {
                    ArrayList arrayList11 = aacVar.b;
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
                CharSequence n = zw3.n(new SpannableStringBuilder(pollAnswer.text.text), ctb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i38);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable B5 = a87.B5(n, arrayList13, ctb.P2.getFontMetricsInt(), true, 1.2f, i38);
                    z12 = z11;
                    bArr2 = bArr3;
                    i10 = 0;
                    a87.a(B5, pollAnswer.text.entities, yc2Var.Q5.O3(), false, false);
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
                    i11 = ((gm[]) spannable.getSpans(i10, charSequence5.length(), obj3)).length + ((ww3[]) spannable.getSpans(i10, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    i11 = 0;
                }
                i33 = i38 + i11;
                if (arrayList != null) {
                    for (int i39 = 0; i39 < arrayList.size(); i39++) {
                        TLRPC.PollAnswer pollAnswer4 = ((xc2) arrayList.get(i39)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((xc2) arrayList.get(i39)).s.option, pollAnswer.option))) {
                            xc2Var2 = (xc2) arrayList.get(i39);
                            break;
                        }
                    }
                }
                xc2Var2 = null;
                xc2 xc2Var5 = new xc2(yc2Var);
                if (xc2Var2 != null) {
                    xc2Var5.v = xc2Var2.v;
                    xc2Var5.w = xc2Var2.w;
                    xc2Var5.x = xc2Var2.x;
                    xc2Var2.x = null;
                } else {
                    int a2 = yc2Var.a2(ctb.i6);
                    xc2Var5.v = a2;
                    xc2Var5.w = ctb.Y(a2, 0, 0);
                }
                if (xc2Var5.x == null) {
                    xc2Var5.x = new zl8(i20, yc2Var);
                }
                String c = xl8.c(pollAnswer.unshuffled_index, a87Var2.k);
                zl8 zl8Var = xc2Var5.x;
                zl8Var.f = this.u;
                xc2 xc2Var6 = xc2Var2;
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
                a87Var2 = a87Var;
                zl8Var.g(a87Var2, pollAnswer.media, a87Var, c, !z);
                if (yc2Var.O0) {
                    xc2Var5.a();
                }
                xc2Var5.w.setCallback(yc2Var);
                xc2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, ctb.P2, i2 - gl.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                xc2Var5.p = staticLayout5;
                xc2Var5.o = false;
                xc2Var5.r = gm.update(0, (View) yc2Var, false, xc2Var5.r, staticLayout5);
                xc2Var5.b = gl.M(52.0f) + i41;
                xc2Var5.c = xc2Var5.p.getHeight();
                xc2Var5.u = z29;
                if (xc2Var6 != null && xc2Var6.u != z29) {
                    StaticLayout staticLayout6 = xc2Var6.p;
                    xc2Var5.A = staticLayout6;
                    xc2Var5.B = gm.update(0, (View) yc2Var, false, xc2Var5.B, staticLayout6);
                    xc2Var5.C = xc2Var6.b;
                    xc2Var5.D = xc2Var6.c;
                }
                arrayList5.add(xc2Var5);
                arrayList8.add(xc2Var5);
                int v = mm9.v(26.66f, xc2Var5.c, i41);
                int lineCount2 = xc2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? xc2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && xc2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - gl.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i43 = 0;
                    while (i43 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i43);
                        int i44 = v;
                        int i45 = size6;
                        if (Arrays.equals(xc2Var5.s.option, pollAnswerVoters.option)) {
                            zl8 zl8Var2 = xc2Var5.x;
                            if (zl8Var2 != null) {
                                boolean z31 = !yc2Var.j6 && (yc2Var.W4 || yc2Var.Y4 || yc2Var.X4 || (this.x && (!this.v || this.w)));
                                zl8Var2.E.a(z31, (xc2Var6 == null || z) ? false : true);
                                zl8 zl8Var3 = xc2Var5.x;
                                int i46 = pollAnswerVoters.voters;
                                if (xc2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                zl8Var3.j(i46, z16);
                                xc2Var5.x.i(pollAnswerVoters.recent_voters, (xc2Var6 == null || z) ? false : true);
                                float e = xc2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) gl.M(10.0f)) > e;
                                xc2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i14 = i44;
                                } else {
                                    xc2Var5.c = gl.M(22.0f) + xc2Var5.c;
                                    i14 = gl.M(22.0f) + i44;
                                }
                                z14 = true;
                            } else {
                                i14 = i44;
                                z14 = false;
                            }
                            xc2Var5.i = pollAnswerVoters.chosen;
                            int i47 = pollAnswerVoters.voters;
                            xc2Var5.j = i47;
                            xc2Var5.l = pollAnswerVoters.correct;
                            if ((yc2Var.W4 || yc2Var.X4 || yc2Var.Y4 || (this.x && (!this.v || this.w))) && (i15 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = aze.a(i47 / i15, f3, f4) * 100.0f;
                                i16 = (int) a;
                                xc2Var5.d = i16;
                                xc2Var5.e = a - i16;
                            } else {
                                f3 = f5;
                                xc2Var5.d = 0;
                                xc2Var5.e = f3;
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
                                xc2Var5.x.E.a(false, (xc2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i48 = 0;
                                while (i48 < size7) {
                                    arrayList4 = arrayList3;
                                    xc2 xc2Var7 = (xc2) arrayList4.get(i48);
                                    if (Arrays.equals(xc2Var5.s.option, xc2Var7.s.option)) {
                                        xc2Var5.f = xc2Var7.d;
                                        xc2Var5.h = xc2Var7.g;
                                        xc2Var5.k = xc2Var7.i;
                                        break;
                                    }
                                    i48++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = xc2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i13 = i35;
                                        yc2Var.d5 = i13;
                                        yc2Var.Z4 = true;
                                        yc2Var.a5 = true;
                                        bArr3 = null;
                                    } else {
                                        i13 = i35;
                                    }
                                    if (yc2Var.W4 || this.w || !this.v) {
                                        contains = yc2Var.Q5.x1.contains(xc2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = yc2Var.f7;
                                        if (contains) {
                                            checkBoxBaseArr[i13].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i13].g(false, false);
                                        }
                                    } else {
                                        yc2Var.f7[i13].g(xc2Var5.i, false);
                                    }
                                    yc2Var.f7[i13].e = 0.85f;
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
                            if (yc2Var.W4) {
                            }
                            contains = yc2Var.Q5.x1.contains(xc2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = yc2Var.f7;
                            if (contains) {
                            }
                            yc2Var.f7[i13].e = 0.85f;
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
                if (yc2Var.W4) {
                }
                contains = yc2Var.Q5.x1.contains(xc2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = yc2Var.f7;
                if (contains) {
                }
                yc2Var.f7[i13].e = 0.85f;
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
            sc2 sc2Var = yc2Var.fb;
            if (sc2Var == null || !sc2Var.Z() || !tL_messageMediaPoll3.poll.open_answers || yc2Var.X4 || a87Var2.r1 || a87Var2.j3() || tL_messageMediaPoll3.poll.answers.size() >= fg7.s1(i49).l4.R.f()) {
                height = i50;
            } else {
                if (this.l == null) {
                    ll8 ll8Var = new ll8(yc2Var.getContext(), yc2Var.dc);
                    this.l = ll8Var;
                    ll8Var.setCallback(yc2Var);
                    ll8Var.a.setCallback(yc2Var);
                }
                this.s = true;
                sc2 sc2Var2 = yc2Var.fb;
                int Q = sc2Var2 != null ? sc2Var2.Q(yc2Var) : 0;
                boolean z33 = Q > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(gl.M(44.33f), Q);
                yc2Var.Q1 = max;
                height = i50 + max;
            }
            int size8 = arrayList16.size();
            int i51 = 0;
            while (i51 < size8) {
                Object obj9 = arrayList16.get(i51);
                i51++;
                xc2 xc2Var8 = (xc2) obj9;
                xc2Var8.b();
                xc2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i29;
        } else {
            Object obj10 = gm.class;
            Object obj11 = ww3.class;
            n99Var = n99Var3;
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
                    CharSequence n2 = zw3.n(new SpannableStringBuilder(todoItem.title.text), ctb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i55);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable B52 = a87.B5(n2, arrayList18, ctb.P2.getFontMetricsInt(), true, 1.2f, i55);
                        i4 = 0;
                        a87.a(B52, todoItem.title.entities, yc2Var.Q5.O3(), false, false);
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
                        i7 = ((gm[]) spannable2.getSpans(i4, charSequence2.length(), obj)).length + ((ww3[]) spannable2.getSpans(i4, charSequence2.length(), obj2)).length;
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
                            xc2Var = (xc2) arrayList17.get(i56);
                            TLRPC.TodoItem todoItem2 = xc2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    xc2Var = null;
                    Boolean E = nca.B(i20).E(a87Var2, todoItem);
                    xc2 xc2Var9 = new xc2(yc2Var);
                    xc2Var9.q = xc2Var != null ? xc2Var.q : null;
                    if (xc2Var != null) {
                        xc2Var9.v = xc2Var.v;
                        Y = xc2Var.w;
                        xc2Var9.w = Y;
                        bool = E;
                    } else {
                        int a22 = yc2Var.a2(ctb.i6);
                        xc2Var9.v = a22;
                        bool = E;
                        Y = ctb.Y(a22, 0, 0);
                        xc2Var9.w = Y;
                    }
                    Y.setCallback(yc2Var);
                    if (xc2Var != null) {
                        xc2Var9.y = xc2Var.y;
                        xc2Var9.z = xc2Var.z;
                        xc2Var.y = null;
                        xc2Var.z = null;
                    }
                    if (xc2Var9.y == null) {
                        xc2Var9.y = new bc0();
                    }
                    if (xc2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(yc2Var);
                        xc2Var9.z = imageReceiver;
                        imageReceiver.q0(gl.M(20.0f));
                    }
                    if (yc2Var.O0) {
                        xc2Var9.a();
                    }
                    xc2Var9.i = false;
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
                                xc2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject b2 = fg7.s1(i20).b2(bh3.n(todoCompletion2.completed_by));
                                xc2Var9.y.k(b2);
                                xc2Var9.z.U(b2, xc2Var9.y, null);
                                xc2Var9.q = new spb(bh3.l(b2), 12.0f);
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
                        xc2Var9.i = bool.booleanValue();
                    }
                    if (!xc2Var9.i || a87Var2.q()) {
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
                    xc2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, ctb.P2, i2 - gl.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    xc2Var9.p = staticLayout7;
                    xc2Var9.r = gm.update(0, (View) yc2Var, false, xc2Var9.r, staticLayout7);
                    xc2Var9.b = gl.M(52.0f) + i52;
                    xc2Var9.c = xc2Var9.p.getHeight();
                    xc2Var9.u = false;
                    if (xc2Var != null && xc2Var.u) {
                        StaticLayout staticLayout8 = xc2Var.p;
                        xc2Var9.A = staticLayout8;
                        xc2Var9.B = gm.update(0, (View) yc2Var, false, xc2Var9.B, staticLayout8);
                        xc2Var9.C = xc2Var.b;
                        xc2Var9.D = xc2Var.c;
                    }
                    arrayList5.add(xc2Var9);
                    arrayList8.add(xc2Var9);
                    i52 = mm9.v(26.66f, xc2Var9.c, i52);
                    yc2Var.f7[i6].g(xc2Var9.i, !z);
                    yc2Var.f7[i6].e = 1.0f;
                    i53 = i6 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i5;
                }
                int size11 = arrayList17.size();
                int i60 = 0;
                while (i60 < size11) {
                    Object obj12 = arrayList17.get(i60);
                    i60++;
                    xc2 xc2Var10 = (xc2) obj12;
                    ImageReceiver imageReceiver2 = xc2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.K();
                        xc2Var10.z = null;
                    }
                }
                height = i52;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = yc2Var.b7 - gl.M(76.0f);
        int size12 = arrayList5.size();
        for (int i61 = 0; i61 < size12; i61++) {
            ((xc2) arrayList5.get(i61)).g = Math.max(gl.M(5.0f) / M8, r6.d / 100.0f);
        }
        yc2Var.setMessageObjectInternal(a87Var2);
        this.b = false;
        if (!yc2Var.j6 || yc2Var.u2) {
            this.b = true;
            M = gl.M(13.0f) + height;
        } else {
            M = height - gl.M(10.0f);
        }
        int M9 = gl.M(73.0f);
        int i62 = yc2Var.hb;
        yc2Var.v0 = M9 + i62 + M;
        if (yc2Var.J) {
            yc2Var.hb = i62 - gl.M(1.0f);
        }
        yc2Var.E2 = false;
        if (z9 || z6) {
            int i63 = 0;
            int i64 = 0;
            i8 = 3;
            while (i63 < 3) {
                i64 = Math.max(i64, (int) Math.ceil(ctb.M2.measureText(i63 == 0 ? ve6.L0(2131746829) : i63 == 1 ? ve6.L0(2131746875) : ve6.L0(2131747853))));
                i63++;
            }
            int extraTimeX = yc2Var.getExtraTimeX() + yc2Var.N9 + (a87Var2.O3() ? gl.M(20.0f) : 0);
            n99Var.getClass();
            n99Var2 = n99Var;
            if (n99Var2.p && !yc2Var.y2() && extraTimeX >= ((yc2Var.b7 - gl.M(76.0f)) - i64) / 2) {
                yc2Var.v0 = gl.M(18.0f) + yc2Var.v0;
                yc2Var.E2 = true;
            }
        } else {
            n99Var2 = n99Var;
            i8 = 3;
        }
        n99Var2.getClass();
        if (n99Var2.p) {
            return;
        }
        n99Var2.o(i2, i8);
        yc2Var.v0 = mm9.v(12.0f, n99Var2.m, yc2Var.v0);
        int extraTimeX2 = yc2Var.getExtraTimeX() + yc2Var.N9 + (a87Var2.O3() ? gl.M(20.0f) : 0);
        if (yc2Var.y2() || extraTimeX2 < (yc2Var.b7 - gl.M(24.0f)) - n99Var2.r) {
            return;
        }
        yc2Var.v0 = gl.M(16.0f) + yc2Var.v0;
        n99Var2.k -= gl.M(16.0f);
    }

    public final void j(long j) {
        vc0 vc0Var;
        a87 a87Var;
        yc2 yc2Var = this.a;
        ArrayList arrayList = yc2Var.Q4;
        if (yc2Var.Z4) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = yc2Var.h5 + j;
            yc2Var.h5 = f;
            if (f >= 500.0f) {
                yc2Var.h5 = 500.0f;
                f = 500.0f;
            }
            if (yc2Var.g5) {
                yc2Var.e5 = (gl.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                yc2Var.e5 = 4.0f - ((1.0f - gl.F.getInterpolation(f / 500.0f)) * (yc2Var.f5 ? 360 : nr7.s4));
            }
            if (yc2Var.h5 == 500.0f) {
                boolean z = yc2Var.g5;
                if (z) {
                    this.E += 270.0f;
                    yc2Var.e5 = -266.0f;
                }
                yc2Var.g5 = !z;
                if (yc2Var.f5) {
                    yc2Var.f5 = false;
                }
                yc2Var.h5 = 0.0f;
            }
            yc2Var.invalidate();
        }
        if (!yc2Var.r5 || ((a87Var = yc2Var.Q5) != null && a87Var.L0)) {
            float f2 = yc2Var.s5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                yc2Var.s5 = f3;
                if (f3 < 0.0f) {
                    yc2Var.s5 = 0.0f;
                }
                yc2Var.invalidate();
            }
        } else {
            float f4 = yc2Var.s5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                yc2Var.s5 = f5;
                if (f5 > 1.0f) {
                    yc2Var.s5 = 1.0f;
                }
                yc2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = yc2Var.R4 + j;
            yc2Var.R4 = f6;
            if (f6 >= 300.0f) {
                yc2Var.R4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = gl.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                yc2Var.Z4 = false;
                if (yc2Var.b5 && yc2Var.c5 && (vc0Var = this.I) != null) {
                    vc0Var.d(null, false);
                }
                yc2Var.b5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((xc2) arrayList.get(i)).k = false;
                }
            }
            yc2Var.invalidate();
        }
    }
}
