// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class if9 implements dn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ if9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        qo9 N;
        rzd rzdVar = (rzd) this.b;
        int i2 = rzdVar.L;
        HashSet hashSet = rzdVar.x;
        if (view instanceof bp5) {
            bp5 bp5Var = (bp5) view;
            TLRPC.Chat chat = (TLRPC.Chat) bp5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(chat.id));
            long j = chat.id;
            byte b = 0;
            byte b2 = 1;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                bp5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                bp5Var.c(true, true);
            }
            if (hashSet.isEmpty() && rzdVar.w != -1 && rzdVar.n.getVisibility() == 0) {
                rzdVar.w = -1;
                rzdVar.n.animate().setListener(null).cancel();
                rzdVar.n.animate().translationY(i2).setDuration(200L).setListener(new nzd(rzdVar, b)).start();
                pn9 pn9Var = rzdVar.s.getVisibility() == 0 ? rzdVar.b : rzdVar.a;
                pn9Var.j1(false);
                int M0 = ((vh6) pn9Var.getLayoutManager()).M0();
                if ((M0 == pn9Var.getAdapter().b() - 1 || (M0 == pn9Var.getAdapter().b() - 2 && pn9Var == rzdVar.a)) && (N = pn9Var.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == rzdVar.d.c - 2) {
                        bottom += an.M(12.0f);
                    }
                    if (pn9Var.getMeasuredHeight() - bottom <= i2) {
                        pn9Var.setTranslationY(-(pn9Var.getMeasuredHeight() - bottom));
                        pn9Var.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                rzdVar.a.setPadding(0, 0, 0, 0);
                rzdVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && rzdVar.n.getVisibility() == 8 && rzdVar.w != 1) {
                rzdVar.w = 1;
                rzdVar.n.setVisibility(0);
                rzdVar.n.setTranslationY(i2);
                rzdVar.n.animate().setListener(null).cancel();
                rzdVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new nzd(rzdVar, b2)).start();
                rzdVar.a.setPadding(0, 0, 0, i2 - an.M(12.0f));
                rzdVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                rzdVar.c.setText(oo6.a0("LeaveChats", null, 2131748638, oo6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (hashSet.isEmpty()) {
                return;
            }
            pn9 pn9Var2 = rzdVar.s.getVisibility() == 0 ? rzdVar.b : rzdVar.a;
            int height = pn9Var2.getHeight() - view.getBottom();
            if (height < i2) {
                pn9Var2.C0(0, i2 - height, null);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:130|(3:132|(1:134)|135)|136|(2:138|(5:140|(1:142)(1:184)|(1:144)|(1:183)(5:148|149|150|(1:152)(1:180)|153)|(5:160|161|162|163|(2:165|166)(1:167))(3:170|(3:172|(2:175|173)|176)(1:178)|177))(6:185|186|161|162|163|(0)(0)))|187|186|161|162|163|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0937, code lost:
    
        if (r4 != 0) goto L360;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r8v25, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r9v16, types: [int[]] */
    @Override // dn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        TLRPC.Document document;
        gg9 gg9Var;
        bk9 bk9Var;
        zae G;
        zae G2;
        zae G3;
        zae G4;
        zkb[] zkbVarArr;
        TLRPC.StickerSet stickerSet;
        txb txbVar;
        int intValue;
        int intValue2;
        int i2;
        brb brbVar;
        CharSequence m;
        ao[] aoVarArr;
        ArrayList arrayList;
        TLRPC.StickerSetCovered stickerSetCovered;
        byte b = 5;
        int i3 = 3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                fg9 fg9Var = (fg9) this.b;
                if (!(view instanceof mf9) || (document = ((mf9) view).e) == null) {
                    return;
                }
                long j = document.id;
                if (j != 0) {
                    ig9 ig9Var = fg9Var.a;
                    if (ig9Var.d != null) {
                        if (!ig9Var.getUserConfig().p() && ((gg9Var = ig9Var.h) == null || !gg9Var.L.contains(Long.valueOf(j)))) {
                            wg9 wg9Var = ig9Var.d;
                            wg9Var.getClass();
                            wg9Var.d1(0, oo6.M0(2131746039, null), oo6.M0(2131746037, null));
                            wg9Var.i0();
                            return;
                        }
                        wg9 wg9Var2 = ig9Var.d;
                        wg9Var2.getClass();
                        String str = "c:" + j;
                        HashMap hashMap = wg9Var2.N;
                        if (!hashMap.containsKey(str)) {
                            pn l = pn.l(wg9Var2.b, 2, document);
                            l.b(wg9Var2);
                            hashMap.put(str, l);
                        }
                        if (!str.startsWith("c:")) {
                            str = str.replace("️", "");
                        }
                        ArrayList arrayList2 = wg9Var2.M;
                        int indexOf = arrayList2.indexOf(str);
                        if (indexOf >= 0) {
                            arrayList2.remove(indexOf);
                        } else {
                            if (arrayList2.size() >= 6) {
                                arrayList2.remove(0);
                            }
                            arrayList2.add(str);
                        }
                        wg9Var2.c();
                        wg9Var2.i0();
                        gg9 gg9Var2 = ig9Var.h;
                        if (gg9Var2 != null) {
                            ArrayList a = gg9Var2.a();
                            a.remove(Long.valueOf(j));
                            a.add(0, Long.valueOf(j));
                            while (a.size() > 21) {
                                jl4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i5 = 0; i5 < a.size(); i5++) {
                                if (i5 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i5));
                            }
                            wp7.w1(gg9Var2.a).d4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            gg9Var2.N = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ek9 ek9Var = (ek9) this.b;
                ArrayList arrayList3 = ek9Var.n;
                int d = ek9Var.f.d(i);
                if (d == 0) {
                    dk9 dk9Var = ek9Var.I;
                    if (dk9Var != null) {
                        dk9Var.i(hh7.F1(((TLRPC.MessagePeerReaction) arrayList3.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList3.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (bk9Var = ek9Var.K) == null) {
                    return;
                }
                bk9Var.c(ek9Var.M);
                return;
            case 2:
                wk9 wk9Var = (wk9) this.b;
                vk9 vk9Var = wk9Var.k0;
                if (vk9Var == null || !(view instanceof uk9)) {
                    return;
                }
                vk9Var.o(wk9Var, ((uk9) view).e, false, false);
                return;
            case 3:
                ((bl9) this.b).o0(view);
                return;
            case 4:
                ((nu9) this.b).l0(i, view);
                return;
            case 5:
                z5a z5aVar = (z5a) this.b;
                if (i == 1) {
                    z5aVar.i0(2131745547, new CharSequence[]{"480p", "360p"}, new ku9((byte) 4));
                    return;
                }
                if (i == 2) {
                    z5aVar.i0(2131745557, new CharSequence[]{oo6.M0(2131745556, null), oo6.M0(2131745554, null), oo6.M0(2131745555, null)}, new ku9((byte) 5));
                    return;
                }
                if (i == 3) {
                    z5aVar.i0(2131745550, new CharSequence[]{"30 FPS", "60 FPS"}, new ku9((byte) 6));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        ep0 ep0Var = pnf.f;
                        boolean z = !ep0Var.a();
                        synchronized (ep0Var) {
                            ep0Var.b = z;
                            ep0Var.a = true;
                            pta.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((i50) z5aVar.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = z5a.d;
                    if (i4 >= 3) {
                        z5aVar.i0(2131745558, charSequenceArr, new ku9((byte) 7));
                        return;
                    } else {
                        charSequenceArr[i4] = z5a.h0(iArr[i4]);
                        i4++;
                    }
                }
            case 6:
                fja fjaVar = (fja) this.b;
                zae G5 = fjaVar.c2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((qb9) view).s(true, true);
                        fjaVar.U1 = (TLObject) G5.H;
                        fjaVar.V0(true);
                        fjaVar.c2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                lja ljaVar = (lja) this.b;
                y71 y71Var = ljaVar.W1;
                HashSet hashSet = ljaVar.T1;
                kce kceVar = ljaVar.a2;
                if (kceVar == null || (G = kceVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i6 = savedStarGift.msg_id;
                    long j2 = i6 == 0 ? savedStarGift.saved_id : i6;
                    if (hashSet.contains(Long.valueOf(j2))) {
                        hashSet.remove(Long.valueOf(j2));
                        ((q85) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j2));
                        ((q85) view).c(true, true);
                        G.e = true;
                    }
                    y71Var.setEnabled(hashSet.size() > 0);
                    y71Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 8:
                ((oja) this.b).V0(i, view);
                return;
            case 9:
                ((SessionsActivity) this.b).t0(i);
                return;
            case 10:
                fs5 fs5Var = (fs5) view;
                bwa bwaVar = ((yva) this.b).O;
                l8c l8cVar = (l8c) c57.e0(bwaVar.a).m1.get(i);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                TLRPC.Peer peer = l8cVar.peer;
                long j3 = peer.user_id;
                if (j3 != 0) {
                    r7 = j3;
                } else {
                    long j4 = peer.channel_id;
                    if (j4 == 0) {
                        j4 = peer.chat_id;
                        break;
                    }
                    r7 = -j4;
                }
                if (fs5Var.I) {
                    bwaVar.O0(r7, fs5Var);
                    return;
                }
                tL_dialog.id = r7;
                bwaVar.K0(null, tL_dialog);
                boolean z2 = bwaVar.O1.h(r7) >= 0;
                if (fs5Var.x) {
                    fs5Var.w.a(z2, true);
                    return;
                }
                return;
            case 11:
                q1b q1bVar = (q1b) this.b;
                int i7 = i - 1;
                if (i7 < 0 || i7 >= jq6.g()) {
                    return;
                }
                q1bVar.q1.c(q1b.z0(i7));
                q1bVar.dismiss();
                return;
            case 12:
                z8b z8bVar = (z8b) this.b;
                zae G6 = z8bVar.R1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    wp7.w1(z8bVar.a).N3(z8bVar.i1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 13:
                ((xhb) this.b).U0(i);
                return;
            case 14:
                ihb ihbVar = (ihb) this.b;
                kce kceVar2 = ihbVar.V1;
                if (kceVar2 == null || (G2 = kceVar2.G(i - 1)) == null) {
                    return;
                }
                kce kceVar3 = ihbVar.V1;
                if (G2.d == -1) {
                    ihbVar.W1 = !ihbVar.W1;
                    kceVar3.O(true);
                    ihbVar.m1.C0(0, an.M(200.0f), c93.g);
                    return;
                }
                if (G2.J(jhb.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = an.X(ihbVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j5 = ihbVar.T1.id;
                        tfb v = tfb.v(ihbVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        a55 a55Var = new a55((Object) ihbVar, (Object) G2, j5, (byte) 6);
                        int i8 = v.a;
                        if (!wp7.w1(i8).p5()) {
                            e R = LaunchActivity.R();
                            if (R == null || R.getContext() == null) {
                                tfb.d0(context, null);
                                return;
                            } else {
                                tfb.d0(R.getContext(), R.getResourceProvider());
                                return;
                            }
                        }
                        if (!z31.b() && vk0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = wp7.w1(i8).s1(j5);
                            q53 q53Var = new q53();
                            q53Var.c = "inapp";
                            q53Var.b = tL_starsGiftOption.store_product;
                            vk0.h().o(Arrays.asList(q53Var.a()), new ri(v, a55Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = wp7.w1(i8).s1(j5);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        icd icdVar = new icd();
                        JSONObject u = nz0.u(tfb.F(), false);
                        if (u != null) {
                            e1c e1cVar = new e1c();
                            icdVar.theme_params = e1cVar;
                            e1cVar.data = u.toString();
                        }
                        icdVar.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i8).sendRequest(icdVar, new l39(v, a55Var, tL_inputInvoiceStars, (byte) 20));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                mhb mhbVar = (mhb) this.b;
                kce kceVar4 = mhbVar.Y1;
                if (kceVar4 == null || (G3 = kceVar4.G(i - 1)) == null) {
                    return;
                }
                kce kceVar5 = mhbVar.Y1;
                if (G3.d == -1) {
                    mhbVar.Z1 = !mhbVar.Z1;
                    kceVar5.O(true);
                    return;
                } else {
                    if (G3.J(jhb.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = an.X(mhbVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.N1;
                        }
                        if (X2 != null) {
                            tfb.v(mhbVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new pm7(mhbVar, G3, (byte) 16), mhbVar.W1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                nhb nhbVar = (nhb) this.b;
                kce kceVar6 = nhbVar.S1;
                if (kceVar6 == null || (G4 = kceVar6.G(i - 1)) == null) {
                    return;
                }
                kce kceVar7 = nhbVar.S1;
                if (G4.d == -1) {
                    nhbVar.T1 = !nhbVar.T1;
                    kceVar7.O(true);
                    nhbVar.m1.C0(0, an.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(jhb.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = an.X(nhbVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.N1;
                        }
                        if (X3 != null) {
                            tfb.v(nhbVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new pm7(nhbVar, G4, (byte) 17), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 17:
                fkb fkbVar = (fkb) this.b;
                ArrayList arrayList4 = fkbVar.R;
                ArrayList arrayList5 = fkbVar.S;
                ljb ljbVar = fkbVar.a0;
                int i9 = ljbVar.M;
                if (i >= i9 && i <= ljbVar.N) {
                    dkb dkbVar = (dkb) fkbVar.C0.get(i - i9);
                    sj7 sj7Var = new sj7(fkbVar.b, dkbVar.b, true);
                    sj7Var.i0 = dkbVar;
                    fkbVar.presentFragment(sj7Var);
                    return;
                }
                int i10 = ljbVar.Y;
                if (i >= i10 && i <= ljbVar.Z) {
                    ((zjb) fkbVar.U.get(i - i10)).b(fkbVar);
                    return;
                }
                int i11 = ljbVar.V;
                if (i >= i11 && i <= ljbVar.W) {
                    ((zjb) arrayList5.get(i - i11)).b(fkbVar);
                    return;
                }
                int i12 = ljbVar.b0;
                if (i >= i12 && i <= ljbVar.c0) {
                    ((zjb) fkbVar.T.get(i - i12)).b(fkbVar);
                    return;
                }
                if (i == ljbVar.d0) {
                    int size = arrayList4.size() - arrayList5.size();
                    int i13 = fkbVar.a0.d0;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    ljb ljbVar2 = fkbVar.a0;
                    if (ljbVar2 != null) {
                        ljbVar2.E();
                        fkbVar.W.setItemAnimator(fkbVar.b0);
                        fkbVar.a0.p(i13 + 1, size);
                        fkbVar.a0.s(i13);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                clb clbVar = (clb) this.b;
                if (i < 1 || (zkbVarArr = clbVar.j3) == null) {
                    return;
                }
                zkb zkbVar = zkbVarArr[i - 1];
                int M = an.M(64.0f);
                if (clbVar.getMeasuredWidth() - view.getRight() < M) {
                    clbVar.C0(M - (clbVar.getMeasuredWidth() - view.getRight()), 0, c93.h);
                } else if (view.getLeft() < M) {
                    clbVar.C0(-(M - view.getLeft()), 0, c93.h);
                }
                ege egeVar = clbVar.y3;
                if (egeVar != null) {
                    egeVar.a(zkbVar);
                    return;
                }
                return;
            case 19:
                cnb cnbVar = (cnb) this.b;
                if (view instanceof wmb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = cnbVar.L1;
                    e eVar = cnbVar.E1;
                    bqd bqdVar = cnbVar.K0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof qx1)) {
                            hnb.a(tL_messages_stickerSet, eVar, bqdVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, bqdVar, context2);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        w50.t(null, 2131744315, arrayList6, R.drawable.menu_sticker_add, arrayList8);
                        arrayList7.add(0);
                        arrayList6.add(oo6.M0(2131744322, null));
                        arrayList8.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList7.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        hj hjVar = new hj(o8Var, arrayList7, tL_messages_stickerSet, eVar, bqdVar);
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList8.get(i14)).intValue(), (CharSequence) arrayList6.get(i14), false, bqdVar);
                            c.setTag(Integer.valueOf(i14));
                            c.setOnClickListener(hjVar);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        o8Var.c = (short) 100;
                        o8Var.g = true;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                        o8Var.setInputMethodMode(2);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        int[] iArr2 = new int[2];
                        view.getLocationInWindow(iArr2);
                        o8Var.showAtLocation(view, 0, ((view.getMeasuredWidth() / 2) + iArr2[0]) - (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() / 2), ((view.getMeasuredHeight() / 2) + iArr2[1]) - (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() / 2));
                        o8Var.b();
                        return;
                    }
                    return;
                }
                if (cnbVar.K1) {
                    return;
                }
                if (cnbVar.P1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) cnbVar.m1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        cnbVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new cnb(cnbVar.G1, cnbVar.E1, tL_inputStickerSetID, null, null, cnbVar.K0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList9 = cnbVar.R1;
                if (arrayList9 != null) {
                    if (i < 0 || i >= arrayList9.size()) {
                        return;
                    }
                    qoa qoaVar = (qoa) cnbVar.R1.get(i);
                    cnbVar.N1 = qoaVar;
                    if (qoaVar.c) {
                        TextView textView = cnbVar.z1;
                        textView.setText(o24.m(qoaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        cnbVar.y1.l(mz5.g(cnbVar.N1.a), null, null, null, null, cnbVar.N1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cnbVar.v1.getLayoutParams();
                        layoutParams.topMargin = cnbVar.X1;
                        cnbVar.v1.setLayoutParams(layoutParams);
                        cnbVar.v1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(cnbVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = cnbVar.L1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                cnbVar.M1 = cnbVar.L1.documents.get(i);
                int i15 = 0;
                while (true) {
                    if (i15 < cnbVar.M1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = cnbVar.M1.attributes.get(i15);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str2 = documentAttribute.alt;
                            if (str2 != null && str2.length() > 0) {
                                TextView textView2 = cnbVar.z1;
                                textView2.setText(o24.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i15++;
                        }
                    }
                }
                TextView textView3 = cnbVar.z1;
                String str3 = (String) c57.e0(cnbVar.a).g0.f(cnbVar.M1.id);
                if (str3 == null) {
                    str3 = "";
                }
                textView3.setText(o24.m(str3, cnbVar.z1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = cnbVar.L1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !g13.e().n(view)) {
                    cnbVar.y1.getImageReceiver().a0(mz5.b(cnbVar.M1), null, mz5.c(gk4.y(cnbVar.M1.thumbs, 90, false, null, false), cnbVar.M1), null, "webp", cnbVar.L1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) cnbVar.v1.getLayoutParams();
                    layoutParams2.topMargin = cnbVar.X1;
                    cnbVar.v1.setLayoutParams(layoutParams2);
                    cnbVar.v1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(cnbVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 20:
                vxb vxbVar = (vxb) this.b;
                String str4 = ((uxb) view).a;
                if (!vxbVar.s || (txbVar = vxbVar.c) == null || !(txbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (vxbVar.c0 != null) {
                    intValue = ((Spanned) vxbVar.c.getFieldText()).getSpanStart(vxbVar.c0);
                    intValue2 = ((Spanned) vxbVar.c.getFieldText()).getSpanEnd(vxbVar.c0);
                } else {
                    Integer num = vxbVar.e0;
                    if (num == null || vxbVar.f0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = vxbVar.f0.intValue();
                    vxbVar.f0 = null;
                    vxbVar.e0 = null;
                }
                Editable editText = vxbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (vxbVar.c0 != null) {
                    if (vxbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) vxbVar.c.getFieldText()).removeSpan(vxbVar.c0);
                    }
                    vxbVar.c0 = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i16 = intValue2 - length;
                while (i16 >= 0) {
                    int i17 = i16 + length;
                    if (obj4.substring(i16, i17).equals(substring)) {
                        ?? fontMetricsInt = vxbVar.c.getEditField() != null ? vxbVar.c.getEditField().getPaint().getFontMetricsInt() : r12;
                        if (fontMetricsInt == 0) {
                            Paint paint = new Paint();
                            paint.setTextSize(an.M(18.0f));
                            fontMetricsInt = paint.getFontMetricsInt();
                        }
                        if (str4 == null || !str4.startsWith("animated_")) {
                            m = o24.m(str4, fontMetricsInt, true, r12, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str4.substring(9));
                                TLRPC.Document e = pn.e(vxbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(hh7.V(e));
                                spannableString.setSpan(e == null ? new ao(parseLong, (Paint.FontMetricsInt) fontMetricsInt) : new ao(e, (Paint.FontMetricsInt) fontMetricsInt), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((aoVarArr = (ao[]) editText.getSpans(i16, i17, ao.class)) != null && aoVarArr.length > 0)) {
                            i2 = 3;
                            vxbVar.performHapticFeedback(i2, 1);
                            o24.a(str4);
                            vxbVar.s = false;
                            vxbVar.w = true;
                            vxbVar.M = (byte) 0;
                            brbVar = vxbVar.d;
                            if (brbVar != null) {
                                brbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        l24[] l24VarArr = (l24[]) editText.getSpans(i16, i17, l24.class);
                        if (l24VarArr != null) {
                            for (l24 l24Var : l24VarArr) {
                                editText.removeSpan(l24Var);
                            }
                        }
                        editText.replace(i16, i17, "");
                        editText.insert(i16, m);
                        i16 -= length;
                        i3 = 3;
                        r12 = null;
                    } else {
                        i2 = i3;
                        vxbVar.performHapticFeedback(i2, 1);
                        o24.a(str4);
                        vxbVar.s = false;
                        vxbVar.w = true;
                        vxbVar.M = (byte) 0;
                        brbVar = vxbVar.d;
                        if (brbVar != null) {
                        }
                    }
                }
                i2 = i3;
                vxbVar.performHapticFeedback(i2, 1);
                o24.a(str4);
                vxbVar.s = false;
                vxbVar.w = true;
                vxbVar.M = (byte) 0;
                brbVar = vxbVar.d;
                if (brbVar != null) {
                }
                break;
            case 21:
                ((zjd) this.b).M0(i);
                return;
            case 22:
                kce kceVar8 = ((yjd) this.b).W1;
                if (kceVar8 != null) {
                    kceVar8.G(i - 1);
                    return;
                }
                return;
            case 23:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i18 = ThemeEditorView.EditorAlert.F1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    un9 adapter = editorAlert.l1.getAdapter();
                    d0 d0Var = editorAlert.q1;
                    if (adapter == d0Var) {
                        int i19 = i - 1;
                        ArrayList arrayList10 = d0Var.d;
                        themeEditorView.e = (i19 < 0 || i19 >= arrayList10.size()) ? null : (ArrayList) arrayList10.get(i19);
                    } else {
                        e0 e0Var = editorAlert.r1;
                        int i20 = i - 1;
                        if (i20 < 0) {
                            e0Var.getClass();
                        } else if (i20 < e0Var.e.size()) {
                            arrayList = (ArrayList) e0Var.e.get(i20);
                            themeEditorView.e = arrayList;
                        }
                        arrayList = null;
                        themeEditorView.e = arrayList;
                    }
                    themeEditorView.f = i;
                    for (int i21 = 0; i21 < themeEditorView.e.size(); i21++) {
                        jrd jrdVar = (jrd) themeEditorView.e.get(i21);
                        int i22 = jrdVar.e;
                        if (i22 == fqd.ye) {
                            iq2 iq2Var = themeEditorView.m;
                            d01 j6 = g09.j((Activity) iq2Var.c, false, 1, null);
                            j6.R = oo6.M0(2131752046, null);
                            j6.S = true;
                            CharSequence[] charSequenceArr2 = {oo6.M0(2131752036, null), oo6.M0(2131745212, null), oo6.M0(2131745219, null), oo6.M0(2131751523, null)};
                            h50 h50Var = new h50(iq2Var, b);
                            j6.O = charSequenceArr2;
                            j6.P = null;
                            j6.N = h50Var;
                            j6.show();
                            return;
                        }
                        int v0 = fqd.v0(jrdVar.i, i22, false);
                        jrdVar.h = v0;
                        if (i21 == 0) {
                            editorAlert.k1.c(v0);
                        }
                    }
                    editorAlert.B0(true);
                    return;
                }
                return;
            case 24:
                atd atdVar = (atd) this.b;
                boolean z3 = atdVar.b1 != null;
                atdVar.m1(i);
                if (z3 == (atdVar.b1 == null)) {
                    atdVar.V0();
                    atdVar.y1();
                }
                atdVar.A1();
                atdVar.O0[1].a(atdVar.b1 != null, true);
                atdVar.U0.n1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = an.M(52.0f);
                int i23 = left - M2;
                vqd vqdVar = atdVar.U0;
                if (i23 < 0) {
                    vqdVar.C0(i23, 0, null);
                    return;
                }
                int i24 = right + M2;
                if (i24 > vqdVar.getMeasuredWidth()) {
                    vqd vqdVar2 = atdVar.U0;
                    vqdVar2.C0(i24 - vqdVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 25:
                a(i, view);
                return;
            case 26:
                ((h2e) this.b).Q0(view);
                return;
            case 27:
                h2e h2eVar = ((d2e) this.b).z0;
                long j7 = h2eVar.a;
                if (view instanceof q0e) {
                    ix4.m(h2eVar, j7, ((q0e) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof e2e) {
                        e2e e2eVar = (e2e) view;
                        ix4.m(h2eVar, j7, e2eVar.Q, e2eVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 28:
                a3e a3eVar = (a3e) this.b;
                ArrayList arrayList11 = a3eVar.a0;
                if (i < 0 || i >= arrayList11.size()) {
                    return;
                }
                x2e x2eVar = (x2e) arrayList11.get(i);
                long j8 = x2eVar.a;
                if (j8 != 0) {
                    a3eVar.b0 = a3eVar.b0 != j8 ? j8 : 0L;
                } else {
                    a3eVar.c0 = x2eVar.b.equals(a3eVar.c0) ? null : x2eVar.b;
                }
                an.e0(a3eVar.V, new tbe((byte) 1));
                a3eVar.l(false);
                a3eVar.n();
                return;
            default:
                b9e b9eVar = (b9e) this.b;
                un9 adapter2 = b9eVar.n.getAdapter();
                jnb jnbVar = b9eVar.w;
                if (adapter2 == jnbVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) jnbVar.O.get(i);
                } else {
                    a9e a9eVar = b9eVar.s;
                    stickerSetCovered = i < a9eVar.x ? (TLRPC.StickerSetCovered) a9eVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    b9eVar.b(stickerSetCovered.set, null);
                    return;
                }
                return;
        }
    }
}
