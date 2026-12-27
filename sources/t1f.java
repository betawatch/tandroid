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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t1f extends on9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public t1f(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 0;
    }

    @Override // un9
    public final int b() {
        return this.d.a;
    }

    @Override // un9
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        o3b o3bVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.e0;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        if (i3 == 0) {
            ymd ymdVar = (ymd) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                ymdVar.o(R.drawable.msg_photos, oo6.M0(2131745212, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                ymdVar.o(R.drawable.msg_palette, oo6.M0(2131745094, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                ymdVar.k(oo6.M0(2131745669, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    ymdVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    ymdVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                ond ondVar = (ond) view;
                if (i == wallpapersListActivity.f) {
                    ondVar.setText(oo6.M0(2131745666, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        ondVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        u0f u0fVar = (u0f) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.R;
        int i5 = i4 * b;
        u0fVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.R; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                aqd aqdVar = fqd.I.m0;
                obj = (wallpapersListActivity.S.equals(tL_wallPaper.slug) && (!wallpapersListActivity.S.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.T == fqd.a1(wallPaperSettings.background_color) && wallpapersListActivity.U == fqd.a1(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.V == fqd.a1(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.W == fqd.a1(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.U == 0 || wallpapersListActivity.V != 0 || wallpapersListActivity.X == an.u1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(fqd.U0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.Y) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof r1f) {
                    r1f r1fVar = (r1f) obj2;
                    if (!"d".equals(r1fVar.a) || (str = wallpapersListActivity.S) == null || !str.equals(r1fVar.a)) {
                        if (r1fVar.b == wallpapersListActivity.T) {
                            int i8 = r1fVar.c;
                            int i9 = wallpapersListActivity.U;
                            if (i8 == i9) {
                                if (r1fVar.d == wallpapersListActivity.V) {
                                    if (r1fVar.e == wallpapersListActivity.W) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.S)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.S)) {
                                            if (TextUtils.equals(wallpapersListActivity.S, r1fVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = r1fVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = r1fVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof s1f) && wallpapersListActivity.S.equals(((s1f) obj2).a)) ? obj2 : null;
                }
            }
            u0fVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            o3bVar = ((e) wallpapersListActivity).simpleActionBar;
            if (o3bVar.M()) {
                u0fVar.c(i6, wallpapersListActivity.i0.indexOfKey(j) >= 0, !wallpapersListActivity.j0);
            } else {
                u0fVar.c(i6, false, !wallpapersListActivity.j0);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View ymdVar;
        Context context = this.c;
        if (i == 0) {
            ymdVar = new ymd(context);
        } else if (i != 3) {
            ymdVar = new p52(this, context, (byte) 1);
            ymdVar.setTag(-33024);
        } else {
            ymdVar = new ond(context);
        }
        return new zm9(ymdVar);
    }
}
