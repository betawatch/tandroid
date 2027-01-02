// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ft8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        zxe zxeVar = (zxe) this.c;
        ae2 ae2Var = (ae2) this.d;
        int M = pm.M(120.0f);
        int M2 = pm.M(140.0f);
        pm.h3(new yba((Object) zxeVar, (Object) ae2Var, this.b, (Object) beb.c(pm.p, R.raw.default_pattern, M, M2, -16777216, 1), (byte) 15));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0978  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x09ba  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x097a  */
    /* JADX WARN: Type inference failed for: r1v82, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String G;
        int size;
        int i;
        int size2;
        int i2;
        int i3;
        int size3;
        int M;
        float f;
        int i4;
        int i5;
        int i6;
        SQLiteCursor sQLiteCursor;
        tmd tmdVar;
        NativeByteBuffer byteBufferValue;
        byte b = 4;
        UndoView undoView = null;
        r14 = null;
        String str = null;
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                qt8 qt8Var = (qt8) this.c;
                z89 z89Var = (z89) this.d;
                int i8 = this.b;
                if (z89Var.b() == i8 && qt8Var.e.Y2 == i8 && z89Var.f == 2) {
                    qt8Var.t(z89Var, i8);
                    return;
                }
                return;
            case 1:
                cfa cfaVar = (cfa) this.c;
                int i9 = this.b;
                hxc hxcVar = (hxc) this.d;
                dva dvaVar = cfaVar.e;
                if (i9 != -1) {
                    int i10 = hxcVar.collection_id;
                    int i11 = dvaVar.a;
                    int f2 = dvaVar.f(i10);
                    if (f2 != -1) {
                        hxc hxcVar2 = (hxc) dvaVar.e.remove(f2);
                        dvaVar.h.remove(Integer.valueOf(hxcVar2.collection_id));
                        lhe lheVar = new lhe();
                        lheVar.peer = rd7.w1(i11).n1(dvaVar.b);
                        lheVar.collection_id = hxcVar2.collection_id;
                        ConnectionsManager.getInstance(i11).sendRequest(lheVar, null);
                    }
                    cfaVar.f(true);
                    rrf rrfVar = cfaVar.n;
                    if (i9 < dvaVar.d().size()) {
                        i9++;
                    }
                    rrfVar.f(-1, i9);
                    cfaVar.r();
                    return;
                }
                return;
            case 2:
                a19.p((e) this.c, this.b + 1, (y09) this.d);
                return;
            case 3:
                n49 n49Var = (n49) this.c;
                int i12 = this.b;
                snd sndVar = (snd) this.d;
                int i13 = n49Var.f;
                TextView textView = n49Var.b;
                n57 n57Var = n49Var.s;
                ImageView imageView = n49Var.d;
                vf0 vf0Var = n49Var.e;
                ArrayList arrayList = n49Var.r;
                ArrayList arrayList2 = n49Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i12) {
                    G = md6.G(i12, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(md6.J0(i12, "Reacted"), i12 == arrayList2.size() ? String.valueOf(i12) : i12 + "/" + arrayList2.size());
                }
                if (n49Var.getMeasuredWidth() > 0) {
                    n49Var.w = n49Var.getMeasuredWidth();
                }
                textView.setText(G);
                sfc sfcVar = n57Var.k.reactions;
                if (sfcVar != null && sfcVar.results.size() == 1 && !sndVar.reactions.isEmpty()) {
                    ArrayList arrayList3 = ut6.e0(i13).h;
                    int size4 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        tfb tfbVar = (tfb) obj;
                        if (tfbVar.reaction.equals(sndVar.reactions.get(0).reaction)) {
                            vf0Var.n(vo5.b(tfbVar.center_icon), "40_40_lastreactframe", "webp", null, tfbVar);
                            vf0Var.setVisibility(0);
                            vf0Var.setAlpha(0.0f);
                            vf0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<w8d> arrayList4 = sndVar.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                w8d w8dVar = arrayList4.get(i);
                                int i15 = i + 1;
                                w8d w8dVar2 = w8dVar;
                                ylc ylcVar = n57Var.k.from_id;
                                if (ylcVar != null) {
                                    i6 = i15;
                                    if (w8dVar2.id != ylcVar.user_id) {
                                        int i16 = i7;
                                        while (true) {
                                            if (i16 < arrayList.size()) {
                                                i5 = size;
                                                if (((m49) arrayList.get(i16)).b != w8dVar2.id) {
                                                    i16++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new m49(0, w8dVar2));
                                            }
                                        }
                                    } else {
                                        i5 = size;
                                    }
                                } else {
                                    i5 = size;
                                    i6 = i15;
                                }
                                i = i6;
                                size = i5;
                                i7 = 0;
                            }
                            ArrayList<jlb> arrayList5 = sndVar.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                jlb jlbVar = arrayList5.get(i2);
                                i2++;
                                jlb jlbVar2 = jlbVar;
                                ylc ylcVar2 = n57Var.k.from_id;
                                if (ylcVar2 != null && jlbVar2.id != ylcVar2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((m49) arrayList.get(i4)).b != (-jlbVar2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new m49(0, jlbVar2));
                                        }
                                    }
                                }
                            }
                            fl4 fl4Var = n49Var.a;
                            ce0 ce0Var = n49Var.c;
                            n49Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    ce0Var.b(i3, i13, ((m49) arrayList.get(i3)).a);
                                } else {
                                    ce0Var.b(i3, i13, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = pm.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (md6.a0) {
                                        f = pm.M(12.0f);
                                    }
                                    ce0Var.setTranslationX(f);
                                    ce0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    ce0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    fl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ph4(fl4Var)).start();
                                    return;
                                }
                                M = pm.M(12.0f);
                            }
                            f = M;
                            if (md6.a0) {
                            }
                            ce0Var.setTranslationX(f);
                            ce0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            ce0Var.animate().alpha(1.0f).setDuration(220L).start();
                            fl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ph4(fl4Var)).start();
                            return;
                        }
                    }
                }
                imageView.setVisibility(0);
                imageView.setAlpha(0.0f);
                imageView.animate().alpha(1.0f).start();
                ArrayList<w8d> arrayList42 = sndVar.users;
                size = arrayList42.size();
                i = 0;
                while (i < size) {
                }
                ArrayList<jlb> arrayList52 = sndVar.chats;
                size2 = arrayList52.size();
                i2 = 0;
                while (i2 < size2) {
                }
                fl4 fl4Var2 = n49Var.a;
                ce0 ce0Var2 = n49Var.c;
                n49Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (md6.a0) {
                }
                ce0Var2.setTranslationX(f);
                ce0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                ce0Var2.animate().alpha(1.0f).setDuration(220L).start();
                fl4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new ph4(fl4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i17 = this.b;
                hf9 hf9Var = (hf9) this.d;
                d41.b0(eVar).c(md6.M0(2131754481, null)).j();
                rd7.w1(i17).o0(false);
                pm.h3(hf9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                d41 d41Var = (d41) this.d;
                int i18 = this.b;
                runnable.run();
                d41Var.c(md6.M0(2131754481, null)).j();
                rd7.w1(i18).o0(false);
                return;
            case 6:
                nl9 nl9Var = (nl9) this.c;
                dlc dlcVar = (dlc) this.d;
                int i19 = this.b;
                ql9 m = nl9Var.getGrid().m(dlcVar);
                if (m != null) {
                    kg9 kg9Var = m.a;
                    kg9Var.P();
                    kg9Var.setSelection(Math.max(0, Math.min(i19, kg9Var.length())));
                    return;
                }
                return;
            case 7:
                jx9 jx9Var = (jx9) this.c;
                a9c a9cVar = (a9c) this.d;
                int i20 = this.b;
                a9cVar.send_state = 0;
                jq7 notificationCenter = jx9Var.getNotificationCenter();
                Integer valueOf = Integer.valueOf(a9cVar.id);
                Integer valueOf2 = Integer.valueOf(a9cVar.id);
                Long valueOf3 = Long.valueOf(a9cVar.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, a9cVar, valueOf3, 0L, valueOf4, bool);
                jx9Var.getNotificationCenter().k(22, Integer.valueOf(a9cVar.id), Integer.valueOf(a9cVar.id), a9cVar, Long.valueOf(a9cVar.dialog_id), 0L, Integer.valueOf(i20), bool);
                jx9Var.getSendMessagesHelper().c0(a9cVar.id);
                jx9Var.getSendMessagesHelper().h0(a9cVar.id, false);
                return;
            case 8:
                ida idaVar = (ida) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                gda gdaVar = idaVar.e;
                lda ldaVar = idaVar.O;
                if (i21 == idaVar.r) {
                    idaVar.b();
                    idaVar.M = false;
                    idaVar.w = i21;
                    if (idaVar.s != i21) {
                        gdaVar.b();
                    }
                    pca pcaVar = ldaVar.z1;
                    ida idaVar2 = ldaVar.G1;
                    if (pcaVar.getAdapter() != idaVar2) {
                        ldaVar.D0();
                        idaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((bda) arrayList6.get(i22)).b;
                        if (tLObject instanceof w8d) {
                            rd7.w1(ldaVar.a).n4((w8d) tLObject, true, false);
                        } else if (tLObject instanceof jlb) {
                            rd7.w1(ldaVar.a).f4(true, (jlb) tLObject);
                        }
                    }
                    Object[] objArr = !idaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (idaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        ldaVar.D0();
                    }
                    idaVar.d = arrayList6;
                    gdaVar.f(arrayList6, null);
                    int i23 = idaVar.N;
                    if (idaVar.b() != 0 || gdaVar.e() || idaVar.M) {
                        ldaVar.r2.b(i23);
                    } else {
                        ldaVar.K1.e(false, true);
                    }
                    idaVar.f();
                    ldaVar.z0(true);
                    return;
                }
                return;
            case 9:
                yga ygaVar = (yga) this.c;
                ygaVar.N(this.b, (a89) this.d, false);
                ygaVar.z1 = null;
                return;
            case 10:
                ((yga) this.c).H0(this.b, (i0d) this.d);
                return;
            case 11:
                e eVar2 = (e) this.c;
                xj6 xj6Var = (xj6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof ku1) {
                    ku1 ku1Var = (ku1) eVar2;
                    ku1Var.o6();
                    undoView = ku1Var.R3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).P;
                }
                if (undoView != null) {
                    if (xj6Var.m() == 1) {
                        undoView.m(((krb) xj6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(xj6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 12:
                nga ngaVar = (nga) this.c;
                int i25 = this.b;
                ree reeVar = (ree) this.d;
                if (i25 == ngaVar.I) {
                    ngaVar.H = ConnectionsManager.getInstance(ngaVar.d).sendRequest(reeVar, new s12(ngaVar, i25, b));
                    return;
                }
                return;
            case 13:
                nga ngaVar2 = (nga) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = ngaVar2.h;
                int i27 = ngaVar2.d;
                if ((tLObject2 instanceof und) && i26 == ngaVar2.I) {
                    und undVar = (und) tLObject2;
                    rd7.w1(i27).o4(undVar.users, false);
                    rd7.w1(i27).h4(undVar.chats, false);
                    hg7.c0(i27).s1(undVar.users, undVar.chats, true, true);
                    for (int i28 = 0; i28 < undVar.messages.size(); i28++) {
                        n57 n57Var2 = new n57(i27, undVar.messages.get(i28), false, true);
                        if (n57Var2.L2()) {
                            n57Var2.W2 = true;
                        }
                        n57Var2.a6(ngaVar2.x, true);
                        arrayList7.add(n57Var2);
                    }
                    ngaVar2.w = undVar.count;
                    if (undVar instanceof ynd) {
                        ngaVar2.s = arrayList7.size() >= undVar.count;
                    } else if (undVar instanceof wnd) {
                        ngaVar2.s = true;
                    }
                    ngaVar2.G(false);
                    ngaVar2.r = false;
                    ngaVar2.H = -1;
                    return;
                }
                return;
            case 14:
                ula ulaVar = (ula) this.c;
                int i29 = this.b;
                nb2 nb2Var = (nb2) this.d;
                ulaVar.a1 = false;
                if (!ulaVar.X0 && ulaVar.Y0) {
                    ulaVar.y(true);
                    return;
                }
                ulaVar.o0 = ulaVar.h1[0];
                ulaVar.g();
                cr3.q(i29).v(nb2Var);
                ulaVar.E();
                ulaVar.t();
                return;
            case 15:
                dsa dsaVar = (dsa) this.c;
                int i30 = this.b;
                cwc cwcVar = (cwc) this.d;
                int[] iArr = dsaVar.c0;
                zra zraVar = dsaVar.f;
                xra xraVar = dsaVar.h;
                byte b2 = 17;
                if (cwcVar != null) {
                    bsa bsaVar = new bsa(dsaVar.getContext());
                    bsaVar.a(cwcVar, false);
                    bsaVar.setRotation(180.0f);
                    xraVar.f(i30, bsaVar);
                    bsaVar.setScaleX(0.5f);
                    bsaVar.setScaleY(0.5f);
                    bsaVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = bsaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    q33 q33Var = q33.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(q33Var);
                    interpolator.setUpdateListener(new vx9(dsaVar, b2));
                    interpolator.start();
                    xraVar.a[i30].setVisibility(8);
                    zraVar.setVisibility(0);
                    zraVar.setAlpha(0.0f);
                    zraVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(q33Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(dsaVar.getContext());
                p39 p39Var = new p39(dsaVar.getContext());
                p39Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(p39Var, f2i.e(32, 32, 17));
                p39Var.setScaleX(0.5f);
                p39Var.setScaleY(0.5f);
                p39Var.setAlpha(0.0f);
                p39Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                dsaVar.q0 = p39Var;
                frameLayout.setBackground(new psa(pm.M(12.0f), eve.q1(0.075f, -1)));
                xraVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                xraVar.f(i30, frameLayout);
                dsaVar.J.a(iArr[2], iArr[3]);
                csa csaVar = dsaVar.b;
                int[] iArr2 = dsaVar.b0;
                csaVar.a(iArr2[2], iArr2[3]);
                zraVar.a(iArr[3], iArr[2]);
                return;
            case 16:
                ((eqa) this.d).a(md6.a0(null, null, 2131749923, fc.R0(this.b)), (ssa) this.c, Boolean.FALSE);
                return;
            case 17:
                nva nvaVar = (nva) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = nvaVar.r;
                ArrayList[] arrayListArr = nvaVar.q;
                int i32 = nvaVar.a;
                nvaVar.t[i31] = false;
                if (tLObject3 instanceof yrd) {
                    yrd yrdVar = (yrd) tLObject3;
                    rd7.w1(i32).o4(yrdVar.users, false);
                    rd7.w1(i32).h4(yrdVar.chats, false);
                    arrayListArr[i31].addAll(yrdVar.history);
                    zArr[i31] = !arrayListArr[i31].isEmpty() || zArr[i31];
                    boolean[] zArr2 = nvaVar.u;
                    boolean z = (yrdVar.flags & 1) == 0;
                    zArr2[i31] = z;
                    nvaVar.s[i31] = z ? null : yrdVar.next_offset;
                    nvaVar.j0(yrdVar.balance);
                    jq7.f(i32).k(jq7.F3, new Object[0]);
                    return;
                }
                return;
            case 18:
                i4h.u((Context) this.c, "https://" + rd7.w1(this.b).S2 + "/nft/" + ((String) this.d));
                return;
            case 19:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                e eVar3 = (e) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = hg7.c0(r1).b;
                        if (sQLiteDatabase != null) {
                            sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM emoji_groups WHERE type = ?", num);
                            try {
                                if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                    tmdVar = null;
                                } else {
                                    tmdVar = tmd.a(byteBufferValue, byteBufferValue.readInt32(false), true);
                                    byteBufferValue.reuse();
                                }
                                if (tmdVar instanceof umd) {
                                    eVar3.a(Long.valueOf(r2.hash), (umd) tmdVar);
                                } else {
                                    eVar3.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e) {
                                e = e;
                                xc4.g(e, true);
                                eVar3.a(0L, null);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            }
                        }
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor3 = r1;
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (sQLiteCursor3 != null) {
                    }
                    throw th;
                }
                break;
            case 20:
                int i33 = this.b;
                umd umdVar = (umd) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = hg7.c0(i33).b;
                    if (sQLiteDatabase2 != null) {
                        if (umdVar == null) {
                            sQLiteDatabase2.executeFast("DELETE FROM emoji_groups WHERE type = " + num2).stepThis().dispose();
                        } else {
                            SQLitePreparedStatement executeFast = sQLiteDatabase2.executeFast("REPLACE INTO emoji_groups VALUES(?, ?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(umdVar.getObjectSize());
                            umdVar.serializeToStream(nativeByteBuffer);
                            executeFast.bindInteger(1, num2.intValue());
                            executeFast.bindByteBuffer(2, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            executeFast.dispose();
                        }
                    }
                    return;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                    return;
                }
            case 21:
                v vVar = (v) this.c;
                xj6 xj6Var2 = (xj6) this.d;
                int i34 = this.b;
                e eVar4 = ((i2b) vVar.U2).E1;
                if (eVar4 instanceof ku1) {
                    ku1 ku1Var2 = (ku1) eVar4;
                    ku1Var2.o6();
                    undoView2 = ku1Var2.R3;
                } else if (eVar4 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar4).P;
                }
                if (undoView2 != null) {
                    if (xj6Var2.m() == 1) {
                        undoView2.m(((krb) xj6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(xj6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 22:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                lo2 lo2Var = (lo2) this.d;
                if (tLObject4 instanceof ftd) {
                    ArrayList<g0d> arrayList8 = ((ftd) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        g0d g0dVar = arrayList8.get(i7);
                        i7++;
                        g0d g0dVar2 = g0dVar;
                        if (g0dVar2.album_id == i35) {
                            lo2Var.a(g0dVar2);
                            return;
                        }
                    }
                }
                lo2Var.a(null);
                return;
            case 23:
                pm.h3(new ic4(this.b, ((hg7) this.c).m0(new ArrayList((HashSet) this.d))));
                return;
            case 24:
                n9b n9bVar = (n9b) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                v9b v9bVar = n9bVar.d;
                m9b m9bVar = v9bVar.r0;
                int i37 = v9bVar.h;
                m9bVar.E0 = arrayList9;
                m9bVar.C0 = i37;
                m9bVar.setAdapter(null);
                m9bVar.setAdapter(m9bVar.D0);
                m9bVar.setCurrentItem(i36);
                m9bVar.G0 = true;
                return;
            case 25:
                tcb tcbVar = (tcb) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                qt6 qt6Var = new qt6();
                qt6Var.a = str2;
                qt6Var.b = null;
                arrayList10.add(qt6Var);
                ut6.e0(tcbVar.a).R(arrayList10, 15, false, false, new yba((Object) tcbVar, i38, (Object) str2, (Object) arrayList10, (byte) 12));
                return;
            case 26:
                gre greVar = (gre) this.c;
                hg7 hg7Var = (hg7) this.d;
                int i39 = this.b;
                ArrayList arrayList11 = new ArrayList();
                xj6 xj6Var3 = new xj6();
                xj6 xj6Var4 = new xj6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = hg7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!pth.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (pth.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        hg7Var.o0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i40 = 0;
                        while (i40 < size6) {
                            Object obj2 = arrayList14.get(i40);
                            i40++;
                            w8d w8dVar3 = (w8d) obj2;
                            xj6Var3.k(w8dVar3.id, w8dVar3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        hg7Var.T(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            jlb jlbVar3 = (jlb) obj3;
                            xj6Var4.k(jlbVar3.id, jlbVar3);
                        }
                    }
                } catch (Exception e4) {
                    xc4.g(e4, true);
                }
                pm.h3(new v0b(greVar, i39, arrayList11, xj6Var3, xj6Var4));
                return;
            case 27:
                e0 e0Var = (e0) this.c;
                String str3 = (String) this.d;
                int i41 = this.b;
                d0 d0Var = e0Var.r.q1;
                try {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() == 0) {
                        e0Var.d = -1;
                        pm.h3(new yba((z79) e0Var, e0Var.d, new ArrayList(), (Serializable) new ArrayList(), (byte) 14));
                        return;
                    }
                    String S0 = md6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        str = S0;
                    }
                    int i42 = (str != null ? 1 : 0) + 1;
                    String[] strArr = new String[i42];
                    strArr[0] = lowerCase;
                    if (str != null) {
                        strArr[1] = str;
                    }
                    ArrayList arrayList16 = new ArrayList();
                    ArrayList arrayList17 = new ArrayList();
                    int size8 = d0Var.d.size();
                    for (int i43 = 0; i43 < size8; i43++) {
                        ArrayList arrayList18 = (ArrayList) d0Var.d.get(i43);
                        String c = aei.c(((hwe) arrayList18.get(0)).e);
                        String lowerCase2 = c.toLowerCase();
                        int i44 = 0;
                        while (true) {
                            if (i44 < i42) {
                                String str4 = strArr[i44];
                                if (lowerCase2.contains(str4)) {
                                    arrayList16.add(arrayList18);
                                    arrayList17.add(e0.E(c, str4));
                                } else {
                                    i44++;
                                }
                            }
                        }
                    }
                    pm.h3(new yba((z79) e0Var, i41, arrayList16, (Serializable) arrayList17, (byte) 14));
                    return;
                } catch (Exception e5) {
                    xc4.g(e5, true);
                    return;
                }
            case 28:
                a();
                return;
            default:
                ((kze) this.c).b((short[]) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ ft8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ft8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
