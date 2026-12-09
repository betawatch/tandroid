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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cx3 extends gf9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ fx3 f;

    public cx3(fx3 fx3Var, Context context) {
        this.f = fx3Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 1 || i == 3;
    }

    @Override // mf9
    public final int b() {
        return this.f.w;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        fx3 fx3Var = this.f;
        if (i == fx3Var.h) {
            return 1;
        }
        return i == fx3Var.s ? 0 : 3;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        fx3 fx3Var = this.f;
        if (i2 == 0) {
            wtb wtbVar = (wtb) view;
            if (i == fx3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = fx3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) kh6.M0(2131751170, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) kh6.M0(2131751169, null));
                }
                if (bna.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.V2(kh6.M0(2131742362, null)));
                }
                wtbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                ni5 ni5Var = (ni5) view;
                Long l = (Long) fx3Var.e.get(i - fx3Var.n);
                long longValue = l.longValue();
                if (gi3.D(longValue)) {
                    ni5Var.e(fx3Var.getMessagesController().X1(l), null, null, i != fx3Var.r - 1);
                    return;
                } else {
                    ni5Var.e(fx3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != fx3Var.r - 1);
                    return;
                }
            }
            return;
        }
        gtb gtbVar = (gtb) view;
        gtbVar.g(-1, nwb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = nwb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lxb.x(gtbVar, drawable, i4, null, mode);
        lxb.x(gtbVar, drawable2, nwb.k7, null, mode);
        gtbVar.p(kh6.M0(2131745332, null), new zo2(drawable, drawable2), fx3Var.n != -1);
        gtbVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout wtbVar = new wtb(context);
            lxb.Z(wtbVar, context, R.drawable.greydivider_bottom, nwb.b7);
            frameLayout = wtbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout ni5Var = new ni5(context, 0, 0, false);
                ImageView k = bh4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                ni5Var.setTag(R.id.object_tag, k);
                ni5Var.addView(k, k1f.d(40, -1.0f, (kh6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new h8(this, ni5Var, b));
                lxb.s(k, nwb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = ni5Var;
            } else {
                fx3 fx3Var = this.f;
                ex3 ex3Var = new ex3(fx3Var, context);
                fx3Var.f = ex3Var;
                frameLayout = ex3Var;
            }
        } else {
            FrameLayout gtbVar = new gtb(context);
            lxb.h(nwb.d6, null, gtbVar);
            frameLayout = gtbVar;
        }
        return new re9(frameLayout);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i == 3 || i == 1) {
            lxb.h(nwb.d6, null, ig9Var.a);
        }
    }
}
