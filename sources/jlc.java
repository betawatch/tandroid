// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jlc extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new jlc());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        klc klcVar = (klc) view;
        int i = gicVar.k;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        boolean z2 = gicVar.r;
        boolean z3 = gicVar.s;
        int i2 = gicVar.A;
        TextView textView = klcVar.e;
        klcVar.h = z2;
        klcVar.n = z3;
        klcVar.b.setImageResource(i);
        ImageView imageView = klcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        klcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = bm.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        klcVar.c.setPadding(0, M, 0, M);
        klcVar.updateColors();
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new klc(context, yxbVar);
    }
}
