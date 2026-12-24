// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sgc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ahc b;

    public /* synthetic */ sgc(ahc ahcVar, byte b) {
        this.a = b;
        this.b = ahcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ahc ahcVar = this.b;
        switch (b) {
            case 0:
                ahcVar.dismiss();
                break;
            case 1:
                ahcVar.dismiss();
                break;
            case 2:
                ahcVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = ahcVar.T1;
                if (charSequence != null) {
                    ahcVar.U1.a(charSequence);
                }
                ahcVar.dismiss();
                break;
            default:
                final ahc ahcVar2 = this.b;
                g16 I = g16.I(ahcVar2.c, ahcVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(ahcVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(ahcVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < ahcVar2.Y1.length) {
                    ahcVar2.U0(I, linearLayout, ahcVar2.X1 == i2, ahcVar2.Z1[i2], new cm7(ahcVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(ahcVar2.getContext(), ahcVar2.H0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, n6f.o(-1, 8));
                ArrayList o = aic.o(null);
                ArrayList n = aic.n();
                if (!TextUtils.isEmpty(ahcVar2.W1)) {
                    ahcVar2.U0(I, linearLayout, true, qgc.B0(qgc.G0(ahcVar2.W1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final shc shcVar = (shc) o.get(i3);
                    if (!TextUtils.equals(shcVar.a, ahcVar2.W1)) {
                        String str = shcVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        ahcVar2.U0(I, linearLayout, false, str, new Runnable() { // from class: rgc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                shc shcVar2 = shcVar;
                                ahc ahcVar3 = ahcVar2;
                                switch (b3) {
                                    case 0:
                                        ahcVar3.V0();
                                        String str2 = shcVar2.a;
                                        ahcVar3.W1 = str2;
                                        qgc.L0(str2);
                                        ahcVar3.W0();
                                        break;
                                    default:
                                        ahcVar3.V0();
                                        String str3 = shcVar2.a;
                                        ahcVar3.W1 = str3;
                                        qgc.L0(str3);
                                        ahcVar3.W0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(ahcVar2.getContext(), ahcVar2.H0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, n6f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final shc shcVar2 = (shc) obj;
                    ahcVar2.U0(I, linearLayout, TextUtils.equals(shcVar2.a, ahcVar2.W1), shcVar2.b, new Runnable() { // from class: rgc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            shc shcVar22 = shcVar2;
                            ahc ahcVar3 = ahcVar2;
                            switch (b3) {
                                case 0:
                                    ahcVar3.V0();
                                    String str2 = shcVar22.a;
                                    ahcVar3.W1 = str2;
                                    qgc.L0(str2);
                                    ahcVar3.W0();
                                    break;
                                default:
                                    ahcVar3.V0();
                                    String str3 = shcVar22.a;
                                    ahcVar3.W1 = str3;
                                    qgc.L0(str3);
                                    ahcVar3.W0();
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
