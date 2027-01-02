// default package

import android.app.job.JobParameters;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class f65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f65(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        vee veeVar;
        Object obj;
        Object obj2;
        Object obj3;
        ou5 ou5Var;
        pk6 pk6Var;
        int i;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 6;
        Object obj4 = null;
        int i2 = 0;
        int i3 = 1;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                ((l65) obj6).l((fvd) obj5);
                break;
            case 1:
                rd7.w1(((e85) obj6).a).d4((k8d) obj5, false);
                break;
            case 2:
                r85 r85Var = (r85) obj6;
                zl7 zl7Var = (zl7) obj5;
                if (!r85Var.e) {
                    zl7Var.f0 = true;
                    Runnable runnable = r85Var.g;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 3:
                ArrayList arrayList = (ArrayList) obj5;
                ArrayList arrayList2 = ((vb5) obj6).Q3;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if (((uc5) arrayList2.get(i4)).x != null) {
                        arrayList.remove(((uc5) arrayList2.get(i4)).x);
                    }
                }
                while (i2 < arrayList.size()) {
                    kc2 kc2Var = (kc2) arrayList.get(i2);
                    if (kc2Var.a.self) {
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().setLocalSink(null, kc2Var.b);
                        }
                    } else if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().removeRemoteSink(kc2Var.a, kc2Var.b);
                    }
                    i2++;
                }
                break;
            case 4:
                vb5 vb5Var = (vb5) obj6;
                jq7.f(vb5Var.m1.a).k(78, 6, ((bvb) obj5).text);
                vb5Var.dismiss();
                break;
            case 5:
                ((GroupCallMessagesController) obj6).lambda$sendCallMessage$5((String) obj5);
                break;
            case 6:
                uc5 uc5Var = (uc5) obj6;
                Bitmap bitmap = (Bitmap) obj5;
                HashMap hashMap = uc5Var.J.h;
                kc2 kc2Var2 = uc5Var.x;
                boolean z = kc2Var2.b;
                pwb pwbVar = kc2Var2.a;
                hashMap.put(z ? pwbVar.presentationEndpoint : pwbVar.videoEndpoint, bitmap);
                break;
            case 7:
                uc5 uc5Var2 = (uc5) obj5;
                ((nd5) obj6).getClass();
                uc5Var2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setListener(new sc5(uc5Var2, b2)).setDuration(150L).start();
                break;
            case 8:
                ((gf5) obj6).m0((bvb) obj5);
                break;
            case 9:
                TLObject tLObject = (TLObject) obj5;
                gf5 gf5Var = ((ef5) ((jx4) obj6).b).h;
                if (tLObject != null) {
                    gf5Var.p0((jpd) tLObject);
                    break;
                } else {
                    gf5Var.p0(null);
                    break;
                }
            case 10:
                jx4 jx4Var = (jx4) obj6;
                String str = (String) obj5;
                ef5 ef5Var = (ef5) jx4Var.b;
                ef5Var.e = str;
                lce lceVar = new lce();
                m5c m5cVar = new m5c();
                lceVar.stickerset = m5cVar;
                m5cVar.short_name = str;
                ef5Var.c = ef5Var.h.getConnectionsManager().sendRequest(lceVar, new fx3(jx4Var, str, (byte) 11), 66);
                break;
            case 11:
                ff5 ff5Var = (ff5) obj6;
                String str2 = (String) obj5;
                ff5Var.h = str2;
                gf5 gf5Var2 = ff5Var.r;
                if (gf5Var2.R) {
                    tee teeVar = new tee();
                    teeVar.q = str2;
                    veeVar = teeVar;
                } else {
                    vee veeVar2 = new vee();
                    veeVar2.q = str2;
                    veeVar = veeVar2;
                }
                ff5Var.n = gf5Var2.getConnectionsManager().sendRequest(veeVar, new y95(ff5Var, str2, str2, true ? 1 : 0), 66);
                break;
            case 12:
                bi5 bi5Var = (bi5) ((tn0) obj6).c;
                ArrayList arrayList3 = bi5Var.h;
                arrayList3.clear();
                arrayList3.addAll((ArrayList) obj5);
                bi5Var.n = false;
                za zaVar = bi5Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            case 13:
                hi5 hi5Var = (hi5) obj6;
                d7i.q(hi5Var.k);
                hi5Var.i.remove((String) obj5);
                if (hi5Var.m != null) {
                    hi5Var.e(-9223372036854775807L);
                    break;
                }
                break;
            case 14:
                se3 se3Var = ((ij5) obj6).c;
                Uri uri = ((ii5) obj5).y;
                jb3 jb3Var = (jb3) ((ji5) se3Var.b).b.d.get(uri);
                if (jb3Var != null) {
                    jb3Var.e(uri, true);
                    break;
                }
                break;
            case 15:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj5;
                try {
                    taskCompletionSource.setResult(((tn5) obj6).a());
                    break;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 16:
                pm.h3(new f65(((uo5) obj6).h(), (Runnable) obj5, (byte) 17));
                break;
            case 17:
                Runnable runnable2 = (Runnable) obj5;
                sc4.O = (SparseArray) obj6;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            case 18:
                uo5 uo5Var = (uo5) obj6;
                uo5Var.B.add((lo5) obj5);
                pm.h3(new oc4(uo5Var, obj4, i2, b2));
                break;
            case 19:
                ho5 ho5Var = (ho5) obj6;
                io5 io5Var = ho5Var.a;
                uo5 uo5Var2 = ho5Var.e;
                po5 po5Var = new po5(uo5Var2, io5Var, (String) obj5);
                io5Var.t = po5Var;
                uo5Var2.n.add(po5Var);
                uo5Var2.R(false);
                break;
            case 20:
                jo5 jo5Var = (jo5) obj6;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) obj5;
                uo5 uo5Var3 = jo5Var.e;
                bo5 bo5Var = uo5Var3.e;
                io5 io5Var2 = jo5Var.c;
                if (bitmapDrawable instanceof n39) {
                    n39 n39Var = (n39) bitmapDrawable;
                    Object obj7 = (Drawable) bo5Var.j(io5Var2.d);
                    if (obj7 == null) {
                        bo5Var.q(io5Var2.d, n39Var);
                        obj3 = n39Var;
                    } else {
                        n39Var.y(false);
                        obj3 = obj7;
                    }
                    uo5Var3.D(io5Var2.d);
                    obj = io5Var2.d;
                    obj4 = obj3;
                } else if (bitmapDrawable instanceof tn) {
                    tn tnVar = (tn) bitmapDrawable;
                    if (tnVar.r0) {
                        String str3 = io5Var2.d;
                        ThreadLocal threadLocal = uo5.I;
                        Object u = uo5Var3.u(str3);
                        if (u == null) {
                            bo5Var.q(io5Var2.d, tnVar);
                            obj2 = tnVar;
                        } else {
                            tnVar.u();
                            obj2 = u;
                        }
                        uo5Var3.D(io5Var2.d);
                        obj = io5Var2.d;
                        obj4 = obj2;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else if (qm8.B(bitmapDrawable)) {
                    BitmapDrawable v = uo5Var3.v(io5Var2.d);
                    if (v == null) {
                        if (io5Var2.d.endsWith("_f")) {
                            uo5Var3.d.q(io5Var2.d, bitmapDrawable);
                        } else {
                            if (!io5Var2.d.endsWith("_isc") && !io5Var2.d.endsWith("_nocache") && bitmapDrawable.getBitmap().getWidth() <= pm.p * 80.0f && bitmapDrawable.getBitmap().getHeight() <= pm.p * 80.0f) {
                                uo5Var3.b.q(io5Var2.d, bitmapDrawable);
                            } else if (!io5Var2.d.endsWith("_nocache")) {
                                uo5Var3.c.q(io5Var2.d, bitmapDrawable);
                            }
                            i2 = 1;
                        }
                        i3 = i2;
                    } else {
                        pm.A2(bitmapDrawable.getBitmap());
                        bitmapDrawable = v;
                    }
                    if (i3 != 0) {
                        uo5Var3.D(io5Var2.d);
                        obj4 = io5Var2.d;
                    }
                    obj = obj4;
                    obj4 = bitmapDrawable;
                } else {
                    obj = null;
                }
                uo5Var3.s.c(new pf4((Object) jo5Var, obj4, obj, (byte) 28), io5Var2.a ? 1L : 0L);
                break;
            case 21:
                ((to5) obj6).d.v.remove((String) obj5);
                break;
            case 22:
                jp5 jp5Var = (jp5) obj6;
                Uri uri2 = (Uri) obj5;
                jp5Var.getClass();
                try {
                    LaunchActivity launchActivity = (LaunchActivity) jp5Var.a.getParentActivity();
                    if (launchActivity != null) {
                        Bundle bundle = new Bundle();
                        if (uri2 != null) {
                            bundle.putParcelable("photoUri", uri2);
                        }
                        ta8 ta8Var = new ta8(bundle);
                        ta8Var.e = false;
                        ta8Var.f = false;
                        ta8Var.c = jp5Var;
                        launchActivity.u0(ta8Var);
                        break;
                    }
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    jp5Var.r(false, uo5.H(null, uri2, 800.0f, 800.0f, true), null);
                    return;
                }
                break;
            case 23:
                ou5 ou5Var2 = (ou5) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                if (tLObject2 instanceof Vector) {
                    Vector vector = (Vector) tLObject2;
                    if (!vector.objects.isEmpty()) {
                        ou5Var2.l1.put(Long.valueOf(ou5Var2.k1.admin_id), (w8d) vector.objects.get(0));
                        ou5Var2.M1.f();
                        break;
                    }
                }
                break;
            case 24:
                kg4 kg4Var = (kg4) obj6;
                if (((bvb) obj5) == null && (pk6Var = (ou5Var = ((ju5) kg4Var.a).c).c2) != null) {
                    cvb cvbVar = ou5Var.k1;
                    pg1 pg1Var = (pg1) pk6Var.b;
                    ArrayList arrayList4 = pg1Var.t0;
                    int size = arrayList4.size();
                    int i5 = pg1Var.I.h;
                    rib ribVar = new rib();
                    rjb rjbVar = new rjb();
                    rjbVar.invite = cvbVar;
                    ribVar.action = rjbVar;
                    ribVar.date = (int) (System.currentTimeMillis() / 1000);
                    ribVar.user_id = yhf.h(pg1Var.getAccountInstance().a).n;
                    i = ((e) pg1Var).currentAccount;
                    if (new n57(i, ribVar, pg1Var.s0, pg1Var.r0, pg1Var.f, pg1Var.X, true).U != s92.y) {
                        pg1Var.W0();
                        int size2 = arrayList4.size() - size;
                        if (size2 > 0) {
                            pg1Var.H0.N = true;
                            ng1 ng1Var = pg1Var.I;
                            ng1Var.p(ng1Var.h, size2);
                            pg1Var.g1();
                        }
                        pg1Var.D0.remove(cvbVar.link);
                        break;
                    }
                }
                break;
            case 25:
                n7 n7Var = (n7) obj5;
                ((xu5) obj6).s0(true);
                n7Var.requestFocus();
                pm.h3(new pu5(n7Var, true ? 1 : 0));
                break;
            case 26:
                int i6 = JobInfoSchedulerService.a;
                ((JobInfoSchedulerService) obj6).jobFinished((JobParameters) obj5, false);
                break;
            case 27:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", ((nlb) obj6).guard_bot_id);
                ((m92) obj5).presentFragment(new ProfileActivity(bundle2, null));
                break;
            case 28:
                pm.i3(new k11((uy5) obj6, (w61) obj5, b3), 150L);
                break;
            default:
                LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) obj6;
                languageSelectActivity.e = (ArrayList) obj5;
                languageSelectActivity.c.f();
                break;
        }
    }
}
