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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class urb extends TableLayout implements fwb {
    public final iwb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public urb(Context context, iwb iwbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, bm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = iwbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final srb b(CharSequence charSequence) {
        dya dyaVar = new dya(getContext());
        int i = nwb.G6;
        iwb iwbVar = this.a;
        lxb.X(dyaVar, i, iwbVar);
        lxb.G(dyaVar, nwb.Xc, iwbVar);
        dyaVar.setTextSize(1, 14.0f);
        dyaVar.setText(dy3.m(charSequence, dyaVar.getPaint().getFontMetricsInt(), false, null, 0));
        dv7.i(dyaVar);
        dyaVar.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        srb srbVar = new srb(this, dyaVar, true);
        tableRow.addView(srbVar, layoutParams);
        addView(tableRow);
        return srbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        an anVar = new an(getContext());
        lxb.X(anVar, nwb.G6, this.a);
        anVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        pa7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        anVar.setText(pa7.C5(dy3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, anVar.getPaint().getFontMetricsInt(), false));
        dv7.i(anVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new srb(this, anVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new trb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new rrb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        h61 h61Var = new h61(getContext());
        int i = nwb.G6;
        iwb iwbVar = this.a;
        lxb.X(h61Var, i, iwbVar);
        h61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dy3.m(charSequence, h61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) i61.b(str2, runnable, iwbVar, num));
        }
        h61Var.setText(spannableStringBuilder);
        dv7.i(h61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new trb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new rrb(this, h61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, trb[] trbVarArr, h61[] h61VarArr) {
        h61 h61Var = new h61(getContext());
        lxb.X(h61Var, nwb.G6, this.a);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setText(dy3.m(charSequence, h61Var.getPaint().getFontMetricsInt(), false, null, 0));
        dv7.i(h61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        trb trbVar = new trb(this, str);
        if (trbVarArr != null) {
            trbVarArr[0] = trbVar;
        }
        tableRow.addView(trbVar, layoutParams);
        tableRow.addView(new rrb(this, h61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (h61VarArr != null) {
            h61VarArr[0] = h61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, kh6.a0(null, null, 2131742274, kh6.D0().r0().format(new Date(j)), kh6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, iyc iycVar) {
        Context context = getContext();
        iwb iwbVar = this.a;
        h61 h61Var = new h61(context, iwbVar);
        h61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        h61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = nwb.Xc;
        lxb.X(h61Var, i, iwbVar);
        lxb.G(h61Var, i, iwbVar);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setSingleLine(true);
        h61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new ql(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        h61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            h61Var.P = new i61(str2, iycVar, iwbVar);
        }
        return m(h61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, fqa fqaVar, String str2, hyc hycVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ic6 ic6Var = new ic6(getContext(), null);
        ic6Var.setTypeface(bm.q1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        ic6Var.setTextSize(1, f);
        int i2 = nwb.j5;
        iwb iwbVar = this.a;
        lxb.X(ic6Var, i2, iwbVar);
        byte b2 = 4;
        ic6Var.setMaxLines(4);
        ic6Var.setSingleLine(false);
        ic6Var.setText(charSequence);
        ic6Var.setDisablePaddingsOffsetY(true);
        ic6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(10.66f), bm.M(9.33f));
        frameLayout.addView(ic6Var, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            i61 i61Var = new i61(str2, hycVar, iwbVar);
            h61 h61Var = new h61(getContext(), iwbVar);
            h61Var.setTextSize(1, f);
            h61Var.setPadding(0, bm.M(9.33f), 0, bm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(i61Var, 0, spannableString.length(), 33);
            h61Var.setText(spannableString);
            float f2 = (fqaVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) ic6Var.getLayoutParams()).rightMargin = bm.M(f2) + i61Var.a();
            frameLayout.addView(h61Var, k1f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new s0b(ic6Var, h61Var, b));
        }
        if (fqaVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = nwb.v6;
            lxb.s(imageView, i3, iwbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new ahb(charSequence, fqaVar, b2));
            w7f.a(imageView);
            pg0 f0 = nwb.f0(nwb.r1(0.1f, nwb.w0(i3, iwbVar)), 7, -1);
            hxb K = lxb.K(0.1f, i3);
            imageView.setBackground(f0);
            lxb.j(imageView, f0, null, K, iwbVar);
            frameLayout.addView(imageView, k1f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, fqa fqaVar) {
        k(str, charSequence, i, fqaVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new trb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new rrb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        iwb iwbVar = this.a;
        h61 h61Var = new h61(context, iwbVar);
        h61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        h61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = nwb.Di;
        lxb.X(h61Var, i2, iwbVar);
        lxb.G(h61Var, i2, iwbVar);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setSingleLine(true);
        h61Var.setDisablePaddingsOffsetY(true);
        od0 od0Var = new od0(24.0f, i, h61Var);
        ImageReceiver imageReceiver = od0Var.b;
        if (j == 2666000) {
            str4 = kh6.M0(2131744539, null);
            zo2 a = s7b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (bkc.C(j)) {
            str4 = kh6.M0(2131744515, null);
            zo2 a2 = s7b.a(44, "fragment");
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
                z2 = X1 == null;
                String r = bkc.r(X1);
                od0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                od0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            h61Var.P = new i61(str2, runnable2, iwbVar);
        }
        h61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(h61Var, str);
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
        int i5 = nwb.fi;
        iwb iwbVar = this.a;
        paint.setColor(nwb.w0(i5, iwbVar));
        paint2.setColor(nwb.w0(nwb.ei, iwbVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof trb) {
                        trb trbVar = (trb) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (trbVar.b != z3 || trbVar.c != z2) {
                            trbVar.b = z3;
                            trbVar.c = z2;
                            trbVar.invalidate();
                        }
                    } else if (childAt instanceof rrb) {
                        rrb rrbVar = (rrb) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (rrbVar.b != z4 || rrbVar.c != z5) {
                            rrbVar.b = z4;
                            rrbVar.c = z5;
                            rrbVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (rrbVar.d != z6 || rrbVar.e != z2) {
                            rrbVar.d = z6;
                            rrbVar.e = z2;
                            rrbVar.invalidate();
                        }
                    } else if (childAt instanceof srb) {
                        srb srbVar = (srb) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (srbVar.c != z7 || srbVar.d != z2) {
                            srbVar.c = z7;
                            srbVar.d = z2;
                            srbVar.invalidate();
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
        iwb iwbVar = this.a;
        final gc6 gc6Var = new gc6(context, iwbVar);
        gc6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        int i2 = nwb.Di;
        lxb.W(gc6Var, i2, iwbVar);
        gc6Var.setLinkTextColor(nwb.w0(i2, iwbVar));
        gc6Var.setTextSize(14);
        od0 od0Var = new od0(24.0f, i, gc6Var);
        ImageReceiver imageReceiver = od0Var.b;
        if (j == 2666000) {
            str2 = kh6.M0(2131744539, null);
            zo2 a = s7b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (bkc.C(j)) {
                str2 = kh6.M0(2131744515, null);
                zo2 a2 = s7b.a(44, "fragment");
                int M3 = bm.M(16.0f);
                int M4 = bm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
                String r = bkc.r(X1);
                od0Var.e(X1);
                str2 = r;
            } else {
                TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
                String str3 = M0 == null ? "" : M0.title;
                od0Var.b(M0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
        if (z) {
            gc6Var.setClickable(true);
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int w0 = nwb.w0(i2, iwbVar);
        final om omVar = new om(bm.M(20.0f), gc6Var);
        omVar.k(Integer.valueOf(w0));
        omVar.J = bm.M(12.0f);
        omVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(gc6Var);
        this.r.add(omVar);
        gc6Var.addOnAttachStateChangeListener(new rq1(omVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        lxb.x(this, mutate, i2, iwbVar, PorterDuff.Mode.SRC_IN);
        glc glcVar = new glc() { // from class: qrb
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // glc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || bkc.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User X12 = xi7.s1(i3).X1(Long.valueOf(j2));
                    emojiStatus = X12 != null ? X12.emoji_status : null;
                    if (X12 != null && X12.premium) {
                        z2 = true;
                        f = gi3.f(emojiStatus);
                        om omVar2 = omVar;
                        gc6 gc6Var2 = gc6Var;
                        if (f == 0) {
                            omVar2.j(f, true);
                            omVar2.m(gi3.A(emojiStatus), true);
                            gc6Var2.i(omVar2);
                        } else if (z2) {
                            omVar2.g(mutate, true);
                            omVar2.m(false, true);
                            gc6Var2.i(omVar2);
                        } else {
                            gc6Var2.i(null);
                        }
                        omVar2.k(Integer.valueOf(w0));
                    }
                } else {
                    TLRPC.Chat M02 = xi7.s1(i3).M0(Long.valueOf(-j2));
                    emojiStatus = M02 != null ? M02.emoji_status : null;
                }
                z2 = false;
                f = gi3.f(emojiStatus);
                om omVar22 = omVar;
                gc6 gc6Var22 = gc6Var;
                if (f == 0) {
                }
                omVar22.k(Integer.valueOf(w0));
            }
        };
        glcVar.a(null);
        gc6Var.i(omVar);
        dv7.f(i).h(gc6Var, 2, glcVar);
        dv7.f(i).h(gc6Var, dv7.r5, glcVar);
        gc6Var.l(spannableStringBuilder, false);
        return m(gc6Var, str);
    }

    @Override // fwb
    public final void updateColors() {
        int i = nwb.fi;
        iwb iwbVar = this.a;
        this.e.setColor(nwb.w0(i, iwbVar));
        this.d.setColor(nwb.w0(nwb.ei, iwbVar));
        try {
            if (this.n != null && this.r != null) {
                int w0 = nwb.w0(nwb.Di, iwbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    gc6 gc6Var = (gc6) this.n.get(i2);
                    if (gc6Var != null) {
                        gc6Var.setLinkTextColor(w0);
                        gc6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    om omVar = (om) this.r.get(i3);
                    if (omVar != null) {
                        omVar.k(Integer.valueOf(w0));
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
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

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
