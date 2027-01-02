// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ab extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new ab());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        bb bbVar = (bb) view;
        if (zefVar.H == null) {
            bbVar.setAsShowMore((ib) zefVar.I);
            return;
        }
        int i = zefVar.A;
        String charSequence = zefVar.m.toString();
        View.OnClickListener onClickListener = zefVar.E;
        ib ibVar = (ib) zefVar.I;
        ImageView imageView = bbVar.a;
        imageView.setVisibility(0);
        int i2 = ibVar.J;
        int i3 = ibVar.L;
        TextView textView = bbVar.b;
        textView.setTextColor(i3);
        int q1 = eve.q1(0.6f, i3);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(q1, mode));
        ImageView imageView2 = bbVar.c;
        imageView2.setColorFilter(new PorterDuffColorFilter(eve.q1(0.6f, i3), mode));
        imageView2.setBackground(eve.X(0, eve.q1(0.15f, i3), pm.M(4.0f), pm.M(4.0f)));
        imageView.setImageResource(i == 0 ? R.drawable.msg_clear_recent : R.drawable.msg_search);
        textView.setText(charSequence);
        imageView2.setOnClickListener(onClickListener);
        bbVar.d.setColor(eve.q1(0.1f, ibVar.L));
        bbVar.e = z;
        bbVar.setWillNotDraw(!z);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new bb(context);
    }
}
