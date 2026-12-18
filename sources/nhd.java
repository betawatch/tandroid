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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nhd extends an9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public nhd(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 0;
    }

    @Override // gn9
    public final int b() {
        return this.d.a;
    }

    @Override // gn9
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        z2b z2bVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.e0;
        int i3 = co9Var.f;
        View view = co9Var.a;
        if (i3 == 0) {
            b3c b3cVar = (b3c) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                b3cVar.o(R.drawable.msg_photos, on6.M0(2131745254, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                b3cVar.o(R.drawable.msg_palette, on6.M0(2131745136, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                b3cVar.k(on6.M0(2131745711, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    b3cVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    b3cVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                r3c r3cVar = (r3c) view;
                if (i == wallpapersListActivity.f) {
                    r3cVar.setText(on6.M0(2131745708, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        r3cVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ngd ngdVar = (ngd) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.R;
        int i5 = i4 * b;
        ngdVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.R; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                e6c e6cVar = j6c.I.m0;
                obj = (wallpapersListActivity.S.equals(tL_wallPaper.slug) && (!wallpapersListActivity.S.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.T == j6c.Y0(wallPaperSettings.background_color) && wallpapersListActivity.U == j6c.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.V == j6c.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.W == j6c.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.U == 0 || wallpapersListActivity.V != 0 || wallpapersListActivity.X == cm.t1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(j6c.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.Y) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof lhd) {
                    lhd lhdVar = (lhd) obj2;
                    if (!"d".equals(lhdVar.a) || (str = wallpapersListActivity.S) == null || !str.equals(lhdVar.a)) {
                        if (lhdVar.b == wallpapersListActivity.T) {
                            int i8 = lhdVar.c;
                            int i9 = wallpapersListActivity.U;
                            if (i8 == i9) {
                                if (lhdVar.d == wallpapersListActivity.V) {
                                    if (lhdVar.e == wallpapersListActivity.W) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.S)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.S)) {
                                            if (TextUtils.equals(wallpapersListActivity.S, lhdVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = lhdVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = lhdVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof mhd) && wallpapersListActivity.S.equals(((mhd) obj2).a)) ? obj2 : null;
                }
            }
            ngdVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            z2bVar = ((e) wallpapersListActivity).simpleActionBar;
            if (z2bVar.K()) {
                ngdVar.c(i6, wallpapersListActivity.i0.indexOfKey(j) >= 0, !wallpapersListActivity.j0);
            } else {
                ngdVar.c(i6, false, !wallpapersListActivity.j0);
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View b3cVar;
        Context context = this.c;
        if (i == 0) {
            b3cVar = new b3c(context);
        } else if (i != 3) {
            b3cVar = new a52(this, context, (byte) 1);
            b3cVar.setTag(-33024);
        } else {
            b3cVar = new r3c(context);
        }
        return new lm9(b3cVar);
    }
}
