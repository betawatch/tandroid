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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class o5a extends FrameLayout implements qv7 {
    public static de I;
    public final long E;
    public float F;
    public float G;
    public ValueAnimator H;
    public final int a;
    public final e b;
    public final cyb c;
    public final zc9 d;
    public final wy0 e;
    public LinearLayout f;
    public long h;
    public final ArrayList n;
    public final ArrayList r;
    public boolean s;
    public tm0 w;
    public xm0 x;
    public final Paint y;

    public o5a(Context context, e eVar, int i, long j, cyb cybVar) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.y = new Paint(1);
        this.a = i;
        this.b = eVar;
        this.c = cybVar;
        this.E = j;
        be9.n(cybVar);
        zc9 zc9Var = new zc9(this, context, cybVar, (byte) 2);
        this.d = zc9Var;
        zc9Var.setPadding(bm.M(5.66f), 0, bm.M(5.66f), 0);
        zc9Var.setClipToPadding(false);
        qb6 qb6Var = new qb6();
        qb6Var.i1(0);
        zc9Var.setLayoutManager(qb6Var);
        wy0 wy0Var = new wy0(this, (byte) 9);
        this.e = wy0Var;
        zc9Var.setAdapter(wy0Var);
        zc9Var.setOverScrollMode(2);
        addView(zc9Var, l3f.c(-1.0f, -1));
        zc9Var.setOnItemClickListener(new cu8(this, i, eVar, (byte) 1));
        zc9Var.setOnItemLongClickListener(new ao((Object) this, i, (Object) eVar, (Object) cybVar, (byte) 9));
        h5a h5aVar = new h5a();
        h5aVar.o(f73.h);
        h5aVar.n(320L);
        zc9Var.setItemAnimator(h5aVar);
        sy6.d0(i).b1(false);
        h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.CharSequence] */
    public static void c(Context context, int i, TLRPC.Reaction reaction, cyb cybVar) {
        SpannableString spannableString;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof pwa) && ((pwa) Q.getFragmentView()).J() > bm.M(20.0f);
        de[] deVarArr = new de[1];
        ?? ieVar = z ? new ie(0, cybVar, context) : new AlertDialog$Builder(0, cybVar, context);
        String J1 = oj7.s1(i).J1(reaction);
        ae9 d = ae9.d(reaction);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(bm.M(20.0f));
        if (TextUtils.isEmpty(d.f)) {
            SpannableString spannableString2 = new SpannableString("😀");
            spannableString2.setSpan(new bn(d.g, textPaint.getFontMetricsInt()), 0, spannableString2.length(), 17);
            spannableString = spannableString2;
        } else {
            spannableString = ry3.m(d.f, textPaint.getFontMetricsInt(), false, null, 0);
        }
        SpannableStringBuilder append = new SpannableStringBuilder(spannableString).append((CharSequence) "  ").append((CharSequence) ki6.M0(TextUtils.isEmpty(J1) ? 2131745521 : 2131745509, null));
        de deVar = ieVar.a;
        deVar.S = append;
        final i5a i5aVar = new i5a(context, cybVar);
        i5aVar.setOnEditorActionListener(new j5a(i5aVar, i, reaction, deVarArr, currentFocus));
        sy6.d0(i).O(bm.G0(), true);
        i5aVar.setTextSize(1, 18.0f);
        if (J1 == null) {
            J1 = "";
        }
        i5aVar.setText(J1);
        int i2 = gyb.d5;
        izb.X(i5aVar, i2, cybVar);
        izb.l(i5aVar, 34, gyb.Gi, cybVar);
        i5aVar.setHintText(ki6.M0(2131745522, null));
        i5aVar.setSingleLine(true);
        i5aVar.setFocusable(true);
        i5aVar.setInputType(TLObject.FLAG_14);
        izb.F(i5aVar, gyb.e6, gyb.f6, gyb.j7, cybVar);
        byte b2 = 6;
        i5aVar.setImeOptions(6);
        i5aVar.setBackgroundDrawable(null);
        i5aVar.setPadding(0, 0, bm.M(42.0f), 0);
        LinearLayout i3 = ss9.i(context, 1);
        TextView textView = new TextView(context);
        izb.X(textView, i2, cybVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131745520, null));
        i3.addView(textView, l3f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        i3.addView(i5aVar, l3f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        ieVar.n(i3);
        deVar.a = bm.M(292.0f);
        ieVar.j(ki6.M0(2131745586, null), new wf((Object) i5aVar, i, (Object) reaction, (byte) 15));
        ieVar.g(ki6.M0(2131752564, null), new jy9((byte) 21));
        if (z) {
            I = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(currentFocus, (byte) 3));
            I.setOnShowListener(new DialogInterface.OnShowListener() { // from class: f5a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    i5a i5aVar2 = i5aVar;
                    switch (b3) {
                        case 0:
                            i5aVar2.requestFocus();
                            bm.H3(i5aVar2);
                            break;
                        default:
                            i5aVar2.requestFocus();
                            bm.H3(i5aVar2);
                            break;
                    }
                }
            });
            I.r(250L);
        } else {
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new bj8(i5aVar, b2));
            final byte b3 = 1;
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: f5a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b32 = b3;
                    i5a i5aVar2 = i5aVar;
                    switch (b32) {
                        case 0:
                            i5aVar2.requestFocus();
                            bm.H3(i5aVar2);
                            break;
                        default:
                            i5aVar2.requestFocus();
                            bm.H3(i5aVar2);
                            break;
                    }
                }
            });
            deVarArr[0].show();
        }
        deVarArr[0].k0 = false;
        i5aVar.setSelection(i5aVar.getText().length());
    }

    public final boolean a() {
        return !this.r.isEmpty() || this.s;
    }

    public abstract void b(boolean z);

    public final void d(tm0 tm0Var, xm0 xm0Var) {
        this.w = tm0Var;
        this.x = xm0Var;
        float O = bm.O(1.0f);
        Paint paint = this.y;
        paint.setStrokeWidth(O);
        paint.setStyle(Paint.Style.STROKE);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            rm0 c = tm0Var.c(linearLayout, null, false);
            c.q(u4e.o(this.c));
            c.t(bm.M(9.0f), bm.M(15.0f), bm.M(15.0f), bm.M(9.0f));
            c.v(bm.M(5.0f));
            c.r(bm.M(4.0f));
            linearLayout.setBackground(c);
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.k3) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue == 0 || longValue == this.E) {
                h(true);
                return;
            }
            return;
        }
        if (i == uv7.n4) {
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

    public final void e(ae9 ae9Var, boolean z) {
        wy0 wy0Var = this.e;
        if (ae9Var == null) {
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
            l5a l5aVar = (l5a) arrayList.get(i);
            long j = ae9Var.h;
            ae9 ae9Var2 = l5aVar.a;
            long j2 = ae9Var2.h;
            if (j == j2) {
                this.h = j2;
                if (z) {
                    f(ae9Var2);
                }
                wy0Var.f();
                this.d.A0(i);
                return;
            }
            i++;
        }
    }

    public abstract boolean f(ae9 ae9Var);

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
        ofFloat.addUpdateListener(new h29(this, (byte) 23));
        this.H.setInterpolator(f73.h);
        this.H.setDuration(320L);
        this.H.addListener(new gj4((byte) 28, this, z));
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
        oj7 s1 = oj7.s1(i2);
        long j = this.E;
        TLRPC.TL_messages_savedReactionsTags H1 = s1.H1(j, false);
        if (H1 != null) {
            int i3 = 0;
            z2 = false;
            while (i3 < H1.tags.size()) {
                TLRPC.TL_savedReactionTag tL_savedReactionTag = H1.tags.get(i3);
                ae9 d = ae9.d(tL_savedReactionTag.reaction);
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = H1;
                if (hashSet.contains(Long.valueOf(d.h)) || (j != 0 && tL_savedReactionTag.count <= 0)) {
                    i = i3;
                } else {
                    int i4 = tL_savedReactionTag.count;
                    String J1 = j != 0 ? s1.J1(tL_savedReactionTag.reaction) : tL_savedReactionTag.title;
                    l5a l5aVar = new l5a();
                    l5aVar.a = d;
                    l5aVar.b = i4;
                    l5aVar.c = J1;
                    l5aVar.d = J1 == null ? -233 : J1.hashCode();
                    i = i3;
                    if (l5aVar.a.h == this.h) {
                        z2 = true;
                    }
                    arrayList2.add(l5aVar);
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
            t68.a(new k5a(this), true).c(wy0Var);
        } else {
            wy0Var.f();
        }
        boolean p = ilc.h(i2).p();
        this.s = !p;
        if (p) {
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                if (z) {
                    linearLayout.animate().alpha(0.0f).withEndAction(new du9(this, (byte) 15)).start();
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
            linearLayout2.setOnClickListener(new su8(this, (byte) 20));
            this.f.setOrientation(0);
            v9f.b(this.f, 0.03f, 1.25f);
            g5a g5aVar = new g5a(this, getContext());
            int i5 = gyb.i6;
            cyb cybVar = this.c;
            izb.X(g5aVar, i5, cybVar);
            g5aVar.setTextSize(1, 12.0f);
            g5aVar.setTypeface(bm.o());
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
            int i6 = gyb.Rc;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            mutate.setColorFilter(new PorterDuffColorFilter(i6, mode));
            ip2 ip2Var = new ip2(0, mutate);
            ip2Var.s = 0.0f;
            ip2Var.r = 0.0f;
            ip2Var.I = 0.94f;
            ip2Var.J = 0.94f;
            SpannableString spannableString = new SpannableString("l");
            spannableString.setSpan(ip2Var, 0, spannableString.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131754374, null));
            g5aVar.setText(spannableStringBuilder);
            g5aVar.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(9.0f), bm.M(4.0f));
            TextView textView = new TextView(getContext());
            izb.X(textView, i5, cybVar);
            textView.setTextSize(1, 12.0f);
            textView.setTypeface(bm.o());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131754373, null));
            SpannableString spannableString2 = new SpannableString(">");
            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(i6, mode));
            ip2 ip2Var2 = new ip2(0, mutate2);
            ip2Var2.I = 0.76f;
            ip2Var2.J = 0.76f;
            ip2Var2.r = -bm.M(1.0f);
            ip2Var2.s = bm.M(1.0f);
            spannableString2.setSpan(ip2Var2, 0, spannableString2.length(), 17);
            spannableStringBuilder2.append((CharSequence) spannableString2);
            textView.setText(spannableStringBuilder2);
            textView.setPadding(bm.M(5.66f), bm.M(4.0f), bm.M(9.0f), bm.M(4.0f));
            this.f.addView(g5aVar, l3f.r(-2, -2, 16));
            this.f.addView(textView, l3f.r(-2, -2, 16));
            this.f.setPadding(bm.M(7.0f), 0, 0, 0);
            this.f.setClipToPadding(false);
            addView(this.f, l3f.d(-2, -1.0f, 19, 5.0f, 0.0f, 5.0f, 0.0f));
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
        uv7.f(i).b(this, uv7.k3);
        uv7.f(i).b(this, uv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        uv7.f(i).n(this, uv7.k3);
        uv7.f(i).n(this, uv7.n4);
    }

    public void setShown(float f) {
        this.F = f;
        zc9 zc9Var = this.d;
        zc9Var.setPivotX(zc9Var.getWidth() / 2.0f);
        zc9Var.setPivotY(0.0f);
        zc9Var.setScaleX(bm.U1(0.8f, 1.0f, f));
        zc9Var.setScaleY(bm.U1(0.8f, 1.0f, f));
        setAlpha(f);
        invalidate();
    }
}
