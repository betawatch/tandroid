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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf9 implements in9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nf9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        vo9 N;
        qgc qgcVar = (qgc) this.b;
        int i2 = qgcVar.L;
        HashSet hashSet = qgcVar.x;
        if (view instanceof ip5) {
            ip5 ip5Var = (ip5) view;
            TLRPC.Chat chat = (TLRPC.Chat) ip5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(chat.id));
            long j = chat.id;
            byte b = 0;
            byte b2 = 1;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                ip5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                ip5Var.c(true, true);
            }
            if (hashSet.isEmpty() && qgcVar.w != -1 && qgcVar.n.getVisibility() == 0) {
                qgcVar.w = -1;
                qgcVar.n.animate().setListener(null).cancel();
                qgcVar.n.animate().translationY(i2).setDuration(200L).setListener(new mgc(qgcVar, b)).start();
                un9 un9Var = qgcVar.s.getVisibility() == 0 ? qgcVar.b : qgcVar.a;
                un9Var.j1(false);
                int M0 = ((bi6) un9Var.getLayoutManager()).M0();
                if ((M0 == un9Var.getAdapter().b() - 1 || (M0 == un9Var.getAdapter().b() - 2 && un9Var == qgcVar.a)) && (N = un9Var.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == qgcVar.d.c - 2) {
                        bottom += cn.M(12.0f);
                    }
                    if (un9Var.getMeasuredHeight() - bottom <= i2) {
                        un9Var.setTranslationY(-(un9Var.getMeasuredHeight() - bottom));
                        un9Var.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                qgcVar.a.setPadding(0, 0, 0, 0);
                qgcVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && qgcVar.n.getVisibility() == 8 && qgcVar.w != 1) {
                qgcVar.w = 1;
                qgcVar.n.setVisibility(0);
                qgcVar.n.setTranslationY(i2);
                qgcVar.n.animate().setListener(null).cancel();
                qgcVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new mgc(qgcVar, b2)).start();
                qgcVar.a.setPadding(0, 0, 0, i2 - cn.M(12.0f));
                qgcVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                qgcVar.c.setText(uo6.a0("LeaveChats", null, 2131748638, uo6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (hashSet.isEmpty()) {
                return;
            }
            un9 un9Var2 = qgcVar.s.getVisibility() == 0 ? qgcVar.b : qgcVar.a;
            int height = un9Var2.getHeight() - view.getBottom();
            if (height < i2) {
                un9Var2.C0(0, i2 - height, null);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:130|(3:132|(1:134)|135)|136|(2:138|(5:140|(1:142)(1:184)|(1:144)|(1:183)(5:148|149|150|(1:152)(1:180)|153)|(5:160|161|162|163|(2:165|166)(1:167))(3:170|(3:172|(2:175|173)|176)(1:178)|177))(6:185|186|161|162|163|(0)(0)))|187|186|161|162|163|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0945, code lost:
    
        if (r4 != 0) goto L360;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r8v32, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r9v13, types: [int[]] */
    @Override // in9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        TLRPC.Document document;
        lg9 lg9Var;
        gk9 gk9Var;
        yrc G;
        yrc G2;
        yrc G3;
        yrc G4;
        glb[] glbVarArr;
        TLRPC.StickerSet stickerSet;
        ayb aybVar;
        int intValue;
        int intValue2;
        int i2;
        irb irbVar;
        CharSequence charSequence;
        co[] coVarArr;
        ArrayList arrayList;
        TLRPC.StickerSetCovered stickerSetCovered;
        byte b = 21;
        byte b2 = 5;
        int i3 = 3;
        int i4 = 0;
        switch (this.a) {
            case 0:
                kg9 kg9Var = (kg9) this.b;
                if (!(view instanceof rf9) || (document = ((rf9) view).e) == null) {
                    return;
                }
                long j = document.id;
                if (j != 0) {
                    ng9 ng9Var = kg9Var.a;
                    if (ng9Var.d != null) {
                        if (!ng9Var.getUserConfig().p() && ((lg9Var = ng9Var.h) == null || !lg9Var.L.contains(Long.valueOf(j)))) {
                            bh9 bh9Var = ng9Var.d;
                            bh9Var.getClass();
                            bh9Var.d1(0, uo6.M0(2131746039, null), uo6.M0(2131746037, null));
                            bh9Var.i0();
                            return;
                        }
                        bh9 bh9Var2 = ng9Var.d;
                        bh9Var2.getClass();
                        String str = "c:" + j;
                        HashMap hashMap = bh9Var2.N;
                        if (!hashMap.containsKey(str)) {
                            rn l = rn.l(bh9Var2.b, 2, document);
                            l.b(bh9Var2);
                            hashMap.put(str, l);
                        }
                        if (!str.startsWith("c:")) {
                            str = str.replace("️", "");
                        }
                        ArrayList arrayList2 = bh9Var2.M;
                        int indexOf = arrayList2.indexOf(str);
                        if (indexOf >= 0) {
                            arrayList2.remove(indexOf);
                        } else {
                            if (arrayList2.size() >= 6) {
                                arrayList2.remove(0);
                            }
                            arrayList2.add(str);
                        }
                        bh9Var2.c();
                        bh9Var2.i0();
                        lg9 lg9Var2 = ng9Var.h;
                        if (lg9Var2 != null) {
                            ArrayList a = lg9Var2.a();
                            a.remove(Long.valueOf(j));
                            a.add(0, Long.valueOf(j));
                            while (a.size() > 21) {
                                pl4.v(1, a);
                            }
                            StringBuilder sb = new StringBuilder();
                            for (int i5 = 0; i5 < a.size(); i5++) {
                                if (i5 > 0) {
                                    sb.append(',');
                                }
                                sb.append(a.get(i5));
                            }
                            cq7.w1(lg9Var2.a).d4.edit().putString("qrAppliedEmoji", sb.toString()).apply();
                            lg9Var2.N = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                jk9 jk9Var = (jk9) this.b;
                ArrayList arrayList3 = jk9Var.n;
                int d = jk9Var.f.d(i);
                if (d == 0) {
                    ik9 ik9Var = jk9Var.I;
                    if (ik9Var != null) {
                        ik9Var.h(qh7.F1(((TLRPC.MessagePeerReaction) arrayList3.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList3.get(i));
                        return;
                    }
                    return;
                }
                if (d != 1 || (gk9Var = jk9Var.K) == null) {
                    return;
                }
                gk9Var.c(jk9Var.M);
                return;
            case 2:
                bl9 bl9Var = (bl9) this.b;
                al9 al9Var = bl9Var.k0;
                if (al9Var == null || !(view instanceof zk9)) {
                    return;
                }
                al9Var.y(bl9Var, ((zk9) view).e, false, false);
                return;
            case 3:
                ((gl9) this.b).n0(view);
                return;
            case 4:
                ((ru9) this.b).k0(i, view);
                return;
            case 5:
                g6a g6aVar = (g6a) this.b;
                if (i == 1) {
                    g6aVar.h0(2131745547, new CharSequence[]{"480p", "360p"}, new ou9((byte) 4));
                    return;
                }
                if (i == 2) {
                    g6aVar.h0(2131745557, new CharSequence[]{uo6.M0(2131745556, null), uo6.M0(2131745554, null), uo6.M0(2131745555, null)}, new ou9((byte) 5));
                    return;
                }
                if (i == 3) {
                    g6aVar.h0(2131745550, new CharSequence[]{"30 FPS", "60 FPS"}, new ou9((byte) 6));
                    return;
                }
                if (i != 4) {
                    if (i == 7) {
                        hp0 hp0Var = n4e.f;
                        boolean z = !hp0Var.a();
                        synchronized (hp0Var) {
                            hp0Var.b = z;
                            hp0Var.a = true;
                            xta.a.edit().putBoolean("round_video_composition", z).apply();
                        }
                        ((k50) g6aVar.c).g(i);
                        return;
                    }
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[4];
                while (true) {
                    int[] iArr = g6a.d;
                    if (i4 >= 3) {
                        g6aVar.h0(2131745558, charSequenceArr, new ou9((byte) 7));
                        return;
                    } else {
                        charSequenceArr[i4] = g6a.g0(iArr[i4]);
                        i4++;
                    }
                }
            case 6:
                mja mjaVar = (mja) this.b;
                yrc G5 = mjaVar.c2.G(i - 1);
                if (G5 != null) {
                    Object obj = G5.H;
                    if ((obj instanceof TLRPC.User) || (obj instanceof TLRPC.Chat)) {
                        ((ub9) view).u(true, true);
                        mjaVar.U1 = (TLObject) G5.H;
                        mjaVar.V0(true);
                        mjaVar.c2.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                sja sjaVar = (sja) this.b;
                d81 d81Var = sjaVar.W1;
                HashSet hashSet = sjaVar.T1;
                jtc jtcVar = sjaVar.a2;
                if (jtcVar == null || (G = jtcVar.G(i - 1)) == null) {
                    return;
                }
                Object obj2 = G.H;
                if (obj2 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj2;
                    int i6 = savedStarGift.msg_id;
                    long j2 = i6 == 0 ? savedStarGift.saved_id : i6;
                    if (hashSet.contains(Long.valueOf(j2))) {
                        hashSet.remove(Long.valueOf(j2));
                        ((u85) view).c(false, true);
                        G.e = false;
                    } else {
                        hashSet.add(Long.valueOf(j2));
                        ((u85) view).c(true, true);
                        G.e = true;
                    }
                    d81Var.setEnabled(hashSet.size() > 0);
                    d81Var.c(hashSet.size(), true);
                    return;
                }
                return;
            case 8:
                ((vja) this.b).V0(i, view);
                return;
            case 9:
                ((SessionsActivity) this.b).s0(i);
                return;
            case 10:
                ms5 ms5Var = (ms5) view;
                jwa jwaVar = ((gwa) this.b).O;
                TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) i57.e0(jwaVar.a).m1.get(i);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                TLRPC.Peer peer = tL_topPeer.peer;
                long j3 = peer.user_id;
                if (j3 != 0) {
                    r8 = j3;
                } else {
                    long j4 = peer.channel_id;
                    if (j4 == 0) {
                        j4 = peer.chat_id;
                        break;
                    }
                    r8 = -j4;
                }
                if (ms5Var.I) {
                    jwaVar.O0(r8, ms5Var);
                    return;
                }
                tL_dialog.id = r8;
                jwaVar.K0(null, tL_dialog);
                boolean z2 = jwaVar.O1.h(r8) >= 0;
                if (ms5Var.x) {
                    ms5Var.w.a(z2, true);
                    return;
                }
                return;
            case 11:
                x1b x1bVar = (x1b) this.b;
                int i7 = i - 1;
                if (i7 < 0 || i7 >= pq6.g()) {
                    return;
                }
                x1bVar.q1.a(x1b.z0(i7));
                x1bVar.dismiss();
                return;
            case 12:
                g9b g9bVar = (g9b) this.b;
                yrc G6 = g9bVar.R1.G(i - 1);
                Object obj3 = G6 != null ? G6.H : null;
                if (obj3 instanceof TLRPC.User) {
                    cq7.w1(g9bVar.a).M3(g9bVar.i1, (TLRPC.User) obj3, null, 0, null, false, false);
                    return;
                }
                return;
            case 13:
                ((eib) this.b).U0(i);
                return;
            case 14:
                ohb ohbVar = (ohb) this.b;
                jtc jtcVar2 = ohbVar.V1;
                if (jtcVar2 == null || (G2 = jtcVar2.G(i - 1)) == null) {
                    return;
                }
                jtc jtcVar3 = ohbVar.V1;
                if (G2.d == -1) {
                    ohbVar.W1 = !ohbVar.W1;
                    jtcVar3.O(true);
                    ohbVar.m1.C0(0, cn.M(200.0f), k93.g);
                    return;
                }
                if (G2.J(phb.class) && (G2.H instanceof TL_stars.TL_starsGiftOption)) {
                    Context X = cn.X(ohbVar.getContext());
                    if (X == null) {
                        X = LaunchActivity.N1;
                    }
                    Context context = X;
                    if (context != null) {
                        long j5 = ohbVar.T1.id;
                        zfb v = zfb.v(ohbVar.a, false);
                        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) G2.H;
                        e55 e55Var = new e55((Object) ohbVar, (Object) G2, j5, (byte) 6);
                        int i8 = v.a;
                        if (!cq7.w1(i8).o5()) {
                            e R = LaunchActivity.R();
                            if (R == null || R.getContext() == null) {
                                zfb.d0(context, null);
                                return;
                            } else {
                                zfb.d0(R.getContext(), R.getResourceProvider());
                                return;
                            }
                        }
                        if (!e41.b() && yk0.h().j()) {
                            TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = new TLRPC.TL_inputStorePaymentStarsGift();
                            tL_inputStorePaymentStarsGift.stars = tL_starsGiftOption.stars;
                            tL_inputStorePaymentStarsGift.currency = tL_starsGiftOption.currency;
                            tL_inputStorePaymentStarsGift.amount = tL_starsGiftOption.amount;
                            tL_inputStorePaymentStarsGift.user_id = cq7.w1(i8).s1(j5);
                            x53 x53Var = new x53();
                            x53Var.c = "inapp";
                            x53Var.b = tL_starsGiftOption.store_product;
                            yk0.h().o(Arrays.asList(x53Var.a()), new si(v, e55Var, tL_inputStorePaymentStarsGift, tL_starsGiftOption, context));
                            return;
                        }
                        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift2 = new TLRPC.TL_inputStorePaymentStarsGift();
                        tL_inputStorePaymentStarsGift2.stars = tL_starsGiftOption.stars;
                        tL_inputStorePaymentStarsGift2.amount = tL_starsGiftOption.amount;
                        tL_inputStorePaymentStarsGift2.currency = tL_starsGiftOption.currency;
                        tL_inputStorePaymentStarsGift2.user_id = cq7.w1(i8).s1(j5);
                        TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = new TLRPC.TL_inputInvoiceStars();
                        tL_inputInvoiceStars.purpose = tL_inputStorePaymentStarsGift2;
                        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                        JSONObject u = rz0.u(zfb.F(), false);
                        if (u != null) {
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                            tL_dataJSON.data = u.toString();
                        }
                        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceStars;
                        ConnectionsManager.getInstance(i8).sendRequest(tLMethod_payments_getPaymentForm, new q39(v, e55Var, tL_inputInvoiceStars, b));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                thb thbVar = (thb) this.b;
                jtc jtcVar4 = thbVar.Y1;
                if (jtcVar4 == null || (G3 = jtcVar4.G(i - 1)) == null) {
                    return;
                }
                jtc jtcVar5 = thbVar.Y1;
                if (G3.d == -1) {
                    thbVar.Z1 = !thbVar.Z1;
                    jtcVar5.O(true);
                    return;
                } else {
                    if (G3.J(phb.class) && (G3.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X2 = cn.X(thbVar.getContext());
                        if (X2 == null) {
                            X2 = LaunchActivity.N1;
                        }
                        if (X2 != null) {
                            zfb.v(thbVar.a, false).d(X2, (TL_stars.TL_starsTopupOption) G3.H, new ym7(thbVar, G3, (byte) 16), thbVar.W1);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 16:
                uhb uhbVar = (uhb) this.b;
                jtc jtcVar6 = uhbVar.S1;
                if (jtcVar6 == null || (G4 = jtcVar6.G(i - 1)) == null) {
                    return;
                }
                jtc jtcVar7 = uhbVar.S1;
                if (G4.d == -1) {
                    uhbVar.T1 = !uhbVar.T1;
                    jtcVar7.O(true);
                    uhbVar.m1.C0(0, cn.M(300.0f), null);
                    return;
                } else {
                    if (G4.J(phb.class) && (G4.H instanceof TL_stars.TL_starsTopupOption)) {
                        Activity X3 = cn.X(uhbVar.getContext());
                        if (X3 == null) {
                            X3 = LaunchActivity.N1;
                        }
                        if (X3 != null) {
                            zfb.v(uhbVar.a, false).d(X3, (TL_stars.TL_starsTopupOption) G4.H, new ym7(uhbVar, G4, (byte) 17), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 17:
                mkb mkbVar = (mkb) this.b;
                ArrayList arrayList4 = mkbVar.R;
                ArrayList arrayList5 = mkbVar.S;
                sjb sjbVar = mkbVar.a0;
                int i9 = sjbVar.M;
                if (i >= i9 && i <= sjbVar.N) {
                    kkb kkbVar = (kkb) mkbVar.C0.get(i - i9);
                    bk7 bk7Var = new bk7(mkbVar.b, kkbVar.b, true);
                    bk7Var.i0 = kkbVar;
                    mkbVar.presentFragment(bk7Var);
                    return;
                }
                int i10 = sjbVar.Y;
                if (i >= i10 && i <= sjbVar.Z) {
                    ((gkb) mkbVar.U.get(i - i10)).b(mkbVar);
                    return;
                }
                int i11 = sjbVar.V;
                if (i >= i11 && i <= sjbVar.W) {
                    ((gkb) arrayList5.get(i - i11)).b(mkbVar);
                    return;
                }
                int i12 = sjbVar.b0;
                if (i >= i12 && i <= sjbVar.c0) {
                    ((gkb) mkbVar.T.get(i - i12)).b(mkbVar);
                    return;
                }
                if (i == sjbVar.d0) {
                    int size = arrayList4.size() - arrayList5.size();
                    int i13 = mkbVar.a0.d0;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    sjb sjbVar2 = mkbVar.a0;
                    if (sjbVar2 != null) {
                        sjbVar2.E();
                        mkbVar.W.setItemAnimator(mkbVar.b0);
                        mkbVar.a0.p(i13 + 1, size);
                        mkbVar.a0.s(i13);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                jlb jlbVar = (jlb) this.b;
                if (i < 1 || (glbVarArr = jlbVar.j3) == null) {
                    return;
                }
                glb glbVar = glbVarArr[i - 1];
                int M = cn.M(64.0f);
                if (jlbVar.getMeasuredWidth() - view.getRight() < M) {
                    jlbVar.C0(M - (jlbVar.getMeasuredWidth() - view.getRight()), 0, k93.h);
                } else if (view.getLeft() < M) {
                    jlbVar.C0(-(M - view.getLeft()), 0, k93.h);
                }
                cxc cxcVar = jlbVar.y3;
                if (cxcVar != null) {
                    cxcVar.a(glbVar);
                    return;
                }
                return;
            case 19:
                jnb jnbVar = (jnb) this.b;
                if (view instanceof dnb) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = jnbVar.L1;
                    e eVar = jnbVar.E1;
                    z6c z6cVar = jnbVar.K0;
                    if (eVar != null) {
                        Context context2 = eVar.getContext();
                        if (!(eVar instanceof wx1)) {
                            onb.a(tL_messages_stickerSet, eVar, z6cVar);
                            return;
                        }
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert3, 0, z6cVar, context2);
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        y50.t(null, 2131744315, arrayList6, R.drawable.menu_sticker_add, arrayList8);
                        arrayList7.add(0);
                        arrayList6.add(uo6.M0(2131744322, null));
                        arrayList8.add(Integer.valueOf(R.drawable.menu_sticker_select));
                        arrayList7.add(1);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ij ijVar = new ij(o8Var, arrayList7, tL_messages_stickerSet, eVar, z6cVar);
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList8.get(i14)).intValue(), (CharSequence) arrayList6.get(i14), false, z6cVar);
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
                if (jnbVar.K1) {
                    return;
                }
                if (jnbVar.P1 != null) {
                    TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) jnbVar.m1.f.get(i);
                    if (stickerSetCovered2 != null) {
                        jnbVar.dismiss();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet2 = stickerSetCovered2.set;
                        tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                        tL_inputStickerSetID.id = stickerSet2.id;
                        new jnb(jnbVar.G1, jnbVar.E1, tL_inputStickerSetID, null, null, jnbVar.K0).show();
                        return;
                    }
                    return;
                }
                ArrayList arrayList9 = jnbVar.R1;
                if (arrayList9 != null) {
                    if (i < 0 || i >= arrayList9.size()) {
                        return;
                    }
                    xoa xoaVar = (xoa) jnbVar.R1.get(i);
                    jnbVar.N1 = xoaVar;
                    if (xoaVar.c) {
                        TextView textView = jnbVar.z1;
                        textView.setText(s24.m(xoaVar.b, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        jnbVar.y1.l(tz5.g(jnbVar.N1.a), null, null, null, null, jnbVar.N1.e ? "tgs" : null, 0, null);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jnbVar.v1.getLayoutParams();
                        layoutParams.topMargin = jnbVar.X1;
                        jnbVar.v1.setLayoutParams(layoutParams);
                        jnbVar.v1.setVisibility(0);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(jnbVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = jnbVar.L1;
                if (tL_messages_stickerSet2 == null || i < 0 || i >= tL_messages_stickerSet2.documents.size()) {
                    return;
                }
                jnbVar.M1 = jnbVar.L1.documents.get(i);
                int i15 = 0;
                while (true) {
                    if (i15 < jnbVar.M1.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = jnbVar.M1.attributes.get(i15);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                            String str2 = documentAttribute.alt;
                            if (str2 != null && str2.length() > 0) {
                                TextView textView2 = jnbVar.z1;
                                textView2.setText(s24.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                        } else {
                            i15++;
                        }
                    }
                }
                TextView textView3 = jnbVar.z1;
                String str3 = (String) i57.e0(jnbVar.a).g0.f(jnbVar.M1.id);
                if (str3 == null) {
                    str3 = "";
                }
                textView3.setText(s24.m(str3, jnbVar.z1.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = jnbVar.L1;
                if ((tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || !stickerSet.emojis) && !n13.e().n(view)) {
                    jnbVar.y1.getImageReceiver().a0(tz5.b(jnbVar.M1), null, tz5.c(mk4.y(jnbVar.M1.thumbs, 90, false, null, false), jnbVar.M1), null, "webp", jnbVar.L1, 1);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) jnbVar.v1.getLayoutParams();
                    layoutParams2.topMargin = jnbVar.X1;
                    jnbVar.v1.setLayoutParams(layoutParams2);
                    jnbVar.v1.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(jnbVar.v1, (Property<FrameLayout, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(200L);
                    animatorSet2.start();
                    return;
                }
                return;
            case 20:
                cyb cybVar = (cyb) this.b;
                String str4 = ((byb) view).a;
                if (!cybVar.s || (aybVar = cybVar.c) == null || !(aybVar.getFieldText() instanceof Spanned)) {
                    return;
                }
                if (cybVar.c0 != null) {
                    intValue = ((Spanned) cybVar.c.getFieldText()).getSpanStart(cybVar.c0);
                    intValue2 = ((Spanned) cybVar.c.getFieldText()).getSpanEnd(cybVar.c0);
                } else {
                    Integer num = cybVar.e0;
                    if (num == null || cybVar.f0 == null) {
                        return;
                    }
                    intValue = num.intValue();
                    intValue2 = cybVar.f0.intValue();
                    cybVar.f0 = null;
                    cybVar.e0 = null;
                }
                Editable editText = cybVar.c.getEditText();
                if (editText == null || intValue < 0 || intValue2 < 0 || intValue > editText.length() || intValue2 > editText.length()) {
                    return;
                }
                if (cybVar.c0 != null) {
                    if (cybVar.c.getFieldText() instanceof Spannable) {
                        ((Spannable) cybVar.c.getFieldText()).removeSpan(cybVar.c0);
                    }
                    cybVar.c0 = null;
                }
                String obj4 = editText.toString();
                String substring = obj4.substring(intValue, intValue2);
                int length = substring.length();
                int i16 = intValue2 - length;
                while (i16 >= 0) {
                    int i17 = i16 + length;
                    if (obj4.substring(i16, i17).equals(substring)) {
                        ?? fontMetricsInt = cybVar.c.getEditField() != null ? cybVar.c.getEditField().getPaint().getFontMetricsInt() : r13;
                        if (fontMetricsInt == 0) {
                            Paint paint = new Paint();
                            paint.setTextSize(cn.M(18.0f));
                            fontMetricsInt = paint.getFontMetricsInt();
                        }
                        if (str4 == null || !str4.startsWith("animated_")) {
                            charSequence = s24.m(str4, fontMetricsInt, true, r13, 0);
                        } else {
                            try {
                                long parseLong = Long.parseLong(str4.substring(9));
                                TLRPC.Document e = rn.e(cybVar.a, parseLong);
                                SpannableString spannableString = new SpannableString(qh7.V(e));
                                spannableString.setSpan(e == null ? new co(parseLong, (Paint.FontMetricsInt) fontMetricsInt) : new co(e, (Paint.FontMetricsInt) fontMetricsInt), 0, spannableString.length(), 33);
                                charSequence = spannableString;
                            } catch (Exception unused) {
                                charSequence = null;
                            }
                        }
                        if (charSequence == null || ((coVarArr = (co[]) editText.getSpans(i16, i17, co.class)) != null && coVarArr.length > 0)) {
                            i2 = 3;
                            cybVar.performHapticFeedback(i2, 1);
                            s24.a(str4);
                            cybVar.s = false;
                            cybVar.w = true;
                            cybVar.M = (byte) 0;
                            irbVar = cybVar.d;
                            if (irbVar != null) {
                                irbVar.invalidate();
                                return;
                            }
                            return;
                        }
                        p24[] p24VarArr = (p24[]) editText.getSpans(i16, i17, p24.class);
                        if (p24VarArr != null) {
                            for (p24 p24Var : p24VarArr) {
                                editText.removeSpan(p24Var);
                            }
                        }
                        editText.replace(i16, i17, "");
                        editText.insert(i16, charSequence);
                        i16 -= length;
                        i3 = 3;
                        r13 = null;
                    } else {
                        i2 = i3;
                        cybVar.performHapticFeedback(i2, 1);
                        s24.a(str4);
                        cybVar.s = false;
                        cybVar.w = true;
                        cybVar.M = (byte) 0;
                        irbVar = cybVar.d;
                        if (irbVar != null) {
                        }
                    }
                }
                i2 = i3;
                cybVar.performHapticFeedback(i2, 1);
                s24.a(str4);
                cybVar.s = false;
                cybVar.w = true;
                cybVar.M = (byte) 0;
                irbVar = cybVar.d;
                if (irbVar != null) {
                }
                break;
            case 21:
                ((x0c) this.b).M0(i);
                return;
            case 22:
                jtc jtcVar8 = ((w0c) this.b).W1;
                if (jtcVar8 != null) {
                    jtcVar8.G(i - 1);
                    return;
                }
                return;
            case 23:
                ThemeEditorView.EditorAlert editorAlert = (ThemeEditorView.EditorAlert) this.b;
                int i18 = ThemeEditorView.EditorAlert.F1;
                ThemeEditorView themeEditorView = ThemeEditorView.this;
                if (i != 0) {
                    zn9 adapter = editorAlert.l1.getAdapter();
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
                        h8c h8cVar = (h8c) themeEditorView.e.get(i21);
                        int i22 = h8cVar.e;
                        if (i22 == d7c.ye) {
                            pq2 pq2Var = themeEditorView.m;
                            h01 j6 = k09.j((Activity) pq2Var.c, false, 1, null);
                            j6.R = uo6.M0(2131752046, null);
                            j6.S = true;
                            CharSequence[] charSequenceArr2 = {uo6.M0(2131752036, null), uo6.M0(2131745212, null), uo6.M0(2131745219, null), uo6.M0(2131751523, null)};
                            j50 j50Var = new j50(pq2Var, b2);
                            j6.O = charSequenceArr2;
                            j6.P = null;
                            j6.N = j50Var;
                            j6.show();
                            return;
                        }
                        int v0 = d7c.v0(h8cVar.i, i22, false);
                        h8cVar.h = v0;
                        if (i21 == 0) {
                            editorAlert.k1.c(v0);
                        }
                    }
                    editorAlert.B0(true);
                    return;
                }
                return;
            case 24:
                y9c y9cVar = (y9c) this.b;
                boolean z3 = y9cVar.b1 != null;
                y9cVar.m1(i);
                if (z3 == (y9cVar.b1 == null)) {
                    y9cVar.V0();
                    y9cVar.y1();
                }
                y9cVar.A1();
                y9cVar.O0[1].a(y9cVar.b1 != null, true);
                y9cVar.U0.n1();
                int left = view.getLeft();
                int right = view.getRight();
                int M2 = cn.M(52.0f);
                int i23 = left - M2;
                t7c t7cVar = y9cVar.U0;
                if (i23 < 0) {
                    t7cVar.C0(i23, 0, null);
                    return;
                }
                int i24 = right + M2;
                if (i24 > t7cVar.getMeasuredWidth()) {
                    t7c t7cVar2 = y9cVar.U0;
                    t7cVar2.C0(i24 - t7cVar2.getMeasuredWidth(), 0, null);
                    return;
                }
                return;
            case 25:
                a(i, view);
                return;
            case 26:
                ((gjc) this.b).Q0(view);
                return;
            case 27:
                gjc gjcVar = ((cjc) this.b).z0;
                long j7 = gjcVar.a;
                if (view instanceof phc) {
                    nx4.m(gjcVar, j7, ((phc) view).getTopic(), 0);
                    return;
                } else {
                    if (view instanceof djc) {
                        djc djcVar = (djc) view;
                        nx4.m(gjcVar, j7, djcVar.Q, djcVar.getMessageId());
                        return;
                    }
                    return;
                }
            case 28:
                zjc zjcVar = (zjc) this.b;
                ArrayList arrayList11 = zjcVar.a0;
                if (i < 0 || i >= arrayList11.size()) {
                    return;
                }
                wjc wjcVar = (wjc) arrayList11.get(i);
                long j8 = wjcVar.a;
                if (j8 != 0) {
                    zjcVar.b0 = zjcVar.b0 != j8 ? j8 : 0L;
                } else {
                    zjcVar.c0 = wjcVar.b.equals(zjcVar.c0) ? null : wjcVar.b;
                }
                cn.e0(zjcVar.V, new ssc((byte) 1));
                zjcVar.l(false);
                zjcVar.n();
                return;
            default:
                aqc aqcVar = (aqc) this.b;
                zn9 adapter2 = aqcVar.n.getAdapter();
                qnb qnbVar = aqcVar.w;
                if (adapter2 == qnbVar) {
                    stickerSetCovered = (TLRPC.StickerSetCovered) qnbVar.O.get(i);
                } else {
                    zpc zpcVar = aqcVar.s;
                    stickerSetCovered = i < zpcVar.x ? (TLRPC.StickerSetCovered) zpcVar.f.get(i) : null;
                }
                if (stickerSetCovered != null) {
                    aqcVar.b(stickerSetCovered.set, null);
                    return;
                }
                return;
        }
    }
}
