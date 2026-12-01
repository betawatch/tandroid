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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class r1d extends tb9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public r1d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 0;
    }

    @Override // cc9
    public final int b() {
        return this.d.a;
    }

    @Override // cc9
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        lqa lqaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 == 0) {
            xpb xpbVar = (xpb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                xpbVar.o(R.drawable.msg_photos, ue6.M0(2131745374, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                xpbVar.o(R.drawable.msg_palette, ue6.M0(2131745256, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                xpbVar.k(ue6.M0(2131745825, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    xpbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    xpbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                nqb nqbVar = (nqb) view;
                if (i == wallpapersListActivity.f) {
                    nqbVar.setText(ue6.M0(2131745822, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        nqbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        v0d v0dVar = (v0d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        v0dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                zsb zsbVar = etb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == etb.Y0(wallPaperSettings.background_color) && wallpapersListActivity.R == etb.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == etb.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == etb.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == gl.r1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(etb.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof p1d) {
                    p1d p1dVar = (p1d) obj2;
                    if (!"d".equals(p1dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(p1dVar.a)) {
                        if (p1dVar.b == wallpapersListActivity.Q) {
                            int i8 = p1dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (p1dVar.d == wallpapersListActivity.S) {
                                    if (p1dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, p1dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = p1dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = p1dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof q1d) && wallpapersListActivity.P.equals(((q1d) obj2).a)) ? obj2 : null;
                }
            }
            v0dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            lqaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (lqaVar.N()) {
                v0dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                v0dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View xpbVar;
        Context context = this.c;
        if (i == 0) {
            xpbVar = new xpb(context);
        } else if (i != 3) {
            xpbVar = new g32(this, context, (byte) 1);
            xpbVar.setTag(-33024);
        } else {
            xpbVar = new nqb(context);
        }
        return new eb9(xpbVar);
    }
}
