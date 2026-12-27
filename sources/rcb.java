// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rcb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fdb b;

    public /* synthetic */ rcb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ddb ddbVar;
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                if (fdbVar.T.getAlpha() >= 1.0f) {
                    fdbVar.k0.run();
                    break;
                }
                break;
            case 1:
                if (fdbVar.T.getAlpha() >= 1.0f) {
                    fdbVar.k0.run();
                    break;
                }
                break;
            case 2:
                fdbVar.c((ucb) view);
                break;
            case 3:
                fdbVar.c((ucb) view);
                break;
            default:
                ddb ddbVar2 = (ddb) view;
                if (!ddbVar2.n) {
                    TL_stars.StarGift starGift = ddbVar2.r;
                    if (starGift == null) {
                        starGift = null;
                    }
                    boolean z = true;
                    if (starGift != null && !ddbVar2.s) {
                        ddbVar2.a(null, true);
                        fdbVar.e(true);
                        break;
                    } else {
                        int i = 0;
                        while (true) {
                            ddb[] ddbVarArr = fdbVar.n;
                            if (i < ddbVarArr.length && (ddbVar = ddbVarArr[i]) != view) {
                                if (ddbVar != null) {
                                    TL_stars.StarGift starGift2 = ddbVar.r;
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
                        fdbVar.j0.a(new pu9(fdbVar, ddbVar2, (byte) 18), Boolean.valueOf(z));
                        break;
                    }
                } else {
                    Runnable runnable = fdbVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
