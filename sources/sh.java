// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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

    public /* synthetic */ sh(FrameLayout frameLayout, rxb rxbVar, vy0 vy0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, yf7 yf7Var) {
        this.c = frameLayout;
        this.d = rxbVar;
        this.e = vy0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = yf7Var;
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
                uu3 uu3Var = (uu3) obj2;
                rjd rjdVar = (rjd) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (dk.c(null, (ly7) obj4, (ly7) callback, (ly7) viewGroup, (ly7) obj3) / 1000);
                int i = iArr[0];
                vw3 vw3Var = (vw3) uu3Var.c;
                int i2 = uu3Var.a;
                int i3 = uu3Var.b;
                Editable text = vw3Var.getText();
                owb owbVar = new owb();
                owbVar.a |= 128;
                owbVar.b = i2;
                owbVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new is4(text.subSequence(i2, i3).toString(), owbVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                tw3 tw3Var = vw3Var.U1;
                if (tw3Var != null) {
                    tw3Var.e();
                }
                ((vy0) rjdVar.a).w0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                rxb rxbVar = (rxb) obj4;
                vy0 vy0Var = (vy0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                yf7 yf7Var = (yf7) obj;
                byte b2 = 2;
                if (wkc.h(wkc.t0).p()) {
                    q06 I = q06.I(vy0Var.c, rxbVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new ml7(iArr2, iArr[i4], yf7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new m41(frameLayout, rxbVar).Q(R.raw.star_premium_2, 36, bm.Q2(fi6.M0(2131748215, null), -1, 2, new vc((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ sh(boolean[] zArr, ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3, ly7 ly7Var4, uu3 uu3Var, int[] iArr, rjd rjdVar) {
        this.c = zArr;
        this.d = ly7Var;
        this.e = ly7Var2;
        this.f = ly7Var3;
        this.h = ly7Var4;
        this.n = uu3Var;
        this.b = iArr;
        this.r = rjdVar;
    }
}
