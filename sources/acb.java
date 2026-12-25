// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class acb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mcb b;

    public /* synthetic */ acb(mcb mcbVar, byte b) {
        this.a = b;
        this.b = mcbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kcb kcbVar;
        byte b = this.a;
        mcb mcbVar = this.b;
        switch (b) {
            case 0:
                if (mcbVar.T.getAlpha() >= 1.0f) {
                    mcbVar.k0.run();
                    break;
                }
                break;
            case 1:
                if (mcbVar.T.getAlpha() >= 1.0f) {
                    mcbVar.k0.run();
                    break;
                }
                break;
            case 2:
                mcbVar.c((ccb) view);
                break;
            case 3:
                mcbVar.c((ccb) view);
                break;
            default:
                kcb kcbVar2 = (kcb) view;
                if (!kcbVar2.n) {
                    TL_stars.StarGift starGift = kcbVar2.r;
                    if (starGift == null) {
                        starGift = null;
                    }
                    boolean z = true;
                    if (starGift != null && !kcbVar2.s) {
                        kcbVar2.a(null, true);
                        mcbVar.e(true);
                        break;
                    } else {
                        int i = 0;
                        while (true) {
                            kcb[] kcbVarArr = mcbVar.n;
                            if (i < kcbVarArr.length && (kcbVar = kcbVarArr[i]) != view) {
                                if (kcbVar != null) {
                                    TL_stars.StarGift starGift2 = kcbVar.r;
                                    if (starGift2 == null) {
                                        starGift2 = null;
                                    }
                                    if (starGift2 != null) {
                                        z = false;
                                    }
                                }
                                i++;
                            }
                        }
                        mcbVar.j0.a(new ut9(mcbVar, kcbVar2, (byte) 18), Boolean.valueOf(z));
                        break;
                    }
                } else {
                    Runnable runnable = mcbVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
