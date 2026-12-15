// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m3a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r3a b;

    public /* synthetic */ m3a(r3a r3aVar, byte b) {
        this.a = b;
        this.b = r3aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        r3a r3aVar = this.b;
        switch (b) {
            case 0:
                r3aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                r3aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
