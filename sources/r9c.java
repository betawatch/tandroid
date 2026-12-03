// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r9c implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z9c b;

    public /* synthetic */ r9c(z9c z9cVar, byte b) {
        this.a = b;
        this.b = z9cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z9c z9cVar = this.b;
        switch (b) {
            case 0:
                z9cVar.dismiss();
                break;
            case 1:
                z9cVar.dismiss();
                break;
            case 2:
                z9cVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = z9cVar.T1;
                if (charSequence != null) {
                    z9cVar.U1.a(charSequence);
                }
                z9cVar.dismiss();
                break;
            default:
                final z9c z9cVar2 = this.b;
                dy5 I = dy5.I(z9cVar2.c, z9cVar2.H0, view);
                I.i0 = pl.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(z9cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(z9cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < z9cVar2.Y1.length) {
                    z9cVar2.T0(I, linearLayout, z9cVar2.X1 == i2, z9cVar2.Z1[i2], new oi7(z9cVar2, i2, (byte) 25));
                    i2++;
                }
                View j8Var = new j8(z9cVar2.getContext(), z9cVar2.H0);
                j8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var, sye.o(-1, 8));
                ArrayList n = zac.n(null);
                ArrayList m = zac.m();
                if (!TextUtils.isEmpty(z9cVar2.W1)) {
                    z9cVar2.T0(I, linearLayout, true, p9c.z0(p9c.E0(z9cVar2.W1, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final sac sacVar = (sac) n.get(i3);
                    if (!TextUtils.equals(sacVar.a, z9cVar2.W1)) {
                        String str = sacVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        z9cVar2.T0(I, linearLayout, false, str, new Runnable() { // from class: q9c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                sac sacVar2 = sacVar;
                                z9c z9cVar3 = z9cVar2;
                                switch (b3) {
                                    case 0:
                                        z9cVar3.U0();
                                        String str2 = sacVar2.a;
                                        z9cVar3.W1 = str2;
                                        p9c.J0(str2);
                                        z9cVar3.V0();
                                        break;
                                    default:
                                        z9cVar3.U0();
                                        String str3 = sacVar2.a;
                                        z9cVar3.W1 = str3;
                                        p9c.J0(str3);
                                        z9cVar3.V0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(z9cVar2.getContext(), z9cVar2.H0);
                j8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var2, sye.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final sac sacVar2 = (sac) obj;
                    z9cVar2.T0(I, linearLayout, TextUtils.equals(sacVar2.a, z9cVar2.W1), sacVar2.b, new Runnable() { // from class: q9c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            sac sacVar22 = sacVar2;
                            z9c z9cVar3 = z9cVar2;
                            switch (b3) {
                                case 0:
                                    z9cVar3.U0();
                                    String str2 = sacVar22.a;
                                    z9cVar3.W1 = str2;
                                    p9c.J0(str2);
                                    z9cVar3.V0();
                                    break;
                                default:
                                    z9cVar3.U0();
                                    String str3 = sacVar22.a;
                                    z9cVar3.W1 = str3;
                                    p9c.J0(str3);
                                    z9cVar3.V0();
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
