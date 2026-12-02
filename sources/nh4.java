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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nh4(Object obj, Object obj2, byte b) {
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
                qh4 qh4Var = (qh4) obj2;
                cdb cdbVar = (cdb) obj;
                qh4Var.a();
                qh4Var.e(cdbVar);
                uh4 uh4Var = qh4Var.K;
                uh4Var.h1 = cdbVar;
                uh4Var.j();
                break;
            case 1:
                ((qh4) obj2).K.f1 = (sh4) obj;
                break;
            case 2:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLRPC.TL_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.f0(new cj4(filtersSetupActivity, (byte) 3));
                    break;
                }
                break;
            case 3:
                FiltersSetupActivity filtersSetupActivity2 = ((ij4) obj2).e;
                filtersSetupActivity2.getMessagesController().M0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(or7.N2, new Object[0]);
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
                ((pm4) obj2).e(0.0f, 240L, (Runnable) obj);
                break;
            case 6:
                wn4 wn4Var = (wn4) obj2;
                dj8 dj8Var = (dj8) obj;
                yi8 yi8Var = wn4Var.b;
                if (wn4Var.l == dj8Var) {
                    ImageView imageView = wn4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        dj8Var.setFirstFrameCallback(new ln4(wn4Var, b2));
                    }
                    if (yi8Var.U()) {
                        yi8Var.j();
                        break;
                    } else if (!yi8Var.g()) {
                        yi8Var.d(yi8Var.k());
                        break;
                    }
                }
                break;
            case 7:
                wn4 wn4Var2 = (wn4) obj2;
                vhc vhcVar = (vhc) obj;
                wn4Var2.m();
                dj8 dj8Var2 = wn4Var2.l;
                wn4Var2.l = null;
                if (dj8Var2 != null) {
                    gl.C2(dj8Var2);
                    SurfaceTexture surfaceTexture2 = dj8Var2.a;
                    dj8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                vhcVar.a(surfaceTexture);
                break;
            case 8:
                ((op4) obj2).q2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                break;
            case 9:
                ((gy1) obj2).a((e) obj);
                break;
            case 10:
                ((a05) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 11:
                g05 g05Var = (g05) obj2;
                g05Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    g05Var.G.setVisibility(8);
                    break;
                }
                break;
            case 12:
                n45 n45Var = (n45) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = n45Var.a;
                if (o45.b[i] == n45Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        fg7.s1(i).j4(starsStatus.users, false);
                        fg7.s1(i).c4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = n45Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= n45Var.d - 120 && !o45.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (n45Var.g == null) {
                                String str2 = starsTransaction.id;
                                n45Var.g = str2;
                                HashSet e2 = o45.e(i);
                                if (e2.add(str2)) {
                                    if (e2.size() > 100) {
                                        Iterator it = e2.iterator();
                                        while (e2.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    fg7.s1(i).Y3.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e2)).apply();
                                }
                            }
                            j2b v = j2b.v(i, true);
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
                            or7.f(i).k(or7.A3, new Object[0]);
                            if (!starsTransaction.pending) {
                                n45Var.h = true;
                                j2b.v(i, true).L();
                                wt0.g(i).j(dgc.h(i).e(), true);
                                c.D(i).M();
                                e eVar = (e) n45Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.Q() == eVar) {
                                    long j = n45Var.c;
                                    p31 b0 = p31.b0(eVar);
                                    String a0 = ue6.a0(null, null, 2131749263, c.w(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131749262, null));
                                    o45.f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
                                    o45.f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, etb.v6);
                                    h31 L = b0.L(R.raw.contact_check, a0, spannableStringBuilder, ue6.M0(2131747531, null), new nw1(eVar, b3));
                                    L.j = 5000;
                                    L.j();
                                    break;
                                }
                            }
                        }
                    }
                    gl.e3(new j45(n45Var, b4), 4000L);
                    break;
                }
                break;
            case 13:
                c cVar = (c) obj2;
                c.S("enable backup: ready! getting secret phrase...");
                cVar.F(false, true, false, new tf2((Object) cVar, obj, (byte) 17));
                break;
            case 14:
                fg7.s1(((c) obj2).a).Y3((TLRPC.Updates) obj, false);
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
                        walletEngine2.emulateRotateKey(new ew4(cVar2, pVar));
                        break;
                    }
                }
            case 16:
                boolean[] zArr = (boolean[]) obj2;
                s45 s45Var = (s45) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    s45Var.run();
                    break;
                }
                break;
            case 17:
                ((e65) obj2).h((TL_wallet.walletStakingInfo) obj);
                break;
            case 18:
                fg7.s1(((x75) obj2).a).Y3((TLRPC.Updates) obj, false);
                break;
            case 19:
                k85 k85Var = (k85) obj2;
                fo7 fo7Var = (fo7) obj;
                if (!k85Var.e) {
                    fo7Var.c0 = true;
                    Runnable runnable = k85Var.g;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 20:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((jc5) obj2).N3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((kd5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((kd5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    zd2 zd2Var = (zd2) arrayList3.get(i6);
                    if (zd2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, zd2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(zd2Var.a, zd2Var.b);
                    }
                }
                break;
            case 21:
                jc5 jc5Var = (jc5) obj2;
                or7.f(jc5Var.j1.a).k(76, 6, ((TLRPC.TL_error) obj).text);
                jc5Var.dismiss();
                break;
            case 22:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                break;
            case 23:
                kd5 kd5Var = (kd5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = kd5Var.G.h;
                zd2 zd2Var2 = kd5Var.x;
                boolean z = zd2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = zd2Var2.a;
                hashMap.put(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint, bitmap);
                break;
            case 24:
                kd5 kd5Var2 = (kd5) obj;
                ((me5) obj2).getClass();
                kd5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new id5(kd5Var2, b2)).setDuration(150L).start();
                break;
            case 25:
                ((mg5) obj2).g0((TLRPC.TL_error) obj);
                break;
            case 26:
                TLObject tLObject2 = (TLObject) obj;
                mg5 mg5Var = ((ig5) obj2).a.h;
                if (tLObject2 != null) {
                    mg5Var.i0((TLRPC.TL_messages_stickerSet) tLObject2);
                    break;
                } else {
                    mg5Var.i0(null);
                    break;
                }
            case 27:
                ig5 ig5Var = (ig5) obj2;
                String str3 = (String) obj;
                jg5 jg5Var = ig5Var.a;
                jg5Var.e = str3;
                TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                tL_inputStickerSetShortName.short_name = str3;
                jg5Var.c = jg5Var.h.getConnectionsManager().sendRequest(tL_messages_getStickerSet, new vx3(ig5Var, str3, (byte) 10), 66);
                break;
            case 28:
                lg5 lg5Var = (lg5) obj2;
                String str4 = (String) obj;
                lg5Var.h = str4;
                mg5 mg5Var2 = lg5Var.r;
                if (mg5Var2.O) {
                    TLRPC.TL_messages_searchEmojiStickerSets tL_messages_searchEmojiStickerSets = new TLRPC.TL_messages_searchEmojiStickerSets();
                    tL_messages_searchEmojiStickerSets.q = str4;
                    tL_messages_searchStickerSets = tL_messages_searchEmojiStickerSets;
                } else {
                    TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets2 = new TLRPC.TL_messages_searchStickerSets();
                    tL_messages_searchStickerSets2.q = str4;
                    tL_messages_searchStickerSets = tL_messages_searchStickerSets2;
                }
                lg5Var.n = mg5Var2.getConnectionsManager().sendRequest(tL_messages_searchStickerSets, new k95(lg5Var, str4, str4, b4), 66);
                break;
            default:
                nj5 nj5Var = (nj5) ((nm0) obj2).c;
                ArrayList arrayList5 = nj5Var.h;
                arrayList5.clear();
                arrayList5.addAll((ArrayList) obj);
                nj5Var.n = false;
                va vaVar = nj5Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
