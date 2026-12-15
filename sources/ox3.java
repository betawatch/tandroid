// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ox3 extends zf9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ rx3 f;

    public ox3(rx3 rx3Var, Context context) {
        this.f = rx3Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 1 || i == 3;
    }

    @Override // fg9
    public final int b() {
        return this.f.w;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        rx3 rx3Var = this.f;
        if (i == rx3Var.h) {
            return 1;
        }
        return i == rx3Var.s ? 0 : 3;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        rx3 rx3Var = this.f;
        if (i2 == 0) {
            fvb fvbVar = (fvb) view;
            if (i == rx3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = rx3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) fi6.M0(2131751171, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) fi6.M0(2131751170, null));
                }
                if (doa.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.V2(fi6.M0(2131742328, null)));
                }
                fvbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                hj5 hj5Var = (hj5) view;
                Long l = (Long) rx3Var.e.get(i - rx3Var.n);
                long longValue = l.longValue();
                if (ri3.D(longValue)) {
                    hj5Var.e(rx3Var.getMessagesController().X1(l), null, null, i != rx3Var.r - 1);
                    return;
                } else {
                    hj5Var.e(rx3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != rx3Var.r - 1);
                    return;
                }
            }
            return;
        }
        pub pubVar = (pub) view;
        pubVar.g(-1, vxb.k6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = vxb.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xyb.x(pubVar, drawable, i4, null, mode);
        xyb.x(pubVar, drawable2, vxb.e7, null, mode);
        pubVar.p(fi6.M0(2131745302, null), new lp2(drawable, drawable2), rx3Var.n != -1);
        pubVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout fvbVar = new fvb(context);
            xyb.Z(fvbVar, context, R.drawable.greydivider_bottom, vxb.V6);
            frameLayout = fvbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout hj5Var = new hj5(context, 0, 0, false);
                ImageView k = go4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                hj5Var.setTag(R.id.object_tag, k);
                hj5Var.addView(k, x2f.d(40, -1.0f, (fi6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new h8(this, hj5Var, b));
                xyb.s(k, vxb.V8, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = hj5Var;
            } else {
                rx3 rx3Var = this.f;
                qx3 qx3Var = new qx3(rx3Var, context);
                rx3Var.f = qx3Var;
                frameLayout = qx3Var;
            }
        } else {
            FrameLayout pubVar = new pub(context);
            xyb.h(vxb.X5, null, pubVar);
            frameLayout = pubVar;
        }
        return new kf9(frameLayout);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i == 3 || i == 1) {
            xyb.h(vxb.X5, null, bh9Var.a);
        }
    }
}
