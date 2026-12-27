// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
