// default package

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ie(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ol olVar;
        int i;
        int i2;
        Integer num;
        View view2;
        int S;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        byte b3 = 1;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((pw7) obj2).setValue(i3);
                ((fe) obj).run();
                break;
            case 1:
                jk1 jk1Var = (jk1) obj2;
                c9b c9bVar = (c9b) obj;
                yj1 yj1Var = jk1Var.G0;
                if (view.isEnabled() && !yj1Var.R && !jk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (jk1Var.B0 <= currentTime) {
                        if (jk1Var.N0 >= kh7.s1(i3).n4.B2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            qj1 qj1Var = new qj1(jk1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.a0 = (byte) 1;
                            twoStepVerificationActivity.c0 = qj1Var;
                            yj1Var.setLoading(true);
                            twoStepVerificationActivity.x0(new rj1(jk1Var, c9bVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            c41.b0(c9bVar).M(jk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), pl.P2(ag6.G((int) kh7.s1(i3).n4.B2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new pj1(jk1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        jk1Var.P0 = c41.b0(c9bVar).Q(R.raw.timer_3, 36, pl.U2(ag6.a0(null, null, 2131752925, zt0.x0(jk1Var.B0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                bw1 bw1Var = (bw1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (bw1Var.m1 != null && bw1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                bw1 bw1Var2 = (bw1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (bw1Var2.v5 != null && i3 < arrayList.size()) {
                    bw1Var2.Ta(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((rz4) obj2).c(new he(obj, i3, (byte) 23));
                break;
            case 5:
                p52 p52Var = (p52) obj2;
                hvb hvbVar = (hvb) obj;
                ny5 I = ny5.I(p52Var, hvbVar, p52Var.O);
                I.g0 = true;
                I.b(R.drawable.msg_addbot, ag6.M0(2131742729, null), new qj7((Object) p52Var, i3, (Object) hvbVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, ag6.M0(2131742797, null), new e52(p52Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -pl.M(48.0f));
                I.c0();
                break;
            case 6:
                lg3 lg3Var = (lg3) obj2;
                ahc ahcVar = (ahc) obj;
                if (!lg3Var.T0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = lg3Var.n2;
                    boolean z2 = r5 ^ 1;
                    tL_chatBannedRights.send_media = z2;
                    tL_chatBannedRights.send_photos = z2;
                    tL_chatBannedRights.send_videos = z2;
                    tL_chatBannedRights.send_stickers = z2;
                    tL_chatBannedRights.send_gifs = z2;
                    tL_chatBannedRights.send_inline = z2;
                    tL_chatBannedRights.send_games = z2;
                    tL_chatBannedRights.send_audios = z2;
                    tL_chatBannedRights.send_docs = z2;
                    tL_chatBannedRights.send_voices = z2;
                    tL_chatBannedRights.send_roundvideos = z2;
                    tL_chatBannedRights.embed_links = z2;
                    tL_chatBannedRights.send_polls = z2;
                    tL_chatBannedRights.send_reactions = z2;
                    lg3Var.X0();
                    ahcVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg3Var.getContext());
                    String M0 = ag6.M0(2131743315, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131743314, null);
                    alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                    qdVar.show();
                    break;
                }
            case 7:
                ((rl3) obj2).V3(i3, (ny5) obj);
                break;
            case 8:
                cm5 cm5Var = (cm5) obj2;
                cm5Var.n = i3;
                cm5Var.b.e(false, view.getLeft());
                cm5Var.c.e(false, view.getRight());
                ((tj7) obj).a(i3);
                cm5Var.invalidate();
                break;
            case 9:
                ((qn6) obj2).o0(i3, (ny5) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                c99[] c99VarArr = (c99[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    c99VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                v18 v18Var = (v18) obj2;
                v18Var.a(i3);
                v18Var.b.w().i(i3 - 1, true);
                v18Var.b.s((u11) obj);
                break;
            case 12:
                zd8 zd8Var = (zd8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = zd8Var.C1;
                e eVar = zd8Var.o1;
                int i5 = zd8Var.v1;
                if (i3 < i5 || i3 >= zd8Var.w1) {
                    int i6 = zd8Var.x1;
                    olVar = (i3 < i6 || i3 >= zd8Var.y1) ? null : (ol) zd8Var.B1.get(i3 - i6);
                } else {
                    olVar = (ol) arrayList2.get(i3 - i5);
                }
                if (olVar != null) {
                    if (!zd8Var.z1) {
                        olVar.d = !olVar.d;
                        if (i3 >= zd8Var.v1 && i3 < zd8Var.w1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((ol) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            zd8Var.n1.setEnabled(z);
                            zd8Var.y0();
                        }
                        ((xd8) viewGroup).setChecked(olVar.d);
                        break;
                    } else {
                        int i8 = olVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{ag6.M0(2131751724, null)}, new wh((Object) zd8Var, (Object) olVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = olVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    l11.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                l11.u(eVar.getParentActivity(), "mailto:" + olVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + olVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                ef4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                ana anaVar = (ana) obj2;
                e eVar2 = (e) obj;
                di2 di2Var = anaVar.G;
                di2Var.a(!di2Var.a.q, true);
                boolean z3 = di2Var.a.q;
                c41 b0 = c41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750207;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750206;
                }
                b0.P(i, ag6.M0(i2, null)).j();
                anaVar.d.h = Boolean.valueOf(z3);
                if (anaVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(anaVar.I, true);
                    anaVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = kh7.s1(i3).j1(anaVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new cq7(anaVar, eVar2, (byte) 16));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((n8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((xz9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                g34 g34Var = (g34) obj;
                g8a g8aVar = ((f7a) obj2).c;
                if (!g34Var.e && !nic.h(g8aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new mr8(g8aVar.d1, g8aVar.getContext(), g8aVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        d7a d7aVar = g8aVar.i0;
                        if (i9 >= d7aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((d7aVar.getChildAt(i9) instanceof k7a) && (S = RecyclerView.S((view2 = d7aVar.getChildAt(i9)))) >= 0 && g8aVar.z0.get(S) == i3) {
                            num = Integer.valueOf(S);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        g8aVar.h(num.intValue(), view2);
                    }
                    p04.z0(null, g34Var.b, false, null, null);
                    g8aVar.C0.add(Long.valueOf(g34Var.b.id));
                    g8aVar.B(true, true, true);
                    break;
                }
                break;
            case 16:
                ooa ooaVar = (ooa) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                bqa bqaVar = ooaVar.f;
                e eVar3 = bqaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                ooaVar.E(false);
                ooaVar.s(i3);
                if (ooaVar.d.isEmpty()) {
                    bqaVar.S1(true);
                    bqaVar.z();
                }
                eVar3.getNotificationCenter().k(rt7.i3, Long.valueOf(-bqaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new r3a((Object) ooaVar, (Object) chat, (byte) 21), null);
                break;
            case 17:
                usa usaVar = (usa) obj;
                nsa nsaVar = ((tsa) obj2).a;
                if (!usaVar.t()) {
                    if (!usaVar.D0) {
                        d6 d6Var = nsaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        nsaVar.setSearchItem(usaVar);
                        nsaVar.U(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = nsaVar.k0;
                    if (d6Var2 == null || d6Var2.a()) {
                        usaVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                l11.u((Context) obj2, "https://" + kh7.s1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((y75) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                mgc mgcVar = (mgc) obj2;
                mgcVar.e.a(true, true);
                kh7.s1(i3).R1().f(false, (ArrayList) obj, new hr0(mgcVar, i3, (byte) 5));
                break;
            case 21:
                ((pw9) obj).a(Integer.valueOf(i3));
                ((kyc) obj2).setSelected(i3);
                break;
            case 22:
                ((g3d) obj2).a(i3, ((f3d) obj).h);
                break;
            case 23:
                b61 b61Var = (b61) obj2;
                ly0 ly0Var = (ly0) obj;
                if (!b61Var.R) {
                    rn2 rn2Var = q4d.d;
                    if (rn2Var != null && ((byte[]) rn2Var.f) != null) {
                        b61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new qc(r5), new h85(b61Var, ly0Var, i10, view, rn2Var));
                        break;
                    } else {
                        ef4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                tla.l0 = i3;
                SharedPreferences.Editor edit = kh7.e1().edit();
                edit.putInt("searchEngineType", tla.l0);
                edit.apply();
                ((dsb) ((View) obj2)).w(s2a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ ie(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ie(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
