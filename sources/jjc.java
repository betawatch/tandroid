// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jjc extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new jjc());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        kjc kjcVar = (kjc) view;
        int i = ggcVar.k;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        boolean z2 = ggcVar.r;
        boolean z3 = ggcVar.s;
        int i2 = ggcVar.A;
        TextView textView = kjcVar.e;
        kjcVar.h = z2;
        kjcVar.n = z3;
        kjcVar.b.setImageResource(i);
        ImageView imageView = kjcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        kjcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = am.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        kjcVar.c.setPadding(0, M, 0, M);
        kjcVar.updateColors();
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new kjc(context, ewbVar);
    }
}
