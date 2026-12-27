// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sbb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gcb b;

    public /* synthetic */ sbb(gcb gcbVar, byte b) {
        this.a = b;
        this.b = gcbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ecb ecbVar;
        byte b = this.a;
        gcb gcbVar = this.b;
        switch (b) {
            case 0:
                if (gcbVar.T.getAlpha() >= 1.0f) {
                    gcbVar.k0.run();
                    break;
                }
                break;
            case 1:
                if (gcbVar.T.getAlpha() >= 1.0f) {
                    gcbVar.k0.run();
                    break;
                }
                break;
            case 2:
                gcbVar.c((vbb) view);
                break;
            case 3:
                gcbVar.c((vbb) view);
                break;
            default:
                ecb ecbVar2 = (ecb) view;
                if (!ecbVar2.n) {
                    TL_stars.StarGift starGift = ecbVar2.r;
                    if (starGift == null) {
                        starGift = null;
                    }
                    boolean z = true;
                    if (starGift != null && !ecbVar2.s) {
                        ecbVar2.a(null, true);
                        gcbVar.e(true);
                        break;
                    } else {
                        int i = 0;
                        while (true) {
                            ecb[] ecbVarArr = gcbVar.n;
                            if (i < ecbVarArr.length && (ecbVar = ecbVarArr[i]) != view) {
                                if (ecbVar != null) {
                                    TL_stars.StarGift starGift2 = ecbVar.r;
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
                        gcbVar.j0.a(new qt9(gcbVar, ecbVar2, (byte) 18), Boolean.valueOf(z));
                        break;
                    }
                } else {
                    Runnable runnable = gcbVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
