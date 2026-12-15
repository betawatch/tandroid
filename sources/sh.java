// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ sh(FrameLayout frameLayout, ayb aybVar, vy0 vy0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, cg7 cg7Var) {
        this.c = frameLayout;
        this.d = aybVar;
        this.e = vy0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = cg7Var;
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
                xu3 xu3Var = (xu3) obj2;
                ckd ckdVar = (ckd) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (dk.c(null, (py7) obj4, (py7) callback, (py7) viewGroup, (py7) obj3) / 1000);
                int i = iArr[0];
                yw3 yw3Var = (yw3) xu3Var.c;
                int i2 = xu3Var.a;
                int i3 = xu3Var.b;
                Editable text = yw3Var.getText();
                xwb xwbVar = new xwb();
                xwbVar.a |= 128;
                xwbVar.b = i2;
                xwbVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new ls4(text.subSequence(i2, i3).toString(), xwbVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                ww3 ww3Var = yw3Var.U1;
                if (ww3Var != null) {
                    ww3Var.e();
                }
                ((vy0) ckdVar.a).w0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                ayb aybVar = (ayb) obj4;
                vy0 vy0Var = (vy0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                cg7 cg7Var = (cg7) obj;
                byte b2 = 2;
                if (glc.h(glc.t0).p()) {
                    t06 I = t06.I(vy0Var.c, aybVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new ql7(iArr2, iArr[i4], cg7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new m41(frameLayout, aybVar).Q(R.raw.star_premium_2, 36, bm.Q2(ii6.M0(2131748215, null), -1, 2, new vc((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ sh(boolean[] zArr, py7 py7Var, py7 py7Var2, py7 py7Var3, py7 py7Var4, xu3 xu3Var, int[] iArr, ckd ckdVar) {
        this.c = zArr;
        this.d = py7Var;
        this.e = py7Var2;
        this.f = py7Var3;
        this.h = py7Var4;
        this.n = xu3Var;
        this.b = iArr;
        this.r = ckdVar;
    }
}
