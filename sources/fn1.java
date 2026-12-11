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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ fn1(hw1 hw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = hw1Var;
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
                hw1 hw1Var = (hw1) eVar;
                String str = (String) serializable;
                Pattern pattern = ck.a;
                if (hw1Var.getParentActivity() != null) {
                    vy0 i2 = zr8.i(hw1Var.getParentActivity(), false, 1, null);
                    i2.O = jh6.M0(z ? 2131752153 : 2131752152, null);
                    i2.P = true;
                    LinearLayout linearLayout = new LinearLayout(hw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(hw1Var.getParentActivity());
                    linearLayout.addView(textView, b1f.t(-1, -1, 0, 21, 0, 21, 8));
                    hxb.X(textView, jwb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(am.V2(jh6.a0("ChatWithAdminMessage", null, 2131752151, str, jh6.s(i, false))));
                    TextView textView2 = new TextView(hw1Var.getParentActivity());
                    textView2.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(am.o());
                    textView2.setText(jh6.M0(2131749004, null));
                    hxb.X(textView2, jwb.Hi, null);
                    int M = am.M(8.0f);
                    int i3 = jwb.Di;
                    int x0 = jwb.x0(null, i3, false);
                    int i4 = jwb.Fi;
                    int x02 = jwb.x0(null, i4, false);
                    pg0 i0 = jwb.i0(M, M, M, M, x0, x02, x02);
                    dxb M2 = hxb.M(i3);
                    dxb M3 = hxb.M(i4);
                    textView2.setBackground(i0);
                    hxb.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, b1f.t(-1, 48, 0, 16, 12, 16, 8));
                    i2.N = linearLayout;
                    i2.show();
                    textView2.setOnClickListener(new kh(i2, b2));
                    break;
                }
                break;
            default:
                am3 am3Var = (am3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = jh6.M0(2131743481, null);
                int i5 = jwb.vj;
                SpannableStringBuilder Q2 = am.Q2(M0, i5, 0, new kj3(am3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                wo2 wo2Var = new wo2(R.drawable.attach_arrow_right, 0);
                wo2Var.y = jwb.x0(null, i5, false);
                wo2Var.I = 0.7f;
                wo2Var.J = 0.7f;
                wo2Var.F = am.M(12.0f);
                spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
                am.J2(Q2, spannableString, ">");
                m41.b0(am3Var).I(R.raw.contact_check, jh6.M0(z ? 2131743482 : 2131743483, null), Q2).j();
                li7.s1(i).R1().f(true, arrayList, new ahc((byte) 0));
                li7.s1(i).R1().a();
                break;
        }
    }

    public /* synthetic */ fn1(am3 am3Var, boolean z, int i, ArrayList arrayList) {
        this.d = am3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
