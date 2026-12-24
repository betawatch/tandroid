// default package

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ bn1(zv1 zv1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = zv1Var;
        this.e = str;
        this.b = z;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Serializable serializable = this.e;
        int i = this.c;
        boolean z = this.b;
        e eVar = this.d;
        byte b2 = 0;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) eVar;
                String str = (String) serializable;
                Pattern pattern = dk.a;
                if (zv1Var.getParentActivity() != null) {
                    ry0 j = vu8.j(zv1Var.getParentActivity(), false, 1, null);
                    j.O = wi6.M0(z ? 2131752150 : 2131752149, null);
                    j.P = true;
                    LinearLayout linearLayout = new LinearLayout(zv1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(zv1Var.getParentActivity());
                    linearLayout.addView(textView, o6f.t(-1, -1, 0, 21, 0, 21, 8));
                    r1c.X(textView, p0c.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(bm.W2(wi6.a0("ChatWithAdminMessage", null, 2131752148, str, wi6.s(i, false))));
                    TextView textView2 = new TextView(zv1Var.getParentActivity());
                    textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(bm.o());
                    textView2.setText(wi6.M0(2131748946, null));
                    r1c.X(textView2, p0c.Bi, null);
                    int M = bm.M(8.0f);
                    int i2 = p0c.xi;
                    int v0 = p0c.v0(null, i2, false);
                    int i3 = p0c.zi;
                    int v02 = p0c.v0(null, i3, false);
                    tx9 h0 = p0c.h0(M, M, M, M, v0, v02, v02);
                    n1c M2 = r1c.M(i2);
                    n1c M3 = r1c.M(i3);
                    textView2.setBackground(h0);
                    r1c.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, o6f.t(-1, 48, 0, 16, 12, 16, 8));
                    j.N = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new lh(j, b2));
                    break;
                }
                break;
            default:
                om3 om3Var = (om3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = wi6.M0(2131743384, null);
                int i4 = p0c.pj;
                SpannableStringBuilder R2 = bm.R2(M0, i4, 0, new yj3(om3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                gp2 gp2Var = new gp2(R.drawable.attach_arrow_right, 0);
                gp2Var.y = p0c.v0(null, i4, false);
                gp2Var.I = 0.7f;
                gp2Var.J = 0.7f;
                gp2Var.F = bm.M(12.0f);
                spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
                bm.K2(R2, spannableString, ">");
                j41.b0(om3Var).I(R.raw.contact_check, wi6.M0(z ? 2131743385 : 2131743386, null), R2).j();
                pk7.u1(i).T1().f(true, arrayList, new slc((byte) 0));
                pk7.u1(i).T1().a();
                break;
        }
    }

    public /* synthetic */ bn1(om3 om3Var, boolean z, int i, ArrayList arrayList) {
        this.d = om3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
