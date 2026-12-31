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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mc2 {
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
    public final hc2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public jy2 j;
    public jn8 k;
    public gm8 l;
    public wm8 m;
    public wm8 n;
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

    public mc2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new wa((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            fc2 fc2Var = (fc2) arrayList.get(i2);
            int i3 = fc2Var.d;
            if (i3 > 0) {
                fc2Var.d = i3 + 1;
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
        pn pnVar;
        boolean z3;
        boolean z4;
        CharacterStyle[] characterStyleArr;
        CharacterStyle[] characterStyleArr2;
        pf9 pf9Var;
        hc2 hc2Var = this.a;
        x96 x96Var = hc2Var.A4;
        nc2 nc2Var = hc2Var.Vb;
        if ((this.d instanceof Spannable) && hc2Var.w3 != null && hc2Var.z4 == -1 && !hc2Var.Rc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (hc2Var.B4 == 1 || hc2Var.y4 != null))) {
                int x = (int) motionEvent.getX();
                int V1 = (int) hc2Var.V1(motionEvent);
                float f2 = x;
                float f3 = hc2Var.A5;
                if (f2 >= f3) {
                    float f4 = V1;
                    float f5 = hc2Var.B5;
                    if (f4 >= f5) {
                        x77 x77Var = hc2Var.w3;
                        if (f2 <= f3 + x77Var.c && f4 <= f5 + x77Var.c(nc2Var)) {
                            int i = (int) (f4 - hc2Var.B5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < hc2Var.w3.f.size() && ((w77) hc2Var.w3.f.get(i3)).t(hc2Var.w3.f, nc2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                w77 w77Var = (w77) hc2Var.w3.f.get(i2);
                                float f6 = hc2Var.A5;
                                if (w77Var.p()) {
                                    try {
                                        f = hc2Var.w3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        qe4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int t = (int) (i - w77Var.t(hc2Var.w3.f, nc2Var));
                                int lineForVertical = w77Var.e.getLineForVertical(t);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = w77Var.n + w77Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = w77Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + w77Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, dff.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, pn.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof bff) || bff.h) && !pm.E1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof pn) {
                                                pn pnVar2 = hc2Var.w4;
                                                if (pnVar2 == null || pnVar2 != characterStyle2) {
                                                    hc2Var.x3(1);
                                                    hc2Var.w4 = (pn) characterStyleArr3[0];
                                                    hc2Var.B4 = 1;
                                                }
                                            } else {
                                                ba6 ba6Var = hc2Var.x4;
                                                if (ba6Var == null || ba6Var.i != characterStyle2) {
                                                    x96Var.l(ba6Var, true);
                                                    float[] fArr = hc2.Se;
                                                    ba6 ba6Var2 = new ba6(characterStyleArr3[0], hc2Var.Dc, f7, t, 0);
                                                    hc2Var.x4 = ba6Var2;
                                                    ba6Var2.d(ave.u0(hc2Var.W5.c4() ? ave.xc : ave.we, hc2Var.Dc));
                                                    if (w77Var.M && (pf9Var = hc2Var.v8) != null) {
                                                        hc2Var.x4.d(ave.q1(ave.I.o() ? 0.13f : 0.1f, pf9Var.h()));
                                                    }
                                                    hc2Var.C0 = i2;
                                                    hc2Var.B0 = -1;
                                                    hc2Var.B4 = 1;
                                                    try {
                                                        q96 b = hc2Var.x4.b();
                                                        int[] f22 = hc2.f2(spannable, hc2Var.x4.i);
                                                        int i6 = f22[0];
                                                        int i7 = w77Var.n;
                                                        int i8 = i6 - i7;
                                                        f22[0] = i8;
                                                        f22[1] = f22[1] - i7;
                                                        b.d(w77Var.e, i8, 0.0f);
                                                        w77Var.e.getSelectionPath(f22[0], f22[1], b);
                                                        if (f22[1] >= w77Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < hc2Var.w3.f.size()) {
                                                                w77 w77Var2 = (w77) hc2Var.w3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = w77Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, dff.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        qe4.g(e, z4);
                                                                        x96Var.a(hc2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                        hc2Var.Qc = z4;
                                                                        hc2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = w77Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                ba6 ba6Var3 = hc2Var.x4;
                                                                if (characterStyle3 != ba6Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                q96 b2 = ba6Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(w77Var2.e, i5, w77Var2.t(hc2Var.w3.f, nc2Var) - w77Var.t(hc2Var.w3.f, nc2Var));
                                                                    int i12 = (f22[z3 ? 1 : 0] + w77Var.n) - w77Var2.n;
                                                                    w77Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < w77Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    qe4.g(e, z4);
                                                                    x96Var.a(hc2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                    hc2Var.Qc = z4;
                                                                    hc2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (f22[i5] <= w77Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                w77 w77Var3 = (w77) hc2Var.w3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = w77Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, dff.class);
                                                                } else {
                                                                    int i16 = w77Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                ba6 ba6Var4 = hc2Var.x4;
                                                                if (characterStyle4 != ba6Var4.i) {
                                                                    break;
                                                                }
                                                                q96 b3 = ba6Var4.b();
                                                                i13 -= w77Var3.w;
                                                                int i17 = f22[0];
                                                                int i18 = w77Var.n;
                                                                int i19 = w77Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (f22[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(w77Var3.e, i20, i13);
                                                                w77Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > w77Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    x96Var.a(hc2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                    hc2Var.Qc = z4;
                                                    hc2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            hc2Var.Qc = z4;
                                            hc2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof pn) && (pnVar = hc2Var.w4) == characterStyle5) {
                                            if (hc2Var.Eb.F1(pnVar)) {
                                                z = true;
                                                try {
                                                    hc2Var.x3(1);
                                                    hc2Var.w4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    qe4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            hc2Var.x3(1);
                                            hc2Var.w4 = null;
                                        } else {
                                            ba6 ba6Var5 = hc2Var.x4;
                                            if (ba6Var5 != null && characterStyle5 == (characterStyle = ba6Var5.i)) {
                                                hc2Var.Eb.J(hc2Var, characterStyle, false);
                                                hc2Var.x3(1);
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
                hc2Var.x3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                hc2Var.y4 = null;
                hc2Var.u3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        hc2 hc2Var = this.a;
        z77 z77Var = hc2Var.W5;
        if (z77Var != null) {
            mfc r1 = z77.r1(z77Var);
            if (r1 instanceof hgc) {
                hgc hgcVar = (hgc) r1;
                byte b = 0;
                if (hc2Var.n7 != null) {
                    int min = Math.min(hgcVar.poll.answers.size(), hc2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = hc2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                apc apcVar = hgcVar.results;
                boolean z3 = hc2Var.c5;
                boolean z4 = (z3 || hc2Var.d5 || !this.w || apcVar == null || apcVar.total_voters == 0 || !hgcVar.poll.creator) ? false : true;
                boolean z5 = (z3 || hc2Var.d5 || this.x) ? false : true;
                soc socVar = hgcVar.poll;
                boolean z6 = socVar.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = rf6.M0(2131746708, null);
                    b = 84;
                } else if (!z4 || (socVar.multiple_choice && z5 && z2)) {
                    if (socVar.multiple_choice && z5) {
                        charSequence = rf6.M0(2131746687, null);
                        b = 83;
                    } else if (!hc2Var.p6 && z6 && ((z3 && (!this.v || this.w)) || (hc2Var.d5 && apcVar.total_voters != 0))) {
                        charSequence = rf6.a0(null, null, 2131746636, Integer.valueOf(apcVar.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = rf6.a0(null, null, 2131746636, Integer.valueOf(apcVar.total_voters));
                    b = 80;
                } else if (z77Var.M0) {
                    charSequence = pm.K2(rf6.M0(2131746642, null), false, -pm.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = pm.I2(rf6.G(apcVar.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        jn8 jn8Var = new jn8(hc2Var, hc2Var.Dc);
                        this.k = jn8Var;
                        jn8Var.setCallback(hc2Var);
                        jn8Var.a.setCallback(hc2Var);
                        jn8Var.d.setCallback(hc2Var);
                    }
                    hc2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    hc2Var.x2 = true;
                    hc2Var.B2 = b;
                    hc2Var.y0();
                }
                hc2Var.Y(z);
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
        hc2 hc2Var;
        boolean z;
        ac2 ac2Var;
        int i;
        gm8 gm8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        hc2 hc2Var2 = this.a;
        x96 x96Var = hc2Var2.A4;
        int[] iArr2 = hc2Var2.Q2;
        int[] iArr3 = hc2Var2.O2;
        Drawable[] drawableArr = hc2Var2.M2;
        ArrayList arrayList = hc2Var2.W4;
        z77 z77Var = hc2Var2.W5;
        int i6 = 0;
        if (z77Var.T == 0 && (((!hc2Var2.f5 && !hc2Var2.h5) || z77Var.Q4()) && !arrayList.isEmpty())) {
            z77 z77Var2 = hc2Var2.W5;
            if (z77Var2.D == 17 && z77Var2.D4()) {
                int x = (int) motionEvent.getX();
                int V1 = (int) hc2Var2.V1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((hc2Var2.o5 == -1 && !hc2Var2.w5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, V1);
                        return false;
                    }
                    if (hc2Var2.z5 != -1) {
                        hc2Var2.playSoundEffect(0);
                        if (hc2Var2.W5 != null && (ac2Var = hc2Var2.Eb) != null && hc2Var2.z5 == 0) {
                            ac2Var.k2(hc2Var2);
                        }
                        hc2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    if (hc2Var2.E5) {
                        hc2Var2.playSoundEffect(0);
                        hc2Var2.H0();
                        hc2Var2.E5 = false;
                        h();
                        return false;
                    }
                    if (hc2Var2.w5) {
                        hc2Var2.playSoundEffect(0);
                        hc2Var2.H0();
                        hc2Var2.w5 = false;
                        hc2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    ba6 ba6Var = hc2Var2.x4;
                    if (ba6Var != null) {
                        CharacterStyle characterStyle = ba6Var.i;
                        if (characterStyle instanceof URLSpan) {
                            hc2Var2.Eb.J(hc2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(hc2Var2);
                        }
                        hc2Var2.x3(4);
                        return false;
                    }
                    if (hc2Var2.o5 == -1) {
                        return false;
                    }
                    hc2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        fc2 fc2Var = (fc2) arrayList.get(hc2Var2.o5);
                        ImageReceiver imageReceiver = fc2Var.x.c;
                        toc tocVar = fc2Var.s;
                        mfc mfcVar = tocVar.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = fc2Var.s.unshuffled_index;
                        ac2 ac2Var2 = hc2Var2.Eb;
                        if (ac2Var2 != null) {
                            ac2Var2.M0(hc2Var2, tocVar, mfcVar, i7);
                        }
                    } else if (hc2Var2.W5.r1) {
                        Toast.makeText(hc2Var2.getContext(), rf6.M0(hc2Var2.W5.Q4() ? 2131748099 : 2131748097, null), 1).show();
                    } else {
                        fc2 fc2Var2 = (fc2) arrayList.get(hc2Var2.o5);
                        toc tocVar2 = fc2Var2.s;
                        if (hc2Var2.c5 || hc2Var2.d5) {
                            new ArrayList().add(tocVar2);
                            hc2Var2.Eb.U(hc2Var2, tocVar2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(tocVar2);
                                hc2Var = hc2Var2;
                                hc2Var2.Eb.a1(hc2Var, arrayList2, fc2Var2.j, pm.M(50.0f) + fc2Var2.a, hc2Var2.Gb + fc2Var2.b);
                            } else {
                                soc socVar = hc2Var2.p5;
                                if (socVar == null || !socVar.multiple_choice) {
                                    int i8 = hc2Var2.o5;
                                    hc2Var2.j5 = i8;
                                    hc2Var2.f5 = true;
                                    hc2Var2.n5 = 0.0f;
                                    hc2Var2.l5 = true;
                                    hc2Var2.k5 = 360.0f;
                                    hc2Var2.m5 = false;
                                    if (fc2Var2.t != null) {
                                        hc2Var2.k4(i8, true);
                                    } else {
                                        hc2Var2.g5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(tocVar2);
                                        hc2Var = hc2Var2;
                                        hc2Var2.Eb.a1(hc2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = hc2Var2.W5.x1.contains(tocVar2);
                                    z77 z77Var3 = hc2Var2.W5;
                                    if (contains) {
                                        z77Var3.x1.remove(tocVar2);
                                        z = true;
                                        hc2Var2.n7[hc2Var2.o5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        z77Var3.x1.add(tocVar2);
                                        hc2Var2.n7[hc2Var2.o5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            hc2Var2 = hc2Var;
                        }
                    }
                    hc2Var2.o5 = -1;
                    hc2Var2.invalidate();
                    return false;
                }
                hc2Var2.o5 = -1;
                hc2Var2.w5 = false;
                hc2Var2.z5 = -1;
                hc2Var2.E5 = false;
                hc2Var2.x3(4);
                int i9 = hc2Var2.C5;
                if (i9 != -1 && hc2Var2.D5 != -1 && Math.abs(x - i9) < pm.M(20.0f) && Math.abs(V1 - hc2Var2.D5) < pm.M(20.0f)) {
                    hc2Var2.E5 = true;
                    h();
                    hc2Var2.invalidate();
                    return true;
                }
                if (hc2Var2.x5 && (i4 = hc2Var2.u5) != -1 && x >= i4 && x <= pm.M(40.0f) + i4 && V1 >= (i5 = hc2Var2.v5) && V1 <= pm.M(40.0f) + i5) {
                    hc2Var2.w5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(hc2Var2.u5 - pm.M(8.0f), hc2Var2.v5 - pm.M(8.0f), pm.M(32.0f) + hc2Var2.u5, pm.M(32.0f) + hc2Var2.v5);
                        drawableArr[0].setHotspot(x, V1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    hc2Var2.invalidate();
                    return true;
                }
                if (hc2Var2.W5.M0) {
                    h();
                    hc2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    fc2 fc2Var3 = (fc2) arrayList.get(i10);
                    int M = (fc2Var3.b + hc2Var2.Gb) - pm.M(13.0f);
                    StaticLayout staticLayout = fc2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = fc2Var3.m;
                        if (f >= f2) {
                            float f3 = V1;
                            float f4 = fc2Var3.n;
                            if (f3 >= f4 && !hc2Var2.W5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = V1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= fc2Var3.p.getHeight()) {
                                    int lineForVertical = fc2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = fc2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = fc2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + fc2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) fc2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof bff) || bff.h) && !pm.E1())) {
                                            ba6 ba6Var2 = hc2Var2.x4;
                                            if (ba6Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    qe4.g(e, z2);
                                                    i3 = fc2Var3.a;
                                                    if (x >= i3) {
                                                        if (V1 > pm.M(26.0f) + M + fc2Var3.c) {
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
                                                    qe4.g(e, z2);
                                                    i3 = fc2Var3.a;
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
                                            x96Var.l(ba6Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            wue wueVar = hc2Var2.Dc;
                                            float[] fArr = hc2.Se;
                                            ba6 ba6Var3 = new ba6(clickableSpan, wueVar, f, f3, 0);
                                            hc2Var2.x4 = ba6Var3;
                                            ba6Var3.d(ave.u0(hc2Var2.W5.c4() ? ave.xc : ave.we, hc2Var2.Dc));
                                            hc2Var2.B0 = i10;
                                            hc2Var2.B4 = 4;
                                            hc2Var2.s();
                                            try {
                                                q96 b = hc2Var2.x4.b();
                                                int[] f22 = hc2.f2(spannable, hc2Var2.x4.i);
                                                b.d(fc2Var3.p, f22[i], 0.0f);
                                                fc2Var3.p.getSelectionPath(f22[i], f22[1], b);
                                            } catch (Exception e4) {
                                                qe4.g(e4, true);
                                            }
                                            x96Var.a(hc2Var2.x4, 4);
                                            try {
                                                hc2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                qe4.g(e, z2);
                                                i3 = fc2Var3.a;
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
                    i3 = fc2Var3.a;
                    if (x >= i3 && x <= (i3 + hc2Var2.j7) - pm.M(31.0f) && V1 >= M) {
                        if (V1 > pm.M(26.0f) + M + fc2Var3.c) {
                            hc2Var2.o5 = i10;
                            um8 um8Var = fc2Var3.x;
                            boolean z5 = (um8Var == null || !um8Var.h || x <= (fc2Var3.a + hc2Var2.j7) - pm.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                fc2Var3.w.setHotspot(x, V1);
                                fc2Var3.w.setState(iArr2);
                                hc2Var2.invalidate();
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
                if (!z4 && this.s && (gm8Var = this.l) != null) {
                    rq9 rq9Var = gm8Var.a;
                    if (gm8Var.getBounds().contains(x, V1)) {
                        rq9Var.setHotspot(x, V1);
                        rq9Var.setState(gm8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    hc2Var2.z5 = i2;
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
        wm8 wm8Var;
        wm8 wm8Var2;
        hc2 hc2Var = this.a;
        z77 z77Var = hc2Var.W5;
        if (z77Var != null && z77Var.D == 17 && !z77Var.B4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int V1 = (int) hc2Var.V1(motionEvent);
            wm8 wm8Var3 = this.m;
            if (wm8Var3 != null) {
                if (wm8Var3.b0 && wm8Var3.a.f && wm8Var3.O.e(x - wm8Var3.P, V1 - wm8Var3.Q, action)) {
                    if (action == 0) {
                        hc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    hc2Var.j1 = true;
                    hc2Var.invalidate();
                    return true;
                }
                wm8 wm8Var4 = this.m;
                if ((wm8Var4.b0 || wm8Var4.a0) && wm8Var4.k(x, V1, action)) {
                    hc2Var.j1 = true;
                    hc2Var.invalidate();
                    return true;
                }
            }
            if (hc2Var.W5.L0 && (wm8Var2 = this.n) != null) {
                if (wm8Var2.b0 && wm8Var2.a.f && wm8Var2.O.e(x - wm8Var2.P, V1 - wm8Var2.Q, action)) {
                    if (action == 0) {
                        hc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    hc2Var.j1 = true;
                    hc2Var.invalidate();
                    return true;
                }
                wm8 wm8Var5 = this.n;
                if ((wm8Var5.b0 || wm8Var5.a0) && wm8Var5.k(x, V1, action)) {
                    hc2Var.j1 = true;
                    hc2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                wm8 wm8Var6 = this.m;
                if (wm8Var6 != null && wm8Var6.W && wm8Var6.getBounds().contains(x, V1)) {
                    this.G = (byte) -2;
                    hc2Var.invalidate();
                    return true;
                }
                if (hc2Var.W5.L0 && (wm8Var = this.n) != null && wm8Var.W && wm8Var.getBounds().contains(x, V1)) {
                    this.G = (byte) -3;
                    hc2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                hc2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    wm8 wm8Var7 = this.m;
                    ImageReceiver imageReceiver = wm8Var7.b;
                    mfc mfcVar = wm8Var7.X;
                    ac2 ac2Var = hc2Var.Eb;
                    if (ac2Var != null) {
                        ac2Var.M0(hc2Var, null, mfcVar, -2);
                    }
                } else if (b == -3) {
                    wm8 wm8Var8 = this.n;
                    ImageReceiver imageReceiver2 = wm8Var8.b;
                    mfc mfcVar2 = wm8Var8.X;
                    ac2 ac2Var2 = hc2Var.Eb;
                    if (ac2Var2 != null) {
                        ac2Var2.M0(hc2Var, null, mfcVar2, -3);
                    }
                }
                this.G = (byte) -1;
                hc2Var.invalidate();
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
        hc2 hc2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = hc2Var.n7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = hc2Var.n7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new fe0(hc2Var.g6, hc2Var, pm.M(16.0f), pm.M(7.0f), pm.O(1.0f));
                return;
            }
            return;
        }
        hc2Var.n7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = hc2Var.n7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, hc2Var.Dc, hc2Var);
            hc2Var.n7[i3].k(false);
            hc2Var.n7[i3].j(true);
            hc2Var.n7[i3].d(9);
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
        int h2;
        int h22;
        int h23;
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
        hc2 hc2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f6;
        nc2 nc2Var;
        ArrayList arrayList;
        int[] iArr;
        int i7;
        wm8 wm8Var;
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
        boolean Q4;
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
        l69 l69Var;
        c77 c77Var;
        jn8 jn8Var;
        wo woVar;
        byte[] bArr;
        toc tocVar;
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
        soc socVar;
        CheckBoxBase checkBoxBase;
        um8 um8Var;
        CheckBoxBase checkBoxBase2;
        byte[] bArr2;
        int i40;
        soc socVar2;
        float f17;
        float M3;
        int extraTextX;
        float f18;
        float f19;
        Canvas canvas4 = canvas;
        hc2 hc2Var2 = this.a;
        ArrayList arrayList4 = hc2Var2.W4;
        int[] iArr2 = hc2Var2.O2;
        Drawable[] drawableArr2 = hc2Var2.M2;
        RectF rectF3 = hc2Var2.i4;
        nc2 nc2Var2 = hc2Var2.Vb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (hc2Var2.W5.c4()) {
            h2 = hc2Var2.h2(ave.Qc);
            h22 = hc2Var2.h2(hc2Var2.M2() ? ave.Yb : ave.dc);
            h23 = hc2Var2.h2(ave.Sc);
        } else {
            h2 = hc2Var2.h2(ave.Pc);
            h22 = hc2Var2.h2(hc2Var2.M2() ? ave.Zd : ave.Yd);
            h23 = hc2Var2.h2(ave.Rc);
        }
        ave.I2.setColor(h2);
        TextPaint textPaint = ave.J2;
        textPaint.linkColor = h23;
        textPaint.setColor(h2);
        ave.G2.setColor(h2);
        ave.N2.setColor(h22);
        ave.z2.setColor(h22);
        ave.C2.setColor(h22);
        canvas4.save();
        int i41 = hc2Var2.W5.L0 ? this.g : 0;
        if (nc2Var2.k3) {
            float f20 = i41;
            f = pm.V1(nc2Var2.j3 ? this.g : 0.0f, f20, nc2Var2.N1);
            float f21 = f - f20;
            canvas4.translate(0.0f, f21);
            f2 = f21;
        } else {
            f = i41;
            f2 = 0.0f;
        }
        float f22 = f2;
        if (nc2Var2.I2) {
            int i42 = hc2Var2.Gb;
            i = h2;
            i2 = h22;
            f3 = 0.0f;
            canvas4.translate(0.0f, pm.Y1(nc2Var2.N1, nc2Var2.J2, i42) + (-i42));
        } else {
            i = h2;
            i2 = h22;
            if (nc2Var2.w2) {
                float f23 = hc2Var2.Gb;
                float f24 = nc2Var2.N1;
                float A = of4.A(1.0f, f24, nc2Var2.x2, f23 * f24);
                if (hc2Var2.W5.D5()) {
                    A -= hc2Var2.Gb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, A);
            } else {
                f3 = 0.0f;
            }
        }
        if (nc2Var2.x0) {
            canvas4.translate(f3, nc2Var2.k0);
        }
        if (!hc2Var2.W5.c4()) {
            if (hc2Var2.g7) {
                M2 = pm.M(91.0f);
            } else if (hc2Var2.q3()) {
                M2 = pm.M(68.0f);
            } else {
                M = pm.M(20.0f);
                compactAvatarColumnWidth = hc2Var2.getCompactAvatarColumnWidth();
            }
            f4 = M2;
            z = nc2Var2.x0;
            if (z) {
                f4 += nc2Var2.h0;
            }
            f5 = f4;
            float f25 = hc2Var2.j7;
            if (z) {
                f25 += nc2Var2.i0 - nc2Var2.h0;
            }
            float f26 = f25;
            int M4 = (int) (f5 - pm.M(9.0f));
            float f27 = f5 + f26;
            int M5 = (int) (f27 - pm.M(22.0f));
            if (f <= pm.M(8.0f)) {
                if (hc2Var2.v8 == null) {
                    hc2Var2.v8 = new pf9(hc2Var2);
                }
                RectF rectF4 = pm.P;
                rectF4.set(0.0f, pm.M(5.0f), f26 - pm.M(33.0f), f - pm.M(3.0f));
                rectF4.offset(f5 + pm.M(1.0f), ((((pm.M(10.0f) + hc2Var2.Gb) + this.q) + hc2Var2.A3) + i41) - f);
                hc2Var2.v8.a(hc2Var2.W5, hc2Var2.Va, hc2Var2.Wa, hc2Var2.Dc, 3);
                int i43 = h23;
                i5 = i41;
                int i44 = i2;
                iArr = iArr2;
                drawableArr = drawableArr2;
                i4 = M5;
                j = j4;
                int i45 = i;
                hc2Var2.v8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
                canvas4 = canvas;
                hc2Var2.v8.f(canvas4, rectF4, 1.0f);
                if (hc2Var2.w3 != null) {
                    int color = ave.U2.getColor();
                    ave.U2.setColor(i45);
                    canvas4.save();
                    canvas4.clipRect(rectF4);
                    wm8 wm8Var2 = this.n;
                    if (wm8Var2 != null && wm8Var2.W) {
                        int M6 = pm.M(10.0f) + ((int) rectF4.left);
                        int M7 = (((int) (rectF4.top + (this.g - pm.M(8.0f)))) - this.f) - pm.M(8.0f);
                        this.n.setBounds(M6, M7, this.e + M6, this.f + M7);
                        this.n.b(hc2Var2.W5.b4());
                        wm8 wm8Var3 = this.n;
                        hc2Var2.h2(hc2Var2.W5.b4() ? ave.yc : ave.Te);
                        ore oreVar = wm8Var3.r;
                        if (oreVar != null) {
                            oreVar.m(i45);
                        }
                        ore oreVar2 = wm8Var3.s;
                        if (oreVar2 != null) {
                            oreVar2.m(i44);
                        }
                        this.n.draw(canvas4);
                    }
                    if (this.c != null) {
                        int color2 = ave.S2.getColor();
                        ave.S2.setColor(hc2Var2.v8.h());
                        canvas4.save();
                        canvas4.translate(rectF4.left + pm.M(10.0f), rectF4.top + pm.M(6.0f));
                        this.c.draw(canvas4);
                        canvas4.restore();
                        ave.S2.setColor(color2);
                        if (this.h != null) {
                            if (this.i != hc2Var2.v8.h()) {
                                this.i = hc2Var2.v8.h();
                                this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                            }
                            hc2Var2.C5 = ((int) rectF4.right) - pm.M(16.33f);
                            hc2Var2.D5 = pm.M(16.33f) + ((int) rectF4.top);
                            canvas4.save();
                            canvas4.scale(0.85f, 0.85f, hc2Var2.C5, hc2Var2.D5);
                            int z3 = vp1.z(2, hc2Var2.C5, this.h);
                            int y = vp1.y(2, hc2Var2.D5, this.h);
                            Drawable drawable = this.h;
                            drawable.setBounds(z3, y, drawable.getIntrinsicWidth() + z3, this.h.getIntrinsicHeight() + y);
                            this.h.draw(canvas4);
                            canvas4.restore();
                        }
                    }
                    ave.V2.setColor(ave.U2.getColor());
                    ave.V2.linkColor = i43;
                    float M8 = rectF4.left + pm.M(10.0f);
                    hc2Var2.A5 = M8;
                    float M9 = rectF4.top + pm.M(25.0f);
                    hc2Var2.B5 = M9;
                    x77 x77Var = hc2Var2.w3;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    nc2Var = nc2Var2;
                    i = i45;
                    f6 = 1.0f;
                    arrayList = arrayList4;
                    hc2Var2.h1(M8, M9, canvas, x77Var.f, x77Var.e, true, 1.0f, true, false, false, true);
                    float M10 = rectF4.left + pm.M(10.0f);
                    float M11 = rectF4.top + pm.M(25.0f);
                    x77 x77Var2 = hc2Var2.w3;
                    hc2Var2.J0(M10, M11, canvas, x77Var2.f, hc2Var2.qb, true, 1.0f, x77Var2.e, true);
                    hc2Var = hc2Var2;
                    canvas4 = canvas;
                    canvas4.restore();
                    ave.U2.setColor(color);
                } else {
                    f6 = 1.0f;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    nc2Var = nc2Var2;
                    i = i45;
                    arrayList = arrayList4;
                    hc2Var = hc2Var2;
                }
            } else {
                i3 = M4;
                i4 = M5;
                j = j4;
                i5 = i41;
                hc2Var = hc2Var2;
                drawableArr = drawableArr2;
                rectF = rectF3;
                i6 = i2;
                f6 = 1.0f;
                nc2Var = nc2Var2;
                arrayList = arrayList4;
                iArr = iArr2;
            }
            if (hc2Var.r2 == null) {
                canvas4.save();
                canvas4.translate(f5 + hc2Var.getExtraTextX(), pm.M(15.0f) + hc2Var.Gb + this.q + hc2Var.A3 + i5);
                int alpha = ave.I2.getAlpha();
                if (nc2Var.n3 != null) {
                    ave.I2.setAlpha((int) (nc2Var.N1 * alpha));
                }
                hc2Var.r2.draw(canvas4);
                StaticLayout staticLayout2 = hc2Var.r2;
                pn.drawAnimatedEmojis(canvas4, staticLayout2, hc2Var.pb, 0.0f, null, 0.0f, 0.0f, 0.0f, nc2Var.n3 != null ? nc2Var.N1 : f6, hc2Var.R1(1, staticLayout2.getPaint().getColor()));
                if (nc2Var.n3 != null) {
                    ave.I2.setAlpha(alpha);
                }
                int height = hc2Var.r2.getHeight();
                if (nc2Var.n3 != null) {
                    ave.I2.setAlpha((int) ((f6 - nc2Var.N1) * alpha));
                    nc2Var.n3.draw(canvas4);
                    ave.I2.setAlpha(alpha);
                    StaticLayout staticLayout3 = nc2Var.n3;
                    pn.drawAnimatedEmojis(canvas4, staticLayout3, nc2Var.o3, 0.0f, null, 0.0f, 0.0f, 0.0f, f6 - nc2Var.N1, hc2Var.R1(1, staticLayout3.getPaint().getColor()));
                    i7 = pm.Y1(nc2Var.N1, nc2Var.n3.getHeight(), height);
                } else {
                    i7 = height;
                }
                canvas4.restore();
            } else {
                i7 = 0;
            }
            wm8Var = this.m;
            if (wm8Var == null && wm8Var.W) {
                int M12 = (pm.M(hc2Var.Gb > 0 ? 11.0f : 5.0f) + hc2Var.Gb) - ((int) f22);
                f7 = f5;
                int M13 = pm.M(2.0f) + (((int) f7) - pm.M(9.0f));
                this.m.setBounds(M13, M12, this.o + M13, this.p + M12);
                this.m.b(hc2Var.W5.b4());
                wm8 wm8Var4 = this.m;
                hc2Var.h2(hc2Var.W5.b4() ? ave.yc : ave.Te);
                ore oreVar3 = wm8Var4.r;
                i9 = i;
                if (oreVar3 != null) {
                    oreVar3.m(i9);
                }
                ore oreVar4 = wm8Var4.s;
                i8 = i6;
                if (oreVar4 != null) {
                    oreVar4.m(i8);
                }
                this.m.draw(canvas4);
            } else {
                i8 = i6;
                i9 = i;
                f7 = f5;
            }
            int M14 = pm.M(20.0f) + i7 + hc2Var.Gb + this.q + hc2Var.A3 + i5;
            if (hc2Var.k3 == null) {
                canvas4.save();
                canvas4.translate(hc2Var.m3 + f7 + hc2Var.getExtraTextX(), M14);
                hc2Var.k3.draw(canvas4);
                canvas4.restore();
                mfc s1 = z77.s1(hc2Var.W5.k);
                if (s1 instanceof hgc) {
                    hgc hgcVar = (hgc) s1;
                    if (!hgcVar.poll.quiz || (!(hc2Var.c5 || hc2Var.d5 || hc2Var.e5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(hgcVar.results.solution))) {
                        f8 = 2.0f;
                        f9 = 0.3f;
                        i10 = 2;
                        hc2Var.u5 = -1;
                    } else {
                        Drawable i210 = hc2Var.i2(hc2Var.W5.c4() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                        if (hc2Var.f5) {
                            i210.setAlpha((int) (this.r * 255.0f));
                        } else {
                            i210.setAlpha(ws7.d4);
                        }
                        hc2Var.u5 = (int) (((f27 - pm.M(23.0f)) - i210.getIntrinsicWidth()) - pm.M(8.0f));
                        hc2Var.v5 = M14 - pm.M(6.0f);
                        int w = vp1.w(2, hc2Var.u5, i210);
                        f9 = 0.3f;
                        int j5 = vp1.j(2, hc2Var.v5, i210);
                        i10 = 2;
                        if (hc2Var.x5) {
                            float f28 = hc2Var.y5;
                            if (f28 < f6) {
                                f8 = 2.0f;
                                f19 = hp.a.getInterpolation(f28);
                                int intrinsicWidth = ((int) (i210.getIntrinsicWidth() * f19)) / 2;
                                int intrinsicHeight = ((int) (i210.getIntrinsicHeight() * f19)) / 2;
                                i210.setBounds(w - intrinsicWidth, j5 - intrinsicHeight, w + intrinsicWidth, j5 + intrinsicHeight);
                                i210.draw(canvas4);
                            }
                        }
                        f8 = 2.0f;
                        f19 = hc2Var.y5;
                        int intrinsicWidth2 = ((int) (i210.getIntrinsicWidth() * f19)) / 2;
                        int intrinsicHeight2 = ((int) (i210.getIntrinsicHeight() * f19)) / 2;
                        i210.setBounds(w - intrinsicWidth2, j5 - intrinsicHeight2, w + intrinsicWidth2, j5 + intrinsicHeight2);
                        i210.draw(canvas4);
                    }
                } else {
                    f8 = 2.0f;
                    f9 = 0.3f;
                    i10 = 2;
                    hc2Var.u5 = -1;
                }
                if (this.I == null || hc2Var.p6) {
                    r12 = 0;
                } else {
                    r12 = 0;
                    int ceil = (int) Math.ceil(hc2Var.k3.getLineLeft(0));
                    int i46 = hc2Var.m3;
                    if (i46 == 0 && ceil == 0) {
                        f18 = ((int) Math.ceil(hc2Var.k3.getLineWidth(0))) + f7 + pm.M(7.0f) + hc2Var.getExtraTextX();
                    } else {
                        if (i46 != 0) {
                            M3 = (i46 + f7) - pm.M(23.0f);
                            extraTextX = hc2Var.getExtraTextX();
                        } else {
                            M3 = (ceil + f7) - pm.M(23.0f);
                            extraTextX = hc2Var.getExtraTextX();
                        }
                        f18 = M3 - extraTextX;
                    }
                    if (hc2Var.i5 && this.C) {
                        fe0 fe0Var = this.I;
                        boolean z4 = hc2Var.h5;
                        float f29 = this.r;
                        if (z4) {
                            f29 = (f6 - f29) / f9;
                        }
                        fe0Var.setAlpha((int) (o3i.a(f29, 0.0f, f6) * 255.0f));
                    } else {
                        this.I.setAlpha(ws7.d4);
                    }
                    this.I.setBounds((int) f18, M14 - pm.M(1.0f), (int) (this.I.c.d.f.a + f18), pm.M(16.0f) + (M14 - pm.M(1.0f)));
                    fe0 fe0Var2 = this.I;
                    Paint paint = hc2Var.T6.c;
                    fe0Var2.c(canvas4);
                }
            } else {
                f8 = 2.0f;
                r12 = 0;
                f9 = 0.3f;
                i10 = 2;
            }
            if (((!hc2Var.d5 || hc2Var.c5 || hc2Var.e5) && !hc2Var.f5) || (socVar2 = hc2Var.p5) == null || !socVar2.quiz || socVar2.close_period == 0 || !hc2Var.p6) {
                i11 = i9;
                i12 = i8;
                f10 = 13.0f;
                i13 = -1;
                j2 = j;
            } else {
                i12 = i8;
                long max2 = Math.max(0L, (hc2Var.p5.close_date * 1000) - ConnectionsManager.getInstance(hc2Var.g6).getCurrentTimeMillis());
                i11 = i9;
                if (this.z != null) {
                    f17 = 1000.0f;
                } else {
                    f17 = 1000.0f;
                }
                this.z = pm.i0((int) Math.ceil(max2 / f17), r12);
                this.A = (int) Math.ceil(ave.N2.measureText(r6));
                this.y = max2;
                if (max2 <= 0 && !hc2Var.d5) {
                    if (hc2Var.W5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                        hc2Var.W5.w0 = 0L;
                    }
                    hc2Var.Eb.Z1();
                }
                int M15 = (hc2Var.T6.getBounds().right - this.A) - pm.M(hc2Var.W5.c4() ? 40.0f : 34.0f);
                if (max2 <= 5000) {
                    ave.N2.setColor(hc2Var.h2(hc2Var.W5.c4() ? ave.ba : ave.aa));
                }
                if (this.B) {
                    ave.N2.setAlpha((int) ((1.0f - this.r) * 255.0f));
                }
                float f30 = f17;
                canvas4.drawText(this.z, M15, pm.M(11.0f) + M14, ave.N2);
                ave.X1.setColor(ave.N2.getColor());
                int v = dd8.v(13.0f, this.A, M15);
                int M16 = pm.M(5.1f);
                int M17 = pm.M(6.0f) + M14;
                if (max2 <= 60000) {
                    f10 = 13.0f;
                    RectF rectF5 = rectF;
                    rectF5.set(v - M16, M17 - M16, v + M16, M16 + M17);
                    float min = (max2 / (Math.min(60, hc2Var.p5.close_period) * f30)) * (-360.0f);
                    i13 = -1;
                    canvas4.drawArc(rectF5, -90.0f, min, false, ave.X1);
                    hc2Var.s5.a(min, hc2Var.f5 ? 1.0f - this.r : 1.0f, canvas, ave.X1, rectF5);
                    canvas4 = canvas;
                    rectF = rectF5;
                } else {
                    f10 = 13.0f;
                    i13 = -1;
                    canvas4.drawCircle(v, M17, M16, ave.X1);
                }
                if (max2 > 60000 || this.H != 0.0f) {
                    ave.X1.setAlpha((int) (this.H * 255.0f));
                    float f31 = v;
                    canvas4.drawLine(f31 - (pm.M(2.1f) * this.H), M17 - pm.M(7.5f), (pm.M(2.1f) * this.H) + f31, M17 - pm.M(7.5f), ave.X1);
                    float f32 = M17;
                    canvas4 = canvas;
                    canvas4.drawLine(f31, f32 - (pm.M(3.0f) * this.H), f31, f32, ave.X1);
                    if (max2 <= 60000) {
                        j2 = j;
                        float f33 = this.H - (j2 / 180.0f);
                        this.H = f33;
                        if (f33 < 0.0f) {
                            this.H = 0.0f;
                        }
                        hc2Var.invalidate();
                    }
                }
                j2 = j;
                hc2Var.invalidate();
            }
            if (drawableArr[r12] != null && ((i40 = iArr[r12]) == 1 || i40 == 3)) {
                if (i40 == 3) {
                    canvas4.save();
                    float f34 = hc2Var.y5;
                    canvas4.scale(f34, f34, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
                }
                drawableArr[r12].draw(canvas4);
                if (iArr[r12] == 3) {
                    canvas4.restore();
                }
            }
            Q4 = hc2Var.W5.Q4();
            soc socVar3 = hc2Var.p5;
            boolean z5 = (socVar3 == null && socVar3.multiple_choice) ? true : r12;
            boolean z6 = (Q4 || !hc2Var.W5.q()) ? r12 : true;
            boolean z7 = (hc2Var.c5 || this.w || !this.v) ? r12 : true;
            if (this.C || z7) {
                f11 = 255.0f;
            } else {
                boolean z8 = hc2Var.h5;
                float f35 = this.r;
                if (z8) {
                    f35 = 1.0f - f35;
                }
                f11 = Math.min(f35 / f9, 1.0f) * 255.0f;
            }
            i14 = (int) f11;
            max = Math.max(hc2Var.Y4, (int) r12);
            while (true) {
                i15 = hc2Var.Z4;
                if (i15 == i13) {
                    i15 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                if (max <= Math.min(i15, arrayList.size() - 1)) {
                    break;
                }
                ArrayList arrayList5 = arrayList;
                fc2 fc2Var = (fc2) arrayList5.get(max);
                fc2Var.a = (int) f7;
                int i47 = fc2Var.b;
                int i48 = fc2Var.c;
                if (fc2Var.A != null) {
                    i47 = pm.Y1(nc2Var.N1, fc2Var.C, i47);
                    i48 = pm.Y1(nc2Var.N1, fc2Var.D, i48);
                }
                int i49 = i48;
                p1d p1dVar = fc2Var.t;
                if ((p1dVar == null || p1dVar.id != hc2Var.i6) && (((bArr = hc2Var.k6) == null || Arrays.equals(fc2Var.s.option, bArr)) && ((tocVar = fc2Var.s) == null || (bArr2 = tocVar.option) == null || !Arrays.equals(bArr2, hc2Var.j6)))) {
                    canvas4.save();
                    int i50 = i12;
                    int q1 = ave.q1(0.12f, i50);
                    if (fc2Var.v != q1) {
                        rq9 rq9Var = fc2Var.w;
                        fc2Var.v = q1;
                        i22 = i14;
                        ave.G1(rq9Var, q1, false);
                    } else {
                        i22 = i14;
                    }
                    long j6 = j2;
                    fc2Var.w.setBounds((int) (f7 - pm.M(8.0f)), (hc2Var.Gb + i47) - pm.M(f10), (int) (f27 - pm.M(23.0f)), pm.M(f10) + hc2Var.Gb + i47 + i49);
                    fc2Var.w.draw(canvas4);
                    canvas4.restore();
                    um8 um8Var2 = fc2Var.x;
                    if (um8Var2 != null) {
                        i23 = i3;
                        i25 = i4;
                        um8Var2.setBounds(i23, (hc2Var.Gb + i47) - pm.M(f10), i25, pm.M(f10) + hc2Var.Gb + i47 + i49);
                        i24 = i11;
                        fc2Var.x.k(i24);
                        um8 um8Var3 = fc2Var.x;
                        Paint paint2 = hc2Var.T6.c;
                        um8Var3.c(canvas4);
                    } else {
                        i23 = i3;
                        i24 = i11;
                        i25 = i4;
                    }
                    canvas4.save();
                    fc2Var.m = pm.M(z6 ? 48.0f : 35.0f) + f7;
                    fc2Var.n = hc2Var.Gb + i47;
                    canvas4.translate(pm.M(z6 ? 48.0f : 35.0f) + f7, i47 + hc2Var.Gb);
                    if (nc2Var.x0) {
                        canvas4.translate(0.0f, nc2Var.k0);
                    }
                    int alpha2 = ave.J2.getAlpha();
                    if (fc2Var.A != null) {
                        i26 = alpha2;
                        ave.J2.setAlpha((int) (alpha2 * nc2Var.N1));
                    } else {
                        i26 = alpha2;
                    }
                    canvas4.save();
                    if (Q4 && z6 && fc2Var.q != null && (checkBoxBase2 = hc2Var.n7[max]) != null) {
                        float progress = checkBoxBase2.getProgress();
                        canvas4.translate(0.0f, (-pm.M(7.66f)) * progress);
                        fc2Var.n = ((-pm.M(7.66f)) * progress) + fc2Var.n;
                    }
                    if (max == hc2Var.B0 && hc2Var.A4.h(canvas4, 4)) {
                        hc2Var.invalidate();
                    }
                    if (fc2Var.o && (um8Var = fc2Var.x) != null) {
                        canvas4.translate(-um8Var.d(pm.M(7.0f)), 0.0f);
                    }
                    fc2Var.p.draw(canvas4);
                    StaticLayout staticLayout4 = fc2Var.p;
                    ln lnVar = fc2Var.r;
                    if (fc2Var.A != null) {
                        int i51 = i24;
                        f14 = nc2Var.N1;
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
                    j3 = j6;
                    arrayList3 = arrayList5;
                    i31 = i23;
                    i32 = i22;
                    pn.drawAnimatedEmojis(canvas, staticLayout4, lnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f14, hc2Var.R1(1, staticLayout4.getPaint().getColor()));
                    if (fc2Var.A != null) {
                        ave.J2.setAlpha((int) ((1.0f - nc2Var.N1) * i52));
                        fc2Var.A.draw(canvas);
                        StaticLayout staticLayout5 = fc2Var.A;
                        pn.drawAnimatedEmojis(canvas, staticLayout5, fc2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - nc2Var.N1, hc2Var.R1(1, staticLayout5.getPaint().getColor()));
                        ave.J2.setAlpha(i52);
                    }
                    canvas.restore();
                    if (Q4 && z6 && fc2Var.q != null && (checkBoxBase = hc2Var.n7[i28]) != null) {
                        float progress2 = checkBoxBase.getProgress();
                        if (progress2 > 0.0f) {
                            ore oreVar5 = fc2Var.q;
                            oreVar5.p = f26 - pm.M(8.0f);
                            oreVar5.c(0.0f, (fc2Var.q.h() / f8) + (fc2Var.p.getHeight() - pm.M(6.0f)), progress2, i50, canvas);
                            i33 = i50;
                            canvas2 = canvas;
                            ave.J2.setAlpha(i52);
                            if (!Q4 || ((!hc2Var.c5 || (!this.w && this.v)) && !hc2Var.d5 && !hc2Var.e5 && ((!this.x || (this.v && !this.w)) && (!this.C || z7)))) {
                                rectF2 = rectF;
                                i34 = 2;
                            } else {
                                soc socVar4 = hc2Var.p5;
                                if (socVar4 == null || !socVar4.quiz) {
                                    ave.Q1.setColor(hc2Var.h2(hc2Var.W5.c4() ? ave.kc : ave.ie));
                                } else {
                                    boolean z9 = fc2Var.l;
                                    z77 z77Var = hc2Var.W5;
                                    int i53 = z9 ? z77Var.c4() ? ave.Z9 : ave.Y9 : z77Var.c4() ? ave.ba : ave.aa;
                                    if (!hc2Var.T6.l() || ave.e1(i53)) {
                                        ave.Q1.setColor(hc2Var.h2(i53));
                                    } else {
                                        ave.Q1.setColor(hc2Var.h2(hc2Var.W5.c4() ? ave.kc : ave.ie));
                                    }
                                }
                                if (this.C && !z7) {
                                    float f36 = i32;
                                    ave.G2.setAlpha((int) ((ave.G2.getAlpha() / 255.0f) * f36));
                                    ave.Q1.setAlpha((int) (f36 * (ave.Q1.getAlpha() / 255.0f)));
                                }
                                boolean z10 = fc2Var.i || fc2Var.k || ((socVar = hc2Var.p5) != null && socVar.quiz && fc2Var.l && (hc2Var.c5 || hc2Var.d5 || hc2Var.e5 || (this.x && (!this.v || this.w))));
                                int i54 = fc2Var.f;
                                String format = String.format("%d%%", Integer.valueOf(o3i.b((int) Math.ceil(((fc2Var.d - i54) * this.r) + i54), 0, 100)));
                                float ceil2 = (-pm.M(6.5f)) - ((int) Math.ceil(ave.G2.measureText(format)));
                                float M18 = pm.M(14.0f);
                                if (!z10 || (staticLayout = fc2Var.p) == null) {
                                    i38 = 2;
                                } else {
                                    i38 = 2;
                                    if (staticLayout.getLineCount() < 2) {
                                        f16 = hc2Var.a5;
                                        canvas2.drawText(format, ceil2, M18 + f16, ave.G2);
                                        int M19 = hc2Var.j7 - pm.M(76.0f);
                                        float f37 = fc2Var.h;
                                        float f38 = ((fc2Var.g - f37) * this.r) + f37;
                                        if (z7) {
                                            int color3 = ave.Q1.getColor();
                                            int alpha3 = Color.alpha(color3);
                                            float M20 = M19 - (this.u ? pm.M(37.33f) : 0);
                                            i39 = i29;
                                            ave.Q1.setColor(en2.p(i39, (alpha3 << 4) / ws7.d4));
                                            float f39 = f38 * M20;
                                            i34 = i38;
                                            rectF2 = rectF;
                                            rectF2.set(Math.max(f39 - pm.M(f8), 0.0f), pm.M(6.0f) + i49, M20, pm.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, pm.M(f8), pm.M(f8), ave.Q1);
                                            ave.Q1.setColor(color3);
                                            rectF2.set(0.0f, pm.M(6.0f) + i49, f39, pm.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, pm.M(f8), pm.M(f8), ave.Q1);
                                        } else {
                                            i34 = i38;
                                            rectF2 = rectF;
                                            i39 = i29;
                                        }
                                        if (z10) {
                                            i29 = i39;
                                        } else {
                                            float M21 = rectF2.left - pm.M(15.5f);
                                            float centerY = rectF2.centerY() + hc2Var.a5;
                                            float M22 = pm.M(7.0f);
                                            float M23 = pm.M(z5 ? 4.5f : 7.0f);
                                            float f40 = M21 - M22;
                                            float f41 = centerY - M22;
                                            float f42 = M21 + M22;
                                            float f43 = centerY + M22;
                                            canvas2.saveLayerAlpha(f40, f41, f42, f43, i32);
                                            soc socVar5 = hc2Var.p5;
                                            Drawable drawable2 = (socVar5 == null || !socVar5.quiz || fc2Var.l) ? ave.E4[hc2Var.W5.c4() ? 1 : 0] : ave.F4[hc2Var.W5.c4() ? 1 : 0];
                                            bh0.r(drawable2, M21 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                            drawable2.draw(canvas2);
                                            if (hc2Var.te == null) {
                                                Paint paint3 = new Paint(1);
                                                hc2Var.te = paint3;
                                                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                            }
                                            hc2Var.te.setColor(ave.Q1.getColor());
                                            i29 = i39;
                                            i32 = i32;
                                            canvas2.drawRoundRect(f40, f41, f42, f43, M23, M23, hc2Var.te);
                                            canvas.restore();
                                        }
                                    }
                                }
                                f16 = 0.0f;
                                canvas2.drawText(format, ceil2, M18 + f16, ave.G2);
                                int M192 = hc2Var.j7 - pm.M(76.0f);
                                float f372 = fc2Var.h;
                                float f382 = ((fc2Var.g - f372) * this.r) + f372;
                                if (z7) {
                                }
                                if (z10) {
                                }
                            }
                            if (!Q4 || (!(hc2Var.c5 || hc2Var.d5 || hc2Var.e5 || (this.x && (!this.v || this.w))) || z7 || this.C)) {
                                if (hc2Var.M2()) {
                                    ave.Y1.setColor(hc2Var.h2(hc2Var.W5.c4() ? ave.lc : ave.je));
                                } else {
                                    ave.Y1.setColor(hc2Var.h2(hc2Var.W5.c4() ? ave.mc : ave.ke));
                                }
                                if (this.C && !z7) {
                                    ave.Y1.setAlpha((int) ((255 - i32) * (ave.Y1.getAlpha() / 255.0f)));
                                }
                                canvas4 = canvas;
                                canvas4.drawLine(-pm.M(f8), pm.M(f10) + i49, f26 - pm.M(z6 ? 71.0f : 58.0f), pm.M(f10) + i49, ave.Y1);
                                if (Q4) {
                                    if (hc2Var.f5) {
                                        i35 = i28;
                                        if (i35 != hc2Var.j5 || z7) {
                                            rectF = rectF2;
                                            if (this.x || (this.v && !this.w)) {
                                                if (hc2Var.W5.c4()) {
                                                    ave.V1.setColor(hc2Var.h2(hc2Var.M2() ? ave.Fb : ave.Eb));
                                                } else {
                                                    ave.V1.setColor(hc2Var.h2(hc2Var.M2() ? ave.md : ave.ld));
                                                }
                                                if (this.C && !z7) {
                                                    ave.V1.setAlpha((int) ((255 - i32) * (ave.V1.getAlpha() / 255.0f)));
                                                }
                                                float f44 = -pm.M(z6 ? 35.0f : 22.0f);
                                                float M24 = pm.M(9.0f);
                                                float M25 = pm.M(z5 ? 8.0f : 8.5f);
                                                if (z5) {
                                                    i28 = i35;
                                                    canvas.drawRoundRect(f44 - M25, M24 - M25, f44 + M25, M25 + M24, pm.M(4.0f), pm.M(4.0f), ave.V1);
                                                    canvas3 = canvas;
                                                } else {
                                                    i28 = i35;
                                                    canvas3 = canvas;
                                                    canvas3.drawCircle(f44, M24, M25, ave.V1);
                                                    if (!z7) {
                                                    }
                                                }
                                                int M26 = pm.M(z5 ? 8.0f : 8.5f);
                                                i36 = ave.e7;
                                                if (hc2Var.W5.c4() && hc2Var.h2(i36) == -1) {
                                                    i36 = ave.lb;
                                                }
                                                hc2Var.n7[i28].h(-1, hc2Var.W5.c4() ? ave.kc : ave.ie, i36);
                                                i37 = M26 / 2;
                                                hc2Var.n7[i28].e((-pm.M(z6 ? 35.0f : 22.0f)) - i37, pm.M(9.0f) - i37, M26, M26);
                                                hc2Var.n7[i28].i(z5 ? pm.M(5.0f) : 0.0f);
                                                hc2Var.n7[i28].l(z5 ? 19.0f : 20.0f);
                                                hc2Var.n7[i28].a(canvas3);
                                                if (fc2Var.t != null && fc2Var.z != null) {
                                                    if (this.J == null) {
                                                        Paint paint4 = new Paint(1);
                                                        this.J = paint4;
                                                        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                    }
                                                    float progress3 = hc2Var.n7[i28].getProgress();
                                                    float V1 = pm.V1(0.5f, 1.0f, progress3);
                                                    fc2Var.z.g0(pm.M(8.0f) + ((-pm.M(!z6 ? 35.0f : 22.0f)) - i37), pm.M(9.0f) - (pm.M(20.0f) / 2), pm.M(20.0f), pm.M(20.0f));
                                                    ImageReceiver imageReceiver = fc2Var.z;
                                                    canvas4 = canvas;
                                                    canvas4.saveLayerAlpha(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), fc2Var.z.w(), ws7.d4, 31);
                                                    canvas4.save();
                                                    ImageReceiver imageReceiver2 = fc2Var.z;
                                                    canvas4.scale(V1, V1, imageReceiver2.O0, imageReceiver2.r());
                                                    fc2Var.z.setAlpha(progress3);
                                                    fc2Var.z.g(canvas4);
                                                    canvas4.restore();
                                                    canvas4.drawCircle(-pm.M(z6 ? 35.0f : 22.0f), pm.M(9.0f), pm.M(11.0f), this.J);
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
                                            ave.V1.setColor(hc2Var.h2(hc2Var.W5.c4() ? ave.kc : ave.ie));
                                            if (this.C && !z7) {
                                                ave.V1.setAlpha((int) ((255 - i32) * (ave.V1.getAlpha() / 255.0f)));
                                            }
                                            rectF2.set((-pm.M(z6 ? 35.0f : 22.0f)) - pm.M(8.5f), pm.M(9.0f) - pm.M(8.5f), pm.M(8.5f) + (-pm.M(23.0f)), pm.M(8.5f) + pm.M(9.0f));
                                            RectF rectF6 = rectF2;
                                            canvas4.drawArc(rectF6, this.E, hc2Var.k5, false, ave.V1);
                                            rectF = rectF6;
                                            canvas4 = canvas;
                                            i28 = i35;
                                            canvas4.restore();
                                        }
                                    }
                                } else if (!z6) {
                                    if (fc2Var.i) {
                                        if (this.L == null) {
                                            Path path = new Path();
                                            this.L = path;
                                            path.moveTo(-pm.M(3.66f), pm.M(0.16f));
                                            this.L.lineTo(pm.M(-1.0f), pm.M(3.0f));
                                            this.L.lineTo(pm.M(3.66f), pm.M(-3.0f));
                                        }
                                        if (this.K == null) {
                                            Paint paint5 = new Paint(1);
                                            this.K = paint5;
                                            paint5.setStyle(Paint.Style.STROKE);
                                            this.K.setStrokeCap(Paint.Cap.ROUND);
                                            this.K.setStrokeJoin(Paint.Join.ROUND);
                                        }
                                        this.K.setStrokeWidth(pm.M(1.833f));
                                        this.K.setColor(hc2Var.h2(hc2Var.W5.c4() ? ave.kc : ave.ie));
                                        canvas4.save();
                                        canvas4.translate(-pm.M(z6 ? 35.0f : 22.0f), pm.M(9.0f));
                                        canvas4.drawPath(this.L, this.K);
                                        canvas4.restore();
                                    } else {
                                        ave.Y1.setColor(hc2Var.h2(hc2Var.W5.c4() ? ave.kc : ave.ie));
                                        canvas4.drawCircle(-pm.M(z6 ? 35.0f : 22.0f), pm.M(9.0f), pm.M(2.5f), ave.Y1);
                                    }
                                }
                                rectF = rectF2;
                                i35 = i28;
                                if (this.x) {
                                }
                                if (hc2Var.W5.c4()) {
                                }
                                if (this.C) {
                                    ave.V1.setAlpha((int) ((255 - i32) * (ave.V1.getAlpha() / 255.0f)));
                                }
                                float f442 = -pm.M(z6 ? 35.0f : 22.0f);
                                float M242 = pm.M(9.0f);
                                float M252 = pm.M(z5 ? 8.0f : 8.5f);
                                if (z5) {
                                }
                                int M262 = pm.M(z5 ? 8.0f : 8.5f);
                                i36 = ave.e7;
                                if (hc2Var.W5.c4()) {
                                    i36 = ave.lb;
                                }
                                hc2Var.n7[i28].h(-1, hc2Var.W5.c4() ? ave.kc : ave.ie, i36);
                                i37 = M262 / 2;
                                hc2Var.n7[i28].e((-pm.M(z6 ? 35.0f : 22.0f)) - i37, pm.M(9.0f) - i37, M262, M262);
                                hc2Var.n7[i28].i(z5 ? pm.M(5.0f) : 0.0f);
                                hc2Var.n7[i28].l(z5 ? 19.0f : 20.0f);
                                hc2Var.n7[i28].a(canvas3);
                                if (fc2Var.t != null) {
                                    if (this.J == null) {
                                    }
                                    float progress32 = hc2Var.n7[i28].getProgress();
                                    float V12 = pm.V1(0.5f, 1.0f, progress32);
                                    fc2Var.z.g0(pm.M(8.0f) + ((-pm.M(!z6 ? 35.0f : 22.0f)) - i37), pm.M(9.0f) - (pm.M(20.0f) / 2), pm.M(20.0f), pm.M(20.0f));
                                    ImageReceiver imageReceiver3 = fc2Var.z;
                                    canvas4 = canvas;
                                    canvas4.saveLayerAlpha(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), fc2Var.z.w(), ws7.d4, 31);
                                    canvas4.save();
                                    ImageReceiver imageReceiver22 = fc2Var.z;
                                    canvas4.scale(V12, V12, imageReceiver22.O0, imageReceiver22.r());
                                    fc2Var.z.setAlpha(progress32);
                                    fc2Var.z.g(canvas4);
                                    canvas4.restore();
                                    canvas4.drawCircle(-pm.M(z6 ? 35.0f : 22.0f), pm.M(9.0f), pm.M(11.0f), this.J);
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
                    ave.J2.setAlpha(i52);
                    if (Q4) {
                    }
                    rectF2 = rectF;
                    i34 = 2;
                    if (Q4) {
                    }
                    if (hc2Var.M2()) {
                    }
                    if (this.C) {
                        ave.Y1.setAlpha((int) ((255 - i32) * (ave.Y1.getAlpha() / 255.0f)));
                    }
                    canvas4 = canvas;
                    canvas4.drawLine(-pm.M(f8), pm.M(f10) + i49, f26 - pm.M(z6 ? 71.0f : 58.0f), pm.M(f10) + i49, ave.Y1);
                    if (Q4) {
                    }
                    rectF = rectF2;
                    i35 = i28;
                    if (this.x) {
                    }
                    if (hc2Var.W5.c4()) {
                    }
                    if (this.C) {
                    }
                    float f4422 = -pm.M(z6 ? 35.0f : 22.0f);
                    float M2422 = pm.M(9.0f);
                    float M2522 = pm.M(z5 ? 8.0f : 8.5f);
                    if (z5) {
                    }
                    int M2622 = pm.M(z5 ? 8.0f : 8.5f);
                    i36 = ave.e7;
                    if (hc2Var.W5.c4()) {
                    }
                    hc2Var.n7[i28].h(-1, hc2Var.W5.c4() ? ave.kc : ave.ie, i36);
                    i37 = M2622 / 2;
                    hc2Var.n7[i28].e((-pm.M(z6 ? 35.0f : 22.0f)) - i37, pm.M(9.0f) - i37, M2622, M2622);
                    hc2Var.n7[i28].i(z5 ? pm.M(5.0f) : 0.0f);
                    hc2Var.n7[i28].l(z5 ? 19.0f : 20.0f);
                    hc2Var.n7[i28].a(canvas3);
                    if (fc2Var.t != null) {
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
            long j7 = j2;
            float f45 = f7;
            arrayList2 = arrayList;
            int i56 = i10;
            i16 = i4;
            i17 = i3;
            if (arrayList2.isEmpty()) {
                fc2 fc2Var2 = (fc2) c50.g(1, arrayList2);
                int i57 = fc2Var2.b;
                int i58 = fc2Var2.c;
                if (fc2Var2.A != null) {
                    i57 = pm.Y1(nc2Var.N1, fc2Var2.C, i57);
                    i58 = pm.Y1(nc2Var.N1, fc2Var2.D, i58);
                }
                i18 = hc2Var.Gb + i57 + i58;
            } else {
                i18 = 0;
            }
            if (this.s) {
                i19 = 0;
            } else {
                i19 = nc2Var.X2 ? pm.Y1(nc2Var.N1, nc2Var.Z2, hc2Var.T1) : hc2Var.T1;
            }
            if (this.s || this.l == null) {
                i20 = i17;
                i21 = i16;
            } else {
                int M27 = pm.M(f10) + i18;
                int M28 = pm.M(44.33f);
                gm8 gm8Var = this.l;
                soc socVar6 = hc2Var.p5;
                gm8Var.e(((socVar6 == null || socVar6.public_voters || socVar6.multiple_choice) ? ave.C2 : ave.z2).getColor());
                i20 = i17;
                i21 = i16;
                this.l.setBounds(i20, M27, i21, M28 + M27);
                this.l.draw(canvas4);
                if (hc2Var.Eb != null) {
                    canvas4.save();
                    canvas4.translate(i20, M27);
                    hc2Var.Eb.e1(hc2Var);
                    canvas4.restore();
                }
                if ((!hc2Var.c5 && !hc2Var.d5 && !hc2Var.e5) || z7 || this.C) {
                    int color4 = ave.Y1.getColor();
                    if (hc2Var.M2()) {
                        ave.Y1.setColor(hc2Var.h2(hc2Var.W5.c4() ? ave.mc : ave.ke));
                    } else {
                        ave.Y1.setColor(hc2Var.h2(hc2Var.W5.c4() ? ave.lc : ave.je));
                    }
                    if (this.C && !z7) {
                        ave.Y1.setAlpha((int) ((255 - i55) * (ave.Y1.getAlpha() / 255.0f)));
                    }
                    float f46 = M27 + i19;
                    canvas4.drawLine((f45 + pm.M(35.0f)) - pm.M(f8), f46, ((f45 + pm.M(35.0f)) + f26) - pm.M(58.0f), f46, ave.Y1);
                    ave.Y1.setColor(color4);
                }
            }
            if (this.s) {
                i18 += i19;
            }
            jn8 jn8Var2 = this.k;
            float b = jn8Var2 == null ? jn8Var2.b() : 0.0f;
            float f47 = (Q4 && (woVar = hc2Var.F3) != null && woVar.isVisible()) ? 1.0f : 0.0f;
            z2 = hc2Var.x2;
            float f48 = !z2 ? 1.0f : 0.0f;
            if (z2) {
                f12 = b;
                if (hc2Var.E3 != null) {
                    float M29 = ((1.0f - f47) * pm.M(6.0f)) + pm.M(25.0f) + i18;
                    canvas4.save();
                    if (nc2Var.x0) {
                        canvas4.translate(((hc2Var.getBackgroundDrawableRight() + nc2Var.i0) + (hc2Var.getBackgroundDrawableLeft() + nc2Var.h0)) / f8, M29);
                    } else {
                        canvas4.translate((hc2Var.getBackgroundDrawableRight() + hc2Var.getBackgroundDrawableLeft()) / f8, M29);
                    }
                    hc2Var.E3.setBounds(-1, -1, 1, 1);
                    wo woVar2 = hc2Var.E3;
                    soc socVar7 = hc2Var.p5;
                    woVar2.u(((socVar7 == null || socVar7.public_voters || socVar7.multiple_choice) ? ave.C2 : ave.z2).getColor());
                    hc2Var.E3.draw(canvas4);
                    canvas4.restore();
                }
            } else {
                int M30 = pm.M((hc2Var.W5.c4() || hc2Var.I6 || hc2Var.M) ? f8 : 8.0f) + hc2Var.getCurrentBackgroundLeft();
                int M31 = pm.M(f10) + i18;
                if (hc2Var.W5.c4()) {
                    ave.G2.setColor(hc2Var.h2(ave.Ib));
                } else {
                    ave.G2.setColor(hc2Var.h2(ave.vd));
                }
                f12 = b;
                hc2Var.P2.set(M30, M31, hc2Var.G2 + M30, pm.M(44.0f) + M31);
                Drawable drawable3 = drawableArr[0];
                if (drawable3 != null && iArr[0] == i56) {
                    drawable3.setBounds(M30 - pm.M(this.b ? 6.0f : 0.0f), M31, hc2Var.G2 + M30, pm.M(44.0f) + M31);
                    drawableArr[0].draw(canvas4);
                }
                if (hc2Var.W5.g4() && (jn8Var = this.k) != null) {
                    jn8Var.c(hc2Var.h2(hc2Var.W5.c4() ? ave.Ib : ave.vd));
                    this.k.setBounds(i20, M31, i21, pm.M(44.0f) + M31);
                    this.k.d((-pm.M(7.0f)) * f47);
                    this.k.draw(canvas4);
                } else if (hc2Var.u2 != null) {
                    canvas4.save();
                    canvas4.translate(M30 + hc2Var.E2, pm.M(14.5f) + M31);
                    hc2Var.u2.draw(canvas4);
                    canvas4.restore();
                }
            }
            if (!Q4 || hc2Var.F3 == null) {
                f13 = 1.0f;
            } else {
                float M32 = (pm.M(3.0f) * f48) + of4.A(1.0f, f47, pm.M(6.0f), pm.M(41.0f) + i18);
                canvas4.save();
                if (nc2Var.x0) {
                    canvas4.translate(((hc2Var.getBackgroundDrawableRight() + nc2Var.i0) + (hc2Var.getBackgroundDrawableLeft() + nc2Var.h0)) / f8, M32);
                } else {
                    canvas4.translate((i20 + i21) / f8, M32);
                }
                hc2Var.F3.setBounds(-1, -1, 1, 1);
                wo woVar3 = hc2Var.F3;
                soc socVar8 = hc2Var.p5;
                woVar3.u(((socVar8 == null || socVar8.public_voters || socVar8.multiple_choice) ? ave.C2 : ave.z2).getColor());
                f13 = 1.0f;
                ct3.b(canvas4, hc2Var.F3, 1.0f - f12);
                canvas4.restore();
            }
            j(j7);
            canvas4.restore();
            if (f12 >= f13) {
                hc2Var.Y(true);
            }
            l69Var = hc2Var.u3;
            if (l69Var == null) {
                if ((l69Var.e || l69Var.f) && (c77Var = hc2Var.T6) != null) {
                    canvas4.save();
                    canvas4.clipPath(c77Var.n());
                    Paint paint6 = hc2Var.u3.i;
                    z77 z77Var2 = hc2Var.W5;
                    int h24 = hc2Var.h2((z77Var2 == null || !z77Var2.c4() || hc2Var.W5.t1) ? ave.Fd : ave.Lb);
                    ave.i1();
                    paint6.setColor(ave.q1(0.2f, h24));
                    hc2Var.u3.c(canvas4, hc2Var.r0, hc2Var.x0, c77Var.getBounds(), hc2Var.X1(true));
                    canvas.restore();
                    return;
                }
                return;
            }
            return;
        }
        M = hc2Var2.l7 - hc2Var2.j7;
        compactAvatarColumnWidth = pm.M(11.0f);
        f4 = compactAvatarColumnWidth + M;
        z = nc2Var2.x0;
        if (z) {
        }
        f5 = f4;
        float f252 = hc2Var2.j7;
        if (z) {
        }
        float f262 = f252;
        int M42 = (int) (f5 - pm.M(9.0f));
        float f272 = f5 + f262;
        int M52 = (int) (f272 - pm.M(22.0f));
        if (f <= pm.M(8.0f)) {
        }
        if (hc2Var.r2 == null) {
        }
        wm8Var = this.m;
        if (wm8Var == null) {
        }
        i8 = i6;
        i9 = i;
        f7 = f5;
        int M142 = pm.M(20.0f) + i7 + hc2Var.Gb + this.q + hc2Var.A3 + i5;
        if (hc2Var.k3 == null) {
        }
        if (hc2Var.d5) {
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
        Q4 = hc2Var.W5.Q4();
        soc socVar32 = hc2Var.p5;
        if (socVar32 == null) {
        }
        if (Q4) {
        }
        if (hc2Var.c5) {
        }
        if (this.C) {
        }
        f11 = 255.0f;
        i14 = (int) f11;
        max = Math.max(hc2Var.Y4, (int) r12);
        while (true) {
            i15 = hc2Var.Z4;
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
        long j72 = j2;
        float f452 = f7;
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
        jn8 jn8Var22 = this.k;
        if (jn8Var22 == null) {
        }
        if (Q4) {
        }
        z2 = hc2Var.x2;
        if (!z2) {
        }
        if (z2) {
        }
        if (Q4) {
        }
        f13 = 1.0f;
        j(j72);
        canvas4.restore();
        if (f12 >= f13) {
        }
        l69Var = hc2Var.u3;
        if (l69Var == null) {
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((fc2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        gm8 gm8Var = this.l;
        if (gm8Var != null) {
            gm8Var.a.setState(StateSet.NOTHING);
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
    public final void i(z77 z77Var, boolean z) {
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
        q99 q99Var;
        int i2;
        int i3;
        boolean z10;
        CharSequence charSequence2;
        int i4;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        fc2 fc2Var;
        Boolean bool;
        rq9 W;
        kgc kgcVar;
        CharSequence charSequence3;
        int M;
        int i7;
        q99 q99Var2;
        ArrayList arrayList3;
        Object obj3;
        Object obj4;
        int i8;
        toc tocVar;
        boolean z11;
        boolean z12;
        CharSequence charSequence4;
        CharSequence charSequence5;
        byte[] bArr2;
        int i9;
        fc2 fc2Var2;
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
        fac facVar;
        ccf ccfVar;
        apc apcVar;
        CharSequence ellipsize;
        wo woVar;
        int currentTime;
        int i15;
        fac facVar2;
        ccf ccfVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String L02;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i16;
        boolean z17;
        int i17;
        z77 z77Var2 = z77Var;
        hc2 hc2Var = this.a;
        q99 q99Var3 = hc2Var.R;
        ArrayList arrayList5 = hc2Var.W4;
        int i18 = hc2Var.g6;
        if (hc2Var.s5 == null) {
            hc2Var.s5 = new xze();
        }
        hc2Var.e5 = false;
        hc2Var.B0(0);
        hc2Var.Q9 = true;
        hc2Var.aa = !hc2Var.A6;
        hc2Var.R1 = false;
        int min = Math.min(pm.M(500.0f), z77Var2.q1());
        hc2Var.j7 = pm.M(31.0f) + min;
        mfc s1 = z77.s1(z77Var2.k);
        boolean z18 = s1 instanceof hgc;
        if (z18) {
            hgc hgcVar = (hgc) s1;
            soc socVar = hgcVar.poll;
            boolean z19 = socVar.quiz;
            z5 = socVar.public_voters;
            boolean z20 = socVar.multiple_choice;
            int i19 = hgcVar.results.total_voters;
            this.H = socVar.close_date - ConnectionsManager.getInstance(i18).getCurrentTime() < 60 ? 0.0f : 1.0f;
            soc socVar2 = hgcVar.poll;
            boolean z21 = socVar2.closed;
            hc2Var.d5 = z21;
            z2 = z18;
            hc2Var.e5 = z77Var2.M0;
            this.v = socVar2.hide_results_until_close;
            TLRPC.TL_textWithEntities tL_textWithEntities4 = socVar2.question;
            if (z21) {
                L02 = rf6.L0(2131750613);
            } else {
                boolean z22 = socVar2.quiz;
                boolean z23 = socVar2.public_voters;
                L02 = z22 ? rf6.L0(z23 ? 2131745976 : 2131754201) : z23 ? rf6.L0(2131746119) : rf6.L0(2131754202);
            }
            L0 = L02;
            hc2Var.p5 = hgcVar.poll;
            apc apcVar2 = hgcVar.results;
            hc2Var.q5 = apcVar2.results;
            hc2Var.r5 = apcVar2.total_voters;
            CharSequence charSequence6 = z77Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(apcVar2.solution)) {
                z77Var2.m0();
                this.d = z77Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = hc2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = hc2Var.j7 - pm.M(38.0f);
                this.e = M2 - pm.M(18.0f);
                this.f = 0;
                apc apcVar3 = hgcVar.results;
                if (apcVar3 == null || apcVar3.solution_media == null) {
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
                        this.n = new wm8(i18, hc2Var, hc2Var.Dc, true);
                    } else {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i16 = i19;
                    }
                    z17 = z19;
                    i17 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.o(z77Var2, hgcVar.results.solution_media, z77Var, i17, sm8.c(-3, z77Var2.k), !z);
                    wm8 wm8Var = this.n;
                    if (wm8Var.W) {
                        this.f = wm8Var.f(i17);
                    }
                    if (hc2Var.R0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(rf6.L0(2131745977), ave.S2, min - pm.M(30.0f), TextUtils.TruncateAt.END), ave.S2, min - pm.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                x77 x77Var = new x77(z77Var2, this.d, ave.U2, i17 - pm.M(11.0f));
                hc2Var.w3 = x77Var;
                int M3 = pm.M(37.0f) + x77Var.b();
                int i20 = this.f;
                this.g = M3 + (i20 > 0 ? i20 + pm.M(14.0f) : 0);
                z3 = false;
                hc2Var.qb = pn.update(0, (View) hc2Var, false, hc2Var.qb, (ArrayList<w77>) hc2Var.w3.f);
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
            hc2Var.d5 = false;
            this.v = false;
            q1d q1dVar = ((kgc) s1).todo;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = q1dVar.title;
            L0 = rf6.L0((!q1dVar.others_can_complete || z77Var2.D0() == zhf.h(i18).e()) ? 2131748069 : 2131748194);
            tL_textWithEntities = tL_textWithEntities5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (z77Var2.M2 && (facVar2 = z77Var2.k) != null && (ccfVar2 = facVar2.translatedPoll) != null && (tL_textWithEntities2 = ccfVar2.a) != null) {
            tL_textWithEntities = tL_textWithEntities2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        hc2Var.c5 = z77Var2.j5();
        this.w = z77Var2.Q2();
        float f4 = f;
        this.x = o3h.a(w6i.a(z77Var2), 7);
        if (hc2Var.c5) {
            z77Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = wx3.l(new SpannableStringBuilder(tL_textWithEntities.text), ave.I2.getFontMetricsInt(), false);
        ArrayList<fec> arrayList6 = tL_textWithEntities.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable Q5 = z77.Q5(l, arrayList6, ave.I2.getFontMetricsInt(), true);
            z77.a(Q5, tL_textWithEntities.entities, hc2Var.W5.c4());
            charSequence = Q5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, ave.I2, (pm.M(2.0f) + min) - (hc2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        hc2Var.r2 = staticLayout;
        hc2Var.pb = pn.update(0, (View) hc2Var, false, hc2Var.pb, staticLayout);
        StaticLayout staticLayout2 = hc2Var.r2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i21 = 0; i21 < lineCount; i21++) {
                f2 = 0.0f;
                if (hc2Var.r2.getLineLeft(i21) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, ave.N2, min, truncateAt), ave.N2, (pm.M(2.0f) + min) - (hc2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        hc2Var.k3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = rf6.a0;
            if (!z8) {
                i15 = 0;
                if (z25) {
                    hc2Var.m3 = -((int) Math.ceil(hc2Var.k3.getLineLeft(0)));
                }
                hc2Var.m3 = i15;
            } else if (z25) {
                i15 = 0;
                hc2Var.m3 = i15;
            } else {
                hc2Var.m3 = (int) Math.ceil(r7 - hc2Var.k3.getLineWidth(0));
            }
        }
        int M4 = min - pm.M(z77Var2.c4() ? 28.0f : 8.0f);
        float f5 = f2;
        if (hc2Var.p6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? ave.C2 : ave.z2;
            if (z24) {
                kgc kgcVar2 = (kgc) s1;
                ellipsize = (hc2Var.W5.c4() || hc2Var.W5.D0() < 0 || kgcVar2.todo.others_can_complete) ? rf6.J(kgcVar2.todo.list.size(), "TodoCompleted", Integer.valueOf(z77.C0(kgcVar2))) : rf6.J(kgcVar2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(z77.C0(kgcVar2)), nth.k(zhf.w0, hc2Var.W5.d1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? rf6.L0(2131747665) : rf6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? rf6.L0(2131747666) : rf6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!hc2Var.d5 && z2) {
                hgc hgcVar2 = (hgc) s1;
                int i22 = hgcVar2.poll.close_date;
                if (i22 > 0 && (currentTime = i22 - ConnectionsManager.getInstance(i18).getCurrentTime()) > 0) {
                    soc socVar3 = hgcVar2.poll;
                    boolean z26 = socVar3.hide_results_until_close && !socVar3.creator;
                    jy2 jy2Var = this.j;
                    if (jy2Var == null) {
                        jy2Var = new jy2(new y51(this, z26, (byte) 3));
                        this.j = jy2Var;
                    }
                    z9 = z5;
                    jy2Var.a(currentTime);
                    wo woVar2 = hc2Var.F3;
                    if (woVar2 == null) {
                        wo woVar3 = new wo(false, true, true);
                        hc2Var.F3 = woVar3;
                        woVar3.setCallback(hc2Var);
                        woVar2 = hc2Var.F3;
                        woVar2.b = 17;
                        woVar2.N = pm.q.x;
                    }
                    woVar2.w(pm.M(11.0f));
                    hc2Var.F3.u(((z9 || z6) ? ave.C2 : ave.z2).getColor());
                    hc2Var.F3.t(rf6.M(currentTime, z26), !z, true);
                    woVar = hc2Var.E3;
                    if (woVar == null) {
                        wo woVar4 = new wo(false, true, true);
                        hc2Var.E3 = woVar4;
                        woVar4.setCallback(hc2Var);
                        woVar = hc2Var.E3;
                        woVar.b = 17;
                        woVar.N = pm.q.x;
                    }
                    woVar.w(pm.M(13.0f));
                    hc2Var.E3.u(((!z9 || z6) ? ave.C2 : ave.z2).getColor());
                    hc2Var.E3.t(ellipsize, !z, true);
                    hc2Var.D3 = null;
                }
            }
            z9 = z5;
            jy2 jy2Var2 = this.j;
            if (jy2Var2 != null) {
                jy2Var2.b();
            }
            hc2Var.F3 = null;
            woVar = hc2Var.E3;
            if (woVar == null) {
            }
            woVar.w(pm.M(13.0f));
            hc2Var.E3.u(((!z9 || z6) ? ave.C2 : ave.z2).getColor());
            hc2Var.E3.t(ellipsize, !z, true);
            hc2Var.D3 = null;
        }
        hc2Var.n3(z77Var2);
        e(z24 ? 30 : gg7.w1(i18).r4.Y.f());
        if (!z2 || (apcVar = ((hgc) s1).results) == null) {
            fe0 fe0Var = this.I;
            if (fe0Var != null) {
                fe0Var.d(null, false);
            }
        } else {
            fe0 fe0Var2 = this.I;
            if (fe0Var2 != null) {
                fe0Var2.d(apcVar.recent_voters, !z);
            }
        }
        if (!this.B && hc2Var.f5 && hc2Var.g5) {
            try {
                hc2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = hc2Var.R0 && (hc2Var.f5 || hc2Var.h5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = hc2Var.V4;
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
                fc2 fc2Var3 = (fc2) obj5;
                fc2Var3.b();
                hc2 hc2Var2 = fc2Var3.E;
                pn.release(hc2Var2, fc2Var3.r);
                fc2Var3.r = null;
                pn.release(hc2Var2, fc2Var3.B);
                fc2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = hc2Var.R0 && (hc2Var.c5 || hc2Var.d5 || hc2Var.e5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    fc2 fc2Var4 = (fc2) arrayList2.get(i24);
                    int i25 = fc2Var4.f;
                    fc2Var4.d = (int) Math.ceil(((fc2Var4.d - i25) * this.r) + i25);
                    float f7 = fc2Var4.h;
                    fc2Var4.g = ((fc2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            hc2Var.f5 = false;
            hc2Var.j5 = -1;
            hba B = hba.B(i18);
            z77 z77Var3 = hc2Var.W5;
            bArr = z77Var3 == null ? null : (byte[]) B.w.get("poll_" + z77Var3.I1());
        }
        int i26 = z77Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = hc2Var.r2;
        int height = i26 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i27 = 100;
        if (z2) {
            hc2Var.z1 = true;
            hgc hgcVar3 = (hgc) s1;
            if (hgcVar3.attached_media != null) {
                if (this.m == null) {
                    wm8 wm8Var2 = new wm8(i18, hc2Var, hc2Var.Dc, false);
                    this.m = wm8Var2;
                    wm8Var2.b.q0(hc2Var.W0);
                }
                int M5 = ((hc2Var.j7 - pm.M(13.0f)) - pm.M(2.0f)) - pm.M(2.0f);
                arrayList3 = arrayList2;
                q99Var = q99Var3;
                i2 = min;
                obj3 = pn.class;
                obj4 = tx3.class;
                this.m.o(z77Var2, hgcVar3.attached_media, z77Var, M5, sm8.c(-2, z77Var2.k), !z);
                wm8 wm8Var3 = this.m;
                if (wm8Var3.W) {
                    this.o = M5;
                    int f8 = wm8Var3.f(M5);
                    this.p = f8;
                    int M6 = pm.M(4.0f) + pm.M(4.0f) + f8;
                    this.q = M6;
                    height += M6;
                }
                if (hc2Var.R0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                q99Var = q99Var3;
                i2 = min;
                obj3 = pn.class;
                obj4 = tx3.class;
            }
            d0f.b(hgcVar3.poll, zhf.h(i18).e());
            soc socVar4 = hgcVar3.poll;
            ArrayList<toc> arrayList9 = socVar4.shuffled_answers;
            if (arrayList9 == null) {
                arrayList9 = socVar4.answers;
            }
            ArrayList<toc> arrayList10 = arrayList9;
            int size3 = socVar4.answers.size();
            int i28 = 0;
            while (true) {
                if (i28 >= size3) {
                    break;
                }
                if (hgcVar3.poll.answers.get(i28).media != null) {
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
                toc tocVar2 = arrayList10.get(i29);
                int i32 = size4;
                z77 z77Var4 = hc2Var.W5;
                int i33 = i29;
                if (!z77Var4.M2 || (facVar = z77Var4.k) == null || (ccfVar = facVar.translatedPoll) == null) {
                    i8 = i30;
                } else {
                    ArrayList arrayList11 = ccfVar.b;
                    int size5 = arrayList11.size();
                    i8 = i30;
                    int i34 = 0;
                    while (i34 < size5) {
                        Object obj6 = arrayList11.get(i34);
                        i34++;
                        ArrayList arrayList12 = arrayList11;
                        toc tocVar3 = (toc) obj6;
                        int i35 = size5;
                        if (Arrays.equals(tocVar3.option, tocVar2.option)) {
                            tocVar = tocVar3;
                            z11 = true;
                            break;
                        } else {
                            size5 = i35;
                            arrayList11 = arrayList12;
                        }
                    }
                }
                tocVar = tocVar2;
                z11 = false;
                int i36 = i31;
                CharSequence n = wx3.n(new SpannableStringBuilder(tocVar.text.text), ave.I2.getFontMetricsInt(), false, null, 0, 1.0f, i36);
                ArrayList<fec> arrayList13 = tocVar.text.entities;
                if (arrayList13 != null) {
                    Spannable R5 = z77.R5(n, arrayList13, ave.J2.getFontMetricsInt(), true, 1.2f, i36);
                    z12 = z11;
                    z77.a(R5, tocVar.text.entities, hc2Var.W5.c4());
                    charSequence4 = R5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = ((pn[]) spannable.getSpans(0, charSequence5.length(), obj3)).length + ((tx3[]) spannable.getSpans(0, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = 0;
                }
                i31 = i36 + i9;
                if (arrayList != null) {
                    for (int i37 = 0; i37 < arrayList.size(); i37++) {
                        toc tocVar4 = ((fc2) arrayList.get(i37)).s;
                        if (tocVar4 == tocVar || (tocVar4 != null && Arrays.equals(((fc2) arrayList.get(i37)).s.option, tocVar.option))) {
                            fc2Var2 = (fc2) arrayList.get(i37);
                            break;
                        }
                    }
                }
                fc2Var2 = null;
                fc2 fc2Var5 = new fc2(hc2Var);
                if (fc2Var2 != null) {
                    fc2Var5.v = fc2Var2.v;
                    fc2Var5.w = fc2Var2.w;
                    fc2Var5.x = fc2Var2.x;
                    fc2Var2.x = null;
                } else {
                    int h2 = hc2Var.h2(ave.c6);
                    fc2Var5.v = h2;
                    fc2Var5.w = ave.W(h2, 0, 0);
                }
                if (fc2Var5.x == null) {
                    fc2Var5.x = new um8(i18, hc2Var);
                }
                String c = sm8.c(tocVar.unshuffled_index, z77Var2.k);
                um8 um8Var = fc2Var5.x;
                um8Var.f = this.u;
                fc2 fc2Var6 = fc2Var2;
                toc tocVar5 = tocVar;
                byte[] bArr4 = bArr2;
                ArrayList arrayList14 = arrayList;
                ArrayList<toc> arrayList15 = arrayList10;
                int i38 = i8;
                Object obj7 = obj3;
                int i39 = height;
                int i40 = i18;
                boolean z29 = z12;
                Object obj8 = obj4;
                z77Var2 = z77Var;
                um8Var.g(z77Var2, tocVar.media, z77Var, c, !z);
                if (hc2Var.R0) {
                    fc2Var5.a();
                }
                fc2Var5.w.setCallback(hc2Var);
                fc2Var5.s = tocVar5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, ave.J2, i2 - pm.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                fc2Var5.p = staticLayout5;
                fc2Var5.o = false;
                fc2Var5.r = pn.update(0, (View) hc2Var, false, fc2Var5.r, staticLayout5);
                fc2Var5.b = pm.M(52.0f) + i39;
                fc2Var5.c = fc2Var5.p.getHeight();
                fc2Var5.u = z29;
                if (fc2Var6 != null && fc2Var6.u != z29) {
                    StaticLayout staticLayout6 = fc2Var6.p;
                    fc2Var5.A = staticLayout6;
                    fc2Var5.B = pn.update(0, (View) hc2Var, false, fc2Var5.B, staticLayout6);
                    fc2Var5.C = fc2Var6.b;
                    fc2Var5.D = fc2Var6.c;
                }
                arrayList5.add(fc2Var5);
                arrayList8.add(fc2Var5);
                int v = dd8.v(26.66f, fc2Var5.c, i39);
                int lineCount2 = fc2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? fc2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && fc2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - pm.M(10.0f)) - lineWidth;
                if (!hgcVar3.results.results.isEmpty()) {
                    int size6 = hgcVar3.results.results.size();
                    int i41 = 0;
                    while (i41 < size6) {
                        uoc uocVar = hgcVar3.results.results.get(i41);
                        int i42 = v;
                        int i43 = size6;
                        if (Arrays.equals(fc2Var5.s.option, uocVar.option)) {
                            um8 um8Var2 = fc2Var5.x;
                            if (um8Var2 != null) {
                                boolean z31 = !hc2Var.p6 && (hc2Var.c5 || hc2Var.e5 || hc2Var.d5 || (this.x && (!this.v || this.w)));
                                um8Var2.H.a(z31, (fc2Var6 == null || z) ? false : true);
                                um8 um8Var3 = fc2Var5.x;
                                int i44 = uocVar.voters;
                                if (fc2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                um8Var3.j(i44, z16);
                                fc2Var5.x.h(uocVar.recent_voters, (fc2Var6 == null || z) ? false : true);
                                float e = fc2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) pm.M(10.0f)) > e;
                                fc2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i12 = i42;
                                } else {
                                    fc2Var5.c = pm.M(22.0f) + fc2Var5.c;
                                    i12 = pm.M(22.0f) + i42;
                                }
                                z14 = true;
                            } else {
                                i12 = i42;
                                z14 = false;
                            }
                            fc2Var5.i = uocVar.chosen;
                            int i45 = uocVar.voters;
                            fc2Var5.j = i45;
                            fc2Var5.l = uocVar.correct;
                            if ((hc2Var.c5 || hc2Var.d5 || hc2Var.e5 || (this.x && (!this.v || this.w))) && (i13 = hgcVar3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = o3i.a(i45 / i13, f3, f4) * 100.0f;
                                i14 = (int) a;
                                fc2Var5.d = i14;
                                fc2Var5.e = a - i14;
                            } else {
                                f3 = f5;
                                fc2Var5.d = 0;
                                fc2Var5.e = f3;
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
                                fc2Var5.x.H.a(false, (fc2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i46 = 0;
                                while (i46 < size7) {
                                    arrayList4 = arrayList3;
                                    fc2 fc2Var7 = (fc2) arrayList4.get(i46);
                                    if (Arrays.equals(fc2Var5.s.option, fc2Var7.s.option)) {
                                        fc2Var5.f = fc2Var7.d;
                                        fc2Var5.h = fc2Var7.g;
                                        fc2Var5.k = fc2Var7.i;
                                        break;
                                    }
                                    i46++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = fc2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i11 = i33;
                                        hc2Var.j5 = i11;
                                        hc2Var.f5 = true;
                                        hc2Var.g5 = true;
                                        bArr3 = null;
                                    } else {
                                        i11 = i33;
                                    }
                                    if (hc2Var.c5 || this.w || !this.v) {
                                        contains = hc2Var.W5.x1.contains(fc2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = hc2Var.n7;
                                        if (contains) {
                                            checkBoxBaseArr[i11].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i11].g(false, false);
                                        }
                                    } else {
                                        hc2Var.n7[i11].g(fc2Var5.i, false);
                                    }
                                    hc2Var.n7[i11].e = 0.85f;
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
                            if (hc2Var.c5) {
                            }
                            contains = hc2Var.W5.x1.contains(fc2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = hc2Var.n7;
                            if (contains) {
                            }
                            hc2Var.n7[i11].e = 0.85f;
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
                if (hc2Var.c5) {
                }
                contains = hc2Var.W5.x1.contains(fc2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = hc2Var.n7;
                if (contains) {
                }
                hc2Var.n7[i11].e = 0.85f;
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
            ac2 ac2Var = hc2Var.Eb;
            if (ac2Var == null || !ac2Var.X() || !hgcVar3.poll.open_answers || hc2Var.d5 || z77Var2.r1 || z77Var2.x3() || hgcVar3.poll.answers.size() >= gg7.w1(i47).r4.Y.f()) {
                height = i48;
            } else {
                if (this.l == null) {
                    gm8 gm8Var = new gm8(hc2Var.getContext(), hc2Var.Dc);
                    this.l = gm8Var;
                    gm8Var.setCallback(hc2Var);
                    gm8Var.a.setCallback(hc2Var);
                }
                this.s = true;
                ac2 ac2Var2 = hc2Var.Eb;
                int O = ac2Var2 != null ? ac2Var2.O(hc2Var) : 0;
                boolean z33 = O > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(pm.M(44.33f), O);
                hc2Var.T1 = max;
                height = i48 + max;
            }
            int size8 = arrayList16.size();
            int i49 = 0;
            while (i49 < size8) {
                Object obj9 = arrayList16.get(i49);
                i49++;
                fc2 fc2Var8 = (fc2) obj9;
                fc2Var8.b();
                fc2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i27;
        } else {
            Object obj10 = pn.class;
            Object obj11 = tx3.class;
            q99Var = q99Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (s1 instanceof kgc) {
                kgc kgcVar3 = (kgc) s1;
                int size9 = kgcVar3.todo.list.size();
                int i50 = height;
                int i51 = 0;
                int i52 = 0;
                while (i51 < size9) {
                    p1d p1dVar = kgcVar3.todo.list.get(i51);
                    int i53 = i52;
                    CharSequence n2 = wx3.n(new SpannableStringBuilder(p1dVar.title.text), ave.I2.getFontMetricsInt(), false, null, 0, 1.0f, i53);
                    ArrayList<fec> arrayList18 = p1dVar.title.entities;
                    if (arrayList18 != null) {
                        Spannable R52 = z77.R5(n2, arrayList18, ave.J2.getFontMetricsInt(), true, 1.2f, i53);
                        z77.a(R52, p1dVar.title.entities, hc2Var.W5.c4());
                        charSequence2 = R52;
                    } else {
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i4 = size9;
                        i5 = i51;
                        obj = obj10;
                        i6 = ((pn[]) spannable2.getSpans(0, charSequence2.length(), obj)).length + ((tx3[]) spannable2.getSpans(0, charSequence2.length(), obj2)).length;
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
                            fc2Var = (fc2) arrayList17.get(i54);
                            p1d p1dVar2 = fc2Var.t;
                            if (p1dVar2 == p1dVar || (p1dVar2 != null && p1dVar2.id == p1dVar.id)) {
                                break;
                            }
                        }
                    }
                    fc2Var = null;
                    Boolean E = hba.B(i18).E(z77Var2, p1dVar);
                    fc2 fc2Var9 = new fc2(hc2Var);
                    fc2Var9.q = fc2Var != null ? fc2Var.q : null;
                    if (fc2Var != null) {
                        fc2Var9.v = fc2Var.v;
                        W = fc2Var.w;
                        fc2Var9.w = W;
                        bool = E;
                    } else {
                        int h22 = hc2Var.h2(ave.c6);
                        fc2Var9.v = h22;
                        bool = E;
                        W = ave.W(h22, 0, 0);
                        fc2Var9.w = W;
                    }
                    W.setCallback(hc2Var);
                    if (fc2Var != null) {
                        fc2Var9.y = fc2Var.y;
                        fc2Var9.z = fc2Var.z;
                        fc2Var.y = null;
                        fc2Var.z = null;
                    }
                    if (fc2Var9.y == null) {
                        fc2Var9.y = new nd0();
                    }
                    if (fc2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(hc2Var);
                        fc2Var9.z = imageReceiver;
                        imageReceiver.o0(pm.M(20.0f));
                    }
                    if (hc2Var.R0) {
                        fc2Var9.a();
                    }
                    fc2Var9.i = false;
                    if (kgcVar3.completions.isEmpty()) {
                        obj10 = obj;
                    } else {
                        ArrayList<m1d> arrayList19 = kgcVar3.completions;
                        int size10 = arrayList19.size();
                        obj10 = obj;
                        int i55 = 0;
                        while (i55 < size10) {
                            m1d m1dVar = arrayList19.get(i55);
                            int i56 = i55 + 1;
                            ArrayList<m1d> arrayList20 = arrayList19;
                            m1d m1dVar2 = m1dVar;
                            int i57 = size10;
                            if (m1dVar2.id == p1dVar.id) {
                                fc2Var9.i = true;
                                obj11 = obj2;
                                kgcVar = kgcVar3;
                                TLObject f22 = gg7.w1(i18).f2(nth.n(m1dVar2.completed_by));
                                fc2Var9.y.n(f22);
                                fc2Var9.z.S(f22, fc2Var9.y, null);
                                fc2Var9.q = new ore(nth.l(f22), 12.0f);
                                break;
                            }
                            i55 = i56;
                            arrayList19 = arrayList20;
                            size10 = i57;
                        }
                    }
                    obj11 = obj2;
                    kgcVar = kgcVar3;
                    if (bool != null) {
                        fc2Var9.i = bool.booleanValue();
                    }
                    if (!fc2Var9.i || z77Var2.q()) {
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
                    fc2Var9.t = p1dVar;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, ave.J2, i2 - pm.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    fc2Var9.p = staticLayout7;
                    fc2Var9.r = pn.update(0, (View) hc2Var, false, fc2Var9.r, staticLayout7);
                    fc2Var9.b = pm.M(52.0f) + i50;
                    fc2Var9.c = fc2Var9.p.getHeight();
                    fc2Var9.u = false;
                    if (fc2Var != null && fc2Var.u) {
                        StaticLayout staticLayout8 = fc2Var.p;
                        fc2Var9.A = staticLayout8;
                        fc2Var9.B = pn.update(0, (View) hc2Var, false, fc2Var9.B, staticLayout8);
                        fc2Var9.C = fc2Var.b;
                        fc2Var9.D = fc2Var.c;
                    }
                    arrayList5.add(fc2Var9);
                    arrayList8.add(fc2Var9);
                    i50 = dd8.v(26.66f, fc2Var9.c, i50);
                    hc2Var.n7[i5].g(fc2Var9.i, !z);
                    hc2Var.n7[i5].e = 1.0f;
                    i51 = i5 + 1;
                    kgcVar3 = kgcVar;
                    size9 = i4;
                }
                int size11 = arrayList17.size();
                int i58 = 0;
                while (i58 < size11) {
                    Object obj12 = arrayList17.get(i58);
                    i58++;
                    fc2 fc2Var10 = (fc2) obj12;
                    ImageReceiver imageReceiver2 = fc2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.J();
                        fc2Var10.z = null;
                    }
                }
                height = i50;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = hc2Var.j7 - pm.M(76.0f);
        int size12 = arrayList5.size();
        for (int i59 = 0; i59 < size12; i59++) {
            ((fc2) arrayList5.get(i59)).g = Math.max(pm.M(5.0f) / M8, r6.d / 100.0f);
        }
        hc2Var.setMessageObjectInternal(z77Var2);
        this.b = false;
        if (!hc2Var.p6 || hc2Var.x2) {
            this.b = true;
            M = pm.M(13.0f) + height;
        } else {
            M = height - pm.M(10.0f);
        }
        int M9 = pm.M(73.0f);
        int i60 = hc2Var.Gb;
        hc2Var.y0 = M9 + i60 + M;
        if (hc2Var.L) {
            hc2Var.Gb = i60 - pm.M(1.0f);
        }
        hc2Var.H2 = false;
        if (z9 || z6) {
            int i61 = 0;
            int i62 = 0;
            i7 = 3;
            while (i61 < 3) {
                i62 = Math.max(i62, (int) Math.ceil(ave.G2.measureText(i61 == 0 ? rf6.L0(2131746641) : i61 == 1 ? rf6.L0(2131746687) : rf6.L0(2131747666))));
                i61++;
            }
            int extraTimeX = hc2Var.getExtraTimeX() + hc2Var.ia + (z77Var2.c4() ? pm.M(20.0f) : 0);
            q99Var.getClass();
            q99Var2 = q99Var;
            if (q99Var2.p && !hc2Var.J2() && extraTimeX >= ((hc2Var.j7 - pm.M(76.0f)) - i62) / 2) {
                hc2Var.y0 = pm.M(18.0f) + hc2Var.y0;
                hc2Var.H2 = true;
            }
        } else {
            q99Var2 = q99Var;
            i7 = 3;
        }
        q99Var2.getClass();
        if (q99Var2.p) {
            return;
        }
        q99Var2.o(i2, i7);
        hc2Var.y0 = dd8.v(12.0f, q99Var2.m, hc2Var.y0);
        int extraTimeX2 = hc2Var.getExtraTimeX() + hc2Var.ia + (z77Var2.c4() ? pm.M(20.0f) : 0);
        if (hc2Var.J2() || extraTimeX2 < (hc2Var.j7 - pm.M(24.0f)) - q99Var2.r) {
            return;
        }
        hc2Var.y0 = pm.M(16.0f) + hc2Var.y0;
        q99Var2.k -= pm.M(16.0f);
    }

    public final void j(long j) {
        fe0 fe0Var;
        z77 z77Var;
        hc2 hc2Var = this.a;
        ArrayList arrayList = hc2Var.W4;
        if (hc2Var.f5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = hc2Var.n5 + j;
            hc2Var.n5 = f;
            if (f >= 500.0f) {
                hc2Var.n5 = 500.0f;
                f = 500.0f;
            }
            if (hc2Var.m5) {
                hc2Var.k5 = (pm.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                hc2Var.k5 = 4.0f - ((1.0f - pm.F.getInterpolation(f / 500.0f)) * (hc2Var.l5 ? 360 : ws7.s4));
            }
            if (hc2Var.n5 == 500.0f) {
                boolean z = hc2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    hc2Var.k5 = -266.0f;
                }
                hc2Var.m5 = !z;
                if (hc2Var.l5) {
                    hc2Var.l5 = false;
                }
                hc2Var.n5 = 0.0f;
            }
            hc2Var.invalidate();
        }
        if (!hc2Var.x5 || ((z77Var = hc2Var.W5) != null && z77Var.L0)) {
            float f2 = hc2Var.y5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                hc2Var.y5 = f3;
                if (f3 < 0.0f) {
                    hc2Var.y5 = 0.0f;
                }
                hc2Var.invalidate();
            }
        } else {
            float f4 = hc2Var.y5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                hc2Var.y5 = f5;
                if (f5 > 1.0f) {
                    hc2Var.y5 = 1.0f;
                }
                hc2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = hc2Var.X4 + j;
            hc2Var.X4 = f6;
            if (f6 >= 300.0f) {
                hc2Var.X4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = pm.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                hc2Var.f5 = false;
                if (hc2Var.h5 && hc2Var.i5 && (fe0Var = this.I) != null) {
                    fe0Var.d(null, false);
                }
                hc2Var.h5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((fc2) arrayList.get(i)).k = false;
                }
            }
            hc2Var.invalidate();
        }
    }
}
