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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ag(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 24;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        om omVar;
        int i;
        int i2;
        Integer num;
        View view2;
        int U;
        byte b = this.a;
        byte b2 = 2;
        boolean z = false;
        byte b3 = 1;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((vv7) obj2).setValue(i3);
                ((yf) obj).run();
                break;
            case 1:
                gk1 gk1Var = (gk1) obj2;
                t4b t4bVar = (t4b) obj;
                wj1 wj1Var = gk1Var.J0;
                if (view.isEnabled() && !wj1Var.U && !gk1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (gk1Var.E0 <= currentTime) {
                        if (gk1Var.Q0 >= gg7.w1(i3).r4.I2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            oj1 oj1Var = new oj1(gk1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.c0 = (byte) 1;
                            twoStepVerificationActivity.e0 = oj1Var;
                            wj1Var.setLoading(true);
                            twoStepVerificationActivity.E0(new pj1(gk1Var, t4bVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            j41.b0(t4bVar).M(gk1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), pm.S2(rf6.G((int) gg7.w1(i3).r4.I2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new nj1(gk1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        gk1Var.S0 = j41.b0(t4bVar).Q(R.raw.timer_3, 36, pm.X2(rf6.a0(null, null, 2131752895, gu0.E0(gk1Var.E0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                wu1 wu1Var = (wu1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (wu1Var.q1 != null && wu1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                wu1 wu1Var2 = (wu1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (wu1Var2.A5 != null && i3 < arrayList.size()) {
                    wu1Var2.eb(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((d05) obj2).c(new ze(obj, i3, (byte) 24));
                break;
            case 5:
                j42 j42Var = (j42) obj2;
                wue wueVar = (wue) obj;
                wx5 I = wx5.I(j42Var, wueVar, j42Var.R);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, rf6.M0(2131742543, null), new rg7((Object) j42Var, i3, (Object) wueVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, rf6.M0(2131742612, null), new c42(j42Var, b2), false);
                I.s = (short) 0;
                I.d0(0.0f, -pm.M(48.0f));
                I.c0();
                break;
            case 6:
                gg3 gg3Var = (gg3) obj2;
                kgf kgfVar = (kgf) obj;
                if (!gg3Var.U0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = gg3Var.q2;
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
                    gg3Var.Y0();
                    kgfVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gg3Var.getContext());
                    String M0 = rf6.M0(2131743132, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131743131, null);
                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                    bfVar.show();
                    break;
                }
            case 7:
                ((jl3) obj2).d4(i3, (wx5) obj);
                break;
            case 8:
                kl5 kl5Var = (kl5) obj2;
                kl5Var.n = i3;
                kl5Var.b.f(false, view.getLeft());
                kl5Var.c.f(false, view.getRight());
                ((pi7) obj).a(i3);
                kl5Var.invalidate();
                break;
            case 9:
                ((hn6) obj2).v0(i3, (wx5) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                i79[] i79VarArr = (i79[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    i79VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                s18 s18Var = (s18) obj2;
                s18Var.a(i3);
                s18Var.b.w().i(i3 - 1, true);
                s18Var.b.s((c21) obj);
                break;
            case 12:
                vc8 vc8Var = (vc8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = vc8Var.F1;
                e eVar = vc8Var.r1;
                int i5 = vc8Var.y1;
                if (i3 < i5 || i3 >= vc8Var.z1) {
                    int i6 = vc8Var.A1;
                    omVar = (i3 < i6 || i3 >= vc8Var.B1) ? null : (om) vc8Var.E1.get(i3 - i6);
                } else {
                    omVar = (om) arrayList2.get(i3 - i5);
                }
                if (omVar != null) {
                    if (!vc8Var.C1) {
                        omVar.d = !omVar.d;
                        if (i3 >= vc8Var.y1 && i3 < vc8Var.z1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((om) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            vc8Var.q1.setEnabled(z);
                            vc8Var.y0();
                        }
                        ((uc8) viewGroup).setChecked(omVar.d);
                        break;
                    } else {
                        int i8 = omVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{rf6.M0(2131751690, null)}, new cj((Object) vc8Var, (Object) omVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = omVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    j4h.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                j4h.u(eVar.getParentActivity(), "mailto:" + omVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + omVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                qe4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                sja sjaVar = (sja) obj2;
                e eVar2 = (e) obj;
                xg2 xg2Var = sjaVar.K;
                xg2Var.a(!xg2Var.a.q, true);
                boolean z3 = xg2Var.a.q;
                j41 b0 = j41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750134;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750133;
                }
                b0.P(i, rf6.M0(i2, null)).j();
                sjaVar.d.h = Boolean.valueOf(z3);
                if (sjaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(sjaVar.M, true);
                    sjaVar.M = -1;
                }
                yie yieVar = new yie();
                yieVar.peer = gg7.w1(i3).n1(sjaVar.c);
                yieVar.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(yieVar, new pa7(sjaVar, eVar2, (byte) 19));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((fx9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                o24 o24Var = (o24) obj;
                q5a q5aVar = ((p4a) obj2).c;
                if (!o24Var.e && !zhf.h(q5aVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new gq8(q5aVar.g1, q5aVar.getContext(), q5aVar.c0, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        n4a n4aVar = q5aVar.l0;
                        if (i9 >= n4aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((n4aVar.getChildAt(i9) instanceof u4a) && (U = RecyclerView.U((view2 = n4aVar.getChildAt(i9)))) >= 0 && q5aVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        q5aVar.g(num.intValue(), view2);
                    }
                    l04.z0(null, o24Var.b, false, null, null);
                    q5aVar.F0.add(Long.valueOf(o24Var.b.id));
                    q5aVar.A(true, true, true);
                    break;
                }
                break;
            case 16:
                mka mkaVar = (mka) obj2;
                iqb iqbVar = (iqb) obj;
                tla tlaVar = mkaVar.f;
                e eVar3 = tlaVar.k1;
                eVar3.finishPreviewFragment();
                iqbVar.left = false;
                mkaVar.E(false);
                mkaVar.s(i3);
                if (mkaVar.d.isEmpty()) {
                    tlaVar.T1(true);
                    tlaVar.z();
                }
                eVar3.getNotificationCenter().k(ws7.l3, Long.valueOf(-tlaVar.c1));
                eVar3.getMessagesController().k(iqbVar.id, eVar3.getUserConfig().f(), null, eVar3, false, new s2a((Object) mkaVar, (Object) iqbVar, (byte) 18), null);
                break;
            case 17:
                woa woaVar = (woa) obj;
                poa poaVar = ((voa) obj2).a;
                if (!woaVar.t()) {
                    if (!woaVar.G0) {
                        e6 e6Var = poaVar.n0;
                        if (e6Var != null) {
                            e6Var.b(i3);
                            break;
                        }
                    } else {
                        poaVar.setSearchItem(woaVar);
                        poaVar.V(true, true);
                        break;
                    }
                } else {
                    e6 e6Var2 = poaVar.n0;
                    if (e6Var2 == null || e6Var2.a()) {
                        woaVar.V(null, null);
                        break;
                    }
                }
                break;
            case 18:
                j4h.u((Context) obj2, "https://" + gg7.w1(i3).S2 + "/nft/" + ((nxc) obj).slug);
                break;
            case 19:
                ((y85) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                vff vffVar = (vff) obj2;
                vffVar.e.a(true, true);
                gg7.w1(i3).V1().f(false, (ArrayList) obj, new xr0((Object) vffVar, i3, (byte) 5));
                break;
            case 21:
                ((qwf) obj).a(Integer.valueOf(i3));
                ((qzf) obj2).setSelected(i3);
                break;
            case 22:
                ((i4g) obj2).a(i3, ((h4g) obj).h);
                break;
            case 23:
                k61 k61Var = (k61) obj2;
                sy0 sy0Var = (sy0) obj;
                if (!k61Var.U) {
                    hm2 hm2Var = s5g.d;
                    if (hm2Var != null && ((byte[]) hm2Var.f) != null) {
                        k61Var.setLoading(true);
                        fee feeVar = new fee();
                        feeVar.flags |= 4;
                        feeVar.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(feeVar, new mc(r5), new g95(k61Var, sy0Var, i10, view, hm2Var));
                        break;
                    } else {
                        qe4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                oia.k0 = i3;
                SharedPreferences.Editor edit = gg7.g1().edit();
                edit.putInt("searchEngineType", oia.k0);
                edit.apply();
                ((rre) ((View) obj2)).w(c0a.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ ag(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ag(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
