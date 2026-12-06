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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oe(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tl tlVar;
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
                ((ww7) obj2).setValue(i3);
                ((le) obj).run();
                break;
            case 1:
                pk1 pk1Var = (pk1) obj2;
                l9b l9bVar = (l9b) obj;
                ek1 ek1Var = pk1Var.G0;
                if (view.isEnabled() && !ek1Var.R && !pk1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (pk1Var.B0 <= currentTime) {
                        if (pk1Var.N0 >= qh7.s1(i3).n4.B2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            wj1 wj1Var = new wj1(pk1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.a0 = (byte) 1;
                            twoStepVerificationActivity.c0 = wj1Var;
                            ek1Var.setLoading(true);
                            twoStepVerificationActivity.x0(new xj1(pk1Var, l9bVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            h41.b0(l9bVar).M(pk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), ul.P2(fg6.G((int) qh7.s1(i3).n4.B2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new vj1(pk1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        pk1Var.P0 = h41.b0(l9bVar).Q(R.raw.timer_3, 36, ul.U2(fg6.a0(null, null, 2131752926, eu0.x0(pk1Var.B0 - currentTime)))).j();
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
                    gw1Var2.Ta(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((xz4) obj2).c(new ne(obj, i3, (byte) 23));
                break;
            case 5:
                u52 u52Var = (u52) obj2;
                nvb nvbVar = (nvb) obj;
                sy5 I = sy5.I(u52Var, nvbVar, u52Var.O);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, fg6.M0(2131742730, null), new wj7((Object) u52Var, i3, (Object) nvbVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, fg6.M0(2131742798, null), new j52(u52Var, b3), false);
                I.s = (short) 0;
                I.d0(0.0f, -ul.M(48.0f));
                I.c0();
                break;
            case 6:
                rg3 rg3Var = (rg3) obj2;
                hhc hhcVar = (hhc) obj;
                if (!rg3Var.T0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = rg3Var.n2;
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
                    rg3Var.X0();
                    hhcVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rg3Var.getContext());
                    String M0 = fg6.M0(2131743316, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131743315, null);
                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                    wdVar.show();
                    break;
                }
            case 7:
                ((xl3) obj2).V3(i3, (sy5) obj);
                break;
            case 8:
                im5 im5Var = (im5) obj2;
                im5Var.n = i3;
                im5Var.b.e(false, view.getLeft());
                im5Var.c.e(false, view.getRight());
                ((zj7) obj).a(i3);
                im5Var.invalidate();
                break;
            case 9:
                ((wn6) obj2).o0(i3, (sy5) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                l99[] l99VarArr = (l99[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    l99VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                c28 c28Var = (c28) obj2;
                c28Var.a(i3);
                c28Var.b.w().i(i3 - 1, true);
                c28Var.b.s((z11) obj);
                break;
            case 12:
                ge8 ge8Var = (ge8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = ge8Var.C1;
                e eVar = ge8Var.o1;
                int i5 = ge8Var.v1;
                if (i3 < i5 || i3 >= ge8Var.w1) {
                    int i6 = ge8Var.x1;
                    tlVar = (i3 < i6 || i3 >= ge8Var.y1) ? null : (tl) ge8Var.B1.get(i3 - i6);
                } else {
                    tlVar = (tl) arrayList2.get(i3 - i5);
                }
                if (tlVar != null) {
                    if (!ge8Var.z1) {
                        tlVar.d = !tlVar.d;
                        if (i3 >= ge8Var.v1 && i3 < ge8Var.w1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((tl) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            ge8Var.n1.setEnabled(z);
                            ge8Var.y0();
                        }
                        ((ee8) viewGroup).setChecked(tlVar.d);
                        break;
                    } else {
                        int i8 = tlVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{fg6.M0(2131751725, null)}, new ci((Object) ge8Var, (Object) tlVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = tlVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    q11.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                q11.u(eVar.getParentActivity(), "mailto:" + tlVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + tlVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                if4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                mna mnaVar = (mna) obj2;
                e eVar2 = (e) obj;
                ii2 ii2Var = mnaVar.H;
                ii2Var.a(!ii2Var.a.q, true);
                boolean z3 = ii2Var.a.q;
                h41 b0 = h41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750208;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750207;
                }
                b0.P(i, fg6.M0(i2, null)).j();
                mnaVar.d.h = Boolean.valueOf(z3);
                if (mnaVar.J >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(mnaVar.J, true);
                    mnaVar.J = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = qh7.s1(i3).j1(mnaVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new iq7(mnaVar, eVar2, (byte) 16));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((i0a) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                k34 k34Var = (k34) obj;
                r8a r8aVar = ((q7a) obj2).c;
                if (!k34Var.e && !uic.h(r8aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new tr8(r8aVar.d1, r8aVar.getContext(), r8aVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        o7a o7aVar = r8aVar.i0;
                        if (i9 >= o7aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((o7aVar.getChildAt(i9) instanceof v7a) && (S = RecyclerView.S((view2 = o7aVar.getChildAt(i9)))) >= 0 && r8aVar.z0.get(S) == i3) {
                            num = Integer.valueOf(S);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        r8aVar.h(num.intValue(), view2);
                    }
                    t04.z0(null, k34Var.b, false, null, null);
                    r8aVar.C0.add(Long.valueOf(k34Var.b.id));
                    r8aVar.B(true, true, true);
                    break;
                }
                break;
            case 16:
                apa apaVar = (apa) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                oqa oqaVar = apaVar.f;
                e eVar3 = oqaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                apaVar.E(false);
                apaVar.r(i3);
                if (apaVar.d.isEmpty()) {
                    oqaVar.S1(true);
                    oqaVar.z();
                }
                eVar3.getNotificationCenter().k(yt7.i3, Long.valueOf(-oqaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new b4a((Object) apaVar, (Object) chat, (byte) 21), null);
                break;
            case 17:
                hta htaVar = (hta) obj;
                ata ataVar = ((gta) obj2).a;
                if (!htaVar.t()) {
                    if (!htaVar.D0) {
                        d6 d6Var = ataVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            break;
                        }
                    } else {
                        ataVar.setSearchItem(htaVar);
                        ataVar.V(true, true);
                        break;
                    }
                } else {
                    d6 d6Var2 = ataVar.k0;
                    if (d6Var2 == null || d6Var2.a()) {
                        htaVar.U(null, null);
                        break;
                    }
                }
                break;
            case 18:
                q11.u((Context) obj2, "https://" + qh7.s1(i3).P2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 19:
                ((e85) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                tgc tgcVar = (tgc) obj2;
                tgcVar.e.a(true, true);
                qh7.s1(i3).R1().f(false, (ArrayList) obj, new mr0(tgcVar, i3, (byte) 5));
                break;
            case 21:
                ((ax9) obj).a(Integer.valueOf(i3));
                ((ryc) obj2).setSelected(i3);
                break;
            case 22:
                ((n3d) obj2).a(i3, ((m3d) obj).h);
                break;
            case 23:
                g61 g61Var = (g61) obj2;
                qy0 qy0Var = (qy0) obj;
                if (!g61Var.R) {
                    vn2 vn2Var = x4d.d;
                    if (vn2Var != null && ((byte[]) vn2Var.f) != null) {
                        g61Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new sc(r5), new n85(g61Var, qy0Var, i10, view, vn2Var));
                        break;
                    } else {
                        if4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                fma.l0 = i3;
                SharedPreferences.Editor edit = qh7.e1().edit();
                edit.putInt("searchEngineType", fma.l0);
                edit.apply();
                ((ksb) ((View) obj2)).w(d3a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ oe(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ oe(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
