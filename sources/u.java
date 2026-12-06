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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class u implements qd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qd9
    public final void d(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        byte b;
        mc0 mc0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        wub wubVar;
        l03 l03Var;
        a aVar;
        TLRPC.Document document;
        jm jmVar;
        TLRPC.StickerSet stickerSet2;
        mi4 mi4Var;
        h41 b0;
        int i2;
        byte b2 = this.a;
        byte b3 = 2;
        int i3 = -1;
        Object obj = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r13 = null;
        r13 = null;
        i03 O = null;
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
                ((ec) obj2).H0(i);
                break;
            case 3:
                us usVar = (us) obj2;
                if (i >= 0 && i < usVar.h.size()) {
                    byte b4 = ((ss) usVar.h.get(i)).d;
                    if (b4 == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = usVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((osb) view).setChecked(z);
                        usVar.c = true;
                        break;
                    } else if (b4 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = usVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((osb) view).setChecked(z2);
                        usVar.c = true;
                        break;
                    } else if (b4 == 7) {
                        if (!usVar.getUserConfig().p() && !usVar.getMessagesController().n4.W0.f && !usVar.d.archive_and_mute_new_noncontact_peers) {
                            r31 r31Var = new r31(usVar.getParentActivity(), usVar.getResourceProvider());
                            r31Var.b.setText(ul.P2(fg6.M0(2131743463, null), svb.vj, 0, new c1(usVar, (byte) 18), null));
                            r31Var.b.setSingleLine(false);
                            r31Var.b.setPadding(0, ul.M(4.0f), 0, ul.M(4.0f));
                            r31Var.a.setImageResource(R.drawable.msg_settings_premium);
                            z31.g(usVar, r31Var, 3500).j();
                            int i5 = -usVar.e;
                            usVar.e = i5;
                            ul.C3(i5, view, null);
                            by0.E.a();
                            break;
                        } else {
                            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = usVar.d;
                            boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                            globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                            ((osb) view).setChecked(z3);
                            usVar.c = true;
                            break;
                        }
                    }
                }
                break;
            case 4:
                zs zsVar = (zs) obj2;
                if (i >= zsVar.y && i < zsVar.E && zsVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) zsVar.h.get(i - zsVar.y);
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
                    icb icbVar = new icb(zsVar.getParentActivity(), zsVar, inputStickerSet, null, null, null);
                    icbVar.S1 = new xs(zsVar, view, stickerSetCovered);
                    zsVar.showDialog(icbVar);
                    break;
                }
                break;
            case 5:
                ((mw9) obj2).c0(i);
                break;
            case 6:
                nc0 nc0Var = (nc0) obj2;
                bs bsVar = nc0Var.j3;
                rc0 rc0Var = nc0Var.l3;
                if (view instanceof oc0) {
                    oc0 oc0Var = (oc0) view;
                    if (!oc0Var.d) {
                        mc0 mc0Var2 = oc0Var.a;
                        nc0Var.i3 = mc0Var2.a;
                        rc0Var.a.b(mc0Var2, false);
                        if (bsVar != null) {
                            bsVar.f();
                        }
                        rc0Var.s0();
                        break;
                    }
                }
                if (nc0Var.i3 != 1 && (mc0Var = nc0Var.k3) != null) {
                    nc0Var.i3 = 1;
                    rc0Var.a.b(mc0Var, true);
                    if (bsVar != null) {
                        bsVar.f();
                    }
                    rc0Var.s0();
                    break;
                } else if (rc0Var.T == null) {
                    if (!rc0Var.a.w) {
                        rc0Var.l0(true, true, true);
                    }
                    mc0 mc0Var3 = rc0Var.a.h;
                    boolean[] zArr = {false};
                    ul.W2(rc0Var.getParentActivity(), rc0Var.getClassGuid());
                    dc0 dc0Var = new dc0(rc0Var, rc0Var.getParentActivity());
                    rc0Var.T = dc0Var;
                    dc0Var.F();
                    rc0Var.T.J0 = false;
                    rc0Var.h = true;
                    rc0Var.e.setBackground(new BitmapDrawable(rc0Var.getParentActivity().getResources(), ul.j2(12.0f, 10, rc0Var.fragmentView)));
                    rc0Var.h = false;
                    rc0Var.e.setVisibility(0);
                    rc0Var.e.setAlpha(0.0f);
                    rc0Var.f = true;
                    rc0Var.fragmentView.invalidate();
                    rc0Var.e.animate().setListener(new ec0(rc0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    rc0Var.Z = new mc0();
                    fc0 fc0Var = new fc0(rc0Var.getParentActivity(), false, new cc0(rc0Var, b3));
                    mc0 mc0Var4 = rc0Var.a.h;
                    if (mc0Var4 != null) {
                        mc0 mc0Var5 = rc0Var.Z;
                        int i6 = mc0Var4.f;
                        mc0Var5.f = i6;
                        b = 3;
                        fc0Var.e(i6, 3);
                        mc0 mc0Var6 = rc0Var.Z;
                        int i7 = rc0Var.a.h.e;
                        mc0Var6.e = i7;
                        fc0Var.e(i7, 2);
                        mc0 mc0Var7 = rc0Var.Z;
                        int i8 = rc0Var.a.h.d;
                        mc0Var7.d = i8;
                        fc0Var.e(i8, 1);
                        mc0 mc0Var8 = rc0Var.Z;
                        int i9 = rc0Var.a.h.c;
                        mc0Var8.c = i9;
                        fc0Var.e(i9, 0);
                    } else {
                        b = 3;
                    }
                    mc0 mc0Var9 = rc0Var.Z;
                    if (mc0Var9.f != 0) {
                        b3 = 4;
                    } else if (mc0Var9.e != 0) {
                        b3 = b;
                    } else if (mc0Var9.d == 0) {
                        b3 = 1;
                    }
                    fc0Var.f(-1, 4, b3, false);
                    rc0Var.a.b(rc0Var.Z, true);
                    rc0Var.s0();
                    LinearLayout linearLayout = new LinearLayout(rc0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, ul.M(8.0f), 0, 0);
                    linearLayout.addView(fc0Var);
                    FrameLayout frameLayout = new FrameLayout(rc0Var.getParentActivity());
                    frameLayout.setBackground(jvb.f(svb.Di, 8.0f));
                    TextView textView = new TextView(rc0Var.getParentActivity());
                    gu2.q(14.0f, 1, 2131745211, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(ul.o());
                    qwb.X(textView, svb.Hi, null);
                    frameLayout.addView(textView, n0f.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, n0f.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(rc0Var, zArr, (byte) 22));
                    dc0 dc0Var2 = rc0Var.T;
                    dc0Var2.N = linearLayout;
                    dc0Var2.O0 = true;
                    dc0Var2.n0 = false;
                    dc0Var2.show();
                    rc0Var.isLightStatusBar();
                    break;
                }
                break;
            case 7:
                js0 js0Var = (js0) obj2;
                lna lnaVar = js0Var.a0;
                e eVar = lnaVar.a;
                if (view instanceof sqa) {
                    k97 messageObject = ((sqa) view).getMessageObject();
                    if (lnaVar.H.F1) {
                        if (lnaVar.c(messageObject)) {
                            lnaVar.g(messageObject);
                            break;
                        } else {
                            lnaVar.e(messageObject);
                            break;
                        }
                    } else {
                        dkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = js0Var.getContext();
                        int f1 = messageObject.f1();
                        idb idbVar = js0Var.a;
                        deb a = deb.a(js0Var.f);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                            i4 = ul.M(68.0f);
                        }
                        a.s += i4;
                        orCreateStoryViewer.G(context, f1, idbVar, a);
                        break;
                    }
                }
                break;
            case 8:
                bj1 bj1Var = (bj1) obj2;
                ArrayList arrayList = bj1Var.c;
                iwb iwbVar = bj1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    ig2 ig2Var = (ig2) arrayList.get(i);
                    bj1Var.a(ig2Var.a(), true);
                    if (view.getLeft() < ul.M(24.0f) + iwbVar.getPaddingLeft()) {
                        iwbVar.A0(-((ul.M(48.0f) + iwbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (iwbVar.getMeasuredWidth() - iwbVar.getPaddingRight()) - ul.M(24.0f)) {
                        iwbVar.A0(to9.f(48.0f, iwbVar.getMeasuredWidth() - iwbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    mkc mkcVar = bj1Var.r;
                    if (mkcVar != null) {
                        mkcVar.a(ig2Var.a());
                        break;
                    }
                }
                break;
            case 9:
                y82 y82Var = (y82) obj2;
                v82 v82Var = y82Var.O;
                b32 b32Var = y82Var.d;
                ie9 adapter = y82Var.L.getAdapter();
                w82 w82Var = y82Var.P;
                if (adapter == w82Var) {
                    ArrayList arrayList2 = w82Var.d;
                    int i10 = i - 1;
                    if (i10 >= 0 && i10 < arrayList2.size()) {
                        obj = arrayList2.get(i10);
                    }
                } else {
                    int S = v82Var.S(i);
                    int Q = v82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = v82Var.O(S, Q);
                    }
                }
                if (obj instanceof c89) {
                    if (uic.h(b32Var.N2).p()) {
                        c89 c89Var = (c89) obj;
                        xj.X(b32Var.N2, b32Var.k0(), c89Var.a(), new yy1((Object) y82Var, (Object) c89Var, (byte) 5));
                        break;
                    } else if (b32Var.k1 != null) {
                        new tr8(b32Var.k1, y82Var.getContext(), b32Var.N2, true, 31, false, null).show();
                        break;
                    }
                }
                break;
            case 10:
                hc2 hc2Var = (hc2) obj2;
                boolean z4 = hc2Var.s;
                if (hc2Var.getParentActivity() != null) {
                    ie9 adapter2 = hc2Var.b.getAdapter();
                    gc2 gc2Var = hc2Var.e;
                    if (adapter2 == gc2Var) {
                        chat = (TLRPC.Chat) gc2Var.d.get(i);
                    } else {
                        int i11 = hc2Var.H;
                        chat = (i < i11 || i >= hc2Var.I) ? null : (TLRPC.Chat) hc2Var.w.get(i - i11);
                    }
                    if (chat != null) {
                        if (!z4 || hc2Var.h.linked_chat_id != 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chat.id);
                            hc2Var.presentFragment(new gw1(bundle));
                            break;
                        } else {
                            hc2Var.f0(chat, true);
                            break;
                        }
                    } else if (i == hc2Var.G) {
                        if (!z4 || hc2Var.h.linked_chat_id != 0) {
                            if (!hc2Var.w.isEmpty()) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) hc2Var.w.get(0);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hc2Var.getParentActivity());
                                if (z4) {
                                    M0 = fg6.M0(2131751329, null);
                                    a0 = fg6.a0("DiscussionUnlinkChannelAlert", null, 2131751330, chat2.title);
                                } else {
                                    M0 = fg6.M0(2131751331, null);
                                    a0 = fg6.a0("DiscussionUnlinkGroupAlert", null, 2131751328, chat2.title);
                                }
                                alertDialog$Builder.a.S = M0;
                                alertDialog$Builder.a.U = ul.U2(a0);
                                alertDialog$Builder.j(fg6.M0(2131751332, null), new gf1((Object) hc2Var, (byte) 22));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                wd wdVar = alertDialog$Builder.a;
                                hc2Var.showDialog(wdVar);
                                TextView textView2 = (TextView) wdVar.f(-1);
                                if (textView2 != null) {
                                    qwb.X(textView2, svb.q7, null);
                                    break;
                                }
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{hc2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat3 = hc2Var.f;
                            if (chat3 != null) {
                                bundle2.putString("title", fg6.a0("GroupCreateDiscussionDefaultName", null, 2131749201, chat3.title));
                            }
                            gh5 gh5Var = new gh5(bundle2);
                            gh5Var.Z = new yb2(hc2Var);
                            hc2Var.presentFragment(gh5Var);
                            break;
                        }
                    }
                }
                break;
            case 11:
                ze2 ze2Var = (ze2) obj2;
                ArrayList arrayList3 = ze2Var.n;
                if (i > 2) {
                    ac0 ac0Var = (ac0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = ze2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = ze2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (contains) {
                        arrayList4.remove(str);
                        if (ze2Var.d.isEmpty()) {
                            ye2 ye2Var = ze2Var.h;
                            if (ye2Var != null) {
                                ye2Var.q(2, arrayList3.size() + 1);
                            }
                            ze2Var.a0(2, true);
                        }
                    } else {
                        arrayList4.add(str);
                    }
                    Switch r0 = ac0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    ii2 ii2Var = ac0Var.d;
                    if (ii2Var != null) {
                        ii2Var.a(z5, true);
                        break;
                    }
                }
                break;
            case 12:
                jg2 jg2Var = (jg2) obj2;
                ce9 ce9Var = jg2Var.r1;
                hg2 hg2Var = jg2Var.m1;
                if (hg2Var.d.get(i) != jg2Var.B1 && jg2Var.G1 == null) {
                    jg2Var.B1 = (ig2) hg2Var.d.get(i);
                    jg2Var.H0();
                    hg2Var.E(i);
                    jg2Var.b.postDelayed(new jg0(jg2Var, i, b3), 100L);
                    while (i4 < ce9Var.getChildCount()) {
                        uyb uybVar = (uyb) ce9Var.getChildAt(i4);
                        if (uybVar != view && (wubVar = uybVar.K) != null) {
                            ul.r(wubVar);
                            uybVar.K.run();
                        }
                        i4++;
                    }
                    if (!((ig2) hg2Var.d.get(i)).a.a) {
                        ((uyb) view).e();
                    }
                    jg2Var.P0(true);
                    break;
                }
                break;
            case 13:
                yh2 yh2Var = (yh2) obj2;
                yfc G = yh2Var.V1.G(i - 1);
                if (G != null) {
                    y51 y51Var = yh2Var.Q1;
                    if (!y51Var.h(G)) {
                        int i12 = G.d;
                        if (i12 == -1) {
                            yh2Var.W1 = true;
                            y51Var.h = true;
                            yh2Var.V1.O(true);
                            yh2Var.T0(true);
                            break;
                        } else {
                            int i13 = yh2.b2;
                            if (i12 == -2) {
                                yh2Var.W1 = false;
                                y51Var.h = false;
                                yh2Var.V1.O(true);
                                yh2Var.T0(true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                mkc mkcVar2 = ((zm2) obj2).c;
                if (mkcVar2 != null) {
                    mkcVar2.a((vm2) vm2.a().get(i));
                    break;
                }
                break;
            case 15:
                ep2 ep2Var = (ep2) obj2;
                int i14 = ep2Var.O1.G(i - 1).d;
                if (i14 == 151) {
                    ep2Var.U0(false);
                    break;
                } else if (i14 == 150) {
                    ep2Var.U0(true);
                    break;
                }
                break;
            case 16:
                py2 py2Var = (py2) obj2;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((sy2) view).d;
                ty2 ty2Var = py2Var.a;
                h73 reactionsWindow = ty2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    ncb.c(null, ty2Var.c0, ty2Var.z.getContext(), new ga2(py2Var, (byte) 12));
                    break;
                } else {
                    ry2 ry2Var = ty2Var.l;
                    if (ry2Var != null) {
                        ry2Var.s(stickerSetCovered2.set, TextUtils.join("", ty2Var.o));
                    }
                    ty2Var.d();
                    break;
                }
                break;
            case 17:
                m03 m03Var = (m03) obj2;
                if (m03Var.f && m03Var.e) {
                    z42 z42Var = m03Var.d;
                    ArrayList arrayList5 = z42Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (i03) z42Var.e.get(i);
                    }
                } else {
                    int S2 = m03Var.c.S(i);
                    int Q2 = m03Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = m03Var.c.O(S2, Q2);
                    }
                }
                if (i >= 0) {
                    m03Var.finishFragment();
                    if (O != null && (l03Var = m03Var.r) != null) {
                        l03Var.C(O);
                        break;
                    }
                }
                break;
            case 18:
                j33 j33Var = (j33) obj2;
                ce9 ce9Var2 = j33Var.j1;
                if (i > 3) {
                    j33Var.U1 = (TLRPC.Peer) j33Var.P1.get(i - 4);
                    if (view instanceof jh5) {
                        ((jh5) view).c(true, true);
                    }
                    for (int i15 = 0; i15 < ce9Var2.getChildCount(); i15++) {
                        View childAt = ce9Var2.getChildAt(i15);
                        if (childAt != view && (childAt instanceof jh5)) {
                            ((jh5) childAt).c(false, true);
                        }
                    }
                    break;
                }
                break;
            case 19:
                bb3 bb3Var = (bb3) obj2;
                ArrayList arrayList6 = bb3Var.l3;
                eb3 eb3Var = bb3Var.x3;
                if (!(view instanceof ua3) || i < 0 || i >= arrayList6.size()) {
                    if (view instanceof ksb) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eb3Var.getParentActivity());
                        alertDialog$Builder2.a.S = fg6.M0(2131745761, null);
                        alertDialog$Builder2.a.U = fg6.M0(2131745762, null);
                        alertDialog$Builder2.j(fg6.M0(2131745790, null), new xa3(bb3Var));
                        alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                        wd wdVar2 = alertDialog$Builder2.a;
                        eb3Var.showDialog(wdVar2);
                        TextView textView3 = (TextView) wdVar2.f(-1);
                        if (textView3 != null) {
                            qwb.X(textView3, svb.q7, null);
                            break;
                        }
                    }
                } else {
                    wa3 wa3Var = (wa3) arrayList6.get(i);
                    if (wa3Var != null) {
                        int i16 = wa3Var.h;
                        if (i16 >= 0) {
                            bb3Var.r3[i16] = !r2[i16];
                            bb3Var.K1(true);
                            break;
                        } else if (i16 == -2) {
                            eb3Var.presentFragment(new DataAutoDownloadActivity(bb3Var.h3 - 1));
                            break;
                        }
                    }
                }
                break;
            case 20:
                ((mk3) obj2).i((si3) view, false);
                break;
            case 21:
                wn3 wn3Var = (wn3) obj2;
                if (view instanceof ok5) {
                    ok5 ok5Var = (ok5) view;
                    if (ok5Var.F) {
                        gl3 gl3Var = wn3Var.V;
                        if (gl3Var != null) {
                            gl3Var.a.i5(ok5Var.getDialogId(), view);
                            break;
                        }
                    }
                }
                gl3 gl3Var2 = wn3Var.V;
                if (gl3Var2 != null) {
                    xl3 xl3Var = gl3Var2.a;
                    long longValue = ((Long) view.getTag()).longValue();
                    if (xl3Var.n2) {
                        if (xl3Var.H5(longValue)) {
                            if (xl3Var.K2.isEmpty()) {
                                xl3Var.j3(longValue, 0L, true, null);
                                break;
                            } else {
                                xl3Var.l3(longValue, xl3Var.z2(longValue, null));
                                xl3Var.y5();
                                aVar = ((e) xl3Var).actionBar;
                                aVar.s(true);
                                break;
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        if (ai3.D(longValue)) {
                            bundle3.putLong("user_id", longValue);
                        } else {
                            bundle3.putLong("chat_id", -longValue);
                        }
                        xl3Var.e3();
                        if (ul.Q1() && xl3Var.f0 != null) {
                            int i17 = 0;
                            while (true) {
                                wl3[] wl3VarArr = xl3Var.f0;
                                if (i17 < wl3VarArr.length) {
                                    ck3 ck3Var = wl3VarArr[i17].d;
                                    xl3Var.r2.a = longValue;
                                    ck3Var.s = longValue;
                                    i17++;
                                } else {
                                    int i18 = qh7.w5;
                                    xl3Var.G5(512, true);
                                }
                            }
                        }
                        if (xl3Var.p2 != null) {
                            if (xl3Var.getMessagesController().C(bundle3, xl3Var, null, null)) {
                                xl3Var.getNotificationCenter().k(4, new Object[0]);
                                xl3Var.presentFragment(new gw1(bundle3));
                                break;
                            }
                        } else if (xl3Var.getMessagesController().C(bundle3, xl3Var, null, null)) {
                            xl3Var.presentFragment(new gw1(bundle3));
                            break;
                        }
                    }
                }
                break;
            case 22:
                ry3 ry3Var = (ry3) obj2;
                iz3 iz3Var = ry3Var.r;
                Object E = ry3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                }
                ikc ikcVar = iz3Var.u1;
                if (ikcVar != null) {
                    ikcVar.g(botInlineResult, document, Boolean.TRUE);
                }
                iz3Var.dismiss();
                break;
            case 23:
                xy3 xy3Var = (xy3) obj2;
                iz3 iz3Var2 = xy3Var.s;
                wy3 wy3Var = xy3Var.c;
                if (i >= 0) {
                    xy3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = wy3Var.s;
                        ArrayList arrayList8 = wy3Var.w;
                        TLRPC.Document document2 = i < arrayList7.size() ? (TLRPC.Document) wy3Var.s.get(i) : null;
                        if (document2 == iz3Var2.k1) {
                            d51 d51Var = iz3Var2.v1;
                            if (d51Var != null) {
                                d51Var.run();
                            }
                            iz3Var2.dismiss();
                            break;
                        } else {
                            long longValue2 = i >= arrayList8.size() ? 0L : ((Long) arrayList8.get(i)).longValue();
                            if (document2 == null && (view instanceof my3) && (jmVar = ((my3) view).d) != null) {
                                document2 = jmVar.e;
                            }
                            if (document2 == null && longValue2 != 0) {
                                document2 = jm.e(iz3Var2.a, longValue2);
                            }
                            if (document2 != null) {
                                ikc ikcVar2 = iz3Var2.u1;
                                if (ikcVar2 != null) {
                                    ikcVar2.g(wy3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                                }
                                iz3Var2.dismiss();
                                break;
                            }
                        }
                    }
                }
                break;
            case 24:
                w44 w44Var = ((g34) obj2).G;
                int i19 = w44Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = w44Var.Z1;
                    ArrayList arrayList10 = yw6.d0(i19).t0[1];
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
                    yw6.d0(i19).f1(true, true);
                    t04 t04Var = new t04(eVar2, w44Var.getContext(), eVar2 == null ? w44Var.a2 : eVar2.getResourceProvider(), arrayList9);
                    if (i3 >= 0) {
                        t04Var.E1 = i3;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(t04Var);
                        break;
                    } else {
                        t04Var.show();
                        break;
                    }
                }
                break;
            case 25:
                w44 w44Var2 = ((o44) obj2).w;
                w44Var2.u1.g(new vdc(w44Var2.getContext(), new r24(w44Var2), w44Var2.y1, w44Var2.z1, w44Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), w44Var2.a2));
                break;
            case 26:
                ((rh4) obj2).f0(i, view);
                break;
            case 27:
                vi4 vi4Var = (vi4) obj2;
                if (vi4Var.getParentActivity() != null && (mi4Var = (mi4) vi4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = mi4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        break;
                    } else {
                        int i20 = mi4Var.a;
                        if (i20 == 1) {
                            ric ricVar = (ric) view;
                            vi4Var.B0(mi4Var, ricVar.getName(), ricVar.getCurrentObject(), mi4Var.g);
                            break;
                        } else if (i20 == 7) {
                            h24 h24Var = new h24(vi4Var, mi4Var, (byte) 27);
                            if (vi4Var.c.x.f) {
                                vi4Var.y0(h24Var, false);
                                break;
                            } else {
                                h24Var.run();
                                break;
                            }
                        } else if (i20 == 8 || (i20 == 4 && mi4Var.k == R.drawable.msg2_link2)) {
                            wg7 wg7Var = vi4Var.r;
                            by0 by0Var = by0.E;
                            if (!vi4Var.s || !vi4Var.c.x.f) {
                                if (!TextUtils.isEmpty(vi4Var.x) || !TextUtils.isEmpty(wg7Var.b)) {
                                    int i21 = vi4Var.E;
                                    int i22 = qh7.w5;
                                    if ((i21 & (-1537)) == 0 && vi4Var.H.isEmpty() && !vi4Var.G.isEmpty()) {
                                        vi4Var.y0(new wh4(vi4Var, (byte) 1), false);
                                        break;
                                    }
                                }
                                float f = -vi4Var.R;
                                vi4Var.R = f;
                                ul.C3(f, view, null);
                                by0Var.a();
                                if (TextUtils.isEmpty(vi4Var.x) && TextUtils.isEmpty(wg7Var.b)) {
                                    b0 = h41.b0(vi4Var);
                                    i2 = 2131750720;
                                } else {
                                    int i23 = vi4Var.E;
                                    int i24 = qh7.w5;
                                    if ((i23 & (-1537)) != 0) {
                                        if (vi4Var.H.isEmpty()) {
                                            b0 = h41.b0(vi4Var);
                                            i2 = 2131750718;
                                        } else {
                                            b0 = h41.b0(vi4Var);
                                            i2 = 2131750717;
                                        }
                                    } else if (vi4Var.G.isEmpty()) {
                                        b0 = h41.b0(vi4Var);
                                        i2 = 2131750721;
                                    } else {
                                        b0 = h41.b0(vi4Var);
                                        i2 = 2131750719;
                                    }
                                }
                                pvb.x(null, i2, b0, null);
                                break;
                            } else {
                                float f2 = -vi4Var.R;
                                vi4Var.R = f2;
                                ul.C3(f2, view, null);
                                by0Var.a();
                                vi4Var.w = true;
                                uk5 uk5Var = vi4Var.S;
                                if ((uk5Var == null || !uk5Var.W) && (vi4Var.fragmentView instanceof FrameLayout)) {
                                    uk5 uk5Var2 = new uk5(vi4Var.getParentActivity(), 1);
                                    uk5Var2.q(true);
                                    uk5Var2.d = 2300L;
                                    uk5Var2.U = true;
                                    uk5Var2.e = true;
                                    uk5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                    uk5Var2.v0 = -ul.M(10.0f);
                                    vi4Var.S = uk5Var2;
                                    uk5Var2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                                    uk5Var2.l(vi4Var.getBaseSimpleGlass().c);
                                    uk5Var2.u(fg6.M0(2131750733, null));
                                    uk5Var2.r0 = new ih(uk5Var2, b3);
                                    ((FrameLayout) vi4Var.fragmentView).addView(uk5Var2, n0f.e(-1, yt7.f2, 55));
                                    uk5Var2.y(vi4Var.c, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                ii4 ii4Var = (ii4) obj2;
                ArrayList arrayList11 = ii4Var.V1;
                int i25 = i - 1;
                if (i25 >= 0 && i25 < arrayList11.size()) {
                    mi4 mi4Var2 = (mi4) arrayList11.get(i25);
                    int i26 = mi4Var2.a;
                    if (i26 == 7) {
                        ii4Var.dismiss();
                        ii4Var.n1.presentFragment(new rh4(ii4Var.P1, mi4Var2.m));
                        break;
                    } else if (i26 == 8) {
                        ii4Var.T0();
                        break;
                    }
                }
                break;
        }
    }
}
