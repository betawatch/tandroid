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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ jm1(ov1 ov1Var, TLRPC.User user, String str, boolean z, int i) {
        this.d = ov1Var;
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
                ov1 ov1Var = (ov1) eVar;
                String str = (String) serializable;
                Pattern pattern = ij.a;
                if (ov1Var.getParentActivity() != null) {
                    yx0 i2 = yo8.i(ov1Var.getParentActivity(), false, 1, null);
                    i2.O = ve6.M0(z ? 2131752151 : 2131752150, null);
                    i2.P = true;
                    LinearLayout linearLayout = new LinearLayout(ov1Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    TextView textView = new TextView(ov1Var.getParentActivity());
                    linearLayout.addView(textView, uxe.t(-1, -1, 0, 21, 0, 21, 8));
                    aub.X(textView, ctb.G6, null);
                    textView.setTextSize(1, 16.0f);
                    textView.setText(gl.T2(ve6.a0("ChatWithAdminMessage", null, 2131752149, str, ve6.s(i, false))));
                    TextView textView2 = new TextView(ov1Var.getParentActivity());
                    textView2.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    textView2.setGravity(17);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTypeface(gl.o());
                    textView2.setText(ve6.M0(2131749020, null));
                    aub.X(textView2, ctb.Ji, null);
                    int M = gl.M(8.0f);
                    int i3 = ctb.Fi;
                    int w0 = ctb.w0(null, i3, false);
                    int i4 = ctb.Hi;
                    int w02 = ctb.w0(null, i4, false);
                    rf0 i0 = ctb.i0(M, M, M, M, w0, w02, w02);
                    wtb M2 = aub.M(i3);
                    wtb M3 = aub.M(i4);
                    textView2.setBackground(i0);
                    aub.j(textView2, i0, M2, M3, null);
                    linearLayout.addView(textView2, uxe.t(-1, 48, 0, 16, 12, 16, 8));
                    i2.N = linearLayout;
                    i2.show();
                    textView2.setOnClickListener(new qg(i2, b2));
                    break;
                }
                break;
            default:
                yk3 yk3Var = (yk3) eVar;
                ArrayList arrayList = (ArrayList) serializable;
                String M0 = ve6.M0(2131743554, null);
                int i5 = ctb.xj;
                SpannableStringBuilder O2 = gl.O2(M0, i5, 0, new hi3(yk3Var, (byte) 19), null);
                SpannableString spannableString = new SpannableString(">");
                zn2 zn2Var = new zn2(R.drawable.attach_arrow_right, 0);
                zn2Var.y = ctb.w0(null, i5, false);
                zn2Var.I = 0.7f;
                zn2Var.J = 0.7f;
                zn2Var.F = gl.M(12.0f);
                spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
                gl.H2(O2, spannableString, ">");
                p31.b0(yk3Var).I(R.raw.contact_check, ve6.M0(z ? 2131743555 : 2131743556, null), O2).j();
                fg7.s1(i).R1().f(true, arrayList, new e5c((byte) 1));
                fg7.s1(i).R1().a();
                break;
        }
    }

    public /* synthetic */ jm1(yk3 yk3Var, boolean z, int i, ArrayList arrayList) {
        this.d = yk3Var;
        this.b = z;
        this.c = i;
        this.e = arrayList;
    }
}
