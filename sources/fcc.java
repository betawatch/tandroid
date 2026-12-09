// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fcc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ncc b;

    public /* synthetic */ fcc(ncc nccVar, byte b) {
        this.a = b;
        this.b = nccVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ncc nccVar = this.b;
        switch (b) {
            case 0:
                nccVar.dismiss();
                break;
            case 1:
                nccVar.dismiss();
                break;
            case 2:
                nccVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = nccVar.T1;
                if (charSequence != null) {
                    nccVar.U1.a(charSequence);
                }
                nccVar.dismiss();
                break;
            default:
                final ncc nccVar2 = this.b;
                wz5 I = wz5.I(nccVar2.c, nccVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(nccVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(nccVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < nccVar2.Y1.length) {
                    nccVar2.T0(I, linearLayout, nccVar2.X1 == i2, nccVar2.Z1[i2], new xh7(nccVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(nccVar2.getContext(), nccVar2.H0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, k1f.o(-1, 8));
                ArrayList o = ndc.o(null);
                ArrayList n = ndc.n();
                if (!TextUtils.isEmpty(nccVar2.W1)) {
                    nccVar2.T0(I, linearLayout, true, dcc.A0(dcc.F0(nccVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final fdc fdcVar = (fdc) o.get(i3);
                    if (!TextUtils.equals(fdcVar.a, nccVar2.W1)) {
                        String str = fdcVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        nccVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: ecc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                fdc fdcVar2 = fdcVar;
                                ncc nccVar3 = nccVar2;
                                switch (b3) {
                                    case 0:
                                        nccVar3.U0();
                                        String str2 = fdcVar2.a;
                                        nccVar3.W1 = str2;
                                        dcc.K0(str2);
                                        nccVar3.V0();
                                        break;
                                    default:
                                        nccVar3.U0();
                                        String str3 = fdcVar2.a;
                                        nccVar3.W1 = str3;
                                        dcc.K0(str3);
                                        nccVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(nccVar2.getContext(), nccVar2.H0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, k1f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final fdc fdcVar2 = (fdc) obj;
                    nccVar2.T0(I, linearLayout, TextUtils.equals(fdcVar2.a, nccVar2.W1), fdcVar2.b, new Runnable() { // from class: ecc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            fdc fdcVar22 = fdcVar2;
                            ncc nccVar3 = nccVar2;
                            switch (b3) {
                                case 0:
                                    nccVar3.U0();
                                    String str2 = fdcVar22.a;
                                    nccVar3.W1 = str2;
                                    dcc.K0(str2);
                                    nccVar3.V0();
                                    break;
                                default:
                                    nccVar3.U0();
                                    String str3 = fdcVar22.a;
                                    nccVar3.W1 = str3;
                                    dcc.K0(str3);
                                    nccVar3.V0();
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
