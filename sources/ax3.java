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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ax3 extends xe9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ dx3 f;

    public ax3(dx3 dx3Var, Context context) {
        this.f = dx3Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 1 || i == 3;
    }

    @Override // df9
    public final int b() {
        return this.f.w;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        dx3 dx3Var = this.f;
        if (i == dx3Var.h) {
            return 1;
        }
        return i == dx3Var.s ? 0 : 3;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        dx3 dx3Var = this.f;
        if (i2 == 0) {
            rtb rtbVar = (rtb) view;
            if (i == dx3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = dx3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) jh6.M0(2131751171, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) jh6.M0(2131751170, null));
                }
                if (uma.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) am.V2(jh6.M0(2131742348, null)));
                }
                rtbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                mi5 mi5Var = (mi5) view;
                Long l = (Long) dx3Var.e.get(i - dx3Var.n);
                long longValue = l.longValue();
                if (fi3.D(longValue)) {
                    mi5Var.e(dx3Var.getMessagesController().X1(l), null, null, i != dx3Var.r - 1);
                    return;
                } else {
                    mi5Var.e(dx3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != dx3Var.r - 1);
                    return;
                }
            }
            return;
        }
        btb btbVar = (btb) view;
        btbVar.g(-1, jwb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = jwb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.x(btbVar, drawable, i4, null, mode);
        hxb.x(btbVar, drawable2, jwb.k7, null, mode);
        btbVar.p(jh6.M0(2131745318, null), new zo2(drawable, drawable2), dx3Var.n != -1);
        btbVar.getImageView().setPadding(0, am.M(7.0f), 0, 0);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout rtbVar = new rtb(context);
            hxb.Z(rtbVar, context, R.drawable.greydivider_bottom, jwb.b7);
            frameLayout = rtbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout mi5Var = new mi5(context, 0, 0, false);
                ImageView k = ah4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                mi5Var.setTag(R.id.object_tag, k);
                mi5Var.addView(k, b1f.d(40, -1.0f, (jh6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new h8(this, mi5Var, b));
                hxb.s(k, jwb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = mi5Var;
            } else {
                dx3 dx3Var = this.f;
                cx3 cx3Var = new cx3(dx3Var, context);
                dx3Var.f = cx3Var;
                frameLayout = cx3Var;
            }
        } else {
            FrameLayout btbVar = new btb(context);
            hxb.h(jwb.d6, null, btbVar);
            frameLayout = btbVar;
        }
        return new ie9(frameLayout);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i == 3 || i == 1) {
            hxb.h(jwb.d6, null, zf9Var.a);
        }
    }
}
