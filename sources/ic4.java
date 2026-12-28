// default package

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ic4 {
    public static volatile ic4[] g = new ic4[4];
    public static final Object[] h = new Object[4];
    public static ze i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final wy3 e = new wy3((Object) this, (byte) 19);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public ic4(int i2) {
        this.a = i2;
    }

    public static ic4 b(int i2) {
        ic4 ic4Var;
        ic4 ic4Var2 = g[i2];
        if (ic4Var2 != null) {
            return ic4Var2;
        }
        synchronized (h[i2]) {
            ic4Var = g[i2];
            if (ic4Var == null) {
                ic4[] ic4VarArr = g;
                ic4 ic4Var3 = new ic4(i2);
                ic4VarArr[i2] = ic4Var3;
                ic4Var = ic4Var3;
            }
        }
        return ic4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(xa7 xa7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        axd axdVar;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            axd axdVar2 = new axd();
            axdVar2.peer = gj7.w1(this.a).n1(xa7.E0(xa7Var.k));
            axdVar2.msg_id = xa7Var.j1();
            axdVar2.text = tL_textWithEntities;
            axdVar = axdVar2;
        } else {
            if (z) {
                return;
            }
            fwd fwdVar = new fwd();
            fwdVar.peer = gj7.w1(this.a).n1(xa7.E0(xa7Var.k));
            fwdVar.msg_id = xa7Var.j1();
            axdVar = fwdVar;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        ze zeVar = new ze(3, null, context);
        zeVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(axdVar, new ik1((Object) this, (Object) tL_textWithEntities, z, (Object) zeVar, (byte) 6));
    }

    public final void c(Activity activity, wie wieVar, xa7 xa7Var) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e R = LaunchActivity.R();
        Activity X = nm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof zua) && ((zua) R.getFragmentView()).J() > nm.M(20.0f);
        ze[] zeVarArr = new ze[1];
        AlertDialog$Builder efVar = z ? new ef(0, wieVar, activity) : new AlertDialog$Builder(0, wieVar, activity);
        TextView[] textViewArr = new TextView[1];
        boolean z2 = xa7Var == null || (message = xa7Var.k) == null || message.factcheck == null;
        String M0 = ki6.M0(2131750775, null);
        ze zeVar = efVar.a;
        zeVar.V = M0;
        int i2 = this.a;
        int f = gj7.w1(i2).r4.m3.f();
        final ec4 ec4Var = new ec4(activity, wieVar, f, wieVar);
        ec4Var.v0 = true;
        boolean z3 = z2;
        ec4Var.setOnEditorActionListener(new fc4(this, ec4Var, f, xa7Var, z3, zeVarArr, currentFocus));
        sy6.e0(i2).P(nm.H0(), true);
        ec4Var.setTextSize(1, 18.0f);
        cke.X(ec4Var, aje.d5, wieVar);
        cke.l(ec4Var, 34, aje.Gi, wieVar);
        ec4Var.setHintText(ki6.M0(2131750772, null));
        ec4Var.setFocusable(true);
        ec4Var.setInputType(147457);
        cke.F(ec4Var, aje.e6, aje.f6, aje.j7, wieVar);
        ec4Var.setImeOptions(6);
        ec4Var.setBackgroundDrawable(null);
        ec4Var.setPadding(0, nm.M(6.0f), 0, nm.M(6.0f));
        g0c V0 = xa7Var.V0();
        if (V0 != null && (tL_textWithEntities = V0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            xa7.b(valueOf, V0.text.entities, false, true, false, false, 0);
            ec4Var.setText(valueOf);
        }
        ec4Var.addTextChangedListener(new gc4(f, ec4Var, textViewArr, V0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(ec4Var, nqh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        efVar.b();
        efVar.n(linearLayout);
        zeVar.a = nm.M(292.0f);
        efVar.j(ki6.M0(2131751277, null), new uv1(this, ec4Var, f, xa7Var, z3));
        efVar.g(ki6.M0(2131752532, "Cancel"), new as3((byte) 25));
        if (z) {
            i = zeVar;
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new z51(currentFocus, b));
            i.setOnShowListener(new DialogInterface.OnShowListener() { // from class: dc4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    ec4 ec4Var2 = ec4Var;
                    switch (b3) {
                        case 0:
                            ec4Var2.requestFocus();
                            nm.J3(ec4Var2);
                            break;
                        default:
                            ec4Var2.requestFocus();
                            nm.J3(ec4Var2);
                            break;
                    }
                }
            });
            i.r(250L);
        } else {
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new n1(ec4Var, (byte) 21));
            zeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: dc4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    ec4 ec4Var2 = ec4Var;
                    switch (b3) {
                        case 0:
                            ec4Var2.requestFocus();
                            nm.J3(ec4Var2);
                            break;
                        default:
                            ec4Var2.requestFocus();
                            nm.J3(ec4Var2);
                            break;
                    }
                }
            });
            zeVarArr[0].show();
        }
        ze zeVar2 = zeVarArr[0];
        zeVar2.n0 = false;
        View d = zeVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        ec4Var.setSelection(ec4Var.getText().length());
    }
}
