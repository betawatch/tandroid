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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t implements co9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        rn4 rn4Var;
        zn4 zn4Var = (zn4) this.b;
        if (zn4Var.getParentActivity() == null || (rn4Var = (rn4) zn4Var.T.get(i)) == null) {
            return;
        }
        View.OnClickListener onClickListener = rn4Var.c;
        if (onClickListener != null) {
            onClickListener.onClick(view);
            return;
        }
        int i2 = rn4Var.a;
        if (i2 == 1) {
            jfe jfeVar = (jfe) view;
            zn4Var.J0(rn4Var, jfeVar.getName(), jfeVar.getCurrentObject(), rn4Var.g);
            return;
        }
        byte b = 0;
        if (i2 == 7) {
            en4 en4Var = new en4(zn4Var, rn4Var, b);
            if (zn4Var.c.x.f) {
                zn4Var.G0(en4Var, false);
                return;
            } else {
                en4Var.run();
                return;
            }
        }
        if (i2 == 8 || (i2 == 4 && rn4Var.k == R.drawable.msg2_link2)) {
            qp7 qp7Var = zn4Var.r;
            boolean z = zn4Var.s;
            oz0 oz0Var = oz0.H;
            if (z && zn4Var.c.x.f) {
                float f = -zn4Var.U;
                zn4Var.U = f;
                an.F3(f, view, null);
                oz0Var.a();
                zn4Var.w = true;
                ns5 ns5Var = zn4Var.V;
                if ((ns5Var == null || !ns5Var.c0) && (zn4Var.fragmentView instanceof FrameLayout)) {
                    ns5 ns5Var2 = new ns5(zn4Var.getParentActivity(), 1);
                    ns5Var2.r(true);
                    ns5Var2.d = 2300L;
                    ns5Var2.a0 = true;
                    ns5Var2.e = true;
                    ns5Var2.o(11.0f, 6.0f, 11.0f, 7.0f);
                    ns5Var2.y0 = -an.M(10.0f);
                    zn4Var.V = ns5Var2;
                    ns5Var2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                    ns5Var2.l(zn4Var.getBaseSimpleGlass().c, null);
                    ns5Var2.v(qo6.M0(2131750698, null));
                    ns5Var2.u0 = new oi(ns5Var2, (byte) 2);
                    ((FrameLayout) zn4Var.fragmentView).addView(ns5Var2, tzg.e(-1, e38.f2, 55));
                    ns5Var2.A(zn4Var.c, true);
                    return;
                }
                return;
            }
            if (!TextUtils.isEmpty(zn4Var.x) || !TextUtils.isEmpty(qp7Var.b)) {
                int i3 = zn4Var.H;
                int i4 = kq7.A5;
                if ((i3 & (-1537)) == 0 && zn4Var.K.isEmpty() && !zn4Var.J.isEmpty()) {
                    zn4Var.G0(new bn4(zn4Var, (byte) 1), false);
                    return;
                }
            }
            float f2 = -zn4Var.U;
            zn4Var.U = f2;
            an.F3(f2, view, null);
            oz0Var.a();
            if (TextUtils.isEmpty(zn4Var.x) && TextUtils.isEmpty(qp7Var.b)) {
                ayb.v(null, 2131750685, x51.b0(zn4Var), null);
                return;
            }
            int i5 = zn4Var.H;
            int i6 = kq7.A5;
            if ((i5 & (-1537)) != 0) {
                if (zn4Var.K.isEmpty()) {
                    ayb.v(null, 2131750683, x51.b0(zn4Var), null);
                    return;
                } else {
                    ayb.v(null, 2131750682, x51.b0(zn4Var), null);
                    return;
                }
            }
            if (zn4Var.J.isEmpty()) {
                ayb.v(null, 2131750686, x51.b0(zn4Var), null);
            } else {
                ayb.v(null, 2131750684, x51.b0(zn4Var), null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co9
    public final void e(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        be0 be0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        oub oubVar;
        z23 z23Var;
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
        w23 O = null;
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
                        bic bicVar = ((cd) arrayList.get(i)).b;
                        qc qcVar = fdVar.y;
                        w4b w4bVar = fdVar.c;
                        if (w4bVar.L) {
                            TL_agent.settings settingsVar = qcVar.d;
                            int i5 = qcVar.a;
                            String str = fdVar.I;
                            if (!TextUtils.isEmpty(str) && bicVar != null && !TextUtils.isEmpty(bicVar.id)) {
                                ArrayList e = qcVar.e(str);
                                for (int size = e.size() - 1; size >= 0; size--) {
                                    if (TextUtils.equals(((bic) e.get(size)).id, bicVar.id)) {
                                        e.remove(size);
                                    }
                                }
                                e.add(0, bicVar);
                                while (e.size() > 4) {
                                    kl4.v(1, e);
                                }
                                int size2 = e.size();
                                int i6 = 0;
                                while (i6 < size2) {
                                    Object obj2 = e.get(i6);
                                    i6++;
                                    i3 += ((bic) obj2).getObjectSize();
                                }
                                SerializedData serializedData = new SerializedData(i3);
                                serializedData.writeInt32(e.size());
                                int size3 = e.size();
                                int i7 = 0;
                                while (i7 < size3) {
                                    Object obj3 = e.get(i7);
                                    i7++;
                                    ((bic) obj3).serializeToStream(serializedData);
                                }
                                String f = Utilities.f(serializedData.toByteArray());
                                serializedData.cleanup();
                                kq7.w1(i5).d4.edit().putString("agentRecentModels_" + str, f).apply();
                            }
                            if (settingsVar == null || !TextUtils.equals(settingsVar.model, bicVar.id)) {
                                fdVar.P = bicVar.id;
                                bdVar.c.f();
                                TL_agent.settings settingsVar2 = qcVar.d;
                                if (settingsVar2 != null) {
                                    settingsVar2.model = bicVar.id;
                                    settingsVar2.model_name = bicVar.name;
                                    settingsVar2.effort_supported = bicVar.effort_supported;
                                    qcVar.i();
                                }
                                wvc wvcVar = new wvc();
                                wvcVar.model = bicVar.id;
                                ConnectionsManager.getInstance(i5).sendRequestTyped(wvcVar, new oc(b3), new pc(qcVar, b2));
                            }
                            if (bdVar.a.isFocused()) {
                                an.x1(bdVar.a);
                            }
                            w4bVar.a(true);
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
                        ((lod) view).setChecked(z);
                        buVar.c = true;
                        break;
                    } else if (b4 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = buVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((lod) view).setChecked(z2);
                        buVar.c = true;
                        break;
                    } else if (b4 == 7) {
                        if (!buVar.getUserConfig().p() && !buVar.getMessagesController().r4.c1.f && !buVar.d.archive_and_mute_new_noncontact_peers) {
                            i51 i51Var = new i51(buVar.getParentActivity(), buVar.getResourceProvider());
                            i51Var.b.setText(an.S2(qo6.M0(2131743315, null), ord.pj, 0, new b1(buVar, (byte) 21), null));
                            i51Var.b.setSingleLine(false);
                            i51Var.b.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
                            i51Var.a.setImageResource(R.drawable.msg_settings_premium);
                            q51.g(buVar, i51Var, 3500).j();
                            int i8 = -buVar.e;
                            buVar.e = i8;
                            an.F3(i8, view, null);
                            oz0.H.a();
                            break;
                        } else {
                            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = buVar.d;
                            boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                            globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                            ((lod) view).setChecked(z3);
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
                    bob bobVar = new bob(guVar.getParentActivity(), guVar, inputStickerSet, null, null, null);
                    bobVar.V1 = new eu(guVar, view, stickerSetCovered);
                    guVar.showDialog(bobVar);
                    break;
                }
                break;
            case 6:
                z6a z6aVar = (z6a) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z6aVar.getParentActivity());
                    alertDialog$Builder.a.V = qo6.M0(2131753875, null);
                    alertDialog$Builder.e(new CharSequence[]{qo6.M0(2131753874, null), qo6.M0(2131753873, null)}, new h50(z6aVar, b3));
                    z6aVar.showDialog(alertDialog$Builder.a);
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
                    frameLayout.setBackground(grd.f(ord.xi, 8.0f));
                    TextView textView = new TextView(ge0Var.getParentActivity());
                    sw2.q(14.0f, 1, 2131745094, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(an.o());
                    qsd.X(textView, ord.Bi, null);
                    frameLayout.addView(textView, tzg.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, tzg.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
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
                tya tyaVar = yt0Var.J;
                e eVar = tyaVar.a;
                if (view instanceof v1b) {
                    vh7 messageObject = ((v1b) view).getMessageObject();
                    if (tyaVar.L.r1) {
                        if (tyaVar.c(messageObject)) {
                            tyaVar.g(messageObject);
                            break;
                        } else {
                            tyaVar.e(messageObject);
                            break;
                        }
                    } else {
                        ewb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = yt0Var.getContext();
                        int i1 = messageObject.i1();
                        zob zobVar = yt0Var.a;
                        vpb a = vpb.a(yt0Var.c);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                            b3 = an.M(68.0f);
                        }
                        a.s += b3;
                        orCreateStoryViewer.G(context, i1, zobVar, a);
                        break;
                    }
                }
                break;
            case 9:
                sk1 sk1Var = (sk1) this.b;
                ArrayList arrayList2 = sk1Var.c;
                esd esdVar = sk1Var.d;
                if (i >= 0 && i < arrayList2.size()) {
                    si2 si2Var = (si2) arrayList2.get(i);
                    sk1Var.a(si2Var.a(), true);
                    if (view.getLeft() < an.M(24.0f) + esdVar.getPaddingLeft()) {
                        esdVar.C0(-((an.M(48.0f) + esdVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (esdVar.getMeasuredWidth() - esdVar.getPaddingRight()) - an.M(24.0f)) {
                        esdVar.C0(de9.f(48.0f, esdVar.getMeasuredWidth() - esdVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    qhe qheVar = sk1Var.r;
                    if (qheVar != null) {
                        qheVar.a(si2Var.a());
                        break;
                    }
                }
                break;
            case 10:
                ta2 ta2Var = (ta2) this.b;
                qa2 qa2Var = ta2Var.R;
                t42 t42Var = ta2Var.d;
                to9 adapter = ta2Var.O.getAdapter();
                ra2 ra2Var = ta2Var.S;
                if (adapter == ra2Var) {
                    ArrayList arrayList3 = ra2Var.d;
                    int i13 = i - 1;
                    if (i13 >= 0 && i13 < arrayList3.size()) {
                        obj = arrayList3.get(i13);
                    }
                } else {
                    int S = qa2Var.S(i);
                    int Q = qa2Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = qa2Var.O(S, Q);
                    }
                }
                if (obj instanceof oi9) {
                    if (mfe.h(t42Var.Q2).p()) {
                        oi9 oi9Var = (oi9) obj;
                        dl.X(t42Var.Q2, t42Var.k0(), oi9Var.a(), new pw1(ta2Var, oi9Var, b));
                        break;
                    } else if (t42Var.n1 != null) {
                        new w19(t42Var.n1, ta2Var.getContext(), t42Var.Q2, true, 31, false, null).show();
                        break;
                    }
                }
                break;
            case 11:
                le2 le2Var = (le2) this.b;
                boolean z4 = le2Var.s;
                if (le2Var.getParentActivity() != null) {
                    to9 adapter2 = le2Var.b.getAdapter();
                    ke2 ke2Var = le2Var.e;
                    if (adapter2 == ke2Var) {
                        chat = (TLRPC.Chat) ke2Var.d.get(i);
                    } else {
                        int i14 = le2Var.K;
                        chat = (i < i14 || i >= le2Var.L) ? null : (TLRPC.Chat) le2Var.w.get(i - i14);
                    }
                    if (chat != null) {
                        if (!z4 || le2Var.h.linked_chat_id != 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chat.id);
                            le2Var.presentFragment(new rx1(bundle));
                            break;
                        } else {
                            le2Var.n0(chat, true);
                            break;
                        }
                    } else if (i == le2Var.J) {
                        if (!z4 || le2Var.h.linked_chat_id != 0) {
                            if (!le2Var.w.isEmpty()) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) le2Var.w.get(0);
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(le2Var.getParentActivity());
                                if (z4) {
                                    M0 = qo6.M0(2131751294, null);
                                    a0 = qo6.a0("DiscussionUnlinkChannelAlert", null, 2131751295, chat2.title);
                                } else {
                                    M0 = qo6.M0(2131751296, null);
                                    a0 = qo6.a0("DiscussionUnlinkGroupAlert", null, 2131751293, chat2.title);
                                }
                                alertDialog$Builder2.a.V = M0;
                                alertDialog$Builder2.a.X = an.X2(a0);
                                alertDialog$Builder2.j(qo6.M0(2131751297, null), new ue1((Object) le2Var, (byte) 25));
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                df dfVar = alertDialog$Builder2.a;
                                le2Var.showDialog(dfVar);
                                TextView textView2 = (TextView) dfVar.d(-1);
                                if (textView2 != null) {
                                    qsd.X(textView2, ord.k7, null);
                                    break;
                                }
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{le2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat3 = le2Var.f;
                            if (chat3 != null) {
                                bundle2.putString("title", qo6.a0("GroupCreateDiscussionDefaultName", null, 2131749096, chat3.title));
                            }
                            ap5 ap5Var = new ap5(bundle2);
                            ap5Var.a0 = new de2(le2Var);
                            le2Var.presentFragment(ap5Var);
                            break;
                        }
                    }
                }
                break;
            case 12:
                ih2 ih2Var = (ih2) this.b;
                ArrayList arrayList4 = ih2Var.n;
                if (i > 2) {
                    pd0 pd0Var = (pd0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList4.get(i - 3);
                    boolean contains = ih2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList5 = ih2Var.d;
                    String str2 = tL_availableReaction.reaction;
                    if (contains) {
                        arrayList5.remove(str2);
                        if (ih2Var.d.isEmpty()) {
                            hh2 hh2Var = ih2Var.h;
                            if (hh2Var != null) {
                                hh2Var.q(2, arrayList4.size() + 1);
                            }
                            ih2Var.i0(2, true);
                        }
                    } else {
                        arrayList5.add(str2);
                    }
                    Switch r0 = pd0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    wk2 wk2Var = pd0Var.d;
                    if (wk2Var != null) {
                        wk2Var.a(z5, true);
                        break;
                    }
                }
                break;
            case 13:
                ti2 ti2Var = (ti2) this.b;
                oo9 oo9Var = ti2Var.u1;
                ri2 ri2Var = ti2Var.p1;
                if (ri2Var.d.get(i) != ti2Var.E1 && ti2Var.J1 == null) {
                    ti2Var.E1 = (si2) ri2Var.d.get(i);
                    ti2Var.I0();
                    ri2Var.E(i);
                    ti2Var.b.postDelayed(new yh0(ti2Var, i, b2), 100L);
                    for (int i15 = 0; i15 < oo9Var.getChildCount(); i15++) {
                        wud wudVar = (wud) oo9Var.getChildAt(i15);
                        if (wudVar != view && (oubVar = wudVar.N) != null) {
                            an.r(oubVar);
                            wudVar.N.run();
                        }
                    }
                    if (!((si2) ri2Var.d.get(i)).a.a) {
                        ((wud) view).e();
                    }
                    ti2Var.Q0(true);
                    break;
                }
                break;
            case 14:
                lk2 lk2Var = (lk2) this.b;
                lce G = lk2Var.Y1.G(i - 1);
                if (G != null) {
                    o71 o71Var = lk2Var.T1;
                    if (!o71Var.h(G)) {
                        int i16 = G.d;
                        if (i16 == -1) {
                            lk2Var.Z1 = true;
                            o71Var.h = true;
                            lk2Var.Y1.O(true);
                            lk2Var.U0(true);
                            break;
                        } else {
                            int i17 = lk2.e2;
                            if (i16 == -2) {
                                lk2Var.Z1 = false;
                                o71Var.h = false;
                                lk2Var.Y1.O(true);
                                lk2Var.U0(true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 15:
                qhe qheVar2 = ((np2) this.b).c;
                if (qheVar2 != null) {
                    qheVar2.a((jp2) jp2.a().get(i));
                    break;
                }
                break;
            case 16:
                ur2 ur2Var = (ur2) this.b;
                int i18 = ur2Var.R1.G(i - 1).d;
                if (i18 == 151) {
                    ur2Var.V0(false);
                    break;
                } else if (i18 == 150) {
                    ur2Var.V0(true);
                    break;
                }
                break;
            case 17:
                d13 d13Var = (d13) this.b;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((g13) view).d;
                h13 h13Var = d13Var.a;
                x93 reactionsWindow = h13Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    gob.c(null, h13Var.c0, h13Var.z.getContext(), new hc2(d13Var, (byte) 12));
                    break;
                } else {
                    f13 f13Var = h13Var.l;
                    if (f13Var != null) {
                        f13Var.y(stickerSetCovered2.set, TextUtils.join("", h13Var.o));
                    }
                    h13Var.d();
                    break;
                }
                break;
            case 18:
                a33 a33Var = (a33) this.b;
                if (a33Var.f && a33Var.e) {
                    r62 r62Var = a33Var.d;
                    ArrayList arrayList6 = r62Var.e;
                    if (arrayList6 != null && i >= 0 && i < arrayList6.size()) {
                        O = (w23) r62Var.e.get(i);
                    }
                } else {
                    int S2 = a33Var.c.S(i);
                    int Q2 = a33Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = a33Var.c.O(S2, Q2);
                    }
                }
                if (i >= 0) {
                    a33Var.finishFragment();
                    if (O != null && (z23Var = a33Var.r) != null) {
                        z23Var.D0(O);
                        break;
                    }
                }
                break;
            case 19:
                z53 z53Var = (z53) this.b;
                oo9 oo9Var2 = z53Var.m1;
                if (i > 3) {
                    z53Var.X1 = (TLRPC.Peer) z53Var.S1.get(i - 4);
                    if (view instanceof dp5) {
                        ((dp5) view).c(true, true);
                    }
                    for (int i19 = 0; i19 < oo9Var2.getChildCount(); i19++) {
                        View childAt = oo9Var2.getChildAt(i19);
                        if (childAt != view && (childAt instanceof dp5)) {
                            ((dp5) childAt).c(false, true);
                        }
                    }
                    break;
                }
                break;
            case 20:
                ud3 ud3Var = (ud3) this.b;
                ArrayList arrayList7 = ud3Var.n3;
                xd3 xd3Var = ud3Var.z3;
                if (!(view instanceof nd3) || i < 0 || i >= arrayList7.size()) {
                    if (view instanceof hod) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(xd3Var.getParentActivity());
                        alertDialog$Builder3.a.V = qo6.M0(2131745650, null);
                        alertDialog$Builder3.a.X = qo6.M0(2131745651, null);
                        alertDialog$Builder3.j(qo6.M0(2131745679, null), new qd3(ud3Var));
                        alertDialog$Builder3.g(qo6.M0(2131752532, null), null);
                        df dfVar2 = alertDialog$Builder3.a;
                        xd3Var.showDialog(dfVar2);
                        TextView textView3 = (TextView) dfVar2.d(-1);
                        if (textView3 != null) {
                            qsd.X(textView3, ord.k7, null);
                            break;
                        }
                    }
                } else {
                    pd3 pd3Var = (pd3) arrayList7.get(i);
                    if (pd3Var != null) {
                        int i20 = pd3Var.h;
                        if (i20 >= 0) {
                            ud3Var.t3[i20] = !r2[i20];
                            ud3Var.M1(true);
                            break;
                        } else if (i20 == -2) {
                            xd3Var.presentFragment(new DataAutoDownloadActivity(ud3Var.j3 - 1));
                            break;
                        }
                    }
                }
                break;
            case 21:
                ((oo3) this.b).i((wm3) view, false);
                break;
            case 22:
                yr3 yr3Var = (yr3) this.b;
                if (view instanceof hs5) {
                    hs5 hs5Var = (hs5) view;
                    if (hs5Var.I) {
                        ip3 ip3Var = yr3Var.Y;
                        if (ip3Var != null) {
                            ip3Var.a.q5(hs5Var.getDialogId(), view);
                            break;
                        }
                    }
                }
                ip3 ip3Var2 = yr3Var.Y;
                if (ip3Var2 != null) {
                    zp3 zp3Var = ip3Var2.a;
                    long longValue = ((Long) view.getTag()).longValue();
                    if (zp3Var.q2) {
                        if (zp3Var.P5(longValue)) {
                            if (zp3Var.N2.isEmpty()) {
                                zp3Var.r3(longValue, 0L, true, null);
                                break;
                            } else {
                                zp3Var.t3(longValue, zp3Var.H2(longValue, null));
                                zp3Var.G5();
                                aVar = ((e) zp3Var).actionBar;
                                aVar.t(true);
                                break;
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        if (dm3.D(longValue)) {
                            bundle3.putLong("user_id", longValue);
                        } else {
                            bundle3.putLong("chat_id", -longValue);
                        }
                        zp3Var.m3();
                        if (an.S1() && zp3Var.i0 != null) {
                            int i21 = 0;
                            while (true) {
                                yp3[] yp3VarArr = zp3Var.i0;
                                if (i21 < yp3VarArr.length) {
                                    eo3 eo3Var = yp3VarArr[i21].d;
                                    zp3Var.u2.a = longValue;
                                    eo3Var.s = longValue;
                                    i21++;
                                } else {
                                    int i22 = kq7.A5;
                                    zp3Var.O5(512, true);
                                }
                            }
                        }
                        if (zp3Var.s2 != null) {
                            if (zp3Var.getMessagesController().C(bundle3, zp3Var, null, null)) {
                                zp3Var.getNotificationCenter().k(4, new Object[0]);
                                zp3Var.presentFragment(new rx1(bundle3));
                                break;
                            }
                        } else if (zp3Var.getMessagesController().C(bundle3, zp3Var, null, null)) {
                            zp3Var.presentFragment(new rx1(bundle3));
                            break;
                        }
                    }
                }
                break;
            case 23:
                h34 h34Var = (h34) this.b;
                y34 y34Var = h34Var.r;
                Object E = h34Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                }
                mhe mheVar = y34Var.x1;
                if (mheVar != null) {
                    mheVar.g(botInlineResult, document, Boolean.TRUE);
                }
                y34Var.dismiss();
                break;
            case 24:
                n34 n34Var = (n34) this.b;
                y34 y34Var2 = n34Var.s;
                m34 m34Var = n34Var.c;
                if (i >= 0) {
                    n34Var.d.getClass();
                    if (RecyclerView.X(view).f != 4) {
                        ArrayList arrayList8 = m34Var.s;
                        ArrayList arrayList9 = m34Var.w;
                        TLRPC.Document document2 = i < arrayList8.size() ? (TLRPC.Document) m34Var.s.get(i) : null;
                        if (document2 == y34Var2.n1) {
                            t61 t61Var = y34Var2.y1;
                            if (t61Var != null) {
                                t61Var.run();
                            }
                            y34Var2.dismiss();
                            break;
                        } else {
                            long longValue2 = i >= arrayList9.size() ? 0L : ((Long) arrayList9.get(i)).longValue();
                            if (document2 == null && (view instanceof b34) && (pnVar = ((b34) view).d) != null) {
                                document2 = pnVar.e;
                            }
                            if (document2 == null && longValue2 != 0) {
                                document2 = pn.e(y34Var2.a, longValue2);
                            }
                            if (document2 != null) {
                                mhe mheVar2 = y34Var2.x1;
                                if (mheVar2 != null) {
                                    mheVar2.g(m34Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                                }
                                y34Var2.dismiss();
                                break;
                            }
                        }
                    }
                }
                break;
            case 25:
                j94 j94Var = ((u74) this.b).J;
                int i23 = j94Var.g1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList10 = new ArrayList();
                    e eVar2 = j94Var.c2;
                    ArrayList arrayList11 = q57.e0(i23).w0[1];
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
                    q57.e0(i23).g1(true, true);
                    i54 i54Var = new i54(eVar2, j94Var.getContext(), eVar2 == null ? j94Var.d2 : eVar2.getResourceProvider(), arrayList10);
                    if (i4 >= 0) {
                        i54Var.H1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(i54Var);
                        break;
                    } else {
                        i54Var.show();
                        break;
                    }
                }
                break;
            case 26:
                j94 j94Var2 = ((b94) this.b).w;
                j94Var2.x1.g(new nae(j94Var2.getContext(), new f74(j94Var2), j94Var2.B1, j94Var2.C1, j94Var2.D1, (TLRPC.StickerSetCovered) view.getTag(), j94Var2.d2));
                break;
            case 27:
                ((wm4) this.b).n0(i, view);
                break;
            case 28:
                a(i, view);
                break;
            default:
                nn4 nn4Var = (nn4) this.b;
                ArrayList arrayList12 = nn4Var.Y1;
                int i25 = i - 1;
                if (i25 >= 0 && i25 < arrayList12.size()) {
                    rn4 rn4Var = (rn4) arrayList12.get(i25);
                    int i26 = rn4Var.a;
                    if (i26 == 7) {
                        nn4Var.dismiss();
                        nn4Var.q1.presentFragment(new wm4(nn4Var.S1, rn4Var.m));
                        break;
                    } else if (i26 == 8) {
                        nn4Var.U0();
                        break;
                    }
                }
                break;
        }
    }
}
