// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ad implements AdapterView.OnItemClickListener {
    public final /* synthetic */ ed a;
    public final /* synthetic */ bd b;

    public ad(bd bdVar, ed edVar) {
        this.b = bdVar;
        this.a = edVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        bd bdVar = this.b;
        DialogInterface.OnClickListener onClickListener = bdVar.j;
        ed edVar = this.a;
        onClickListener.onClick(edVar.b, i);
        if (bdVar.l) {
            return;
        }
        edVar.b.dismiss();
    }
}
