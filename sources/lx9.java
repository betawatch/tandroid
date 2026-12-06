// default package

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class lx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lx9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pe6 pe6Var = ((mx9) obj).a.Y;
                if (pe6Var != null) {
                    pe6Var.run();
                    break;
                }
                break;
            case 1:
                my9 my9Var = ((jy9) obj).h;
                gl8 gl8Var = my9Var.a;
                if (gl8Var != null) {
                    gl8Var.e();
                }
                ly9 ly9Var = my9Var.f;
                if (ly9Var != null) {
                    ly9Var.a();
                    break;
                }
                break;
            case 2:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.e0();
                break;
            case 3:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            case 4:
                gi5 gi5Var = (gi5) obj;
                gi5Var.dismiss();
                q11.u(gi5Var.getContext(), fg6.M0(2131746293, null));
                break;
            case 5:
                c3a c3aVar = (c3a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = c3aVar.d;
                df4.H(i).z(arrayList);
                df4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    df4.H(i);
                    if (df4.O(((k97) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((k97) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    df4.H(i);
                    if (!df4.O(((k97) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((k97) arrayList2.get(i3));
                    }
                }
                ul.e3(new et9(c3aVar, arrayList3, arrayList4, (byte) 10));
                break;
            case 6:
                ((f3a) obj).invalidateSelf();
                break;
            case 7:
                ((r3a) obj).f.setVisibility(8);
                break;
            case 8:
                ((el3) obj).q();
                break;
            case 9:
                z4a z4aVar = (z4a) obj;
                ArrayList arrayList5 = z4aVar.f;
                if (!arrayList5.isEmpty()) {
                    z4aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    break;
                }
                break;
            case 10:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((li8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    break;
                }
                break;
            case 11:
                n5a n5aVar = (n5a) ((cp8) obj).b;
                n5aVar.R = true;
                n5aVar.O.invalidate();
                n5aVar.c.invalidate();
                break;
            case 12:
                ((q5a) obj).k();
                break;
            case 13:
                qd2 qd2Var = ((a6a) obj).n;
                if (qd2Var != null) {
                    qd2Var.invalidate();
                    break;
                }
                break;
            case 14:
                f6a f6aVar = (f6a) obj;
                f6aVar.q = false;
                f6aVar.b.run();
                break;
            case 15:
                ul.R3(((i7a) obj).c, true, true);
                break;
            case 16:
                hhc hhcVar = ((f9a) obj).Z1;
                if (hhcVar != null) {
                    hhcVar.O(true);
                    break;
                }
                break;
            case 17:
                ((y8a) obj).a();
                break;
            case 18:
                ((y9a) obj).f();
                break;
            case 19:
                new tr8(((yaa) obj).d.L.f, 14, false).show();
                break;
            case 20:
                int i4 = cba.c0;
                new tr8(((cba) obj).L.f, 14, false).show();
                break;
            case 21:
                ul.G3(((lba) obj).i1);
                break;
            case 22:
                ul.e3((uca) obj);
                break;
            case 23:
                ((ubb) obj).a(null);
                break;
            case 24:
                vea veaVar = (vea) obj;
                veaVar.getNotificationCenter().a(veaVar, yt7.W1);
                veaVar.getNotificationCenter().a(veaVar, yt7.Y1);
                veaVar.getNotificationCenter().a(veaVar, yt7.X1);
                veaVar.getNotificationCenter().a(veaVar, yt7.c2);
                veaVar.getNotificationCenter().a(veaVar, yt7.d2);
                veaVar.getNotificationCenter().a(veaVar, yt7.e2);
                veaVar.getNotificationCenter().a(veaVar, yt7.U1);
                veaVar.getNotificationCenter().a(veaVar, yt7.T1);
                veaVar.getNotificationCenter().a(veaVar, yt7.a2);
                veaVar.getNotificationCenter().a(veaVar, yt7.b2);
                break;
            case 25:
                wp wpVar = (wp) obj;
                rea reaVar = (rea) wpVar.a;
                Location location = (Location) wpVar.f;
                if (location != null) {
                    reaVar.O(location);
                } else {
                    reaVar.L();
                }
                wpVar.c();
                break;
            case 26:
                ((SessionsActivity) obj).m0();
                break;
            case 27:
                ((wka) obj).b.R0(1);
                break;
            case 28:
                ((iy3) obj).setVisibility(8);
                break;
            default:
                zla zlaVar = (zla) obj;
                iy3[] iy3VarArr = zlaVar.a;
                if (zlaVar.b != 1) {
                    for (iy3 iy3Var : iy3VarArr) {
                        tta ttaVar = (tta) iy3Var.e;
                        ttaVar.setAlpha(1.0f);
                        ttaVar.setScaleX(1.0f);
                        ttaVar.setScaleY(1.0f);
                        ((tta) iy3Var.f).setAlpha(0.0f);
                    }
                    zlaVar.F = false;
                    ul.f3(zlaVar.H, 4000L);
                    break;
                } else {
                    zlaVar.F = !zlaVar.F;
                    for (iy3 iy3Var2 : iy3VarArr) {
                        tta ttaVar2 = (tta) iy3Var2.e;
                        tta ttaVar3 = (tta) iy3Var2.f;
                        ttaVar2.setPivotX(0.0f);
                        ttaVar3.setPivotX(0.0f);
                        boolean z = zlaVar.F;
                        tta ttaVar4 = (tta) iy3Var2.e;
                        if (z) {
                            ttaVar4.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                            ttaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        } else {
                            ttaVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                            ttaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        }
                    }
                    ul.f3(zlaVar.H, 4000L);
                    break;
                }
        }
    }
}
