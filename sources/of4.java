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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class of4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ of4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zx4 zx4Var;
        nyc nycVar;
        ayc aycVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        SurfaceTexture surfaceTexture = null;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fg4 fg4Var = (fg4) obj2;
                gf4 gf4Var = new gf4(fg4Var.r, ((ag4) obj).m);
                gf4Var.y = new lf4(fg4Var, b4);
                gf4Var.x = new lf4(fg4Var, b3);
                fg4Var.presentFragment(gf4Var);
                break;
            case 1:
                fg4 fg4Var2 = (fg4) obj2;
                fg4Var2.h = false;
                fg4Var2.s = false;
                fg4Var2.r.g = fg4Var2.H;
                fg4Var2.t0(true);
                fg4Var2.getNotificationCenter().k(jq7.P2, new Object[0]);
                ((Runnable) obj).run();
                break;
            case 2:
                fg4 fg4Var3 = (fg4) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = fg4Var3.P;
                fg4Var3.R = false;
                if (tLObject instanceof zhd) {
                    zhd zhdVar = (zhd) tLObject;
                    fg4Var3.getMessagesController().h4(zhdVar.chats, false);
                    fg4Var3.getMessagesController().o4(zhdVar.users, false);
                    arrayList.clear();
                    arrayList.addAll(zhdVar.invites);
                    fg4Var3.K0();
                }
                fg4Var3.Q = 0;
                break;
            case 3:
                fg4 fg4Var4 = (fg4) obj2;
                bf bfVar = (bf) obj;
                xc7 xc7Var = fg4Var4.r;
                if (bfVar != null) {
                    try {
                        bfVar.dismiss();
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                fg4Var4.getMessagesController().x4(xc7Var);
                hg7 messagesStorage = fg4Var4.getMessagesStorage();
                messagesStorage.a.b(new kd7(messagesStorage, xc7Var, (byte) 11));
                fg4Var4.finishFragment();
                break;
            case 4:
                fg4 fg4Var5 = (fg4) obj2;
                fg4Var5.getClass();
                fg4Var5.A0(((yhd) obj).invite);
                break;
            case 5:
                jg4 jg4Var = (jg4) obj2;
                r5b r5bVar = (r5b) obj;
                jg4Var.a();
                jg4Var.e(r5bVar);
                ng4 ng4Var = jg4Var.N;
                ng4Var.h1 = r5bVar;
                ng4Var.j();
                break;
            case 6:
                ((jg4) obj2).N.f1 = (mg4) obj;
                break;
            case 7:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                if (((yfe) obj).enabled && !filtersSetupActivity.y) {
                    filtersSetupActivity.y = true;
                    filtersSetupActivity.l0(new rh4(filtersSetupActivity, b2));
                    break;
                }
                break;
            case 8:
                FiltersSetupActivity filtersSetupActivity2 = (FiltersSetupActivity) ((z71) obj2).f;
                filtersSetupActivity2.getMessagesController().R0.remove((mrb) obj);
                filtersSetupActivity2.getNotificationCenter().k(jq7.P2, new Object[0]);
                break;
            case 9:
                ((ji4) obj2).j.d(kmf.a((InterruptedException) obj, -9223372036854775807L));
                break;
            case 10:
                ((ji4) obj2).j.d(kmf.a((z05) obj, -9223372036854775807L));
                break;
            case 11:
                ((ji4) obj2).j.d((kmf) obj);
                break;
            case 12:
                bla blaVar = (bla) obj;
                ((ji4) obj2).j.h(blaVar.a, blaVar.b);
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
                ((dl4) obj2).e(0.0f, 240L, (Runnable) obj);
                break;
            case 15:
                jm4 jm4Var = (jm4) obj2;
                ch8 ch8Var = (ch8) obj;
                yg8 yg8Var = jm4Var.b;
                if (jm4Var.m == ch8Var) {
                    ImageView imageView = jm4Var.o;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        ch8Var.setFirstFrameCallback(new zl4(jm4Var, (byte) 4));
                    }
                    if (yg8Var.T()) {
                        yg8Var.k();
                        break;
                    } else if (!yg8Var.j()) {
                        yg8Var.f(yg8Var.l());
                        break;
                    }
                }
                break;
            case 16:
                jm4 jm4Var2 = (jm4) obj2;
                xjf xjfVar = (xjf) obj;
                jm4Var2.m();
                ch8 ch8Var2 = jm4Var2.m;
                jm4Var2.m = null;
                if (ch8Var2 != null) {
                    pm.F2(ch8Var2);
                    SurfaceTexture surfaceTexture2 = ch8Var2.a;
                    ch8Var2.a = null;
                    surfaceTexture = surfaceTexture2;
                }
                xjfVar.a(surfaceTexture);
                break;
            case 17:
                ((aw1) obj2).a((e) obj);
                break;
            case 18:
                ((bo4) obj2).t2 = -1;
                ((Runnable) ((Pair) obj).first).run();
                break;
            case 19:
                pr4 pr4Var = (pr4) obj2;
                bvd bvdVar = (bvd) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    pr4Var.dismiss();
                    j3g j3gVar = new j3g();
                    j3gVar.v0(bvdVar);
                    T.presentFragment(j3gVar);
                    break;
                }
                break;
            case 20:
                ((sr4) obj2).removeView((LinearLayout) obj);
                break;
            case 21:
                m7g m7gVar = (m7g) obj2;
                u09 u09Var = (u09) obj;
                if (m7gVar != null && (zx4Var = (zx4) m7gVar.e) != null) {
                    zx4Var.b(false);
                }
                u09Var.run();
                break;
            case 22:
                ((ly4) obj2).getOverlay().remove((View) obj);
                break;
            case 23:
                ((vz4) obj2).j().f0((bvb) obj, false);
                break;
            case 24:
                b05 b05Var = (b05) obj2;
                b05Var.getClass();
                if (!((btc) obj).unsaved) {
                    b05Var.J.setVisibility(8);
                    break;
                }
                break;
            case 25:
                t45 t45Var = (t45) obj2;
                TLObject tLObject2 = (TLObject) obj;
                int i = t45Var.a;
                if (u45.b[i] == t45Var) {
                    if (tLObject2 instanceof yrd) {
                        yrd yrdVar = (yrd) tLObject2;
                        rd7.w1(i).o4(yrdVar.users, false);
                        rd7.w1(i).h4(yrdVar.chats, false);
                        ArrayList<nyc> arrayList2 = yrdVar.history;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                nyc nycVar2 = arrayList2.get(i2);
                                i2++;
                                nycVar = nycVar2;
                                String str = t45Var.g;
                                if (str != null) {
                                    if (str.equals(nycVar.id)) {
                                    }
                                } else if (nycVar != null && nycVar.id != null && (nycVar.peer instanceof tyc) && (aycVar = nycVar.amount) != null && aycVar.amount < 0 && nycVar.date >= t45Var.d - 120 && !u45.e(i).contains(nycVar.id)) {
                                }
                            } else {
                                nycVar = null;
                            }
                        }
                        if (nycVar != null) {
                            if (t45Var.g == null) {
                                String str2 = nycVar.id;
                                t45Var.g = str2;
                                HashSet e3 = u45.e(i);
                                if (e3.add(str2)) {
                                    if (e3.size() > 100) {
                                        Iterator it = e3.iterator();
                                        while (e3.size() > 100 && it.hasNext()) {
                                            if (!((String) it.next()).equals(str2)) {
                                                it.remove();
                                            }
                                        }
                                    }
                                    rd7.w1(i).d4.edit().putStringSet("gram_earnings_wallet_withdraws", new HashSet(e3)).apply();
                                }
                            }
                            nva v = nva.v(i, true);
                            int[] iArr = {0, 2};
                            for (int i3 = 0; i3 < 2; i3++) {
                                ArrayList arrayList3 = v.q[iArr[i3]];
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= arrayList3.size()) {
                                        arrayList3.add(0, nycVar);
                                    } else if (nycVar.id.equals(((nyc) arrayList3.get(i4)).id)) {
                                        arrayList3.set(i4, nycVar);
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            jq7.f(i).k(jq7.F3, new Object[0]);
                            if (!nycVar.pending) {
                                t45Var.h = true;
                                nva.v(i, true).L();
                                nu0.g(i).j(yhf.h(i).e(), true);
                                c.F(i).O();
                                e eVar = (e) t45Var.f.get();
                                if (eVar != null && eVar.getParentActivity() != null && LaunchActivity.R() == eVar) {
                                    long j = t45Var.c;
                                    d41 b0 = d41.b0(eVar);
                                    String a0 = md6.a0(null, null, 2131749159, c.y(j, false));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131749158, null));
                                    u45.f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
                                    u45.f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, eve.p6);
                                    w31 L = b0.L(R.raw.contact_check, a0, spannableStringBuilder, md6.M0(2131747349, null), new qh0(eVar, b2));
                                    L.j = 5000;
                                    L.j();
                                    break;
                                }
                            }
                        }
                    }
                    pm.i3(new r45(t45Var, b4), 4000L);
                    break;
                }
                break;
            case 26:
                c cVar = (c) obj2;
                c.V("enable backup: ready! getting secret phrase...");
                cVar.H(false, true, false, new de2((Object) cVar, obj, (byte) 18));
                break;
            case 27:
                rd7.w1(((c) obj2).a).d4((k8d) obj, false);
                break;
            case 28:
                c cVar2 = (c) obj2;
                b2g b2gVar = (b2g) obj;
                c.V("emulate disable backup: ready");
                if (cVar2.C() <= 0) {
                    b2gVar.a(500000L, null);
                    break;
                } else {
                    WalletEngine2 walletEngine2 = cVar2.b;
                    if (walletEngine2 == null) {
                        c.o("emulate disable backup: no engine!");
                        b2gVar.a(null, "NULL_ENGINE");
                        break;
                    } else {
                        walletEngine2.emulateRotateKey(new zu4(cVar2, b2gVar));
                        break;
                    }
                }
            default:
                boolean[] zArr = (boolean[]) obj2;
                y45 y45Var = (y45) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    y45Var.run();
                    break;
                }
                break;
        }
    }
}
