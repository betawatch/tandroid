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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class m4a extends FrameLayout implements zu7 {
    public static de I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final iwb c;
    public final t3a d;
    public final wy0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public sm0 w;
    public wm0 x;
    public final Paint y;

    public m4a(Context context, e eVar, int i, long j, iwb iwbVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        byte b = 1;
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = iwbVar;
        this.E = j;
        cd9.n(iwbVar);
        t3a t3aVar = new t3a(this, context, iwbVar, b);
        this.d = t3aVar;
        t3aVar.setPadding(bm.M(5.66f), 0, bm.M(5.66f), 0);
        t3aVar.setClipToPadding(false);
        ra6 ra6Var = new ra6();
        ra6Var.i1(0);
        t3aVar.setLayoutManager(ra6Var);
        wy0 wy0Var = new wy0(this, (byte) 10);
        this.e = wy0Var;
        t3aVar.setAdapter(wy0Var);
        t3aVar.setOverScrollMode(2);
        addView(t3aVar, k1f.c(-1.0f, -1));
        t3aVar.setOnItemClickListener(new gt8(this, i, eVar, b));
        t3aVar.setOnItemLongClickListener(new zn((Object) this, i, (Object) eVar, (Object) iwbVar, (byte) 9));
        f4a f4aVar = new f4a();
        f4aVar.o(t63.h);
        f4aVar.n(320L);
        t3aVar.setItemAnimator(f4aVar);
        dy6.d0(i).b1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, iwb iwbVar) {
        SpannableString spannableString;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof hva) && ((hva) Q.getFragmentView()).J() > bm.M(20.0f);
        de[] deVarArr = new de[1];
        ?? ieVar = z ? new ie(0, iwbVar, context) : new AlertDialog$Builder(0, iwbVar, context);
        String J1 = xi7.s1(i).J1(reaction);
        bd9 d = bd9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(bm.M(20.0f));
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new bn(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = dy3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) kh6.M0(TextUtils.isEmpty(J1) ? 2131745545 : 2131745533, null));
        de deVar = ieVar.a;
        deVar.S = append;
        final g4a g4aVar = new g4a(context, iwbVar);
        g4aVar.setOnEditorActionListener(new h4a(g4aVar, i, reaction, deVarArr, currentFocus));
        dy6.d0(i).O(bm.G0(), true);
        g4aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        g4aVar.setText(J1);
        int i2 = nwb.j5;
        lxb.X(g4aVar, i2, iwbVar);
        lxb.l(g4aVar, 34, nwb.Mi, iwbVar);
        g4aVar.setHintText(kh6.M0(2131745546, null));
        g4aVar.setSingleLine(true);
        g4aVar.setFocusable(true);
        g4aVar.setInputType(TLObject.FLAG_14);
        lxb.F(g4aVar, nwb.k6, nwb.l6, nwb.p7, iwbVar);
        byte b2 = 6;
        g4aVar.setImeOptions(6);
        g4aVar.setBackgroundDrawable(null);
        g4aVar.setPadding(0, 0, bm.M(42.0f), 0);
        LinearLayout j = op9.j(context, 1);
        TextView textView = new TextView(context);
        lxb.X(textView, i2, iwbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(kh6.M0(2131745544, null));
        j.addView(textView, k1f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        j.addView(g4aVar, k1f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        ieVar.n(j);
        deVar.a = bm.M(292.0f);
        ieVar.j(kh6.M0(2131745610, null), new wf((Object) g4aVar, i, (Object) reaction, (byte) 15));
        ieVar.g(kh6.M0(2131752563, null), new gx9((byte) 20));
        if (z) {
            I = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(currentFocus, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() { // from class: d4a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    g4a g4aVar2 = g4aVar;
                    switch (b3) {
                        case 0:
                            g4aVar2.requestFocus();
                            bm.H3(g4aVar2);
                            break;
                        default:
                            g4aVar2.requestFocus();
                            bm.H3(g4aVar2);
                            break;
                    }
                }
            });
            I.r(250L);
        } else {
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new di8(g4aVar, b2));
            final byte b3 = 1;
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: d4a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    g4a g4aVar2 = g4aVar;
                    switch (b32) {
                        case 0:
                            g4aVar2.requestFocus();
                            bm.H3(g4aVar2);
                            break;
                        default:
                            g4aVar2.requestFocus();
                            bm.H3(g4aVar2);
                            break;
                    }
                }
            });
            deVarArr[0].show();
        }
        deVarArr[0].k0 = false;
        g4aVar.setSelection(g4aVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(sm0 sm0Var, wm0 wm0Var) {
        this.w = sm0Var;
        this.x = wm0Var;
        float O = bm.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            qm0 c = sm0Var.c(linearLayout, null, false);
            c.q(v2e.o(this.c));
            c.t(bm.M(9.0f), bm.M(15.0f), bm.M(15.0f), bm.M(9.0f));
            c.v(bm.M(5.0f));
            c.r(bm.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.k3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
                return;
            }
            return;
        }
        if (i == dv7.n4) {
            invalidate();
            bm.e0(this.d, new jn0((byte) 12));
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

    public final void e(bd9 bd9Var, boolean z) {
        wy0 wy0Var = this.e;
        if (bd9Var == null) {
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
            j4a j4aVar = (j4a) arrayList.get(i);
            long j = bd9Var.h;
            bd9 bd9Var2 = j4aVar.a;
            long j2 = bd9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(bd9Var2);
                }
                wy0Var.f();
                this.d.z0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(bd9 bd9Var);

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
        ofFloat.addUpdateListener(new f09(this, (byte) 24));
        this.H.setInterpolator(t63.h);
        this.H.setDuration(320L);
        this.H.addListener(new si4((byte) 28, this, z));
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
        xi7 s1 = xi7.s1(i2);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i3);
                bd9 d = bd9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String J1 = j != 0 ? s1.J1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    j4a j4aVar = new j4a();
                    j4aVar.a = d;
                    j4aVar.b = i4;
                    j4aVar.c = J1;
                    j4aVar.d = J1 == null ? -233 : J1.hashCode();
                    i = i3;
                    if (j4aVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(j4aVar);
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
            x58.a(new i4a(this), true).c(wy0Var);
        } else {
            wy0Var.f();
        }
        boolean p = njc.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new ku9(this, (byte) 13)).start();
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
            linearLayout2.setOnClickListener(new zt8(this, (byte) 20));
            this.f.setOrientation(0);
            w7f.b(this.f, 0.03f, 1.25f);
            e4a e4aVar = new e4a(this, getContext());
            int i5 = nwb.o6;
            iwb iwbVar = this.c;
            lxb.X(e4aVar, i5, iwbVar);
            e4aVar.setTextSize(1, 12.0f);
            e4aVar.setTypeface(bm.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = nwb.Xc;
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.M0(2131754374, null));
            e4aVar.setText(spannableStringBuilder);
            e4aVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(9.0f), bm.M(4.0f));
            TextView textView = new TextView(getContext());
            lxb.X(textView, i5, iwbVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(bm.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            wo2 wo2Var2 = new wo2(0, mutate2);
            wo2Var2.I = 0.76f;
            wo2Var2.J = 0.76f;
            wo2Var2.r = -bm.M(1.0f);
            wo2Var2.s = bm.M(1.0f);
            spannableString2.setSpan(wo2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(bm.M(5.66f), bm.M(4.0f), bm.M(9.0f), bm.M(4.0f));
            this.f.addView(e4aVar, k1f.r(-2, -2, 16));
            this.f.addView(textView, k1f.r(-2, -2, 16));
            this.f.setPadding(bm.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, k1f.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        dv7.f(i).b(this, dv7.k3);
        dv7.f(i).b(this, dv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        dv7.f(i).n(this, dv7.k3);
        dv7.f(i).n(this, dv7.n4);
    }

    public void setShown(float f) {
        this.F = f;
        t3a t3aVar = this.d;
        t3aVar.setPivotX(t3aVar.getWidth() / 2.0f);
        t3aVar.setPivotY(0.0f);
        t3aVar.setScaleX(bm.U1(0.8f, 1.0f, f));
        t3aVar.setScaleY(bm.U1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
