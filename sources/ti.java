// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ ViewGroup f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ti(FrameLayout frameLayout, z6c z6cVar, h01 h01Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, xl7 xl7Var) {
        this.c = frameLayout;
        this.d = z6cVar;
        this.e = h01Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = xl7Var;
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
                qy3 qy3Var = (qy3) obj2;
                wvd wvdVar = (wvd) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (el.c(null, (t58) obj4, (t58) callback, (t58) viewGroup, (t58) obj3) / 1000);
                int i = iArr[0];
                r04 r04Var = (r04) qy3Var.c;
                int i2 = qy3Var.a;
                int i3 = qy3Var.b;
                Editable text = r04Var.getText();
                v5c v5cVar = new v5c();
                v5cVar.a |= 128;
                v5cVar.b = i2;
                v5cVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new jx4(text.subSequence(i2, i3).toString(), v5cVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                p04 p04Var = r04Var.X1;
                if (p04Var != null) {
                    p04Var.u();
                }
                ((h01) wvdVar.b).z0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                z6c z6cVar = (z6c) obj4;
                h01 h01Var = (h01) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                xl7 xl7Var = (xl7) obj;
                byte b2 = 2;
                if (yuc.h(yuc.w0).p()) {
                    d76 I = d76.I(h01Var.c, z6cVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new gs7(iArr2, iArr[i4], xl7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new b61(frameLayout, z6cVar).Q(R.raw.star_premium_2, 36, cn.R2(uo6.M0(2131748136, null), -1, 2, new wd((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ ti(boolean[] zArr, t58 t58Var, t58 t58Var2, t58 t58Var3, t58 t58Var4, qy3 qy3Var, int[] iArr, wvd wvdVar) {
        this.c = zArr;
        this.d = t58Var;
        this.e = t58Var2;
        this.f = t58Var3;
        this.h = t58Var4;
        this.n = qy3Var;
        this.b = iArr;
        this.r = wvdVar;
    }
}
