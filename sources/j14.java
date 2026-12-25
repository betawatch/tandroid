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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j14 extends tn9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ m14 f;

    public j14(m14 m14Var, Context context) {
        this.f = m14Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 1 || i == 3;
    }

    @Override // zn9
    public final int b() {
        return this.f.w;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        m14 m14Var = this.f;
        if (i == m14Var.h) {
            return 1;
        }
        return i == m14Var.s ? 0 : 3;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        m14 m14Var = this.f;
        if (i2 == 0) {
            m4c m4cVar = (m4c) view;
            if (i == m14Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = m14Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) uo6.M0(2131751135, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) uo6.M0(2131751134, null));
                }
                if (xwa.q.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) cn.W2(uo6.M0(2131742217, null)));
                }
                m4cVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                ip5 ip5Var = (ip5) view;
                Long l = (Long) m14Var.e.get(i - m14Var.n);
                long longValue = l.longValue();
                if (im3.D(longValue)) {
                    ip5Var.e(m14Var.getMessagesController().b2(l), null, null, i != m14Var.r - 1);
                    return;
                } else {
                    ip5Var.e(m14Var.getMessagesController().O0(Long.valueOf(-longValue)), null, null, i != m14Var.r - 1);
                    return;
                }
            }
            return;
        }
        w3c w3cVar = (w3c) view;
        w3cVar.g(-1, d7c.k6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = d7c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.x(w3cVar, drawable, i4, null, mode);
        f8c.x(w3cVar, drawable2, d7c.e7, null, mode);
        w3cVar.p(uo6.M0(2131745224, null), new qr2(drawable, drawable2), m14Var.n != -1);
        w3cVar.getImageView().setPadding(0, cn.M(7.0f), 0, 0);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout m4cVar = new m4c(context);
            f8c.Z(m4cVar, context, R.drawable.greydivider_bottom, d7c.V6);
            frameLayout = m4cVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout ip5Var = new ip5(context, 0, 0, false);
                ImageView l = pl4.l(context, R.drawable.list_reorder);
                l.setScaleType(ImageView.ScaleType.CENTER);
                ip5Var.setTag(R.id.object_tag, l);
                ip5Var.addView(l, eff.d(40, -1.0f, (uo6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                l.setOnTouchListener(new h8(this, ip5Var, b));
                f8c.s(l, d7c.V8, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = ip5Var;
            } else {
                m14 m14Var = this.f;
                l14 l14Var = new l14(m14Var, context);
                m14Var.f = l14Var;
                frameLayout = l14Var;
            }
        } else {
            FrameLayout w3cVar = new w3c(context);
            f8c.h(d7c.X5, null, w3cVar);
            frameLayout = w3cVar;
        }
        return new en9(frameLayout);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i == 3 || i == 1) {
            f8c.h(d7c.X5, null, vo9Var.a);
        }
    }
}
