// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ab extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new ab());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        bb bbVar = (bb) view;
        if (kicVar.H == null) {
            bbVar.setAsShowMore((ib) kicVar.I);
            return;
        }
        int i = kicVar.A;
        String charSequence = kicVar.m.toString();
        View.OnClickListener onClickListener = kicVar.E;
        ib ibVar = (ib) kicVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i2 = ibVar.G;
        int i3 = ibVar.I;
        TextView textView = bbVar.b;
        textView.setTextColor(i3);
        int p1 = gyb.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(gyb.p1(0.6f, i3), mode));
        imageView2.setBackground(gyb.W(0, gyb.p1(0.15f, i3), bm.M(4.0f), bm.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(gyb.p1(0.1f, ibVar.I));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new bb(context);
    }
}
