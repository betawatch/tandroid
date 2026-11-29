// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pd implements AdapterView.OnItemClickListener {
    public final /* synthetic */ td a;
    public final /* synthetic */ qd b;

    public pd(qd qdVar, td tdVar) {
        this.b = qdVar;
        this.a = tdVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        qd qdVar = this.b;
        DialogInterface.OnClickListener onClickListener = qdVar.j;
        td tdVar = this.a;
        onClickListener.onClick(tdVar.b, i);
        if (qdVar.l) {
            return;
        }
        tdVar.b.dismiss();
    }
}
