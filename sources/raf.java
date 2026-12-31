// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class raf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zaf b;

    public /* synthetic */ raf(zaf zafVar, byte b) {
        this.a = b;
        this.b = zafVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zaf zafVar = this.b;
        switch (b) {
            case 0:
                zafVar.dismiss();
                break;
            case 1:
                zafVar.dismiss();
                break;
            case 2:
                zafVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = zafVar.W1;
                if (charSequence != null) {
                    zafVar.X1.a(charSequence);
                }
                zafVar.dismiss();
                break;
            default:
                final zaf zafVar2 = this.b;
                wx5 I = wx5.I(zafVar2.c, zafVar2.K0, view);
                I.p0 = pm.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(zafVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(zafVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < zafVar2.b2.length) {
                    zafVar2.U0(I, linearLayout, zafVar2.a2 == i2, zafVar2.c2[i2], new y9f(zafVar2, i2, b2));
                    i2++;
                }
                View l8Var = new l8(zafVar2.getContext(), zafVar2.K0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, g2i.o(-1, 8));
                ArrayList q = ecf.q(null);
                ArrayList p = ecf.p();
                if (!TextUtils.isEmpty(zafVar2.Z1)) {
                    zafVar2.U0(I, linearLayout, true, paf.A0(paf.H0(zafVar2.Z1, null, null)), null);
                }
                int size = q.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final xbf xbfVar = (xbf) q.get(i3);
                    if (!TextUtils.equals(xbfVar.a, zafVar2.Z1)) {
                        String str = xbfVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        zafVar2.U0(I, linearLayout, false, str, new Runnable() { // from class: qaf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                xbf xbfVar2 = xbfVar;
                                zaf zafVar3 = zafVar2;
                                switch (b3) {
                                    case 0:
                                        zafVar3.V0();
                                        String str2 = xbfVar2.a;
                                        zafVar3.Z1 = str2;
                                        paf.P0(str2);
                                        zafVar3.W0();
                                        break;
                                    default:
                                        zafVar3.V0();
                                        String str3 = xbfVar2.a;
                                        zafVar3.Z1 = str3;
                                        paf.P0(str3);
                                        zafVar3.W0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(zafVar2.getContext(), zafVar2.K0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, g2i.o(-1, 8));
                int size2 = p.size();
                while (i < size2) {
                    Object obj = p.get(i);
                    i++;
                    final xbf xbfVar2 = (xbf) obj;
                    zafVar2.U0(I, linearLayout, TextUtils.equals(xbfVar2.a, zafVar2.Z1), xbfVar2.b, new Runnable() { // from class: qaf
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            xbf xbfVar22 = xbfVar2;
                            zaf zafVar3 = zafVar2;
                            switch (b3) {
                                case 0:
                                    zafVar3.V0();
                                    String str2 = xbfVar22.a;
                                    zafVar3.Z1 = str2;
                                    paf.P0(str2);
                                    zafVar3.W0();
                                    break;
                                default:
                                    zafVar3.V0();
                                    String str3 = xbfVar22.a;
                                    zafVar3.Z1 = str3;
                                    paf.P0(str3);
                                    zafVar3.W0();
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
