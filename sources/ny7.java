// default package

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ny7 {
    public final long a;
    public final float b;
    public final float c;
    public final n39 d;
    public final Paint e;
    public final ImageReceiver f;
    public final tre g;
    public boolean h;
    public final un i;
    public final un j;

    public ny7(oy7 oy7Var, View view, int i, long j, int i2, boolean z) {
        Paint paint = new Paint(1);
        this.e = paint;
        this.a = j;
        ocg ocgVar = Utilities.c;
        this.b = Utilities.l(ocgVar.nextFloat());
        this.c = Utilities.l(ocgVar.nextFloat());
        if (z) {
            int[] iArr = oy7Var.f;
            n39 n39Var = new n39(iArr[ocgVar.nextInt(iArr.length)], pm.M(70.0f), pm.M(70.0f));
            this.d = n39Var;
            n39Var.N(view);
            n39Var.F(true);
            n39Var.G(0);
            n39Var.start();
        }
        TLObject f2 = rd7.w1(i).f2(j);
        md0 md0Var = new md0((ave) null);
        md0Var.n(f2);
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.f = imageReceiver;
        imageReceiver.g0(pm.M(2.0f), pm.M(2.0f), pm.M(14.0f), pm.M(14.0f));
        imageReceiver.o0(pm.M(7.0f));
        imageReceiver.S(f2, md0Var, null);
        view.addOnAttachStateChangeListener(new ie(this, (byte) 12));
        if (view.isAttachedToWindow()) {
            imageReceiver.H();
        }
        paint.setColor(-1135603);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("⭐️");
        jm2 jm2Var = new jm2(R.drawable.star, 0);
        jm2Var.K = 0.875f;
        spannableStringBuilder.setSpan(jm2Var, 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) md6.E(i2, ','));
        this.g = new tre(spannableStringBuilder, 10.0f, pm.r1("fonts/num.otf"));
        un unVar = new un(2000L, view, new LinearInterpolator());
        this.i = unVar;
        unVar.f(true, 0.0f);
        unVar.f(false, 1.0f);
        this.j = new un(view, 350L, 240L, q33.h);
    }
}
