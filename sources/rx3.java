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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rx3 extends dg9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ ux3 f;

    public rx3(ux3 ux3Var, Context context) {
        this.f = ux3Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 1 || i == 3;
    }

    @Override // jg9
    public final int b() {
        return this.f.w;
    }

    @Override // jg9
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

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        ux3 ux3Var = this.f;
        if (i2 == 0) {
            ovb ovbVar = (ovb) view;
            if (i == ux3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = ux3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) ii6.M0(2131751171, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) ii6.M0(2131751170, null));
                }
                if (hoa.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.V2(ii6.M0(2131742328, null)));
                }
                ovbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                kj5 kj5Var = (kj5) view;
                Long l = (Long) ux3Var.e.get(i - ux3Var.n);
                long longValue = l.longValue();
                if (si3.D(longValue)) {
                    kj5Var.e(ux3Var.getMessagesController().X1(l), null, null, i != ux3Var.r - 1);
                    return;
                } else {
                    kj5Var.e(ux3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != ux3Var.r - 1);
                    return;
                }
            }
            return;
        }
        yub yubVar = (yub) view;
        yubVar.g(-1, eyb.k6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = eyb.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gzb.x(yubVar, drawable, i4, null, mode);
        gzb.x(yubVar, drawable2, eyb.e7, null, mode);
        yubVar.p(ii6.M0(2131745302, null), new lp2(drawable, drawable2), ux3Var.n != -1);
        yubVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout ovbVar = new ovb(context);
            gzb.Z(ovbVar, context, R.drawable.greydivider_bottom, eyb.V6);
            frameLayout = ovbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout kj5Var = new kj5(context, 0, 0, false);
                ImageView k = jo4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                kj5Var.setTag(R.id.object_tag, k);
                kj5Var.addView(k, j3f.d(40, -1.0f, (ii6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new h8(this, kj5Var, b));
                gzb.s(k, eyb.V8, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = kj5Var;
            } else {
                ux3 ux3Var = this.f;
                tx3 tx3Var = new tx3(ux3Var, context);
                ux3Var.f = tx3Var;
                frameLayout = tx3Var;
            }
        } else {
            FrameLayout yubVar = new yub(context);
            gzb.h(eyb.X5, null, yubVar);
            frameLayout = yubVar;
        }
        return new of9(frameLayout);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i == 3 || i == 1) {
            gzb.h(eyb.X5, null, fh9Var.a);
        }
    }
}
