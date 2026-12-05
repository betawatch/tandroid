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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f4d extends sd9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public f4d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 0;
    }

    @Override // yd9
    public final int b() {
        return this.d.a;
    }

    @Override // yd9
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
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        nsa nsaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 == 0) {
            dsb dsbVar = (dsb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                dsbVar.o(R.drawable.msg_photos, ag6.M0(2131745328, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                dsbVar.o(R.drawable.msg_palette, ag6.M0(2131745210, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                dsbVar.k(ag6.M0(2131745779, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    dsbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    dsbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                tsb tsbVar = (tsb) view;
                if (i == wallpapersListActivity.f) {
                    tsbVar.setText(ag6.M0(2131745776, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        tsbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        g3d g3dVar = (g3d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        g3dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                gvb gvbVar = lvb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == lvb.Y0(wallPaperSettings.background_color) && wallpapersListActivity.R == lvb.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == lvb.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == lvb.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == pl.s1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(lvb.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof d4d) {
                    d4d d4dVar = (d4d) obj2;
                    if (!"d".equals(d4dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(d4dVar.a)) {
                        if (d4dVar.b == wallpapersListActivity.Q) {
                            int i8 = d4dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (d4dVar.d == wallpapersListActivity.S) {
                                    if (d4dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, d4dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = d4dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = d4dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof e4d) && wallpapersListActivity.P.equals(((e4d) obj2).a)) ? obj2 : null;
                }
            }
            g3dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            nsaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (nsaVar.M()) {
                g3dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                g3dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View dsbVar;
        Context context = this.c;
        if (i == 0) {
            dsbVar = new dsb(context);
        } else if (i != 3) {
            dsbVar = new t32(this, context, (byte) 1);
            dsbVar.setTag(-33024);
        } else {
            dsbVar = new tsb(context);
        }
        return new dd9(dsbVar);
    }
}
