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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qa4 {
    public static volatile qa4[] g = new qa4[4];
    public static final Object[] h = new Object[4];
    public static qd i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final zx3 e = new zx3((Object) this, (byte) 14);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public qa4(int i2) {
        this.a = i2;
    }

    public static qa4 b(int i2) {
        qa4 qa4Var;
        qa4 qa4Var2 = g[i2];
        if (qa4Var2 != null) {
            return qa4Var2;
        }
        synchronized (h[i2]) {
            qa4Var = g[i2];
            if (qa4Var == null) {
                qa4[] qa4VarArr = g;
                qa4 qa4Var3 = new qa4(i2);
                qa4VarArr[i2] = qa4Var3;
                qa4Var = qa4Var3;
            }
        }
        return qa4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(e97 e97Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = kh7.s1(this.a).j1(e97.B0(e97Var.k));
            tL_editFactCheck2.msg_id = e97Var.f1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        } else {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = kh7.s1(this.a).j1(e97.B0(e97Var.k));
            tL_deleteFactCheck.msg_id = e97Var.f1();
            tL_editFactCheck = tL_deleteFactCheck;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        qd qdVar = new qd(3, null, context);
        qdVar.q(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new tj1((Object) this, (Object) tL_textWithEntities, z, (Object) qdVar, (byte) 6));
    }

    public final void c(Activity activity, hvb hvbVar, e97 e97Var) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = pl.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof bua) && ((bua) Q.getFragmentView()).R() > pl.M(20.0f);
        qd[] qdVarArr = new qd[1];
        AlertDialog$Builder vdVar = z ? new vd(0, hvbVar, activity) : new AlertDialog$Builder(0, hvbVar, activity);
        TextView[] textViewArr = new TextView[1];
        boolean z2 = e97Var == null || (message = e97Var.k) == null || message.factcheck == null;
        String M0 = ag6.M0(2131750809, null);
        qd qdVar = vdVar.a;
        qdVar.S = M0;
        int i2 = this.a;
        int f = kh7.s1(i2).n4.h3.f();
        final ma4 ma4Var = new ma4(activity, hvbVar, f, hvbVar);
        ma4Var.s0 = true;
        boolean z3 = z2;
        ma4Var.setOnEditorActionListener(new na4(this, ma4Var, f, e97Var, z3, qdVarArr, currentFocus));
        sw6.d0(i2).O(pl.G0(), true);
        ma4Var.setTextSize(1, 18.0f);
        jwb.X(ma4Var, lvb.j5, hvbVar);
        jwb.l(ma4Var, 34, lvb.Oi, hvbVar);
        ma4Var.setHintText(ag6.M0(2131750806, null));
        ma4Var.setFocusable(true);
        ma4Var.setInputType(147457);
        jwb.F(ma4Var, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        ma4Var.setImeOptions(6);
        ma4Var.setBackgroundDrawable(null);
        ma4Var.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        TLRPC.TL_factCheck S0 = e97Var.S0();
        if (S0 != null && (tL_textWithEntities = S0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            e97.b(valueOf, S0.text.entities, false, true, false, false, 0);
            ma4Var.setText(valueOf);
        }
        ma4Var.addTextChangedListener(new oa4(f, ma4Var, textViewArr, S0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(ma4Var, j0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        vdVar.b();
        vdVar.n(linearLayout);
        qdVar.a = pl.M(292.0f);
        vdVar.j(ag6.M0(2131751311, null), new vv1(this, ma4Var, f, e97Var, z3));
        vdVar.g(ag6.M0(2131752562, "Cancel"), new zt3((byte) 20));
        if (z) {
            i = qdVar;
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new h51(currentFocus, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() { // from class: la4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    ma4 ma4Var2 = ma4Var;
                    switch (b3) {
                        case 0:
                            ma4Var2.requestFocus();
                            pl.G3(ma4Var2);
                            break;
                        default:
                            ma4Var2.requestFocus();
                            pl.G3(ma4Var2);
                            break;
                    }
                }
            });
            i.q(250L);
        } else {
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new o1(ma4Var, (byte) 21));
            qdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: la4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    ma4 ma4Var2 = ma4Var;
                    switch (b3) {
                        case 0:
                            ma4Var2.requestFocus();
                            pl.G3(ma4Var2);
                            break;
                        default:
                            ma4Var2.requestFocus();
                            pl.G3(ma4Var2);
                            break;
                    }
                }
            });
            qdVarArr[0].show();
        }
        qd qdVar2 = qdVarArr[0];
        qdVar2.k0 = false;
        View c = qdVar2.c(-1);
        if (c instanceof TextView) {
            textViewArr[0] = (TextView) c;
        }
        ma4Var.setSelection(ma4Var.getText().length());
    }
}
