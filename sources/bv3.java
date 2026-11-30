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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bv3 extends qa9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ ev3 f;

    public bv3(ev3 ev3Var, Context context) {
        this.f = ev3Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 1 || i == 3;
    }

    @Override // xa9
    public final int b() {
        return this.f.w;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        ev3 ev3Var = this.f;
        if (i == ev3Var.h) {
            return 1;
        }
        return i == ev3Var.s ? 0 : 3;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        ev3 ev3Var = this.f;
        if (i2 == 0) {
            fpb fpbVar = (fpb) view;
            if (i == ev3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = ev3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) xd6.M0(2131751169, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) xd6.M0(2131751168, null));
                }
                if (qia.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) hl.T2(xd6.M0(2131742421, null)));
                }
                fpbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                df5 df5Var = (df5) view;
                Long l = (Long) ev3Var.e.get(i - ev3Var.n);
                long longValue = l.longValue();
                if (ig3.D(longValue)) {
                    df5Var.e(ev3Var.getMessagesController().X1(l), null, null, i != ev3Var.r - 1);
                    return;
                } else {
                    df5Var.e(ev3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != ev3Var.r - 1);
                    return;
                }
            }
            return;
        }
        pob pobVar = (pob) view;
        pobVar.g(-1, xrb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = xrb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.x(pobVar, drawable, i4, null, mode);
        vsb.x(pobVar, drawable2, xrb.k7, null, mode);
        pobVar.p(xd6.M0(2131745388, null), new jn2(drawable, drawable2), ev3Var.n != -1);
        pobVar.getImageView().setPadding(0, hl.M(7.0f), 0, 0);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout fpbVar = new fpb(context);
            vsb.Z(fpbVar, context, R.drawable.greydivider_bottom, xrb.b7);
            frameLayout = fpbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout df5Var = new df5(context, 0, 0, false);
                ImageView k = se4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                df5Var.setTag(R.id.object_tag, k);
                df5Var.addView(k, rwe.d(40, -1.0f, (xd6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new f8(this, df5Var, b));
                vsb.s(k, xrb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = df5Var;
            } else {
                ev3 ev3Var = this.f;
                dv3 dv3Var = new dv3(ev3Var, context);
                ev3Var.f = dv3Var;
                frameLayout = dv3Var;
            }
        } else {
            FrameLayout pobVar = new pob(context);
            vsb.h(xrb.d6, null, pobVar);
            frameLayout = pobVar;
        }
        return new ba9(frameLayout);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i == 3 || i == 1) {
            vsb.h(xrb.d6, null, ub9Var.a);
        }
    }
}
