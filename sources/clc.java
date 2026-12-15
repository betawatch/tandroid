// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class clc extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new clc());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        dlc dlcVar = (dlc) view;
        int i = zhcVar.k;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        boolean z2 = zhcVar.r;
        boolean z3 = zhcVar.s;
        int i2 = zhcVar.A;
        TextView textView = dlcVar.e;
        dlcVar.h = z2;
        dlcVar.n = z3;
        dlcVar.b.setImageResource(i);
        ImageView imageView = dlcVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        dlcVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = bm.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        dlcVar.c.setPadding(0, M, 0, M);
        dlcVar.updateColors();
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new dlc(context, rxbVar);
    }
}
