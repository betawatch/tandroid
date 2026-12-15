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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ctb extends TableLayout implements oxb {
    public final rxb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public ctb(Context context, rxb rxbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, bm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = rxbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final atb b(CharSequence charSequence) {
        hza hzaVar = new hza(getContext());
        int i = vxb.A6;
        rxb rxbVar = this.a;
        xyb.X(hzaVar, i, rxbVar);
        xyb.G(hzaVar, vxb.Rc, rxbVar);
        hzaVar.setTextSize(1, 14.0f);
        hzaVar.setText(oy3.m(charSequence, hzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ov7.i(hzaVar);
        hzaVar.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        atb atbVar = new atb(this, hzaVar, true);
        tableRow.addView(atbVar, layoutParams);
        addView(tableRow);
        return atbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        an anVar = new an(getContext());
        xyb.X(anVar, vxb.A6, this.a);
        anVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        xa7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        anVar.setText(xa7.E5(oy3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, anVar.getPaint().getFontMetricsInt(), false));
        ov7.i(anVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new atb(this, anVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new btb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new zsb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        k61 k61Var = new k61(getContext());
        int i = vxb.A6;
        rxb rxbVar = this.a;
        xyb.X(k61Var, i, rxbVar);
        k61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oy3.m(charSequence, k61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l61.b(str2, runnable, rxbVar, num));
        }
        k61Var.setText(spannableStringBuilder);
        ov7.i(k61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new btb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new zsb(this, k61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, btb[] btbVarArr, k61[] k61VarArr) {
        k61 k61Var = new k61(getContext());
        xyb.X(k61Var, vxb.A6, this.a);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setText(oy3.m(charSequence, k61Var.getPaint().getFontMetricsInt(), false, null, 0));
        ov7.i(k61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        btb btbVar = new btb(this, str);
        if (btbVarArr != null) {
            btbVarArr[0] = btbVar;
        }
        tableRow.addView(btbVar, layoutParams);
        tableRow.addView(new zsb(this, k61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (k61VarArr != null) {
            k61VarArr[0] = k61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, fi6.a0(null, null, 2131742240, fi6.D0().r0().format(new Date(j)), fi6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, tzc tzcVar) {
        Context context = getContext();
        rxb rxbVar = this.a;
        k61 k61Var = new k61(context, rxbVar);
        k61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        k61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = vxb.Rc;
        xyb.X(k61Var, i, rxbVar);
        xyb.G(k61Var, i, rxbVar);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setSingleLine(true);
        k61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new ql(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        k61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            k61Var.P = new l61(str2, tzcVar, rxbVar);
        }
        return m(k61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, hra hraVar, String str2, rzc rzcVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        dd6 dd6Var = new dd6(getContext(), null);
        dd6Var.setTypeface(bm.q1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        dd6Var.setTextSize(1, f);
        int i2 = vxb.d5;
        rxb rxbVar = this.a;
        xyb.X(dd6Var, i2, rxbVar);
        dd6Var.setMaxLines(4);
        dd6Var.setSingleLine(false);
        dd6Var.setText(charSequence);
        dd6Var.setDisablePaddingsOffsetY(true);
        dd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(10.66f), bm.M(9.33f));
        frameLayout.addView(dd6Var, x2f.d(-1, -1.0f, ov7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            l61 l61Var = new l61(str2, rzcVar, rxbVar);
            k61 k61Var = new k61(getContext(), rxbVar);
            k61Var.setTextSize(1, f);
            k61Var.setPadding(0, bm.M(9.33f), 0, bm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(l61Var, 0, spannableString.length(), 33);
            k61Var.setText(spannableString);
            float f2 = (hraVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) dd6Var.getLayoutParams()).rightMargin = bm.M(f2) + l61Var.a();
            frameLayout.addView(k61Var, x2f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new w1b(dd6Var, k61Var, b));
        }
        if (hraVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = vxb.p6;
            xyb.s(imageView, i3, rxbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new yrb(charSequence, hraVar, (byte) 2));
            h9f.a(imageView);
            tv9 c0 = vxb.c0(vxb.p1(0.1f, vxb.u0(i3, rxbVar)), 7, -1);
            tyb K = xyb.K(0.1f, i3);
            imageView.setBackground(c0);
            xyb.j(imageView, c0, null, K, rxbVar);
            frameLayout.addView(imageView, x2f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, hra hraVar) {
        k(str, charSequence, i, hraVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new btb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new zsb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        rxb rxbVar = this.a;
        k61 k61Var = new k61(context, rxbVar);
        k61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        k61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = vxb.xi;
        xyb.X(k61Var, i2, rxbVar);
        xyb.G(k61Var, i2, rxbVar);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setSingleLine(true);
        k61Var.setDisablePaddingsOffsetY(true);
        pd0 pd0Var = new pd0(24.0f, i, k61Var);
        ImageReceiver imageReceiver = pd0Var.b;
        if (j == 2666000) {
            str4 = fi6.M0(2131744509, null);
            lp2 a = a9b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (klc.C(j)) {
            str4 = fi6.M0(2131744485, null);
            lp2 a2 = a9b.a(44, "fragment");
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(j));
                z2 = X1 == null;
                String r = klc.r(X1);
                pd0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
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
            k61Var.P = new l61(str2, runnable2, rxbVar);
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
        int i5 = vxb.Zh;
        rxb rxbVar = this.a;
        paint.setColor(vxb.u0(i5, rxbVar));
        paint2.setColor(vxb.u0(vxb.Yh, rxbVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof btb) {
                        btb btbVar = (btb) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (btbVar.b != z3 || btbVar.c != z2) {
                            btbVar.b = z3;
                            btbVar.c = z2;
                            btbVar.invalidate();
                        }
                    } else if (childAt instanceof zsb) {
                        zsb zsbVar = (zsb) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (zsbVar.b != z4 || zsbVar.c != z5) {
                            zsbVar.b = z4;
                            zsbVar.c = z5;
                            zsbVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (zsbVar.d != z6 || zsbVar.e != z2) {
                            zsbVar.d = z6;
                            zsbVar.e = z2;
                            zsbVar.invalidate();
                        }
                    } else if (childAt instanceof atb) {
                        atb atbVar = (atb) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (atbVar.c != z7 || atbVar.d != z2) {
                            atbVar.c = z7;
                            atbVar.d = z2;
                            atbVar.invalidate();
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
        rxb rxbVar = this.a;
        final bd6 bd6Var = new bd6(context, rxbVar);
        bd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        int i2 = vxb.xi;
        xyb.W(bd6Var, i2, rxbVar);
        bd6Var.setLinkTextColor(vxb.u0(i2, rxbVar));
        bd6Var.setTextSize(14);
        pd0 pd0Var = new pd0(24.0f, i, bd6Var);
        ImageReceiver imageReceiver = pd0Var.b;
        if (j == 2666000) {
            str2 = fi6.M0(2131744509, null);
            lp2 a = a9b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (klc.C(j)) {
                str2 = fi6.M0(2131744485, null);
                lp2 a2 = a9b.a(44, "fragment");
                int M3 = bm.M(16.0f);
                int M4 = bm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(j));
                String r = klc.r(X1);
                pd0Var.e(X1);
                str2 = r;
            } else {
                TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
                String str3 = M0 == null ? "" : M0.title;
                pd0Var.b(M0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
        if (z) {
            bd6Var.setClickable(true);
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = vxb.u0(i2, rxbVar);
        final om omVar = new om(bm.M(20.0f), bd6Var);
        omVar.k(Integer.valueOf(u0));
        omVar.J = bm.M(12.0f);
        omVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(bd6Var);
        this.r.add(omVar);
        bd6Var.addOnAttachStateChangeListener(new nq1(omVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        xyb.x(this, mutate, i2, rxbVar, PorterDuff.Mode.SRC_IN);
        qmc qmcVar = new qmc() { // from class: ysb
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // qmc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || klc.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User X12 = ij7.s1(i3).X1(Long.valueOf(j2));
                    emojiStatus = X12 != null ? X12.emoji_status : null;
                    if (X12 != null && X12.premium) {
                        z2 = true;
                        f = ri3.f(emojiStatus);
                        om omVar2 = omVar;
                        bd6 bd6Var2 = bd6Var;
                        if (f == 0) {
                            omVar2.j(f, true);
                            omVar2.m(ri3.A(emojiStatus), true);
                            bd6Var2.i(omVar2);
                        } else if (z2) {
                            omVar2.g(mutate, true);
                            omVar2.m(false, true);
                            bd6Var2.i(omVar2);
                        } else {
                            bd6Var2.i(null);
                        }
                        omVar2.k(Integer.valueOf(u0));
                    }
                } else {
                    TLRPC.Chat M02 = ij7.s1(i3).M0(Long.valueOf(-j2));
                    emojiStatus = M02 != null ? M02.emoji_status : null;
                }
                z2 = false;
                f = ri3.f(emojiStatus);
                om omVar22 = omVar;
                bd6 bd6Var22 = bd6Var;
                if (f == 0) {
                }
                omVar22.k(Integer.valueOf(u0));
            }
        };
        qmcVar.a(null);
        bd6Var.i(omVar);
        ov7.f(i).h(bd6Var, 2, qmcVar);
        ov7.f(i).h(bd6Var, ov7.r5, qmcVar);
        bd6Var.l(spannableStringBuilder, false);
        return m(bd6Var, str);
    }

    @Override // oxb
    public final void updateColors() {
        int i = vxb.Zh;
        rxb rxbVar = this.a;
        this.e.setColor(vxb.u0(i, rxbVar));
        this.d.setColor(vxb.u0(vxb.Yh, rxbVar));
        try {
            if (this.n != null && this.r != null) {
                int u0 = vxb.u0(vxb.xi, rxbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    bd6 bd6Var = (bd6) this.n.get(i2);
                    if (bd6Var != null) {
                        bd6Var.setLinkTextColor(u0);
                        bd6Var.invalidate();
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
            zf4.g(e, true);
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

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
