// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fbc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbc b;

    public /* synthetic */ fbc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                nbcVar.dismiss();
                break;
            case 1:
                nbcVar.dismiss();
                break;
            case 2:
                nbcVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = nbcVar.T1;
                if (charSequence != null) {
                    nbcVar.U1.a(charSequence);
                }
                nbcVar.dismiss();
                break;
            default:
                final nbc nbcVar2 = this.b;
                ny5 I = ny5.I(nbcVar2.c, nbcVar2.H0, view);
                I.o0 = pl.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.p0 = true;
                ScrollView scrollView = new ScrollView(nbcVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(nbcVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < nbcVar2.Y1.length) {
                    nbcVar2.T0(I, linearLayout, nbcVar2.X1 == i2, nbcVar2.Z1[i2], new yi7(nbcVar2, i2, (byte) 28));
                    i2++;
                }
                View k8Var = new k8(nbcVar2.getContext(), nbcVar2.H0);
                k8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(k8Var, j0f.o(-1, 8));
                ArrayList o = ncc.o(null);
                ArrayList n = ncc.n();
                if (!TextUtils.isEmpty(nbcVar2.W1)) {
                    nbcVar2.T0(I, linearLayout, true, dbc.A0(dbc.F0(nbcVar2.W1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final fcc fccVar = (fcc) o.get(i3);
                    if (!TextUtils.equals(fccVar.a, nbcVar2.W1)) {
                        String str = fccVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        nbcVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: ebc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                fcc fccVar2 = fccVar;
                                nbc nbcVar3 = nbcVar2;
                                switch (b3) {
                                    case 0:
                                        nbcVar3.U0();
                                        String str2 = fccVar2.a;
                                        nbcVar3.W1 = str2;
                                        dbc.K0(str2);
                                        nbcVar3.V0();
                                        break;
                                    default:
                                        nbcVar3.U0();
                                        String str3 = fccVar2.a;
                                        nbcVar3.W1 = str3;
                                        dbc.K0(str3);
                                        nbcVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View k8Var2 = new k8(nbcVar2.getContext(), nbcVar2.H0);
                k8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(k8Var2, j0f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final fcc fccVar2 = (fcc) obj;
                    nbcVar2.T0(I, linearLayout, TextUtils.equals(fccVar2.a, nbcVar2.W1), fccVar2.b, new Runnable() { // from class: ebc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            fcc fccVar22 = fccVar2;
                            nbc nbcVar3 = nbcVar2;
                            switch (b3) {
                                case 0:
                                    nbcVar3.U0();
                                    String str2 = fccVar22.a;
                                    nbcVar3.W1 = str2;
                                    dbc.K0(str2);
                                    nbcVar3.V0();
                                    break;
                                default:
                                    nbcVar3.U0();
                                    String str3 = fccVar22.a;
                                    nbcVar3.W1 = str3;
                                    dbc.K0(str3);
                                    nbcVar3.V0();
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
