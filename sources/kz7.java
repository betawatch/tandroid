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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kz7 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ nz7 b;

    public kz7(nz7 nz7Var, Context context) {
        this.b = nz7Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        dxa dxaVar;
        nz7 nz7Var = this.b;
        k0c k0cVar = nz7Var.f;
        SparseArray sparseArray = nz7Var.J;
        if (i == -1) {
            dxaVar = ((e) nz7Var).simpleActionBar;
            if (dxaVar.L()) {
                nz7Var.d0();
                return;
            } else {
                nz7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, nz7Var.getParentActivity());
            String G = wi6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            de deVar = alertDialog$Builder.a;
            deVar.S = G;
            deVar.U = bm.W2(wi6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(wi6.M0(2131752564, null), new ut7((byte) 7));
            alertDialog$Builder.j(wi6.M0(2131751554, null), new rq6(this, (byte) 24));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, k0cVar);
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
                lz7 lz7Var = (lz7) sparseArray.valueAt(0);
                i3 = ((e) nz7Var).currentAccount;
                Uri a = lz7Var.a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    lz7 lz7Var2 = (lz7) sparseArray.valueAt(i4);
                    i2 = ((e) nz7Var).currentAccount;
                    Uri a2 = lz7Var2.a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            nz7Var.d0();
            nz7Var.i0();
            nz7Var.e.f();
        }
    }
}
