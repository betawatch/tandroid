// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sdc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aec b;

    public /* synthetic */ sdc(aec aecVar, byte b) {
        this.a = b;
        this.b = aecVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        aec aecVar = this.b;
        switch (b) {
            case 0:
                aecVar.dismiss();
                break;
            case 1:
                aecVar.dismiss();
                break;
            case 2:
                aecVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = aecVar.T1;
                if (charSequence != null) {
                    aecVar.U1.a(charSequence);
                }
                aecVar.dismiss();
                break;
            default:
                final aec aecVar2 = this.b;
                q06 I = q06.I(aecVar2.c, aecVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(aecVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(aecVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < aecVar2.Y1.length) {
                    aecVar2.T0(I, linearLayout, aecVar2.X1 == i2, aecVar2.Z1[i2], new gi7(aecVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(aecVar2.getContext(), aecVar2.H0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, x2f.o(-1, 8));
                ArrayList o = afc.o(null);
                ArrayList n = afc.n();
                if (!TextUtils.isEmpty(aecVar2.W1)) {
                    aecVar2.T0(I, linearLayout, true, qdc.A0(qdc.F0(aecVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final sec secVar = (sec) o.get(i3);
                    if (!TextUtils.equals(secVar.a, aecVar2.W1)) {
                        String str = secVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        aecVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: rdc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                sec secVar2 = secVar;
                                aec aecVar3 = aecVar2;
                                switch (b3) {
                                    case 0:
                                        aecVar3.U0();
                                        String str2 = secVar2.a;
                                        aecVar3.W1 = str2;
                                        qdc.K0(str2);
                                        aecVar3.V0();
                                        break;
                                    default:
                                        aecVar3.U0();
                                        String str3 = secVar2.a;
                                        aecVar3.W1 = str3;
                                        qdc.K0(str3);
                                        aecVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(aecVar2.getContext(), aecVar2.H0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, x2f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final sec secVar2 = (sec) obj;
                    aecVar2.T0(I, linearLayout, TextUtils.equals(secVar2.a, aecVar2.W1), secVar2.b, new Runnable() { // from class: rdc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            sec secVar22 = secVar2;
                            aec aecVar3 = aecVar2;
                            switch (b3) {
                                case 0:
                                    aecVar3.U0();
                                    String str2 = secVar22.a;
                                    aecVar3.W1 = str2;
                                    qdc.K0(str2);
                                    aecVar3.V0();
                                    break;
                                default:
                                    aecVar3.U0();
                                    String str3 = secVar22.a;
                                    aecVar3.W1 = str3;
                                    qdc.K0(str3);
                                    aecVar3.V0();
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
