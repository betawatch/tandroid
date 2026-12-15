// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dec implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lec b;

    public /* synthetic */ dec(lec lecVar, byte b) {
        this.a = b;
        this.b = lecVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lec lecVar = this.b;
        switch (b) {
            case 0:
                lecVar.dismiss();
                break;
            case 1:
                lecVar.dismiss();
                break;
            case 2:
                lecVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = lecVar.T1;
                if (charSequence != null) {
                    lecVar.U1.a(charSequence);
                }
                lecVar.dismiss();
                break;
            default:
                final lec lecVar2 = this.b;
                v06 I = v06.I(lecVar2.c, lecVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(lecVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(lecVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < lecVar2.Y1.length) {
                    lecVar2.T0(I, linearLayout, lecVar2.X1 == i2, lecVar2.Z1[i2], new mi7(lecVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(lecVar2.getContext(), lecVar2.H0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, l3f.o(-1, 8));
                ArrayList o = lfc.o(null);
                ArrayList n = lfc.n();
                if (!TextUtils.isEmpty(lecVar2.W1)) {
                    lecVar2.T0(I, linearLayout, true, bec.A0(bec.F0(lecVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final dfc dfcVar = (dfc) o.get(i3);
                    if (!TextUtils.equals(dfcVar.a, lecVar2.W1)) {
                        String str = dfcVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        lecVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: cec
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                dfc dfcVar2 = dfcVar;
                                lec lecVar3 = lecVar2;
                                switch (b3) {
                                    case 0:
                                        lecVar3.U0();
                                        String str2 = dfcVar2.a;
                                        lecVar3.W1 = str2;
                                        bec.K0(str2);
                                        lecVar3.V0();
                                        break;
                                    default:
                                        lecVar3.U0();
                                        String str3 = dfcVar2.a;
                                        lecVar3.W1 = str3;
                                        bec.K0(str3);
                                        lecVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(lecVar2.getContext(), lecVar2.H0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, l3f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final dfc dfcVar2 = (dfc) obj;
                    lecVar2.T0(I, linearLayout, TextUtils.equals(dfcVar2.a, lecVar2.W1), dfcVar2.b, new Runnable() { // from class: cec
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            dfc dfcVar22 = dfcVar2;
                            lec lecVar3 = lecVar2;
                            switch (b3) {
                                case 0:
                                    lecVar3.U0();
                                    String str2 = dfcVar22.a;
                                    lecVar3.W1 = str2;
                                    bec.K0(str2);
                                    lecVar3.V0();
                                    break;
                                default:
                                    lecVar3.U0();
                                    String str3 = dfcVar22.a;
                                    lecVar3.W1 = str3;
                                    bec.K0(str3);
                                    lecVar3.V0();
                                    break;
                            }
                        }
                    });
                }
                I.c0();
                break;
        }
    }
}
