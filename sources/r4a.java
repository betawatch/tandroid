// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class r4a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w4a b;

    public /* synthetic */ r4a(w4a w4aVar, byte b) {
        this.a = b;
        this.b = w4aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        w4a w4aVar = this.b;
        switch (b) {
            case 0:
                w4aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                w4aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
