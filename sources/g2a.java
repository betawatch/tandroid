// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g2a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l2a b;

    public /* synthetic */ g2a(l2a l2aVar, byte b) {
        this.a = b;
        this.b = l2aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        l2a l2aVar = this.b;
        switch (b) {
            case 0:
                l2aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                l2aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
