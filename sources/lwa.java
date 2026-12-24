// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwa b;

    public /* synthetic */ lwa(mwa mwaVar, byte b) {
        this.a = b;
        this.b = mwaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mwa mwaVar = this.b;
        switch (b) {
            case 0:
                mwaVar.d0();
                break;
            case 1:
                mwaVar.presentFragment(new SessionsActivity(0));
                break;
            case 2:
                ArrayList b0 = mwaVar.b0();
                if (!b0.isEmpty() && mwaVar.getParentActivity() != null) {
                    int size = b0.size();
                    CharSequence[] charSequenceArr = new CharSequence[size];
                    for (int i = 0; i < size; i++) {
                        TLRPC.User f = znc.h(((Integer) b0.get(i)).intValue()).f();
                        charSequenceArr[i] = f != null ? moc.r(f) : "";
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mwaVar.getParentActivity());
                    String M0 = wi6.M0(2131744883, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    alertDialog$Builder.e(charSequenceArr, new ii((Object) mwaVar, b0, (byte) 14));
                    mwaVar.showDialog(deVar);
                    break;
                }
                break;
            case 3:
                if (mwaVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mwaVar.getParentActivity());
                    String M02 = wi6.M0(2131748412, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    deVar2.U = wi6.M0(2131754067, null);
                    alertDialog$Builder2.j(wi6.M0(2131748412, null), new eea(mwaVar, (byte) 5));
                    alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                    mwaVar.showDialog(deVar2);
                    TextView textView = (TextView) deVar2.d(-1);
                    if (textView != null) {
                        textView.setTextColor(p0c.v0(null, p0c.k7, false));
                        break;
                    }
                }
                break;
            default:
                mwaVar.h = false;
                l61 l61Var = mwaVar.d;
                if (l61Var != null) {
                    l61Var.setLoading(false);
                    break;
                }
                break;
        }
    }
}
