// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class be implements AdapterView.OnItemClickListener {
    public final /* synthetic */ fe a;
    public final /* synthetic */ ce b;

    public be(ce ceVar, fe feVar) {
        this.b = ceVar;
        this.a = feVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ce ceVar = this.b;
        DialogInterface.OnClickListener onClickListener = ceVar.j;
        fe feVar = this.a;
        onClickListener.onClick(feVar.b, i);
        if (ceVar.l) {
            return;
        }
        feVar.b.dismiss();
    }
}
