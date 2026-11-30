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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class g0a extends FrameLayout implements hq7 {
    public static id I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final trb c;
    public final yz9 d;
    public final ox0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public ll0 w;
    public ol0 x;
    public final Paint y;

    public g0a(Context context, e eVar, int i, long j, trb trbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = trbVar;
        this.E = j;
        l89.n(trbVar);
        yz9 yz9Var = new yz9(this, context, trbVar, (byte) 0);
        this.d = yz9Var;
        yz9Var.setPadding(hl.M(5.66f), 0, hl.M(5.66f), 0);
        yz9Var.setClipToPadding(false);
        e76 e76Var = new e76();
        e76Var.i1(0);
        yz9Var.setLayoutManager(e76Var);
        ox0 ox0Var = new ox0(this, (byte) 9);
        this.e = ox0Var;
        yz9Var.setAdapter(ox0Var);
        yz9Var.setOverScrollMode(2);
        addView(yz9Var, rwe.c(-1.0f, -1));
        yz9Var.setOnItemClickListener(new ro8(this, i, eVar, (byte) 1));
        yz9Var.setOnItemLongClickListener(new an((Object) this, i, (Object) eVar, (Object) trbVar, (byte) 9));
        zz9 zz9Var = new zz9();
        zz9Var.o(v43.h);
        zz9Var.n(320L);
        yz9Var.setItemAnimator(zz9Var);
        qu6.d0(i).b1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, trb trbVar) {
        boolean z;
        SpannableString spannableString;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = hl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof rqa) && ((rqa) Q.getFragmentView()).Q() > hl.M(20.0f);
        id[] idVarArr = new id[1];
        ?? ndVar = z2 ? new nd(0, trbVar, context) : new AlertDialog$Builder(0, trbVar, context);
        String J1 = ef7.s1(i).J1(reaction);
        k89 d = k89.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(hl.M(20.0f));
        byte b = 17;
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            z = z2;
            spannableString2.setSpan(new hm(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            z = z2;
            spannableString = bw3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) xd6.M0(TextUtils.isEmpty(J1) ? 2131745601 : 2131745589, null));
        id idVar = ndVar.a;
        idVar.S = append;
        final a0a a0aVar = new a0a(context, trbVar);
        a0aVar.setOnEditorActionListener(new b0a(a0aVar, i, reaction, idVarArr, currentFocus));
        qu6.d0(i).O(hl.G0(), true);
        a0aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        a0aVar.setText(J1);
        int i2 = xrb.j5;
        vsb.X(a0aVar, i2, trbVar);
        vsb.l(a0aVar, 34, xrb.Oi, trbVar);
        a0aVar.setHintText(xd6.M0(2131745602, null));
        a0aVar.setSingleLine(true);
        a0aVar.setFocusable(true);
        a0aVar.setInputType(TLObject.FLAG_14);
        vsb.F(a0aVar, xrb.k6, xrb.l6, xrb.p7, trbVar);
        a0aVar.setImeOptions(6);
        a0aVar.setBackgroundDrawable(null);
        a0aVar.setPadding(0, 0, hl.M(42.0f), 0);
        LinearLayout i3 = jl9.i(context, 1);
        TextView textView = new TextView(context);
        vsb.X(textView, i2, trbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xd6.M0(2131745600, null));
        i3.addView(textView, rwe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        i3.addView(a0aVar, rwe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        ndVar.n(i3);
        idVar.a = hl.M(292.0f);
        ndVar.j(xd6.M0(2131745666, null), new bf((Object) a0aVar, i, (Object) reaction, (byte) 15));
        ndVar.g(xd6.M0(2131752562, null), new bv9(b));
        if (z) {
            I = idVar;
            r10 = 0;
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new j41(currentFocus, (byte) 3));
            id idVar2 = I;
            final boolean z3 = false ? 1 : 0;
            idVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: wz9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b2 = z3;
                    a0a a0aVar2 = a0aVar;
                    switch (b2) {
                        case 0:
                            a0aVar2.requestFocus();
                            hl.F3(a0aVar2);
                            break;
                        default:
                            a0aVar2.requestFocus();
                            hl.F3(a0aVar2);
                            break;
                    }
                }
            });
            I.q(250L);
        } else {
            r10 = 0;
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new oo8(a0aVar, (byte) 5));
            final byte b2 = 1;
            idVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: wz9
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b22 = b2;
                    a0a a0aVar2 = a0aVar;
                    switch (b22) {
                        case 0:
                            a0aVar2.requestFocus();
                            hl.F3(a0aVar2);
                            break;
                        default:
                            a0aVar2.requestFocus();
                            hl.F3(a0aVar2);
                            break;
                    }
                }
            });
            idVarArr[0].show();
        }
        idVarArr[r10].k0 = r10;
        a0aVar.setSelection(a0aVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(ll0 ll0Var, ol0 ol0Var) {
        this.w = ll0Var;
        this.x = ol0Var;
        float O = hl.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            jl0 c = ll0Var.c(linearLayout, null, false);
            c.q(cyd.o(this.c));
            c.t(hl.M(9.0f), hl.M(15.0f), hl.M(15.0f), hl.M(9.0f));
            c.v(hl.M(5.0f));
            c.r(hl.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.i3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
                return;
            }
            return;
        }
        if (i == lq7.l4) {
            invalidate();
            hl.e0(this.d, new bm0((byte) 12));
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

    public final void e(k89 k89Var, boolean z) {
        ox0 ox0Var = this.e;
        if (k89Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            ox0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            d0a d0aVar = (d0a) arrayList.get(i);
            long j = k89Var.h;
            k89 k89Var2 = d0aVar.a;
            long j2 = k89Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(k89Var2);
                }
                ox0Var.f();
                this.d.y0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(k89 k89Var);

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
        ofFloat.addUpdateListener(new q79(this, (byte) 12));
        this.H.setInterpolator(v43.h);
        this.H.setDuration(320L);
        this.H.addListener(new jg4((byte) 28, this, z));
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
        ef7 s1 = ef7.s1(i2);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i3);
                k89 d = k89.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String J1 = j != 0 ? s1.J1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    d0a d0aVar = new d0a();
                    d0aVar.a = d;
                    d0aVar.b = i4;
                    d0aVar.c = J1;
                    d0aVar.d = J1 == null ? -233 : J1.hashCode();
                    i = i3;
                    if (d0aVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(d0aVar);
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
        ox0 ox0Var = this.e;
        if (z) {
            g18.a(new c0a(this), true).c(ox0Var);
        } else {
            ox0Var.f();
        }
        boolean p = wec.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new j99(this, (byte) 29)).start();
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
            linearLayout2.setOnClickListener(new cr8(this, (byte) 17));
            this.f.setOrientation(0);
            c3f.b(this.f, 0.03f, 1.25f);
            xz9 xz9Var = new xz9(this, getContext());
            int i5 = xrb.o6;
            trb trbVar = this.c;
            vsb.X(xz9Var, i5, trbVar);
            xz9Var.setTextSize(1, 12.0f);
            xz9Var.setTypeface(hl.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = xrb.Xc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            gn2 gn2Var = new gn2(0, mutate);
            gn2Var.s = 0.0f;
            gn2Var.r = 0.0f;
            gn2Var.I = 0.94f;
            gn2Var.J = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(gn2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131754374, null));
            xz9Var.setText(spannableStringBuilder);
            xz9Var.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(9.0f), hl.M(4.0f));
            TextView textView = new TextView(getContext());
            vsb.X(textView, i5, trbVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(hl.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            gn2 gn2Var2 = new gn2(0, mutate2);
            gn2Var2.I = 0.76f;
            gn2Var2.J = 0.76f;
            gn2Var2.r = -hl.M(1.0f);
            gn2Var2.s = hl.M(1.0f);
            spannableString2.setSpan(gn2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(hl.M(5.66f), hl.M(4.0f), hl.M(9.0f), hl.M(4.0f));
            this.f.addView(xz9Var, rwe.r(-2, -2, 16));
            this.f.addView(textView, rwe.r(-2, -2, 16));
            this.f.setPadding(hl.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, rwe.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        lq7.f(i).b(this, lq7.i3);
        lq7.f(i).b(this, lq7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        lq7.f(i).n(this, lq7.i3);
        lq7.f(i).n(this, lq7.l4);
    }

    public void setShown(float f) {
        this.F = f;
        yz9 yz9Var = this.d;
        yz9Var.setPivotX(yz9Var.getWidth() / 2.0f);
        yz9Var.setPivotY(0.0f);
        yz9Var.setScaleX(hl.S1(0.8f, 1.0f, f));
        yz9Var.setScaleY(hl.S1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
