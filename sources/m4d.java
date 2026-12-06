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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m4d extends be9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public m4d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 0;
    }

    @Override // ie9
    public final int b() {
        return this.d.a;
    }

    @Override // ie9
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        ata ataVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 == 0) {
            ksb ksbVar = (ksb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                ksbVar.o(R.drawable.msg_photos, fg6.M0(2131745329, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                ksbVar.o(R.drawable.msg_palette, fg6.M0(2131745211, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                ksbVar.k(fg6.M0(2131745780, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    ksbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    ksbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                atb atbVar = (atb) view;
                if (i == wallpapersListActivity.f) {
                    atbVar.setText(fg6.M0(2131745777, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        atbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        n3d n3dVar = (n3d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        n3dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                mvb mvbVar = svb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == svb.Z0(wallPaperSettings.background_color) && wallpapersListActivity.R == svb.Z0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == svb.Z0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == svb.Z0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == ul.s1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(svb.T0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof k4d) {
                    k4d k4dVar = (k4d) obj2;
                    if (!"d".equals(k4dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(k4dVar.a)) {
                        if (k4dVar.b == wallpapersListActivity.Q) {
                            int i8 = k4dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (k4dVar.d == wallpapersListActivity.S) {
                                    if (k4dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, k4dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = k4dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = k4dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof l4d) && wallpapersListActivity.P.equals(((l4d) obj2).a)) ? obj2 : null;
                }
            }
            n3dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            ataVar = ((e) wallpapersListActivity).simpleActionBar;
            if (ataVar.M()) {
                n3dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                n3dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View ksbVar;
        Context context = this.c;
        if (i == 0) {
            ksbVar = new ksb(context);
        } else if (i != 3) {
            ksbVar = new y32(this, context, (byte) 1);
            ksbVar.setTag(-33024);
        } else {
            ksbVar = new atb(context);
        }
        return new md9(ksbVar);
    }
}
