// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class euc extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new euc());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        fuc fucVar = (fuc) view;
        int i = zqcVar.k;
        CharSequence charSequence = zqcVar.m;
        CharSequence charSequence2 = zqcVar.n;
        boolean z2 = zqcVar.r;
        boolean z3 = zqcVar.s;
        int i2 = zqcVar.A;
        TextView textView = fucVar.e;
        fucVar.h = z2;
        fucVar.n = z3;
        fucVar.b.setImageResource(i);
        ImageView imageView = fucVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        fucVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = cm.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        fucVar.c.setPadding(0, M, 0, M);
        fucVar.updateColors();
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new fuc(context, f6cVar);
    }
}
