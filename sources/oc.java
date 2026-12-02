// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class oc implements AdapterView.OnItemClickListener {
    public final /* synthetic */ sc a;
    public final /* synthetic */ pc b;

    public oc(pc pcVar, sc scVar) {
        this.b = pcVar;
        this.a = scVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        pc pcVar = this.b;
        DialogInterface.OnClickListener onClickListener = pcVar.j;
        sc scVar = this.a;
        onClickListener.onClick(scVar.b, i);
        if (pcVar.l) {
            return;
        }
        scVar.b.dismiss();
    }
}
