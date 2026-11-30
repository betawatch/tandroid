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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ae(int i, View view, AtomicReference atomicReference) {
        this.a = (byte) 23;
        this.b = i;
        this.c = view;
        this.d = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gl glVar;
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
                ((kt7) obj2).setValue(i3);
                ((xd) obj).run();
                break;
            case 1:
                kj1 kj1Var = (kj1) obj2;
                q5b q5bVar = (q5b) obj;
                zi1 zi1Var = kj1Var.G0;
                if (view.isEnabled() && !zi1Var.R && !kj1Var.A0.R) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (kj1Var.B0 <= currentTime) {
                        if (kj1Var.N0 >= ef7.s1(i3).l4.z2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            ri1 ri1Var = new ri1(kj1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.a0 = (byte) 1;
                            twoStepVerificationActivity.c0 = ri1Var;
                            zi1Var.setLoading(true);
                            twoStepVerificationActivity.w0(new si1(kj1Var, q5bVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            e31.b0(q5bVar).M(kj1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), hl.O2(xd6.G((int) ef7.s1(i3).l4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new qi1(kj1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        kj1Var.P0 = e31.b0(q5bVar).Q(R.raw.timer_3, 36, hl.T2(xd6.a0(null, null, 2131752925, at0.w0(kj1Var.B0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                cv1 cv1Var = (cv1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (cv1Var.m1 != null && cv1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                cv1 cv1Var2 = (cv1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (cv1Var2.v5 != null && i3 < arrayList.size()) {
                    cv1Var2.Sa(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((rx4) obj2).c(new zd(obj, i3, (byte) 23));
                break;
            case 5:
                m42 m42Var = (m42) obj2;
                trb trbVar = (trb) obj;
                jw5 I = jw5.I(m42Var, trbVar, m42Var.y);
                I.b0 = true;
                I.b(R.drawable.msg_addbot, xd6.M0(2131742780, null), new lh7((Object) m42Var, i3, (Object) trbVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, xd6.M0(2131742848, null), new f42(m42Var, r5), false);
                I.s = (short) 0;
                I.d0(0.0f, -hl.M(48.0f));
                I.c0();
                break;
            case 6:
                ye3 ye3Var = (ye3) obj2;
                jdc jdcVar = (jdc) obj;
                if (!ye3Var.Z0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    TLRPC.TL_chatBannedRights tL_chatBannedRights = ye3Var.r2;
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
                    ye3Var.d1();
                    jdcVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ye3Var.getContext());
                    String M0 = xd6.M0(2131743366, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = xd6.M0(2131743365, null);
                    alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                    idVar.show();
                    break;
                }
            case 7:
                ((gk3) obj2).U3(i3, (jw5) obj);
                break;
            case 8:
                ck5 ck5Var = (ck5) obj2;
                ck5Var.n = i3;
                ck5Var.b.e(false, view.getLeft());
                ck5Var.c.e(false, view.getRight());
                ((oh7) obj).a(i3);
                ck5Var.invalidate();
                break;
            case 9:
                ((ol6) obj2).n0(i3, (jw5) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                x59[] x59VarArr = (x59[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    x59VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                ty7 ty7Var = (ty7) obj2;
                ty7Var.a(i3);
                ty7Var.b.w().i(i3 - 1, true);
                ty7Var.b.s((w01) obj);
                break;
            case 12:
                wa8 wa8Var = (wa8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = wa8Var.G1;
                e eVar = wa8Var.s1;
                int i5 = wa8Var.z1;
                if (i3 < i5 || i3 >= wa8Var.A1) {
                    int i6 = wa8Var.B1;
                    glVar = (i3 < i6 || i3 >= wa8Var.C1) ? null : (gl) wa8Var.F1.get(i3 - i6);
                } else {
                    glVar = (gl) arrayList2.get(i3 - i5);
                }
                if (glVar != null) {
                    if (!wa8Var.D1) {
                        glVar.d = !glVar.d;
                        if (i3 >= wa8Var.z1 && i3 < wa8Var.A1) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList2.size()) {
                                    if (((gl) arrayList2.get(i7)).d) {
                                        z = true;
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                            wa8Var.r1.setEnabled(z);
                            wa8Var.E0();
                        }
                        ((ua8) viewGroup).setChecked(glVar.d);
                        break;
                    } else {
                        int i8 = glVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{xd6.M0(2131751724, null)}, new oh((Object) wa8Var, (Object) glVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = glVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    n01.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                n01.u(eVar.getParentActivity(), "mailto:" + glVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + glVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                ed4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                wja wjaVar = (wja) obj2;
                e eVar2 = (e) obj;
                yg2 yg2Var = wjaVar.G;
                yg2Var.a(!yg2Var.a.q, true);
                boolean z3 = yg2Var.a.q;
                e31 b0 = e31.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750207;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750206;
                }
                b0.P(i, xd6.M0(i2, null)).j();
                wjaVar.d.h = Boolean.valueOf(z3);
                if (wjaVar.I >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(wjaVar.I, true);
                    wjaVar.I = -1;
                }
                TL_stars.toggleChatStarGiftNotifications togglechatstargiftnotifications = new TL_stars.toggleChatStarGiftNotifications();
                togglechatstargiftnotifications.peer = ef7.s1(i3).j1(wjaVar.c);
                togglechatstargiftnotifications.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(togglechatstargiftnotifications, new bo7(wjaVar, eVar2, (byte) 16));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((m8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((xw9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                o14 o14Var = (o14) obj;
                f5a f5aVar = ((e4a) obj2).c;
                if (!o14Var.e && !wec.h(f5aVar.W).p()) {
                    e Q = LaunchActivity.Q();
                    if (Q != null) {
                        Q.showDialog(new io8(f5aVar.d1, f5aVar.getContext(), f5aVar.W, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        c4a c4aVar = f5aVar.i0;
                        if (i9 >= c4aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((c4aVar.getChildAt(i9) instanceof j4a) && (S = RecyclerView.S((view2 = c4aVar.getChildAt(i9)))) >= 0 && f5aVar.z0.get(S) == i3) {
                            num = Integer.valueOf(S);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        f5aVar.h(num.intValue(), view2);
                    }
                    xy3.F0(null, o14Var.b, false, null, null);
                    f5aVar.C0.add(Long.valueOf(o14Var.b.id));
                    f5aVar.B(true, true, true);
                    break;
                }
                break;
            case 16:
                kla klaVar = (kla) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                yma ymaVar = klaVar.f;
                e eVar3 = ymaVar.y1;
                eVar3.finishPreviewFragment();
                chat.left = false;
                klaVar.E(false);
                klaVar.s(i3);
                if (klaVar.d.isEmpty()) {
                    ymaVar.N1(true);
                    ymaVar.y();
                }
                eVar3.getNotificationCenter().k(203, Long.valueOf(-ymaVar.m1));
                eVar3.getMessagesController().k(chat.id, eVar3.getUserConfig().f(), null, eVar3, false, new yaa((Object) klaVar, (Object) chat, (byte) 10), null);
                break;
            case 17:
                n01.u((Context) obj2, "https://" + ef7.s1(i3).N2 + "/nft/" + ((TL_stars.TL_starGiftUnique) obj).slug);
                break;
            case 18:
                ((x55) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 19:
                vcc vccVar = (vcc) obj2;
                vccVar.e.a(true, true);
                ef7.s1(i3).R1().f(false, (ArrayList) obj, new jq0(vccVar, i3, (byte) 5));
                break;
            case 20:
                ((hl9) obj).a(Integer.valueOf(i3));
                ((uuc) obj2).setSelected(i3);
                break;
            case 21:
                ((rzc) obj2).a(i3, ((qzc) obj).h);
                break;
            case 22:
                d51 d51Var = (d51) obj2;
                nx0 nx0Var = (nx0) obj;
                if (!d51Var.R) {
                    km2 km2Var = y0d.d;
                    if (km2Var != null && ((byte[]) km2Var.f) != null) {
                        d51Var.setLoading(true);
                        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
                        tL_messages_requestUrlAuth.flags |= 4;
                        tL_messages_requestUrlAuth.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(tL_messages_requestUrlAuth, new ic(r5), new g65(d51Var, nx0Var, i10, view, km2Var));
                        break;
                    } else {
                        ed4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                qia.m0 = i3;
                SharedPreferences.Editor edit = ef7.e1().edit();
                edit.putInt("searchEngineType", qia.m0);
                edit.apply();
                ((pob) ((View) obj2)).w(sz9.a().a, true);
                ((Dialog) ((AtomicReference) obj).get()).dismiss();
                break;
        }
    }

    public /* synthetic */ ae(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ ae(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
