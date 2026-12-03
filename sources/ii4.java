// default package

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ii4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 2;
        SurfaceTexture surfaceTexture = null;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                li4 li4Var = (li4) obj2;
                udb udbVar = (udb) obj;
                li4Var.a();
                li4Var.e(udbVar);
                oi4 oi4Var = li4Var.K;
                oi4Var.h1 = udbVar;
                oi4Var.j();
                break;
            case 1:
                ((li4) obj2).K.f1 = (ni4) obj;
                break;
            case 2:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.f0(new wj4(filtersSetupActivity, (byte) 3));
                    break;
                }
                break;
            case 3:
                FiltersSetupActivity filtersSetupActivity2 = ((ck4) obj2).e;
                filtersSetupActivity2.getMessagesController().M0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(ds7.N2, new Object[0]);
                break;
            case 4:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    break;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 5:
                ((in4) obj2).e(0.0f, 240L, (Runnable) obj);
                break;
            case 6:
                po4 po4Var = (po4) obj2;
                sj8 sj8Var = (sj8) obj;
                nj8 nj8Var = po4Var.b;
                if (po4Var.l == sj8Var) {
                    ImageView imageView = po4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        sj8Var.setFirstFrameCallback(new fo4(po4Var, b2));
                    }
                    if (nj8Var.X()) {
                        nj8Var.j();
                        break;
                    } else if (!nj8Var.g()) {
                        nj8Var.d(nj8Var.k());
                        break;
                    }
                }
                break;
            case 7:
                po4 po4Var2 = (po4) obj2;
                pic picVar = (pic) obj;
                po4Var2.m();
                sj8 sj8Var2 = po4Var2.l;
                po4Var2.l = null;
                if (sj8Var2 != null) {
                    ol.C2(sj8Var2);
                    SurfaceTexture surfaceTexture2 = sj8Var2.a;
                    sj8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                picVar.a(surfaceTexture);
                break;
            case 8:
                ((hq4) obj2).q2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                break;
            case 9:
                ((ty1) obj2).a((e) obj);
                break;
            case 10:
                ((u05) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 11:
                a15 a15Var = (a15) obj2;
                a15Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    a15Var.G.setVisibility(8);
                    break;
                }
                break;
            case 12:
                h55 h55Var = (h55) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = h55Var.a;
                if (i55.b[i] == h55Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        yg7.s1(i).i4(starsStatus.users, false);
                        yg7.s1(i).b4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = h55Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= h55Var.d - 120 && !i55.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (h55Var.g == null) {
                                String str2 = starsTransaction.id;
                                h55Var.g = str2;
                                HashSet e2 = i55.e(i);
                                if (e2.add(str2)) {
                                    if (e2.size() > 100) {
                                        Iterator it = e2.iterator();
                                        while (e2.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    yg7.s1(i).Y3.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e2)).apply();
                                }
                            }
                            b3b v = b3b.v(i, true);
                            int[] iArr = {0, 2};
                            for (int i3 = 0; i3 < 2; i3++) {
                                ArrayList arrayList2 = v.q[iArr[i3]];
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= arrayList2.size()) {
                                        arrayList2.add(0, starsTransaction);
                                    } else if (starsTransaction.id.equals(((TL_stars.StarsTransaction) arrayList2.get(i4)).id)) {
                                        arrayList2.set(i4, starsTransaction);
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            ds7.f(i).k(ds7.A3, new Object[0]);
                            if (!starsTransaction.pending) {
                                h55Var.h = true;
                                b3b.v(i, true).L();
                                iu0.g(i).j(xgc.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) h55Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = h55Var.c;
                                    b41 b0 = b41.b0(eVar);
                                    String a0 = of6.a0(null, null, 2131749263, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131749262, null));
                                    i55.f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
                                    i55.f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, wtb.v6);
                                    t31 L = b0.L(R.raw.contact_check, a0, spannableStringBuilder, of6.M0(2131747531, null), new ax1(eVar, b3));
                                    L.j = 5000;
                                    L.j();
                                    break;
                                }
                            }
                        }
                    }
                    ol.e3(new d55(h55Var, b4), 4000L);
                    break;
                }
                break;
            case 13:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new gg2((Object) cVar, obj, (byte) 17));
                break;
            case 14:
                yg7.s1(((c) obj2).a).X3((TLRPC.Updates) obj, false);
                break;
            case 15:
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
                        walletEngine2.emulateRotateKey(new yw4(cVar2, pVar));
                        break;
                    }
                }
            case 16:
                boolean[] zArr = (boolean[]) obj2;
                m55 m55Var = (m55) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    m55Var.run();
                    break;
                }
                break;
            case 17:
                ((y65) obj2).h((TL_wallet.walletStakingInfo) obj);
                break;
            case 18:
                yg7.s1(((r85) obj2).a).X3((TLRPC.Updates) obj, false);
                break;
            case 19:
                e95 e95Var = (e95) obj2;
                uo7 uo7Var = (uo7) obj;
                if (!e95Var.e) {
                    uo7Var.c0 = true;
                    Runnable runnable = e95Var.g;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 20:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((dd5) obj2).N3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((ee5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((ee5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    me2 me2Var = (me2) arrayList3.get(i6);
                    if (me2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, me2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(me2Var.a, me2Var.b);
                    }
                }
                break;
            case 21:
                dd5 dd5Var = (dd5) obj2;
                ds7.f(dd5Var.j1.a).k(76, 6, ((TLRPC.TL_error) obj).text);
                dd5Var.dismiss();
                break;
            case 22:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                break;
            case 23:
                ee5 ee5Var = (ee5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = ee5Var.G.h;
                me2 me2Var2 = ee5Var.x;
                boolean z = me2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = me2Var2.a;
                hashMap.put(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint, bitmap);
                break;
            case 24:
                ee5 ee5Var2 = (ee5) obj;
                ((gf5) obj2).getClass();
                ee5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new ce5(ee5Var2, b2)).setDuration(150L).start();
                break;
            case 25:
                ((gh5) obj2).g0((TLRPC.TL_error) obj);
                break;
            case 26:
                TLObject tLObject2 = (TLObject) obj;
                gh5 gh5Var = ((ch5) obj2).a.h;
                if (tLObject2 != null) {
                    gh5Var.i0((TLRPC.TL_messages_stickerSet) tLObject2);
                    break;
                } else {
                    gh5Var.i0(null);
                    break;
                }
            case 27:
                ch5 ch5Var = (ch5) obj2;
                String str3 = (String) obj;
                dh5 dh5Var = ch5Var.a;
                dh5Var.e = str3;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str3;
                dh5Var.c = dh5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new py3(ch5Var, str3, (byte) 10), 66);
                break;
            case 28:
                fh5 fh5Var = (fh5) obj2;
                String str4 = (String) obj;
                fh5Var.h = str4;
                gh5 gh5Var2 = fh5Var.r;
                if (gh5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str4;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str4;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                fh5Var.n = gh5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new ea5(fh5Var, str4, str4, b4), 66);
                break;
            default:
                hk5 hk5Var = (hk5) ((zm0) obj2).c;
                ArrayList arrayList5 = hk5Var.h;
                arrayList5.clear();
                arrayList5.addAll((ArrayList) obj);
                hk5Var.n = false;
                wa waVar = hk5Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
