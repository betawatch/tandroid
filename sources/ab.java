// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ab extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ab());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        bb bbVar = (bb) view;
        if (zqcVar.H == null) {
            bbVar.setAsShowMore((ib) zqcVar.I);
            return;
        }
        int i = zqcVar.A;
        String charSequence = zqcVar.m.toString();
        View.OnClickListener onClickListener = zqcVar.E;
        ib ibVar = (ib) zqcVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i2 = ibVar.J;
        int i3 = ibVar.L;
        TextView textView = bbVar.b;
        textView.setTextColor(i3);
        int p1 = j6c.p1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(j6c.p1(0.6f, i3), mode));
        imageView2.setBackground(j6c.W(0, j6c.p1(0.15f, i3), cm.M(4.0f), cm.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(j6c.p1(0.1f, ibVar.L));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new bb(context);
    }
}
