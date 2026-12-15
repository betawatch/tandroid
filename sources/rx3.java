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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rx3 extends fg9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ ux3 f;

    public rx3(ux3 ux3Var, Context context) {
        this.f = ux3Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 1 || i == 3;
    }

    @Override // lg9
    public final int b() {
        return this.f.w;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        ux3 ux3Var = this.f;
        if (i == ux3Var.h) {
            return 1;
        }
        return i == ux3Var.s ? 0 : 3;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        ux3 ux3Var = this.f;
        if (i2 == 0) {
            qvb qvbVar = (qvb) view;
            if (i == ux3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = ux3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131751171, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) ki6.M0(2131751170, null));
                }
                if (joa.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.V2(ki6.M0(2131742328, null)));
                }
                qvbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                mj5 mj5Var = (mj5) view;
                Long l = (Long) ux3Var.e.get(i - ux3Var.n);
                long longValue = l.longValue();
                if (si3.D(longValue)) {
                    mj5Var.e(ux3Var.getMessagesController().X1(l), null, null, i != ux3Var.r - 1);
                    return;
                } else {
                    mj5Var.e(ux3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != ux3Var.r - 1);
                    return;
                }
            }
            return;
        }
        avb avbVar = (avb) view;
        avbVar.g(-1, gyb.k6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = gyb.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        izb.x(avbVar, drawable, i4, null, mode);
        izb.x(avbVar, drawable2, gyb.e7, null, mode);
        avbVar.p(ki6.M0(2131745302, null), new lp2(drawable, drawable2), ux3Var.n != -1);
        avbVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout qvbVar = new qvb(context);
            izb.Z(qvbVar, context, R.drawable.greydivider_bottom, gyb.V6);
            frameLayout = qvbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout mj5Var = new mj5(context, 0, 0, false);
                ImageView k = jo4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                mj5Var.setTag(R.id.object_tag, k);
                mj5Var.addView(k, l3f.d(40, -1.0f, (ki6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new h8(this, mj5Var, b));
                izb.s(k, gyb.V8, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = mj5Var;
            } else {
                ux3 ux3Var = this.f;
                tx3 tx3Var = new tx3(ux3Var, context);
                ux3Var.f = tx3Var;
                frameLayout = tx3Var;
            }
        } else {
            FrameLayout avbVar = new avb(context);
            izb.h(gyb.X5, null, avbVar);
            frameLayout = avbVar;
        }
        return new qf9(frameLayout);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i == 3 || i == 1) {
            izb.h(gyb.X5, null, hh9Var.a);
        }
    }
}
