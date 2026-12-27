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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t implements dn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        qn4 qn4Var;
        yn4 yn4Var = (yn4) this.b;
        if (yn4Var.getParentActivity() == null || (qn4Var = (qn4) yn4Var.T.get(i)) == null) {
            return;
        }
        View.OnClickListener onClickListener = qn4Var.c;
        if (onClickListener != null) {
            onClickListener.onClick(view);
            return;
        }
        int i2 = qn4Var.a;
        if (i2 == 1) {
            xde xdeVar = (xde) view;
            yn4Var.J0(qn4Var, xdeVar.getName(), xdeVar.getCurrentObject(), qn4Var.g);
            return;
        }
        byte b = 0;
        if (i2 == 7) {
            dn4 dn4Var = new dn4(yn4Var, qn4Var, b);
            if (yn4Var.c.x.f) {
                yn4Var.G0(dn4Var, false);
                return;
            } else {
                dn4Var.run();
                return;
            }
        }
        if (i2 == 8 || (i2 == 4 && qn4Var.k == R.drawable.msg2_link2)) {
            cp7 cp7Var = yn4Var.r;
            boolean z = yn4Var.s;
            oz0 oz0Var = oz0.H;
            if (z && yn4Var.c.x.f) {
                float f = -yn4Var.U;
                yn4Var.U = f;
                an.F3(f, view, null);
                oz0Var.a();
                yn4Var.w = true;
                ls5 ls5Var = yn4Var.V;
                if ((ls5Var == null || !ls5Var.c0) && (yn4Var.fragmentView instanceof FrameLayout)) {
                    ls5 ls5Var2 = new ls5(yn4Var.getParentActivity(), 1);
                    ls5Var2.r(true);
                    ls5Var2.d = 2300L;
                    ls5Var2.a0 = true;
                    ls5Var2.e = true;
                    ls5Var2.o(11.0f, 6.0f, 11.0f, 7.0f);
                    ls5Var2.y0 = -an.M(10.0f);
                    yn4Var.V = ls5Var2;
                    ls5Var2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                    ls5Var2.l(yn4Var.getBaseSimpleGlass().c, null);
                    ls5Var2.v(oo6.M0(2131750698, null));
                    ls5Var2.u0 = new oi(ls5Var2, (byte) 2);
                    ((FrameLayout) yn4Var.fragmentView).addView(ls5Var2, hyg.e(-1, q28.f2, 55));
                    ls5Var2.A(yn4Var.c, true);
                    return;
                }
                return;
            }
            if (!TextUtils.isEmpty(yn4Var.x) || !TextUtils.isEmpty(cp7Var.b)) {
                int i3 = yn4Var.H;
                int i4 = wp7.A5;
                if ((i3 & (-1537)) == 0 && yn4Var.K.isEmpty() && !yn4Var.J.isEmpty()) {
                    yn4Var.G0(new an4(yn4Var, (byte) 1), false);
                    return;
                }
            }
            float f2 = -yn4Var.U;
            yn4Var.U = f2;
            an.F3(f2, view, null);
            oz0Var.a();
            if (TextUtils.isEmpty(yn4Var.x) && TextUtils.isEmpty(cp7Var.b)) {
                uwb.v(null, 2131750685, w51.b0(yn4Var), null);
                return;
            }
            int i5 = yn4Var.H;
            int i6 = wp7.A5;
            if ((i5 & (-1537)) != 0) {
                if (yn4Var.K.isEmpty()) {
                    uwb.v(null, 2131750683, w51.b0(yn4Var), null);
                    return;
                } else {
                    uwb.v(null, 2131750682, w51.b0(yn4Var), null);
                    return;
                }
            }
            if (yn4Var.J.isEmpty()) {
                uwb.v(null, 2131750686, w51.b0(yn4Var), null);
            } else {
                uwb.v(null, 2131750684, w51.b0(yn4Var), null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dn9
    public final void e(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        be0 be0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        ptb ptbVar;
        y23 y23Var;
        a aVar;
        TLRPC.Document document;
        pn pnVar;
        TLRPC.StickerSet stickerSet2;
        int i2 = 3;
        byte b = 7;
        byte b2 = 2;
        int i3 = 4;
        int i4 = -1;
        Object obj = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r14 = null;
        r14 = null;
        v23 O = null;
        obj = null;
        byte b3 = 0;
        b3 = 0;
        switch (this.a) {
            case 0:
                ((a1) this.b).P2.G(i - 1);
                break;
            case 1:
                ((e0) this.b).a2.G(i - 1);
                break;
            case 2:
                ((fc) this.b).P0(i);
                break;
            case 3:
                fd fdVar = ((bd) this.b).w;
                bd bdVar = fdVar.H;
                if (i >= 0) {
                    ArrayList arrayList = fdVar.V;
                    if (i < arrayList.size() && ((cd) arrayList.get(i)).b != null) {
                        tgc tgcVar = ((cd) arrayList.get(i)).b;
                        qc qcVar = fdVar.y;
                        x3b x3bVar = fdVar.c;
                        if (x3bVar.L) {
                            TL_agent.settings settingsVar = qcVar.d;
                            int i5 = qcVar.a;
                            String str = fdVar.I;
                            if (!TextUtils.isEmpty(str) && tgcVar != null && !TextUtils.isEmpty(tgcVar.id)) {
                                ArrayList e = qcVar.e(str);
                                for (int size = e.size() - 1; size >= 0; size--) {
                                    if (TextUtils.equals(((tgc) e.get(size)).id, tgcVar.id)) {
                                        e.remove(size);
                                    }
                                }
                                e.add(0, tgcVar);
                                while (e.size() > 4) {
                                    jl4.v(1, e);
                                }
                                int size2 = e.size();
                                int i6 = 0;
                                while (i6 < size2) {
                                    Object obj2 = e.get(i6);
                                    i6++;
                                    i3 += ((tgc) obj2).getObjectSize();
                                }
                                SerializedData serializedData = new SerializedData(i3);
                                serializedData.writeInt32(e.size());
                                int size3 = e.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj3 = e.get(i7);
                                    i7++;
                                    ((tgc) obj3).serializeToStream(serializedData);
                                }
                                String f = Utilities.f(serializedData.toByteArray());
                                serializedData.cleanup();
                                wp7.w1(i5).d4.edit().putString("agentRecentModels_" + str, f).apply();
                            }
                            if (settingsVar == null || !TextUtils.equals(settingsVar.model, tgcVar.id)) {
                                fdVar.P = tgcVar.id;
                                bdVar.c.f();
                                TL_agent.settings settingsVar2 = qcVar.d;
                                if (settingsVar2 != null) {
                                    settingsVar2.model = tgcVar.id;
                                    settingsVar2.model_name = tgcVar.name;
                                    settingsVar2.effort_supported = tgcVar.effort_supported;
                                    qcVar.i();
                                }
                                ouc oucVar = new ouc();
                                oucVar.model = tgcVar.id;
                                ConnectionsManager.getInstance(i5).sendRequestTyped(oucVar, new oc(b3), new pc(qcVar, b2));
                            }
                            if (bdVar.a.isFocused()) {
                                an.x1(bdVar.a);
                            }
                            x3bVar.a(true);
                            break;
                        }
                    }
                }
                break;
            case 4:
                bu buVar = (bu) this.b;
                if (i >= 0 && i < buVar.h.size()) {
                    byte b4 = ((zt) buVar.h.get(i)).d;
                    if (b4 == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = buVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((cnd) view).setChecked(z);
                        buVar.c = true;
                        break;
                    } else if (b4 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = buVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((cnd) view).setChecked(z2);
                        buVar.c = true;
                        break;
                    } else if (b4 == 7) {
                        if (!buVar.getUserConfig().p() && !buVar.getMessagesController().r4.b1.f && !buVar.d.archive_and_mute_new_noncontact_peers) {
                            h51 h51Var = new h51(buVar.getParentActivity(), buVar.getResourceProvider());
                            h51Var.b.setText(an.S2(oo6.M0(2131743315, null), fqd.pj, 0, new b1(buVar, (byte) 21), null));
                            h51Var.b.setSingleLine(false);
                            h51Var.b.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
                            h51Var.a.setImageResource(R.drawable.msg_settings_premium);
                            p51.g(buVar, h51Var, 3500).j();
                            int i8 = -buVar.e;
                            buVar.e = i8;
                            an.F3(i8, view, null);
                            oz0.H.a();
                            break;
                        } else {
                            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = buVar.d;
                            boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                            globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                            ((cnd) view).setChecked(z3);
                            buVar.c = true;
                            break;
                        }
                    }
                }
                break;
            case 5:
                gu guVar = (gu) this.b;
                if (i >= guVar.y && i < guVar.H && guVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) guVar.h.get(i - guVar.y);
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
                    cnb cnbVar = new cnb(guVar.getParentActivity(), guVar, inputStickerSet, null, null, null);
                    cnbVar.V1 = new eu(guVar, view, stickerSetCovered);
                    guVar.showDialog(cnbVar);
                    break;
                }
                break;
            case 6:
                z5a z5aVar = (z5a) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z5aVar.getParentActivity());
                    alertDialog$Builder.a.V = oo6.M0(2131753875, null);
                    alertDialog$Builder.e(new CharSequence[]{oo6.M0(2131753874, null), oo6.M0(2131753873, null)}, new h50(z5aVar, b3));
                    z5aVar.showDialog(alertDialog$Builder.a);
                    break;
                }
                break;
            case 7:
                ce0 ce0Var = (ce0) this.b;
                jt jtVar = ce0Var.l3;
                ge0 ge0Var = ce0Var.n3;
                if (view instanceof de0) {
                    de0 de0Var = (de0) view;
                    if (!de0Var.d) {
                        be0 be0Var2 = de0Var.a;
                        ce0Var.k3 = be0Var2.a;
                        ge0Var.a.b(be0Var2, false);
                        if (jtVar != null) {
                            jtVar.f();
                        }
                        ge0Var.B0();
                        break;
                    }
                }
                if (ce0Var.k3 != 1 && (be0Var = ce0Var.m3) != null) {
                    ce0Var.k3 = 1;
                    ge0Var.a.b(be0Var, true);
                    if (jtVar != null) {
                        jtVar.f();
                    }
                    ge0Var.B0();
                    break;
                } else if (ge0Var.U == null) {
                    if (!ge0Var.a.w) {
                        ge0Var.v0(true, true, true);
                    }
                    be0 be0Var3 = ge0Var.a.h;
                    boolean[] zArr = {false};
                    an.Z2(ge0Var.getParentActivity(), ge0Var.getClassGuid());
                    td0 td0Var = new td0(ge0Var, ge0Var.getParentActivity());
                    ge0Var.U = td0Var;
                    td0Var.D();
                    ge0Var.U.M0 = false;
                    ge0Var.h = true;
                    ge0Var.e.setBackground(new BitmapDrawable(ge0Var.getParentActivity().getResources(), an.l2(12.0f, 10, ge0Var.fragmentView)));
                    ge0Var.h = false;
                    ge0Var.e.setVisibility(0);
                    ge0Var.e.setAlpha(0.0f);
                    ge0Var.f = true;
                    ge0Var.fragmentView.invalidate();
                    ge0Var.e.animate().setListener(new ud0(ge0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    ge0Var.h0 = new be0();
                    vd0 vd0Var = new vd0(ge0Var.getParentActivity(), false, new rd0(ge0Var, b2));
                    be0 be0Var4 = ge0Var.a.h;
                    if (be0Var4 != null) {
                        be0 be0Var5 = ge0Var.h0;
                        int i9 = be0Var4.f;
                        be0Var5.f = i9;
                        vd0Var.e(i9, 3);
                        be0 be0Var6 = ge0Var.h0;
                        int i10 = ge0Var.a.h.e;
                        be0Var6.e = i10;
                        vd0Var.e(i10, 2);
                        be0 be0Var7 = ge0Var.h0;
                        int i11 = ge0Var.a.h.d;
                        be0Var7.d = i11;
                        vd0Var.e(i11, 1);
                        be0 be0Var8 = ge0Var.h0;
                        int i12 = ge0Var.a.h.c;
                        be0Var8.c = i12;
                        vd0Var.e(i12, 0);
                    }
                    be0 be0Var9 = ge0Var.h0;
                    if (be0Var9.f != 0) {
                        i2 = 4;
                    } else if (be0Var9.e == 0) {
                        i2 = be0Var9.d != 0 ? 2 : 1;
                    }
                    vd0Var.f(-1, 4, i2, false);
                    ge0Var.a.b(ge0Var.h0, true);
                    ge0Var.B0();
                    LinearLayout linearLayout = new LinearLayout(ge0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, an.M(8.0f), 0, 0);
                    linearLayout.addView(vd0Var);
                    FrameLayout frameLayout = new FrameLayout(ge0Var.getParentActivity());
                    frameLayout.setBackground(xpd.f(fqd.xi, 8.0f));
                    TextView textView = new TextView(ge0Var.getParentActivity());
                    rw2.q(14.0f, 1, 2131745094, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(an.o());
                    hrd.X(textView, fqd.Bi, null);
                    frameLayout.addView(textView, hyg.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, hyg.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new s(ge0Var, zArr, (byte) 22));
                    td0 td0Var2 = ge0Var.U;
                    td0Var2.Q = linearLayout;
                    td0Var2.R0 = true;
                    td0Var2.q0 = false;
                    td0Var2.show();
                    ge0Var.isLightStatusBar();
                    break;
                }
                break;
            case 8:
                yt0 yt0Var = (yt0) this.b;
                uxa uxaVar = yt0Var.J;
                e eVar = uxaVar.a;
                if (view instanceof w0b) {
                    hh7 messageObject = ((w0b) view).getMessageObject();
                    if (uxaVar.L.r1) {
                        if (uxaVar.c(messageObject)) {
                            uxaVar.g(messageObject);
                            break;
                        } else {
                            uxaVar.e(messageObject);
                            break;
                        }
                    } else {
                        gvb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = yt0Var.getContext();
                        int i1 = messageObject.i1();
                        aob aobVar = yt0Var.a;
                        vob a = vob.a(yt0Var.c);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                            b3 = an.M(68.0f);
                        }
                        a.s += b3;
                        orCreateStoryViewer.G(context, i1, aobVar, a);
                        break;
                    }
                }
                break;
            case 9:
                rk1 rk1Var = (rk1) this.b;
                ArrayList arrayList2 = rk1Var.c;
                vqd vqdVar = rk1Var.d;
                if (i >= 0 && i < arrayList2.size()) {
                    ri2 ri2Var = (ri2) arrayList2.get(i);
                    rk1Var.a(ri2Var.a(), true);
                    if (view.getLeft() < an.M(24.0f) + vqdVar.getPaddingLeft()) {
                        vqdVar.C0(-((an.M(48.0f) + vqdVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (vqdVar.getMeasuredWidth() - vqdVar.getPaddingRight()) - an.M(24.0f)) {
                        vqdVar.C0(dd9.f(48.0f, vqdVar.getMeasuredWidth() - vqdVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    ege egeVar = rk1Var.r;
                    if (egeVar != null) {
                        egeVar.a(ri2Var.a());
                        break;
                    }
                }
                break;
            case 10:
                sa2 sa2Var = (sa2) this.b;
                pa2 pa2Var = sa2Var.R;
                s42 s42Var = sa2Var.d;
                un9 adapter = sa2Var.O.getAdapter();
                qa2 qa2Var = sa2Var.S;
                if (adapter == qa2Var) {
                    ArrayList arrayList3 = qa2Var.d;
                    int i13 = i - 1;
                    if (i13 >= 0 && i13 < arrayList3.size()) {
                        obj = arrayList3.get(i13);
                    }
                } else {
                    int S = pa2Var.S(i);
                    int Q = pa2Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = pa2Var.O(S, Q);
                    }
                }
                if (obj instanceof ph9) {
                    if (aee.h(s42Var.Q2).p()) {
                        ph9 ph9Var = (ph9) obj;
                        dl.X(s42Var.Q2, s42Var.k0(), ph9Var.a(), new ow1(sa2Var, ph9Var, b));
                        break;
                    } else if (s42Var.n1 != null) {
                        new w09(s42Var.n1, sa2Var.getContext(), s42Var.Q2, true, 31, false, null).show();
                        break;
                    }
                }
                break;
            case 11:
                ke2 ke2Var = (ke2) this.b;
                boolean z4 = ke2Var.s;
                if (ke2Var.getParentActivity() != null) {
                    un9 adapter2 = ke2Var.b.getAdapter();
                    je2 je2Var = ke2Var.e;
                    if (adapter2 == je2Var) {
                        chat = (TLRPC.Chat) je2Var.d.get(i);
                    } else {
                        int i14 = ke2Var.K;
                        chat = (i < i14 || i >= ke2Var.L) ? null : (TLRPC.Chat) ke2Var.w.get(i - i14);
                    }
                    if (chat != null) {
                        if (!z4 || ke2Var.h.linked_chat_id != 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chat.id);
                            ke2Var.presentFragment(new qx1(bundle));
                            break;
                        } else {
                            ke2Var.n0(chat, true);
                            break;
                        }
                    } else if (i == ke2Var.J) {
                        if (!z4 || ke2Var.h.linked_chat_id != 0) {
                            if (!ke2Var.w.isEmpty()) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) ke2Var.w.get(0);
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ke2Var.getParentActivity());
                                if (z4) {
                                    M0 = oo6.M0(2131751294, null);
                                    a0 = oo6.a0("DiscussionUnlinkChannelAlert", null, 2131751295, chat2.title);
                                } else {
                                    M0 = oo6.M0(2131751296, null);
                                    a0 = oo6.a0("DiscussionUnlinkGroupAlert", null, 2131751293, chat2.title);
                                }
                                alertDialog$Builder2.a.V = M0;
                                alertDialog$Builder2.a.X = an.X2(a0);
                                alertDialog$Builder2.j(oo6.M0(2131751297, null), new te1((Object) ke2Var, (byte) 25));
                                alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                                df dfVar = alertDialog$Builder2.a;
                                ke2Var.showDialog(dfVar);
                                TextView textView2 = (TextView) dfVar.d(-1);
                                if (textView2 != null) {
                                    hrd.X(textView2, fqd.k7, null);
                                    break;
                                }
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{ke2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat3 = ke2Var.f;
                            if (chat3 != null) {
                                bundle2.putString("title", oo6.a0("GroupCreateDiscussionDefaultName", null, 2131749096, chat3.title));
                            }
                            yo5 yo5Var = new yo5(bundle2);
                            yo5Var.a0 = new ce2(ke2Var);
                            ke2Var.presentFragment(yo5Var);
                            break;
                        }
                    }
                }
                break;
            case 12:
                hh2 hh2Var = (hh2) this.b;
                ArrayList arrayList4 = hh2Var.n;
                if (i > 2) {
                    pd0 pd0Var = (pd0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList4.get(i - 3);
                    boolean contains = hh2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList5 = hh2Var.d;
                    String str2 = tL_availableReaction.reaction;
                    if (contains) {
                        arrayList5.remove(str2);
                        if (hh2Var.d.isEmpty()) {
                            gh2 gh2Var = hh2Var.h;
                            if (gh2Var != null) {
                                gh2Var.q(2, arrayList4.size() + 1);
                            }
                            hh2Var.i0(2, true);
                        }
                    } else {
                        arrayList5.add(str2);
                    }
                    Switch r0 = pd0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    vk2 vk2Var = pd0Var.d;
                    if (vk2Var != null) {
                        vk2Var.a(z5, true);
                        break;
                    }
                }
                break;
            case 13:
                si2 si2Var = (si2) this.b;
                pn9 pn9Var = si2Var.u1;
                qi2 qi2Var = si2Var.p1;
                if (qi2Var.d.get(i) != si2Var.E1 && si2Var.J1 == null) {
                    si2Var.E1 = (ri2) qi2Var.d.get(i);
                    si2Var.I0();
                    qi2Var.E(i);
                    si2Var.b.postDelayed(new yh0(si2Var, i, b2), 100L);
                    for (int i15 = 0; i15 < pn9Var.getChildCount(); i15++) {
                        mtd mtdVar = (mtd) pn9Var.getChildAt(i15);
                        if (mtdVar != view && (ptbVar = mtdVar.N) != null) {
                            an.r(ptbVar);
                            mtdVar.N.run();
                        }
                    }
                    if (!((ri2) qi2Var.d.get(i)).a.a) {
                        ((mtd) view).e();
                    }
                    si2Var.Q0(true);
                    break;
                }
                break;
            case 14:
                kk2 kk2Var = (kk2) this.b;
                zae G = kk2Var.Y1.G(i - 1);
                if (G != null) {
                    n71 n71Var = kk2Var.T1;
                    if (!n71Var.h(G)) {
                        int i16 = G.d;
                        if (i16 == -1) {
                            kk2Var.Z1 = true;
                            n71Var.h = true;
                            kk2Var.Y1.O(true);
                            kk2Var.U0(true);
                            break;
                        } else {
                            int i17 = kk2.e2;
                            if (i16 == -2) {
                                kk2Var.Z1 = false;
                                n71Var.h = false;
                                kk2Var.Y1.O(true);
                                kk2Var.U0(true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 15:
                ege egeVar2 = ((mp2) this.b).c;
                if (egeVar2 != null) {
                    egeVar2.a((ip2) ip2.a().get(i));
                    break;
                }
                break;
            case 16:
                tr2 tr2Var = (tr2) this.b;
                int i18 = tr2Var.R1.G(i - 1).d;
                if (i18 == 151) {
                    tr2Var.V0(false);
                    break;
                } else if (i18 == 150) {
                    tr2Var.V0(true);
                    break;
                }
                break;
            case 17:
                c13 c13Var = (c13) this.b;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((f13) view).d;
                g13 g13Var = c13Var.a;
                w93 reactionsWindow = g13Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    hnb.c(null, g13Var.c0, g13Var.z.getContext(), new gc2(c13Var, (byte) 12));
                    break;
                } else {
                    e13 e13Var = g13Var.l;
                    if (e13Var != null) {
                        e13Var.y(stickerSetCovered2.set, TextUtils.join("", g13Var.o));
                    }
                    g13Var.d();
                    break;
                }
                break;
            case 18:
                z23 z23Var = (z23) this.b;
                if (z23Var.f && z23Var.e) {
                    q62 q62Var = z23Var.d;
                    ArrayList arrayList6 = q62Var.e;
                    if (arrayList6 != null && i >= 0 && i < arrayList6.size()) {
                        O = (v23) q62Var.e.get(i);
                    }
                } else {
                    int S2 = z23Var.c.S(i);
                    int Q2 = z23Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = z23Var.c.O(S2, Q2);
                    }
                }
                if (i >= 0) {
                    z23Var.finishFragment();
                    if (O != null && (y23Var = z23Var.r) != null) {
                        y23Var.D0(O);
                        break;
                    }
                }
                break;
            case 19:
                y53 y53Var = (y53) this.b;
                pn9 pn9Var2 = y53Var.m1;
                if (i > 3) {
                    y53Var.X1 = (TLRPC.Peer) y53Var.S1.get(i - 4);
                    if (view instanceof bp5) {
                        ((bp5) view).c(true, true);
                    }
                    for (int i19 = 0; i19 < pn9Var2.getChildCount(); i19++) {
                        View childAt = pn9Var2.getChildAt(i19);
                        if (childAt != view && (childAt instanceof bp5)) {
                            ((bp5) childAt).c(false, true);
                        }
                    }
                    break;
                }
                break;
            case 20:
                td3 td3Var = (td3) this.b;
                ArrayList arrayList7 = td3Var.n3;
                wd3 wd3Var = td3Var.z3;
                if (!(view instanceof md3) || i < 0 || i >= arrayList7.size()) {
                    if (view instanceof ymd) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(wd3Var.getParentActivity());
                        alertDialog$Builder3.a.V = oo6.M0(2131745650, null);
                        alertDialog$Builder3.a.X = oo6.M0(2131745651, null);
                        alertDialog$Builder3.j(oo6.M0(2131745679, null), new pd3(td3Var));
                        alertDialog$Builder3.g(oo6.M0(2131752532, null), null);
                        df dfVar2 = alertDialog$Builder3.a;
                        wd3Var.showDialog(dfVar2);
                        TextView textView3 = (TextView) dfVar2.d(-1);
                        if (textView3 != null) {
                            hrd.X(textView3, fqd.k7, null);
                            break;
                        }
                    }
                } else {
                    od3 od3Var = (od3) arrayList7.get(i);
                    if (od3Var != null) {
                        int i20 = od3Var.h;
                        if (i20 >= 0) {
                            td3Var.t3[i20] = !r2[i20];
                            td3Var.M1(true);
                            break;
                        } else if (i20 == -2) {
                            wd3Var.presentFragment(new DataAutoDownloadActivity(td3Var.j3 - 1));
                            break;
                        }
                    }
                }
                break;
            case 21:
                ((no3) this.b).i((vm3) view, false);
                break;
            case 22:
                xr3 xr3Var = (xr3) this.b;
                if (view instanceof fs5) {
                    fs5 fs5Var = (fs5) view;
                    if (fs5Var.I) {
                        hp3 hp3Var = xr3Var.Y;
                        if (hp3Var != null) {
                            hp3Var.a.q5(fs5Var.getDialogId(), view);
                            break;
                        }
                    }
                }
                hp3 hp3Var2 = xr3Var.Y;
                if (hp3Var2 != null) {
                    yp3 yp3Var = hp3Var2.a;
                    long longValue = ((Long) view.getTag()).longValue();
                    if (yp3Var.q2) {
                        if (yp3Var.P5(longValue)) {
                            if (yp3Var.N2.isEmpty()) {
                                yp3Var.r3(longValue, 0L, true, null);
                                break;
                            } else {
                                yp3Var.t3(longValue, yp3Var.H2(longValue, null));
                                yp3Var.G5();
                                aVar = ((e) yp3Var).actionBar;
                                aVar.t(true);
                                break;
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        if (cm3.D(longValue)) {
                            bundle3.putLong("user_id", longValue);
                        } else {
                            bundle3.putLong("chat_id", -longValue);
                        }
                        yp3Var.m3();
                        if (an.S1() && yp3Var.i0 != null) {
                            int i21 = 0;
                            while (true) {
                                xp3[] xp3VarArr = yp3Var.i0;
                                if (i21 < xp3VarArr.length) {
                                    do3 do3Var = xp3VarArr[i21].d;
                                    yp3Var.u2.a = longValue;
                                    do3Var.s = longValue;
                                    i21++;
                                } else {
                                    int i22 = wp7.A5;
                                    yp3Var.O5(512, true);
                                }
                            }
                        }
                        if (yp3Var.s2 != null) {
                            if (yp3Var.getMessagesController().C(bundle3, yp3Var, null, null)) {
                                yp3Var.getNotificationCenter().k(4, new Object[0]);
                                yp3Var.presentFragment(new qx1(bundle3));
                                break;
                            }
                        } else if (yp3Var.getMessagesController().C(bundle3, yp3Var, null, null)) {
                            yp3Var.presentFragment(new qx1(bundle3));
                            break;
                        }
                    }
                }
                break;
            case 23:
                g34 g34Var = (g34) this.b;
                x34 x34Var = g34Var.r;
                Object E = g34Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                }
                age ageVar = x34Var.x1;
                if (ageVar != null) {
                    ageVar.g(botInlineResult, document, Boolean.TRUE);
                }
                x34Var.dismiss();
                break;
            case 24:
                m34 m34Var = (m34) this.b;
                x34 x34Var2 = m34Var.s;
                l34 l34Var = m34Var.c;
                if (i >= 0) {
                    m34Var.d.getClass();
                    if (RecyclerView.X(view).f != 4) {
                        ArrayList arrayList8 = l34Var.s;
                        ArrayList arrayList9 = l34Var.w;
                        TLRPC.Document document2 = i < arrayList8.size() ? (TLRPC.Document) l34Var.s.get(i) : null;
                        if (document2 == x34Var2.n1) {
                            s61 s61Var = x34Var2.y1;
                            if (s61Var != null) {
                                s61Var.run();
                            }
                            x34Var2.dismiss();
                            break;
                        } else {
                            long longValue2 = i >= arrayList9.size() ? 0L : ((Long) arrayList9.get(i)).longValue();
                            if (document2 == null && (view instanceof a34) && (pnVar = ((a34) view).d) != null) {
                                document2 = pnVar.e;
                            }
                            if (document2 == null && longValue2 != 0) {
                                document2 = pn.e(x34Var2.a, longValue2);
                            }
                            if (document2 != null) {
                                age ageVar2 = x34Var2.x1;
                                if (ageVar2 != null) {
                                    ageVar2.g(l34Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                                }
                                x34Var2.dismiss();
                                break;
                            }
                        }
                    }
                }
                break;
            case 25:
                i94 i94Var = ((t74) this.b).J;
                int i23 = i94Var.g1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList10 = new ArrayList();
                    e eVar2 = i94Var.c2;
                    ArrayList arrayList11 = c57.e0(i23).w0[1];
                    for (int i24 = 0; i24 < arrayList11.size(); i24++) {
                        TLRPC.StickerSetCovered stickerSetCovered4 = (TLRPC.StickerSetCovered) arrayList11.get(i24);
                        if (stickerSetCovered4 != null && stickerSetCovered4.set != null) {
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet3 = stickerSetCovered4.set;
                            tL_inputStickerSetID.id = stickerSet3.id;
                            tL_inputStickerSetID.access_hash = stickerSet3.access_hash;
                            arrayList10.add(tL_inputStickerSetID);
                            if (stickerSetCovered3 != null && (stickerSet2 = stickerSetCovered3.set) != null && stickerSet2.id == stickerSetCovered4.set.id) {
                                i4 = i24;
                            }
                        }
                    }
                    c57.e0(i23).g1(true, true);
                    h54 h54Var = new h54(eVar2, i94Var.getContext(), eVar2 == null ? i94Var.d2 : eVar2.getResourceProvider(), arrayList10);
                    if (i4 >= 0) {
                        h54Var.H1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(h54Var);
                        break;
                    } else {
                        h54Var.show();
                        break;
                    }
                }
                break;
            case 26:
                i94 i94Var2 = ((a94) this.b).w;
                i94Var2.x1.g(new b9e(i94Var2.getContext(), new e74(i94Var2), i94Var2.B1, i94Var2.C1, i94Var2.D1, (TLRPC.StickerSetCovered) view.getTag(), i94Var2.d2));
                break;
            case 27:
                ((vm4) this.b).n0(i, view);
                break;
            case 28:
                a(i, view);
                break;
            default:
                mn4 mn4Var = (mn4) this.b;
                ArrayList arrayList12 = mn4Var.Y1;
                int i25 = i - 1;
                if (i25 >= 0 && i25 < arrayList12.size()) {
                    qn4 qn4Var = (qn4) arrayList12.get(i25);
                    int i26 = qn4Var.a;
                    if (i26 == 7) {
                        mn4Var.dismiss();
                        mn4Var.q1.presentFragment(new vm4(mn4Var.S1, qn4Var.m));
                        break;
                    } else if (i26 == 8) {
                        mn4Var.U0();
                        break;
                    }
                }
                break;
        }
    }
}
