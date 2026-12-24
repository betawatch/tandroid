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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l14 extends to9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ o14 f;

    public l14(o14 o14Var, Context context) {
        this.f = o14Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 1 || i == 3;
    }

    @Override // zo9
    public final int b() {
        return this.f.w;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        o14 o14Var = this.f;
        if (i == o14Var.h) {
            return 1;
        }
        return i == o14Var.s ? 0 : 3;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        o14 o14Var = this.f;
        if (i2 == 0) {
            s5c s5cVar = (s5c) view;
            if (i == o14Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = o14Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) xo6.M0(2131751135, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) xo6.M0(2131751134, null));
                }
                if (yxa.q.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) cn.W2(xo6.M0(2131742214, null)));
                }
                s5cVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                mp5 mp5Var = (mp5) view;
                Long l = (Long) o14Var.e.get(i - o14Var.n);
                long longValue = l.longValue();
                if (km3.D(longValue)) {
                    mp5Var.e(o14Var.getMessagesController().a2(l), null, null, i != o14Var.r - 1);
                    return;
                } else {
                    mp5Var.e(o14Var.getMessagesController().N0(Long.valueOf(-longValue)), null, null, i != o14Var.r - 1);
                    return;
                }
            }
            return;
        }
        c5c c5cVar = (c5c) view;
        c5cVar.g(-1, l8c.k6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = l8c.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.x(c5cVar, drawable, i4, null, mode);
        n9c.x(c5cVar, drawable2, l8c.e7, null, mode);
        c5cVar.p(xo6.M0(2131745221, null), new sr2(drawable, drawable2), o14Var.n != -1);
        c5cVar.getImageView().setPadding(0, cn.M(7.0f), 0, 0);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout s5cVar = new s5c(context);
            n9c.Z(s5cVar, context, R.drawable.greydivider_bottom, l8c.V6);
            frameLayout = s5cVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout mp5Var = new mp5(context, 0, 0, false);
                ImageView l = rl4.l(context, R.drawable.list_reorder);
                l.setScaleType(ImageView.ScaleType.CENTER);
                mp5Var.setTag(R.id.object_tag, l);
                mp5Var.addView(l, mgf.d(40, -1.0f, (xo6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                l.setOnTouchListener(new h8(this, mp5Var, b));
                n9c.s(l, l8c.V8, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = mp5Var;
            } else {
                o14 o14Var = this.f;
                n14 n14Var = new n14(o14Var, context);
                o14Var.f = n14Var;
                frameLayout = n14Var;
            }
        } else {
            FrameLayout c5cVar = new c5c(context);
            n9c.h(l8c.X5, null, c5cVar);
            frameLayout = c5cVar;
        }
        return new eo9(frameLayout);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i == 3 || i == 1) {
            n9c.h(l8c.X5, null, vp9Var.a);
        }
    }
}
