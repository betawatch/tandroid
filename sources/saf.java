// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class saf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ abf b;

    public /* synthetic */ saf(abf abfVar, byte b) {
        this.a = b;
        this.b = abfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        abf abfVar = this.b;
        switch (b) {
            case 0:
                abfVar.dismiss();
                break;
            case 1:
                abfVar.dismiss();
                break;
            case 2:
                abfVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = abfVar.W1;
                if (charSequence != null) {
                    abfVar.X1.a(charSequence);
                }
                abfVar.dismiss();
                break;
            default:
                final abf abfVar2 = this.b;
                uv5 I = uv5.I(abfVar2.c, abfVar2.K0, view);
                I.p0 = pm.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(abfVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(abfVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < abfVar2.b2.length) {
                    abfVar2.U0(I, linearLayout, abfVar2.a2 == i2, abfVar2.c2[i2], new aaf(abfVar2, i2, b2));
                    i2++;
                }
                View l8Var = new l8(abfVar2.getContext(), abfVar2.K0);
                l8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var, f2i.o(-1, 8));
                ArrayList q = fcf.q(null);
                ArrayList p = fcf.p();
                if (!TextUtils.isEmpty(abfVar2.Z1)) {
                    abfVar2.U0(I, linearLayout, true, qaf.B0(qaf.H0(abfVar2.Z1, null, null)), null);
                }
                int size = q.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final ybf ybfVar = (ybf) q.get(i3);
                    if (!TextUtils.equals(ybfVar.a, abfVar2.Z1)) {
                        String str = ybfVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        abfVar2.U0(I, linearLayout, false, str, new Runnable() { // from class: raf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                ybf ybfVar2 = ybfVar;
                                abf abfVar3 = abfVar2;
                                switch (b3) {
                                    case 0:
                                        abfVar3.V0();
                                        String str2 = ybfVar2.a;
                                        abfVar3.Z1 = str2;
                                        qaf.P0(str2);
                                        abfVar3.W0();
                                        break;
                                    default:
                                        abfVar3.V0();
                                        String str3 = ybfVar2.a;
                                        abfVar3.Z1 = str3;
                                        qaf.P0(str3);
                                        abfVar3.W0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(abfVar2.getContext(), abfVar2.K0);
                l8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(l8Var2, f2i.o(-1, 8));
                int size2 = p.size();
                while (i < size2) {
                    Object obj = p.get(i);
                    i++;
                    final ybf ybfVar2 = (ybf) obj;
                    abfVar2.U0(I, linearLayout, TextUtils.equals(ybfVar2.a, abfVar2.Z1), ybfVar2.b, new Runnable() { // from class: raf
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            ybf ybfVar22 = ybfVar2;
                            abf abfVar3 = abfVar2;
                            switch (b3) {
                                case 0:
                                    abfVar3.V0();
                                    String str2 = ybfVar22.a;
                                    abfVar3.Z1 = str2;
                                    qaf.P0(str2);
                                    abfVar3.W0();
                                    break;
                                default:
                                    abfVar3.V0();
                                    String str3 = ybfVar22.a;
                                    abfVar3.Z1 = str3;
                                    qaf.P0(str3);
                                    abfVar3.W0();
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
