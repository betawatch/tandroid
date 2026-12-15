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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f7d extends fg9 {
    public final Context c;
    public final /* synthetic */ WallpapersListActivity d;

    public f7d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.d = wallpapersListActivity;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 0;
    }

    @Override // lg9
    public final int b() {
        return this.d.a;
    }

    @Override // lg9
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        int i2;
        long j;
        Object obj;
        TLRPC.WallPaper wallPaper;
        String str;
        eva evaVar;
        TLRPC.WallPaperSettings wallPaperSettings;
        WallpapersListActivity wallpapersListActivity = this.d;
        ArrayList arrayList = wallpapersListActivity.b0;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        if (i3 == 0) {
            avb avbVar = (avb) view;
            i2 = wallpapersListActivity.uploadImageRow;
            if (i == i2) {
                avbVar.o(R.drawable.msg_photos, ki6.M0(2131745290, null), true);
                return;
            }
            if (i == wallpapersListActivity.b) {
                avbVar.o(R.drawable.msg_palette, ki6.M0(2131745172, null), false);
                return;
            }
            if (i == wallpapersListActivity.e) {
                avbVar.k(ki6.M0(2131745747, null), false);
                return;
            } else {
                if (i == wallpapersListActivity.h) {
                    avbVar.o(R.drawable.msg_background, "Choose from gallery", false);
                    avbVar.j(10);
                    return;
                }
                return;
            }
        }
        if (i3 != 2) {
            if (i3 == 3) {
                qvb qvbVar = (qvb) view;
                if (i == wallpapersListActivity.f) {
                    qvbVar.setText(ki6.M0(2131745744, null));
                    return;
                } else {
                    if (i == wallpapersListActivity.n) {
                        qvbVar.setText("Upload your own background for the channel.");
                        return;
                    }
                    return;
                }
            }
            return;
        }
        f6d f6dVar = (f6d) view;
        int i4 = i - wallpapersListActivity.c;
        byte b = wallpapersListActivity.O;
        int i5 = i4 * b;
        f6dVar.d(b, i5 == 0, i5 / b == wallpapersListActivity.d - 1);
        for (int i6 = 0; i6 < wallpapersListActivity.O; i6++) {
            int i7 = i5 + i6;
            Object obj2 = i7 < arrayList.size() ? arrayList.get(i7) : null;
            if (obj2 instanceof TLRPC.TL_wallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
                byb bybVar = gyb.I.j0;
                obj = (wallpapersListActivity.P.equals(tL_wallPaper.slug) && (!wallpapersListActivity.P.equals(tL_wallPaper.slug) || (wallPaperSettings = tL_wallPaper.settings) == null || (wallpapersListActivity.Q == gyb.Y0(wallPaperSettings.background_color) && wallpapersListActivity.R == gyb.Y0(tL_wallPaper.settings.second_background_color) && wallpapersListActivity.S == gyb.Y0(tL_wallPaper.settings.third_background_color) && wallpapersListActivity.T == gyb.Y0(tL_wallPaper.settings.fourth_background_color) && (wallpapersListActivity.R == 0 || wallpapersListActivity.S != 0 || wallpapersListActivity.U == bm.t1(tL_wallPaper.settings.rotation, false) || !tL_wallPaper.pattern || Math.abs(gyb.S0(((float) tL_wallPaper.settings.intensity) / 100.0f) - wallpapersListActivity.V) <= 0.001f)))) ? tL_wallPaper : null;
                j = tL_wallPaper.id;
            } else {
                j = 0;
                if (obj2 instanceof d7d) {
                    d7d d7dVar = (d7d) obj2;
                    if (!"d".equals(d7dVar.a) || (str = wallpapersListActivity.P) == null || !str.equals(d7dVar.a)) {
                        if (d7dVar.b == wallpapersListActivity.Q) {
                            int i8 = d7dVar.c;
                            int i9 = wallpapersListActivity.R;
                            if (i8 == i9) {
                                if (d7dVar.d == wallpapersListActivity.S) {
                                    if (d7dVar.e == wallpapersListActivity.T) {
                                        if (i9 != 0) {
                                        }
                                        if ("c".equals(wallpapersListActivity.P)) {
                                        }
                                        if (!"c".equals(wallpapersListActivity.P)) {
                                            if (TextUtils.equals(wallpapersListActivity.P, d7dVar.a)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        obj = null;
                        wallPaper = d7dVar.k;
                        if (wallPaper != null) {
                            j = wallPaper.id;
                        }
                    }
                    obj = obj2;
                    wallPaper = d7dVar.k;
                    if (wallPaper != null) {
                    }
                } else {
                    obj = ((obj2 instanceof e7d) && wallpapersListActivity.P.equals(((e7d) obj2).a)) ? obj2 : null;
                }
            }
            f6dVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i6, obj);
            evaVar = ((e) wallpapersListActivity).simpleActionBar;
            if (evaVar.M()) {
                f6dVar.c(i6, wallpapersListActivity.f0.indexOfKey(j) >= 0, !wallpapersListActivity.g0);
            } else {
                f6dVar.c(i6, false, !wallpapersListActivity.g0);
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View avbVar;
        Context context = this.c;
        if (i == 0) {
            avbVar = new avb(context);
        } else if (i != 3) {
            avbVar = new y32(this, context, (byte) 1);
            avbVar.setTag(-33024);
        } else {
            avbVar = new qvb(context);
        }
        return new qf9(avbVar);
    }
}
