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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sw3 extends lc9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ vw3 f;

    public sw3(vw3 vw3Var, Context context) {
        this.f = vw3Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 1 || i == 3;
    }

    @Override // sc9
    public final int b() {
        return this.f.w;
    }

    @Override // sc9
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

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        vw3 vw3Var = this.f;
        if (i2 == 0) {
            grb grbVar = (grb) view;
            if (i == vw3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = vw3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) pf6.M0(2131751169, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) pf6.M0(2131751168, null));
                }
                if (mka.q.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ol.T2(pf6.M0(2131742415, null)));
                }
                grbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                vg5 vg5Var = (vg5) view;
                Long l = (Long) vw3Var.e.get(i - vw3Var.n);
                long longValue = l.longValue();
                if (uh3.D(longValue)) {
                    vg5Var.e(vw3Var.getMessagesController().X1(l), null, null, i != vw3Var.r - 1);
                    return;
                } else {
                    vg5Var.e(vw3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != vw3Var.r - 1);
                    return;
                }
            }
            return;
        }
        qqb qqbVar = (qqb) view;
        qqbVar.g(-1, xtb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = xtb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.x(qqbVar, drawable, i4, null, mode);
        vub.x(qqbVar, drawable2, xtb.k7, null, mode);
        qqbVar.p(pf6.M0(2131745383, null), new po2(drawable, drawable2), vw3Var.n != -1);
        qqbVar.getImageView().setPadding(0, ol.M(7.0f), 0, 0);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout grbVar = new grb(context);
            vub.Z(grbVar, context, R.drawable.greydivider_bottom, xtb.b7);
            frameLayout = grbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout vg5Var = new vg5(context, 0, 0, false);
                ImageView k = jg4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                vg5Var.setTag(R.id.object_tag, k);
                vg5Var.addView(k, tye.d(40, -1.0f, (pf6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new f8(this, vg5Var, b));
                vub.s(k, xtb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = vg5Var;
            } else {
                vw3 vw3Var = this.f;
                uw3 uw3Var = new uw3(vw3Var, context);
                vw3Var.f = uw3Var;
                frameLayout = uw3Var;
            }
        } else {
            FrameLayout qqbVar = new qqb(context);
            vub.h(xtb.d6, null, qqbVar);
            frameLayout = qqbVar;
        }
        return new wb9(frameLayout);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 3 || i == 1) {
            vub.h(xtb.d6, null, pd9Var.a);
        }
    }
}
