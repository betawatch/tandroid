// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy9 b;

    public /* synthetic */ jy9(oy9 oy9Var, byte b) {
        this.a = b;
        this.b = oy9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        oy9 oy9Var = this.b;
        switch (b) {
            case 0:
                oy9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                oy9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
