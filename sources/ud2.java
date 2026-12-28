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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ud2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ke0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final od2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public wz2 j;
    public mq8 k;
    public ip8 l;
    public yp8 m;
    public yp8 n;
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

    public ud2(od2 od2Var) {
        this.a = od2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new ua((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            md2 md2Var = (md2) arrayList.get(i2);
            int i3 = md2Var.d;
            if (i3 > 0) {
                md2Var.d = i3 + 1;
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
        nn nnVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        ij9 ij9Var;
        od2 od2Var = this.a;
        hd6 hd6Var = od2Var.A4;
        vd2 vd2Var = od2Var.Hb;
        if ((this.d instanceof Spannable) && od2Var.w3 != null && od2Var.z4 == -1 && !od2Var.Dc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (od2Var.B4 == 1 || od2Var.y4 != null))) {
                int x = (int) motionEvent.getX();
                int T1 = (int) od2Var.T1(motionEvent);
                float f2 = x;
                float f3 = od2Var.A5;
                if (f2 >= f3) {
                    float f4 = T1;
                    float f5 = od2Var.B5;
                    if (f4 >= f5) {
                        ua7 ua7Var = od2Var.w3;
                        if (f2 <= f3 + ua7Var.c && f4 <= f5 + ua7Var.c(vd2Var)) {
                            int i = (int) (f4 - od2Var.B5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < od2Var.w3.f.size() && ((ta7) od2Var.w3.f.get(i3)).r(od2Var.w3.f, vd2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                ta7 ta7Var = (ta7) od2Var.w3.f.get(i2);
                                float f6 = od2Var.A5;
                                if (ta7Var.n()) {
                                    try {
                                        f = od2Var.w3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        tg4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int r = (int) (i - ta7Var.r(od2Var.w3.f, vd2Var));
                                int lineForVertical = ta7Var.e.getLineForVertical(r);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = ta7Var.n + ta7Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = ta7Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + ta7Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, g3f.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nn.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof e3f) || e3f.h) && !nm.E1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof nn) {
                                                nn nnVar2 = od2Var.w4;
                                                if (nnVar2 == null || nnVar2 != characterStyle2) {
                                                    od2Var.v3(1);
                                                    od2Var.w4 = (nn) characterStyleArr3[0];
                                                    od2Var.B4 = 1;
                                                }
                                            } else {
                                                ld6 ld6Var = od2Var.x4;
                                                if (ld6Var == null || ld6Var.i != characterStyle2) {
                                                    hd6Var.l(ld6Var, true);
                                                    float[] fArr = od2.Ee;
                                                    ld6 ld6Var2 = new ld6(characterStyleArr3[0], od2Var.pc, f7, r, 0);
                                                    od2Var.x4 = ld6Var2;
                                                    ld6Var2.d(aje.u0(od2Var.W5.b4() ? aje.xc : aje.we, od2Var.pc));
                                                    if (ta7Var.M && (ij9Var = od2Var.v8) != null) {
                                                        od2Var.x4.d(aje.q1(aje.I.o() ? 0.13f : 0.1f, ij9Var.h()));
                                                    }
                                                    od2Var.C0 = i2;
                                                    od2Var.B0 = -1;
                                                    od2Var.B4 = 1;
                                                    try {
                                                        ad6 b = od2Var.x4.b();
                                                        int[] d2 = od2.d2(spannable, od2Var.x4.i);
                                                        int i6 = d2[0];
                                                        int i7 = ta7Var.n;
                                                        int i8 = i6 - i7;
                                                        d2[0] = i8;
                                                        d2[1] = d2[1] - i7;
                                                        b.d(ta7Var.e, i8, 0.0f);
                                                        ta7Var.e.getSelectionPath(d2[0], d2[1], b);
                                                        if (d2[1] >= ta7Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < od2Var.w3.f.size()) {
                                                                ta7 ta7Var2 = (ta7) od2Var.w3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = ta7Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, g3f.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        tg4.g(e, z4);
                                                                        hd6Var.a(od2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                        od2Var.Cc = z4;
                                                                        od2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = ta7Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                ld6 ld6Var3 = od2Var.x4;
                                                                if (characterStyle3 != ld6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                ad6 b2 = ld6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(ta7Var2.e, i5, ta7Var2.r(od2Var.w3.f, vd2Var) - ta7Var.r(od2Var.w3.f, vd2Var));
                                                                    int i12 = (d2[z3 ? 1 : 0] + ta7Var.n) - ta7Var2.n;
                                                                    ta7Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < ta7Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    tg4.g(e, z4);
                                                                    hd6Var.a(od2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                    od2Var.Cc = z4;
                                                                    od2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (d2[i5] <= ta7Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                ta7 ta7Var3 = (ta7) od2Var.w3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = ta7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, g3f.class);
                                                                } else {
                                                                    int i16 = ta7Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                ld6 ld6Var4 = od2Var.x4;
                                                                if (characterStyle4 != ld6Var4.i) {
                                                                    break;
                                                                }
                                                                ad6 b3 = ld6Var4.b();
                                                                i13 -= ta7Var3.w;
                                                                int i17 = d2[0];
                                                                int i18 = ta7Var.n;
                                                                int i19 = ta7Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (d2[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(ta7Var3.e, i20, i13);
                                                                ta7Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > ta7Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    hd6Var.a(od2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                    od2Var.Cc = z4;
                                                    od2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            od2Var.Cc = z4;
                                            od2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof nn) && (nnVar = od2Var.w4) == characterStyle5) {
                                            if (od2Var.rb.J1(nnVar)) {
                                                z = true;
                                                try {
                                                    od2Var.v3(1);
                                                    od2Var.w4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    tg4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            od2Var.v3(1);
                                            od2Var.w4 = null;
                                        } else {
                                            ld6 ld6Var5 = od2Var.x4;
                                            if (ld6Var5 != null && characterStyle5 == (characterStyle = ld6Var5.i)) {
                                                od2Var.rb.K(od2Var, characterStyle, false);
                                                od2Var.v3(1);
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
                od2Var.v3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                od2Var.y4 = null;
                od2Var.s3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        od2 od2Var = this.a;
        xa7 xa7Var = od2Var.W5;
        if (xa7Var != null) {
            TLRPC.MessageMedia r1 = xa7.r1(xa7Var);
            if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
                byte b = 0;
                if (od2Var.n7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), od2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = od2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                rjc rjcVar = tL_messageMediaPoll.results;
                boolean z3 = od2Var.c5;
                boolean z4 = (z3 || od2Var.d5 || !this.w || rjcVar == null || rjcVar.total_voters == 0 || !tL_messageMediaPoll.poll.creator) ? false : true;
                boolean z5 = (z3 || od2Var.d5 || this.x) ? false : true;
                ojc ojcVar = tL_messageMediaPoll.poll;
                boolean z6 = ojcVar.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = ki6.M0(2131746741, null);
                    b = 84;
                } else if (!z4 || (ojcVar.multiple_choice && z5 && z2)) {
                    if (ojcVar.multiple_choice && z5) {
                        charSequence = ki6.M0(2131746720, null);
                        b = 83;
                    } else if (!od2Var.p6 && z6 && ((z3 && (!this.v || this.w)) || (od2Var.d5 && rjcVar.total_voters != 0))) {
                        charSequence = ki6.a0(null, null, 2131746669, Integer.valueOf(rjcVar.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = ki6.a0(null, null, 2131746669, Integer.valueOf(rjcVar.total_voters));
                    b = 80;
                } else if (xa7Var.M0) {
                    charSequence = nm.K2(ki6.M0(2131746675, null), false, -nm.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = nm.I2(ki6.G(rjcVar.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        mq8 mq8Var = new mq8(od2Var, od2Var.pc);
                        this.k = mq8Var;
                        mq8Var.setCallback(od2Var);
                        mq8Var.a.setCallback(od2Var);
                        mq8Var.d.setCallback(od2Var);
                    }
                    od2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    od2Var.x2 = true;
                    od2Var.B2 = b;
                    od2Var.z0();
                }
                od2Var.Z(z);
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
        od2 od2Var;
        boolean z;
        hd2 hd2Var;
        int i;
        ip8 ip8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        od2 od2Var2 = this.a;
        hd6 hd6Var = od2Var2.A4;
        int[] iArr2 = od2Var2.Q2;
        int[] iArr3 = od2Var2.O2;
        Drawable[] drawableArr = od2Var2.M2;
        ArrayList arrayList = od2Var2.W4;
        xa7 xa7Var = od2Var2.W5;
        int i6 = 0;
        if (xa7Var.T == 0 && (((!od2Var2.f5 && !od2Var2.h5) || xa7Var.P4()) && !arrayList.isEmpty())) {
            xa7 xa7Var2 = od2Var2.W5;
            if (xa7Var2.D == 17 && xa7Var2.C4()) {
                int x = (int) motionEvent.getX();
                int T1 = (int) od2Var2.T1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((od2Var2.o5 == -1 && !od2Var2.w5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, T1);
                        return false;
                    }
                    if (od2Var2.z5 != -1) {
                        od2Var2.playSoundEffect(0);
                        if (od2Var2.W5 != null && (hd2Var = od2Var2.rb) != null && od2Var2.z5 == 0) {
                            hd2Var.l2(od2Var2);
                        }
                        od2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    if (od2Var2.E5) {
                        od2Var2.playSoundEffect(0);
                        od2Var2.H0();
                        od2Var2.E5 = false;
                        h();
                        return false;
                    }
                    if (od2Var2.w5) {
                        od2Var2.playSoundEffect(0);
                        od2Var2.H0();
                        od2Var2.w5 = false;
                        od2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    ld6 ld6Var = od2Var2.x4;
                    if (ld6Var != null) {
                        CharacterStyle characterStyle = ld6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            od2Var2.rb.K(od2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(od2Var2);
                        }
                        od2Var2.v3(4);
                        return false;
                    }
                    if (od2Var2.o5 == -1) {
                        return false;
                    }
                    od2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        md2 md2Var = (md2) arrayList.get(od2Var2.o5);
                        ImageReceiver imageReceiver = md2Var.x.c;
                        TLRPC.PollAnswer pollAnswer = md2Var.s;
                        TLRPC.MessageMedia messageMedia = pollAnswer.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = md2Var.s.unshuffled_index;
                        hd2 hd2Var2 = od2Var2.rb;
                        if (hd2Var2 != null) {
                            hd2Var2.r(od2Var2, pollAnswer, messageMedia, i7);
                        }
                    } else if (od2Var2.W5.r1) {
                        Toast.makeText(od2Var2.getContext(), ki6.M0(od2Var2.W5.P4() ? 2131748132 : 2131748130, null), 1).show();
                    } else {
                        md2 md2Var2 = (md2) arrayList.get(od2Var2.o5);
                        TLRPC.PollAnswer pollAnswer2 = md2Var2.s;
                        if (od2Var2.c5 || od2Var2.d5) {
                            new ArrayList().add(pollAnswer2);
                            od2Var2.rb.v0(od2Var2, pollAnswer2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(pollAnswer2);
                                od2Var = od2Var2;
                                od2Var2.rb.g1(od2Var, arrayList2, md2Var2.j, nm.M(50.0f) + md2Var2.a, od2Var2.tb + md2Var2.b);
                            } else {
                                ojc ojcVar = od2Var2.p5;
                                if (ojcVar == null || !ojcVar.multiple_choice) {
                                    int i8 = od2Var2.o5;
                                    od2Var2.j5 = i8;
                                    od2Var2.f5 = true;
                                    od2Var2.n5 = 0.0f;
                                    od2Var2.l5 = true;
                                    od2Var2.k5 = 360.0f;
                                    od2Var2.m5 = false;
                                    if (md2Var2.t != null) {
                                        od2Var2.g4(i8, true);
                                    } else {
                                        od2Var2.g5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(pollAnswer2);
                                        od2Var = od2Var2;
                                        od2Var2.rb.g1(od2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = od2Var2.W5.x1.contains(pollAnswer2);
                                    xa7 xa7Var3 = od2Var2.W5;
                                    if (contains) {
                                        xa7Var3.x1.remove(pollAnswer2);
                                        z = true;
                                        od2Var2.n7[od2Var2.o5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        xa7Var3.x1.add(pollAnswer2);
                                        od2Var2.n7[od2Var2.o5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            od2Var2 = od2Var;
                        }
                    }
                    od2Var2.o5 = -1;
                    od2Var2.invalidate();
                    return false;
                }
                od2Var2.o5 = -1;
                od2Var2.w5 = false;
                od2Var2.z5 = -1;
                od2Var2.E5 = false;
                od2Var2.v3(4);
                int i9 = od2Var2.C5;
                if (i9 != -1 && od2Var2.D5 != -1 && Math.abs(x - i9) < nm.M(20.0f) && Math.abs(T1 - od2Var2.D5) < nm.M(20.0f)) {
                    od2Var2.E5 = true;
                    h();
                    od2Var2.invalidate();
                    return true;
                }
                if (od2Var2.x5 && (i4 = od2Var2.u5) != -1 && x >= i4 && x <= nm.M(40.0f) + i4 && T1 >= (i5 = od2Var2.v5) && T1 <= nm.M(40.0f) + i5) {
                    od2Var2.w5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(od2Var2.u5 - nm.M(8.0f), od2Var2.v5 - nm.M(8.0f), nm.M(32.0f) + od2Var2.u5, nm.M(32.0f) + od2Var2.v5);
                        drawableArr[0].setHotspot(x, T1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    od2Var2.invalidate();
                    return true;
                }
                if (od2Var2.W5.M0) {
                    h();
                    od2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    md2 md2Var3 = (md2) arrayList.get(i10);
                    int M = (md2Var3.b + od2Var2.tb) - nm.M(13.0f);
                    StaticLayout staticLayout = md2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = md2Var3.m;
                        if (f >= f2) {
                            float f3 = T1;
                            float f4 = md2Var3.n;
                            if (f3 >= f4 && !od2Var2.W5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = T1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= md2Var3.p.getHeight()) {
                                    int lineForVertical = md2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = md2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = md2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + md2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) md2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof e3f) || e3f.h) && !nm.E1())) {
                                            ld6 ld6Var2 = od2Var2.x4;
                                            if (ld6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    tg4.g(e, z2);
                                                    i3 = md2Var3.a;
                                                    if (x >= i3) {
                                                        if (T1 > nm.M(26.0f) + M + md2Var3.c) {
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
                                                    tg4.g(e, z2);
                                                    i3 = md2Var3.a;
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
                                            hd6Var.l(ld6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            wie wieVar = od2Var2.pc;
                                            float[] fArr = od2.Ee;
                                            ld6 ld6Var3 = new ld6(clickableSpan, wieVar, f, f3, 0);
                                            od2Var2.x4 = ld6Var3;
                                            ld6Var3.d(aje.u0(od2Var2.W5.b4() ? aje.xc : aje.we, od2Var2.pc));
                                            od2Var2.B0 = i10;
                                            od2Var2.B4 = 4;
                                            od2Var2.t();
                                            try {
                                                ad6 b = od2Var2.x4.b();
                                                int[] d2 = od2.d2(spannable, od2Var2.x4.i);
                                                b.d(md2Var3.p, d2[i], 0.0f);
                                                md2Var3.p.getSelectionPath(d2[i], d2[1], b);
                                            } catch (Exception e4) {
                                                tg4.g(e4, true);
                                            }
                                            hd6Var.a(od2Var2.x4, 4);
                                            try {
                                                od2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                tg4.g(e, z2);
                                                i3 = md2Var3.a;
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
                    i3 = md2Var3.a;
                    if (x >= i3 && x <= (i3 + od2Var2.j7) - nm.M(31.0f) && T1 >= M) {
                        if (T1 > nm.M(26.0f) + M + md2Var3.c) {
                            od2Var2.o5 = i10;
                            wp8 wp8Var = md2Var3.x;
                            boolean z5 = (wp8Var == null || !wp8Var.h || x <= (md2Var3.a + od2Var2.j7) - nm.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                md2Var3.w.setHotspot(x, T1);
                                md2Var3.w.setState(iArr2);
                                od2Var2.invalidate();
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
                if (!z4 && this.s && (ip8Var = this.l) != null) {
                    wu9 wu9Var = ip8Var.a;
                    if (ip8Var.getBounds().contains(x, T1)) {
                        wu9Var.setHotspot(x, T1);
                        wu9Var.setState(ip8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    od2Var2.z5 = i2;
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
        yp8 yp8Var;
        yp8 yp8Var2;
        od2 od2Var = this.a;
        xa7 xa7Var = od2Var.W5;
        if (xa7Var != null && xa7Var.D == 17 && !xa7Var.A4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int T1 = (int) od2Var.T1(motionEvent);
            yp8 yp8Var3 = this.m;
            if (yp8Var3 != null) {
                if (yp8Var3.b0 && yp8Var3.a.f && yp8Var3.O.e(x - yp8Var3.P, T1 - yp8Var3.Q, action)) {
                    if (action == 0) {
                        od2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    od2Var.j1 = true;
                    od2Var.invalidate();
                    return true;
                }
                yp8 yp8Var4 = this.m;
                if ((yp8Var4.b0 || yp8Var4.a0) && yp8Var4.k(x, T1, action)) {
                    od2Var.j1 = true;
                    od2Var.invalidate();
                    return true;
                }
            }
            if (od2Var.W5.L0 && (yp8Var2 = this.n) != null) {
                if (yp8Var2.b0 && yp8Var2.a.f && yp8Var2.O.e(x - yp8Var2.P, T1 - yp8Var2.Q, action)) {
                    if (action == 0) {
                        od2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    od2Var.j1 = true;
                    od2Var.invalidate();
                    return true;
                }
                yp8 yp8Var5 = this.n;
                if ((yp8Var5.b0 || yp8Var5.a0) && yp8Var5.k(x, T1, action)) {
                    od2Var.j1 = true;
                    od2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                yp8 yp8Var6 = this.m;
                if (yp8Var6 != null && yp8Var6.W && yp8Var6.getBounds().contains(x, T1)) {
                    this.G = (byte) -2;
                    od2Var.invalidate();
                    return true;
                }
                if (od2Var.W5.L0 && (yp8Var = this.n) != null && yp8Var.W && yp8Var.getBounds().contains(x, T1)) {
                    this.G = (byte) -3;
                    od2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                od2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    yp8 yp8Var7 = this.m;
                    ImageReceiver imageReceiver = yp8Var7.b;
                    TLRPC.MessageMedia messageMedia = yp8Var7.X;
                    hd2 hd2Var = od2Var.rb;
                    if (hd2Var != null) {
                        hd2Var.r(od2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    yp8 yp8Var8 = this.n;
                    ImageReceiver imageReceiver2 = yp8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = yp8Var8.X;
                    hd2 hd2Var2 = od2Var.rb;
                    if (hd2Var2 != null) {
                        hd2Var2.r(od2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                od2Var.invalidate();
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
        od2 od2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = od2Var.n7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = od2Var.n7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new ke0(od2Var.g6, od2Var, nm.M(16.0f), nm.M(7.0f), nm.O(1.0f));
                return;
            }
            return;
        }
        od2Var.n7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = od2Var.n7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, od2Var.pc, od2Var);
            od2Var.n7[i3].k(false);
            od2Var.n7[i3].j(true);
            od2Var.n7[i3].d(9);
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
        od2 od2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f7;
        vd2 vd2Var;
        ArrayList arrayList;
        int[] iArr;
        int i7;
        yp8 yp8Var;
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
        boolean P4;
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
        aa9 aa9Var;
        x97 x97Var;
        mq8 mq8Var;
        uo uoVar;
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
        ojc ojcVar;
        CheckBoxBase checkBoxBase;
        wp8 wp8Var;
        CheckBoxBase checkBoxBase2;
        byte[] bArr2;
        int i40;
        ojc ojcVar2;
        float f18;
        float M3;
        int extraTextX;
        float f19;
        float f20;
        Canvas canvas4 = canvas;
        od2 od2Var2 = this.a;
        ArrayList arrayList4 = od2Var2.W4;
        int[] iArr2 = od2Var2.O2;
        Drawable[] drawableArr2 = od2Var2.M2;
        RectF rectF3 = od2Var2.i4;
        vd2 vd2Var2 = od2Var2.Hb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (od2Var2.W5.b4()) {
            f2 = od2Var2.f2(aje.Qc);
            f22 = od2Var2.f2(od2Var2.K2() ? aje.Yb : aje.dc);
            f23 = od2Var2.f2(aje.Sc);
        } else {
            f2 = od2Var2.f2(aje.Pc);
            f22 = od2Var2.f2(od2Var2.K2() ? aje.Zd : aje.Yd);
            f23 = od2Var2.f2(aje.Rc);
        }
        aje.I2.setColor(f2);
        TextPaint textPaint = aje.J2;
        textPaint.linkColor = f23;
        textPaint.setColor(f2);
        aje.G2.setColor(f2);
        aje.N2.setColor(f22);
        aje.z2.setColor(f22);
        aje.C2.setColor(f22);
        canvas4.save();
        int i41 = od2Var2.W5.L0 ? this.g : 0;
        if (vd2Var2.k3) {
            float f21 = i41;
            f = nm.V1(vd2Var2.j3 ? this.g : 0.0f, f21, vd2Var2.N1);
            float f24 = f - f21;
            canvas4.translate(0.0f, f24);
            f3 = f24;
        } else {
            f = i41;
            f3 = 0.0f;
        }
        float f25 = f3;
        if (vd2Var2.I2) {
            int i42 = od2Var2.tb;
            i = f2;
            i2 = f22;
            f4 = 0.0f;
            canvas4.translate(0.0f, nm.Y1(vd2Var2.N1, vd2Var2.J2, i42) + (-i42));
        } else {
            i = f2;
            i2 = f22;
            if (vd2Var2.w2) {
                float f26 = od2Var2.tb;
                float f27 = vd2Var2.N1;
                float z3 = rh4.z(1.0f, f27, vd2Var2.x2, f26 * f27);
                if (od2Var2.W5.C5()) {
                    z3 -= od2Var2.tb;
                }
                f4 = 0.0f;
                canvas4.translate(0.0f, z3);
            } else {
                f4 = 0.0f;
            }
        }
        if (vd2Var2.x0) {
            canvas4.translate(f4, vd2Var2.k0);
        }
        if (!od2Var2.W5.b4()) {
            if (od2Var2.g7) {
                M2 = nm.M(91.0f);
            } else if (od2Var2.o3()) {
                M2 = nm.M(68.0f);
            } else {
                M = nm.M(20.0f);
                compactAvatarColumnWidth = od2Var2.getCompactAvatarColumnWidth();
            }
            f5 = M2;
            z = vd2Var2.x0;
            if (z) {
                f5 += vd2Var2.h0;
            }
            f6 = f5;
            float f28 = od2Var2.j7;
            if (z) {
                f28 += vd2Var2.i0 - vd2Var2.h0;
            }
            float f29 = f28;
            int M4 = (int) (f6 - nm.M(9.0f));
            float f30 = f6 + f29;
            int M5 = (int) (f30 - nm.M(22.0f));
            if (f <= nm.M(8.0f)) {
                if (od2Var2.v8 == null) {
                    od2Var2.v8 = new ij9(od2Var2);
                }
                RectF rectF4 = nm.P;
                rectF4.set(0.0f, nm.M(5.0f), f29 - nm.M(33.0f), f - nm.M(3.0f));
                rectF4.offset(f6 + nm.M(1.0f), ((((nm.M(10.0f) + od2Var2.tb) + this.q) + od2Var2.A3) + i41) - f);
                od2Var2.v8.a(od2Var2.W5, od2Var2.Ia, od2Var2.Ja, od2Var2.pc, 3);
                int i43 = f23;
                i5 = i41;
                int i44 = i2;
                iArr = iArr2;
                drawableArr = drawableArr2;
                i4 = M5;
                j = j4;
                int i45 = i;
                od2Var2.v8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
                canvas4 = canvas;
                od2Var2.v8.f(canvas4, rectF4, 1.0f);
                if (od2Var2.w3 != null) {
                    int color = aje.U2.getColor();
                    aje.U2.setColor(i45);
                    canvas4.save();
                    canvas4.clipRect(rectF4);
                    yp8 yp8Var2 = this.n;
                    if (yp8Var2 != null && yp8Var2.W) {
                        int M6 = nm.M(10.0f) + ((int) rectF4.left);
                        int M7 = (((int) (rectF4.top + (this.g - nm.M(8.0f)))) - this.f) - nm.M(8.0f);
                        this.n.setBounds(M6, M7, this.e + M6, this.f + M7);
                        this.n.b(od2Var2.W5.a4());
                        yp8 yp8Var3 = this.n;
                        od2Var2.f2(od2Var2.W5.a4() ? aje.yc : aje.Te);
                        qfe qfeVar = yp8Var3.r;
                        if (qfeVar != null) {
                            qfeVar.m(i45);
                        }
                        qfe qfeVar2 = yp8Var3.s;
                        if (qfeVar2 != null) {
                            qfeVar2.m(i44);
                        }
                        this.n.draw(canvas4);
                    }
                    if (this.c != null) {
                        int color2 = aje.S2.getColor();
                        aje.S2.setColor(od2Var2.v8.h());
                        canvas4.save();
                        canvas4.translate(rectF4.left + nm.M(10.0f), rectF4.top + nm.M(6.0f));
                        this.c.draw(canvas4);
                        canvas4.restore();
                        aje.S2.setColor(color2);
                        if (this.h != null) {
                            if (this.i != od2Var2.v8.h()) {
                                this.i = od2Var2.v8.h();
                                this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                            }
                            od2Var2.C5 = ((int) rectF4.right) - nm.M(16.33f);
                            od2Var2.D5 = nm.M(16.33f) + ((int) rectF4.top);
                            canvas4.save();
                            canvas4.scale(0.85f, 0.85f, od2Var2.C5, od2Var2.D5);
                            int z4 = mq1.z(2, od2Var2.C5, this.h);
                            int y = mq1.y(2, od2Var2.D5, this.h);
                            Drawable drawable = this.h;
                            drawable.setBounds(z4, y, drawable.getIntrinsicWidth() + z4, this.h.getIntrinsicHeight() + y);
                            this.h.draw(canvas4);
                            canvas4.restore();
                        }
                    }
                    aje.V2.setColor(aje.U2.getColor());
                    aje.V2.linkColor = i43;
                    float M8 = rectF4.left + nm.M(10.0f);
                    od2Var2.A5 = M8;
                    float M9 = rectF4.top + nm.M(25.0f);
                    od2Var2.B5 = M9;
                    ua7 ua7Var = od2Var2.w3;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    vd2Var = vd2Var2;
                    i = i45;
                    f7 = 1.0f;
                    arrayList = arrayList4;
                    od2Var2.h1(M8, M9, canvas, ua7Var.f, ua7Var.e, true, 1.0f, true, false, false, true);
                    float M10 = rectF4.left + nm.M(10.0f);
                    float M11 = rectF4.top + nm.M(25.0f);
                    ua7 ua7Var2 = od2Var2.w3;
                    od2Var2.J0(M10, M11, canvas, ua7Var2.f, od2Var2.db, true, 1.0f, ua7Var2.e, true);
                    od2Var = od2Var2;
                    canvas4 = canvas;
                    canvas4.restore();
                    aje.U2.setColor(color);
                } else {
                    f7 = 1.0f;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    vd2Var = vd2Var2;
                    i = i45;
                    arrayList = arrayList4;
                    od2Var = od2Var2;
                }
            } else {
                i3 = M4;
                i4 = M5;
                j = j4;
                i5 = i41;
                od2Var = od2Var2;
                drawableArr = drawableArr2;
                rectF = rectF3;
                i6 = i2;
                f7 = 1.0f;
                vd2Var = vd2Var2;
                arrayList = arrayList4;
                iArr = iArr2;
            }
            if (od2Var.r2 == null) {
                canvas4.save();
                canvas4.translate(f6 + od2Var.getExtraTextX(), nm.M(15.0f) + od2Var.tb + this.q + od2Var.A3 + i5);
                int alpha = aje.I2.getAlpha();
                if (vd2Var.n3 != null) {
                    aje.I2.setAlpha((int) (vd2Var.N1 * alpha));
                }
                od2Var.r2.draw(canvas4);
                StaticLayout staticLayout2 = od2Var.r2;
                nn.drawAnimatedEmojis(canvas4, staticLayout2, od2Var.cb, 0.0f, null, 0.0f, 0.0f, 0.0f, vd2Var.n3 != null ? vd2Var.N1 : f7, od2Var.P1(1, staticLayout2.getPaint().getColor()));
                if (vd2Var.n3 != null) {
                    aje.I2.setAlpha(alpha);
                }
                int height = od2Var.r2.getHeight();
                if (vd2Var.n3 != null) {
                    aje.I2.setAlpha((int) ((f7 - vd2Var.N1) * alpha));
                    vd2Var.n3.draw(canvas4);
                    aje.I2.setAlpha(alpha);
                    StaticLayout staticLayout3 = vd2Var.n3;
                    nn.drawAnimatedEmojis(canvas4, staticLayout3, vd2Var.o3, 0.0f, null, 0.0f, 0.0f, 0.0f, f7 - vd2Var.N1, od2Var.P1(1, staticLayout3.getPaint().getColor()));
                    i7 = nm.Y1(vd2Var.N1, vd2Var.n3.getHeight(), height);
                } else {
                    i7 = height;
                }
                canvas4.restore();
            } else {
                i7 = 0;
            }
            yp8Var = this.m;
            if (yp8Var == null && yp8Var.W) {
                int M12 = (nm.M(od2Var.tb > 0 ? 11.0f : 5.0f) + od2Var.tb) - ((int) f25);
                f8 = f6;
                int M13 = nm.M(2.0f) + (((int) f8) - nm.M(9.0f));
                this.m.setBounds(M13, M12, this.o + M13, this.p + M12);
                this.m.b(od2Var.W5.a4());
                yp8 yp8Var4 = this.m;
                od2Var.f2(od2Var.W5.a4() ? aje.yc : aje.Te);
                qfe qfeVar3 = yp8Var4.r;
                i9 = i;
                if (qfeVar3 != null) {
                    qfeVar3.m(i9);
                }
                qfe qfeVar4 = yp8Var4.s;
                i8 = i6;
                if (qfeVar4 != null) {
                    qfeVar4.m(i8);
                }
                this.m.draw(canvas4);
            } else {
                i8 = i6;
                i9 = i;
                f8 = f6;
            }
            int M14 = nm.M(20.0f) + i7 + od2Var.tb + this.q + od2Var.A3 + i5;
            if (od2Var.k3 == null) {
                canvas4.save();
                canvas4.translate(od2Var.m3 + f8 + od2Var.getExtraTextX(), M14);
                od2Var.k3.draw(canvas4);
                canvas4.restore();
                TLRPC.MessageMedia s1 = xa7.s1(od2Var.W5.k);
                if (s1 instanceof TLRPC.TL_messageMediaPoll) {
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s1;
                    if (!tL_messageMediaPoll.poll.quiz || (!(od2Var.c5 || od2Var.d5 || od2Var.e5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(tL_messageMediaPoll.results.solution))) {
                        f9 = 2.0f;
                        f10 = 0.3f;
                        i10 = 2;
                        od2Var.u5 = -1;
                    } else {
                        Drawable g2 = od2Var.g2(od2Var.W5.b4() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                        if (od2Var.f5) {
                            g2.setAlpha((int) (this.r * 255.0f));
                        } else {
                            g2.setAlpha(yv7.d4);
                        }
                        od2Var.u5 = (int) (((f30 - nm.M(23.0f)) - g2.getIntrinsicWidth()) - nm.M(8.0f));
                        od2Var.v5 = M14 - nm.M(6.0f);
                        int w = mq1.w(2, od2Var.u5, g2);
                        f10 = 0.3f;
                        int j5 = mq1.j(2, od2Var.v5, g2);
                        i10 = 2;
                        if (od2Var.x5) {
                            float f31 = od2Var.y5;
                            if (f31 < f7) {
                                f9 = 2.0f;
                                f20 = fp.a.getInterpolation(f31);
                                int intrinsicWidth = ((int) (g2.getIntrinsicWidth() * f20)) / 2;
                                int intrinsicHeight = ((int) (g2.getIntrinsicHeight() * f20)) / 2;
                                g2.setBounds(w - intrinsicWidth, j5 - intrinsicHeight, w + intrinsicWidth, j5 + intrinsicHeight);
                                g2.draw(canvas4);
                            }
                        }
                        f9 = 2.0f;
                        f20 = od2Var.y5;
                        int intrinsicWidth2 = ((int) (g2.getIntrinsicWidth() * f20)) / 2;
                        int intrinsicHeight2 = ((int) (g2.getIntrinsicHeight() * f20)) / 2;
                        g2.setBounds(w - intrinsicWidth2, j5 - intrinsicHeight2, w + intrinsicWidth2, j5 + intrinsicHeight2);
                        g2.draw(canvas4);
                    }
                } else {
                    f9 = 2.0f;
                    f10 = 0.3f;
                    i10 = 2;
                    od2Var.u5 = -1;
                }
                if (this.I == null || od2Var.p6) {
                    r12 = 0;
                } else {
                    r12 = 0;
                    int ceil = (int) Math.ceil(od2Var.k3.getLineLeft(0));
                    int i46 = od2Var.m3;
                    if (i46 == 0 && ceil == 0) {
                        f19 = ((int) Math.ceil(od2Var.k3.getLineWidth(0))) + f8 + nm.M(7.0f) + od2Var.getExtraTextX();
                    } else {
                        if (i46 != 0) {
                            M3 = (i46 + f8) - nm.M(23.0f);
                            extraTextX = od2Var.getExtraTextX();
                        } else {
                            M3 = (ceil + f8) - nm.M(23.0f);
                            extraTextX = od2Var.getExtraTextX();
                        }
                        f19 = M3 - extraTextX;
                    }
                    if (od2Var.i5 && this.C) {
                        ke0 ke0Var = this.I;
                        boolean z5 = od2Var.h5;
                        float f32 = this.r;
                        if (z5) {
                            f32 = (f7 - f32) / f10;
                        }
                        ke0Var.setAlpha((int) (trh.a(f32, 0.0f, f7) * 255.0f));
                    } else {
                        this.I.setAlpha(yv7.d4);
                    }
                    this.I.setBounds((int) f19, M14 - nm.M(1.0f), (int) (this.I.c.d.f.a + f19), nm.M(16.0f) + (M14 - nm.M(1.0f)));
                    ke0 ke0Var2 = this.I;
                    Paint paint = od2Var.T6.c;
                    ke0Var2.c(canvas4);
                }
            } else {
                f9 = 2.0f;
                r12 = 0;
                f10 = 0.3f;
                i10 = 2;
            }
            if (((!od2Var.d5 || od2Var.c5 || od2Var.e5) && !od2Var.f5) || (ojcVar2 = od2Var.p5) == null || !ojcVar2.quiz || ojcVar2.close_period == 0 || !od2Var.p6) {
                i11 = i9;
                i12 = i8;
                f11 = 13.0f;
                i13 = -1;
                j2 = j;
            } else {
                i12 = i8;
                long max2 = Math.max(0L, (od2Var.p5.close_date * 1000) - ConnectionsManager.getInstance(od2Var.g6).getCurrentTimeMillis());
                i11 = i9;
                if (this.z != null) {
                    f18 = 1000.0f;
                } else {
                    f18 = 1000.0f;
                }
                this.z = nm.i0((int) Math.ceil(max2 / f18), r12);
                this.A = (int) Math.ceil(aje.N2.measureText(r6));
                this.y = max2;
                if (max2 <= 0 && !od2Var.d5) {
                    if (od2Var.W5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                        od2Var.W5.w0 = 0L;
                    }
                    od2Var.rb.d2();
                }
                int M15 = (od2Var.T6.getBounds().right - this.A) - nm.M(od2Var.W5.b4() ? 40.0f : 34.0f);
                if (max2 <= 5000) {
                    aje.N2.setColor(od2Var.f2(od2Var.W5.b4() ? aje.ba : aje.aa));
                }
                if (this.B) {
                    aje.N2.setAlpha((int) ((1.0f - this.r) * 255.0f));
                }
                float f33 = f18;
                canvas4.drawText(this.z, M15, nm.M(11.0f) + M14, aje.N2);
                aje.X1.setColor(aje.N2.getColor());
                int v = g59.v(13.0f, this.A, M15);
                int M16 = nm.M(5.1f);
                int M17 = nm.M(6.0f) + M14;
                if (max2 <= 60000) {
                    f11 = 13.0f;
                    RectF rectF5 = rectF;
                    rectF5.set(v - M16, M17 - M16, v + M16, M16 + M17);
                    float min = (max2 / (Math.min(60, od2Var.p5.close_period) * f33)) * (-360.0f);
                    i13 = -1;
                    canvas4.drawArc(rectF5, -90.0f, min, false, aje.X1);
                    od2Var.s5.a(min, od2Var.f5 ? 1.0f - this.r : 1.0f, canvas, aje.X1, rectF5);
                    canvas4 = canvas;
                    rectF = rectF5;
                } else {
                    f11 = 13.0f;
                    i13 = -1;
                    canvas4.drawCircle(v, M17, M16, aje.X1);
                }
                if (max2 > 60000 || this.H != 0.0f) {
                    aje.X1.setAlpha((int) (this.H * 255.0f));
                    float f34 = v;
                    canvas4.drawLine(f34 - (nm.M(2.1f) * this.H), M17 - nm.M(7.5f), (nm.M(2.1f) * this.H) + f34, M17 - nm.M(7.5f), aje.X1);
                    float f35 = M17;
                    canvas4 = canvas;
                    canvas4.drawLine(f34, f35 - (nm.M(3.0f) * this.H), f34, f35, aje.X1);
                    if (max2 <= 60000) {
                        j2 = j;
                        float f36 = this.H - (j2 / 180.0f);
                        this.H = f36;
                        if (f36 < 0.0f) {
                            this.H = 0.0f;
                        }
                        od2Var.invalidate();
                    }
                }
                j2 = j;
                od2Var.invalidate();
            }
            if (drawableArr[r12] != null && ((i40 = iArr[r12]) == 1 || i40 == 3)) {
                if (i40 == 3) {
                    canvas4.save();
                    float f37 = od2Var.y5;
                    canvas4.scale(f37, f37, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
                }
                drawableArr[r12].draw(canvas4);
                if (iArr[r12] == 3) {
                    canvas4.restore();
                }
            }
            P4 = od2Var.W5.P4();
            ojc ojcVar3 = od2Var.p5;
            boolean z6 = (ojcVar3 == null && ojcVar3.multiple_choice) ? true : r12;
            boolean z7 = (P4 || !od2Var.W5.q()) ? r12 : true;
            boolean z8 = (od2Var.c5 || this.w || !this.v) ? r12 : true;
            if (this.C || z8) {
                f12 = 255.0f;
            } else {
                boolean z9 = od2Var.h5;
                float f38 = this.r;
                if (z9) {
                    f38 = 1.0f - f38;
                }
                f12 = Math.min(f38 / f10, 1.0f) * 255.0f;
            }
            i14 = (int) f12;
            max = Math.max(od2Var.Y4, (int) r12);
            while (true) {
                i15 = od2Var.Z4;
                if (i15 == i13) {
                    i15 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                if (max <= Math.min(i15, arrayList.size() - 1)) {
                    break;
                }
                ArrayList arrayList5 = arrayList;
                md2 md2Var = (md2) arrayList5.get(max);
                md2Var.a = (int) f8;
                int i47 = md2Var.b;
                int i48 = md2Var.c;
                if (md2Var.A != null) {
                    i47 = nm.Y1(vd2Var.N1, md2Var.C, i47);
                    i48 = nm.Y1(vd2Var.N1, md2Var.D, i48);
                }
                int i49 = i48;
                nsc nscVar = md2Var.t;
                if ((nscVar == null || nscVar.id != od2Var.i6) && (((bArr = od2Var.k6) == null || Arrays.equals(md2Var.s.option, bArr)) && ((pollAnswer = md2Var.s) == null || (bArr2 = pollAnswer.option) == null || !Arrays.equals(bArr2, od2Var.j6)))) {
                    canvas4.save();
                    int i50 = i12;
                    int q1 = aje.q1(0.12f, i50);
                    if (md2Var.v != q1) {
                        wu9 wu9Var = md2Var.w;
                        md2Var.v = q1;
                        i22 = i14;
                        aje.G1(wu9Var, q1, false);
                    } else {
                        i22 = i14;
                    }
                    long j6 = j2;
                    md2Var.w.setBounds((int) (f8 - nm.M(8.0f)), (od2Var.tb + i47) - nm.M(f11), (int) (f30 - nm.M(23.0f)), nm.M(f11) + od2Var.tb + i47 + i49);
                    md2Var.w.draw(canvas4);
                    canvas4.restore();
                    wp8 wp8Var2 = md2Var.x;
                    if (wp8Var2 != null) {
                        i23 = i3;
                        i25 = i4;
                        wp8Var2.setBounds(i23, (od2Var.tb + i47) - nm.M(f11), i25, nm.M(f11) + od2Var.tb + i47 + i49);
                        i24 = i11;
                        md2Var.x.k(i24);
                        wp8 wp8Var3 = md2Var.x;
                        Paint paint2 = od2Var.T6.c;
                        wp8Var3.c(canvas4);
                    } else {
                        i23 = i3;
                        i24 = i11;
                        i25 = i4;
                    }
                    canvas4.save();
                    md2Var.m = nm.M(z7 ? 48.0f : 35.0f) + f8;
                    md2Var.n = od2Var.tb + i47;
                    canvas4.translate(nm.M(z7 ? 48.0f : 35.0f) + f8, i47 + od2Var.tb);
                    if (vd2Var.x0) {
                        canvas4.translate(0.0f, vd2Var.k0);
                    }
                    int alpha2 = aje.J2.getAlpha();
                    if (md2Var.A != null) {
                        i26 = alpha2;
                        aje.J2.setAlpha((int) (alpha2 * vd2Var.N1));
                    } else {
                        i26 = alpha2;
                    }
                    canvas4.save();
                    if (P4 && z7 && md2Var.q != null && (checkBoxBase2 = od2Var.n7[max]) != null) {
                        float progress = checkBoxBase2.getProgress();
                        canvas4.translate(0.0f, (-nm.M(7.66f)) * progress);
                        md2Var.n = ((-nm.M(7.66f)) * progress) + md2Var.n;
                    }
                    if (max == od2Var.B0 && od2Var.A4.h(canvas4, 4)) {
                        od2Var.invalidate();
                    }
                    if (md2Var.o && (wp8Var = md2Var.x) != null) {
                        canvas4.translate(-wp8Var.d(nm.M(7.0f)), 0.0f);
                    }
                    md2Var.p.draw(canvas4);
                    StaticLayout staticLayout4 = md2Var.p;
                    jn jnVar = md2Var.r;
                    if (md2Var.A != null) {
                        int i51 = i24;
                        f15 = vd2Var.N1;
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
                    nn.drawAnimatedEmojis(canvas, staticLayout4, jnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f15, od2Var.P1(1, staticLayout4.getPaint().getColor()));
                    if (md2Var.A != null) {
                        aje.J2.setAlpha((int) ((1.0f - vd2Var.N1) * i52));
                        md2Var.A.draw(canvas);
                        StaticLayout staticLayout5 = md2Var.A;
                        nn.drawAnimatedEmojis(canvas, staticLayout5, md2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - vd2Var.N1, od2Var.P1(1, staticLayout5.getPaint().getColor()));
                        aje.J2.setAlpha(i52);
                    }
                    canvas.restore();
                    if (P4 && z7 && md2Var.q != null && (checkBoxBase = od2Var.n7[i28]) != null) {
                        float progress2 = checkBoxBase.getProgress();
                        if (progress2 > 0.0f) {
                            qfe qfeVar5 = md2Var.q;
                            qfeVar5.p = f29 - nm.M(8.0f);
                            qfeVar5.c(0.0f, (md2Var.q.h() / f9) + (md2Var.p.getHeight() - nm.M(6.0f)), progress2, i50, canvas);
                            i33 = i50;
                            canvas2 = canvas;
                            aje.J2.setAlpha(i52);
                            if (!P4 || ((!od2Var.c5 || (!this.w && this.v)) && !od2Var.d5 && !od2Var.e5 && ((!this.x || (this.v && !this.w)) && (!this.C || z8)))) {
                                rectF2 = rectF;
                                i34 = 2;
                            } else {
                                ojc ojcVar4 = od2Var.p5;
                                if (ojcVar4 == null || !ojcVar4.quiz) {
                                    aje.Q1.setColor(od2Var.f2(od2Var.W5.b4() ? aje.kc : aje.ie));
                                } else {
                                    boolean z10 = md2Var.l;
                                    xa7 xa7Var = od2Var.W5;
                                    int i53 = z10 ? xa7Var.b4() ? aje.Z9 : aje.Y9 : xa7Var.b4() ? aje.ba : aje.aa;
                                    if (!od2Var.T6.l() || aje.e1(i53)) {
                                        aje.Q1.setColor(od2Var.f2(i53));
                                    } else {
                                        aje.Q1.setColor(od2Var.f2(od2Var.W5.b4() ? aje.kc : aje.ie));
                                    }
                                }
                                if (this.C && !z8) {
                                    float f39 = i32;
                                    aje.G2.setAlpha((int) ((aje.G2.getAlpha() / 255.0f) * f39));
                                    aje.Q1.setAlpha((int) (f39 * (aje.Q1.getAlpha() / 255.0f)));
                                }
                                boolean z11 = md2Var.i || md2Var.k || ((ojcVar = od2Var.p5) != null && ojcVar.quiz && md2Var.l && (od2Var.c5 || od2Var.d5 || od2Var.e5 || (this.x && (!this.v || this.w))));
                                int i54 = md2Var.f;
                                String format = String.format("%d%%", Integer.valueOf(trh.b((int) Math.ceil(((md2Var.d - i54) * this.r) + i54), 0, 100)));
                                float ceil2 = (-nm.M(6.5f)) - ((int) Math.ceil(aje.G2.measureText(format)));
                                float M18 = nm.M(14.0f);
                                if (!z11 || (staticLayout = md2Var.p) == null) {
                                    i38 = 2;
                                } else {
                                    i38 = 2;
                                    if (staticLayout.getLineCount() < 2) {
                                        f17 = od2Var.a5;
                                        canvas2.drawText(format, ceil2, M18 + f17, aje.G2);
                                        int M19 = od2Var.j7 - nm.M(76.0f);
                                        float f40 = md2Var.h;
                                        float f41 = ((md2Var.g - f40) * this.r) + f40;
                                        if (z8) {
                                            int color3 = aje.Q1.getColor();
                                            int alpha3 = Color.alpha(color3);
                                            float M20 = M19 - (this.u ? nm.M(37.33f) : 0);
                                            i39 = i29;
                                            aje.Q1.setColor(ro2.p(i39, (alpha3 << 4) / yv7.d4));
                                            float f42 = f41 * M20;
                                            i34 = i38;
                                            rectF2 = rectF;
                                            rectF2.set(Math.max(f42 - nm.M(f9), 0.0f), nm.M(6.0f) + i49, M20, nm.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, nm.M(f9), nm.M(f9), aje.Q1);
                                            aje.Q1.setColor(color3);
                                            rectF2.set(0.0f, nm.M(6.0f) + i49, f42, nm.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, nm.M(f9), nm.M(f9), aje.Q1);
                                        } else {
                                            i34 = i38;
                                            rectF2 = rectF;
                                            i39 = i29;
                                        }
                                        if (z11) {
                                            i29 = i39;
                                        } else {
                                            float M21 = rectF2.left - nm.M(15.5f);
                                            float centerY = rectF2.centerY() + od2Var.a5;
                                            float M22 = nm.M(7.0f);
                                            float M23 = nm.M(z6 ? 4.5f : 7.0f);
                                            float f43 = M21 - M22;
                                            float f44 = centerY - M22;
                                            float f45 = M21 + M22;
                                            float f46 = centerY + M22;
                                            canvas2.saveLayerAlpha(f43, f44, f45, f46, i32);
                                            ojc ojcVar5 = od2Var.p5;
                                            Drawable drawable2 = (ojcVar5 == null || !ojcVar5.quiz || md2Var.l) ? aje.E4[od2Var.W5.b4() ? 1 : 0] : aje.F4[od2Var.W5.b4() ? 1 : 0];
                                            hh0.s(drawable2, M21 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                            drawable2.draw(canvas2);
                                            if (od2Var.fe == null) {
                                                Paint paint3 = new Paint(1);
                                                od2Var.fe = paint3;
                                                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                            }
                                            od2Var.fe.setColor(aje.Q1.getColor());
                                            i29 = i39;
                                            i32 = i32;
                                            canvas2.drawRoundRect(f43, f44, f45, f46, M23, M23, od2Var.fe);
                                            canvas.restore();
                                        }
                                    }
                                }
                                f17 = 0.0f;
                                canvas2.drawText(format, ceil2, M18 + f17, aje.G2);
                                int M192 = od2Var.j7 - nm.M(76.0f);
                                float f402 = md2Var.h;
                                float f412 = ((md2Var.g - f402) * this.r) + f402;
                                if (z8) {
                                }
                                if (z11) {
                                }
                            }
                            if (!P4 || (!(od2Var.c5 || od2Var.d5 || od2Var.e5 || (this.x && (!this.v || this.w))) || z8 || this.C)) {
                                if (od2Var.K2()) {
                                    aje.Y1.setColor(od2Var.f2(od2Var.W5.b4() ? aje.lc : aje.je));
                                } else {
                                    aje.Y1.setColor(od2Var.f2(od2Var.W5.b4() ? aje.mc : aje.ke));
                                }
                                if (this.C && !z8) {
                                    aje.Y1.setAlpha((int) ((255 - i32) * (aje.Y1.getAlpha() / 255.0f)));
                                }
                                canvas4 = canvas;
                                canvas4.drawLine(-nm.M(f9), nm.M(f11) + i49, f29 - nm.M(z7 ? 71.0f : 58.0f), nm.M(f11) + i49, aje.Y1);
                                if (P4) {
                                    if (od2Var.f5) {
                                        i35 = i28;
                                        if (i35 != od2Var.j5 || z8) {
                                            rectF = rectF2;
                                            if (this.x || (this.v && !this.w)) {
                                                if (od2Var.W5.b4()) {
                                                    aje.V1.setColor(od2Var.f2(od2Var.K2() ? aje.Fb : aje.Eb));
                                                } else {
                                                    aje.V1.setColor(od2Var.f2(od2Var.K2() ? aje.md : aje.ld));
                                                }
                                                if (this.C && !z8) {
                                                    aje.V1.setAlpha((int) ((255 - i32) * (aje.V1.getAlpha() / 255.0f)));
                                                }
                                                float f47 = -nm.M(z7 ? 35.0f : 22.0f);
                                                float M24 = nm.M(9.0f);
                                                float M25 = nm.M(z6 ? 8.0f : 8.5f);
                                                if (z6) {
                                                    i28 = i35;
                                                    canvas.drawRoundRect(f47 - M25, M24 - M25, f47 + M25, M25 + M24, nm.M(4.0f), nm.M(4.0f), aje.V1);
                                                    canvas3 = canvas;
                                                } else {
                                                    i28 = i35;
                                                    canvas3 = canvas;
                                                    canvas3.drawCircle(f47, M24, M25, aje.V1);
                                                    if (!z8) {
                                                    }
                                                }
                                                int M26 = nm.M(z6 ? 8.0f : 8.5f);
                                                i36 = aje.e7;
                                                if (od2Var.W5.b4() && od2Var.f2(i36) == -1) {
                                                    i36 = aje.lb;
                                                }
                                                od2Var.n7[i28].h(-1, od2Var.W5.b4() ? aje.kc : aje.ie, i36);
                                                i37 = M26 / 2;
                                                od2Var.n7[i28].e((-nm.M(z7 ? 35.0f : 22.0f)) - i37, nm.M(9.0f) - i37, M26, M26);
                                                od2Var.n7[i28].i(z6 ? nm.M(5.0f) : 0.0f);
                                                od2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                                                od2Var.n7[i28].a(canvas3);
                                                if (md2Var.t != null && md2Var.z != null) {
                                                    if (this.J == null) {
                                                        Paint paint4 = new Paint(1);
                                                        this.J = paint4;
                                                        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                    }
                                                    float progress3 = od2Var.n7[i28].getProgress();
                                                    float V1 = nm.V1(0.5f, 1.0f, progress3);
                                                    md2Var.z.g0(nm.M(8.0f) + ((-nm.M(!z7 ? 35.0f : 22.0f)) - i37), nm.M(9.0f) - (nm.M(20.0f) / 2), nm.M(20.0f), nm.M(20.0f));
                                                    ImageReceiver imageReceiver = md2Var.z;
                                                    canvas4 = canvas;
                                                    canvas4.saveLayerAlpha(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), md2Var.z.w(), yv7.d4, 31);
                                                    canvas4.save();
                                                    ImageReceiver imageReceiver2 = md2Var.z;
                                                    canvas4.scale(V1, V1, imageReceiver2.O0, imageReceiver2.r());
                                                    md2Var.z.setAlpha(progress3);
                                                    md2Var.z.g(canvas4);
                                                    canvas4.restore();
                                                    canvas4.drawCircle(-nm.M(z7 ? 35.0f : 22.0f), nm.M(9.0f), nm.M(11.0f), this.J);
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
                                            aje.V1.setColor(od2Var.f2(od2Var.W5.b4() ? aje.kc : aje.ie));
                                            if (this.C && !z8) {
                                                aje.V1.setAlpha((int) ((255 - i32) * (aje.V1.getAlpha() / 255.0f)));
                                            }
                                            rectF2.set((-nm.M(z7 ? 35.0f : 22.0f)) - nm.M(8.5f), nm.M(9.0f) - nm.M(8.5f), nm.M(8.5f) + (-nm.M(23.0f)), nm.M(8.5f) + nm.M(9.0f));
                                            RectF rectF6 = rectF2;
                                            canvas4.drawArc(rectF6, this.E, od2Var.k5, false, aje.V1);
                                            rectF = rectF6;
                                            canvas4 = canvas;
                                            i28 = i35;
                                            canvas4.restore();
                                        }
                                    }
                                } else if (!z7) {
                                    if (md2Var.i) {
                                        if (this.L == null) {
                                            Path path = new Path();
                                            this.L = path;
                                            path.moveTo(-nm.M(3.66f), nm.M(0.16f));
                                            this.L.lineTo(nm.M(-1.0f), nm.M(3.0f));
                                            this.L.lineTo(nm.M(3.66f), nm.M(-3.0f));
                                        }
                                        if (this.K == null) {
                                            Paint paint5 = new Paint(1);
                                            this.K = paint5;
                                            paint5.setStyle(Paint.Style.STROKE);
                                            this.K.setStrokeCap(Paint.Cap.ROUND);
                                            this.K.setStrokeJoin(Paint.Join.ROUND);
                                        }
                                        this.K.setStrokeWidth(nm.M(1.833f));
                                        this.K.setColor(od2Var.f2(od2Var.W5.b4() ? aje.kc : aje.ie));
                                        canvas4.save();
                                        canvas4.translate(-nm.M(z7 ? 35.0f : 22.0f), nm.M(9.0f));
                                        canvas4.drawPath(this.L, this.K);
                                        canvas4.restore();
                                    } else {
                                        aje.Y1.setColor(od2Var.f2(od2Var.W5.b4() ? aje.kc : aje.ie));
                                        canvas4.drawCircle(-nm.M(z7 ? 35.0f : 22.0f), nm.M(9.0f), nm.M(2.5f), aje.Y1);
                                    }
                                }
                                rectF = rectF2;
                                i35 = i28;
                                if (this.x) {
                                }
                                if (od2Var.W5.b4()) {
                                }
                                if (this.C) {
                                    aje.V1.setAlpha((int) ((255 - i32) * (aje.V1.getAlpha() / 255.0f)));
                                }
                                float f472 = -nm.M(z7 ? 35.0f : 22.0f);
                                float M242 = nm.M(9.0f);
                                float M252 = nm.M(z6 ? 8.0f : 8.5f);
                                if (z6) {
                                }
                                int M262 = nm.M(z6 ? 8.0f : 8.5f);
                                i36 = aje.e7;
                                if (od2Var.W5.b4()) {
                                    i36 = aje.lb;
                                }
                                od2Var.n7[i28].h(-1, od2Var.W5.b4() ? aje.kc : aje.ie, i36);
                                i37 = M262 / 2;
                                od2Var.n7[i28].e((-nm.M(z7 ? 35.0f : 22.0f)) - i37, nm.M(9.0f) - i37, M262, M262);
                                od2Var.n7[i28].i(z6 ? nm.M(5.0f) : 0.0f);
                                od2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                                od2Var.n7[i28].a(canvas3);
                                if (md2Var.t != null) {
                                    if (this.J == null) {
                                    }
                                    float progress32 = od2Var.n7[i28].getProgress();
                                    float V12 = nm.V1(0.5f, 1.0f, progress32);
                                    md2Var.z.g0(nm.M(8.0f) + ((-nm.M(!z7 ? 35.0f : 22.0f)) - i37), nm.M(9.0f) - (nm.M(20.0f) / 2), nm.M(20.0f), nm.M(20.0f));
                                    ImageReceiver imageReceiver3 = md2Var.z;
                                    canvas4 = canvas;
                                    canvas4.saveLayerAlpha(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), md2Var.z.w(), yv7.d4, 31);
                                    canvas4.save();
                                    ImageReceiver imageReceiver22 = md2Var.z;
                                    canvas4.scale(V12, V12, imageReceiver22.O0, imageReceiver22.r());
                                    md2Var.z.setAlpha(progress32);
                                    md2Var.z.g(canvas4);
                                    canvas4.restore();
                                    canvas4.drawCircle(-nm.M(z7 ? 35.0f : 22.0f), nm.M(9.0f), nm.M(11.0f), this.J);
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
                    aje.J2.setAlpha(i52);
                    if (P4) {
                    }
                    rectF2 = rectF;
                    i34 = 2;
                    if (P4) {
                    }
                    if (od2Var.K2()) {
                    }
                    if (this.C) {
                        aje.Y1.setAlpha((int) ((255 - i32) * (aje.Y1.getAlpha() / 255.0f)));
                    }
                    canvas4 = canvas;
                    canvas4.drawLine(-nm.M(f9), nm.M(f11) + i49, f29 - nm.M(z7 ? 71.0f : 58.0f), nm.M(f11) + i49, aje.Y1);
                    if (P4) {
                    }
                    rectF = rectF2;
                    i35 = i28;
                    if (this.x) {
                    }
                    if (od2Var.W5.b4()) {
                    }
                    if (this.C) {
                    }
                    float f4722 = -nm.M(z7 ? 35.0f : 22.0f);
                    float M2422 = nm.M(9.0f);
                    float M2522 = nm.M(z6 ? 8.0f : 8.5f);
                    if (z6) {
                    }
                    int M2622 = nm.M(z6 ? 8.0f : 8.5f);
                    i36 = aje.e7;
                    if (od2Var.W5.b4()) {
                    }
                    od2Var.n7[i28].h(-1, od2Var.W5.b4() ? aje.kc : aje.ie, i36);
                    i37 = M2622 / 2;
                    od2Var.n7[i28].e((-nm.M(z7 ? 35.0f : 22.0f)) - i37, nm.M(9.0f) - i37, M2622, M2622);
                    od2Var.n7[i28].i(z6 ? nm.M(5.0f) : 0.0f);
                    od2Var.n7[i28].l(z6 ? 19.0f : 20.0f);
                    od2Var.n7[i28].a(canvas3);
                    if (md2Var.t != null) {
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
                md2 md2Var2 = (md2) h50.g(1, arrayList2);
                int i57 = md2Var2.b;
                int i58 = md2Var2.c;
                if (md2Var2.A != null) {
                    i57 = nm.Y1(vd2Var.N1, md2Var2.C, i57);
                    i58 = nm.Y1(vd2Var.N1, md2Var2.D, i58);
                }
                i18 = od2Var.tb + i57 + i58;
            } else {
                i18 = 0;
            }
            if (this.s) {
                i19 = 0;
            } else {
                i19 = vd2Var.X2 ? nm.Y1(vd2Var.N1, vd2Var.Z2, od2Var.T1) : od2Var.T1;
            }
            if (this.s || this.l == null) {
                i20 = i17;
                i21 = i16;
            } else {
                int M27 = nm.M(f11) + i18;
                int M28 = nm.M(44.33f);
                ip8 ip8Var = this.l;
                ojc ojcVar6 = od2Var.p5;
                ip8Var.e(((ojcVar6 == null || ojcVar6.public_voters || ojcVar6.multiple_choice) ? aje.C2 : aje.z2).getColor());
                i20 = i17;
                i21 = i16;
                this.l.setBounds(i20, M27, i21, M28 + M27);
                this.l.draw(canvas4);
                if (od2Var.rb != null) {
                    canvas4.save();
                    canvas4.translate(i20, M27);
                    od2Var.rb.k1(od2Var);
                    canvas4.restore();
                }
                if ((!od2Var.c5 && !od2Var.d5 && !od2Var.e5) || z8 || this.C) {
                    int color4 = aje.Y1.getColor();
                    if (od2Var.K2()) {
                        aje.Y1.setColor(od2Var.f2(od2Var.W5.b4() ? aje.mc : aje.ke));
                    } else {
                        aje.Y1.setColor(od2Var.f2(od2Var.W5.b4() ? aje.lc : aje.je));
                    }
                    if (this.C && !z8) {
                        aje.Y1.setAlpha((int) ((255 - i55) * (aje.Y1.getAlpha() / 255.0f)));
                    }
                    float f49 = M27 + i19;
                    canvas4.drawLine((f48 + nm.M(35.0f)) - nm.M(f9), f49, ((f48 + nm.M(35.0f)) + f29) - nm.M(58.0f), f49, aje.Y1);
                    aje.Y1.setColor(color4);
                }
            }
            if (this.s) {
                i18 += i19;
            }
            mq8 mq8Var2 = this.k;
            float b = mq8Var2 == null ? mq8Var2.b() : 0.0f;
            float f50 = (P4 && (uoVar = od2Var.F3) != null && uoVar.isVisible()) ? 1.0f : 0.0f;
            z2 = od2Var.x2;
            float f51 = !z2 ? 1.0f : 0.0f;
            if (z2) {
                f13 = b;
                if (od2Var.E3 != null) {
                    float M29 = ((1.0f - f50) * nm.M(6.0f)) + nm.M(25.0f) + i18;
                    canvas4.save();
                    if (vd2Var.x0) {
                        canvas4.translate(((od2Var.getBackgroundDrawableRight() + vd2Var.i0) + (od2Var.getBackgroundDrawableLeft() + vd2Var.h0)) / f9, M29);
                    } else {
                        canvas4.translate((od2Var.getBackgroundDrawableRight() + od2Var.getBackgroundDrawableLeft()) / f9, M29);
                    }
                    od2Var.E3.setBounds(-1, -1, 1, 1);
                    uo uoVar2 = od2Var.E3;
                    ojc ojcVar7 = od2Var.p5;
                    uoVar2.u(((ojcVar7 == null || ojcVar7.public_voters || ojcVar7.multiple_choice) ? aje.C2 : aje.z2).getColor());
                    od2Var.E3.draw(canvas4);
                    canvas4.restore();
                }
            } else {
                int M30 = nm.M((od2Var.W5.b4() || od2Var.I6 || od2Var.M) ? f9 : 8.0f) + od2Var.getCurrentBackgroundLeft();
                int M31 = nm.M(f11) + i18;
                if (od2Var.W5.b4()) {
                    aje.G2.setColor(od2Var.f2(aje.Ib));
                } else {
                    aje.G2.setColor(od2Var.f2(aje.vd));
                }
                f13 = b;
                od2Var.P2.set(M30, M31, od2Var.G2 + M30, nm.M(44.0f) + M31);
                Drawable drawable3 = drawableArr[0];
                if (drawable3 != null && iArr[0] == i56) {
                    drawable3.setBounds(M30 - nm.M(this.b ? 6.0f : 0.0f), M31, od2Var.G2 + M30, nm.M(44.0f) + M31);
                    drawableArr[0].draw(canvas4);
                }
                if (od2Var.W5.f4() && (mq8Var = this.k) != null) {
                    mq8Var.c(od2Var.f2(od2Var.W5.b4() ? aje.Ib : aje.vd));
                    this.k.setBounds(i20, M31, i21, nm.M(44.0f) + M31);
                    this.k.d((-nm.M(7.0f)) * f50);
                    this.k.draw(canvas4);
                } else if (od2Var.u2 != null) {
                    canvas4.save();
                    canvas4.translate(M30 + od2Var.E2, nm.M(14.5f) + M31);
                    od2Var.u2.draw(canvas4);
                    canvas4.restore();
                }
            }
            if (!P4 || od2Var.F3 == null) {
                f14 = 1.0f;
            } else {
                float M32 = (nm.M(3.0f) * f51) + rh4.z(1.0f, f50, nm.M(6.0f), nm.M(41.0f) + i18);
                canvas4.save();
                if (vd2Var.x0) {
                    canvas4.translate(((od2Var.getBackgroundDrawableRight() + vd2Var.i0) + (od2Var.getBackgroundDrawableLeft() + vd2Var.h0)) / f9, M32);
                } else {
                    canvas4.translate((i20 + i21) / f9, M32);
                }
                od2Var.F3.setBounds(-1, -1, 1, 1);
                uo uoVar3 = od2Var.F3;
                ojc ojcVar8 = od2Var.p5;
                uoVar3.u(((ojcVar8 == null || ojcVar8.public_voters || ojcVar8.multiple_choice) ? aje.C2 : aje.z2).getColor());
                f14 = 1.0f;
                ru3.b(canvas4, od2Var.F3, 1.0f - f13);
                canvas4.restore();
            }
            j(j7);
            canvas4.restore();
            if (f13 >= f14) {
                od2Var.Z(true);
            }
            aa9Var = od2Var.u3;
            if (aa9Var == null) {
                if ((aa9Var.e || aa9Var.f) && (x97Var = od2Var.T6) != null) {
                    canvas4.save();
                    canvas4.clipPath(x97Var.n());
                    Paint paint6 = od2Var.u3.i;
                    xa7 xa7Var2 = od2Var.W5;
                    int f210 = od2Var.f2((xa7Var2 == null || !xa7Var2.b4() || od2Var.W5.t1) ? aje.Fd : aje.Lb);
                    aje.i1();
                    paint6.setColor(aje.q1(0.2f, f210));
                    od2Var.u3.c(canvas4, od2Var.r0, od2Var.x0, x97Var.getBounds(), od2Var.V1(true));
                    canvas.restore();
                    return;
                }
                return;
            }
            return;
        }
        M = od2Var2.l7 - od2Var2.j7;
        compactAvatarColumnWidth = nm.M(11.0f);
        f5 = compactAvatarColumnWidth + M;
        z = vd2Var2.x0;
        if (z) {
        }
        f6 = f5;
        float f282 = od2Var2.j7;
        if (z) {
        }
        float f292 = f282;
        int M42 = (int) (f6 - nm.M(9.0f));
        float f302 = f6 + f292;
        int M52 = (int) (f302 - nm.M(22.0f));
        if (f <= nm.M(8.0f)) {
        }
        if (od2Var.r2 == null) {
        }
        yp8Var = this.m;
        if (yp8Var == null) {
        }
        i8 = i6;
        i9 = i;
        f8 = f6;
        int M142 = nm.M(20.0f) + i7 + od2Var.tb + this.q + od2Var.A3 + i5;
        if (od2Var.k3 == null) {
        }
        if (od2Var.d5) {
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
        P4 = od2Var.W5.P4();
        ojc ojcVar32 = od2Var.p5;
        if (ojcVar32 == null) {
        }
        if (P4) {
        }
        if (od2Var.c5) {
        }
        if (this.C) {
        }
        f12 = 255.0f;
        i14 = (int) f12;
        max = Math.max(od2Var.Y4, (int) r12);
        while (true) {
            i15 = od2Var.Z4;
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
        mq8 mq8Var22 = this.k;
        if (mq8Var22 == null) {
        }
        if (P4) {
        }
        z2 = od2Var.x2;
        if (!z2) {
        }
        if (z2) {
        }
        if (P4) {
        }
        f14 = 1.0f;
        j(j72);
        canvas4.restore();
        if (f13 >= f14) {
        }
        aa9Var = od2Var.u3;
        if (aa9Var == null) {
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((md2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        ip8 ip8Var = this.l;
        if (ip8Var != null) {
            ip8Var.a.setState(StateSet.NOTHING);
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
    public final void i(xa7 xa7Var, boolean z) {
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
        jd9 jd9Var;
        int i2;
        int i3;
        boolean z10;
        CharSequence charSequence2;
        int i4;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        md2 md2Var;
        Boolean bool;
        wu9 W;
        TLRPC.TL_messageMediaToDo tL_messageMediaToDo;
        CharSequence charSequence3;
        int M;
        int i7;
        jd9 jd9Var2;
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
        md2 md2Var2;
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
        f0f f0fVar;
        rjc rjcVar;
        CharSequence ellipsize;
        uo uoVar;
        int currentTime;
        int i15;
        TLRPC.Message message2;
        f0f f0fVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i16;
        boolean z17;
        int i17;
        xa7 xa7Var2 = xa7Var;
        od2 od2Var = this.a;
        jd9 jd9Var3 = od2Var.R;
        ArrayList arrayList5 = od2Var.W4;
        int i18 = od2Var.g6;
        if (od2Var.s5 == null) {
            od2Var.s5 = new zne();
        }
        od2Var.e5 = false;
        od2Var.C0(0);
        od2Var.D9 = true;
        od2Var.N9 = !od2Var.A6;
        od2Var.R1 = false;
        int min = Math.min(nm.M(500.0f), xa7Var2.q1());
        od2Var.j7 = nm.M(31.0f) + min;
        TLRPC.MessageMedia s1 = xa7.s1(xa7Var2.k);
        boolean z18 = s1 instanceof TLRPC.TL_messageMediaPoll;
        if (z18) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s1;
            ojc ojcVar = tL_messageMediaPoll.poll;
            boolean z19 = ojcVar.quiz;
            z5 = ojcVar.public_voters;
            boolean z20 = ojcVar.multiple_choice;
            int i19 = tL_messageMediaPoll.results.total_voters;
            this.H = ojcVar.close_date - ConnectionsManager.getInstance(i18).getCurrentTime() < 60 ? 0.0f : 1.0f;
            ojc ojcVar2 = tL_messageMediaPoll.poll;
            boolean z21 = ojcVar2.closed;
            od2Var.d5 = z21;
            z2 = z18;
            od2Var.e5 = xa7Var2.M0;
            this.v = ojcVar2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = ojcVar2.question;
            if (z21) {
                L02 = ki6.L0(2131750613);
            } else {
                boolean z22 = ojcVar2.quiz;
                boolean z23 = ojcVar2.public_voters;
                L02 = z22 ? ki6.L0(z23 ? 2131746009 : 2131754201) : z23 ? ki6.L0(2131746152) : ki6.L0(2131754202);
            }
            L0 = L02;
            od2Var.p5 = tL_messageMediaPoll.poll;
            rjc rjcVar2 = tL_messageMediaPoll.results;
            od2Var.q5 = rjcVar2.results;
            od2Var.r5 = rjcVar2.total_voters;
            CharSequence charSequence6 = xa7Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(rjcVar2.solution)) {
                xa7Var2.m0();
                this.d = xa7Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = od2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = od2Var.j7 - nm.M(38.0f);
                this.e = M2 - nm.M(18.0f);
                this.f = 0;
                rjc rjcVar3 = tL_messageMediaPoll.results;
                if (rjcVar3 == null || rjcVar3.solution_media == null) {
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
                        this.n = new yp8(i18, od2Var, od2Var.pc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                    }
                    z17 = z19;
                    i17 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(xa7Var2, tL_messageMediaPoll.results.solution_media, xa7Var, i17, up8.c(-3, xa7Var2.k), !z);
                    yp8 yp8Var = this.n;
                    if (yp8Var.W) {
                        this.f = yp8Var.f(i17);
                    }
                    if (od2Var.R0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(ki6.L0(2131746010), aje.S2, min - nm.M(30.0f), TextUtils.TruncateAt.END), aje.S2, min - nm.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                ua7 ua7Var = new ua7(xa7Var2, this.d, aje.U2, i17 - nm.M(11.0f));
                od2Var.w3 = ua7Var;
                int M3 = nm.M(37.0f) + ua7Var.b();
                int i20 = this.f;
                this.g = M3 + (i20 > 0 ? i20 + nm.M(14.0f) : 0);
                z3 = false;
                od2Var.db = nn.update(0, (View) od2Var, false, od2Var.db, (ArrayList<ta7>) od2Var.w3.f);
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
            od2Var.d5 = false;
            this.v = false;
            osc oscVar = ((TLRPC.TL_messageMediaToDo) s1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = oscVar.title;
            L0 = ki6.L0((!oscVar.others_can_complete || xa7Var2.D0() == b6f.h(i18).e()) ? 2131748102 : 2131748227);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (xa7Var2.M2 && (message2 = xa7Var2.k) != null && (f0fVar2 = message2.translatedPoll) != null && (tL_textWithEntities2 = f0fVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        od2Var.c5 = xa7Var2.i5();
        this.w = xa7Var2.P2();
        float f4 = f;
        this.x = esg.a(zq8.a(xa7Var2), 7);
        if (od2Var.c5) {
            xa7Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = nz3.l(new SpannableStringBuilder(tL_textWithEntities.text), aje.I2.getFontMetricsInt(), false);
        ArrayList<TLRPC.MessageEntity> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable P5 = xa7.P5(l, arrayList6, aje.I2.getFontMetricsInt(), true);
            xa7.a(P5, tL_textWithEntities.entities, od2Var.W5.b4());
            charSequence = P5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, aje.I2, (nm.M(2.0f) + min) - (od2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        od2Var.r2 = staticLayout;
        od2Var.cb = nn.update(0, (View) od2Var, false, od2Var.cb, staticLayout);
        StaticLayout staticLayout2 = od2Var.r2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i21 = 0; i21 < lineCount; i21++) {
                f2 = 0.0f;
                if (od2Var.r2.getLineLeft(i21) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, aje.N2, min, truncateAt), aje.N2, (nm.M(2.0f) + min) - (od2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        od2Var.k3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = ki6.a0;
            if (!z8) {
                i15 = 0;
                if (z25) {
                    od2Var.m3 = -((int) Math.ceil(od2Var.k3.getLineLeft(0)));
                }
                od2Var.m3 = i15;
            } else if (z25) {
                i15 = 0;
                od2Var.m3 = i15;
            } else {
                od2Var.m3 = (int) Math.ceil(r7 - od2Var.k3.getLineWidth(0));
            }
        }
        int M4 = min - nm.M(xa7Var2.b4() ? 28.0f : 8.0f);
        float f5 = f2;
        if (od2Var.p6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? aje.C2 : aje.z2;
            if (z24) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo2 = (TLRPC.TL_messageMediaToDo) s1;
                ellipsize = (od2Var.W5.b4() || od2Var.W5.D0() < 0 || tL_messageMediaToDo2.todo.others_can_complete) ? ki6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompleted", Integer.valueOf(xa7.C0(tL_messageMediaToDo2))) : ki6.J(tL_messageMediaToDo2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(xa7.C0(tL_messageMediaToDo2)), fj3.k(b6f.w0, od2Var.W5.d1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? ki6.L0(2131747698) : ki6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? ki6.L0(2131747699) : ki6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!od2Var.d5 && z2) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) s1;
                int i22 = tL_messageMediaPoll2.poll.close_date;
                if (i22 > 0 && (currentTime = i22 - ConnectionsManager.getInstance(i18).getCurrentTime()) > 0) {
                    ojc ojcVar3 = tL_messageMediaPoll2.poll;
                    boolean z26 = ojcVar3.hide_results_until_close && !ojcVar3.creator;
                    wz2 wz2Var = this.j;
                    if (wz2Var == null) {
                        wz2Var = new wz2(new j61(this, z26, (byte) 3));
                        this.j = wz2Var;
                    }
                    z9 = z5;
                    wz2Var.a(currentTime);
                    uo uoVar2 = od2Var.F3;
                    if (uoVar2 == null) {
                        uo uoVar3 = new uo(false, true, true);
                        od2Var.F3 = uoVar3;
                        uoVar3.setCallback(od2Var);
                        uoVar2 = od2Var.F3;
                        uoVar2.b = 17;
                        uoVar2.N = nm.q.x;
                    }
                    uoVar2.w(nm.M(11.0f));
                    od2Var.F3.u(((z9 || z6) ? aje.C2 : aje.z2).getColor());
                    od2Var.F3.t(ki6.M(currentTime, z26), !z, true);
                    uoVar = od2Var.E3;
                    if (uoVar == null) {
                        uo uoVar4 = new uo(false, true, true);
                        od2Var.E3 = uoVar4;
                        uoVar4.setCallback(od2Var);
                        uoVar = od2Var.E3;
                        uoVar.b = 17;
                        uoVar.N = nm.q.x;
                    }
                    uoVar.w(nm.M(13.0f));
                    od2Var.E3.u(((!z9 || z6) ? aje.C2 : aje.z2).getColor());
                    od2Var.E3.t(ellipsize, !z, true);
                    od2Var.D3 = null;
                }
            }
            z9 = z5;
            wz2 wz2Var2 = this.j;
            if (wz2Var2 != null) {
                wz2Var2.b();
            }
            od2Var.F3 = null;
            uoVar = od2Var.E3;
            if (uoVar == null) {
            }
            uoVar.w(nm.M(13.0f));
            od2Var.E3.u(((!z9 || z6) ? aje.C2 : aje.z2).getColor());
            od2Var.E3.t(ellipsize, !z, true);
            od2Var.D3 = null;
        }
        od2Var.l3(xa7Var2);
        e(z24 ? 30 : gj7.w1(i18).r4.X.f());
        if (!z2 || (rjcVar = ((TLRPC.TL_messageMediaPoll) s1).results) == null) {
            ke0 ke0Var = this.I;
            if (ke0Var != null) {
                ke0Var.d(null, false);
            }
        } else {
            ke0 ke0Var2 = this.I;
            if (ke0Var2 != null) {
                ke0Var2.d(rjcVar.recent_voters, !z);
            }
        }
        if (!this.B && od2Var.f5 && od2Var.g5) {
            try {
                od2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = od2Var.R0 && (od2Var.f5 || od2Var.h5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = od2Var.V4;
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
                md2 md2Var3 = (md2) obj5;
                md2Var3.b();
                od2 od2Var2 = md2Var3.E;
                nn.release(od2Var2, md2Var3.r);
                md2Var3.r = null;
                nn.release(od2Var2, md2Var3.B);
                md2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = od2Var.R0 && (od2Var.c5 || od2Var.d5 || od2Var.e5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    md2 md2Var4 = (md2) arrayList2.get(i24);
                    int i25 = md2Var4.f;
                    md2Var4.d = (int) Math.ceil(((md2Var4.d - i25) * this.r) + i25);
                    float f7 = md2Var4.h;
                    md2Var4.g = ((md2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            od2Var.f5 = false;
            od2Var.j5 = -1;
            vfa B = vfa.B(i18);
            xa7 xa7Var3 = od2Var.W5;
            bArr = xa7Var3 == null ? null : (byte[]) B.w.get("poll_" + xa7Var3.I1());
        }
        int i26 = xa7Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = od2Var.r2;
        int height = i26 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i27 = 100;
        if (z2) {
            od2Var.z1 = true;
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll3 = (TLRPC.TL_messageMediaPoll) s1;
            if (tL_messageMediaPoll3.attached_media != null) {
                if (this.m == null) {
                    yp8 yp8Var2 = new yp8(i18, od2Var, od2Var.pc, false);
                    this.m = yp8Var2;
                    yp8Var2.b.q0(od2Var.W0);
                }
                int M5 = ((od2Var.j7 - nm.M(13.0f)) - nm.M(2.0f)) - nm.M(2.0f);
                arrayList3 = arrayList2;
                jd9Var = jd9Var3;
                i2 = min;
                obj3 = nn.class;
                obj4 = kz3.class;
                this.m.o(xa7Var2, tL_messageMediaPoll3.attached_media, xa7Var, M5, up8.c(-2, xa7Var2.k), !z);
                yp8 yp8Var3 = this.m;
                if (yp8Var3.W) {
                    this.o = M5;
                    int f8 = yp8Var3.f(M5);
                    this.p = f8;
                    int M6 = nm.M(4.0f) + nm.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (od2Var.R0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                jd9Var = jd9Var3;
                i2 = min;
                obj3 = nn.class;
                obj4 = kz3.class;
            }
            goe.b(tL_messageMediaPoll3.poll, b6f.h(i18).e());
            ojc ojcVar4 = tL_messageMediaPoll3.poll;
            ArrayList<TLRPC.PollAnswer> arrayList9 = ojcVar4.shuffled_answers;
            if (arrayList9 == null) {
                arrayList9 = ojcVar4.answers;
            }
            ArrayList<TLRPC.PollAnswer> arrayList10 = arrayList9;
            int size3 = ojcVar4.answers.size();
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
                xa7 xa7Var4 = od2Var.W5;
                int i33 = i29;
                if (!xa7Var4.M2 || (message = xa7Var4.k) == null || (f0fVar = message.translatedPoll) == null) {
                    i8 = i30;
                } else {
                    ArrayList arrayList11 = f0fVar.b;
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
                CharSequence n = nz3.n(new SpannableStringBuilder(pollAnswer.text.text), aje.I2.getFontMetricsInt(), false, null, 0, 1.0f, i36);
                ArrayList<TLRPC.MessageEntity> arrayList13 = pollAnswer.text.entities;
                if (arrayList13 != null) {
                    Spannable Q5 = xa7.Q5(n, arrayList13, aje.J2.getFontMetricsInt(), true, 1.2f, i36);
                    z12 = z11;
                    xa7.a(Q5, pollAnswer.text.entities, od2Var.W5.b4());
                    charSequence4 = Q5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = ((nn[]) spannable.getSpans(0, charSequence5.length(), obj3)).length + ((kz3[]) spannable.getSpans(0, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = 0;
                }
                i31 = i36 + i9;
                if (arrayList != null) {
                    for (int i37 = 0; i37 < arrayList.size(); i37++) {
                        TLRPC.PollAnswer pollAnswer4 = ((md2) arrayList.get(i37)).s;
                        if (pollAnswer4 == pollAnswer || (pollAnswer4 != null && Arrays.equals(((md2) arrayList.get(i37)).s.option, pollAnswer.option))) {
                            md2Var2 = (md2) arrayList.get(i37);
                            break;
                        }
                    }
                }
                md2Var2 = null;
                md2 md2Var5 = new md2(od2Var);
                if (md2Var2 != null) {
                    md2Var5.v = md2Var2.v;
                    md2Var5.w = md2Var2.w;
                    md2Var5.x = md2Var2.x;
                    md2Var2.x = null;
                } else {
                    int f22 = od2Var.f2(aje.c6);
                    md2Var5.v = f22;
                    md2Var5.w = aje.W(f22, 0, 0);
                }
                if (md2Var5.x == null) {
                    md2Var5.x = new wp8(i18, od2Var);
                }
                String c = up8.c(pollAnswer.unshuffled_index, xa7Var2.k);
                wp8 wp8Var = md2Var5.x;
                wp8Var.f = this.u;
                md2 md2Var6 = md2Var2;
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
                xa7Var2 = xa7Var;
                wp8Var.g(xa7Var2, pollAnswer.media, xa7Var, c, !z);
                if (od2Var.R0) {
                    md2Var5.a();
                }
                md2Var5.w.setCallback(od2Var);
                md2Var5.s = pollAnswer5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, aje.J2, i2 - nm.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                md2Var5.p = staticLayout5;
                md2Var5.o = false;
                md2Var5.r = nn.update(0, (View) od2Var, false, md2Var5.r, staticLayout5);
                md2Var5.b = nm.M(52.0f) + i39;
                md2Var5.c = md2Var5.p.getHeight();
                md2Var5.u = z29;
                if (md2Var6 != null && md2Var6.u != z29) {
                    StaticLayout staticLayout6 = md2Var6.p;
                    md2Var5.A = staticLayout6;
                    md2Var5.B = nn.update(0, (View) od2Var, false, md2Var5.B, staticLayout6);
                    md2Var5.C = md2Var6.b;
                    md2Var5.D = md2Var6.c;
                }
                arrayList5.add(md2Var5);
                arrayList8.add(md2Var5);
                int v = g59.v(26.66f, md2Var5.c, i39);
                int lineCount2 = md2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? md2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && md2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - nm.M(10.0f)) - lineWidth;
                if (!tL_messageMediaPoll3.results.results.isEmpty()) {
                    int size6 = tL_messageMediaPoll3.results.results.size();
                    int i41 = 0;
                    while (i41 < size6) {
                        pjc pjcVar = tL_messageMediaPoll3.results.results.get(i41);
                        int i42 = v;
                        int i43 = size6;
                        if (Arrays.equals(md2Var5.s.option, pjcVar.option)) {
                            wp8 wp8Var2 = md2Var5.x;
                            if (wp8Var2 != null) {
                                boolean z31 = !od2Var.p6 && (od2Var.c5 || od2Var.e5 || od2Var.d5 || (this.x && (!this.v || this.w)));
                                wp8Var2.H.a(z31, (md2Var6 == null || z) ? false : true);
                                wp8 wp8Var3 = md2Var5.x;
                                int i44 = pjcVar.voters;
                                if (md2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                wp8Var3.i(i44, z16);
                                md2Var5.x.h(pjcVar.recent_voters, (md2Var6 == null || z) ? false : true);
                                float e = md2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) nm.M(10.0f)) > e;
                                md2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i12 = i42;
                                } else {
                                    md2Var5.c = nm.M(22.0f) + md2Var5.c;
                                    i12 = nm.M(22.0f) + i42;
                                }
                                z14 = true;
                            } else {
                                i12 = i42;
                                z14 = false;
                            }
                            md2Var5.i = pjcVar.chosen;
                            int i45 = pjcVar.voters;
                            md2Var5.j = i45;
                            md2Var5.l = pjcVar.correct;
                            if ((od2Var.c5 || od2Var.d5 || od2Var.e5 || (this.x && (!this.v || this.w))) && (i13 = tL_messageMediaPoll3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = trh.a(i45 / i13, f3, f4) * 100.0f;
                                i14 = (int) a;
                                md2Var5.d = i14;
                                md2Var5.e = a - i14;
                            } else {
                                f3 = f5;
                                md2Var5.d = 0;
                                md2Var5.e = f3;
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
                                md2Var5.x.H.a(false, (md2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i46 = 0;
                                while (i46 < size7) {
                                    arrayList4 = arrayList3;
                                    md2 md2Var7 = (md2) arrayList4.get(i46);
                                    if (Arrays.equals(md2Var5.s.option, md2Var7.s.option)) {
                                        md2Var5.f = md2Var7.d;
                                        md2Var5.h = md2Var7.g;
                                        md2Var5.k = md2Var7.i;
                                        break;
                                    }
                                    i46++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = md2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i11 = i33;
                                        od2Var.j5 = i11;
                                        od2Var.f5 = true;
                                        od2Var.g5 = true;
                                        bArr3 = null;
                                    } else {
                                        i11 = i33;
                                    }
                                    if (od2Var.c5 || this.w || !this.v) {
                                        contains = od2Var.W5.x1.contains(md2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = od2Var.n7;
                                        if (contains) {
                                            checkBoxBaseArr[i11].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i11].g(false, false);
                                        }
                                    } else {
                                        od2Var.n7[i11].g(md2Var5.i, false);
                                    }
                                    od2Var.n7[i11].e = 0.85f;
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
                            if (od2Var.c5) {
                            }
                            contains = od2Var.W5.x1.contains(md2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = od2Var.n7;
                            if (contains) {
                            }
                            od2Var.n7[i11].e = 0.85f;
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
                if (od2Var.c5) {
                }
                contains = od2Var.W5.x1.contains(md2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = od2Var.n7;
                if (contains) {
                }
                od2Var.n7[i11].e = 0.85f;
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
            hd2 hd2Var = od2Var.rb;
            if (hd2Var == null || !hd2Var.Y() || !tL_messageMediaPoll3.poll.open_answers || od2Var.d5 || xa7Var2.r1 || xa7Var2.w3() || tL_messageMediaPoll3.poll.answers.size() >= gj7.w1(i47).r4.X.f()) {
                height = i48;
            } else {
                if (this.l == null) {
                    ip8 ip8Var = new ip8(od2Var.getContext(), od2Var.pc);
                    this.l = ip8Var;
                    ip8Var.setCallback(od2Var);
                    ip8Var.a.setCallback(od2Var);
                }
                this.s = true;
                hd2 hd2Var2 = od2Var.rb;
                int P = hd2Var2 != null ? hd2Var2.P(od2Var) : 0;
                boolean z33 = P > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(nm.M(44.33f), P);
                od2Var.T1 = max;
                height = i48 + max;
            }
            int size8 = arrayList16.size();
            int i49 = 0;
            while (i49 < size8) {
                Object obj9 = arrayList16.get(i49);
                i49++;
                md2 md2Var8 = (md2) obj9;
                md2Var8.b();
                md2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i27;
        } else {
            Object obj10 = nn.class;
            Object obj11 = kz3.class;
            jd9Var = jd9Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (s1 instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo3 = (TLRPC.TL_messageMediaToDo) s1;
                int size9 = tL_messageMediaToDo3.todo.list.size();
                int i50 = height;
                int i51 = 0;
                int i52 = 0;
                while (i51 < size9) {
                    nsc nscVar = tL_messageMediaToDo3.todo.list.get(i51);
                    int i53 = i52;
                    CharSequence n2 = nz3.n(new SpannableStringBuilder(nscVar.title.text), aje.I2.getFontMetricsInt(), false, null, 0, 1.0f, i53);
                    ArrayList<TLRPC.MessageEntity> arrayList18 = nscVar.title.entities;
                    if (arrayList18 != null) {
                        Spannable Q52 = xa7.Q5(n2, arrayList18, aje.J2.getFontMetricsInt(), true, 1.2f, i53);
                        xa7.a(Q52, nscVar.title.entities, od2Var.W5.b4());
                        charSequence2 = Q52;
                    } else {
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i4 = size9;
                        i5 = i51;
                        obj = obj10;
                        i6 = ((nn[]) spannable2.getSpans(0, charSequence2.length(), obj)).length + ((kz3[]) spannable2.getSpans(0, charSequence2.length(), obj2)).length;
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
                            md2Var = (md2) arrayList17.get(i54);
                            nsc nscVar2 = md2Var.t;
                            if (nscVar2 == nscVar || (nscVar2 != null && nscVar2.id == nscVar.id)) {
                                break;
                            }
                        }
                    }
                    md2Var = null;
                    Boolean E = vfa.B(i18).E(xa7Var2, nscVar);
                    md2 md2Var9 = new md2(od2Var);
                    md2Var9.q = md2Var != null ? md2Var.q : null;
                    if (md2Var != null) {
                        md2Var9.v = md2Var.v;
                        W = md2Var.w;
                        md2Var9.w = W;
                        bool = E;
                    } else {
                        int f23 = od2Var.f2(aje.c6);
                        md2Var9.v = f23;
                        bool = E;
                        W = aje.W(f23, 0, 0);
                        md2Var9.w = W;
                    }
                    W.setCallback(od2Var);
                    if (md2Var != null) {
                        md2Var9.y = md2Var.y;
                        md2Var9.z = md2Var.z;
                        md2Var.y = null;
                        md2Var.z = null;
                    }
                    if (md2Var9.y == null) {
                        md2Var9.y = new sd0();
                    }
                    if (md2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(od2Var);
                        md2Var9.z = imageReceiver;
                        imageReceiver.o0(nm.M(20.0f));
                    }
                    if (od2Var.R0) {
                        md2Var9.a();
                    }
                    md2Var9.i = false;
                    if (tL_messageMediaToDo3.completions.isEmpty()) {
                        obj10 = obj;
                    } else {
                        ArrayList<lsc> arrayList19 = tL_messageMediaToDo3.completions;
                        int size10 = arrayList19.size();
                        obj10 = obj;
                        int i55 = 0;
                        while (i55 < size10) {
                            lsc lscVar = arrayList19.get(i55);
                            int i56 = i55 + 1;
                            ArrayList<lsc> arrayList20 = arrayList19;
                            lsc lscVar2 = lscVar;
                            int i57 = size10;
                            if (lscVar2.id == nscVar.id) {
                                md2Var9.i = true;
                                obj11 = obj2;
                                tL_messageMediaToDo = tL_messageMediaToDo3;
                                TLObject f24 = gj7.w1(i18).f2(fj3.n(lscVar2.completed_by));
                                md2Var9.y.n(f24);
                                md2Var9.z.S(f24, md2Var9.y, null);
                                md2Var9.q = new qfe(fj3.l(f24), 12.0f);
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
                        md2Var9.i = bool.booleanValue();
                    }
                    if (!md2Var9.i || xa7Var2.q()) {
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
                    md2Var9.t = nscVar;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, aje.J2, i2 - nm.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    md2Var9.p = staticLayout7;
                    md2Var9.r = nn.update(0, (View) od2Var, false, md2Var9.r, staticLayout7);
                    md2Var9.b = nm.M(52.0f) + i50;
                    md2Var9.c = md2Var9.p.getHeight();
                    md2Var9.u = false;
                    if (md2Var != null && md2Var.u) {
                        StaticLayout staticLayout8 = md2Var.p;
                        md2Var9.A = staticLayout8;
                        md2Var9.B = nn.update(0, (View) od2Var, false, md2Var9.B, staticLayout8);
                        md2Var9.C = md2Var.b;
                        md2Var9.D = md2Var.c;
                    }
                    arrayList5.add(md2Var9);
                    arrayList8.add(md2Var9);
                    i50 = g59.v(26.66f, md2Var9.c, i50);
                    od2Var.n7[i5].g(md2Var9.i, !z);
                    od2Var.n7[i5].e = 1.0f;
                    i51 = i5 + 1;
                    tL_messageMediaToDo3 = tL_messageMediaToDo;
                    size9 = i4;
                }
                int size11 = arrayList17.size();
                int i58 = 0;
                while (i58 < size11) {
                    Object obj12 = arrayList17.get(i58);
                    i58++;
                    md2 md2Var10 = (md2) obj12;
                    ImageReceiver imageReceiver2 = md2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.J();
                        md2Var10.z = null;
                    }
                }
                height = i50;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = od2Var.j7 - nm.M(76.0f);
        int size12 = arrayList5.size();
        for (int i59 = 0; i59 < size12; i59++) {
            ((md2) arrayList5.get(i59)).g = Math.max(nm.M(5.0f) / M8, r6.d / 100.0f);
        }
        od2Var.setMessageObjectInternal(xa7Var2);
        this.b = false;
        if (!od2Var.p6 || od2Var.x2) {
            this.b = true;
            M = nm.M(13.0f) + height;
        } else {
            M = height - nm.M(10.0f);
        }
        int M9 = nm.M(73.0f);
        int i60 = od2Var.tb;
        od2Var.y0 = M9 + i60 + M;
        if (od2Var.L) {
            od2Var.tb = i60 - nm.M(1.0f);
        }
        od2Var.H2 = false;
        if (z9 || z6) {
            int i61 = 0;
            int i62 = 0;
            i7 = 3;
            while (i61 < 3) {
                i62 = Math.max(i62, (int) Math.ceil(aje.G2.measureText(i61 == 0 ? ki6.L0(2131746674) : i61 == 1 ? ki6.L0(2131746720) : ki6.L0(2131747699))));
                i61++;
            }
            int extraTimeX = od2Var.getExtraTimeX() + od2Var.V9 + (xa7Var2.b4() ? nm.M(20.0f) : 0);
            jd9Var.getClass();
            jd9Var2 = jd9Var;
            if (jd9Var2.p && !od2Var.H2() && extraTimeX >= ((od2Var.j7 - nm.M(76.0f)) - i62) / 2) {
                od2Var.y0 = nm.M(18.0f) + od2Var.y0;
                od2Var.H2 = true;
            }
        } else {
            jd9Var2 = jd9Var;
            i7 = 3;
        }
        jd9Var2.getClass();
        if (jd9Var2.p) {
            return;
        }
        jd9Var2.o(i2, i7);
        od2Var.y0 = g59.v(12.0f, jd9Var2.m, od2Var.y0);
        int extraTimeX2 = od2Var.getExtraTimeX() + od2Var.V9 + (xa7Var2.b4() ? nm.M(20.0f) : 0);
        if (od2Var.H2() || extraTimeX2 < (od2Var.j7 - nm.M(24.0f)) - jd9Var2.r) {
            return;
        }
        od2Var.y0 = nm.M(16.0f) + od2Var.y0;
        jd9Var2.k -= nm.M(16.0f);
    }

    public final void j(long j) {
        ke0 ke0Var;
        xa7 xa7Var;
        od2 od2Var = this.a;
        ArrayList arrayList = od2Var.W4;
        if (od2Var.f5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = od2Var.n5 + j;
            od2Var.n5 = f;
            if (f >= 500.0f) {
                od2Var.n5 = 500.0f;
                f = 500.0f;
            }
            if (od2Var.m5) {
                od2Var.k5 = (nm.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                od2Var.k5 = 4.0f - ((1.0f - nm.F.getInterpolation(f / 500.0f)) * (od2Var.l5 ? 360 : yv7.s4));
            }
            if (od2Var.n5 == 500.0f) {
                boolean z = od2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    od2Var.k5 = -266.0f;
                }
                od2Var.m5 = !z;
                if (od2Var.l5) {
                    od2Var.l5 = false;
                }
                od2Var.n5 = 0.0f;
            }
            od2Var.invalidate();
        }
        if (!od2Var.x5 || ((xa7Var = od2Var.W5) != null && xa7Var.L0)) {
            float f2 = od2Var.y5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                od2Var.y5 = f3;
                if (f3 < 0.0f) {
                    od2Var.y5 = 0.0f;
                }
                od2Var.invalidate();
            }
        } else {
            float f4 = od2Var.y5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                od2Var.y5 = f5;
                if (f5 > 1.0f) {
                    od2Var.y5 = 1.0f;
                }
                od2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = od2Var.X4 + j;
            od2Var.X4 = f6;
            if (f6 >= 300.0f) {
                od2Var.X4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = nm.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                od2Var.f5 = false;
                if (od2Var.h5 && od2Var.i5 && (ke0Var = this.I) != null) {
                    ke0Var.d(null, false);
                }
                od2Var.h5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((md2) arrayList.get(i)).k = false;
                }
            }
            od2Var.invalidate();
        }
    }
}
