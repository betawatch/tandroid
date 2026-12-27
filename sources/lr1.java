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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr1 implements ve, do9, f75 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ a38 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lr1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (a38) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // f75
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        geb gebVar = (geb) this.c;
        g75 g75Var = (g75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        il ilVar = (il) this.f;
        if (g75Var.F1) {
            return;
        }
        gebVar.e2.setLoading(true);
        g75Var.A0(true);
        sgb u = sgb.u(gebVar.a, ilVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new vab(gebVar, g75Var, ilVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036d  */
    @Override // do9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final s1b s1bVar = (s1b) this.c;
        yya yyaVar = (yya) this.d;
        final Context context = (Context) this.e;
        krd krdVar = (krd) this.f;
        f0b f0bVar = s1bVar.J;
        d1b d1bVar = s1bVar.K;
        e1b e1bVar = s1bVar.L;
        g0b g0bVar = s1bVar.Q;
        e eVar = s1bVar.k1;
        int i2 = yyaVar.y;
        if (i2 == 7) {
            if (view instanceof jfe) {
                int intValue = !g0bVar.e.isEmpty() ? ((Integer) g0bVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = g0bVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= g0bVar.d.participants.participants.size()) {
                    return;
                }
                s1bVar.U0(chatParticipant, false, view);
                return;
            }
            to9 adapter = yyaVar.h.getAdapter();
            m0b m0bVar = s1bVar.a0;
            if (adapter == m0bVar) {
                TLObject E = m0bVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = vh7.F1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(qz6.j(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof ow6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{s1bVar.I.F()});
                ap5 ap5Var = new ap5(bundle);
                ap5Var.a0 = new dza(s1bVar);
                eVar.presentFragment(ap5Var);
                return;
            }
            if (view instanceof pc9) {
                TLRPC.Chat chat = ((pc9) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new rx1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = u3e.v1;
                        eVar.presentFragment(u3e.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof rxa)) {
            s1bVar.S0(i, view, ((rxa) view).getMessage(), yyaVar.y);
            return;
        }
        if (i2 == 3 && (view instanceof uxa)) {
            s1bVar.S0(i, view, ((uxa) view).getMessage(), yyaVar.y);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof nxa)) {
            s1bVar.S0(i, view, ((nxa) view).getMessage(), yyaVar.y);
            return;
        }
        if (i2 == 5 && (view instanceof l13)) {
            s1bVar.S0(i, view, (vh7) ((l13) view).getParentObject(), yyaVar.y);
            return;
        }
        if (i2 == 0 && (view instanceof v1b)) {
            final v1b v1bVar = (v1b) view;
            vh7 messageObject = v1bVar.getMessageObject();
            if (messageObject != null && messageObject.A4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final kq7 w1 = kq7.w1(currentAccount);
                    final df dfVar = new df(3, null, context);
                    dfVar.r(200L);
                    w1.T0(new qhe() { // from class: mya
                        @Override // qhe
                        public final void a(Object obj) {
                            s1b s1bVar2 = s1b.this;
                            df dfVar2 = dfVar;
                            final kq7 kq7Var = w1;
                            final Context context2 = context;
                            final v1b v1bVar2 = v1bVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final ahc ahcVar = (ahc) obj;
                            dfVar2.b(200L);
                            final boolean z2 = kq7Var.r4.l.f && !TextUtils.isEmpty(kq7Var.r4.g3.f);
                            boolean z3 = (ahcVar == null || !ahcVar.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (ahcVar != null && ahcVar.sensitive_can_change) {
                                e eVar2 = s1bVar2.k1;
                                al2 al2Var = new al2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                al2Var.setBackground(ord.L0(false));
                                al2Var.e(qo6.M0(2131748121, null), "", zArr[0], false, false);
                                al2Var.setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                                frameLayout.addView(al2Var, tzg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                al2Var.setOnClickListener(new yf(zArr, (byte) 14));
                            }
                            e eVar3 = s1bVar2.k1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.V = qo6.M0(2131748112, null);
                            alertDialog$Builder.a.X = qo6.M0(z3 ? 2131748114 : 2131748115, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.K = (byte) 9;
                            alertDialog$Builder.g(qo6.M0(z3 ? 2131748113 : 2131752532, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(qo6.M0(2131748120, null), new ve() { // from class: rya
                                    @Override // ve
                                    public final void o(df dfVar3, int i4) {
                                        ahc ahcVar2;
                                        t66 t66Var = new t66(v1b.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            t66Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((ahcVar2 = ahcVar) == null || !ahcVar2.sensitive_can_change)) {
                                            t66Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e T = LaunchActivity.T();
                                        ThemeActivity.Q0(i3, T == null ? null : T.getResourceProvider(), new pu9(kq7Var, t66Var, (byte) 12), context2);
                                    }
                                });
                            }
                            e eVar4 = s1bVar2.k1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                s1bVar2.k1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            vh7 vh7Var = v1bVar.n;
            if (vh7Var != null && vh7Var.C2() && v1bVar.m0 == 0.0f && !v1bVar.n.P0) {
                v1bVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    s1bVar.S0(i, view, messageObject, yyaVar.y);
                    return;
                }
                return;
            }
        }
        if (s1b.m0(i2) && (view instanceof v1b)) {
            vh7 messageObject2 = ((v1b) view).getMessageObject();
            if (messageObject2 != null) {
                s1bVar.S0(i, view, messageObject2, yyaVar.y);
                return;
            }
            return;
        }
        int i3 = yyaVar.y;
        if (i3 == 10) {
            if (((view instanceof pc9) || f2 < an.M(60.0f)) && i >= 0 && i < f0bVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) f0bVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new rx1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (yyaVar.h.getAdapter() != e1bVar) {
                if (s1bVar.r1) {
                    if (d1bVar.w.H == 0) {
                        d1bVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= d1bVar.f.size()) {
                    return;
                }
                hba hbaVar = (hba) d1bVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                rx1 rx1Var = new rx1(bundle4);
                rx1Var.w4 = hbaVar.a;
                eVar.presentFragment(rx1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = e1bVar.e;
                ArrayList arrayList2 = e1bVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = e1bVar.e;
                if (i < size) {
                    hba hbaVar2 = (hba) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    rx1 rx1Var2 = new rx1(bundle5);
                    rx1Var2.w4 = hbaVar2.a;
                    eVar.presentFragment(rx1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    vh7 vh7Var2 = (vh7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", vh7Var2.i1());
                    fza fzaVar = new fza(s1bVar, bundle6, size2);
                    fzaVar.k8 = vh7Var2.i1();
                    eVar.presentFragment(fzaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof wf2)) {
            wf2 wf2Var = (wf2) view;
            vh7 messageObject3 = wf2Var.getMessageObject();
            yyaVar.h.I0();
            int currentAccount2 = eVar.getCurrentAccount();
            kq7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j2));
            y66 I = y66.I(yyaVar, krdVar, wf2Var);
            if (eVar.getItemOptionsGlassColors() != null) {
                wn0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
                I.x = itemOptionsGlassColors;
                I.v = itemOptionsGlassColors != null;
                if (itemOptionsGlassColors != null) {
                    I.s = (short) 26;
                }
            }
            I.u0 = true;
            I.Y(messageObject3.a4() ? 5 : 3);
            I.b(R.drawable.msg_message, qo6.M0(2131754873, null), new nya((Object) s1bVar, j2, (Object) messageObject3, (byte) 0), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia r1 = vh7.r1(messageObject3.k);
                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) r1).poll.closed;
                    if (!z) {
                        if (messageObject3.D()) {
                            I.b(R.drawable.msg_unvote, qo6.M0(2131743273, null), new oya(s1bVar, krdVar, currentAccount2, messageObject3), false);
                        }
                        if (!vh7.x3(messageObject3.k) && ((messageObject3.Z3() && (!yg2.T(O0) || O0.megagroup)) || (yg2.T(O0) && !O0.megagroup && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, qo6.M0(messageObject3.n4() ? 2131744279 : 2131744284, null), new oya(s1bVar, krdVar, messageObject3, currentAccount2), false);
                        }
                    }
                    I.c0();
                }
            }
            z = false;
            if (!z) {
            }
            I.c0();
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                ((rx1) a38Var).Q9((TLRPC.TL_game) obj3, (vh7) obj2, (String) obj, this.b);
                break;
            case 3:
                ((geb) a38Var).i1(this.b, ((qoc[]) obj3)[0], ((long[]) obj2)[0], dfVar.h(i, true, true), (b85) obj);
                break;
            default:
                m5e m5eVar = (m5e) a38Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                wd wdVar = (wd) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        m5eVar.o0.addAll(hashSet);
                        m5eVar.n();
                        x51.b0(m5eVar.s).U(qo6.J0(hashSet.size(), "TopicsDeleted"), false, new ni9((Object) m5eVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new rud(m5eVar, arrayList, wdVar)).j();
                        dfVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            m5eVar.k(0L, false);
                        }
                    }
                }
        }
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ lr1(geb gebVar, long j, qoc[] qocVarArr, long[] jArr, b85 b85Var) {
        this.a = (byte) 3;
        this.c = gebVar;
        this.b = j;
        this.d = qocVarArr;
        this.e = jArr;
        this.f = b85Var;
    }

    public /* synthetic */ lr1(m5e m5eVar, ArrayList arrayList, long j, HashSet hashSet, wd wdVar) {
        this.a = (byte) 4;
        this.c = m5eVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = wdVar;
    }

    public /* synthetic */ lr1(rx1 rx1Var, TLRPC.TL_game tL_game, vh7 vh7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = rx1Var;
        this.d = tL_game;
        this.e = vh7Var;
        this.f = str;
        this.b = j;
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}
