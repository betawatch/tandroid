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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p04 extends FrameLayout {
    public final db6 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final kr8 e;
    public final t7 f;
    public final boolean h;
    public final uv0 n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public float w;
    public ValueAnimator x;
    public final /* synthetic */ t04 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p04(t04 t04Var, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        this.y = t04Var;
        this.n = new uv0(this, (byte) 4);
        final byte b = 0;
        this.s = false;
        this.w = 0.0f;
        this.h = z;
        final byte b2 = 1;
        if (z) {
            f = 32.0f;
        } else {
            Pattern pattern = t04.L1;
            float f4 = 8.0f;
            if (uic.h(t04Var.a).p()) {
                f2 = 28.0f;
                f3 = 16.0f;
            } else {
                f3 = 16.0f;
                f2 = 28.0f;
                kr8 kr8Var = new kr8(ul.M(4.0f), t04Var.H0, context, false);
                this.e = kr8Var;
                kr8Var.b(fg6.M0(2131743473, null), new View.OnClickListener(this) { // from class: n04
                    public final /* synthetic */ p04 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        p04 p04Var = this.b;
                        switch (b3) {
                            case 0:
                                t04 t04Var2 = p04Var.y;
                                t04Var2.G1 = SystemClock.elapsedRealtime();
                                t04Var2.C0();
                                break;
                            case 1:
                                t04.z0(p04Var.n, p04Var.r, true, null, null);
                                p04Var.a(true, true);
                                break;
                            case 2:
                                uv0 uv0Var = p04Var.n;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p04Var.r;
                                dy3 dy3Var = new dy3(p04Var, (byte) 5);
                                Pattern pattern2 = t04.L1;
                                if (uv0Var != null && tL_messages_stickerSet != null && uv0Var.getFragmentView() != null) {
                                    yw6.d0(uv0Var.getCurrentAccount()).j2(uv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, uv0Var, null, true, true, dy3Var, true);
                                }
                                p04Var.a(false, true);
                                break;
                            default:
                                p04Var.f.U(null, null);
                                break;
                        }
                    }
                }, false);
                kr8Var.setIcon(R.raw.unlock_icon);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kr8Var.getIconView().getLayoutParams();
                marginLayoutParams.leftMargin = ul.M(1.0f);
                marginLayoutParams.topMargin = ul.M(1.0f);
                int M = ul.M(20.0f);
                marginLayoutParams.height = M;
                marginLayoutParams.width = M;
                ((ViewGroup.MarginLayoutParams) kr8Var.getTextView().getLayoutParams()).leftMargin = ul.M(3.0f);
                kr8Var.getChildAt(0).setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                addView(kr8Var, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
                kr8Var.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(ul.M(28.0f), TLObject.FLAG_30));
                f4 = (ul.M(16.0f) + kr8Var.getMeasuredWidth()) / ul.p;
            }
            float f5 = f4;
            TextView textView = new TextView(context);
            this.c = textView;
            textView.setTypeface(ul.o());
            qwb.X(textView, svb.Hi, t04Var.H0);
            int i = svb.Di;
            kg0 e = jvb.e(svb.w0(i, t04Var.H0), 14.0f);
            mwb M2 = qwb.M(i);
            mwb e2 = qwb.e(i);
            nvb nvbVar = t04Var.H0;
            textView.setBackground(e);
            qwb.j(textView, e, M2, e2, nvbVar);
            textView.setText(fg6.M0(2131754479, null));
            textView.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
            textView.setGravity(17);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: n04
                public final /* synthetic */ p04 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    p04 p04Var = this.b;
                    switch (b3) {
                        case 0:
                            t04 t04Var2 = p04Var.y;
                            t04Var2.G1 = SystemClock.elapsedRealtime();
                            t04Var2.C0();
                            break;
                        case 1:
                            t04.z0(p04Var.n, p04Var.r, true, null, null);
                            p04Var.a(true, true);
                            break;
                        case 2:
                            uv0 uv0Var = p04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p04Var.r;
                            dy3 dy3Var = new dy3(p04Var, (byte) 5);
                            Pattern pattern2 = t04.L1;
                            if (uv0Var != null && tL_messages_stickerSet != null && uv0Var.getFragmentView() != null) {
                                yw6.d0(uv0Var.getCurrentAccount()).j2(uv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, uv0Var, null, true, true, dy3Var, true);
                            }
                            p04Var.a(false, true);
                            break;
                        default:
                            p04Var.f.U(null, null);
                            break;
                    }
                }
            });
            addView(textView, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(ul.M(f2), TLObject.FLAG_30));
            float max = Math.max(f5, (ul.M(f3) + textView.getMeasuredWidth()) / ul.p);
            TextView textView2 = new TextView(context);
            this.d = textView2;
            textView2.setTypeface(ul.o());
            qwb.X(textView2, i, t04Var.H0);
            kg0 Y = svb.Y(svb.w0(i, t04Var.H0) & 268435455, 4, 4);
            mwb g = qwb.g(i, 15);
            nvb nvbVar2 = t04Var.H0;
            textView2.setBackground(Y);
            qwb.j(textView2, Y, null, g, nvbVar2);
            textView2.setText(fg6.M0(2131744454, null));
            textView2.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
            textView2.setGravity(17);
            final byte b3 = 2;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: n04
                public final /* synthetic */ p04 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b32 = b3;
                    p04 p04Var = this.b;
                    switch (b32) {
                        case 0:
                            t04 t04Var2 = p04Var.y;
                            t04Var2.G1 = SystemClock.elapsedRealtime();
                            t04Var2.C0();
                            break;
                        case 1:
                            t04.z0(p04Var.n, p04Var.r, true, null, null);
                            p04Var.a(true, true);
                            break;
                        case 2:
                            uv0 uv0Var = p04Var.n;
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p04Var.r;
                            dy3 dy3Var = new dy3(p04Var, (byte) 5);
                            Pattern pattern2 = t04.L1;
                            if (uv0Var != null && tL_messages_stickerSet != null && uv0Var.getFragmentView() != null) {
                                yw6.d0(uv0Var.getCurrentAccount()).j2(uv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, uv0Var, null, true, true, dy3Var, true);
                            }
                            p04Var.a(false, true);
                            break;
                        default:
                            p04Var.f.U(null, null);
                            break;
                    }
                }
            });
            textView2.setClickable(false);
            addView(textView2, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 15.66f, 5.66f, 0.0f));
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
            textView2.setAlpha(0.0f);
            textView2.measure(-2147383649, View.MeasureSpec.makeMeasureSpec(ul.M(f2), TLObject.FLAG_30));
            f = Math.max(max, (ul.M(f3) + textView2.getMeasuredWidth()) / ul.p);
        }
        float f6 = f;
        Pattern pattern2 = t04.L1;
        db6 db6Var = new db6(context, t04Var.H0);
        this.a = db6Var;
        db6Var.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        db6Var.setTypeface(ul.o());
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        db6Var.setEllipsize(truncateAt);
        db6Var.setSingleLine(true);
        db6Var.setLines(1);
        qwb.G(db6Var, svb.J6, t04Var.H0);
        qwb.X(db6Var, svb.j5, t04Var.H0);
        if (!z) {
            db6Var.setTextSize(1, 17.0f);
            addView(db6Var, n0f.i(-1.0f, -2.0f, 8388659, 6.0f, 10.0f, f6, 0.0f));
            TextView textView3 = new TextView(context);
            this.b = textView3;
            textView3.setTextSize(1, 13.0f);
            qwb.X(textView3, svb.q5, t04Var.H0);
            textView3.setEllipsize(truncateAt);
            textView3.setSingleLine(true);
            textView3.setLines(1);
            addView(textView3, n0f.i(-1.0f, -2.0f, 8388659, 8.0f, 31.66f, f6, 0.0f));
            return;
        }
        db6Var.setTextSize(1, 20.0f);
        addView(db6Var, n0f.i(-1.0f, -2.0f, 8388659, 12.0f, 11.0f, f6, 0.0f));
        t7 t7Var = new t7(context, null, 0, svb.w0(svb.yj, t04Var.H0), false, t04Var.H0);
        this.f = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setIcon(R.drawable.ic_ab_other);
        int i2 = svb.Cj;
        kg0 f0 = svb.f0(svb.w0(i2, t04Var.H0), 1, -1);
        mwb M3 = qwb.M(i2);
        nvb nvbVar3 = t04Var.H0;
        t7Var.setBackground(f0);
        qwb.j(t7Var, f0, null, M3, nvbVar3);
        addView(t7Var, n0f.d(40, 40.0f, 53, 0.0f, 5.0f, 5.0f - (t04Var.s0 / ul.p), 0.0f));
        t7Var.e(1, R.drawable.msg_share, fg6.M0(2131744445, null));
        t7Var.e(2, R.drawable.msg_link, fg6.M0(2131751720, null));
        final byte b4 = 3;
        t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: n04
            public final /* synthetic */ p04 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                p04 p04Var = this.b;
                switch (b32) {
                    case 0:
                        t04 t04Var2 = p04Var.y;
                        t04Var2.G1 = SystemClock.elapsedRealtime();
                        t04Var2.C0();
                        break;
                    case 1:
                        t04.z0(p04Var.n, p04Var.r, true, null, null);
                        p04Var.a(true, true);
                        break;
                    case 2:
                        uv0 uv0Var = p04Var.n;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p04Var.r;
                        dy3 dy3Var = new dy3(p04Var, (byte) 5);
                        Pattern pattern22 = t04.L1;
                        if (uv0Var != null && tL_messages_stickerSet != null && uv0Var.getFragmentView() != null) {
                            yw6.d0(uv0Var.getCurrentAccount()).j2(uv0Var.getFragmentView().getContext(), tL_messages_stickerSet, null, 0, uv0Var, null, true, true, dy3Var, true);
                        }
                        p04Var.a(false, true);
                        break;
                    default:
                        p04Var.f.U(null, null);
                        break;
                }
            }
        });
        t7Var.setDelegate(new ow3(t04Var, (byte) 3));
        t7Var.setContentDescription(fg6.M0(2131754834, null));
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
                ofFloat.addUpdateListener(new lt1(this, (byte) 24));
                this.x.setInterpolator(n63.h);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(this.h ? 42.0f : 56.0f), TLObject.FLAG_30));
    }
}
