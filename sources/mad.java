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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mad extends ai9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public mad(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 0;
    }

    @Override // gi9
    public final int b() {
        return this.d.a;
    }

    @Override // gi9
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        dxa dxaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        if (i3 == 0) {
            gxb gxbVar = (gxb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                gxbVar.o(R.drawable.msg_photos, wi6.M0(2131745240, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                gxbVar.o(R.drawable.msg_palette, wi6.M0(2131745122, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                gxbVar.k(wi6.M0(2131745697, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    gxbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    gxbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                wxb wxbVar = (wxb) view;
                if (i == wallpapersListActivity.f) {
                    wxbVar.setText(wi6.M0(2131745694, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        wxbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        m9d m9dVar = (m9d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        m9dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                j0c j0cVar = p0c.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == p0c.Z0(wallPaperSettings.background_color) && wallpapersListActivity.R == p0c.Z0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == p0c.Z0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == p0c.Z0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == bm.u1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(p0c.T0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof kad) {
                    kad kadVar = (kad) obj2;
                    if (!"d".equals(kadVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(kadVar.a)) {
                        if (kadVar.b == wallpapersListActivity.Q) {
                            int i8 = kadVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (kadVar.d == wallpapersListActivity.S) {
                                    if (kadVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, kadVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = kadVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = kadVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof lad) && wallpapersListActivity.P.equals(((lad) obj2).a)) ? obj2 : null;
                }
            }
            m9dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            dxaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (dxaVar.L()) {
                m9dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                m9dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View gxbVar;
        Context context = this.c;
        if (i == 0) {
            gxbVar = new gxb(context);
        } else if (i != 3) {
            gxbVar = new s32(this, context, (byte) 1);
            gxbVar.setTag(-33024);
        } else {
            gxbVar = new wxb(context);
        }
        return new lh9(gxbVar);
    }
}
