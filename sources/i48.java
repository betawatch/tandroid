// default package

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.util.SparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i48 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ l48 b;

    public i48(l48 l48Var, Context context) {
        this.b = l48Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        z2b z2bVar;
        l48 l48Var = this.b;
        f6c f6cVar = l48Var.f;
        SparseArray sparseArray = l48Var.M;
        if (i == -1) {
            z2bVar = ((e) l48Var).simpleActionBar;
            if (z2bVar.K()) {
                l48Var.k0();
                return;
            } else {
                l48Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, l48Var.getParentActivity());
            String G = on6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = G;
            eeVar.X = cm.V2(on6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(on6.M0(2131752564, null), new tr7((byte) 12));
            alertDialog$Builder.j(on6.M0(2131751557, null), new vw6(this, (byte) 23));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, f6cVar);
                return;
            }
            return;
        }
        if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, (Class<?>) LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                j48 j48Var = (j48) sparseArray.valueAt(0);
                i3 = ((e) l48Var).currentAccount;
                Uri a = j48Var.a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    j48 j48Var2 = (j48) sparseArray.valueAt(i4);
                    i2 = ((e) l48Var).currentAccount;
                    Uri a2 = j48Var2.a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            l48Var.k0();
            l48Var.p0();
            l48Var.e.f();
        }
    }
}
