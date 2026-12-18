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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class fda extends FrameLayout implements r18 {
    public static ee L;
    public final long H;
    public float I;
    public float J;
    public ValueAnimator K;
    public final int a;
    public final e b;
    public final f6c c;
    public final mca d;
    public final kz0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public jn0 w;
    public nn0 x;
    public final Paint y;

    public fda(Context context, e eVar, int i, long j, f6c f6cVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        byte b = 1;
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = f6cVar;
        this.H = j;
        wk9.n(f6cVar);
        mca mcaVar = new mca(this, context, f6cVar, b);
        this.d = mcaVar;
        mcaVar.setPadding(cm.M(5.66f), 0, cm.M(5.66f), 0);
        mcaVar.setClipToPadding(false);
        ug6 ug6Var = new ug6();
        ug6Var.i1(0);
        mcaVar.setLayoutManager(ug6Var);
        kz0 kz0Var = new kz0(this, (byte) 9);
        this.e = kz0Var;
        mcaVar.setAdapter(kz0Var);
        mcaVar.setOverScrollMode(2);
        addView(mcaVar, zdf.c(-1.0f, -1));
        mcaVar.setOnItemClickListener(new u09(this, i, eVar, b));
        mcaVar.setOnItemLongClickListener(new bo((Object) this, i, (Object) eVar, (Object) f6cVar, (byte) 9));
        yca ycaVar = new yca();
        ycaVar.o(i83.h);
        ycaVar.n(320L);
        mcaVar.setItemAnimator(ycaVar);
        l47.d0(i).b1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, f6c f6cVar) {
        SpannableString spannableString;
        e Q = LaunchActivity.Q();
        Activity X = cm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof l4b) && ((l4b) Q.getFragmentView()).J() > cm.M(20.0f);
        ee[] eeVarArr = new ee[1];
        ?? jeVar = z ? new je(0, f6cVar, context) : new AlertDialog$Builder(0, f6cVar, context);
        String J1 = ep7.s1(i).J1(reaction);
        vk9 d = vk9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(cm.M(20.0f));
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new cn(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = m14.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) on6.M0(TextUtils.isEmpty(J1) ? 2131745485 : 2131745473, null));
        ee eeVar = jeVar.a;
        eeVar.V = append;
        final zca zcaVar = new zca(context, f6cVar);
        zcaVar.setOnEditorActionListener(new ada(zcaVar, i, reaction, eeVarArr, currentFocus));
        l47.d0(i).O(cm.G0(), true);
        zcaVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        zcaVar.setText(J1);
        int i2 = j6c.d5;
        m7c.X(zcaVar, i2, f6cVar);
        m7c.l(zcaVar, 34, j6c.Gi, f6cVar);
        zcaVar.setHintText(on6.M0(2131745486, null));
        zcaVar.setSingleLine(true);
        zcaVar.setFocusable(true);
        zcaVar.setInputType(TLObject.FLAG_14);
        m7c.F(zcaVar, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        byte b2 = 6;
        zcaVar.setImeOptions(6);
        zcaVar.setBackgroundDrawable(null);
        zcaVar.setPadding(0, 0, cm.M(42.0f), 0);
        LinearLayout k = le9.k(context, 1);
        TextView textView = new TextView(context);
        m7c.X(textView, i2, f6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(on6.M0(2131745484, null));
        k.addView(textView, zdf.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        k.addView(zcaVar, zdf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        jeVar.n(k);
        eeVar.a = cm.M(292.0f);
        jeVar.j(on6.M0(2131745550, null), new xf((Object) zcaVar, i, (Object) reaction, (byte) 15));
        jeVar.g(on6.M0(2131752564, null), new xt9((byte) 26));
        if (z) {
            L = eeVar;
            eeVarArr[0] = eeVar;
            eeVar.setOnDismissListener(new i61(currentFocus, (byte) 3));
            L.setOnShowListener(new DialogInterface.OnShowListener() { // from class: wca
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    zca zcaVar2 = zcaVar;
                    switch (b3) {
                        case 0:
                            zcaVar2.requestFocus();
                            cm.H3(zcaVar2);
                            break;
                        default:
                            zcaVar2.requestFocus();
                            cm.H3(zcaVar2);
                            break;
                    }
                }
            });
            L.r(250L);
        } else {
            eeVarArr[0] = eeVar;
            eeVar.setOnDismissListener(new rp8(zcaVar, b2));
            final byte b3 = 1;
            eeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: wca
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    zca zcaVar2 = zcaVar;
                    switch (b32) {
                        case 0:
                            zcaVar2.requestFocus();
                            cm.H3(zcaVar2);
                            break;
                        default:
                            zcaVar2.requestFocus();
                            cm.H3(zcaVar2);
                            break;
                    }
                }
            });
            eeVarArr[0].show();
        }
        eeVarArr[0].n0 = false;
        zcaVar.setSelection(zcaVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(jn0 jn0Var, nn0 nn0Var) {
        this.w = jn0Var;
        this.x = nn0Var;
        float O = cm.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            hn0 c = jn0Var.c(linearLayout, null, false);
            c.q(pfe.o(this.c));
            c.t(cm.M(9.0f), cm.M(15.0f), cm.M(15.0f), cm.M(9.0f));
            c.v(cm.M(5.0f));
            c.r(cm.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.k3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.H) {
                h(true);
                return;
            }
            return;
        }
        if (i == v18.n4) {
            invalidate();
            cm.e0(this.d, new ao0((byte) 12));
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

    public final void e(vk9 vk9Var, boolean z) {
        kz0 kz0Var = this.e;
        if (vk9Var == null) {
            this.h = 0L;
            if (z) {
                f(null);
            }
            kz0Var.f();
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i >= arrayList.size()) {
                return;
            }
            cda cdaVar = (cda) arrayList.get(i);
            long j = vk9Var.h;
            vk9 vk9Var2 = cdaVar.a;
            long j2 = vk9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(vk9Var2);
                }
                kz0Var.f();
                this.d.B0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(vk9 vk9Var);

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
        ofFloat.addUpdateListener(new v79(this, (byte) 24));
        this.K.setInterpolator(i83.h);
        this.K.setDuration(320L);
        this.K.addListener(new ro4((byte) 27, this, z));
        this.K.start();
    }

    public int getCurrentHeight() {
        return (int) (getMeasuredHeight() * this.I);
    }

    public void h(boolean z) {
        boolean z2;
        float f;
        int i;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = this.n;
        arrayList.clear();
        ArrayList arrayList2 = this.r;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        int i2 = this.a;
        ep7 s1 = ep7.s1(i2);
        long j = this.H;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i3);
                vk9 d = vk9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String J1 = j != 0 ? s1.J1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    cda cdaVar = new cda();
                    cdaVar.a = d;
                    cdaVar.b = i4;
                    cdaVar.c = J1;
                    cdaVar.d = J1 == null ? -233 : J1.hashCode();
                    i = i3;
                    if (cdaVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(cdaVar);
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
        kz0 kz0Var = this.e;
        if (z) {
            h18.a(new bda(this), true).c(kz0Var);
        } else {
            kz0Var.f();
        }
        boolean p = ztc.h(i2).p();
        this.s = !p;
        byte b = 16;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new w0a(this, b)).start();
                    return;
                } else {
                    linearLayout.setAlpha(1.0f);
                    this.f.setVisibility(0);
                    return;
                }
            }
            return;
        }
        if (this.f != null) {
            f = 1.0f;
        } else {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.f = linearLayout2;
            linearLayout2.setOnClickListener(new b19(this, (byte) 21));
            this.f.setOrientation(0);
            nkf.b(this.f, 0.03f, 1.25f);
            xca xcaVar = new xca(this, getContext());
            int i5 = j6c.i6;
            f6c f6cVar = this.c;
            m7c.X(xcaVar, i5, f6cVar);
            xcaVar.setTextSize(1, 12.0f);
            xcaVar.setTypeface(cm.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = j6c.Rc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            mq2 mq2Var = new mq2(0, mutate);
            mq2Var.s = 0.0f;
            mq2Var.r = 0.0f;
            mq2Var.L = 0.94f;
            mq2Var.M = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            f = 1.0f;
            spannableString.setSpan(mq2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131754374, null));
            xcaVar.setText(spannableStringBuilder);
            xcaVar.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(9.0f), cm.M(4.0f));
            TextView textView = new TextView(getContext());
            m7c.X(textView, i5, f6cVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(cm.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            mq2 mq2Var2 = new mq2(0, mutate2);
            mq2Var2.L = 0.76f;
            mq2Var2.M = 0.76f;
            mq2Var2.r = -cm.M(1.0f);
            mq2Var2.s = cm.M(1.0f);
            spannableString2.setSpan(mq2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(cm.M(5.66f), cm.M(4.0f), cm.M(9.0f), cm.M(4.0f));
            this.f.addView(xcaVar, zdf.r(-2, -2, 16));
            this.f.addView(textView, zdf.r(-2, -2, 16));
            this.f.setPadding(cm.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, zdf.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
        }
        if (z) {
            return;
        }
        this.f.setVisibility(0);
        this.f.setAlpha(0.0f);
        this.f.animate().alpha(f).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        v18.f(i).b(this, v18.k3);
        v18.f(i).b(this, v18.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v18.f(i).n(this, v18.k3);
        v18.f(i).n(this, v18.n4);
    }

    public void setShown(float f) {
        this.I = f;
        mca mcaVar = this.d;
        mcaVar.setPivotX(mcaVar.getWidth() / 2.0f);
        mcaVar.setPivotY(0.0f);
        mcaVar.setScaleX(cm.U1(0.8f, 1.0f, f));
        mcaVar.setScaleY(cm.U1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
