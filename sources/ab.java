// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ab extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new ab());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        bb bbVar = (bb) view;
        if (lceVar.H == null) {
            bbVar.setAsShowMore((ib) lceVar.I);
            return;
        }
        int i = lceVar.A;
        String charSequence = lceVar.m.toString();
        View.OnClickListener onClickListener = lceVar.E;
        ib ibVar = (ib) lceVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i2 = ibVar.J;
        int i3 = ibVar.L;
        TextView textView = bbVar.b;
        textView.setTextColor(i3);
        int q1 = ord.q1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(ord.q1(0.6f, i3), mode));
        imageView2.setBackground(ord.X(0, ord.q1(0.15f, i3), an.M(4.0f), an.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(ord.q1(0.1f, ibVar.L));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new bb(context);
    }
}
