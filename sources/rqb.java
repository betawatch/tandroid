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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rqb extends TableLayout implements evb {
    public final hvb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public rqb(Context context, hvb hvbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, pl.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = hvbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final pqb b(CharSequence charSequence) {
        ywa ywaVar = new ywa(getContext());
        int i = lvb.G6;
        hvb hvbVar = this.a;
        jwb.X(ywaVar, i, hvbVar);
        jwb.G(ywaVar, lvb.Xc, hvbVar);
        ywaVar.setTextSize(1, 14.0f);
        ywaVar.setText(ux3.m(charSequence, ywaVar.getPaint().getFontMetricsInt(), false, null, 0));
        rt7.i(ywaVar);
        ywaVar.setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        pqb pqbVar = new pqb(this, ywaVar, true);
        tableRow.addView(pqbVar, layoutParams);
        addView(tableRow);
        return pqbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        om omVar = new om(getContext());
        jwb.X(omVar, lvb.G6, this.a);
        omVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        e97.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        omVar.setText(e97.C5(ux3.m(spannableStringBuilder, omVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, omVar.getPaint().getFontMetricsInt(), false));
        rt7.i(omVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new pqb(this, omVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new qqb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new oqb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        x51 x51Var = new x51(getContext());
        int i = lvb.G6;
        hvb hvbVar = this.a;
        jwb.X(x51Var, i, hvbVar);
        x51Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ux3.m(charSequence, x51Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) y51.b(str2, runnable, hvbVar, num));
        }
        x51Var.setText(spannableStringBuilder);
        rt7.i(x51Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new qqb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new oqb(this, x51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, qqb[] qqbVarArr, x51[] x51VarArr) {
        x51 x51Var = new x51(getContext());
        jwb.X(x51Var, lvb.G6, this.a);
        x51Var.setTextSize(1, 14.0f);
        x51Var.setText(ux3.m(charSequence, x51Var.getPaint().getFontMetricsInt(), false, null, 0));
        rt7.i(x51Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        qqb qqbVar = new qqb(this, str);
        if (qqbVarArr != null) {
            qqbVarArr[0] = qqbVar;
        }
        tableRow.addView(qqbVar, layoutParams);
        tableRow.addView(new oqb(this, x51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (x51VarArr != null) {
            x51VarArr[0] = x51Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, ag6.a0(null, null, 2131742282, ag6.D0().r0().format(new Date(j)), ag6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, jxc jxcVar) {
        Context context = getContext();
        hvb hvbVar = this.a;
        x51 x51Var = new x51(context, hvbVar);
        x51Var.setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
        x51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = lvb.Xc;
        jwb.X(x51Var, i, hvbVar);
        jwb.G(x51Var, i, hvbVar);
        x51Var.setTextSize(1, 14.0f);
        x51Var.setSingleLine(true);
        x51Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new el(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        x51Var.setText(spannableStringBuilder);
        if (str2 != null) {
            x51Var.P = new y51(str2, jxcVar, hvbVar);
        }
        return m(x51Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, pza pzaVar, String str2, hxc hxcVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        final ya6 ya6Var = new ya6(getContext(), null);
        ya6Var.setTypeface(pl.p1("fonts/rmono.ttf"));
        float f = i;
        ya6Var.setTextSize(1, f);
        int i2 = lvb.j5;
        hvb hvbVar = this.a;
        jwb.X(ya6Var, i2, hvbVar);
        ya6Var.setMaxLines(4);
        ya6Var.setSingleLine(false);
        ya6Var.setText(charSequence);
        ya6Var.setDisablePaddingsOffsetY(true);
        ya6Var.setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(10.66f), pl.M(9.33f));
        frameLayout.addView(ya6Var, j0f.d(-1, -1.0f, rt7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            y51 y51Var = new y51(str2, hxcVar, hvbVar);
            final x51 x51Var = new x51(getContext(), hvbVar);
            x51Var.setTextSize(1, f);
            x51Var.setPadding(0, pl.M(9.33f), 0, pl.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(y51Var, 0, spannableString.length(), 33);
            x51Var.setText(spannableString);
            float f2 = (pzaVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) ya6Var.getLayoutParams()).rightMargin = pl.M(f2) + y51Var.a();
            frameLayout.addView(x51Var, j0f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: mqb
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    ya6 ya6Var2 = ya6.this;
                    if (ya6Var2.getLayout() == null || ya6Var2.getLayout().getLineCount() <= 0) {
                        return;
                    }
                    float lineRight = ya6Var2.getLayout().getLineRight(0) + ya6Var2.getPaddingLeft() + ya6Var2.getLeft() + pl.M(6.0f);
                    x51Var.setTranslationX(Math.min(0.0f, lineRight - r0.getLeft()));
                }
            });
        }
        if (pzaVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = lvb.v6;
            jwb.s(imageView, i3, hvbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new npb(charSequence, pzaVar, (byte) 2));
            x6f.a(imageView);
            fg0 f0 = lvb.f0(lvb.p1(0.1f, lvb.v0(i3, hvbVar)), 7, -1);
            fwb K = jwb.K(0.1f, i3);
            imageView.setBackground(f0);
            jwb.j(imageView, f0, null, K, hvbVar);
            frameLayout.addView(imageView, j0f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, pza pzaVar) {
        k(str, charSequence, i, pzaVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new qqb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new oqb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        hvb hvbVar = this.a;
        x51 x51Var = new x51(context, hvbVar);
        x51Var.setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
        x51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = lvb.Fi;
        jwb.X(x51Var, i2, hvbVar);
        jwb.G(x51Var, i2, hvbVar);
        x51Var.setTextSize(1, 14.0f);
        x51Var.setSingleLine(true);
        x51Var.setDisablePaddingsOffsetY(true);
        ed0 ed0Var = new ed0(24.0f, i, x51Var);
        ImageReceiver imageReceiver = ed0Var.b;
        if (j == 2666000) {
            str4 = ag6.M0(2131744547, null);
            qo2 a = m6b.a(44, "anonymous");
            int M = pl.M(16.0f);
            int M2 = pl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (bjc.C(j)) {
            str4 = ag6.M0(2131744523, null);
            qo2 a2 = m6b.a(44, "fragment");
            int M3 = pl.M(16.0f);
            int M4 = pl.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
                z2 = X1 == null;
                String r = bjc.r(X1);
                ed0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                ed0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(ed0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new el(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            x51Var.P = new y51(str2, runnable2, hvbVar);
        }
        x51Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(x51Var, str);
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
        int i5 = lvb.hi;
        hvb hvbVar = this.a;
        paint.setColor(lvb.v0(i5, hvbVar));
        paint2.setColor(lvb.v0(lvb.gi, hvbVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof qqb) {
                        qqb qqbVar = (qqb) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (qqbVar.b != z3 || qqbVar.c != z2) {
                            qqbVar.b = z3;
                            qqbVar.c = z2;
                            qqbVar.invalidate();
                        }
                    } else if (childAt instanceof oqb) {
                        oqb oqbVar = (oqb) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (oqbVar.b != z4 || oqbVar.c != z5) {
                            oqbVar.b = z4;
                            oqbVar.c = z5;
                            oqbVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (oqbVar.d != z6 || oqbVar.e != z2) {
                            oqbVar.d = z6;
                            oqbVar.e = z2;
                            oqbVar.invalidate();
                        }
                    } else if (childAt instanceof pqb) {
                        pqb pqbVar = (pqb) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (pqbVar.c != z7 || pqbVar.d != z2) {
                            pqbVar.c = z7;
                            pqbVar.d = z2;
                            pqbVar.invalidate();
                        }
                    }
                    i7++;
                }
            }
            i6++;
        }
    }

    public final TableRow p(String str, final int i, final long j, Runnable runnable) {
        String str2;
        boolean z;
        Context context = getContext();
        hvb hvbVar = this.a;
        final wa6 wa6Var = new wa6(context, hvbVar);
        wa6Var.setPadding(pl.M(12.66f), pl.M(9.33f), pl.M(12.66f), pl.M(9.33f));
        int i2 = lvb.Fi;
        jwb.W(wa6Var, i2, hvbVar);
        wa6Var.setLinkTextColor(lvb.v0(i2, hvbVar));
        wa6Var.setTextSize(14);
        ed0 ed0Var = new ed0(24.0f, i, wa6Var);
        ImageReceiver imageReceiver = ed0Var.b;
        if (j == 2666000) {
            str2 = ag6.M0(2131744547, null);
            qo2 a = m6b.a(44, "anonymous");
            int M = pl.M(16.0f);
            int M2 = pl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (bjc.C(j)) {
                str2 = ag6.M0(2131744523, null);
                qo2 a2 = m6b.a(44, "fragment");
                int M3 = pl.M(16.0f);
                int M4 = pl.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
                String r = bjc.r(X1);
                ed0Var.e(X1);
                str2 = r;
            } else {
                TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
                String str3 = M0 == null ? "" : M0.title;
                ed0Var.b(M0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(ed0Var, 0, 1, 33);
        if (z) {
            wa6Var.setClickable(true);
            spannableStringBuilder.setSpan(new el(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int v0 = lvb.v0(i2, hvbVar);
        final cm cmVar = new cm(pl.M(20.0f), wa6Var);
        cmVar.k(Integer.valueOf(v0));
        cmVar.J = pl.M(12.0f);
        cmVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(wa6Var);
        this.r.add(cmVar);
        wa6Var.addOnAttachStateChangeListener(new gq1(cmVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        jwb.x(this, mutate, i2, hvbVar, PorterDuff.Mode.SRC_IN);
        fkc fkcVar = new fkc() { // from class: nqb
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // fkc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || bjc.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User X12 = kh7.s1(i3).X1(Long.valueOf(j2));
                    emojiStatus = X12 != null ? X12.emoji_status : null;
                    if (X12 != null && X12.premium) {
                        z2 = true;
                        f = uh3.f(emojiStatus);
                        cm cmVar2 = cmVar;
                        wa6 wa6Var2 = wa6Var;
                        if (f == 0) {
                            cmVar2.j(f, true);
                            cmVar2.m(uh3.A(emojiStatus), true);
                            wa6Var2.i(cmVar2);
                        } else if (z2) {
                            cmVar2.g(mutate, true);
                            cmVar2.m(false, true);
                            wa6Var2.i(cmVar2);
                        } else {
                            wa6Var2.i(null);
                        }
                        cmVar2.k(Integer.valueOf(v0));
                    }
                } else {
                    TLRPC.Chat M02 = kh7.s1(i3).M0(Long.valueOf(-j2));
                    emojiStatus = M02 != null ? M02.emoji_status : null;
                }
                z2 = false;
                f = uh3.f(emojiStatus);
                cm cmVar22 = cmVar;
                wa6 wa6Var22 = wa6Var;
                if (f == 0) {
                }
                cmVar22.k(Integer.valueOf(v0));
            }
        };
        fkcVar.a(null);
        wa6Var.i(cmVar);
        rt7.f(i).h(wa6Var, 2, fkcVar);
        rt7.f(i).h(wa6Var, rt7.r5, fkcVar);
        wa6Var.l(spannableStringBuilder, false);
        return m(wa6Var, str);
    }

    @Override // evb
    public final void updateColors() {
        int i = lvb.hi;
        hvb hvbVar = this.a;
        this.e.setColor(lvb.v0(i, hvbVar));
        this.d.setColor(lvb.v0(lvb.gi, hvbVar));
        try {
            if (this.n != null && this.r != null) {
                int v0 = lvb.v0(lvb.Fi, hvbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    wa6 wa6Var = (wa6) this.n.get(i2);
                    if (wa6Var != null) {
                        wa6Var.setLinkTextColor(v0);
                        wa6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    cm cmVar = (cm) this.r.get(i3);
                    if (cmVar != null) {
                        cmVar.k(Integer.valueOf(v0));
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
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

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
