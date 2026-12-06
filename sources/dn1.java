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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ dn1(gw1 gw1Var, TLRPC.User user, String str, boolean z, int i) {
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
                Pattern pattern = xj.a;
                if (gw1Var.getParentActivity() != null) {
                    qy0 i2 = er8.i(gw1Var.getParentActivity(), false, 1, null);
                    i2.O = fg6.M0(z ? 2131752152 : 2131752151, null);
                    i2.P = true;
                    LinearLayout linearLayout = new LinearLayout(gw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(gw1Var.getParentActivity());
                    linearLayout.addView(textView, n0f.t(-1, -1, 0, 21, 0, 21, 8));
                    qwb.X(textView, svb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(ul.U2(fg6.a0("ChatWithAdminMessage", null, 2131752150, str, fg6.s(i, false))));
                    TextView textView2 = new TextView(gw1Var.getParentActivity());
                    textView2.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(ul.o());
                    textView2.setText(fg6.M0(2131749021, null));
                    qwb.X(textView2, svb.Hi, null);
                    int M = ul.M(8.0f);
                    int i3 = svb.Di;
                    int x0 = svb.x0(null, i3, false);
                    int i4 = svb.Fi;
                    int x02 = svb.x0(null, i4, false);
                    kg0 i0 = svb.i0(M, M, M, M, x0, x02, x02);
                    mwb M2 = qwb.M(i3);
                    mwb M3 = qwb.M(i4);
                    textView2.setBackground(i0);
                    qwb.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, n0f.t(-1, 48, 0, 16, 12, 16, 8));
                    i2.N = linearLayout;
                    i2.show();
                    textView2.setOnClickListener(new fh(i2, b2));
                    break;
                }
                break;
            default:
                xl3 xl3Var = (xl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = fg6.M0(2131743504, null);
                int i5 = svb.vj;
                SpannableStringBuilder P2 = ul.P2(M0, i5, 0, new gj3(xl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                ro2 ro2Var = new ro2(R.drawable.attach_arrow_right, 0);
                ro2Var.y = svb.x0(null, i5, false);
                ro2Var.I = 0.7f;
                ro2Var.J = 0.7f;
                ro2Var.F = ul.M(12.0f);
                spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
                ul.I2(P2, spannableString, ">");
                h41.b0(xl3Var).I(R.raw.contact_check, fg6.M0(z ? 2131743505 : 2131743506, null), P2).j();
                qh7.s1(i).R1().f(true, arrayList, new t7c((byte) 1));
                qh7.s1(i).R1().a();
                break;
        }
    }

    public /* synthetic */ dn1(xl3 xl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = xl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
