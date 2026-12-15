// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ab extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new ab());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        bb bbVar = (bb) view;
        if (zhcVar.H == null) {
            bbVar.setAsShowMore((ib) zhcVar.I);
            return;
        }
        int i = zhcVar.A;
        String charSequence = zhcVar.m.toString();
        View.OnClickListener onClickListener = zhcVar.E;
        ib ibVar = (ib) zhcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i2 = ibVar.G;
        int i3 = ibVar.I;
        TextView textView = bbVar.b;
        textView.setTextColor(i3);
        int p1 = vxb.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(vxb.p1(0.6f, i3), mode));
        imageView2.setBackground(vxb.W(0, vxb.p1(0.15f, i3), bm.M(4.0f), bm.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(vxb.p1(0.1f, ibVar.I));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new bb(context);
    }
}
