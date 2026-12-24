// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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

    public /* synthetic */ ti(FrameLayout frameLayout, h8c h8cVar, i01 i01Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, om7 om7Var) {
        this.c = frameLayout;
        this.d = h8cVar;
        this.e = i01Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = om7Var;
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
                sy3 sy3Var = (sy3) obj2;
                fxd fxdVar = (fxd) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (el.c(null, (h68) obj4, (h68) callback, (h68) viewGroup, (h68) obj3) / 1000);
                int i = iArr[0];
                t04 t04Var = (t04) sy3Var.c;
                int i2 = sy3Var.a;
                int i3 = sy3Var.b;
                Editable text = t04Var.getText();
                c7c c7cVar = new c7c();
                c7cVar.a |= 128;
                c7cVar.b = i2;
                c7cVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new lx4(text.subSequence(i2, i3).toString(), c7cVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                r04 r04Var = t04Var.X1;
                if (r04Var != null) {
                    r04Var.u();
                }
                ((i01) fxdVar.b).z0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                h8c h8cVar = (h8c) obj4;
                i01 i01Var = (i01) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                om7 om7Var = (om7) obj;
                byte b2 = 2;
                if (hwc.h(hwc.w0).p()) {
                    g76 I = g76.I(i01Var.c, h8cVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new us7(iArr2, iArr[i4], om7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new d61(frameLayout, h8cVar).Q(R.raw.star_premium_2, 36, cn.R2(xo6.M0(2131748133, null), -1, 2, new wd((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ ti(boolean[] zArr, h68 h68Var, h68 h68Var2, h68 h68Var3, h68 h68Var4, sy3 sy3Var, int[] iArr, fxd fxdVar) {
        this.c = zArr;
        this.d = h68Var;
        this.e = h68Var2;
        this.f = h68Var3;
        this.h = h68Var4;
        this.n = sy3Var;
        this.b = iArr;
        this.r = fxdVar;
    }
}
