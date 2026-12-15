// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e3b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q3b b;

    public /* synthetic */ e3b(q3b q3bVar, byte b) {
        this.a = b;
        this.b = q3bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        o3b o3bVar;
        byte b = this.a;
        q3b q3bVar = this.b;
        switch (b) {
            case 0:
                if (q3bVar.Q.getAlpha() >= 1.0f) {
                    q3bVar.h0.run();
                    break;
                }
                break;
            case 1:
                if (q3bVar.Q.getAlpha() >= 1.0f) {
                    q3bVar.h0.run();
                    break;
                }
                break;
            case 2:
                q3bVar.c((g3b) view);
                break;
            case 3:
                q3bVar.c((g3b) view);
                break;
            default:
                o3b o3bVar2 = (o3b) view;
                if (!o3bVar2.n) {
                    TL_stars.StarGift starGift = o3bVar2.r;
                    if (starGift == null) {
                        starGift = null;
                    }
                    boolean z = true;
                    if (starGift != null && !o3bVar2.s) {
                        o3bVar2.a(null, true);
                        q3bVar.e(true);
                        break;
                    } else {
                        int i = 0;
                        while (true) {
                            o3b[] o3bVarArr = q3bVar.n;
                            if (i < o3bVarArr.length && (o3bVar = o3bVarArr[i]) != view) {
                                if (o3bVar != null) {
                                    TL_stars.StarGift starGift2 = o3bVar.r;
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
                        q3bVar.g0.a(new to9(q3bVar, o3bVar2, (byte) 13), Boolean.valueOf(z));
                        break;
                    }
                } else {
                    Runnable runnable = q3bVar.i0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
