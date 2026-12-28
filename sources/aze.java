// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aze implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ize b;

    public /* synthetic */ aze(ize izeVar, byte b) {
        this.a = b;
        this.b = izeVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ize izeVar = this.b;
        switch (b) {
            case 0:
                izeVar.dismiss();
                break;
            case 1:
                izeVar.dismiss();
                break;
            case 2:
                izeVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = izeVar.W1;
                if (charSequence != null) {
                    izeVar.X1.a(charSequence);
                }
                izeVar.dismiss();
                break;
            default:
                final ize izeVar2 = this.b;
                g16 I = g16.I(izeVar2.c, izeVar2.K0, view);
                I.p0 = nm.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(izeVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(izeVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < izeVar2.b2.length) {
                    izeVar2.U0(I, linearLayout, izeVar2.a2 == i2, izeVar2.c2[i2], new sk7(izeVar2, i2, (byte) 29));
                    i2++;
                }
                View j8Var = new j8(izeVar2.getContext(), izeVar2.K0);
                j8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var, nqh.o(-1, 8));
                ArrayList o = i0f.o(null);
                ArrayList n = i0f.n();
                if (!TextUtils.isEmpty(izeVar2.Z1)) {
                    izeVar2.U0(I, linearLayout, true, yye.B0(yye.G0(izeVar2.Z1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final a0f a0fVar = (a0f) o.get(i3);
                    if (!TextUtils.equals(a0fVar.a, izeVar2.Z1)) {
                        String str = a0fVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        izeVar2.U0(I, linearLayout, false, str, new Runnable() { // from class: zye
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                a0f a0fVar2 = a0fVar;
                                ize izeVar3 = izeVar2;
                                switch (b3) {
                                    case 0:
                                        izeVar3.V0();
                                        String str2 = a0fVar2.a;
                                        izeVar3.Z1 = str2;
                                        yye.L0(str2);
                                        izeVar3.W0();
                                        break;
                                    default:
                                        izeVar3.V0();
                                        String str3 = a0fVar2.a;
                                        izeVar3.Z1 = str3;
                                        yye.L0(str3);
                                        izeVar3.W0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(izeVar2.getContext(), izeVar2.K0);
                j8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var2, nqh.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final a0f a0fVar2 = (a0f) obj;
                    izeVar2.U0(I, linearLayout, TextUtils.equals(a0fVar2.a, izeVar2.Z1), a0fVar2.b, new Runnable() { // from class: zye
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            a0f a0fVar22 = a0fVar2;
                            ize izeVar3 = izeVar2;
                            switch (b3) {
                                case 0:
                                    izeVar3.V0();
                                    String str2 = a0fVar22.a;
                                    izeVar3.Z1 = str2;
                                    yye.L0(str2);
                                    izeVar3.W0();
                                    break;
                                default:
                                    izeVar3.V0();
                                    String str3 = a0fVar22.a;
                                    izeVar3.Z1 = str3;
                                    yye.L0(str3);
                                    izeVar3.W0();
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
