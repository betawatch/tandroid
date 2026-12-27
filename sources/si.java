// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ si(FrameLayout frameLayout, bqd bqdVar, d01 d01Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, ol7 ol7Var) {
        this.c = frameLayout;
        this.d = bqdVar;
        this.e = d01Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = ol7Var;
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
                ly3 ly3Var = (ly3) obj2;
                xef xefVar = (xef) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (dl.c(null, (o58) obj4, (o58) callback, (o58) viewGroup, (o58) obj3) / 1000);
                int i = iArr[0];
                n04 n04Var = (n04) ly3Var.c;
                int i2 = ly3Var.a;
                int i3 = ly3Var.b;
                Editable text = n04Var.getText();
                xod xodVar = new xod();
                xodVar.a |= 128;
                xodVar.b = i2;
                xodVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new ex4(text.subSequence(i2, i3).toString(), xodVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                l04 l04Var = n04Var.X1;
                if (l04Var != null) {
                    l04Var.h();
                }
                ((d01) xefVar.b).z0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                bqd bqdVar = (bqd) obj4;
                d01 d01Var = (d01) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                ol7 ol7Var = (ol7) obj;
                byte b2 = 2;
                if (aee.h(aee.w0).p()) {
                    w66 I = w66.I(d01Var.c, bqdVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new bs7(iArr2, iArr[i4], ol7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new w51(frameLayout, bqdVar).Q(R.raw.star_premium_2, 36, an.S2(oo6.M0(2131748136, null), -1, 2, new wd((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ si(boolean[] zArr, o58 o58Var, o58 o58Var2, o58 o58Var3, o58 o58Var4, ly3 ly3Var, int[] iArr, xef xefVar) {
        this.c = zArr;
        this.d = o58Var;
        this.e = o58Var2;
        this.f = o58Var3;
        this.h = o58Var4;
        this.n = ly3Var;
        this.b = iArr;
        this.r = xefVar;
    }
}
