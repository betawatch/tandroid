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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr1 implements ve, en9, e75 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ m28 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kr1(Object obj, KeyEvent.Callback callback, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = (m28) obj;
        this.d = callback;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
    }

    @Override // e75
    public final void a(TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        hdb hdbVar = (hdb) this.c;
        f75 f75Var = (f75) this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
        il ilVar = (il) this.f;
        if (f75Var.F1) {
            return;
        }
        hdbVar.e2.setLoading(true);
        f75Var.A0(true);
        tfb u = tfb.u(hdbVar.a, ilVar);
        long j = this.b;
        u.E(tL_starGiftUnique, j, tL_textWithEntities, z, new w9b(hdbVar, f75Var, ilVar, tL_starGiftUnique, j, tL_textWithEntities, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x036d  */
    @Override // en9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(final float f, final float f2, int i, View view) {
        boolean z;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j;
        final t0b t0bVar = (t0b) this.c;
        zxa zxaVar = (zxa) this.d;
        final Context context = (Context) this.e;
        bqd bqdVar = (bqd) this.f;
        gza gzaVar = t0bVar.J;
        e0b e0bVar = t0bVar.K;
        f0b f0bVar = t0bVar.L;
        hza hzaVar = t0bVar.Q;
        e eVar = t0bVar.k1;
        int i2 = zxaVar.y;
        if (i2 == 7) {
            if (view instanceof xde) {
                int intValue = !hzaVar.e.isEmpty() ? ((Integer) hzaVar.e.get(i)).intValue() : i;
                TLRPC.ChatParticipant chatParticipant = hzaVar.d.participants.participants.get(intValue);
                if (intValue < 0 || intValue >= hzaVar.d.participants.participants.size()) {
                    return;
                }
                t0bVar.U0(chatParticipant, false, view);
                return;
            }
            un9 adapter = zxaVar.h.getAdapter();
            nza nzaVar = t0bVar.a0;
            if (adapter == nzaVar) {
                TLObject E = nzaVar.E(i);
                if (E instanceof TLRPC.ChannelParticipant) {
                    j = hh7.F1(((TLRPC.ChannelParticipant) E).peer);
                } else if (!(E instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    j = ((TLRPC.ChatParticipant) E).user_id;
                }
                if (j == 0 || j == eVar.getUserConfig().e()) {
                    return;
                }
                eVar.presentFragment(new ProfileActivity(cz6.j(j, "user_id"), null));
                return;
            }
            return;
        }
        if (i2 == 6) {
            if (view instanceof mw6) {
                Bundle bundle = new Bundle();
                bundle.putLongArray("result", new long[]{t0bVar.I.F()});
                yo5 yo5Var = new yo5(bundle);
                yo5Var.a0 = new eya(t0bVar);
                eVar.presentFragment(yo5Var);
                return;
            }
            if (view instanceof qb9) {
                TLRPC.Chat chat = ((qb9) view).getChat();
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", chat.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    if (!chat.forum) {
                        eVar.presentFragment(new qx1(bundle2));
                        return;
                    } else {
                        HashSet hashSet = h2e.v1;
                        eVar.presentFragment(h2e.N0(eVar.getMessagesController(), eVar.getMessagesStorage(), bundle2));
                        return;
                    }
                }
                return;
            }
        }
        if (i2 == 1 && (view instanceof rwa)) {
            t0bVar.S0(i, view, ((rwa) view).getMessage(), zxaVar.y);
            return;
        }
        if (i2 == 3 && (view instanceof uwa)) {
            t0bVar.S0(i, view, ((uwa) view).getMessage(), zxaVar.y);
            return;
        }
        if ((i2 == 2 || i2 == 4) && (view instanceof nwa)) {
            t0bVar.S0(i, view, ((nwa) view).getMessage(), zxaVar.y);
            return;
        }
        if (i2 == 5 && (view instanceof k13)) {
            t0bVar.S0(i, view, (hh7) ((k13) view).getParentObject(), zxaVar.y);
            return;
        }
        if (i2 == 0 && (view instanceof w0b)) {
            final w0b w0bVar = (w0b) view;
            hh7 messageObject = w0bVar.getMessageObject();
            if (messageObject != null && messageObject.A4()) {
                if (eVar != null) {
                    final int currentAccount = eVar.getCurrentAccount();
                    final wp7 w1 = wp7.w1(currentAccount);
                    final df dfVar = new df(3, null, context);
                    dfVar.r(200L);
                    w1.T0(new ege() { // from class: nxa
                        @Override // ege
                        public final void a(Object obj) {
                            t0b t0bVar2 = t0b.this;
                            df dfVar2 = dfVar;
                            final wp7 wp7Var = w1;
                            final Context context2 = context;
                            final w0b w0bVar2 = w0bVar;
                            final float f3 = f;
                            final float f4 = f2;
                            final int i3 = currentAccount;
                            final sfc sfcVar = (sfc) obj;
                            dfVar2.b(200L);
                            final boolean z2 = wp7Var.r4.l.f && !TextUtils.isEmpty(wp7Var.r4.f3.f);
                            boolean z3 = (sfcVar == null || !sfcVar.sensitive_can_change) && z2;
                            final boolean[] zArr = new boolean[1];
                            FrameLayout frameLayout = new FrameLayout(context2);
                            if (z2) {
                                zArr[0] = true;
                            } else if (sfcVar != null && sfcVar.sensitive_can_change) {
                                e eVar2 = t0bVar2.k1;
                                zk2 zk2Var = new zk2(1, eVar2 == null ? null : eVar2.getResourceProvider(), context2);
                                zk2Var.setBackground(fqd.L0(false));
                                zk2Var.e(oo6.M0(2131748121, null), "", zArr[0], false, false);
                                zk2Var.setPadding(oo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, oo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
                                frameLayout.addView(zk2Var, hyg.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                zk2Var.setOnClickListener(new yf(zArr, (byte) 14));
                            }
                            e eVar3 = t0bVar2.k1;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar3 == null ? null : eVar3.getResourceProvider(), context2);
                            alertDialog$Builder.a.V = oo6.M0(2131748112, null);
                            alertDialog$Builder.a.X = oo6.M0(z3 ? 2131748114 : 2131748115, null);
                            alertDialog$Builder.n(frameLayout);
                            alertDialog$Builder.a.K = (byte) 9;
                            alertDialog$Builder.g(oo6.M0(z3 ? 2131748113 : 2131752532, null), null);
                            if (!z3) {
                                alertDialog$Builder.j(oo6.M0(2131748120, null), new ve() { // from class: sxa
                                    @Override // ve
                                    public final void o(df dfVar3, int i4) {
                                        sfc sfcVar2;
                                        r66 r66Var = new r66(w0b.this, f3, f4, (byte) 1);
                                        if (!zArr[0]) {
                                            r66Var.a(Boolean.FALSE);
                                            return;
                                        }
                                        if (!z2 && ((sfcVar2 = sfcVar) == null || !sfcVar2.sensitive_can_change)) {
                                            r66Var.a(Boolean.TRUE);
                                            return;
                                        }
                                        e T = LaunchActivity.T();
                                        ThemeActivity.Q0(i3, T == null ? null : T.getResourceProvider(), new qt9(wp7Var, r66Var, (byte) 12), context2);
                                    }
                                });
                            }
                            e eVar4 = t0bVar2.k1;
                            if (eVar4 == null || eVar4.getContext() == null) {
                                alertDialog$Builder.o();
                            } else {
                                t0bVar2.k1.showDialog(alertDialog$Builder.a);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            hh7 hh7Var = w0bVar.n;
            if (hh7Var != null && hh7Var.C2() && w0bVar.m0 == 0.0f && !w0bVar.n.P0) {
                w0bVar.n(f, f2);
                return;
            } else {
                if (messageObject != null) {
                    t0bVar.S0(i, view, messageObject, zxaVar.y);
                    return;
                }
                return;
            }
        }
        if (t0b.m0(i2) && (view instanceof w0b)) {
            hh7 messageObject2 = ((w0b) view).getMessageObject();
            if (messageObject2 != null) {
                t0bVar.S0(i, view, messageObject2, zxaVar.y);
                return;
            }
            return;
        }
        int i3 = zxaVar.y;
        if (i3 == 10) {
            if (((view instanceof qb9) || f2 < an.M(60.0f)) && i >= 0 && i < gzaVar.d.size()) {
                Bundle bundle3 = new Bundle();
                TLObject tLObject = (TLObject) gzaVar.d.get(i);
                if (tLObject instanceof TLRPC.Chat) {
                    bundle3.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (!(tLObject instanceof TLRPC.User)) {
                    return;
                } else {
                    bundle3.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                eVar.presentFragment(new qx1(bundle3));
                return;
            }
            return;
        }
        if (i3 == 11) {
            if (zxaVar.h.getAdapter() != f0bVar) {
                if (t0bVar.r1) {
                    if (e0bVar.w.H == 0) {
                        e0bVar.E(view);
                        return;
                    }
                    return;
                }
                Bundle bundle4 = new Bundle();
                if (i < 0 || i >= e0bVar.f.size()) {
                    return;
                }
                iaa iaaVar = (iaa) e0bVar.f.get(i);
                bundle4.putLong("user_id", eVar.getUserConfig().e());
                bundle4.putInt("chatMode", 3);
                qx1 qx1Var = new qx1(bundle4);
                qx1Var.w4 = iaaVar.a;
                eVar.presentFragment(qx1Var);
                return;
            }
            if (i >= 0) {
                ArrayList arrayList = f0bVar.e;
                ArrayList arrayList2 = f0bVar.f;
                int size = arrayList.size();
                ArrayList arrayList3 = f0bVar.e;
                if (i < size) {
                    iaa iaaVar2 = (iaa) arrayList3.get(i);
                    Bundle bundle5 = new Bundle();
                    bundle5.putLong("user_id", eVar.getUserConfig().e());
                    bundle5.putInt("chatMode", 3);
                    qx1 qx1Var2 = new qx1(bundle5);
                    qx1Var2.w4 = iaaVar2.a;
                    eVar.presentFragment(qx1Var2);
                    return;
                }
                int size2 = i - arrayList3.size();
                if (size2 < arrayList2.size()) {
                    hh7 hh7Var2 = (hh7) arrayList2.get(size2);
                    Bundle bundle6 = new Bundle();
                    bundle6.putLong("user_id", eVar.getUserConfig().e());
                    bundle6.putInt("message_id", hh7Var2.i1());
                    gya gyaVar = new gya(t0bVar, bundle6, size2);
                    gyaVar.k8 = hh7Var2.i1();
                    eVar.presentFragment(gyaVar);
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 15 && (view instanceof vf2)) {
            vf2 vf2Var = (vf2) view;
            hh7 messageObject3 = vf2Var.getMessageObject();
            zxaVar.h.I0();
            int currentAccount2 = eVar.getCurrentAccount();
            wp7 messagesController = eVar.getMessagesController();
            long j2 = this.b;
            TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j2));
            w66 I = w66.I(zxaVar, bqdVar, vf2Var);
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
            I.b(R.drawable.msg_message, oo6.M0(2131754873, null), new oxa((Object) t0bVar, j2, (Object) messageObject3, (byte) 0), false);
            if (messageObject3.D == 17) {
                TLRPC.MessageMedia r1 = hh7.r1(messageObject3.k);
                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                    z = ((TLRPC.TL_messageMediaPoll) r1).poll.closed;
                    if (!z) {
                        if (messageObject3.D()) {
                            I.b(R.drawable.msg_unvote, oo6.M0(2131743273, null), new pxa(t0bVar, bqdVar, currentAccount2, messageObject3), false);
                        }
                        if (!hh7.x3(messageObject3.k) && ((messageObject3.Z3() && (!xg2.T(O0) || O0.megagroup)) || (xg2.T(O0) && !O0.megagroup && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_messages))))) {
                            I.b(R.drawable.msg_pollstop, oo6.M0(messageObject3.n4() ? 2131744279 : 2131744284, null), new pxa(t0bVar, bqdVar, messageObject3, currentAccount2), false);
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
        m28 m28Var = this.c;
        switch (b) {
            case 0:
                ((qx1) m28Var).Q9((TLRPC.TL_game) obj3, (hh7) obj2, (String) obj, this.b);
                break;
            case 3:
                ((hdb) m28Var).i1(this.b, ((inc[]) obj3)[0], ((long[]) obj2)[0], dfVar.h(i, true, true), (a85) obj);
                break;
            default:
                z3e z3eVar = (z3e) m28Var;
                ArrayList arrayList = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj2;
                wd wdVar = (wd) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    long j = this.b;
                    if (i2 >= size) {
                        z3eVar.o0.addAll(hashSet);
                        z3eVar.n();
                        w51.b0(z3eVar.s).U(oo6.J0(hashSet.size(), "TopicsDeleted"), false, new oh9((Object) z3eVar, (Object) hashSet, (Object) arrayList, j, (byte) 18), new vvd(z3eVar, arrayList, wdVar)).j();
                        dfVar.dismiss();
                        break;
                    } else {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        if (j == ((Integer) obj4).intValue()) {
                            z3eVar.k(0L, false);
                        }
                    }
                }
        }
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ kr1(hdb hdbVar, long j, inc[] incVarArr, long[] jArr, a85 a85Var) {
        this.a = (byte) 3;
        this.c = hdbVar;
        this.b = j;
        this.d = incVarArr;
        this.e = jArr;
        this.f = a85Var;
    }

    public /* synthetic */ kr1(z3e z3eVar, ArrayList arrayList, long j, HashSet hashSet, wd wdVar) {
        this.a = (byte) 4;
        this.c = z3eVar;
        this.d = arrayList;
        this.b = j;
        this.e = hashSet;
        this.f = wdVar;
    }

    public /* synthetic */ kr1(qx1 qx1Var, TLRPC.TL_game tL_game, hh7 hh7Var, String str, long j) {
        this.a = (byte) 0;
        this.c = qx1Var;
        this.d = tL_game;
        this.e = hh7Var;
        this.f = str;
        this.b = j;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
