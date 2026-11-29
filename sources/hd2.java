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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ld0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final bd2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public hz2 j;
    public mk8 k;
    public ij8 l;
    public yj8 m;
    public yj8 n;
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

    public hd2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new ta((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            ad2 ad2Var = (ad2) arrayList.get(i2);
            int i3 = ad2Var.d;
            if (i3 > 0) {
                ad2Var.d = i3 + 1;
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
        hn hnVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        td9 td9Var;
        bd2 bd2Var = this.a;
        k86 k86Var = bd2Var.u4;
        id2 id2Var = bd2Var.vb;
        if ((this.d instanceof Spannable) && bd2Var.q3 != null && bd2Var.t4 == -1 && !bd2Var.sc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (bd2Var.v4 == 1 || bd2Var.s4 != null))) {
                int x = (int) motionEvent.getX();
                int P1 = (int) bd2Var.P1(motionEvent);
                float f2 = x;
                float f3 = bd2Var.u5;
                if (f2 >= f3) {
                    float f4 = P1;
                    float f5 = bd2Var.v5;
                    if (f4 >= f5) {
                        q67 q67Var = bd2Var.q3;
                        if (f2 <= f3 + q67Var.c && f4 <= f5 + q67Var.c(id2Var)) {
                            int i = (int) (f4 - bd2Var.v5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < bd2Var.q3.e.size() && ((p67) bd2Var.q3.e.get(i3)).p(bd2Var.q3.e, id2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                p67 p67Var = (p67) bd2Var.q3.e.get(i2);
                                float f6 = bd2Var.u5;
                                if (p67Var.l()) {
                                    try {
                                        f = bd2Var.q3.d;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        fd4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int p = (int) (i - p67Var.p(bd2Var.q3.e, id2Var));
                                int lineForVertical = p67Var.e.getLineForVertical(p);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = p67Var.n + p67Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = p67Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + p67Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, hbc.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, hn.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof fbc) || fbc.h) && !hm.A1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof hn) {
                                                hn hnVar2 = bd2Var.q4;
                                                if (hnVar2 == null || hnVar2 != characterStyle2) {
                                                    bd2Var.i3(1);
                                                    bd2Var.q4 = (hn) characterStyleArr3[0];
                                                    bd2Var.v4 = 1;
                                                }
                                            } else {
                                                o86 o86Var = bd2Var.r4;
                                                if (o86Var == null || o86Var.i != characterStyle2) {
                                                    k86Var.l(o86Var, true);
                                                    float[] fArr = bd2.Jd;
                                                    o86 o86Var2 = new o86(characterStyleArr3[0], bd2Var.dc, f7, p, 0);
                                                    bd2Var.r4 = o86Var2;
                                                    o86Var2.d(brb.v0(bd2Var.Q5.O3() ? brb.Dc : brb.Ce, bd2Var.dc));
                                                    if (p67Var.J && (td9Var = bd2Var.n8) != null) {
                                                        bd2Var.r4.d(brb.p1(brb.I.o() ? 0.13f : 0.1f, td9Var.h()));
                                                    }
                                                    bd2Var.z0 = i2;
                                                    bd2Var.y0 = -1;
                                                    bd2Var.v4 = 1;
                                                    try {
                                                        d86 b = bd2Var.r4.b();
                                                        int[] Z1 = bd2.Z1(spannable, bd2Var.r4.i);
                                                        int i6 = Z1[0];
                                                        int i7 = p67Var.n;
                                                        int i8 = i6 - i7;
                                                        Z1[0] = i8;
                                                        Z1[1] = Z1[1] - i7;
                                                        b.d(p67Var.e, i8, 0.0f);
                                                        p67Var.e.getSelectionPath(Z1[0], Z1[1], b);
                                                        if (Z1[1] >= p67Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < bd2Var.q3.e.size()) {
                                                                p67 p67Var2 = (p67) bd2Var.q3.e.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = p67Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, hbc.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        fd4.g(e, z4);
                                                                        k86Var.a(bd2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                                        bd2Var.rc = z4;
                                                                        bd2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = p67Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                o86 o86Var3 = bd2Var.r4;
                                                                if (characterStyle3 != o86Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                d86 b2 = o86Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(p67Var2.e, i5, p67Var2.p(bd2Var.q3.e, id2Var) - p67Var.p(bd2Var.q3.e, id2Var));
                                                                    int i12 = (Z1[z3 ? 1 : 0] + p67Var.n) - p67Var2.n;
                                                                    p67Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < p67Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    fd4.g(e, z4);
                                                                    k86Var.a(bd2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                                    bd2Var.rc = z4;
                                                                    bd2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (Z1[i5] <= p67Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                p67 p67Var3 = (p67) bd2Var.q3.e.get(i14);
                                                                if (z6) {
                                                                    int i15 = p67Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, hbc.class);
                                                                } else {
                                                                    int i16 = p67Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                o86 o86Var4 = bd2Var.r4;
                                                                if (characterStyle4 != o86Var4.i) {
                                                                    break;
                                                                }
                                                                d86 b3 = o86Var4.b();
                                                                i13 -= p67Var3.w;
                                                                int i17 = Z1[0];
                                                                int i18 = p67Var.n;
                                                                int i19 = p67Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (Z1[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(p67Var3.e, i20, i13);
                                                                p67Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > p67Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    k86Var.a(bd2Var.r4, Integer.valueOf(z4 ? 1 : 0));
                                                    bd2Var.rc = z4;
                                                    bd2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            bd2Var.rc = z4;
                                            bd2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof hn) && (hnVar = bd2Var.q4) == characterStyle5) {
                                            if (bd2Var.fb.A1(hnVar)) {
                                                z = true;
                                                try {
                                                    bd2Var.i3(1);
                                                    bd2Var.q4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    fd4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            bd2Var.i3(1);
                                            bd2Var.q4 = null;
                                        } else {
                                            o86 o86Var5 = bd2Var.r4;
                                            if (o86Var5 != null && characterStyle5 == (characterStyle = o86Var5.i)) {
                                                bd2Var.fb.L(bd2Var, characterStyle, false);
                                                bd2Var.i3(1);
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
                bd2Var.i3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                bd2Var.s4 = null;
                bd2Var.f3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        bd2 bd2Var = this.a;
        s67 s67Var = bd2Var.Q5;
        if (s67Var != null) {
            TLRPC.MessageMedia m1 = s67.m1(s67Var);
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
                byte b = 0;
                if (bd2Var.f7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), bd2Var.f7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = bd2Var.f7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = bd2Var.W4;
                boolean z4 = (z3 || bd2Var.X4 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || bd2Var.X4 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = nd6.M0(2131746872, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = nd6.M0(2131746851, null);
                        b = 83;
                    } else if (!bd2Var.j6 && z6 && ((z3 && (!this.v || this.w)) || (bd2Var.X4 && pollResults.total_voters != 0))) {
                        charSequence = nd6.a0(null, null, 2131746800, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = nd6.a0(null, null, 2131746800, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (s67Var.M0) {
                    charSequence = hm.F2(nd6.M0(2131746806, null), false, -hm.L(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = hm.D2(nd6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        mk8 mk8Var = new mk8(bd2Var, bd2Var.dc);
                        this.k = mk8Var;
                        mk8Var.setCallback(bd2Var);
                        mk8Var.a.setCallback(bd2Var);
                        mk8Var.d.setCallback(bd2Var);
                    }
                    bd2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    bd2Var.u2 = true;
                    bd2Var.y2 = b;
                    bd2Var.y0();
                }
                bd2Var.c0(z);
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
        bd2 bd2Var;
        boolean z;
        vc2 vc2Var;
        int i;
        ij8 ij8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        bd2 bd2Var2 = this.a;
        k86 k86Var = bd2Var2.u4;
        int[] iArr2 = bd2Var2.N2;
        int[] iArr3 = bd2Var2.L2;
        Drawable[] drawableArr = bd2Var2.J2;
        ArrayList arrayList = bd2Var2.Q4;
        s67 s67Var = bd2Var2.Q5;
        int i6 = 0;
        if (s67Var.T == 0 && (((!bd2Var2.Z4 && !bd2Var2.b5) || s67Var.C4()) && !arrayList.isEmpty())) {
            s67 s67Var2 = bd2Var2.Q5;
            if (s67Var2.D == 17 && s67Var2.p4()) {
                int x = (int) motionEvent.getX();
                int P1 = (int) bd2Var2.P1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((bd2Var2.i5 == -1 && !bd2Var2.q5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    if (bd2Var2.t5 != -1) {
                        bd2Var2.playSoundEffect(0);
                        if (bd2Var2.Q5 != null && (vc2Var = bd2Var2.fb) != null && bd2Var2.t5 == 0) {
                            vc2Var.m2(bd2Var2);
                        }
                        bd2Var2.t5 = -1;
                        h();
                        return false;
                    }
                    if (bd2Var2.y5) {
                        bd2Var2.playSoundEffect(0);
                        bd2Var2.G0();
                        bd2Var2.y5 = false;
                        h();
                        return false;
                    }
                    if (bd2Var2.q5) {
                        bd2Var2.playSoundEffect(0);
                        bd2Var2.G0();
                        bd2Var2.q5 = false;
                        bd2Var2.t5 = -1;
                        h();
                        return false;
                    }
                    o86 o86Var = bd2Var2.r4;
                    if (o86Var != null) {
                        CharacterStyle characterStyle = o86Var.i;
                        if (characterStyle instanceof URLSpan) {
                            bd2Var2.fb.L(bd2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(bd2Var2);
                        }
                        bd2Var2.i3(4);
                        return false;
                    }
                    if (bd2Var2.i5 == -1) {
                        return false;
                    }
                    bd2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        ad2 ad2Var = (ad2) arrayList.get(bd2Var2.i5);
                        ImageReceiver imageReceiver = ad2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = ad2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = ad2Var.s.unshuffled_index;
                        vc2 vc2Var2 = bd2Var2.fb;
                        if (vc2Var2 != null) {
                            vc2Var2.m(bd2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (bd2Var2.Q5.r1) {
                        Toast.makeText(bd2Var2.getContext(), nd6.M0(bd2Var2.Q5.C4() ? 2131748215 : 2131748213, null), 1).show();
                    } else {
                        ad2 ad2Var2 = (ad2) arrayList.get(bd2Var2.i5);
                        TLRPC.PollAnswer pollAnswer2 = ad2Var2.s;
                        if (bd2Var2.W4 || bd2Var2.X4) {
                            new ArrayList().add(pollAnswer2);
                            bd2Var2.fb.s0(bd2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                bd2Var = bd2Var2;
                                bd2Var2.fb.b1(bd2Var, arrayList2, ad2Var2.j, hm.L(50.0f) + ad2Var2.a, bd2Var2.hb + ad2Var2.b);
                            } else {
                                TLRPC.Poll poll = bd2Var2.j5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = bd2Var2.i5;
                                    bd2Var2.d5 = i8;
                                    bd2Var2.Z4 = true;
                                    bd2Var2.h5 = 0.0f;
                                    bd2Var2.f5 = true;
                                    bd2Var2.e5 = 360.0f;
                                    bd2Var2.g5 = false;
                                    if (ad2Var2.t != null) {
                                        bd2Var2.P3(i8, true);
                                    } else {
                                        bd2Var2.a5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        bd2Var = bd2Var2;
                                        bd2Var2.fb.b1(bd2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = bd2Var2.Q5.x1.contains(pollAnswer2);
                                    s67 s67Var3 = bd2Var2.Q5;
                                    if (contains) {
                                        s67Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        bd2Var2.f7[bd2Var2.i5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        s67Var3.x1.add(pollAnswer2);
                                        bd2Var2.f7[bd2Var2.i5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            bd2Var2 = bd2Var;
                        }
                    }
                    bd2Var2.i5 = -1;
                    bd2Var2.invalidate();
                    return false;
                }
                bd2Var2.i5 = -1;
                bd2Var2.q5 = false;
                bd2Var2.t5 = -1;
                bd2Var2.y5 = false;
                bd2Var2.i3(4);
                int i9 = bd2Var2.w5;
                if (i9 != -1 && bd2Var2.x5 != -1 && Math.abs(x - i9) < hm.L(20.0f) && Math.abs(P1 - bd2Var2.x5) < hm.L(20.0f)) {
                    bd2Var2.y5 = true;
                    h();
                    bd2Var2.invalidate();
                    return true;
                }
                if (bd2Var2.r5 && (i4 = bd2Var2.o5) != -1 && x >= i4 && x <= hm.L(40.0f) + i4 && P1 >= (i5 = bd2Var2.p5) && P1 <= hm.L(40.0f) + i5) {
                    bd2Var2.q5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(bd2Var2.o5 - hm.L(8.0f), bd2Var2.p5 - hm.L(8.0f), hm.L(32.0f) + bd2Var2.o5, hm.L(32.0f) + bd2Var2.p5);
                        drawableArr[0].setHotspot(x, P1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    bd2Var2.invalidate();
                    return true;
                }
                if (bd2Var2.Q5.M0) {
                    h();
                    bd2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    ad2 ad2Var3 = (ad2) arrayList.get(i10);
                    int L = (ad2Var3.b + bd2Var2.hb) - hm.L(13.0f);
                    StaticLayout staticLayout = ad2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = ad2Var3.m;
                        if (f >= f2) {
                            float f3 = P1;
                            float f4 = ad2Var3.n;
                            if (f3 >= f4 && !bd2Var2.Q5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = P1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= ad2Var3.p.getHeight()) {
                                    int lineForVertical = ad2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = ad2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = ad2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + ad2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) ad2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof fbc) || fbc.h) && !hm.A1())) {
                                            o86 o86Var2 = bd2Var2.r4;
                                            if (o86Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    fd4.g(e, z2);
                                                    i3 = ad2Var3.a;
                                                    if (x >= i3) {
                                                        if (P1 > hm.L(26.0f) + L + ad2Var3.c) {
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
                                                    fd4.g(e, z2);
                                                    i3 = ad2Var3.a;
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
                                            k86Var.l(o86Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            wqb wqbVar = bd2Var2.dc;
                                            float[] fArr = bd2.Jd;
                                            o86 o86Var3 = new o86(clickableSpan, wqbVar, f, f3, 0);
                                            bd2Var2.r4 = o86Var3;
                                            o86Var3.d(brb.v0(bd2Var2.Q5.O3() ? brb.Dc : brb.Ce, bd2Var2.dc));
                                            bd2Var2.y0 = i10;
                                            bd2Var2.v4 = 4;
                                            bd2Var2.v();
                                            try {
                                                d86 b = bd2Var2.r4.b();
                                                int[] Z1 = bd2.Z1(spannable, bd2Var2.r4.i);
                                                b.d(ad2Var3.p, Z1[i], 0.0f);
                                                ad2Var3.p.getSelectionPath(Z1[i], Z1[1], b);
                                            } catch (Exception e4) {
                                                fd4.g(e4, true);
                                            }
                                            k86Var.a(bd2Var2.r4, 4);
                                            try {
                                                bd2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                fd4.g(e, z2);
                                                i3 = ad2Var3.a;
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
                    i3 = ad2Var3.a;
                    if (x >= i3 && x <= (i3 + bd2Var2.b7) - hm.L(31.0f) && P1 >= L) {
                        if (P1 > hm.L(26.0f) + L + ad2Var3.c) {
                            bd2Var2.i5 = i10;
                            wj8 wj8Var = ad2Var3.x;
                            boolean z5 = (wj8Var == null || !wj8Var.h || x <= (ad2Var3.a + bd2Var2.b7) - hm.L(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                ad2Var3.w.setHotspot(x, P1);
                                ad2Var3.w.setState(iArr2);
                                bd2Var2.invalidate();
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
                if (!z4 && this.s && (ij8Var = this.l) != null) {
                    hg0 hg0Var = ij8Var.a;
                    if (ij8Var.getBounds().contains(x, P1)) {
                        hg0Var.setHotspot(x, P1);
                        hg0Var.setState(ij8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    bd2Var2.t5 = i2;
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
        yj8 yj8Var;
        yj8 yj8Var2;
        bd2 bd2Var = this.a;
        s67 s67Var = bd2Var.Q5;
        if (s67Var != null && s67Var.D == 17 && !s67Var.n4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) bd2Var.P1(motionEvent);
            yj8 yj8Var3 = this.m;
            if (yj8Var3 != null) {
                if (yj8Var3.Y && yj8Var3.a.f && yj8Var3.L.e(x - yj8Var3.M, P1 - yj8Var3.N, action)) {
                    if (action == 0) {
                        bd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    bd2Var.g1 = true;
                    bd2Var.invalidate();
                    return true;
                }
                yj8 yj8Var4 = this.m;
                if ((yj8Var4.Y || yj8Var4.X) && yj8Var4.k(x, P1, action)) {
                    bd2Var.g1 = true;
                    bd2Var.invalidate();
                    return true;
                }
            }
            if (bd2Var.Q5.L0 && (yj8Var2 = this.n) != null) {
                if (yj8Var2.Y && yj8Var2.a.f && yj8Var2.L.e(x - yj8Var2.M, P1 - yj8Var2.N, action)) {
                    if (action == 0) {
                        bd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    bd2Var.g1 = true;
                    bd2Var.invalidate();
                    return true;
                }
                yj8 yj8Var5 = this.n;
                if ((yj8Var5.Y || yj8Var5.X) && yj8Var5.k(x, P1, action)) {
                    bd2Var.g1 = true;
                    bd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                yj8 yj8Var6 = this.m;
                if (yj8Var6 != null && yj8Var6.T && yj8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    bd2Var.invalidate();
                    return true;
                }
                if (bd2Var.Q5.L0 && (yj8Var = this.n) != null && yj8Var.T && yj8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    bd2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                bd2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    yj8 yj8Var7 = this.m;
                    ImageReceiver imageReceiver = yj8Var7.b;
                    TLRPC.MessageMedia messageMedia = yj8Var7.U;
                    vc2 vc2Var = bd2Var.fb;
                    if (vc2Var != null) {
                        vc2Var.m(bd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    yj8 yj8Var8 = this.n;
                    ImageReceiver imageReceiver2 = yj8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = yj8Var8.U;
                    vc2 vc2Var2 = bd2Var.fb;
                    if (vc2Var2 != null) {
                        vc2Var2.m(bd2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                bd2Var.invalidate();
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
        bd2 bd2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = bd2Var.f7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = bd2Var.f7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new ld0(bd2Var.a6, bd2Var, hm.L(16.0f), hm.L(7.0f), hm.N(1.0f));
                return;
            }
            return;
        }
        bd2Var.f7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = bd2Var.f7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, bd2Var.dc, bd2Var);
            bd2Var.f7[i3].k(false);
            bd2Var.f7[i3].j(true);
            bd2Var.f7[i3].d(9);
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
        float L;
        int i3;
        int i4;
        long j;
        int i5;
        bd2 bd2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f4;
        id2 id2Var;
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
        s57 s57Var;
        mk8 mk8Var;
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
        wj8 wj8Var;
        CheckBoxBase checkBoxBase2;
        byte[] bArr2;
        int i36;
        TLRPC.Poll poll2;
        float f15;
        float L2;
        int extraTextX;
        float f16;
        float f17;
        Canvas canvas4 = canvas;
        bd2 bd2Var2 = this.a;
        ArrayList arrayList3 = bd2Var2.Q4;
        int[] iArr2 = bd2Var2.L2;
        Drawable[] drawableArr2 = bd2Var2.J2;
        RectF rectF3 = bd2Var2.c4;
        id2 id2Var2 = bd2Var2.vb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (bd2Var2.Q5.O3()) {
            a2 = bd2Var2.a2(brb.Wc);
            a22 = bd2Var2.a2(bd2Var2.A2() ? brb.ec : brb.jc);
            a23 = bd2Var2.a2(brb.Yc);
        } else {
            a2 = bd2Var2.a2(brb.Vc);
            a22 = bd2Var2.a2(bd2Var2.A2() ? brb.fe : brb.ee);
            a23 = bd2Var2.a2(brb.Xc);
        }
        brb.O2.setColor(a2);
        TextPaint textPaint = brb.P2;
        textPaint.linkColor = a23;
        textPaint.setColor(a2);
        brb.M2.setColor(a2);
        brb.T2.setColor(a22);
        brb.F2.setColor(a22);
        brb.I2.setColor(a22);
        canvas4.save();
        int i37 = bd2Var2.Q5.L0 ? this.g : 0;
        if (id2Var2.i3) {
            float f18 = i37;
            f = hm.R1(id2Var2.h3 ? this.g : 0.0f, f18, id2Var2.L1);
            float f19 = f - f18;
            canvas4.translate(0.0f, f19);
            f2 = f19;
        } else {
            f = i37;
            f2 = 0.0f;
        }
        float f20 = f2;
        if (id2Var2.G2) {
            int i38 = bd2Var2.hb;
            i = a2;
            i2 = a22;
            f3 = 0.0f;
            canvas4.translate(0.0f, hm.U1(id2Var2.L1, id2Var2.H2, i38) + (-i38));
        } else {
            i = a2;
            i2 = a22;
            if (id2Var2.u2) {
                float f21 = bd2Var2.hb;
                float f22 = id2Var2.L1;
                float A = te4.A(1.0f, f22, id2Var2.v2, f21 * f22);
                if (bd2Var2.Q5.m5()) {
                    A -= bd2Var2.hb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, A);
            } else {
                f3 = 0.0f;
            }
        }
        if (id2Var2.x0) {
            canvas4.translate(f3, id2Var2.k0);
        }
        if (bd2Var2.Q5.O3()) {
            L = hm.L(11.0f) + (bd2Var2.d7 - bd2Var2.b7);
        } else {
            L = bd2Var2.Y6 ? hm.L(91.0f) : bd2Var2.b3() ? hm.L(68.0f) : hm.L(20.0f);
        }
        boolean z = id2Var2.x0;
        if (z) {
            L += id2Var2.h0;
        }
        float f23 = L;
        float f24 = bd2Var2.b7;
        if (z) {
            f24 += id2Var2.i0 - id2Var2.h0;
        }
        float f25 = f24;
        int L3 = (int) (f23 - hm.L(9.0f));
        float f26 = f23 + f25;
        int L4 = (int) (f26 - hm.L(22.0f));
        if (f > hm.L(8.0f)) {
            if (bd2Var2.n8 == null) {
                bd2Var2.n8 = new td9(bd2Var2);
            }
            RectF rectF4 = hm.P;
            rectF4.set(0.0f, hm.L(5.0f), f25 - hm.L(33.0f), f - hm.L(3.0f));
            rectF4.offset(f23 + hm.L(1.0f), ((((hm.L(10.0f) + bd2Var2.hb) + this.q) + bd2Var2.u3) + i37) - f);
            bd2Var2.n8.a(bd2Var2.Q5, bd2Var2.wa, bd2Var2.xa, bd2Var2.dc, 3);
            int i39 = a23;
            i5 = i37;
            int i40 = i2;
            iArr = iArr2;
            drawableArr = drawableArr2;
            i4 = L4;
            j = j4;
            int i41 = i;
            bd2Var2.n8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
            canvas4 = canvas;
            bd2Var2.n8.f(canvas4, rectF4, 1.0f);
            if (bd2Var2.q3 != null) {
                int color = brb.a3.getColor();
                brb.a3.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                yj8 yj8Var = this.n;
                if (yj8Var != null && yj8Var.T) {
                    int L5 = hm.L(10.0f) + ((int) rectF4.left);
                    int L6 = (((int) (rectF4.top + (this.g - hm.L(8.0f)))) - this.f) - hm.L(8.0f);
                    this.n.setBounds(L5, L6, this.e + L5, this.f + L6);
                    this.n.b(bd2Var2.Q5.N3());
                    yj8 yj8Var2 = this.n;
                    bd2Var2.a2(bd2Var2.Q5.N3() ? brb.Ec : brb.Ze);
                    qnb qnbVar = yj8Var2.r;
                    if (qnbVar != null) {
                        qnbVar.m(i41);
                    }
                    qnb qnbVar2 = yj8Var2.s;
                    if (qnbVar2 != null) {
                        qnbVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = brb.Y2.getColor();
                    brb.Y2.setColor(bd2Var2.n8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + hm.L(10.0f), rectF4.top + hm.L(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    brb.Y2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != bd2Var2.n8.h()) {
                            this.i = bd2Var2.n8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        bd2Var2.w5 = ((int) rectF4.right) - hm.L(16.33f);
                        bd2Var2.x5 = hm.L(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, bd2Var2.w5, bd2Var2.x5);
                        int A2 = bq1.A(2, bd2Var2.w5, this.h);
                        int y = bq1.y(2, bd2Var2.x5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(A2, y, drawable.getIntrinsicWidth() + A2, this.h.getIntrinsicHeight() + y);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                brb.b3.setColor(brb.a3.getColor());
                brb.b3.linkColor = i39;
                float L7 = rectF4.left + hm.L(10.0f);
                bd2Var2.u5 = L7;
                float L8 = rectF4.top + hm.L(25.0f);
                bd2Var2.v5 = L8;
                q67 q67Var = bd2Var2.q3;
                i6 = i40;
                i3 = L3;
                rectF = rectF3;
                id2Var = id2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                bd2Var2.f1(L7, L8, canvas, q67Var.e, q67Var.d, true, 1.0f, true, false, false, true);
                float L9 = rectF4.left + hm.L(10.0f);
                float L10 = rectF4.top + hm.L(25.0f);
                q67 q67Var2 = bd2Var2.q3;
                bd2Var2.I0(L9, L10, canvas, q67Var2.e, bd2Var2.Ra, true, 1.0f, q67Var2.d, true);
                bd2Var = bd2Var2;
                canvas4 = canvas;
                canvas4.restore();
                brb.a3.setColor(color);
            } else {
                f4 = 1.0f;
                i6 = i40;
                i3 = L3;
                rectF = rectF3;
                id2Var = id2Var2;
                i = i41;
                arrayList = arrayList3;
                bd2Var = bd2Var2;
            }
        } else {
            i3 = L3;
            i4 = L4;
            j = j4;
            i5 = i37;
            bd2Var = bd2Var2;
            drawableArr = drawableArr2;
            rectF = rectF3;
            i6 = i2;
            f4 = 1.0f;
            id2Var = id2Var2;
            arrayList = arrayList3;
            iArr = iArr2;
        }
        if (bd2Var.o2 != null) {
            canvas4.save();
            canvas4.translate(f23 + bd2Var.getExtraTextX(), hm.L(15.0f) + bd2Var.hb + this.q + bd2Var.u3 + i5);
            int alpha = brb.O2.getAlpha();
            if (id2Var.l3 != null) {
                brb.O2.setAlpha((int) (id2Var.L1 * alpha));
            }
            bd2Var.o2.draw(canvas4);
            StaticLayout staticLayout2 = bd2Var.o2;
            hn.drawAnimatedEmojis(canvas4, staticLayout2, bd2Var.Qa, 0.0f, null, 0.0f, 0.0f, 0.0f, id2Var.l3 != null ? id2Var.L1 : f4, bd2Var.L1(1, staticLayout2.getPaint().getColor()));
            if (id2Var.l3 != null) {
                brb.O2.setAlpha(alpha);
            }
            int height = bd2Var.o2.getHeight();
            if (id2Var.l3 != null) {
                brb.O2.setAlpha((int) ((f4 - id2Var.L1) * alpha));
                id2Var.l3.draw(canvas4);
                brb.O2.setAlpha(alpha);
                StaticLayout staticLayout3 = id2Var.l3;
                hn.drawAnimatedEmojis(canvas4, staticLayout3, id2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - id2Var.L1, bd2Var.L1(1, staticLayout3.getPaint().getColor()));
                i7 = hm.U1(id2Var.L1, id2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        yj8 yj8Var3 = this.m;
        if (yj8Var3 == null || !yj8Var3.T) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int L11 = (hm.L(bd2Var.hb > 0 ? 11.0f : 5.0f) + bd2Var.hb) - ((int) f20);
            f5 = f23;
            int L12 = hm.L(2.0f) + (((int) f5) - hm.L(9.0f));
            this.m.setBounds(L12, L11, this.o + L12, this.p + L11);
            this.m.b(bd2Var.Q5.N3());
            yj8 yj8Var4 = this.m;
            bd2Var.a2(bd2Var.Q5.N3() ? brb.Ec : brb.Ze);
            qnb qnbVar3 = yj8Var4.r;
            i9 = i;
            if (qnbVar3 != null) {
                qnbVar3.m(i9);
            }
            qnb qnbVar4 = yj8Var4.s;
            i8 = i6;
            if (qnbVar4 != null) {
                qnbVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int L13 = hm.L(20.0f) + i7 + bd2Var.hb + this.q + bd2Var.u3 + i5;
        if (bd2Var.e3 != null) {
            canvas4.save();
            canvas4.translate(bd2Var.g3 + f5 + bd2Var.getExtraTextX(), L13);
            bd2Var.e3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia n1 = s67.n1(bd2Var.Q5.k);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                if (!tL_messageMediaPoll.poll.quiz || (!(bd2Var.W4 || bd2Var.X4 || bd2Var.Y4 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    bd2Var.o5 = -1;
                } else {
                    Drawable b2 = bd2Var.b2(bd2Var.Q5.O3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (bd2Var.Z4) {
                        b2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        b2.setAlpha(op7.d4);
                    }
                    bd2Var.o5 = (int) (((f26 - hm.L(23.0f)) - b2.getIntrinsicWidth()) - hm.L(8.0f));
                    bd2Var.p5 = L13 - hm.L(6.0f);
                    int w = bq1.w(2, bd2Var.o5, b2);
                    f7 = 0.3f;
                    int i42 = bq1.i(2, bd2Var.p5, b2);
                    i10 = 2;
                    if (bd2Var.r5) {
                        float f27 = bd2Var.s5;
                        if (f27 < f4) {
                            f6 = 2.0f;
                            f17 = to.a.getInterpolation(f27);
                            int intrinsicWidth = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                            int intrinsicHeight = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                            b2.setBounds(w - intrinsicWidth, i42 - intrinsicHeight, w + intrinsicWidth, i42 + intrinsicHeight);
                            b2.draw(canvas4);
                        }
                    }
                    f6 = 2.0f;
                    f17 = bd2Var.s5;
                    int intrinsicWidth2 = ((int) (b2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (b2.getIntrinsicHeight() * f17)) / 2;
                    b2.setBounds(w - intrinsicWidth2, i42 - intrinsicHeight2, w + intrinsicWidth2, i42 + intrinsicHeight2);
                    b2.draw(canvas4);
                }
            } else {
                f6 = 2.0f;
                f7 = 0.3f;
                i10 = 2;
                bd2Var.o5 = -1;
            }
            if (this.I == null || bd2Var.j6) {
                r12 = 0;
            } else {
                r12 = 0;
                int ceil = (int) Math.ceil(bd2Var.e3.getLineLeft(0));
                int i43 = bd2Var.g3;
                if (i43 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(bd2Var.e3.getLineWidth(0))) + f5 + hm.L(7.0f) + bd2Var.getExtraTextX();
                } else {
                    if (i43 != 0) {
                        L2 = (i43 + f5) - hm.L(23.0f);
                        extraTextX = bd2Var.getExtraTextX();
                    } else {
                        L2 = (ceil + f5) - hm.L(23.0f);
                        extraTextX = bd2Var.getExtraTextX();
                    }
                    f16 = L2 - extraTextX;
                }
                if (bd2Var.c5 && this.C) {
                    ld0 ld0Var = this.I;
                    boolean z2 = bd2Var.b5;
                    float f28 = this.r;
                    if (z2) {
                        f28 = (f4 - f28) / f7;
                    }
                    ld0Var.setAlpha((int) (owe.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(op7.d4);
                }
                this.I.setBounds((int) f16, L13 - hm.L(1.0f), (int) (this.I.c.d.f.a + f16), hm.L(16.0f) + (L13 - hm.L(1.0f)));
                ld0 ld0Var2 = this.I;
                Paint paint = bd2Var.L6.c;
                ld0Var2.c(canvas4);
            }
        } else {
            f6 = 2.0f;
            r12 = 0;
            f7 = 0.3f;
            i10 = 2;
        }
        if (((bd2Var.X4 || bd2Var.W4 || bd2Var.Y4) && !bd2Var.Z4) || (poll2 = bd2Var.j5) == null || !poll2.quiz || poll2.close_period == 0 || !bd2Var.j6) {
            i11 = i9;
            i12 = i8;
            f8 = 13.0f;
            i13 = -1;
            j2 = j;
        } else {
            i12 = i8;
            long max = Math.max(0L, (bd2Var.j5.close_date * 1000) - ConnectionsManager.getInstance(bd2Var.a6).getCurrentTimeMillis());
            i11 = i9;
            if (this.z != null) {
                f15 = 1000.0f;
            } else {
                f15 = 1000.0f;
            }
            this.z = hm.h0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(brb.T2.measureText(r6));
            this.y = max;
            if (max <= 0 && !bd2Var.X4) {
                if (bd2Var.Q5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    bd2Var.Q5.w0 = 0L;
                }
                bd2Var.fb.d2();
            }
            int L14 = (bd2Var.L6.getBounds().right - this.A) - hm.L(bd2Var.Q5.O3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                brb.T2.setColor(bd2Var.a2(bd2Var.Q5.O3() ? brb.ha : brb.ga));
            }
            if (this.B) {
                brb.T2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, L14, hm.L(11.0f) + L13, brb.T2);
            brb.Z1.setColor(brb.T2.getColor());
            int w2 = mk9.w(13.0f, this.A, L14);
            int L15 = hm.L(5.1f);
            int L16 = hm.L(6.0f) + L13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(w2 - L15, L16 - L15, w2 + L15, L15 + L16);
                float min = (max / (Math.min(60, bd2Var.j5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, brb.Z1);
                bd2Var.m5.a(min, bd2Var.Z4 ? 1.0f - this.r : 1.0f, canvas, brb.Z1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(w2, L16, L15, brb.Z1);
            }
            if (max > 60000 || this.H != 0.0f) {
                brb.Z1.setAlpha((int) (this.H * 255.0f));
                float f30 = w2;
                canvas4.drawLine(f30 - (hm.L(2.1f) * this.H), L16 - hm.L(7.5f), (hm.L(2.1f) * this.H) + f30, L16 - hm.L(7.5f), brb.Z1);
                float f31 = L16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (hm.L(3.0f) * this.H), f30, f31, brb.Z1);
                if (max <= 60000) {
                    j2 = j;
                    float f32 = this.H - (j2 / 180.0f);
                    this.H = f32;
                    if (f32 < 0.0f) {
                        this.H = 0.0f;
                    }
                    bd2Var.invalidate();
                }
            }
            j2 = j;
            bd2Var.invalidate();
        }
        if (drawableArr[r12] != null && ((i36 = iArr[r12]) == 1 || i36 == 3)) {
            if (i36 == 3) {
                canvas4.save();
                float f33 = bd2Var.s5;
                canvas4.scale(f33, f33, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
                canvas4.restore();
            }
        }
        boolean C4 = bd2Var.Q5.C4();
        TLRPC.Poll poll3 = bd2Var.j5;
        boolean z3 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z4 = (C4 && bd2Var.Q5.q()) ? true : r12;
        boolean z5 = (bd2Var.W4 && !this.w && this.v) ? true : r12;
        if (!this.C || z5) {
            f9 = 255.0f;
        } else {
            boolean z6 = bd2Var.b5;
            float f34 = this.r;
            if (z6) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i44 = (int) f9;
        int max2 = Math.max(bd2Var.S4, (int) r12);
        while (true) {
            int i45 = bd2Var.T4;
            if (i45 == i13) {
                i45 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i45, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            ad2 ad2Var = (ad2) arrayList4.get(max2);
            ad2Var.a = (int) f5;
            int i46 = ad2Var.b;
            int i47 = ad2Var.c;
            if (ad2Var.A != null) {
                i46 = hm.U1(id2Var.L1, ad2Var.C, i46);
                i47 = hm.U1(id2Var.L1, ad2Var.D, i47);
            }
            int i48 = i47;
            TLRPC.TodoItem todoItem = ad2Var.t;
            if ((todoItem == null || todoItem.id != bd2Var.c6) && (((bArr = bd2Var.e6) == null || Arrays.equals(ad2Var.s.option, bArr)) && ((pollAnswer = ad2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, bd2Var.d6)))) {
                canvas4.save();
                int i49 = i12;
                int p1 = brb.p1(0.12f, i49);
                if (ad2Var.v != p1) {
                    hg0 hg0Var = ad2Var.w;
                    ad2Var.v = p1;
                    i18 = i44;
                    brb.F1(hg0Var, p1, false);
                } else {
                    i18 = i44;
                }
                long j5 = j2;
                ad2Var.w.setBounds((int) (f5 - hm.L(8.0f)), (bd2Var.hb + i46) - hm.L(f8), (int) (f26 - hm.L(23.0f)), hm.L(f8) + bd2Var.hb + i46 + i48);
                ad2Var.w.draw(canvas4);
                canvas4.restore();
                wj8 wj8Var2 = ad2Var.x;
                if (wj8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    wj8Var2.setBounds(i19, (bd2Var.hb + i46) - hm.L(f8), i21, hm.L(f8) + bd2Var.hb + i46 + i48);
                    i20 = i11;
                    ad2Var.x.k(i20);
                    wj8 wj8Var3 = ad2Var.x;
                    Paint paint2 = bd2Var.L6.c;
                    wj8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                ad2Var.m = hm.L(z4 ? 48.0f : 35.0f) + f5;
                ad2Var.n = bd2Var.hb + i46;
                canvas4.translate(hm.L(z4 ? 48.0f : 35.0f) + f5, i46 + bd2Var.hb);
                if (id2Var.x0) {
                    canvas4.translate(0.0f, id2Var.k0);
                }
                int alpha2 = brb.P2.getAlpha();
                if (ad2Var.A != null) {
                    i22 = alpha2;
                    brb.P2.setAlpha((int) (alpha2 * id2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (C4 && z4 && ad2Var.q != null && (checkBoxBase2 = bd2Var.f7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-hm.L(7.66f)) * progress);
                    ad2Var.n = ((-hm.L(7.66f)) * progress) + ad2Var.n;
                }
                if (max2 == bd2Var.y0 && bd2Var.u4.h(canvas4, 4)) {
                    bd2Var.invalidate();
                }
                if (ad2Var.o && (wj8Var = ad2Var.x) != null) {
                    canvas4.translate(-wj8Var.d(hm.L(7.0f)), 0.0f);
                }
                ad2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = ad2Var.p;
                dn dnVar = ad2Var.r;
                if (ad2Var.A != null) {
                    int i50 = i20;
                    f12 = id2Var.L1;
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
                hn.drawAnimatedEmojis(canvas, staticLayout4, dnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, bd2Var.L1(1, staticLayout4.getPaint().getColor()));
                if (ad2Var.A != null) {
                    brb.P2.setAlpha((int) ((1.0f - id2Var.L1) * i51));
                    ad2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = ad2Var.A;
                    hn.drawAnimatedEmojis(canvas, staticLayout5, ad2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - id2Var.L1, bd2Var.L1(1, staticLayout5.getPaint().getColor()));
                    brb.P2.setAlpha(i51);
                }
                canvas.restore();
                if (C4 && z4 && ad2Var.q != null && (checkBoxBase = bd2Var.f7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        qnb qnbVar5 = ad2Var.q;
                        qnbVar5.p = f25 - hm.L(8.0f);
                        qnbVar5.c(0.0f, (ad2Var.q.h() / f6) + (ad2Var.p.getHeight() - hm.L(6.0f)), progress2, i49, canvas);
                        i29 = i49;
                        canvas2 = canvas;
                        brb.P2.setAlpha(i51);
                        if (!C4 || ((!bd2Var.W4 || (!this.w && this.v)) && !bd2Var.X4 && !bd2Var.Y4 && ((!this.x || (this.v && !this.w)) && (!this.C || z5)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = bd2Var.j5;
                            if (poll4 == null || !poll4.quiz) {
                                brb.S1.setColor(bd2Var.a2(bd2Var.Q5.O3() ? brb.qc : brb.oe));
                            } else {
                                boolean z7 = ad2Var.l;
                                s67 s67Var = bd2Var.Q5;
                                int i52 = z7 ? s67Var.O3() ? brb.fa : brb.ea : s67Var.O3() ? brb.ha : brb.ga;
                                if (!bd2Var.L6.l() || brb.d1(i52)) {
                                    brb.S1.setColor(bd2Var.a2(i52));
                                } else {
                                    brb.S1.setColor(bd2Var.a2(bd2Var.Q5.O3() ? brb.qc : brb.oe));
                                }
                            }
                            if (this.C && !z5) {
                                float f35 = i28;
                                brb.M2.setAlpha((int) ((brb.M2.getAlpha() / 255.0f) * f35));
                                brb.S1.setAlpha((int) (f35 * (brb.S1.getAlpha() / 255.0f)));
                            }
                            boolean z8 = ad2Var.i || ad2Var.k || ((poll = bd2Var.j5) != null && poll.quiz && ad2Var.l && (bd2Var.W4 || bd2Var.X4 || bd2Var.Y4 || (this.x && (!this.v || this.w))));
                            int i53 = ad2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(owe.b((int) Math.ceil(((ad2Var.d - i53) * this.r) + i53), 0, 100)));
                            float ceil2 = (-hm.L(6.5f)) - ((int) Math.ceil(brb.M2.measureText(format)));
                            float L17 = hm.L(14.0f);
                            if (!z8 || (staticLayout = ad2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = bd2Var.U4;
                                    canvas2.drawText(format, ceil2, L17 + f14, brb.M2);
                                    int L18 = bd2Var.b7 - hm.L(76.0f);
                                    float f36 = ad2Var.h;
                                    float f37 = ((ad2Var.g - f36) * this.r) + f36;
                                    if (z5) {
                                        int color3 = brb.S1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float L19 = L18 - (this.u ? hm.L(37.33f) : 0);
                                        i35 = i25;
                                        brb.S1.setColor(co2.p(i35, (alpha3 << 4) / op7.d4));
                                        float f38 = f37 * L19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - hm.L(f6), 0.0f), hm.L(6.0f) + i48, L19, hm.L(11.0f) + i48);
                                        canvas2.drawRoundRect(rectF2, hm.L(f6), hm.L(f6), brb.S1);
                                        brb.S1.setColor(color3);
                                        rectF2.set(0.0f, hm.L(6.0f) + i48, f38, hm.L(11.0f) + i48);
                                        canvas2.drawRoundRect(rectF2, hm.L(f6), hm.L(f6), brb.S1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z8) {
                                        i25 = i35;
                                    } else {
                                        float L20 = rectF2.left - hm.L(15.5f);
                                        float centerY = rectF2.centerY() + bd2Var.U4;
                                        float L21 = hm.L(7.0f);
                                        float L22 = hm.L(z3 ? 4.5f : 7.0f);
                                        float f39 = L20 - L21;
                                        float f40 = centerY - L21;
                                        float f41 = L20 + L21;
                                        float f42 = centerY + L21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = bd2Var.j5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || ad2Var.l) ? brb.K4[bd2Var.Q5.O3() ? 1 : 0] : brb.L4[bd2Var.Q5.O3() ? 1 : 0];
                                        jg0.u(drawable2, L20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (bd2Var.rd == null) {
                                            Paint paint3 = new Paint(1);
                                            bd2Var.rd = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        bd2Var.rd.setColor(brb.S1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, L22, L22, bd2Var.rd);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, L17 + f14, brb.M2);
                            int L182 = bd2Var.b7 - hm.L(76.0f);
                            float f362 = ad2Var.h;
                            float f372 = ((ad2Var.g - f362) * this.r) + f362;
                            if (z5) {
                            }
                            if (z8) {
                            }
                        }
                        if (!C4 || (!(bd2Var.W4 || bd2Var.X4 || bd2Var.Y4 || (this.x && (!this.v || this.w))) || z5 || this.C)) {
                            if (bd2Var.A2()) {
                                brb.a2.setColor(bd2Var.a2(bd2Var.Q5.O3() ? brb.rc : brb.pe));
                            } else {
                                brb.a2.setColor(bd2Var.a2(bd2Var.Q5.O3() ? brb.sc : brb.qe));
                            }
                            if (this.C && !z5) {
                                brb.a2.setAlpha((int) ((255 - i28) * (brb.a2.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-hm.L(f6), hm.L(f8) + i48, f25 - hm.L(z4 ? 71.0f : 58.0f), hm.L(f8) + i48, brb.a2);
                            if (C4) {
                                if (bd2Var.Z4) {
                                    i31 = i24;
                                    if (i31 != bd2Var.d5 || z5) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (bd2Var.Q5.O3()) {
                                                brb.X1.setColor(bd2Var.a2(bd2Var.A2() ? brb.Lb : brb.Kb));
                                            } else {
                                                brb.X1.setColor(bd2Var.a2(bd2Var.A2() ? brb.sd : brb.rd));
                                            }
                                            if (this.C && !z5) {
                                                brb.X1.setAlpha((int) ((255 - i28) * (brb.X1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -hm.L(z4 ? 35.0f : 22.0f);
                                            float L23 = hm.L(9.0f);
                                            float L24 = hm.L(z3 ? 8.0f : 8.5f);
                                            if (z3) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - L24, L23 - L24, f43 + L24, L24 + L23, hm.L(4.0f), hm.L(4.0f), brb.X1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, L23, L24, brb.X1);
                                                if (!z5) {
                                                }
                                            }
                                            int L25 = hm.L(z3 ? 8.0f : 8.5f);
                                            i32 = brb.k7;
                                            if (bd2Var.Q5.O3() && bd2Var.a2(i32) == -1) {
                                                i32 = brb.rb;
                                            }
                                            bd2Var.f7[i24].h(-1, bd2Var.Q5.O3() ? brb.qc : brb.oe, i32);
                                            i33 = L25 / 2;
                                            bd2Var.f7[i24].e((-hm.L(z4 ? 35.0f : 22.0f)) - i33, hm.L(9.0f) - i33, L25, L25);
                                            bd2Var.f7[i24].i(z3 ? hm.L(5.0f) : 0.0f);
                                            bd2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                                            bd2Var.f7[i24].a(canvas3);
                                            if (ad2Var.t != null && ad2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = bd2Var.f7[i24].getProgress();
                                                float R1 = hm.R1(0.5f, 1.0f, progress3);
                                                ad2Var.z.i0(hm.L(8.0f) + ((-hm.L(!z4 ? 35.0f : 22.0f)) - i33), hm.L(9.0f) - (hm.L(20.0f) / 2), hm.L(20.0f), hm.L(20.0f));
                                                ImageReceiver imageReceiver = ad2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), ad2Var.z.x(), op7.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = ad2Var.z;
                                                canvas4.scale(R1, R1, imageReceiver2.L0, imageReceiver2.s());
                                                ad2Var.z.setAlpha(progress3);
                                                ad2Var.z.g(canvas4);
                                                canvas4.restore();
                                                canvas4.drawCircle(-hm.L(z4 ? 35.0f : 22.0f), hm.L(9.0f), hm.L(11.0f), this.J);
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
                                        brb.X1.setColor(bd2Var.a2(bd2Var.Q5.O3() ? brb.qc : brb.oe));
                                        if (this.C && !z5) {
                                            brb.X1.setAlpha((int) ((255 - i28) * (brb.X1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-hm.L(z4 ? 35.0f : 22.0f)) - hm.L(8.5f), hm.L(9.0f) - hm.L(8.5f), hm.L(8.5f) + (-hm.L(23.0f)), hm.L(8.5f) + hm.L(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, bd2Var.e5, false, brb.X1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z4) {
                                if (ad2Var.i) {
                                    if (this.L == null) {
                                        Path path = new Path();
                                        this.L = path;
                                        path.moveTo(-hm.L(3.66f), hm.L(0.16f));
                                        this.L.lineTo(hm.L(-1.0f), hm.L(3.0f));
                                        this.L.lineTo(hm.L(3.66f), hm.L(-3.0f));
                                    }
                                    if (this.K == null) {
                                        Paint paint5 = new Paint(1);
                                        this.K = paint5;
                                        paint5.setStyle(Paint.Style.STROKE);
                                        this.K.setStrokeCap(Paint.Cap.ROUND);
                                        this.K.setStrokeJoin(Paint.Join.ROUND);
                                    }
                                    this.K.setStrokeWidth(hm.L(1.833f));
                                    this.K.setColor(bd2Var.a2(bd2Var.Q5.O3() ? brb.qc : brb.oe));
                                    canvas4.save();
                                    canvas4.translate(-hm.L(z4 ? 35.0f : 22.0f), hm.L(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    brb.a2.setColor(bd2Var.a2(bd2Var.Q5.O3() ? brb.qc : brb.oe));
                                    canvas4.drawCircle(-hm.L(z4 ? 35.0f : 22.0f), hm.L(9.0f), hm.L(2.5f), brb.a2);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (bd2Var.Q5.O3()) {
                            }
                            if (this.C) {
                                brb.X1.setAlpha((int) ((255 - i28) * (brb.X1.getAlpha() / 255.0f)));
                            }
                            float f432 = -hm.L(z4 ? 35.0f : 22.0f);
                            float L232 = hm.L(9.0f);
                            float L242 = hm.L(z3 ? 8.0f : 8.5f);
                            if (z3) {
                            }
                            int L252 = hm.L(z3 ? 8.0f : 8.5f);
                            i32 = brb.k7;
                            if (bd2Var.Q5.O3()) {
                                i32 = brb.rb;
                            }
                            bd2Var.f7[i24].h(-1, bd2Var.Q5.O3() ? brb.qc : brb.oe, i32);
                            i33 = L252 / 2;
                            bd2Var.f7[i24].e((-hm.L(z4 ? 35.0f : 22.0f)) - i33, hm.L(9.0f) - i33, L252, L252);
                            bd2Var.f7[i24].i(z3 ? hm.L(5.0f) : 0.0f);
                            bd2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                            bd2Var.f7[i24].a(canvas3);
                            if (ad2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = bd2Var.f7[i24].getProgress();
                                float R12 = hm.R1(0.5f, 1.0f, progress32);
                                ad2Var.z.i0(hm.L(8.0f) + ((-hm.L(!z4 ? 35.0f : 22.0f)) - i33), hm.L(9.0f) - (hm.L(20.0f) / 2), hm.L(20.0f), hm.L(20.0f));
                                ImageReceiver imageReceiver3 = ad2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), ad2Var.z.x(), op7.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = ad2Var.z;
                                canvas4.scale(R12, R12, imageReceiver22.L0, imageReceiver22.s());
                                ad2Var.z.setAlpha(progress32);
                                ad2Var.z.g(canvas4);
                                canvas4.restore();
                                canvas4.drawCircle(-hm.L(z4 ? 35.0f : 22.0f), hm.L(9.0f), hm.L(11.0f), this.J);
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
                brb.P2.setAlpha(i51);
                if (C4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (C4) {
                }
                if (bd2Var.A2()) {
                }
                if (this.C) {
                    brb.a2.setAlpha((int) ((255 - i28) * (brb.a2.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-hm.L(f6), hm.L(f8) + i48, f25 - hm.L(z4 ? 71.0f : 58.0f), hm.L(f8) + i48, brb.a2);
                if (C4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (bd2Var.Q5.O3()) {
                }
                if (this.C) {
                }
                float f4322 = -hm.L(z4 ? 35.0f : 22.0f);
                float L2322 = hm.L(9.0f);
                float L2422 = hm.L(z3 ? 8.0f : 8.5f);
                if (z3) {
                }
                int L2522 = hm.L(z3 ? 8.0f : 8.5f);
                i32 = brb.k7;
                if (bd2Var.Q5.O3()) {
                }
                bd2Var.f7[i24].h(-1, bd2Var.Q5.O3() ? brb.qc : brb.oe, i32);
                i33 = L2522 / 2;
                bd2Var.f7[i24].e((-hm.L(z4 ? 35.0f : 22.0f)) - i33, hm.L(9.0f) - i33, L2522, L2522);
                bd2Var.f7[i24].i(z3 ? hm.L(5.0f) : 0.0f);
                bd2Var.f7[i24].l(z3 ? 19.0f : 20.0f);
                bd2Var.f7[i24].a(canvas3);
                if (ad2Var.t != null) {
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
            ad2 ad2Var2 = (ad2) b10.g(1, arrayList5);
            int i58 = ad2Var2.b;
            int i59 = ad2Var2.c;
            if (ad2Var2.A != null) {
                i58 = hm.U1(id2Var.L1, ad2Var2.C, i58);
                i59 = hm.U1(id2Var.L1, ad2Var2.D, i59);
            }
            i14 = bd2Var.hb + i58 + i59;
        }
        if (this.s) {
            i15 = id2Var.V2 ? hm.U1(id2Var.L1, id2Var.X2, bd2Var.Q1) : bd2Var.Q1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i57;
            i17 = i56;
        } else {
            int L26 = hm.L(f8) + i14;
            int L27 = hm.L(44.33f);
            ij8 ij8Var = this.l;
            TLRPC.Poll poll6 = bd2Var.j5;
            ij8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? brb.I2 : brb.F2).getColor());
            i16 = i57;
            i17 = i56;
            this.l.setBounds(i16, L26, i17, L27 + L26);
            this.l.draw(canvas4);
            if (bd2Var.fb != null) {
                canvas4.save();
                canvas4.translate(i16, L26);
                bd2Var.fb.h1(bd2Var);
                canvas4.restore();
            }
            if ((!bd2Var.W4 && !bd2Var.X4 && !bd2Var.Y4) || z5 || this.C) {
                int color4 = brb.a2.getColor();
                if (bd2Var.A2()) {
                    brb.a2.setColor(bd2Var.a2(bd2Var.Q5.O3() ? brb.sc : brb.qe));
                } else {
                    brb.a2.setColor(bd2Var.a2(bd2Var.Q5.O3() ? brb.rc : brb.pe));
                }
                if (this.C && !z5) {
                    brb.a2.setAlpha((int) ((255 - i54) * (brb.a2.getAlpha() / 255.0f)));
                }
                float f45 = L26 + i15;
                canvas4.drawLine((f44 + hm.L(35.0f)) - hm.L(f6), f45, ((f44 + hm.L(35.0f)) + f25) - hm.L(58.0f), f45, brb.a2);
                brb.a2.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        mk8 mk8Var2 = this.k;
        float b = mk8Var2 != null ? mk8Var2.b() : 0.0f;
        float f46 = (C4 || (ioVar = bd2Var.z3) == null || !ioVar.isVisible()) ? 0.0f : 1.0f;
        boolean z9 = bd2Var.u2;
        float f47 = z9 ? 1.0f : 0.0f;
        if (z9) {
            int L28 = hm.L((bd2Var.Q5.O3() || bd2Var.C6 || bd2Var.K) ? f6 : 8.0f) + bd2Var.getCurrentBackgroundLeft();
            int L29 = hm.L(f8) + i14;
            if (bd2Var.Q5.O3()) {
                brb.M2.setColor(bd2Var.a2(brb.Ob));
            } else {
                brb.M2.setColor(bd2Var.a2(brb.Bd));
            }
            f10 = b;
            bd2Var.M2.set(L28, L29, bd2Var.D2 + L28, hm.L(44.0f) + L29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i55) {
                drawable3.setBounds(L28 - hm.L(this.b ? 6.0f : 0.0f), L29, bd2Var.D2 + L28, hm.L(44.0f) + L29);
                drawableArr[0].draw(canvas4);
            }
            if (bd2Var.Q5.S3() && (mk8Var = this.k) != null) {
                mk8Var.c(bd2Var.a2(bd2Var.Q5.O3() ? brb.Ob : brb.Bd));
                this.k.setBounds(i16, L29, i17, hm.L(44.0f) + L29);
                this.k.d((-hm.L(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (bd2Var.r2 != null) {
                canvas4.save();
                canvas4.translate(L28 + bd2Var.B2, hm.L(14.5f) + L29);
                bd2Var.r2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (bd2Var.y3 != null) {
                float L30 = ((1.0f - f46) * hm.L(6.0f)) + hm.L(25.0f) + i14;
                canvas4.save();
                if (id2Var.x0) {
                    canvas4.translate(((bd2Var.getBackgroundDrawableRight() + id2Var.i0) + (bd2Var.getBackgroundDrawableLeft() + id2Var.h0)) / f6, L30);
                } else {
                    canvas4.translate((bd2Var.getBackgroundDrawableRight() + bd2Var.getBackgroundDrawableLeft()) / f6, L30);
                }
                bd2Var.y3.setBounds(-1, -1, 1, 1);
                io ioVar2 = bd2Var.y3;
                TLRPC.Poll poll7 = bd2Var.j5;
                ioVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? brb.I2 : brb.F2).getColor());
                bd2Var.y3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (C4 || bd2Var.z3 == null) {
            f11 = 1.0f;
        } else {
            float L31 = (hm.L(3.0f) * f47) + te4.A(1.0f, f46, hm.L(6.0f), hm.L(41.0f) + i14);
            canvas4.save();
            if (id2Var.x0) {
                canvas4.translate(((bd2Var.getBackgroundDrawableRight() + id2Var.i0) + (bd2Var.getBackgroundDrawableLeft() + id2Var.h0)) / f6, L31);
            } else {
                canvas4.translate((i16 + i17) / f6, L31);
            }
            bd2Var.z3.setBounds(-1, -1, 1, 1);
            io ioVar3 = bd2Var.z3;
            TLRPC.Poll poll8 = bd2Var.j5;
            ioVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? brb.I2 : brb.F2).getColor());
            f11 = 1.0f;
            is3.b(canvas4, bd2Var.z3, 1.0f - f10);
            canvas4.restore();
        }
        j(j6);
        canvas4.restore();
        if (f10 >= f11) {
            bd2Var.c0(true);
        }
        b49 b49Var = bd2Var.o3;
        if (b49Var != null) {
            if ((b49Var.e || b49Var.f) && (s57Var = bd2Var.L6) != null) {
                canvas4.save();
                canvas4.clipPath(s57Var.n());
                Paint paint6 = bd2Var.o3.i;
                s67 s67Var2 = bd2Var.Q5;
                int a24 = bd2Var.a2((s67Var2 == null || !s67Var2.O3() || bd2Var.Q5.t1) ? brb.Ld : brb.Rb);
                brb.h1();
                paint6.setColor(brb.p1(0.2f, a24));
                bd2Var.o3.c(canvas4, bd2Var.o0, bd2Var.u0, s57Var.getBounds(), bd2Var.R1(true));
                canvas.restore();
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.Q4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ad2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        ij8 ij8Var = this.l;
        if (ij8Var != null) {
            ij8Var.a.setState(StateSet.NOTHING);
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
    public final void i(s67 s67Var, boolean z) {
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
        m79 m79Var;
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
        ad2 ad2Var;
        Boolean bool;
        hg0 Y;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int L;
        int i8;
        m79 m79Var2;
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
        ad2 ad2Var2;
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
        y7c y7cVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        io ioVar;
        int currentTime;
        int i17;
        TLRPC.Message message2;
        y7c y7cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i18;
        boolean z17;
        int i19;
        s67 s67Var2 = s67Var;
        bd2 bd2Var = this.a;
        m79 m79Var3 = bd2Var.O;
        ArrayList arrayList5 = bd2Var.Q4;
        int i20 = bd2Var.a6;
        if (bd2Var.m5 == null) {
            bd2Var.m5 = new vvb();
        }
        bd2Var.Y4 = false;
        bd2Var.B0(0);
        bd2Var.v9 = true;
        bd2Var.F9 = !bd2Var.u6;
        bd2Var.O1 = false;
        int min = Math.min(hm.L(500.0f), s67Var2.l1());
        bd2Var.b7 = hm.L(31.0f) + min;
        TLRPC.MessageMedia n1 = s67.n1(s67Var2.k);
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
            bd2Var.X4 = z21;
            z2 = z18;
            bd2Var.Y4 = s67Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = nd6.L0(2131750623);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? nd6.L0(z23 ? 2131746140 : 2131754209) : z23 ? nd6.L0(2131746283) : nd6.L0(2131754210);
            }
            L0 = L02;
            bd2Var.j5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            bd2Var.k5 = pollResults2.results;
            bd2Var.l5 = pollResults2.total_voters;
            CharSequence charSequence6 = s67Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                s67Var2.l0();
                this.d = s67Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = bd2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int L2 = bd2Var.b7 - hm.L(38.0f);
                this.e = L2 - hm.L(18.0f);
                this.f = 0;
                TLRPC.PollResults pollResults3 = tL_messageMediaPoll.results;
                if (pollResults3 == null || pollResults3.solution_media == null) {
                    tL_textWithEntities3 = tL_textWithEntities4;
                    i18 = i21;
                    i19 = L2;
                    z17 = z19;
                    z6 = z20;
                    f = 1.0f;
                } else {
                    if (this.n == null) {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                        this.n = new yj8(i20, bd2Var, bd2Var.dc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                    }
                    z17 = z19;
                    i19 = L2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(s67Var2, tL_messageMediaPoll.results.solution_media, s67Var, i19, uj8.c(-3, s67Var2.k), !z);
                    yj8 yj8Var = this.n;
                    if (yj8Var.T) {
                        this.f = yj8Var.f(i19);
                    }
                    if (bd2Var.O0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(nd6.L0(2131746141), brb.Y2, min - hm.L(30.0f), TextUtils.TruncateAt.END), brb.Y2, min - hm.L(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                q67 q67Var = new q67(s67Var2, this.d, brb.a3, i19 - hm.L(11.0f));
                bd2Var.q3 = q67Var;
                int L3 = hm.L(37.0f) + q67Var.b();
                int i22 = this.f;
                this.g = L3 + (i22 > 0 ? i22 + hm.L(14.0f) : 0);
                z3 = false;
                bd2Var.Ra = hn.update(0, (View) bd2Var, false, bd2Var.Ra, (ArrayList<p67>) bd2Var.q3.e);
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
            bd2Var.X4 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) n1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = nd6.L0((!todoList.others_can_complete || s67Var2.A0() == aec.h(i20).e()) ? 2131748190 : 2131748310);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (s67Var2.L2 && (message2 = s67Var2.k) != null && (y7cVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = y7cVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        bd2Var.W4 = s67Var2.U4();
        this.w = s67Var2.E2();
        float f4 = f;
        this.x = nwd.a(yk8.a(s67Var2), 7);
        if (bd2Var.W4) {
            s67Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = uw3.l(new SpannableStringBuilder(tL_textWithEntities.text), brb.O2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable A5 = s67.A5(l, arrayList6, brb.O2.getFontMetricsInt(), true);
            s67.a(A5, tL_textWithEntities.entities, bd2Var.Q5.O3(), false, false);
            charSequence = A5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, brb.O2, (hm.L(2.0f) + min) - (bd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        bd2Var.o2 = staticLayout;
        bd2Var.Qa = hn.update(0, (View) bd2Var, false, bd2Var.Qa, staticLayout);
        StaticLayout staticLayout2 = bd2Var.o2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i23 = 0; i23 < lineCount; i23++) {
                f2 = 0.0f;
                if (bd2Var.o2.getLineLeft(i23) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, brb.T2, min, truncateAt), brb.T2, (hm.L(2.0f) + min) - (bd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        bd2Var.e3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = nd6.a0;
            if (!z8) {
                i17 = 0;
                if (z25) {
                    bd2Var.g3 = -((int) Math.ceil(bd2Var.e3.getLineLeft(0)));
                }
                bd2Var.g3 = i17;
            } else if (z25) {
                i17 = 0;
                bd2Var.g3 = i17;
            } else {
                bd2Var.g3 = (int) Math.ceil(r7 - bd2Var.e3.getLineWidth(0));
            }
        }
        int L4 = min - hm.L(s67Var2.O3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (bd2Var.j6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? brb.I2 : brb.F2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) n1;
                ellipsize = (bd2Var.Q5.O3() || bd2Var.Q5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? nd6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(s67.z0(tL_messageMediaToDo2))) : nd6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(s67.z0(tL_messageMediaToDo2)), fh3.k(aec.t0, bd2Var.Q5.Z0()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? nd6.L0(2131747828) : nd6.G(i, "Answer", new Object[0]), textPaint, L4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? nd6.L0(2131747829) : nd6.G(i, "Vote", new Object[0]), textPaint, L4, truncateAt);
            }
            if (!bd2Var.X4 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) n1;
                int i24 = tL_messageMediaPoll2.poll.close_date;
                if (i24 > 0 && (currentTime = i24 - ConnectionsManager.getInstance(i20).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    hz2 hz2Var = this.j;
                    if (hz2Var == null) {
                        hz2Var = new hz2(new t51((byte) 3, this, z26));
                        this.j = hz2Var;
                    }
                    z9 = z5;
                    hz2Var.a(currentTime);
                    io ioVar2 = bd2Var.z3;
                    if (ioVar2 == null) {
                        io ioVar3 = new io(false, true, true);
                        bd2Var.z3 = ioVar3;
                        ioVar3.setCallback(bd2Var);
                        ioVar2 = bd2Var.z3;
                        ioVar2.b = 17;
                        ioVar2.N = hm.q.x;
                    }
                    ioVar2.w(hm.L(11.0f));
                    bd2Var.z3.u(((z9 || z6) ? brb.I2 : brb.F2).getColor());
                    bd2Var.z3.t(nd6.M(currentTime, z26), !z, true);
                    ioVar = bd2Var.y3;
                    if (ioVar == null) {
                        io ioVar4 = new io(false, true, true);
                        bd2Var.y3 = ioVar4;
                        ioVar4.setCallback(bd2Var);
                        ioVar = bd2Var.y3;
                        ioVar.b = 17;
                        ioVar.N = hm.q.x;
                    }
                    ioVar.w(hm.L(13.0f));
                    bd2Var.y3.u(((!z9 || z6) ? brb.I2 : brb.F2).getColor());
                    bd2Var.y3.t(ellipsize, !z, true);
                    bd2Var.x3 = null;
                }
            }
            z9 = z5;
            hz2 hz2Var2 = this.j;
            if (hz2Var2 != null) {
                hz2Var2.b();
            }
            bd2Var.z3 = null;
            ioVar = bd2Var.y3;
            if (ioVar == null) {
            }
            ioVar.w(hm.L(13.0f));
            bd2Var.y3.u(((!z9 || z6) ? brb.I2 : brb.F2).getColor());
            bd2Var.y3.t(ellipsize, !z, true);
            bd2Var.x3 = null;
        }
        bd2Var.Z2(s67Var2);
        e(z24 ? 30 : ye7.t1(i20).m4.R.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) n1).results) == null) {
            ld0 ld0Var = this.I;
            if (ld0Var != null) {
                ld0Var.d(null, false);
            }
        } else {
            ld0 ld0Var2 = this.I;
            if (ld0Var2 != null) {
                ld0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && bd2Var.Z4 && bd2Var.a5) {
            try {
                bd2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = bd2Var.O0 && (bd2Var.Z4 || bd2Var.b5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = bd2Var.P4;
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
                ad2 ad2Var3 = (ad2) obj5;
                ad2Var3.b();
                bd2 bd2Var2 = ad2Var3.E;
                hn.release(bd2Var2, ad2Var3.r);
                ad2Var3.r = null;
                hn.release(bd2Var2, ad2Var3.B);
                ad2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = bd2Var.O0 && (bd2Var.W4 || bd2Var.X4 || bd2Var.Y4);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i26 = 0; i26 < size2; i26++) {
                    ad2 ad2Var4 = (ad2) arrayList2.get(i26);
                    int i27 = ad2Var4.f;
                    ad2Var4.d = (int) Math.ceil(((ad2Var4.d - i27) * this.r) + i27);
                    float f7 = ad2Var4.h;
                    ad2Var4.g = ((ad2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            bd2Var.Z4 = false;
            bd2Var.d5 = -1;
            jaa B = jaa.B(i20);
            s67 s67Var3 = bd2Var.Q5;
            bArr = s67Var3 == null ? null : (byte[]) B.w.get("poll_" + s67Var3.D1());
        }
        int i28 = s67Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = bd2Var.o2;
        int height = i28 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i29 = 100;
        if (z2) {
            bd2Var.w1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) n1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    yj8 yj8Var2 = new yj8(i20, bd2Var, bd2Var.dc, false);
                    this.m = yj8Var2;
                    yj8Var2.b.s0(bd2Var.T0);
                }
                int L5 = ((bd2Var.b7 - hm.L(13.0f)) - hm.L(2.0f)) - hm.L(2.0f);
                m79Var = m79Var3;
                i2 = min;
                arrayList3 = arrayList2;
                obj3 = hn.class;
                obj4 = rw3.class;
                this.m.o(s67Var2, tL_messageMediaPoll3.attached_media, s67Var, L5, uj8.c(-2, s67Var2.k), !z);
                yj8 yj8Var3 = this.m;
                if (yj8Var3.T) {
                    this.o = L5;
                    int f8 = yj8Var3.f(L5);
                    this.p = f8;
                    int L6 = hm.L(4.0f) + hm.L(4.0f) + f8;
                    this.q = L6;
                    height += L6;
                }
                if (bd2Var.O0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                m79Var = m79Var3;
                i2 = min;
                obj3 = hn.class;
                obj4 = rw3.class;
            }
            cwb.b(tL_messageMediaPoll3.poll, aec.h(i20).e());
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
                s67 s67Var4 = bd2Var.Q5;
                int i35 = i31;
                if (!s67Var4.L2 || (message = s67Var4.k) == null || (y7cVar = message.translatedPoll) == null) {
                    i9 = i32;
                } else {
                    ArrayList arrayList11 = y7cVar.b;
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
                CharSequence n = uw3.n(new SpannableStringBuilder(pollAnswer.text.text), brb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i38);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable B5 = s67.B5(n, arrayList13, brb.P2.getFontMetricsInt(), true, 1.2f, i38);
                    z12 = z11;
                    bArr2 = bArr3;
                    i10 = 0;
                    s67.a(B5, pollAnswer.text.entities, bd2Var.Q5.O3(), false, false);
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
                    i11 = ((hn[]) spannable.getSpans(i10, charSequence5.length(), obj3)).length + ((rw3[]) spannable.getSpans(i10, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    i11 = 0;
                }
                i33 = i38 + i11;
                if (arrayList != null) {
                    for (int i39 = 0; i39 < arrayList.size(); i39++) {
                        TLRPC.PollAnswer pollAnswer4 = ((ad2) arrayList.get(i39)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((ad2) arrayList.get(i39)).s.option, pollAnswer.option))) {
                            ad2Var2 = (ad2) arrayList.get(i39);
                            break;
                        }
                    }
                }
                ad2Var2 = null;
                ad2 ad2Var5 = new ad2(bd2Var);
                if (ad2Var2 != null) {
                    ad2Var5.v = ad2Var2.v;
                    ad2Var5.w = ad2Var2.w;
                    ad2Var5.x = ad2Var2.x;
                    ad2Var2.x = null;
                } else {
                    int a2 = bd2Var.a2(brb.i6);
                    ad2Var5.v = a2;
                    ad2Var5.w = brb.Y(a2, 0, 0);
                }
                if (ad2Var5.x == null) {
                    ad2Var5.x = new wj8(i20, bd2Var);
                }
                String c = uj8.c(pollAnswer.unshuffled_index, s67Var2.k);
                wj8 wj8Var = ad2Var5.x;
                wj8Var.f = this.u;
                ad2 ad2Var6 = ad2Var2;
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
                s67Var2 = s67Var;
                wj8Var.g(s67Var2, pollAnswer.media, s67Var, c, !z);
                if (bd2Var.O0) {
                    ad2Var5.a();
                }
                ad2Var5.w.setCallback(bd2Var);
                ad2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, brb.P2, i2 - hm.L((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                ad2Var5.p = staticLayout5;
                ad2Var5.o = false;
                ad2Var5.r = hn.update(0, (View) bd2Var, false, ad2Var5.r, staticLayout5);
                ad2Var5.b = hm.L(52.0f) + i41;
                ad2Var5.c = ad2Var5.p.getHeight();
                ad2Var5.u = z29;
                if (ad2Var6 != null && ad2Var6.u != z29) {
                    StaticLayout staticLayout6 = ad2Var6.p;
                    ad2Var5.A = staticLayout6;
                    ad2Var5.B = hn.update(0, (View) bd2Var, false, ad2Var5.B, staticLayout6);
                    ad2Var5.C = ad2Var6.b;
                    ad2Var5.D = ad2Var6.c;
                }
                arrayList5.add(ad2Var5);
                arrayList8.add(ad2Var5);
                int w = mk9.w(26.66f, ad2Var5.c, i41);
                int lineCount2 = ad2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? ad2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && ad2Var5.p.getParagraphDirection(0) == -1;
                float L7 = (r52 - hm.L(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i43 = 0;
                    while (i43 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i43);
                        int i44 = w;
                        int i45 = size6;
                        if (Arrays.equals(ad2Var5.s.option, pollAnswerVoters.option)) {
                            wj8 wj8Var2 = ad2Var5.x;
                            if (wj8Var2 != null) {
                                boolean z31 = !bd2Var.j6 && (bd2Var.W4 || bd2Var.Y4 || bd2Var.X4 || (this.x && (!this.v || this.w)));
                                wj8Var2.E.a(z31, (ad2Var6 == null || z) ? false : true);
                                wj8 wj8Var3 = ad2Var5.x;
                                int i46 = pollAnswerVoters.voters;
                                if (ad2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                wj8Var3.j(i46, z16);
                                ad2Var5.x.i(pollAnswerVoters.recent_voters, (ad2Var6 == null || z) ? false : true);
                                float e = ad2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && L7 - ((float) hm.L(10.0f)) > e;
                                ad2Var5.o = z32;
                                if (!z15 || (e <= L7 && (!z30 || z32))) {
                                    i14 = i44;
                                } else {
                                    ad2Var5.c = hm.L(22.0f) + ad2Var5.c;
                                    i14 = hm.L(22.0f) + i44;
                                }
                                z14 = true;
                            } else {
                                i14 = i44;
                                z14 = false;
                            }
                            ad2Var5.i = pollAnswerVoters.chosen;
                            int i47 = pollAnswerVoters.voters;
                            ad2Var5.j = i47;
                            ad2Var5.l = pollAnswerVoters.correct;
                            if ((bd2Var.W4 || bd2Var.X4 || bd2Var.Y4 || (this.x && (!this.v || this.w))) && (i15 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = owe.a(i47 / i15, f3, f4) * 100.0f;
                                i16 = (int) a;
                                ad2Var5.d = i16;
                                ad2Var5.e = a - i16;
                            } else {
                                f3 = f5;
                                ad2Var5.d = 0;
                                ad2Var5.e = f3;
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
                                ad2Var5.x.E.a(false, (ad2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i48 = 0;
                                while (i48 < size7) {
                                    arrayList4 = arrayList3;
                                    ad2 ad2Var7 = (ad2) arrayList4.get(i48);
                                    if (Arrays.equals(ad2Var5.s.option, ad2Var7.s.option)) {
                                        ad2Var5.f = ad2Var7.d;
                                        ad2Var5.h = ad2Var7.g;
                                        ad2Var5.k = ad2Var7.i;
                                        break;
                                    }
                                    i48++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = ad2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i13 = i35;
                                        bd2Var.d5 = i13;
                                        bd2Var.Z4 = true;
                                        bd2Var.a5 = true;
                                        bArr3 = null;
                                    } else {
                                        i13 = i35;
                                    }
                                    if (bd2Var.W4 || this.w || !this.v) {
                                        contains = bd2Var.Q5.x1.contains(ad2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = bd2Var.f7;
                                        if (contains) {
                                            checkBoxBaseArr[i13].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i13].g(false, false);
                                        }
                                    } else {
                                        bd2Var.f7[i13].g(ad2Var5.i, false);
                                    }
                                    bd2Var.f7[i13].e = 0.85f;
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
                            if (bd2Var.W4) {
                            }
                            contains = bd2Var.Q5.x1.contains(ad2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = bd2Var.f7;
                            if (contains) {
                            }
                            bd2Var.f7[i13].e = 0.85f;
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
                if (bd2Var.W4) {
                }
                contains = bd2Var.Q5.x1.contains(ad2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = bd2Var.f7;
                if (contains) {
                }
                bd2Var.f7[i13].e = 0.85f;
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
            vc2 vc2Var = bd2Var.fb;
            if (vc2Var == null || !vc2Var.Z() || !tL_messageMediaPoll3.poll.open_answers || bd2Var.X4 || s67Var2.r1 || s67Var2.j3() || tL_messageMediaPoll3.poll.answers.size() >= ye7.t1(i49).m4.R.f()) {
                height = i50;
            } else {
                if (this.l == null) {
                    ij8 ij8Var = new ij8(bd2Var.getContext(), bd2Var.dc);
                    this.l = ij8Var;
                    ij8Var.setCallback(bd2Var);
                    ij8Var.a.setCallback(bd2Var);
                }
                this.s = true;
                vc2 vc2Var2 = bd2Var.fb;
                int P = vc2Var2 != null ? vc2Var2.P(bd2Var) : 0;
                boolean z33 = P > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(hm.L(44.33f), P);
                bd2Var.Q1 = max;
                height = i50 + max;
            }
            int size8 = arrayList16.size();
            int i51 = 0;
            while (i51 < size8) {
                Object obj9 = arrayList16.get(i51);
                i51++;
                ad2 ad2Var8 = (ad2) obj9;
                ad2Var8.b();
                ad2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i29;
        } else {
            Object obj10 = hn.class;
            Object obj11 = rw3.class;
            m79Var = m79Var3;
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
                    CharSequence n2 = uw3.n(new SpannableStringBuilder(todoItem.title.text), brb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i55);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable B52 = s67.B5(n2, arrayList18, brb.P2.getFontMetricsInt(), true, 1.2f, i55);
                        i4 = 0;
                        s67.a(B52, todoItem.title.entities, bd2Var.Q5.O3(), false, false);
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
                        i7 = ((hn[]) spannable2.getSpans(i4, charSequence2.length(), obj)).length + ((rw3[]) spannable2.getSpans(i4, charSequence2.length(), obj2)).length;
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
                            ad2Var = (ad2) arrayList17.get(i56);
                            TLRPC.TodoItem todoItem2 = ad2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    ad2Var = null;
                    Boolean E = jaa.B(i20).E(s67Var2, todoItem);
                    ad2 ad2Var9 = new ad2(bd2Var);
                    ad2Var9.q = ad2Var != null ? ad2Var.q : null;
                    if (ad2Var != null) {
                        ad2Var9.v = ad2Var.v;
                        Y = ad2Var.w;
                        ad2Var9.w = Y;
                        bool = E;
                    } else {
                        int a22 = bd2Var.a2(brb.i6);
                        ad2Var9.v = a22;
                        bool = E;
                        Y = brb.Y(a22, 0, 0);
                        ad2Var9.w = Y;
                    }
                    Y.setCallback(bd2Var);
                    if (ad2Var != null) {
                        ad2Var9.y = ad2Var.y;
                        ad2Var9.z = ad2Var.z;
                        ad2Var.y = null;
                        ad2Var.z = null;
                    }
                    if (ad2Var9.y == null) {
                        ad2Var9.y = new rc0();
                    }
                    if (ad2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(bd2Var);
                        ad2Var9.z = imageReceiver;
                        imageReceiver.q0(hm.L(20.0f));
                    }
                    if (bd2Var.O0) {
                        ad2Var9.a();
                    }
                    ad2Var9.i = false;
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
                                ad2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject c2 = ye7.t1(i20).c2(fh3.n(todoCompletion2.completed_by));
                                ad2Var9.y.k(c2);
                                ad2Var9.z.U(c2, ad2Var9.y, null);
                                ad2Var9.q = new qnb(fh3.l(c2), 12.0f);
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
                        ad2Var9.i = bool.booleanValue();
                    }
                    if (!ad2Var9.i || s67Var2.q()) {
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
                    ad2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, brb.P2, i2 - hm.L(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    ad2Var9.p = staticLayout7;
                    ad2Var9.r = hn.update(0, (View) bd2Var, false, ad2Var9.r, staticLayout7);
                    ad2Var9.b = hm.L(52.0f) + i52;
                    ad2Var9.c = ad2Var9.p.getHeight();
                    ad2Var9.u = false;
                    if (ad2Var != null && ad2Var.u) {
                        StaticLayout staticLayout8 = ad2Var.p;
                        ad2Var9.A = staticLayout8;
                        ad2Var9.B = hn.update(0, (View) bd2Var, false, ad2Var9.B, staticLayout8);
                        ad2Var9.C = ad2Var.b;
                        ad2Var9.D = ad2Var.c;
                    }
                    arrayList5.add(ad2Var9);
                    arrayList8.add(ad2Var9);
                    i52 = mk9.w(26.66f, ad2Var9.c, i52);
                    bd2Var.f7[i6].g(ad2Var9.i, !z);
                    bd2Var.f7[i6].e = 1.0f;
                    i53 = i6 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i5;
                }
                int size11 = arrayList17.size();
                int i60 = 0;
                while (i60 < size11) {
                    Object obj12 = arrayList17.get(i60);
                    i60++;
                    ad2 ad2Var10 = (ad2) obj12;
                    ImageReceiver imageReceiver2 = ad2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.K();
                        ad2Var10.z = null;
                    }
                }
                height = i52;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int L8 = bd2Var.b7 - hm.L(76.0f);
        int size12 = arrayList5.size();
        for (int i61 = 0; i61 < size12; i61++) {
            ((ad2) arrayList5.get(i61)).g = Math.max(hm.L(5.0f) / L8, r6.d / 100.0f);
        }
        bd2Var.setMessageObjectInternal(s67Var2);
        this.b = false;
        if (!bd2Var.j6 || bd2Var.u2) {
            this.b = true;
            L = hm.L(13.0f) + height;
        } else {
            L = height - hm.L(10.0f);
        }
        int L9 = hm.L(73.0f);
        int i62 = bd2Var.hb;
        bd2Var.v0 = L9 + i62 + L;
        if (bd2Var.J) {
            bd2Var.hb = i62 - hm.L(1.0f);
        }
        bd2Var.E2 = false;
        if (z9 || z6) {
            int i63 = 0;
            int i64 = 0;
            i8 = 3;
            while (i63 < 3) {
                i64 = Math.max(i64, (int) Math.ceil(brb.M2.measureText(i63 == 0 ? nd6.L0(2131746805) : i63 == 1 ? nd6.L0(2131746851) : nd6.L0(2131747829))));
                i63++;
            }
            int extraTimeX = bd2Var.getExtraTimeX() + bd2Var.N9 + (s67Var2.O3() ? hm.L(20.0f) : 0);
            m79Var.getClass();
            m79Var2 = m79Var;
            if (m79Var2.p && !bd2Var.y2() && extraTimeX >= ((bd2Var.b7 - hm.L(76.0f)) - i64) / 2) {
                bd2Var.v0 = hm.L(18.0f) + bd2Var.v0;
                bd2Var.E2 = true;
            }
        } else {
            m79Var2 = m79Var;
            i8 = 3;
        }
        m79Var2.getClass();
        if (m79Var2.p) {
            return;
        }
        m79Var2.o(i2, i8);
        bd2Var.v0 = mk9.w(12.0f, m79Var2.m, bd2Var.v0);
        int extraTimeX2 = bd2Var.getExtraTimeX() + bd2Var.N9 + (s67Var2.O3() ? hm.L(20.0f) : 0);
        if (bd2Var.y2() || extraTimeX2 < (bd2Var.b7 - hm.L(24.0f)) - m79Var2.r) {
            return;
        }
        bd2Var.v0 = hm.L(16.0f) + bd2Var.v0;
        m79Var2.k -= hm.L(16.0f);
    }

    public final void j(long j) {
        ld0 ld0Var;
        s67 s67Var;
        bd2 bd2Var = this.a;
        ArrayList arrayList = bd2Var.Q4;
        if (bd2Var.Z4) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = bd2Var.h5 + j;
            bd2Var.h5 = f;
            if (f >= 500.0f) {
                bd2Var.h5 = 500.0f;
                f = 500.0f;
            }
            if (bd2Var.g5) {
                bd2Var.e5 = (hm.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                bd2Var.e5 = 4.0f - ((1.0f - hm.F.getInterpolation(f / 500.0f)) * (bd2Var.f5 ? 360 : op7.s4));
            }
            if (bd2Var.h5 == 500.0f) {
                boolean z = bd2Var.g5;
                if (z) {
                    this.E += 270.0f;
                    bd2Var.e5 = -266.0f;
                }
                bd2Var.g5 = !z;
                if (bd2Var.f5) {
                    bd2Var.f5 = false;
                }
                bd2Var.h5 = 0.0f;
            }
            bd2Var.invalidate();
        }
        if (!bd2Var.r5 || ((s67Var = bd2Var.Q5) != null && s67Var.L0)) {
            float f2 = bd2Var.s5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                bd2Var.s5 = f3;
                if (f3 < 0.0f) {
                    bd2Var.s5 = 0.0f;
                }
                bd2Var.invalidate();
            }
        } else {
            float f4 = bd2Var.s5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                bd2Var.s5 = f5;
                if (f5 > 1.0f) {
                    bd2Var.s5 = 1.0f;
                }
                bd2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = bd2Var.R4 + j;
            bd2Var.R4 = f6;
            if (f6 >= 300.0f) {
                bd2Var.R4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = hm.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                bd2Var.Z4 = false;
                if (bd2Var.b5 && bd2Var.c5 && (ld0Var = this.I) != null) {
                    ld0Var.d(null, false);
                }
                bd2Var.b5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((ad2) arrayList.get(i)).k = false;
                }
            }
            bd2Var.invalidate();
        }
    }
}
