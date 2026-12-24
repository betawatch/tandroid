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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class h14 extends FrameLayout {
    public final ud6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final cv8 e;
    public final t7 f;
    public final boolean h;
    public final vv0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final /* synthetic */ l14 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h14(l14 l14Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = l14Var;
        this.n = new vv0(this, (byte) 4);
        final byte b = 0;
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        final byte b2 = 1;
        if (z) {
            f = 32.0f;
        } else {
            Pattern pattern = l14.L1;
            float f4 = 8.0f;
            if (znc.h(l14Var.a).p()) {
                f2 = 28.0f;
                f3 = 16.0f;
            } else {
                f3 = 16.0f;
                f2 = 28.0f;
                cv8 cv8Var = new cv8(bm.M(4.0f), l14Var.H0, context, false);
                this.e = cv8Var;
                cv8Var.b(wi6.M0(2131743353, null), new View.OnClickListener(this) { // from class: f14
                    public final /* synthetic */ h14 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        h14 h14Var = this.b;
                        switch (b3) {
                            case 0:
                                l14 l14Var2 = h14Var.y;
                                l14Var2.G1 = SystemClock.elapsedRealtime();
                                l14Var2.D0();
                                break;
                            case 1:
                                l14.A0(h14Var.n, h14Var.r, true, null, null);
                                h14Var.a(true, true);
                                break;
                            case 2:
                                vv0 vv0Var = h14Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = h14Var.r;
                                nz3 nz3Var = new nz3(h14Var, (byte) 3);
                                Pattern pattern2 = l14.L1;
                                if (vv0Var != null && tL_messages_stickerSet != null && vv0Var.getFragmentView() != null) {
                                    uz6.e0(vv0Var.getCurrentAccount()).k2(vv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, vv0Var, null, true, true, nz3Var, true);
                                }
                                h14Var.a(false, true);
                                break;
                            default:
                                h14Var.f.U(null, null);
                                break;
                        }
                    }
                }, false);
                cv8Var.setIcon(R.raw.unlock_icon);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cv8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(1.0f);
                marginLayoutParams.topMargin = bm.M(1.0f);
                int M = bm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) cv8Var.getTextView().getLayoutParams()).leftMargin = bm.M(3.0f);
                cv8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                addView(cv8Var, n6f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                cv8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                f4 = (bm.M(16.0f) + cv8Var.getMeasuredWidth()) / bm.p;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(bm.o());
            r1c.X(textView, p0c.Bi, l14Var.H0);
            int i = p0c.xi;
            tx9 e = g0c.e(p0c.u0(i, l14Var.H0), 14.0f);
            n1c M2 = r1c.M(i);
            n1c e2 = r1c.e(i);
            k0c k0cVar = l14Var.H0;
            textView.setBackground(e);
            r1c.j(textView, e, M2, e2, k0cVar);
            textView.setText(wi6.M0(2131754479, null));
            textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: f14
                public final /* synthetic */ h14 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    h14 h14Var = this.b;
                    switch (b3) {
                        case 0:
                            l14 l14Var2 = h14Var.y;
                            l14Var2.G1 = SystemClock.elapsedRealtime();
                            l14Var2.D0();
                            break;
                        case 1:
                            l14.A0(h14Var.n, h14Var.r, true, null, null);
                            h14Var.a(true, true);
                            break;
                        case 2:
                            vv0 vv0Var = h14Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = h14Var.r;
                            nz3 nz3Var = new nz3(h14Var, (byte) 3);
                            Pattern pattern2 = l14.L1;
                            if (vv0Var != null && tL_messages_stickerSet != null && vv0Var.getFragmentView() != null) {
                                uz6.e0(vv0Var.getCurrentAccount()).k2(vv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, vv0Var, null, true, true, nz3Var, true);
                            }
                            h14Var.a(false, true);
                            break;
                        default:
                            h14Var.f.U(null, null);
                            break;
                    }
                }
            });
            addView(textView, n6f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(f2), TLObject.FLAG_30));
            float max = Math.max(f5, (bm.M(f3) + textView.getMeasuredWidth()) / bm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(bm.o());
            r1c.X(textView2, i, l14Var.H0);
            tx9 W = p0c.W(p0c.u0(i, l14Var.H0) & 268435455, 4, 4);
            n1c g = r1c.g(i, 15);
            k0c k0cVar2 = l14Var.H0;
            textView2.setBackground(W);
            r1c.j(textView2, W, null, g, k0cVar2);
            textView2.setText(wi6.M0(2131744336, null));
            textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            textView2.setGravity(17);
            final byte b3 = 2;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: f14
                public final /* synthetic */ h14 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    h14 h14Var = this.b;
                    switch (b32) {
                        case 0:
                            l14 l14Var2 = h14Var.y;
                            l14Var2.G1 = SystemClock.elapsedRealtime();
                            l14Var2.D0();
                            break;
                        case 1:
                            l14.A0(h14Var.n, h14Var.r, true, null, null);
                            h14Var.a(true, true);
                            break;
                        case 2:
                            vv0 vv0Var = h14Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = h14Var.r;
                            nz3 nz3Var = new nz3(h14Var, (byte) 3);
                            Pattern pattern2 = l14.L1;
                            if (vv0Var != null && tL_messages_stickerSet != null && vv0Var.getFragmentView() != null) {
                                uz6.e0(vv0Var.getCurrentAccount()).k2(vv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, vv0Var, null, true, true, nz3Var, true);
                            }
                            h14Var.a(false, true);
                            break;
                        default:
                            h14Var.f.U(null, null);
                            break;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, n6f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(f2), TLObject.FLAG_30));
            f = Math.max(max, (bm.M(f3) + textView2.getMeasuredWidth()) / bm.p);
        }
        float f6 = f;
        Pattern pattern2 = l14.L1;
        ud6 ud6Var = new ud6(context, l14Var.H0);
        this.a = ud6Var;
        ud6Var.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        ud6Var.setTypeface(bm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ud6Var.setEllipsize(truncateAt);
        ud6Var.setSingleLine(true);
        ud6Var.setLines(1);
        r1c.G(ud6Var, p0c.D6, l14Var.H0);
        r1c.X(ud6Var, p0c.d5, l14Var.H0);
        if (!z) {
            ud6Var.setTextSize(1, 17.0f);
            addView(ud6Var, n6f.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
            TextView textView3 = new TextView(context);
            this.b = textView3;
            textView3.setTextSize(1, 13.0f);
            r1c.X(textView3, p0c.k5, l14Var.H0);
            textView3.setEllipsize(truncateAt);
            textView3.setSingleLine(true);
            textView3.setLines(1);
            addView(textView3, n6f.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
            return;
        }
        ud6Var.setTextSize(1, 20.0f);
        addView(ud6Var, n6f.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
        t7 t7Var = new t7(context, null, 0, p0c.u0(p0c.sj, l14Var.H0), false, l14Var.H0);
        this.f = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setIcon(R.drawable.ic_ab_other);
        int i2 = p0c.wj;
        tx9 d0 = p0c.d0(p0c.u0(i2, l14Var.H0), 1, -1);
        n1c M3 = r1c.M(i2);
        k0c k0cVar3 = l14Var.H0;
        t7Var.setBackground(d0);
        r1c.j(t7Var, d0, null, M3, k0cVar3);
        addView(t7Var, n6f.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (l14Var.s0 / bm.p), 0.0f));
        t7Var.e(1, R.drawable.msg_share, wi6.M0(2131744327, null));
        t7Var.e(2, R.drawable.msg_link, wi6.M0(2131751718, null));
        final byte b4 = 3;
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: f14
            public final /* synthetic */ h14 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                h14 h14Var = this.b;
                switch (b32) {
                    case 0:
                        l14 l14Var2 = h14Var.y;
                        l14Var2.G1 = SystemClock.elapsedRealtime();
                        l14Var2.D0();
                        break;
                    case 1:
                        l14.A0(h14Var.n, h14Var.r, true, null, null);
                        h14Var.a(true, true);
                        break;
                    case 2:
                        vv0 vv0Var = h14Var.n;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = h14Var.r;
                        nz3 nz3Var = new nz3(h14Var, (byte) 3);
                        Pattern pattern22 = l14.L1;
                        if (vv0Var != null && tL_messages_stickerSet != null && vv0Var.getFragmentView() != null) {
                            uz6.e0(vv0Var.getCurrentAccount()).k2(vv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, vv0Var, null, true, true, nz3Var, true);
                        }
                        h14Var.a(false, true);
                        break;
                    default:
                        h14Var.f.U(null, null);
                        break;
                }
            }
        });
        t7Var.setDelegate(new dx3(l14Var, (byte) 4));
        t7Var.setContentDescription(wi6.M0(2131754834, null));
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
                ofFloat.addUpdateListener(new a02(this, (byte) 23));
                this.x.setInterpolator(a73.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(this.h ? 42.0f : 56.0f), TLObject.FLAG_30));
    }
}
