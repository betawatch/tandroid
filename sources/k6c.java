// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k6c implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s6c b;

    public /* synthetic */ k6c(s6c s6cVar, byte b) {
        this.a = b;
        this.b = s6cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        s6c s6cVar = this.b;
        switch (b) {
            case 0:
                s6cVar.dismiss();
                break;
            case 1:
                s6cVar.dismiss();
                break;
            case 2:
                s6cVar.dismiss();
                break;
            case 3:
                CharSequence charSequence = s6cVar.X1;
                if (charSequence != null) {
                    s6cVar.Y1.a(charSequence);
                }
                s6cVar.dismiss();
                break;
            default:
                final s6c s6cVar2 = this.b;
                gv5 I = gv5.I(s6cVar2.c, s6cVar2.J0, view);
                I.i0 = gl.M(450.0f);
                int i = 0;
                I.t = false;
                final byte b2 = 1;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(s6cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(s6cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                int i2 = 0;
                while (i2 < s6cVar2.c2.length) {
                    s6cVar2.Z0(I, linearLayout, s6cVar2.b2 == i2, s6cVar2.d2[i2], new vf7(s6cVar2, i2, (byte) 24));
                    i2++;
                }
                View j8Var = new j8(s6cVar2.getContext(), s6cVar2.J0);
                j8Var.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var, que.o(-1, 8));
                ArrayList n = r7c.n(null);
                ArrayList m = r7c.m();
                if (!TextUtils.isEmpty(s6cVar2.a2)) {
                    s6cVar2.Z0(I, linearLayout, true, i6c.F0(i6c.K0(s6cVar2.a2, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final k7c k7cVar = (k7c) n.get(i3);
                    if (!TextUtils.equals(k7cVar.a, s6cVar2.a2)) {
                        String str = k7cVar.b;
                        final Object[] objArr = null == true ? 1 : 0;
                        s6cVar2.Z0(I, linearLayout, false, str, new Runnable() { // from class: j6c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr;
                                k7c k7cVar2 = k7cVar;
                                s6c s6cVar3 = s6cVar2;
                                switch (b3) {
                                    case 0:
                                        s6cVar3.a1();
                                        String str2 = k7cVar2.a;
                                        s6cVar3.a2 = str2;
                                        i6c.P0(str2);
                                        s6cVar3.b1();
                                        break;
                                    default:
                                        s6cVar3.a1();
                                        String str3 = k7cVar2.a;
                                        s6cVar3.a2 = str3;
                                        i6c.P0(str3);
                                        s6cVar3.b1();
                                        break;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(s6cVar2.getContext(), s6cVar2.J0);
                j8Var2.setTag(R.id.fit_width_tag, 1);
                linearLayout.addView(j8Var2, que.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final k7c k7cVar2 = (k7c) obj;
                    s6cVar2.Z0(I, linearLayout, TextUtils.equals(k7cVar2.a, s6cVar2.a2), k7cVar2.b, new Runnable() { // from class: j6c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            k7c k7cVar22 = k7cVar2;
                            s6c s6cVar3 = s6cVar2;
                            switch (b3) {
                                case 0:
                                    s6cVar3.a1();
                                    String str2 = k7cVar22.a;
                                    s6cVar3.a2 = str2;
                                    i6c.P0(str2);
                                    s6cVar3.b1();
                                    break;
                                default:
                                    s6cVar3.a1();
                                    String str3 = k7cVar22.a;
                                    s6cVar3.a2 = str3;
                                    i6c.P0(str3);
                                    s6cVar3.b1();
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
