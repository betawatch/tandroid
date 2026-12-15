// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nlc extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new nlc());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        olc olcVar = (olc) view;
        int i = kicVar.k;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        boolean z2 = kicVar.r;
        boolean z3 = kicVar.s;
        int i2 = kicVar.A;
        TextView textView = olcVar.e;
        olcVar.h = z2;
        olcVar.n = z3;
        olcVar.b.setImageResource(i);
        ImageView imageView = olcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        olcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = bm.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        olcVar.c.setPadding(0, M, 0, M);
        olcVar.updateColors();
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new olc(context, cybVar);
    }
}
