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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ af(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 23;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gm gmVar;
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
                ((ns7) obj2).setValue(i3);
                ((xe) obj).run();
                break;
            case 1:
                jk1 jk1Var = (jk1) obj2;
                q4b q4bVar = (q4b) obj;
                yj1 yj1Var = jk1Var.G0;
                if (view.isEnabled() && !yj1Var.R && !jk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (jk1Var.B0 <= currentTime) {
                        if (jk1Var.N0 >= ye7.t1(i3).m4.y2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            pj1 pj1Var = new pj1(jk1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.a0 = (byte) 1;
                            twoStepVerificationActivity.c0 = pj1Var;
                            yj1Var.setLoading(true);
                            twoStepVerificationActivity.x0(new qj1(jk1Var, q4bVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            d41.b0(q4bVar).M(jk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), hm.N2(nd6.G((int) ye7.t1(i3).m4.y2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new oj1(jk1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        jk1Var.P0 = d41.b0(q4bVar).Q(R.raw.timer_3, 36, hm.S2(nd6.a0(null, null, 2131752901, au0.x0(jk1Var.B0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                zv1 zv1Var = (zv1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (zv1Var.m1 != null && zv1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                zv1 zv1Var2 = (zv1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (zv1Var2.v5 != null && i3 < arrayList.size()) {
                    zv1Var2.Ua(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((rx4) obj2).c(new ze(obj, i3, (byte) 23));
                break;
            case 5:
                i52 i52Var = (i52) obj2;
                wqb wqbVar = (wqb) obj;
                bw5 G = bw5.G(i52Var, wqbVar, i52Var.y);
                G.W = true;
                G.b(R.drawable.msg_addbot, nd6.M0(2131742756, null), new eh7((Object) i52Var, i3, (Object) wqbVar, (byte) 15), false);
                G.b(R.drawable.menu_comments, nd6.M0(2131742824, null), new b52(i52Var, r5), false);
                G.s = (short) 0;
                G.b0(0.0f, -hm.L(48.0f));
                G.a0();
                break;
            case 6:
                vf3 vf3Var = (vf3) obj2;
                ncc nccVar = (ncc) obj;
                if (!vf3Var.Z0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = vf3Var.r2;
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
                    vf3Var.d1();
                    nccVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vf3Var.getContext());
                    String M0 = nd6.M0(2131743342, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131743341, null);
                    alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                    ieVar.show();
                    break;
                }
            case 7:
                ((bl3) obj2).V3(i3, (bw5) obj);
                break;
            case 8:
                tj5 tj5Var = (tj5) obj2;
                tj5Var.n = i3;
                tj5Var.b.e(false, view.getLeft());
                tj5Var.c.e(false, view.getRight());
                ((hh7) obj).a(i3);
                tj5Var.invalidate();
                break;
            case 9:
                ((fl6) obj2).o0(i3, (bw5) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                y49[] y49VarArr = (y49[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    y49VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                xx7 xx7Var = (xx7) obj2;
                xx7Var.a(i3);
                xx7Var.b.w().i(i3 - 1, true);
                xx7Var.b.s((v11) obj);
                break;
            case 12:
                aa8 aa8Var = (aa8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = aa8Var.G1;
                e eVar = aa8Var.s1;
                int i5 = aa8Var.z1;
                if (i3 < i5 || i3 >= aa8Var.A1) {
                    int i6 = aa8Var.B1;
                    gmVar = (i3 < i6 || i3 >= aa8Var.C1) ? null : (gm) aa8Var.F1.get(i3 - i6);
                } else {
                    gmVar = (gm) arrayList2.get(i3 - i5);
                }
                if (gmVar != null) {
                    if (!aa8Var.D1) {
                        gmVar.d = !gmVar.d;
                        if (i3 >= aa8Var.z1 && i3 < aa8Var.A1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((gm) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            aa8Var.r1.setEnabled(z);
                            aa8Var.E0();
                        }
                        ((y98) viewGroup).setChecked(gmVar.d);
                        break;
                    } else {
                        int i8 = gmVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{nd6.M0(2131751700, null)}, new oi((Object) aa8Var, (Object) gmVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = gmVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    m11.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                m11.u(eVar.getParentActivity(), "mailto:" + gmVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + gmVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                fd4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                xia xiaVar = (xia) obj2;
                e eVar2 = (e) obj;
                vh2 vh2Var = xiaVar.G;
                vh2Var.a(!vh2Var.a.q, true);
                boolean z3 = vh2Var.a.q;
                d41 b0 = d41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750183;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750182;
                }
                b0.P(i, nd6.M0(i2, null)).j();
                xiaVar.d.h = Boolean.valueOf(z3);
                if (xiaVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(xiaVar.I, true);
                    xiaVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = ye7.t1(i3).k1(xiaVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new un7(xiaVar, eVar2, (byte) 16));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((zv9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                h24 h24Var = (h24) obj;
                g4a g4aVar = ((f3a) obj2).c;
                if (!h24Var.e && !aec.h(g4aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new jn8(g4aVar.d1, g4aVar.getContext(), g4aVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        d3a d3aVar = g4aVar.i0;
                        if (i9 >= d3aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((d3aVar.getChildAt(i9) instanceof k3a) && (S = RecyclerView.S((view2 = d3aVar.getChildAt(i9)))) >= 0 && g4aVar.z0.get(S) == i3) {
                            num = Integer.valueOf(S);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        g4aVar.h(num.intValue(), view2);
                    }
                    qz3.F0(null, h24Var.b, false, null, null);
                    g4aVar.C0.add(Long.valueOf(h24Var.b.id));
                    g4aVar.B(true, true, true);
                    break;
                }
                break;
            case 16:
                lka lkaVar = (lka) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                zla zlaVar = lkaVar.f;
                e eVar3 = zlaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                lkaVar.E(false);
                lkaVar.s(i3);
                if (lkaVar.d.isEmpty()) {
                    zlaVar.N1(true);
                    zlaVar.y();
                }
                eVar3.getNotificationCenter().k(203, Long.valueOf(-zlaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new naa((Object) lkaVar, (Object) chat, (byte) 7), null);
                break;
            case 17:
                m11.u((Context) obj2, "https://" + ye7.t1(i3).N2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 18:
                ((p55) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 19:
                zbc zbcVar = (zbc) obj2;
                zbcVar.e.a(true, true);
                ye7.t1(i3).S1().f(false, (ArrayList) obj, new jr0(zbcVar, i3, (byte) 5));
                break;
            case 20:
                ((kk9) obj).a(Integer.valueOf(i3));
                ((ttc) obj2).setSelected(i3);
                break;
            case 21:
                ((jyc) obj2).a(i3, ((iyc) obj).h);
                break;
            case 22:
                c61 c61Var = (c61) obj2;
                my0 my0Var = (my0) obj;
                if (!c61Var.R) {
                    hn2 hn2Var = szc.d;
                    if (hn2Var != null && ((byte[]) hn2Var.f) != null) {
                        c61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new lc(r5), new y55(c61Var, my0Var, i10, view, hn2Var));
                        break;
                    } else {
                        fd4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                rha.m0 = i3;
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.putInt("searchEngineType", rha.m0);
                edit.apply();
                ((tnb) ((View) obj2)).w(ty9.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ af(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ af(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
