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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q84 {
    public static volatile q84[] g = new q84[4];
    public static final Object[] h = new Object[4];
    public static bf i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final mw3 e = new mw3((Object) this, (byte) 16);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public q84(int i2) {
        this.a = i2;
    }

    public static q84 b(int i2) {
        q84 q84Var;
        q84 q84Var2 = g[i2];
        if (q84Var2 != null) {
            return q84Var2;
        }
        synchronized (h[i2]) {
            q84Var = g[i2];
            if (q84Var == null) {
                q84[] q84VarArr = g;
                q84 q84Var3 = new q84(i2);
                q84VarArr[i2] = q84Var3;
                q84Var = q84Var3;
            }
        }
        return q84Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(n57 n57Var, h1d h1dVar, boolean z) {
        b9e b9eVar;
        if (!TextUtils.isEmpty(h1dVar.text)) {
            b9e b9eVar2 = new b9e();
            b9eVar2.peer = rd7.w1(this.a).n1(n57.E0(n57Var.k));
            b9eVar2.msg_id = n57Var.j1();
            b9eVar2.text = h1dVar;
            b9eVar = b9eVar2;
        } else {
            if (z) {
                return;
            }
            g8e g8eVar = new g8e();
            g8eVar.peer = rd7.w1(this.a).n1(n57.E0(n57Var.k));
            g8eVar.msg_id = n57Var.j1();
            b9eVar = g8eVar;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        bf bfVar = new bf(3, null, context);
        bfVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(b9eVar, new mj1((Object) this, (Object) h1dVar, z, (Object) bfVar, (byte) 6));
    }

    public final void c(Activity activity, ave aveVar, n57 n57Var) {
        h1d h1dVar;
        a9c a9cVar;
        e R = LaunchActivity.R();
        Activity X = pm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof gla) && ((gla) R.getFragmentView()).J() > pm.M(20.0f);
        bf[] bfVarArr = new bf[1];
        AlertDialog$Builder gfVar = z ? new gf(0, aveVar, activity) : new AlertDialog$Builder(0, aveVar, activity);
        TextView[] textViewArr = new TextView[1];
        boolean z2 = n57Var == null || (a9cVar = n57Var.k) == null || a9cVar.factcheck == null;
        String M0 = md6.M0(2131750775, null);
        bf bfVar = gfVar.a;
        bfVar.V = M0;
        int i2 = this.a;
        int f = rd7.w1(i2).r4.o3.f();
        final m84 m84Var = new m84(activity, aveVar, f, aveVar);
        m84Var.v0 = true;
        boolean z3 = z2;
        m84Var.setOnEditorActionListener(new n84(this, m84Var, f, n57Var, z3, bfVarArr, currentFocus));
        ut6.e0(i2).P(pm.H0(), true);
        m84Var.setTextSize(1, 18.0f);
        fwe.X(m84Var, eve.d5, aveVar);
        fwe.l(m84Var, 34, eve.Gi, aveVar);
        m84Var.setHintText(md6.M0(2131750772, null));
        m84Var.setFocusable(true);
        m84Var.setInputType(147457);
        fwe.F(m84Var, eve.e6, eve.f6, eve.j7, aveVar);
        m84Var.setImeOptions(6);
        m84Var.setBackgroundDrawable(null);
        m84Var.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        mvb V0 = n57Var.V0();
        if (V0 != null && (h1dVar = V0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(h1dVar.text);
            n57.b(valueOf, V0.text.entities, false, true, false, false, 0);
            m84Var.setText(valueOf);
        }
        m84Var.addTextChangedListener(new o84(f, m84Var, textViewArr, V0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(m84Var, f2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        gfVar.b();
        gfVar.n(linearLayout);
        bfVar.a = pm.M(292.0f);
        gfVar.j(md6.M0(2131751277, null), new gu1(this, m84Var, f, n57Var, z3));
        gfVar.g(md6.M0(2131752532, "Cancel"), new cp3((byte) 24));
        if (z) {
            i = bfVar;
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new i51(currentFocus, b));
            i.setOnShowListener(new DialogInterface.OnShowListener() { // from class: l84
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    m84 m84Var2 = m84Var;
                    switch (b3) {
                        case 0:
                            m84Var2.requestFocus();
                            pm.J3(m84Var2);
                            break;
                        default:
                            m84Var2.requestFocus();
                            pm.J3(m84Var2);
                            break;
                    }
                }
            });
            i.r(250L);
        } else {
            bfVarArr[0] = bfVar;
            bfVar.setOnDismissListener(new n1(m84Var, (byte) 21));
            bfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: l84
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    m84 m84Var2 = m84Var;
                    switch (b3) {
                        case 0:
                            m84Var2.requestFocus();
                            pm.J3(m84Var2);
                            break;
                        default:
                            m84Var2.requestFocus();
                            pm.J3(m84Var2);
                            break;
                    }
                }
            });
            bfVarArr[0].show();
        }
        bf bfVar2 = bfVarArr[0];
        bfVar2.n0 = false;
        View d = bfVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        m84Var.setSelection(m84Var.getText().length());
    }
}
