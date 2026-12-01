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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u implements hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hb9
    public final void c(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        byte b;
        tb0 tb0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        ubb ubbVar;
        nz2 nz2Var;
        a aVar;
        TLRPC.Document document;
        vl vlVar;
        TLRPC.StickerSet stickerSet2;
        ch4 ch4Var;
        p31 b0;
        int i2;
        byte b2 = this.a;
        byte b3 = 2;
        int i3 = -1;
        Object obj = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r11 = null;
        r11 = null;
        kz2 O = null;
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
                ((bc) obj2).G0(i);
                break;
            case 3:
                bs bsVar = (bs) obj2;
                if (i >= 0 && i < bsVar.h.size()) {
                    byte b4 = ((zr) bsVar.h.get(i)).d;
                    if (b4 == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = bsVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((zpb) view).setChecked(z);
                        bsVar.c = true;
                        break;
                    } else if (b4 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = bsVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((zpb) view).setChecked(z2);
                        bsVar.c = true;
                        break;
                    } else if (b4 == 7) {
                        if (!bsVar.getUserConfig().p() && !bsVar.getMessagesController().l4.U0.f && !bsVar.d.archive_and_mute_new_noncontact_peers) {
                            z21 z21Var = new z21(bsVar.getParentActivity(), bsVar.getResourceProvider());
                            z21Var.b.setText(gl.O2(ve6.M0(2131743513, null), ctb.xj, 0, new c1(bsVar, (byte) 18), null));
                            z21Var.b.setSingleLine(false);
                            z21Var.b.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
                            z21Var.a.setImageResource(R.drawable.msg_settings_premium);
                            h31.g(bsVar, z21Var, 3500).j();
                            int i5 = -bsVar.e;
                            bsVar.e = i5;
                            gl.B3(i5, view, null);
                            jx0.E.a();
                            break;
                        } else {
                            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = bsVar.d;
                            boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                            globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                            ((zpb) view).setChecked(z3);
                            bsVar.c = true;
                            break;
                        }
                    }
                }
                break;
            case 4:
                gs gsVar = (gs) obj2;
                if (i >= gsVar.y && i < gsVar.E && gsVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) gsVar.h.get(i - gsVar.y);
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
                    t9b t9bVar = new t9b(gsVar.getParentActivity(), gsVar, inputStickerSet, null, null, null);
                    t9bVar.S1 = new es(gsVar, view, stickerSetCovered);
                    gsVar.showDialog(t9bVar);
                    break;
                }
                break;
            case 5:
                ((du9) obj2).b0(i);
                break;
            case 6:
                ub0 ub0Var = (ub0) obj2;
                ir irVar = ub0Var.i3;
                yb0 yb0Var = ub0Var.k3;
                if (view instanceof vb0) {
                    vb0 vb0Var = (vb0) view;
                    if (!vb0Var.d) {
                        tb0 tb0Var2 = vb0Var.a;
                        ub0Var.h3 = tb0Var2.a;
                        yb0Var.a.b(tb0Var2, false);
                        if (irVar != null) {
                            irVar.f();
                        }
                        yb0Var.r0();
                        break;
                    }
                }
                if (ub0Var.h3 != 1 && (tb0Var = ub0Var.j3) != null) {
                    ub0Var.h3 = 1;
                    yb0Var.a.b(tb0Var, true);
                    if (irVar != null) {
                        irVar.f();
                    }
                    yb0Var.r0();
                    break;
                } else if (yb0Var.T == null) {
                    if (!yb0Var.a.w) {
                        yb0Var.k0(true, true, true);
                    }
                    tb0 tb0Var3 = yb0Var.a.h;
                    boolean[] zArr = {false};
                    gl.V2(yb0Var.getParentActivity(), yb0Var.getClassGuid());
                    kb0 kb0Var = new kb0(yb0Var, yb0Var.getParentActivity());
                    yb0Var.T = kb0Var;
                    kb0Var.G();
                    yb0Var.T.J0 = false;
                    yb0Var.h = true;
                    yb0Var.e.setBackground(new BitmapDrawable(yb0Var.getParentActivity().getResources(), gl.i2(12.0f, 10, yb0Var.fragmentView)));
                    yb0Var.h = false;
                    yb0Var.e.setVisibility(0);
                    yb0Var.e.setAlpha(0.0f);
                    yb0Var.f = true;
                    yb0Var.fragmentView.invalidate();
                    yb0Var.e.animate().setListener(new lb0(yb0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    yb0Var.Z = new tb0();
                    mb0 mb0Var = new mb0(yb0Var.getParentActivity(), false, new jb0(yb0Var, b3));
                    tb0 tb0Var4 = yb0Var.a.h;
                    if (tb0Var4 != null) {
                        tb0 tb0Var5 = yb0Var.Z;
                        int i6 = tb0Var4.f;
                        tb0Var5.f = i6;
                        b = 3;
                        mb0Var.e(i6, 3);
                        tb0 tb0Var6 = yb0Var.Z;
                        int i7 = yb0Var.a.h.e;
                        tb0Var6.e = i7;
                        mb0Var.e(i7, 2);
                        tb0 tb0Var7 = yb0Var.Z;
                        int i8 = yb0Var.a.h.d;
                        tb0Var7.d = i8;
                        mb0Var.e(i8, 1);
                        tb0 tb0Var8 = yb0Var.Z;
                        int i9 = yb0Var.a.h.c;
                        tb0Var8.c = i9;
                        mb0Var.e(i9, 0);
                    } else {
                        b = 3;
                    }
                    tb0 tb0Var9 = yb0Var.Z;
                    if (tb0Var9.f != 0) {
                        b3 = 4;
                    } else if (tb0Var9.e != 0) {
                        b3 = b;
                    } else if (tb0Var9.d == 0) {
                        b3 = 1;
                    }
                    mb0Var.f(-1, 4, b3, false);
                    yb0Var.a.b(yb0Var.Z, true);
                    yb0Var.r0();
                    LinearLayout linearLayout = new LinearLayout(yb0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, gl.M(8.0f), 0, 0);
                    linearLayout.addView(mb0Var);
                    FrameLayout frameLayout = new FrameLayout(yb0Var.getParentActivity());
                    frameLayout.setBackground(usb.f(ctb.Fi, 8.0f));
                    TextView textView = new TextView(yb0Var.getParentActivity());
                    et2.q(14.0f, 1, 2131745258, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(gl.o());
                    aub.X(textView, ctb.Ji, null);
                    frameLayout.addView(textView, uxe.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, uxe.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(yb0Var, zArr, (byte) 22));
                    kb0 kb0Var2 = yb0Var.T;
                    kb0Var2.N = linearLayout;
                    kb0Var2.O0 = true;
                    kb0Var2.n0 = false;
                    kb0Var2.show();
                    yb0Var.isLightStatusBar();
                    break;
                }
                break;
            case 7:
                rr0 rr0Var = (rr0) obj2;
                ala alaVar = rr0Var.a0;
                e eVar = alaVar.a;
                if (view instanceof ioa) {
                    a87 messageObject = ((ioa) view).getMessageObject();
                    if (alaVar.H.F1) {
                        if (alaVar.c(messageObject)) {
                            alaVar.g(messageObject);
                            break;
                        } else {
                            alaVar.e(messageObject);
                            break;
                        }
                    } else {
                        nhb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = rr0Var.getContext();
                        int e1 = messageObject.e1();
                        qab qabVar = rr0Var.a;
                        lbb a = lbb.a(rr0Var.f);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                            i4 = gl.M(68.0f);
                        }
                        a.s += i4;
                        orCreateStoryViewer.G(context, e1, qabVar, a);
                        break;
                    }
                }
                break;
            case 8:
                ii1 ii1Var = (ii1) obj2;
                ArrayList arrayList = ii1Var.c;
                stb stbVar = ii1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    qf2 qf2Var = (qf2) arrayList.get(i);
                    ii1Var.a(qf2Var.a(), true);
                    if (view.getLeft() < gl.M(24.0f) + stbVar.getPaddingLeft()) {
                        stbVar.A0(-((gl.M(48.0f) + stbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (stbVar.getMeasuredWidth() - stbVar.getPaddingRight()) - gl.M(24.0f)) {
                        stbVar.A0(mm9.f(48.0f, stbVar.getMeasuredWidth() - stbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    shc shcVar = ii1Var.r;
                    if (shcVar != null) {
                        shcVar.a(qf2Var.a());
                        break;
                    }
                }
                break;
            case 9:
                g82 g82Var = (g82) obj2;
                d82 d82Var = g82Var.O;
                j22 j22Var = g82Var.d;
                bc9 adapter = g82Var.L.getAdapter();
                e82 e82Var = g82Var.P;
                if (adapter == e82Var) {
                    ArrayList arrayList2 = e82Var.d;
                    int i10 = i - 1;
                    if (i10 >= 0 && i10 < arrayList2.size()) {
                        obj = arrayList2.get(i10);
                    }
                } else {
                    int S = d82Var.S(i);
                    int Q = d82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = d82Var.O(S, Q);
                    }
                }
                if (obj instanceof q59) {
                    if (bgc.h(j22Var.N2).p()) {
                        q59 q59Var = (q59) obj;
                        ij.X(j22Var.N2, j22Var.k0(), q59Var.a(), new gy1((Object) g82Var, (Object) q59Var, (byte) 5));
                        break;
                    } else if (j22Var.k1 != null) {
                        new np8(j22Var.k1, g82Var.getContext(), j22Var.N2, true, 31, false, null).show();
                        break;
                    }
                }
                break;
            case 10:
                pb2 pb2Var = (pb2) obj2;
                boolean z4 = pb2Var.s;
                if (pb2Var.getParentActivity() != null) {
                    bc9 adapter2 = pb2Var.b.getAdapter();
                    ob2 ob2Var = pb2Var.e;
                    if (adapter2 == ob2Var) {
                        chat = (TLRPC.Chat) ob2Var.d.get(i);
                    } else {
                        int i11 = pb2Var.H;
                        chat = (i < i11 || i >= pb2Var.I) ? null : (TLRPC.Chat) pb2Var.w.get(i - i11);
                    }
                    if (chat != null) {
                        if (!z4 || pb2Var.h.linked_chat_id != 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chat.id);
                            pb2Var.presentFragment(new ov1(bundle));
                            break;
                        } else {
                            pb2Var.e0(chat, true);
                            break;
                        }
                    } else if (i == pb2Var.G) {
                        if (!z4 || pb2Var.h.linked_chat_id != 0) {
                            if (!pb2Var.w.isEmpty()) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) pb2Var.w.get(0);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pb2Var.getParentActivity());
                                if (z4) {
                                    M0 = ve6.M0(2131751328, null);
                                    a0 = ve6.a0("DiscussionUnlinkChannelAlert", null, 2131751329, chat2.title);
                                } else {
                                    M0 = ve6.M0(2131751330, null);
                                    a0 = ve6.a0("DiscussionUnlinkGroupAlert", null, 2131751327, chat2.title);
                                }
                                alertDialog$Builder.a.S = M0;
                                alertDialog$Builder.a.U = gl.T2(a0);
                                alertDialog$Builder.j(ve6.M0(2131751331, null), new fe1((Object) pb2Var, (byte) 23));
                                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                hd hdVar = alertDialog$Builder.a;
                                pb2Var.showDialog(hdVar);
                                TextView textView2 = (TextView) hdVar.c(-1);
                                if (textView2 != null) {
                                    aub.X(textView2, ctb.q7, null);
                                    break;
                                }
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{pb2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat3 = pb2Var.f;
                            if (chat3 != null) {
                                bundle2.putString("title", ve6.a0("GroupCreateDiscussionDefaultName", null, 2131749200, chat3.title));
                            }
                            yf5 yf5Var = new yf5(bundle2);
                            yf5Var.Z = new gb2(pb2Var);
                            pb2Var.presentFragment(yf5Var);
                            break;
                        }
                    }
                }
                break;
            case 11:
                he2 he2Var = (he2) obj2;
                ArrayList arrayList3 = he2Var.n;
                if (i > 2) {
                    hb0 hb0Var = (hb0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = he2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = he2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (contains) {
                        arrayList4.remove(str);
                        if (he2Var.d.isEmpty()) {
                            ge2 ge2Var = he2Var.h;
                            if (ge2Var != null) {
                                ge2Var.q(2, arrayList3.size() + 1);
                            }
                            he2Var.Z(2, true);
                        }
                    } else {
                        arrayList4.add(str);
                    }
                    Switch r0 = hb0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    qh2 qh2Var = hb0Var.d;
                    if (qh2Var != null) {
                        qh2Var.a(z5, true);
                        break;
                    }
                }
                break;
            case 12:
                rf2 rf2Var = (rf2) obj2;
                tb9 tb9Var = rf2Var.r1;
                pf2 pf2Var = rf2Var.m1;
                if (pf2Var.d.get(i) != rf2Var.B1 && rf2Var.G1 == null) {
                    rf2Var.B1 = (qf2) pf2Var.d.get(i);
                    rf2Var.H0();
                    pf2Var.E(i);
                    rf2Var.b.postDelayed(new qf0(rf2Var, i, b3), 100L);
                    while (i4 < tb9Var.getChildCount()) {
                        cwb cwbVar = (cwb) tb9Var.getChildAt(i4);
                        if (cwbVar != view && (ubbVar = cwbVar.K) != null) {
                            gl.r(ubbVar);
                            cwbVar.K.run();
                        }
                        i4++;
                    }
                    if (!((qf2) pf2Var.d.get(i)).a.a) {
                        ((cwb) view).e();
                    }
                    rf2Var.P0(true);
                    break;
                }
                break;
            case 13:
                gh2 gh2Var = (gh2) obj2;
                fdc G = gh2Var.V1.G(i - 1);
                if (G != null) {
                    g51 g51Var = gh2Var.Q1;
                    if (!g51Var.h(G)) {
                        int i12 = G.d;
                        if (i12 == -1) {
                            gh2Var.W1 = true;
                            g51Var.h = true;
                            gh2Var.V1.O(true);
                            gh2Var.T0(true);
                            break;
                        } else {
                            int i13 = gh2.b2;
                            if (i12 == -2) {
                                gh2Var.W1 = false;
                                g51Var.h = false;
                                gh2Var.V1.O(true);
                                gh2Var.T0(true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                shc shcVar2 = ((hm2) obj2).c;
                if (shcVar2 != null) {
                    shcVar2.a((dm2) dm2.a().get(i));
                    break;
                }
                break;
            case 15:
                mo2 mo2Var = (mo2) obj2;
                int i14 = mo2Var.O1.G(i - 1).d;
                if (i14 == 151) {
                    mo2Var.U0(false);
                    break;
                } else if (i14 == 150) {
                    mo2Var.U0(true);
                    break;
                }
                break;
            case 16:
                rx2 rx2Var = (rx2) obj2;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((ux2) view).d;
                vx2 vx2Var = rx2Var.a;
                k63 reactionsWindow = vx2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    y9b.c(null, vx2Var.c0, vx2Var.z.getContext(), new o92(rx2Var, (byte) 12));
                    break;
                } else {
                    tx2 tx2Var = vx2Var.l;
                    if (tx2Var != null) {
                        tx2Var.s(stickerSetCovered2.set, TextUtils.join("", vx2Var.o));
                    }
                    vx2Var.d();
                    break;
                }
                break;
            case 17:
                oz2 oz2Var = (oz2) obj2;
                if (oz2Var.f && oz2Var.e) {
                    h42 h42Var = oz2Var.d;
                    ArrayList arrayList5 = h42Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (kz2) h42Var.e.get(i);
                    }
                } else {
                    int S2 = oz2Var.c.S(i);
                    int Q2 = oz2Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = oz2Var.c.O(S2, Q2);
                    }
                }
                if (i >= 0) {
                    oz2Var.finishFragment();
                    if (O != null && (nz2Var = oz2Var.r) != null) {
                        nz2Var.l(O);
                        break;
                    }
                }
                break;
            case 18:
                l23 l23Var = (l23) obj2;
                tb9 tb9Var2 = l23Var.j1;
                if (i > 3) {
                    l23Var.U1 = (TLRPC.Peer) l23Var.P1.get(i - 4);
                    if (view instanceof bg5) {
                        ((bg5) view).c(true, true);
                    }
                    for (int i15 = 0; i15 < tb9Var2.getChildCount(); i15++) {
                        View childAt = tb9Var2.getChildAt(i15);
                        if (childAt != view && (childAt instanceof bg5)) {
                            ((bg5) childAt).c(false, true);
                        }
                    }
                    break;
                }
                break;
            case 19:
                da3 da3Var = (da3) obj2;
                ArrayList arrayList6 = da3Var.k3;
                ga3 ga3Var = da3Var.w3;
                if (!(view instanceof w93) || i < 0 || i >= arrayList6.size()) {
                    if (view instanceof vpb) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ga3Var.getParentActivity());
                        alertDialog$Builder2.a.S = ve6.M0(2131745808, null);
                        alertDialog$Builder2.a.U = ve6.M0(2131745809, null);
                        alertDialog$Builder2.j(ve6.M0(2131745837, null), new z93(da3Var));
                        alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                        hd hdVar2 = alertDialog$Builder2.a;
                        ga3Var.showDialog(hdVar2);
                        TextView textView3 = (TextView) hdVar2.c(-1);
                        if (textView3 != null) {
                            aub.X(textView3, ctb.q7, null);
                            break;
                        }
                    }
                } else {
                    y93 y93Var = (y93) arrayList6.get(i);
                    if (y93Var != null) {
                        int i16 = y93Var.h;
                        if (i16 >= 0) {
                            da3Var.q3[i16] = !r2[i16];
                            da3Var.J1(true);
                            break;
                        } else if (i16 == -2) {
                            ga3Var.presentFragment(new DataAutoDownloadActivity(da3Var.g3 - 1));
                            break;
                        }
                    }
                }
                break;
            case 20:
                ((nj3) obj2).i((th3) view, false);
                break;
            case 21:
                ym3 ym3Var = (ym3) obj2;
                if (view instanceof fj5) {
                    fj5 fj5Var = (fj5) view;
                    if (fj5Var.F) {
                        hk3 hk3Var = ym3Var.V;
                        if (hk3Var != null) {
                            hk3Var.a.h5(fj5Var.getDialogId(), view);
                            break;
                        }
                    }
                }
                hk3 hk3Var2 = ym3Var.V;
                if (hk3Var2 != null) {
                    yk3 yk3Var = hk3Var2.a;
                    long longValue = ((Long) view.getTag()).longValue();
                    if (yk3Var.n2) {
                        if (yk3Var.G5(longValue)) {
                            if (yk3Var.K2.isEmpty()) {
                                yk3Var.j3(longValue, 0L, true, null);
                                break;
                            } else {
                                yk3Var.l3(longValue, yk3Var.z2(longValue, null));
                                yk3Var.x5();
                                aVar = ((e) yk3Var).actionBar;
                                aVar.r(true);
                                break;
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        if (bh3.D(longValue)) {
                            bundle3.putLong("user_id", longValue);
                        } else {
                            bundle3.putLong("chat_id", -longValue);
                        }
                        yk3Var.e3();
                        if (gl.P1() && yk3Var.f0 != null) {
                            int i17 = 0;
                            while (true) {
                                xk3[] xk3VarArr = yk3Var.f0;
                                if (i17 < xk3VarArr.length) {
                                    dj3 dj3Var = xk3VarArr[i17].d;
                                    yk3Var.r2.a = longValue;
                                    dj3Var.s = longValue;
                                    i17++;
                                } else {
                                    int i18 = fg7.s5;
                                    yk3Var.F5(512, true);
                                }
                            }
                        }
                        if (yk3Var.p2 != null) {
                            if (yk3Var.getMessagesController().C(bundle3, yk3Var, null, null)) {
                                yk3Var.getNotificationCenter().k(4, new Object[0]);
                                yk3Var.presentFragment(new ov1(bundle3));
                                break;
                            }
                        } else if (yk3Var.getMessagesController().C(bundle3, yk3Var, null, null)) {
                            yk3Var.presentFragment(new ov1(bundle3));
                            break;
                        }
                    }
                }
                break;
            case 22:
                sx3 sx3Var = (sx3) obj2;
                jy3 jy3Var = sx3Var.r;
                Object E = sx3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                }
                ohc ohcVar = jy3Var.u1;
                if (ohcVar != null) {
                    ohcVar.g(botInlineResult, document, Boolean.TRUE);
                }
                jy3Var.dismiss();
                break;
            case 23:
                yx3 yx3Var = (yx3) obj2;
                jy3 jy3Var2 = yx3Var.s;
                xx3 xx3Var = yx3Var.c;
                if (i >= 0) {
                    yx3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = xx3Var.s;
                        ArrayList arrayList8 = xx3Var.w;
                        TLRPC.Document document2 = i < arrayList7.size() ? (TLRPC.Document) xx3Var.s.get(i) : null;
                        if (document2 == jy3Var2.k1) {
                            l41 l41Var = jy3Var2.v1;
                            if (l41Var != null) {
                                l41Var.run();
                            }
                            jy3Var2.dismiss();
                            break;
                        } else {
                            long longValue2 = i >= arrayList8.size() ? 0L : ((Long) arrayList8.get(i)).longValue();
                            if (document2 == null && (view instanceof mx3) && (vlVar = ((mx3) view).d) != null) {
                                document2 = vlVar.e;
                            }
                            if (document2 == null && longValue2 != 0) {
                                document2 = vl.e(jy3Var2.a, longValue2);
                            }
                            if (document2 != null) {
                                ohc ohcVar2 = jy3Var2.u1;
                                if (ohcVar2 != null) {
                                    ohcVar2.g(xx3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                                }
                                jy3Var2.dismiss();
                                break;
                            }
                        }
                    }
                }
                break;
            case 24:
                x34 x34Var = ((h24) obj2).G;
                int i19 = x34Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = x34Var.Z1;
                    ArrayList arrayList10 = ov6.d0(i19).t0[1];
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
                    ov6.d0(i19).f1(true, true);
                    uz3 uz3Var = new uz3(eVar2, x34Var.getContext(), eVar2 == null ? x34Var.a2 : eVar2.getResourceProvider(), arrayList9);
                    if (i3 >= 0) {
                        uz3Var.E1 = i3;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(uz3Var);
                        break;
                    } else {
                        uz3Var.show();
                        break;
                    }
                }
                break;
            case 25:
                x34 x34Var2 = ((p34) obj2).w;
                x34Var2.u1.g(new fbc(x34Var2.getContext(), new s14(x34Var2), x34Var2.y1, x34Var2.z1, x34Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), x34Var2.a2));
                break;
            case 26:
                ((ig4) obj2).e0(i, view);
                break;
            case 27:
                mh4 mh4Var = (mh4) obj2;
                if (mh4Var.getParentActivity() != null && (ch4Var = (ch4) mh4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = ch4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        break;
                    } else {
                        int i20 = ch4Var.a;
                        if (i20 == 1) {
                            yfc yfcVar = (yfc) view;
                            mh4Var.A0(ch4Var, yfcVar.getName(), yfcVar.getCurrentObject(), ch4Var.g);
                            break;
                        } else if (i20 == 7) {
                            i14 i14Var = new i14(mh4Var, ch4Var, (byte) 25);
                            if (mh4Var.c.x.f) {
                                mh4Var.x0(i14Var, false);
                                break;
                            } else {
                                i14Var.run();
                                break;
                            }
                        } else if (i20 == 8 || (i20 == 4 && ch4Var.k == R.drawable.msg2_link2)) {
                            lf7 lf7Var = mh4Var.r;
                            jx0 jx0Var = jx0.E;
                            if (!mh4Var.s || !mh4Var.c.x.f) {
                                if (!TextUtils.isEmpty(mh4Var.x) || !TextUtils.isEmpty(lf7Var.b)) {
                                    int i21 = mh4Var.E;
                                    int i22 = fg7.s5;
                                    if ((i21 & (-1537)) == 0 && mh4Var.H.isEmpty() && !mh4Var.G.isEmpty()) {
                                        mh4Var.x0(new ng4(mh4Var, (byte) 1), false);
                                        break;
                                    }
                                }
                                float f = -mh4Var.R;
                                mh4Var.R = f;
                                gl.B3(f, view, null);
                                jx0Var.a();
                                if (TextUtils.isEmpty(mh4Var.x) && TextUtils.isEmpty(lf7Var.b)) {
                                    b0 = p31.b0(mh4Var);
                                    i2 = 2131750719;
                                } else {
                                    int i23 = mh4Var.E;
                                    int i24 = fg7.s5;
                                    if ((i23 & (-1537)) != 0) {
                                        if (mh4Var.H.isEmpty()) {
                                            b0 = p31.b0(mh4Var);
                                            i2 = 2131750717;
                                        } else {
                                            b0 = p31.b0(mh4Var);
                                            i2 = 2131750716;
                                        }
                                    } else if (mh4Var.G.isEmpty()) {
                                        b0 = p31.b0(mh4Var);
                                        i2 = 2131750720;
                                    } else {
                                        b0 = p31.b0(mh4Var);
                                        i2 = 2131750718;
                                    }
                                }
                                nsb.y(null, i2, b0, null);
                                break;
                            } else {
                                float f2 = -mh4Var.R;
                                mh4Var.R = f2;
                                gl.B3(f2, view, null);
                                jx0Var.a();
                                mh4Var.w = true;
                                lj5 lj5Var = mh4Var.S;
                                if ((lj5Var == null || !lj5Var.W) && (mh4Var.fragmentView instanceof FrameLayout)) {
                                    lj5 lj5Var2 = new lj5(mh4Var.getParentActivity(), 1);
                                    lj5Var2.q(true);
                                    lj5Var2.d = 2300L;
                                    lj5Var2.U = true;
                                    lj5Var2.e = true;
                                    lj5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                    lj5Var2.v0 = -gl.M(10.0f);
                                    mh4Var.S = lj5Var2;
                                    lj5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                                    lj5Var2.l(mh4Var.getBaseSimpleGlass().c);
                                    lj5Var2.u(ve6.M0(2131750732, null));
                                    lj5Var2.r0 = new tg(lj5Var2, b3);
                                    ((FrameLayout) mh4Var.fragmentView).addView(lj5Var2, uxe.e(-1, nr7.f2, 55));
                                    lj5Var2.y(mh4Var.c, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                yg4 yg4Var = (yg4) obj2;
                ArrayList arrayList11 = yg4Var.V1;
                int i25 = i - 1;
                if (i25 >= 0 && i25 < arrayList11.size()) {
                    ch4 ch4Var2 = (ch4) arrayList11.get(i25);
                    int i26 = ch4Var2.a;
                    if (i26 == 7) {
                        yg4Var.dismiss();
                        yg4Var.n1.presentFragment(new ig4(yg4Var.P1, ch4Var2.m));
                        break;
                    } else if (i26 == 8) {
                        yg4Var.T0();
                        break;
                    }
                }
                break;
        }
    }
}
