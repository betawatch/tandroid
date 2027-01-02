// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cif extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new cif());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        dif difVar = (dif) view;
        int i = zefVar.k;
        CharSequence charSequence = zefVar.m;
        CharSequence charSequence2 = zefVar.n;
        boolean z2 = zefVar.r;
        boolean z3 = zefVar.s;
        int i2 = zefVar.A;
        TextView textView = difVar.e;
        difVar.h = z2;
        difVar.n = z3;
        difVar.b.setImageResource(i);
        ImageView imageView = difVar.f;
        if (i2 != 0) {
            imageView.setVisibility(0);
            imageView.setImageResource(i2);
        } else {
            imageView.setVisibility(8);
        }
        difVar.d.setText(charSequence);
        textView.setText(charSequence2);
        textView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        int M = pm.M(TextUtils.isEmpty(charSequence2) ? 15.0f : 10.0f);
        difVar.c.setPadding(0, M, 0, M);
        difVar.updateColors();
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new dif(context, aveVar);
    }
}
