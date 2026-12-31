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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lw8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        vxe vxeVar = (vxe) this.c;
        ve2 ve2Var = (ve2) this.d;
        int M = pm.M(120.0f);
        int M2 = pm.M(140.0f);
        pm.h3(new mga((Object) vxeVar, (Object) ve2Var, this.b, (Object) jjb.c(pm.p, R.raw.default_pattern, M, M2, -16777216, 1), (byte) 15));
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
        omd omdVar;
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
                ww8 ww8Var = (ww8) this.c;
                rc9 rc9Var = (rc9) this.d;
                int i8 = this.b;
                if (rc9Var.b() == i8 && ww8Var.e.Y2 == i8 && rc9Var.f == 2) {
                    ww8Var.t(rc9Var, i8);
                    return;
                }
                return;
            case 1:
                sja sjaVar = (sja) this.c;
                int i9 = this.b;
                kxc kxcVar = (kxc) this.d;
                b0b b0bVar = sjaVar.e;
                if (i9 != -1) {
                    int i10 = kxcVar.collection_id;
                    int i11 = b0bVar.a;
                    int f2 = b0bVar.f(i10);
                    if (f2 != -1) {
                        kxc kxcVar2 = (kxc) b0bVar.e.remove(f2);
                        b0bVar.h.remove(Integer.valueOf(kxcVar2.collection_id));
                        dhe dheVar = new dhe();
                        dheVar.peer = gg7.w1(i11).n1(b0bVar.b);
                        dheVar.collection_id = kxcVar2.collection_id;
                        ConnectionsManager.getInstance(i11).sendRequest(dheVar, null);
                    }
                    sjaVar.f(true);
                    trf trfVar = sjaVar.n;
                    if (i9 < b0bVar.d().size()) {
                        i9++;
                    }
                    trfVar.f(-1, i9);
                    sjaVar.r();
                    return;
                }
                return;
            case 2:
                l49.p((e) this.c, this.b + 1, (i49) this.d);
                return;
            case 3:
                b89 b89Var = (b89) this.c;
                int i12 = this.b;
                nnd nndVar = (nnd) this.d;
                int i13 = b89Var.f;
                TextView textView = b89Var.b;
                z77 z77Var = b89Var.s;
                ImageView imageView = b89Var.d;
                wf0 wf0Var = b89Var.e;
                ArrayList arrayList = b89Var.r;
                ArrayList arrayList2 = b89Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i12) {
                    G = rf6.G(i12, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(rf6.J0(i12, "Reacted"), i12 == arrayList2.size() ? String.valueOf(i12) : i12 + "/" + arrayList2.size());
                }
                if (b89Var.getMeasuredWidth() > 0) {
                    b89Var.w = b89Var.getMeasuredWidth();
                }
                textView.setText(G);
                ygc ygcVar = z77Var.k.reactions;
                if (ygcVar != null && ygcVar.results.size() == 1 && !nndVar.reactions.isEmpty()) {
                    ArrayList arrayList3 = cw6.e0(i13).h;
                    int size4 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        blb blbVar = (blb) obj;
                        if (blbVar.reaction.equals(nndVar.reactions.get(0).reaction)) {
                            wf0Var.o(tq5.c(blbVar.center_icon), "40_40_lastreactframe", "webp", null, blbVar);
                            wf0Var.setVisibility(0);
                            wf0Var.setAlpha(0.0f);
                            wf0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<s8d> arrayList4 = nndVar.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                s8d s8dVar = arrayList4.get(i);
                                int i15 = i + 1;
                                s8d s8dVar2 = s8dVar;
                                bnc bncVar = z77Var.k.from_id;
                                if (bncVar != null) {
                                    i6 = i15;
                                    if (s8dVar2.id != bncVar.user_id) {
                                        int i16 = i7;
                                        while (true) {
                                            if (i16 < arrayList.size()) {
                                                i5 = size;
                                                if (((a89) arrayList.get(i16)).b != s8dVar2.id) {
                                                    i16++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new a89(0, s8dVar2));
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
                            ArrayList<iqb> arrayList5 = nndVar.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                iqb iqbVar = arrayList5.get(i2);
                                i2++;
                                iqb iqbVar2 = iqbVar;
                                bnc bncVar2 = z77Var.k.from_id;
                                if (bncVar2 != null && iqbVar2.id != bncVar2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((a89) arrayList.get(i4)).b != (-iqbVar2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new a89(0, iqbVar2));
                                        }
                                    }
                                }
                            }
                            zm4 zm4Var = b89Var.a;
                            de0 de0Var = b89Var.c;
                            b89Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    de0Var.b(i3, i13, ((a89) arrayList.get(i3)).a);
                                } else {
                                    de0Var.b(i3, i13, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = pm.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (rf6.a0) {
                                        f = pm.M(12.0f);
                                    }
                                    de0Var.setTranslationX(f);
                                    de0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    de0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    zm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ij4(zm4Var)).start();
                                    return;
                                }
                                M = pm.M(12.0f);
                            }
                            f = M;
                            if (rf6.a0) {
                            }
                            de0Var.setTranslationX(f);
                            de0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            de0Var.animate().alpha(1.0f).setDuration(220L).start();
                            zm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ij4(zm4Var)).start();
                            return;
                        }
                    }
                }
                imageView.setVisibility(0);
                imageView.setAlpha(0.0f);
                imageView.animate().alpha(1.0f).start();
                ArrayList<s8d> arrayList42 = nndVar.users;
                size = arrayList42.size();
                i = 0;
                while (i < size) {
                }
                ArrayList<iqb> arrayList52 = nndVar.chats;
                size2 = arrayList52.size();
                i2 = 0;
                while (i2 < size2) {
                }
                zm4 zm4Var2 = b89Var.a;
                de0 de0Var2 = b89Var.c;
                b89Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (rf6.a0) {
                }
                de0Var2.setTranslationX(f);
                de0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                de0Var2.animate().alpha(1.0f).setDuration(220L).start();
                zm4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new ij4(zm4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i17 = this.b;
                cj9 cj9Var = (cj9) this.d;
                j41.b0(eVar).c(rf6.M0(2131754481, null)).j();
                gg7.w1(i17).o0(false);
                pm.h3(cj9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                j41 j41Var = (j41) this.d;
                int i18 = this.b;
                runnable.run();
                j41Var.c(rf6.M0(2131754481, null)).j();
                gg7.w1(i18).o0(false);
                return;
            case 6:
                tp9 tp9Var = (tp9) this.c;
                kmc kmcVar = (kmc) this.d;
                int i19 = this.b;
                wp9 m = tp9Var.getGrid().m(kmcVar);
                if (m != null) {
                    gk9 gk9Var = m.a;
                    gk9Var.P();
                    gk9Var.setSelection(Math.max(0, Math.min(i19, gk9Var.length())));
                    return;
                }
                return;
            case 7:
                t1a t1aVar = (t1a) this.c;
                fac facVar = (fac) this.d;
                int i20 = this.b;
                facVar.send_state = 0;
                ws7 notificationCenter = t1aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(facVar.id);
                Integer valueOf2 = Integer.valueOf(facVar.id);
                Long valueOf3 = Long.valueOf(facVar.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, facVar, valueOf3, 0L, valueOf4, bool);
                t1aVar.getNotificationCenter().k(22, Integer.valueOf(facVar.id), Integer.valueOf(facVar.id), facVar, Long.valueOf(facVar.dialog_id), 0L, Integer.valueOf(i20), bool);
                t1aVar.getSendMessagesHelper().c0(facVar.id);
                t1aVar.getSendMessagesHelper().h0(facVar.id, false);
                return;
            case 8:
                yha yhaVar = (yha) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                wha whaVar = yhaVar.e;
                bia biaVar = yhaVar.O;
                if (i21 == yhaVar.r) {
                    yhaVar.b();
                    yhaVar.M = false;
                    yhaVar.w = i21;
                    if (yhaVar.s != i21) {
                        whaVar.b();
                    }
                    dha dhaVar = biaVar.z1;
                    yha yhaVar2 = biaVar.G1;
                    if (dhaVar.getAdapter() != yhaVar2) {
                        biaVar.C0();
                        yhaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((rha) arrayList6.get(i22)).b;
                        if (tLObject instanceof s8d) {
                            gg7.w1(biaVar.a).n4((s8d) tLObject, true, false);
                        } else if (tLObject instanceof iqb) {
                            gg7.w1(biaVar.a).f4(true, (iqb) tLObject);
                        }
                    }
                    Object[] objArr = !yhaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (yhaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        biaVar.C0();
                    }
                    yhaVar.d = arrayList6;
                    whaVar.f(arrayList6, null);
                    int i23 = yhaVar.N;
                    if (yhaVar.b() != 0 || whaVar.e() || yhaVar.M) {
                        biaVar.r2.b(i23);
                    } else {
                        biaVar.K1.e(false, true);
                    }
                    yhaVar.f();
                    biaVar.y0(true);
                    return;
                }
                return;
            case 9:
                tla tlaVar = (tla) this.c;
                tlaVar.N(this.b, (rb9) this.d, false);
                tlaVar.z1 = null;
                return;
            case 10:
                ((tla) this.c).H0(this.b, (e0d) this.d);
                return;
            case 11:
                e eVar2 = (e) this.c;
                bm6 bm6Var = (bm6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof wu1) {
                    wu1 wu1Var = (wu1) eVar2;
                    wu1Var.o6();
                    undoView = wu1Var.R3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).P;
                }
                if (undoView != null) {
                    if (bm6Var.m() == 1) {
                        undoView.m(((qub) bm6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(bm6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 12:
                hla hlaVar = (hla) this.c;
                int i25 = this.b;
                lee leeVar = (lee) this.d;
                if (i25 == hlaVar.I) {
                    hlaVar.H = ConnectionsManager.getInstance(hlaVar.d).sendRequest(leeVar, new f22(hlaVar, i25, b));
                    return;
                }
                return;
            case 13:
                hla hlaVar2 = (hla) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = hlaVar2.h;
                int i27 = hlaVar2.d;
                if ((tLObject2 instanceof pnd) && i26 == hlaVar2.I) {
                    pnd pndVar = (pnd) tLObject2;
                    gg7.w1(i27).o4(pndVar.users, false);
                    gg7.w1(i27).h4(pndVar.chats, false);
                    wi7.c0(i27).s1(pndVar.users, pndVar.chats, true, true);
                    for (int i28 = 0; i28 < pndVar.messages.size(); i28++) {
                        z77 z77Var2 = new z77(i27, pndVar.messages.get(i28), false, true);
                        if (z77Var2.L2()) {
                            z77Var2.W2 = true;
                        }
                        z77Var2.a6(hlaVar2.x, true);
                        arrayList7.add(z77Var2);
                    }
                    hlaVar2.w = pndVar.count;
                    if (pndVar instanceof tnd) {
                        hlaVar2.s = arrayList7.size() >= pndVar.count;
                    } else if (pndVar instanceof rnd) {
                        hlaVar2.s = true;
                    }
                    hlaVar2.G(false);
                    hlaVar2.r = false;
                    hlaVar2.H = -1;
                    return;
                }
                return;
            case 14:
                qqa qqaVar = (qqa) this.c;
                int i29 = this.b;
                hc2 hc2Var = (hc2) this.d;
                qqaVar.a1 = false;
                if (!qqaVar.X0 && qqaVar.Y0) {
                    qqaVar.y(true);
                    return;
                }
                qqaVar.o0 = qqaVar.h1[0];
                qqaVar.g();
                ls3.q(i29).v(hc2Var);
                qqaVar.E();
                qqaVar.t();
                return;
            case 15:
                axa axaVar = (axa) this.c;
                int i30 = this.b;
                fwc fwcVar = (fwc) this.d;
                int[] iArr = axaVar.c0;
                wwa wwaVar = axaVar.f;
                uwa uwaVar = axaVar.h;
                byte b2 = 17;
                if (fwcVar != null) {
                    ywa ywaVar = new ywa(axaVar.getContext());
                    ywaVar.a(fwcVar, false);
                    ywaVar.setRotation(180.0f);
                    uwaVar.f(i30, ywaVar);
                    ywaVar.setScaleX(0.5f);
                    ywaVar.setScaleY(0.5f);
                    ywaVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = ywaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    t43 t43Var = t43.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(t43Var);
                    interpolator.setUpdateListener(new f2a(axaVar, b2));
                    interpolator.start();
                    uwaVar.a[i30].setVisibility(8);
                    wwaVar.setVisibility(0);
                    wwaVar.setAlpha(0.0f);
                    wwaVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(t43Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(axaVar.getContext());
                d79 d79Var = new d79(axaVar.getContext());
                d79Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(d79Var, g2i.e(32, 32, 17));
                d79Var.setScaleX(0.5f);
                d79Var.setScaleY(0.5f);
                d79Var.setAlpha(0.0f);
                d79Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                axaVar.q0 = d79Var;
                frameLayout.setBackground(new mxa(pm.M(12.0f), ave.q1(0.075f, -1)));
                uwaVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                uwaVar.f(i30, frameLayout);
                axaVar.J.a(iArr[2], iArr[3]);
                zwa zwaVar = axaVar.b;
                int[] iArr2 = axaVar.b0;
                zwaVar.a(iArr2[2], iArr2[3]);
                wwaVar.a(iArr[3], iArr[2]);
                return;
            case 16:
                ((ava) this.d).a(rf6.a0(null, null, 2131749923, fc.R0(this.b)), (pxa) this.c, Boolean.FALSE);
                return;
            case 17:
                l0b l0bVar = (l0b) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = l0bVar.r;
                ArrayList[] arrayListArr = l0bVar.q;
                int i32 = l0bVar.a;
                l0bVar.t[i31] = false;
                if (tLObject3 instanceof trd) {
                    trd trdVar = (trd) tLObject3;
                    gg7.w1(i32).o4(trdVar.users, false);
                    gg7.w1(i32).h4(trdVar.chats, false);
                    arrayListArr[i31].addAll(trdVar.history);
                    zArr[i31] = !arrayListArr[i31].isEmpty() || zArr[i31];
                    boolean[] zArr2 = l0bVar.u;
                    boolean z = (trdVar.flags & 1) == 0;
                    zArr2[i31] = z;
                    l0bVar.s[i31] = z ? null : trdVar.next_offset;
                    l0bVar.j0(trdVar.balance);
                    ws7.f(i32).k(ws7.F3, new Object[0]);
                    return;
                }
                return;
            case 18:
                j4h.u((Context) this.c, "https://" + gg7.w1(this.b).S2 + "/nft/" + ((String) this.d));
                return;
            case 19:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                e eVar3 = (e) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = wi7.c0(r1).b;
                        if (sQLiteDatabase != null) {
                            sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM emoji_groups WHERE type = ?", num);
                            try {
                                if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                    omdVar = null;
                                } else {
                                    omdVar = omd.a(byteBufferValue, byteBufferValue.readInt32(false), true);
                                    byteBufferValue.reuse();
                                }
                                if (omdVar instanceof pmd) {
                                    eVar3.a(Long.valueOf(r2.hash), (pmd) omdVar);
                                } else {
                                    eVar3.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e) {
                                e = e;
                                qe4.g(e, true);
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
                pmd pmdVar = (pmd) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = wi7.c0(i33).b;
                    if (sQLiteDatabase2 != null) {
                        if (pmdVar == null) {
                            sQLiteDatabase2.executeFast("DELETE FROM emoji_groups WHERE type = " + num2).stepThis().dispose();
                        } else {
                            SQLitePreparedStatement executeFast = sQLiteDatabase2.executeFast("REPLACE INTO emoji_groups VALUES(?, ?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(pmdVar.getObjectSize());
                            pmdVar.serializeToStream(nativeByteBuffer);
                            executeFast.bindInteger(1, num2.intValue());
                            executeFast.bindByteBuffer(2, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            executeFast.dispose();
                        }
                    }
                    return;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
            case 21:
                v vVar = (v) this.c;
                bm6 bm6Var2 = (bm6) this.d;
                int i34 = this.b;
                e eVar4 = ((l7b) vVar.U2).E1;
                if (eVar4 instanceof wu1) {
                    wu1 wu1Var2 = (wu1) eVar4;
                    wu1Var2.o6();
                    undoView2 = wu1Var2.R3;
                } else if (eVar4 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar4).P;
                }
                if (undoView2 != null) {
                    if (bm6Var2.m() == 1) {
                        undoView2.m(((qub) bm6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(bm6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 22:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                hp2 hp2Var = (hp2) this.d;
                if (tLObject4 instanceof zsd) {
                    ArrayList<c0d> arrayList8 = ((zsd) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        c0d c0dVar = arrayList8.get(i7);
                        i7++;
                        c0d c0dVar2 = c0dVar;
                        if (c0dVar2.album_id == i35) {
                            hp2Var.a(c0dVar2);
                            return;
                        }
                    }
                }
                hp2Var.a(null);
                return;
            case 23:
                pm.h3(new be4(this.b, ((wi7) this.c).m0(new ArrayList((HashSet) this.d))));
                return;
            case 24:
                web webVar = (web) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                efb efbVar = webVar.d;
                veb vebVar = efbVar.r0;
                int i37 = efbVar.h;
                vebVar.E0 = arrayList9;
                vebVar.C0 = i37;
                vebVar.setAdapter(null);
                vebVar.setAdapter(vebVar.D0);
                vebVar.setCurrentItem(i36);
                vebVar.G0 = true;
                return;
            case 25:
                bib bibVar = (bib) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                yv6 yv6Var = new yv6();
                yv6Var.a = str2;
                yv6Var.b = null;
                arrayList10.add(yv6Var);
                cw6.e0(bibVar.a).R(arrayList10, 15, false, false, new mga((Object) bibVar, i38, (Object) str2, (Object) arrayList10, (byte) 12));
                return;
            case 26:
                bre breVar = (bre) this.c;
                wi7 wi7Var = (wi7) this.d;
                int i39 = this.b;
                ArrayList arrayList11 = new ArrayList();
                bm6 bm6Var3 = new bm6();
                bm6 bm6Var4 = new bm6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!nth.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (nth.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        wi7Var.o0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i40 = 0;
                        while (i40 < size6) {
                            Object obj2 = arrayList14.get(i40);
                            i40++;
                            s8d s8dVar3 = (s8d) obj2;
                            bm6Var3.k(s8dVar3.id, s8dVar3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        wi7Var.T(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            iqb iqbVar3 = (iqb) obj3;
                            bm6Var4.k(iqbVar3.id, iqbVar3);
                        }
                    }
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
                pm.h3(new v5b(breVar, i39, arrayList11, bm6Var3, bm6Var4));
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
                        pm.h3(new mga((qb9) e0Var, e0Var.d, new ArrayList(), (Serializable) new ArrayList(), (byte) 14));
                        return;
                    }
                    String S0 = rf6.D0().S0(lowerCase, true, false);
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
                        String c = vci.c(((dwe) arrayList18.get(0)).e);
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
                    pm.h3(new mga((qb9) e0Var, i41, arrayList16, (Serializable) arrayList17, (byte) 14));
                    return;
                } catch (Exception e5) {
                    qe4.g(e5, true);
                    return;
                }
            case 28:
                a();
                return;
            default:
                ((gze) this.c).b((short[]) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ lw8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ lw8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
