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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class uea extends FrameLayout implements f38 {
    public static ef L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final h8c c;
    public final bea d;
    public final j01 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public ko0 w;
    public no0 x;
    public final Paint y;

    public uea(Context context, e eVar, int i, long j, h8c h8cVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        byte b = 1;
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = h8cVar;
        this.H = j;
        qm9.n(h8cVar);
        bea beaVar = new bea(this, context, h8cVar, b);
        this.d = beaVar;
        beaVar.setPadding(cn.M(5.66f), 0, cn.M(5.66f), 0);
        beaVar.setClipToPadding(false);
        di6 di6Var = new di6();
        di6Var.i1(0);
        beaVar.setLayoutManager(di6Var);
        j01 j01Var = new j01(this, (byte) 9);
        this.e = j01Var;
        beaVar.setAdapter(j01Var);
        beaVar.setOverScrollMode(2);
        addView(beaVar, mgf.c(-1.0f, -1));
        beaVar.setOnItemClickListener(new i29(this, i, eVar, b));
        beaVar.setOnItemLongClickListener(new cp((Object) this, i, (Object) eVar, (Object) h8cVar, (byte) 9));
        nea neaVar = new nea();
        neaVar.o(m93.h);
        neaVar.n(320L);
        beaVar.setItemAnimator(neaVar);
        x57.e0(i).c1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, h8c h8cVar) {
        SpannableString spannableString;
        e R = LaunchActivity.R();
        Activity X = cn.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = R != null && (R.getFragmentView() instanceof i6b) && ((i6b) R.getFragmentView()).J() > cn.M(20.0f);
        ef[] efVarArr = new ef[1];
        ?? kfVar = z ? new kf(0, h8cVar, context) : new AlertDialog$Builder(0, h8cVar, context);
        String M1 = pq7.v1(i).M1(reaction);
        pm9 d = pm9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(cn.M(20.0f));
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new co(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = u24.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) xo6.M0(TextUtils.isEmpty(M1) ? 2131745440 : 2131745428, null));
        ef efVar = kfVar.a;
        efVar.V = append;
        final oea oeaVar = new oea(context, h8cVar);
        oeaVar.setOnEditorActionListener(new pea(oeaVar, i, reaction, efVarArr, currentFocus));
        x57.e0(i).P(cn.H0(), true);
        oeaVar.setTextSize(1, 18.0f);
        if (M1 == null) {
            M1 = "";
        }
        oeaVar.setText(M1);
        int i2 = l8c.d5;
        n9c.X(oeaVar, i2, h8cVar);
        n9c.l(oeaVar, 34, l8c.Gi, h8cVar);
        oeaVar.setHintText(xo6.M0(2131745441, null));
        oeaVar.setSingleLine(true);
        oeaVar.setFocusable(true);
        oeaVar.setInputType(TLObject.FLAG_14);
        n9c.F(oeaVar, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        byte b2 = 6;
        oeaVar.setImeOptions(6);
        oeaVar.setBackgroundDrawable(null);
        oeaVar.setPadding(0, 0, cn.M(42.0f), 0);
        LinearLayout j = dg9.j(context, 1);
        TextView textView = new TextView(context);
        n9c.X(textView, i2, h8cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131745439, null));
        j.addView(textView, mgf.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(oeaVar, mgf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        kfVar.n(j);
        efVar.a = cn.M(292.0f);
        kfVar.j(xo6.M0(2131745505, null), new xg((Object) oeaVar, i, (Object) reaction, (byte) 15));
        kfVar.g(xo6.M0(2131752532, null), new ov9((byte) 26));
        if (z) {
            L = efVar;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new i71(currentFocus, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() { // from class: lea
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    oea oeaVar2 = oeaVar;
                    switch (b3) {
                        case 0:
                            oeaVar2.requestFocus();
                            cn.I3(oeaVar2);
                            break;
                        default:
                            oeaVar2.requestFocus();
                            cn.I3(oeaVar2);
                            break;
                    }
                }
            });
            L.r(250L);
        } else {
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new fr8(oeaVar, b2));
            final byte b3 = 1;
            efVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: lea
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    oea oeaVar2 = oeaVar;
                    switch (b32) {
                        case 0:
                            oeaVar2.requestFocus();
                            cn.I3(oeaVar2);
                            break;
                        default:
                            oeaVar2.requestFocus();
                            cn.I3(oeaVar2);
                            break;
                    }
                }
            });
            efVarArr[0].show();
        }
        efVarArr[0].n0 = false;
        oeaVar.setSelection(oeaVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(ko0 ko0Var, no0 no0Var) {
        this.w = ko0Var;
        this.x = no0Var;
        float O = cn.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            io0 c = ko0Var.c(linearLayout, null, false);
            c.q(fie.p(this.c));
            c.t(cn.M(9.0f), cn.M(15.0f), cn.M(15.0f), cn.M(9.0f));
            c.v(cn.M(5.0f));
            c.r(cn.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.n3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
                return;
            }
            return;
        }
        if (i == j38.r4) {
            invalidate();
            cn.e0(this.d, new ap0((byte) 12));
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

    public final void e(pm9 pm9Var, boolean z) {
        j01 j01Var = this.e;
        if (pm9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            j01Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            rea reaVar = (rea) arrayList.get(i);
            long j = pm9Var.h;
            pm9 pm9Var2 = reaVar.a;
            long j2 = pm9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(pm9Var2);
                }
                j01Var.f();
                this.d.B0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(pm9 pm9Var);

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
        ofFloat.addUpdateListener(new f99(this, (byte) 25));
        this.K.setInterpolator(m93.h);
        this.K.setDuration(320L);
        this.K.addListener(new yp4((byte) 27, this, z));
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
        pq7 v1 = pq7.v1(i2);
        long j = this.H;
        TLRPC.TL_messages_savedReactionsTags K1 = v1.K1(j, false);
        if (K1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < K1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = K1.tags.get(i3);
                pm9 d = pm9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = K1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String M1 = j != 0 ? v1.M1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    rea reaVar = new rea();
                    reaVar.a = d;
                    reaVar.b = i4;
                    reaVar.c = M1;
                    reaVar.d = M1 == null ? -233 : M1.hashCode();
                    i = i3;
                    if (reaVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(reaVar);
                    hashSet.add(Long.valueOf(d.h));
                }
                i3 = i + 1;
                K1 = tL_messages_savedReactionsTags;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        j01 j01Var = this.e;
        if (z) {
            v28.a(new qea(this), true).c(j01Var);
        } else {
            j01Var.f();
        }
        boolean p = hwc.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new hy9(this, (byte) 20)).start();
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
            linearLayout2.setOnClickListener(new h29(this, (byte) 22));
            this.f.setOrientation(0);
            anf.b(this.f, 0.03f, 1.25f);
            mea meaVar = new mea(this, getContext());
            int i5 = l8c.i6;
            h8c h8cVar = this.c;
            n9c.X(meaVar, i5, h8cVar);
            meaVar.setTextSize(1, 12.0f);
            meaVar.setTypeface(cn.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = l8c.Rc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            pr2 pr2Var = new pr2(0, mutate);
            pr2Var.s = 0.0f;
            pr2Var.r = 0.0f;
            pr2Var.L = 0.94f;
            pr2Var.M = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(pr2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xo6.M0(2131754374, null));
            meaVar.setText(spannableStringBuilder);
            meaVar.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(9.0f), cn.M(4.0f));
            TextView textView = new TextView(getContext());
            n9c.X(textView, i5, h8cVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(cn.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xo6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            pr2 pr2Var2 = new pr2(0, mutate2);
            pr2Var2.L = 0.76f;
            pr2Var2.M = 0.76f;
            pr2Var2.r = -cn.M(1.0f);
            pr2Var2.s = cn.M(1.0f);
            spannableString2.setSpan(pr2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(cn.M(5.66f), cn.M(4.0f), cn.M(9.0f), cn.M(4.0f));
            this.f.addView(meaVar, mgf.r(-2, -2, 16));
            this.f.addView(textView, mgf.r(-2, -2, 16));
            this.f.setPadding(cn.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, mgf.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        j38.f(i).b(this, j38.n3);
        j38.f(i).b(this, j38.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        j38.f(i).n(this, j38.n3);
        j38.f(i).n(this, j38.r4);
    }

    public void setShown(float f) {
        this.I = f;
        bea beaVar = this.d;
        beaVar.setPivotX(beaVar.getWidth() / 2.0f);
        beaVar.setPivotY(0.0f);
        beaVar.setScaleX(cn.V1(0.8f, 1.0f, f));
        beaVar.setScaleY(cn.V1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
