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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class d4a extends FrameLayout implements nu7 {
    public static ce I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final ewb c;
    public final k3a d;
    public final wy0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public tm0 w;
    public xm0 x;
    public final Paint y;

    public d4a(Context context, e eVar, int i, long j, ewb ewbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        byte b = 1;
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = ewbVar;
        this.E = j;
        tc9.n(ewbVar);
        k3a k3aVar = new k3a(this, context, ewbVar, b);
        this.d = k3aVar;
        k3aVar.setPadding(am.M(5.66f), 0, am.M(5.66f), 0);
        k3aVar.setClipToPadding(false);
        pa6 pa6Var = new pa6();
        pa6Var.i1(0);
        k3aVar.setLayoutManager(pa6Var);
        wy0 wy0Var = new wy0(this, (byte) 9);
        this.e = wy0Var;
        k3aVar.setAdapter(wy0Var);
        k3aVar.setOverScrollMode(2);
        addView(k3aVar, b1f.c(-1.0f, -1));
        k3aVar.setOnItemClickListener(new ws8(this, i, eVar, b));
        k3aVar.setOnItemLongClickListener(new zn((Object) this, i, (Object) eVar, (Object) ewbVar, (byte) 9));
        w3a w3aVar = new w3a();
        w3aVar.o(r63.h);
        w3aVar.n(320L);
        k3aVar.setItemAnimator(w3aVar);
        rx6.d0(i).b1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, ewb ewbVar) {
        SpannableString spannableString;
        e Q = LaunchActivity.Q();
        Activity X = am.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof bva) && ((bva) Q.getFragmentView()).J() > am.M(20.0f);
        ce[] ceVarArr = new ce[1];
        ?? heVar = z ? new he(0, ewbVar, context) : new AlertDialog$Builder(0, ewbVar, context);
        String J1 = li7.s1(i).J1(reaction);
        sc9 d = sc9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(am.M(20.0f));
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new an(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = ay3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) jh6.M0(TextUtils.isEmpty(J1) ? 2131745537 : 2131745525, null));
        ce ceVar = heVar.a;
        ceVar.S = append;
        final x3a x3aVar = new x3a(context, ewbVar);
        x3aVar.setOnEditorActionListener(new y3a(x3aVar, i, reaction, ceVarArr, currentFocus));
        rx6.d0(i).O(am.G0(), true);
        x3aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        x3aVar.setText(J1);
        int i2 = jwb.j5;
        hxb.X(x3aVar, i2, ewbVar);
        hxb.l(x3aVar, 34, jwb.Mi, ewbVar);
        x3aVar.setHintText(jh6.M0(2131745538, null));
        x3aVar.setSingleLine(true);
        x3aVar.setFocusable(true);
        x3aVar.setInputType(TLObject.FLAG_14);
        hxb.F(x3aVar, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        byte b2 = 6;
        x3aVar.setImeOptions(6);
        x3aVar.setBackgroundDrawable(null);
        x3aVar.setPadding(0, 0, am.M(42.0f), 0);
        LinearLayout j = gp9.j(context, 1);
        TextView textView = new TextView(context);
        hxb.X(textView, i2, ewbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(jh6.M0(2131745536, null));
        j.addView(textView, b1f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(x3aVar, b1f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        heVar.n(j);
        ceVar.a = am.M(292.0f);
        heVar.j(jh6.M0(2131745602, null), new vf((Object) x3aVar, i, (Object) reaction, (byte) 15));
        heVar.g(jh6.M0(2131752564, null), new xw9((byte) 20));
        if (z) {
            I = ceVar;
            ceVarArr[0] = ceVar;
            ceVar.setOnDismissListener(new r51(currentFocus, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() { // from class: u3a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    x3a x3aVar2 = x3aVar;
                    switch (b3) {
                        case 0:
                            x3aVar2.requestFocus();
                            am.H3(x3aVar2);
                            break;
                        default:
                            x3aVar2.requestFocus();
                            am.H3(x3aVar2);
                            break;
                    }
                }
            });
            I.r(250L);
        } else {
            ceVarArr[0] = ceVar;
            ceVar.setOnDismissListener(new uh8(x3aVar, b2));
            final byte b3 = 1;
            ceVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: u3a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    x3a x3aVar2 = x3aVar;
                    switch (b32) {
                        case 0:
                            x3aVar2.requestFocus();
                            am.H3(x3aVar2);
                            break;
                        default:
                            x3aVar2.requestFocus();
                            am.H3(x3aVar2);
                            break;
                    }
                }
            });
            ceVarArr[0].show();
        }
        ceVarArr[0].k0 = false;
        x3aVar.setSelection(x3aVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(tm0 tm0Var, xm0 xm0Var) {
        this.w = tm0Var;
        this.x = xm0Var;
        float O = am.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            rm0 c = tm0Var.c(linearLayout, null, false);
            c.q(o2e.o(this.c));
            c.t(am.M(9.0f), am.M(15.0f), am.M(15.0f), am.M(9.0f));
            c.v(am.M(5.0f));
            c.r(am.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.k3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
                return;
            }
            return;
        }
        if (i == ru7.n4) {
            invalidate();
            am.e0(this.d, new jn0((byte) 12));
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

    public final void e(sc9 sc9Var, boolean z) {
        wy0 wy0Var = this.e;
        if (sc9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            wy0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            a4a a4aVar = (a4a) arrayList.get(i);
            long j = sc9Var.h;
            sc9 sc9Var2 = a4aVar.a;
            long j2 = sc9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(sc9Var2);
                }
                wy0Var.f();
                this.d.z0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(sc9 sc9Var);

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
        ofFloat.addUpdateListener(new e39(this, (byte) 22));
        this.H.setInterpolator(r63.h);
        this.H.setDuration(320L);
        this.H.addListener(new ri4((byte) 28, this, z));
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
        li7 s1 = li7.s1(i2);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i3);
                sc9 d = sc9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String J1 = j != 0 ? s1.J1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    a4a a4aVar = new a4a();
                    a4aVar.a = d;
                    a4aVar.b = i4;
                    a4aVar.c = J1;
                    a4aVar.d = J1 == null ? -233 : J1.hashCode();
                    i = i3;
                    if (a4aVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(a4aVar);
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
        wy0 wy0Var = this.e;
        if (z) {
            m58.a(new z3a(this), true).c(wy0Var);
        } else {
            wy0Var.f();
        }
        boolean p = djc.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new mw9(this, (byte) 11)).start();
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
            linearLayout2.setOnClickListener(new mt8(this, (byte) 21));
            this.f.setOrientation(0);
            n7f.b(this.f, 0.03f, 1.25f);
            v3a v3aVar = new v3a(this, getContext());
            int i5 = jwb.o6;
            ewb ewbVar = this.c;
            hxb.X(v3aVar, i5, ewbVar);
            v3aVar.setTextSize(1, 12.0f);
            v3aVar.setTypeface(am.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = jwb.Xc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            wo2 wo2Var = new wo2(0, mutate);
            wo2Var.s = 0.0f;
            wo2Var.r = 0.0f;
            wo2Var.I = 0.94f;
            wo2Var.J = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(wo2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131754374, null));
            v3aVar.setText(spannableStringBuilder);
            v3aVar.setPadding(am.M(4.0f), am.M(4.0f), am.M(9.0f), am.M(4.0f));
            TextView textView = new TextView(getContext());
            hxb.X(textView, i5, ewbVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(am.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            wo2 wo2Var2 = new wo2(0, mutate2);
            wo2Var2.I = 0.76f;
            wo2Var2.J = 0.76f;
            wo2Var2.r = -am.M(1.0f);
            wo2Var2.s = am.M(1.0f);
            spannableString2.setSpan(wo2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(am.M(5.66f), am.M(4.0f), am.M(9.0f), am.M(4.0f));
            this.f.addView(v3aVar, b1f.r(-2, -2, 16));
            this.f.addView(textView, b1f.r(-2, -2, 16));
            this.f.setPadding(am.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, b1f.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        ru7.f(i).b(this, ru7.k3);
        ru7.f(i).b(this, ru7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ru7.f(i).n(this, ru7.k3);
        ru7.f(i).n(this, ru7.n4);
    }

    public void setShown(float f) {
        this.F = f;
        k3a k3aVar = this.d;
        k3aVar.setPivotX(k3aVar.getWidth() / 2.0f);
        k3aVar.setPivotY(0.0f);
        k3aVar.setScaleX(am.U1(0.8f, 1.0f, f));
        k3aVar.setScaleY(am.U1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
