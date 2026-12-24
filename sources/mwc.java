// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mwc extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new mwc());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        nwc nwcVar = (nwc) view;
        int i = htcVar.k;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        boolean z2 = htcVar.r;
        boolean z3 = htcVar.s;
        int i2 = htcVar.A;
        TextView textView = nwcVar.e;
        nwcVar.h = z2;
        nwcVar.n = z3;
        nwcVar.b.setImageResource(i);
        ImageView imageView = nwcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        nwcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = cn.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        nwcVar.c.setPadding(0, M, 0, M);
        nwcVar.updateColors();
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new nwc(context, h8cVar);
    }
}
