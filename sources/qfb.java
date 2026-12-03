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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class qfb extends FrameLayout implements otb {
    public boolean E;
    private Path F;
    public Paint G;
    public final rtb a;
    public final oc0 b;
    public final af0 c;
    public final tra d;
    public final tra e;
    public final di2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public qfb(Context context, rtb rtbVar) {
        super(context);
        oc0 oc0Var = new oc0((rtb) null);
        this.b = oc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = rtbVar;
        oc0Var.r = ol.M(40.0f);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(20.0f));
        addView(af0Var);
        tra traVar = new tra(context);
        this.d = traVar;
        traVar.setTypeface(ol.o());
        traVar.setTextSize(16);
        int i = wtb.j5;
        uub.W(traVar, i, rtbVar);
        traVar.setGravity(of6.a0 ? 5 : 3);
        ds7.i(traVar);
        addView(traVar);
        tra traVar2 = new tra(context);
        this.e = traVar2;
        traVar2.setTextSize(14);
        uub.W(traVar2, i, rtbVar);
        traVar2.setGravity(of6.a0 ? 5 : 3);
        ds7.i(traVar2);
        addView(traVar2);
        di2 di2Var = new di2(21, rtbVar, context);
        this.f = di2Var;
        int i2 = wtb.B5;
        int i3 = wtb.j7;
        di2Var.b(i2, i3, wtb.C5);
        di2Var.setDrawUnchecked(true);
        di2Var.setDrawBackgroundAsArc(10);
        addView(di2Var);
        di2Var.a(false, false);
        di2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(ol.M(20.0f));
        uub.O(radioButton, i3, wtb.E5, rtbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        tra traVar = this.e;
        tra traVar2 = this.d;
        if (charSequence == null) {
            traVar2.setTranslationY(0.0f);
            traVar.setVisibility(8);
        } else {
            traVar2.setTranslationY(ol.M(-9.0f));
            traVar.setTranslationY(ol.M(12.0f));
            traVar.l(charSequence, false);
            traVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        oc0 oc0Var = this.b;
        oc0Var.p(chat);
        int M = ol.M(ne2.c0(chat) ? 12.0f : 20.0f);
        af0 af0Var = this.c;
        af0Var.setRoundRadius(M);
        af0Var.g(chat, oc0Var);
        String str = chat.title;
        tra traVar = this.d;
        traVar.l(z00.f(traVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = ne2.V(chat);
            if (i >= 1) {
                H = of6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = of6.M0(V ? 2131751347 : 2131754872, null);
            }
        } else {
            H = (!ne2.T(chat) || chat.megagroup) ? i >= 1 ? of6.H(',', "Members", i - 1) : chat.has_geo ? of6.M0(2131748385, null) : !ne2.t0(chat) ? of6.M0(2131748384, null).toLowerCase() : of6.M0(2131748381, null).toLowerCase() : i >= 1 ? of6.H(',', "Subscribers", i - 1) : !ne2.t0(chat) ? of6.M0(2131752291, null).toLowerCase() : of6.M0(2131752280, null).toLowerCase();
        }
        setSubtitle(H);
        uub.W(this.e, zArr[0] ? wtb.n5 : wtb.r5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        di2 di2Var = this.f;
        if (!z) {
            di2Var.animate().cancel();
            di2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(di2Var.getAlpha() - f) > 0.1d) {
            di2Var.animate().cancel();
            di2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.f;
        if (di2Var.getVisibility() == 0) {
            di2Var.a(z, z2);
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
        rtb rtbVar = this.a;
        tra traVar = this.d;
        tra traVar2 = this.e;
        oc0 oc0Var = this.b;
        if (i == 4) {
            traVar.l(of6.M0(2131744168, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(z00.f(traVar2, of6.a0(null, null, 2131744164, lhc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(of6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(of6.M0(2131744169, null)));
            }
            uub.W(traVar2, wtb.n5, rtbVar);
            oc0Var.f(7);
            oc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            traVar.l(of6.M0(2131744170, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(z00.f(traVar2, of6.a0(null, null, 2131744164, lhc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(of6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(of6.M0(2131744169, null)));
            }
            uub.W(traVar2, wtb.n5, rtbVar);
            oc0Var.f(4);
            oc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            traVar.l(of6.M0(2131744172, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(z00.f(traVar2, lhc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(of6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(of6.M0(2131744171, null)));
            }
            uub.W(traVar2, wtb.n5, rtbVar);
            oc0Var.f(15);
            oc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            traVar.l(of6.M0(2131744160, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(z00.f(traVar2, lhc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(of6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(of6.M0(2131744159, null)));
            }
            uub.W(traVar2, wtb.n5, rtbVar);
            oc0Var.f(6);
            oc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        af0 af0Var = this.c;
        af0Var.setImageDrawable(oc0Var);
        af0Var.setRoundRadius(ol.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (of6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(sye.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = of6.a0;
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
        this.d.setLayoutParams(sye.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = of6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(sye.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(sye.d(24, 24.0f, (of6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(sye.d(22, 22.0f, (of6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        mo2 mo2Var = new mo2(2, drawable);
        drawable.setBounds(0, ol.M(1.0f), ol.M(11.0f), ol.M(12.0f));
        spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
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
            int v0 = wtb.v0(wtb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (of6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - ol.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(ol.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        di2 di2Var = this.f;
        if (di2Var != null) {
            try {
                if (di2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? di2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? di2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.F;
        if (path == null) {
            this.F = new Path();
        } else {
            path.rewind();
        }
        float M = of6.a0 ? ol.M(31.0f) : getMeasuredWidth() - ol.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = of6.a0 ? -1.0f : 1.0f;
        this.F.moveTo(M, measuredHeight - ol.M(6.0f));
        this.F.lineTo((f * ol.M(6.0f)) + M, measuredHeight);
        this.F.lineTo(M, measuredHeight + ol.M(6.0f));
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.G.setStrokeCap(Paint.Cap.ROUND);
        }
        this.G.setStrokeWidth(ol.O(1.86f));
        this.G.setColor(wtb.p1(0.3f, wtb.v0(wtb.G6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        tra traVar = this.d;
        if (z) {
            traVar.setTypeface(ol.o());
            traVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            traVar.setTypeface(ol.o());
            traVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            traVar.setTypeface(null);
            traVar.setTranslationX((-ol.M(52.0f)) * (of6.a0 ? -1 : 1));
            traVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? wtb.nk : wtb.B5, wtb.j7, wtb.C5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        oc0 oc0Var = this.b;
        oc0Var.q(user);
        int M = ol.M(20.0f);
        af0 af0Var = this.c;
        af0Var.setRoundRadius(M);
        af0Var.g(user, oc0Var);
        String r = lhc.r(user);
        tra traVar = this.d;
        traVar.l(z00.f(traVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        rtb rtbVar = this.a;
        tra traVar2 = this.e;
        if (z) {
            setSubtitle(of6.M0(2131742987, null));
            uub.W(traVar2, wtb.r5, rtbVar);
        } else {
            setSubtitle(of6.d0(xgc.t0, user, zArr, null));
            uub.W(traVar2, zArr[0] ? wtb.n5 : wtb.r5, rtbVar);
        }
        int i = this.s ? 0 : 8;
        di2 di2Var = this.f;
        di2Var.setVisibility(i);
        di2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // otb
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(wtb.p1(0.3f, wtb.v0(wtb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
