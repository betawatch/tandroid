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
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_payments_toggleChatStarGiftNotifications;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        int U;
        byte b = this.a;
        byte b2 = 5;
        byte b3 = 2;
        boolean z = false;
        byte b4 = 1;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((uz7) obj2).setValue(i3);
                ((se) obj).run();
                break;
            case 1:
                sk1 sk1Var = (sk1) obj2;
                pdb pdbVar = (pdb) obj;
                hk1 hk1Var = sk1Var.G0;
                if (view.isEnabled() && !hk1Var.R && !sk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (sk1Var.B0 <= currentTime) {
                        if (sk1Var.N0 >= pk7.u1(i3).n4.F2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            yj1 yj1Var = new yj1(sk1Var, twoStepVerificationActivity, b3);
                            twoStepVerificationActivity.Z = (byte) 1;
                            twoStepVerificationActivity.b0 = yj1Var;
                            hk1Var.setLoading(true);
                            twoStepVerificationActivity.y0(new zj1(sk1Var, pdbVar, twoStepVerificationActivity, b3));
                            break;
                        } else {
                            j41.b0(pdbVar).M(sk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), bm.R2(wi6.G((int) pk7.u1(i3).n4.F2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new xj1(sk1Var, i3, b4), null)).j();
                            break;
                        }
                    } else {
                        sk1Var.P0 = j41.b0(pdbVar).Q(R.raw.timer_3, 36, bm.W2(wi6.a0(null, null, 2131752927, fu0.y0(sk1Var.B0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                zv1 zv1Var = (zv1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (zv1Var.n1 != null && zv1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                zv1 zv1Var2 = (zv1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (zv1Var2.w5 != null && i3 < arrayList.size()) {
                    zv1Var2.Sa(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((y15) obj2).c(new be(obj, i3, (byte) 24));
                break;
            case 5:
                o52 o52Var = (o52) obj2;
                k0c k0cVar = (k0c) obj;
                g16 I = g16.I(o52Var, k0cVar, o52Var.O);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, wi6.M0(2131742608, null), new um7((Object) o52Var, i3, (Object) k0cVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, wi6.M0(2131742677, null), new d52(o52Var, b4), false);
                I.s = (short) 0;
                I.d0(0.0f, -bm.M(48.0f));
                I.c0();
                break;
            case 6:
                eh3 eh3Var = (eh3) obj2;
                jmc jmcVar = (jmc) obj;
                if (!eh3Var.U0()) {
                    r6 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = eh3Var.n2;
                    boolean z2 = r6 ^ 1;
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
                    eh3Var.Y0();
                    jmcVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eh3Var.getContext());
                    String M0 = wi6.M0(2131743196, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131743195, null);
                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                    deVar.show();
                    break;
                }
            case 7:
                ((om3) obj2).W3(i3, (g16) obj);
                break;
            case 8:
                wo5 wo5Var = (wo5) obj2;
                wo5Var.n = i3;
                wo5Var.b.f(false, view.getLeft());
                wo5Var.c.f(false, view.getRight());
                ((xm7) obj).a(i3);
                wo5Var.invalidate();
                break;
            case 9:
                ((qq6) obj2).p0(i3, (g16) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                kd9[] kd9VarArr = (kd9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    kd9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                v58 v58Var = (v58) obj2;
                v58Var.a(i3);
                v58Var.b.w().i(i3 - 1, true);
                v58Var.b.s((b21) obj);
                break;
            case 12:
                zh8 zh8Var = (zh8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = zh8Var.C1;
                e eVar = zh8Var.o1;
                int i5 = zh8Var.v1;
                if (i3 < i5 || i3 >= zh8Var.w1) {
                    int i6 = zh8Var.x1;
                    amVar = (i3 < i6 || i3 >= zh8Var.y1) ? null : (am) zh8Var.B1.get(i3 - i6);
                } else {
                    amVar = (am) arrayList2.get(i3 - i5);
                }
                if (amVar != null) {
                    if (!zh8Var.z1) {
                        amVar.d = !amVar.d;
                        if (i3 >= zh8Var.v1 && i3 < zh8Var.w1) {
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
                            zh8Var.n1.setEnabled(z);
                            zh8Var.z0();
                        }
                        ((xh8) viewGroup).setChecked(amVar.d);
                        break;
                    } else {
                        int i8 = amVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{wi6.M0(2131751723, null)}, new ii((Object) zh8Var, (Object) amVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = amVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    s11.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                s11.u(eVar.getParentActivity(), "mailto:" + amVar.c(false));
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
                mra mraVar = (mra) obj2;
                e eVar2 = (e) obj;
                yi2 yi2Var = mraVar.H;
                yi2Var.a(!yi2Var.a.q, true);
                boolean z3 = yi2Var.a.q;
                j41 b0 = j41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750168;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750167;
                }
                b0.P(i, wi6.M0(i2, null)).j();
                mraVar.d.h = Boolean.valueOf(z3);
                if (mraVar.J >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(mraVar.J, true);
                    mraVar.J = -1;
                }
                TLMethod_payments_toggleChatStarGiftNotifications tLMethod_payments_toggleChatStarGiftNotifications = new TLMethod_payments_toggleChatStarGiftNotifications();
                tLMethod_payments_toggleChatStarGiftNotifications.peer = pk7.u1(i3).l1(mraVar.c);
                tLMethod_payments_toggleChatStarGiftNotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_payments_toggleChatStarGiftNotifications, new ze7(mraVar, eVar2, (byte) 19));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((z3a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                b44 b44Var = (b44) obj;
                jca jcaVar = ((iba) obj2).c;
                if (!b44Var.e && !znc.h(jcaVar.W).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new lv8(jcaVar.d1, jcaVar.getContext(), jcaVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        gba gbaVar = jcaVar.i0;
                        if (i9 >= gbaVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((gbaVar.getChildAt(i9) instanceof nba) && (U = RecyclerView.U((view2 = gbaVar.getChildAt(i9)))) >= 0 && jcaVar.z0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        jcaVar.g(num.intValue(), view2);
                    }
                    l14.A0(null, b44Var.b, false, null, null);
                    jcaVar.C0.add(Long.valueOf(b44Var.b.id));
                    jcaVar.A(true, true, true);
                    break;
                }
                break;
            case 16:
                xsa xsaVar = (xsa) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                kua kuaVar = xsaVar.f;
                e eVar3 = kuaVar.h1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                xsaVar.E(false);
                xsaVar.s(i3);
                if (xsaVar.d.isEmpty()) {
                    kuaVar.S1(true);
                    kuaVar.z();
                }
                eVar3.getNotificationCenter().k(xw7.l3, Long.valueOf(-kuaVar.Z0));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new qma(xsaVar, chat, b2), null);
                break;
            case 17:
                kxa kxaVar = (kxa) obj;
                dxa dxaVar = ((jxa) obj2).a;
                if (!kxaVar.t()) {
                    if (!kxaVar.D0) {
                        d6 d6Var = dxaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        dxaVar.setSearchItem(kxaVar);
                        dxaVar.T(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = dxaVar.k0;
                    if (d6Var2 == null || d6Var2.a()) {
                        kxaVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                s11.u((Context) obj2, "https://" + pk7.u1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((la5) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                ulc ulcVar = (ulc) obj2;
                ulcVar.e.a(true, true);
                pk7.u1(i3).T1().f(false, (ArrayList) obj, new qr0(ulcVar, i3, (byte) 5));
                break;
            case 21:
                ((wxc) obj).a(Integer.valueOf(i3));
                ((n4d) obj2).setSelected(i3);
                break;
            case 22:
                ((m9d) obj2).a(i3, ((l9d) obj).h);
                break;
            case 23:
                l61 l61Var = (l61) obj2;
                ry0 ry0Var = (ry0) obj;
                if (!l61Var.R) {
                    ko2 ko2Var = xad.d;
                    if (ko2Var != null && ((byte[]) ko2Var.f) != null) {
                        l61Var.setLoading(true);
                        TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
                        tLMethod_messages_requestUrlAuth.flags |= 4;
                        tLMethod_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tLMethod_messages_requestUrlAuth, new tc(r6), new ua5(l61Var, ry0Var, i10, view, ko2Var));
                        break;
                    } else {
                        zf4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                hqa.k0 = i3;
                SharedPreferences.Editor edit = pk7.e1().edit();
                edit.putInt("searchEngineType", hqa.k0);
                edit.apply();
                ((gxb) ((View) obj2)).w(x6a.a().a, true);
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
