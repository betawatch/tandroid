// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
