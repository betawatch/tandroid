// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ og(y71 y71Var, TLObject tLObject, d01[] d01VarArr, bqd bqdVar, int i, g2d g2dVar) {
        this.a = (byte) 12;
        this.c = y71Var;
        this.d = tLObject;
        this.e = d01VarArr;
        this.h = bqdVar;
        this.b = i;
        this.f = g2dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01e1, code lost:
    
        if (r13.b.size() != r7.b.size()) goto L74;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        byte b2 = 12;
        byte b3 = 2;
        final int i = this.b;
        int i2 = 0;
        r8 = false;
        boolean z = false;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                new fja((Activity) obj5, (TLRPC.Chat) obj4, (TLRPC.User) obj, new bf(i, (ds7) obj3, b3), (bqd) obj2).show();
                break;
            case 1:
                xu5 xu5Var = (xu5) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj3;
                bw bwVar = (bw) obj2;
                xu5Var.r = false;
                if (!((bz) obj4).e.isEmpty()) {
                    if (tL_error == null) {
                        aic aicVar = (aic) tLObject;
                        if (aicVar.chats.isEmpty()) {
                            bwVar.a(4, false);
                            break;
                        } else {
                            wp7.w1(i).q4(aicVar.users, false);
                            wp7.w1(i).j4(aicVar.chats, false);
                            ms7.b0(i).r1(aicVar.users, aicVar.chats, false, true);
                            TLRPC.Chat chat = aicVar.chats.get(0);
                            xu5Var.n = chat;
                            if (!chat.left || chat.kicked) {
                                bwVar.a(4, false);
                                break;
                            } else {
                                bwVar.a(0, false);
                                break;
                            }
                        }
                    } else {
                        bwVar.a(4, false);
                        break;
                    }
                }
                break;
            case 2:
                ((pg0) obj5).e((Runnable[]) obj4, (Bitmap) obj, (x36) obj3, this.b, (zyf[]) obj2);
                break;
            case 3:
                hy0 hy0Var = (hy0) obj5;
                cy0 cy0Var = (cy0) obj;
                ey0 ey0Var = (ey0) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                boolean z2 = ((TLObject) obj4) instanceof TLRPC.TL_boolTrue;
                int i3 = this.b;
                if (z2) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "allowed");
                        hy0.t(i3, cy0Var, ey0Var, "write_access_requested", jSONObject);
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                } else if (tL_error2 != null) {
                    hy0Var.Y(tL_error2.text);
                    break;
                } else {
                    String[] strArr = {"cancelled"};
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hy0Var.getContext());
                    String M0 = oo6.M0(2131752841, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = oo6.M0(2131752842, null);
                    alertDialog$Builder.j(oo6.M0(2131752852, null), new n(hy0Var, strArr, (byte) 25));
                    alertDialog$Builder.g(oo6.M0(2131752847, null), new lo0((byte) 9));
                    hy0Var.W(3, dfVar, new xw0(strArr, i3, cy0Var, ey0Var, (byte) 1));
                    break;
                }
            case 4:
                TLObject tLObject2 = (TLObject) obj5;
                df dfVar2 = (df) obj4;
                Context context = (Context) obj;
                bqd bqdVar = (bqd) obj2;
                io5 io5Var = (io5) obj3;
                boolean z3 = tLObject2 instanceof TLRPC.Updates;
                int i4 = this.b;
                if (z3) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject2;
                    wp7.w1(i4).q4(updates.users, false);
                    wp7.w1(i4).j4(updates.chats, false);
                    ArrayList A0 = wp7.A0(updates, xac.class);
                    int size = A0.size();
                    TLRPC.GroupCall groupCall = null;
                    while (i2 < size) {
                        Object obj6 = A0.get(i2);
                        i2++;
                        groupCall = ((xac) obj6).call;
                    }
                    dfVar2.dismiss();
                    if (groupCall != null) {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        tL_inputGroupCall.id = groupCall.id;
                        tL_inputGroupCall.access_hash = groupCall.access_hash;
                        fc1.u0(context, i4, tL_inputGroupCall, groupCall.invite_link, bqdVar, true, true);
                        an.h3(io5Var);
                        break;
                    }
                } else if (tLObject2 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                    wp7.w1(i4).q4(groupcall.users, false);
                    wp7.w1(i4).j4(groupcall.chats, false);
                    ped pedVar = new ped();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall2 = new TLRPC.TL_inputGroupCall();
                    pedVar.call = tL_inputGroupCall2;
                    TLRPC.GroupCall groupCall2 = groupcall.call;
                    tL_inputGroupCall2.id = groupCall2.id;
                    tL_inputGroupCall2.access_hash = groupCall2.access_hash;
                    ConnectionsManager.getInstance(i4).sendRequest(pedVar, new ov(dfVar2, context, i4, pedVar, bqdVar, io5Var));
                    break;
                } else {
                    dfVar2.dismiss();
                    an.h3(io5Var);
                    break;
                }
                break;
            case 5:
                vg2 vg2Var = (vg2) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                hv0 hv0Var = (hv0) obj;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                HashSet hashSet2 = vg2Var.n;
                ArrayList arrayList2 = vg2Var.e;
                if (vg2Var.G.remove(Integer.valueOf(i))) {
                    if (tLObject3 != null) {
                        TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject3;
                        wp7.w1(vg2Var.C.a).q4(groupparticipants.users, false);
                        wp7.w1(vg2Var.C.a).j4(groupparticipants.chats, false);
                        int size2 = groupparticipants.participants.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            TLRPC.GroupCallParticipant groupCallParticipant = groupparticipants.participants.get(i5);
                            int i6 = size2;
                            long F1 = hh7.F1(groupCallParticipant.peer);
                            TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) vg2Var.d.f(F1);
                            if (groupCallParticipant2 != null) {
                                arrayList2.remove(groupCallParticipant2);
                                vg2Var.o(groupCallParticipant2, false);
                            }
                            vg2Var.d.k(F1, groupCallParticipant);
                            arrayList2.add(groupCallParticipant);
                            vg2Var.o(groupCallParticipant, true);
                            if (hashSet2.contains(Long.valueOf(F1))) {
                                Long valueOf = Long.valueOf(F1);
                                hashSet2.remove(valueOf);
                                vg2Var.j.remove(valueOf);
                            }
                            i5++;
                            size2 = i6;
                        }
                        if (vg2Var.b.participants_count < vg2Var.d.m()) {
                            vg2Var.b.participants_count = vg2Var.d.m();
                        }
                        vg2Var.B();
                        q28.f(vg2Var.C.a).k(q28.x2, Long.valueOf(vg2Var.c), Long.valueOf(vg2Var.b.id), Boolean.FALSE);
                        if (hv0Var != null) {
                            ((VoIPService) hv0Var.c).lambda$createGroupInstance$73(hv0Var.b, (int[]) hv0Var.d, arrayList);
                        } else {
                            vg2Var.x();
                        }
                    }
                    hashSet.removeAll(arrayList);
                    break;
                }
                break;
            case 6:
                wg wgVar = (wg) obj3;
                int k = mi4.k(((ki4) obj5).a, i, (TLMethod) obj, new k34(wgVar, (ArrayList) obj2, r9), 0);
                ((int[]) obj4)[0] = k;
                if (k == 0) {
                    mi4.e.postRunnable(new ji4(wgVar, (byte) 2), 0L);
                    break;
                }
                break;
            case 7:
                gc7 gc7Var = (gc7) obj5;
                wqa wqaVar = (wqa) obj;
                String str = wqaVar.b;
                ma7 ma7Var = (ma7) obj3;
                int i7 = this.b;
                gw5 gw5Var = (gw5) obj2;
                fa7 fa7Var = gc7Var.b;
                l97 L = fa7Var.L((IBinder) obj4);
                if (L != null && fa7Var.a0(L)) {
                    try {
                        lr2 c = lr2.c(wqaVar);
                        Object obj7 = c.g;
                        int i8 = c.b;
                        if (c.a()) {
                            wqa wqaVar2 = c.a;
                            if (wqaVar2 != null) {
                                v2h.q(wqaVar2.a == 40010);
                                gc7Var.d(gw5Var, i7, null, 40010, new vb7(new yb7(c), r9));
                                break;
                            } else {
                                ma7Var.t();
                                kw8 kw8Var = ma7Var.t;
                                if (i8 == 1) {
                                    if (obj7 != null) {
                                        z = ((Boolean) obj7).booleanValue();
                                    } else if (!kw8Var.s()) {
                                        z = true;
                                    }
                                }
                                if (z) {
                                    gc7Var.Q(L, i7);
                                } else if (i8 == 31) {
                                    obj7.getClass();
                                    gc7Var.S(L, i7, 31, new vb7(new rt6(new as6((x57) obj7, b2), new sb7((byte) 15), (byte) 8), r9));
                                } else {
                                    gc7Var.S(L, i7, i8, gc7.X(new yb7(c)));
                                }
                                fa7Var.E(L);
                                break;
                            }
                        } else {
                            flf.g("MediaSessionStub", "Can't execute predefined custom command: ".concat(str));
                            gc7.W(ma7Var, L, i7, new vra(-6));
                            break;
                        }
                    } catch (RuntimeException e2) {
                        flf.h("MediaSessionStub", "Failed to convert predefined custom command: ".concat(str), e2);
                        gc7.W(ma7Var, L, i7, new vra(-3));
                        return;
                    }
                }
                break;
            case 8:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj5;
                String[] strArr2 = (String[]) obj4;
                Context context2 = (Context) obj;
                y58 y58Var = (y58) obj3;
                e eVar = (e) obj2;
                if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr2[0])) {
                    y58Var.run();
                    break;
                } else {
                    a68.c(context2, this.b, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new de5((Object) strArr2, (Object) y58Var, (byte) 17), true, new wd((byte) 10), eVar.getResourceProvider());
                    break;
                }
                break;
            case 9:
                TLObject tLObject4 = (TLObject) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                TLRPC.PhotoSize photoSize2 = (TLRPC.PhotoSize) obj;
                qv1 qv1Var = (qv1) obj3;
                ww5 ww5Var = (ww5) obj2;
                if (tLObject4 instanceof doc) {
                    doc docVar = (doc) tLObject4;
                    wp7.w1(i).q4(docVar.users, false);
                    TLRPC.User b22 = wp7.w1(i).b2(Long.valueOf(aee.h(i).n));
                    TLRPC.Photo photo = docVar.photo;
                    if ((photo instanceof TLRPC.TL_photo) && b22 != null) {
                        TLRPC.PhotoSize y = gk4.y(photo.sizes, 100, false, null, false);
                        TLRPC.PhotoSize y2 = gk4.y(docVar.photo.sizes, 1000, false, null, false);
                        if (y != null && photoSize != null && photoSize.location != null) {
                            gk4.I(i);
                            File M = gk4.M(y, null, true, true);
                            gk4.I(i);
                            gk4.M(photoSize.location, null, true, true).renameTo(M);
                            StringBuilder sb = new StringBuilder();
                            sb.append(photoSize.location.volume_id);
                            sb.append("_");
                            String j = uwb.j(sb, photoSize.location.local_id, "@50_50");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(y.location.volume_id);
                            sb2.append("_");
                            lz5.z().P(j, uwb.j(sb2, y.location.local_id, "@50_50"), mz5.l(i, 1, b22));
                        }
                        if (y2 != null && photoSize2 != null && photoSize2.location != null) {
                            gk4.I(i);
                            File M2 = gk4.M(y2, null, true, true);
                            gk4.I(i);
                            gk4.M(photoSize2.location, null, true, true).renameTo(M2);
                        }
                        lp8.a(docVar.photo, b22, false);
                        aee.h(i).v(b22);
                        aee.h(i).u(true);
                        qv1Var.run();
                        w51.b0(ww5Var.getLastFragment()).V(Collections.singletonList(b22), an.X2(oo6.M0(2131754172, null)), an.S2(oo6.M0(2131754173, null), -1, 0, new jr7(i, (Object) ww5Var, (byte) 8), null), null).j();
                        break;
                    }
                }
                break;
            case 10:
                sy8 sy8Var = (sy8) obj5;
                TLObject tLObject5 = (TLObject) obj;
                ArrayList arrayList3 = (ArrayList) obj3;
                TLRPC.PollAnswerVoters pollAnswerVoters = (TLRPC.PollAnswerVoters) obj2;
                ny8 ny8Var = sy8Var.l1;
                ArrayList arrayList4 = sy8Var.v1;
                ly8 ly8Var = sy8Var.k1;
                ArrayList arrayList5 = sy8Var.y1;
                arrayList5.remove(((Integer[]) obj4)[i]);
                if (tLObject5 != null) {
                    TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject5;
                    wp7.w1(sy8Var.a).q4(tL_messages_votesList.users, false);
                    if (!tL_messages_votesList.votes.isEmpty()) {
                        arrayList3.add(new ry8(tL_messages_votesList, pollAnswerVoters.option));
                    }
                    if (arrayList5.isEmpty()) {
                        int size3 = arrayList3.size();
                        int i9 = 0;
                        boolean z4 = false;
                        while (i9 < size3) {
                            ry8 ry8Var = (ry8) arrayList3.get(i9);
                            int size4 = arrayList4.size();
                            int i10 = 0;
                            while (true) {
                                if (i10 < size4) {
                                    ry8 ry8Var2 = (ry8) arrayList4.get(i10);
                                    if (Arrays.equals(ry8Var.d, ry8Var2.d)) {
                                        ry8Var2.c = ry8Var.c;
                                        if (ry8Var2.a == ry8Var.a) {
                                            z4 = z4;
                                            break;
                                        }
                                        z4 = true;
                                        ry8Var2.a = ry8Var.a;
                                        ry8Var2.b = ry8Var.b;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                            i9++;
                            z4 = z4;
                        }
                        sy8Var.E1 = false;
                        if (ly8Var != null) {
                            if (sy8Var.C0 != 0 || sy8Var.J != null || z4) {
                                if (z4) {
                                    sy8Var.B0();
                                }
                                ny8Var.X(false);
                                break;
                            } else {
                                int childCount = ly8Var.getChildCount();
                                ArrayList arrayList6 = new ArrayList();
                                for (int i11 = 0; i11 < childCount; i11++) {
                                    View childAt = ly8Var.getChildAt(i11);
                                    if (childAt instanceof PollVotesAlert$UserCell) {
                                        View I = ly8Var.I(childAt);
                                        qo9 W = I == null ? null : ly8Var.W(I);
                                        if (W != null) {
                                            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) childAt;
                                            pollVotesAlert$UserCell.H = arrayList6;
                                            pollVotesAlert$UserCell.setEnabled(true);
                                            ny8Var.y(W);
                                            pollVotesAlert$UserCell.H = null;
                                        }
                                    }
                                }
                                if (!arrayList6.isEmpty()) {
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(arrayList6);
                                    animatorSet.setDuration(180L);
                                    animatorSet.start();
                                }
                                sy8Var.E1 = false;
                                break;
                            }
                        }
                    }
                } else {
                    sy8Var.dismiss();
                    break;
                }
                break;
            case 11:
                e eVar2 = (e) obj4;
                List<Purchase> list = (List) obj;
                wpf wpfVar = (wpf) obj3;
                t19 t19Var = (t19) obj2;
                if (((yk0) obj5).a == 0) {
                    qi0 qi0Var = new qi0(eVar2, (byte) 6);
                    int i12 = this.b;
                    if (list != null && !list.isEmpty() && !aee.h(i12).p()) {
                        for (Purchase purchase : list) {
                            if (purchase.c().contains("telegram_premium")) {
                                hbd hbdVar = new hbd();
                                e1c e1cVar = new e1c();
                                hbdVar.receipt = e1cVar;
                                e1cVar.data = purchase.a;
                                TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                                tL_inputStorePaymentPremiumSubscription.restore = true;
                                if (wpfVar != null) {
                                    tL_inputStorePaymentPremiumSubscription.upgrade = true;
                                }
                                hbdVar.purpose = tL_inputStorePaymentPremiumSubscription;
                                ConnectionsManager.getInstance(i12).sendRequest(hbdVar, new fj(i12, qi0Var, eVar2, hbdVar), 66);
                                break;
                            }
                        }
                    }
                    vk0.h().c("telegram_premium", new ey(qi0Var, b2));
                    jbd jbdVar = new jbd();
                    TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription2 = new TLRPC.TL_inputStorePaymentPremiumSubscription();
                    if (wpfVar != null) {
                        tL_inputStorePaymentPremiumSubscription2.upgrade = true;
                    }
                    jbdVar.purpose = tL_inputStorePaymentPremiumSubscription2;
                    ConnectionsManager.getInstance(i12).sendRequest(jbdVar, new ov(eVar2, tL_inputStorePaymentPremiumSubscription2, t19Var, wpfVar, i12, jbdVar));
                    break;
                }
                break;
            case 12:
                TLObject tLObject6 = (TLObject) obj4;
                d01[] d01VarArr = (d01[]) obj;
                bqd bqdVar2 = (bqd) obj2;
                g2d g2dVar = (g2d) obj3;
                ((y71) obj5).setLoading(false);
                if (tLObject6 instanceof TLRPC.ChatInvite) {
                    TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject6;
                    a8c a8cVar = chatInvite.subscription_pricing;
                    if (a8cVar == null) {
                        new w51(d01VarArr[0].H, bqdVar2).t(oo6.M0(2131743328, null), null).k(false);
                        break;
                    } else {
                        final long j2 = a8cVar.amount;
                        tfb.v(i, false).i0(g2dVar.hash, chatInvite, new xfe() { // from class: vfb
                            @Override // xfe
                            public final void a(Object obj8, Object obj9) {
                                Long l = (Long) obj9;
                                if (!"paid".equals((String) obj8) || l.longValue() == 0) {
                                    return;
                                }
                                an.h3(new a12((Object) l, i, j2, (byte) 7));
                            }
                        });
                        break;
                    }
                } else {
                    new w51(d01VarArr[0].H, bqdVar2).t(oo6.M0(2131748552, null), null).k(false);
                    break;
                }
            case 13:
                ((nqb) obj5).c((TLObject) obj4, this.e, (ArrayList) obj3, (boolean[]) obj2, this.b);
                break;
            default:
                le5 le5Var = (le5) obj5;
                vz4 vz4Var = (vz4) obj4;
                String str2 = (String) obj;
                Runnable[] runnableArr = (Runnable[]) obj3;
                wm0 wm0Var = (wm0) obj2;
                if (!le5Var.i || vz4Var.L) {
                    r9 = gfe.f(i, str2) == null ? (byte) 0 : (byte) 1;
                    if (r9 == 0 && !vz4Var.L && !le5Var.g && le5Var.m == null) {
                        le5Var.f();
                        break;
                    } else {
                        le5Var.d.remove(runnableArr[0]);
                        if (r9 != 0 && !vz4Var.L) {
                            wm0Var.run();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ og(nqb nqbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 13;
        this.c = nqbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public /* synthetic */ og(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public /* synthetic */ og(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ og(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public /* synthetic */ og(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public /* synthetic */ og(TLObject tLObject, int i, df dfVar, Context context, bqd bqdVar, io5 io5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = dfVar;
        this.e = context;
        this.h = bqdVar;
        this.f = io5Var;
    }
}
