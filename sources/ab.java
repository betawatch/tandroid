// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ab extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new ab());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        bb bbVar = (bb) view;
        if (iicVar.H == null) {
            bbVar.setAsShowMore((ib) iicVar.I);
            return;
        }
        int i = iicVar.A;
        String charSequence = iicVar.m.toString();
        View.OnClickListener onClickListener = iicVar.E;
        ib ibVar = (ib) iicVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i2 = ibVar.G;
        int i3 = ibVar.I;
        TextView textView = bbVar.b;
        textView.setTextColor(i3);
        int p1 = eyb.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(eyb.p1(0.6f, i3), mode));
        imageView2.setBackground(eyb.W(0, eyb.p1(0.15f, i3), bm.M(4.0f), bm.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(eyb.p1(0.1f, ibVar.I));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new bb(context);
    }
}
