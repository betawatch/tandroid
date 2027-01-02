// default package

import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ra2 extends ClickableSpan {
    public final w8d a;
    public final /* synthetic */ sa2 b;

    public ra2(sa2 sa2Var, w8d w8dVar) {
        this.b = sa2Var;
        this.a = w8dVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        nb2 nb2Var = this.b.a;
        gb2 gb2Var = nb2Var.Eb;
        if (gb2Var != null) {
            gb2Var.F2(nb2Var, this.a, 0.0f, 0.0f);
        }
    }
}
