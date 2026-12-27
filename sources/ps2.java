// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ps2 extends FrameLayout implements ypd {
    public static final /* synthetic */ int L = 0;
    public int H;
    public ms2 I;
    public long J;
    public long K;
    public final bqd a;
    public final int b;
    public final vg0 c;
    public final TextView d;
    public final vg0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final y71 r;
    public final gr2 s;
    public final eb5 w;
    public final eo0 x;
    public boolean y;

    public ps2(int i, bqd bqdVar, Context context) {
        super(context);
        go0 go0Var;
        this.H = hrd.b;
        this.a = bqdVar;
        this.b = i;
        final byte b = 1;
        if (Build.VERSION.SDK_INT >= 31) {
            eb5 eb5Var = new eb5(null);
            this.w = eb5Var;
            eb5Var.n(an.M(7.0f), k00.g());
            eb5Var.n = true;
            go0Var = new go0(eb5Var, eb5Var, eb5Var);
        } else {
            this.w = null;
            ab5 ab5Var = new ab5();
            ab5Var.a(-16777216);
            go0Var = new go0(ab5Var, ab5Var, ab5Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        final byte b2 = 2;
        vg0Var.setRoundRadius(an.M(52.0f) / 2);
        addView(vg0Var, hyg.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        gr2 gr2Var = new gr2(R.drawable.mini_user_channels_10, 0);
        this.s = gr2Var;
        gr2Var.r = an.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(an.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(an.M(1.0f), 0, an.M(5.0f), 0);
        frameLayout.addView(textView, hyg.e(-2, -1, 81));
        addView(frameLayout, hyg.n(14.33f, 52, 48, 11, 48, 0, 0));
        eo0 c = go0Var.c(textView, null, false);
        jo0 jo0Var = new jo0(bqdVar);
        jo0Var.e = new yz((byte) 24);
        jo0Var.f(1627389951, 1358954495);
        jo0Var.e(603979776, 603979776);
        jo0Var.d(0, 0);
        jo0Var.n = 0.0f;
        jo0Var.r = 0.0f;
        float O = an.O(0.43f);
        float O2 = an.O(0.43f);
        jo0Var.f = O;
        jo0Var.h = O2;
        c.q(jo0Var);
        c.s(an.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(an.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, hyg.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        vg0 vg0Var2 = new vg0(context);
        this.e = vg0Var2;
        vg0Var2.setRoundRadius(an.M(8.0f));
        vg0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ls2
            public final /* synthetic */ ps2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                ps2 ps2Var = this.b;
                switch (b4) {
                    case 0:
                        ms2 ms2Var = ps2Var.I;
                        if (ms2Var != null) {
                            long j = ps2Var.K;
                            ot2 ot2Var = ((pt2) ms2Var).h;
                            if (ot2Var != null) {
                                ot2Var.B(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ms2 ms2Var2 = ps2Var.I;
                        if (ms2Var2 != null) {
                            long j2 = ps2Var.K;
                            ot2 ot2Var2 = ((pt2) ms2Var2).h;
                            if (ot2Var2 != null) {
                                ot2Var2.B(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        ms2 ms2Var3 = ps2Var.I;
                        if (ms2Var3 != null) {
                            ((pt2) ms2Var3).g(ps2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        ms2 ms2Var4 = ps2Var.I;
                        if (ms2Var4 != null) {
                            ((pt2) ms2Var4).g(ps2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        addView(vg0Var2, hyg.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: ls2
            public final /* synthetic */ ps2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                ps2 ps2Var = this.b;
                switch (b4) {
                    case 0:
                        ms2 ms2Var = ps2Var.I;
                        if (ms2Var != null) {
                            long j = ps2Var.K;
                            ot2 ot2Var = ((pt2) ms2Var).h;
                            if (ot2Var != null) {
                                ot2Var.B(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ms2 ms2Var2 = ps2Var.I;
                        if (ms2Var2 != null) {
                            long j2 = ps2Var.K;
                            ot2 ot2Var2 = ((pt2) ms2Var2).h;
                            if (ot2Var2 != null) {
                                ot2Var2.B(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        ms2 ms2Var3 = ps2Var.I;
                        if (ms2Var3 != null) {
                            ((pt2) ms2Var3).g(ps2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        ms2 ms2Var4 = ps2Var.I;
                        if (ms2Var4 != null) {
                            ((pt2) ms2Var4).g(ps2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        TextView l = dd9.l(linearLayout, textView3, hyg.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = l;
        l.setTextSize(1, 13.0f);
        int M = an.M(12.0f);
        int i2 = fqd.x6;
        ShapeDrawable Z = fqd.Z(M, fqd.q1(0.14f, fqd.u0(i2, bqdVar)));
        drd K = hrd.K(0.14f, i2);
        l.setBackground(Z);
        hrd.j(l, Z, K, null, bqdVar);
        l.setPadding(an.M(4.0f), an.M(1.0f), an.M(8.0f), an.M(1.66f));
        l.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new gr2(R.drawable.mini_ephemeral_hidden_14, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) oo6.M0(2131751822, null));
        l.setText(spannableStringBuilder);
        l.setVisibility(8);
        linearLayout.addView(l, hyg.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        y71 y71Var = new y71(bqdVar, context, true);
        this.r = y71Var;
        y71Var.setUseWrapContent(true);
        y71Var.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        y71Var.f();
        y71Var.e();
        int i3 = fqd.t6;
        y71Var.setColor(fqd.q1(0.14f, fqd.u0(i3, bqdVar)));
        y71Var.setTextColor(fqd.v0(null, fqd.A6, false));
        if (y71Var.getBackground() != null) {
            Drawable background = y71Var.getBackground();
            drd K2 = hrd.K(0.14f, i3);
            y71Var.setBackground(background);
            hrd.j(y71Var, background, K2, null, bqdVar);
        }
        y71Var.i(oo6.M0(2131751527, null), false, true);
        y71Var.setOnClickListener(new View.OnClickListener(this) { // from class: ls2
            public final /* synthetic */ ps2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                ps2 ps2Var = this.b;
                switch (b4) {
                    case 0:
                        ms2 ms2Var = ps2Var.I;
                        if (ms2Var != null) {
                            long j = ps2Var.K;
                            ot2 ot2Var = ((pt2) ms2Var).h;
                            if (ot2Var != null) {
                                ot2Var.B(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ms2 ms2Var2 = ps2Var.I;
                        if (ms2Var2 != null) {
                            long j2 = ps2Var.K;
                            ot2 ot2Var2 = ((pt2) ms2Var2).h;
                            if (ot2Var2 != null) {
                                ot2Var2.B(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        ms2 ms2Var3 = ps2Var.I;
                        if (ms2Var3 != null) {
                            ((pt2) ms2Var3).g(ps2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        ms2 ms2Var4 = ps2Var.I;
                        if (ms2Var4 != null) {
                            ((pt2) ms2Var4).g(ps2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout2.addView(y71Var, hyg.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        y71 y71Var2 = new y71(bqdVar, context, true);
        y71Var2.setUseWrapContent(true);
        y71Var2.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        y71Var2.f();
        y71Var2.i(oo6.M0(2131754479, null), false, true);
        final byte b4 = 3;
        y71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ls2
            public final /* synthetic */ ps2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                ps2 ps2Var = this.b;
                switch (b42) {
                    case 0:
                        ms2 ms2Var = ps2Var.I;
                        if (ms2Var != null) {
                            long j = ps2Var.K;
                            ot2 ot2Var = ((pt2) ms2Var).h;
                            if (ot2Var != null) {
                                ot2Var.B(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ms2 ms2Var2 = ps2Var.I;
                        if (ms2Var2 != null) {
                            long j2 = ps2Var.K;
                            ot2 ot2Var2 = ((pt2) ms2Var2).h;
                            if (ot2Var2 != null) {
                                ot2Var2.B(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        ms2 ms2Var3 = ps2Var.I;
                        if (ms2Var3 != null) {
                            ((pt2) ms2Var3).g(ps2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        ms2 ms2Var4 = ps2Var.I;
                        if (ms2Var4 != null) {
                            ((pt2) ms2Var4).g(ps2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout2.addView(y71Var2, hyg.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, hyg.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, hyg.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.H;
        int i2 = hrd.b;
        if (i != i2) {
            this.H = i2;
            try {
                y71 y71Var = this.r;
                if (y71Var != null) {
                    y71Var.setTextColor(fqd.v0(null, fqd.A6, false));
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(an.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, fqd.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eb5 eb5Var;
        vg0 vg0Var;
        if (Build.VERSION.SDK_INT >= 31 && (eb5Var = this.w) != null && view == (vg0Var = this.c)) {
            int M = an.M(9.0f);
            int left = vg0Var.getLeft() - M;
            int top = vg0Var.getTop() - M;
            int M2 = an.M(52.0f) + (M << 1);
            RecordingCanvas j2 = eb5Var.j(M2, M2);
            j2.translate(-left, -top);
            j2.drawColor(fqd.u0(fqd.X5, this.a));
            j2.save();
            float f = M2 / 2.0f;
            j2.scale(1.125f, 1.125f, f, f);
            super.drawChild(j2, view, j);
            j2.restore();
            j2.drawColor(TLObject.FLAG_29);
            eb5Var.k();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.x.i(an.M(9.0f) + this.d.getLeft(), an.M(48.0f));
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        this.f.setTextColor(fqd.u0(i, bqdVar));
        int i2 = fqd.t6;
        this.h.setTextColor(fqd.u0(i2, bqdVar));
        this.n.setTextColor(fqd.u0(i2, bqdVar));
    }
}
