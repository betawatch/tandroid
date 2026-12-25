// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dvc extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new dvc());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        evc evcVar = (evc) view;
        int i = yrcVar.k;
        CharSequence charSequence = yrcVar.m;
        CharSequence charSequence2 = yrcVar.n;
        boolean z2 = yrcVar.r;
        boolean z3 = yrcVar.s;
        int i2 = yrcVar.A;
        TextView textView = evcVar.e;
        evcVar.h = z2;
        evcVar.n = z3;
        evcVar.b.setImageResource(i);
        ImageView imageView = evcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        evcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = cn.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        evcVar.c.setPadding(0, M, 0, M);
        evcVar.updateColors();
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new evc(context, z6cVar);
    }
}
