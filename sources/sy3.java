// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sy3 extends FrameLayout {
    public final x76 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final xm8 e;
    public final t7 f;
    public final boolean h;
    public final sv0 n;
    public jpd r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final /* synthetic */ wy3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy3(wy3 wy3Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = wy3Var;
        this.n = new sv0(this, (byte) 4);
        final byte b = 0;
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        final byte b2 = 1;
        if (z) {
            f = 32.0f;
        } else {
            Pattern pattern = wy3.O1;
            float f4 = 8.0f;
            if (yhf.h(wy3Var.a).p()) {
                f2 = 28.0f;
                f3 = 16.0f;
            } else {
                f3 = 16.0f;
                f2 = 28.0f;
                xm8 xm8Var = new xm8(pm.M(4.0f), wy3Var.K0, context, false);
                this.e = xm8Var;
                xm8Var.b(md6.M0(2131743227, null), new View.OnClickListener(this) { // from class: ry3
                    public final /* synthetic */ sy3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        sy3 sy3Var = this.b;
                        switch (b3) {
                            case 0:
                                wy3 wy3Var2 = sy3Var.y;
                                wy3Var2.J1 = SystemClock.elapsedRealtime();
                                wy3Var2.D0();
                                break;
                            case 1:
                                wy3.A0(sy3Var.n, sy3Var.r, true, null, null);
                                sy3Var.a(true, true);
                                break;
                            case 2:
                                sv0 sv0Var = sy3Var.n;
                                jpd jpdVar = sy3Var.r;
                                mw3 mw3Var = new mw3(sy3Var, (byte) 6);
                                Pattern pattern2 = wy3.O1;
                                if (sv0Var != null && jpdVar != null && sv0Var.getFragmentView() != null) {
                                    ut6.e0(sv0Var.getCurrentAccount()).k2(sv0Var.getFragmentView().getContext(), jpdVar, null, 0, sv0Var, null, true, true, mw3Var, true);
                                }
                                sy3Var.a(false, true);
                                break;
                            default:
                                sy3Var.f.V(null, null);
                                break;
                        }
                    }
                }, false);
                xm8Var.setIcon(R.raw.unlock_icon);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xm8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = pm.M(1.0f);
                marginLayoutParams.topMargin = pm.M(1.0f);
                int M = pm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) xm8Var.getTextView().getLayoutParams()).leftMargin = pm.M(3.0f);
                xm8Var.getChildAt(0).setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                addView(xm8Var, f2i.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                xm8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(pm.M(28.0f), TLObject.FLAG_30));
                f4 = (pm.M(16.0f) + xm8Var.getMeasuredWidth()) / pm.p;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(pm.o());
            fwe.X(textView, eve.Bi, wy3Var.K0);
            int i = eve.xi;
            km9 e = wue.e(eve.u0(i, wy3Var.K0), 14.0f);
            bwe M2 = fwe.M(i);
            bwe e2 = fwe.e(i);
            ave aveVar = wy3Var.K0;
            textView.setBackground(e);
            fwe.j(textView, e, M2, e2, aveVar);
            textView.setText(md6.M0(2131754479, null));
            textView.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: ry3
                public final /* synthetic */ sy3 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    sy3 sy3Var = this.b;
                    switch (b3) {
                        case 0:
                            wy3 wy3Var2 = sy3Var.y;
                            wy3Var2.J1 = SystemClock.elapsedRealtime();
                            wy3Var2.D0();
                            break;
                        case 1:
                            wy3.A0(sy3Var.n, sy3Var.r, true, null, null);
                            sy3Var.a(true, true);
                            break;
                        case 2:
                            sv0 sv0Var = sy3Var.n;
                            jpd jpdVar = sy3Var.r;
                            mw3 mw3Var = new mw3(sy3Var, (byte) 6);
                            Pattern pattern2 = wy3.O1;
                            if (sv0Var != null && jpdVar != null && sv0Var.getFragmentView() != null) {
                                ut6.e0(sv0Var.getCurrentAccount()).k2(sv0Var.getFragmentView().getContext(), jpdVar, null, 0, sv0Var, null, true, true, mw3Var, true);
                            }
                            sy3Var.a(false, true);
                            break;
                        default:
                            sy3Var.f.V(null, null);
                            break;
                    }
                }
            });
            addView(textView, f2i.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(pm.M(f2), TLObject.FLAG_30));
            float max = Math.max(f5, (pm.M(f3) + textView.getMeasuredWidth()) / pm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(pm.o());
            fwe.X(textView2, i, wy3Var.K0);
            km9 W = eve.W(eve.u0(i, wy3Var.K0) & 268435455, 4, 4);
            bwe g = fwe.g(i, 15);
            ave aveVar2 = wy3Var.K0;
            textView2.setBackground(W);
            fwe.j(textView2, W, null, g, aveVar2);
            textView2.setText(md6.M0(2131744238, null));
            textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
            textView2.setGravity(17);
            final byte b3 = 2;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: ry3
                public final /* synthetic */ sy3 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    sy3 sy3Var = this.b;
                    switch (b32) {
                        case 0:
                            wy3 wy3Var2 = sy3Var.y;
                            wy3Var2.J1 = SystemClock.elapsedRealtime();
                            wy3Var2.D0();
                            break;
                        case 1:
                            wy3.A0(sy3Var.n, sy3Var.r, true, null, null);
                            sy3Var.a(true, true);
                            break;
                        case 2:
                            sv0 sv0Var = sy3Var.n;
                            jpd jpdVar = sy3Var.r;
                            mw3 mw3Var = new mw3(sy3Var, (byte) 6);
                            Pattern pattern2 = wy3.O1;
                            if (sv0Var != null && jpdVar != null && sv0Var.getFragmentView() != null) {
                                ut6.e0(sv0Var.getCurrentAccount()).k2(sv0Var.getFragmentView().getContext(), jpdVar, null, 0, sv0Var, null, true, true, mw3Var, true);
                            }
                            sy3Var.a(false, true);
                            break;
                        default:
                            sy3Var.f.V(null, null);
                            break;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, f2i.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(pm.M(f2), TLObject.FLAG_30));
            f = Math.max(max, (pm.M(f3) + textView2.getMeasuredWidth()) / pm.p);
        }
        float f6 = f;
        Pattern pattern2 = wy3.O1;
        x76 x76Var = new x76(context, wy3Var.K0);
        this.a = x76Var;
        x76Var.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        x76Var.setTypeface(pm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        x76Var.setEllipsize(truncateAt);
        x76Var.setSingleLine(true);
        x76Var.setLines(1);
        fwe.G(x76Var, eve.D6, wy3Var.K0);
        fwe.X(x76Var, eve.d5, wy3Var.K0);
        if (!z) {
            x76Var.setTextSize(1, 17.0f);
            addView(x76Var, f2i.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
            TextView textView3 = new TextView(context);
            this.b = textView3;
            textView3.setTextSize(1, 13.0f);
            fwe.X(textView3, eve.k5, wy3Var.K0);
            textView3.setEllipsize(truncateAt);
            textView3.setSingleLine(true);
            textView3.setLines(1);
            addView(textView3, f2i.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
            return;
        }
        x76Var.setTextSize(1, 20.0f);
        addView(x76Var, f2i.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
        t7 t7Var = new t7(context, null, 0, eve.u0(eve.sj, wy3Var.K0), false, wy3Var.K0);
        this.f = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setIcon(R.drawable.ic_ab_other);
        int i2 = eve.wj;
        km9 d0 = eve.d0(eve.u0(i2, wy3Var.K0), 1, -1);
        bwe M3 = fwe.M(i2);
        ave aveVar3 = wy3Var.K0;
        t7Var.setBackground(d0);
        fwe.j(t7Var, d0, null, M3, aveVar3);
        addView(t7Var, f2i.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (wy3Var.v0 / pm.p), 0.0f));
        t7Var.e(1, R.drawable.msg_share, md6.M0(2131744229, null));
        t7Var.e(2, R.drawable.msg_link, md6.M0(2131751685, null));
        final byte b4 = 3;
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: ry3
            public final /* synthetic */ sy3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                sy3 sy3Var = this.b;
                switch (b32) {
                    case 0:
                        wy3 wy3Var2 = sy3Var.y;
                        wy3Var2.J1 = SystemClock.elapsedRealtime();
                        wy3Var2.D0();
                        break;
                    case 1:
                        wy3.A0(sy3Var.n, sy3Var.r, true, null, null);
                        sy3Var.a(true, true);
                        break;
                    case 2:
                        sv0 sv0Var = sy3Var.n;
                        jpd jpdVar = sy3Var.r;
                        mw3 mw3Var = new mw3(sy3Var, (byte) 6);
                        Pattern pattern22 = wy3.O1;
                        if (sv0Var != null && jpdVar != null && sv0Var.getFragmentView() != null) {
                            ut6.e0(sv0Var.getCurrentAccount()).k2(sv0Var.getFragmentView().getContext(), jpdVar, null, 0, sv0Var, null, true, true, mw3Var, true);
                        }
                        sy3Var.a(false, true);
                        break;
                    default:
                        sy3Var.f.V(null, null);
                        break;
                }
            }
        });
        t7Var.setDelegate(new ur3(wy3Var, (byte) 5));
        t7Var.setContentDescription(md6.M0(2131754834, null));
    }

    public final void a(boolean z, boolean z2) {
        TextView textView;
        if (this.s != z) {
            this.s = z;
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.x = null;
            }
            TextView textView2 = this.c;
            if (textView2 == null || (textView = this.d) == null) {
                return;
            }
            textView2.setClickable(!z);
            textView.setClickable(z);
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new ds1(this, (byte) 25));
                this.x.setInterpolator(q33.h);
                this.x.setDuration(250L);
                this.x.start();
                return;
            }
            this.w = z ? 1.0f : 0.0f;
            textView2.setScaleX(z ? 0.0f : 1.0f);
            textView2.setScaleY(z ? 0.0f : 1.0f);
            textView2.setAlpha(z ? 0.0f : 1.0f);
            textView.setScaleX(z ? 1.0f : 0.0f);
            textView.setScaleY(z ? 1.0f : 0.0f);
            textView.setAlpha(z ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(this.h ? 42.0f : 56.0f), TLObject.FLAG_30));
    }
}
