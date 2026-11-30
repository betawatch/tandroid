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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kc2 {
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
    public final ec2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public ky2 j;
    public ck8 k;
    public yi8 l;
    public oj8 m;
    public oj8 n;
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

    public kc2(ec2 ec2Var) {
        this.a = ec2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new sa((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            dc2 dc2Var = (dc2) arrayList.get(i2);
            int i3 = dc2Var.d;
            if (i3 > 0) {
                dc2Var.d = i3 + 1;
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
        id9 id9Var;
        ec2 ec2Var = this.a;
        p76 p76Var = ec2Var.u4;
        lc2 lc2Var = ec2Var.vb;
        if ((this.d instanceof Spannable) && ec2Var.q3 != null && ec2Var.t4 == -1 && !ec2Var.sc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (ec2Var.v4 == 1 || ec2Var.s4 != null))) {
                int x = (int) motionEvent.getX();
                int P1 = (int) ec2Var.P1(motionEvent);
                float f2 = x;
                float f3 = ec2Var.u5;
                if (f2 >= f3) {
                    float f4 = P1;
                    float f5 = ec2Var.v5;
                    if (f4 >= f5) {
                        w57 w57Var = ec2Var.q3;
                        if (f2 <= f3 + w57Var.c && f4 <= f5 + w57Var.c(lc2Var)) {
                            int i = (int) (f4 - ec2Var.v5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < ec2Var.q3.e.size() && ((v57) ec2Var.q3.e.get(i3)).p(ec2Var.q3.e, lc2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                v57 v57Var = (v57) ec2Var.q3.e.get(i2);
                                float f6 = ec2Var.u5;
                                if (v57Var.l()) {
                                    try {
                                        f = ec2Var.q3.d;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        yc4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int p = (int) (i - v57Var.p(ec2Var.q3.e, lc2Var));
                                int lineForVertical = v57Var.e.getLineForVertical(p);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = v57Var.n + v57Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = v57Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + v57Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, wac.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, gm.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof uac) || uac.h) && !gl.B1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof gm) {
                                                gm gmVar2 = ec2Var.q4;
                                                if (gmVar2 == null || gmVar2 != characterStyle2) {
                                                    ec2Var.i3(1);
                                                    ec2Var.q4 = (gm) characterStyleArr3[0];
                                                    ec2Var.v4 = 1;
                                                }
                                            } else {
                                                t76 t76Var = ec2Var.r4;
                                                if (t76Var == null || t76Var.i != characterStyle2) {
                                                    p76Var.l(t76Var, true);
                                                    float[] fArr = ec2.Jd;
                                                    t76 t76Var2 = new t76(characterStyleArr3[0], ec2Var.dc, f7, p, 0);
                                                    ec2Var.r4 = t76Var2;
                                                    t76Var2.d(pqb.v0(ec2Var.Q5.O3() ? pqb.Dc : pqb.Ce, ec2Var.dc));
                                                    if (v57Var.J && (id9Var = ec2Var.n8) != null) {
                                                        ec2Var.r4.d(pqb.p1(pqb.I.o() ? 0.13f : 0.1f, id9Var.h()));
                                                    }
                                                    ec2Var.z0 = i2;
                                                    ec2Var.y0 = -1;
                                                    ec2Var.v4 = 1;
                                                    try {
                                                        i76 b = ec2Var.r4.b();
                                                        int[] Z1 = ec2.Z1(spannable, ec2Var.r4.i);
                                                        int i6 = Z1[0];
                                                        int i7 = v57Var.n;
                                                        int i8 = i6 - i7;
                                                        Z1[0] = i8;
                                                        Z1[1] = Z1[1] - i7;
                                                        b.d(v57Var.e, i8, 0.0f);
                                                        v57Var.e.getSelectionPath(Z1[0], Z1[1], b);
                                                        if (Z1[1] >= v57Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < ec2Var.q3.e.size()) {
                                                                v57 v57Var2 = (v57) ec2Var.q3.e.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = v57Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, wac.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        yc4.g(e, z4);
                                                                        p76Var.a(ec2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                                        ec2Var.rc = z4;
                                                                        ec2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = v57Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                t76 t76Var3 = ec2Var.r4;
                                                                if (characterStyle3 != t76Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                i76 b2 = t76Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(v57Var2.e, i5, v57Var2.p(ec2Var.q3.e, lc2Var) - v57Var.p(ec2Var.q3.e, lc2Var));
                                                                    int i12 = (Z1[z3 ? 1 : 0] + v57Var.n) - v57Var2.n;
                                                                    v57Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < v57Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    yc4.g(e, z4);
                                                                    p76Var.a(ec2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                                    ec2Var.rc = z4;
                                                                    ec2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (Z1[i5] <= v57Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                v57 v57Var3 = (v57) ec2Var.q3.e.get(i14);
                                                                if (z6) {
                                                                    int i15 = v57Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, wac.class);
                                                                } else {
                                                                    int i16 = v57Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                t76 t76Var4 = ec2Var.r4;
                                                                if (characterStyle4 != t76Var4.i) {
                                                                    break;
                                                                }
                                                                i76 b3 = t76Var4.b();
                                                                i13 -= v57Var3.w;
                                                                int i17 = Z1[0];
                                                                int i18 = v57Var.n;
                                                                int i19 = v57Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (Z1[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(v57Var3.e, i20, i13);
                                                                v57Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > v57Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    p76Var.a(ec2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                    ec2Var.rc = z4;
                                                    ec2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            ec2Var.rc = z4;
                                            ec2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof gm) && (gmVar = ec2Var.q4) == characterStyle5) {
                                            if (ec2Var.fb.A1(gmVar)) {
                                                z = true;
                                                try {
                                                    ec2Var.i3(1);
                                                    ec2Var.q4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    yc4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            ec2Var.i3(1);
                                            ec2Var.q4 = null;
                                        } else {
                                            t76 t76Var5 = ec2Var.r4;
                                            if (t76Var5 != null && characterStyle5 == (characterStyle = t76Var5.i)) {
                                                ec2Var.fb.L(ec2Var, characterStyle, false);
                                                ec2Var.i3(1);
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
                ec2Var.i3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                ec2Var.s4 = null;
                ec2Var.f3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        ec2 ec2Var = this.a;
        y57 y57Var = ec2Var.Q5;
        if (y57Var != null) {
            TLRPC.MessageMedia m1 = y57.m1(y57Var);
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
                byte b = 0;
                if (ec2Var.f7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), ec2Var.f7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = ec2Var.f7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = ec2Var.W4;
                boolean z4 = (z3 || ec2Var.X4 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || ec2Var.X4 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = sc6.M0(2131746896, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = sc6.M0(2131746875, null);
                        b = 83;
                    } else if (!ec2Var.j6 && z6 && ((z3 && (!this.v || this.w)) || (ec2Var.X4 && pollResults.total_voters != 0))) {
                        charSequence = sc6.a0(null, null, 2131746824, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = sc6.a0(null, null, 2131746824, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (y57Var.M0) {
                    charSequence = gl.G2(sc6.M0(2131746830, null), false, -gl.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = gl.E2(sc6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        ck8 ck8Var = new ck8(ec2Var, ec2Var.dc);
                        this.k = ck8Var;
                        ck8Var.setCallback(ec2Var);
                        ck8Var.a.setCallback(ec2Var);
                        ck8Var.d.setCallback(ec2Var);
                    }
                    ec2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    ec2Var.u2 = true;
                    ec2Var.y2 = b;
                    ec2Var.y0();
                }
                ec2Var.b0(z);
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
        ec2 ec2Var;
        boolean z;
        yb2 yb2Var;
        int i;
        yi8 yi8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        ec2 ec2Var2 = this.a;
        p76 p76Var = ec2Var2.u4;
        int[] iArr2 = ec2Var2.N2;
        int[] iArr3 = ec2Var2.L2;
        Drawable[] drawableArr = ec2Var2.J2;
        ArrayList arrayList = ec2Var2.Q4;
        y57 y57Var = ec2Var2.Q5;
        int i6 = 0;
        if (y57Var.T == 0 && (((!ec2Var2.Z4 && !ec2Var2.b5) || y57Var.C4()) && !arrayList.isEmpty())) {
            y57 y57Var2 = ec2Var2.Q5;
            if (y57Var2.D == 17 && y57Var2.p4()) {
                int x = (int) motionEvent.getX();
                int P1 = (int) ec2Var2.P1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((ec2Var2.i5 == -1 && !ec2Var2.q5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    if (ec2Var2.t5 != -1) {
                        ec2Var2.playSoundEffect(0);
                        if (ec2Var2.Q5 != null && (yb2Var = ec2Var2.fb) != null && ec2Var2.t5 == 0) {
                            yb2Var.m2(ec2Var2);
                        }
                        ec2Var2.t5 = -1;
                        h();
                        return false;
                    }
                    if (ec2Var2.y5) {
                        ec2Var2.playSoundEffect(0);
                        ec2Var2.G0();
                        ec2Var2.y5 = false;
                        h();
                        return false;
                    }
                    if (ec2Var2.q5) {
                        ec2Var2.playSoundEffect(0);
                        ec2Var2.G0();
                        ec2Var2.q5 = false;
                        ec2Var2.t5 = -1;
                        h();
                        return false;
                    }
                    t76 t76Var = ec2Var2.r4;
                    if (t76Var != null) {
                        CharacterStyle characterStyle = t76Var.i;
                        if (characterStyle instanceof URLSpan) {
                            ec2Var2.fb.L(ec2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(ec2Var2);
                        }
                        ec2Var2.i3(4);
                        return false;
                    }
                    if (ec2Var2.i5 == -1) {
                        return false;
                    }
                    ec2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        dc2 dc2Var = (dc2) arrayList.get(ec2Var2.i5);
                        ImageReceiver imageReceiver = dc2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = dc2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = dc2Var.s.unshuffled_index;
                        yb2 yb2Var2 = ec2Var2.fb;
                        if (yb2Var2 != null) {
                            yb2Var2.m(ec2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (ec2Var2.Q5.r1) {
                        Toast.makeText(ec2Var2.getContext(), sc6.M0(ec2Var2.Q5.C4() ? 2131748239 : 2131748237, null), 1).show();
                    } else {
                        dc2 dc2Var2 = (dc2) arrayList.get(ec2Var2.i5);
                        TLRPC.PollAnswer pollAnswer2 = dc2Var2.s;
                        if (ec2Var2.W4 || ec2Var2.X4) {
                            new ArrayList().add(pollAnswer2);
                            ec2Var2.fb.s0(ec2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                ec2Var = ec2Var2;
                                ec2Var2.fb.c1(ec2Var, arrayList2, dc2Var2.j, gl.M(50.0f) + dc2Var2.a, ec2Var2.hb + dc2Var2.b);
                            } else {
                                TLRPC.Poll poll = ec2Var2.j5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = ec2Var2.i5;
                                    ec2Var2.d5 = i8;
                                    ec2Var2.Z4 = true;
                                    ec2Var2.h5 = 0.0f;
                                    ec2Var2.f5 = true;
                                    ec2Var2.e5 = 360.0f;
                                    ec2Var2.g5 = false;
                                    if (dc2Var2.t != null) {
                                        ec2Var2.P3(i8, true);
                                    } else {
                                        ec2Var2.a5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        ec2Var = ec2Var2;
                                        ec2Var2.fb.c1(ec2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = ec2Var2.Q5.x1.contains(pollAnswer2);
                                    y57 y57Var3 = ec2Var2.Q5;
                                    if (contains) {
                                        y57Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        ec2Var2.f7[ec2Var2.i5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        y57Var3.x1.add(pollAnswer2);
                                        ec2Var2.f7[ec2Var2.i5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            ec2Var2 = ec2Var;
                        }
                    }
                    ec2Var2.i5 = -1;
                    ec2Var2.invalidate();
                    return false;
                }
                ec2Var2.i5 = -1;
                ec2Var2.q5 = false;
                ec2Var2.t5 = -1;
                ec2Var2.y5 = false;
                ec2Var2.i3(4);
                int i9 = ec2Var2.w5;
                if (i9 != -1 && ec2Var2.x5 != -1 && Math.abs(x - i9) < gl.M(20.0f) && Math.abs(P1 - ec2Var2.x5) < gl.M(20.0f)) {
                    ec2Var2.y5 = true;
                    h();
                    ec2Var2.invalidate();
                    return true;
                }
                if (ec2Var2.r5 && (i4 = ec2Var2.o5) != -1 && x >= i4 && x <= gl.M(40.0f) + i4 && P1 >= (i5 = ec2Var2.p5) && P1 <= gl.M(40.0f) + i5) {
                    ec2Var2.q5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(ec2Var2.o5 - gl.M(8.0f), ec2Var2.p5 - gl.M(8.0f), gl.M(32.0f) + ec2Var2.o5, gl.M(32.0f) + ec2Var2.p5);
                        drawableArr[0].setHotspot(x, P1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    ec2Var2.invalidate();
                    return true;
                }
                if (ec2Var2.Q5.M0) {
                    h();
                    ec2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    dc2 dc2Var3 = (dc2) arrayList.get(i10);
                    int M = (dc2Var3.b + ec2Var2.hb) - gl.M(13.0f);
                    StaticLayout staticLayout = dc2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = dc2Var3.m;
                        if (f >= f2) {
                            float f3 = P1;
                            float f4 = dc2Var3.n;
                            if (f3 >= f4 && !ec2Var2.Q5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = P1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= dc2Var3.p.getHeight()) {
                                    int lineForVertical = dc2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = dc2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = dc2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + dc2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) dc2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof uac) || uac.h) && !gl.B1())) {
                                            t76 t76Var2 = ec2Var2.r4;
                                            if (t76Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    yc4.g(e, z2);
                                                    i3 = dc2Var3.a;
                                                    if (x >= i3) {
                                                        if (P1 > gl.M(26.0f) + M + dc2Var3.c) {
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
                                                    yc4.g(e, z2);
                                                    i3 = dc2Var3.a;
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
                                            p76Var.l(t76Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            kqb kqbVar = ec2Var2.dc;
                                            float[] fArr = ec2.Jd;
                                            t76 t76Var3 = new t76(clickableSpan, kqbVar, f, f3, 0);
                                            ec2Var2.r4 = t76Var3;
                                            t76Var3.d(pqb.v0(ec2Var2.Q5.O3() ? pqb.Dc : pqb.Ce, ec2Var2.dc));
                                            ec2Var2.y0 = i10;
                                            ec2Var2.v4 = 4;
                                            ec2Var2.x();
                                            try {
                                                i76 b = ec2Var2.r4.b();
                                                int[] Z1 = ec2.Z1(spannable, ec2Var2.r4.i);
                                                b.d(dc2Var3.p, Z1[i], 0.0f);
                                                dc2Var3.p.getSelectionPath(Z1[i], Z1[1], b);
                                            } catch (Exception e4) {
                                                yc4.g(e4, true);
                                            }
                                            p76Var.a(ec2Var2.r4, 4);
                                            try {
                                                ec2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                yc4.g(e, z2);
                                                i3 = dc2Var3.a;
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
                    i3 = dc2Var3.a;
                    if (x >= i3 && x <= (i3 + ec2Var2.b7) - gl.M(31.0f) && P1 >= M) {
                        if (P1 > gl.M(26.0f) + M + dc2Var3.c) {
                            ec2Var2.i5 = i10;
                            mj8 mj8Var = dc2Var3.x;
                            boolean z5 = (mj8Var == null || !mj8Var.h || x <= (dc2Var3.a + ec2Var2.b7) - gl.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                dc2Var3.w.setHotspot(x, P1);
                                dc2Var3.w.setState(iArr2);
                                ec2Var2.invalidate();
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
                if (!z4 && this.s && (yi8Var = this.l) != null) {
                    hf0 hf0Var = yi8Var.a;
                    if (yi8Var.getBounds().contains(x, P1)) {
                        hf0Var.setHotspot(x, P1);
                        hf0Var.setState(yi8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    ec2Var2.t5 = i2;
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
        oj8 oj8Var;
        oj8 oj8Var2;
        ec2 ec2Var = this.a;
        y57 y57Var = ec2Var.Q5;
        if (y57Var != null && y57Var.D == 17 && !y57Var.n4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) ec2Var.P1(motionEvent);
            oj8 oj8Var3 = this.m;
            if (oj8Var3 != null) {
                if (oj8Var3.Y && oj8Var3.a.f && oj8Var3.L.e(x - oj8Var3.M, P1 - oj8Var3.N, action)) {
                    if (action == 0) {
                        ec2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ec2Var.g1 = true;
                    ec2Var.invalidate();
                    return true;
                }
                oj8 oj8Var4 = this.m;
                if ((oj8Var4.Y || oj8Var4.X) && oj8Var4.k(x, P1, action)) {
                    ec2Var.g1 = true;
                    ec2Var.invalidate();
                    return true;
                }
            }
            if (ec2Var.Q5.L0 && (oj8Var2 = this.n) != null) {
                if (oj8Var2.Y && oj8Var2.a.f && oj8Var2.L.e(x - oj8Var2.M, P1 - oj8Var2.N, action)) {
                    if (action == 0) {
                        ec2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ec2Var.g1 = true;
                    ec2Var.invalidate();
                    return true;
                }
                oj8 oj8Var5 = this.n;
                if ((oj8Var5.Y || oj8Var5.X) && oj8Var5.k(x, P1, action)) {
                    ec2Var.g1 = true;
                    ec2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                oj8 oj8Var6 = this.m;
                if (oj8Var6 != null && oj8Var6.T && oj8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    ec2Var.invalidate();
                    return true;
                }
                if (ec2Var.Q5.L0 && (oj8Var = this.n) != null && oj8Var.T && oj8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    ec2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                ec2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    oj8 oj8Var7 = this.m;
                    ImageReceiver imageReceiver = oj8Var7.b;
                    TLRPC.MessageMedia messageMedia = oj8Var7.U;
                    yb2 yb2Var = ec2Var.fb;
                    if (yb2Var != null) {
                        yb2Var.m(ec2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    oj8 oj8Var8 = this.n;
                    ImageReceiver imageReceiver2 = oj8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = oj8Var8.U;
                    yb2 yb2Var2 = ec2Var.fb;
                    if (yb2Var2 != null) {
                        yb2Var2.m(ec2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                ec2Var.invalidate();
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
        ec2 ec2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = ec2Var.f7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = ec2Var.f7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new lc0(ec2Var.a6, ec2Var, gl.M(16.0f), gl.M(7.0f), gl.O(1.0f));
                return;
            }
            return;
        }
        ec2Var.f7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = ec2Var.f7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, ec2Var.dc, ec2Var);
            ec2Var.f7[i3].k(false);
            ec2Var.f7[i3].j(true);
            ec2Var.f7[i3].d(9);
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
        ec2 ec2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f4;
        lc2 lc2Var;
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
        y47 y47Var;
        ck8 ck8Var;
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
        mj8 mj8Var;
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
        ec2 ec2Var2 = this.a;
        ArrayList arrayList3 = ec2Var2.Q4;
        int[] iArr2 = ec2Var2.L2;
        Drawable[] drawableArr2 = ec2Var2.J2;
        RectF rectF3 = ec2Var2.c4;
        lc2 lc2Var2 = ec2Var2.vb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (ec2Var2.Q5.O3()) {
            a2 = ec2Var2.a2(pqb.Wc);
            a22 = ec2Var2.a2(ec2Var2.A2() ? pqb.ec : pqb.jc);
            a23 = ec2Var2.a2(pqb.Yc);
        } else {
            a2 = ec2Var2.a2(pqb.Vc);
            a22 = ec2Var2.a2(ec2Var2.A2() ? pqb.fe : pqb.ee);
            a23 = ec2Var2.a2(pqb.Xc);
        }
        pqb.O2.setColor(a2);
        TextPaint textPaint = pqb.P2;
        textPaint.linkColor = a23;
        textPaint.setColor(a2);
        pqb.M2.setColor(a2);
        pqb.T2.setColor(a22);
        pqb.F2.setColor(a22);
        pqb.I2.setColor(a22);
        canvas4.save();
        int i37 = ec2Var2.Q5.L0 ? this.g : 0;
        if (lc2Var2.i3) {
            float f18 = i37;
            f = gl.S1(lc2Var2.h3 ? this.g : 0.0f, f18, lc2Var2.L1);
            float f19 = f - f18;
            canvas4.translate(0.0f, f19);
            f2 = f19;
        } else {
            f = i37;
            f2 = 0.0f;
        }
        float f20 = f2;
        if (lc2Var2.G2) {
            int i38 = ec2Var2.hb;
            i = a2;
            i2 = a22;
            f3 = 0.0f;
            canvas4.translate(0.0f, gl.V1(lc2Var2.L1, lc2Var2.H2, i38) + (-i38));
        } else {
            i = a2;
            i2 = a22;
            if (lc2Var2.u2) {
                float f21 = ec2Var2.hb;
                float f22 = lc2Var2.L1;
                float A = me4.A(1.0f, f22, lc2Var2.v2, f21 * f22);
                if (ec2Var2.Q5.m5()) {
                    A -= ec2Var2.hb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, A);
            } else {
                f3 = 0.0f;
            }
        }
        if (lc2Var2.x0) {
            canvas4.translate(f3, lc2Var2.k0);
        }
        if (ec2Var2.Q5.O3()) {
            M = gl.M(11.0f) + (ec2Var2.d7 - ec2Var2.b7);
        } else {
            M = ec2Var2.Y6 ? gl.M(91.0f) : ec2Var2.b3() ? gl.M(68.0f) : gl.M(20.0f);
        }
        boolean z = lc2Var2.x0;
        if (z) {
            M += lc2Var2.h0;
        }
        float f23 = M;
        float f24 = ec2Var2.b7;
        if (z) {
            f24 += lc2Var2.i0 - lc2Var2.h0;
        }
        float f25 = f24;
        int M3 = (int) (f23 - gl.M(9.0f));
        float f26 = f23 + f25;
        int M4 = (int) (f26 - gl.M(22.0f));
        if (f > gl.M(8.0f)) {
            if (ec2Var2.n8 == null) {
                ec2Var2.n8 = new id9(ec2Var2);
            }
            RectF rectF4 = gl.P;
            rectF4.set(0.0f, gl.M(5.0f), f25 - gl.M(33.0f), f - gl.M(3.0f));
            rectF4.offset(f23 + gl.M(1.0f), ((((gl.M(10.0f) + ec2Var2.hb) + this.q) + ec2Var2.u3) + i37) - f);
            ec2Var2.n8.a(ec2Var2.Q5, ec2Var2.wa, ec2Var2.xa, ec2Var2.dc, 3);
            int i39 = a23;
            i5 = i37;
            int i40 = i2;
            iArr = iArr2;
            drawableArr = drawableArr2;
            i4 = M4;
            j = j4;
            int i41 = i;
            ec2Var2.n8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
            canvas4 = canvas;
            ec2Var2.n8.f(canvas4, rectF4, 1.0f);
            if (ec2Var2.q3 != null) {
                int color = pqb.a3.getColor();
                pqb.a3.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                oj8 oj8Var = this.n;
                if (oj8Var != null && oj8Var.T) {
                    int M5 = gl.M(10.0f) + ((int) rectF4.left);
                    int M6 = (((int) (rectF4.top + (this.g - gl.M(8.0f)))) - this.f) - gl.M(8.0f);
                    this.n.setBounds(M5, M6, this.e + M5, this.f + M6);
                    this.n.b(ec2Var2.Q5.N3());
                    oj8 oj8Var2 = this.n;
                    ec2Var2.a2(ec2Var2.Q5.N3() ? pqb.Ec : pqb.Ze);
                    enb enbVar = oj8Var2.r;
                    if (enbVar != null) {
                        enbVar.m(i41);
                    }
                    enb enbVar2 = oj8Var2.s;
                    if (enbVar2 != null) {
                        enbVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = pqb.Y2.getColor();
                    pqb.Y2.setColor(ec2Var2.n8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + gl.M(10.0f), rectF4.top + gl.M(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    pqb.Y2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != ec2Var2.n8.h()) {
                            this.i = ec2Var2.n8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        ec2Var2.w5 = ((int) rectF4.right) - gl.M(16.33f);
                        ec2Var2.x5 = gl.M(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, ec2Var2.w5, ec2Var2.x5);
                        int A2 = dp1.A(2, ec2Var2.w5, this.h);
                        int y = dp1.y(2, ec2Var2.x5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(A2, y, drawable.getIntrinsicWidth() + A2, this.h.getIntrinsicHeight() + y);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                pqb.b3.setColor(pqb.a3.getColor());
                pqb.b3.linkColor = i39;
                float M7 = rectF4.left + gl.M(10.0f);
                ec2Var2.u5 = M7;
                float M8 = rectF4.top + gl.M(25.0f);
                ec2Var2.v5 = M8;
                w57 w57Var = ec2Var2.q3;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                lc2Var = lc2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                ec2Var2.f1(M7, M8, canvas, w57Var.e, w57Var.d, true, 1.0f, true, false, false, true);
                float M9 = rectF4.left + gl.M(10.0f);
                float M10 = rectF4.top + gl.M(25.0f);
                w57 w57Var2 = ec2Var2.q3;
                ec2Var2.I0(M9, M10, canvas, w57Var2.e, ec2Var2.Ra, true, 1.0f, w57Var2.d, true);
                ec2Var = ec2Var2;
                canvas4 = canvas;
                canvas4.restore();
                pqb.a3.setColor(color);
            } else {
                f4 = 1.0f;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                lc2Var = lc2Var2;
                i = i41;
                arrayList = arrayList3;
                ec2Var = ec2Var2;
            }
        } else {
            i3 = M3;
            i4 = M4;
            j = j4;
            i5 = i37;
            ec2Var = ec2Var2;
            drawableArr = drawableArr2;
            rectF = rectF3;
            i6 = i2;
            f4 = 1.0f;
            lc2Var = lc2Var2;
            arrayList = arrayList3;
            iArr = iArr2;
        }
        if (ec2Var.o2 != null) {
            canvas4.save();
            canvas4.translate(f23 + ec2Var.getExtraTextX(), gl.M(15.0f) + ec2Var.hb + this.q + ec2Var.u3 + i5);
            int alpha = pqb.O2.getAlpha();
            if (lc2Var.l3 != null) {
                pqb.O2.setAlpha((int) (lc2Var.L1 * alpha));
            }
            ec2Var.o2.draw(canvas4);
            StaticLayout staticLayout2 = ec2Var.o2;
            gm.drawAnimatedEmojis(canvas4, staticLayout2, ec2Var.Qa, 0.0f, null, 0.0f, 0.0f, 0.0f, lc2Var.l3 != null ? lc2Var.L1 : f4, ec2Var.L1(1, staticLayout2.getPaint().getColor()));
            if (lc2Var.l3 != null) {
                pqb.O2.setAlpha(alpha);
            }
            int height = ec2Var.o2.getHeight();
            if (lc2Var.l3 != null) {
                pqb.O2.setAlpha((int) ((f4 - lc2Var.L1) * alpha));
                lc2Var.l3.draw(canvas4);
                pqb.O2.setAlpha(alpha);
                StaticLayout staticLayout3 = lc2Var.l3;
                gm.drawAnimatedEmojis(canvas4, staticLayout3, lc2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - lc2Var.L1, ec2Var.L1(1, staticLayout3.getPaint().getColor()));
                i7 = gl.V1(lc2Var.L1, lc2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        oj8 oj8Var3 = this.m;
        if (oj8Var3 == null || !oj8Var3.T) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int M11 = (gl.M(ec2Var.hb > 0 ? 11.0f : 5.0f) + ec2Var.hb) - ((int) f20);
            f5 = f23;
            int M12 = gl.M(2.0f) + (((int) f5) - gl.M(9.0f));
            this.m.setBounds(M12, M11, this.o + M12, this.p + M11);
            this.m.b(ec2Var.Q5.N3());
            oj8 oj8Var4 = this.m;
            ec2Var.a2(ec2Var.Q5.N3() ? pqb.Ec : pqb.Ze);
            enb enbVar3 = oj8Var4.r;
            i9 = i;
            if (enbVar3 != null) {
                enbVar3.m(i9);
            }
            enb enbVar4 = oj8Var4.s;
            i8 = i6;
            if (enbVar4 != null) {
                enbVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int M13 = gl.M(20.0f) + i7 + ec2Var.hb + this.q + ec2Var.u3 + i5;
        if (ec2Var.e3 != null) {
            canvas4.save();
            canvas4.translate(ec2Var.g3 + f5 + ec2Var.getExtraTextX(), M13);
            ec2Var.e3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia n1 = y57.n1(ec2Var.Q5.k);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                if (!tL_messageMediaPoll.poll.quiz || (!(ec2Var.W4 || ec2Var.X4 || ec2Var.Y4 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    ec2Var.o5 = -1;
                } else {
                    Drawable b2 = ec2Var.b2(ec2Var.Q5.O3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (ec2Var.Z4) {
                        b2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        b2.setAlpha(ep7.d4);
                    }
                    ec2Var.o5 = (int) (((f26 - gl.M(23.0f)) - b2.getIntrinsicWidth()) - gl.M(8.0f));
                    ec2Var.p5 = M13 - gl.M(6.0f);
                    int w = dp1.w(2, ec2Var.o5, b2);
                    f7 = 0.3f;
                    int i42 = dp1.i(2, ec2Var.p5, b2);
                    i10 = 2;
                    if (ec2Var.r5) {
                        float f27 = ec2Var.s5;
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
                    f17 = ec2Var.s5;
                    int intrinsicWidth2 = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                    b2.setBounds(w - intrinsicWidth2, i42 - intrinsicHeight2, w + intrinsicWidth2, i42 + intrinsicHeight2);
                    b2.draw(canvas4);
                }
            } else {
                f6 = 2.0f;
                f7 = 0.3f;
                i10 = 2;
                ec2Var.o5 = -1;
            }
            if (this.I == null || ec2Var.j6) {
                r12 = 0;
            } else {
                r12 = 0;
                int ceil = (int) Math.ceil(ec2Var.e3.getLineLeft(0));
                int i43 = ec2Var.g3;
                if (i43 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(ec2Var.e3.getLineWidth(0))) + f5 + gl.M(7.0f) + ec2Var.getExtraTextX();
                } else {
                    if (i43 != 0) {
                        M2 = (i43 + f5) - gl.M(23.0f);
                        extraTextX = ec2Var.getExtraTextX();
                    } else {
                        M2 = (ceil + f5) - gl.M(23.0f);
                        extraTextX = ec2Var.getExtraTextX();
                    }
                    f16 = M2 - extraTextX;
                }
                if (ec2Var.c5 && this.C) {
                    lc0 lc0Var = this.I;
                    boolean z2 = ec2Var.b5;
                    float f28 = this.r;
                    if (z2) {
                        f28 = (f4 - f28) / f7;
                    }
                    lc0Var.setAlpha((int) (bwe.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(ep7.d4);
                }
                this.I.setBounds((int) f16, M13 - gl.M(1.0f), (int) (this.I.c.d.f.a + f16), gl.M(16.0f) + (M13 - gl.M(1.0f)));
                lc0 lc0Var2 = this.I;
                Paint paint = ec2Var.L6.c;
                lc0Var2.c(canvas4);
            }
        } else {
            f6 = 2.0f;
            r12 = 0;
            f7 = 0.3f;
            i10 = 2;
        }
        if (((ec2Var.X4 || ec2Var.W4 || ec2Var.Y4) && !ec2Var.Z4) || (poll2 = ec2Var.j5) == null || !poll2.quiz || poll2.close_period == 0 || !ec2Var.j6) {
            i11 = i9;
            i12 = i8;
            f8 = 13.0f;
            i13 = -1;
            j2 = j;
        } else {
            i12 = i8;
            long max = Math.max(0L, (ec2Var.j5.close_date * 1000) - ConnectionsManager.getInstance(ec2Var.a6).getCurrentTimeMillis());
            i11 = i9;
            if (this.z != null) {
                f15 = 1000.0f;
            } else {
                f15 = 1000.0f;
            }
            this.z = gl.i0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(pqb.T2.measureText(r6));
            this.y = max;
            if (max <= 0 && !ec2Var.X4) {
                if (ec2Var.Q5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    ec2Var.Q5.w0 = 0L;
                }
                ec2Var.fb.d2();
            }
            int M14 = (ec2Var.L6.getBounds().right - this.A) - gl.M(ec2Var.Q5.O3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                pqb.T2.setColor(ec2Var.a2(ec2Var.Q5.O3() ? pqb.ha : pqb.ga));
            }
            if (this.B) {
                pqb.T2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, M14, gl.M(11.0f) + M13, pqb.T2);
            pqb.Z1.setColor(pqb.T2.getColor());
            int w2 = ck9.w(13.0f, this.A, M14);
            int M15 = gl.M(5.1f);
            int M16 = gl.M(6.0f) + M13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(w2 - M15, M16 - M15, w2 + M15, M15 + M16);
                float min = (max / (Math.min(60, ec2Var.j5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, pqb.Z1);
                ec2Var.m5.a(min, ec2Var.Z4 ? 1.0f - this.r : 1.0f, canvas, pqb.Z1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(w2, M16, M15, pqb.Z1);
            }
            if (max > 60000 || this.H != 0.0f) {
                pqb.Z1.setAlpha((int) (this.H * 255.0f));
                float f30 = w2;
                canvas4.drawLine(f30 - (gl.M(2.1f) * this.H), M16 - gl.M(7.5f), (gl.M(2.1f) * this.H) + f30, M16 - gl.M(7.5f), pqb.Z1);
                float f31 = M16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (gl.M(3.0f) * this.H), f30, f31, pqb.Z1);
                if (max <= 60000) {
                    j2 = j;
                    float f32 = this.H - (j2 / 180.0f);
                    this.H = f32;
                    if (f32 < 0.0f) {
                        this.H = 0.0f;
                    }
                    ec2Var.invalidate();
                }
            }
            j2 = j;
            ec2Var.invalidate();
        }
        if (drawableArr[r12] != null && ((i36 = iArr[r12]) == 1 || i36 == 3)) {
            if (i36 == 3) {
                canvas4.save();
                float f33 = ec2Var.s5;
                canvas4.scale(f33, f33, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
                canvas4.restore();
            }
        }
        boolean C4 = ec2Var.Q5.C4();
        TLRPC.Poll poll3 = ec2Var.j5;
        boolean z3 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z4 = (C4 && ec2Var.Q5.q()) ? true : r12;
        boolean z5 = (ec2Var.W4 && !this.w && this.v) ? true : r12;
        if (!this.C || z5) {
            f9 = 255.0f;
        } else {
            boolean z6 = ec2Var.b5;
            float f34 = this.r;
            if (z6) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i44 = (int) f9;
        int max2 = Math.max(ec2Var.S4, (int) r12);
        while (true) {
            int i45 = ec2Var.T4;
            if (i45 == i13) {
                i45 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i45, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            dc2 dc2Var = (dc2) arrayList4.get(max2);
            dc2Var.a = (int) f5;
            int i46 = dc2Var.b;
            int i47 = dc2Var.c;
            if (dc2Var.A != null) {
                i46 = gl.V1(lc2Var.L1, dc2Var.C, i46);
                i47 = gl.V1(lc2Var.L1, dc2Var.D, i47);
            }
            int i48 = i47;
            TLRPC.TodoItem todoItem = dc2Var.t;
            if ((todoItem == null || todoItem.id != ec2Var.c6) && (((bArr = ec2Var.e6) == null || Arrays.equals(dc2Var.s.option, bArr)) && ((pollAnswer = dc2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, ec2Var.d6)))) {
                canvas4.save();
                int i49 = i12;
                int p1 = pqb.p1(0.12f, i49);
                if (dc2Var.v != p1) {
                    hf0 hf0Var = dc2Var.w;
                    dc2Var.v = p1;
                    i18 = i44;
                    pqb.F1(hf0Var, p1, false);
                } else {
                    i18 = i44;
                }
                long j5 = j2;
                dc2Var.w.setBounds((int) (f5 - gl.M(8.0f)), (ec2Var.hb + i46) - gl.M(f8), (int) (f26 - gl.M(23.0f)), gl.M(f8) + ec2Var.hb + i46 + i48);
                dc2Var.w.draw(canvas4);
                canvas4.restore();
                mj8 mj8Var2 = dc2Var.x;
                if (mj8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    mj8Var2.setBounds(i19, (ec2Var.hb + i46) - gl.M(f8), i21, gl.M(f8) + ec2Var.hb + i46 + i48);
                    i20 = i11;
                    dc2Var.x.k(i20);
                    mj8 mj8Var3 = dc2Var.x;
                    Paint paint2 = ec2Var.L6.c;
                    mj8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                dc2Var.m = gl.M(z4 ? 48.0f : 35.0f) + f5;
                dc2Var.n = ec2Var.hb + i46;
                canvas4.translate(gl.M(z4 ? 48.0f : 35.0f) + f5, i46 + ec2Var.hb);
                if (lc2Var.x0) {
                    canvas4.translate(0.0f, lc2Var.k0);
                }
                int alpha2 = pqb.P2.getAlpha();
                if (dc2Var.A != null) {
                    i22 = alpha2;
                    pqb.P2.setAlpha((int) (alpha2 * lc2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (C4 && z4 && dc2Var.q != null && (checkBoxBase2 = ec2Var.f7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-gl.M(7.66f)) * progress);
                    dc2Var.n = ((-gl.M(7.66f)) * progress) + dc2Var.n;
                }
                if (max2 == ec2Var.y0 && ec2Var.u4.h(canvas4, 4)) {
                    ec2Var.invalidate();
                }
                if (dc2Var.o && (mj8Var = dc2Var.x) != null) {
                    canvas4.translate(-mj8Var.d(gl.M(7.0f)), 0.0f);
                }
                dc2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = dc2Var.p;
                cm cmVar = dc2Var.r;
                if (dc2Var.A != null) {
                    int i50 = i20;
                    f12 = lc2Var.L1;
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
                gm.drawAnimatedEmojis(canvas, staticLayout4, cmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, ec2Var.L1(1, staticLayout4.getPaint().getColor()));
                if (dc2Var.A != null) {
                    pqb.P2.setAlpha((int) ((1.0f - lc2Var.L1) * i51));
                    dc2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = dc2Var.A;
                    gm.drawAnimatedEmojis(canvas, staticLayout5, dc2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - lc2Var.L1, ec2Var.L1(1, staticLayout5.getPaint().getColor()));
                    pqb.P2.setAlpha(i51);
                }
                canvas.restore();
                if (C4 && z4 && dc2Var.q != null && (checkBoxBase = ec2Var.f7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        enb enbVar5 = dc2Var.q;
                        enbVar5.p = f25 - gl.M(8.0f);
                        enbVar5.c(0.0f, (dc2Var.q.h() / f6) + (dc2Var.p.getHeight() - gl.M(6.0f)), progress2, i49, canvas);
                        i29 = i49;
                        canvas2 = canvas;
                        pqb.P2.setAlpha(i51);
                        if (!C4 || ((!ec2Var.W4 || (!this.w && this.v)) && !ec2Var.X4 && !ec2Var.Y4 && ((!this.x || (this.v && !this.w)) && (!this.C || z5)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = ec2Var.j5;
                            if (poll4 == null || !poll4.quiz) {
                                pqb.S1.setColor(ec2Var.a2(ec2Var.Q5.O3() ? pqb.qc : pqb.oe));
                            } else {
                                boolean z7 = dc2Var.l;
                                y57 y57Var = ec2Var.Q5;
                                int i52 = z7 ? y57Var.O3() ? pqb.fa : pqb.ea : y57Var.O3() ? pqb.ha : pqb.ga;
                                if (!ec2Var.L6.l() || pqb.d1(i52)) {
                                    pqb.S1.setColor(ec2Var.a2(i52));
                                } else {
                                    pqb.S1.setColor(ec2Var.a2(ec2Var.Q5.O3() ? pqb.qc : pqb.oe));
                                }
                            }
                            if (this.C && !z5) {
                                float f35 = i28;
                                pqb.M2.setAlpha((int) ((pqb.M2.getAlpha() / 255.0f) * f35));
                                pqb.S1.setAlpha((int) (f35 * (pqb.S1.getAlpha() / 255.0f)));
                            }
                            boolean z8 = dc2Var.i || dc2Var.k || ((poll = ec2Var.j5) != null && poll.quiz && dc2Var.l && (ec2Var.W4 || ec2Var.X4 || ec2Var.Y4 || (this.x && (!this.v || this.w))));
                            int i53 = dc2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(bwe.b((int) Math.ceil(((dc2Var.d - i53) * this.r) + i53), 0, 100)));
                            float ceil2 = (-gl.M(6.5f)) - ((int) Math.ceil(pqb.M2.measureText(format)));
                            float M17 = gl.M(14.0f);
                            if (!z8 || (staticLayout = dc2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = ec2Var.U4;
                                    canvas2.drawText(format, ceil2, M17 + f14, pqb.M2);
                                    int M18 = ec2Var.b7 - gl.M(76.0f);
                                    float f36 = dc2Var.h;
                                    float f37 = ((dc2Var.g - f36) * this.r) + f36;
                                    if (z5) {
                                        int color3 = pqb.S1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float M19 = M18 - (this.u ? gl.M(37.33f) : 0);
                                        i35 = i25;
                                        pqb.S1.setColor(en2.o(i35, (alpha3 << 4) / ep7.d4));
                                        float f38 = f37 * M19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - gl.M(f6), 0.0f), gl.M(6.0f) + i48, M19, gl.M(11.0f) + i48);
                                        canvas2.drawRoundRect(rectF2, gl.M(f6), gl.M(f6), pqb.S1);
                                        pqb.S1.setColor(color3);
                                        rectF2.set(0.0f, gl.M(6.0f) + i48, f38, gl.M(11.0f) + i48);
                                        canvas2.drawRoundRect(rectF2, gl.M(f6), gl.M(f6), pqb.S1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z8) {
                                        i25 = i35;
                                    } else {
                                        float M20 = rectF2.left - gl.M(15.5f);
                                        float centerY = rectF2.centerY() + ec2Var.U4;
                                        float M21 = gl.M(7.0f);
                                        float M22 = gl.M(z3 ? 4.5f : 7.0f);
                                        float f39 = M20 - M21;
                                        float f40 = centerY - M21;
                                        float f41 = M20 + M21;
                                        float f42 = centerY + M21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = ec2Var.j5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || dc2Var.l) ? pqb.K4[ec2Var.Q5.O3() ? 1 : 0] : pqb.L4[ec2Var.Q5.O3() ? 1 : 0];
                                        jf0.w(drawable2, M20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (ec2Var.rd == null) {
                                            Paint paint3 = new Paint(1);
                                            ec2Var.rd = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        ec2Var.rd.setColor(pqb.S1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, M22, M22, ec2Var.rd);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, M17 + f14, pqb.M2);
                            int M182 = ec2Var.b7 - gl.M(76.0f);
                            float f362 = dc2Var.h;
                            float f372 = ((dc2Var.g - f362) * this.r) + f362;
                            if (z5) {
                            }
                            if (z8) {
                            }
                        }
                        if (!C4 || (!(ec2Var.W4 || ec2Var.X4 || ec2Var.Y4 || (this.x && (!this.v || this.w))) || z5 || this.C)) {
                            if (ec2Var.A2()) {
                                pqb.a2.setColor(ec2Var.a2(ec2Var.Q5.O3() ? pqb.rc : pqb.pe));
                            } else {
                                pqb.a2.setColor(ec2Var.a2(ec2Var.Q5.O3() ? pqb.sc : pqb.qe));
                            }
                            if (this.C && !z5) {
                                pqb.a2.setAlpha((int) ((255 - i28) * (pqb.a2.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-gl.M(f6), gl.M(f8) + i48, f25 - gl.M(z4 ? 71.0f : 58.0f), gl.M(f8) + i48, pqb.a2);
                            if (C4) {
                                if (ec2Var.Z4) {
                                    i31 = i24;
                                    if (i31 != ec2Var.d5 || z5) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (ec2Var.Q5.O3()) {
                                                pqb.X1.setColor(ec2Var.a2(ec2Var.A2() ? pqb.Lb : pqb.Kb));
                                            } else {
                                                pqb.X1.setColor(ec2Var.a2(ec2Var.A2() ? pqb.sd : pqb.rd));
                                            }
                                            if (this.C && !z5) {
                                                pqb.X1.setAlpha((int) ((255 - i28) * (pqb.X1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -gl.M(z4 ? 35.0f : 22.0f);
                                            float M23 = gl.M(9.0f);
                                            float M24 = gl.M(z3 ? 8.0f : 8.5f);
                                            if (z3) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - M24, M23 - M24, f43 + M24, M24 + M23, gl.M(4.0f), gl.M(4.0f), pqb.X1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, M23, M24, pqb.X1);
                                                if (!z5) {
                                                }
                                            }
                                            int M25 = gl.M(z3 ? 8.0f : 8.5f);
                                            i32 = pqb.k7;
                                            if (ec2Var.Q5.O3() && ec2Var.a2(i32) == -1) {
                                                i32 = pqb.rb;
                                            }
                                            ec2Var.f7[i24].h(-1, ec2Var.Q5.O3() ? pqb.qc : pqb.oe, i32);
                                            i33 = M25 / 2;
                                            ec2Var.f7[i24].e((-gl.M(z4 ? 35.0f : 22.0f)) - i33, gl.M(9.0f) - i33, M25, M25);
                                            ec2Var.f7[i24].i(z3 ? gl.M(5.0f) : 0.0f);
                                            ec2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                                            ec2Var.f7[i24].a(canvas3);
                                            if (dc2Var.t != null && dc2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = ec2Var.f7[i24].getProgress();
                                                float S1 = gl.S1(0.5f, 1.0f, progress3);
                                                dc2Var.z.i0(gl.M(8.0f) + ((-gl.M(!z4 ? 35.0f : 22.0f)) - i33), gl.M(9.0f) - (gl.M(20.0f) / 2), gl.M(20.0f), gl.M(20.0f));
                                                ImageReceiver imageReceiver = dc2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), dc2Var.z.x(), ep7.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = dc2Var.z;
                                                canvas4.scale(S1, S1, imageReceiver2.L0, imageReceiver2.s());
                                                dc2Var.z.setAlpha(progress3);
                                                dc2Var.z.g(canvas4);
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
                                        pqb.X1.setColor(ec2Var.a2(ec2Var.Q5.O3() ? pqb.qc : pqb.oe));
                                        if (this.C && !z5) {
                                            pqb.X1.setAlpha((int) ((255 - i28) * (pqb.X1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-gl.M(z4 ? 35.0f : 22.0f)) - gl.M(8.5f), gl.M(9.0f) - gl.M(8.5f), gl.M(8.5f) + (-gl.M(23.0f)), gl.M(8.5f) + gl.M(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, ec2Var.e5, false, pqb.X1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z4) {
                                if (dc2Var.i) {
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
                                    this.K.setColor(ec2Var.a2(ec2Var.Q5.O3() ? pqb.qc : pqb.oe));
                                    canvas4.save();
                                    canvas4.translate(-gl.M(z4 ? 35.0f : 22.0f), gl.M(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    pqb.a2.setColor(ec2Var.a2(ec2Var.Q5.O3() ? pqb.qc : pqb.oe));
                                    canvas4.drawCircle(-gl.M(z4 ? 35.0f : 22.0f), gl.M(9.0f), gl.M(2.5f), pqb.a2);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (ec2Var.Q5.O3()) {
                            }
                            if (this.C) {
                                pqb.X1.setAlpha((int) ((255 - i28) * (pqb.X1.getAlpha() / 255.0f)));
                            }
                            float f432 = -gl.M(z4 ? 35.0f : 22.0f);
                            float M232 = gl.M(9.0f);
                            float M242 = gl.M(z3 ? 8.0f : 8.5f);
                            if (z3) {
                            }
                            int M252 = gl.M(z3 ? 8.0f : 8.5f);
                            i32 = pqb.k7;
                            if (ec2Var.Q5.O3()) {
                                i32 = pqb.rb;
                            }
                            ec2Var.f7[i24].h(-1, ec2Var.Q5.O3() ? pqb.qc : pqb.oe, i32);
                            i33 = M252 / 2;
                            ec2Var.f7[i24].e((-gl.M(z4 ? 35.0f : 22.0f)) - i33, gl.M(9.0f) - i33, M252, M252);
                            ec2Var.f7[i24].i(z3 ? gl.M(5.0f) : 0.0f);
                            ec2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                            ec2Var.f7[i24].a(canvas3);
                            if (dc2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = ec2Var.f7[i24].getProgress();
                                float S12 = gl.S1(0.5f, 1.0f, progress32);
                                dc2Var.z.i0(gl.M(8.0f) + ((-gl.M(!z4 ? 35.0f : 22.0f)) - i33), gl.M(9.0f) - (gl.M(20.0f) / 2), gl.M(20.0f), gl.M(20.0f));
                                ImageReceiver imageReceiver3 = dc2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), dc2Var.z.x(), ep7.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = dc2Var.z;
                                canvas4.scale(S12, S12, imageReceiver22.L0, imageReceiver22.s());
                                dc2Var.z.setAlpha(progress32);
                                dc2Var.z.g(canvas4);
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
                pqb.P2.setAlpha(i51);
                if (C4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (C4) {
                }
                if (ec2Var.A2()) {
                }
                if (this.C) {
                    pqb.a2.setAlpha((int) ((255 - i28) * (pqb.a2.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-gl.M(f6), gl.M(f8) + i48, f25 - gl.M(z4 ? 71.0f : 58.0f), gl.M(f8) + i48, pqb.a2);
                if (C4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (ec2Var.Q5.O3()) {
                }
                if (this.C) {
                }
                float f4322 = -gl.M(z4 ? 35.0f : 22.0f);
                float M2322 = gl.M(9.0f);
                float M2422 = gl.M(z3 ? 8.0f : 8.5f);
                if (z3) {
                }
                int M2522 = gl.M(z3 ? 8.0f : 8.5f);
                i32 = pqb.k7;
                if (ec2Var.Q5.O3()) {
                }
                ec2Var.f7[i24].h(-1, ec2Var.Q5.O3() ? pqb.qc : pqb.oe, i32);
                i33 = M2522 / 2;
                ec2Var.f7[i24].e((-gl.M(z4 ? 35.0f : 22.0f)) - i33, gl.M(9.0f) - i33, M2522, M2522);
                ec2Var.f7[i24].i(z3 ? gl.M(5.0f) : 0.0f);
                ec2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                ec2Var.f7[i24].a(canvas3);
                if (dc2Var.t != null) {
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
            dc2 dc2Var2 = (dc2) b00.g(1, arrayList5);
            int i58 = dc2Var2.b;
            int i59 = dc2Var2.c;
            if (dc2Var2.A != null) {
                i58 = gl.V1(lc2Var.L1, dc2Var2.C, i58);
                i59 = gl.V1(lc2Var.L1, dc2Var2.D, i59);
            }
            i14 = ec2Var.hb + i58 + i59;
        }
        if (this.s) {
            i15 = lc2Var.V2 ? gl.V1(lc2Var.L1, lc2Var.X2, ec2Var.Q1) : ec2Var.Q1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i57;
            i17 = i56;
        } else {
            int M26 = gl.M(f8) + i14;
            int M27 = gl.M(44.33f);
            yi8 yi8Var = this.l;
            TLRPC.Poll poll6 = ec2Var.j5;
            yi8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? pqb.I2 : pqb.F2).getColor());
            i16 = i57;
            i17 = i56;
            this.l.setBounds(i16, M26, i17, M27 + M26);
            this.l.draw(canvas4);
            if (ec2Var.fb != null) {
                canvas4.save();
                canvas4.translate(i16, M26);
                ec2Var.fb.h1(ec2Var);
                canvas4.restore();
            }
            if ((!ec2Var.W4 && !ec2Var.X4 && !ec2Var.Y4) || z5 || this.C) {
                int color4 = pqb.a2.getColor();
                if (ec2Var.A2()) {
                    pqb.a2.setColor(ec2Var.a2(ec2Var.Q5.O3() ? pqb.sc : pqb.qe));
                } else {
                    pqb.a2.setColor(ec2Var.a2(ec2Var.Q5.O3() ? pqb.rc : pqb.pe));
                }
                if (this.C && !z5) {
                    pqb.a2.setAlpha((int) ((255 - i54) * (pqb.a2.getAlpha() / 255.0f)));
                }
                float f45 = M26 + i15;
                canvas4.drawLine((f44 + gl.M(35.0f)) - gl.M(f6), f45, ((f44 + gl.M(35.0f)) + f25) - gl.M(58.0f), f45, pqb.a2);
                pqb.a2.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        ck8 ck8Var2 = this.k;
        float b = ck8Var2 != null ? ck8Var2.b() : 0.0f;
        float f46 = (C4 || (gnVar = ec2Var.z3) == null || !gnVar.isVisible()) ? 0.0f : 1.0f;
        boolean z9 = ec2Var.u2;
        float f47 = z9 ? 1.0f : 0.0f;
        if (z9) {
            int M28 = gl.M((ec2Var.Q5.O3() || ec2Var.C6 || ec2Var.K) ? f6 : 8.0f) + ec2Var.getCurrentBackgroundLeft();
            int M29 = gl.M(f8) + i14;
            if (ec2Var.Q5.O3()) {
                pqb.M2.setColor(ec2Var.a2(pqb.Ob));
            } else {
                pqb.M2.setColor(ec2Var.a2(pqb.Bd));
            }
            f10 = b;
            ec2Var.M2.set(M28, M29, ec2Var.D2 + M28, gl.M(44.0f) + M29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i55) {
                drawable3.setBounds(M28 - gl.M(this.b ? 6.0f : 0.0f), M29, ec2Var.D2 + M28, gl.M(44.0f) + M29);
                drawableArr[0].draw(canvas4);
            }
            if (ec2Var.Q5.S3() && (ck8Var = this.k) != null) {
                ck8Var.c(ec2Var.a2(ec2Var.Q5.O3() ? pqb.Ob : pqb.Bd));
                this.k.setBounds(i16, M29, i17, gl.M(44.0f) + M29);
                this.k.d((-gl.M(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (ec2Var.r2 != null) {
                canvas4.save();
                canvas4.translate(M28 + ec2Var.B2, gl.M(14.5f) + M29);
                ec2Var.r2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (ec2Var.y3 != null) {
                float M30 = ((1.0f - f46) * gl.M(6.0f)) + gl.M(25.0f) + i14;
                canvas4.save();
                if (lc2Var.x0) {
                    canvas4.translate(((ec2Var.getBackgroundDrawableRight() + lc2Var.i0) + (ec2Var.getBackgroundDrawableLeft() + lc2Var.h0)) / f6, M30);
                } else {
                    canvas4.translate((ec2Var.getBackgroundDrawableRight() + ec2Var.getBackgroundDrawableLeft()) / f6, M30);
                }
                ec2Var.y3.setBounds(-1, -1, 1, 1);
                gn gnVar2 = ec2Var.y3;
                TLRPC.Poll poll7 = ec2Var.j5;
                gnVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? pqb.I2 : pqb.F2).getColor());
                ec2Var.y3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (C4 || ec2Var.z3 == null) {
            f11 = 1.0f;
        } else {
            float M31 = (gl.M(3.0f) * f47) + me4.A(1.0f, f46, gl.M(6.0f), gl.M(41.0f) + i14);
            canvas4.save();
            if (lc2Var.x0) {
                canvas4.translate(((ec2Var.getBackgroundDrawableRight() + lc2Var.i0) + (ec2Var.getBackgroundDrawableLeft() + lc2Var.h0)) / f6, M31);
            } else {
                canvas4.translate((i16 + i17) / f6, M31);
            }
            ec2Var.z3.setBounds(-1, -1, 1, 1);
            gn gnVar3 = ec2Var.z3;
            TLRPC.Poll poll8 = ec2Var.j5;
            gnVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? pqb.I2 : pqb.F2).getColor());
            f11 = 1.0f;
            lr3.b(canvas4, ec2Var.z3, 1.0f - f10);
            canvas4.restore();
        }
        j(j6);
        canvas4.restore();
        if (f10 >= f11) {
            ec2Var.b0(true);
        }
        u39 u39Var = ec2Var.o3;
        if (u39Var != null) {
            if ((u39Var.e || u39Var.f) && (y47Var = ec2Var.L6) != null) {
                canvas4.save();
                canvas4.clipPath(y47Var.n());
                Paint paint6 = ec2Var.o3.i;
                y57 y57Var2 = ec2Var.Q5;
                int a24 = ec2Var.a2((y57Var2 == null || !y57Var2.O3() || ec2Var.Q5.t1) ? pqb.Ld : pqb.Rb);
                pqb.h1();
                paint6.setColor(pqb.p1(0.2f, a24));
                ec2Var.o3.c(canvas4, ec2Var.o0, ec2Var.u0, y47Var.getBounds(), ec2Var.R1(true));
                canvas.restore();
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.Q4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((dc2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        yi8 yi8Var = this.l;
        if (yi8Var != null) {
            yi8Var.a.setState(StateSet.NOTHING);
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
    public final void i(y57 y57Var, boolean z) {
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
        f79 f79Var;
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
        dc2 dc2Var;
        Boolean bool;
        hf0 Y;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i8;
        f79 f79Var2;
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
        dc2 dc2Var2;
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
        o7c o7cVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        gn gnVar;
        int currentTime;
        int i17;
        TLRPC.Message message2;
        o7c o7cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i18;
        boolean z17;
        int i19;
        y57 y57Var2 = y57Var;
        ec2 ec2Var = this.a;
        f79 f79Var3 = ec2Var.O;
        ArrayList arrayList5 = ec2Var.Q4;
        int i20 = ec2Var.a6;
        if (ec2Var.m5 == null) {
            ec2Var.m5 = new jvb();
        }
        ec2Var.Y4 = false;
        ec2Var.B0(0);
        ec2Var.v9 = true;
        ec2Var.F9 = !ec2Var.u6;
        ec2Var.O1 = false;
        int min = Math.min(gl.M(500.0f), y57Var2.l1());
        ec2Var.b7 = gl.M(31.0f) + min;
        TLRPC.MessageMedia n1 = y57.n1(y57Var2.k);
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
            ec2Var.X4 = z21;
            z2 = z18;
            ec2Var.Y4 = y57Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = sc6.L0(2131750647);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? sc6.L0(z23 ? 2131746164 : 2131754233) : z23 ? sc6.L0(2131746307) : sc6.L0(2131754234);
            }
            L0 = L02;
            ec2Var.j5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            ec2Var.k5 = pollResults2.results;
            ec2Var.l5 = pollResults2.total_voters;
            CharSequence charSequence6 = y57Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                y57Var2.l0();
                this.d = y57Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = ec2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = ec2Var.b7 - gl.M(38.0f);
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
                        this.n = new oj8(i20, ec2Var, ec2Var.dc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                    }
                    z17 = z19;
                    i19 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(y57Var2, tL_messageMediaPoll.results.solution_media, y57Var, i19, kj8.c(-3, y57Var2.k), !z);
                    oj8 oj8Var = this.n;
                    if (oj8Var.T) {
                        this.f = oj8Var.f(i19);
                    }
                    if (ec2Var.O0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(sc6.L0(2131746165), pqb.Y2, min - gl.M(30.0f), TextUtils.TruncateAt.END), pqb.Y2, min - gl.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                w57 w57Var = new w57(y57Var2, this.d, pqb.a3, i19 - gl.M(11.0f));
                ec2Var.q3 = w57Var;
                int M3 = gl.M(37.0f) + w57Var.b();
                int i22 = this.f;
                this.g = M3 + (i22 > 0 ? i22 + gl.M(14.0f) : 0);
                z3 = false;
                ec2Var.Ra = gm.update(0, (View) ec2Var, false, ec2Var.Ra, (ArrayList<v57>) ec2Var.q3.e);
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
            ec2Var.X4 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) n1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = sc6.L0((!todoList.others_can_complete || y57Var2.A0() == pdc.h(i20).e()) ? 2131748214 : 2131748334);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (y57Var2.L2 && (message2 = y57Var2.k) != null && (o7cVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = o7cVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        ec2Var.W4 = y57Var2.U4();
        this.w = y57Var2.E2();
        float f4 = f;
        this.x = svd.a(ok8.a(y57Var2), 7);
        if (ec2Var.W4) {
            y57Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = yv3.l(new SpannableStringBuilder(tL_textWithEntities.text), pqb.O2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable A5 = y57.A5(l, arrayList6, pqb.O2.getFontMetricsInt(), true);
            y57.a(A5, tL_textWithEntities.entities, ec2Var.Q5.O3(), false, false);
            charSequence = A5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, pqb.O2, (gl.M(2.0f) + min) - (ec2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        ec2Var.o2 = staticLayout;
        ec2Var.Qa = gm.update(0, (View) ec2Var, false, ec2Var.Qa, staticLayout);
        StaticLayout staticLayout2 = ec2Var.o2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i23 = 0; i23 < lineCount; i23++) {
                f2 = 0.0f;
                if (ec2Var.o2.getLineLeft(i23) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, pqb.T2, min, truncateAt), pqb.T2, (gl.M(2.0f) + min) - (ec2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        ec2Var.e3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = sc6.a0;
            if (!z8) {
                i17 = 0;
                if (z25) {
                    ec2Var.g3 = -((int) Math.ceil(ec2Var.e3.getLineLeft(0)));
                }
                ec2Var.g3 = i17;
            } else if (z25) {
                i17 = 0;
                ec2Var.g3 = i17;
            } else {
                ec2Var.g3 = (int) Math.ceil(r7 - ec2Var.e3.getLineWidth(0));
            }
        }
        int M4 = min - gl.M(y57Var2.O3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (ec2Var.j6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? pqb.I2 : pqb.F2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) n1;
                ellipsize = (ec2Var.Q5.O3() || ec2Var.Q5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? sc6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(y57.z0(tL_messageMediaToDo2))) : sc6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(y57.z0(tL_messageMediaToDo2)), fg3.k(pdc.t0, ec2Var.Q5.Z0()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? sc6.L0(2131747852) : sc6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? sc6.L0(2131747853) : sc6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!ec2Var.X4 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) n1;
                int i24 = tL_messageMediaPoll2.poll.close_date;
                if (i24 > 0 && (currentTime = i24 - ConnectionsManager.getInstance(i20).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    ky2 ky2Var = this.j;
                    if (ky2Var == null) {
                        ky2Var = new ky2(new u41((byte) 3, this, z26));
                        this.j = ky2Var;
                    }
                    z9 = z5;
                    ky2Var.a(currentTime);
                    gn gnVar2 = ec2Var.z3;
                    if (gnVar2 == null) {
                        gn gnVar3 = new gn(false, true, true);
                        ec2Var.z3 = gnVar3;
                        gnVar3.setCallback(ec2Var);
                        gnVar2 = ec2Var.z3;
                        gnVar2.b = 17;
                        gnVar2.N = gl.q.x;
                    }
                    gnVar2.w(gl.M(11.0f));
                    ec2Var.z3.u(((z9 || z6) ? pqb.I2 : pqb.F2).getColor());
                    ec2Var.z3.t(sc6.M(currentTime, z26), !z, true);
                    gnVar = ec2Var.y3;
                    if (gnVar == null) {
                        gn gnVar4 = new gn(false, true, true);
                        ec2Var.y3 = gnVar4;
                        gnVar4.setCallback(ec2Var);
                        gnVar = ec2Var.y3;
                        gnVar.b = 17;
                        gnVar.N = gl.q.x;
                    }
                    gnVar.w(gl.M(13.0f));
                    ec2Var.y3.u(((!z9 || z6) ? pqb.I2 : pqb.F2).getColor());
                    ec2Var.y3.t(ellipsize, !z, true);
                    ec2Var.x3 = null;
                }
            }
            z9 = z5;
            ky2 ky2Var2 = this.j;
            if (ky2Var2 != null) {
                ky2Var2.b();
            }
            ec2Var.z3 = null;
            gnVar = ec2Var.y3;
            if (gnVar == null) {
            }
            gnVar.w(gl.M(13.0f));
            ec2Var.y3.u(((!z9 || z6) ? pqb.I2 : pqb.F2).getColor());
            ec2Var.y3.t(ellipsize, !z, true);
            ec2Var.x3 = null;
        }
        ec2Var.Z2(y57Var2);
        e(z24 ? 30 : ce7.s1(i20).l4.R.f());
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
        if (!this.B && ec2Var.Z4 && ec2Var.a5) {
            try {
                ec2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = ec2Var.O0 && (ec2Var.Z4 || ec2Var.b5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = ec2Var.P4;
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
                dc2 dc2Var3 = (dc2) obj5;
                dc2Var3.b();
                ec2 ec2Var2 = dc2Var3.E;
                gm.release(ec2Var2, dc2Var3.r);
                dc2Var3.r = null;
                gm.release(ec2Var2, dc2Var3.B);
                dc2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = ec2Var.O0 && (ec2Var.W4 || ec2Var.X4 || ec2Var.Y4);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i26 = 0; i26 < size2; i26++) {
                    dc2 dc2Var4 = (dc2) arrayList2.get(i26);
                    int i27 = dc2Var4.f;
                    dc2Var4.d = (int) Math.ceil(((dc2Var4.d - i27) * this.r) + i27);
                    float f7 = dc2Var4.h;
                    dc2Var4.g = ((dc2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            ec2Var.Z4 = false;
            ec2Var.d5 = -1;
            eaa B = eaa.B(i20);
            y57 y57Var3 = ec2Var.Q5;
            bArr = y57Var3 == null ? null : (byte[]) B.w.get("poll_" + y57Var3.D1());
        }
        int i28 = y57Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = ec2Var.o2;
        int height = i28 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i29 = 100;
        if (z2) {
            ec2Var.w1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) n1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    oj8 oj8Var2 = new oj8(i20, ec2Var, ec2Var.dc, false);
                    this.m = oj8Var2;
                    oj8Var2.b.s0(ec2Var.T0);
                }
                int M5 = ((ec2Var.b7 - gl.M(13.0f)) - gl.M(2.0f)) - gl.M(2.0f);
                f79Var = f79Var3;
                i2 = min;
                arrayList3 = arrayList2;
                obj3 = gm.class;
                obj4 = vv3.class;
                this.m.o(y57Var2, tL_messageMediaPoll3.attached_media, y57Var, M5, kj8.c(-2, y57Var2.k), !z);
                oj8 oj8Var3 = this.m;
                if (oj8Var3.T) {
                    this.o = M5;
                    int f8 = oj8Var3.f(M5);
                    this.p = f8;
                    int M6 = gl.M(4.0f) + gl.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (ec2Var.O0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                f79Var = f79Var3;
                i2 = min;
                obj3 = gm.class;
                obj4 = vv3.class;
            }
            svb.b(tL_messageMediaPoll3.poll, pdc.h(i20).e());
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
                y57 y57Var4 = ec2Var.Q5;
                int i35 = i31;
                if (!y57Var4.L2 || (message = y57Var4.k) == null || (o7cVar = message.translatedPoll) == null) {
                    i9 = i32;
                } else {
                    ArrayList arrayList11 = o7cVar.b;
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
                CharSequence n = yv3.n(new SpannableStringBuilder(pollAnswer.text.text), pqb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i38);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable B5 = y57.B5(n, arrayList13, pqb.P2.getFontMetricsInt(), true, 1.2f, i38);
                    z12 = z11;
                    bArr2 = bArr3;
                    i10 = 0;
                    y57.a(B5, pollAnswer.text.entities, ec2Var.Q5.O3(), false, false);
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
                    i11 = ((gm[]) spannable.getSpans(i10, charSequence5.length(), obj3)).length + ((vv3[]) spannable.getSpans(i10, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    i11 = 0;
                }
                i33 = i38 + i11;
                if (arrayList != null) {
                    for (int i39 = 0; i39 < arrayList.size(); i39++) {
                        TLRPC.PollAnswer pollAnswer4 = ((dc2) arrayList.get(i39)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((dc2) arrayList.get(i39)).s.option, pollAnswer.option))) {
                            dc2Var2 = (dc2) arrayList.get(i39);
                            break;
                        }
                    }
                }
                dc2Var2 = null;
                dc2 dc2Var5 = new dc2(ec2Var);
                if (dc2Var2 != null) {
                    dc2Var5.v = dc2Var2.v;
                    dc2Var5.w = dc2Var2.w;
                    dc2Var5.x = dc2Var2.x;
                    dc2Var2.x = null;
                } else {
                    int a2 = ec2Var.a2(pqb.i6);
                    dc2Var5.v = a2;
                    dc2Var5.w = pqb.Y(a2, 0, 0);
                }
                if (dc2Var5.x == null) {
                    dc2Var5.x = new mj8(i20, ec2Var);
                }
                String c = kj8.c(pollAnswer.unshuffled_index, y57Var2.k);
                mj8 mj8Var = dc2Var5.x;
                mj8Var.f = this.u;
                dc2 dc2Var6 = dc2Var2;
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
                y57Var2 = y57Var;
                mj8Var.g(y57Var2, pollAnswer.media, y57Var, c, !z);
                if (ec2Var.O0) {
                    dc2Var5.a();
                }
                dc2Var5.w.setCallback(ec2Var);
                dc2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, pqb.P2, i2 - gl.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                dc2Var5.p = staticLayout5;
                dc2Var5.o = false;
                dc2Var5.r = gm.update(0, (View) ec2Var, false, dc2Var5.r, staticLayout5);
                dc2Var5.b = gl.M(52.0f) + i41;
                dc2Var5.c = dc2Var5.p.getHeight();
                dc2Var5.u = z29;
                if (dc2Var6 != null && dc2Var6.u != z29) {
                    StaticLayout staticLayout6 = dc2Var6.p;
                    dc2Var5.A = staticLayout6;
                    dc2Var5.B = gm.update(0, (View) ec2Var, false, dc2Var5.B, staticLayout6);
                    dc2Var5.C = dc2Var6.b;
                    dc2Var5.D = dc2Var6.c;
                }
                arrayList5.add(dc2Var5);
                arrayList8.add(dc2Var5);
                int w = ck9.w(26.66f, dc2Var5.c, i41);
                int lineCount2 = dc2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? dc2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && dc2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - gl.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i43 = 0;
                    while (i43 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i43);
                        int i44 = w;
                        int i45 = size6;
                        if (Arrays.equals(dc2Var5.s.option, pollAnswerVoters.option)) {
                            mj8 mj8Var2 = dc2Var5.x;
                            if (mj8Var2 != null) {
                                boolean z31 = !ec2Var.j6 && (ec2Var.W4 || ec2Var.Y4 || ec2Var.X4 || (this.x && (!this.v || this.w)));
                                mj8Var2.E.a(z31, (dc2Var6 == null || z) ? false : true);
                                mj8 mj8Var3 = dc2Var5.x;
                                int i46 = pollAnswerVoters.voters;
                                if (dc2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                mj8Var3.j(i46, z16);
                                dc2Var5.x.h(pollAnswerVoters.recent_voters, (dc2Var6 == null || z) ? false : true);
                                float e = dc2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) gl.M(10.0f)) > e;
                                dc2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i14 = i44;
                                } else {
                                    dc2Var5.c = gl.M(22.0f) + dc2Var5.c;
                                    i14 = gl.M(22.0f) + i44;
                                }
                                z14 = true;
                            } else {
                                i14 = i44;
                                z14 = false;
                            }
                            dc2Var5.i = pollAnswerVoters.chosen;
                            int i47 = pollAnswerVoters.voters;
                            dc2Var5.j = i47;
                            dc2Var5.l = pollAnswerVoters.correct;
                            if ((ec2Var.W4 || ec2Var.X4 || ec2Var.Y4 || (this.x && (!this.v || this.w))) && (i15 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = bwe.a(i47 / i15, f3, f4) * 100.0f;
                                i16 = (int) a;
                                dc2Var5.d = i16;
                                dc2Var5.e = a - i16;
                            } else {
                                f3 = f5;
                                dc2Var5.d = 0;
                                dc2Var5.e = f3;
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
                                dc2Var5.x.E.a(false, (dc2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i48 = 0;
                                while (i48 < size7) {
                                    arrayList4 = arrayList3;
                                    dc2 dc2Var7 = (dc2) arrayList4.get(i48);
                                    if (Arrays.equals(dc2Var5.s.option, dc2Var7.s.option)) {
                                        dc2Var5.f = dc2Var7.d;
                                        dc2Var5.h = dc2Var7.g;
                                        dc2Var5.k = dc2Var7.i;
                                        break;
                                    }
                                    i48++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = dc2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i13 = i35;
                                        ec2Var.d5 = i13;
                                        ec2Var.Z4 = true;
                                        ec2Var.a5 = true;
                                        bArr3 = null;
                                    } else {
                                        i13 = i35;
                                    }
                                    if (ec2Var.W4 || this.w || !this.v) {
                                        contains = ec2Var.Q5.x1.contains(dc2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = ec2Var.f7;
                                        if (contains) {
                                            checkBoxBaseArr[i13].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i13].g(false, false);
                                        }
                                    } else {
                                        ec2Var.f7[i13].g(dc2Var5.i, false);
                                    }
                                    ec2Var.f7[i13].e = 0.85f;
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
                            if (ec2Var.W4) {
                            }
                            contains = ec2Var.Q5.x1.contains(dc2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = ec2Var.f7;
                            if (contains) {
                            }
                            ec2Var.f7[i13].e = 0.85f;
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
                if (ec2Var.W4) {
                }
                contains = ec2Var.Q5.x1.contains(dc2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = ec2Var.f7;
                if (contains) {
                }
                ec2Var.f7[i13].e = 0.85f;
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
            yb2 yb2Var = ec2Var.fb;
            if (yb2Var == null || !yb2Var.Z() || !tL_messageMediaPoll3.poll.open_answers || ec2Var.X4 || y57Var2.r1 || y57Var2.j3() || tL_messageMediaPoll3.poll.answers.size() >= ce7.s1(i49).l4.R.f()) {
                height = i50;
            } else {
                if (this.l == null) {
                    yi8 yi8Var = new yi8(ec2Var.getContext(), ec2Var.dc);
                    this.l = yi8Var;
                    yi8Var.setCallback(ec2Var);
                    yi8Var.a.setCallback(ec2Var);
                }
                this.s = true;
                yb2 yb2Var2 = ec2Var.fb;
                int P = yb2Var2 != null ? yb2Var2.P(ec2Var) : 0;
                boolean z33 = P > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(gl.M(44.33f), P);
                ec2Var.Q1 = max;
                height = i50 + max;
            }
            int size8 = arrayList16.size();
            int i51 = 0;
            while (i51 < size8) {
                Object obj9 = arrayList16.get(i51);
                i51++;
                dc2 dc2Var8 = (dc2) obj9;
                dc2Var8.b();
                dc2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i29;
        } else {
            Object obj10 = gm.class;
            Object obj11 = vv3.class;
            f79Var = f79Var3;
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
                    CharSequence n2 = yv3.n(new SpannableStringBuilder(todoItem.title.text), pqb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i55);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable B52 = y57.B5(n2, arrayList18, pqb.P2.getFontMetricsInt(), true, 1.2f, i55);
                        i4 = 0;
                        y57.a(B52, todoItem.title.entities, ec2Var.Q5.O3(), false, false);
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
                        i7 = ((gm[]) spannable2.getSpans(i4, charSequence2.length(), obj)).length + ((vv3[]) spannable2.getSpans(i4, charSequence2.length(), obj2)).length;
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
                            dc2Var = (dc2) arrayList17.get(i56);
                            TLRPC.TodoItem todoItem2 = dc2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    dc2Var = null;
                    Boolean E = eaa.B(i20).E(y57Var2, todoItem);
                    dc2 dc2Var9 = new dc2(ec2Var);
                    dc2Var9.q = dc2Var != null ? dc2Var.q : null;
                    if (dc2Var != null) {
                        dc2Var9.v = dc2Var.v;
                        Y = dc2Var.w;
                        dc2Var9.w = Y;
                        bool = E;
                    } else {
                        int a22 = ec2Var.a2(pqb.i6);
                        dc2Var9.v = a22;
                        bool = E;
                        Y = pqb.Y(a22, 0, 0);
                        dc2Var9.w = Y;
                    }
                    Y.setCallback(ec2Var);
                    if (dc2Var != null) {
                        dc2Var9.y = dc2Var.y;
                        dc2Var9.z = dc2Var.z;
                        dc2Var.y = null;
                        dc2Var.z = null;
                    }
                    if (dc2Var9.y == null) {
                        dc2Var9.y = new rb0();
                    }
                    if (dc2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(ec2Var);
                        dc2Var9.z = imageReceiver;
                        imageReceiver.q0(gl.M(20.0f));
                    }
                    if (ec2Var.O0) {
                        dc2Var9.a();
                    }
                    dc2Var9.i = false;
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
                                dc2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject b2 = ce7.s1(i20).b2(fg3.n(todoCompletion2.completed_by));
                                dc2Var9.y.k(b2);
                                dc2Var9.z.U(b2, dc2Var9.y, null);
                                dc2Var9.q = new enb(fg3.l(b2), 12.0f);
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
                        dc2Var9.i = bool.booleanValue();
                    }
                    if (!dc2Var9.i || y57Var2.q()) {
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
                    dc2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, pqb.P2, i2 - gl.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    dc2Var9.p = staticLayout7;
                    dc2Var9.r = gm.update(0, (View) ec2Var, false, dc2Var9.r, staticLayout7);
                    dc2Var9.b = gl.M(52.0f) + i52;
                    dc2Var9.c = dc2Var9.p.getHeight();
                    dc2Var9.u = false;
                    if (dc2Var != null && dc2Var.u) {
                        StaticLayout staticLayout8 = dc2Var.p;
                        dc2Var9.A = staticLayout8;
                        dc2Var9.B = gm.update(0, (View) ec2Var, false, dc2Var9.B, staticLayout8);
                        dc2Var9.C = dc2Var.b;
                        dc2Var9.D = dc2Var.c;
                    }
                    arrayList5.add(dc2Var9);
                    arrayList8.add(dc2Var9);
                    i52 = ck9.w(26.66f, dc2Var9.c, i52);
                    ec2Var.f7[i6].g(dc2Var9.i, !z);
                    ec2Var.f7[i6].e = 1.0f;
                    i53 = i6 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i5;
                }
                int size11 = arrayList17.size();
                int i60 = 0;
                while (i60 < size11) {
                    Object obj12 = arrayList17.get(i60);
                    i60++;
                    dc2 dc2Var10 = (dc2) obj12;
                    ImageReceiver imageReceiver2 = dc2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.K();
                        dc2Var10.z = null;
                    }
                }
                height = i52;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = ec2Var.b7 - gl.M(76.0f);
        int size12 = arrayList5.size();
        for (int i61 = 0; i61 < size12; i61++) {
            ((dc2) arrayList5.get(i61)).g = Math.max(gl.M(5.0f) / M8, r6.d / 100.0f);
        }
        ec2Var.setMessageObjectInternal(y57Var2);
        this.b = false;
        if (!ec2Var.j6 || ec2Var.u2) {
            this.b = true;
            M = gl.M(13.0f) + height;
        } else {
            M = height - gl.M(10.0f);
        }
        int M9 = gl.M(73.0f);
        int i62 = ec2Var.hb;
        ec2Var.v0 = M9 + i62 + M;
        if (ec2Var.J) {
            ec2Var.hb = i62 - gl.M(1.0f);
        }
        ec2Var.E2 = false;
        if (z9 || z6) {
            int i63 = 0;
            int i64 = 0;
            i8 = 3;
            while (i63 < 3) {
                i64 = Math.max(i64, (int) Math.ceil(pqb.M2.measureText(i63 == 0 ? sc6.L0(2131746829) : i63 == 1 ? sc6.L0(2131746875) : sc6.L0(2131747853))));
                i63++;
            }
            int extraTimeX = ec2Var.getExtraTimeX() + ec2Var.N9 + (y57Var2.O3() ? gl.M(20.0f) : 0);
            f79Var.getClass();
            f79Var2 = f79Var;
            if (f79Var2.p && !ec2Var.y2() && extraTimeX >= ((ec2Var.b7 - gl.M(76.0f)) - i64) / 2) {
                ec2Var.v0 = gl.M(18.0f) + ec2Var.v0;
                ec2Var.E2 = true;
            }
        } else {
            f79Var2 = f79Var;
            i8 = 3;
        }
        f79Var2.getClass();
        if (f79Var2.p) {
            return;
        }
        f79Var2.o(i2, i8);
        ec2Var.v0 = ck9.w(12.0f, f79Var2.m, ec2Var.v0);
        int extraTimeX2 = ec2Var.getExtraTimeX() + ec2Var.N9 + (y57Var2.O3() ? gl.M(20.0f) : 0);
        if (ec2Var.y2() || extraTimeX2 < (ec2Var.b7 - gl.M(24.0f)) - f79Var2.r) {
            return;
        }
        ec2Var.v0 = gl.M(16.0f) + ec2Var.v0;
        f79Var2.k -= gl.M(16.0f);
    }

    public final void j(long j) {
        lc0 lc0Var;
        y57 y57Var;
        ec2 ec2Var = this.a;
        ArrayList arrayList = ec2Var.Q4;
        if (ec2Var.Z4) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = ec2Var.h5 + j;
            ec2Var.h5 = f;
            if (f >= 500.0f) {
                ec2Var.h5 = 500.0f;
                f = 500.0f;
            }
            if (ec2Var.g5) {
                ec2Var.e5 = (gl.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                ec2Var.e5 = 4.0f - ((1.0f - gl.F.getInterpolation(f / 500.0f)) * (ec2Var.f5 ? 360 : ep7.s4));
            }
            if (ec2Var.h5 == 500.0f) {
                boolean z = ec2Var.g5;
                if (z) {
                    this.E += 270.0f;
                    ec2Var.e5 = -266.0f;
                }
                ec2Var.g5 = !z;
                if (ec2Var.f5) {
                    ec2Var.f5 = false;
                }
                ec2Var.h5 = 0.0f;
            }
            ec2Var.invalidate();
        }
        if (!ec2Var.r5 || ((y57Var = ec2Var.Q5) != null && y57Var.L0)) {
            float f2 = ec2Var.s5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                ec2Var.s5 = f3;
                if (f3 < 0.0f) {
                    ec2Var.s5 = 0.0f;
                }
                ec2Var.invalidate();
            }
        } else {
            float f4 = ec2Var.s5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                ec2Var.s5 = f5;
                if (f5 > 1.0f) {
                    ec2Var.s5 = 1.0f;
                }
                ec2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = ec2Var.R4 + j;
            ec2Var.R4 = f6;
            if (f6 >= 300.0f) {
                ec2Var.R4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = gl.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                ec2Var.Z4 = false;
                if (ec2Var.b5 && ec2Var.c5 && (lc0Var = this.I) != null) {
                    lc0Var.d(null, false);
                }
                ec2Var.b5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((dc2) arrayList.get(i)).k = false;
                }
            }
            ec2Var.invalidate();
        }
    }
}
