// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu9 b;

    public /* synthetic */ lu9(qu9 qu9Var, byte b) {
        this.a = b;
        this.b = qu9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qu9 qu9Var = this.b;
        switch (b) {
            case 0:
                qu9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                qu9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
