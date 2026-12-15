// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p3a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3a b;

    public /* synthetic */ p3a(u3a u3aVar, byte b) {
        this.a = b;
        this.b = u3aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        u3a u3aVar = this.b;
        switch (b) {
            case 0:
                u3aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            default:
                u3aVar.f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
        }
    }
}
