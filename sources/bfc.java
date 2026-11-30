// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bfc extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new bfc());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        cfc cfcVar = (cfc) view;
        int i = accVar.k;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        boolean z2 = accVar.r;
        boolean z3 = accVar.s;
        int i2 = accVar.A;
        TextView textView = cfcVar.e;
        cfcVar.h = z2;
        cfcVar.n = z3;
        cfcVar.b.setImageResource(i);
        ImageView imageView = cfcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        cfcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = hl.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        cfcVar.c.setPadding(0, M, 0, M);
        cfcVar.updateColors();
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new cfc(context, trbVar);
    }
}
