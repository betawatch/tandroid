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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ pm1(wu1 wu1Var, s8d s8dVar, String str, boolean z, int i) {
        this.d = wu1Var;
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
                wu1 wu1Var = (wu1) eVar;
                String str = (String) serializable;
                Pattern pattern = sk.a;
                if (wu1Var.getParentActivity() != null) {
                    sy0 j = qp8.j(wu1Var.getParentActivity(), false, 1, null);
                    j.R = rf6.M0(z ? 2131752117 : 2131752116, null);
                    j.S = true;
                    LinearLayout linearLayout = new LinearLayout(wu1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(wu1Var.getParentActivity());
                    linearLayout.addView(textView, g2i.t(-1, -1, 0, 21, 0, 21, 8));
                    bwe.X(textView, ave.A6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(pm.X2(rf6.a0("ChatWithAdminMessage", null, 2131752115, str, rf6.s(i, false))));
                    TextView textView2 = new TextView(wu1Var.getParentActivity());
                    textView2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(pm.o());
                    textView2.setText(rf6.M0(2131748916, null));
                    bwe.X(textView2, ave.Bi, null);
                    int M = pm.M(8.0f);
                    int i2 = ave.xi;
                    int v0 = ave.v0(null, i2, false);
                    int i3 = ave.zi;
                    int v02 = ave.v0(null, i3, false);
                    rq9 h0 = ave.h0(M, M, M, M, v0, v02, v02);
                    xve M2 = bwe.M(i2);
                    xve M3 = bwe.M(i3);
                    textView2.setBackground(h0);
                    bwe.j(textView2, h0, M2, M3, null);
                    linearLayout.addView(textView2, g2i.t(-1, 48, 0, 16, 12, 16, 8));
                    j.Q = linearLayout;
                    j.show();
                    textView2.setOnClickListener(new mi(j, b2));
                    break;
                }
                break;
            default:
                jl3 jl3Var = (jl3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = rf6.M0(2131743320, null);
                int i4 = ave.pj;
                SpannableStringBuilder S2 = pm.S2(M0, i4, 0, new xi3(jl3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                fn2 fn2Var = new fn2(R.drawable.attach_arrow_right, 0);
                fn2Var.y = ave.v0(null, i4, false);
                fn2Var.L = 0.7f;
                fn2Var.M = 0.7f;
                fn2Var.I = pm.M(12.0f);
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                pm.L2(S2, spannableString, ">");
                j41.b0(jl3Var).I(R.raw.contact_check, rf6.M0(z ? 2131743321 : 2131743322, null), S2).j();
                gg7.w1(i).V1().f(true, arrayList, new q6f((byte) 1));
                gg7.w1(i).V1().a();
                break;
        }
    }

    public /* synthetic */ pm1(jl3 jl3Var, boolean z, int i, ArrayList arrayList) {
        this.d = jl3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
