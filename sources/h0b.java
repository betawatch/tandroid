// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class h0b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;

    public /* synthetic */ h0b(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.b2.setLoading(false);
                break;
            default:
                m2bVar.b2.setLoading(false);
                break;
        }
    }
}
