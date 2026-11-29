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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uv3 extends t99 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ xv3 f;

    public uv3(xv3 xv3Var, Context context) {
        this.f = xv3Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 1 || i == 3;
    }

    @Override // aa9
    public final int b() {
        return this.f.w;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        xv3 xv3Var = this.f;
        if (i == xv3Var.h) {
            return 1;
        }
        return i == xv3Var.s ? 0 : 3;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        xv3 xv3Var = this.f;
        if (i2 == 0) {
            job jobVar = (job) view;
            if (i == xv3Var.s) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = xv3Var.x;
                if (i3 == 0) {
                    spannableStringBuilder.append((CharSequence) nd6.M0(2131751145, null));
                } else if (i3 == 1) {
                    spannableStringBuilder.append((CharSequence) nd6.M0(2131751144, null));
                }
                if (rha.r.length() > 0) {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) hm.S2(nd6.M0(2131742470, null)));
                }
                jobVar.setText(spannableStringBuilder);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                ue5 ue5Var = (ue5) view;
                Long l = (Long) xv3Var.e.get(i - xv3Var.n);
                long longValue = l.longValue();
                if (fh3.D(longValue)) {
                    ue5Var.e(xv3Var.getMessagesController().Y1(l), null, null, i != xv3Var.r - 1);
                    return;
                } else {
                    ue5Var.e(xv3Var.getMessagesController().N0(Long.valueOf(-longValue)), null, null, i != xv3Var.r - 1);
                    return;
                }
            }
            return;
        }
        tnb tnbVar = (tnb) view;
        tnbVar.g(-1, brb.q6);
        if (this.d == null) {
            Context context = this.c;
            this.d = context.getResources().getDrawable(R.drawable.poll_add_circle);
            this.e = context.getResources().getDrawable(R.drawable.poll_add_plus);
        }
        Drawable drawable = this.d;
        Drawable drawable2 = this.e;
        int i4 = brb.N6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.x(tnbVar, drawable, i4, null, mode);
        asb.x(tnbVar, drawable2, brb.k7, null, mode);
        tnbVar.p(nd6.M0(2131745364, null), new go2(drawable, drawable2), xv3Var.n != -1);
        tnbVar.getImageView().setPadding(0, hm.L(7.0f), 0, 0);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Context context = this.c;
        if (i == 0) {
            FrameLayout jobVar = new job(context);
            asb.Z(jobVar, context, R.drawable.greydivider_bottom, brb.b7);
            frameLayout = jobVar;
        } else if (i != 1) {
            byte b = 2;
            if (i != 2) {
                FrameLayout ue5Var = new ue5(context, 0, 0, false);
                ImageView k = te4.k(context, R.drawable.list_reorder);
                k.setScaleType(ImageView.ScaleType.CENTER);
                ue5Var.setTag(R.id.object_tag, k);
                ue5Var.addView(k, dve.d(40, -1.0f, (nd6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                k.setOnTouchListener(new f8(this, ue5Var, b));
                asb.s(k, brb.b9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout = ue5Var;
            } else {
                xv3 xv3Var = this.f;
                wv3 wv3Var = new wv3(xv3Var, context);
                xv3Var.f = wv3Var;
                frameLayout = wv3Var;
            }
        } else {
            FrameLayout tnbVar = new tnb(context);
            asb.h(brb.d6, null, tnbVar);
            frameLayout = tnbVar;
        }
        return new e99(frameLayout);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i == 3 || i == 1) {
            asb.h(brb.d6, null, xa9Var.a);
        }
    }
}
