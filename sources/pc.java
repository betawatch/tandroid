// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pc implements AdapterView.OnItemClickListener {
    public final /* synthetic */ tc a;
    public final /* synthetic */ qc b;

    public pc(qc qcVar, tc tcVar) {
        this.b = qcVar;
        this.a = tcVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        qc qcVar = this.b;
        DialogInterface.OnClickListener onClickListener = qcVar.j;
        tc tcVar = this.a;
        onClickListener.onClick(tcVar.b, i);
        if (qcVar.l) {
            return;
        }
        tcVar.b.dismiss();
    }
}
