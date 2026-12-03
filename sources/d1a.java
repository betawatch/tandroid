// default package

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d1a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sh5 sh5Var = (sh5) obj;
                sh5Var.dismiss();
                l11.u(sh5Var.getContext(), qf6.M0(2131746332, null));
                break;
            case 1:
                l1a l1aVar = (l1a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = l1aVar.d;
                qe4.H(i).z(arrayList);
                qe4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qe4.H(i);
                    if (qe4.O(((u87) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((u87) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    qe4.H(i);
                    if (!qe4.O(((u87) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((u87) arrayList2.get(i3));
                    }
                }
                pl.e3(new is9((Object) l1aVar, (Object) arrayList3, (Object) arrayList4, (byte) 9));
                break;
            case 2:
                ((o1a) obj).invalidateSelf();
                break;
            case 3:
                ((a2a) obj).f.setVisibility(8);
                break;
            case 4:
                ((zk3) obj).p();
                break;
            case 5:
                h3a h3aVar = (h3a) obj;
                ArrayList arrayList5 = h3aVar.f;
                if (!arrayList5.isEmpty()) {
                    h3aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    break;
                }
                break;
            case 6:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((aj8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    break;
                }
                break;
            case 7:
                v3a v3aVar = (v3a) ((yt8) obj).b;
                v3aVar.R = true;
                v3aVar.O.invalidate();
                v3aVar.c.invalidate();
                break;
            case 8:
                ((y3a) obj).k();
                break;
            case 9:
                md2 md2Var = ((i4a) obj).n;
                if (md2Var != null) {
                    md2Var.invalidate();
                    break;
                }
                break;
            case 10:
                n4a n4aVar = (n4a) obj;
                n4aVar.q = false;
                n4aVar.b.run();
                break;
            case 11:
                pl.R3(((p5a) obj).c, true, true);
                break;
            case 12:
                lfc lfcVar = ((n7a) obj).Z1;
                if (lfcVar != null) {
                    lfcVar.O(true);
                    break;
                }
                break;
            case 13:
                ((g7a) obj).a();
                break;
            case 14:
                ((g8a) obj).f();
                break;
            case 15:
                new dq8(((g9a) obj).d.L.f, 14, false).show();
                break;
            case 16:
                int i4 = k9a.c0;
                new dq8(((k9a) obj).L.f, 14, false).show();
                break;
            case 17:
                pl.G3(((s9a) obj).i1);
                break;
            case 18:
                pl.e3((bba) obj);
                break;
            case 19:
                ((y9b) obj).a(null);
                break;
            case 20:
                dda ddaVar = (dda) obj;
                ddaVar.getNotificationCenter().a(ddaVar, es7.U1);
                ddaVar.getNotificationCenter().a(ddaVar, es7.W1);
                ddaVar.getNotificationCenter().a(ddaVar, es7.V1);
                ddaVar.getNotificationCenter().a(ddaVar, es7.a2);
                ddaVar.getNotificationCenter().a(ddaVar, es7.b2);
                ddaVar.getNotificationCenter().a(ddaVar, es7.c2);
                ddaVar.getNotificationCenter().a(ddaVar, es7.S1);
                ddaVar.getNotificationCenter().a(ddaVar, es7.R1);
                ddaVar.getNotificationCenter().a(ddaVar, es7.Y1);
                ddaVar.getNotificationCenter().a(ddaVar, es7.Z1);
                break;
            case 21:
                rp rpVar = (rp) obj;
                zca zcaVar = (zca) rpVar.a;
                Location location = (Location) rpVar.f;
                if (location != null) {
                    zcaVar.N(location);
                } else {
                    zcaVar.E();
                }
                rpVar.c();
                break;
            case 22:
                ((SessionsActivity) obj).m0();
                break;
            case 23:
                ((fja) obj).b.R0(1);
                break;
            case 24:
                ((dy3) obj).setVisibility(8);
                break;
            case 25:
                hka hkaVar = (hka) obj;
                dy3[] dy3VarArr = hkaVar.a;
                if (hkaVar.b != 1) {
                    for (dy3 dy3Var : dy3VarArr) {
                        ura uraVar = (ura) dy3Var.e;
                        uraVar.setAlpha(1.0f);
                        uraVar.setScaleX(1.0f);
                        uraVar.setScaleY(1.0f);
                        ((ura) dy3Var.f).setAlpha(0.0f);
                    }
                    hkaVar.F = false;
                    pl.f3(hkaVar.H, 4000L);
                    break;
                } else {
                    hkaVar.F = !hkaVar.F;
                    for (dy3 dy3Var2 : dy3VarArr) {
                        ura uraVar2 = (ura) dy3Var2.e;
                        ura uraVar3 = (ura) dy3Var2.f;
                        uraVar2.setPivotX(0.0f);
                        uraVar3.setPivotX(0.0f);
                        boolean z = hkaVar.F;
                        ura uraVar4 = (ura) dy3Var2.e;
                        if (z) {
                            uraVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                            uraVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        } else {
                            uraVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                            uraVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        }
                    }
                    pl.f3(hkaVar.H, 4000L);
                    break;
                }
            case 26:
                uoa uoaVar = ((rla) obj).H;
                if (uoaVar.F1) {
                    uoaVar.p1(false);
                    break;
                }
                break;
            case 27:
                ((zma) obj).a.E1(false);
                break;
            case 28:
                e eVar = ((gna) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    break;
                }
                break;
            default:
                ((d1a) obj).run();
                break;
        }
    }
}
