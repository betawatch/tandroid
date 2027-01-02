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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                ((gt7) obj2).setValue(i3);
                ((yf) obj).run();
                break;
            case 1:
                zj1 zj1Var = (zj1) obj2;
                tza tzaVar = (tza) obj;
                pj1 pj1Var = zj1Var.J0;
                if (view.isEnabled() && !pj1Var.U && !zj1Var.D0.U) {
                    int currentTime = ConnectionsManager.getInstance(i3).getCurrentTime();
                    if (zj1Var.E0 <= currentTime) {
                        if (zj1Var.Q0 >= rd7.w1(i3).r4.I2.f()) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            hj1 hj1Var = new hj1(zj1Var, twoStepVerificationActivity, b2);
                            twoStepVerificationActivity.c0 = (byte) 1;
                            twoStepVerificationActivity.e0 = hj1Var;
                            pj1Var.setLoading(true);
                            twoStepVerificationActivity.F0(new ij1(zj1Var, tzaVar, twoStepVerificationActivity, b2));
                            break;
                        } else {
                            d41.b0(tzaVar).N(zj1Var.getContext().getResources().getDrawable(R.drawable.star_small_inner).mutate(), pm.S2(md6.G((int) rd7.w1(i3).r4.I2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new gj1(zj1Var, i3, b3), null)).j();
                            break;
                        }
                    } else {
                        zj1Var.S0 = d41.b0(tzaVar).Q(R.raw.timer_3, 36, pm.X2(md6.a0(null, null, 2131752895, du0.F0(zj1Var.E0 - currentTime)))).j();
                        break;
                    }
                }
                break;
            case 2:
                ku1 ku1Var = (ku1) obj2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                if (ku1Var.q1 != null && ku1Var.getParentActivity() != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(i3);
                    break;
                }
                break;
            case 3:
                ku1 ku1Var2 = (ku1) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (ku1Var2.A5 != null && i3 < arrayList.size()) {
                    ku1Var2.eb(((Integer) arrayList.get(i3)).intValue());
                    break;
                }
                break;
            case 4:
                ((iy4) obj2).c(new ze(obj, i3, (byte) 24));
                break;
            case 5:
                w32 w32Var = (w32) obj2;
                ave aveVar = (ave) obj;
                uv5 I = uv5.I(w32Var, aveVar, w32Var.R);
                I.h0 = true;
                I.b(R.drawable.msg_addbot, md6.M0(2131742481, null), new ce7((Object) w32Var, i3, (Object) aveVar, (byte) 15), false);
                I.b(R.drawable.menu_comments, md6.M0(2131742550, null), new p32(w32Var, b2), false);
                I.s = (short) 0;
                I.d0(0.0f, -pm.M(48.0f));
                I.c0();
                break;
            case 6:
                df3 df3Var = (df3) obj2;
                jgf jgfVar = (jgf) obj;
                if (!df3Var.U0()) {
                    r5 = i3 <= 0 ? (byte) 1 : (byte) 0;
                    mlb mlbVar = df3Var.q2;
                    boolean z2 = r5 ^ 1;
                    mlbVar.send_media = z2;
                    mlbVar.send_photos = z2;
                    mlbVar.send_videos = z2;
                    mlbVar.send_stickers = z2;
                    mlbVar.send_gifs = z2;
                    mlbVar.send_inline = z2;
                    mlbVar.send_games = z2;
                    mlbVar.send_audios = z2;
                    mlbVar.send_docs = z2;
                    mlbVar.send_voices = z2;
                    mlbVar.send_roundvideos = z2;
                    mlbVar.embed_links = z2;
                    mlbVar.send_polls = z2;
                    mlbVar.send_reactions = z2;
                    df3Var.Y0();
                    jgfVar.O(true);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(df3Var.getContext());
                    String M0 = md6.M0(2131743070, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = md6.M0(2131743069, null);
                    alertDialog$Builder.j(md6.M0(2131747363, null), null);
                    bfVar.show();
                    break;
                }
            case 7:
                ((dk3) obj2).d4(i3, (uv5) obj);
                break;
            case 8:
                mj5 mj5Var = (mj5) obj2;
                mj5Var.n = i3;
                mj5Var.b.f(false, view.getLeft());
                mj5Var.c.f(false, view.getRight());
                ((ag7) obj).a(i3);
                mj5Var.invalidate();
                break;
            case 9:
                ((dl6) obj2).w0(i3, (uv5) obj);
                break;
            case 10:
                boolean[] zArr = (boolean[]) obj2;
                u39[] u39VarArr = (u39[]) obj;
                zArr[0] = i3 == 1;
                int i4 = 0;
                while (i4 < 2) {
                    u39VarArr[i4].c.a(zArr[0] == (i4 == 1), true);
                    i4++;
                }
                break;
            case 11:
                cz7 cz7Var = (cz7) obj2;
                cz7Var.a(i3);
                cz7Var.b.w().i(i3 - 1, true);
                cz7Var.b.s((x11) obj);
                break;
            case 12:
                ea8 ea8Var = (ea8) obj2;
                ViewGroup viewGroup = (ViewGroup) obj;
                ArrayList arrayList2 = ea8Var.F1;
                e eVar = ea8Var.r1;
                int i5 = ea8Var.y1;
                if (i3 < i5 || i3 >= ea8Var.z1) {
                    int i6 = ea8Var.A1;
                    omVar = (i3 < i6 || i3 >= ea8Var.B1) ? null : (om) ea8Var.E1.get(i3 - i6);
                } else {
                    omVar = (om) arrayList2.get(i3 - i5);
                }
                if (omVar != null) {
                    if (!ea8Var.C1) {
                        omVar.d = !omVar.d;
                        if (i3 >= ea8Var.y1 && i3 < ea8Var.z1) {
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
                            ea8Var.q1.setEnabled(z);
                            ea8Var.z0();
                        }
                        ((da8) viewGroup).setChecked(omVar.d);
                        break;
                    } else {
                        int i8 = omVar.c;
                        if (i8 != 0) {
                            if (i8 != 1) {
                                if (i8 != 3) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(eVar.getParentActivity());
                                    alertDialog$Builder2.e(new CharSequence[]{md6.M0(2131751690, null)}, new bj((Object) ea8Var, (Object) omVar, (byte) 8));
                                    alertDialog$Builder2.o();
                                    break;
                                } else {
                                    String c = omVar.c(false);
                                    if (!c.startsWith("http")) {
                                        c = "http://".concat(c);
                                    }
                                    i4h.u(eVar.getParentActivity(), c);
                                    break;
                                }
                            } else {
                                i4h.u(eVar.getParentActivity(), "mailto:" + omVar.c(false));
                                break;
                            }
                        } else {
                            try {
                                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + omVar.c(false)));
                                intent.addFlags(TLObject.FLAG_28);
                                eVar.getParentActivity().startActivityForResult(intent, 500);
                                break;
                            } catch (Exception e) {
                                xc4.g(e, true);
                                return;
                            }
                        }
                    }
                }
                break;
            case 13:
                cfa cfaVar = (cfa) obj2;
                e eVar2 = (e) obj;
                cg2 cg2Var = cfaVar.K;
                cg2Var.a(!cg2Var.a.q, true);
                boolean z3 = cg2Var.a.q;
                d41 b0 = d41.b0(eVar2);
                if (z3) {
                    i = R.raw.silent_unmute;
                    i2 = 2131750134;
                } else {
                    i = R.raw.silent_mute;
                    i2 = 2131750133;
                }
                b0.P(i, md6.M0(i2, null)).j();
                cfaVar.d.h = Boolean.valueOf(z3);
                if (cfaVar.M >= 0) {
                    ConnectionsManager.getInstance(i3).cancelRequest(cfaVar.M, true);
                    cfaVar.M = -1;
                }
                gje gjeVar = new gje();
                gjeVar.peer = rd7.w1(i3).n1(cfaVar.c);
                gjeVar.enabled = z3;
                ConnectionsManager.getInstance(i3).sendRequest(gjeVar, new c87(cfaVar, eVar2, (byte) 19));
                break;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj2;
                ((o8) obj).d(true);
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((xs9) saveToGallerySettingsActivity.s.get(i3)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                break;
            case 15:
                x04 x04Var = (x04) obj;
                d1a d1aVar = (d1a) ((xc) obj2).d;
                if (!x04Var.e && !yhf.h(d1aVar.c0).p()) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new gn8(d1aVar.g1, d1aVar.getContext(), d1aVar.c0, 11, false));
                        break;
                    }
                } else {
                    int i9 = 0;
                    while (true) {
                        c0a c0aVar = d1aVar.l0;
                        if (i9 >= c0aVar.getChildCount()) {
                            num = null;
                            view2 = null;
                        } else if ((c0aVar.getChildAt(i9) instanceof i0a) && (U = RecyclerView.U((view2 = c0aVar.getChildAt(i9)))) >= 0 && d1aVar.C0.get(U) == i3) {
                            num = Integer.valueOf(U);
                        } else {
                            i9++;
                        }
                    }
                    if (num != null) {
                        d1aVar.g(num.intValue(), view2);
                    }
                    wy3.A0(null, x04Var.b, false, null, null);
                    d1aVar.F0.add(Long.valueOf(x04Var.b.id));
                    d1aVar.A(true, true, true);
                    break;
                }
                break;
            case 16:
                ci1 ci1Var = (ci1) obj2;
                jlb jlbVar = (jlb) obj;
                yga ygaVar = (yga) ci1Var.h;
                e eVar3 = ygaVar.k1;
                eVar3.finishPreviewFragment();
                jlbVar.left = false;
                ci1Var.E(false);
                ci1Var.s(i3);
                if (((ArrayList) ci1Var.f).isEmpty()) {
                    ygaVar.T1(true);
                    ygaVar.z();
                }
                eVar3.getNotificationCenter().k(jq7.l3, Long.valueOf(-ygaVar.c1));
                eVar3.getMessagesController().k(jlbVar.id, eVar3.getUserConfig().f(), null, eVar3, false, new iy9((Object) ci1Var, (Object) jlbVar, (byte) 18), null);
                break;
            case 17:
                zja zjaVar = (zja) obj;
                sja sjaVar = ((yja) obj2).a;
                if (!zjaVar.t()) {
                    if (!zjaVar.G0) {
                        e6 e6Var = sjaVar.n0;
                        if (e6Var != null) {
                            e6Var.b(i3);
                            break;
                        }
                    } else {
                        sjaVar.setSearchItem(zjaVar);
                        sjaVar.V(true, true);
                        break;
                    }
                } else {
                    e6 e6Var2 = sjaVar.n0;
                    if (e6Var2 == null || e6Var2.a()) {
                        zjaVar.V(null, null);
                        break;
                    }
                }
                break;
            case 18:
                i4h.u((Context) obj2, "https://" + rd7.w1(i3).S2 + "/nft/" + ((kxc) obj).slug);
                break;
            case 19:
                ((c75) obj2).run();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i3);
                break;
            case 20:
                uff uffVar = (uff) obj2;
                uffVar.e.a(true, true);
                rd7.w1(i3).V1().f(false, (ArrayList) obj, new ur0((Object) uffVar, i3, (byte) 5));
                break;
            case 21:
                ((owf) obj).a(Integer.valueOf(i3));
                ((mzf) obj2).setSelected(i3);
                break;
            case 22:
                ((f4g) obj2).a(i3, ((e4g) obj).h);
                break;
            case 23:
                e61 e61Var = (e61) obj2;
                ny0 ny0Var = (ny0) obj;
                if (!e61Var.U) {
                    ll2 ll2Var = o5g.d;
                    if (ll2Var != null && ((byte[]) ll2Var.f) != null) {
                        e61Var.setLoading(true);
                        lee leeVar = new lee();
                        leeVar.flags |= 4;
                        leeVar.url = "https://web.telegram.org/";
                        int i10 = this.b;
                        ConnectionsManager.getInstance(i10).sendRequestTyped(leeVar, new mc(r5), new k75(e61Var, ny0Var, i10, view, ll2Var));
                        break;
                    } else {
                        xc4.b("wear-auth: login pressed with no session/key");
                        break;
                    }
                }
                break;
            default:
                yda.k0 = i3;
                SharedPreferences.Editor edit = rd7.g1().edit();
                edit.putInt("searchEngineType", yda.k0);
                edit.apply();
                ((wre) ((View) obj2)).w(sv9.a().a, true);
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
