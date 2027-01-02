// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class h6b extends nz0 implements fq7 {
    public d74 R1;
    public final qu3 S1;
    public final qu3 T1;
    public final FrameLayout U1;
    public final e61 V1;
    public boolean W1;
    public boolean X1;
    public m55 Y1;
    public long Z1;
    public xcd a2;
    public boolean b2;
    public int c2;
    public String d2;
    public final d6b e2;
    public Pattern f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;

    public h6b(Context context, fm5 fm5Var, u8b u8bVar, m55 m55Var) {
        super(context, null, true, true, 2, fm5Var);
        this.e2 = new d6b(this, (byte) 0);
        this.Y1 = m55Var;
        D();
        P0();
        this.B1 = pm.M(4.0f);
        this.C1 = pm.M(-15.0f);
        qu3 qu3Var = new qu3(context, md6.M0(2131744011, null), true, false, -1, fm5Var);
        this.S1 = qu3Var;
        byte b = 1;
        qu3Var.d(new d6b(this, b));
        pu3 pu3Var = qu3Var.d;
        pu3Var.setHandlesColor(-12476440);
        pu3Var.setCursorColor(-11230757);
        pu3Var.setText("https://");
        pu3Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(2131746967, null));
        textView.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        byte b2 = 17;
        textView.setGravity(17);
        int i = eve.i6;
        int u0 = eve.u0(i, this.K0);
        fwe.X(textView, i, fm5Var);
        int M = pm.M(6.0f);
        int q1 = eve.q1(0.12f, u0);
        int q12 = eve.q1(0.15f, u0);
        km9 h0 = eve.h0(M, M, M, M, q1, q12, q12);
        bwe K = fwe.K(0.12f, i);
        bwe K2 = fwe.K(0.15f, i);
        textView.setBackground(h0);
        fwe.j(textView, h0, K, K2, fm5Var);
        bai.b(textView, 0.1f, 1.5f);
        qu3Var.addView(textView, f2i.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        l3b l3bVar = new l3b(this, textView, b2);
        textView.setOnClickListener(new pr8(this, l3bVar, (byte) 27));
        l3bVar.run();
        pu3Var.addTextChangedListener(new l00(this, l3bVar, b2));
        qu3 qu3Var2 = new qu3(context, md6.M0(2131744015, null), true, false, -1, fm5Var);
        this.T1 = qu3Var2;
        qu3Var2.d(new d6b(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        e61 e61Var = new e61(fm5Var, context, true);
        this.V1 = e61Var;
        e61Var.i(md6.M0(2131744024, null), false, true);
        e61Var.setOnClickListener(new c6b(this, (byte) 1));
        e61Var.setEnabled(W0(qu3Var.getText().toString()));
        frameLayout.addView(e61Var, f2i.d(-1, 48.0f, jq7.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        this.t1 = 0.2f;
        this.H1 = true;
        this.R0 = true;
        this.S0 = true;
        e6b e6bVar = new e6b(this);
        e6bVar.m = false;
        e6bVar.C = false;
        e6bVar.o(q33.h);
        e6bVar.n(350L);
        this.m1.setItemAnimator(e6bVar);
        a89 a89Var = this.m1;
        int i2 = this.v0;
        a89Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new ws((fq7) this, context, (Object) u8bVar, (byte) 5));
        d74 d74Var = this.R1;
        if (d74Var != null) {
            d74Var.O(false);
        }
    }

    public static boolean X0(xcd xcdVar) {
        if (xcdVar instanceof mdd) {
            return true;
        }
        return TextUtils.isEmpty(xcdVar.title) && TextUtils.isEmpty(xcdVar.description);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        d74 d74Var = new d74(this.m1, getContext(), this.a, 0, true, new kxa(this, (byte) 2), this.K0, (byte) 1);
        this.R1 = d74Var;
        return d74Var;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131744021, null);
    }

    public final void U0(String str) {
        if (str == null || TextUtils.equals(str, this.d2)) {
            return;
        }
        this.d2 = str;
        boolean W0 = W0(str);
        d6b d6bVar = this.e2;
        pm.r(d6bVar);
        boolean z = this.b2;
        if (W0) {
            if (!z || this.a2 != null) {
                this.b2 = true;
                this.a2 = null;
                d74 d74Var = this.R1;
                if (d74Var != null) {
                    d74Var.O(true);
                }
            }
            pm.i3(d6bVar, 700L);
        } else if (z || this.a2 != null) {
            this.b2 = false;
            this.a2 = null;
            if (this.c2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
                this.c2 = 0;
            }
            d74 d74Var2 = this.R1;
            if (d74Var2 != null) {
                d74Var2.O(true);
            }
        }
        this.V1.setEnabled(W0);
    }

    public final void V0() {
        this.b2 = false;
        this.a2 = null;
        if (this.c2 != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
            this.c2 = 0;
        }
        d74 d74Var = this.R1;
        if (d74Var != null) {
            d74Var.O(true);
        }
    }

    public final boolean W0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Pattern pattern = this.f2;
        if (pattern == null) {
            pattern = Pattern.compile("((https?)://|(www|ftp)\\.)?[a-z0-9-]+(\\.[a-z0-9-]+)+([/?]?.+)");
            this.f2 = pattern;
        }
        return pattern.matcher(str).find();
    }

    public final void Y0() {
        if (this.V1.h0) {
            if (this.Y1 != null) {
                o76 o76Var = new o76();
                o76Var.c = this.S1.d.getText().toString();
                o76Var.b = this.g2 ? this.T1.d.getText().toString() : null;
                o76Var.d = this.a2;
                o76Var.e = this.i2;
                o76Var.f = this.h2;
                this.Y1.a(o76Var);
                this.Y1 = null;
            }
            dismiss();
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.y0 || this.Z1 == 0) {
            return;
        }
        xj6 xj6Var = (xj6) objArr[0];
        for (int i3 = 0; i3 < xj6Var.m(); i3++) {
            xcd xcdVar = (xcd) xj6Var.n(i3);
            if (xcdVar != null && this.Z1 == xcdVar.id) {
                if (X0(xcdVar)) {
                    xcdVar = null;
                }
                this.a2 = xcdVar;
                this.b2 = false;
                this.Z1 = 0L;
                d74 d74Var = this.R1;
                if (d74Var != null) {
                    d74Var.O(true);
                    return;
                }
                return;
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        pm.x1(this.S1.d);
        pm.x1(this.T1.d);
        super.dismiss();
        jq7.f(this.a).n(this, jq7.y0);
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        jq7.f(this.a).b(this, jq7.y0);
        pm.i3(new d6b(this, (byte) 2), 150L);
    }
}
