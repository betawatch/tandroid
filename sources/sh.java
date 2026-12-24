// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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

    public /* synthetic */ sh(FrameLayout frameLayout, k0c k0cVar, ry0 ry0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, og7 og7Var) {
        this.c = frameLayout;
        this.d = k0cVar;
        this.e = ry0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = og7Var;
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
                yu3 yu3Var = (yu3) obj2;
                mnd mndVar = (mnd) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (dk.c(null, (uz7) obj4, (uz7) callback, (uz7) viewGroup, (uz7) obj3) / 1000);
                int i = iArr[0];
                zw3 zw3Var = (zw3) yu3Var.c;
                int i2 = yu3Var.a;
                int i3 = yu3Var.b;
                Editable text = zw3Var.getText();
                gzb gzbVar = new gzb();
                gzbVar.a |= 128;
                gzbVar.b = i2;
                gzbVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new ls4(text.subSequence(i2, i3).toString(), gzbVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                xw3 xw3Var = zw3Var.U1;
                if (xw3Var != null) {
                    xw3Var.p();
                }
                ((ry0) mndVar.b).w0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                k0c k0cVar = (k0c) obj4;
                ry0 ry0Var = (ry0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                og7 og7Var = (og7) obj;
                byte b2 = 2;
                if (znc.h(znc.t0).p()) {
                    g16 I = g16.I(ry0Var.c, k0cVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new um7(iArr2, iArr[i4], og7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new j41(frameLayout, k0cVar).Q(R.raw.star_premium_2, 36, bm.R2(wi6.M0(2131748166, null), -1, 2, new vc((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ sh(boolean[] zArr, uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3, uz7 uz7Var4, yu3 yu3Var, int[] iArr, mnd mndVar) {
        this.c = zArr;
        this.d = uz7Var;
        this.e = uz7Var2;
        this.f = uz7Var3;
        this.h = uz7Var4;
        this.n = yu3Var;
        this.b = iArr;
        this.r = mndVar;
    }
}
