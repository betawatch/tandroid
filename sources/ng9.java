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
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng9 implements io9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ng9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        vp9 N;
        aic aicVar = (aic) this.b;
        int i2 = aicVar.L;
        HashSet hashSet = aicVar.x;
        if (view instanceof mp5) {
            mp5 mp5Var = (mp5) view;
            TLRPC.Chat chat = (TLRPC.Chat) mp5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(chat.id));
            long j = chat.id;
            byte b = 0;
            byte b2 = 1;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                mp5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                mp5Var.c(true, true);
            }
            if (hashSet.isEmpty() && aicVar.w != -1 && aicVar.n.getVisibility() == 0) {
                aicVar.w = -1;
                aicVar.n.animate().setListener(null).cancel();
                aicVar.n.animate().translationY(i2).setDuration(200L).setListener(new whc(aicVar, b)).start();
                uo9 uo9Var = aicVar.s.getVisibility() == 0 ? aicVar.b : aicVar.a;
                uo9Var.j1(false);
                int M0 = ((di6) uo9Var.getLayoutManager()).M0();
                if ((M0 == uo9Var.getAdapter().b() - 1 || (M0 == uo9Var.getAdapter().b() - 2 && uo9Var == aicVar.a)) && (N = uo9Var.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == aicVar.d.c - 2) {
                        bottom += cn.M(12.0f);
                    }
                    if (uo9Var.getMeasuredHeight() - bottom <= i2) {
                        uo9Var.setTranslationY(-(uo9Var.getMeasuredHeight() - bottom));
                        uo9Var.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                aicVar.a.setPadding(0, 0, 0, 0);
                aicVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && aicVar.n.getVisibility() == 8 && aicVar.w != 1) {
                aicVar.w = 1;
                aicVar.n.setVisibility(0);
                aicVar.n.setTranslationY(i2);
                aicVar.n.animate().setListener(null).cancel();
                aicVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new whc(aicVar, b2)).start();
                aicVar.a.setPadding(0, 0, 0, i2 - cn.M(12.0f));
                aicVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                aicVar.c.setText(xo6.a0("LeaveChats", null, 2131748635, xo6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (hashSet.isEmpty()) {
                return;
            }
            uo9 uo9Var2 = aicVar.s.getVisibility() == 0 ? aicVar.b : aicVar.a;
            int height = uo9Var2.getHeight() - view.getBottom();
            if (height < i2) {
                uo9Var2.C0(0, i2 - height, null);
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
    @Override // io9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        TLRPC.Document document;
        kh9 kh9Var;
        gl9 gl9Var;
        htc G;
        htc G2;
        htc G3;
        htc G4;
        fmb[] fmbVarArr;
        TLRPC.StickerSet stickerSet;
        gzb gzbVar;
        int intValue;
        int intValue2;
        int i2;
        gsb gsbVar;
        CharSequence m;
        co[] coVarArr;
        ArrayList arrayList;
        TLRPC.StickerSetCovered stickerSetCovered;
        byte b = 5;
        int i3 = 3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                jh9 jh9Var = (jh9) this.b;
                if (!(view instanceof rg9) || (document = ((rg9) view).e) == null) {
                    return;
                }
                long j = document.id;
                if (j != 0) {
                    mh9 mh9Var = jh9Var.a;
                    if (mh9Var.d != null) {
                        if (!mh9Var.getUserConfig().p() && ((kh9Var = mh9Var.h) == null || !kh9Var.L.contains(Long.valueOf(j)))) {
                            bi9 bi9Var = mh9Var.d;
                            bi9Var.getClass();
                            bi9Var.d1(0, xo6.M0(2131746036, null), xo6.M0(2131746034, null));
                            bi9Var.i0();
                            return;
                        }
                        bi9 bi9Var2 = mh9Var.d;
                        bi9Var2.getClass();
                        String str = "c:" + j;
                        HashMap hashMap = bi9Var2.N;
                        if (!hashMap.containsKey(str)) {
                            rn l = rn.l(bi9Var2.b, 2, document);
                            l.b(bi9Var2);
                            hashMap.put(str, l);
                        }
                        if (!str.startsWith("c:")) {
                            str = str.replace("️", "");
                        }
                        ArrayList arrayList2 = bi9Var2.M;
                        int indexOf = arrayList2.indexOf(str);
                        if (indexOf >= 0) {
                            arrayList2.remove(indexOf);
                        } else {
                            if (arrayList2.size() >= 6) {
                                arrayList2.remove(0);
                            }
                            arrayList2.add(str);
                        }
                        bi9Var2.c();
                        bi9Var2.i0();
                        kh9 kh9Var2 = mh9Var.h;
                        if (kh9Var2 != null) {
                            ArrayList a = kh9Var2.a();
                            a.remove(Long.valueOf(j));
                            a.add(0, Long.valueOf(j));
                            while (a.size() > 21) {
                                rl4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i5 = 0; i5 < a.size(); i5++) {
                                if (i5 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i5));
                            }
                            pq7.v1(kh9Var2.a).d4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            kh9Var2.N = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                jl9 jl9Var = (jl9) this.b;
                ArrayList arrayList3 = jl9Var.n;
                int d = jl9Var.f.d(i);
                if (d == 0) {
                    il9 il9Var = jl9Var.I;
                    if (il9Var != null) {
                        il9Var.h(fi7.F1(((TLRPC.MessagePeerReaction) arrayList3.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList3.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (gl9Var = jl9Var.K) == null) {
                    return;
                }
                gl9Var.c(jl9Var.M);
                return;
            case 2:
                bm9 bm9Var = (bm9) this.b;
                am9 am9Var = bm9Var.k0;
                if (am9Var == null || !(view instanceof zl9)) {
                    return;
                }
                am9Var.y(bm9Var, ((zl9) view).e, false, false);
                return;
            case 3:
                ((gm9) this.b).n0(view);
                return;
            case 4:
                ((rv9) this.b).k0(i, view);
                return;
            case 5:
                g7a g7aVar = (g7a) this.b;
                if (i == 1) {
                    g7aVar.h0(2131745544, new CharSequence[]{"480p", "360p"}, new ov9((byte) 4));
                    return;
                }
                if (i == 2) {
                    g7aVar.h0(2131745554, new CharSequence[]{xo6.M0(2131745553, null), xo6.M0(2131745551, null), xo6.M0(2131745552, null)}, new ov9((byte) 5));
                    return;
                }
                if (i == 3) {
                    g7aVar.h0(2131745547, new CharSequence[]{"30 FPS", "60 FPS"}, new ov9((byte) 6));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        ip0 ip0Var = s5e.f;
                        boolean z = !ip0Var.a();
                        synchronized (ip0Var) {
                            ip0Var.b = z;
                            ip0Var.a = true;
                            xua.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((k50) g7aVar.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = g7a.d;
                    if (i4 >= 3) {
                        g7aVar.h0(2131745555, charSequenceArr, new ov9((byte) 7));
                        return;
                    } else {
                        charSequenceArr[i4] = g7a.g0(iArr[i4]);
                        i4++;
                    }
                }
            case 6:
                nka nkaVar = (nka) this.b;
                htc G5 = nkaVar.c2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((tc9) view).u(true, true);
                        nkaVar.U1 = (TLObject) G5.H;
                        nkaVar.V0(true);
                        nkaVar.c2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                tka tkaVar = (tka) this.b;
                f81 f81Var = tkaVar.W1;
                HashSet hashSet = tkaVar.T1;
                suc sucVar = tkaVar.a2;
                if (sucVar == null || (G = sucVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i6 = savedStarGift.msg_id;
                    long j2 = i6 == 0 ? savedStarGift.saved_id : i6;
                    if (hashSet.contains(Long.valueOf(j2))) {
                        hashSet.remove(Long.valueOf(j2));
                        ((w85) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j2));
                        ((w85) view).c(true, true);
                        G.e = true;
                    }
                    f81Var.setEnabled(hashSet.size() > 0);
                    f81Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 8:
                ((xka) this.b).V0(i, view);
                return;
            case 9:
                ((SessionsActivity) this.b).s0(i);
                return;
            case 10:
                qs5 qs5Var = (qs5) view;
                jxa jxaVar = ((gxa) this.b).O;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) x57.e0(jxaVar.a).m1.get(i);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                TLRPC.Peer peer = tL_topPeer.peer;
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
                if (qs5Var.I) {
                    jxaVar.O0(r7, qs5Var);
                    return;
                }
                tL_dialog.id = r7;
                jxaVar.K0(null, tL_dialog);
                boolean z2 = jxaVar.O1.h(r7) >= 0;
                if (qs5Var.x) {
                    qs5Var.w.a(z2, true);
                    return;
                }
                return;
            case 11:
                x2b x2bVar = (x2b) this.b;
                int i7 = i - 1;
                if (i7 < 0 || i7 >= sq6.g()) {
                    return;
                }
                x2bVar.q1.a(x2b.z0(i7));
                x2bVar.dismiss();
                return;
            case 12:
                fab fabVar = (fab) this.b;
                htc G6 = fabVar.R1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    pq7.v1(fabVar.a).L3(fabVar.i1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 13:
                ((djb) this.b).U0(i);
                return;
            case 14:
                nib nibVar = (nib) this.b;
                suc sucVar2 = nibVar.V1;
                if (sucVar2 == null || (G2 = sucVar2.G(i - 1)) == null) {
                    return;
                }
                suc sucVar3 = nibVar.V1;
                if (G2.d == -1) {
                    nibVar.W1 = !nibVar.W1;
                    sucVar3.O(true);
                    nibVar.m1.C0(0, cn.M(200.0f), m93.g);
                    return;
                }
                if (G2.J(oib.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = cn.X(nibVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.O1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j5 = nibVar.T1.id;
                        ygb v = ygb.v(nibVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        g55 g55Var = new g55((Object) nibVar, (Object) G2, j5, (byte) 6);
                        int i8 = v.a;
                        if (!pq7.v1(i8).n5()) {
                            e R = LaunchActivity.R();
                            if (R == null || R.getContext() == null) {
                                ygb.d0(context, null);
                                return;
                            } else {
                                ygb.d0(R.getContext(), R.getResourceProvider());
                                return;
                            }
                        }
                        if (!g41.b() && yk0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = pq7.v1(i8).r1(j5);
                            z53 z53Var = new z53();
                            z53Var.c = "inapp";
                            z53Var.b = tL_starsGiftOption.store_product;
                            yk0.h().o(Arrays.asList(z53Var.a()), new si(v, g55Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = pq7.v1(i8).r1(j5);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                        JSONObject u = sz0.u(ygb.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                        }
                        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i8).sendRequest(tLMethod_payments_getPaymentForm, new zi8((Object) v, (Object) g55Var, (Object) tL_inputInvoiceStars, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                sib sibVar = (sib) this.b;
                suc sucVar4 = sibVar.Y1;
                if (sucVar4 == null || (G3 = sucVar4.G(i - 1)) == null) {
                    return;
                }
                suc sucVar5 = sibVar.Y1;
                if (G3.d == -1) {
                    sibVar.Z1 = !sibVar.Z1;
                    sucVar5.O(true);
                    return;
                } else {
                    if (G3.J(oib.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = cn.X(sibVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.O1;
                        }
                        if (X2 != null) {
                            ygb.v(sibVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new nn7(sibVar, G3, (byte) 16), sibVar.W1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                tib tibVar = (tib) this.b;
                suc sucVar6 = tibVar.S1;
                if (sucVar6 == null || (G4 = sucVar6.G(i - 1)) == null) {
                    return;
                }
                suc sucVar7 = tibVar.S1;
                if (G4.d == -1) {
                    tibVar.T1 = !tibVar.T1;
                    sucVar7.O(true);
                    tibVar.m1.C0(0, cn.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(oib.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = cn.X(tibVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.O1;
                        }
                        if (X3 != null) {
                            ygb.v(tibVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new nn7(tibVar, G4, (byte) 17), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 17:
                llb llbVar = (llb) this.b;
                ArrayList arrayList4 = llbVar.R;
                ArrayList arrayList5 = llbVar.S;
                rkb rkbVar = llbVar.a0;
                int i9 = rkbVar.M;
                if (i >= i9 && i <= rkbVar.N) {
                    jlb jlbVar = (jlb) llbVar.C0.get(i - i9);
                    qk7 qk7Var = new qk7(llbVar.b, jlbVar.b, true);
                    qk7Var.i0 = jlbVar;
                    llbVar.presentFragment(qk7Var);
                    return;
                }
                int i10 = rkbVar.Y;
                if (i >= i10 && i <= rkbVar.Z) {
                    ((flb) llbVar.U.get(i - i10)).b(llbVar);
                    return;
                }
                int i11 = rkbVar.V;
                if (i >= i11 && i <= rkbVar.W) {
                    ((flb) arrayList5.get(i - i11)).b(llbVar);
                    return;
                }
                int i12 = rkbVar.b0;
                if (i >= i12 && i <= rkbVar.c0) {
                    ((flb) llbVar.T.get(i - i12)).b(llbVar);
                    return;
                }
                if (i == rkbVar.d0) {
                    int size = arrayList4.size() - arrayList5.size();
                    int i13 = llbVar.a0.d0;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    rkb rkbVar2 = llbVar.a0;
                    if (rkbVar2 != null) {
                        rkbVar2.E();
                        llbVar.W.setItemAnimator(llbVar.b0);
                        llbVar.a0.p(i13 + 1, size);
                        llbVar.a0.s(i13);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                imb imbVar = (imb) this.b;
                if (i < 1 || (fmbVarArr = imbVar.j3) == null) {
                    return;
                }
                fmb fmbVar = fmbVarArr[i - 1];
                int M = cn.M(64.0f);
                if (imbVar.getMeasuredWidth() - view.getRight() < M) {
                    imbVar.C0(M - (imbVar.getMeasuredWidth() - view.getRight()), 0, m93.h);
                } else if (view.getLeft() < M) {
                    imbVar.C0(-(M - view.getLeft()), 0, m93.h);
                }
                kyc kycVar = imbVar.y3;
                if (kycVar != null) {
                    kycVar.a(fmbVar);
                    return;
                }
                return;
            case 19:
                iob iobVar = (iob) this.b;
                if (view instanceof cob) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = iobVar.L1;
                    e eVar = iobVar.E1;
                    h8c h8cVar = iobVar.K0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof yx1)) {
                            nob.a(tL_messages_stickerSet, eVar, h8cVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, h8cVar, context2);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        y50.t(null, 2131744312, arrayList6, R.drawable.menu_sticker_add, arrayList8);
                        arrayList7.add(0);
                        arrayList6.add(xo6.M0(2131744319, null));
                        arrayList8.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList7.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ij ijVar = new ij(o8Var, arrayList7, tL_messages_stickerSet, eVar, h8cVar);
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList8.get(i14)).intValue(), (CharSequence) arrayList6.get(i14), false, h8cVar);
                            c.setTag(Integer.valueOf(i14));
                            c.setOnClickListener(ijVar);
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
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
                if (iobVar.K1) {
                    return;
                }
                if (iobVar.P1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) iobVar.m1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        iobVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new iob(iobVar.G1, iobVar.E1, tL_inputStickerSetID, null, null, iobVar.K0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList9 = iobVar.R1;
                if (arrayList9 != null) {
                    if (i < 0 || i >= arrayList9.size()) {
                        return;
                    }
                    xpa xpaVar = (xpa) iobVar.R1.get(i);
                    iobVar.N1 = xpaVar;
                    if (xpaVar.c) {
                        TextView textView = iobVar.z1;
                        textView.setText(u24.m(xpaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        iobVar.y1.l(xz5.g(iobVar.N1.a), null, null, null, null, iobVar.N1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iobVar.v1.getLayoutParams();
                        layoutParams.topMargin = iobVar.X1;
                        iobVar.v1.setLayoutParams(layoutParams);
                        iobVar.v1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(iobVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = iobVar.L1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                iobVar.M1 = iobVar.L1.documents.get(i);
                int i15 = 0;
                while (true) {
                    if (i15 < iobVar.M1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = iobVar.M1.attributes.get(i15);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str2 = documentAttribute.alt;
                            if (str2 != null && str2.length() > 0) {
                                TextView textView2 = iobVar.z1;
                                textView2.setText(u24.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i15++;
                        }
                    }
                }
                TextView textView3 = iobVar.z1;
                String str3 = (String) x57.e0(iobVar.a).g0.f(iobVar.M1.id);
                if (str3 == null) {
                    str3 = "";
                }
                textView3.setText(u24.m(str3, iobVar.z1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = iobVar.L1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !p13.e().n(view)) {
                    iobVar.y1.getImageReceiver().a0(xz5.b(iobVar.M1), null, xz5.c(ok4.y(iobVar.M1.thumbs, 90, false, null, false), iobVar.M1), null, "webp", iobVar.L1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) iobVar.v1.getLayoutParams();
                    layoutParams2.topMargin = iobVar.X1;
                    iobVar.v1.setLayoutParams(layoutParams2);
                    iobVar.v1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(iobVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 20:
                izb izbVar = (izb) this.b;
                String str4 = ((hzb) view).a;
                if (!izbVar.s || (gzbVar = izbVar.c) == null || !(gzbVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (izbVar.c0 != null) {
                    intValue = ((Spanned) izbVar.c.getFieldText()).getSpanStart(izbVar.c0);
                    intValue2 = ((Spanned) izbVar.c.getFieldText()).getSpanEnd(izbVar.c0);
                } else {
                    Integer num = izbVar.e0;
                    if (num == null || izbVar.f0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = izbVar.f0.intValue();
                    izbVar.f0 = null;
                    izbVar.e0 = null;
                }
                Editable editText = izbVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (izbVar.c0 != null) {
                    if (izbVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) izbVar.c.getFieldText()).removeSpan(izbVar.c0);
                    }
                    izbVar.c0 = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i16 = intValue2 - length;
                while (i16 >= 0) {
                    int i17 = i16 + length;
                    if (obj4.substring(i16, i17).equals(substring)) {
                        ?? fontMetricsInt = izbVar.c.getEditField() != null ? izbVar.c.getEditField().getPaint().getFontMetricsInt() : r12;
                        if (fontMetricsInt == 0) {
                            Paint paint = new Paint();
                            paint.setTextSize(cn.M(18.0f));
                            fontMetricsInt = paint.getFontMetricsInt();
                        }
                        if (str4 == null || !str4.startsWith("animated_")) {
                            m = u24.m(str4, fontMetricsInt, true, r12, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str4.substring(9));
                                TLRPC.Document e = rn.e(izbVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(fi7.V(e));
                                spannableString.setSpan(e == null ? new co(parseLong, (Paint.FontMetricsInt) fontMetricsInt) : new co(e, (Paint.FontMetricsInt) fontMetricsInt), 0, spannableString.length(), 33);
                                m = spannableString;
                            } catch (Exception unused) {
                                m = null;
                            }
                        }
                        if (m == null || ((coVarArr = (co[]) editText.getSpans(i16, i17, co.class)) != null && coVarArr.length > 0)) {
                            i2 = 3;
                            izbVar.performHapticFeedback(i2, 1);
                            u24.a(str4);
                            izbVar.s = false;
                            izbVar.w = true;
                            izbVar.M = (byte) 0;
                            gsbVar = izbVar.d;
                            if (gsbVar != null) {
                                gsbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        r24[] r24VarArr = (r24[]) editText.getSpans(i16, i17, r24.class);
                        if (r24VarArr != null) {
                            for (r24 r24Var : r24VarArr) {
                                editText.removeSpan(r24Var);
                            }
                        }
                        editText.replace(i16, i17, "");
                        editText.insert(i16, m);
                        i16 -= length;
                        i3 = 3;
                        r12 = null;
                    } else {
                        i2 = i3;
                        izbVar.performHapticFeedback(i2, 1);
                        u24.a(str4);
                        izbVar.s = false;
                        izbVar.w = true;
                        izbVar.M = (byte) 0;
                        gsbVar = izbVar.d;
                        if (gsbVar != null) {
                        }
                    }
                }
                i2 = i3;
                izbVar.performHapticFeedback(i2, 1);
                u24.a(str4);
                izbVar.s = false;
                izbVar.w = true;
                izbVar.M = (byte) 0;
                gsbVar = izbVar.d;
                if (gsbVar != null) {
                }
                break;
            case 21:
                ((d2c) this.b).M0(i);
                return;
            case 22:
                suc sucVar8 = ((c2c) this.b).W1;
                if (sucVar8 != null) {
                    sucVar8.G(i - 1);
                    return;
                }
                return;
            case 23:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i18 = ThemeEditorView.EditorAlert.F1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    zo9 adapter = editorAlert.l1.getAdapter();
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
                        p9c p9cVar = (p9c) themeEditorView.e.get(i21);
                        int i22 = p9cVar.e;
                        if (i22 == l8c.ye) {
                            rq2 rq2Var = themeEditorView.m;
                            i01 j6 = j19.j((Activity) rq2Var.c, false, 1, null);
                            j6.R = xo6.M0(2131752046, null);
                            j6.S = true;
                            CharSequence[] charSequenceArr2 = {xo6.M0(2131752036, null), xo6.M0(2131745209, null), xo6.M0(2131745216, null), xo6.M0(2131751523, null)};
                            j50 j50Var = new j50(rq2Var, b);
                            j6.O = charSequenceArr2;
                            j6.P = null;
                            j6.N = j50Var;
                            j6.show();
                            return;
                        }
                        int v0 = l8c.v0(p9cVar.i, i22, false);
                        p9cVar.h = v0;
                        if (i21 == 0) {
                            editorAlert.k1.c(v0);
                        }
                    }
                    editorAlert.B0(true);
                    return;
                }
                return;
            case 24:
                hbc hbcVar = (hbc) this.b;
                boolean z3 = hbcVar.b1 != null;
                hbcVar.m1(i);
                if (z3 == (hbcVar.b1 == null)) {
                    hbcVar.V0();
                    hbcVar.y1();
                }
                hbcVar.A1();
                hbcVar.O0[1].a(hbcVar.b1 != null, true);
                hbcVar.U0.n1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = cn.M(52.0f);
                int i23 = left - M2;
                b9c b9cVar = hbcVar.U0;
                if (i23 < 0) {
                    b9cVar.C0(i23, 0, null);
                    return;
                }
                int i24 = right + M2;
                if (i24 > b9cVar.getMeasuredWidth()) {
                    b9c b9cVar2 = hbcVar.U0;
                    b9cVar2.C0(i24 - b9cVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 25:
                a(i, view);
                return;
            case 26:
                ((qkc) this.b).Q0(view);
                return;
            case 27:
                qkc qkcVar = ((mkc) this.b).z0;
                long j7 = qkcVar.a;
                if (view instanceof zic) {
                    px4.m(qkcVar, j7, ((zic) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof nkc) {
                        nkc nkcVar = (nkc) view;
                        px4.m(qkcVar, j7, nkcVar.Q, nkcVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 28:
                jlc jlcVar = (jlc) this.b;
                ArrayList arrayList11 = jlcVar.a0;
                if (i < 0 || i >= arrayList11.size()) {
                    return;
                }
                glc glcVar = (glc) arrayList11.get(i);
                long j8 = glcVar.a;
                if (j8 != 0) {
                    jlcVar.b0 = jlcVar.b0 != j8 ? j8 : 0L;
                } else {
                    jlcVar.c0 = glcVar.b.equals(jlcVar.c0) ? null : glcVar.b;
                }
                cn.e0(jlcVar.V, new buc((byte) 1));
                jlcVar.l(false);
                jlcVar.n();
                return;
            default:
                jrc jrcVar = (jrc) this.b;
                zo9 adapter2 = jrcVar.n.getAdapter();
                pob pobVar = jrcVar.w;
                if (adapter2 == pobVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) pobVar.O.get(i);
                } else {
                    irc ircVar = jrcVar.s;
                    stickerSetCovered = i < ircVar.x ? (TLRPC.StickerSetCovered) ircVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    jrcVar.b(stickerSetCovered.set, null);
                    return;
                }
                return;
        }
    }
}
