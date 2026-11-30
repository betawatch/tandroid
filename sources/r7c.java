// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r7c implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7c b;

    public /* synthetic */ r7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                z7cVar.dismiss();
                break;
            case 1:
                z7cVar.dismiss();
                break;
            case 2:
                z7cVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = z7cVar.X1;
                if (charSequence != null) {
                    z7cVar.Y1.a(charSequence);
                }
                z7cVar.dismiss();
                break;
            default:
                final z7c z7cVar2 = this.b;
                jw5 I = jw5.I(z7cVar2.c, z7cVar2.J0, view);
                I.i0 = hl.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(z7cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(z7cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < z7cVar2.c2.length) {
                    z7cVar2.Z0(I, linearLayout, z7cVar2.b2 == i2, z7cVar2.d2[i2], new yg7(z7cVar2, i2, (byte) 23));
                    i2++;
                }
                View j8Var = new j8(z7cVar2.getContext(), z7cVar2.J0);
                j8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var, rwe.o(-1, 8));
                ArrayList n = y8c.n(null);
                ArrayList m = y8c.m();
                if (!TextUtils.isEmpty(z7cVar2.a2)) {
                    z7cVar2.Z0(I, linearLayout, true, p7c.F0(p7c.K0(z7cVar2.a2, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final r8c r8cVar = (r8c) n.get(i3);
                    if (!TextUtils.equals(r8cVar.a, z7cVar2.a2)) {
                        String str = r8cVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        z7cVar2.Z0(I, linearLayout, false, str, new Runnable() { // from class: q7c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                r8c r8cVar2 = r8cVar;
                                z7c z7cVar3 = z7cVar2;
                                switch (b3) {
                                    case 0:
                                        z7cVar3.a1();
                                        String str2 = r8cVar2.a;
                                        z7cVar3.a2 = str2;
                                        p7c.P0(str2);
                                        z7cVar3.b1();
                                        break;
                                    default:
                                        z7cVar3.a1();
                                        String str3 = r8cVar2.a;
                                        z7cVar3.a2 = str3;
                                        p7c.P0(str3);
                                        z7cVar3.b1();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(z7cVar2.getContext(), z7cVar2.J0);
                j8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var2, rwe.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final r8c r8cVar2 = (r8c) obj;
                    z7cVar2.Z0(I, linearLayout, TextUtils.equals(r8cVar2.a, z7cVar2.a2), r8cVar2.b, new Runnable() { // from class: q7c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            r8c r8cVar22 = r8cVar2;
                            z7c z7cVar3 = z7cVar2;
                            switch (b3) {
                                case 0:
                                    z7cVar3.a1();
                                    String str2 = r8cVar22.a;
                                    z7cVar3.a2 = str2;
                                    p7c.P0(str2);
                                    z7cVar3.b1();
                                    break;
                                default:
                                    z7cVar3.a1();
                                    String str3 = r8cVar22.a;
                                    z7cVar3.a2 = str3;
                                    p7c.P0(str3);
                                    z7cVar3.b1();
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
