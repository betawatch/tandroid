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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hmb extends TableLayout implements tqb {
    public final wqb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public hmb(Context context, wqb wqbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, hm.L(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = wqbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final fmb b(CharSequence charSequence) {
        osa osaVar = new osa(getContext());
        int i = brb.G6;
        wqb wqbVar = this.a;
        asb.X(osaVar, i, wqbVar);
        asb.G(osaVar, brb.Xc, wqbVar);
        osaVar.setTextSize(1, 14.0f);
        osaVar.setText(uw3.m(charSequence, osaVar.getPaint().getFontMetricsInt(), false, null, 0));
        op7.i(osaVar);
        osaVar.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        fmb fmbVar = new fmb(this, osaVar, true);
        tableRow.addView(fmbVar, layoutParams);
        addView(tableRow);
        return fmbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        gn gnVar = new gn(getContext());
        asb.X(gnVar, brb.G6, this.a);
        gnVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        s67.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        gnVar.setText(s67.A5(uw3.m(spannableStringBuilder, gnVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, gnVar.getPaint().getFontMetricsInt(), false));
        op7.i(gnVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new fmb(this, gnVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new gmb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new emb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        y51 y51Var = new y51(getContext());
        int i = brb.G6;
        wqb wqbVar = this.a;
        asb.X(y51Var, i, wqbVar);
        y51Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uw3.m(charSequence, y51Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) z51.b(str2, runnable, wqbVar, num));
        }
        y51Var.setText(spannableStringBuilder);
        op7.i(y51Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new gmb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new emb(this, y51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, gmb[] gmbVarArr, y51[] y51VarArr) {
        y51 y51Var = new y51(getContext());
        asb.X(y51Var, brb.G6, this.a);
        y51Var.setTextSize(1, 14.0f);
        y51Var.setText(uw3.m(charSequence, y51Var.getPaint().getFontMetricsInt(), false, null, 0));
        op7.i(y51Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        gmb gmbVar = new gmb(this, str);
        if (gmbVarArr != null) {
            gmbVarArr[0] = gmbVar;
        }
        tableRow.addView(gmbVar, layoutParams);
        tableRow.addView(new emb(this, y51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (y51VarArr != null) {
            y51VarArr[0] = y51Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, nd6.a0(null, null, 2131742382, nd6.D0().r0().format(new Date(j)), nd6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, ssc sscVar) {
        Context context = getContext();
        wqb wqbVar = this.a;
        y51 y51Var = new y51(context, wqbVar);
        y51Var.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
        y51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = brb.Xc;
        asb.X(y51Var, i, wqbVar);
        asb.G(y51Var, i, wqbVar);
        y51Var.setTextSize(1, 14.0f);
        y51Var.setSingleLine(true);
        y51Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new wl(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        y51Var.setText(spannableStringBuilder);
        if (str2 != null) {
            y51Var.P = new z51(str2, sscVar, wqbVar);
        }
        return m(y51Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, naa naaVar, String str2, rsc rscVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        final n86 n86Var = new n86(getContext(), null);
        n86Var.setTypeface(hm.n1("fonts/rmono.ttf"));
        float f = i;
        n86Var.setTextSize(1, f);
        int i2 = brb.j5;
        wqb wqbVar = this.a;
        asb.X(n86Var, i2, wqbVar);
        n86Var.setMaxLines(4);
        n86Var.setSingleLine(false);
        n86Var.setText(charSequence);
        n86Var.setDisablePaddingsOffsetY(true);
        n86Var.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(10.66f), hm.L(9.33f));
        frameLayout.addView(n86Var, dve.d(-1, -1.0f, op7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            z51 z51Var = new z51(str2, rscVar, wqbVar);
            final y51 y51Var = new y51(getContext(), wqbVar);
            y51Var.setTextSize(1, f);
            y51Var.setPadding(0, hm.L(9.33f), 0, hm.L(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(z51Var, 0, spannableString.length(), 33);
            y51Var.setText(spannableString);
            float f2 = (naaVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) n86Var.getLayoutParams()).rightMargin = hm.L(f2) + z51Var.a();
            frameLayout.addView(y51Var, dve.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: cmb
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    n86 n86Var2 = n86.this;
                    if (n86Var2.getLayout() == null || n86Var2.getLayout().getLineCount() <= 0) {
                        return;
                    }
                    float lineRight = n86Var2.getLayout().getLineRight(0) + n86Var2.getPaddingLeft() + n86Var2.getLeft() + hm.L(6.0f);
                    y51Var.setTranslationX(Math.min(0.0f, lineRight - r0.getLeft()));
                }
            });
        }
        if (naaVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = brb.v6;
            asb.s(imageView, i3, wqbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new y09(charSequence, naaVar, (byte) 29));
            s1f.a(imageView);
            hg0 f0 = brb.f0(brb.p1(0.1f, brb.v0(i3, wqbVar)), 7, -1);
            wrb K = asb.K(0.1f, i3);
            imageView.setBackground(f0);
            asb.j(imageView, f0, null, K, wqbVar);
            frameLayout.addView(imageView, dve.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, naa naaVar) {
        k(str, charSequence, i, naaVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new gmb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new emb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        wqb wqbVar = this.a;
        y51 y51Var = new y51(context, wqbVar);
        y51Var.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
        y51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = brb.Fi;
        asb.X(y51Var, i2, wqbVar);
        asb.G(y51Var, i2, wqbVar);
        y51Var.setTextSize(1, 14.0f);
        y51Var.setSingleLine(true);
        y51Var.setDisablePaddingsOffsetY(true);
        gd0 gd0Var = new gd0(24.0f, i, y51Var);
        ImageReceiver imageReceiver = gd0Var.b;
        if (j == 2666000) {
            str4 = nd6.M0(2131744574, null);
            go2 a = c2b.a(44, "anonymous");
            int L = hm.L(16.0f);
            int L2 = hm.L(16.0f);
            a.e = L;
            a.f = L2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (nec.C(j)) {
            str4 = nd6.M0(2131744550, null);
            go2 a2 = c2b.a(44, "fragment");
            int L3 = hm.L(16.0f);
            int L4 = hm.L(16.0f);
            a2.e = L3;
            a2.f = L4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
                z2 = Y1 == null;
                String r = nec.r(Y1);
                gd0Var.e(Y1);
                str4 = r;
            } else {
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
                if (N0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = N0.title;
                    z = false;
                }
                gd0Var.b(N0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(gd0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new wl(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            y51Var.P = new z51(str2, runnable2, wqbVar);
        }
        y51Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(y51Var, str);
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
        int i5 = brb.hi;
        wqb wqbVar = this.a;
        paint.setColor(brb.v0(i5, wqbVar));
        paint2.setColor(brb.v0(brb.gi, wqbVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof gmb) {
                        gmb gmbVar = (gmb) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (gmbVar.b != z3 || gmbVar.c != z2) {
                            gmbVar.b = z3;
                            gmbVar.c = z2;
                            gmbVar.invalidate();
                        }
                    } else if (childAt instanceof emb) {
                        emb embVar = (emb) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (embVar.b != z4 || embVar.c != z5) {
                            embVar.b = z4;
                            embVar.c = z5;
                            embVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (embVar.d != z6 || embVar.e != z2) {
                            embVar.d = z6;
                            embVar.e = z2;
                            embVar.invalidate();
                        }
                    } else if (childAt instanceof fmb) {
                        fmb fmbVar = (fmb) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (fmbVar.c != z7 || fmbVar.d != z2) {
                            fmbVar.c = z7;
                            fmbVar.d = z2;
                            fmbVar.invalidate();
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
        wqb wqbVar = this.a;
        final l86 l86Var = new l86(context, wqbVar);
        l86Var.setPadding(hm.L(12.66f), hm.L(9.33f), hm.L(12.66f), hm.L(9.33f));
        int i2 = brb.Fi;
        asb.W(l86Var, i2, wqbVar);
        l86Var.setLinkTextColor(brb.v0(i2, wqbVar));
        l86Var.setTextSize(14);
        gd0 gd0Var = new gd0(24.0f, i, l86Var);
        ImageReceiver imageReceiver = gd0Var.b;
        if (j == 2666000) {
            str2 = nd6.M0(2131744574, null);
            go2 a = c2b.a(44, "anonymous");
            int L = hm.L(16.0f);
            int L2 = hm.L(16.0f);
            a.e = L;
            a.f = L2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (nec.C(j)) {
                str2 = nd6.M0(2131744550, null);
                go2 a2 = c2b.a(44, "fragment");
                int L3 = hm.L(16.0f);
                int L4 = hm.L(16.0f);
                a2.e = L3;
                a2.f = L4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
                String r = nec.r(Y1);
                gd0Var.e(Y1);
                str2 = r;
            } else {
                TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
                String str3 = N0 == null ? "" : N0.title;
                gd0Var.b(N0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(gd0Var, 0, 1, 33);
        if (z) {
            l86Var.setClickable(true);
            spannableStringBuilder.setSpan(new wl(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int v0 = brb.v0(i2, wqbVar);
        final um umVar = new um(hm.L(20.0f), l86Var);
        umVar.k(Integer.valueOf(v0));
        umVar.J = hm.L(12.0f);
        umVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(l86Var);
        this.r.add(umVar);
        l86Var.addOnAttachStateChangeListener(new fq1(umVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        asb.x(this, mutate, i2, wqbVar, PorterDuff.Mode.SRC_IN);
        rfc rfcVar = new rfc() { // from class: dmb
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // rfc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || nec.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User Y12 = ye7.t1(i3).Y1(Long.valueOf(j2));
                    emojiStatus = Y12 != null ? Y12.emoji_status : null;
                    if (Y12 != null && Y12.premium) {
                        z2 = true;
                        f = fh3.f(emojiStatus);
                        um umVar2 = umVar;
                        l86 l86Var2 = l86Var;
                        if (f == 0) {
                            umVar2.j(f, true);
                            umVar2.m(fh3.A(emojiStatus), true);
                            l86Var2.i(umVar2);
                        } else if (z2) {
                            umVar2.g(mutate, true);
                            umVar2.m(false, true);
                            l86Var2.i(umVar2);
                        } else {
                            l86Var2.i(null);
                        }
                        umVar2.k(Integer.valueOf(v0));
                    }
                } else {
                    TLRPC.Chat N02 = ye7.t1(i3).N0(Long.valueOf(-j2));
                    emojiStatus = N02 != null ? N02.emoji_status : null;
                }
                z2 = false;
                f = fh3.f(emojiStatus);
                um umVar22 = umVar;
                l86 l86Var22 = l86Var;
                if (f == 0) {
                }
                umVar22.k(Integer.valueOf(v0));
            }
        };
        rfcVar.a(null);
        l86Var.i(umVar);
        op7.f(i).h(l86Var, 2, rfcVar);
        op7.f(i).h(l86Var, op7.p5, rfcVar);
        l86Var.l(spannableStringBuilder, false);
        return m(l86Var, str);
    }

    @Override // tqb
    public final void updateColors() {
        int i = brb.hi;
        wqb wqbVar = this.a;
        this.e.setColor(brb.v0(i, wqbVar));
        this.d.setColor(brb.v0(brb.gi, wqbVar));
        try {
            if (this.n != null && this.r != null) {
                int v0 = brb.v0(brb.Fi, wqbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    l86 l86Var = (l86) this.n.get(i2);
                    if (l86Var != null) {
                        l86Var.setLinkTextColor(v0);
                        l86Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    um umVar = (um) this.r.get(i3);
                    if (umVar != null) {
                        umVar.k(Integer.valueOf(v0));
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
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

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
