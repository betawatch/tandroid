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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e58 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ h58 b;

    public e58(h58 h58Var, Context context) {
        this.b = h58Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        o3b o3bVar;
        h58 h58Var = this.b;
        bqd bqdVar = h58Var.f;
        SparseArray sparseArray = h58Var.M;
        if (i == -1) {
            o3bVar = ((e) h58Var).simpleActionBar;
            if (o3bVar.M()) {
                h58Var.l0();
                return;
            } else {
                h58Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, h58Var.getParentActivity());
            String G = oo6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = G;
            dfVar.X = an.X2(oo6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(oo6.M0(2131752532, null), new ns7((byte) 12));
            alertDialog$Builder.j(oo6.M0(2131751521, null), new as6(this, (byte) 26));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, bqdVar);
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
                f58 f58Var = (f58) sparseArray.valueAt(0);
                i3 = ((e) h58Var).currentAccount;
                Uri a = f58Var.a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, (Class<?>) LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    f58 f58Var2 = (f58) sparseArray.valueAt(i4);
                    i2 = ((e) h58Var).currentAccount;
                    Uri a2 = f58Var2.a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            h58Var.l0();
            h58Var.q0();
            h58Var.e.f();
        }
    }
}
