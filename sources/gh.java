// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ gh(FrameLayout frameLayout, hvb hvbVar, ly0 ly0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, ed7 ed7Var) {
        this.c = frameLayout;
        this.d = hvbVar;
        this.e = ly0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = ed7Var;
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
                au3 au3Var = (au3) obj2;
                ghd ghdVar = (ghd) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (rj.c(null, (pw7) obj4, (pw7) callback, (pw7) viewGroup, (pw7) obj3) / 1000);
                int i = iArr[0];
                bw3 bw3Var = (bw3) au3Var.c;
                int i2 = au3Var.a;
                int i3 = au3Var.b;
                Editable text = bw3Var.getText();
                cub cubVar = new cub();
                cubVar.a |= 128;
                cubVar.b = i2;
                cubVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new pr4(text.subSequence(i2, i3).toString(), cubVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                zv3 zv3Var = bw3Var.U1;
                if (zv3Var != null) {
                    zv3Var.e();
                }
                ((ly0) ghdVar.a).w0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                hvb hvbVar = (hvb) obj4;
                ly0 ly0Var = (ly0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                ed7 ed7Var = (ed7) obj;
                byte b2 = 2;
                if (nic.h(nic.t0).p()) {
                    ny5 I = ny5.I(ly0Var.c, hvbVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new qj7(iArr2, iArr[i4], ed7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new c41(frameLayout, hvbVar).Q(R.raw.star_premium_2, 36, pl.P2(ag6.M0(2131748240, null), -1, 2, new sc((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ gh(boolean[] zArr, pw7 pw7Var, pw7 pw7Var2, pw7 pw7Var3, pw7 pw7Var4, au3 au3Var, int[] iArr, ghd ghdVar) {
        this.c = zArr;
        this.d = pw7Var;
        this.e = pw7Var2;
        this.f = pw7Var3;
        this.h = pw7Var4;
        this.n = au3Var;
        this.b = iArr;
        this.r = ghdVar;
    }
}
