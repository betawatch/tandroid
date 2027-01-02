// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ui(FrameLayout frameLayout, ave aveVar, ny0 ny0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, v97 v97Var) {
        this.c = frameLayout;
        this.d = aveVar;
        this.e = ny0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = v97Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        int[] iArr = this.b;
        ViewGroup viewGroup = this.f;
        KeyEvent.Callback callback = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ms3 ms3Var = (ms3) obj2;
                t25 t25Var = (t25) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (sk.c(null, (gt7) obj4, (gt7) callback, (gt7) viewGroup, (gt7) obj3) / 1000);
                int i = iArr[0];
                ou3 ou3Var = (ou3) ms3Var.c;
                int i2 = ms3Var.a;
                int i3 = ms3Var.b;
                Editable text = ou3Var.getText();
                ute uteVar = new ute();
                uteVar.a |= 128;
                uteVar.b = i2;
                uteVar.c = i3;
                kdc kdcVar = new kdc();
                kdcVar.date = c;
                ici.a(kdcVar, i);
                try {
                    text.setSpan(new zo4(text.subSequence(i2, i3).toString(), uteVar, kdcVar), i2, i3, 33);
                } catch (Exception unused) {
                }
                mu3 mu3Var = ou3Var.X1;
                if (mu3Var != null) {
                    mu3Var.i();
                }
                ((ny0) t25Var.a).z0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                ave aveVar = (ave) obj4;
                ny0 ny0Var = (ny0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                v97 v97Var = (v97) obj;
                byte b2 = 2;
                if (yhf.h(yhf.w0).p()) {
                    uv5 I = uv5.I(ny0Var.c, aveVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new ce7(iArr2, iArr[i4], v97Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new d41(frameLayout, aveVar).Q(R.raw.star_premium_2, 36, pm.S2(md6.M0(2131748103, null), -1, 2, new ud((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ ui(boolean[] zArr, gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3, gt7 gt7Var4, ms3 ms3Var, int[] iArr, t25 t25Var) {
        this.c = zArr;
        this.d = gt7Var;
        this.e = gt7Var2;
        this.f = gt7Var3;
        this.h = gt7Var4;
        this.n = ms3Var;
        this.b = iArr;
        this.r = t25Var;
    }
}
