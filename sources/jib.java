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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jib extends FrameLayout implements fwb {
    public boolean E;
    private Path F;
    public Paint G;
    public final iwb a;
    public final zc0 b;
    public final lf0 c;
    public final qua d;
    public final qua e;
    public final mi2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public jib(Context context, iwb iwbVar) {
        super(context);
        zc0 zc0Var = new zc0((iwb) null);
        this.b = zc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = iwbVar;
        zc0Var.r = bm.M(40.0f);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(20.0f));
        addView(lf0Var);
        qua quaVar = new qua(context);
        this.d = quaVar;
        quaVar.setTypeface(bm.o());
        quaVar.setTextSize(16);
        int i = nwb.j5;
        lxb.W(quaVar, i, iwbVar);
        quaVar.setGravity(kh6.a0 ? 5 : 3);
        dv7.i(quaVar);
        addView(quaVar);
        qua quaVar2 = new qua(context);
        this.e = quaVar2;
        quaVar2.setTextSize(14);
        lxb.W(quaVar2, i, iwbVar);
        quaVar2.setGravity(kh6.a0 ? 5 : 3);
        dv7.i(quaVar2);
        addView(quaVar2);
        mi2 mi2Var = new mi2(21, iwbVar, context);
        this.f = mi2Var;
        int i2 = nwb.B5;
        int i3 = nwb.j7;
        mi2Var.b(i2, i3, nwb.C5);
        mi2Var.setDrawUnchecked(true);
        mi2Var.setDrawBackgroundAsArc(10);
        addView(mi2Var);
        mi2Var.a(false, false);
        mi2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(bm.M(20.0f));
        lxb.O(radioButton, i3, nwb.E5, iwbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        qua quaVar = this.e;
        qua quaVar2 = this.d;
        if (charSequence == null) {
            quaVar2.setTranslationY(0.0f);
            quaVar.setVisibility(8);
        } else {
            quaVar2.setTranslationY(bm.M(-9.0f));
            quaVar.setTranslationY(bm.M(12.0f));
            quaVar.l(charSequence, false);
            quaVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        zc0 zc0Var = this.b;
        zc0Var.p(chat);
        int M = bm.M(we2.c0(chat) ? 12.0f : 20.0f);
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M);
        lf0Var.g(chat, zc0Var);
        String str = chat.title;
        qua quaVar = this.d;
        quaVar.l(k10.f(quaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = we2.V(chat);
            if (i >= 1) {
                H = kh6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = kh6.M0(V ? 2131751348 : 2131754872, null);
            }
        } else {
            H = (!we2.T(chat) || chat.megagroup) ? i >= 1 ? kh6.H(',', "Members", i - 1) : chat.has_geo ? kh6.M0(2131748377, null) : !we2.t0(chat) ? kh6.M0(2131748376, null).toLowerCase() : kh6.M0(2131748373, null).toLowerCase() : i >= 1 ? kh6.H(',', "Subscribers", i - 1) : !we2.t0(chat) ? kh6.M0(2131752292, null).toLowerCase() : kh6.M0(2131752281, null).toLowerCase();
        }
        setSubtitle(H);
        lxb.W(this.e, zArr[0] ? nwb.n5 : nwb.r5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        mi2 mi2Var = this.f;
        if (!z) {
            mi2Var.animate().cancel();
            mi2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(mi2Var.getAlpha() - f) > 0.1d) {
            mi2Var.animate().cancel();
            mi2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        mi2 mi2Var = this.f;
        if (mi2Var.getVisibility() == 0) {
            mi2Var.a(z, z2);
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
        setWillNotDraw(!this.E && (this.s || !this.r));
    }

    public final void e(int i, int i2, TLRPC.User user) {
        iwb iwbVar = this.a;
        qua quaVar = this.d;
        qua quaVar2 = this.e;
        zc0 zc0Var = this.b;
        if (i == 4) {
            quaVar.l(kh6.M0(2131744115, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(k10.f(quaVar2, kh6.a0(null, null, 2131744111, bkc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(kh6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(kh6.M0(2131744116, null)));
            }
            lxb.W(quaVar2, nwb.n5, iwbVar);
            zc0Var.f(7);
            zc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            quaVar.l(kh6.M0(2131744117, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(k10.f(quaVar2, kh6.a0(null, null, 2131744111, bkc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(kh6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(kh6.M0(2131744116, null)));
            }
            lxb.W(quaVar2, nwb.n5, iwbVar);
            zc0Var.f(4);
            zc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            quaVar.l(kh6.M0(2131744119, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(k10.f(quaVar2, bkc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(kh6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(kh6.M0(2131744118, null)));
            }
            lxb.W(quaVar2, nwb.n5, iwbVar);
            zc0Var.f(15);
            zc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            quaVar.l(kh6.M0(2131744107, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(k10.f(quaVar2, bkc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(kh6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(kh6.M0(2131744106, null)));
            }
            lxb.W(quaVar2, nwb.n5, iwbVar);
            zc0Var.f(6);
            zc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        lf0 lf0Var = this.c;
        lf0Var.setImageDrawable(zc0Var);
        lf0Var.setRoundRadius(bm.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (kh6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(k1f.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = kh6.a0;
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
        this.d.setLayoutParams(k1f.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = kh6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(k1f.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(k1f.d(24, 24.0f, (kh6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(k1f.d(22, 22.0f, (kh6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        wo2 wo2Var = new wo2(2, drawable);
        drawable.setBounds(0, bm.M(1.0f), bm.M(11.0f), bm.M(12.0f));
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.E) {
            int w0 = nwb.w0(nwb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(w0);
            if (kh6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(bm.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.F;
        if (path == null || (paint = this.G) == null || this.s || !this.r || !this.w) {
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
        mi2 mi2Var = this.f;
        if (mi2Var != null) {
            try {
                if (mi2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? mi2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? mi2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.F;
        if (path == null) {
            this.F = new Path();
        } else {
            path.rewind();
        }
        float M = kh6.a0 ? bm.M(31.0f) : getMeasuredWidth() - bm.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = kh6.a0 ? -1.0f : 1.0f;
        this.F.moveTo(M, measuredHeight - bm.M(6.0f));
        this.F.lineTo((f * bm.M(6.0f)) + M, measuredHeight);
        this.F.lineTo(M, measuredHeight + bm.M(6.0f));
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.G.setStrokeCap(Paint.Cap.ROUND);
        }
        this.G.setStrokeWidth(bm.O(1.86f));
        this.G.setColor(nwb.r1(0.3f, nwb.w0(nwb.G6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        qua quaVar = this.d;
        if (z) {
            quaVar.setTypeface(bm.o());
            quaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            quaVar.setTypeface(bm.o());
            quaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            quaVar.setTypeface(null);
            quaVar.setTranslationX((-bm.M(52.0f)) * (kh6.a0 ? -1 : 1));
            quaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? nwb.lk : nwb.B5, nwb.j7, nwb.C5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        zc0 zc0Var = this.b;
        zc0Var.q(user);
        int M = bm.M(20.0f);
        lf0 lf0Var = this.c;
        lf0Var.setRoundRadius(M);
        lf0Var.g(user, zc0Var);
        String r = bkc.r(user);
        qua quaVar = this.d;
        quaVar.l(k10.f(quaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        iwb iwbVar = this.a;
        qua quaVar2 = this.e;
        if (z) {
            setSubtitle(kh6.M0(2131742934, null));
            lxb.W(quaVar2, nwb.r5, iwbVar);
        } else {
            setSubtitle(kh6.d0(njc.t0, user, zArr, null));
            lxb.W(quaVar2, zArr[0] ? nwb.n5 : nwb.r5, iwbVar);
        }
        int i = this.s ? 0 : 8;
        mi2 mi2Var = this.f;
        mi2Var.setVisibility(i);
        mi2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // fwb
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(nwb.r1(0.3f, nwb.w0(nwb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
