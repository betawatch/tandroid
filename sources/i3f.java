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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i3f extends no9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public i3f(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 0;
    }

    @Override // to9
    public final int b() {
        return this.d.a;
    }

    @Override // to9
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
    
        if (((int) (r6.h * 100.0f)) == ((int) (r13.Y * 100.0f))) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0122, code lost:
    
        if (r6.f == r13.X) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0130, code lost:
    
        if (r6.a == null) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0155  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        n4b n4bVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.e0;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 == 0) {
            hod hodVar = (hod) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                hodVar.o(R.drawable.msg_photos, qo6.M0(2131745212, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                hodVar.o(R.drawable.msg_palette, qo6.M0(2131745094, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                hodVar.k(qo6.M0(2131745669, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    hodVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    hodVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                xod xodVar = (xod) view;
                if (i == wallpapersListActivity.f) {
                    xodVar.setText(qo6.M0(2131745666, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        xodVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        j2f j2fVar = (j2f) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.R;
        int i5 = i4 * b;
        j2fVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.R; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                jrd jrdVar = ord.I.m0;
                obj = (wallpapersListActivity.S.equals(tL_wallPaper.slug) && (!wallpapersListActivity.S.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.T == ord.a1(wallPaperSettings.background_color) && wallpapersListActivity.U == ord.a1(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.V == ord.a1(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.W == ord.a1(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.U == 0 || wallpapersListActivity.V != 0 || wallpapersListActivity.X == an.u1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(ord.U0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.Y) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof g3f) {
                    g3f g3fVar = (g3f) obj2;
                    if (!"d".equals(g3fVar.a) || (str = wallpapersListActivity.S) == null || !str.equals(g3fVar.a)) {
                        if (g3fVar.b == wallpapersListActivity.T) {
                            int i8 = g3fVar.c;
                            int i9 = wallpapersListActivity.U;
                            if (i8 == i9) {
                                if (g3fVar.d == wallpapersListActivity.V) {
                                    if (g3fVar.e == wallpapersListActivity.W) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.S)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.S)) {
                                            if (TextUtils.equals(wallpapersListActivity.S, g3fVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = g3fVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = g3fVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof h3f) && wallpapersListActivity.S.equals(((h3f) obj2).a)) ? obj2 : null;
                }
            }
            j2fVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            n4bVar = ((e) wallpapersListActivity).simpleActionBar;
            if (n4bVar.M()) {
                j2fVar.c(i6, wallpapersListActivity.i0.indexOfKey(j) >= 0, !wallpapersListActivity.j0);
            } else {
                j2fVar.c(i6, false, !wallpapersListActivity.j0);
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View hodVar;
        Context context = this.c;
        if (i == 0) {
            hodVar = new hod(context);
        } else if (i != 3) {
            hodVar = new q52(this, context, (byte) 1);
            hodVar.setTag(-33024);
        } else {
            hodVar = new xod(context);
        }
        return new yn9(hodVar);
    }
}
