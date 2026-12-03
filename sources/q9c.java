// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q9c implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y9c b;

    public /* synthetic */ q9c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        y9c y9cVar = this.b;
        switch (b) {
            case 0:
                y9cVar.dismiss();
                break;
            case 1:
                y9cVar.dismiss();
                break;
            case 2:
                y9cVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = y9cVar.T1;
                if (charSequence != null) {
                    y9cVar.U1.a(charSequence);
                }
                y9cVar.dismiss();
                break;
            default:
                final y9c y9cVar2 = this.b;
                by5 I = by5.I(y9cVar2.c, y9cVar2.H0, view);
                I.i0 = ol.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(y9cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(y9cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < y9cVar2.Y1.length) {
                    y9cVar2.T0(I, linearLayout, y9cVar2.X1 == i2, y9cVar2.Z1[i2], new mi7(y9cVar2, i2, (byte) 25));
                    i2++;
                }
                View j8Var = new j8(y9cVar2.getContext(), y9cVar2.H0);
                j8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var, sye.o(-1, 8));
                ArrayList n = yac.n(null);
                ArrayList m = yac.m();
                if (!TextUtils.isEmpty(y9cVar2.W1)) {
                    y9cVar2.T0(I, linearLayout, true, o9c.z0(o9c.E0(y9cVar2.W1, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final rac racVar = (rac) n.get(i3);
                    if (!TextUtils.equals(racVar.a, y9cVar2.W1)) {
                        String str = racVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        y9cVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: p9c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                rac racVar2 = racVar;
                                y9c y9cVar3 = y9cVar2;
                                switch (b3) {
                                    case 0:
                                        y9cVar3.U0();
                                        String str2 = racVar2.a;
                                        y9cVar3.W1 = str2;
                                        o9c.J0(str2);
                                        y9cVar3.V0();
                                        break;
                                    default:
                                        y9cVar3.U0();
                                        String str3 = racVar2.a;
                                        y9cVar3.W1 = str3;
                                        o9c.J0(str3);
                                        y9cVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(y9cVar2.getContext(), y9cVar2.H0);
                j8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var2, sye.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final rac racVar2 = (rac) obj;
                    y9cVar2.T0(I, linearLayout, TextUtils.equals(racVar2.a, y9cVar2.W1), racVar2.b, new Runnable() { // from class: p9c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            rac racVar22 = racVar2;
                            y9c y9cVar3 = y9cVar2;
                            switch (b3) {
                                case 0:
                                    y9cVar3.U0();
                                    String str2 = racVar22.a;
                                    y9cVar3.W1 = str2;
                                    o9c.J0(str2);
                                    y9cVar3.V0();
                                    break;
                                default:
                                    y9cVar3.U0();
                                    String str3 = racVar22.a;
                                    y9cVar3.W1 = str3;
                                    o9c.J0(str3);
                                    y9cVar3.V0();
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
