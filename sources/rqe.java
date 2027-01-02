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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rqe extends TableLayout implements xue {
    public final ave a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public float n;
    public ArrayList r;
    public ArrayList s;

    public rqe(Context context, ave aveVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, pm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = aveVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final pqe b(CharSequence charSequence) {
        coa coaVar = new coa(getContext());
        int i = eve.A6;
        ave aveVar = this.a;
        fwe.X(coaVar, i, aveVar);
        fwe.G(coaVar, eve.Rc, aveVar);
        coaVar.setTextSize(1, 14.0f);
        coaVar.setText(lw3.m(charSequence, coaVar.getPaint().getFontMetricsInt(), false, null, 0));
        jq7.i(coaVar);
        coaVar.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        pqe pqeVar = new pqe(this, coaVar, true);
        tableRow.addView(pqeVar, layoutParams);
        addView(tableRow);
        return pqeVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        on onVar = new on(getContext());
        fwe.X(onVar, eve.A6, this.a);
        onVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        n57.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        onVar.setText(n57.Q5(lw3.m(spannableStringBuilder, onVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, onVar.getPaint().getFontMetricsInt(), false));
        jq7.i(onVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new pqe(this, onVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new qqe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new oqe(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        a61 a61Var = new a61(getContext());
        int i = eve.A6;
        ave aveVar = this.a;
        fwe.X(a61Var, i, aveVar);
        a61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lw3.m(charSequence, a61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) b61.b(str2, runnable, aveVar, num));
        }
        a61Var.setText(spannableStringBuilder);
        jq7.i(a61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new qqe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new oqe(this, a61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, qqe[] qqeVarArr, a61[] a61VarArr) {
        a61 a61Var = new a61(getContext());
        fwe.X(a61Var, eve.A6, this.a);
        a61Var.setTextSize(1, 14.0f);
        a61Var.setText(lw3.m(charSequence, a61Var.getPaint().getFontMetricsInt(), false, null, 0));
        jq7.i(a61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        qqe qqeVar = new qqe(this, str);
        if (qqeVarArr != null) {
            qqeVarArr[0] = qqeVar;
        }
        tableRow.addView(qqeVar, layoutParams);
        tableRow.addView(new oqe(this, a61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (a61VarArr != null) {
            a61VarArr[0] = a61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, md6.a0(null, null, 2131742030, md6.D0().r0().format(new Date(j)), md6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, String str2, Runnable runnable, String str3, pyf pyfVar) {
        Context context = getContext();
        ave aveVar = this.a;
        a61 a61Var = new a61(context, aveVar);
        a61Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        a61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = eve.Rc;
        fwe.X(a61Var, i, aveVar);
        fwe.G(a61Var, i, aveVar);
        a61Var.setTextSize(1, 14.0f);
        a61Var.setSingleLine(true);
        a61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        spannableStringBuilder.setSpan(new em(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        a61Var.setText(spannableStringBuilder);
        if (str3 != null) {
            a61Var.S = new b61(str3, pyfVar, aveVar);
        }
        return m(a61Var, str);
    }

    public final void j(String str, String str2, Runnable runnable) {
        i(str, str2, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, npa npaVar, String str2, nsf nsfVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        x76 x76Var = new x76(getContext(), null);
        x76Var.setTypeface(pm.r1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        x76Var.setTextSize(1, f);
        int i2 = eve.d5;
        ave aveVar = this.a;
        fwe.X(x76Var, i2, aveVar);
        x76Var.setMaxLines(4);
        x76Var.setSingleLine(false);
        x76Var.setText(charSequence);
        x76Var.setDisablePaddingsOffsetY(true);
        x76Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(10.66f), pm.M(9.33f));
        frameLayout.addView(x76Var, f2i.d(-1, -1.0f, jq7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            b61 b61Var = new b61(str2, nsfVar, aveVar);
            a61 a61Var = new a61(getContext(), aveVar);
            a61Var.setTextSize(1, f);
            a61Var.setPadding(0, pm.M(9.33f), 0, pm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(b61Var, 0, spannableString.length(), 33);
            a61Var.setText(spannableString);
            float f2 = (npaVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) x76Var.getLayoutParams()).rightMargin = pm.M(f2) + b61Var.a();
            frameLayout.addView(a61Var, f2i.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new vqa(x76Var, a61Var, b));
        }
        if (npaVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = eve.p6;
            fwe.s(imageView, i3, aveVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new ppe(charSequence, npaVar, b));
            bai.a(imageView);
            km9 d0 = eve.d0(eve.q1(0.1f, eve.u0(i3, aveVar)), 7, -1);
            bwe K = fwe.K(0.1f, i3);
            imageView.setBackground(d0);
            fwe.j(imageView, d0, null, K, aveVar);
            frameLayout.addView(imageView, f2i.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, npa npaVar) {
        k(str, charSequence, i, npaVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new qqe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new oqe(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        ave aveVar = this.a;
        a61 a61Var = new a61(context, aveVar);
        a61Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        a61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = eve.xi;
        fwe.X(a61Var, i2, aveVar);
        fwe.G(a61Var, i2, aveVar);
        a61Var.setTextSize(1, 14.0f);
        a61Var.setSingleLine(true);
        a61Var.setDisablePaddingsOffsetY(true);
        zd0 zd0Var = new zd0(24.0f, i, a61Var);
        ImageReceiver imageReceiver = zd0Var.b;
        if (j == 2666000) {
            str4 = md6.M0(2131744363, null);
            mm2 a = ixa.a(44, "anonymous");
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z2 = false;
            z3 = false;
        } else if (hif.C(j)) {
            str4 = md6.M0(2131744334, null);
            mm2 a2 = ixa.a(44, "fragment");
            int M3 = pm.M(16.0f);
            int M4 = pm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.e0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
                z2 = b2 == null;
                String r = hif.r(b2);
                zd0Var.e(b2);
                str4 = r;
            } else {
                jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = O0.title;
                    z = false;
                }
                zd0Var.b(O0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(zd0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new em(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            a61Var.S = new b61(str2, runnable2, aveVar);
        }
        a61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(a61Var, str);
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
        int i5 = eve.Zh;
        ave aveVar = this.a;
        paint.setColor(eve.u0(i5, aveVar));
        paint2.setColor(eve.u0(eve.Yh, aveVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof qqe) {
                        qqe qqeVar = (qqe) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (qqeVar.b != z3 || qqeVar.c != z2) {
                            qqeVar.b = z3;
                            qqeVar.c = z2;
                            qqeVar.invalidate();
                        }
                    } else if (childAt instanceof oqe) {
                        oqe oqeVar = (oqe) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (oqeVar.b != z4 || oqeVar.c != z5) {
                            oqeVar.b = z4;
                            oqeVar.c = z5;
                            oqeVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (oqeVar.d != z6 || oqeVar.e != z2) {
                            oqeVar.d = z6;
                            oqeVar.e = z2;
                            oqeVar.invalidate();
                        }
                    } else if (childAt instanceof pqe) {
                        pqe pqeVar = (pqe) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (pqeVar.c != z7 || pqeVar.d != z2) {
                            pqeVar.c = z7;
                            pqeVar.d = z2;
                            pqeVar.invalidate();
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
                if (childAt instanceof qqe) {
                    qqe qqeVar = (qqe) childAt;
                    int i4 = qqe.d;
                    float f = 0.0f;
                    for (String str : qqeVar.getText().toString().split("\\s+")) {
                        f = Math.max(f, qqeVar.getPaint().measureText(str));
                    }
                    int max = Math.max(size, qqeVar.getPaddingRight() + qqeVar.getPaddingLeft() + ((int) Math.ceil(f)));
                    if (qqeVar.getMaxWidth() != max) {
                        qqeVar.setMaxWidth(max);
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
        ave aveVar = this.a;
        final v76 v76Var = new v76(context, aveVar);
        v76Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        int i2 = eve.xi;
        fwe.W(v76Var, i2, aveVar);
        v76Var.setLinkTextColor(eve.u0(i2, aveVar));
        v76Var.setTextSize(14);
        zd0 zd0Var = new zd0(24.0f, i, v76Var);
        ImageReceiver imageReceiver = zd0Var.b;
        if (j == 2666000) {
            str2 = md6.M0(2131744363, null);
            mm2 a = ixa.a(44, "anonymous");
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z = false;
        } else {
            if (hif.C(j)) {
                str2 = md6.M0(2131744334, null);
                mm2 a2 = ixa.a(44, "fragment");
                int M3 = pm.M(16.0f);
                int M4 = pm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.e0(a2);
            } else if (j >= 0) {
                w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
                String r = hif.r(b2);
                zd0Var.e(b2);
                str2 = r;
            } else {
                jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
                String str3 = O0 == null ? "" : O0.title;
                zd0Var.b(O0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(zd0Var, 0, 1, 33);
        if (z) {
            v76Var.setClickable(true);
            spannableStringBuilder.setSpan(new em(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = eve.u0(i2, aveVar);
        final cn cnVar = new cn(pm.M(20.0f), v76Var);
        cnVar.k(Integer.valueOf(u0));
        cnVar.M = pm.M(12.0f);
        cnVar.N = 0;
        if (this.r == null) {
            this.r = new ArrayList();
            this.s = new ArrayList();
        }
        this.r.add(v76Var);
        this.s.add(cnVar);
        v76Var.addOnAttachStateChangeListener(new up1(cnVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        fwe.x(this, mutate, i2, aveVar, PorterDuff.Mode.SRC_IN);
        xjf xjfVar = new xjf() { // from class: nqe
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // xjf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                xtb xtbVar;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || hif.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    w8d b22 = rd7.w1(i3).b2(Long.valueOf(j2));
                    xtbVar = b22 != null ? b22.emoji_status : null;
                    if (b22 != null && b22.premium) {
                        z2 = true;
                        f = pth.f(xtbVar);
                        cn cnVar2 = cnVar;
                        v76 v76Var2 = v76Var;
                        if (f == 0) {
                            cnVar2.j(f, true);
                            cnVar2.m(pth.A(xtbVar), true);
                            v76Var2.i(cnVar2);
                        } else if (z2) {
                            cnVar2.i(mutate, true);
                            cnVar2.m(false, true);
                            v76Var2.i(cnVar2);
                        } else {
                            v76Var2.i(null);
                        }
                        cnVar2.k(Integer.valueOf(u0));
                    }
                } else {
                    jlb O02 = rd7.w1(i3).O0(Long.valueOf(-j2));
                    xtbVar = O02 != null ? O02.emoji_status : null;
                }
                z2 = false;
                f = pth.f(xtbVar);
                cn cnVar22 = cnVar;
                v76 v76Var22 = v76Var;
                if (f == 0) {
                }
                cnVar22.k(Integer.valueOf(u0));
            }
        };
        xjfVar.a(null);
        v76Var.i(cnVar);
        jq7.f(i).h(v76Var, 2, xjfVar);
        jq7.f(i).h(v76Var, jq7.v5, xjfVar);
        v76Var.l(spannableStringBuilder, false);
        return m(v76Var, str);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.Zh;
        ave aveVar = this.a;
        this.e.setColor(eve.u0(i, aveVar));
        this.d.setColor(eve.u0(eve.Yh, aveVar));
        try {
            if (this.r != null && this.s != null) {
                int u0 = eve.u0(eve.xi, aveVar);
                for (int i2 = 0; i2 < this.r.size(); i2++) {
                    v76 v76Var = (v76) this.r.get(i2);
                    if (v76Var != null) {
                        v76Var.setLinkTextColor(u0);
                        v76Var.invalidate();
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
            xc4.g(e, true);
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

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
