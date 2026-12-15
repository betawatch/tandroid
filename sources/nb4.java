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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nb4 {
    public static volatile nb4[] g = new nb4[4];
    public static final Object[] h = new Object[4];
    public static de i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final vy3 e = new vy3((Object) this, (byte) 14);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public nb4(int i2) {
        this.a = i2;
    }

    public static nb4 b(int i2) {
        nb4 nb4Var;
        nb4 nb4Var2 = g[i2];
        if (nb4Var2 != null) {
            return nb4Var2;
        }
        synchronized (h[i2]) {
            nb4Var = g[i2];
            if (nb4Var == null) {
                nb4[] nb4VarArr = g;
                nb4 nb4Var3 = new nb4(i2);
                nb4VarArr[i2] = nb4Var3;
                nb4Var = nb4Var3;
            }
        }
        return nb4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(ab7 ab7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = lj7.s1(this.a).j1(ab7.B0(ab7Var.k));
            tL_editFactCheck2.msg_id = ab7Var.f1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        } else {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = lj7.s1(this.a).j1(ab7.B0(ab7Var.k));
            tL_deleteFactCheck.msg_id = ab7Var.f1();
            tL_editFactCheck = tL_deleteFactCheck;
        }
        Context context = LaunchActivity.I1;
        if (context == null) {
            context = a.b;
        }
        de deVar = new de(3, null, context);
        deVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new ek1((Object) this, (Object) tL_textWithEntities, z, (Object) deVar, (byte) 6));
    }

    public final void c(Activity activity, yxb yxbVar, ab7 ab7Var) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof mwa) && ((mwa) Q.getFragmentView()).J() > bm.M(20.0f);
        de[] deVarArr = new de[1];
        AlertDialog$Builder ieVar = z ? new ie(0, yxbVar, activity) : new AlertDialog$Builder(0, yxbVar, activity);
        TextView[] textViewArr = new TextView[1];
        boolean z2 = ab7Var == null || (message = ab7Var.k) == null || message.factcheck == null;
        String M0 = hi6.M0(2131750811, null);
        de deVar = ieVar.a;
        deVar.S = M0;
        int i2 = this.a;
        int f = lj7.s1(i2).n4.f3.f();
        final jb4 jb4Var = new jb4(activity, yxbVar, f, yxbVar);
        jb4Var.s0 = true;
        boolean z3 = z2;
        jb4Var.setOnEditorActionListener(new kb4(this, jb4Var, f, ab7Var, z3, deVarArr, currentFocus));
        py6.d0(i2).O(bm.G0(), true);
        jb4Var.setTextSize(1, 18.0f);
        ezb.X(jb4Var, cyb.d5, yxbVar);
        ezb.l(jb4Var, 34, cyb.Gi, yxbVar);
        jb4Var.setHintText(hi6.M0(2131750808, null));
        jb4Var.setFocusable(true);
        jb4Var.setInputType(147457);
        ezb.F(jb4Var, cyb.e6, cyb.f6, cyb.j7, yxbVar);
        jb4Var.setImeOptions(6);
        jb4Var.setBackgroundDrawable(null);
        jb4Var.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        TLRPC.TL_factCheck S0 = ab7Var.S0();
        if (S0 != null && (tL_textWithEntities = S0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            ab7.b(valueOf, S0.text.entities, false, true, false, false, 0);
            jb4Var.setText(valueOf);
        }
        jb4Var.addTextChangedListener(new lb4(f, jb4Var, textViewArr, S0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(jb4Var, h3f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        ieVar.b();
        ieVar.n(linearLayout);
        deVar.a = bm.M(292.0f);
        ieVar.j(hi6.M0(2131751313, null), new aw1(this, jb4Var, f, ab7Var, z3));
        ieVar.g(hi6.M0(2131752564, "Cancel"), new vu3((byte) 20));
        if (z) {
            i = deVar;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(currentFocus, b));
            i.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ib4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    jb4 jb4Var2 = jb4Var;
                    switch (b3) {
                        case 0:
                            jb4Var2.requestFocus();
                            bm.H3(jb4Var2);
                            break;
                        default:
                            jb4Var2.requestFocus();
                            bm.H3(jb4Var2);
                            break;
                    }
                }
            });
            i.r(250L);
        } else {
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new o1(jb4Var, (byte) 21));
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: ib4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    jb4 jb4Var2 = jb4Var;
                    switch (b3) {
                        case 0:
                            jb4Var2.requestFocus();
                            bm.H3(jb4Var2);
                            break;
                        default:
                            jb4Var2.requestFocus();
                            bm.H3(jb4Var2);
                            break;
                    }
                }
            });
            deVarArr[0].show();
        }
        de deVar2 = deVarArr[0];
        deVar2.k0 = false;
        View d = deVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        jb4Var.setSelection(jb4Var.getText().length());
    }
}
