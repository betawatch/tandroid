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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kob extends TableLayout implements vsb {
    public final ysb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public kob(Context context, ysb ysbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, gl.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = ysbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final iob b(CharSequence charSequence) {
        rua ruaVar = new rua(getContext());
        int i = ctb.G6;
        ysb ysbVar = this.a;
        aub.X(ruaVar, i, ysbVar);
        aub.G(ruaVar, ctb.Xc, ysbVar);
        ruaVar.setTextSize(1, 14.0f);
        ruaVar.setText(zw3.m(charSequence, ruaVar.getPaint().getFontMetricsInt(), false, null, 0));
        nr7.i(ruaVar);
        ruaVar.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        iob iobVar = new iob(this, ruaVar, true);
        tableRow.addView(iobVar, layoutParams);
        addView(tableRow);
        return iobVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        fm fmVar = new fm(getContext());
        aub.X(fmVar, ctb.G6, this.a);
        fmVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        a87.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        fmVar.setText(a87.A5(zw3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, fmVar.getPaint().getFontMetricsInt(), false));
        nr7.i(fmVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new iob(this, fmVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new job(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new hob(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        k51 k51Var = new k51(getContext());
        int i = ctb.G6;
        ysb ysbVar = this.a;
        aub.X(k51Var, i, ysbVar);
        k51Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(zw3.m(charSequence, k51Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l51.b(str2, runnable, ysbVar, num));
        }
        k51Var.setText(spannableStringBuilder);
        nr7.i(k51Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new job(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new hob(this, k51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, job[] jobVarArr, k51[] k51VarArr) {
        k51 k51Var = new k51(getContext());
        aub.X(k51Var, ctb.G6, this.a);
        k51Var.setTextSize(1, 14.0f);
        k51Var.setText(zw3.m(charSequence, k51Var.getPaint().getFontMetricsInt(), false, null, 0));
        nr7.i(k51Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        job jobVar = new job(this, str);
        if (jobVarArr != null) {
            jobVarArr[0] = jobVar;
        }
        tableRow.addView(jobVar, layoutParams);
        tableRow.addView(new hob(this, k51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (k51VarArr != null) {
            k51VarArr[0] = k51Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, ve6.a0(null, null, 2131742333, ve6.D0().r0().format(new Date(j)), ve6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, wuc wucVar) {
        Context context = getContext();
        ysb ysbVar = this.a;
        k51 k51Var = new k51(context, ysbVar);
        k51Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        k51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = ctb.Xc;
        aub.X(k51Var, i, ysbVar);
        aub.G(k51Var, i, ysbVar);
        k51Var.setTextSize(1, 14.0f);
        k51Var.setSingleLine(true);
        k51Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new vk(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        k51Var.setText(spannableStringBuilder);
        if (str2 != null) {
            k51Var.P = new l51(str2, wucVar, ysbVar);
        }
        return m(k51Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, y1b y1bVar, String str2, vuc vucVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        final t96 t96Var = new t96(getContext(), null);
        t96Var.setTypeface(gl.o1("fonts/rmono.ttf"));
        float f = i;
        byte b = 1;
        t96Var.setTextSize(1, f);
        int i2 = ctb.j5;
        ysb ysbVar = this.a;
        aub.X(t96Var, i2, ysbVar);
        t96Var.setMaxLines(4);
        t96Var.setSingleLine(false);
        t96Var.setText(charSequence);
        t96Var.setDisablePaddingsOffsetY(true);
        t96Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(10.66f), gl.M(9.33f));
        frameLayout.addView(t96Var, uxe.d(-1, -1.0f, nr7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            l51 l51Var = new l51(str2, vucVar, ysbVar);
            final k51 k51Var = new k51(getContext(), ysbVar);
            k51Var.setTextSize(1, f);
            k51Var.setPadding(0, gl.M(9.33f), 0, gl.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(l51Var, 0, spannableString.length(), 33);
            k51Var.setText(spannableString);
            float f2 = (y1bVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) t96Var.getLayoutParams()).rightMargin = gl.M(f2) + l51Var.a();
            frameLayout.addView(k51Var, uxe.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: fob
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    t96 t96Var2 = t96.this;
                    if (t96Var2.getLayout() == null || t96Var2.getLayout().getLineCount() <= 0) {
                        return;
                    }
                    float lineRight = t96Var2.getLayout().getLineRight(0) + t96Var2.getPaddingLeft() + t96Var2.getLeft() + gl.M(6.0f);
                    k51Var.setTranslationX(Math.min(0.0f, lineRight - r0.getLeft()));
                }
            });
        }
        if (y1bVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = ctb.v6;
            aub.s(imageView, i3, ysbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new gnb(charSequence, y1bVar, b));
            f4f.a(imageView);
            rf0 f0 = ctb.f0(ctb.p1(0.1f, ctb.v0(i3, ysbVar)), 7, -1);
            wtb K = aub.K(0.1f, i3);
            imageView.setBackground(f0);
            aub.j(imageView, f0, null, K, ysbVar);
            frameLayout.addView(imageView, uxe.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, y1b y1bVar) {
        k(str, charSequence, i, y1bVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new job(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new hob(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        ysb ysbVar = this.a;
        k51 k51Var = new k51(context, ysbVar);
        k51Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        k51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = ctb.Fi;
        aub.X(k51Var, i2, ysbVar);
        aub.G(k51Var, i2, ysbVar);
        k51Var.setTextSize(1, 14.0f);
        k51Var.setSingleLine(true);
        k51Var.setDisablePaddingsOffsetY(true);
        qc0 qc0Var = new qc0(24.0f, i, k51Var);
        ImageReceiver imageReceiver = qc0Var.b;
        if (j == 2666000) {
            str4 = ve6.M0(2131744598, null);
            co2 a = g4b.a(44, "anonymous");
            int M = gl.M(16.0f);
            int M2 = gl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (ogc.C(j)) {
            str4 = ve6.M0(2131744574, null);
            co2 a2 = g4b.a(44, "fragment");
            int M3 = gl.M(16.0f);
            int M4 = gl.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
                z2 = X1 == null;
                String r = ogc.r(X1);
                qc0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                qc0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(qc0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new vk(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            k51Var.P = new l51(str2, runnable2, ysbVar);
        }
        k51Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(k51Var, str);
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
        int i5 = ctb.hi;
        ysb ysbVar = this.a;
        paint.setColor(ctb.v0(i5, ysbVar));
        paint2.setColor(ctb.v0(ctb.gi, ysbVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof job) {
                        job jobVar = (job) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (jobVar.b != z3 || jobVar.c != z2) {
                            jobVar.b = z3;
                            jobVar.c = z2;
                            jobVar.invalidate();
                        }
                    } else if (childAt instanceof hob) {
                        hob hobVar = (hob) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (hobVar.b != z4 || hobVar.c != z5) {
                            hobVar.b = z4;
                            hobVar.c = z5;
                            hobVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (hobVar.d != z6 || hobVar.e != z2) {
                            hobVar.d = z6;
                            hobVar.e = z2;
                            hobVar.invalidate();
                        }
                    } else if (childAt instanceof iob) {
                        iob iobVar = (iob) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (iobVar.c != z7 || iobVar.d != z2) {
                            iobVar.c = z7;
                            iobVar.d = z2;
                            iobVar.invalidate();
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
        ysb ysbVar = this.a;
        final r96 r96Var = new r96(context, ysbVar);
        r96Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        int i2 = ctb.Fi;
        aub.W(r96Var, i2, ysbVar);
        r96Var.setLinkTextColor(ctb.v0(i2, ysbVar));
        r96Var.setTextSize(14);
        qc0 qc0Var = new qc0(24.0f, i, r96Var);
        ImageReceiver imageReceiver = qc0Var.b;
        if (j == 2666000) {
            str2 = ve6.M0(2131744598, null);
            co2 a = g4b.a(44, "anonymous");
            int M = gl.M(16.0f);
            int M2 = gl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (ogc.C(j)) {
                str2 = ve6.M0(2131744574, null);
                co2 a2 = g4b.a(44, "fragment");
                int M3 = gl.M(16.0f);
                int M4 = gl.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
                String r = ogc.r(X1);
                qc0Var.e(X1);
                str2 = r;
            } else {
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
                String str3 = M0 == null ? "" : M0.title;
                qc0Var.b(M0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(qc0Var, 0, 1, 33);
        if (z) {
            r96Var.setClickable(true);
            spannableStringBuilder.setSpan(new vk(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int v0 = ctb.v0(i2, ysbVar);
        final tl tlVar = new tl(gl.M(20.0f), r96Var);
        tlVar.k(Integer.valueOf(v0));
        tlVar.J = gl.M(12.0f);
        tlVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(r96Var);
        this.r.add(tlVar);
        r96Var.addOnAttachStateChangeListener(new tp1(tlVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        aub.x(this, mutate, i2, ysbVar, PorterDuff.Mode.SRC_IN);
        shc shcVar = new shc() { // from class: gob
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // shc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || ogc.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User X12 = fg7.s1(i3).X1(Long.valueOf(j2));
                    emojiStatus = X12 != null ? X12.emoji_status : null;
                    if (X12 != null && X12.premium) {
                        z2 = true;
                        f = bh3.f(emojiStatus);
                        tl tlVar2 = tlVar;
                        r96 r96Var2 = r96Var;
                        if (f == 0) {
                            tlVar2.j(f, true);
                            tlVar2.m(bh3.A(emojiStatus), true);
                            r96Var2.i(tlVar2);
                        } else if (z2) {
                            tlVar2.g(mutate, true);
                            tlVar2.m(false, true);
                            r96Var2.i(tlVar2);
                        } else {
                            r96Var2.i(null);
                        }
                        tlVar2.k(Integer.valueOf(v0));
                    }
                } else {
                    TLRPC.Chat M02 = fg7.s1(i3).M0(Long.valueOf(-j2));
                    emojiStatus = M02 != null ? M02.emoji_status : null;
                }
                z2 = false;
                f = bh3.f(emojiStatus);
                tl tlVar22 = tlVar;
                r96 r96Var22 = r96Var;
                if (f == 0) {
                }
                tlVar22.k(Integer.valueOf(v0));
            }
        };
        shcVar.a(null);
        r96Var.i(tlVar);
        nr7.f(i).h(r96Var, 2, shcVar);
        nr7.f(i).h(r96Var, nr7.p5, shcVar);
        r96Var.l(spannableStringBuilder, false);
        return m(r96Var, str);
    }

    @Override // vsb
    public final void updateColors() {
        int i = ctb.hi;
        ysb ysbVar = this.a;
        this.e.setColor(ctb.v0(i, ysbVar));
        this.d.setColor(ctb.v0(ctb.gi, ysbVar));
        try {
            if (this.n != null && this.r != null) {
                int v0 = ctb.v0(ctb.Fi, ysbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    r96 r96Var = (r96) this.n.get(i2);
                    if (r96Var != null) {
                        r96Var.setLinkTextColor(v0);
                        r96Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    tl tlVar = (tl) this.r.get(i3);
                    if (tlVar != null) {
                        tlVar.k(Integer.valueOf(v0));
                    }
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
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

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
