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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class m6a extends FrameLayout implements ax7 {
    public static ze L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final ule c;
    public final le8 d;
    public final vc e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public kn0 w;
    public nn0 x;
    public final Paint y;

    public m6a(Context context, e eVar, int i, long j, ule uleVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = uleVar;
        this.H = j;
        bf9.n(uleVar);
        le8 le8Var = new le8(this, context, uleVar, (byte) 3);
        this.d = le8Var;
        le8Var.setPadding(nm.M(5.66f), 0, nm.M(5.66f), 0);
        le8Var.setClipToPadding(false);
        xb6 xb6Var = new xb6();
        xb6Var.i1(0);
        le8Var.setLayoutManager(xb6Var);
        vc vcVar = new vc(this, (byte) 17);
        this.e = vcVar;
        le8Var.setAdapter(vcVar);
        le8Var.setOverScrollMode(2);
        addView(le8Var, euh.c(-1.0f, -1));
        le8Var.setOnItemClickListener(new jv8(this, i, eVar, (byte) 1));
        le8Var.setOnItemLongClickListener(new no((Object) this, i, (Object) eVar, (Object) uleVar, (byte) 9));
        g6a g6aVar = new g6a();
        g6aVar.o(i63.h);
        g6aVar.n(320L);
        le8Var.setItemAnimator(g6aVar);
        zz6.e0(i).c1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, ule uleVar) {
        SpannableString spannableString;
        e R = LaunchActivity.R();
        Activity X = nm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = R != null && (R.getFragmentView() instanceof uwa) && ((uwa) R.getFragmentView()).J() > nm.M(20.0f);
        ze[] zeVarArr = new ze[1];
        ?? efVar = z ? new ef(0, uleVar, context) : new AlertDialog$Builder(0, uleVar, context);
        String N1 = mk7.w1(i).N1(reaction);
        af9 e = af9.e(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(nm.M(20.0f));
        if (TextUtils.isEmpty(e.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new nn(e.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = oz3.m(e.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) fj6.M0(TextUtils.isEmpty(N1) ? 2131745410 : 2131745398, null));
        ze zeVar = efVar.a;
        zeVar.V = append;
        final h6a h6aVar = new h6a(context, uleVar);
        h6aVar.setOnEditorActionListener(new i6a(h6aVar, i, reaction, zeVarArr, currentFocus));
        zz6.e0(i).P(nm.H0(), true);
        h6aVar.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        h6aVar.setText(N1);
        int i2 = yle.d5;
        ane.X(h6aVar, i2, uleVar);
        ane.l(h6aVar, 34, yle.Gi, uleVar);
        h6aVar.setHintText(fj6.M0(2131745411, null));
        h6aVar.setSingleLine(true);
        h6aVar.setFocusable(true);
        h6aVar.setInputType(TLObject.FLAG_14);
        ane.F(h6aVar, yle.e6, yle.f6, yle.j7, uleVar);
        byte b2 = 6;
        h6aVar.setImeOptions(6);
        h6aVar.setBackgroundDrawable(null);
        h6aVar.setPadding(0, 0, nm.M(42.0f), 0);
        LinearLayout j = y69.j(context, 1);
        TextView textView = new TextView(context);
        ane.X(textView, i2, uleVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(fj6.M0(2131745409, null));
        j.addView(textView, euh.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(h6aVar, euh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        efVar.n(j);
        zeVar.a = nm.M(292.0f);
        efVar.j(fj6.M0(2131745475, null), new tg((Object) h6aVar, i, (Object) reaction, (byte) 15));
        efVar.g(fj6.M0(2131752532, null), new yu9((byte) 25));
        if (z) {
            L = zeVar;
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new a61(currentFocus, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() { // from class: e6a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    h6a h6aVar2 = h6aVar;
                    switch (b3) {
                        case 0:
                            h6aVar2.requestFocus();
                            nm.J3(h6aVar2);
                            break;
                        default:
                            h6aVar2.requestFocus();
                            nm.J3(h6aVar2);
                            break;
                    }
                }
            });
            L.r(250L);
        } else {
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new jk8(h6aVar, b2));
            final byte b3 = 1;
            zeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: e6a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    h6a h6aVar2 = h6aVar;
                    switch (b32) {
                        case 0:
                            h6aVar2.requestFocus();
                            nm.J3(h6aVar2);
                            break;
                        default:
                            h6aVar2.requestFocus();
                            nm.J3(h6aVar2);
                            break;
                    }
                }
            });
            zeVarArr[0].show();
        }
        zeVarArr[0].n0 = false;
        h6aVar.setSelection(h6aVar.getText().length());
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
            c.q(awg.p(this.c));
            c.t(nm.M(9.0f), nm.M(15.0f), nm.M(15.0f), nm.M(9.0f));
            c.v(nm.M(5.0f));
            c.r(nm.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
                return;
            }
            return;
        }
        if (i == ex7.r4) {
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

    public final void e(af9 af9Var, boolean z) {
        vc vcVar = this.e;
        if (af9Var == null) {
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
            j6a j6aVar = (j6a) arrayList.get(i);
            long j = af9Var.h;
            af9 af9Var2 = j6aVar.a;
            long j2 = af9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(af9Var2);
                }
                vcVar.f();
                this.d.B0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(af9 af9Var);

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
        ofFloat.addUpdateListener(new h09(this, b));
        this.K.setInterpolator(i63.h);
        this.K.setDuration(320L);
        this.K.addListener(new wl4(this, z, b));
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
        mk7 w1 = mk7.w1(i2);
        long j = this.H;
        jgd L1 = w1.L1(j, false);
        if (L1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < L1.tags.size()) {
                uoc uocVar = L1.tags.get(i3);
                af9 e = af9.e(uocVar.reaction);
                jgd jgdVar = L1;
                if (hashSet.contains(Long.valueOf(e.h)) || (j != 0 && uocVar.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = uocVar.count;
                    String N1 = j != 0 ? w1.N1(uocVar.reaction) : uocVar.title;
                    j6a j6aVar = new j6a();
                    j6aVar.a = e;
                    j6aVar.b = i4;
                    j6aVar.c = N1;
                    j6aVar.d = N1 == null ? -233 : N1.hashCode();
                    i = i3;
                    if (j6aVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(j6aVar);
                    hashSet.add(Long.valueOf(e.h));
                }
                i3 = i + 1;
                L1 = jgdVar;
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
            p88.a(new im4(this, (byte) 2), true).c(vcVar);
        } else {
            vcVar.f();
        }
        boolean p = t9f.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new um9(this, (byte) 25)).start();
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
            linearLayout2.setOnClickListener(new xs8(this, (byte) 23));
            this.f.setOrientation(0);
            u0i.b(this.f, 0.03f, 1.25f);
            f6a f6aVar = new f6a(this, getContext());
            int i5 = yle.i6;
            ule uleVar = this.c;
            ane.X(f6aVar, i5, uleVar);
            f6aVar.setTextSize(1, 12.0f);
            f6aVar.setTypeface(nm.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = yle.Rc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            to2 to2Var = new to2(0, mutate);
            to2Var.s = 0.0f;
            to2Var.r = 0.0f;
            to2Var.L = 0.94f;
            to2Var.M = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(to2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131754374, null));
            f6aVar.setText(spannableStringBuilder);
            f6aVar.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(9.0f), nm.M(4.0f));
            TextView textView = new TextView(getContext());
            ane.X(textView, i5, uleVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(nm.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            to2 to2Var2 = new to2(0, mutate2);
            to2Var2.L = 0.76f;
            to2Var2.M = 0.76f;
            to2Var2.r = -nm.M(1.0f);
            to2Var2.s = nm.M(1.0f);
            spannableString2.setSpan(to2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(nm.M(5.66f), nm.M(4.0f), nm.M(9.0f), nm.M(4.0f));
            this.f.addView(f6aVar, euh.r(-2, -2, 16));
            this.f.addView(textView, euh.r(-2, -2, 16));
            this.f.setPadding(nm.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, euh.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        ex7.f(i).b(this, ex7.n3);
        ex7.f(i).b(this, ex7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ex7.f(i).n(this, ex7.n3);
        ex7.f(i).n(this, ex7.r4);
    }

    public void setShown(float f) {
        this.I = f;
        le8 le8Var = this.d;
        le8Var.setPivotX(le8Var.getWidth() / 2.0f);
        le8Var.setPivotY(0.0f);
        le8Var.setScaleX(nm.V1(0.8f, 1.0f, f));
        le8Var.setScaleY(nm.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
