// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nee extends TableLayout implements tie {
    public final wie a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public float n;
    public ArrayList r;
    public ArrayList s;

    public nee(Context context, wie wieVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, nm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = wieVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final lee b(CharSequence charSequence) {
        vxa vxaVar = new vxa(getContext());
        int i = aje.A6;
        wie wieVar = this.a;
        cke.X(vxaVar, i, wieVar);
        cke.G(vxaVar, aje.Rc, wieVar);
        vxaVar.setTextSize(1, 14.0f);
        vxaVar.setText(nz3.m(charSequence, vxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        yv7.i(vxaVar);
        vxaVar.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        lee leeVar = new lee(this, vxaVar, true);
        tableRow.addView(leeVar, layoutParams);
        addView(tableRow);
        return leeVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        mn mnVar = new mn(getContext());
        cke.X(mnVar, aje.A6, this.a);
        mnVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        xa7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        mnVar.setText(xa7.P5(nz3.m(spannableStringBuilder, mnVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, mnVar.getPaint().getFontMetricsInt(), false));
        yv7.i(mnVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new lee(this, mnVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new mee(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new kee(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        r61 r61Var = new r61(getContext());
        int i = aje.A6;
        wie wieVar = this.a;
        cke.X(r61Var, i, wieVar);
        r61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nz3.m(charSequence, r61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) s61.b(str2, runnable, wieVar, num));
        }
        r61Var.setText(spannableStringBuilder);
        yv7.i(r61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new mee(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new kee(this, r61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, mee[] meeVarArr, r61[] r61VarArr) {
        r61 r61Var = new r61(getContext());
        cke.X(r61Var, aje.A6, this.a);
        r61Var.setTextSize(1, 14.0f);
        r61Var.setText(nz3.m(charSequence, r61Var.getPaint().getFontMetricsInt(), false, null, 0));
        yv7.i(r61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        mee meeVar = new mee(this, str);
        if (meeVarArr != null) {
            meeVarArr[0] = meeVar;
        }
        tableRow.addView(meeVar, layoutParams);
        tableRow.addView(new kee(this, r61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (r61VarArr != null) {
            r61VarArr[0] = r61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, ki6.a0(null, null, 2131742129, ki6.D0().r0().format(new Date(j)), ki6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, wmf wmfVar) {
        Context context = getContext();
        wie wieVar = this.a;
        r61 r61Var = new r61(context, wieVar);
        r61Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        r61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = aje.Rc;
        cke.X(r61Var, i, wieVar);
        cke.G(r61Var, i, wieVar);
        r61Var.setTextSize(1, 14.0f);
        r61Var.setSingleLine(true);
        r61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new cm(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        r61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            r61Var.S = new s61(str2, wmfVar, wieVar);
        }
        return m(r61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, r0b r0bVar, String str2, vmf vmfVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        kd6 kd6Var = new kd6(getContext(), null);
        kd6Var.setTypeface(nm.r1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        kd6Var.setTextSize(1, f);
        int i2 = aje.d5;
        wie wieVar = this.a;
        cke.X(kd6Var, i2, wieVar);
        kd6Var.setMaxLines(4);
        kd6Var.setSingleLine(false);
        kd6Var.setText(charSequence);
        kd6Var.setDisablePaddingsOffsetY(true);
        kd6Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(10.66f), nm.M(9.33f));
        frameLayout.addView(kd6Var, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            s61 s61Var = new s61(str2, vmfVar, wieVar);
            r61 r61Var = new r61(getContext(), wieVar);
            r61Var.setTextSize(1, f);
            r61Var.setPadding(0, nm.M(9.33f), 0, nm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(s61Var, 0, spannableString.length(), 33);
            r61Var.setText(spannableString);
            float f2 = (r0bVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) kd6Var.getLayoutParams()).rightMargin = nm.M(f2) + s61Var.a();
            frameLayout.addView(r61Var, nqh.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new l0b(kd6Var, r61Var, b));
        }
        if (r0bVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = aje.p6;
            cke.s(imageView, i3, wieVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new lde(charSequence, r0bVar, (byte) 2));
            cxh.a(imageView);
            wu9 d0 = aje.d0(aje.q1(0.1f, aje.u0(i3, wieVar)), 7, -1);
            yje K = cke.K(0.1f, i3);
            imageView.setBackground(d0);
            cke.j(imageView, d0, null, K, wieVar);
            frameLayout.addView(imageView, nqh.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, r0b r0bVar) {
        k(str, charSequence, i, r0bVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new mee(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new kee(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow n(String str, int i, long j, Runnable runnable, String str2, Runnable runnable2) {
        String str3;
        boolean z;
        String str4;
        boolean z2;
        boolean z3;
        Context context = getContext();
        wie wieVar = this.a;
        r61 r61Var = new r61(context, wieVar);
        r61Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        r61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = aje.xi;
        cke.X(r61Var, i2, wieVar);
        cke.G(r61Var, i2, wieVar);
        r61Var.setTextSize(1, 14.0f);
        r61Var.setSingleLine(true);
        r61Var.setDisablePaddingsOffsetY(true);
        fe0 fe0Var = new fe0(24.0f, i, r61Var);
        ImageReceiver imageReceiver = fe0Var.b;
        if (j == 2666000) {
            str4 = ki6.M0(2131744402, null);
            vo2 a = m7b.a(44, "anonymous");
            int M = nm.M(16.0f);
            int M2 = nm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z2 = false;
            z3 = false;
        } else if (n6f.C(j)) {
            str4 = ki6.M0(2131744378, null);
            vo2 a2 = m7b.a(44, "fragment");
            int M3 = nm.M(16.0f);
            int M4 = nm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.e0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
                z2 = b2 == null;
                String r = n6f.r(b2);
                fe0Var.e(b2);
                str4 = r;
            } else {
                tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = O0.title;
                    z = false;
                }
                fe0Var.b(O0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(fe0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new cm(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            r61Var.S = new s61(str2, runnable2, wieVar);
        }
        r61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(r61Var, str);
    }

    public final void o(String str, int i, long j, Runnable runnable) {
        n(str, i, j, runnable, null, null);
    }

    @Override // android.widget.TableLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        super.onLayout(z, i, i2, i3, i4);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.e;
        paint.setStyle(style);
        paint.setStrokeWidth(this.f);
        Paint.Style style2 = Paint.Style.FILL;
        Paint paint2 = this.d;
        paint2.setStyle(style2);
        int i5 = aje.Zh;
        wie wieVar = this.a;
        paint.setColor(aje.u0(i5, wieVar));
        paint2.setColor(aje.u0(aje.Yh, wieVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof mee) {
                        mee meeVar = (mee) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (meeVar.b != z3 || meeVar.c != z2) {
                            meeVar.b = z3;
                            meeVar.c = z2;
                            meeVar.invalidate();
                        }
                    } else if (childAt instanceof kee) {
                        kee keeVar = (kee) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (keeVar.b != z4 || keeVar.c != z5) {
                            keeVar.b = z4;
                            keeVar.c = z5;
                            keeVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (keeVar.d != z6 || keeVar.e != z2) {
                            keeVar.d = z6;
                            keeVar.e = z2;
                            keeVar.invalidate();
                        }
                    } else if (childAt instanceof lee) {
                        lee leeVar = (lee) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (leeVar.c != z7 || leeVar.d != z2) {
                            leeVar.c = z7;
                            leeVar.d = z2;
                            leeVar.invalidate();
                        }
                    }
                    i7++;
                }
            }
            i6++;
        }
    }

    @Override // android.widget.TableLayout, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.n > 0.0f) {
            int size = (int) (View.MeasureSpec.getSize(i) * this.n);
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3) instanceof TableRow ? ((TableRow) getChildAt(i3)).getChildAt(0) : null;
                if (childAt instanceof mee) {
                    mee meeVar = (mee) childAt;
                    int i4 = mee.d;
                    float f = 0.0f;
                    for (String str : meeVar.getText().toString().split("\\s+")) {
                        f = Math.max(f, meeVar.getPaint().measureText(str));
                    }
                    int max = Math.max(size, meeVar.getPaddingRight() + meeVar.getPaddingLeft() + ((int) Math.ceil(f)));
                    if (meeVar.getMaxWidth() != max) {
                        meeVar.setMaxWidth(max);
                    }
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public final TableRow p(String str, final int i, final long j, Runnable runnable) {
        String str2;
        boolean z;
        Context context = getContext();
        wie wieVar = this.a;
        final id6 id6Var = new id6(context, wieVar);
        id6Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        int i2 = aje.xi;
        cke.W(id6Var, i2, wieVar);
        id6Var.setLinkTextColor(aje.u0(i2, wieVar));
        id6Var.setTextSize(14);
        fe0 fe0Var = new fe0(24.0f, i, id6Var);
        ImageReceiver imageReceiver = fe0Var.b;
        if (j == 2666000) {
            str2 = ki6.M0(2131744402, null);
            vo2 a = m7b.a(44, "anonymous");
            int M = nm.M(16.0f);
            int M2 = nm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z = false;
        } else {
            if (n6f.C(j)) {
                str2 = ki6.M0(2131744378, null);
                vo2 a2 = m7b.a(44, "fragment");
                int M3 = nm.M(16.0f);
                int M4 = nm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.e0(a2);
            } else if (j >= 0) {
                qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
                String r = n6f.r(b2);
                fe0Var.e(b2);
                str2 = r;
            } else {
                tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
                String str3 = O0 == null ? "" : O0.title;
                fe0Var.b(O0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(fe0Var, 0, 1, 33);
        if (z) {
            id6Var.setClickable(true);
            spannableStringBuilder.setSpan(new cm(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = aje.u0(i2, wieVar);
        final an anVar = new an(nm.M(20.0f), id6Var);
        anVar.k(Integer.valueOf(u0));
        anVar.M = nm.M(12.0f);
        anVar.N = 0;
        if (this.r == null) {
            this.r = new ArrayList();
            this.s = new ArrayList();
        }
        this.r.add(id6Var);
        this.s.add(anVar);
        id6Var.addOnAttachStateChangeListener(new sq1(anVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        cke.x(this, mutate, i2, wieVar, PorterDuff.Mode.SRC_IN);
        d8f d8fVar = new d8f() { // from class: jee
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // d8f
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || n6f.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    qzc b22 = gj7.w1(i3).b2(Long.valueOf(j2));
                    emojiStatus = b22 != null ? b22.emoji_status : null;
                    if (b22 != null && b22.premium) {
                        z2 = true;
                        f = fj3.f(emojiStatus);
                        an anVar2 = anVar;
                        id6 id6Var2 = id6Var;
                        if (f == 0) {
                            anVar2.j(f, true);
                            anVar2.m(fj3.A(emojiStatus), true);
                            id6Var2.i(anVar2);
                        } else if (z2) {
                            anVar2.g(mutate, true);
                            anVar2.m(false, true);
                            id6Var2.i(anVar2);
                        } else {
                            id6Var2.i(null);
                        }
                        anVar2.k(Integer.valueOf(u0));
                    }
                } else {
                    tub O02 = gj7.w1(i3).O0(Long.valueOf(-j2));
                    emojiStatus = O02 != null ? O02.emoji_status : null;
                }
                z2 = false;
                f = fj3.f(emojiStatus);
                an anVar22 = anVar;
                id6 id6Var22 = id6Var;
                if (f == 0) {
                }
                anVar22.k(Integer.valueOf(u0));
            }
        };
        d8fVar.a(null);
        id6Var.i(anVar);
        yv7.f(i).h(id6Var, 2, d8fVar);
        yv7.f(i).h(id6Var, yv7.v5, d8fVar);
        id6Var.l(spannableStringBuilder, false);
        return m(id6Var, str);
    }

    @Override // tie
    public final void updateColors() {
        int i = aje.Zh;
        wie wieVar = this.a;
        this.e.setColor(aje.u0(i, wieVar));
        this.d.setColor(aje.u0(aje.Yh, wieVar));
        try {
            if (this.r != null && this.s != null) {
                int u0 = aje.u0(aje.xi, wieVar);
                for (int i2 = 0; i2 < this.r.size(); i2++) {
                    id6 id6Var = (id6) this.r.get(i2);
                    if (id6Var != null) {
                        id6Var.setLinkTextColor(u0);
                        id6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.s.size(); i3++) {
                    an anVar = (an) this.s.get(i3);
                    if (anVar != null) {
                        anVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.invalidate();
            if (childAt instanceof ViewGroup) {
                int i5 = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    if (i5 < viewGroup.getChildCount()) {
                        viewGroup.getChildAt(i5).invalidate();
                        i5++;
                    }
                }
            }
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
