// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ab extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new ab());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        bb bbVar = (bb) view;
        if (sgcVar.H == null) {
            bbVar.setAsShowMore((ib) sgcVar.I);
            return;
        }
        int i = sgcVar.A;
        String charSequence = sgcVar.m.toString();
        View.OnClickListener onClickListener = sgcVar.E;
        ib ibVar = (ib) sgcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i2 = ibVar.G;
        int i3 = ibVar.I;
        TextView textView = bbVar.b;
        textView.setTextColor(i3);
        int r1 = nwb.r1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(r1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(nwb.r1(0.6f, i3), mode));
        imageView2.setBackground(nwb.Z(0, nwb.r1(0.15f, i3), bm.M(4.0f), bm.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(nwb.r1(0.1f, ibVar.I));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new bb(context);
    }
}
