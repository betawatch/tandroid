// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
