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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ in1(kw1 kw1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = kw1Var;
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
                kw1 kw1Var = (kw1) eVar;
                String str = (String) serializable;
                Pattern pattern = dk.a;
                if (kw1Var.getParentActivity() != null) {
                    vy0 i2 = js8.i(kw1Var.getParentActivity(), false, 1, null);
                    i2.O = kh6.M0(z ? 2131752152 : 2131752151, null);
                    i2.P = true;
                    LinearLayout linearLayout = new LinearLayout(kw1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(kw1Var.getParentActivity());
                    linearLayout.addView(textView, k1f.t(-1, -1, 0, 21, 0, 21, 8));
                    lxb.X(textView, nwb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(bm.V2(kh6.a0("ChatWithAdminMessage", null, 2131752150, str, kh6.s(i, false))));
                    TextView textView2 = new TextView(kw1Var.getParentActivity());
                    textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(bm.o());
                    textView2.setText(kh6.M0(2131749012, null));
                    lxb.X(textView2, nwb.Hi, null);
                    int M = bm.M(8.0f);
                    int i3 = nwb.Di;
                    int x0 = nwb.x0(null, i3, false);
                    int i4 = nwb.Fi;
                    int x02 = nwb.x0(null, i4, false);
                    pg0 i0 = nwb.i0(M, M, M, M, x0, x02, x02);
                    hxb M2 = lxb.M(i3);
                    hxb M3 = lxb.M(i4);
                    textView2.setBackground(i0);
                    lxb.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, k1f.t(-1, 48, 0, 16, 12, 16, 8));
                    i2.N = linearLayout;
                    i2.show();
                    textView2.setOnClickListener(new lh(i2, b2));
                    break;
                }
                break;
            default:
                bm3 bm3Var = (bm3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = kh6.M0(2131743495, null);
                int i5 = nwb.vj;
                SpannableStringBuilder Q2 = bm.Q2(M0, i5, 0, new lj3(bm3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                wo2 wo2Var = new wo2(R.drawable.attach_arrow_right, 0);
                wo2Var.y = nwb.x0(null, i5, false);
                wo2Var.I = 0.7f;
                wo2Var.J = 0.7f;
                wo2Var.F = bm.M(12.0f);
                spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
                bm.J2(Q2, spannableString, ">");
                m41.b0(bm3Var).I(R.raw.contact_check, kh6.M0(z ? 2131743496 : 2131743497, null), Q2).j();
                xi7.s1(i).R1().f(true, arrayList, new n8c((byte) 1));
                xi7.s1(i).R1().a();
                break;
        }
    }

    public /* synthetic */ in1(bm3 bm3Var, boolean z, int i, ArrayList arrayList) {
        this.d = bm3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
