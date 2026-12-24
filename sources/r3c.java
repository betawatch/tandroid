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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r3c extends TableLayout implements e8c {
    public final h8c a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public r3c(Context context, h8c h8cVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, cn.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = h8cVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final p3c b(CharSequence charSequence) {
        e9b e9bVar = new e9b(getContext());
        int i = l8c.A6;
        h8c h8cVar = this.a;
        n9c.X(e9bVar, i, h8cVar);
        n9c.G(e9bVar, l8c.Rc, h8cVar);
        e9bVar.setTextSize(1, 14.0f);
        e9bVar.setText(u24.m(charSequence, e9bVar.getPaint().getFontMetricsInt(), false, null, 0));
        j38.i(e9bVar);
        e9bVar.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        p3c p3cVar = new p3c(this, e9bVar, true);
        tableRow.addView(p3cVar, layoutParams);
        addView(tableRow);
        return p3cVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        bo boVar = new bo(getContext());
        n9c.X(boVar, l8c.A6, this.a);
        boVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        fi7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        boVar.setText(fi7.O5(u24.m(spannableStringBuilder, boVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, boVar.getPaint().getFontMetricsInt(), false));
        j38.i(boVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new p3c(this, boVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new q3c(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new o3c(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        b81 b81Var = new b81(getContext());
        int i = l8c.A6;
        h8c h8cVar = this.a;
        n9c.X(b81Var, i, h8cVar);
        b81Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u24.m(charSequence, b81Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) c81.b(str2, runnable, h8cVar, num));
        }
        b81Var.setText(spannableStringBuilder);
        j38.i(b81Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new q3c(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new o3c(this, b81Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, q3c[] q3cVarArr, b81[] b81VarArr) {
        b81 b81Var = new b81(getContext());
        n9c.X(b81Var, l8c.A6, this.a);
        b81Var.setTextSize(1, 14.0f);
        b81Var.setText(u24.m(charSequence, b81Var.getPaint().getFontMetricsInt(), false, null, 0));
        j38.i(b81Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        q3c q3cVar = new q3c(this, str);
        if (q3cVarArr != null) {
            q3cVarArr[0] = q3cVar;
        }
        tableRow.addView(q3cVar, layoutParams);
        tableRow.addView(new o3c(this, b81Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (b81VarArr != null) {
            b81VarArr[0] = b81Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, xo6.a0(null, null, 2131742126, xo6.D0().r0().format(new Date(j)), xo6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, bdd bddVar) {
        Context context = getContext();
        h8c h8cVar = this.a;
        b81 b81Var = new b81(context, h8cVar);
        b81Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        b81Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = l8c.Rc;
        n9c.X(b81Var, i, h8cVar);
        n9c.G(b81Var, i, h8cVar);
        b81Var.setTextSize(1, 14.0f);
        b81Var.setSingleLine(true);
        b81Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new rm(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        b81Var.setText(spannableStringBuilder);
        if (str2 != null) {
            b81Var.S = new c81(str2, bddVar, h8cVar);
        }
        return m(b81Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, abb abbVar, String str2, add addVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        vj6 vj6Var = new vj6(getContext(), null);
        vj6Var.setTypeface(cn.r1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        vj6Var.setTextSize(1, f);
        int i2 = l8c.d5;
        h8c h8cVar = this.a;
        n9c.X(vj6Var, i2, h8cVar);
        vj6Var.setMaxLines(4);
        vj6Var.setSingleLine(false);
        vj6Var.setText(charSequence);
        vj6Var.setDisablePaddingsOffsetY(true);
        vj6Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(10.66f), cn.M(9.33f));
        frameLayout.addView(vj6Var, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            c81 c81Var = new c81(str2, addVar, h8cVar);
            b81 b81Var = new b81(getContext(), h8cVar);
            b81Var.setTextSize(1, f);
            b81Var.setPadding(0, cn.M(9.33f), 0, cn.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(c81Var, 0, spannableString.length(), 33);
            b81Var.setText(spannableString);
            float f2 = (abbVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) vj6Var.getLayoutParams()).rightMargin = cn.M(f2) + c81Var.a();
            frameLayout.addView(b81Var, mgf.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new vbb(vj6Var, b81Var, b));
        }
        if (abbVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = l8c.p6;
            n9c.s(imageView, i3, h8cVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new o2c(charSequence, abbVar, (byte) 2));
            anf.a(imageView);
            l4a d0 = l8c.d0(l8c.q1(0.1f, l8c.u0(i3, h8cVar)), 7, -1);
            j9c K = n9c.K(0.1f, i3);
            imageView.setBackground(d0);
            n9c.j(imageView, d0, null, K, h8cVar);
            frameLayout.addView(imageView, mgf.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, abb abbVar) {
        k(str, charSequence, i, abbVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new q3c(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new o3c(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        h8c h8cVar = this.a;
        b81 b81Var = new b81(context, h8cVar);
        b81Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        b81Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = l8c.xi;
        n9c.X(b81Var, i2, h8cVar);
        n9c.G(b81Var, i2, h8cVar);
        b81Var.setTextSize(1, 14.0f);
        b81Var.setSingleLine(true);
        b81Var.setDisablePaddingsOffsetY(true);
        af0 af0Var = new af0(24.0f, i, b81Var);
        ImageReceiver imageReceiver = af0Var.b;
        if (j == 2666000) {
            str4 = xo6.M0(2131744399, null);
            sr2 a = xib.a(44, "anonymous");
            int M = cn.M(16.0f);
            int M2 = cn.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.f0(a);
            z2 = false;
            z3 = false;
        } else if (uwc.C(j)) {
            str4 = xo6.M0(2131744375, null);
            sr2 a2 = xib.a(44, "fragment");
            int M3 = cn.M(16.0f);
            int M4 = cn.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.f0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User a22 = pq7.v1(i).a2(Long.valueOf(j));
                z2 = a22 == null;
                String r = uwc.r(a22);
                af0Var.e(a22);
                str4 = r;
            } else {
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
                if (N0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = N0.title;
                    z = false;
                }
                af0Var.b(N0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(af0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new rm(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            b81Var.S = new c81(str2, runnable2, h8cVar);
        }
        b81Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(b81Var, str);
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
        int i5 = l8c.Zh;
        h8c h8cVar = this.a;
        paint.setColor(l8c.u0(i5, h8cVar));
        paint2.setColor(l8c.u0(l8c.Yh, h8cVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof q3c) {
                        q3c q3cVar = (q3c) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (q3cVar.b != z3 || q3cVar.c != z2) {
                            q3cVar.b = z3;
                            q3cVar.c = z2;
                            q3cVar.invalidate();
                        }
                    } else if (childAt instanceof o3c) {
                        o3c o3cVar = (o3c) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (o3cVar.b != z4 || o3cVar.c != z5) {
                            o3cVar.b = z4;
                            o3cVar.c = z5;
                            o3cVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (o3cVar.d != z6 || o3cVar.e != z2) {
                            o3cVar.d = z6;
                            o3cVar.e = z2;
                            o3cVar.invalidate();
                        }
                    } else if (childAt instanceof p3c) {
                        p3c p3cVar = (p3c) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (p3cVar.c != z7 || p3cVar.d != z2) {
                            p3cVar.c = z7;
                            p3cVar.d = z2;
                            p3cVar.invalidate();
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
        h8c h8cVar = this.a;
        final tj6 tj6Var = new tj6(context, h8cVar);
        tj6Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        int i2 = l8c.xi;
        n9c.W(tj6Var, i2, h8cVar);
        tj6Var.setLinkTextColor(l8c.u0(i2, h8cVar));
        tj6Var.setTextSize(14);
        af0 af0Var = new af0(24.0f, i, tj6Var);
        ImageReceiver imageReceiver = af0Var.b;
        if (j == 2666000) {
            str2 = xo6.M0(2131744399, null);
            sr2 a = xib.a(44, "anonymous");
            int M = cn.M(16.0f);
            int M2 = cn.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.f0(a);
            z = false;
        } else {
            if (uwc.C(j)) {
                str2 = xo6.M0(2131744375, null);
                sr2 a2 = xib.a(44, "fragment");
                int M3 = cn.M(16.0f);
                int M4 = cn.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.f0(a2);
            } else if (j >= 0) {
                TLRPC.User a22 = pq7.v1(i).a2(Long.valueOf(j));
                String r = uwc.r(a22);
                af0Var.e(a22);
                str2 = r;
            } else {
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
                String str3 = N0 == null ? "" : N0.title;
                af0Var.b(N0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(af0Var, 0, 1, 33);
        if (z) {
            tj6Var.setClickable(true);
            spannableStringBuilder.setSpan(new rm(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = l8c.u0(i2, h8cVar);
        final pn pnVar = new pn(cn.M(20.0f), tj6Var);
        pnVar.k(Integer.valueOf(u0));
        pnVar.M = cn.M(12.0f);
        pnVar.N = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(tj6Var);
        this.r.add(pnVar);
        tj6Var.addOnAttachStateChangeListener(new js1(pnVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        n9c.x(this, mutate, i2, h8cVar, PorterDuff.Mode.SRC_IN);
        kyc kycVar = new kyc() { // from class: n3c
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // kyc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || uwc.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User a23 = pq7.v1(i3).a2(Long.valueOf(j2));
                    emojiStatus = a23 != null ? a23.emoji_status : null;
                    if (a23 != null && a23.premium) {
                        z2 = true;
                        f = km3.f(emojiStatus);
                        pn pnVar2 = pnVar;
                        tj6 tj6Var2 = tj6Var;
                        if (f == 0) {
                            pnVar2.j(f, true);
                            pnVar2.m(km3.A(emojiStatus), true);
                            tj6Var2.i(pnVar2);
                        } else if (z2) {
                            pnVar2.g(mutate, true);
                            pnVar2.m(false, true);
                            tj6Var2.i(pnVar2);
                        } else {
                            tj6Var2.i(null);
                        }
                        pnVar2.k(Integer.valueOf(u0));
                    }
                } else {
                    TLRPC.Chat N02 = pq7.v1(i3).N0(Long.valueOf(-j2));
                    emojiStatus = N02 != null ? N02.emoji_status : null;
                }
                z2 = false;
                f = km3.f(emojiStatus);
                pn pnVar22 = pnVar;
                tj6 tj6Var22 = tj6Var;
                if (f == 0) {
                }
                pnVar22.k(Integer.valueOf(u0));
            }
        };
        kycVar.a(null);
        tj6Var.i(pnVar);
        j38.f(i).h(tj6Var, 2, kycVar);
        j38.f(i).h(tj6Var, j38.v5, kycVar);
        tj6Var.l(spannableStringBuilder, false);
        return m(tj6Var, str);
    }

    @Override // e8c
    public final void updateColors() {
        int i = l8c.Zh;
        h8c h8cVar = this.a;
        this.e.setColor(l8c.u0(i, h8cVar));
        this.d.setColor(l8c.u0(l8c.Yh, h8cVar));
        try {
            if (this.n != null && this.r != null) {
                int u0 = l8c.u0(l8c.xi, h8cVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    tj6 tj6Var = (tj6) this.n.get(i2);
                    if (tj6Var != null) {
                        tj6Var.setLinkTextColor(u0);
                        tj6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    pn pnVar = (pn) this.r.get(i3);
                    if (pnVar != null) {
                        pnVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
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

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
