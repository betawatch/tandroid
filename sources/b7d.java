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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b7d extends cg9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public b7d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 0;
    }

    @Override // ig9
    public final int b() {
        return this.d.a;
    }

    @Override // ig9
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
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        bva bvaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        if (i3 == 0) {
            wub wubVar = (wub) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                wubVar.o(R.drawable.msg_photos, hi6.M0(2131745290, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                wubVar.o(R.drawable.msg_palette, hi6.M0(2131745172, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                wubVar.k(hi6.M0(2131745747, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    wubVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    wubVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                mvb mvbVar = (mvb) view;
                if (i == wallpapersListActivity.f) {
                    mvbVar.setText(hi6.M0(2131745744, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        mvbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        b6d b6dVar = (b6d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        b6dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                xxb xxbVar = cyb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == cyb.Y0(wallPaperSettings.background_color) && wallpapersListActivity.R == cyb.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == cyb.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == cyb.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == bm.t1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(cyb.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof z6d) {
                    z6d z6dVar = (z6d) obj2;
                    if (!"d".equals(z6dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(z6dVar.a)) {
                        if (z6dVar.b == wallpapersListActivity.Q) {
                            int i8 = z6dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (z6dVar.d == wallpapersListActivity.S) {
                                    if (z6dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, z6dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = z6dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = z6dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof a7d) && wallpapersListActivity.P.equals(((a7d) obj2).a)) ? obj2 : null;
                }
            }
            b6dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            bvaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (bvaVar.M()) {
                b6dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                b6dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View wubVar;
        Context context = this.c;
        if (i == 0) {
            wubVar = new wub(context);
        } else if (i != 3) {
            wubVar = new y32(this, context, (byte) 1);
            wubVar.setTag(-33024);
        } else {
            wubVar = new mvb(context);
        }
        return new nf9(wubVar);
    }
}
