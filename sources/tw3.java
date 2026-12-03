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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tw3 extends lc9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ ww3 f;

    public tw3(ww3 ww3Var, Context context) {
        this.f = ww3Var;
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
        ww3 ww3Var = this.f;
        if (i == ww3Var.h) {
            return 1;
        }
        return i == ww3Var.s ? 0 : 3;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        ww3 ww3Var = this.f;
        if (i2 == 0) {
            grb grbVar = (grb) view;
            if (i == ww3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = ww3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) qf6.M0(2131751169, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) qf6.M0(2131751168, null));
                }
                if (mka.q.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) pl.U2(qf6.M0(2131742413, null)));
                }
                grbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                wg5 wg5Var = (wg5) view;
                Long l = (Long) ww3Var.e.get(i - ww3Var.n);
                long longValue = l.longValue();
                if (vh3.D(longValue)) {
                    wg5Var.e(ww3Var.getMessagesController().X1(l), null, null, i != ww3Var.r - 1);
                    return;
                } else {
                    wg5Var.e(ww3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != ww3Var.r - 1);
                    return;
                }
            }
            return;
        }
        qqb qqbVar = (qqb) view;
        qqbVar.g(-1, wtb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = wtb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.x(qqbVar, drawable, i4, null, mode);
        uub.x(qqbVar, drawable2, wtb.k7, null, mode);
        qqbVar.p(qf6.M0(2131745381, null), new qo2(drawable, drawable2), ww3Var.n != -1);
        qqbVar.getImageView().setPadding(0, pl.M(7.0f), 0, 0);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout grbVar = new grb(context);
            uub.Z(grbVar, context, R.drawable.greydivider_bottom, wtb.b7);
            frameLayout = grbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout wg5Var = new wg5(context, 0, 0, false);
                ImageView k = en4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                wg5Var.setTag(R.id.object_tag, k);
                wg5Var.addView(k, sye.d(40, -1.0f, (qf6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new f8(this, wg5Var, b));
                uub.s(k, wtb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = wg5Var;
            } else {
                ww3 ww3Var = this.f;
                vw3 vw3Var = new vw3(ww3Var, context);
                ww3Var.f = vw3Var;
                frameLayout = vw3Var;
            }
        } else {
            FrameLayout qqbVar = new qqb(context);
            uub.h(wtb.d6, null, qqbVar);
            frameLayout = qqbVar;
        }
        return new wb9(frameLayout);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 3 || i == 1) {
            uub.h(wtb.d6, null, pd9Var.a);
        }
    }
}
