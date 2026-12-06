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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class r3a extends FrameLayout implements ut7 {
    public static wd I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final nvb c;
    public final j3a d;
    public final ry0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public nm0 w;
    public rm0 x;
    public final Paint y;

    public r3a(Context context, e eVar, int i, long j, nvb nvbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = nvbVar;
        this.E = j;
        xb9.n(nvbVar);
        j3a j3aVar = new j3a(this, context, nvbVar, (byte) 0);
        this.d = j3aVar;
        j3aVar.setPadding(ul.M(5.66f), 0, ul.M(5.66f), 0);
        j3aVar.setClipToPadding(false);
        l96 l96Var = new l96();
        l96Var.i1(0);
        j3aVar.setLayoutManager(l96Var);
        ry0 ry0Var = new ry0(this, (byte) 9);
        this.e = ry0Var;
        j3aVar.setAdapter(ry0Var);
        j3aVar.setOverScrollMode(2);
        addView(j3aVar, n0f.c(-1.0f, -1));
        j3aVar.setOnItemClickListener(new bs8(this, i, eVar, (byte) 1));
        j3aVar.setOnItemLongClickListener(new sn((Object) this, i, (Object) eVar, (Object) nvbVar, (byte) 9));
        k3a k3aVar = new k3a();
        k3aVar.o(n63.h);
        k3aVar.n(320L);
        j3aVar.setItemAnimator(k3aVar);
        yw6.d0(i).b1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, nvb nvbVar) {
        SpannableString spannableString;
        e Q = LaunchActivity.Q();
        Activity X = ul.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof kua) && ((kua) Q.getFragmentView()).J() > ul.M(20.0f);
        wd[] wdVarArr = new wd[1];
        ?? beVar = z ? new be(0, nvbVar, context) : new AlertDialog$Builder(0, nvbVar, context);
        String J1 = qh7.s1(i).J1(reaction);
        wb9 d = wb9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(ul.M(20.0f));
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new um(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = yx3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) fg6.M0(TextUtils.isEmpty(J1) ? 2131745554 : 2131745542, null));
        wd wdVar = beVar.a;
        wdVar.S = append;
        final l3a l3aVar = new l3a(context, nvbVar);
        l3aVar.setOnEditorActionListener(new m3a(l3aVar, i, reaction, wdVarArr, currentFocus));
        yw6.d0(i).O(ul.G0(), true);
        l3aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        l3aVar.setText(J1);
        int i2 = svb.j5;
        qwb.X(l3aVar, i2, nvbVar);
        qwb.l(l3aVar, 34, svb.Mi, nvbVar);
        l3aVar.setHintText(fg6.M0(2131745555, null));
        l3aVar.setSingleLine(true);
        l3aVar.setFocusable(true);
        l3aVar.setInputType(TLObject.FLAG_14);
        qwb.F(l3aVar, svb.k6, svb.l6, svb.p7, nvbVar);
        byte b2 = 6;
        l3aVar.setImeOptions(6);
        l3aVar.setBackgroundDrawable(null);
        l3aVar.setPadding(0, 0, ul.M(42.0f), 0);
        LinearLayout j = to9.j(context, 1);
        TextView textView = new TextView(context);
        qwb.X(textView, i2, nvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(fg6.M0(2131745553, null));
        j.addView(textView, n0f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(l3aVar, n0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        beVar.n(j);
        wdVar.a = ul.M(292.0f);
        beVar.j(fg6.M0(2131745619, null), new qf((Object) l3aVar, i, (Object) reaction, (byte) 15));
        beVar.g(fg6.M0(2131752563, null), new kw9((byte) 20));
        if (z) {
            I = wdVar;
            wdVarArr[0] = wdVar;
            wdVar.setOnDismissListener(new m51(currentFocus, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() { // from class: h3a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    l3a l3aVar2 = l3aVar;
                    switch (b3) {
                        case 0:
                            l3aVar2.requestFocus();
                            ul.G3(l3aVar2);
                            break;
                        default:
                            l3aVar2.requestFocus();
                            ul.G3(l3aVar2);
                            break;
                    }
                }
            });
            I.t(250L);
        } else {
            wdVarArr[0] = wdVar;
            wdVar.setOnDismissListener(new yg8(l3aVar, b2));
            final byte b3 = 1;
            wdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: h3a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    l3a l3aVar2 = l3aVar;
                    switch (b32) {
                        case 0:
                            l3aVar2.requestFocus();
                            ul.G3(l3aVar2);
                            break;
                        default:
                            l3aVar2.requestFocus();
                            ul.G3(l3aVar2);
                            break;
                    }
                }
            });
            wdVarArr[0].show();
        }
        wdVarArr[0].k0 = false;
        l3aVar.setSelection(l3aVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(nm0 nm0Var, rm0 rm0Var) {
        this.w = nm0Var;
        this.x = rm0Var;
        float O = ul.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            lm0 c = nm0Var.c(linearLayout, null, false);
            c.q(c2e.o(this.c));
            c.t(ul.M(9.0f), ul.M(15.0f), ul.M(15.0f), ul.M(9.0f));
            c.v(ul.M(5.0f));
            c.r(ul.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.k3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
                return;
            }
            return;
        }
        if (i == yt7.n4) {
            invalidate();
            ul.e0(this.d, new en0((byte) 12));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.F < 0.5f) {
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

    public final void e(wb9 wb9Var, boolean z) {
        ry0 ry0Var = this.e;
        if (wb9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            ry0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            o3a o3aVar = (o3a) arrayList.get(i);
            long j = wb9Var.h;
            wb9 wb9Var2 = o3aVar.a;
            long j2 = wb9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(wb9Var2);
                }
                ry0Var.f();
                this.d.z0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(wb9 wb9Var);

    public final void g(boolean z) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            this.H = null;
            valueAnimator.cancel();
        }
        if (z) {
            setVisibility(0);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, z ? 1.0f : 0.0f);
        this.H = ofFloat;
        ofFloat.addUpdateListener(new n49(this, (byte) 20));
        this.H.setInterpolator(n63.h);
        this.H.setDuration(320L);
        this.H.addListener(new oi4((byte) 28, this, z));
        this.H.start();
    }

    public int getCurrentHeight() {
        return (int) (getMeasuredHeight() * this.F);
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
        qh7 s1 = qh7.s1(i2);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i3);
                wb9 d = wb9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String J1 = j != 0 ? s1.J1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    o3a o3aVar = new o3a();
                    o3aVar.a = d;
                    o3aVar.b = i4;
                    o3aVar.c = J1;
                    o3aVar.d = J1 == null ? -233 : J1.hashCode();
                    i = i3;
                    if (o3aVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(o3aVar);
                    hashSet.add(Long.valueOf(d.h));
                }
                i3 = i + 1;
                H1 = tL_messages_savedReactionsTags;
            }
        } else {
            z2 = false;
        }
        if (!z2 && this.h != 0) {
            this.h = 0L;
            f(null);
        }
        ry0 ry0Var = this.e;
        if (z) {
            p48.a(new n3a(this), true).c(ry0Var);
        } else {
            ry0Var.f();
        }
        boolean p = uic.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new lx9(this, (byte) 7)).start();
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
            linearLayout2.setOnClickListener(new gu8(this, (byte) 18));
            this.f.setOrientation(0);
            b7f.b(this.f, 0.03f, 1.25f);
            i3a i3aVar = new i3a(this, getContext());
            int i5 = svb.o6;
            nvb nvbVar = this.c;
            qwb.X(i3aVar, i5, nvbVar);
            i3aVar.setTextSize(1, 12.0f);
            i3aVar.setTypeface(ul.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = svb.Xc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            ro2 ro2Var = new ro2(0, mutate);
            ro2Var.s = 0.0f;
            ro2Var.r = 0.0f;
            ro2Var.I = 0.94f;
            ro2Var.J = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(ro2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131754374, null));
            i3aVar.setText(spannableStringBuilder);
            i3aVar.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(9.0f), ul.M(4.0f));
            TextView textView = new TextView(getContext());
            qwb.X(textView, i5, nvbVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(ul.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            ro2 ro2Var2 = new ro2(0, mutate2);
            ro2Var2.I = 0.76f;
            ro2Var2.J = 0.76f;
            ro2Var2.r = -ul.M(1.0f);
            ro2Var2.s = ul.M(1.0f);
            spannableString2.setSpan(ro2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(ul.M(5.66f), ul.M(4.0f), ul.M(9.0f), ul.M(4.0f));
            this.f.addView(i3aVar, n0f.r(-2, -2, 16));
            this.f.addView(textView, n0f.r(-2, -2, 16));
            this.f.setPadding(ul.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, n0f.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        yt7.f(i).b(this, yt7.k3);
        yt7.f(i).b(this, yt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yt7.f(i).n(this, yt7.k3);
        yt7.f(i).n(this, yt7.n4);
    }

    public void setShown(float f) {
        this.F = f;
        j3a j3aVar = this.d;
        j3aVar.setPivotX(j3aVar.getWidth() / 2.0f);
        j3aVar.setPivotY(0.0f);
        j3aVar.setScaleX(ul.T1(0.8f, 1.0f, f));
        j3aVar.setScaleY(ul.T1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
