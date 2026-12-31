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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mqe extends TableLayout implements tue {
    public final wue a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public float n;
    public ArrayList r;
    public ArrayList s;

    public mqe(Context context, wue wueVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, pm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = wueVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final kqe b(CharSequence charSequence) {
        ysa ysaVar = new ysa(getContext());
        int i = ave.A6;
        wue wueVar = this.a;
        bwe.X(ysaVar, i, wueVar);
        bwe.G(ysaVar, ave.Rc, wueVar);
        ysaVar.setTextSize(1, 14.0f);
        ysaVar.setText(wx3.m(charSequence, ysaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ws7.i(ysaVar);
        ysaVar.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        kqe kqeVar = new kqe(this, ysaVar, true);
        tableRow.addView(kqeVar, layoutParams);
        addView(tableRow);
        return kqeVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        on onVar = new on(getContext());
        bwe.X(onVar, ave.A6, this.a);
        onVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        z77.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        onVar.setText(z77.Q5(wx3.m(spannableStringBuilder, onVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, onVar.getPaint().getFontMetricsInt(), false));
        ws7.i(onVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new kqe(this, onVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new lqe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new jqe(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        g61 g61Var = new g61(getContext());
        int i = ave.A6;
        wue wueVar = this.a;
        bwe.X(g61Var, i, wueVar);
        g61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wx3.m(charSequence, g61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) h61.b(str2, runnable, wueVar, num));
        }
        g61Var.setText(spannableStringBuilder);
        ws7.i(g61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new lqe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new jqe(this, g61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, lqe[] lqeVarArr, g61[] g61VarArr) {
        g61 g61Var = new g61(getContext());
        bwe.X(g61Var, ave.A6, this.a);
        g61Var.setTextSize(1, 14.0f);
        g61Var.setText(wx3.m(charSequence, g61Var.getPaint().getFontMetricsInt(), false, null, 0));
        ws7.i(g61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        lqe lqeVar = new lqe(this, str);
        if (lqeVarArr != null) {
            lqeVarArr[0] = lqeVar;
        }
        tableRow.addView(lqeVar, layoutParams);
        tableRow.addView(new jqe(this, g61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (g61VarArr != null) {
            g61VarArr[0] = g61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(j)), rf6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, tyf tyfVar) {
        Context context = getContext();
        wue wueVar = this.a;
        g61 g61Var = new g61(context, wueVar);
        g61Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        g61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = ave.Rc;
        bwe.X(g61Var, i, wueVar);
        bwe.G(g61Var, i, wueVar);
        g61Var.setTextSize(1, 14.0f);
        g61Var.setSingleLine(true);
        g61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new em(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        g61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            g61Var.S = new h61(str2, tyfVar, wueVar);
        }
        return m(g61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, jua juaVar, String str2, syf syfVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        aa6 aa6Var = new aa6(getContext(), null);
        aa6Var.setTypeface(pm.r1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        aa6Var.setTextSize(1, f);
        int i2 = ave.d5;
        wue wueVar = this.a;
        bwe.X(aa6Var, i2, wueVar);
        aa6Var.setMaxLines(4);
        aa6Var.setSingleLine(false);
        aa6Var.setText(charSequence);
        aa6Var.setDisablePaddingsOffsetY(true);
        aa6Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(10.66f), pm.M(9.33f));
        frameLayout.addView(aa6Var, g2i.d(-1, -1.0f, ws7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            h61 h61Var = new h61(str2, syfVar, wueVar);
            g61 g61Var = new g61(getContext(), wueVar);
            g61Var.setTextSize(1, f);
            g61Var.setPadding(0, pm.M(9.33f), 0, pm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(h61Var, 0, spannableString.length(), 33);
            g61Var.setText(spannableString);
            float f2 = (juaVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) aa6Var.getLayoutParams()).rightMargin = pm.M(f2) + h61Var.a();
            frameLayout.addView(g61Var, g2i.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new rva(aa6Var, g61Var, b));
        }
        if (juaVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = ave.p6;
            bwe.s(imageView, i3, wueVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new kpe(charSequence, juaVar, b));
            u8i.a(imageView);
            rq9 d0 = ave.d0(ave.q1(0.1f, ave.u0(i3, wueVar)), 7, -1);
            xve K = bwe.K(0.1f, i3);
            imageView.setBackground(d0);
            bwe.j(imageView, d0, null, K, wueVar);
            frameLayout.addView(imageView, g2i.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, jua juaVar) {
        k(str, charSequence, i, juaVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new lqe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new jqe(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        wue wueVar = this.a;
        g61 g61Var = new g61(context, wueVar);
        g61Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        g61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = ave.xi;
        bwe.X(g61Var, i2, wueVar);
        bwe.G(g61Var, i2, wueVar);
        g61Var.setTextSize(1, 14.0f);
        g61Var.setSingleLine(true);
        g61Var.setDisablePaddingsOffsetY(true);
        ae0 ae0Var = new ae0(24.0f, i, g61Var);
        ImageReceiver imageReceiver = ae0Var.b;
        if (j == 2666000) {
            str4 = rf6.M0(2131744367, null);
            in2 a = h2b.a(44, "anonymous");
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z2 = false;
            z3 = false;
        } else if (iif.C(j)) {
            str4 = rf6.M0(2131744343, null);
            in2 a2 = h2b.a(44, "fragment");
            int M3 = pm.M(16.0f);
            int M4 = pm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.e0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
                z2 = b2 == null;
                String r = iif.r(b2);
                ae0Var.e(b2);
                str4 = r;
            } else {
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = O0.title;
                    z = false;
                }
                ae0Var.b(O0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new em(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            g61Var.S = new h61(str2, runnable2, wueVar);
        }
        g61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(g61Var, str);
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
        int i5 = ave.Zh;
        wue wueVar = this.a;
        paint.setColor(ave.u0(i5, wueVar));
        paint2.setColor(ave.u0(ave.Yh, wueVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof lqe) {
                        lqe lqeVar = (lqe) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (lqeVar.b != z3 || lqeVar.c != z2) {
                            lqeVar.b = z3;
                            lqeVar.c = z2;
                            lqeVar.invalidate();
                        }
                    } else if (childAt instanceof jqe) {
                        jqe jqeVar = (jqe) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (jqeVar.b != z4 || jqeVar.c != z5) {
                            jqeVar.b = z4;
                            jqeVar.c = z5;
                            jqeVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (jqeVar.d != z6 || jqeVar.e != z2) {
                            jqeVar.d = z6;
                            jqeVar.e = z2;
                            jqeVar.invalidate();
                        }
                    } else if (childAt instanceof kqe) {
                        kqe kqeVar = (kqe) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (kqeVar.c != z7 || kqeVar.d != z2) {
                            kqeVar.c = z7;
                            kqeVar.d = z2;
                            kqeVar.invalidate();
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
                if (childAt instanceof lqe) {
                    lqe lqeVar = (lqe) childAt;
                    int i4 = lqe.d;
                    float f = 0.0f;
                    for (String str : lqeVar.getText().toString().split("\\s+")) {
                        f = Math.max(f, lqeVar.getPaint().measureText(str));
                    }
                    int max = Math.max(size, lqeVar.getPaddingRight() + lqeVar.getPaddingLeft() + ((int) Math.ceil(f)));
                    if (lqeVar.getMaxWidth() != max) {
                        lqeVar.setMaxWidth(max);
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
        wue wueVar = this.a;
        final y96 y96Var = new y96(context, wueVar);
        y96Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        int i2 = ave.xi;
        bwe.W(y96Var, i2, wueVar);
        y96Var.setLinkTextColor(ave.u0(i2, wueVar));
        y96Var.setTextSize(14);
        ae0 ae0Var = new ae0(24.0f, i, y96Var);
        ImageReceiver imageReceiver = ae0Var.b;
        if (j == 2666000) {
            str2 = rf6.M0(2131744367, null);
            in2 a = h2b.a(44, "anonymous");
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z = false;
        } else {
            if (iif.C(j)) {
                str2 = rf6.M0(2131744343, null);
                in2 a2 = h2b.a(44, "fragment");
                int M3 = pm.M(16.0f);
                int M4 = pm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.e0(a2);
            } else if (j >= 0) {
                s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
                String r = iif.r(b2);
                ae0Var.e(b2);
                str2 = r;
            } else {
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
                String str3 = O0 == null ? "" : O0.title;
                ae0Var.b(O0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
        if (z) {
            y96Var.setClickable(true);
            spannableStringBuilder.setSpan(new em(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = ave.u0(i2, wueVar);
        final cn cnVar = new cn(pm.M(20.0f), y96Var);
        cnVar.k(Integer.valueOf(u0));
        cnVar.M = pm.M(12.0f);
        cnVar.N = 0;
        if (this.r == null) {
            this.r = new ArrayList();
            this.s = new ArrayList();
        }
        this.r.add(y96Var);
        this.s.add(cnVar);
        y96Var.addOnAttachStateChangeListener(new bq1(cnVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        bwe.x(this, mutate, i2, wueVar, PorterDuff.Mode.SRC_IN);
        yjf yjfVar = new yjf() { // from class: iqe
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // yjf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                rwb rwbVar;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || iif.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    s8d b22 = gg7.w1(i3).b2(Long.valueOf(j2));
                    rwbVar = b22 != null ? b22.emoji_status : null;
                    if (b22 != null && b22.premium) {
                        z2 = true;
                        f = nth.f(rwbVar);
                        cn cnVar2 = cnVar;
                        y96 y96Var2 = y96Var;
                        if (f == 0) {
                            cnVar2.j(f, true);
                            cnVar2.m(nth.A(rwbVar), true);
                            y96Var2.i(cnVar2);
                        } else if (z2) {
                            cnVar2.g(mutate, true);
                            cnVar2.m(false, true);
                            y96Var2.i(cnVar2);
                        } else {
                            y96Var2.i(null);
                        }
                        cnVar2.k(Integer.valueOf(u0));
                    }
                } else {
                    iqb O02 = gg7.w1(i3).O0(Long.valueOf(-j2));
                    rwbVar = O02 != null ? O02.emoji_status : null;
                }
                z2 = false;
                f = nth.f(rwbVar);
                cn cnVar22 = cnVar;
                y96 y96Var22 = y96Var;
                if (f == 0) {
                }
                cnVar22.k(Integer.valueOf(u0));
            }
        };
        yjfVar.a(null);
        y96Var.i(cnVar);
        ws7.f(i).h(y96Var, 2, yjfVar);
        ws7.f(i).h(y96Var, ws7.v5, yjfVar);
        y96Var.l(spannableStringBuilder, false);
        return m(y96Var, str);
    }

    @Override // tue
    public final void updateColors() {
        int i = ave.Zh;
        wue wueVar = this.a;
        this.e.setColor(ave.u0(i, wueVar));
        this.d.setColor(ave.u0(ave.Yh, wueVar));
        try {
            if (this.r != null && this.s != null) {
                int u0 = ave.u0(ave.xi, wueVar);
                for (int i2 = 0; i2 < this.r.size(); i2++) {
                    y96 y96Var = (y96) this.r.get(i2);
                    if (y96Var != null) {
                        y96Var.setLinkTextColor(u0);
                        y96Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.s.size(); i3++) {
                    cn cnVar = (cn) this.s.get(i3);
                    if (cnVar != null) {
                        cnVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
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

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
