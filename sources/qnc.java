// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qnc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ync b;

    public /* synthetic */ qnc(ync yncVar, byte b) {
        this.a = b;
        this.b = yncVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ync yncVar = this.b;
        switch (b) {
            case 0:
                yncVar.dismiss();
                break;
            case 1:
                yncVar.dismiss();
                break;
            case 2:
                yncVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = yncVar.W1;
                if (charSequence != null) {
                    yncVar.X1.a(charSequence);
                }
                yncVar.dismiss();
                break;
            default:
                final ync yncVar2 = this.b;
                d76 I = d76.I(yncVar2.c, yncVar2.K0, view);
                I.p0 = cn.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(yncVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(yncVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < yncVar2.b2.length) {
                    yncVar2.U0(I, linearLayout, yncVar2.a2 == i2, yncVar2.c2[i2], new pr7(yncVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(yncVar2.getContext(), yncVar2.K0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, eff.o(-1, 8));
                ArrayList o = yoc.o(null);
                ArrayList n = yoc.n();
                if (!TextUtils.isEmpty(yncVar2.Z1)) {
                    yncVar2.U0(I, linearLayout, true, onc.B0(onc.G0(yncVar2.Z1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final qoc qocVar = (qoc) o.get(i3);
                    if (!TextUtils.equals(qocVar.a, yncVar2.Z1)) {
                        String str = qocVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        yncVar2.U0(I, linearLayout, false, str, new Runnable() { // from class: pnc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                qoc qocVar2 = qocVar;
                                ync yncVar3 = yncVar2;
                                switch (b3) {
                                    case 0:
                                        yncVar3.V0();
                                        String str2 = qocVar2.a;
                                        yncVar3.Z1 = str2;
                                        onc.L0(str2);
                                        yncVar3.W0();
                                        break;
                                    default:
                                        yncVar3.V0();
                                        String str3 = qocVar2.a;
                                        yncVar3.Z1 = str3;
                                        onc.L0(str3);
                                        yncVar3.W0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(yncVar2.getContext(), yncVar2.K0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, eff.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final qoc qocVar2 = (qoc) obj;
                    yncVar2.U0(I, linearLayout, TextUtils.equals(qocVar2.a, yncVar2.Z1), qocVar2.b, new Runnable() { // from class: pnc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            qoc qocVar22 = qocVar2;
                            ync yncVar3 = yncVar2;
                            switch (b3) {
                                case 0:
                                    yncVar3.V0();
                                    String str2 = qocVar22.a;
                                    yncVar3.Z1 = str2;
                                    onc.L0(str2);
                                    yncVar3.W0();
                                    break;
                                default:
                                    yncVar3.V0();
                                    String str3 = qocVar22.a;
                                    yncVar3.Z1 = str3;
                                    onc.L0(str3);
                                    yncVar3.W0();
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
