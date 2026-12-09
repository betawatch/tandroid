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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class be2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public td0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final vd2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public i03 j;
    public bq8 k;
    public xo8 l;
    public np8 m;
    public np8 n;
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

    public be2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new wa((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            ud2 ud2Var = (ud2) arrayList.get(i2);
            int i3 = ud2Var.d;
            if (i3 > 0) {
                ud2Var.d = i3 + 1;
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
        dj9 dj9Var;
        vd2 vd2Var = this.a;
        fc6 fc6Var = vd2Var.w4;
        ce2 ce2Var = vd2Var.xb;
        if ((this.d instanceof Spannable) && vd2Var.s3 != null && vd2Var.v4 == -1 && !vd2Var.tc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (vd2Var.x4 == 1 || vd2Var.u4 != null))) {
                int x = (int) motionEvent.getX();
                int O1 = (int) vd2Var.O1(motionEvent);
                float f2 = x;
                float f3 = vd2Var.w5;
                if (f2 >= f3) {
                    float f4 = O1;
                    float f5 = vd2Var.x5;
                    if (f4 >= f5) {
                        na7 na7Var = vd2Var.s3;
                        if (f2 <= f3 + na7Var.c && f4 <= f5 + na7Var.c(ce2Var)) {
                            int i = (int) (f4 - vd2Var.x5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < vd2Var.s3.f.size() && ((ma7) vd2Var.s3.f.get(i3)).r(vd2Var.s3.f, ce2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                ma7 ma7Var = (ma7) vd2Var.s3.f.get(i2);
                                float f6 = vd2Var.w5;
                                if (ma7Var.n()) {
                                    try {
                                        f = vd2Var.s3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        mf4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - ma7Var.r(vd2Var.s3.f, ce2Var));
                                int lineForVertical = ma7Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = ma7Var.n + ma7Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = ma7Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + ma7Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, vgc.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bn.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof tgc) || tgc.h) && !bm.D1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof bn) {
                                                bn bnVar2 = vd2Var.s4;
                                                if (bnVar2 == null || bnVar2 != characterStyle2) {
                                                    vd2Var.f3(1);
                                                    vd2Var.s4 = (bn) characterStyleArr3[0];
                                                    vd2Var.x4 = 1;
                                                }
                                            } else {
                                                jc6 jc6Var = vd2Var.t4;
                                                if (jc6Var == null || jc6Var.i != characterStyle2) {
                                                    fc6Var.l(jc6Var, true);
                                                    float[] fArr = vd2.Kd;
                                                    jc6 jc6Var2 = new jc6(characterStyleArr3[0], vd2Var.fc, f7, r, 0);
                                                    vd2Var.t4 = jc6Var2;
                                                    jc6Var2.d(nwb.w0(vd2Var.S5.P3() ? nwb.Dc : nwb.Ce, vd2Var.fc));
                                                    if (ma7Var.J && (dj9Var = vd2Var.p8) != null) {
                                                        vd2Var.t4.d(nwb.r1(nwb.I.o() ? 0.13f : 0.1f, dj9Var.h()));
                                                    }
                                                    vd2Var.y0 = i2;
                                                    vd2Var.x0 = -1;
                                                    vd2Var.x4 = 1;
                                                    try {
                                                        yb6 b = vd2Var.t4.b();
                                                        int[] Y1 = vd2.Y1(spannable, vd2Var.t4.i);
                                                        int i6 = Y1[0];
                                                        int i7 = ma7Var.n;
                                                        int i8 = i6 - i7;
                                                        Y1[0] = i8;
                                                        Y1[1] = Y1[1] - i7;
                                                        b.d(ma7Var.e, i8, 0.0f);
                                                        ma7Var.e.getSelectionPath(Y1[0], Y1[1], b);
                                                        if (Y1[1] >= ma7Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < vd2Var.s3.f.size()) {
                                                                ma7 ma7Var2 = (ma7) vd2Var.s3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = ma7Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, vgc.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        mf4.g(e, z4);
                                                                        fc6Var.a(vd2Var.t4, Integer.valueOf(z4 ? 1 : 0));
                                                                        vd2Var.sc = z4;
                                                                        vd2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = ma7Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                jc6 jc6Var3 = vd2Var.t4;
                                                                if (characterStyle3 != jc6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                yb6 b2 = jc6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(ma7Var2.e, i5, ma7Var2.r(vd2Var.s3.f, ce2Var) - ma7Var.r(vd2Var.s3.f, ce2Var));
                                                                    int i12 = (Y1[z3 ? 1 : 0] + ma7Var.n) - ma7Var2.n;
                                                                    ma7Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < ma7Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    mf4.g(e, z4);
                                                                    fc6Var.a(vd2Var.t4, Integer.valueOf(z4 ? 1 : 0));
                                                                    vd2Var.sc = z4;
                                                                    vd2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (Y1[i5] <= ma7Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                ma7 ma7Var3 = (ma7) vd2Var.s3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = ma7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, vgc.class);
                                                                } else {
                                                                    int i16 = ma7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                jc6 jc6Var4 = vd2Var.t4;
                                                                if (characterStyle4 != jc6Var4.i) {
                                                                    break;
                                                                }
                                                                yb6 b3 = jc6Var4.b();
                                                                i13 -= ma7Var3.w;
                                                                int i17 = Y1[0];
                                                                int i18 = ma7Var.n;
                                                                int i19 = ma7Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (Y1[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(ma7Var3.e, i20, i13);
                                                                ma7Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > ma7Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    fc6Var.a(vd2Var.t4, Integer.valueOf(z4 ? 1 : 0));
                                                    vd2Var.sc = z4;
                                                    vd2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            vd2Var.sc = z4;
                                            vd2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof bn) && (bnVar = vd2Var.s4) == characterStyle5) {
                                            if (vd2Var.hb.C1(bnVar)) {
                                                z = true;
                                                try {
                                                    vd2Var.f3(1);
                                                    vd2Var.s4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    mf4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            vd2Var.f3(1);
                                            vd2Var.s4 = null;
                                        } else {
                                            jc6 jc6Var5 = vd2Var.t4;
                                            if (jc6Var5 != null && characterStyle5 == (characterStyle = jc6Var5.i)) {
                                                vd2Var.hb.L(vd2Var, characterStyle, false);
                                                vd2Var.f3(1);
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
                vd2Var.f3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                vd2Var.u4 = null;
                vd2Var.c3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        vd2 vd2Var = this.a;
        pa7 pa7Var = vd2Var.S5;
        if (pa7Var != null) {
            TLRPC.MessageMedia n1 = pa7.n1(pa7Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (vd2Var.h7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), vd2Var.h7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = vd2Var.h7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = vd2Var.Y4;
                boolean z4 = (z3 || vd2Var.Z4 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || vd2Var.Z4 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = kh6.M0(2131746843, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = kh6.M0(2131746822, null);
                        b = 83;
                    } else if (!vd2Var.l6 && z6 && ((z3 && (!this.v || this.w)) || (vd2Var.Z4 && pollResults.total_voters != 0))) {
                        charSequence = kh6.a0(null, null, 2131746771, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = kh6.a0(null, null, 2131746771, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (pa7Var.M0) {
                    charSequence = bm.I2(kh6.M0(2131746777, null), false, -bm.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = bm.G2(kh6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        bq8 bq8Var = new bq8(vd2Var, vd2Var.fc);
                        this.k = bq8Var;
                        bq8Var.setCallback(vd2Var);
                        bq8Var.a.setCallback(vd2Var);
                        bq8Var.d.setCallback(vd2Var);
                    }
                    vd2Var.y2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    vd2Var.t2 = true;
                    vd2Var.x2 = b;
                    vd2Var.w0();
                }
                vd2Var.Z(z);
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
        vd2 vd2Var;
        boolean z;
        pd2 pd2Var;
        int i;
        xo8 xo8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        vd2 vd2Var2 = this.a;
        fc6 fc6Var = vd2Var2.w4;
        int[] iArr2 = vd2Var2.M2;
        int[] iArr3 = vd2Var2.K2;
        Drawable[] drawableArr = vd2Var2.I2;
        ArrayList arrayList = vd2Var2.S4;
        pa7 pa7Var = vd2Var2.S5;
        int i6 = 0;
        if (pa7Var.T == 0 && (((!vd2Var2.b5 && !vd2Var2.d5) || pa7Var.D4()) && !arrayList.isEmpty())) {
            pa7 pa7Var2 = vd2Var2.S5;
            if (pa7Var2.D == 17 && pa7Var2.q4()) {
                int x = (int) motionEvent.getX();
                int O1 = (int) vd2Var2.O1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((vd2Var2.k5 == -1 && !vd2Var2.s5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, O1);
                        return false;
                    }
                    if (vd2Var2.v5 != -1) {
                        vd2Var2.playSoundEffect(0);
                        if (vd2Var2.S5 != null && (pd2Var = vd2Var2.hb) != null && vd2Var2.v5 == 0) {
                            pd2Var.n2(vd2Var2);
                        }
                        vd2Var2.v5 = -1;
                        h();
                        return false;
                    }
                    if (vd2Var2.A5) {
                        vd2Var2.playSoundEffect(0);
                        vd2Var2.F0();
                        vd2Var2.A5 = false;
                        h();
                        return false;
                    }
                    if (vd2Var2.s5) {
                        vd2Var2.playSoundEffect(0);
                        vd2Var2.F0();
                        vd2Var2.s5 = false;
                        vd2Var2.v5 = -1;
                        h();
                        return false;
                    }
                    jc6 jc6Var = vd2Var2.t4;
                    if (jc6Var != null) {
                        CharacterStyle characterStyle = jc6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            vd2Var2.hb.L(vd2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(vd2Var2);
                        }
                        vd2Var2.f3(4);
                        return false;
                    }
                    if (vd2Var2.k5 == -1) {
                        return false;
                    }
                    vd2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        ud2 ud2Var = (ud2) arrayList.get(vd2Var2.k5);
                        ImageReceiver imageReceiver = ud2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = ud2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = ud2Var.s.unshuffled_index;
                        pd2 pd2Var2 = vd2Var2.hb;
                        if (pd2Var2 != null) {
                            pd2Var2.m(vd2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (vd2Var2.S5.r1) {
                        Toast.makeText(vd2Var2.getContext(), kh6.M0(vd2Var2.S5.D4() ? 2131748228 : 2131748226, null), 1).show();
                    } else {
                        ud2 ud2Var2 = (ud2) arrayList.get(vd2Var2.k5);
                        TLRPC.PollAnswer pollAnswer2 = ud2Var2.s;
                        if (vd2Var2.Y4 || vd2Var2.Z4) {
                            new ArrayList().add(pollAnswer2);
                            vd2Var2.hb.s0(vd2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                vd2Var = vd2Var2;
                                vd2Var2.hb.e1(vd2Var, arrayList2, ud2Var2.j, bm.M(50.0f) + ud2Var2.a, vd2Var2.jb + ud2Var2.b);
                            } else {
                                TLRPC.Poll poll = vd2Var2.l5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = vd2Var2.k5;
                                    vd2Var2.f5 = i8;
                                    vd2Var2.b5 = true;
                                    vd2Var2.j5 = 0.0f;
                                    vd2Var2.h5 = true;
                                    vd2Var2.g5 = 360.0f;
                                    vd2Var2.i5 = false;
                                    if (ud2Var2.t != null) {
                                        vd2Var2.N3(i8, true);
                                    } else {
                                        vd2Var2.c5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        vd2Var = vd2Var2;
                                        vd2Var2.hb.e1(vd2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = vd2Var2.S5.x1.contains(pollAnswer2);
                                    pa7 pa7Var3 = vd2Var2.S5;
                                    if (contains) {
                                        pa7Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        vd2Var2.h7[vd2Var2.k5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        pa7Var3.x1.add(pollAnswer2);
                                        vd2Var2.h7[vd2Var2.k5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            vd2Var2 = vd2Var;
                        }
                    }
                    vd2Var2.k5 = -1;
                    vd2Var2.invalidate();
                    return false;
                }
                vd2Var2.k5 = -1;
                vd2Var2.s5 = false;
                vd2Var2.v5 = -1;
                vd2Var2.A5 = false;
                vd2Var2.f3(4);
                int i9 = vd2Var2.y5;
                if (i9 != -1 && vd2Var2.z5 != -1 && Math.abs(x - i9) < bm.M(20.0f) && Math.abs(O1 - vd2Var2.z5) < bm.M(20.0f)) {
                    vd2Var2.A5 = true;
                    h();
                    vd2Var2.invalidate();
                    return true;
                }
                if (vd2Var2.t5 && (i4 = vd2Var2.q5) != -1 && x >= i4 && x <= bm.M(40.0f) + i4 && O1 >= (i5 = vd2Var2.r5) && O1 <= bm.M(40.0f) + i5) {
                    vd2Var2.s5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(vd2Var2.q5 - bm.M(8.0f), vd2Var2.r5 - bm.M(8.0f), bm.M(32.0f) + vd2Var2.q5, bm.M(32.0f) + vd2Var2.r5);
                        drawableArr[0].setHotspot(x, O1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    vd2Var2.invalidate();
                    return true;
                }
                if (vd2Var2.S5.M0) {
                    h();
                    vd2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    ud2 ud2Var3 = (ud2) arrayList.get(i10);
                    int M = (ud2Var3.b + vd2Var2.jb) - bm.M(13.0f);
                    StaticLayout staticLayout = ud2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = ud2Var3.m;
                        if (f >= f2) {
                            float f3 = O1;
                            float f4 = ud2Var3.n;
                            if (f3 >= f4 && !vd2Var2.S5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = O1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= ud2Var3.p.getHeight()) {
                                    int lineForVertical = ud2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = ud2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = ud2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + ud2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) ud2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof tgc) || tgc.h) && !bm.D1())) {
                                            jc6 jc6Var2 = vd2Var2.t4;
                                            if (jc6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    mf4.g(e, z2);
                                                    i3 = ud2Var3.a;
                                                    if (x >= i3) {
                                                        if (O1 > bm.M(26.0f) + M + ud2Var3.c) {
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
                                                    mf4.g(e, z2);
                                                    i3 = ud2Var3.a;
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
                                            fc6Var.l(jc6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            iwb iwbVar = vd2Var2.fc;
                                            float[] fArr = vd2.Kd;
                                            jc6 jc6Var3 = new jc6(clickableSpan, iwbVar, f, f3, 0);
                                            vd2Var2.t4 = jc6Var3;
                                            jc6Var3.d(nwb.w0(vd2Var2.S5.P3() ? nwb.Dc : nwb.Ce, vd2Var2.fc));
                                            vd2Var2.x0 = i10;
                                            vd2Var2.x4 = 4;
                                            vd2Var2.u();
                                            try {
                                                yb6 b = vd2Var2.t4.b();
                                                int[] Y1 = vd2.Y1(spannable, vd2Var2.t4.i);
                                                b.d(ud2Var3.p, Y1[i], 0.0f);
                                                ud2Var3.p.getSelectionPath(Y1[i], Y1[1], b);
                                            } catch (Exception e4) {
                                                mf4.g(e4, true);
                                            }
                                            fc6Var.a(vd2Var2.t4, 4);
                                            try {
                                                vd2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                mf4.g(e, z2);
                                                i3 = ud2Var3.a;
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
                    i3 = ud2Var3.a;
                    if (x >= i3 && x <= (i3 + vd2Var2.d7) - bm.M(31.0f) && O1 >= M) {
                        if (O1 > bm.M(26.0f) + M + ud2Var3.c) {
                            vd2Var2.k5 = i10;
                            lp8 lp8Var = ud2Var3.x;
                            boolean z5 = (lp8Var == null || !lp8Var.h || x <= (ud2Var3.a + vd2Var2.d7) - bm.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                ud2Var3.w.setHotspot(x, O1);
                                ud2Var3.w.setState(iArr2);
                                vd2Var2.invalidate();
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
                if (!z4 && this.s && (xo8Var = this.l) != null) {
                    pg0 pg0Var = xo8Var.a;
                    if (xo8Var.getBounds().contains(x, O1)) {
                        pg0Var.setHotspot(x, O1);
                        pg0Var.setState(xo8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    vd2Var2.v5 = i2;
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
        np8 np8Var;
        np8 np8Var2;
        vd2 vd2Var = this.a;
        pa7 pa7Var = vd2Var.S5;
        if (pa7Var != null && pa7Var.D == 17 && !pa7Var.o4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int O1 = (int) vd2Var.O1(motionEvent);
            np8 np8Var3 = this.m;
            if (np8Var3 != null) {
                if (np8Var3.Y && np8Var3.a.f && np8Var3.L.e(x - np8Var3.M, O1 - np8Var3.N, action)) {
                    if (action == 0) {
                        vd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    vd2Var.f1 = true;
                    vd2Var.invalidate();
                    return true;
                }
                np8 np8Var4 = this.m;
                if ((np8Var4.Y || np8Var4.X) && np8Var4.k(x, O1, action)) {
                    vd2Var.f1 = true;
                    vd2Var.invalidate();
                    return true;
                }
            }
            if (vd2Var.S5.L0 && (np8Var2 = this.n) != null) {
                if (np8Var2.Y && np8Var2.a.f && np8Var2.L.e(x - np8Var2.M, O1 - np8Var2.N, action)) {
                    if (action == 0) {
                        vd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    vd2Var.f1 = true;
                    vd2Var.invalidate();
                    return true;
                }
                np8 np8Var5 = this.n;
                if ((np8Var5.Y || np8Var5.X) && np8Var5.k(x, O1, action)) {
                    vd2Var.f1 = true;
                    vd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                np8 np8Var6 = this.m;
                if (np8Var6 != null && np8Var6.T && np8Var6.getBounds().contains(x, O1)) {
                    this.G = (byte) -2;
                    vd2Var.invalidate();
                    return true;
                }
                if (vd2Var.S5.L0 && (np8Var = this.n) != null && np8Var.T && np8Var.getBounds().contains(x, O1)) {
                    this.G = (byte) -3;
                    vd2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                vd2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    np8 np8Var7 = this.m;
                    ImageReceiver imageReceiver = np8Var7.b;
                    TLRPC.MessageMedia messageMedia = np8Var7.U;
                    pd2 pd2Var = vd2Var.hb;
                    if (pd2Var != null) {
                        pd2Var.m(vd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    np8 np8Var8 = this.n;
                    ImageReceiver imageReceiver2 = np8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = np8Var8.U;
                    pd2 pd2Var2 = vd2Var.hb;
                    if (pd2Var2 != null) {
                        pd2Var2.m(vd2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                vd2Var.invalidate();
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
        vd2 vd2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = vd2Var.h7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = vd2Var.h7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new td0(vd2Var.c6, vd2Var, bm.M(16.0f), bm.M(7.0f), bm.O(1.0f));
                return;
            }
            return;
        }
        vd2Var.h7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = vd2Var.h7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, vd2Var.fc, vd2Var);
            vd2Var.h7[i3].k(false);
            vd2Var.h7[i3].j(true);
            vd2Var.h7[i3].d(9);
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
        int Z1;
        int Z12;
        int Z13;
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
        vd2 vd2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f4;
        ce2 ce2Var;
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
        n97 n97Var;
        bq8 bq8Var;
        ho hoVar;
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
        lp8 lp8Var;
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
        vd2 vd2Var2 = this.a;
        ArrayList arrayList3 = vd2Var2.S4;
        int[] iArr2 = vd2Var2.K2;
        Drawable[] drawableArr2 = vd2Var2.I2;
        RectF rectF3 = vd2Var2.e4;
        ce2 ce2Var2 = vd2Var2.xb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (vd2Var2.S5.P3()) {
            Z1 = vd2Var2.Z1(nwb.Wc);
            Z12 = vd2Var2.Z1(vd2Var2.y2() ? nwb.ec : nwb.jc);
            Z13 = vd2Var2.Z1(nwb.Yc);
        } else {
            Z1 = vd2Var2.Z1(nwb.Vc);
            Z12 = vd2Var2.Z1(vd2Var2.y2() ? nwb.fe : nwb.ee);
            Z13 = vd2Var2.Z1(nwb.Xc);
        }
        nwb.O2.setColor(Z1);
        TextPaint textPaint = nwb.P2;
        textPaint.linkColor = Z13;
        textPaint.setColor(Z1);
        nwb.M2.setColor(Z1);
        nwb.T2.setColor(Z12);
        nwb.F2.setColor(Z12);
        nwb.I2.setColor(Z12);
        canvas4.save();
        int i37 = vd2Var2.S5.L0 ? this.g : 0;
        if (ce2Var2.i3) {
            float f18 = i37;
            f = bm.U1(ce2Var2.h3 ? this.g : 0.0f, f18, ce2Var2.L1);
            float f19 = f - f18;
            canvas4.translate(0.0f, f19);
            f2 = f19;
        } else {
            f = i37;
            f2 = 0.0f;
        }
        float f20 = f2;
        if (ce2Var2.G2) {
            int i38 = vd2Var2.jb;
            i = Z1;
            i2 = Z12;
            f3 = 0.0f;
            canvas4.translate(0.0f, bm.X1(ce2Var2.L1, ce2Var2.H2, i38) + (-i38));
        } else {
            i = Z1;
            i2 = Z12;
            if (ce2Var2.u2) {
                float f21 = vd2Var2.jb;
                float f22 = ce2Var2.L1;
                float A = bh4.A(1.0f, f22, ce2Var2.v2, f21 * f22);
                if (vd2Var2.S5.o5()) {
                    A -= vd2Var2.jb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, A);
            } else {
                f3 = 0.0f;
            }
        }
        if (ce2Var2.x0) {
            canvas4.translate(f3, ce2Var2.k0);
        }
        if (vd2Var2.S5.P3()) {
            M = bm.M(11.0f) + (vd2Var2.f7 - vd2Var2.d7);
        } else {
            M = vd2Var2.a7 ? bm.M(91.0f) : vd2Var2.Z2() ? bm.M(68.0f) : bm.M(20.0f);
        }
        boolean z = ce2Var2.x0;
        if (z) {
            M += ce2Var2.h0;
        }
        float f23 = M;
        float f24 = vd2Var2.d7;
        if (z) {
            f24 += ce2Var2.i0 - ce2Var2.h0;
        }
        float f25 = f24;
        int M3 = (int) (f23 - bm.M(9.0f));
        float f26 = f23 + f25;
        int M4 = (int) (f26 - bm.M(22.0f));
        if (f > bm.M(8.0f)) {
            if (vd2Var2.p8 == null) {
                vd2Var2.p8 = new dj9(vd2Var2);
            }
            RectF rectF4 = bm.P;
            rectF4.set(0.0f, bm.M(5.0f), f25 - bm.M(33.0f), f - bm.M(3.0f));
            rectF4.offset(f23 + bm.M(1.0f), ((((bm.M(10.0f) + vd2Var2.jb) + this.q) + vd2Var2.w3) + i37) - f);
            vd2Var2.p8.a(vd2Var2.S5, vd2Var2.ya, vd2Var2.za, vd2Var2.fc, 3);
            int i39 = Z13;
            i5 = i37;
            int i40 = i2;
            iArr = iArr2;
            drawableArr = drawableArr2;
            i4 = M4;
            j = j4;
            int i41 = i;
            vd2Var2.p8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
            canvas4 = canvas;
            vd2Var2.p8.f(canvas4, rectF4, 1.0f);
            if (vd2Var2.s3 != null) {
                int color = nwb.a3.getColor();
                nwb.a3.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                np8 np8Var = this.n;
                if (np8Var != null && np8Var.T) {
                    int M5 = bm.M(10.0f) + ((int) rectF4.left);
                    int M6 = (((int) (rectF4.top + (this.g - bm.M(8.0f)))) - this.f) - bm.M(8.0f);
                    this.n.setBounds(M5, M6, this.e + M5, this.f + M6);
                    this.n.b(vd2Var2.S5.O3());
                    np8 np8Var2 = this.n;
                    vd2Var2.Z1(vd2Var2.S5.O3() ? nwb.Ec : nwb.Ze);
                    dtb dtbVar = np8Var2.r;
                    if (dtbVar != null) {
                        dtbVar.m(i41);
                    }
                    dtb dtbVar2 = np8Var2.s;
                    if (dtbVar2 != null) {
                        dtbVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = nwb.Y2.getColor();
                    nwb.Y2.setColor(vd2Var2.p8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + bm.M(10.0f), rectF4.top + bm.M(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    nwb.Y2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != vd2Var2.p8.h()) {
                            this.i = vd2Var2.p8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        vd2Var2.y5 = ((int) rectF4.right) - bm.M(16.33f);
                        vd2Var2.z5 = bm.M(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, vd2Var2.y5, vd2Var2.z5);
                        int A2 = nq1.A(2, vd2Var2.y5, this.h);
                        int z2 = nq1.z(2, vd2Var2.z5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(A2, z2, drawable.getIntrinsicWidth() + A2, this.h.getIntrinsicHeight() + z2);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                nwb.b3.setColor(nwb.a3.getColor());
                nwb.b3.linkColor = i39;
                float M7 = rectF4.left + bm.M(10.0f);
                vd2Var2.w5 = M7;
                float M8 = rectF4.top + bm.M(25.0f);
                vd2Var2.x5 = M8;
                na7 na7Var = vd2Var2.s3;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                ce2Var = ce2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                vd2Var2.e1(M7, M8, canvas, na7Var.f, na7Var.e, true, 1.0f, true, false, false, true);
                float M9 = rectF4.left + bm.M(10.0f);
                float M10 = rectF4.top + bm.M(25.0f);
                na7 na7Var2 = vd2Var2.s3;
                vd2Var2.H0(M9, M10, canvas, na7Var2.f, vd2Var2.Ta, true, 1.0f, na7Var2.e, true);
                vd2Var = vd2Var2;
                canvas4 = canvas;
                canvas4.restore();
                nwb.a3.setColor(color);
            } else {
                f4 = 1.0f;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                ce2Var = ce2Var2;
                i = i41;
                arrayList = arrayList3;
                vd2Var = vd2Var2;
            }
        } else {
            i3 = M3;
            i4 = M4;
            j = j4;
            i5 = i37;
            vd2Var = vd2Var2;
            drawableArr = drawableArr2;
            rectF = rectF3;
            i6 = i2;
            f4 = 1.0f;
            ce2Var = ce2Var2;
            arrayList = arrayList3;
            iArr = iArr2;
        }
        if (vd2Var.n2 != null) {
            canvas4.save();
            canvas4.translate(f23 + vd2Var.getExtraTextX(), bm.M(15.0f) + vd2Var.jb + this.q + vd2Var.w3 + i5);
            int alpha = nwb.O2.getAlpha();
            if (ce2Var.l3 != null) {
                nwb.O2.setAlpha((int) (ce2Var.L1 * alpha));
            }
            vd2Var.n2.draw(canvas4);
            StaticLayout staticLayout2 = vd2Var.n2;
            bn.drawAnimatedEmojis(canvas4, staticLayout2, vd2Var.Sa, 0.0f, null, 0.0f, 0.0f, 0.0f, ce2Var.l3 != null ? ce2Var.L1 : f4, vd2Var.K1(1, staticLayout2.getPaint().getColor()));
            if (ce2Var.l3 != null) {
                nwb.O2.setAlpha(alpha);
            }
            int height = vd2Var.n2.getHeight();
            if (ce2Var.l3 != null) {
                nwb.O2.setAlpha((int) ((f4 - ce2Var.L1) * alpha));
                ce2Var.l3.draw(canvas4);
                nwb.O2.setAlpha(alpha);
                StaticLayout staticLayout3 = ce2Var.l3;
                bn.drawAnimatedEmojis(canvas4, staticLayout3, ce2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - ce2Var.L1, vd2Var.K1(1, staticLayout3.getPaint().getColor()));
                i7 = bm.X1(ce2Var.L1, ce2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        np8 np8Var3 = this.m;
        if (np8Var3 == null || !np8Var3.T) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int M11 = (bm.M(vd2Var.jb > 0 ? 11.0f : 5.0f) + vd2Var.jb) - ((int) f20);
            f5 = f23;
            int M12 = bm.M(2.0f) + (((int) f5) - bm.M(9.0f));
            this.m.setBounds(M12, M11, this.o + M12, this.p + M11);
            this.m.b(vd2Var.S5.O3());
            np8 np8Var4 = this.m;
            vd2Var.Z1(vd2Var.S5.O3() ? nwb.Ec : nwb.Ze);
            dtb dtbVar3 = np8Var4.r;
            i9 = i;
            if (dtbVar3 != null) {
                dtbVar3.m(i9);
            }
            dtb dtbVar4 = np8Var4.s;
            i8 = i6;
            if (dtbVar4 != null) {
                dtbVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int M13 = bm.M(20.0f) + i7 + vd2Var.jb + this.q + vd2Var.w3 + i5;
        if (vd2Var.g3 != null) {
            canvas4.save();
            canvas4.translate(vd2Var.i3 + f5 + vd2Var.getExtraTextX(), M13);
            vd2Var.g3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia o1 = pa7.o1(vd2Var.S5.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) o1;
                if (!tL_messageMediaPoll.poll.quiz || (!(vd2Var.Y4 || vd2Var.Z4 || vd2Var.a5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    vd2Var.q5 = -1;
                } else {
                    Drawable a2 = vd2Var.a2(vd2Var.S5.P3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (vd2Var.b5) {
                        a2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        a2.setAlpha(dv7.d4);
                    }
                    vd2Var.q5 = (int) (((f26 - bm.M(23.0f)) - a2.getIntrinsicWidth()) - bm.M(8.0f));
                    vd2Var.r5 = M13 - bm.M(6.0f);
                    int x = nq1.x(2, vd2Var.q5, a2);
                    f7 = 0.3f;
                    int k = nq1.k(2, vd2Var.r5, a2);
                    i10 = 2;
                    if (vd2Var.t5) {
                        float f27 = vd2Var.u5;
                        if (f27 < f4) {
                            f6 = 2.0f;
                            f17 = so.a.getInterpolation(f27);
                            int intrinsicWidth = ((int) (a2.getIntrinsicWidth() * f17)) / 2;
                            int intrinsicHeight = ((int) (a2.getIntrinsicHeight() * f17)) / 2;
                            a2.setBounds(x - intrinsicWidth, k - intrinsicHeight, x + intrinsicWidth, k + intrinsicHeight);
                            a2.draw(canvas4);
                        }
                    }
                    f6 = 2.0f;
                    f17 = vd2Var.u5;
                    int intrinsicWidth2 = ((int) (a2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (a2.getIntrinsicHeight() * f17)) / 2;
                    a2.setBounds(x - intrinsicWidth2, k - intrinsicHeight2, x + intrinsicWidth2, k + intrinsicHeight2);
                    a2.draw(canvas4);
                }
            } else {
                f6 = 2.0f;
                f7 = 0.3f;
                i10 = 2;
                vd2Var.q5 = -1;
            }
            if (this.I == null || vd2Var.l6) {
                r12 = 0;
            } else {
                r12 = 0;
                int ceil = (int) Math.ceil(vd2Var.g3.getLineLeft(0));
                int i42 = vd2Var.i3;
                if (i42 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(vd2Var.g3.getLineWidth(0))) + f5 + bm.M(7.0f) + vd2Var.getExtraTextX();
                } else {
                    if (i42 != 0) {
                        M2 = (i42 + f5) - bm.M(23.0f);
                        extraTextX = vd2Var.getExtraTextX();
                    } else {
                        M2 = (ceil + f5) - bm.M(23.0f);
                        extraTextX = vd2Var.getExtraTextX();
                    }
                    f16 = M2 - extraTextX;
                }
                if (vd2Var.e5 && this.C) {
                    td0 td0Var = this.I;
                    boolean z3 = vd2Var.d5;
                    float f28 = this.r;
                    if (z3) {
                        f28 = (f4 - f28) / f7;
                    }
                    td0Var.setAlpha((int) (r2f.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(dv7.d4);
                }
                this.I.setBounds((int) f16, M13 - bm.M(1.0f), (int) (this.I.c.d.f.a + f16), bm.M(16.0f) + (M13 - bm.M(1.0f)));
                td0 td0Var2 = this.I;
                Paint paint = vd2Var.N6.c;
                td0Var2.c(canvas4);
            }
        } else {
            f6 = 2.0f;
            r12 = 0;
            f7 = 0.3f;
            i10 = 2;
        }
        if (((vd2Var.Z4 || vd2Var.Y4 || vd2Var.a5) && !vd2Var.b5) || (poll2 = vd2Var.l5) == null || !poll2.quiz || poll2.close_period == 0 || !vd2Var.l6) {
            i11 = i9;
            i12 = i8;
            f8 = 13.0f;
            i13 = -1;
            j2 = j;
        } else {
            i12 = i8;
            long max = Math.max(0L, (vd2Var.l5.close_date * 1000) - ConnectionsManager.getInstance(vd2Var.c6).getCurrentTimeMillis());
            i11 = i9;
            if (this.z != null) {
                f15 = 1000.0f;
            } else {
                f15 = 1000.0f;
            }
            this.z = bm.i0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(nwb.T2.measureText(r6));
            this.y = max;
            if (max <= 0 && !vd2Var.Z4) {
                if (vd2Var.S5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    vd2Var.S5.w0 = 0L;
                }
                vd2Var.hb.e2();
            }
            int M14 = (vd2Var.N6.getBounds().right - this.A) - bm.M(vd2Var.S5.P3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                nwb.T2.setColor(vd2Var.Z1(vd2Var.S5.P3() ? nwb.ha : nwb.ga));
            }
            if (this.B) {
                nwb.T2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, M14, bm.M(11.0f) + M13, nwb.T2);
            nwb.Z1.setColor(nwb.T2.getColor());
            int w = op9.w(13.0f, this.A, M14);
            int M15 = bm.M(5.1f);
            int M16 = bm.M(6.0f) + M13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(w - M15, M16 - M15, w + M15, M15 + M16);
                float min = (max / (Math.min(60, vd2Var.l5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, nwb.Z1);
                vd2Var.o5.a(min, vd2Var.b5 ? 1.0f - this.r : 1.0f, canvas, nwb.Z1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(w, M16, M15, nwb.Z1);
            }
            if (max > 60000 || this.H != 0.0f) {
                nwb.Z1.setAlpha((int) (this.H * 255.0f));
                float f30 = w;
                canvas4.drawLine(f30 - (bm.M(2.1f) * this.H), M16 - bm.M(7.5f), (bm.M(2.1f) * this.H) + f30, M16 - bm.M(7.5f), nwb.Z1);
                float f31 = M16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (bm.M(3.0f) * this.H), f30, f31, nwb.Z1);
                if (max <= 60000) {
                    j2 = j;
                    float f32 = this.H - (j2 / 180.0f);
                    this.H = f32;
                    if (f32 < 0.0f) {
                        this.H = 0.0f;
                    }
                    vd2Var.invalidate();
                }
            }
            j2 = j;
            vd2Var.invalidate();
        }
        if (drawableArr[r12] != null && ((i36 = iArr[r12]) == 1 || i36 == 3)) {
            if (i36 == 3) {
                canvas4.save();
                float f33 = vd2Var.u5;
                canvas4.scale(f33, f33, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
                canvas4.restore();
            }
        }
        boolean D4 = vd2Var.S5.D4();
        TLRPC.Poll poll3 = vd2Var.l5;
        boolean z4 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z5 = (D4 && vd2Var.S5.q()) ? true : r12;
        boolean z6 = (vd2Var.Y4 && !this.w && this.v) ? true : r12;
        if (!this.C || z6) {
            f9 = 255.0f;
        } else {
            boolean z7 = vd2Var.d5;
            float f34 = this.r;
            if (z7) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i43 = (int) f9;
        int max2 = Math.max(vd2Var.U4, (int) r12);
        while (true) {
            int i44 = vd2Var.V4;
            if (i44 == i13) {
                i44 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i44, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            ud2 ud2Var = (ud2) arrayList4.get(max2);
            ud2Var.a = (int) f5;
            int i45 = ud2Var.b;
            int i46 = ud2Var.c;
            if (ud2Var.A != null) {
                i45 = bm.X1(ce2Var.L1, ud2Var.C, i45);
                i46 = bm.X1(ce2Var.L1, ud2Var.D, i46);
            }
            int i47 = i46;
            TLRPC.TodoItem todoItem = ud2Var.t;
            if ((todoItem == null || todoItem.id != vd2Var.e6) && (((bArr = vd2Var.g6) == null || Arrays.equals(ud2Var.s.option, bArr)) && ((pollAnswer = ud2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, vd2Var.f6)))) {
                canvas4.save();
                int i48 = i12;
                int r1 = nwb.r1(0.12f, i48);
                if (ud2Var.v != r1) {
                    pg0 pg0Var = ud2Var.w;
                    ud2Var.v = r1;
                    i18 = i43;
                    nwb.H1(pg0Var, r1, false);
                } else {
                    i18 = i43;
                }
                long j5 = j2;
                ud2Var.w.setBounds((int) (f5 - bm.M(8.0f)), (vd2Var.jb + i45) - bm.M(f8), (int) (f26 - bm.M(23.0f)), bm.M(f8) + vd2Var.jb + i45 + i47);
                ud2Var.w.draw(canvas4);
                canvas4.restore();
                lp8 lp8Var2 = ud2Var.x;
                if (lp8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    lp8Var2.setBounds(i19, (vd2Var.jb + i45) - bm.M(f8), i21, bm.M(f8) + vd2Var.jb + i45 + i47);
                    i20 = i11;
                    ud2Var.x.k(i20);
                    lp8 lp8Var3 = ud2Var.x;
                    Paint paint2 = vd2Var.N6.c;
                    lp8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                ud2Var.m = bm.M(z5 ? 48.0f : 35.0f) + f5;
                ud2Var.n = vd2Var.jb + i45;
                canvas4.translate(bm.M(z5 ? 48.0f : 35.0f) + f5, i45 + vd2Var.jb);
                if (ce2Var.x0) {
                    canvas4.translate(0.0f, ce2Var.k0);
                }
                int alpha2 = nwb.P2.getAlpha();
                if (ud2Var.A != null) {
                    i22 = alpha2;
                    nwb.P2.setAlpha((int) (alpha2 * ce2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (D4 && z5 && ud2Var.q != null && (checkBoxBase2 = vd2Var.h7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-bm.M(7.66f)) * progress);
                    ud2Var.n = ((-bm.M(7.66f)) * progress) + ud2Var.n;
                }
                if (max2 == vd2Var.x0 && vd2Var.w4.h(canvas4, 4)) {
                    vd2Var.invalidate();
                }
                if (ud2Var.o && (lp8Var = ud2Var.x) != null) {
                    canvas4.translate(-lp8Var.d(bm.M(7.0f)), 0.0f);
                }
                ud2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = ud2Var.p;
                xm xmVar = ud2Var.r;
                if (ud2Var.A != null) {
                    int i49 = i20;
                    f12 = ce2Var.L1;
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
                bn.drawAnimatedEmojis(canvas, staticLayout4, xmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, vd2Var.K1(1, staticLayout4.getPaint().getColor()));
                if (ud2Var.A != null) {
                    nwb.P2.setAlpha((int) ((1.0f - ce2Var.L1) * i50));
                    ud2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = ud2Var.A;
                    bn.drawAnimatedEmojis(canvas, staticLayout5, ud2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - ce2Var.L1, vd2Var.K1(1, staticLayout5.getPaint().getColor()));
                    nwb.P2.setAlpha(i50);
                }
                canvas.restore();
                if (D4 && z5 && ud2Var.q != null && (checkBoxBase = vd2Var.h7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        dtb dtbVar5 = ud2Var.q;
                        dtbVar5.p = f25 - bm.M(8.0f);
                        dtbVar5.c(0.0f, (ud2Var.q.h() / f6) + (ud2Var.p.getHeight() - bm.M(6.0f)), progress2, i48, canvas);
                        i29 = i48;
                        canvas2 = canvas;
                        nwb.P2.setAlpha(i50);
                        if (!D4 || ((!vd2Var.Y4 || (!this.w && this.v)) && !vd2Var.Z4 && !vd2Var.a5 && ((!this.x || (this.v && !this.w)) && (!this.C || z6)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = vd2Var.l5;
                            if (poll4 == null || !poll4.quiz) {
                                nwb.S1.setColor(vd2Var.Z1(vd2Var.S5.P3() ? nwb.qc : nwb.oe));
                            } else {
                                boolean z8 = ud2Var.l;
                                pa7 pa7Var = vd2Var.S5;
                                int i51 = z8 ? pa7Var.P3() ? nwb.fa : nwb.ea : pa7Var.P3() ? nwb.ha : nwb.ga;
                                if (!vd2Var.N6.l() || nwb.f1(i51)) {
                                    nwb.S1.setColor(vd2Var.Z1(i51));
                                } else {
                                    nwb.S1.setColor(vd2Var.Z1(vd2Var.S5.P3() ? nwb.qc : nwb.oe));
                                }
                            }
                            if (this.C && !z6) {
                                float f35 = i28;
                                nwb.M2.setAlpha((int) ((nwb.M2.getAlpha() / 255.0f) * f35));
                                nwb.S1.setAlpha((int) (f35 * (nwb.S1.getAlpha() / 255.0f)));
                            }
                            boolean z9 = ud2Var.i || ud2Var.k || ((poll = vd2Var.l5) != null && poll.quiz && ud2Var.l && (vd2Var.Y4 || vd2Var.Z4 || vd2Var.a5 || (this.x && (!this.v || this.w))));
                            int i52 = ud2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(r2f.b((int) Math.ceil(((ud2Var.d - i52) * this.r) + i52), 0, 100)));
                            float ceil2 = (-bm.M(6.5f)) - ((int) Math.ceil(nwb.M2.measureText(format)));
                            float M17 = bm.M(14.0f);
                            if (!z9 || (staticLayout = ud2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = vd2Var.W4;
                                    canvas2.drawText(format, ceil2, M17 + f14, nwb.M2);
                                    int M18 = vd2Var.d7 - bm.M(76.0f);
                                    float f36 = ud2Var.h;
                                    float f37 = ((ud2Var.g - f36) * this.r) + f36;
                                    if (z6) {
                                        int color3 = nwb.S1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float M19 = M18 - (this.u ? bm.M(37.33f) : 0);
                                        i35 = i25;
                                        nwb.S1.setColor(vo2.o(i35, (alpha3 << 4) / dv7.d4));
                                        float f38 = f37 * M19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - bm.M(f6), 0.0f), bm.M(6.0f) + i47, M19, bm.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, bm.M(f6), bm.M(f6), nwb.S1);
                                        nwb.S1.setColor(color3);
                                        rectF2.set(0.0f, bm.M(6.0f) + i47, f38, bm.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, bm.M(f6), bm.M(f6), nwb.S1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z9) {
                                        i25 = i35;
                                    } else {
                                        float M20 = rectF2.left - bm.M(15.5f);
                                        float centerY = rectF2.centerY() + vd2Var.W4;
                                        float M21 = bm.M(7.0f);
                                        float M22 = bm.M(z4 ? 4.5f : 7.0f);
                                        float f39 = M20 - M21;
                                        float f40 = centerY - M21;
                                        float f41 = M20 + M21;
                                        float f42 = centerY + M21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = vd2Var.l5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || ud2Var.l) ? nwb.K4[vd2Var.S5.P3() ? 1 : 0] : nwb.L4[vd2Var.S5.P3() ? 1 : 0];
                                        rg0.s(drawable2, M20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (vd2Var.sd == null) {
                                            Paint paint3 = new Paint(1);
                                            vd2Var.sd = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        vd2Var.sd.setColor(nwb.S1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, M22, M22, vd2Var.sd);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, M17 + f14, nwb.M2);
                            int M182 = vd2Var.d7 - bm.M(76.0f);
                            float f362 = ud2Var.h;
                            float f372 = ((ud2Var.g - f362) * this.r) + f362;
                            if (z6) {
                            }
                            if (z9) {
                            }
                        }
                        if (!D4 || (!(vd2Var.Y4 || vd2Var.Z4 || vd2Var.a5 || (this.x && (!this.v || this.w))) || z6 || this.C)) {
                            if (vd2Var.y2()) {
                                nwb.a2.setColor(vd2Var.Z1(vd2Var.S5.P3() ? nwb.rc : nwb.pe));
                            } else {
                                nwb.a2.setColor(vd2Var.Z1(vd2Var.S5.P3() ? nwb.sc : nwb.qe));
                            }
                            if (this.C && !z6) {
                                nwb.a2.setAlpha((int) ((255 - i28) * (nwb.a2.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-bm.M(f6), bm.M(f8) + i47, f25 - bm.M(z5 ? 71.0f : 58.0f), bm.M(f8) + i47, nwb.a2);
                            if (D4) {
                                if (vd2Var.b5) {
                                    i31 = i24;
                                    if (i31 != vd2Var.f5 || z6) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (vd2Var.S5.P3()) {
                                                nwb.X1.setColor(vd2Var.Z1(vd2Var.y2() ? nwb.Lb : nwb.Kb));
                                            } else {
                                                nwb.X1.setColor(vd2Var.Z1(vd2Var.y2() ? nwb.sd : nwb.rd));
                                            }
                                            if (this.C && !z6) {
                                                nwb.X1.setAlpha((int) ((255 - i28) * (nwb.X1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -bm.M(z5 ? 35.0f : 22.0f);
                                            float M23 = bm.M(9.0f);
                                            float M24 = bm.M(z4 ? 8.0f : 8.5f);
                                            if (z4) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - M24, M23 - M24, f43 + M24, M24 + M23, bm.M(4.0f), bm.M(4.0f), nwb.X1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, M23, M24, nwb.X1);
                                                if (!z6) {
                                                }
                                            }
                                            int M25 = bm.M(z4 ? 8.0f : 8.5f);
                                            i32 = nwb.k7;
                                            if (vd2Var.S5.P3() && vd2Var.Z1(i32) == -1) {
                                                i32 = nwb.rb;
                                            }
                                            vd2Var.h7[i24].h(-1, vd2Var.S5.P3() ? nwb.qc : nwb.oe, i32);
                                            i33 = M25 / 2;
                                            vd2Var.h7[i24].e((-bm.M(z5 ? 35.0f : 22.0f)) - i33, bm.M(9.0f) - i33, M25, M25);
                                            vd2Var.h7[i24].i(z4 ? bm.M(5.0f) : 0.0f);
                                            vd2Var.h7[i24].l(z4 ? 19.0f : 20.0f);
                                            vd2Var.h7[i24].a(canvas3);
                                            if (ud2Var.t != null && ud2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = vd2Var.h7[i24].getProgress();
                                                float U1 = bm.U1(0.5f, 1.0f, progress3);
                                                ud2Var.z.i0(bm.M(8.0f) + ((-bm.M(!z5 ? 35.0f : 22.0f)) - i33), bm.M(9.0f) - (bm.M(20.0f) / 2), bm.M(20.0f), bm.M(20.0f));
                                                ImageReceiver imageReceiver = ud2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), ud2Var.z.x(), dv7.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = ud2Var.z;
                                                canvas4.scale(U1, U1, imageReceiver2.L0, imageReceiver2.s());
                                                ud2Var.z.setAlpha(progress3);
                                                ud2Var.z.g(canvas4);
                                                canvas4.restore();
                                                canvas4.drawCircle(-bm.M(z5 ? 35.0f : 22.0f), bm.M(9.0f), bm.M(11.0f), this.J);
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
                                        nwb.X1.setColor(vd2Var.Z1(vd2Var.S5.P3() ? nwb.qc : nwb.oe));
                                        if (this.C && !z6) {
                                            nwb.X1.setAlpha((int) ((255 - i28) * (nwb.X1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-bm.M(z5 ? 35.0f : 22.0f)) - bm.M(8.5f), bm.M(9.0f) - bm.M(8.5f), bm.M(8.5f) + (-bm.M(23.0f)), bm.M(8.5f) + bm.M(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, vd2Var.g5, false, nwb.X1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z5) {
                                if (ud2Var.i) {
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
                                    this.K.setColor(vd2Var.Z1(vd2Var.S5.P3() ? nwb.qc : nwb.oe));
                                    canvas4.save();
                                    canvas4.translate(-bm.M(z5 ? 35.0f : 22.0f), bm.M(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    nwb.a2.setColor(vd2Var.Z1(vd2Var.S5.P3() ? nwb.qc : nwb.oe));
                                    canvas4.drawCircle(-bm.M(z5 ? 35.0f : 22.0f), bm.M(9.0f), bm.M(2.5f), nwb.a2);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (vd2Var.S5.P3()) {
                            }
                            if (this.C) {
                                nwb.X1.setAlpha((int) ((255 - i28) * (nwb.X1.getAlpha() / 255.0f)));
                            }
                            float f432 = -bm.M(z5 ? 35.0f : 22.0f);
                            float M232 = bm.M(9.0f);
                            float M242 = bm.M(z4 ? 8.0f : 8.5f);
                            if (z4) {
                            }
                            int M252 = bm.M(z4 ? 8.0f : 8.5f);
                            i32 = nwb.k7;
                            if (vd2Var.S5.P3()) {
                                i32 = nwb.rb;
                            }
                            vd2Var.h7[i24].h(-1, vd2Var.S5.P3() ? nwb.qc : nwb.oe, i32);
                            i33 = M252 / 2;
                            vd2Var.h7[i24].e((-bm.M(z5 ? 35.0f : 22.0f)) - i33, bm.M(9.0f) - i33, M252, M252);
                            vd2Var.h7[i24].i(z4 ? bm.M(5.0f) : 0.0f);
                            vd2Var.h7[i24].l(z4 ? 19.0f : 20.0f);
                            vd2Var.h7[i24].a(canvas3);
                            if (ud2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = vd2Var.h7[i24].getProgress();
                                float U12 = bm.U1(0.5f, 1.0f, progress32);
                                ud2Var.z.i0(bm.M(8.0f) + ((-bm.M(!z5 ? 35.0f : 22.0f)) - i33), bm.M(9.0f) - (bm.M(20.0f) / 2), bm.M(20.0f), bm.M(20.0f));
                                ImageReceiver imageReceiver3 = ud2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), ud2Var.z.x(), dv7.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = ud2Var.z;
                                canvas4.scale(U12, U12, imageReceiver22.L0, imageReceiver22.s());
                                ud2Var.z.setAlpha(progress32);
                                ud2Var.z.g(canvas4);
                                canvas4.restore();
                                canvas4.drawCircle(-bm.M(z5 ? 35.0f : 22.0f), bm.M(9.0f), bm.M(11.0f), this.J);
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
                nwb.P2.setAlpha(i50);
                if (D4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (D4) {
                }
                if (vd2Var.y2()) {
                }
                if (this.C) {
                    nwb.a2.setAlpha((int) ((255 - i28) * (nwb.a2.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-bm.M(f6), bm.M(f8) + i47, f25 - bm.M(z5 ? 71.0f : 58.0f), bm.M(f8) + i47, nwb.a2);
                if (D4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (vd2Var.S5.P3()) {
                }
                if (this.C) {
                }
                float f4322 = -bm.M(z5 ? 35.0f : 22.0f);
                float M2322 = bm.M(9.0f);
                float M2422 = bm.M(z4 ? 8.0f : 8.5f);
                if (z4) {
                }
                int M2522 = bm.M(z4 ? 8.0f : 8.5f);
                i32 = nwb.k7;
                if (vd2Var.S5.P3()) {
                }
                vd2Var.h7[i24].h(-1, vd2Var.S5.P3() ? nwb.qc : nwb.oe, i32);
                i33 = M2522 / 2;
                vd2Var.h7[i24].e((-bm.M(z5 ? 35.0f : 22.0f)) - i33, bm.M(9.0f) - i33, M2522, M2522);
                vd2Var.h7[i24].i(z4 ? bm.M(5.0f) : 0.0f);
                vd2Var.h7[i24].l(z4 ? 19.0f : 20.0f);
                vd2Var.h7[i24].a(canvas3);
                if (ud2Var.t != null) {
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
            ud2 ud2Var2 = (ud2) k10.g(1, arrayList5);
            int i57 = ud2Var2.b;
            int i58 = ud2Var2.c;
            if (ud2Var2.A != null) {
                i57 = bm.X1(ce2Var.L1, ud2Var2.C, i57);
                i58 = bm.X1(ce2Var.L1, ud2Var2.D, i58);
            }
            i14 = vd2Var.jb + i57 + i58;
        }
        if (this.s) {
            i15 = ce2Var.V2 ? bm.X1(ce2Var.L1, ce2Var.X2, vd2Var.P1) : vd2Var.P1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i56;
            i17 = i55;
        } else {
            int M26 = bm.M(f8) + i14;
            int M27 = bm.M(44.33f);
            xo8 xo8Var = this.l;
            TLRPC.Poll poll6 = vd2Var.l5;
            xo8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? nwb.I2 : nwb.F2).getColor());
            i16 = i56;
            i17 = i55;
            this.l.setBounds(i16, M26, i17, M27 + M26);
            this.l.draw(canvas4);
            if (vd2Var.hb != null) {
                canvas4.save();
                canvas4.translate(i16, M26);
                vd2Var.hb.j1(vd2Var);
                canvas4.restore();
            }
            if ((!vd2Var.Y4 && !vd2Var.Z4 && !vd2Var.a5) || z6 || this.C) {
                int color4 = nwb.a2.getColor();
                if (vd2Var.y2()) {
                    nwb.a2.setColor(vd2Var.Z1(vd2Var.S5.P3() ? nwb.sc : nwb.qe));
                } else {
                    nwb.a2.setColor(vd2Var.Z1(vd2Var.S5.P3() ? nwb.rc : nwb.pe));
                }
                if (this.C && !z6) {
                    nwb.a2.setAlpha((int) ((255 - i53) * (nwb.a2.getAlpha() / 255.0f)));
                }
                float f45 = M26 + i15;
                canvas4.drawLine((f44 + bm.M(35.0f)) - bm.M(f6), f45, ((f44 + bm.M(35.0f)) + f25) - bm.M(58.0f), f45, nwb.a2);
                nwb.a2.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        bq8 bq8Var2 = this.k;
        float b = bq8Var2 != null ? bq8Var2.b() : 0.0f;
        float f46 = (D4 || (hoVar = vd2Var.B3) == null || !hoVar.isVisible()) ? 0.0f : 1.0f;
        boolean z10 = vd2Var.t2;
        float f47 = z10 ? 1.0f : 0.0f;
        if (z10) {
            int M28 = bm.M((vd2Var.S5.P3() || vd2Var.E6 || vd2Var.J) ? f6 : 8.0f) + vd2Var.getCurrentBackgroundLeft();
            int M29 = bm.M(f8) + i14;
            if (vd2Var.S5.P3()) {
                nwb.M2.setColor(vd2Var.Z1(nwb.Ob));
            } else {
                nwb.M2.setColor(vd2Var.Z1(nwb.Bd));
            }
            f10 = b;
            vd2Var.L2.set(M28, M29, vd2Var.C2 + M28, bm.M(44.0f) + M29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i54) {
                drawable3.setBounds(M28 - bm.M(this.b ? 6.0f : 0.0f), M29, vd2Var.C2 + M28, bm.M(44.0f) + M29);
                drawableArr[0].draw(canvas4);
            }
            if (vd2Var.S5.T3() && (bq8Var = this.k) != null) {
                bq8Var.c(vd2Var.Z1(vd2Var.S5.P3() ? nwb.Ob : nwb.Bd));
                this.k.setBounds(i16, M29, i17, bm.M(44.0f) + M29);
                this.k.d((-bm.M(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (vd2Var.q2 != null) {
                canvas4.save();
                canvas4.translate(M28 + vd2Var.A2, bm.M(14.5f) + M29);
                vd2Var.q2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (vd2Var.A3 != null) {
                float M30 = ((1.0f - f46) * bm.M(6.0f)) + bm.M(25.0f) + i14;
                canvas4.save();
                if (ce2Var.x0) {
                    canvas4.translate(((vd2Var.getBackgroundDrawableRight() + ce2Var.i0) + (vd2Var.getBackgroundDrawableLeft() + ce2Var.h0)) / f6, M30);
                } else {
                    canvas4.translate((vd2Var.getBackgroundDrawableRight() + vd2Var.getBackgroundDrawableLeft()) / f6, M30);
                }
                vd2Var.A3.setBounds(-1, -1, 1, 1);
                ho hoVar2 = vd2Var.A3;
                TLRPC.Poll poll7 = vd2Var.l5;
                hoVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? nwb.I2 : nwb.F2).getColor());
                vd2Var.A3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (D4 || vd2Var.B3 == null) {
            f11 = 1.0f;
        } else {
            float M31 = (bm.M(3.0f) * f47) + bh4.A(1.0f, f46, bm.M(6.0f), bm.M(41.0f) + i14);
            canvas4.save();
            if (ce2Var.x0) {
                canvas4.translate(((vd2Var.getBackgroundDrawableRight() + ce2Var.i0) + (vd2Var.getBackgroundDrawableLeft() + ce2Var.h0)) / f6, M31);
            } else {
                canvas4.translate((i16 + i17) / f6, M31);
            }
            vd2Var.B3.setBounds(-1, -1, 1, 1);
            ho hoVar3 = vd2Var.B3;
            TLRPC.Poll poll8 = vd2Var.l5;
            hoVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? nwb.I2 : nwb.F2).getColor());
            f11 = 1.0f;
            mt3.b(canvas4, vd2Var.B3, 1.0f - f10);
            canvas4.restore();
        }
        j(j6);
        canvas4.restore();
        if (f10 >= f11) {
            vd2Var.Z(true);
        }
        t99 t99Var = vd2Var.q3;
        if (t99Var != null) {
            if ((t99Var.e || t99Var.f) && (n97Var = vd2Var.N6) != null) {
                canvas4.save();
                canvas4.clipPath(n97Var.n());
                Paint paint6 = vd2Var.q3.i;
                pa7 pa7Var2 = vd2Var.S5;
                int Z14 = vd2Var.Z1((pa7Var2 == null || !pa7Var2.P3() || vd2Var.S5.t1) ? nwb.Ld : nwb.Rb);
                nwb.j1();
                paint6.setColor(nwb.r1(0.2f, Z14));
                vd2Var.q3.c(canvas4, vd2Var.n0, vd2Var.t0, n97Var.getBounds(), vd2Var.Q1(true));
                canvas.restore();
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.S4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ud2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        xo8 xo8Var = this.l;
        if (xo8Var != null) {
            xo8Var.a.setState(StateSet.NOTHING);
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
    public final void i(pa7 pa7Var, boolean z) {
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
        cd9 cd9Var;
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
        ud2 ud2Var;
        Boolean bool;
        pg0 Y;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i8;
        cd9 cd9Var2;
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
        ud2 ud2Var2;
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
        kdc kdcVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        ho hoVar;
        int currentTime;
        int i17;
        TLRPC.Message message2;
        kdc kdcVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i18;
        boolean z17;
        int i19;
        pa7 pa7Var2 = pa7Var;
        vd2 vd2Var = this.a;
        cd9 cd9Var3 = vd2Var.N;
        ArrayList arrayList5 = vd2Var.S4;
        int i20 = vd2Var.c6;
        if (vd2Var.o5 == null) {
            vd2Var.o5 = new h1c();
        }
        vd2Var.a5 = false;
        vd2Var.A0(0);
        vd2Var.x9 = true;
        vd2Var.H9 = !vd2Var.w6;
        vd2Var.N1 = false;
        int min = Math.min(bm.M(500.0f), pa7Var2.m1());
        vd2Var.d7 = bm.M(31.0f) + min;
        TLRPC.MessageMedia o1 = pa7.o1(pa7Var2.k);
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
            vd2Var.Z4 = z21;
            z2 = z18;
            vd2Var.a5 = pa7Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = kh6.L0(2131750648);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? kh6.L0(z23 ? 2131746111 : 2131754233) : z23 ? kh6.L0(2131746254) : kh6.L0(2131754234);
            }
            L0 = L02;
            vd2Var.l5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            vd2Var.m5 = pollResults2.results;
            vd2Var.n5 = pollResults2.total_voters;
            CharSequence charSequence6 = pa7Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                pa7Var2.l0();
                this.d = pa7Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = vd2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = vd2Var.d7 - bm.M(38.0f);
                this.e = M2 - bm.M(18.0f);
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
                        this.n = new np8(i20, vd2Var, vd2Var.fc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i18 = i21;
                    }
                    z17 = z19;
                    i19 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(pa7Var2, tL_messageMediaPoll.results.solution_media, pa7Var, i19, jp8.c(-3, pa7Var2.k), !z);
                    np8 np8Var = this.n;
                    if (np8Var.T) {
                        this.f = np8Var.i(i19);
                    }
                    if (vd2Var.N0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(kh6.L0(2131746112), nwb.Y2, min - bm.M(30.0f), TextUtils.TruncateAt.END), nwb.Y2, min - bm.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                na7 na7Var = new na7(pa7Var2, this.d, nwb.a3, i19 - bm.M(11.0f));
                vd2Var.s3 = na7Var;
                int M3 = bm.M(37.0f) + na7Var.b();
                int i22 = this.f;
                this.g = M3 + (i22 > 0 ? i22 + bm.M(14.0f) : 0);
                z3 = false;
                vd2Var.Ta = bn.update(0, (View) vd2Var, false, vd2Var.Ta, (ArrayList<ma7>) vd2Var.s3.f);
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
            vd2Var.Z4 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) o1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = kh6.L0((!todoList.others_can_complete || pa7Var2.A0() == njc.h(i20).e()) ? 2131748203 : 2131748323);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (pa7Var2.L2 && (message2 = pa7Var2.k) != null && (kdcVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = kdcVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        vd2Var.Y4 = pa7Var2.V4();
        this.w = pa7Var2.F2();
        float f4 = f;
        this.x = o2e.a(oq8.a(pa7Var2), 7);
        if (vd2Var.Y4) {
            pa7Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = dy3.l(new SpannableStringBuilder(tL_textWithEntities.text), nwb.O2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable C5 = pa7.C5(l, arrayList6, nwb.O2.getFontMetricsInt(), true);
            pa7.a(C5, tL_textWithEntities.entities, vd2Var.S5.P3(), false, false);
            charSequence = C5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, nwb.O2, (bm.M(2.0f) + min) - (vd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        vd2Var.n2 = staticLayout;
        vd2Var.Sa = bn.update(0, (View) vd2Var, false, vd2Var.Sa, staticLayout);
        StaticLayout staticLayout2 = vd2Var.n2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i23 = 0; i23 < lineCount; i23++) {
                f2 = 0.0f;
                if (vd2Var.n2.getLineLeft(i23) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, nwb.T2, min, truncateAt), nwb.T2, (bm.M(2.0f) + min) - (vd2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        vd2Var.g3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = kh6.a0;
            if (!z8) {
                i17 = 0;
                if (z25) {
                    vd2Var.i3 = -((int) Math.ceil(vd2Var.g3.getLineLeft(0)));
                }
                vd2Var.i3 = i17;
            } else if (z25) {
                i17 = 0;
                vd2Var.i3 = i17;
            } else {
                vd2Var.i3 = (int) Math.ceil(r7 - vd2Var.g3.getLineWidth(0));
            }
        }
        int M4 = min - bm.M(pa7Var2.P3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (vd2Var.l6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? nwb.I2 : nwb.F2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) o1;
                ellipsize = (vd2Var.S5.P3() || vd2Var.S5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? kh6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(pa7.z0(tL_messageMediaToDo2))) : kh6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(pa7.z0(tL_messageMediaToDo2)), gi3.k(njc.t0, vd2Var.S5.a1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? kh6.L0(2131747799) : kh6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? kh6.L0(2131747800) : kh6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!vd2Var.Z4 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) o1;
                int i24 = tL_messageMediaPoll2.poll.close_date;
                if (i24 > 0 && (currentTime = i24 - ConnectionsManager.getInstance(i20).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    i03 i03Var = this.j;
                    if (i03Var == null) {
                        i03Var = new i03(new c61((byte) 3, this, z26));
                        this.j = i03Var;
                    }
                    z9 = z5;
                    i03Var.a(currentTime);
                    ho hoVar2 = vd2Var.B3;
                    if (hoVar2 == null) {
                        ho hoVar3 = new ho(false, true, true);
                        vd2Var.B3 = hoVar3;
                        hoVar3.setCallback(vd2Var);
                        hoVar2 = vd2Var.B3;
                        hoVar2.b = 17;
                        hoVar2.N = bm.q.x;
                    }
                    hoVar2.w(bm.M(11.0f));
                    vd2Var.B3.u(((z9 || z6) ? nwb.I2 : nwb.F2).getColor());
                    vd2Var.B3.t(kh6.M(currentTime, z26), !z, true);
                    hoVar = vd2Var.A3;
                    if (hoVar == null) {
                        ho hoVar4 = new ho(false, true, true);
                        vd2Var.A3 = hoVar4;
                        hoVar4.setCallback(vd2Var);
                        hoVar = vd2Var.A3;
                        hoVar.b = 17;
                        hoVar.N = bm.q.x;
                    }
                    hoVar.w(bm.M(13.0f));
                    vd2Var.A3.u(((!z9 || z6) ? nwb.I2 : nwb.F2).getColor());
                    vd2Var.A3.t(ellipsize, !z, true);
                    vd2Var.z3 = null;
                }
            }
            z9 = z5;
            i03 i03Var2 = this.j;
            if (i03Var2 != null) {
                i03Var2.b();
            }
            vd2Var.B3 = null;
            hoVar = vd2Var.A3;
            if (hoVar == null) {
            }
            hoVar.w(bm.M(13.0f));
            vd2Var.A3.u(((!z9 || z6) ? nwb.I2 : nwb.F2).getColor());
            vd2Var.A3.t(ellipsize, !z, true);
            vd2Var.z3 = null;
        }
        vd2Var.X2(pa7Var2);
        e(z24 ? 30 : xi7.s1(i20).n4.T.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) o1).results) == null) {
            td0 td0Var = this.I;
            if (td0Var != null) {
                td0Var.d(null, false);
            }
        } else {
            td0 td0Var2 = this.I;
            if (td0Var2 != null) {
                td0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && vd2Var.b5 && vd2Var.c5) {
            try {
                vd2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = vd2Var.N0 && (vd2Var.b5 || vd2Var.d5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = vd2Var.R4;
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
                ud2 ud2Var3 = (ud2) obj5;
                ud2Var3.b();
                vd2 vd2Var2 = ud2Var3.E;
                bn.release(vd2Var2, ud2Var3.r);
                ud2Var3.r = null;
                bn.release(vd2Var2, ud2Var3.B);
                ud2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = vd2Var.N0 && (vd2Var.Y4 || vd2Var.Z4 || vd2Var.a5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i26 = 0; i26 < size2; i26++) {
                    ud2 ud2Var4 = (ud2) arrayList2.get(i26);
                    int i27 = ud2Var4.f;
                    ud2Var4.d = (int) Math.ceil(((ud2Var4.d - i27) * this.r) + i27);
                    float f7 = ud2Var4.h;
                    ud2Var4.g = ((ud2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            vd2Var.b5 = false;
            vd2Var.f5 = -1;
            qfa B = qfa.B(i20);
            pa7 pa7Var3 = vd2Var.S5;
            bArr = pa7Var3 == null ? null : (byte[]) B.w.get("poll_" + pa7Var3.E1());
        }
        int i28 = pa7Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = vd2Var.n2;
        int height = i28 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i29 = 100;
        if (z2) {
            vd2Var.v1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) o1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    np8 np8Var2 = new np8(i20, vd2Var, vd2Var.fc, false);
                    this.m = np8Var2;
                    np8Var2.b.s0(vd2Var.S0);
                }
                int M5 = ((vd2Var.d7 - bm.M(13.0f)) - bm.M(2.0f)) - bm.M(2.0f);
                cd9Var = cd9Var3;
                i2 = min;
                arrayList3 = arrayList2;
                obj3 = bn.class;
                obj4 = ay3.class;
                this.m.o(pa7Var2, tL_messageMediaPoll3.attached_media, pa7Var, M5, jp8.c(-2, pa7Var2.k), !z);
                np8 np8Var3 = this.m;
                if (np8Var3.T) {
                    this.o = M5;
                    int i30 = np8Var3.i(M5);
                    this.p = i30;
                    int M6 = bm.M(4.0f) + bm.M(4.0f) + i30;
                    this.q = M6;
                    height += M6;
                }
                if (vd2Var.N0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                cd9Var = cd9Var3;
                i2 = min;
                obj3 = bn.class;
                obj4 = ay3.class;
            }
            p1c.b(tL_messageMediaPoll3.poll, njc.h(i20).e());
            TLRPC.Poll poll4 = tL_messageMediaPoll3.poll;
            ArrayList<TLRPC.PollAnswer> arrayList9 = poll4.shuffled_answers;
            if (arrayList9 == null) {
                arrayList9 = poll4.answers;
            }
            ArrayList<TLRPC.PollAnswer> arrayList10 = arrayList9;
            int size3 = poll4.answers.size();
            int i31 = 0;
            while (true) {
                if (i31 >= size3) {
                    break;
                }
                if (tL_messageMediaPoll3.poll.answers.get(i31).media != null) {
                    this.u = true;
                    break;
                }
                i31++;
            }
            int size4 = arrayList10.size();
            byte[] bArr3 = bArr;
            int i32 = 0;
            int i33 = 0;
            boolean z28 = false;
            int i34 = 0;
            while (i32 < size4) {
                TLRPC.PollAnswer pollAnswer2 = arrayList10.get(i32);
                int i35 = size4;
                pa7 pa7Var4 = vd2Var.S5;
                int i36 = i32;
                if (!pa7Var4.L2 || (message = pa7Var4.k) == null || (kdcVar = message.translatedPoll) == null) {
                    i9 = i33;
                } else {
                    ArrayList arrayList11 = kdcVar.b;
                    int size5 = arrayList11.size();
                    i9 = i33;
                    int i37 = 0;
                    while (i37 < size5) {
                        Object obj6 = arrayList11.get(i37);
                        i37++;
                        ArrayList arrayList12 = arrayList11;
                        TLRPC.PollAnswer pollAnswer3 = (TLRPC.PollAnswer) obj6;
                        int i38 = size5;
                        if (Arrays.equals(pollAnswer3.option, pollAnswer2.option)) {
                            pollAnswer = pollAnswer3;
                            z11 = true;
                            break;
                        } else {
                            size5 = i38;
                            arrayList11 = arrayList12;
                        }
                    }
                }
                pollAnswer = pollAnswer2;
                z11 = false;
                int i39 = i34;
                CharSequence n = dy3.n(new SpannableStringBuilder(pollAnswer.text.text), nwb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i39);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable D5 = pa7.D5(n, arrayList13, nwb.P2.getFontMetricsInt(), true, 1.2f, i39);
                    z12 = z11;
                    bArr2 = bArr3;
                    i10 = 0;
                    pa7.a(D5, pollAnswer.text.entities, vd2Var.S5.P3(), false, false);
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
                    i11 = ((bn[]) spannable.getSpans(i10, charSequence5.length(), obj3)).length + ((ay3[]) spannable.getSpans(i10, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    i11 = 0;
                }
                i34 = i39 + i11;
                if (arrayList != null) {
                    for (int i40 = 0; i40 < arrayList.size(); i40++) {
                        TLRPC.PollAnswer pollAnswer4 = ((ud2) arrayList.get(i40)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((ud2) arrayList.get(i40)).s.option, pollAnswer.option))) {
                            ud2Var2 = (ud2) arrayList.get(i40);
                            break;
                        }
                    }
                }
                ud2Var2 = null;
                ud2 ud2Var5 = new ud2(vd2Var);
                if (ud2Var2 != null) {
                    ud2Var5.v = ud2Var2.v;
                    ud2Var5.w = ud2Var2.w;
                    ud2Var5.x = ud2Var2.x;
                    ud2Var2.x = null;
                } else {
                    int Z1 = vd2Var.Z1(nwb.i6);
                    ud2Var5.v = Z1;
                    ud2Var5.w = nwb.Y(Z1, 0, 0);
                }
                if (ud2Var5.x == null) {
                    ud2Var5.x = new lp8(i20, vd2Var);
                }
                String c = jp8.c(pollAnswer.unshuffled_index, pa7Var2.k);
                lp8 lp8Var = ud2Var5.x;
                lp8Var.f = this.u;
                ud2 ud2Var6 = ud2Var2;
                TLRPC.PollAnswer pollAnswer5 = pollAnswer;
                byte[] bArr4 = bArr2;
                ArrayList arrayList14 = arrayList;
                ArrayList<TLRPC.PollAnswer> arrayList15 = arrayList10;
                int i41 = i9;
                Object obj7 = obj3;
                int i42 = height;
                int i43 = i20;
                boolean z29 = z12;
                Object obj8 = obj4;
                pa7Var2 = pa7Var;
                lp8Var.g(pa7Var2, pollAnswer.media, pa7Var, c, !z);
                if (vd2Var.N0) {
                    ud2Var5.a();
                }
                ud2Var5.w.setCallback(vd2Var);
                ud2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, nwb.P2, i2 - bm.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                ud2Var5.p = staticLayout5;
                ud2Var5.o = false;
                ud2Var5.r = bn.update(0, (View) vd2Var, false, ud2Var5.r, staticLayout5);
                ud2Var5.b = bm.M(52.0f) + i42;
                ud2Var5.c = ud2Var5.p.getHeight();
                ud2Var5.u = z29;
                if (ud2Var6 != null && ud2Var6.u != z29) {
                    StaticLayout staticLayout6 = ud2Var6.p;
                    ud2Var5.A = staticLayout6;
                    ud2Var5.B = bn.update(0, (View) vd2Var, false, ud2Var5.B, staticLayout6);
                    ud2Var5.C = ud2Var6.b;
                    ud2Var5.D = ud2Var6.c;
                }
                arrayList5.add(ud2Var5);
                arrayList8.add(ud2Var5);
                int w = op9.w(26.66f, ud2Var5.c, i42);
                int lineCount2 = ud2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? ud2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && ud2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - bm.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i44 = 0;
                    while (i44 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i44);
                        int i45 = w;
                        int i46 = size6;
                        if (Arrays.equals(ud2Var5.s.option, pollAnswerVoters.option)) {
                            lp8 lp8Var2 = ud2Var5.x;
                            if (lp8Var2 != null) {
                                boolean z31 = !vd2Var.l6 && (vd2Var.Y4 || vd2Var.a5 || vd2Var.Z4 || (this.x && (!this.v || this.w)));
                                lp8Var2.E.a(z31, (ud2Var6 == null || z) ? false : true);
                                lp8 lp8Var3 = ud2Var5.x;
                                int i47 = pollAnswerVoters.voters;
                                if (ud2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                lp8Var3.j(i47, z16);
                                ud2Var5.x.i(pollAnswerVoters.recent_voters, (ud2Var6 == null || z) ? false : true);
                                float e = ud2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) bm.M(10.0f)) > e;
                                ud2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i14 = i45;
                                } else {
                                    ud2Var5.c = bm.M(22.0f) + ud2Var5.c;
                                    i14 = bm.M(22.0f) + i45;
                                }
                                z14 = true;
                            } else {
                                i14 = i45;
                                z14 = false;
                            }
                            ud2Var5.i = pollAnswerVoters.chosen;
                            int i48 = pollAnswerVoters.voters;
                            ud2Var5.j = i48;
                            ud2Var5.l = pollAnswerVoters.correct;
                            if ((vd2Var.Y4 || vd2Var.Z4 || vd2Var.a5 || (this.x && (!this.v || this.w))) && (i15 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = r2f.a(i48 / i15, f3, f4) * 100.0f;
                                i16 = (int) a;
                                ud2Var5.d = i16;
                                ud2Var5.e = a - i16;
                            } else {
                                f3 = f5;
                                ud2Var5.d = 0;
                                ud2Var5.e = f3;
                                i16 = 0;
                            }
                            if (i41 == 0) {
                                i41 = i16;
                            } else if (i16 != 0 && i41 != i16) {
                                z28 = true;
                            }
                            i29 -= i16;
                            i12 = i14;
                            z13 = z14;
                            i33 = i41;
                            if (!z13) {
                                ud2Var5.x.E.a(false, (ud2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i49 = 0;
                                while (i49 < size7) {
                                    arrayList4 = arrayList3;
                                    ud2 ud2Var7 = (ud2) arrayList4.get(i49);
                                    if (Arrays.equals(ud2Var5.s.option, ud2Var7.s.option)) {
                                        ud2Var5.f = ud2Var7.d;
                                        ud2Var5.h = ud2Var7.g;
                                        ud2Var5.k = ud2Var7.i;
                                        break;
                                    }
                                    i49++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = ud2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i13 = i36;
                                        vd2Var.f5 = i13;
                                        vd2Var.b5 = true;
                                        vd2Var.c5 = true;
                                        bArr3 = null;
                                    } else {
                                        i13 = i36;
                                    }
                                    if (vd2Var.Y4 || this.w || !this.v) {
                                        contains = vd2Var.S5.x1.contains(ud2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = vd2Var.h7;
                                        if (contains) {
                                            checkBoxBaseArr[i13].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i13].g(false, false);
                                        }
                                    } else {
                                        vd2Var.h7[i13].g(ud2Var5.i, false);
                                    }
                                    vd2Var.h7[i13].e = 0.85f;
                                    i32 = i13 + 1;
                                    arrayList3 = arrayList4;
                                    f5 = f3;
                                    size4 = i35;
                                    i20 = i43;
                                    obj3 = obj7;
                                    obj4 = obj8;
                                    arrayList = arrayList14;
                                    height = i12;
                                    arrayList10 = arrayList15;
                                    f4 = 1.0f;
                                }
                            }
                            i13 = i36;
                            bArr3 = bArr4;
                            if (vd2Var.Y4) {
                            }
                            contains = vd2Var.S5.x1.contains(ud2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = vd2Var.h7;
                            if (contains) {
                            }
                            vd2Var.h7[i13].e = 0.85f;
                            i32 = i13 + 1;
                            arrayList3 = arrayList4;
                            f5 = f3;
                            size4 = i35;
                            i20 = i43;
                            obj3 = obj7;
                            obj4 = obj8;
                            arrayList = arrayList14;
                            height = i12;
                            arrayList10 = arrayList15;
                            f4 = 1.0f;
                        } else {
                            i44++;
                            w = i45;
                            size6 = i46;
                            f4 = 1.0f;
                        }
                    }
                }
                i12 = w;
                f3 = f5;
                z13 = false;
                i33 = i41;
                if (!z13) {
                }
                if (arrayList3 != null) {
                }
                arrayList4 = arrayList3;
                if (bArr4 != null) {
                }
                i13 = i36;
                bArr3 = bArr4;
                if (vd2Var.Y4) {
                }
                contains = vd2Var.S5.x1.contains(ud2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = vd2Var.h7;
                if (contains) {
                }
                vd2Var.h7[i13].e = 0.85f;
                i32 = i13 + 1;
                arrayList3 = arrayList4;
                f5 = f3;
                size4 = i35;
                i20 = i43;
                obj3 = obj7;
                obj4 = obj8;
                arrayList = arrayList14;
                height = i12;
                arrayList10 = arrayList15;
                f4 = 1.0f;
            }
            int i50 = i20;
            ArrayList arrayList16 = arrayList;
            int i51 = height;
            pd2 pd2Var = vd2Var.hb;
            if (pd2Var == null || !pd2Var.Y() || !tL_messageMediaPoll3.poll.open_answers || vd2Var.Z4 || pa7Var2.r1 || pa7Var2.k3() || tL_messageMediaPoll3.poll.answers.size() >= xi7.s1(i50).n4.T.f()) {
                height = i51;
            } else {
                if (this.l == null) {
                    xo8 xo8Var = new xo8(vd2Var.getContext(), vd2Var.fc);
                    this.l = xo8Var;
                    xo8Var.setCallback(vd2Var);
                    xo8Var.a.setCallback(vd2Var);
                }
                this.s = true;
                pd2 pd2Var2 = vd2Var.hb;
                int P = pd2Var2 != null ? pd2Var2.P(vd2Var) : 0;
                boolean z33 = P > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(bm.M(44.33f), P);
                vd2Var.P1 = max;
                height = i51 + max;
            }
            int size8 = arrayList16.size();
            int i52 = 0;
            while (i52 < size8) {
                Object obj9 = arrayList16.get(i52);
                i52++;
                ud2 ud2Var8 = (ud2) obj9;
                ud2Var8.b();
                ud2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i29;
        } else {
            Object obj10 = bn.class;
            Object obj11 = ay3.class;
            cd9Var = cd9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (o1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) o1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i53 = height;
                int i54 = 0;
                int i55 = 0;
                while (i54 < size9) {
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo3.todo.list.get(i54);
                    int i56 = i55;
                    CharSequence n2 = dy3.n(new SpannableStringBuilder(todoItem.title.text), nwb.O2.getFontMetricsInt(), false, null, 0, 1.0f, i56);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable D52 = pa7.D5(n2, arrayList18, nwb.P2.getFontMetricsInt(), true, 1.2f, i56);
                        i4 = 0;
                        pa7.a(D52, todoItem.title.entities, vd2Var.S5.P3(), false, false);
                        charSequence2 = D52;
                    } else {
                        i4 = 0;
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i5 = size9;
                        i6 = i54;
                        obj = obj10;
                        i7 = ((bn[]) spannable2.getSpans(i4, charSequence2.length(), obj)).length + ((ay3[]) spannable2.getSpans(i4, charSequence2.length(), obj2)).length;
                    } else {
                        i5 = size9;
                        i6 = i54;
                        obj = obj10;
                        obj2 = obj11;
                        i7 = 0;
                    }
                    i55 = i56 + i7;
                    if (arrayList17 != null) {
                        for (int i57 = 0; i57 < arrayList17.size(); i57++) {
                            ud2Var = (ud2) arrayList17.get(i57);
                            TLRPC.TodoItem todoItem2 = ud2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    ud2Var = null;
                    Boolean E = qfa.B(i20).E(pa7Var2, todoItem);
                    ud2 ud2Var9 = new ud2(vd2Var);
                    ud2Var9.q = ud2Var != null ? ud2Var.q : null;
                    if (ud2Var != null) {
                        ud2Var9.v = ud2Var.v;
                        Y = ud2Var.w;
                        ud2Var9.w = Y;
                        bool = E;
                    } else {
                        int Z12 = vd2Var.Z1(nwb.i6);
                        ud2Var9.v = Z12;
                        bool = E;
                        Y = nwb.Y(Z12, 0, 0);
                        ud2Var9.w = Y;
                    }
                    Y.setCallback(vd2Var);
                    if (ud2Var != null) {
                        ud2Var9.y = ud2Var.y;
                        ud2Var9.z = ud2Var.z;
                        ud2Var.y = null;
                        ud2Var.z = null;
                    }
                    if (ud2Var9.y == null) {
                        ud2Var9.y = new zc0();
                    }
                    if (ud2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(vd2Var);
                        ud2Var9.z = imageReceiver;
                        imageReceiver.q0(bm.M(20.0f));
                    }
                    if (vd2Var.N0) {
                        ud2Var9.a();
                    }
                    ud2Var9.i = false;
                    if (tL_messageMediaToDo3.completions.isEmpty()) {
                        obj10 = obj;
                    } else {
                        ArrayList<TLRPC.TodoCompletion> arrayList19 = tL_messageMediaToDo3.completions;
                        int size10 = arrayList19.size();
                        obj10 = obj;
                        int i58 = 0;
                        while (i58 < size10) {
                            TLRPC.TodoCompletion todoCompletion = arrayList19.get(i58);
                            int i59 = i58 + 1;
                            ArrayList<TLRPC.TodoCompletion> arrayList20 = arrayList19;
                            TLRPC.TodoCompletion todoCompletion2 = todoCompletion;
                            int i60 = size10;
                            if (todoCompletion2.id == todoItem.id) {
                                ud2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject b2 = xi7.s1(i20).b2(gi3.n(todoCompletion2.completed_by));
                                ud2Var9.y.k(b2);
                                ud2Var9.z.U(b2, ud2Var9.y, null);
                                ud2Var9.q = new dtb(gi3.l(b2), 12.0f);
                                break;
                            }
                            i58 = i59;
                            arrayList19 = arrayList20;
                            size10 = i60;
                        }
                    }
                    obj11 = obj2;
                    tL_messageMediaToDo = tL_messageMediaToDo3;
                    if (bool != null) {
                        ud2Var9.i = bool.booleanValue();
                    }
                    if (!ud2Var9.i || pa7Var2.q()) {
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
                    ud2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, nwb.P2, i2 - bm.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    ud2Var9.p = staticLayout7;
                    ud2Var9.r = bn.update(0, (View) vd2Var, false, ud2Var9.r, staticLayout7);
                    ud2Var9.b = bm.M(52.0f) + i53;
                    ud2Var9.c = ud2Var9.p.getHeight();
                    ud2Var9.u = false;
                    if (ud2Var != null && ud2Var.u) {
                        StaticLayout staticLayout8 = ud2Var.p;
                        ud2Var9.A = staticLayout8;
                        ud2Var9.B = bn.update(0, (View) vd2Var, false, ud2Var9.B, staticLayout8);
                        ud2Var9.C = ud2Var.b;
                        ud2Var9.D = ud2Var.c;
                    }
                    arrayList5.add(ud2Var9);
                    arrayList8.add(ud2Var9);
                    i53 = op9.w(26.66f, ud2Var9.c, i53);
                    vd2Var.h7[i6].g(ud2Var9.i, !z);
                    vd2Var.h7[i6].e = 1.0f;
                    i54 = i6 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i5;
                }
                int size11 = arrayList17.size();
                int i61 = 0;
                while (i61 < size11) {
                    Object obj12 = arrayList17.get(i61);
                    i61++;
                    ud2 ud2Var10 = (ud2) obj12;
                    ImageReceiver imageReceiver2 = ud2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.K();
                        ud2Var10.z = null;
                    }
                }
                height = i53;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = vd2Var.d7 - bm.M(76.0f);
        int size12 = arrayList5.size();
        for (int i62 = 0; i62 < size12; i62++) {
            ((ud2) arrayList5.get(i62)).g = Math.max(bm.M(5.0f) / M8, r6.d / 100.0f);
        }
        vd2Var.setMessageObjectInternal(pa7Var2);
        this.b = false;
        if (!vd2Var.l6 || vd2Var.t2) {
            this.b = true;
            M = bm.M(13.0f) + height;
        } else {
            M = height - bm.M(10.0f);
        }
        int M9 = bm.M(73.0f);
        int i63 = vd2Var.jb;
        vd2Var.u0 = M9 + i63 + M;
        if (vd2Var.I) {
            vd2Var.jb = i63 - bm.M(1.0f);
        }
        vd2Var.D2 = false;
        if (z9 || z6) {
            int i64 = 0;
            int i65 = 0;
            i8 = 3;
            while (i64 < 3) {
                i65 = Math.max(i65, (int) Math.ceil(nwb.M2.measureText(i64 == 0 ? kh6.L0(2131746776) : i64 == 1 ? kh6.L0(2131746822) : kh6.L0(2131747800))));
                i64++;
            }
            int extraTimeX = vd2Var.getExtraTimeX() + vd2Var.P9 + (pa7Var2.P3() ? bm.M(20.0f) : 0);
            cd9Var.getClass();
            cd9Var2 = cd9Var;
            if (cd9Var2.p && !vd2Var.w2() && extraTimeX >= ((vd2Var.d7 - bm.M(76.0f)) - i65) / 2) {
                vd2Var.u0 = bm.M(18.0f) + vd2Var.u0;
                vd2Var.D2 = true;
            }
        } else {
            cd9Var2 = cd9Var;
            i8 = 3;
        }
        cd9Var2.getClass();
        if (cd9Var2.p) {
            return;
        }
        cd9Var2.o(i2, i8);
        vd2Var.u0 = op9.w(12.0f, cd9Var2.m, vd2Var.u0);
        int extraTimeX2 = vd2Var.getExtraTimeX() + vd2Var.P9 + (pa7Var2.P3() ? bm.M(20.0f) : 0);
        if (vd2Var.w2() || extraTimeX2 < (vd2Var.d7 - bm.M(24.0f)) - cd9Var2.r) {
            return;
        }
        vd2Var.u0 = bm.M(16.0f) + vd2Var.u0;
        cd9Var2.k -= bm.M(16.0f);
    }

    public final void j(long j) {
        td0 td0Var;
        pa7 pa7Var;
        vd2 vd2Var = this.a;
        ArrayList arrayList = vd2Var.S4;
        if (vd2Var.b5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = vd2Var.j5 + j;
            vd2Var.j5 = f;
            if (f >= 500.0f) {
                vd2Var.j5 = 500.0f;
                f = 500.0f;
            }
            if (vd2Var.i5) {
                vd2Var.g5 = (bm.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                vd2Var.g5 = 4.0f - ((1.0f - bm.F.getInterpolation(f / 500.0f)) * (vd2Var.h5 ? 360 : dv7.s4));
            }
            if (vd2Var.j5 == 500.0f) {
                boolean z = vd2Var.i5;
                if (z) {
                    this.E += 270.0f;
                    vd2Var.g5 = -266.0f;
                }
                vd2Var.i5 = !z;
                if (vd2Var.h5) {
                    vd2Var.h5 = false;
                }
                vd2Var.j5 = 0.0f;
            }
            vd2Var.invalidate();
        }
        if (!vd2Var.t5 || ((pa7Var = vd2Var.S5) != null && pa7Var.L0)) {
            float f2 = vd2Var.u5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                vd2Var.u5 = f3;
                if (f3 < 0.0f) {
                    vd2Var.u5 = 0.0f;
                }
                vd2Var.invalidate();
            }
        } else {
            float f4 = vd2Var.u5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                vd2Var.u5 = f5;
                if (f5 > 1.0f) {
                    vd2Var.u5 = 1.0f;
                }
                vd2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = vd2Var.T4 + j;
            vd2Var.T4 = f6;
            if (f6 >= 300.0f) {
                vd2Var.T4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = bm.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                vd2Var.b5 = false;
                if (vd2Var.d5 && vd2Var.e5 && (td0Var = this.I) != null) {
                    td0Var.d(null, false);
                }
                vd2Var.d5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((ud2) arrayList.get(i)).k = false;
                }
            }
            vd2Var.invalidate();
        }
    }
}
