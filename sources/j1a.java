// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j1a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                jgf jgfVar = ((m1a) obj).c2;
                if (jgfVar != null) {
                    jgfVar.O(true);
                    return;
                }
                return;
            case 1:
                ((l00) obj).I();
                return;
            case 2:
                ((g2a) obj).f();
                return;
            case 3:
                new gn8(((i3a) ((st) obj).e).O.f, 14, false).show();
                return;
            case 4:
                int i2 = i3a.f0;
                new gn8(((i3a) obj).O.f, 14, false).show();
                return;
            case 5:
                pm.J3(((q3a) obj).l1);
                return;
            case 6:
                pm.h3((v4a) obj);
                return;
            case 7:
                ((x1b) obj).a(null);
                return;
            case 8:
                u6a u6aVar = (u6a) obj;
                u6aVar.getNotificationCenter().a(u6aVar, jq7.W1);
                u6aVar.getNotificationCenter().a(u6aVar, jq7.Y1);
                u6aVar.getNotificationCenter().a(u6aVar, jq7.X1);
                u6aVar.getNotificationCenter().a(u6aVar, jq7.c2);
                u6aVar.getNotificationCenter().a(u6aVar, jq7.d2);
                u6aVar.getNotificationCenter().a(u6aVar, jq7.e2);
                u6aVar.getNotificationCenter().a(u6aVar, jq7.U1);
                u6aVar.getNotificationCenter().a(u6aVar, jq7.T1);
                u6aVar.getNotificationCenter().a(u6aVar, jq7.a2);
                u6aVar.getNotificationCenter().a(u6aVar, jq7.b2);
                return;
            case 9:
                sq sqVar = (sq) obj;
                q6a q6aVar = (q6a) sqVar.a;
                Location location = (Location) sqVar.f;
                if (location != null) {
                    q6aVar.k1(location);
                } else {
                    q6aVar.O0();
                }
                sqVar.d();
                return;
            case 10:
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                ((l7a) obj).i(createBitmap);
                return;
            case 11:
                ((j7a) obj).a();
                return;
            case 12:
                k7a k7aVar = (k7a) obj;
                try {
                    if (k7aVar.d.v) {
                        return;
                    }
                    k7aVar.d.h();
                    k7aVar.c += k7aVar.d.x;
                    k7aVar.d.n.release();
                    l7a l7aVar = k7aVar.d;
                    l7aVar.l = false;
                    int i3 = l7aVar.m + 1;
                    l7aVar.m = i3;
                    da9 da9Var = l7aVar.a;
                    if (i3 == da9Var.d) {
                        l7aVar.m = 0;
                        l7aVar.r++;
                    } else {
                        i = i3;
                    }
                    iv3 iv3Var = (iv3) da9Var.get(i);
                    l7a l7aVar2 = k7aVar.d;
                    u38 u38Var = l7aVar2.c;
                    Looper myLooper = Looper.myLooper();
                    myLooper.getClass();
                    l7a l7aVar3 = k7aVar.d;
                    l7aVar2.n = u38Var.i(iv3Var, myLooper, l7aVar3, l7aVar3.d);
                    k7aVar.d.n.start();
                    return;
                } catch (RuntimeException e) {
                    k7aVar.d.a(j74.a(1000, e));
                    return;
                }
            case 13:
                ((SessionsActivity) obj).u0();
                return;
            case 14:
                ((tca) obj).b.S0(1);
                return;
            case 15:
                ((tw3) obj).setVisibility(8);
                return;
            case 16:
                tda tdaVar = (tda) obj;
                tw3[] tw3VarArr = tdaVar.a;
                if (tdaVar.b != 1) {
                    for (tw3 tw3Var : tw3VarArr) {
                        nka nkaVar = (nka) tw3Var.e;
                        nkaVar.setAlpha(1.0f);
                        nkaVar.setScaleX(1.0f);
                        nkaVar.setScaleY(1.0f);
                        ((nka) tw3Var.f).setAlpha(0.0f);
                    }
                    tdaVar.I = false;
                    pm.i3(tdaVar.K, 4000L);
                    return;
                }
                tdaVar.I = !tdaVar.I;
                int length = tw3VarArr.length;
                while (i < length) {
                    tw3 tw3Var2 = tw3VarArr[i];
                    nka nkaVar2 = (nka) tw3Var2.e;
                    nka nkaVar3 = (nka) tw3Var2.f;
                    nkaVar2.setPivotX(0.0f);
                    nkaVar3.setPivotX(0.0f);
                    boolean z = tdaVar.I;
                    nka nkaVar4 = (nka) tw3Var2.e;
                    if (z) {
                        nkaVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        nkaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        nkaVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        nkaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                pm.i3(tdaVar.K, 4000L);
                return;
            case 17:
                yga ygaVar = ((bfa) obj).L;
                if (ygaVar.r1) {
                    ygaVar.s1(false);
                    return;
                }
                return;
            case 18:
                ((yga) ((m30) obj).b).E1(false);
                return;
            case 19:
                e eVar = ((yga) ((ci1) obj).h).k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 20:
                ((j1a) obj).run();
                return;
            case 21:
                mga mgaVar = (mga) obj;
                ArrayList arrayList = mgaVar.f;
                if (mgaVar.h) {
                    mgaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i < arrayList.size()) {
                        if (((gt9) arrayList.get(i)).b) {
                            arrayList2.add(Long.valueOf(((gt9) arrayList.get(i)).a));
                        }
                        i++;
                    }
                    ht9 J1 = mgaVar.y.k1.getMessagesController().J1();
                    ArrayList d = ht9.d(J1.j);
                    int i4 = J1.a;
                    if (arrayList2.size() > (yhf.h(i4).p() ? rd7.w1(i4).r4.A2.f() : rd7.w1(i4).r4.z2.f()) || ht9.j(d, arrayList2)) {
                        return;
                    }
                    J1.o(arrayList2);
                    return;
                }
                return;
            case 22:
                ((nga) obj).F();
                return;
            case 23:
                ((bha) obj).i();
                return;
            case 24:
                lu6 lu6Var = (lu6) obj;
                synchronized (((ArrayDeque) lu6Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) lu6Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) lu6Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 25:
                mg2 mg2Var = (mg2) obj;
                ((pka) mg2Var.c).d.a(mg2Var.b);
                return;
            case 26:
                ((gla) obj).E();
                return;
            case 27:
                ((dna) obj).f();
                return;
            case 28:
                ((mpa) obj).onBackPressed();
                return;
            default:
                mlf mlfVar = (mlf) obj;
                u1g u1gVar = ((szf) mlfVar.d).s0;
                if (u1gVar != null) {
                    bvd bvdVar = (bvd) mlfVar.c;
                    if (u1gVar.B()) {
                        u1gVar.e0(u1gVar.w(bvdVar));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
