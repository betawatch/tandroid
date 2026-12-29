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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class n19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n19(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        zoe zoeVar = (zoe) this.c;
        hg2 hg2Var = (hg2) this.d;
        int M = nm.M(120.0f);
        int M2 = nm.M(140.0f);
        nm.h3(new xma((Object) zoeVar, (Object) hg2Var, this.b, (Object) uqb.c(nm.p, R.raw.default_pattern, M, M2, -16777216, 1), (byte) 15));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x09a1  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x09b8  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x09ad  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0978  */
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
        hed hedVar;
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
                z19 z19Var = (z19) this.c;
                ci9 ci9Var = (ci9) this.d;
                int i8 = this.b;
                if (ci9Var.b() == i8 && z19Var.e.Y2 == i8 && ci9Var.f == 2) {
                    z19Var.t(ci9Var, i8);
                    return;
                }
                return;
            case 1:
                eqa eqaVar = (eqa) this.c;
                int i9 = this.b;
                atc atcVar = (atc) this.d;
                x6b x6bVar = eqaVar.e;
                if (i9 != -1) {
                    int i10 = atcVar.collection_id;
                    int i11 = x6bVar.a;
                    int f2 = x6bVar.f(i10);
                    if (f2 != -1) {
                        atc atcVar2 = (atc) x6bVar.e.remove(f2);
                        x6bVar.h.remove(Integer.valueOf(atcVar2.collection_id));
                        c8e c8eVar = new c8e();
                        c8eVar.peer = mk7.w1(i11).n1(x6bVar.b);
                        c8eVar.collection_id = atcVar2.collection_id;
                        ConnectionsManager.getInstance(i11).sendRequest(c8eVar, null);
                    }
                    eqaVar.f(true);
                    pjf pjfVar = eqaVar.n;
                    if (i9 < x6bVar.d().size()) {
                        i9++;
                    }
                    pjfVar.f(-1, i9);
                    eqaVar.r();
                    return;
                }
                return;
            case 2:
                t99.p((e) this.c, this.b + 1, (r99) this.d);
                return;
            case 3:
                jd9 jd9Var = (jd9) this.c;
                int i12 = this.b;
                gfd gfdVar = (gfd) this.d;
                int i13 = jd9Var.f;
                TextView textView = jd9Var.b;
                dc7 dc7Var = jd9Var.s;
                ImageView imageView = jd9Var.d;
                cg0 cg0Var = jd9Var.e;
                ArrayList arrayList = jd9Var.r;
                ArrayList arrayList2 = jd9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i12) {
                    G = fj6.G(i12, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(fj6.J0(i12, "Reacted"), i12 == arrayList2.size() ? String.valueOf(i12) : i12 + "/" + arrayList2.size());
                }
                if (jd9Var.getMeasuredWidth() > 0) {
                    jd9Var.w = jd9Var.getMeasuredWidth();
                }
                textView.setText(G);
                iic iicVar = dc7Var.k.reactions;
                if (iicVar != null && iicVar.results.size() == 1 && !gfdVar.reactions.isEmpty()) {
                    ArrayList arrayList3 = zz6.e0(i13).h;
                    int size4 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        lsb lsbVar = (lsb) obj;
                        if (lsbVar.reaction.equals(gfdVar.reactions.get(0).reaction)) {
                            cg0Var.o(au5.b(lsbVar.center_icon), "40_40_lastreactframe", "webp", null, lsbVar);
                            cg0Var.setVisibility(0);
                            cg0Var.setAlpha(0.0f);
                            cg0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<k2d> arrayList4 = gfdVar.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                k2d k2dVar = arrayList4.get(i);
                                int i15 = i + 1;
                                k2d k2dVar2 = k2dVar;
                                ukc ukcVar = dc7Var.k.from_id;
                                if (ukcVar != null) {
                                    i6 = i15;
                                    if (k2dVar2.id != ukcVar.user_id) {
                                        int i16 = i7;
                                        while (true) {
                                            if (i16 < arrayList.size()) {
                                                i5 = size;
                                                if (((id9) arrayList.get(i16)).b != k2dVar2.id) {
                                                    i16++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new id9(0, k2dVar2));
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
                            ArrayList<bxb> arrayList5 = gfdVar.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                bxb bxbVar = arrayList5.get(i2);
                                i2++;
                                bxb bxbVar2 = bxbVar;
                                ukc ukcVar2 = dc7Var.k.from_id;
                                if (ukcVar2 != null && bxbVar2.id != ukcVar2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((id9) arrayList.get(i4)).b != (-bxbVar2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new id9(0, bxbVar2));
                                        }
                                    }
                                }
                            }
                            lp4 lp4Var = jd9Var.a;
                            ie0 ie0Var = jd9Var.c;
                            jd9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    ie0Var.b(i3, i13, ((id9) arrayList.get(i3)).a);
                                } else {
                                    ie0Var.b(i3, i13, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = nm.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (fj6.a0) {
                                        f = nm.M(12.0f);
                                    }
                                    ie0Var.setTranslationX(f);
                                    ie0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    ie0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    lp4Var.animate().alpha(0.0f).setDuration(220L).setListener(new wl4(lp4Var)).start();
                                    return;
                                }
                                M = nm.M(12.0f);
                            }
                            f = M;
                            if (fj6.a0) {
                            }
                            ie0Var.setTranslationX(f);
                            ie0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            ie0Var.animate().alpha(1.0f).setDuration(220L).start();
                            lp4Var.animate().alpha(0.0f).setDuration(220L).setListener(new wl4(lp4Var)).start();
                            return;
                        }
                    }
                }
                imageView.setVisibility(0);
                imageView.setAlpha(0.0f);
                imageView.animate().alpha(1.0f).start();
                ArrayList<k2d> arrayList42 = gfdVar.users;
                size = arrayList42.size();
                i = 0;
                while (i < size) {
                }
                ArrayList<bxb> arrayList52 = gfdVar.chats;
                size2 = arrayList52.size();
                i2 = 0;
                while (i2 < size2) {
                }
                lp4 lp4Var2 = jd9Var.a;
                ie0 ie0Var2 = jd9Var.c;
                jd9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (fj6.a0) {
                }
                ie0Var2.setTranslationX(f);
                ie0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                ie0Var2.animate().alpha(1.0f).setDuration(220L).start();
                lp4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new wl4(lp4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i17 = this.b;
                po9 po9Var = (po9) this.d;
                v41.b0(eVar).c(fj6.M0(2131754481, null)).j();
                mk7.w1(i17).o0(false);
                nm.h3(po9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                v41 v41Var = (v41) this.d;
                int i18 = this.b;
                runnable.run();
                v41Var.c(fj6.M0(2131754481, null)).j();
                mk7.w1(i18).o0(false);
                return;
            case 6:
                ov9 ov9Var = (ov9) this.c;
                ikc ikcVar = (ikc) this.d;
                int i19 = this.b;
                rv9 m = ov9Var.getGrid().m(ikcVar);
                if (m != null) {
                    wp9 wp9Var = m.a;
                    wp9Var.P();
                    wp9Var.setSelection(Math.max(0, Math.min(i19, wp9Var.length())));
                    return;
                }
                return;
            case 7:
                t7a t7aVar = (t7a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                ex7 notificationCenter = t7aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                t7aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                t7aVar.getSendMessagesHelper().c0(message.id);
                t7aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 8:
                koa koaVar = (koa) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                ioa ioaVar = koaVar.e;
                noa noaVar = koaVar.O;
                if (i21 == koaVar.r) {
                    koaVar.b();
                    koaVar.M = false;
                    koaVar.w = i21;
                    if (koaVar.s != i21) {
                        ioaVar.b();
                    }
                    ona onaVar = noaVar.z1;
                    koa koaVar2 = noaVar.G1;
                    if (onaVar.getAdapter() != koaVar2) {
                        noaVar.D0();
                        koaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((coa) arrayList6.get(i22)).b;
                        if (tLObject instanceof k2d) {
                            mk7.w1(noaVar.a).n4((k2d) tLObject, true, false);
                        } else if (tLObject instanceof bxb) {
                            mk7.w1(noaVar.a).f4((bxb) tLObject, true);
                        }
                    }
                    Object[] objArr = !koaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (koaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        noaVar.D0();
                    }
                    koaVar.d = arrayList6;
                    ioaVar.f(arrayList6, null);
                    int i23 = koaVar.N;
                    if (koaVar.b() != 0 || ioaVar.e() || koaVar.M) {
                        noaVar.r2.b(i23);
                    } else {
                        noaVar.K1.e(false, true);
                    }
                    koaVar.f();
                    noaVar.z0(true);
                    return;
                }
                return;
            case 9:
                nsa nsaVar = (nsa) this.c;
                nsaVar.N(this.b, (ch9) this.d, false);
                nsaVar.z1 = null;
                return;
            case 10:
                ((nsa) this.c).H0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 11:
                e eVar2 = (e) this.c;
                sp6 sp6Var = (sp6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof yv1) {
                    yv1 yv1Var = (yv1) eVar2;
                    yv1Var.o6();
                    undoView = yv1Var.R3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).P;
                }
                if (undoView != null) {
                    if (sp6Var.m() == 1) {
                        undoView.m(((g0c) sp6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(sp6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 12:
                asa asaVar = (asa) this.c;
                int i25 = this.b;
                k5e k5eVar = (k5e) this.d;
                if (i25 == asaVar.I) {
                    asaVar.H = ConnectionsManager.getInstance(asaVar.d).sendRequest(k5eVar, new j32(asaVar, i25, b));
                    return;
                }
                return;
            case 13:
                asa asaVar2 = (asa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = asaVar2.h;
                int i27 = asaVar2.d;
                if ((tLObject2 instanceof ifd) && i26 == asaVar2.I) {
                    ifd ifdVar = (ifd) tLObject2;
                    mk7.w1(i27).o4(ifdVar.users, false);
                    mk7.w1(i27).h4(ifdVar.chats, false);
                    cn7.c0(i27).s1(ifdVar.users, ifdVar.chats, true, true);
                    for (int i28 = 0; i28 < ifdVar.messages.size(); i28++) {
                        dc7 dc7Var2 = new dc7(i27, ifdVar.messages.get(i28), false, true);
                        if (dc7Var2.L2()) {
                            dc7Var2.W2 = true;
                        }
                        dc7Var2.a6(asaVar2.x, true);
                        arrayList7.add(dc7Var2);
                    }
                    asaVar2.w = ifdVar.count;
                    if (ifdVar instanceof mfd) {
                        asaVar2.s = arrayList7.size() >= ifdVar.count;
                    } else if (ifdVar instanceof kfd) {
                        asaVar2.s = true;
                    }
                    asaVar2.G(false);
                    asaVar2.r = false;
                    asaVar2.H = -1;
                    return;
                }
                return;
            case 14:
                ixa ixaVar = (ixa) this.c;
                int i29 = this.b;
                pd2 pd2Var = (pd2) this.d;
                ixaVar.a1 = false;
                if (!ixaVar.X0 && ixaVar.Y0) {
                    ixaVar.y(true);
                    return;
                }
                ixaVar.o0 = ixaVar.h1[0];
                ixaVar.g();
                bu3.q(i29).v(pd2Var);
                ixaVar.E();
                ixaVar.t();
                return;
            case 15:
                u3b u3bVar = (u3b) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = u3bVar.c0;
                q3b q3bVar = u3bVar.f;
                o3b o3bVar = u3bVar.h;
                byte b2 = 17;
                if (starGift != null) {
                    s3b s3bVar = new s3b(u3bVar.getContext());
                    s3bVar.a(starGift, false);
                    s3bVar.setRotation(180.0f);
                    o3bVar.f(i30, s3bVar);
                    s3bVar.setScaleX(0.5f);
                    s3bVar.setScaleY(0.5f);
                    s3bVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = s3bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    i63 i63Var = i63.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(i63Var);
                    interpolator.setUpdateListener(new f8a(u3bVar, b2));
                    interpolator.start();
                    o3bVar.a[i30].setVisibility(8);
                    q3bVar.setVisibility(0);
                    q3bVar.setAlpha(0.0f);
                    q3bVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(i63Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(u3bVar.getContext());
                lc9 lc9Var = new lc9(u3bVar.getContext());
                lc9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(lc9Var, euh.e(32, 32, 17));
                lc9Var.setScaleX(0.5f);
                lc9Var.setScaleY(0.5f);
                lc9Var.setAlpha(0.0f);
                lc9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                u3bVar.q0 = lc9Var;
                frameLayout.setBackground(new i4b(nm.M(12.0f), yle.q1(0.075f, -1)));
                o3bVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                o3bVar.f(i30, frameLayout);
                u3bVar.J.a(iArr[2], iArr[3]);
                t3b t3bVar = u3bVar.b;
                int[] iArr2 = u3bVar.b0;
                t3bVar.a(iArr2[2], iArr2[3]);
                q3bVar.a(iArr[3], iArr[2]);
                return;
            case 16:
                ((n1b) this.d).a(fj6.a0(null, null, 2131749923, dc.R0(this.b)), (l4b) this.c, Boolean.FALSE);
                return;
            case 17:
                h7b h7bVar = (h7b) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = h7bVar.r;
                ArrayList[] arrayListArr = h7bVar.q;
                int i32 = h7bVar.a;
                h7bVar.t[i31] = false;
                if (tLObject3 instanceof ajd) {
                    ajd ajdVar = (ajd) tLObject3;
                    mk7.w1(i32).o4(ajdVar.users, false);
                    mk7.w1(i32).h4(ajdVar.chats, false);
                    arrayListArr[i31].addAll(ajdVar.history);
                    zArr[i31] = !arrayListArr[i31].isEmpty() || zArr[i31];
                    boolean[] zArr2 = h7bVar.u;
                    boolean z = (ajdVar.flags & 1) == 0;
                    zArr2[i31] = z;
                    h7bVar.s[i31] = z ? null : ajdVar.next_offset;
                    h7bVar.j0(ajdVar.balance);
                    ex7.f(i32).k(ex7.F3, new Object[0]);
                    return;
                }
                return;
            case 18:
                f21.u((Context) this.c, "https://" + mk7.w1(this.b).S2 + "/nft/" + ((String) this.d));
                return;
            case 19:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                e eVar3 = (e) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = cn7.c0(r1).b;
                        if (sQLiteDatabase != null) {
                            sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM emoji_groups WHERE type = ?", num);
                            try {
                                if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                    hedVar = null;
                                } else {
                                    hedVar = hed.a(byteBufferValue, byteBufferValue.readInt32(false), true);
                                    byteBufferValue.reuse();
                                }
                                if (hedVar instanceof ied) {
                                    eVar3.a(Long.valueOf(r2.hash), (ied) hedVar);
                                } else {
                                    eVar3.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e) {
                                e = e;
                                ug4.g(e, true);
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
                ied iedVar = (ied) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = cn7.c0(i33).b;
                    if (sQLiteDatabase2 != null) {
                        if (iedVar == null) {
                            sQLiteDatabase2.executeFast("DELETE FROM emoji_groups WHERE type = " + num2).stepThis().dispose();
                        } else {
                            SQLitePreparedStatement executeFast = sQLiteDatabase2.executeFast("REPLACE INTO emoji_groups VALUES(?, ?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(iedVar.getObjectSize());
                            iedVar.serializeToStream(nativeByteBuffer);
                            executeFast.bindInteger(1, num2.intValue());
                            executeFast.bindByteBuffer(2, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            executeFast.dispose();
                        }
                    }
                    return;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
            case 21:
                aeb aebVar = (aeb) this.c;
                sp6 sp6Var2 = (sp6) this.d;
                int i34 = this.b;
                e eVar4 = aebVar.T2.E1;
                if (eVar4 instanceof yv1) {
                    yv1 yv1Var2 = (yv1) eVar4;
                    yv1Var2.o6();
                    undoView2 = yv1Var2.R3;
                } else if (eVar4 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar4).P;
                }
                if (undoView2 != null) {
                    if (sp6Var2.m() == 1) {
                        undoView2.m(((g0c) sp6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(sp6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 22:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                wq2 wq2Var = (wq2) this.d;
                if (tLObject4 instanceof gkd) {
                    ArrayList<puc> arrayList8 = ((gkd) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        puc pucVar = arrayList8.get(i7);
                        i7++;
                        puc pucVar2 = pucVar;
                        if (pucVar2.album_id == i35) {
                            wq2Var.a(pucVar2);
                            return;
                        }
                    }
                }
                wq2Var.a(null);
                return;
            case 23:
                nm.h3(new fg4(this.b, ((cn7) this.c).m0(new ArrayList((HashSet) this.d))));
                return;
            case 24:
                cmb cmbVar = (cmb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                lmb lmbVar = cmbVar.d;
                bmb bmbVar = lmbVar.r0;
                int i37 = lmbVar.h;
                bmbVar.E0 = arrayList9;
                bmbVar.C0 = i37;
                bmbVar.setAdapter(null);
                bmbVar.setAdapter(bmbVar.D0);
                bmbVar.setCurrentItem(i36);
                bmbVar.G0 = true;
                return;
            case 25:
                mpb mpbVar = (mpb) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                vz6 vz6Var = new vz6();
                vz6Var.a = str2;
                vz6Var.b = null;
                arrayList10.add(vz6Var);
                zz6.e0(mpbVar.a).R(arrayList10, 15, false, false, new xma((Object) mpbVar, i38, (Object) str2, (Object) arrayList10, (byte) 12));
                return;
            case 26:
                zhe zheVar = (zhe) this.c;
                cn7 cn7Var = (cn7) this.d;
                int i39 = this.b;
                ArrayList arrayList11 = new ArrayList();
                sp6 sp6Var3 = new sp6();
                sp6 sp6Var4 = new sp6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!gj3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (gj3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        cn7Var.o0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i40 = 0;
                        while (i40 < size6) {
                            Object obj2 = arrayList14.get(i40);
                            i40++;
                            k2d k2dVar3 = (k2d) obj2;
                            sp6Var3.k(k2dVar3.id, k2dVar3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        cn7Var.T(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            bxb bxbVar3 = (bxb) obj3;
                            sp6Var4.k(bxbVar3.id, bxbVar3);
                        }
                    }
                } catch (Exception e4) {
                    ug4.g(e4, true);
                }
                nm.h3(new wcb(zheVar, i39, arrayList11, sp6Var3, sp6Var4));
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
                        nm.h3(new xma((bh9) e0Var, e0Var.d, new ArrayList(), (Serializable) new ArrayList(), (byte) 14));
                        return;
                    }
                    String S0 = fj6.D0().S0(lowerCase, true, false);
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
                        String c = y3i.c(((cne) arrayList18.get(0)).e);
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
                    nm.h3(new xma((bh9) e0Var, i41, arrayList16, (Serializable) arrayList17, (byte) 14));
                    return;
                } catch (Exception e5) {
                    ug4.g(e5, true);
                    return;
                }
            case 28:
                a();
                return;
            default:
                ((jqe) this.c).b((short[]) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ n19(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ n19(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
