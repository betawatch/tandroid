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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class psb extends FrameLayout implements ypd {
    public boolean H;
    private Path I;
    public Paint J;
    public final bqd a;
    public final je0 b;
    public final vg0 c;
    public final j4b d;
    public final j4b e;
    public final vk2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public psb(Context context, bqd bqdVar) {
        super(context);
        je0 je0Var = new je0((bqd) null);
        this.b = je0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = bqdVar;
        je0Var.r = an.M(40.0f);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var);
        j4b j4bVar = new j4b(context);
        this.d = j4bVar;
        j4bVar.setTypeface(an.o());
        j4bVar.setTextSize(16);
        int i = fqd.d5;
        hrd.W(j4bVar, i, bqdVar);
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        q28.i(j4bVar);
        addView(j4bVar);
        j4b j4bVar2 = new j4b(context);
        this.e = j4bVar2;
        j4bVar2.setTextSize(14);
        hrd.W(j4bVar2, i, bqdVar);
        j4bVar2.setGravity(oo6.a0 ? 5 : 3);
        q28.i(j4bVar2);
        addView(j4bVar2);
        vk2 vk2Var = new vk2(21, bqdVar, context);
        this.f = vk2Var;
        int i2 = fqd.v5;
        int i3 = fqd.d7;
        vk2Var.b(i2, i3, fqd.w5);
        vk2Var.setDrawUnchecked(true);
        vk2Var.setDrawBackgroundAsArc(10);
        addView(vk2Var);
        vk2Var.a(false, false);
        vk2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(an.M(20.0f));
        hrd.O(radioButton, i3, fqd.y5, bqdVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        j4b j4bVar = this.e;
        j4b j4bVar2 = this.d;
        if (charSequence == null) {
            j4bVar2.setTranslationY(0.0f);
            j4bVar.setVisibility(8);
        } else {
            j4bVar2.setTranslationY(an.M(-9.0f));
            j4bVar.setTranslationY(an.M(12.0f));
            j4bVar.l(charSequence, false);
            j4bVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        je0 je0Var = this.b;
        je0Var.p(chat);
        int M = an.M(xg2.c0(chat) ? 12.0f : 20.0f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(chat, je0Var);
        String str = chat.title;
        j4b j4bVar = this.d;
        j4bVar.l(w50.f(j4bVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = xg2.V(chat);
            if (i >= 1) {
                H = oo6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = oo6.M0(V ? 2131751313 : 2131754872, null);
            }
        } else {
            H = (!xg2.T(chat) || chat.megagroup) ? i >= 1 ? oo6.H(',', "Members", i - 1) : chat.has_geo ? oo6.M0(2131748281, null) : !xg2.t0(chat) ? oo6.M0(2131748280, null).toLowerCase() : oo6.M0(2131748277, null).toLowerCase() : i >= 1 ? oo6.H(',', "Subscribers", i - 1) : !xg2.t0(chat) ? oo6.M0(2131752258, null).toLowerCase() : oo6.M0(2131752247, null).toLowerCase();
        }
        setSubtitle(H);
        hrd.W(this.e, zArr[0] ? fqd.h5 : fqd.l5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        vk2 vk2Var = this.f;
        if (!z) {
            vk2Var.animate().cancel();
            vk2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(vk2Var.getAlpha() - f) > 0.1d) {
            vk2Var.animate().cancel();
            vk2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        vk2 vk2Var = this.f;
        if (vk2Var.getVisibility() == 0) {
            vk2Var.a(z, z2);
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
        bqd bqdVar = this.a;
        j4b j4bVar = this.d;
        j4b j4bVar2 = this.e;
        je0 je0Var = this.b;
        if (i == 4) {
            j4bVar.l(oo6.M0(2131743978, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(j4bVar2, oo6.a0(null, null, 2131743974, nee.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(oo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(oo6.M0(2131743979, null)));
            }
            hrd.W(j4bVar2, fqd.h5, bqdVar);
            je0Var.f(7);
            je0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            j4bVar.l(oo6.M0(2131743980, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(j4bVar2, oo6.a0(null, null, 2131743974, nee.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(oo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(oo6.M0(2131743979, null)));
            }
            hrd.W(j4bVar2, fqd.h5, bqdVar);
            je0Var.f(4);
            je0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            j4bVar.l(oo6.M0(2131743982, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(j4bVar2, nee.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(oo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(oo6.M0(2131743981, null)));
            }
            hrd.W(j4bVar2, fqd.h5, bqdVar);
            je0Var.f(15);
            je0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            j4bVar.l(oo6.M0(2131743970, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(w50.f(j4bVar2, nee.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(oo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(oo6.M0(2131743969, null)));
            }
            hrd.W(j4bVar2, fqd.h5, bqdVar);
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
        int i = (oo6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(hyg.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = oo6.a0;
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
        this.d.setLayoutParams(hyg.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = oo6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(hyg.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(hyg.d(24, 24.0f, (oo6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(hyg.d(22, 22.0f, (oo6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        gr2 gr2Var = new gr2(2, drawable);
        drawable.setBounds(0, an.M(1.0f), an.M(11.0f), an.M(12.0f));
        spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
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
            int u0 = fqd.u0(fqd.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (oo6.a0) {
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
        vk2 vk2Var = this.f;
        if (vk2Var != null) {
            try {
                if (vk2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? vk2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? vk2Var.a.q : radioButton.f);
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
        float M = oo6.a0 ? an.M(31.0f) : getMeasuredWidth() - an.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = oo6.a0 ? -1.0f : 1.0f;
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
        this.J.setColor(fqd.q1(0.3f, fqd.u0(fqd.A6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        j4b j4bVar = this.d;
        if (z) {
            j4bVar.setTypeface(an.o());
            j4bVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            j4bVar.setTypeface(an.o());
            j4bVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            j4bVar.setTypeface(null);
            j4bVar.setTranslationX((-an.M(52.0f)) * (oo6.a0 ? -1 : 1));
            j4bVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? fqd.fk : fqd.v5, fqd.d7, fqd.w5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        je0 je0Var = this.b;
        je0Var.q(user);
        int M = an.M(20.0f);
        vg0 vg0Var = this.c;
        vg0Var.setRoundRadius(M);
        vg0Var.g(user, je0Var);
        String r = nee.r(user);
        j4b j4bVar = this.d;
        j4bVar.l(w50.f(j4bVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        bqd bqdVar = this.a;
        j4b j4bVar2 = this.e;
        if (z) {
            setSubtitle(oo6.M0(2131742794, null));
            hrd.W(j4bVar2, fqd.l5, bqdVar);
        } else {
            setSubtitle(oo6.d0(aee.w0, user, zArr, null));
            hrd.W(j4bVar2, zArr[0] ? fqd.h5 : fqd.l5, bqdVar);
        }
        int i = this.s ? 0 : 8;
        vk2 vk2Var = this.f;
        vk2Var.setVisibility(i);
        vk2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(fqd.q1(0.3f, fqd.u0(fqd.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
