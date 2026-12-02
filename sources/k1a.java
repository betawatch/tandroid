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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class k1a extends FrameLayout implements kr7 {
    public static hd I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final atb c;
    public final c1a d;
    public final zx0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public wl0 w;
    public zl0 x;
    public final Paint y;

    public k1a(Context context, e eVar, int i, long j, atb atbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = atbVar;
        this.E = j;
        p99.n(atbVar);
        c1a c1aVar = new c1a(this, context, atbVar, (byte) 0);
        this.d = c1aVar;
        c1aVar.setPadding(gl.M(5.66f), 0, gl.M(5.66f), 0);
        c1aVar.setClipToPadding(false);
        a86 a86Var = new a86();
        a86Var.i1(0);
        c1aVar.setLayoutManager(a86Var);
        zx0 zx0Var = new zx0(this, (byte) 9);
        this.e = zx0Var;
        c1aVar.setAdapter(zx0Var);
        c1aVar.setOverScrollMode(2);
        addView(c1aVar, vxe.c(-1.0f, -1));
        c1aVar.setOnItemClickListener(new wp8(this, i, eVar, (byte) 1));
        c1aVar.setOnItemLongClickListener(new zm((Object) this, i, (Object) eVar, (Object) atbVar, (byte) 9));
        d1a d1aVar = new d1a();
        d1aVar.o(q53.h);
        d1aVar.n(320L);
        c1aVar.setItemAnimator(d1aVar);
        nv6.d0(i).b1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, atb atbVar) {
        boolean z;
        SpannableString spannableString;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = gl.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        boolean z2 = Q != null && (Q.getFragmentView() instanceof wra) && ((wra) Q.getFragmentView()).Q() > gl.M(20.0f);
        hd[] hdVarArr = new hd[1];
        ?? mdVar = z2 ? new md(0, atbVar, context) : new AlertDialog$Builder(0, atbVar, context);
        String J1 = fg7.s1(i).J1(reaction);
        o99 d = o99.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(gl.M(20.0f));
        byte b = 17;
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            z = z2;
            spannableString2.setSpan(new gm(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            z = z2;
            spannableString = yw3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) ue6.M0(TextUtils.isEmpty(J1) ? 2131745596 : 2131745584, null));
        hd hdVar = mdVar.a;
        hdVar.S = append;
        final e1a e1aVar = new e1a(context, atbVar);
        e1aVar.setOnEditorActionListener(new f1a(e1aVar, i, reaction, hdVarArr, currentFocus));
        nv6.d0(i).O(gl.G0(), true);
        e1aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        e1aVar.setText(J1);
        int i2 = etb.j5;
        cub.X(e1aVar, i2, atbVar);
        cub.l(e1aVar, 34, etb.Oi, atbVar);
        e1aVar.setHintText(ue6.M0(2131745597, null));
        e1aVar.setSingleLine(true);
        e1aVar.setFocusable(true);
        e1aVar.setInputType(TLObject.FLAG_14);
        cub.F(e1aVar, etb.k6, etb.l6, etb.p7, atbVar);
        byte b2 = 6;
        e1aVar.setImeOptions(6);
        e1aVar.setBackgroundDrawable(null);
        e1aVar.setPadding(0, 0, gl.M(42.0f), 0);
        LinearLayout i3 = nm9.i(context, 1);
        TextView textView = new TextView(context);
        cub.X(textView, i2, atbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ue6.M0(2131745595, null));
        i3.addView(textView, vxe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        i3.addView(e1aVar, vxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        mdVar.n(i3);
        hdVar.a = gl.M(292.0f);
        mdVar.j(ue6.M0(2131745661, null), new af((Object) e1aVar, i, (Object) reaction, (byte) 15));
        mdVar.g(ue6.M0(2131752562, null), new ew9(b));
        if (z) {
            I = hdVar;
            r10 = 0;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new u41(currentFocus, (byte) 3));
            hd hdVar2 = I;
            final boolean z3 = false ? 1 : 0;
            hdVar2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: a1a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = z3;
                    e1a e1aVar2 = e1aVar;
                    switch (b3) {
                        case 0:
                            e1aVar2.requestFocus();
                            gl.F3(e1aVar2);
                            break;
                        default:
                            e1aVar2.requestFocus();
                            gl.F3(e1aVar2);
                            break;
                    }
                }
            });
            I.q(250L);
        } else {
            r10 = 0;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new te8(e1aVar, b2));
            final byte b3 = 1;
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: a1a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    e1a e1aVar2 = e1aVar;
                    switch (b32) {
                        case 0:
                            e1aVar2.requestFocus();
                            gl.F3(e1aVar2);
                            break;
                        default:
                            e1aVar2.requestFocus();
                            gl.F3(e1aVar2);
                            break;
                    }
                }
            });
            hdVarArr[0].show();
        }
        hdVarArr[r10].k0 = r10;
        e1aVar.setSelection(e1aVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(wl0 wl0Var, zl0 zl0Var) {
        this.w = wl0Var;
        this.x = zl0Var;
        float O = gl.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            ul0 c = wl0Var.c(linearLayout, null, false);
            c.q(izd.o(this.c));
            c.t(gl.M(9.0f), gl.M(15.0f), gl.M(15.0f), gl.M(9.0f));
            c.v(gl.M(5.0f));
            c.r(gl.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.i3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
                return;
            }
            return;
        }
        if (i == or7.l4) {
            invalidate();
            gl.e0(this.d, new mm0((byte) 12));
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

    public final void e(o99 o99Var, boolean z) {
        zx0 zx0Var = this.e;
        if (o99Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            zx0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            h1a h1aVar = (h1a) arrayList.get(i);
            long j = o99Var.h;
            o99 o99Var2 = h1aVar.a;
            long j2 = o99Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(o99Var2);
                }
                zx0Var.f();
                this.d.z0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(o99 o99Var);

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
        ofFloat.addUpdateListener(new x79(this, (byte) 16));
        this.H.setInterpolator(q53.h);
        this.H.setDuration(320L);
        this.H.addListener(new eh4((byte) 28, this, z));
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
        fg7 s1 = fg7.s1(i2);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i3);
                o99 d = o99.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String J1 = j != 0 ? s1.J1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    h1a h1aVar = new h1a();
                    h1aVar.a = d;
                    h1aVar.b = i4;
                    h1aVar.c = J1;
                    h1aVar.d = J1 == null ? -233 : J1.hashCode();
                    i = i3;
                    if (h1aVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(h1aVar);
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
        zx0 zx0Var = this.e;
        if (z) {
            l28.a(new g1a(this), true).c(zx0Var);
        } else {
            zx0Var.f();
        }
        boolean p = dgc.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new n0a(this, (byte) 3)).start();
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
            linearLayout2.setOnClickListener(new is8(this, (byte) 17));
            this.f.setOrientation(0);
            g4f.b(this.f, 0.03f, 1.25f);
            b1a b1aVar = new b1a(this, getContext());
            int i5 = etb.o6;
            atb atbVar = this.c;
            cub.X(b1aVar, i5, atbVar);
            b1aVar.setTextSize(1, 12.0f);
            b1aVar.setTypeface(gl.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = etb.Xc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            zn2 zn2Var = new zn2(0, mutate);
            zn2Var.s = 0.0f;
            zn2Var.r = 0.0f;
            zn2Var.I = 0.94f;
            zn2Var.J = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(zn2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.M0(2131754374, null));
            b1aVar.setText(spannableStringBuilder);
            b1aVar.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(9.0f), gl.M(4.0f));
            TextView textView = new TextView(getContext());
            cub.X(textView, i5, atbVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(gl.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            zn2 zn2Var2 = new zn2(0, mutate2);
            zn2Var2.I = 0.76f;
            zn2Var2.J = 0.76f;
            zn2Var2.r = -gl.M(1.0f);
            zn2Var2.s = gl.M(1.0f);
            spannableString2.setSpan(zn2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(gl.M(5.66f), gl.M(4.0f), gl.M(9.0f), gl.M(4.0f));
            this.f.addView(b1aVar, vxe.r(-2, -2, 16));
            this.f.addView(textView, vxe.r(-2, -2, 16));
            this.f.setPadding(gl.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, vxe.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        or7.f(i).b(this, or7.i3);
        or7.f(i).b(this, or7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        or7.f(i).n(this, or7.i3);
        or7.f(i).n(this, or7.l4);
    }

    public void setShown(float f) {
        this.F = f;
        c1a c1aVar = this.d;
        c1aVar.setPivotX(c1aVar.getWidth() / 2.0f);
        c1aVar.setPivotY(0.0f);
        c1aVar.setScaleX(gl.S1(0.8f, 1.0f, f));
        c1aVar.setScaleY(gl.S1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
