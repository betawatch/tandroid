// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lbc implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tbc b;

    public /* synthetic */ lbc(tbc tbcVar, byte b) {
        this.a = b;
        this.b = tbcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tbc tbcVar = this.b;
        switch (b) {
            case 0:
                tbcVar.dismiss();
                break;
            case 1:
                tbcVar.dismiss();
                break;
            case 2:
                tbcVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = tbcVar.T1;
                if (charSequence != null) {
                    tbcVar.U1.a(charSequence);
                }
                tbcVar.dismiss();
                break;
            default:
                final tbc tbcVar2 = this.b;
                sy5 I = sy5.I(tbcVar2.c, tbcVar2.H0, view);
                I.p0 = ul.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(tbcVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(tbcVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < tbcVar2.Y1.length) {
                    tbcVar2.T0(I, linearLayout, tbcVar2.X1 == i2, tbcVar2.Z1[i2], new ej7(tbcVar2, i2, (byte) 28));
                    i2++;
                }
                View l8Var = new l8(tbcVar2.getContext(), tbcVar2.H0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, n0f.o(-1, 8));
                ArrayList o = tcc.o(null);
                ArrayList n = tcc.n();
                if (!TextUtils.isEmpty(tbcVar2.W1)) {
                    tbcVar2.T0(I, linearLayout, true, jbc.A0(jbc.F0(tbcVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final lcc lccVar = (lcc) o.get(i3);
                    if (!TextUtils.equals(lccVar.a, tbcVar2.W1)) {
                        String str = lccVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        tbcVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: kbc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                lcc lccVar2 = lccVar;
                                tbc tbcVar3 = tbcVar2;
                                switch (b3) {
                                    case 0:
                                        tbcVar3.U0();
                                        String str2 = lccVar2.a;
                                        tbcVar3.W1 = str2;
                                        jbc.K0(str2);
                                        tbcVar3.V0();
                                        break;
                                    default:
                                        tbcVar3.U0();
                                        String str3 = lccVar2.a;
                                        tbcVar3.W1 = str3;
                                        jbc.K0(str3);
                                        tbcVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(tbcVar2.getContext(), tbcVar2.H0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, n0f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final lcc lccVar2 = (lcc) obj;
                    tbcVar2.T0(I, linearLayout, TextUtils.equals(lccVar2.a, tbcVar2.W1), lccVar2.b, new Runnable() { // from class: kbc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            lcc lccVar22 = lccVar2;
                            tbc tbcVar3 = tbcVar2;
                            switch (b3) {
                                case 0:
                                    tbcVar3.U0();
                                    String str2 = lccVar22.a;
                                    tbcVar3.W1 = str2;
                                    jbc.K0(str2);
                                    tbcVar3.V0();
                                    break;
                                default:
                                    tbcVar3.U0();
                                    String str3 = lccVar22.a;
                                    tbcVar3.W1 = str3;
                                    jbc.K0(str3);
                                    tbcVar3.V0();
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
