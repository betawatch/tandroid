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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u implements fa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fa9
    public final void d(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        byte b;
        jb0 jb0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        qbb qbbVar;
        uy2 uy2Var;
        a aVar;
        TLRPC.Document document;
        wl wlVar;
        TLRPC.StickerSet stickerSet2;
        hg4 hg4Var;
        e31 b0;
        int i2;
        byte b2 = this.a;
        byte b3 = 2;
        int i3 = -1;
        Object obj = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r13 = null;
        r13 = null;
        ry2 O = null;
        obj = null;
        int i4 = 0;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((b1) obj2).Q2.G(i - 1);
                break;
            case 1:
                ((f0) obj2).b2.G(i - 1);
                break;
            case 2:
                ((cc) obj2).G0(i);
                break;
            case 3:
                cs csVar = (cs) obj2;
                if (i >= 0 && i < csVar.h.size()) {
                    byte b4 = ((as) csVar.h.get(i)).d;
                    if (b4 == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = csVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((tob) view).setChecked(z);
                        csVar.c = true;
                        break;
                    } else if (b4 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = csVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((tob) view).setChecked(z2);
                        csVar.c = true;
                        break;
                    } else if (b4 == 7) {
                        if (!csVar.getUserConfig().p() && !csVar.getMessagesController().l4.U0.f && !csVar.d.archive_and_mute_new_noncontact_peers) {
                            o21 o21Var = new o21(csVar.getParentActivity(), csVar.getResourceProvider());
                            o21Var.b.setText(hl.O2(xd6.M0(2131743513, null), xrb.xj, 0, new c1(csVar, (byte) 18), null));
                            o21Var.b.setSingleLine(false);
                            o21Var.b.setPadding(0, hl.M(4.0f), 0, hl.M(4.0f));
                            o21Var.a.setImageResource(R.drawable.msg_settings_premium);
                            w21.g(csVar, o21Var, 3500).j();
                            int i5 = -csVar.e;
                            csVar.e = i5;
                            hl.B3(i5, view, null);
                            yw0.E.a();
                            break;
                        } else {
                            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = csVar.d;
                            boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                            globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                            ((tob) view).setChecked(z3);
                            csVar.c = true;
                            break;
                        }
                    }
                }
                break;
            case 4:
                hs hsVar = (hs) obj2;
                if (i >= hsVar.y && i < hsVar.E && hsVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) hsVar.h.get(i - hsVar.y);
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
                    p8b p8bVar = new p8b(hsVar.getParentActivity(), hsVar, inputStickerSet, null, null, null);
                    p8bVar.W1 = new fs(hsVar, view, stickerSetCovered);
                    hsVar.showDialog(p8bVar);
                    break;
                }
                break;
            case 5:
                ((bt9) obj2).b0(i);
                break;
            case 6:
                kb0 kb0Var = (kb0) obj2;
                jr jrVar = kb0Var.i3;
                ob0 ob0Var = kb0Var.k3;
                if (view instanceof lb0) {
                    lb0 lb0Var = (lb0) view;
                    if (!lb0Var.d) {
                        jb0 jb0Var2 = lb0Var.a;
                        kb0Var.h3 = jb0Var2.a;
                        ob0Var.a.b(jb0Var2, false);
                        if (jrVar != null) {
                            jrVar.f();
                        }
                        ob0Var.r0();
                        break;
                    }
                }
                if (kb0Var.h3 != 1 && (jb0Var = kb0Var.j3) != null) {
                    kb0Var.h3 = 1;
                    ob0Var.a.b(jb0Var, true);
                    if (jrVar != null) {
                        jrVar.f();
                    }
                    ob0Var.r0();
                    break;
                } else if (ob0Var.T == null) {
                    if (!ob0Var.a.w) {
                        ob0Var.k0(true, true, true);
                    }
                    jb0 jb0Var3 = ob0Var.a.h;
                    boolean[] zArr = {false};
                    hl.V2(ob0Var.getParentActivity(), ob0Var.getClassGuid());
                    ab0 ab0Var = new ab0(ob0Var, ob0Var.getParentActivity());
                    ob0Var.T = ab0Var;
                    ab0Var.J();
                    ob0Var.T.L0 = false;
                    ob0Var.h = true;
                    ob0Var.e.setBackground(new BitmapDrawable(ob0Var.getParentActivity().getResources(), hl.i2(12.0f, 10, ob0Var.fragmentView)));
                    ob0Var.h = false;
                    ob0Var.e.setVisibility(0);
                    ob0Var.e.setAlpha(0.0f);
                    ob0Var.f = true;
                    ob0Var.fragmentView.invalidate();
                    ob0Var.e.animate().setListener(new bb0(ob0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    ob0Var.Z = new jb0();
                    cb0 cb0Var = new cb0(ob0Var.getParentActivity(), false, new za0(ob0Var, b3));
                    jb0 jb0Var4 = ob0Var.a.h;
                    if (jb0Var4 != null) {
                        jb0 jb0Var5 = ob0Var.Z;
                        int i6 = jb0Var4.f;
                        jb0Var5.f = i6;
                        b = 3;
                        cb0Var.e(i6, 3);
                        jb0 jb0Var6 = ob0Var.Z;
                        int i7 = ob0Var.a.h.e;
                        jb0Var6.e = i7;
                        cb0Var.e(i7, 2);
                        jb0 jb0Var7 = ob0Var.Z;
                        int i8 = ob0Var.a.h.d;
                        jb0Var7.d = i8;
                        cb0Var.e(i8, 1);
                        jb0 jb0Var8 = ob0Var.Z;
                        int i9 = ob0Var.a.h.c;
                        jb0Var8.c = i9;
                        cb0Var.e(i9, 0);
                    } else {
                        b = 3;
                    }
                    jb0 jb0Var9 = ob0Var.Z;
                    if (jb0Var9.f != 0) {
                        b3 = 4;
                    } else if (jb0Var9.e != 0) {
                        b3 = b;
                    } else if (jb0Var9.d == 0) {
                        b3 = 1;
                    }
                    cb0Var.f(-1, 4, b3, false);
                    ob0Var.a.b(ob0Var.Z, true);
                    ob0Var.r0();
                    LinearLayout linearLayout = new LinearLayout(ob0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, hl.M(8.0f), 0, 0);
                    linearLayout.addView(cb0Var);
                    FrameLayout frameLayout = new FrameLayout(ob0Var.getParentActivity());
                    frameLayout.setBackground(prb.f(xrb.Fi, 8.0f));
                    TextView textView = new TextView(ob0Var.getParentActivity());
                    ls2.q(14.0f, 1, 2131745258, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(hl.o());
                    vsb.X(textView, xrb.Ji, null);
                    frameLayout.addView(textView, rwe.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, rwe.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(ob0Var, zArr, (byte) 22));
                    ab0 ab0Var2 = ob0Var.T;
                    ab0Var2.O = linearLayout;
                    ab0Var2.Q0 = true;
                    ab0Var2.p0 = false;
                    ab0Var2.show();
                    ob0Var.isLightStatusBar();
                    break;
                }
                break;
            case 7:
                gr0 gr0Var = (gr0) obj2;
                vja vjaVar = gr0Var.a0;
                e eVar = vjaVar.a;
                if (view instanceof cna) {
                    a77 messageObject = ((cna) view).getMessageObject();
                    if (vjaVar.H.F1) {
                        if (vjaVar.c(messageObject)) {
                            vjaVar.g(messageObject);
                            break;
                        } else {
                            vjaVar.e(messageObject);
                            break;
                        }
                    } else {
                        jgb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = gr0Var.getContext();
                        int e1 = messageObject.e1();
                        m9b m9bVar = gr0Var.a;
                        hab a = hab.a(gr0Var.f);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                            i4 = hl.M(68.0f);
                        }
                        a.s += i4;
                        orCreateStoryViewer.G(context, e1, m9bVar, a);
                        break;
                    }
                }
                break;
            case 8:
                wh1 wh1Var = (wh1) obj2;
                ArrayList arrayList = wh1Var.c;
                nsb nsbVar = wh1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    xe2 xe2Var = (xe2) arrayList.get(i);
                    wh1Var.a(xe2Var.a(), true);
                    if (view.getLeft() < hl.M(24.0f) + nsbVar.getPaddingLeft()) {
                        nsbVar.z0(-((hl.M(48.0f) + nsbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (nsbVar.getMeasuredWidth() - nsbVar.getPaddingRight()) - hl.M(24.0f)) {
                        nsbVar.z0(jl9.f(48.0f, nsbVar.getMeasuredWidth() - nsbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    ngc ngcVar = wh1Var.r;
                    if (ngcVar != null) {
                        ngcVar.a(xe2Var.a());
                        break;
                    }
                }
                break;
            case 9:
                m72 m72Var = (m72) obj2;
                j72 j72Var = m72Var.y;
                s12 s12Var = m72Var.b;
                xa9 adapter = m72Var.s.getAdapter();
                k72 k72Var = m72Var.E;
                if (adapter == k72Var) {
                    ArrayList arrayList2 = k72Var.d;
                    int i10 = i - 1;
                    if (i10 >= 0 && i10 < arrayList2.size()) {
                        obj = arrayList2.get(i10);
                    }
                } else {
                    int S = j72Var.S(i);
                    int Q = j72Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = j72Var.O(S, Q);
                    }
                }
                if (obj instanceof o49) {
                    if (wec.h(s12Var.G3).p()) {
                        o49 o49Var = (o49) obj;
                        jj.X(s12Var.G3, s12Var.W0(), o49Var.a(), new ux1((Object) m72Var, (Object) o49Var, (byte) 5));
                        break;
                    } else if (s12Var.Z1 != null) {
                        new io8(s12Var.Z1, m72Var.getContext(), s12Var.G3, true, 31, false, null).show();
                        break;
                    }
                }
                break;
            case 10:
                va2 va2Var = (va2) obj2;
                boolean z4 = va2Var.s;
                if (va2Var.getParentActivity() != null) {
                    xa9 adapter2 = va2Var.b.getAdapter();
                    ua2 ua2Var = va2Var.e;
                    if (adapter2 == ua2Var) {
                        chat = (TLRPC.Chat) ua2Var.d.get(i);
                    } else {
                        int i11 = va2Var.H;
                        chat = (i < i11 || i >= va2Var.I) ? null : (TLRPC.Chat) va2Var.w.get(i - i11);
                    }
                    if (chat != null) {
                        if (!z4 || va2Var.h.linked_chat_id != 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chat.id);
                            va2Var.presentFragment(new cv1(bundle));
                            break;
                        } else {
                            va2Var.e0(chat, true);
                            break;
                        }
                    } else if (i == va2Var.G) {
                        if (!z4 || va2Var.h.linked_chat_id != 0) {
                            if (!va2Var.w.isEmpty()) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) va2Var.w.get(0);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(va2Var.getParentActivity());
                                if (z4) {
                                    M0 = xd6.M0(2131751328, null);
                                    a0 = xd6.a0("DiscussionUnlinkChannelAlert", null, 2131751329, chat2.title);
                                } else {
                                    M0 = xd6.M0(2131751330, null);
                                    a0 = xd6.a0("DiscussionUnlinkGroupAlert", null, 2131751327, chat2.title);
                                }
                                alertDialog$Builder.a.S = M0;
                                alertDialog$Builder.a.U = hl.T2(a0);
                                alertDialog$Builder.j(xd6.M0(2131751331, null), new ce1((Object) va2Var, (byte) 22));
                                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                id idVar = alertDialog$Builder.a;
                                va2Var.showDialog(idVar);
                                TextView textView2 = (TextView) idVar.c(-1);
                                if (textView2 != null) {
                                    vsb.X(textView2, xrb.q7, null);
                                    break;
                                }
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{va2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat3 = va2Var.f;
                            if (chat3 != null) {
                                bundle2.putString("title", xd6.a0("GroupCreateDiscussionDefaultName", null, 2131749200, chat3.title));
                            }
                            ze5 ze5Var = new ze5(bundle2);
                            ze5Var.Z = new na2(va2Var);
                            va2Var.presentFragment(ze5Var);
                            break;
                        }
                    }
                }
                break;
            case 11:
                nd2 nd2Var = (nd2) obj2;
                ArrayList arrayList3 = nd2Var.n;
                if (i > 2) {
                    xa0 xa0Var = (xa0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = nd2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = nd2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (contains) {
                        arrayList4.remove(str);
                        if (nd2Var.d.isEmpty()) {
                            md2 md2Var = nd2Var.h;
                            if (md2Var != null) {
                                md2Var.q(2, arrayList3.size() + 1);
                            }
                            nd2Var.Z(2, true);
                        }
                    } else {
                        arrayList4.add(str);
                    }
                    Switch r0 = xa0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    yg2 yg2Var = xa0Var.d;
                    if (yg2Var != null) {
                        yg2Var.a(z5, true);
                        break;
                    }
                }
                break;
            case 12:
                ye2 ye2Var = (ye2) obj2;
                ra9 ra9Var = ye2Var.v1;
                we2 we2Var = ye2Var.q1;
                if (we2Var.d.get(i) != ye2Var.F1 && ye2Var.K1 == null) {
                    ye2Var.F1 = (xe2) we2Var.d.get(i);
                    ye2Var.N0();
                    we2Var.E(i);
                    ye2Var.b.postDelayed(new gf0(ye2Var, i, b3), 100L);
                    while (i4 < ra9Var.getChildCount()) {
                        xub xubVar = (xub) ra9Var.getChildAt(i4);
                        if (xubVar != view && (qbbVar = xubVar.K) != null) {
                            hl.r(qbbVar);
                            xubVar.K.run();
                        }
                        i4++;
                    }
                    if (!((xe2) we2Var.d.get(i)).a.a) {
                        ((xub) view).e();
                    }
                    ye2Var.V0(true);
                    break;
                }
                break;
            case 13:
                ng2 ng2Var = (ng2) obj2;
                acc G = ng2Var.Z1.G(i - 1);
                if (G != null) {
                    v41 v41Var = ng2Var.U1;
                    if (!v41Var.h(G)) {
                        int i12 = G.d;
                        if (i12 == -1) {
                            ng2Var.a2 = true;
                            v41Var.h = true;
                            ng2Var.Z1.O(true);
                            ng2Var.Z0(true);
                            break;
                        } else {
                            int i13 = ng2.f2;
                            if (i12 == -2) {
                                ng2Var.a2 = false;
                                v41Var.h = false;
                                ng2Var.Z1.O(true);
                                ng2Var.Z0(true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                ngc ngcVar2 = ((ol2) obj2).c;
                if (ngcVar2 != null) {
                    ngcVar2.a((kl2) kl2.a().get(i));
                    break;
                }
                break;
            case 15:
                un2 un2Var = (un2) obj2;
                int i14 = un2Var.S1.G(i - 1).d;
                if (i14 == 151) {
                    un2Var.a1(false);
                    break;
                } else if (i14 == 150) {
                    un2Var.a1(true);
                    break;
                }
                break;
            case 16:
                yw2 yw2Var = (yw2) obj2;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((bx2) view).d;
                cx2 cx2Var = yw2Var.a;
                p53 reactionsWindow = cx2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    u8b.c(null, cx2Var.c0, cx2Var.z.getContext(), new u82(yw2Var, (byte) 12));
                    break;
                } else {
                    ax2 ax2Var = cx2Var.l;
                    if (ax2Var != null) {
                        ax2Var.t(stickerSetCovered2.set, TextUtils.join("", cx2Var.o));
                    }
                    cx2Var.d();
                    break;
                }
                break;
            case 17:
                vy2 vy2Var = (vy2) obj2;
                if (vy2Var.f && vy2Var.e) {
                    r32 r32Var = vy2Var.d;
                    ArrayList arrayList5 = r32Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (ry2) r32Var.e.get(i);
                    }
                } else {
                    int S2 = vy2Var.c.S(i);
                    int Q2 = vy2Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = vy2Var.c.O(S2, Q2);
                    }
                }
                if (i >= 0) {
                    vy2Var.finishFragment();
                    if (O != null && (uy2Var = vy2Var.r) != null) {
                        uy2Var.v(O);
                        break;
                    }
                }
                break;
            case 18:
                r13 r13Var = (r13) obj2;
                ra9 ra9Var2 = r13Var.n1;
                if (i > 3) {
                    r13Var.Y1 = (TLRPC.Peer) r13Var.T1.get(i - 4);
                    if (view instanceof df5) {
                        ((df5) view).c(true, true);
                    }
                    for (int i15 = 0; i15 < ra9Var2.getChildCount(); i15++) {
                        View childAt = ra9Var2.getChildAt(i15);
                        if (childAt != view && (childAt instanceof df5)) {
                            ((df5) childAt).c(false, true);
                        }
                    }
                    break;
                }
                break;
            case 19:
                j93 j93Var = (j93) obj2;
                ArrayList arrayList6 = j93Var.k3;
                m93 m93Var = j93Var.w3;
                if (!(view instanceof c93) || i < 0 || i >= arrayList6.size()) {
                    if (view instanceof pob) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(m93Var.getParentActivity());
                        alertDialog$Builder2.a.S = xd6.M0(2131745808, null);
                        alertDialog$Builder2.a.U = xd6.M0(2131745809, null);
                        alertDialog$Builder2.j(xd6.M0(2131745837, null), new f93(j93Var));
                        alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                        id idVar2 = alertDialog$Builder2.a;
                        m93Var.showDialog(idVar2);
                        TextView textView3 = (TextView) idVar2.c(-1);
                        if (textView3 != null) {
                            vsb.X(textView3, xrb.q7, null);
                            break;
                        }
                    }
                } else {
                    e93 e93Var = (e93) arrayList6.get(i);
                    if (e93Var != null) {
                        int i16 = e93Var.h;
                        if (i16 >= 0) {
                            j93Var.q3[i16] = !r2[i16];
                            j93Var.G1(true);
                            break;
                        } else if (i16 == -2) {
                            m93Var.presentFragment(new DataAutoDownloadActivity(j93Var.g3 - 1));
                            break;
                        }
                    }
                }
                break;
            case 20:
                ((ui3) obj2).i((ah3) view, false);
                break;
            case 21:
                fm3 fm3Var = (fm3) obj2;
                if (view instanceof hi5) {
                    hi5 hi5Var = (hi5) view;
                    if (hi5Var.F) {
                        oj3 oj3Var = fm3Var.V;
                        if (oj3Var != null) {
                            oj3Var.a.h5(hi5Var.getDialogId(), view);
                            break;
                        }
                    }
                }
                oj3 oj3Var2 = fm3Var.V;
                if (oj3Var2 != null) {
                    gk3 gk3Var = oj3Var2.a;
                    long longValue = ((Long) view.getTag()).longValue();
                    if (gk3Var.n2) {
                        if (gk3Var.G5(longValue)) {
                            if (gk3Var.K2.isEmpty()) {
                                gk3Var.j3(longValue, 0L, true, null);
                                break;
                            } else {
                                gk3Var.l3(longValue, gk3Var.z2(longValue, null));
                                gk3Var.x5();
                                aVar = ((e) gk3Var).actionBar;
                                aVar.o(true);
                                break;
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        if (ig3.D(longValue)) {
                            bundle3.putLong("user_id", longValue);
                        } else {
                            bundle3.putLong("chat_id", -longValue);
                        }
                        gk3Var.e3();
                        if (hl.P1() && gk3Var.f0 != null) {
                            int i17 = 0;
                            while (true) {
                                fk3[] fk3VarArr = gk3Var.f0;
                                if (i17 < fk3VarArr.length) {
                                    ki3 ki3Var = fk3VarArr[i17].d;
                                    gk3Var.r2.a = longValue;
                                    ki3Var.s = longValue;
                                    i17++;
                                } else {
                                    int i18 = ef7.s5;
                                    gk3Var.F5(512, true);
                                }
                            }
                        }
                        if (gk3Var.p2 != null) {
                            if (gk3Var.getMessagesController().C(bundle3, gk3Var, null, null)) {
                                gk3Var.getNotificationCenter().k(4, new Object[0]);
                                gk3Var.presentFragment(new cv1(bundle3));
                                break;
                            }
                        } else if (gk3Var.getMessagesController().C(bundle3, gk3Var, null, null)) {
                            gk3Var.presentFragment(new cv1(bundle3));
                            break;
                        }
                    }
                }
                break;
            case 22:
                tw3 tw3Var = (tw3) obj2;
                lx3 lx3Var = tw3Var.r;
                Object E = tw3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                }
                jgc jgcVar = lx3Var.y1;
                if (jgcVar != null) {
                    jgcVar.g(botInlineResult, document, Boolean.TRUE);
                }
                lx3Var.dismiss();
                break;
            case 23:
                ax3 ax3Var = (ax3) obj2;
                lx3 lx3Var2 = ax3Var.s;
                zw3 zw3Var = ax3Var.c;
                if (i >= 0) {
                    ax3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = zw3Var.s;
                        ArrayList arrayList8 = zw3Var.w;
                        TLRPC.Document document2 = i < arrayList7.size() ? (TLRPC.Document) zw3Var.s.get(i) : null;
                        if (document2 == lx3Var2.o1) {
                            a41 a41Var = lx3Var2.z1;
                            if (a41Var != null) {
                                a41Var.run();
                            }
                            lx3Var2.dismiss();
                            break;
                        } else {
                            long longValue2 = i >= arrayList8.size() ? 0L : ((Long) arrayList8.get(i)).longValue();
                            if (document2 == null && (view instanceof ow3) && (wlVar = ((ow3) view).d) != null) {
                                document2 = wlVar.e;
                            }
                            if (document2 == null && longValue2 != 0) {
                                document2 = wl.e(lx3Var2.a, longValue2);
                            }
                            if (document2 != null) {
                                jgc jgcVar2 = lx3Var2.y1;
                                if (jgcVar2 != null) {
                                    jgcVar2.g(zw3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                                }
                                lx3Var2.dismiss();
                                break;
                            }
                        }
                    }
                }
                break;
            case 24:
                a34 a34Var = ((k14) obj2).G;
                int i19 = a34Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = a34Var.Z1;
                    ArrayList arrayList10 = qu6.d0(i19).t0[1];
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
                    qu6.d0(i19).f1(true, true);
                    xy3 xy3Var = new xy3(eVar2, a34Var.getContext(), eVar2 == null ? a34Var.a2 : eVar2.getResourceProvider(), arrayList9);
                    if (i3 >= 0) {
                        xy3Var.I1 = i3;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(xy3Var);
                        break;
                    } else {
                        xy3Var.show();
                        break;
                    }
                }
                break;
            case 25:
                a34 a34Var2 = ((s24) obj2).w;
                a34Var2.u1.g(new aac(a34Var2.getContext(), new v04(a34Var2), a34Var2.y1, a34Var2.z1, a34Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), a34Var2.a2));
                break;
            case 26:
                ((mf4) obj2).e0(i, view);
                break;
            case 27:
                qg4 qg4Var = (qg4) obj2;
                if (qg4Var.getParentActivity() != null && (hg4Var = (hg4) qg4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = hg4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        break;
                    } else {
                        int i20 = hg4Var.a;
                        if (i20 == 1) {
                            tec tecVar = (tec) view;
                            qg4Var.A0(hg4Var, tecVar.getName(), tecVar.getCurrentObject(), hg4Var.g);
                            break;
                        } else if (i20 == 7) {
                            hy3 hy3Var = new hy3(qg4Var, hg4Var, (byte) 26);
                            if (qg4Var.c.x.f) {
                                qg4Var.x0(hy3Var, false);
                                break;
                            } else {
                                hy3Var.run();
                                break;
                            }
                        } else if (i20 == 8 || (i20 == 4 && hg4Var.k == R.drawable.msg2_link2)) {
                            ke7 ke7Var = qg4Var.r;
                            yw0 yw0Var = yw0.E;
                            if (!qg4Var.s || !qg4Var.c.x.f) {
                                if (!TextUtils.isEmpty(qg4Var.x) || !TextUtils.isEmpty(ke7Var.b)) {
                                    int i21 = qg4Var.E;
                                    int i22 = ef7.s5;
                                    if ((i21 & (-1537)) == 0 && qg4Var.H.isEmpty() && !qg4Var.G.isEmpty()) {
                                        qg4Var.x0(new rf4(qg4Var, (byte) 1), false);
                                        break;
                                    }
                                }
                                float f = -qg4Var.R;
                                qg4Var.R = f;
                                hl.B3(f, view, null);
                                yw0Var.a();
                                if (TextUtils.isEmpty(qg4Var.x) && TextUtils.isEmpty(ke7Var.b)) {
                                    b0 = e31.b0(qg4Var);
                                    i2 = 2131750719;
                                } else {
                                    int i23 = qg4Var.E;
                                    int i24 = ef7.s5;
                                    if ((i23 & (-1537)) != 0) {
                                        if (qg4Var.H.isEmpty()) {
                                            b0 = e31.b0(qg4Var);
                                            i2 = 2131750717;
                                        } else {
                                            b0 = e31.b0(qg4Var);
                                            i2 = 2131750716;
                                        }
                                    } else if (qg4Var.G.isEmpty()) {
                                        b0 = e31.b0(qg4Var);
                                        i2 = 2131750720;
                                    } else {
                                        b0 = e31.b0(qg4Var);
                                        i2 = 2131750718;
                                    }
                                }
                                irb.y(null, i2, b0, null);
                                break;
                            } else {
                                float f2 = -qg4Var.R;
                                qg4Var.R = f2;
                                hl.B3(f2, view, null);
                                yw0Var.a();
                                qg4Var.w = true;
                                ni5 ni5Var = qg4Var.S;
                                if ((ni5Var == null || !ni5Var.W) && (qg4Var.fragmentView instanceof FrameLayout)) {
                                    ni5 ni5Var2 = new ni5(qg4Var.getParentActivity(), 1);
                                    ni5Var2.q(true);
                                    ni5Var2.d = 2300L;
                                    ni5Var2.U = true;
                                    ni5Var2.e = true;
                                    ni5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                    ni5Var2.v0 = -hl.M(10.0f);
                                    qg4Var.S = ni5Var2;
                                    ni5Var2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
                                    ni5Var2.l(qg4Var.getBaseSimpleGlass().c);
                                    ni5Var2.u(xd6.M0(2131750732, null));
                                    ni5Var2.r0 = new ug(ni5Var2, b3);
                                    ((FrameLayout) qg4Var.fragmentView).addView(ni5Var2, rwe.e(-1, lq7.f2, 55));
                                    ni5Var2.y(qg4Var.c, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                dg4 dg4Var = (dg4) obj2;
                ArrayList arrayList11 = dg4Var.Z1;
                int i25 = i - 1;
                if (i25 >= 0 && i25 < arrayList11.size()) {
                    hg4 hg4Var2 = (hg4) arrayList11.get(i25);
                    int i26 = hg4Var2.a;
                    if (i26 == 7) {
                        dg4Var.dismiss();
                        dg4Var.r1.presentFragment(new mf4(dg4Var.T1, hg4Var2.m));
                        break;
                    } else if (i26 == 8) {
                        dg4Var.Z0();
                        break;
                    }
                }
                break;
        }
    }
}
