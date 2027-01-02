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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class rn2 extends FrameLayout implements xue {
    public static final /* synthetic */ int L = 0;
    public int H;
    public ro2 I;
    public long J;
    public long K;
    public final ave a;
    public final int b;
    public final vf0 c;
    public final TextView d;
    public final vf0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final e61 r;
    public final jm2 s;
    public final o25 w;
    public final zm0 x;
    public boolean y;

    public rn2(int i, ave aveVar, Context context) {
        super(context);
        bn0 bn0Var;
        this.H = fwe.b;
        this.a = aveVar;
        this.b = i;
        final byte b = 1;
        if (Build.VERSION.SDK_INT >= 31) {
            o25 o25Var = new o25(null);
            this.w = o25Var;
            o25Var.n(pm.M(7.0f), qz.g());
            o25Var.n = true;
            bn0Var = new bn0(o25Var, o25Var, o25Var);
        } else {
            this.w = null;
            k25 k25Var = new k25();
            k25Var.a(-16777216);
            bn0Var = new bn0(k25Var, k25Var, k25Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        final byte b2 = 2;
        vf0Var.setRoundRadius(pm.M(52.0f) / 2);
        addView(vf0Var, f2i.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        jm2 jm2Var = new jm2(R.drawable.mini_user_channels_10, 0);
        this.s = jm2Var;
        jm2Var.r = pm.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(pm.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(pm.M(1.0f), 0, pm.M(5.0f), 0);
        frameLayout.addView(textView, f2i.e(-2, -1, 81));
        addView(frameLayout, f2i.n(14.33f, 52, 48, 11, 48, 0, 0));
        zm0 c = bn0Var.c(textView, null, false);
        en0 en0Var = new en0(aveVar);
        en0Var.e = new ez((byte) 24);
        en0Var.f(1627389951, 1358954495);
        en0Var.e(603979776, 603979776);
        en0Var.d(0, 0);
        en0Var.n = 0.0f;
        en0Var.r = 0.0f;
        float O = pm.O(0.43f);
        float O2 = pm.O(0.43f);
        en0Var.f = O;
        en0Var.h = O2;
        c.q(en0Var);
        c.s(pm.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, f2i.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        vf0 vf0Var2 = new vf0(context);
        this.e = vf0Var2;
        vf0Var2.setRoundRadius(pm.M(8.0f));
        vf0Var2.setOnClickListener(new View.OnClickListener(this) { // from class: on2
            public final /* synthetic */ rn2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                rn2 rn2Var = this.b;
                switch (b4) {
                    case 0:
                        ro2 ro2Var = rn2Var.I;
                        if (ro2Var != null) {
                            long j = rn2Var.K;
                            qo2 qo2Var = ro2Var.h;
                            if (qo2Var != null) {
                                qo2Var.O(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ro2 ro2Var2 = rn2Var.I;
                        if (ro2Var2 != null) {
                            long j2 = rn2Var.K;
                            qo2 qo2Var2 = ro2Var2.h;
                            if (qo2Var2 != null) {
                                qo2Var2.O(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        ro2 ro2Var3 = rn2Var.I;
                        if (ro2Var3 != null) {
                            ro2Var3.g(rn2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        ro2 ro2Var4 = rn2Var.I;
                        if (ro2Var4 != null) {
                            ro2Var4.g(rn2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        addView(vf0Var2, f2i.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: on2
            public final /* synthetic */ rn2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                rn2 rn2Var = this.b;
                switch (b4) {
                    case 0:
                        ro2 ro2Var = rn2Var.I;
                        if (ro2Var != null) {
                            long j = rn2Var.K;
                            qo2 qo2Var = ro2Var.h;
                            if (qo2Var != null) {
                                qo2Var.O(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ro2 ro2Var2 = rn2Var.I;
                        if (ro2Var2 != null) {
                            long j2 = rn2Var.K;
                            qo2 qo2Var2 = ro2Var2.h;
                            if (qo2Var2 != null) {
                                qo2Var2.O(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        ro2 ro2Var3 = rn2Var.I;
                        if (ro2Var3 != null) {
                            ro2Var3.g(rn2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        ro2 ro2Var4 = rn2Var.I;
                        if (ro2Var4 != null) {
                            ro2Var4.g(rn2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        TextView i2 = dja.i(linearLayout, textView3, f2i.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = i2;
        i2.setTextSize(1, 13.0f);
        int M = pm.M(12.0f);
        int i3 = eve.x6;
        ShapeDrawable Z = eve.Z(M, eve.q1(0.14f, eve.u0(i3, aveVar)));
        bwe K = fwe.K(0.14f, i3);
        i2.setBackground(Z);
        fwe.j(i2, Z, K, null, aveVar);
        i2.setPadding(pm.M(4.0f), pm.M(1.0f), pm.M(8.0f), pm.M(1.66f));
        i2.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new jm2(R.drawable.mini_ephemeral_hidden_14, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) md6.M0(2131751822, null));
        i2.setText(spannableStringBuilder);
        i2.setVisibility(8);
        linearLayout.addView(i2, f2i.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        e61 e61Var = new e61(aveVar, context, true);
        this.r = e61Var;
        e61Var.setUseWrapContent(true);
        e61Var.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
        e61Var.f();
        e61Var.e();
        int i4 = eve.t6;
        e61Var.setColor(eve.q1(0.14f, eve.u0(i4, aveVar)));
        e61Var.setTextColor(eve.v0(null, eve.A6, false));
        if (e61Var.getBackground() != null) {
            Drawable background = e61Var.getBackground();
            bwe K2 = fwe.K(0.14f, i4);
            e61Var.setBackground(background);
            fwe.j(e61Var, background, K2, null, aveVar);
        }
        e61Var.i(md6.M0(2131751527, null), false, true);
        e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: on2
            public final /* synthetic */ rn2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                rn2 rn2Var = this.b;
                switch (b4) {
                    case 0:
                        ro2 ro2Var = rn2Var.I;
                        if (ro2Var != null) {
                            long j = rn2Var.K;
                            qo2 qo2Var = ro2Var.h;
                            if (qo2Var != null) {
                                qo2Var.O(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ro2 ro2Var2 = rn2Var.I;
                        if (ro2Var2 != null) {
                            long j2 = rn2Var.K;
                            qo2 qo2Var2 = ro2Var2.h;
                            if (qo2Var2 != null) {
                                qo2Var2.O(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        ro2 ro2Var3 = rn2Var.I;
                        if (ro2Var3 != null) {
                            ro2Var3.g(rn2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        ro2 ro2Var4 = rn2Var.I;
                        if (ro2Var4 != null) {
                            ro2Var4.g(rn2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout2.addView(e61Var, f2i.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        e61 e61Var2 = new e61(aveVar, context, true);
        e61Var2.setUseWrapContent(true);
        e61Var2.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
        e61Var2.f();
        e61Var2.i(md6.M0(2131754479, null), false, true);
        final byte b4 = 3;
        e61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: on2
            public final /* synthetic */ rn2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                rn2 rn2Var = this.b;
                switch (b42) {
                    case 0:
                        ro2 ro2Var = rn2Var.I;
                        if (ro2Var != null) {
                            long j = rn2Var.K;
                            qo2 qo2Var = ro2Var.h;
                            if (qo2Var != null) {
                                qo2Var.O(j);
                                break;
                            }
                        }
                        break;
                    case 1:
                        ro2 ro2Var2 = rn2Var.I;
                        if (ro2Var2 != null) {
                            long j2 = rn2Var.K;
                            qo2 qo2Var2 = ro2Var2.h;
                            if (qo2Var2 != null) {
                                qo2Var2.O(j2);
                                break;
                            }
                        }
                        break;
                    case 2:
                        ro2 ro2Var3 = rn2Var.I;
                        if (ro2Var3 != null) {
                            ro2Var3.g(rn2Var.J, false);
                            break;
                        }
                        break;
                    default:
                        ro2 ro2Var4 = rn2Var.I;
                        if (ro2Var4 != null) {
                            ro2Var4.g(rn2Var.J, true);
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout2.addView(e61Var2, f2i.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, f2i.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, f2i.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.H;
        int i2 = fwe.b;
        if (i != i2) {
            this.H = i2;
            try {
                e61 e61Var = this.r;
                if (e61Var != null) {
                    e61Var.setTextColor(eve.v0(null, eve.A6, false));
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(pm.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, eve.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        o25 o25Var;
        vf0 vf0Var;
        if (Build.VERSION.SDK_INT >= 31 && (o25Var = this.w) != null && view == (vf0Var = this.c)) {
            int M = pm.M(9.0f);
            int left = vf0Var.getLeft() - M;
            int top = vf0Var.getTop() - M;
            int M2 = pm.M(52.0f) + (M << 1);
            RecordingCanvas j2 = o25Var.j(M2, M2);
            j2.translate(-left, -top);
            j2.drawColor(eve.u0(eve.X5, this.a));
            j2.save();
            float f = M2 / 2.0f;
            j2.scale(1.125f, 1.125f, f, f);
            super.drawChild(j2, view, j);
            j2.restore();
            j2.drawColor(TLObject.FLAG_29);
            o25Var.k();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.x.i(pm.M(9.0f) + this.d.getLeft(), pm.M(48.0f));
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.a;
        this.f.setTextColor(eve.u0(i, aveVar));
        int i2 = eve.t6;
        this.h.setTextColor(eve.u0(i2, aveVar));
        this.n.setTextColor(eve.u0(i2, aveVar));
    }
}
