// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class dw9 extends FrameLayout implements fq7 {
    public static bf L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final ave c;
    public final b78 d;
    public final xc e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public bn0 w;
    public en0 x;
    public final Paint y;

    public dw9(Context context, e eVar, int i, long j, ave aveVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = aveVar;
        this.H = j;
        b69.n(aveVar);
        b78 b78Var = new b78(this, context, aveVar, (byte) 4);
        this.d = b78Var;
        b78Var.setPadding(pm.M(5.66f), 0, pm.M(5.66f), 0);
        b78Var.setClipToPadding(false);
        h66 h66Var = new h66();
        h66Var.i1(0);
        b78Var.setLayoutManager(h66Var);
        xc xcVar = new xc(this, (byte) 22);
        this.e = xcVar;
        b78Var.setAdapter(xcVar);
        b78Var.setOverScrollMode(2);
        addView(b78Var, f2i.c(-1.0f, -1));
        b78Var.setOnItemClickListener(new on8(this, i, eVar, (byte) 1));
        b78Var.setOnItemLongClickListener(new po((Object) this, i, (Object) eVar, (Object) aveVar, (byte) 9));
        yv9 yv9Var = new yv9();
        yv9Var.o(q33.h);
        yv9Var.n(320L);
        b78Var.setItemAnimator(yv9Var);
        ut6.e0(i).c1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, zpc zpcVar, ave aveVar) {
        SpannableString spannableString;
        e R = LaunchActivity.R();
        Activity X = pm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = R != null && (R.getFragmentView() instanceof gla) && ((gla) R.getFragmentView()).J() > pm.M(20.0f);
        bf[] bfVarArr = new bf[1];
        ?? gfVar = z ? new gf(0, aveVar, context) : new AlertDialog$Builder(0, aveVar, context);
        String N1 = rd7.w1(i).N1(zpcVar);
        a69 e = a69.e(zpcVar);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(pm.M(20.0f));
        if (TextUtils.isEmpty(e.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new pn(e.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = lw3.m(e.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) md6.M0(TextUtils.isEmpty(N1) ? 2131745410 : 2131745398, null));
        bf bfVar = gfVar.a;
        bfVar.V = append;
        final k51 k51Var = new k51(context, aveVar);
        k51Var.setOnEditorActionListener(new zv9(k51Var, i, zpcVar, bfVarArr, currentFocus));
        ut6.e0(i).P(pm.H0(), true);
        k51Var.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        k51Var.setText(N1);
        int i2 = eve.d5;
        fwe.X(k51Var, i2, aveVar);
        fwe.l(k51Var, 34, eve.Gi, aveVar);
        k51Var.setHintText(md6.M0(2131745411, null));
        k51Var.setSingleLine(true);
        k51Var.setFocusable(true);
        k51Var.setInputType(TLObject.FLAG_14);
        fwe.F(k51Var, eve.e6, eve.f6, eve.j7, aveVar);
        byte b2 = 6;
        k51Var.setImeOptions(6);
        k51Var.setBackgroundDrawable(null);
        k51Var.setPadding(0, 0, pm.M(42.0f), 0);
        LinearLayout j = s98.j(context, 1);
        TextView textView = new TextView(context);
        fwe.X(textView, i2, aveVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(md6.M0(2131745409, null));
        j.addView(textView, f2i.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(k51Var, f2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        gfVar.n(j);
        bfVar.a = pm.M(292.0f);
        gfVar.j(md6.M0(2131745475, null), new xg((Object) k51Var, i, (Object) zpcVar, (byte) 15));
        gfVar.g(md6.M0(2131752532, null), new bl9((byte) 25));
        if (z) {
            L = bfVar;
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new i51(currentFocus, (byte) 3));
            final byte b3 = 1;
            L.setOnShowListener(new DialogInterface.OnShowListener() { // from class: wv9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b3;
                    k51 k51Var2 = k51Var;
                    switch (b4) {
                        case 0:
                            k51Var2.requestFocus();
                            pm.J3(k51Var2);
                            break;
                        default:
                            k51Var2.requestFocus();
                            pm.J3(k51Var2);
                            break;
                    }
                }
            });
            L.r(250L);
        } else {
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new vc8(k51Var, b2));
            bfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: wv9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b;
                    k51 k51Var2 = k51Var;
                    switch (b4) {
                        case 0:
                            k51Var2.requestFocus();
                            pm.J3(k51Var2);
                            break;
                        default:
                            k51Var2.requestFocus();
                            pm.J3(k51Var2);
                            break;
                    }
                }
            });
            bfVarArr[0].show();
        }
        bfVarArr[0].n0 = false;
        k51Var.setSelection(k51Var.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(bn0 bn0Var, en0 en0Var) {
        this.w = bn0Var;
        this.x = en0Var;
        float O = pm.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            zm0 c = bn0Var.c(linearLayout, null, false);
            c.q(n3h.p(this.c));
            c.t(pm.M(9.0f), pm.M(15.0f), pm.M(15.0f), pm.M(9.0f));
            c.v(pm.M(5.0f));
            c.r(pm.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
                return;
            }
            return;
        }
        if (i == jq7.r4) {
            invalidate();
            pm.e0(this.d, new rn0((byte) 12));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.I < 0.5f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        LinearLayout linearLayout;
        if (view != this.d || (linearLayout = this.f) == null) {
            return super.drawChild(canvas, view, j);
        }
        if (linearLayout.getAlpha() >= 1.0f) {
            return false;
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - this.f.getAlpha()) * 255.0f), 31);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e(a69 a69Var, boolean z) {
        xc xcVar = this.e;
        if (a69Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            xcVar.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            aw9 aw9Var = (aw9) arrayList.get(i);
            long j = a69Var.h;
            a69 a69Var2 = aw9Var.a;
            long j2 = a69Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(a69Var2);
                }
                xcVar.f();
                this.d.B0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(a69 a69Var);

    public final void g(boolean z) {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            this.K = null;
            valueAnimator.cancel();
        }
        if (z) {
            setVisibility(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z ? 1.0f : 0.0f);
        this.K = ofFloat;
        byte b = 26;
        ofFloat.addUpdateListener(new ds8(this, b));
        this.K.setInterpolator(q33.h);
        this.K.setDuration(320L);
        this.K.addListener(new ph4(this, z, b));
        this.K.start();
    }

    public int getCurrentHeight() {
        return (int) (getMeasuredHeight() * this.I);
    }

    public void h(boolean z) {
        boolean z2;
        int i;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.r;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        int i2 = this.a;
        rd7 w1 = rd7.w1(i2);
        long j = this.H;
        xod L1 = w1.L1(j, false);
        if (L1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < L1.tags.size()) {
                atc atcVar = L1.tags.get(i3);
                a69 e = a69.e(atcVar.reaction);
                xod xodVar = L1;
                if (hashSet.contains(Long.valueOf(e.h)) || (j != 0 && atcVar.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = atcVar.count;
                    String N1 = j != 0 ? w1.N1(atcVar.reaction) : atcVar.title;
                    aw9 aw9Var = new aw9();
                    aw9Var.a = e;
                    aw9Var.b = i4;
                    aw9Var.c = N1;
                    aw9Var.d = N1 == null ? -233 : N1.hashCode();
                    i = i3;
                    if (aw9Var.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(aw9Var);
                    hashSet.add(Long.valueOf(e.h));
                }
                i3 = i + 1;
                L1 = xodVar;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        xc xcVar = this.e;
        if (z) {
            vp7.a(new bi4(this, (byte) 2), true).c(xcVar);
        } else {
            xcVar.f();
        }
        boolean p = yhf.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new vf9(this, (byte) 21)).start();
                    return;
                } else {
                    linearLayout.setAlpha(1.0f);
                    this.f.setVisibility(0);
                    return;
                }
            }
            return;
        }
        if (this.f == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.f = linearLayout2;
            linearLayout2.setOnClickListener(new cl8(this, (byte) 23));
            this.f.setOrientation(0);
            bai.b(this.f, 0.03f, 1.25f);
            xv9 xv9Var = new xv9(this, getContext());
            int i5 = eve.i6;
            ave aveVar = this.c;
            fwe.X(xv9Var, i5, aveVar);
            xv9Var.setTextSize(1, 12.0f);
            xv9Var.setTypeface(pm.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = eve.Rc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            jm2 jm2Var = new jm2(0, mutate);
            jm2Var.s = 0.0f;
            jm2Var.r = 0.0f;
            jm2Var.L = 0.94f;
            jm2Var.M = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(jm2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.M0(2131754374, null));
            xv9Var.setText(spannableStringBuilder);
            xv9Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(9.0f), pm.M(4.0f));
            TextView textView = new TextView(getContext());
            fwe.X(textView, i5, aveVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(pm.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(md6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            jm2 jm2Var2 = new jm2(0, mutate2);
            jm2Var2.L = 0.76f;
            jm2Var2.M = 0.76f;
            jm2Var2.r = -pm.M(1.0f);
            jm2Var2.s = pm.M(1.0f);
            spannableString2.setSpan(jm2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(pm.M(5.66f), pm.M(4.0f), pm.M(9.0f), pm.M(4.0f));
            this.f.addView(xv9Var, f2i.r(-2, -2, 16));
            this.f.addView(textView, f2i.r(-2, -2, 16));
            this.f.setPadding(pm.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, f2i.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
        }
        if (z) {
            return;
        }
        this.f.setVisibility(0);
        this.f.setAlpha(0.0f);
        this.f.animate().alpha(1.0f).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        jq7.f(i).b(this, jq7.n3);
        jq7.f(i).b(this, jq7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        jq7.f(i).n(this, jq7.n3);
        jq7.f(i).n(this, jq7.r4);
    }

    public void setShown(float f) {
        this.I = f;
        b78 b78Var = this.d;
        b78Var.setPivotX(b78Var.getWidth() / 2.0f);
        b78Var.setPivotY(0.0f);
        b78Var.setScaleX(pm.V1(0.8f, 1.0f, f));
        b78Var.setScaleY(pm.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
