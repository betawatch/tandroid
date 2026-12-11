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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qrb extends TableLayout implements bwb {
    public final ewb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public qrb(Context context, ewb ewbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, am.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = ewbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final orb b(CharSequence charSequence) {
        xxa xxaVar = new xxa(getContext());
        int i = jwb.G6;
        ewb ewbVar = this.a;
        hxb.X(xxaVar, i, ewbVar);
        hxb.G(xxaVar, jwb.Xc, ewbVar);
        xxaVar.setTextSize(1, 14.0f);
        xxaVar.setText(ay3.m(charSequence, xxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ru7.i(xxaVar);
        xxaVar.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        orb orbVar = new orb(this, xxaVar, true);
        tableRow.addView(orbVar, layoutParams);
        addView(tableRow);
        return orbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        zm zmVar = new zm(getContext());
        hxb.X(zmVar, jwb.G6, this.a);
        zmVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        ca7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        zmVar.setText(ca7.D5(ay3.m(spannableStringBuilder, zmVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, zmVar.getPaint().getFontMetricsInt(), false));
        ru7.i(zmVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new orb(this, zmVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new prb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new nrb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        h61 h61Var = new h61(getContext());
        int i = jwb.G6;
        ewb ewbVar = this.a;
        hxb.X(h61Var, i, ewbVar);
        h61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ay3.m(charSequence, h61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) i61.b(str2, runnable, ewbVar, num));
        }
        h61Var.setText(spannableStringBuilder);
        ru7.i(h61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new prb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new nrb(this, h61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, prb[] prbVarArr, h61[] h61VarArr) {
        h61 h61Var = new h61(getContext());
        hxb.X(h61Var, jwb.G6, this.a);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setText(ay3.m(charSequence, h61Var.getPaint().getFontMetricsInt(), false, null, 0));
        ru7.i(h61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        prb prbVar = new prb(this, str);
        if (prbVarArr != null) {
            prbVarArr[0] = prbVar;
        }
        tableRow.addView(prbVar, layoutParams);
        tableRow.addView(new nrb(this, h61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (h61VarArr != null) {
            h61VarArr[0] = h61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, jh6.a0(null, null, 2131742260, jh6.D0().r0().format(new Date(j)), jh6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, ayc aycVar) {
        Context context = getContext();
        ewb ewbVar = this.a;
        h61 h61Var = new h61(context, ewbVar);
        h61Var.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
        h61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = jwb.Xc;
        hxb.X(h61Var, i, ewbVar);
        hxb.G(h61Var, i, ewbVar);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setSingleLine(true);
        h61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new pl(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        h61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            h61Var.P = new i61(str2, aycVar, ewbVar);
        }
        return m(h61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, zpa zpaVar, String str2, zxc zxcVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        hc6 hc6Var = new hc6(getContext(), null);
        hc6Var.setTypeface(am.q1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        hc6Var.setTextSize(1, f);
        int i2 = jwb.j5;
        ewb ewbVar = this.a;
        hxb.X(hc6Var, i2, ewbVar);
        hc6Var.setMaxLines(4);
        hc6Var.setSingleLine(false);
        hc6Var.setText(charSequence);
        hc6Var.setDisablePaddingsOffsetY(true);
        hc6Var.setPadding(am.M(12.66f), am.M(9.33f), am.M(10.66f), am.M(9.33f));
        frameLayout.addView(hc6Var, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            i61 i61Var = new i61(str2, zxcVar, ewbVar);
            h61 h61Var = new h61(getContext(), ewbVar);
            h61Var.setTextSize(1, f);
            h61Var.setPadding(0, am.M(9.33f), 0, am.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(i61Var, 0, spannableString.length(), 33);
            h61Var.setText(spannableString);
            float f2 = (zpaVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) hc6Var.getLayoutParams()).rightMargin = am.M(f2) + i61Var.a();
            frameLayout.addView(h61Var, b1f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new n0b(hc6Var, h61Var, b));
        }
        if (zpaVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = jwb.v6;
            hxb.s(imageView, i3, ewbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new tib(charSequence, zpaVar, (byte) 3));
            n7f.a(imageView);
            pg0 f0 = jwb.f0(jwb.r1(0.1f, jwb.w0(i3, ewbVar)), 7, -1);
            dxb K = hxb.K(0.1f, i3);
            imageView.setBackground(f0);
            hxb.j(imageView, f0, null, K, ewbVar);
            frameLayout.addView(imageView, b1f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, zpa zpaVar) {
        k(str, charSequence, i, zpaVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new prb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new nrb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        ewb ewbVar = this.a;
        h61 h61Var = new h61(context, ewbVar);
        h61Var.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
        h61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = jwb.Di;
        hxb.X(h61Var, i2, ewbVar);
        hxb.G(h61Var, i2, ewbVar);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setSingleLine(true);
        h61Var.setDisablePaddingsOffsetY(true);
        od0 od0Var = new od0(24.0f, i, h61Var);
        ImageReceiver imageReceiver = od0Var.b;
        if (j == 2666000) {
            str4 = jh6.M0(2131744525, null);
            zo2 a = n7b.a(44, "anonymous");
            int M = am.M(16.0f);
            int M2 = am.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (rjc.C(j)) {
            str4 = jh6.M0(2131744501, null);
            zo2 a2 = n7b.a(44, "fragment");
            int M3 = am.M(16.0f);
            int M4 = am.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
                z2 = X1 == null;
                String r = rjc.r(X1);
                od0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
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
            spannableStringBuilder.setSpan(new pl(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            h61Var.P = new i61(str2, runnable2, ewbVar);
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
        int i5 = jwb.fi;
        ewb ewbVar = this.a;
        paint.setColor(jwb.w0(i5, ewbVar));
        paint2.setColor(jwb.w0(jwb.ei, ewbVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof prb) {
                        prb prbVar = (prb) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (prbVar.b != z3 || prbVar.c != z2) {
                            prbVar.b = z3;
                            prbVar.c = z2;
                            prbVar.invalidate();
                        }
                    } else if (childAt instanceof nrb) {
                        nrb nrbVar = (nrb) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (nrbVar.b != z4 || nrbVar.c != z5) {
                            nrbVar.b = z4;
                            nrbVar.c = z5;
                            nrbVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (nrbVar.d != z6 || nrbVar.e != z2) {
                            nrbVar.d = z6;
                            nrbVar.e = z2;
                            nrbVar.invalidate();
                        }
                    } else if (childAt instanceof orb) {
                        orb orbVar = (orb) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (orbVar.c != z7 || orbVar.d != z2) {
                            orbVar.c = z7;
                            orbVar.d = z2;
                            orbVar.invalidate();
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
        ewb ewbVar = this.a;
        final fc6 fc6Var = new fc6(context, ewbVar);
        fc6Var.setPadding(am.M(12.66f), am.M(9.33f), am.M(12.66f), am.M(9.33f));
        int i2 = jwb.Di;
        hxb.W(fc6Var, i2, ewbVar);
        fc6Var.setLinkTextColor(jwb.w0(i2, ewbVar));
        fc6Var.setTextSize(14);
        od0 od0Var = new od0(24.0f, i, fc6Var);
        ImageReceiver imageReceiver = od0Var.b;
        if (j == 2666000) {
            str2 = jh6.M0(2131744525, null);
            zo2 a = n7b.a(44, "anonymous");
            int M = am.M(16.0f);
            int M2 = am.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (rjc.C(j)) {
                str2 = jh6.M0(2131744501, null);
                zo2 a2 = n7b.a(44, "fragment");
                int M3 = am.M(16.0f);
                int M4 = am.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
                String r = rjc.r(X1);
                od0Var.e(X1);
                str2 = r;
            } else {
                TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
                String str3 = M0 == null ? "" : M0.title;
                od0Var.b(M0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
        if (z) {
            fc6Var.setClickable(true);
            spannableStringBuilder.setSpan(new pl(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int w0 = jwb.w0(i2, ewbVar);
        final nm nmVar = new nm(am.M(20.0f), fc6Var);
        nmVar.k(Integer.valueOf(w0));
        nmVar.J = am.M(12.0f);
        nmVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(fc6Var);
        this.r.add(nmVar);
        fc6Var.addOnAttachStateChangeListener(new pq1(nmVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        hxb.x(this, mutate, i2, ewbVar, PorterDuff.Mode.SRC_IN);
        xkc xkcVar = new xkc() { // from class: mrb
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // xkc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || rjc.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User X12 = li7.s1(i3).X1(Long.valueOf(j2));
                    emojiStatus = X12 != null ? X12.emoji_status : null;
                    if (X12 != null && X12.premium) {
                        z2 = true;
                        f = fi3.f(emojiStatus);
                        nm nmVar2 = nmVar;
                        fc6 fc6Var2 = fc6Var;
                        if (f == 0) {
                            nmVar2.j(f, true);
                            nmVar2.m(fi3.A(emojiStatus), true);
                            fc6Var2.i(nmVar2);
                        } else if (z2) {
                            nmVar2.g(mutate, true);
                            nmVar2.m(false, true);
                            fc6Var2.i(nmVar2);
                        } else {
                            fc6Var2.i(null);
                        }
                        nmVar2.k(Integer.valueOf(w0));
                    }
                } else {
                    TLRPC.Chat M02 = li7.s1(i3).M0(Long.valueOf(-j2));
                    emojiStatus = M02 != null ? M02.emoji_status : null;
                }
                z2 = false;
                f = fi3.f(emojiStatus);
                nm nmVar22 = nmVar;
                fc6 fc6Var22 = fc6Var;
                if (f == 0) {
                }
                nmVar22.k(Integer.valueOf(w0));
            }
        };
        xkcVar.a(null);
        fc6Var.i(nmVar);
        ru7.f(i).h(fc6Var, 2, xkcVar);
        ru7.f(i).h(fc6Var, ru7.r5, xkcVar);
        fc6Var.l(spannableStringBuilder, false);
        return m(fc6Var, str);
    }

    @Override // bwb
    public final void updateColors() {
        int i = jwb.fi;
        ewb ewbVar = this.a;
        this.e.setColor(jwb.w0(i, ewbVar));
        this.d.setColor(jwb.w0(jwb.ei, ewbVar));
        try {
            if (this.n != null && this.r != null) {
                int w0 = jwb.w0(jwb.Di, ewbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    fc6 fc6Var = (fc6) this.n.get(i2);
                    if (fc6Var != null) {
                        fc6Var.setLinkTextColor(w0);
                        fc6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    nm nmVar = (nm) this.r.get(i3);
                    if (nmVar != null) {
                        nmVar.k(Integer.valueOf(w0));
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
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

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
