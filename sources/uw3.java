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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uw3 extends sd9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ xw3 f;

    public uw3(xw3 xw3Var, Context context) {
        this.f = xw3Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 1 || i == 3;
    }

    @Override // yd9
    public final int b() {
        return this.f.w;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        xw3 xw3Var = this.f;
        if (i == xw3Var.h) {
            return 1;
        }
        return i == xw3Var.s ? 0 : 3;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        xw3 xw3Var = this.f;
        if (i2 == 0) {
            tsb tsbVar = (tsb) view;
            if (i == xw3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = xw3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) ag6.M0(2131751169, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) ag6.M0(2131751168, null));
                }
                if (tla.q.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) pl.U2(ag6.M0(2131742370, null)));
                }
                tsbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                dh5 dh5Var = (dh5) view;
                Long l = (Long) xw3Var.e.get(i - xw3Var.n);
                long longValue = l.longValue();
                if (uh3.D(longValue)) {
                    dh5Var.e(xw3Var.getMessagesController().X1(l), null, null, i != xw3Var.r - 1);
                    return;
                } else {
                    dh5Var.e(xw3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != xw3Var.r - 1);
                    return;
                }
            }
            return;
        }
        dsb dsbVar = (dsb) view;
        dsbVar.g(-1, lvb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = lvb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.x(dsbVar, drawable, i4, null, mode);
        jwb.x(dsbVar, drawable2, lvb.k7, null, mode);
        dsbVar.p(ag6.M0(2131745340, null), new qo2(drawable, drawable2), xw3Var.n != -1);
        dsbVar.getImageView().setPadding(0, pl.M(7.0f), 0, 0);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout tsbVar = new tsb(context);
            jwb.Z(tsbVar, context, R.drawable.greydivider_bottom, lvb.b7);
            frameLayout = tsbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout dh5Var = new dh5(context, 0, 0, false);
                ImageView k = tg4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                dh5Var.setTag(R.id.object_tag, k);
                dh5Var.addView(k, j0f.d(40, -1.0f, (ag6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new g8(this, dh5Var, b));
                jwb.s(k, lvb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = dh5Var;
            } else {
                xw3 xw3Var = this.f;
                ww3 ww3Var = new ww3(xw3Var, context);
                xw3Var.f = ww3Var;
                frameLayout = ww3Var;
            }
        } else {
            FrameLayout dsbVar = new dsb(context);
            jwb.h(lvb.d6, null, dsbVar);
            frameLayout = dsbVar;
        }
        return new dd9(frameLayout);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i == 3 || i == 1) {
            jwb.h(lvb.d6, null, ue9Var.a);
        }
    }
}
