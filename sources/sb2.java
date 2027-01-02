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
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sb2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public ee0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final nb2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public jx2 j;
    public kk8 k;
    public mj8 l;
    public ak8 m;
    public ak8 n;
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

    public sb2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (!z || i == 0 || arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new wa((byte) 24));
        int size = arrayList.size();
        for (int i2 = 0; i2 < size && i > 0; i2++) {
            lb2 lb2Var = (lb2) arrayList.get(i2);
            int i3 = lb2Var.d;
            if (i3 > 0) {
                lb2Var.d = i3 + 1;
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
        wb9 wb9Var;
        nb2 nb2Var = this.a;
        u76 u76Var = nb2Var.A4;
        tb2 tb2Var = nb2Var.Vb;
        if ((this.d instanceof Spannable) && nb2Var.w3 != null && nb2Var.z4 == -1 && !nb2Var.Rc) {
            boolean z5 = true;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && (nb2Var.B4 == 1 || nb2Var.y4 != null))) {
                int x = (int) motionEvent.getX();
                int V1 = (int) nb2Var.V1(motionEvent);
                float f2 = x;
                float f3 = nb2Var.A5;
                if (f2 >= f3) {
                    float f4 = V1;
                    float f5 = nb2Var.B5;
                    if (f4 >= f5) {
                        l57 l57Var = nb2Var.w3;
                        if (f2 <= f3 + l57Var.c && f4 <= f5 + l57Var.c(tb2Var)) {
                            int i = (int) (f4 - nb2Var.B5);
                            int i2 = 0;
                            for (int i3 = 0; i3 < nb2Var.w3.f.size() && ((k57) nb2Var.w3.f.get(i3)).t(nb2Var.w3.f, tb2Var) <= i; i3++) {
                                i2 = i3;
                            }
                            try {
                                k57 k57Var = (k57) nb2Var.w3.f.get(i2);
                                float f6 = nb2Var.A5;
                                if (k57Var.p()) {
                                    try {
                                        f = nb2Var.w3.e;
                                    } catch (Exception e) {
                                        e = e;
                                        z = true;
                                        xc4.g(e, z);
                                        return false;
                                    }
                                } else {
                                    f = 0.0f;
                                }
                                int i4 = (int) (f2 - (f6 - f));
                                int t = (int) (i - k57Var.t(nb2Var.w3.f, tb2Var));
                                int lineForVertical = k57Var.e.getLineForVertical(t);
                                int i5 = 0;
                                float f7 = i4;
                                int offsetForHorizontal = k57Var.n + k57Var.e.getOffsetForHorizontal(lineForVertical, f7);
                                float lineLeft = k57Var.e.getLineLeft(lineForVertical);
                                if (lineLeft <= f7 && lineLeft + k57Var.e.getLineWidth(lineForVertical) >= f7) {
                                    Spannable spannable = (Spannable) this.d;
                                    CharacterStyle[] characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                    if (characterStyleArr3 == null || characterStyleArr3.length == 0) {
                                        characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cff.class);
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    boolean z6 = characterStyleArr3 != null ? z2 : false;
                                    characterStyleArr3 = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, pn.class);
                                    if (characterStyleArr3.length != 0 && ((!(characterStyleArr3[0] instanceof aff) || aff.h) && !pm.E1())) {
                                        if (motionEvent.getAction() == 0) {
                                            CharacterStyle characterStyle2 = characterStyleArr3[0];
                                            if (characterStyle2 instanceof pn) {
                                                pn pnVar2 = nb2Var.w4;
                                                if (pnVar2 == null || pnVar2 != characterStyle2) {
                                                    nb2Var.x3(1);
                                                    nb2Var.w4 = (pn) characterStyleArr3[0];
                                                    nb2Var.B4 = 1;
                                                }
                                            } else {
                                                y76 y76Var = nb2Var.x4;
                                                if (y76Var == null || y76Var.i != characterStyle2) {
                                                    u76Var.m(y76Var, true);
                                                    float[] fArr = nb2.Se;
                                                    y76 y76Var2 = new y76(characterStyleArr3[0], nb2Var.Dc, f7, t, 0);
                                                    nb2Var.x4 = y76Var2;
                                                    y76Var2.d(eve.u0(nb2Var.W5.c4() ? eve.xc : eve.we, nb2Var.Dc));
                                                    if (k57Var.M && (wb9Var = nb2Var.v8) != null) {
                                                        nb2Var.x4.d(eve.q1(eve.I.o() ? 0.13f : 0.1f, wb9Var.h()));
                                                    }
                                                    nb2Var.C0 = i2;
                                                    nb2Var.B0 = -1;
                                                    nb2Var.B4 = 1;
                                                    try {
                                                        n76 b = nb2Var.x4.b();
                                                        int[] f22 = nb2.f2(spannable, nb2Var.x4.i);
                                                        int i6 = f22[0];
                                                        int i7 = k57Var.n;
                                                        int i8 = i6 - i7;
                                                        f22[0] = i8;
                                                        f22[1] = f22[1] - i7;
                                                        b.d(k57Var.e, i8, 0.0f);
                                                        k57Var.e.getSelectionPath(f22[0], f22[1], b);
                                                        if (f22[1] >= k57Var.r) {
                                                            int i9 = i2 + 1;
                                                            while (i9 < nb2Var.w3.f.size()) {
                                                                k57 k57Var2 = (k57) nb2Var.w3.f.get(i9);
                                                                if (z6) {
                                                                    try {
                                                                        int i10 = k57Var2.n;
                                                                        characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i10, i10, cff.class);
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        z4 = z5;
                                                                        xc4.g(e, z4);
                                                                        u76Var.a(nb2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                        nb2Var.Qc = z4;
                                                                        nb2Var.invalidate();
                                                                        return z4;
                                                                    }
                                                                } else {
                                                                    int i11 = k57Var2.n;
                                                                    characterStyleArr2 = (CharacterStyle[]) spannable.getSpans(i11, i11, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr2 == null || characterStyleArr2.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle3 = characterStyleArr2[i5];
                                                                y76 y76Var3 = nb2Var.x4;
                                                                if (characterStyle3 != y76Var3.i) {
                                                                    z3 = z5;
                                                                    break;
                                                                }
                                                                n76 b2 = y76Var3.b();
                                                                z3 = z5;
                                                                try {
                                                                    b2.d(k57Var2.e, i5, k57Var2.t(nb2Var.w3.f, tb2Var) - k57Var.t(nb2Var.w3.f, tb2Var));
                                                                    int i12 = (f22[z3 ? 1 : 0] + k57Var.n) - k57Var2.n;
                                                                    k57Var2.e.getSelectionPath(0, i12, b2);
                                                                    if (i12 < k57Var2.r - 1) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    z5 = z3 ? 1 : 0;
                                                                    i5 = 0;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    z4 = z3;
                                                                    xc4.g(e, z4);
                                                                    u76Var.a(nb2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                                    nb2Var.Qc = z4;
                                                                    nb2Var.invalidate();
                                                                    return z4;
                                                                }
                                                            }
                                                        }
                                                        z3 = z5;
                                                        i5 = 0;
                                                        if (f22[i5] <= k57Var.n) {
                                                            int i13 = 0;
                                                            for (int i14 = i2 - 1; i14 >= 0; i14--) {
                                                                k57 k57Var3 = (k57) nb2Var.w3.f.get(i14);
                                                                if (z6) {
                                                                    int i15 = k57Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i15, i15, cff.class);
                                                                } else {
                                                                    int i16 = k57Var3.r - 1;
                                                                    characterStyleArr = (CharacterStyle[]) spannable.getSpans(i16, i16, ClickableSpan.class);
                                                                }
                                                                if (characterStyleArr == null || characterStyleArr.length == 0) {
                                                                    break;
                                                                }
                                                                CharacterStyle characterStyle4 = characterStyleArr[0];
                                                                y76 y76Var4 = nb2Var.x4;
                                                                if (characterStyle4 != y76Var4.i) {
                                                                    break;
                                                                }
                                                                n76 b3 = y76Var4.b();
                                                                i13 -= k57Var3.w;
                                                                int i17 = f22[0];
                                                                int i18 = k57Var.n;
                                                                int i19 = k57Var3.n;
                                                                int i20 = (i17 + i18) - i19;
                                                                int i21 = (f22[z3 ? 1 : 0] + i18) - i19;
                                                                b3.d(k57Var3.e, i20, i13);
                                                                k57Var3.e.getSelectionPath(i20, i21, b3);
                                                                if (i20 > k57Var3.n) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = z3 ? 1 : 0;
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        z3 = z5;
                                                    }
                                                    u76Var.a(nb2Var.x4, Integer.valueOf(z4 ? 1 : 0));
                                                    nb2Var.Qc = z4;
                                                    nb2Var.invalidate();
                                                    return z4;
                                                }
                                            }
                                            z4 = true;
                                            nb2Var.Qc = z4;
                                            nb2Var.invalidate();
                                            return z4;
                                        }
                                        CharacterStyle characterStyle5 = characterStyleArr3[0];
                                        if ((characterStyle5 instanceof pn) && (pnVar = nb2Var.w4) == characterStyle5) {
                                            if (nb2Var.Eb.q2(pnVar)) {
                                                z = true;
                                                try {
                                                    nb2Var.x3(1);
                                                    nb2Var.w4 = null;
                                                    return true;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    xc4.g(e, z);
                                                    return false;
                                                }
                                            }
                                            nb2Var.x3(1);
                                            nb2Var.w4 = null;
                                        } else {
                                            y76 y76Var5 = nb2Var.x4;
                                            if (y76Var5 != null && characterStyle5 == (characterStyle = y76Var5.i)) {
                                                nb2Var.Eb.d0(nb2Var, characterStyle, false);
                                                nb2Var.x3(1);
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
                nb2Var.x3(1);
                return false;
            }
            if (motionEvent.getAction() == 1) {
                nb2Var.y4 = null;
                nb2Var.u3();
                return false;
            }
        }
        return false;
    }

    public final void b(boolean z) {
        boolean z2;
        nb2 nb2Var = this.a;
        n57 n57Var = nb2Var.W5;
        if (n57Var != null) {
            fec r1 = n57.r1(n57Var);
            if (r1 instanceof bfc) {
                bfc bfcVar = (bfc) r1;
                byte b = 0;
                if (nb2Var.n7 != null) {
                    int min = Math.min(bfcVar.poll.answers.size(), nb2Var.n7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = nb2Var.n7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                ioc iocVar = bfcVar.results;
                boolean z3 = nb2Var.c5;
                boolean z4 = (z3 || nb2Var.d5 || !this.w || iocVar == null || iocVar.total_voters == 0 || !bfcVar.poll.creator) ? false : true;
                boolean z5 = (z3 || nb2Var.d5 || this.x) ? false : true;
                aoc aocVar = bfcVar.poll;
                boolean z6 = aocVar.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = md6.M0(2131746708, null);
                    b = 84;
                } else if (!z4 || (aocVar.multiple_choice && z5 && z2)) {
                    if (aocVar.multiple_choice && z5) {
                        charSequence = md6.M0(2131746687, null);
                        b = 83;
                    } else if (!nb2Var.p6 && z6 && ((z3 && (!this.v || this.w)) || (nb2Var.d5 && iocVar.total_voters != 0))) {
                        charSequence = md6.a0(null, null, 2131746636, Integer.valueOf(iocVar.total_voters));
                        b = 80;
                    }
                } else if (z6) {
                    charSequence = md6.a0(null, null, 2131746636, Integer.valueOf(iocVar.total_voters));
                    b = 80;
                } else if (n57Var.M0) {
                    charSequence = pm.K2(md6.M0(2131746642, null), false, -pm.M(2.6666667f), 0.0f, 1.0f, R.drawable.msg_mini_forumarrow);
                    b = 82;
                } else {
                    charSequence = pm.I2(md6.G(iocVar.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                    b = 81;
                }
                if (b != 0) {
                    if (this.k == null) {
                        kk8 kk8Var = new kk8(nb2Var, nb2Var.Dc);
                        this.k = kk8Var;
                        kk8Var.setCallback(nb2Var);
                        kk8Var.a.setCallback(nb2Var);
                        kk8Var.d.setCallback(nb2Var);
                    }
                    nb2Var.C2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    nb2Var.x2 = true;
                    nb2Var.B2 = b;
                    nb2Var.x0();
                }
                nb2Var.W(z);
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
        nb2 nb2Var;
        boolean z;
        gb2 gb2Var;
        int i;
        mj8 mj8Var;
        int i2;
        int[] iArr;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        nb2 nb2Var2 = this.a;
        u76 u76Var = nb2Var2.A4;
        int[] iArr2 = nb2Var2.Q2;
        int[] iArr3 = nb2Var2.O2;
        Drawable[] drawableArr = nb2Var2.M2;
        ArrayList arrayList = nb2Var2.W4;
        n57 n57Var = nb2Var2.W5;
        int i6 = 0;
        if (n57Var.T == 0 && (((!nb2Var2.f5 && !nb2Var2.h5) || n57Var.Q4()) && !arrayList.isEmpty())) {
            n57 n57Var2 = nb2Var2.W5;
            if (n57Var2.D == 17 && n57Var2.D4()) {
                int x = (int) motionEvent.getX();
                int V1 = (int) nb2Var2.V1(motionEvent);
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            if (motionEvent.getAction() != 3) {
                                return false;
                            }
                            h();
                            return false;
                        }
                        if ((nb2Var2.o5 == -1 && !nb2Var2.w5) || (drawable = drawableArr[0]) == null) {
                            return false;
                        }
                        drawable.setHotspot(x, V1);
                        return false;
                    }
                    if (nb2Var2.z5 != -1) {
                        nb2Var2.playSoundEffect(0);
                        if (nb2Var2.W5 != null && (gb2Var = nb2Var2.Eb) != null && nb2Var2.z5 == 0) {
                            gb2Var.a3(nb2Var2);
                        }
                        nb2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    if (nb2Var2.E5) {
                        nb2Var2.playSoundEffect(0);
                        nb2Var2.G0();
                        nb2Var2.E5 = false;
                        h();
                        return false;
                    }
                    if (nb2Var2.w5) {
                        nb2Var2.playSoundEffect(0);
                        nb2Var2.G0();
                        nb2Var2.w5 = false;
                        nb2Var2.z5 = -1;
                        h();
                        return false;
                    }
                    y76 y76Var = nb2Var2.x4;
                    if (y76Var != null) {
                        CharacterStyle characterStyle = y76Var.i;
                        if (characterStyle instanceof URLSpan) {
                            nb2Var2.Eb.d0(nb2Var2, characterStyle, false);
                        } else if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(nb2Var2);
                        }
                        nb2Var2.x3(4);
                        return false;
                    }
                    if (nb2Var2.o5 == -1) {
                        return false;
                    }
                    nb2Var2.playSoundEffect(0);
                    h();
                    if (this.F) {
                        lb2 lb2Var = (lb2) arrayList.get(nb2Var2.o5);
                        ImageReceiver imageReceiver = lb2Var.x.c;
                        boc bocVar = lb2Var.s;
                        fec fecVar = bocVar.media;
                        motionEvent.getX();
                        motionEvent.getY();
                        int i7 = lb2Var.s.unshuffled_index;
                        gb2 gb2Var2 = nb2Var2.Eb;
                        if (gb2Var2 != null) {
                            gb2Var2.q1(nb2Var2, bocVar, fecVar, i7);
                        }
                    } else if (nb2Var2.W5.r1) {
                        Toast.makeText(nb2Var2.getContext(), md6.M0(nb2Var2.W5.Q4() ? 2131748099 : 2131748097, null), 1).show();
                    } else {
                        lb2 lb2Var2 = (lb2) arrayList.get(nb2Var2.o5);
                        boc bocVar2 = lb2Var2.s;
                        if (nb2Var2.c5 || nb2Var2.d5) {
                            new ArrayList().add(bocVar2);
                            nb2Var2.Eb.p0(nb2Var2, bocVar2);
                        } else {
                            if (this.x) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(bocVar2);
                                nb2Var = nb2Var2;
                                nb2Var2.Eb.F1(nb2Var, arrayList2, lb2Var2.j, pm.M(50.0f) + lb2Var2.a, nb2Var2.Gb + lb2Var2.b);
                            } else {
                                aoc aocVar = nb2Var2.p5;
                                if (aocVar == null || !aocVar.multiple_choice) {
                                    int i8 = nb2Var2.o5;
                                    nb2Var2.j5 = i8;
                                    nb2Var2.f5 = true;
                                    nb2Var2.n5 = 0.0f;
                                    nb2Var2.l5 = true;
                                    nb2Var2.k5 = 360.0f;
                                    nb2Var2.m5 = false;
                                    if (lb2Var2.t != null) {
                                        nb2Var2.k4(i8, true);
                                    } else {
                                        nb2Var2.g5 = true;
                                        ArrayList arrayList3 = new ArrayList();
                                        arrayList3.add(bocVar2);
                                        nb2Var = nb2Var2;
                                        nb2Var2.Eb.F1(nb2Var, arrayList3, -1, 0, 0);
                                    }
                                } else {
                                    boolean contains = nb2Var2.W5.x1.contains(bocVar2);
                                    n57 n57Var3 = nb2Var2.W5;
                                    if (contains) {
                                        n57Var3.x1.remove(bocVar2);
                                        z = true;
                                        nb2Var2.n7[nb2Var2.o5].f(-1, false, true);
                                    } else {
                                        z = true;
                                        n57Var3.x1.add(bocVar2);
                                        nb2Var2.n7[nb2Var2.o5].f(-1, true, true);
                                    }
                                    b(z);
                                }
                            }
                            nb2Var2 = nb2Var;
                        }
                    }
                    nb2Var2.o5 = -1;
                    nb2Var2.invalidate();
                    return false;
                }
                nb2Var2.o5 = -1;
                nb2Var2.w5 = false;
                nb2Var2.z5 = -1;
                nb2Var2.E5 = false;
                nb2Var2.x3(4);
                int i9 = nb2Var2.C5;
                if (i9 != -1 && nb2Var2.D5 != -1 && Math.abs(x - i9) < pm.M(20.0f) && Math.abs(V1 - nb2Var2.D5) < pm.M(20.0f)) {
                    nb2Var2.E5 = true;
                    h();
                    nb2Var2.invalidate();
                    return true;
                }
                if (nb2Var2.x5 && (i4 = nb2Var2.u5) != -1 && x >= i4 && x <= pm.M(40.0f) + i4 && V1 >= (i5 = nb2Var2.v5) && V1 <= pm.M(40.0f) + i5) {
                    nb2Var2.w5 = true;
                    iArr3[0] = 3;
                    Drawable drawable2 = drawableArr[0];
                    if (drawable2 != null) {
                        drawable2.setBounds(nb2Var2.u5 - pm.M(8.0f), nb2Var2.v5 - pm.M(8.0f), pm.M(32.0f) + nb2Var2.u5, pm.M(32.0f) + nb2Var2.v5);
                        drawableArr[0].setHotspot(x, V1);
                        drawableArr[0].setState(iArr2);
                    }
                    h();
                    nb2Var2.invalidate();
                    return true;
                }
                if (nb2Var2.W5.M0) {
                    h();
                    nb2Var2.invalidate();
                    return false;
                }
                h();
                int i10 = 0;
                boolean z4 = false;
                while (i10 < arrayList.size()) {
                    i = i6;
                    lb2 lb2Var3 = (lb2) arrayList.get(i10);
                    int M = (lb2Var3.b + nb2Var2.Gb) - pm.M(13.0f);
                    StaticLayout staticLayout = lb2Var3.p;
                    if (staticLayout != null && (staticLayout.getText() instanceof Spannable)) {
                        float f = x;
                        float f2 = lb2Var3.m;
                        if (f >= f2) {
                            float f3 = V1;
                            float f4 = lb2Var3.n;
                            if (f3 >= f4 && !nb2Var2.W5.t1) {
                                int i11 = x - ((int) f2);
                                int i12 = V1 - ((int) f4);
                                try {
                                } catch (Exception e) {
                                    e = e;
                                    iArr = iArr3;
                                }
                                if (i12 <= lb2Var3.p.getHeight()) {
                                    int lineForVertical = lb2Var3.p.getLineForVertical(i12);
                                    float f5 = i11;
                                    int offsetForHorizontal = lb2Var3.p.getOffsetForHorizontal(lineForVertical, f5);
                                    float lineLeft = lb2Var3.p.getLineLeft(lineForVertical);
                                    if (lineLeft <= f5 && lineLeft + lb2Var3.p.getLineWidth(lineForVertical) >= f5) {
                                        Spannable spannable = (Spannable) lb2Var3.p.getText();
                                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                                        if (clickableSpanArr.length != 0 && ((!(clickableSpanArr[i] instanceof aff) || aff.h) && !pm.E1())) {
                                            y76 y76Var2 = nb2Var2.x4;
                                            if (y76Var2 != null) {
                                                iArr = iArr3;
                                                try {
                                                    z3 = z4;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    z2 = true;
                                                    xc4.g(e, z2);
                                                    i3 = lb2Var3.a;
                                                    if (x >= i3) {
                                                        if (V1 > pm.M(26.0f) + M + lb2Var3.c) {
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
                                                    xc4.g(e, z2);
                                                    i3 = lb2Var3.a;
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
                                            u76Var.m(y76Var2, true);
                                            ClickableSpan clickableSpan = clickableSpanArr[i];
                                            ave aveVar = nb2Var2.Dc;
                                            float[] fArr = nb2.Se;
                                            y76 y76Var3 = new y76(clickableSpan, aveVar, f, f3, 0);
                                            nb2Var2.x4 = y76Var3;
                                            y76Var3.d(eve.u0(nb2Var2.W5.c4() ? eve.xc : eve.we, nb2Var2.Dc));
                                            nb2Var2.B0 = i10;
                                            nb2Var2.B4 = 4;
                                            nb2Var2.s();
                                            try {
                                                n76 b = nb2Var2.x4.b();
                                                int[] f22 = nb2.f2(spannable, nb2Var2.x4.i);
                                                b.d(lb2Var3.p, f22[i], 0.0f);
                                                lb2Var3.p.getSelectionPath(f22[i], f22[1], b);
                                            } catch (Exception e4) {
                                                xc4.g(e4, true);
                                            }
                                            u76Var.a(nb2Var2.x4, 4);
                                            try {
                                                nb2Var2.invalidate();
                                            } catch (Exception e5) {
                                                e = e5;
                                                z2 = true;
                                                z4 = true;
                                                xc4.g(e, z2);
                                                i3 = lb2Var3.a;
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
                    i3 = lb2Var3.a;
                    if (x >= i3 && x <= (i3 + nb2Var2.j7) - pm.M(31.0f) && V1 >= M) {
                        if (V1 > pm.M(26.0f) + M + lb2Var3.c) {
                            nb2Var2.o5 = i10;
                            yj8 yj8Var = lb2Var3.x;
                            boolean z5 = (yj8Var == null || !yj8Var.h || x <= (lb2Var3.a + nb2Var2.j7) - pm.M(81.0f)) ? i : 1;
                            this.F = z5;
                            if (z5 == 0) {
                                iArr[i] = 1;
                                lb2Var3.w.setHotspot(x, V1);
                                lb2Var3.w.setState(iArr2);
                                nb2Var2.invalidate();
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
                if (!z4 && this.s && (mj8Var = this.l) != null) {
                    km9 km9Var = mj8Var.a;
                    if (mj8Var.getBounds().contains(x, V1)) {
                        km9Var.setHotspot(x, V1);
                        km9Var.setState(mj8Var.e);
                        i2 = i;
                    } else {
                        i2 = -1;
                    }
                    nb2Var2.z5 = i2;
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
        ak8 ak8Var;
        ak8 ak8Var2;
        nb2 nb2Var = this.a;
        n57 n57Var = nb2Var.W5;
        if (n57Var != null && n57Var.D == 17 && !n57Var.B4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int V1 = (int) nb2Var.V1(motionEvent);
            ak8 ak8Var3 = this.m;
            if (ak8Var3 != null) {
                if (ak8Var3.b0 && ak8Var3.a.f && ak8Var3.O.e(x - ak8Var3.P, V1 - ak8Var3.Q, action)) {
                    if (action == 0) {
                        nb2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    nb2Var.j1 = true;
                    nb2Var.invalidate();
                    return true;
                }
                ak8 ak8Var4 = this.m;
                if ((ak8Var4.b0 || ak8Var4.a0) && ak8Var4.k(x, V1, action)) {
                    nb2Var.j1 = true;
                    nb2Var.invalidate();
                    return true;
                }
            }
            if (nb2Var.W5.L0 && (ak8Var2 = this.n) != null) {
                if (ak8Var2.b0 && ak8Var2.a.f && ak8Var2.O.e(x - ak8Var2.P, V1 - ak8Var2.Q, action)) {
                    if (action == 0) {
                        nb2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    nb2Var.j1 = true;
                    nb2Var.invalidate();
                    return true;
                }
                ak8 ak8Var5 = this.n;
                if ((ak8Var5.b0 || ak8Var5.a0) && ak8Var5.k(x, V1, action)) {
                    nb2Var.j1 = true;
                    nb2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                ak8 ak8Var6 = this.m;
                if (ak8Var6 != null && ak8Var6.W && ak8Var6.getBounds().contains(x, V1)) {
                    this.G = (byte) -2;
                    nb2Var.invalidate();
                    return true;
                }
                if (nb2Var.W5.L0 && (ak8Var = this.n) != null && ak8Var.W && ak8Var.getBounds().contains(x, V1)) {
                    this.G = (byte) -3;
                    nb2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                nb2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    ak8 ak8Var7 = this.m;
                    ImageReceiver imageReceiver = ak8Var7.b;
                    fec fecVar = ak8Var7.X;
                    gb2 gb2Var = nb2Var.Eb;
                    if (gb2Var != null) {
                        gb2Var.q1(nb2Var, null, fecVar, -2);
                    }
                } else if (b == -3) {
                    ak8 ak8Var8 = this.n;
                    ImageReceiver imageReceiver2 = ak8Var8.b;
                    fec fecVar2 = ak8Var8.X;
                    gb2 gb2Var2 = nb2Var.Eb;
                    if (gb2Var2 != null) {
                        gb2Var2.q1(nb2Var, null, fecVar2, -3);
                    }
                }
                this.G = (byte) -1;
                nb2Var.invalidate();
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
        nb2 nb2Var = this.a;
        CheckBoxBase[] checkBoxBaseArr = nb2Var.n7;
        if (checkBoxBaseArr != null) {
            if (checkBoxBaseArr.length != i) {
                int i2 = 0;
                while (true) {
                    CheckBoxBase[] checkBoxBaseArr2 = nb2Var.n7;
                    if (i2 >= checkBoxBaseArr2.length) {
                        break;
                    }
                    checkBoxBaseArr2[i2].l = false;
                    i2++;
                }
            }
            if (this.I != null) {
                this.I = new ee0(nb2Var.g6, nb2Var, pm.M(16.0f), pm.M(7.0f), pm.O(1.0f));
                return;
            }
            return;
        }
        nb2Var.n7 = new CheckBoxBase[i];
        int i3 = 0;
        while (true) {
            CheckBoxBase[] checkBoxBaseArr3 = nb2Var.n7;
            if (i3 >= checkBoxBaseArr3.length) {
                break;
            }
            checkBoxBaseArr3[i3] = new CheckBoxBase(20, nb2Var.Dc, nb2Var);
            nb2Var.n7[i3].k(false);
            nb2Var.n7[i3].j(true);
            nb2Var.n7[i3].d(9);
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
        nb2 nb2Var;
        Drawable[] drawableArr;
        RectF rectF;
        int i6;
        float f6;
        tb2 tb2Var;
        ArrayList arrayList;
        int[] iArr;
        int i7;
        ak8 ak8Var;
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
        y29 y29Var;
        q47 q47Var;
        kk8 kk8Var;
        wo woVar;
        byte[] bArr;
        boc bocVar;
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
        aoc aocVar;
        CheckBoxBase checkBoxBase;
        yj8 yj8Var;
        CheckBoxBase checkBoxBase2;
        byte[] bArr2;
        int i40;
        aoc aocVar2;
        float f17;
        float M3;
        int extraTextX;
        float f18;
        float f19;
        Canvas canvas4 = canvas;
        nb2 nb2Var2 = this.a;
        ArrayList arrayList4 = nb2Var2.W4;
        int[] iArr2 = nb2Var2.O2;
        Drawable[] drawableArr2 = nb2Var2.M2;
        RectF rectF3 = nb2Var2.i4;
        tb2 tb2Var2 = nb2Var2.Vb;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = currentTimeMillis - this.D;
        if (j4 > 17) {
            j4 = 17;
        }
        this.D = currentTimeMillis;
        if (nb2Var2.W5.c4()) {
            h2 = nb2Var2.h2(eve.Qc);
            h22 = nb2Var2.h2(nb2Var2.M2() ? eve.Yb : eve.dc);
            h23 = nb2Var2.h2(eve.Sc);
        } else {
            h2 = nb2Var2.h2(eve.Pc);
            h22 = nb2Var2.h2(nb2Var2.M2() ? eve.Zd : eve.Yd);
            h23 = nb2Var2.h2(eve.Rc);
        }
        eve.I2.setColor(h2);
        TextPaint textPaint = eve.J2;
        textPaint.linkColor = h23;
        textPaint.setColor(h2);
        eve.G2.setColor(h2);
        eve.N2.setColor(h22);
        eve.z2.setColor(h22);
        eve.C2.setColor(h22);
        canvas4.save();
        int i41 = nb2Var2.W5.L0 ? this.g : 0;
        if (tb2Var2.k3) {
            float f20 = i41;
            f = pm.V1(tb2Var2.j3 ? this.g : 0.0f, f20, tb2Var2.N1);
            float f21 = f - f20;
            canvas4.translate(0.0f, f21);
            f2 = f21;
        } else {
            f = i41;
            f2 = 0.0f;
        }
        float f22 = f2;
        if (tb2Var2.I2) {
            int i42 = nb2Var2.Gb;
            i = h2;
            i2 = h22;
            f3 = 0.0f;
            canvas4.translate(0.0f, pm.Y1(tb2Var2.N1, tb2Var2.J2, i42) + (-i42));
        } else {
            i = h2;
            i2 = h22;
            if (tb2Var2.w2) {
                float f23 = nb2Var2.Gb;
                float f24 = tb2Var2.N1;
                float A = vd4.A(1.0f, f24, tb2Var2.x2, f23 * f24);
                if (nb2Var2.W5.D5()) {
                    A -= nb2Var2.Gb;
                }
                f3 = 0.0f;
                canvas4.translate(0.0f, A);
            } else {
                f3 = 0.0f;
            }
        }
        if (tb2Var2.x0) {
            canvas4.translate(f3, tb2Var2.k0);
        }
        if (!nb2Var2.W5.c4()) {
            if (nb2Var2.g7) {
                M2 = pm.M(91.0f);
            } else if (nb2Var2.q3()) {
                M2 = pm.M(68.0f);
            } else {
                M = pm.M(20.0f);
                compactAvatarColumnWidth = nb2Var2.getCompactAvatarColumnWidth();
            }
            f4 = M2;
            z = tb2Var2.x0;
            if (z) {
                f4 += tb2Var2.h0;
            }
            f5 = f4;
            float f25 = nb2Var2.j7;
            if (z) {
                f25 += tb2Var2.i0 - tb2Var2.h0;
            }
            float f26 = f25;
            int M4 = (int) (f5 - pm.M(9.0f));
            float f27 = f5 + f26;
            int M5 = (int) (f27 - pm.M(22.0f));
            if (f <= pm.M(8.0f)) {
                if (nb2Var2.v8 == null) {
                    nb2Var2.v8 = new wb9(nb2Var2);
                }
                RectF rectF4 = pm.P;
                rectF4.set(0.0f, pm.M(5.0f), f26 - pm.M(33.0f), f - pm.M(3.0f));
                rectF4.offset(f5 + pm.M(1.0f), ((((pm.M(10.0f) + nb2Var2.Gb) + this.q) + nb2Var2.A3) + i41) - f);
                nb2Var2.v8.a(nb2Var2.W5, nb2Var2.Va, nb2Var2.Wa, nb2Var2.Dc, 3);
                int i43 = h23;
                i5 = i41;
                int i44 = i2;
                iArr = iArr2;
                drawableArr = drawableArr2;
                i4 = M5;
                j = j4;
                int i45 = i;
                nb2Var2.v8.d(canvas, rectF4, 5.0f, 5.0f, 5.0f, 1.0f, true, false);
                canvas4 = canvas;
                nb2Var2.v8.f(canvas4, rectF4, 1.0f);
                if (nb2Var2.w3 != null) {
                    int color = eve.U2.getColor();
                    eve.U2.setColor(i45);
                    canvas4.save();
                    canvas4.clipRect(rectF4);
                    ak8 ak8Var2 = this.n;
                    if (ak8Var2 != null && ak8Var2.W) {
                        int M6 = pm.M(10.0f) + ((int) rectF4.left);
                        int M7 = (((int) (rectF4.top + (this.g - pm.M(8.0f)))) - this.f) - pm.M(8.0f);
                        this.n.setBounds(M6, M7, this.e + M6, this.f + M7);
                        this.n.b(nb2Var2.W5.b4());
                        ak8 ak8Var3 = this.n;
                        nb2Var2.h2(nb2Var2.W5.b4() ? eve.yc : eve.Te);
                        tre treVar = ak8Var3.r;
                        if (treVar != null) {
                            treVar.m(i45);
                        }
                        tre treVar2 = ak8Var3.s;
                        if (treVar2 != null) {
                            treVar2.m(i44);
                        }
                        this.n.draw(canvas4);
                    }
                    if (this.c != null) {
                        int color2 = eve.S2.getColor();
                        eve.S2.setColor(nb2Var2.v8.h());
                        canvas4.save();
                        canvas4.translate(rectF4.left + pm.M(10.0f), rectF4.top + pm.M(6.0f));
                        this.c.draw(canvas4);
                        canvas4.restore();
                        eve.S2.setColor(color2);
                        if (this.h != null) {
                            if (this.i != nb2Var2.v8.h()) {
                                this.i = nb2Var2.v8.h();
                                this.h.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.SRC_IN));
                            }
                            nb2Var2.C5 = ((int) rectF4.right) - pm.M(16.33f);
                            nb2Var2.D5 = pm.M(16.33f) + ((int) rectF4.top);
                            canvas4.save();
                            canvas4.scale(0.85f, 0.85f, nb2Var2.C5, nb2Var2.D5);
                            int z3 = op1.z(2, nb2Var2.C5, this.h);
                            int y = op1.y(2, nb2Var2.D5, this.h);
                            Drawable drawable = this.h;
                            drawable.setBounds(z3, y, drawable.getIntrinsicWidth() + z3, this.h.getIntrinsicHeight() + y);
                            this.h.draw(canvas4);
                            canvas4.restore();
                        }
                    }
                    eve.V2.setColor(eve.U2.getColor());
                    eve.V2.linkColor = i43;
                    float M8 = rectF4.left + pm.M(10.0f);
                    nb2Var2.A5 = M8;
                    float M9 = rectF4.top + pm.M(25.0f);
                    nb2Var2.B5 = M9;
                    l57 l57Var = nb2Var2.w3;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    tb2Var = tb2Var2;
                    i = i45;
                    f6 = 1.0f;
                    arrayList = arrayList4;
                    nb2Var2.h1(M8, M9, canvas, l57Var.f, l57Var.e, true, 1.0f, true, false, false, true);
                    float M10 = rectF4.left + pm.M(10.0f);
                    float M11 = rectF4.top + pm.M(25.0f);
                    l57 l57Var2 = nb2Var2.w3;
                    nb2Var2.I0(M10, M11, canvas, l57Var2.f, nb2Var2.qb, true, 1.0f, l57Var2.e, true);
                    nb2Var = nb2Var2;
                    canvas4 = canvas;
                    canvas4.restore();
                    eve.U2.setColor(color);
                } else {
                    f6 = 1.0f;
                    i6 = i44;
                    i3 = M4;
                    rectF = rectF3;
                    tb2Var = tb2Var2;
                    i = i45;
                    arrayList = arrayList4;
                    nb2Var = nb2Var2;
                }
            } else {
                i3 = M4;
                i4 = M5;
                j = j4;
                i5 = i41;
                nb2Var = nb2Var2;
                drawableArr = drawableArr2;
                rectF = rectF3;
                i6 = i2;
                f6 = 1.0f;
                tb2Var = tb2Var2;
                arrayList = arrayList4;
                iArr = iArr2;
            }
            if (nb2Var.r2 == null) {
                canvas4.save();
                canvas4.translate(f5 + nb2Var.getExtraTextX(), pm.M(15.0f) + nb2Var.Gb + this.q + nb2Var.A3 + i5);
                int alpha = eve.I2.getAlpha();
                if (tb2Var.n3 != null) {
                    eve.I2.setAlpha((int) (tb2Var.N1 * alpha));
                }
                nb2Var.r2.draw(canvas4);
                StaticLayout staticLayout2 = nb2Var.r2;
                pn.drawAnimatedEmojis(canvas4, staticLayout2, nb2Var.pb, 0.0f, null, 0.0f, 0.0f, 0.0f, tb2Var.n3 != null ? tb2Var.N1 : f6, nb2Var.R1(1, staticLayout2.getPaint().getColor()));
                if (tb2Var.n3 != null) {
                    eve.I2.setAlpha(alpha);
                }
                int height = nb2Var.r2.getHeight();
                if (tb2Var.n3 != null) {
                    eve.I2.setAlpha((int) ((f6 - tb2Var.N1) * alpha));
                    tb2Var.n3.draw(canvas4);
                    eve.I2.setAlpha(alpha);
                    StaticLayout staticLayout3 = tb2Var.n3;
                    pn.drawAnimatedEmojis(canvas4, staticLayout3, tb2Var.o3, 0.0f, null, 0.0f, 0.0f, 0.0f, f6 - tb2Var.N1, nb2Var.R1(1, staticLayout3.getPaint().getColor()));
                    i7 = pm.Y1(tb2Var.N1, tb2Var.n3.getHeight(), height);
                } else {
                    i7 = height;
                }
                canvas4.restore();
            } else {
                i7 = 0;
            }
            ak8Var = this.m;
            if (ak8Var == null && ak8Var.W) {
                int M12 = (pm.M(nb2Var.Gb > 0 ? 11.0f : 5.0f) + nb2Var.Gb) - ((int) f22);
                f7 = f5;
                int M13 = pm.M(2.0f) + (((int) f7) - pm.M(9.0f));
                this.m.setBounds(M13, M12, this.o + M13, this.p + M12);
                this.m.b(nb2Var.W5.b4());
                ak8 ak8Var4 = this.m;
                nb2Var.h2(nb2Var.W5.b4() ? eve.yc : eve.Te);
                tre treVar3 = ak8Var4.r;
                i9 = i;
                if (treVar3 != null) {
                    treVar3.m(i9);
                }
                tre treVar4 = ak8Var4.s;
                i8 = i6;
                if (treVar4 != null) {
                    treVar4.m(i8);
                }
                this.m.draw(canvas4);
            } else {
                i8 = i6;
                i9 = i;
                f7 = f5;
            }
            int M14 = pm.M(20.0f) + i7 + nb2Var.Gb + this.q + nb2Var.A3 + i5;
            if (nb2Var.k3 == null) {
                canvas4.save();
                canvas4.translate(nb2Var.m3 + f7 + nb2Var.getExtraTextX(), M14);
                nb2Var.k3.draw(canvas4);
                canvas4.restore();
                fec s1 = n57.s1(nb2Var.W5.k);
                if (s1 instanceof bfc) {
                    bfc bfcVar = (bfc) s1;
                    if (!bfcVar.poll.quiz || (!(nb2Var.c5 || nb2Var.d5 || nb2Var.e5 || (this.x && (!this.v || this.w))) || TextUtils.isEmpty(bfcVar.results.solution))) {
                        f8 = 2.0f;
                        f9 = 0.3f;
                        i10 = 2;
                        nb2Var.u5 = -1;
                    } else {
                        Drawable i210 = nb2Var.i2(nb2Var.W5.c4() ? "drawable_chat_pollHintDrawableOut" : "drawable_chat_pollHintDrawableIn");
                        if (nb2Var.f5) {
                            i210.setAlpha((int) (this.r * 255.0f));
                        } else {
                            i210.setAlpha(jq7.d4);
                        }
                        nb2Var.u5 = (int) (((f27 - pm.M(23.0f)) - i210.getIntrinsicWidth()) - pm.M(8.0f));
                        nb2Var.v5 = M14 - pm.M(6.0f);
                        int w = op1.w(2, nb2Var.u5, i210);
                        f9 = 0.3f;
                        int j5 = op1.j(2, nb2Var.v5, i210);
                        i10 = 2;
                        if (nb2Var.x5) {
                            float f28 = nb2Var.y5;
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
                        f19 = nb2Var.y5;
                        int intrinsicWidth2 = ((int) (i210.getIntrinsicWidth() * f19)) / 2;
                        int intrinsicHeight2 = ((int) (i210.getIntrinsicHeight() * f19)) / 2;
                        i210.setBounds(w - intrinsicWidth2, j5 - intrinsicHeight2, w + intrinsicWidth2, j5 + intrinsicHeight2);
                        i210.draw(canvas4);
                    }
                } else {
                    f8 = 2.0f;
                    f9 = 0.3f;
                    i10 = 2;
                    nb2Var.u5 = -1;
                }
                if (this.I == null || nb2Var.p6) {
                    r12 = 0;
                } else {
                    r12 = 0;
                    int ceil = (int) Math.ceil(nb2Var.k3.getLineLeft(0));
                    int i46 = nb2Var.m3;
                    if (i46 == 0 && ceil == 0) {
                        f18 = ((int) Math.ceil(nb2Var.k3.getLineWidth(0))) + f7 + pm.M(7.0f) + nb2Var.getExtraTextX();
                    } else {
                        if (i46 != 0) {
                            M3 = (i46 + f7) - pm.M(23.0f);
                            extraTextX = nb2Var.getExtraTextX();
                        } else {
                            M3 = (ceil + f7) - pm.M(23.0f);
                            extraTextX = nb2Var.getExtraTextX();
                        }
                        f18 = M3 - extraTextX;
                    }
                    if (nb2Var.i5 && this.C) {
                        ee0 ee0Var = this.I;
                        boolean z4 = nb2Var.h5;
                        float f29 = this.r;
                        if (z4) {
                            f29 = (f6 - f29) / f9;
                        }
                        ee0Var.setAlpha((int) (s3i.a(f29, 0.0f, f6) * 255.0f));
                    } else {
                        this.I.setAlpha(jq7.d4);
                    }
                    this.I.setBounds((int) f18, M14 - pm.M(1.0f), (int) (this.I.c.d.f.a + f18), pm.M(16.0f) + (M14 - pm.M(1.0f)));
                    ee0 ee0Var2 = this.I;
                    Paint paint = nb2Var.T6.c;
                    ee0Var2.c(canvas4);
                }
            } else {
                f8 = 2.0f;
                r12 = 0;
                f9 = 0.3f;
                i10 = 2;
            }
            if (((!nb2Var.d5 || nb2Var.c5 || nb2Var.e5) && !nb2Var.f5) || (aocVar2 = nb2Var.p5) == null || !aocVar2.quiz || aocVar2.close_period == 0 || !nb2Var.p6) {
                i11 = i9;
                i12 = i8;
                f10 = 13.0f;
                i13 = -1;
                j2 = j;
            } else {
                i12 = i8;
                long max2 = Math.max(0L, (nb2Var.p5.close_date * 1000) - ConnectionsManager.getInstance(nb2Var.g6).getCurrentTimeMillis());
                i11 = i9;
                if (this.z != null) {
                    f17 = 1000.0f;
                } else {
                    f17 = 1000.0f;
                }
                this.z = pm.i0((int) Math.ceil(max2 / f17), r12);
                this.A = (int) Math.ceil(eve.N2.measureText(r6));
                this.y = max2;
                if (max2 <= 0 && !nb2Var.d5) {
                    if (nb2Var.W5.w0 + 1000 < SystemClock.elapsedRealtime()) {
                        nb2Var.W5.w0 = 0L;
                    }
                    nb2Var.Eb.T2();
                }
                int M15 = (nb2Var.T6.getBounds().right - this.A) - pm.M(nb2Var.W5.c4() ? 40.0f : 34.0f);
                if (max2 <= 5000) {
                    eve.N2.setColor(nb2Var.h2(nb2Var.W5.c4() ? eve.ba : eve.aa));
                }
                if (this.B) {
                    eve.N2.setAlpha((int) ((1.0f - this.r) * 255.0f));
                }
                float f30 = f17;
                canvas4.drawText(this.z, M15, pm.M(11.0f) + M14, eve.N2);
                eve.X1.setColor(eve.N2.getColor());
                int u = s98.u(13.0f, this.A, M15);
                int M16 = pm.M(5.1f);
                int M17 = pm.M(6.0f) + M14;
                if (max2 <= 60000) {
                    f10 = 13.0f;
                    RectF rectF5 = rectF;
                    rectF5.set(u - M16, M17 - M16, u + M16, M16 + M17);
                    float min = (max2 / (Math.min(60, nb2Var.p5.close_period) * f30)) * (-360.0f);
                    i13 = -1;
                    canvas4.drawArc(rectF5, -90.0f, min, false, eve.X1);
                    nb2Var.s5.a(min, nb2Var.f5 ? 1.0f - this.r : 1.0f, canvas, eve.X1, rectF5);
                    canvas4 = canvas;
                    rectF = rectF5;
                } else {
                    f10 = 13.0f;
                    i13 = -1;
                    canvas4.drawCircle(u, M17, M16, eve.X1);
                }
                if (max2 > 60000 || this.H != 0.0f) {
                    eve.X1.setAlpha((int) (this.H * 255.0f));
                    float f31 = u;
                    canvas4.drawLine(f31 - (pm.M(2.1f) * this.H), M17 - pm.M(7.5f), (pm.M(2.1f) * this.H) + f31, M17 - pm.M(7.5f), eve.X1);
                    float f32 = M17;
                    canvas4 = canvas;
                    canvas4.drawLine(f31, f32 - (pm.M(3.0f) * this.H), f31, f32, eve.X1);
                    if (max2 <= 60000) {
                        j2 = j;
                        float f33 = this.H - (j2 / 180.0f);
                        this.H = f33;
                        if (f33 < 0.0f) {
                            this.H = 0.0f;
                        }
                        nb2Var.invalidate();
                    }
                }
                j2 = j;
                nb2Var.invalidate();
            }
            if (drawableArr[r12] != null && ((i40 = iArr[r12]) == 1 || i40 == 3)) {
                if (i40 == 3) {
                    canvas4.save();
                    float f34 = nb2Var.y5;
                    canvas4.scale(f34, f34, drawableArr[r12].getBounds().centerX(), drawableArr[r12].getBounds().centerY());
                }
                drawableArr[r12].draw(canvas4);
                if (iArr[r12] == 3) {
                    canvas4.restore();
                }
            }
            Q4 = nb2Var.W5.Q4();
            aoc aocVar3 = nb2Var.p5;
            boolean z5 = (aocVar3 == null && aocVar3.multiple_choice) ? true : r12;
            boolean z6 = (Q4 || !nb2Var.W5.q()) ? r12 : true;
            boolean z7 = (nb2Var.c5 || this.w || !this.v) ? r12 : true;
            if (this.C || z7) {
                f11 = 255.0f;
            } else {
                boolean z8 = nb2Var.h5;
                float f35 = this.r;
                if (z8) {
                    f35 = 1.0f - f35;
                }
                f11 = Math.min(f35 / f9, 1.0f) * 255.0f;
            }
            i14 = (int) f11;
            max = Math.max(nb2Var.Y4, (int) r12);
            while (true) {
                i15 = nb2Var.Z4;
                if (i15 == i13) {
                    i15 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                if (max <= Math.min(i15, arrayList.size() - 1)) {
                    break;
                }
                ArrayList arrayList5 = arrayList;
                lb2 lb2Var = (lb2) arrayList5.get(max);
                lb2Var.a = (int) f7;
                int i47 = lb2Var.b;
                int i48 = lb2Var.c;
                if (lb2Var.A != null) {
                    i47 = pm.Y1(tb2Var.N1, lb2Var.C, i47);
                    i48 = pm.Y1(tb2Var.N1, lb2Var.D, i48);
                }
                int i49 = i48;
                t1d t1dVar = lb2Var.t;
                if ((t1dVar == null || t1dVar.id != nb2Var.i6) && (((bArr = nb2Var.k6) == null || Arrays.equals(lb2Var.s.option, bArr)) && ((bocVar = lb2Var.s) == null || (bArr2 = bocVar.option) == null || !Arrays.equals(bArr2, nb2Var.j6)))) {
                    canvas4.save();
                    int i50 = i12;
                    int q1 = eve.q1(0.12f, i50);
                    if (lb2Var.v != q1) {
                        km9 km9Var = lb2Var.w;
                        lb2Var.v = q1;
                        i22 = i14;
                        eve.G1(km9Var, q1, false);
                    } else {
                        i22 = i14;
                    }
                    long j6 = j2;
                    lb2Var.w.setBounds((int) (f7 - pm.M(8.0f)), (nb2Var.Gb + i47) - pm.M(f10), (int) (f27 - pm.M(23.0f)), pm.M(f10) + nb2Var.Gb + i47 + i49);
                    lb2Var.w.draw(canvas4);
                    canvas4.restore();
                    yj8 yj8Var2 = lb2Var.x;
                    if (yj8Var2 != null) {
                        i23 = i3;
                        i25 = i4;
                        yj8Var2.setBounds(i23, (nb2Var.Gb + i47) - pm.M(f10), i25, pm.M(f10) + nb2Var.Gb + i47 + i49);
                        i24 = i11;
                        lb2Var.x.k(i24);
                        yj8 yj8Var3 = lb2Var.x;
                        Paint paint2 = nb2Var.T6.c;
                        yj8Var3.c(canvas4);
                    } else {
                        i23 = i3;
                        i24 = i11;
                        i25 = i4;
                    }
                    canvas4.save();
                    lb2Var.m = pm.M(z6 ? 48.0f : 35.0f) + f7;
                    lb2Var.n = nb2Var.Gb + i47;
                    canvas4.translate(pm.M(z6 ? 48.0f : 35.0f) + f7, i47 + nb2Var.Gb);
                    if (tb2Var.x0) {
                        canvas4.translate(0.0f, tb2Var.k0);
                    }
                    int alpha2 = eve.J2.getAlpha();
                    if (lb2Var.A != null) {
                        i26 = alpha2;
                        eve.J2.setAlpha((int) (alpha2 * tb2Var.N1));
                    } else {
                        i26 = alpha2;
                    }
                    canvas4.save();
                    if (Q4 && z6 && lb2Var.q != null && (checkBoxBase2 = nb2Var.n7[max]) != null) {
                        float progress = checkBoxBase2.getProgress();
                        canvas4.translate(0.0f, (-pm.M(7.66f)) * progress);
                        lb2Var.n = ((-pm.M(7.66f)) * progress) + lb2Var.n;
                    }
                    if (max == nb2Var.B0 && nb2Var.A4.i(canvas4, 4)) {
                        nb2Var.invalidate();
                    }
                    if (lb2Var.o && (yj8Var = lb2Var.x) != null) {
                        canvas4.translate(-yj8Var.d(pm.M(7.0f)), 0.0f);
                    }
                    lb2Var.p.draw(canvas4);
                    StaticLayout staticLayout4 = lb2Var.p;
                    ln lnVar = lb2Var.r;
                    if (lb2Var.A != null) {
                        int i51 = i24;
                        f14 = tb2Var.N1;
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
                    pn.drawAnimatedEmojis(canvas, staticLayout4, lnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, f14, nb2Var.R1(1, staticLayout4.getPaint().getColor()));
                    if (lb2Var.A != null) {
                        eve.J2.setAlpha((int) ((1.0f - tb2Var.N1) * i52));
                        lb2Var.A.draw(canvas);
                        StaticLayout staticLayout5 = lb2Var.A;
                        pn.drawAnimatedEmojis(canvas, staticLayout5, lb2Var.B, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f - tb2Var.N1, nb2Var.R1(1, staticLayout5.getPaint().getColor()));
                        eve.J2.setAlpha(i52);
                    }
                    canvas.restore();
                    if (Q4 && z6 && lb2Var.q != null && (checkBoxBase = nb2Var.n7[i28]) != null) {
                        float progress2 = checkBoxBase.getProgress();
                        if (progress2 > 0.0f) {
                            tre treVar5 = lb2Var.q;
                            treVar5.p = f26 - pm.M(8.0f);
                            treVar5.c(0.0f, (lb2Var.q.h() / f8) + (lb2Var.p.getHeight() - pm.M(6.0f)), progress2, i50, canvas);
                            i33 = i50;
                            canvas2 = canvas;
                            eve.J2.setAlpha(i52);
                            if (!Q4 || ((!nb2Var.c5 || (!this.w && this.v)) && !nb2Var.d5 && !nb2Var.e5 && ((!this.x || (this.v && !this.w)) && (!this.C || z7)))) {
                                rectF2 = rectF;
                                i34 = 2;
                            } else {
                                aoc aocVar4 = nb2Var.p5;
                                if (aocVar4 == null || !aocVar4.quiz) {
                                    eve.Q1.setColor(nb2Var.h2(nb2Var.W5.c4() ? eve.kc : eve.ie));
                                } else {
                                    boolean z9 = lb2Var.l;
                                    n57 n57Var = nb2Var.W5;
                                    int i53 = z9 ? n57Var.c4() ? eve.Z9 : eve.Y9 : n57Var.c4() ? eve.ba : eve.aa;
                                    if (!nb2Var.T6.l() || eve.e1(i53)) {
                                        eve.Q1.setColor(nb2Var.h2(i53));
                                    } else {
                                        eve.Q1.setColor(nb2Var.h2(nb2Var.W5.c4() ? eve.kc : eve.ie));
                                    }
                                }
                                if (this.C && !z7) {
                                    float f36 = i32;
                                    eve.G2.setAlpha((int) ((eve.G2.getAlpha() / 255.0f) * f36));
                                    eve.Q1.setAlpha((int) (f36 * (eve.Q1.getAlpha() / 255.0f)));
                                }
                                boolean z10 = lb2Var.i || lb2Var.k || ((aocVar = nb2Var.p5) != null && aocVar.quiz && lb2Var.l && (nb2Var.c5 || nb2Var.d5 || nb2Var.e5 || (this.x && (!this.v || this.w))));
                                int i54 = lb2Var.f;
                                String format = String.format("%d%%", Integer.valueOf(s3i.b((int) Math.ceil(((lb2Var.d - i54) * this.r) + i54), 0, 100)));
                                float ceil2 = (-pm.M(6.5f)) - ((int) Math.ceil(eve.G2.measureText(format)));
                                float M18 = pm.M(14.0f);
                                if (!z10 || (staticLayout = lb2Var.p) == null) {
                                    i38 = 2;
                                } else {
                                    i38 = 2;
                                    if (staticLayout.getLineCount() < 2) {
                                        f16 = nb2Var.a5;
                                        canvas2.drawText(format, ceil2, M18 + f16, eve.G2);
                                        int M19 = nb2Var.j7 - pm.M(76.0f);
                                        float f37 = lb2Var.h;
                                        float f38 = ((lb2Var.g - f37) * this.r) + f37;
                                        if (z7) {
                                            int color3 = eve.Q1.getColor();
                                            int alpha3 = Color.alpha(color3);
                                            float M20 = M19 - (this.u ? pm.M(37.33f) : 0);
                                            i39 = i29;
                                            eve.Q1.setColor(im2.p(i39, (alpha3 << 4) / jq7.d4));
                                            float f39 = f38 * M20;
                                            i34 = i38;
                                            rectF2 = rectF;
                                            rectF2.set(Math.max(f39 - pm.M(f8), 0.0f), pm.M(6.0f) + i49, M20, pm.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, pm.M(f8), pm.M(f8), eve.Q1);
                                            eve.Q1.setColor(color3);
                                            rectF2.set(0.0f, pm.M(6.0f) + i49, f39, pm.M(11.0f) + i49);
                                            canvas2.drawRoundRect(rectF2, pm.M(f8), pm.M(f8), eve.Q1);
                                        } else {
                                            i34 = i38;
                                            rectF2 = rectF;
                                            i39 = i29;
                                        }
                                        if (z10) {
                                            i29 = i39;
                                        } else {
                                            float M21 = rectF2.left - pm.M(15.5f);
                                            float centerY = rectF2.centerY() + nb2Var.a5;
                                            float M22 = pm.M(7.0f);
                                            float M23 = pm.M(z5 ? 4.5f : 7.0f);
                                            float f40 = M21 - M22;
                                            float f41 = centerY - M22;
                                            float f42 = M21 + M22;
                                            float f43 = centerY + M22;
                                            canvas2.saveLayerAlpha(f40, f41, f42, f43, i32);
                                            aoc aocVar5 = nb2Var.p5;
                                            Drawable drawable2 = (aocVar5 == null || !aocVar5.quiz || lb2Var.l) ? eve.E4[nb2Var.W5.c4() ? 1 : 0] : eve.F4[nb2Var.W5.c4() ? 1 : 0];
                                            ah0.r(drawable2, M21 - (drawable2.getIntrinsicWidth() / 2), centerY - (drawable2.getIntrinsicHeight() / 2));
                                            drawable2.draw(canvas2);
                                            if (nb2Var.te == null) {
                                                Paint paint3 = new Paint(1);
                                                nb2Var.te = paint3;
                                                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                                            }
                                            nb2Var.te.setColor(eve.Q1.getColor());
                                            i29 = i39;
                                            i32 = i32;
                                            canvas2.drawRoundRect(f40, f41, f42, f43, M23, M23, nb2Var.te);
                                            canvas.restore();
                                        }
                                    }
                                }
                                f16 = 0.0f;
                                canvas2.drawText(format, ceil2, M18 + f16, eve.G2);
                                int M192 = nb2Var.j7 - pm.M(76.0f);
                                float f372 = lb2Var.h;
                                float f382 = ((lb2Var.g - f372) * this.r) + f372;
                                if (z7) {
                                }
                                if (z10) {
                                }
                            }
                            if (!Q4 || (!(nb2Var.c5 || nb2Var.d5 || nb2Var.e5 || (this.x && (!this.v || this.w))) || z7 || this.C)) {
                                if (nb2Var.M2()) {
                                    eve.Y1.setColor(nb2Var.h2(nb2Var.W5.c4() ? eve.lc : eve.je));
                                } else {
                                    eve.Y1.setColor(nb2Var.h2(nb2Var.W5.c4() ? eve.mc : eve.ke));
                                }
                                if (this.C && !z7) {
                                    eve.Y1.setAlpha((int) ((255 - i32) * (eve.Y1.getAlpha() / 255.0f)));
                                }
                                canvas4 = canvas;
                                canvas4.drawLine(-pm.M(f8), pm.M(f10) + i49, f26 - pm.M(z6 ? 71.0f : 58.0f), pm.M(f10) + i49, eve.Y1);
                                if (Q4) {
                                    if (nb2Var.f5) {
                                        i35 = i28;
                                        if (i35 != nb2Var.j5 || z7) {
                                            rectF = rectF2;
                                            if (this.x || (this.v && !this.w)) {
                                                if (nb2Var.W5.c4()) {
                                                    eve.V1.setColor(nb2Var.h2(nb2Var.M2() ? eve.Fb : eve.Eb));
                                                } else {
                                                    eve.V1.setColor(nb2Var.h2(nb2Var.M2() ? eve.md : eve.ld));
                                                }
                                                if (this.C && !z7) {
                                                    eve.V1.setAlpha((int) ((255 - i32) * (eve.V1.getAlpha() / 255.0f)));
                                                }
                                                float f44 = -pm.M(z6 ? 35.0f : 22.0f);
                                                float M24 = pm.M(9.0f);
                                                float M25 = pm.M(z5 ? 8.0f : 8.5f);
                                                if (z5) {
                                                    i28 = i35;
                                                    canvas.drawRoundRect(f44 - M25, M24 - M25, f44 + M25, M25 + M24, pm.M(4.0f), pm.M(4.0f), eve.V1);
                                                    canvas3 = canvas;
                                                } else {
                                                    i28 = i35;
                                                    canvas3 = canvas;
                                                    canvas3.drawCircle(f44, M24, M25, eve.V1);
                                                    if (!z7) {
                                                    }
                                                }
                                                int M26 = pm.M(z5 ? 8.0f : 8.5f);
                                                i36 = eve.e7;
                                                if (nb2Var.W5.c4() && nb2Var.h2(i36) == -1) {
                                                    i36 = eve.lb;
                                                }
                                                nb2Var.n7[i28].h(-1, nb2Var.W5.c4() ? eve.kc : eve.ie, i36);
                                                i37 = M26 / 2;
                                                nb2Var.n7[i28].e((-pm.M(z6 ? 35.0f : 22.0f)) - i37, pm.M(9.0f) - i37, M26, M26);
                                                nb2Var.n7[i28].i(z5 ? pm.M(5.0f) : 0.0f);
                                                nb2Var.n7[i28].l(z5 ? 19.0f : 20.0f);
                                                nb2Var.n7[i28].a(canvas3);
                                                if (lb2Var.t != null && lb2Var.z != null) {
                                                    if (this.J == null) {
                                                        Paint paint4 = new Paint(1);
                                                        this.J = paint4;
                                                        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                    }
                                                    float progress3 = nb2Var.n7[i28].getProgress();
                                                    float V1 = pm.V1(0.5f, 1.0f, progress3);
                                                    lb2Var.z.g0(pm.M(8.0f) + ((-pm.M(!z6 ? 35.0f : 22.0f)) - i37), pm.M(9.0f) - (pm.M(20.0f) / 2), pm.M(20.0f), pm.M(20.0f));
                                                    ImageReceiver imageReceiver = lb2Var.z;
                                                    canvas4 = canvas;
                                                    canvas4.saveLayerAlpha(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), lb2Var.z.w(), jq7.d4, 31);
                                                    canvas4.save();
                                                    ImageReceiver imageReceiver2 = lb2Var.z;
                                                    canvas4.scale(V1, V1, imageReceiver2.O0, imageReceiver2.r());
                                                    lb2Var.z.setAlpha(progress3);
                                                    lb2Var.z.g(canvas4);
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
                                            eve.V1.setColor(nb2Var.h2(nb2Var.W5.c4() ? eve.kc : eve.ie));
                                            if (this.C && !z7) {
                                                eve.V1.setAlpha((int) ((255 - i32) * (eve.V1.getAlpha() / 255.0f)));
                                            }
                                            rectF2.set((-pm.M(z6 ? 35.0f : 22.0f)) - pm.M(8.5f), pm.M(9.0f) - pm.M(8.5f), pm.M(8.5f) + (-pm.M(23.0f)), pm.M(8.5f) + pm.M(9.0f));
                                            RectF rectF6 = rectF2;
                                            canvas4.drawArc(rectF6, this.E, nb2Var.k5, false, eve.V1);
                                            rectF = rectF6;
                                            canvas4 = canvas;
                                            i28 = i35;
                                            canvas4.restore();
                                        }
                                    }
                                } else if (!z6) {
                                    if (lb2Var.i) {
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
                                        this.K.setColor(nb2Var.h2(nb2Var.W5.c4() ? eve.kc : eve.ie));
                                        canvas4.save();
                                        canvas4.translate(-pm.M(z6 ? 35.0f : 22.0f), pm.M(9.0f));
                                        canvas4.drawPath(this.L, this.K);
                                        canvas4.restore();
                                    } else {
                                        eve.Y1.setColor(nb2Var.h2(nb2Var.W5.c4() ? eve.kc : eve.ie));
                                        canvas4.drawCircle(-pm.M(z6 ? 35.0f : 22.0f), pm.M(9.0f), pm.M(2.5f), eve.Y1);
                                    }
                                }
                                rectF = rectF2;
                                i35 = i28;
                                if (this.x) {
                                }
                                if (nb2Var.W5.c4()) {
                                }
                                if (this.C) {
                                    eve.V1.setAlpha((int) ((255 - i32) * (eve.V1.getAlpha() / 255.0f)));
                                }
                                float f442 = -pm.M(z6 ? 35.0f : 22.0f);
                                float M242 = pm.M(9.0f);
                                float M252 = pm.M(z5 ? 8.0f : 8.5f);
                                if (z5) {
                                }
                                int M262 = pm.M(z5 ? 8.0f : 8.5f);
                                i36 = eve.e7;
                                if (nb2Var.W5.c4()) {
                                    i36 = eve.lb;
                                }
                                nb2Var.n7[i28].h(-1, nb2Var.W5.c4() ? eve.kc : eve.ie, i36);
                                i37 = M262 / 2;
                                nb2Var.n7[i28].e((-pm.M(z6 ? 35.0f : 22.0f)) - i37, pm.M(9.0f) - i37, M262, M262);
                                nb2Var.n7[i28].i(z5 ? pm.M(5.0f) : 0.0f);
                                nb2Var.n7[i28].l(z5 ? 19.0f : 20.0f);
                                nb2Var.n7[i28].a(canvas3);
                                if (lb2Var.t != null) {
                                    if (this.J == null) {
                                    }
                                    float progress32 = nb2Var.n7[i28].getProgress();
                                    float V12 = pm.V1(0.5f, 1.0f, progress32);
                                    lb2Var.z.g0(pm.M(8.0f) + ((-pm.M(!z6 ? 35.0f : 22.0f)) - i37), pm.M(9.0f) - (pm.M(20.0f) / 2), pm.M(20.0f), pm.M(20.0f));
                                    ImageReceiver imageReceiver3 = lb2Var.z;
                                    canvas4 = canvas;
                                    canvas4.saveLayerAlpha(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), lb2Var.z.w(), jq7.d4, 31);
                                    canvas4.save();
                                    ImageReceiver imageReceiver22 = lb2Var.z;
                                    canvas4.scale(V12, V12, imageReceiver22.O0, imageReceiver22.r());
                                    lb2Var.z.setAlpha(progress32);
                                    lb2Var.z.g(canvas4);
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
                    eve.J2.setAlpha(i52);
                    if (Q4) {
                    }
                    rectF2 = rectF;
                    i34 = 2;
                    if (Q4) {
                    }
                    if (nb2Var.M2()) {
                    }
                    if (this.C) {
                        eve.Y1.setAlpha((int) ((255 - i32) * (eve.Y1.getAlpha() / 255.0f)));
                    }
                    canvas4 = canvas;
                    canvas4.drawLine(-pm.M(f8), pm.M(f10) + i49, f26 - pm.M(z6 ? 71.0f : 58.0f), pm.M(f10) + i49, eve.Y1);
                    if (Q4) {
                    }
                    rectF = rectF2;
                    i35 = i28;
                    if (this.x) {
                    }
                    if (nb2Var.W5.c4()) {
                    }
                    if (this.C) {
                    }
                    float f4422 = -pm.M(z6 ? 35.0f : 22.0f);
                    float M2422 = pm.M(9.0f);
                    float M2522 = pm.M(z5 ? 8.0f : 8.5f);
                    if (z5) {
                    }
                    int M2622 = pm.M(z5 ? 8.0f : 8.5f);
                    i36 = eve.e7;
                    if (nb2Var.W5.c4()) {
                    }
                    nb2Var.n7[i28].h(-1, nb2Var.W5.c4() ? eve.kc : eve.ie, i36);
                    i37 = M2622 / 2;
                    nb2Var.n7[i28].e((-pm.M(z6 ? 35.0f : 22.0f)) - i37, pm.M(9.0f) - i37, M2622, M2622);
                    nb2Var.n7[i28].i(z5 ? pm.M(5.0f) : 0.0f);
                    nb2Var.n7[i28].l(z5 ? 19.0f : 20.0f);
                    nb2Var.n7[i28].a(canvas3);
                    if (lb2Var.t != null) {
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
                lb2 lb2Var2 = (lb2) b50.g(1, arrayList2);
                int i57 = lb2Var2.b;
                int i58 = lb2Var2.c;
                if (lb2Var2.A != null) {
                    i57 = pm.Y1(tb2Var.N1, lb2Var2.C, i57);
                    i58 = pm.Y1(tb2Var.N1, lb2Var2.D, i58);
                }
                i18 = nb2Var.Gb + i57 + i58;
            } else {
                i18 = 0;
            }
            if (this.s) {
                i19 = 0;
            } else {
                i19 = tb2Var.X2 ? pm.Y1(tb2Var.N1, tb2Var.Z2, nb2Var.T1) : nb2Var.T1;
            }
            if (this.s || this.l == null) {
                i20 = i17;
                i21 = i16;
            } else {
                int M27 = pm.M(f10) + i18;
                int M28 = pm.M(44.33f);
                mj8 mj8Var = this.l;
                aoc aocVar6 = nb2Var.p5;
                mj8Var.e(((aocVar6 == null || aocVar6.public_voters || aocVar6.multiple_choice) ? eve.C2 : eve.z2).getColor());
                i20 = i17;
                i21 = i16;
                this.l.setBounds(i20, M27, i21, M28 + M27);
                this.l.draw(canvas4);
                if (nb2Var.Eb != null) {
                    canvas4.save();
                    canvas4.translate(i20, M27);
                    nb2Var.Eb.M1(nb2Var);
                    canvas4.restore();
                }
                if ((!nb2Var.c5 && !nb2Var.d5 && !nb2Var.e5) || z7 || this.C) {
                    int color4 = eve.Y1.getColor();
                    if (nb2Var.M2()) {
                        eve.Y1.setColor(nb2Var.h2(nb2Var.W5.c4() ? eve.mc : eve.ke));
                    } else {
                        eve.Y1.setColor(nb2Var.h2(nb2Var.W5.c4() ? eve.lc : eve.je));
                    }
                    if (this.C && !z7) {
                        eve.Y1.setAlpha((int) ((255 - i55) * (eve.Y1.getAlpha() / 255.0f)));
                    }
                    float f46 = M27 + i19;
                    canvas4.drawLine((f45 + pm.M(35.0f)) - pm.M(f8), f46, ((f45 + pm.M(35.0f)) + f26) - pm.M(58.0f), f46, eve.Y1);
                    eve.Y1.setColor(color4);
                }
            }
            if (this.s) {
                i18 += i19;
            }
            kk8 kk8Var2 = this.k;
            float b = kk8Var2 == null ? kk8Var2.b() : 0.0f;
            float f47 = (Q4 && (woVar = nb2Var.F3) != null && woVar.isVisible()) ? 1.0f : 0.0f;
            z2 = nb2Var.x2;
            float f48 = !z2 ? 1.0f : 0.0f;
            if (z2) {
                f12 = b;
                if (nb2Var.E3 != null) {
                    float M29 = ((1.0f - f47) * pm.M(6.0f)) + pm.M(25.0f) + i18;
                    canvas4.save();
                    if (tb2Var.x0) {
                        canvas4.translate(((nb2Var.getBackgroundDrawableRight() + tb2Var.i0) + (nb2Var.getBackgroundDrawableLeft() + tb2Var.h0)) / f8, M29);
                    } else {
                        canvas4.translate((nb2Var.getBackgroundDrawableRight() + nb2Var.getBackgroundDrawableLeft()) / f8, M29);
                    }
                    nb2Var.E3.setBounds(-1, -1, 1, 1);
                    wo woVar2 = nb2Var.E3;
                    aoc aocVar7 = nb2Var.p5;
                    woVar2.u(((aocVar7 == null || aocVar7.public_voters || aocVar7.multiple_choice) ? eve.C2 : eve.z2).getColor());
                    nb2Var.E3.draw(canvas4);
                    canvas4.restore();
                }
            } else {
                int M30 = pm.M((nb2Var.W5.c4() || nb2Var.I6 || nb2Var.M) ? f8 : 8.0f) + nb2Var.getCurrentBackgroundLeft();
                int M31 = pm.M(f10) + i18;
                if (nb2Var.W5.c4()) {
                    eve.G2.setColor(nb2Var.h2(eve.Ib));
                } else {
                    eve.G2.setColor(nb2Var.h2(eve.vd));
                }
                f12 = b;
                nb2Var.P2.set(M30, M31, nb2Var.G2 + M30, pm.M(44.0f) + M31);
                Drawable drawable3 = drawableArr[0];
                if (drawable3 != null && iArr[0] == i56) {
                    drawable3.setBounds(M30 - pm.M(this.b ? 6.0f : 0.0f), M31, nb2Var.G2 + M30, pm.M(44.0f) + M31);
                    drawableArr[0].draw(canvas4);
                }
                if (nb2Var.W5.g4() && (kk8Var = this.k) != null) {
                    kk8Var.c(nb2Var.h2(nb2Var.W5.c4() ? eve.Ib : eve.vd));
                    this.k.setBounds(i20, M31, i21, pm.M(44.0f) + M31);
                    this.k.d((-pm.M(7.0f)) * f47);
                    this.k.draw(canvas4);
                } else if (nb2Var.u2 != null) {
                    canvas4.save();
                    canvas4.translate(M30 + nb2Var.E2, pm.M(14.5f) + M31);
                    nb2Var.u2.draw(canvas4);
                    canvas4.restore();
                }
            }
            if (!Q4 || nb2Var.F3 == null) {
                f13 = 1.0f;
            } else {
                float M32 = (pm.M(3.0f) * f48) + vd4.A(1.0f, f47, pm.M(6.0f), pm.M(41.0f) + i18);
                canvas4.save();
                if (tb2Var.x0) {
                    canvas4.translate(((nb2Var.getBackgroundDrawableRight() + tb2Var.i0) + (nb2Var.getBackgroundDrawableLeft() + tb2Var.h0)) / f8, M32);
                } else {
                    canvas4.translate((i20 + i21) / f8, M32);
                }
                nb2Var.F3.setBounds(-1, -1, 1, 1);
                wo woVar3 = nb2Var.F3;
                aoc aocVar8 = nb2Var.p5;
                woVar3.u(((aocVar8 == null || aocVar8.public_voters || aocVar8.multiple_choice) ? eve.C2 : eve.z2).getColor());
                f13 = 1.0f;
                sr3.b(canvas4, nb2Var.F3, 1.0f - f12);
                canvas4.restore();
            }
            j(j7);
            canvas4.restore();
            if (f12 >= f13) {
                nb2Var.W(true);
            }
            y29Var = nb2Var.u3;
            if (y29Var == null) {
                if ((y29Var.e || y29Var.f) && (q47Var = nb2Var.T6) != null) {
                    canvas4.save();
                    canvas4.clipPath(q47Var.n());
                    Paint paint6 = nb2Var.u3.i;
                    n57 n57Var2 = nb2Var.W5;
                    int h24 = nb2Var.h2((n57Var2 == null || !n57Var2.c4() || nb2Var.W5.t1) ? eve.Fd : eve.Lb);
                    eve.i1();
                    paint6.setColor(eve.q1(0.2f, h24));
                    nb2Var.u3.c(canvas4, nb2Var.r0, nb2Var.x0, q47Var.getBounds(), nb2Var.X1(true));
                    canvas.restore();
                    return;
                }
                return;
            }
            return;
        }
        M = nb2Var2.l7 - nb2Var2.j7;
        compactAvatarColumnWidth = pm.M(11.0f);
        f4 = compactAvatarColumnWidth + M;
        z = tb2Var2.x0;
        if (z) {
        }
        f5 = f4;
        float f252 = nb2Var2.j7;
        if (z) {
        }
        float f262 = f252;
        int M42 = (int) (f5 - pm.M(9.0f));
        float f272 = f5 + f262;
        int M52 = (int) (f272 - pm.M(22.0f));
        if (f <= pm.M(8.0f)) {
        }
        if (nb2Var.r2 == null) {
        }
        ak8Var = this.m;
        if (ak8Var == null) {
        }
        i8 = i6;
        i9 = i;
        f7 = f5;
        int M142 = pm.M(20.0f) + i7 + nb2Var.Gb + this.q + nb2Var.A3 + i5;
        if (nb2Var.k3 == null) {
        }
        if (nb2Var.d5) {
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
        Q4 = nb2Var.W5.Q4();
        aoc aocVar32 = nb2Var.p5;
        if (aocVar32 == null) {
        }
        if (Q4) {
        }
        if (nb2Var.c5) {
        }
        if (this.C) {
        }
        f11 = 255.0f;
        i14 = (int) f11;
        max = Math.max(nb2Var.Y4, (int) r12);
        while (true) {
            i15 = nb2Var.Z4;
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
        kk8 kk8Var22 = this.k;
        if (kk8Var22 == null) {
        }
        if (Q4) {
        }
        z2 = nb2Var.x2;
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
        y29Var = nb2Var.u3;
        if (y29Var == null) {
        }
    }

    public final void h() {
        ArrayList arrayList = this.a.W4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((lb2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        mj8 mj8Var = this.l;
        if (mj8Var != null) {
            mj8Var.a.setState(StateSet.NOTHING);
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
    public final void i(n57 n57Var, boolean z) {
        boolean z2;
        float f;
        String L0;
        h1d h1dVar;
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
        b69 b69Var;
        int i2;
        int i3;
        boolean z10;
        CharSequence charSequence2;
        int i4;
        int i5;
        Object obj;
        Object obj2;
        int i6;
        lb2 lb2Var;
        Boolean bool;
        km9 W;
        efc efcVar;
        CharSequence charSequence3;
        int M;
        int i7;
        b69 b69Var2;
        ArrayList arrayList3;
        Object obj3;
        Object obj4;
        int i8;
        boc bocVar;
        boolean z11;
        boolean z12;
        CharSequence charSequence4;
        CharSequence charSequence5;
        byte[] bArr2;
        int i9;
        lb2 lb2Var2;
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
        a9c a9cVar;
        dcf dcfVar;
        ioc iocVar;
        CharSequence ellipsize;
        wo woVar;
        int currentTime;
        int i15;
        a9c a9cVar2;
        dcf dcfVar2;
        h1d h1dVar2;
        String L02;
        h1d h1dVar3;
        int i16;
        boolean z17;
        int i17;
        n57 n57Var2 = n57Var;
        nb2 nb2Var = this.a;
        b69 b69Var3 = nb2Var.R;
        ArrayList arrayList5 = nb2Var.W4;
        int i18 = nb2Var.g6;
        if (nb2Var.s5 == null) {
            nb2Var.s5 = new b0f();
        }
        nb2Var.e5 = false;
        nb2Var.B0(0);
        nb2Var.Q9 = true;
        nb2Var.aa = !nb2Var.A6;
        nb2Var.R1 = false;
        int min = Math.min(pm.M(500.0f), n57Var2.q1());
        nb2Var.j7 = pm.M(31.0f) + min;
        fec s1 = n57.s1(n57Var2.k);
        boolean z18 = s1 instanceof bfc;
        if (z18) {
            bfc bfcVar = (bfc) s1;
            aoc aocVar = bfcVar.poll;
            boolean z19 = aocVar.quiz;
            z5 = aocVar.public_voters;
            boolean z20 = aocVar.multiple_choice;
            int i19 = bfcVar.results.total_voters;
            this.H = aocVar.close_date - ConnectionsManager.getInstance(i18).getCurrentTime() < 60 ? 0.0f : 1.0f;
            aoc aocVar2 = bfcVar.poll;
            boolean z21 = aocVar2.closed;
            nb2Var.d5 = z21;
            z2 = z18;
            nb2Var.e5 = n57Var2.M0;
            this.v = aocVar2.hide_results_until_close;
            h1d h1dVar4 = aocVar2.question;
            if (z21) {
                L02 = md6.L0(2131750613);
            } else {
                boolean z22 = aocVar2.quiz;
                boolean z23 = aocVar2.public_voters;
                L02 = z22 ? md6.L0(z23 ? 2131745976 : 2131754201) : z23 ? md6.L0(2131746119) : md6.L0(2131754202);
            }
            L0 = L02;
            nb2Var.p5 = bfcVar.poll;
            ioc iocVar2 = bfcVar.results;
            nb2Var.q5 = iocVar2.results;
            nb2Var.r5 = iocVar2.total_voters;
            CharSequence charSequence6 = n57Var2.A;
            this.d = charSequence6;
            if (charSequence6 == null && !TextUtils.isEmpty(iocVar2.solution)) {
                n57Var2.m0();
                this.d = n57Var2.A;
            }
            if (this.d != null) {
                if (this.h == null) {
                    this.h = nb2Var.getContext().getResources().getDrawable(R.drawable.msg_close).mutate();
                }
                int M2 = nb2Var.j7 - pm.M(38.0f);
                this.e = M2 - pm.M(18.0f);
                this.f = 0;
                ioc iocVar3 = bfcVar.results;
                if (iocVar3 == null || iocVar3.solution_media == null) {
                    h1dVar3 = h1dVar4;
                    i16 = i19;
                    i17 = M2;
                    z17 = z19;
                    z6 = z20;
                    f = 1.0f;
                } else {
                    if (this.n == null) {
                        h1dVar3 = h1dVar4;
                        i16 = i19;
                        this.n = new ak8(i18, nb2Var, nb2Var.Dc, true);
                    } else {
                        h1dVar3 = h1dVar4;
                        i16 = i19;
                    }
                    z17 = z19;
                    i17 = M2;
                    z6 = z20;
                    f = 1.0f;
                    this.n.n(n57Var2, bfcVar.results.solution_media, n57Var, i17, i88.Z(-3, n57Var2.k), !z);
                    ak8 ak8Var = this.n;
                    if (ak8Var.W) {
                        this.f = ak8Var.i(i17);
                    }
                    if (nb2Var.R0) {
                        this.n.a();
                    }
                }
                this.c = new StaticLayout(TextUtils.ellipsize(md6.L0(2131745977), eve.S2, min - pm.M(30.0f), TextUtils.TruncateAt.END), eve.S2, min - pm.M(30.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                l57 l57Var = new l57(n57Var2, this.d, eve.U2, i17 - pm.M(11.0f));
                nb2Var.w3 = l57Var;
                int M3 = pm.M(37.0f) + l57Var.b();
                int i20 = this.f;
                this.g = M3 + (i20 > 0 ? i20 + pm.M(14.0f) : 0);
                z3 = false;
                nb2Var.qb = pn.update(0, (View) nb2Var, false, nb2Var.qb, (ArrayList<k57>) nb2Var.w3.f);
            } else {
                h1dVar3 = h1dVar4;
                i16 = i19;
                z17 = z19;
                z6 = z20;
                z3 = false;
                f = 1.0f;
            }
            h1dVar = h1dVar3;
            i = i16;
            z4 = z17;
        } else {
            z2 = z18;
            f = 1.0f;
            this.H = 1.0f;
            nb2Var.d5 = false;
            this.v = false;
            u1d u1dVar = ((efc) s1).todo;
            h1d h1dVar5 = u1dVar.title;
            L0 = md6.L0((!u1dVar.others_can_complete || n57Var2.D0() == yhf.h(i18).e()) ? 2131748069 : 2131748194);
            h1dVar = h1dVar5;
            i = 0;
            z3 = true;
            z4 = false;
            z5 = true;
            z6 = true;
        }
        String str = L0;
        if (n57Var2.M2 && (a9cVar2 = n57Var2.k) != null && (dcfVar2 = a9cVar2.translatedPoll) != null && (h1dVar2 = dcfVar2.a) != null) {
            h1dVar = h1dVar2;
        }
        this.s = false;
        this.t = false;
        this.u = false;
        nb2Var.c5 = n57Var2.j5();
        this.w = n57Var2.Q2();
        float f4 = f;
        this.x = h3h.a(b7i.a(n57Var2), 7);
        if (nb2Var.c5) {
            n57Var2.x1.clear();
        }
        boolean z24 = z3;
        CharSequence l = lw3.l(new SpannableStringBuilder(h1dVar.text), eve.I2.getFontMetricsInt(), false);
        ArrayList<wcc> arrayList6 = h1dVar.entities;
        if (arrayList6 != null) {
            z7 = z4;
            Spannable Q5 = n57.Q5(l, arrayList6, eve.I2.getFontMetricsInt(), true);
            n57.a(Q5, h1dVar.entities, nb2Var.W5.c4());
            charSequence = Q5;
        } else {
            z7 = z4;
            charSequence = l;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, eve.I2, (pm.M(2.0f) + min) - (nb2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        nb2Var.r2 = staticLayout;
        nb2Var.pb = pn.update(0, (View) nb2Var, false, nb2Var.pb, staticLayout);
        StaticLayout staticLayout2 = nb2Var.r2;
        if (staticLayout2 != null) {
            int lineCount = staticLayout2.getLineCount();
            for (int i21 = 0; i21 < lineCount; i21++) {
                f2 = 0.0f;
                if (nb2Var.r2.getLineLeft(i21) > 0.0f) {
                    z8 = true;
                    break;
                }
            }
        }
        f2 = 0.0f;
        z8 = false;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout staticLayout3 = new StaticLayout(TextUtils.ellipsize(str, eve.N2, min, truncateAt), eve.N2, (pm.M(2.0f) + min) - (nb2Var.getExtraTextX() << 1), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        nb2Var.k3 = staticLayout3;
        if (staticLayout3.getLineCount() > 0) {
            boolean z25 = md6.a0;
            if (!z8) {
                i15 = 0;
                if (z25) {
                    nb2Var.m3 = -((int) Math.ceil(nb2Var.k3.getLineLeft(0)));
                }
                nb2Var.m3 = i15;
            } else if (z25) {
                i15 = 0;
                nb2Var.m3 = i15;
            } else {
                nb2Var.m3 = (int) Math.ceil(r7 - nb2Var.k3.getLineWidth(0));
            }
        }
        int M4 = min - pm.M(n57Var2.c4() ? 28.0f : 8.0f);
        float f5 = f2;
        if (nb2Var.p6) {
            z9 = z5;
        } else {
            TextPaint textPaint = (z5 || z6) ? eve.C2 : eve.z2;
            if (z24) {
                efc efcVar2 = (efc) s1;
                ellipsize = (nb2Var.W5.c4() || nb2Var.W5.D0() < 0 || efcVar2.todo.others_can_complete) ? md6.J(efcVar2.todo.list.size(), "TodoCompleted", Integer.valueOf(n57.C0(efcVar2))) : md6.J(efcVar2.todo.list.size(), "TodoCompletedBy", Integer.valueOf(n57.C0(efcVar2)), pth.k(yhf.w0, nb2Var.W5.d1()));
            } else if (z7) {
                ellipsize = TextUtils.ellipsize(i == 0 ? md6.L0(2131747665) : md6.G(i, "Answer", new Object[0]), textPaint, M4, truncateAt);
            } else {
                ellipsize = TextUtils.ellipsize(i == 0 ? md6.L0(2131747666) : md6.G(i, "Vote", new Object[0]), textPaint, M4, truncateAt);
            }
            if (!nb2Var.d5 && z2) {
                bfc bfcVar2 = (bfc) s1;
                int i22 = bfcVar2.poll.close_date;
                if (i22 > 0 && (currentTime = i22 - ConnectionsManager.getInstance(i18).getCurrentTime()) > 0) {
                    aoc aocVar3 = bfcVar2.poll;
                    boolean z26 = aocVar3.hide_results_until_close && !aocVar3.creator;
                    jx2 jx2Var = this.j;
                    if (jx2Var == null) {
                        jx2Var = new jx2(new s51(this, z26, (byte) 3));
                        this.j = jx2Var;
                    }
                    z9 = z5;
                    jx2Var.a(currentTime);
                    wo woVar2 = nb2Var.F3;
                    if (woVar2 == null) {
                        wo woVar3 = new wo(false, true, true);
                        nb2Var.F3 = woVar3;
                        woVar3.setCallback(nb2Var);
                        woVar2 = nb2Var.F3;
                        woVar2.b = 17;
                        woVar2.N = pm.q.x;
                    }
                    woVar2.w(pm.M(11.0f));
                    nb2Var.F3.u(((z9 || z6) ? eve.C2 : eve.z2).getColor());
                    nb2Var.F3.t(md6.M(currentTime, z26), !z, true);
                    woVar = nb2Var.E3;
                    if (woVar == null) {
                        wo woVar4 = new wo(false, true, true);
                        nb2Var.E3 = woVar4;
                        woVar4.setCallback(nb2Var);
                        woVar = nb2Var.E3;
                        woVar.b = 17;
                        woVar.N = pm.q.x;
                    }
                    woVar.w(pm.M(13.0f));
                    nb2Var.E3.u(((!z9 || z6) ? eve.C2 : eve.z2).getColor());
                    nb2Var.E3.t(ellipsize, !z, true);
                    nb2Var.D3 = null;
                }
            }
            z9 = z5;
            jx2 jx2Var2 = this.j;
            if (jx2Var2 != null) {
                jx2Var2.b();
            }
            nb2Var.F3 = null;
            woVar = nb2Var.E3;
            if (woVar == null) {
            }
            woVar.w(pm.M(13.0f));
            nb2Var.E3.u(((!z9 || z6) ? eve.C2 : eve.z2).getColor());
            nb2Var.E3.t(ellipsize, !z, true);
            nb2Var.D3 = null;
        }
        nb2Var.n3(n57Var2);
        e(z24 ? 30 : rd7.w1(i18).r4.Y.f());
        if (!z2 || (iocVar = ((bfc) s1).results) == null) {
            ee0 ee0Var = this.I;
            if (ee0Var != null) {
                ee0Var.d(null, false);
            }
        } else {
            ee0 ee0Var2 = this.I;
            if (ee0Var2 != null) {
                ee0Var2.d(iocVar.recent_voters, !z);
            }
        }
        if (!this.B && nb2Var.f5 && nb2Var.g5) {
            try {
                nb2Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
        boolean z27 = nb2Var.R0 && (nb2Var.f5 || nb2Var.h5);
        this.B = z27;
        this.C = z27 && z2;
        ArrayList arrayList7 = nb2Var.V4;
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
                lb2 lb2Var3 = (lb2) obj5;
                lb2Var3.b();
                nb2 nb2Var2 = lb2Var3.E;
                pn.release(nb2Var2, lb2Var3.r);
                lb2Var3.r = null;
                pn.release(nb2Var2, lb2Var3.B);
                lb2Var3.B = null;
            }
            arrayList5.clear();
            if (!this.B) {
                this.B = nb2Var.R0 && (nb2Var.c5 || nb2Var.d5 || nb2Var.e5);
            }
            float f6 = this.r;
            if (f6 > f5 && f6 < f4) {
                int size2 = arrayList2.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    lb2 lb2Var4 = (lb2) arrayList2.get(i24);
                    int i25 = lb2Var4.f;
                    lb2Var4.d = (int) Math.ceil(((lb2Var4.d - i25) * this.r) + i25);
                    float f7 = lb2Var4.h;
                    lb2Var4.g = ((lb2Var4.g - f7) * this.r) + f7;
                }
            }
            arrayList = arrayList2;
        }
        this.r = this.B ? f5 : f4;
        if (this.C) {
            bArr = null;
        } else {
            nb2Var.f5 = false;
            nb2Var.j5 = -1;
            u6a B = u6a.B(i18);
            n57 n57Var3 = nb2Var.W5;
            bArr = n57Var3 == null ? null : (byte[]) B.w.get("poll_" + n57Var3.I1());
        }
        int i26 = n57Var2.L0 ? this.g : 0;
        StaticLayout staticLayout4 = nb2Var.r2;
        int height = i26 + (staticLayout4 != null ? staticLayout4.getHeight() : 0);
        int i27 = 100;
        if (z2) {
            nb2Var.z1 = true;
            bfc bfcVar3 = (bfc) s1;
            if (bfcVar3.attached_media != null) {
                if (this.m == null) {
                    ak8 ak8Var2 = new ak8(i18, nb2Var, nb2Var.Dc, false);
                    this.m = ak8Var2;
                    ak8Var2.b.q0(nb2Var.W0);
                }
                int M5 = ((nb2Var.j7 - pm.M(13.0f)) - pm.M(2.0f)) - pm.M(2.0f);
                arrayList3 = arrayList2;
                b69Var = b69Var3;
                i2 = min;
                obj3 = pn.class;
                obj4 = iw3.class;
                this.m.n(n57Var2, bfcVar3.attached_media, n57Var, M5, i88.Z(-2, n57Var2.k), !z);
                ak8 ak8Var3 = this.m;
                if (ak8Var3.W) {
                    this.o = M5;
                    int i28 = ak8Var3.i(M5);
                    this.p = i28;
                    int M6 = pm.M(4.0f) + pm.M(4.0f) + i28;
                    this.q = M6;
                    height += M6;
                }
                if (nb2Var.R0) {
                    this.m.a();
                }
            } else {
                arrayList3 = arrayList2;
                b69Var = b69Var3;
                i2 = min;
                obj3 = pn.class;
                obj4 = iw3.class;
            }
            dj0.c(bfcVar3.poll, yhf.h(i18).e());
            aoc aocVar4 = bfcVar3.poll;
            ArrayList<boc> arrayList9 = aocVar4.shuffled_answers;
            if (arrayList9 == null) {
                arrayList9 = aocVar4.answers;
            }
            ArrayList<boc> arrayList10 = arrayList9;
            int size3 = aocVar4.answers.size();
            int i29 = 0;
            while (true) {
                if (i29 >= size3) {
                    break;
                }
                if (bfcVar3.poll.answers.get(i29).media != null) {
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
                boc bocVar2 = arrayList10.get(i30);
                int i33 = size4;
                n57 n57Var4 = nb2Var.W5;
                int i34 = i30;
                if (!n57Var4.M2 || (a9cVar = n57Var4.k) == null || (dcfVar = a9cVar.translatedPoll) == null) {
                    i8 = i31;
                } else {
                    ArrayList arrayList11 = dcfVar.b;
                    int size5 = arrayList11.size();
                    i8 = i31;
                    int i35 = 0;
                    while (i35 < size5) {
                        Object obj6 = arrayList11.get(i35);
                        i35++;
                        ArrayList arrayList12 = arrayList11;
                        boc bocVar3 = (boc) obj6;
                        int i36 = size5;
                        if (Arrays.equals(bocVar3.option, bocVar2.option)) {
                            bocVar = bocVar3;
                            z11 = true;
                            break;
                        } else {
                            size5 = i36;
                            arrayList11 = arrayList12;
                        }
                    }
                }
                bocVar = bocVar2;
                z11 = false;
                int i37 = i32;
                CharSequence n = lw3.n(new SpannableStringBuilder(bocVar.text.text), eve.I2.getFontMetricsInt(), false, null, 0, 1.0f, i37);
                ArrayList<wcc> arrayList13 = bocVar.text.entities;
                if (arrayList13 != null) {
                    Spannable R5 = n57.R5(n, arrayList13, eve.J2.getFontMetricsInt(), true, 1.2f, i37);
                    z12 = z11;
                    n57.a(R5, bocVar.text.entities, nb2Var.W5.c4());
                    charSequence4 = R5;
                } else {
                    z12 = z11;
                    charSequence4 = n;
                }
                if (charSequence4 instanceof Spannable) {
                    Spannable spannable = (Spannable) charSequence4;
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = ((pn[]) spannable.getSpans(0, charSequence5.length(), obj3)).length + ((iw3[]) spannable.getSpans(0, charSequence4.length(), obj4)).length;
                } else {
                    charSequence5 = charSequence4;
                    bArr2 = bArr3;
                    i9 = 0;
                }
                i32 = i37 + i9;
                if (arrayList != null) {
                    for (int i38 = 0; i38 < arrayList.size(); i38++) {
                        boc bocVar4 = ((lb2) arrayList.get(i38)).s;
                        if (bocVar4 == bocVar || (bocVar4 != null && Arrays.equals(((lb2) arrayList.get(i38)).s.option, bocVar.option))) {
                            lb2Var2 = (lb2) arrayList.get(i38);
                            break;
                        }
                    }
                }
                lb2Var2 = null;
                lb2 lb2Var5 = new lb2(nb2Var);
                if (lb2Var2 != null) {
                    lb2Var5.v = lb2Var2.v;
                    lb2Var5.w = lb2Var2.w;
                    lb2Var5.x = lb2Var2.x;
                    lb2Var2.x = null;
                } else {
                    int h2 = nb2Var.h2(eve.c6);
                    lb2Var5.v = h2;
                    lb2Var5.w = eve.W(h2, 0, 0);
                }
                if (lb2Var5.x == null) {
                    lb2Var5.x = new yj8(i18, nb2Var);
                }
                String Z = i88.Z(bocVar.unshuffled_index, n57Var2.k);
                yj8 yj8Var = lb2Var5.x;
                yj8Var.f = this.u;
                lb2 lb2Var6 = lb2Var2;
                boc bocVar5 = bocVar;
                byte[] bArr4 = bArr2;
                ArrayList arrayList14 = arrayList;
                ArrayList<boc> arrayList15 = arrayList10;
                int i39 = i8;
                Object obj7 = obj3;
                int i40 = height;
                int i41 = i18;
                boolean z29 = z12;
                Object obj8 = obj4;
                n57Var2 = n57Var;
                yj8Var.h(n57Var2, bocVar.media, n57Var, Z, !z);
                if (nb2Var.R0) {
                    lb2Var5.a();
                }
                lb2Var5.w.setCallback(nb2Var);
                lb2Var5.s = bocVar5;
                StaticLayout staticLayout5 = new StaticLayout(charSequence5, eve.J2, i2 - pm.M((this.u ? 48 : 0) + 48), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                lb2Var5.p = staticLayout5;
                lb2Var5.o = false;
                lb2Var5.r = pn.update(0, (View) nb2Var, false, lb2Var5.r, staticLayout5);
                lb2Var5.b = pm.M(52.0f) + i40;
                lb2Var5.c = lb2Var5.p.getHeight();
                lb2Var5.u = z29;
                if (lb2Var6 != null && lb2Var6.u != z29) {
                    StaticLayout staticLayout6 = lb2Var6.p;
                    lb2Var5.A = staticLayout6;
                    lb2Var5.B = pn.update(0, (View) nb2Var, false, lb2Var5.B, staticLayout6);
                    lb2Var5.C = lb2Var6.b;
                    lb2Var5.D = lb2Var6.c;
                }
                arrayList5.add(lb2Var5);
                arrayList8.add(lb2Var5);
                int u = s98.u(26.66f, lb2Var5.c, i40);
                int lineCount2 = lb2Var5.p.getLineCount();
                float lineWidth = lineCount2 > 0 ? lb2Var5.p.getLineWidth(lineCount2 - 1) : f5;
                boolean z30 = lineCount2 > 0 && lb2Var5.p.getParagraphDirection(0) == -1;
                float M7 = (r52 - pm.M(10.0f)) - lineWidth;
                if (!bfcVar3.results.results.isEmpty()) {
                    int size6 = bfcVar3.results.results.size();
                    int i42 = 0;
                    while (i42 < size6) {
                        coc cocVar = bfcVar3.results.results.get(i42);
                        int i43 = u;
                        int i44 = size6;
                        if (Arrays.equals(lb2Var5.s.option, cocVar.option)) {
                            yj8 yj8Var2 = lb2Var5.x;
                            if (yj8Var2 != null) {
                                boolean z31 = !nb2Var.p6 && (nb2Var.c5 || nb2Var.e5 || nb2Var.d5 || (this.x && (!this.v || this.w)));
                                yj8Var2.H.a(z31, (lb2Var6 == null || z) ? false : true);
                                yj8 yj8Var3 = lb2Var5.x;
                                int i45 = cocVar.voters;
                                if (lb2Var6 == null || z) {
                                    z15 = z31;
                                    z16 = false;
                                } else {
                                    z15 = z31;
                                    z16 = true;
                                }
                                yj8Var3.j(i45, z16);
                                lb2Var5.x.i(cocVar.recent_voters, (lb2Var6 == null || z) ? false : true);
                                float e = lb2Var5.x.e();
                                boolean z32 = z30 && lineCount2 == 1 && M7 - ((float) pm.M(10.0f)) > e;
                                lb2Var5.o = z32;
                                if (!z15 || (e <= M7 && (!z30 || z32))) {
                                    i12 = i43;
                                } else {
                                    lb2Var5.c = pm.M(22.0f) + lb2Var5.c;
                                    i12 = pm.M(22.0f) + i43;
                                }
                                z14 = true;
                            } else {
                                i12 = i43;
                                z14 = false;
                            }
                            lb2Var5.i = cocVar.chosen;
                            int i46 = cocVar.voters;
                            lb2Var5.j = i46;
                            lb2Var5.l = cocVar.correct;
                            if ((nb2Var.c5 || nb2Var.d5 || nb2Var.e5 || (this.x && (!this.v || this.w))) && (i13 = bfcVar3.results.total_voters) > 0) {
                                f3 = f5;
                                float a = s3i.a(i46 / i13, f3, f4) * 100.0f;
                                i14 = (int) a;
                                lb2Var5.d = i14;
                                lb2Var5.e = a - i14;
                            } else {
                                f3 = f5;
                                lb2Var5.d = 0;
                                lb2Var5.e = f3;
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
                                lb2Var5.x.H.a(false, (lb2Var6 == null || z) ? false : true);
                            }
                            if (arrayList3 != null) {
                                int size7 = arrayList3.size();
                                int i47 = 0;
                                while (i47 < size7) {
                                    arrayList4 = arrayList3;
                                    lb2 lb2Var7 = (lb2) arrayList4.get(i47);
                                    if (Arrays.equals(lb2Var5.s.option, lb2Var7.s.option)) {
                                        lb2Var5.f = lb2Var7.d;
                                        lb2Var5.h = lb2Var7.g;
                                        lb2Var5.k = lb2Var7.i;
                                        break;
                                    }
                                    i47++;
                                    arrayList3 = arrayList4;
                                }
                            }
                            arrayList4 = arrayList3;
                            if (bArr4 != null) {
                                byte[] bArr5 = lb2Var5.s.option;
                                if (bArr5.length > 0) {
                                    bArr3 = bArr4;
                                    if (Arrays.binarySearch(bArr3, bArr5[0]) >= 0) {
                                        i11 = i34;
                                        nb2Var.j5 = i11;
                                        nb2Var.f5 = true;
                                        nb2Var.g5 = true;
                                        bArr3 = null;
                                    } else {
                                        i11 = i34;
                                    }
                                    if (nb2Var.c5 || this.w || !this.v) {
                                        contains = nb2Var.W5.x1.contains(lb2Var5.s);
                                        CheckBoxBase[] checkBoxBaseArr = nb2Var.n7;
                                        if (contains) {
                                            checkBoxBaseArr[i11].g(true, false);
                                        } else {
                                            checkBoxBaseArr[i11].g(false, false);
                                        }
                                    } else {
                                        nb2Var.n7[i11].g(lb2Var5.i, false);
                                    }
                                    nb2Var.n7[i11].e = 0.85f;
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
                            if (nb2Var.c5) {
                            }
                            contains = nb2Var.W5.x1.contains(lb2Var5.s);
                            CheckBoxBase[] checkBoxBaseArr2 = nb2Var.n7;
                            if (contains) {
                            }
                            nb2Var.n7[i11].e = 0.85f;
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
                            u = i43;
                            size6 = i44;
                            f4 = 1.0f;
                        }
                    }
                }
                i10 = u;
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
                if (nb2Var.c5) {
                }
                contains = nb2Var.W5.x1.contains(lb2Var5.s);
                CheckBoxBase[] checkBoxBaseArr22 = nb2Var.n7;
                if (contains) {
                }
                nb2Var.n7[i11].e = 0.85f;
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
            gb2 gb2Var = nb2Var.Eb;
            if (gb2Var == null || !gb2Var.v0() || !bfcVar3.poll.open_answers || nb2Var.d5 || n57Var2.r1 || n57Var2.x3() || bfcVar3.poll.answers.size() >= rd7.w1(i48).r4.Y.f()) {
                height = i49;
            } else {
                if (this.l == null) {
                    mj8 mj8Var = new mj8(nb2Var.getContext(), nb2Var.Dc);
                    this.l = mj8Var;
                    mj8Var.setCallback(nb2Var);
                    mj8Var.a.setCallback(nb2Var);
                }
                this.s = true;
                gb2 gb2Var2 = nb2Var.Eb;
                int i0 = gb2Var2 != null ? gb2Var2.i0(nb2Var) : 0;
                boolean z33 = i0 > 0;
                this.t = z33;
                this.l.d(z33, !z);
                int max = Math.max(pm.M(44.33f), i0);
                nb2Var.T1 = max;
                height = i49 + max;
            }
            int size8 = arrayList16.size();
            int i50 = 0;
            while (i50 < size8) {
                Object obj9 = arrayList16.get(i50);
                i50++;
                lb2 lb2Var8 = (lb2) obj9;
                lb2Var8.b();
                lb2Var8.x = null;
            }
            b(!z);
            z10 = z28;
            i3 = i27;
        } else {
            Object obj10 = pn.class;
            Object obj11 = iw3.class;
            b69Var = b69Var3;
            ArrayList arrayList17 = arrayList;
            i2 = min;
            if (s1 instanceof efc) {
                efc efcVar3 = (efc) s1;
                int size9 = efcVar3.todo.list.size();
                int i51 = height;
                int i52 = 0;
                int i53 = 0;
                while (i52 < size9) {
                    t1d t1dVar = efcVar3.todo.list.get(i52);
                    int i54 = i53;
                    CharSequence n2 = lw3.n(new SpannableStringBuilder(t1dVar.title.text), eve.I2.getFontMetricsInt(), false, null, 0, 1.0f, i54);
                    ArrayList<wcc> arrayList18 = t1dVar.title.entities;
                    if (arrayList18 != null) {
                        Spannable R52 = n57.R5(n2, arrayList18, eve.J2.getFontMetricsInt(), true, 1.2f, i54);
                        n57.a(R52, t1dVar.title.entities, nb2Var.W5.c4());
                        charSequence2 = R52;
                    } else {
                        charSequence2 = n2;
                    }
                    if (charSequence2 instanceof Spannable) {
                        Spannable spannable2 = (Spannable) charSequence2;
                        obj2 = obj11;
                        i4 = size9;
                        i5 = i52;
                        obj = obj10;
                        i6 = ((pn[]) spannable2.getSpans(0, charSequence2.length(), obj)).length + ((iw3[]) spannable2.getSpans(0, charSequence2.length(), obj2)).length;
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
                            lb2Var = (lb2) arrayList17.get(i55);
                            t1d t1dVar2 = lb2Var.t;
                            if (t1dVar2 == t1dVar || (t1dVar2 != null && t1dVar2.id == t1dVar.id)) {
                                break;
                            }
                        }
                    }
                    lb2Var = null;
                    Boolean E = u6a.B(i18).E(n57Var2, t1dVar);
                    lb2 lb2Var9 = new lb2(nb2Var);
                    lb2Var9.q = lb2Var != null ? lb2Var.q : null;
                    if (lb2Var != null) {
                        lb2Var9.v = lb2Var.v;
                        W = lb2Var.w;
                        lb2Var9.w = W;
                        bool = E;
                    } else {
                        int h22 = nb2Var.h2(eve.c6);
                        lb2Var9.v = h22;
                        bool = E;
                        W = eve.W(h22, 0, 0);
                        lb2Var9.w = W;
                    }
                    W.setCallback(nb2Var);
                    if (lb2Var != null) {
                        lb2Var9.y = lb2Var.y;
                        lb2Var9.z = lb2Var.z;
                        lb2Var.y = null;
                        lb2Var.z = null;
                    }
                    if (lb2Var9.y == null) {
                        lb2Var9.y = new md0();
                    }
                    if (lb2Var9.z == null) {
                        ImageReceiver imageReceiver = new ImageReceiver(nb2Var);
                        lb2Var9.z = imageReceiver;
                        imageReceiver.o0(pm.M(20.0f));
                    }
                    if (nb2Var.R0) {
                        lb2Var9.a();
                    }
                    lb2Var9.i = false;
                    if (efcVar3.completions.isEmpty()) {
                        obj10 = obj;
                    } else {
                        ArrayList<q1d> arrayList19 = efcVar3.completions;
                        int size10 = arrayList19.size();
                        obj10 = obj;
                        int i56 = 0;
                        while (i56 < size10) {
                            q1d q1dVar = arrayList19.get(i56);
                            int i57 = i56 + 1;
                            ArrayList<q1d> arrayList20 = arrayList19;
                            q1d q1dVar2 = q1dVar;
                            int i58 = size10;
                            if (q1dVar2.id == t1dVar.id) {
                                lb2Var9.i = true;
                                obj11 = obj2;
                                efcVar = efcVar3;
                                TLObject f22 = rd7.w1(i18).f2(pth.n(q1dVar2.completed_by));
                                lb2Var9.y.n(f22);
                                lb2Var9.z.S(f22, lb2Var9.y, null);
                                lb2Var9.q = new tre(pth.l(f22), 12.0f);
                                break;
                            }
                            i56 = i57;
                            arrayList19 = arrayList20;
                            size10 = i58;
                        }
                    }
                    obj11 = obj2;
                    efcVar = efcVar3;
                    if (bool != null) {
                        lb2Var9.i = bool.booleanValue();
                    }
                    if (!lb2Var9.i || n57Var2.q()) {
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
                    lb2Var9.t = t1dVar;
                    StaticLayout staticLayout7 = new StaticLayout(charSequence3, eve.J2, i2 - pm.M(46.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    lb2Var9.p = staticLayout7;
                    lb2Var9.r = pn.update(0, (View) nb2Var, false, lb2Var9.r, staticLayout7);
                    lb2Var9.b = pm.M(52.0f) + i51;
                    lb2Var9.c = lb2Var9.p.getHeight();
                    lb2Var9.u = false;
                    if (lb2Var != null && lb2Var.u) {
                        StaticLayout staticLayout8 = lb2Var.p;
                        lb2Var9.A = staticLayout8;
                        lb2Var9.B = pn.update(0, (View) nb2Var, false, lb2Var9.B, staticLayout8);
                        lb2Var9.C = lb2Var.b;
                        lb2Var9.D = lb2Var.c;
                    }
                    arrayList5.add(lb2Var9);
                    arrayList8.add(lb2Var9);
                    i51 = s98.u(26.66f, lb2Var9.c, i51);
                    nb2Var.n7[i5].g(lb2Var9.i, !z);
                    nb2Var.n7[i5].e = 1.0f;
                    i52 = i5 + 1;
                    efcVar3 = efcVar;
                    size9 = i4;
                }
                int size11 = arrayList17.size();
                int i59 = 0;
                while (i59 < size11) {
                    Object obj12 = arrayList17.get(i59);
                    i59++;
                    lb2 lb2Var10 = (lb2) obj12;
                    ImageReceiver imageReceiver2 = lb2Var10.z;
                    if (imageReceiver2 != null) {
                        imageReceiver2.J();
                        lb2Var10.z = null;
                    }
                }
                height = i51;
            }
            i3 = 100;
            z10 = false;
        }
        g(i3, arrayList8, z10);
        int M8 = nb2Var.j7 - pm.M(76.0f);
        int size12 = arrayList5.size();
        for (int i60 = 0; i60 < size12; i60++) {
            ((lb2) arrayList5.get(i60)).g = Math.max(pm.M(5.0f) / M8, r6.d / 100.0f);
        }
        nb2Var.setMessageObjectInternal(n57Var2);
        this.b = false;
        if (!nb2Var.p6 || nb2Var.x2) {
            this.b = true;
            M = pm.M(13.0f) + height;
        } else {
            M = height - pm.M(10.0f);
        }
        int M9 = pm.M(73.0f);
        int i61 = nb2Var.Gb;
        nb2Var.y0 = M9 + i61 + M;
        if (nb2Var.L) {
            nb2Var.Gb = i61 - pm.M(1.0f);
        }
        nb2Var.H2 = false;
        if (z9 || z6) {
            int i62 = 0;
            int i63 = 0;
            i7 = 3;
            while (i62 < 3) {
                i63 = Math.max(i63, (int) Math.ceil(eve.G2.measureText(i62 == 0 ? md6.L0(2131746641) : i62 == 1 ? md6.L0(2131746687) : md6.L0(2131747666))));
                i62++;
            }
            int extraTimeX = nb2Var.getExtraTimeX() + nb2Var.ia + (n57Var2.c4() ? pm.M(20.0f) : 0);
            b69Var.getClass();
            b69Var2 = b69Var;
            if (b69Var2.p && !nb2Var.J2() && extraTimeX >= ((nb2Var.j7 - pm.M(76.0f)) - i63) / 2) {
                nb2Var.y0 = pm.M(18.0f) + nb2Var.y0;
                nb2Var.H2 = true;
            }
        } else {
            b69Var2 = b69Var;
            i7 = 3;
        }
        b69Var2.getClass();
        if (b69Var2.p) {
            return;
        }
        b69Var2.o(i2, i7);
        nb2Var.y0 = s98.u(12.0f, b69Var2.m, nb2Var.y0);
        int extraTimeX2 = nb2Var.getExtraTimeX() + nb2Var.ia + (n57Var2.c4() ? pm.M(20.0f) : 0);
        if (nb2Var.J2() || extraTimeX2 < (nb2Var.j7 - pm.M(24.0f)) - b69Var2.r) {
            return;
        }
        nb2Var.y0 = pm.M(16.0f) + nb2Var.y0;
        b69Var2.k -= pm.M(16.0f);
    }

    public final void j(long j) {
        ee0 ee0Var;
        n57 n57Var;
        nb2 nb2Var = this.a;
        ArrayList arrayList = nb2Var.W4;
        if (nb2Var.f5) {
            this.E = (((360 * j) / 2000.0f) + this.E) - (((int) (r6 / 360.0f)) * 360);
            float f = nb2Var.n5 + j;
            nb2Var.n5 = f;
            if (f >= 500.0f) {
                nb2Var.n5 = 500.0f;
                f = 500.0f;
            }
            if (nb2Var.m5) {
                nb2Var.k5 = (pm.G.getInterpolation(f / 500.0f) * 266.0f) + 4.0f;
            } else {
                nb2Var.k5 = 4.0f - ((1.0f - pm.F.getInterpolation(f / 500.0f)) * (nb2Var.l5 ? 360 : jq7.s4));
            }
            if (nb2Var.n5 == 500.0f) {
                boolean z = nb2Var.m5;
                if (z) {
                    this.E += 270.0f;
                    nb2Var.k5 = -266.0f;
                }
                nb2Var.m5 = !z;
                if (nb2Var.l5) {
                    nb2Var.l5 = false;
                }
                nb2Var.n5 = 0.0f;
            }
            nb2Var.invalidate();
        }
        if (!nb2Var.x5 || ((n57Var = nb2Var.W5) != null && n57Var.L0)) {
            float f2 = nb2Var.y5;
            if (f2 > 0.0f) {
                float f3 = f2 - (j / 180.0f);
                nb2Var.y5 = f3;
                if (f3 < 0.0f) {
                    nb2Var.y5 = 0.0f;
                }
                nb2Var.invalidate();
            }
        } else {
            float f4 = nb2Var.y5;
            if (f4 < 1.0f) {
                float f5 = (j / 180.0f) + f4;
                nb2Var.y5 = f5;
                if (f5 > 1.0f) {
                    nb2Var.y5 = 1.0f;
                }
                nb2Var.invalidate();
            }
        }
        if (this.B) {
            float f6 = nb2Var.X4 + j;
            nb2Var.X4 = f6;
            if (f6 >= 300.0f) {
                nb2Var.X4 = 300.0f;
                f6 = 300.0f;
            }
            float interpolation = pm.F.getInterpolation(f6 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                nb2Var.f5 = false;
                if (nb2Var.h5 && nb2Var.i5 && (ee0Var = this.I) != null) {
                    ee0Var.d(null, false);
                }
                nb2Var.h5 = false;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((lb2) arrayList.get(i)).k = false;
                }
            }
            nb2Var.invalidate();
        }
    }
}
