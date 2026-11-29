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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gzc extends t99 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public gzc(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 0;
    }

    @Override // aa9
    public final int b() {
        return this.d.a;
    }

    @Override // aa9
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
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        eoa eoaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 == 0) {
            tnb tnbVar = (tnb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                tnbVar.o(R.drawable.msg_photos, nd6.M0(2131745352, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                tnbVar.o(R.drawable.msg_palette, nd6.M0(2131745234, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                tnbVar.k(nd6.M0(2131745803, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    tnbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    tnbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                job jobVar = (job) view;
                if (i == wallpapersListActivity.f) {
                    jobVar.setText(nd6.M0(2131745800, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        jobVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        jyc jycVar = (jyc) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        jycVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                vqb vqbVar = brb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == brb.Y0(wallPaperSettings.background_color) && wallpapersListActivity.R == brb.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == brb.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == brb.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == hm.q1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(brb.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof ezc) {
                    ezc ezcVar = (ezc) obj2;
                    if (!"d".equals(ezcVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(ezcVar.a)) {
                        if (ezcVar.b == wallpapersListActivity.Q) {
                            int i8 = ezcVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (ezcVar.d == wallpapersListActivity.S) {
                                    if (ezcVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, ezcVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = ezcVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = ezcVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof fzc) && wallpapersListActivity.P.equals(((fzc) obj2).a)) ? obj2 : null;
                }
            }
            jycVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            eoaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (eoaVar.z()) {
                jycVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                jycVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View tnbVar;
        Context context = this.c;
        if (i == 0) {
            tnbVar = new tnb(context);
        } else if (i != 3) {
            tnbVar = new m32(this, context, (byte) 1);
            tnbVar.setTag(-33024);
        } else {
            tnbVar = new job(context);
        }
        return new e99(tnbVar);
    }
}
