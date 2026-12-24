// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ab extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new ab());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        bb bbVar = (bb) view;
        if (htcVar.H == null) {
            bbVar.setAsShowMore((ib) htcVar.I);
            return;
        }
        int i = htcVar.A;
        String charSequence = htcVar.m.toString();
        View.OnClickListener onClickListener = htcVar.E;
        ib ibVar = (ib) htcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i2 = ibVar.J;
        int i3 = ibVar.L;
        TextView textView = bbVar.b;
        textView.setTextColor(i3);
        int q1 = l8c.q1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(l8c.q1(0.6f, i3), mode));
        imageView2.setBackground(l8c.X(0, l8c.q1(0.15f, i3), cn.M(4.0f), cn.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(l8c.q1(0.1f, ibVar.L));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new bb(context);
    }
}
