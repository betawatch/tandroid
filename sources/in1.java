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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class in1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ in1(yv1 yv1Var, k2d k2dVar, String str, boolean z, int i) {
        this.d = yv1Var;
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
                yv1 yv1Var = (yv1) eVar;
                String str = (String) serializable;
                Pattern pattern = qk.a;
                if (yv1Var.getParentActivity() != null) {
                    dz0 j = nu8.j(yv1Var.getParentActivity(), false, 1, null);
                    j.R = fj6.M0(z ? 2131752117 : 2131752116, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(yv1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(yv1Var.getParentActivity());
                    linearLayout.addView(textView, euh.t(-1, -1, 0, 21, 0, 21, 8));
                    ane.X(textView, yle.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(nm.X2(fj6.a0("ChatWithAdminMessage", null, 2131752115, str, fj6.s(i, false))));
                    TextView textView2 = new TextView(yv1Var.getParentActivity());
                    textView2.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(nm.o());
                    textView2.setText(fj6.M0(2131748916, null));
                    ane.X(textView2, yle.Bi, null);
                    int M = nm.M(8.0f);
                    int i2 = yle.xi;
                    int v0 = yle.v0(null, i2, false);
                    int i3 = yle.zi;
                    int v02 = yle.v0(null, i3, false);
                    qw9 h0 = yle.h0(M, M, M, M, v0, v02, v02);
                    wme M2 = ane.M(i2);
                    wme M3 = ane.M(i3);
                    textView2.setBackground(h0);
                    ane.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, euh.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new ki(j, b2));
                    break;
                }
                break;
            default:
                an3 an3Var = (an3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = fj6.M0(2131743322, null);
                int i4 = yle.pj;
                SpannableStringBuilder S2 = nm.S2(M0, i4, 0, new ok3(an3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                to2 to2Var = new to2(R.drawable.attach_arrow_right, 0);
                to2Var.y = yle.v0(null, i4, false);
                to2Var.L = 0.7f;
                to2Var.M = 0.7f;
                to2Var.I = nm.M(12.0f);
                spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
                nm.L2(S2, spannableString, ">");
                v41.b0(an3Var).I(R.raw.contact_check, fj6.M0(z ? 2131743323 : 2131743324, null), S2).j();
                mk7.w1(i).V1().f(true, arrayList, new fye((byte) 1));
                mk7.w1(i).V1().a();
                break;
        }
    }

    public /* synthetic */ in1(an3 an3Var, boolean z, int i, ArrayList arrayList) {
        this.d = an3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
