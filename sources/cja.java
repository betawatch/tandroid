// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eja b;

    public /* synthetic */ cja(eja ejaVar, byte b) {
        this.a = b;
        this.b = ejaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eja ejaVar = this.b;
        switch (b) {
            case 0:
                ejaVar.j0();
                break;
            case 1:
                ejaVar.presentFragment(new SessionsActivity(0));
                break;
            case 2:
                ArrayList h0 = ejaVar.h0();
                if (!h0.isEmpty() && ejaVar.getParentActivity() != null) {
                    int size = h0.size();
                    CharSequence[] charSequenceArr = new CharSequence[size];
                    for (int i = 0; i < size; i++) {
                        w8d f = yhf.h(((Integer) h0.get(i)).intValue()).f();
                        charSequenceArr[i] = f != null ? hif.r(f) : "";
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ejaVar.getParentActivity());
                    String M0 = md6.M0(2131744822, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    alertDialog$Builder.e(charSequenceArr, new bj((Object) ejaVar, h0, (byte) 14));
                    ejaVar.showDialog(bfVar);
                    break;
                }
                break;
            case 3:
                if (ejaVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ejaVar.getParentActivity());
                    String M02 = md6.M0(2131748349, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    bfVar2.X = md6.M0(2131754035, null);
                    alertDialog$Builder2.j(md6.M0(2131748349, null), new mr9(ejaVar, (byte) 12));
                    alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                    ejaVar.showDialog(bfVar2);
                    TextView textView = (TextView) bfVar2.d(-1);
                    if (textView != null) {
                        textView.setTextColor(eve.v0(null, eve.k7, false));
                        break;
                    }
                }
                break;
            default:
                ejaVar.h = false;
                e61 e61Var = ejaVar.d;
                if (e61Var != null) {
                    e61Var.setLoading(false);
                    break;
                }
                break;
        }
    }
}
