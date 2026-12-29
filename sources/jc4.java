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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jc4 {
    public static volatile jc4[] g = new jc4[4];
    public static final Object[] h = new Object[4];
    public static ze i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final xy3 e = new xy3((Object) this, (byte) 19);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public jc4(int i2) {
        this.a = i2;
    }

    public static jc4 b(int i2) {
        jc4 jc4Var;
        jc4 jc4Var2 = g[i2];
        if (jc4Var2 != null) {
            return jc4Var2;
        }
        synchronized (h[i2]) {
            jc4Var = g[i2];
            if (jc4Var == null) {
                jc4[] jc4VarArr = g;
                jc4 jc4Var3 = new jc4(i2);
                jc4VarArr[i2] = jc4Var3;
                jc4Var = jc4Var3;
            }
        }
        return jc4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(dc7 dc7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        vzd vzdVar;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            vzd vzdVar2 = new vzd();
            vzdVar2.peer = mk7.w1(this.a).n1(dc7.E0(dc7Var.k));
            vzdVar2.msg_id = dc7Var.j1();
            vzdVar2.text = tL_textWithEntities;
            vzdVar = vzdVar2;
        } else {
            if (z) {
                return;
            }
            azd azdVar = new azd();
            azdVar.peer = mk7.w1(this.a).n1(dc7.E0(dc7Var.k));
            azdVar.msg_id = dc7Var.j1();
            vzdVar = azdVar;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        ze zeVar = new ze(3, null, context);
        zeVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(vzdVar, new jk1((Object) this, (Object) tL_textWithEntities, z, (Object) zeVar, (byte) 6));
    }

    public final void c(Activity activity, ule uleVar, dc7 dc7Var) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e R = LaunchActivity.R();
        Activity X = nm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof uwa) && ((uwa) R.getFragmentView()).J() > nm.M(20.0f);
        ze[] zeVarArr = new ze[1];
        AlertDialog$Builder efVar = z ? new ef(0, uleVar, activity) : new AlertDialog$Builder(0, uleVar, activity);
        TextView[] textViewArr = new TextView[1];
        boolean z2 = dc7Var == null || (message = dc7Var.k) == null || message.factcheck == null;
        String M0 = fj6.M0(2131750775, null);
        ze zeVar = efVar.a;
        zeVar.V = M0;
        int i2 = this.a;
        int f = mk7.w1(i2).r4.o3.f();
        final fc4 fc4Var = new fc4(activity, uleVar, f, uleVar);
        fc4Var.v0 = true;
        boolean z3 = z2;
        fc4Var.setOnEditorActionListener(new gc4(this, fc4Var, f, dc7Var, z3, zeVarArr, currentFocus));
        zz6.e0(i2).P(nm.H0(), true);
        fc4Var.setTextSize(1, 18.0f);
        ane.X(fc4Var, yle.d5, uleVar);
        ane.l(fc4Var, 34, yle.Gi, uleVar);
        fc4Var.setHintText(fj6.M0(2131750772, null));
        fc4Var.setFocusable(true);
        fc4Var.setInputType(147457);
        ane.F(fc4Var, yle.e6, yle.f6, yle.j7, uleVar);
        fc4Var.setImeOptions(6);
        fc4Var.setBackgroundDrawable(null);
        fc4Var.setPadding(0, nm.M(6.0f), 0, nm.M(6.0f));
        x2c V0 = dc7Var.V0();
        if (V0 != null && (tL_textWithEntities = V0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            dc7.b(valueOf, V0.text.entities, false, true, false, false, 0);
            fc4Var.setText(valueOf);
        }
        fc4Var.addTextChangedListener(new hc4(f, fc4Var, textViewArr, V0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(fc4Var, euh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        efVar.b();
        efVar.n(linearLayout);
        zeVar.a = nm.M(292.0f);
        efVar.j(fj6.M0(2131751277, null), new uv1(this, fc4Var, f, dc7Var, z3));
        efVar.g(fj6.M0(2131752532, "Cancel"), new bs3((byte) 24));
        if (z) {
            i = zeVar;
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new a61(currentFocus, b));
            i.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ec4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    fc4 fc4Var2 = fc4Var;
                    switch (b3) {
                        case 0:
                            fc4Var2.requestFocus();
                            nm.J3(fc4Var2);
                            break;
                        default:
                            fc4Var2.requestFocus();
                            nm.J3(fc4Var2);
                            break;
                    }
                }
            });
            i.r(250L);
        } else {
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new n1(fc4Var, (byte) 21));
            zeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: ec4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    fc4 fc4Var2 = fc4Var;
                    switch (b3) {
                        case 0:
                            fc4Var2.requestFocus();
                            nm.J3(fc4Var2);
                            break;
                        default:
                            fc4Var2.requestFocus();
                            nm.J3(fc4Var2);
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
        fc4Var.setSelection(fc4Var.getText().length());
    }
}
