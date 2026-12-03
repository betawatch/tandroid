// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ fh(FrameLayout frameLayout, rtb rtbVar, ky0 ky0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, qd7 qd7Var) {
        this.c = frameLayout;
        this.d = rtbVar;
        this.e = ky0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = qd7Var;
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
                yt3 yt3Var = (yt3) obj2;
                rfd rfdVar = (rfd) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (qj.c(null, (ev7) obj4, (ev7) callback, (ev7) viewGroup, (ev7) obj3) / 1000);
                int i = iArr[0];
                zv3 zv3Var = (zv3) yt3Var.c;
                int i2 = yt3Var.a;
                int i3 = yt3Var.b;
                Editable text = zv3Var.getText();
                osb osbVar = new osb();
                osbVar.a |= 128;
                osbVar.b = i2;
                osbVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new fr4(text.subSequence(i2, i3).toString(), osbVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                xv3 xv3Var = zv3Var.U1;
                if (xv3Var != null) {
                    xv3Var.o();
                }
                ((ky0) rfdVar.a).w0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                rtb rtbVar = (rtb) obj4;
                ky0 ky0Var = (ky0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                qd7 qd7Var = (qd7) obj;
                byte b2 = 2;
                if (xgc.h(xgc.t0).p()) {
                    by5 I = by5.I(ky0Var.c, rtbVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new ej7(iArr2, iArr[i4], qd7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new b41(frameLayout, rtbVar).Q(R.raw.star_premium_2, 36, ol.O2(of6.M0(2131748240, null), -1, 2, new rc((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ fh(boolean[] zArr, ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3, ev7 ev7Var4, yt3 yt3Var, int[] iArr, rfd rfdVar) {
        this.c = zArr;
        this.d = ev7Var;
        this.e = ev7Var2;
        this.f = ev7Var3;
        this.h = ev7Var4;
        this.n = yt3Var;
        this.b = iArr;
        this.r = rfdVar;
    }
}
