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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class k04 extends FrameLayout {
    public final na6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final up8 e;
    public final r7 f;
    public final boolean h;
    public final ov0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final /* synthetic */ o04 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k04(o04 o04Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = o04Var;
        this.n = new ov0(this, (byte) 4);
        final byte b = 0;
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        final byte b2 = 1;
        if (z) {
            f = 32.0f;
        } else {
            Pattern pattern = o04.L1;
            float f4 = 8.0f;
            if (ygc.h(o04Var.a).p()) {
                f2 = 28.0f;
                f3 = 16.0f;
            } else {
                f3 = 16.0f;
                f2 = 28.0f;
                up8 up8Var = new up8(ol.M(4.0f), o04Var.H0, context, false);
                this.e = up8Var;
                up8Var.b(pf6.M0(2131743517, null), new View.OnClickListener(this) { // from class: i04
                    public final /* synthetic */ k04 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        k04 k04Var = this.b;
                        switch (b3) {
                            case 0:
                                o04 o04Var2 = k04Var.y;
                                o04Var2.G1 = SystemClock.elapsedRealtime();
                                o04Var2.C0();
                                break;
                            case 1:
                                o04.z0(k04Var.n, k04Var.r, true, null, null);
                                k04Var.a(true, true);
                                break;
                            case 2:
                                ov0 ov0Var = k04Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k04Var.r;
                                xx3 xx3Var = new xx3(k04Var, (byte) 5);
                                Pattern pattern2 = o04.L1;
                                if (ov0Var != null && tL_messages_stickerSet != null && ov0Var.getFragmentView() != null) {
                                    hw6.d0(ov0Var.getCurrentAccount()).j2(ov0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, ov0Var, null, true, true, xx3Var, true);
                                }
                                k04Var.a(false, true);
                                break;
                            default:
                                k04Var.f.U(null, null);
                                break;
                        }
                    }
                }, false);
                up8Var.setIcon(R.raw.unlock_icon);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) up8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = ol.M(1.0f);
                marginLayoutParams.topMargin = ol.M(1.0f);
                int M = ol.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) up8Var.getTextView().getLayoutParams()).leftMargin = ol.M(3.0f);
                up8Var.getChildAt(0).setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                addView(up8Var, tye.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                up8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(ol.M(28.0f), TLObject.FLAG_30));
                f4 = (ol.M(16.0f) + up8Var.getMeasuredWidth()) / ol.p;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(ol.o());
            vub.X(textView, xtb.Ji, o04Var.H0);
            int i = xtb.Fi;
            eg0 e = otb.e(xtb.v0(i, o04Var.H0), 14.0f);
            rub M2 = vub.M(i);
            rub e2 = vub.e(i);
            stb stbVar = o04Var.H0;
            textView.setBackground(e);
            vub.j(textView, e, M2, e2, stbVar);
            textView.setText(pf6.M0(2131754479, null));
            textView.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: i04
                public final /* synthetic */ k04 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    k04 k04Var = this.b;
                    switch (b3) {
                        case 0:
                            o04 o04Var2 = k04Var.y;
                            o04Var2.G1 = SystemClock.elapsedRealtime();
                            o04Var2.C0();
                            break;
                        case 1:
                            o04.z0(k04Var.n, k04Var.r, true, null, null);
                            k04Var.a(true, true);
                            break;
                        case 2:
                            ov0 ov0Var = k04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k04Var.r;
                            xx3 xx3Var = new xx3(k04Var, (byte) 5);
                            Pattern pattern2 = o04.L1;
                            if (ov0Var != null && tL_messages_stickerSet != null && ov0Var.getFragmentView() != null) {
                                hw6.d0(ov0Var.getCurrentAccount()).j2(ov0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, ov0Var, null, true, true, xx3Var, true);
                            }
                            k04Var.a(false, true);
                            break;
                        default:
                            k04Var.f.U(null, null);
                            break;
                    }
                }
            });
            addView(textView, tye.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(ol.M(f2), TLObject.FLAG_30));
            float max = Math.max(f5, (ol.M(f3) + textView.getMeasuredWidth()) / ol.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(ol.o());
            vub.X(textView2, i, o04Var.H0);
            eg0 Y = xtb.Y(xtb.v0(i, o04Var.H0) & 268435455, 4, 4);
            rub g = vub.g(i, 15);
            stb stbVar2 = o04Var.H0;
            textView2.setBackground(Y);
            vub.j(textView2, Y, null, g, stbVar2);
            textView2.setText(pf6.M0(2131744498, null));
            textView2.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
            textView2.setGravity(17);
            final byte b3 = 2;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: i04
                public final /* synthetic */ k04 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    k04 k04Var = this.b;
                    switch (b32) {
                        case 0:
                            o04 o04Var2 = k04Var.y;
                            o04Var2.G1 = SystemClock.elapsedRealtime();
                            o04Var2.C0();
                            break;
                        case 1:
                            o04.z0(k04Var.n, k04Var.r, true, null, null);
                            k04Var.a(true, true);
                            break;
                        case 2:
                            ov0 ov0Var = k04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k04Var.r;
                            xx3 xx3Var = new xx3(k04Var, (byte) 5);
                            Pattern pattern2 = o04.L1;
                            if (ov0Var != null && tL_messages_stickerSet != null && ov0Var.getFragmentView() != null) {
                                hw6.d0(ov0Var.getCurrentAccount()).j2(ov0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, ov0Var, null, true, true, xx3Var, true);
                            }
                            k04Var.a(false, true);
                            break;
                        default:
                            k04Var.f.U(null, null);
                            break;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, tye.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(ol.M(f2), TLObject.FLAG_30));
            f = Math.max(max, (ol.M(f3) + textView2.getMeasuredWidth()) / ol.p);
        }
        float f6 = f;
        Pattern pattern2 = o04.L1;
        na6 na6Var = new na6(context, o04Var.H0);
        this.a = na6Var;
        na6Var.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        na6Var.setTypeface(ol.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        na6Var.setEllipsize(truncateAt);
        na6Var.setSingleLine(true);
        na6Var.setLines(1);
        vub.G(na6Var, xtb.J6, o04Var.H0);
        vub.X(na6Var, xtb.j5, o04Var.H0);
        if (!z) {
            na6Var.setTextSize(1, 17.0f);
            addView(na6Var, tye.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
            TextView textView3 = new TextView(context);
            this.b = textView3;
            textView3.setTextSize(1, 13.0f);
            vub.X(textView3, xtb.q5, o04Var.H0);
            textView3.setEllipsize(truncateAt);
            textView3.setSingleLine(true);
            textView3.setLines(1);
            addView(textView3, tye.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
            return;
        }
        na6Var.setTextSize(1, 20.0f);
        addView(na6Var, tye.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
        r7 r7Var = new r7(context, null, 0, xtb.v0(xtb.Aj, o04Var.H0), false, o04Var.H0);
        this.f = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setIcon(R.drawable.ic_ab_other);
        int i2 = xtb.Ej;
        eg0 f0 = xtb.f0(xtb.v0(i2, o04Var.H0), 1, -1);
        rub M3 = vub.M(i2);
        stb stbVar3 = o04Var.H0;
        r7Var.setBackground(f0);
        vub.j(r7Var, f0, null, M3, stbVar3);
        addView(r7Var, tye.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (o04Var.s0 / ol.p), 0.0f));
        r7Var.e(1, R.drawable.msg_share, pf6.M0(2131744489, null));
        r7Var.e(2, R.drawable.msg_link, pf6.M0(2131751719, null));
        final byte b4 = 3;
        r7Var.setOnClickListener(new View.OnClickListener(this) { // from class: i04
            public final /* synthetic */ k04 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                k04 k04Var = this.b;
                switch (b32) {
                    case 0:
                        o04 o04Var2 = k04Var.y;
                        o04Var2.G1 = SystemClock.elapsedRealtime();
                        o04Var2.C0();
                        break;
                    case 1:
                        o04.z0(k04Var.n, k04Var.r, true, null, null);
                        k04Var.a(true, true);
                        break;
                    case 2:
                        ov0 ov0Var = k04Var.n;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k04Var.r;
                        xx3 xx3Var = new xx3(k04Var, (byte) 5);
                        Pattern pattern22 = o04.L1;
                        if (ov0Var != null && tL_messages_stickerSet != null && ov0Var.getFragmentView() != null) {
                            hw6.d0(ov0Var.getCurrentAccount()).j2(ov0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, ov0Var, null, true, true, xx3Var, true);
                        }
                        k04Var.a(false, true);
                        break;
                    default:
                        k04Var.f.U(null, null);
                        break;
                }
            }
        });
        r7Var.setDelegate(new iw3(o04Var, (byte) 3));
        r7Var.setContentDescription(pf6.M0(2131754834, null));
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
                ofFloat.addUpdateListener(new gt1(this, (byte) 24));
                this.x.setInterpolator(j63.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(this.h ? 42.0f : 56.0f), TLObject.FLAG_30));
    }
}
