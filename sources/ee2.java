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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
    public p03 j;
    public ns8 k;
    public jr8 l;
    public zr8 m;
    public zr8 n;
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
            wd2 wd2Var = (wd2) arrayList.get(i2);
            int i3 = wd2Var.d;
            if (i3 > 0) {
                wd2Var.d = i3 + 1;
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
        yl9 yl9Var;
        yd2 yd2Var = this.a;
        rd6 rd6Var = yd2Var.x4;
        fe2 fe2Var = yd2Var.Ab;
        if ((this.d instanceof Spannable) && yd2Var.t3 != null && yd2Var.w4 == -1 && !yd2Var.wc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (yd2Var.y4 == 1 || yd2Var.v4 != null))) {
                int x = (int) motionEvent.getX();
                int R1 = (int) yd2Var.R1(motionEvent);
                float f2 = x;
                float f3 = yd2Var.x5;
                if (f2 >= f3) {
                    float f4 = R1;
                    float f5 = yd2Var.y5;
                    if (f4 >= f5) {
                        dc7 dc7Var = yd2Var.t3;
                        if (f2 <= f3 + dc7Var.c && f4 <= f5 + dc7Var.c(fe2Var)) {
                            int i = (int) (f4 - yd2Var.y5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < yd2Var.t3.f.size() && ((cc7) yd2Var.t3.f.get(i3)).r(yd2Var.t3.f, fe2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                cc7 cc7Var = (cc7) yd2Var.t3.f.get(i2);
                                float f6 = yd2Var.x5;
                                if (cc7Var.n()) {
                                    try {
                                        f = yd2Var.t3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        zf4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - cc7Var.r(yd2Var.t3.f, fe2Var));
                                int lineForVertical = cc7Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = cc7Var.n + cc7Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = cc7Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + cc7Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, blc.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bn.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof zkc) || zkc.h) && !bm.E1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof bn) {
                                                bn bnVar2 = yd2Var.t4;
                                                if (bnVar2 == null || bnVar2 != characterStyle2) {
                                                    yd2Var.t3(1);
                                                    yd2Var.t4 = (bn) characterStyleArr3[0];
                                                    yd2Var.y4 = 1;
                                                }
                                            } else {
                                                vd6 vd6Var = yd2Var.u4;
                                                if (vd6Var == null || vd6Var.i != characterStyle2) {
                                                    rd6Var.l(vd6Var, true);
                                                    float[] fArr = yd2.ve;
                                                    vd6 vd6Var2 = new vd6(characterStyleArr3[0], yd2Var.ic, f7, r, 0);
                                                    yd2Var.u4 = vd6Var2;
                                                    vd6Var2.d(p0c.u0(yd2Var.T5.Y3() ? p0c.xc : p0c.we, yd2Var.ic));
                                                    if (cc7Var.J && (yl9Var = yd2Var.s8) != null) {
                                                        yd2Var.u4.d(p0c.p1(p0c.I.o() ? 0.13f : 0.1f, yl9Var.h()));
                                                    }
                                                    yd2Var.z0 = i2;
                                                    yd2Var.y0 = -1;
                                                    yd2Var.y4 = 1;
                                                    try {
                                                        kd6 b = yd2Var.u4.b();
                                                        int[] c2 = yd2.c2(spannable, yd2Var.u4.i);
                                                        int i6 = c2[0];
                                                        int i7 = cc7Var.n;
                                                        int i8 = i6 - i7;
                                                        c2[0] = i8;
                                                        c2[1] = c2[1] - i7;
                                                        b.d(cc7Var.e, i8, 0.0f);
                                                        cc7Var.e.getSelectionPath(c2[0], c2[1], b);
                                                        if (c2[1] >= cc7Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < yd2Var.t3.f.size()) {
                                                                cc7 cc7Var2 = (cc7) yd2Var.t3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = cc7Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, blc.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        zf4.g(e, z4);
                                                                        rd6Var.a(yd2Var.u4, Integer.valueOf(z4 ? 1 : 0));
                                                                        yd2Var.vc = z4;
                                                                        yd2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = cc7Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                vd6 vd6Var3 = yd2Var.u4;
                                                                if (characterStyle3 != vd6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                kd6 b2 = vd6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(cc7Var2.e, i5, cc7Var2.r(yd2Var.t3.f, fe2Var) - cc7Var.r(yd2Var.t3.f, fe2Var));
                                                                    int i12 = (c2[z3 ? 1 : 0] + cc7Var.n) - cc7Var2.n;
                                                                    cc7Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < cc7Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    zf4.g(e, z4);
                                                                    rd6Var.a(yd2Var.u4, Integer.valueOf(z4 ? 1 : 0));
                                                                    yd2Var.vc = z4;
                                                                    yd2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (c2[i5] <= cc7Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                cc7 cc7Var3 = (cc7) yd2Var.t3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = cc7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, blc.class);
                                                                } else {
                                                                    int i16 = cc7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                vd6 vd6Var4 = yd2Var.u4;
                                                                if (characterStyle4 != vd6Var4.i) {
                                                                    break;
                                                                }
                                                                kd6 b3 = vd6Var4.b();
                                                                i13 -= cc7Var3.w;
                                                                int i17 = c2[0];
                                                                int i18 = cc7Var.n;
                                                                int i19 = cc7Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (c2[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(cc7Var3.e, i20, i13);
                                                                cc7Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > cc7Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    rd6Var.a(yd2Var.u4, Integer.valueOf(z4 ? 1 : 0));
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
                                            if (yd2Var.kb.K1(bnVar)) {
                                                z = true;
                                                try {
                                                    yd2Var.t3(1);
                                                    yd2Var.t4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    zf4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            yd2Var.t3(1);
                                            yd2Var.t4 = null;
                                        } else {
                                            vd6 vd6Var5 = yd2Var.u4;
                                            if (vd6Var5 != null && characterStyle5 == (characterStyle = vd6Var5.i)) {
                                                yd2Var.kb.O(yd2Var, characterStyle, false);
                                                yd2Var.t3(1);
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
                yd2Var.t3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                yd2Var.v4 = null;
                yd2Var.q3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        yd2 yd2Var = this.a;
        fc7 fc7Var = yd2Var.T5;
        if (fc7Var != null) {
            TLRPC.MessageMedia q1 = fc7.q1(fc7Var);
            if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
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
                    charSequence = wi6.M0(2131746769, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = wi6.M0(2131746748, null);
                        b = 83;
                    } else if (!yd2Var.m6 && z6 && ((z3 && (!this.v || this.w)) || (yd2Var.a5 && pollResults.total_voters != 0))) {
                        charSequence = wi6.a0(null, null, 2131746697, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = wi6.a0(null, null, 2131746697, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (fc7Var.M0) {
                    charSequence = bm.J2(wi6.M0(2131746703, null), false, -bm.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = bm.H2(wi6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        ns8 ns8Var = new ns8(yd2Var, yd2Var.ic);
                        this.k = ns8Var;
                        ns8Var.setCallback(yd2Var);
                        ns8Var.a.setCallback(yd2Var);
                        ns8Var.d.setCallback(yd2Var);
                    }
                    yd2Var.z2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    yd2Var.u2 = true;
                    yd2Var.y2 = b;
                    yd2Var.y0();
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
        rd2 rd2Var;
        int i;
        jr8 jr8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        yd2 yd2Var2 = this.a;
        rd6 rd6Var = yd2Var2.x4;
        int[] iArr2 = yd2Var2.N2;
        int[] iArr3 = yd2Var2.L2;
        Drawable[] drawableArr = yd2Var2.J2;
        ArrayList arrayList = yd2Var2.T4;
        fc7 fc7Var = yd2Var2.T5;
        int i6 = 0;
        if (fc7Var.T == 0 && (((!yd2Var2.c5 && !yd2Var2.e5) || fc7Var.M4()) && !arrayList.isEmpty())) {
            fc7 fc7Var2 = yd2Var2.T5;
            if (fc7Var2.D == 17 && fc7Var2.z4()) {
                int x = (int) motionEvent.getX();
                int R1 = (int) yd2Var2.R1(motionEvent);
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
                        drawable.setHotspot(x, R1);
                        return false;
                    }
                    if (yd2Var2.w5 != -1) {
                        yd2Var2.playSoundEffect(0);
                        if (yd2Var2.T5 != null && (rd2Var = yd2Var2.kb) != null && yd2Var2.w5 == 0) {
                            rd2Var.y2(yd2Var2);
                        }
                        yd2Var2.w5 = -1;
                        h();
                        return false;
                    }
                    if (yd2Var2.B5) {
                        yd2Var2.playSoundEffect(0);
                        yd2Var2.G0();
                        yd2Var2.B5 = false;
                        h();
                        return false;
                    }
                    if (yd2Var2.t5) {
                        yd2Var2.playSoundEffect(0);
                        yd2Var2.G0();
                        yd2Var2.t5 = false;
                        yd2Var2.w5 = -1;
                        h();
                        return false;
                    }
                    vd6 vd6Var = yd2Var2.u4;
                    if (vd6Var != null) {
                        CharacterStyle characterStyle = vd6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            yd2Var2.kb.O(yd2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(yd2Var2);
                        }
                        yd2Var2.t3(4);
                        return false;
                    }
                    if (yd2Var2.l5 == -1) {
                        return false;
                    }
                    yd2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        wd2 wd2Var = (wd2) arrayList.get(yd2Var2.l5);
                        ImageReceiver imageReceiver = wd2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = wd2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = wd2Var.s.unshuffled_index;
                        rd2 rd2Var2 = yd2Var2.kb;
                        if (rd2Var2 != null) {
                            rd2Var2.r(yd2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (yd2Var2.T5.r1) {
                        Toast.makeText(yd2Var2.getContext(), wi6.M0(yd2Var2.T5.M4() ? 2131748162 : 2131748160, null), 1).show();
                    } else {
                        wd2 wd2Var2 = (wd2) arrayList.get(yd2Var2.l5);
                        TLRPC.PollAnswer pollAnswer2 = wd2Var2.s;
                        if (yd2Var2.Z4 || yd2Var2.a5) {
                            new ArrayList().add(pollAnswer2);
                            yd2Var2.kb.x0(yd2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                yd2Var = yd2Var2;
                                yd2Var2.kb.j1(yd2Var, arrayList2, wd2Var2.j, bm.M(50.0f) + wd2Var2.a, yd2Var2.mb + wd2Var2.b);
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
                                    if (wd2Var2.t != null) {
                                        yd2Var2.e4(i8, true);
                                    } else {
                                        yd2Var2.d5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        yd2Var = yd2Var2;
                                        yd2Var2.kb.j1(yd2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = yd2Var2.T5.x1.contains(pollAnswer2);
                                    fc7 fc7Var3 = yd2Var2.T5;
                                    if (contains) {
                                        fc7Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        yd2Var2.k7[yd2Var2.l5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        fc7Var3.x1.add(pollAnswer2);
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
                yd2Var2.t3(4);
                int i9 = yd2Var2.z5;
                if (i9 != -1 && yd2Var2.A5 != -1 && Math.abs(x - i9) < bm.M(20.0f) && Math.abs(R1 - yd2Var2.A5) < bm.M(20.0f)) {
                    yd2Var2.B5 = true;
                    h();
                    yd2Var2.invalidate();
                    return true;
                }
                if (yd2Var2.u5 && (i4 = yd2Var2.r5) != -1 && x >= i4 && x <= bm.M(40.0f) + i4 && R1 >= (i5 = yd2Var2.s5) && R1 <= bm.M(40.0f) + i5) {
                    yd2Var2.t5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(yd2Var2.r5 - bm.M(8.0f), yd2Var2.s5 - bm.M(8.0f), bm.M(32.0f) + yd2Var2.r5, bm.M(32.0f) + yd2Var2.s5);
                        drawableArr[0].setHotspot(x, R1);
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
                    wd2 wd2Var3 = (wd2) arrayList.get(i10);
                    int M = (wd2Var3.b + yd2Var2.mb) - bm.M(13.0f);
                    StaticLayout staticLayout = wd2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = wd2Var3.m;
                        if (f >= f2) {
                            float f3 = R1;
                            float f4 = wd2Var3.n;
                            if (f3 >= f4 && !yd2Var2.T5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = R1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= wd2Var3.p.getHeight()) {
                                    int lineForVertical = wd2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = wd2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = wd2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + wd2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) wd2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof zkc) || zkc.h) && !bm.E1())) {
                                            vd6 vd6Var2 = yd2Var2.u4;
                                            if (vd6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    zf4.g(e, z2);
                                                    i3 = wd2Var3.a;
                                                    if (x >= i3) {
                                                        if (R1 > bm.M(26.0f) + M + wd2Var3.c) {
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
                                                    zf4.g(e, z2);
                                                    i3 = wd2Var3.a;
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
                                            rd6Var.l(vd6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            k0c k0cVar = yd2Var2.ic;
                                            float[] fArr = yd2.ve;
                                            vd6 vd6Var3 = new vd6(clickableSpan, k0cVar, f, f3, 0);
                                            yd2Var2.u4 = vd6Var3;
                                            vd6Var3.d(p0c.u0(yd2Var2.T5.Y3() ? p0c.xc : p0c.we, yd2Var2.ic));
                                            yd2Var2.y0 = i10;
                                            yd2Var2.y4 = 4;
                                            yd2Var2.t();
                                            try {
                                                kd6 b = yd2Var2.u4.b();
                                                int[] c2 = yd2.c2(spannable, yd2Var2.u4.i);
                                                b.d(wd2Var3.p, c2[i], 0.0f);
                                                wd2Var3.p.getSelectionPath(c2[i], c2[1], b);
                                            } catch (Exception e4) {
                                                zf4.g(e4, true);
                                            }
                                            rd6Var.a(yd2Var2.u4, 4);
                                            try {
                                                yd2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                zf4.g(e, z2);
                                                i3 = wd2Var3.a;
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
                    i3 = wd2Var3.a;
                    if (x >= i3 && x <= (i3 + yd2Var2.g7) - bm.M(31.0f) && R1 >= M) {
                        if (R1 > bm.M(26.0f) + M + wd2Var3.c) {
                            yd2Var2.l5 = i10;
                            xr8 xr8Var = wd2Var3.x;
                            boolean z5 = (xr8Var == null || !xr8Var.h || x <= (wd2Var3.a + yd2Var2.g7) - bm.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                wd2Var3.w.setHotspot(x, R1);
                                wd2Var3.w.setState(iArr2);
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
                if (!z4 && this.s && (jr8Var = this.l) != null) {
                    tx9 tx9Var = jr8Var.a;
                    if (jr8Var.getBounds().contains(x, R1)) {
                        tx9Var.setHotspot(x, R1);
                        tx9Var.setState(jr8Var.e);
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
        zr8 zr8Var;
        zr8 zr8Var2;
        yd2 yd2Var = this.a;
        fc7 fc7Var = yd2Var.T5;
        if (fc7Var != null && fc7Var.D == 17 && !fc7Var.x4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int R1 = (int) yd2Var.R1(motionEvent);
            zr8 zr8Var3 = this.m;
            if (zr8Var3 != null) {
                if (zr8Var3.Y && zr8Var3.a.f && zr8Var3.L.e(x - zr8Var3.M, R1 - zr8Var3.N, action)) {
                    if (action == 0) {
                        yd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
                zr8 zr8Var4 = this.m;
                if ((zr8Var4.Y || zr8Var4.X) && zr8Var4.k(x, R1, action)) {
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
            }
            if (yd2Var.T5.L0 && (zr8Var2 = this.n) != null) {
                if (zr8Var2.Y && zr8Var2.a.f && zr8Var2.L.e(x - zr8Var2.M, R1 - zr8Var2.N, action)) {
                    if (action == 0) {
                        yd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
                zr8 zr8Var5 = this.n;
                if ((zr8Var5.Y || zr8Var5.X) && zr8Var5.k(x, R1, action)) {
                    yd2Var.g1 = true;
                    yd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                zr8 zr8Var6 = this.m;
                if (zr8Var6 != null && zr8Var6.T && zr8Var6.getBounds().contains(x, R1)) {
                    this.G = (byte) -2;
                    yd2Var.invalidate();
                    return true;
                }
                if (yd2Var.T5.L0 && (zr8Var = this.n) != null && zr8Var.T && zr8Var.getBounds().contains(x, R1)) {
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
                    zr8 zr8Var7 = this.m;
                    ImageReceiver imageReceiver = zr8Var7.b;
                    TLRPC.MessageMedia messageMedia = zr8Var7.U;
                    rd2 rd2Var = yd2Var.kb;
                    if (rd2Var != null) {
                        rd2Var.r(yd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    zr8 zr8Var8 = this.n;
                    ImageReceiver imageReceiver2 = zr8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = zr8Var8.U;
                    rd2 rd2Var2 = yd2Var.kb;
                    if (rd2Var2 != null) {
                        rd2Var2.r(yd2Var, null, messageMedia2, -3);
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
        yd2 yd2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f6;
        fe2 fe2Var;
        ArrayList arrayList;
        int[] iArr;
        int i7;
        zr8 zr8Var;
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
        boolean M4;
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
        mc9 mc9Var;
        eb7 eb7Var;
        ns8 ns8Var;
        io ioVar;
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
        xr8 xr8Var;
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
        yd2 yd2Var2 = this.a;
        ArrayList arrayList4 = yd2Var2.T4;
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
        if (yd2Var2.T5.Y3()) {
            e2 = yd2Var2.e2(p0c.Qc);
            e22 = yd2Var2.e2(yd2Var2.J2() ? p0c.Yb : p0c.dc);
            e23 = yd2Var2.e2(p0c.Sc);
        } else {
            e2 = yd2Var2.e2(p0c.Pc);
            e22 = yd2Var2.e2(yd2Var2.J2() ? p0c.Zd : p0c.Yd);
            e23 = yd2Var2.e2(p0c.Rc);
        }
        p0c.I2.setColor(e2);
        TextPaint textPaint = p0c.J2;
        textPaint.linkColor = e23;
        textPaint.setColor(e2);
        p0c.G2.setColor(e2);
        p0c.N2.setColor(e22);
        p0c.z2.setColor(e22);
        p0c.C2.setColor(e22);
        canvas4.save();
        int i41 = yd2Var2.T5.L0 ? this.g : 0;
        if (fe2Var2.i3) {
            float f20 = i41;
            f = bm.V1(fe2Var2.h3 ? this.g : 0.0f, f20, fe2Var2.L1);
            float f21 = f - f20;
            canvas4.translate(0.0f, f21);
            f2 = f21;
        } else {
            f = i41;
            f2 = 0.0f;
        }
        float f22 = f2;
        if (fe2Var2.G2) {
            int i42 = yd2Var2.mb;
            i = e2;
            i2 = e22;
            f3 = 0.0f;
            canvas4.translate(0.0f, bm.Y1(fe2Var2.L1, fe2Var2.H2, i42) + (-i42));
        } else {
            i = e2;
            i2 = e22;
            if (fe2Var2.u2) {
                float f23 = yd2Var2.mb;
                float f24 = fe2Var2.L1;
                float z3 = ho4.z(1.0f, f24, fe2Var2.v2, f23 * f24);
                if (yd2Var2.T5.z5()) {
                    z3 -= yd2Var2.mb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, z3);
            } else {
                f3 = 0.0f;
            }
        }
        if (fe2Var2.x0) {
            canvas4.translate(f3, fe2Var2.k0);
        }
        if (!yd2Var2.T5.Y3()) {
            if (yd2Var2.d7) {
                M2 = bm.M(91.0f);
            } else if (yd2Var2.m3()) {
                M2 = bm.M(68.0f);
            } else {
                M = bm.M(20.0f);
                compactAvatarColumnWidth = yd2Var2.getCompactAvatarColumnWidth();
            }
            f4 = M2;
            z = fe2Var2.x0;
            if (z) {
                f4 += fe2Var2.h0;
            }
            f5 = f4;
            float f25 = yd2Var2.g7;
            if (z) {
                f25 += fe2Var2.i0 - fe2Var2.h0;
            }
            float f26 = f25;
            int M5 = (int) (f5 - bm.M(9.0f));
            float f27 = f5 + f26;
            int M6 = (int) (f27 - bm.M(22.0f));
            if (f <= bm.M(8.0f)) {
                if (yd2Var2.s8 == null) {
                    yd2Var2.s8 = new yl9(yd2Var2);
                }
                RectF rectF4 = bm.P;
                rectF4.set(0.0f, bm.M(5.0f), f26 - bm.M(33.0f), f - bm.M(3.0f));
                rectF4.offset(f5 + bm.M(1.0f), ((((bm.M(10.0f) + yd2Var2.mb) + this.q) + yd2Var2.x3) + i41) - f);
                yd2Var2.s8.a(yd2Var2.T5, yd2Var2.Ba, yd2Var2.Ca, yd2Var2.ic, 3);
                int i43 = e23;
                i5 = i41;
                int i44 = i2;
                iArr = iArr2;
                drawableArr = drawableArr2;
                i4 = M6;
                j = j4;
                int i45 = i;
                yd2Var2.s8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
                canvas4 = canvas;
                yd2Var2.s8.f(canvas4, rectF4, 1.0f);
                if (yd2Var2.t3 != null) {
                    int color = p0c.U2.getColor();
                    p0c.U2.setColor(i45);
                    canvas4.save();
                    canvas4.clipRect(rectF4);
                    zr8 zr8Var2 = this.n;
                    if (zr8Var2 != null && zr8Var2.T) {
                        int M7 = bm.M(10.0f) + ((int) rectF4.left);
                        int M8 = (((int) (rectF4.top + (this.g - bm.M(8.0f)))) - this.f) - bm.M(8.0f);
                        this.n.setBounds(M7, M8, this.e + M7, this.f + M8);
                        this.n.b(yd2Var2.T5.X3());
                        zr8 zr8Var3 = this.n;
                        yd2Var2.e2(yd2Var2.T5.X3() ? p0c.yc : p0c.Te);
                        dxb dxbVar = zr8Var3.r;
                        if (dxbVar != null) {
                            dxbVar.m(i45);
                        }
                        dxb dxbVar2 = zr8Var3.s;
                        if (dxbVar2 != null) {
                            dxbVar2.m(i44);
                        }
                        this.n.draw(canvas4);
                    }
                    if (this.c != null) {
                        int color2 = p0c.S2.getColor();
                        p0c.S2.setColor(yd2Var2.s8.h());
                        canvas4.save();
                        canvas4.translate(rectF4.left + bm.M(10.0f), rectF4.top + bm.M(6.0f));
                        this.c.draw(canvas4);
                        canvas4.restore();
                        p0c.S2.setColor(color2);
                        if (this.h != null) {
                            if (this.i != yd2Var2.s8.h()) {
                                this.i = yd2Var2.s8.h();
                                this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                            }
                            yd2Var2.z5 = ((int) rectF4.right) - bm.M(16.33f);
                            yd2Var2.A5 = bm.M(16.33f) + ((int) rectF4.top);
                            canvas4.save();
                            canvas4.scale(0.85f, 0.85f, yd2Var2.z5, yd2Var2.A5);
                            int A = xr1.A(2, yd2Var2.z5, this.h);
                            int z4 = xr1.z(2, yd2Var2.A5, this.h);
                            Drawable drawable = this.h;
                            drawable.setBounds(A, z4, drawable.getIntrinsicWidth() + A, this.h.getIntrinsicHeight() + z4);
                            this.h.draw(canvas4);
                            canvas4.restore();
                        }
                    }
                    p0c.V2.setColor(p0c.U2.getColor());
                    p0c.V2.linkColor = i43;
                    float M9 = rectF4.left + bm.M(10.0f);
                    yd2Var2.x5 = M9;
                    float M10 = rectF4.top + bm.M(25.0f);
                    yd2Var2.y5 = M10;
                    dc7 dc7Var = yd2Var2.t3;
                    i6 = i44;
                    i3 = M5;
                    rectF = rectF3;
                    fe2Var = fe2Var2;
                    i = i45;
                    f6 = 1.0f;
                    arrayList = arrayList4;
                    yd2Var2.f1(M9, M10, canvas, dc7Var.f, dc7Var.e, true, 1.0f, true, false, false, true);
                    float M11 = rectF4.left + bm.M(10.0f);
                    float M12 = rectF4.top + bm.M(25.0f);
                    dc7 dc7Var2 = yd2Var2.t3;
                    yd2Var2.I0(M11, M12, canvas, dc7Var2.f, yd2Var2.Wa, true, 1.0f, dc7Var2.e, true);
                    yd2Var = yd2Var2;
                    canvas4 = canvas;
                    canvas4.restore();
                    p0c.U2.setColor(color);
                } else {
                    f6 = 1.0f;
                    i6 = i44;
                    i3 = M5;
                    rectF = rectF3;
                    fe2Var = fe2Var2;
                    i = i45;
                    arrayList = arrayList4;
                    yd2Var = yd2Var2;
                }
            } else {
                i3 = M5;
                i4 = M6;
                j = j4;
                i5 = i41;
                yd2Var = yd2Var2;
                drawableArr = drawableArr2;
                rectF = rectF3;
                i6 = i2;
                f6 = 1.0f;
                fe2Var = fe2Var2;
                arrayList = arrayList4;
                iArr = iArr2;
            }
            if (yd2Var.o2 == null) {
                canvas4.save();
                canvas4.translate(f5 + yd2Var.getExtraTextX(), bm.M(15.0f) + yd2Var.mb + this.q + yd2Var.x3 + i5);
                int alpha = p0c.I2.getAlpha();
                if (fe2Var.l3 != null) {
                    p0c.I2.setAlpha((int) (fe2Var.L1 * alpha));
                }
                yd2Var.o2.draw(canvas4);
                StaticLayout staticLayout2 = yd2Var.o2;
                bn.drawAnimatedEmojis(canvas4, staticLayout2, yd2Var.Va, 0.0f, null, 0.0f, 0.0f, 0.0f, fe2Var.l3 != null ? fe2Var.L1 : f6, yd2Var.M1(1, staticLayout2.getPaint().getColor()));
                if (fe2Var.l3 != null) {
                    p0c.I2.setAlpha(alpha);
                }
                int height = yd2Var.o2.getHeight();
                if (fe2Var.l3 != null) {
                    p0c.I2.setAlpha((int) ((f6 - fe2Var.L1) * alpha));
                    fe2Var.l3.draw(canvas4);
                    p0c.I2.setAlpha(alpha);
                    StaticLayout staticLayout3 = fe2Var.l3;
                    bn.drawAnimatedEmojis(canvas4, staticLayout3, fe2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f6 - fe2Var.L1, yd2Var.M1(1, staticLayout3.getPaint().getColor()));
                    i7 = bm.Y1(fe2Var.L1, fe2Var.l3.getHeight(), height);
                } else {
                    i7 = height;
                }
                canvas4.restore();
            } else {
                i7 = 0;
            }
            zr8Var = this.m;
            if (zr8Var == null && zr8Var.T) {
                int M13 = (bm.M(yd2Var.mb > 0 ? 11.0f : 5.0f) + yd2Var.mb) - ((int) f22);
                f7 = f5;
                int M14 = bm.M(2.0f) + (((int) f7) - bm.M(9.0f));
                this.m.setBounds(M14, M13, this.o + M14, this.p + M13);
                this.m.b(yd2Var.T5.X3());
                zr8 zr8Var4 = this.m;
                yd2Var.e2(yd2Var.T5.X3() ? p0c.yc : p0c.Te);
                dxb dxbVar3 = zr8Var4.r;
                i9 = i;
                if (dxbVar3 != null) {
                    dxbVar3.m(i9);
                }
                dxb dxbVar4 = zr8Var4.s;
                i8 = i6;
                if (dxbVar4 != null) {
                    dxbVar4.m(i8);
                }
                this.m.draw(canvas4);
            } else {
                i8 = i6;
                i9 = i;
                f7 = f5;
            }
            int M15 = bm.M(20.0f) + i7 + yd2Var.mb + this.q + yd2Var.x3 + i5;
            if (yd2Var.h3 == null) {
                canvas4.save();
                canvas4.translate(yd2Var.j3 + f7 + yd2Var.getExtraTextX(), M15);
                yd2Var.h3.draw(canvas4);
                canvas4.restore();
                TLRPC.MessageMedia r1 = fc7.r1(yd2Var.T5.k);
                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
                    if (!tL_messageMediaPoll.poll.quiz || (!(yd2Var.Z4 || yd2Var.a5 || yd2Var.b5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                        f8 = 2.0f;
                        f9 = 0.3f;
                        i10 = 2;
                        yd2Var.r5 = -1;
                    } else {
                        Drawable f28 = yd2Var.f2(yd2Var.T5.Y3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                        if (yd2Var.c5) {
                            f28.setAlpha((int) (this.r * 255.0f));
                        } else {
                            f28.setAlpha(xw7.d4);
                        }
                        yd2Var.r5 = (int) (((f27 - bm.M(23.0f)) - f28.getIntrinsicWidth()) - bm.M(8.0f));
                        yd2Var.s5 = M15 - bm.M(6.0f);
                        int x = xr1.x(2, yd2Var.r5, f28);
                        f9 = 0.3f;
                        int m = xr1.m(2, yd2Var.s5, f28);
                        i10 = 2;
                        if (yd2Var.u5) {
                            float f29 = yd2Var.v5;
                            if (f29 < f6) {
                                f8 = 2.0f;
                                f19 = to.a.getInterpolation(f29);
                                int intrinsicWidth = ((int) (f28.getIntrinsicWidth() * f19)) / 2;
                                int intrinsicHeight = ((int) (f28.getIntrinsicHeight() * f19)) / 2;
                                f28.setBounds(x - intrinsicWidth, m - intrinsicHeight, x + intrinsicWidth, m + intrinsicHeight);
                                f28.draw(canvas4);
                            }
                        }
                        f8 = 2.0f;
                        f19 = yd2Var.v5;
                        int intrinsicWidth2 = ((int) (f28.getIntrinsicWidth() * f19)) / 2;
                        int intrinsicHeight2 = ((int) (f28.getIntrinsicHeight() * f19)) / 2;
                        f28.setBounds(x - intrinsicWidth2, m - intrinsicHeight2, x + intrinsicWidth2, m + intrinsicHeight2);
                        f28.draw(canvas4);
                    }
                } else {
                    f8 = 2.0f;
                    f9 = 0.3f;
                    i10 = 2;
                    yd2Var.r5 = -1;
                }
                if (this.I == null || yd2Var.m6) {
                    r12 = 0;
                } else {
                    r12 = 0;
                    int ceil = (int) Math.ceil(yd2Var.h3.getLineLeft(0));
                    int i46 = yd2Var.j3;
                    if (i46 == 0 && ceil == 0) {
                        f18 = ((int) Math.ceil(yd2Var.h3.getLineWidth(0))) + f7 + bm.M(7.0f) + yd2Var.getExtraTextX();
                    } else {
                        if (i46 != 0) {
                            M3 = (i46 + f7) - bm.M(23.0f);
                            extraTextX = yd2Var.getExtraTextX();
                        } else {
                            M3 = (ceil + f7) - bm.M(23.0f);
                            extraTextX = yd2Var.getExtraTextX();
                        }
                        f18 = M3 - extraTextX;
                    }
                    if (yd2Var.f5 && this.C) {
                        ud0 ud0Var = this.I;
                        boolean z5 = yd2Var.e5;
                        float f30 = this.r;
                        if (z5) {
                            f30 = (f6 - f30) / f9;
                        }
                        ud0Var.setAlpha((int) (t7f.a(f30, 0.0f, f6) * 255.0f));
                    } else {
                        this.I.setAlpha(xw7.d4);
                    }
                    this.I.setBounds((int) f18, M15 - bm.M(1.0f), (int) (this.I.c.d.f.a + f18), bm.M(16.0f) + (M15 - bm.M(1.0f)));
                    ud0 ud0Var2 = this.I;
                    Paint paint = yd2Var.Q6.c;
                    ud0Var2.c(canvas4);
                }
            } else {
                f8 = 2.0f;
                r12 = 0;
                f9 = 0.3f;
                i10 = 2;
            }
            if (((!yd2Var.a5 || yd2Var.Z4 || yd2Var.b5) && !yd2Var.c5) || (poll2 = yd2Var.m5) == null || !poll2.quiz || poll2.close_period == 0 || !yd2Var.m6) {
                i11 = i9;
                i12 = i8;
                f10 = 13.0f;
                i13 = -1;
                j2 = j;
            } else {
                i12 = i8;
                long max2 = Math.max(0L, (yd2Var.m5.close_date * 1000) - ConnectionsManager.getInstance(yd2Var.d6).getCurrentTimeMillis());
                i11 = i9;
                if (this.z != null) {
                    f17 = 1000.0f;
                } else {
                    f17 = 1000.0f;
                }
                this.z = bm.i0((int) Math.ceil(max2 / f17), r12);
                this.A = (int) Math.ceil(p0c.N2.measureText(r6));
                this.y = max2;
                if (max2 <= 0 && !yd2Var.a5) {
                    if (yd2Var.T5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                        yd2Var.T5.w0 = 0L;
                    }
                    yd2Var.kb.q2();
                }
                int M16 = (yd2Var.Q6.getBounds().right - this.A) - bm.M(yd2Var.T5.Y3() ? 40.0f : 34.0f);
                if (max2 <= 5000) {
                    p0c.N2.setColor(yd2Var.e2(yd2Var.T5.Y3() ? p0c.ba : p0c.aa));
                }
                if (this.B) {
                    p0c.N2.setAlpha((int) ((1.0f - this.r) * 255.0f));
                }
                float f31 = f17;
                canvas4.drawText(this.z, M16, bm.M(11.0f) + M15, p0c.N2);
                p0c.X1.setColor(p0c.N2.getColor());
                int w = nu9.w(13.0f, this.A, M16);
                int M17 = bm.M(5.1f);
                int M18 = bm.M(6.0f) + M15;
                if (max2 <= 60000) {
                    f10 = 13.0f;
                    RectF rectF5 = rectF;
                    rectF5.set(w - M17, M18 - M17, w + M17, M17 + M18);
                    float min = (max2 / (Math.min(60, yd2Var.m5.close_period) * f31)) * (-360.0f);
                    i13 = -1;
                    canvas4.drawArc(rectF5, -90.0f, min, false, p0c.X1);
                    yd2Var.p5.a(min, yd2Var.c5 ? 1.0f - this.r : 1.0f, canvas, p0c.X1, rectF5);
                    canvas4 = canvas;
                    rectF = rectF5;
                } else {
                    f10 = 13.0f;
                    i13 = -1;
                    canvas4.drawCircle(w, M18, M17, p0c.X1);
                }
                if (max2 > 60000 || this.H != 0.0f) {
                    p0c.X1.setAlpha((int) (this.H * 255.0f));
                    float f32 = w;
                    canvas4.drawLine(f32 - (bm.M(2.1f) * this.H), M18 - bm.M(7.5f), (bm.M(2.1f) * this.H) + f32, M18 - bm.M(7.5f), p0c.X1);
                    float f33 = M18;
                    canvas4 = canvas;
                    canvas4.drawLine(f32, f33 - (bm.M(3.0f) * this.H), f32, f33, p0c.X1);
                    if (max2 <= 60000) {
                        j2 = j;
                        float f34 = this.H - (j2 / 180.0f);
                        this.H = f34;
                        if (f34 < 0.0f) {
                            this.H = 0.0f;
                        }
                        yd2Var.invalidate();
                    }
                }
                j2 = j;
                yd2Var.invalidate();
            }
            if (drawableArr[r12] != null && ((i40 = iArr[r12]) == 1 || i40 == 3)) {
                if (i40 == 3) {
                    canvas4.save();
                    float f35 = yd2Var.v5;
                    canvas4.scale(f35, f35, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
                }
                drawableArr[r12].draw(canvas4);
                if (iArr[r12] == 3) {
                    canvas4.restore();
                }
            }
            M4 = yd2Var.T5.M4();
            TLRPC.Poll poll3 = yd2Var.m5;
            boolean z6 = (poll3 == null && poll3.multiple_choice) ? true : r12;
            boolean z7 = (M4 || !yd2Var.T5.q()) ? r12 : true;
            boolean z8 = (yd2Var.Z4 || this.w || !this.v) ? r12 : true;
            if (this.C || z8) {
                f11 = 255.0f;
            } else {
                boolean z9 = yd2Var.e5;
                float f36 = this.r;
                if (z9) {
                    f36 = 1.0f - f36;
                }
                f11 = Math.min(f36 / f9, 1.0f) * 255.0f;
            }
            i14 = (int) f11;
            max = Math.max(yd2Var.V4, (int) r12);
            while (true) {
                i15 = yd2Var.W4;
                if (i15 == i13) {
                    i15 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                if (max <= Math.min(i15, arrayList.size() - 1)) {
                    break;
                }
                ArrayList arrayList5 = arrayList;
                wd2 wd2Var = (wd2) arrayList5.get(max);
                wd2Var.a = (int) f7;
                int i47 = wd2Var.b;
                int i48 = wd2Var.c;
                if (wd2Var.A != null) {
                    i47 = bm.Y1(fe2Var.L1, wd2Var.C, i47);
                    i48 = bm.Y1(fe2Var.L1, wd2Var.D, i48);
                }
                int i49 = i48;
                TLRPC.TodoItem todoItem = wd2Var.t;
                if ((todoItem == null || todoItem.id != yd2Var.f6) && (((bArr = yd2Var.h6) == null || Arrays.equals(wd2Var.s.option, bArr)) && ((pollAnswer = wd2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, yd2Var.g6)))) {
                    canvas4.save();
                    int i50 = i12;
                    int p1 = p0c.p1(0.12f, i50);
                    if (wd2Var.v != p1) {
                        tx9 tx9Var = wd2Var.w;
                        wd2Var.v = p1;
                        i22 = i14;
                        p0c.F1(tx9Var, p1, false);
                    } else {
                        i22 = i14;
                    }
                    long j5 = j2;
                    wd2Var.w.setBounds((int) (f7 - bm.M(8.0f)), (yd2Var.mb + i47) - bm.M(f10), (int) (f27 - bm.M(23.0f)), bm.M(f10) + yd2Var.mb + i47 + i49);
                    wd2Var.w.draw(canvas4);
                    canvas4.restore();
                    xr8 xr8Var2 = wd2Var.x;
                    if (xr8Var2 != null) {
                        i23 = i3;
                        i25 = i4;
                        xr8Var2.setBounds(i23, (yd2Var.mb + i47) - bm.M(f10), i25, bm.M(f10) + yd2Var.mb + i47 + i49);
                        i24 = i11;
                        wd2Var.x.k(i24);
                        xr8 xr8Var3 = wd2Var.x;
                        Paint paint2 = yd2Var.Q6.c;
                        xr8Var3.c(canvas4);
                    } else {
                        i23 = i3;
                        i24 = i11;
                        i25 = i4;
                    }
                    canvas4.save();
                    wd2Var.m = bm.M(z7 ? 48.0f : 35.0f) + f7;
                    wd2Var.n = yd2Var.mb + i47;
                    canvas4.translate(bm.M(z7 ? 48.0f : 35.0f) + f7, i47 + yd2Var.mb);
                    if (fe2Var.x0) {
                        canvas4.translate(0.0f, fe2Var.k0);
                    }
                    int alpha2 = p0c.J2.getAlpha();
                    if (wd2Var.A != null) {
                        i26 = alpha2;
                        p0c.J2.setAlpha((int) (alpha2 * fe2Var.L1));
                    } else {
                        i26 = alpha2;
                    }
                    canvas4.save();
                    if (M4 && z7 && wd2Var.q != null && (checkBoxBase2 = yd2Var.k7[max]) != null) {
                        float progress = checkBoxBase2.getProgress();
                        canvas4.translate(0.0f, (-bm.M(7.66f)) * progress);
                        wd2Var.n = ((-bm.M(7.66f)) * progress) + wd2Var.n;
                    }
                    if (max == yd2Var.y0 && yd2Var.x4.h(canvas4, 4)) {
                        yd2Var.invalidate();
                    }
                    if (wd2Var.o && (xr8Var = wd2Var.x) != null) {
                        canvas4.translate(-xr8Var.d(bm.M(7.0f)), 0.0f);
                    }
                    wd2Var.p.draw(canvas4);
                    StaticLayout staticLayout4 = wd2Var.p;
                    xm xmVar = wd2Var.r;
                    if (wd2Var.A != null) {
                        int i51 = i24;
                        f14 = fe2Var.L1;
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
                    j3 = j5;
                    arrayList3 = arrayList5;
                    i31 = i23;
                    i32 = i22;
                    bn.drawAnimatedEmojis(canvas, staticLayout4, xmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f14, yd2Var.M1(1, staticLayout4.getPaint().getColor()));
                    if (wd2Var.A != null) {
                        p0c.J2.setAlpha((int) ((1.0f - fe2Var.L1) * i52));
                        wd2Var.A.draw(canvas);
                        StaticLayout staticLayout5 = wd2Var.A;
                        bn.drawAnimatedEmojis(canvas, staticLayout5, wd2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - fe2Var.L1, yd2Var.M1(1, staticLayout5.getPaint().getColor()));
                        p0c.J2.setAlpha(i52);
                    }
                    canvas.restore();
                    if (M4 && z7 && wd2Var.q != null && (checkBoxBase = yd2Var.k7[i28]) != null) {
                        float progress2 = checkBoxBase.getProgress();
                        if (progress2 > 0.0f) {
                            dxb dxbVar5 = wd2Var.q;
                            dxbVar5.p = f26 - bm.M(8.0f);
                            dxbVar5.c(0.0f, (wd2Var.q.h() / f8) + (wd2Var.p.getHeight() - bm.M(6.0f)), progress2, i50, canvas);
                            i33 = i50;
                            canvas2 = canvas;
                            p0c.J2.setAlpha(i52);
                            if (!M4 || ((!yd2Var.Z4 || (!this.w && this.v)) && !yd2Var.a5 && !yd2Var.b5 && ((!this.x || (this.v && !this.w)) && (!this.C || z8)))) {
                                rectF2 = rectF;
                                i34 = 2;
                            } else {
                                TLRPC.Poll poll4 = yd2Var.m5;
                                if (poll4 == null || !poll4.quiz) {
                                    p0c.Q1.setColor(yd2Var.e2(yd2Var.T5.Y3() ? p0c.kc : p0c.ie));
                                } else {
                                    boolean z10 = wd2Var.l;
                                    fc7 fc7Var = yd2Var.T5;
                                    int i53 = z10 ? fc7Var.Y3() ? p0c.Z9 : p0c.Y9 : fc7Var.Y3() ? p0c.ba : p0c.aa;
                                    if (!yd2Var.Q6.l() || p0c.d1(i53)) {
                                        p0c.Q1.setColor(yd2Var.e2(i53));
                                    } else {
                                        p0c.Q1.setColor(yd2Var.e2(yd2Var.T5.Y3() ? p0c.kc : p0c.ie));
                                    }
                                }
                                if (this.C && !z8) {
                                    float f37 = i32;
                                    p0c.G2.setAlpha((int) ((p0c.G2.getAlpha() / 255.0f) * f37));
                                    p0c.Q1.setAlpha((int) (f37 * (p0c.Q1.getAlpha() / 255.0f)));
                                }
                                boolean z11 = wd2Var.i || wd2Var.k || ((poll = yd2Var.m5) != null && poll.quiz && wd2Var.l && (yd2Var.Z4 || yd2Var.a5 || yd2Var.b5 || (this.x && (!this.v || this.w))));
                                int i54 = wd2Var.f;
                                String format = String.format("%d%%", Integer.valueOf(t7f.b((int) Math.ceil(((wd2Var.d - i54) * this.r) + i54), 0, 100)));
                                float ceil2 = (-bm.M(6.5f)) - ((int) Math.ceil(p0c.G2.measureText(format)));
                                float M19 = bm.M(14.0f);
                                if (!z11 || (staticLayout = wd2Var.p) == null) {
                                    i38 = 2;
                                } else {
                                    i38 = 2;
                                    if (staticLayout.getLineCount() < 2) {
                                        f16 = yd2Var.X4;
                                        canvas2.drawText(format, ceil2, M19 + f16, p0c.G2);
                                        int M20 = yd2Var.g7 - bm.M(76.0f);
                                        float f38 = wd2Var.h;
                                        float f39 = ((wd2Var.g - f38) * this.r) + f38;
                                        if (z8) {
                                            int color3 = p0c.Q1.getColor();
                                            int alpha3 = Color.alpha(color3);
                                            float M21 = M20 - (this.u ? bm.M(37.33f) : 0);
                                            i39 = i29;
                                            p0c.Q1.setColor(fp2.p(i39, (alpha3 << 4) / xw7.d4));
                                            float f40 = f39 * M21;
                                            i34 = i38;
                                            rectF2 = rectF;
                                            rectF2.set(Math.max(f40 - bm.M(f8), 0.0f), bm.M(6.0f) + i49, M21, bm.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, bm.M(f8), bm.M(f8), p0c.Q1);
                                            p0c.Q1.setColor(color3);
                                            rectF2.set(0.0f, bm.M(6.0f) + i49, f40, bm.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, bm.M(f8), bm.M(f8), p0c.Q1);
                                        } else {
                                            i34 = i38;
                                            rectF2 = rectF;
                                            i39 = i29;
                                        }
                                        if (z11) {
                                            i29 = i39;
                                        } else {
                                            float M22 = rectF2.left - bm.M(15.5f);
                                            float centerY = rectF2.centerY() + yd2Var.X4;
                                            float M23 = bm.M(7.0f);
                                            float M24 = bm.M(z6 ? 4.5f : 7.0f);
                                            float f41 = M22 - M23;
                                            float f42 = centerY - M23;
                                            float f43 = M22 + M23;
                                            float f44 = centerY + M23;
                                            canvas2.saveLayerAlpha(f41, f42, f43, f44, i32);
                                            TLRPC.Poll poll5 = yd2Var.m5;
                                            Drawable drawable2 = (poll5 == null || !poll5.quiz || wd2Var.l) ? p0c.E4[yd2Var.T5.Y3() ? 1 : 0] : p0c.F4[yd2Var.T5.Y3() ? 1 : 0];
                                            rg0.s(drawable2, M22 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                            drawable2.draw(canvas2);
                                            if (yd2Var.Wd == null) {
                                                Paint paint3 = new Paint(1);
                                                yd2Var.Wd = paint3;
                                                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                            }
                                            yd2Var.Wd.setColor(p0c.Q1.getColor());
                                            i29 = i39;
                                            i32 = i32;
                                            canvas2.drawRoundRect(f41, f42, f43, f44, M24, M24, yd2Var.Wd);
                                            canvas.restore();
                                        }
                                    }
                                }
                                f16 = 0.0f;
                                canvas2.drawText(format, ceil2, M19 + f16, p0c.G2);
                                int M202 = yd2Var.g7 - bm.M(76.0f);
                                float f382 = wd2Var.h;
                                float f392 = ((wd2Var.g - f382) * this.r) + f382;
                                if (z8) {
                                }
                                if (z11) {
                                }
                            }
                            if (!M4 || (!(yd2Var.Z4 || yd2Var.a5 || yd2Var.b5 || (this.x && (!this.v || this.w))) || z8 || this.C)) {
                                if (yd2Var.J2()) {
                                    p0c.Y1.setColor(yd2Var.e2(yd2Var.T5.Y3() ? p0c.lc : p0c.je));
                                } else {
                                    p0c.Y1.setColor(yd2Var.e2(yd2Var.T5.Y3() ? p0c.mc : p0c.ke));
                                }
                                if (this.C && !z8) {
                                    p0c.Y1.setAlpha((int) ((255 - i32) * (p0c.Y1.getAlpha() / 255.0f)));
                                }
                                canvas4 = canvas;
                                canvas4.drawLine(-bm.M(f8), bm.M(f10) + i49, f26 - bm.M(z7 ? 71.0f : 58.0f), bm.M(f10) + i49, p0c.Y1);
                                if (M4) {
                                    if (yd2Var.c5) {
                                        i35 = i28;
                                        if (i35 != yd2Var.g5 || z8) {
                                            rectF = rectF2;
                                            if (this.x || (this.v && !this.w)) {
                                                if (yd2Var.T5.Y3()) {
                                                    p0c.V1.setColor(yd2Var.e2(yd2Var.J2() ? p0c.Fb : p0c.Eb));
                                                } else {
                                                    p0c.V1.setColor(yd2Var.e2(yd2Var.J2() ? p0c.md : p0c.ld));
                                                }
                                                if (this.C && !z8) {
                                                    p0c.V1.setAlpha((int) ((255 - i32) * (p0c.V1.getAlpha() / 255.0f)));
                                                }
                                                float f45 = -bm.M(z7 ? 35.0f : 22.0f);
                                                float M25 = bm.M(9.0f);
                                                float M26 = bm.M(z6 ? 8.0f : 8.5f);
                                                if (z6) {
                                                    i28 = i35;
                                                    canvas.drawRoundRect(f45 - M26, M25 - M26, f45 + M26, M26 + M25, bm.M(4.0f), bm.M(4.0f), p0c.V1);
                                                    canvas3 = canvas;
                                                } else {
                                                    i28 = i35;
                                                    canvas3 = canvas;
                                                    canvas3.drawCircle(f45, M25, M26, p0c.V1);
                                                    if (!z8) {
                                                    }
                                                }
                                                int M27 = bm.M(z6 ? 8.0f : 8.5f);
                                                i36 = p0c.e7;
                                                if (yd2Var.T5.Y3() && yd2Var.e2(i36) == -1) {
                                                    i36 = p0c.lb;
                                                }
                                                yd2Var.k7[i28].h(-1, yd2Var.T5.Y3() ? p0c.kc : p0c.ie, i36);
                                                i37 = M27 / 2;
                                                yd2Var.k7[i28].e((-bm.M(z7 ? 35.0f : 22.0f)) - i37, bm.M(9.0f) - i37, M27, M27);
                                                yd2Var.k7[i28].i(z6 ? bm.M(5.0f) : 0.0f);
                                                yd2Var.k7[i28].l(z6 ? 19.0f : 20.0f);
                                                yd2Var.k7[i28].a(canvas3);
                                                if (wd2Var.t != null && wd2Var.z != null) {
                                                    if (this.J == null) {
                                                        Paint paint4 = new Paint(1);
                                                        this.J = paint4;
                                                        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                    }
                                                    float progress3 = yd2Var.k7[i28].getProgress();
                                                    float V1 = bm.V1(0.5f, 1.0f, progress3);
                                                    wd2Var.z.g0(bm.M(8.0f) + ((-bm.M(!z7 ? 35.0f : 22.0f)) - i37), bm.M(9.0f) - (bm.M(20.0f) / 2), bm.M(20.0f), bm.M(20.0f));
                                                    ImageReceiver imageReceiver = wd2Var.z;
                                                    canvas4 = canvas;
                                                    canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.v(), wd2Var.z.w(), xw7.d4, 31);
                                                    canvas4.save();
                                                    ImageReceiver imageReceiver2 = wd2Var.z;
                                                    canvas4.scale(V1, V1, imageReceiver2.L0, imageReceiver2.r());
                                                    wd2Var.z.setAlpha(progress3);
                                                    wd2Var.z.g(canvas4);
                                                    canvas4.restore();
                                                    canvas4.drawCircle(-bm.M(z7 ? 35.0f : 22.0f), bm.M(9.0f), bm.M(11.0f), this.J);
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
                                            p0c.V1.setColor(yd2Var.e2(yd2Var.T5.Y3() ? p0c.kc : p0c.ie));
                                            if (this.C && !z8) {
                                                p0c.V1.setAlpha((int) ((255 - i32) * (p0c.V1.getAlpha() / 255.0f)));
                                            }
                                            rectF2.set((-bm.M(z7 ? 35.0f : 22.0f)) - bm.M(8.5f), bm.M(9.0f) - bm.M(8.5f), bm.M(8.5f) + (-bm.M(23.0f)), bm.M(8.5f) + bm.M(9.0f));
                                            RectF rectF6 = rectF2;
                                            canvas4.drawArc(rectF6, this.E, yd2Var.h5, false, p0c.V1);
                                            rectF = rectF6;
                                            canvas4 = canvas;
                                            i28 = i35;
                                            canvas4.restore();
                                        }
                                    }
                                } else if (!z7) {
                                    if (wd2Var.i) {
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
                                        this.K.setColor(yd2Var.e2(yd2Var.T5.Y3() ? p0c.kc : p0c.ie));
                                        canvas4.save();
                                        canvas4.translate(-bm.M(z7 ? 35.0f : 22.0f), bm.M(9.0f));
                                        canvas4.drawPath(this.L, this.K);
                                        canvas4.restore();
                                    } else {
                                        p0c.Y1.setColor(yd2Var.e2(yd2Var.T5.Y3() ? p0c.kc : p0c.ie));
                                        canvas4.drawCircle(-bm.M(z7 ? 35.0f : 22.0f), bm.M(9.0f), bm.M(2.5f), p0c.Y1);
                                    }
                                }
                                rectF = rectF2;
                                i35 = i28;
                                if (this.x) {
                                }
                                if (yd2Var.T5.Y3()) {
                                }
                                if (this.C) {
                                    p0c.V1.setAlpha((int) ((255 - i32) * (p0c.V1.getAlpha() / 255.0f)));
                                }
                                float f452 = -bm.M(z7 ? 35.0f : 22.0f);
                                float M252 = bm.M(9.0f);
                                float M262 = bm.M(z6 ? 8.0f : 8.5f);
                                if (z6) {
                                }
                                int M272 = bm.M(z6 ? 8.0f : 8.5f);
                                i36 = p0c.e7;
                                if (yd2Var.T5.Y3()) {
                                    i36 = p0c.lb;
                                }
                                yd2Var.k7[i28].h(-1, yd2Var.T5.Y3() ? p0c.kc : p0c.ie, i36);
                                i37 = M272 / 2;
                                yd2Var.k7[i28].e((-bm.M(z7 ? 35.0f : 22.0f)) - i37, bm.M(9.0f) - i37, M272, M272);
                                yd2Var.k7[i28].i(z6 ? bm.M(5.0f) : 0.0f);
                                yd2Var.k7[i28].l(z6 ? 19.0f : 20.0f);
                                yd2Var.k7[i28].a(canvas3);
                                if (wd2Var.t != null) {
                                    if (this.J == null) {
                                    }
                                    float progress32 = yd2Var.k7[i28].getProgress();
                                    float V12 = bm.V1(0.5f, 1.0f, progress32);
                                    wd2Var.z.g0(bm.M(8.0f) + ((-bm.M(!z7 ? 35.0f : 22.0f)) - i37), bm.M(9.0f) - (bm.M(20.0f) / 2), bm.M(20.0f), bm.M(20.0f));
                                    ImageReceiver imageReceiver3 = wd2Var.z;
                                    canvas4 = canvas;
                                    canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.v(), wd2Var.z.w(), xw7.d4, 31);
                                    canvas4.save();
                                    ImageReceiver imageReceiver22 = wd2Var.z;
                                    canvas4.scale(V12, V12, imageReceiver22.L0, imageReceiver22.r());
                                    wd2Var.z.setAlpha(progress32);
                                    wd2Var.z.g(canvas4);
                                    canvas4.restore();
                                    canvas4.drawCircle(-bm.M(z7 ? 35.0f : 22.0f), bm.M(9.0f), bm.M(11.0f), this.J);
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
                    p0c.J2.setAlpha(i52);
                    if (M4) {
                    }
                    rectF2 = rectF;
                    i34 = 2;
                    if (M4) {
                    }
                    if (yd2Var.J2()) {
                    }
                    if (this.C) {
                        p0c.Y1.setAlpha((int) ((255 - i32) * (p0c.Y1.getAlpha() / 255.0f)));
                    }
                    canvas4 = canvas;
                    canvas4.drawLine(-bm.M(f8), bm.M(f10) + i49, f26 - bm.M(z7 ? 71.0f : 58.0f), bm.M(f10) + i49, p0c.Y1);
                    if (M4) {
                    }
                    rectF = rectF2;
                    i35 = i28;
                    if (this.x) {
                    }
                    if (yd2Var.T5.Y3()) {
                    }
                    if (this.C) {
                    }
                    float f4522 = -bm.M(z7 ? 35.0f : 22.0f);
                    float M2522 = bm.M(9.0f);
                    float M2622 = bm.M(z6 ? 8.0f : 8.5f);
                    if (z6) {
                    }
                    int M2722 = bm.M(z6 ? 8.0f : 8.5f);
                    i36 = p0c.e7;
                    if (yd2Var.T5.Y3()) {
                    }
                    yd2Var.k7[i28].h(-1, yd2Var.T5.Y3() ? p0c.kc : p0c.ie, i36);
                    i37 = M2722 / 2;
                    yd2Var.k7[i28].e((-bm.M(z7 ? 35.0f : 22.0f)) - i37, bm.M(9.0f) - i37, M2722, M2722);
                    yd2Var.k7[i28].i(z6 ? bm.M(5.0f) : 0.0f);
                    yd2Var.k7[i28].l(z6 ? 19.0f : 20.0f);
                    yd2Var.k7[i28].a(canvas3);
                    if (wd2Var.t != null) {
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
            long j6 = j2;
            float f46 = f7;
            arrayList2 = arrayList;
            int i56 = i10;
            i16 = i4;
            i17 = i3;
            if (arrayList2.isEmpty()) {
                wd2 wd2Var2 = (wd2) o40.h(1, arrayList2);
                int i57 = wd2Var2.b;
                int i58 = wd2Var2.c;
                if (wd2Var2.A != null) {
                    i57 = bm.Y1(fe2Var.L1, wd2Var2.C, i57);
                    i58 = bm.Y1(fe2Var.L1, wd2Var2.D, i58);
                }
                i18 = yd2Var.mb + i57 + i58;
            } else {
                i18 = 0;
            }
            if (this.s) {
                i19 = 0;
            } else {
                i19 = fe2Var.V2 ? bm.Y1(fe2Var.L1, fe2Var.X2, yd2Var.Q1) : yd2Var.Q1;
            }
            if (this.s || this.l == null) {
                i20 = i17;
                i21 = i16;
            } else {
                int M28 = bm.M(f10) + i18;
                int M29 = bm.M(44.33f);
                jr8 jr8Var = this.l;
                TLRPC.Poll poll6 = yd2Var.m5;
                jr8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? p0c.C2 : p0c.z2).getColor());
                i20 = i17;
                i21 = i16;
                this.l.setBounds(i20, M28, i21, M29 + M28);
                this.l.draw(canvas4);
                if (yd2Var.kb != null) {
                    canvas4.save();
                    canvas4.translate(i20, M28);
                    yd2Var.kb.p1(yd2Var);
                    canvas4.restore();
                }
                if ((!yd2Var.Z4 && !yd2Var.a5 && !yd2Var.b5) || z8 || this.C) {
                    int color4 = p0c.Y1.getColor();
                    if (yd2Var.J2()) {
                        p0c.Y1.setColor(yd2Var.e2(yd2Var.T5.Y3() ? p0c.mc : p0c.ke));
                    } else {
                        p0c.Y1.setColor(yd2Var.e2(yd2Var.T5.Y3() ? p0c.lc : p0c.je));
                    }
                    if (this.C && !z8) {
                        p0c.Y1.setAlpha((int) ((255 - i55) * (p0c.Y1.getAlpha() / 255.0f)));
                    }
                    float f47 = M28 + i19;
                    canvas4.drawLine((f46 + bm.M(35.0f)) - bm.M(f8), f47, ((f46 + bm.M(35.0f)) + f26) - bm.M(58.0f), f47, p0c.Y1);
                    p0c.Y1.setColor(color4);
                }
            }
            if (this.s) {
                i18 += i19;
            }
            ns8 ns8Var2 = this.k;
            float b = ns8Var2 == null ? ns8Var2.b() : 0.0f;
            float f48 = (M4 && (ioVar = yd2Var.C3) != null && ioVar.isVisible()) ? 1.0f : 0.0f;
            z2 = yd2Var.u2;
            float f49 = !z2 ? 1.0f : 0.0f;
            if (z2) {
                f12 = b;
                if (yd2Var.B3 != null) {
                    float M30 = ((1.0f - f48) * bm.M(6.0f)) + bm.M(25.0f) + i18;
                    canvas4.save();
                    if (fe2Var.x0) {
                        canvas4.translate(((yd2Var.getBackgroundDrawableRight() + fe2Var.i0) + (yd2Var.getBackgroundDrawableLeft() + fe2Var.h0)) / f8, M30);
                    } else {
                        canvas4.translate((yd2Var.getBackgroundDrawableRight() + yd2Var.getBackgroundDrawableLeft()) / f8, M30);
                    }
                    yd2Var.B3.setBounds(-1, -1, 1, 1);
                    io ioVar2 = yd2Var.B3;
                    TLRPC.Poll poll7 = yd2Var.m5;
                    ioVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? p0c.C2 : p0c.z2).getColor());
                    yd2Var.B3.draw(canvas4);
                    canvas4.restore();
                }
            } else {
                int M31 = bm.M((yd2Var.T5.Y3() || yd2Var.F6 || yd2Var.J) ? f8 : 8.0f) + yd2Var.getCurrentBackgroundLeft();
                int M32 = bm.M(f10) + i18;
                if (yd2Var.T5.Y3()) {
                    p0c.G2.setColor(yd2Var.e2(p0c.Ib));
                } else {
                    p0c.G2.setColor(yd2Var.e2(p0c.vd));
                }
                f12 = b;
                yd2Var.M2.set(M31, M32, yd2Var.D2 + M31, bm.M(44.0f) + M32);
                Drawable drawable3 = drawableArr[0];
                if (drawable3 != null && iArr[0] == i56) {
                    drawable3.setBounds(M31 - bm.M(this.b ? 6.0f : 0.0f), M32, yd2Var.D2 + M31, bm.M(44.0f) + M32);
                    drawableArr[0].draw(canvas4);
                }
                if (yd2Var.T5.c4() && (ns8Var = this.k) != null) {
                    ns8Var.c(yd2Var.e2(yd2Var.T5.Y3() ? p0c.Ib : p0c.vd));
                    this.k.setBounds(i20, M32, i21, bm.M(44.0f) + M32);
                    this.k.d((-bm.M(7.0f)) * f48);
                    this.k.draw(canvas4);
                } else if (yd2Var.r2 != null) {
                    canvas4.save();
                    canvas4.translate(M31 + yd2Var.B2, bm.M(14.5f) + M32);
                    yd2Var.r2.draw(canvas4);
                    canvas4.restore();
                }
            }
            if (!M4 || yd2Var.C3 == null) {
                f13 = 1.0f;
            } else {
                float M33 = (bm.M(3.0f) * f49) + ho4.z(1.0f, f48, bm.M(6.0f), bm.M(41.0f) + i18);
                canvas4.save();
                if (fe2Var.x0) {
                    canvas4.translate(((yd2Var.getBackgroundDrawableRight() + fe2Var.i0) + (yd2Var.getBackgroundDrawableLeft() + fe2Var.h0)) / f8, M33);
                } else {
                    canvas4.translate((i20 + i21) / f8, M33);
                }
                yd2Var.C3.setBounds(-1, -1, 1, 1);
                io ioVar3 = yd2Var.C3;
                TLRPC.Poll poll8 = yd2Var.m5;
                ioVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? p0c.C2 : p0c.z2).getColor());
                f13 = 1.0f;
                eu3.b(canvas4, yd2Var.C3, 1.0f - f12);
                canvas4.restore();
            }
            j(j6);
            canvas4.restore();
            if (f12 >= f13) {
                yd2Var.Z(true);
            }
            mc9Var = yd2Var.r3;
            if (mc9Var == null) {
                if ((mc9Var.e || mc9Var.f) && (eb7Var = yd2Var.Q6) != null) {
                    canvas4.save();
                    canvas4.clipPath(eb7Var.n());
                    Paint paint6 = yd2Var.r3.i;
                    fc7 fc7Var2 = yd2Var.T5;
                    int e24 = yd2Var.e2((fc7Var2 == null || !fc7Var2.Y3() || yd2Var.T5.t1) ? p0c.Fd : p0c.Lb);
                    p0c.h1();
                    paint6.setColor(p0c.p1(0.2f, e24));
                    yd2Var.r3.c(canvas4, yd2Var.o0, yd2Var.u0, eb7Var.getBounds(), yd2Var.T1(true));
                    canvas.restore();
                    return;
                }
                return;
            }
            return;
        }
        M = yd2Var2.i7 - yd2Var2.g7;
        compactAvatarColumnWidth = bm.M(11.0f);
        f4 = compactAvatarColumnWidth + M;
        z = fe2Var2.x0;
        if (z) {
        }
        f5 = f4;
        float f252 = yd2Var2.g7;
        if (z) {
        }
        float f262 = f252;
        int M52 = (int) (f5 - bm.M(9.0f));
        float f272 = f5 + f262;
        int M62 = (int) (f272 - bm.M(22.0f));
        if (f <= bm.M(8.0f)) {
        }
        if (yd2Var.o2 == null) {
        }
        zr8Var = this.m;
        if (zr8Var == null) {
        }
        i8 = i6;
        i9 = i;
        f7 = f5;
        int M152 = bm.M(20.0f) + i7 + yd2Var.mb + this.q + yd2Var.x3 + i5;
        if (yd2Var.h3 == null) {
        }
        if (yd2Var.a5) {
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
        M4 = yd2Var.T5.M4();
        TLRPC.Poll poll32 = yd2Var.m5;
        if (poll32 == null) {
        }
        if (M4) {
        }
        if (yd2Var.Z4) {
        }
        if (this.C) {
        }
        f11 = 255.0f;
        i14 = (int) f11;
        max = Math.max(yd2Var.V4, (int) r12);
        while (true) {
            i15 = yd2Var.W4;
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
        long j62 = j2;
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
        ns8 ns8Var22 = this.k;
        if (ns8Var22 == null) {
        }
        if (M4) {
        }
        z2 = yd2Var.u2;
        if (!z2) {
        }
        if (z2) {
        }
        if (M4) {
        }
        f13 = 1.0f;
        j(j62);
        canvas4.restore();
        if (f12 >= f13) {
        }
        mc9Var = yd2Var.r3;
        if (mc9Var == null) {
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.T4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((wd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        jr8 jr8Var = this.l;
        if (jr8Var != null) {
            jr8Var.a.setState(StateSet.NOTHING);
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
    public final void i(fc7 fc7Var, boolean z) {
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
        wf9 wf9Var;
        int i2;
        int i3;
        boolean z10;
        CharSequence charSequence2;
        int i4;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        wd2 wd2Var;
        Boolean bool;
        tx9 W;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i7;
        wf9 wf9Var2;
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
        wd2 wd2Var2;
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
        xhc xhcVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        io ioVar;
        int currentTime;
        int i15;
        TLRPC.Message message2;
        xhc xhcVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i16;
        boolean z17;
        int i17;
        fc7 fc7Var2 = fc7Var;
        yd2 yd2Var = this.a;
        wf9 wf9Var3 = yd2Var.O;
        ArrayList arrayList5 = yd2Var.T4;
        int i18 = yd2Var.d6;
        if (yd2Var.p5 == null) {
            yd2Var.p5 = new v5c();
        }
        yd2Var.b5 = false;
        yd2Var.B0(0);
        yd2Var.A9 = true;
        yd2Var.K9 = !yd2Var.x6;
        yd2Var.O1 = false;
        int min = Math.min(bm.M(500.0f), fc7Var2.p1());
        yd2Var.g7 = bm.M(31.0f) + min;
        TLRPC.MessageMedia r1 = fc7.r1(fc7Var2.k);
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
            yd2Var.a5 = z21;
            z2 = z18;
            yd2Var.b5 = fc7Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = wi6.L0(2131750646);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? wi6.L0(z23 ? 2131746037 : 2131754233) : z23 ? wi6.L0(2131746180) : wi6.L0(2131754234);
            }
            L0 = L02;
            yd2Var.m5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            yd2Var.n5 = pollResults2.results;
            yd2Var.o5 = pollResults2.total_voters;
            CharSequence charSequence6 = fc7Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                fc7Var2.m0();
                this.d = fc7Var2.A;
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
                        this.n = new zr8(i18, yd2Var, yd2Var.ic, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                    }
                    z17 = z19;
                    i17 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(fc7Var2, tL_messageMediaPoll.results.solution_media, fc7Var, i17, vr8.c(-3, fc7Var2.k), !z);
                    zr8 zr8Var = this.n;
                    if (zr8Var.T) {
                        this.f = zr8Var.i(i17);
                    }
                    if (yd2Var.O0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(wi6.L0(2131746038), p0c.S2, min - bm.M(30.0f), TextUtils.TruncateAt.END), p0c.S2, min - bm.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                dc7 dc7Var = new dc7(fc7Var2, this.d, p0c.U2, i17 - bm.M(11.0f));
                yd2Var.t3 = dc7Var;
                int M3 = bm.M(37.0f) + dc7Var.b();
                int i20 = this.f;
                this.g = M3 + (i20 > 0 ? i20 + bm.M(14.0f) : 0);
                z3 = false;
                yd2Var.Wa = bn.update(0, (View) yd2Var, false, yd2Var.Wa, (ArrayList<cc7>) yd2Var.t3.f);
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
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) r1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = wi6.L0((!todoList.others_can_complete || fc7Var2.D0() == znc.h(i18).e()) ? 2131748130 : 2131748257);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (fc7Var2.M2 && (message2 = fc7Var2.k) != null && (xhcVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = xhcVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        yd2Var.Z4 = fc7Var2.f5();
        this.w = fc7Var2.K2();
        float f4 = f;
        this.x = q7e.a(at8.a(fc7Var2), 7);
        if (yd2Var.Z4) {
            fc7Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = sy3.l(new SpannableStringBuilder(tL_textWithEntities.text), p0c.I2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable M5 = fc7.M5(l, arrayList6, p0c.I2.getFontMetricsInt(), true);
            fc7.a(M5, tL_textWithEntities.entities, yd2Var.T5.Y3());
            charSequence = M5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, p0c.I2, (bm.M(2.0f) + min) - (yd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, p0c.N2, min, truncateAt), p0c.N2, (bm.M(2.0f) + min) - (yd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        yd2Var.h3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = wi6.a0;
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
        int M4 = min - bm.M(fc7Var2.Y3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (yd2Var.m6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? p0c.C2 : p0c.z2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) r1;
                ellipsize = (yd2Var.T5.Y3() || yd2Var.T5.D0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? wi6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(fc7.C0(tL_messageMediaToDo2))) : wi6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(fc7.C0(tL_messageMediaToDo2)), qi3.k(znc.t0, yd2Var.T5.d1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? wi6.L0(2131747726) : wi6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? wi6.L0(2131747727) : wi6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!yd2Var.a5 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) r1;
                int i22 = tL_messageMediaPoll2.poll.close_date;
                if (i22 > 0 && (currentTime = i22 - ConnectionsManager.getInstance(i18).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    p03 p03Var = this.j;
                    if (p03Var == null) {
                        p03Var = new p03(new z51((byte) 3, this, z26));
                        this.j = p03Var;
                    }
                    z9 = z5;
                    p03Var.a(currentTime);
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
                    yd2Var.C3.u(((z9 || z6) ? p0c.C2 : p0c.z2).getColor());
                    yd2Var.C3.t(wi6.M(currentTime, z26), !z, true);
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
                    yd2Var.B3.u(((!z9 || z6) ? p0c.C2 : p0c.z2).getColor());
                    yd2Var.B3.t(ellipsize, !z, true);
                    yd2Var.A3 = null;
                }
            }
            z9 = z5;
            p03 p03Var2 = this.j;
            if (p03Var2 != null) {
                p03Var2.b();
            }
            yd2Var.C3 = null;
            ioVar = yd2Var.B3;
            if (ioVar == null) {
            }
            ioVar.w(bm.M(13.0f));
            yd2Var.B3.u(((!z9 || z6) ? p0c.C2 : p0c.z2).getColor());
            yd2Var.B3.t(ellipsize, !z, true);
            yd2Var.A3 = null;
        }
        yd2Var.j3(fc7Var2);
        e(z24 ? 30 : pk7.u1(i18).n4.Y.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) r1).results) == null) {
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
                wd2 wd2Var3 = (wd2) obj5;
                wd2Var3.b();
                yd2 yd2Var2 = wd2Var3.E;
                bn.release(yd2Var2, wd2Var3.r);
                wd2Var3.r = null;
                bn.release(yd2Var2, wd2Var3.B);
                wd2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = yd2Var.O0 && (yd2Var.Z4 || yd2Var.a5 || yd2Var.b5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    wd2 wd2Var4 = (wd2) arrayList2.get(i24);
                    int i25 = wd2Var4.f;
                    wd2Var4.d = (int) Math.ceil(((wd2Var4.d - i25) * this.r) + i25);
                    float f7 = wd2Var4.h;
                    wd2Var4.g = ((wd2Var4.g - f7) * this.r) + f7;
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
            pia B = pia.B(i18);
            fc7 fc7Var3 = yd2Var.T5;
            bArr = fc7Var3 == null ? null : (byte[]) B.w.get("poll_" + fc7Var3.H1());
        }
        int i26 = fc7Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = yd2Var.o2;
        int height = i26 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i27 = 100;
        if (z2) {
            yd2Var.w1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) r1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    zr8 zr8Var2 = new zr8(i18, yd2Var, yd2Var.ic, false);
                    this.m = zr8Var2;
                    zr8Var2.b.q0(yd2Var.T0);
                }
                int M6 = ((yd2Var.g7 - bm.M(13.0f)) - bm.M(2.0f)) - bm.M(2.0f);
                arrayList3 = arrayList2;
                wf9Var = wf9Var3;
                i2 = min;
                obj3 = bn.class;
                obj4 = py3.class;
                this.m.o(fc7Var2, tL_messageMediaPoll3.attached_media, fc7Var, M6, vr8.c(-2, fc7Var2.k), !z);
                zr8 zr8Var3 = this.m;
                if (zr8Var3.T) {
                    this.o = M6;
                    int i28 = zr8Var3.i(M6);
                    this.p = i28;
                    int M7 = bm.M(4.0f) + bm.M(4.0f) + i28;
                    this.q = M7;
                    height += M7;
                }
                if (yd2Var.O0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                wf9Var = wf9Var3;
                i2 = min;
                obj3 = bn.class;
                obj4 = py3.class;
            }
            c6c.b(tL_messageMediaPoll3.poll, znc.h(i18).e());
            TLRPC.Poll poll4 = tL_messageMediaPoll3.poll;
            ArrayList<TLRPC.PollAnswer> arrayList9 = poll4.shuffled_answers;
            if (arrayList9 == null) {
                arrayList9 = poll4.answers;
            }
            ArrayList<TLRPC.PollAnswer> arrayList10 = arrayList9;
            int size3 = poll4.answers.size();
            int i29 = 0;
            while (true) {
                if (i29 >= size3) {
                    break;
                }
                if (tL_messageMediaPoll3.poll.answers.get(i29).media != null) {
                    this.u = true;
                    break;
                }
                i29++;
            }
            int size4 = arrayList10.size();
            byte[] bArr3 = bArr;
            int i30 = 0;
            int i31 = 0;
            boolean z28 = false;
            int i32 = 0;
            while (i30 < size4) {
                TLRPC.PollAnswer pollAnswer2 = arrayList10.get(i30);
                int i33 = size4;
                fc7 fc7Var4 = yd2Var.T5;
                int i34 = i30;
                if (!fc7Var4.M2 || (message = fc7Var4.k) == null || (xhcVar = message.translatedPoll) == null) {
                    i8 = i31;
                } else {
                    ArrayList arrayList11 = xhcVar.b;
                    int size5 = arrayList11.size();
                    i8 = i31;
                    int i35 = 0;
                    while (i35 < size5) {
                        Object obj6 = arrayList11.get(i35);
                        i35++;
                        ArrayList arrayList12 = arrayList11;
                        TLRPC.PollAnswer pollAnswer3 = (TLRPC.PollAnswer) obj6;
                        int i36 = size5;
                        if (Arrays.equals(pollAnswer3.option, pollAnswer2.option)) {
                            pollAnswer = pollAnswer3;
                            z11 = true;
                            break;
                        } else {
                            size5 = i36;
                            arrayList11 = arrayList12;
                        }
                    }
                }
                pollAnswer = pollAnswer2;
                z11 = false;
                int i37 = i32;
                CharSequence n = sy3.n(new SpannableStringBuilder(pollAnswer.text.text), p0c.I2.getFontMetricsInt(), false, null, 0, 1.0f, i37);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable N5 = fc7.N5(n, arrayList13, p0c.J2.getFontMetricsInt(), true, 1.2f, i37);
                    z12 = z11;
                    fc7.a(N5, pollAnswer.text.entities, yd2Var.T5.Y3());
                    charSequence4 = N5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = ((bn[]) spannable.getSpans(0, charSequence5.length(), obj3)).length + ((py3[]) spannable.getSpans(0, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = 0;
                }
                i32 = i37 + i9;
                if (arrayList != null) {
                    for (int i38 = 0; i38 < arrayList.size(); i38++) {
                        TLRPC.PollAnswer pollAnswer4 = ((wd2) arrayList.get(i38)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((wd2) arrayList.get(i38)).s.option, pollAnswer.option))) {
                            wd2Var2 = (wd2) arrayList.get(i38);
                            break;
                        }
                    }
                }
                wd2Var2 = null;
                wd2 wd2Var5 = new wd2(yd2Var);
                if (wd2Var2 != null) {
                    wd2Var5.v = wd2Var2.v;
                    wd2Var5.w = wd2Var2.w;
                    wd2Var5.x = wd2Var2.x;
                    wd2Var2.x = null;
                } else {
                    int e2 = yd2Var.e2(p0c.c6);
                    wd2Var5.v = e2;
                    wd2Var5.w = p0c.W(e2, 0, 0);
                }
                if (wd2Var5.x == null) {
                    wd2Var5.x = new xr8(i18, yd2Var);
                }
                String c = vr8.c(pollAnswer.unshuffled_index, fc7Var2.k);
                xr8 xr8Var = wd2Var5.x;
                xr8Var.f = this.u;
                wd2 wd2Var6 = wd2Var2;
                TLRPC.PollAnswer pollAnswer5 = pollAnswer;
                byte[] bArr4 = bArr2;
                ArrayList arrayList14 = arrayList;
                ArrayList<TLRPC.PollAnswer> arrayList15 = arrayList10;
                int i39 = i8;
                Object obj7 = obj3;
                int i40 = height;
                int i41 = i18;
                boolean z29 = z12;
                Object obj8 = obj4;
                fc7Var2 = fc7Var;
                xr8Var.g(fc7Var2, pollAnswer.media, fc7Var, c, !z);
                if (yd2Var.O0) {
                    wd2Var5.a();
                }
                wd2Var5.w.setCallback(yd2Var);
                wd2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, p0c.J2, i2 - bm.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                wd2Var5.p = staticLayout5;
                wd2Var5.o = false;
                wd2Var5.r = bn.update(0, (View) yd2Var, false, wd2Var5.r, staticLayout5);
                wd2Var5.b = bm.M(52.0f) + i40;
                wd2Var5.c = wd2Var5.p.getHeight();
                wd2Var5.u = z29;
                if (wd2Var6 != null && wd2Var6.u != z29) {
                    StaticLayout staticLayout6 = wd2Var6.p;
                    wd2Var5.A = staticLayout6;
                    wd2Var5.B = bn.update(0, (View) yd2Var, false, wd2Var5.B, staticLayout6);
                    wd2Var5.C = wd2Var6.b;
                    wd2Var5.D = wd2Var6.c;
                }
                arrayList5.add(wd2Var5);
                arrayList8.add(wd2Var5);
                int w = nu9.w(26.66f, wd2Var5.c, i40);
                int lineCount2 = wd2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? wd2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && wd2Var5.p.getParagraphDirection(0) == -1;
                float M8 = (r52 - bm.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i42 = 0;
                    while (i42 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i42);
                        int i43 = w;
                        int i44 = size6;
                        if (Arrays.equals(wd2Var5.s.option, pollAnswerVoters.option)) {
                            xr8 xr8Var2 = wd2Var5.x;
                            if (xr8Var2 != null) {
                                boolean z31 = !yd2Var.m6 && (yd2Var.Z4 || yd2Var.b5 || yd2Var.a5 || (this.x && (!this.v || this.w)));
                                xr8Var2.E.a(z31, (wd2Var6 == null || z) ? false : true);
                                xr8 xr8Var3 = wd2Var5.x;
                                int i45 = pollAnswerVoters.voters;
                                if (wd2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                xr8Var3.j(i45, z16);
                                wd2Var5.x.i(pollAnswerVoters.recent_voters, (wd2Var6 == null || z) ? false : true);
                                float e = wd2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M8 - ((float) bm.M(10.0f)) > e;
                                wd2Var5.o = z32;
                                if (!z15 || (e <= M8 && (!z30 || z32))) {
                                    i12 = i43;
                                } else {
                                    wd2Var5.c = bm.M(22.0f) + wd2Var5.c;
                                    i12 = bm.M(22.0f) + i43;
                                }
                                z14 = true;
                            } else {
                                i12 = i43;
                                z14 = false;
                            }
                            wd2Var5.i = pollAnswerVoters.chosen;
                            int i46 = pollAnswerVoters.voters;
                            wd2Var5.j = i46;
                            wd2Var5.l = pollAnswerVoters.correct;
                            if ((yd2Var.Z4 || yd2Var.a5 || yd2Var.b5 || (this.x && (!this.v || this.w))) && (i13 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = t7f.a(i46 / i13, f3, f4) * 100.0f;
                                i14 = (int) a;
                                wd2Var5.d = i14;
                                wd2Var5.e = a - i14;
                            } else {
                                f3 = f5;
                                wd2Var5.d = 0;
                                wd2Var5.e = f3;
                                i14 = 0;
                            }
                            if (i39 == 0) {
                                i39 = i14;
                            } else if (i14 != 0 && i39 != i14) {
                                z28 = true;
                            }
                            i27 -= i14;
                            i10 = i12;
                            z13 = z14;
                            i31 = i39;
                            if (!z13) {
                                wd2Var5.x.E.a(false, (wd2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i47 = 0;
                                while (i47 < size7) {
                                    arrayList4 = arrayList3;
                                    wd2 wd2Var7 = (wd2) arrayList4.get(i47);
                                    if (Arrays.equals(wd2Var5.s.option, wd2Var7.s.option)) {
                                        wd2Var5.f = wd2Var7.d;
                                        wd2Var5.h = wd2Var7.g;
                                        wd2Var5.k = wd2Var7.i;
                                        break;
                                    }
                                    i47++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = wd2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i11 = i34;
                                        yd2Var.g5 = i11;
                                        yd2Var.c5 = true;
                                        yd2Var.d5 = true;
                                        bArr3 = null;
                                    } else {
                                        i11 = i34;
                                    }
                                    if (yd2Var.Z4 || this.w || !this.v) {
                                        contains = yd2Var.T5.x1.contains(wd2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = yd2Var.k7;
                                        if (contains) {
                                            checkBoxBaseArr[i11].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i11].g(false, false);
                                        }
                                    } else {
                                        yd2Var.k7[i11].g(wd2Var5.i, false);
                                    }
                                    yd2Var.k7[i11].e = 0.85f;
                                    i30 = i11 + 1;
                                    arrayList3 = arrayList4;
                                    f5 = f3;
                                    size4 = i33;
                                    i18 = i41;
                                    obj3 = obj7;
                                    obj4 = obj8;
                                    arrayList = arrayList14;
                                    height = i10;
                                    arrayList10 = arrayList15;
                                    f4 = 1.0f;
                                }
                            }
                            i11 = i34;
                            bArr3 = bArr4;
                            if (yd2Var.Z4) {
                            }
                            contains = yd2Var.T5.x1.contains(wd2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = yd2Var.k7;
                            if (contains) {
                            }
                            yd2Var.k7[i11].e = 0.85f;
                            i30 = i11 + 1;
                            arrayList3 = arrayList4;
                            f5 = f3;
                            size4 = i33;
                            i18 = i41;
                            obj3 = obj7;
                            obj4 = obj8;
                            arrayList = arrayList14;
                            height = i10;
                            arrayList10 = arrayList15;
                            f4 = 1.0f;
                        } else {
                            i42++;
                            w = i43;
                            size6 = i44;
                            f4 = 1.0f;
                        }
                    }
                }
                i10 = w;
                f3 = f5;
                z13 = false;
                i31 = i39;
                if (!z13) {
                }
                if (arrayList3 != null) {
                }
                arrayList4 = arrayList3;
                if (bArr4 != null) {
                }
                i11 = i34;
                bArr3 = bArr4;
                if (yd2Var.Z4) {
                }
                contains = yd2Var.T5.x1.contains(wd2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = yd2Var.k7;
                if (contains) {
                }
                yd2Var.k7[i11].e = 0.85f;
                i30 = i11 + 1;
                arrayList3 = arrayList4;
                f5 = f3;
                size4 = i33;
                i18 = i41;
                obj3 = obj7;
                obj4 = obj8;
                arrayList = arrayList14;
                height = i10;
                arrayList10 = arrayList15;
                f4 = 1.0f;
            }
            int i48 = i18;
            ArrayList arrayList16 = arrayList;
            int i49 = height;
            rd2 rd2Var = yd2Var.kb;
            if (rd2Var == null || !rd2Var.e0() || !tL_messageMediaPoll3.poll.open_answers || yd2Var.a5 || fc7Var2.r1 || fc7Var2.t3() || tL_messageMediaPoll3.poll.answers.size() >= pk7.u1(i48).n4.Y.f()) {
                height = i49;
            } else {
                if (this.l == null) {
                    jr8 jr8Var = new jr8(yd2Var.getContext(), yd2Var.ic);
                    this.l = jr8Var;
                    jr8Var.setCallback(yd2Var);
                    jr8Var.a.setCallback(yd2Var);
                }
                this.s = true;
                rd2 rd2Var2 = yd2Var.kb;
                int W2 = rd2Var2 != null ? rd2Var2.W(yd2Var) : 0;
                boolean z33 = W2 > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(bm.M(44.33f), W2);
                yd2Var.Q1 = max;
                height = i49 + max;
            }
            int size8 = arrayList16.size();
            int i50 = 0;
            while (i50 < size8) {
                Object obj9 = arrayList16.get(i50);
                i50++;
                wd2 wd2Var8 = (wd2) obj9;
                wd2Var8.b();
                wd2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i27;
        } else {
            Object obj10 = bn.class;
            Object obj11 = py3.class;
            wf9Var = wf9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (r1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) r1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i51 = height;
                int i52 = 0;
                int i53 = 0;
                while (i52 < size9) {
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo3.todo.list.get(i52);
                    int i54 = i53;
                    CharSequence n2 = sy3.n(new SpannableStringBuilder(todoItem.title.text), p0c.I2.getFontMetricsInt(), false, null, 0, 1.0f, i54);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable N52 = fc7.N5(n2, arrayList18, p0c.J2.getFontMetricsInt(), true, 1.2f, i54);
                        fc7.a(N52, todoItem.title.entities, yd2Var.T5.Y3());
                        charSequence2 = N52;
                    } else {
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i4 = size9;
                        i5 = i52;
                        obj = obj10;
                        i6 = ((bn[]) spannable2.getSpans(0, charSequence2.length(), obj)).length + ((py3[]) spannable2.getSpans(0, charSequence2.length(), obj2)).length;
                    } else {
                        i4 = size9;
                        i5 = i52;
                        obj = obj10;
                        obj2 = obj11;
                        i6 = 0;
                    }
                    i53 = i54 + i6;
                    if (arrayList17 != null) {
                        for (int i55 = 0; i55 < arrayList17.size(); i55++) {
                            wd2Var = (wd2) arrayList17.get(i55);
                            TLRPC.TodoItem todoItem2 = wd2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    wd2Var = null;
                    Boolean E = pia.B(i18).E(fc7Var2, todoItem);
                    wd2 wd2Var9 = new wd2(yd2Var);
                    wd2Var9.q = wd2Var != null ? wd2Var.q : null;
                    if (wd2Var != null) {
                        wd2Var9.v = wd2Var.v;
                        W = wd2Var.w;
                        wd2Var9.w = W;
                        bool = E;
                    } else {
                        int e22 = yd2Var.e2(p0c.c6);
                        wd2Var9.v = e22;
                        bool = E;
                        W = p0c.W(e22, 0, 0);
                        wd2Var9.w = W;
                    }
                    W.setCallback(yd2Var);
                    if (wd2Var != null) {
                        wd2Var9.y = wd2Var.y;
                        wd2Var9.z = wd2Var.z;
                        wd2Var.y = null;
                        wd2Var.z = null;
                    }
                    if (wd2Var9.y == null) {
                        wd2Var9.y = new ad0();
                    }
                    if (wd2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
                        wd2Var9.z = imageReceiver;
                        imageReceiver.o0(bm.M(20.0f));
                    }
                    if (yd2Var.O0) {
                        wd2Var9.a();
                    }
                    wd2Var9.i = false;
                    if (tL_messageMediaToDo3.completions.isEmpty()) {
                        obj10 = obj;
                    } else {
                        ArrayList<TLRPC.TodoCompletion> arrayList19 = tL_messageMediaToDo3.completions;
                        int size10 = arrayList19.size();
                        obj10 = obj;
                        int i56 = 0;
                        while (i56 < size10) {
                            TLRPC.TodoCompletion todoCompletion = arrayList19.get(i56);
                            int i57 = i56 + 1;
                            ArrayList<TLRPC.TodoCompletion> arrayList20 = arrayList19;
                            TLRPC.TodoCompletion todoCompletion2 = todoCompletion;
                            int i58 = size10;
                            if (todoCompletion2.id == todoItem.id) {
                                wd2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject d2 = pk7.u1(i18).d2(qi3.n(todoCompletion2.completed_by));
                                wd2Var9.y.k(d2);
                                wd2Var9.z.S(d2, wd2Var9.y, null);
                                wd2Var9.q = new dxb(qi3.l(d2), 12.0f);
                                break;
                            }
                            i56 = i57;
                            arrayList19 = arrayList20;
                            size10 = i58;
                        }
                    }
                    obj11 = obj2;
                    tL_messageMediaToDo = tL_messageMediaToDo3;
                    if (bool != null) {
                        wd2Var9.i = bool.booleanValue();
                    }
                    if (!wd2Var9.i || fc7Var2.q()) {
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
                    wd2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, p0c.J2, i2 - bm.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    wd2Var9.p = staticLayout7;
                    wd2Var9.r = bn.update(0, (View) yd2Var, false, wd2Var9.r, staticLayout7);
                    wd2Var9.b = bm.M(52.0f) + i51;
                    wd2Var9.c = wd2Var9.p.getHeight();
                    wd2Var9.u = false;
                    if (wd2Var != null && wd2Var.u) {
                        StaticLayout staticLayout8 = wd2Var.p;
                        wd2Var9.A = staticLayout8;
                        wd2Var9.B = bn.update(0, (View) yd2Var, false, wd2Var9.B, staticLayout8);
                        wd2Var9.C = wd2Var.b;
                        wd2Var9.D = wd2Var.c;
                    }
                    arrayList5.add(wd2Var9);
                    arrayList8.add(wd2Var9);
                    i51 = nu9.w(26.66f, wd2Var9.c, i51);
                    yd2Var.k7[i5].g(wd2Var9.i, !z);
                    yd2Var.k7[i5].e = 1.0f;
                    i52 = i5 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i4;
                }
                int size11 = arrayList17.size();
                int i59 = 0;
                while (i59 < size11) {
                    Object obj12 = arrayList17.get(i59);
                    i59++;
                    wd2 wd2Var10 = (wd2) obj12;
                    ImageReceiver imageReceiver2 = wd2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.J();
                        wd2Var10.z = null;
                    }
                }
                height = i51;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M9 = yd2Var.g7 - bm.M(76.0f);
        int size12 = arrayList5.size();
        for (int i60 = 0; i60 < size12; i60++) {
            ((wd2) arrayList5.get(i60)).g = Math.max(bm.M(5.0f) / M9, r6.d / 100.0f);
        }
        yd2Var.setMessageObjectInternal(fc7Var2);
        this.b = false;
        if (!yd2Var.m6 || yd2Var.u2) {
            this.b = true;
            M = bm.M(13.0f) + height;
        } else {
            M = height - bm.M(10.0f);
        }
        int M10 = bm.M(73.0f);
        int i61 = yd2Var.mb;
        yd2Var.v0 = M10 + i61 + M;
        if (yd2Var.I) {
            yd2Var.mb = i61 - bm.M(1.0f);
        }
        yd2Var.E2 = false;
        if (z9 || z6) {
            int i62 = 0;
            int i63 = 0;
            i7 = 3;
            while (i62 < 3) {
                i63 = Math.max(i63, (int) Math.ceil(p0c.G2.measureText(i62 == 0 ? wi6.L0(2131746702) : i62 == 1 ? wi6.L0(2131746748) : wi6.L0(2131747727))));
                i62++;
            }
            int extraTimeX = yd2Var.getExtraTimeX() + yd2Var.S9 + (fc7Var2.Y3() ? bm.M(20.0f) : 0);
            wf9Var.getClass();
            wf9Var2 = wf9Var;
            if (wf9Var2.p && !yd2Var.G2() && extraTimeX >= ((yd2Var.g7 - bm.M(76.0f)) - i63) / 2) {
                yd2Var.v0 = bm.M(18.0f) + yd2Var.v0;
                yd2Var.E2 = true;
            }
        } else {
            wf9Var2 = wf9Var;
            i7 = 3;
        }
        wf9Var2.getClass();
        if (wf9Var2.p) {
            return;
        }
        wf9Var2.o(i2, i7);
        yd2Var.v0 = nu9.w(12.0f, wf9Var2.m, yd2Var.v0);
        int extraTimeX2 = yd2Var.getExtraTimeX() + yd2Var.S9 + (fc7Var2.Y3() ? bm.M(20.0f) : 0);
        if (yd2Var.G2() || extraTimeX2 < (yd2Var.g7 - bm.M(24.0f)) - wf9Var2.r) {
            return;
        }
        yd2Var.v0 = bm.M(16.0f) + yd2Var.v0;
        wf9Var2.k -= bm.M(16.0f);
    }

    public final void j(long j) {
        ud0 ud0Var;
        fc7 fc7Var;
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
                yd2Var.h5 = 4.0f - ((1.0f - bm.F.getInterpolation(f / 500.0f)) * (yd2Var.i5 ? 360 : xw7.s4));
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
        if (!yd2Var.u5 || ((fc7Var = yd2Var.T5) != null && fc7Var.L0)) {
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
                    ((wd2) arrayList.get(i)).k = false;
                }
            }
            yd2Var.invalidate();
        }
    }
}
