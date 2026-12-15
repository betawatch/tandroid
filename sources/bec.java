// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bec implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jec b;

    public /* synthetic */ bec(jec jecVar, byte b) {
        this.a = b;
        this.b = jecVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        jec jecVar = this.b;
        switch (b) {
            case 0:
                jecVar.dismiss();
                break;
            case 1:
                jecVar.dismiss();
                break;
            case 2:
                jecVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = jecVar.T1;
                if (charSequence != null) {
                    jecVar.U1.a(charSequence);
                }
                jecVar.dismiss();
                break;
            default:
                final jec jecVar2 = this.b;
                t06 I = t06.I(jecVar2.c, jecVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(jecVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(jecVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < jecVar2.Y1.length) {
                    jecVar2.T0(I, linearLayout, jecVar2.X1 == i2, jecVar2.Z1[i2], new ki7(jecVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(jecVar2.getContext(), jecVar2.H0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, j3f.o(-1, 8));
                ArrayList o = jfc.o(null);
                ArrayList n = jfc.n();
                if (!TextUtils.isEmpty(jecVar2.W1)) {
                    jecVar2.T0(I, linearLayout, true, zdc.A0(zdc.F0(jecVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final bfc bfcVar = (bfc) o.get(i3);
                    if (!TextUtils.equals(bfcVar.a, jecVar2.W1)) {
                        String str = bfcVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        jecVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: aec
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                bfc bfcVar2 = bfcVar;
                                jec jecVar3 = jecVar2;
                                switch (b3) {
                                    case 0:
                                        jecVar3.U0();
                                        String str2 = bfcVar2.a;
                                        jecVar3.W1 = str2;
                                        zdc.K0(str2);
                                        jecVar3.V0();
                                        break;
                                    default:
                                        jecVar3.U0();
                                        String str3 = bfcVar2.a;
                                        jecVar3.W1 = str3;
                                        zdc.K0(str3);
                                        jecVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(jecVar2.getContext(), jecVar2.H0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, j3f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final bfc bfcVar2 = (bfc) obj;
                    jecVar2.T0(I, linearLayout, TextUtils.equals(bfcVar2.a, jecVar2.W1), bfcVar2.b, new Runnable() { // from class: aec
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            bfc bfcVar22 = bfcVar2;
                            jec jecVar3 = jecVar2;
                            switch (b3) {
                                case 0:
                                    jecVar3.U0();
                                    String str2 = bfcVar22.a;
                                    jecVar3.W1 = str2;
                                    zdc.K0(str2);
                                    jecVar3.V0();
                                    break;
                                default:
                                    jecVar3.U0();
                                    String str3 = bfcVar22.a;
                                    jecVar3.W1 = str3;
                                    zdc.K0(str3);
                                    jecVar3.V0();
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
