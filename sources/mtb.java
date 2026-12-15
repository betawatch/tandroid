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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mtb extends TableLayout implements xxb {
    public final ayb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public mtb(Context context, ayb aybVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, bm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = aybVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final ktb b(CharSequence charSequence) {
        lza lzaVar = new lza(getContext());
        int i = eyb.A6;
        ayb aybVar = this.a;
        gzb.X(lzaVar, i, aybVar);
        gzb.G(lzaVar, eyb.Rc, aybVar);
        lzaVar.setTextSize(1, 14.0f);
        lzaVar.setText(ry3.m(charSequence, lzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        sv7.i(lzaVar);
        lzaVar.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        ktb ktbVar = new ktb(this, lzaVar, true);
        tableRow.addView(ktbVar, layoutParams);
        addView(tableRow);
        return ktbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        an anVar = new an(getContext());
        gzb.X(anVar, eyb.A6, this.a);
        anVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        bb7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        anVar.setText(bb7.E5(ry3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, anVar.getPaint().getFontMetricsInt(), false));
        sv7.i(anVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new ktb(this, anVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new ltb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new jtb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        k61 k61Var = new k61(getContext());
        int i = eyb.A6;
        ayb aybVar = this.a;
        gzb.X(k61Var, i, aybVar);
        k61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ry3.m(charSequence, k61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l61.b(str2, runnable, aybVar, num));
        }
        k61Var.setText(spannableStringBuilder);
        sv7.i(k61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new ltb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new jtb(this, k61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, ltb[] ltbVarArr, k61[] k61VarArr) {
        k61 k61Var = new k61(getContext());
        gzb.X(k61Var, eyb.A6, this.a);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setText(ry3.m(charSequence, k61Var.getPaint().getFontMetricsInt(), false, null, 0));
        sv7.i(k61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        ltb ltbVar = new ltb(this, str);
        if (ltbVarArr != null) {
            ltbVarArr[0] = ltbVar;
        }
        tableRow.addView(ltbVar, layoutParams);
        tableRow.addView(new jtb(this, k61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (k61VarArr != null) {
            k61VarArr[0] = k61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, ii6.a0(null, null, 2131742240, ii6.D0().r0().format(new Date(j)), ii6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, e0d e0dVar) {
        Context context = getContext();
        ayb aybVar = this.a;
        k61 k61Var = new k61(context, aybVar);
        k61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        k61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = eyb.Rc;
        gzb.X(k61Var, i, aybVar);
        gzb.G(k61Var, i, aybVar);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setSingleLine(true);
        k61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new ql(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        k61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            k61Var.P = new l61(str2, e0dVar, aybVar);
        }
        return m(k61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, bra braVar, String str2, c0d c0dVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        gd6 gd6Var = new gd6(getContext(), null);
        gd6Var.setTypeface(bm.q1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        gd6Var.setTextSize(1, f);
        int i2 = eyb.d5;
        ayb aybVar = this.a;
        gzb.X(gd6Var, i2, aybVar);
        gd6Var.setMaxLines(4);
        gd6Var.setSingleLine(false);
        gd6Var.setText(charSequence);
        gd6Var.setDisablePaddingsOffsetY(true);
        gd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(10.66f), bm.M(9.33f));
        frameLayout.addView(gd6Var, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            l61 l61Var = new l61(str2, c0dVar, aybVar);
            k61 k61Var = new k61(getContext(), aybVar);
            k61Var.setTextSize(1, f);
            k61Var.setPadding(0, bm.M(9.33f), 0, bm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(l61Var, 0, spannableString.length(), 33);
            k61Var.setText(spannableString);
            float f2 = (braVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) gd6Var.getLayoutParams()).rightMargin = bm.M(f2) + l61Var.a();
            frameLayout.addView(k61Var, j3f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new a2b(gd6Var, k61Var, b));
        }
        if (braVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = eyb.p6;
            gzb.s(imageView, i3, aybVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new jsb(charSequence, braVar, (byte) 2));
            t9f.a(imageView);
            xv9 c0 = eyb.c0(eyb.p1(0.1f, eyb.u0(i3, aybVar)), 7, -1);
            czb K = gzb.K(0.1f, i3);
            imageView.setBackground(c0);
            gzb.j(imageView, c0, null, K, aybVar);
            frameLayout.addView(imageView, j3f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, bra braVar) {
        k(str, charSequence, i, braVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new ltb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new jtb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        ayb aybVar = this.a;
        k61 k61Var = new k61(context, aybVar);
        k61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        k61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = eyb.xi;
        gzb.X(k61Var, i2, aybVar);
        gzb.G(k61Var, i2, aybVar);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setSingleLine(true);
        k61Var.setDisablePaddingsOffsetY(true);
        pd0 pd0Var = new pd0(24.0f, i, k61Var);
        ImageReceiver imageReceiver = pd0Var.b;
        if (j == 2666000) {
            str4 = ii6.M0(2131744509, null);
            lp2 a = e9b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (tlc.C(j)) {
            str4 = ii6.M0(2131744485, null);
            lp2 a2 = e9b.a(44, "fragment");
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(j));
                z2 = X1 == null;
                String r = tlc.r(X1);
                pd0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                pd0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            k61Var.P = new l61(str2, runnable2, aybVar);
        }
        k61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(k61Var, str);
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
        int i5 = eyb.Zh;
        ayb aybVar = this.a;
        paint.setColor(eyb.u0(i5, aybVar));
        paint2.setColor(eyb.u0(eyb.Yh, aybVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof ltb) {
                        ltb ltbVar = (ltb) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (ltbVar.b != z3 || ltbVar.c != z2) {
                            ltbVar.b = z3;
                            ltbVar.c = z2;
                            ltbVar.invalidate();
                        }
                    } else if (childAt instanceof jtb) {
                        jtb jtbVar = (jtb) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (jtbVar.b != z4 || jtbVar.c != z5) {
                            jtbVar.b = z4;
                            jtbVar.c = z5;
                            jtbVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (jtbVar.d != z6 || jtbVar.e != z2) {
                            jtbVar.d = z6;
                            jtbVar.e = z2;
                            jtbVar.invalidate();
                        }
                    } else if (childAt instanceof ktb) {
                        ktb ktbVar = (ktb) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (ktbVar.c != z7 || ktbVar.d != z2) {
                            ktbVar.c = z7;
                            ktbVar.d = z2;
                            ktbVar.invalidate();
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
        ayb aybVar = this.a;
        final ed6 ed6Var = new ed6(context, aybVar);
        ed6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        int i2 = eyb.xi;
        gzb.W(ed6Var, i2, aybVar);
        ed6Var.setLinkTextColor(eyb.u0(i2, aybVar));
        ed6Var.setTextSize(14);
        pd0 pd0Var = new pd0(24.0f, i, ed6Var);
        ImageReceiver imageReceiver = pd0Var.b;
        if (j == 2666000) {
            str2 = ii6.M0(2131744509, null);
            lp2 a = e9b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (tlc.C(j)) {
                str2 = ii6.M0(2131744485, null);
                lp2 a2 = e9b.a(44, "fragment");
                int M3 = bm.M(16.0f);
                int M4 = bm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = mj7.s1(i).X1(Long.valueOf(j));
                String r = tlc.r(X1);
                pd0Var.e(X1);
                str2 = r;
            } else {
                TLRPC.Chat M0 = mj7.s1(i).M0(Long.valueOf(-j));
                String str3 = M0 == null ? "" : M0.title;
                pd0Var.b(M0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
        if (z) {
            ed6Var.setClickable(true);
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = eyb.u0(i2, aybVar);
        final om omVar = new om(bm.M(20.0f), ed6Var);
        omVar.k(Integer.valueOf(u0));
        omVar.J = bm.M(12.0f);
        omVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(ed6Var);
        this.r.add(omVar);
        ed6Var.addOnAttachStateChangeListener(new nq1(omVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        gzb.x(this, mutate, i2, aybVar, PorterDuff.Mode.SRC_IN);
        zmc zmcVar = new zmc() { // from class: itb
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // zmc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || tlc.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User X12 = mj7.s1(i3).X1(Long.valueOf(j2));
                    emojiStatus = X12 != null ? X12.emoji_status : null;
                    if (X12 != null && X12.premium) {
                        z2 = true;
                        f = si3.f(emojiStatus);
                        om omVar2 = omVar;
                        ed6 ed6Var2 = ed6Var;
                        if (f == 0) {
                            omVar2.j(f, true);
                            omVar2.m(si3.A(emojiStatus), true);
                            ed6Var2.i(omVar2);
                        } else if (z2) {
                            omVar2.g(mutate, true);
                            omVar2.m(false, true);
                            ed6Var2.i(omVar2);
                        } else {
                            ed6Var2.i(null);
                        }
                        omVar2.k(Integer.valueOf(u0));
                    }
                } else {
                    TLRPC.Chat M02 = mj7.s1(i3).M0(Long.valueOf(-j2));
                    emojiStatus = M02 != null ? M02.emoji_status : null;
                }
                z2 = false;
                f = si3.f(emojiStatus);
                om omVar22 = omVar;
                ed6 ed6Var22 = ed6Var;
                if (f == 0) {
                }
                omVar22.k(Integer.valueOf(u0));
            }
        };
        zmcVar.a(null);
        ed6Var.i(omVar);
        sv7.f(i).h(ed6Var, 2, zmcVar);
        sv7.f(i).h(ed6Var, sv7.r5, zmcVar);
        ed6Var.l(spannableStringBuilder, false);
        return m(ed6Var, str);
    }

    @Override // xxb
    public final void updateColors() {
        int i = eyb.Zh;
        ayb aybVar = this.a;
        this.e.setColor(eyb.u0(i, aybVar));
        this.d.setColor(eyb.u0(eyb.Yh, aybVar));
        try {
            if (this.n != null && this.r != null) {
                int u0 = eyb.u0(eyb.xi, aybVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    ed6 ed6Var = (ed6) this.n.get(i2);
                    if (ed6Var != null) {
                        ed6Var.setLinkTextColor(u0);
                        ed6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    om omVar = (om) this.r.get(i3);
                    if (omVar != null) {
                        omVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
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

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
