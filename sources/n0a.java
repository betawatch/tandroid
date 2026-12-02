// default package

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n0a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wg5 wg5Var = (wg5) obj;
                wg5Var.dismiss();
                y01.u(wg5Var.getContext(), ue6.M0(2131746332, null));
                break;
            case 1:
                v0a v0aVar = (v0a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = v0aVar.d;
                ud4.H(i).z(arrayList);
                ud4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ud4.H(i);
                    if (ud4.O(((z77) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((z77) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ud4.H(i);
                    if (!ud4.O(((z77) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((z77) arrayList2.get(i3));
                    }
                }
                gl.d3(new sr9((Object) v0aVar, (Object) arrayList3, (Object) arrayList4, (byte) 9));
                break;
            case 2:
                ((y0a) obj).invalidateSelf();
                break;
            case 3:
                ((k1a) obj).f.setVisibility(8);
                break;
            case 4:
                ((fk3) obj).p();
                break;
            case 5:
                r2a r2aVar = (r2a) obj;
                ArrayList arrayList5 = r2aVar.f;
                if (!arrayList5.isEmpty()) {
                    r2aVar.getMessagesController().X3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    break;
                }
                break;
            case 6:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((ki8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    break;
                }
                break;
            case 7:
                f3a f3aVar = (f3a) ((jc9) obj).b;
                f3aVar.R = true;
                f3aVar.O.invalidate();
                break;
            case 8:
                ((i3a) obj).k();
                break;
            case 9:
                yc2 yc2Var = ((s3a) obj).n;
                if (yc2Var != null) {
                    yc2Var.invalidate();
                    break;
                }
                break;
            case 10:
                x3a x3aVar = (x3a) obj;
                x3aVar.q = false;
                x3aVar.b.run();
                break;
            case 11:
                gl.Q3(((z4a) obj).c, true, true);
                break;
            case 12:
                qec qecVar = ((x6a) obj).Z1;
                if (qecVar != null) {
                    qecVar.O(true);
                    break;
                }
                break;
            case 13:
                ((q6a) obj).a();
                break;
            case 14:
                ((r7a) obj).f();
                break;
            case 15:
                new op8(((r8a) obj).d.L.f, 14, false).show();
                break;
            case 16:
                int i4 = v8a.c0;
                new op8(((v8a) obj).L.f, 14, false).show();
                break;
            case 17:
                gl.F3(((d9a) obj).i1);
                break;
            case 18:
                gl.d3((maa) obj);
                break;
            case 19:
                ((f9b) obj).a(null);
                break;
            case 20:
                oca ocaVar = (oca) obj;
                ocaVar.getNotificationCenter().a(ocaVar, or7.U1);
                ocaVar.getNotificationCenter().a(ocaVar, or7.W1);
                ocaVar.getNotificationCenter().a(ocaVar, or7.V1);
                ocaVar.getNotificationCenter().a(ocaVar, or7.a2);
                ocaVar.getNotificationCenter().a(ocaVar, or7.b2);
                ocaVar.getNotificationCenter().a(ocaVar, or7.c2);
                ocaVar.getNotificationCenter().a(ocaVar, or7.S1);
                ocaVar.getNotificationCenter().a(ocaVar, or7.R1);
                ocaVar.getNotificationCenter().a(ocaVar, or7.Y1);
                ocaVar.getNotificationCenter().a(ocaVar, or7.Z1);
                break;
            case 21:
                dp dpVar = (dp) obj;
                kca kcaVar = (kca) dpVar.a;
                Location location = (Location) dpVar.f;
                if (location != null) {
                    kcaVar.V(location);
                } else {
                    kcaVar.R();
                }
                dpVar.c();
                break;
            case 22:
                ((SessionsActivity) obj).m0();
                break;
            case 23:
                ((pia) obj).b.R0(1);
                break;
            case 24:
                ((ix3) obj).setVisibility(8);
                break;
            case 25:
                rja rjaVar = (rja) obj;
                ix3[] ix3VarArr = rjaVar.a;
                if (rjaVar.b != 1) {
                    for (ix3 ix3Var : ix3VarArr) {
                        era eraVar = (era) ix3Var.e;
                        eraVar.setAlpha(1.0f);
                        eraVar.setScaleX(1.0f);
                        eraVar.setScaleY(1.0f);
                        ((era) ix3Var.f).setAlpha(0.0f);
                    }
                    rjaVar.F = false;
                    gl.e3(rjaVar.H, 4000L);
                    break;
                } else {
                    rjaVar.F = !rjaVar.F;
                    for (ix3 ix3Var2 : ix3VarArr) {
                        era eraVar2 = (era) ix3Var2.e;
                        era eraVar3 = (era) ix3Var2.f;
                        eraVar2.setPivotX(0.0f);
                        eraVar3.setPivotX(0.0f);
                        boolean z = rjaVar.F;
                        era eraVar4 = (era) ix3Var2.e;
                        if (z) {
                            eraVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                            eraVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        } else {
                            eraVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                            eraVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        }
                    }
                    gl.e3(rjaVar.H, 4000L);
                    break;
                }
            case 26:
                foa foaVar = ((bla) obj).H;
                if (foaVar.F1) {
                    foaVar.l1(false);
                    break;
                }
                break;
            case 27:
                ((jma) obj).a.z1(false);
                break;
            case 28:
                e eVar = ((qma) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    break;
                }
                break;
            default:
                ((n0a) obj).run();
                break;
        }
    }
}
