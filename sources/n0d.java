// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n0d extends qa9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public n0d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 0;
    }

    @Override // xa9
    public final int b() {
        return this.d.a;
    }

    @Override // xa9
    public final int d(int i) {
        int i2;
        WallpapersListActivity wallpapersListActivity = this.d;
        i2 = wallpapersListActivity.uploadImageRow;
        if (i == i2 || i == wallpapersListActivity.h || i == wallpapersListActivity.b || i == wallpapersListActivity.e) {
            return 0;
        }
        return (i == wallpapersListActivity.f || i == wallpapersListActivity.n) ? 3 : 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x014c, code lost:
    
        if (((int) (r6.h * 100.0f)) == ((int) (r13.V * 100.0f))) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0122, code lost:
    
        if (r6.f == r13.U) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0130, code lost:
    
        if (r6.a == null) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0155  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        cpa cpaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        if (i3 == 0) {
            pob pobVar = (pob) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                pobVar.o(R.drawable.msg_photos, xd6.M0(2131745376, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                pobVar.o(R.drawable.msg_palette, xd6.M0(2131745258, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                pobVar.k(xd6.M0(2131745827, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    pobVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    pobVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                fpb fpbVar = (fpb) view;
                if (i == wallpapersListActivity.f) {
                    fpbVar.setText(xd6.M0(2131745824, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        fpbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        rzc rzcVar = (rzc) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        rzcVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                srb srbVar = xrb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == xrb.Y0(wallPaperSettings.background_color) && wallpapersListActivity.R == xrb.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == xrb.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == xrb.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == hl.r1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(xrb.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof l0d) {
                    l0d l0dVar = (l0d) obj2;
                    if (!"d".equals(l0dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(l0dVar.a)) {
                        if (l0dVar.b == wallpapersListActivity.Q) {
                            int i8 = l0dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (l0dVar.d == wallpapersListActivity.S) {
                                    if (l0dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, l0dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = l0dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = l0dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof m0d) && wallpapersListActivity.P.equals(((m0d) obj2).a)) ? obj2 : null;
                }
            }
            rzcVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            cpaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (cpaVar.y()) {
                rzcVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                rzcVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View pobVar;
        Context context = this.c;
        if (i == 0) {
            pobVar = new pob(context);
        } else if (i != 3) {
            pobVar = new q22(this, context, (byte) 1);
            pobVar.setTag(-33024);
        } else {
            pobVar = new fpb(context);
        }
        return new ba9(pobVar);
    }
}
