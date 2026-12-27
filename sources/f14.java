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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f14 extends on9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ i14 f;

    public f14(i14 i14Var, Context context) {
        this.f = i14Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 1 || i == 3;
    }

    @Override // un9
    public final int b() {
        return this.f.w;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        i14 i14Var = this.f;
        if (i == i14Var.h) {
            return 1;
        }
        return i == i14Var.s ? 0 : 3;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        i14 i14Var = this.f;
        if (i2 == 0) {
            ond ondVar = (ond) view;
            if (i == i14Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = i14Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) oo6.M0(2131751135, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) oo6.M0(2131751134, null));
                }
                if (pwa.q.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) an.X2(oo6.M0(2131742217, null)));
                }
                ondVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                bp5 bp5Var = (bp5) view;
                Long l = (Long) i14Var.e.get(i - i14Var.n);
                long longValue = l.longValue();
                if (cm3.D(longValue)) {
                    bp5Var.e(i14Var.getMessagesController().b2(l), null, null, i != i14Var.r - 1);
                    return;
                } else {
                    bp5Var.e(i14Var.getMessagesController().O0(Long.valueOf(-longValue)), null, null, i != i14Var.r - 1);
                    return;
                }
            }
            return;
        }
        ymd ymdVar = (ymd) view;
        ymdVar.g(-1, fqd.k6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = fqd.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.x(ymdVar, drawable, i4, null, mode);
        hrd.x(ymdVar, drawable2, fqd.e7, null, mode);
        ymdVar.p(oo6.M0(2131745224, null), new jr2(drawable, drawable2), i14Var.n != -1);
        ymdVar.getImageView().setPadding(0, an.M(7.0f), 0, 0);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout ondVar = new ond(context);
            hrd.Z(ondVar, context, R.drawable.greydivider_bottom, fqd.V6);
            frameLayout = ondVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout bp5Var = new bp5(context, 0, 0, false);
                ImageView l = jl4.l(context, R.drawable.list_reorder);
                l.setScaleType(ImageView.ScaleType.CENTER);
                bp5Var.setTag(R.id.object_tag, l);
                bp5Var.addView(l, hyg.d(40, -1.0f, (oo6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                l.setOnTouchListener(new h8(this, bp5Var, b));
                hrd.s(l, fqd.V8, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = bp5Var;
            } else {
                i14 i14Var = this.f;
                h14 h14Var = new h14(i14Var, context);
                i14Var.f = h14Var;
                frameLayout = h14Var;
            }
        } else {
            FrameLayout ymdVar = new ymd(context);
            hrd.h(fqd.X5, null, ymdVar);
            frameLayout = ymdVar;
        }
        return new zm9(frameLayout);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        int i = qo9Var.f;
        if (i == 3 || i == 1) {
            hrd.h(fqd.X5, null, qo9Var.a);
        }
    }
}
