// default package

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o1f implements ve, sp3 {
    public final /* synthetic */ p1f a;

    public /* synthetic */ o1f(p1f p1fVar) {
        this.a = p1fVar;
    }

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        o3b o3bVar;
        o3b o3bVar2;
        int i2;
        p1f p1fVar = this.a;
        WallpapersListActivity wallpapersListActivity = p1fVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        byte b = 3;
        df dfVar2 = new df(3, null, parentActivity);
        wallpapersListActivity.P = dfVar2;
        dfVar2.m0 = false;
        dfVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof r1f) {
                r1f r1fVar = (r1f) valueAt;
                TLRPC.WallPaper wallPaper = r1fVar.k;
                if (wallPaper == null || wallPaper.id >= 0) {
                    valueAt = wallPaper;
                } else {
                    ms7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new nr7(messagesStorage, r1fVar.k.id, b));
                    wallpapersListActivity.f0.remove(r1fVar);
                    wallpapersListActivity.d0.remove(r1fVar.a());
                }
            }
            if (valueAt instanceof TLRPC.WallPaper) {
                iArr[0] = iArr[0] + 1;
                TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) valueAt;
                ssc sscVar = new ssc();
                sscVar.settings = new TLRPC.TL_wallPaperSettings();
                sscVar.unsave = true;
                if (valueAt instanceof TLRPC.TL_wallPaperNoFile) {
                    TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                    tL_inputWallPaperNoFile.id = wallPaper2.id;
                    sscVar.wallpaper = tL_inputWallPaperNoFile;
                } else {
                    TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                    tL_inputWallPaper.id = wallPaper2.id;
                    tL_inputWallPaper.access_hash = wallPaper2.access_hash;
                    sscVar.wallpaper = tL_inputWallPaper;
                }
                String str = wallPaper2.slug;
                if (str != null && str.equals(wallpapersListActivity.S)) {
                    wallpapersListActivity.S = fqd.f1() ? "t" : "d";
                    fqd.I.v(null);
                    fqd.t1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(sscVar, new wqe(p1fVar, iArr, b));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.M0(true);
        }
        longSparseArray.clear();
        o3bVar = ((e) wallpapersListActivity).simpleActionBar;
        o3bVar.L();
        o3bVar2 = ((e) wallpapersListActivity).simpleActionBar;
        o3bVar2.y(true);
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        o3b o3bVar;
        o3b o3bVar2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String b;
        WallpapersListActivity wallpapersListActivity = this.a.a;
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < longSparseArray.size(); i9++) {
            Object valueAt = longSparseArray.valueAt(i9);
            if (valueAt instanceof TLRPC.TL_wallPaper) {
                Typeface typeface = an.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + wp7.w1(aee.w0).S2 + "/bg/" + tL_wallPaper.slug;
                StringBuilder sb2 = new StringBuilder();
                TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                if (wallPaperSettings != null) {
                    if (wallPaperSettings.blur) {
                        sb2.append("blur");
                    }
                    if (tL_wallPaper.settings.motion) {
                        if (sb2.length() > 0) {
                            sb2.append("+");
                        }
                        sb2.append("motion");
                    }
                }
                if (sb2.length() > 0) {
                    StringBuilder l = w50.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof r1f) {
                b = ((r1f) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        o3bVar = ((e) wallpapersListActivity).simpleActionBar;
        o3bVar.L();
        o3bVar2 = ((e) wallpapersListActivity).simpleActionBar;
        o3bVar2.y(true);
        if (arrayList.size() <= 1) {
            long j = ((ls7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != aee.h(i5).e() && charSequence == null) {
                long j2 = ((ls7) arrayList.get(0)).a;
                Bundle m = rw2.m("scrollToTopOnResume", true);
                if (cm3.B(j2)) {
                    m.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (cm3.D(j2)) {
                        m.putLong("user_id", j2);
                    } else if (cm3.y(j2)) {
                        m.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!wp7.w1(i6).C(m, yp3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                q28.f(i7).k(q28.s, new Object[0]);
                wallpapersListActivity.presentFragment(new qx1(m), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                xoa.B(i8).q0(voa.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.Q0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((ls7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                xoa.B(i4).q0(voa.b(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                xoa.B(i3).q0(voa.b(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        yp3Var.finishFragment();
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }
}
