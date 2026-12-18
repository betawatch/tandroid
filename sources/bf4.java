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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bf4 {
    public static volatile bf4[] g = new bf4[4];
    public static final Object[] h = new Object[4];
    public static ee i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final b24 e = new b24((Object) this, (byte) 14);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public bf4(int i2) {
        this.a = i2;
    }

    public static bf4 b(int i2) {
        bf4 bf4Var;
        bf4 bf4Var2 = g[i2];
        if (bf4Var2 != null) {
            return bf4Var2;
        }
        synchronized (h[i2]) {
            bf4Var = g[i2];
            if (bf4Var == null) {
                bf4[] bf4VarArr = g;
                bf4 bf4Var3 = new bf4(i2);
                bf4VarArr[i2] = bf4Var3;
                bf4Var = bf4Var3;
            }
        }
        return bf4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(ug7 ug7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = ep7.s1(this.a).j1(ug7.B0(ug7Var.k));
            tL_editFactCheck2.msg_id = ug7Var.f1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        } else {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = ep7.s1(this.a).j1(ug7.B0(ug7Var.k));
            tL_deleteFactCheck.msg_id = ug7Var.f1();
            tL_editFactCheck = tL_deleteFactCheck;
        }
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        ee eeVar = new ee(3, null, context);
        eeVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new al1((Object) this, (Object) tL_textWithEntities, z, (Object) eeVar, (byte) 6));
    }

    public final void c(Activity activity, f6c f6cVar, ug7 ug7Var) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = cm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof l4b) && ((l4b) Q.getFragmentView()).J() > cm.M(20.0f);
        ee[] eeVarArr = new ee[1];
        AlertDialog$Builder jeVar = z ? new je(0, f6cVar, activity) : new AlertDialog$Builder(0, f6cVar, activity);
        TextView[] textViewArr = new TextView[1];
        boolean z2 = ug7Var == null || (message = ug7Var.k) == null || message.factcheck == null;
        String M0 = on6.M0(2131750811, null);
        ee eeVar = jeVar.a;
        eeVar.V = M0;
        int i2 = this.a;
        int f = ep7.s1(i2).q4.g3.f();
        final xe4 xe4Var = new xe4(activity, f6cVar, f, f6cVar);
        xe4Var.v0 = true;
        boolean z3 = z2;
        xe4Var.setOnEditorActionListener(new ye4(this, xe4Var, f, ug7Var, z3, eeVarArr, currentFocus));
        l47.d0(i2).O(cm.G0(), true);
        xe4Var.setTextSize(1, 18.0f);
        m7c.X(xe4Var, j6c.d5, f6cVar);
        m7c.l(xe4Var, 34, j6c.Gi, f6cVar);
        xe4Var.setHintText(on6.M0(2131750808, null));
        xe4Var.setFocusable(true);
        xe4Var.setInputType(147457);
        m7c.F(xe4Var, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        xe4Var.setImeOptions(6);
        xe4Var.setBackgroundDrawable(null);
        xe4Var.setPadding(0, cm.M(6.0f), 0, cm.M(6.0f));
        TLRPC.TL_factCheck S0 = ug7Var.S0();
        if (S0 != null && (tL_textWithEntities = S0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            ug7.b(valueOf, S0.text.entities, false, true, false, false, 0);
            xe4Var.setText(valueOf);
        }
        xe4Var.addTextChangedListener(new ze4(f, xe4Var, textViewArr, S0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(xe4Var, zdf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        jeVar.b();
        jeVar.n(linearLayout);
        eeVar.a = cm.M(292.0f);
        jeVar.j(on6.M0(2131751313, null), new tw1(this, xe4Var, f, ug7Var, z3));
        jeVar.g(on6.M0(2131752564, "Cancel"), new au3((byte) 24));
        if (z) {
            i = eeVar;
            eeVarArr[0] = eeVar;
            eeVar.setOnDismissListener(new i61(currentFocus, b));
            i.setOnShowListener(new DialogInterface.OnShowListener() { // from class: we4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    xe4 xe4Var2 = xe4Var;
                    switch (b3) {
                        case 0:
                            xe4Var2.requestFocus();
                            cm.H3(xe4Var2);
                            break;
                        default:
                            xe4Var2.requestFocus();
                            cm.H3(xe4Var2);
                            break;
                    }
                }
            });
            i.r(250L);
        } else {
            eeVarArr[0] = eeVar;
            eeVar.setOnDismissListener(new n1(xe4Var, (byte) 21));
            eeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: we4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    xe4 xe4Var2 = xe4Var;
                    switch (b3) {
                        case 0:
                            xe4Var2.requestFocus();
                            cm.H3(xe4Var2);
                            break;
                        default:
                            xe4Var2.requestFocus();
                            cm.H3(xe4Var2);
                            break;
                    }
                }
            });
            eeVarArr[0].show();
        }
        ee eeVar2 = eeVarArr[0];
        eeVar2.n0 = false;
        View d = eeVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        xe4Var.setSelection(xe4Var.getText().length());
    }
}
