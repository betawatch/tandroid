// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q3a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3a b;

    public /* synthetic */ q3a(v3a v3aVar, byte b) {
        this.a = b;
        this.b = v3aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        v3a v3aVar = this.b;
        switch (b) {
            case 0:
                v3aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                v3aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
