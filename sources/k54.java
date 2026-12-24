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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k54 extends FrameLayout {
    public final vj6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final q19 e;
    public final t7 f;
    public final boolean h;
    public final mx0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final /* synthetic */ o54 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k54(o54 o54Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = o54Var;
        this.n = new mx0(this, (byte) 4);
        final byte b = 0;
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        final byte b2 = 1;
        if (z) {
            f = 32.0f;
        } else {
            Pattern pattern = o54.O1;
            float f4 = 8.0f;
            if (hwc.h(o54Var.a).p()) {
                f2 = 28.0f;
                f3 = 16.0f;
            } else {
                f3 = 16.0f;
                f2 = 28.0f;
                q19 q19Var = new q19(cn.M(4.0f), o54Var.K0, context, false);
                this.e = q19Var;
                q19Var.b(xo6.M0(2131743322, null), new View.OnClickListener(this) { // from class: i54
                    public final /* synthetic */ k54 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        k54 k54Var = this.b;
                        switch (b3) {
                            case 0:
                                o54 o54Var2 = k54Var.y;
                                o54Var2.J1 = SystemClock.elapsedRealtime();
                                o54Var2.D0();
                                break;
                            case 1:
                                o54.A0(k54Var.n, k54Var.r, true, null, null);
                                k54Var.a(true, true);
                                break;
                            case 2:
                                mx0 mx0Var = k54Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k54Var.r;
                                j24 j24Var = new j24(k54Var, (byte) 8);
                                Pattern pattern2 = o54.O1;
                                if (mx0Var != null && tL_messages_stickerSet != null && mx0Var.getFragmentView() != null) {
                                    x57.e0(mx0Var.getCurrentAccount()).k2(mx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, mx0Var, null, true, true, j24Var, true);
                                }
                                k54Var.a(false, true);
                                break;
                            default:
                                k54Var.f.U(null, null);
                                break;
                        }
                    }
                }, false);
                q19Var.setIcon(R.raw.unlock_icon);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q19Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = cn.M(1.0f);
                marginLayoutParams.topMargin = cn.M(1.0f);
                int M = cn.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) q19Var.getTextView().getLayoutParams()).leftMargin = cn.M(3.0f);
                q19Var.getChildAt(0).setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                addView(q19Var, mgf.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                q19Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(cn.M(28.0f), TLObject.FLAG_30));
                f4 = (cn.M(16.0f) + q19Var.getMeasuredWidth()) / cn.p;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(cn.o());
            n9c.X(textView, l8c.Bi, o54Var.K0);
            int i = l8c.xi;
            l4a e = d8c.e(l8c.u0(i, o54Var.K0), 14.0f);
            j9c M2 = n9c.M(i);
            j9c e2 = n9c.e(i);
            h8c h8cVar = o54Var.K0;
            textView.setBackground(e);
            n9c.j(textView, e, M2, e2, h8cVar);
            textView.setText(xo6.M0(2131754479, null));
            textView.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: i54
                public final /* synthetic */ k54 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    k54 k54Var = this.b;
                    switch (b3) {
                        case 0:
                            o54 o54Var2 = k54Var.y;
                            o54Var2.J1 = SystemClock.elapsedRealtime();
                            o54Var2.D0();
                            break;
                        case 1:
                            o54.A0(k54Var.n, k54Var.r, true, null, null);
                            k54Var.a(true, true);
                            break;
                        case 2:
                            mx0 mx0Var = k54Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k54Var.r;
                            j24 j24Var = new j24(k54Var, (byte) 8);
                            Pattern pattern2 = o54.O1;
                            if (mx0Var != null && tL_messages_stickerSet != null && mx0Var.getFragmentView() != null) {
                                x57.e0(mx0Var.getCurrentAccount()).k2(mx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, mx0Var, null, true, true, j24Var, true);
                            }
                            k54Var.a(false, true);
                            break;
                        default:
                            k54Var.f.U(null, null);
                            break;
                    }
                }
            });
            addView(textView, mgf.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(cn.M(f2), TLObject.FLAG_30));
            float max = Math.max(f5, (cn.M(f3) + textView.getMeasuredWidth()) / cn.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(cn.o());
            n9c.X(textView2, i, o54Var.K0);
            l4a W = l8c.W(l8c.u0(i, o54Var.K0) & 268435455, 4, 4);
            j9c g = n9c.g(i, 15);
            h8c h8cVar2 = o54Var.K0;
            textView2.setBackground(W);
            n9c.j(textView2, W, null, g, h8cVar2);
            textView2.setText(xo6.M0(2131744305, null));
            textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
            textView2.setGravity(17);
            final byte b3 = 2;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: i54
                public final /* synthetic */ k54 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    k54 k54Var = this.b;
                    switch (b32) {
                        case 0:
                            o54 o54Var2 = k54Var.y;
                            o54Var2.J1 = SystemClock.elapsedRealtime();
                            o54Var2.D0();
                            break;
                        case 1:
                            o54.A0(k54Var.n, k54Var.r, true, null, null);
                            k54Var.a(true, true);
                            break;
                        case 2:
                            mx0 mx0Var = k54Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k54Var.r;
                            j24 j24Var = new j24(k54Var, (byte) 8);
                            Pattern pattern2 = o54.O1;
                            if (mx0Var != null && tL_messages_stickerSet != null && mx0Var.getFragmentView() != null) {
                                x57.e0(mx0Var.getCurrentAccount()).k2(mx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, mx0Var, null, true, true, j24Var, true);
                            }
                            k54Var.a(false, true);
                            break;
                        default:
                            k54Var.f.U(null, null);
                            break;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, mgf.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(cn.M(f2), TLObject.FLAG_30));
            f = Math.max(max, (cn.M(f3) + textView2.getMeasuredWidth()) / cn.p);
        }
        float f6 = f;
        Pattern pattern2 = o54.O1;
        vj6 vj6Var = new vj6(context, o54Var.K0);
        this.a = vj6Var;
        vj6Var.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        vj6Var.setTypeface(cn.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        vj6Var.setEllipsize(truncateAt);
        vj6Var.setSingleLine(true);
        vj6Var.setLines(1);
        n9c.G(vj6Var, l8c.D6, o54Var.K0);
        n9c.X(vj6Var, l8c.d5, o54Var.K0);
        if (!z) {
            vj6Var.setTextSize(1, 17.0f);
            addView(vj6Var, mgf.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
            TextView textView3 = new TextView(context);
            this.b = textView3;
            textView3.setTextSize(1, 13.0f);
            n9c.X(textView3, l8c.k5, o54Var.K0);
            textView3.setEllipsize(truncateAt);
            textView3.setSingleLine(true);
            textView3.setLines(1);
            addView(textView3, mgf.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
            return;
        }
        vj6Var.setTextSize(1, 20.0f);
        addView(vj6Var, mgf.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
        t7 t7Var = new t7(context, null, 0, l8c.u0(l8c.sj, o54Var.K0), false, o54Var.K0);
        this.f = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setIcon(R.drawable.ic_ab_other);
        int i2 = l8c.wj;
        l4a d0 = l8c.d0(l8c.u0(i2, o54Var.K0), 1, -1);
        j9c M3 = n9c.M(i2);
        h8c h8cVar3 = o54Var.K0;
        t7Var.setBackground(d0);
        n9c.j(t7Var, d0, null, M3, h8cVar3);
        addView(t7Var, mgf.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (o54Var.v0 / cn.p), 0.0f));
        t7Var.e(1, R.drawable.msg_share, xo6.M0(2131744296, null));
        t7Var.e(2, R.drawable.msg_link, xo6.M0(2131751685, null));
        final byte b4 = 3;
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: i54
            public final /* synthetic */ k54 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                k54 k54Var = this.b;
                switch (b32) {
                    case 0:
                        o54 o54Var2 = k54Var.y;
                        o54Var2.J1 = SystemClock.elapsedRealtime();
                        o54Var2.D0();
                        break;
                    case 1:
                        o54.A0(k54Var.n, k54Var.r, true, null, null);
                        k54Var.a(true, true);
                        break;
                    case 2:
                        mx0 mx0Var = k54Var.n;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k54Var.r;
                        j24 j24Var = new j24(k54Var, (byte) 8);
                        Pattern pattern22 = o54.O1;
                        if (mx0Var != null && tL_messages_stickerSet != null && mx0Var.getFragmentView() != null) {
                            x57.e0(mx0Var.getCurrentAccount()).k2(mx0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, mx0Var, null, true, true, j24Var, true);
                        }
                        k54Var.a(false, true);
                        break;
                    default:
                        k54Var.f.U(null, null);
                        break;
                }
            }
        });
        t7Var.setDelegate(new ay3(o54Var, (byte) 5));
        t7Var.setContentDescription(xo6.M0(2131754834, null));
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
                ofFloat.addUpdateListener(new cv1(this, (byte) 25));
                this.x.setInterpolator(m93.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(this.h ? 42.0f : 56.0f), TLObject.FLAG_30));
    }
}
