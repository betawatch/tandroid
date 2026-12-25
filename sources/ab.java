// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ab extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new ab());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        bb bbVar = (bb) view;
        if (yrcVar.H == null) {
            bbVar.setAsShowMore((ib) yrcVar.I);
            return;
        }
        int i = yrcVar.A;
        String charSequence = yrcVar.m.toString();
        View.OnClickListener onClickListener = yrcVar.E;
        ib ibVar = (ib) yrcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i2 = ibVar.J;
        int i3 = ibVar.L;
        TextView textView = bbVar.b;
        textView.setTextColor(i3);
        int q1 = d7c.q1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(d7c.q1(0.6f, i3), mode));
        imageView2.setBackground(d7c.X(0, d7c.q1(0.15f, i3), cn.M(4.0f), cn.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(d7c.q1(0.1f, ibVar.L));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new bb(context);
    }
}
