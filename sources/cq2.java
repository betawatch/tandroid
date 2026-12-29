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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class cq2 extends FrameLayout implements rle {
    public static final /* synthetic */ int L = 0;
    public int H;
    public zp2 I;
    public long J;
    public long K;
    public final ule a;
    public final int b;
    public final cg0 c;
    public final TextView d;
    public final cg0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final w61 r;
    public final to2 s;
    public final e75 w;
    public final in0 x;
    public boolean y;

    public cq2(int i, ule uleVar, Context context) {
        super(context);
        kn0 kn0Var;
        this.H = ane.b;
        this.a = uleVar;
        this.b = i;
        final byte b = 1;
        if (Build.VERSION.SDK_INT >= 31) {
            e75 e75Var = new e75(null);
            this.w = e75Var;
            e75Var.m(nm.M(7.0f), vz.g());
            e75Var.n = true;
            kn0Var = new kn0(e75Var, e75Var, e75Var);
        } else {
            this.w = null;
            a75 a75Var = new a75();
            a75Var.a(-16777216);
            kn0Var = new kn0(a75Var, a75Var, a75Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        final byte b2 = 2;
        cg0Var.setRoundRadius(nm.M(52.0f) / 2);
        addView(cg0Var, euh.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        to2 to2Var = new to2(R.drawable.mini_user_channels_10, 0);
        this.s = to2Var;
        to2Var.r = nm.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(nm.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(nm.M(1.0f), 0, nm.M(5.0f), 0);
        frameLayout.addView(textView, euh.e(-2, -1, 81));
        addView(frameLayout, euh.n(14.33f, 52, 48, 11, 48, 0, 0));
        in0 c = kn0Var.c(textView, null, false);
        nn0 nn0Var = new nn0(uleVar);
        nn0Var.e = new jz((byte) 24);
        nn0Var.f(1627389951, 1358954495);
        nn0Var.e(603979776, 603979776);
        nn0Var.d(0, 0);
        nn0Var.n = 0.0f;
        nn0Var.r = 0.0f;
        float O = nm.O(0.43f);
        float O2 = nm.O(0.43f);
        nn0Var.f = O;
        nn0Var.h = O2;
        c.q(nn0Var);
        c.s(nm.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(nm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, euh.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        cg0 cg0Var2 = new cg0(context);
        this.e = cg0Var2;
        cg0Var2.setRoundRadius(nm.M(8.0f));
        cg0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: yp2
            public final /* synthetic */ cq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                cq2 cq2Var = this.b;
                switch (b4) {
                    case 0:
                        zp2 zp2Var = cq2Var.I;
                        if (zp2Var != null) {
                            long j = cq2Var.K;
                            br2 br2Var = ((cr2) zp2Var).h;
                            if (br2Var != null) {
                                br2Var.A(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        zp2 zp2Var2 = cq2Var.I;
                        if (zp2Var2 != null) {
                            long j2 = cq2Var.K;
                            br2 br2Var2 = ((cr2) zp2Var2).h;
                            if (br2Var2 != null) {
                                br2Var2.A(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        zp2 zp2Var3 = cq2Var.I;
                        if (zp2Var3 != null) {
                            ((cr2) zp2Var3).g(cq2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        zp2 zp2Var4 = cq2Var.I;
                        if (zp2Var4 != null) {
                            ((cr2) zp2Var4).g(cq2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        addView(cg0Var2, euh.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: yp2
            public final /* synthetic */ cq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                cq2 cq2Var = this.b;
                switch (b4) {
                    case 0:
                        zp2 zp2Var = cq2Var.I;
                        if (zp2Var != null) {
                            long j = cq2Var.K;
                            br2 br2Var = ((cr2) zp2Var).h;
                            if (br2Var != null) {
                                br2Var.A(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        zp2 zp2Var2 = cq2Var.I;
                        if (zp2Var2 != null) {
                            long j2 = cq2Var.K;
                            br2 br2Var2 = ((cr2) zp2Var2).h;
                            if (br2Var2 != null) {
                                br2Var2.A(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        zp2 zp2Var3 = cq2Var.I;
                        if (zp2Var3 != null) {
                            ((cr2) zp2Var3).g(cq2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        zp2 zp2Var4 = cq2Var.I;
                        if (zp2Var4 != null) {
                            ((cr2) zp2Var4).g(cq2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        TextView l = y69.l(linearLayout, textView3, euh.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = l;
        l.setTextSize(1, 13.0f);
        int M = nm.M(12.0f);
        int i2 = yle.x6;
        ShapeDrawable Z = yle.Z(M, yle.q1(0.14f, yle.u0(i2, uleVar)));
        wme K = ane.K(0.14f, i2);
        l.setBackground(Z);
        ane.j(l, Z, K, null, uleVar);
        l.setPadding(nm.M(4.0f), nm.M(1.0f), nm.M(8.0f), nm.M(1.66f));
        l.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new to2(R.drawable.mini_ephemeral_hidden_14, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fj6.M0(2131751822, null));
        l.setText(spannableStringBuilder);
        l.setVisibility(8);
        linearLayout.addView(l, euh.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        w61 w61Var = new w61(uleVar, context, true);
        this.r = w61Var;
        w61Var.setUseWrapContent(true);
        w61Var.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        w61Var.f();
        w61Var.e();
        int i3 = yle.t6;
        w61Var.setColor(yle.q1(0.14f, yle.u0(i3, uleVar)));
        w61Var.setTextColor(yle.v0(null, yle.A6, false));
        if (w61Var.getBackground() != null) {
            Drawable background = w61Var.getBackground();
            wme K2 = ane.K(0.14f, i3);
            w61Var.setBackground(background);
            ane.j(w61Var, background, K2, null, uleVar);
        }
        w61Var.i(fj6.M0(2131751527, null), false, true);
        w61Var.setOnClickListener(new View.OnClickListener(this) { // from class: yp2
            public final /* synthetic */ cq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                cq2 cq2Var = this.b;
                switch (b4) {
                    case 0:
                        zp2 zp2Var = cq2Var.I;
                        if (zp2Var != null) {
                            long j = cq2Var.K;
                            br2 br2Var = ((cr2) zp2Var).h;
                            if (br2Var != null) {
                                br2Var.A(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        zp2 zp2Var2 = cq2Var.I;
                        if (zp2Var2 != null) {
                            long j2 = cq2Var.K;
                            br2 br2Var2 = ((cr2) zp2Var2).h;
                            if (br2Var2 != null) {
                                br2Var2.A(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        zp2 zp2Var3 = cq2Var.I;
                        if (zp2Var3 != null) {
                            ((cr2) zp2Var3).g(cq2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        zp2 zp2Var4 = cq2Var.I;
                        if (zp2Var4 != null) {
                            ((cr2) zp2Var4).g(cq2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout2.addView(w61Var, euh.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        w61 w61Var2 = new w61(uleVar, context, true);
        w61Var2.setUseWrapContent(true);
        w61Var2.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        w61Var2.f();
        w61Var2.i(fj6.M0(2131754479, null), false, true);
        final byte b4 = 3;
        w61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: yp2
            public final /* synthetic */ cq2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                cq2 cq2Var = this.b;
                switch (b42) {
                    case 0:
                        zp2 zp2Var = cq2Var.I;
                        if (zp2Var != null) {
                            long j = cq2Var.K;
                            br2 br2Var = ((cr2) zp2Var).h;
                            if (br2Var != null) {
                                br2Var.A(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        zp2 zp2Var2 = cq2Var.I;
                        if (zp2Var2 != null) {
                            long j2 = cq2Var.K;
                            br2 br2Var2 = ((cr2) zp2Var2).h;
                            if (br2Var2 != null) {
                                br2Var2.A(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        zp2 zp2Var3 = cq2Var.I;
                        if (zp2Var3 != null) {
                            ((cr2) zp2Var3).g(cq2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        zp2 zp2Var4 = cq2Var.I;
                        if (zp2Var4 != null) {
                            ((cr2) zp2Var4).g(cq2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout2.addView(w61Var2, euh.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, euh.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, euh.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.H;
        int i2 = ane.b;
        if (i != i2) {
            this.H = i2;
            try {
                w61 w61Var = this.r;
                if (w61Var != null) {
                    w61Var.setTextColor(yle.v0(null, yle.A6, false));
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(nm.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, yle.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        e75 e75Var;
        cg0 cg0Var;
        if (Build.VERSION.SDK_INT >= 31 && (e75Var = this.w) != null && view == (cg0Var = this.c)) {
            int M = nm.M(9.0f);
            int left = cg0Var.getLeft() - M;
            int top = cg0Var.getTop() - M;
            int M2 = nm.M(52.0f) + (M << 1);
            RecordingCanvas i = e75Var.i(M2, M2);
            i.translate(-left, -top);
            i.drawColor(yle.u0(yle.X5, this.a));
            i.save();
            float f = M2 / 2.0f;
            i.scale(1.125f, 1.125f, f, f);
            super.drawChild(i, view, j);
            i.restore();
            i.drawColor(TLObject.FLAG_29);
            e75Var.j();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.x.i(nm.M(9.0f) + this.d.getLeft(), nm.M(48.0f));
    }

    @Override // rle
    public final void updateColors() {
        int i = yle.A6;
        ule uleVar = this.a;
        this.f.setTextColor(yle.u0(i, uleVar));
        int i2 = yle.t6;
        this.h.setTextColor(yle.u0(i2, uleVar));
        this.n.setTextColor(yle.u0(i2, uleVar));
    }
}
