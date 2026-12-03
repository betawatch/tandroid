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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class a2a extends FrameLayout implements as7 {
    public static qd I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final stb c;
    public final s1a d;
    public final my0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public jm0 w;
    public mm0 x;
    public final Paint y;

    public a2a(Context context, e eVar, int i, long j, stb stbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = stbVar;
        this.E = j;
        ha9.n(stbVar);
        s1a s1aVar = new s1a(this, context, stbVar, (byte) 0);
        this.d = s1aVar;
        s1aVar.setPadding(pl.M(5.66f), 0, pl.M(5.66f), 0);
        s1aVar.setClipToPadding(false);
        w86 w86Var = new w86();
        w86Var.i1(0);
        s1aVar.setLayoutManager(w86Var);
        my0 my0Var = new my0(this, (byte) 9);
        this.e = my0Var;
        s1aVar.setAdapter(my0Var);
        s1aVar.setOverScrollMode(2);
        addView(s1aVar, sye.c(-1.0f, -1));
        s1aVar.setOnItemClickListener(new lq8(this, i, eVar, (byte) 1));
        s1aVar.setOnItemLongClickListener(new nn((Object) this, i, (Object) eVar, (Object) stbVar, (byte) 9));
        t1a t1aVar = new t1a();
        t1aVar.o(k63.h);
        t1aVar.n(320L);
        s1aVar.setItemAnimator(t1aVar);
        iw6.d0(i).b1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, stb stbVar) {
        SpannableString spannableString;
        e Q = LaunchActivity.Q();
        Activity X = pl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof psa) && ((psa) Q.getFragmentView()).R() > pl.M(20.0f);
        qd[] qdVarArr = new qd[1];
        ?? vdVar = z ? new vd(0, stbVar, context) : new AlertDialog$Builder(0, stbVar, context);
        String J1 = ah7.s1(i).J1(reaction);
        ga9 d = ga9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(pl.M(20.0f));
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new pm(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = tx3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) qf6.M0(TextUtils.isEmpty(J1) ? 2131745593 : 2131745581, null));
        qd qdVar = vdVar.a;
        qdVar.S = append;
        final u1a u1aVar = new u1a(context, stbVar);
        u1aVar.setOnEditorActionListener(new v1a(u1aVar, i, reaction, qdVarArr, currentFocus));
        iw6.d0(i).O(pl.G0(), true);
        u1aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        u1aVar.setText(J1);
        int i2 = wtb.j5;
        uub.X(u1aVar, i2, stbVar);
        uub.l(u1aVar, 34, wtb.Oi, stbVar);
        u1aVar.setHintText(qf6.M0(2131745594, null));
        u1aVar.setSingleLine(true);
        u1aVar.setFocusable(true);
        u1aVar.setInputType(TLObject.FLAG_14);
        uub.F(u1aVar, wtb.k6, wtb.l6, wtb.p7, stbVar);
        byte b2 = 6;
        u1aVar.setImeOptions(6);
        u1aVar.setBackgroundDrawable(null);
        u1aVar.setPadding(0, 0, pl.M(42.0f), 0);
        LinearLayout i3 = ep9.i(context, 1);
        TextView textView = new TextView(context);
        uub.X(textView, i2, stbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(qf6.M0(2131745592, null));
        i3.addView(textView, sye.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        i3.addView(u1aVar, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        vdVar.n(i3);
        qdVar.a = pl.M(292.0f);
        vdVar.j(qf6.M0(2131745658, null), new kf((Object) u1aVar, i, (Object) reaction, (byte) 15));
        vdVar.g(qf6.M0(2131752562, null), new dx9((byte) 16));
        if (z) {
            I = qdVar;
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new h51(currentFocus, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() { // from class: q1a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    u1a u1aVar2 = u1aVar;
                    switch (b3) {
                        case 0:
                            u1aVar2.requestFocus();
                            pl.G3(u1aVar2);
                            break;
                        default:
                            u1aVar2.requestFocus();
                            pl.G3(u1aVar2);
                            break;
                    }
                }
            });
            I.q(250L);
        } else {
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new jf8(u1aVar, b2));
            final byte b3 = 1;
            qdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: q1a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    u1a u1aVar2 = u1aVar;
                    switch (b32) {
                        case 0:
                            u1aVar2.requestFocus();
                            pl.G3(u1aVar2);
                            break;
                        default:
                            u1aVar2.requestFocus();
                            pl.G3(u1aVar2);
                            break;
                    }
                }
            });
            qdVarArr[0].show();
        }
        qdVarArr[0].k0 = false;
        u1aVar.setSelection(u1aVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(jm0 jm0Var, mm0 mm0Var) {
        this.w = jm0Var;
        this.x = mm0Var;
        float O = pl.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            hm0 c = jm0Var.c(linearLayout, null, false);
            c.q(h0e.o(this.c));
            c.t(pl.M(9.0f), pl.M(15.0f), pl.M(15.0f), pl.M(9.0f));
            c.v(pl.M(5.0f));
            c.r(pl.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.i3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
                return;
            }
            return;
        }
        if (i == es7.l4) {
            invalidate();
            pl.e0(this.d, new zm0((byte) 12));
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

    public final void e(ga9 ga9Var, boolean z) {
        my0 my0Var = this.e;
        if (ga9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            my0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            x1a x1aVar = (x1a) arrayList.get(i);
            long j = ga9Var.h;
            ga9 ga9Var2 = x1aVar.a;
            long j2 = ga9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(ga9Var2);
                }
                my0Var.f();
                this.d.z0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(ga9 ga9Var);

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
        ofFloat.addUpdateListener(new p89(this, (byte) 16));
        this.H.setInterpolator(k63.h);
        this.H.setDuration(320L);
        this.H.addListener(new ai4((byte) 28, this, z));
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
        ah7 s1 = ah7.s1(i2);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i3);
                ga9 d = ga9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String J1 = j != 0 ? s1.J1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    x1a x1aVar = new x1a();
                    x1aVar.a = d;
                    x1aVar.b = i4;
                    x1aVar.c = J1;
                    x1aVar.d = J1 == null ? -233 : J1.hashCode();
                    i = i3;
                    if (x1aVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(x1aVar);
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
        my0 my0Var = this.e;
        if (z) {
            b38.a(new w1a(this), true).c(my0Var);
        } else {
            my0Var.f();
        }
        boolean p = ygc.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new d1a(this, (byte) 3)).start();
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
            linearLayout2.setOnClickListener(new xs8(this, (byte) 17));
            this.f.setOrientation(0);
            d5f.b(this.f, 0.03f, 1.25f);
            r1a r1aVar = new r1a(this, getContext());
            int i5 = wtb.o6;
            stb stbVar = this.c;
            uub.X(r1aVar, i5, stbVar);
            r1aVar.setTextSize(1, 12.0f);
            r1aVar.setTypeface(pl.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = wtb.Xc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            no2 no2Var = new no2(0, mutate);
            no2Var.s = 0.0f;
            no2Var.r = 0.0f;
            no2Var.I = 0.94f;
            no2Var.J = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(no2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qf6.M0(2131754374, null));
            r1aVar.setText(spannableStringBuilder);
            r1aVar.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(9.0f), pl.M(4.0f));
            TextView textView = new TextView(getContext());
            uub.X(textView, i5, stbVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(pl.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qf6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            no2 no2Var2 = new no2(0, mutate2);
            no2Var2.I = 0.76f;
            no2Var2.J = 0.76f;
            no2Var2.r = -pl.M(1.0f);
            no2Var2.s = pl.M(1.0f);
            spannableString2.setSpan(no2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(pl.M(5.66f), pl.M(4.0f), pl.M(9.0f), pl.M(4.0f));
            this.f.addView(r1aVar, sye.r(-2, -2, 16));
            this.f.addView(textView, sye.r(-2, -2, 16));
            this.f.setPadding(pl.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, sye.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        es7.f(i).b(this, es7.i3);
        es7.f(i).b(this, es7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        es7.f(i).n(this, es7.i3);
        es7.f(i).n(this, es7.l4);
    }

    public void setShown(float f) {
        this.F = f;
        s1a s1aVar = this.d;
        s1aVar.setPivotX(s1aVar.getWidth() / 2.0f);
        s1aVar.setPivotY(0.0f);
        s1aVar.setScaleX(pl.T1(0.8f, 1.0f, f));
        s1aVar.setScaleY(pl.T1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
