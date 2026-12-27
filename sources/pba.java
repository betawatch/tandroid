// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pba implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uba b;

    public /* synthetic */ pba(uba ubaVar, byte b) {
        this.a = b;
        this.b = ubaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uba ubaVar = this.b;
        switch (b) {
            case 0:
                ubaVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                ubaVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
