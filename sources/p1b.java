// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class p1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b2b b;

    public /* synthetic */ p1b(b2b b2bVar, byte b) {
        this.a = b;
        this.b = b2bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        z1b z1bVar;
        byte b = this.a;
        b2b b2bVar = this.b;
        switch (b) {
            case 0:
                if (b2bVar.T.getAlpha() >= 1.0f) {
                    b2bVar.k0.run();
                    break;
                }
                break;
            case 1:
                if (b2bVar.T.getAlpha() >= 1.0f) {
                    b2bVar.k0.run();
                    break;
                }
                break;
            case 2:
                b2bVar.c((r1b) view);
                break;
            case 3:
                b2bVar.c((r1b) view);
                break;
            default:
                z1b z1bVar2 = (z1b) view;
                if (!z1bVar2.n) {
                    TL_stars.StarGift starGift = z1bVar2.r;
                    if (starGift == null) {
                        starGift = null;
                    }
                    boolean z = true;
                    if (starGift != null && !z1bVar2.s) {
                        z1bVar2.a(null, true);
                        b2bVar.e(true);
                        break;
                    } else {
                        int i = 0;
                        while (true) {
                            z1b[] z1bVarArr = b2bVar.n;
                            if (i < z1bVarArr.length && (z1bVar = z1bVarArr[i]) != view) {
                                if (z1bVar != null) {
                                    TL_stars.StarGift starGift2 = z1bVar.r;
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
                        b2bVar.j0.a(new jl9(b2bVar, z1bVar2, (byte) 18), Boolean.valueOf(z));
                        break;
                    }
                } else {
                    Runnable runnable = b2bVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
