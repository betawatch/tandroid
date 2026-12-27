// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q6e implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z6e b;

    public /* synthetic */ q6e(z6e z6eVar, byte b) {
        this.a = b;
        this.b = z6eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z6e z6eVar = this.b;
        switch (b) {
            case 0:
                z6eVar.dismiss();
                break;
            case 1:
                z6eVar.dismiss();
                break;
            case 2:
                z6eVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = z6eVar.W1;
                if (charSequence != null) {
                    z6eVar.X1.a(charSequence);
                }
                z6eVar.dismiss();
                break;
            default:
                final z6e z6eVar2 = this.b;
                w66 I = w66.I(z6eVar2.c, z6eVar2.K0, view);
                I.p0 = an.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(z6eVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(z6eVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < z6eVar2.b2.length) {
                    z6eVar2.U0(I, linearLayout, z6eVar2.a2 == i2, z6eVar2.c2[i2], new jr7(z6eVar2, i2, (byte) 29));
                    i2++;
                }
                View l8Var = new l8(z6eVar2.getContext(), z6eVar2.K0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, hyg.o(-1, 8));
                ArrayList o = z7e.o(null);
                ArrayList n = z7e.n();
                if (!TextUtils.isEmpty(z6eVar2.Z1)) {
                    z6eVar2.U0(I, linearLayout, true, o6e.B0(o6e.G0(z6eVar2.Z1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final r7e r7eVar = (r7e) o.get(i3);
                    if (!TextUtils.equals(r7eVar.a, z6eVar2.Z1)) {
                        String str = r7eVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        z6eVar2.U0(I, linearLayout, false, str, new Runnable() { // from class: p6e
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                r7e r7eVar2 = r7eVar;
                                z6e z6eVar3 = z6eVar2;
                                switch (b3) {
                                    case 0:
                                        z6eVar3.V0();
                                        String str2 = r7eVar2.a;
                                        z6eVar3.Z1 = str2;
                                        o6e.L0(str2);
                                        z6eVar3.W0();
                                        break;
                                    default:
                                        z6eVar3.V0();
                                        String str3 = r7eVar2.a;
                                        z6eVar3.Z1 = str3;
                                        o6e.L0(str3);
                                        z6eVar3.W0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(z6eVar2.getContext(), z6eVar2.K0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, hyg.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final r7e r7eVar2 = (r7e) obj;
                    z6eVar2.U0(I, linearLayout, TextUtils.equals(r7eVar2.a, z6eVar2.Z1), r7eVar2.b, new Runnable() { // from class: p6e
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            r7e r7eVar22 = r7eVar2;
                            z6e z6eVar3 = z6eVar2;
                            switch (b3) {
                                case 0:
                                    z6eVar3.V0();
                                    String str2 = r7eVar22.a;
                                    z6eVar3.Z1 = str2;
                                    o6e.L0(str2);
                                    z6eVar3.W0();
                                    break;
                                default:
                                    z6eVar3.V0();
                                    String str3 = r7eVar22.a;
                                    z6eVar3.Z1 = str3;
                                    o6e.L0(str3);
                                    z6eVar3.W0();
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
