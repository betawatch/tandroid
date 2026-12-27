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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d54 extends FrameLayout {
    public final nj6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final n09 e;
    public final t7 f;
    public final boolean h;
    public final hx0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final /* synthetic */ h54 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d54(h54 h54Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = h54Var;
        this.n = new hx0(this, (byte) 4);
        final byte b = 0;
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        final byte b2 = 1;
        if (z) {
            f = 32.0f;
        } else {
            Pattern pattern = h54.O1;
            float f4 = 8.0f;
            if (aee.h(h54Var.a).p()) {
                f2 = 28.0f;
                f3 = 16.0f;
            } else {
                f3 = 16.0f;
                f2 = 28.0f;
                n09 n09Var = new n09(an.M(4.0f), h54Var.K0, context, false);
                this.e = n09Var;
                n09Var.b(oo6.M0(2131743325, null), new View.OnClickListener(this) { // from class: b54
                    public final /* synthetic */ d54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        d54 d54Var = this.b;
                        switch (b3) {
                            case 0:
                                h54 h54Var2 = d54Var.y;
                                h54Var2.J1 = SystemClock.elapsedRealtime();
                                h54Var2.D0();
                                break;
                            case 1:
                                h54.A0(d54Var.n, d54Var.r, true, null, null);
                                d54Var.a(true, true);
                                break;
                            case 2:
                                hx0 hx0Var = d54Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = d54Var.r;
                                f24 f24Var = new f24(d54Var, (byte) 7);
                                Pattern pattern2 = h54.O1;
                                if (hx0Var != null && tL_messages_stickerSet != null && hx0Var.getFragmentView() != null) {
                                    c57.e0(hx0Var.getCurrentAccount()).k2(hx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hx0Var, null, true, true, f24Var, true);
                                }
                                d54Var.a(false, true);
                                break;
                            default:
                                d54Var.f.U(null, null);
                                break;
                        }
                    }
                }, false);
                n09Var.setIcon(R.raw.unlock_icon);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n09Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = an.M(1.0f);
                marginLayoutParams.topMargin = an.M(1.0f);
                int M = an.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) n09Var.getTextView().getLayoutParams()).leftMargin = an.M(3.0f);
                n09Var.getChildAt(0).setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                addView(n09Var, hyg.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                n09Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(an.M(28.0f), TLObject.FLAG_30));
                f4 = (an.M(16.0f) + n09Var.getMeasuredWidth()) / an.p;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(an.o());
            hrd.X(textView, fqd.Bi, h54Var.K0);
            int i = fqd.xi;
            f3a e = xpd.e(fqd.u0(i, h54Var.K0), 14.0f);
            drd M2 = hrd.M(i);
            drd e2 = hrd.e(i);
            bqd bqdVar = h54Var.K0;
            textView.setBackground(e);
            hrd.j(textView, e, M2, e2, bqdVar);
            textView.setText(oo6.M0(2131754479, null));
            textView.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: b54
                public final /* synthetic */ d54 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    d54 d54Var = this.b;
                    switch (b3) {
                        case 0:
                            h54 h54Var2 = d54Var.y;
                            h54Var2.J1 = SystemClock.elapsedRealtime();
                            h54Var2.D0();
                            break;
                        case 1:
                            h54.A0(d54Var.n, d54Var.r, true, null, null);
                            d54Var.a(true, true);
                            break;
                        case 2:
                            hx0 hx0Var = d54Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = d54Var.r;
                            f24 f24Var = new f24(d54Var, (byte) 7);
                            Pattern pattern2 = h54.O1;
                            if (hx0Var != null && tL_messages_stickerSet != null && hx0Var.getFragmentView() != null) {
                                c57.e0(hx0Var.getCurrentAccount()).k2(hx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hx0Var, null, true, true, f24Var, true);
                            }
                            d54Var.a(false, true);
                            break;
                        default:
                            d54Var.f.U(null, null);
                            break;
                    }
                }
            });
            addView(textView, hyg.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(an.M(f2), TLObject.FLAG_30));
            float max = Math.max(f5, (an.M(f3) + textView.getMeasuredWidth()) / an.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(an.o());
            hrd.X(textView2, i, h54Var.K0);
            f3a W = fqd.W(fqd.u0(i, h54Var.K0) & 268435455, 4, 4);
            drd g = hrd.g(i, 15);
            bqd bqdVar2 = h54Var.K0;
            textView2.setBackground(W);
            hrd.j(textView2, W, null, g, bqdVar2);
            textView2.setText(oo6.M0(2131744308, null));
            textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
            textView2.setGravity(17);
            final byte b3 = 2;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: b54
                public final /* synthetic */ d54 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    d54 d54Var = this.b;
                    switch (b32) {
                        case 0:
                            h54 h54Var2 = d54Var.y;
                            h54Var2.J1 = SystemClock.elapsedRealtime();
                            h54Var2.D0();
                            break;
                        case 1:
                            h54.A0(d54Var.n, d54Var.r, true, null, null);
                            d54Var.a(true, true);
                            break;
                        case 2:
                            hx0 hx0Var = d54Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = d54Var.r;
                            f24 f24Var = new f24(d54Var, (byte) 7);
                            Pattern pattern2 = h54.O1;
                            if (hx0Var != null && tL_messages_stickerSet != null && hx0Var.getFragmentView() != null) {
                                c57.e0(hx0Var.getCurrentAccount()).k2(hx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hx0Var, null, true, true, f24Var, true);
                            }
                            d54Var.a(false, true);
                            break;
                        default:
                            d54Var.f.U(null, null);
                            break;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, hyg.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(an.M(f2), TLObject.FLAG_30));
            f = Math.max(max, (an.M(f3) + textView2.getMeasuredWidth()) / an.p);
        }
        float f6 = f;
        Pattern pattern2 = h54.O1;
        nj6 nj6Var = new nj6(context, h54Var.K0);
        this.a = nj6Var;
        nj6Var.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        nj6Var.setTypeface(an.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        nj6Var.setEllipsize(truncateAt);
        nj6Var.setSingleLine(true);
        nj6Var.setLines(1);
        hrd.G(nj6Var, fqd.D6, h54Var.K0);
        hrd.X(nj6Var, fqd.d5, h54Var.K0);
        if (!z) {
            nj6Var.setTextSize(1, 17.0f);
            addView(nj6Var, hyg.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
            TextView textView3 = new TextView(context);
            this.b = textView3;
            textView3.setTextSize(1, 13.0f);
            hrd.X(textView3, fqd.k5, h54Var.K0);
            textView3.setEllipsize(truncateAt);
            textView3.setSingleLine(true);
            textView3.setLines(1);
            addView(textView3, hyg.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
            return;
        }
        nj6Var.setTextSize(1, 20.0f);
        addView(nj6Var, hyg.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
        t7 t7Var = new t7(context, null, 0, fqd.u0(fqd.sj, h54Var.K0), false, h54Var.K0);
        this.f = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setIcon(R.drawable.ic_ab_other);
        int i2 = fqd.wj;
        f3a d0 = fqd.d0(fqd.u0(i2, h54Var.K0), 1, -1);
        drd M3 = hrd.M(i2);
        bqd bqdVar3 = h54Var.K0;
        t7Var.setBackground(d0);
        hrd.j(t7Var, d0, null, M3, bqdVar3);
        addView(t7Var, hyg.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (h54Var.v0 / an.p), 0.0f));
        t7Var.e(1, R.drawable.msg_share, oo6.M0(2131744299, null));
        t7Var.e(2, R.drawable.msg_link, oo6.M0(2131751685, null));
        final byte b4 = 3;
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: b54
            public final /* synthetic */ d54 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                d54 d54Var = this.b;
                switch (b32) {
                    case 0:
                        h54 h54Var2 = d54Var.y;
                        h54Var2.J1 = SystemClock.elapsedRealtime();
                        h54Var2.D0();
                        break;
                    case 1:
                        h54.A0(d54Var.n, d54Var.r, true, null, null);
                        d54Var.a(true, true);
                        break;
                    case 2:
                        hx0 hx0Var = d54Var.n;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = d54Var.r;
                        f24 f24Var = new f24(d54Var, (byte) 7);
                        Pattern pattern22 = h54.O1;
                        if (hx0Var != null && tL_messages_stickerSet != null && hx0Var.getFragmentView() != null) {
                            c57.e0(hx0Var.getCurrentAccount()).k2(hx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hx0Var, null, true, true, f24Var, true);
                        }
                        d54Var.a(false, true);
                        break;
                    default:
                        d54Var.f.U(null, null);
                        break;
                }
            }
        });
        t7Var.setDelegate(new tx3(h54Var, (byte) 5));
        t7Var.setContentDescription(oo6.M0(2131754834, null));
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
                ofFloat.addUpdateListener(new uu1(this, (byte) 25));
                this.x.setInterpolator(c93.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(this.h ? 42.0f : 56.0f), TLObject.FLAG_30));
    }
}
