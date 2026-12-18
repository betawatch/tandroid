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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e04 extends an9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ h04 f;

    public e04(h04 h04Var, Context context) {
        this.f = h04Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 1 || i == 3;
    }

    @Override // gn9
    public final int b() {
        return this.f.w;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        h04 h04Var = this.f;
        if (i == h04Var.h) {
            return 1;
        }
        return i == h04Var.s ? 0 : 3;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        h04 h04Var = this.f;
        if (i2 == 0) {
            r3c r3cVar = (r3c) view;
            if (i == h04Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = h04Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) on6.M0(2131751171, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) on6.M0(2131751170, null));
                }
                if (hwa.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) cm.V2(on6.M0(2131742290, null)));
                }
                r3cVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                fo5 fo5Var = (fo5) view;
                Long l = (Long) h04Var.e.get(i - h04Var.n);
                long longValue = l.longValue();
                if (gl3.D(longValue)) {
                    fo5Var.e(h04Var.getMessagesController().X1(l), null, null, i != h04Var.r - 1);
                    return;
                } else {
                    fo5Var.e(h04Var.getMessagesController().M0(Long.valueOf(-longValue)), null, null, i != h04Var.r - 1);
                    return;
                }
            }
            return;
        }
        b3c b3cVar = (b3c) view;
        b3cVar.g(-1, j6c.k6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = j6c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.x(b3cVar, drawable, i4, null, mode);
        m7c.x(b3cVar, drawable2, j6c.e7, null, mode);
        b3cVar.p(on6.M0(2131745266, null), new pq2(drawable, drawable2), h04Var.n != -1);
        b3cVar.getImageView().setPadding(0, cm.M(7.0f), 0, 0);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout r3cVar = new r3c(context);
            m7c.Z(r3cVar, context, R.drawable.greydivider_bottom, j6c.V6);
            frameLayout = r3cVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout fo5Var = new fo5(context, 0, 0, false);
                ImageView l = nk4.l(context, R.drawable.list_reorder);
                l.setScaleType(ImageView.ScaleType.CENTER);
                fo5Var.setTag(R.id.object_tag, l);
                fo5Var.addView(l, zdf.d(40, -1.0f, (on6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                l.setOnTouchListener(new h8(this, fo5Var, b));
                m7c.s(l, j6c.V8, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = fo5Var;
            } else {
                h04 h04Var = this.f;
                g04 g04Var = new g04(h04Var, context);
                h04Var.f = g04Var;
                frameLayout = g04Var;
            }
        } else {
            FrameLayout b3cVar = new b3c(context);
            m7c.h(j6c.X5, null, b3cVar);
            frameLayout = b3cVar;
        }
        return new lm9(frameLayout);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        int i = co9Var.f;
        if (i == 3 || i == 1) {
            m7c.h(j6c.X5, null, co9Var.a);
        }
    }
}
