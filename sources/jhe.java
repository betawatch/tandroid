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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jhe extends TableLayout implements rle {
    public final ule a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public float n;
    public ArrayList r;
    public ArrayList s;

    public jhe(Context context, ule uleVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, nm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = uleVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final hhe b(CharSequence charSequence) {
        qza qzaVar = new qza(getContext());
        int i = yle.A6;
        ule uleVar = this.a;
        ane.X(qzaVar, i, uleVar);
        ane.G(qzaVar, yle.Rc, uleVar);
        qzaVar.setTextSize(1, 14.0f);
        qzaVar.setText(oz3.m(charSequence, qzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ex7.i(qzaVar);
        qzaVar.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        hhe hheVar = new hhe(this, qzaVar, true);
        tableRow.addView(hheVar, layoutParams);
        addView(tableRow);
        return hheVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        mn mnVar = new mn(getContext());
        ane.X(mnVar, yle.A6, this.a);
        mnVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        dc7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        mnVar.setText(dc7.Q5(oz3.m(spannableStringBuilder, mnVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, mnVar.getPaint().getFontMetricsInt(), false));
        ex7.i(mnVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new hhe(this, mnVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new ihe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new ghe(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        s61 s61Var = new s61(getContext());
        int i = yle.A6;
        ule uleVar = this.a;
        ane.X(s61Var, i, uleVar);
        s61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oz3.m(charSequence, s61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) t61.b(str2, runnable, uleVar, num));
        }
        s61Var.setText(spannableStringBuilder);
        ex7.i(s61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new ihe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new ghe(this, s61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, ihe[] iheVarArr, s61[] s61VarArr) {
        s61 s61Var = new s61(getContext());
        ane.X(s61Var, yle.A6, this.a);
        s61Var.setTextSize(1, 14.0f);
        s61Var.setText(oz3.m(charSequence, s61Var.getPaint().getFontMetricsInt(), false, null, 0));
        ex7.i(s61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        ihe iheVar = new ihe(this, str);
        if (iheVarArr != null) {
            iheVarArr[0] = iheVar;
        }
        tableRow.addView(iheVar, layoutParams);
        tableRow.addView(new ghe(this, s61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (s61VarArr != null) {
            s61VarArr[0] = s61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, fj6.a0(null, null, 2131742094, fj6.D0().r0().format(new Date(j)), fj6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, qqf qqfVar) {
        Context context = getContext();
        ule uleVar = this.a;
        s61 s61Var = new s61(context, uleVar);
        s61Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        s61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = yle.Rc;
        ane.X(s61Var, i, uleVar);
        ane.G(s61Var, i, uleVar);
        s61Var.setTextSize(1, 14.0f);
        s61Var.setSingleLine(true);
        s61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new cm(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        s61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            s61Var.S = new t61(str2, qqfVar, uleVar);
        }
        return m(s61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, o1b o1bVar, String str2, pqf pqfVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        od6 od6Var = new od6(getContext(), null);
        od6Var.setTypeface(nm.r1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        od6Var.setTextSize(1, f);
        int i2 = yle.d5;
        ule uleVar = this.a;
        ane.X(od6Var, i2, uleVar);
        od6Var.setMaxLines(4);
        od6Var.setSingleLine(false);
        od6Var.setText(charSequence);
        od6Var.setDisablePaddingsOffsetY(true);
        od6Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(10.66f), nm.M(9.33f));
        frameLayout.addView(od6Var, euh.d(-1, -1.0f, ex7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            t61 t61Var = new t61(str2, pqfVar, uleVar);
            s61 s61Var = new s61(getContext(), uleVar);
            s61Var.setTextSize(1, f);
            s61Var.setPadding(0, nm.M(9.33f), 0, nm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(t61Var, 0, spannableString.length(), 33);
            s61Var.setText(spannableString);
            float f2 = (o1bVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) od6Var.getLayoutParams()).rightMargin = nm.M(f2) + t61Var.a();
            frameLayout.addView(s61Var, euh.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new g2b(od6Var, s61Var, b));
        }
        if (o1bVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = yle.p6;
            ane.s(imageView, i3, uleVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new hge(charSequence, o1bVar, (byte) 2));
            u0i.a(imageView);
            qw9 d0 = yle.d0(yle.q1(0.1f, yle.u0(i3, uleVar)), 7, -1);
            wme K = ane.K(0.1f, i3);
            imageView.setBackground(d0);
            ane.j(imageView, d0, null, K, uleVar);
            frameLayout.addView(imageView, euh.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, o1b o1bVar) {
        k(str, charSequence, i, o1bVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new ihe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new ghe(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        ule uleVar = this.a;
        s61 s61Var = new s61(context, uleVar);
        s61Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        s61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = yle.xi;
        ane.X(s61Var, i2, uleVar);
        ane.G(s61Var, i2, uleVar);
        s61Var.setTextSize(1, 14.0f);
        s61Var.setSingleLine(true);
        s61Var.setDisablePaddingsOffsetY(true);
        fe0 fe0Var = new fe0(24.0f, i, s61Var);
        ImageReceiver imageReceiver = fe0Var.b;
        if (j == 2666000) {
            str4 = fj6.M0(2131744369, null);
            wo2 a = f9b.a(44, "anonymous");
            int M = nm.M(16.0f);
            int M2 = nm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z2 = false;
            z3 = false;
        } else if (faf.C(j)) {
            str4 = fj6.M0(2131744345, null);
            wo2 a2 = f9b.a(44, "fragment");
            int M3 = nm.M(16.0f);
            int M4 = nm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.e0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
                z2 = b2 == null;
                String r = faf.r(b2);
                fe0Var.e(b2);
                str4 = r;
            } else {
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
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
            s61Var.S = new t61(str2, runnable2, uleVar);
        }
        s61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(s61Var, str);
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
        int i5 = yle.Zh;
        ule uleVar = this.a;
        paint.setColor(yle.u0(i5, uleVar));
        paint2.setColor(yle.u0(yle.Yh, uleVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof ihe) {
                        ihe iheVar = (ihe) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (iheVar.b != z3 || iheVar.c != z2) {
                            iheVar.b = z3;
                            iheVar.c = z2;
                            iheVar.invalidate();
                        }
                    } else if (childAt instanceof ghe) {
                        ghe gheVar = (ghe) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (gheVar.b != z4 || gheVar.c != z5) {
                            gheVar.b = z4;
                            gheVar.c = z5;
                            gheVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (gheVar.d != z6 || gheVar.e != z2) {
                            gheVar.d = z6;
                            gheVar.e = z2;
                            gheVar.invalidate();
                        }
                    } else if (childAt instanceof hhe) {
                        hhe hheVar = (hhe) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (hheVar.c != z7 || hheVar.d != z2) {
                            hheVar.c = z7;
                            hheVar.d = z2;
                            hheVar.invalidate();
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
                if (childAt instanceof ihe) {
                    ihe iheVar = (ihe) childAt;
                    int i4 = ihe.d;
                    float f = 0.0f;
                    for (String str : iheVar.getText().toString().split("\\s+")) {
                        f = Math.max(f, iheVar.getPaint().measureText(str));
                    }
                    int max = Math.max(size, iheVar.getPaddingRight() + iheVar.getPaddingLeft() + ((int) Math.ceil(f)));
                    if (iheVar.getMaxWidth() != max) {
                        iheVar.setMaxWidth(max);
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
        ule uleVar = this.a;
        final md6 md6Var = new md6(context, uleVar);
        md6Var.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
        int i2 = yle.xi;
        ane.W(md6Var, i2, uleVar);
        md6Var.setLinkTextColor(yle.u0(i2, uleVar));
        md6Var.setTextSize(14);
        fe0 fe0Var = new fe0(24.0f, i, md6Var);
        ImageReceiver imageReceiver = fe0Var.b;
        if (j == 2666000) {
            str2 = fj6.M0(2131744369, null);
            wo2 a = f9b.a(44, "anonymous");
            int M = nm.M(16.0f);
            int M2 = nm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z = false;
        } else {
            if (faf.C(j)) {
                str2 = fj6.M0(2131744345, null);
                wo2 a2 = f9b.a(44, "fragment");
                int M3 = nm.M(16.0f);
                int M4 = nm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.e0(a2);
            } else if (j >= 0) {
                k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
                String r = faf.r(b2);
                fe0Var.e(b2);
                str2 = r;
            } else {
                bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
                String str3 = O0 == null ? "" : O0.title;
                fe0Var.b(O0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(fe0Var, 0, 1, 33);
        if (z) {
            md6Var.setClickable(true);
            spannableStringBuilder.setSpan(new cm(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = yle.u0(i2, uleVar);
        final an anVar = new an(nm.M(20.0f), md6Var);
        anVar.k(Integer.valueOf(u0));
        anVar.M = nm.M(12.0f);
        anVar.N = 0;
        if (this.r == null) {
            this.r = new ArrayList();
            this.s = new ArrayList();
        }
        this.r.add(md6Var);
        this.s.add(anVar);
        md6Var.addOnAttachStateChangeListener(new uq1(anVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        ane.x(this, mutate, i2, uleVar, PorterDuff.Mode.SRC_IN);
        ubf ubfVar = new ubf() { // from class: fhe
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // ubf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || faf.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    k2d b22 = mk7.w1(i3).b2(Long.valueOf(j2));
                    emojiStatus = b22 != null ? b22.emoji_status : null;
                    if (b22 != null && b22.premium) {
                        z2 = true;
                        f = gj3.f(emojiStatus);
                        an anVar2 = anVar;
                        md6 md6Var2 = md6Var;
                        if (f == 0) {
                            anVar2.j(f, true);
                            anVar2.m(gj3.A(emojiStatus), true);
                            md6Var2.i(anVar2);
                        } else if (z2) {
                            anVar2.g(mutate, true);
                            anVar2.m(false, true);
                            md6Var2.i(anVar2);
                        } else {
                            md6Var2.i(null);
                        }
                        anVar2.k(Integer.valueOf(u0));
                    }
                } else {
                    bxb O02 = mk7.w1(i3).O0(Long.valueOf(-j2));
                    emojiStatus = O02 != null ? O02.emoji_status : null;
                }
                z2 = false;
                f = gj3.f(emojiStatus);
                an anVar22 = anVar;
                md6 md6Var22 = md6Var;
                if (f == 0) {
                }
                anVar22.k(Integer.valueOf(u0));
            }
        };
        ubfVar.a(null);
        md6Var.i(anVar);
        ex7.f(i).h(md6Var, 2, ubfVar);
        ex7.f(i).h(md6Var, ex7.v5, ubfVar);
        md6Var.l(spannableStringBuilder, false);
        return m(md6Var, str);
    }

    @Override // rle
    public final void updateColors() {
        int i = yle.Zh;
        ule uleVar = this.a;
        this.e.setColor(yle.u0(i, uleVar));
        this.d.setColor(yle.u0(yle.Yh, uleVar));
        try {
            if (this.r != null && this.s != null) {
                int u0 = yle.u0(yle.xi, uleVar);
                for (int i2 = 0; i2 < this.r.size(); i2++) {
                    md6 md6Var = (md6) this.r.get(i2);
                    if (md6Var != null) {
                        md6Var.setLinkTextColor(u0);
                        md6Var.invalidate();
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
            ug4.g(e, true);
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

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
