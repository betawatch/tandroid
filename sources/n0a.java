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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class n0a extends FrameLayout implements ss7 {
    public static bf L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final wue c;
    public final u98 d;
    public final xc e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public en0 w;
    public hn0 x;
    public final Paint y;

    public n0a(Context context, e eVar, int i, long j, wue wueVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = wueVar;
        this.H = j;
        q99.n(wueVar);
        u98 u98Var = new u98(this, context, wueVar, (byte) 4);
        this.d = u98Var;
        u98Var.setPadding(pm.M(5.66f), 0, pm.M(5.66f), 0);
        u98Var.setClipToPadding(false);
        l86 l86Var = new l86();
        l86Var.i1(0);
        u98Var.setLayoutManager(l86Var);
        xc xcVar = new xc(this, (byte) 19);
        this.e = xcVar;
        u98Var.setAdapter(xcVar);
        u98Var.setOverScrollMode(2);
        addView(u98Var, g2i.c(-1.0f, -1));
        u98Var.setOnItemClickListener(new oq8(this, i, eVar, (byte) 1));
        u98Var.setOnItemLongClickListener(new po((Object) this, i, (Object) eVar, (Object) wueVar, (byte) 9));
        i0a i0aVar = new i0a();
        i0aVar.o(t43.h);
        i0aVar.n(320L);
        u98Var.setItemAnimator(i0aVar);
        cw6.e0(i).c1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, qqc qqcVar, wue wueVar) {
        SpannableString spannableString;
        e R = LaunchActivity.R();
        Activity X = pm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = R != null && (R.getFragmentView() instanceof cqa) && ((cqa) R.getFragmentView()).J() > pm.M(20.0f);
        bf[] bfVarArr = new bf[1];
        ?? gfVar = z ? new gf(0, wueVar, context) : new AlertDialog$Builder(0, wueVar, context);
        String N1 = gg7.w1(i).N1(qqcVar);
        p99 e = p99.e(qqcVar);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(pm.M(20.0f));
        if (TextUtils.isEmpty(e.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new pn(e.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = wx3.m(e.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) rf6.M0(TextUtils.isEmpty(N1) ? 2131745410 : 2131745398, null));
        bf bfVar = gfVar.a;
        bfVar.V = append;
        final q51 q51Var = new q51(context, wueVar);
        q51Var.setOnEditorActionListener(new j0a(q51Var, i, qqcVar, bfVarArr, currentFocus));
        cw6.e0(i).P(pm.H0(), true);
        q51Var.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        q51Var.setText(N1);
        int i2 = ave.d5;
        bwe.X(q51Var, i2, wueVar);
        bwe.l(q51Var, 34, ave.Gi, wueVar);
        q51Var.setHintText(rf6.M0(2131745411, null));
        q51Var.setSingleLine(true);
        q51Var.setFocusable(true);
        q51Var.setInputType(TLObject.FLAG_14);
        bwe.F(q51Var, ave.e6, ave.f6, ave.j7, wueVar);
        byte b2 = 6;
        q51Var.setImeOptions(6);
        q51Var.setBackgroundDrawable(null);
        q51Var.setPadding(0, 0, pm.M(42.0f), 0);
        LinearLayout j = dd8.j(context, 1);
        TextView textView = new TextView(context);
        bwe.X(textView, i2, wueVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0(2131745409, null));
        j.addView(textView, g2i.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(q51Var, g2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        gfVar.n(j);
        bfVar.a = pm.M(292.0f);
        gfVar.j(rf6.M0(2131745475, null), new ug((Object) q51Var, i, (Object) qqcVar, (byte) 15));
        gfVar.g(rf6.M0(2131752532, null), new gp9((byte) 25));
        if (z) {
            L = bfVar;
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new o51(currentFocus, (byte) 3));
            final byte b3 = 1;
            L.setOnShowListener(new DialogInterface.OnShowListener() { // from class: g0a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b3;
                    q51 q51Var2 = q51Var;
                    switch (b4) {
                        case 0:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            break;
                        default:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            break;
                    }
                }
            });
            L.r(250L);
        } else {
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new of8(q51Var, b2));
            bfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: g0a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b4 = b;
                    q51 q51Var2 = q51Var;
                    switch (b4) {
                        case 0:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            break;
                        default:
                            q51Var2.requestFocus();
                            pm.J3(q51Var2);
                            break;
                    }
                }
            });
            bfVarArr[0].show();
        }
        bfVarArr[0].n0 = false;
        q51Var.setSelection(q51Var.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(en0 en0Var, hn0 hn0Var) {
        this.w = en0Var;
        this.x = hn0Var;
        float O = pm.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            cn0 c = en0Var.c(linearLayout, null, false);
            c.q(u3h.p(this.c));
            c.t(pm.M(9.0f), pm.M(15.0f), pm.M(15.0f), pm.M(9.0f));
            c.v(pm.M(5.0f));
            c.r(pm.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
                return;
            }
            return;
        }
        if (i == ws7.r4) {
            invalidate();
            pm.e0(this.d, new un0((byte) 12));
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

    public final void e(p99 p99Var, boolean z) {
        xc xcVar = this.e;
        if (p99Var == null) {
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
            k0a k0aVar = (k0a) arrayList.get(i);
            long j = p99Var.h;
            p99 p99Var2 = k0aVar.a;
            long j2 = p99Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(p99Var2);
                }
                xcVar.f();
                this.d.B0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(p99 p99Var);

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
        ofFloat.addUpdateListener(new gv8(this, b));
        this.K.setInterpolator(t43.h);
        this.K.setDuration(320L);
        this.K.addListener(new ij4(this, z, b));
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
        gg7 w1 = gg7.w1(i2);
        long j = this.H;
        sod L1 = w1.L1(j, false);
        if (L1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < L1.tags.size()) {
                dtc dtcVar = L1.tags.get(i3);
                p99 e = p99.e(dtcVar.reaction);
                sod sodVar = L1;
                if (hashSet.contains(Long.valueOf(e.h)) || (j != 0 && dtcVar.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = dtcVar.count;
                    String N1 = j != 0 ? w1.N1(dtcVar.reaction) : dtcVar.title;
                    k0a k0aVar = new k0a();
                    k0aVar.a = e;
                    k0aVar.b = i4;
                    k0aVar.c = N1;
                    k0aVar.d = N1 == null ? -233 : N1.hashCode();
                    i = i3;
                    if (k0aVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(k0aVar);
                    hashSet.add(Long.valueOf(e.h));
                }
                i3 = i + 1;
                L1 = sodVar;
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
            f48.a(new vj4(this, (byte) 2), true).c(xcVar);
        } else {
            xcVar.f();
        }
        boolean p = zhf.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new jj9(this, (byte) 22)).start();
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
            linearLayout2.setOnClickListener(new bo8(this, (byte) 23));
            this.f.setOrientation(0);
            u8i.b(this.f, 0.03f, 1.25f);
            h0a h0aVar = new h0a(this, getContext());
            int i5 = ave.i6;
            wue wueVar = this.c;
            bwe.X(h0aVar, i5, wueVar);
            h0aVar.setTextSize(1, 12.0f);
            h0aVar.setTypeface(pm.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = ave.Rc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            fn2 fn2Var = new fn2(0, mutate);
            fn2Var.s = 0.0f;
            fn2Var.r = 0.0f;
            fn2Var.L = 0.94f;
            fn2Var.M = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(fn2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131754374, null));
            h0aVar.setText(spannableStringBuilder);
            h0aVar.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(9.0f), pm.M(4.0f));
            TextView textView = new TextView(getContext());
            bwe.X(textView, i5, wueVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(pm.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            fn2 fn2Var2 = new fn2(0, mutate2);
            fn2Var2.L = 0.76f;
            fn2Var2.M = 0.76f;
            fn2Var2.r = -pm.M(1.0f);
            fn2Var2.s = pm.M(1.0f);
            spannableString2.setSpan(fn2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(pm.M(5.66f), pm.M(4.0f), pm.M(9.0f), pm.M(4.0f));
            this.f.addView(h0aVar, g2i.r(-2, -2, 16));
            this.f.addView(textView, g2i.r(-2, -2, 16));
            this.f.setPadding(pm.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, g2i.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        ws7.f(i).b(this, ws7.n3);
        ws7.f(i).b(this, ws7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ws7.f(i).n(this, ws7.n3);
        ws7.f(i).n(this, ws7.r4);
    }

    public void setShown(float f) {
        this.I = f;
        u98 u98Var = this.d;
        u98Var.setPivotX(u98Var.getWidth() / 2.0f);
        u98Var.setPivotY(0.0f);
        u98Var.setScaleX(pm.V1(0.8f, 1.0f, f));
        u98Var.setScaleY(pm.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
