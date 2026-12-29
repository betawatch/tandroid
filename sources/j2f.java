// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class j2f implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r2f b;

    public /* synthetic */ j2f(r2f r2fVar, byte b) {
        this.a = b;
        this.b = r2fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        r2f r2fVar = this.b;
        switch (b) {
            case 0:
                r2fVar.dismiss();
                break;
            case 1:
                r2fVar.dismiss();
                break;
            case 2:
                r2fVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = r2fVar.W1;
                if (charSequence != null) {
                    r2fVar.X1.a(charSequence);
                }
                r2fVar.dismiss();
                break;
            default:
                final r2f r2fVar2 = this.b;
                h16 I = h16.I(r2fVar2.c, r2fVar2.K0, view);
                I.p0 = nm.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(r2fVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(r2fVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < r2fVar2.b2.length) {
                    r2fVar2.U0(I, linearLayout, r2fVar2.a2 == i2, r2fVar2.c2[i2], new o1f(r2fVar2, i2, b2));
                    i2++;
                }
                View j8Var = new j8(r2fVar2.getContext(), r2fVar2.K0);
                j8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var, euh.o(-1, 8));
                ArrayList q = x3f.q(null);
                ArrayList p = x3f.p();
                if (!TextUtils.isEmpty(r2fVar2.Z1)) {
                    r2fVar2.U0(I, linearLayout, true, h2f.B0(h2f.H0(r2fVar2.Z1, null, null)), null);
                }
                int size = q.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final p3f p3fVar = (p3f) q.get(i3);
                    if (!TextUtils.equals(p3fVar.a, r2fVar2.Z1)) {
                        String str = p3fVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        r2fVar2.U0(I, linearLayout, false, str, new Runnable() { // from class: i2f
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                p3f p3fVar2 = p3fVar;
                                r2f r2fVar3 = r2fVar2;
                                switch (b3) {
                                    case 0:
                                        r2fVar3.V0();
                                        String str2 = p3fVar2.a;
                                        r2fVar3.Z1 = str2;
                                        h2f.P0(str2);
                                        r2fVar3.W0();
                                        break;
                                    default:
                                        r2fVar3.V0();
                                        String str3 = p3fVar2.a;
                                        r2fVar3.Z1 = str3;
                                        h2f.P0(str3);
                                        r2fVar3.W0();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(r2fVar2.getContext(), r2fVar2.K0);
                j8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var2, euh.o(-1, 8));
                int size2 = p.size();
                while (i < size2) {
                    Object obj = p.get(i);
                    i++;
                    final p3f p3fVar2 = (p3f) obj;
                    r2fVar2.U0(I, linearLayout, TextUtils.equals(p3fVar2.a, r2fVar2.Z1), p3fVar2.b, new Runnable() { // from class: i2f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            p3f p3fVar22 = p3fVar2;
                            r2f r2fVar3 = r2fVar2;
                            switch (b3) {
                                case 0:
                                    r2fVar3.V0();
                                    String str2 = p3fVar22.a;
                                    r2fVar3.Z1 = str2;
                                    h2f.P0(str2);
                                    r2fVar3.W0();
                                    break;
                                default:
                                    r2fVar3.V0();
                                    String str3 = p3fVar22.a;
                                    r2fVar3.Z1 = str3;
                                    h2f.P0(str3);
                                    r2fVar3.W0();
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
