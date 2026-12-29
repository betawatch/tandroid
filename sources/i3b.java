// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class i3b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u3b b;

    public /* synthetic */ i3b(u3b u3bVar, byte b) {
        this.a = b;
        this.b = u3bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s3b s3bVar;
        byte b = this.a;
        u3b u3bVar = this.b;
        switch (b) {
            case 0:
                if (u3bVar.T.getAlpha() >= 1.0f) {
                    u3bVar.k0.run();
                    break;
                }
                break;
            case 1:
                if (u3bVar.T.getAlpha() >= 1.0f) {
                    u3bVar.k0.run();
                    break;
                }
                break;
            case 2:
                u3bVar.c((k3b) view);
                break;
            case 3:
                u3bVar.c((k3b) view);
                break;
            default:
                s3b s3bVar2 = (s3b) view;
                if (!s3bVar2.n) {
                    TL_stars.StarGift starGift = s3bVar2.r;
                    if (starGift == null) {
                        starGift = null;
                    }
                    boolean z = true;
                    if (starGift != null && !s3bVar2.s) {
                        s3bVar2.a(null, true);
                        u3bVar.e(true);
                        break;
                    } else {
                        int i = 0;
                        while (true) {
                            s3b[] s3bVarArr = u3bVar.n;
                            if (i < s3bVarArr.length && (s3bVar = s3bVarArr[i]) != view) {
                                if (s3bVar != null) {
                                    TL_stars.StarGift starGift2 = s3bVar.r;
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
                        u3bVar.j0.a(new yn9(u3bVar, s3bVar2, (byte) 17), Boolean.valueOf(z));
                        break;
                    }
                } else {
                    Runnable runnable = u3bVar.l0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
