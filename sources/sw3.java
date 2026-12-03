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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sw3 extends kc9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ vw3 f;

    public sw3(vw3 vw3Var, Context context) {
        this.f = vw3Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 1 || i == 3;
    }

    @Override // rc9
    public final int b() {
        return this.f.w;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        vw3 vw3Var = this.f;
        if (i == vw3Var.h) {
            return 1;
        }
        return i == vw3Var.s ? 0 : 3;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        vw3 vw3Var = this.f;
        if (i2 == 0) {
            frb frbVar = (frb) view;
            if (i == vw3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = vw3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) of6.M0(2131751169, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) of6.M0(2131751168, null));
                }
                if (lka.q.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ol.T2(of6.M0(2131742415, null)));
                }
                frbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                ug5 ug5Var = (ug5) view;
                Long l = (Long) vw3Var.e.get(i - vw3Var.n);
                long longValue = l.longValue();
                if (uh3.D(longValue)) {
                    ug5Var.e(vw3Var.getMessagesController().X1(l), null, null, i != vw3Var.r - 1);
                    return;
                } else {
                    ug5Var.e(vw3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != vw3Var.r - 1);
                    return;
                }
            }
            return;
        }
        pqb pqbVar = (pqb) view;
        pqbVar.g(-1, wtb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = wtb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.x(pqbVar, drawable, i4, null, mode);
        uub.x(pqbVar, drawable2, wtb.k7, null, mode);
        pqbVar.p(of6.M0(2131745383, null), new po2(drawable, drawable2), vw3Var.n != -1);
        pqbVar.getImageView().setPadding(0, ol.M(7.0f), 0, 0);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout frbVar = new frb(context);
            uub.Z(frbVar, context, R.drawable.greydivider_bottom, wtb.b7);
            frameLayout = frbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout ug5Var = new ug5(context, 0, 0, false);
                ImageView k = ig4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                ug5Var.setTag(R.id.object_tag, k);
                ug5Var.addView(k, sye.d(40, -1.0f, (of6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new f8(this, ug5Var, b));
                uub.s(k, wtb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = ug5Var;
            } else {
                vw3 vw3Var = this.f;
                uw3 uw3Var = new uw3(vw3Var, context);
                vw3Var.f = uw3Var;
                frameLayout = uw3Var;
            }
        } else {
            FrameLayout pqbVar = new pqb(context);
            uub.h(wtb.d6, null, pqbVar);
            frameLayout = pqbVar;
        }
        return new vb9(frameLayout);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        int i = od9Var.f;
        if (i == 3 || i == 1) {
            uub.h(wtb.d6, null, od9Var.a);
        }
    }
}
