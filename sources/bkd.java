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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bkd extends to9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public bkd(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 0;
    }

    @Override // zo9
    public final int b() {
        return this.d.a;
    }

    @Override // zo9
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        v4b v4bVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.e0;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        if (i3 == 0) {
            c5c c5cVar = (c5c) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                c5cVar.o(R.drawable.msg_photos, xo6.M0(2131745209, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                c5cVar.o(R.drawable.msg_palette, xo6.M0(2131745091, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                c5cVar.k(xo6.M0(2131745666, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    c5cVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    c5cVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                s5c s5cVar = (s5c) view;
                if (i == wallpapersListActivity.f) {
                    s5cVar.setText(xo6.M0(2131745663, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        s5cVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        cjd cjdVar = (cjd) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.R;
        int i5 = i4 * b;
        cjdVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.R; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                g8c g8cVar = l8c.I.m0;
                obj = (wallpapersListActivity.S.equals(tL_wallPaper.slug) && (!wallpapersListActivity.S.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.T == l8c.a1(wallPaperSettings.background_color) && wallpapersListActivity.U == l8c.a1(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.V == l8c.a1(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.W == l8c.a1(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.U == 0 || wallpapersListActivity.V != 0 || wallpapersListActivity.X == cn.u1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(l8c.U0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.Y) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof zjd) {
                    zjd zjdVar = (zjd) obj2;
                    if (!"d".equals(zjdVar.a) || (str = wallpapersListActivity.S) == null || !str.equals(zjdVar.a)) {
                        if (zjdVar.b == wallpapersListActivity.T) {
                            int i8 = zjdVar.c;
                            int i9 = wallpapersListActivity.U;
                            if (i8 == i9) {
                                if (zjdVar.d == wallpapersListActivity.V) {
                                    if (zjdVar.e == wallpapersListActivity.W) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.S)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.S)) {
                                            if (TextUtils.equals(wallpapersListActivity.S, zjdVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = zjdVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = zjdVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof akd) && wallpapersListActivity.S.equals(((akd) obj2).a)) ? obj2 : null;
                }
            }
            cjdVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            v4bVar = ((e) wallpapersListActivity).simpleActionBar;
            if (v4bVar.M()) {
                cjdVar.c(i6, wallpapersListActivity.i0.indexOfKey(j) >= 0, !wallpapersListActivity.j0);
            } else {
                cjdVar.c(i6, false, !wallpapersListActivity.j0);
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View c5cVar;
        Context context = this.c;
        if (i == 0) {
            c5cVar = new c5c(context);
        } else if (i != 3) {
            c5cVar = new x52(this, context, (byte) 1);
            c5cVar.setTag(-33024);
        } else {
            c5cVar = new s5c(context);
        }
        return new eo9(c5cVar);
    }
}
