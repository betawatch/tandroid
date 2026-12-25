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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class uda extends FrameLayout implements r28 {
    public static ef L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final z6c c;
    public final bda d;
    public final i01 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public jo0 w;
    public mo0 x;
    public final Paint y;

    public uda(Context context, e eVar, int i, long j, z6c z6cVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        byte b = 1;
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = z6cVar;
        this.H = j;
        ql9.n(z6cVar);
        bda bdaVar = new bda(this, context, z6cVar, b);
        this.d = bdaVar;
        bdaVar.setPadding(cn.M(5.66f), 0, cn.M(5.66f), 0);
        bdaVar.setClipToPadding(false);
        bi6 bi6Var = new bi6();
        bi6Var.i1(0);
        bdaVar.setLayoutManager(bi6Var);
        i01 i01Var = new i01(this, (byte) 9);
        this.e = i01Var;
        bdaVar.setAdapter(i01Var);
        bdaVar.setOverScrollMode(2);
        addView(bdaVar, eff.c(-1.0f, -1));
        bdaVar.setOnItemClickListener(new i19(this, i, eVar, b));
        bdaVar.setOnItemLongClickListener(new cp((Object) this, i, (Object) eVar, (Object) z6cVar, (byte) 9));
        nda ndaVar = new nda();
        ndaVar.o(k93.h);
        ndaVar.n(320L);
        bdaVar.setItemAnimator(ndaVar);
        i57.e0(i).c1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, z6c z6cVar) {
        SpannableString spannableString;
        e R = LaunchActivity.R();
        Activity X = cn.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = R != null && (R.getFragmentView() instanceof j5b) && ((j5b) R.getFragmentView()).J() > cn.M(20.0f);
        ef[] efVarArr = new ef[1];
        ?? kfVar = z ? new kf(0, z6cVar, context) : new AlertDialog$Builder(0, z6cVar, context);
        String N1 = cq7.w1(i).N1(reaction);
        pl9 d = pl9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(cn.M(20.0f));
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new co(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = s24.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) uo6.M0(TextUtils.isEmpty(N1) ? 2131745443 : 2131745431, null));
        ef efVar = kfVar.a;
        efVar.V = append;
        final oda odaVar = new oda(context, z6cVar);
        odaVar.setOnEditorActionListener(new pda(odaVar, i, reaction, efVarArr, currentFocus));
        i57.e0(i).P(cn.H0(), true);
        odaVar.setTextSize(1, 18.0f);
        if (N1 == null) {
            N1 = "";
        }
        odaVar.setText(N1);
        int i2 = d7c.d5;
        f8c.X(odaVar, i2, z6cVar);
        f8c.l(odaVar, 34, d7c.Gi, z6cVar);
        odaVar.setHintText(uo6.M0(2131745444, null));
        odaVar.setSingleLine(true);
        odaVar.setFocusable(true);
        odaVar.setInputType(TLObject.FLAG_14);
        f8c.F(odaVar, d7c.e6, d7c.f6, d7c.j7, z6cVar);
        byte b2 = 6;
        odaVar.setImeOptions(6);
        odaVar.setBackgroundDrawable(null);
        odaVar.setPadding(0, 0, cn.M(42.0f), 0);
        LinearLayout j = hd9.j(context, 1);
        TextView textView = new TextView(context);
        f8c.X(textView, i2, z6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(uo6.M0(2131745442, null));
        j.addView(textView, eff.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(odaVar, eff.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        kfVar.n(j);
        efVar.a = cn.M(292.0f);
        kfVar.j(uo6.M0(2131745508, null), new xg((Object) odaVar, i, (Object) reaction, (byte) 15));
        kfVar.g(uo6.M0(2131752532, null), new ou9((byte) 26));
        if (z) {
            L = efVar;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new g71(currentFocus, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() { // from class: lda
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    oda odaVar2 = odaVar;
                    switch (b3) {
                        case 0:
                            odaVar2.requestFocus();
                            cn.I3(odaVar2);
                            break;
                        default:
                            odaVar2.requestFocus();
                            cn.I3(odaVar2);
                            break;
                    }
                }
            });
            L.r(250L);
        } else {
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new fq8(odaVar, b2));
            final byte b3 = 1;
            efVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: lda
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    oda odaVar2 = odaVar;
                    switch (b32) {
                        case 0:
                            odaVar2.requestFocus();
                            cn.I3(odaVar2);
                            break;
                        default:
                            odaVar2.requestFocus();
                            cn.I3(odaVar2);
                            break;
                    }
                }
            });
            efVarArr[0].show();
        }
        efVarArr[0].n0 = false;
        odaVar.setSelection(odaVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(jo0 jo0Var, mo0 mo0Var) {
        this.w = jo0Var;
        this.x = mo0Var;
        float O = cn.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            ho0 c = jo0Var.c(linearLayout, null, false);
            c.q(che.p(this.c));
            c.t(cn.M(9.0f), cn.M(15.0f), cn.M(15.0f), cn.M(9.0f));
            c.v(cn.M(5.0f));
            c.r(cn.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
                return;
            }
            return;
        }
        if (i == v28.r4) {
            invalidate();
            cn.e0(this.d, new zo0((byte) 12));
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

    public final void e(pl9 pl9Var, boolean z) {
        i01 i01Var = this.e;
        if (pl9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            i01Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            rda rdaVar = (rda) arrayList.get(i);
            long j = pl9Var.h;
            pl9 pl9Var2 = rdaVar.a;
            long j2 = pl9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(pl9Var2);
                }
                i01Var.f();
                this.d.B0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(pl9 pl9Var);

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
        ofFloat.addUpdateListener(new j69(this, (byte) 26));
        this.K.setInterpolator(k93.h);
        this.K.setDuration(320L);
        this.K.addListener(new wp4((byte) 27, this, z));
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
        cq7 w1 = cq7.w1(i2);
        long j = this.H;
        TLRPC.TL_messages_savedReactionsTags L1 = w1.L1(j, false);
        if (L1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < L1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = L1.tags.get(i3);
                pl9 d = pl9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = L1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String N1 = j != 0 ? w1.N1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    rda rdaVar = new rda();
                    rdaVar.a = d;
                    rdaVar.b = i4;
                    rdaVar.c = N1;
                    rdaVar.d = N1 == null ? -233 : N1.hashCode();
                    i = i3;
                    if (rdaVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(rdaVar);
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
        i01 i01Var = this.e;
        if (z) {
            wd8.a(new qda(this), true).c(i01Var);
        } else {
            i01Var.f();
        }
        boolean p = yuc.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new ov9(this, (byte) 22)).start();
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
            linearLayout2.setOnClickListener(new uy8(this, (byte) 23));
            this.f.setOrientation(0);
            slf.b(this.f, 0.03f, 1.25f);
            mda mdaVar = new mda(this, getContext());
            int i5 = d7c.i6;
            z6c z6cVar = this.c;
            f8c.X(mdaVar, i5, z6cVar);
            mdaVar.setTextSize(1, 12.0f);
            mdaVar.setTypeface(cn.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = d7c.Rc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            nr2 nr2Var = new nr2(0, mutate);
            nr2Var.s = 0.0f;
            nr2Var.r = 0.0f;
            nr2Var.L = 0.94f;
            nr2Var.M = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(nr2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131754374, null));
            mdaVar.setText(spannableStringBuilder);
            mdaVar.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(9.0f), cn.M(4.0f));
            TextView textView = new TextView(getContext());
            f8c.X(textView, i5, z6cVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(cn.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(uo6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            nr2 nr2Var2 = new nr2(0, mutate2);
            nr2Var2.L = 0.76f;
            nr2Var2.M = 0.76f;
            nr2Var2.r = -cn.M(1.0f);
            nr2Var2.s = cn.M(1.0f);
            spannableString2.setSpan(nr2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(cn.M(5.66f), cn.M(4.0f), cn.M(9.0f), cn.M(4.0f));
            this.f.addView(mdaVar, eff.r(-2, -2, 16));
            this.f.addView(textView, eff.r(-2, -2, 16));
            this.f.setPadding(cn.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, eff.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        v28.f(i).b(this, v28.n3);
        v28.f(i).b(this, v28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v28.f(i).n(this, v28.n3);
        v28.f(i).n(this, v28.r4);
    }

    public void setShown(float f) {
        this.I = f;
        bda bdaVar = this.d;
        bdaVar.setPivotX(bdaVar.getWidth() / 2.0f);
        bdaVar.setPivotY(0.0f);
        bdaVar.setScaleX(cn.V1(0.8f, 1.0f, f));
        bdaVar.setScaleY(cn.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
