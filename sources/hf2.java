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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hf2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public fe0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final bf2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public x13 j;
    public ox8 k;
    public kw8 l;
    public ax8 m;
    public ax8 n;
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

    public hf2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new wa((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            af2 af2Var = (af2) arrayList.get(i2);
            int i3 = af2Var.d;
            if (i3 > 0) {
                af2Var.d = i3 + 1;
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
        cn cnVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        ar9 ar9Var;
        bf2 bf2Var = this.a;
        ji6 ji6Var = bf2Var.A4;
        if2 if2Var = bf2Var.Hb;
        if ((this.d instanceof Spannable) && bf2Var.w3 != null && bf2Var.z4 == -1 && !bf2Var.Dc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (bf2Var.B4 == 1 || bf2Var.y4 != null))) {
                int x = (int) motionEvent.getX();
                int P1 = (int) bf2Var.P1(motionEvent);
                float f2 = x;
                float f3 = bf2Var.A5;
                if (f2 >= f3) {
                    float f4 = P1;
                    float f5 = bf2Var.B5;
                    if (f4 >= f5) {
                        sg7 sg7Var = bf2Var.w3;
                        if (f2 <= f3 + sg7Var.c && f4 <= f5 + sg7Var.c(if2Var)) {
                            int i = (int) (f4 - bf2Var.B5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < bf2Var.w3.f.size() && ((rg7) bf2Var.w3.f.get(i3)).r(bf2Var.w3.f, if2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                rg7 rg7Var = (rg7) bf2Var.w3.f.get(i2);
                                float f6 = bf2Var.A5;
                                if (rg7Var.n()) {
                                    try {
                                        f = bf2Var.w3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        pj4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - rg7Var.r(bf2Var.w3.f, if2Var));
                                int lineForVertical = rg7Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = rg7Var.n + rg7Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = rg7Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + rg7Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, crc.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cn.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof arc) || arc.h) && !cm.D1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof cn) {
                                                cn cnVar2 = bf2Var.w4;
                                                if (cnVar2 == null || cnVar2 != characterStyle2) {
                                                    bf2Var.m3(1);
                                                    bf2Var.w4 = (cn) characterStyleArr3[0];
                                                    bf2Var.B4 = 1;
                                                }
                                            } else {
                                                ni6 ni6Var = bf2Var.x4;
                                                if (ni6Var == null || ni6Var.i != characterStyle2) {
                                                    ji6Var.l(ni6Var, true);
                                                    float[] fArr = bf2.ne;
                                                    ni6 ni6Var2 = new ni6(characterStyleArr3[0], bf2Var.pc, f7, r, 0);
                                                    bf2Var.x4 = ni6Var2;
                                                    ni6Var2.d(j6c.u0(bf2Var.W5.T3() ? j6c.xc : j6c.we, bf2Var.pc));
                                                    if (rg7Var.M && (ar9Var = bf2Var.v8) != null) {
                                                        bf2Var.x4.d(j6c.p1(j6c.I.o() ? 0.13f : 0.1f, ar9Var.h()));
                                                    }
                                                    bf2Var.C0 = i2;
                                                    bf2Var.B0 = -1;
                                                    bf2Var.B4 = 1;
                                                    try {
                                                        ci6 b = bf2Var.x4.b();
                                                        int[] Z1 = bf2.Z1(spannable, bf2Var.x4.i);
                                                        int i6 = Z1[0];
                                                        int i7 = rg7Var.n;
                                                        int i8 = i6 - i7;
                                                        Z1[0] = i8;
                                                        Z1[1] = Z1[1] - i7;
                                                        b.d(rg7Var.e, i8, 0.0f);
                                                        rg7Var.e.getSelectionPath(Z1[0], Z1[1], b);
                                                        if (Z1[1] >= rg7Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < bf2Var.w3.f.size()) {
                                                                rg7 rg7Var2 = (rg7) bf2Var.w3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = rg7Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, crc.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        pj4.g(e, z4);
                                                                        ji6Var.a(bf2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                        bf2Var.Cc = z4;
                                                                        bf2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = rg7Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                ni6 ni6Var3 = bf2Var.x4;
                                                                if (characterStyle3 != ni6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                ci6 b2 = ni6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(rg7Var2.e, i5, rg7Var2.r(bf2Var.w3.f, if2Var) - rg7Var.r(bf2Var.w3.f, if2Var));
                                                                    int i12 = (Z1[z3 ? 1 : 0] + rg7Var.n) - rg7Var2.n;
                                                                    rg7Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < rg7Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    pj4.g(e, z4);
                                                                    ji6Var.a(bf2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                    bf2Var.Cc = z4;
                                                                    bf2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (Z1[i5] <= rg7Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                rg7 rg7Var3 = (rg7) bf2Var.w3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = rg7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, crc.class);
                                                                } else {
                                                                    int i16 = rg7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                ni6 ni6Var4 = bf2Var.x4;
                                                                if (characterStyle4 != ni6Var4.i) {
                                                                    break;
                                                                }
                                                                ci6 b3 = ni6Var4.b();
                                                                i13 -= rg7Var3.w;
                                                                int i17 = Z1[0];
                                                                int i18 = rg7Var.n;
                                                                int i19 = rg7Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (Z1[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(rg7Var3.e, i20, i13);
                                                                rg7Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > rg7Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    ji6Var.a(bf2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                    bf2Var.Cc = z4;
                                                    bf2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            bf2Var.Cc = z4;
                                            bf2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof cn) && (cnVar = bf2Var.w4) == characterStyle5) {
                                            if (bf2Var.rb.z1(cnVar)) {
                                                z = true;
                                                try {
                                                    bf2Var.m3(1);
                                                    bf2Var.w4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    pj4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            bf2Var.m3(1);
                                            bf2Var.w4 = null;
                                        } else {
                                            ni6 ni6Var5 = bf2Var.x4;
                                            if (ni6Var5 != null && characterStyle5 == (characterStyle = ni6Var5.i)) {
                                                bf2Var.rb.J(bf2Var, characterStyle, false);
                                                bf2Var.m3(1);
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
                bf2Var.m3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                bf2Var.y4 = null;
                bf2Var.j3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        bf2 bf2Var = this.a;
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var != null) {
            TLRPC.MessageMedia n1 = ug7.n1(ug7Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (bf2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), bf2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = bf2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z3 = bf2Var.c5;
                boolean z4 = (z3 || bf2Var.d5 || !this.w || pollResults == null || pollResults.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || bf2Var.d5 || this.x) ? false : true;
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = on6.M0(2131746783, null);
                    b = 84;
                } else if (!z4 || (poll.multiple_choice && z5 && z2)) {
                    if (poll.multiple_choice && z5) {
                        charSequence = on6.M0(2131746762, null);
                        b = 83;
                    } else if (!bf2Var.p6 && z6 && ((z3 && (!this.v || this.w)) || (bf2Var.d5 && pollResults.total_voters != 0))) {
                        charSequence = on6.a0(null, null, 2131746711, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = on6.a0(null, null, 2131746711, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                } else if (ug7Var.M0) {
                    charSequence = cm.I2(on6.M0(2131746717, null), false, -cm.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = cm.G2(on6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        ox8 ox8Var = new ox8(bf2Var, bf2Var.pc);
                        this.k = ox8Var;
                        ox8Var.setCallback(bf2Var);
                        ox8Var.a.setCallback(bf2Var);
                        ox8Var.d.setCallback(bf2Var);
                    }
                    bf2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    bf2Var.x2 = true;
                    bf2Var.B2 = b;
                    bf2Var.w0();
                }
                bf2Var.Y(z);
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
        bf2 bf2Var;
        boolean z;
        ve2 ve2Var;
        int i;
        kw8 kw8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        bf2 bf2Var2 = this.a;
        ji6 ji6Var = bf2Var2.A4;
        int[] iArr2 = bf2Var2.Q2;
        int[] iArr3 = bf2Var2.O2;
        Drawable[] drawableArr = bf2Var2.M2;
        ArrayList arrayList = bf2Var2.W4;
        ug7 ug7Var = bf2Var2.W5;
        int i6 = 0;
        if (ug7Var.T == 0 && (((!bf2Var2.f5 && !bf2Var2.h5) || ug7Var.H4()) && !arrayList.isEmpty())) {
            ug7 ug7Var2 = bf2Var2.W5;
            if (ug7Var2.D == 17 && ug7Var2.u4()) {
                int x = (int) motionEvent.getX();
                int P1 = (int) bf2Var2.P1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((bf2Var2.o5 == -1 && !bf2Var2.w5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    if (bf2Var2.z5 != -1) {
                        bf2Var2.playSoundEffect(0);
                        if (bf2Var2.W5 != null && (ve2Var = bf2Var2.rb) != null && bf2Var2.z5 == 0) {
                            ve2Var.f2(bf2Var2);
                        }
                        bf2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    if (bf2Var2.E5) {
                        bf2Var2.playSoundEffect(0);
                        bf2Var2.F0();
                        bf2Var2.E5 = false;
                        h();
                        return false;
                    }
                    if (bf2Var2.w5) {
                        bf2Var2.playSoundEffect(0);
                        bf2Var2.F0();
                        bf2Var2.w5 = false;
                        bf2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    ni6 ni6Var = bf2Var2.x4;
                    if (ni6Var != null) {
                        CharacterStyle characterStyle = ni6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            bf2Var2.rb.J(bf2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(bf2Var2);
                        }
                        bf2Var2.m3(4);
                        return false;
                    }
                    if (bf2Var2.o5 == -1) {
                        return false;
                    }
                    bf2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        af2 af2Var = (af2) arrayList.get(bf2Var2.o5);
                        ImageReceiver imageReceiver = af2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = af2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = af2Var.s.unshuffled_index;
                        ve2 ve2Var2 = bf2Var2.rb;
                        if (ve2Var2 != null) {
                            ve2Var2.p(bf2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (bf2Var2.W5.r1) {
                        Toast.makeText(bf2Var2.getContext(), on6.M0(bf2Var2.W5.H4() ? 2131748175 : 2131748173, null), 1).show();
                    } else {
                        af2 af2Var2 = (af2) arrayList.get(bf2Var2.o5);
                        TLRPC.PollAnswer pollAnswer2 = af2Var2.s;
                        if (bf2Var2.c5 || bf2Var2.d5) {
                            new ArrayList().add(pollAnswer2);
                            bf2Var2.rb.q0(bf2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                bf2Var = bf2Var2;
                                bf2Var2.rb.a1(bf2Var, arrayList2, af2Var2.j, cm.M(50.0f) + af2Var2.a, bf2Var2.tb + af2Var2.b);
                            } else {
                                TLRPC.Poll poll = bf2Var2.p5;
                                if (poll == null || !poll.multiple_choice) {
                                    int i8 = bf2Var2.o5;
                                    bf2Var2.j5 = i8;
                                    bf2Var2.f5 = true;
                                    bf2Var2.n5 = 0.0f;
                                    bf2Var2.l5 = true;
                                    bf2Var2.k5 = 360.0f;
                                    bf2Var2.m5 = false;
                                    if (af2Var2.t != null) {
                                        bf2Var2.W3(i8, true);
                                    } else {
                                        bf2Var2.g5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        bf2Var = bf2Var2;
                                        bf2Var2.rb.a1(bf2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = bf2Var2.W5.x1.contains(pollAnswer2);
                                    ug7 ug7Var3 = bf2Var2.W5;
                                    if (contains) {
                                        ug7Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        bf2Var2.n7[bf2Var2.o5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        ug7Var3.x1.add(pollAnswer2);
                                        bf2Var2.n7[bf2Var2.o5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            bf2Var2 = bf2Var;
                        }
                    }
                    bf2Var2.o5 = -1;
                    bf2Var2.invalidate();
                    return false;
                }
                bf2Var2.o5 = -1;
                bf2Var2.w5 = false;
                bf2Var2.z5 = -1;
                bf2Var2.E5 = false;
                bf2Var2.m3(4);
                int i9 = bf2Var2.C5;
                if (i9 != -1 && bf2Var2.D5 != -1 && Math.abs(x - i9) < cm.M(20.0f) && Math.abs(P1 - bf2Var2.D5) < cm.M(20.0f)) {
                    bf2Var2.E5 = true;
                    h();
                    bf2Var2.invalidate();
                    return true;
                }
                if (bf2Var2.x5 && (i4 = bf2Var2.u5) != -1 && x >= i4 && x <= cm.M(40.0f) + i4 && P1 >= (i5 = bf2Var2.v5) && P1 <= cm.M(40.0f) + i5) {
                    bf2Var2.w5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(bf2Var2.u5 - cm.M(8.0f), bf2Var2.v5 - cm.M(8.0f), cm.M(32.0f) + bf2Var2.u5, cm.M(32.0f) + bf2Var2.v5);
                        drawableArr[0].setHotspot(x, P1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    bf2Var2.invalidate();
                    return true;
                }
                if (bf2Var2.W5.M0) {
                    h();
                    bf2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    af2 af2Var3 = (af2) arrayList.get(i10);
                    int M = (af2Var3.b + bf2Var2.tb) - cm.M(13.0f);
                    StaticLayout staticLayout = af2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = af2Var3.m;
                        if (f >= f2) {
                            float f3 = P1;
                            float f4 = af2Var3.n;
                            if (f3 >= f4 && !bf2Var2.W5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = P1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= af2Var3.p.getHeight()) {
                                    int lineForVertical = af2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = af2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = af2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + af2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) af2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof arc) || arc.h) && !cm.D1())) {
                                            ni6 ni6Var2 = bf2Var2.x4;
                                            if (ni6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    pj4.g(e, z2);
                                                    i3 = af2Var3.a;
                                                    if (x >= i3) {
                                                        if (P1 > cm.M(26.0f) + M + af2Var3.c) {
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
                                                    pj4.g(e, z2);
                                                    i3 = af2Var3.a;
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
                                            ji6Var.l(ni6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            f6c f6cVar = bf2Var2.pc;
                                            float[] fArr = bf2.ne;
                                            ni6 ni6Var3 = new ni6(clickableSpan, f6cVar, f, f3, 0);
                                            bf2Var2.x4 = ni6Var3;
                                            ni6Var3.d(j6c.u0(bf2Var2.W5.T3() ? j6c.xc : j6c.we, bf2Var2.pc));
                                            bf2Var2.B0 = i10;
                                            bf2Var2.B4 = 4;
                                            bf2Var2.t();
                                            try {
                                                ci6 b = bf2Var2.x4.b();
                                                int[] Z1 = bf2.Z1(spannable, bf2Var2.x4.i);
                                                b.d(af2Var3.p, Z1[i], 0.0f);
                                                af2Var3.p.getSelectionPath(Z1[i], Z1[1], b);
                                            } catch (Exception e4) {
                                                pj4.g(e4, true);
                                            }
                                            ji6Var.a(bf2Var2.x4, 4);
                                            try {
                                                bf2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                pj4.g(e, z2);
                                                i3 = af2Var3.a;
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
                    i3 = af2Var3.a;
                    if (x >= i3 && x <= (i3 + bf2Var2.j7) - cm.M(31.0f) && P1 >= M) {
                        if (P1 > cm.M(26.0f) + M + af2Var3.c) {
                            bf2Var2.o5 = i10;
                            yw8 yw8Var = af2Var3.x;
                            boolean z5 = (yw8Var == null || !yw8Var.h || x <= (af2Var3.a + bf2Var2.j7) - cm.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                af2Var3.w.setHotspot(x, P1);
                                af2Var3.w.setState(iArr2);
                                bf2Var2.invalidate();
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
                if (!z4 && this.s && (kw8Var = this.l) != null) {
                    w2a w2aVar = kw8Var.a;
                    if (kw8Var.getBounds().contains(x, P1)) {
                        w2aVar.setHotspot(x, P1);
                        w2aVar.setState(kw8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    bf2Var2.z5 = i2;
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
        ax8 ax8Var;
        ax8 ax8Var2;
        bf2 bf2Var = this.a;
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var != null && ug7Var.D == 17 && !ug7Var.s4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int P1 = (int) bf2Var.P1(motionEvent);
            ax8 ax8Var3 = this.m;
            if (ax8Var3 != null) {
                if (ax8Var3.b0 && ax8Var3.a.f && ax8Var3.O.e(x - ax8Var3.P, P1 - ax8Var3.Q, action)) {
                    if (action == 0) {
                        bf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    bf2Var.j1 = true;
                    bf2Var.invalidate();
                    return true;
                }
                ax8 ax8Var4 = this.m;
                if ((ax8Var4.b0 || ax8Var4.a0) && ax8Var4.k(x, P1, action)) {
                    bf2Var.j1 = true;
                    bf2Var.invalidate();
                    return true;
                }
            }
            if (bf2Var.W5.L0 && (ax8Var2 = this.n) != null) {
                if (ax8Var2.b0 && ax8Var2.a.f && ax8Var2.O.e(x - ax8Var2.P, P1 - ax8Var2.Q, action)) {
                    if (action == 0) {
                        bf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    bf2Var.j1 = true;
                    bf2Var.invalidate();
                    return true;
                }
                ax8 ax8Var5 = this.n;
                if ((ax8Var5.b0 || ax8Var5.a0) && ax8Var5.k(x, P1, action)) {
                    bf2Var.j1 = true;
                    bf2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                ax8 ax8Var6 = this.m;
                if (ax8Var6 != null && ax8Var6.W && ax8Var6.getBounds().contains(x, P1)) {
                    this.G = (byte) -2;
                    bf2Var.invalidate();
                    return true;
                }
                if (bf2Var.W5.L0 && (ax8Var = this.n) != null && ax8Var.W && ax8Var.getBounds().contains(x, P1)) {
                    this.G = (byte) -3;
                    bf2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                bf2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    ax8 ax8Var7 = this.m;
                    ImageReceiver imageReceiver = ax8Var7.b;
                    TLRPC.MessageMedia messageMedia = ax8Var7.X;
                    ve2 ve2Var = bf2Var.rb;
                    if (ve2Var != null) {
                        ve2Var.p(bf2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    ax8 ax8Var8 = this.n;
                    ImageReceiver imageReceiver2 = ax8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = ax8Var8.X;
                    ve2 ve2Var2 = bf2Var.rb;
                    if (ve2Var2 != null) {
                        ve2Var2.p(bf2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                bf2Var.invalidate();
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
        bf2 bf2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = bf2Var.n7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = bf2Var.n7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new fe0(bf2Var.g6, bf2Var, cm.M(16.0f), cm.M(7.0f), cm.O(1.0f));
                return;
            }
            return;
        }
        bf2Var.n7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = bf2Var.n7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, bf2Var.pc, bf2Var);
            bf2Var.n7[i3].k(false);
            bf2Var.n7[i3].j(true);
            bf2Var.n7[i3].d(9);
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
        int b2;
        int b22;
        int b23;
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
        bf2 bf2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f4;
        if2 if2Var;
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
        sf7 sf7Var;
        ox8 ox8Var;
        jo joVar;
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
        yw8 yw8Var;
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
        bf2 bf2Var2 = this.a;
        ArrayList arrayList3 = bf2Var2.W4;
        int[] iArr2 = bf2Var2.O2;
        Drawable[] drawableArr2 = bf2Var2.M2;
        RectF rectF3 = bf2Var2.i4;
        if2 if2Var2 = bf2Var2.Hb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (bf2Var2.W5.T3()) {
            b2 = bf2Var2.b2(j6c.Qc);
            b22 = bf2Var2.b2(bf2Var2.B2() ? j6c.Yb : j6c.dc);
            b23 = bf2Var2.b2(j6c.Sc);
        } else {
            b2 = bf2Var2.b2(j6c.Pc);
            b22 = bf2Var2.b2(bf2Var2.B2() ? j6c.Zd : j6c.Yd);
            b23 = bf2Var2.b2(j6c.Rc);
        }
        j6c.I2.setColor(b2);
        TextPaint textPaint = j6c.J2;
        textPaint.linkColor = b23;
        textPaint.setColor(b2);
        j6c.G2.setColor(b2);
        j6c.N2.setColor(b22);
        j6c.z2.setColor(b22);
        j6c.C2.setColor(b22);
        canvas4.save();
        int i37 = bf2Var2.W5.L0 ? this.g : 0;
        if (if2Var2.i3) {
            float f18 = i37;
            f = cm.U1(if2Var2.h3 ? this.g : 0.0f, f18, if2Var2.L1);
            float f19 = f - f18;
            canvas4.translate(0.0f, f19);
            f2 = f19;
        } else {
            f = i37;
            f2 = 0.0f;
        }
        float f20 = f2;
        if (if2Var2.G2) {
            int i38 = bf2Var2.tb;
            i = b2;
            i2 = b22;
            f3 = 0.0f;
            canvas4.translate(0.0f, cm.X1(if2Var2.L1, if2Var2.H2, i38) + (-i38));
        } else {
            i = b2;
            i2 = b22;
            if (if2Var2.u2) {
                float f21 = bf2Var2.tb;
                float f22 = if2Var2.L1;
                float z = nk4.z(1.0f, f22, if2Var2.v2, f21 * f22);
                if (bf2Var2.W5.u5()) {
                    z -= bf2Var2.tb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, z);
            } else {
                f3 = 0.0f;
            }
        }
        if (if2Var2.x0) {
            canvas4.translate(f3, if2Var2.k0);
        }
        if (bf2Var2.W5.T3()) {
            M = cm.M(11.0f) + (bf2Var2.l7 - bf2Var2.j7);
        } else {
            M = bf2Var2.g7 ? cm.M(91.0f) : bf2Var2.f3() ? cm.M(68.0f) : cm.M(20.0f);
        }
        boolean z2 = if2Var2.x0;
        if (z2) {
            M += if2Var2.h0;
        }
        float f23 = M;
        float f24 = bf2Var2.j7;
        if (z2) {
            f24 += if2Var2.i0 - if2Var2.h0;
        }
        float f25 = f24;
        int M3 = (int) (f23 - cm.M(9.0f));
        float f26 = f23 + f25;
        int M4 = (int) (f26 - cm.M(22.0f));
        if (f > cm.M(8.0f)) {
            if (bf2Var2.v8 == null) {
                bf2Var2.v8 = new ar9(bf2Var2);
            }
            RectF rectF4 = cm.P;
            rectF4.set(0.0f, cm.M(5.0f), f25 - cm.M(33.0f), f - cm.M(3.0f));
            rectF4.offset(f23 + cm.M(1.0f), ((((cm.M(10.0f) + bf2Var2.tb) + this.q) + bf2Var2.A3) + i37) - f);
            bf2Var2.v8.a(bf2Var2.W5, bf2Var2.Ia, bf2Var2.Ja, bf2Var2.pc, 3);
            int i39 = b23;
            i5 = i37;
            int i40 = i2;
            iArr = iArr2;
            drawableArr = drawableArr2;
            i4 = M4;
            j = j4;
            int i41 = i;
            bf2Var2.v8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
            canvas4 = canvas;
            bf2Var2.v8.f(canvas4, rectF4, 1.0f);
            if (bf2Var2.w3 != null) {
                int color = j6c.U2.getColor();
                j6c.U2.setColor(i41);
                canvas4.save();
                canvas4.clipRect(rectF4);
                ax8 ax8Var = this.n;
                if (ax8Var != null && ax8Var.W) {
                    int M5 = cm.M(10.0f) + ((int) rectF4.left);
                    int M6 = (((int) (rectF4.top + (this.g - cm.M(8.0f)))) - this.f) - cm.M(8.0f);
                    this.n.setBounds(M5, M6, this.e + M5, this.f + M6);
                    this.n.b(bf2Var2.W5.S3());
                    ax8 ax8Var2 = this.n;
                    bf2Var2.b2(bf2Var2.W5.S3() ? j6c.yc : j6c.Te);
                    y2c y2cVar = ax8Var2.r;
                    if (y2cVar != null) {
                        y2cVar.m(i41);
                    }
                    y2c y2cVar2 = ax8Var2.s;
                    if (y2cVar2 != null) {
                        y2cVar2.m(i40);
                    }
                    this.n.draw(canvas4);
                }
                if (this.c != null) {
                    int color2 = j6c.S2.getColor();
                    j6c.S2.setColor(bf2Var2.v8.h());
                    canvas4.save();
                    canvas4.translate(rectF4.left + cm.M(10.0f), rectF4.top + cm.M(6.0f));
                    this.c.draw(canvas4);
                    canvas4.restore();
                    j6c.S2.setColor(color2);
                    if (this.h != null) {
                        if (this.i != bf2Var2.v8.h()) {
                            this.i = bf2Var2.v8.h();
                            this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                        }
                        bf2Var2.C5 = ((int) rectF4.right) - cm.M(16.33f);
                        bf2Var2.D5 = cm.M(16.33f) + ((int) rectF4.top);
                        canvas4.save();
                        canvas4.scale(0.85f, 0.85f, bf2Var2.C5, bf2Var2.D5);
                        int z3 = fr1.z(2, bf2Var2.C5, this.h);
                        int y = fr1.y(2, bf2Var2.D5, this.h);
                        Drawable drawable = this.h;
                        drawable.setBounds(z3, y, drawable.getIntrinsicWidth() + z3, this.h.getIntrinsicHeight() + y);
                        this.h.draw(canvas4);
                        canvas4.restore();
                    }
                }
                j6c.V2.setColor(j6c.U2.getColor());
                j6c.V2.linkColor = i39;
                float M7 = rectF4.left + cm.M(10.0f);
                bf2Var2.A5 = M7;
                float M8 = rectF4.top + cm.M(25.0f);
                bf2Var2.B5 = M8;
                sg7 sg7Var = bf2Var2.w3;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                if2Var = if2Var2;
                i = i41;
                f4 = 1.0f;
                arrayList = arrayList3;
                bf2Var2.e1(M7, M8, canvas, sg7Var.f, sg7Var.e, true, 1.0f, true, false, false, true);
                float M9 = rectF4.left + cm.M(10.0f);
                float M10 = rectF4.top + cm.M(25.0f);
                sg7 sg7Var2 = bf2Var2.w3;
                bf2Var2.H0(M9, M10, canvas, sg7Var2.f, bf2Var2.db, true, 1.0f, sg7Var2.e, true);
                bf2Var = bf2Var2;
                canvas4 = canvas;
                canvas4.restore();
                j6c.U2.setColor(color);
            } else {
                f4 = 1.0f;
                i6 = i40;
                i3 = M3;
                rectF = rectF3;
                if2Var = if2Var2;
                i = i41;
                arrayList = arrayList3;
                bf2Var = bf2Var2;
            }
        } else {
            i3 = M3;
            i4 = M4;
            j = j4;
            i5 = i37;
            bf2Var = bf2Var2;
            drawableArr = drawableArr2;
            rectF = rectF3;
            i6 = i2;
            f4 = 1.0f;
            if2Var = if2Var2;
            arrayList = arrayList3;
            iArr = iArr2;
        }
        if (bf2Var.r2 != null) {
            canvas4.save();
            canvas4.translate(f23 + bf2Var.getExtraTextX(), cm.M(15.0f) + bf2Var.tb + this.q + bf2Var.A3 + i5);
            int alpha = j6c.I2.getAlpha();
            if (if2Var.l3 != null) {
                j6c.I2.setAlpha((int) (if2Var.L1 * alpha));
            }
            bf2Var.r2.draw(canvas4);
            StaticLayout staticLayout2 = bf2Var.r2;
            cn.drawAnimatedEmojis(canvas4, staticLayout2, bf2Var.cb, 0.0f, null, 0.0f, 0.0f, 0.0f, if2Var.l3 != null ? if2Var.L1 : f4, bf2Var.L1(1, staticLayout2.getPaint().getColor()));
            if (if2Var.l3 != null) {
                j6c.I2.setAlpha(alpha);
            }
            int height = bf2Var.r2.getHeight();
            if (if2Var.l3 != null) {
                j6c.I2.setAlpha((int) ((f4 - if2Var.L1) * alpha));
                if2Var.l3.draw(canvas4);
                j6c.I2.setAlpha(alpha);
                StaticLayout staticLayout3 = if2Var.l3;
                cn.drawAnimatedEmojis(canvas4, staticLayout3, if2Var.m3, 0.0f, null, 0.0f, 0.0f, 0.0f, f4 - if2Var.L1, bf2Var.L1(1, staticLayout3.getPaint().getColor()));
                i7 = cm.X1(if2Var.L1, if2Var.l3.getHeight(), height);
            } else {
                i7 = height;
            }
            canvas4.restore();
        } else {
            i7 = 0;
        }
        ax8 ax8Var3 = this.m;
        if (ax8Var3 == null || !ax8Var3.W) {
            i8 = i6;
            i9 = i;
            f5 = f23;
        } else {
            int M11 = (cm.M(bf2Var.tb > 0 ? 11.0f : 5.0f) + bf2Var.tb) - ((int) f20);
            f5 = f23;
            int M12 = cm.M(2.0f) + (((int) f5) - cm.M(9.0f));
            this.m.setBounds(M12, M11, this.o + M12, this.p + M11);
            this.m.b(bf2Var.W5.S3());
            ax8 ax8Var4 = this.m;
            bf2Var.b2(bf2Var.W5.S3() ? j6c.yc : j6c.Te);
            y2c y2cVar3 = ax8Var4.r;
            i9 = i;
            if (y2cVar3 != null) {
                y2cVar3.m(i9);
            }
            y2c y2cVar4 = ax8Var4.s;
            i8 = i6;
            if (y2cVar4 != null) {
                y2cVar4.m(i8);
            }
            this.m.draw(canvas4);
        }
        int M13 = cm.M(20.0f) + i7 + bf2Var.tb + this.q + bf2Var.A3 + i5;
        if (bf2Var.k3 != null) {
            canvas4.save();
            canvas4.translate(bf2Var.m3 + f5 + bf2Var.getExtraTextX(), M13);
            bf2Var.k3.draw(canvas4);
            canvas4.restore();
            TLRPC.MessageMedia o1 = ug7.o1(bf2Var.W5.k);
            if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) o1;
                if (!tL_messageMediaPoll.poll.quiz || (!(bf2Var.c5 || bf2Var.d5 || bf2Var.e5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                    f6 = 2.0f;
                    f7 = 0.3f;
                    i10 = 2;
                    bf2Var.u5 = -1;
                } else {
                    Drawable c2 = bf2Var.c2(bf2Var.W5.T3() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                    if (bf2Var.f5) {
                        c2.setAlpha((int) (this.r * 255.0f));
                    } else {
                        c2.setAlpha(v18.d4);
                    }
                    bf2Var.u5 = (int) (((f26 - cm.M(23.0f)) - c2.getIntrinsicWidth()) - cm.M(8.0f));
                    bf2Var.v5 = M13 - cm.M(6.0f);
                    int w = fr1.w(2, bf2Var.u5, c2);
                    f7 = 0.3f;
                    int j5 = fr1.j(2, bf2Var.v5, c2);
                    i10 = 2;
                    if (bf2Var.x5) {
                        float f27 = bf2Var.y5;
                        if (f27 < f4) {
                            f6 = 2.0f;
                            f17 = uo.a.getInterpolation(f27);
                            int intrinsicWidth = ((int) (c2.getIntrinsicWidth() * f17)) / 2;
                            int intrinsicHeight = ((int) (c2.getIntrinsicHeight() * f17)) / 2;
                            c2.setBounds(w - intrinsicWidth, j5 - intrinsicHeight, w + intrinsicWidth, j5 + intrinsicHeight);
                            c2.draw(canvas4);
                        }
                    }
                    f6 = 2.0f;
                    f17 = bf2Var.y5;
                    int intrinsicWidth2 = ((int) (c2.getIntrinsicWidth() * f17)) / 2;
                    int intrinsicHeight2 = ((int) (c2.getIntrinsicHeight() * f17)) / 2;
                    c2.setBounds(w - intrinsicWidth2, j5 - intrinsicHeight2, w + intrinsicWidth2, j5 + intrinsicHeight2);
                    c2.draw(canvas4);
                }
            } else {
                f6 = 2.0f;
                f7 = 0.3f;
                i10 = 2;
                bf2Var.u5 = -1;
            }
            if (this.I == null || bf2Var.p6) {
                r12 = 0;
            } else {
                r12 = 0;
                int ceil = (int) Math.ceil(bf2Var.k3.getLineLeft(0));
                int i42 = bf2Var.m3;
                if (i42 == 0 && ceil == 0) {
                    f16 = ((int) Math.ceil(bf2Var.k3.getLineWidth(0))) + f5 + cm.M(7.0f) + bf2Var.getExtraTextX();
                } else {
                    if (i42 != 0) {
                        M2 = (i42 + f5) - cm.M(23.0f);
                        extraTextX = bf2Var.getExtraTextX();
                    } else {
                        M2 = (ceil + f5) - cm.M(23.0f);
                        extraTextX = bf2Var.getExtraTextX();
                    }
                    f16 = M2 - extraTextX;
                }
                if (bf2Var.i5 && this.C) {
                    fe0 fe0Var = this.I;
                    boolean z4 = bf2Var.h5;
                    float f28 = this.r;
                    if (z4) {
                        f28 = (f4 - f28) / f7;
                    }
                    fe0Var.setAlpha((int) (dff.a(f28, 0.0f, f4) * 255.0f));
                } else {
                    this.I.setAlpha(v18.d4);
                }
                this.I.setBounds((int) f16, M13 - cm.M(1.0f), (int) (this.I.c.d.f.a + f16), cm.M(16.0f) + (M13 - cm.M(1.0f)));
                fe0 fe0Var2 = this.I;
                Paint paint = bf2Var.T6.c;
                fe0Var2.c(canvas4);
            }
        } else {
            f6 = 2.0f;
            r12 = 0;
            f7 = 0.3f;
            i10 = 2;
        }
        if (((bf2Var.d5 || bf2Var.c5 || bf2Var.e5) && !bf2Var.f5) || (poll2 = bf2Var.p5) == null || !poll2.quiz || poll2.close_period == 0 || !bf2Var.p6) {
            i11 = i9;
            i12 = i8;
            f8 = 13.0f;
            i13 = -1;
            j2 = j;
        } else {
            i12 = i8;
            long max = Math.max(0L, (bf2Var.p5.close_date * 1000) - ConnectionsManager.getInstance(bf2Var.g6).getCurrentTimeMillis());
            i11 = i9;
            if (this.z != null) {
                f15 = 1000.0f;
            } else {
                f15 = 1000.0f;
            }
            this.z = cm.i0((int) Math.ceil(max / f15), r12);
            this.A = (int) Math.ceil(j6c.N2.measureText(r6));
            this.y = max;
            if (max <= 0 && !bf2Var.d5) {
                if (bf2Var.W5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                    bf2Var.W5.w0 = 0L;
                }
                bf2Var.rb.X1();
            }
            int M14 = (bf2Var.T6.getBounds().right - this.A) - cm.M(bf2Var.W5.T3() ? 40.0f : 34.0f);
            if (max <= 5000) {
                j6c.N2.setColor(bf2Var.b2(bf2Var.W5.T3() ? j6c.ba : j6c.aa));
            }
            if (this.B) {
                j6c.N2.setAlpha((int) ((1.0f - this.r) * 255.0f));
            }
            float f29 = f15;
            canvas4.drawText(this.z, M14, cm.M(11.0f) + M13, j6c.N2);
            j6c.X1.setColor(j6c.N2.getColor());
            int w2 = le9.w(13.0f, this.A, M14);
            int M15 = cm.M(5.1f);
            int M16 = cm.M(6.0f) + M13;
            if (max <= 60000) {
                f8 = 13.0f;
                RectF rectF5 = rectF;
                rectF5.set(w2 - M15, M16 - M15, w2 + M15, M15 + M16);
                float min = (max / (Math.min(60, bf2Var.p5.close_period) * f29)) * (-360.0f);
                i13 = -1;
                canvas4.drawArc(rectF5, -90.0f, min, false, j6c.X1);
                bf2Var.s5.a(min, bf2Var.f5 ? 1.0f - this.r : 1.0f, canvas, j6c.X1, rectF5);
                canvas4 = canvas;
                rectF = rectF5;
            } else {
                f8 = 13.0f;
                i13 = -1;
                canvas4.drawCircle(w2, M16, M15, j6c.X1);
            }
            if (max > 60000 || this.H != 0.0f) {
                j6c.X1.setAlpha((int) (this.H * 255.0f));
                float f30 = w2;
                canvas4.drawLine(f30 - (cm.M(2.1f) * this.H), M16 - cm.M(7.5f), (cm.M(2.1f) * this.H) + f30, M16 - cm.M(7.5f), j6c.X1);
                float f31 = M16;
                canvas4 = canvas;
                canvas4.drawLine(f30, f31 - (cm.M(3.0f) * this.H), f30, f31, j6c.X1);
                if (max <= 60000) {
                    j2 = j;
                    float f32 = this.H - (j2 / 180.0f);
                    this.H = f32;
                    if (f32 < 0.0f) {
                        this.H = 0.0f;
                    }
                    bf2Var.invalidate();
                }
            }
            j2 = j;
            bf2Var.invalidate();
        }
        if (drawableArr[r12] != null && ((i36 = iArr[r12]) == 1 || i36 == 3)) {
            if (i36 == 3) {
                canvas4.save();
                float f33 = bf2Var.y5;
                canvas4.scale(f33, f33, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
            }
            drawableArr[r12].draw(canvas4);
            if (iArr[r12] == 3) {
                canvas4.restore();
            }
        }
        boolean H4 = bf2Var.W5.H4();
        TLRPC.Poll poll3 = bf2Var.p5;
        boolean z5 = (poll3 == null || !poll3.multiple_choice) ? r12 : true;
        boolean z6 = (H4 && bf2Var.W5.q()) ? true : r12;
        boolean z7 = (bf2Var.c5 && !this.w && this.v) ? true : r12;
        if (!this.C || z7) {
            f9 = 255.0f;
        } else {
            boolean z8 = bf2Var.h5;
            float f34 = this.r;
            if (z8) {
                f34 = 1.0f - f34;
            }
            f9 = Math.min(f34 / f7, 1.0f) * 255.0f;
        }
        int i43 = (int) f9;
        int max2 = Math.max(bf2Var.Y4, (int) r12);
        while (true) {
            int i44 = bf2Var.Z4;
            if (i44 == i13) {
                i44 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (max2 > Math.min(i44, arrayList.size() - 1)) {
                break;
            }
            ArrayList arrayList4 = arrayList;
            af2 af2Var = (af2) arrayList4.get(max2);
            af2Var.a = (int) f5;
            int i45 = af2Var.b;
            int i46 = af2Var.c;
            if (af2Var.A != null) {
                i45 = cm.X1(if2Var.L1, af2Var.C, i45);
                i46 = cm.X1(if2Var.L1, af2Var.D, i46);
            }
            int i47 = i46;
            TLRPC.TodoItem todoItem = af2Var.t;
            if ((todoItem == null || todoItem.id != bf2Var.i6) && (((bArr = bf2Var.k6) == null || Arrays.equals(af2Var.s.option, bArr)) && ((pollAnswer = af2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, bf2Var.j6)))) {
                canvas4.save();
                int i48 = i12;
                int p1 = j6c.p1(0.12f, i48);
                if (af2Var.v != p1) {
                    w2a w2aVar = af2Var.w;
                    af2Var.v = p1;
                    i18 = i43;
                    j6c.F1(w2aVar, p1, false);
                } else {
                    i18 = i43;
                }
                long j6 = j2;
                af2Var.w.setBounds((int) (f5 - cm.M(8.0f)), (bf2Var.tb + i45) - cm.M(f8), (int) (f26 - cm.M(23.0f)), cm.M(f8) + bf2Var.tb + i45 + i47);
                af2Var.w.draw(canvas4);
                canvas4.restore();
                yw8 yw8Var2 = af2Var.x;
                if (yw8Var2 != null) {
                    i19 = i3;
                    i21 = i4;
                    yw8Var2.setBounds(i19, (bf2Var.tb + i45) - cm.M(f8), i21, cm.M(f8) + bf2Var.tb + i45 + i47);
                    i20 = i11;
                    af2Var.x.k(i20);
                    yw8 yw8Var3 = af2Var.x;
                    Paint paint2 = bf2Var.T6.c;
                    yw8Var3.c(canvas4);
                } else {
                    i19 = i3;
                    i20 = i11;
                    i21 = i4;
                }
                canvas4.save();
                af2Var.m = cm.M(z6 ? 48.0f : 35.0f) + f5;
                af2Var.n = bf2Var.tb + i45;
                canvas4.translate(cm.M(z6 ? 48.0f : 35.0f) + f5, i45 + bf2Var.tb);
                if (if2Var.x0) {
                    canvas4.translate(0.0f, if2Var.k0);
                }
                int alpha2 = j6c.J2.getAlpha();
                if (af2Var.A != null) {
                    i22 = alpha2;
                    j6c.J2.setAlpha((int) (alpha2 * if2Var.L1));
                } else {
                    i22 = alpha2;
                }
                canvas4.save();
                if (H4 && z6 && af2Var.q != null && (checkBoxBase2 = bf2Var.n7[max2]) != null) {
                    float progress = checkBoxBase2.getProgress();
                    canvas4.translate(0.0f, (-cm.M(7.66f)) * progress);
                    af2Var.n = ((-cm.M(7.66f)) * progress) + af2Var.n;
                }
                if (max2 == bf2Var.B0 && bf2Var.A4.h(canvas4, 4)) {
                    bf2Var.invalidate();
                }
                if (af2Var.o && (yw8Var = af2Var.x) != null) {
                    canvas4.translate(-yw8Var.d(cm.M(7.0f)), 0.0f);
                }
                af2Var.p.draw(canvas4);
                StaticLayout staticLayout4 = af2Var.p;
                ym ymVar = af2Var.r;
                if (af2Var.A != null) {
                    int i49 = i20;
                    f12 = if2Var.L1;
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
                cn.drawAnimatedEmojis(canvas, staticLayout4, ymVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f12, bf2Var.L1(1, staticLayout4.getPaint().getColor()));
                if (af2Var.A != null) {
                    j6c.J2.setAlpha((int) ((1.0f - if2Var.L1) * i50));
                    af2Var.A.draw(canvas);
                    StaticLayout staticLayout5 = af2Var.A;
                    cn.drawAnimatedEmojis(canvas, staticLayout5, af2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - if2Var.L1, bf2Var.L1(1, staticLayout5.getPaint().getColor()));
                    j6c.J2.setAlpha(i50);
                }
                canvas.restore();
                if (H4 && z6 && af2Var.q != null && (checkBoxBase = bf2Var.n7[i24]) != null) {
                    float progress2 = checkBoxBase.getProgress();
                    if (progress2 > 0.0f) {
                        y2c y2cVar5 = af2Var.q;
                        y2cVar5.p = f25 - cm.M(8.0f);
                        y2cVar5.c(0.0f, (af2Var.q.h() / f6) + (af2Var.p.getHeight() - cm.M(6.0f)), progress2, i48, canvas);
                        i29 = i48;
                        canvas2 = canvas;
                        j6c.J2.setAlpha(i50);
                        if (!H4 || ((!bf2Var.c5 || (!this.w && this.v)) && !bf2Var.d5 && !bf2Var.e5 && ((!this.x || (this.v && !this.w)) && (!this.C || z7)))) {
                            rectF2 = rectF;
                            i30 = 2;
                        } else {
                            TLRPC.Poll poll4 = bf2Var.p5;
                            if (poll4 == null || !poll4.quiz) {
                                j6c.Q1.setColor(bf2Var.b2(bf2Var.W5.T3() ? j6c.kc : j6c.ie));
                            } else {
                                boolean z9 = af2Var.l;
                                ug7 ug7Var = bf2Var.W5;
                                int i51 = z9 ? ug7Var.T3() ? j6c.Z9 : j6c.Y9 : ug7Var.T3() ? j6c.ba : j6c.aa;
                                if (!bf2Var.T6.m() || j6c.d1(i51)) {
                                    j6c.Q1.setColor(bf2Var.b2(i51));
                                } else {
                                    j6c.Q1.setColor(bf2Var.b2(bf2Var.W5.T3() ? j6c.kc : j6c.ie));
                                }
                            }
                            if (this.C && !z7) {
                                float f35 = i28;
                                j6c.G2.setAlpha((int) ((j6c.G2.getAlpha() / 255.0f) * f35));
                                j6c.Q1.setAlpha((int) (f35 * (j6c.Q1.getAlpha() / 255.0f)));
                            }
                            boolean z10 = af2Var.i || af2Var.k || ((poll = bf2Var.p5) != null && poll.quiz && af2Var.l && (bf2Var.c5 || bf2Var.d5 || bf2Var.e5 || (this.x && (!this.v || this.w))));
                            int i52 = af2Var.f;
                            String format = String.format("%d%%", Integer.valueOf(dff.b((int) Math.ceil(((af2Var.d - i52) * this.r) + i52), 0, 100)));
                            float ceil2 = (-cm.M(6.5f)) - ((int) Math.ceil(j6c.G2.measureText(format)));
                            float M17 = cm.M(14.0f);
                            if (!z10 || (staticLayout = af2Var.p) == null) {
                                i34 = 2;
                            } else {
                                i34 = 2;
                                if (staticLayout.getLineCount() < 2) {
                                    f14 = bf2Var.a5;
                                    canvas2.drawText(format, ceil2, M17 + f14, j6c.G2);
                                    int M18 = bf2Var.j7 - cm.M(76.0f);
                                    float f36 = af2Var.h;
                                    float f37 = ((af2Var.g - f36) * this.r) + f36;
                                    if (z7) {
                                        int color3 = j6c.Q1.getColor();
                                        int alpha3 = Color.alpha(color3);
                                        float M19 = M18 - (this.u ? cm.M(37.33f) : 0);
                                        i35 = i25;
                                        j6c.Q1.setColor(lq2.o(i35, (alpha3 << 4) / v18.d4));
                                        float f38 = f37 * M19;
                                        i30 = i34;
                                        rectF2 = rectF;
                                        rectF2.set(Math.max(f38 - cm.M(f6), 0.0f), cm.M(6.0f) + i47, M19, cm.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, cm.M(f6), cm.M(f6), j6c.Q1);
                                        j6c.Q1.setColor(color3);
                                        rectF2.set(0.0f, cm.M(6.0f) + i47, f38, cm.M(11.0f) + i47);
                                        canvas2.drawRoundRect(rectF2, cm.M(f6), cm.M(f6), j6c.Q1);
                                    } else {
                                        i30 = i34;
                                        rectF2 = rectF;
                                        i35 = i25;
                                    }
                                    if (z10) {
                                        i25 = i35;
                                    } else {
                                        float M20 = rectF2.left - cm.M(15.5f);
                                        float centerY = rectF2.centerY() + bf2Var.a5;
                                        float M21 = cm.M(7.0f);
                                        float M22 = cm.M(z5 ? 4.5f : 7.0f);
                                        float f39 = M20 - M21;
                                        float f40 = centerY - M21;
                                        float f41 = M20 + M21;
                                        float f42 = centerY + M21;
                                        canvas2.saveLayerAlpha(f39, f40, f41, f42, i28);
                                        TLRPC.Poll poll5 = bf2Var.p5;
                                        Drawable drawable2 = (poll5 == null || !poll5.quiz || af2Var.l) ? j6c.E4[bf2Var.W5.T3() ? 1 : 0] : j6c.F4[bf2Var.W5.T3() ? 1 : 0];
                                        ch0.s(drawable2, M20 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                        drawable2.draw(canvas2);
                                        if (bf2Var.Vd == null) {
                                            Paint paint3 = new Paint(1);
                                            bf2Var.Vd = paint3;
                                            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                        }
                                        bf2Var.Vd.setColor(j6c.Q1.getColor());
                                        i25 = i35;
                                        i28 = i28;
                                        canvas2.drawRoundRect(f39, f40, f41, f42, M22, M22, bf2Var.Vd);
                                        canvas.restore();
                                    }
                                }
                            }
                            f14 = 0.0f;
                            canvas2.drawText(format, ceil2, M17 + f14, j6c.G2);
                            int M182 = bf2Var.j7 - cm.M(76.0f);
                            float f362 = af2Var.h;
                            float f372 = ((af2Var.g - f362) * this.r) + f362;
                            if (z7) {
                            }
                            if (z10) {
                            }
                        }
                        if (!H4 || (!(bf2Var.c5 || bf2Var.d5 || bf2Var.e5 || (this.x && (!this.v || this.w))) || z7 || this.C)) {
                            if (bf2Var.B2()) {
                                j6c.Y1.setColor(bf2Var.b2(bf2Var.W5.T3() ? j6c.lc : j6c.je));
                            } else {
                                j6c.Y1.setColor(bf2Var.b2(bf2Var.W5.T3() ? j6c.mc : j6c.ke));
                            }
                            if (this.C && !z7) {
                                j6c.Y1.setAlpha((int) ((255 - i28) * (j6c.Y1.getAlpha() / 255.0f)));
                            }
                            canvas4 = canvas;
                            canvas4.drawLine(-cm.M(f6), cm.M(f8) + i47, f25 - cm.M(z6 ? 71.0f : 58.0f), cm.M(f8) + i47, j6c.Y1);
                            if (H4) {
                                if (bf2Var.f5) {
                                    i31 = i24;
                                    if (i31 != bf2Var.j5 || z7) {
                                        rectF = rectF2;
                                        if (this.x || (this.v && !this.w)) {
                                            if (bf2Var.W5.T3()) {
                                                j6c.V1.setColor(bf2Var.b2(bf2Var.B2() ? j6c.Fb : j6c.Eb));
                                            } else {
                                                j6c.V1.setColor(bf2Var.b2(bf2Var.B2() ? j6c.md : j6c.ld));
                                            }
                                            if (this.C && !z7) {
                                                j6c.V1.setAlpha((int) ((255 - i28) * (j6c.V1.getAlpha() / 255.0f)));
                                            }
                                            float f43 = -cm.M(z6 ? 35.0f : 22.0f);
                                            float M23 = cm.M(9.0f);
                                            float M24 = cm.M(z5 ? 8.0f : 8.5f);
                                            if (z5) {
                                                i24 = i31;
                                                canvas.drawRoundRect(f43 - M24, M23 - M24, f43 + M24, M24 + M23, cm.M(4.0f), cm.M(4.0f), j6c.V1);
                                                canvas3 = canvas;
                                            } else {
                                                i24 = i31;
                                                canvas3 = canvas;
                                                canvas3.drawCircle(f43, M23, M24, j6c.V1);
                                                if (!z7) {
                                                }
                                            }
                                            int M25 = cm.M(z5 ? 8.0f : 8.5f);
                                            i32 = j6c.e7;
                                            if (bf2Var.W5.T3() && bf2Var.b2(i32) == -1) {
                                                i32 = j6c.lb;
                                            }
                                            bf2Var.n7[i24].h(-1, bf2Var.W5.T3() ? j6c.kc : j6c.ie, i32);
                                            i33 = M25 / 2;
                                            bf2Var.n7[i24].e((-cm.M(z6 ? 35.0f : 22.0f)) - i33, cm.M(9.0f) - i33, M25, M25);
                                            bf2Var.n7[i24].i(z5 ? cm.M(5.0f) : 0.0f);
                                            bf2Var.n7[i24].l(z5 ? 19.0f : 20.0f);
                                            bf2Var.n7[i24].a(canvas3);
                                            if (af2Var.t != null && af2Var.z != null) {
                                                if (this.J == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.J = paint4;
                                                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                }
                                                float progress3 = bf2Var.n7[i24].getProgress();
                                                float U1 = cm.U1(0.5f, 1.0f, progress3);
                                                af2Var.z.h0(cm.M(8.0f) + ((-cm.M(!z6 ? 35.0f : 22.0f)) - i33), cm.M(9.0f) - (cm.M(20.0f) / 2), cm.M(20.0f), cm.M(20.0f));
                                                ImageReceiver imageReceiver = af2Var.z;
                                                canvas4 = canvas;
                                                canvas4.saveLayerAlpha(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), af2Var.z.w(), v18.d4, 31);
                                                canvas4.save();
                                                ImageReceiver imageReceiver2 = af2Var.z;
                                                canvas4.scale(U1, U1, imageReceiver2.O0, imageReceiver2.r());
                                                af2Var.z.setAlpha(progress3);
                                                af2Var.z.g(canvas4);
                                                canvas4.restore();
                                                canvas4.drawCircle(-cm.M(z6 ? 35.0f : 22.0f), cm.M(9.0f), cm.M(11.0f), this.J);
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
                                        j6c.V1.setColor(bf2Var.b2(bf2Var.W5.T3() ? j6c.kc : j6c.ie));
                                        if (this.C && !z7) {
                                            j6c.V1.setAlpha((int) ((255 - i28) * (j6c.V1.getAlpha() / 255.0f)));
                                        }
                                        rectF2.set((-cm.M(z6 ? 35.0f : 22.0f)) - cm.M(8.5f), cm.M(9.0f) - cm.M(8.5f), cm.M(8.5f) + (-cm.M(23.0f)), cm.M(8.5f) + cm.M(9.0f));
                                        RectF rectF6 = rectF2;
                                        canvas4.drawArc(rectF6, this.E, bf2Var.k5, false, j6c.V1);
                                        rectF = rectF6;
                                        canvas4 = canvas;
                                        i24 = i31;
                                        canvas4.restore();
                                    }
                                }
                            } else if (!z6) {
                                if (af2Var.i) {
                                    if (this.L == null) {
                                        Path path = new Path();
                                        this.L = path;
                                        path.moveTo(-cm.M(3.66f), cm.M(0.16f));
                                        this.L.lineTo(cm.M(-1.0f), cm.M(3.0f));
                                        this.L.lineTo(cm.M(3.66f), cm.M(-3.0f));
                                    }
                                    if (this.K == null) {
                                        Paint paint5 = new Paint(1);
                                        this.K = paint5;
                                        paint5.setStyle(Paint.Style.STROKE);
                                        this.K.setStrokeCap(Paint.Cap.ROUND);
                                        this.K.setStrokeJoin(Paint.Join.ROUND);
                                    }
                                    this.K.setStrokeWidth(cm.M(1.833f));
                                    this.K.setColor(bf2Var.b2(bf2Var.W5.T3() ? j6c.kc : j6c.ie));
                                    canvas4.save();
                                    canvas4.translate(-cm.M(z6 ? 35.0f : 22.0f), cm.M(9.0f));
                                    canvas4.drawPath(this.L, this.K);
                                    canvas4.restore();
                                } else {
                                    j6c.Y1.setColor(bf2Var.b2(bf2Var.W5.T3() ? j6c.kc : j6c.ie));
                                    canvas4.drawCircle(-cm.M(z6 ? 35.0f : 22.0f), cm.M(9.0f), cm.M(2.5f), j6c.Y1);
                                }
                            }
                            rectF = rectF2;
                            i31 = i24;
                            if (this.x) {
                            }
                            if (bf2Var.W5.T3()) {
                            }
                            if (this.C) {
                                j6c.V1.setAlpha((int) ((255 - i28) * (j6c.V1.getAlpha() / 255.0f)));
                            }
                            float f432 = -cm.M(z6 ? 35.0f : 22.0f);
                            float M232 = cm.M(9.0f);
                            float M242 = cm.M(z5 ? 8.0f : 8.5f);
                            if (z5) {
                            }
                            int M252 = cm.M(z5 ? 8.0f : 8.5f);
                            i32 = j6c.e7;
                            if (bf2Var.W5.T3()) {
                                i32 = j6c.lb;
                            }
                            bf2Var.n7[i24].h(-1, bf2Var.W5.T3() ? j6c.kc : j6c.ie, i32);
                            i33 = M252 / 2;
                            bf2Var.n7[i24].e((-cm.M(z6 ? 35.0f : 22.0f)) - i33, cm.M(9.0f) - i33, M252, M252);
                            bf2Var.n7[i24].i(z5 ? cm.M(5.0f) : 0.0f);
                            bf2Var.n7[i24].l(z5 ? 19.0f : 20.0f);
                            bf2Var.n7[i24].a(canvas3);
                            if (af2Var.t != null) {
                                if (this.J == null) {
                                }
                                float progress32 = bf2Var.n7[i24].getProgress();
                                float U12 = cm.U1(0.5f, 1.0f, progress32);
                                af2Var.z.h0(cm.M(8.0f) + ((-cm.M(!z6 ? 35.0f : 22.0f)) - i33), cm.M(9.0f) - (cm.M(20.0f) / 2), cm.M(20.0f), cm.M(20.0f));
                                ImageReceiver imageReceiver3 = af2Var.z;
                                canvas4 = canvas;
                                canvas4.saveLayerAlpha(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), af2Var.z.w(), v18.d4, 31);
                                canvas4.save();
                                ImageReceiver imageReceiver22 = af2Var.z;
                                canvas4.scale(U12, U12, imageReceiver22.O0, imageReceiver22.r());
                                af2Var.z.setAlpha(progress32);
                                af2Var.z.g(canvas4);
                                canvas4.restore();
                                canvas4.drawCircle(-cm.M(z6 ? 35.0f : 22.0f), cm.M(9.0f), cm.M(11.0f), this.J);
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
                j6c.J2.setAlpha(i50);
                if (H4) {
                }
                rectF2 = rectF;
                i30 = 2;
                if (H4) {
                }
                if (bf2Var.B2()) {
                }
                if (this.C) {
                    j6c.Y1.setAlpha((int) ((255 - i28) * (j6c.Y1.getAlpha() / 255.0f)));
                }
                canvas4 = canvas;
                canvas4.drawLine(-cm.M(f6), cm.M(f8) + i47, f25 - cm.M(z6 ? 71.0f : 58.0f), cm.M(f8) + i47, j6c.Y1);
                if (H4) {
                }
                rectF = rectF2;
                i31 = i24;
                if (this.x) {
                }
                if (bf2Var.W5.T3()) {
                }
                if (this.C) {
                }
                float f4322 = -cm.M(z6 ? 35.0f : 22.0f);
                float M2322 = cm.M(9.0f);
                float M2422 = cm.M(z5 ? 8.0f : 8.5f);
                if (z5) {
                }
                int M2522 = cm.M(z5 ? 8.0f : 8.5f);
                i32 = j6c.e7;
                if (bf2Var.W5.T3()) {
                }
                bf2Var.n7[i24].h(-1, bf2Var.W5.T3() ? j6c.kc : j6c.ie, i32);
                i33 = M2522 / 2;
                bf2Var.n7[i24].e((-cm.M(z6 ? 35.0f : 22.0f)) - i33, cm.M(9.0f) - i33, M2522, M2522);
                bf2Var.n7[i24].i(z5 ? cm.M(5.0f) : 0.0f);
                bf2Var.n7[i24].l(z5 ? 19.0f : 20.0f);
                bf2Var.n7[i24].a(canvas3);
                if (af2Var.t != null) {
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
            af2 af2Var2 = (af2) y40.g(1, arrayList5);
            int i57 = af2Var2.b;
            int i58 = af2Var2.c;
            if (af2Var2.A != null) {
                i57 = cm.X1(if2Var.L1, af2Var2.C, i57);
                i58 = cm.X1(if2Var.L1, af2Var2.D, i58);
            }
            i14 = bf2Var.tb + i57 + i58;
        }
        if (this.s) {
            i15 = if2Var.V2 ? cm.X1(if2Var.L1, if2Var.X2, bf2Var.T1) : bf2Var.T1;
        } else {
            i15 = 0;
        }
        if (!this.s || this.l == null) {
            i16 = i56;
            i17 = i55;
        } else {
            int M26 = cm.M(f8) + i14;
            int M27 = cm.M(44.33f);
            kw8 kw8Var = this.l;
            TLRPC.Poll poll6 = bf2Var.p5;
            kw8Var.e(((poll6 == null || poll6.public_voters || poll6.multiple_choice) ? j6c.C2 : j6c.z2).getColor());
            i16 = i56;
            i17 = i55;
            this.l.setBounds(i16, M26, i17, M27 + M26);
            this.l.draw(canvas4);
            if (bf2Var.rb != null) {
                canvas4.save();
                canvas4.translate(i16, M26);
                bf2Var.rb.g1(bf2Var);
                canvas4.restore();
            }
            if ((!bf2Var.c5 && !bf2Var.d5 && !bf2Var.e5) || z7 || this.C) {
                int color4 = j6c.Y1.getColor();
                if (bf2Var.B2()) {
                    j6c.Y1.setColor(bf2Var.b2(bf2Var.W5.T3() ? j6c.mc : j6c.ke));
                } else {
                    j6c.Y1.setColor(bf2Var.b2(bf2Var.W5.T3() ? j6c.lc : j6c.je));
                }
                if (this.C && !z7) {
                    j6c.Y1.setAlpha((int) ((255 - i53) * (j6c.Y1.getAlpha() / 255.0f)));
                }
                float f45 = M26 + i15;
                canvas4.drawLine((f44 + cm.M(35.0f)) - cm.M(f6), f45, ((f44 + cm.M(35.0f)) + f25) - cm.M(58.0f), f45, j6c.Y1);
                j6c.Y1.setColor(color4);
            }
        }
        if (this.s) {
            i14 += i15;
        }
        ox8 ox8Var2 = this.k;
        float b = ox8Var2 != null ? ox8Var2.b() : 0.0f;
        float f46 = (H4 || (joVar = bf2Var.F3) == null || !joVar.isVisible()) ? 0.0f : 1.0f;
        boolean z11 = bf2Var.x2;
        float f47 = z11 ? 1.0f : 0.0f;
        if (z11) {
            int M28 = cm.M((bf2Var.W5.T3() || bf2Var.I6 || bf2Var.M) ? f6 : 8.0f) + bf2Var.getCurrentBackgroundLeft();
            int M29 = cm.M(f8) + i14;
            if (bf2Var.W5.T3()) {
                j6c.G2.setColor(bf2Var.b2(j6c.Ib));
            } else {
                j6c.G2.setColor(bf2Var.b2(j6c.vd));
            }
            f10 = b;
            bf2Var.P2.set(M28, M29, bf2Var.G2 + M28, cm.M(44.0f) + M29);
            Drawable drawable3 = drawableArr[0];
            if (drawable3 != null && iArr[0] == i54) {
                drawable3.setBounds(M28 - cm.M(this.b ? 6.0f : 0.0f), M29, bf2Var.G2 + M28, cm.M(44.0f) + M29);
                drawableArr[0].draw(canvas4);
            }
            if (bf2Var.W5.X3() && (ox8Var = this.k) != null) {
                ox8Var.c(bf2Var.b2(bf2Var.W5.T3() ? j6c.Ib : j6c.vd));
                this.k.setBounds(i16, M29, i17, cm.M(44.0f) + M29);
                this.k.d((-cm.M(7.0f)) * f46);
                this.k.draw(canvas4);
            } else if (bf2Var.u2 != null) {
                canvas4.save();
                canvas4.translate(M28 + bf2Var.E2, cm.M(14.5f) + M29);
                bf2Var.u2.draw(canvas4);
                canvas4.restore();
            }
        } else {
            f10 = b;
            if (bf2Var.E3 != null) {
                float M30 = ((1.0f - f46) * cm.M(6.0f)) + cm.M(25.0f) + i14;
                canvas4.save();
                if (if2Var.x0) {
                    canvas4.translate(((bf2Var.getBackgroundDrawableRight() + if2Var.i0) + (bf2Var.getBackgroundDrawableLeft() + if2Var.h0)) / f6, M30);
                } else {
                    canvas4.translate((bf2Var.getBackgroundDrawableRight() + bf2Var.getBackgroundDrawableLeft()) / f6, M30);
                }
                bf2Var.E3.setBounds(-1, -1, 1, 1);
                jo joVar2 = bf2Var.E3;
                TLRPC.Poll poll7 = bf2Var.p5;
                joVar2.u(((poll7 == null || poll7.public_voters || poll7.multiple_choice) ? j6c.C2 : j6c.z2).getColor());
                bf2Var.E3.draw(canvas4);
                canvas4.restore();
            }
        }
        if (H4 || bf2Var.F3 == null) {
            f11 = 1.0f;
        } else {
            float M31 = (cm.M(3.0f) * f47) + nk4.z(1.0f, f46, cm.M(6.0f), cm.M(41.0f) + i14);
            canvas4.save();
            if (if2Var.x0) {
                canvas4.translate(((bf2Var.getBackgroundDrawableRight() + if2Var.i0) + (bf2Var.getBackgroundDrawableLeft() + if2Var.h0)) / f6, M31);
            } else {
                canvas4.translate((i16 + i17) / f6, M31);
            }
            bf2Var.F3.setBounds(-1, -1, 1, 1);
            jo joVar3 = bf2Var.F3;
            TLRPC.Poll poll8 = bf2Var.p5;
            joVar3.u(((poll8 == null || poll8.public_voters || poll8.multiple_choice) ? j6c.C2 : j6c.z2).getColor());
            f11 = 1.0f;
            rw3.b(canvas4, bf2Var.F3, 1.0f - f10);
            canvas4.restore();
        }
        j(j7);
        canvas4.restore();
        if (f10 >= f11) {
            bf2Var.Y(true);
        }
        mh9 mh9Var = bf2Var.u3;
        if (mh9Var != null) {
            if ((mh9Var.e || mh9Var.f) && (sf7Var = bf2Var.T6) != null) {
                canvas4.save();
                canvas4.clipPath(sf7Var.o());
                Paint paint6 = bf2Var.u3.i;
                ug7 ug7Var2 = bf2Var.W5;
                int b24 = bf2Var.b2((ug7Var2 == null || !ug7Var2.T3() || bf2Var.W5.t1) ? j6c.Fd : j6c.Lb);
                j6c.h1();
                paint6.setColor(j6c.p1(0.2f, b24));
                bf2Var.u3.c(canvas4, bf2Var.r0, bf2Var.x0, sf7Var.getBounds(), bf2Var.R1(true));
                canvas.restore();
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((af2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        kw8 kw8Var = this.l;
        if (kw8Var != null) {
            kw8Var.a.setState(StateSet.NOTHING);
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
    public final void i(ug7 ug7Var, boolean z) {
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
        wk9 wk9Var;
        int i2;
        int i3;
        boolean z10;
        CharSequence charSequence2;
        int i4;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        af2 af2Var;
        Boolean bool;
        w2a V;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i7;
        wk9 wk9Var2;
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
        af2 af2Var2;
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
        ync yncVar;
        TLRPC.PollResults pollResults;
        CharSequence ellipsize;
        jo joVar;
        int currentTime;
        int i15;
        TLRPC.Message message2;
        ync yncVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i16;
        boolean z17;
        int i17;
        ug7 ug7Var2 = ug7Var;
        bf2 bf2Var = this.a;
        wk9 wk9Var3 = bf2Var.R;
        ArrayList arrayList5 = bf2Var.W4;
        int i18 = bf2Var.g6;
        if (bf2Var.s5 == null) {
            bf2Var.s5 = new obc();
        }
        bf2Var.e5 = false;
        bf2Var.A0(0);
        bf2Var.D9 = true;
        bf2Var.N9 = !bf2Var.A6;
        bf2Var.R1 = false;
        int min = Math.min(cm.M(500.0f), ug7Var2.m1());
        bf2Var.j7 = cm.M(31.0f) + min;
        TLRPC.MessageMedia o1 = ug7.o1(ug7Var2.k);
        boolean z18 = o1 instanceof TLRPC.TL_messageMediaPoll;
        if (z18) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) o1;
            TLRPC.Poll poll = tL_messageMediaPoll.poll;
            boolean z19 = poll.quiz;
            z5 = poll.public_voters;
            boolean z20 = poll.multiple_choice;
            int i19 = tL_messageMediaPoll.results.total_voters;
            this.H = poll.close_date - ConnectionsManager.getInstance(i18).getCurrentTime() < 60 ? 0.0f : 1.0f;
            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
            boolean z21 = poll2.closed;
            bf2Var.d5 = z21;
            z2 = z18;
            bf2Var.e5 = ug7Var2.M0;
            this.v = poll2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = poll2.question;
            if (z21) {
                L02 = on6.L0(2131750649);
            } else {
                boolean z22 = poll2.quiz;
                boolean z23 = poll2.public_voters;
                L02 = z22 ? on6.L0(z23 ? 2131746051 : 2131754233) : z23 ? on6.L0(2131746194) : on6.L0(2131754234);
            }
            L0 = L02;
            bf2Var.p5 = tL_messageMediaPoll.poll;
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            bf2Var.q5 = pollResults2.results;
            bf2Var.r5 = pollResults2.total_voters;
            CharSequence charSequence6 = ug7Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(pollResults2.solution)) {
                ug7Var2.l0();
                this.d = ug7Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = bf2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = bf2Var.j7 - cm.M(38.0f);
                this.e = M2 - cm.M(18.0f);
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
                        this.n = new ax8(i18, bf2Var, bf2Var.pc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                    }
                    z17 = z19;
                    i17 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(ug7Var2, tL_messageMediaPoll.results.solution_media, ug7Var, i17, ww8.c(-3, ug7Var2.k), !z);
                    ax8 ax8Var = this.n;
                    if (ax8Var.W) {
                        this.f = ax8Var.h(i17);
                    }
                    if (bf2Var.R0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(on6.L0(2131746052), j6c.S2, min - cm.M(30.0f), TextUtils.TruncateAt.END), j6c.S2, min - cm.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                sg7 sg7Var = new sg7(ug7Var2, this.d, j6c.U2, i17 - cm.M(11.0f));
                bf2Var.w3 = sg7Var;
                int M3 = cm.M(37.0f) + sg7Var.b();
                int i20 = this.f;
                this.g = M3 + (i20 > 0 ? i20 + cm.M(14.0f) : 0);
                z3 = false;
                bf2Var.db = cn.update(0, (View) bf2Var, false, bf2Var.db, (ArrayList<rg7>) bf2Var.w3.f);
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
            bf2Var.d5 = false;
            this.v = false;
            TLRPC.TodoList todoList = ((TLRPC.TL_messageMediaToDo) o1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = todoList.title;
            L0 = on6.L0((!todoList.others_can_complete || ug7Var2.A0() == ztc.h(i18).e()) ? 2131748143 : 2131748270);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (ug7Var2.L2 && (message2 = ug7Var2.k) != null && (yncVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = yncVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        bf2Var.c5 = ug7Var2.a5();
        this.w = ug7Var2.J2();
        float f4 = f;
        this.x = dfe.a(by8.a(ug7Var2), 7);
        if (bf2Var.c5) {
            ug7Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = m14.l(new SpannableStringBuilder(tL_textWithEntities.text), j6c.I2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable H5 = ug7.H5(l, arrayList6, j6c.I2.getFontMetricsInt(), true);
            ug7.a(H5, tL_textWithEntities.entities, bf2Var.W5.T3());
            charSequence = H5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, j6c.I2, (cm.M(2.0f) + min) - (bf2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        bf2Var.r2 = staticLayout;
        bf2Var.cb = cn.update(0, (View) bf2Var, false, bf2Var.cb, staticLayout);
        StaticLayout staticLayout2 = bf2Var.r2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i21 = 0; i21 < lineCount; i21++) {
                f2 = 0.0f;
                if (bf2Var.r2.getLineLeft(i21) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, j6c.N2, min, truncateAt), j6c.N2, (cm.M(2.0f) + min) - (bf2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        bf2Var.k3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = on6.a0;
            if (!z8) {
                i15 = 0;
                if (z25) {
                    bf2Var.m3 = -((int) Math.ceil(bf2Var.k3.getLineLeft(0)));
                }
                bf2Var.m3 = i15;
            } else if (z25) {
                i15 = 0;
                bf2Var.m3 = i15;
            } else {
                bf2Var.m3 = (int) Math.ceil(r7 - bf2Var.k3.getLineWidth(0));
            }
        }
        int M4 = min - cm.M(ug7Var2.T3() ? 28.0f : 8.0f);
        float f5 = f2;
        if (bf2Var.p6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? j6c.C2 : j6c.z2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) o1;
                ellipsize = (bf2Var.W5.T3() || bf2Var.W5.A0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? on6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(ug7.z0(tL_messageMediaToDo2))) : on6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(ug7.z0(tL_messageMediaToDo2)), gl3.k(ztc.w0, bf2Var.W5.a1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? on6.L0(2131747739) : on6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? on6.L0(2131747740) : on6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!bf2Var.d5 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) o1;
                int i22 = tL_messageMediaPoll2.poll.close_date;
                if (i22 > 0 && (currentTime = i22 - ConnectionsManager.getInstance(i18).getCurrentTime()) > 0) {
                    TLRPC.Poll poll3 = tL_messageMediaPoll2.poll;
                    boolean z26 = poll3.hide_results_until_close && !poll3.creator;
                    x13 x13Var = this.j;
                    if (x13Var == null) {
                        x13Var = new x13(new t61((byte) 3, this, z26));
                        this.j = x13Var;
                    }
                    z9 = z5;
                    x13Var.a(currentTime);
                    jo joVar2 = bf2Var.F3;
                    if (joVar2 == null) {
                        jo joVar3 = new jo(false, true, true);
                        bf2Var.F3 = joVar3;
                        joVar3.setCallback(bf2Var);
                        joVar2 = bf2Var.F3;
                        joVar2.b = 17;
                        joVar2.N = cm.q.x;
                    }
                    joVar2.w(cm.M(11.0f));
                    bf2Var.F3.u(((z9 || z6) ? j6c.C2 : j6c.z2).getColor());
                    bf2Var.F3.t(on6.M(currentTime, z26), !z, true);
                    joVar = bf2Var.E3;
                    if (joVar == null) {
                        jo joVar4 = new jo(false, true, true);
                        bf2Var.E3 = joVar4;
                        joVar4.setCallback(bf2Var);
                        joVar = bf2Var.E3;
                        joVar.b = 17;
                        joVar.N = cm.q.x;
                    }
                    joVar.w(cm.M(13.0f));
                    bf2Var.E3.u(((!z9 || z6) ? j6c.C2 : j6c.z2).getColor());
                    bf2Var.E3.t(ellipsize, !z, true);
                    bf2Var.D3 = null;
                }
            }
            z9 = z5;
            x13 x13Var2 = this.j;
            if (x13Var2 != null) {
                x13Var2.b();
            }
            bf2Var.F3 = null;
            joVar = bf2Var.E3;
            if (joVar == null) {
            }
            joVar.w(cm.M(13.0f));
            bf2Var.E3.u(((!z9 || z6) ? j6c.C2 : j6c.z2).getColor());
            bf2Var.E3.t(ellipsize, !z, true);
            bf2Var.D3 = null;
        }
        bf2Var.c3(ug7Var2);
        e(z24 ? 30 : ep7.s1(i18).q4.U.f());
        if (!z2 || (pollResults = ((TLRPC.TL_messageMediaPoll) o1).results) == null) {
            fe0 fe0Var = this.I;
            if (fe0Var != null) {
                fe0Var.d(null, false);
            }
        } else {
            fe0 fe0Var2 = this.I;
            if (fe0Var2 != null) {
                fe0Var2.d(pollResults.recent_voters, !z);
            }
        }
        if (!this.B && bf2Var.f5 && bf2Var.g5) {
            try {
                bf2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = bf2Var.R0 && (bf2Var.f5 || bf2Var.h5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = bf2Var.V4;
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
                af2 af2Var3 = (af2) obj5;
                af2Var3.b();
                bf2 bf2Var2 = af2Var3.E;
                cn.release(bf2Var2, af2Var3.r);
                af2Var3.r = null;
                cn.release(bf2Var2, af2Var3.B);
                af2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = bf2Var.R0 && (bf2Var.c5 || bf2Var.d5 || bf2Var.e5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    af2 af2Var4 = (af2) arrayList2.get(i24);
                    int i25 = af2Var4.f;
                    af2Var4.d = (int) Math.ceil(((af2Var4.d - i25) * this.r) + i25);
                    float f7 = af2Var4.h;
                    af2Var4.g = ((af2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            bf2Var.f5 = false;
            bf2Var.j5 = -1;
            noa B = noa.B(i18);
            ug7 ug7Var3 = bf2Var.W5;
            bArr = ug7Var3 == null ? null : (byte[]) B.w.get("poll_" + ug7Var3.E1());
        }
        int i26 = ug7Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = bf2Var.r2;
        int height = i26 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i27 = 100;
        if (z2) {
            bf2Var.z1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) o1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    ax8 ax8Var2 = new ax8(i18, bf2Var, bf2Var.pc, false);
                    this.m = ax8Var2;
                    ax8Var2.b.r0(bf2Var.W0);
                }
                int M5 = ((bf2Var.j7 - cm.M(13.0f)) - cm.M(2.0f)) - cm.M(2.0f);
                arrayList3 = arrayList2;
                wk9Var = wk9Var3;
                i2 = min;
                obj3 = cn.class;
                obj4 = j14.class;
                this.m.o(ug7Var2, tL_messageMediaPoll3.attached_media, ug7Var, M5, ww8.c(-2, ug7Var2.k), !z);
                ax8 ax8Var3 = this.m;
                if (ax8Var3.W) {
                    this.o = M5;
                    int h = ax8Var3.h(M5);
                    this.p = h;
                    int M6 = cm.M(4.0f) + cm.M(4.0f) + h;
                    this.q = M6;
                    height += M6;
                }
                if (bf2Var.R0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                wk9Var = wk9Var3;
                i2 = min;
                obj3 = cn.class;
                obj4 = j14.class;
            }
            vbc.b(tL_messageMediaPoll3.poll, ztc.h(i18).e());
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
                ug7 ug7Var4 = bf2Var.W5;
                int i33 = i29;
                if (!ug7Var4.L2 || (message = ug7Var4.k) == null || (yncVar = message.translatedPoll) == null) {
                    i8 = i30;
                } else {
                    ArrayList arrayList11 = yncVar.b;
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
                CharSequence n = m14.n(new SpannableStringBuilder(pollAnswer.text.text), j6c.I2.getFontMetricsInt(), false, null, 0, 1.0f, i36);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable I5 = ug7.I5(n, arrayList13, j6c.J2.getFontMetricsInt(), true, 1.2f, i36);
                    z12 = z11;
                    ug7.a(I5, pollAnswer.text.entities, bf2Var.W5.T3());
                    charSequence4 = I5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = ((cn[]) spannable.getSpans(0, charSequence5.length(), obj3)).length + ((j14[]) spannable.getSpans(0, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = 0;
                }
                i31 = i36 + i9;
                if (arrayList != null) {
                    for (int i37 = 0; i37 < arrayList.size(); i37++) {
                        TLRPC.PollAnswer pollAnswer4 = ((af2) arrayList.get(i37)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((af2) arrayList.get(i37)).s.option, pollAnswer.option))) {
                            af2Var2 = (af2) arrayList.get(i37);
                            break;
                        }
                    }
                }
                af2Var2 = null;
                af2 af2Var5 = new af2(bf2Var);
                if (af2Var2 != null) {
                    af2Var5.v = af2Var2.v;
                    af2Var5.w = af2Var2.w;
                    af2Var5.x = af2Var2.x;
                    af2Var2.x = null;
                } else {
                    int b2 = bf2Var.b2(j6c.c6);
                    af2Var5.v = b2;
                    af2Var5.w = j6c.V(b2, 0, 0);
                }
                if (af2Var5.x == null) {
                    af2Var5.x = new yw8(i18, bf2Var);
                }
                String c = ww8.c(pollAnswer.unshuffled_index, ug7Var2.k);
                yw8 yw8Var = af2Var5.x;
                yw8Var.f = this.u;
                af2 af2Var6 = af2Var2;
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
                ug7Var2 = ug7Var;
                yw8Var.g(ug7Var2, pollAnswer.media, ug7Var, c, !z);
                if (bf2Var.R0) {
                    af2Var5.a();
                }
                af2Var5.w.setCallback(bf2Var);
                af2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, j6c.J2, i2 - cm.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                af2Var5.p = staticLayout5;
                af2Var5.o = false;
                af2Var5.r = cn.update(0, (View) bf2Var, false, af2Var5.r, staticLayout5);
                af2Var5.b = cm.M(52.0f) + i39;
                af2Var5.c = af2Var5.p.getHeight();
                af2Var5.u = z29;
                if (af2Var6 != null && af2Var6.u != z29) {
                    StaticLayout staticLayout6 = af2Var6.p;
                    af2Var5.A = staticLayout6;
                    af2Var5.B = cn.update(0, (View) bf2Var, false, af2Var5.B, staticLayout6);
                    af2Var5.C = af2Var6.b;
                    af2Var5.D = af2Var6.c;
                }
                arrayList5.add(af2Var5);
                arrayList8.add(af2Var5);
                int w = le9.w(26.66f, af2Var5.c, i39);
                int lineCount2 = af2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? af2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && af2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - cm.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i41 = 0;
                    while (i41 < size6) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll3.results.results.get(i41);
                        int i42 = w;
                        int i43 = size6;
                        if (Arrays.equals(af2Var5.s.option, pollAnswerVoters.option)) {
                            yw8 yw8Var2 = af2Var5.x;
                            if (yw8Var2 != null) {
                                boolean z31 = !bf2Var.p6 && (bf2Var.c5 || bf2Var.e5 || bf2Var.d5 || (this.x && (!this.v || this.w)));
                                yw8Var2.H.a(z31, (af2Var6 == null || z) ? false : true);
                                yw8 yw8Var3 = af2Var5.x;
                                int i44 = pollAnswerVoters.voters;
                                if (af2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                yw8Var3.j(i44, z16);
                                af2Var5.x.h(pollAnswerVoters.recent_voters, (af2Var6 == null || z) ? false : true);
                                float e = af2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) cm.M(10.0f)) > e;
                                af2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i12 = i42;
                                } else {
                                    af2Var5.c = cm.M(22.0f) + af2Var5.c;
                                    i12 = cm.M(22.0f) + i42;
                                }
                                z14 = true;
                            } else {
                                i12 = i42;
                                z14 = false;
                            }
                            af2Var5.i = pollAnswerVoters.chosen;
                            int i45 = pollAnswerVoters.voters;
                            af2Var5.j = i45;
                            af2Var5.l = pollAnswerVoters.correct;
                            if ((bf2Var.c5 || bf2Var.d5 || bf2Var.e5 || (this.x && (!this.v || this.w))) && (i13 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = dff.a(i45 / i13, f3, f4) * 100.0f;
                                i14 = (int) a;
                                af2Var5.d = i14;
                                af2Var5.e = a - i14;
                            } else {
                                f3 = f5;
                                af2Var5.d = 0;
                                af2Var5.e = f3;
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
                                af2Var5.x.H.a(false, (af2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i46 = 0;
                                while (i46 < size7) {
                                    arrayList4 = arrayList3;
                                    af2 af2Var7 = (af2) arrayList4.get(i46);
                                    if (Arrays.equals(af2Var5.s.option, af2Var7.s.option)) {
                                        af2Var5.f = af2Var7.d;
                                        af2Var5.h = af2Var7.g;
                                        af2Var5.k = af2Var7.i;
                                        break;
                                    }
                                    i46++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = af2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i11 = i33;
                                        bf2Var.j5 = i11;
                                        bf2Var.f5 = true;
                                        bf2Var.g5 = true;
                                        bArr3 = null;
                                    } else {
                                        i11 = i33;
                                    }
                                    if (bf2Var.c5 || this.w || !this.v) {
                                        contains = bf2Var.W5.x1.contains(af2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = bf2Var.n7;
                                        if (contains) {
                                            checkBoxBaseArr[i11].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i11].g(false, false);
                                        }
                                    } else {
                                        bf2Var.n7[i11].g(af2Var5.i, false);
                                    }
                                    bf2Var.n7[i11].e = 0.85f;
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
                            if (bf2Var.c5) {
                            }
                            contains = bf2Var.W5.x1.contains(af2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = bf2Var.n7;
                            if (contains) {
                            }
                            bf2Var.n7[i11].e = 0.85f;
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
                if (bf2Var.c5) {
                }
                contains = bf2Var.W5.x1.contains(af2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = bf2Var.n7;
                if (contains) {
                }
                bf2Var.n7[i11].e = 0.85f;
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
            ve2 ve2Var = bf2Var.rb;
            if (ve2Var == null || !ve2Var.Z() || !tL_messageMediaPoll3.poll.open_answers || bf2Var.d5 || ug7Var2.r1 || ug7Var2.o3() || tL_messageMediaPoll3.poll.answers.size() >= ep7.s1(i47).q4.U.f()) {
                height = i48;
            } else {
                if (this.l == null) {
                    kw8 kw8Var = new kw8(bf2Var.getContext(), bf2Var.pc);
                    this.l = kw8Var;
                    kw8Var.setCallback(bf2Var);
                    kw8Var.a.setCallback(bf2Var);
                }
                this.s = true;
                ve2 ve2Var2 = bf2Var.rb;
                int R = ve2Var2 != null ? ve2Var2.R(bf2Var) : 0;
                boolean z33 = R > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(cm.M(44.33f), R);
                bf2Var.T1 = max;
                height = i48 + max;
            }
            int size8 = arrayList16.size();
            int i49 = 0;
            while (i49 < size8) {
                Object obj9 = arrayList16.get(i49);
                i49++;
                af2 af2Var8 = (af2) obj9;
                af2Var8.b();
                af2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i27;
        } else {
            Object obj10 = cn.class;
            Object obj11 = j14.class;
            wk9Var = wk9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (o1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) o1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i50 = height;
                int i51 = 0;
                int i52 = 0;
                while (i51 < size9) {
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo3.todo.list.get(i51);
                    int i53 = i52;
                    CharSequence n2 = m14.n(new SpannableStringBuilder(todoItem.title.text), j6c.I2.getFontMetricsInt(), false, null, 0, 1.0f, i53);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = todoItem.title.entities;
                    if (arrayList18 != null) {
                        Spannable I52 = ug7.I5(n2, arrayList18, j6c.J2.getFontMetricsInt(), true, 1.2f, i53);
                        ug7.a(I52, todoItem.title.entities, bf2Var.W5.T3());
                        charSequence2 = I52;
                    } else {
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i4 = size9;
                        i5 = i51;
                        obj = obj10;
                        i6 = ((cn[]) spannable2.getSpans(0, charSequence2.length(), obj)).length + ((j14[]) spannable2.getSpans(0, charSequence2.length(), obj2)).length;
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
                            af2Var = (af2) arrayList17.get(i54);
                            TLRPC.TodoItem todoItem2 = af2Var.t;
                            if (todoItem2 == todoItem || (todoItem2 != null && todoItem2.id == todoItem.id)) {
                                break;
                            }
                        }
                    }
                    af2Var = null;
                    Boolean E = noa.B(i18).E(ug7Var2, todoItem);
                    af2 af2Var9 = new af2(bf2Var);
                    af2Var9.q = af2Var != null ? af2Var.q : null;
                    if (af2Var != null) {
                        af2Var9.v = af2Var.v;
                        V = af2Var.w;
                        af2Var9.w = V;
                        bool = E;
                    } else {
                        int b22 = bf2Var.b2(j6c.c6);
                        af2Var9.v = b22;
                        bool = E;
                        V = j6c.V(b22, 0, 0);
                        af2Var9.w = V;
                    }
                    V.setCallback(bf2Var);
                    if (af2Var != null) {
                        af2Var9.y = af2Var.y;
                        af2Var9.z = af2Var.z;
                        af2Var.y = null;
                        af2Var.z = null;
                    }
                    if (af2Var9.y == null) {
                        af2Var9.y = new ld0();
                    }
                    if (af2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(bf2Var);
                        af2Var9.z = imageReceiver;
                        imageReceiver.p0(cm.M(20.0f));
                    }
                    if (bf2Var.R0) {
                        af2Var9.a();
                    }
                    af2Var9.i = false;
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
                                af2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject b23 = ep7.s1(i18).b2(gl3.n(todoCompletion2.completed_by));
                                af2Var9.y.k(b23);
                                af2Var9.z.S(b23, af2Var9.y);
                                af2Var9.q = new y2c(gl3.l(b23), 12.0f);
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
                        af2Var9.i = bool.booleanValue();
                    }
                    if (!af2Var9.i || ug7Var2.q()) {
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
                    af2Var9.t = todoItem;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, j6c.J2, i2 - cm.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    af2Var9.p = staticLayout7;
                    af2Var9.r = cn.update(0, (View) bf2Var, false, af2Var9.r, staticLayout7);
                    af2Var9.b = cm.M(52.0f) + i50;
                    af2Var9.c = af2Var9.p.getHeight();
                    af2Var9.u = false;
                    if (af2Var != null && af2Var.u) {
                        StaticLayout staticLayout8 = af2Var.p;
                        af2Var9.A = staticLayout8;
                        af2Var9.B = cn.update(0, (View) bf2Var, false, af2Var9.B, staticLayout8);
                        af2Var9.C = af2Var.b;
                        af2Var9.D = af2Var.c;
                    }
                    arrayList5.add(af2Var9);
                    arrayList8.add(af2Var9);
                    i50 = le9.w(26.66f, af2Var9.c, i50);
                    bf2Var.n7[i5].g(af2Var9.i, !z);
                    bf2Var.n7[i5].e = 1.0f;
                    i51 = i5 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i4;
                }
                int size11 = arrayList17.size();
                int i58 = 0;
                while (i58 < size11) {
                    Object obj12 = arrayList17.get(i58);
                    i58++;
                    af2 af2Var10 = (af2) obj12;
                    ImageReceiver imageReceiver2 = af2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.J();
                        af2Var10.z = null;
                    }
                }
                height = i50;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = bf2Var.j7 - cm.M(76.0f);
        int size12 = arrayList5.size();
        for (int i59 = 0; i59 < size12; i59++) {
            ((af2) arrayList5.get(i59)).g = Math.max(cm.M(5.0f) / M8, r6.d / 100.0f);
        }
        bf2Var.setMessageObjectInternal(ug7Var2);
        this.b = false;
        if (!bf2Var.p6 || bf2Var.x2) {
            this.b = true;
            M = cm.M(13.0f) + height;
        } else {
            M = height - cm.M(10.0f);
        }
        int M9 = cm.M(73.0f);
        int i60 = bf2Var.tb;
        bf2Var.y0 = M9 + i60 + M;
        if (bf2Var.L) {
            bf2Var.tb = i60 - cm.M(1.0f);
        }
        bf2Var.H2 = false;
        if (z9 || z6) {
            int i61 = 0;
            int i62 = 0;
            i7 = 3;
            while (i61 < 3) {
                i62 = Math.max(i62, (int) Math.ceil(j6c.G2.measureText(i61 == 0 ? on6.L0(2131746716) : i61 == 1 ? on6.L0(2131746762) : on6.L0(2131747740))));
                i61++;
            }
            int extraTimeX = bf2Var.getExtraTimeX() + bf2Var.V9 + (ug7Var2.T3() ? cm.M(20.0f) : 0);
            wk9Var.getClass();
            wk9Var2 = wk9Var;
            if (wk9Var2.p && !bf2Var.z2() && extraTimeX >= ((bf2Var.j7 - cm.M(76.0f)) - i62) / 2) {
                bf2Var.y0 = cm.M(18.0f) + bf2Var.y0;
                bf2Var.H2 = true;
            }
        } else {
            wk9Var2 = wk9Var;
            i7 = 3;
        }
        wk9Var2.getClass();
        if (wk9Var2.p) {
            return;
        }
        wk9Var2.o(i2, i7);
        bf2Var.y0 = le9.w(12.0f, wk9Var2.m, bf2Var.y0);
        int extraTimeX2 = bf2Var.getExtraTimeX() + bf2Var.V9 + (ug7Var2.T3() ? cm.M(20.0f) : 0);
        if (bf2Var.z2() || extraTimeX2 < (bf2Var.j7 - cm.M(24.0f)) - wk9Var2.r) {
            return;
        }
        bf2Var.y0 = cm.M(16.0f) + bf2Var.y0;
        wk9Var2.k -= cm.M(16.0f);
    }

    public final void j(long j) {
        fe0 fe0Var;
        ug7 ug7Var;
        bf2 bf2Var = this.a;
        ArrayList arrayList = bf2Var.W4;
        if (bf2Var.f5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = bf2Var.n5 + j;
            bf2Var.n5 = f;
            if (f >= 500.0f) {
                bf2Var.n5 = 500.0f;
                f = 500.0f;
            }
            if (bf2Var.m5) {
                bf2Var.k5 = (cm.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                bf2Var.k5 = 4.0f - ((1.0f - cm.F.getInterpolation(f / 500.0f)) * (bf2Var.l5 ? 360 : v18.s4));
            }
            if (bf2Var.n5 == 500.0f) {
                boolean z = bf2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    bf2Var.k5 = -266.0f;
                }
                bf2Var.m5 = !z;
                if (bf2Var.l5) {
                    bf2Var.l5 = false;
                }
                bf2Var.n5 = 0.0f;
            }
            bf2Var.invalidate();
        }
        if (!bf2Var.x5 || ((ug7Var = bf2Var.W5) != null && ug7Var.L0)) {
            float f2 = bf2Var.y5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                bf2Var.y5 = f3;
                if (f3 < 0.0f) {
                    bf2Var.y5 = 0.0f;
                }
                bf2Var.invalidate();
            }
        } else {
            float f4 = bf2Var.y5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                bf2Var.y5 = f5;
                if (f5 > 1.0f) {
                    bf2Var.y5 = 1.0f;
                }
                bf2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = bf2Var.X4 + j;
            bf2Var.X4 = f6;
            if (f6 >= 300.0f) {
                bf2Var.X4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = cm.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                bf2Var.f5 = false;
                if (bf2Var.h5 && bf2Var.i5 && (fe0Var = this.I) != null) {
                    fe0Var.d(null, false);
                }
                bf2Var.h5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((af2) arrayList.get(i)).k = false;
                }
            }
            bf2Var.invalidate();
        }
    }
}
