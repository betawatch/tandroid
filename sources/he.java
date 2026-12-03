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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ he(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nl nlVar;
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
                ((ev7) obj2).setValue(i3);
                ((ee) obj).run();
                break;
            case 1:
                jk1 jk1Var = (jk1) obj2;
                o7b o7bVar = (o7b) obj;
                yj1 yj1Var = jk1Var.G0;
                if (view.isEnabled() && !yj1Var.R && !jk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (jk1Var.B0 <= currentTime) {
                        if (jk1Var.N0 >= yg7.s1(i3).l4.A2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            qj1 qj1Var = new qj1(jk1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.a0 = (byte) 1;
                            twoStepVerificationActivity.c0 = qj1Var;
                            yj1Var.setLoading(true);
                            twoStepVerificationActivity.x0(new rj1(jk1Var, o7bVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            b41.b0(o7bVar).M(jk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), ol.O2(of6.G((int) yg7.s1(i3).l4.A2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new pj1(jk1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        jk1Var.P0 = b41.b0(o7bVar).Q(R.raw.timer_3, 36, ol.T2(of6.a0(null, null, 2131752925, yt0.x0(jk1Var.B0 - currentTime)))).j();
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
                ((hz4) obj2).c(new ge(obj, i3, (byte) 23));
                break;
            case 5:
                p52 p52Var = (p52) obj2;
                rtb rtbVar = (rtb) obj;
                by5 I = by5.I(p52Var, rtbVar, p52Var.O);
                I.b0 = true;
                I.b(R.drawable.msg_addbot, of6.M0(2131742774, null), new ej7((Object) p52Var, i3, (Object) rtbVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, of6.M0(2131742842, null), new e52(p52Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -ol.M(48.0f));
                I.c0();
                break;
            case 6:
                lg3 lg3Var = (lg3) obj2;
                kfc kfcVar = (kfc) obj;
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
                    kfcVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg3Var.getContext());
                    String M0 = of6.M0(2131743360, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = of6.M0(2131743359, null);
                    alertDialog$Builder.j(of6.M0(2131747545, null), null);
                    pdVar.show();
                    break;
                }
            case 7:
                ((rl3) obj2).V3(i3, (by5) obj);
                break;
            case 8:
                tl5 tl5Var = (tl5) obj2;
                tl5Var.n = i3;
                tl5Var.b.e(false, view.getLeft());
                tl5Var.c.e(false, view.getRight());
                ((hj7) obj).a(i3);
                tl5Var.invalidate();
                break;
            case 9:
                ((en6) obj2).o0(i3, (by5) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                s79[] s79VarArr = (s79[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    s79VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                n08 n08Var = (n08) obj2;
                n08Var.a(i3);
                n08Var.b.w().i(i3 - 1, true);
                n08Var.b.s((t11) obj);
                break;
            case 12:
                qc8 qc8Var = (qc8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = qc8Var.C1;
                e eVar = qc8Var.o1;
                int i5 = qc8Var.v1;
                if (i3 < i5 || i3 >= qc8Var.w1) {
                    int i6 = qc8Var.x1;
                    nlVar = (i3 < i6 || i3 >= qc8Var.y1) ? null : (nl) qc8Var.B1.get(i3 - i6);
                } else {
                    nlVar = (nl) arrayList2.get(i3 - i5);
                }
                if (nlVar != null) {
                    if (!qc8Var.z1) {
                        nlVar.d = !nlVar.d;
                        if (i3 >= qc8Var.v1 && i3 < qc8Var.w1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((nl) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            qc8Var.n1.setEnabled(z);
                            qc8Var.y0();
                        }
                        ((oc8) viewGroup).setChecked(nlVar.d);
                        break;
                    } else {
                        int i8 = nlVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{of6.M0(2131751724, null)}, new vh((Object) qc8Var, (Object) nlVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = nlVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    k11.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                k11.u(eVar.getParentActivity(), "mailto:" + nlVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + nlVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                ue4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                qla qlaVar = (qla) obj2;
                e eVar2 = (e) obj;
                di2 di2Var = qlaVar.G;
                di2Var.a(!di2Var.a.q, true);
                boolean z3 = di2Var.a.q;
                b41 b0 = b41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750207;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750206;
                }
                b0.P(i, of6.M0(i2, null)).j();
                qlaVar.d.h = Boolean.valueOf(z3);
                if (qlaVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(qlaVar.I, true);
                    qlaVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = yg7.s1(i3).j1(qlaVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new qp7(qlaVar, eVar2, (byte) 16));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((py9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                f34 f34Var = (f34) obj;
                x6a x6aVar = ((w5a) obj2).c;
                if (!f34Var.e && !xgc.h(x6aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new cq8(x6aVar.d1, x6aVar.getContext(), x6aVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        u5a u5aVar = x6aVar.i0;
                        if (i9 >= u5aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((u5aVar.getChildAt(i9) instanceof b6a) && (S = RecyclerView.S((view2 = u5aVar.getChildAt(i9)))) >= 0 && x6aVar.z0.get(S) == i3) {
                            num = Integer.valueOf(S);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        x6aVar.h(num.intValue(), view2);
                    }
                    o04.z0(null, f34Var.b, false, null, null);
                    x6aVar.C0.add(Long.valueOf(f34Var.b.id));
                    x6aVar.B(true, true, true);
                    break;
                }
                break;
            case 16:
                ena enaVar = (ena) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                toa toaVar = enaVar.f;
                e eVar3 = toaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                enaVar.E(false);
                enaVar.s(i3);
                if (enaVar.d.isEmpty()) {
                    toaVar.N1(true);
                    toaVar.y();
                }
                eVar3.getNotificationCenter().k(203, Long.valueOf(-toaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new jca((Object) enaVar, (Object) chat, (byte) 11), null);
                break;
            case 17:
                hra hraVar = (hra) obj;
                ara araVar = ((gra) obj2).a;
                if (!hraVar.t()) {
                    if (!hraVar.D0) {
                        d6 d6Var = araVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        araVar.setSearchItem(hraVar);
                        araVar.V(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = araVar.k0;
                    if (d6Var2 == null || d6Var2.a()) {
                        hraVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                k11.u((Context) obj2, "https://" + yg7.s1(i3).N2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((o75) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                wec wecVar = (wec) obj2;
                wecVar.e.a(true, true);
                yg7.s1(i3).R1().f(false, (ArrayList) obj, new gr0(wecVar, i3, (byte) 5));
                break;
            case 21:
                ((an9) obj).a(Integer.valueOf(i3));
                ((swc) obj2).setSelected(i3);
                break;
            case 22:
                ((p1d) obj2).a(i3, ((o1d) obj).h);
                break;
            case 23:
                a61 a61Var = (a61) obj2;
                ky0 ky0Var = (ky0) obj;
                if (!a61Var.R) {
                    rn2 rn2Var = a3d.d;
                    if (rn2Var != null && ((byte[]) rn2Var.f) != null) {
                        a61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new pc(r5), new x75(a61Var, ky0Var, i10, view, rn2Var));
                        break;
                    } else {
                        ue4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                lka.l0 = i3;
                SharedPreferences.Editor edit = yg7.e1().edit();
                edit.putInt("searchEngineType", lka.l0);
                edit.apply();
                ((pqb) ((View) obj2)).w(l1a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ he(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ he(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
