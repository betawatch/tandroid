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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u implements me9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        ki4 ki4Var = (ki4) this.b;
        ArrayList arrayList = ki4Var.V1;
        int i2 = i - 1;
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        oi4 oi4Var = (oi4) arrayList.get(i2);
        int i3 = oi4Var.a;
        if (i3 == 7) {
            ki4Var.dismiss();
            ki4Var.n1.presentFragment(new uh4(ki4Var.P1, oi4Var.m));
        } else if (i3 == 8) {
            ki4Var.T0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // me9
    public final void d(int i, View view) {
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        TLRPC.StickerSet stickerSet;
        rc0 rc0Var;
        TLRPC.Chat chat;
        String M0;
        String a0;
        hub hubVar;
        n03 n03Var;
        a aVar;
        TLRPC.Document document;
        pm pmVar;
        TLRPC.StickerSet stickerSet2;
        oi4 oi4Var;
        m41 b0;
        int i2;
        int i3 = 3;
        byte b = 2;
        int i4 = -1;
        Object obj = null;
        TLRPC.BotInlineResult botInlineResult = null;
        r7 = null;
        r7 = null;
        k03 O = null;
        obj = null;
        byte b2 = 0;
        b2 = 0;
        switch (this.a) {
            case 0:
                ((b1) this.b).M2.G(i - 1);
                break;
            case 1:
                ((f0) this.b).X1.G(i - 1);
                break;
            case 2:
                ((ec) this.b).I0(i);
                break;
            case 3:
                at atVar = (at) this.b;
                if (i >= 0 && i < atVar.h.size()) {
                    byte b3 = ((ys) atVar.h.get(i)).d;
                    if (b3 == 1) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings = atVar.d;
                        boolean z = !globalPrivacySettings.keep_archived_unmuted;
                        globalPrivacySettings.keep_archived_unmuted = z;
                        ((ftb) view).setChecked(z);
                        atVar.c = true;
                        break;
                    } else if (b3 == 4) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = atVar.d;
                        boolean z2 = !globalPrivacySettings2.keep_archived_folders;
                        globalPrivacySettings2.keep_archived_folders = z2;
                        ((ftb) view).setChecked(z2);
                        atVar.c = true;
                        break;
                    } else if (b3 == 7) {
                        if (!atVar.getUserConfig().p() && !atVar.getMessagesController().n4.V0.f && !atVar.d.archive_and_mute_new_noncontact_peers) {
                            w31 w31Var = new w31(atVar.getParentActivity(), atVar.getResourceProvider());
                            w31Var.b.setText(am.Q2(jh6.M0(2131743440, null), jwb.vj, 0, new c1(atVar, (byte) 19), null));
                            w31Var.b.setSingleLine(false);
                            w31Var.b.setPadding(0, am.M(4.0f), 0, am.M(4.0f));
                            w31Var.a.setImageResource(R.drawable.msg_settings_premium);
                            e41.g(atVar, w31Var, 3500).j();
                            int i5 = -atVar.e;
                            atVar.e = i5;
                            am.D3(i5, view, null);
                            gy0.E.a();
                            break;
                        } else {
                            TLRPC.GlobalPrivacySettings globalPrivacySettings3 = atVar.d;
                            boolean z3 = !globalPrivacySettings3.archive_and_mute_new_noncontact_peers;
                            globalPrivacySettings3.archive_and_mute_new_noncontact_peers = z3;
                            ((ftb) view).setChecked(z3);
                            atVar.c = true;
                            break;
                        }
                    }
                }
                break;
            case 4:
                ft ftVar = (ft) this.b;
                if (i >= ftVar.y && i < ftVar.E && ftVar.getParentActivity() != null) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) ftVar.h.get(i - ftVar.y);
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
                    adb adbVar = new adb(ftVar.getParentActivity(), ftVar, inputStickerSet, null, null, null);
                    adbVar.S1 = new dt(ftVar, view, stickerSetCovered);
                    ftVar.showDialog(adbVar);
                    break;
                }
                break;
            case 5:
                zw9 zw9Var = (zw9) this.b;
                if (i == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zw9Var.getParentActivity());
                    alertDialog$Builder.a.S = jh6.M0(2131753907, null);
                    alertDialog$Builder.e(new CharSequence[]{jh6.M0(2131753906, null), jh6.M0(2131753905, null)}, new y30(zw9Var, b2));
                    zw9Var.showDialog(alertDialog$Builder.a);
                    break;
                }
                break;
            case 6:
                sc0 sc0Var = (sc0) this.b;
                is isVar = sc0Var.j3;
                wc0 wc0Var = sc0Var.l3;
                if (view instanceof tc0) {
                    tc0 tc0Var = (tc0) view;
                    if (!tc0Var.d) {
                        rc0 rc0Var2 = tc0Var.a;
                        sc0Var.i3 = rc0Var2.a;
                        wc0Var.a.b(rc0Var2, false);
                        if (isVar != null) {
                            isVar.f();
                        }
                        wc0Var.u0();
                        break;
                    }
                }
                if (sc0Var.i3 != 1 && (rc0Var = sc0Var.k3) != null) {
                    sc0Var.i3 = 1;
                    wc0Var.a.b(rc0Var, true);
                    if (isVar != null) {
                        isVar.f();
                    }
                    wc0Var.u0();
                    break;
                } else if (wc0Var.R == null) {
                    if (!wc0Var.a.w) {
                        wc0Var.o0(true, true, true);
                    }
                    rc0 rc0Var3 = wc0Var.a.h;
                    boolean[] zArr = {false};
                    am.X2(wc0Var.getParentActivity(), wc0Var.getClassGuid());
                    jc0 jc0Var = new jc0(wc0Var, wc0Var.getParentActivity());
                    wc0Var.R = jc0Var;
                    jc0Var.F();
                    wc0Var.R.J0 = false;
                    wc0Var.h = true;
                    wc0Var.e.setBackground(new BitmapDrawable(wc0Var.getParentActivity().getResources(), am.k2(12.0f, 10, wc0Var.fragmentView)));
                    wc0Var.h = false;
                    wc0Var.e.setVisibility(0);
                    wc0Var.e.setAlpha(0.0f);
                    wc0Var.f = true;
                    wc0Var.fragmentView.invalidate();
                    wc0Var.e.animate().setListener(new kc0(wc0Var, (byte) 0)).alpha(1.0f).setDuration(200L).start();
                    wc0Var.e0 = new rc0();
                    lc0 lc0Var = new lc0(wc0Var.getParentActivity(), false, new hc0(wc0Var, b));
                    rc0 rc0Var4 = wc0Var.a.h;
                    if (rc0Var4 != null) {
                        rc0 rc0Var5 = wc0Var.e0;
                        int i6 = rc0Var4.f;
                        rc0Var5.f = i6;
                        lc0Var.e(i6, 3);
                        rc0 rc0Var6 = wc0Var.e0;
                        int i7 = wc0Var.a.h.e;
                        rc0Var6.e = i7;
                        lc0Var.e(i7, 2);
                        rc0 rc0Var7 = wc0Var.e0;
                        int i8 = wc0Var.a.h.d;
                        rc0Var7.d = i8;
                        lc0Var.e(i8, 1);
                        rc0 rc0Var8 = wc0Var.e0;
                        int i9 = wc0Var.a.h.c;
                        rc0Var8.c = i9;
                        lc0Var.e(i9, 0);
                    }
                    rc0 rc0Var9 = wc0Var.e0;
                    if (rc0Var9.f != 0) {
                        i3 = 4;
                    } else if (rc0Var9.e == 0) {
                        i3 = rc0Var9.d != 0 ? 2 : 1;
                    }
                    lc0Var.f(-1, 4, i3, false);
                    wc0Var.a.b(wc0Var.e0, true);
                    wc0Var.u0();
                    LinearLayout linearLayout = new LinearLayout(wc0Var.getParentActivity());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(0, am.M(8.0f), 0, 0);
                    linearLayout.addView(lc0Var);
                    FrameLayout frameLayout = new FrameLayout(wc0Var.getParentActivity());
                    frameLayout.setBackground(awb.f(jwb.Di, 8.0f));
                    TextView textView = new TextView(wc0Var.getParentActivity());
                    ku2.q(14.0f, 1, 2131745188, textView, null);
                    textView.setGravity(17);
                    textView.setTypeface(am.o());
                    hxb.X(textView, jwb.Hi, null);
                    frameLayout.addView(textView, b1f.e(-2, -2, 17));
                    linearLayout.addView(frameLayout, b1f.d(-1, 48.0f, 0, 16.0f, -8.0f, 16.0f, 16.0f));
                    frameLayout.setOnClickListener(new t(wc0Var, zArr, (byte) 22));
                    jc0 jc0Var2 = wc0Var.R;
                    jc0Var2.N = linearLayout;
                    jc0Var2.O0 = true;
                    jc0Var2.n0 = false;
                    jc0Var2.show();
                    wc0Var.isLightStatusBar();
                    break;
                }
                break;
            case 7:
                ps0 ps0Var = (ps0) this.b;
                zna znaVar = ps0Var.a0;
                e eVar = znaVar.a;
                if (view instanceof hra) {
                    ca7 messageObject = ((hra) view).getMessageObject();
                    if (znaVar.H.F1) {
                        if (znaVar.c(messageObject)) {
                            znaVar.g(messageObject);
                            break;
                        } else {
                            znaVar.e(messageObject);
                            break;
                        }
                    } else {
                        ukb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                        Context context = ps0Var.getContext();
                        int f1 = messageObject.f1();
                        zdb zdbVar = ps0Var.a;
                        ueb a = ueb.a(ps0Var.f);
                        if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).s1) {
                            b2 = am.M(68.0f);
                        }
                        a.s += b2;
                        orCreateStoryViewer.G(context, f1, zdbVar, a);
                        break;
                    }
                }
                break;
            case 8:
                dj1 dj1Var = (dj1) this.b;
                ArrayList arrayList = dj1Var.c;
                zwb zwbVar = dj1Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    lg2 lg2Var = (lg2) arrayList.get(i);
                    dj1Var.a(lg2Var.a(), true);
                    if (view.getLeft() < am.M(24.0f) + zwbVar.getPaddingLeft()) {
                        zwbVar.A0(-((am.M(48.0f) + zwbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                    } else if (view.getWidth() + view.getLeft() > (zwbVar.getMeasuredWidth() - zwbVar.getPaddingRight()) - am.M(24.0f)) {
                        zwbVar.A0(gp9.f(48.0f, zwbVar.getMeasuredWidth() - zwbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                    }
                    xkc xkcVar = dj1Var.r;
                    if (xkcVar != null) {
                        xkcVar.a(lg2Var.a());
                        break;
                    }
                }
                break;
            case 9:
                a92 a92Var = (a92) this.b;
                x82 x82Var = a92Var.O;
                b32 b32Var = a92Var.d;
                df9 adapter = a92Var.L.getAdapter();
                y82 y82Var = a92Var.P;
                if (adapter == y82Var) {
                    ArrayList arrayList2 = y82Var.d;
                    int i10 = i - 1;
                    if (i10 >= 0 && i10 < arrayList2.size()) {
                        obj = arrayList2.get(i10);
                    }
                } else {
                    int S = x82Var.S(i);
                    int Q = x82Var.Q(i);
                    if (Q >= 0 && S >= 0) {
                        obj = x82Var.O(S, Q);
                    }
                }
                if (obj instanceof y89) {
                    if (djc.h(b32Var.N2).p()) {
                        y89 y89Var = (y89) obj;
                        ck.X(b32Var.N2, b32Var.k0(), y89Var.a(), new tx1((Object) a92Var, (Object) y89Var, (byte) 6));
                        break;
                    } else if (b32Var.k1 != null) {
                        new os8(b32Var.k1, a92Var.getContext(), b32Var.N2, true, 31, false, null).show();
                        break;
                    }
                }
                break;
            case 10:
                kc2 kc2Var = (kc2) this.b;
                boolean z4 = kc2Var.s;
                if (kc2Var.getParentActivity() != null) {
                    df9 adapter2 = kc2Var.b.getAdapter();
                    jc2 jc2Var = kc2Var.e;
                    if (adapter2 == jc2Var) {
                        chat = (TLRPC.Chat) jc2Var.d.get(i);
                    } else {
                        int i11 = kc2Var.H;
                        chat = (i < i11 || i >= kc2Var.I) ? null : (TLRPC.Chat) kc2Var.w.get(i - i11);
                    }
                    if (chat != null) {
                        if (!z4 || kc2Var.h.linked_chat_id != 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chat.id);
                            kc2Var.presentFragment(new hw1(bundle));
                            break;
                        } else {
                            kc2Var.g0(chat, true);
                            break;
                        }
                    } else if (i == kc2Var.G) {
                        if (!z4 || kc2Var.h.linked_chat_id != 0) {
                            if (!kc2Var.w.isEmpty()) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) kc2Var.w.get(0);
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(kc2Var.getParentActivity());
                                if (z4) {
                                    M0 = jh6.M0(2131751330, null);
                                    a0 = jh6.a0("DiscussionUnlinkChannelAlert", null, 2131751331, chat2.title);
                                } else {
                                    M0 = jh6.M0(2131751332, null);
                                    a0 = jh6.a0("DiscussionUnlinkGroupAlert", null, 2131751329, chat2.title);
                                }
                                alertDialog$Builder2.a.S = M0;
                                alertDialog$Builder2.a.U = am.V2(a0);
                                alertDialog$Builder2.j(jh6.M0(2131751333, null), new bf1((Object) kc2Var, (byte) 23));
                                alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                ce ceVar = alertDialog$Builder2.a;
                                kc2Var.showDialog(ceVar);
                                TextView textView2 = (TextView) ceVar.d(-1);
                                if (textView2 != null) {
                                    hxb.X(textView2, jwb.q7, null);
                                    break;
                                }
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putLongArray("result", new long[]{kc2Var.getUserConfig().e()});
                            bundle2.putInt("chatType", 4);
                            TLRPC.Chat chat3 = kc2Var.f;
                            if (chat3 != null) {
                                bundle2.putString("title", jh6.a0("GroupCreateDiscussionDefaultName", null, 2131749184, chat3.title));
                            }
                            ji5 ji5Var = new ji5(bundle2);
                            ji5Var.X = new cc2(kc2Var);
                            kc2Var.presentFragment(ji5Var);
                            break;
                        }
                    }
                }
                break;
            case 11:
                cf2 cf2Var = (cf2) this.b;
                ArrayList arrayList3 = cf2Var.n;
                if (i > 2) {
                    fc0 fc0Var = (fc0) view;
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) arrayList3.get(i - 3);
                    boolean contains = cf2Var.d.contains(tL_availableReaction.reaction);
                    boolean z5 = !contains;
                    ArrayList arrayList4 = cf2Var.d;
                    String str = tL_availableReaction.reaction;
                    if (contains) {
                        arrayList4.remove(str);
                        if (cf2Var.d.isEmpty()) {
                            bf2 bf2Var = cf2Var.h;
                            if (bf2Var != null) {
                                bf2Var.q(2, arrayList3.size() + 1);
                            }
                            cf2Var.b0(2, true);
                        }
                    } else {
                        arrayList4.add(str);
                    }
                    Switch r0 = fc0Var.c;
                    if (r0 != null) {
                        r0.c(z5, true);
                    }
                    mi2 mi2Var = fc0Var.d;
                    if (mi2Var != null) {
                        mi2Var.a(z5, true);
                        break;
                    }
                }
                break;
            case 12:
                mg2 mg2Var = (mg2) this.b;
                ye9 ye9Var = mg2Var.r1;
                kg2 kg2Var = mg2Var.m1;
                if (kg2Var.d.get(i) != mg2Var.B1 && mg2Var.G1 == null) {
                    mg2Var.B1 = (lg2) kg2Var.d.get(i);
                    mg2Var.H0();
                    kg2Var.E(i);
                    mg2Var.b.postDelayed(new og0(mg2Var, i, b), 100L);
                    for (int i12 = 0; i12 < ye9Var.getChildCount(); i12++) {
                        jzb jzbVar = (jzb) ye9Var.getChildAt(i12);
                        if (jzbVar != view && (hubVar = jzbVar.K) != null) {
                            am.r(hubVar);
                            jzbVar.K.run();
                        }
                    }
                    if (!((lg2) kg2Var.d.get(i)).a.a) {
                        ((jzb) view).e();
                    }
                    mg2Var.P0(true);
                    break;
                }
                break;
            case 13:
                bi2 bi2Var = (bi2) this.b;
                ggc G = bi2Var.V1.G(i - 1);
                if (G != null) {
                    d61 d61Var = bi2Var.Q1;
                    if (!d61Var.h(G)) {
                        int i13 = G.d;
                        if (i13 == -1) {
                            bi2Var.W1 = true;
                            d61Var.h = true;
                            bi2Var.V1.O(true);
                            bi2Var.T0(true);
                            break;
                        } else {
                            int i14 = bi2.b2;
                            if (i13 == -2) {
                                bi2Var.W1 = false;
                                d61Var.h = false;
                                bi2Var.V1.O(true);
                                bi2Var.T0(true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 14:
                xkc xkcVar2 = ((en2) this.b).c;
                if (xkcVar2 != null) {
                    xkcVar2.a((an2) an2.a().get(i));
                    break;
                }
                break;
            case 15:
                jp2 jp2Var = (jp2) this.b;
                int i15 = jp2Var.O1.G(i - 1).d;
                if (i15 == 151) {
                    jp2Var.U0(false);
                    break;
                } else if (i15 == 150) {
                    jp2Var.U0(true);
                    break;
                }
                break;
            case 16:
                ry2 ry2Var = (ry2) this.b;
                TLRPC.StickerSetCovered stickerSetCovered2 = ((uy2) view).d;
                vy2 vy2Var = ry2Var.a;
                l73 reactionsWindow = vy2Var.P.getReactionsWindow();
                if (reactionsWindow != null && !reactionsWindow.r) {
                    reactionsWindow.d();
                }
                if (stickerSetCovered2 instanceof TLRPC.TL_stickerSetNoCovered) {
                    fdb.c(null, vy2Var.c0, vy2Var.z.getContext(), new ia2(ry2Var, (byte) 12));
                    break;
                } else {
                    ty2 ty2Var = vy2Var.l;
                    if (ty2Var != null) {
                        ty2Var.s(stickerSetCovered2.set, TextUtils.join("", vy2Var.o));
                    }
                    vy2Var.d();
                    break;
                }
                break;
            case 17:
                o03 o03Var = (o03) this.b;
                if (o03Var.f && o03Var.e) {
                    z42 z42Var = o03Var.d;
                    ArrayList arrayList5 = z42Var.e;
                    if (arrayList5 != null && i >= 0 && i < arrayList5.size()) {
                        O = (k03) z42Var.e.get(i);
                    }
                } else {
                    int S2 = o03Var.c.S(i);
                    int Q2 = o03Var.c.Q(i);
                    if (Q2 >= 0 && S2 >= 0) {
                        O = o03Var.c.O(S2, Q2);
                    }
                }
                if (i >= 0) {
                    o03Var.finishFragment();
                    if (O != null && (n03Var = o03Var.r) != null) {
                        n03Var.D(O);
                        break;
                    }
                }
                break;
            case 18:
                n33 n33Var = (n33) this.b;
                ye9 ye9Var2 = n33Var.j1;
                if (i > 3) {
                    n33Var.U1 = (TLRPC.Peer) n33Var.P1.get(i - 4);
                    if (view instanceof mi5) {
                        ((mi5) view).c(true, true);
                    }
                    for (int i16 = 0; i16 < ye9Var2.getChildCount(); i16++) {
                        View childAt = ye9Var2.getChildAt(i16);
                        if (childAt != view && (childAt instanceof mi5)) {
                            ((mi5) childAt).c(false, true);
                        }
                    }
                    break;
                }
                break;
            case 19:
                eb3 eb3Var = (eb3) this.b;
                ArrayList arrayList6 = eb3Var.l3;
                hb3 hb3Var = eb3Var.x3;
                if (!(view instanceof xa3) || i < 0 || i >= arrayList6.size()) {
                    if (view instanceof btb) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(hb3Var.getParentActivity());
                        alertDialog$Builder3.a.S = jh6.M0(2131745744, null);
                        alertDialog$Builder3.a.U = jh6.M0(2131745745, null);
                        alertDialog$Builder3.j(jh6.M0(2131745773, null), new ab3(eb3Var));
                        alertDialog$Builder3.g(jh6.M0(2131752564, null), null);
                        ce ceVar2 = alertDialog$Builder3.a;
                        hb3Var.showDialog(ceVar2);
                        TextView textView3 = (TextView) ceVar2.d(-1);
                        if (textView3 != null) {
                            hxb.X(textView3, jwb.q7, null);
                            break;
                        }
                    }
                } else {
                    za3 za3Var = (za3) arrayList6.get(i);
                    if (za3Var != null) {
                        int i17 = za3Var.h;
                        if (i17 >= 0) {
                            eb3Var.r3[i17] = !r2[i17];
                            eb3Var.K1(true);
                            break;
                        } else if (i17 == -2) {
                            hb3Var.presentFragment(new DataAutoDownloadActivity(eb3Var.h3 - 1));
                            break;
                        }
                    }
                }
                break;
            case 20:
                ((pk3) this.b).i((xi3) view, false);
                break;
            case 21:
                yn3 yn3Var = (yn3) this.b;
                if (view instanceof rl5) {
                    rl5 rl5Var = (rl5) view;
                    if (rl5Var.F) {
                        jl3 jl3Var = yn3Var.V;
                        if (jl3Var != null) {
                            jl3Var.a.j5(rl5Var.getDialogId(), view);
                            break;
                        }
                    }
                }
                jl3 jl3Var2 = yn3Var.V;
                if (jl3Var2 != null) {
                    am3 am3Var = jl3Var2.a;
                    long longValue = ((Long) view.getTag()).longValue();
                    if (am3Var.n2) {
                        if (am3Var.I5(longValue)) {
                            if (am3Var.K2.isEmpty()) {
                                am3Var.k3(longValue, 0L, true, null);
                                break;
                            } else {
                                am3Var.m3(longValue, am3Var.A2(longValue, null));
                                am3Var.z5();
                                aVar = ((e) am3Var).actionBar;
                                aVar.s(true);
                                break;
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        if (fi3.D(longValue)) {
                            bundle3.putLong("user_id", longValue);
                        } else {
                            bundle3.putLong("chat_id", -longValue);
                        }
                        am3Var.f3();
                        if (am.R1() && am3Var.f0 != null) {
                            int i18 = 0;
                            while (true) {
                                zl3[] zl3VarArr = am3Var.f0;
                                if (i18 < zl3VarArr.length) {
                                    fk3 fk3Var = zl3VarArr[i18].d;
                                    am3Var.r2.a = longValue;
                                    fk3Var.s = longValue;
                                    i18++;
                                } else {
                                    int i19 = li7.w5;
                                    am3Var.H5(512, true);
                                }
                            }
                        }
                        if (am3Var.p2 != null) {
                            if (am3Var.getMessagesController().C(bundle3, am3Var, null, null)) {
                                am3Var.getNotificationCenter().k(4, new Object[0]);
                                am3Var.presentFragment(new hw1(bundle3));
                                break;
                            }
                        } else if (am3Var.getMessagesController().C(bundle3, am3Var, null, null)) {
                            am3Var.presentFragment(new hw1(bundle3));
                            break;
                        }
                    }
                }
                break;
            case 22:
                ty3 ty3Var = (ty3) this.b;
                kz3 kz3Var = ty3Var.r;
                Object E = ty3Var.c.E(i);
                if (E instanceof TLRPC.BotInlineResult) {
                    botInlineResult = (TLRPC.BotInlineResult) E;
                    document = botInlineResult.document;
                } else if (E instanceof TLRPC.Document) {
                    document = (TLRPC.Document) E;
                }
                tkc tkcVar = kz3Var.u1;
                if (tkcVar != null) {
                    tkcVar.k(botInlineResult, document, Boolean.TRUE);
                }
                kz3Var.dismiss();
                break;
            case 23:
                zy3 zy3Var = (zy3) this.b;
                kz3 kz3Var2 = zy3Var.s;
                yy3 yy3Var = zy3Var.c;
                if (i >= 0) {
                    zy3Var.d.getClass();
                    if (RecyclerView.V(view).f != 4) {
                        ArrayList arrayList7 = yy3Var.s;
                        ArrayList arrayList8 = yy3Var.w;
                        TLRPC.Document document2 = i < arrayList7.size() ? (TLRPC.Document) yy3Var.s.get(i) : null;
                        if (document2 == kz3Var2.k1) {
                            i51 i51Var = kz3Var2.v1;
                            if (i51Var != null) {
                                i51Var.run();
                            }
                            kz3Var2.dismiss();
                            break;
                        } else {
                            long longValue2 = i >= arrayList8.size() ? 0L : ((Long) arrayList8.get(i)).longValue();
                            if (document2 == null && (view instanceof oy3) && (pmVar = ((oy3) view).d) != null) {
                                document2 = pmVar.e;
                            }
                            if (document2 == null && longValue2 != 0) {
                                document2 = pm.e(kz3Var2.a, longValue2);
                            }
                            if (document2 != null) {
                                tkc tkcVar2 = kz3Var2.u1;
                                if (tkcVar2 != null) {
                                    tkcVar2.k(yy3Var.f.get(Long.valueOf(document2.id)), document2, Boolean.FALSE);
                                }
                                kz3Var2.dismiss();
                                break;
                            }
                        }
                    }
                }
                break;
            case 24:
                y44 y44Var = ((i34) this.b).G;
                int i20 = y44Var.d1;
                if (view.getTag() instanceof TLRPC.StickerSetCovered) {
                    TLRPC.StickerSetCovered stickerSetCovered3 = (TLRPC.StickerSetCovered) view.getTag();
                    ArrayList arrayList9 = new ArrayList();
                    e eVar2 = y44Var.Z1;
                    ArrayList arrayList10 = rx6.d0(i20).t0[1];
                    for (int i21 = 0; i21 < arrayList10.size(); i21++) {
                        TLRPC.StickerSetCovered stickerSetCovered4 = (TLRPC.StickerSetCovered) arrayList10.get(i21);
                        if (stickerSetCovered4 != null && stickerSetCovered4.set != null) {
                            TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                            TLRPC.StickerSet stickerSet3 = stickerSetCovered4.set;
                            tL_inputStickerSetID.id = stickerSet3.id;
                            tL_inputStickerSetID.access_hash = stickerSet3.access_hash;
                            arrayList9.add(tL_inputStickerSetID);
                            if (stickerSetCovered3 != null && (stickerSet2 = stickerSetCovered3.set) != null && stickerSet2.id == stickerSetCovered4.set.id) {
                                i4 = i21;
                            }
                        }
                    }
                    rx6.d0(i20).f1(true, true);
                    w04 w04Var = new w04(eVar2, y44Var.getContext(), eVar2 == null ? y44Var.a2 : eVar2.getResourceProvider(), arrayList9);
                    if (i4 >= 0) {
                        w04Var.E1 = i4;
                    }
                    if (eVar2 != null) {
                        eVar2.showDialog(w04Var);
                        break;
                    } else {
                        w04Var.show();
                        break;
                    }
                }
                break;
            case 25:
                y44 y44Var2 = ((q44) this.b).w;
                y44Var2.u1.g(new kec(y44Var2.getContext(), new t24(y44Var2), y44Var2.y1, y44Var2.z1, y44Var2.A1, (TLRPC.StickerSetCovered) view.getTag(), y44Var2.a2));
                break;
            case 26:
                ((uh4) this.b).g0(i, view);
                break;
            case 27:
                yi4 yi4Var = (yi4) this.b;
                if (yi4Var.getParentActivity() != null && (oi4Var = (oi4) yi4Var.Q.get(i)) != null) {
                    View.OnClickListener onClickListener = oi4Var.c;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        break;
                    } else {
                        int i22 = oi4Var.a;
                        if (i22 == 1) {
                            ajc ajcVar = (ajc) view;
                            yi4Var.C0(oi4Var, ajcVar.getName(), ajcVar.getCurrentObject(), oi4Var.g);
                            break;
                        } else if (i22 == 7) {
                            g04 g04Var = new g04(yi4Var, oi4Var, (byte) 28);
                            if (yi4Var.c.x.f) {
                                yi4Var.z0(g04Var, false);
                                break;
                            } else {
                                g04Var.run();
                                break;
                            }
                        } else if (i22 == 8 || (i22 == 4 && oi4Var.k == R.drawable.msg2_link2)) {
                            qh7 qh7Var = yi4Var.r;
                            gy0 gy0Var = gy0.E;
                            if (!yi4Var.s || !yi4Var.c.x.f) {
                                if (!TextUtils.isEmpty(yi4Var.x) || !TextUtils.isEmpty(qh7Var.b)) {
                                    int i23 = yi4Var.E;
                                    int i24 = li7.w5;
                                    if ((i23 & (-1537)) == 0 && yi4Var.H.isEmpty() && !yi4Var.G.isEmpty()) {
                                        yi4Var.z0(new zh4(yi4Var, (byte) 1), false);
                                        break;
                                    }
                                }
                                float f = -yi4Var.R;
                                yi4Var.R = f;
                                am.D3(f, view, null);
                                gy0Var.a();
                                if (TextUtils.isEmpty(yi4Var.x) && TextUtils.isEmpty(qh7Var.b)) {
                                    b0 = m41.b0(yi4Var);
                                    i2 = 2131750721;
                                } else {
                                    int i25 = yi4Var.E;
                                    int i26 = li7.w5;
                                    if ((i25 & (-1537)) != 0) {
                                        if (yi4Var.H.isEmpty()) {
                                            b0 = m41.b0(yi4Var);
                                            i2 = 2131750719;
                                        } else {
                                            b0 = m41.b0(yi4Var);
                                            i2 = 2131750718;
                                        }
                                    } else if (yi4Var.G.isEmpty()) {
                                        b0 = m41.b0(yi4Var);
                                        i2 = 2131750722;
                                    } else {
                                        b0 = m41.b0(yi4Var);
                                        i2 = 2131750720;
                                    }
                                }
                                gwb.x(null, i2, b0, null);
                                break;
                            } else {
                                float f2 = -yi4Var.R;
                                yi4Var.R = f2;
                                am.D3(f2, view, null);
                                gy0Var.a();
                                yi4Var.w = true;
                                xl5 xl5Var = yi4Var.S;
                                if ((xl5Var == null || !xl5Var.W) && (yi4Var.fragmentView instanceof FrameLayout)) {
                                    xl5 xl5Var2 = new xl5(yi4Var.getParentActivity(), 1);
                                    xl5Var2.q(true);
                                    xl5Var2.d = 2300L;
                                    xl5Var2.U = true;
                                    xl5Var2.e = true;
                                    xl5Var2.n(11.0f, 6.0f, 11.0f, 7.0f);
                                    xl5Var2.v0 = -am.M(10.0f);
                                    yi4Var.S = xl5Var2;
                                    xl5Var2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                                    xl5Var2.l(yi4Var.getBaseSimpleGlass().c);
                                    xl5Var2.u(jh6.M0(2131750734, null));
                                    xl5Var2.r0 = new nh(xl5Var2, b);
                                    ((FrameLayout) yi4Var.fragmentView).addView(xl5Var2, b1f.e(-1, ru7.f2, 55));
                                    xl5Var2.y(yi4Var.c, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 28:
                a(i, view);
                break;
            default:
                kk4 kk4Var = (kk4) this.b;
                if (view instanceof wma) {
                    kk4Var.e(i, view, ((wma) view).getMessage(), 0);
                    break;
                } else if (view instanceof zma) {
                    kk4Var.e(i, view, ((zma) view).getMessage(), 0);
                    break;
                } else if (view instanceof rma) {
                    kk4Var.e(i, view, ((rma) view).getMessage(), 0);
                    break;
                } else if (view instanceof zy2) {
                    kk4Var.e(i, view, ((zy2) view).getMessageObject(), 0);
                    break;
                } else if (view instanceof xh3) {
                    kk4Var.e(i, view, ((xh3) view).getMessage(), 0);
                    break;
                }
                break;
        }
    }
}
