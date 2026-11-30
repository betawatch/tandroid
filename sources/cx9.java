// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx9 b;

    public /* synthetic */ cx9(hx9 hx9Var, byte b) {
        this.a = b;
        this.b = hx9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hx9 hx9Var = this.b;
        switch (b) {
            case 0:
                hx9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                hx9Var.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
