// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class d4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e4b b;

    public /* synthetic */ d4b(e4b e4bVar, byte b) {
        this.a = b;
        this.b = e4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e4b e4bVar = this.b;
        switch (b) {
            case 0:
                e4bVar.k0();
                break;
            case 1:
                e4bVar.presentFragment(new SessionsActivity(0));
                break;
            case 2:
                ArrayList i0 = e4bVar.i0();
                if (!i0.isEmpty() && e4bVar.getParentActivity() != null) {
                    int size = i0.size();
                    CharSequence[] charSequenceArr = new CharSequence[size];
                    for (int i = 0; i < size; i++) {
                        TLRPC.User f = hwc.h(((Integer) i0.get(i)).intValue()).f();
                        charSequenceArr[i] = f != null ? uwc.r(f) : "";
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(e4bVar.getParentActivity());
                    String M0 = xo6.M0(2131744852, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    alertDialog$Builder.e(charSequenceArr, new jj((Object) e4bVar, i0, (byte) 14));
                    e4bVar.showDialog(efVar);
                    break;
                }
                break;
            case 3:
                if (e4bVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(e4bVar.getParentActivity());
                    String M02 = xo6.M0(2131748379, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    efVar2.X = xo6.M0(2131754035, null);
                    alertDialog$Builder2.j(xo6.M0(2131748379, null), new wka(e4bVar, (byte) 7));
                    alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                    e4bVar.showDialog(efVar2);
                    TextView textView = (TextView) efVar2.d(-1);
                    if (textView != null) {
                        textView.setTextColor(l8c.v0(null, l8c.k7, false));
                        break;
                    }
                }
                break;
            default:
                e4bVar.h = false;
                f81 f81Var = e4bVar.d;
                if (f81Var != null) {
                    f81Var.setLoading(false);
                    break;
                }
                break;
        }
    }
}
