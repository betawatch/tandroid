// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ri(FrameLayout frameLayout, wie wieVar, dz0 dz0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, cf7 cf7Var) {
        this.c = frameLayout;
        this.d = wieVar;
        this.e = dz0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = cf7Var;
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
                lv3 lv3Var = (lv3) obj2;
                i75 i75Var = (i75) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (qk.c(null, (wy7) obj4, (wy7) callback, (wy7) viewGroup, (wy7) obj3) / 1000);
                int i = iArr[0];
                nx3 nx3Var = (nx3) lv3Var.c;
                int i2 = lv3Var.a;
                int i3 = lv3Var.b;
                Editable text = nx3Var.getText();
                she sheVar = new she();
                sheVar.a |= 128;
                sheVar.b = i2;
                sheVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new gt4(text.subSequence(i2, i3).toString(), sheVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                lx3 lx3Var = nx3Var.X1;
                if (lx3Var != null) {
                    lx3Var.l();
                }
                ((dz0) i75Var.b).z0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                wie wieVar = (wie) obj4;
                dz0 dz0Var = (dz0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                cf7 cf7Var = (cf7) obj;
                byte b2 = 2;
                if (b6f.h(b6f.w0).p()) {
                    g16 I = g16.I(dz0Var.c, wieVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new ll7(iArr2, iArr[i4], cf7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new u41(frameLayout, wieVar).Q(R.raw.star_premium_2, 36, nm.S2(ki6.M0(2131748136, null), -1, 2, new sd((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ ri(boolean[] zArr, wy7 wy7Var, wy7 wy7Var2, wy7 wy7Var3, wy7 wy7Var4, lv3 lv3Var, int[] iArr, i75 i75Var) {
        this.c = zArr;
        this.d = wy7Var;
        this.e = wy7Var2;
        this.f = wy7Var3;
        this.h = wy7Var4;
        this.n = lv3Var;
        this.b = iArr;
        this.r = i75Var;
    }
}
