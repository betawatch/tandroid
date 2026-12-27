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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g14 extends no9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ j14 f;

    public g14(j14 j14Var, Context context) {
        this.f = j14Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 1 || i == 3;
    }

    @Override // to9
    public final int b() {
        return this.f.w;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        j14 j14Var = this.f;
        if (i == j14Var.h) {
            return 1;
        }
        return i == j14Var.s ? 0 : 3;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        j14 j14Var = this.f;
        if (i2 == 0) {
            xod xodVar = (xod) view;
            if (i == j14Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = j14Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) qo6.M0(2131751135, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) qo6.M0(2131751134, null));
                }
                if (pxa.q.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) an.X2(qo6.M0(2131742217, null)));
                }
                xodVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                dp5 dp5Var = (dp5) view;
                Long l = (Long) j14Var.e.get(i - j14Var.n);
                long longValue = l.longValue();
                if (dm3.D(longValue)) {
                    dp5Var.e(j14Var.getMessagesController().b2(l), null, null, i != j14Var.r - 1);
                    return;
                } else {
                    dp5Var.e(j14Var.getMessagesController().O0(Long.valueOf(-longValue)), null, null, i != j14Var.r - 1);
                    return;
                }
            }
            return;
        }
        hod hodVar = (hod) view;
        hodVar.g(-1, ord.k6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = ord.H6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.x(hodVar, drawable, i4, null, mode);
        qsd.x(hodVar, drawable2, ord.e7, null, mode);
        hodVar.p(qo6.M0(2131745224, null), new kr2(drawable, drawable2), j14Var.n != -1);
        hodVar.getImageView().setPadding(0, an.M(7.0f), 0, 0);
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout xodVar = new xod(context);
            qsd.Z(xodVar, context, R.drawable.greydivider_bottom, ord.V6);
            frameLayout = xodVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout dp5Var = new dp5(context, 0, 0, false);
                ImageView l = kl4.l(context, R.drawable.list_reorder);
                l.setScaleType(ImageView.ScaleType.CENTER);
                dp5Var.setTag(R.id.object_tag, l);
                dp5Var.addView(l, tzg.d(40, -1.0f, (qo6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                l.setOnTouchListener(new h8(this, dp5Var, b));
                qsd.s(l, ord.V8, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = dp5Var;
            } else {
                j14 j14Var = this.f;
                i14 i14Var = new i14(j14Var, context);
                j14Var.f = i14Var;
                frameLayout = i14Var;
            }
        } else {
            FrameLayout hodVar = new hod(context);
            qsd.h(ord.X5, null, hodVar);
            frameLayout = hodVar;
        }
        return new yn9(frameLayout);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i == 3 || i == 1) {
            qsd.h(ord.X5, null, pp9Var.a);
        }
    }
}
