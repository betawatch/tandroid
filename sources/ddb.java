// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ddb implements CameraView.CameraViewDelegate, te, wlf, zab, lx7, tcg, bcb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;

    public /* synthetic */ ddb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        ut5 J0 = pm.J0(qbgVar, false);
        int i = J0.a;
        neb nebVar = this.b;
        nebVar.c0 = i;
        nebVar.d0 = J0.b;
        nebVar.e0 = J0.c;
        nebVar.f0 = J0.d;
        nebVar.n.requestLayout();
        return qbg.b;
    }

    @Override // wlf
    public final void a(ci4 ci4Var) {
        bbb bbbVar;
        fs6 fs6Var;
        if (ci4Var == null || (bbbVar = this.b.O1) == null || (fs6Var = bbbVar.a1) == null) {
            return;
        }
        ci4Var.c(new bn3((Object) fs6Var, (byte) 3));
    }

    @Override // tcg
    public final void b(float f) {
        neb nebVar = this.b;
        tdb tdbVar = nebVar.F0;
        if (tdbVar != null) {
            nebVar.X1 = f;
            tdbVar.setZoom(f);
        }
        nebVar.j0(true);
    }

    @Override // bcb
    public final void c(final rcb rcbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final h4c h4cVar, final int i, q8b q8bVar, final jva jvaVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = rcbVar.b;
                neb nebVar = this.b;
                if (nebVar.O1 != null) {
                    nebVar.b1.x(5, true);
                    nebVar.O1.E0 = rcbVar;
                    int i3 = nebVar.c;
                    int i4 = ra1.b;
                    SerializedData serializedData = new SerializedData(true);
                    ra1.c(serializedData, rcbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    ra1.c(serializedData2, rcbVar);
                    gg7.w1(i3).d4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    bbb bbbVar = nebVar.O1;
                    bbbVar.G0 = z3;
                    bbbVar.H0 = z2;
                    bbbVar.F0.clear();
                    nebVar.O1.F0.addAll(arrayList);
                    bbb bbbVar2 = nebVar.O1;
                    bbbVar2.l = true;
                    bbbVar2.v0 = h4cVar;
                    ArrayList arrayList2 = nebVar.L1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            bbb bbbVar3 = (bbb) obj;
                            bbbVar3.E0 = rcbVar;
                            ArrayList arrayList3 = bbbVar3.F0;
                            bbbVar3.G0 = z3;
                            bbbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            bbbVar3.l = true;
                            bbbVar3.v0 = h4cVar;
                        }
                    }
                    nebVar.g(new q8b(nebVar, q8bVar, (byte) 23));
                    break;
                }
                break;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final neb nebVar2 = this.b;
                l6i.b(strArr, strArr, new yjf() { // from class: cdb
                    @Override // yjf
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        final neb nebVar3 = neb.this;
                        int i5 = nebVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final jva jvaVar2 = jvaVar;
                        if (!booleanValue) {
                            jvaVar2.run();
                            return;
                        }
                        tdb tdbVar = nebVar3.F0;
                        if (tdbVar == null || tdbVar.isFrontface()) {
                            z5 = true;
                            z6 = true;
                        } else {
                            z6 = false;
                            z5 = true;
                        }
                        final wme wmeVar = new wme();
                        wmeVar.privacy_rules = new ArrayList<>();
                        wmeVar.noforwards = z2 ^ z5;
                        h4c h4cVar2 = h4cVar;
                        wmeVar.peer = h4cVar2 == null ? new q4c() : h4cVar2;
                        final long e = (h4cVar2 == null || (h4cVar2 instanceof q4c)) ? zhf.h(i5).e() : nth.m(h4cVar2);
                        wmeVar.privacy_rules.addAll(rcbVar.b);
                        wmeVar.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        wmeVar.rtmp_stream = z7;
                        wmeVar.messages_enabled = Boolean.valueOf(z);
                        wmeVar.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(wmeVar, new RequestDelegate() { // from class: gdb
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                pm.h3(new mza(neb.this, tLObject, wmeVar, z7, e, z6, jxbVar, jvaVar2));
                            }
                        });
                    }
                });
                break;
        }
    }

    @Override // zab
    public final Bitmap i(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.O1.L.getAbsolutePath(), options);
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        neb nebVar = this.b;
        String B = nebVar.B();
        if (TextUtils.equals(B, nebVar.E())) {
            B = null;
        }
        nebVar.e0(nebVar.j0 == 0 ? B : null);
        ucg ucgVar = nebVar.Z0;
        if (ucgVar != null) {
            nebVar.X1 = 0.0f;
            ucgVar.b(false, 0.0f);
        }
        nebVar.m0(true);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        bbb bbbVar = null;
        neb nebVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nebVar.b.startActivity(intent);
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                bbb bbbVar2 = nebVar.O1;
                if (bbbVar2 == null || bbbVar2.g || ((bbbVar2.n && !bbbVar2.u) || !bbbVar2.c)) {
                    bbbVar = bbbVar2;
                } else {
                    gg7.w1(nebVar.c).S1().w.b(nebVar.O1);
                    nebVar.O1 = null;
                }
                if (bbbVar != null && (bbbVar.o || bbbVar.g || (bbbVar.n && !bbbVar.u))) {
                    nebVar.p(true);
                    break;
                } else {
                    nebVar.J(0, true);
                    break;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nebVar.b.startActivity(intent2);
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nebVar.b.startActivity(intent3);
                    break;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    nebVar.b.startActivity(intent4);
                    break;
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = nebVar.c;
                bbb bbbVar3 = nebVar.O1;
                if (bbbVar3 != null) {
                    bbbVar3.D0 = gg7.w1(i2).q5();
                    nebVar.Z1 = !nebVar.O1.c;
                    nebVar.g(null);
                    nebVar.j();
                    nebVar.k();
                    nebVar.x();
                    bbb bbbVar4 = nebVar.O1;
                    bbbVar4.i(true);
                    bbbVar4.C0 = nebVar.g1.getText();
                    nebVar.O1 = null;
                    nebVar.W(bbbVar4, true);
                    at3 at3Var = gg7.w1(i2).S1().w;
                    if (bbbVar4.c) {
                        at3Var.d(bbbVar4);
                    } else {
                        ArrayList arrayList = at3Var.b;
                        if (!bbbVar4.u) {
                            at3Var.e(bbbVar4);
                            bbbVar4.b = Utilities.b.nextLong();
                            zs3 zs3Var = new zs3(bbbVar4);
                            arrayList.remove(bbbVar4);
                            arrayList.add(0, bbbVar4);
                            at3Var.a(zs3Var);
                        }
                    }
                    nebVar.J(0, true);
                    break;
                }
                break;
        }
    }
}
