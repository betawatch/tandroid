// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c8e implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l8e b;

    public /* synthetic */ c8e(l8e l8eVar, byte b) {
        this.a = b;
        this.b = l8eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        l8e l8eVar = this.b;
        switch (b) {
            case 0:
                l8eVar.dismiss();
                break;
            case 1:
                l8eVar.dismiss();
                break;
            case 2:
                l8eVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = l8eVar.W1;
                if (charSequence != null) {
                    l8eVar.X1.a(charSequence);
                }
                l8eVar.dismiss();
                break;
            default:
                final l8e l8eVar2 = this.b;
                y66 I = y66.I(l8eVar2.c, l8eVar2.K0, view);
                I.p0 = an.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(l8eVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(l8eVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < l8eVar2.b2.length) {
                    l8eVar2.U0(I, linearLayout, l8eVar2.a2 == i2, l8eVar2.c2[i2], new xr7(l8eVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(l8eVar2.getContext(), l8eVar2.K0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, tzg.o(-1, 8));
                ArrayList o = l9e.o(null);
                ArrayList n = l9e.n();
                if (!TextUtils.isEmpty(l8eVar2.Z1)) {
                    l8eVar2.U0(I, linearLayout, true, a8e.B0(a8e.G0(l8eVar2.Z1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final d9e d9eVar = (d9e) o.get(i3);
                    if (!TextUtils.equals(d9eVar.a, l8eVar2.Z1)) {
                        String str = d9eVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        l8eVar2.U0(I, linearLayout, false, str, new Runnable() { // from class: b8e
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                d9e d9eVar2 = d9eVar;
                                l8e l8eVar3 = l8eVar2;
                                switch (b3) {
                                    case 0:
                                        l8eVar3.V0();
                                        String str2 = d9eVar2.a;
                                        l8eVar3.Z1 = str2;
                                        a8e.L0(str2);
                                        l8eVar3.W0();
                                        break;
                                    default:
                                        l8eVar3.V0();
                                        String str3 = d9eVar2.a;
                                        l8eVar3.Z1 = str3;
                                        a8e.L0(str3);
                                        l8eVar3.W0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(l8eVar2.getContext(), l8eVar2.K0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, tzg.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final d9e d9eVar2 = (d9e) obj;
                    l8eVar2.U0(I, linearLayout, TextUtils.equals(d9eVar2.a, l8eVar2.Z1), d9eVar2.b, new Runnable() { // from class: b8e
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            d9e d9eVar22 = d9eVar2;
                            l8e l8eVar3 = l8eVar2;
                            switch (b3) {
                                case 0:
                                    l8eVar3.V0();
                                    String str2 = d9eVar22.a;
                                    l8eVar3.Z1 = str2;
                                    a8e.L0(str2);
                                    l8eVar3.W0();
                                    break;
                                default:
                                    l8eVar3.V0();
                                    String str3 = d9eVar22.a;
                                    l8eVar3.Z1 = str3;
                                    a8e.L0(str3);
                                    l8eVar3.W0();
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
