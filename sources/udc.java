// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class udc extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new udc());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        vdc vdcVar = (vdc) view;
        int i = tacVar.k;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        boolean z2 = tacVar.r;
        boolean z3 = tacVar.s;
        int i2 = tacVar.A;
        TextView textView = vdcVar.e;
        vdcVar.h = z2;
        vdcVar.n = z3;
        vdcVar.b.setImageResource(i);
        ImageView imageView = vdcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        vdcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = gl.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        vdcVar.c.setPadding(0, M, 0, M);
        vdcVar.updateColors();
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new vdc(context, kqbVar);
    }
}
