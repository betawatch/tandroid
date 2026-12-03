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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class q2d extends lc9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public q2d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 0;
    }

    @Override // sc9
    public final int b() {
        return this.d.a;
    }

    @Override // sc9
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        bra braVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 == 0) {
            qqb qqbVar = (qqb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                qqbVar.o(R.drawable.msg_photos, qf6.M0(2131745368, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                qqbVar.o(R.drawable.msg_palette, qf6.M0(2131745250, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                qqbVar.k(qf6.M0(2131745819, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    qqbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    qqbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                grb grbVar = (grb) view;
                if (i == wallpapersListActivity.f) {
                    grbVar.setText(qf6.M0(2131745816, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        grbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        q1d q1dVar = (q1d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        q1dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                rtb rtbVar = wtb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == wtb.Y0(wallPaperSettings.background_color) && wallpapersListActivity.R == wtb.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == wtb.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == wtb.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == pl.s1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(wtb.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof o2d) {
                    o2d o2dVar = (o2d) obj2;
                    if (!"d".equals(o2dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(o2dVar.a)) {
                        if (o2dVar.b == wallpapersListActivity.Q) {
                            int i8 = o2dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (o2dVar.d == wallpapersListActivity.S) {
                                    if (o2dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, o2dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = o2dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = o2dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof p2d) && wallpapersListActivity.P.equals(((p2d) obj2).a)) ? obj2 : null;
                }
            }
            q1dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            braVar = ((e) wallpapersListActivity).simpleActionBar;
            if (braVar.M()) {
                q1dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                q1dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View qqbVar;
        Context context = this.c;
        if (i == 0) {
            qqbVar = new qqb(context);
        } else if (i != 3) {
            qqbVar = new u32(this, context, (byte) 1);
            qqbVar.setTag(-33024);
        } else {
            qqbVar = new grb(context);
        }
        return new wb9(qqbVar);
    }
}
