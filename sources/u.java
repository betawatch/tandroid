// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u implements hd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hd9
    public final void c(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        byte b;
        hc0 hc0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        pub pubVar;
        g03 g03Var;
        a aVar;
        TLRPC.Document document;
        em emVar;
        TLRPC.StickerSet stickerSet2;
        ii4 ii4Var;
        c41 b0;
        int i2;
        byte b2 = this.a;
        byte b3 = 2;
        int i3 = -1;
        Object obj = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r11 = null;
        r11 = null;
        d03 O = null;
        obj = null;
        int i4 = 0;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((b1) obj2).M2.G(i - 1);
                break;
            case 1:
                ((f0) obj2).X1.G(i - 1);
                break;
            case 2:
                ((cc) obj2).H0(i);
                break;
            case 3:
                ps psVar = (ps) obj2;
                if (i >= 0 && i < psVar.h.size()) {
                    byte b4 = ((ns) psVar.h.get(i)).d;
                    if (b4 == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = psVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((hsb) view).setChecked(z);
                        psVar.c = true;
                        break;
                    } else if (b4 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = psVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((hsb) view).setChecked(z2);
                        psVar.c = true;
                        break;
                    } else if (b4 == 7) {
                        if (!psVar.getUserConfig().p() && !psVar.getMessagesController().n4.W0.f && !psVar.d.archive_and_mute_new_noncontact_peers) {
                            m31 m31Var = new m31(psVar.getParentActivity(), psVar.getResourceProvider());
                            m31Var.b.setText(pl.P2(ag6.M0(2131743462, null), lvb.xj, 0, new c1(psVar, (byte) 18), null));
                            m31Var.b.setSingleLine(false);
                            m31Var.b.setPadding(0, pl.M(4.0f), 0, pl.M(4.0f));
                            m31Var.a.setImageResource(R.drawable.msg_settings_premium);
                            u31.g(psVar, m31Var, 3500).j();
                            int i5 = -psVar.e;
                            psVar.e = i5;
                            pl.C3(i5, view, null);
                            wx0.E.a();
                            break;
                        } else {
                            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = psVar.d;
                            boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                            globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                            ((hsb) view).setChecked(z3);
                            psVar.c = true;
                            break;
                        }
                    }
                }
                break;
            case 4:
                us usVar = (us) obj2;
                if (i >= usVar.y && i < usVar.E && usVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) usVar.h.get(i - usVar.y);
                    if (stickerSetCovered.set.id != 0) {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetID();
                        stickerSet = stickerSetCovered.set;
                        tL_inputStickerSetShortName.id = stickerSet.id;
                    } else {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        stickerSet = stickerSetCovered.set;
                        tL_inputStickerSetShortName.short_name = stickerSet.short_name;
                    }
                    TLRPC.InputStickerSet inputStickerSet = tL_inputStickerSetShortName;
                    inputStickerSet.access_hash = stickerSet.access_hash;
                    zbb zbbVar = new zbb(usVar.getParentActivity(), usVar, inputStickerSet, null, null, null);
                    zbbVar.S1 = new ss(usVar, view, stickerSetCovered);
                    usVar.showDialog(zbbVar);
                    break;
                }
                break;
            case 5:
                ((bw9) obj2).c0(i);
                break;
            case 6:
                ic0 ic0Var = (ic0) obj2;
                wr wrVar = ic0Var.i3;
                mc0 mc0Var = ic0Var.k3;
                if (view instanceof jc0) {
                    jc0 jc0Var = (jc0) view;
                    if (!jc0Var.d) {
                        hc0 hc0Var2 = jc0Var.a;
                        ic0Var.h3 = hc0Var2.a;
                        mc0Var.a.b(hc0Var2, false);
                        if (wrVar != null) {
                            wrVar.f();
                        }
                        mc0Var.s0();
                        break;
                    }
                }
                if (ic0Var.h3 != 1 && (hc0Var = ic0Var.j3) != null) {
                    ic0Var.h3 = 1;
                    mc0Var.a.b(hc0Var, true);
                    if (wrVar != null) {
                        wrVar.f();
                    }
                    mc0Var.s0();
                    break;
                } else if (mc0Var.T == null) {
                    if (!mc0Var.a.w) {
                        mc0Var.l0(true, true, true);
                    }
                    hc0 hc0Var3 = mc0Var.a.h;
                    boolean[] zArr = {false};
                    pl.W2(mc0Var.getParentActivity(), mc0Var.getClassGuid());
                    yb0 yb0Var = new yb0(mc0Var, mc0Var.getParentActivity());
                    mc0Var.T = yb0Var;
                    yb0Var.F();
                    mc0Var.T.J0 = false;
                    mc0Var.h = true;
                    mc0Var.e.setBackground(new BitmapDrawable(mc0Var.getParentActivity().getResources(), pl.j2(12.0f, 10, mc0Var.fragmentView)));
                    mc0Var.h = false;
                    mc0Var.e.setVisibility(0);
                    mc0Var.e.setAlpha(0.0f);
                    mc0Var.f = true;
                    mc0Var.fragmentView.invalidate();
                    mc0Var.e.animate().setListener(new zb0(mc0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    mc0Var.Z = new hc0();
                    ac0 ac0Var = new ac0(mc0Var.getParentActivity(), false, new xb0(mc0Var, b3));
                    hc0 hc0Var4 = mc0Var.a.h;
                    if (hc0Var4 != null) {
                        hc0 hc0Var5 = mc0Var.Z;
                        int i6 = hc0Var4.f;
                        hc0Var5.f = i6;
                        b = 3;
                        ac0Var.e(i6, 3);
                        hc0 hc0Var6 = mc0Var.Z;
                        int i7 = mc0Var.a.h.e;
                        hc0Var6.e = i7;
                        ac0Var.e(i7, 2);
                        hc0 hc0Var7 = mc0Var.Z;
                        int i8 = mc0Var.a.h.d;
                        hc0Var7.d = i8;
                        ac0Var.e(i8, 1);
                        hc0 hc0Var8 = mc0Var.Z;
                        int i9 = mc0Var.a.h.c;
                        hc0Var8.c = i9;
                        ac0Var.e(i9, 0);
                    } else {
                        b = 3;
                    }
                    hc0 hc0Var9 = mc0Var.Z;
                    if (hc0Var9.f != 0) {
                        b3 = 4;
                    } else if (hc0Var9.e != 0) {
                        b3 = b;
                    } else if (hc0Var9.d == 0) {
                        b3 = 1;
                    }
                    ac0Var.f(-1, 4, b3, false);
                    mc0Var.a.b(mc0Var.Z, true);
                    mc0Var.s0();
                    LinearLayout linearLayout = new LinearLayout(mc0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, pl.M(8.0f), 0, 0);
                    linearLayout.addView(ac0Var);
                    FrameLayout frameLayout = new FrameLayout(mc0Var.getParentActivity());
                    frameLayout.setBackground(dvb.f(lvb.Fi, 8.0f));
                    TextView textView = new TextView(mc0Var.getParentActivity());
                    zt2.q(14.0f, 1, 2131745210, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(pl.o());
                    jwb.X(textView, lvb.Ji, null);
                    frameLayout.addView(textView, j0f.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, j0f.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(mc0Var, zArr, (byte) 22));
                    yb0 yb0Var2 = mc0Var.T;
                    yb0Var2.N = linearLayout;
                    yb0Var2.O0 = true;
                    yb0Var2.n0 = false;
                    yb0Var2.show();
                    mc0Var.isLightStatusBar();
                    break;
                }
                break;
            case 7:
                es0 es0Var = (es0) obj2;
                zma zmaVar = es0Var.a0;
                e eVar = zmaVar.a;
                if (view instanceof fqa) {
                    e97 messageObject = ((fqa) view).getMessageObject();
                    if (zmaVar.H.F1) {
                        if (zmaVar.c(messageObject)) {
                            zmaVar.g(messageObject);
                            break;
                        } else {
                            zmaVar.e(messageObject);
                            break;
                        }
                    } else {
                        ujb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = es0Var.getContext();
                        int f1 = messageObject.f1();
                        zcb zcbVar = es0Var.a;
                        udb a = udb.a(es0Var.f);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                            i4 = pl.M(68.0f);
                        }
                        a.s += i4;
                        orCreateStoryViewer.G(context, f1, zcbVar, a);
                        break;
                    }
                }
                break;
            case 8:
                vi1 vi1Var = (vi1) obj2;
                ArrayList arrayList = vi1Var.c;
                bwb bwbVar = vi1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    dg2 dg2Var = (dg2) arrayList.get(i);
                    vi1Var.a(dg2Var.a(), true);
                    if (view.getLeft() < pl.M(24.0f) + bwbVar.getPaddingLeft()) {
                        bwbVar.A0(-((pl.M(48.0f) + bwbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (bwbVar.getMeasuredWidth() - bwbVar.getPaddingRight()) - pl.M(24.0f)) {
                        bwbVar.A0(io9.f(48.0f, bwbVar.getMeasuredWidth() - bwbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    fkc fkcVar = vi1Var.r;
                    if (fkcVar != null) {
                        fkcVar.a(dg2Var.a());
                        break;
                    }
                }
                break;
            case 9:
                t82 t82Var = (t82) obj2;
                q82 q82Var = t82Var.O;
                w22 w22Var = t82Var.d;
                yd9 adapter = t82Var.L.getAdapter();
                r82 r82Var = t82Var.P;
                if (adapter == r82Var) {
                    ArrayList arrayList2 = r82Var.d;
                    int i10 = i - 1;
                    if (i10 >= 0 && i10 < arrayList2.size()) {
                        obj = arrayList2.get(i10);
                    }
                } else {
                    int S = q82Var.S(i);
                    int Q = q82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = q82Var.O(S, Q);
                    }
                }
                if (obj instanceof t79) {
                    if (nic.h(w22Var.N2).p()) {
                        t79 t79Var = (t79) obj;
                        rj.X(w22Var.N2, w22Var.k0(), t79Var.a(), new ty1((Object) t82Var, (Object) t79Var, (byte) 5));
                        break;
                    } else if (w22Var.k1 != null) {
                        new mr8(w22Var.k1, t82Var.getContext(), w22Var.N2, true, 31, false, null).show();
                        break;
                    }
                }
                break;
            case 10:
                cc2 cc2Var = (cc2) obj2;
                boolean z4 = cc2Var.s;
                if (cc2Var.getParentActivity() != null) {
                    yd9 adapter2 = cc2Var.b.getAdapter();
                    bc2 bc2Var = cc2Var.e;
                    if (adapter2 == bc2Var) {
                        chat = (TLRPC.Chat) bc2Var.d.get(i);
                    } else {
                        int i11 = cc2Var.H;
                        chat = (i < i11 || i >= cc2Var.I) ? null : (TLRPC.Chat) cc2Var.w.get(i - i11);
                    }
                    if (chat != null) {
                        if (!z4 || cc2Var.h.linked_chat_id != 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chat.id);
                            cc2Var.presentFragment(new bw1(bundle));
                            break;
                        } else {
                            cc2Var.f0(chat, true);
                            break;
                        }
                    } else if (i == cc2Var.G) {
                        if (!z4 || cc2Var.h.linked_chat_id != 0) {
                            if (!cc2Var.w.isEmpty()) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) cc2Var.w.get(0);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cc2Var.getParentActivity());
                                if (z4) {
                                    M0 = ag6.M0(2131751328, null);
                                    a0 = ag6.a0("DiscussionUnlinkChannelAlert", null, 2131751329, chat2.title);
                                } else {
                                    M0 = ag6.M0(2131751330, null);
                                    a0 = ag6.a0("DiscussionUnlinkGroupAlert", null, 2131751327, chat2.title);
                                }
                                alertDialog$Builder.a.S = M0;
                                alertDialog$Builder.a.U = pl.U2(a0);
                                alertDialog$Builder.j(ag6.M0(2131751331, null), new se1((Object) cc2Var, (byte) 23));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                qd qdVar = alertDialog$Builder.a;
                                cc2Var.showDialog(qdVar);
                                TextView textView2 = (TextView) qdVar.c(-1);
                                if (textView2 != null) {
                                    jwb.X(textView2, lvb.q7, null);
                                    break;
                                }
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{cc2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat3 = cc2Var.f;
                            if (chat3 != null) {
                                bundle2.putString("title", ag6.a0("GroupCreateDiscussionDefaultName", null, 2131749200, chat3.title));
                            }
                            ah5 ah5Var = new ah5(bundle2);
                            ah5Var.Z = new tb2(cc2Var);
                            cc2Var.presentFragment(ah5Var);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ue2 ue2Var = (ue2) obj2;
                ArrayList arrayList3 = ue2Var.n;
                if (i > 2) {
                    vb0 vb0Var = (vb0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = ue2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = ue2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (contains) {
                        arrayList4.remove(str);
                        if (ue2Var.d.isEmpty()) {
                            te2 te2Var = ue2Var.h;
                            if (te2Var != null) {
                                te2Var.q(2, arrayList3.size() + 1);
                            }
                            ue2Var.a0(2, true);
                        }
                    } else {
                        arrayList4.add(str);
                    }
                    Switch r0 = vb0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    di2 di2Var = vb0Var.d;
                    if (di2Var != null) {
                        di2Var.a(z5, true);
                        break;
                    }
                }
                break;
            case 12:
                eg2 eg2Var = (eg2) obj2;
                td9 td9Var = eg2Var.r1;
                cg2 cg2Var = eg2Var.m1;
                if (cg2Var.d.get(i) != eg2Var.B1 && eg2Var.G1 == null) {
                    eg2Var.B1 = (dg2) cg2Var.d.get(i);
                    eg2Var.H0();
                    cg2Var.E(i);
                    eg2Var.b.postDelayed(new eg0(eg2Var, i, b3), 100L);
                    while (i4 < td9Var.getChildCount()) {
                        nyb nybVar = (nyb) td9Var.getChildAt(i4);
                        if (nybVar != view && (pubVar = nybVar.K) != null) {
                            pl.r(pubVar);
                            nybVar.K.run();
                        }
                        i4++;
                    }
                    if (!((dg2) cg2Var.d.get(i)).a.a) {
                        ((nyb) view).e();
                    }
                    eg2Var.P0(true);
                    break;
                }
                break;
            case 13:
                th2 th2Var = (th2) obj2;
                rfc G = th2Var.V1.G(i - 1);
                if (G != null) {
                    t51 t51Var = th2Var.Q1;
                    if (!t51Var.h(G)) {
                        int i12 = G.d;
                        if (i12 == -1) {
                            th2Var.W1 = true;
                            t51Var.h = true;
                            th2Var.V1.O(true);
                            th2Var.T0(true);
                            break;
                        } else {
                            int i13 = th2.b2;
                            if (i12 == -2) {
                                th2Var.W1 = false;
                                t51Var.h = false;
                                th2Var.V1.O(true);
                                th2Var.T0(true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                fkc fkcVar2 = ((vm2) obj2).c;
                if (fkcVar2 != null) {
                    fkcVar2.a((rm2) rm2.a().get(i));
                    break;
                }
                break;
            case 15:
                ap2 ap2Var = (ap2) obj2;
                int i14 = ap2Var.O1.G(i - 1).d;
                if (i14 == 151) {
                    ap2Var.U0(false);
                    break;
                } else if (i14 == 150) {
                    ap2Var.U0(true);
                    break;
                }
                break;
            case 16:
                ky2 ky2Var = (ky2) obj2;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((ny2) view).d;
                oy2 oy2Var = ky2Var.a;
                d73 reactionsWindow = oy2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    ecb.c(null, oy2Var.c0, oy2Var.z.getContext(), new ba2(ky2Var, (byte) 12));
                    break;
                } else {
                    my2 my2Var = oy2Var.l;
                    if (my2Var != null) {
                        my2Var.s(stickerSetCovered2.set, TextUtils.join("", oy2Var.o));
                    }
                    oy2Var.d();
                    break;
                }
                break;
            case 17:
                h03 h03Var = (h03) obj2;
                if (h03Var.f && h03Var.e) {
                    u42 u42Var = h03Var.d;
                    ArrayList arrayList5 = u42Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (d03) u42Var.e.get(i);
                    }
                } else {
                    int S2 = h03Var.c.S(i);
                    int Q2 = h03Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = h03Var.c.O(S2, Q2);
                    }
                }
                if (i >= 0) {
                    h03Var.finishFragment();
                    if (O != null && (g03Var = h03Var.r) != null) {
                        g03Var.F(O);
                        break;
                    }
                }
                break;
            case 18:
                e33 e33Var = (e33) obj2;
                td9 td9Var2 = e33Var.j1;
                if (i > 3) {
                    e33Var.U1 = (TLRPC.Peer) e33Var.P1.get(i - 4);
                    if (view instanceof dh5) {
                        ((dh5) view).c(true, true);
                    }
                    for (int i15 = 0; i15 < td9Var2.getChildCount(); i15++) {
                        View childAt = td9Var2.getChildAt(i15);
                        if (childAt != view && (childAt instanceof dh5)) {
                            ((dh5) childAt).c(false, true);
                        }
                    }
                    break;
                }
                break;
            case 19:
                wa3 wa3Var = (wa3) obj2;
                ArrayList arrayList6 = wa3Var.k3;
                za3 za3Var = wa3Var.w3;
                if (!(view instanceof pa3) || i < 0 || i >= arrayList6.size()) {
                    if (view instanceof dsb) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(za3Var.getParentActivity());
                        alertDialog$Builder2.a.S = ag6.M0(2131745760, null);
                        alertDialog$Builder2.a.U = ag6.M0(2131745761, null);
                        alertDialog$Builder2.j(ag6.M0(2131745789, null), new sa3(wa3Var));
                        alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                        qd qdVar2 = alertDialog$Builder2.a;
                        za3Var.showDialog(qdVar2);
                        TextView textView3 = (TextView) qdVar2.c(-1);
                        if (textView3 != null) {
                            jwb.X(textView3, lvb.q7, null);
                            break;
                        }
                    }
                } else {
                    ra3 ra3Var = (ra3) arrayList6.get(i);
                    if (ra3Var != null) {
                        int i16 = ra3Var.h;
                        if (i16 >= 0) {
                            wa3Var.q3[i16] = !r2[i16];
                            wa3Var.J1(true);
                            break;
                        } else if (i16 == -2) {
                            za3Var.presentFragment(new DataAutoDownloadActivity(wa3Var.g3 - 1));
                            break;
                        }
                    }
                }
                break;
            case 20:
                ((gk3) obj2).i((mi3) view, false);
                break;
            case 21:
                qn3 qn3Var = (qn3) obj2;
                if (view instanceof ik5) {
                    ik5 ik5Var = (ik5) view;
                    if (ik5Var.F) {
                        al3 al3Var = qn3Var.V;
                        if (al3Var != null) {
                            al3Var.a.i5(ik5Var.getDialogId(), view);
                            break;
                        }
                    }
                }
                al3 al3Var2 = qn3Var.V;
                if (al3Var2 != null) {
                    rl3 rl3Var = al3Var2.a;
                    long longValue = ((Long) view.getTag()).longValue();
                    if (rl3Var.n2) {
                        if (rl3Var.H5(longValue)) {
                            if (rl3Var.K2.isEmpty()) {
                                rl3Var.k3(longValue, 0L, true, null);
                                break;
                            } else {
                                rl3Var.m3(longValue, rl3Var.A2(longValue, null));
                                rl3Var.y5();
                                aVar = ((e) rl3Var).actionBar;
                                aVar.r(true);
                                break;
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        if (uh3.D(longValue)) {
                            bundle3.putLong("user_id", longValue);
                        } else {
                            bundle3.putLong("chat_id", -longValue);
                        }
                        rl3Var.f3();
                        if (pl.Q1() && rl3Var.f0 != null) {
                            int i17 = 0;
                            while (true) {
                                ql3[] ql3VarArr = rl3Var.f0;
                                if (i17 < ql3VarArr.length) {
                                    wj3 wj3Var = ql3VarArr[i17].d;
                                    rl3Var.r2.a = longValue;
                                    wj3Var.s = longValue;
                                    i17++;
                                } else {
                                    int i18 = kh7.u5;
                                    rl3Var.G5(512, true);
                                }
                            }
                        }
                        if (rl3Var.p2 != null) {
                            if (rl3Var.getMessagesController().C(bundle3, rl3Var, null, null)) {
                                rl3Var.getNotificationCenter().k(4, new Object[0]);
                                rl3Var.presentFragment(new bw1(bundle3));
                                break;
                            }
                        } else if (rl3Var.getMessagesController().C(bundle3, rl3Var, null, null)) {
                            rl3Var.presentFragment(new bw1(bundle3));
                            break;
                        }
                    }
                }
                break;
            case 22:
                ny3 ny3Var = (ny3) obj2;
                ez3 ez3Var = ny3Var.r;
                Object E = ny3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                }
                bkc bkcVar = ez3Var.u1;
                if (bkcVar != null) {
                    bkcVar.h(botInlineResult, document, Boolean.TRUE);
                }
                ez3Var.dismiss();
                break;
            case 23:
                ty3 ty3Var = (ty3) obj2;
                ez3 ez3Var2 = ty3Var.s;
                sy3 sy3Var = ty3Var.c;
                if (i >= 0) {
                    ty3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = sy3Var.s;
                        ArrayList arrayList8 = sy3Var.w;
                        TLRPC.Document document2 = i < arrayList7.size() ? (TLRPC.Document) sy3Var.s.get(i) : null;
                        if (document2 == ez3Var2.k1) {
                            y41 y41Var = ez3Var2.v1;
                            if (y41Var != null) {
                                y41Var.run();
                            }
                            ez3Var2.dismiss();
                            break;
                        } else {
                            long longValue2 = i >= arrayList8.size() ? 0L : ((Long) arrayList8.get(i)).longValue();
                            if (document2 == null && (view instanceof iy3) && (emVar = ((iy3) view).d) != null) {
                                document2 = emVar.e;
                            }
                            if (document2 == null && longValue2 != 0) {
                                document2 = em.e(ez3Var2.a, longValue2);
                            }
                            if (document2 != null) {
                                bkc bkcVar2 = ez3Var2.u1;
                                if (bkcVar2 != null) {
                                    bkcVar2.h(sy3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                                }
                                ez3Var2.dismiss();
                                break;
                            }
                        }
                    }
                }
                break;
            case 24:
                s44 s44Var = ((c34) obj2).G;
                int i19 = s44Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = s44Var.Z1;
                    ArrayList arrayList10 = sw6.d0(i19).t0[1];
                    while (i4 < arrayList10.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered4 = (TLRPC.StickerSetCovered) arrayList10.get(i4);
                        if (stickerSetCovered4 != null && stickerSetCovered4.set != null) {
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet3 = stickerSetCovered4.set;
                            tL_inputStickerSetID.id = stickerSet3.id;
                            tL_inputStickerSetID.access_hash = stickerSet3.access_hash;
                            arrayList9.add(tL_inputStickerSetID);
                            if (stickerSetCovered3 != null && (stickerSet2 = stickerSetCovered3.set) != null && stickerSet2.id == stickerSetCovered4.set.id) {
                                i3 = i4;
                            }
                        }
                        i4++;
                    }
                    sw6.d0(i19).f1(true, true);
                    p04 p04Var = new p04(eVar2, s44Var.getContext(), eVar2 == null ? s44Var.a2 : eVar2.getResourceProvider(), arrayList9);
                    if (i3 >= 0) {
                        p04Var.E1 = i3;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(p04Var);
                        break;
                    } else {
                        p04Var.show();
                        break;
                    }
                }
                break;
            case 25:
                s44 s44Var2 = ((k44) obj2).w;
                s44Var2.u1.g(new qdc(s44Var2.getContext(), new n24(s44Var2), s44Var2.y1, s44Var2.z1, s44Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), s44Var2.a2));
                break;
            case 26:
                ((nh4) obj2).f0(i, view);
                break;
            case 27:
                ri4 ri4Var = (ri4) obj2;
                if (ri4Var.getParentActivity() != null && (ii4Var = (ii4) ri4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = ii4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        break;
                    } else {
                        int i20 = ii4Var.a;
                        if (i20 == 1) {
                            kic kicVar = (kic) view;
                            ri4Var.B0(ii4Var, kicVar.getName(), kicVar.getCurrentObject(), ii4Var.g);
                            break;
                        } else if (i20 == 7) {
                            d24 d24Var = new d24(ri4Var, ii4Var, (byte) 27);
                            if (ri4Var.c.x.f) {
                                ri4Var.y0(d24Var, false);
                                break;
                            } else {
                                d24Var.run();
                                break;
                            }
                        } else if (i20 == 8 || (i20 == 4 && ii4Var.k == R.drawable.msg2_link2)) {
                            qg7 qg7Var = ri4Var.r;
                            wx0 wx0Var = wx0.E;
                            if (!ri4Var.s || !ri4Var.c.x.f) {
                                if (!TextUtils.isEmpty(ri4Var.x) || !TextUtils.isEmpty(qg7Var.b)) {
                                    int i21 = ri4Var.E;
                                    int i22 = kh7.u5;
                                    if ((i21 & (-1537)) == 0 && ri4Var.H.isEmpty() && !ri4Var.G.isEmpty()) {
                                        ri4Var.y0(new sh4(ri4Var, (byte) 1), false);
                                        break;
                                    }
                                }
                                float f = -ri4Var.R;
                                ri4Var.R = f;
                                pl.C3(f, view, null);
                                wx0Var.a();
                                if (TextUtils.isEmpty(ri4Var.x) && TextUtils.isEmpty(qg7Var.b)) {
                                    b0 = c41.b0(ri4Var);
                                    i2 = 2131750719;
                                } else {
                                    int i23 = ri4Var.E;
                                    int i24 = kh7.u5;
                                    if ((i23 & (-1537)) != 0) {
                                        if (ri4Var.H.isEmpty()) {
                                            b0 = c41.b0(ri4Var);
                                            i2 = 2131750717;
                                        } else {
                                            b0 = c41.b0(ri4Var);
                                            i2 = 2131750716;
                                        }
                                    } else if (ri4Var.G.isEmpty()) {
                                        b0 = c41.b0(ri4Var);
                                        i2 = 2131750720;
                                    } else {
                                        b0 = c41.b0(ri4Var);
                                        i2 = 2131750718;
                                    }
                                }
                                wub.y(null, i2, b0, null);
                                break;
                            } else {
                                float f2 = -ri4Var.R;
                                ri4Var.R = f2;
                                pl.C3(f2, view, null);
                                wx0Var.a();
                                ri4Var.w = true;
                                ok5 ok5Var = ri4Var.S;
                                if ((ok5Var == null || !ok5Var.W) && (ri4Var.fragmentView instanceof FrameLayout)) {
                                    ok5 ok5Var2 = new ok5(ri4Var.getParentActivity(), 1);
                                    ok5Var2.q(true);
                                    ok5Var2.d = 2300L;
                                    ok5Var2.U = true;
                                    ok5Var2.e = true;
                                    ok5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                    ok5Var2.v0 = -pl.M(10.0f);
                                    ri4Var.S = ok5Var2;
                                    ok5Var2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                                    ok5Var2.l(ri4Var.getBaseSimpleGlass().c);
                                    ok5Var2.u(ag6.M0(2131750732, null));
                                    ok5Var2.r0 = new ch(ok5Var2, b3);
                                    ((FrameLayout) ri4Var.fragmentView).addView(ok5Var2, j0f.e(-1, rt7.f2, 55));
                                    ok5Var2.y(ri4Var.c, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                ei4 ei4Var = (ei4) obj2;
                ArrayList arrayList11 = ei4Var.V1;
                int i25 = i - 1;
                if (i25 >= 0 && i25 < arrayList11.size()) {
                    ii4 ii4Var2 = (ii4) arrayList11.get(i25);
                    int i26 = ii4Var2.a;
                    if (i26 == 7) {
                        ei4Var.dismiss();
                        ei4Var.n1.presentFragment(new nh4(ei4Var.P1, ii4Var2.m));
                        break;
                    } else if (i26 == 8) {
                        ei4Var.T0();
                        break;
                    }
                }
                break;
        }
    }
}
