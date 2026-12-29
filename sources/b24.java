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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b24 extends FrameLayout {
    public final od6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final uu8 e;
    public final r7 f;
    public final boolean h;
    public final hw0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final /* synthetic */ f24 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b24(f24 f24Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = f24Var;
        this.n = new hw0(this, (byte) 4);
        final byte b = 0;
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        final byte b2 = 1;
        if (z) {
            f = 32.0f;
        } else {
            Pattern pattern = f24.O1;
            float f4 = 8.0f;
            if (t9f.h(f24Var.a).p()) {
                f2 = 28.0f;
                f3 = 16.0f;
            } else {
                f3 = 16.0f;
                f2 = 28.0f;
                uu8 uu8Var = new uu8(nm.M(4.0f), f24Var.K0, context, false);
                this.e = uu8Var;
                uu8Var.b(fj6.M0(2131743291, null), new View.OnClickListener(this) { // from class: z14
                    public final /* synthetic */ b24 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        b24 b24Var = this.b;
                        switch (b3) {
                            case 0:
                                f24 f24Var2 = b24Var.y;
                                f24Var2.J1 = SystemClock.elapsedRealtime();
                                f24Var2.D0();
                                break;
                            case 1:
                                f24.A0(b24Var.n, b24Var.r, true, null, null);
                                b24Var.a(true, true);
                                break;
                            case 2:
                                hw0 hw0Var = b24Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b24Var.r;
                                xy3 xy3Var = new xy3(b24Var, (byte) 9);
                                Pattern pattern2 = f24.O1;
                                if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                    zz6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, xy3Var, true);
                                }
                                b24Var.a(false, true);
                                break;
                            default:
                                b24Var.f.V(null, null);
                                break;
                        }
                    }
                }, false);
                uu8Var.setIcon(R.raw.unlock_icon);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uu8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = nm.M(1.0f);
                marginLayoutParams.topMargin = nm.M(1.0f);
                int M = nm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) uu8Var.getTextView().getLayoutParams()).leftMargin = nm.M(3.0f);
                uu8Var.getChildAt(0).setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                addView(uu8Var, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                uu8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(nm.M(28.0f), TLObject.FLAG_30));
                f4 = (nm.M(16.0f) + uu8Var.getMeasuredWidth()) / nm.p;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(nm.o());
            ane.X(textView, yle.Bi, f24Var.K0);
            int i = yle.xi;
            qw9 e = qle.e(yle.u0(i, f24Var.K0), 14.0f);
            wme M2 = ane.M(i);
            wme e2 = ane.e(i);
            ule uleVar = f24Var.K0;
            textView.setBackground(e);
            ane.j(textView, e, M2, e2, uleVar);
            textView.setText(fj6.M0(2131754479, null));
            textView.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: z14
                public final /* synthetic */ b24 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    b24 b24Var = this.b;
                    switch (b3) {
                        case 0:
                            f24 f24Var2 = b24Var.y;
                            f24Var2.J1 = SystemClock.elapsedRealtime();
                            f24Var2.D0();
                            break;
                        case 1:
                            f24.A0(b24Var.n, b24Var.r, true, null, null);
                            b24Var.a(true, true);
                            break;
                        case 2:
                            hw0 hw0Var = b24Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b24Var.r;
                            xy3 xy3Var = new xy3(b24Var, (byte) 9);
                            Pattern pattern2 = f24.O1;
                            if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                zz6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, xy3Var, true);
                            }
                            b24Var.a(false, true);
                            break;
                        default:
                            b24Var.f.V(null, null);
                            break;
                    }
                }
            });
            addView(textView, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(nm.M(f2), TLObject.FLAG_30));
            float max = Math.max(f5, (nm.M(f3) + textView.getMeasuredWidth()) / nm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(nm.o());
            ane.X(textView2, i, f24Var.K0);
            qw9 W = yle.W(yle.u0(i, f24Var.K0) & 268435455, 4, 4);
            wme g = ane.g(i, 15);
            ule uleVar2 = f24Var.K0;
            textView2.setBackground(W);
            ane.j(textView2, W, null, g, uleVar2);
            textView2.setText(fj6.M0(2131744275, null));
            textView2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
            textView2.setGravity(17);
            final byte b3 = 2;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: z14
                public final /* synthetic */ b24 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    b24 b24Var = this.b;
                    switch (b32) {
                        case 0:
                            f24 f24Var2 = b24Var.y;
                            f24Var2.J1 = SystemClock.elapsedRealtime();
                            f24Var2.D0();
                            break;
                        case 1:
                            f24.A0(b24Var.n, b24Var.r, true, null, null);
                            b24Var.a(true, true);
                            break;
                        case 2:
                            hw0 hw0Var = b24Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b24Var.r;
                            xy3 xy3Var = new xy3(b24Var, (byte) 9);
                            Pattern pattern2 = f24.O1;
                            if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                                zz6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, xy3Var, true);
                            }
                            b24Var.a(false, true);
                            break;
                        default:
                            b24Var.f.V(null, null);
                            break;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(nm.M(f2), TLObject.FLAG_30));
            f = Math.max(max, (nm.M(f3) + textView2.getMeasuredWidth()) / nm.p);
        }
        float f6 = f;
        Pattern pattern2 = f24.O1;
        od6 od6Var = new od6(context, f24Var.K0);
        this.a = od6Var;
        od6Var.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        od6Var.setTypeface(nm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        od6Var.setEllipsize(truncateAt);
        od6Var.setSingleLine(true);
        od6Var.setLines(1);
        ane.G(od6Var, yle.D6, f24Var.K0);
        ane.X(od6Var, yle.d5, f24Var.K0);
        if (!z) {
            od6Var.setTextSize(1, 17.0f);
            addView(od6Var, euh.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
            TextView textView3 = new TextView(context);
            this.b = textView3;
            textView3.setTextSize(1, 13.0f);
            ane.X(textView3, yle.k5, f24Var.K0);
            textView3.setEllipsize(truncateAt);
            textView3.setSingleLine(true);
            textView3.setLines(1);
            addView(textView3, euh.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
            return;
        }
        od6Var.setTextSize(1, 20.0f);
        addView(od6Var, euh.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
        r7 r7Var = new r7(context, null, 0, yle.u0(yle.sj, f24Var.K0), false, f24Var.K0);
        this.f = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setIcon(R.drawable.ic_ab_other);
        int i2 = yle.wj;
        qw9 d0 = yle.d0(yle.u0(i2, f24Var.K0), 1, -1);
        wme M3 = ane.M(i2);
        ule uleVar3 = f24Var.K0;
        r7Var.setBackground(d0);
        ane.j(r7Var, d0, null, M3, uleVar3);
        addView(r7Var, euh.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (f24Var.v0 / nm.p), 0.0f));
        r7Var.e(1, R.drawable.msg_share, fj6.M0(2131744266, null));
        r7Var.e(2, R.drawable.msg_link, fj6.M0(2131751685, null));
        final byte b4 = 3;
        r7Var.setOnClickListener(new View.OnClickListener(this) { // from class: z14
            public final /* synthetic */ b24 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                b24 b24Var = this.b;
                switch (b32) {
                    case 0:
                        f24 f24Var2 = b24Var.y;
                        f24Var2.J1 = SystemClock.elapsedRealtime();
                        f24Var2.D0();
                        break;
                    case 1:
                        f24.A0(b24Var.n, b24Var.r, true, null, null);
                        b24Var.a(true, true);
                        break;
                    case 2:
                        hw0 hw0Var = b24Var.n;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = b24Var.r;
                        xy3 xy3Var = new xy3(b24Var, (byte) 9);
                        Pattern pattern22 = f24.O1;
                        if (hw0Var != null && tL_messages_stickerSet != null && hw0Var.getFragmentView() != null) {
                            zz6.e0(hw0Var.getCurrentAccount()).k2(hw0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, hw0Var, null, true, true, xy3Var, true);
                        }
                        b24Var.a(false, true);
                        break;
                    default:
                        b24Var.f.V(null, null);
                        break;
                }
            }
        });
        r7Var.setDelegate(new uu3(f24Var, (byte) 5));
        r7Var.setContentDescription(fj6.M0(2131754834, null));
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
                ofFloat.addUpdateListener(new jt1(this, (byte) 25));
                this.x.setInterpolator(i63.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(this.h ? 42.0f : 56.0f), TLObject.FLAG_30));
    }
}
