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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nld extends TableLayout implements ypd {
    public final bqd a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public float n;
    public ArrayList r;
    public ArrayList s;

    public nld(Context context, bqd bqdVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, an.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = bqdVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final lld b(CharSequence charSequence) {
        y7b y7bVar = new y7b(getContext());
        int i = fqd.A6;
        bqd bqdVar = this.a;
        hrd.X(y7bVar, i, bqdVar);
        hrd.G(y7bVar, fqd.Rc, bqdVar);
        y7bVar.setTextSize(1, 14.0f);
        y7bVar.setText(o24.m(charSequence, y7bVar.getPaint().getFontMetricsInt(), false, null, 0));
        q28.i(y7bVar);
        y7bVar.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        lld lldVar = new lld(this, y7bVar, true);
        tableRow.addView(lldVar, layoutParams);
        addView(tableRow);
        return lldVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        zn znVar = new zn(getContext());
        hrd.X(znVar, fqd.A6, this.a);
        znVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        hh7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        znVar.setText(hh7.O5(o24.m(spannableStringBuilder, znVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, znVar.getPaint().getFontMetricsInt(), false));
        q28.i(znVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new lld(this, znVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new mld(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new kld(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        u71 u71Var = new u71(getContext());
        int i = fqd.A6;
        bqd bqdVar = this.a;
        hrd.X(u71Var, i, bqdVar);
        u71Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o24.m(charSequence, u71Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) v71.b(str2, runnable, bqdVar, num));
        }
        u71Var.setText(spannableStringBuilder);
        q28.i(u71Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new mld(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new kld(this, u71Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, mld[] mldVarArr, u71[] u71VarArr) {
        u71 u71Var = new u71(getContext());
        hrd.X(u71Var, fqd.A6, this.a);
        u71Var.setTextSize(1, 14.0f);
        u71Var.setText(o24.m(charSequence, u71Var.getPaint().getFontMetricsInt(), false, null, 0));
        q28.i(u71Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        mld mldVar = new mld(this, str);
        if (mldVarArr != null) {
            mldVarArr[0] = mldVar;
        }
        tableRow.addView(mldVar, layoutParams);
        tableRow.addView(new kld(this, u71Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (u71VarArr != null) {
            u71VarArr[0] = u71Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, oo6.a0(null, null, 2131742129, oo6.D0().r0().format(new Date(j)), oo6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, vue vueVar) {
        Context context = getContext();
        bqd bqdVar = this.a;
        u71 u71Var = new u71(context, bqdVar);
        u71Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        u71Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = fqd.Rc;
        hrd.X(u71Var, i, bqdVar);
        hrd.G(u71Var, i, bqdVar);
        u71Var.setTextSize(1, 14.0f);
        u71Var.setSingleLine(true);
        u71Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new pm(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        u71Var.setText(spannableStringBuilder);
        if (str2 != null) {
            u71Var.S = new v71(str2, vueVar, bqdVar);
        }
        return m(u71Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, uab uabVar, String str2, uue uueVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        nj6 nj6Var = new nj6(getContext(), null);
        nj6Var.setTypeface(an.r1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        nj6Var.setTextSize(1, f);
        int i2 = fqd.d5;
        bqd bqdVar = this.a;
        hrd.X(nj6Var, i2, bqdVar);
        nj6Var.setMaxLines(4);
        nj6Var.setSingleLine(false);
        nj6Var.setText(charSequence);
        nj6Var.setDisablePaddingsOffsetY(true);
        nj6Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(10.66f), an.M(9.33f));
        frameLayout.addView(nj6Var, hyg.d(-1, -1.0f, q28.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            v71 v71Var = new v71(str2, uueVar, bqdVar);
            u71 u71Var = new u71(getContext(), bqdVar);
            u71Var.setTextSize(1, f);
            u71Var.setPadding(0, an.M(9.33f), 0, an.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(v71Var, 0, spannableString.length(), 33);
            u71Var.setText(spannableString);
            float f2 = (uabVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) nj6Var.getLayoutParams()).rightMargin = an.M(f2) + v71Var.a();
            frameLayout.addView(u71Var, hyg.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new oab(nj6Var, u71Var, b));
        }
        if (uabVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = fqd.p6;
            hrd.s(imageView, i3, bqdVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new kkd(charSequence, uabVar, (byte) 2));
            y4h.a(imageView);
            f3a d0 = fqd.d0(fqd.q1(0.1f, fqd.u0(i3, bqdVar)), 7, -1);
            drd K = hrd.K(0.1f, i3);
            imageView.setBackground(d0);
            hrd.j(imageView, d0, null, K, bqdVar);
            frameLayout.addView(imageView, hyg.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, uab uabVar) {
        k(str, charSequence, i, uabVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new mld(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new kld(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        bqd bqdVar = this.a;
        u71 u71Var = new u71(context, bqdVar);
        u71Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        u71Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = fqd.xi;
        hrd.X(u71Var, i2, bqdVar);
        hrd.G(u71Var, i2, bqdVar);
        u71Var.setTextSize(1, 14.0f);
        u71Var.setSingleLine(true);
        u71Var.setDisablePaddingsOffsetY(true);
        ye0 ye0Var = new ye0(24.0f, i, u71Var);
        ImageReceiver imageReceiver = ye0Var.b;
        if (j == 2666000) {
            str4 = oo6.M0(2131744402, null);
            jr2 a = rhb.a(44, "anonymous");
            int M = an.M(16.0f);
            int M2 = an.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.f0(a);
            z2 = false;
            z3 = false;
        } else if (nee.C(j)) {
            str4 = oo6.M0(2131744378, null);
            jr2 a2 = rhb.a(44, "fragment");
            int M3 = an.M(16.0f);
            int M4 = an.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.f0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
                z2 = b2 == null;
                String r = nee.r(b2);
                ye0Var.e(b2);
                str4 = r;
            } else {
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = O0.title;
                    z = false;
                }
                ye0Var.b(O0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(ye0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new pm(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            u71Var.S = new v71(str2, runnable2, bqdVar);
        }
        u71Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(u71Var, str);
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
        int i5 = fqd.Zh;
        bqd bqdVar = this.a;
        paint.setColor(fqd.u0(i5, bqdVar));
        paint2.setColor(fqd.u0(fqd.Yh, bqdVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof mld) {
                        mld mldVar = (mld) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (mldVar.b != z3 || mldVar.c != z2) {
                            mldVar.b = z3;
                            mldVar.c = z2;
                            mldVar.invalidate();
                        }
                    } else if (childAt instanceof kld) {
                        kld kldVar = (kld) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (kldVar.b != z4 || kldVar.c != z5) {
                            kldVar.b = z4;
                            kldVar.c = z5;
                            kldVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (kldVar.d != z6 || kldVar.e != z2) {
                            kldVar.d = z6;
                            kldVar.e = z2;
                            kldVar.invalidate();
                        }
                    } else if (childAt instanceof lld) {
                        lld lldVar = (lld) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (lldVar.c != z7 || lldVar.d != z2) {
                            lldVar.c = z7;
                            lldVar.d = z2;
                            lldVar.invalidate();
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
                if (childAt instanceof mld) {
                    mld mldVar = (mld) childAt;
                    int i4 = mld.d;
                    float f = 0.0f;
                    for (String str : mldVar.getText().toString().split("\\s+")) {
                        f = Math.max(f, mldVar.getPaint().measureText(str));
                    }
                    int max = Math.max(size, mldVar.getPaddingRight() + mldVar.getPaddingLeft() + ((int) Math.ceil(f)));
                    if (mldVar.getMaxWidth() != max) {
                        mldVar.setMaxWidth(max);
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
        bqd bqdVar = this.a;
        final lj6 lj6Var = new lj6(context, bqdVar);
        lj6Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        int i2 = fqd.xi;
        hrd.W(lj6Var, i2, bqdVar);
        lj6Var.setLinkTextColor(fqd.u0(i2, bqdVar));
        lj6Var.setTextSize(14);
        ye0 ye0Var = new ye0(24.0f, i, lj6Var);
        ImageReceiver imageReceiver = ye0Var.b;
        if (j == 2666000) {
            str2 = oo6.M0(2131744402, null);
            jr2 a = rhb.a(44, "anonymous");
            int M = an.M(16.0f);
            int M2 = an.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.f0(a);
            z = false;
        } else {
            if (nee.C(j)) {
                str2 = oo6.M0(2131744378, null);
                jr2 a2 = rhb.a(44, "fragment");
                int M3 = an.M(16.0f);
                int M4 = an.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.f0(a2);
            } else if (j >= 0) {
                TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
                String r = nee.r(b2);
                ye0Var.e(b2);
                str2 = r;
            } else {
                TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
                String str3 = O0 == null ? "" : O0.title;
                ye0Var.b(O0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(ye0Var, 0, 1, 33);
        if (z) {
            lj6Var.setClickable(true);
            spannableStringBuilder.setSpan(new pm(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = fqd.u0(i2, bqdVar);
        final nn nnVar = new nn(an.M(20.0f), lj6Var);
        nnVar.k(Integer.valueOf(u0));
        nnVar.M = an.M(12.0f);
        nnVar.N = 0;
        if (this.r == null) {
            this.r = new ArrayList();
            this.s = new ArrayList();
        }
        this.r.add(lj6Var);
        this.s.add(nnVar);
        lj6Var.addOnAttachStateChangeListener(new cs1(nnVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        hrd.x(this, mutate, i2, bqdVar, PorterDuff.Mode.SRC_IN);
        ege egeVar = new ege() { // from class: jld
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // ege
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || nee.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User b22 = wp7.w1(i3).b2(Long.valueOf(j2));
                    emojiStatus = b22 != null ? b22.emoji_status : null;
                    if (b22 != null && b22.premium) {
                        z2 = true;
                        f = cm3.f(emojiStatus);
                        nn nnVar2 = nnVar;
                        lj6 lj6Var2 = lj6Var;
                        if (f == 0) {
                            nnVar2.j(f, true);
                            nnVar2.m(cm3.A(emojiStatus), true);
                            lj6Var2.i(nnVar2);
                        } else if (z2) {
                            nnVar2.g(mutate, true);
                            nnVar2.m(false, true);
                            lj6Var2.i(nnVar2);
                        } else {
                            lj6Var2.i(null);
                        }
                        nnVar2.k(Integer.valueOf(u0));
                    }
                } else {
                    TLRPC.Chat O02 = wp7.w1(i3).O0(Long.valueOf(-j2));
                    emojiStatus = O02 != null ? O02.emoji_status : null;
                }
                z2 = false;
                f = cm3.f(emojiStatus);
                nn nnVar22 = nnVar;
                lj6 lj6Var22 = lj6Var;
                if (f == 0) {
                }
                nnVar22.k(Integer.valueOf(u0));
            }
        };
        egeVar.a(null);
        lj6Var.i(nnVar);
        q28.f(i).h(lj6Var, 2, egeVar);
        q28.f(i).h(lj6Var, q28.v5, egeVar);
        lj6Var.l(spannableStringBuilder, false);
        return m(lj6Var, str);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.Zh;
        bqd bqdVar = this.a;
        this.e.setColor(fqd.u0(i, bqdVar));
        this.d.setColor(fqd.u0(fqd.Yh, bqdVar));
        try {
            if (this.r != null && this.s != null) {
                int u0 = fqd.u0(fqd.xi, bqdVar);
                for (int i2 = 0; i2 < this.r.size(); i2++) {
                    lj6 lj6Var = (lj6) this.r.get(i2);
                    if (lj6Var != null) {
                        lj6Var.setLinkTextColor(u0);
                        lj6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.s.size(); i3++) {
                    nn nnVar = (nn) this.s.get(i3);
                    if (nnVar != null) {
                        nnVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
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

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
