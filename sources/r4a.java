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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class r4a extends FrameLayout implements uv7 {
    public static ze L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final wie c;
    public final sc8 d;
    public final vc e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public kn0 w;
    public nn0 x;
    public final Paint y;

    public r4a(Context context, e eVar, int i, long j, wie wieVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = wieVar;
        this.H = j;
        jd9.n(wieVar);
        sc8 sc8Var = new sc8(this, context, wieVar, (byte) 3);
        this.d = sc8Var;
        sc8Var.setPadding(nm.M(5.66f), 0, nm.M(5.66f), 0);
        sc8Var.setClipToPadding(false);
        tb6 tb6Var = new tb6();
        tb6Var.i1(0);
        sc8Var.setLayoutManager(tb6Var);
        vc vcVar = new vc(this, (byte) 17);
        this.e = vcVar;
        sc8Var.setAdapter(vcVar);
        sc8Var.setOverScrollMode(2);
        addView(sc8Var, nqh.c(-1.0f, -1));
        sc8Var.setOnItemClickListener(new rt8(this, i, eVar, (byte) 1));
        sc8Var.setOnItemLongClickListener(new no((Object) this, i, (Object) eVar, (Object) wieVar, (byte) 9));
        l4a l4aVar = new l4a();
        l4aVar.o(h63.h);
        l4aVar.n(320L);
        sc8Var.setItemAnimator(l4aVar);
        sy6.e0(i).c1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, wie wieVar) {
        SpannableString spannableString;
        e R = LaunchActivity.R();
        Activity X = nm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = R != null && (R.getFragmentView() instanceof zua) && ((zua) R.getFragmentView()).J() > nm.M(20.0f);
        ze[] zeVarArr = new ze[1];
        ?? efVar = z ? new ef(0, wieVar, context) : new AlertDialog$Builder(0, wieVar, context);
        String N1 = gj7.w1(i).N1(reaction);
        id9 e = id9.e(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(nm.M(20.0f));
        if (TextUtils.isEmpty(e.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new nn(e.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = nz3.m(e.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) ki6.M0(TextUtils.isEmpty(N1) ? 2131745443 : 2131745431, null));
        ze zeVar = efVar.a;
        zeVar.V = append;
        final m4a m4aVar = new m4a(context, wieVar);
        m4aVar.setOnEditorActionListener(new n4a(m4aVar, i, reaction, zeVarArr, currentFocus));
        sy6.e0(i).P(nm.H0(), true);
        m4aVar.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        m4aVar.setText(N1);
        int i2 = aje.d5;
        cke.X(m4aVar, i2, wieVar);
        cke.l(m4aVar, 34, aje.Gi, wieVar);
        m4aVar.setHintText(ki6.M0(2131745444, null));
        m4aVar.setSingleLine(true);
        m4aVar.setFocusable(true);
        m4aVar.setInputType(TLObject.FLAG_14);
        cke.F(m4aVar, aje.e6, aje.f6, aje.j7, wieVar);
        byte b2 = 6;
        m4aVar.setImeOptions(6);
        m4aVar.setBackgroundDrawable(null);
        m4aVar.setPadding(0, 0, nm.M(42.0f), 0);
        LinearLayout j = g59.j(context, 1);
        TextView textView = new TextView(context);
        cke.X(textView, i2, wieVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131745442, null));
        j.addView(textView, nqh.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(m4aVar, nqh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        efVar.n(j);
        zeVar.a = nm.M(292.0f);
        efVar.j(ki6.M0(2131745508, null), new tg((Object) m4aVar, i, (Object) reaction, (byte) 15));
        efVar.g(ki6.M0(2131752532, null), new dm9((byte) 26));
        if (z) {
            L = zeVar;
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new z51(currentFocus, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() { // from class: j4a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    m4a m4aVar2 = m4aVar;
                    switch (b3) {
                        case 0:
                            m4aVar2.requestFocus();
                            nm.J3(m4aVar2);
                            break;
                        default:
                            m4aVar2.requestFocus();
                            nm.J3(m4aVar2);
                            break;
                    }
                }
            });
            L.r(250L);
        } else {
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new ri8(m4aVar, b2));
            final byte b3 = 1;
            zeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: j4a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    m4a m4aVar2 = m4aVar;
                    switch (b32) {
                        case 0:
                            m4aVar2.requestFocus();
                            nm.J3(m4aVar2);
                            break;
                        default:
                            m4aVar2.requestFocus();
                            nm.J3(m4aVar2);
                            break;
                    }
                }
            });
            zeVarArr[0].show();
        }
        zeVarArr[0].n0 = false;
        m4aVar.setSelection(m4aVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(kn0 kn0Var, nn0 nn0Var) {
        this.w = kn0Var;
        this.x = nn0Var;
        float O = nm.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            in0 c = kn0Var.c(linearLayout, null, false);
            c.q(ksg.p(this.c));
            c.t(nm.M(9.0f), nm.M(15.0f), nm.M(15.0f), nm.M(9.0f));
            c.v(nm.M(5.0f));
            c.r(nm.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
                return;
            }
            return;
        }
        if (i == yv7.r4) {
            invalidate();
            nm.e0(this.d, new ao0((byte) 12));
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

    public final void e(id9 id9Var, boolean z) {
        vc vcVar = this.e;
        if (id9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            vcVar.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            o4a o4aVar = (o4a) arrayList.get(i);
            long j = id9Var.h;
            id9 id9Var2 = o4aVar.a;
            long j2 = id9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(id9Var2);
                }
                vcVar.f();
                this.d.B0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(id9 id9Var);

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
        ofFloat.addUpdateListener(new py8(this, b));
        this.K.setInterpolator(h63.h);
        this.K.setDuration(320L);
        this.K.addListener(new vl4(this, z, b));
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
        gj7 w1 = gj7.w1(i2);
        long j = this.H;
        pdd L1 = w1.L1(j, false);
        if (L1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < L1.tags.size()) {
                cmc cmcVar = L1.tags.get(i3);
                id9 e = id9.e(cmcVar.reaction);
                pdd pddVar = L1;
                if (hashSet.contains(Long.valueOf(e.h)) || (j != 0 && cmcVar.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = cmcVar.count;
                    String N1 = j != 0 ? w1.N1(cmcVar.reaction) : cmcVar.title;
                    o4a o4aVar = new o4a();
                    o4aVar.a = e;
                    o4aVar.b = i4;
                    o4aVar.c = N1;
                    o4aVar.d = N1 == null ? -233 : N1.hashCode();
                    i = i3;
                    if (o4aVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(o4aVar);
                    hashSet.add(Long.valueOf(e.h));
                }
                i3 = i + 1;
                L1 = pddVar;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        vc vcVar = this.e;
        if (z) {
            s2f.b(new hm4(this, (byte) 2), true).c(vcVar);
        } else {
            vcVar.f();
        }
        boolean p = b6f.h(i2).p();
        this.s = !p;
        byte b = 23;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new vm9(this, b)).start();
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
            linearLayout2.setOnClickListener(new fr8(this, b));
            this.f.setOrientation(0);
            cxh.b(this.f, 0.03f, 1.25f);
            k4a k4aVar = new k4a(this, getContext());
            int i5 = aje.i6;
            wie wieVar = this.c;
            cke.X(k4aVar, i5, wieVar);
            k4aVar.setTextSize(1, 12.0f);
            k4aVar.setTypeface(nm.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = aje.Rc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            so2 so2Var = new so2(0, mutate);
            so2Var.s = 0.0f;
            so2Var.r = 0.0f;
            so2Var.L = 0.94f;
            so2Var.M = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(so2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131754374, null));
            k4aVar.setText(spannableStringBuilder);
            k4aVar.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(9.0f), nm.M(4.0f));
            TextView textView = new TextView(getContext());
            cke.X(textView, i5, wieVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(nm.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            so2 so2Var2 = new so2(0, mutate2);
            so2Var2.L = 0.76f;
            so2Var2.M = 0.76f;
            so2Var2.r = -nm.M(1.0f);
            so2Var2.s = nm.M(1.0f);
            spannableString2.setSpan(so2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(nm.M(5.66f), nm.M(4.0f), nm.M(9.0f), nm.M(4.0f));
            this.f.addView(k4aVar, nqh.r(-2, -2, 16));
            this.f.addView(textView, nqh.r(-2, -2, 16));
            this.f.setPadding(nm.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, nqh.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        yv7.f(i).b(this, yv7.n3);
        yv7.f(i).b(this, yv7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yv7.f(i).n(this, yv7.n3);
        yv7.f(i).n(this, yv7.r4);
    }

    public void setShown(float f) {
        this.I = f;
        sc8 sc8Var = this.d;
        sc8Var.setPivotX(sc8Var.getWidth() / 2.0f);
        sc8Var.setPivotY(0.0f);
        sc8Var.setScaleX(nm.V1(0.8f, 1.0f, f));
        sc8Var.setScaleY(nm.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
