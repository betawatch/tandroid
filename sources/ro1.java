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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ ro1(qx1 qx1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = qx1Var;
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
                qx1 qx1Var = (qx1) eVar;
                String str = (String) serializable;
                Pattern pattern = dl.a;
                if (qx1Var.getParentActivity() != null) {
                    d01 j = g09.j(qx1Var.getParentActivity(), false, 1, null);
                    j.R = oo6.M0(z ? 2131752117 : 2131752116, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(qx1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(qx1Var.getParentActivity());
                    linearLayout.addView(textView, hyg.t(-1, -1, 0, 21, 0, 21, 8));
                    hrd.X(textView, fqd.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(an.X2(oo6.a0("ChatWithAdminMessage", null, 2131752115, str, oo6.s(i, false))));
                    TextView textView2 = new TextView(qx1Var.getParentActivity());
                    textView2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(an.o());
                    textView2.setText(oo6.M0(2131748916, null));
                    hrd.X(textView2, fqd.Bi, null);
                    int M = an.M(8.0f);
                    int i2 = fqd.xi;
                    int v0 = fqd.v0(null, i2, false);
                    int i3 = fqd.zi;
                    int v02 = fqd.v0(null, i3, false);
                    f3a h0 = fqd.h0(M, M, M, M, v0, v02, v02);
                    drd M2 = hrd.M(i2);
                    drd M3 = hrd.M(i3);
                    textView2.setBackground(h0);
                    hrd.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, hyg.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new li(j, b2));
                    break;
                }
                break;
            default:
                yp3 yp3Var = (yp3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = oo6.M0(2131743356, null);
                int i4 = fqd.pj;
                SpannableStringBuilder S2 = an.S2(M0, i4, 0, new jn3(yp3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                gr2 gr2Var = new gr2(R.drawable.attach_arrow_right, 0);
                gr2Var.y = fqd.v0(null, i4, false);
                gr2Var.L = 0.7f;
                gr2Var.M = 0.7f;
                gr2Var.I = an.M(12.0f);
                spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
                an.L2(S2, spannableString, ">");
                w51.b0(yp3Var).I(R.raw.contact_check, oo6.M0(z ? 2131743357 : 2131743358, null), S2).j();
                wp7.w1(i).V1().f(true, arrayList, new tbe((byte) 0));
                wp7.w1(i).V1().a();
                break;
        }
    }

    public /* synthetic */ ro1(yp3 yp3Var, boolean z, int i, ArrayList arrayList) {
        this.d = yp3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
