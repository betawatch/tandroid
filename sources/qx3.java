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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qx3 extends cg9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ tx3 f;

    public qx3(tx3 tx3Var, Context context) {
        this.f = tx3Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 1 || i == 3;
    }

    @Override // ig9
    public final int b() {
        return this.f.w;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        tx3 tx3Var = this.f;
        if (i == tx3Var.h) {
            return 1;
        }
        return i == tx3Var.s ? 0 : 3;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        tx3 tx3Var = this.f;
        if (i2 == 0) {
            mvb mvbVar = (mvb) view;
            if (i == tx3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = tx3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) hi6.M0(2131751171, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) hi6.M0(2131751170, null));
                }
                if (goa.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.V2(hi6.M0(2131742328, null)));
                }
                mvbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                jj5 jj5Var = (jj5) view;
                Long l = (Long) tx3Var.e.get(i - tx3Var.n);
                long longValue = l.longValue();
                if (si3.D(longValue)) {
                    jj5Var.e(tx3Var.getMessagesController().X1(l), null, null, i != tx3Var.r - 1);
                    return;
                } else {
                    jj5Var.e(tx3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != tx3Var.r - 1);
                    return;
                }
            }
            return;
        }
        wub wubVar = (wub) view;
        wubVar.g(-1, cyb.k6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = cyb.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.x(wubVar, drawable, i4, null, mode);
        ezb.x(wubVar, drawable2, cyb.e7, null, mode);
        wubVar.p(hi6.M0(2131745302, null), new lp2(drawable, drawable2), tx3Var.n != -1);
        wubVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout mvbVar = new mvb(context);
            ezb.Z(mvbVar, context, R.drawable.greydivider_bottom, cyb.V6);
            frameLayout = mvbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout jj5Var = new jj5(context, 0, 0, false);
                ImageView k = io4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                jj5Var.setTag(R.id.object_tag, k);
                jj5Var.addView(k, h3f.d(40, -1.0f, (hi6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new h8(this, jj5Var, b));
                ezb.s(k, cyb.V8, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = jj5Var;
            } else {
                tx3 tx3Var = this.f;
                sx3 sx3Var = new sx3(tx3Var, context);
                tx3Var.f = sx3Var;
                frameLayout = sx3Var;
            }
        } else {
            FrameLayout wubVar = new wub(context);
            ezb.h(cyb.X5, null, wubVar);
            frameLayout = wubVar;
        }
        return new nf9(frameLayout);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i == 3 || i == 1) {
            ezb.h(cyb.X5, null, eh9Var.a);
        }
    }
}
