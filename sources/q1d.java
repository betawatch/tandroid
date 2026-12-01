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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q1d extends sb9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public q1d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 0;
    }

    @Override // bc9
    public final int b() {
        return this.d.a;
    }

    @Override // bc9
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        kqa kqaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        if (i3 == 0) {
            vpb vpbVar = (vpb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                vpbVar.o(R.drawable.msg_photos, ve6.M0(2131745376, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                vpbVar.o(R.drawable.msg_palette, ve6.M0(2131745258, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                vpbVar.k(ve6.M0(2131745827, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    vpbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    vpbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                lqb lqbVar = (lqb) view;
                if (i == wallpapersListActivity.f) {
                    lqbVar.setText(ve6.M0(2131745824, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        lqbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        u0d u0dVar = (u0d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        u0dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                xsb xsbVar = ctb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == ctb.Y0(wallPaperSettings.background_color) && wallpapersListActivity.R == ctb.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == ctb.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == ctb.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == gl.r1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(ctb.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof o1d) {
                    o1d o1dVar = (o1d) obj2;
                    if (!"d".equals(o1dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(o1dVar.a)) {
                        if (o1dVar.b == wallpapersListActivity.Q) {
                            int i8 = o1dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (o1dVar.d == wallpapersListActivity.S) {
                                    if (o1dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, o1dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = o1dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = o1dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof p1d) && wallpapersListActivity.P.equals(((p1d) obj2).a)) ? obj2 : null;
                }
            }
            u0dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            kqaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (kqaVar.N()) {
                u0dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                u0dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View vpbVar;
        Context context = this.c;
        if (i == 0) {
            vpbVar = new vpb(context);
        } else if (i != 3) {
            vpbVar = new g32(this, context, (byte) 1);
            vpbVar.setTag(-33024);
        } else {
            vpbVar = new lqb(context);
        }
        return new db9(vpbVar);
    }
}
