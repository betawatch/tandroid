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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sx3 extends ai9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ vx3 f;

    public sx3(vx3 vx3Var, Context context) {
        this.f = vx3Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 1 || i == 3;
    }

    @Override // gi9
    public final int b() {
        return this.f.w;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        vx3 vx3Var = this.f;
        if (i == vx3Var.h) {
            return 1;
        }
        return i == vx3Var.s ? 0 : 3;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        vx3 vx3Var = this.f;
        if (i2 == 0) {
            wxb wxbVar = (wxb) view;
            if (i == vx3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = vx3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) wi6.M0(2131751168, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) wi6.M0(2131751167, null));
                }
                if (hqa.q.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.W2(wi6.M0(2131742245, null)));
                }
                wxbVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                xj5 xj5Var = (xj5) view;
                Long l = (Long) vx3Var.e.get(i - vx3Var.n);
                long longValue = l.longValue();
                if (qi3.D(longValue)) {
                    xj5Var.e(vx3Var.getMessagesController().Z1(l), null, null, i != vx3Var.r - 1);
                    return;
                } else {
                    xj5Var.e(vx3Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != vx3Var.r - 1);
                    return;
                }
            }
            return;
        }
        gxb gxbVar = (gxb) view;
        gxbVar.g(-1, p0c.k6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = p0c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.x(gxbVar, drawable, i4, null, mode);
        r1c.x(gxbVar, drawable2, p0c.e7, null, mode);
        gxbVar.p(wi6.M0(2131745252, null), new jp2(drawable, drawable2), vx3Var.n != -1);
        gxbVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout wxbVar = new wxb(context);
            r1c.Z(wxbVar, context, R.drawable.greydivider_bottom, p0c.V6);
            frameLayout = wxbVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout xj5Var = new xj5(context, 0, 0, false);
                ImageView k = ho4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                xj5Var.setTag(R.id.object_tag, k);
                xj5Var.addView(k, n6f.d(40, -1.0f, (wi6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new h8(this, xj5Var, b));
                r1c.s(k, p0c.V8, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = xj5Var;
            } else {
                vx3 vx3Var = this.f;
                ux3 ux3Var = new ux3(vx3Var, context);
                vx3Var.f = ux3Var;
                frameLayout = ux3Var;
            }
        } else {
            FrameLayout gxbVar = new gxb(context);
            r1c.h(p0c.X5, null, gxbVar);
            frameLayout = gxbVar;
        }
        return new lh9(frameLayout);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i == 3 || i == 1) {
            r1c.h(p0c.X5, null, cj9Var.a);
        }
    }
}
