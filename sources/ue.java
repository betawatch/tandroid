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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                ((oy7) obj2).setValue(i3);
                ((se) obj).run();
                break;
            case 1:
                vk1 vk1Var = (vk1) obj2;
                sbb sbbVar = (sbb) obj;
                kk1 kk1Var = vk1Var.G0;
                if (view.isEnabled() && !kk1Var.R && !vk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (vk1Var.B0 <= currentTime) {
                        if (vk1Var.N0 >= lj7.s1(i3).n4.z2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.Z = (byte) 1;
                            twoStepVerificationActivity.b0 = bk1Var;
                            kk1Var.setLoading(true);
                            twoStepVerificationActivity.y0(new ck1(vk1Var, sbbVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            m41.b0(sbbVar).M(vk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), bm.Q2(hi6.G((int) lj7.s1(i3).n4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ak1(vk1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        vk1Var.P0 = m41.b0(sbbVar).Q(R.raw.timer_3, 36, bm.V2(hi6.a0(null, null, 2131752927, ju0.y0(vk1Var.B0 - currentTime)))).j();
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
                ((o15) obj2).c(new be(obj, i3, (byte) 24));
                break;
            case 5:
                u52 u52Var = (u52) obj2;
                yxb yxbVar = (yxb) obj;
                s06 I = s06.I(u52Var, yxbVar, u52Var.O);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, hi6.M0(2131742690, null), new pl7((Object) u52Var, i3, (Object) yxbVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, hi6.M0(2131742758, null), new j52(u52Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -bm.M(48.0f));
                I.c0();
                break;
            case 6:
                hh3 hh3Var = (hh3) obj2;
                rjc rjcVar = (rjc) obj;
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
                    rjcVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh3Var.getContext());
                    String M0 = hi6.M0(2131743277, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = hi6.M0(2131743276, null);
                    alertDialog$Builder.j(hi6.M0(2131747473, null), null);
                    deVar.show();
                    break;
                }
            case 7:
                ((om3) obj2).W3(i3, (s06) obj);
                break;
            case 8:
                io5 io5Var = (io5) obj2;
                io5Var.n = i3;
                io5Var.b.e(false, view.getLeft());
                io5Var.c.e(false, view.getRight());
                ((sl7) obj).a(i3);
                io5Var.invalidate();
                break;
            case 9:
                ((yp6) obj2).p0(i3, (s06) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                lb9[] lb9VarArr = (lb9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    lb9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                d48 d48Var = (d48) obj2;
                d48Var.a(i3);
                d48Var.b.w().i(i3 - 1, true);
                d48Var.b.s((e21) obj);
                break;
            case 12:
                hg8 hg8Var = (hg8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = hg8Var.C1;
                e eVar = hg8Var.o1;
                int i5 = hg8Var.v1;
                if (i3 < i5 || i3 >= hg8Var.w1) {
                    int i6 = hg8Var.x1;
                    amVar = (i3 < i6 || i3 >= hg8Var.y1) ? null : (am) hg8Var.B1.get(i3 - i6);
                } else {
                    amVar = (am) arrayList2.get(i3 - i5);
                }
                if (amVar != null) {
                    if (!hg8Var.z1) {
                        amVar.d = !amVar.d;
                        if (i3 >= hg8Var.v1 && i3 < hg8Var.w1) {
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
                            hg8Var.n1.setEnabled(z);
                            hg8Var.y0();
                        }
                        ((fg8) viewGroup).setChecked(amVar.d);
                        break;
                    } else {
                        int i8 = amVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{hi6.M0(2131751726, null)}, new ii((Object) hg8Var, (Object) amVar, (byte) 8));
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
                                bg4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                lpa lpaVar = (lpa) obj2;
                e eVar2 = (e) obj;
                yi2 yi2Var = lpaVar.H;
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
                b0.P(i, hi6.M0(i2, null)).j();
                lpaVar.d.h = Boolean.valueOf(z3);
                if (lpaVar.J >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(lpaVar.J, true);
                    lpaVar.J = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = lj7.s1(i3).j1(lpaVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new cs7(lpaVar, eVar2, (byte) 16));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((d2a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                c44 c44Var = (c44) obj;
                maa maaVar = ((k9a) obj2).c;
                if (!c44Var.e && !dlc.h(maaVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new rt8(maaVar.d1, maaVar.getContext(), maaVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        i9a i9aVar = maaVar.i0;
                        if (i9 >= i9aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((i9aVar.getChildAt(i9) instanceof p9a) && (T = RecyclerView.T((view2 = i9aVar.getChildAt(i9)))) >= 0 && maaVar.z0.get(T) == i3) {
                            num = Integer.valueOf(T);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        maaVar.h(num.intValue(), view2);
                    }
                    l14.z0(null, c44Var.b, false, null, null);
                    maaVar.C0.add(Long.valueOf(c44Var.b.id));
                    maaVar.B(true, true, true);
                    break;
                }
                break;
            case 16:
                bra braVar = (bra) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                qsa qsaVar = braVar.f;
                e eVar3 = qsaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                braVar.E(false);
                braVar.s(i3);
                if (braVar.d.isEmpty()) {
                    qsaVar.S1(true);
                    qsaVar.z();
                }
                eVar3.getNotificationCenter().k(rv7.i3, Long.valueOf(-qsaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new ara(braVar, chat, r5), null);
                break;
            case 17:
                iva ivaVar = (iva) obj;
                bva bvaVar = ((hva) obj2).a;
                if (!ivaVar.t()) {
                    if (!ivaVar.D0) {
                        d6 d6Var = bvaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        bvaVar.setSearchItem(ivaVar);
                        bvaVar.U(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = bvaVar.k0;
                    if (d6Var2 == null || d6Var2.a()) {
                        ivaVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                v11.u((Context) obj2, "https://" + lj7.s1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((ba5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                cjc cjcVar = (cjc) obj2;
                cjcVar.e.a(true, true);
                lj7.s1(i3).R1().f(false, (ArrayList) obj, new sr0(cjcVar, i3, (byte) 6));
                break;
            case 21:
                ((q3d) obj).a(Integer.valueOf(i3));
                ((d1d) obj2).setSelected(i3);
                break;
            case 22:
                ((b6d) obj2).a(i3, ((a6d) obj).h);
                break;
            case 23:
                o61 o61Var = (o61) obj2;
                vy0 vy0Var = (vy0) obj;
                if (!o61Var.R) {
                    mo2 mo2Var = m7d.d;
                    if (mo2Var != null && ((byte[]) mo2Var.f) != null) {
                        o61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new tc(r5), new ka5(o61Var, vy0Var, i10, view, mo2Var));
                        break;
                    } else {
                        bg4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                goa.l0 = i3;
                SharedPreferences.Editor edit = lj7.e1().edit();
                edit.putInt("searchEngineType", goa.l0);
                edit.apply();
                ((wub) ((View) obj2)).w(y4a.a().a, true);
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
