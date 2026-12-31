// default package

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c5g implements te, dl3 {
    public final /* synthetic */ e5g a;

    public /* synthetic */ c5g(e5g e5gVar) {
        this.a = e5gVar;
    }

    @Override // dl3
    public final boolean J() {
        return false;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        poa poaVar;
        poa poaVar2;
        int i2;
        e5g e5gVar = this.a;
        WallpapersListActivity wallpapersListActivity = e5gVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.i0;
        byte b = 3;
        bf bfVar2 = new bf(3, null, parentActivity);
        wallpapersListActivity.P = bfVar2;
        bfVar2.m0 = false;
        bfVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof g5g) {
                g5g g5gVar = (g5g) valueAt;
                ibd ibdVar = g5gVar.k;
                if (ibdVar == null || ibdVar.id >= 0) {
                    valueAt = ibdVar;
                } else {
                    wi7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new yh7(messagesStorage, g5gVar.k.id, b));
                    wallpapersListActivity.f0.remove(g5gVar);
                    wallpapersListActivity.d0.remove(g5gVar.a());
                }
            }
            if (valueAt instanceof ibd) {
                iArr[0] = iArr[0] + 1;
                ibd ibdVar2 = (ibd) valueAt;
                cyd cydVar = new cyd();
                cydVar.settings = new kbd();
                cydVar.unsave = true;
                if (valueAt instanceof nbd) {
                    f8c f8cVar = new f8c();
                    f8cVar.id = ibdVar2.id;
                    cydVar.wallpaper = f8cVar;
                } else {
                    e8c e8cVar = new e8c();
                    e8cVar.id = ibdVar2.id;
                    e8cVar.access_hash = ibdVar2.access_hash;
                    cydVar.wallpaper = e8cVar;
                }
                String str = ibdVar2.slug;
                if (str != null && str.equals(wallpapersListActivity.S)) {
                    wallpapersListActivity.S = ave.f1() ? "t" : "d";
                    ave.I.v(null);
                    ave.t1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(cydVar, new juf(e5gVar, iArr, (byte) 4));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.M0(true);
        }
        longSparseArray.clear();
        poaVar = ((e) wallpapersListActivity).simpleActionBar;
        poaVar.L();
        poaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        poaVar2.y(true);
    }

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        poa poaVar;
        poa poaVar2;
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
            if (valueAt instanceof mbd) {
                Typeface typeface = pm.a;
                mbd mbdVar = (mbd) valueAt;
                b = "https://" + gg7.w1(zhf.w0).S2 + "/bg/" + mbdVar.slug;
                StringBuilder sb2 = new StringBuilder();
                jbd jbdVar = mbdVar.settings;
                if (jbdVar != null) {
                    if (jbdVar.blur) {
                        sb2.append("blur");
                    }
                    if (mbdVar.settings.motion) {
                        if (sb2.length() > 0) {
                            sb2.append("+");
                        }
                        sb2.append("motion");
                    }
                }
                if (sb2.length() > 0) {
                    StringBuilder l = c50.l(b, "?mode=");
                    l.append(sb2.toString());
                    b = l.toString();
                }
            } else if (valueAt instanceof g5g) {
                b = ((g5g) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        poaVar = ((e) wallpapersListActivity).simpleActionBar;
        poaVar.L();
        poaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        poaVar2.y(true);
        if (arrayList.size() <= 1) {
            long j = ((vi7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != zhf.h(i5).e() && charSequence == null) {
                long j2 = ((vi7) arrayList.get(0)).a;
                Bundle m = os2.m("scrollToTopOnResume", true);
                if (nth.B(j2)) {
                    m.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (nth.D(j2)) {
                        m.putLong("user_id", j2);
                    } else if (nth.y(j2)) {
                        m.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!gg7.w1(i6).C(m, jl3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                ws7.f(i7).k(ws7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new wu1(m), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                hba.B(i8).q0(fba.d(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.Q0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j3 = ((vi7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                hba.B(i4).q0(fba.d(charSequence.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                hba.B(i3).q0(fba.d(sb.toString(), j3, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        jl3Var.finishFragment();
        return true;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        return false;
    }
}
