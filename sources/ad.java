// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
