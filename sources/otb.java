// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class otb extends FrameLayout implements hrd {
    public boolean H;
    private Path I;
    public Paint J;
    public final krd a;
    public final je0 b;
    public final vg0 c;
    public final i5b d;
    public final i5b e;
    public final wk2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public otb(Context context, krd krdVar) {
        super(context);
        je0 je0Var = new je0((krd) null);
        this.b = je0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = krdVar;
        je0Var.r = an.M(40.0f);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var);
        i5b i5bVar = new i5b(context);
        this.d = i5bVar;
        i5bVar.setTypeface(an.o());
        i5bVar.setTextSize(16);
        int i = ord.d5;
        qsd.W(i5bVar, i, krdVar);
        i5bVar.setGravity(qo6.a0 ? 5 : 3);
        e38.i(i5bVar);
        addView(i5bVar);
        i5b i5bVar2 = new i5b(context);
        this.e = i5bVar2;
        i5bVar2.setTextSize(14);
        qsd.W(i5bVar2, i, krdVar);
        i5bVar2.setGravity(qo6.a0 ? 5 : 3);
        e38.i(i5bVar2);
        addView(i5bVar2);
        wk2 wk2Var = new wk2(21, krdVar, context);
        this.f = wk2Var;
        int i2 = ord.v5;
        int i3 = ord.d7;
        wk2Var.b(i2, i3, ord.w5);
        wk2Var.setDrawUnchecked(true);
        wk2Var.setDrawBackgroundAsArc(10);
        addView(wk2Var);
        wk2Var.a(false, false);
        wk2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(an.M(20.0f));
        qsd.O(radioButton, i3, ord.y5, krdVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        i5b i5bVar = this.e;
        i5b i5bVar2 = this.d;
        if (charSequence == null) {
            i5bVar2.setTranslationY(0.0f);
            i5bVar.setVisibility(8);
        } else {
            i5bVar2.setTranslationY(an.M(-9.0f));
            i5bVar.setTranslationY(an.M(12.0f));
            i5bVar.l(charSequence, false);
            i5bVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        je0 je0Var = this.b;
        je0Var.p(chat);
        int M = an.M(yg2.c0(chat) ? 12.0f : 20.0f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(chat, je0Var);
        String str = chat.title;
        i5b i5bVar = this.d;
        i5bVar.l(w50.f(i5bVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = yg2.V(chat);
            if (i >= 1) {
                H = qo6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = qo6.M0(V ? 2131751313 : 2131754872, null);
            }
        } else {
            H = (!yg2.T(chat) || chat.megagroup) ? i >= 1 ? qo6.H(',', "Members", i - 1) : chat.has_geo ? qo6.M0(2131748281, null) : !yg2.t0(chat) ? qo6.M0(2131748280, null).toLowerCase() : qo6.M0(2131748277, null).toLowerCase() : i >= 1 ? qo6.H(',', "Subscribers", i - 1) : !yg2.t0(chat) ? qo6.M0(2131752258, null).toLowerCase() : qo6.M0(2131752247, null).toLowerCase();
        }
        setSubtitle(H);
        qsd.W(this.e, zArr[0] ? ord.h5 : ord.l5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        wk2 wk2Var = this.f;
        if (!z) {
            wk2Var.animate().cancel();
            wk2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(wk2Var.getAlpha() - f) > 0.1d) {
            wk2Var.animate().cancel();
            wk2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        wk2 wk2Var = this.f;
        if (wk2Var.getVisibility() == 0) {
            wk2Var.a(z, z2);
        }
        RadioButton radioButton = this.h;
        if (radioButton.getVisibility() == 0) {
            radioButton.a(z, z2);
        }
    }

    public final void d(boolean z, boolean z2) {
        this.r = z;
        if (z2 != this.s) {
            this.s = z2;
            f();
        }
        if (!this.s) {
            this.h.setVisibility(8);
            this.f.setVisibility(8);
        }
        setWillNotDraw(!this.H && (this.s || !this.r));
    }

    public final void e(int i, int i2, TLRPC.User user) {
        krd krdVar = this.a;
        i5b i5bVar = this.d;
        i5b i5bVar2 = this.e;
        je0 je0Var = this.b;
        if (i == 4) {
            i5bVar.l(qo6.M0(2131743978, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(i5bVar2, qo6.a0(null, null, 2131743974, zfe.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(qo6.M0(2131743979, null)));
            }
            qsd.W(i5bVar2, ord.h5, krdVar);
            je0Var.f(7);
            je0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            i5bVar.l(qo6.M0(2131743980, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(i5bVar2, qo6.a0(null, null, 2131743974, zfe.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(qo6.M0(2131743979, null)));
            }
            qsd.W(i5bVar2, ord.h5, krdVar);
            je0Var.f(4);
            je0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            i5bVar.l(qo6.M0(2131743982, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(i5bVar2, zfe.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(qo6.M0(2131743981, null)));
            }
            qsd.W(i5bVar2, ord.h5, krdVar);
            je0Var.f(15);
            je0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            i5bVar.l(qo6.M0(2131743970, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(i5bVar2, zfe.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(qo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(qo6.M0(2131743969, null)));
            }
            qsd.W(i5bVar2, ord.h5, krdVar);
            je0Var.f(6);
            je0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        vg0 vg0Var = this.c;
        vg0Var.setImageDrawable(je0Var);
        vg0Var.setRoundRadius(an.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (qo6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(tzg.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = qo6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        float f4 = 20.0f;
        if (z2) {
            f = 20.0f;
        } else {
            f = this.s ? 105 : 68;
        }
        if (z2) {
            f2 = this.s ? 105 : 68;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(tzg.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = qo6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(tzg.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(tzg.d(22, 22.0f, (qo6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        hr2 hr2Var = new hr2(2, drawable);
        drawable.setBounds(0, an.M(1.0f), an.M(11.0f), an.M(12.0f));
        spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.H) {
            int u0 = ord.u0(ord.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (qo6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - an.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(an.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.I;
        if (path == null || (paint = this.J) == null || this.s || !this.r || !this.w) {
            return;
        }
        canvas2.drawPath(path, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:27:0x0009, B:6:0x0016, B:13:0x0021, B:15:0x0026, B:16:0x002d, B:19:0x0037, B:25:0x002b), top: B:26:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x002b A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:27:0x0009, B:6:0x0016, B:13:0x0021, B:15:0x0026, B:16:0x002d, B:19:0x0037, B:25:0x002b), top: B:26:0x0009 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        RadioButton radioButton;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        boolean z2 = false;
        wk2 wk2Var = this.f;
        if (wk2Var != null) {
            try {
                if (wk2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? wk2Var.a.q : radioButton.f);
                        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
                    }
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        z = false;
        radioButton = this.h;
        if (radioButton != null) {
            z2 = true;
        }
        if (z) {
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(!z ? wk2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.I;
        if (path == null) {
            this.I = new Path();
        } else {
            path.rewind();
        }
        float M = qo6.a0 ? an.M(31.0f) : getMeasuredWidth() - an.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = qo6.a0 ? -1.0f : 1.0f;
        this.I.moveTo(M, measuredHeight - an.M(6.0f));
        this.I.lineTo((f * an.M(6.0f)) + M, measuredHeight);
        this.I.lineTo(M, measuredHeight + an.M(6.0f));
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.J.setStrokeCap(Paint.Cap.ROUND);
        }
        this.J.setStrokeWidth(an.O(1.86f));
        this.J.setColor(ord.q1(0.3f, ord.u0(ord.A6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        i5b i5bVar = this.d;
        if (z) {
            i5bVar.setTypeface(an.o());
            i5bVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            i5bVar.setTypeface(an.o());
            i5bVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            i5bVar.setTypeface(null);
            i5bVar.setTranslationX((-an.M(52.0f)) * (qo6.a0 ? -1 : 1));
            i5bVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? ord.fk : ord.v5, ord.d7, ord.w5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        je0 je0Var = this.b;
        je0Var.q(user);
        int M = an.M(20.0f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(user, je0Var);
        String r = zfe.r(user);
        i5b i5bVar = this.d;
        i5bVar.l(w50.f(i5bVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        krd krdVar = this.a;
        i5b i5bVar2 = this.e;
        if (z) {
            setSubtitle(qo6.M0(2131742794, null));
            qsd.W(i5bVar2, ord.l5, krdVar);
        } else {
            setSubtitle(qo6.d0(mfe.w0, user, zArr, null));
            qsd.W(i5bVar2, zArr[0] ? ord.h5 : ord.l5, krdVar);
        }
        int i = this.s ? 0 : 8;
        wk2 wk2Var = this.f;
        wk2Var.setVisibility(i);
        wk2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // hrd
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(ord.q1(0.3f, ord.u0(ord.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
