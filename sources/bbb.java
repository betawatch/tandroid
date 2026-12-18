// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bbb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ obb b;

    public /* synthetic */ bbb(obb obbVar, byte b) {
        this.a = b;
        this.b = obbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mbb mbbVar;
        byte b = this.a;
        obb obbVar = this.b;
        switch (b) {
            case 0:
                if (obbVar.T.getAlpha() >= 1.0f) {
                    obbVar.k0.run();
                    break;
                }
                break;
            case 1:
                if (obbVar.T.getAlpha() >= 1.0f) {
                    obbVar.k0.run();
                    break;
                }
                break;
            case 2:
                obbVar.c((dbb) view);
                break;
            case 3:
                obbVar.c((dbb) view);
                break;
            default:
                mbb mbbVar2 = (mbb) view;
                if (!mbbVar2.n) {
                    TL_stars.StarGift starGift = mbbVar2.r;
                    if (starGift == null) {
                        starGift = null;
                    }
                    boolean z = true;
                    if (starGift != null && !mbbVar2.s) {
                        mbbVar2.a(null, true);
                        obbVar.e(true);
                        break;
                    } else {
                        int i = 0;
                        while (true) {
                            mbb[] mbbVarArr = obbVar.n;
                            if (i < mbbVarArr.length && (mbbVar = mbbVarArr[i]) != view) {
                                if (mbbVar != null) {
                                    TL_stars.StarGift starGift2 = mbbVar.r;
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
                        obbVar.j0.a(new tv9(obbVar, mbbVar2, (byte) 13), Boolean.valueOf(z));
                        break;
                    }
                } else {
                    Runnable runnable = obbVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
