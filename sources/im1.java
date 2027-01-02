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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class im1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ im1(ku1 ku1Var, w8d w8dVar, String str, boolean z, int i) {
        this.d = ku1Var;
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
                ku1 ku1Var = (ku1) eVar;
                String str = (String) serializable;
                Pattern pattern = sk.a;
                if (ku1Var.getParentActivity() != null) {
                    ny0 j = qm8.j(ku1Var.getParentActivity(), false, 1, null);
                    j.R = md6.M0(z ? 2131752117 : 2131752116, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(ku1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(ku1Var.getParentActivity());
                    linearLayout.addView(textView, f2i.t(-1, -1, 0, 21, 0, 21, 8));
                    fwe.X(textView, eve.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(pm.X2(md6.a0("ChatWithAdminMessage", null, 2131752115, str, md6.s(i, false))));
                    TextView textView2 = new TextView(ku1Var.getParentActivity());
                    textView2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(pm.o());
                    textView2.setText(md6.M0(2131748916, null));
                    fwe.X(textView2, eve.Bi, null);
                    int M = pm.M(8.0f);
                    int i2 = eve.xi;
                    int v0 = eve.v0(null, i2, false);
                    int i3 = eve.zi;
                    int v02 = eve.v0(null, i3, false);
                    km9 h0 = eve.h0(M, M, M, M, v0, v02, v02);
                    bwe M2 = fwe.M(i2);
                    bwe M3 = fwe.M(i3);
                    textView2.setBackground(h0);
                    fwe.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, f2i.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new ni(j, b2));
                    break;
                }
                break;
            default:
                dk3 dk3Var = (dk3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = md6.M0(2131743258, null);
                int i4 = eve.pj;
                SpannableStringBuilder S2 = pm.S2(M0, i4, 0, new uh3(dk3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                jm2 jm2Var = new jm2(R.drawable.attach_arrow_right, 0);
                jm2Var.y = eve.v0(null, i4, false);
                jm2Var.L = 0.7f;
                jm2Var.M = 0.7f;
                jm2Var.I = pm.M(12.0f);
                spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
                pm.L2(S2, spannableString, ">");
                d41.b0(dk3Var).I(R.raw.contact_check, md6.M0(z ? 2131743259 : 2131743260, null), S2).j();
                rd7.w1(i).V1().f(true, arrayList, new s6f((byte) 1));
                rd7.w1(i).V1().a();
                break;
        }
    }

    public /* synthetic */ im1(dk3 dk3Var, boolean z, int i, ArrayList arrayList) {
        this.d = dk3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
