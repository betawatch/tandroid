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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class l04 extends FrameLayout {
    public final oa6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final up8 e;
    public final r7 f;
    public final boolean h;
    public final pv0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final /* synthetic */ p04 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l04(p04 p04Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = p04Var;
        this.n = new pv0(this, (byte) 4);
        final byte b = 0;
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        final byte b2 = 1;
        if (z) {
            f = 32.0f;
        } else {
            Pattern pattern = p04.L1;
            float f4 = 8.0f;
            if (ygc.h(p04Var.a).p()) {
                f2 = 28.0f;
                f3 = 16.0f;
            } else {
                f3 = 16.0f;
                f2 = 28.0f;
                up8 up8Var = new up8(pl.M(4.0f), p04Var.H0, context, false);
                this.e = up8Var;
                up8Var.b(qf6.M0(2131743514, null), new View.OnClickListener(this) { // from class: j04
                    public final /* synthetic */ l04 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        l04 l04Var = this.b;
                        switch (b3) {
                            case 0:
                                p04 p04Var2 = l04Var.y;
                                p04Var2.G1 = SystemClock.elapsedRealtime();
                                p04Var2.C0();
                                break;
                            case 1:
                                p04.z0(l04Var.n, l04Var.r, true, null, null);
                                l04Var.a(true, true);
                                break;
                            case 2:
                                pv0 pv0Var = l04Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = l04Var.r;
                                yx3 yx3Var = new yx3(l04Var, (byte) 5);
                                Pattern pattern2 = p04.L1;
                                if (pv0Var != null && tL_messages_stickerSet != null && pv0Var.getFragmentView() != null) {
                                    iw6.d0(pv0Var.getCurrentAccount()).j2(pv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, pv0Var, null, true, true, yx3Var, true);
                                }
                                l04Var.a(false, true);
                                break;
                            default:
                                l04Var.f.U(null, null);
                                break;
                        }
                    }
                }, false);
                up8Var.setIcon(R.raw.unlock_icon);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) up8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = pl.M(1.0f);
                marginLayoutParams.topMargin = pl.M(1.0f);
                int M = pl.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) up8Var.getTextView().getLayoutParams()).leftMargin = pl.M(3.0f);
                up8Var.getChildAt(0).setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                addView(up8Var, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                up8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(pl.M(28.0f), TLObject.FLAG_30));
                f4 = (pl.M(16.0f) + up8Var.getMeasuredWidth()) / pl.p;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(pl.o());
            uub.X(textView, wtb.Ji, p04Var.H0);
            int i = wtb.Fi;
            fg0 e = otb.e(wtb.v0(i, p04Var.H0), 14.0f);
            qub M2 = uub.M(i);
            qub e2 = uub.e(i);
            stb stbVar = p04Var.H0;
            textView.setBackground(e);
            uub.j(textView, e, M2, e2, stbVar);
            textView.setText(qf6.M0(2131754479, null));
            textView.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: j04
                public final /* synthetic */ l04 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    l04 l04Var = this.b;
                    switch (b3) {
                        case 0:
                            p04 p04Var2 = l04Var.y;
                            p04Var2.G1 = SystemClock.elapsedRealtime();
                            p04Var2.C0();
                            break;
                        case 1:
                            p04.z0(l04Var.n, l04Var.r, true, null, null);
                            l04Var.a(true, true);
                            break;
                        case 2:
                            pv0 pv0Var = l04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = l04Var.r;
                            yx3 yx3Var = new yx3(l04Var, (byte) 5);
                            Pattern pattern2 = p04.L1;
                            if (pv0Var != null && tL_messages_stickerSet != null && pv0Var.getFragmentView() != null) {
                                iw6.d0(pv0Var.getCurrentAccount()).j2(pv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, pv0Var, null, true, true, yx3Var, true);
                            }
                            l04Var.a(false, true);
                            break;
                        default:
                            l04Var.f.U(null, null);
                            break;
                    }
                }
            });
            addView(textView, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(pl.M(f2), TLObject.FLAG_30));
            float max = Math.max(f5, (pl.M(f3) + textView.getMeasuredWidth()) / pl.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(pl.o());
            uub.X(textView2, i, p04Var.H0);
            fg0 Y = wtb.Y(wtb.v0(i, p04Var.H0) & 268435455, 4, 4);
            qub g = uub.g(i, 15);
            stb stbVar2 = p04Var.H0;
            textView2.setBackground(Y);
            uub.j(textView2, Y, null, g, stbVar2);
            textView2.setText(qf6.M0(2131744495, null));
            textView2.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
            textView2.setGravity(17);
            final byte b3 = 2;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: j04
                public final /* synthetic */ l04 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    l04 l04Var = this.b;
                    switch (b32) {
                        case 0:
                            p04 p04Var2 = l04Var.y;
                            p04Var2.G1 = SystemClock.elapsedRealtime();
                            p04Var2.C0();
                            break;
                        case 1:
                            p04.z0(l04Var.n, l04Var.r, true, null, null);
                            l04Var.a(true, true);
                            break;
                        case 2:
                            pv0 pv0Var = l04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = l04Var.r;
                            yx3 yx3Var = new yx3(l04Var, (byte) 5);
                            Pattern pattern2 = p04.L1;
                            if (pv0Var != null && tL_messages_stickerSet != null && pv0Var.getFragmentView() != null) {
                                iw6.d0(pv0Var.getCurrentAccount()).j2(pv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, pv0Var, null, true, true, yx3Var, true);
                            }
                            l04Var.a(false, true);
                            break;
                        default:
                            l04Var.f.U(null, null);
                            break;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(pl.M(f2), TLObject.FLAG_30));
            f = Math.max(max, (pl.M(f3) + textView2.getMeasuredWidth()) / pl.p);
        }
        float f6 = f;
        Pattern pattern2 = p04.L1;
        oa6 oa6Var = new oa6(context, p04Var.H0);
        this.a = oa6Var;
        oa6Var.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        oa6Var.setTypeface(pl.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        oa6Var.setEllipsize(truncateAt);
        oa6Var.setSingleLine(true);
        oa6Var.setLines(1);
        uub.G(oa6Var, wtb.J6, p04Var.H0);
        uub.X(oa6Var, wtb.j5, p04Var.H0);
        if (!z) {
            oa6Var.setTextSize(1, 17.0f);
            addView(oa6Var, sye.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
            TextView textView3 = new TextView(context);
            this.b = textView3;
            textView3.setTextSize(1, 13.0f);
            uub.X(textView3, wtb.q5, p04Var.H0);
            textView3.setEllipsize(truncateAt);
            textView3.setSingleLine(true);
            textView3.setLines(1);
            addView(textView3, sye.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
            return;
        }
        oa6Var.setTextSize(1, 20.0f);
        addView(oa6Var, sye.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
        r7 r7Var = new r7(context, null, 0, wtb.v0(wtb.Aj, p04Var.H0), false, p04Var.H0);
        this.f = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setIcon(R.drawable.ic_ab_other);
        int i2 = wtb.Ej;
        fg0 f0 = wtb.f0(wtb.v0(i2, p04Var.H0), 1, -1);
        qub M3 = uub.M(i2);
        stb stbVar3 = p04Var.H0;
        r7Var.setBackground(f0);
        uub.j(r7Var, f0, null, M3, stbVar3);
        addView(r7Var, sye.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (p04Var.s0 / pl.p), 0.0f));
        r7Var.e(1, R.drawable.msg_share, qf6.M0(2131744486, null));
        r7Var.e(2, R.drawable.msg_link, qf6.M0(2131751719, null));
        final byte b4 = 3;
        r7Var.setOnClickListener(new View.OnClickListener(this) { // from class: j04
            public final /* synthetic */ l04 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                l04 l04Var = this.b;
                switch (b32) {
                    case 0:
                        p04 p04Var2 = l04Var.y;
                        p04Var2.G1 = SystemClock.elapsedRealtime();
                        p04Var2.C0();
                        break;
                    case 1:
                        p04.z0(l04Var.n, l04Var.r, true, null, null);
                        l04Var.a(true, true);
                        break;
                    case 2:
                        pv0 pv0Var = l04Var.n;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = l04Var.r;
                        yx3 yx3Var = new yx3(l04Var, (byte) 5);
                        Pattern pattern22 = p04.L1;
                        if (pv0Var != null && tL_messages_stickerSet != null && pv0Var.getFragmentView() != null) {
                            iw6.d0(pv0Var.getCurrentAccount()).j2(pv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, pv0Var, null, true, true, yx3Var, true);
                        }
                        l04Var.a(false, true);
                        break;
                    default:
                        l04Var.f.U(null, null);
                        break;
                }
            }
        });
        r7Var.setDelegate(new jw3(p04Var, (byte) 3));
        r7Var.setContentDescription(qf6.M0(2131754834, null));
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
                ofFloat.addUpdateListener(new ht1(this, (byte) 24));
                this.x.setInterpolator(k63.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(this.h ? 42.0f : 56.0f), TLObject.FLAG_30));
    }
}
