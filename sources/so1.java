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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ so1(rx1 rx1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = rx1Var;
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
                rx1 rx1Var = (rx1) eVar;
                String str = (String) serializable;
                Pattern pattern = dl.a;
                if (rx1Var.getParentActivity() != null) {
                    d01 j = g19.j(rx1Var.getParentActivity(), false, 1, null);
                    j.R = qo6.M0(z ? 2131752117 : 2131752116, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(rx1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(rx1Var.getParentActivity());
                    linearLayout.addView(textView, tzg.t(-1, -1, 0, 21, 0, 21, 8));
                    qsd.X(textView, ord.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(an.X2(qo6.a0("ChatWithAdminMessage", null, 2131752115, str, qo6.s(i, false))));
                    TextView textView2 = new TextView(rx1Var.getParentActivity());
                    textView2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(an.o());
                    textView2.setText(qo6.M0(2131748916, null));
                    qsd.X(textView2, ord.Bi, null);
                    int M = an.M(8.0f);
                    int i2 = ord.xi;
                    int v0 = ord.v0(null, i2, false);
                    int i3 = ord.zi;
                    int v02 = ord.v0(null, i3, false);
                    e4a h0 = ord.h0(M, M, M, M, v0, v02, v02);
                    msd M2 = qsd.M(i2);
                    msd M3 = qsd.M(i3);
                    textView2.setBackground(h0);
                    qsd.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, tzg.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new li(j, b2));
                    break;
                }
                break;
            default:
                zp3 zp3Var = (zp3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = qo6.M0(2131743356, null);
                int i4 = ord.pj;
                SpannableStringBuilder S2 = an.S2(M0, i4, 0, new kn3(zp3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                hr2 hr2Var = new hr2(R.drawable.attach_arrow_right, 0);
                hr2Var.y = ord.v0(null, i4, false);
                hr2Var.L = 0.7f;
                hr2Var.M = 0.7f;
                hr2Var.I = an.M(12.0f);
                spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
                an.L2(S2, spannableString, ">");
                x51.b0(zp3Var).I(R.raw.contact_check, qo6.M0(z ? 2131743357 : 2131743358, null), S2).j();
                kq7.w1(i).V1().f(true, arrayList, new fde((byte) 0));
                kq7.w1(i).V1().a();
                break;
        }
    }

    public /* synthetic */ so1(zp3 zp3Var, boolean z, int i, ArrayList arrayList) {
        this.d = zp3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
