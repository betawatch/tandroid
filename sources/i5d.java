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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i5d extends gf9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public i5d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 0;
    }

    @Override // mf9
    public final int b() {
        return this.d.a;
    }

    @Override // mf9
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        xta xtaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 == 0) {
            gtb gtbVar = (gtb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                gtbVar.o(R.drawable.msg_photos, kh6.M0(2131745320, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                gtbVar.o(R.drawable.msg_palette, kh6.M0(2131745202, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                gtbVar.k(kh6.M0(2131745771, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    gtbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    gtbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                wtb wtbVar = (wtb) view;
                if (i == wallpapersListActivity.f) {
                    wtbVar.setText(kh6.M0(2131745768, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        wtbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        i4d i4dVar = (i4d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        i4dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                hwb hwbVar = nwb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == nwb.Z0(wallPaperSettings.background_color) && wallpapersListActivity.R == nwb.Z0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == nwb.Z0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == nwb.Z0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == bm.t1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(nwb.T0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof g5d) {
                    g5d g5dVar = (g5d) obj2;
                    if (!"d".equals(g5dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(g5dVar.a)) {
                        if (g5dVar.b == wallpapersListActivity.Q) {
                            int i8 = g5dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (g5dVar.d == wallpapersListActivity.S) {
                                    if (g5dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, g5dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = g5dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = g5dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof h5d) && wallpapersListActivity.P.equals(((h5d) obj2).a)) ? obj2 : null;
                }
            }
            i4dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            xtaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (xtaVar.M()) {
                i4dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                i4dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View gtbVar;
        Context context = this.c;
        if (i == 0) {
            gtbVar = new gtb(context);
        } else if (i != 3) {
            gtbVar = new c42(this, context, (byte) 1);
            gtbVar.setTag(-33024);
        } else {
            gtbVar = new wtb(context);
        }
        return new re9(gtbVar);
    }
}
