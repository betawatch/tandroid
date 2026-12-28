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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class my7 extends c6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ py7 b;

    public my7(py7 py7Var, Context context) {
        this.b = py7Var;
        this.a = context;
    }

    @Override // c6
    public final void b(int i) {
        int i2;
        int i3;
        mta mtaVar;
        py7 py7Var = this.b;
        wie wieVar = py7Var.f;
        SparseArray sparseArray = py7Var.M;
        if (i == -1) {
            mtaVar = ((e) py7Var).simpleActionBar;
            if (mtaVar.N()) {
                py7Var.l0();
                return;
            } else {
                py7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, py7Var.getParentActivity());
            String G = ki6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = G;
            zeVar.X = nm.X2(ki6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(ki6.M0(2131752532, null), new yl7((byte) 12));
            alertDialog$Builder.j(ki6.M0(2131751521, null), new vl6(this, (byte) 26));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, wieVar);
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
                ny7 ny7Var = (ny7) sparseArray.valueAt(0);
                i3 = ((e) py7Var).currentAccount;
                Uri a = ny7Var.a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    ny7 ny7Var2 = (ny7) sparseArray.valueAt(i4);
                    i2 = ((e) py7Var).currentAccount;
                    Uri a2 = ny7Var2.a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            py7Var.l0();
            py7Var.q0();
            py7Var.e.f();
        }
    }
}
