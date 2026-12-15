// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s3a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3a b;

    public /* synthetic */ s3a(x3a x3aVar, byte b) {
        this.a = b;
        this.b = x3aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        x3a x3aVar = this.b;
        switch (b) {
            case 0:
                x3aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                x3aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
