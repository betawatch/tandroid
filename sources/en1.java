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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ en1(gw1 gw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = gw1Var;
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
                gw1 gw1Var = (gw1) eVar;
                String str = (String) serializable;
                Pattern pattern = dk.a;
                if (gw1Var.getParentActivity() != null) {
                    vy0 i2 = ct8.i(gw1Var.getParentActivity(), false, 1, null);
                    i2.O = hi6.M0(z ? 2131752153 : 2131752152, null);
                    i2.P = true;
                    LinearLayout linearLayout = new LinearLayout(gw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(gw1Var.getParentActivity());
                    linearLayout.addView(textView, h3f.t(-1, -1, 0, 21, 0, 21, 8));
                    ezb.X(textView, cyb.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(bm.V2(hi6.a0("ChatWithAdminMessage", null, 2131752151, str, hi6.s(i, false))));
                    TextView textView2 = new TextView(gw1Var.getParentActivity());
                    textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(bm.o());
                    textView2.setText(hi6.M0(2131748995, null));
                    ezb.X(textView2, cyb.Bi, null);
                    int M = bm.M(8.0f);
                    int i3 = cyb.xi;
                    int v0 = cyb.v0(null, i3, false);
                    int i4 = cyb.zi;
                    int v02 = cyb.v0(null, i4, false);
                    wv9 g0 = cyb.g0(M, M, M, M, v0, v02, v02);
                    azb M2 = ezb.M(i3);
                    azb M3 = ezb.M(i4);
                    textView2.setBackground(g0);
                    ezb.j(textView2, g0, M2, M3, null);
                    linearLayout.addView(textView2, h3f.t(-1, 48, 0, 16, 12, 16, 8));
                    i2.N = linearLayout;
                    i2.show();
                    textView2.setOnClickListener(new lh(i2, b2));
                    break;
                }
                break;
            default:
                om3 om3Var = (om3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = hi6.M0(2131743465, null);
                int i5 = cyb.pj;
                SpannableStringBuilder Q2 = bm.Q2(M0, i5, 0, new yj3(om3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                ip2 ip2Var = new ip2(R.drawable.attach_arrow_right, 0);
                ip2Var.y = cyb.v0(null, i5, false);
                ip2Var.I = 0.7f;
                ip2Var.J = 0.7f;
                ip2Var.F = bm.M(12.0f);
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                bm.J2(Q2, spannableString, ">");
                m41.b0(om3Var).I(R.raw.contact_check, hi6.M0(z ? 2131743466 : 2131743467, null), Q2).j();
                lj7.s1(i).R1().f(true, arrayList, new ajc((byte) 0));
                lj7.s1(i).R1().a();
                break;
        }
    }

    public /* synthetic */ en1(om3 om3Var, boolean z, int i, ArrayList arrayList) {
        this.d = om3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
