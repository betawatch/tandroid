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
import org.telegram.tlgen.TLMethod_messages_deleteFactCheck;
import org.telegram.tlgen.TLMethod_messages_editFactCheck;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dg4 {
    public static volatile dg4[] g = new dg4[4];
    public static final Object[] h = new Object[4];
    public static ef i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final b24 e = new b24((Object) this, (byte) 19);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public dg4(int i2) {
        this.a = i2;
    }

    public static dg4 b(int i2) {
        dg4 dg4Var;
        dg4 dg4Var2 = g[i2];
        if (dg4Var2 != null) {
            return dg4Var2;
        }
        synchronized (h[i2]) {
            dg4Var = g[i2];
            if (dg4Var == null) {
                dg4[] dg4VarArr = g;
                dg4 dg4Var3 = new dg4(i2);
                dg4VarArr[i2] = dg4Var3;
                dg4Var = dg4Var3;
            }
        }
        return dg4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(qh7 qh7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLMethod_messages_editFactCheck tLMethod_messages_editFactCheck;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            TLMethod_messages_editFactCheck tLMethod_messages_editFactCheck2 = new TLMethod_messages_editFactCheck();
            tLMethod_messages_editFactCheck2.peer = cq7.w1(this.a).n1(qh7.E0(qh7Var.k));
            tLMethod_messages_editFactCheck2.msg_id = qh7Var.i1();
            tLMethod_messages_editFactCheck2.text = tL_textWithEntities;
            tLMethod_messages_editFactCheck = tLMethod_messages_editFactCheck2;
        } else {
            if (z) {
                return;
            }
            TLMethod_messages_deleteFactCheck tLMethod_messages_deleteFactCheck = new TLMethod_messages_deleteFactCheck();
            tLMethod_messages_deleteFactCheck.peer = cq7.w1(this.a).n1(qh7.E0(qh7Var.k));
            tLMethod_messages_deleteFactCheck.msg_id = qh7Var.i1();
            tLMethod_messages_editFactCheck = tLMethod_messages_deleteFactCheck;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        ef efVar = new ef(3, null, context);
        efVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_editFactCheck, new xl1((Object) this, (Object) tL_textWithEntities, z, (Object) efVar, (byte) 6));
    }

    public final void c(Activity activity, z6c z6cVar, qh7 qh7Var) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e R = LaunchActivity.R();
        Activity X = cn.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof j5b) && ((j5b) R.getFragmentView()).J() > cn.M(20.0f);
        ef[] efVarArr = new ef[1];
        AlertDialog$Builder kfVar = z ? new kf(0, z6cVar, activity) : new AlertDialog$Builder(0, z6cVar, activity);
        TextView[] textViewArr = new TextView[1];
        boolean z2 = qh7Var == null || (message = qh7Var.k) == null || message.factcheck == null;
        String M0 = uo6.M0(2131750775, null);
        ef efVar = kfVar.a;
        efVar.V = M0;
        int i2 = this.a;
        int f = cq7.w1(i2).r4.l3.f();
        final zf4 zf4Var = new zf4(activity, z6cVar, f, z6cVar);
        zf4Var.v0 = true;
        boolean z3 = z2;
        zf4Var.setOnEditorActionListener(new ag4(this, zf4Var, f, qh7Var, z3, efVarArr, currentFocus));
        i57.e0(i2).P(cn.H0(), true);
        zf4Var.setTextSize(1, 18.0f);
        f8c.X(zf4Var, d7c.d5, z6cVar);
        f8c.l(zf4Var, 34, d7c.Gi, z6cVar);
        zf4Var.setHintText(uo6.M0(2131750772, null));
        zf4Var.setFocusable(true);
        zf4Var.setInputType(147457);
        f8c.F(zf4Var, d7c.e6, d7c.f6, d7c.j7, z6cVar);
        zf4Var.setImeOptions(6);
        zf4Var.setBackgroundDrawable(null);
        zf4Var.setPadding(0, cn.M(6.0f), 0, cn.M(6.0f));
        TLRPC.TL_factCheck V0 = qh7Var.V0();
        if (V0 != null && (tL_textWithEntities = V0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            qh7.b(valueOf, V0.text.entities, false, true, false, false, 0);
            zf4Var.setText(valueOf);
        }
        zf4Var.addTextChangedListener(new bg4(f, zf4Var, textViewArr, V0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(zf4Var, eff.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        kfVar.b();
        kfVar.n(linearLayout);
        efVar.a = cn.M(292.0f);
        kfVar.j(uo6.M0(2131751277, null), new qx1(this, zf4Var, f, qh7Var, z3));
        kfVar.g(uo6.M0(2131752532, "Cancel"), new fv3((byte) 25));
        if (z) {
            i = efVar;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new g71(currentFocus, b));
            i.setOnShowListener(new DialogInterface.OnShowListener() { // from class: yf4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    zf4 zf4Var2 = zf4Var;
                    switch (b3) {
                        case 0:
                            zf4Var2.requestFocus();
                            cn.I3(zf4Var2);
                            break;
                        default:
                            zf4Var2.requestFocus();
                            cn.I3(zf4Var2);
                            break;
                    }
                }
            });
            i.r(250L);
        } else {
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new n1(zf4Var, (byte) 21));
            efVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: yf4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    zf4 zf4Var2 = zf4Var;
                    switch (b3) {
                        case 0:
                            zf4Var2.requestFocus();
                            cn.I3(zf4Var2);
                            break;
                        default:
                            zf4Var2.requestFocus();
                            cn.I3(zf4Var2);
                            break;
                    }
                }
            });
            efVarArr[0].show();
        }
        ef efVar2 = efVarArr[0];
        efVar2.n0 = false;
        View d = efVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        zf4Var.setSelection(zf4Var.getText().length());
    }
}
