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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class nda extends FrameLayout implements m28 {
    public static df L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final bqd c;
    public final uca d;
    public final zc e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public go0 w;
    public jo0 x;
    public final Paint y;

    public nda(Context context, e eVar, int i, long j, bqd bqdVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        byte b = 1;
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = bqdVar;
        this.H = j;
        ll9.n(bqdVar);
        uca ucaVar = new uca(this, context, bqdVar, b);
        this.d = ucaVar;
        ucaVar.setPadding(an.M(5.66f), 0, an.M(5.66f), 0);
        ucaVar.setClipToPadding(false);
        vh6 vh6Var = new vh6();
        vh6Var.i1(0);
        ucaVar.setLayoutManager(vh6Var);
        zc zcVar = new zc(this, (byte) 12);
        this.e = zcVar;
        ucaVar.setAdapter(zcVar);
        ucaVar.setOverScrollMode(2);
        addView(ucaVar, hyg.c(-1.0f, -1));
        ucaVar.setOnItemClickListener(new e19(this, i, eVar, b));
        ucaVar.setOnItemLongClickListener(new ap((Object) this, i, (Object) eVar, (Object) bqdVar, (byte) 9));
        gda gdaVar = new gda();
        gdaVar.o(c93.h);
        gdaVar.n(320L);
        ucaVar.setItemAnimator(gdaVar);
        c57.e0(i).c1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, bqd bqdVar) {
        SpannableString spannableString;
        e R = LaunchActivity.R();
        Activity X = an.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = R != null && (R.getFragmentView() instanceof c5b) && ((c5b) R.getFragmentView()).J() > an.M(20.0f);
        df[] dfVarArr = new df[1];
        ?? jfVar = z ? new jf(0, bqdVar, context) : new AlertDialog$Builder(0, bqdVar, context);
        String N1 = wp7.w1(i).N1(reaction);
        kl9 d = kl9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(an.M(20.0f));
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new ao(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = o24.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) oo6.M0(TextUtils.isEmpty(N1) ? 2131745443 : 2131745431, null));
        df dfVar = jfVar.a;
        dfVar.V = append;
        final hda hdaVar = new hda(context, bqdVar);
        hdaVar.setOnEditorActionListener(new ida(hdaVar, i, reaction, dfVarArr, currentFocus));
        c57.e0(i).P(an.H0(), true);
        hdaVar.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        hdaVar.setText(N1);
        int i2 = fqd.d5;
        hrd.X(hdaVar, i2, bqdVar);
        hrd.l(hdaVar, 34, fqd.Gi, bqdVar);
        hdaVar.setHintText(oo6.M0(2131745444, null));
        hdaVar.setSingleLine(true);
        hdaVar.setFocusable(true);
        hdaVar.setInputType(TLObject.FLAG_14);
        hrd.F(hdaVar, fqd.e6, fqd.f6, fqd.j7, bqdVar);
        byte b2 = 6;
        hdaVar.setImeOptions(6);
        hdaVar.setBackgroundDrawable(null);
        hdaVar.setPadding(0, 0, an.M(42.0f), 0);
        LinearLayout j = dd9.j(context, 1);
        TextView textView = new TextView(context);
        hrd.X(textView, i2, bqdVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(oo6.M0(2131745442, null));
        j.addView(textView, hyg.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(hdaVar, hyg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        jfVar.n(j);
        dfVar.a = an.M(292.0f);
        jfVar.j(oo6.M0(2131745508, null), new wg((Object) hdaVar, i, (Object) reaction, (byte) 15));
        jfVar.g(oo6.M0(2131752532, null), new ku9((byte) 26));
        if (z) {
            L = dfVar;
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new b71(currentFocus, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() { // from class: eda
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    hda hdaVar2 = hdaVar;
                    switch (b3) {
                        case 0:
                            hdaVar2.requestFocus();
                            an.J3(hdaVar2);
                            break;
                        default:
                            hdaVar2.requestFocus();
                            an.J3(hdaVar2);
                            break;
                    }
                }
            });
            L.r(250L);
        } else {
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new aq8(hdaVar, b2));
            final byte b3 = 1;
            dfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: eda
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    hda hdaVar2 = hdaVar;
                    switch (b32) {
                        case 0:
                            hdaVar2.requestFocus();
                            an.J3(hdaVar2);
                            break;
                        default:
                            hdaVar2.requestFocus();
                            an.J3(hdaVar2);
                            break;
                    }
                }
            });
            dfVarArr[0].show();
        }
        dfVarArr[0].n0 = false;
        hdaVar.setSelection(hdaVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(go0 go0Var, jo0 jo0Var) {
        this.w = go0Var;
        this.x = jo0Var;
        float O = an.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            eo0 c = go0Var.c(linearLayout, null, false);
            c.q(d0g.p(this.c));
            c.t(an.M(9.0f), an.M(15.0f), an.M(15.0f), an.M(9.0f));
            c.v(an.M(5.0f));
            c.r(an.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
                return;
            }
            return;
        }
        if (i == q28.r4) {
            invalidate();
            an.e0(this.d, new wo0((byte) 12));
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

    public final void e(kl9 kl9Var, boolean z) {
        zc zcVar = this.e;
        if (kl9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            zcVar.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            kda kdaVar = (kda) arrayList.get(i);
            long j = kl9Var.h;
            kl9 kl9Var2 = kdaVar.a;
            long j2 = kl9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(kl9Var2);
                }
                zcVar.f();
                this.d.B0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(kl9 kl9Var);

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
        ofFloat.addUpdateListener(new e69(this, b));
        this.K.setInterpolator(c93.h);
        this.K.setDuration(320L);
        this.K.addListener(new op4(b, this, z));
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
        wp7 w1 = wp7.w1(i2);
        long j = this.H;
        TLRPC.TL_messages_savedReactionsTags L1 = w1.L1(j, false);
        if (L1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < L1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = L1.tags.get(i3);
                kl9 d = kl9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = L1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String N1 = j != 0 ? w1.N1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    kda kdaVar = new kda();
                    kdaVar.a = d;
                    kdaVar.b = i4;
                    kdaVar.c = N1;
                    kdaVar.d = N1 == null ? -233 : N1.hashCode();
                    i = i3;
                    if (kdaVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(kdaVar);
                    hashSet.add(Long.valueOf(d.h));
                }
                i3 = i + 1;
                L1 = tL_messages_savedReactionsTags;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        zc zcVar = this.e;
        if (z) {
            oae.b(new jda(this), true).c(zcVar);
        } else {
            zcVar.f();
        }
        boolean p = aee.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new bx9(this, (byte) 20)).start();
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
            linearLayout2.setOnClickListener(new py8(this, (byte) 23));
            this.f.setOrientation(0);
            y4h.b(this.f, 0.03f, 1.25f);
            fda fdaVar = new fda(this, getContext());
            int i5 = fqd.i6;
            bqd bqdVar = this.c;
            hrd.X(fdaVar, i5, bqdVar);
            fdaVar.setTextSize(1, 12.0f);
            fdaVar.setTypeface(an.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = fqd.Rc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            gr2 gr2Var = new gr2(0, mutate);
            gr2Var.s = 0.0f;
            gr2Var.r = 0.0f;
            gr2Var.L = 0.94f;
            gr2Var.M = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(gr2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) oo6.M0(2131754374, null));
            fdaVar.setText(spannableStringBuilder);
            fdaVar.setPadding(an.M(4.0f), an.M(4.0f), an.M(9.0f), an.M(4.0f));
            TextView textView = new TextView(getContext());
            hrd.X(textView, i5, bqdVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(an.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(oo6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            gr2 gr2Var2 = new gr2(0, mutate2);
            gr2Var2.L = 0.76f;
            gr2Var2.M = 0.76f;
            gr2Var2.r = -an.M(1.0f);
            gr2Var2.s = an.M(1.0f);
            spannableString2.setSpan(gr2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(an.M(5.66f), an.M(4.0f), an.M(9.0f), an.M(4.0f));
            this.f.addView(fdaVar, hyg.r(-2, -2, 16));
            this.f.addView(textView, hyg.r(-2, -2, 16));
            this.f.setPadding(an.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, hyg.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        q28.f(i).b(this, q28.n3);
        q28.f(i).b(this, q28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        q28.f(i).n(this, q28.n3);
        q28.f(i).n(this, q28.r4);
    }

    public void setShown(float f) {
        this.I = f;
        uca ucaVar = this.d;
        ucaVar.setPivotX(ucaVar.getWidth() / 2.0f);
        ucaVar.setPivotY(0.0f);
        ucaVar.setScaleX(an.V1(0.8f, 1.0f, f));
        ucaVar.setScaleY(an.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
