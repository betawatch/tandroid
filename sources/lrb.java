// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lrb extends e11 implements m28 {
    public je4 R1;
    public final p04 S1;
    public final p04 T1;
    public final FrameLayout U1;
    public final y71 V1;
    public boolean W1;
    public boolean X1;
    public de5 Y1;
    public long Z1;
    public TLRPC.WebPage a2;
    public boolean b2;
    public int c2;
    public String d2;
    public final hrb e2;
    public Pattern f2;
    public boolean g2;
    public boolean h2;
    public boolean i2;

    public lrb(Context context, uw5 uw5Var, cub cubVar, de5 de5Var) {
        super(context, null, true, true, 2, uw5Var);
        this.e2 = new hrb(this, (byte) 0);
        this.Y1 = de5Var;
        D();
        P0();
        this.B1 = an.M(4.0f);
        this.C1 = an.M(-15.0f);
        p04 p04Var = new p04(context, oo6.M0(2131744082, null), true, false, -1, uw5Var);
        this.S1 = p04Var;
        byte b = 1;
        p04Var.d(new hrb(this, b));
        o04 o04Var = p04Var.d;
        o04Var.setHandlesColor(-12476440);
        o04Var.setCursorColor(-11230757);
        o04Var.setText("https://");
        o04Var.setSelection(8);
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 12.0f);
        textView.setTypeface(an.o());
        textView.setText(oo6.M0(2131747000, null));
        textView.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView.setGravity(17);
        int i = fqd.i6;
        int u0 = fqd.u0(i, this.K0);
        hrd.X(textView, i, uw5Var);
        int M = an.M(6.0f);
        int q1 = fqd.q1(0.12f, u0);
        int q12 = fqd.q1(0.15f, u0);
        f3a h0 = fqd.h0(M, M, M, M, q1, q12, q12);
        drd K = hrd.K(0.12f, i);
        drd K2 = hrd.K(0.15f, i);
        textView.setBackground(h0);
        hrd.j(textView, h0, K, K2, uw5Var);
        y4h.b(textView, 0.1f, 1.5f);
        p04Var.addView(textView, hyg.d(-2, 26.0f, 21, 0.0f, 4.0f, 24.0f, 3.0f));
        yob yobVar = new yob(this, textView, (byte) 12);
        textView.setOnClickListener(new o59(this, yobVar, (byte) 28));
        yobVar.run();
        o04Var.addTextChangedListener(new f10(this, yobVar, (byte) 14));
        p04 p04Var2 = new p04(context, oo6.M0(2131744086, null), true, false, -1, uw5Var);
        this.T1 = p04Var2;
        p04Var2.d(new hrb(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        y71 y71Var = new y71(uw5Var, context, true);
        this.V1 = y71Var;
        y71Var.i(oo6.M0(2131744095, null), false, true);
        y71Var.setOnClickListener(new grb(this, (byte) 1));
        y71Var.setEnabled(W0(p04Var.getText().toString()));
        frameLayout.addView(y71Var, hyg.d(-1, 48.0f, q28.D1, 10.0f, 10.0f, 10.0f, 10.0f));
        this.t1 = 0.2f;
        this.H1 = true;
        this.R0 = true;
        this.S0 = true;
        irb irbVar = new irb(this);
        irbVar.m = false;
        irbVar.C = false;
        irbVar.o(c93.h);
        irbVar.n(350L);
        this.m1.setItemAnimator(irbVar);
        pn9 pn9Var = this.m1;
        int i2 = this.v0;
        pn9Var.setPadding(i2, 0, i2, 0);
        this.m1.setOnItemClickListener(new ht((m28) this, context, (Object) cubVar, (byte) 5));
        je4 je4Var = this.R1;
        if (je4Var != null) {
            je4Var.O(false);
        }
    }

    public static boolean X0(TLRPC.WebPage webPage) {
        if (webPage instanceof TLRPC.TL_webPagePending) {
            return true;
        }
        return TextUtils.isEmpty(webPage.title) && TextUtils.isEmpty(webPage.description);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        je4 je4Var = new je4(this.m1, getContext(), this.a, 0, true, new thb(this, (byte) 2), this.K0, (byte) 1);
        this.R1 = je4Var;
        return je4Var;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131744092, null);
    }

    public final void U0(String str) {
        if (str == null || TextUtils.equals(str, this.d2)) {
            return;
        }
        this.d2 = str;
        boolean W0 = W0(str);
        hrb hrbVar = this.e2;
        an.r(hrbVar);
        boolean z = this.b2;
        if (W0) {
            if (!z || this.a2 != null) {
                this.b2 = true;
                this.a2 = null;
                je4 je4Var = this.R1;
                if (je4Var != null) {
                    je4Var.O(true);
                }
            }
            an.i3(hrbVar, 700L);
        } else if (z || this.a2 != null) {
            this.b2 = false;
            this.a2 = null;
            if (this.c2 != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.c2, true);
                this.c2 = 0;
            }
            je4 je4Var2 = this.R1;
            if (je4Var2 != null) {
                je4Var2.O(true);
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
        je4 je4Var = this.R1;
        if (je4Var != null) {
            je4Var.O(true);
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
                ej6 ej6Var = new ej6();
                ej6Var.c = this.S1.d.getText().toString();
                ej6Var.b = this.g2 ? this.T1.d.getText().toString() : null;
                ej6Var.d = this.a2;
                ej6Var.e = this.i2;
                ej6Var.f = this.h2;
                this.Y1.a(ej6Var);
                this.Y1 = null;
            }
            dismiss();
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != q28.y0 || this.Z1 == 0) {
            return;
        }
        dv6 dv6Var = (dv6) objArr[0];
        for (int i3 = 0; i3 < dv6Var.m(); i3++) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) dv6Var.n(i3);
            if (webPage != null && this.Z1 == webPage.id) {
                if (X0(webPage)) {
                    webPage = null;
                }
                this.a2 = webPage;
                this.b2 = false;
                this.Z1 = 0L;
                je4 je4Var = this.R1;
                if (je4Var != null) {
                    je4Var.O(true);
                    return;
                }
                return;
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        an.x1(this.S1.d);
        an.x1(this.T1.d);
        super.dismiss();
        q28.f(this.a).n(this, q28.y0);
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        q28.f(this.a).b(this, q28.y0);
        an.i3(new hrb(this, (byte) 2), 150L);
    }
}
