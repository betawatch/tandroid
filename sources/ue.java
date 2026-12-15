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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ue(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        am amVar;
        int i;
        int i2;
        Integer num;
        View view2;
        int T;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        byte b3 = 1;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ly7) obj2).setValue(i3);
                ((se) obj).run();
                break;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                pbb pbbVar = (pbb) obj;
                kk1 kk1Var = vk1Var.G0;
                if (view.isEnabled() && !kk1Var.R && !vk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (vk1Var.B0 <= currentTime) {
                        if (vk1Var.N0 >= ij7.s1(i3).n4.z2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.Z = (byte) 1;
                            twoStepVerificationActivity.b0 = bk1Var;
                            kk1Var.setLoading(true);
                            twoStepVerificationActivity.y0(new ck1(vk1Var, pbbVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            m41.b0(pbbVar).M(vk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), bm.Q2(fi6.G((int) ij7.s1(i3).n4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ak1(vk1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        vk1Var.P0 = m41.b0(pbbVar).Q(R.raw.timer_3, 36, bm.V2(fi6.a0(null, null, 2131752927, ju0.y0(vk1Var.B0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                gw1 gw1Var = (gw1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (gw1Var.m1 != null && gw1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                gw1 gw1Var2 = (gw1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (gw1Var2.v5 != null && i3 < arrayList.size()) {
                    gw1Var2.Qa(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((m15) obj2).c(new be(obj, i3, (byte) 24));
                break;
            case 5:
                u52 u52Var = (u52) obj2;
                rxb rxbVar = (rxb) obj;
                q06 I = q06.I(u52Var, rxbVar, u52Var.O);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, fi6.M0(2131742690, null), new ml7((Object) u52Var, i3, (Object) rxbVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, fi6.M0(2131742758, null), new j52(u52Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -bm.M(48.0f));
                I.c0();
                break;
            case 6:
                hh3 hh3Var = (hh3) obj2;
                kjc kjcVar = (kjc) obj;
                if (!hh3Var.T0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = hh3Var.n2;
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
                    hh3Var.X0();
                    kjcVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh3Var.getContext());
                    String M0 = fi6.M0(2131743277, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = fi6.M0(2131743276, null);
                    alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                    deVar.show();
                    break;
                }
            case 7:
                ((nm3) obj2).W3(i3, (q06) obj);
                break;
            case 8:
                go5 go5Var = (go5) obj2;
                go5Var.n = i3;
                go5Var.b.e(false, view.getLeft());
                go5Var.c.e(false, view.getRight());
                ((pl7) obj).a(i3);
                go5Var.invalidate();
                break;
            case 9:
                ((wp6) obj2).p0(i3, (q06) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                ib9[] ib9VarArr = (ib9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    ib9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                z38 z38Var = (z38) obj2;
                z38Var.a(i3);
                z38Var.b.w().i(i3 - 1, true);
                z38Var.b.s((e21) obj);
                break;
            case 12:
                eg8 eg8Var = (eg8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = eg8Var.C1;
                e eVar = eg8Var.o1;
                int i5 = eg8Var.v1;
                if (i3 < i5 || i3 >= eg8Var.w1) {
                    int i6 = eg8Var.x1;
                    amVar = (i3 < i6 || i3 >= eg8Var.y1) ? null : (am) eg8Var.B1.get(i3 - i6);
                } else {
                    amVar = (am) arrayList2.get(i3 - i5);
                }
                if (amVar != null) {
                    if (!eg8Var.z1) {
                        amVar.d = !amVar.d;
                        if (i3 >= eg8Var.v1 && i3 < eg8Var.w1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((am) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            eg8Var.n1.setEnabled(z);
                            eg8Var.y0();
                        }
                        ((cg8) viewGroup).setChecked(amVar.d);
                        break;
                    } else {
                        int i8 = amVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{fi6.M0(2131751726, null)}, new ii((Object) eg8Var, (Object) amVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = amVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    v11.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                v11.u(eVar.getParentActivity(), "mailto:" + amVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + amVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                zf4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                ipa ipaVar = (ipa) obj2;
                e eVar2 = (e) obj;
                yi2 yi2Var = ipaVar.H;
                yi2Var.a(!yi2Var.a.q, true);
                boolean z3 = yi2Var.a.q;
                m41 b0 = m41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750205;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750204;
                }
                b0.P(i, fi6.M0(i2, null)).j();
                ipaVar.d.h = Boolean.valueOf(z3);
                if (ipaVar.J >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(ipaVar.J, true);
                    ipaVar.J = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = ij7.s1(i3).j1(ipaVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new zr7(ipaVar, eVar2, (byte) 16));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((a2a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                a44 a44Var = (a44) obj;
                jaa jaaVar = ((h9a) obj2).c;
                if (!a44Var.e && !wkc.h(jaaVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new ot8(jaaVar.d1, jaaVar.getContext(), jaaVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        f9a f9aVar = jaaVar.i0;
                        if (i9 >= f9aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((f9aVar.getChildAt(i9) instanceof m9a) && (T = RecyclerView.T((view2 = f9aVar.getChildAt(i9)))) >= 0 && jaaVar.z0.get(T) == i3) {
                            num = Integer.valueOf(T);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        jaaVar.h(num.intValue(), view2);
                    }
                    j14.z0(null, a44Var.b, false, null, null);
                    jaaVar.C0.add(Long.valueOf(a44Var.b.id));
                    jaaVar.B(true, true, true);
                    break;
                }
                break;
            case 16:
                xqa xqaVar = (xqa) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                nsa nsaVar = xqaVar.f;
                e eVar3 = nsaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                xqaVar.E(false);
                xqaVar.s(i3);
                if (xqaVar.d.isEmpty()) {
                    nsaVar.S1(true);
                    nsaVar.z();
                }
                eVar3.getNotificationCenter().k(ov7.i3, Long.valueOf(-nsaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new ty9((Object) xqaVar, (Object) chat, (byte) 29), null);
                break;
            case 17:
                fva fvaVar = (fva) obj;
                yua yuaVar = ((eva) obj2).a;
                if (!fvaVar.t()) {
                    if (!fvaVar.D0) {
                        d6 d6Var = yuaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        yuaVar.setSearchItem(fvaVar);
                        yuaVar.U(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = yuaVar.k0;
                    if (d6Var2 == null || d6Var2.a()) {
                        fvaVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                v11.u((Context) obj2, "https://" + ij7.s1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((z95) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                vic vicVar = (vic) obj2;
                vicVar.e.a(true, true);
                ij7.s1(i3).R1().f(false, (ArrayList) obj, new sr0(vicVar, i3, (byte) 6));
                break;
            case 21:
                ((kq9) obj).a(Integer.valueOf(i3));
                ((u0d) obj2).setSelected(i3);
                break;
            case 22:
                ((r5d) obj2).a(i3, ((q5d) obj).h);
                break;
            case 23:
                o61 o61Var = (o61) obj2;
                vy0 vy0Var = (vy0) obj;
                if (!o61Var.R) {
                    mo2 mo2Var = c7d.d;
                    if (mo2Var != null && ((byte[]) mo2Var.f) != null) {
                        o61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new tc(r5), new ia5(o61Var, vy0Var, i10, view, mo2Var));
                        break;
                    } else {
                        zf4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                doa.l0 = i3;
                SharedPreferences.Editor edit = ij7.e1().edit();
                edit.putInt("searchEngineType", doa.l0);
                edit.apply();
                ((pub) ((View) obj2)).w(v4a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ ue(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ue(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
