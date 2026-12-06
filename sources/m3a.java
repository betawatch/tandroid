// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m3a implements TextView.OnEditorActionListener {
    public final /* synthetic */ l3a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ TLRPC.Reaction c;
    public final /* synthetic */ wd[] d;
    public final /* synthetic */ View e;

    public m3a(l3a l3aVar, int i, TLRPC.Reaction reaction, wd[] wdVarArr, View view) {
        this.a = l3aVar;
        this.b = i;
        this.c = reaction;
        this.d = wdVarArr;
        this.e = view;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        l3a l3aVar = this.a;
        String obj = l3aVar.getText().toString();
        if (obj.length() > 12) {
            ul.B3(l3aVar);
            return true;
        }
        qh7.s1(this.b).x4(wb9.d(this.c), obj);
        wd[] wdVarArr = this.d;
        wd wdVar = wdVarArr[0];
        if (wdVar != null) {
            wdVar.dismiss();
        }
        if (wdVarArr[0] == r3a.I) {
            r3a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}
