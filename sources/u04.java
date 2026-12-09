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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u04 extends FrameLayout {
    public final ic6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final ps8 e;
    public final t7 f;
    public final boolean h;
    public final zv0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final /* synthetic */ y04 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(y04 y04Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = y04Var;
        this.n = new zv0(this, (byte) 4);
        final byte b = 0;
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        final byte b2 = 1;
        if (z) {
            f = 32.0f;
        } else {
            Pattern pattern = y04.L1;
            float f4 = 8.0f;
            if (njc.h(y04Var.a).p()) {
                f2 = 28.0f;
                f3 = 16.0f;
            } else {
                f3 = 16.0f;
                f2 = 28.0f;
                ps8 ps8Var = new ps8(bm.M(4.0f), y04Var.H0, context, false);
                this.e = ps8Var;
                ps8Var.b(kh6.M0(2131743464, null), new View.OnClickListener(this) { // from class: s04
                    public final /* synthetic */ u04 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        u04 u04Var = this.b;
                        switch (b3) {
                            case 0:
                                y04 y04Var2 = u04Var.y;
                                y04Var2.G1 = SystemClock.elapsedRealtime();
                                y04Var2.C0();
                                break;
                            case 1:
                                y04.z0(u04Var.n, u04Var.r, true, null, null);
                                u04Var.a(true, true);
                                break;
                            case 2:
                                zv0 zv0Var = u04Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u04Var.r;
                                ux3 ux3Var = new ux3(u04Var, (byte) 7);
                                Pattern pattern2 = y04.L1;
                                if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                    dy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ux3Var, true);
                                }
                                u04Var.a(false, true);
                                break;
                            default:
                                u04Var.f.U(null, null);
                                break;
                        }
                    }
                }, false);
                ps8Var.setIcon(R.raw.unlock_icon);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ps8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(1.0f);
                marginLayoutParams.topMargin = bm.M(1.0f);
                int M = bm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) ps8Var.getTextView().getLayoutParams()).leftMargin = bm.M(3.0f);
                ps8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                addView(ps8Var, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                ps8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                f4 = (bm.M(16.0f) + ps8Var.getMeasuredWidth()) / bm.p;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(bm.o());
            lxb.X(textView, nwb.Hi, y04Var.H0);
            int i = nwb.Di;
            pg0 e = ewb.e(nwb.w0(i, y04Var.H0), 14.0f);
            hxb M2 = lxb.M(i);
            hxb e2 = lxb.e(i);
            iwb iwbVar = y04Var.H0;
            textView.setBackground(e);
            lxb.j(textView, e, M2, e2, iwbVar);
            textView.setText(kh6.M0(2131754479, null));
            textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: s04
                public final /* synthetic */ u04 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    u04 u04Var = this.b;
                    switch (b3) {
                        case 0:
                            y04 y04Var2 = u04Var.y;
                            y04Var2.G1 = SystemClock.elapsedRealtime();
                            y04Var2.C0();
                            break;
                        case 1:
                            y04.z0(u04Var.n, u04Var.r, true, null, null);
                            u04Var.a(true, true);
                            break;
                        case 2:
                            zv0 zv0Var = u04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u04Var.r;
                            ux3 ux3Var = new ux3(u04Var, (byte) 7);
                            Pattern pattern2 = y04.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                dy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ux3Var, true);
                            }
                            u04Var.a(false, true);
                            break;
                        default:
                            u04Var.f.U(null, null);
                            break;
                    }
                }
            });
            addView(textView, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(f2), TLObject.FLAG_30));
            float max = Math.max(f5, (bm.M(f3) + textView.getMeasuredWidth()) / bm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(bm.o());
            lxb.X(textView2, i, y04Var.H0);
            pg0 Y = nwb.Y(nwb.w0(i, y04Var.H0) & 268435455, 4, 4);
            hxb g = lxb.g(i, 15);
            iwb iwbVar2 = y04Var.H0;
            textView2.setBackground(Y);
            lxb.j(textView2, Y, null, g, iwbVar2);
            textView2.setText(kh6.M0(2131744445, null));
            textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            textView2.setGravity(17);
            final byte b3 = 2;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: s04
                public final /* synthetic */ u04 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    u04 u04Var = this.b;
                    switch (b32) {
                        case 0:
                            y04 y04Var2 = u04Var.y;
                            y04Var2.G1 = SystemClock.elapsedRealtime();
                            y04Var2.C0();
                            break;
                        case 1:
                            y04.z0(u04Var.n, u04Var.r, true, null, null);
                            u04Var.a(true, true);
                            break;
                        case 2:
                            zv0 zv0Var = u04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u04Var.r;
                            ux3 ux3Var = new ux3(u04Var, (byte) 7);
                            Pattern pattern2 = y04.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                dy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ux3Var, true);
                            }
                            u04Var.a(false, true);
                            break;
                        default:
                            u04Var.f.U(null, null);
                            break;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(f2), TLObject.FLAG_30));
            f = Math.max(max, (bm.M(f3) + textView2.getMeasuredWidth()) / bm.p);
        }
        float f6 = f;
        Pattern pattern2 = y04.L1;
        ic6 ic6Var = new ic6(context, y04Var.H0);
        this.a = ic6Var;
        ic6Var.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        ic6Var.setTypeface(bm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ic6Var.setEllipsize(truncateAt);
        ic6Var.setSingleLine(true);
        ic6Var.setLines(1);
        lxb.G(ic6Var, nwb.J6, y04Var.H0);
        lxb.X(ic6Var, nwb.j5, y04Var.H0);
        if (!z) {
            ic6Var.setTextSize(1, 17.0f);
            addView(ic6Var, k1f.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
            TextView textView3 = new TextView(context);
            this.b = textView3;
            textView3.setTextSize(1, 13.0f);
            lxb.X(textView3, nwb.q5, y04Var.H0);
            textView3.setEllipsize(truncateAt);
            textView3.setSingleLine(true);
            textView3.setLines(1);
            addView(textView3, k1f.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
            return;
        }
        ic6Var.setTextSize(1, 20.0f);
        addView(ic6Var, k1f.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
        t7 t7Var = new t7(context, null, 0, nwb.w0(nwb.yj, y04Var.H0), false, y04Var.H0);
        this.f = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setIcon(R.drawable.ic_ab_other);
        int i2 = nwb.Cj;
        pg0 f0 = nwb.f0(nwb.w0(i2, y04Var.H0), 1, -1);
        hxb M3 = lxb.M(i2);
        iwb iwbVar3 = y04Var.H0;
        t7Var.setBackground(f0);
        lxb.j(t7Var, f0, null, M3, iwbVar3);
        addView(t7Var, k1f.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (y04Var.s0 / bm.p), 0.0f));
        t7Var.e(1, R.drawable.msg_share, kh6.M0(2131744436, null));
        t7Var.e(2, R.drawable.msg_link, kh6.M0(2131751720, null));
        final byte b4 = 3;
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: s04
            public final /* synthetic */ u04 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                u04 u04Var = this.b;
                switch (b32) {
                    case 0:
                        y04 y04Var2 = u04Var.y;
                        y04Var2.G1 = SystemClock.elapsedRealtime();
                        y04Var2.C0();
                        break;
                    case 1:
                        y04.z0(u04Var.n, u04Var.r, true, null, null);
                        u04Var.a(true, true);
                        break;
                    case 2:
                        zv0 zv0Var = u04Var.n;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u04Var.r;
                        ux3 ux3Var = new ux3(u04Var, (byte) 7);
                        Pattern pattern22 = y04.L1;
                        if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                            dy6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ux3Var, true);
                        }
                        u04Var.a(false, true);
                        break;
                    default:
                        u04Var.f.U(null, null);
                        break;
                }
            }
        });
        t7Var.setDelegate(new nw3(y04Var, (byte) 4));
        t7Var.setContentDescription(kh6.M0(2131754834, null));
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
                ofFloat.addUpdateListener(new eq1(this, (byte) 25));
                this.x.setInterpolator(t63.h);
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
