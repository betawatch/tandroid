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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class epb extends TableLayout implements ptb {
    public final stb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public epb(Context context, stb stbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, ol.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = stbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final cpb b(CharSequence charSequence) {
        lva lvaVar = new lva(getContext());
        int i = xtb.G6;
        stb stbVar = this.a;
        vub.X(lvaVar, i, stbVar);
        vub.G(lvaVar, xtb.Xc, stbVar);
        lvaVar.setTextSize(1, 14.0f);
        lvaVar.setText(sx3.m(charSequence, lvaVar.getPaint().getFontMetricsInt(), false, null, 0));
        es7.i(lvaVar);
        lvaVar.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        cpb cpbVar = new cpb(this, lvaVar, true);
        tableRow.addView(cpbVar, layoutParams);
        addView(tableRow);
        return cpbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        nm nmVar = new nm(getContext());
        vub.X(nmVar, xtb.G6, this.a);
        nmVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        t87.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        nmVar.setText(t87.B5(sx3.m(spannableStringBuilder, nmVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, nmVar.getPaint().getFontMetricsInt(), false));
        es7.i(nmVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new cpb(this, nmVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new dpb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new bpb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        w51 w51Var = new w51(getContext());
        int i = xtb.G6;
        stb stbVar = this.a;
        vub.X(w51Var, i, stbVar);
        w51Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sx3.m(charSequence, w51Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) x51.b(str2, runnable, stbVar, num));
        }
        w51Var.setText(spannableStringBuilder);
        es7.i(w51Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new dpb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new bpb(this, w51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, dpb[] dpbVarArr, w51[] w51VarArr) {
        w51 w51Var = new w51(getContext());
        vub.X(w51Var, xtb.G6, this.a);
        w51Var.setTextSize(1, 14.0f);
        w51Var.setText(sx3.m(charSequence, w51Var.getPaint().getFontMetricsInt(), false, null, 0));
        es7.i(w51Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        dpb dpbVar = new dpb(this, str);
        if (dpbVarArr != null) {
            dpbVarArr[0] = dpbVar;
        }
        tableRow.addView(dpbVar, layoutParams);
        tableRow.addView(new bpb(this, w51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (w51VarArr != null) {
            w51VarArr[0] = w51Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, pf6.a0(null, null, 2131742327, pf6.D0().r0().format(new Date(j)), pf6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, svc svcVar) {
        Context context = getContext();
        stb stbVar = this.a;
        w51 w51Var = new w51(context, stbVar);
        w51Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        w51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = xtb.Xc;
        vub.X(w51Var, i, stbVar);
        vub.G(w51Var, i, stbVar);
        w51Var.setTextSize(1, 14.0f);
        w51Var.setSingleLine(true);
        w51Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new dl(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        w51Var.setText(spannableStringBuilder);
        if (str2 != null) {
            w51Var.P = new x51(str2, svcVar, stbVar);
        }
        return m(w51Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, p2b p2bVar, String str2, rvc rvcVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        final na6 na6Var = new na6(getContext(), null);
        na6Var.setTypeface(ol.o1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        na6Var.setTextSize(1, f);
        int i2 = xtb.j5;
        stb stbVar = this.a;
        vub.X(na6Var, i2, stbVar);
        na6Var.setMaxLines(4);
        na6Var.setSingleLine(false);
        na6Var.setText(charSequence);
        na6Var.setDisablePaddingsOffsetY(true);
        na6Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(10.66f), ol.M(9.33f));
        frameLayout.addView(na6Var, tye.d(-1, -1.0f, es7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            x51 x51Var = new x51(str2, rvcVar, stbVar);
            final w51 w51Var = new w51(getContext(), stbVar);
            w51Var.setTextSize(1, f);
            w51Var.setPadding(0, ol.M(9.33f), 0, ol.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(x51Var, 0, spannableString.length(), 33);
            w51Var.setText(spannableString);
            float f2 = (p2bVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) na6Var.getLayoutParams()).rightMargin = ol.M(f2) + x51Var.a();
            frameLayout.addView(w51Var, tye.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: zob
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    na6 na6Var2 = na6.this;
                    if (na6Var2.getLayout() == null || na6Var2.getLayout().getLineCount() <= 0) {
                        return;
                    }
                    float lineRight = na6Var2.getLayout().getLineRight(0) + na6Var2.getPaddingLeft() + na6Var2.getLeft() + ol.M(6.0f);
                    w51Var.setTranslationX(Math.min(0.0f, lineRight - r0.getLeft()));
                }
            });
        }
        if (p2bVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = xtb.v6;
            vub.s(imageView, i3, stbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new aob(charSequence, p2bVar, b));
            e5f.a(imageView);
            eg0 f0 = xtb.f0(xtb.p1(0.1f, xtb.v0(i3, stbVar)), 7, -1);
            rub K = vub.K(0.1f, i3);
            imageView.setBackground(f0);
            vub.j(imageView, f0, null, K, stbVar);
            frameLayout.addView(imageView, tye.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, p2b p2bVar) {
        k(str, charSequence, i, p2bVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new dpb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new bpb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        stb stbVar = this.a;
        w51 w51Var = new w51(context, stbVar);
        w51Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        w51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = xtb.Fi;
        vub.X(w51Var, i2, stbVar);
        vub.G(w51Var, i2, stbVar);
        w51Var.setTextSize(1, 14.0f);
        w51Var.setSingleLine(true);
        w51Var.setDisablePaddingsOffsetY(true);
        dd0 dd0Var = new dd0(24.0f, i, w51Var);
        ImageReceiver imageReceiver = dd0Var.b;
        if (j == 2666000) {
            str4 = pf6.M0(2131744592, null);
            po2 a = a5b.a(44, "anonymous");
            int M = ol.M(16.0f);
            int M2 = ol.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (mhc.C(j)) {
            str4 = pf6.M0(2131744568, null);
            po2 a2 = a5b.a(44, "fragment");
            int M3 = ol.M(16.0f);
            int M4 = ol.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
                z2 = X1 == null;
                String r = mhc.r(X1);
                dd0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                dd0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(dd0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new dl(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            w51Var.P = new x51(str2, runnable2, stbVar);
        }
        w51Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(w51Var, str);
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
        int i5 = xtb.hi;
        stb stbVar = this.a;
        paint.setColor(xtb.v0(i5, stbVar));
        paint2.setColor(xtb.v0(xtb.gi, stbVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof dpb) {
                        dpb dpbVar = (dpb) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (dpbVar.b != z3 || dpbVar.c != z2) {
                            dpbVar.b = z3;
                            dpbVar.c = z2;
                            dpbVar.invalidate();
                        }
                    } else if (childAt instanceof bpb) {
                        bpb bpbVar = (bpb) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (bpbVar.b != z4 || bpbVar.c != z5) {
                            bpbVar.b = z4;
                            bpbVar.c = z5;
                            bpbVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (bpbVar.d != z6 || bpbVar.e != z2) {
                            bpbVar.d = z6;
                            bpbVar.e = z2;
                            bpbVar.invalidate();
                        }
                    } else if (childAt instanceof cpb) {
                        cpb cpbVar = (cpb) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (cpbVar.c != z7 || cpbVar.d != z2) {
                            cpbVar.c = z7;
                            cpbVar.d = z2;
                            cpbVar.invalidate();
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
        stb stbVar = this.a;
        final la6 la6Var = new la6(context, stbVar);
        la6Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        int i2 = xtb.Fi;
        vub.W(la6Var, i2, stbVar);
        la6Var.setLinkTextColor(xtb.v0(i2, stbVar));
        la6Var.setTextSize(14);
        dd0 dd0Var = new dd0(24.0f, i, la6Var);
        ImageReceiver imageReceiver = dd0Var.b;
        if (j == 2666000) {
            str2 = pf6.M0(2131744592, null);
            po2 a = a5b.a(44, "anonymous");
            int M = ol.M(16.0f);
            int M2 = ol.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (mhc.C(j)) {
                str2 = pf6.M0(2131744568, null);
                po2 a2 = a5b.a(44, "fragment");
                int M3 = ol.M(16.0f);
                int M4 = ol.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
                String r = mhc.r(X1);
                dd0Var.e(X1);
                str2 = r;
            } else {
                TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
                String str3 = M0 == null ? "" : M0.title;
                dd0Var.b(M0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(dd0Var, 0, 1, 33);
        if (z) {
            la6Var.setClickable(true);
            spannableStringBuilder.setSpan(new dl(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int v0 = xtb.v0(i2, stbVar);
        final bm bmVar = new bm(ol.M(20.0f), la6Var);
        bmVar.k(Integer.valueOf(v0));
        bmVar.J = ol.M(12.0f);
        bmVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(la6Var);
        this.r.add(bmVar);
        la6Var.addOnAttachStateChangeListener(new gq1(bmVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        vub.x(this, mutate, i2, stbVar, PorterDuff.Mode.SRC_IN);
        qic qicVar = new qic() { // from class: apb
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // qic
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || mhc.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User X12 = zg7.s1(i3).X1(Long.valueOf(j2));
                    emojiStatus = X12 != null ? X12.emoji_status : null;
                    if (X12 != null && X12.premium) {
                        z2 = true;
                        f = uh3.f(emojiStatus);
                        bm bmVar2 = bmVar;
                        la6 la6Var2 = la6Var;
                        if (f == 0) {
                            bmVar2.j(f, true);
                            bmVar2.m(uh3.A(emojiStatus), true);
                            la6Var2.i(bmVar2);
                        } else if (z2) {
                            bmVar2.g(mutate, true);
                            bmVar2.m(false, true);
                            la6Var2.i(bmVar2);
                        } else {
                            la6Var2.i(null);
                        }
                        bmVar2.k(Integer.valueOf(v0));
                    }
                } else {
                    TLRPC.Chat M02 = zg7.s1(i3).M0(Long.valueOf(-j2));
                    emojiStatus = M02 != null ? M02.emoji_status : null;
                }
                z2 = false;
                f = uh3.f(emojiStatus);
                bm bmVar22 = bmVar;
                la6 la6Var22 = la6Var;
                if (f == 0) {
                }
                bmVar22.k(Integer.valueOf(v0));
            }
        };
        qicVar.a(null);
        la6Var.i(bmVar);
        es7.f(i).h(la6Var, 2, qicVar);
        es7.f(i).h(la6Var, es7.p5, qicVar);
        la6Var.l(spannableStringBuilder, false);
        return m(la6Var, str);
    }

    @Override // ptb
    public final void updateColors() {
        int i = xtb.hi;
        stb stbVar = this.a;
        this.e.setColor(xtb.v0(i, stbVar));
        this.d.setColor(xtb.v0(xtb.gi, stbVar));
        try {
            if (this.n != null && this.r != null) {
                int v0 = xtb.v0(xtb.Fi, stbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    la6 la6Var = (la6) this.n.get(i2);
                    if (la6Var != null) {
                        la6Var.setLinkTextColor(v0);
                        la6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    bm bmVar = (bm) this.r.get(i3);
                    if (bmVar != null) {
                        bmVar.k(Integer.valueOf(v0));
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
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

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
