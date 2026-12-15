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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f14 extends FrameLayout {
    public final dd6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final ft8 e;
    public final t7 f;
    public final boolean h;
    public final zv0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final /* synthetic */ j14 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f14(j14 j14Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = j14Var;
        this.n = new zv0(this, (byte) 4);
        final byte b = 0;
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        final byte b2 = 1;
        if (z) {
            f = 32.0f;
        } else {
            Pattern pattern = j14.L1;
            float f4 = 8.0f;
            if (wkc.h(j14Var.a).p()) {
                f2 = 28.0f;
                f3 = 16.0f;
            } else {
                f3 = 16.0f;
                f2 = 28.0f;
                ft8 ft8Var = new ft8(bm.M(4.0f), j14Var.H0, context, false);
                this.e = ft8Var;
                ft8Var.b(fi6.M0(2131743434, null), new View.OnClickListener(this) { // from class: d14
                    public final /* synthetic */ f14 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        f14 f14Var = this.b;
                        switch (b3) {
                            case 0:
                                j14 j14Var2 = f14Var.y;
                                j14Var2.G1 = SystemClock.elapsedRealtime();
                                j14Var2.C0();
                                break;
                            case 1:
                                j14.z0(f14Var.n, f14Var.r, true, null, null);
                                f14Var.a(true, true);
                                break;
                            case 2:
                                zv0 zv0Var = f14Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = f14Var.r;
                                ty3 ty3Var = new ty3(f14Var, (byte) 5);
                                Pattern pattern2 = j14.L1;
                                if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                    my6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ty3Var, true);
                                }
                                f14Var.a(false, true);
                                break;
                            default:
                                f14Var.f.U(null, null);
                                break;
                        }
                    }
                }, false);
                ft8Var.setIcon(R.raw.unlock_icon);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ft8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = bm.M(1.0f);
                marginLayoutParams.topMargin = bm.M(1.0f);
                int M = bm.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) ft8Var.getTextView().getLayoutParams()).leftMargin = bm.M(3.0f);
                ft8Var.getChildAt(0).setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                addView(ft8Var, x2f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                ft8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                f4 = (bm.M(16.0f) + ft8Var.getMeasuredWidth()) / bm.p;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(bm.o());
            xyb.X(textView, vxb.Bi, j14Var.H0);
            int i = vxb.xi;
            tv9 e = nxb.e(vxb.u0(i, j14Var.H0), 14.0f);
            tyb M2 = xyb.M(i);
            tyb e2 = xyb.e(i);
            rxb rxbVar = j14Var.H0;
            textView.setBackground(e);
            xyb.j(textView, e, M2, e2, rxbVar);
            textView.setText(fi6.M0(2131754479, null));
            textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: d14
                public final /* synthetic */ f14 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    f14 f14Var = this.b;
                    switch (b3) {
                        case 0:
                            j14 j14Var2 = f14Var.y;
                            j14Var2.G1 = SystemClock.elapsedRealtime();
                            j14Var2.C0();
                            break;
                        case 1:
                            j14.z0(f14Var.n, f14Var.r, true, null, null);
                            f14Var.a(true, true);
                            break;
                        case 2:
                            zv0 zv0Var = f14Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = f14Var.r;
                            ty3 ty3Var = new ty3(f14Var, (byte) 5);
                            Pattern pattern2 = j14.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                my6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ty3Var, true);
                            }
                            f14Var.a(false, true);
                            break;
                        default:
                            f14Var.f.U(null, null);
                            break;
                    }
                }
            });
            addView(textView, x2f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(f2), TLObject.FLAG_30));
            float max = Math.max(f5, (bm.M(f3) + textView.getMeasuredWidth()) / bm.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(bm.o());
            xyb.X(textView2, i, j14Var.H0);
            tv9 V = vxb.V(vxb.u0(i, j14Var.H0) & 268435455, 4, 4);
            tyb g = xyb.g(i, 15);
            rxb rxbVar2 = j14Var.H0;
            textView2.setBackground(V);
            xyb.j(textView2, V, null, g, rxbVar2);
            textView2.setText(fi6.M0(2131744415, null));
            textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            textView2.setGravity(17);
            final byte b3 = 2;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: d14
                public final /* synthetic */ f14 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    f14 f14Var = this.b;
                    switch (b32) {
                        case 0:
                            j14 j14Var2 = f14Var.y;
                            j14Var2.G1 = SystemClock.elapsedRealtime();
                            j14Var2.C0();
                            break;
                        case 1:
                            j14.z0(f14Var.n, f14Var.r, true, null, null);
                            f14Var.a(true, true);
                            break;
                        case 2:
                            zv0 zv0Var = f14Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = f14Var.r;
                            ty3 ty3Var = new ty3(f14Var, (byte) 5);
                            Pattern pattern2 = j14.L1;
                            if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                                my6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ty3Var, true);
                            }
                            f14Var.a(false, true);
                            break;
                        default:
                            f14Var.f.U(null, null);
                            break;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, x2f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(bm.M(f2), TLObject.FLAG_30));
            f = Math.max(max, (bm.M(f3) + textView2.getMeasuredWidth()) / bm.p);
        }
        float f6 = f;
        Pattern pattern2 = j14.L1;
        dd6 dd6Var = new dd6(context, j14Var.H0);
        this.a = dd6Var;
        dd6Var.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        dd6Var.setTypeface(bm.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dd6Var.setEllipsize(truncateAt);
        dd6Var.setSingleLine(true);
        dd6Var.setLines(1);
        xyb.G(dd6Var, vxb.D6, j14Var.H0);
        xyb.X(dd6Var, vxb.d5, j14Var.H0);
        if (!z) {
            dd6Var.setTextSize(1, 17.0f);
            addView(dd6Var, x2f.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
            TextView textView3 = new TextView(context);
            this.b = textView3;
            textView3.setTextSize(1, 13.0f);
            xyb.X(textView3, vxb.k5, j14Var.H0);
            textView3.setEllipsize(truncateAt);
            textView3.setSingleLine(true);
            textView3.setLines(1);
            addView(textView3, x2f.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
            return;
        }
        dd6Var.setTextSize(1, 20.0f);
        addView(dd6Var, x2f.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
        t7 t7Var = new t7(context, null, 0, vxb.u0(vxb.sj, j14Var.H0), false, j14Var.H0);
        this.f = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setIcon(R.drawable.ic_ab_other);
        int i2 = vxb.wj;
        tv9 c0 = vxb.c0(vxb.u0(i2, j14Var.H0), 1, -1);
        tyb M3 = xyb.M(i2);
        rxb rxbVar3 = j14Var.H0;
        t7Var.setBackground(c0);
        xyb.j(t7Var, c0, null, M3, rxbVar3);
        addView(t7Var, x2f.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (j14Var.s0 / bm.p), 0.0f));
        t7Var.e(1, R.drawable.msg_share, fi6.M0(2131744406, null));
        t7Var.e(2, R.drawable.msg_link, fi6.M0(2131751721, null));
        final byte b4 = 3;
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: d14
            public final /* synthetic */ f14 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                f14 f14Var = this.b;
                switch (b32) {
                    case 0:
                        j14 j14Var2 = f14Var.y;
                        j14Var2.G1 = SystemClock.elapsedRealtime();
                        j14Var2.C0();
                        break;
                    case 1:
                        j14.z0(f14Var.n, f14Var.r, true, null, null);
                        f14Var.a(true, true);
                        break;
                    case 2:
                        zv0 zv0Var = f14Var.n;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = f14Var.r;
                        ty3 ty3Var = new ty3(f14Var, (byte) 5);
                        Pattern pattern22 = j14.L1;
                        if (zv0Var != null && tL_messages_stickerSet != null && zv0Var.getFragmentView() != null) {
                            my6.d0(zv0Var.getCurrentAccount()).j2(zv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, zv0Var, null, true, true, ty3Var, true);
                        }
                        f14Var.a(false, true);
                        break;
                    default:
                        f14Var.f.U(null, null);
                        break;
                }
            }
        });
        t7Var.setDelegate(new ex3(j14Var, (byte) 3));
        t7Var.setContentDescription(fi6.M0(2131754834, null));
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
                ofFloat.addUpdateListener(new h02(this, (byte) 23));
                this.x.setInterpolator(f73.h);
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
