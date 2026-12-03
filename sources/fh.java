// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

    public /* synthetic */ fh(FrameLayout frameLayout, stb stbVar, ky0 ky0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, rd7 rd7Var) {
        this.c = frameLayout;
        this.d = stbVar;
        this.e = ky0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = rd7Var;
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
                sfd sfdVar = (sfd) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (qj.c(null, (fv7) obj4, (fv7) callback, (fv7) viewGroup, (fv7) obj3) / 1000);
                int i = iArr[0];
                zv3 zv3Var = (zv3) yt3Var.c;
                int i2 = yt3Var.a;
                int i3 = yt3Var.b;
                Editable text = zv3Var.getText();
                psb psbVar = new psb();
                psbVar.a |= 128;
                psbVar.b = i2;
                psbVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new gr4(text.subSequence(i2, i3).toString(), psbVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                xv3 xv3Var = zv3Var.U1;
                if (xv3Var != null) {
                    xv3Var.o();
                }
                ((ky0) sfdVar.a).w0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                stb stbVar = (stb) obj4;
                ky0 ky0Var = (ky0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                rd7 rd7Var = (rd7) obj;
                byte b2 = 2;
                if (ygc.h(ygc.t0).p()) {
                    cy5 I = cy5.I(ky0Var.c, stbVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new fj7(iArr2, iArr[i4], rd7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new b41(frameLayout, stbVar).Q(R.raw.star_premium_2, 36, ol.O2(pf6.M0(2131748240, null), -1, 2, new rc((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ fh(boolean[] zArr, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, fv7 fv7Var4, yt3 yt3Var, int[] iArr, sfd sfdVar) {
        this.c = zArr;
        this.d = fv7Var;
        this.e = fv7Var2;
        this.f = fv7Var3;
        this.h = fv7Var4;
        this.n = yt3Var;
        this.b = iArr;
        this.r = sfdVar;
    }
}
