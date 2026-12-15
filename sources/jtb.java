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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jtb extends TableLayout implements vxb {
    public final yxb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public jtb(Context context, yxb yxbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, bm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = yxbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final htb b(CharSequence charSequence) {
        kza kzaVar = new kza(getContext());
        int i = cyb.A6;
        yxb yxbVar = this.a;
        ezb.X(kzaVar, i, yxbVar);
        ezb.G(kzaVar, cyb.Rc, yxbVar);
        kzaVar.setTextSize(1, 14.0f);
        kzaVar.setText(qy3.m(charSequence, kzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        rv7.i(kzaVar);
        kzaVar.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        htb htbVar = new htb(this, kzaVar, true);
        tableRow.addView(htbVar, layoutParams);
        addView(tableRow);
        return htbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        an anVar = new an(getContext());
        ezb.X(anVar, cyb.A6, this.a);
        anVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        ab7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        anVar.setText(ab7.E5(qy3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, anVar.getPaint().getFontMetricsInt(), false));
        rv7.i(anVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new htb(this, anVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new itb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new gtb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        k61 k61Var = new k61(getContext());
        int i = cyb.A6;
        yxb yxbVar = this.a;
        ezb.X(k61Var, i, yxbVar);
        k61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qy3.m(charSequence, k61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l61.b(str2, runnable, yxbVar, num));
        }
        k61Var.setText(spannableStringBuilder);
        rv7.i(k61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new itb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new gtb(this, k61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, itb[] itbVarArr, k61[] k61VarArr) {
        k61 k61Var = new k61(getContext());
        ezb.X(k61Var, cyb.A6, this.a);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setText(qy3.m(charSequence, k61Var.getPaint().getFontMetricsInt(), false, null, 0));
        rv7.i(k61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        itb itbVar = new itb(this, str);
        if (itbVarArr != null) {
            itbVarArr[0] = itbVar;
        }
        tableRow.addView(itbVar, layoutParams);
        tableRow.addView(new gtb(this, k61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (k61VarArr != null) {
            k61VarArr[0] = k61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, hi6.a0(null, null, 2131742240, hi6.D0().r0().format(new Date(j)), hi6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, c0d c0dVar) {
        Context context = getContext();
        yxb yxbVar = this.a;
        k61 k61Var = new k61(context, yxbVar);
        k61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        k61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = cyb.Rc;
        ezb.X(k61Var, i, yxbVar);
        ezb.G(k61Var, i, yxbVar);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setSingleLine(true);
        k61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new ql(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        k61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            k61Var.P = new l61(str2, c0dVar, yxbVar);
        }
        return m(k61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, ara araVar, String str2, a0d a0dVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        fd6 fd6Var = new fd6(getContext(), null);
        fd6Var.setTypeface(bm.q1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        fd6Var.setTextSize(1, f);
        int i2 = cyb.d5;
        yxb yxbVar = this.a;
        ezb.X(fd6Var, i2, yxbVar);
        fd6Var.setMaxLines(4);
        fd6Var.setSingleLine(false);
        fd6Var.setText(charSequence);
        fd6Var.setDisablePaddingsOffsetY(true);
        fd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(10.66f), bm.M(9.33f));
        frameLayout.addView(fd6Var, h3f.d(-1, -1.0f, rv7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            l61 l61Var = new l61(str2, a0dVar, yxbVar);
            k61 k61Var = new k61(getContext(), yxbVar);
            k61Var.setTextSize(1, f);
            k61Var.setPadding(0, bm.M(9.33f), 0, bm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(l61Var, 0, spannableString.length(), 33);
            k61Var.setText(spannableString);
            float f2 = (araVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) fd6Var.getLayoutParams()).rightMargin = bm.M(f2) + l61Var.a();
            frameLayout.addView(k61Var, h3f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new z1b(fd6Var, k61Var, b));
        }
        if (araVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = cyb.p6;
            ezb.s(imageView, i3, yxbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new fsb(charSequence, araVar, (byte) 2));
            r9f.a(imageView);
            wv9 c0 = cyb.c0(cyb.p1(0.1f, cyb.u0(i3, yxbVar)), 7, -1);
            azb K = ezb.K(0.1f, i3);
            imageView.setBackground(c0);
            ezb.j(imageView, c0, null, K, yxbVar);
            frameLayout.addView(imageView, h3f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, ara araVar) {
        k(str, charSequence, i, araVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new itb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new gtb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        yxb yxbVar = this.a;
        k61 k61Var = new k61(context, yxbVar);
        k61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        k61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = cyb.xi;
        ezb.X(k61Var, i2, yxbVar);
        ezb.G(k61Var, i2, yxbVar);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setSingleLine(true);
        k61Var.setDisablePaddingsOffsetY(true);
        pd0 pd0Var = new pd0(24.0f, i, k61Var);
        ImageReceiver imageReceiver = pd0Var.b;
        if (j == 2666000) {
            str4 = hi6.M0(2131744509, null);
            lp2 a = d9b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (rlc.C(j)) {
            str4 = hi6.M0(2131744485, null);
            lp2 a2 = d9b.a(44, "fragment");
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(j));
                z2 = X1 == null;
                String r = rlc.r(X1);
                pd0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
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
            k61Var.P = new l61(str2, runnable2, yxbVar);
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
        int i5 = cyb.Zh;
        yxb yxbVar = this.a;
        paint.setColor(cyb.u0(i5, yxbVar));
        paint2.setColor(cyb.u0(cyb.Yh, yxbVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof itb) {
                        itb itbVar = (itb) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (itbVar.b != z3 || itbVar.c != z2) {
                            itbVar.b = z3;
                            itbVar.c = z2;
                            itbVar.invalidate();
                        }
                    } else if (childAt instanceof gtb) {
                        gtb gtbVar = (gtb) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (gtbVar.b != z4 || gtbVar.c != z5) {
                            gtbVar.b = z4;
                            gtbVar.c = z5;
                            gtbVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (gtbVar.d != z6 || gtbVar.e != z2) {
                            gtbVar.d = z6;
                            gtbVar.e = z2;
                            gtbVar.invalidate();
                        }
                    } else if (childAt instanceof htb) {
                        htb htbVar = (htb) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (htbVar.c != z7 || htbVar.d != z2) {
                            htbVar.c = z7;
                            htbVar.d = z2;
                            htbVar.invalidate();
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
        yxb yxbVar = this.a;
        final dd6 dd6Var = new dd6(context, yxbVar);
        dd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        int i2 = cyb.xi;
        ezb.W(dd6Var, i2, yxbVar);
        dd6Var.setLinkTextColor(cyb.u0(i2, yxbVar));
        dd6Var.setTextSize(14);
        pd0 pd0Var = new pd0(24.0f, i, dd6Var);
        ImageReceiver imageReceiver = pd0Var.b;
        if (j == 2666000) {
            str2 = hi6.M0(2131744509, null);
            lp2 a = d9b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (rlc.C(j)) {
                str2 = hi6.M0(2131744485, null);
                lp2 a2 = d9b.a(44, "fragment");
                int M3 = bm.M(16.0f);
                int M4 = bm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(j));
                String r = rlc.r(X1);
                pd0Var.e(X1);
                str2 = r;
            } else {
                TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
                String str3 = M0 == null ? "" : M0.title;
                pd0Var.b(M0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
        if (z) {
            dd6Var.setClickable(true);
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = cyb.u0(i2, yxbVar);
        final om omVar = new om(bm.M(20.0f), dd6Var);
        omVar.k(Integer.valueOf(u0));
        omVar.J = bm.M(12.0f);
        omVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(dd6Var);
        this.r.add(omVar);
        dd6Var.addOnAttachStateChangeListener(new nq1(omVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        ezb.x(this, mutate, i2, yxbVar, PorterDuff.Mode.SRC_IN);
        xmc xmcVar = new xmc() { // from class: ftb
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // xmc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || rlc.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User X12 = lj7.s1(i3).X1(Long.valueOf(j2));
                    emojiStatus = X12 != null ? X12.emoji_status : null;
                    if (X12 != null && X12.premium) {
                        z2 = true;
                        f = si3.f(emojiStatus);
                        om omVar2 = omVar;
                        dd6 dd6Var2 = dd6Var;
                        if (f == 0) {
                            omVar2.j(f, true);
                            omVar2.m(si3.A(emojiStatus), true);
                            dd6Var2.i(omVar2);
                        } else if (z2) {
                            omVar2.g(mutate, true);
                            omVar2.m(false, true);
                            dd6Var2.i(omVar2);
                        } else {
                            dd6Var2.i(null);
                        }
                        omVar2.k(Integer.valueOf(u0));
                    }
                } else {
                    TLRPC.Chat M02 = lj7.s1(i3).M0(Long.valueOf(-j2));
                    emojiStatus = M02 != null ? M02.emoji_status : null;
                }
                z2 = false;
                f = si3.f(emojiStatus);
                om omVar22 = omVar;
                dd6 dd6Var22 = dd6Var;
                if (f == 0) {
                }
                omVar22.k(Integer.valueOf(u0));
            }
        };
        xmcVar.a(null);
        dd6Var.i(omVar);
        rv7.f(i).h(dd6Var, 2, xmcVar);
        rv7.f(i).h(dd6Var, rv7.r5, xmcVar);
        dd6Var.l(spannableStringBuilder, false);
        return m(dd6Var, str);
    }

    @Override // vxb
    public final void updateColors() {
        int i = cyb.Zh;
        yxb yxbVar = this.a;
        this.e.setColor(cyb.u0(i, yxbVar));
        this.d.setColor(cyb.u0(cyb.Yh, yxbVar));
        try {
            if (this.n != null && this.r != null) {
                int u0 = cyb.u0(cyb.xi, yxbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    dd6 dd6Var = (dd6) this.n.get(i2);
                    if (dd6Var != null) {
                        dd6Var.setLinkTextColor(u0);
                        dd6Var.invalidate();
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
            bg4.g(e, true);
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

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
