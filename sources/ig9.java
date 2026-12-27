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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig9 implements co9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ig9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        pp9 N;
        d1e d1eVar = (d1e) this.b;
        int i2 = d1eVar.L;
        HashSet hashSet = d1eVar.x;
        if (view instanceof dp5) {
            dp5 dp5Var = (dp5) view;
            TLRPC.Chat chat = (TLRPC.Chat) dp5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(chat.id));
            long j = chat.id;
            byte b = 0;
            byte b2 = 1;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                dp5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                dp5Var.c(true, true);
            }
            if (hashSet.isEmpty() && d1eVar.w != -1 && d1eVar.n.getVisibility() == 0) {
                d1eVar.w = -1;
                d1eVar.n.animate().setListener(null).cancel();
                d1eVar.n.animate().translationY(i2).setDuration(200L).setListener(new z0e(d1eVar, b)).start();
                oo9 oo9Var = d1eVar.s.getVisibility() == 0 ? d1eVar.b : d1eVar.a;
                oo9Var.j1(false);
                int M0 = ((xh6) oo9Var.getLayoutManager()).M0();
                if ((M0 == oo9Var.getAdapter().b() - 1 || (M0 == oo9Var.getAdapter().b() - 2 && oo9Var == d1eVar.a)) && (N = oo9Var.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == d1eVar.d.c - 2) {
                        bottom += an.M(12.0f);
                    }
                    if (oo9Var.getMeasuredHeight() - bottom <= i2) {
                        oo9Var.setTranslationY(-(oo9Var.getMeasuredHeight() - bottom));
                        oo9Var.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                d1eVar.a.setPadding(0, 0, 0, 0);
                d1eVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && d1eVar.n.getVisibility() == 8 && d1eVar.w != 1) {
                d1eVar.w = 1;
                d1eVar.n.setVisibility(0);
                d1eVar.n.setTranslationY(i2);
                d1eVar.n.animate().setListener(null).cancel();
                d1eVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new z0e(d1eVar, b2)).start();
                d1eVar.a.setPadding(0, 0, 0, i2 - an.M(12.0f));
                d1eVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                d1eVar.c.setText(qo6.a0("LeaveChats", null, 2131748638, qo6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (hashSet.isEmpty()) {
                return;
            }
            oo9 oo9Var2 = d1eVar.s.getVisibility() == 0 ? d1eVar.b : d1eVar.a;
            int height = oo9Var2.getHeight() - view.getBottom();
            if (height < i2) {
                oo9Var2.C0(0, i2 - height, null);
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
    @Override // co9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        TLRPC.Document document;
        fh9 fh9Var;
        al9 al9Var;
        lce G;
        lce G2;
        lce G3;
        lce G4;
        ylb[] ylbVarArr;
        TLRPC.StickerSet stickerSet;
        azb azbVar;
        int intValue;
        int intValue2;
        int i2;
        asb asbVar;
        CharSequence m;
        ao[] aoVarArr;
        ArrayList arrayList;
        TLRPC.StickerSetCovered stickerSetCovered;
        byte b = 5;
        int i3 = 3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                eh9 eh9Var = (eh9) this.b;
                if (!(view instanceof mg9) || (document = ((mg9) view).e) == null) {
                    return;
                }
                long j = document.id;
                if (j != 0) {
                    hh9 hh9Var = eh9Var.a;
                    if (hh9Var.d != null) {
                        if (!hh9Var.getUserConfig().p() && ((fh9Var = hh9Var.h) == null || !fh9Var.L.contains(Long.valueOf(j)))) {
                            vh9 vh9Var = hh9Var.d;
                            vh9Var.getClass();
                            vh9Var.d1(0, qo6.M0(2131746039, null), qo6.M0(2131746037, null));
                            vh9Var.i0();
                            return;
                        }
                        vh9 vh9Var2 = hh9Var.d;
                        vh9Var2.getClass();
                        String str = "c:" + j;
                        HashMap hashMap = vh9Var2.N;
                        if (!hashMap.containsKey(str)) {
                            pn l = pn.l(vh9Var2.b, 2, document);
                            l.b(vh9Var2);
                            hashMap.put(str, l);
                        }
                        if (!str.startsWith("c:")) {
                            str = str.replace("️", "");
                        }
                        ArrayList arrayList2 = vh9Var2.M;
                        int indexOf = arrayList2.indexOf(str);
                        if (indexOf >= 0) {
                            arrayList2.remove(indexOf);
                        } else {
                            if (arrayList2.size() >= 6) {
                                arrayList2.remove(0);
                            }
                            arrayList2.add(str);
                        }
                        vh9Var2.c();
                        vh9Var2.i0();
                        fh9 fh9Var2 = hh9Var.h;
                        if (fh9Var2 != null) {
                            ArrayList a = fh9Var2.a();
                            a.remove(Long.valueOf(j));
                            a.add(0, Long.valueOf(j));
                            while (a.size() > 21) {
                                kl4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i5 = 0; i5 < a.size(); i5++) {
                                if (i5 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i5));
                            }
                            kq7.w1(fh9Var2.a).d4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            fh9Var2.N = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                dl9 dl9Var = (dl9) this.b;
                ArrayList arrayList3 = dl9Var.n;
                int d = dl9Var.f.d(i);
                if (d == 0) {
                    cl9 cl9Var = dl9Var.I;
                    if (cl9Var != null) {
                        cl9Var.i(vh7.F1(((TLRPC.MessagePeerReaction) arrayList3.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList3.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (al9Var = dl9Var.K) == null) {
                    return;
                }
                al9Var.c(dl9Var.M);
                return;
            case 2:
                vl9 vl9Var = (vl9) this.b;
                ul9 ul9Var = vl9Var.k0;
                if (ul9Var == null || !(view instanceof tl9)) {
                    return;
                }
                ul9Var.o(vl9Var, ((tl9) view).e, false, false);
                return;
            case 3:
                ((am9) this.b).o0(view);
                return;
            case 4:
                ((mv9) this.b).l0(i, view);
                return;
            case 5:
                z6a z6aVar = (z6a) this.b;
                if (i == 1) {
                    z6aVar.i0(2131745547, new CharSequence[]{"480p", "360p"}, new jv9((byte) 4));
                    return;
                }
                if (i == 2) {
                    z6aVar.i0(2131745557, new CharSequence[]{qo6.M0(2131745556, null), qo6.M0(2131745554, null), qo6.M0(2131745555, null)}, new jv9((byte) 5));
                    return;
                }
                if (i == 3) {
                    z6aVar.i0(2131745550, new CharSequence[]{"30 FPS", "60 FPS"}, new jv9((byte) 6));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        ep0 ep0Var = dpf.f;
                        boolean z = !ep0Var.a();
                        synchronized (ep0Var) {
                            ep0Var.b = z;
                            ep0Var.a = true;
                            pua.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((i50) z6aVar.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = z6a.d;
                    if (i4 >= 3) {
                        z6aVar.i0(2131745558, charSequenceArr, new jv9((byte) 7));
                        return;
                    } else {
                        charSequenceArr[i4] = z6a.h0(iArr[i4]);
                        i4++;
                    }
                }
            case 6:
                gka gkaVar = (gka) this.b;
                lce G5 = gkaVar.c2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((pc9) view).s(true, true);
                        gkaVar.U1 = (TLObject) G5.H;
                        gkaVar.V0(true);
                        gkaVar.c2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                mka mkaVar = (mka) this.b;
                z71 z71Var = mkaVar.W1;
                HashSet hashSet = mkaVar.T1;
                wde wdeVar = mkaVar.a2;
                if (wdeVar == null || (G = wdeVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i6 = savedStarGift.msg_id;
                    long j2 = i6 == 0 ? savedStarGift.saved_id : i6;
                    if (hashSet.contains(Long.valueOf(j2))) {
                        hashSet.remove(Long.valueOf(j2));
                        ((r85) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j2));
                        ((r85) view).c(true, true);
                        G.e = true;
                    }
                    z71Var.setEnabled(hashSet.size() > 0);
                    z71Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 8:
                ((pka) this.b).V0(i, view);
                return;
            case 9:
                ((SessionsActivity) this.b).t0(i);
                return;
            case 10:
                hs5 hs5Var = (hs5) view;
                bxa bxaVar = ((ywa) this.b).O;
                t9c t9cVar = (t9c) q57.e0(bxaVar.a).m1.get(i);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                TLRPC.Peer peer = t9cVar.peer;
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
                if (hs5Var.I) {
                    bxaVar.O0(r7, hs5Var);
                    return;
                }
                tL_dialog.id = r7;
                bxaVar.K0(null, tL_dialog);
                boolean z2 = bxaVar.O1.h(r7) >= 0;
                if (hs5Var.x) {
                    hs5Var.w.a(z2, true);
                    return;
                }
                return;
            case 11:
                p2b p2bVar = (p2b) this.b;
                int i7 = i - 1;
                if (i7 < 0 || i7 >= lq6.g()) {
                    return;
                }
                p2bVar.q1.c(p2b.z0(i7));
                p2bVar.dismiss();
                return;
            case 12:
                y9b y9bVar = (y9b) this.b;
                lce G6 = y9bVar.R1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    kq7.w1(y9bVar.a).N3(y9bVar.i1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 13:
                ((wib) this.b).U0(i);
                return;
            case 14:
                hib hibVar = (hib) this.b;
                wde wdeVar2 = hibVar.V1;
                if (wdeVar2 == null || (G2 = wdeVar2.G(i - 1)) == null) {
                    return;
                }
                wde wdeVar3 = hibVar.V1;
                if (G2.d == -1) {
                    hibVar.W1 = !hibVar.W1;
                    wdeVar3.O(true);
                    hibVar.m1.C0(0, an.M(200.0f), d93.g);
                    return;
                }
                if (G2.J(iib.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = an.X(hibVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j5 = hibVar.T1.id;
                        sgb v = sgb.v(hibVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        b55 b55Var = new b55((Object) hibVar, (Object) G2, j5, (byte) 6);
                        int i8 = v.a;
                        if (!kq7.w1(i8).p5()) {
                            e R = LaunchActivity.R();
                            if (R == null || R.getContext() == null) {
                                sgb.d0(context, null);
                                return;
                            } else {
                                sgb.d0(R.getContext(), R.getResourceProvider());
                                return;
                            }
                        }
                        if (!a41.b() && vk0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = kq7.w1(i8).s1(j5);
                            r53 r53Var = new r53();
                            r53Var.c = "inapp";
                            r53Var.b = tL_starsGiftOption.store_product;
                            vk0.h().o(Arrays.asList(r53Var.a()), new ri(v, b55Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = kq7.w1(i8).s1(j5);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        sdd sddVar = new sdd();
                        JSONObject u = nz0.u(sgb.F(), false);
                        if (u != null) {
                            l2c l2cVar = new l2c();
                            sddVar.theme_params = l2cVar;
                            l2cVar.data = u.toString();
                        }
                        sddVar.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i8).sendRequest(sddVar, new ui8((Object) v, (Object) b55Var, (Object) tL_inputInvoiceStars, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                lib libVar = (lib) this.b;
                wde wdeVar4 = libVar.Y1;
                if (wdeVar4 == null || (G3 = wdeVar4.G(i - 1)) == null) {
                    return;
                }
                wde wdeVar5 = libVar.Y1;
                if (G3.d == -1) {
                    libVar.Z1 = !libVar.Z1;
                    wdeVar5.O(true);
                    return;
                } else {
                    if (G3.J(iib.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = an.X(libVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.N1;
                        }
                        if (X2 != null) {
                            sgb.v(libVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new en7(libVar, G3, (byte) 16), libVar.W1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                mib mibVar = (mib) this.b;
                wde wdeVar6 = mibVar.S1;
                if (wdeVar6 == null || (G4 = wdeVar6.G(i - 1)) == null) {
                    return;
                }
                wde wdeVar7 = mibVar.S1;
                if (G4.d == -1) {
                    mibVar.T1 = !mibVar.T1;
                    wdeVar7.O(true);
                    mibVar.m1.C0(0, an.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(iib.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = an.X(mibVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.N1;
                        }
                        if (X3 != null) {
                            sgb.v(mibVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new en7(mibVar, G4, (byte) 17), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 17:
                elb elbVar = (elb) this.b;
                ArrayList arrayList4 = elbVar.R;
                ArrayList arrayList5 = elbVar.S;
                kkb kkbVar = elbVar.a0;
                int i9 = kkbVar.M;
                if (i >= i9 && i <= kkbVar.N) {
                    clb clbVar = (clb) elbVar.C0.get(i - i9);
                    gk7 gk7Var = new gk7(elbVar.b, clbVar.b, true);
                    gk7Var.i0 = clbVar;
                    elbVar.presentFragment(gk7Var);
                    return;
                }
                int i10 = kkbVar.Y;
                if (i >= i10 && i <= kkbVar.Z) {
                    ((ykb) elbVar.U.get(i - i10)).b(elbVar);
                    return;
                }
                int i11 = kkbVar.V;
                if (i >= i11 && i <= kkbVar.W) {
                    ((ykb) arrayList5.get(i - i11)).b(elbVar);
                    return;
                }
                int i12 = kkbVar.b0;
                if (i >= i12 && i <= kkbVar.c0) {
                    ((ykb) elbVar.T.get(i - i12)).b(elbVar);
                    return;
                }
                if (i == kkbVar.d0) {
                    int size = arrayList4.size() - arrayList5.size();
                    int i13 = elbVar.a0.d0;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    kkb kkbVar2 = elbVar.a0;
                    if (kkbVar2 != null) {
                        kkbVar2.E();
                        elbVar.W.setItemAnimator(elbVar.b0);
                        elbVar.a0.p(i13 + 1, size);
                        elbVar.a0.s(i13);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                bmb bmbVar = (bmb) this.b;
                if (i < 1 || (ylbVarArr = bmbVar.j3) == null) {
                    return;
                }
                ylb ylbVar = ylbVarArr[i - 1];
                int M = an.M(64.0f);
                if (bmbVar.getMeasuredWidth() - view.getRight() < M) {
                    bmbVar.C0(M - (bmbVar.getMeasuredWidth() - view.getRight()), 0, d93.h);
                } else if (view.getLeft() < M) {
                    bmbVar.C0(-(M - view.getLeft()), 0, d93.h);
                }
                qhe qheVar = bmbVar.y3;
                if (qheVar != null) {
                    qheVar.a(ylbVar);
                    return;
                }
                return;
            case 19:
                bob bobVar = (bob) this.b;
                if (view instanceof vnb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bobVar.L1;
                    e eVar = bobVar.E1;
                    krd krdVar = bobVar.K0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof rx1)) {
                            gob.a(tL_messages_stickerSet, eVar, krdVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, krdVar, context2);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        w50.t(null, 2131744315, arrayList6, R.drawable.menu_sticker_add, arrayList8);
                        arrayList7.add(0);
                        arrayList6.add(qo6.M0(2131744322, null));
                        arrayList8.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList7.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        hj hjVar = new hj(o8Var, arrayList7, tL_messages_stickerSet, eVar, krdVar);
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList8.get(i14)).intValue(), (CharSequence) arrayList6.get(i14), false, krdVar);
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
                if (bobVar.K1) {
                    return;
                }
                if (bobVar.P1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) bobVar.m1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        bobVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new bob(bobVar.G1, bobVar.E1, tL_inputStickerSetID, null, null, bobVar.K0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList9 = bobVar.R1;
                if (arrayList9 != null) {
                    if (i < 0 || i >= arrayList9.size()) {
                        return;
                    }
                    ppa ppaVar = (ppa) bobVar.R1.get(i);
                    bobVar.N1 = ppaVar;
                    if (ppaVar.c) {
                        TextView textView = bobVar.z1;
                        textView.setText(p24.m(ppaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        bobVar.y1.l(oz5.g(bobVar.N1.a), null, null, null, null, bobVar.N1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bobVar.v1.getLayoutParams();
                        layoutParams.topMargin = bobVar.X1;
                        bobVar.v1.setLayoutParams(layoutParams);
                        bobVar.v1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(bobVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = bobVar.L1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                bobVar.M1 = bobVar.L1.documents.get(i);
                int i15 = 0;
                while (true) {
                    if (i15 < bobVar.M1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = bobVar.M1.attributes.get(i15);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str2 = documentAttribute.alt;
                            if (str2 != null && str2.length() > 0) {
                                TextView textView2 = bobVar.z1;
                                textView2.setText(p24.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i15++;
                        }
                    }
                }
                TextView textView3 = bobVar.z1;
                String str3 = (String) q57.e0(bobVar.a).g0.f(bobVar.M1.id);
                if (str3 == null) {
                    str3 = "";
                }
                textView3.setText(p24.m(str3, bobVar.z1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = bobVar.L1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !h13.e().n(view)) {
                    bobVar.y1.getImageReceiver().a0(oz5.b(bobVar.M1), null, oz5.c(hk4.y(bobVar.M1.thumbs, 90, false, null, false), bobVar.M1), null, "webp", bobVar.L1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) bobVar.v1.getLayoutParams();
                    layoutParams2.topMargin = bobVar.X1;
                    bobVar.v1.setLayoutParams(layoutParams2);
                    bobVar.v1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(bobVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 20:
                czb czbVar = (czb) this.b;
                String str4 = ((bzb) view).a;
                if (!czbVar.s || (azbVar = czbVar.c) == null || !(azbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (czbVar.c0 != null) {
                    intValue = ((Spanned) czbVar.c.getFieldText()).getSpanStart(czbVar.c0);
                    intValue2 = ((Spanned) czbVar.c.getFieldText()).getSpanEnd(czbVar.c0);
                } else {
                    Integer num = czbVar.e0;
                    if (num == null || czbVar.f0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = czbVar.f0.intValue();
                    czbVar.f0 = null;
                    czbVar.e0 = null;
                }
                Editable editText = czbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (czbVar.c0 != null) {
                    if (czbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) czbVar.c.getFieldText()).removeSpan(czbVar.c0);
                    }
                    czbVar.c0 = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i16 = intValue2 - length;
                while (i16 >= 0) {
                    int i17 = i16 + length;
                    if (obj4.substring(i16, i17).equals(substring)) {
                        ?? fontMetricsInt = czbVar.c.getEditField() != null ? czbVar.c.getEditField().getPaint().getFontMetricsInt() : r12;
                        if (fontMetricsInt == 0) {
                            Paint paint = new Paint();
                            paint.setTextSize(an.M(18.0f));
                            fontMetricsInt = paint.getFontMetricsInt();
                        }
                        if (str4 == null || !str4.startsWith("animated_")) {
                            m = p24.m(str4, fontMetricsInt, true, r12, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str4.substring(9));
                                TLRPC.Document e = pn.e(czbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(vh7.V(e));
                                spannableString.setSpan(e == null ? new ao(parseLong, (Paint.FontMetricsInt) fontMetricsInt) : new ao(e, (Paint.FontMetricsInt) fontMetricsInt), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((aoVarArr = (ao[]) editText.getSpans(i16, i17, ao.class)) != null && aoVarArr.length > 0)) {
                            i2 = 3;
                            czbVar.performHapticFeedback(i2, 1);
                            p24.a(str4);
                            czbVar.s = false;
                            czbVar.w = true;
                            czbVar.M = (byte) 0;
                            asbVar = czbVar.d;
                            if (asbVar != null) {
                                asbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        m24[] m24VarArr = (m24[]) editText.getSpans(i16, i17, m24.class);
                        if (m24VarArr != null) {
                            for (m24 m24Var : m24VarArr) {
                                editText.removeSpan(m24Var);
                            }
                        }
                        editText.replace(i16, i17, "");
                        editText.insert(i16, m);
                        i16 -= length;
                        i3 = 3;
                        r12 = null;
                    } else {
                        i2 = i3;
                        czbVar.performHapticFeedback(i2, 1);
                        p24.a(str4);
                        czbVar.s = false;
                        czbVar.w = true;
                        czbVar.M = (byte) 0;
                        asbVar = czbVar.d;
                        if (asbVar != null) {
                        }
                    }
                }
                i2 = i3;
                czbVar.performHapticFeedback(i2, 1);
                p24.a(str4);
                czbVar.s = false;
                czbVar.w = true;
                czbVar.M = (byte) 0;
                asbVar = czbVar.d;
                if (asbVar != null) {
                }
                break;
            case 21:
                ((ild) this.b).M0(i);
                return;
            case 22:
                wde wdeVar8 = ((hld) this.b).W1;
                if (wdeVar8 != null) {
                    wdeVar8.G(i - 1);
                    return;
                }
                return;
            case 23:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i18 = ThemeEditorView.EditorAlert.F1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    to9 adapter = editorAlert.l1.getAdapter();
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
                        ssd ssdVar = (ssd) themeEditorView.e.get(i21);
                        int i22 = ssdVar.e;
                        if (i22 == ord.ye) {
                            jq2 jq2Var = themeEditorView.m;
                            d01 j6 = g19.j((Activity) jq2Var.c, false, 1, null);
                            j6.R = qo6.M0(2131752046, null);
                            j6.S = true;
                            CharSequence[] charSequenceArr2 = {qo6.M0(2131752036, null), qo6.M0(2131745212, null), qo6.M0(2131745219, null), qo6.M0(2131751523, null)};
                            h50 h50Var = new h50(jq2Var, b);
                            j6.O = charSequenceArr2;
                            j6.P = null;
                            j6.N = h50Var;
                            j6.show();
                            return;
                        }
                        int v0 = ord.v0(ssdVar.i, i22, false);
                        ssdVar.h = v0;
                        if (i21 == 0) {
                            editorAlert.k1.c(v0);
                        }
                    }
                    editorAlert.B0(true);
                    return;
                }
                return;
            case 24:
                jud judVar = (jud) this.b;
                boolean z3 = judVar.b1 != null;
                judVar.m1(i);
                if (z3 == (judVar.b1 == null)) {
                    judVar.V0();
                    judVar.y1();
                }
                judVar.A1();
                judVar.O0[1].a(judVar.b1 != null, true);
                judVar.U0.n1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = an.M(52.0f);
                int i23 = left - M2;
                esd esdVar = judVar.U0;
                if (i23 < 0) {
                    esdVar.C0(i23, 0, null);
                    return;
                }
                int i24 = right + M2;
                if (i24 > esdVar.getMeasuredWidth()) {
                    esd esdVar2 = judVar.U0;
                    esdVar2.C0(i24 - esdVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 25:
                a(i, view);
                return;
            case 26:
                ((u3e) this.b).Q0(view);
                return;
            case 27:
                u3e u3eVar = ((q3e) this.b).z0;
                long j7 = u3eVar.a;
                if (view instanceof d2e) {
                    jx4.m(u3eVar, j7, ((d2e) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof r3e) {
                        r3e r3eVar = (r3e) view;
                        jx4.m(u3eVar, j7, r3eVar.Q, r3eVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 28:
                n4e n4eVar = (n4e) this.b;
                ArrayList arrayList11 = n4eVar.a0;
                if (i < 0 || i >= arrayList11.size()) {
                    return;
                }
                k4e k4eVar = (k4e) arrayList11.get(i);
                long j8 = k4eVar.a;
                if (j8 != 0) {
                    n4eVar.b0 = n4eVar.b0 != j8 ? j8 : 0L;
                } else {
                    n4eVar.c0 = k4eVar.b.equals(n4eVar.c0) ? null : k4eVar.b;
                }
                an.e0(n4eVar.V, new fde((byte) 1));
                n4eVar.l(false);
                n4eVar.n();
                return;
            default:
                nae naeVar = (nae) this.b;
                to9 adapter2 = naeVar.n.getAdapter();
                iob iobVar = naeVar.w;
                if (adapter2 == iobVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) iobVar.O.get(i);
                } else {
                    mae maeVar = naeVar.s;
                    stickerSetCovered = i < maeVar.x ? (TLRPC.StickerSetCovered) maeVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    naeVar.b(stickerSetCovered.set, null);
                    return;
                }
                return;
        }
    }
}
