// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lm6 extends FrameLayout {
    public final im6 a;
    public final vg0 b;
    public final je0 c;
    public final ImageView d;
    public final jm6 e;
    public nm6 f;

    public lm6(Context context) {
        super(context);
        y4h.a(this);
        im6 im6Var = new im6(this, context);
        this.a = im6Var;
        im6Var.setOrientation(0);
        addView(im6Var, hyg.d(-2, -2.0f, q28.D1, 0.0f, 0.0f, 6.0f, 0.0f));
        this.c = new je0((bqd) null);
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setRoundRadius(an.M(11.0f));
        im6Var.addView(vg0Var, hyg.q(22, 22, 0.0f, 51, 3, 2, 7, 2));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setVisibility(8);
        im6Var.addView(imageView, hyg.t(18, 18, 19, 0, 0, 3, 0));
        jm6 jm6Var = new jm6(context);
        this.e = jm6Var;
        jm6Var.setLines(1);
        jm6Var.setSingleLine();
        jm6Var.setTextColor(-1);
        jm6Var.setTextSize(1, 14.0f);
        jm6Var.setTypeface(an.o());
        im6Var.addView(jm6Var, hyg.t(-2, -2, 16, 0, 0, 7, 0));
    }

    public void set(nm6 nm6Var) {
        this.f = nm6Var;
        long j = nm6Var.b;
        int i = aee.w0;
        vg0 vg0Var = this.b;
        je0 je0Var = this.c;
        if (j >= 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(nm6Var.b));
            je0Var.q(b2);
            vg0Var.g(b2, je0Var);
        } else {
            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-nm6Var.b));
            je0Var.p(O0);
            vg0Var.g(O0, je0Var);
        }
        int i2 = nm6Var.e;
        ImageView imageView = this.d;
        if (i2 > 0) {
            imageView.setImageDrawable(new bh1(getContext(), nm6Var.e));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e.setText(cm3.k(aee.w0, nm6Var.b));
        this.a.invalidate();
    }
}
