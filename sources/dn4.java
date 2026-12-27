// default package

import android.graphics.SurfaceTexture;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dn4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j65 j65Var;
        TL_stars.StarsTransaction starsTransaction;
        TL_stars.StarsAmount starsAmount;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        SurfaceTexture surfaceTexture = null;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yn4 yn4Var = (yn4) obj2;
                vm4 vm4Var = new vm4(yn4Var.r, ((qn4) obj).m);
                vm4Var.y = new zm4(yn4Var, b4);
                vm4Var.x = new zm4(yn4Var, b3);
                yn4Var.presentFragment(vm4Var);
                break;
            case 1:
                yn4 yn4Var2 = (yn4) obj2;
                yn4Var2.h = false;
                yn4Var2.s = false;
                yn4Var2.r.g = yn4Var2.H;
                yn4Var2.t0(true);
                yn4Var2.getNotificationCenter().k(q28.P2, new Object[0]);
                ((Runnable) obj).run();
                break;
            case 2:
                yn4 yn4Var3 = (yn4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = yn4Var3.P;
                yn4Var3.R = false;
                if (tLObject instanceof phc) {
                    phc phcVar = (phc) tLObject;
                    yn4Var3.getMessagesController().j4(phcVar.chats, false);
                    yn4Var3.getMessagesController().q4(phcVar.users, false);
                    arrayList.clear();
                    arrayList.addAll(phcVar.invites);
                    yn4Var3.K0();
                }
                yn4Var3.Q = 0;
                break;
            case 3:
                yn4 yn4Var4 = (yn4) obj2;
                df dfVar = (df) obj;
                cp7 cp7Var = yn4Var4.r;
                if (dfVar != null) {
                    try {
                        dfVar.dismiss();
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                yn4Var4.getMessagesController().z4(cp7Var);
                ms7 messagesStorage = yn4Var4.getMessagesStorage();
                messagesStorage.a.b(new qq7(messagesStorage, cp7Var, (byte) 7));
                yn4Var4.finishFragment();
                break;
            case 4:
                yn4 yn4Var5 = (yn4) obj2;
                yn4Var5.getClass();
                yn4Var5.A0(((ohc) obj).invite);
                break;
            case 5:
                co4 co4Var = (co4) obj2;
                uqb uqbVar = (uqb) obj;
                co4Var.a();
                co4Var.e(uqbVar);
                fo4 fo4Var = co4Var.N;
                fo4Var.h1 = uqbVar;
                fo4Var.j();
                break;
            case 6:
                ((co4) obj2).N.f1 = (eo4) obj;
                break;
            case 7:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((kad) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.n0(new qp4(filtersSetupActivity, b2));
                    break;
                }
                break;
            case 8:
                FiltersSetupActivity filtersSetupActivity2 = ((wp4) obj2).e;
                filtersSetupActivity2.getMessagesController().R0.remove((g1c) obj);
                filtersSetupActivity2.getNotificationCenter().k(q28.P2, new Object[0]);
                break;
            case 9:
                ((iq4) obj2).j.c(lie.a((InterruptedException) obj, -9223372036854775807L));
                break;
            case 10:
                ((iq4) obj2).j.c(lie.a((p95) obj, -9223372036854775807L));
                break;
            case 11:
                ((iq4) obj2).j.c((lie) obj);
                break;
            case 12:
                x4b x4bVar = (x4b) obj;
                ((iq4) obj2).j.i(x4bVar.a, x4bVar.b);
                break;
            case 13:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((FirebaseMessaging) obj2).a());
                    break;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    return;
                }
            case 14:
                ((ft4) obj2).e(0.0f, 240L, (Runnable) obj);
                break;
            case 15:
                lu4 lu4Var = (lu4) obj2;
                iu8 iu8Var = (iu8) obj;
                eu8 eu8Var = lu4Var.b;
                if (lu4Var.m == iu8Var) {
                    ImageView imageView = lu4Var.o;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        iu8Var.setFirstFrameCallback(new bu4(lu4Var, (byte) 4));
                    }
                    if (eu8Var.V()) {
                        eu8Var.i();
                        break;
                    } else if (!eu8Var.g()) {
                        eu8Var.c(eu8Var.j());
                        break;
                    }
                }
                break;
            case 16:
                lu4 lu4Var2 = (lu4) obj2;
                ege egeVar = (ege) obj;
                lu4Var2.m();
                iu8 iu8Var2 = lu4Var2.m;
                lu4Var2.m = null;
                if (iu8Var2 != null) {
                    an.F2(iu8Var2);
                    SurfaceTexture surfaceTexture2 = iu8Var2.a;
                    iu8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                egeVar.a(surfaceTexture);
                break;
            case 17:
                ((gw4) obj2).t2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                break;
            case 18:
                ((ow1) obj2).a((e) obj);
                break;
            case 19:
                vz4 vz4Var = (vz4) obj2;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    vz4Var.dismiss();
                    vze vzeVar = new vze();
                    vzeVar.v0(nftitem);
                    T.presentFragment(vzeVar);
                    break;
                }
                break;
            case 20:
                ((zz4) obj2).removeView((LinearLayout) obj);
                break;
            case 21:
                e4f e4fVar = (e4f) obj2;
                eg9 eg9Var = (eg9) obj;
                if (e4fVar != null && (j65Var = (j65) e4fVar.e) != null) {
                    j65Var.b(false);
                }
                eg9Var.run();
                break;
            case 22:
                ((v65) obj2).getOverlay().remove((View) obj);
                break;
            case 23:
                ((k85) obj2).j().g0((TLRPC.TL_error) obj, false);
                break;
            case 24:
                q85 q85Var = (q85) obj2;
                q85Var.getClass();
                if (!((TL_stars.SavedStarGift) obj).unsaved) {
                    q85Var.J.setVisibility(8);
                    break;
                }
                break;
            case 25:
                ld5 ld5Var = (ld5) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = ld5Var.a;
                if (md5.b[i] == ld5Var) {
                    if (tLObject2 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject2;
                        wp7.w1(i).q4(starsStatus.users, false);
                        wp7.w1(i).j4(starsStatus.chats, false);
                        ArrayList<TL_stars.StarsTransaction> arrayList2 = starsStatus.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TL_stars.StarsTransaction starsTransaction2 = arrayList2.get(i2);
                                i2++;
                                starsTransaction = starsTransaction2;
                                String str = ld5Var.g;
                                if (str != null) {
                                    if (str.equals(starsTransaction.id)) {
                                    }
                                } else if (starsTransaction != null && starsTransaction.id != null && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment) && (starsAmount = starsTransaction.amount) != null && starsAmount.amount < 0 && starsTransaction.date >= ld5Var.d - 120 && !md5.e(i).contains(starsTransaction.id)) {
                                }
                            } else {
                                starsTransaction = null;
                            }
                        }
                        if (starsTransaction != null) {
                            if (ld5Var.g == null) {
                                String str2 = starsTransaction.id;
                                ld5Var.g = str2;
                                HashSet e3 = md5.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    wp7.w1(i).d4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            tfb v = tfb.v(i, true);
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
                            q28.f(i).k(q28.F3, new Object[0]);
                            if (!starsTransaction.pending) {
                                ld5Var.h = true;
                                tfb.v(i, true).L();
                                bw0.g(i).j(aee.h(i).e(), true);
                                c.F(i).O();
                                e eVar = (e) ld5Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.R() == eVar) {
                                    long j = ld5Var.c;
                                    w51 b0 = w51.b0(eVar);
                                    String a0 = oo6.a0(null, null, 2131749159, c.y(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131749158, null));
                                    md5.f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
                                    md5.f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, fqd.p6);
                                    p51 L = b0.L(R.raw.contact_check, a0, spannableStringBuilder, oo6.M0(2131747382, null), new qi0(eVar, b2));
                                    L.j = 5000;
                                    L.j();
                                    break;
                                }
                            }
                        }
                    }
                    an.i3(new jd5(ld5Var, b4), 4000L);
                    break;
                }
                break;
            case 26:
                c cVar = (c) obj2;
                c.V("enable backup: ready! getting secret phrase...");
                cVar.H(false, true, false, new ui2((Object) cVar, obj, (byte) 18));
                break;
            case 27:
                wp7.w1(((c) obj2).a).f4((TLRPC.Updates) obj, false);
                break;
            case 28:
                c cVar2 = (c) obj2;
                nye nyeVar = (nye) obj;
                c.V("emulate disable backup: ready");
                if (cVar2.C() <= 0) {
                    nyeVar.a(500000L, null);
                    break;
                } else {
                    WalletEngine2 walletEngine2 = cVar2.b;
                    if (walletEngine2 == null) {
                        c.o("emulate disable backup: no engine!");
                        nyeVar.a(null, "NULL_ENGINE");
                        break;
                    } else {
                        walletEngine2.emulateRotateKey(new i35(cVar2, nyeVar));
                        break;
                    }
                }
            default:
                boolean[] zArr = (boolean[]) obj2;
                qd5 qd5Var = (qd5) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    qd5Var.run();
                    break;
                }
                break;
        }
    }
}
