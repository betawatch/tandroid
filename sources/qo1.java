// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo1 implements fd, ga9, yx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ hq7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qo1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (hq7) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // yx4
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        sya syaVar = (sya) this.c;
        zx4 zx4Var = (zx4) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        pj pjVar = (pj) this.f;
        syaVar.getClass();
        if (zx4Var.F1) {
            return;
        }
        syaVar.f2.setLoading(true);
        zx4Var.G0(true);
        e1b u = e1b.u(syaVar.a, pjVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new jva(syaVar, zx4Var, pjVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0355  */
    @Override // ga9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final yma ymaVar = (yma) this.c;
        aka akaVar = (aka) this.d;
        final Context context = (Context) this.e;
        trb trbVar = (trb) this.f;
        kla klaVar = ymaVar.T;
        jma jmaVar = ymaVar.U;
        kma kmaVar = ymaVar.V;
        lla llaVar = ymaVar.d0;
        e eVar = ymaVar.y1;
        int i2 = akaVar.F;
        if (i2 == 7) {
            if (view instanceof tec) {
                int intValue = !llaVar.e.isEmpty() ? ((Integer) llaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = llaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= llaVar.d.participants.participants.size()) {
                    return;
                }
                ymaVar.O0(chatParticipant, false, view);
                return;
            }
            xa9 adapter = akaVar.h.getAdapter();
            rla rlaVar = ymaVar.m0;
            if (adapter == rlaVar) {
                TLObject E = rlaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = a77.B1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(uv6.k(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof rl6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{ymaVar.S.F()});
                ze5 ze5Var = new ze5(bundle);
                ze5Var.Z = new ika(ymaVar);
                eVar.presentFragment(ze5Var);
                return;
            }
            if (view instanceof qy8) {
                TLRPC.Chat chat = ((qy8) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new cv1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = r3c.s1;
                        eVar.presentFragment(r3c.E0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof sia)) {
            ymaVar.M0(i, view, ((sia) view).getMessage(), akaVar.F);
            return;
        }
        if (i2 == 3 && (view instanceof via)) {
            ymaVar.M0(i, view, ((via) view).getMessage(), akaVar.F);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof oia)) {
            ymaVar.M0(i, view, ((oia) view).getMessage(), akaVar.F);
            return;
        }
        if (i2 == 5 && (view instanceof gx2)) {
            ymaVar.M0(i, view, (a77) ((gx2) view).getParentObject(), akaVar.F);
            return;
        }
        if (i2 == 0 && (view instanceof cna)) {
            final cna cnaVar = (cna) view;
            a77 messageObject = cnaVar.getMessageObject();
            if (messageObject != null && messageObject.o4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final ef7 s1 = ef7.s1(currentAccount);
                    final id idVar = new id(3, null, context);
                    idVar.q(200L);
                    s1.R0(new ngc() { // from class: mja
                        @Override // ngc
                        public final void a(Object obj) {
                            yma ymaVar2 = yma.this;
                            id idVar2 = idVar;
                            final ef7 ef7Var = s1;
                            final Context context2 = context;
                            final cna cnaVar2 = cnaVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                            idVar2.b(200L);
                            final boolean z2 = ef7Var.l4.l.f && !TextUtils.isEmpty(ef7Var.l4.Y2.f);
                            boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                                e eVar2 = ymaVar2.y1;
                                ch2 ch2Var = new ch2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                ch2Var.setBackground(xrb.L0(false));
                                ch2Var.e(xd6.M0(2131748228, null), "", zArr[0], false, false);
                                ch2Var.setPadding(xd6.a0 ? hl.M(16.0f) : hl.M(8.0f), 0, xd6.a0 ? hl.M(8.0f) : hl.M(16.0f), 0);
                                frameLayout.addView(ch2Var, rwe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                ch2Var.setOnClickListener(new de(zArr, (byte) 14));
                            }
                            e eVar3 = ymaVar2.y1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.S = xd6.M0(2131748219, null);
                            alertDialog$Builder.a.U = xd6.M0(z3 ? 2131748221 : 2131748222, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.H = (byte) 9;
                            alertDialog$Builder.g(xd6.M0(z3 ? 2131748220 : 2131752562, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(xd6.M0(2131748227, null), new fd() { // from class: pja
                                    @Override // fd
                                    public final void u(id idVar3, int i4) {
                                        TL_account.contentSettings contentsettings2;
                                        ew5 ew5Var = new ew5(cna.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            ew5Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((contentsettings2 = contentsettings) == null || !contentsettings2.sensitive_can_change)) {
                                            ew5Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e S = LaunchActivity.S();
                                        ThemeActivity.G0(i3, S == null ? null : S.getResourceProvider(), new wu9(ef7Var, ew5Var, (byte) 6), context2);
                                    }
                                });
                            }
                            e eVar4 = ymaVar2.y1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                ymaVar2.y1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            a77 a77Var = cnaVar.n;
            if (a77Var != null && a77Var.t2() && cnaVar.j0 == 0.0f && !cnaVar.n.P0) {
                cnaVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    ymaVar.M0(i, view, messageObject, akaVar.F);
                    return;
                }
                return;
            }
        }
        if (yma.j0(i2) && (view instanceof cna)) {
            a77 messageObject2 = ((cna) view).getMessageObject();
            if (messageObject2 != null) {
                ymaVar.M0(i, view, messageObject2, akaVar.F);
                return;
            }
            return;
        }
        int i3 = akaVar.F;
        if (i3 == 10) {
            if (((view instanceof qy8) || f2 < hl.M(60.0f)) && i >= 0 && i < klaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) klaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new cv1(bundle3));
                return;
            }
            return;
        }
        if (i3 != 11) {
            if (i3 == 15 && (view instanceof fc2)) {
                fc2 fc2Var = (fc2) view;
                a77 messageObject3 = fc2Var.getMessageObject();
                akaVar.h.F0();
                int currentAccount2 = eVar.getCurrentAccount();
                ef7 messagesController = eVar.getMessagesController();
                long j2 = this.b;
                TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
                jw5 I = jw5.I(akaVar, trbVar, fc2Var);
                I.n0 = true;
                I.Y(messageObject3.O3() ? 5 : 3);
                I.b(R.drawable.msg_message, xd6.M0(2131754873, null), new is6((Object) ymaVar, j2, (Object) messageObject3, (byte) 25), false);
                if (messageObject3.D == 17) {
                    TLRPC.MessageMedia n1 = a77.n1(messageObject3.k);
                    if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                        z = ((TLRPC.TL_messageMediaPoll) n1).poll.closed;
                        if (!z) {
                            if (messageObject3.C()) {
                                I.b(R.drawable.msg_unvote, xd6.M0(2131743471, null), new nja(ymaVar, trbVar, currentAccount2, messageObject3), false);
                            }
                            if (!a77.l3(messageObject3.k) && ((messageObject3.N3() && (!gd2.T(M0) || M0.megagroup)) || (gd2.T(M0) && !M0.megagroup && (M0.creator || ((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                                I.b(R.drawable.msg_pollstop, xd6.M0(messageObject3.b4() ? 2131744475 : 2131744480, null), new nja(ymaVar, trbVar, messageObject3, currentAccount2), false);
                            }
                        }
                        I.c0();
                        return;
                    }
                }
                z = false;
                if (!z) {
                }
                I.c0();
                return;
            }
            return;
        }
        if (akaVar.h.getAdapter() != kmaVar) {
            if (ymaVar.F1) {
                if (jmaVar.w.E == 0) {
                    jmaVar.E(view);
                    return;
                }
                return;
            }
            Bundle bundle4 = new Bundle();
            if (i < 0 || i >= jmaVar.f.size()) {
                return;
            }
            dx9 dx9Var = (dx9) jmaVar.f.get(i);
            bundle4.putLong("user_id", eVar.getUserConfig().e());
            bundle4.putInt("chatMode", 3);
            cv1 cv1Var = new cv1(bundle4);
            cv1Var.s4 = dx9Var.a;
            eVar.presentFragment(cv1Var);
            return;
        }
        if (i >= 0) {
            ArrayList arrayList = kmaVar.e;
            ArrayList arrayList2 = kmaVar.f;
            int size = arrayList.size();
            ArrayList arrayList3 = kmaVar.e;
            if (i < size) {
                dx9 dx9Var2 = (dx9) arrayList3.get(i);
                Bundle bundle5 = new Bundle();
                bundle5.putLong("user_id", eVar.getUserConfig().e());
                bundle5.putInt("chatMode", 3);
                cv1 cv1Var2 = new cv1(bundle5);
                cv1Var2.s4 = dx9Var2.a;
                eVar.presentFragment(cv1Var2);
                return;
            }
            int size2 = i - arrayList3.size();
            if (size2 < arrayList2.size()) {
                a77 a77Var2 = (a77) arrayList2.get(size2);
                Bundle bundle6 = new Bundle();
                bundle6.putLong("user_id", eVar.getUserConfig().e());
                bundle6.putInt("message_id", a77Var2.e1());
                jka jkaVar = new jka(ymaVar, bundle6, size2);
                jkaVar.e8 = a77Var2.e1();
                eVar.presentFragment(jkaVar);
            }
        }
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                ((cv1) hq7Var).E9((TLRPC.TL_game) obj3, (a77) obj2, (String) obj, this.b);
                break;
            case 1:
            default:
                j5c j5cVar = (j5c) hq7Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                kc kcVar = (kc) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        j5cVar.l0.addAll(hashSet);
                        j5cVar.n();
                        e31.b0(j5cVar.s).U(xd6.J0(hashSet.size(), "TopicsDeleted"), false, new n49((Object) j5cVar, (Object) hashSet, (Object) arrayList, j, (byte) 17), new pcb(j5cVar, arrayList, kcVar)).j();
                        idVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            j5cVar.k(0L, false);
                        }
                    }
                }
            case 2:
                ((sya) hq7Var).k1(this.b, ((TL_stars.starGiftDepositPayload[]) obj3)[0], ((long[]) obj2)[0], idVar.g(i, true, true), (ty4) obj);
                break;
        }
    }

    public /* synthetic */ qo1(sya syaVar, long j, TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr, long[] jArr, ty4 ty4Var) {
        this.a = (byte) 2;
        this.c = syaVar;
        this.b = j;
        this.d = stargiftdepositpayloadArr;
        this.e = jArr;
        this.f = ty4Var;
    }

    public /* synthetic */ qo1(j5c j5cVar, ArrayList arrayList, long j, HashSet hashSet, kc kcVar) {
        this.a = (byte) 4;
        this.c = j5cVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = kcVar;
    }

    public /* synthetic */ qo1(cv1 cv1Var, TLRPC.TL_game tL_game, a77 a77Var, String str, long j) {
        this.a = (byte) 0;
        this.c = cv1Var;
        this.d = tL_game;
        this.e = a77Var;
        this.f = str;
        this.b = j;
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }
}
