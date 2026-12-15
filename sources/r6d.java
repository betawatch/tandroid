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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r6d extends zf9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public r6d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 0;
    }

    @Override // fg9
    public final int b() {
        return this.d.a;
    }

    @Override // fg9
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
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        yua yuaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        if (i3 == 0) {
            pub pubVar = (pub) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                pubVar.o(R.drawable.msg_photos, fi6.M0(2131745290, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                pubVar.o(R.drawable.msg_palette, fi6.M0(2131745172, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                pubVar.k(fi6.M0(2131745747, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    pubVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    pubVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                fvb fvbVar = (fvb) view;
                if (i == wallpapersListActivity.f) {
                    fvbVar.setText(fi6.M0(2131745744, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        fvbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        r5d r5dVar = (r5d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        r5dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                qxb qxbVar = vxb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == vxb.Y0(wallPaperSettings.background_color) && wallpapersListActivity.R == vxb.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == vxb.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == vxb.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == bm.t1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(vxb.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof p6d) {
                    p6d p6dVar = (p6d) obj2;
                    if (!"d".equals(p6dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(p6dVar.a)) {
                        if (p6dVar.b == wallpapersListActivity.Q) {
                            int i8 = p6dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (p6dVar.d == wallpapersListActivity.S) {
                                    if (p6dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, p6dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = p6dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = p6dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof q6d) && wallpapersListActivity.P.equals(((q6d) obj2).a)) ? obj2 : null;
                }
            }
            r5dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            yuaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (yuaVar.M()) {
                r5dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                r5dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View pubVar;
        Context context = this.c;
        if (i == 0) {
            pubVar = new pub(context);
        } else if (i != 3) {
            pubVar = new y32(this, context, (byte) 1);
            pubVar.setTag(-33024);
        } else {
            pubVar = new fvb(context);
        }
        return new kf9(pubVar);
    }
}
