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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ te(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zl zlVar;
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
                ((ox7) obj2).setValue(i3);
                ((re) obj).run();
                break;
            case 1:
                sk1 sk1Var = (sk1) obj2;
                cab cabVar = (cab) obj;
                hk1 hk1Var = sk1Var.G0;
                if (view.isEnabled() && !hk1Var.R && !sk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (sk1Var.B0 <= currentTime) {
                        if (sk1Var.N0 >= li7.s1(i3).n4.A2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            yj1 yj1Var = new yj1(sk1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.Z = (byte) 1;
                            twoStepVerificationActivity.b0 = yj1Var;
                            hk1Var.setLoading(true);
                            twoStepVerificationActivity.y0(new zj1(sk1Var, cabVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            m41.b0(cabVar).M(sk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), am.Q2(jh6.G((int) li7.s1(i3).n4.A2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new xj1(sk1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        sk1Var.P0 = m41.b0(cabVar).Q(R.raw.timer_3, 36, am.V2(jh6.a0(null, null, 2131752927, ju0.y0(sk1Var.B0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                hw1 hw1Var = (hw1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (hw1Var.m1 != null && hw1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                hw1 hw1Var2 = (hw1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (hw1Var2.v5 != null && i3 < arrayList.size()) {
                    hw1Var2.Ua(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((w05) obj2).c(new ae(obj, i3, (byte) 24));
                break;
            case 5:
                u52 u52Var = (u52) obj2;
                ewb ewbVar = (ewb) obj;
                uz5 I = uz5.I(u52Var, ewbVar, u52Var.O);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, jh6.M0(2131742707, null), new pk7((Object) u52Var, i3, (Object) ewbVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, jh6.M0(2131742775, null), new j52(u52Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -am.M(48.0f));
                I.c0();
                break;
            case 6:
                vg3 vg3Var = (vg3) obj2;
                rhc rhcVar = (rhc) obj;
                if (!vg3Var.T0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = vg3Var.n2;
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
                    vg3Var.X0();
                    rhcVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg3Var.getContext());
                    String M0 = jh6.M0(2131743293, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = jh6.M0(2131743292, null);
                    alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                    ceVar.show();
                    break;
                }
            case 7:
                ((am3) obj2).W3(i3, (uz5) obj);
                break;
            case 8:
                ln5 ln5Var = (ln5) obj2;
                ln5Var.n = i3;
                ln5Var.b.e(false, view.getLeft());
                ln5Var.c.e(false, view.getRight());
                ((sk7) obj).a(i3);
                ln5Var.invalidate();
                break;
            case 9:
                ((bp6) obj2).p0(i3, (uz5) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                ha9[] ha9VarArr = (ha9[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    ha9VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                w28 w28Var = (w28) obj2;
                w28Var.a(i3);
                w28Var.b.w().i(i3 - 1, true);
                w28Var.b.s((e21) obj);
                break;
            case 12:
                cf8 cf8Var = (cf8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = cf8Var.C1;
                e eVar = cf8Var.o1;
                int i5 = cf8Var.v1;
                if (i3 < i5 || i3 >= cf8Var.w1) {
                    int i6 = cf8Var.x1;
                    zlVar = (i3 < i6 || i3 >= cf8Var.y1) ? null : (zl) cf8Var.B1.get(i3 - i6);
                } else {
                    zlVar = (zl) arrayList2.get(i3 - i5);
                }
                if (zlVar != null) {
                    if (!cf8Var.z1) {
                        zlVar.d = !zlVar.d;
                        if (i3 >= cf8Var.v1 && i3 < cf8Var.w1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((zl) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            cf8Var.n1.setEnabled(z);
                            cf8Var.y0();
                        }
                        ((af8) viewGroup).setChecked(zlVar.d);
                        break;
                    } else {
                        int i8 = zlVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{jh6.M0(2131751726, null)}, new hi((Object) cf8Var, (Object) zlVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = zlVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    v11.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                v11.u(eVar.getParentActivity(), "mailto:" + zlVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + zlVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                lf4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                aoa aoaVar = (aoa) obj2;
                e eVar2 = (e) obj;
                mi2 mi2Var = aoaVar.H;
                mi2Var.a(!mi2Var.a.q, true);
                boolean z3 = mi2Var.a.q;
                m41 b0 = m41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750209;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750208;
                }
                b0.P(i, jh6.M0(i2, null)).j();
                aoaVar.d.h = Boolean.valueOf(z3);
                if (aoaVar.J >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(aoaVar.J, true);
                    aoaVar.J = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = li7.s1(i3).j1(aoaVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new dr7(aoaVar, eVar2, (byte) 16));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((u0a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                m34 m34Var = (m34) obj;
                e9a e9aVar = ((d8a) obj2).c;
                if (!m34Var.e && !djc.h(e9aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new os8(e9aVar.d1, e9aVar.getContext(), e9aVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        b8a b8aVar = e9aVar.i0;
                        if (i9 >= b8aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((b8aVar.getChildAt(i9) instanceof i8a) && (S = RecyclerView.S((view2 = b8aVar.getChildAt(i9)))) >= 0 && e9aVar.z0.get(S) == i3) {
                            num = Integer.valueOf(S);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        e9aVar.h(num.intValue(), view2);
                    }
                    w04.z0(null, m34Var.b, false, null, null);
                    e9aVar.C0.add(Long.valueOf(m34Var.b.id));
                    e9aVar.B(true, true, true);
                    break;
                }
                break;
            case 16:
                ppa ppaVar = (ppa) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                era eraVar = ppaVar.f;
                e eVar3 = eraVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                ppaVar.E(false);
                ppaVar.r(i3);
                if (ppaVar.d.isEmpty()) {
                    eraVar.S1(true);
                    eraVar.z();
                }
                eVar3.getNotificationCenter().k(ru7.i3, Long.valueOf(-eraVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new nx9((Object) ppaVar, (Object) chat, (byte) 29), null);
                break;
            case 17:
                xta xtaVar = (xta) obj;
                qta qtaVar = ((wta) obj2).a;
                if (!xtaVar.t()) {
                    if (!xtaVar.D0) {
                        d6 d6Var = qtaVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        qtaVar.setSearchItem(xtaVar);
                        qtaVar.V(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = qtaVar.k0;
                    if (d6Var2 == null || d6Var2.a()) {
                        xtaVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                v11.u((Context) obj2, "https://" + li7.s1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((i95) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                chc chcVar = (chc) obj2;
                chcVar.e.a(true, true);
                li7.s1(i3).R1().f(false, (ArrayList) obj, new sr0(chcVar, i3, (byte) 6));
                break;
            case 21:
                ((ox9) obj).a(Integer.valueOf(i3));
                ((czc) obj2).setSelected(i3);
                break;
            case 22:
                ((y3d) obj2).a(i3, ((x3d) obj).h);
                break;
            case 23:
                l61 l61Var = (l61) obj2;
                vy0 vy0Var = (vy0) obj;
                if (!l61Var.R) {
                    ao2 ao2Var = i5d.d;
                    if (ao2Var != null && ((byte[]) ao2Var.f) != null) {
                        l61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new sc(r5), new r95(l61Var, vy0Var, i10, view, ao2Var));
                        break;
                    } else {
                        lf4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                uma.l0 = i3;
                SharedPreferences.Editor edit = li7.e1().edit();
                edit.putInt("searchEngineType", uma.l0);
                edit.apply();
                ((btb) ((View) obj2)).w(q3a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ te(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ te(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
