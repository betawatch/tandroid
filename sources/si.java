// default package

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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

    public /* synthetic */ si(FrameLayout frameLayout, krd krdVar, d01 d01Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, dm7 dm7Var) {
        this.c = frameLayout;
        this.d = krdVar;
        this.e = d01Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = dm7Var;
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
                my3 my3Var = (my3) obj2;
                mgf mgfVar = (mgf) obj;
                ((boolean[]) obj5)[0] = false;
                int c = (int) (dl.c(null, (c68) obj4, (c68) callback, (c68) viewGroup, (c68) obj3) / 1000);
                int i = iArr[0];
                o04 o04Var = (o04) my3Var.c;
                int i2 = my3Var.a;
                int i3 = my3Var.b;
                Editable text = o04Var.getText();
                gqd gqdVar = new gqd();
                gqdVar.a |= 128;
                gqdVar.b = i2;
                gqdVar.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = c;
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new fx4(text.subSequence(i2, i3).toString(), gqdVar, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                m04 m04Var = o04Var.X1;
                if (m04Var != null) {
                    m04Var.h();
                }
                ((d01) mgfVar.b).z0.run();
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                krd krdVar = (krd) obj4;
                d01 d01Var = (d01) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                dm7 dm7Var = (dm7) obj;
                byte b2 = 2;
                if (mfe.h(mfe.w0).p()) {
                    y66 I = y66.I(d01Var.c, krdVar, frameLayout2);
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        I.b(0, strArr[i4], new ps7(iArr2, iArr[i4], dm7Var, b2), false);
                    }
                    I.i = (byte) 1;
                    I.c0();
                    break;
                } else {
                    new x51(frameLayout, krdVar).Q(R.raw.star_premium_2, 36, an.S2(qo6.M0(2131748136, null), -1, 2, new wd((byte) 1), null)).j();
                    break;
                }
        }
    }

    public /* synthetic */ si(boolean[] zArr, c68 c68Var, c68 c68Var2, c68 c68Var3, c68 c68Var4, my3 my3Var, int[] iArr, mgf mgfVar) {
        this.c = zArr;
        this.d = c68Var;
        this.e = c68Var2;
        this.f = c68Var3;
        this.h = c68Var4;
        this.n = my3Var;
        this.b = iArr;
        this.r = mgfVar;
    }
}
