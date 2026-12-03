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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u implements ac9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ac9
    public final void c(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        byte b;
        hc0 hc0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        jcb jcbVar;
        h03 h03Var;
        a aVar;
        TLRPC.Document document;
        em emVar;
        TLRPC.StickerSet stickerSet2;
        xh4 xh4Var;
        c41 b0;
        int i2;
        byte b2 = this.a;
        byte b3 = 2;
        int i3 = -1;
        Object obj = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r11 = null;
        r11 = null;
        e03 O = null;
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
                        ((uqb) view).setChecked(z);
                        psVar.c = true;
                        break;
                    } else if (b4 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = psVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((uqb) view).setChecked(z2);
                        psVar.c = true;
                        break;
                    } else if (b4 == 7) {
                        if (!psVar.getUserConfig().p() && !psVar.getMessagesController().n4.V0.f && !psVar.d.archive_and_mute_new_noncontact_peers) {
                            m31 m31Var = new m31(psVar.getParentActivity(), psVar.getResourceProvider());
                            m31Var.b.setText(pl.P2(qf6.M0(2131743505, null), wtb.xj, 0, new c1(psVar, (byte) 18), null));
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
                            ((uqb) view).setChecked(z3);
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
                    nab nabVar = new nab(usVar.getParentActivity(), usVar, inputStickerSet, null, null, null);
                    nabVar.S1 = new ss(usVar, view, stickerSetCovered);
                    usVar.showDialog(nabVar);
                    break;
                }
                break;
            case 5:
                ((uu9) obj2).c0(i);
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
                    frameLayout.setBackground(otb.f(wtb.Fi, 8.0f));
                    TextView textView = new TextView(mc0Var.getParentActivity());
                    zt2.q(14.0f, 1, 2131745251, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(pl.o());
                    uub.X(textView, wtb.Ji, null);
                    frameLayout.addView(textView, sye.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, sye.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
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
                rla rlaVar = es0Var.a0;
                e eVar = rlaVar.a;
                if (view instanceof yoa) {
                    u87 messageObject = ((yoa) view).getMessageObject();
                    if (rlaVar.H.F1) {
                        if (rlaVar.c(messageObject)) {
                            rlaVar.g(messageObject);
                            break;
                        } else {
                            rlaVar.e(messageObject);
                            break;
                        }
                    } else {
                        hib orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = es0Var.getContext();
                        int f1 = messageObject.f1();
                        kbb kbbVar = es0Var.a;
                        fcb a = fcb.a(es0Var.f);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                            i4 = pl.M(68.0f);
                        }
                        a.s += i4;
                        orCreateStoryViewer.G(context, f1, kbbVar, a);
                        break;
                    }
                }
                break;
            case 8:
                wi1 wi1Var = (wi1) obj2;
                ArrayList arrayList = wi1Var.c;
                mub mubVar = wi1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    eg2 eg2Var = (eg2) arrayList.get(i);
                    wi1Var.a(eg2Var.a(), true);
                    if (view.getLeft() < pl.M(24.0f) + mubVar.getPaddingLeft()) {
                        mubVar.A0(-((pl.M(48.0f) + mubVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (mubVar.getMeasuredWidth() - mubVar.getPaddingRight()) - pl.M(24.0f)) {
                        mubVar.A0(ep9.f(48.0f, mubVar.getMeasuredWidth() - mubVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    qic qicVar = wi1Var.r;
                    if (qicVar != null) {
                        qicVar.a(eg2Var.a());
                        break;
                    }
                }
                break;
            case 9:
                u82 u82Var = (u82) obj2;
                r82 r82Var = u82Var.O;
                x22 x22Var = u82Var.d;
                sc9 adapter = u82Var.L.getAdapter();
                s82 s82Var = u82Var.P;
                if (adapter == s82Var) {
                    ArrayList arrayList2 = s82Var.d;
                    int i10 = i - 1;
                    if (i10 >= 0 && i10 < arrayList2.size()) {
                        obj = arrayList2.get(i10);
                    }
                } else {
                    int S = r82Var.S(i);
                    int Q = r82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = r82Var.O(S, Q);
                    }
                }
                if (obj instanceof k69) {
                    if (ygc.h(x22Var.N2).p()) {
                        k69 k69Var = (k69) obj;
                        rj.X(x22Var.N2, x22Var.k0(), k69Var.a(), new uy1((Object) u82Var, (Object) k69Var, (byte) 5));
                        break;
                    } else if (x22Var.k1 != null) {
                        new dq8(x22Var.k1, u82Var.getContext(), x22Var.N2, true, 31, false, null).show();
                        break;
                    }
                }
                break;
            case 10:
                dc2 dc2Var = (dc2) obj2;
                boolean z4 = dc2Var.s;
                if (dc2Var.getParentActivity() != null) {
                    sc9 adapter2 = dc2Var.b.getAdapter();
                    cc2 cc2Var = dc2Var.e;
                    if (adapter2 == cc2Var) {
                        chat = (TLRPC.Chat) cc2Var.d.get(i);
                    } else {
                        int i11 = dc2Var.H;
                        chat = (i < i11 || i >= dc2Var.I) ? null : (TLRPC.Chat) dc2Var.w.get(i - i11);
                    }
                    if (chat != null) {
                        if (!z4 || dc2Var.h.linked_chat_id != 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chat.id);
                            dc2Var.presentFragment(new cw1(bundle));
                            break;
                        } else {
                            dc2Var.f0(chat, true);
                            break;
                        }
                    } else if (i == dc2Var.G) {
                        if (!z4 || dc2Var.h.linked_chat_id != 0) {
                            if (!dc2Var.w.isEmpty()) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) dc2Var.w.get(0);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dc2Var.getParentActivity());
                                if (z4) {
                                    M0 = qf6.M0(2131751328, null);
                                    a0 = qf6.a0("DiscussionUnlinkChannelAlert", null, 2131751329, chat2.title);
                                } else {
                                    M0 = qf6.M0(2131751330, null);
                                    a0 = qf6.a0("DiscussionUnlinkGroupAlert", null, 2131751327, chat2.title);
                                }
                                alertDialog$Builder.a.S = M0;
                                alertDialog$Builder.a.U = pl.U2(a0);
                                alertDialog$Builder.j(qf6.M0(2131751331, null), new se1((Object) dc2Var, (byte) 23));
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                qd qdVar = alertDialog$Builder.a;
                                dc2Var.showDialog(qdVar);
                                TextView textView2 = (TextView) qdVar.c(-1);
                                if (textView2 != null) {
                                    uub.X(textView2, wtb.q7, null);
                                    break;
                                }
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{dc2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat3 = dc2Var.f;
                            if (chat3 != null) {
                                bundle2.putString("title", qf6.a0("GroupCreateDiscussionDefaultName", null, 2131749200, chat3.title));
                            }
                            tg5 tg5Var = new tg5(bundle2);
                            tg5Var.Z = new ub2(dc2Var);
                            dc2Var.presentFragment(tg5Var);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ve2 ve2Var = (ve2) obj2;
                ArrayList arrayList3 = ve2Var.n;
                if (i > 2) {
                    vb0 vb0Var = (vb0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = ve2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = ve2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (contains) {
                        arrayList4.remove(str);
                        if (ve2Var.d.isEmpty()) {
                            ue2 ue2Var = ve2Var.h;
                            if (ue2Var != null) {
                                ue2Var.q(2, arrayList3.size() + 1);
                            }
                            ve2Var.a0(2, true);
                        }
                    } else {
                        arrayList4.add(str);
                    }
                    Switch r0 = vb0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    ei2 ei2Var = vb0Var.d;
                    if (ei2Var != null) {
                        ei2Var.a(z5, true);
                        break;
                    }
                }
                break;
            case 12:
                fg2 fg2Var = (fg2) obj2;
                mc9 mc9Var = fg2Var.r1;
                dg2 dg2Var = fg2Var.m1;
                if (dg2Var.d.get(i) != fg2Var.B1 && fg2Var.G1 == null) {
                    fg2Var.B1 = (eg2) dg2Var.d.get(i);
                    fg2Var.H0();
                    dg2Var.E(i);
                    fg2Var.b.postDelayed(new eg0(fg2Var, i, b3), 100L);
                    while (i4 < mc9Var.getChildCount()) {
                        wwb wwbVar = (wwb) mc9Var.getChildAt(i4);
                        if (wwbVar != view && (jcbVar = wwbVar.K) != null) {
                            pl.r(jcbVar);
                            wwbVar.K.run();
                        }
                        i4++;
                    }
                    if (!((eg2) dg2Var.d.get(i)).a.a) {
                        ((wwb) view).e();
                    }
                    fg2Var.P0(true);
                    break;
                }
                break;
            case 13:
                uh2 uh2Var = (uh2) obj2;
                cec G = uh2Var.V1.G(i - 1);
                if (G != null) {
                    t51 t51Var = uh2Var.Q1;
                    if (!t51Var.h(G)) {
                        int i12 = G.d;
                        if (i12 == -1) {
                            uh2Var.W1 = true;
                            t51Var.h = true;
                            uh2Var.V1.O(true);
                            uh2Var.T0(true);
                            break;
                        } else {
                            int i13 = uh2.b2;
                            if (i12 == -2) {
                                uh2Var.W1 = false;
                                t51Var.h = false;
                                uh2Var.V1.O(true);
                                uh2Var.T0(true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                qic qicVar2 = ((wm2) obj2).c;
                if (qicVar2 != null) {
                    qicVar2.a((sm2) sm2.a().get(i));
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
                ly2 ly2Var = (ly2) obj2;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((oy2) view).d;
                py2 py2Var = ly2Var.a;
                e73 reactionsWindow = py2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    sab.c(null, py2Var.c0, py2Var.z.getContext(), new ca2(ly2Var, (byte) 12));
                    break;
                } else {
                    ny2 ny2Var = py2Var.l;
                    if (ny2Var != null) {
                        ny2Var.s(stickerSetCovered2.set, TextUtils.join("", py2Var.o));
                    }
                    py2Var.d();
                    break;
                }
                break;
            case 17:
                i03 i03Var = (i03) obj2;
                if (i03Var.f && i03Var.e) {
                    v42 v42Var = i03Var.d;
                    ArrayList arrayList5 = v42Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (e03) v42Var.e.get(i);
                    }
                } else {
                    int S2 = i03Var.c.S(i);
                    int Q2 = i03Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = i03Var.c.O(S2, Q2);
                    }
                }
                if (i >= 0) {
                    i03Var.finishFragment();
                    if (O != null && (h03Var = i03Var.r) != null) {
                        h03Var.k(O);
                        break;
                    }
                }
                break;
            case 18:
                f33 f33Var = (f33) obj2;
                mc9 mc9Var2 = f33Var.j1;
                if (i > 3) {
                    f33Var.U1 = (TLRPC.Peer) f33Var.P1.get(i - 4);
                    if (view instanceof wg5) {
                        ((wg5) view).c(true, true);
                    }
                    for (int i15 = 0; i15 < mc9Var2.getChildCount(); i15++) {
                        View childAt = mc9Var2.getChildAt(i15);
                        if (childAt != view && (childAt instanceof wg5)) {
                            ((wg5) childAt).c(false, true);
                        }
                    }
                    break;
                }
                break;
            case 19:
                xa3 xa3Var = (xa3) obj2;
                ArrayList arrayList6 = xa3Var.k3;
                ab3 ab3Var = xa3Var.w3;
                if (!(view instanceof qa3) || i < 0 || i >= arrayList6.size()) {
                    if (view instanceof qqb) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ab3Var.getParentActivity());
                        alertDialog$Builder2.a.S = qf6.M0(2131745801, null);
                        alertDialog$Builder2.a.U = qf6.M0(2131745802, null);
                        alertDialog$Builder2.j(qf6.M0(2131745830, null), new ta3(xa3Var));
                        alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                        qd qdVar2 = alertDialog$Builder2.a;
                        ab3Var.showDialog(qdVar2);
                        TextView textView3 = (TextView) qdVar2.c(-1);
                        if (textView3 != null) {
                            uub.X(textView3, wtb.q7, null);
                            break;
                        }
                    }
                } else {
                    sa3 sa3Var = (sa3) arrayList6.get(i);
                    if (sa3Var != null) {
                        int i16 = sa3Var.h;
                        if (i16 >= 0) {
                            xa3Var.q3[i16] = !r2[i16];
                            xa3Var.K1(true);
                            break;
                        } else if (i16 == -2) {
                            ab3Var.presentFragment(new DataAutoDownloadActivity(xa3Var.g3 - 1));
                            break;
                        }
                    }
                }
                break;
            case 20:
                ((hk3) obj2).i((ni3) view, false);
                break;
            case 21:
                rn3 rn3Var = (rn3) obj2;
                if (view instanceof ak5) {
                    ak5 ak5Var = (ak5) view;
                    if (ak5Var.F) {
                        bl3 bl3Var = rn3Var.V;
                        if (bl3Var != null) {
                            bl3Var.a.i5(ak5Var.getDialogId(), view);
                            break;
                        }
                    }
                }
                bl3 bl3Var2 = rn3Var.V;
                if (bl3Var2 != null) {
                    sl3 sl3Var = bl3Var2.a;
                    long longValue = ((Long) view.getTag()).longValue();
                    if (sl3Var.n2) {
                        if (sl3Var.H5(longValue)) {
                            if (sl3Var.K2.isEmpty()) {
                                sl3Var.k3(longValue, 0L, true, null);
                                break;
                            } else {
                                sl3Var.m3(longValue, sl3Var.A2(longValue, null));
                                sl3Var.y5();
                                aVar = ((e) sl3Var).actionBar;
                                aVar.r(true);
                                break;
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        if (vh3.D(longValue)) {
                            bundle3.putLong("user_id", longValue);
                        } else {
                            bundle3.putLong("chat_id", -longValue);
                        }
                        sl3Var.f3();
                        if (pl.Q1() && sl3Var.f0 != null) {
                            int i17 = 0;
                            while (true) {
                                rl3[] rl3VarArr = sl3Var.f0;
                                if (i17 < rl3VarArr.length) {
                                    xj3 xj3Var = rl3VarArr[i17].d;
                                    sl3Var.r2.a = longValue;
                                    xj3Var.s = longValue;
                                    i17++;
                                } else {
                                    int i18 = ah7.u5;
                                    sl3Var.G5(512, true);
                                }
                            }
                        }
                        if (sl3Var.p2 != null) {
                            if (sl3Var.getMessagesController().C(bundle3, sl3Var, null, null)) {
                                sl3Var.getNotificationCenter().k(4, new Object[0]);
                                sl3Var.presentFragment(new cw1(bundle3));
                                break;
                            }
                        } else if (sl3Var.getMessagesController().C(bundle3, sl3Var, null, null)) {
                            sl3Var.presentFragment(new cw1(bundle3));
                            break;
                        }
                    }
                }
                break;
            case 22:
                my3 my3Var = (my3) obj2;
                dz3 dz3Var = my3Var.r;
                Object E = my3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                }
                mic micVar = dz3Var.u1;
                if (micVar != null) {
                    micVar.g(botInlineResult, document, Boolean.TRUE);
                }
                dz3Var.dismiss();
                break;
            case 23:
                sy3 sy3Var = (sy3) obj2;
                dz3 dz3Var2 = sy3Var.s;
                ry3 ry3Var = sy3Var.c;
                if (i >= 0) {
                    sy3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = ry3Var.s;
                        ArrayList arrayList8 = ry3Var.w;
                        TLRPC.Document document2 = i < arrayList7.size() ? (TLRPC.Document) ry3Var.s.get(i) : null;
                        if (document2 == dz3Var2.k1) {
                            y41 y41Var = dz3Var2.v1;
                            if (y41Var != null) {
                                y41Var.run();
                            }
                            dz3Var2.dismiss();
                            break;
                        } else {
                            long longValue2 = i >= arrayList8.size() ? 0L : ((Long) arrayList8.get(i)).longValue();
                            if (document2 == null && (view instanceof hy3) && (emVar = ((hy3) view).d) != null) {
                                document2 = emVar.e;
                            }
                            if (document2 == null && longValue2 != 0) {
                                document2 = em.e(dz3Var2.a, longValue2);
                            }
                            if (document2 != null) {
                                mic micVar2 = dz3Var2.u1;
                                if (micVar2 != null) {
                                    micVar2.g(ry3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                                }
                                dz3Var2.dismiss();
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
                    ArrayList arrayList10 = iw6.d0(i19).t0[1];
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
                    iw6.d0(i19).f1(true, true);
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
                s44Var2.u1.g(new bcc(s44Var2.getContext(), new n24(s44Var2), s44Var2.y1, s44Var2.z1, s44Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), s44Var2.a2));
                break;
            case 26:
                ((dh4) obj2).f0(i, view);
                break;
            case 27:
                hi4 hi4Var = (hi4) obj2;
                if (hi4Var.getParentActivity() != null && (xh4Var = (xh4) hi4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = xh4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        break;
                    } else {
                        int i20 = xh4Var.a;
                        if (i20 == 1) {
                            vgc vgcVar = (vgc) view;
                            hi4Var.B0(xh4Var, vgcVar.getName(), vgcVar.getCurrentObject(), xh4Var.g);
                            break;
                        } else if (i20 == 7) {
                            d24 d24Var = new d24(hi4Var, xh4Var, (byte) 25);
                            if (hi4Var.c.x.f) {
                                hi4Var.y0(d24Var, false);
                                break;
                            } else {
                                d24Var.run();
                                break;
                            }
                        } else if (i20 == 8 || (i20 == 4 && xh4Var.k == R.drawable.msg2_link2)) {
                            gg7 gg7Var = hi4Var.r;
                            wx0 wx0Var = wx0.E;
                            if (!hi4Var.s || !hi4Var.c.x.f) {
                                if (!TextUtils.isEmpty(hi4Var.x) || !TextUtils.isEmpty(gg7Var.b)) {
                                    int i21 = hi4Var.E;
                                    int i22 = ah7.u5;
                                    if ((i21 & (-1537)) == 0 && hi4Var.H.isEmpty() && !hi4Var.G.isEmpty()) {
                                        hi4Var.y0(new ih4(hi4Var, (byte) 1), false);
                                        break;
                                    }
                                }
                                float f = -hi4Var.R;
                                hi4Var.R = f;
                                pl.C3(f, view, null);
                                wx0Var.a();
                                if (TextUtils.isEmpty(hi4Var.x) && TextUtils.isEmpty(gg7Var.b)) {
                                    b0 = c41.b0(hi4Var);
                                    i2 = 2131750719;
                                } else {
                                    int i23 = hi4Var.E;
                                    int i24 = ah7.u5;
                                    if ((i23 & (-1537)) != 0) {
                                        if (hi4Var.H.isEmpty()) {
                                            b0 = c41.b0(hi4Var);
                                            i2 = 2131750717;
                                        } else {
                                            b0 = c41.b0(hi4Var);
                                            i2 = 2131750716;
                                        }
                                    } else if (hi4Var.G.isEmpty()) {
                                        b0 = c41.b0(hi4Var);
                                        i2 = 2131750720;
                                    } else {
                                        b0 = c41.b0(hi4Var);
                                        i2 = 2131750718;
                                    }
                                }
                                zzb.x(null, i2, b0, null);
                                break;
                            } else {
                                float f2 = -hi4Var.R;
                                hi4Var.R = f2;
                                pl.C3(f2, view, null);
                                wx0Var.a();
                                hi4Var.w = true;
                                gk5 gk5Var = hi4Var.S;
                                if ((gk5Var == null || !gk5Var.W) && (hi4Var.fragmentView instanceof FrameLayout)) {
                                    gk5 gk5Var2 = new gk5(hi4Var.getParentActivity(), 1);
                                    gk5Var2.q(true);
                                    gk5Var2.d = 2300L;
                                    gk5Var2.U = true;
                                    gk5Var2.e = true;
                                    gk5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                    gk5Var2.v0 = -pl.M(10.0f);
                                    hi4Var.S = gk5Var2;
                                    gk5Var2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                                    gk5Var2.l(hi4Var.getBaseSimpleGlass().c);
                                    gk5Var2.u(qf6.M0(2131750732, null));
                                    gk5Var2.r0 = new ch(gk5Var2, b3);
                                    ((FrameLayout) hi4Var.fragmentView).addView(gk5Var2, sye.e(-1, es7.f2, 55));
                                    gk5Var2.y(hi4Var.c, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                th4 th4Var = (th4) obj2;
                ArrayList arrayList11 = th4Var.V1;
                int i25 = i - 1;
                if (i25 >= 0 && i25 < arrayList11.size()) {
                    xh4 xh4Var2 = (xh4) arrayList11.get(i25);
                    int i26 = xh4Var2.a;
                    if (i26 == 7) {
                        th4Var.dismiss();
                        th4Var.n1.presentFragment(new dh4(th4Var.P1, xh4Var2.m));
                        break;
                    } else if (i26 == 8) {
                        th4Var.T0();
                        break;
                    }
                }
                break;
        }
    }
}
