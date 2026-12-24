// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ab extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new ab());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        bb bbVar = (bb) view;
        if (ykcVar.H == null) {
            bbVar.setAsShowMore((ib) ykcVar.I);
            return;
        }
        int i = ykcVar.A;
        String charSequence = ykcVar.m.toString();
        View.OnClickListener onClickListener = ykcVar.E;
        ib ibVar = (ib) ykcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i2 = ibVar.G;
        int i3 = ibVar.I;
        TextView textView = bbVar.b;
        textView.setTextColor(i3);
        int p1 = p0c.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(p0c.p1(0.6f, i3), mode));
        imageView2.setBackground(p0c.X(0, p0c.p1(0.15f, i3), bm.M(4.0f), bm.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(p0c.p1(0.1f, ibVar.I));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new bb(context);
    }
}
