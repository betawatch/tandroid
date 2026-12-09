// default package

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ di4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n05 n05Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 2;
        SurfaceTexture surfaceTexture = null;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                zi4 zi4Var = (zi4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = zi4Var.M;
                zi4Var.O = false;
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject;
                    zi4Var.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                    zi4Var.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                    arrayList.clear();
                    arrayList.addAll(tL_chatlists_exportedInvites.invites);
                    zi4Var.C0();
                }
                zi4Var.N = 0;
                break;
            case 1:
                zi4 zi4Var2 = (zi4) obj2;
                de deVar = (de) obj;
                di7 di7Var = zi4Var2.r;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                zi4Var2.getMessagesController().t4(di7Var);
                ml7 messagesStorage = zi4Var2.getMessagesStorage();
                messagesStorage.a.b(new le7(messagesStorage, di7Var, (byte) 27));
                zi4Var2.finishFragment();
                break;
            case 2:
                zi4 zi4Var3 = (zi4) obj2;
                zi4Var3.getClass();
                zi4Var3.s0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                break;
            case 3:
                dj4 dj4Var = (dj4) obj2;
                ogb ogbVar = (ogb) obj;
                dj4Var.a();
                dj4Var.e(ogbVar);
                gj4 gj4Var = dj4Var.K;
                gj4Var.h1 = ogbVar;
                gj4Var.j();
                break;
            case 4:
                ((dj4) obj2).K.f1 = (fj4) obj;
                break;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.f0(new nk4(filtersSetupActivity, (byte) 3));
                    break;
                }
                break;
            case 6:
                FiltersSetupActivity filtersSetupActivity2 = ((uk4) obj2).e;
                filtersSetupActivity2.getMessagesController().O0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(dv7.P2, new Object[0]);
                break;
            case 7:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    break;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    return;
                }
            case 8:
                ((zn4) obj2).e(0.0f, 240L, (Runnable) obj);
                break;
            case 9:
                gp4 gp4Var = (gp4) obj2;
                om8 om8Var = (om8) obj;
                km8 km8Var = gp4Var.b;
                if (gp4Var.l == om8Var) {
                    ImageView imageView = gp4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        om8Var.setFirstFrameCallback(new wo4(gp4Var, b2));
                    }
                    if (km8Var.e0()) {
                        km8Var.i();
                        break;
                    } else if (!km8Var.g()) {
                        km8Var.f(km8Var.k());
                        break;
                    }
                }
                break;
            case 10:
                gp4 gp4Var2 = (gp4) obj2;
                glc glcVar = (glc) obj;
                gp4Var2.m();
                om8 om8Var2 = gp4Var2.l;
                gp4Var2.l = null;
                if (om8Var2 != null) {
                    bm.E2(om8Var2);
                    SurfaceTexture surfaceTexture2 = om8Var2.a;
                    om8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                glcVar.a(surfaceTexture);
                break;
            case 11:
                ((zq4) obj2).q2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                break;
            case 12:
                ((xx1) obj2).a((e) obj);
                break;
            case 13:
                t7d t7dVar = (t7d) obj2;
                hj9 hj9Var = (hj9) obj;
                if (t7dVar != null && (n05Var = (n05) t7dVar.d) != null) {
                    n05Var.b(false);
                }
                hj9Var.run();
                break;
            case 14:
                ((z05) obj2).getOverlay().remove((View) obj);
                break;
            case 15:
                ((o25) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 16:
                u25 u25Var = (u25) obj2;
                u25Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    u25Var.G.setVisibility(8);
                    break;
                }
                break;
            case 17:
                b75 b75Var = (b75) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = b75Var.a;
                if (c75.b[i] == b75Var) {
                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                        xi7.s1(i).k4(starsStatus.users, false);
                        xi7.s1(i).d4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = starsStatus.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList2.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = b75Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= b75Var.d - 120 && !c75.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (b75Var.g == null) {
                                String str2 = starsTransaction.id;
                                b75Var.g = str2;
                                HashSet e3 = c75.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    xi7.s1(i).a4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            s5b v = s5b.v(i, true);
                            int[] iArr = {0, 2};
                            for (int i3 = 0; i3 < 2; i3++) {
                                ArrayList arrayList3 = v.q[iArr[i3]];
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= arrayList3.size()) {
                                        arrayList3.add(0, starsTransaction);
                                    } else if (starsTransaction.id.equals(((TL_stars.StarsTransaction) arrayList3.get(i4)).id)) {
                                        arrayList3.set(i4, starsTransaction);
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            dv7.f(i).k(dv7.C3, new Object[0]);
                            if (!starsTransaction.pending) {
                                b75Var.h = true;
                                s5b.v(i, true).L();
                                tu0.g(i).j(njc.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) b75Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = b75Var.c;
                                    m41 b0 = m41.b0(eVar);
                                    String a0 = kh6.a0(null, null, 2131749255, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131749254, null));
                                    c75.f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
                                    c75.f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, nwb.v6);
                                    e41 L = b0.L(R.raw.contact_check, a0, spannableStringBuilder, kh6.M0(2131747483, null), new jx1(eVar, b3));
                                    L.j = 5000;
                                    L.j();
                                    break;
                                }
                            }
                        }
                    }
                    bm.g3(new x65(b75Var, b4), 4000L);
                    break;
                }
                break;
            case 18:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new pg2((Object) cVar, obj, (byte) 17));
                break;
            case 19:
                xi7.s1(((c) obj2).a).Z3((TLRPC.Updates) obj, false);
                break;
            case 20:
                c cVar2 = (c) obj2;
                p pVar = (p) obj;
                c.S("emulate disable backup: ready");
                if (cVar2.A() <= 0) {
                    pVar.a(500000L, null);
                    break;
                } else {
                    WalletEngine2 walletEngine2 = cVar2.b;
                    if (walletEngine2 == null) {
                        c.m("emulate disable backup: no engine!");
                        pVar.a(null, "NULL_ENGINE");
                        break;
                    } else {
                        walletEngine2.emulateRotateKey(new sx4(cVar2, pVar));
                        break;
                    }
                }
            case 21:
                boolean[] zArr = (boolean[]) obj2;
                g75 g75Var = (g75) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    g75Var.run();
                    break;
                }
                break;
            case 22:
                ((t85) obj2).h((TL_wallet.walletStakingInfo) obj);
                break;
            case 23:
                xi7.s1(((ma5) obj2).a).Z3((TLRPC.Updates) obj, false);
                break;
            case 24:
                za5 za5Var = (za5) obj2;
                uq7 uq7Var = (uq7) obj;
                if (!za5Var.e) {
                    uq7Var.c0 = true;
                    Runnable runnable = za5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 25:
                ArrayList arrayList4 = (ArrayList) obj;
                ArrayList arrayList5 = ((xe5) obj2).N3;
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    if (((yf5) arrayList5.get(i5)).x != null) {
                        arrayList4.remove(((yf5) arrayList5.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                    ve2 ve2Var = (ve2) arrayList4.get(i6);
                    if (ve2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, ve2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(ve2Var.a, ve2Var.b);
                    }
                }
                break;
            case 26:
                xe5 xe5Var = (xe5) obj2;
                dv7.f(xe5Var.j1.a).k(78, 6, ((TLRPC.TL_error) obj).text);
                xe5Var.dismiss();
                break;
            case 27:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                break;
            case 28:
                yf5 yf5Var = (yf5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = yf5Var.G.h;
                ve2 ve2Var2 = yf5Var.x;
                boolean z = ve2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = ve2Var2.a;
                hashMap.put(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint, bitmap);
                break;
            default:
                yf5 yf5Var2 = (yf5) obj;
                ((zg5) obj2).getClass();
                yf5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new wf5(yf5Var2, b2)).setDuration(150L).start();
                break;
        }
    }
}
