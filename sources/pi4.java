// default package

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import org.telegram.tlgen.TLMethod_messages_toggleDialogFilterTags;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pi4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p15 p15Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 4;
        SurfaceTexture surfaceTexture = null;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kj4 kj4Var = (kj4) obj2;
                kj4Var.getClass();
                kj4Var.t0(((TL_chatlists.TL_chatlists_exportedChatlistInvite) obj).invite);
                break;
            case 1:
                oj4 oj4Var = (oj4) obj2;
                gkb gkbVar = (gkb) obj;
                oj4Var.a();
                oj4Var.e(gkbVar);
                rj4 rj4Var = oj4Var.K;
                rj4Var.h1 = gkbVar;
                rj4Var.j();
                break;
            case 2:
                ((oj4) obj2).K.f1 = (qj4) obj;
                break;
            case 3:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((TLMethod_messages_toggleDialogFilterTags) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.f0(new zk4(filtersSetupActivity, b2));
                    break;
                }
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity2 = ((fl4) obj2).e;
                filtersSetupActivity2.getMessagesController().O0.remove((TLRPC.TL_dialogFilterSuggested) obj);
                filtersSetupActivity2.getNotificationCenter().k(xw7.P2, new Object[0]);
                break;
            case 5:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    break;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 6:
                ((no4) obj2).e(0.0f, 240L, (Runnable) obj);
                break;
            case 7:
                tp4 tp4Var = (tp4) obj2;
                ap8 ap8Var = (ap8) obj;
                wo8 wo8Var = tp4Var.b;
                if (tp4Var.l == ap8Var) {
                    ImageView imageView = tp4Var.n;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        ap8Var.setFirstFrameCallback(new jp4(tp4Var, b3));
                    }
                    if (wo8Var.b0()) {
                        wo8Var.j();
                        break;
                    } else if (!wo8Var.i()) {
                        wo8Var.d(wo8Var.k());
                        break;
                    }
                }
                break;
            case 8:
                tp4 tp4Var2 = (tp4) obj2;
                cqc cqcVar = (cqc) obj;
                tp4Var2.m();
                ap8 ap8Var2 = tp4Var2.l;
                tp4Var2.l = null;
                if (ap8Var2 != null) {
                    bm.F2(ap8Var2);
                    SurfaceTexture surfaceTexture2 = ap8Var2.a;
                    ap8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                cqcVar.a(surfaceTexture);
                break;
            case 9:
                ((mr4) obj2).q2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                break;
            case 10:
                ((nx1) obj2).a((e) obj);
                break;
            case 11:
                cv4 cv4Var = (cv4) obj2;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    cv4Var.dismiss();
                    m8d m8dVar = new m8d();
                    m8dVar.n0(nftitem);
                    T.presentFragment(m8dVar);
                    break;
                }
                break;
            case 12:
                ((gv4) obj2).removeView((LinearLayout) obj);
                break;
            case 13:
                xcd xcdVar = (xcd) obj2;
                yc9 yc9Var = (yc9) obj;
                if (xcdVar != null && (p15Var = (p15) xcdVar.d) != null) {
                    p15Var.b(false);
                }
                yc9Var.run();
                break;
            case 14:
                ((b25) obj2).getOverlay().remove((View) obj);
                break;
            case 15:
                ((o35) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 16:
                u35 u35Var = (u35) obj2;
                u35Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    u35Var.G.setVisibility(8);
                    break;
                }
                break;
            case 17:
                e85 e85Var = (e85) obj2;
                TLObject tLObject = (TLObject) obj;
                int i = e85Var.a;
                if (f85.b[i] == e85Var) {
                    if (tLObject instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                        pk7.u1(i).m4(starsStatus.users, false);
                        pk7.u1(i).f4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList = starsStatus.history;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = e85Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= e85Var.d - 120 && !f85.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (e85Var.g == null) {
                                String str2 = starsTransaction.id;
                                e85Var.g = str2;
                                HashSet e2 = f85.e(i);
                                if (e2.add(str2)) {
                                    if (e2.size() > 100) {
                                        Iterator it = e2.iterator();
                                        while (e2.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    pk7.u1(i).a4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e2)).apply();
                                }
                            }
                            a9b v = a9b.v(i, true);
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
                            xw7.f(i).k(xw7.F3, new Object[0]);
                            if (!starsTransaction.pending) {
                                e85Var.h = true;
                                a9b.v(i, true).L();
                                pu0.g(i).j(znc.h(i).e(), true);
                                c.F(i).O();
                                e eVar = (e) e85Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.R() == eVar) {
                                    long j = e85Var.c;
                                    j41 b0 = j41.b0(eVar);
                                    String a0 = wi6.a0(null, null, 2131749189, c.y(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131749188, null));
                                    f85.f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
                                    f85.f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, p0c.p6);
                                    b41 L = b0.L(R.raw.contact_check, a0, spannableStringBuilder, wi6.M0(2131747410, null), new hh0(eVar, b2));
                                    L.j = 5000;
                                    L.j();
                                    break;
                                }
                            }
                        }
                    }
                    bm.h3(new b85(e85Var, b4), 4000L);
                    break;
                }
                break;
            case 18:
                c cVar = (c) obj2;
                c.V("enable backup: ready! getting secret phrase...");
                cVar.H(false, true, false, new xg2((Object) cVar, obj, (byte) 16));
                break;
            case 19:
                pk7.u1(((c) obj2).a).b4((TLRPC.Updates) obj, false);
                break;
            case 20:
                c cVar2 = (c) obj2;
                n3d n3dVar = (n3d) obj;
                c.V("emulate disable backup: ready");
                if (cVar2.C() <= 0) {
                    n3dVar.a(500000L, null);
                    break;
                } else {
                    WalletEngine2 walletEngine2 = cVar2.b;
                    if (walletEngine2 == null) {
                        c.o("emulate disable backup: no engine!");
                        n3dVar.a(null, "NULL_ENGINE");
                        break;
                    } else {
                        walletEngine2.emulateRotateKey(new ny4(cVar2, n3dVar));
                        break;
                    }
                }
            case 21:
                boolean[] zArr = (boolean[]) obj2;
                j85 j85Var = (j85) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    j85Var.run();
                    break;
                }
                break;
            case 22:
                ((u95) obj2).k((TL_wallet.walletStakingInfo) obj);
                break;
            case 23:
                pk7.u1(((pb5) obj2).a).b4((TLRPC.Updates) obj, false);
                break;
            case 24:
                cc5 cc5Var = (cc5) obj2;
                ls7 ls7Var = (ls7) obj;
                if (!cc5Var.e) {
                    ls7Var.c0 = true;
                    Runnable runnable = cc5Var.g;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 25:
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = ((jg5) obj2).N3;
                for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                    if (((jh5) arrayList4.get(i5)).x != null) {
                        arrayList3.remove(((jh5) arrayList4.get(i5)).x);
                    }
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    af2 af2Var = (af2) arrayList3.get(i6);
                    if (af2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, af2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(af2Var.a, af2Var.b);
                    }
                }
                break;
            case 26:
                jg5 jg5Var = (jg5) obj2;
                xw7.f(jg5Var.j1.a).k(78, 6, ((TLRPC.TL_error) obj).text);
                jg5Var.dismiss();
                break;
            case 27:
                ((GroupCallMessagesController) obj2).lambda$sendCallMessage$5((String) obj);
                break;
            case 28:
                jh5 jh5Var = (jh5) obj2;
                Bitmap bitmap = (Bitmap) obj;
                HashMap hashMap = jh5Var.G.h;
                af2 af2Var2 = jh5Var.x;
                boolean z = af2Var2.b;
                TLRPC.GroupCallParticipant groupCallParticipant = af2Var2.a;
                hashMap.put(z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint, bitmap);
                break;
            default:
                jh5 jh5Var2 = (jh5) obj;
                ((ki5) obj2).getClass();
                jh5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new hh5(jh5Var2, b3)).setDuration(150L).start();
                break;
        }
    }
}
